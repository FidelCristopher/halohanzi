package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 3: Mencicipi, Menu & Sumpit
 * Kosakata: 尝 (cháng), 菜单 (càidān), 筷子 (kuàizi)
 */

val bab34Stage3Part1Exercises = listOf(
    Exercise(
        id = "u34_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请尝一口这道菜",
        targetPinyin = "Qǐngcháng yìkǒu zhè dào cài",
        targetTranslation = "Silakan cicipi sesendok hidangan ini.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("菜:cài", "请尝:Qǐngcháng", "这:zhè", "一口:yìkǒu", "道:dào"),
        correctAnswer = "请尝,一口,这,道,菜",
        audioToSpeak = "请尝一口这道菜。"
    ),
    Exercise(
        id = "u34_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "服务员请给我菜单",
        targetPinyin = "Fúwùyuán qǐng gěi wǒ càidān",
        targetTranslation = "Pelayan, tolong berikan saya buku menu.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("服务员:Fúwùyuán", "给:gěi", "我:wǒ", "菜单:càidān", "请:qǐng"),
        correctAnswer = "服务员,请,给,我,菜单",
        audioToSpeak = "服务员请给我菜单。"
    ),
    Exercise(
        id = "u34_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请尝一口这道菜",
        targetPinyin = "Qǐngcháng yìkǒu zhè dào cài",
        targetTranslation = "Silakan cicipi sesendok hidangan ini.",
        sentenceWithBlank = "____ 一口 这 道 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请尝:Qǐngcháng", "菜:cài", "这:zhè", "一口:yìkǒu"),
        correctAnswer = "请尝,菜",
        audioToSpeak = "请尝一口这道菜。"
    ),
    Exercise(
        id = "u34_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "服务员请给我菜单",
        targetPinyin = "Fúwùyuán qǐng gěi wǒ càidān",
        targetTranslation = "Pelayan, tolong berikan saya buku menu.",
        sentenceWithBlank = "____ 请 给 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("服务员:Fúwùyuán", "菜单:càidān", "给:gěi", "我:wǒ"),
        correctAnswer = "服务员,菜单",
        audioToSpeak = "服务员请给我菜单。"
    ),
    Exercise(
        id = "u34_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尝",
        targetPinyin = "cháng",
        targetTranslation = "mencicipi",
        correctAnswer = "mencicipi",
        audioToSpeak = "尝",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_p1_1", "mencicipi", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s3_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u34_s3_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u34_s3_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u34_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        targetTranslation = "buku menu",
        correctAnswer = "buku menu",
        audioToSpeak = "菜单",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_p2_1", "buku menu", "", R.drawable.art_food_restaurant, true),
            PictureOption("u34_s3_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s3_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u34_s3_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u34_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u34_s3_p1_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u34_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u34_s3_p1_q3_pc1_opt1", "kue tart / cake", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u34_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s3_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u34_s3_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s3_p1_q3_pc2_opt4", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s3_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u34_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p1_q3_1", "尝", "cháng", "mencicipi"),
            MatchPairItem("u34_s3_p1_q3_2", "菜单", "càidān", "buku menu"),
            MatchPairItem("u34_s3_p1_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s3_p1_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencicipi",
        sentenceWithBlank = "尝 (________)",
        targetHanzi = "尝",
        targetPinyin = "cháng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "尝"
    ),
    Exercise(
        id = "u34_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku menu",
        sentenceWithBlank = "菜单 (________)",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        correctAnswer = "caidan",
        keyboardKeys = listOf("c", "a", "i", "d", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "菜单"
    ),
    Exercise(
        id = "u34_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请尝 一口 这 道 菜",
        targetPinyin = "Qǐngcháng yìkǒu zhè dào cài",
        targetTranslation = "Silakan cicipi sesendok hidangan ini.",
        options = listOf(
            "Silakan cicipi sesendok hidangan ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan cicipi sesendok hidangan ini.",
        audioToSpeak = "请尝一口这道菜。"
    ),
    Exercise(
        id = "u34_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "服务员 请 给 我 菜单",
        targetPinyin = "Fúwùyuán qǐng gěi wǒ càidān",
        targetTranslation = "Pelayan, tolong berikan saya buku menu.",
        options = listOf(
            "Pelayan, tolong berikan saya buku menu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelayan, tolong berikan saya buku menu.",
        audioToSpeak = "服务员请给我菜单。"
    ),
    Exercise(
        id = "u34_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请尝 一口 这 道 菜",
        targetPinyin = "Qǐngcháng yìkǒu zhè dào cài",
        targetTranslation = "Silakan cicipi sesendok hidangan ini.",
        sentenceWithBlank = "Arti dari 「尝」 adalah ________.",
        options = listOf("kue tart", "kenyang", "haus", "mencicipi"),
        correctAnswer = "mencicipi",
        audioToSpeak = "请尝一口这道菜。"
    ),
    Exercise(
        id = "u34_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan cicipi sesendok hidangan ini.",
        targetHanzi = "请尝 一口 这 道 菜",
        targetPinyin = "Qǐngcháng yìkǒu zhè dào cài",
        wordChips = listOf("菜:cài", "请尝:Qǐngcháng", "这:zhè", "一口:yìkǒu", "道:dào"),
        correctAnswer = "请尝,一口,这,道,菜",
        illustrationRes = 0,
        audioToSpeak = "请尝一口这道菜。"
    ),
    Exercise(
        id = "u34_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pelayan, tolong berikan saya buku menu.",
        targetHanzi = "服务员 请 给 我 菜单",
        targetPinyin = "Fúwùyuán qǐng gěi wǒ càidān",
        wordChips = listOf("服务员:Fúwùyuán", "给:gěi", "我:wǒ", "菜单:càidān", "请:qǐng"),
        correctAnswer = "服务员,请,给,我,菜单",
        audioToSpeak = "服务员请给我菜单。"
    )
)

val bab34Stage3Part2Exercises = listOf(
    Exercise(
        id = "u34_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        targetTranslation = "buku menu",
        correctAnswer = "buku menu",
        audioToSpeak = "菜单",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s3_p2_p1_1", "buku menu", "", R.drawable.art_food_restaurant, true),
            PictureOption("u34_s3_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u34_s3_p2_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u34_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "筷子",
        targetPinyin = "kuàizi",
        targetTranslation = "sumpit",
        correctAnswer = "sumpit",
        audioToSpeak = "筷子",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u34_s3_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u34_s3_p2_p2_1", "sumpit", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u34_s3_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u34_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_q3_pc1_opt4", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s3_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u34_s3_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u34_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u34_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s3_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u34_s3_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u34_s3_p2_q3_pc2_opt3", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s3_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u34_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s3_p2_q3_1", "菜单", "càidān", "buku menu"),
            MatchPairItem("u34_s3_p2_q3_2", "筷子", "kuàizi", "sumpit"),
            MatchPairItem("u34_s3_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s3_p2_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku menu",
        sentenceWithBlank = "菜单 (________)",
        targetHanzi = "菜单",
        targetPinyin = "càidān",
        correctAnswer = "caidan",
        keyboardKeys = listOf("c", "a", "i", "d", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "菜单"
    ),
    Exercise(
        id = "u34_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumpit",
        sentenceWithBlank = "筷子 (________)",
        targetHanzi = "筷子",
        targetPinyin = "kuàizi",
        correctAnswer = "kuaizi",
        keyboardKeys = listOf("k", "u", "a", "i", "z", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "筷子"
    ),
    Exercise(
        id = "u34_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我现在 用筷子 夹菜 已经 非常 熟练了",
        targetPinyin = "Wǒxiànzài yòngkuàizi jiācài yǐjīng fēicháng shúliànle",
        targetTranslation = "Saya sekarang sudah sangat terampil mengambil lauk memakai sumpit.",
        options = listOf(
            "Saya sekarang sudah sangat terampil mengambil lauk memakai sumpit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sekarang sudah sangat terampil mengambil lauk memakai sumpit.",
        audioToSpeak = "我现在用筷子夹菜已经非常熟练了。"
    ),
    Exercise(
        id = "u34_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "菜单上 招牌菜 很多 咱们 一起 尝尝吧",
        targetPinyin = "Càidānshàng zhāopáicài hěnduō zánmen yìqǐ chángchangba",
        targetTranslation = "Di menu banyak hidangan andalan, yuk kita cicipi bersama.",
        options = listOf(
            "Di menu banyak hidangan andalan, yuk kita cicipi bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di menu banyak hidangan andalan, yuk kita cicipi bersama.",
        audioToSpeak = "菜单上招牌菜很多咱们一起尝尝吧。"
    ),
    Exercise(
        id = "u34_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我现在 用筷子 夹菜 已经 非常 熟练了",
        targetPinyin = "Wǒxiànzài yòngkuàizi jiācài yǐjīng fēicháng shúliànle",
        targetTranslation = "Saya sekarang sudah sangat terampil mengambil lauk memakai sumpit.",
        sentenceWithBlank = "Arti dari 「菜单」 adalah ________.",
        options = listOf("kenyang", "kue tart", "haus", "buku menu"),
        correctAnswer = "buku menu",
        audioToSpeak = "我现在用筷子夹菜已经非常熟练了。"
    ),
    Exercise(
        id = "u34_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sekarang sudah sangat terampil mengambil lauk memakai sumpit.",
        targetHanzi = "我现在 用筷子 夹菜 已经 非常 熟练了",
        targetPinyin = "Wǒxiànzài yòngkuàizi jiācài yǐjīng fēicháng shúliànle",
        wordChips = listOf("夹菜:jiācài", "我现在:Wǒxiànzài", "熟练了:shúliànle", "用筷子:yòngkuàizi", "已经:yǐjīng", "非常:fēicháng"),
        correctAnswer = "我现在,用筷子,夹菜,已经,非常,熟练了",
        illustrationRes = 0,
        audioToSpeak = "我现在用筷子夹菜已经非常熟练了。"
    ),
    Exercise(
        id = "u34_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di menu banyak hidangan andalan, yuk kita cicipi bersama.",
        targetHanzi = "菜单上 招牌菜 很多 咱们 一起 尝尝吧",
        targetPinyin = "Càidānshàng zhāopáicài hěnduō zánmen yìqǐ chángchangba",
        wordChips = listOf("咱们:zánmen", "很多:hěnduō", "一起:yìqǐ", "菜单上:Càidānshàng", "招牌菜:zhāopáicài", "尝尝吧:chángchangba"),
        correctAnswer = "菜单上,招牌菜,很多,咱们,一起,尝尝吧",
        audioToSpeak = "菜单上招牌菜很多咱们一起尝尝吧。"
    )
)
