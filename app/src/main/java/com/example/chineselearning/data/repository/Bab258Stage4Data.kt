package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 4: Visual, Pendengaran & Menulis
 * Kosakata: 视觉 (shìjué), 听觉 (tīngjué), 书写 (shūxiě)
 */

val bab258Stage4Part1Exercises = listOf(
    Exercise(
        id = "u258_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视觉",
        targetPinyin = "shìjué",
        targetTranslation = "indra penglihatan / visual",
        correctAnswer = "indra penglihatan / visual",
        audioToSpeak = "视觉",
        pictureOptions = listOf(
            PictureOption("u258_s4_p1_p1_1", "indra penglihatan / visual", "", R.drawable.art_tour_travel, true),
            PictureOption("u258_s4_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s4_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u258_s4_p1_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u258_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听觉",
        targetPinyin = "tīngjué",
        targetTranslation = "indra pendengaran",
        correctAnswer = "indra pendengaran",
        audioToSpeak = "听觉",
        pictureOptions = listOf(
            PictureOption("u258_s4_p1_p2_1", "indra pendengaran", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u258_s4_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s4_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s4_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u258_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s4_p1_q3_1", "视觉", "shìjué", "indra penglihatan / visual"),
            MatchPairItem("u258_s4_p1_q3_2", "听觉", "tīngjué", "indra pendengaran"),
            MatchPairItem("u258_s4_p1_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s4_p1_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indra penglihatan / visual",
        sentenceWithBlank = "视觉 (________)",
        targetHanzi = "视觉",
        targetPinyin = "shìjué",
        correctAnswer = "shijue",
        keyboardKeys = listOf("s", "h", "i", "j", "u", "e", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "视觉"
    ),
    Exercise(
        id = "u258_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indra pendengaran",
        sentenceWithBlank = "听觉 (________)",
        targetHanzi = "听觉",
        targetPinyin = "tīngjué",
        correctAnswer = "tingjue",
        keyboardKeys = listOf("t", "i", "n", "g", "j", "u", "e", "a", "o", "b", "d", "h"),
        audioToSpeak = "听觉"
    ),
    Exercise(
        id = "u258_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 科幻 大片 的 视觉 效果 非常 震撼",
        targetPinyin = "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn",
        targetTranslation = "Efek visual film fiksi ilmiah ini sangat memukau.",
        options = listOf(
            "Efek visual film fiksi ilmiah ini sangat memukau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Efek visual film fiksi ilmiah ini sangat memukau.",
        audioToSpeak = "这部科幻大片的视觉效果非常震撼。"
    ),
    Exercise(
        id = "u258_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现场 交响乐 演奏 是 一场 绝佳的 听觉 盛宴",
        targetPinyin = "Xiànchǎng jiāoxiǎngyuè yǎnzòu shì yìchǎng juéjiāde tīngjué shèngyàn",
        targetTranslation = "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa.",
        options = listOf(
            "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa.",
        audioToSpeak = "现场交响乐演奏是一场绝佳的听觉盛宴。"
    ),
    Exercise(
        id = "u258_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这部 科幻 大片 的 视觉 效果 非常 震撼",
        targetPinyin = "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn",
        targetTranslation = "Efek visual film fiksi ilmiah ini sangat memukau.",
        sentenceWithBlank = "Efek visual film fiksi ilmiah ini sangat memukau. (arti 视觉 = ________)",
        options = listOf("indra penglihatan", "seni lukis", "komik", "kaligrafi dan lukisan"),
        correctAnswer = "indra penglihatan",
        audioToSpeak = "这部科幻大片的视觉效果非常震撼。"
    ),
    Exercise(
        id = "u258_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Efek visual film fiksi ilmiah ini sangat memukau.",
        targetHanzi = "这部 科幻 大片 的 视觉 效果 非常 震撼",
        targetPinyin = "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn",
        wordChips = listOf("这部:Zhèbù", "科幻:kēhuàn", "大片:dàpiàn", "的:de", "视觉:shìjué", "效果:xiàoguǒ", "非常:fēicháng", "震撼:zhènhàn"),
        correctAnswer = "这部,科幻,大片,的,视觉,效果,非常,震撼",
        illustrationRes = 0,
        audioToSpeak = "这部科幻大片的视觉效果非常震撼。"
    ),
    Exercise(
        id = "u258_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa.",
        targetHanzi = "现场 交响乐 演奏 是 一场 绝佳的 听觉 盛宴",
        targetPinyin = "Xiànchǎng jiāoxiǎngyuè yǎnzòu shì yìchǎng juéjiāde tīngjué shèngyàn",
        wordChips = listOf("现场:Xiànchǎng", "交响乐:jiāoxiǎngyuè", "演奏:yǎnzòu", "是:shì", "一场:yìchǎng", "绝佳的:juéjiāde", "听觉:tīngjué", "盛宴:shèngyàn"),
        correctAnswer = "现场,交响乐,演奏,是,一场,绝佳的,听觉,盛宴",
        audioToSpeak = "现场交响乐演奏是一场绝佳的听觉盛宴。"
    )
)

val bab258Stage4Part2Exercises = listOf(
    Exercise(
        id = "u258_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听觉",
        targetPinyin = "tīngjué",
        targetTranslation = "indra pendengaran",
        correctAnswer = "indra pendengaran",
        audioToSpeak = "听觉",
        pictureOptions = listOf(
            PictureOption("u258_s4_p2_p1_1", "indra pendengaran", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u258_s4_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s4_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s4_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u258_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书写",
        targetPinyin = "shūxiě",
        targetTranslation = "menulis (aksara)",
        correctAnswer = "menulis (aksara)",
        audioToSpeak = "书写",
        pictureOptions = listOf(
            PictureOption("u258_s4_p2_p2_1", "menulis (aksara)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u258_s4_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u258_s4_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u258_s4_p2_p2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u258_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s4_p2_q3_1", "听觉", "tīngjué", "indra pendengaran"),
            MatchPairItem("u258_s4_p2_q3_2", "书写", "shūxiě", "menulis (aksara)"),
            MatchPairItem("u258_s4_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s4_p2_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indra pendengaran",
        sentenceWithBlank = "听觉 (________)",
        targetHanzi = "听觉",
        targetPinyin = "tīngjué",
        correctAnswer = "tingjue",
        keyboardKeys = listOf("t", "i", "n", "g", "j", "u", "e", "a", "o", "b", "d", "h"),
        audioToSpeak = "听觉"
    ),
    Exercise(
        id = "u258_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menulis (aksara)",
        sentenceWithBlank = "书写 (________)",
        targetHanzi = "书写",
        targetPinyin = "shūxiě",
        correctAnswer = "shuxie",
        keyboardKeys = listOf("s", "h", "u", "x", "i", "e", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "书写"
    ),
    Exercise(
        id = "u258_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 大家 习惯 打字 平时 很少 提笔 书写",
        targetPinyin = "Xiànzài dàjiā xíguàn dǎzì píngshí hěnshǎo tíbǐ shūxiě",
        targetTranslation = "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan.",
        options = listOf(
            "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan.",
        audioToSpeak = "现在大家习惯打字平时很少提笔书写。"
    ),
    Exercise(
        id = "u258_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 用 黑色 水笔 清晰 书写 您的 姓名",
        targetPinyin = "Qǐng yòng hēisè shuǐbǐ qīngxī shūxiě nínde xìngmíng",
        targetTranslation = "Mohon tulis nama Anda dengan jelas menggunakan pena hitam.",
        options = listOf(
            "Mohon tulis nama Anda dengan jelas menggunakan pena hitam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon tulis nama Anda dengan jelas menggunakan pena hitam.",
        audioToSpeak = "请用黑色水笔清晰书写您的姓名。"
    ),
    Exercise(
        id = "u258_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 大家 习惯 打字 平时 很少 提笔 书写",
        targetPinyin = "Xiànzài dàjiā xíguàn dǎzì píngshí hěnshǎo tíbǐ shūxiě",
        targetTranslation = "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan.",
        sentenceWithBlank = "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan. (arti 听觉 = ________)",
        options = listOf("indra pendengaran", "seni lukis", "komik", "kaligrafi dan lukisan"),
        correctAnswer = "indra pendengaran",
        audioToSpeak = "现在大家习惯打字平时很少提笔书写。"
    ),
    Exercise(
        id = "u258_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang orang terbiasa mengetik sehingga jarang menulis tangan.",
        targetHanzi = "现在 大家 习惯 打字 平时 很少 提笔 书写",
        targetPinyin = "Xiànzài dàjiā xíguàn dǎzì píngshí hěnshǎo tíbǐ shūxiě",
        wordChips = listOf("现在:Xiànzài", "大家:dàjiā", "习惯:xíguàn", "打字:dǎzì", "平时:píngshí", "很少:hěnshǎo", "提笔:tíbǐ", "书写:shūxiě"),
        correctAnswer = "现在,大家,习惯,打字,平时,很少,提笔,书写",
        illustrationRes = 0,
        audioToSpeak = "现在大家习惯打字平时很少提笔书写。"
    ),
    Exercise(
        id = "u258_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mohon tulis nama Anda dengan jelas menggunakan pena hitam.",
        targetHanzi = "请 用 黑色 水笔 清晰 书写 您的 姓名",
        targetPinyin = "Qǐng yòng hēisè shuǐbǐ qīngxī shūxiě nínde xìngmíng",
        wordChips = listOf("请:Qǐng", "用:yòng", "黑色:hēisè", "水笔:shuǐbǐ", "清晰:qīngxī", "书写:shūxiě", "您的:nínde", "姓名:xìngmíng"),
        correctAnswer = "请,用,黑色,水笔,清晰,书写,您的,姓名",
        audioToSpeak = "请用黑色水笔清晰书写您的姓名。"
    )
)
