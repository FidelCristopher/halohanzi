#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 111 Kotlin Data Files (Stage 1 to Stage 5)
NEW HSK 5 BAB 111: Percintaan, Pernikahan & Dinamika Keluarga (恋爱婚姻与家庭伦理)
Follows docs/EXERCISE_CONTRACT.md strictly (Rules 1-19).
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
    for h, p, t in pairs:
        assert len(t) <= 28, f"MatchPair translation too long ({len(t)} chars): '{t}' in {ex_id}"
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


stages = {
    # =========================================================================
    # STAGE 1: 大妈, 大爷, 儿女, 夫妇
    # =========================================================================
    1: {
        "p1": [
            make_picture_choice(
                "u111_s1_p1_q1", "大妈", "dàmā", "bibi / ibu paruh baya", "u111_s1_p1_o1",
                [
                    ("bibi / ibu paruh baya", "art_rel_aunt", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("hujan deras", "art_weather_rain", False),
                    ("sepatu", "art_cloth_shoes", False),
                ]
            ),
            make_sentence_builder(
                "u111_s1_p1_q2", "Susun kalimat berikut",
                "Setiap malam ibu-ibu di perumahan menari senam bersama di lapangan.",
                "每天 晚上 小区 的 大妈 们 在 广场 跳舞",
                "Měitiān wǎnshang xiǎoqū de dàmā men zài guǎngchǎng tiàowǔ",
                "每天晚上，小区的大妈们在广场跳舞。"
            ),
            make_match_pairs(
                "u111_s1_p1_q3", "u111_s1_p1_m1",
                [
                    ("大妈", "dàmā", "bibi / ibu paruh baya"),
                    ("大爷", "dàye", "paman / kakek"),
                    ("广场", "guǎngchǎng", "lapangan / alun-alun"),
                    ("下棋", "xiàqí", "bermain catur"),
                ]
            ),
            make_pinyin_keyboard("u111_s1_p1_q4", "大妈", "dàmā", "bibi / ibu paruh baya", "dama"),
            make_sentence_builder(
                "u111_s1_p1_q5", "Apa yang Anda dengar?",
                "Di bawah pohon taman, beberapa paman tua sedang bermain catur.",
                "公园 大树 下 几 位 大爷 正在 下棋",
                "Gōngyuán dàshù xià jǐ wèi dàye zhèngzài xiàqí",
                "公园大树下，几位大爷正在下棋。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s1_p1_q6", "Permisi paman, boleh tanya arah menuju stasiun kereta?",
                "请问 大爷 去 火车站 应该 怎么 走",
                "Qǐngwèn dàye qù huǒchēzhàn yīnggāi zěnme zǒu",
                "小 朋友 昨天 下午 去 公园 放 风筝",
                "Xiǎo péngyou zuótiān xiàwǔ qù gōngyuán fàng fēngzheng",
                "今天 早上 妈妈 做 了 一 锅 热 面条",
                "Jīntiān zǎoshang māma zuò le yì guō rè miàntiáo",
                "请问大爷，去火车站应该怎么走？"
            ),
            make_picture_choice(
                "u111_s1_p1_q7", "大爷", "dàye", "paman / kakek", "u111_s1_p1_o7",
                [
                    ("paman / kakek", "art_rel_uncle", True),
                    ("paspor", "art_tour_passport", False),
                    ("teh hangat", "art_food_tea", False),
                    ("kantor", "art_work_office", False),
                ]
            ),
            make_pinyin_keyboard("u111_s1_p1_q8", "大爷", "dàye", "paman / kakek", "daye"),
            make_sentence_builder(
                "u111_s1_p1_q9", "Susun kalimat berikut",
                "Bibi tetangga sangat ramah dan sering berbagi kue buatan rumah.",
                "邻居 大妈 很 热心 常 送 自制 点心",
                "Línjū dàmā hěn rèxīn cháng sòng zìzhì diǎnxin",
                "邻居大妈很热心，常送自制点心。"
            ),
            make_match_pairs(
                "u111_s1_p1_q10", "u111_s1_p1_m2",
                [
                    ("大妈", "dàmā", "ibu / bibi"),
                    ("大爷", "dàye", "paman / kakek"),
                    ("邻居", "línjū", "tetangga"),
                    ("点心", "diǎnxin", "kue / camilan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u111_s1_p2_q1", "儿女", "érnǚ", "putra dan putri", "u111_s1_p2_o1",
                [
                    ("putra dan putri", "art_child_girl", True),
                    ("kue manis", "art_food_cake", False),
                    ("berenang", "art_sport_swim", False),
                    ("hotel", "art_tour_hotel", False),
                ]
            ),
            make_sentence_builder(
                "u111_s1_p2_q2", "Susun kalimat berikut",
                "Orang tua selalu mendoakan kesehatan dan kebahagiaan putra-putri mereka.",
                "父母 总是 希望 儿女 健康 平安 幸福",
                "Fùmǔ zǒngshì xīwàng érnǚ jiànkāng píng'ān xìngfú",
                "父母总是希望儿女健康平安幸福。"
            ),
            make_match_pairs(
                "u111_s1_p2_q3", "u111_s1_p2_m1",
                [
                    ("儿女", "érnǚ", "putra dan putri"),
                    ("夫妇", "fūfù", "pasangan suami istri"),
                    ("幸福", "xìngfú", "bahagia"),
                    ("恩爱", "ēn'ài", "harmonis saling cinta"),
                ]
            ),
            make_pinyin_keyboard("u111_s1_p2_q4", "儿女", "érnǚ", "putra dan putri", "ernu"),
            make_sentence_builder(
                "u111_s1_p2_q5", "Apa yang Anda dengar?",
                "Pasangan suami istri muda itu baru saja pindah ke rumah baru.",
                "这对 年轻 夫妇 刚刚 搬 进 了 新家",
                "Zhèduì niánqīng fūfù gānggāng bān jìn le xīnjiā",
                "这对年轻夫妇刚刚搬进了新家。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s1_p2_q6", "Pasangan suami istri lansia itu sering berjalan bersama di taman.",
                "那 对 老 夫妇 经常 一起 在 公园 散步",
                "Nà duì lǎo fūfù jīngcháng yìqǐ zài gōngyuán sànbù",
                "明天 下午 大家 一起 去 超市 买 水果",
                "Míngtiān xiàwǔ dàjiā yìqǐ qù chāoshì mǎi shuǐguǒ",
                "昨天 晚上 天气 寒冷 外面 下 了 雪",
                "Zuótiān wǎnshang tiānqì hánlěng wàimiàn xià le xuě",
                "那对老夫妇经常一起在公园散步。"
            ),
            make_picture_choice(
                "u111_s1_p2_q7", "夫妇", "fūfù", "suami dan istri", "u111_s1_p2_o7",
                [
                    ("suami dan istri", "art_rel_couple", True),
                    ("tidur malam", "art_action_sleep", False),
                    ("roti pagi", "art_food_bread", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u111_s1_p2_q8", "夫妇", "fūfù", "suami dan istri", "fufu"),
            make_sentence_builder(
                "u111_s1_p2_q9", "Susun kalimat berikut",
                "Sebagai anak, kita patut berbakti dan merawat kedua orang tua.",
                "作为 儿女 我们 应该 孝顺 照顾 父母",
                "Zuòwéi érnǚ wǒmen yīnggāi xiàoshùn zhàogù fùmǔ",
                "作为儿女，我们应该孝顺照顾父母。"
            ),
            make_match_pairs(
                "u111_s1_p2_q10", "u111_s1_p2_m2",
                [
                    ("大妈", "dàmā", "bibi / ibu"),
                    ("大爷", "dàye", "paman / kakek"),
                    ("儿女", "érnǚ", "putra-putri"),
                    ("夫妇", "fūfù", "suami istri"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 2: 妇女, 婚礼, 老婆, 姥爷
    # =========================================================================
    2: {
        "p1": [
            make_picture_choice(
                "u111_s2_p1_q1", "妇女", "fùnǚ", "kaum wanita", "u111_s2_p1_o1",
                [
                    ("kaum wanita", "art_person_guru", True),
                    ("minum air", "art_action_drink", False),
                    ("kursi kayu", "art_fam_chair", False),
                    ("sepak bola", "art_sport_soccer", False),
                ]
            ),
            make_sentence_builder(
                "u111_s2_p1_q2", "Susun kalimat berikut",
                "Tanggal delapan Maret adalah Hari Perempuan Internasional.",
                "三月 八号 是 国际 妇女 节",
                "Sānyuè bāhào shì Guójì Fùnǚ Jié",
                "三月八号是国际妇女节。"
            ),
            make_match_pairs(
                "u111_s2_p1_q3", "u111_s2_p1_m1",
                [
                    ("妇女", "fùnǚ", "kaum wanita"),
                    ("婚礼", "hūnlǐ", "upacara pernikahan"),
                    ("浪漫", "làngmàn", "romantis"),
                    ("举行", "jǔxíng", "mengadakan"),
                ]
            ),
            make_pinyin_keyboard("u111_s2_p1_q4", "妇女", "fùnǚ", "kaum wanita", "funu"),
            make_sentence_builder(
                "u111_s2_p1_q5", "Apa yang Anda dengar?",
                "Upacara pernikahan mereka akan diadakan di taman minggu depan.",
                "他们 的 婚礼 将 于 下周 在 花园 举行",
                "Tāmen de hūnlǐ jiāng yú xiàzhōu zài huāyuán jǔxíng",
                "他们的婚礼将于下周在花园举行。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s2_p1_q6", "Suasana upacara pernikahan hari ini sangat romantis dan mengharukan.",
                "今天 的 婚礼 现场 既 浪漫 又 温馨",
                "Jīntiān de hūnlǐ xiànchǎng jì làngmàn yòu wēnxīn",
                "每 到 周末 她 都 去 游泳馆 练习 游泳",
                "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng",
                "今天 早上 天气 凉爽 适合 户外 跑步",
                "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù",
                "今天的婚礼现场既浪漫又温馨。"
            ),
            make_picture_choice(
                "u111_s2_p1_q7", "婚礼", "hūnlǐ", "upacara pernikahan", "u111_s2_p1_o7",
                [
                    ("upacara pernikahan", "art_rel_wedding", True),
                    ("hujan salju", "art_weather_snow", False),
                    ("taksi", "art_trans_taxi", False),
                    ("meja makan", "art_fam_table", False),
                ]
            ),
            make_pinyin_keyboard("u111_s2_p1_q8", "婚礼", "hūnlǐ", "upacara pernikahan", "hunli"),
            make_sentence_builder(
                "u111_s2_p1_q9", "Susun kalimat berikut",
                "Masyarakat modern sangat menghargai peran penting kaum wanita.",
                "现代 社会 非常 尊重 广大 妇女 权益",
                "Xiàndài shèhuì fēicháng zūnzhòng guǎngdà fùnǚ quányì",
                "现代社会非常尊重广大妇女权益。"
            ),
            make_match_pairs(
                "u111_s2_p1_q10", "u111_s2_p1_m2",
                [
                    ("妇女", "fùnǚ", "perempuan / wanita"),
                    ("婚礼", "hūnlǐ", "resepsi pernikahan"),
                    ("温馨", "wēnxīn", "hangat nyaman"),
                    ("尊重", "zūnzhòng", "menghormati"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u111_s2_p2_q1", "老婆", "lǎopo", "istri", "u111_s2_p2_o1",
                [
                    ("istri", "art_fam_home", True),
                    ("stasiun kereta", "art_trans_train_station", False),
                    ("nasi putih", "art_food_rice", False),
                    ("jaket", "art_cloth_coat", False),
                ]
            ),
            make_sentence_builder(
                "u111_s2_p2_q2", "Susun kalimat berikut",
                "Masakan rumah buatan istrinya sangat lezat dan disukai keluarga.",
                "他 老婆 做 的 家常菜 非常 美味",
                "Tā lǎopo zuò de jiāchángcài fēicháng měiwèi",
                "他老婆做的家常菜非常美味。"
            ),
            make_match_pairs(
                "u111_s2_p2_q3", "u111_s2_p2_m1",
                [
                    ("老婆", "lǎopo", "istri"),
                    ("姥爷", "lǎoye", "kakek (pihak ibu)"),
                    ("美味", "měiwèi", "lezat"),
                    ("书法", "shūfǎ", "kaligrafi"),
                ]
            ),
            make_pinyin_keyboard("u111_s2_p2_q4", "老婆", "lǎopo", "istri", "laopo"),
            make_sentence_builder(
                "u111_s2_p2_q5", "Apa yang Anda dengar?",
                "Kakek dari pihak ibu sangat pandai menulis kaligrafi Tiongkok.",
                "我 姥爷 写 的 毛笔 书法 特别 漂亮",
                "Wǒ lǎoye xiě de máobǐ shūfǎ tèbié piàoliang",
                "我姥爷写的毛笔书法特别漂亮。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s2_p2_q6", "Liburan musim panas saya akan menginap di rumah kakek di desa.",
                "暑假 我 要 去 乡下 姥爷 家 住 几 天",
                "Shǔjià wǒ yào qù xiāngxià lǎoye jiā zhù jǐ tiān",
                "春天 的 花园 里 开 满 了 红色 玫瑰",
                "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui",
                "明天 下午 我们 打算 去 超市 买 牛奶",
                "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi",
                "暑假我要去乡下姥爷家住几天。"
            ),
            make_picture_choice(
                "u111_s2_p2_q7", "姥爷", "lǎoye", "kakek (pihak ibu)", "u111_s2_p2_o7",
                [
                    ("kakek (pihak ibu)", "art_fam_grandfather", True),
                    ("burung berkicau", "art_nature_bird", False),
                    ("berenang", "art_sport_swim", False),
                    ("kamar tidur", "art_fam_room", False),
                ]
            ),
            make_pinyin_keyboard("u111_s2_p2_q8", "姥爷", "lǎoye", "kakek (pihak ibu)", "laoye"),
            make_sentence_builder(
                "u111_s2_p2_q9", "Susun kalimat berikut",
                "Ia membelikan seikat bunga segar untuk ulang tahun istrinya.",
                "他 给 老婆 买 了 一 束 鲜花 庆生",
                "Tā gěi lǎopo mǎi le yí shù xiānhuā qìngshēng",
                "他给老婆买了一束鲜花庆生。"
            ),
            make_match_pairs(
                "u111_s2_p2_q10", "u111_s2_p2_m2",
                [
                    ("妇女", "fùnǚ", "kaum wanita"),
                    ("婚礼", "hūnlǐ", "pernikahan"),
                    ("老婆", "lǎopo", "istri"),
                    ("姥爷", "lǎoye", "kakek"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 3: 离婚, 恋爱, 女子, 配
    # =========================================================================
    3: {
        "p1": [
            make_picture_choice(
                "u111_s3_p1_q1", "离婚", "líhūn", "bercerai / berpisah", "u111_s3_p1_o1",
                [
                    ("bercerai / berpisah", "art_person_single", True),
                    ("kemeja", "art_cloth_shirt", False),
                    ("jam tangan", "art_acc_wristwatch", False),
                    ("restoran", "art_food_restaurant", False),
                ]
            ),
            make_sentence_builder(
                "u111_s3_p1_q2", "Susun kalimat berikut",
                "Setelah bercerai mereka tetap sepakat menjaga anak dengan baik.",
                "离婚 后 他们 依然 共同 照顾 好 孩子",
                "Líhūn hòu tāmen yīrán gòngtóng zhàogù hǎo háizi",
                "离婚后，他们依然共同照顾好孩子。"
            ),
            make_match_pairs(
                "u111_s3_p1_q3", "u111_s3_p1_m1",
                [
                    ("离婚", "líhūn", "bercerai"),
                    ("恋爱", "liàn'ài", "jatuh cinta / pacaran"),
                    ("理解", "lǐjiě", "saling memahami"),
                    ("甜蜜", "tiánmì", "manis mesra"),
                ]
            ),
            make_pinyin_keyboard("u111_s3_p1_q4", "离婚", "líhūn", "bercerai", "lihun"),
            make_sentence_builder(
                "u111_s3_p1_q5", "Apa yang Anda dengar?",
                "Mereka berdua mulai berpacaran sejak masih kuliah di kampus.",
                "他们 俩 从 大学 时期 就 开始 恋爱 了",
                "Tāmen liǎ cóng dàxué shíqī jiù kāishǐ liàn'ài le",
                "他们俩从大学时期就开始恋爱了。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s3_p1_q6", "Dalam hubungan asmara, saling percaya dan pengertian sangat penting.",
                "恋爱 中 互相 信任 与 理解 非常 重要",
                "Liàn'ài zhōng hùxiāng xìnrèn yǔ lǐjiě fēicháng zhòngyào",
                "昨天 下午 我们 一起 去 电影院 看 电影",
                "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng",
                "今天 晚上 天气 晴朗 适合 在 户外 散步",
                "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù",
                "恋爱中，互相信任与理解非常重要。"
            ),
            make_picture_choice(
                "u111_s3_p1_q7", "恋爱", "liàn'ài", "jatuh cinta / romansa", "u111_s3_p1_o7",
                [
                    ("jatuh cinta / romansa", "art_nature_flower", True),
                    ("rok panjang", "art_cloth_skirt", False),
                    ("bandara", "art_tour_airport", False),
                    ("mi kuah", "art_food_noodles", False),
                ]
            ),
            make_pinyin_keyboard("u111_s3_p1_q8", "恋爱", "liàn'ài", "jatuh cinta / pacaran", "lianai"),
            make_sentence_builder(
                "u111_s3_p1_q9", "Susun kalimat berikut",
                "Komunikasi yang sabar membantu pasangan menghindari perceraian.",
                "耐心 沟通 有助于 夫妻 避免 走向 离婚",
                "Nàixīn gōutōng yǒuzhùyú fūqī bìmiǎn zǒuxiàng líhūn",
                "耐心沟通有助于夫妻避免走向离婚。"
            ),
            make_match_pairs(
                "u111_s3_p1_q10", "u111_s3_p1_m2",
                [
                    ("离婚", "líhūn", "perceraian"),
                    ("恋爱", "liàn'ài", "berpacaran"),
                    ("夫妻", "fūqī", "suami istri"),
                    ("信任", "xìnrèn", "kepercayaan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u111_s3_p2_q1", "女子", "nǚzǐ", "wanita / putri", "u111_s3_p2_o1",
                [
                    ("wanita / putri", "art_sport_swim", True),
                    ("buku catatan", "art_edu_notebook", False),
                    ("mandi", "art_clean_bath", False),
                    ("mobil", "art_trans_car", False),
                ]
            ),
            make_sentence_builder(
                "u111_s3_p2_q2", "Susun kalimat berikut",
                "Tim renang putri berhasil memecahkan rekor nasional hari ini.",
                "女子 游泳队 今天 打破 了 全国 纪录",
                "Nǚzǐ yóuyǒngduì jīntiān dǎpò le quánguó jìlù",
                "女子游泳队今天打破了全国纪录。"
            ),
            make_match_pairs(
                "u111_s3_p2_q3", "u111_s3_p2_m1",
                [
                    ("女子", "nǚzǐ", "wanita / putri"),
                    ("配", "pèi", "serasi / cocok"),
                    ("纪录", "jìlù", "rekor"),
                    ("颜色", "yánsè", "warna"),
                ]
            ),
            make_pinyin_keyboard("u111_s3_p2_q4", "女子", "nǚzǐ", "wanita / putri", "nuzi"),
            make_sentence_builder(
                "u111_s3_p2_q5", "Apa yang Anda dengar?",
                "Kemeja putih ini sangat serasi dipadukan dengan celana biru.",
                "这 件 白 衬衫 配 蓝 裤子 非常 好看",
                "Zhè jiàn bái chènshān pèi lán kùzi fēicháng hǎokàn",
                "这件白衬衫配蓝裤子非常好看。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s3_p2_q6", "Atlet putri muda ini memenangkan medali emas pertandingan lari.",
                "这位 年轻 女子 运动员 赢得 了 跑步 金牌",
                "Zhèwèi niánqīng nǚzǐ yùndòngyuán yíngdé le pǎobù jīnpái",
                "昨天 晚上 我们 在 书店 买了 三 本 书",
                "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū",
                "明天 上午 火车 准时 到达 北京 南站",
                "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn",
                "这位年轻女子运动员赢得了跑步金牌。"
            ),
            make_picture_choice(
                "u111_s3_p2_q7", "配", "pèi", "paduan serasi", "u111_s3_p2_o7",
                [
                    ("paduan serasi", "art_cloth_shirt", True),
                    ("uang yuan", "art_yuan_currency", False),
                    ("tiket pesawat", "art_tour_flight_ticket", False),
                    ("apotek", "art_med_pharmacy", False),
                ]
            ),
            make_pinyin_keyboard("u111_s3_p2_q8", "配", "pèi", "serasi / mencocokkan", "pei"),
            make_sentence_builder(
                "u111_s3_p2_q9", "Susun kalimat berikut",
                "Ia baru saja membuat sepasang kacamata baru di optik.",
                "他 昨天 在 眼镜店 配 了 一 副 新 眼镜",
                "Tā zuótiān zài yǎnjìngdiàn pèi le yí fù xīn yǎnjìng",
                "他昨天在眼镜店配了一副新眼镜。"
            ),
            make_match_pairs(
                "u111_s3_p2_q10", "u111_s3_p2_m2",
                [
                    ("离婚", "líhūn", "bercerai"),
                    ("恋爱", "liàn'ài", "pacaran"),
                    ("女子", "nǚzǐ", "wanita / putri"),
                    ("配", "pèi", "cocok / serasi"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 4: 配送, 亲爱, 亲情, 热爱
    # =========================================================================
    4: {
        "p1": [
            make_picture_choice(
                "u111_s4_p1_q1", "配送", "pèisòng", "pengiriman barang", "u111_s4_p1_o1",
                [
                    ("pengiriman barang", "art_trans_car", True),
                    ("payung", "art_cloth_umbrella", False),
                    ("cangkir", "art_food_cup", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_sentence_builder(
                "u111_s4_p1_q2", "Susun kalimat berikut",
                "Supermarket ini menyediakan layanan pengiriman cepat sampai ke rumah.",
                "这家 超市 提供 快速 上门 配送 服务",
                "Zhèjiā chāoshì tígōng kuàisù shàngmén pèisòng fúwù",
                "这家超市提供快速上门配送服务。"
            ),
            make_match_pairs(
                "u111_s4_p1_q3", "u111_s4_p1_m1",
                [
                    ("配送", "pèisòng", "pengiriman / antar"),
                    ("亲爱", "qīn'ài", "tersayang / terkasih"),
                    ("服务", "fúwù", "layanan"),
                    ("书信", "shūxìn", "surat"),
                ]
            ),
            make_pinyin_keyboard("u111_s4_p1_q4", "配送", "pèisòng", "pengiriman", "peisong"),
            make_sentence_builder(
                "u111_s4_p1_q5", "Apa yang Anda dengar?",
                "Ayah dan ibu tersayang, terima kasih selalu mendukung impianku.",
                "亲爱 的 爸爸 妈妈 谢谢 你们 支持 我",
                "Qīn'ài de bàba māma xièxie nǐmen zhīchí wǒ",
                "亲爱的爸爸妈妈，谢谢你们支持我。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s4_p1_q6", "Makanan hangat yang dipesan telah selesai diantar kurir tepat waktu.",
                "订单 上 的 热饭 已经 按时 配送 到家",
                "Dìngdān shang de rèfàn yǐjīng ànshí pèisòng dàojiā",
                "因为 天气 非常 晴朗 大家 决定 去 爬山",
                "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān",
                "每天 早上 爷爷 都 在 公园 里 练 太极",
                "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí",
                "订单上的热饭已经按时配送到家。"
            ),
            make_picture_choice(
                "u111_s4_p1_q7", "亲爱", "qīn'ài", "tersayang / terkasih", "u111_s4_p1_o7",
                [
                    ("tersayang / terkasih", "art_rel_care", True),
                    ("melukis", "art_hobby_painting", False),
                    ("cuaca panas", "art_weather_hot", False),
                    ("pensil", "art_edu_pen_pencil", False),
                ]
            ),
            make_pinyin_keyboard("u111_s4_p1_q8", "亲爱", "qīn'ài", "tersayang / terkasih", "qinai"),
            make_sentence_builder(
                "u111_s4_p1_q9", "Susun kalimat berikut",
                "Teman-teman terkasih, selamat datang di acara perayaan malam ini.",
                "亲爱 的 朋友们 欢迎 来到 今晚 晚会",
                "Qīn'ài de péngyoumen huānyíng láidào jīnwǎn wǎnhuì",
                "亲爱的朋友们，欢迎来到今晚的晚会。"
            ),
            make_match_pairs(
                "u111_s4_p1_q10", "u111_s4_p1_m2",
                [
                    ("配送", "pèisòng", "antar / distribusi"),
                    ("亲爱", "qīn'ài", "terkasih"),
                    ("按时", "ànshí", "tepat waktu"),
                    ("晚会", "wǎnhuì", "acara malam"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u111_s4_p2_q1", "亲情", "qīnqíng", "kasih sayang keluarga", "u111_s4_p2_o1",
                [
                    ("kasih sayang keluarga", "art_fam_father", True),
                    ("tas jinjing", "art_cloth_bag", False),
                    ("kalender", "art_calendar_clock", False),
                    ("hujan deras", "art_weather_rain", False),
                ]
            ),
            make_sentence_builder(
                "u111_s4_p2_q2", "Susun kalimat berikut",
                "Kasih sayang keluarga adalah pelabuhan terhangat sepanjang hidup kita.",
                "亲情 是 我们 人生 中 最 温暖 的 港湾",
                "Qīnqíng shì wǒmen rénshēng zhōng zuì wēnnuǎn de gǎngwān",
                "亲情是我们人生中最温暖的港湾。"
            ),
            make_match_pairs(
                "u111_s4_p2_q3", "u111_s4_p2_m1",
                [
                    ("亲情", "qīnqíng", "kasih keluarga"),
                    ("热爱", "rè'ài", "mencintai mendalam"),
                    ("生活", "shēnghuó", "kehidupan"),
                    ("珍贵", "zhēnguì", "berharga"),
                ]
            ),
            make_pinyin_keyboard("u111_s4_p2_q4", "亲情", "qīnqíng", "kasih sayang keluarga", "qinqing"),
            make_sentence_builder(
                "u111_s4_p2_q5", "Apa yang Anda dengar?",
                "Ia sangat mencintai musik dan berlatih piano setiap hari.",
                "她 非常 热爱 音乐 每天 坚持 练 钢琴",
                "Tā fēicháng rè'ài yīnyuè měitiān jiānchí liàn gāngqín",
                "她非常热爱音乐，每天坚持练钢琴。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s4_p2_q6", "Hanya orang yang mencintai kehidupan yang dapat menemukan keindahan sehari-hari.",
                "只有 热爱 生活 的 人 才能 发现 美好",
                "Zhǐyǒu rè'ài shēnghuó de rén cáinéng fāxiàn měihǎo",
                "今天 下午 同学们 在 操场 打 篮球",
                "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú",
                "这个 周末 全家 人 打算 去 海边 度假",
                "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià",
                "只有热爱生活的人，才能发现美好。"
            ),
            make_picture_choice(
                "u111_s4_p2_q7", "热爱", "rè'ài", "mencintai sepenuh hati", "u111_s4_p2_o7",
                [
                    ("mencintai sepenuh hati", "art_digi_music_sing", True),
                    ("ujian sekolah", "art_edu_exam_test", False),
                    ("sekolah", "art_edu_school", False),
                    ("dokter", "art_person_dokter", False),
                ]
            ),
            make_pinyin_keyboard("u111_s4_p2_q8", "热爱", "rè'ài", "mencintai mendalam", "reai"),
            make_sentence_builder(
                "u111_s4_p2_q9", "Susun kalimat berikut",
                "Film hangat ini menceritakan kisah kasih sayang keluarga yang mengharukan.",
                "这部 电影 讲述 了 一 段 感人 的 亲情",
                "Zhèbù diànyǐng jiǎngshù le yí duàn gǎnrén de qīnqíng",
                "这部电影讲述了一段感人的亲情。"
            ),
            make_match_pairs(
                "u111_s4_p2_q10", "u111_s4_p2_m2",
                [
                    ("配送", "pèisòng", "pengiriman"),
                    ("亲爱", "qīn'ài", "tersayang"),
                    ("亲情", "qīnqíng", "kasih keluarga"),
                    ("热爱", "rè'ài", "cinta mendalam"),
                ]
            ),
        ],
    },

    # =========================================================================
    # STAGE 5: 失恋, 邮票, 子女, 字母
    # =========================================================================
    5: {
        "p1": [
            make_picture_choice(
                "u111_s5_p1_q1", "失恋", "shīliàn", "patah hati / sedih", "u111_s5_p1_o1",
                [
                    ("patah hati / sedih", "art_med_headache", True),
                    ("olahraga gym", "art_sport_fitness", False),
                    ("cuaca hujan", "art_weather_rain", False),
                    ("buku Mandarin", "art_edu_book_chinese", False),
                ]
            ),
            make_sentence_builder(
                "u111_s5_p1_q2", "Susun kalimat berikut",
                "Saat sahabat sedang patah hati, kita harus sabar menghiburnya.",
                "朋友 失恋 的 时候 我们 要 耐心 安慰",
                "Péngyou shīliàn de shíhou wǒmen yào nàixīn ānwèi",
                "朋友失恋的时候，我们要耐心安慰。"
            ),
            make_match_pairs(
                "u111_s5_p1_q3", "u111_s5_p1_m1",
                [
                    ("失恋", "shīliàn", "patah hati"),
                    ("邮票", "yóupiào", "perangko"),
                    ("收藏", "shōucáng", "mengoleksi"),
                    ("安慰", "ānwèi", "menghibur"),
                ]
            ),
            make_pinyin_keyboard("u111_s5_p1_q4", "失恋", "shīliàn", "patah hati", "shilian"),
            make_sentence_builder(
                "u111_s5_p1_q5", "Apa yang Anda dengar?",
                "Kakek suka mengoleksi perangko peringatan dari berbagai negara.",
                "爷爷 喜欢 收藏 世界 各国 的 纪念 邮票",
                "Yéye xǐhuan shōucáng shìjiè gèguó de jìniàn yóupiào",
                "爷爷喜欢收藏世界各国的纪念邮票。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s5_p1_q6", "Jangan lupa menempelkan perangko sebelum mengirim kartu pos ini.",
                "寄 明信片 之前 别 忘了 贴 上 邮票",
                "Jì míngxìnpiàn zhīqián bié wàngle tiē shang yóupiào",
                "昨天 晚上 我们 在 餐厅 吃了 牛肉面",
                "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn",
                "明天 早上 请 提前 十分钟 到达 车站",
                "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn",
                "寄明信片之前，别忘了贴上邮票。"
            ),
            make_picture_choice(
                "u111_s5_p1_q7", "邮票", "yóupiào", "perangko / surat pos", "u111_s5_p1_o7",
                [
                    ("perangko / surat pos", "art_tour_passport", True),
                    ("makan siang", "art_action_eat", False),
                    ("jam dinding", "art_time_clock", False),
                    ("kereta api", "art_trans_train", False),
                ]
            ),
            make_pinyin_keyboard("u111_s5_p1_q8", "邮票", "yóupiào", "perangko", "youpiao"),
            make_sentence_builder(
                "u111_s5_p1_q9", "Susun kalimat berikut",
                "Waktu akan perlahan menyembuhkan kesedihan akibat patah hati.",
                "时间 会 慢慢 治愈 失恋 带来 的 难过",
                "Shíjiān huì mànmàn zhìyù shīliàn dàilái de nánguò",
                "时间会慢慢治愈失恋带来的难过。"
            ),
            make_match_pairs(
                "u111_s5_p1_q10", "u111_s5_p1_m2",
                [
                    ("失恋", "shīliàn", "putus cinta"),
                    ("邮票", "yóupiào", "perangko"),
                    ("明信片", "míngxìnpiàn", "kartu pos"),
                    ("治愈", "zhìyù", "menyembuhkan"),
                ]
            ),
        ],
        "p2": [
            make_picture_choice(
                "u111_s5_p2_q1", "子女", "zǐnǚ", "putra-putri / anak", "u111_s5_p2_o1",
                [
                    ("putra-putri / anak", "art_child_boy", True),
                    ("kereta cepat", "art_trans_train", False),
                    ("guru", "art_person_guru", False),
                    ("cuaca cerah", "art_weather_sunny", False),
                ]
            ),
            make_sentence_builder(
                "u111_s5_p2_q2", "Susun kalimat berikut",
                "Pendidikan yang baik sangat penting bagi pertumbuhan putra-putri kita.",
                "家庭 教育 对 子女 的 成长 非常 重要",
                "Jiātíng jiàoyù duì zǐnǚ de chéngzhǎng fēicháng zhòngyào",
                "家庭教育对子女的成长非常重要。"
            ),
            make_match_pairs(
                "u111_s5_p2_q3", "u111_s5_p2_m1",
                [
                    ("子女", "zǐnǚ", "putra-putri"),
                    ("字母", "zìmǔ", "huruf alfabet"),
                    ("成长", "chéngzhǎng", "tumbuh berkembang"),
                    ("拼音", "pīnyīn", "pinyin"),
                ]
            ),
            make_pinyin_keyboard("u111_s5_p2_q4", "子女", "zǐnǚ", "putra-putri", "zinu"),
            make_sentence_builder(
                "u111_s5_p2_q5", "Apa yang Anda dengar?",
                "Pinyin bahasa Mandarin ditulis menggunakan huruf alfabet Latin.",
                "汉语 拼音 是 用 拉丁 字母 拼写 的",
                "Hànyǔ pīnyīn shì yòng Lādīng zìmǔ pīnxiě de",
                "汉语拼音是用拉丁字母拼写的。",
                is_listening=True
            ),
            make_sentence_choice(
                "u111_s5_p2_q6", "Tolong susun daftar nama ini berdasarkan urutan huruf alfabet.",
                "请 按照 字母 顺序 排列 这 份 名单",
                "Qǐng ànzhào zìmǔ shùnxù páiliè zhè fèn míngdān",
                "公园 里面 的 小鸟 在 树枝 上 唱歌",
                "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē",
                "明天 早上 我们 一起 去 图书馆 复习",
                "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí",
                "请按照字母顺序排列这份名单。"
            ),
            make_picture_choice(
                "u111_s5_p2_q7", "字母", "zìmǔ", "huruf alfabet", "u111_s5_p2_o7",
                [
                    ("huruf alfabet", "art_edu_notebook", True),
                    ("perjalanan wisata", "art_tour_travel", False),
                    ("istirahat", "art_med_bed_rest", False),
                    ("menghormat", "art_etq_bow", False),
                ]
            ),
            make_pinyin_keyboard("u111_s5_p2_q8", "字母", "zìmǔ", "huruf alfabet", "zimu"),
            make_sentence_builder(
                "u111_s5_p2_q9", "Susun kalimat berikut",
                "Setiap akhir pekan, putra-putrinya pulang mengunjungi rumah orang tua.",
                "每逢 周末 子女 们 都会 回家 陪伴 老人",
                "Měiféng zhōumò zǐnǚ men dōuhuì huíjiā péibàn lǎorén",
                "每逢周末，子女们都会回家陪伴老人。"
            ),
            make_match_pairs(
                "u111_s5_p2_q10", "u111_s5_p2_m2",
                [
                    ("失恋", "shīliàn", "patah hati"),
                    ("邮票", "yóupiào", "perangko"),
                    ("子女", "zǐnǚ", "putra-putri"),
                    ("字母", "zìmǔ", "huruf alfabet"),
                ]
            ),
        ],
    },
}


def main():
    base_dir = os.path.dirname(os.path.abspath(__file__))
    repo_dir = os.path.join(
        os.path.dirname(base_dir),
        "app/src/main/java/com/example/chineselearning/data/repository"
    )

    for stage_num, parts in stages.items():
        p1_list = ",\n\n".join(parts["p1"])
        p2_list = ",\n\n".join(parts["p2"])
        content = f"""package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 111 (NEW HSK 5) - STAGE {stage_num}: Percintaan, Pernikahan & Dinamika Keluarga
// =========================================================================

val bab111Stage{stage_num}Part1Exercises = listOf(
{p1_list}
)

val bab111Stage{stage_num}Part2Exercises = listOf(
{p2_list}
)
"""
        out_path = os.path.join(repo_dir, f"Bab111Stage{stage_num}Data.kt")
        with open(out_path, "w", encoding="utf-8") as f:
            f.write(content)
        print(f"Generated {out_path}")


if __name__ == "__main__":
    main()
