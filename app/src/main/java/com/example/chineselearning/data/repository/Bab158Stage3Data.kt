package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage3Part1Exercises = listOf(
    Exercise(
        id = "u158_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校组织了活动。",
        targetPinyin = "Xuéxiào zǔzhī le huódòng.",
        targetTranslation = "Sekolah mengorganisasi sebuah acara.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("活动。:huódòng.", "组织:zǔzhī", "了:le", "学校:Xuéxiào"),
        correctAnswer = "学校,组织,了,活动。",
        audioToSpeak = "学校组织了活动。"
    ),
    Exercise(
        id = "u158_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把垃圾分类。",
        targetPinyin = "Qǐng bǎ lājī fēnlèi.",
        targetTranslation = "Tolong pilah sampahnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("垃圾:lājī", "把:bǎ", "请:Qǐng", "分类。:fēnlèi."),
        correctAnswer = "请,把,垃圾,分类。",
        audioToSpeak = "请把垃圾分类。"
    ),
    Exercise(
        id = "u158_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校组织了活动。",
        targetPinyin = "Xuéxiào zǔzhī le huódòng.",
        targetTranslation = "Sekolah mengorganisasi sebuah acara.",
        sentenceWithBlank = "____ 组织 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "活动。:huódòng.", "组织:zǔzhī", "了:le"),
        correctAnswer = "学校,活动。",
        audioToSpeak = "学校组织了活动。"
    ),
    Exercise(
        id = "u158_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把垃圾分类。",
        targetPinyin = "Qǐng bǎ lājī fēnlèi.",
        targetTranslation = "Tolong pilah sampahnya.",
        sentenceWithBlank = "____ 把 垃圾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "分类。:fēnlèi.", "垃圾:lājī", "把:bǎ"),
        correctAnswer = "请,分类。",
        audioToSpeak = "请把垃圾分类。"
    ),
    Exercise(
        id = "u158_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组织",
        targetPinyin = "zǔzhī",
        targetTranslation = "Mengorganisasi / organisasi",
        correctAnswer = "Mengorganisasi / organisasi",
        audioToSpeak = "组织",
        pictureOptions = listOf(
            PictureOption("u158_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u158_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u158_s3_p1_opt1_1", "Mengorganisasi / organisasi", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u158_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分类",
        targetPinyin = "fēnlèi",
        targetTranslation = "Mengelompokkan",
        correctAnswer = "Mengelompokkan",
        audioToSpeak = "分类",
        pictureOptions = listOf(
            PictureOption("u158_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u158_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u158_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u158_s3_p1_opt2_1", "Mengelompokkan", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u158_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排列",
        targetPinyin = "páiliè",
        targetTranslation = "Menyusun / mengatur",
        correctAnswer = "Menyusun / mengatur",
        audioToSpeak = "排列",
        pictureOptions = listOf(
            PictureOption("u158_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u158_s3_p1_q3_pc1_opt1", "Menyusun / mengatur", "", R.drawable.art_edu_author, true)
        )
    ),
    Exercise(
        id = "u158_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s3_p1_m3_1", "组织", "zǔzhī", "Mengorganisasi / organisasi"),
            MatchPairItem("u158_s3_p1_m3_2", "分类", "fēnlèi", "Mengelompokkan"),
            MatchPairItem("u158_s3_p1_m3_3", "排列", "páiliè", "Menyusun / mengatur")
        )
    ),

    Exercise(
        id = "u158_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengorganisasi / organisasi",
        sentenceWithBlank = "组织 (________)",
        targetHanzi = "组织",
        targetPinyin = "zǔzhī",
        correctAnswer = "zuzhi",
        keyboardKeys = listOf("z", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "组织"
    ),

    Exercise(
        id = "u158_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelompokkan",
        sentenceWithBlank = "分类 (________)",
        targetHanzi = "分类",
        targetPinyin = "fēnlèi",
        correctAnswer = "fenlei",
        keyboardKeys = listOf("f", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分类"
    ),

    Exercise(
        id = "u158_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 组织 了 活动。",
        targetPinyin = "Xuéxiào zǔzhī le huódòng.",
        targetTranslation = "Sekolah mengorganisasi sebuah acara.",
        correctAnswer = "Sekolah mengorganisasi sebuah acara.",
        audioToSpeak = "学校组织了活动。",
        options = listOf(
            "Sekolah mengorganisasi sebuah acara.",
            "Terima kasih atas bimbingan pemimpin kepada saya.",
            "Tolong pilah sampahnya.",
            "Buku-buku di atas meja tersusun sangat rapi."
        )
    ),

    Exercise(
        id = "u158_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 垃圾 分类。",
        targetPinyin = "Qǐng bǎ lājī fēnlèi.",
        targetTranslation = "Tolong pilah sampahnya.",
        correctAnswer = "Tolong pilah sampahnya.",
        illustrationRes = 0,
        audioToSpeak = "请把垃圾分类。",
        options = listOf(
            "Tolong pilah sampahnya.",
            "Hal ini membuat saya senang.",
            "Persiapan kami sangat matang.",
            "Dia adalah orang yang sangat berbakat."
        )
    ),

    Exercise(
        id = "u158_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah mengorganisasi sebuah acara.",
        targetHanzi = "学校 组织 了 活动。",
        targetPinyin = "Xuéxiào zǔzhī le huódòng.",
        wordChips = listOf("活动。:huódòng.", "组织:zǔzhī", "了:le", "学校:Xuéxiào"),
        correctAnswer = "学校,组织,了,活动。",
        illustrationRes = 0,
        audioToSpeak = "学校组织了活动。"
    ),

    Exercise(
        id = "u158_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pilah sampahnya.",
        targetHanzi = "请 把 垃圾 分类。",
        targetPinyin = "Qǐng bǎ lājī fēnlèi.",
        wordChips = listOf("垃圾:lājī", "把:bǎ", "请:Qǐng", "分类。:fēnlèi."),
        correctAnswer = "请,把,垃圾,分类。",
        audioToSpeak = "请把垃圾分类。"
    )
)

val bab158Stage3Part2Exercises = listOf(
    Exercise(
        id = "u158_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分类",
        targetPinyin = "fēnlèi",
        targetTranslation = "Mengelompokkan",
        correctAnswer = "Mengelompokkan",
        audioToSpeak = "分类",
        pictureOptions = listOf(
            PictureOption("u158_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u158_s3_p2_opt1_1", "Mengelompokkan", "", R.drawable.art_time_clock, true),
            PictureOption("u158_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u158_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排列",
        targetPinyin = "páiliè",
        targetTranslation = "Menyusun / mengatur",
        correctAnswer = "Menyusun / mengatur",
        audioToSpeak = "排列",
        pictureOptions = listOf(
            PictureOption("u158_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u158_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u158_s3_p2_opt2_1", "Menyusun / mengatur", "", R.drawable.art_edu_author, true),
            PictureOption("u158_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u158_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组织",
        targetPinyin = "zǔzhī",
        targetTranslation = "Mengorganisasi / organisasi",
        correctAnswer = "Mengorganisasi / organisasi",
        audioToSpeak = "组织",
        pictureOptions = listOf(
            PictureOption("u158_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u158_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u158_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s3_p2_q3_pc1_opt4", "Mengorganisasi / organisasi", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u158_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s3_p2_m3_1", "组织", "zǔzhī", "Mengorganisasi / organisasi"),
            MatchPairItem("u158_s3_p2_m3_2", "分类", "fēnlèi", "Mengelompokkan"),
            MatchPairItem("u158_s3_p2_m3_3", "排列", "páiliè", "Menyusun / mengatur")
        )
    ),

    Exercise(
        id = "u158_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelompokkan",
        sentenceWithBlank = "分类 (________)",
        targetHanzi = "分类",
        targetPinyin = "fēnlèi",
        correctAnswer = "fenlei",
        keyboardKeys = listOf("f", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分类"
    ),

    Exercise(
        id = "u158_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyusun / mengatur",
        sentenceWithBlank = "排列 (________)",
        targetHanzi = "排列",
        targetPinyin = "páiliè",
        correctAnswer = "pailie",
        keyboardKeys = listOf("p", "a", "i", "l", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "排列"
    ),

    Exercise(
        id = "u158_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 上的 书 排列 很 整齐。",
        targetPinyin = "Zhuōzi shàngde shū páiliè hěn zhěngqí.",
        targetTranslation = "Buku-buku di atas meja tersusun sangat rapi.",
        correctAnswer = "Buku-buku di atas meja tersusun sangat rapi.",
        audioToSpeak = "桌子上的书排列很整齐。",
        options = listOf(
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Sekolah mengorganisasi sebuah acara.",
            "Tolong pilah sampahnya.",
            "Ayo kita adakan perjalanan wisata akhir pekan ini."
        )
    ),

    Exercise(
        id = "u158_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 周末 组织 一次 旅游 吧。",
        targetPinyin = "Wǒmen zhōumò zǔzhī yícì lǚyóu ba.",
        targetTranslation = "Ayo kita adakan perjalanan wisata akhir pekan ini.",
        correctAnswer = "Ayo kita adakan perjalanan wisata akhir pekan ini.",
        illustrationRes = 0,
        audioToSpeak = "我们周末组织一次旅游吧。",
        options = listOf(
            "Ayo kita adakan perjalanan wisata akhir pekan ini.",
            "Persiapan kami sangat matang.",
            "Dia adalah orang yang sangat berbakat.",
            "Kamu punya waktu yang cukup untuk istirahat."
        )
    ),

    Exercise(
        id = "u158_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku-buku di atas meja tersusun sangat rapi.",
        targetHanzi = "桌子 上的 书 排列 很 整齐。",
        targetPinyin = "Zhuōzi shàngde shū páiliè hěn zhěngqí.",
        wordChips = listOf("书:shū", "很:hěn", "排列:páiliè", "上的:shàngde", "桌子:Zhuōzi", "整齐。:zhěngqí."),
        correctAnswer = "桌子,上的,书,排列,很,整齐。",
        illustrationRes = 0,
        audioToSpeak = "桌子上的书排列很整齐。"
    ),

    Exercise(
        id = "u158_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo kita adakan perjalanan wisata akhir pekan ini.",
        targetHanzi = "我们 周末 组织 一次 旅游 吧。",
        targetPinyin = "Wǒmen zhōumò zǔzhī yícì lǚyóu ba.",
        wordChips = listOf("组织:zǔzhī", "旅游:lǚyóu", "周末:zhōumò", "吧。:ba.", "我们:Wǒmen", "一次:yícì"),
        correctAnswer = "我们,周末,组织,一次,旅游,吧。",
        audioToSpeak = "我们周末组织一次旅游吧。"
    )
)
