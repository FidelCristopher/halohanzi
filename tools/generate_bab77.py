#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 77 Kotlin Data Files (Stage 1 to Stage 5)
BAB 77: Perangkat Pintar, Komputer & Data (智能设备、电脑软件与数据)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-16):
- Rule 8: Zero duplicate iconRes within one PICTURE_CHOICE exercise
- Rule 10: Listening exercises ("Apa yang Anda dengar?") must have illustrationRes = 0
- Rule 13 & 14: Zero emoji (""), zero generic placeholders, 100% 2D cartoon art_*.webp assets
- Rule 15: Zero competitor/reference naming
- Rule 16: Strict 1:1 Hanzi-Pinyin token symmetry & clean wordChips (no stray punctuation chips)
"""

import os

extra_distractors = ['a', 'e', 'i', 'o', 'u', 'b', 'd', 'g', 'h', 'j', 'l', 'm', 'n', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z']


def make_keys(ans):
    ans_clean = ans.lower().strip()
    needed = [c for c in ans_clean if c.isalpha()]
    keys = list(dict.fromkeys(needed))
    for d in extra_distractors:
        if d not in keys:
            keys.append(d)
        if len(keys) >= 12:
            break
    return "listOf(" + ", ".join(f'"{k}"' for k in keys) + ")"


def check_tokens(h, p, is_builder=False):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"
    if is_builder:
        stray = {"，", "。", "？", "！", ",", ".", "?", "!"}
        for t in h_tokens:
            assert t not in stray, f"Rule 16 violation: stray punctuation chip '{t}' in '{h}'"


def make_sentence_builder(ex_id, title, translation, hanzi, pinyin, audio, is_listening=False):
    check_tokens(hanzi, pinyin, is_builder=True)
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


def make_sentence_choice(ex_id, translation, hanzi, pinyin, dist1_h, dist1_p, dist2_h, dist2_p, audio):
    check_tokens(hanzi, pinyin)
    check_tokens(dist1_h, dist1_p)
    check_tokens(dist2_h, dist2_p)
    correct_opt = f"{pinyin}\\n{hanzi}"
    opt2 = f"{dist1_p}\\n{dist1_h}"
    opt3 = f"{dist2_p}\\n{dist2_h}"
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        targetTranslation = "{translation}",
        correctAnswer = "{correct_opt}",
        options = listOf(
            "{correct_opt}",
            "{opt2}",
            "{opt3}"
        ),
        audioToSpeak = "{audio}"
    )"""


def make_picture_choice(ex_id, hanzi, pinyin, translation, opt_prefix, options):
    drawables = [d for _, d, _ in options]
    assert len(drawables) == len(set(drawables)), f"Rule 8 violation in {ex_id}: {drawables}"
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


def make_pinyin_keyboard(ex_id, hanzi, pinyin, translation, correct_ans):
    keys = make_keys(correct_ans)
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "{translation}",
        sentenceWithBlank = "{hanzi} (________)",
        targetHanzi = "{hanzi}",
        targetPinyin = "{pinyin}",
        correctAnswer = "{correct_ans}",
        keyboardKeys = {keys},
        audioToSpeak = "{hanzi}"
    )"""


def make_match_pairs(ex_id, pair_prefix, pairs):
    pairs_str = ",\n".join(
        f'            MatchPairItem("{pair_prefix}_{i+1}", "{h}", "{p}", "{t}")'
        for i, (h, p, t) in enumerate(pairs)
    )
    return f"""    Exercise(
        id = "{ex_id}",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
{pairs_str}
        )
    )"""


stages = {}

# =========================================================================
# STAGE 1: Fondasi Kosakata Inti Bab 77 (厕所, 超过, 乘坐, 重新)
# =========================================================================
stages[1] = {
    "p1": [
        make_picture_choice(
            "u77_s1_p1_q1", "厕所", "cèsuǒ", "toilet / kamar kecil", "u77_s1_p1_opt1",
            [
                ("toilet / kamar kecil", "art_clean_bath", True),
                ("hujan", "art_weather_rain", False),
                ("meja", "art_fam_table", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u77_s1_p1_q2", "Susun kalimat berikut",
            "Permisi, di sebelah mana letak kamar kecil lantai satu ini?",
            "请问 一楼 的 厕所 在 哪边 方向",
            "Qǐngwèn yīlóu de cèsuǒ zài nǎbiān fāngxiàng",
            "请问一楼的厕所在哪边方向？"
        ),
        make_match_pairs(
            "u77_s1_p1_q3", "u77_s1_p1_m3",
            [
                ("厕所", "cèsuǒ", "toilet / kamar kecil"),
                ("超过", "chāoguò", "melampaui / melebihi"),
                ("用户", "yònghù", "pengguna"),
                ("方向", "fāngxiàng", "arah"),
            ]
        ),
        make_pinyin_keyboard("u77_s1_p1_q4", "厕所", "cèsuǒ", "toilet / kamar kecil", "cesuo"),
        make_sentence_builder(
            "u77_s1_p1_q5", "Apa yang Anda dengar?",
            "Jumlah pengguna aktif aplikasi pintar ini telah melampaui satu juta.",
            "这款 智能 软件 的 用户 已经 超过 一百万",
            "Zhèkuǎn zhìnéng ruǎnjiàn de yònghù yǐjīng chāoguò yìbǎiwàn",
            "这款智能软件的用户已经超过一百万。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s1_p1_q6",
            "Ukuran berkas video ini melebihi batas pengiriman surat elektronik.",
            "这个 视频 文件 大小 超过 了 邮箱 限制 。",
            "Zhège shìpín wénjiàn dàxiǎo chāoguò le yóuxiāng xiànzhì .",
            "这家 餐厅 午餐 味道 受到 了 大家 称赞 。",
            "Zhèjiā cāntīng wǔcān wèidào shòudào le dàjiā chēngzàn .",
            "那座 公园 湖边 树木 长得 非常 茂盛 。",
            "Nàzuò gōngyuán húbiān shùmù zhǎngde fēicháng màoshèng .",
            "这个视频文件大小超过了邮箱限制。"
        ),
        make_picture_choice(
            "u77_s1_p1_q7", "超过", "chāoguò", "melampaui / melebihi", "u77_s1_p1_opt7",
            [
                ("melampaui / melebihi", "art_gram_speedometer", True),
                ("bandara", "art_tour_airport", False),
                ("roti", "art_food_bread", False),
                ("salju", "art_weather_snow", False),
            ]
        ),
        make_pinyin_keyboard("u77_s1_p1_q8", "超过", "chāoguò", "melampaui / melebihi", "chaoguo"),
        make_sentence_builder(
            "u77_s1_p1_q9", "Susun kalimat berikut",
            "Kamar kecil pintar di bandara ini sangat bersih dan rapi.",
            "这座 机场 的 智能 厕所 非常 干净 整洁",
            "Zhèzuò jīchǎng de zhìnéng cèsuǒ fēicháng gānjìng zhěngjié",
            "这座机场的智能厕所非常干净整洁。"
        ),
        make_match_pairs(
            "u77_s1_p1_q10", "u77_s1_p1_m10",
            [
                ("厕所", "cèsuǒ", "toilet / kamar kecil"),
                ("超过", "chāoguò", "melampaui"),
                ("限制", "xiànzhì", "batas / batasan"),
                ("干净", "gānjìng", "bersih"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u77_s1_p2_q1", "乘坐", "chéngzuò", "naik kendaraan", "u77_s1_p2_opt1",
            [
                ("naik kendaraan", "art_trans_train", True),
                ("tidur", "art_action_sleep", False),
                ("bunga", "art_nature_flower", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_sentence_builder(
            "u77_s1_p2_q2", "Susun kalimat berikut",
            "Naik kereta cepat cukup memindai kode di ponsel tanpa tiket kertas.",
            "现在 乘坐 高铁 只要 手机 扫码 就 可以",
            "Xiànzài chéngzuò gāotiě zhǐyào shǒujī sǎomǎ jiù kěyǐ",
            "现在乘坐高铁只要手机扫码就可以。"
        ),
        make_match_pairs(
            "u77_s1_p2_q3", "u77_s1_p2_m3",
            [
                ("乘坐", "chéngzuò", "naik kendaraan"),
                ("重新", "chóngxīn", "kembali / ulang dari awal"),
                ("重启", "chóngqǐ", "menyalakan ulang"),
                ("高铁", "gāotiě", "kereta cepat"),
            ]
        ),
        make_pinyin_keyboard("u77_s1_p2_q4", "乘坐", "chéngzuò", "naik kendaraan", "chengzuo"),
        make_sentence_builder(
            "u77_s1_p2_q5", "Apa yang Anda dengar?",
            "Komputer mendadak macet, silakan nyalakan ulang sistem dari awal.",
            "电脑 突然 死机 了 请 重新 启动 系统",
            "Diànnǎo tūrán sǐjī le qǐng chóngxīn qǐdòng xìtǒng",
            "电脑突然死机了，请重新启动系统。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s1_p2_q6",
            "Setelah memperbarui perangkat lunak, harap masuk kembali ke akun Anda.",
            "软件 更新 之后 ， 请 重新 登录 您 的 账号 。",
            "Ruǎnjiàn gēngxīn zhīhòu , qǐng chóngxīn dēnglù nín de zhànghào .",
            "电影 结束 之后 ， 我们 一起 去 吃 宵夜 。",
            "Diànyǐng jiéshù zhīhòu , wǒmen yìqǐ qù chī xiāoyè .",
            "下班 回家 之后 ， 爸爸 习惯 泡杯 热茶 。",
            "Xiàbān huíjiā zhīhòu , bàba xíguàn pàobēi rèchá .",
            "软件更新之后，请重新登录您的账号。"
        ),
        make_picture_choice(
            "u77_s1_p2_q7", "重新", "chóngxīn", "kembali / ulang", "u77_s1_p2_opt7",
            [
                ("kembali / ulang", "art_cal_week_cycle", True),
                ("payung", "art_cloth_umbrella", False),
                ("kamera", "art_digi_camera", False),
                ("teh", "art_food_tea", False),
            ]
        ),
        make_pinyin_keyboard("u77_s1_p2_q8", "重新", "chóngxīn", "kembali / ulang dari awal", "chongxin"),
        make_sentence_builder(
            "u77_s1_p2_q9", "Susun kalimat berikut",
            "Besok pagi kami naik pesawat menuju pameran teknologi di Shenzhen.",
            "明天 早上 我们 乘坐 飞机 去 深圳 参加 展会",
            "Míngtiān zǎoshang wǒmen chéngzuò fēijī qù Shēnzhèn cānjiā zhǎnhuì",
            "明天早上我们乘坐飞机去深圳参加展会。"
        ),
        make_match_pairs(
            "u77_s1_p2_q10", "u77_s1_p2_m10",
            [
                ("厕所", "cèsuǒ", "toilet"),
                ("超过", "chāoguò", "melampaui"),
                ("乘坐", "chéngzuò", "naik kendaraan"),
                ("重新", "chóngxīn", "ulang dari awal"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 2: Ekspansi Konteks & Kolokasi Bab 77 (打扰, 地址, 动作, 鼓励)
# =========================================================================
stages[2] = {
    "p1": [
        make_picture_choice(
            "u77_s2_p1_q1", "打扰", "dǎrǎo", "mengganggu", "u77_s2_p1_opt1",
            [
                ("mengganggu", "art_body_mouth", True),
                ("berenang", "art_sport_swim", False),
                ("mobil", "art_trans_car", False),
                ("nasi", "art_food_rice", False),
            ]
        ),
        make_sentence_builder(
            "u77_s2_p1_q2", "Susun kalimat berikut",
            "Saat rapat berlangsung harap atur ponsel ke mode senyap agar tidak mengganggu.",
            "开会 时 请 把 手机 调成 静音 免得 打扰 大家",
            "Kāihuì shí qǐng bǎ shǒujī tiáochéng jìngyīn miǎnde dǎrǎo dàjiā",
            "开会时请把手机调成静音，免得打扰大家。"
        ),
        make_match_pairs(
            "u77_s2_p1_q3", "u77_s2_p1_m3",
            [
                ("打扰", "dǎrǎo", "mengganggu"),
                ("地址", "dìzhǐ", "alamat"),
                ("静音", "jìngyīn", "mode senyap"),
                ("收货", "shōuhuò", "menerima kiriman"),
            ]
        ),
        make_pinyin_keyboard("u77_s2_p1_q4", "打扰", "dǎrǎo", "mengganggu", "darao"),
        make_sentence_builder(
            "u77_s2_p1_q5", "Apa yang Anda dengar?",
            "Sebelum memesan daring harap periksa kembali alamat pengiriman Anda.",
            "网购 下单 前 请 仔细 核对 收货 地址",
            "Wǎnggòu xiàdān qián qǐng zǐxì héduì shōuhuò dìzhǐ",
            "网购下单前请仔细核对收货地址。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s2_p1_q6",
            "Maaf mengganggu, bisakah kamu membantu memeriksa sambungan komputer ini?",
            "不好意思 打扰 一下 ， 能 帮 我 看看 电脑 吗 ？",
            "Bùhǎoyìsi dǎrǎo yíxià , néng bāng wǒ kànkan diànnǎo ma ?",
            "今天 晚上 天气 真好 ， 我们 一起 去 公园 吧 ？",
            "Jīntiān wǎnshang tiānqì zhēnhǎo , wǒmen yìqǐ qù gōngyuán ba ?",
            "这道 菜品 味道 鲜美 ， 你 要 不要 再 尝尝 吗 ？",
            "Zhèdào càipǐn wèidào xiānměi , nǐ yào búyào zài chángchang ma ?",
            "不好意思打扰一下，能帮我看看电脑吗？"
        ),
        make_picture_choice(
            "u77_s2_p1_q7", "地址", "dìzhǐ", "alamat", "u77_s2_p1_opt7",
            [
                ("alamat", "art_fam_home", True),
                ("tas", "art_cloth_bag", False),
                ("dingin", "art_weather_cold", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_pinyin_keyboard("u77_s2_p1_q8", "地址", "dìzhǐ", "alamat", "dizhi"),
        make_sentence_builder(
            "u77_s2_p1_q9", "Susun kalimat berikut",
            "Saya sudah menyimpan alamat email barunya di buku kontak ponsel.",
            "我 已经 把 她 的 新 邮箱 地址 存进 手机 了",
            "Wǒ yǐjīng bǎ tā de xīn yóuxiāng dìzhǐ cúnjìn shǒujī le",
            "我已经把她的新邮箱地址存进手机了。"
        ),
        make_match_pairs(
            "u77_s2_p1_q10", "u77_s2_p1_m10",
            [
                ("打扰", "dǎrǎo", "mengganggu"),
                ("地址", "dìzhǐ", "alamat"),
                ("核对", "héduì", "memeriksa ulang"),
                ("邮箱", "yóuxiāng", "alamat email"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u77_s2_p2_q1", "动作", "dòngzuò", "gerakan / aksi", "u77_s2_p2_opt1",
            [
                ("gerakan / aksi", "art_sport_fitness", True),
                ("makan", "art_action_eat", False),
                ("rok", "art_cloth_skirt", False),
                ("stasiun", "art_trans_train_station", False),
            ]
        ),
        make_sentence_builder(
            "u77_s2_p2_q2", "Susun kalimat berikut",
            "Robot pintar ini mampu meniru berbagai gerakan tangan manusia secara tepat.",
            "这台 智能 机器人 能 准确 模仿 人类 动作",
            "Zhètái zhìnéng jīqìrén néng zhǔnquè mófǎng rénlèi dòngzuò",
            "这台智能机器人能准确模仿人类动作。"
        ),
        make_match_pairs(
            "u77_s2_p2_q3", "u77_s2_p2_m3",
            [
                ("动作", "dòngzuò", "gerakan / aksi"),
                ("鼓励", "gǔlì", "mendorong / menyemangati"),
                ("机器人", "jīqìrén", "robot"),
                ("创新", "chuàngxīn", "inovasi"),
            ]
        ),
        make_pinyin_keyboard("u77_s2_p2_q4", "动作", "dòngzuò", "gerakan / aksi", "dongzuo"),
        make_sentence_builder(
            "u77_s2_p2_q5", "Apa yang Anda dengar?",
            "Perusahaan sangat mendorong karyawan belajar teknologi komputer baru.",
            "公司 非常 鼓励 员工 学习 新 的 电脑 技术",
            "Gōngsī fēicháng gǔlì yuángōng xuéxí xīn de diànnǎo jìshù",
            "公司非常鼓励员工学习新的电脑技术。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s2_p2_q6",
            "Berkat dorongan semangat guru, dia berani mencoba proyek baru itu.",
            "在 老师 的 鼓励 下 ， 他 勇敢 尝试 了 新 项目 。",
            "Zài lǎoshī de gǔlì xià , tā yǒnggǎn chángshì le xīn xiàngmù .",
            "在 春风 的 吹拂 下 ， 公园 柳树 发芽 了 新 嫩叶 。",
            "Zài chūnfēng de chuīfú xià , gōngyuán liǔshù fāyá le xīn nènyè .",
            "在 阳光 的 照耀 下 ， 湖面 泛起 阵阵 金色 波光 。",
            "Zài yángguāng de zhàoyào xià , húmiàn fànqǐ zhènzhèn jīnsè bōguāng .",
            "在老师的鼓励下，他勇敢尝试了新项目。"
        ),
        make_picture_choice(
            "u77_s2_p2_q7", "鼓励", "gǔlì", "mendorong / menyemangati", "u77_s2_p2_opt7",
            [
                ("mendorong / menyemangati", "art_trophy_celebration", True),
                ("air", "art_food_water", False),
                ("panas", "art_weather_hot", False),
                ("jam tangan", "art_acc_wristwatch", False),
            ]
        ),
        make_pinyin_keyboard("u77_s2_p2_q8", "鼓励", "gǔlì", "mendorong / menyemangati", "guli"),
        make_sentence_builder(
            "u77_s2_p2_q9", "Susun kalimat berikut",
            "Gerakan mengetiknya di papan ketik sangat cepat dan terampil.",
            "她 在 键盘 上 打字 的 动作 既 快 又 熟练",
            "Tā zài jiànpán shang dǎzì de dòngzuò jì kuài yòu shúliàn",
            "她在键盘上打字的动作既快又熟练。"
        ),
        make_match_pairs(
            "u77_s2_p2_q10", "u77_s2_p2_m10",
            [
                ("打扰", "dǎrǎo", "mengganggu"),
                ("地址", "dìzhǐ", "alamat"),
                ("动作", "dòngzuò", "gerakan / aksi"),
                ("鼓励", "gǔlì", "menyemangati"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 3: Aplikasi Kalimat & Wacana Bab 77 (活泼, 开玩笑, 例如, 例子)
# =========================================================================
stages[3] = {
    "p1": [
        make_picture_choice(
            "u77_s3_p1_q1", "活泼", "huópō", "lincah / ceria", "u77_s3_p1_opt1",
            [
                ("lincah / ceria", "art_child_girl", True),
                ("mandi", "art_clean_bath", False),
                ("mantel", "art_cloth_coat", False),
                ("kursi", "art_fam_chair", False),
            ]
        ),
        make_sentence_builder(
            "u77_s3_p1_q2", "Susun kalimat berikut",
            "Gaya desain antarmuka aplikasi anak-anak ini sangat ceria dan penuh warna.",
            "这款 儿童 应用 的 界面 风格 十分 活泼 可爱",
            "Zhèkuǎn értóng yìngyòng de jièmiàn fēnggé shífēn huópō kě'ài",
            "这款儿童应用的界面风格十分活泼可爱。"
        ),
        make_match_pairs(
            "u77_s3_p1_q3", "u77_s3_p1_m3",
            [
                ("活泼", "huópō", "lincah / ceria"),
                ("开玩笑", "kāi wánxiào", "bercanda / bergurau"),
                ("界面", "jièmiàn", "antarmuka layar"),
                ("严肃", "yánsù", "serius"),
            ]
        ),
        make_pinyin_keyboard("u77_s3_p1_q4", "活泼", "huópō", "lincah / ceria", "huopo"),
        make_sentence_builder(
            "u77_s3_p1_q5", "Apa yang Anda dengar?",
            "Tenang saja, dia hanya bercanda denganmu, jangan dianggap serius.",
            "别 紧张 他 只是 跟 你 开玩笑 而已",
            "Bié jǐnzhāng tā zhǐshì gēn nǐ kāiwánxiào éryǐ",
            "别紧张，他只是跟你开玩笑而已。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s3_p1_q6",
            "Suasana tim teknologi kami santai dan rekan-rekan sering bercanda akrab.",
            "我们 团队 氛围 轻松 ， 大家 经常 互相 开玩笑 。",
            "Wǒmen tuánduì fēnwéi qīngsōng , dàjiā jīngcháng hùxiāng kāiwánxiào .",
            "我们 学校 食堂 宽敞 ， 饭菜 每天 更换 新 口味 。",
            "Wǒmen xuéxiào shítáng kuānchǎng , fàncài měitiān gēnghuàn xīn kǒuwèi .",
            "我们 家乡 冬天 很冷 ， 经常 会 下 鹅毛 大雪 。",
            "Wǒmen jiāxiāng dōngtiān hěnlěng , jīngcháng huì xià émáo dàxuě .",
            "我们团队氛围轻松，大家经常互相开玩笑。"
        ),
        make_picture_choice(
            "u77_s3_p1_q7", "开玩笑", "kāi wánxiào", "bercanda / bergurau", "u77_s3_p1_opt7",
            [
                ("bercanda / bergurau", "art_two_friends", True),
                ("kemeja", "art_cloth_shirt", False),
                ("pagi", "art_sun_morning", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_pinyin_keyboard("u77_s3_p1_q8", "开玩笑", "kāi wánxiào", "bercanda / bergurau", "kaiwanxiao"),
        make_sentence_builder(
            "u77_s3_p1_q9", "Susun kalimat berikut",
            "Adik perempuannya bersifat ceria dan sangat disukai teman sekelas.",
            "她 的 妹妹 性格 活泼 开朗 很 受 欢迎",
            "Tā de mèimei xìnggé huópō kāilǎng hěn shòu huānyíng",
            "她的妹妹性格活泼开朗，很受欢迎。"
        ),
        make_match_pairs(
            "u77_s3_p1_q10", "u77_s3_p1_m10",
            [
                ("活泼", "huópō", "lincah / ceria"),
                ("开玩笑", "kāi wánxiào", "bercanda"),
                ("性格", "xìnggé", "sifat / karakter"),
                ("可爱", "kě'ài", "lucu / menggemaskan"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u77_s3_p2_q1", "例如", "lìrú", "misalnya / contohnya", "u77_s3_p2_opt1",
            [
                ("misalnya / contohnya", "art_edu_book_chinese", True),
                ("kakek", "art_fam_grandfather", False),
                ("mie", "art_food_noodles", False),
                ("rambut", "art_body_hair", False),
            ]
        ),
        make_sentence_builder(
            "u77_s3_p2_q2", "Susun kalimat berikut",
            "Perangkat pintar banyak membantu hidup kita, misalnya ponsel dan jam pintar.",
            "智能 设备 很 多 例如 手机 和 智能 手表",
            "Zhìnéng shèbèi hěn duō lìrú shǒujī hé zhìnéng shǒubiǎo",
            "智能设备很多，例如手机和智能手表。"
        ),
        make_match_pairs(
            "u77_s3_p2_q3", "u77_s3_p2_m3",
            [
                ("例如", "lìrú", "misalnya / contohnya"),
                ("例子", "lìzi", "contoh / teladan"),
                ("手表", "shǒubiǎo", "jam tangan"),
                ("生动", "shēngdòng", "hidup / jelas"),
            ]
        ),
        make_pinyin_keyboard("u77_s3_p2_q4", "例如", "lìrú", "misalnya / contohnya", "liru"),
        make_sentence_builder(
            "u77_s3_p2_q5", "Apa yang Anda dengar?",
            "Guru memberikan sebuah contoh konkret untuk menjelaskan cara kerja data.",
            "老师 用 一个 生动 的 例子 解释 数据 原理",
            "Lǎoshī yòng yíge shēngdòng de lìzi jiěshì shùjù yuánlǐ",
            "老师用一个生动的例子解释数据原理。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s3_p2_q6",
            "Kisah kesuksesannya adalah contoh teladan paling nyata dari ketekunan.",
            "她 的 成功 是 坚持 不懈 最 好 的 例子 。",
            "Tā de chénggōng shì jiānchí búxiè zuì hǎo de lìzi .",
            "今天 的 天气 是 适合 郊游 最 棒 的 日子 。",
            "Jīntiān de tiānqì shì shìhé jiāoyóu zuì bàng de rìzi .",
            "这家 的 书店 是 附近 居民 最 爱 的 地方 。",
            "Zhèjiā de shūdiàn shì fùjìn jūmín zuì ài de dìfang .",
            "她的成功是坚持不懈最好的例子。"
        ),
        make_picture_choice(
            "u77_s3_p2_q7", "例子", "lìzi", "contoh / teladan", "u77_s3_p2_opt7",
            [
                ("contoh / teladan", "art_person_guru", True),
                ("telinga", "art_body_ear", False),
                ("hotel", "art_tour_hotel", False),
                ("tidur", "art_action_sleep", False),
            ]
        ),
        make_pinyin_keyboard("u77_s3_p2_q8", "例子", "lìzi", "contoh / teladan", "lizi"),
        make_sentence_builder(
            "u77_s3_p2_q9", "Susun kalimat berikut",
            "Banyak layanan daring memudahkan kita, misalnya pesan tiket dan bayar tagihan.",
            "网上 能 办 很多 事 例如 订票 和 交费",
            "Wǎngshang néng bàn hěnduō shì lìrú dìngpiào hé jiāofèi",
            "网上能办很多事，例如订票和交费。"
        ),
        make_match_pairs(
            "u77_s3_p2_q10", "u77_s3_p2_m10",
            [
                ("活泼", "huópō", "lincah / ceria"),
                ("开玩笑", "kāi wánxiào", "bercanda"),
                ("例如", "lìrú", "misalnya"),
                ("例子", "lìzi", "contoh"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 4: Pendalaman Nuansa & Struktur Bab 77 (馒头, 讨厌, 童年, 一切)
# =========================================================================
stages[4] = {
    "p1": [
        make_picture_choice(
            "u77_s4_p1_q1", "馒头", "mántou", "roti kukus / mantou", "u77_s4_p1_opt1",
            [
                ("roti kukus / mantou", "art_food_bread", True),
                ("hidung", "art_body_nose", False),
                ("pernikahan", "art_rel_wedding", False),
                ("kantor", "art_work_office", False),
            ]
        ),
        make_sentence_builder(
            "u77_s4_p1_q2", "Susun kalimat berikut",
            "Di Tiongkok utara banyak orang menyukai mantou hangat sebagai makanan pokok.",
            "在 北方 许多 人 喜欢 吃 热乎 的 白 馒头",
            "Zài běifāng xǔduō rén xǐhuan chī rèhu de bái mántou",
            "在北方许多人喜欢吃热乎的白馒头。"
        ),
        make_match_pairs(
            "u77_s4_p1_q3", "u77_s4_p1_m3",
            [
                ("馒头", "mántou", "roti kukus / mantou"),
                ("讨厌", "tǎoyàn", "tidak suka / menyebalkan"),
                ("弹窗", "tánchuāng", "jendela pop-up"),
                ("北方", "běifāng", "wilayah utara"),
            ]
        ),
        make_pinyin_keyboard("u77_s4_p1_q4", "馒头", "mántou", "roti kukus / mantou", "mantou"),
        make_sentence_builder(
            "u77_s4_p1_q5", "Apa yang Anda dengar?",
            "Saat browsing di komputer saya paling tidak suka iklan pop-up mendadak.",
            "上网 时 我 最 讨厌 突然 弹出 的 广告 窗口",
            "Shàngwǎng shí wǒ zuì tǎoyàn tūrán tánchū de guǎnggào chuāngkǒu",
            "上网时我最讨厌突然弹出的广告窗口。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s4_p1_q6",
            "Ponsel yang tiba-tiba kehabisan baterai saat bekerja sungguh menyebalkan.",
            "工作 时 手机 突然 没电 真是 太 讨厌 了 。",
            "Gōngzuò shí shǒujī tūrán méidiàn zhēnshì tài tǎoyàn le .",
            "放假 时 全家 一起 旅游 真是 太 开心 了 。",
            "Fàngjià shí quánjiā yìqǐ lǚyóu zhēnshì tài kāixīn le .",
            "下雨 后 公园 空气 清新 真是 太 舒服 了 。",
            "Xiàyǔ hòu gōngyuán kōngqì qīngxīn zhēnshì tài shūfu le .",
            "工作时手机突然没电真是太讨厌了。"
        ),
        make_picture_choice(
            "u77_s4_p1_q7", "讨厌", "tǎoyàn", "tidak suka / menyebalkan", "u77_s4_p1_opt7",
            [
                ("tidak suka / menyebalkan", "art_weather_rain", True),
                ("bernyanyi", "art_digi_music_sing", False),
                ("paman", "art_rel_uncle", False),
                ("kalender", "art_calendar_clock", False),
            ]
        ),
        make_pinyin_keyboard("u77_s4_p1_q8", "讨厌", "tǎoyàn", "tidak suka / menyebalkan", "taoyan"),
        make_sentence_builder(
            "u77_s4_p1_q9", "Susun kalimat berikut",
            "Pagi ini ibu mengukus mantou lembut dan memasak bubur hangat.",
            "今天 早上 妈妈 蒸 了 柔软 的 馒头 配 热粥",
            "Jīntiān zǎoshang māma zhēng le róuruǎn de mántou pèi rèzhōu",
            "今天早上妈妈蒸了柔软的馒头配热粥。"
        ),
        make_match_pairs(
            "u77_s4_p1_q10", "u77_s4_p1_m10",
            [
                ("馒头", "mántou", "roti kukus / mantou"),
                ("讨厌", "tǎoyàn", "tidak suka / menyebalkan"),
                ("没电", "méidiàn", "habis baterai"),
                ("窗口", "chuāngkǒu", "jendela layar"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u77_s4_p2_q1", "童年", "tóngnián", "masa kecil", "u77_s4_p2_opt1",
            [
                ("masa kecil", "art_child_boy", True),
                ("bibi", "art_rel_aunt", False),
                ("bunga", "art_nature_flower", False),
                ("sepatu", "art_cloth_shoes", False),
            ]
        ),
        make_sentence_builder(
            "u77_s4_p2_q2", "Susun kalimat berikut",
            "Album foto digital ini menyimpan banyak kenangan indah masa kecil saya.",
            "这个 电子 相册 保存 了 许多 美好 童年 回忆",
            "Zhège diànzǐ xiàngcè bǎocún le xǔduō měihǎo tóngnián huíyì",
            "这个电子相册保存了许多美好童年回忆。"
        ),
        make_match_pairs(
            "u77_s4_p2_q3", "u77_s4_p2_m3",
            [
                ("童年", "tóngnián", "masa kecil"),
                ("一切", "yíqiè", "segala sesuatu / semuanya"),
                ("相册", "xiàngcè", "album foto"),
                ("正常", "zhèngcháng", "normal / lancar"),
            ]
        ),
        make_pinyin_keyboard("u77_s4_p2_q4", "童年", "tóngnián", "masa kecil", "tongnian"),
        make_sentence_builder(
            "u77_s4_p2_q5", "Apa yang Anda dengar?",
            "Setelah sistem diperbaiki, semua fungsi komputer kembali berjalan normal.",
            "系统 修复 以后 电脑 的 一切 功能 恢复 正常",
            "Xìtǒng xiūfù yǐhòu diànnǎo de yíqiè gōngnéng huīfù zhèngcháng",
            "系统修复以后，电脑的一切功能恢复正常。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s4_p2_q6",
            "Segala persiapan untuk konferensi teknologi besok sudah beres.",
            "明天 科技 会议 的 一切 准备 工作 都 就绪 了 。",
            "Míngtiān kējì huìyì de yíqiè zhǔnbèi gōngzuò dōu jiùxù le .",
            "昨天 下午 足球 比赛 的 最终 比分 已经 公布 了 。",
            "Zuótiān xiàwǔ zúqiú bǐsài de zuìzhōng bǐfēn yǐjīng gōngbù le .",
            "秋天 公园 湖边 小路 的 景色 变得 非常 迷人 了 。",
            "Qiūtiān gōngyuán húbiān xiǎolù de jǐngsè biànde fēicháng mírén le .",
            "明天科技会议的一切准备工作都就绪了。"
        ),
        make_picture_choice(
            "u77_s4_p2_q7", "一切", "yíqiè", "semuanya / segala sesuatu", "u77_s4_p2_opt7",
            [
                ("semuanya / segala sesuatu", "art_tour_travel", True),
                ("nenek", "art_fam_grandmother", False),
                ("sepak bola", "art_sport_soccer", False),
                ("kue", "art_food_cake", False),
            ]
        ),
        make_pinyin_keyboard("u77_s4_p2_q8", "一切", "yíqiè", "semuanya / segala sesuatu", "yiqie"),
        make_sentence_builder(
            "u77_s4_p2_q9", "Susun kalimat berikut",
            "Semoga segala urusan pekerjaan dan studimu di tahun baru berjalan lancar.",
            "祝 你 新 的 一年 里 工作 学习 一切 顺利",
            "Zhù nǐ xīn de yìnián li gōngzuò xuéxí yíqiè shùnlì",
            "祝你新的一年里工作学习一切顺利。"
        ),
        make_match_pairs(
            "u77_s4_p2_q10", "u77_s4_p2_m10",
            [
                ("馒头", "mántou", "roti kukus"),
                ("讨厌", "tǎoyàn", "tidak suka"),
                ("童年", "tóngnián", "masa kecil"),
                ("一切", "yíqiè", "semuanya"),
            ]
        ),
    ]
}

# =========================================================================
# STAGE 5: Sintesis & Evaluasi Akhir Bab 77 (月饼, 暂停, 证件, 装)
# =========================================================================
stages[5] = {
    "p1": [
        make_picture_choice(
            "u77_s5_p1_q1", "月饼", "yuèbing", "kue bulan", "u77_s5_p1_opt1",
            [
                ("kue bulan", "art_food_cake", True),
                ("roti", "art_food_bread", False),
                ("rumah", "art_fam_home", False),
                ("kereta", "art_trans_train", False),
            ]
        ),
        make_sentence_builder(
            "u77_s5_p1_q2", "Susun kalimat berikut",
            "Saat Festival Pertengahan Musim Gugur keluarga berkumpul menyantap kue bulan.",
            "中秋节 晚上 全家人 一起 赏月 吃 月饼",
            "Zhōngqiūjié wǎnshang quánjiārén yìqǐ shǎngyuè chī yuèbing",
            "中秋节晚上全家人一起赏月吃月饼。"
        ),
        make_match_pairs(
            "u77_s5_p1_q3", "u77_s5_p1_m3",
            [
                ("月饼", "yuèbing", "kue bulan"),
                ("暂停", "zàntíng", "menjeda / hentikan sementara"),
                ("播放", "bōfàng", "memutar media"),
                ("中秋节", "Zhōngqiūjié", "Festival Musim Gugur"),
            ]
        ),
        make_pinyin_keyboard("u77_s5_p1_q4", "月饼", "yuèbing", "kue bulan", "yuebing"),
        make_sentence_builder(
            "u77_s5_p1_q5", "Apa yang Anda dengar?",
            "Tolong jeda dulu pemutaran video ini, saya ingin mencatat poin pentingnya.",
            "请 先 暂停 视频 播放 我 记 一下 重点",
            "Qǐng xiān zàntíng shìpín bōfàng wǒ jì yíxià zhòngdiǎn",
            "请先暂停视频播放，我记一下重点。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s5_p1_q6",
            "Karena pemeliharaan server, layanan daring dijeda sementara selama satu jam.",
            "由于 系统 维护 ， 线上 服务 暂停 一 小时 。",
            "Yóuyú xìtǒng wéihù , xiànshàng fúwù zàntíng yì xiǎoshí .",
            "因为 天气 晴朗 ， 运动会 按时 举行 开幕 。",
            "Yīnwèi tiānqì qínglǎng , yùndònghuì ànshí jǔxíng kāimù .",
            "为了 节约 能源 ， 教室 灯光 全部 换成 新型 。",
            "Wèile jiéyuē néngyuán , jiàoshì dēngguāng quánbù huànchéng xīnxíng .",
            "由于系统维护，线上服务暂停一小时。"
        ),
        make_picture_choice(
            "u77_s5_p1_q7", "暂停", "zàntíng", "menjeda", "u77_s5_p1_opt7",
            [
                ("menjeda", "art_time_clock", True),
                ("piala", "art_eval_trophy", False),
                ("teh", "art_food_tea", False),
                ("hotel", "art_tour_hotel", False),
            ]
        ),
        make_pinyin_keyboard("u77_s5_p1_q8", "暂停", "zàntíng", "menjeda / hentikan sementara", "zanting"),
        make_sentence_builder(
            "u77_s5_p1_q9", "Susun kalimat berikut",
            "Saya memesan dua kotak kue bulan rendah gula secara daring untuk nenek.",
            "我 在 网上 给 奶奶 买 了 两盒 低糖 月饼",
            "Wǒ zài wǎngshang gěi nǎinai mǎi le liǎnghé dītáng yuèbing",
            "我在网上给奶奶买了两盒低糖月饼。"
        ),
        make_match_pairs(
            "u77_s5_p1_q10", "u77_s5_p1_m10",
            [
                ("月饼", "yuèbing", "kue bulan"),
                ("暂停", "zàntíng", "menjeda"),
                ("维护", "wéihù", "pemeliharaan"),
                ("重点", "zhòngdiǎn", "poin penting"),
            ]
        ),
    ],
    "p2": [
        make_picture_choice(
            "u77_s5_p2_q1", "证件", "zhèngjiàn", "kartu identitas / dokumen", "u77_s5_p2_opt1",
            [
                ("kartu identitas / dokumen", "art_edu_exam_test", True),
                ("anak laki-laki", "art_child_boy", False),
                ("sepatu", "art_cloth_shoes", False),
                ("gelas", "art_food_cup", False),
            ]
        ),
        make_sentence_builder(
            "u77_s5_p2_q2", "Susun kalimat berikut",
            "Saat bepergian naik pesawat harap simpan baik-baik kartu identitas dan tiket.",
            "坐 飞机 出行 时 请 保管 好 证件 和 机票",
            "Zuò fēijī chūxíng shí qǐng bǎoguǎn hǎo zhèngjiàn hé jīpiào",
            "坐飞机出行时请保管好证件和机票。"
        ),
        make_match_pairs(
            "u77_s5_p2_q3", "u77_s5_p2_m3",
            [
                ("证件", "zhèngjiàn", "kartu identitas / dokumen"),
                ("装", "zhuāng", "memasang / memuat"),
                ("软件", "ruǎnjiàn", "perangkat lunak"),
                ("保管", "bǎoguǎn", "menyimpan baik-baik"),
            ]
        ),
        make_pinyin_keyboard("u77_s5_p2_q4", "证件", "zhèngjiàn", "kartu identitas / dokumen", "zhengjian"),
        make_sentence_builder(
            "u77_s5_p2_q5", "Apa yang Anda dengar?",
            "Di komputer baru ini saya sudah memasang aplikasi kamus dan kantor.",
            "这台 新 电脑 上 我 装 了 词典 和 办公 软件",
            "Zhètái xīn diànnǎo shang wǒ zhuāng le cídiǎn hé bàngōng ruǎnjiàn",
            "这台新电脑上我装了词典和办公软件。",
            is_listening=True
        ),
        make_sentence_choice(
            "u77_s5_p2_q6",
            "Tas ransel ini dapat memuat komputer jinjing, pengisi daya, dan buku.",
            "这个 背包 里 装 着 电脑 充电器 和 书本 。",
            "Zhège bēibāo li zhuāng zhe diànnǎo chōngdiànqì hé shūběn .",
            "那座 公园 里 种 着 许多 高大 的 银杏树 。",
            "Nàzuò gōngyuán li zhòng zhe xǔduō gāodà de yínxìngshù .",
            "这家 餐厅 里 坐 满 了 前来 聚餐 的 朋友 。",
            "Zhèjiā cāntīng li zuò mǎn le qiánlái jùcān de péngyou .",
            "这个背包里装着电脑、充电器和书本。"
        ),
        make_picture_choice(
            "u77_s5_p2_q7", "装", "zhuāng", "memasang / memuat", "u77_s5_p2_opt7",
            [
                ("memasang / memuat", "art_cloth_bag", True),
                ("ruang kelas", "art_edu_classroom", False),
                ("hari ini", "art_cal_today", False),
                ("mobil", "art_trans_car", False),
            ]
        ),
        make_pinyin_keyboard("u77_s5_p2_q8", "装", "zhuāng", "memasang / memuat / mengemas", "zhuang"),
        make_sentence_builder(
            "u77_s5_p2_q9", "Susun kalimat berikut",
            "Masuk ruang ujian peserta wajib menunjukkan kartu identitas yang sah.",
            "进入 考场 时 考生 必须 出示 有效 证件",
            "Jìnrù kǎochǎng shí kǎoshēng bìxū chūshì yǒuxiào zhèngjiàn",
            "进入考场时考生必须出示有效证件。"
        ),
        make_match_pairs(
            "u77_s5_p2_q10", "u77_s5_p2_m10",
            [
                ("月饼", "yuèbing", "kue bulan"),
                ("暂停", "zàntíng", "menjeda"),
                ("证件", "zhèngjiàn", "kartu identitas"),
                ("装", "zhuāng", "memasang / memuat"),
            ]
        ),
    ]
}


out_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

for stage_num in range(1, 6):
    p1_str = ",\n\n".join(stages[stage_num]["p1"])
    p2_str = ",\n\n".join(stages[stage_num]["p2"])

    content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 77: Perangkat Pintar, Komputer & Data - STAGE {stage_num}
// =========================================================================

val bab77Stage{stage_num}Part1Exercises = listOf(
{p1_str}
)

val bab77Stage{stage_num}Part2Exercises = listOf(
{p2_str}
)
"""
    out_path = os.path.join(out_dir, f"Bab77Stage{stage_num}Data.kt")
    with open(out_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {out_path}")
