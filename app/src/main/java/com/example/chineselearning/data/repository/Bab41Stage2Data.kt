package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab41Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (页 -> halaman)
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
            PictureOption("u41_s2_p1_opt1", "halaman", "", R.drawable.art_edu_notebook, true),
            PictureOption("u41_s2_p1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u41_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Semua serempak baca paragraf 3.)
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
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Paragraf & Halaman)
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
    ),

    // 4. Soal 4: Ketik Pinyin (paragraf -> duàn)
    Exercise(
        id = "u41_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paragraf / petikan",
        sentenceWithBlank = "段 (________)",
        targetHanzi = "段",
        targetPinyin = "duàn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "段"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 段 话 写 得 非常 深刻 生动 。",
        targetPinyin = "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .",
        targetTranslation = "Paragraf ini ditulis sangat mendalam dan memikat.",
        correctAnswer = "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .\n这 段 话 写 得 非常 深刻 生动 。",
        options = listOf(
            "Zhè duàn huà xiě de fēicháng shēnkè shēngdòng .\n这 段 话 写 得 非常 深刻 生动 。",
            "Zhè shǒu shī xiě de fēicháng yōuměi shūqíng .\n这 首 诗 写 得 非常 优美 抒情 。",
            "Nà piān wén xiě de fēicháng zhēnshí dòngrén .\n那 篇 文 写 得 非常 真实 动人 。"
        ),
        audioToSpeak = "这段话写得非常深刻生动。"
    ),

    // 7. Soal 7: Pilihan Gambar (段 -> paragraf)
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
            PictureOption("u41_s2_p1_opt7_1", "paragraf", "", R.drawable.art_edu_notebook, true),
            PictureOption("u41_s2_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s2_p1_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (halaman -> yè)
    Exercise(
        id = "u41_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halaman",
        sentenceWithBlank = "页 (________)",
        targetHanzi = "页",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "页"
    ),

    // 9. Soal 9: Susun Kalimat (Buku cerita ini ada seratus halaman.)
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
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Paragraf & Halaman)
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
    )
)

val bab41Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (对话 -> dialog percakapan)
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
    ),

    // 2. Soal 2: Susun Kalimat (Dua orang berdialog memakai bahasa Mandarin.)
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
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dialog & Berbicara)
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
    ),

    // 4. Soal 4: Ketik Pinyin (dialog -> duìhuà)
    Exercise(
        id = "u41_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dialog percakapan",
        sentenceWithBlank = "对话 (________)",
        targetHanzi = "对话",
        targetPinyin = "duìhuà",
        correctAnswer = "duihua",
        keyboardKeys = listOf("d", "u", "i", "h", "a", "e", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "对话"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 来 练习 汉语 情境 对话 。",
        targetPinyin = "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .",
        targetTranslation = "Mari kita berlatih dialog percakapan bahasa Mandarin.",
        correctAnswer = "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .\n我们 一起 来 练习 汉语 情境 对话 。",
        options = listOf(
            "Wǒmen yìqǐ lái liànxí Hànyǔ qíngjìng duìhuà .\n我们 一起 来 练习 汉语 情境 对话 。",
            "Tāmen yìqǐ lái biǎoyǎn Yīngyǔ wǔtái xìjù .\n他们 一起 来 表演 英语 舞台 戏剧 。",
            "Dàjiā yìqǐ lái tǎolùn shùxué nántí dá'àn .\n大家 一起 来 讨论 数学 难题 答案 。"
        ),
        audioToSpeak = "我们一起来练习汉语情境对话。"
    ),

    // 7. Soal 7: Pilihan Gambar (讲 -> menerangkan / berbicara)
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
    ),

    // 8. Soal 8: Ketik Pinyin (berbicara -> jiǎng)
    Exercise(
        id = "u41_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / menjelaskan",
        sentenceWithBlank = "讲 (________)",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "讲"
    ),

    // 9. Soal 9: Susun Kalimat (Kakek sering bercerita sejarah kepada kami.)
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
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dialog & Menerangkan)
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
    )
)
