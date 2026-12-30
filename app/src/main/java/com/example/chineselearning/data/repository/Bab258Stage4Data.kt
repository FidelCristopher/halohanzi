package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 4: Visual, Pendengaran & Menulis
 * Kosakata: 视觉 (shìjué), 听觉 (tīngjué), 书写 (shūxiě)
 */

val bab258Stage4Part1Exercises = listOf(
    Exercise(
        id = "u258_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部科幻大片的视觉效果非常震撼",
        targetPinyin = "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn",
        targetTranslation = "Efek visual film fiksi ilmiah ini sangat memukau.",
        dialogueSpeakerText = "现场交响乐演奏是一场绝佳的听觉盛宴",
        dialogueSpeakerPinyin = "Xiànchǎng jiāoxiǎngyuè yǎnzòu shì yìchǎng juéjiāde tīngjué shèngyàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("视觉:shìjué", "大片:dàpiàn", "非常:fēicháng", "科幻:kēhuàn", "震撼:zhènhàn", "这部:Zhèbù", "效果:xiàoguǒ", "的:de"),
        correctAnswer = "这部,科幻,大片,的,视觉,效果,非常,震撼",
        audioToSpeak = "这部科幻大片的视觉效果非常震撼。"
    ),
    Exercise(
        id = "u258_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现场交响乐演奏是一场绝佳的听觉盛宴",
        targetPinyin = "Xiànchǎng jiāoxiǎngyuè yǎnzòu shì yìchǎng juéjiāde tīngjué shèngyàn",
        targetTranslation = "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa.",
        dialogueSpeakerText = "这部科幻大片的视觉效果非常震撼",
        dialogueSpeakerPinyin = "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("是:shì", "盛宴:shèngyàn", "现场:Xiànchǎng", "绝佳的:juéjiāde", "听觉:tīngjué", "演奏:yǎnzòu", "一场:yìchǎng", "交响乐:jiāoxiǎngyuè"),
        correctAnswer = "现场,交响乐,演奏,是,一场,绝佳的,听觉,盛宴",
        audioToSpeak = "现场交响乐演奏是一场绝佳的听觉盛宴。"
    ),
    Exercise(
        id = "u258_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部科幻大片的视觉效果非常震撼",
        targetPinyin = "Zhèbù kēhuàn dàpiàn de shìjué xiàoguǒ fēicháng zhènhàn",
        targetTranslation = "Efek visual film fiksi ilmiah ini sangat memukau.",
        sentenceWithBlank = "____ 科幻 大片 的 视觉 效果 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "震撼:zhènhàn", "视觉:shìjué", "大片:dàpiàn"),
        correctAnswer = "这部,震撼",
        audioToSpeak = "这部科幻大片的视觉效果非常震撼。"
    ),
    Exercise(
        id = "u258_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现场交响乐演奏是一场绝佳的听觉盛宴",
        targetPinyin = "Xiànchǎng jiāoxiǎngyuè yǎnzòu shì yìchǎng juéjiāde tīngjué shèngyàn",
        targetTranslation = "Konser orkestra langsung adalah suguhan pendengaran yang luar biasa.",
        sentenceWithBlank = "____ 交响乐 演奏 是 一场 绝佳的 听觉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现场:Xiànchǎng", "盛宴:shèngyàn", "是:shì", "绝佳的:juéjiāde"),
        correctAnswer = "现场,盛宴",
        audioToSpeak = "现场交响乐演奏是一场绝佳的听觉盛宴。"
    ),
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
            PictureOption("u258_s4_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s4_p1_p1_1", "indra penglihatan / visual", "", R.drawable.art_tour_travel, true),
            PictureOption("u258_s4_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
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
            PictureOption("u258_s4_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s4_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s4_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u258_s4_p1_p2_1", "indra pendengaran", "", R.drawable.art_action_listen, true)
        )
    ),
    Exercise(
        id = "u258_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s4_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s4_p1_q3_pc1_opt3", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s4_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u258_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s4_p1_q3_pc2_opt3", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s4_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u258_s4_p1_q3_pc2_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u258_s4_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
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
        sentenceWithBlank = "Arti dari 「视觉」 adalah ________.",
        options = listOf("indra penglihatan", "komik", "seni lukis", "kaligrafi dan lukisan"),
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
        wordChips = listOf("视觉:shìjué", "大片:dàpiàn", "非常:fēicháng", "科幻:kēhuàn", "震撼:zhènhàn", "这部:Zhèbù", "效果:xiàoguǒ", "的:de"),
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
        wordChips = listOf("是:shì", "盛宴:shèngyàn", "现场:Xiànchǎng", "绝佳的:juéjiāde", "听觉:tīngjué", "演奏:yǎnzòu", "一场:yìchǎng", "交响乐:jiāoxiǎngyuè"),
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
            PictureOption("u258_s4_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s4_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s4_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u258_s4_p2_p1_1", "indra pendengaran", "", R.drawable.art_action_listen, true)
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
            PictureOption("u258_s4_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u258_s4_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u258_s4_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u258_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s4_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u258_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u258_s4_p2_q3_pc1_opt4", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s4_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u258_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s4_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u258_s4_p2_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u258_s4_p2_q3_pc2_opt3", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s4_p2_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false)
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
        sentenceWithBlank = "Arti dari 「听觉」 adalah ________.",
        options = listOf("kaligrafi dan lukisan", "seni lukis", "indra pendengaran", "komik"),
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
        wordChips = listOf("大家:dàjiā", "书写:shūxiě", "习惯:xíguàn", "现在:Xiànzài", "提笔:tíbǐ", "平时:píngshí", "打字:dǎzì", "很少:hěnshǎo"),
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
        wordChips = listOf("姓名:xìngmíng", "黑色:hēisè", "书写:shūxiě", "请:Qǐng", "清晰:qīngxī", "水笔:shuǐbǐ", "您的:nínde", "用:yòng"),
        correctAnswer = "请,用,黑色,水笔,清晰,书写,您的,姓名",
        audioToSpeak = "请用黑色水笔清晰书写您的姓名。"
    )
)
