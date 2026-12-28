#!/usr/bin/env python3
"""
Audit & fix PICTURE_CHOICE semantic imageRes mapping across HSK 1-3 (Bab 1-55)
and HSK 6 Part 2 (Bab 231-275) using the full pool of 127 art_*.webp drawables.

Usage:
  python3 tools/fix_picture_choice_semantics.py --dry-run
  python3 tools/fix_picture_choice_semantics.py --apply --range 1 55
  python3 tools/fix_picture_choice_semantics.py --apply --range 231 275
"""

import argparse
import glob
import os
import re
import sys
from collections import Counter, defaultdict

DRAWABLE_DIR = "app/src/main/res/drawable"
REPO_DIR = "app/src/main/java/com/example/chineselearning/data/repository"

AVAILABLE_ARTS = sorted(
    os.path.splitext(os.path.basename(p))[0]
    for p in glob.glob(os.path.join(DRAWABLE_DIR, "art_*.webp"))
)
AVAILABLE_SET = set(AVAILABLE_ARTS)

# Canonical distractor pool: (indonesian_label, drawable_name)
# Every distractor has a 100% accurate label <-> image pairing.
DISTRACTOR_POOL = [
    ("teh", "art_food_tea"),
    ("sepatu", "art_cloth_shoes"),
    ("payung", "art_cloth_umbrella"),
    ("nasi", "art_food_rice"),
    ("mi", "art_food_noodles"),
    ("roti", "art_food_bread"),
    ("kue", "art_food_cake"),
    ("tomat", "art_food_tomato"),
    ("air", "art_food_water"),
    ("cangkir", "art_food_cup"),
    ("tas", "art_cloth_bag"),
    ("mantel", "art_cloth_coat"),
    ("celana", "art_cloth_pants"),
    ("kemeja", "art_cloth_shirt"),
    ("rok", "art_cloth_skirt"),
    ("sarung tangan", "art_cloth_gloves"),
    ("jam tangan", "art_acc_wristwatch"),
    ("kamera", "art_digi_camera"),
    ("komputer", "art_work_computer"),
    ("mobil", "art_trans_car"),
    ("kereta", "art_trans_train"),
    ("taksi", "art_trans_taxi"),
    ("bunga", "art_nature_flower"),
    ("burung", "art_nature_bird"),
    ("kursi", "art_fam_chair"),
    ("meja", "art_fam_table"),
    ("rumah", "art_fam_home"),
    ("buku", "art_edu_book_chinese"),
    ("pensil", "art_edu_pen_pencil"),
    ("buku catatan", "art_edu_notebook"),
    ("hadiah", "art_etq_gift"),
    ("piala", "art_eval_trophy"),
    ("paspor", "art_tour_passport"),
    ("hotel", "art_tour_hotel"),
    ("bandara", "art_tour_airport"),
    ("dokter", "art_person_dokter"),
    ("guru", "art_person_guru"),
    ("pilot", "art_person_pilot"),
    ("polisi", "art_law_police_station"),
    ("apotek", "art_med_pharmacy"),
    ("uang", "art_yuan_currency"),
    ("hujan", "art_weather_rain"),
    ("salju", "art_weather_snow"),
    ("cerah", "art_weather_sunny"),
    ("sepak bola", "art_sport_soccer"),
    ("berenang", "art_sport_swim"),
    ("berlari", "art_sport_running"),
    ("melukis", "art_hobby_painting"),
    ("angpao", "art_cul_hongbao"),
]

# Semantic mapping rules ordered from most specific to broader thematic matches.
# Each entry: (art_name, list_of_indonesian_keywords, list_of_hanzi_keywords)
SEMANTIC_RULES = [
    # --- Batch #19 Part 1 (7 new HSK 6 concrete assets) ---
    ("art_digi_communication", ["komunikasi", "telekomunikasi", "sinyal", "jaringan", "siaran", "transmisi", "menghubungi", "kontak", "pesan"], ["通讯", "通信", "电信", "信号", "联络", "联系", "传播", "传达", "信息"]),
    ("art_toy_doll", ["boneka", "mainan", "wayang", "figur", "patung mainan"], ["玩具", "娃娃", "玩偶", "木偶", "布娃娃"]),
    ("art_nature_turtle", ["kura-kura", "penyu"], ["乌龟", "龟", "海龟", "甲鱼"]),
    ("art_person_king", ["raja", "kerajaan", "kaisar", "ratu", "pangeran", "putri raja", "monarki", "dinasti", "istana"], ["国王", "皇帝", "帝王", "君主", "王国", "王朝", "王子", "王后", "皇宫"]),
    ("art_work_materials", ["bahan baku", "material", "bahan", "materi", "sumber daya", "logistik", "perlengkapan", "persediaan", "komponen"], ["材料", "原料", "原材料", "物资", "素材", "资料", "资源", "器材"]),
    ("art_action_fight", ["bertarung", "bertinju", "pertarungan", "berkelahi", "perkelahian", "konflik", "berjuang", "perjuangan", "perang", "tempur", "bertempur", "melawan", "perlawanan", "tinju"], ["打架", "战斗", "斗争", "搏斗", "拳击", "冲突", "抗争", "对抗", "战争", "战役", "反抗", "奋战"]),
    ("art_biz_merger", ["merger", "penggabungan", "menggabungkan", "akuisisi", "konsolidasi", "aliansi", "kemitraan", "bergabung"], ["合并", "并购", "兼并", "收购", "联合", "整合", "重组"]),

    # --- Batch #17 Part 2B + Batch #18 Prioritas 1 (14 new assets) ---
    ("art_art_actor", ["aktor", "aktris", "pemeran", "komedi", "xiangsheng", "pertunjukan", "pementasan", "teater", "drama", "panggung"], ["演员", "喜剧", "相声", "演出", "戏剧", "舞台", "表演"]),
    ("art_eco_recycle", ["plastik", "daur ulang", "rendah karbon", "ramah lingkungan", "ekologi", "lingkungan hidup", "terbarukan", "hemat energi"], ["塑料", "回收", "低碳", "环保", "循环", "生态", "节能"]),
    ("art_search_magnifier", ["mencari data", "mengeksplorasi", "menjelajahi", "petunjuk", "jejak", "menyelidiki", "investigasi", "survei"], ["查找", "探索", "线索", "调查", "调研", "研究", "侦察"]),
    ("art_tech_ai_robot", ["kecerdasan buatan", "digitalisasi", "teknologi tinggi", "mesin", "robot", "otomatis", "algoritma", "perangkat"], ["人工智能", "数字化", "高新技术", "机械", "机器人", "自动", "智能"]),
    ("art_space_rocket", ["luar angkasa", "antariksa", "orbit", "astronomi", "satelit", "planet", "roket", "galaksi", "alam semesta"], ["太空", "轨道", "天文", "卫星", "航天", "宇宙", "火箭", "星球"]),
    ("art_pos_back", ["belakang", "di belakang", "mundur", "kembali", "setelah", "nanti"], ["后", "后面", "后边", "背后", "后退", "往后"]),
    ("art_num_digits", ["angka", "nomor", "bilangan", "satu", "dua", "tiga", "empat", "lima", "enam", "tujuh", "delapan", "sembilan", "sepuluh", "seratus", "seribu", "puluh", "ribu", "juta", "menghitung", "jumlah"], ["数", "数字", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十", "百", "千", "万", "零", "两", "几", "多少"]),
    ("art_gram_pointer_near", ["ini", "di sini", "begini", "seperti ini", "dekat"], ["这", "这个", "这里", "这儿", "这样", "这么", "这些", "近"]),
    ("art_gram_pointer_far", ["itu", "di sana", "begitu", "seperti itu", "jauh"], ["那", "那个", "那里", "那儿", "那样", "那么", "那些", "远"]),
    ("art_action_listen", ["dengar", "mendengar", "mendengarkan", "menyimak", "audio", "suara"], ["听", "倾听", "听见", "听说", "听懂", "听力"]),
    ("art_action_search", ["cari", "mencari", "menemukan", "temu", "mencari tahu"], ["找", "寻找", "找到", "查", "探寻"]),
    ("art_action_think", ["pikir", "berpikir", "memikirkan", "ingat", "mengingat", "merenung", "ide", "gagasan", "pendapat"], ["想", "思考", "想法", "思念", "记", "念", "意见", "观念"]),
    ("art_emotion_like", ["suka", "menyukai", "cinta", "mencintai", "sayang", "gemar", "favorit", "kagum", "tertarik"], ["喜欢", "爱", "热爱", "爱好", "喜爱", "满意", "欣赏"]),
    ("art_eval_check_correct", ["benar", "betul", "tepat", "cocok", "sesuai", "setuju", "ya", "iya", "oke", "baik", "lulus", "berhasil", "sukses"], ["对", "正确", "准确", "是", "行", "好", "同意", "赞同", "通过", "合格"]),

    # --- Batch #18 (2 new assets): Target Goal & Author ---
    ("art_target_goal", ["target", "tujuan", "sasaran", "visi", "misi", "cita-cita", "impian", "fokus", "tepat sasaran", "mencapai", "tercapai", "titik akhir", "garis akhir"], ["目标", "目的", "理想", "梦想", "实现", "达到", "终点", "瞄准", "精准"]),
    ("art_edu_author", ["penulis", "pengarang", "pencipta", "karya tulis", "menulis buku", "mengarang", "sastrawan", "penyair", "penerbit", "wartawan", "jurnalis"], ["作者", "作家", "作品", "文学", "小说", "文章", "诗", "出版", "记者"]),

    # --- Batch #16 & Batch #17 Part 1: Expressions, Emotions, Social & Cashier ---
    ("art_expr_hey_oh", ["hai", "hei", "oh", "halo", "panggil", "memanggil", "menegur", "menyapa", "sapaan", "sebutan"], ["喂", "嘿", "嗨", "哎", "呀", "称呼", "招呼"]),
    ("art_expr_oh_my", ["ya ampun", "aduh", "astaga", "waduh", "celaka", "gawat", "wahai"], ["哎呀", "天哪", "糟糕", "糟了", "哎哟"]),
    ("art_expr_sigh", ["menghela napas", "hela napas", "sayang sekali", "disayangkan", "menyesal", "penyesalan", "pasrah", "kecewa", "sedih", "murung", "pesimis"], ["唉", "叹气", "可惜", "遗憾", "后悔", "无奈", "失望", "悲观", "难过", "伤心"]),
    ("art_expr_wow", ["wah", "wow", "luar biasa", "menakjubkan", "kagum", "mengagumkan", "hebat", "keren", "spektakuler", "memukau", "fantastis"], ["哇", "太棒", "了不起", "精彩", "惊叹", "神奇", "出色", "佩服", "赞叹"]),
    ("art_expr_hmm_think", ["hmm", "berpikir", "memikirkan", "merenung", "pertimbangan", "mempertimbangkan", "ragu", "bimbang", "bingung", "merasa", "berpendapat", "kognisi", "analisis", "menganalisis", "menimbang"], ["嗯", "想", "思考", "考虑", "觉得", "以为", "怀疑", "犹豫", "琢磨", "分析", "认知", "衡量"]),
    ("art_expr_shh_quiet", ["sst", "diam", "tenang", "hening", "sunyi", "sepi", "jangan berisik", "rahasia", "berbisik", "sabar"], ["嘘", "安静", "静", "沉默", "秘密", "小声", "悄悄", "冷静"]),
    ("art_expr_cheer_yay", ["hore", "yeay", "semangat", "ayo", "sorak", "bersorak", "ceria", "gembira", "bahagia", "senang", "antusias", "lah", "deh", "dong"], ["加油", "太好了", "高兴", "开心", "快乐", "兴奋", "激动", "欢呼", "啦", "嘛", "哈哈"]),
    ("art_expr_oops_sorry", ["ups", "maaf", "meminta maaf", "mohon maaf", "ceroboh", "lupa", "malu", "canggung", "tidak sengaja"], ["对不起", "抱歉", "不好意思", "原谅", "粗心", "害羞", "尴尬", "失误"]),
    ("art_emotion_surprise", ["terkejut", "kaget", "heran", "terheran-heran", "kejutan", "mengejutkan", "tidak disangka", "tiba-tiba", "mendadak", "aneh", "ajaib"], ["惊讶", "吃惊", "大吃一惊", "惊喜", "震惊", "意外", "奇怪", "居然", "竟然", "突然"]),
    ("art_emotion_worry", ["khawatir", "cemas", "gelisah", "takut", "waswas", "tegang", "stres", "panik", "gugup", "risau", "prihatin"], ["担心", "着急", "焦虑", "紧张", "害怕", "怕", "恐慌", "不安", "忧虑", "烦恼"]),
    ("art_social_party", ["pesta", "berkumpul", "kumpul-kumpul", "reuni", "perayaan", "merayakan", "jamuan", "ulang tahun", "meriah", "bersulang"], ["聚会", "派对", "晚会", "庆祝", "干杯", "宴会", "聚餐"]),
    ("art_social_discussion", ["diskusi", "berdiskusi", "rapat", "musyawarah", "berunding", "negosiasi", "debat", "berdebat", "tukar pikiran", "berkomunikasi", "komunikasi", "ngobrol", "berbincang", "wawancara", "konsultasi", "konferensi", "koordinasi"], ["讨论", "商量", "交流", "沟通", "开会", "会议", "谈判", "辩论", "聊天", "谈话", "采访", "协调"]),
    ("art_pay_cashier", ["kasir", "bayar", "membayar", "pembayaran", "transaksi", "struk", "nota", "tagihan", "bon", "memungut biaya", "kembalian", "tunai", "kartu kredit"], ["收银", "付款", "付钱", "结账", "买单", "消费", "支付", "账单", "发票", "刷卡", "现金", "找钱", "收取"]),

    # --- Body parts ---
    ("art_body_ear", ["telinga", "kuping"], ["耳朵", "耳"]),
    ("art_body_face", ["wajah", "muka", "ekspresi", "raut"], ["脸", "面孔", "表情", "面貌", "模样"]),
    ("art_body_hair", ["rambut", "potong rambut", "sisir"], ["头发", "理发", "发"]),
    ("art_body_height", ["tinggi badan", "postur", "bertubuh tinggi", "pendek", "gemuk", "kurus"], ["身高", "个子", "矮", "胖", "瘦"]),
    ("art_body_mouth", ["mulut", "bibir", "gigi", "lidah", "bicara", "berkata", "ucap", "ngobrol", "suara", "teriak", "diam", "senyum", "tertawa", "menangis"], ["嘴", "口", "牙", "舌", "说", "话", "笑", "哭", "喊", "叫", "讲", "谈", "聊"]),
    ("art_body_nose", ["hidung", "mencium bau", "aroma", "bau", "harum", "wangi"], ["鼻子", "鼻", "闻", "香", "臭"]),

    # --- Actions / Daily routines ---
    ("art_action_drink", ["minum", "haus", "teguk", "mabuk"], ["喝", "饮", "渴", "醉"]),
    ("art_action_eat", ["makan", "lapar", "kenyang", "sarapan", "makan siang", "makan malam", "cicip", "kunyah", "telan", "gigit"], ["吃", "饿", "饱", "尝", "咬", "吞", "饭"]),
    ("art_action_sleep", ["tidur", "mengantuk", "bangun tidur", "mimpi", "istirahat", "baring", "lelap", "insomnia"], ["睡", "困", "梦", "躺", "醒", "失眠"]),
    ("art_clean_bath", ["mandi", "cuci", "bersih", "sabun", "handuk", "sikat", "rapi", "kotor", "sampah", "sapu", "lap"], ["洗澡", "洗", "干净", "脏", "擦", "扫", "刷", "肥皂", "毛巾"]),

    # --- Accessories & Clothing ---
    ("art_acc_wristwatch", ["jam tangan", "arloji", "gelang", "cincin", "perhiasan", "aksesoris"], ["手表", "表", "戒指", "项链", "饰品"]),
    ("art_cloth_bag", ["tas", "ransel", "koper", "kantong", "dompet", "bungkus"], ["包", "书包", "钱包", "袋", "行李", "箱"]),
    ("art_cloth_coat", ["mantel", "jaket", "jas", "baju hangat", "sweter", "pakaian", "baju", "busana", "seragam", "pakai baju", "mengenakan"], ["大衣", "外套", "毛衣", "衣服", "服装", "穿", "西服"]),
    ("art_cloth_gloves", ["sarung tangan", "syal", "topi"], ["手套", "围巾", "帽子"]),
    ("art_cloth_pants", ["celana", "jeans", "celana panjang", "celana pendek"], ["裤子", "牛仔裤", "短裤"]),
    ("art_cloth_shirt", ["kemeja", "kaos", "t-shirt", "blus"], ["衬衫", "T恤", "上衣"]),
    ("art_cloth_shoes", ["sepatu", "sandal", "kaus kaki", "boot", "injak"], ["鞋", "袜子", "靴"]),
    ("art_cloth_skirt", ["rok", "gaun", "dress"], ["裙子", "连衣裙"]),
    ("art_cloth_umbrella", ["payung", "jas hujan", "teduh"], ["伞", "雨伞", "雨衣"]),

    # --- Food & Drink ---
    ("art_food_bread", ["roti", "sandwich", "biskuit", "kue kering", "tepung", "gandum"], ["面包", "饼干", "面粉", "三明治"]),
    ("art_food_cake", ["kue", "tart", "dessert", "manis", "cokelat", "permen", "es krim", "gula", "madu"], ["蛋糕", "甜", "糖", "巧克力", "冰淇淋", "点心"]),
    ("art_food_chinese_cuisine", ["masakan", "hidangan", "lauk", "sayur", "daging", "ikan", "sup", "goreng", "rebus", "panggang", "pangsit", "dumpling", "sumpit", "kecap", "saus", "bumbu", "pedas", "asin", "asam", "lezat", "enak", "memasak", "koki", "dapur"], ["菜", "肉", "鱼", "汤", "饺子", "包子", "筷子", "酱", "辣", "咸", "酸", "好吃", "美味", "做饭", "炒", "煮", "烤", "厨"]),
    ("art_food_cup", ["cangkir", "gelas", "botol", "mangkuk", "piring", "teko"], ["杯", "瓶", "碗", "盘", "壶"]),
    ("art_food_noodles", ["mi", "mie", "bakmi", "bihun", "spageti", "pasta"], ["面条", "拉面", "米粉"]),
    ("art_food_restaurant", ["restoran", "rumah makan", "kafe", "warung", "kantin", "pesan makanan", "pelayan", "menu", "jamuan", "pesta makan"], ["饭馆", "餐厅", "饭店", "咖啡馆", "食堂", "菜单", "服务员", "宴"]),
    ("art_food_rice", ["nasi", "beras", "bubur", "padi", "gandum", "biji", "bulir", "butir", "panen", "pertanian", "petani", "sawah"], ["米饭", "大米", "粥", "稻", "粮", "粒", "农"]),
    ("art_food_straw", ["sedotan", "jus", "minuman", "kopi", "susu", "soda", "bir", "anggur", "alkohol", "arak"], ["吸管", "果汁", "饮料", "咖啡", "牛奶", "啤酒", "酒", "汽水"]),
    ("art_food_tea", ["teh", "daun teh", "kedai teh"], ["茶", "绿茶", "红茶"]),
    ("art_food_tomato", ["tomat", "buah", "apel", "pisang", "jeruk", "semangka", "anggur", "stroberi", "mangga", "sayuran", "wortel", "kentang", "bawang", "segar"], ["西红柿", "番茄", "水果", "苹果", "香蕉", "西瓜", "葡萄", "草莓", "蔬菜", "新鲜", "瓜", "果"]),
    ("art_food_water", ["air", "sungai", "danau", "laut", "samudra", "pantai", "gelombang", "ombak", "banjir", "mengalir", "basah", "kering", "es", "embun", "mata air"], ["水", "河", "湖", "海", "洋", "浪", "流", "湿", "干", "冰", "泉", "江"]),

    # --- Family & People ---
    ("art_child_boy", ["anak laki-laki", "pemuda", "remaja", "putra", "adik laki-laki", "kakak laki-laki", "anak kecil", "bocah", "bayi", "anak-anak", "kanak-kanak", "anak di bawah umur"], ["男孩", "儿子", "弟弟", "哥哥", "少年", "婴儿", "儿童", "孩子", "未成年"]),
    ("art_child_girl", ["anak perempuan", "gadis", "putri", "adik perempuan", "kakak perempuan", "wanita muda"], ["女孩", "女儿", "妹妹", "姐姐", "姑娘", "少女"]),
    ("art_fam_father", ["ayah", "bapak", "papa", "orang tua", "kepala keluarga"], ["爸爸", "父亲", "父", "家长"]),
    ("art_fam_grandfather", ["kakek", "orang tua", "lansia", "usia lanjut", "sepuh", "generasi tua", "leluhur", "nenek moyang"], ["爷爷", "外公", "老人", "老年", "祖", "长辈"]),
    ("art_fam_grandmother", ["nenek", "ibu", "mama", "bunda", "wanita", "perempuan"], ["奶奶", "外婆", "妈妈", "母亲", "母", "妇", "女"]),
    ("art_rel_aunt", ["bibi", "tante"], ["阿姨", "姑", "姨", "婶"]),
    ("art_rel_uncle", ["paman", "om"], ["叔叔", "舅", "伯"]),
    ("art_rel_couple", ["pasangan", "suami", "istri", "pacar", "kekasih", "cinta", "jatuh cinta", "romantis", "berkencan", "menyayangi"], ["夫妻", "丈夫", "妻子", "爱人", "恋", "爱", "情侣", "约会", "亲爱"]),
    ("art_rel_wedding", ["menikah", "pernikahan", "pengantin", "kawin", "bercerai", "cerai"], ["结婚", "婚礼", "婚", "嫁", "娶", "离婚"]),
    ("art_rel_care", ["peduli", "perhatian", "merawat", "menjaga", "mengasuh", "kasih sayang", "tolong", "bantu", "membantu", "dukungan", "mendukung", "empati", "ramah", "hangat", "sabar", "baik hati", "tulus"], ["关爱", "关怀", "照顾", "关心", "帮", "助", "支持", "热情", "好客", "温柔", "善良", "体贴", "暖"]),
    ("art_rel_handshake", ["jabat tangan", "salam", "halo", "selamat datang", "kerja sama", "bekerja sama", "mitra", "rekan", "sepakat", "kesepakatan", "perjanjian", "kontrak", "negosiasi", "berdamai", "harmonis", "kompromi", "percaya", "kepercayaan"], ["握手", "你好", "欢迎", "合作", "伙伴", "协议", "合同", "谈判", "和谐", "信任", "同意", "答应"]),
    ("art_rel_neighbor", ["tetangga", "komunitas", "warga", "masyarakat", "penduduk", "lingkungan sekitar", "rumah tangga", "setiap keluarga"], ["邻居", "社区", "居民", "群众", "百姓", "众人", "家家户户", "市民"]),
    ("art_two_friends", ["teman", "sahabat", "kawan", "berteman", "berkumpul", "reuni", "bersama", "berinteraksi", "bergaul", "hubungan", "sosial", "kenal", "mengenal", "perkenalan", "akrab"], ["朋友", "伙伴", "同学", "认识", "交往", "关系", "聚会", "一起", "互相", "彼此", "伴"]),
    ("art_person_single", ["sendiri", "sendirian", "individu", "pribadi", "diri sendiri", "seseorang", "manusia", "orang", "karakter", "kepribadian", "mandiri", "kesepian", "jomblo"], ["自己", "个人", "单独", "独自", "独立", "孤独", "人", "身", "自言自语"]),
    ("art_person_dokter", ["dokter", "perawat", "medis", "tabib"], ["医生", "大夫", "护士", "医师"]),
    ("art_person_flight_attendant", ["pramugari", "pramugara", "awak kabin", "pelayanan"], ["空姐", "乘务员", "服务"]),
    ("art_person_guru", ["guru", "dosen", "pengajar", "profesor", "mentor", "pelatih", "mengajar", "membimbing", "mendidik", "ahli", "pakar", "ilmuwan", "peneliti", "cendekiawan"], ["老师", "教师", "教授", "教练", "教", "指导", "专家", "学者", "科学家"]),
    ("art_person_murid", ["murid", "siswa", "mahasiswa", "pelajar", "peserta didik", "lulusan", "alumni"], ["学生", "同学", "学员", "毕业生"]),
    ("art_person_pilot", ["pilot", "penerbang", "kapten", "awak pesawat", "astronot"], ["飞行员", "机长", "宇航员"]),
    ("art_work_gentleman", ["tuan", "bapak", "pria", "laki-laki", "manajer", "direktur", "bos", "pemimpin", "atasan", "ketua", "presiden", "pejabat", "pegawai", "karyawan", "staf", "profesional"], ["先生", "男", "经理", "老板", "领导", "上级", "主席", "总统", "官员", "职员", "员工"]),

    # --- Home & Furniture ---
    ("art_fam_chair", ["kursi", "sofa", "bangku", "duduk", "tempat duduk"], ["椅子", "沙发", "凳子", "坐", "座"]),
    ("art_fam_table", ["meja", "lemari", "rak", "perabot", "furnitur", "lampu", "jendela", "pintu", "kunci"], ["桌子", "柜子", "家具", "灯", "窗", "门", "钥匙"]),
    ("art_fam_room", ["kamar", "ruangan", "ruang tamu", "kamar tidur", "kamar mandi", "lantai", "dinding", "atap", "balkon", "tangga", "lift", "apartemen", "sewa rumah"], ["房间", "卧室", "客厅", "屋", "楼", "墙", "电梯", "公寓", "租"]),
    ("art_fam_home", ["rumah", "keluarga", "kampung halaman", "pulang", "tinggal", "menetap", "alamat", "domisili", "halaman"], ["家", "家庭", "家乡", "回", "住", "地址", "院子"]),

    # --- City & Places ---
    ("art_city_construction", ["bangunan", "gedung", "membangun", "konstruksi", "proyek", "pabrik", "industri", "arsitektur", "jembatan", "infrastruktur", "renovasi", "perbaikan", "memperbaiki", "mesin", "teknik", "rekayasa"], ["建筑", "建设", "建", "工程", "工厂", "工业", "桥", "修", "机器", "设备", "制造", "生产"]),
    ("art_city_plaza", ["kota", "alun-alun", "taman", "jalan raya", "jalan", "persimpangan", "pusat kota", "keramaian", "ramai", "penuh sesak", "pemandangan kota", "ibu kota", "daerah", "wilayah", "kawasan", "tempat", "lokasi"], ["城市", "市", "广场", "公园", "街", "路", "首都", "热闹", "人山人海", "地区", "区域", "地方", "场所"]),
    ("art_city_village", ["desa", "pedesaan", "kampung", "alam", "gunung", "puncak", "bukit", "hutan", "pohon", "rumput", "ladang", "pulau", "lembah", "gua", "tanah", "bumi", "lingkungan", "ekologi", "kutub", "antartika"], ["村", "农村", "乡", "自然", "山", "峰", "森林", "树", "草", "岛", "土", "地", "环境", "生态", "北极", "南极"]),

    # --- Education & Learning ---
    ("art_edu_book_chinese", ["buku", "kamus", "novel", "majalah", "koran", "baca", "membaca", "artikel", "karangan", "sastra", "puisi", "cerita", "idiom", "chengyu", "kosakata", "bahasa", "mandarin", "hanzi", "huruf", "kata", "kalimat", "tata bahasa", "terjemah", "perpustakaan", "penerbit"], ["书", "词典", "小说", "杂志", "报纸", "读", "阅读", "文章", "文学", "诗", "故事", "成语", "词", "语言", "汉语", "中文", "字", "句", "语法", "翻译", "图书馆"]),
    ("art_edu_classroom", ["kelas", "ruang kelas", "pelajaran", "mata pelajaran", "kuliah", "kursus", "pelatihan", "seminar", "presentasi", "ceramah", "diskusi", "papan tulis"], ["教室", "课", "课程", "讲座", "培训", "讨论", "黑板"]),
    ("art_edu_exam_test", ["ujian", "tes", "ulangan", "nilai", "skor", "lulus", "gagal ujian", "evaluasi", "penilaian", "standar", "kriteria", "kualitas", "verifikasi", "uji coba", "eksperimen", "survei"], ["考试", "考", "测验", "成绩", "分数", "及格", "评价", "标准", "质量", "实验", "检验", "调查"]),
    ("art_edu_notebook", ["buku catatan", "catatan", "mencatat", "diari", "buku harian", "daftar", "ringkasan", "poin penting", "arsip", "dokumen", "berkas", "formulir", "surat", "pesan tertulis"], ["笔记本", "笔记", "记录", "日记", "清单", "要点", "档案", "文件", "表格", "信", "封"]),
    ("art_edu_pen_pencil", ["pensil", "pulpen", "pena", "menulis", "tulis", "tanda tangan", "menggambar", "coret", "edit", "sunting", "revisi", "hapus"], ["笔", "铅笔", "钢笔", "写", "签名", "修改", "删"]),
    ("art_edu_school", ["sekolah", "universitas", "kampus", "akademi", "institut", "pendidikan", "jurusan", "fakultas", "asrama", "beasiswa"], ["学校", "大学", "学院", "校园", "教育", "专业", "宿舍", "奖学金"]),
    ("art_edu_study", ["belajar", "mempelajari", "studi", "mengulang", "hafal", "latihan", "berlatih", "pengetahuan", "ilmu", "wawasan", "memahami", "paham", "mengerti", "kognisi", "berpikir", "pemikiran", "analisis", "menganalisis", "penelitian", "meneliti", "riset", "pintar", "cerdas", "bijak", "mahir", "menguasai", "inspirasi", "hikmah"], ["学习", "学", "复习", "预习", "练习", "知识", "懂", "理解", "认知", "思考", "思维", "分析", "研究", "聪明", "智慧", "精通", "掌握", "启示"]),

    # --- Digital & Media & Hobby ---
    ("art_digi_camera", ["kamera", "foto", "memotret", "rekam", "merekam", "video", "film", "bioskop", "televisi", "tv", "layar", "siaran", "berita", "media", "wartawan", "jurnalis", "iklan"], ["相机", "照相", "照片", "拍", "摄像", "录像", "电影", "电视", "屏幕", "新闻", "媒体", "记者", "广告"]),
    ("art_digi_internet", ["internet", "online", "daring", "situs", "web", "jaringan", "wifi", "ponsel", "hp", "telepon", "aplikasi", "pesan", "email", "surel", "digital", "sinyal", "unduh", "unggah", "cari di internet", "informasi", "data", "teknologi"], ["网", "互联网", "手机", "电话", "短信", "邮件", "信息", "数据", "科技", "技术", "软件", "信号", "下载", "搜索"]),
    ("art_digi_music_sing", ["musik", "lagu", "menyanyi", "nyanyi", "konser", "alat musik", "piano", "gitar", "biola", "merdu", "nada", "irama", "suara merdu", "menari", "tarian", "panggung", "pertunjukan", "akting", "aktor", "penyanyi", "seniman", "berbakat"], ["音乐", "歌", "唱", "钢琴", "吉他", "动听", "节奏", "舞", "演出", "表演", "演员", "歌手", "多才多艺", "艺"]),
    ("art_hobby_painting", ["melukis", "lukisan", "gambar", "seni", "warna", "merah", "biru", "hijau", "kuning", "putih", "hitam", "indah", "cantik", "estetika", "desain", "merancang", "kreatif", "karya", "pameran", "museum"], ["画", "美术", "艺术", "颜色", "红", "蓝", "绿", "黄", "白", "黑", "美", "漂亮", "设计", "创意", "作品", "展览", "博物馆"]),

    # --- Etiquette, Culture & Evaluation ---
    ("art_cul_hongbao", ["angpao", "imlek", "tahun baru", "festival", "perayaan", "tradisi", "budaya", "adat", "kebiasaan", "sejarah", "klasik", "warisan", "kuno"], ["红包", "春节", "新年", "节日", "传统", "文化", "习俗", "历史", "古", "典故"]),
    ("art_etq_bow", ["membungkuk", "hormat", "menghormati", "sopan", "santun", "etika", "terima kasih", "maaf", "meminta maaf", "permisi", "selamat tinggal", "sampai jumpa", "rendah hati", "patuh", "tata krama"], ["鞠躬", "尊重", "礼貌", "谢谢", "感谢", "对不起", "抱歉", "再见", "谦虚", "礼"]),
    ("art_etq_gift", ["hadiah", "kado", "memberi", "pemberian", "oleh-oleh", "sumbangan", "donasi", "bonus", "hadiah kejutan", "berbagi"], ["礼物", "送", "赠", "捐", "奖品", "分享"]),
    ("art_eval_trophy", ["piala", "juara", "menang", "kemenangan", "prestasi", "sukses", "berhasil", "keberhasilan", "penghargaan", "unggul", "terbaik", "nomor satu", "puncak", "target", "tujuan", "tercapai", "rekor", "kompetisi", "lomba", "pertandingan"], ["奖杯", "冠军", "赢", "胜利", "成就", "成功", "优秀", "第一", "奖", "目标", "纪录", "比赛", "竞争", "夺取", "高峰"]),
    ("art_trophy_celebration", ["rayakan", "merayakan", "selamat", "hore", "gembira", "bahagia", "senang", "ceria", "semangat", "antusias", "bangga", "puas", "lancar", "beruntung", "nasib baik", "harapan", "optimis", "impian", "cita-cita"], ["庆祝", "祝贺", "恭喜", "高兴", "开心", "快乐", "幸福", "兴奋", "激动", "骄傲", "满意", "顺利", "一帆风顺", "幸运", "希望", "梦想", "理想", "太棒"]),

    # --- Grammar / Logic / Abstract ---
    ("art_gram_compare_scale", ["banding", "membandingkan", "perbandingan", "timbang", "menimbang", "imbang", "seimbang", "adil", "keadilan", "setara", "sama", "serupa", "mirip", "berbeda", "perbedaan", "lebih", "kurang", "berat", "ringan", "ukur", "ukuran", "nilai", "prioritas", "utama", "penting", "krusial", "objektif", "rasional"], ["比", "比较", "衡量", "平衡", "公平", "公正", "平等", "一样", "相同", "一模一样", "同类", "不同", "区别", "差异", "重", "轻", "优先", "重要", "至关重要", "关键", "客观"]),
    ("art_gram_future", ["masa depan", "akan", "rencana", "merencanakan", "prospek", "tren", "arah", "visi", "tujuan akhir", "maju", "berkembang", "kemajuan", "perkembangan", "inovasi", "memulai", "membuka", "meluncurkan", "mendorong", "lanjut", "berikutnya", "terus"], ["未来", "将来", "计划", "前景", "趋势", "方向", "前进", "发展", "进步", "创新", "开创", "开启", "启动", "推行", "继续", "以后", "终点"]),
    ("art_gram_podium", ["pidato", "berpidato", "presentasi", "pengumuman", "mengumumkan", "deklarasi", "pernyataan", "pendapat", "opini", "argumen", "debat", "mengusulkan", "usulan", "saran", "menyarankan", "rekomendasi", "menjelaskan", "memperkenalkan", "melaporkan", "laporan", "konferensi", "rapat", "pertemuan", "sidang"], ["演讲", "发言", "宣布", "声明", "观点", "意见", "看法", "建议", "推荐", "解释", "说明", "介绍", "报告", "会议", "开会"]),
    ("art_gram_speedometer", ["cepat", "kecepatan", "kilat", "segera", "langsung", "mendadak", "tiba-tiba", "lambat", "pelan", "efisien", "efisiensi", "produktivitas", "intensitas", "tingkat", "derajat", "level", "skala", "suhu", "panas", "populer", "tren panas"], ["快", "速度", "迅速", "立刻", "马上", "突然", "慢", "效率", "程度", "层次", "热度", "急"]),
    ("art_log_question", ["tanya", "bertanya", "pertanyaan", "masalah", "persoalan", "mengapa", "kenapa", "apa", "siapa", "di mana", "kapan", "bagaimana", "berapa", "bingung", "ragu", "keraguan", "heran", "kaget", "terkejut", "penasaran", "misteri", "teka-teki", "alasan", "sebab", "penyebab", "solusi", "jawab", "menjawab"], ["问", "问题", "为什么", "什么", "谁", "哪", "怎么", "多少", "疑惑", "怀疑", "奇怪", "惊讶", "大吃一惊", "好奇", "原因", "解决", "回答", "答案"]),
    ("art_mod_wrong", ["salah", "kesalahan", "keliru", "gagal", "kegagalan", "batal", "dilarang", "larangan", "tolak", "menolak", "tidak", "bukan", "jangan", "berbahaya", "bahaya", "risiko", "rugi", "kerugian", "kurang", "kekurangan", "hilang", "rusak", "hancur", "buruk", "jelek", "pesimis", "sedih", "marah", "kecewa", "takut", "khawatir", "cemas", "stres", "sulit", "susah", "rumit", "tertinggal", "tertipu", "hambatan", "kendala", "mencegah", "menekan", "membatasi"], ["错", "错误", "失败", "取消", "禁止", "拒绝", "不", "没", "别", "危险", "风险", "损失", "短缺", "缺", "丢", "坏", "破", "差", "悲观", "难过", "伤心", "生气", "失望", "害怕", "担心", "焦虑", "难", "困难", "复杂", "落后", "上当", "障碍", "抑制", "约束", "限制"]),

    # --- Law & Government ---
    ("art_law_court", ["pengadilan", "hakim", "hukum", "undang-undang", "peraturan", "aturan", "kebijakan", "sistem", "hak", "kewajiban", "tanggung jawab", "memenuhi kewajiban", "disiplin", "resmi", "formal", "sah", "legal", "ilegal", "kejahatan", "hukuman", "sidang", "bukti", "saksi", "keputusan", "memutuskan", "pemerintah", "negara", "politik", "demokrasi", "masyarakat"], ["法院", "法官", "法律", "法", "规定", "规则", "政策", "制度", "权利", "义务", "责任", "履行", "纪律", "正式", "合法", "罪", "惩罚", "证据", "决定", "政府", "国家", "政治"]),
    ("art_law_police_station", ["polisi", "kantor polisi", "keamanan", "aman", "keselamatan", "melindungi", "perlindungan", "menjaga", "patroli", "pencuri", "mencuri", "penipu", "menipu", "tangkap", "menangkap", "lapor polisi", "pertahanan", "militer", "tentara", "perang", "damai"], ["警察", "派出所", "安全", "保护", "保卫", "防", "小偷", "偷", "骗", "抓", "军", "兵", "战"]),

    # --- Medical & Health ---
    ("art_med_bed_rest", ["istirahat di tempat tidur", "rawat inap", "rumah sakit", "pasien", "sakit", "penyakit", "lelah", "capek", "lemah", "pulih", "sembuh", "pemulihan"], ["住院", "医院", "病人", "病", "累", "疲惫", "虚弱", "恢复", "康复"]),
    ("art_med_diagnosis", ["periksa", "pemeriksaan", "diagnosis", "cek kesehatan", "gejala", "suhu tubuh", "demam", "batuk", "pilek", "flu", "alergi", "infeksi", "virus", "bakteri"], ["检查", "诊断", "体检", "症状", "发烧", "咳嗽", "感冒", "过敏", "感染", "病毒"]),
    ("art_med_emergency", ["darurat", "gawat", "ambulans", "kecelakaan", "luka", "terluka", "jatuh", "patah", "darah", "pingsan", "selamatkan", "menyelamatkan", "pertolongan pertama", "krisis", "bencana", "gempa", "kebakaran"], ["急救", "紧急", "救护车", "事故", "伤", "摔", "血", "救", "危机", "灾难", "地震", "火灾"]),
    ("art_med_headache", ["sakit kepala", "pusing", "pening", "migrain", "nyeri", "sakit perut", "sakit gigi", "mual", "lemas", "tidak enak badan"], ["头疼", "头痛", "头晕", "疼", "痛", "难受", "不舒服"]),
    ("art_med_healthy", ["sehat", "kesehatan", "bugar", "kebugaran", "kuat", "energi", "vitalitas", "gizi", "nutrisi", "vitamin", "hidup sehat", "panjang umur", "segar bugar"], ["健康", "强壮", "精力", "营养", "卫生", "长寿", "体力"]),
    ("art_med_pharmacy", ["apotek", "obat", "minum obat", "pil", "tablet", "resep", "vaksin", "suntik", "kimia", "zat", "karbon dioksida"], ["药店", "药", "打针", "疫苗", "化学", "二氧化碳"]),
    ("art_med_surgery", ["operasi", "bedah", "pengobatan", "terapi", "merawat luka", "medis"], ["手术", "治疗", "医"]),

    # --- Nature ---
    ("art_nature_bird", ["burung", "hewan", "binatang", "kucing", "anjing", "kuda", "sapi", "domba", "babi", "ayam", "bebek", "panda", "harimau", "gajah", "monyet", "kelinci", "serangga", "kupu-kupu", "lebah", "ikan", "terbang", "sayap", "kebun binatang", "peliharaan", "makhluk hidup"], ["鸟", "动物", "猫", "狗", "马", "牛", "羊", "猪", "鸡", "鸭", "熊猫", "虎", "象", "猴", "兔", "虫", "蝴蝶", "飞", "翅膀", "宠物", "生物"]),
    ("art_nature_flower", ["bunga", "mawar", "krisan", "teratai", "tanaman", "tumbuhan", "daun", "akar", "biji", "mekar", "kebun", "taman bunga", "menanam", "subur", "hijau"], ["花", "菊花", "玫瑰", "植物", "叶子", "根", "种", "开", "园"]),

    # --- Positions & Directions ---
    ("art_pos_down", ["bawah", "di bawah", "turun", "menurun", "rendah", "jatuh", "mendarat", "dasar", "selatan"], ["下", "低", "降", "落", "底", "南"]),
    ("art_pos_front", ["depan", "di depan", "muka", "menghadap", "hadapan", "menuju", "maju", "seberang"], ["前", "面对", "朝", "冲", "向", "对面"]),
    ("art_pos_in", ["dalam", "di dalam", "masuk", "memasuki", "isi", "internal", "tengah", "di tengah", "pusat", "inti", "termasuk", "mengandung", "mencakup"], ["里", "内", "进", "入", "中", "中心", "核心", "包含", "包括"]),
    ("art_pos_left", ["kiri", "di kiri", "belok kiri", "barat", "samping", "sebelah"], ["左", "西", "旁", "侧"]),
    ("art_pos_out", ["luar", "di luar", "keluar", "eksternal", "asing", "luar negeri", "pergi keluar", "lepas", "muncul", "tampil", "terbit", "berangkat"], ["外", "出", "国外", "外国", "出现", "露"]),
    ("art_pos_right", ["kanan", "di kanan", "belok kanan", "timur", "lurus", "sebelah kanan"], ["右", "东", "直"]),
    ("art_pos_up", ["atas", "di atas", "naik", "meningkat", "peningkatan", "tinggi", "puncak", "mengangkat", "utara", "tambah", "menambah", "bertambah", "memperberat"], ["上", "高", "升", "涨", "提高", "增加", "加重", "顶", "北"]),

    # --- Shopping & Money ---
    ("art_shop_mall", ["mal", "pusat perbelanjaan", "supermarket", "pasar", "belanja", "berbelanja", "beli", "membeli", "jual", "menjual", "dagang", "perdagangan", "bisnis", "komersial", "konsumen", "pelanggan", "merek", "produk", "barang", "komoditas", "kustomisasi", "pesan khusus"], ["商场", "超市", "市场", "购物", "买", "卖", "商业", "贸易", "顾客", "客户", "品牌", "产品", "商品", "货物", "定制"]),
    ("art_shop_store", ["toko", "kedai", "warung", "kios", "gerai", "kasir", "stok", "etalase", "pajang"], ["商店", "店", "铺", "摆"]),
    ("art_yuan_currency", ["uang", "yuan", "rupiah", "dolar", "harga", "biaya", "tarif", "ongkos", "bayar", "membayar", "tagihan", "pajak", "gaji", "pendapatan", "penghasilan", "untung", "laba", "modal", "investasi", "bank", "rekening", "tabungan", "menabung", "pinjam", "utang", "kredit", "ekonomi", "keuangan", "finansial", "kaya", "makmur", "miskin", "murah", "mahal", "diskon", "gratis", "memungut", "biaya masuk", "nilai uang"], ["钱", "元", "块", "价格", "价", "费", "付", "交", "税", "工资", "收入", "利润", "投资", "银行", "存", "借", "贷", "经济", "金融", "富", "富裕", "穷", "便宜", "贵", "打折", "免费", "收取", "财", "币"]),

    # --- Sports ---
    ("art_sport_fitness", ["olahraga", "kebugaran", "gym", "senam", "angkat beban", "otot", "latihan fisik", "gerak", "bergerak", "aktif", "kekuatan", "tenaga", "berusaha keras", "berjuang"], ["健身", "锻炼", "体育", "运动", "肌肉", "力", "出力", "劲", "强"]),
    ("art_sport_running", ["lari", "berlari", "maraton", "joging", "kejar", "mengejar", "balap", "lompat", "melompat", "jalan kaki", "berjalan", "langkah", "meluncur"], ["跑", "追", "跳", "走", "步", "滑行"]),
    ("art_sport_soccer", ["sepak bola", "bola", "basket", "bulu tangkis", "tenis", "pingpong", "voli", "tim", "pemain", "stadion", "lapangan", "wasit", "gol", "main", "bermain", "permainan", "game"], ["足球", "球", "篮球", "羽毛球", "网球", "乒乓球", "队", "玩", "游戏"]),
    ("art_sport_swim", ["renang", "berenang", "kolam renang", "menyelam", "perahu", "kapal", "berlayar"], ["游泳", "泳", "游", "船", "航"]),

    # --- Time & Calendar ---
    ("art_sun_morning", ["pagi", "matahari", "terbit", "fajar", "siang", "sore", "malam", "bulan", "bintang", "langit", "cahaya", "sinar", "terang", "gelap"], ["早", "早上", "上午", "太阳", "阳光", "中午", "下午", "晚上", "夜", "月亮", "星星", "天空", "光", "亮", "暗"]),
    ("art_time_clock", ["jam", "waktu", "menit", "detik", "pukul", "tepat waktu", "terlambat", "lebih awal", "sebentar", "lama", "durasi", "periode", "masa", "zaman", "era", "saat", "ketika", "sekarang", "kini", "barusan", "tadi", "nanti", "batas waktu", "hingga", "sampai"], ["点", "时间", "分钟", "秒", "准时", "迟到", "早", "晚", "久", "会儿", "一阵", "时期", "时代", "现在", "刚才", "截至", "钟"]),
    ("art_cal_today", ["hari ini", "besok", "kemarin", "lusa", "hari", "tanggal", "ulang tahun", "jadwal", "agenda", "janji temu", "batas akhir"], ["今天", "明天", "昨天", "天", "日", "号", "生日", "日程", "安排", "预约"]),
    ("art_cal_week_cycle", ["minggu", "pekan", "senin", "selasa", "rabu", "kamis", "jumat", "sabtu", "bulan", "tahun", "musim", "awal bulan", "akhir bulan", "akhir tahun", "tahun-tahun sebelumnya", "rutin", "sering", "selalu", "kadang", "jarang", "setiap", "siklus", "terus-menerus", "konsisten", "berulang", "kembali", "mengenang", "kilas balik", "sejarah", "kronologi"], ["星期", "周", "月", "年", "季", "上旬", "下旬", "年终", "往年", "经常", "总是", "有时", "偶尔", "每", "一直", "一贯", "回顾", "反复", "循环"]),

    # --- Travel & Transportation ---
    ("art_tour_airport", ["bandara", "pesawat", "penerbangan", "terbang", "lepas landas", "mendarat", "maskapai"], ["机场", "飞机", "航班", "起飞", "降落", "航空"]),
    ("art_tour_flight_ticket", ["tiket", "karcis", "boarding pass", "pesan tiket", "reservasi", "kupon", "voucher"], ["票", "机票", "车票", "门票", "预订"]),
    ("art_tour_hotel", ["hotel", "penginapan", "resor", "lobi", "check-in", "tamu", "menginap"], ["宾馆", "酒店", "旅馆", "入住", "客"]),
    ("art_tour_passport", ["paspor", "visa", "imigrasi", "identitas", "ktp", "kartu", "sertifikat", "izin", "sim", "dokumen perjalanan", "indonesia", "tiongkok", "cina", "amerika", "jepang", "inggris", "negara asing", "internasional", "global", "dunia"], ["护照", "签证", "身份证", "证", "卡", "印度尼西亚", "中国", "美国", "日本", "英国", "国际", "世界", "全球"]),
    ("art_tour_travel", ["wisata", "berwisata", "liburan", "perjalanan", "bepergian", "tur", "turis", "pemandu wisata", "peta", "navigasi", "destinasi", "petualangan", "pemandangan", "objek wisata", "berangkat", "berkunjung", "kunjungan"], ["旅游", "旅行", "度假", "游客", "导游", "地图", "风景", "景点", "出发", "参观", "访问", "游览"]),
    ("art_trans_car", ["mobil", "kendaraan", "mengemudi", "setir", "supir", "sopir", "parkir", "bensin", "lalu lintas", "macet", "jalan tol", "truk", "bus", "sepeda", "motor"], ["汽车", "车", "开车", "司机", "停车", "交通", "堵车", "公交", "自行车", "卡车"]),
    ("art_trans_go", ["pergi", "berangkat", "datang", "tiba", "sampai", "lewat", "melintasi", "menyeberang", "pindah", "berpindah", "mengirim", "mengantar", "membawa", "transportasi", "logistik", "ekspedisi", "kirim"], ["去", "来", "到", "过", "经过", "搬", "寄", "送", "带", "运", "物流", "行"]),
    ("art_trans_taxi", ["taksi", "ojek", "naik taksi", "antar jemput"], ["出租车", "打车", "接送"]),
    ("art_trans_train", ["kereta", "kereta api", "kereta cepat", "mrt", "lrt", "subway", "bawah tanah", "rel", "gerbong"], ["火车", "高铁", "地铁", "列车"]),
    ("art_trans_train_station", ["stasiun", "terminal", "halte", "pelabuhan", "dermaga", "pemberhentian", "peron"], ["站", "火车站", "车站", "港口", "码头"]),

    # --- Weather ---
    ("art_weather_cold", ["dingin", "sejuk", "beku", "membeku", "menggigil", "musim dingin", "es", "ac"], ["冷", "凉", "冻", "冬", "空调"]),
    ("art_weather_hot", ["panas", "gerah", "hangat", "musim panas", "berkeringat", "keringat", "api", "bakar", "terbakar"], ["热", "暖", "夏", "汗", "火", "烧"]),
    ("art_weather_rain", ["hujan", "gerimis", "badai", "petir", "guntur", "mendung", "awan", "berawan", "angin", "topan", "cuaca", "iklim", "udara", "atmosfer"], ["雨", "雷", "云", "阴", "风", "台风", "天气", "气候", "空气"]),
    ("art_weather_snow", ["salju", "bersalju", "musim semi", "musim gugur", "es salju"], ["雪", "下雪", "春", "秋"]),
    ("art_weather_sunny", ["cerah", "terik", "bersinar", "pelangi", "langit cerah"], ["晴", "晴天", "彩虹"]),

    # --- Work & Office ---
    ("art_work_clipboard", ["tugas", "daftar tugas", "rencana kerja", "proyek", "persiapan", "mempersiapkan", "mengatur", "pengaturan", "manajemen", "mengelola", "koordinasi", "mengerahkan", "memeriksa", "audit", "inspeksi", "melaksanakan", "pelaksanaan", "implementasi", "menerapkan", "prosedur", "langkah", "metode", "cara", "strategi", "solusi", "sistem", "struktur", "elemen", "unsur", "faktor", "aspek", "rangkaian", "serangkaian", "selesai", "menyelesaikan", "lengkap", "memenuhi", "mengisi", "menutupi", "memperkaya"], ["任务", "准备", "筹备", "安排", "管理", "调动", "检查", "执行", "落实", "落地", "实施", "方法", "办法", "策略", "措施", "要素", "方方面面", "一系列", "完成", "充实", "弥补"]),
    ("art_work_computer", ["komputer", "laptop", "mengetik", "program", "kode", "sistem komputer", "otomatis", "canggih", "elektronik", "listrik", "baterai"], ["电脑", "计算机", "打字", "程序", "自动", "电子", "电"]),
    ("art_work_office", ["kantor", "perusahaan", "firma", "kerja", "bekerja", "pekerjaan", "karier", "profesi", "jabatan", "posisi", "wawancara", "lamaran", "lembur", "cuti", "pensiun", "organisasi", "lembaga", "instansi", "departemen", "divisi", "unit kerja", "rapat kantor", "bisnis"], ["办公室", "公司", "企业", "工作", "职业", "职位", "面试", "加班", "请假", "退休", "机构", "部门", "单位", "业务"]),
]

# Verify all rules reference existing drawables
for art, _, _ in SEMANTIC_RULES:
    assert art in AVAILABLE_SET, f"Rule references missing drawable: {art}"
for _, art in DISTRACTOR_POOL:
    assert art in AVAILABLE_SET, f"Distractor references missing drawable: {art}"


def match_semantic_art(label: str, hanzi: str) -> tuple[str | None, str]:
    """
    Match (label, hanzi) against SEMANTIC_RULES.
    Returns (art_name, match_type) where match_type is 'exact_id', 'exact_zh', 'substr_id', 'substr_zh', or 'unmatched'.
    """
    lbl_low = label.lower().strip()
    # Clean punctuation for word boundary matching
    lbl_words = set(re.findall(r"[a-z0-9\-]+", lbl_low))

    # Pass 1: exact Indonesian phrase/word match
    for art, id_kws, _ in SEMANTIC_RULES:
        for kw in id_kws:
            if kw == lbl_low or (len(kw) >= 3 and kw in lbl_words):
                return art, "exact_id"

    # Pass 2: exact Hanzi match
    for art, _, zh_kws in SEMANTIC_RULES:
        for kw in zh_kws:
            if kw == hanzi:
                return art, "exact_zh"

    # Pass 3: Indonesian substring match (word-boundary aware for short words)
    for art, id_kws, _ in SEMANTIC_RULES:
        for kw in id_kws:
            if " " in kw:
                if kw in lbl_low:
                    return art, "substr_id"
            elif len(kw) >= 4:
                if re.search(r"\b" + re.escape(kw), lbl_low):
                    return art, "substr_id"

    # Pass 4: Hanzi substring match
    for art, _, zh_kws in SEMANTIC_RULES:
        for kw in zh_kws:
            if kw in hanzi:
                return art, "substr_zh"

    return None, "unmatched"


def pick_distractors(target_art: str, target_label: str, seed: int) -> list[tuple[str, str]]:
    """Pick 3 distinct (label, art) distractors that don't collide with target_art or target_label."""
    lbl_low = target_label.lower()
    candidates = [
        (lbl, art)
        for lbl, art in DISTRACTOR_POOL
        if art != target_art and lbl.lower() != lbl_low and lbl.lower() not in lbl_low
    ]
    n = len(candidates)
    out = []
    used_arts = {target_art}
    idx = seed % n
    step = 7  # coprime-ish stride for variety
    while len(out) < 3 and len(used_arts) < n:
        lbl, art = candidates[idx % n]
        if art not in used_arts:
            out.append((lbl, art))
            used_arts.add(art)
        idx += step
    return out


EXERCISE_BLOCK_RE = re.compile(
    r'(Exercise\(\s*id\s*=\s*"([^"]+)",\s*type\s*=\s*ExerciseType\.PICTURE_CHOICE,.*?pictureOptions\s*=\s*listOf\(\s*\n)((?:\s*PictureOption\([^\n]+\),?\s*\n)+)(\s*\))',
    re.S,
)

OPT_RE = re.compile(
    r'PictureOption\("([^"]+)",\s*"([^"]+)",\s*"([^"]*)",\s*R\.drawable\.(art_\w+),\s*(true|false)\)'
)


def process_files(babs: range, apply: bool):
    files = []
    for b in babs:
        files.extend(sorted(glob.glob(os.path.join(REPO_DIR, f"Bab{b}Stage*Data.kt"))))

    stats = Counter()
    before_arts = Counter()
    after_arts = Counter()
    unmatched_words = Counter()
    modified_files = 0

    for fpath in files:
        txt = open(fpath, encoding="utf-8").read()
        changed = False

        def repl_block(m):
            nonlocal changed
            prefix, ex_id, opts_body, suffix = m.groups()
            # Extract targetHanzi from prefix
            hz_m = re.search(r'targetHanzi\s*=\s*"([^"]+)"', prefix)
            hanzi = hz_m.group(1) if hz_m else ""

            opts = list(OPT_RE.finditer(opts_body))
            if not opts:
                return m.group(0)

            # Find the true option
            true_opt = None
            for o in opts:
                if o.group(5) == "true":
                    true_opt = o
                    break
            if not true_opt:
                return m.group(0)

            opt_id, lbl, sub, old_art, _ = true_opt.groups()
            before_arts[old_art] += 1

            new_art, mtype = match_semantic_art(lbl, hanzi)
            stats[mtype] += 1
            if new_art is None:
                unmatched_words[(hanzi, lbl)] += 1
                # Keep existing art if valid, else fallback to art_edu_book_chinese
                new_art = old_art if old_art in AVAILABLE_SET else "art_edu_book_chinese"

            after_arts[new_art] += 1

            # Check if distractors collide with new_art or are the old repetitive trio
            seed = sum(ord(c) for c in ex_id)
            distractors = pick_distractors(new_art, lbl, seed)

            new_lines = []
            d_idx = 0
            for o in opts:
                oid, olbl, osub, oart, otrue = o.groups()
                if otrue == "true":
                    new_lines.append(
                        f'            PictureOption("{oid}", "{olbl}", "{osub}", R.drawable.{new_art}, true)'
                    )
                else:
                    dlbl, dart = distractors[d_idx]
                    d_idx += 1
                    new_lines.append(
                        f'            PictureOption("{oid}", "{dlbl}", "{osub}", R.drawable.{dart}, false)'
                    )

            new_body = ",\n".join(new_lines) + "\n"
            assert len(opts) == 4 and len(new_lines) == 4, f"Expected 4 options in {ex_id}, got {len(opts)}/{len(new_lines)}"
            result = prefix + new_body + suffix
            assert "))))" not in result and "false))" not in result and "true))" not in result, f"Syntax corruption in {ex_id}"
            if new_body != opts_body:
                changed = True
            return result

        new_txt = EXERCISE_BLOCK_RE.sub(repl_block, txt)
        if changed:
            modified_files += 1
            if apply:
                with open(fpath, "w", encoding="utf-8") as fw:
                    fw.write(new_txt)

    total = sum(stats.values())
    matched = total - stats["unmatched"]
    print(f"Range Bab {babs.start}-{babs.stop - 1}: {len(files)} files, {total} PICTURE_CHOICE exercises")
    print(f"  Matched semantically: {matched}/{total} ({matched * 100.0 / max(total, 1):.1f}%)")
    print(f"  Breakdown: {dict(stats)}")
    print(f"  Unique target arts BEFORE: {len(before_arts)} -> AFTER: {len(after_arts)}")
    print(f"  Top 10 AFTER: {after_arts.most_common(10)}")
    print(f"  Files {'modified' if apply else 'to modify'}: {modified_files}")
    print(f"  Unique unmatched (hanzi, label) pairs: {len(unmatched_words)}")
    return unmatched_words


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("--apply", action="store_true")
    parser.add_argument("--dry-run", action="store_true")
    parser.add_argument("--range", nargs=2, type=int, metavar=("START", "END"))
    args = parser.parse_args()

    if args.range:
        unmatched = process_files(range(args.range[0], args.range[1] + 1), apply=args.apply)
    else:
        u1 = process_files(range(1, 56), apply=args.apply)
        print()
        u2 = process_files(range(231, 276), apply=args.apply)
        unmatched = u1 + u2

    if unmatched:
        print("\nTop 40 unmatched (hanzi, label) for Designer asset request:")
        for (hz, lbl), cnt in unmatched.most_common(40):
            print(f"  {hz} ({lbl}) — {cnt}x")


if __name__ == "__main__":
    main()
