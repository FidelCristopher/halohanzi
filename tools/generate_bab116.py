#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 116 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 116: Arsitektur Rumah, Ruangan & Tata Interior (居住空间、格局与室内装潢)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-21).
"""

import os

EXTRA_DISTRACTORS = [
    "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m",
    "n", "q", "r", "s", "t", "w", "x", "y", "z", "c", "k", "p"
]


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in EXTRA_DISTRACTORS:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), (
        f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    )
    for tok in h_tokens:
        assert tok not in {"。", "，", "？", "！", ".", ",", "?", "!"}, (
            f"Rule 16 violation: standalone punctuation token '{tok}' in '{h}'"
        )


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 duplicate drawable in {ex_id}: {drawables}"
    for d in drawables:
        assert d.startswith("art_"), f"Rule 14 violation in {ex_id}: {d} must start with art_"
    opts_str = ",\n".join(
        f'            PictureOption("{opt_prefix}_{i+1}", "{label}", "", R.drawable.{drawable}, {"true" if is_corr else "false"})'
        for i, (label, drawable, is_corr) in enumerate(options)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{translation}",
        audioToSpeak = "{hanzi}",
        pictureOptions = listOf(
{opts_str}
        )
    )"""


def make_match_pairs(ex_id, pairs):
    items = ",\n".join(
        f'            MatchPairItem("{ex_id}_{i+1}", "{hz}", "{py}", "{tr}")'
        for i, (hz, py, tr) in enumerate(pairs)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
{items}
        )
    )"""


def make_pinyin_keyboard(ex_id, hanzi, pinyin, translation, plain_pinyin):
    keys_str = make_keys(plain_pinyin)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{hanzi} (________)",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        correctAnswer = "{plain_pinyin}",
        keyboardKeys = {keys_str},
        audioToSpeak = "{hanzi}"
    )"""


def make_sentence_choice(ex_id, hanzi, pinyin, correct_trans, options, audio):
    check_tokens(hanzi, pinyin)
    assert correct_trans in options, f"{ex_id}: correctAnswer not in options"
    opts_str = ",\n".join(f'            "{o}"' for o in options)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{correct_trans}",
        options = listOf(
{opts_str}
        ),
        correctAnswer = "{correct_trans}",
        audioToSpeak = "{audio}"
    )"""


def make_fill_blank(ex_id, hanzi, pinyin, translation, sentence_blank, options, correct_opt, audio):
    check_tokens(hanzi, pinyin)
    assert "________" in sentence_blank, f"{ex_id}: missing blank"
    assert correct_opt in options, f"{ex_id}: correctAnswer not in options"
    opts_str = ", ".join(f'"{o}"' for o in options)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{sentence_blank}",
        options = listOf({opts_str}),
        correctAnswer = "{correct_opt}",
        audioToSpeak = "{audio}"
    )"""


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin)
    h_tokens = [t for t in hanzi.split() if t.strip()]
    p_tokens = [t for t in pinyin.split() if t.strip()]
    chips = ", ".join(f'"{h}:{p}"' for h, p in zip(h_tokens, p_tokens))
    correct = ",".join(h_tokens)
    illus_line = "\n        illustrationRes = 0," if is_listening else ""
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "{title}",
        targetTranslation = "{translation}",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        wordChips = listOf({chips}),
        correctAnswer = "{correct}",{illus_line}
        audioToSpeak = "{audio}"
    )"""


def build_part(stage_num, part_num, data):
    prefix = f"u116_s{stage_num}_p{part_num}"
    exs = [
        make_picture_choice(f"{prefix}_q1", *data["pic1"], f"{prefix}_q1_o", data["pic1_opts"]),
        make_picture_choice(f"{prefix}_q2", *data["pic2"], f"{prefix}_q2_o", data["pic2_opts"]),
        make_match_pairs(f"{prefix}_q3", data["match"]),
        make_pinyin_keyboard(f"{prefix}_q4", *data["py1"]),
        make_pinyin_keyboard(f"{prefix}_q5", *data["py2"]),
        make_sentence_choice(f"{prefix}_q6", *data["sc1"]),
        make_sentence_choice(f"{prefix}_q7", *data["sc2"]),
        make_fill_blank(f"{prefix}_q8", *data["fb"]),
        make_sentence_builder(f"{prefix}_q9", "Apa yang Anda dengar?", *data["sb_listen"], is_listening=True),
        make_sentence_builder(f"{prefix}_q10", "Susun kalimat berikut", *data["sb_build"], is_listening=False),
    ]
    return ",\n\n".join(exs)


STAGES = {
    1: {
        "comment": "Stage 1: 病房, 窗台, 房屋, 居住",
        "part1": {
            "pic1": ("病房", "bìngfáng", "ruang rawat"),
            "pic1_opts": [
                ("ruang rawat", "art_med_bed_rest", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("restoran", "art_food_restaurant", False),
                ("stasiun kereta", "art_trans_train_station", False),
            ],
            "pic2": ("窗台", "chuāngtái", "ambang jendela"),
            "pic2_opts": [
                ("ambang jendela", "art_nature_flower", True),
                ("meja makan", "art_fam_table", False),
                ("kursi kayu", "art_fam_chair", False),
                ("payung", "art_cloth_umbrella", False),
            ],
            "match": [
                ("病房", "bìngfáng", "ruang rawat"),
                ("窗台", "chuāngtái", "ambang jendela"),
                ("安静", "ānjìng", "tenang"),
                ("鲜花", "xiānhuā", "bunga segar"),
            ],
            "py1": ("病房", "bìngfáng", "ruang rawat", "bingfang"),
            "py2": ("窗台", "chuāngtái", "ambang jendela", "chuangtai"),
            "sc1": (
                "医院 的 病房 里 非常 安静 整洁",
                "Yīyuàn de bìngfáng lǐ fēicháng ānjìng zhěngjié",
                "Di dalam ruang rawat rumah sakit sangat tenang dan rapi.",
                [
                    "Di dalam ruang rawat rumah sakit sangat tenang dan rapi.",
                    "Di dalam ruang tamu rumah nenek sangat hangat dan nyaman.",
                    "Di dalam ruang rapat perusahaan sedang berlangsung diskusi penting.",
                    "Di dalam ruang baca perpustakaan tersedia ratusan buku baru.",
                ],
                "医院的病房里非常安静整洁。",
            ),
            "sc2": (
                "妈妈 在 窗台 上 摆 了 几 盆 鲜花",
                "Māma zài chuāngtái shang bǎi le jǐ pén xiānhuā",
                "Ibu meletakkan beberapa pot bunga segar di atas ambang jendela.",
                [
                    "Ibu meletakkan beberapa pot bunga segar di atas ambang jendela.",
                    "Ayah menggantung dua lukisan pemandangan di dinding ruang tamu.",
                    "Kakak merapikan koleksi buku sejarah di rak kayu kamar tidur.",
                    "Adik menata mainan kecilnya di samping meja belajar baru.",
                ],
                "妈妈在窗台上摆了几盆鲜花。",
            ),
            "fb": (
                "探望 病人 时 病房 里 请 保持 安静",
                "Tànwàng bìngrén shí bìngfáng lǐ qǐng bǎochí ānjìng",
                "Saat menjenguk pasien, harap jaga ketenangan di ruang rawat.",
                "Saat menjenguk pasien, harap jaga ketenangan di ________.",
                ["ruang rawat", "ruang makan", "kantor pos", "taman kota"],
                "ruang rawat",
                "探望病人时病房里请保持安静。",
            ),
            "sb_listen": (
                "Sinar matahari pagi masuk menerangi ambang jendela kamar.",
                "阳光 照 在 明亮 的 窗台 上",
                "Yángguāng zhào zài míngliàng de chuāngtái shang",
                "阳光照在明亮的窗台上。",
            ),
            "sb_build": (
                "Dokter masuk ke ruang rawat untuk memeriksa kondisi pasien.",
                "医生 走进 病房 检查 病人",
                "Yīshēng zǒujìn bìngfáng jiǎnchá bìngrén",
                "医生走进病房检查病人。",
            ),
        },
        "part2": {
            "pic1": ("房屋", "fángwū", "rumah / bangunan"),
            "pic1_opts": [
                ("rumah / bangunan", "art_fam_home", True),
                ("kereta api", "art_trans_train", False),
                ("sepatu olahraga", "art_cloth_shoes", False),
                ("cangkir teh", "art_food_tea", False),
            ],
            "pic2": ("居住", "jūzhù", "tinggal / bermukim"),
            "pic2_opts": [
                ("tinggal / bermukim", "art_rel_neighbor", True),
                ("berenang", "art_sport_swim", False),
                ("berbelanja", "art_shop_mall", False),
                ("ujian sekolah", "art_edu_exam_test", False),
            ],
            "match": [
                ("房屋", "fángwū", "rumah / bangunan"),
                ("居住", "jūzhù", "tinggal / bermukim"),
                ("环境", "huánjìng", "lingkungan"),
                ("舒适", "shūshì", "nyaman"),
            ],
            "py1": ("房屋", "fángwū", "rumah / bangunan", "fangwu"),
            "py2": ("居住", "jūzhù", "tinggal / bermukim", "juzhu"),
            "sc1": (
                "这 片 社区 的 房屋 设计 既 实用 又 美观",
                "Zhè piàn shèqū de fángwū shèjì jì shíyòng yòu měiguān",
                "Desain bangunan rumah di kawasan ini fungsional sekaligus indah.",
                [
                    "Desain bangunan rumah di kawasan ini fungsional sekaligus indah.",
                    "Layanan transportasi di pusat kota ini cepat sekaligus murah.",
                    "Menu makanan di restoran baru ini lezat sekaligus sehat.",
                    "Fasilitas olahraga di kampus ini lengkap sekaligus modern.",
                ],
                "这片社区的房屋设计既实用又美观。",
            ),
            "sc2": (
                "他们 一家 在 这 座 海滨 城市 居住 了 十 年",
                "Tāmen yìjiā zài zhè zuò hǎibīn chéngshì jūzhù le shí nián",
                "Keluarga mereka telah bermukim di kota pesisir ini selama sepuluh tahun.",
                [
                    "Keluarga mereka telah bermukim di kota pesisir ini selama sepuluh tahun.",
                    "Tim peneliti itu telah bekerja di laboratorium ini selama lima bulan.",
                    "Para mahasiswa itu telah belajar di universitas ini sejak tahun lalu.",
                    "Rombongan wisata itu telah berkeliling pulau selama satu pekan.",
                ],
                "他们一家在这座海滨城市居住了十年。",
            ),
            "fb": (
                "这里 空气 清新 非常 适合 长期 居住",
                "Zhèlǐ kōngqì qīngxīn fēicháng shìhé chángqī jūzhù",
                "Udara di sini segar, sangat cocok untuk bermukim jangka panjang.",
                "Udara di sini segar, sangat cocok untuk ________ jangka panjang.",
                ["bermukim", "berlari", "menyetir", "menjual"],
                "bermukim",
                "这里空气清新非常适合长期居住。",
            ),
            "sb_listen": (
                "Bangunan tua ini telah direnovasi menjadi museum budaya.",
                "这座 老 房屋 改成 了 博物馆",
                "Zhèzuò lǎo fángwū gǎichéng le bówùguǎn",
                "这座老房屋改成了博物馆。",
            ),
            "sb_build": (
                "Lingkungan hunian di dekat taman kota sangat tenang dan nyaman.",
                "公园 附近 的 居住 环境 很 舒适",
                "Gōngyuán fùjìn de jūzhù huánjìng hěn shūshì",
                "公园附近的居住环境很舒适。",
            ),
        },
    },
    2: {
        "comment": "Stage 2: 库, 内部, 墙, 书房",
        "part1": {
            "pic1": ("库", "kù", "gudang / penyimpanan"),
            "pic1_opts": [
                ("gudang / penyimpanan", "art_work_office", True),
                ("hotel", "art_tour_hotel", False),
                ("apotek", "art_med_pharmacy", False),
                ("bandara", "art_tour_airport", False),
            ],
            "pic2": ("内部", "nèibù", "bagian dalam"),
            "pic2_opts": [
                ("bagian dalam", "art_pos_in", True),
                ("bagian luar", "art_pos_out", False),
                ("sebelah kiri", "art_pos_left", False),
                ("sebelah kanan", "art_pos_right", False),
            ],
            "match": [
                ("库", "kù", "gudang / penyimpanan"),
                ("内部", "nèibù", "bagian dalam"),
                ("数据", "shùjù", "data"),
                ("结构", "jiégòu", "struktur"),
            ],
            "py1": ("库", "kù", "gudang / penyimpanan", "ku"),
            "py2": ("内部", "nèibù", "bagian dalam", "neibu"),
            "sc1": (
                "这 批 新 货物 已经 整齐 存入 仓库 库房",
                "Zhè pī xīn huòwù yǐjīng zhěngqí cúnrù cāngkù kùfáng",
                "Kiriman barang baru ini sudah disimpan rapi ke dalam gudang.",
                [
                    "Kiriman barang baru ini sudah disimpan rapi ke dalam gudang.",
                    "Seluruh dokumen rapat pagi ini sudah dikirim lewat surat elektronik.",
                    "Pesanan makanan pelanggan sudah diantar menuju lantai tiga.",
                    "Buku pelajaran semester baru sudah dibagikan kepada para siswa.",
                ],
                "这批新货物已经整齐存入仓库库房。",
            ),
            "sc2": (
                "这 座 建筑 的 内部 结构 非常 宽敞 明亮",
                "Zhè zuò jiànzhù de nèibù jiégòu fēicháng kuānchǎng míngliàng",
                "Struktur bagian dalam bangunan ini sangat luas dan terang.",
                [
                    "Struktur bagian dalam bangunan ini sangat luas dan terang.",
                    "Halaman depan gedung ini dipenuhi pepohonan hijau rindang.",
                    "Jalan akses menuju gedung ini baru saja diaspal ulang.",
                    "Papan nama di atas gerbang utama terlihat jelas dari kejauhan.",
                ],
                "这座建筑的内部结构非常宽敞明亮。",
            ),
            "fb": (
                "系统 已经 自动 更新 了 内部 资料 库",
                "Xìtǒng yǐjīng zìdòng gēngxīn le nèibù zīliào kù",
                "Sistem sudah memperbarui basis data internal secara otomatis.",
                "Sistem sudah memperbarui basis data ________ secara otomatis.",
                ["internal", "harian", "cuaca", "musik"],
                "internal",
                "系统已经自动更新了内部资料库。",
            ),
            "sb_listen": (
                "Bagian dalam rumah ini tertata sangat rapi dan bersih.",
                "房子 的 内部 布置 很 整洁",
                "Fángzi de nèibù bùzhì hěn zhěngjié",
                "房子的内部布置很整洁。",
            ),
            "sb_build": (
                "Mobil diparkir dengan aman di garasi bawah tanah gedung.",
                "汽车 停 在 地下 车 库 里",
                "Qìchē tíng zài dìxià chē kù lǐ",
                "汽车停在地下车库里。",
            ),
        },
        "part2": {
            "pic1": ("墙", "qiáng", "dinding / tembok"),
            "pic1_opts": [
                ("dinding / tembok", "art_hobby_painting", True),
                ("jam dinding", "art_time_clock", False),
                ("tas punggung", "art_cloth_bag", False),
                ("koper wisata", "art_tour_travel", False),
            ],
            "pic2": ("书房", "shūfáng", "ruang baca / kerja"),
            "pic2_opts": [
                ("ruang baca / kerja", "art_edu_book_chinese", True),
                ("kamar mandi", "art_clean_bath", False),
                ("lapangan bola", "art_sport_soccer", False),
                ("mobil taksi", "art_trans_taxi", False),
            ],
            "match": [
                ("墙", "qiáng", "dinding / tembok"),
                ("书房", "shūfáng", "ruang baca / kerja"),
                ("书架", "shūjià", "rak buku"),
                ("挂画", "guàhuà", "menggantung lukisan"),
            ],
            "py1": ("墙", "qiáng", "dinding / tembok", "qiang"),
            "py2": ("书房", "shūfáng", "ruang baca / kerja", "shufang"),
            "sc1": (
                "客厅 的 白 墙 上 挂着 一 幅 风景画",
                "Kètīng de bái qiáng shang guàzhe yì fú fēngjǐnghuà",
                "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
                [
                    "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
                    "Di atas meja makan tersaji semangkuk sup ayam hangat.",
                    "Di sudut halaman rumah tumbuh sebatang pohon bambu hijau.",
                    "Di dekat pintu masuk tertata rapi beberapa pasang sepatu.",
                ],
                "客厅的白墙上挂着一幅风景画。",
            ),
            "sc2": (
                "爸爸 每天 晚上 都 在 书房 里 阅读 和 写作",
                "Bàba měitiān wǎnshang dōu zài shūfáng lǐ yuèdú hé xiězuò",
                "Ayah setiap malam membaca dan menulis di dalam ruang kerja.",
                [
                    "Ayah setiap malam membaca dan menulis di dalam ruang kerja.",
                    "Ibu setiap pagi berolahraga ringan bersama tetangga di taman.",
                    "Kakak setiap akhir pekan memasak hidangan spesial di dapur.",
                    "Adik setiap sore bermain musik bersama teman di ruang tamu.",
                ],
                "爸爸每天晚上都在书房里阅读和写作。",
            ),
            "fb": (
                "新 家 的 书房 采光 特别 好 很 适合 学习",
                "Xīn jiā de shūfáng cǎiguāng tèbié hǎo hěn shìhé xuéxí",
                "Pencahayaan ruang baca rumah baru sangat bagus, cocok untuk belajar.",
                "Pencahayaan ________ rumah baru sangat bagus, cocok untuk belajar.",
                ["ruang baca", "gudang", "bandara", "apotek"],
                "ruang baca",
                "新家的书房采光特别好很适合学习。",
            ),
            "sb_listen": (
                "Dinding ruang belajar ini baru saja dicat warna hijau lembut.",
                "这 面 墙 刚 刷 了 新 漆",
                "Zhè miàn qiáng gāng shuā le xīn qī",
                "这面墙刚刷了新漆。",
            ),
            "sb_build": (
                "Di dalam ruang baca terdapat rak buku kayu yang penuh.",
                "书房 里 放满 了 各种 书籍",
                "Shūfáng lǐ fàngmǎn le gèzhǒng shūjí",
                "书房里放满了各种书籍。",
            ),
        },
    },
    3: {
        "comment": "Stage 3: 卧室, 西装, 阳台, 夜间",
        "part1": {
            "pic1": ("卧室", "wòshì", "kamar tidur"),
            "pic1_opts": [
                ("kamar tidur", "art_fam_room", True),
                ("sekolah", "art_edu_school", False),
                ("mobil", "art_trans_car", False),
                ("kamera", "art_digi_camera", False),
            ],
            "pic2": ("西装", "xīzhuāng", "setelan jas"),
            "pic2_opts": [
                ("setelan jas", "art_work_gentleman", True),
                ("rok panjang", "art_cloth_skirt", False),
                ("celana santai", "art_cloth_pants", False),
                ("mantel hujan", "art_cloth_coat", False),
            ],
            "match": [
                ("卧室", "wòshì", "kamar tidur"),
                ("西装", "xīzhuāng", "setelan jas"),
                ("衣柜", "yīguì", "lemari pakaian"),
                ("正式", "zhèngshì", "formal"),
            ],
            "py1": ("卧室", "wòshì", "kamar tidur", "woshi"),
            "py2": ("西装", "xīzhuāng", "setelan jas", "xizhuang"),
            "sc1": (
                "这 间 卧室 朝南 每天 早上 都 充满 阳光",
                "Zhè jiān wòshì cháonán měitiān zǎoshang dōu chōngmǎn yángguāng",
                "Kamar tidur ini menghadap selatan, setiap pagi dipenuhi sinar matahari.",
                [
                    "Kamar tidur ini menghadap selatan, setiap pagi dipenuhi sinar matahari.",
                    "Dapur rumah ini dilengkapi peralatan masak modern yang lengkap.",
                    "Teras depan rumah ini ditanami berbagai jenis bunga mawar.",
                    "Kantor cabang ini berlokasi tepat di samping stasiun kereta.",
                ],
                "这间卧室朝南每天早上都充满阳光。",
            ),
            "sc2": (
                "出席 正式 会议 时 他 总是 穿着 笔挺 的 西装",
                "Chūxí zhèngshì huìyì shí tā zǒngshì chuānzhe bǐtǐng de xīzhuāng",
                "Saat menghadiri rapat formal, ia selalu mengenakan setelan jas yang rapi.",
                [
                    "Saat menghadiri rapat formal, ia selalu mengenakan setelan jas yang rapi.",
                    "Saat pergi mendaki gunung, ia selalu membawa jaket tebal dan air minum.",
                    "Saat menghadiri pesta kebun, ia memilih kemeja linen yang sejuk.",
                    "Saat berolahraga pagi, ia memakai sepatu lari yang ringan.",
                ],
                "出席正式会议时他总是穿着笔挺的西装。",
            ),
            "fb": (
                "为了 明天 的 面试 他 特地 熨 好 了 西装",
                "Wèile míngtiān de miànshì tā tèdì yùn hǎo le xīzhuāng",
                "Demi wawancara besok, ia khusus menyetrika setelan jasnya dengan rapi.",
                "Demi wawancara besok, ia khusus menyetrika ________ dengan rapi.",
                ["setelan jas", "kamar tidur", "buku catatan", "paspor"],
                "setelan jas",
                "为了明天的面试他特地熨好了西装。",
            ),
            "sb_listen": (
                "Kamar tidur anak-anak ditata dengan warna yang hangat dan ceria.",
                "这 间 卧室 布置 得 很 温馨",
                "Zhè jiān wòshì bùzhì de hěn wēnxīn",
                "这间卧室布置得很温馨。",
            ),
            "sb_build": (
                "Ia mengenakan setelan jas biru tua saat menghadiri acara peresmian.",
                "他 穿着 一 套 深蓝色 西装",
                "Tā chuānzhe yí tào shēnlánsè xīzhuāng",
                "他穿着一套深蓝色西装。",
            ),
        },
        "part2": {
            "pic1": ("阳台", "yángtái", "balkon"),
            "pic1_opts": [
                ("balkon", "art_sun_morning", True),
                ("hujan lebat", "art_weather_rain", False),
                ("salju", "art_weather_snow", False),
                ("cuaca dingin", "art_weather_cold", False),
            ],
            "pic2": ("夜间", "yèjiān", "malam hari"),
            "pic2_opts": [
                ("malam hari", "art_action_sleep", True),
                ("olahraga lari", "art_sport_running", False),
                ("sarapan roti", "art_food_bread", False),
                ("minum air", "art_action_drink", False),
            ],
            "match": [
                ("阳台", "yángtái", "balkon"),
                ("夜间", "yèjiān", "malam hari"),
                ("凉爽", "liángshuǎng", "sejuk"),
                ("照明", "zhàomíng", "penerangan"),
            ],
            "py1": ("阳台", "yángtái", "balkon", "yangtai"),
            "py2": ("夜间", "yèjiān", "malam hari", "yejian"),
            "sc1": (
                "周末 早晨 我 喜欢 在 阳台 上 喝茶 看 风景",
                "Zhōumò zǎochén wǒ xǐhuan zài yángtái shang hēchá kàn fēngjǐng",
                "Pagi akhir pekan saya suka minum teh dan melihat pemandangan di balkon.",
                [
                    "Pagi akhir pekan saya suka minum teh dan melihat pemandangan di balkon.",
                    "Sore hari kerja saya biasa berlari santai mengelilingi taman kota.",
                    "Malam akhir pekan kami sering menonton film dokumenter bersama keluarga.",
                    "Siang hari libur kami mengunjungi pameran seni di pusat kota.",
                ],
                "周末早晨我喜欢在阳台上喝茶看风景。",
            ),
            "sc2": (
                "夜间 行车 请 注意 安全 并 打开 车灯",
                "Yèjiān xíngchē qǐng zhùyì ānquán bìng dǎkāi chēdēng",
                "Saat berkendara pada malam hari, harap perhatikan keselamatan dan nyalakan lampu mobil.",
                [
                    "Saat berkendara pada malam hari, harap perhatikan keselamatan dan nyalakan lampu mobil.",
                    "Saat hujan turun deras, harap kurangi kecepatan di tikungan jalan.",
                    "Saat menyeberang jalan raya, harap gunakan jembatan penyeberangan pejalan kaki.",
                    "Saat parkir di mal, harap simpan karcis masuk di tempat aman.",
                ],
                "夜间行车请注意安全并打开车灯。",
            ),
            "fb": (
                "她 在 宽敞 的 阳台 上 种 了 许多 绿植",
                "Tā zài kuānchǎng de yángtái shang zhòng le xǔduō lǜzhí",
                "Ia menanam banyak tanaman hijau di balkon yang luas.",
                "Ia menanam banyak tanaman hijau di ________ yang luas.",
                ["balkon", "gudang", "kantor pos", "dinding"],
                "balkon",
                "她在宽敞的阳台上种了许多绿植。",
            ),
            "sb_listen": (
                "Suhu udara pada malam hari di pegunungan terasa cukup sejuk.",
                "山区 夜间 的 气温 比较 低",
                "Shānqū yèjiān de qìwēn bǐjiào dī",
                "山区夜间的气温比较低。",
            ),
            "sb_build": (
                "Kami duduk mengobrol santai di balkon sambil menikmati angin sore.",
                "我们 坐 在 阳台 上 聊天",
                "Wǒmen zuò zài yángtái shang liáotiān",
                "我们坐在阳台上聊天。",
            ),
        },
    },
    4: {
        "comment": "Stage 4: 邮局, 在内, 住房, 住宿",
        "part1": {
            "pic1": ("邮局", "yóujú", "kantor pos"),
            "pic1_opts": [
                ("kantor pos", "art_etq_gift", True),
                ("restoran", "art_food_noodles", False),
                ("kamar rawat", "art_med_healthy", False),
                ("kalender", "art_cal_today", False),
            ],
            "pic2": ("在内", "zàinèi", "termasuk / di dalam"),
            "pic2_opts": [
                ("termasuk / di dalam", "art_work_clipboard", True),
                ("piala juara", "art_eval_trophy", False),
                ("burung", "art_nature_bird", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ],
            "match": [
                ("邮局", "yóujú", "kantor pos"),
                ("在内", "zàinèi", "termasuk / di dalam"),
                ("包裹", "bāoguǒ", "paket"),
                ("费用", "fèiyòng", "biaya"),
            ],
            "py1": ("邮局", "yóujú", "kantor pos", "youju"),
            "py2": ("在内", "zàinèi", "termasuk / di dalam", "zainei"),
            "sc1": (
                "我 下午 要 去 邮局 给 家乡 的 父母 寄 包裹",
                "Wǒ xiàwǔ yào qù yóujú gěi jiāxiāng de fùmǔ jì bāoguǒ",
                "Sore ini saya mau pergi ke kantor pos untuk mengirim paket ke orang tua di kampung.",
                [
                    "Sore ini saya mau pergi ke kantor pos untuk mengirim paket ke orang tua di kampung.",
                    "Pagi ini saya mau pergi ke bank untuk membuka rekening tabungan baru.",
                    "Siang ini saya mau pergi ke pasar swalayan untuk membeli buah segar.",
                    "Malam ini saya mau pergi ke stasiun untuk menjemput teman lama.",
                ],
                "我下午要去邮局给家乡的父母寄包裹。",
            ),
            "sc2": (
                "包括 早餐 在内 这 次 旅行 的 费用 很 合理",
                "Bāokuò zǎocān zàinèi zhè cì lǚxíng de fèiyòng hěn hélǐ",
                "Termasuk sarapan di dalamnya, biaya perjalanan kali ini sangat wajar.",
                [
                    "Termasuk sarapan di dalamnya, biaya perjalanan kali ini sangat wajar.",
                    "Selain tiket pesawat, seluruh jadwal wisata sudah dikonfirmasi agen.",
                    "Sebelum berangkat ke bandara, semua peserta telah memeriksa paspor.",
                    "Setelah tiba di hotel, kami langsung beristirahat di kamar masing-masing.",
                ],
                "包括早餐在内这次旅行的费用很合理。",
            ),
            "fb": (
                "请问 附近 最近 的 邮局 在 哪 条 街",
                "Qǐngwèn fùjìn zuìjìn de yóujú zài nǎ tiáo jiē",
                "Permisi, kantor pos terdekat di sekitar sini berada di jalan mana?",
                "Permisi, ________ terdekat di sekitar sini berada di jalan mana?",
                ["kantor pos", "kamar tidur", "ruang baca", "ambang jendela"],
                "kantor pos",
                "请问附近最近的邮局在哪条街？",
            ),
            "sb_listen": (
                "Termasuk guru, ada dua puluh orang yang ikut kunjungan ini.",
                "连 老师 在内 一共 二十 人",
                "Lián lǎoshī zàinèi yígòng èrshí rén",
                "连老师在内一共二十人。",
            ),
            "sb_build": (
                "Kantor pos di depan kampus buka setiap Senin sampai Sabtu.",
                "学校 对面 的 邮局 很 方便",
                "Xuéxiào duìmiàn de yóujú hěn fāngbiàn",
                "学校对面的邮局很方便。",
            ),
        },
        "part2": {
            "pic1": ("住房", "zhùfáng", "hunian / perumahan"),
            "pic1_opts": [
                ("hunian / perumahan", "art_rel_couple", True),
                ("tiket pesawat", "art_tour_flight_ticket", False),
                ("kue ulang tahun", "art_food_cake", False),
                ("buku catatan", "art_edu_notebook", False),
            ],
            "pic2": ("住宿", "zhùsù", "penginapan / menginap"),
            "pic2_opts": [
                ("penginapan / menginap", "art_tour_hotel", True),
                ("internet", "art_digi_internet", False),
                ("kebugaran", "art_sport_fitness", False),
                ("dokter", "art_person_dokter", False),
            ],
            "match": [
                ("住房", "zhùfáng", "hunian / perumahan"),
                ("住宿", "zhùsù", "penginapan / menginap"),
                ("条件", "tiáojiàn", "kondisi / fasilitas"),
                ("安排", "ānpái", "mengatur"),
            ],
            "py1": ("住房", "zhùfáng", "hunian / perumahan", "zhufang"),
            "py2": ("住宿", "zhùsù", "penginapan / menginap", "zhusu"),
            "sc1": (
                "近年来 城市 居民 的 住房 条件 得到 了 明显 改善",
                "Jìnniánlái chéngshì jūmín de zhùfáng tiáojiàn dédào le míngxiǎn gǎishàn",
                "Belakangan ini kondisi hunian warga kota mengalami perbaikan yang nyata.",
                [
                    "Belakangan ini kondisi hunian warga kota mengalami perbaikan yang nyata.",
                    "Belakangan ini jaringan transportasi kereta cepat meluas ke banyak kota.",
                    "Belakangan ini minat membaca masyarakat meningkat di perpustakaan digital.",
                    "Belakangan ini jumlah taman hijau publik bertambah di berbagai distrik.",
                ],
                "近年来城市居民的住房条件得到了明显改善。",
            ),
            "sc2": (
                "主办方 为 远道而来 的 嘉宾 安排 了 舒适 的 住宿",
                "Zhǔbànfāng wèi yuǎndào'érlái de jiābīn ānpái le shūshì de zhùsù",
                "Penyelenggara menyiapkan penginapan yang nyaman bagi tamu dari jauh.",
                [
                    "Penyelenggara menyiapkan penginapan yang nyaman bagi tamu dari jauh.",
                    "Panitia menyiapkan sertifikat penghargaan bagi seluruh pembicara seminar.",
                    "Sekolah menyiapkan bus khusus untuk kegiatan kunjungan museum sejarah.",
                    "Perusahaan menyiapkan pelatihan bahasa asing bagi karyawan baru.",
                ],
                "主办方为远道而来的嘉宾安排了舒适的住宿。",
            ),
            "fb": (
                "出国 留学 之前 要 先 落实 好 住宿 问题",
                "Chūguó liúxué zhīqián yào xiān luòshí hǎo zhùsù wèntí",
                "Sebelum kuliah di luar negeri, harus memastikan dulu urusan penginapan.",
                "Sebelum kuliah di luar negeri, harus memastikan dulu urusan ________.",
                ["penginapan", "setelan jas", "dinding", "kantor pos"],
                "penginapan",
                "出国留学之前要先落实好住宿问题。",
            ),
            "sb_listen": (
                "Pemerintah membangun banyak perumahan terjangkau bagi keluarga muda.",
                "新 建 的 住房 非常 宽敞",
                "Xīn jiàn de zhùfáng fēicháng kuānchǎng",
                "新建的住房非常宽敞。",
            ),
            "sb_build": (
                "Biaya penginapan di hotel dekat stasiun cukup terjangkau.",
                "车站 附近 的 住宿 费用 合理",
                "Chēzhàn fùjìn de zhùsù fèiyòng hélǐ",
                "车站附近的住宿费用合理。",
            ),
        },
    },
    5: {
        "comment": "Stage 5: 住址, 装饰, 装修, 租金",
        "part1": {
            "pic1": ("住址", "zhùzhǐ", "alamat tinggal"),
            "pic1_opts": [
                ("alamat tinggal", "art_tour_passport", True),
                ("uang yuan", "art_yuan_currency", False),
                ("piala perayaan", "art_trophy_celebration", False),
                ("bernyanyi", "art_digi_music_sing", False),
            ],
            "pic2": ("装饰", "zhuāngshì", "dekorasi / menghias"),
            "pic2_opts": [
                ("dekorasi / menghias", "art_rel_wedding", True),
                ("sakit kepala", "art_med_headache", False),
                ("cuaca panas", "art_weather_hot", False),
                ("belajar", "art_edu_study", False),
            ],
            "match": [
                ("住址", "zhùzhǐ", "alamat tinggal"),
                ("装饰", "zhuāngshì", "dekorasi / menghias"),
                ("填写", "tiánxiě", "mengisi formulir"),
                ("温馨", "wēnxīn", "hangat & nyaman"),
            ],
            "py1": ("住址", "zhùzhǐ", "alamat tinggal", "zhuzhi"),
            "py2": ("装饰", "zhuāngshì", "dekorasi / menghias", "zhuangshi"),
            "sc1": (
                "请 在 表格 上 清楚 填写 您 的 家庭 住址",
                "Qǐng zài biǎogé shang qīngchu tiánxiě nín de jiātíng zhùzhǐ",
                "Silakan tulis dengan jelas alamat tinggal rumah Anda pada formulir.",
                [
                    "Silakan tulis dengan jelas alamat tinggal rumah Anda pada formulir.",
                    "Silakan tanda tangani lembar persetujuan di bagian bawah halaman.",
                    "Silakan lampirkan salinan kartu identitas pada berkas pendaftaran.",
                    "Silakan periksa kembali jadwal keberangkatan pada tiket elektronik.",
                ],
                "请在表格上清楚填写您的家庭住址。",
            ),
            "sc2": (
                "节日 来临 前 大家 用 彩灯 装饰 了 整个 客厅",
                "Jiérì láilín qián dàjiā yòng cǎidēng zhuāngshì le zhěnggè kètīng",
                "Menjelang hari raya, semua orang menghias seluruh ruang tamu dengan lampu warna-warni.",
                [
                    "Menjelang hari raya, semua orang menghias seluruh ruang tamu dengan lampu warna-warni.",
                    "Menjelang ujian akhir, para siswa berdiskusi bersama di ruang perpustakaan.",
                    "Menjelang musim hujan, warga membersihkan saluran air di sepanjang jalan.",
                    "Menjelang keberangkatan, rombongan mengecek kembali seluruh koper perjalanan.",
                ],
                "节日来临前大家用彩灯装饰了整个客厅。",
            ),
            "fb": (
                "搬家 后 记得 及时 更新 快递 住址",
                "Bānjiā hòu jìde jíshí gēngxīn kuàidì zhùzhǐ",
                "Setelah pindah rumah, ingat untuk segera memperbarui alamat pengiriman.",
                "Setelah pindah rumah, ingat untuk segera memperbarui ________ pengiriman.",
                ["alamat", "dinding", "balkon", "gudang"],
                "alamat",
                "搬家后记得及时更新快递住址。",
            ),
            "sb_listen": (
                "Dekorasi ruang makan ini sederhana namun terasa sangat hangat.",
                "餐厅 的 装饰 简洁 又 温馨",
                "Cāntīng de zhuāngshì jiǎnjié yòu wēnxīn",
                "餐厅的装饰简洁又温馨。",
            ),
            "sb_build": (
                "Tolong tuliskan alamat tinggal barumu di buku catatan ini.",
                "请 写下 你 的 新 住址",
                "Qǐng xiěxià nǐ de xīn zhùzhǐ",
                "请写下你的新住址。",
            ),
        },
        "part2": {
            "pic1": ("装修", "zhuāngxiū", "renovasi interior"),
            "pic1_opts": [
                ("renovasi interior", "art_gram_future", True),
                ("makan siang", "art_action_eat", False),
                ("guru", "art_person_guru", False),
                ("murid", "art_person_murid", False),
            ],
            "pic2": ("租金", "zūjīn", "uang sewa"),
            "pic2_opts": [
                ("uang sewa", "art_yuan_currency", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pena", "art_edu_pen_pencil", False),
                ("nasi putih", "art_food_rice", False),
            ],
            "match": [
                ("装修", "zhuāngxiū", "renovasi interior"),
                ("租金", "zūjīn", "uang sewa"),
                ("环保", "huánbǎo", "ramah lingkungan"),
                ("合同", "hétong", "kontrak"),
            ],
            "py1": ("装修", "zhuāngxiū", "renovasi interior", "zhuangxiu"),
            "py2": ("租金", "zūjīn", "uang sewa", "zujin"),
            "sc1": (
                "新 房子 装修 时 我们 专门 选用 了 环保 材料",
                "Xīn fángzi zhuāngxiū shí wǒmen zhuānmén xuǎnyòng le huánbǎo cáiliào",
                "Saat merenovasi rumah baru, kami khusus memilih bahan ramah lingkungan.",
                [
                    "Saat merenovasi rumah baru, kami khusus memilih bahan ramah lingkungan.",
                    "Saat merancang taman kota, arsitek menanam ratusan pohon peneduh.",
                    "Saat memasak makan malam, ibu memilih sayuran organik yang segar.",
                    "Saat memilih laptop kerja, ia mempertimbangkan daya tahan baterai.",
                ],
                "新房子装修时我们专门选用了环保材料。",
            ),
            "sc2": (
                "这 套 地铁 附近 公寓 的 每月 租金 很 实惠",
                "Zhè tào dìtiě fùjìn gōngyù de měiyuè zūjīn hěn shíhuì",
                "Uang sewa bulanan apartemen di dekat stasiun kereta bawah tanah ini sangat terjangkau.",
                [
                    "Uang sewa bulanan apartemen di dekat stasiun kereta bawah tanah ini sangat terjangkau.",
                    "Jadwal keberangkatan kereta bawah tanah pada pagi hari sangat tepat waktu.",
                    "Fasilitas kebugaran di gedung apartemen baru ini dibuka sepanjang hari.",
                    "Pemandangan kota dari lantai dua puluh gedung ini sangat memukau.",
                ],
                "这套地铁附近公寓的每月租金很实惠。",
            ),
            "fb": (
                "租房 合同 上 清楚 写明 了 每月 租金",
                "Zūfáng hétong shang qīngchu xiěmíng le měiyuè zūjīn",
                "Pada kontrak sewa rumah tertulis jelas besar uang sewa bulanan.",
                "Pada kontrak sewa rumah tertulis jelas besar ________ bulanan.",
                ["uang sewa", "ruang baca", "ambang jendela", "kantor pos"],
                "uang sewa",
                "租房合同上清楚写明了每月租金。",
            ),
            "sb_listen": (
                "Pekerjaan renovasi ruang tamu akan selesai minggu depan.",
                "客厅 的 装修 下周 就 完成",
                "Kètīng de zhuāngxiū xiàzhōu jiù wánchéng",
                "客厅的装修下周就完成。",
            ),
            "sb_build": (
                "Kami membayar uang sewa rumah tepat waktu setiap awal bulan.",
                "我们 每月 按时 交 房 租金",
                "Wǒmen měiyuè ànshí jiāo fáng zūjīn",
                "我们每月按时交房租金。",
            ),
        },
    },
}


def main():
    base_dir = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
    out_dir = os.path.join(
        base_dir,
        "app/src/main/java/com/example/chineselearning/data/repository",
    )
    for stage_num, sdata in STAGES.items():
        p1 = build_part(stage_num, 1, sdata["part1"])
        p2 = build_part(stage_num, 2, sdata["part2"])
        content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 116 (New HSK 5) — {sdata["comment"]}
val bab116Stage{stage_num}Part1Exercises = listOf(
{p1}
)

val bab116Stage{stage_num}Part2Exercises = listOf(
{p2}
)
"""
        out_path = os.path.join(out_dir, f"Bab116Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
