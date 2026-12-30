package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage2Part1Exercises = listOf(
    Exercise(
        id = "u87_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐喜欢打排球。",
        targetPinyin = "Jiějie xǐhuan dǎ páiqiú.",
        targetTranslation = "Kakak perempuan suka bermain bola voli.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "排球。:páiqiú.", "打:dǎ", "姐姐:Jiějie"),
        correctAnswer = "姐姐,喜欢,打,排球。",
        audioToSpeak = "姐姐喜欢打排球。"
    ),
    Exercise(
        id = "u87_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末有什么活动？",
        targetPinyin = "Zhōumò yǒu shénme huódòng?",
        targetTranslation = "Akhir pekan ada aktivitas apa?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "什么:shénme", "周末:Zhōumò", "活动？:huódòng?"),
        correctAnswer = "周末,有,什么,活动？",
        audioToSpeak = "周末有什么活动？"
    ),
    Exercise(
        id = "u87_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐喜欢打排球。",
        targetPinyin = "Jiějie xǐhuan dǎ páiqiú.",
        targetTranslation = "Kakak perempuan suka bermain bola voli.",
        sentenceWithBlank = "____ 喜欢 打 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "排球。:páiqiú.", "喜欢:xǐhuan", "打:dǎ"),
        correctAnswer = "姐姐,排球。",
        audioToSpeak = "姐姐喜欢打排球。"
    ),
    Exercise(
        id = "u87_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末有什么活动？",
        targetPinyin = "Zhōumò yǒu shénme huódòng?",
        targetTranslation = "Akhir pekan ada aktivitas apa?",
        sentenceWithBlank = "____ 有 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "活动？:huódòng?", "有:yǒu", "什么:shénme"),
        correctAnswer = "周末,活动？",
        audioToSpeak = "周末有什么活动？"
    ),
    Exercise(
        id = "u87_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活动",
        targetPinyin = "huódòng",
        targetTranslation = "Aktivitas / bergerak",
        correctAnswer = "Aktivitas / bergerak",
        audioToSpeak = "活动",
        pictureOptions = listOf(
            PictureOption("u87_s2_p1_opt1_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u87_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s2_p1_opt1_1", "Aktivitas / bergerak", "", R.drawable.art_nature_bird, true),
            PictureOption("u87_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u87_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活",
        targetPinyin = "huó",
        targetTranslation = "Hidup / lincah",
        correctAnswer = "Hidup / lincah",
        audioToSpeak = "活",
        pictureOptions = listOf(
            PictureOption("u87_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u87_s2_p1_opt2_1", "Hidup / lincah", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u87_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u87_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u87_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排球",
        targetPinyin = "páiqiú",
        targetTranslation = "Bola voli",
        correctAnswer = "Bola voli",
        audioToSpeak = "排球",
        pictureOptions = listOf(
            PictureOption("u87_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u87_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s2_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u87_s2_p1_q3_pc1_opt1", "Bola voli", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u87_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s2_p1_m3_1", "活动", "huódòng", "Aktivitas / bergerak"),
            MatchPairItem("u87_s2_p1_m3_2", "活", "huó", "Hidup / lincah"),
            MatchPairItem("u87_s2_p1_m3_3", "排球", "páiqiú", "Bola voli")
        )
    ),

    Exercise(
        id = "u87_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aktivitas / bergerak",
        sentenceWithBlank = "活动 (________)",
        targetHanzi = "活动",
        targetPinyin = "huódòng",
        correctAnswer = "huodong",
        keyboardKeys = listOf("h", "u", "o", "d", "n", "g", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "活动"
    ),

    Exercise(
        id = "u87_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hidup / lincah",
        sentenceWithBlank = "活 (________)",
        targetHanzi = "活",
        targetPinyin = "huó",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "活"
    ),

    Exercise(
        id = "u87_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 喜欢 打 排球。",
        targetPinyin = "Jiějie xǐhuan dǎ páiqiú.",
        targetTranslation = "Kakak perempuan suka bermain bola voli.",
        correctAnswer = "Kakak perempuan suka bermain bola voli.",
        audioToSpeak = "姐姐喜欢打排球。",
        options = listOf(
            "Kakak perempuan suka bermain bola voli.",
            "Sudah duduk lama harus bangun bergerak.",
            "Ikan kecil ini masih hidup.",
            "Tim kami sangat kompak."
        )
    ),

    Exercise(
        id = "u87_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 有 什么 活动？",
        targetPinyin = "Zhōumò yǒu shénme huódòng?",
        targetTranslation = "Akhir pekan ada aktivitas apa?",
        correctAnswer = "Akhir pekan ada aktivitas apa?",
        illustrationRes = 0,
        audioToSpeak = "周末有什么活动？",
        options = listOf(
            "Akhir pekan ada aktivitas apa?",
            "Dia adalah anggota tim sepak bola.",
            "Tim bola ini sangat terkenal.",
            "Semua anggota tim sedang berlatih dengan serius."
        )
    ),

    Exercise(
        id = "u87_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan suka bermain bola voli.",
        targetHanzi = "姐姐 喜欢 打 排球。",
        targetPinyin = "Jiějie xǐhuan dǎ páiqiú.",
        wordChips = listOf("喜欢:xǐhuan", "排球。:páiqiú.", "打:dǎ", "姐姐:Jiějie"),
        correctAnswer = "姐姐,喜欢,打,排球。",
        illustrationRes = 0,
        audioToSpeak = "姐姐喜欢打排球。"
    ),

    Exercise(
        id = "u87_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ada aktivitas apa?",
        targetHanzi = "周末 有 什么 活动？",
        targetPinyin = "Zhōumò yǒu shénme huódòng?",
        wordChips = listOf("有:yǒu", "什么:shénme", "周末:Zhōumò", "活动？:huódòng?"),
        correctAnswer = "周末,有,什么,活动？",
        audioToSpeak = "周末有什么活动？"
    )
)

val bab87Stage2Part2Exercises = listOf(
    Exercise(
        id = "u87_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活",
        targetPinyin = "huó",
        targetTranslation = "Hidup / lincah",
        correctAnswer = "Hidup / lincah",
        audioToSpeak = "活",
        pictureOptions = listOf(
            PictureOption("u87_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u87_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u87_s2_p2_opt1_1", "Hidup / lincah", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u87_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u87_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排球",
        targetPinyin = "páiqiú",
        targetTranslation = "Bola voli",
        correctAnswer = "Bola voli",
        audioToSpeak = "排球",
        pictureOptions = listOf(
            PictureOption("u87_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s2_p2_opt2_1", "Bola voli", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u87_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u87_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u87_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "活动",
        targetPinyin = "huódòng",
        targetTranslation = "Aktivitas / bergerak",
        correctAnswer = "Aktivitas / bergerak",
        audioToSpeak = "活动",
        pictureOptions = listOf(
            PictureOption("u87_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u87_s2_p2_q3_pc1_opt2", "Aktivitas / bergerak", "", R.drawable.art_nature_bird, true),
            PictureOption("u87_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u87_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u87_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s2_p2_m3_1", "活动", "huódòng", "Aktivitas / bergerak"),
            MatchPairItem("u87_s2_p2_m3_2", "活", "huó", "Hidup / lincah"),
            MatchPairItem("u87_s2_p2_m3_3", "排球", "páiqiú", "Bola voli")
        )
    ),

    Exercise(
        id = "u87_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hidup / lincah",
        sentenceWithBlank = "活 (________)",
        targetHanzi = "活",
        targetPinyin = "huó",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "活"
    ),

    Exercise(
        id = "u87_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bola voli",
        sentenceWithBlank = "排球 (________)",
        targetHanzi = "排球",
        targetPinyin = "páiqiú",
        correctAnswer = "paiqiu",
        keyboardKeys = listOf("p", "a", "i", "q", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "排球"
    ),

    Exercise(
        id = "u87_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 久 了 要 起来 活动。",
        targetPinyin = "Zuò jiǔ le yào qǐlái huódòng.",
        targetTranslation = "Sudah duduk lama harus bangun bergerak.",
        correctAnswer = "Sudah duduk lama harus bangun bergerak.",
        audioToSpeak = "坐久了要起来活动。",
        options = listOf(
            "Sudah duduk lama harus bangun bergerak.",
            "Ikan kecil ini masih hidup.",
            "Tim kami sangat kompak.",
            "Dia adalah anggota tim sepak bola."
        )
    ),

    Exercise(
        id = "u87_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这只 小 鱼 还 活 着。",
        targetPinyin = "Zhèzhī xiǎo yú hái huó zhe.",
        targetTranslation = "Ikan kecil ini masih hidup.",
        correctAnswer = "Ikan kecil ini masih hidup.",
        illustrationRes = 0,
        audioToSpeak = "这只小鱼还活着。",
        options = listOf(
            "Ikan kecil ini masih hidup.",
            "Tim bola ini sangat terkenal.",
            "Semua anggota tim sedang berlatih dengan serius.",
            "Ayah adalah seorang penggemar bola."
        )
    ),

    Exercise(
        id = "u87_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah duduk lama harus bangun bergerak.",
        targetHanzi = "坐 久 了 要 起来 活动。",
        targetPinyin = "Zuò jiǔ le yào qǐlái huódòng.",
        wordChips = listOf("久:jiǔ", "起来:qǐlái", "要:yào", "活动。:huódòng.", "坐:Zuò", "了:le"),
        correctAnswer = "坐,久,了,要,起来,活动。",
        illustrationRes = 0,
        audioToSpeak = "坐久了要起来活动。"
    ),

    Exercise(
        id = "u87_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ikan kecil ini masih hidup.",
        targetHanzi = "这只 小 鱼 还 活 着。",
        targetPinyin = "Zhèzhī xiǎo yú hái huó zhe.",
        wordChips = listOf("活:huó", "鱼:yú", "这只:Zhèzhī", "着。:zhe.", "还:hái", "小:xiǎo"),
        correctAnswer = "这只,小,鱼,还,活,着。",
        audioToSpeak = "这只小鱼还活着。"
    )
)
