package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab41Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (语言 -> bahasa)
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
            PictureOption("u41_s1_p1_opt2", "kamus", "", R.drawable.art_edu_notebook, false),
            PictureOption("u41_s1_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s1_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Belajar bahasa baru membuka wawasan.)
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
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bahasa & Kamus)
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
    ),

    // 4. Soal 4: Ketik Pinyin (bahasa -> yǔyán)
    Exercise(
        id = "u41_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa",
        sentenceWithBlank = "语言 (________)",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        correctAnswer = "yuyan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "语言"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 是 一 门 优美 的 语言 。",
        targetPinyin = "Hànyǔ shì yì mén yōuměi de yǔyán .",
        targetTranslation = "Bahasa Mandarin adalah sebuah bahasa yang indah.",
        correctAnswer = "Hànyǔ shì yì mén yōuměi de yǔyán .\n汉语 是 一 门 优美 的 语言 。",
        options = listOf(
            "Hànyǔ shì yì mén yōuměi de yǔyán .\n汉语 是 一 门 优美 的 语言 。",
            "Yīngyǔ shì yì mén guǎngfàn de yǔyán .\n英语 是 一 门 广泛 的 语言 。",
            "Fǎyǔ shì yì mén làngmàn de yǔyán .\n法语 是 一 门 浪漫 的 语言 。"
        ),
        audioToSpeak = "汉语是一门优美的语言。"
    ),

    // 7. Soal 7: Pilihan Gambar (词典 -> kamus)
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
            PictureOption("u41_s1_p1_opt7_1", "kamus", "", R.drawable.art_edu_notebook, true),
            PictureOption("u41_s1_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u41_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kamus -> cídiǎn)
    Exercise(
        id = "u41_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus bahasa",
        sentenceWithBlank = "词典 (________)",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        correctAnswer = "cidian",
        keyboardKeys = listOf("c", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "词典"
    ),

    // 9. Soal 9: Susun Kalimat (Saat belajar kosakata sering buka kamus.)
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
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bahasa & Kamus)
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
    )
)

val bab41Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (句子 -> kalimat)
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
            PictureOption("u41_s1_p2_opt1", "kalimat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u41_s1_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s1_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pakai kata baru ini buat kalimat.)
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
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Satuan Kalimat & Kalimat Lengkap)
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
    ),

    // 4. Soal 4: Ketik Pinyin (satuan kalimat -> jù)
    Exercise(
        id = "u41_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalimat (satuan)",
        sentenceWithBlank = "句 (________)",
        targetHanzi = "句",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "句"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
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
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说 了 一 句 感人 的 话 。",
        targetPinyin = "Tā shuō le yí jù gǎnrén de huà .",
        targetTranslation = "Dia mengucapkan satu kalimat yang menyentuh.",
        correctAnswer = "Tā shuō le yí jù gǎnrén de huà .\n他 说 了 一 句 感人 的 话 。",
        options = listOf(
            "Tā shuō le yí jù gǎnrén de huà .\n他 说 了 一 句 感人 的 话 。",
            "Tā xiě le yì piān yōuxiù de wén .\n他 写 了 一 篇 优秀 的 文 。",
            "Tā chàng le yì shǒu dòngtīng de gē .\n他 唱 了 一 首 动听 的 歌 。"
        ),
        audioToSpeak = "他说了一句感人的话。"
    ),

    // 7. Soal 7: Pilihan Gambar (句 -> satuan kalimat)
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
            PictureOption("u41_s1_p2_opt7_2", "buku", "", R.drawable.art_edu_notebook, false),
            PictureOption("u41_s1_p2_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s1_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kalimat -> jùzi)
    Exercise(
        id = "u41_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalimat",
        sentenceWithBlank = "句子 (________)",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        correctAnswer = "juzi",
        keyboardKeys = listOf("j", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "句子"
    ),

    // 9. Soal 9: Susun Kalimat (Tulis setiap kalimat dengan rapi.)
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
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kalimat)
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
    )
)
