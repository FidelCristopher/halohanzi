#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
HSK 3 Curriculum Data: Chapters 36 - 40
"""

chapters_36_40 = [
    {
        "num": 36,
        "title_id": "Gedung, Lingkungan Perumahan & Fasilitas Publik",
        "title_zh": "楼宇社区、建筑格局与安全门禁",
        "theme": "Mendeskripsikan kompleks hunian modern, struktur gedung bertingkat, tangga dan lift, ruang hijau taman, serta keamanan lingkungan hidup.",
        "grammar_points": [
            "Penunjuk lokasi bertingkat: Angka + 层 (céng - tingkat/lantai: 住在五层) dan fasilitas gedung 楼梯 (lóutī), 电梯 (diàntī).",
            "Menjelaskan suasana lingkungan pemukiman: Lingkungan sekitar + 很 + 安全 (ānquán) / 安静 (ānjìng).",
            "Frasa jarak dan lingkungan dekat: Tempat + 附近 (fùjìn - di sekitar/dekat: 学校附近有一个公园).",
            "Peringatan keselamatan dan kehati-hatian: 小心 (xiǎoxīn - berhati-hati: 小心地滑, 走路要小心)."
        ],
        "stages": [
            {"stage": 1, "name": "Kompleks Hunian & Fasilitas Vertikal", "desc": "Mengenal 附近, 小区, 楼梯, 电梯"},
            {"stage": 2, "name": "Tingkat Lantai & Suasana Hunian", "desc": "Mengenal 层, 安全, 安静, 环境"},
            {"stage": 3, "name": "Penunjuk Lokasi & Ruang Terbuka Hijau", "desc": "Mengenal 地方, 地点, 园, 花园"},
            {"stage": 4, "name": "Taman Kota & Lanskap Pepohonan", "desc": "Mengenal 公园, 草, 草地, 树"},
            {"stage": 5, "name": "Urusan Administrasi, Kehati-hatian & Evaluasi Bab 36", "desc": "Mengenal 办, 办法, 丢, 小心 serta percakapan lingkungan tempat tinggal"}
        ],
        "words": [
            ("附近", "fùjìn", "Kata Benda", "sekitar / dekat", "我家附近有一家大型超市和药店。"),
            ("小区", "xiǎoqū", "Kata Benda", "kompleks perumahan / residensial", "这个小区的绿化和治安都非常好。"),
            ("楼梯", "lóutī", "Kata Benda", "tangga", "为了锻炼身体，他每天选择爬楼梯上楼。"),
            ("电梯", "diàntī", "Kata Benda", "lift / elevator", "请大家站在电梯门旁边耐心等候。"),
            ("层", "céng", "Kata Penggolong", "lantai / tingkat", "我们的办公室位于这座大楼的第八层。"),
            ("安全", "ānquán", "Kata Sifat / Benda", "aman / keselamatan", "过马路的时候一定要注意交通安全。"),
            ("安静", "ānjìng", "Kata Sifat", "tenang / sunyi", "图书馆里非常安静，适合专心看书。"),
            ("环境", "huánjìng", "Kata Benda", "lingkungan", "这里的自然生活环境非常优美宜人。"),
            ("地方", "dìfang", "Kata Benda", "tempat / lokasi", "中国是一个历史悠久又美丽的地方。"),
            ("地点", "dìdiǎn", "Kata Benda", "titik lokasi / tempat pertemuan", "明天上午开会的地点设在三楼会议室。"),
            ("园", "yuán", "Kata Benda / Akhiran", "taman / kebun", "春天来了，果园里的果树都开花了。"),
            ("花园", "huāyuán", "Kata Benda", "taman bunga", "爷爷在楼下的花园里种了许多玫瑰花。"),
            ("公园", "gōngyuán", "Kata Benda", "taman umum / taman kota", "周末有很多父母带着孩子在公园里玩耍。"),
            ("草", "cǎo", "Kata Benda", "rumput", "春天刚刚到来，嫩绿的细草钻出了地面。"),
            ("草地", "cǎodì", "Kata Benda", "padang rumput / halaman berumput", "孩子们在开阔平坦的草地上欢快地奔跑。"),
            ("树", "shù", "Kata Benda", "pohon", "马路两旁种满了高大葱绿的树木。"),
            ("办", "bàn", "Kata Kerja", "mengurus / menangani urusan", "今天下午我得去银行办一张新的银行卡。"),
            ("办法", "bànfǎ", "Kata Benda", "cara / solusi / jalan keluar", "大家坐在一起商量解决难题的好办法。"),
            ("丢", "diū", "Kata Kerja", "kehilangan / hilang / membuang", "他不小心在公交车上把自己的钱包弄丢了。"),
            ("小心", "xiǎoxīn", "Kata Sifat / Kerja", "hati-hati / cermat", "下雨天地板很湿滑，走路一定要多加小心。")
        ]
    },
    {
        "num": 37,
        "title_id": "Arah Mata Angin, Tata Ruang & Geografi Wilayah",
        "title_zh": "四方八位、地理空间与城市脉络",
        "theme": "Menguasai orientasi kompas empat mata angin utama, delapan penjuru geografis, struktur kota metropolitan, tata ruang jalan raya, dan persimpangan.",
        "grammar_points": [
            "Empat mata angin utama dan wilayah regional: 东 (dōng - timur), 南 (nán - selatan), 西 (xī - barat), 北 (běi - utara) (东方, 西方, 南方, 北方).",
            "Mata angin perantara: 东北 (dōngběi - timur laut), 东南 (dōngnán - tenggara), 西北 (xīběi - barat laut), 西南 (xīnán - barat daya).",
            "Pusat dan titik tengah: 中 (zhōng - tengah) dan 中间 (zhōngjiān - di antara/tengah: 站在中间).",
            "Tata ruang jalan dan navigasi kota: 马路 (mǎlù), 路口 (lùkǒu - persimpangan jalan), 路边 (lùbiān - pinggir jalan)."
        ],
        "stages": [
            {"stage": 1, "name": "Empat Penjuru Utama Timur & Barat", "desc": "Mengenal 东, 东方, 西, 西方"},
            {"stage": 2, "name": "Mata Angin Utara, Selatan & Kawasan Regional", "desc": "Mengenal 南, 南方, 北, 北方"},
            {"stage": 3, "name": "Arah Penjuru Diagonal Intermediat", "desc": "Mengenal 东北, 东南, 西北, 西南"},
            {"stage": 4, "name": "Titik Tengah & Lanskap Metropolitan", "desc": "Mengenal 中, 中间, 城市, 市"},
            {"stage": 5, "name": "Sistem Jalan Raya, Simpang Navigasi & Evaluasi Bab 37", "desc": "Mengenal 街, 马路, 路边, 路口 serta orientasi geografis komprehensif"}
        ],
        "words": [
            ("东", "dōng", "Kata Benda", "timur", "太阳每天早晨准时从东方升起。"),
            ("东方", "dōngfāng", "Kata Benda", "arah timur / bagian timur", "中国位于亚洲的东方。"),
            ("西", "xī", "Kata Benda", "barat", "太阳到了傍晚从西方缓缓落下。"),
            ("西方", "xīfāng", "Kata Benda", "arah barat / negara barat", "很多中国学生对西方艺术文化很感兴趣。"),
            ("南", "nán", "Kata Benda", "selatan", "冬天的时候很多候鸟会飞向南方过冬。"),
            ("南方", "nánfāng", "Kata Benda", "daerah selatan / bagian selatan", "中国南方的气候通常比北方温暖湿润。"),
            ("北", "běi", "Kata Benda", "utara", "北京位于华北平原的北部。"),
            ("北方", "běifāng", "Kata Benda", "daerah utara / bagian utara", "北方冬天的气温常常会降到零度以下。"),
            ("东北", "dōngběi", "Kata Benda", "timur laut / daerah timur laut", "中国的东北冬天雪景特别壮观美丽。"),
            ("东南", "dōngnán", "Kata Benda", "tenggara / arah tenggara", "上海位于中国大陆海岸线的东南部。"),
            ("西北", "xīběi", "Kata Benda", "barat laut / arah barat laut", "中国西北地区有着广阔辽远的丝绸之路。"),
            ("西南", "xīnán", "Kata Benda", "barat daya / arah barat daya", "四川和云南省位于中国的西南地区。"),
            ("中", "zhōng", "Kata Benda", "tengah / dalam", "这件事情已经在大家心目中有了答案。"),
            ("中间", "zhōngjiān", "Kata Benda", "di tengah / di antara", "小明坐在第一排最中间的位置上。"),
            ("城市", "chéngshì", "Kata Benda", "kota", "近年来这座现代化的城市发展十分迅速。"),
            ("市", "shì", "Kata Benda", "kota (wilayah administratif)", "他是北京市本地人，对胡同非常熟悉。"),
            ("街", "jiē", "Kata Benda", "jalan / jalan raya kota", "这条古老的商业街上开满了特色传统小吃店。"),
            ("马路", "mǎlù", "Kata Benda", "jalan raya / jalan besar", "小学生过马路时一定要走人行横道线。"),
            ("路边", "lùbiān", "Kata Benda", "pinggir jalan / tepi jalan", "车坏了，司机先把汽车平稳停在路边。"),
            ("路口", "lùkǒu", "Kata Benda", "persimpangan jalan", "在前面的十字路口向右转就能看到医院。")
        ]
    },
    {
        "num": 38,
        "title_id": "Transportasi Publik, Kereta Cepat, Stasiun & Mobilitas Kota",
        "title_zh": "交通枢纽、车船出行与换乘路况",
        "theme": "Memanfaatkan beragam moda angkutan darat dan air, memesan tiket, memperhatikan sinyal lampu lalu lintas, jadwal keberangkatan kereta, serta mengemudi.",
        "grammar_points": [
            "Kata penggolong kendaraan darat: 辆 (liàng - untuk mobil/sepeda/bus: 一辆汽车, 两辆自行车).",
            "Kata kerja aksi mobilitas: 骑 (qí - mengendarai sepeda/motor), 接 (jiē - menjemput orang), 离开 (líkāi - meninggalkan/berangkat).",
            "Penunjuk arah tujuan: 向 (xiàng - menuju/ke arah) + Arah + Kata Kerja (向右转, 向上走).",
            "Kondisi perjalanan dan jadwal ketepatan: 迟到 (chídào - terlambat) vs 晚点 (wǎndiǎn - delay/terlambat jadwal kereta/pesawat)."
        ],
        "stages": [
            {"stage": 1, "name": "Ragam Moda Transportasi Darat & Air", "desc": "Mengenal 汽车, 自行车, 高铁, 船"},
            {"stage": 2, "name": "Stasiun Transit, Mengendarai & Menjemput", "desc": "Mengenal 站, 经过, 骑, 接"},
            {"stage": 3, "name": "Keberangkatan, Meninggalkan & Keterlambatan", "desc": "Mengenal 起飞, 离开, 出发, 迟到"},
            {"stage": 4, "name": "Kemudahan Akses, Pengemudi & Sinyal Jalan", "desc": "Mengenal 方便, 辆, 司机, 红绿灯"},
            {"stage": 5, "name": "Pemeriksaan Tiket, Jadwal Kereta & Evaluasi Bab 38", "desc": "Mengenal 检票, 晚点, 方向, 向 serta percakapan mobilitas transportasi"}
        ],
        "words": [
            ("汽车", "qìchē", "Kata Benda", "mobil / mobil bermotor", "叔叔最近刚买了一辆崭新的白色汽车。"),
            ("自行车", "zìxíngchē", "Kata Benda", "sepeda", "共享单车让人们在城市里骑自行车很方便。"),
            ("高铁", "gāotiě", "Kata Benda", "kereta cepat / bullet train", "乘坐高铁从北京到上海只需要四个多小时。"),
            ("船", "chuán", "Kata Benda", "kapal / perahu", "我们坐上一艘轮船在江面上观赏夜景。"),
            ("站", "zhàn", "Kata Benda / Kerja", "stasiun / halte / berdiri", "下一站就是市中心最大的换乘地铁站。"),
            ("经过", "jīngguò", "Kata Kerja / Depan", "melewati / melalui / proses", "这趟高铁中途会经过南京和无锡两座城市。"),
            ("骑", "qí", "Kata Kerja", "mengendarai (sepeda / kuda / motor)", "他每天骑自行车去公司上班，既环保又健康。"),
            ("接", "jiē", "Kata Kerja", "menjemput / menerima telepon", "爸爸开车去首都机场接从国外回来的姑姑。"),
            ("起飞", "qǐfēi", "Kata Kerja", "lepas landas / terbang naik", "飞机将在二十分钟后准时在跑道起飞。"),
            ("离开", "líkāi", "Kata Kerja", "meninggalkan / pergi berpisah", "大学毕业后，他依依不舍地离开了母校。"),
            ("出发", "chūfā", "Kata Kerja", "berangkat / memulai perjalanan", "登山队员们清晨六点准时在山脚集合出发。"),
            ("迟到", "chídào", "Kata Kerja", "terlambat / datang telat", "今天早晨马路上严重堵车，导致他上班迟到了。"),
            ("方便", "fāngbiàn", "Kata Sifat", "praktis / nyaman / mudah diakses", "住在地铁站旁边出门买东西非常方便。"),
            ("辆", "liàng", "Kata Penggolong", "buah / unit (kendaraan beroda)", "马路边停放着一辆黑色的家用小汽车。"),
            ("司机", "sījī", "Kata Benda", "pengemudi / supir", "出租车司机师傅对这片城区的每条小巷都很熟。"),
            ("红绿灯", "hóng-lǜdēng", "Kata Benda", "lampu lalu lintas", "开车经过路口必须严格看清红绿灯指示。"),
            ("检票", "jiǎnpiào", "Kata Kerja", "memeriksa tiket masuk / tapping", "请前往一号检票口排队刷身份证检票进站。"),
            ("晚点", "wǎndiǎn", "Kata Kerja / Benda", "terlambat jadwal / delay", "因为暴雪天气，飞往北方的航班晚点了两个小时。"),
            ("方向", "fāngxiàng", "Kata Benda", "arah / haluan perjalanan", "我们在森林里失去了指南针，迷失了前进的方向。"),
            ("向", "xiàng", "Kata Depan", "ke arah / menghadap", "出了地铁出口一直向前走两百米就是图书馆。")
        ]
    },
    {
        "num": 39,
        "title_id": "Pariwisata, Penginapan, Tamu & Dokumentasi Liburan",
        "title_zh": "假日文旅、宾馆下榻与光影纪实",
        "theme": "Merencanakan liburan, menginap di hotel/losmen, menyambut kedatangan tamu, mendokumentasikan pemandangan indah dengan fotografi, serta merayakan festival.",
        "grammar_points": [
            "Aktivitas fotografi dan dokumentasi: 照 (zhào - memotret), 拍照 (pāizhào - mengambil foto), 照片 (zhàopiàn - foto cetak/digital), 相机 (xiàngjī - kamera).",
            "Etiket bertamu dan menjamu: 请客 (qǐngkè - mentraktir/menjamu), 做客 (zuòkè - bertamu), 客人 (kèrén - tamu/pengunjung).",
            "Masa liburan dan festival tradisi: 假期 (jiàqī - masa liburan), 放假 (fàngjià - libur/cuti), 过节 (guòjié - merayakan hari raya).",
            "Frasa sambutan dan keramahtamahan: 欢迎 (huānyíng - selamat datang/menyambut: 欢迎来我家做客)."
        ],
        "stages": [
            {"stage": 1, "name": "Akomodasi Hotel & Identitas Perjalanan", "desc": "Mengenal 宾馆, 护照, 游客, 客人"},
            {"stage": 2, "name": "Etiket Bertamu, Menjamu & Keramahan", "desc": "Mengenal 做客, 请客, 欢迎, 礼物"},
            {"stage": 3, "name": "Seni Fotografi & Dokumentasi Visual", "desc": "Mengenal 照, 照相, 照片, 相机"},
            {"stage": 4, "name": "Mengambil Gambar, Negara & Destinasi Global", "desc": "Mengenal 拍照, 国家, 世界, 外地"},
            {"stage": 5, "name": "Masa Liburan, Perayaan Tradisi & Evaluasi Bab 39", "desc": "Mengenal 假期, 放假, 过节, 节日 serta dialog komprehensif pariwisata"}
        ],
        "words": [
            ("宾馆", "bīnguǎn", "Kata Benda", "hotel / wisma penginapan", "这家四星级宾馆的服务质量让客人很满意。"),
            ("护照", "hùzhào", "Kata Benda", "paspor", "出国旅游在海关出入境时必须出示有效护照。"),
            ("游客", "yóukè", "Kata Benda", "wisatawan / turis", "每年有成千上万的外国游客来到故宫参观。"),
            ("客人", "kèrén", "Kata Benda", "tamu / pengunjung", "家里来了一位远道而来的珍贵客人。"),
            ("做客", "zuòkè", "Kata Kerja", "bertamu / berkunjung ke rumah orang", "这个星期六晚上我打算去朋友家做客。"),
            ("请客", "qǐngkè", "Kata Kerja", "mentraktir / menjamu jamuan makan", "今天我顺利通过了考试，由我来请客吃饭！"),
            ("欢迎", "huānyíng", "Kata Kerja", "menyambut / selamat datang", "热烈欢迎新同学们加入我们这个优秀的班集体。"),
            ("礼物", "lǐwù", "Kata Benda", "kado / hadiah bingkisan", "这是我专门从云南带回来的特色伴手礼礼物。"),
            ("照", "zhào", "Kata Kerja", "memotret / menyinari", "来，大家靠近一点儿，我给你们照一张合影。"),
            ("照相", "zhàoxiàng", "Kata Kerja", "berfoto / berfoto ria", "站在长城上大家都忍不住停下来拍照照相。"),
            ("照片", "zhàopiàn", "Kata Benda", "foto / potret gambar", "这本相册里保存着许多童年时代的珍贵照片。"),
            ("相机", "xiàngjī", "Kata Benda", "kamera (fotografi)", "他用专业数码相机记录下了旅途中的美丽风景。"),
            ("拍照", "pāizhào", "Kata Kerja", "mengambil foto / memotret", "这里的樱花开得正盛，吸引了很多人驻足拍照。"),
            ("国家", "guójiā", "Kata Benda", "negara", "不同国家有着各自独具特色的传统文化与习俗。"),
            ("世界", "shìjiè", "Kata Benda", "dunia", "年轻人应该多出去走走，看看外面精彩的大千世界。"),
            ("外地", "wàidì", "Kata Benda", "luar kota / daerah lain", "他刚从外地出差回来，带了不少当地特产。"),
            ("假期", "jiàqī", "Kata Benda", "masa liburan / periode libur", "趁着难得的国庆节长假期，我们全家决定去自驾游。"),
            ("放假", "fàngjià", "Kata Kerja", "libur / memulai hari libur", "下个星期五学校开始正式放寒假。"),
            ("过节", "guòjié", "Kata Kerja", "merayakan hari raya / merayakan festival", "过节的时候一家人围坐在一起吃团圆饭是最幸福的。"),
            ("节日", "jiérì", "Kata Benda", "hari raya / festival perayaan", "中秋节是中国一个非常重要而温馨的传统节日。")
        ]
    },
    {
        "num": 40,
        "title_id": "Kehidupan Sekolah, Kelas & Perlengkapan Akademik",
        "title_zh": "菁菁校园、班级学业与文具课业",
        "theme": "Menjelani kegiatan belajar di sekolah menengah, mengenal jenjang kelas, perlengkapan tulis, pelajaran matematika, tugas PR, dan evaluasi hasil belajar.",
        "grammar_points": [
            "Penjenjangan kelas dan jenjang studi: Tahun/Tingkat + 年级 (niánjí - tingkat/kelas: 初中三年级) dan 班级 (bānjí - rombongan belajar).",
            "Perlengkapan belajar dan menulis: 课本 (kèběn - buku paket), 笔记本 (bǐjìběn - buku catatan), 铅笔 (qiānbǐ - pensil), 字典 (zìdiǎn - kamus).",
            "Mata pelajaran dan tantangan akademik: 数学 (shùxué - matematika) dan 难题 (nántí - soal sulit) (遇到难题要多思考).",
            "Evaluasi capaian belajar: 成绩 (chéngjì - nilai/prestasi akademik) dan 复习 (fùxí - mengulang materi pelajaran)."
        ],
        "stages": [
            {"stage": 1, "name": "Jenjang Kelas, Institusi Sekolah & Pimpinan", "desc": "Mengenal 班级, 年级, 初中, 校园, 校长"},
            {"stage": 2, "name": "Bahan Ajar & Periode Semester", "desc": "Mengenal 课本, 课文, 学期, 纸"},
            {"stage": 3, "name": "Alat Tulis, Catatan & Kamus Referensi", "desc": "Mengenal 笔记, 笔记本, 铅笔, 字典"},
            {"stage": 4, "name": "Papan Tulis, Tugas Rumah & Mengulang Materi", "desc": "Mengenal 黑板, 作业, 复习, 难题"},
            {"stage": 5, "name": "Matematika, Nilai Prestasi, Jam Pulang & Evaluasi Bab 40", "desc": "Mengenal 数学, 成绩, 放学 serta evaluasi komprehensif kehidupan akademik"}
        ],
        "words": [
            ("班级", "bānjí", "Kata Benda", "rombongan belajar / kelas", "我们班级一共有四十名积极向上的学生。"),
            ("年级", "niánjí", "Kata Benda", "tingkat kelas / jenjang tahun", "他现在正在读初中二年级。"),
            ("初中", "chūzhōng", "Kata Benda", "SMP (Sekolah Menengah Pertama)", "从初中开始，学习的科目比小学增多了不少。"),
            ("校园", "xiàoyuán", "Kata Benda", "kampus / lingkungan sekolah", "秋天的校园里到处都飘落着金黄色的银杏树叶。"),
            ("校长", "xiàozhǎng", "Kata Benda", "kepala sekolah / rektor", "开学典礼上校长发表了热情洋溢的讲话。"),
            ("课本", "kèběn", "Kata Benda", "buku pelajaran / buku paket", "请同学们打开语文课本翻到第二十八页。"),
            ("课文", "kèwén", "Kata Benda", "teks bacaan pelajaran", "这篇课文生动地讲述了一个关于友谊的故事。"),
            ("学期", "xuéqī", "Kata Benda", "semester / masa perkuliahan", "新学期伊始，大家都要制定清晰的学习计划。"),
            ("纸", "zhǐ", "Kata Benda", "kertas", "写完毛笔字后需要用专门的吸墨纸擦干净。"),
            ("笔记", "bǐjì", "Kata Benda", "catatan ringkas", "他在课堂上记下的笔记非常工整详尽。"),
            ("笔记本", "bǐjìběn", "Kata Benda", "buku catatan / laptop", "我习惯在随身带的笔记本上记录灵感。"),
            ("铅笔", "qiānbǐ", "Kata Benda", "pensil", "做选择题答题卡必须使用标准的2B铅笔填涂。"),
            ("字典", "zìdiǎn", "Kata Benda", "kamus karakter", "遇到不认识的生字时，最好的办法是查汉语字典。"),
            ("黑板", "hēibǎn", "Kata Benda", "papan tulis hitam", "老师在黑板上端正地写下了今天这节课的重点。"),
            ("作业", "zuòyè", "Kata Benda", "tugas pekerjaan rumah (PR)", "放学回到家后的第一件事就是认真完成当天的作业。"),
            ("复习", "fùxí", "Kata Kerja", "mengulang pelajaran / review", "考前认真复习旧知识能够帮助我们巩固记忆。"),
            ("难题", "nántí", "Kata Benda", "soal sulit / persoalan rumit", "经过大家热烈讨论，这道数学难题终于被攻克了。"),
            ("数学", "shùxué", "Kata Benda", "matematika", "他在数学考试中凭借严谨的逻辑拿到了满分。"),
            ("成绩", "chéngjì", "Kata Benda", "nilai hasil ujian / prestasi belajar", "只要平时肯努力付出，期末就一定能取得好成绩。"),
            ("放学", "fàngxué", "Kata Kerja", "selesai jam sekolah / pulang sekolah", "下午四点半放学后，校园广播响起了轻快的音乐。")
        ]
    }
]
