#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 115 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 115: Kebiasaan Sosial, Reputasi & Gaya Hidup (社交习惯、声誉与风尚)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-20).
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
    """
    Build 10 exercises in strict Rule 20 progressive scaffolding order:
    1-2: PICTURE_CHOICE (Tier 1)
    3:   MATCH_PAIRS (Tier 2)
    4-5: PINYIN_KEYBOARD (Tier 3)
    6-7: SENTENCE_CHOICE (Tier 4)
    8:   FILL_BLANK (Tier 5)
    9:   SENTENCE_BUILDER Listening (Tier 6, Rule 10 illustrationRes=0)
    10:  SENTENCE_BUILDER Translation (Tier 7)
    """
    prefix = f"u115_s{stage_num}_p{part_num}"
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
        "comment": "Stage 1: 叉子, 长度, 橙子, 风格",
        "part1": {
            "pic1": ("叉子", "chāzi", "garpu"),
            "pic1_opts": [
                ("garpu", "art_food_restaurant", True),
                ("cangkir", "art_food_cup", False),
                ("kursi", "art_fam_chair", False),
                ("tas", "art_cloth_bag", False),
            ],
            "pic2": ("长度", "chángdù", "ukuran panjang"),
            "pic2_opts": [
                ("ukuran panjang", "art_gram_compare_scale", True),
                ("jam tangan", "art_acc_wristwatch", False),
                ("kalender", "art_cal_today", False),
                ("koper", "art_tour_travel", False),
            ],
            "match": [
                ("叉子", "chāzi", "garpu"),
                ("长度", "chángdù", "ukuran panjang"),
                ("餐桌", "cānzhuō", "meja makan"),
                ("测量", "cèliáng", "mengukur"),
            ],
            "py1": ("叉子", "chāzi", "garpu", "chazi"),
            "py2": ("长度", "chángdù", "ukuran panjang", "changdu"),
            "sc1": (
                "吃 西餐 时 我们 习惯 用 刀 和 叉子",
                "Chī xīcān shí wǒmen xíguàn yòng dāo hé chāzi",
                "Saat makan hidangan Barat kita terbiasa memakai pisau dan garpu.",
                [
                    "Saat makan hidangan Barat kita terbiasa memakai pisau dan garpu.",
                    "Saat makan sup hangat kita selalu meminta sendok kayu baru.",
                    "Saat berkunjung ke restoran kita memesan teh hijau segar.",
                    "Saat sarapan pagi kita menyiapkan roti tawar di atas meja.",
                ],
                "吃西餐时我们习惯用刀和叉子。",
            ),
            "sc2": (
                "请 先 量 一下 这 张 桌子 的 长度",
                "Qǐng xiān liáng yíxià zhè zhāng zhuōzi de chángdù",
                "Tolong ukur dulu panjang meja ini.",
                [
                    "Tolong ukur dulu panjang meja ini.",
                    "Tolong bersihkan dulu permukaan kursi kayu ini.",
                    "Tolong pindahkan dulu rak buku besar di sudut itu.",
                    "Tolong pilih warna taplak meja yang paling cerah.",
                ],
                "请先量一下这张桌子的长度。",
            ),
            "fb": (
                "服务员 递 过来 一 把 干净 的 叉子",
                "Fúwùyuán dì guòlái yì bǎ gānjìng de chāzi",
                "Pelayan menyerahkan sebatang garpu yang bersih.",
                "Pelayan menyerahkan sebatang ________ yang bersih.",
                ["garpu", "payung", "kunci", "pena"],
                "garpu",
                "服务员递过来一把干净的叉子。",
            ),
            "sb_listen": (
                "这条裙子的长度刚好适合你。",
                "这 条 裙子 的 长度 刚好 适合 你",
                "Zhè tiáo qúnzi de chángdù gānghǎo shìhé nǐ",
                "这条裙子的长度刚好适合你。",
            ),
            "sb_build": (
                "Di meja makan sudah disiapkan garpu dan piring bersih.",
                "餐桌 上 放着 干净 的 叉子",
                "Cānzhuō shang fàngzhe gānjìng de chāzi",
                "餐桌上放着干净的叉子。",
            ),
        },
        "part2": {
            "pic1": ("橙子", "chéngzi", "jeruk manis"),
            "pic1_opts": [
                ("jeruk manis", "art_food_cake", True),
                ("secangkir teh", "art_food_tea", False),
                ("semangkuk mi", "art_food_noodles", False),
                ("air putih", "art_food_water", False),
            ],
            "pic2": ("风格", "fēnggé", "gaya khas"),
            "pic2_opts": [
                ("gaya khas", "art_hobby_painting", True),
                ("hujan deras", "art_weather_rain", False),
                ("stasiun kereta", "art_trans_train_station", False),
                ("apotek", "art_med_pharmacy", False),
            ],
            "match": [
                ("橙子", "chéngzi", "jeruk manis"),
                ("风格", "fēnggé", "gaya khas"),
                ("设计", "shèjì", "desain"),
                ("新鲜", "xīnxiān", "segar"),
            ],
            "py1": ("橙子", "chéngzi", "jeruk manis", "chengzi"),
            "py2": ("风格", "fēnggé", "gaya khas", "fengge"),
            "sc1": (
                "这个 季节 的 橙子 又 甜 又 多汁",
                "Zhège jìjié de chéngzi yòu tián yòu duōzhī",
                "Jeruk manis musim ini sangat manis dan berair.",
                [
                    "Jeruk manis musim ini sangat manis dan berair.",
                    "Kopi panas pagi ini terasa cukup pahit dan harum.",
                    "Roti panggang toko itu sangat lembut dan gurih.",
                    "Sayuran segar pasar ini dijual dengan harga murah.",
                ],
                "这个季节的橙子又甜又多汁。",
            ),
            "sc2": (
                "这 家 咖啡馆 的 装修 风格 非常 独特",
                "Zhè jiā kāfēiguǎn de zhuāngxiū fēnggé fēicháng dútè",
                "Gaya dekorasi kafe ini sangat unik.",
                [
                    "Gaya dekorasi kafe ini sangat unik.",
                    "Lokasi pintu masuk gedung ini sangat strategis.",
                    "Menu sarapan restoran ini sangat terjangkau.",
                    "Jadwal buka perpustakaan ini sangat teratur.",
                ],
                "这家咖啡馆的装修风格非常独特。",
            ),
            "fb": (
                "每位 画家 都 有 自己 独特 的 风格",
                "Měiwèi huàjiā dōu yǒu zìjǐ dútè de fēnggé",
                "Setiap pelukis memiliki gaya khasnya sendiri.",
                "Setiap pelukis memiliki ________ khasnya sendiri.",
                ["gaya", "tiket", "sepatu", "jam"],
                "gaya",
                "每位画家都有自己独特的风格。",
            ),
            "sb_listen": (
                "Saya sangat menyukai gaya tulisan penulis muda ini.",
                "我 很 喜欢 这位 作家 的 风格",
                "Wǒ hěn xǐhuan zhèwèi zuòjiā de fēnggé",
                "我很喜欢这位作家的风格。",
            ),
            "sb_build": (
                "Ibu membeli sekantong jeruk manis segar di pasar buah.",
                "妈妈 买 了 一 袋 新鲜 橙子",
                "Māma mǎi le yí dài xīnxiān chéngzi",
                "妈妈买了一袋新鲜橙子。",
            ),
        },
    },
    2: {
        "comment": "Stage 2: 橘子, 宽度, 铃, 男子",
        "part1": {
            "pic1": ("橘子", "júzi", "jeruk mandarin"),
            "pic1_opts": [
                ("jeruk mandarin", "art_food_bread", True),
                ("sepiring nasi", "art_food_rice", False),
                ("gelas minum", "art_action_drink", False),
                ("bunga taman", "art_nature_flower", False),
            ],
            "pic2": ("宽度", "kuāndù", "ukuran lebar"),
            "pic2_opts": [
                ("ukuran lebar", "art_gram_speedometer", True),
                ("buku catatan", "art_edu_notebook", False),
                ("papan tugas", "art_work_clipboard", False),
                ("mobil kota", "art_trans_car", False),
            ],
            "match": [
                ("橘子", "júzi", "jeruk mandarin"),
                ("宽度", "kuāndù", "ukuran lebar"),
                ("道路", "dàolù", "jalan raya"),
                ("果皮", "guǒpí", "kulit buah"),
            ],
            "py1": ("橘子", "júzi", "jeruk mandarin", "juzi"),
            "py2": ("宽度", "kuāndù", "ukuran lebar", "kuandu"),
            "sc1": (
                "秋天 到 了 市场 上 摆满 了 橘子",
                "Qiūtiān dào le shìchǎng shang bǎimǎn le júzi",
                "Musim gugur tiba, pasar dipenuhi jeruk mandarin.",
                [
                    "Musim gugur tiba, pasar dipenuhi jeruk mandarin.",
                    "Musim hujan tiba, jalanan dipenuhi payung warna-warni.",
                    "Musim panas tiba, pantai dipenuhi wisatawan mancanegara.",
                    "Musim semi tiba, taman dipenuhi burung yang berkicau.",
                ],
                "秋天到了市场上摆满了橘子。",
            ),
            "sc2": (
                "这 条 新 公路 的 宽度 超过 二十 米",
                "Zhè tiáo xīn gōnglù de kuāndù chāoguò èrshí mǐ",
                "Lebar jalan raya baru ini melebihi dua puluh meter.",
                [
                    "Lebar jalan raya baru ini melebihi dua puluh meter.",
                    "Jarak rumah sakit baru ini sekitar lima kilometer.",
                    "Tinggi gedung perkantoran itu mencapai tiga puluh lantai.",
                    "Kecepatan kereta cepat itu melampaui tiga ratus kilometer.",
                ],
                "这条新公路的宽度超过二十米。",
            ),
            "fb": (
                "装修 前 要 先 确认 门框 的 宽度",
                "Zhuāngxiū qián yào xiān quèrèn ménkuàng de kuāndù",
                "Sebelum renovasi harus memastikan dulu lebar kusen pintu.",
                "Sebelum renovasi harus memastikan dulu ________ kusen pintu.",
                ["lebar", "warna", "jadwal", "harga"],
                "lebar",
                "装修前要先确认门框的宽度。",
            ),
            "sb_listen": (
                "Tolong kupaskan saya sebutir jeruk mandarin manis.",
                "请 帮 我 剥 一个 甜 橘子",
                "Qǐng bāng wǒ bāo yígè tián júzi",
                "请帮我剥一个甜橘子。",
            ),
            "sb_build": (
                "Lebar sungai ini semakin besar di bagian hilir.",
                "这 条 河 的 宽度 越来越 大",
                "Zhè tiáo hé de kuāndù yuèláiyuè dà",
                "这条河的宽度越来越大。",
            ),
        },
        "part2": {
            "pic1": ("铃", "líng", "bel / lonceng"),
            "pic1_opts": [
                ("bel / lonceng", "art_time_clock", True),
                ("kamera digital", "art_digi_camera", False),
                ("paspor", "art_tour_passport", False),
                ("baju kemeja", "art_cloth_shirt", False),
            ],
            "pic2": ("男子", "nánzǐ", "pria / laki-laki"),
            "pic2_opts": [
                ("pria / laki-laki", "art_work_gentleman", True),
                ("anak perempuan", "art_child_girl", False),
                ("nenek", "art_fam_grandmother", False),
                ("dokter", "art_person_dokter", False),
            ],
            "match": [
                ("铃", "líng", "bel / lonceng"),
                ("男子", "nánzǐ", "pria / laki-laki"),
                ("上课", "shàngkè", "masuk kelas"),
                ("热心", "rèxīn", "berhati hangat"),
            ],
            "py1": ("铃", "líng", "bel / lonceng", "ling"),
            "py2": ("男子", "nánzǐ", "pria / laki-laki", "nanzi"),
            "sc1": (
                "下课 铃 刚 响 教室 里 就 热闹 起来",
                "Xiàkè líng gāng xiǎng jiàoshì lǐ jiù rènao qǐlái",
                "Begitu bel pulang berbunyi, ruang kelas langsung menjadi ramai.",
                [
                    "Begitu bel pulang berbunyi, ruang kelas langsung menjadi ramai.",
                    "Begitu hujan reda, lapangan olahraga kembali dipenuhi siswa.",
                    "Begitu film selesai, penonton keluar dari gedung bioskop.",
                    "Begitu rapat dimulai, suasana kantor berubah menjadi hening.",
                ],
                "下课铃刚响教室里就热闹起来。",
            ),
            "sc2": (
                "那位 热心 的 男子 主动 帮 老人 提 行李",
                "Nàwèi rèxīn de nánzǐ zhǔdòng bāng lǎorén tí xíngli",
                "Pria berhati hangat itu berinisiatif membantu lansia mengangkat koper.",
                [
                    "Pria berhati hangat itu berinisiatif membantu lansia mengangkat koper.",
                    "Petugas stasiun itu memeriksa tiket penumpang di gerbang depan.",
                    "Pelajar rajin itu meminjam buku sejarah di perpustakaan kampus.",
                    "Sopir taksi itu mengantar tamu menuju hotel di pusat kota.",
                ],
                "那位热心的男子主动帮老人提行李。",
            ),
            "fb": (
                "门口 的 门 铃 响 了 请 去 开门",
                "Ménkǒu de mén líng xiǎng le qǐng qù kāimén",
                "Bel pintu di depan berbunyi, tolong pergi buka pintu.",
                "________ pintu di depan berbunyi, tolong pergi buka pintu.",
                ["Bel", "Lampu", "Kunci", "Meja"],
                "Bel",
                "门口的门铃响了请去开门。",
            ),
            "sb_listen": (
                "Pria muda itu sangat sopan saat berbicara dengan tamu.",
                "这位 年轻 男子 说话 非常 礼貌",
                "Zhèwèi niánqīng nánzǐ shuōhuà fēicháng lǐmào",
                "这位年轻男子说话非常礼貌。",
            ),
            "sb_build": (
                "Suara bel masuk kelas sudah terdengar jelas.",
                "上课 的 铃 声 已经 响 了",
                "Shàngkè de líng shēng yǐjīng xiǎng le",
                "上课的铃声已经响了。",
            ),
        },
    },
    3: {
        "comment": "Stage 3: 扇子, 式, 提交, 替",
        "part1": {
            "pic1": ("扇子", "shànzi", "kipas tangan"),
            "pic1_opts": [
                ("kipas tangan", "art_weather_hot", True),
                ("payung hujan", "art_cloth_umbrella", False),
                ("sepatu lari", "art_cloth_shoes", False),
                ("mantel tebal", "art_cloth_coat", False),
            ],
            "pic2": ("式", "shì", "gaya / tipe"),
            "pic2_opts": [
                ("gaya / tipe", "art_fam_home", True),
                ("pesawat terbang", "art_tour_airport", False),
                ("olahraga renang", "art_sport_swim", False),
                ("matahari pagi", "art_sun_morning", False),
            ],
            "match": [
                ("扇子", "shànzi", "kipas tangan"),
                ("式", "shì", "gaya / tipe"),
                ("中式", "Zhōngshì", "gaya Tionghoa"),
                ("传统", "chuántǒng", "tradisional"),
            ],
            "py1": ("扇子", "shànzi", "kipas tangan", "shanzi"),
            "py2": ("式", "shì", "gaya / tipe", "shi"),
            "sc1": (
                "夏天 乘凉 时 爷爷 喜欢 拿着 一 把 扇子",
                "Xiàtiān chéngliáng shí yéye xǐhuan názhe yì bǎ shànzi",
                "Saat mencari sejuk di musim panas, kakek suka memegang kipas tangan.",
                [
                    "Saat mencari sejuk di musim panas, kakek suka memegang kipas tangan.",
                    "Saat berjalan santai di sore hari, kakek membawa tongkat kayu.",
                    "Saat membaca koran pagi, kakek selalu memakai kacamata baca.",
                    "Saat minum teh di teras, kakek mendengarkan musik klasik.",
                ],
                "夏天乘凉时爷爷喜欢拿着一把扇子。",
            ),
            "sc2": (
                "这 座 酒店 融合 了 中式 与 现代 建筑 特色",
                "Zhè zuò jiǔdiàn rónghé le Zhōngshì yǔ xiàndài jiànzhù tèsè",
                "Hotel ini memadukan ciri arsitektur bergaya Tionghoa dan modern.",
                [
                    "Hotel ini memadukan ciri arsitektur bergaya Tionghoa dan modern.",
                    "Restoran ini menyajikan menu sarapan gratis setiap pagi.",
                    "Taman kota ini memiliki jalur lari sepanjang lima kilometer.",
                    "Museum sejarah ini menyimpan ratusan koleksi keramik kuno.",
                ],
                "这座酒店融合了中式与现代建筑特色。",
            ),
            "fb": (
                "她 买 了 一 把 画着 山水 的 扇子",
                "Tā mǎi le yì bǎ huàzhe shānshuǐ de shànzi",
                "Ia membeli sebuah kipas tangan berlukis pemandangan gunung dan air.",
                "Ia membeli sebuah ________ berlukis pemandangan gunung dan air.",
                ["kipas", "topi", "jaket", "dompet"],
                "kipas",
                "她买了一把画着山水的扇子。",
            ),
            "sb_listen": (
                "Meja bergaya tradisional ini sangat cocok untuk ruang tamu.",
                "这 张 中式 桌子 很 适合 客厅",
                "Zhè zhāng Zhōngshì zhuōzi hěn shìhé kètīng",
                "这张中式桌子很适合客厅。",
            ),
            "sb_build": (
                "Kipas tangan bambu ini terasa sangat ringan dan indah.",
                "这 把 竹 扇子 又 轻 又 美",
                "Zhè bǎ zhú shànzi yòu qīng yòu měi",
                "这把竹扇子又轻又美。",
            ),
        },
        "part2": {
            "pic1": ("提交", "tíjiāo", "menyerahkan / mengajukan"),
            "pic1_opts": [
                ("menyerahkan / mengajukan", "art_edu_exam_test", True),
                ("tidur nyenyak", "art_action_sleep", False),
                ("bermain bola", "art_sport_soccer", False),
                ("belanja di mal", "art_shop_mall", False),
            ],
            "pic2": ("替", "tì", "menggantikan / mewakili"),
            "pic2_opts": [
                ("menggantikan / mewakili", "art_two_friends", True),
                ("cuaca bersalju", "art_weather_snow", False),
                ("kamar tidur", "art_fam_room", False),
                ("uang yuan", "art_yuan_currency", False),
            ],
            "match": [
                ("提交", "tíjiāo", "menyerahkan"),
                ("替", "tì", "menggantikan"),
                ("申请", "shēnqǐng", "permohonan"),
                ("报告", "bàogào", "laporan"),
            ],
            "py1": ("提交", "tíjiāo", "menyerahkan / mengajukan", "tijiao"),
            "py2": ("替", "tì", "menggantikan / mewakili", "ti"),
            "sc1": (
                "请 在 周五 下午 之前 提交 项目 报告",
                "Qǐng zài zhōuwǔ xiàwǔ zhīqián tíjiāo xiàngmù bàogào",
                "Harap menyerahkan laporan proyek sebelum Jumat sore.",
                [
                    "Harap menyerahkan laporan proyek sebelum Jumat sore.",
                    "Harap mengonfirmasi kehadiran rapat sebelum Senin pagi.",
                    "Harap memesan tiket perjalanan sebelum akhir bulan ini.",
                    "Harap mengembalikan buku perpustakaan sebelum liburan tiba.",
                ],
                "请在周五下午之前提交项目报告。",
            ),
            "sc2": (
                "你 今天 生病 了 我 替 你 去 开会 吧",
                "Nǐ jīntiān shēngbìng le wǒ tì nǐ qù kāihuì ba",
                "Kamu sakit hari ini, biar saya menggantikanmu pergi rapat.",
                [
                    "Kamu sakit hari ini, biar saya menggantikanmu pergi rapat.",
                    "Kamu lelah hari ini, sebaiknya pulang lebih awal untuk istirahat.",
                    "Kamu sibuk hari ini, mari kita tunda makan siang sampai besok.",
                    "Kamu datang lebih pagi, tolong bantu menyiapkan ruang rapat.",
                ],
                "你今天生病了我替你去开会吧。",
            ),
            "fb": (
                "所有 报名 材料 已经 在 网上 提交 了",
                "Suǒyǒu bàomíng cáiliào yǐjīng zài wǎngshàng tíjiāo le",
                "Seluruh berkas pendaftaran sudah diajukan secara daring.",
                "Seluruh berkas pendaftaran sudah ________ secara daring.",
                ["diajukan", "dihapus", "ditunda", "dibeli"],
                "diajukan",
                "所有报名材料已经在网上提交了。",
            ),
            "sb_listen": (
                "Tolong sampaikan salam hangatku kepada keluargamu.",
                "请 替 我 向 你 家人 问好",
                "Qǐng tì wǒ xiàng nǐ jiārén wènhǎo",
                "请替我向你家人问好。",
            ),
            "sb_build": (
                "Saya sudah menyerahkan formulir lamaran kerja pagi ini.",
                "我 已经 提交 了 工作 申请表",
                "Wǒ yǐjīng tíjiāo le gōngzuò shēnqǐngbiǎo",
                "我已经提交了工作申请表。",
            ),
        },
    },
    4: {
        "comment": "Stage 4: 兔子, 心态, 形象, 鸭子",
        "part1": {
            "pic1": ("兔子", "tùzi", "kelinci"),
            "pic1_opts": [
                ("kelinci", "art_nature_bird", True),
                ("meja belajar", "art_fam_table", False),
                ("kereta api", "art_trans_train", False),
                ("kantor", "art_work_office", False),
            ],
            "pic2": ("心态", "xīntài", "pola pikir / sikap mental"),
            "pic2_opts": [
                ("pola pikir / sikap mental", "art_med_healthy", True),
                ("sakit kepala", "art_med_headache", False),
                ("tiket pesawat", "art_tour_flight_ticket", False),
                ("celana panjang", "art_cloth_pants", False),
            ],
            "match": [
                ("兔子", "tùzi", "kelinci"),
                ("心态", "xīntài", "pola pikir"),
                ("乐观", "lèguān", "optimis"),
                ("调整", "tiáozhěng", "menyesuaikan"),
            ],
            "py1": ("兔子", "tùzi", "kelinci", "tuzi"),
            "py2": ("心态", "xīntài", "pola pikir / sikap mental", "xintai"),
            "sc1": (
                "那 只 白色 的 小 兔子 正在 草地 上 吃 萝卜",
                "Nà zhī báisè de xiǎo tùzi zhèngzài cǎodì shang chī luóbo",
                "Kelinci kecil berwarna putih itu sedang makan wortel di padang rumput.",
                [
                    "Kelinci kecil berwarna putih itu sedang makan wortel di padang rumput.",
                    "Burung kecil berwarna biru itu sedang hinggap di dahan pohon.",
                    "Kucing kecil berwarna abu-abu itu sedang tidur di atas sofa.",
                    "Ikan kecil berwarna emas itu sedang berenang di dalam kolam.",
                ],
                "那只白色的小兔子正在草地上吃萝卜。",
            ),
            "sc2": (
                "面对 挑战 时 保持 乐观 心态 非常 重要",
                "Miànduì tiǎozhàn shí bǎochí lèguān xīntài fēicháng zhòngyào",
                "Saat menghadapi tantangan, menjaga pola pikir optimis sangat penting.",
                [
                    "Saat menghadapi tantangan, menjaga pola pikir optimis sangat penting.",
                    "Saat bekerja lembur, menjaga pola tidur teratur sangat diperlukan.",
                    "Saat belajar bahasa asing, menghafal kosakata setiap hari sangat efektif.",
                    "Saat berwisata ke luar negeri, membawa dokumen lengkap sangat wajib.",
                ],
                "面对挑战时保持乐观心态非常重要。",
            ),
            "fb": (
                "无论 输赢 我们 都 要 调整 好 心态",
                "Wúlùn shūyíng wǒmen dōu yào tiáozhěng hǎo xīntài",
                "Menang atau kalah, kita semua harus menata sikap mental dengan baik.",
                "Menang atau kalah, kita semua harus menata ________ dengan baik.",
                ["sikap mental", "jadwal ujian", "biaya hotel", "rute jalan"],
                "sikap mental",
                "无论输赢我们都要调整好心态。",
            ),
            "sb_listen": (
                "Kelinci itu berlari sangat cepat menuju kebun sayur.",
                "小 兔子 跑 得 非常 快",
                "Xiǎo tùzi pǎo de fēicháng kuài",
                "小兔子跑得非常快。",
            ),
            "sb_build": (
                "Pola pikir yang tenang membantu kita mengambil keputusan bijak.",
                "平和 的 心态 帮助 我们 做出 决定",
                "Pínghé de xīntài bāngzhù wǒmen zuòchū juédìng",
                "平和的心态帮助我们做出决定。",
            ),
        },
        "part2": {
            "pic1": ("形象", "xíngxiàng", "citra / sosok"),
            "pic1_opts": [
                ("citra / sosok", "art_etq_bow", True),
                ("piala juara", "art_eval_trophy", False),
                ("ruang kelas", "art_edu_classroom", False),
                ("hotel kota", "art_tour_hotel", False),
            ],
            "pic2": ("鸭子", "yāzi", "bebek"),
            "pic2_opts": [
                ("bebek", "art_weather_sunny", True),
                ("buku Mandarin", "art_edu_book_chinese", False),
                ("taksi", "art_trans_taxi", False),
                ("hadiah", "art_etq_gift", False),
            ],
            "match": [
                ("形象", "xíngxiàng", "citra / sosok"),
                ("鸭子", "yāzi", "bebek"),
                ("品牌", "pǐnpái", "merek"),
                ("维护", "wéihù", "menjaga"),
            ],
            "py1": ("形象", "xíngxiàng", "citra / sosok", "xingxiang"),
            "py2": ("鸭子", "yāzi", "bebek", "yazi"),
            "sc1": (
                "良好 的 职业 形象 能 赢得 客户 的 信赖",
                "Liánghǎo de zhíyè xíngxiàng néng yíngdé kèhù de xìnlài",
                "Citra profesional yang baik dapat memenangkan kepercayaan klien.",
                [
                    "Citra profesional yang baik dapat memenangkan kepercayaan klien.",
                    "Strategi pemasaran yang tepat dapat meningkatkan penjualan produk.",
                    "Kualitas layanan yang cepat dapat mengurangi antrean panjang.",
                    "Laporan keuangan yang rapi dapat memudahkan evaluasi tahunan.",
                ],
                "良好的职业形象能赢得客户的信赖。",
            ),
            "sc2": (
                "几 只 鸭子 正在 清澈 的 湖面 上 自由 游泳",
                "Jǐ zhī yāzi zhèngzài qīngchè de húmiàn shang zìyóu yóuyǒng",
                "Beberapa ekor bebek sedang berenang bebas di permukaan danau yang jernih.",
                [
                    "Beberapa ekor bebek sedang berenang bebas di permukaan danau yang jernih.",
                    "Beberapa perahu kayu sedang bersandar rapi di tepi sungai kecil.",
                    "Beberapa anak kecil sedang menerbangkan layang-layang di taman.",
                    "Beberapa wisatawan sedang memotret pemandangan matahari terbit.",
                ],
                "几只鸭子正在清澈的湖面上自由游泳。",
            ),
            "fb": (
                "每 家 企业 都 重视 维护 品牌 形象",
                "Měi jiā qǐyè dōu zhòngshì wéihù pǐnpái xíngxiàng",
                "Setiap perusahaan mengutamakan menjaga citra merek.",
                "Setiap perusahaan mengutamakan menjaga ________ merek.",
                ["citra", "tiket", "bambu", "kursi"],
                "citra",
                "每家企业都重视维护品牌形象。",
            ),
            "sb_listen": (
                "Cara penjelasan guru itu sangat hidup dan mudah dibayangkan.",
                "老师 的 比喻 非常 形象 生动",
                "Lǎoshī de bǐyù fēicháng xíngxiàng shēngdòng",
                "老师的比喻非常形象生动。",
            ),
            "sb_build": (
                "Sekelompok bebek berjalan beriringan di tepi kolam.",
                "一 群 鸭子 在 池塘 边 散步",
                "Yì qún yāzi zài chítáng biān sànbù",
                "一群鸭子在池塘边散步。",
            ),
        },
    },
    5: {
        "comment": "Stage 5: 样式, 止, 竹子, 阻止",
        "part1": {
            "pic1": ("样式", "yàngshì", "model / corak"),
            "pic1_opts": [
                ("model / corak", "art_cloth_skirt", True),
                ("kalender pekan", "art_cal_week_cycle", False),
                ("sekolah", "art_edu_school", False),
                ("istirahat di ranjang", "art_med_bed_rest", False),
            ],
            "pic2": ("止", "zhǐ", "berhenti / batas"),
            "pic2_opts": [
                ("berhenti / batas", "art_mod_wrong", True),
                ("perayaan piala", "art_trophy_celebration", False),
                ("olahraga lari", "art_sport_running", False),
                ("bernyanyi", "art_digi_music_sing", False),
            ],
            "match": [
                ("样式", "yàngshì", "model / corak"),
                ("止", "zhǐ", "berhenti / batas"),
                ("新颖", "xīnyǐng", "baru & segar"),
                ("为止", "wéizhǐ", "hingga batas"),
            ],
            "py1": ("样式", "yàngshì", "model / corak", "yangshi"),
            "py2": ("止", "zhǐ", "berhenti / batas", "zhi"),
            "sc1": (
                "这 批 新款 服装 的 样式 非常 新颖 时尚",
                "Zhè pī xīnkuǎn fúzhuāng de yàngshì fēicháng xīnyǐng shíshàng",
                "Model koleksi pakaian terbaru ini sangat segar dan modis.",
                [
                    "Model koleksi pakaian terbaru ini sangat segar dan modis.",
                    "Bahan kain sutra alami ini terasa sangat halus dan sejuk.",
                    "Ukuran sepatu olahraga ini tersedia lengkap di semua cabang.",
                    "Warna tas kulit asli ini sangat serasi dengan jas formal.",
                ],
                "这批新款服装的样式非常新颖时尚。",
            ),
            "sc2": (
                "目前 为 止 所有 筹备 工作 都 进展 顺利",
                "Mùqián wéi zhǐ suǒyǒu chóubèi gōngzuò dōu jìnzhǎn shùnlì",
                "Hingga saat ini seluruh pekerjaan persiapan berjalan lancar.",
                [
                    "Hingga saat ini seluruh pekerjaan persiapan berjalan lancar.",
                    "Sejak bulan lalu jumlah peserta pelatihan terus meningkat.",
                    "Setelah acara usai panitia langsung mengevaluasi hasil kegiatan.",
                    "Sebelum rapat dimulai semua dokumen telah dibagikan kepada peserta.",
                ],
                "目前为止所有筹备工作都进展顺利。",
            ),
            "fb": (
                "店 里 展示 着 各种 不同 样式 的 茶具",
                "Diàn lǐ zhǎnshì zhe gèzhǒng bùtóng yàngshì de chájù",
                "Di dalam toko dipajang berbagai model perangkat teh yang berbeda.",
                "Di dalam toko dipajang berbagai ________ perangkat teh yang berbeda.",
                ["model", "rasa", "berat", "suhu"],
                "model",
                "店里展示着各种不同样式的茶具。",
            ),
            "sb_listen": (
                "Hingga hari ini hujan masih belum berhenti turun.",
                "到 今天 为 止 雨 还 没 停",
                "Dào jīntiān wéi zhǐ yǔ hái méi tíng",
                "到今天为止雨还没停。",
            ),
            "sb_build": (
                "Model meja kayu ini sangat sederhana dan elegan.",
                "这 张 桌子 的 样式 很 简洁",
                "Zhè zhāng zhuōzi de yàngshì hěn jiǎnjié",
                "这张桌子的样式很简洁。",
            ),
        },
        "part2": {
            "pic1": ("竹子", "zhúzi", "bambu"),
            "pic1_opts": [
                ("bambu", "art_rel_care", True),
                ("internet", "art_digi_internet", False),
                ("guru kelas", "art_person_guru", False),
                ("olahraga kebugaran", "art_sport_fitness", False),
            ],
            "pic2": ("阻止", "zǔzhǐ", "mencegah / menghentikan"),
            "pic2_opts": [
                ("mencegah / menghentikan", "art_log_question", True),
                ("belajar bersama", "art_edu_study", False),
                ("pernikahan", "art_rel_wedding", False),
                ("cuaca dingin", "art_weather_cold", False),
            ],
            "match": [
                ("竹子", "zhúzi", "bambu"),
                ("阻止", "zǔzhǐ", "mencegah"),
                ("翠绿", "cuìlǜ", "hijau zamrud"),
                ("及时", "jíshí", "tepat waktu"),
            ],
            "py1": ("竹子", "zhúzi", "bambu", "zhuzi"),
            "py2": ("阻止", "zǔzhǐ", "mencegah / menghentikan", "zuzhi"),
            "sc1": (
                "山坡 上 种满 了 翠绿 挺拔 的 竹子",
                "Shānpō shang zhòngmǎn le cuìlǜ tǐngbá de zhúzi",
                "Di lereng bukit ditanami penuh bambu yang hijau zamrud dan tegak.",
                [
                    "Di lereng bukit ditanami penuh bambu yang hijau zamrud dan tegak.",
                    "Di tepi pantai berjajar rapi pohon kelapa yang rindang.",
                    "Di halaman rumah tumbuh subur berbagai tanaman obat tradisional.",
                    "Di tengah hutan mengalir sungai kecil yang sangat jernih.",
                ],
                "山坡上种满了翠绿挺拔的竹子。",
            ),
            "sc2": (
                "保安 及时 阻止 了 这 起 危险 事故 的 发生",
                "Bǎoān jíshí zǔzhǐ le zhè qǐ wēixiǎn shìgù de fāshēng",
                "Petugas keamanan tepat waktu mencegah terjadinya kecelakaan berbahaya ini.",
                [
                    "Petugas keamanan tepat waktu mencegah terjadinya kecelakaan berbahaya ini.",
                    "Dokter jaga segera memeriksa kondisi pasien di ruang darurat.",
                    "Guru pembimbing membantu siswa menyelesaikan tugas penelitian ilmiah.",
                    "Relawan lingkungan membersihkan sampah plastik di sepanjang sungai.",
                ],
                "保安及时阻止了这起危险事故的发生。",
            ),
            "fb": (
                "任何 困难 都 无法 阻止 我们 前进 的 脚步",
                "Rènhé kùnnan dōu wúfǎ zǔzhǐ wǒmen qiánjìn de jiǎobù",
                "Kesulitan apa pun tidak dapat menghentikan langkah kita untuk maju.",
                "Kesulitan apa pun tidak dapat ________ langkah kita untuk maju.",
                ["menghentikan", "mempercepat", "mengukur", "menyerahkan"],
                "menghentikan",
                "任何困难都无法阻止我们前进的脚步。",
            ),
            "sb_listen": (
                "Kita harus segera mencegah perilaku yang merusak lingkungan.",
                "我们 必须 及时 阻止 破坏 环境",
                "Wǒmen bìxū jíshí zǔzhǐ pòhuài huánjìng",
                "我们必须及时阻止破坏环境。",
            ),
            "sb_build": (
                "Dalam budaya Tionghoa, bambu melambangkan keteguhan dan kerendahan hati.",
                "竹子 象征 着 坚韧 与 谦虚",
                "Zhúzi xiàngzhēng zhe jiānrèn yǔ qiānxū",
                "竹子象征着坚韧与谦虚。",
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

// BAB 115 (New HSK 5) — {sdata["comment"]}
val bab115Stage{stage_num}Part1Exercises = listOf(
{p1}
)

val bab115Stage{stage_num}Part2Exercises = listOf(
{p2}
)
"""
        out_path = os.path.join(out_dir, f"Bab115Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
