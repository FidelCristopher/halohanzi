#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Builder for HaloHanzi New HSK 5 & New HSK 6 Master Curriculum Blueprint
- New HSK 5: 1,600 official words -> 80 thematic chapters (Bab 106 - Bab 185, 8 Macro Modules)
- New HSK 6: 1,800 official words -> 90 thematic chapters (Bab 186 - Bab 275, 9 Macro Modules)
Generates:
  1. tools/hsk5_hsk6_blueprint_data.json
  2. docs/HSK5_HSK6_CURRICULUM_BLUEPRINT.md
"""

import json
import os
import re
from collections import defaultdict

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
PROJECT_ROOT = os.path.dirname(BASE_DIR)

HSK5_JSON = os.path.join(PROJECT_ROOT, "app/src/main/assets/hsk/new_hsk_5.json")
HSK6_JSON = os.path.join(PROJECT_ROOT, "app/src/main/assets/hsk/new_hsk_6.json")
OUT_JSON = os.path.join(BASE_DIR, "hsk5_hsk6_blueprint_data.json")
OUT_MD = os.path.join(PROJECT_ROOT, "docs/HSK5_HSK6_CURRICULUM_BLUEPRINT.md")

# ---------------------------------------------------------------------------
# Normalization overrides for incomplete/anomalous entries in official JSONs
# ---------------------------------------------------------------------------
HSK5_OVERRIDES = {
    358: ("fēngfù duōcǎi", "kaya ragam dan berwarna-warni", "rich and colorful"),
    374: ("fùyǒu", "kaya akan / memiliki", "to possess; rich, wealthy"),
    399: ("gèháng gèyè", "segala bidang pekerjaan / berbagai profesi", "all trades and professions"),
    482: ("hēi", "hitam / gelap", "black"),
    521: ("jīliè", "sengit / intens / hebat", "fierce, intense"),
    645: ("juéduì", "mutlak / absolut", "absolute; absolutely"),
    880: ("qīnpéng hǎoyǒu", "sanak saudara dan sahabat karib", "relatives and friends"),
    1087: ("suāntián kǔlà", "asam manis pahit pedas / suka duka kehidupan", "joys and sorrows of life"),
    1214: ("wǔyán liùsè", "berwarna-warni / aneka warna", "colorful"),
    1358: ("yīlù shùnfēng", "semoga selamat di perjalanan", "bon voyage, safe trip"),
    1521: ("Zhōnghuá mínzú", "bangsa Tionghoa", "Chinese nation"),
}

HSK6_OVERRIDES = {
    163: ("chéngqiān shàngwàn", "beribu-ribu / sangat banyak", "tens of thousands, numerous"),
    245: ("dàchī yījīng", "sangat terkejut / kaget bukan main", "to be greatly surprised"),
    336: ("duōcái duōyì", "serba bisa / multitalenta", "versatile, gifted in many ways"),
    437: ("gāoxīn jìshù", "teknologi tinggi dan baru", "high and new technology"),
    447: ("gēnqián", "di hadapan / di dekat", "in front of, near"),
    485: ("gùzhàng", "kerusakan mesin / gangguan teknis", "breakdown, malfunction"),
    517: ("hǎinèiwài", "dalam dan luar negeri", "both at home and abroad"),
    538: ("hébìng", "menggabungkan / merger", "to merge, to combine"),
    901: ("mírén", "mempesona / menawan", "charming, fascinating"),
    1033: ("qiānjiā wànhù", "ribuan rumah tangga / seluruh masyarakat", "countless households"),
    1062: ("qīngxī", "jernih / jelas / tajam", "clear"),
    1094: ("réngōng zhìnéng", "kecerdasan buatan (AI)", "artificial intelligence"),
    1096: ("rénjūn", "per kapita / rata-rata per orang", "per capita"),
    1097: ("rénshān rénhǎi", "lautan manusia / sangat ramai", "a sea of people"),
    1120: ("rùmén", "pengantar / mulai mempelajari dasar", "to get started, introduction"),
    1194: ("shízú", "sepenuhnya / penuh / murni", "full, complete, pure"),
    1506: ("yánjìn", "melarang keras", "strictly prohibit"),
    1539: ("yīshí zhùxíng", "sandang pangan papan dan transportasi", "basic necessities of life"),
    1564: ("yīfān fēngshùn", "lancar jaya tanpa hambatan", "plain sailing, smooth going"),
    1567: ("yīmú yīyàng", "sama persis / identik", "exactly the same"),
    1713: ("zhìguān zhòngyào", "sangat krusial / teramat penting", "crucially important"),
    1734: ("zhòngsuǒ zhōuzhī", "sebagaimana diketahui umum", "as everyone knows"),
}

# ---------------------------------------------------------------------------
# Macro Modules & Chapter Definitions: NEW HSK 5 (80 Chapters: Bab 106..185)
# Each tuple: (num, macro_idx, title_id, title_zh, theme_short, keywords_en_id, hanzi_hints)
# ---------------------------------------------------------------------------
HSK5_MACROS = [
    ("Modul Makro 1", "Ekspresi Emosi, Karakter & Relasi Sosial", "情感世界、性格品格与人际交往"),
    ("Modul Makro 2", "Kehidupan Sehari-hari, Kuliner & Hunian", "居家生活、饮食文化与日常起居"),
    ("Modul Makro 3", "Kesehatan, Tubuh Manusia & Olahraga", "生命健康、医疗保健与体育竞技"),
    ("Modul Makro 4", "Alam Semesta, Geografi & Lingkungan Hidup", "自然风光、地理生态与环境保护"),
    ("Modul Makro 5", "Pendidikan, Bahasa, Ilmu & Pemikiran Kritis", "学术教育、语言思维与科学探索"),
    ("Modul Makro 6", "Karier, Ekonomi, Bisnis & Dunia Kerja", "职场发展、商业经济与企业管理"),
    ("Modul Makro 7", "Masyarakat, Hukum, Media & Teknologi Modern", "社会治理、法治文明与数字科技"),
    ("Modul Makro 8", "Logika Wacana, Nuansa Bahasa & Sintesis HSK 5", "篇章衔接、高阶语法与五级综合"),
]

HSK5_CHAPTERS = [
    # Macro 1: Bab 106-115
    (106, 0, "Seruan, Interjeksi & Nuansa Percakapan", "语气感叹与日常应对",
     "Interjeksi ekspresif, sapaan spontan, dan respons percakapan alami.",
     "hey oh alas exclamation interjection particle sigh tone respond answer greet reply chat whisper shout",
     "哎唉啊呀哦哈嘛呢吧嗯喂喊叫聊谈答"),
    (107, 0, "Sukacita, Optimisme & Kehangatan Hati", "喜悦乐观与温暖情怀",
     "Ekspresi kebahagiaan, optimisme, syukur, rasa bangga, dan antusiasme.",
     "happy joy cheerful glad delight optimistic proud warm enthusiastic grateful thankful smile laugh excite thrill",
     "喜乐欢愉兴欣慰荣傲暖热感赞笑"),
    (108, 0, "Kecemasan, Penyesalan & Duka Mendalam", "忧虑遗憾与悲伤心境",
     "Rasa cemas, kecewa, menyesal, sedih, kesepian, dan ketakutan batin.",
     "sad sorrow grief regret pity worry anxious fear scare lonely disappoint despair upset cry tear depress",
     "悲哀愁忧虑悔憾怕恐寂寞失望痛哭泪"),
    (109, 0, "Watak, Kepribadian & Integritas Moral", "性格品德与诚信修养",
     "Sifat jujur, berani, rendah hati, sabar, ramah, serta karakter terpuji.",
     "honest brave modest humble kind gentle patient polite sincere loyal moral virtue character personality temper",
     "诚实勇谦善耐温厚朴品德格性脾"),
    (110, 0, "Persahabatan, Kekerabatan & Solidaritas", "亲情友谊与互助情谊",
     "Ikatan kerabat, sahabat, rekan sebaya, kebersamaan, dan saling tolong.",
     "friend relative companion buddy colleague partner fellowship intimate close bond unite assist help mutual",
     "亲朋好友伴侣邻同伙谊帮扶助互"),
    (111, 0, "Percintaan, Pernikahan & Dinamika Keluarga", "恋爱婚姻与家庭伦理",
     "Kisah cinta, romansa, pernikahan, pasangan hidup, dan peran keluarga.",
     "love romance marry marriage wedding husband wife couple spouse divorce family parent child baby aunt uncle",
     "恋爱情婚嫁娶夫妇妻配偶家父母儿女"),
    (112, 0, "Etika Pergaulan, Sopan Santun & Penghormatan", "社交礼仪与尊重待人",
     "Tata krama, salam hormat, tamu, undangan, pujian, dan kesantunan.",
     "polite courtesy etiquette respect honor bow greet invite guest host treat praise admire flatter welcome",
     "礼貌敬尊客邀待迎赞佩慕夸谢"),
    (113, 0, "Konflik, Kesalahpahaman & Rekonsiliasi", "矛盾误解与化解沟通",
     "Perselisihan, debat, kritik, kemarahan, permintaan maaf, dan berdamai.",
     "conflict argue quarrel dispute angry mad blame scold complain misunderstand forgive apologize excuse reconcile",
     "吵争矛盾误怪责怨怒气谅歉和解"),
    (114, 0, "Empati, Kepedulian & Dukungan Moral", "体贴关怀与精神鼓舞",
     "Menghibur, menyemangati, memahami perasaan, dan memberi perhatian tulus.",
     "care comfort console encourage inspire support sympathy trust rely depend accompany cherish treasure",
     "安慰鼓励支持同情关怀体贴依信任"),
    (115, 0, "Kebiasaan Sosial, Reputasi & Gaya Hidup", "社交习惯、声誉与风尚",
     "Gaya pergaulan, reputasi, gengsi, tren sosial, dan sikap hidup.",
     "habit custom reputation fame status prestige fashion style attitude behavior manner impression",
     "习惯风尚名声誉面子印象态度举止"),

    # Macro 2: Bab 116-125
    (116, 1, "Arsitektur Rumah, Ruangan & Tata Interior", "居住空间、格局与室内装潢",
     "Bagian rumah, balkon, dapur, ruang tamu, lantai, atap, dan dekorasi.",
     "house home room bedroom kitchen balcony roof floor ceiling wall window door yard garden apartment rent decorate",
     "房室厅厨卫阳台屋顶墙窗门院楼居租"),
    (117, 1, "Perabotan, Peralatan Rumah & Kerapian", "家居用品、器具与整洁收纳",
     "Furnitur, perkakas dapur, barang harian, wadah, dan penataan rapi.",
     "furniture table desk chair sofa bed cabinet drawer shelf lamp mirror towel blanket pillow pot pan bowl cup bottle box bag",
     "柜桌椅床灯镜被枕盆锅碗杯瓶盒袋箱"),
    (118, 1, "Bahan Pangan, Sayur, Buah & Rempah", "食材蔬果与调料风味",
     "Sayuran, buah-buahan, daging, biji-bijian, minyak, garam, dan bumbu.",
     "vegetable fruit meat beef pork chicken fish egg rice wheat bean oil salt sugar vinegar sauce spice garlic ginger",
     "菜果肉鱼蛋米麦豆油盐糖醋酱蒜姜茶"),
    (119, 1, "Seni Memasak, Jamuan & Cita Rasa Kuliner", "烹饪技艺、宴席与酸甜苦辣",
     "Teknik memasak, aneka rasa makanan, hidangan pesta, dan selera makan.",
     "cook fry boil steam roast bake taste flavor delicious sweet sour bitter spicy salty banquet feast snack meal appetite",
     "炒煮蒸烤烹味香甜酸苦辣咸宴餐食"),
    (120, 1, "Busana, Tekstil, Mode & Penampilan", "服饰面料、时尚与仪容打扮",
     "Pakaian, sepatu, kain, warna busana, menjahit, dan berhias diri.",
     "clothes dress shirt pants coat jacket skirt shoe hat silk cotton wool leather wear tailor fashion makeup comb haircut",
     "衣衫裤裙鞋帽丝棉毛皮穿戴裁缝打扮"),
    (121, 1, "Kebersihan Diri, Perawatan & Rutinitas Harian", "个人卫生、护理与日常起居",
     "Mandi, mencuci, menyapu, menjaga kebersihan, dan aktivitas pagi-malam.",
     "wash clean sweep wipe bath shower soap brush comb shave tidy neat dirty dust trash garbage daily routine",
     "洗刷擦扫浴洁净脏灰尘垃圾日常起居"),
    (122, 1, "Belanja, Pasar, Harga & Pilihan Konsumen", "购物消费、价格与商品挑选",
     "Transaksi belanja, diskon, kualitas barang, tagihan, dan hemat biaya.",
     "buy sell shop market store price cheap expensive discount bargain cash receipt bill spend save waste goods product",
     "买卖购市店价廉贵折账消费省浪费货"),
    (123, 1, "Rekreasi, Hobi & Waktu Luang di Rumah", "休闲娱乐、兴趣与居家时光",
     "Permainan, koleksi, catur, memancing, berkebun, dan hiburan santai.",
     "hobby leisure relax play game chess card toy collect pet fish garden stroll picnic entertain fun",
     "玩耍棋牌趣乐休闲散步游钓赏"),
    (124, 1, "Pesta, Perayaan & Momen Kebersamaan", "节庆派对、聚会与欢庆时刻",
     "Perayaan hari besar, ulang tahun, kado, ucapan selamat, dan jamuan.",
     "party celebrate festival holiday birthday gift present toast congratulate fireworks lantern gather reunion",
     "庆祝节贺礼宴聚团圆欢彩灯"),
    (125, 1, "Keamanan Rumah, Perbaikan & Layanan Domestik", "居家安全、维修与生活服务",
     "Kunci, peralatan tukang, perbaikan rumah, pengiriman, dan layanan.",
     "lock key repair fix tool hammer nail wire pipe switch leak delivery mail package service guard safe",
     "锁钥修补工具钉管开关递寄包裹保"),

    # Macro 3: Bab 126-135
    (126, 2, "Anatomi Tubuh & Pancaindra Manusia", "人体构造与感官机能",
     "Bagian tubuh, organ, tulang, darah, kulit, serta indra penglihatan-pendengaran.",
     "body head brain heart lung stomach bone blood skin muscle chest waist back shoulder neck throat tongue tooth lip finger",
     "身头脑心肺胃骨血皮肉胸腰背肩颈舌牙指"),
    (127, 2, "Gerak Fisik, Postur & Aksi Tubuh", "肢体动作、姿态与体能活动",
     "Berdiri, membungkuk, melompat, menarik, mendorong, mengangkat, dan menyentuh.",
     "stand sit kneel bend lean jump leap climb crawl push pull lift carry throw catch grab touch pat wave nod shake",
     "站坐跪弯跳爬推拉抬提扔抓摸拍挥摇"),
    (128, 2, "Gejala Penyakit, Nyeri & Kondisi Fisik", "病症反应、疼痛与身体不适",
     "Demam, batuk, pusing, nyeri, alergi, infeksi, dan keluhan kesehatan.",
     "sick ill disease pain ache hurt fever cough dizzy sneeze itch swell bleed wound hurt sore weak pale",
     "病痛疼痒晕咳烧肿伤流血弱吐"),
    (129, 2, "Medis, Rumah Sakit, Obat & Pemulihan", "医疗诊断、药物与康复调理",
     "Dokter, perawat, pemeriksaan, resep obat, operasi, dan proses sembuh.",
     "doctor nurse hospital clinic medicine pill drug inject surgery examine diagnose cure heal recover treatment",
     "医护院药诊治手术疗愈康复查"),
    (130, 2, "Nutrisi, Kebugaran & Pola Hidup Sehat", "营养保健、健身与养生之道",
     "Vitamin, protein, diet seimbang, olahraga rutin, dan kebugaran tubuh.",
     "nutrition vitamin health fit fitness gym exercise diet weight slim strong digest absorb",
     "营养健康健身锻炼消化吸收瘦胖"),
    (131, 2, "Psikologi, Stres & Keseimbangan Mental", "心理状态、压力与情绪调适",
     "Kesehatan mental, tekanan batin, ketenangan, fokus, dan pengendalian emosi.",
     "psychology mental mind spirit soul stress pressure nervous tense relax calm steady mood emotion",
     "心理精神魂压力紧张放松平静情绪"),
    (132, 2, "Olahraga Lapangan, Atletik & Kompetisi", "体育运动、竞技赛场与拼搏",
     "Cabang olahraga, stadion, pelatih, wasit, skor, medali, dan juara.",
     "sport athlete coach referee match game race champion medal score win lose defeat team ball tennis golf swim skate",
     "体赛球泳跑跳教练裁判冠军牌胜负"),
    (133, 2, "Keselamatan, Cedera & Pertolongan Pertama", "安全防护、意外伤害与急救",
     "Bahaya, kecelakaan, evakuasi, pertolongan darurat, dan pencegahan risiko.",
     "danger safe accident injury emergency rescue save escape protect prevent warn caution risk hazard",
     "危险安全意外伤急救逃保护防警"),
    (134, 2, "Siklus Hidup, Usia & Tahapan Kehidupan", "成长历程、年龄与生命阶段",
     "Kelahiran, masa kanak-kanak, remaja, dewasa, menua, dan makna usia.",
     "life birth grow youth adult teen elder old age die death fate destiny generation",
     "生命诞生青春少壮老龄死命运代"),
    (135, 2, "Tidur, Istirahat, Energi & Pemulihan Tenaga", "睡眠休息、精力与体力恢复",
     "Tidur nyenyak, mimpi, insomnia, rasa kantuk, lelah, dan segar kembali.",
     "sleep nap dream wake awake yawn tired weary exhaust rest energy vigor refresh spirit",
     "睡梦醒困累疲乏休息精力神"),

    # Macro 4: Bab 136-145
    (136, 3, "Bentang Alam, Gunung, Sungai & Samudra", "山川河流、海洋与地貌奇观",
     "Pegunungan, lembah, sungai, danau, laut, pulau, pantai, dan gurun.",
     "mountain hill peak valley cliff cave river stream lake sea ocean island coast beach desert plain land earth",
     "山峰谷洞河溪湖海洋岛岸滩沙陆地"),
    (137, 3, "Cuaca, Iklim, Musim & Fenomena Langit", "气候气象、四季与天象变化",
     "Angin, hujan, salju, awan, petir, pelangi, suhu, dan pergantian musim.",
     "weather climate season wind rain snow frost fog mist cloud thunder lightning rainbow sun moon star sky temperature",
     "气候风霜雪雾云雷电虹日月星天温"),
    (138, 3, "Flora, Hutan, Pertanian & Dunia Tumbuhan", "花草树木、森林与农耕生态",
     "Pepohonan, bunga, akar, daun, benih, panen, sawah, dan kebun.",
     "plant tree forest wood flower grass leaf root branch seed fruit crop farm field harvest sow grow bloom",
     "植物树林木花草叶根枝种农田庄稼"),
    (139, 3, "Fauna, Satwa Liar & Hewan Peliharaan", "动物世界、野生生灵与宠物",
     "Burung, serangga, ikan, mamalia, hewan ternak, dan habitat satwa.",
     "animal wildlife bird insect butterfly bee ant fish snake tiger lion bear wolf monkey elephant deer horse cow sheep pig",
     "动物鸟虫蜂鱼蛇虎狮猴象马牛羊猪"),
    (140, 3, "Bencana Alam, Risiko Iklim & Mitigasi", "自然灾害、极端天气与防灾",
     "Gempa bumi, banjir, kekeringan, topan, kebakaran, dan penanggulangan.",
     "disaster earthquake flood drought typhoon storm fire burn volcano slide damage destroy collapse",
     "灾震洪旱台风暴火毁塌"),
    (141, 3, "Energi, Sumber Daya Alam & Pertambangan", "自然资源、能源开发与利用",
     "Batu bara, minyak bumi, gas, listrik, logam, tambang, dan sumber daya.",
     "energy resource coal oil gas electricity power mine metal iron steel gold silver copper mineral",
     "能源资源煤油气电矿金银铜铁钢"),
    (142, 3, "Ekologi, Pelestarian Alam & Gaya Hidup Hijau", "生态环保、节能减排与绿色生活",
     "Lingkungan bersih, daur ulang, hemat energi, polusi, dan pelestarian alam.",
     "ecology environment nature protect conserve green recycle save waste pollute clean fresh",
     "生态环保自然绿节能回收污净"),
    (143, 3, "Ruang, Arah, Posisi & Dimensi Geografis", "空间方位、距离与地理坐标",
     "Arah mata angin, jarak, batas, sudut, pusat, permukaan, dan lokasi.",
     "space direction north south east west center middle side edge corner surface bottom top distance near far border",
     "空间方位东西南北中边角面底顶距界"),
    (144, 3, "Materi, Unsur Fisik, Tekstur & Bentuk Benda", "物质形态、质地与几何特征",
     "Padat, cair, gas, keras, lunak, bulat, tajam, berat, dan struktur fisik.",
     "matter solid liquid gas hard soft smooth rough sharp round square flat thick thin heavy light weight shape",
     "物质固液气硬软滑粗尖圆方平厚薄重轻"),
    (145, 3, "Warna, Cahaya, Suara & Pesona Indrawi Alam", "色彩光影、声响与自然之美",
     "Spektrum warna, kilau cahaya, bayangan, bunyi alam, dan keindahan visual.",
     "color red blue green yellow white black purple gray bright dark light shadow shine glow sound noise echo beauty",
     "色红蓝绿黄白黑紫灰明亮暗光影声响美"),

    # Macro 5: Bab 146-155
    (146, 4, "Kampus, Kurikulum, Riset & Kehidupan Akademik", "校园生活、课程体系与学术研究",
     "Universitas, fakultas, profesor, kuliah, tesis, beasiswa, dan riset.",
     "campus university college department major course lecture professor scholar thesis research lab library graduate",
     "校院系课教研博硕论学师籍馆"),
    (147, 4, "Literasi, Membaca, Menulis & Komposisi Teks", "阅读理解、写作表达与文章结构",
     "Paragraf, bab, judul, ringkasan, catatan, gaya tulis, dan struktur esai.",
     "read write essay article paragraph chapter title summary outline draft note edit revise copy print",
     "读写文章段落题纲摘要稿记抄印"),
    (148, 4, "Linguistik, Kosakata, Terjemahan & Retorika", "语言文字、翻译沟通与修辞",
     "Tata bahasa, aksara, pelafalan, kosakata, terjemahan, dan ungkapan.",
     "language word character vocabulary grammar sentence phrase pronounce accent dialect translate interpret meaning",
     "语言文字词句法音调方言翻译义"),
    (149, 4, "Logika, Analisis, Penalaran & Pembuktian", "逻辑推理、分析判断与论证",
     "Analisis, bukti, kesimpulan, teori, hipotesis, konsep, dan pemikiran logis.",
     "logic reason analyze proof prove evidence conclude theory concept principle hypothesis judge infer deduce",
     "逻辑理分析证明论据结论概念原理判断"),
    (150, 4, "Kreativitas, Imajinasi, Ide & Pemecahan Masalah", "创意思维、灵感构想与解决问题",
     "Gagasan segar, inspirasi, inovasi, rancangan, dan solusi kreatif.",
     "create creative imagine idea inspire invent design innovate conceive solve solution scheme plan",
     "创造想象灵感构思发明设计方案解决"),
    (151, 4, "Ingatan, Fokus, Pengamatan & Kesadaran", "记忆专注、观察力与认知觉醒",
     "Daya ingat, konsentrasi, pengamatan teliti, pemahaman, dan kesadaran.",
     "memory remember recall forget focus concentrate observe notice perceive aware realize understand comprehend",
     "记忆忘专注观察觉悟理解领会认知"),
    (152, 4, "Sains, Eksperimen, Pengukuran & Penemuan", "科学实验、数据测量与探索发现",
     "Ilmu pengetahuan, percobaan, instrumen, observasi, dan penemuan ilmiah.",
     "science experiment test measure instrument observe discover explore chemistry physics biology",
     "科学实验测验探索发现化物理生"),
    (153, 4, "Matematika, Angka, Proporsi & Statistik Dasar", "数量比例、统计计算与尺度",
     "Perhitungan, persentase, rasio, rata-rata, grafik, dan satuan ukur.",
     "math number count calculate compute add subtract multiply divide percent ratio average statistics chart meter gram",
     "数学计算加减乘除比例平均统计尺克"),
    (154, 4, "Ujian, Evaluasi, Prestasi & Standar Mutu", "考核测评、成绩标准与追求卓越",
     "Penilaian, skor, kelulusan, sertifikat, peringkat, dan standar keunggulan.",
     "exam test grade score pass fail certificate diploma rank level standard excellent outstanding",
     "考试测评成绩格证等级标准优秀"),
    (155, 4, "Kebijaksanaan, Pengalaman & Refleksi Belajar", "经验总结、智慧领悟与终身学习",
     "Pelajaran hidup, pengalaman berharga, wawasan, dan refleksi diri.",
     "wisdom wise experience lesson insight reflect review master skill knowledge learn study",
     "智慧经验教训领悟总结掌握知识学"),

    # Macro 6: Bab 156-165
    (156, 5, "Profesi, Rekrutmen & Perjalanan Karier", "各行各业、求职招聘与职业规划",
     "Beragam profesi, lamaran kerja, wawancara, promosi, dan pensiun.",
     "job career profession occupation hire recruit apply resume interview employ salary wage promote retire",
     "职行业聘招简历面试薪资升退"),
    (157, 5, "Lingkungan Kantor, Rapat & Kolaborasi Tim", "办公实务、会议沟通与团队协作",
     "Kantor, dokumen, rapat, laporan, rekan kerja, dan kerja sama tim.",
     "office meeting conference report document file folder memo schedule team cooperate collaborate",
     "办公会议报告文件资料日程团队合作"),
    (158, 5, "Manajemen, Kepemimpinan & Pengambilan Keputusan", "组织管理、领导决策与任务分工",
     "Pemimpin, koordinasi, instruksi, pengawasan, dan strategi keputusan.",
     "manage leader boss director supervise command instruct organize arrange decide decision policy strategy",
     "管理领导指挥安排组织决策策略"),
    (159, 5, "Perusahaan, Industri, Produksi & Kualitas", "企业运营、工业制造与品质把控",
     "Korporasi, pabrik, jalur produksi, bahan baku, dan kontrol kualitas.",
     "company enterprise firm factory industry produce manufacture material quality standard machine equipment",
     "企业公司工厂工业生产制造质量设备"),
    (160, 5, "Perdagangan, Pemasaran, Merek & Promosi", "商业贸易、市场营销与品牌推广",
     "Pasar, iklan, merek dagang, pelanggan, penjualan, dan ekspor-impor.",
     "trade commerce business market brand advertise promote sell sales customer client retail wholesale export import",
     "商贸市场品牌广告推销顾客售进出口"),
    (161, 5, "Keuangan, Perbankan, Investasi & Anggaran", "金融理财、收支预算与资金流转",
     "Bank, rekening, pinjaman, bunga, pajak, laba, rugi, dan investasi.",
     "finance bank account money fund capital invest stock loan interest tax profit loss budget income expense",
     "金融银行账资金投资贷款利息税利亏"),
    (162, 5, "Kontrak, Negosiasi, Kemitraan & Kesepakatan", "商务谈判、合作协议与互利共赢",
     "Perjanjian bisnis, syarat, tanda tangan, negosiasi, dan kemitraan.",
     "contract agreement treaty negotiate bargain sign seal term condition clause partner deal",
     "合同协议谈判签条约伙伴成交"),
    (163, 5, "Kewirausahaan, Inovasi Bisnis & Daya Saing", "创业创新、商业竞争与市场机遇",
     "Merintis usaha, peluang pasar, persaingan, risiko, dan keunggulan.",
     "startup entrepreneur compete competition rival advantage opportunity risk challenge profit expand",
     "创业竞争对手优势机遇风险挑战"),
    (164, 5, "Efisiensi Kerja, Target, Proyek & Hasil Nyata", "工作效率、目标执行与成果交付",
     "Produktivitas, target proyek, tenggat waktu, pelaksanaan, dan capaian.",
     "efficient efficiency target goal project task execute implement achieve result outcome effect progress",
     "效率目标项目任务执行实现成果效"),
    (165, 5, "Etos Kerja, Tanggung Jawab & Dedikasi Profesional", "职业操守、责任担当与敬业精神",
     "Disiplin kerja, amanah, ketekunan, kesungguhan, dan profesionalisme.",
     "duty responsibility diligent earnest serious strict dedicate devote persist effort strive",
     "责任义务勤奋认真严格敬业努力"),

    # Macro 7: Bab 166-175
    (166, 6, "Kota, Desa, Infrastruktur & Tata Ruang Publik", "城乡建设、公共设施与社区风貌",
     "Perkotaan, pedesaan, jalan raya, gedung, taman kota, dan fasilitas umum.",
     "city town village urban rural street road avenue square park building bridge tower facility public community",
     "城乡市村街路广场楼桥设施公共社区"),
    (167, 6, "Transportasi, Lalu Lintas & Perjalanan Jauh", "交通运输、出行路线与一路顺风",
     "Kereta, pesawat, kapal, kendaraan, tiket, rute, dan keselamatan jalan.",
     "traffic transport vehicle car bus train plane ship boat flight ticket route drive ride sail voyage",
     "交通车船航飞票路驶乘运旅途"),
    (168, 6, "Hukum, Peraturan, Hak & Keadilan Sosial", "法律法规、权利义务与公平正义",
     "Undang-undang, pengadilan, polisi, hak, pelanggaran, dan keadilan.",
     "law legal rule regulation court judge lawyer police crime illegal punish right justice fair",
     "法律规章法院警罪罚权利公平正义"),
    (169, 6, "Pemerintahan, Kebijakan & Layanan Publik", "政务管理、公共政策与社会服务",
     "Negara, pemerintah, pejabat, kebijakan publik, pajak, dan administrasi.",
     "government state nation official politics policy reform ministry citizen society public welfare",
     "政府国家官政政策改革公民社会福利"),
    (170, 6, "Berita, Jurnalisme, Opini Publik & Penerbitan", "新闻传媒、舆论报道与出版传播",
     "Media massa, wartawan, koran, majalah, siaran, dan buku terbitan.",
     "news media press journalist reporter newspaper magazine broadcast publish editor opinion rumor",
     "新闻媒体记者报刊杂志广播出版舆论"),
    (171, 6, "Internet, Komputer, Perangkat Lunak & Era Digital", "网络信息、数字技术与智能工具",
     "Komputer, internet, perangkat lunak, data, unduh, dan teknologi digital.",
     "internet web computer software hardware program data digital screen keyboard click download upload app tech",
     "网络电脑软件硬件程序数据数字屏网"),
    (172, 6, "Telekomunikasi, Pesan, Jaringan & Konektivitas", "现代通信、联络方式与信息传递",
     "Telepon, sinyal, pesan singkat, kontak, dan arus informasi modern.",
     "phone call message signal network contact connect communicate link inform notify transmit",
     "电话信号联系沟通通知传递信息"),
    (173, 6, "Seni, Sastra, Musik, Film & Pertunjukan", "文学艺术、音乐影视与舞台魅力",
     "Lukisan, musik, drama, film, novel, panggung, dan apresiasi seni.",
     "art literature novel poem music song instrument dance paint draw film movie theater stage actor perform",
     "艺术文学小说诗音乐舞画影剧舞台演"),
    (174, 6, "Sejarah, Tradisi, Warisan & Peradaban Tiongkok", "历史传承、传统习俗与中华民族",
     "Dinasti, peninggalan sejarah, adat istiadat, dan warisan budaya bangsa.",
     "history ancient dynasty tradition heritage culture custom temple palace museum ancestor nation",
     "历史古代传统遗产文化习俗庙宫民族"),
    (175, 6, "Pariwisata, Lintas Budaya & Wawasan Global", "观光旅游、跨文化交流与国际视野",
     "Destinasi wisata, pemandangan, paspor, luar negeri, dan dialog global.",
     "tour travel tourist scenery landscape sightsee passport visa abroad foreign international global exchange",
     "旅游观光风景名胜签证国外国际交流"),

    # Macro 8: Bab 176-185
    (176, 7, "Waktu, Kronologi, Urutan & Momentum Kejadian", "时间节点、先后顺序与时机把握",
     "Durasi, periode, abad, awal-akhir, serentak, dan ketepatan waktu.",
     "time period era century moment instant temporary permanent early late advance delay sequence order",
     "时间期代瞬暂永早晚先后顺序趁"),
    (177, 7, "Perubahan, Tren, Proses & Transformasi", "发展演变、趋势动态与转折变化",
     "Perkembangan, peningkatan, penurunan, pergeseran, dan dinamika tren.",
     "change transform develop evolve grow increase rise decline drop trend shift turn process",
     "变化发展演变增长降趋势转过程"),
    (178, 7, "Sebab-Akibat, Syarat, Tujuan & Konsekuensi", "因果逻辑、条件假设与目的结果",
     "Penyebab, dampak, syarat mutlak, tujuan, dan akibat suatu tindakan.",
     "cause reason result effect consequence influence impact purpose aim condition require",
     "因果由结果影响目的条件导致"),
    (179, 7, "Perbandingan, Kontras, Derajat & Skala Intensitas", "比较对照、程度副词与强弱梯度",
     "Adverbia derajat, sangat, agak, terlalu, serupa, dan perbedaan kontras.",
     "compare contrast differ similar equal degree very extremely slightly quite rather excess intense",
     "比较对照异同程度极其颇略太甚"),
    (180, 7, "Kuantitas, Satuan, Pengelompokan & Kelengkapan", "数量范畴、量词搭配与整体局部",
     "Kata bantu bilangan, keseluruhan, sebagian, surplus, dan kelengkapan.",
     "measure classifier quantity amount total whole entire part partial portion surplus lack sufficient",
     "量词个件份套批群总全部分余缺足"),
    (181, 7, "Kemungkinan, Kepastian, Keraguan & Prediksi", "推测估计、绝对必然与概率判断",
     "Dugaan, kepastian mutlak, keraguan, probabilitas, dan prediksi.",
     "possible probable certain sure definite absolute doubt suspect guess estimate predict maybe perhaps",
     "可能必然确定绝对怀疑猜估计也许"),
    (182, 7, "Kata Penghubung, Transisi & Kohesi Paragraf", "关联连词、句间衔接与语篇连贯",
     "Konjungsi tingkat lanjut untuk merangkai argumen dan wacana koheren.",
     "although though however nevertheless therefore thus hence furthermore moreover besides unless otherwise whether",
     "虽然但是然而因此于是并且此外除非"),
    (183, 7, "Tindakan Kompleks, Interaksi & Penyelesaian", "复合动作、处置应对与推进落实",
     "Kata kerja aktif penanganan, penyesuaian, pengikatan, dan penyelesaian.",
     "handle manage deal adjust tune tie fasten arrange settle complete finish continue maintain",
     "处理调整系办完成继续保持推动"),
    (184, 7, "Penilaian, Kritik, Apresiasi & Sudut Pandang", "评价观点、赞美批评与多元视角",
     "Opini, sudut pandang, evaluasi objektif, kelebihan, dan kekurangan.",
     "evaluate comment opinion view perspective aspect advantage disadvantage merit flaw praise criticize",
     "评价观点角度方面优缺点批评赞"),
    (185, 7, "Idiom Empat Karakter & Grand Sintesis HSK 5", "成语荟萃与新HSK五级终极融通",
     "Ungkapan empat karakter pilihan dan sintesis komprehensif New HSK 5.",
     "idiom proverb colorful rich all trades bon voyage joys sorrows comprehensive synthesis",
     "成语丰富多彩各行各业五颜六色酸甜苦辣一路顺风"),
]

# ---------------------------------------------------------------------------
# Macro Modules & Chapter Definitions: NEW HSK 6 (90 Chapters: Bab 186..275)
# ---------------------------------------------------------------------------
HSK6_MACROS = [
    ("Modul Makro 1", "Psikologi Mendalam, Moralitas & Karakter Manusia", "深层心理、道德修养与人性洞察"),
    ("Modul Makro 2", "Kehidupan Sosial, Keluarga & Dinamika Komunitas", "社会百态、家庭伦理与民生万象"),
    ("Modul Makro 3", "Tubuh, Kedokteran Modern, Nutrisi & Gaya Hidup", "生命科学、现代医学与健康养生"),
    ("Modul Makro 4", "Bumi, Ekosistem, Energi & Alam Semesta", "地球生态、自然奇观与宇宙探索"),
    ("Modul Makro 5", "Ilmu Pengetahuan, Teknologi Tinggi & Inovasi Digital", "前沿科技、人工智能与工程制造"),
    ("Modul Makro 6", "Ekonomi Makro, Keuangan, Bisnis & Manajemen", "宏观经济、金融资本与商业战略"),
    ("Modul Makro 7", "Politik, Hukum, Diplomasi & Tata Kelola Global", "政治法治、国际关系与全球治理"),
    ("Modul Makro 8", "Seni, Sastra, Sejarah, Filsafat & Pendidikan Tinggi", "人文艺术、历史哲学与高等教育"),
    ("Modul Makro 9", "Retorika Akademik, Idiom Chengyu & Sintesis HSK 6", "高阶修辞、成语典故与六级大成"),
]

HSK6_CHAPTERS = [
    # Macro 1: Bab 186-195
    (186, 0, "Dinamika Batin, Perasaan Halus & Gejolak Emosi", "细腻情感、内心波澜与情绪共鸣",
     "Nuansa emosi mendalam, haru, kagum, gairah, dan kepekaan rasa.",
     "emotion feeling passion move touch thrill admire cherish fond affection sentimental tender delight",
     "情感动衷眷恋欣喜激荡触感"),
    (187, 0, "Keberanian, Keteguhan Tekad & Daya Juang", "勇敢坚毅、意志品质与百折不挠",
     "Kegigihan, keberanian menghadapi rintangan, tekad baja, dan ketabahan.",
     "brave bold courage firm resolute persist persevere endure tough stubborn will resolve heroic",
     "勇毅坚韧顽强屈挠毅志豪"),
    (188, 0, "Keraguan, Kecemasan, Trauma & Beban Mental", "困惑焦虑、心理压力与内心挣扎",
     "Kebingungan, kecemasan berat, ketakutan, putus asa, dan luka batin.",
     "anxious worry panic dread horror despair depress frustrate confuse puzzle perplex bitter lonely grief",
     "焦虑惶恐慌绝望沮丧困惑迷茫郁"),
    (189, 0, "Kesombongan, Ego, Prasangka & Sikap Kritis", "傲慢偏见、自我审视与谦逊反思",
     "Kesombongan, iri hati, prasangka, kemunafikan, dan kerendahan hati.",
     "arrogant proud boast jealous envy prejudice bias selfish greedy hypocrite modest humble ashamed",
     "傲骄妒嫉偏见私贪虚伪谦惭愧"),
    (190, 0, "Kebajikan, Ketulusan, Pengorbanan & Nurani", "仁爱真诚、无私奉献与良知操守",
     "Ketulusan, kemurahan hati, pengorbanan, hati nurani, dan kebajikan.",
     "virtue moral conscience sincere honest generous sacrifice devote noble pure kind benevolent",
     "德良知诚恳慷慨奉献崇高纯善仁"),
    (191, 0, "Motivasi, Ambisi, Impian & Pencarian Makna", "理想抱负、内在动力与人生追求",
     "Cita-cita luhur, ambisi, gairah berkarya, harapan, dan panggilan hidup.",
     "ambition ideal dream aspire yearn long eager motivate inspire pursue strive goal destiny",
     "志抱负理想渴望憧憬追求动力"),
    (192, 0, "Bakat, Kecerdasan, Keahlian & Potensi Diri", "多才多艺、天赋潜能与个人修为",
     "Kecerdasan, bakat alami, keterampilan tinggi, dan pengembangan diri.",
     "talent gift genius clever smart intelligent versatile skill adept proficient potential cultivate",
     "才艺天赋智聪慧潜能修养熟练"),
    (193, 0, "Kebiasaan, Disiplin, Pengendalian Diri & Kedewasaan", "自律克制、习惯养成与心智成熟",
     "Disiplin diri, kesabaran, pengendalian emosi, dan kematangan berpikir.",
     "discipline restrain control self mature calm sober cautious prudent habit routine steady",
     "自律克制成熟稳重谨慎清醒习惯"),
    (194, 0, "Relasi Interpersonal, Kepercayaan & Kesetiaan", "人际纽带、信赖默契与忠诚守信",
     "Ikatan batin, kesetiaan, saling percaya, dan kekompakan antarmanusia.",
     "trust loyal faithful intimate bond friendship companion ally betray deceive rely depend",
     "信赖忠诚默契友盟背叛欺骗依"),
    (195, 0, "Konflik Batin, Rekonsiliasi & Ketenangan Jiwa", "心结释怀、宽容和解与宁静致远",
     "Toleransi, pemaafan, ketenangan batin, dan berdamai dengan keadaan.",
     "forgive tolerate pardon reconcile peace calm tranquil serene soothe comfort relieve",
     "宽容原谅和解宁静安详释怀慰"),

    # Macro 2: Bab 196-205
    (196, 1, "Struktur Keluarga, Generasi & Pengasuhan Anak", "家庭代际、抚育传承与亲情守望",
     "Hubungan antargenerasi, mendidik anak, bakti, dan keharmonisan rumah tangga.",
     "family parent child offspring raise foster nurture ancestor descent sibling spouse marriage",
     "家亲子抚育养孝代辈祖姻婚"),
    (197, 1, "Kehidupan Sehari-hari, Sandang, Pangan & Papan", "衣食住行、柴米油盐与市井生活",
     "Kebutuhan pokok, rumah tangga, barang harian, dan kehidupan sehari-hari.",
     "necessity livelihood household daily shelter residence furniture appliance utensil chore",
     "衣食住行民生居宅器具日用"),
    (198, 1, "Keramaian Kota, Komunitas & Kehidupan Bertetangga", "千家万户、人山人海与邻里烟火",
     "Kehidupan warga, keramaian, komunitas lokal, dan dinamika lingkungan.",
     "crowd bustling lively neighbor community resident household street alley town",
     "千家万户人山人海邻里居民闹市"),
    (199, 1, "Etiket Resmi, Diplomasi Sosial & Jamuan Kehormatan", "礼节规矩、社交分寸与待客之道",
     "Tata krama formal, penyambutan tamu, undangan, dan sopan santun tinggi.",
     "etiquette protocol ceremony courtesy polite greet welcome host guest banquet toast",
     "礼仪节规矩待客迎宴敬贺"),
    (200, 1, "Fenomena Sosial, Kesenjangan & Perubahan Gaya Hidup", "社会现象、时代变迁与生活潮流",
     "Arus tren sosial, kesenjangan, gaya hidup urban, dan dinamika zaman.",
     "phenomenon trend fashion wave gap disparity modern lifestyle custom social",
     "现象潮流趋势时尚差距社会风气"),
    (201, 1, "Kesejahteraan Publik, Filantropi & Kepedulian Sosial", "公益慈善、民生保障与社会帮扶",
     "Amal, donasi, relawan, jaminan sosial, dan solidaritas kemanusiaan.",
     "charity donate volunteer welfare relief aid assist subsidy poor rescue public",
     "公益慈善捐赠志愿福利救助扶贫"),
    (202, 1, "Kependudukan, Urbanisasi & Mobilitas Masyarakat", "人口流动、城市化与区域变迁",
     "Populasi, migrasi, urbanisasi, kepadatan penduduk, dan demografi.",
     "population migrate emigrate immigrate urban rural dense scatter crowd settle",
     "人口迁移流动城市化密集分布"),
    (203, 1, "Keamanan Publik, Ketertiban & Pencegahan Risiko", "公共安全、秩序维护与风险防范",
     "Keamanan lingkungan, patroli, pencegahan bahaya, dan ketertiban umum.",
     "security order patrol guard watch alert caution prevent hazard accident",
     "治安秩序巡逻警卫防范隐患安全"),
    (204, 1, "Tradisi Rakyat, Upacara, Adat & Simbol Budaya", "民俗风情、礼俗仪式与文化符号",
     "Festival rakyat, ritual adat, simbol keberuntungan, dan kearifan lokal.",
     "folk custom ritual ceremony festival symbol auspicious blessing myth legend",
     "民俗风情仪式祭礼节祥瑞传说"),
    (205, 1, "Reputasi, Kehormatan, Pengaruh & Status Sosial", "声望地位、社会影响与口碑赞誉",
     "Nama baik, prestasi sosial, kehormatan, pengaruh, dan keteladanan.",
     "reputation prestige honor glory fame status rank influence authority celebrity",
     "声望名誉荣耀地位影响权威口碑"),

    # Macro 3: Bab 206-215
    (206, 2, "Organ Tubuh, Fisiologi & Sistem Biologis", "生理机能、器官系统与生命机理",
     "Organ dalam, saraf, sel, gen, metabolisme, dan mekanisme biologis.",
     "organ nerve cell gene tissue vessel artery vein skeleton joint physiology biology",
     "器官神经细胞基因脉骨关节生理"),
    (207, 2, "Gerak Halus, Refleks, Ekspresi & Bahasa Tubuh", "细微动作、神态表情与肢体语言",
     "Tatapan, kerutan, gerakan tangan, postur, meludah, menggulung, dan gestur.",
     "gesture gaze stare glance wink frown shrug kneel crouch spit vomit roll curl scatter",
     "盯瞪眨皱耸吐卷散挪搓揉捏抚"),
    (208, 2, "Patologi, Gangguan Kesehatan & Kondisi Klinis", "疾病机理、症状表现与临床观察",
     "Infeksi, peradangan, kronis, cacat, gejala klinis, dan gangguan tubuh.",
     "disease virus bacteria infect cancer tumor chronic acute symptom paralyze blind deaf",
     "病毒菌感染癌炎症瘫痪残症状"),
    (209, 2, "Diagnosis, Terapi, Pembedahan & Farmasi", "诊疗技术、医药护理与康复治疗",
     "Resep, dosis, terapi medis, pembedahan, perawatan, dan pemulihan klinis.",
     "diagnose therapy surgery operate medicine dose pharmacy vaccine clinic nurse heal",
     "诊疗手术药剂疫苗护理康复医"),
    (210, 2, "Pencegahan Penyakit, Imunitas & Kesehatan Masyarakat", "疾病预防、免疫健康与公共卫生",
     "Karantina, sterilisasi, kekebalan tubuh, sanitasi, dan wabah.",
     "prevent immune epidemic quarantine sterilize hygiene sanitary health",
     "预防免疫疫情隔离消毒卫生保健"),
    (211, 2, "Gizi, Kuliner Sehat, Rasa & Pengolahan Pangan", "饮食营养、风味烹调与食品安全",
     "Bahan pangan olahan, cita rasa, pengawetan, nutrisi, dan keamanan pangan.",
     "food grain flour oil spice cook stew roast bake flavor taste appetite digest nutrition",
     "粮油食材烹调味佳肴鲜营养食"),
    (212, 2, "Kebugaran, Terapi Pijat, Relaksasi & Pemulihan", "养生保健、按摩舒缓与身心调理",
     "Pijat, akupunktur, relaksasi otot, kebugaran, dan peremajaan tubuh.",
     "massage relax soothe fitness yoga exercise stretch sweat refresh vitality",
     "按摩养生舒缓健身调理筋骨活力"),
    (213, 2, "Olahraga Prestasi, Strategi Tim & Sportivitas", "竞技体育、战术配合与赛场精神",
     "Turnamen, taktik bertanding, rekor, kualifikasi, dan semangat juara.",
     "sport tournament league tactic strategy record medal champion athlete stadium",
     "竞技赛事战术纪录奖牌冠军赛"),
    (214, 2, "Estetika Diri, Busana, Perhiasan & Kerapian", "仪容修饰、服饰美学与精致生活",
     "Perhiasan, kosmetik, mode elegan, tekstur kain, dan kerapian diri.",
     "jewelry gem pearl cosmetic dress silk satin textile dye tailor elegant graceful",
     "珠宝首饰化妆服饰锦缎雅致"),
    (215, 2, "Ketahanan Fisik, Kelelahan & Adaptasi Tubuh", "体能耐力、劳逸结合与生理适应",
     "Stamina, kelelahan kronis, daya tahan, tidur, dan adaptasi fisik.",
     "stamina endure fatigue weary exhaust sleep wake adapt adjust physical",
     "耐力体能疲劳倦睡醒适应劳逸"),

    # Macro 4: Bab 216-225
    (216, 3, "Pesisir, Sungai, Pegunungan & Geologi Bumi", "海岸山岳、地形地貌与地质演化",
     "Tepi pantai, tebing, ngarai, cekungan, batuan, dan struktur geologi.",
     "shore coast bank cliff canyon basin plateau glacier rock stone mineral geology",
     "岸滩崖峡盆高原岩石地质山川"),
    (217, 3, "Atmosfer, Iklim Global, Badai & Fenomena Alam", "气象变化、风云雷电与自然奇观",
     "Tekanan udara, curah hujan, kabut, badai, embun, dan dinamika atmosfer.",
     "atmosphere climate weather storm gale hurricane mist fog dew frost hail drought",
     "气象风暴雾露霜雹云雷雨旱"),
    (218, 3, "Botani, Pertanian Modern, Panen & Kehutanan", "植物生态、现代农业与丰收林木",
     "Irigasi, pupuk, bibit, panen raya, hutan lindung, dan hortikultura.",
     "botany plant crop grain harvest irrigate fertilizer soil sprout blossom timber forest",
     "植物农耕灌溉施肥土壤芽穗林木"),
    (219, 3, "Zoologi, Habitat Satwa & Keanekaragaman Hayati", "动物习性、栖息生态与生物多样",
     "Spesies langka, migrasi hewan, rantai makanan, dan ekosistem satwa.",
     "species wildlife mammal reptile bird beast prey predator nest flock herd habitat",
     "物种兽禽虫鱼栖息繁殖生态"),
    (220, 3, "Eksplorasi Antariksa, Astronomi & Tata Surya", "星空宇宙、航天探索与天体奥秘",
     "Planet, orbit, satelit, galaksi, gravitasi, dan eksplorasi luar angkasa.",
     "space universe galaxy planet star orbit satellite rocket spacecraft gravity astronomy",
     "宇宙星空行星轨道卫星航天引力"),
    (221, 3, "Konservasi Lingkungan, Polusi & Ekologi Berkelanjutan", "环境治理、生态保护与可持续发展",
     "Emisi, limbah, daur ulang, pelestarian hutan, dan pembangunan hijau.",
     "ecology conserve preserve pollute emission waste carbon green sustainable",
     "生态保护治理污染排放废低碳"),
    (222, 3, "Sumber Daya Alam, Mineral, Energi & Kelistrikan", "矿产能源、电力动力与资源调度",
     "Tambang, bahan bakar, pembangkit listrik, tenaga surya, dan cadangan alam.",
     "mineral ore mine fuel oil gas nuclear solar wind power electric energy reserve",
     "矿产燃料石油电力能源储备开采"),
    (223, 3, "Fisika Materi, Kimia, Suhu & Reaksi Alam", "物质属性、理化变化与能量转换",
     "Molekul, unsur, magnet, tekanan, penguapan, pembekuan, dan reaksi kimia.",
     "physics chemistry atom molecule element acid metal magnet melt freeze evaporate",
     "物理化学分子元素磁融化蒸发"),
    (224, 3, "Bencana, Krisis Alam, Evakuasi & Pemulihan", "灾害应对、抢险救援与灾后重建",
     "Gempa, letusan, longsor, tim SAR, evakuasi, dan rekonstruksi pascabencana.",
     "disaster quake flood fire rescue evacuate relief rebuild collapse ruin",
     "灾害震洪涝救援疏散抢险重建"),
    (225, 3, "Lanskap, Pemandangan Mempesona & Harmoni Alam", "迷人风光、田园景致与人与自然",
     "Pesona panorama, keasrian alam, taman, dan ketenteraman pemandangan.",
     "charming scenic landscape panorama picturesque tranquil idyllic beauty",
     "迷人风光景致秀丽壮观田园"),

    # Macro 5: Bab 226-235
    (226, 4, "Kecerdasan Buatan, Algoritma & Transformasi Digital", "人工智能、数字浪潮与智能未来",
     "AI, otomatisasi, robotika, komputasi cerdas, dan era transformasi digital.",
     "artificial intelligence smart robot algorithm digital virtual automate",
     "人工智能机器算法数字智能虚拟"),
    (227, 4, "Teknologi Tinggi, Riset Ilmiah & Terobosan Baru", "高新技术、科研攻关与创新突破",
     "Teknologi mutakhir, paten, laboratorium, inovasi, dan penemuan strategis.",
     "high technology innovate breakthrough patent research invent pioneer frontier",
     "高新技术科研突破专利创新前沿"),
    (228, 4, "Perangkat Keras, Mesin, Gangguan & Pemeliharaan", "机械装置、故障排查与精密维修",
     "Komponen mesin, malfungsi, perbaikan teknis, turbin, dan perkakas presisi.",
     "machine engine gear motor device apparatus breakdown malfunction repair maintain",
     "机械装置零件故障维修运转仪器"),
    (229, 4, "Jaringan Informasi, Data, Keamanan Siber & Cloud", "信息网络、数据处理与数字安全",
     "Basis data, enkripsi, server, perangkat lunak, dan tata kelola informasi.",
     "data database network cyber server code software program encrypt upload download",
     "数据网络信息程序编码软件系统"),
    (230, 4, "Arsitektur, Konstruksi, Jembatan & Rekayasa Sipil", "建筑工程、结构施工与城市地标",
     "Pondasi, beton, terowongan, gedung pencakar langit, dan konstruksi sipil.",
     "architect construct build concrete steel foundation tunnel dam bridge tower",
     "建筑工程施工结构隧道水坝桥梁"),
    (231, 4, "Transportasi Canggih, Penerbangan & Logistik Global", "现代交通、航空航运与物流枢纽",
     "Kereta cepat, bandara, pelabuhan, pelayaran, navigasi, dan logistik.",
     "aviation flight harbor port vessel voyage railway logistics freight navigate",
     "航空港航运铁路物流货运导航"),
    (232, 4, "Manufaktur, Otomasi, Bahan Baku & Standar Industri", "工业生产、制造工艺与质量体系",
     "Proses manufaktur, perakitan, bahan sintetis, tekstil, dan standar mutu.",
     "manufacture process assemble craft raw material synthetic plastic standard",
     "制造工艺加工原料合成标准工业"),
    (233, 4, "Pengukuran, Eksperimen, Instrumen & Presisi Ilmiah", "实验观测、精密仪器与科学验证",
     "Alat ukur, kalibrasi, sampel, verifikasi empiris, dan ketepatan data.",
     "measure precision accurate sample verify detect test lab instrument micro",
     "测量精密精确检测样本验证实验"),
    (234, 4, "Telekomunikasi, Satelit, Sinyal & Media Interaktif", "通信传输、信号网络与智慧互联",
     "Gelombang, transmisi sinyal, frekuensi, nirkabel, dan konektivitas global.",
     "signal wave frequency transmit wireless satellite broadcast channel telecom",
     "信号电波频率传输无线通信频道"),
    (235, 4, "Etika Teknologi, Inovasi Masa Depan & Revolusi Industri", "科技变革、前沿趋势与产业升级",
     "Dampak sosial teknologi, modernisasi industri, dan visi masa depan.",
     "revolution upgrade modern advance progress future trend transform tech",
     "革命升级现代进步未来趋势变革"),

    # Macro 6: Bab 236-245
    (236, 5, "Ekonomi Makro, Pertumbuhan, Pendapatan & Pasar", "宏观经济、人均指标与市场脉动",
     "PDB, pendapatan per kapita, inflasi, daya beli, dan siklus ekonomi.",
     "economy macro per capita income inflation gdp growth market cycle demand supply",
     "经济宏观人均收入通胀供求市场"),
    (237, 5, "Korporasi, Merger, Akuisisi & Struktur Organisasi", "企业合并、集团架构与公司治理",
     "Penggabungan perusahaan, anak usaha, dewan direksi, dan struktur korporat.",
     "merge combine corporation group subsidiary board director structure firm",
     "合并集团企业公司机构董事治理"),
    (238, 5, "Keuangan, Investasi, Saham, Pajak & Aset", "金融资本、投资理财与税务资产",
     "Bursa saham, obligasi, dividen, aset, kredit, asuransi, dan perpajakan.",
     "finance capital invest stock share bond asset credit insurance tax debt fund",
     "金融资本股票债券资产保险税债"),
    (239, 5, "Perdagangan Internasional, Ekspor-Impor & Bea Cukai", "国际贸易、进出口岸与全球商贸",
     "Tarif, bea cukai, komoditas global, valuta asing, dan neraca dagang.",
     "trade tariff customs export import commodity currency exchange quota",
     "贸易关税海关进出口外汇商品"),
    (240, 5, "Strategi Bisnis, Persaingan, Merek & Konsumen", "商业战略、市场竞争与消费洞察",
     "Pangsa pasar, monopoli, promosi, inovasi produk, dan loyalitas konsumen.",
     "strategy compete monopoly brand consumer market promote advertise rival",
     "战略竞争垄断品牌消费营销对手"),
    (241, 5, "Manajemen Proyek, Koordinasi, Target & Evaluasi", "项目管理、统筹协调与绩效评估",
     "Perencanaan strategis, alokasi sumber daya, koordinasi, dan audit kinerja.",
     "project coordinate allocate schedule supervise assess evaluate performance",
     "项目统筹协调分配考核绩效管理"),
    (242, 5, "Kontrak, Negosiasi, Hak Kekayaan & Kepatuhan", "契约谈判、权益保障与合规经营",
     "Klausul perjanjian, jaminan, hak cipta, arbitrase, dan kepatuhan bisnis.",
     "contract clause guarantee copyright patent comply breach negotiate deal",
     "契约条款担保版权合规违约谈判"),
    (243, 5, "Dunia Kerja, Kepemimpinan, Promosi & Profesionalisme", "职场进阶、领导艺术与团队建设",
     "Karier eksekutif, delegasi tugas, pelatihan SDM, dan budaya kerja.",
     "career executive leadership promote recruit resign staff employee welfare",
     "职场晋升辞职雇佣员工骨干领导"),
    (244, 5, "Kewirausahaan, Risiko Usaha, Modal & Ekspansi", "创业拼搏、商业模式与风险管控",
     "Modal ventura, ekspansi cabang, mitigasi kerugian, dan kebangkrutan.",
     "venture startup capital risk bankrupt profit loss expand scale",
     "创业融资风险破产盈利亏损扩张"),
    (245, 5, "Layanan Pelanggan, Distribusi, Gudang & Rantai Pasok", "供应链条、渠道分销与品质服务",
     "Stok barang, pergudangan, distribusi ritel, pengiriman, dan purnajual.",
     "supply chain distribute warehouse stock inventory retail wholesale deliver",
     "供应渠道仓库库存批发零售配送"),

    # Macro 7: Bab 246-255
    (246, 6, "Hukum, Perundang-undangan, Larangan & Sanksi", "法律条文、严禁规范与司法惩戒",
     "Konstitusi, larangan keras, pelanggaran hukum, hukuman, dan supremasi hukum.",
     "law constitution prohibit forbid ban legal illegal crime punish penalty",
     "宪法严禁禁止违法犯罪刑罚条文"),
    (247, 6, "Peradilan, Kasus Hukum, Bukti & Pembelaan", "司法案例、证据调查与公正裁决",
     "Studi kasus, penyelidikan, saksi, vonis pengadilan, dan pembelaan hukum.",
     "case trial court sue accuse defend witness evidence verdict sentence",
     "案例起诉辩护证人证据判决审理"),
    (248, 6, "Pemerintahan, Birokrasi, Kebijakan & Reformasi", "国家治理、行政改革与政策推行",
     "Administrasi negara, kebijakan publik, dekrit, otonomi, dan reformasi.",
     "govern administration bureau policy decree reform regime state official",
     "行政政务政策改革机构体制官方"),
    (249, 6, "Diplomasi, Hubungan Internasional & Kerja Sama Global", "外交斡旋、海内外交流与国际合作",
     "Kedutaan, perjanjian bilateral, diaspora dalam-luar negeri, dan diplomasi.",
     "diplomat embassy treaty alliance abroad overseas international summit",
     "外交使馆海内外盟邦国际峰会"),
    (250, 6, "Pertahanan, Keamanan Nasional, Konflik & Perdamaian", "国防安全、战略博弈与和平共处",
     "Militer, strategi pertahanan, gencatan senjata, senjata, dan perdamaian.",
     "military army weapon war battle combat defend invade peace truce",
     "军事武装战争防卫侵略和平战役"),
    (251, 6, "Hak Asasi, Kewarganegaraan, Demokrasi & Partisipasi", "公民权利、社会参与与制度建设",
     "Pemilihan, perwakilan rakyat, kebebasan, kesetaraan, dan partisipasi sipil.",
     "citizen right vote elect democracy freedom liberty equal represent",
     "公民选举民主自由平等代表权利"),
    (252, 6, "Regulasi, Pengawasan, Transparansi & Akuntabilitas", "制度监管、审计监督与廉洁自律",
     "Inspeksi, pengawasan publik, antikorupsi, integritas, dan akuntabilitas.",
     "supervise inspect audit regulate transparent corrupt honest clean",
     "监管监督审计廉洁腐败透明审查"),
    (253, 6, "Geopolitik, Wilayah, Perbatasan & Kedaulatan", "地缘格局、疆域主权与区域协作",
     "Kedaulatan negara, garis batas, provinsi, wilayah otonom, dan geopolitik.",
     "territory border frontier sovereignty region province district zone",
     "疆域边境主权领土区域省界"),
    (254, 6, "Krisis, Negosiasi Damai, Resolusi & Stabilitas", "危机化解、多边协商与局势稳定",
     "Mediasi konflik, kompromi, konsensus, stabilitas sosial, dan perdamaian.",
     "crisis mediate compromise consensus negotiate resolve stable order",
     "危机斡旋妥协共识协商稳定局势"),
    (255, 6, "Media Berita, Opini Publik, Sensor & Komunikasi Massa", "新闻舆论、媒体传播与公众话语",
     "Redaksi, liputan investigasi, opini publik, propaganda, dan siaran pers.",
     "press media journalism editorial broadcast public opinion publish censor",
     "舆论新闻传媒报道刊登发布宣传"),

    # Macro 8: Bab 256-265
    (256, 7, "Pendidikan Tinggi, Akademisi, Gelar & Keilmuan", "高等教育、学术殿堂与入门深造",
     "Pengantar ilmu, akademi, seminar, mentor, gelar sarjana, dan riset ilmiah.",
     "academic academy scholar tutor mentor degree seminar enroll basics introduction",
     "学术学院导师学位研讨入门深造"),
    (257, 7, "Sastra, Puisi, Novel, Naskah & Kritik Karya", "文学名著、诗词歌赋与文本赏析",
     "Karya klasik, bait puisi, prosa, naskah asli, volume buku, dan kritik sastra.",
     "literature poem verse prose novel script volume book edition author",
     "文学诗词散文著作卷册篇稿"),
    (258, 7, "Seni Rupa, Kaligrafi, Patung & Estetika Visual", "书画雕塑、视觉美学与艺术创作",
     "Lukisan tinta, kaligrafi, ukiran, keramik, pameran, dan estetika rupa.",
     "calligraphy paint sketch sculpt carve ceramic exhibition gallery aesthetic",
     "书法绘画雕塑雕刻陶瓷展览美学"),
    (259, 7, "Musik, Teater, Tari, Film & Seni Pertunjukan", "音乐戏剧、舞台艺术与影视表达",
     "Orkestra, opera, koreografi, sutradara, peran panggung, dan melodi.",
     "music melody rhythm symphony opera drama theater dance film director",
     "音乐旋律戏剧舞台舞蹈影视导演"),
    (260, 7, "Sejarah Peradaban, Arkeologi, Dinasti & Warisan", "历史长河、文物古迹与文明演进",
     "Artefak kuno, penggalian arkeologi, kronik sejarah, dan kejayaan dinasti.",
     "history dynasty ancient relic antique archaeology ruin heritage civilization",
     "历史朝代文物古迹考古文明遗迹"),
    (261, 7, "Filsafat, Pemikiran, Nilai & Pandangan Dunia", "哲学思辨、价值理念与世界观照",
     "Etika, filsafat hidup, dialektika, kebenaran, ideologi, dan refleksi.",
     "philosophy thought idea truth value ethics doctrine ideology wisdom",
     "哲学思想真理价值理念伦理智慧"),
    (262, 7, "Bahasa, Retorika, Wacana Formal & Gaya Penulisan", "书面语体、修辞艺术与精准表达",
     "Gaya bahasa tulis, metafora, tata kalimat elegan, dan kejelasan narasi.",
     "rhetoric metaphor clear concise articulate eloquent grammar phrase",
     "修辞比喻清晰简练文言措辞表达"),
    (263, 7, "Arsitektur Klasik, Museum, Perpustakaan & Pariwisata Budaya", "古建遗韵、文博旅游与文化探寻",
     "Istana kuno, paviliun, taman klasik, museum, dan wisata warisan budaya.",
     "palace pavilion temple monument museum library scenic heritage tour",
     "宫殿亭台楼阁庙宇博物古建"),
    (264, 7, "Agama, Mitologi, Spiritualitas & Kearifan Timur", "精神信仰、神话传说与东方智慧",
     "Keyakinan spiritual, legenda kuno, meditasi, simbol sakral, dan harmoni.",
     "religion faith belief spirit soul sacred myth legend temple worship",
     "宗教信仰灵魂神圣神话祭祀禅"),
    (265, 7, "Pertukaran Budaya, Globalisasi & Identitas Bangsa", "文明互鉴、文化自信与全球视野",
     "Dialog antarbudaya, pelestarian identitas, integrasi global, dan toleransi.",
     "culture exchange global heritage identity diverse integrate",
     "文化交流全球多元融合传承民族"),

    # Macro 9: Bab 266-275
    (266, 8, "Kausalitas Kompleks, Premis, Hipotesis & Deduksi", "严密逻辑、假设推演与因果链条",
     "Penalaran deduktif, premis argumen, implikasi logis, dan sebab-akibat.",
     "premise deduce infer imply logic hypothesis suppose assume hence thus",
     "前提推论假设逻辑因果蕴含致使"),
    (267, 8, "Konsesi, Kontras Tajam, Pengecualian & Retorika Balik", "转折让步、反问强调与辩证表达",
     "Konjungsi konsesif, retorika penekanan, kontras tajam, dan pengecualian.",
     "however nevertheless albeit despite whereas rather instead except unless",
     "尽管纵然固然反之莫非岂非除非"),
    (268, 8, "Derajat Ekstrem, Intensitas, Proporsi & Batas", "极致程度、十足纯粹与精准尺度",
     "Intensitas maksimal, kemurnian, proporsi tepat, dan batas ambang.",
     "extreme utmost full complete pure sheer drastic intense limit scale",
     "十足极度纯粹彻头彻尾剧烈极限"),
    (269, 8, "Temporalitas Lanjut, Kronologi, Durasi & Momentum", "时序流转、瞬间永恒与节点把握",
     "Sekejap, abadi, berturut-turut, serempak, dan momentum krusial.",
     "instant eternal perpetual successive simultaneous interim prior subsequent",
     "瞬间永恒陆续相继暂且迄今顿时"),
    (270, 8, "Perubahan Drastis, Krisis, Titik Balik & Evolusi", "沧桑巨变、转折契机与兴衰演化",
     "Transformasi besar, pasang surut, kemerosotan, kebangkitan, dan titik balik.",
     "evolve transform flourish prosper decline wither surge plunge",
     "演变繁荣兴盛衰落剧变转折复苏"),
    (271, 8, "Penilaian Kritis, Analisis Mendalam & Objektivitas", "客观评判、深度剖析与权衡取舍",
     "Pertimbangan matang, kritik tajam, objektivitas, dan prioritas krusial.",
     "critical crucial vital essential objective weigh assess dissect",
     "至关重要客观剖析权衡评判关键"),
    (272, 8, "Tindakan Strategis, Implementasi & Pengendalian", "统筹部署、推进落实与精准调控",
     "Kata kerja formal untuk merancang, mengerahkan, mengeksekusi, dan mengawal.",
     "deploy implement enforce mobilize initiate launch curb restrain",
     "部署落实推行启动遏制统筹掌控"),
    (273, 8, "Idiom Chengyu Kehidupan, Keberhasilan & Perjuangan", "励志成语、一帆风顺与人生智慧",
     "Ungkapan empat karakter tentang kelancaran, kesamaan, dan ketekunan.",
     "plain sailing smooth going exactly the same versatile tens of thousands",
     "一帆风顺一模一样成千上万多才多艺"),
    (274, 8, "Idiom Chengyu Fenomena, Kejutan & Wawasan Umum", "典故成语、众所周知与大吃一惊",
     "Idiom empat karakter untuk keterkejutan, pengetahuan umum, dan wacana.",
     "as everyone knows greatly surprised crucially important sea of people",
     "众所周知大吃一惊至关重要人山人海"),
    (275, 8, "Grand Sintesis New HSK 6: Penguasaan Bahasa Tingkat Mahir", "融会贯通与新HSK六级终极巅峰",
     "Integrasi kosakata mahir, partikel nuansa akhir, dan puncak kurikulum HSK 6.",
     "particle synthesis mastery pinnacle fluent comprehensive",
     "啦嘛贯通巅峰综合精髓"),
]


def load_and_normalize(path, overrides):
    with open(path, "r", encoding="utf-8") as f:
        raw = json.load(f)
    items = []
    for x in raw:
        wid = x["id"]
        hz = x["hanzi"].strip()
        py = x.get("pinyin", "").strip()
        cat = x.get("category", "Kosakata").strip() or "Kosakata"
        id_m = (x.get("id_meaning") or x.get("meaning") or "").strip()
        en_m = (x.get("en") or "").strip()
        if wid in overrides:
            py, id_m, en_m = overrides[wid]
        items.append({
            "id": wid,
            "hanzi": hz,
            "pinyin": py,
            "category": cat,
            "meaning": id_m,
            "en": en_m,
        })
    return items


def tokenize(text):
    return set(re.findall(r"[a-z]+", text.lower()))


def assign_words_to_chapters(items, chapter_defs, capacity=20):
    """
    Semantically assign `len(items)` words to `len(chapter_defs)` chapters,
    each with exact capacity `capacity` (20 words).
    Uses multi-pass highest-margin greedy assignment so strong thematic matches
    are placed first and remaining words fill best-fitting thematic slots.
    """
    assert len(items) == len(chapter_defs) * capacity, (
        f"Mismatch: {len(items)} items vs {len(chapter_defs)}*{capacity}"
    )

    chap_kw = []
    chap_hz = []
    for ch in chapter_defs:
        kw_tokens = tokenize(ch[5] + " " + ch[2] + " " + ch[4])
        hz_chars = set(ch[6] + ch[3])
        chap_kw.append(kw_tokens)
        chap_hz.append(hz_chars)

    # Precompute score matrix: score[word_idx][chap_idx]
    scores = []
    for w in items:
        w_text = f"{w['en']} {w['meaning']} {w['category']}"
        w_tokens = tokenize(w_text)
        w_hz = set(w["hanzi"])
        is_4char = len(w["hanzi"]) >= 4

        row = []
        for ci, ch in enumerate(chapter_defs):
            s = 0.0
            # Exact Hanzi character overlap (strong semantic signal in Chinese!)
            hz_overlap = w_hz & chap_hz[ci]
            if hz_overlap:
                s += 4.5 * len(hz_overlap)
            # Full phrase substring bonus (e.g. chengyu directly listed in hints)
            if len(w["hanzi"]) >= 2 and w["hanzi"] in ch[6]:
                s += 30.0
            # Keyword token overlap
            kw_overlap = w_tokens & chap_kw[ci]
            if kw_overlap:
                s += 3.0 * len(kw_overlap)
            # Substring stem match for longer keywords
            for kw in chap_kw[ci]:
                if len(kw) >= 5 and kw in w_text.lower():
                    s += 1.2
            # 4-character idiom boost for idiom chapters
            if is_4char and ("成语" in ch[3] or "idiom" in ch[2].lower()):
                s += 15.0
            # Category hints
            cat_l = w["category"].lower()
            if "kata seru" in cat_l and ci == 0:
                s += 12.0
            if "kata sambung" in cat_l and ("konjungsi" in ch[4].lower() or "penghubung" in ch[2].lower() or "konsesi" in ch[2].lower()):
                s += 8.0
            if "satuan" in cat_l and ("satuan" in ch[2].lower() or "kuantitas" in ch[2].lower()):
                s += 8.0
            row.append(s)
        scores.append(row)

    # Sort words by their best score (descending) and margin over 2nd best
    word_order = []
    for wi in range(len(items)):
        sorted_s = sorted(scores[wi], reverse=True)
        best = sorted_s[0]
        second = sorted_s[1] if len(sorted_s) > 1 else 0.0
        word_order.append((best, best - second, -wi, wi))
    word_order.sort(reverse=True)

    buckets = [[] for _ in range(len(chapter_defs))]
    unassigned = []

    for best, margin, _, wi in word_order:
        if best <= 0:
            unassigned.append(wi)
            continue
        # Pick highest-scoring chapter that still has capacity
        ranked_chaps = sorted(range(len(chapter_defs)), key=lambda ci: (scores[wi][ci], -len(buckets[ci])), reverse=True)
        placed = False
        for ci in ranked_chaps:
            if len(buckets[ci]) < capacity and scores[wi][ci] > 0:
                buckets[ci].append(items[wi])
                placed = True
                break
        if not placed:
            unassigned.append(wi)

    # Distribute remaining general words cleanly into chapters with remaining capacity
    # Prefer chapters in semantic order of least-filled first, keeping homographs clear
    for wi in unassigned:
        # Pick chapter with lowest current fill (and highest tie-break score)
        ci = min(range(len(chapter_defs)), key=lambda c: (len(buckets[c]) >= capacity, len(buckets[c]), -scores[wi][c]))
        buckets[ci].append(items[wi])

    # Sort words inside each chapter by official id for neatness
    for b in buckets:
        assert len(b) == capacity, f"Bucket size {len(b)} != {capacity}"
        b.sort(key=lambda x: x["id"])

    return buckets


def format_word_cell(w, homograph_set):
    hz = w["hanzi"]
    py = w["pinyin"]
    if hz in homograph_set:
        return f"**{hz}** (`{py}` · #{w['id']})"
    return f"{hz} (`{py}`)"


def build_markdown(hsk5_chapters_data, hsk6_chapters_data, hsk5_homographs, hsk6_homographs):
    lines = []
    lines.append("# HALOHANZI — MASTER BLUEPRINT KURIKULUM NEW HSK 5 & NEW HSK 6")
    lines.append("")
    lines.append("> **Status**: Dokumen Perencanaan & Proyeksi Resmi (Siap Tinjauan Produk & Perancangan Tema Pulau `designer`)")
    lines.append("> **Cakupan**: New HSK 5 (**Bab 106 – Bab 185**, 80 Bab, 1.600 kosakata) & New HSK 6 (**Bab 186 – Bab 275**, 90 Bab, 1.800 kosakata)")
    lines.append("> **Standar**: 20 kosakata/bab · 5 Stage/bab · 10 Part/bab · 100 soal interaktif/bab · 100% patuh `docs/EXERCISE_CONTRACT.md` (Rule 1–16)")
    lines.append("")
    lines.append("---")
    lines.append("")
    lines.append("## 1. Ringkasan Makro Proyeksi Kurikulum HaloHanzi (HSK 1 – HSK 6)")
    lines.append("")
    lines.append("| Tingkat | Rentang Bab | Unit ID | Jumlah Bab | Modul Makro | Kosakata Resmi | Target Soal Interaktif | Status |")
    lines.append("| :--- | :--- | :--- | :---: | :---: | :---: | :---: | :--- |")
    lines.append("| **New HSK 1** | Bab 1 – Bab 16 | `unit_1` – `unit_16` | 16 Bab | — | 300 kata | ~1.600 soal | Selesai (`main`) |")
    lines.append("| **New HSK 2** | Bab 17 – Bab 30 | `unit_17` – `unit_30` | 14 Bab | — | 200 kata | ~1.400 soal | Selesai (`main`) |")
    lines.append("| **New HSK 3** | Bab 31 – Bab 55 | `unit_31` – `unit_55` | 25 Bab | 5 Modul | 500 kata | 2.500 soal | Selesai (`main`) |")
    lines.append("| **New HSK 4** | Bab 56 – Bab 105 | `unit_56` – `unit_105` | 50 Bab | 10 Modul | 1.000 kata | 5.000 soal | Tahap Finalisasi |")
    lines.append("| **New HSK 5** | **Bab 106 – Bab 185** | `unit_106` – `unit_185` | **80 Bab** | **8 Modul** | **1.600 kata** | **8.000 soal** | **Blueprint Siap** |")
    lines.append("| **New HSK 6** | **Bab 186 – Bab 275** | `unit_186` – `unit_275` | **90 Bab** | **9 Modul** | **1.800 kata** | **9.000 soal** | **Blueprint Siap** |")
    lines.append("| **TOTAL HSK 1–6** | **Bab 1 – Bab 275** | `unit_1` – `unit_275` | **275 Bab** | **32+ Modul** | **5.400 kata** | **27.500+ soal** | **Peta Jalan Lengkap** |")
    lines.append("")
    lines.append("### Catatan Penanganan Homograf & Normalisasi Kamus Resmi")
    lines.append("- **New HSK 5** (`app/src/main/assets/hsk/new_hsk_5.json`, 1.600 entri, 1.597 hanzi unik) memiliki **3 pasangan homograf resmi** yang dibedakan secara eksplisit menggunakan `(id, hanzi, pinyin)`:")
    lines.append("  1. `处`: `#179 chǔ` (*menangani/mengelola*) vs `#182 chù` (*tempat/lokasi*)")
    lines.append("  2. `调`: `#284 diào` (*memindahkan/nada*) vs `#1130 tiáo` (*menyesuaikan/menyetel*)")
    lines.append("  3. `系`: `#539 jì` (*mengikat/mengencangkan*) vs `#1226 xì` (*departemen/sistem*)")
    lines.append("- **New HSK 6** (`app/src/main/assets/hsk/new_hsk_6.json`, 1.800 entri, 1.797 hanzi unik) memiliki **3 pasangan homograf resmi** yang dibedakan secara eksplisit menggunakan `(id, hanzi, pinyin)`:")
    lines.append("  1. `卷`: `#753 juǎn` (*menggulung/gulungan*) vs `#754 juàn` (*volume/jilid buku*)")
    lines.append("  2. `散`: `#1126 sǎn` (*tersebar/lepas*) vs `#1128 sàn` (*membubarkan/menyebarkan*)")
    lines.append("  3. `吐`: `#1333 tǔ` (*meludah/mengucapkan*) vs `#1335 tù` (*muntah*)")
    lines.append("- Selain itu, **11 entri HSK 5** dan **22 entri HSK 6** yang pada JSON sumber belum memiliki pinyin bertanda nada atau terjemahan Indonesia telah dinormalisasi sepenuhnya (termasuk idiom empat karakter seperti `丰富多彩`, `各行各业`, `人工智能`, `一帆风顺`, `众所周知`, dll.).")
    lines.append("")
    lines.append("---")
    lines.append("")

    # Section 2: HSK 5
    lines.append("## 2. Peta Modul Makro & Daftar 80 Bab New HSK 5 (Bab 106 – Bab 185)")
    lines.append("")
    lines.append("### Ikhtisar 8 Modul Makro New HSK 5 (1.600 Kosakata · 8.000 Soal)")
    lines.append("")
    lines.append("| Modul Makro | Rentang Bab | Judul Modul (Indonesia) | Judul Modul (Hanzi) | Total Kata |")
    lines.append("| :--- | :--- | :--- | :--- | :---: |")
    for mi, (mcode, mid, mzh) in enumerate(HSK5_MACROS):
        start_b = 106 + mi * 10
        end_b = start_b + 9
        lines.append(f"| **{mcode}** | Bab {start_b} – Bab {end_b} | {mid} | {mzh} | 200 kata |")
    lines.append("")

    for mi, (mcode, mid, mzh) in enumerate(HSK5_MACROS):
        start_b = 106 + mi * 10
        end_b = start_b + 9
        lines.append(f"### HSK 5 — {mcode}: {mid} (`{mzh}`) — Bab {start_b}–{end_b}")
        lines.append("")
        lines.append("| Bab / Unit ID | Judul Bahasa Indonesia | Judul Hanzi | Tema & Subtopik Pulau | 20 Kosakata Resmi |")
        lines.append("| :--- | :--- | :--- | :--- | :--- |")
        for ch in hsk5_chapters_data:
            if ch["macro_index"] != mi:
                continue
            w_str = ", ".join(format_word_cell(w, hsk5_homographs) for w in ch["words"])
            lines.append(
                f"| **Bab {ch['num']}** (`unit_{ch['num']}`) | {ch['title_id']} | {ch['title_zh']} | {ch['theme']} | {w_str} |"
            )
        lines.append("")

    lines.append("---")
    lines.append("")

    # Section 3: HSK 6
    lines.append("## 3. Peta Modul Makro & Daftar 90 Bab New HSK 6 (Bab 186 – Bab 275)")
    lines.append("")
    lines.append("### Ikhtisar 9 Modul Makro New HSK 6 (1.800 Kosakata · 9.000 Soal)")
    lines.append("")
    lines.append("| Modul Makro | Rentang Bab | Judul Modul (Indonesia) | Judul Modul (Hanzi) | Total Kata |")
    lines.append("| :--- | :--- | :--- | :--- | :---: |")
    for mi, (mcode, mid, mzh) in enumerate(HSK6_MACROS):
        start_b = 186 + mi * 10
        end_b = start_b + 9
        lines.append(f"| **{mcode}** | Bab {start_b} – Bab {end_b} | {mid} | {mzh} | 200 kata |")
    lines.append("")

    for mi, (mcode, mid, mzh) in enumerate(HSK6_MACROS):
        start_b = 186 + mi * 10
        end_b = start_b + 9
        lines.append(f"### HSK 6 — {mcode}: {mid} (`{mzh}`) — Bab {start_b}–{end_b}")
        lines.append("")
        lines.append("| Bab / Unit ID | Judul Bahasa Indonesia | Judul Hanzi | Tema & Subtopik Pulau | 20 Kosakata Resmi |")
        lines.append("| :--- | :--- | :--- | :--- | :--- |")
        for ch in hsk6_chapters_data:
            if ch["macro_index"] != mi:
                continue
            w_str = ", ".join(format_word_cell(w, hsk6_homographs) for w in ch["words"])
            lines.append(
                f"| **Bab {ch['num']}** (`unit_{ch['num']}`) | {ch['title_id']} | {ch['title_zh']} | {ch['theme']} | {w_str} |"
            )
        lines.append("")

    lines.append("---")
    lines.append("")
    lines.append("## 4. Panduan Tindak Lanjut")
    lines.append("- **Validasi Otomatis**: Jalankan `python3 tools/check_hsk5_hsk6_words.py` untuk memastikan cakupan 100% (1.600/1.600 entri HSK 5 & 1.800/1.800 entri HSK 6), 0 duplikat tak disengaja, 0 kata terlewat, dan kepatuhan penuh Rule 15.")
    lines.append("- **Estafet Desain Pulau (`designer`)**: Setiap baris bab (`unit_106` s/d `unit_275`) telah dilengkapi **Judul Indonesia**, **Judul Hanzi**, serta **Tema & Subtopik Pulau** yang unik sebagai fondasi langsung untuk merancang identitas visual pulau dari HSK 1 hingga HSK 6.")
    lines.append("- **Implementasi Tahap Berikutnya**: Data terstruktur juga tersimpan pada `tools/hsk5_hsk6_blueprint_data.json` agar kelak siap dipakai untuk pembangkitan file `Bab*Stage*Data.kt` secara konsisten begitu fase produksi HSK 5 & HSK 6 disetujui.")
    lines.append("")
    return "\n".join(lines)


def main():
    hsk5_items = load_and_normalize(HSK5_JSON, HSK5_OVERRIDES)
    hsk6_items = load_and_normalize(HSK6_JSON, HSK6_OVERRIDES)

    hsk5_homographs = {"处", "调", "系"}
    hsk6_homographs = {"卷", "散", "吐"}

    hsk5_buckets = assign_words_to_chapters(hsk5_items, HSK5_CHAPTERS, capacity=20)
    hsk6_buckets = assign_words_to_chapters(hsk6_items, HSK6_CHAPTERS, capacity=20)

    hsk5_data = []
    for ch, bucket in zip(HSK5_CHAPTERS, hsk5_buckets):
        num, mi, tid, tzh, theme, _, _ = ch
        mcode, mid, mzh = HSK5_MACROS[mi]
        hsk5_data.append({
            "hsk_level": 5,
            "num": num,
            "unit_id": f"unit_{num}",
            "macro_index": mi,
            "macro_code": mcode,
            "macro_title_id": mid,
            "macro_title_zh": mzh,
            "title_id": tid,
            "title_zh": tzh,
            "theme": theme,
            "words": bucket,
        })

    hsk6_data = []
    for ch, bucket in zip(HSK6_CHAPTERS, hsk6_buckets):
        num, mi, tid, tzh, theme, _, _ = ch
        mcode, mid, mzh = HSK6_MACROS[mi]
        hsk6_data.append({
            "hsk_level": 6,
            "num": num,
            "unit_id": f"unit_{num}",
            "macro_index": mi,
            "macro_code": mcode,
            "macro_title_id": mid,
            "macro_title_zh": mzh,
            "title_id": tid,
            "title_zh": tzh,
            "theme": theme,
            "words": bucket,
        })

    payload = {
        "hsk5_macros": [
            {"index": i, "code": c, "title_id": tid, "title_zh": tzh}
            for i, (c, tid, tzh) in enumerate(HSK5_MACROS)
        ],
        "hsk6_macros": [
            {"index": i, "code": c, "title_id": tid, "title_zh": tzh}
            for i, (c, tid, tzh) in enumerate(HSK6_MACROS)
        ],
        "hsk5_chapters": hsk5_data,
        "hsk6_chapters": hsk6_data,
    }

    with open(OUT_JSON, "w", encoding="utf-8") as f:
        json.dump(payload, f, ensure_ascii=False, indent=2)

    md_text = build_markdown(hsk5_data, hsk6_data, hsk5_homographs, hsk6_homographs)
    with open(OUT_MD, "w", encoding="utf-8") as f:
        f.write(md_text)

    print(f"[+] Wrote {OUT_JSON}")
    print(f"[+] Wrote {OUT_MD} ({len(md_text):,} chars, {md_text.count(chr(10))+1} lines)")
    print(f"[+] HSK 5: {len(hsk5_data)} chapters, {sum(len(c['words']) for c in hsk5_data)} words")
    print(f"[+] HSK 6: {len(hsk6_data)} chapters, {sum(len(c['words']) for c in hsk6_data)} words")


if __name__ == "__main__":
    main()
