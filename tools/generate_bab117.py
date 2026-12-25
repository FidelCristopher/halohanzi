#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 117 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 117: Perabotan, Peralatan Rumah & Kerapian (家居用品、器具与整洁收纳)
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
    prefix = f"u117_s{stage_num}_p{part_num}"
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
        "comment": "Stage 1: 被子, 采用, 床单, 电器",
        "part1": {
            "pic1": ("被子", "bèizi", "selimut"),
            "pic1_opts": [
                ("selimut", "art_action_sleep", True),
                ("meja kayu", "art_fam_table", False),
                ("tas punggung", "art_cloth_bag", False),
                ("payung hujan", "art_cloth_umbrella", False),
            ],
            "pic2": ("采用", "cǎiyòng", "menerapkan / memakai"),
            "pic2_opts": [
                ("menerapkan / memakai", "art_work_clipboard", True),
                ("berenang", "art_sport_swim", False),
                ("makan siang", "art_action_eat", False),
                ("hujan deras", "art_weather_rain", False),
            ],
            "match": [
                ("被子", "bèizi", "selimut"),
                ("采用", "cǎiyòng", "menerapkan"),
                ("棉被", "miánbèi", "selimut katun"),
                ("方案", "fāng'àn", "rencana / skema"),
            ],
            "py1": ("被子", "bèizi", "selimut", "beizi"),
            "py2": ("采用", "cǎiyòng", "menerapkan / memakai", "caiyong"),
            "sc1": (
                "天气 变 冷 了 晚上 要 盖 厚 被子",
                "Tiānqì biàn lěng le wǎnshang yào gài hòu bèizi",
                "Cuaca mulai dingin, malam hari harus memakai selimut tebal.",
                [
                    "Cuaca mulai dingin, malam hari harus memakai selimut tebal.",
                    "Cuaca cerah sekali, pagi hari sangat cocok menjemur pakaian.",
                    "Angin bertiup kencang, segera tutup semua jendela ruang tamu.",
                    "Hujan baru saja reda, udara di luar terasa sangat segar.",
                ],
                "天气变冷了晚上要盖厚被子。",
            ),
            "sc2": (
                "这 款 新 家具 采用 了 天然 环保 木材",
                "Zhè kuǎn xīn jiājù cǎiyòng le tiānrán huánbǎo mùcái",
                "Perabotan baru ini menggunakan kayu alami yang ramah lingkungan.",
                [
                    "Perabotan baru ini menggunakan kayu alami yang ramah lingkungan.",
                    "Gedung perkantoran ini memiliki taman hijau di lantai paling atas.",
                    "Toko buku ini menyediakan ruang baca tenang bagi semua pengunjung.",
                    "Kafe kecil ini menyajikan kopi panggang segar setiap akhir pekan.",
                ],
                "这款新家具采用了天然环保木材。",
            ),
            "fb": (
                "早上 起床 后 我 习惯 把 被子 叠 整齐",
                "Zǎoshang qǐchuáng hòu wǒ xíguàn bǎ bèizi dié zhěngqí",
                "Setelah bangun pagi, saya terbiasa melipat selimut dengan rapi.",
                "Setelah bangun pagi, saya terbiasa melipat ________ dengan rapi.",
                ["selimut", "panci", "lampu", "baskom"],
                "selimut",
                "早上起床后我习惯把被子叠整齐。",
            ),
            "sb_listen": (
                "Tim kami memutuskan menerapkan metode kerja yang lebih efisien.",
                "我们 决定 采用 这 个 新 方法",
                "Wǒmen juédìng cǎiyòng zhè gè xīn fāngfǎ",
                "我们决定采用这个新方法。",
            ),
            "sb_build": (
                "Ibu menjemur selimut di bawah sinar matahari pagi yang hangat.",
                "妈妈 在 阳台 晒 被子",
                "Māma zài yángtái shài bèizi",
                "妈妈在阳台晒被子。",
            ),
        },
        "part2": {
            "pic1": ("床单", "chuángdān", "seprai"),
            "pic1_opts": [
                ("seprai", "art_fam_room", True),
                ("kursi santai", "art_fam_chair", False),
                ("sepatu lari", "art_cloth_shoes", False),
                ("cangkir teh", "art_food_cup", False),
            ],
            "pic2": ("电器", "diànqì", "peralatan listrik"),
            "pic2_opts": [
                ("peralatan listrik", "art_digi_internet", True),
                ("bunga segar", "art_nature_flower", False),
                ("roti tawar", "art_food_bread", False),
                ("paspor", "art_tour_passport", False),
            ],
            "match": [
                ("床单", "chuángdān", "seprai"),
                ("电器", "diànqì", "peralatan listrik"),
                ("清洗", "qīngxǐ", "mencuci bersih"),
                ("节能", "jiénéng", "hemat energi"),
            ],
            "py1": ("床单", "chuángdān", "seprai", "chuangdan"),
            "py2": ("电器", "diànqì", "peralatan listrik", "dianqi"),
            "sc1": (
                "酒店 每天 都 会 更换 干净 的 白色 床单",
                "Jiǔdiàn měitiān dōu huì gēnghuàn gānjìng de báisè chuángdān",
                "Hotel setiap hari mengganti seprai putih yang bersih.",
                [
                    "Hotel setiap hari mengganti seprai putih yang bersih.",
                    "Restoran setiap pagi menyiapkan menu sarapan hangat bagi tamu.",
                    "Perpustakaan setiap bulan menambah koleksi novel populer terbaru.",
                    "Sekolah setiap pekan mengadakan kegiatan kebersihan kelas bersama.",
                ],
                "酒店每天都会更换干净的白色床单。",
            ),
            "sc2": (
                "出门 前 请 务必 关闭 家里 所有 的 电器",
                "Chūmén qián qǐng wùbì guānbì jiālǐ suǒyǒu de diànqì",
                "Sebelum keluar rumah, harap pastikan mematikan semua peralatan listrik.",
                [
                    "Sebelum keluar rumah, harap pastikan mematikan semua peralatan listrik.",
                    "Sebelum tidur malam, harap pastikan mengunci rapat pintu pagar depan.",
                    "Sebelum berangkat kerja, harap periksa kembali jadwal rapat harian.",
                    "Sebelum mulai memasak, harap cuci bersih seluruh sayuran segar.",
                ],
                "出门前请务必关闭家里所有的电器。",
            ),
            "fb": (
                "妈妈 刚 换 上 了 一 套 新 洗 好 的 床单",
                "Māma gāng huàn shang le yí tào xīn xǐ hǎo de chuángdān",
                "Ibu baru saja memasang seperangkat seprai yang baru dicuci bersih.",
                "Ibu baru saja memasang seperangkat ________ yang baru dicuci bersih.",
                ["seprai", "lemari", "wajan", "lampu"],
                "seprai",
                "妈妈刚换上了一套新洗好的床单。",
            ),
            "sb_listen": (
                "Peralatan listrik hemat energi membantu mengurangi tagihan bulanan.",
                "节能 电器 非常 环保 实用",
                "Jiénéng diànqì fēicháng huánbǎo shíyòng",
                "节能电器非常环保实用。",
            ),
            "sb_build": (
                "Seprai biru muda ini terasa sangat lembut dan nyaman.",
                "这 条 浅蓝色 床单 很 柔软",
                "Zhè tiáo qiǎnlánsè chuángdān hěn róuruǎn",
                "这条浅蓝色床单很柔软。",
            ),
        },
    },
    2: {
        "comment": "Stage 2: 柜子, 锅, 火锅, 家电",
        "part1": {
            "pic1": ("柜子", "guìzi", "lemari"),
            "pic1_opts": [
                ("lemari", "art_fam_home", True),
                ("kereta api", "art_trans_train", False),
                ("taksi kota", "art_trans_taxi", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ],
            "pic2": ("锅", "guō", "panci / wajan"),
            "pic2_opts": [
                ("panci / wajan", "art_food_restaurant", True),
                ("buku Mandarin", "art_edu_book_chinese", False),
                ("kamera", "art_digi_camera", False),
                ("mantel tebal", "art_cloth_coat", False),
            ],
            "match": [
                ("柜子", "guìzi", "lemari"),
                ("锅", "guō", "panci / wajan"),
                ("收纳", "shōunà", "penyimpanan rapi"),
                ("厨房", "chúfáng", "dapur"),
            ],
            "py1": ("柜子", "guìzi", "lemari", "guizi"),
            "py2": ("锅", "guō", "panci / wajan", "guo"),
            "sc1": (
                "请 把 洗 干净 的 碗 放 回 厨房 柜子 里",
                "Qǐng bǎ xǐ gānjìng de wǎn fàng huí chúfáng guìzi lǐ",
                "Tolong masukkan kembali mangkuk yang sudah dicuci bersih ke dalam lemari dapur.",
                [
                    "Tolong masukkan kembali mangkuk yang sudah dicuci bersih ke dalam lemari dapur.",
                    "Tolong letakkan kembali buku bacaan yang sudah selesai ke atas rak.",
                    "Tolong simpan kembali payung lipat yang sudah kering di dekat pintu.",
                    "Tolong rapikan kembali kursi kayu di sekitar meja ruang makan.",
                ],
                "请把洗干净的碗放回厨房柜子里。",
            ),
            "sc2": (
                "爸爸 用 新 买 的 铁 锅 炒 了 两 道 拿手菜",
                "Bàba yòng xīn mǎi de tiě guō chǎo le liǎng dào náshǒucài",
                "Ayah memakai wajan besi yang baru dibeli untuk menumis dua hidangan andalan.",
                [
                    "Ayah memakai wajan besi yang baru dibeli untuk menumis dua hidangan andalan.",
                    "Ibu memakai teko keramik baru untuk menyeduh teh melati hangat.",
                    "Kakak memakai kamera baru untuk memotret pemandangan senja di pantai.",
                    "Adik memakai sepatu baru untuk mengikuti latihan lari di lapangan.",
                ],
                "爸爸用新买的铁锅炒了两道拿手菜。",
            ),
            "fb": (
                "这 个 木头 柜子 空间 很 大 能 放 很多 东西",
                "Zhè gè mùtou guìzi kōngjiān hěn dà néng fàng hěnduō dōngxi",
                "Ruang lemari kayu ini sangat besar, bisa menampung banyak barang.",
                "Ruang ________ kayu ini sangat besar, bisa menampung banyak barang.",
                ["lemari", "selimut", "baskom", "saku"],
                "lemari",
                "这个木头柜子空间很大能放很多东西。",
            ),
            "sb_listen": (
                "Sup ayam di dalam panci sudah matang dan beraroma harum.",
                "锅 里 的 鸡汤 已经 炖 好 了",
                "Guō lǐ de jītāng yǐjīng dùn hǎo le",
                "锅里的鸡汤已经炖好了。",
            ),
            "sb_build": (
                "Pakaian musim dingin tersimpan rapi di dalam lemari besar.",
                "冬装 整齐 放 在 大 柜子 里",
                "Dōngzhuāng zhěngqí fàng zài dà guìzi lǐ",
                "冬装整齐放在大柜子里。",
            ),
        },
        "part2": {
            "pic1": ("火锅", "huǒguō", "hotpot"),
            "pic1_opts": [
                ("hotpot", "art_food_noodles", True),
                ("kue ulang tahun", "art_food_cake", False),
                ("air putih", "art_food_water", False),
                ("teh hijau", "art_food_tea", False),
            ],
            "pic2": ("家电", "jiādiàn", "elektronik rumah tangga"),
            "pic2_opts": [
                ("elektronik rumah tangga", "art_shop_mall", True),
                ("apotek", "art_med_pharmacy", False),
                ("bandara", "art_tour_airport", False),
                ("hotel", "art_tour_hotel", False),
            ],
            "match": [
                ("火锅", "huǒguō", "hotpot"),
                ("家电", "jiādiàn", "elektronik rumah"),
                ("热闹", "rènao", "meriah"),
                ("智能", "zhìnéng", "pintar / cerdas"),
            ],
            "py1": ("火锅", "huǒguō", "hotpot", "huoguo"),
            "py2": ("家电", "jiādiàn", "elektronik rumah tangga", "jiadian"),
            "sc1": (
                "冬天 和 朋友 一起 吃 热气腾腾 的 火锅 最 开心",
                "Dōngtiān hé péngyou yìqǐ chī rèqìténgténg de huǒguō zuì kāixīn",
                "Saat musim dingin makan hotpot yang mengepul hangat bersama teman paling menyenangkan.",
                [
                    "Saat musim dingin makan hotpot yang mengepul hangat bersama teman paling menyenangkan.",
                    "Saat musim panas minum jus buah dingin di tepi pantai paling menyegarkan.",
                    "Saat akhir pekan bersepeda santai di taman kota paling menyehatkan.",
                    "Saat liburan panjang mengunjungi museum budaya bersama keluarga paling berkesan.",
                ],
                "冬天和朋友一起吃热气腾腾的火锅最开心。",
            ),
            "sc2": (
                "如今 越 来 越 多 家庭 选购 智能 节能 家电",
                "Rújīn yuè lái yuè duō jiātíng xuǎngòu zhìnéng jiénéng jiādiàn",
                "Kini semakin banyak keluarga memilih elektronik rumah tangga pintar dan hemat energi.",
                [
                    "Kini semakin banyak keluarga memilih elektronik rumah tangga pintar dan hemat energi.",
                    "Kini semakin banyak pelajar memanfaatkan kamus digital untuk berlatih Mandarin.",
                    "Kini semakin banyak warga memilih transportasi umum untuk mengurangi kemacetan.",
                    "Kini semakin banyak perusahaan menyediakan ruang kerja fleksibel bagi karyawan.",
                ],
                "如今越来越多家庭选购智能节能家电。",
            ),
            "fb": (
                "今晚 大家 约 好 去 那 家 老字号 吃 火锅",
                "Jīnwǎn dàjiā yuē hǎo qù nà jiā lǎozìhào chī huǒguō",
                "Malam ini semua berjanji pergi ke restoran legendaris itu untuk makan hotpot.",
                "Malam ini semua berjanji pergi ke restoran legendaris itu untuk makan ________.",
                ["hotpot", "seprai", "lemari", "lampu meja"],
                "hotpot",
                "今晚大家约好去那家老字号吃火锅。",
            ),
            "sb_listen": (
                "Pusat perbelanjaan ini menjual berbagai elektronik rumah tangga berkualitas.",
                "这里 的 智能 家电 很 受欢迎",
                "Zhèlǐ de zhìnéng jiādiàn hěn shòuhuānyíng",
                "这里的智能家电很受欢迎。",
            ),
            "sb_build": (
                "Keluarga kami sering makan hotpot bersama pada akhir pekan.",
                "周末 我们 全家 一起 吃 火锅",
                "Zhōumò wǒmen quánjiā yìqǐ chī huǒguō",
                "周末我们全家一起吃火锅。",
            ),
        },
    },
    3: {
        "comment": "Stage 3: 具备, 具有, 口袋, 龙",
        "part1": {
            "pic1": ("具备", "jùbèi", "memiliki syarat / dilengkapi"),
            "pic1_opts": [
                ("memiliki syarat / dilengkapi", "art_eval_trophy", True),
                ("sakit kepala", "art_med_headache", False),
                ("cuaca bersalju", "art_weather_snow", False),
                ("mobil", "art_trans_car", False),
            ],
            "pic2": ("具有", "jùyǒu", "memiliki / mengandung"),
            "pic2_opts": [
                ("memiliki / mengandung", "art_edu_study", True),
                ("kamar mandi", "art_clean_bath", False),
                ("berlari", "art_sport_running", False),
                ("bernyanyi", "art_digi_music_sing", False),
            ],
            "match": [
                ("具备", "jùbèi", "dilengkapi / punya syarat"),
                ("具有", "jùyǒu", "memiliki / mengandung"),
                ("能力", "nénglì", "kemampuan"),
                ("价值", "jiàzhí", "nilai"),
            ],
            "py1": ("具备", "jùbèi", "memiliki syarat / dilengkapi", "jubei"),
            "py2": ("具有", "jùyǒu", "memiliki / mengandung", "juyou"),
            "sc1": (
                "优秀 的 设计师 需要 具备 丰富 的 审美 能力",
                "Yōuxiù de shèjìshī xūyào jùbèi fēngfù de shěnměi nénglì",
                "Desainer yang unggul perlu memiliki kemampuan estetika yang kaya.",
                [
                    "Desainer yang unggul perlu memiliki kemampuan estetika yang kaya.",
                    "Pelari profesional perlu menjaga pola latihan fisik setiap pagi.",
                    "Koki berpengalaman perlu memilih bahan masakan segar setiap hari.",
                    "Guru bahasa perlu menyiapkan materi latihan interaktif bagi murid.",
                ],
                "优秀的设计师需要具备丰富的审美能力。",
            ),
            "sc2": (
                "这 座 古老 的 木质 建筑 具有 极 高 历史 价值",
                "Zhè zuò gǔlǎo de mùzhì jiànzhù jùyǒu jí gāo lìshǐ jiàzhí",
                "Bangunan kayu kuno ini memiliki nilai sejarah yang sangat tinggi.",
                [
                    "Bangunan kayu kuno ini memiliki nilai sejarah yang sangat tinggi.",
                    "Taman botani modern ini menyediakan jalur jalan kaki yang luas.",
                    "Stasiun kereta cepat ini melayani ribuan penumpang setiap harinya.",
                    "Perpustakaan kota ini mengadakan pameran buku langka bulan depan.",
                ],
                "这座古老的木质建筑具有极高历史价值。",
            ),
            "fb": (
                "这 间 新 公寓 已经 具备 了 完善 的 生活 设施",
                "Zhè jiān xīn gōngyù yǐjīng jùbèi le wánshàn de shēnghuó shèshī",
                "Apartemen baru ini sudah dilengkapi fasilitas kehidupan yang lengkap.",
                "Apartemen baru ini sudah ________ fasilitas kehidupan yang lengkap.",
                ["dilengkapi", "dihapus", "ditunda", "dilipat"],
                "dilengkapi",
                "这间新公寓已经具备了完善的生活设施。",
            ),
            "sb_listen": (
                "Karya seni tradisional ini memiliki ciri khas budaya yang kuat.",
                "这 件 作品 具有 独特 风格",
                "Zhè jiàn zuòpǐn jùyǒu dútè fēnggé",
                "这件作品具有独特风格。",
            ),
            "sb_build": (
                "Ia sudah memiliki pengalaman kerja yang memadai untuk posisi ini.",
                "她 已经 具备 丰富 工作 经验",
                "Tā yǐjīng jùbèi fēngfù gōngzuò jīngyàn",
                "她已经具备丰富工作经验。",
            ),
        },
        "part2": {
            "pic1": ("口袋", "kǒudai", "saku / kantong"),
            "pic1_opts": [
                ("saku / kantong", "art_cloth_pants", True),
                ("rok panjang", "art_cloth_skirt", False),
                ("kemeja putih", "art_cloth_shirt", False),
                ("uang yuan", "art_yuan_currency", False),
            ],
            "pic2": ("龙", "lóng", "naga"),
            "pic2_opts": [
                ("naga", "art_trophy_celebration", True),
                ("burung kecil", "art_nature_bird", False),
                ("matahari pagi", "art_sun_morning", False),
                ("kalender", "art_cal_today", False),
            ],
            "match": [
                ("口袋", "kǒudai", "saku / kantong"),
                ("龙", "lóng", "naga"),
                ("钥匙", "yàoshi", "kunci"),
                ("吉祥", "jíxiáng", "keberuntungan"),
            ],
            "py1": ("口袋", "kǒudai", "saku / kantong", "koudai"),
            "py2": ("龙", "lóng", "naga", "long"),
            "sc1": (
                "他 从 外套 口袋 里 掏出 了 一 把 钥匙",
                "Tā cóng wàitào kǒudai lǐ tāochū le yì bǎ yàoshi",
                "Ia mengeluarkan sebuah kunci dari dalam saku jaketnya.",
                [
                    "Ia mengeluarkan sebuah kunci dari dalam saku jaketnya.",
                    "Ia menyimpan sebuah buku catatan di atas meja ruang kerjanya.",
                    "Ia menggantung sebuah payung biru di samping pintu masuk.",
                    "Ia meletakkan sebuah koper kecil di bagasi mobil belakang.",
                ],
                "他从外套口袋里掏出了一把钥匙。",
            ),
            "sc2": (
                "在 传统 文化 中 龙 象征 着 吉祥 与 力量",
                "Zài chuántǒng wénhuà zhōng lóng xiàngzhēng zhe jíxiáng yǔ lìliàng",
                "Dalam budaya tradisional, naga melambangkan keberuntungan dan kekuatan.",
                [
                    "Dalam budaya tradisional, naga melambangkan keberuntungan dan kekuatan.",
                    "Dalam arsitektur modern, kaca lebar menghadirkan cahaya alami maksimal.",
                    "Dalam dunia pendidikan, disiplin harian membentuk kebiasaan belajar baik.",
                    "Dalam olahraga beregu, kerja sama tim menentukan kemenangan akhir.",
                ],
                "在传统文化中龙象征着吉祥与力量。",
            ),
            "fb": (
                "手机 放 在 裤子 口袋 里 走路 时 要 小心",
                "Shǒujī fàng zài kùzi kǒudai lǐ zǒulù shí yào xiǎoxīn",
                "Ponsel yang ditaruh di saku celana harus dijaga hati-hati saat berjalan.",
                "Ponsel yang ditaruh di ________ celana harus dijaga hati-hati saat berjalan.",
                ["saku", "panci", "lemari", "lampu"],
                "saku",
                "手机放在裤子口袋里走路时要小心。",
            ),
            "sb_listen": (
                "Pertunjukan tari naga saat Tahun Baru Imlek sangat meriah.",
                "春节 的 舞 龙 表演 很 精彩",
                "Chūnjié de wǔ lóng biǎoyǎn hěn jīngcǎi",
                "春节的舞龙表演很精彩。",
            ),
            "sb_build": (
                "Di dalam saku mantelnya tersimpan kartu transportasi umum.",
                "大衣 口袋 里 装着 公交卡",
                "Dàyī kǒudai lǐ zhuāngzhe gōngjiāokǎ",
                "大衣口袋里装着公交卡。",
            ),
        },
    },
    4: {
        "comment": "Stage 4: 盆, 齐, 日用品, 适用",
        "part1": {
            "pic1": ("盆", "pén", "baskom / pot"),
            "pic1_opts": [
                ("baskom / pot", "art_clean_bath", True),
                ("nasi putih", "art_food_rice", False),
                ("tiket pesawat", "art_tour_flight_ticket", False),
                ("ruang kelas", "art_edu_classroom", False),
            ],
            "pic2": ("齐", "qí", "rapi / lengkap"),
            "pic2_opts": [
                ("rapi / lengkap", "art_two_friends", True),
                ("cuaca panas", "art_weather_hot", False),
                ("cuaca dingin", "art_weather_cold", False),
                ("istirahat sakit", "art_med_bed_rest", False),
            ],
            "match": [
                ("盆", "pén", "baskom / pot"),
                ("齐", "qí", "rapi / lengkap"),
                ("绿植", "lǜzhí", "tanaman hijau"),
                ("到齐", "dàoqí", "hadir lengkap"),
            ],
            "py1": ("盆", "pén", "baskom / pot", "pen"),
            "py2": ("齐", "qí", "rapi / lengkap", "qi"),
            "sc1": (
                "阳台 上 种着 好 几 盆 翠绿 的 盆栽 植物",
                "Yángtái shang zhòngzhe hǎo jǐ pén cuìlǜ de pénzāi zhíwù",
                "Di balkon tertanam beberapa pot tanaman hias berwarna hijau zamrud.",
                [
                    "Di balkon tertanam beberapa pot tanaman hias berwarna hijau zamrud.",
                    "Di dapur tersusun rapi beberapa panci baja antikarat baru.",
                    "Di ruang tamu tergantung dua lampu gantung bergaya minimalis.",
                    "Di kamar tidur tersedia dua bantal katun yang sangat empuk.",
                ],
                "阳台上种着好几盆翠绿的盆栽植物。",
            ),
            "sc2": (
                "所有 参会 人员 都 已经 到 齐 会议 现在 开始",
                "Suǒyǒu cānhuì rényuán dōu yǐjīng dào qí huìyì xiànzài kāishǐ",
                "Seluruh peserta rapat sudah hadir lengkap, rapat dimulai sekarang.",
                [
                    "Seluruh peserta rapat sudah hadir lengkap, rapat dimulai sekarang.",
                    "Seluruh barang belanjaan sudah diantar menuju pintu depan rumah.",
                    "Seluruh dokumen proyek sudah disimpan pada folder arsip kantor.",
                    "Seluruh kamar hotel sudah dibersihkan sebelum tamu rombongan tiba.",
                ],
                "所有参会人员都已经到齐会议现在开始。",
            ),
            "fb": (
                "妹妹 在 书桌 旁 放 了 一 盆 可爱 的 多肉",
                "Mèimei zài shūzhuō páng fàng le yì pén kě'ài de duōròu",
                "Adik meletakkan satu pot tanaman sukulen lucu di samping meja belajar.",
                "Adik meletakkan satu ________ tanaman sukulen lucu di samping meja belajar.",
                ["pot", "saku", "selimut", "naga"],
                "pot",
                "妹妹在书桌旁放了一盆可爱的多肉。",
            ),
            "sb_listen": (
                "Semua bahan masakan sudah disiapkan lengkap di atas meja.",
                "做饭 的 材料 都 准备 齐 了",
                "Zuòfàn de cáiliào dōu zhǔnbèi qí le",
                "做饭的材料都准备齐了。",
            ),
            "sb_build": (
                "Ibu mengisi baskom dengan air hangat untuk mencuci sayuran.",
                "妈妈 用 盆 接 了 温水",
                "Māma yòng pén jiē le wēnshuǐ",
                "妈妈用盆接了温水。",
            ),
        },
        "part2": {
            "pic1": ("日用品", "rìyòngpǐn", "kebutuhan harian"),
            "pic1_opts": [
                ("kebutuhan harian", "art_etq_gift", True),
                ("dokter", "art_person_dokter", False),
                ("guru", "art_person_guru", False),
                ("murid", "art_person_murid", False),
            ],
            "pic2": ("适用", "shìyòng", "cocok / berlaku"),
            "pic2_opts": [
                ("cocok / berlaku", "art_gram_compare_scale", True),
                ("bermain bola", "art_sport_soccer", False),
                ("melukis", "art_hobby_painting", False),
                ("kebugaran", "art_sport_fitness", False),
            ],
            "match": [
                ("日用品", "rìyòngpǐn", "kebutuhan harian"),
                ("适用", "shìyòng", "cocok / berlaku"),
                ("超市", "chāoshì", "supermarket"),
                ("规定", "guīdìng", "peraturan"),
            ],
            "py1": ("日用品", "rìyòngpǐn", "kebutuhan harian", "riyongpin"),
            "py2": ("适用", "shìyòng", "cocok / berlaku", "shiyong"),
            "sc1": (
                "楼下 的 便利店 可以 买到 各种 常用 日用品",
                "Lóuxià de biànlìdiàn kěyǐ mǎidào gèzhǒng chángyòng rìyòngpǐn",
                "Minimarket di lantai bawah menjual berbagai barang kebutuhan harian.",
                [
                    "Minimarket di lantai bawah menjual berbagai barang kebutuhan harian.",
                    "Restoran di seberang jalan menyajikan hidangan laut segar setiap malam.",
                    "Perpustakaan di pusat kota membuka layanan peminjaman buku daring.",
                    "Klinik di sudut jalan melayani pemeriksaan kesehatan umum setiap hari.",
                ],
                "楼下的便利店可以买到各种常用日用品。",
            ),
            "sc2": (
                "这 条 新 规定 适用 于 公司 全体 正式 员工",
                "Zhè tiáo xīn guīdìng shìyòng yú gōngsī quántǐ zhèngshì yuángōng",
                "Peraturan baru ini berlaku bagi seluruh karyawan tetap perusahaan.",
                [
                    "Peraturan baru ini berlaku bagi seluruh karyawan tetap perusahaan.",
                    "Jadwal pelatihan ini disusun berdasarkan masukan tim pemasaran.",
                    "Fasilitas parkir ini dibuka khusus bagi pengunjung gedung utama.",
                    "Program beasiswa ini ditujukan untuk pelajar berprestasi tingkat nasional.",
                ],
                "这条新规定适用于公司全体正式员工。",
            ),
            "fb": (
                "搬进 新家 后 我们 去 超市 采购 了 日用品",
                "Bānjìn xīnjiā hòu wǒmen qù chāoshì cǎigòu le rìyòngpǐn",
                "Setelah pindah ke rumah baru, kami pergi ke supermarket membeli kebutuhan harian.",
                "Setelah pindah ke rumah baru, kami pergi ke supermarket membeli ________.",
                ["kebutuhan harian", "tiket pesawat", "piala juara", "stasiun kereta"],
                "kebutuhan harian",
                "搬进新家后我们去超市采购了日用品。",
            ),
            "sb_listen": (
                "Metode belajar ini sangat cocok bagi pemula bahasa Mandarin.",
                "这个 方法 非常 适用 于 初学者",
                "Zhège fāngfǎ fēicháng shìyòng yú chūxuézhě",
                "这个方法非常适用于初学者。",
            ),
            "sb_build": (
                "Kebutuhan harian seperti sabun dan handuk tertata rapi di rak.",
                "日用品 整齐 摆 在 架子 上",
                "Rìyòngpǐn zhěngqí bǎi zài jiàzi shang",
                "日用品整齐摆在架子上。",
            ),
        },
    },
    5: {
        "comment": "Stage 5: 收看, 台灯, 整齐, 整整",
        "part1": {
            "pic1": ("收看", "shōukàn", "menonton siaran"),
            "pic1_opts": [
                ("menonton siaran", "art_rel_couple", True),
                ("sekolah", "art_edu_school", False),
                ("minum air", "art_action_drink", False),
                ("kalender pekan", "art_cal_week_cycle", False),
            ],
            "pic2": ("台灯", "táidēng", "lampu meja"),
            "pic2_opts": [
                ("lampu meja", "art_edu_notebook", True),
                ("pena", "art_edu_pen_pencil", False),
                ("jam dinding", "art_time_clock", False),
                ("koper wisata", "art_tour_travel", False),
            ],
            "match": [
                ("收看", "shōukàn", "menonton siaran"),
                ("台灯", "táidēng", "lampu meja"),
                ("节目", "jiémù", "acara / program"),
                ("护眼", "hùyǎn", "melindungi mata"),
            ],
            "py1": ("收看", "shōukàn", "menonton siaran", "shoukan"),
            "py2": ("台灯", "táidēng", "lampu meja", "taideng"),
            "sc1": (
                "感谢 各位 观众 朋友 准时 收看 今晚 的 新闻",
                "Gǎnxiè gèwèi guānzhòng péngyou zhǔnshí shōukàn jīnwǎn de xīnwén",
                "Terima kasih kepada para pemirsa yang tepat waktu menonton siaran berita malam ini.",
                [
                    "Terima kasih kepada para pemirsa yang tepat waktu menonton siaran berita malam ini.",
                    "Terima kasih kepada para tamu yang hadir meramaikan acara pembukaan pameran.",
                    "Terima kasih kepada para guru yang sabar membimbing kami selama satu semester.",
                    "Terima kasih kepada para relawan yang membantu kelancaran kegiatan sosial ini.",
                ],
                "感谢各位观众朋友准时收看今晚的新闻。",
            ),
            "sc2": (
                "晚上 看书 时 记得 打开 书桌 上 的 护眼 台灯",
                "Wǎnshang kànshū shí jìde dǎkāi shūzhuō shang de hùyǎn táidēng",
                "Saat membaca buku di malam hari, ingat nyalakan lampu meja pelindung mata di meja belajar.",
                [
                    "Saat membaca buku di malam hari, ingat nyalakan lampu meja pelindung mata di meja belajar.",
                    "Saat bekerja di depan layar, ingat istirahatkan mata setiap satu jam sekali.",
                    "Saat belajar di perpustakaan, ingat atur ponsel ke mode senyap terlebih dahulu.",
                    "Saat keluar ruangan, ingat matikan pendingin udara untuk menghemat listrik.",
                ],
                "晚上看书时记得打开书桌上的护眼台灯。",
            ),
            "fb": (
                "爸爸 买 了 一 盏 亮度 可以 调节 的 台灯",
                "Bàba mǎi le yì zhǎn liàngdù kěyǐ tiáojié de táidēng",
                "Ayah membeli sebuah lampu meja yang tingkat terangnya bisa diatur.",
                "Ayah membeli sebuah ________ yang tingkat terangnya bisa diatur.",
                ["lampu meja", "lemari", "selimut", "baskom"],
                "lampu meja",
                "爸爸买了一盏亮度可以调节的台灯。",
            ),
            "sb_listen": (
                "Keluarga kami sering bersama-sama menonton acara dokumenter budaya.",
                "我们 一起 收看 文化 纪录片",
                "Wǒmen yìqǐ shōukàn wénhuà jìlùpiàn",
                "我们一起收看文化纪录片。",
            ),
            "sb_build": (
                "Di atas meja belajar terdapat sebuah lampu meja berwarna putih.",
                "书桌 上 放着 一 盏 白 台灯",
                "Shūzhuō shang fàngzhe yì zhǎn bái táidēng",
                "书桌上放着一盏白台灯。",
            ),
        },
        "part2": {
            "pic1": ("整齐", "zhěngqí", "rapi / teratur"),
            "pic1_opts": [
                ("rapi / teratur", "art_work_office", True),
                ("cuaca cerah", "art_weather_sunny", False),
                ("kesehatan", "art_med_healthy", False),
                ("ujian", "art_edu_exam_test", False),
            ],
            "pic2": ("整整", "zhěngzhěng", "utuh / penuh"),
            "pic2_opts": [
                ("utuh / penuh", "art_calendar_clock", True),
                ("tanda salah", "art_mod_wrong", False),
                ("pertanyaan", "art_log_question", False),
                ("membungkuk", "art_etq_bow", False),
            ],
            "match": [
                ("整齐", "zhěngqí", "rapi / teratur"),
                ("整整", "zhěngzhěng", "utuh / penuh"),
                ("摆放", "bǎifàng", "menata letak"),
                ("坚持", "jiānchí", "tekun bertahan"),
            ],
            "py1": ("整齐", "zhěngqí", "rapi / teratur", "zhengqi"),
            "py2": ("整整", "zhěngzhěng", "utuh / penuh", "zhengzheng"),
            "sc1": (
                "书架 上 的 每 一 本 书 都 摆放 得 非常 整齐",
                "Shūjià shang de měi yì běn shū dōu bǎifàng de fēicháng zhěngqí",
                "Setiap buku di atas rak ditata dengan sangat rapi dan teratur.",
                [
                    "Setiap buku di atas rak ditata dengan sangat rapi dan teratur.",
                    "Setiap kamar di lantai dua dibersihkan dengan cepat setiap pagi.",
                    "Setiap siswa di kelas ini mengumpulkan tugas tepat pada waktunya.",
                    "Setiap hidangan di meja makan dimasak dengan bumbu tradisional pilihan.",
                ],
                "书架上的每一本书都摆放得非常整齐。",
            ),
            "sc2": (
                "为了 整理 新家 我们 连续 忙碌 了 整整 两 天",
                "Wèile zhěnglǐ xīnjiā wǒmen liánxù mánglù le zhěngzhěng liǎng tiān",
                "Demi merapikan rumah baru, kami sibuk terus-menerus selama dua hari penuh.",
                [
                    "Demi merapikan rumah baru, kami sibuk terus-menerus selama dua hari penuh.",
                    "Demi menyiapkan presentasi penting, kami berlatih berbicara di ruang rapat.",
                    "Demi menjaga kebugaran tubuh, kami rutin berjalan kaki setiap sore hari.",
                    "Demi lulus ujian bahasa, kami mengulang catatan kosakata setiap malam.",
                ],
                "为了整理新家我们连续忙碌了整整两天。",
            ),
            "fb": (
                "大扫除 之后 整个 房间 变得 干净 又 整齐",
                "Dàsǎochú zhīhòu zhěnggè fángjiān biànde gānjìng yòu zhěngqí",
                "Setelah kerja bakti bersih-bersih, seluruh ruangan menjadi bersih dan rapi.",
                "Setelah kerja bakti bersih-bersih, seluruh ruangan menjadi bersih dan ________.",
                ["rapi", "panas", "mahal", "jauh"],
                "rapi",
                "大扫除之后整个房间变得干净又整齐。",
            ),
            "sb_listen": (
                "Hujan musim semi ini turun selama satu hari penuh tanpa henti.",
                "这场 春雨 下 了 整整 一 天",
                "Zhèchǎng chūnyǔ xià le zhěngzhěng yì tiān",
                "这场春雨下了整整一天。",
            ),
            "sb_build": (
                "Ia selalu merapikan meja kerjanya dengan sangat rapi sebelum pulang.",
                "他 把 办公桌 收拾 得 很 整齐",
                "Tā bǎ bàngōngzhuō shōushi de hěn zhěngqí",
                "他把办公桌收拾得很整齐。",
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

// BAB 117 (New HSK 5) — {sdata["comment"]}
val bab117Stage{stage_num}Part1Exercises = listOf(
{p1}
)

val bab117Stage{stage_num}Part2Exercises = listOf(
{p2}
)
"""
        out_path = os.path.join(out_dir, f"Bab117Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
