package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage2Part1Exercises = listOf(
    Exercise(
        id = "u197_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我最爱吃妈妈做的家常菜",
        targetPinyin = "Wǒ zuì ài chī māma zuò de jiācháng cài",
        targetTranslation = "Saya paling suka makan masakan rumahan buatan ibu.",
        dialogueSpeakerText = "中午十二点是餐厅用餐高峰期",
        dialogueSpeakerPinyin = "Zhōngwǔ shí èr diǎn shì cāntīng yòngcān gāofēngqī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "爱:ài", "家常:jiācháng", "菜:cài", "妈妈:māma", "最:zuì", "吃:chī", "做:zuò", "的:de"),
        correctAnswer = "我,最,爱,吃,妈妈,做,的,家常,菜",
        audioToSpeak = "我最爱吃妈妈做的家常菜"
    ),
    Exercise(
        id = "u197_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中午十二点是餐厅用餐高峰期",
        targetPinyin = "Zhōngwǔ shí èr diǎn shì cāntīng yòngcān gāofēngqī",
        targetTranslation = "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
        dialogueSpeakerText = "我最爱吃妈妈做的家常菜",
        dialogueSpeakerPinyin = "Wǒ zuì ài chī māma zuò de jiācháng cài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("用餐:yòngcān", "高峰期:gāofēngqī", "是:shì", "二:èr", "中午:Zhōngwǔ", "餐厅:cāntīng", "点:diǎn", "十:shí"),
        correctAnswer = "中午,十,二,点,是,餐厅,用餐,高峰期",
        audioToSpeak = "中午十二点是餐厅用餐高峰期"
    ),
    Exercise(
        id = "u197_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我最爱吃妈妈做的家常菜",
        targetPinyin = "Wǒ zuì ài chī māma zuò de jiācháng cài",
        targetTranslation = "Saya paling suka makan masakan rumahan buatan ibu.",
        sentenceWithBlank = "____ 最 爱 吃 妈妈 做 的 家常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "菜:cài", "爱:ài", "家常:jiācháng"),
        correctAnswer = "我,菜",
        audioToSpeak = "我最爱吃妈妈做的家常菜"
    ),
    Exercise(
        id = "u197_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中午十二点是餐厅用餐高峰期",
        targetPinyin = "Zhōngwǔ shí èr diǎn shì cāntīng yòngcān gāofēngqī",
        targetTranslation = "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
        sentenceWithBlank = "____ 十 二 点 是 餐厅 用餐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中午:Zhōngwǔ", "高峰期:gāofēngqī", "用餐:yòngcān", "是:shì"),
        correctAnswer = "中午,高峰期",
        audioToSpeak = "中午十二点是餐厅用餐高峰期"
    ),
    Exercise(
        id = "u197_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家常",
        targetPinyin = "jiācháng",
        targetTranslation = "rumahan / sehari-hari",
        correctAnswer = "rumahan / sehari-hari",
        audioToSpeak = "家常",
        pictureOptions = listOf(
            PictureOption("u197_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u197_s2_p1_opt1_1", "rumahan / sehari-hari", "", R.drawable.art_fam_home, true),
            PictureOption("u197_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u197_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u197_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用餐",
        targetPinyin = "yòngcān",
        targetTranslation = "bersantap / makan",
        correctAnswer = "bersantap / makan",
        audioToSpeak = "用餐",
        pictureOptions = listOf(
            PictureOption("u197_s2_p1_opt2_1", "bersantap / makan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u197_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u197_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u197_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u197_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮用水",
        targetPinyin = "yǐnyòngshuǐ",
        targetTranslation = "air minum",
        correctAnswer = "air minum",
        audioToSpeak = "饮用水",
        pictureOptions = listOf(
            PictureOption("u197_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u197_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u197_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u197_s2_p1_q3_pc1_opt2", "air minum", "", R.drawable.art_food_water, true)
        )
    ),
    Exercise(
        id = "u197_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s2_p1_m3_1", "家常", "jiācháng", "rumahan / sehari-hari"),
            MatchPairItem("u197_s2_p1_m3_2", "用餐", "yòngcān", "bersantap / makan"),
            MatchPairItem("u197_s2_p1_m3_3", "饮用水", "yǐnyòngshuǐ", "air minum")
        )
    ),

    Exercise(
        id = "u197_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumahan / sehari-hari",
        sentenceWithBlank = "家常 (________)",
        targetHanzi = "家常",
        targetPinyin = "jiācháng",
        correctAnswer = "jiachang",
        keyboardKeys = listOf("j", "i", "a", "c", "h", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "家常"
    ),

    Exercise(
        id = "u197_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersantap / makan",
        sentenceWithBlank = "用餐 (________)",
        targetHanzi = "用餐",
        targetPinyin = "yòngcān",
        correctAnswer = "yongcan",
        keyboardKeys = listOf("y", "o", "n", "g", "c", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "用餐"
    ),

    Exercise(
        id = "u197_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 爱 吃 妈妈 做 的 家常 菜",
        targetPinyin = "Wǒ zuì ài chī māma zuò de jiācháng cài",
        targetTranslation = "Saya paling suka makan masakan rumahan buatan ibu.",
        correctAnswer = "Saya paling suka makan masakan rumahan buatan ibu.",
        audioToSpeak = "我最爱吃妈妈做的家常菜",
        options = listOf(
            "Saya paling suka makan masakan rumahan buatan ibu.",
            "Di taman tersedia mesin air minum gratis.",
            "Selamat menikmati santapan di ruang makan para tamu.",
            "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga."
        )
    ),

    Exercise(
        id = "u197_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中午 十 二 点 是 餐厅 用餐 高峰期",
        targetPinyin = "Zhōngwǔ shí èr diǎn shì cāntīng yòngcān gāofēngqī",
        targetTranslation = "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
        correctAnswer = "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
        illustrationRes = 0,
        audioToSpeak = "中午十二点是餐厅用餐高峰期",
        options = listOf(
            "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
            "Di halaman kampung masih ada sebuah sumur tua.",
            "Matahari sudah keluar, cepat jemur pakaian di luar.",
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh."
        )
    ),

    Exercise(
        id = "u197_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya paling suka makan masakan rumahan buatan ibu.",
        targetHanzi = "我 最 爱 吃 妈妈 做 的 家常 菜",
        targetPinyin = "Wǒ zuì ài chī māma zuò de jiācháng cài",
        wordChips = listOf("我:Wǒ", "爱:ài", "家常:jiācháng", "菜:cài", "妈妈:māma", "最:zuì", "吃:chī", "做:zuò", "的:de"),
        correctAnswer = "我,最,爱,吃,妈妈,做,的,家常,菜",
        illustrationRes = 0,
        audioToSpeak = "我最爱吃妈妈做的家常菜"
    ),

    Exercise(
        id = "u197_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jam dua belas siang adalah jam sibuk bersantap di restoran.",
        targetHanzi = "中午 十 二 点 是 餐厅 用餐 高峰期",
        targetPinyin = "Zhōngwǔ shí èr diǎn shì cāntīng yòngcān gāofēngqī",
        wordChips = listOf("用餐:yòngcān", "高峰期:gāofēngqī", "是:shì", "二:èr", "中午:Zhōngwǔ", "餐厅:cāntīng", "点:diǎn", "十:shí"),
        correctAnswer = "中午,十,二,点,是,餐厅,用餐,高峰期",
        audioToSpeak = "中午十二点是餐厅用餐高峰期"
    )
)

val bab197Stage2Part2Exercises = listOf(
    Exercise(
        id = "u197_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用餐",
        targetPinyin = "yòngcān",
        targetTranslation = "bersantap / makan",
        correctAnswer = "bersantap / makan",
        audioToSpeak = "用餐",
        pictureOptions = listOf(
            PictureOption("u197_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u197_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u197_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u197_s2_p2_opt1_1", "bersantap / makan", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u197_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮用水",
        targetPinyin = "yǐnyòngshuǐ",
        targetTranslation = "air minum",
        correctAnswer = "air minum",
        audioToSpeak = "饮用水",
        pictureOptions = listOf(
            PictureOption("u197_s2_p2_opt2_1", "air minum", "", R.drawable.art_food_water, true),
            PictureOption("u197_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u197_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u197_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u197_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家常",
        targetPinyin = "jiācháng",
        targetTranslation = "rumahan / sehari-hari",
        correctAnswer = "rumahan / sehari-hari",
        audioToSpeak = "家常",
        pictureOptions = listOf(
            PictureOption("u197_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u197_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u197_s2_p2_q3_pc1_opt4", "rumahan / sehari-hari", "", R.drawable.art_fam_home, true),
            PictureOption("u197_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u197_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s2_p2_m3_1", "家常", "jiācháng", "rumahan / sehari-hari"),
            MatchPairItem("u197_s2_p2_m3_2", "用餐", "yòngcān", "bersantap / makan"),
            MatchPairItem("u197_s2_p2_m3_3", "饮用水", "yǐnyòngshuǐ", "air minum")
        )
    ),

    Exercise(
        id = "u197_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersantap / makan",
        sentenceWithBlank = "用餐 (________)",
        targetHanzi = "用餐",
        targetPinyin = "yòngcān",
        correctAnswer = "yongcan",
        keyboardKeys = listOf("y", "o", "n", "g", "c", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "用餐"
    ),

    Exercise(
        id = "u197_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air minum",
        sentenceWithBlank = "饮用水 (________)",
        targetHanzi = "饮用水",
        targetPinyin = "yǐnyòngshuǐ",
        correctAnswer = "yinyongshui",
        keyboardKeys = listOf("y", "i", "n", "o", "g", "s", "h", "u", "a", "e", "t", "l"),
        audioToSpeak = "饮用水"
    ),

    Exercise(
        id = "u197_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 里 设有 免费 的 饮用水 机器",
        targetPinyin = "Gōngyuán lǐ shèyǒu miǎnfèi de yǐnyòngshuǐ jīqì",
        targetTranslation = "Di taman tersedia mesin air minum gratis.",
        correctAnswer = "Di taman tersedia mesin air minum gratis.",
        audioToSpeak = "公园里设有免费的饮用水机器",
        options = listOf(
            "Di taman tersedia mesin air minum gratis.",
            "Selamat menikmati santapan di ruang makan para tamu.",
            "Desa ini seluruhnya memiliki lebih dari dua ratus keluarga.",
            "Di halaman kampung masih ada sebuah sumur tua."
        )
    ),

    Exercise(
        id = "u197_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "欢迎 各位 贵宾 移步 餐厅 用餐",
        targetPinyin = "Huānyíng gèwèi guìbīn yíbù cāntīng yòngcān",
        targetTranslation = "Selamat menikmati santapan di ruang makan para tamu.",
        correctAnswer = "Selamat menikmati santapan di ruang makan para tamu.",
        illustrationRes = 0,
        audioToSpeak = "欢迎各位贵宾移步餐厅用餐",
        options = listOf(
            "Selamat menikmati santapan di ruang makan para tamu.",
            "Matahari sudah keluar, cepat jemur pakaian di luar.",
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
            "Beberapa hari lalu kebijakan baru ini resmi berlaku."
        )
    ),

    Exercise(
        id = "u197_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di taman tersedia mesin air minum gratis.",
        targetHanzi = "公园 里 设有 免费 的 饮用水 机器",
        targetPinyin = "Gōngyuán lǐ shèyǒu miǎnfèi de yǐnyòngshuǐ jīqì",
        wordChips = listOf("设有:shèyǒu", "的:de", "免费:miǎnfèi", "公园:Gōngyuán", "机器:jīqì", "饮用水:yǐnyòngshuǐ", "里:lǐ"),
        correctAnswer = "公园,里,设有,免费,的,饮用水,机器",
        illustrationRes = 0,
        audioToSpeak = "公园里设有免费的饮用水机器"
    ),

    Exercise(
        id = "u197_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat menikmati santapan di ruang makan para tamu.",
        targetHanzi = "欢迎 各位 贵宾 移步 餐厅 用餐",
        targetPinyin = "Huānyíng gèwèi guìbīn yíbù cāntīng yòngcān",
        wordChips = listOf("餐厅:cāntīng", "贵宾:guìbīn", "用餐:yòngcān", "各位:gèwèi", "欢迎:Huānyíng", "移步:yíbù"),
        correctAnswer = "欢迎,各位,贵宾,移步,餐厅,用餐",
        audioToSpeak = "欢迎各位贵宾移步餐厅用餐"
    )
)
