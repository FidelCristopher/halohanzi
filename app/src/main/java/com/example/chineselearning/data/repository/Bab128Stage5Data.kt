package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage5Part1Exercises = listOf(
    Exercise(
        id = "u128_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这道菜太淡。",
        targetPinyin = "Zhèdào cài tài dàn.",
        targetTranslation = "Masakan ini terlalu hambar.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这道:Zhèdào", "淡。:dàn.", "菜:cài", "太:tài"),
        correctAnswer = "这道,菜,太,淡。",
        audioToSpeak = "这道菜太淡。"
    ),
    Exercise(
        id = "u128_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请适当休息一下。",
        targetPinyin = "Qǐng shìdàng xiūxi yíxià.",
        targetTranslation = "Silakan istirahat secukupnya sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "适当:shìdàng", "休息:xiūxi", "一下。:yíxià."),
        correctAnswer = "请,适当,休息,一下。",
        audioToSpeak = "请适当休息一下。"
    ),
    Exercise(
        id = "u128_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这道菜太淡。",
        targetPinyin = "Zhèdào cài tài dàn.",
        targetTranslation = "Masakan ini terlalu hambar.",
        sentenceWithBlank = "____ 菜 太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这道:Zhèdào", "淡。:dàn.", "菜:cài", "太:tài"),
        correctAnswer = "这道,淡。",
        audioToSpeak = "这道菜太淡。"
    ),
    Exercise(
        id = "u128_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请适当休息一下。",
        targetPinyin = "Qǐng shìdàng xiūxi yíxià.",
        targetTranslation = "Silakan istirahat secukupnya sebentar.",
        sentenceWithBlank = "____ 适当 休息 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下。:yíxià.", "适当:shìdàng", "休息:xiūxi"),
        correctAnswer = "请,一下。",
        audioToSpeak = "请适当休息一下。"
    ),
    Exercise(
        id = "u128_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淡",
        targetPinyin = "dàn",
        targetTranslation = "hambar, ringan",
        correctAnswer = "hambar, ringan",
        audioToSpeak = "淡",
        pictureOptions = listOf(
            PictureOption("u128_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u128_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u128_s5_p1_opt1_1", "hambar, ringan", "", R.drawable.art_action_eat, true),
            PictureOption("u128_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u128_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适当",
        targetPinyin = "shìdàng",
        targetTranslation = "pantas, secukupnya",
        correctAnswer = "pantas, secukupnya",
        audioToSpeak = "适当",
        pictureOptions = listOf(
            PictureOption("u128_s5_p1_opt2_1", "pantas, secukupnya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u128_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u128_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u128_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u128_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "燃烧",
        targetPinyin = "ránshāo",
        targetTranslation = "membakar, menyala",
        correctAnswer = "membakar, menyala",
        audioToSpeak = "燃烧",
        pictureOptions = listOf(
            PictureOption("u128_s5_p1_q3_pc1_opt1", "membakar, menyala", "", R.drawable.art_weather_hot, true),
            PictureOption("u128_s5_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u128_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u128_s5_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u128_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s5_p1_m3_1", "淡", "dàn", "hambar, ringan"),
            MatchPairItem("u128_s5_p1_m3_2", "适当", "shìdàng", "pantas, secukupnya"),
            MatchPairItem("u128_s5_p1_m3_3", "燃烧", "ránshāo", "membakar, menyala")
        )
    ),

    Exercise(
        id = "u128_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hambar, ringan",
        sentenceWithBlank = "淡 (________)",
        targetHanzi = "淡",
        targetPinyin = "dàn",
        correctAnswer = "dan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "淡"
    ),

    Exercise(
        id = "u128_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pantas, secukupnya",
        sentenceWithBlank = "适当 (________)",
        targetHanzi = "适当",
        targetPinyin = "shìdàng",
        correctAnswer = "shidang",
        keyboardKeys = listOf("s", "h", "i", "d", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "适当"
    ),

    Exercise(
        id = "u128_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这道 菜 太 淡。",
        targetPinyin = "Zhèdào cài tài dàn.",
        targetTranslation = "Masakan ini terlalu hambar.",
        correctAnswer = "Masakan ini terlalu hambar.",
        audioToSpeak = "这道菜太淡。",
        options = listOf(
            "Masakan ini terlalu hambar.",
            "Kita harus mengubah kebiasaan buruk begadang.",
            "Saya tidak pernah minum kopi.",
            "Hari ini panasnya luar biasa."
        )
    ),

    Exercise(
        id = "u128_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 适当 休息 一下。",
        targetPinyin = "Qǐng shìdàng xiūxi yíxià.",
        targetTranslation = "Silakan istirahat secukupnya sebentar.",
        correctAnswer = "Silakan istirahat secukupnya sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请适当休息一下。",
        options = listOf(
            "Silakan istirahat secukupnya sebentar.",
            "Berlari bisa membantu tubuh membakar lemak.",
            "Saat sakit sebaiknya makan makanan ringan yang sesuai.",
            "Bajumu dipakai terbalik."
        )
    ),

    Exercise(
        id = "u128_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan ini terlalu hambar.",
        targetHanzi = "这道 菜 太 淡。",
        targetPinyin = "Zhèdào cài tài dàn.",
        wordChips = listOf("这道:Zhèdào", "淡。:dàn.", "菜:cài", "太:tài"),
        correctAnswer = "这道,菜,太,淡。",
        illustrationRes = 0,
        audioToSpeak = "这道菜太淡。"
    ),

    Exercise(
        id = "u128_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan istirahat secukupnya sebentar.",
        targetHanzi = "请 适当 休息 一下。",
        targetPinyin = "Qǐng shìdàng xiūxi yíxià.",
        wordChips = listOf("请:Qǐng", "适当:shìdàng", "休息:xiūxi", "一下。:yíxià."),
        correctAnswer = "请,适当,休息,一下。",
        audioToSpeak = "请适当休息一下。"
    )
)

val bab128Stage5Part2Exercises = listOf(
    Exercise(
        id = "u128_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适当",
        targetPinyin = "shìdàng",
        targetTranslation = "pantas, secukupnya",
        correctAnswer = "pantas, secukupnya",
        audioToSpeak = "适当",
        pictureOptions = listOf(
            PictureOption("u128_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u128_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u128_s5_p2_opt1_1", "pantas, secukupnya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u128_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u128_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "燃烧",
        targetPinyin = "ránshāo",
        targetTranslation = "membakar, menyala",
        correctAnswer = "membakar, menyala",
        audioToSpeak = "燃烧",
        pictureOptions = listOf(
            PictureOption("u128_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u128_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u128_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u128_s5_p2_opt2_1", "membakar, menyala", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u128_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淡",
        targetPinyin = "dàn",
        targetTranslation = "hambar, ringan",
        correctAnswer = "hambar, ringan",
        audioToSpeak = "淡",
        pictureOptions = listOf(
            PictureOption("u128_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u128_s5_p2_q3_pc1_opt4", "hambar, ringan", "", R.drawable.art_action_eat, true),
            PictureOption("u128_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u128_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u128_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s5_p2_m3_1", "淡", "dàn", "hambar, ringan"),
            MatchPairItem("u128_s5_p2_m3_2", "适当", "shìdàng", "pantas, secukupnya"),
            MatchPairItem("u128_s5_p2_m3_3", "燃烧", "ránshāo", "membakar, menyala")
        )
    ),

    Exercise(
        id = "u128_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pantas, secukupnya",
        sentenceWithBlank = "适当 (________)",
        targetHanzi = "适当",
        targetPinyin = "shìdàng",
        correctAnswer = "shidang",
        keyboardKeys = listOf("s", "h", "i", "d", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "适当"
    ),

    Exercise(
        id = "u128_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membakar, menyala",
        sentenceWithBlank = "燃烧 (________)",
        targetHanzi = "燃烧",
        targetPinyin = "ránshāo",
        correctAnswer = "ranshao",
        keyboardKeys = listOf("r", "a", "n", "s", "h", "o", "e", "i", "u", "g", "t", "l"),
        audioToSpeak = "燃烧"
    ),

    Exercise(
        id = "u128_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "跑步 可以 帮助 身体 燃烧 脂肪。",
        targetPinyin = "Pǎobù kěyǐ bāngzhù shēntǐ ránshāo zhīfáng.",
        targetTranslation = "Berlari bisa membantu tubuh membakar lemak.",
        correctAnswer = "Berlari bisa membantu tubuh membakar lemak.",
        audioToSpeak = "跑步可以帮助身体燃烧脂肪。",
        options = listOf(
            "Berlari bisa membantu tubuh membakar lemak.",
            "Saya tidak pernah minum kopi.",
            "Hari ini panasnya luar biasa.",
            "Dia semalam sayangnya terkena flu berat."
        )
    ),

    Exercise(
        id = "u128_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "生病时 应该吃 清淡 适当 的 食物。",
        targetPinyin = "Shēngbìngshí yīnggāichī qīngdàn shìdàng de shíwù.",
        targetTranslation = "Saat sakit sebaiknya makan makanan ringan yang sesuai.",
        correctAnswer = "Saat sakit sebaiknya makan makanan ringan yang sesuai.",
        illustrationRes = 0,
        audioToSpeak = "生病时应该吃清淡适当的食物。",
        options = listOf(
            "Saat sakit sebaiknya makan makanan ringan yang sesuai.",
            "Berlari bisa membantu tubuh membakar lemak.",
            "Bajumu dipakai terbalik.",
            "Tidak boleh melanggar aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u128_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berlari bisa membantu tubuh membakar lemak.",
        targetHanzi = "跑步 可以 帮助 身体 燃烧 脂肪。",
        targetPinyin = "Pǎobù kěyǐ bāngzhù shēntǐ ránshāo zhīfáng.",
        wordChips = listOf("脂肪。:zhīfáng.", "燃烧:ránshāo", "可以:kěyǐ", "跑步:Pǎobù", "帮助:bāngzhù", "身体:shēntǐ"),
        correctAnswer = "跑步,可以,帮助,身体,燃烧,脂肪。",
        illustrationRes = 0,
        audioToSpeak = "跑步可以帮助身体燃烧脂肪。"
    ),

    Exercise(
        id = "u128_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat sakit sebaiknya makan makanan ringan yang sesuai.",
        targetHanzi = "生病时 应该吃 清淡 适当 的 食物。",
        targetPinyin = "Shēngbìngshí yīnggāichī qīngdàn shìdàng de shíwù.",
        wordChips = listOf("适当:shìdàng", "清淡:qīngdàn", "食物。:shíwù.", "应该吃:yīnggāichī", "的:de", "生病时:Shēngbìngshí"),
        correctAnswer = "生病时,应该吃,清淡,适当,的,食物。",
        audioToSpeak = "生病时应该吃清淡适当的食物。"
    )
)
