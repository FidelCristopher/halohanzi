#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Generator for Bab 41 Kotlin Data Files (Stage 1 to Stage 5)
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
# STAGE 1: Unit Kebahasaan & Struktur Kalimat (语言, 词典, 句, 句子)
# =========================================================================
k1_p1_q4 = make_keys("yuyan")
k1_p1_q8 = make_keys("cidian")
k1_p2_q4 = make_keys("ju")
k1_p2_q8 = make_keys("juzi")

check_tokens("学习 新 语言 能 开阔 视野 。", "Xuéxí xīn yǔyán néng kāikuò shìyě .")
check_tokens("这 本 汉英 词典 非常 有用 。", "Zhè běn Hàn-Yīng cídiǎn fēicháng yǒuyòng .")
check_tokens("汉语 是 一 门 优美 的 语言 。", "Hànyǔ shì yì mén yōuměi de yǔyán .")
check_tokens("英语 是 一 门 广泛 的 语言 。", "Yīngyǔ shì yì mén guǎngfàn de yǔyán .")
check_tokens("法语 是 一 门 浪漫 的 语言 。", "Fǎyǔ shì yì mén làngmàn de yǔyán .")
check_tokens("学习 词汇 的 时候 查 词典 。", "Xuéxí cíhuì de shíhou chá cídiǎn .")

check_tokens("请 用 这个 新 词 造 句 。", "Qǐng yòng zhège xīn cí zào jù .")
check_tokens("这个 句子 的 语法 结构 很 严密 。", "Zhège jùzi de yǔfǎ jiégòu hěn yánmì .")
check_tokens("他 说 了 一 句 感人 的 话 。", "Tā shuō le yí jù gǎnrén de huà .")
check_tokens("他 写 了 一 篇 优秀 的 文 。", "Tā xiě le yì piān yōuxiù de wén .")
check_tokens("他 唱 了 一 首 动听 的 歌 。", "Tā chàng le yì shǒu dòngtīng de gē .")
check_tokens("把 每 个 句子 写 得 很 工整 。", "Bǎ měi gè jùzi xiě de hěn gōngzhěng .")

stages[1] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (语言 -> bahasa)
    Exercise(
        id = "u41_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s1_p1_opt1", "bahasa", "", R.drawable.ic_comm_speak, true),
            PictureOption("u41_s1_p1_opt2", "kamus", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u41_s1_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s1_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Belajar bahasa baru membuka wawasan.)
    Exercise(
        id = "u41_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mempelajari bahasa baru bisa membuka wawasan kita.",
        targetHanzi = "学习 新 语言 能 开阔 视野 。",
        targetPinyin = "Xuéxí xīn yǔyán néng kāikuò shìyě .",
        wordChips = listOf("学习:xuéxí", "新:xīn", "语言:yǔyán", "能:néng", "开阔:kāikuò", "视野:shìyě", "。:."),
        correctAnswer = "学习,新,语言,能,开阔,视野,。",
        audioToSpeak = "学习一门新的外语能够开阔我们的文化视野。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bahasa & Kamus)
    Exercise(
        id = "u41_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s1_p1_m1", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s1_p1_m2", "词典", "cídiǎn", "kamus bahasa"),
            MatchPairItem("u41_s1_p1_m3", "汉英", "Hàn-Yīng", "Mandarin-Inggris"),
            MatchPairItem("u41_s1_p1_m4", "有用", "yǒuyòng", "sangat berguna")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (bahasa -> yǔyán)
    Exercise(
        id = "u41_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa",
        sentenceWithBlank = "语言 (________)",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        correctAnswer = "yuyan",
        keyboardKeys = {k1_p1_q4},
        audioToSpeak = "语言"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamus Mandarin-Inggris ini sangat berguna.",
        targetHanzi = "这 本 汉英 词典 非常 有用 。",
        targetPinyin = "Zhè běn Hàn-Yīng cídiǎn fēicháng yǒuyòng .",
        wordChips = listOf("这:zhè", "本:běn", "汉英:Hàn-Yīng", "词典:cídiǎn", "非常:fēicháng", "有用:yǒuyòng", "。:."),
        correctAnswer = "这,本,汉英,词典,非常,有用,。",
        illustrationRes = 0,
        audioToSpeak = "这本现代汉英词典对汉语学习者很有用。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 是 一 门 优美 的 语言 。",
        targetPinyin = "Hànyǔ shì yì mén yōuměi de yǔyán .",
        targetTranslation = "Bahasa Mandarin adalah sebuah bahasa yang indah.",
        correctAnswer = "Hànyǔ shì yì mén yōuměi de yǔyán .\\n汉语 是 一 门 优美 的 语言 。",
        options = listOf(
            "Hànyǔ shì yì mén yōuměi de yǔyán .\\n汉语 是 一 门 优美 的 语言 。",
            "Yīngyǔ shì yì mén guǎngfàn de yǔyán .\\n英语 是 一 门 广泛 的 语言 。",
            "Fǎyǔ shì yì mén làngmàn de yǔyán .\\n法语 是 一 门 浪漫 的 语言 。"
        ),
        audioToSpeak = "汉语是一门优美的语言。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (词典 -> kamus)
    Exercise(
        id = "u41_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus",
        correctAnswer = "kamus",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s1_p1_opt7_1", "kamus", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u41_s1_p1_opt7_2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u41_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kamus -> cídiǎn)
    Exercise(
        id = "u41_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus bahasa",
        sentenceWithBlank = "词典 (________)",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        correctAnswer = "cidian",
        keyboardKeys = {k1_p1_q8},
        audioToSpeak = "词典"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saat belajar kosakata sering buka kamus.)
    Exercise(
        id = "u41_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika belajar kosakata sering memeriksa kamus.",
        targetHanzi = "学习 词汇 的 时候 查 词典 。",
        targetPinyin = "Xuéxí cíhuì de shíhou chá cídiǎn .",
        wordChips = listOf("学习:xuéxí", "词汇:cíhuì", "的:de", "时候:shíhou", "查:chá", "词典:cídiǎn", "。:."),
        correctAnswer = "学习,词汇,的,时候,查,词典,。",
        audioToSpeak = "学习词汇的时候查词典。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bahasa & Kamus)
    Exercise(
        id = "u41_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s1_p1_m10_1", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s1_p1_m10_2", "词典", "cídiǎn", "kamus"),
            MatchPairItem("u41_s1_p1_m3", "词汇", "cíhuì", "kosakata"),
            MatchPairItem("u41_s1_p1_m4", "汉语", "Hànyǔ", "bahasa Mandarin")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (句子 -> kalimat)
    Exercise(
        id = "u41_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        targetTranslation = "kalimat",
        correctAnswer = "kalimat",
        audioToSpeak = "句子",
        pictureOptions = listOf(
            PictureOption("u41_s1_p2_opt1", "kalimat", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u41_s1_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s1_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Pakai kata baru ini buat kalimat.)
    Exercise(
        id = "u41_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong gunakan kata baru ini untuk membuat kalimat.",
        targetHanzi = "请 用 这个 新 词 造 句 。",
        targetPinyin = "Qǐng yòng zhège xīn cí zào jù .",
        wordChips = listOf("请:qǐng", "用:yòng", "这个:zhège", "新:xīn", "词:cí", "造:zào", "句:jù", "。:."),
        correctAnswer = "请,用,这个,新,词,造,句,。",
        audioToSpeak = "请你用刚刚学过的这个新词造一句话。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Satuan Kalimat & Kalimat Lengkap)
    Exercise(
        id = "u41_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s1_p2_m1", "句", "jù", "kalimat (satuan)"),
            MatchPairItem("u41_s1_p2_m2", "句子", "jùzi", "kalimat lengkap"),
            MatchPairItem("u41_s1_p2_m3", "语法", "yǔfǎ", "tata bahasa"),
            MatchPairItem("u41_s1_p2_m4", "造句", "zàojù", "membuat kalimat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (satuan kalimat -> jù)
    Exercise(
        id = "u41_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalimat (satuan)",
        sentenceWithBlank = "句 (________)",
        targetHanzi = "句",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = {k1_p2_q4},
        audioToSpeak = "句"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Struktur tata bahasa kalimat ini sangat rapi.",
        targetHanzi = "这个 句子 的 语法 结构 很 严密 。",
        targetPinyin = "Zhège jùzi de yǔfǎ jiégòu hěn yánmì .",
        wordChips = listOf("这个:zhège", "句子:jùzi", "的:de", "语法:yǔfǎ", "结构:jiégòu", "很:hěn", "严密:yánmì", "。:."),
        correctAnswer = "这个,句子,的,语法,结构,很,严密,。",
        illustrationRes = 0,
        audioToSpeak = "这个句子的语法结构非常清晰严密。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说 了 一 句 感人 的 话 。",
        targetPinyin = "Tā shuō le yí jù gǎnrén de huà .",
        targetTranslation = "Dia mengucapkan satu kalimat yang menyentuh.",
        correctAnswer = "Tā shuō le yí jù gǎnrén de huà .\\n他 说 了 一 句 感人 的 话 。",
        options = listOf(
            "Tā shuō le yí jù gǎnrén de huà .\\n他 说 了 一 句 感人 的 话 。",
            "Tā xiě le yì piān yōuxiù de wén .\\n他 写 了 一 篇 优秀 的 文 。",
            "Tā chàng le yì shǒu dòngtīng de gē .\\n他 唱 了 一 首 动听 的 歌 。"
        ),
        audioToSpeak = "他说了一句感人的话。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (句 -> satuan kalimat)
    Exercise(
        id = "u41_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句",
        targetPinyin = "jù",
        targetTranslation = "kalimat",
        correctAnswer = "kalimat",
        audioToSpeak = "句",
        pictureOptions = listOf(
            PictureOption("u41_s1_p2_opt7_1", "kalimat", "", R.drawable.ic_comm_speak, true),
            PictureOption("u41_s1_p2_opt7_2", "buku", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u41_s1_p2_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s1_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (kalimat -> jùzi)
    Exercise(
        id = "u41_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalimat",
        sentenceWithBlank = "句子 (________)",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        correctAnswer = "juzi",
        keyboardKeys = {k1_p2_q8},
        audioToSpeak = "句子"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Tulis setiap kalimat dengan rapi.)
    Exercise(
        id = "u41_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tulis setiap kalimat dengan sangat rapi.",
        targetHanzi = "把 每 个 句子 写 得 很 工整 。",
        targetPinyin = "Bǎ měi gè jùzi xiě de hěn gōngzhěng .",
        wordChips = listOf("把:bǎ", "每:měi", "个:gè", "句子:jùzi", "写:xiě", "得:de", "很:hěn", "工整:gōngzhěng", "。:."),
        correctAnswer = "把,每,个,句子,写,得,很,工整,。",
        audioToSpeak = "把每个句子写得很工整。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kalimat)
    Exercise(
        id = "u41_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s1_p2_m10_1", "句", "jù", "kalimat (satuan)"),
            MatchPairItem("u41_s1_p2_m10_2", "句子", "jùzi", "kalimat"),
            MatchPairItem("u41_s1_p2_m3", "结构", "jiégòu", "struktur"),
            MatchPairItem("u41_s1_p2_m4", "工整", "gōngzhěng", "rapi")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 2: Paragraf, Halaman & Dialog Percakapan (段, 页, 对话, 讲)
# =========================================================================
k2_p1_q4 = make_keys("duan")
k2_p1_q8 = make_keys("ye")
k2_p2_q4 = make_keys("duihua")
k2_p2_q8 = make_keys("jiang")

check_tokens("请 大家 齐读 课文 第 三 段 。", "Qǐng dàjiā qídú kèwén dì sān duàn .")
check_tokens("请 大家 把 书本 翻 到 第十 页 。", "Qǐng dàjiā bǎ shūběn fān dào dìshí yè .")
check_tokens("这 段 话 写 得 非常 深刻 生动 。", "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .")
check_tokens("这 首 诗 写 得 非常 优美 抒情 。", "Zhè shǒu shī xiě de fēicháng yōuměi shūqíng .")
check_tokens("那 篇 文 写 得 非常 真实 动人 。", "Nà piān wén xiě de fēicháng zhēnshí dòngrén .")
check_tokens("这 本 故事 书 一共 有 一百 页 。", "Zhè běn gùshi shū yígòng yǒu yìbǎi yè .")

check_tokens("两 个 人 用 中文 进行 对话 。", "Liǎng gè rén yòng Zhōngwén jìnxíng duìhuà .")
check_tokens("老师 在 黑板 前 生动 地 讲 课文 。", "Lǎoshī zài hēibǎn qián shēngdòng de jiǎng kèwén .")
check_tokens("我们 一起 来 练习 汉语 情境 对话 。", "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .")
check_tokens("他们 一起 来 表演 英语 舞台 戏剧 。", "Tāmen yìqǐ lái biǎoyǎn Yīngyǔ wǔtái xìjù .")
check_tokens("大家 一起 来 讨论 数学 难题 答案 。", "Dàjiā yìqǐ lái tǎolùn shùxué nántí dá'àn .")
check_tokens("爷爷 经常 给 我们 讲 历史 故事 。", "Yéye jīngcháng gěi wǒmen jiǎng lìshǐ gùshi .")

stages[2] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (页 -> halaman)
    Exercise(
        id = "u41_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "页",
        targetPinyin = "yè",
        targetTranslation = "halaman",
        correctAnswer = "halaman",
        audioToSpeak = "页",
        pictureOptions = listOf(
            PictureOption("u41_s2_p1_opt1", "halaman", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u41_s2_p1_opt2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u41_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Semua serempak baca paragraf 3.)
    Exercise(
        id = "u41_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong semua membaca serentak paragraf ketiga teks bacaan.",
        targetHanzi = "请 大家 齐读 课文 第 三 段 。",
        targetPinyin = "Qǐng dàjiā qídú kèwén dì sān duàn .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "齐读:qídú", "课文:kèwén", "第:dì", "三:sān", "段:duàn", "。:."),
        correctAnswer = "请,大家,齐读,课文,第,三,段,。",
        audioToSpeak = "请同学们齐声朗读课文的第三自然段。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Paragraf & Halaman)
    Exercise(
        id = "u41_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s2_p1_m1", "段", "duàn", "paragraf / petikan"),
            MatchPairItem("u41_s2_p1_m2", "页", "yè", "halaman"),
            MatchPairItem("u41_s2_p1_m3", "教材", "jiàocái", "bahan ajar"),
            MatchPairItem("u41_s2_p1_m4", "朗读", "lǎngdú", "membaca nyaring")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (paragraf -> duàn)
    Exercise(
        id = "u41_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paragraf / petikan",
        sentenceWithBlank = "段 (________)",
        targetHanzi = "段",
        targetPinyin = "duàn",
        correctAnswer = "duan",
        keyboardKeys = {k2_p1_q4},
        audioToSpeak = "段"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buka buku pelajaran ke halaman sepuluh.",
        targetHanzi = "请 大家 把 书本 翻 到 第十 页 。",
        targetPinyin = "Qǐng dàjiā bǎ shūběn fān dào dìshí yè .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "把:bǎ", "书本:shūběn", "翻:fān", "到:dào", "第十:dìshí", "页:yè", "。:."),
        correctAnswer = "请,大家,把,书本,翻,到,第十,页,。",
        illustrationRes = 0,
        audioToSpeak = "请大家把手中的教材翻到第五十六页。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 段 话 写 得 非常 深刻 生动 。",
        targetPinyin = "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .",
        targetTranslation = "Paragraf ini ditulis sangat mendalam dan memikat.",
        correctAnswer = "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .\\n这 段 话 写 得 非常 深刻 生动 。",
        options = listOf(
            "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .\\n这 段 话 写 得 非常 深刻 生动 。",
            "Zhè shǒu shī xiě de fēicháng yōuměi shūqíng .\\n这 首 诗 写 得 非常 优美 抒情 。",
            "Nà piān wén xiě de fēicháng zhēnshí dòngrén .\\n那 篇 文 写 得 非常 真实 动人 。"
        ),
        audioToSpeak = "这段话写得非常深刻生动。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (段 -> paragraf)
    Exercise(
        id = "u41_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "段",
        targetPinyin = "duàn",
        targetTranslation = "paragraf",
        correctAnswer = "paragraf",
        audioToSpeak = "段",
        pictureOptions = listOf(
            PictureOption("u41_s2_p1_opt7_1", "paragraf", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u41_s2_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s2_p1_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (halaman -> yè)
    Exercise(
        id = "u41_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halaman",
        sentenceWithBlank = "页 (________)",
        targetHanzi = "页",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = {k2_p1_q8},
        audioToSpeak = "页"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Buku cerita ini ada seratus halaman.)
    Exercise(
        id = "u41_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku cerita ini totalnya ada seratus halaman.",
        targetHanzi = "这 本 故事 书 一共 有 一百 页 。",
        targetPinyin = "Zhè běn gùshi shū yígòng yǒu yìbǎi yè .",
        wordChips = listOf("这:zhè", "本:běn", "故事:gùshi", "书:shū", "一共:yígòng", "有:yǒu", "一百:yìbǎi", "页:yè", "。:."),
        correctAnswer = "这,本,故事,书,一共,有,一百,页,。",
        audioToSpeak = "这本故事书一共有上一百页。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Paragraf & Halaman)
    Exercise(
        id = "u41_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s2_p1_m10_1", "段", "duàn", "paragraf"),
            MatchPairItem("u41_s2_p1_m10_2", "页", "yè", "halaman"),
            MatchPairItem("u41_s2_p1_m3", "翻到", "fāndào", "membuka ke"),
            MatchPairItem("u41_s2_p1_m4", "故事书", "gùshishū", "buku cerita")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (对话 -> dialog percakapan)
    Exercise(
        id = "u41_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对话",
        targetPinyin = "duìhuà",
        targetTranslation = "dialog percakapan",
        correctAnswer = "dialog percakapan",
        audioToSpeak = "对话",
        pictureOptions = listOf(
            PictureOption("u41_s2_p2_opt1", "dialog percakapan", "", R.drawable.ic_comm_speak, true),
            PictureOption("u41_s2_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s2_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dua orang berdialog memakai bahasa Mandarin.)
    Exercise(
        id = "u41_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua orang berdialog menggunakan bahasa Mandarin.",
        targetHanzi = "两 个 人 用 中文 进行 对话 。",
        targetPinyin = "Liǎng gè rén yòng Zhōngwén jìnxíng duìhuà .",
        wordChips = listOf("两:liǎng", "个:gè", "人:rén", "用:yòng", "中文:Zhōngwén", "进行:jìnxíng", "对话:duìhuà", "。:."),
        correctAnswer = "两,个,人,用,中文,进行,对话,。",
        audioToSpeak = "两个人正在用流利的中文进行情境对话。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dialog & Berbicara)
    Exercise(
        id = "u41_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s2_p2_m1", "对话", "duìhuà", "dialog percakapan"),
            MatchPairItem("u41_s2_p2_m2", "讲", "jiǎng", "berbicara / menerangkan"),
            MatchPairItem("u41_s2_p2_m3", "流利", "liúlì", "lancar"),
            MatchPairItem("u41_s2_p2_m4", "生动", "shēngdòng", "memikat")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (dialog -> duìhuà)
    Exercise(
        id = "u41_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dialog percakapan",
        sentenceWithBlank = "对话 (________)",
        targetHanzi = "对话",
        targetPinyin = "duìhuà",
        correctAnswer = "duihua",
        keyboardKeys = {k2_p2_q4},
        audioToSpeak = "对话"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru di depan papan tulis menerangkan teks pelajaran.",
        targetHanzi = "老师 在 黑板 前 生动 地 讲 课文 。",
        targetPinyin = "Lǎoshī zài hēibǎn qián shēngdòng de jiǎng kèwén .",
        wordChips = listOf("老师:lǎoshī", "在:zài", "黑板:hēibǎn", "前:qián", "生动:shēngdòng", "地:de", "讲:jiǎng", "课文:kèwén", "。:."),
        correctAnswer = "老师,在,黑板,前,生动,地,讲,课文,。",
        illustrationRes = 0,
        audioToSpeak = "汉语老师在黑板前生动地讲这篇课文。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 来 练习 汉语 情境 对话 。",
        targetPinyin = "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .",
        targetTranslation = "Mari kita berlatih dialog percakapan bahasa Mandarin.",
        correctAnswer = "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .\\n我们 一起 来 练习 汉语 情境 对话 。",
        options = listOf(
            "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .\\n我们 一起 来 练习 汉语 情境 对话 。",
            "Tāmen yìqǐ lái biǎoyǎn Yīngyǔ wǔtái xìjù .\\n他们 一起 来 表演 英语 舞台 戏剧 。",
            "Dàjiā yìqǐ lái tǎolùn shùxué nántí dá'àn .\\n大家 一起 来 讨论 数学 难题 答案 。"
        ),
        audioToSpeak = "我们一起来练习汉语情境对话。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (讲 -> menerangkan / berbicara)
    Exercise(
        id = "u41_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        targetTranslation = "menerangkan",
        correctAnswer = "menerangkan",
        audioToSpeak = "讲",
        pictureOptions = listOf(
            PictureOption("u41_s2_p2_opt7_1", "menerangkan", "", R.drawable.art_person_guru, true),
            PictureOption("u41_s2_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s2_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (berbicara -> jiǎng)
    Exercise(
        id = "u41_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / menjelaskan",
        sentenceWithBlank = "讲 (________)",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        correctAnswer = "jiang",
        keyboardKeys = {k2_p2_q8},
        audioToSpeak = "讲"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kakek sering bercerita sejarah kepada kami.)
    Exercise(
        id = "u41_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek sering menceritakan kisah sejarah kepada kami.",
        targetHanzi = "爷爷 经常 给 我们 讲 历史 故事 。",
        targetPinyin = "Yéye jīngcháng gěi wǒmen jiǎng lìshǐ gùshi .",
        wordChips = listOf("爷爷:yéye", "经常:jīngcháng", "给:gěi", "我们:wǒmen", "讲:jiǎng", "历史:lìshǐ", "故事:gùshi", "。:."),
        correctAnswer = "爷爷,经常,给,我们,讲,历史,故事,。",
        audioToSpeak = "爷爷经常给我们讲历史故事。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dialog & Menerangkan)
    Exercise(
        id = "u41_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s2_p2_m10_1", "对话", "duìhuà", "dialog"),
            MatchPairItem("u41_s2_p2_m10_2", "讲", "jiǎng", "berbicara / cerita"),
            MatchPairItem("u41_s2_p2_m3", "情境", "qíngjìng", "situasi"),
            MatchPairItem("u41_s2_p2_m4", "历史", "lìshǐ", "sejarah")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 3: Respons, Penjelasan & Daya Simak (回答, 听说, 清楚, 懂得)
# =========================================================================
k3_p1_q4 = make_keys("huida")
k3_p1_q8 = make_keys("tingshuo")
k3_p2_q4 = make_keys("qingchu")
k3_p2_q8 = make_keys("dongde")

check_tokens("他 自信 地 回答 了 老师 的 问题 。", "Tā zìxìn de huídá le lǎoshī de wèntí .")
check_tokens("我 听说 暑假 会 来 很多 学生 。", "Wǒ tīngshuō shǔjià huì lái hěnduō xuésheng .")
check_tokens("这个 难 题 被 他 正确 回答 了 。", "Zhège nán tí bèi tā zhèngquè huídá le .")
check_tokens("那个 问 题 被 他 仔细 解答 了 。", "Nàge wèn tí bèi tā zǐxì jiědá le .")
check_tokens("这 个 疑 问 被 他 清楚 说明 了 。", "Zhè gè yí wèn bèi tā qīngchu shuōmíng le .")
check_tokens("我 听说 他 下个月 准备 去 留学 。", "Wǒ tīngshuō tā xiàgeyùe zhǔnbèi qù liúxué .")

check_tokens("广播 声音 很 清楚 ， 大家 都 听懂 了 。", "Guǎngbō shēngyīn hěn qīngchu , dàjiā dōu tīngdǒng le .")
check_tokens("经历 困难 后 ， 我们 懂得 友谊 可贵 。", "Jīnglì kùnnan hòu , wǒmen dǒngde yǒuyì kěguì .")
check_tokens("黑板 上 的 汉字 写 得 非常 清楚 。", "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .")
check_tokens("白纸 上 的 拼音 记 得 非常 完整 。", "Báizhǐ shang de pīnyīn jì de fēicháng wánzhěng .")
check_tokens("课本 上 的 词汇 标 得 非常 醒目 。", "Kèběn shang de cíhuì biāo de fēicháng xǐngmù .")
check_tokens("他 很 懂得 怎样 去 尊重 别人 。", "Tā hěn dǒngde zěnyàng qù zūnzhòng biérén .")

stages[3] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (回答 -> menjawab)
    Exercise(
        id = "u41_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回答",
        targetPinyin = "huídá",
        targetTranslation = "menjawab",
        correctAnswer = "menjawab",
        audioToSpeak = "回答",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_opt1", "menjawab", "", R.drawable.art_person_murid, true),
            PictureOption("u41_s3_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Dia percaya diri menjawab soal guru.)
    Exercise(
        id = "u41_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia percaya diri menjawab pertanyaan guru.",
        targetHanzi = "他 自信 地 回答 了 老师 的 问题 。",
        targetPinyin = "Tā zìxìn de huídá le lǎoshī de wèntí .",
        wordChips = listOf("他:tā", "自信:zìxìn", "地:de", "回答:huídá", "了:le", "老师:lǎoshī", "的:de", "问题:wèntí", "。:."),
        correctAnswer = "他,自信,地,回答,了,老师,的,问题,。",
        audioToSpeak = "他充满自信地回答了老师提出来的问题。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menjawab & Mendengar Kabar)
    Exercise(
        id = "u41_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p1_m1", "回答", "huídá", "menjawab"),
            MatchPairItem("u41_s3_p1_m2", "听说", "tīngshuō", "kabarnya mendengar"),
            MatchPairItem("u41_s3_p1_m3", "自信", "zìxìn", "percaya diri"),
            MatchPairItem("u41_s3_p1_m4", "放假", "fàngjià", "libur")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (menjawab -> huídá)
    Exercise(
        id = "u41_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjawab",
        sentenceWithBlank = "回答 (________)",
        targetHanzi = "回答",
        targetPinyin = "huídá",
        correctAnswer = "huida",
        keyboardKeys = {k3_p1_q4},
        audioToSpeak = "回答"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya dengar liburan nanti akan datang banyak siswa.",
        targetHanzi = "我 听说 暑假 会 来 很多 学生 。",
        targetPinyin = "Wǒ tīngshuō shǔjià huì lái hěnduō xuésheng .",
        wordChips = listOf("我:wǒ", "听说:tīngshuō", "暑假:shǔjià", "会:huì", "来:lái", "很多:hěnduō", "学生:xuésheng", "。:."),
        correctAnswer = "我,听说,暑假,会,来,很多,学生,。",
        illustrationRes = 0,
        audioToSpeak = "我听说今年暑假会有很多留学生来访。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 难 题 被 他 正确 回答 了 。",
        targetPinyin = "Zhège nán tí bèi tā zhèngquè huídá le .",
        targetTranslation = "Soal sulit ini dijawab dengan tepat olehnya.",
        correctAnswer = "Zhège nán tí bèi tā zhèngquè huídá le .\\n这个 难 题 被 他 正确 回答 了 。",
        options = listOf(
            "Zhège nán tí bèi tā zhèngquè huídá le .\\n这个 难 题 被 他 正确 回答 了 。",
            "Nàge wèn tí bèi tā zǐxì jiědá le .\\n那个 问 题 被 他 仔细 解答 了 。",
            "Zhè gè yí wèn bèi tā qīngchu shuōmíng le .\\n这 个 疑 问 被 他 清楚 说明 了 。"
        ),
        audioToSpeak = "这个难题被他正确回答了。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (听说 -> mendengar kabar)
    Exercise(
        id = "u41_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听说",
        targetPinyin = "tīngshuō",
        targetTranslation = "kabarnya",
        correctAnswer = "kabarnya",
        audioToSpeak = "听说",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_opt7_1", "kabarnya", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s3_p1_opt7_2", "bicara", "", R.drawable.ic_comm_speak, false),
            PictureOption("u41_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mendengar kabar -> tīngshuō)
    Exercise(
        id = "u41_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabarnya / konon",
        sentenceWithBlank = "听说 (________)",
        targetHanzi = "听说",
        targetPinyin = "tīngshuō",
        correctAnswer = "tingshuo",
        keyboardKeys = {k3_p1_q8},
        audioToSpeak = "听说"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Saya dengar dia bulan depan mau kuliah luar negeri.)
    Exercise(
        id = "u41_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mendengar kabar dia bulan depan berencana kuliah ke luar negeri.",
        targetHanzi = "我 听说 他 下个月 准备 去 留学 。",
        targetPinyin = "Wǒ tīngshuō tā xiàgeyùe zhǔnbèi qù liúxué .",
        wordChips = listOf("我:wǒ", "听说:tīngshuō", "他:tā", "下个月:xiàgeyùe", "准备:zhǔnbèi", "去:qù", "留学:liúxué", "。:."),
        correctAnswer = "我,听说,他,下个月,准备,去,留学,。",
        audioToSpeak = "我听说他下个月准备去留学。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menjawab & Kabar)
    Exercise(
        id = "u41_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p1_m10_1", "回答", "huídá", "menjawab"),
            MatchPairItem("u41_s3_p1_m10_2", "听说", "tīngshuō", "kabarnya mendengar"),
            MatchPairItem("u41_s3_p1_m3", "正确", "zhèngquè", "tepat benar"),
            MatchPairItem("u41_s3_p1_m4", "留学", "liúxué", "kuliah luar negeri")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (清楚 -> jelas)
    Exercise(
        id = "u41_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        targetTranslation = "jelas",
        correctAnswer = "jelas",
        audioToSpeak = "清楚",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_opt1", "jelas", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s3_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s3_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Suara radio sangat jelas, semua paham.)
    Exercise(
        id = "u41_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara radio sangat jelas, semua orang paham.",
        targetHanzi = "广播 声音 很 清楚 ， 大家 都 听懂 了 。",
        targetPinyin = "Guǎngbō shēngyīn hěn qīngchu , dàjiā dōu tīngdǒng le .",
        wordChips = listOf("广播:guǎngbō", "声音:shēngyīn", "很:hěn", "清楚:qīngchu", "，:,", "大家:dàjiā", "都:dōu", "听懂:tīngdǒng", "了:le", "。:."),
        correctAnswer = "广播,声音,很,清楚,，,大家,都,听懂,了,。",
        audioToSpeak = "广播里的声音非常清楚，大家都听明白了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jelas & Memahami)
    Exercise(
        id = "u41_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p2_m1", "清楚", "qīngchu", "jelas / gamblang"),
            MatchPairItem("u41_s3_p2_m2", "懂得", "dǒngde", "memahami makna"),
            MatchPairItem("u41_s3_p2_m3", "可贵", "kěguì", "sangat berharga"),
            MatchPairItem("u41_s3_p2_m4", "广播", "guǎngbō", "siaran radio")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (jelas -> qīngchu)
    Exercise(
        id = "u41_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas",
        sentenceWithBlank = "清楚 (________)",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        correctAnswer = "qingchu",
        keyboardKeys = {k3_p2_q4},
        audioToSpeak = "清楚"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lewat kesulitan kita baru memahami berharganya persahabatan.",
        targetHanzi = "经历 困难 后 ， 我们 懂得 友谊 可贵 。",
        targetPinyin = "Jīnglì kùnnan hòu , wǒmen dǒngde yǒuyì kěguì .",
        wordChips = listOf("经历:jīnglì", "困难:kùnnan", "后:hòu", "，:,", "我们:wǒmen", "懂得:dǒngde", "友谊:yǒuyì", "可贵:kěguì", "。:."),
        correctAnswer = "经历,困难,后,，,我们,懂得,友谊,可贵,。",
        illustrationRes = 0,
        audioToSpeak = "经历过困难之后，我们才懂得友谊的可贵。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "黑板 上 的 汉字 写 得 非常 清楚 。",
        targetPinyin = "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .",
        targetTranslation = "Tulisan hanzi di papan tulis sangat jelas.",
        correctAnswer = "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .\\n黑板 上 的 汉字 写 得 非常 清楚 。",
        options = listOf(
            "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .\\n黑板 上 的 汉字 写 得 非常 清楚 。",
            "Báizhǐ shang de pīnyīn jì de fēicháng wánzhěng .\\n白纸 上 的 拼音 记 得 非常 完整 。",
            "Kèběn shang de cíhuì biāo de fēicháng xǐngmù .\\n课本 上 的 词汇 标 得 非常 醒目 。"
        ),
        audioToSpeak = "黑板上的汉字写得非常清楚。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (懂得 -> memahami makna)
    Exercise(
        id = "u41_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懂得",
        targetPinyin = "dǒngde",
        targetTranslation = "memahami makna",
        correctAnswer = "memahami makna",
        audioToSpeak = "懂得",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_opt7_1", "memahami makna", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u41_s3_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s3_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (memahami -> dǒngde)
    Exercise(
        id = "u41_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memahami makna",
        sentenceWithBlank = "懂得 (________)",
        targetHanzi = "懂得",
        targetPinyin = "dǒngde",
        correctAnswer = "dongde",
        keyboardKeys = {k3_p2_q8},
        audioToSpeak = "懂得"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia sangat paham cara menghormati orang lain.)
    Exercise(
        id = "u41_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat paham bagaimana menghormati orang lain.",
        targetHanzi = "他 很 懂得 怎样 去 尊重 别人 。",
        targetPinyin = "Tā hěn dǒngde zěnyàng qù zūnzhòng biérén .",
        wordChips = listOf("他:tā", "很:hěn", "懂得:dǒngde", "怎样:zěnyàng", "去:qù", "尊重:zūnzhòng", "别人:biérén", "。:."),
        correctAnswer = "他,很,懂得,怎样,去,尊重,别人,。",
        audioToSpeak = "他很懂得怎样去尊重别人。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jelas & Memahami)
    Exercise(
        id = "u41_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p2_m10_1", "清楚", "qīngchu", "jelas"),
            MatchPairItem("u41_s3_p2_m10_2", "懂得", "dǒngde", "memahami"),
            MatchPairItem("u41_s3_p2_m3", "黑板", "hēibǎn", "papan tulis"),
            MatchPairItem("u41_s3_p2_m4", "尊重", "zūnzhòng", "menghormati")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 4: Pemahaman Mendalam & Peningkatan Kemahiran (明白, 了解, 提高, 水平)
# =========================================================================
k4_p1_q4 = make_keys("mingbai")
k4_p1_q8 = make_keys("liaojie")
k4_p2_q4 = make_keys("tigao")
k4_p2_q8 = make_keys("shuiping")

check_tokens("听 完 讲解 ， 大家 终于 彻底 明白 了 。", "Tīng wán jiǎngjiě , dàjiā zhōngyú chèdǐ míngbai le .")
check_tokens("我 想 深入 了解 中国 的 历史 文化 。", "Wǒ xiǎng shēnrù liǎojiě Zhōngguó de lìshǐ wénhuà .")
check_tokens("你 明白 这 句 话 的 意思 吗 ？", "Nǐ míngbai zhè jù huà de yìsi ma ?")
check_tokens("你 懂得 这 首 歌 的 含义 吗 ？", "Nǐ dǒngde zhè shǒu gē de hányì ma ?")
check_tokens("你 清楚 这 篇 文 的 主旨 吗 ？", "Nǐ qīngchu zhè piān wén de zhǔzhǐ ma ?")
check_tokens("通过 阅读 我们 能 了解 大千 世界 。", "Tōngguò yuèdú wǒmen néng liǎojiě dàqiān shìjiè .")

check_tokens("每天 朗读 能 显著 提高 听力 水平 。", "Měitiān lǎngdú néng xiǎnzhù tígāo tīnglì shuǐpíng .")
check_tokens("经过 努力 ， 她 的 汉语 水平 提高 了 。", "Jīngguò nǔlì , tā de Hànyǔ shuǐpíng tígāo le .")
check_tokens("他 的 口语 表达 水平 提高 得 很 快 。", "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .")
check_tokens("她 的 听力 理解 能力 进步 得 很 快 。", "Tā de tīnglì lǐjiě nénglì jìnbù de hěn kuài .")
check_tokens("他 的 写作 逻辑 思维 发展 得 很 快 。", "Tā de xiězuò luóji sīwéi fāzhǎn de hěn kuài .")
check_tokens("我们 要 努力 学习 提高 考试 成绩 。", "Wǒmen yào nǔlì xuéxí tígāo kǎoshì chéngjì .")

stages[4] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (明白 -> paham / mengerti)
    Exercise(
        id = "u41_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明白",
        targetPinyin = "míngbai",
        targetTranslation = "paham",
        correctAnswer = "paham",
        audioToSpeak = "明白",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_opt1", "paham", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s4_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Mendengar penjelasan semua akhirnya paham.)
    Exercise(
        id = "u41_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar penjelasan, semua orang akhirnya paham tuntas.",
        targetHanzi = "听 完 讲解 ， 大家 终于 彻底 明白 了 。",
        targetPinyin = "Tīng wán jiǎngjiě , dàjiā zhōngyú chèdǐ míngbai le .",
        wordChips = listOf("听:tīng", "完:wán", "讲解:jiǎngjiě", "，:,", "大家:dàjiā", "终于:zhōngyú", "彻底:chèdǐ", "明白:míngbai", "了:le", "。:."),
        correctAnswer = "听,完,讲解,，,大家,终于,彻底,明白,了,。",
        audioToSpeak = "听完老师的细致讲解，大家终于彻底明白了。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Paham & Mengenal Baik)
    Exercise(
        id = "u41_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p1_m1", "明白", "míngbai", "paham / mengerti"),
            MatchPairItem("u41_s4_p1_m2", "了解", "liǎojiě", "mengenal baik"),
            MatchPairItem("u41_s4_p1_m3", "传统", "chuántǒng", "tradisional"),
            MatchPairItem("u41_s4_p1_m4", "讲解", "jiǎngjiě", "penjelasan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (paham -> míngbai)
    Exercise(
        id = "u41_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paham / mengerti",
        sentenceWithBlank = "明白 (________)",
        targetHanzi = "明白",
        targetPinyin = "míngbai",
        correctAnswer = "mingbai",
        keyboardKeys = {k4_p1_q4},
        audioToSpeak = "明白"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin mengenal lebih dalam sejarah dan budaya Tiongkok.",
        targetHanzi = "我 想 深入 了解 中国 的 历史 文化 。",
        targetPinyin = "Wǒ xiǎng shēnrù liǎojiě Zhōngguó de lìshǐ wénhuà .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "深入:shēnrù", "了解:liǎojiě", "中国:Zhōngguó", "的:de", "历史:lìshǐ", "文化:wénhuà", "。:."),
        correctAnswer = "我,想,深入,了解,中国,的,历史,文化,。",
        illustrationRes = 0,
        audioToSpeak = "我想更多地深入了解中国传统历史与文化。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 明白 这 句 话 的 意思 吗 ？",
        targetPinyin = "Nǐ míngbai zhè jù huà de yìsi ma ?",
        targetTranslation = "Apakah kamu paham arti kalimat ini?",
        correctAnswer = "Nǐ míngbai zhè jù huà de yìsi ma ?\\n你 明白 这 句 话 的 意思 吗 ？",
        options = listOf(
            "Nǐ míngbai zhè jù huà de yìsi ma ?\\n你 明白 这 句 话 的 意思 吗 ？",
            "Nǐ dǒngde zhè shǒu gē de hányì ma ?\\n你 懂得 这 首 歌 的 含义 吗 ？",
            "Nǐ qīngchu zhè piān wén de zhǔzhǐ ma ?\\n你 清楚 这 篇 文 的 主旨 吗 ？"
        ),
        audioToSpeak = "你明白这句话的意思吗？"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (了解 -> mengenal baik)
    Exercise(
        id = "u41_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        targetTranslation = "mengenal baik",
        correctAnswer = "mengenal baik",
        audioToSpeak = "了解",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_opt7_1", "mengenal baik", "", R.drawable.art_person_guru, true),
            PictureOption("u41_s4_p1_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (mengenal baik -> liǎojiě)
    Exercise(
        id = "u41_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal baik",
        sentenceWithBlank = "了解 (________)",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        correctAnswer = "liaojie",
        keyboardKeys = {k4_p1_q8},
        audioToSpeak = "了解"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Lewat membaca kita bisa mengenal dunia.)
    Exercise(
        id = "u41_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat membaca kita dapat mengenal dunia luas.",
        targetHanzi = "通过 阅读 我们 能 了解 大千 世界 。",
        targetPinyin = "Tōngguò yuèdú wǒmen néng liǎojiě dàqiān shìjiè .",
        wordChips = listOf("通过:tōngguò", "阅读:yuèdú", "我们:wǒmen", "能:néng", "了解:liǎojiě", "大千:dàqiān", "世界:shìjiè", "。:."),
        correctAnswer = "通过,阅读,我们,能,了解,大千,世界,。",
        audioToSpeak = "通过阅读我们能了解大千世界。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Paham & Mengenal)
    Exercise(
        id = "u41_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p1_m10_1", "明白", "míngbai", "paham"),
            MatchPairItem("u41_s4_p1_m10_2", "了解", "liǎojiě", "mengenal baik"),
            MatchPairItem("u41_s4_p1_m3", "阅读", "yuèdú", "membaca"),
            MatchPairItem("u41_s4_p1_m4", "历史", "lìshǐ", "sejarah")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (提高 -> meningkatkan)
    Exercise(
        id = "u41_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提高",
        targetPinyin = "tígāo",
        targetTranslation = "meningkatkan",
        correctAnswer = "meningkatkan",
        audioToSpeak = "提高",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_opt1", "meningkatkan", "", R.drawable.ic_edu_exam_test, true),
            PictureOption("u41_s4_p2_opt2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s4_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s4_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Tiap hari membaca lantang menaikkan pendengaran.)
    Exercise(
        id = "u41_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membaca lantang tiap hari bisa meningkatkan kemahiran mendengar.",
        targetHanzi = "每天 朗读 能 显著 提高 听力 水平 。",
        targetPinyin = "Měitiān lǎngdú néng xiǎnzhù tígāo tīnglì shuǐpíng .",
        wordChips = listOf("每天:měitiān", "朗读:lǎngdú", "能:néng", "显著:xiǎnzhù", "提高:tígāo", "听力:tīnglì", "水平:shuǐpíng", "。:."),
        correctAnswer = "每天,朗读,能,显著,提高,听力,水平,。",
        audioToSpeak = "每天坚持大声朗读能够显著提高听力水平。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Meningkatkan & Kemahiran)
    Exercise(
        id = "u41_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p2_m1", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s4_p2_m2", "水平", "shuǐpíng", "tingkat kemahiran"),
            MatchPairItem("u41_s4_p2_m3", "刻苦", "kèkǔ", "tekun ulet"),
            MatchPairItem("u41_s4_p2_m4", "训练", "xùnliàn", "latihan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (meningkatkan -> tígāo)
    Exercise(
        id = "u41_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meningkatkan",
        sentenceWithBlank = "提高 (________)",
        targetHanzi = "提高",
        targetPinyin = "tígāo",
        correctAnswer = "tigao",
        keyboardKeys = {k4_p2_q4},
        audioToSpeak = "提高"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lewat kerja keras, kemahiran bahasa Mandarinnya meningkat.",
        targetHanzi = "经过 努力 ， 她 的 汉语 水平 提高 了 。",
        targetPinyin = "Jīngguò nǔlì , tā de Hànyǔ shuǐpíng tígāo le .",
        wordChips = listOf("经过:jīngguò", "努力:nǔlì", "，:,", "她:tā", "的:de", "汉语:Hànyǔ", "水平:shuǐpíng", "提高:tígāo", "了:le", "。:."),
        correctAnswer = "经过,努力,，,她,的,汉语,水平,提高,了,。",
        illustrationRes = 0,
        audioToSpeak = "经过半年的刻苦训练，她的汉语水平大有长进。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 口语 表达 水平 提高 得 很 快 。",
        targetPinyin = "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .",
        targetTranslation = "Kemampuan berbicara dia meningkat dengan cepat.",
        correctAnswer = "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .\\n他 的 口语 表达 水平 提高 得 很 快 。",
        options = listOf(
            "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .\\n他 的 口语 表达 水平 提高 得 很 快 。",
            "Tā de tīnglì lǐjiě nénglì jìnbù de hěn kuài .\\n她 的 听力 理解 能力 进步 得 很 快 。",
            "Tā de xiězuò luóji sīwéi fāzhǎn de hěn kuài .\\n他 的 写作 逻辑 思维 发展 得 很 快 。"
        ),
        audioToSpeak = "他的口语表达水平提高得很快。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (水平 -> tingkat kemahiran)
    Exercise(
        id = "u41_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水平",
        targetPinyin = "shuǐpíng",
        targetTranslation = "tingkat kemahiran",
        correctAnswer = "tingkat kemahiran",
        audioToSpeak = "水平",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_opt7_1", "tingkat kemahiran", "", R.drawable.ic_edu_exam_test, true),
            PictureOption("u41_s4_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s4_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (tingkat kemahiran -> shuǐpíng)
    Exercise(
        id = "u41_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kemahiran",
        sentenceWithBlank = "水平 (________)",
        targetHanzi = "水平",
        targetPinyin = "shuǐpíng",
        correctAnswer = "shuiping",
        keyboardKeys = {k4_p2_q8},
        audioToSpeak = "水平"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Kita harus belajar giat menaikkan nilai ujian.)
    Exercise(
        id = "u41_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus belajar giat untuk menaikkan nilai ujian.",
        targetHanzi = "我们 要 努力 学习 提高 考试 成绩 。",
        targetPinyin = "Wǒmen yào nǔlì xuéxí tígāo kǎoshì chéngjì .",
        wordChips = listOf("我们:wǒmen", "要:yào", "努力:nǔlì", "学习:xuéxí", "提高:tígāo", "考试:kǎoshì", "成绩:chéngjì", "。:."),
        correctAnswer = "我们,要,努力,学习,提高,考试,成绩,。",
        audioToSpeak = "我们要努力学习提高考试成绩。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Naik & Kemahiran)
    Exercise(
        id = "u41_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p2_m10_1", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s4_p2_m10_2", "水平", "shuǐpíng", "kemahiran"),
            MatchPairItem("u41_s4_p2_m3", "表达", "biǎodá", "ekspresi tutur"),
            MatchPairItem("u41_s4_p2_m4", "成绩", "chéngjì", "nilai prestasi")
        )
    )"""
    ]
}

# =========================================================================
# STAGE 5: Latihan Intensif, Riset Kamus & Evaluasi Bab 41 (练, 练习, 查, 外语)
# =========================================================================
k5_p1_q4 = make_keys("lian")
k5_p1_q8 = make_keys("lianxi")
k5_p2_q4 = make_keys("cha")
k5_p2_q8 = make_keys("waiyu")

check_tokens("爷爷 每天 早晨 在 公园 里 练 太极拳 。", "Yéye měitiān zǎochen zài gōngyuán lǐ liàn tàijíquán .")
check_tokens("做完 练习 题 能 巩固 课堂 所 学 。", "Zuòwán liànxí tí néng gǒnggù kètáng suǒ xué .")
check_tokens("这个 发音 练习 对 初学者 很 关键 。", "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .")
check_tokens("那份 语法 试题 对 复习者 很 重要 。", "Nàfèn yǔfǎ shìtí duì fùxízhě hěn zhòngyào .")
check_tokens("这种 听说 训练 对 留学生 很 实用 。", "Zhèzhǒng tīngshuō xùnliàn duì liúxuéshēng hěn shíyòng .")
check_tokens("他 每天 晚上 认真 练习 写 汉字 。", "Tā měitiān wǎnshang rènzhēn liànxí xiě Hànzì .")

check_tokens("遇到 生词 可以 上网 查 其 意思 。", "Yùdào shēngcí kěyǐ shàngwǎng chá qí yìsi .")
check_tokens("掌握 一 门 外语 对 求职 很有 帮助 。", "Zhǎngwò yì mén wàiyǔ duì qiúzhí hěnyǒu bāngzhù .")
check_tokens("很多 年轻人 能 流利 讲 两 门 外语 。", "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .")
check_tokens("很多 大学生 能 熟练 读 两 部 名著 。", "Hěnduō dàxuéshēng néng shúliàn dú liǎng bù míngzhù .")
check_tokens("很多 研究员 能 自如 写 两 篇 论文 。", "Hěnduō yánjiūyuán néng zìrú xiě liǎng piān lùnwén .")
check_tokens("翻开 这 本 字典 查 这个 读音 。", "Fānkāi zhè běn zìdiǎn chá zhège dúyīn .")

stages[5] = {
    "p1": [
        f"""    // 1. Soal 1: Pilihan Gambar (练 -> melatih)
    Exercise(
        id = "u41_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练",
        targetPinyin = "liàn",
        targetTranslation = "melatih",
        correctAnswer = "melatih",
        audioToSpeak = "练",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_opt1", "melatih", "", R.drawable.art_child_boy, true),
            PictureOption("u41_s5_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s5_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Kakek tiap pagi di taman melatih taiji.)
    Exercise(
        id = "u41_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek setiap pagi di taman berlatih taiji.",
        targetHanzi = "爷爷 每天 早晨 在 公园 里 练 太极拳 。",
        targetPinyin = "Yéye měitiān zǎochen zài gōngyuán lǐ liàn tàijíquán .",
        wordChips = listOf("爷爷:yéye", "每天:měitiān", "早晨:zǎochen", "在:zài", "公园:gōngyuán", "里:lǐ", "练:liàn", "太极拳:tàijíquán", "。:."),
        correctAnswer = "爷爷,每天,早晨,在,公园,里,练,太极拳,。",
        audioToSpeak = "每天清晨爷爷都会在小公园里练太极拳。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Melatih & Lembar Latihan)
    Exercise(
        id = "u41_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p1_m1", "练", "liàn", "melatih"),
            MatchPairItem("u41_s5_p1_m2", "练习", "liànxí", "lembar latihan"),
            MatchPairItem("u41_s5_p1_m3", "巩固", "gǒnggù", "memperkuat"),
            MatchPairItem("u41_s5_p1_m4", "太极拳", "tàijíquán", "senam taiji")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (melatih -> liàn)
    Exercise(
        id = "u41_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melatih",
        sentenceWithBlank = "练 (________)",
        targetHanzi = "练",
        targetPinyin = "liàn",
        correctAnswer = "lian",
        keyboardKeys = {k5_p1_q4},
        audioToSpeak = "练"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengerjakan latihan menguatkan apa yang dipelajari.",
        targetHanzi = "做完 练习 题 能 巩固 课堂 所 学 。",
        targetPinyin = "Zuòwán liànxí tí néng gǒnggù kètáng suǒ xué .",
        wordChips = listOf("做完:zuòwán", "练习:liànxí", "题:tí", "能:néng", "巩固:gǒnggù", "课堂:kètáng", "所:suǒ", "学:xué", "。:."),
        correctAnswer = "做完,练习,题,能,巩固,课堂,所,学,。",
        illustrationRes = 0,
        audioToSpeak = "做完书后的练习题有助于巩固课堂所学。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 发音 练习 对 初学者 很 关键 。",
        targetPinyin = "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .",
        targetTranslation = "Latihan pelafalan ini sangat krusial bagi pemula.",
        correctAnswer = "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .\\n这个 发音 练习 对 初学者 很 关键 。",
        options = listOf(
            "Zhège fāyīn liànxí duì chūxuézhě hěn guānjiàn .\\n这个 发音 练习 对 初学者 很 关键 。",
            "Nàfèn yǔfǎ shìtí duì fùxízhě hěn zhòngyào .\\n那份 语法 试题 对 复习者 很 重要 。",
            "Zhèzhǒng tīngshuō xùnliàn duì liúxuéshēng hěn shíyòng .\\n这种 听说 训练 对 留学生 很 实用 。"
        ),
        audioToSpeak = "这个发音练习对初学者很关键。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (练习 -> latihan)
    Exercise(
        id = "u41_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "练习",
        targetPinyin = "liànxí",
        targetTranslation = "latihan",
        correctAnswer = "latihan",
        audioToSpeak = "练习",
        pictureOptions = listOf(
            PictureOption("u41_s5_p1_opt7_1", "latihan", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u41_s5_p1_opt7_2", "pensil", "", R.drawable.ic_edu_pen_pencil, false),
            PictureOption("u41_s5_p1_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (latihan -> liànxí)
    Exercise(
        id = "u41_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latihan",
        sentenceWithBlank = "练习 (________)",
        targetHanzi = "练习",
        targetPinyin = "liànxí",
        correctAnswer = "lianxi",
        keyboardKeys = {k5_p1_q8},
        audioToSpeak = "练习"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Dia rajin berlatih menulis hanzi setiap malam.)
    Exercise(
        id = "u41_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia rajin berlatih menulis hanzi setiap malam.",
        targetHanzi = "他 每天 晚上 认真 练习 写 汉字 。",
        targetPinyin = "Tā měitiān wǎnshang rènzhēn liànxí xiě Hànzì .",
        wordChips = listOf("他:tā", "每天:měitiān", "晚上:wǎnshang", "认真:rènzhēn", "练习:liànxí", "写:xiě", "汉字:Hànzì", "。:."),
        correctAnswer = "他,每天,晚上,认真,练习,写,汉字,。",
        audioToSpeak = "他每天晚上认真练习写汉字。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Latihan)
    Exercise(
        id = "u41_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p1_m10_1", "练", "liàn", "melatih"),
            MatchPairItem("u41_s5_p1_m10_2", "练习", "liànxí", "berlatih"),
            MatchPairItem("u41_s5_p1_m3", "发音", "fāyīn", "pelafalan"),
            MatchPairItem("u41_s5_p1_m4", "初学者", "chūxuézhě", "pemula")
        )
    )"""
    ],
    "p2": [
        f"""    // 1. Soal 1: Pilihan Gambar (外语 -> bahasa asing)
    Exercise(
        id = "u41_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        targetTranslation = "bahasa asing",
        correctAnswer = "bahasa asing",
        audioToSpeak = "外语",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_opt1", "bahasa asing", "", R.drawable.ic_comm_speak, true),
            PictureOption("u41_s2_p2_opt2", "kamus", "", R.drawable.ic_edu_notebook, false),
            PictureOption("u41_s5_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    )""",
        f"""    // 2. Soal 2: Susun Kalimat (Ketemu kata baru cari artinya di internet.)
    Exercise(
        id = "u41_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menemui kata baru bisa mencari artinya di internet.",
        targetHanzi = "遇到 生词 可以 上网 查 其 意思 。",
        targetPinyin = "Yùdào shēngcí kěyǐ shàngwǎng chá qí yìsi .",
        wordChips = listOf("遇到:yùdào", "生词:shēngcí", "可以:kěyǐ", "上网:shàngwǎng", "查:chá", "其:qí", "意思:yìsi", "。:."),
        correctAnswer = "遇到,生词,可以,上网,查,其,意思,。",
        audioToSpeak = "遇到不理解的生词可以上网查一查其确切释义。"
    )""",
        f"""    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mencari Data & Bahasa Asing)
    Exercise(
        id = "u41_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p2_m1", "查", "chá", "memeriksa / mencari"),
            MatchPairItem("u41_s5_p2_m2", "外语", "wàiyǔ", "bahasa asing"),
            MatchPairItem("u41_s5_p2_m3", "生词", "shēngcí", "kosakata baru"),
            MatchPairItem("u41_s5_p2_m4", "帮助", "bāngzhù", "bantuan")
        )
    )""",
        f"""    // 4. Soal 4: Ketik Pinyin (mencari data -> chá)
    Exercise(
        id = "u41_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / mencari",
        sentenceWithBlank = "查 (________)",
        targetHanzi = "查",
        targetPinyin = "chá",
        correctAnswer = "cha",
        keyboardKeys = {k5_p2_q4},
        audioToSpeak = "查"
    )""",
        f"""    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menguasai bahasa asing sangat membantu untuk mencari kerja.",
        targetHanzi = "掌握 一 门 外语 对 求职 很有 帮助 。",
        targetPinyin = "Zhǎngwò yì mén wàiyǔ duì qiúzhí hěnyǒu bāngzhù .",
        wordChips = listOf("掌握:zhǎngwò", "一:yì", "门:mén", "外语:wàiyǔ", "对:duì", "求职:qiúzhí", "很有:hěnyǒu", "帮助:bāngzhù", "。:."),
        correctAnswer = "掌握,一,门,外语,对,求职,很有,帮助,。",
        illustrationRes = 0,
        audioToSpeak = "多掌握一门实用的外语对未来求职非常有帮助。"
    )""",
        f"""    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 年轻人 能 流利 讲 两 门 外语 。",
        targetPinyin = "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .",
        targetTranslation = "Banyak pemuda lancar berbicara dua bahasa asing.",
        correctAnswer = "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .\\n很多 年轻人 能 流利 讲 两 门 外语 。",
        options = listOf(
            "Hěnduō niánqīngrén néng liúlì jiǎng liǎng mén wàiyǔ .\\n很多 年轻人 能 流利 讲 两 门 外语 。",
            "Hěnduō dàxuéshēng néng shúliàn dú liǎng bù míngzhù .\\n很多 大学生 能 熟练 读 两 部 名著 。",
            "Hěnduō yánjiūyuán néng zìrú xiě liǎng piān lùnwén .\\n很多 研究员 能 自如 写 两 篇 论文 。"
        ),
        audioToSpeak = "很多年轻人能流利讲两门外语。"
    )""",
        f"""    // 7. Soal 7: Pilihan Gambar (查 -> memeriksa kamus)
    Exercise(
        id = "u41_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查",
        targetPinyin = "chá",
        targetTranslation = "memeriksa",
        correctAnswer = "memeriksa",
        audioToSpeak = "查",
        pictureOptions = listOf(
            PictureOption("u41_s5_p2_opt7_1", "memeriksa", "", R.drawable.ic_edu_notebook, true),
            PictureOption("u41_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s5_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    )""",
        f"""    // 8. Soal 8: Ketik Pinyin (bahasa asing -> wàiyǔ)
    Exercise(
        id = "u41_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa asing",
        sentenceWithBlank = "外语 (________)",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        correctAnswer = "waiyu",
        keyboardKeys = {k5_p2_q8},
        audioToSpeak = "外语"
    )""",
        f"""    // 9. Soal 9: Susun Kalimat (Buka kamus ini cek lafal katanya.)
    Exercise(
        id = "u41_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buka kamus ini untuk memeriksa pelafalan kata tersebut.",
        targetHanzi = "翻开 这 本 字典 查 这个 读音 。",
        targetPinyin = "Fānkāi zhè běn zìdiǎn chá zhège dúyīn .",
        wordChips = listOf("翻开:fānkāi", "这:zhè", "本:běn", "字典:zìdiǎn", "查:chá", "这个:zhège", "读音:dúyīn", "。:."),
        correctAnswer = "翻开,这,本,字典,查,这个,读音,。",
        audioToSpeak = "翻开这本字典查这个读音。"
    )""",
        f"""    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bahasa Asing & Kemahiran Bab 41)
    Exercise(
        id = "u41_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s5_p2_m10_1", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s5_p2_m10_2", "句子", "jùzi", "kalimat"),
            MatchPairItem("u41_s5_p2_m3", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s5_p2_m4", "外语", "wàiyǔ", "bahasa asing")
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
    file_path = os.path.join(base_dir, f"Bab41Stage{s_num}Data.kt")
    content = header + "\n"
    content += f"val bab41Stage{s_num}Part1Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p1"])
    content += "\n)\n\n"
    content += f"val bab41Stage{s_num}Part2Exercises = listOf(\n"
    content += ",\n\n".join(stages[s_num]["p2"])
    content += "\n)\n"
    
    with open(file_path, "w", encoding="utf-8") as f:
        f.write(content)
    print(f"Generated {file_path}")

print("All Bab 41 Stage 1 to 5 data files generated successfully!")
