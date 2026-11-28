#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 53 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Korelasi Progresif, Bertingkat & Syarat Mutlak (越, 而且, 不但, 只有)
# =========================================================================
k1_p1_q4 = make_keys("yue")
k1_p1_q8 = make_keys("erqie")
k1_p2_q4 = make_keys("budan")
k1_p2_q8 = make_keys("zhiyou")

check_tokens("风 吹过 ， 树叶 变得 越来越 红 。", "Fēng chuīguò , shùyè biànde yuèláiyuè hóng .")
check_tokens("这家 饭馆 价格 实惠 ， 而且 菜肴 营养 。", "Zhèjiā fànguǎn jiàgé shíhuì , érqiě càiyáo yíngyǎng .")
check_tokens("他 会 唱歌 ， 而且 跳舞 也 很 好 。", "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .")
check_tokens("她 善 抚琴 ， 兼且 吟诵 亦 甚 佳 。", "Tā shàn fǔqín , jiānqiě yínsòng yì shèn jiā .")
check_tokens("伊 能 作画 ， 并且 题诗 倒 极 绝 。", "Yī néng zuòhuà , bìngqiě tíshī dào jí jué .")
check_tokens("汉语 越 练 ， 表达 越 流利 。", "Hànyǔ yuè liàn , biǎodá yuè liúlì .")

check_tokens("他 不但 热心 助人 ， 而且 成绩 优秀 。", "Tā búdàn rèxīn zhùrén , érqiě chéngjì yōuxiù .")
check_tokens("只有 坚持 练习 ， 才能 掌握 纯正 发音 。", "Zhǐyǒu jiānchí liànxí , cáinéng zhǎngwò chúnzhèng fāyīn .")
check_tokens("他 不但 能 读 懂 ， 而且 会 写 。", "Tā búdàn néng dú dǒng , érqiě huì xiě .")
check_tokens("她 不但 会 听说 话 ， 且 能 笔译 。", "Tā búdàn huì tīngshuō huà , qiě néng bǐyì .")
check_tokens("君 不但 通 音律 韵 ， 又 晓 棋艺 。", "Jūn búdàn tōng yīnlǜ yùn , yòu xiǎo qíyì .")
check_tokens("只有 相互 信任 ， 团队 才能 取得 胜利 。", "Zhǐyǒu xiānghù xìnrèn , tuánduì cáinéng qǔdé shènglì .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (越 -> kian bertambah)
    Exercise(
        id = "u53_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_opt1", "makin bertambah", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u53_s1_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Angin bertiup daun kian merah.)
    Exercise(
        id = "u53_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin berhembus lewat, dedaunan berubah kian memerah.",
        targetHanzi = "风 吹过 ， 树叶 变得 越来越 红 。",
        targetPinyin = "Fēng chuīguò , shùyè biànde yuèláiyuè hóng .",
        wordChips = listOf("风:Fēng", "吹过:chuīguò", "，:,", "树叶:shùyè", "变得:biànde", "越来越:yuèláiyuè", "红:hóng", "。:."),
        correctAnswer = "风,吹过,，,树叶,变得,越来越,红,。",
        audioToSpeak = "秋风吹过枫树林，满山的枫树叶子变得越来越红。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kian Bertambah & Lagipula)
    Exercise(
        id = "u53_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p1_m1", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s1_p1_m2", "而且", "érqiě", "bahkan / lagipula"),
            MatchPairItem("u53_s1_p1_m3", "实惠", "shíhuì", "harga terjangkau"),
            MatchPairItem("u53_s1_p1_m4", "营养", "yíngyǎng", "gizi nutrisi")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (makin bertambah -> yuè)
    Exercise(
        id = "u53_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makin / kian bertambah",
        sentenceWithBlank = "越 (________)",
        targetHanzi = "越",
        targetPinyin = "yuè",
        correctAnswer = "yue",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "越"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah makan ini hemat harganya dan hidangannya bergizi.",
        targetHanzi = "这家 饭馆 价格 实惠 ， 而且 菜肴 营养 。",
        targetPinyin = "Zhèjiā fànguǎn jiàgé shíhuì , érqiě càiyáo yíngyǎng .",
        wordChips = listOf("这家:Zhèjiā", "饭馆:fànguǎn", "价格:jiàgé", "实惠:shíhuì", "，:,", "而且:érqiě", "菜肴:càiyáo", "营养:yíngyǎng", "。:."),
        correctAnswer = "这家,饭馆,价格,实惠,，,而且,菜肴,营养,。",
        illustrationRes = 0,
        audioToSpeak = "这家饭馆不仅价格实惠，而且饭菜的营养搭配也极其丰富。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 会 唱歌 ， 而且 跳舞 也 很 好 。",
        targetPinyin = "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .",
        targetTranslation = "Dia bisa bernyanyi, serta menarinya pun sangat bagus.",
        correctAnswer = "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .\\n他 会 唱歌 ， 而且 跳舞 也 很 好 。",
        options = listOf(
            "Tā huì chànggē , érqiě tiàowǔ yě hěn hǎo .\\n他 会 唱歌 ， 而且 跳舞 也 很 好 。",
            "Tā shàn fǔqín , jiānqiě yínsòng yì shèn jiā .\\n她 善 抚琴 ， 兼且 吟诵 亦 甚 佳 。",
            "Yī néng zuòhuà , bìngqiě tíshī dào jí jué .\\n伊 能 作画 ， 并且 题诗 倒 极 绝 。"
        ),
        audioToSpeak = "他会唱歌，而且跳舞也很好。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (而且 -> bahkan lagipula)
    Exercise(
        id = "u53_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan",
        correctAnswer = "bahkan",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s1_p1_opt7_1", "bahkan", "", R.drawable.art_fam_home, true),
            PictureOption("u53_s1_p1_opt7_2", "dingin", "", R.drawable.ic_weather_cold, false),
            PictureOption("u53_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bahkan -> érqiě)
    Exercise(
        id = "u53_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahkan / lagipula serta",
        sentenceWithBlank = "而且 (________)",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        correctAnswer = "erqie",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "而且"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Mandarin kian dilatih kian lancar tuturnya.)
    Exercise(
        id = "u53_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Mandarin makin dilatih, tutur katanya makin lancar.",
        targetHanzi = "汉语 越 练 ， 表达 越 流利 。",
        targetPinyin = "Hànyǔ yuè liàn , biǎodá yuè liúlì .",
        wordChips = listOf("汉语:Hànyǔ", "越:yuè", "练:liàn", "，:,", "表达:biǎodá", "越:yuè", "流利:liúlì", "。:."),
        correctAnswer = "汉语,越,练,，,表达,越,流利,。",
        audioToSpeak = "汉语越练，表达越流利。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kian & Serta)
    Exercise(
        id = "u53_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p1_m10_1", "越", "yuè", "kian bertambah"),
            MatchPairItem("u53_s1_p1_m10_2", "而且", "érqiě", "lagipula serta"),
            MatchPairItem("u53_s1_p1_m3", "流利", "liúlì", "fasih lancar"),
            MatchPairItem("u53_s1_p1_m4", "唱歌", "chànggē", "bernyanyi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (不但 -> tidak hanya)
    Exercise(
        id = "u53_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        targetTranslation = "tidak hanya",
        correctAnswer = "tidak hanya",
        audioToSpeak = "不但",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_opt1", "tidak hanya", "", R.drawable.art_person_murid, true),
            PictureOption("u53_s1_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Bukan hanya suka bantu nilainya juga unggul.)
    Exercise(
        id = "u53_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak hanya gemar menolong, prestasinya pun unggul.",
        targetHanzi = "他 不但 热心 助人 ， 而且 成绩 优秀 。",
        targetPinyin = "Tā búdàn rèxīn zhùrén , érqiě chéngjì yōuxiù .",
        wordChips = listOf("他:Tā", "不但:búdàn", "热心:rèxīn", "助人:zhùrén", "，:,", "而且:érqiě", "成绩:chéngjì", "优秀:yōuxiù", "。:."),
        correctAnswer = "他,不但,热心,助人,，,而且,成绩,优秀,。",
        audioToSpeak = "小李不但热心班级集体公益活动，而且学业成绩名列前茅。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bukan Hanya & Syarat Mutlak)
    Exercise(
        id = "u53_s1_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p2_m1", "不但", "búdàn", "tidak hanya"),
            MatchPairItem("u53_s1_p2_m2", "只有", "zhǐyǒu", "hanya jika"),
            MatchPairItem("u53_s1_p2_m3_1", "练习", "liànxí", "berlatih"),
            MatchPairItem("u53_s1_p2_m4", "优秀", "yōuxiù", "unggul")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tidak hanya -> búdàn)
    Exercise(
        id = "u53_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bukan hanya / tidak hanya",
        sentenceWithBlank = "不但 (________)",
        targetHanzi = "不但",
        targetPinyin = "búdàn",
        correctAnswer = "budan",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "不但"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya tekun berlatih baru bisa kuasai lafal asli.",
        targetHanzi = "只有 坚持 练习 ， 才能 掌握 纯正 发音 。",
        targetPinyin = "Zhǐyǒu jiānchí liànxí , cáinéng zhǎngwò chúnzhèng fāyīn .",
        wordChips = listOf("只有:Zhǐyǒu", "坚持:jiānchí", "练习:liànxí", "，:,", "才能:cáinéng", "掌握:zhǎngwò", "纯正:chúnzhèng", "发音:fāyīn", "。:."),
        correctAnswer = "只有,坚持,练习,，,才能,掌握,纯正,发音,。",
        illustrationRes = 0,
        audioToSpeak = "只有通过日积月累的踏实练习，才能全面掌握地道的口语发音。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 不但 能 读 懂 ， 而且 会 写 。",
        targetPinyin = "Tā búdàn néng dú dǒng , érqiě huì xiě .",
        targetTranslation = "Dia tak hanya bisa baca paham, serta bisa tulis.",
        correctAnswer = "Tā búdàn néng dú dǒng , érqiě huì xiě .\\n他 不但 能 读 懂 ， 而且 会 写 。",
        options = listOf(
            "Tā búdàn néng dú dǒng , érqiě huì xiě .\\n他 不但 能 读 懂 ， 而且 会 写 。",
            "Tā búdàn huì tīngshuō huà , qiě néng bǐyì .\\n她 不但 会 听说 话 ， 且 能 笔译 。",
            "Jūn búdàn tōng yīnlǜ yùn , yòu xiǎo qíyì .\\n君 不但 通 音律 韵 ， 又 晓 棋艺 。"
        ),
        audioToSpeak = "他不但能读懂，而且会写。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (只有 -> hanya jika)
    Exercise(
        id = "u53_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        targetTranslation = "hanya jika",
        correctAnswer = "hanya jika",
        audioToSpeak = "只有",
        pictureOptions = listOf(
            PictureOption("u53_s1_p2_opt7_1", "hanya jika", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u53_s1_p2_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u53_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hanya jika -> zhǐyǒu)
    Exercise(
        id = "u53_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya jika (syarat)",
        sentenceWithBlank = "只有 (________)",
        targetHanzi = "只有",
        targetPinyin = "zhǐyǒu",
        correctAnswer = "zhiyou",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "只有"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Hanya saling percaya tim baru raih kemenangan.)
    Exercise(
        id = "u53_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya saling percaya, tim baru bisa meraih kemenangan.",
        targetHanzi = "只有 相互 信任 ， 团队 才能 取得 胜利 。",
        targetPinyin = "Zhǐyǒu xiānghù xìnrèn , tuánduì cáinéng qǔdé shènglì .",
        wordChips = listOf("只有:Zhǐyǒu", "相互:xiānghù", "信任:xìnrèn", "，:,", "团队:tuánduì", "才能:cáinéng", "取得:qǔdé", "胜利:shènglì", "。:."),
        correctAnswer = "只有,相互,信任,，,团队,才能,取得,胜利,。",
        audioToSpeak = "只有相互信任，团队才能取得胜利。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tidak Hanya & Hanya Jika)
    Exercise(
        id = "u53_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s1_p2_m10_1", "不但", "búdàn", "bukan hanya"),
            MatchPairItem("u53_s1_p2_m10_2", "只有", "zhǐyǒu", "hanya jika"),
            MatchPairItem("u53_s1_p2_m3", "纯正", "chúnzhèng", "murni autentik"),
            MatchPairItem("u53_s1_p2_m4", "信任", "xìnrèn", "saling percaya")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Syarat Cukup, Pembatasan Tunggal & Kondisional (只要, 只能, 只是, 只)
# =========================================================================
k2_p1_q4 = make_keys("zhiyao")
k2_p1_q8 = make_keys("zhineng")
k2_p2_q4 = make_keys("zhishi")
k2_p2_q8 = make_keys("zhi")

check_tokens("只要 怀抱 理想 ， 就 能 勇往直前 。", "Zhǐyào huáibào lǐxiǎng , jiù néng yǒngwǎngzhíqián .")
check_tokens("由于 山路 塌方 ， 大巴 只能 原路 返回 。", "Yóuyú shānlù tāfāng , dàbā zhǐnéng yuánlù fǎnhuí .")
check_tokens("只要 你 认真 复习 ， 就 一定 能 考过 。", "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .")
check_tokens("只要 咱 刻苦 钻研 ， 便 必定 会 通晓 。", "Zhǐyào zán kèkǔ zuānyán , biàn bìdìng huì tōngxiǎo .")
check_tokens("只要 尔 扎实 操练 ， 就 决然 能 达标 。", "Zhǐyào ěr zhāshi cāoliàn , jiù juérán néng dábiāo .")
check_tokens("外面 雨 太 大 ， 孩子 只能 呆在家 。", "Wàimiàn yǔ tài dà , háizi zhǐnéng dāizàijiā .")

check_tokens("菜肴 味道 鲜美 ， 只是 稍微 偏 咸 。", "Càiyáo wèidào xiānměi , zhǐshì shāowēi piān xián .")
check_tokens("主讲 嘉宾 只 回答 了 三 个 问题 。", "Zhǔjiǎng jiābīn zhǐ huídá le sān gè wèntí .")
check_tokens("他 不是 不去 ， 只是 身体 感觉 不 舒服 。", "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .")
check_tokens("她 并非 不愿 ， 纯粹 心境 觉得 甚 烦闷 。", "Tā bìngfēi búyuàn , chúncuì xīnjìng juéde shèn fánmèn .")
check_tokens("咱 断非 不肯 ， 无奈 肢体 觉着 略 疲困 。", "Zán duànfēi bùkěn , wúnài zhītǐ juézhe lüè píkùn .")
check_tokens("他 的 钱包 里 只 剩下 十 元 钱 。", "Tā de qiánbāo lǐ zhǐ shèngxià shí yuán qián .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (只要 -> asalkan)
    Exercise(
        id = "u53_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        targetTranslation = "asalkan",
        correctAnswer = "asalkan",
        audioToSpeak = "只要",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_opt1", "asalkan", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s2_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Asalkan punya impian bisa maju pantang mundur.)
    Exercise(
        id = "u53_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan memeluk impian, pasti bisa maju pantang mundur.",
        targetHanzi = "只要 怀抱 理想 ， 就 能 勇往直前 。",
        targetPinyin = "Zhǐyào huáibào lǐxiǎng , jiù néng yǒngwǎngzhíqián .",
        wordChips = listOf("只要:Zhǐyào", "怀抱:huáibào", "理想:lǐxiǎng", "，:,", "就:jiù", "能:néng", "勇往直前:yǒngwǎngzhíqián", "。:."),
        correctAnswer = "只要,怀抱,理想,，,就,能,勇往直前,。",
        audioToSpeak = "只要心中有坚定的理想追求，再陡峭的高山也阻挡不住前进步伐。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Asalkan & Terpaksa Cuma)
    Exercise(
        id = "u53_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p1_m1", "只要", "zhǐyào", "asalkan"),
            MatchPairItem("u53_s2_p1_m2", "只能", "zhǐnéng", "hanya bisa"),
            MatchPairItem("u53_s2_p1_m3", "理想", "lǐxiǎng", "impian cita-cita"),
            MatchPairItem("u53_s2_p1_m4", "返回", "fǎnhuí", "berbalik kembali")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (asalkan -> zhǐyào)
    Exercise(
        id = "u53_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asalkan (syarat cukup)",
        sentenceWithBlank = "只要 (________)",
        targetHanzi = "只要",
        targetPinyin = "zhǐyào",
        correctAnswer = "zhiyao",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "只要"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebab longsor bus wisata hanya bisa putar balik.",
        targetHanzi = "由于 山路 塌方 ， 大巴 只能 原路 返回 。",
        targetPinyin = "Yóuyú shānlù tāfāng , dàbā zhǐnéng yuánlù fǎnhuí .",
        wordChips = listOf("由于:Yóuyú", "山路:shānlù", "塌方:tāfāng", "，:,", "大巴:dàbā", "只能:zhǐnéng", "原路:yuánlù", "返回:fǎnhuí", "。:."),
        correctAnswer = "由于,山路,塌方,，,大巴,只能,原路,返回,。",
        illustrationRes = 0,
        audioToSpeak = "因为山路上暴风雨塌方，旅游大巴只能暂时原路掉头返回。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 你 认真 复习 ， 就 一定 能 考过 。",
        targetPinyin = "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .",
        targetTranslation = "Asalkan tekun mengulang, pasti bisa lulus ujian.",
        correctAnswer = "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .\\n只要 你 认真 复习 ， 就 一定 能 考过 。",
        options = listOf(
            "Zhǐyào nǐ rènzhēn fùxí , jiù yídìng néng kǎoguò .\\n只要 你 认真 复习 ， 就 一定 能 考过 。",
            "Zhǐyào zán kèkǔ zuānyán , biàn bìdìng huì tōngxiǎo .\\n只要 咱 刻苦 钻研 ， 便 必定 会 通晓 。",
            "Zhǐyào ěr zhāshi cāoliàn , jiù juérán néng dábiāo .\\n只要 尔 扎实 操练 ， 就 决然 能 达标 。"
        ),
        audioToSpeak = "只要你认真复习，就一定能考过。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (只能 -> hanya bisa terpaksa)
    Exercise(
        id = "u53_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只能",
        targetPinyin = "zhǐnéng",
        targetTranslation = "hanya bisa",
        correctAnswer = "hanya bisa",
        audioToSpeak = "只能",
        pictureOptions = listOf(
            PictureOption("u53_s2_p1_opt7_1", "hanya bisa", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u53_s2_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u53_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hanya bisa -> zhǐnéng)
    Exercise(
        id = "u53_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya bisa / terpaksa cuma",
        sentenceWithBlank = "只能 (________)",
        targetHanzi = "只能",
        targetPinyin = "zhǐnéng",
        correctAnswer = "zhineng",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "只能"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Hujan lebat anak-anak hanya bisa tinggal di rumah.)
    Exercise(
        id = "u53_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar hujan lebat, anak hanya bisa tinggal di rumah.",
        targetHanzi = "外面 雨 太 大 ， 孩子 只能 呆在家 。",
        targetPinyin = "Wàimiàn yǔ tài dà , háizi zhǐnéng dāizàijiā .",
        wordChips = listOf("外面:Wàimiàn", "雨:yǔ", "太:tài", "大:dà", "，:,", "孩子:háizi", "只能:zhǐnéng", "呆在家:dāizàijiā", "。:."),
        correctAnswer = "外面,雨,太,大,，,孩子,只能,呆在家,。",
        audioToSpeak = "外面雨太大，孩子只能呆在家。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Asalkan & Hanya Bisa)
    Exercise(
        id = "u53_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p1_m10_1", "只要", "zhǐyào", "asalkan"),
            MatchPairItem("u53_s2_p1_m10_2", "只能", "zhǐnéng", "terpaksa cuma"),
            MatchPairItem("u53_s2_p1_m3", "复习", "fùxí", "mengulang kaji"),
            MatchPairItem("u53_s2_p1_m4", "大巴", "dàbā", "bus besar")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (只是 -> hanya saja)
    Exercise(
        id = "u53_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只是",
        targetPinyin = "zhǐshì",
        targetTranslation = "hanya saja",
        correctAnswer = "hanya saja",
        audioToSpeak = "只是",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_opt1", "hanya saja", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u53_s2_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Masakan enak hanya saja agak sedikit asin.)
    Exercise(
        id = "u53_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan terasa sedap, hanya saja agak sedikit condong asin.",
        targetHanzi = "菜肴 味道 鲜美 ， 只是 稍微 偏 咸 。",
        targetPinyin = "Càiyáo wèidào xiānměi , zhǐshì shāowēi piān xián .",
        wordChips = listOf("菜肴:Càiyáo", "味道:wèidào", "鲜美:xiānměi", "，:,", "只是:zhǐshì", "稍微:shāowēi", "偏:piān", "咸:xián", "。:."),
        correctAnswer = "菜肴,味道,鲜美,，,只是,稍微,偏,咸,。",
        audioToSpeak = "这道菜肴虽然色香味俱全，只是口感显得稍微有一点偏咸。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Hanya Saja & Cuma)
    Exercise(
        id = "u53_s2_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p2_m1", "只是", "zhǐshì", "hanya saja"),
            MatchPairItem("u53_s2_p2_m2", "只", "zhǐ", "cuma / hanya"),
            MatchPairItem("u53_s2_p2_m3_1", "鲜美", "xiānměi", "sedap gurih"),
            MatchPairItem("u53_s2_p2_m4", "钱包", "qiánbāo", "dompet uang")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (hanya saja -> zhǐshì)
    Exercise(
        id = "u53_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya saja / cuma",
        sentenceWithBlank = "只是 (________)",
        targetHanzi = "只是",
        targetPinyin = "zhǐshì",
        correctAnswer = "zhishi",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "只是"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tamu pembicara hanya menjawab tiga buah pertanyaan.",
        targetHanzi = "主讲 嘉宾 只 回答 了 三 个 问题 。",
        targetPinyin = "Zhǔjiǎng jiābīn zhǐ huídá le sān gè wèntí .",
        wordChips = listOf("主讲:Zhǔjiǎng", "嘉宾:jiābīn", "只:zhǐ", "回答:huídá", "了:le", "三:sān", "个:gè", "问题:wèntí", "。:."),
        correctAnswer = "主讲,嘉宾,只,回答,了,三,个,问题,。",
        illustrationRes = 0,
        audioToSpeak = "今天上午的研讨会上，主讲嘉宾只挑选了三个关键问题做解答。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 不是 不去 ， 只是 身体 感觉 不 舒服 。",
        targetPinyin = "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .",
        targetTranslation = "Bukan dia tak mau pergi, hanya badan kurang enak.",
        correctAnswer = "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .\\n他 不是 不去 ， 只是 身体 感觉 不 舒服 。",
        options = listOf(
            "Tā búshì búqù , zhǐshì shēntǐ gǎnjué bù shūfu .\\n他 不是 不去 ， 只是 身体 感觉 不 舒服 。",
            "Tā bìngfēi búyuàn , chúncuì xīnjìng juéde shèn fánmèn .\\n她 并非 不愿 ， 纯粹 心境 觉得 甚 烦闷 。",
            "Zán duànfēi bùkěn , wúnài zhītǐ juézhe lüè píkùn .\\n咱 断非 不肯 ， 无奈 肢体 觉着 略 疲困 。"
        ),
        audioToSpeak = "他不是不去，只是身体感觉不舒服。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (只 -> cuma / hanya)
    Exercise(
        id = "u53_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        targetTranslation = "cuma",
        correctAnswer = "cuma",
        audioToSpeak = "只",
        pictureOptions = listOf(
            PictureOption("u53_s2_p2_opt7_1", "cuma", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u53_s2_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (cuma -> zhǐ)
    Exercise(
        id = "u53_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya / cuma",
        sentenceWithBlank = "只 (________)",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "只"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Di dompet hanya tersisa sepuluh yuan.)
    Exercise(
        id = "u53_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam dompetnya hanya tersisa sepuluh yuan uang.",
        targetHanzi = "他 的 钱包 里 只 剩下 十 元 钱 。",
        targetPinyin = "Tā de qiánbāo lǐ zhǐ shèngxià shí yuán qián .",
        wordChips = listOf("他:Tā", "的:de", "钱包:qiánbāo", "里:lǐ", "只:zhǐ", "剩下:shèngxià", "十:shí", "元:yuán", "钱:qián", "。:."),
        correctAnswer = "他,的,钱包,里,只,剩下,十,元,钱,。",
        audioToSpeak = "他的钱包里只剩下十元钱。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hanya Saja & Cuma)
    Exercise(
        id = "u53_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s2_p2_m10_1", "只是", "zhǐshì", "hanya saja"),
            MatchPairItem("u53_s2_p2_m10_2", "只", "zhǐ", "cuma"),
            MatchPairItem("u53_s2_p2_m3", "舒服", "shūfu", "nyaman enak"),
            MatchPairItem("u53_s2_p2_m4", "剩下", "shèngxià", "tersisa")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Asumsi Pengandaian, Penekanan Tutur & Pilihan Logis (如果, 的话, 可是, 可)
# =========================================================================
k3_p1_q4 = make_keys("ruguo")
k3_p1_q8 = make_keys("dehua")
k3_p2_q4 = make_keys("keshi")
k3_p2_q8 = make_keys("ke")

check_tokens("如果 明天 下雨 ， 比赛 就 顺延 举行 。", "Rúguǒ míngtiān xiàyǔ , bǐsài jiù shùnyán jǔxíng .")
check_tokens("时间 允许 的话 ， 我们 去 参观 展馆 。", "Shíjiān yǔnxǔ dehuà , wǒmen qù cānguān zhǎnguǎn .")
check_tokens("如果 需要 帮助 ， 请 随时 告诉 我 。", "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .")
check_tokens("倘使 缺乏 资金 ， 望 尽早 告知 咱 。", "Tǎngshǐ quēfá zījīn , wàng jǐnzǎo gàozhī zán .")
check_tokens("要是 存有 疑虑 ， 烦 即刻 提示 吾 。", "Yàoshi cúnyǒu yílǜ , fán jíkè tíshì wú .")
check_tokens("天气 晴朗 的话 ， 我们 一起 去 骑车 。", "Tiānqì qínglǎng dehuà , wǒmen yìqǐ qù qíchē .")

check_tokens("虽然 感觉 疲劳 ， 可是 依然 坚持 审查 。", "Suīrán gǎnjué píláo , kěshì yīrán jiānchí shěnchá .")
check_tokens("这 道 古代 算题 可 不 简单 呢 。", "Zhè dào gǔdài suàntí kě bù jiǎndān ne .")
check_tokens("他 很 想 来 ， 可是 今天 实在 太 忙 。", "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .")
check_tokens("她 极 欲 访 ， 无奈 此际 当真 甚 紧 。", "Tā jí yù fǎng , wúnài cǐjì dāngzhēn shèn jǐn .")
check_tokens("君 颇 盼 晤 ， 偏生 现下 确实 极 遽 。", "Jūn pō pàn wù , piānshēng xiànxià quèshí jí jù .")
check_tokens("这个 地方 的 景色 可 漂亮 极 了 。", "Zhège dìfang de jǐngsè kě piàoliang jí le .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (如果 -> jika seandainya)
    Exercise(
        id = "u53_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如果",
        targetPinyin = "rúguǒ",
        targetTranslation = "jika",
        correctAnswer = "jika",
        audioToSpeak = "如果",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_opt1", "jika", "", R.drawable.ic_weather_rain, true),
            PictureOption("u53_s3_p1_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u53_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Jika besok hujan lomba ditunda.)
    Exercise(
        id = "u53_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika besok turun hujan, lomba akan diundur pelaksanaannya.",
        targetHanzi = "如果 明天 下雨 ， 比赛 就 顺延 举行 。",
        targetPinyin = "Rúguǒ míngtiān xiàyǔ , bǐsài jiù shùnyán jǔxíng .",
        wordChips = listOf("如果:Rúguǒ", "明天:míngtiān", "下雨:xiàyǔ", "，:,", "比赛:bǐsài", "就:jiù", "顺延:shùnyán", "举行:jǔxíng", "。:."),
        correctAnswer = "如果,明天,下雨,，,比赛,就,顺延,举行,。",
        audioToSpeak = "如果明天下大暴雨，原本定在露天体育场举行的运动会就推迟。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jika & Pengandaian)
    Exercise(
        id = "u53_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p1_m1", "如果", "rúguǒ", "jika / seandainya"),
            MatchPairItem("u53_s3_p1_m2", "的话", "dehuà", "bila (kondisional)"),
            MatchPairItem("u53_s3_p1_m3", "顺延", "shùnyán", "diundur jadwal"),
            MatchPairItem("u53_s3_p1_m4", "允许", "yǔnxǔ", "mengizinkan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jika -> rúguǒ)
    Exercise(
        id = "u53_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika / seandainya",
        sentenceWithBlank = "如果 (________)",
        targetHanzi = "如果",
        targetPinyin = "rúguǒ",
        correctAnswer = "ruguo",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "如果"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bila waktu izinkan kita singgah tengok galeri pameran.",
        targetHanzi = "时间 允许 的话 ， 我们 去 参观 展馆 。",
        targetPinyin = "Shíjiān yǔnxǔ dehuà , wǒmen qù cānguān zhǎnguǎn .",
        wordChips = listOf("时间:Shíjiān", "允许:yǔnxǔ", "的话:dehuà", "，:,", "我们:wǒmen", "去:qù", "参观:cānguān", "展馆:zhǎnguǎn", "。:."),
        correctAnswer = "时间,允许,的话,，,我们,去,参观,展馆,。",
        illustrationRes = 0,
        audioToSpeak = "要是时间允许的话，咱们顺道去参观一下城市规划展览馆。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 需要 帮助 ， 请 随时 告诉 我 。",
        targetPinyin = "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .",
        targetTranslation = "Jika butuh pertolongan, kabari saya kapan pun.",
        correctAnswer = "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .\\n如果 需要 帮助 ， 请 随时 告诉 我 。",
        options = listOf(
            "Rúguǒ xūyào bāngzhù , qǐng suíshí gàosu wǒ .\\n如果 需要 帮助 ， 请 随时 告诉 我 。",
            "Tǎngshǐ quēfá zījīn , wàng jǐnzǎo gàozhī zán .\\n倘使 缺乏 资金 ， 望 尽早 告知 咱 。",
            "Yàoshi cúnyǒu yílǜ , fán jíkè tíshì wú .\\n要是 存有 疑虑 ， 烦 即刻 提示 吾 。"
        ),
        audioToSpeak = "如果需要帮助，请随时告诉我。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (的话 -> jika kondisional)
    Exercise(
        id = "u53_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "的话",
        targetPinyin = "dehuà",
        targetTranslation = "jika",
        correctAnswer = "jika",
        audioToSpeak = "的话",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_opt7_1", "jika", "", R.drawable.ic_calendar_clock, true),
            PictureOption("u53_s3_p1_opt7_2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u53_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (jika -> dehuà)
    Exercise(
        id = "u53_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika (penanda klausul)",
        sentenceWithBlank = "的话 (________)",
        targetHanzi = "的话",
        targetPinyin = "dehuà",
        correctAnswer = "dehua",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "的话"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Bila cuaca cerah kita bersepeda bareng.)
    Exercise(
        id = "u53_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bila cuaca cerah, kita pergi bersepeda bersama.",
        targetHanzi = "天气 晴朗 的话 ， 我们 一起 去 骑车 。",
        targetPinyin = "Tiānqì qínglǎng dehuà , wǒmen yìqǐ qù qíchē .",
        wordChips = listOf("天气:Tiānqì", "晴朗:qínglǎng", "的话:dehuà", "，:,", "我们:wǒmen", "一起:yìqǐ", "去:qù", "骑车:qíchē", "。:."),
        correctAnswer = "天气,晴朗,的话,，,我们,一起,去,骑车,。",
        audioToSpeak = "天气晴朗的话，我们一起去骑车。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jika & Pengandaian)
    Exercise(
        id = "u53_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p1_m10_1", "如果", "rúguǒ", "seandainya"),
            MatchPairItem("u53_s3_p1_m10_2", "的话", "dehuà", "jika pengandaian"),
            MatchPairItem("u53_s3_p1_m3", "晴朗", "qínglǎng", "cerah"),
            MatchPairItem("u53_s3_p1_m4", "随时", "suíshí", "sewaktu-waktu")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (可是 -> tetapi / namun)
    Exercise(
        id = "u53_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        targetTranslation = "tetapi",
        correctAnswer = "tetapi",
        audioToSpeak = "可是",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_opt1", "tetapi", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s3_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Raga lelah tapi tetap memeriksa berkas.)
    Exercise(
        id = "u53_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski merasa letih, tetapi tetap memeriksa berkas teliti.",
        targetHanzi = "虽然 感觉 疲劳 ， 可是 依然 坚持 审查 。",
        targetPinyin = "Suīrán gǎnjué píláo , kěshì yīrán jiānchí shěnchá .",
        wordChips = listOf("虽然:Suīrán", "感觉:gǎnjué", "疲劳:píláo", "，:,", "可是:kěshì", "依然:yīrán", "坚持:jiānchí", "审查:shěnchá", "。:."),
        correctAnswer = "虽然,感觉,疲劳,，,可是,依然,坚持,审查,。",
        audioToSpeak = "虽然他身体感觉有些疲劳，可是依然坚持把手头的报表审阅完毕。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tetapi & Namun Penegas)
    Exercise(
        id = "u53_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p2_m1", "可是", "kěshì", "tetapi / namun"),
            MatchPairItem("u53_s2_p2_m2", "可", "kě", "namun sungguh"),
            MatchPairItem("u53_s3_p2_m3_1", "疲劳", "píláo", "letih lesu"),
            MatchPairItem("u53_s3_p2_m4", "审查", "shěnchá", "memeriksa")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (tetapi -> kěshì)
    Exercise(
        id = "u53_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetapi / namun",
        sentenceWithBlank = "可是 (________)",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        correctAnswer = "keshi",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "可是"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Soal matematika kuno ini sungguh tak mudah.",
        targetHanzi = "这 道 古代 算题 可 不 简单 呢 。",
        targetPinyin = "Zhè dào gǔdài suàntí kě bù jiǎndān ne .",
        wordChips = listOf("这:Zhè", "道:dào", "古代:gǔdài", "算题:suàntí", "可:kě", "不:bù", "简单:jiǎndān", "呢:ne", "。:."),
        correctAnswer = "这,道,古代,算题,可,不,简单,呢,。",
        illustrationRes = 0,
        audioToSpeak = "这道古代算术名题可不简单，耗费了大家整整一个晚上的心血。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 想 来 ， 可是 今天 实在 太 忙 。",
        targetPinyin = "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .",
        targetTranslation = "Dia sangat ingin datang, tapi hari ini amat sibuk.",
        correctAnswer = "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .\\n他 很 想 来 ， 可是 今天 实在 太 忙 。",
        options = listOf(
            "Tā hěn xiǎng lái , kěshì jīntiān shízài tài máng .\\n他 很 想 来 ， 可是 今天 实在 太 忙 。",
            "Tā jí yù fǎng , wúnài cǐjì dāngzhēn shèn jǐn .\\n她 极 欲 访 ， 无奈 此际 当真 甚 紧 。",
            "Jūn pō pàn wù , piānshēng xiànxià quèshí jí jù .\\n君 颇 盼 晤 ， 偏生 现下 确实 极 遽 。"
        ),
        audioToSpeak = "他很想来，可是今天实在太忙。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (可 -> sungguh penegas)
    Exercise(
        id = "u53_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可",
        targetPinyin = "kě",
        targetTranslation = "sungguh",
        correctAnswer = "sungguh",
        audioToSpeak = "可",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_opt7_1", "sungguh", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u53_s3_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s3_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (sungguh -> kě)
    Exercise(
        id = "u53_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "namun / sungguh sangat",
        sentenceWithBlank = "可 (________)",
        targetHanzi = "可",
        targetPinyin = "kě",
        correctAnswer = "ke",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "可"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Pemandangan tempat ini sungguh indah memesona.)
    Exercise(
        id = "u53_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panorama tempat ini sungguh amat cantik sekali.",
        targetHanzi = "这个 地方 的 景色 可 漂亮 极 了 。",
        targetPinyin = "Zhège dìfang de jǐngsè kě piàoliang jí le .",
        wordChips = listOf("这个:Zhège", "地方:dìfang", "的:de", "景色:jǐngsè", "可:kě", "漂亮:piàoliang", "极:jí", "了:le", "。:."),
        correctAnswer = "这个,地方,的,景色,可,漂亮,极,了,。",
        audioToSpeak = "这个地方的景色可漂亮极了。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Namun & Sungguh)
    Exercise(
        id = "u53_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p2_m10_1", "可是", "kěshì", "akan tetapi"),
            MatchPairItem("u53_s3_p2_m10_2", "可", "kě", "sungguh penegas"),
            MatchPairItem("u53_s3_p2_m3", "简单", "jiǎndān", "sederhana"),
            MatchPairItem("u53_s3_p2_m4", "漂亮", "piàoliang", "rupawan molek")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Disjungsi Opsi, Urutan Langkah & Batas Akhir (或, 或者, 然后, 直到)
# =========================================================================
k4_p1_q4 = make_keys("huo")
k4_p1_q8 = make_keys("huozhe")
k4_p2_q4 = make_keys("ranhou")
k4_p2_q8 = make_keys("zhidao")

check_tokens("报名 请 附上一寸 或 两寸 近期 证件 照片 。", "Bàomíng qǐng fùshàngyícùn huò liǎngcùn jìnqī zhèngjiàn zhàopiàn .")
check_tokens("周末 可以 看书 或者 去 森林 徒步 。", "Zhōumò kěyǐ kànshū huòzhě qù sēnlín túbù .")
check_tokens("今天 晚饭 在家 做 或者 出去 吃 都可以 。", "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .")
check_tokens("今晚 夜宵 房内 煮 还是 沿街 尝 都相当 。", "Jīnwǎn yèxiāo fángnèi zhǔ háishi yánjiē cháng dōuxiāngdāng .")
check_tokens("此刻 饮品 壶中 泡 或且 堂前 酌 皆适宜 。", "Cǐkè yǐnpǐn húzhōng pào huòqiě tángqián zhuó jiēshìyí .")
check_tokens("你可以 发 邮件 或者 打 电话 联络 我 。", "Nǐkěyǐ fā yóujiàn huòzhě dǎ diànhuà liánluò wǒ .")

check_tokens("请 先 登记 信息 ， 然后 再 进 考场 。", "Qǐng xiān dēngjì xìnxī , ránhòu zài jìn kǎochǎng .")
check_tokens("学术 研讨 一直 持续 到 直到 深夜 。", "Xuéshù yántǎo yìzhí chíxù dào zhídào shēnyè .")
check_tokens("吃 完 早饭 ， 然后 我们 出发 去 车站 。", "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .")
check_tokens("饮 毕 晨茗 ， 随后 师生 动身 赴 驿站 。", "Yǐn bì chénmíng , suíhòu shīshēng dòngshēn fù yìzhàn .")
check_tokens("用 罢 早点 ， 紧接 众友 启程 往 码头 。", "Yòng bà zǎodiǎn , jǐnjiē zhòngyǒu qǐchéng wǎng mǎtóu .")
check_tokens("他 在 图书馆 看书 直到 闭馆 关门 。", "Tā zài túshūguǎn kànshū zhídào bìguǎn guānmén .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (或 -> atau opsi resmi)
    Exercise(
        id = "u53_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或",
        targetPinyin = "huò",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_opt1", "atau", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u53_s4_p1_opt2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Daftar sertakan pasfoto satu atau dua inci.)
    Exercise(
        id = "u53_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daftar harap lampirkan pasfoto dokumen satu atau dua inci.",
        targetHanzi = "报名 请 附上一寸 或 两寸 近期 证件 照片 。",
        targetPinyin = "Bàomíng qǐng fùshàngyícùn huò liǎngcùn jìnqī zhèngjiàn zhàopiàn .",
        wordChips = listOf("报名:Bàomíng", "请:qǐng", "附上一寸:fùshàngyícùn", "或:huò", "两寸:liǎngcùn", "近期:jìnqī", "证件:zhèngjiàn", "照片:zhàopiàn", "。:."),
        correctAnswer = "报名,请,附上一寸,或,两寸,近期,证件,照片,。",
        audioToSpeak = "申请者提交报名表时请附带附上一寸或两寸近期免冠证件照。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Opsi Atau & Alternatif)
    Exercise(
        id = "u53_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p1_m1", "或", "huò", "atau (formal)"),
            MatchPairItem("u53_s4_p1_m2", "或者", "huòzhě", "atau (alternatif)"),
            MatchPairItem("u53_s4_p1_m3", "照片", "zhàopiàn", "foto gambar"),
            MatchPairItem("u53_s4_p1_m4", "徒步", "túbù", "trekking bukit")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (atau -> huò)
    Exercise(
        id = "u53_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau",
        sentenceWithBlank = "或 (________)",
        targetHanzi = "或",
        targetPinyin = "huò",
        correctAnswer = "huo",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "或"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan bisa baca buku atau trekking di hutan.",
        targetHanzi = "周末 可以 看书 或者 去 森林 徒步 。",
        targetPinyin = "Zhōumò kěyǐ kànshū huòzhě qù sēnlín túbù .",
        wordChips = listOf("周末:Zhōumò", "可以:kěyǐ", "看书:kànshū", "或者:huòzhě", "去:qù", "森林:sēnlín", "徒步:túbù", "。:."),
        correctAnswer = "周末,可以,看书,或者,去,森林,徒步,。",
        illustrationRes = 0,
        audioToSpeak = "周末你可以选择在家静心看书，或者去郊外森林步道徒步健行。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晚饭 在家 做 或者 出去 吃 都可以 。",
        targetPinyin = "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .",
        targetTranslation = "Makan malam masak di rumah atau makan luar boleh.",
        correctAnswer = "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .\\n今天 晚饭 在家 做 或者 出去 吃 都可以 。",
        options = listOf(
            "Jīntiān wǎnfàn zàijiā zuò huòzhě chūqù chī dōukěyǐ .\\n今天 晚饭 在家 做 或者 出去 吃 都可以 。",
            "Jīnwǎn yèxiāo fángnèi zhǔ háishi yánjiē cháng dōuxiāngdāng .\\n今晚 夜宵 房内 煮 还是 沿街 尝 都相当 。",
            "Cǐkè yǐnpǐn húzhōng pào huòqiě tángqián zhuó jiēshìyí .\\n此刻 饮品 壶中 泡 或且 堂前 酌 皆适宜 。"
        ),
        audioToSpeak = "今天晚饭在家做或者出去吃都可以。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (或者 -> atau alternatif)
    Exercise(
        id = "u53_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或者",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_opt7_1", "atau", "", R.drawable.ic_story_book_open, true),
            PictureOption("u53_s4_p1_opt7_2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (atau -> huòzhě)
    Exercise(
        id = "u53_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau (alternatif)",
        sentenceWithBlank = "或者 (________)",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        correctAnswer = "huozhe",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "或者"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kamu bisa kirim email atau telepon kontak saya.)
    Exercise(
        id = "u53_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa mengirim email atau menelepon hubungi saya.",
        targetHanzi = "你可以 发 邮件 或者 打 电话 联络 我 。",
        targetPinyin = "Nǐkěyǐ fā yóujiàn huòzhě dǎ diànhuà liánluò wǒ .",
        wordChips = listOf("你可以:Nǐkěyǐ", "发:fā", "邮件:yóujiàn", "或者:huòzhě", "打:dǎ", "电话:diànhuà", "联络:liánluò", "我:wǒ", "。:."),
        correctAnswer = "你可以,发,邮件,或者,打,电话,联络,我,。",
        audioToSpeak = "你可以发邮件或者打电话联络我。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Opsi & Alternatif)
    Exercise(
        id = "u53_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p1_m10_1", "或", "huò", "atau"),
            MatchPairItem("u53_s4_p1_m10_2", "或者", "huòzhě", "ataupun"),
            MatchPairItem("u53_s4_p1_m3", "邮件", "yóujiàn", "email surel"),
            MatchPairItem("u53_s4_p1_m4", "联络", "liánluò", "menghubungi")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (然后 -> kemudian setelah itu)
    Exercise(
        id = "u53_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "然后",
        targetPinyin = "ránhòu",
        targetTranslation = "kemudian",
        correctAnswer = "kemudian",
        audioToSpeak = "然后",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_opt1", "kemudian", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s4_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Daftar data dulu baru masuk ruang ujian.)
    Exercise(
        id = "u53_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong daftar info terlebih dahulu, kemudian baru masuk ruangan ujian.",
        targetHanzi = "请 先 登记 信息 ， 然后 再 进 考场 。",
        targetPinyin = "Qǐng xiān dēngjì xìnxī , ránhòu zài jìn kǎochǎng .",
        wordChips = listOf("请:Qǐng", "先:xiān", "登记:dēngjì", "信息:xìnxī", "，:,", "然后:ránhòu", "再:zài", "进:jìn", "考场:kǎochǎng", "。:."),
        correctAnswer = "请,先,登记,信息,，,然后,再,进,考场,。",
        audioToSpeak = "请大家先在总服务台登记好身份信息，然后再前往三楼考场。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemudian & Hingga)
    Exercise(
        id = "u53_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p2_m1", "然后", "ránhòu", "kemudian"),
            MatchPairItem("u53_s4_p2_m2", "直到", "zhídào", "hingga saat"),
            MatchPairItem("u53_s4_p2_m3_1", "登记", "dēngjì", "mendaftar"),
            MatchPairItem("u53_s4_p2_m4", "深夜", "shēnyè", "larut malam")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (kemudian -> ránhòu)
    Exercise(
        id = "u53_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian / setelah itu",
        sentenceWithBlank = "然后 (________)",
        targetHanzi = "然后",
        targetPinyin = "ránhòu",
        correctAnswer = "ranhou",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "然后"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Diskusi akademik terus berjalan sampai larut malam.",
        targetHanzi = "学术 研讨 一直 持续 到 直到 深夜 。",
        targetPinyin = "Xuéshù yántǎo yìzhí chíxù dào zhídào shēnyè .",
        wordChips = listOf("学术:Xuéshù", "研讨:yántǎo", "一直:yìzhí", "持续:chíxù", "到:dào", "直到:zhídào", "深夜:shēnyè", "。:."),
        correctAnswer = "学术,研讨,一直,持续,到,直到,深夜,。",
        illustrationRes = 0,
        audioToSpeak = "大家热烈的学术交流讨论一直持续到深夜，直到熄灯才依依不舍散去。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 完 早饭 ， 然后 我们 出发 去 车站 。",
        targetPinyin = "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .",
        targetTranslation = "Selesai sarapan, baru kemudian kita berangkat ke stasiun.",
        correctAnswer = "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .\\n吃 完 早饭 ， 然后 我们 出发 去 车站 。",
        options = listOf(
            "Chī wán zǎofàn , ránhòu wǒmen chūfā qù chēzhàn .\\n吃 完 早饭 ， 然后 我们 出发 去 车站 。",
            "Yǐn bì chénmíng , suíhòu shīshēng dòngshēn fù yìzhàn .\\n饮 毕 晨茗 ， 随后 师生 动身 赴 驿站 。",
            "Yòng bà zǎodiǎn , jǐnjiē zhòngyǒu qǐchéng wǎng mǎtóu .\\n用 罢 早点 ， 紧接 众友 启程 往 码头 。"
        ),
        audioToSpeak = "吃完早饭，然后我们出发去车站。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (直到 -> hingga sampai larut)
    Exercise(
        id = "u53_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直到",
        targetPinyin = "zhídào",
        targetTranslation = "hingga",
        correctAnswer = "hingga",
        audioToSpeak = "直到",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_opt7_1", "hingga", "", R.drawable.ic_moon_night, true),
            PictureOption("u53_s4_p2_opt7_2", "matahari", "", R.drawable.ic_sun_noon, false),
            PictureOption("u53_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u53_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (hingga -> zhídào)
    Exercise(
        id = "u53_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga / sampai dengan",
        sentenceWithBlank = "直到 (________)",
        targetHanzi = "直到",
        targetPinyin = "zhídào",
        correctAnswer = "zhidao",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "直到"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Membaca di perpustakaan sampai tutup pintu.)
    Exercise(
        id = "u53_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membaca buku di perpustakaan hingga waktu tutup pintu.",
        targetHanzi = "他 在 图书馆 看书 直到 闭馆 关门 。",
        targetPinyin = "Tā zài túshūguǎn kànshū zhídào bìguǎn guānmén .",
        wordChips = listOf("他:Tā", "在:zài", "图书馆:túshūguǎn", "看书:kànshū", "直到:zhídào", "闭馆:bìguǎn", "关门:guānmén", "。:."),
        correctAnswer = "他,在,图书馆,看书,直到,闭馆,关门,。",
        audioToSpeak = "他在图书馆看书直到闭馆关门。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Langkah & Batas Waktu)
    Exercise(
        id = "u53_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p2_m10_1", "然后", "ránhòu", "setelah itu"),
            MatchPairItem("u53_s4_p2_m10_2", "直到", "zhídào", "hingga batas"),
            MatchPairItem("u53_s4_p2_m3", "早饭", "zǎofàn", "sarapan"),
            MatchPairItem("u53_s4_p2_m4", "关门", "guānmén", "tutup pintu")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Eksklusi, Koreksi Asumsi, Fakta Sejati & Evaluasi Bab 53 (除了, 以为, 其实, 其他)
# =========================================================================
k5_p1_q4 = make_keys("chule")
k5_p1_q8 = make_keys("yiwei")
k5_p2_q4 = make_keys("qishi")
k5_p2_q8 = make_keys("qita")

check_tokens("除了 生病 请假 ， 同学 全部 准时 到齐 。", "Chúle shēngbìng qǐngjià , tóngxué quánbù zhǔnshí dàoqí .")
check_tokens("他 以为 面试 很 难 ， 实际 挺 轻松 。", "Tā yǐwéi miànshì hěn nán , shíjì tǐng qīngsōng .")
check_tokens("我 原来 以为 你 已经 坐 车 回家 了 。", "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .")
check_tokens("吾 起初 料想 阁下 业已 乘 车 返舍 矣 。", "Wú qǐchū liàoxiǎng géxià yèyǐ chéng chē fǎnshè yǐ .")
check_tokens("余 本来 猜度 诸公 尽皆 踏 途 归家 罢 。", "Yú běnlái cāiduó zhūgōng jìnjiē tà tú guījiā ba .")
check_tokens("除了 法定 节日 ， 这 家 商店 每天 营业 。", "Chúle fǎdìng jiérì , zhè jiā shāngdiàn měitiān yíngyè .")

check_tokens("以为 语法 复杂 ， 其实 规律 相当 生动 。", "Yǐwéi yǔfǎ fùzá , qíshí guīlǜ xiāngdāng shēngdòng .")
check_tokens("大楼 其他 办公室 都 已经 熄灯 锁门 。", "Dàlóu qítā bàngōngshì dōu yǐjīng xīdēng suǒmén .")
check_tokens("看着 复杂 ， 其实 掌握 起来 非常 容易 。", "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .")
check_tokens("视之 纷乱 ， 实则 领会 开来 极其 顺当 。", "Shìzhī fēnluàn , shízé lǐnghuì kāilái jíqí shùndang .")
check_tokens("观其 繁琐 ， 实情 参透 期间 分外 简易 。", "Guānqí fánsuǒ , shíqíng cāntòu qījiān fènwài jiǎnyì .")
check_tokens("你 还有 其他 的 疑问 想 提问 吗 ？", "Nǐ háiyǒu qítā de yíwèn xiǎng tíwèn ma ?")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (除了 -> selain di samping itu)
    Exercise(
        id = "u53_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        targetTranslation = "selain",
        correctAnswer = "selain",
        audioToSpeak = "除了",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_opt1", "selain", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u53_s5_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u53_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Selain izin sakit semua hadir tepat waktu.)
    Exercise(
        id = "u53_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain izin sakit, seluruh siswa tepat waktu hadir lengkap.",
        targetHanzi = "除了 生病 请假 ， 同学 全部 准时 到齐 。",
        targetPinyin = "Chúle shēngbìng qǐngjià , tóngxué quánbù zhǔnshí dàoqí .",
        wordChips = listOf("除了:Chúle", "生病:shēngbìng", "请假:qǐngjià", "，:,", "同学:tóngxué", "全部:quánbù", "准时:zhǔnshí", "到齐:dàoqí", "。:."),
        correctAnswer = "除了,生病,请假,，,同学,全部,准时,到齐,。",
        audioToSpeak = "除了极少数几位生病的同学请假，全班大部分人都到齐了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Selain & Mengira Keliru)
    Exercise(
        id = "u53_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p1_m1", "除了", "chúle", "selain"),
            MatchPairItem("u53_s5_p1_m2", "以为", "yǐwéi", "mengira keliru"),
            MatchPairItem("u53_s5_p1_m3", "到齐", "dàoqí", "hadir lengkap"),
            MatchPairItem("u53_s5_p1_m4", "轻松", "qīngsōng", "santai rileks")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (selain -> chúle)
    Exercise(
        id = "u53_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain / di samping itu",
        sentenceWithBlank = "除了 (________)",
        targetHanzi = "除了",
        targetPinyin = "chúle",
        correctAnswer = "chule",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "除了"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia kira wawancara sulit, faktanya amat santai.",
        targetHanzi = "他 以为 面试 很 难 ， 实际 挺 轻松 。",
        targetPinyin = "Tā yǐwéi miànshì hěn nán , shíjì tǐng qīngsōng .",
        wordChips = listOf("他:Tā", "以为:yǐwéi", "面试:miànshì", "很:hěn", "难:nán", "，:,", "实际:shíjì", "挺:tǐng", "轻松:qīngsōng", "。:."),
        correctAnswer = "他,以为,面试,很,难,，,实际,挺,轻松,。",
        illustrationRes = 0,
        audioToSpeak = "他原本以为这次面试题目会非常难，没想到实际氛围很轻松。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 原来 以为 你 已经 坐 车 回家 了 。",
        targetPinyin = "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .",
        targetTranslation = "Saya kira tadinya kamu sudah naik mobil pulang.",
        correctAnswer = "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .\\n我 原来 以为 你 已经 坐 车 回家 了 。",
        options = listOf(
            "Wǒ yuánlái yǐwéi nǐ yǐjīng zuò chē huíjiā le .\\n我 原来 以为 你 已经 坐 车 回家 了 。",
            "Wú qǐchū liàoxiǎng géxià yèyǐ chéng chē fǎnshè yǐ .\\n吾 起初 料想 阁下 业已 乘 车 返舍 矣 。",
            "Yú běnlái cāiduó zhūgōng jìnjiē tà tú guījiā ba .\\n余 本来 猜度 诸公 尽皆 踏 途 归家 罢 。"
        ),
        audioToSpeak = "我原来以为你已经坐车回家了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (以为 -> mengira keliru asumsi)
    Exercise(
        id = "u53_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以为",
        targetPinyin = "yǐwéi",
        targetTranslation = "mengira",
        correctAnswer = "mengira",
        audioToSpeak = "以为",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_opt7_1", "mengira", "", R.drawable.art_body_face, true),
            PictureOption("u53_s5_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u53_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u53_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mengira -> yǐwéi)
    Exercise(
        id = "u53_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengira keliru / menyangka",
        sentenceWithBlank = "以为 (________)",
        targetHanzi = "以为",
        targetPinyin = "yǐwéi",
        correctAnswer = "yiwei",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "以为"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Selain libur resmi toko ini buka tiap hari.)
    Exercise(
        id = "u53_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain hari libur resmi, toko ini beroperasi setiap hari.",
        targetHanzi = "除了 法定 节日 ， 这 家 商店 每天 营业 。",
        targetPinyin = "Chúle fǎdìng jiérì , zhè jiā shāngdiàn měitiān yíngyè .",
        wordChips = listOf("除了:Chúle", "法定:fǎdìng", "节日:jiérì", "，:,", "这:zhè", "家:jiā", "商店:shāngdiàn", "每天:měitiān", "营业:yíngyè", "。:."),
        correctAnswer = "除了,法定,节日,，,这,家,商店,每天,营业,。",
        audioToSpeak = "除了法定节日，这家商店每天营业。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Selain & Menyangka)
    Exercise(
        id = "u53_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p1_m10_1", "除了", "chúle", "selain itu"),
            MatchPairItem("u53_s5_p1_m10_2", "以为", "yǐwéi", "mengira salah"),
            MatchPairItem("u53_s5_p1_m3", "营业", "yíngyè", "beroperasi buka"),
            MatchPairItem("u53_s5_p1_m4", "节日", "jiérì", "hari libur raya")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (其实 -> sebenarnya faktanya)
    Exercise(
        id = "u53_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        targetTranslation = "sebenarnya",
        correctAnswer = "sebenarnya",
        audioToSpeak = "其实",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_opt1", "sebenarnya", "", R.drawable.ic_edu_study, true),
            PictureOption("u53_s5_p2_opt2", "jam", "", R.drawable.ic_clock_analog, false),
            PictureOption("u53_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u53_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kira tata bahasa rumit padahal kaidah hidup.)
    Exercise(
        id = "u53_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengira tata bahasa rumit, nyatanya kaidahnya cukup hidup.",
        targetHanzi = "以为 语法 复杂 ， 其实 规律 相当 生动 。",
        targetPinyin = "Yǐwéi yǔfǎ fùzá , qíshí guīlǜ xiāngdāng shēngdòng .",
        wordChips = listOf("以为:Yǐwéi", "语法:yǔfǎ", "复杂:fùzá", "，:,", "其实:qíshí", "规律:guīlǜ", "相当:xiāngdāng", "生动:shēngdòng", "。:."),
        correctAnswer = "以为,语法,复杂,，,其实,规律,相当,生动,。",
        audioToSpeak = "很多人以为汉语语法复杂难学，其实掌握了核心规律就非常生动。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Faktanya & Yang Lain)
    Exercise(
        id = "u53_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p2_m1", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u53_s5_p2_m2", "其他", "qítā", "yang lainnya"),
            MatchPairItem("u53_s5_p2_m3_1", "规律", "guīlǜ", "kaidah pola"),
            MatchPairItem("u53_s5_p2_m4", "锁门", "suǒmén", "kunci pintu")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (sebenarnya -> qíshí)
    Exercise(
        id = "u53_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya / faktanya",
        sentenceWithBlank = "其实 (________)",
        targetHanzi = "其实",
        targetPinyin = "qíshí",
        correctAnswer = "qishi",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "其实"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u53_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua kantor lain di gedung sudah padam dan kunci pintu.",
        targetHanzi = "大楼 其他 办公室 都 已经 熄灯 锁门 。",
        targetPinyin = "Dàlóu qítā bàngōngshì dōu yǐjīng xīdēng suǒmén .",
        wordChips = listOf("大楼:Dàlóu", "其他:qítā", "办公室:bàngōngshì", "都:dōu", "已经:yǐjīng", "熄灯:xīdēng", "锁门:suǒmén", "。:."),
        correctAnswer = "大楼,其他,办公室,都,已经,熄灯,锁门,。",
        illustrationRes = 0,
        audioToSpeak = "除了一号会议室正在研讨，大楼其他所有的办公室都已经熄灯锁门。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u53_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看着 复杂 ， 其实 掌握 起来 非常 容易 。",
        targetPinyin = "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .",
        targetTranslation = "Tampak rumit, sebenarnya dikuasai sangatlah mudah.",
        correctAnswer = "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .\\n看着 复杂 ， 其实 掌握 起来 非常 容易 。",
        options = listOf(
            "Kànzhe fùzá , qíshí zhǎngwò qǐlai fēicháng róngyì .\\n看着 复杂 ， 其实 掌握 起来 非常 容易 。",
            "Shìzhī fēnluàn , shízé lǐnghuì kāilái jíqí shùndang .\\n视之 纷乱 ， 实则 领会 开来 极其 顺当 。",
            "Guānqí fánsuǒ , shíqíng cāntòu qījiān fènwài jiǎnyì .\\n观其 繁琐 ， 实情 参透 期间 分外 简易 。"
        ),
        audioToSpeak = "看着复杂，其实掌握起来非常容易。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (其他 -> yang lain / lainnya)
    Exercise(
        id = "u53_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        targetTranslation = "lainnya",
        correctAnswer = "lainnya",
        audioToSpeak = "其他",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_opt7_1", "lainnya", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u53_s5_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u53_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u53_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (yang lain -> qítā)
    Exercise(
        id = "u53_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang lain / lainnya",
        sentenceWithBlank = "其他 (________)",
        targetHanzi = "其他",
        targetPinyin = "qítā",
        correctAnswer = "qita",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "其他"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Apakah kamu masih ada pertanyaan lain?)
    Exercise(
        id = "u53_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu apakah masih ada keraguan lain yang ingin ditanyakan?",
        targetHanzi = "你 还有 其他 的 疑问 想 提问 吗 ？",
        targetPinyin = "Nǐ háiyǒu qítā de yíwèn xiǎng tíwèn ma ?",
        wordChips = listOf("你:Nǐ", "还有:háiyǒu", "其他:qítā", "的:de", "疑问:yíwèn", "想:xiǎng", "提问:tíwèn", "吗:ma", "？:?"),
        correctAnswer = "你,还有,其他,的,疑问,想,提问,吗,？",
        audioToSpeak = "你还有其他的疑问想提问吗？"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hubungan Logika Bab 53)
    Exercise(
        id = "u53_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p2_m10_1", "不但", "búdàn", "bukan hanya"),
            MatchPairItem("u53_s5_p2_m10_2", "而且", "érqiě", "bahkan serta"),
            MatchPairItem("u53_s5_p2_m3", "其实", "qíshí", "sebenarnya"),
            MatchPairItem("u53_s5_p2_m4", "其他", "qítā", "yang lain")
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
    file_path = os.path.join(base_dir, f"Bab53Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab53Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab53Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 53 Stage 1 to 5 data files generated successfully!")
