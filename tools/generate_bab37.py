#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 37 Kotlin Data Files (Stage 1 to Stage 5)
Follows docs/EXERCISE_CONTRACT.md strictly:
- Rule 10: Listening exercises must have illustrationRes = 0
- Rule 13: Zero emoji (""), zero generic placeholders
- Rule 14: Use 2D cartoon expressive illustrations (art_*) and semantic icons
- Exact 1-to-1 token symmetry between targetHanzi and targetPinyin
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

def check_tokens(h, p):
    h_tokens = [t for t in h.split() if t.strip()]
    p_tokens = [t for t in p.split() if t.strip()]
    assert len(h_tokens) == len(p_tokens), f"Token mismatch: '{h}' ({len(h_tokens)}) vs '{p}' ({len(p_tokens)})"

stages = {}

# =========================================================================
# STAGE 1: Empat Penjuru Utama Timur & Barat (东, 东方, 西, 西方)
# =========================================================================
k1_p1_q4 = make_keys("dong")
k1_p1_q8 = make_keys("dongfang")
k1_p2_q4 = make_keys("xi")
k1_p2_q8 = make_keys("xifang")

check_tokens("太阳 每天 早晨 从 东方 升起 。", "Tàiyáng měitiān zǎochen cóng dōngfāng shēngqǐ .")
check_tokens("中国 位于 亚洲 的 东方 。", "Zhōngguó wèiyú Yàzhōu de dōngfāng .")
check_tokens("我们 学校 的 大门 朝 东 。", "Wǒmen xuéxiào de dàmén cháo dōng .")
check_tokens("我们 医院 的 大门 朝 西 。", "Wǒmen yīyuàn de dàmén cháo xī .")
check_tokens("他们 公司 的 正门 朝 南 。", "Tāmen gōngsī de zhèngmén cháo nán .")
check_tokens("那 家 书店 在 车站 东 边 。", "Nà jiā shūdiàn zài chēzhàn dōng bian .")

check_tokens("太阳 傍晚 从 西方 慢慢 落下 。", "Tàiyáng bàngwǎn cóng xīfāng mànmàn luòxià .")
check_tokens("很多 学生 对 西方 文化 感兴趣 。", "Hěnduō xuésheng duì xīfāng wénhuà gǎnxìngqù .")
check_tokens("医院 在 小区 的 西 边 。", "Yīyuàn zài xiǎoqū de xī bian .")
check_tokens("学校 在 公园 的 东 边 。", "Xuéxiào zài gōngyuán de dōng bian .")
check_tokens("书店 在 超市 的 北 边 。", "Shūdiàn zài chāoshì de běi bian .")
check_tokens("前面 的 西餐 馆 非常 有名 。", "Qiánmiàn de xīcān guǎn fēicháng yǒumíng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (东 -> timur)
    Exercise(
        id = "u37_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_opt1", "timur", "", R.drawable.ic_pos_right, true),
            PictureOption("u37_s1_p1_opt2", "barat", "", R.drawable.ic_pos_left, false),
            PictureOption("u37_s1_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s1_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Matahari terbit dari timur.)
    Exercise(
        id = "u37_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari setiap pagi terbit dari arah timur.",
        targetHanzi = "太阳 每天 早晨 从 东方 升起 。",
        targetPinyin = "Tàiyáng měitiān zǎochen cóng dōngfāng shēngqǐ .",
        wordChips = listOf("太阳:tàiyáng", "每天:měitiān", "早晨:zǎochen", "从:cóng", "东方:dōngfāng", "升起:shēngqǐ", "。:."),
        correctAnswer = "太阳,每天,早晨,从,东方,升起,。",
        audioToSpeak = "太阳每天早晨准时从东方升起。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Timur & Kawasan Timur)
    Exercise(
        id = "u37_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p1_m1", "东", "dōng", "timur"),
            MatchPairItem("u37_s1_p1_m2", "东方", "dōngfāng", "arah timur"),
            MatchPairItem("u37_s1_p1_m3", "太阳", "tàiyáng", "matahari"),
            MatchPairItem("u37_s1_p1_m4", "亚洲", "Yàzhōu", "Asia")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (timur -> dōng)
    Exercise(
        id = "u37_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timur",
        sentenceWithBlank = "东 (________)",
        targetHanzi = "东",
        targetPinyin = "dōng",
        correctAnswer = "dong",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "东"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiongkok terletak di bagian timur Asia.",
        targetHanzi = "中国 位于 亚洲 的 东方 。",
        targetPinyin = "Zhōngguó wèiyú Yàzhōu de dōngfāng .",
        wordChips = listOf("中国:Zhōngguó", "位于:wèiyú", "亚洲:Yàzhōu", "的:de", "东方:dōngfāng", "。:."),
        correctAnswer = "中国,位于,亚洲,的,东方,。",
        illustrationRes = 0,
        audioToSpeak = "中国位于亚洲的东方。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 学校 的 大门 朝 东 。",
        targetPinyin = "Wǒmen xuéxiào de dàmén cháo dōng .",
        targetTranslation = "Pintu gerbang sekolah kami menghadap ke timur.",
        correctAnswer = "Wǒmen xuéxiào de dàmén cháo dōng .\\n我们 学校 的 大门 朝 东 。",
        options = listOf(
            "Wǒmen xuéxiào de dàmén cháo dōng .\\n我们 学校 的 大门 朝 东 。",
            "Wǒmen yīyuàn de dàmén cháo xī .\\n我们 医院 的 大门 朝 西 。",
            "Tāmen gōngsī de zhèngmén cháo nán .\\n他们 公司 的 正门 朝 南 。"
        ),
        audioToSpeak = "我们学校的大门朝东。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (东方 -> arah timur)
    Exercise(
        id = "u37_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_opt7_1", "arah timur", "", R.drawable.ic_pos_right, true),
            PictureOption("u37_s1_p1_opt7_2", "barat", "", R.drawable.ic_pos_left, false),
            PictureOption("u37_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (arah timur -> dōngfāng)
    Exercise(
        id = "u37_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah timur",
        sentenceWithBlank = "东方 (________)",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        correctAnswer = "dongfang",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "东方"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Toko buku itu ada di timur stasiun.)
    Exercise(
        id = "u37_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko buku itu berada di sebelah timur stasiun.",
        targetHanzi = "那 家 书店 在 车站 东 边 。",
        targetPinyin = "Nà jiā shūdiàn zài chēzhàn dōng bian .",
        wordChips = listOf("那:nà", "家:jiā", "书店:shūdiàn", "在:zài", "车站:chēzhàn", "东:dōng", "边:bian", "。:."),
        correctAnswer = "那,家,书店,在,车站,东,边,。",
        audioToSpeak = "那家书店在车站东边。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Timur & Kawasan Timur)
    Exercise(
        id = "u37_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p1_m10_1", "东", "dōng", "timur"),
            MatchPairItem("u37_s1_p1_m2", "东方", "dōngfāng", "arah timur"),
            MatchPairItem("u37_s1_p1_m3", "车站", "chēzhàn", "stasiun"),
            MatchPairItem("u37_s1_p1_m4", "大门", "dàmén", "pintu gerbang")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (西 -> barat)
    Exercise(
        id = "u37_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西",
        targetPinyin = "xī",
        targetTranslation = "barat",
        correctAnswer = "barat",
        audioToSpeak = "西",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_opt1", "barat", "", R.drawable.ic_pos_left, true),
            PictureOption("u37_s1_p2_opt2", "timur", "", R.drawable.ic_pos_right, false),
            PictureOption("u37_s1_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s1_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Matahari terbenam di barat.)
    Exercise(
        id = "u37_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari saat petang perlahan terbenam di barat.",
        targetHanzi = "太阳 傍晚 从 西方 慢慢 落下 。",
        targetPinyin = "Tàiyáng bàngwǎn cóng xīfāng mànmàn luòxià .",
        wordChips = listOf("太阳:tàiyáng", "傍晚:bàngwǎn", "从:cóng", "西方:xīfāng", "慢慢:mànmàn", "落下:luòxià", "。:."),
        correctAnswer = "太阳,傍晚,从,西方,慢慢,落下,。",
        audioToSpeak = "太阳到了傍晚从西方缓缓落下。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Barat & Negeri Barat)
    Exercise(
        id = "u37_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p2_m1", "西", "xī", "barat"),
            MatchPairItem("u37_s1_p2_m2", "西方", "xīfāng", "arah barat"),
            MatchPairItem("u37_s1_p2_m3", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u37_s1_p2_m4", "傍晚", "bàngwǎn", "petang hari")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (barat -> xī)
    Exercise(
        id = "u37_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat",
        sentenceWithBlank = "西 (________)",
        targetHanzi = "西",
        targetPinyin = "xī",
        correctAnswer = "xi",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "西"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak murid tertarik pada budaya barat.",
        targetHanzi = "很多 学生 对 西方 文化 感兴趣 。",
        targetPinyin = "Hěnduō xuésheng duì xīfāng wénhuà gǎnxìngqù .",
        wordChips = listOf("很多:hěnduō", "学生:xuésheng", "对:duì", "西方:xīfāng", "文化:wénhuà", "感兴趣:gǎnxìngqù", "。:."),
        correctAnswer = "很多,学生,对,西方,文化,感兴趣,。",
        illustrationRes = 0,
        audioToSpeak = "很多中国学生对西方艺术文化很感兴趣。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 在 小区 的 西 边 。",
        targetPinyin = "Yīyuàn zài xiǎoqū de xī bian .",
        targetTranslation = "Rumah sakit berada di sebelah barat kompleks.",
        correctAnswer = "Yīyuàn zài xiǎoqū de xī bian .\\n医院 在 小区 的 西 边 。",
        options = listOf(
            "Yīyuàn zài xiǎoqū de xī bian .\\n医院 在 小区 的 西 边 。",
            "Xuéxiào zài gōngyuán de dōng bian .\\n学校 在 公园 的 东 边 。",
            "Shūdiàn zài chāoshì de běi bian .\\n书店 在 超市 的 北 边 。"
        ),
        audioToSpeak = "医院在小区的西边。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (西方 -> arah barat)
    Exercise(
        id = "u37_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        targetTranslation = "arah barat",
        correctAnswer = "arah barat",
        audioToSpeak = "西方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_opt7_1", "arah barat", "", R.drawable.ic_pos_left, true),
            PictureOption("u37_s1_p2_opt7_2", "timur", "", R.drawable.ic_pos_right, false),
            PictureOption("u37_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s1_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (arah barat -> xīfāng)
    Exercise(
        id = "u37_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah barat",
        sentenceWithBlank = "西方 (________)",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        correctAnswer = "xifang",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "西方"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Restoran barat di depan sangat terkenal.)
    Exercise(
        id = "u37_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran barat di depan sana sangat terkenal.",
        targetHanzi = "前面 的 西餐 馆 非常 有名 。",
        targetPinyin = "Qiánmiàn de xīcān guǎn fēicháng yǒumíng .",
        wordChips = listOf("前面:qiánmiàn", "的:de", "西餐:xīcān", "馆:guǎn", "非常:fēicháng", "有名:yǒumíng", "。:."),
        correctAnswer = "前面,的,西餐,馆,非常,有名,。",
        audioToSpeak = "前面的西餐馆非常有名。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Barat & Negeri Barat)
    Exercise(
        id = "u37_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p2_m10_1", "西", "xī", "barat"),
            MatchPairItem("u37_s1_p2_m10_2", "西方", "xīfāng", "arah barat"),
            MatchPairItem("u37_s1_p2_m3", "感兴趣", "gǎnxìngqù", "tertarik"),
            MatchPairItem("u37_s1_p2_m4", "有名", "yǒumíng", "terkenal")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Mata Angin Utara, Selatan & Kawasan Regional (南, 南方, 北, 北方)
# =========================================================================
k2_p1_q4 = make_keys("nan")
k2_p1_q8 = make_keys("nanfang")
k2_p2_q4 = make_keys("bei")
k2_p2_q8 = make_keys("beifang")

check_tokens("冬天 候鸟 飞 向 南方 过冬 。", "Dōngtiān hòuniǎo fēi xiàng nánfāng guòdōng .")
check_tokens("南方 气候 比 北方 更加 温暖 。", "Nánfāng qìhòu bǐ běifāng gèngjiā wēnnuǎn .")
check_tokens("花园 在 图书馆 的 南 边 。", "Huāyuán zài túshūguǎn de nán bian .")
check_tokens("公园 在 体育馆 的 北 边 。", "Gōngyuán zài tǐyùguǎn de běi bian .")
check_tokens("超市 在 电影院 的 东 边 。", "Chāoshì zài diànyǐngyuàn de dōng bian .")
check_tokens("南方人 平常 更 喜欢 吃 米饭 。", "Nánfāngrén píngcháng gèng xǐhuan chī mǐfàn .")

check_tokens("北京 位于 华北 平原 的 北部 。", "Běijīng wèiyú Huáběi píngyuán de běibù .")
check_tokens("北方 冬天 气温 常 降 到 零下 。", "Běifāng dōngtiān qìwēn cháng jiàng dào língxià .")
check_tokens("学校 的 北 门 朝 向 马路 。", "Xuéxiào de běi mén cháo xiàng mǎlù .")
check_tokens("医院 的 南 门 朝 向 公园 。", "Yīyuàn de nán mén cháo xiàng gōngyuán .")
check_tokens("商场 的 东 门 朝 向 车站 。", "Shāngchǎng de dōng mén cháo xiàng chēzhàn .")
check_tokens("北方 的 冬天 经常 下 大 雪 。", "Běifāng de dōngtiān jīngcháng xià dà xuě .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (南 -> selatan)
    Exercise(
        id = "u37_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南",
        targetPinyin = "nán",
        targetTranslation = "selatan",
        correctAnswer = "selatan",
        audioToSpeak = "南",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_opt1", "selatan", "", R.drawable.ic_pos_down, true),
            PictureOption("u37_s2_p1_opt2", "utara", "", R.drawable.ic_pos_up, false),
            PictureOption("u37_s2_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s2_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Burung terbang ke selatan saat musim dingin.)
    Exercise(
        id = "u37_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin burung terbang ke selatan melewati musim.",
        targetHanzi = "冬天 候鸟 飞 向 南方 过冬 。",
        targetPinyin = "Dōngtiān hòuniǎo fēi xiàng nánfāng guòdōng .",
        wordChips = listOf("冬天:dōngtiān", "候鸟:hòuniǎo", "飞:fēi", "向:xiàng", "南方:nánfāng", "过冬:guòdōng", "。:."),
        correctAnswer = "冬天,候鸟,飞,向,南方,过冬,。",
        audioToSpeak = "冬天的时候很多候鸟会飞向南方过冬。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Selatan & Daerah Selatan)
    Exercise(
        id = "u37_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p1_m1", "南", "nán", "selatan"),
            MatchPairItem("u37_s2_p1_m2", "南方", "nánfāng", "daerah selatan"),
            MatchPairItem("u37_s2_p1_m3", "气候", "qìhòu", "iklim"),
            MatchPairItem("u37_s2_p1_m4", "温暖", "wēnnuǎn", "hangat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (selatan -> nán)
    Exercise(
        id = "u37_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selatan",
        sentenceWithBlank = "南 (________)",
        targetHanzi = "南",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "南"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklim daerah selatan lebih hangat daripada utara.",
        targetHanzi = "南方 气候 比 北方 更加 温暖 。",
        targetPinyin = "Nánfāng qìhòu bǐ běifāng gèngjiā wēnnuǎn .",
        wordChips = listOf("南方:nánfāng", "气候:qìhòu", "比:bǐ", "北方:běifāng", "更加:gèngjiā", "温暖:wēnnuǎn", "。:."),
        correctAnswer = "南方,气候,比,北方,更加,温暖,。",
        illustrationRes = 0,
        audioToSpeak = "中国南方的气候通常比北方温暖湿润。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "花园 在 图书馆 的 南 边 。",
        targetPinyin = "Huāyuán zài túshūguǎn de nán bian .",
        targetTranslation = "Taman bunga berada di sebelah selatan perpustakaan.",
        correctAnswer = "Huāyuán zài túshūguǎn de nán bian .\\n花园 在 图书馆 的 南 边 。",
        options = listOf(
            "Huāyuán zài túshūguǎn de nán bian .\\n花园 在 图书馆 的 南 边 。",
            "Gōngyuán zài tǐyùguǎn de běi bian .\\n公园 在 体育馆 的 北 边 。",
            "Chāoshì zài diànyǐngyuàn de dōng bian .\\n超市 在 电影院 的 东 边 。"
        ),
        audioToSpeak = "花园在图书馆的南边。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (南方 -> daerah selatan)
    Exercise(
        id = "u37_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南方",
        targetPinyin = "nánfāng",
        targetTranslation = "daerah selatan",
        correctAnswer = "daerah selatan",
        audioToSpeak = "南方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_opt7_1", "daerah selatan", "", R.drawable.ic_pos_down, true),
            PictureOption("u37_s2_p1_opt7_2", "utara", "", R.drawable.ic_pos_up, false),
            PictureOption("u37_s2_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (daerah selatan -> nánfāng)
    Exercise(
        id = "u37_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah selatan",
        sentenceWithBlank = "南方 (________)",
        targetHanzi = "南方",
        targetPinyin = "nánfāng",
        correctAnswer = "nanfang",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "南方"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Orang selatan lebih suka makan nasi.)
    Exercise(
        id = "u37_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang-orang di daerah selatan lebih suka makan nasi.",
        targetHanzi = "南方人 平常 更 喜欢 吃 米饭 。",
        targetPinyin = "Nánfāngrén píngcháng gèng xǐhuan chī mǐfàn .",
        wordChips = listOf("南方人:Nánfāngrén", "平常:píngcháng", "更:gèng", "喜欢:xǐhuan", "吃:chī", "米饭:mǐfàn", "。:."),
        correctAnswer = "南方人,平常,更,喜欢,吃,米饭,。",
        audioToSpeak = "南方人平常更喜欢吃米饭。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Selatan & Daerah Selatan)
    Exercise(
        id = "u37_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p1_m10_1", "南", "nán", "selatan"),
            MatchPairItem("u37_s2_p1_m10_2", "南方", "nánfāng", "daerah selatan"),
            MatchPairItem("u37_s2_p1_m3", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u37_s2_p1_m4", "米饭", "mǐfàn", "nasi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (北 -> utara)
    Exercise(
        id = "u37_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北",
        targetPinyin = "běi",
        targetTranslation = "utara",
        correctAnswer = "utara",
        audioToSpeak = "北",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_opt1", "utara", "", R.drawable.ic_pos_up, true),
            PictureOption("u37_s2_p2_opt2", "selatan", "", R.drawable.ic_pos_down, false),
            PictureOption("u37_s2_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Beijing terletak di utara.)
    Exercise(
        id = "u37_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beijing terletak di bagian utara dataran Tiongkok.",
        targetHanzi = "北京 位于 华北 平原 的 北部 。",
        targetPinyin = "Běijīng wèiyú Huáběi píngyuán de běibù .",
        wordChips = listOf("北京:Běijīng", "位于:wèiyú", "华北:Huáběi", "平原:píngyuán", "的:de", "北部:běibù", "。:."),
        correctAnswer = "北京,位于,华北,平原,的,北部,。",
        audioToSpeak = "北京位于华北平原的北部。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Utara & Daerah Utara)
    Exercise(
        id = "u37_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p2_m1", "北", "běi", "utara"),
            MatchPairItem("u37_s2_p2_m2", "北方", "běifāng", "daerah utara"),
            MatchPairItem("u37_s2_p2_m3", "气温", "qìwēn", "suhu udara"),
            MatchPairItem("u37_s2_p2_m4", "下雪", "xiàxuě", "turun salju")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (utara -> běi)
    Exercise(
        id = "u37_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utara",
        sentenceWithBlank = "北 (________)",
        targetHanzi = "北",
        targetPinyin = "běi",
        correctAnswer = "bei",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "北"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin utara suhu sering turun ke bawah nol.",
        targetHanzi = "北方 冬天 气温 常 降 到 零下 。",
        targetPinyin = "Běifāng dōngtiān qìwēn cháng jiàng dào língxià .",
        wordChips = listOf("北方:Běifāng", "冬天:dōngtiān", "气温:qìwēn", "常:cháng", "降:jiàng", "到:dào", "零下:língxià", "。:."),
        correctAnswer = "北方,冬天,气温,常,降,到,零下,。",
        illustrationRes = 0,
        audioToSpeak = "北方冬天的气温常常会降到零度以下。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 的 北 门 朝 向 马路 。",
        targetPinyin = "Xuéxiào de běi mén cháo xiàng mǎlù .",
        targetTranslation = "Pintu utara sekolah menghadap ke jalan raya.",
        correctAnswer = "Xuéxiào de běi mén cháo xiàng mǎlù .\\n学校 的 北 门 朝 向 马路 。",
        options = listOf(
            "Xuéxiào de běi mén cháo xiàng mǎlù .\\n学校 的 北 门 朝 向 马路 。",
            "Yīyuàn de nán mén cháo xiàng gōngyuán .\\n医院 的 南 门 朝 向 公园 。",
            "Shāngchǎng de dōng mén cháo xiàng chēzhàn .\\n商场 的 东 门 朝 向 车站 。"
        ),
        audioToSpeak = "学校的北门朝向马路。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (北方 -> daerah utara)
    Exercise(
        id = "u37_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        targetTranslation = "daerah utara",
        correctAnswer = "daerah utara",
        audioToSpeak = "北方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_opt7_1", "daerah utara", "", R.drawable.ic_pos_up, true),
            PictureOption("u37_s2_p2_opt7_2", "selatan", "", R.drawable.ic_pos_down, false),
            PictureOption("u37_s2_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u37_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (daerah utara -> běifāng)
    Exercise(
        id = "u37_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah utara",
        sentenceWithBlank = "北方 (________)",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        correctAnswer = "beifang",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "北方"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Musim dingin di utara sering turun salju.)
    Exercise(
        id = "u37_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin di utara sering turun salju lebat.",
        targetHanzi = "北方 的 冬天 经常 下 大 雪 。",
        targetPinyin = "Běifāng de dōngtiān jīngcháng xià dà xuě .",
        wordChips = listOf("北方:Běifāng", "的:de", "冬天:dōngtiān", "经常:jīngcháng", "下:xià", "大:dà", "雪:xuě", "。:."),
        correctAnswer = "北方,的,冬天,经常,下,大,雪,。",
        audioToSpeak = "北方的冬天经常下大雪。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Utara & Daerah Utara)
    Exercise(
        id = "u37_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p2_m10_1", "北", "běi", "utara"),
            MatchPairItem("u37_s2_p2_m10_2", "北方", "běifāng", "daerah utara"),
            MatchPairItem("u37_s2_p2_m3", "北京", "Běijīng", "Beijing"),
            MatchPairItem("u37_s2_p2_m4", "经常", "jīngcháng", "sering kali")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Arah Penjuru Diagonal Intermediat (东北, 东南, 西北, 西南)
# =========================================================================
k3_p1_q4 = make_keys("dongbei")
k3_p1_q8 = make_keys("dongnan")
k3_p2_q4 = make_keys("xibei")
k3_p2_q8 = make_keys("xinan")

check_tokens("东北 冬天 的 雪景 特别 壮观 美丽 。", "Dōngběi dōngtiān de xuějǐng tèbié zhuàngguān měilì .")
check_tokens("上海 位于 中国 大陆 的 东南部 。", "Shànghǎi wèiyú Zhōngguó dàlù de dōngnánbù .")
check_tokens("医院 位于 路口 的 东南 方位 。", "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .")
check_tokens("学校 位于 路口 的 东北 方位 。", "Xuéxiào wèiyú lùkǒu de dōngběi fāngwèi .")
check_tokens("车站 位于 路口 的 西南 方位 。", "Chēzhàn wèiyú lùkǒu de xīnán fāngwèi .")
check_tokens("这 场 风 从 东南 方向 刮来 。", "Zhè chǎng fēng cóng dōngnán fāngxiàng guālái .")

check_tokens("中国 西北 地区 历史 悠久 广阔 。", "Zhōngguó xīběi dìqū lìshǐ yōujiǔ guǎngkuò .")
check_tokens("四川 位于 中国 的 西南 地区 。", "Sìchuān wèiyú Zhōngguó de xīnán dìqū .")
check_tokens("大学 坐落 在 城市 的 西北 方 。", "Dàxué zuòluò zài chéngshì de xīběi fāng .")
check_tokens("中学 坐落 在 城市 的 西南 方 。", "Zhōngxué zuòluò zài chéngshì de xīnán fāng .")
check_tokens("小学 坐落 在 城市 的 东南 方 。", "Xiǎoxué zuòluò zài chéngshì de dōngnán fāng .")
check_tokens("西南 地区 的 山峰 非常 高大 。", "Xīnán dìqū de shānfēng fēicháng gāodà .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (东北 -> timur laut)
    Exercise(
        id = "u37_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东北",
        targetPinyin = "dōngběi",
        targetTranslation = "timur laut",
        correctAnswer = "timur laut",
        audioToSpeak = "东北",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_opt1", "timur laut", "", R.drawable.ic_pos_right, true),
            PictureOption("u37_s3_p1_opt2", "tenggara", "", R.drawable.ic_pos_down, false),
            PictureOption("u37_s3_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s3_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Salju timur laut sangat indah.)
    Exercise(
        id = "u37_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan salju musim dingin di timur laut sangat indah.",
        targetHanzi = "东北 冬天 的 雪景 特别 壮观 美丽 。",
        targetPinyin = "Dōngběi dōngtiān de xuějǐng tèbié zhuàngguān měilì .",
        wordChips = listOf("东北:Dōngběi", "冬天:dōngtiān", "的:de", "雪景:xuějǐng", "特别:tèbié", "壮观:zhuàngguān", "美丽:měilì", "。:."),
        correctAnswer = "东北,冬天,的,雪景,特别,壮观,美丽,。",
        audioToSpeak = "中国的东北冬天雪景特别壮观美丽。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Timur Laut & Tenggara)
    Exercise(
        id = "u37_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p1_m1", "东北", "dōngběi", "timur laut"),
            MatchPairItem("u37_s3_p1_m2", "东南", "dōngnán", "tenggara"),
            MatchPairItem("u37_s3_p1_m3", "上海", "Shànghǎi", "Shanghai"),
            MatchPairItem("u37_s3_p1_m4", "雪景", "xuějǐng", "salju")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (timur laut -> dōngběi)
    Exercise(
        id = "u37_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timur laut",
        sentenceWithBlank = "东北 (________)",
        targetHanzi = "东北",
        targetPinyin = "dōngběi",
        correctAnswer = "dongbei",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "东北"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Shanghai terletak di bagian tenggara daratan Tiongkok.",
        targetHanzi = "上海 位于 中国 大陆 的 东南部 。",
        targetPinyin = "Shànghǎi wèiyú Zhōngguó dàlù de dōngnánbù .",
        wordChips = listOf("上海:Shànghǎi", "位于:wèiyú", "中国:Zhōngguó", "大陆:dàlù", "的:de", "东南部:dōngnánbù", "。:."),
        correctAnswer = "上海,位于,中国,大陆,的,东南部,。",
        illustrationRes = 0,
        audioToSpeak = "上海位于中国大陆海岸线的东南部。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 位于 路口 的 东南 方位 。",
        targetPinyin = "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .",
        targetTranslation = "Rumah sakit berada di arah tenggara persimpangan.",
        correctAnswer = "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .\\n医院 位于 路口 的 东南 方位 。",
        options = listOf(
            "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .\\n医院 位于 路口 的 东南 方位 。",
            "Xuéxiào wèiyú lùkǒu de dōngběi fāngwèi .\\n学校 位于 路口 的 东北 方位 。",
            "Chēzhàn wèiyú lùkǒu de xīnán fāngwèi .\\n车站 位于 路口 的 西南 方位 。"
        ),
        audioToSpeak = "医院位于路口的东南方位。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (东南 -> tenggara)
    Exercise(
        id = "u37_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东南",
        targetPinyin = "dōngnán",
        targetTranslation = "tenggara",
        correctAnswer = "tenggara",
        audioToSpeak = "东南",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_opt7_1", "tenggara", "", R.drawable.ic_pos_down, true),
            PictureOption("u37_s3_p1_opt7_2", "timur laut", "", R.drawable.ic_pos_right, false),
            PictureOption("u37_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tenggara -> dōngnán)
    Exercise(
        id = "u37_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenggara",
        sentenceWithBlank = "东南 (________)",
        targetHanzi = "东南",
        targetPinyin = "dōngnán",
        correctAnswer = "dongnan",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "东南"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Angin ini bertiup dari arah tenggara.)
    Exercise(
        id = "u37_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin ini bertiup dari arah tenggara.",
        targetHanzi = "这 场 风 从 东南 方向 刮来 。",
        targetPinyin = "Zhè chǎng fēng cóng dōngnán fāngxiàng guālái .",
        wordChips = listOf("这:zhè", "场:chǎng", "风:fēng", "从:cóng", "东南:dōngnán", "方向:fāngxiàng", "刮来:guālái", "。:."),
        correctAnswer = "这,场,风,从,东南,方向,刮来,。",
        audioToSpeak = "这场风从东南方向刮来。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Timur Laut & Tenggara)
    Exercise(
        id = "u37_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p1_m10_1", "东北", "dōngběi", "timur laut"),
            MatchPairItem("u37_s3_p1_m10_2", "东南", "dōngnán", "tenggara"),
            MatchPairItem("u37_s3_p1_m3", "方向", "fāngxiàng", "arah"),
            MatchPairItem("u37_s3_p1_m4", "壮观", "zhuàngguān", "spektakuler")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (西北 -> barat laut)
    Exercise(
        id = "u37_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        targetTranslation = "barat laut",
        correctAnswer = "barat laut",
        audioToSpeak = "西北",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_opt1", "barat laut", "", R.drawable.ic_pos_left, true),
            PictureOption("u37_s3_p2_opt2", "barat daya", "", R.drawable.ic_pos_down, false),
            PictureOption("u37_s3_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s3_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kawasan barat laut bersejarah luas.)
    Exercise(
        id = "u37_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawasan barat laut Tiongkok memiliki sejarah panjang dan luas.",
        targetHanzi = "中国 西北 地区 历史 悠久 广阔 。",
        targetPinyin = "Zhōngguó xīběi dìqū lìshǐ yōujiǔ guǎngkuò .",
        wordChips = listOf("中国:Zhōngguó", "西北:xīběi", "地区:dìqū", "历史:lìshǐ", "悠久:yōujiǔ", "广阔:guǎngkuò", "。:."),
        correctAnswer = "中国,西北,地区,历史,悠久,广阔,。",
        audioToSpeak = "中国西北地区有着广阔辽远的丝绸之路。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Barat Laut & Barat Daya)
    Exercise(
        id = "u37_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p2_m1", "西北", "xīběi", "barat laut"),
            MatchPairItem("u37_s3_p2_m2", "西南", "xīnán", "barat daya"),
            MatchPairItem("u37_s3_p2_m3", "四川", "Sìchuān", "Sichuan"),
            MatchPairItem("u37_s3_p2_m4", "地区", "dìqū", "wilayah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (barat laut -> xīběi)
    Exercise(
        id = "u37_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat laut",
        sentenceWithBlank = "西北 (________)",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        correctAnswer = "xibei",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "西北"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sichuan terletak di kawasan barat daya Tiongkok.",
        targetHanzi = "四川 位于 中国 的 西南 地区 。",
        targetPinyin = "Sìchuān wèiyú Zhōngguó de xīnán dìqū .",
        wordChips = listOf("四川:Sìchuān", "位于:wèiyú", "中国:Zhōngguó", "的:de", "西南:xīnán", "地区:dìqū", "。:."),
        correctAnswer = "四川,位于,中国,的,西南,地区,。",
        illustrationRes = 0,
        audioToSpeak = "四川和云南省位于中国的西南地区。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 坐落 在 城市 的 西北 方 。",
        targetPinyin = "Dàxué zuòluò zài chéngshì de xīběi fāng .",
        targetTranslation = "Universitas berada di arah barat laut kota.",
        correctAnswer = "Dàxué zuòluò zài chéngshì de xīběi fāng .\\n大学 坐落 在 城市 的 西北 方 。",
        options = listOf(
            "Dàxué zuòluò zài chéngshì de xīběi fāng .\\n大学 坐落 在 城市 的 西北 方 。",
            "Zhōngxué zuòluò zài chéngshì de xīnán fāng .\\n中学 坐落 在 城市 的 西南 方 。",
            "Xiǎoxué zuòluò zài chéngshì de dōngnán fāng .\\n小学 坐落 在 城市 的 东南 方 。"
        ),
        audioToSpeak = "大学坐落在城市的西北方。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (西南 -> barat daya)
    Exercise(
        id = "u37_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西南",
        targetPinyin = "xīnán",
        targetTranslation = "barat daya",
        correctAnswer = "barat daya",
        audioToSpeak = "西南",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_opt7_1", "barat daya", "", R.drawable.ic_pos_down, true),
            PictureOption("u37_s3_p2_opt7_2", "barat laut", "", R.drawable.ic_pos_left, false),
            PictureOption("u37_s3_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s3_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (barat daya -> xīnán)
    Exercise(
        id = "u37_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat daya",
        sentenceWithBlank = "西南 (________)",
        targetHanzi = "西南",
        targetPinyin = "xīnán",
        correctAnswer = "xinan",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "西南"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Gunung di barat daya sangat tinggi.)
    Exercise(
        id = "u37_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pegunungan di kawasan barat daya menjulang sangat tinggi.",
        targetHanzi = "西南 地区 的 山峰 非常 高大 。",
        targetPinyin = "Xīnán dìqū de shānfēng fēicháng gāodà .",
        wordChips = listOf("西南:xīnán", "地区:dìqū", "的:de", "山峰:shānfēng", "非常:fēicháng", "高大:gāodà", "。:."),
        correctAnswer = "西南,地区,的,山峰,非常,高大,。",
        audioToSpeak = "西南地区的山峰非常高大。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Barat Laut & Barat Daya)
    Exercise(
        id = "u37_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p2_m10_1", "西北", "xīběi", "barat laut"),
            MatchPairItem("u37_s3_p2_m10_2", "西南", "xīnán", "barat daya"),
            MatchPairItem("u37_s3_p2_m3", "山峰", "shānfēng", "puncak gunung"),
            MatchPairItem("u37_s3_p2_m4", "城市", "chéngshì", "kota")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Titik Tengah & Lanskap Metropolitan (中, 中间, 城市, 市)
# =========================================================================
k4_p1_q4 = make_keys("zhong")
k4_p1_q8 = make_keys("zhongjian")
k4_p2_q4 = make_keys("chengshi")
k4_p2_q8 = make_keys("shi")

check_tokens("他 坐 在 第 一 排 的 最 中间 。", "Tā zuò zài dì yī pái de zuì zhōngjiān .")
check_tokens("这 件 事 在 大家 心 中 有 了 答案 。", "Zhè jiàn shì zài dàjiā xīn zhōng yǒu le dá'àn .")
check_tokens("老师 站 在 教室 中间 讲课 。", "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .")
check_tokens("学生 坐 在 课桌 旁边 听讲 。", "Xuésheng zuò zài kèzhuō pángbiān tīngjiǎng .")
check_tokens("校长 走 在 走廊 中间 视察 。", "Xiàozhǎng zǒu zài zǒuláng zhōngjiān shìchá .")
check_tokens("两 栋 楼 中间 有 个 小 花园 。", "Liǎng dòng lóu zhōngjiān yǒu gè xiǎo huāyuán .")

check_tokens("这 座 现代 城市 发展 十分 迅速 。", "Zhè zuò xiàndài chéngshì fāzhǎn shífēn xùnsù .")
check_tokens("他 是 北京 市 人 ， 非常 熟悉 这里 。", "Tā shì Běijīng shì rén , fēicháng shúxī zhèlǐ .")
check_tokens("住 在 大 城市 交通 非常 方便 。", "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .")
check_tokens("住 在 小 城镇 环境 非常 安静 。", "Zhù zài xiǎo chéngzhèn huánjìng fēicháng ānjìng .")
check_tokens("住 在 新 农村 空气 非常 清新 。", "Zhù zài xīn nóngcūn kōngqì fēicháng qīngxīn .")
check_tokens("市 政府 公布 了 新 的 规划 方案 。", "Shì zhèngfǔ gōngbù le xīn de guīhuà fāng'àn .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (中间 -> di tengah)
    Exercise(
        id = "u37_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        targetTranslation = "di tengah",
        correctAnswer = "di tengah",
        audioToSpeak = "中间",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_opt1", "di tengah", "", R.drawable.ic_pos_in, true),
            PictureOption("u37_s4_p1_opt2", "samping", "", R.drawable.ic_pos_right, false),
            PictureOption("u37_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia duduk di tengah baris pertama.)
    Exercise(
        id = "u37_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia duduk di posisi paling tengah baris pertama.",
        targetHanzi = "他 坐 在 第 一 排 的 最 中间 。",
        targetPinyin = "Tā zuò zài dì yī pái de zuì zhōngjiān .",
        wordChips = listOf("他:tā", "坐:zuò", "在:zài", "第:dì", "一:yī", "排:pái", "的:de", "最:zuì", "中间:zhōngjiān", "。:."),
        correctAnswer = "他,坐,在,第,一,排,的,最,中间,。",
        audioToSpeak = "小明坐在第一排最中间的位置上。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tengah & Di Antara)
    Exercise(
        id = "u37_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p1_m1", "中", "zhōng", "tengah / dalam"),
            MatchPairItem("u37_s4_p1_m2", "中间", "zhōngjiān", "di tengah"),
            MatchPairItem("u37_s4_p1_m3", "第一排", "dìyī pái", "baris pertama"),
            MatchPairItem("u37_s4_p1_m4", "位置", "wèizhì", "posisi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tengah -> zhōng)
    Exercise(
        id = "u37_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah / dalam",
        sentenceWithBlank = "中 (________)",
        targetHanzi = "中",
        targetPinyin = "zhōng",
        correctAnswer = "zhong",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "中"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perkara ini sudah ada jawaban di dalam hati.",
        targetHanzi = "这 件 事 在 大家 心 中 有 了 答案 。",
        targetPinyin = "Zhè jiàn shì zài dàjiā xīn zhōng yǒu le dá'àn .",
        wordChips = listOf("这:zhè", "件:jiàn", "事:shì", "在:zài", "大家:dàjiā", "心:xīn", "中:zhōng", "有:yǒu", "了:le", "答案:dá'àn", "。:."),
        correctAnswer = "这,件,事,在,大家,心,中,有,了,答案,。",
        illustrationRes = 0,
        audioToSpeak = "这件事情已经在大家心目中有了答案。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 站 在 教室 中间 讲课 。",
        targetPinyin = "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .",
        targetTranslation = "Guru berdiri di tengah ruang kelas mengajar.",
        correctAnswer = "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .\\n老师 站 在 教室 中间 讲课 。",
        options = listOf(
            "Lǎoshī zhàn zài jiàoshì zhōngjiān jiǎngkè .\\n老师 站 在 教室 中间 讲课 。",
            "Xuésheng zuò zài kèzhuō pángbiān tīngjiǎng .\\n学生 坐 在 课桌 旁边 听讲 。",
            "Xiàozhǎng zǒu zài zǒuláng zhōngjiān shìchá .\\n校长 走 在 走廊 中间 视察 。"
        ),
        audioToSpeak = "老师站在教室中间讲课。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (中 -> tengah)
    Exercise(
        id = "u37_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中",
        targetPinyin = "zhōng",
        targetTranslation = "tengah",
        correctAnswer = "tengah",
        audioToSpeak = "中",
        pictureOptions = listOf(
            PictureOption("u37_s4_p1_opt7_1", "tengah", "", R.drawable.ic_pos_in, true),
            PictureOption("u37_s4_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u37_s4_p1_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u37_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (di tengah -> zhōngjiān)
    Exercise(
        id = "u37_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah / di antara",
        sentenceWithBlank = "中间 (________)",
        targetHanzi = "中间",
        targetPinyin = "zhōngjiān",
        correctAnswer = "zhongjian",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "中间"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di antara dua gedung ada taman kecil.)
    Exercise(
        id = "u37_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di antara dua gedung ada sebuah taman bunga kecil.",
        targetHanzi = "两 栋 楼 中间 有 个 小 花园 。",
        targetPinyin = "Liǎng dòng lóu zhōngjiān yǒu gè xiǎo huāyuán .",
        wordChips = listOf("两:liǎng", "栋:dòng", "楼:lóu", "中间:zhōngjiān", "有:yǒu", "个:gè", "小:xiǎo", "花园:huāyuán", "。:."),
        correctAnswer = "两,栋,楼,中间,有,个,小,花园,。",
        audioToSpeak = "两栋楼中间有个小花园。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tengah & Di Antara)
    Exercise(
        id = "u37_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p1_m10_1", "中", "zhōng", "tengah"),
            MatchPairItem("u37_s4_p1_m10_2", "中间", "zhōngjiān", "di tengah"),
            MatchPairItem("u37_s4_p1_m3", "答案", "dá'àn", "jawaban"),
            MatchPairItem("u37_s4_p1_m4", "讲课", "jiǎngkè", "mengajar")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (城市 -> kota)
    Exercise(
        id = "u37_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城市",
        targetPinyin = "chéngshì",
        targetTranslation = "kota",
        correctAnswer = "kota",
        audioToSpeak = "城市",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_opt1", "kota", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s2_p2_opt2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u37_s4_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s4_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kota modern ini berkembang pesat.)
    Exercise(
        id = "u37_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota metropolitan modern ini berkembang sangat cepat.",
        targetHanzi = "这 座 现代 城市 发展 十分 迅速 。",
        targetPinyin = "Zhè zuò xiàndài chéngshì fāzhǎn shífēn xùnsù .",
        wordChips = listOf("这:zhè", "座:zuò", "现代:xiàndài", "城市:chéngshì", "发展:fāzhǎn", "十分:shífēn", "迅速:xùnsù", "。:."),
        correctAnswer = "这,座,现代,城市,发展,十分,迅速,。",
        audioToSpeak = "近年来这座现代化的城市发展十分迅速。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kota & Kota Administratif)
    Exercise(
        id = "u37_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p2_m1", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s4_p2_m2", "市", "shì", "kota administratif"),
            MatchPairItem("u37_s4_p2_m3", "现代", "xiàndài", "modern"),
            MatchPairItem("u37_s4_p2_m4", "熟悉", "shúxī", "akrab / kenal")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kota -> chéngshì)
    Exercise(
        id = "u37_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota",
        sentenceWithBlank = "城市 (________)",
        targetHanzi = "城市",
        targetPinyin = "chéngshì",
        correctAnswer = "chengshi",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "城市"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia orang Kota Beijing, sangat kenal daerah ini.",
        targetHanzi = "他 是 北京 市 人 ， 非常 熟悉 这里 。",
        targetPinyin = "Tā shì Běijīng shì rén , fēicháng shúxī zhèlǐ .",
        wordChips = listOf("他:tā", "是:shì", "北京:Běijīng", "市:shì", "人:rén", "，:,", "非常:fēicháng", "熟悉:shúxī", "这里:zhèlǐ", "。:."),
        correctAnswer = "他,是,北京,市,人,，,非常,熟悉,这里,。",
        illustrationRes = 0,
        audioToSpeak = "他是北京市本地人，对胡同非常熟悉。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "住 在 大 城市 交通 非常 方便 。",
        targetPinyin = "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .",
        targetTranslation = "Tinggal di kota besar transportasinya sangat praktis.",
        correctAnswer = "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .\\n住 在 大 城市 交通 非常 方便 。",
        options = listOf(
            "Zhù zài dà chéngshì jiāotōng fēicháng fāngbiàn .\\n住 在 大 城市 交通 非常 方便 。",
            "Zhù zài xiǎo chéngzhèn huánjìng fēicháng ānjìng .\\n住 在 小 城镇 环境 非常 安静 。",
            "Zhù zài xīn nóngcūn kōngqì fēicháng qīngxīn .\\n住 在 新 农村 空气 非常 清新 。"
        ),
        audioToSpeak = "住在城市里交通非常方便。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (市 -> kota administratif)
    Exercise(
        id = "u37_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市",
        targetPinyin = "shì",
        targetTranslation = "kota administratif",
        correctAnswer = "kota administratif",
        audioToSpeak = "市",
        pictureOptions = listOf(
            PictureOption("u37_s4_p2_opt7_1", "kota administratif", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s4_p2_opt7_2", "stasiun", "", R.drawable.ic_place_station, false),
            PictureOption("u37_s4_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s4_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kota -> shì)
    Exercise(
        id = "u37_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota administratif",
        sentenceWithBlank = "市 (________)",
        targetHanzi = "市",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "市"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pemerintah kota umumkan rencana baru.)
    Exercise(
        id = "u37_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah kota mengumumkan rencana pembangunan baru.",
        targetHanzi = "市 政府 公布 了 新 的 规划 方案 。",
        targetPinyin = "Shì zhèngfǔ gōngbù le xīn de guīhuà fāng'àn .",
        wordChips = listOf("市:Shì", "政府:zhèngfǔ", "公布:gōngbù", "了:le", "新:xīn", "的:de", "规划:guīhuà", "方案:fāng'àn", "。:."),
        correctAnswer = "市,政府,公布,了,新,的,规划,方案,。",
        audioToSpeak = "市政府公布了新的规划方案。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kota & Kota Administratif)
    Exercise(
        id = "u37_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s4_p2_m10_1", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s4_p2_m10_2", "市", "shì", "kota administratif"),
            MatchPairItem("u37_s4_p2_m3", "交通", "jiāotōng", "transportasi"),
            MatchPairItem("u37_s4_p2_m4", "发展", "fāzhǎn", "perkembangan")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Sistem Jalan Raya, Simpang Navigasi & Evaluasi Bab 37 (街, 马路, 路边, 路口)
# =========================================================================
k5_p1_q4 = make_keys("jie")
k5_p1_q8 = make_keys("malu")
k5_p2_q4 = make_keys("lubian")
k5_p2_q8 = make_keys("lukou")

check_tokens("商业 街 上 开 满 了 传统 小吃 店 。", "Shāngyè jiē shang kāi mǎn le chuántǒng xiǎochī diàn .")
check_tokens("学生 过 马路 一定 要 走 斑马线 。", "Xuésheng guò mǎlù yídìng yào zǒu bānmǎxiàn .")
check_tokens("学校 门前 的 街道 非常 热闹 。", "Xuéxiào ménqián de jiēdào fēicháng rènao .")
check_tokens("医院 门前 的 街道 非常 安静 。", "Yīyuàn ménqián de jiēdào fēicháng ānjìng .")
check_tokens("车站 门前 的 街道 非常 宽阔 。", "Chēzhàn ménqián de jiēdào fēicháng kuānkuò .")
check_tokens("马路 上 的 汽车 跑 得 很 有序 。", "Mǎlù shang de qìchē pǎo de hěn yǒuxù .")

check_tokens("车 坏 了 ， 司机 把 车 停 在 路边 。", "Chē huài le , sījī bǎ chē tíng zài lùbiān .")
check_tokens("在 前面 十字 路口 向 右 转 就 能 到 。", "Zài qiánmiàn shízì lùkǒu xiàng yòu zhuǎn jiù néng dào .")
check_tokens("在 红绿灯 路口 必须 遵守 规则 。", "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .")
check_tokens("在 人行横道 线上 必须 注意 安全 。", "Zài rénxínghéngdào xiànshang bìxū zhùyì ānquán .")
check_tokens("在 公共汽车 站台 必须 排队 上车 。", "Zài gōnggòngqìchē zhàntái bìxū páiduì shàngchē .")
check_tokens("马路 边 上 种 满 了 绿 树 。", "Mǎlù biān shang zhòng mǎn le lǜ shù .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (街 -> jalan raya kota)
    Exercise(
        id = "u37_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街",
        targetPinyin = "jiē",
        targetTranslation = "jalan kota",
        correctAnswer = "jalan kota",
        audioToSpeak = "街",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_opt1", "jalan kota", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s5_p1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s5_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Di jalan komersial ada kedai jajanan.)
    Exercise(
        id = "u37_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di jalan komersial ada banyak kedai jajanan tradisional.",
        targetHanzi = "商业 街 上 开 满 了 传统 小吃 店 。",
        targetPinyin = "Shāngyè jiē shang kāi mǎn le chuántǒng xiǎochī diàn .",
        wordChips = listOf("商业:shāngyè", "街:jiē", "上:shang", "开:kāi", "满:mǎn", "了:le", "传统:chuántǒng", "小吃:xiǎochī", "店:diàn", "。:."),
        correctAnswer = "商业,街,上,开,满,了,传统,小吃,店,。",
        audioToSpeak = "这条古老的商业街上开满了特色传统小吃店。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jalan Kota & Jalan Raya)
    Exercise(
        id = "u37_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p1_m1", "街", "jiē", "jalan kota"),
            MatchPairItem("u37_s5_p1_m2", "马路", "mǎlù", "jalan raya besar"),
            MatchPairItem("u37_s5_p1_m3", "斑马线", "bānmǎxiàn", "zebra cross"),
            MatchPairItem("u37_s5_p1_m4", "热闹", "rènao", "ramai meriah")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jalan kota -> jiē)
    Exercise(
        id = "u37_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan kota",
        sentenceWithBlank = "街 (________)",
        targetHanzi = "街",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "街"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Murid menyeberang jalan harus lewat zebra cross.",
        targetHanzi = "学生 过 马路 一定 要 走 斑马线 。",
        targetPinyin = "Xuésheng guò mǎlù yídìng yào zǒu bānmǎxiàn .",
        wordChips = listOf("学生:xuésheng", "过:guò", "马路:mǎlù", "一定:yídìng", "要:yào", "走:zǒu", "斑马线:bānmǎxiàn", "。:."),
        correctAnswer = "学生,过,马路,一定,要,走,斑马线,。",
        illustrationRes = 0,
        audioToSpeak = "小学生过马路时一定要走人行横道线。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 门前 的 街道 非常 热闹 。",
        targetPinyin = "Xuéxiào ménqián de jiēdào fēicháng rènao .",
        targetTranslation = "Jalan di depan sekolah sangat ramai meriah.",
        correctAnswer = "Xuéxiào ménqián de jiēdào fēicháng rènao .\\n学校 门前 的 街道 非常 热闹 。",
        options = listOf(
            "Xuéxiào ménqián de jiēdào fēicháng rènao .\\n学校 门前 的 街道 非常 热闹 。",
            "Yīyuàn ménqián de jiēdào fēicháng ānjìng .\\n医院 门前 的 街道 非常 安静 。",
            "Chēzhàn ménqián de jiēdào fēicháng kuānkuò .\\n车站 门前 的 街道 非常 宽阔 。"
        ),
        audioToSpeak = "学校门前的街道非常热闹。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (马路 -> jalan raya)
    Exercise(
        id = "u37_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马路",
        targetPinyin = "mǎlù",
        targetTranslation = "jalan raya",
        correctAnswer = "jalan raya",
        audioToSpeak = "马路",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_opt7_1", "jalan raya", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s5_p1_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u37_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (jalan raya -> mǎlù)
    Exercise(
        id = "u37_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan raya",
        sentenceWithBlank = "马路 (________)",
        targetHanzi = "马路",
        targetPinyin = "mǎlù",
        correctAnswer = "malu",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "马路"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mobil di jalan raya berjalan sangat tertib.)
    Exercise(
        id = "u37_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil di jalan raya melaju sangat tertib.",
        targetHanzi = "马路 上 的 汽车 跑 得 很 有序 。",
        targetPinyin = "Mǎlù shang de qìchē pǎo de hěn yǒuxù .",
        wordChips = listOf("马路:mǎlù", "上:shang", "的:de", "汽车:qìchē", "跑:pǎo", "得:de", "很:hěn", "有序:yǒuxù", "。:."),
        correctAnswer = "马路,上,的,汽车,跑,得,很,有序,。",
        audioToSpeak = "马路上的汽车跑得很有序。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jalan Kota & Jalan Raya)
    Exercise(
        id = "u37_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p1_m10_1", "街", "jiē", "jalan kota"),
            MatchPairItem("u37_s5_p1_m10_2", "马路", "mǎlù", "jalan raya"),
            MatchPairItem("u37_s5_p1_m3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u37_s5_p1_m4", "小吃", "xiǎochī", "jajanan")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (路口 -> persimpangan jalan)
    Exercise(
        id = "u37_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        targetTranslation = "persimpangan jalan",
        correctAnswer = "persimpangan jalan",
        audioToSpeak = "路口",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_opt1", "persimpangan jalan", "", R.drawable.ic_pos_arrive, true),
            PictureOption("u37_s2_p2_opt2", "gedung", "", R.drawable.ic_work_office_building, false),
            PictureOption("u37_s5_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s5_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mobil rusak, supir menepikan di tepi jalan.)
    Exercise(
        id = "u37_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil rusak, pengemudi memarkir mobil di tepi jalan.",
        targetHanzi = "车 坏 了 ， 司机 把 车 停 在 路边 。",
        targetPinyin = "Chē huài le , sījī bǎ chē tíng zài lùbiān .",
        wordChips = listOf("车:chē", "坏:huài", "了:le", "，:,", "司机:sījī", "把:bǎ", "车:chē", "停:tíng", "在:zài", "路边:lùbiān", "。:."),
        correctAnswer = "车,坏,了,，,司机,把,车,停,在,路边,。",
        audioToSpeak = "车坏了，司机先把汽车平稳停在路边。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tepi Jalan & Persimpangan)
    Exercise(
        id = "u37_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p2_m1", "路边", "lùbiān", "pinggir / tepi jalan"),
            MatchPairItem("u37_s5_p2_m2", "路口", "lùkǒu", "persimpangan jalan"),
            MatchPairItem("u37_s5_p2_m3", "司机", "sījī", "supir / pengemudi"),
            MatchPairItem("u37_s5_p2_m4", "右转", "yòuzhuǎn", "belok kanan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tepi jalan -> lùbiān)
    Exercise(
        id = "u37_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggir / tepi jalan",
        sentenceWithBlank = "路边 (________)",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        correctAnswer = "lubian",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "路边"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di persimpangan depan belok kanan bisa sampai.",
        targetHanzi = "在 前面 十字 路口 向 右 转 就 能 到 。",
        targetPinyin = "Zài qiánmiàn shízì lùkǒu xiàng yòu zhuǎn jiù néng dào .",
        wordChips = listOf("在:zài", "前面:qiánmiàn", "十字:shízì", "路口:lùkǒu", "向:xiàng", "右:yòu", "转:zhuǎn", "就:jiù", "能:néng", "到:dào", "。:."),
        correctAnswer = "在,前面,十字,路口,向,右,转,就,能,到,。",
        illustrationRes = 0,
        audioToSpeak = "在前面的十字路口向右转就能看到医院。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 红绿灯 路口 必须 遵守 规则 。",
        targetPinyin = "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .",
        targetTranslation = "Di persimpangan lampu lalu lintas harus taat aturan.",
        correctAnswer = "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .\\n在 红绿灯 路口 必须 遵守 规则 。",
        options = listOf(
            "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .\\n在 红绿灯 路口 必须 遵守 规则 。",
            "Zài rénxínghéngdào xiànshang bìxū zhùyì ānquán .\\n在 人行横道 线上 必须 注意 安全 。",
            "Zài gōnggòngqìchē zhàntái bìxū páiduì shàngchē .\\n在 公共汽车 站台 必须 排队 上车 。"
        ),
        audioToSpeak = "在红绿灯路口必须遵守规则。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (路边 -> pinggir jalan)
    Exercise(
        id = "u37_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        targetTranslation = "pinggir jalan",
        correctAnswer = "pinggir jalan",
        audioToSpeak = "路边",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_opt7_1", "pinggir jalan", "", R.drawable.art_fam_home, true),
            PictureOption("u37_s5_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s5_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s5_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (persimpangan -> lùkǒu)
    Exercise(
        id = "u37_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persimpangan jalan",
        sentenceWithBlank = "路口 (________)",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        correctAnswer = "lukou",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "路口"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di tepi jalan ditanami pohon hijau.)
    Exercise(
        id = "u37_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pinggir jalan ditanami pohon-pohon yang hijau.",
        targetHanzi = "马路 边 上 种 满 了 绿 树 。",
        targetPinyin = "Mǎlù biān shang zhòng mǎn le lǜ shù .",
        wordChips = listOf("马路:mǎlù", "边:biān", "上:shang", "种:zhòng", "满:mǎn", "了:le", "绿:lǜ", "树:shù", "。:."),
        correctAnswer = "马路,边,上,种,满,了,绿,树,。",
        audioToSpeak = "马路边上种满了绿树。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Wilayah & Arah Bab 37)
    Exercise(
        id = "u37_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p2_m10_1", "东方", "dōngfāng", "timur"),
            MatchPairItem("u37_s5_p2_m10_2", "南方", "nánfāng", "selatan"),
            MatchPairItem("u37_s5_p2_m3", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s5_p2_m4", "路口", "lùkǒu", "persimpangan jalan")
        )
    )"""
    ]
}

# Output to files
base_dir = "/mnt/c/Users/Pongo/AndroidStudioProjects/halohanzi-part1/app/src/main/java/com/example/chineselearning/data/repository"

header = """package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption
"""

for s_num in range(1, 6):
    file_path = os.path.join(base_dir, f"Bab37Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab37Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab37Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 37 Stage 1 to 5 data files generated successfully!")
