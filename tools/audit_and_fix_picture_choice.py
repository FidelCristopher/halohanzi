#!/usr/bin/env python3
"""Audit & fix semantic PICTURE_CHOICE mappings across Bab 56-230 using all 108 res/drawable/art_*.webp."""
import glob
import os
import re
import sys
from collections import Counter

PROJECT_ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
REPO_DIR = os.path.join(PROJECT_ROOT, "app/src/main/java/com/example/chineselearning/data/repository")
DRAWABLE_DIR = os.path.join(PROJECT_ROOT, "app/src/main/res/drawable")

# Load all available art_* drawables
AVAILABLE_ARTS = sorted({
    os.path.splitext(os.path.basename(p))[0]
    for p in glob.glob(os.path.join(DRAWABLE_DIR, "art_*"))
})

# High-precision semantic rules: (art_name, indo_keywords, hanzi_keywords)
# Ordered from most specific to more general
SEMANTIC_RULES = [
    # Batch #16 & #17 Part 1 — Expressions, Emotions, Social, Payment (HIGH PRIORITY)
    ("art_expr_hey_oh", ["hei", "oh", "seruan sapaan"], ["哎", "嘿", "喂"]),
    ("art_expr_oh_my", ["ya ampun", "astaga", "waduh", "ah"], ["哎呀", "天哪", "哟"]),
    ("art_expr_sigh", ["aduh", "menghela napas", "sayang sekali", "sesal", "membosankan", "bosan"], ["唉", "叹", "可惜", "遗憾", "无奈", "无聊"]),
    ("art_expr_wow", ["wah", "wow", "menakjubkan", "mencengangkan", "luar biasa"], ["哇", "赞叹", "惊叹", "惊人", "妙"]),
    ("art_expr_hmm_think", ["hmm", "mempertimbangkan", "memperkirakan", "berpikir", "renung"], ["嗯", "思考", "考虑", "反思", "琢磨", "估计"]),
    ("art_expr_shh_quiet", ["sst", "diam-diam", "hening", "sunyi", "tenang", "bisik"], ["嘘", "安静", "悄悄", "偷偷", "默默", "静音"]),
    ("art_expr_cheer_yay", ["hore", "sorak", "puas", "lega sekali", "semangat membara"], ["太棒", "加油", "欢呼", "兴奋", "激动", "痛快", "鼓掌"]),
    ("art_expr_oops_sorry", ["ups", "maaf", "mohon maaf", "mengakui kesalahan", "ceroboh"], ["抱歉", "不好意思", "失礼", "认错", "对不起", "道歉", "马虎"]),
    ("art_emotion_surprise", ["terkejut", "kaget", "heran", "ternyata", "tak disangka"], ["惊讶", "吃惊", "震惊", "居然", "竟然", "意外", "没想到"]),
    ("art_emotion_worry", ["risau", "cemas", "khawatir", "gelisah", "galau", "pusing memikirkan", "beban"], ["烦恼", "焦虑", "担忧", "发愁", "愁", "不安", "紧张", "困扰", "委屈", "灰心"]),
    ("art_social_party", ["acara kumpul", "reuni", "pesta", "jamuan", "hadirin", "kencan", "janji temu", "ramai"], ["聚会", "宴会", "派对", "各位", "约会", "热闹", "招待", "庆祝"]),
    ("art_social_discussion", ["berdiskusi", "diskusi", "membahas", "menyebutkan", "mengingatkan", "rapat", "mendengarkan"], ["讨论", "商量", "沟通", "交流", "提到", "提醒", "辩论", "热议", "倾听", "谈话", "会议"]),
    ("art_pay_cashier", ["membayar", "kasir", "tagihan", "pesanan", "kuitansi", "cicilan", "transfer"], ["支付", "结账", "付款", "买单", "订单", "发票", "收银", "转账", "分期", "刷卡"]),
    ("art_target_goal", ["target", "sasaran", "rencana", "efek", "hasil", "akhirnya", "final", "tujuan", "ekspektasi"], ["目标", "计划", "效果", "最终", "预期", "规划", "目的"]),
    ("art_edu_author", ["penulis", "pengarang", "mengedit", "editor", "menyusun", "menulis", "tesis", "makalah", "karangan"], ["作者", "编辑", "编写", "论文", "作文", "作家", "稿"]),
    ("art_art_actor", ["aktor", "pemeran", "komedi", "xiangsheng", "pertunjukan", "pementasan", "teater", "gladi resik"], ["演员", "喜剧", "相声", "演出", "排练", "剧", "演"]),
    ("art_eco_recycle", ["plastik", "daur ulang", "rendah karbon", "ramah lingkungan", "ekologi", "terbarukan", "penghijauan", "emisi"], ["塑料", "回收", "低碳", "环保", "循环", "生态", "再生", "绿化"]),
    ("art_search_magnifier", ["mencari data", "mengeksplorasi", "menjelajahi", "petunjuk", "jejak", "menyelidiki", "survei", "riset lapangan"], ["查找", "探索", "线索", "调查", "调研", "查", "探"]),
    ("art_tech_ai_robot", ["kecerdasan buatan", "digitalisasi", "teknologi tinggi", "mesin", "mekanis", "otomatis", "instrumen", "perangkat"], ["人工智能", "数字化", "高新技术", "机械", "仪器", "智能", "科技"]),
    ("art_space_rocket", ["luar angkasa", "antariksa", "orbit", "astronomi", "satelit", "planet", "roket"], ["太空", "轨道", "天文", "卫星", "航天", "宇宙"]),

    # Time & Calendar
    ("art_acc_wristwatch", ["jam tangan", "arloji"], ["手表", "腕表"]),
    ("art_time_clock", ["jam", "pukul", "waktu", "detik", "menit", "jadwal", "tepat waktu", "terlambat", "dini hari", "siang", "malam", "sesaat", "sebentar"], ["钟", "表", "时", "分", "秒", "刻", "点", "夜", "晚", "早", "晨", "午", "瞬", "暂"]),
    ("art_cal_today", ["hari ini", "tanggal", "hari itu", "baru-baru ini", "belakangan"], ["今天", "今日", "当天", "日前", "近来", "日"]),
    ("art_cal_week_cycle", ["minggu", "pekan", "siklus", "daur ulang", "rutin", "berkala", "tahunan", "bulanan", "pertengahan bulan", "musim", "sering kali", "sering"], ["周", "星期", "循环", "定期", "中旬", "季", "年", "月", "岁", "往往", "常"]),
    ("art_calendar_clock", ["kalender", "rencana", "jadwal", "agenda", "menunda", "jangka", "periode", "tahap", "selama", "seumur hidup"], ["历", "规划", "计划", "期", "程", "拖", "耽误", "辈子", "终身", "岁月"]),
    ("art_sun_morning", ["pagi", "matahari", "fajar", "terbit", "cerah", "sinar", "cahaya", "tenaga surya"], ["晨", "阳", "日出", "光", "晴", "明", "亮"]),

    # Weather & Nature
    ("art_weather_rain", ["hujan", "badai", "banjir", "basah", "lembap", "terendam", "menyiram", "air"], ["雨", "洪", "淹", "潮湿", "泼", "湿", "淋", "露"]),
    ("art_weather_snow", ["salju", "es", "mencair", "membeku"], ["雪", "冰", "融化", "冻"]),
    ("art_weather_cold", ["dingin", "sejuk", "musim dingin", "jaket bulu", "pemanas"], ["冷", "寒", "冬", "凉", "暖气", "保暖", "羽绒服"]),
    ("art_weather_hot", ["panas", "terik", "sengatan panas", "kering", "kemarau", "api", "kebakaran", "membakar"], ["热", "炎", "暑", "干", "旱", "火", "烧", "燃"]),
    ("art_weather_sunny", ["cerah", "pelangi", "langit", "awan", "angin", "iklim", "cuaca", "atmosfer", "petir", "guntur"], ["晴", "彩虹", "天", "云", "风", "气", "雷", "电", "气候"]),
    ("art_nature_flower", ["bunga", "anggrek", "plum", "taman", "tanaman", "tumbuhan", "pohon", "hutan", "penghijauan", "benih", "panen", "padi", "sawah", "tani", "tanah", "subur", "alam", "ekologi", "lanskap", "pemandangan", "gunung", "bukit", "lereng", "pulau", "pantai", "pesisir", "sungai", "laut"], ["花", "兰", "梅", "树", "林", "草", "植", "木", "绿", "苗", "种", "农", "田", "稻", "土", "壤", "山", "坡", "岛", "海", "岸", "河", "湖", "风", "景", "园", "自然", "生态"]),
    ("art_nature_bird", ["burung", "hewan", "satwa", "binatang", "serigala", "tikus", "semut", "lebah", "hiu", "singa", "ikan", "kucing", "anjing", "memancing", "berkembang biak"], ["鸟", "狼", "鼠", "蚁", "蜂", "鲨", "狮", "鱼", "猫", "狗", "虫", "动", "兽", "繁殖", "野生"]),

    # Food & Drink
    ("art_food_tea", ["teh", "menyeduh", "minuman", "kopi"], ["茶", "泡", "饮", "酒水", "咖啡"]),
    ("art_food_water", ["air", "minum", "sungai", "permukaan air", "limbah", "sumur"], ["水", "井", "渴"]),
    ("art_action_drink", ["minum", "menelan", "mengonsumsi obat"], ["喝", "饮", "服"]),
    ("art_food_noodles", ["mie", "mi"], ["面", "粉"]),
    ("art_food_rice", ["nasi", "beras", "padi", "bakcang", "ronde", "penanak nasi", "makanan pokok"], ["米", "饭", "粽", "汤圆", "粮"]),
    ("art_food_bread", ["roti", "kue", "keripik", "kacang", "camilan"], ["面包", "薯片", "花生", "饼"]),
    ("art_food_cake", ["kue", "manis", "dessert"], ["蛋糕", "甜", "糖"]),
    ("art_food_cup", ["cangkir", "gelas", "porselen", "piring", "mangkuk"], ["杯", "瓷", "盘", "碗"]),
    ("art_food_restaurant", ["restoran", "jamuan", "bersantap", "masakan", "kuliner", "paket menu", "lezat", "selera makan", "mencicipi", "kecap", "cuka", "cabai", "rasa"], ["餐", "宴", "菜", "味", "食", "尝", "酱", "醋", "辣", "胃口", "口感", "可口", "厨"]),
    ("art_action_eat", ["makan", "mencicipi", "nafsu makan", "gizi", "ringan"], ["吃", "食", "尝", "饿", "饱", "清淡"]),

    # Clothing & Accessories
    ("art_cloth_shirt", ["kemeja", "baju", "pakaian", "kaos", "kaus", "rompi", "busana", "lengan baju", "kain", "kapas", "katun"], ["衣", "衫", "背心", "袖", "布", "棉", "服", "穿"]),
    ("art_cloth_coat", ["jaket", "mantel", "hangat"], ["外套", "大衣", "羽绒服"]),
    ("art_cloth_pants", ["celana"], ["裤"]),
    ("art_cloth_skirt", ["rok"], ["裙"]),
    ("art_cloth_shoes", ["sepatu", "menginjak", "berjalan"], ["鞋", "踩", "步"]),
    ("art_cloth_bag", ["tas", "koper", "bagasi", "membawa"], ["包", "箱", "携", "托运"]),
    ("art_cloth_umbrella", ["payung", "berteduh"], ["伞", "避"]),

    # Body, Health & Medicine
    ("art_body_face", ["wajah", "muka", "senyum", "ekspresi", "alis", "jenggot", "berdandan", "gengsi", "penampilan"], ["脸", "面", "容", "眉", "胡", "妆", "笑", "外表"]),
    ("art_body_hair", ["rambut", "mengikat", "mewarnai"], ["发", "扎", "染"]),
    ("art_body_ear", ["telinga", "anting", "mendengar", "suara", "kebisingan", "nada"], ["耳", "听", "声", "音", "噪", "倾听"]),
    ("art_body_mouth", ["mulut", "tenggorokan", "lisan", "ucapan", "membaca nyaring", "meludah", "bicara", "kata", "bahasa"], ["口", "嘴", "嗓", "言", "语", "说", "吐", "朗读", "夸", "叙述", "口头"]),
    ("art_body_nose", ["hidung", "aroma", "bau", "parfum"], ["鼻", "味", "香"]),
    ("art_body_height", ["tinggi", "ukuran", "dimensi", "milimeter", "inci", "volume", "mengukur", "berat", "panjang"], ["高", "尺寸", "寸", "毫米", "体积", "量", "重", "长"]),
    ("art_med_headache", ["sakit", "pusing", "stres", "cemas", "gelisah", "lelah", "mual", "tidak nyaman", "bengkak", "luka", "radang", "pneumonia", "virus", "bakteri", "infeksi", "menular", "gejala", "keracunan", "racun", "demam", "batuk", "obesitas", "rabun", "minus"], ["病", "痛", "疼", "愁", "焦", "疲", "累", "恶", "肿", "伤", "炎", "毒", "菌", "染", "症", "近视", "肥胖", "不适", "中暑"]),
    ("art_med_pharmacy", ["obat", "farmasi", "vitamin", "disinfeksi", "steril", "resep", "disuntik", "suntik", "vaksin"], ["药", "维", "消毒", "医", "打针", "针", "疫苗"]),
    ("art_med_bed_rest", ["istirahat", "tidur", "pulih", "sembuh", "pasien", "hamil", "pijat", "kursi roda", "disabilitas"], ["休", "睡", "康", "复", "患", "孕", "按摩", "轮椅", "残"]),
    ("art_med_healthy", ["sehat", "kesehatan", "imun", "daya tahan", "jantung", "tulang", "sel", "gen", "saraf", "darah", "hati", "usus", "tumbuh kembang", "daya hidup", "usia hidup", "vitalitas", "kuat", "kokoh", "tubuh", "badan"], ["健", "康", "免", "疫", "心", "骨", "细胞", "基因", "神经", "血", "肝", "肠", "发育", "寿命", "活力", "强壮", "结实", "生命力", "身", "体"]),
    ("art_person_dokter", ["dokter", "medis", "pertolongan pertama", "p3k", "menolong"], ["医", "救"]),
    ("art_clean_bath", ["mandi", "bersih", "membersihkan", "menjemur", "pemanas air", "keran"], ["洗", "澡", "清", "净", "晾", "卫生"]),
    ("art_action_sleep", ["tidur", "mengantuk", "malam", "mimpi"], ["睡", "眠", "梦"]),

    # Education, Study & Knowledge
    ("art_edu_book_chinese", ["buku", "baca", "bab", "sastra", "fiksi", "karya", "mengadaptasi", "akhir cerita", "alur", "tema", "kamus", "merevisi", "menulis", "menyunting", "dokumen", "surat kabar", "kolom", "deskripsi", "penulis", "pengarang", "novel", "cerita"], ["书", "读", "章", "文", "编", "写", "稿", "报", "栏", "题", "词", "译", "节", "描", "修订", "作者", "故事"]),
    ("art_edu_notebook", ["catatan", "kartu", "lampiran", "grafik", "formulir", "pesanan", "dokumen"], ["记", "卡", "单", "表", "档", "附", "录"]),
    ("art_edu_pen_pencil", ["pensil", "pena", "tulis", "mencetak", "lem", "selotip"], ["笔", "写", "印", "胶"]),
    ("art_edu_exam_test", ["ujian", "tes", "simulasi", "soal", "menjawab", "memecahkan", "peringkat", "nilai"], ["考", "试", "题", "解", "答", "排", "分", "级"]),
    ("art_edu_school", ["sekolah", "kampus", "universitas", "akademi", "jurusan", "diploma", "penerimaan siswa"], ["校", "院", "系", "科", "招"]),
    ("art_edu_classroom", ["kelas", "les", "bimbingan", "kuliah", "seminar", "membimbing", "mendidik", "mencontohkan"], ["课", "堂", "班", "讲", "教", "育", "导", "示范", "补习"]),
    ("art_edu_study", ["belajar", "giat", "tekun", "riset", "penelitian", "topik", "prinsip", "ilmu", "sains", "astronomi", "geologi", "fisika", "unsur", "otak", "kecerdasan", "jenius", "bakat", "potensi", "menginspirasi", "refleksi", "rasional", "fokus"], ["学", "习", "研", "科", "理", "智", "才", "潜", "启", "思", "专", "脑", "用功", "工夫", "下功夫"]),
    ("art_person_guru", ["guru", "profesor", "pelatih", "konsultan", "ahli", "jagoan"], ["师", "教", "授", "顾", "高", "专"]),
    ("art_person_murid", ["murid", "siswa", "mahasiswa", "anak", "remaja", "keponakan"], ["生", "童", "少", "儿", "侄"]),

    # Family, People & Relationships
    ("art_fam_home", ["rumah", "hunian", "keluarga", "kampung", "desa", "kota", "komunitas", "tetangga", "panti jompo", "bangunan", "konstruksi", "proyek", "jembatan", "menara", "pagoda", "dinding", "toko", "gerai"], ["家", "宅", "户", "村", "镇", "城", "市", "社", "邻", "养老", "建", "桥", "塔", "墙", "店", "工地", "房"]),
    ("art_fam_room", ["kamar", "ruangan", "perabot", "menata", "dekorasi", "ventilasi", "stopkontak", "sakelar", "lampion"], ["室", "屋", "居", "置", "窗", "通风", "插座", "开关", "灯笼"]),
    ("art_fam_table", ["meja", "menata"], ["桌", "摆"]),
    ("art_fam_chair", ["kursi", "duduk"], ["椅", "座"]),
    ("art_fam_father", ["ayah", "bapak", "paman", "tetua", "leluhur"], ["父", "爸", "叔", "长辈", "祖"]),
    ("art_fam_grandfather", ["kakek", "lansia"], ["爷", "老"]),
    ("art_fam_grandmother", ["nenek", "ibu tua"], ["奶", "老太太"]),
    ("art_rel_aunt", ["bibi", "nyonya", "ibu", "induk"], ["姑", "姨", "夫人", "母", "妈"]),
    ("art_rel_uncle", ["paman", "tokoh", "menteri", "hakim", "perdana menteri"], ["叔", "伯", "舅", "人士", "臣", "官", "总理"]),
    ("art_child_boy", ["anak laki", "pangeran", "nakal", "adik laki"], ["男", "子", "王", "淘气", "弟", "哥"]),
    ("art_child_girl", ["anak perempuan", "gadis", "polos", "lugu"], ["女", "妹", "姐", "天真"]),
    ("art_rel_wedding", ["nikah", "pernikahan", "tunangan", "melamar", "menikahi"], ["婚", "娶", "嫁"]),
    ("art_rel_couple", ["pasangan", "cinta", "kesayangan", "akrab", "lembut", "pelukan"], ["爱", "恋", "亲", "柔", "怀", "伴"]),
    ("art_two_friends", ["teman", "rekan", "sahabat", "bersama", "bergaul", "saling", "gotong royong", "bersatu", "kompak", "mendampingi", "kerabat"], ["友", "伴", "同", "互", "团", "陪", "交道", "亲属", "大伙儿"]),
    ("art_rel_neighbor", ["tetangga", "sebelah", "warga", "orang lain", "masyarakat"], ["邻", "隔", "民", "人家", "群"]),
    ("art_rel_care", ["peduli", "kasih", "sayang", "iba", "amal", "donasi", "filantropi", "menolong", "membantu", "mengabdi", "tulus", "moral", "mulia", "doa", "syukur", "haru", "dukungan", "menopang"], ["爱", "疼", "公", "捐", "助", "救", "奉", "德", "尚", "祝", "感", "撑", "诚", "信"]),
    ("art_person_single", ["sendiri", "kesepian", "sepi", "individu", "diri sendiri", "mandiri", "prajurit", "tentara", "tunanetra", "seniman", "idola", "penipu"], ["独", "寂", "个", "自", "兵", "军", "盲", "艺", "偶", "骗"]),

    # Work, Business & Money
    ("art_work_office", ["kantor", "perusahaan", "kerja", "karir", "karier", "posisi", "jabatan", "asisten", "operasional", "pabrik", "berdagang", "bisnis", "melamar kerja", "diterima kerja", "paruh waktu", "tanggung jawab", "jarak jauh"], ["办", "公", "司", "企", "职", "岗", "助", "厂", "商", "录", "兼", "责", "营", "远程"]),
    ("art_work_clipboard", ["aturan", "tata tertib", "disiplin", "standar", "resmi", "kategori", "tingkatan", "membedakan", "menetapkan", "izin", "persetujuan", "perintah", "kompensasi", "garansi", "anggota", "member", "daftar", "umum", "meluas"], ["规", "纪", "律", "正", "类", "级", "区", "确", "许", "命", "补", "保", "会员", "普遍", "表"]),
    ("art_work_gentleman", ["manajer", "direktur", "eksekutif", "resmi", "dermawan", "rendah hati"], ["经", "总", "大", "谦", "尊"]),
    ("art_yuan_currency", ["uang", "gaji", "mahal", "subsidi", "tunjangan", "donasi", "cicilan", "ganti rugi", "tabungan", "bunga bank", "keuntungan", "miskin", "pelit", "harga", "pengorbanan", "pengadaan", "membeli", "bebas biaya"], ["钱", "薪", "贵", "补", "福", "捐", "分期", "赔", "储", "利", "收", "贫", "小气", "价", "购", "免", "费"]),

    # Travel, Transport & Space
    ("art_tour_airport", ["bandara", "pesawat", "penerbangan", "antariksa", "luar angkasa", "orbit", "terbang"], ["机", "航", "空", "飞", "轨"]),
    ("art_tour_flight_ticket", ["tiket", "memesan", "undian"], ["票", "预", "奖"]),
    ("art_tour_passport", ["paspor", "identitas", "imigran", "migrasi", "memegang"], ["护", "证", "移", "持"]),
    ("art_tour_hotel", ["hotel", "penginapan", "tinggal"], ["店", "住", "待"]),
    ("art_tour_travel", ["wisata", "wisatawan", "liburan", "berwisata", "amerika", "oseania", "dunia", "jauh", "jarak tempuh", "sepanjang jalan", "tempat wisata", "provinsi", "barat", "timur", "utara", "selatan", "daerah", "wilayah"], ["游", "旅", "洲", "世", "遥", "路", "程", "名胜", "省", "部", "区", "地"]),
    ("art_trans_car", ["mobil", "kendaraan", "motor", "rem", "roda", "ganti kendaraan"], ["车", "轮", "刹", "倒"]),
    ("art_trans_taxi", ["taksi", "menghadang"], ["出租", "拦"]),
    ("art_trans_train", ["kereta", "bus", "kapal", "dermaga", "menyeberangi", "penumpang"], ["铁", "客车", "船", "码", "渡", "乘客"]),
    ("art_trans_train_station", ["stasiun", "loket", "padat", "antre", "trotoar", "jalanan"], ["站", "窗", "挤", "道", "街"]),
    ("art_trans_go", ["pergi", "berangkat", "maju", "berpindah", "melarikan diri", "kabur", "mundur", "tergesa", "mendorong", "menarik", "sekalian", "mumpung", "melanjutkan"], ["走", "去", "行", "动", "逃", "退", "匆", "流动", "推", "拉", "顺便", "接着"]),

    # Sports, Hobbies & Entertainment
    ("art_sport_running", ["lari", "atletik", "kecepatan", "melaju cepat", "bertenaga", "stamina"], ["跑", "径", "速", "劲", "力"]),
    ("art_sport_swim", ["renang", "loncat indah", "mengapung"], ["游", "跳水", "漂", "浮"]),
    ("art_sport_soccer", ["olahraga", "pertandingan", "turnamen", "kompetisi", "stadion", "lapangan", "senam", "tampil", "strategi", "tim"], ["球", "赛", "竞", "场", "操", "策略", "体"]),
    ("art_sport_fitness", ["kebugaran", "latihan", "kuat", "kekar", "gigih", "daya juang", "berani", "tekad"], ["练", "强", "顽", "勇", "坚", "搏", "健"]),
    ("art_hobby_painting", ["lukis", "seni", "estetika", "indah", "elegan", "halus", "warna", "cerah", "anime", "desain", "model", "modis", "tren", "mutiara", "perhiasan", "komedi", "tradisi", "adat", "upacara", "aktor", "pemeran", "film", "drama"], ["画", "美", "艺", "精", "艳", "动", "款", "时", "珠", "宝", "剧", "俗", "仪", "典", "戏", "相声", "演员", "演"]),
    ("art_digi_music_sing", ["musik", "lagu", "melodi", "irama", "ritme", "mikrofon", "gladi resik", "bernyanyi"], ["音", "歌", "曲", "节", "麦", "排练", "唱"]),
    ("art_digi_camera", ["kamera", "foto", "video", "rekam", "merekam", "citra", "gambar", "adegan", "subtitle", "memperbesar"], ["相", "影", "录", "像", "图", "景", "幕", "放"]),
    ("art_digi_internet", ["internet", "digital", "ai", "kecerdasan buatan", "teknologi", "komputer", "peramban", "memindai", "terhubung", "paten", "mesin", "instrumen", "listrik", "energi", "gangguan", "memperbaiki", "faks", "kompres", "mencari data", "data", "sistem", "aplikasi"], ["网", "数", "智", "技", "机", "器", "电", "能", "扫", "修", "障", "传真", "压", "利", "科", "查找", "查", "软"]),

    # Evaluation, Etiquette, Logic, Position
    ("art_eval_trophy", ["juara", "medali", "emas", "perak", "perunggu", "kehormatan", "reputasi", "terkenal", "gelar", "bangga", "kagum", "prestasi", "berhasil", "menang", "hadiah", "teladan", "terobosan", "akhirnya", "final", "efek", "hasil"], ["奖", "牌", "军", "誉", "名", "豪", "佩", "胜", "成", "榜", "突", "赞", "金", "最终", "效果", "果"]),
    ("art_trophy_celebration", ["selamat", "bahagia", "gembira", "sukacita", "kabar bahagia", "keberuntungan", "imlek", "seremoni", "menggoda", "puas", "lega"], ["喜", "庆", "吉", "拜年", "乐", "痛快", "逗", "欢"]),
    ("art_etq_bow", ["sopan", "hormat", "terima kasih", "syukur", "mengakui salah", "berlutut", "rendah hati", "menyambut", "menjamu", "etiket"], ["礼", "敬", "谢", "感", "认错", "跪", "谦", "招", "待"]),
    ("art_etq_gift", ["hadiah", "donasi", "memberi", "menitipkan", "menerima"], ["礼", "赠", "委", "送", "接受", "收"]),
    ("art_log_question", ["tanya", "ragu", "bingung", "mempertanyakan", "menduga", "mengapa", "petunjuk", "teka-teki", "eksperimen", "eksplorasi", "abstrak", "serba salah"], ["问", "疑", "惑", "猜", "何", "线", "索", "探", "抽", "难"]),
    ("art_mod_wrong", ["salah", "dilarang", "tidak boleh", "menolak", "bahaya", "kacau", "konflik", "serangan", "bencana", "peringatan", "kekerasan", "hambatan", "menghalangi", "mengganggu", "tersingkir", "usang", "rusak", "busuk", "ceroboh", "gagal", "putus asa", "takut", "sedih", "patah semangat", "kehilangan", "negatif", "mencuri", "membunuh", "rapuh", "membatalkan", "batal"], ["错", "禁", "不许", "不得", "不宜", "险", "乱", "冲", "攻", "灾", "警", "暴", "阻", "干", "妨", "淘", "过时", "烂", "马虎", "失", "绝", "恐", "悲", "灰", "丧", "负", "偷", "杀", "脆", "害", "骗", "欺", "取消"]),
    ("art_gram_compare_scale", ["banding", "perbedaan", "proporsi", "poin persentase", "seimbang", "mengatur", "adil", "hakikat", "inti", "elastis", "tepat", "sesuai", "layak", "cukup", "relatif", "arus utama"], ["比", "差", "异", "重", "调", "公", "质", "核", "弹", "恰", "适", "可", "较", "主", "对"]),
    ("art_gram_future", ["masa depan", "impian", "cita-cita", "harapan", "motivasi", "dorongan", "semangat", "gairah", "mendambakan", "menanti", "merindukan", "ekspektasi", "tujuan", "ke depan", "melampaui", "target", "sasaran", "akan segera"], ["未", "梦", "望", "动", "激", "盼", "向", "期", "往后", "超", "潜", "志", "目标", "将要", "将"]),
    ("art_gram_speedometer", ["cepat", "kecepatan", "drastis", "intensitas", "energi", "tenaga", "aktif", "waktu nyata", "frekuensi"], ["速", "快", "幅", "度", "能", "活", "实时", "频", "猛"]),
    ("art_pos_up", ["atas", "puncak", "naik", "ketinggian", "tersebut di atas", "tegak lurus", "mengangkat"], ["上", "顶", "升", "海拔", "高", "垂直", "抬头", "抬", "举"]),
    ("art_pos_down", ["bawah", "turun", "jatuh", "jongkok", "mengubur", "rendah"], ["下", "跌", "降", "蹲", "埋", "低"]),
    ("art_pos_in", ["dalam", "masuk", "menyelinap", "isi", "makna mendalam", "lubuk hati", "pakaian dalam", "di antara"], ["内", "里", "进", "钻", "含", "底", "之间", "间"]),
    ("art_pos_out", ["luar", "keluar", "melepaskan", "memancarkan", "terbuka", "terpapar", "menampakkan", "menyemprot", "menaburkan"], ["外", "出", "释", "散", "开", "露", "喷", "撒", "排", "抛"]),
    ("art_pos_front", ["depan", "sebelumnya", "semula", "dahulu", "awal", "utama"], ["前", "原", "初", "首", "先"]),
    ("art_pos_left", ["kiri", "sebelah", "kedua tepi"], ["左", "旁", "两"]),
    ("art_pos_right", ["kanan", "benar", "tepat sasaran", "setuju", "mengakui"], ["右", "正", "中", "认", "赞", "同"]),
]

# Verify all rules reference existing drawables
for art_name, _, _ in SEMANTIC_RULES:
    assert art_name in AVAILABLE_ARTS, f"Rule references missing drawable: {art_name}"


def match_art(hanzi: str, indo: str):
    """Return best matching art_* drawable name, or None if no confident semantic match."""
    indo_l = indo.lower()
    best = None
    best_score = 0
    for art_name, indo_kws, hz_kws in SEMANTIC_RULES:
        score = 0
        for kw in indo_kws:
            if kw in indo_l:
                score += 3 + (1 if len(kw) >= 5 else 0)
        for kw in hz_kws:
            if kw in hanzi:
                score += 4 + (2 if len(kw) >= 2 else 0)
        if score > best_score:
            best_score = score
            best = art_name
    return best if best_score >= 3 else None


def main():
    start_bab = int(sys.argv[1]) if len(sys.argv) >= 3 else 56
    end_bab = int(sys.argv[2]) if len(sys.argv) >= 3 else 230
    apply_fix = "--apply" in sys.argv

    total_pc = 0
    matched = 0
    unmatched_items = Counter()
    changed_files = 0
    changed_exercises = 0

    for bab in range(start_bab, end_bab + 1):
        files = sorted(glob.glob(os.path.join(REPO_DIR, f"Bab{bab}Stage*Data.kt")))
        for fpath in files:
            txt = open(fpath, encoding="utf-8").read()
            new_txt = txt
            # Find each PICTURE_CHOICE Exercise block
            pattern = re.compile(
                r'(type\s*=\s*ExerciseType\.PICTURE_CHOICE,.*?targetHanzi\s*=\s*"([^"]*)".*?targetTranslation\s*=\s*"([^"]*)".*?pictureOptions\s*=\s*listOf\()(.*?)(\n\s*\))',
                re.DOTALL
            )

            def repl(m):
                nonlocal total_pc, matched, changed_exercises
                prefix, hz, tr, opts_body, suffix = m.groups()
                total_pc += 1
                best_art = match_art(hz, tr)
                if not best_art:
                    unmatched_items[(hz, tr)] += 1
                    return m.group(0)
                matched += 1

                # Replace the isCorrect = true option's R.drawable.art_* with best_art
                # AND ensure no distractor uses best_art (Rule 13: 4 unique drawables)
                opt_lines = opts_body.split("\n")
                used_arts = {best_art}
                new_lines = []
                ex_changed = False
                for line in opt_lines:
                    if "PictureOption(" not in line:
                        new_lines.append(line)
                        continue
                    m_art = re.search(r'R\.drawable\.(art_[a-z0-9_]+)', line)
                    if not m_art:
                        new_lines.append(line)
                        continue
                    cur_art = m_art.group(1)
                    is_correct = bool(re.search(r',\s*true\s*\)', line))
                    if is_correct:
                        if cur_art != best_art:
                            line = line.replace(f"R.drawable.{cur_art}", f"R.drawable.{best_art}")
                            ex_changed = True
                    else:
                        if cur_art in used_arts:
                            # Pick a clean non-colliding distractor drawable
                            for cand in ("art_food_cake", "art_cloth_shoes", "art_nature_flower", "art_food_tea", "art_cloth_umbrella", "art_fam_chair", "art_food_bread", "art_nature_bird"):
                                if cand not in used_arts:
                                    line = line.replace(f"R.drawable.{cur_art}", f"R.drawable.{cand}")
                                    cur_art = cand
                                    ex_changed = True
                                    break
                        used_arts.add(cur_art)
                    new_lines.append(line)
                if ex_changed:
                    changed_exercises += 1
                return prefix + "\n".join(new_lines) + suffix

            new_txt = pattern.sub(repl, txt)
            if apply_fix and new_txt != txt:
                with open(fpath, "w", encoding="utf-8") as f:
                    f.write(new_txt)
                changed_files += 1

    print(f"Range Bab {start_bab}-{end_bab}: total PICTURE_CHOICE={total_pc}, semantically matched={matched} ({matched*100/max(1,total_pc):.1f}%), unmatched={total_pc-matched} ({len(unmatched_items)} unique words).")
    if apply_fix:
        print(f"APPLIED: {changed_files} files updated, {changed_exercises} PICTURE_CHOICE exercises remapped.")
    else:
        print("Top 30 unmatched words:")
        for (hz, tr), cnt in unmatched_items.most_common(30):
            print(f"  {hz} ({tr}) x{cnt}")


if __name__ == "__main__":
    main()
