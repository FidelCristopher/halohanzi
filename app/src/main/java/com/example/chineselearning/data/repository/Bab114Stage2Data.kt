package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage2Part1Exercises = listOf(
    Exercise(
        id = "u114_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请爱护公园花草。",
        targetPinyin = "Qǐng àihù gōngyuán huācǎo.",
        targetTranslation = "Tolong rawat tanaman di taman.",
        dialogueSpeakerText = "我们要珍惜时间。",
        dialogueSpeakerPinyin = "Wǒmen yào zhēnxī shíjiān.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "爱护:àihù", "公园:gōngyuán", "花草。:huācǎo."),
        correctAnswer = "请,爱护,公园,花草。",
        audioToSpeak = "请爱护公园花草。"
    ),
    Exercise(
        id = "u114_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要珍惜时间。",
        targetPinyin = "Wǒmen yào zhēnxī shíjiān.",
        targetTranslation = "Kita harus menghargai waktu.",
        dialogueSpeakerText = "请爱护公园花草。",
        dialogueSpeakerPinyin = "Qǐng àihù gōngyuán huācǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时间。:shíjiān.", "我们:Wǒmen", "要:yào", "珍惜:zhēnxī"),
        correctAnswer = "我们,要,珍惜,时间。",
        audioToSpeak = "我们要珍惜时间。"
    ),
    Exercise(
        id = "u114_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请爱护公园花草。",
        targetPinyin = "Qǐng àihù gōngyuán huācǎo.",
        targetTranslation = "Tolong rawat tanaman di taman.",
        sentenceWithBlank = "____ 爱护 公园 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "花草。:huācǎo.", "爱护:àihù", "公园:gōngyuán"),
        correctAnswer = "请,花草。",
        audioToSpeak = "请爱护公园花草。"
    ),
    Exercise(
        id = "u114_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要珍惜时间。",
        targetPinyin = "Wǒmen yào zhēnxī shíjiān.",
        targetTranslation = "Kita harus menghargai waktu.",
        sentenceWithBlank = "____ 要 珍惜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "时间。:shíjiān.", "要:yào", "珍惜:zhēnxī"),
        correctAnswer = "我们,时间。",
        audioToSpeak = "我们要珍惜时间。"
    ),
    Exercise(
        id = "u114_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱护",
        targetPinyin = "àihù",
        targetTranslation = "Merawat dengan baik",
        correctAnswer = "Merawat dengan baik",
        audioToSpeak = "爱护",
        pictureOptions = listOf(
            PictureOption("u114_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u114_s2_p1_opt1_1", "Merawat dengan baik", "", R.drawable.art_rel_couple, true),
            PictureOption("u114_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u114_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍惜",
        targetPinyin = "zhēnxī",
        targetTranslation = "Menghargai / menjaga",
        correctAnswer = "Menghargai / menjaga",
        audioToSpeak = "珍惜",
        pictureOptions = listOf(
            PictureOption("u114_s2_p1_opt2_1", "Menghargai / menjaga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u114_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u114_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u114_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u114_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝贝",
        targetPinyin = "bǎobèi",
        targetTranslation = "Buah hati / pusaka",
        correctAnswer = "Buah hati / pusaka",
        audioToSpeak = "宝贝",
        pictureOptions = listOf(
            PictureOption("u114_s2_p1_q3_pc1_opt2", "Buah hati / pusaka", "", R.drawable.art_hobby_painting, true),
            PictureOption("u114_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u114_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u114_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s2_p1_m3_1", "爱护", "àihù", "Merawat dengan baik"),
            MatchPairItem("u114_s2_p1_m3_2", "珍惜", "zhēnxī", "Menghargai / menjaga"),
            MatchPairItem("u114_s2_p1_m3_3", "宝贝", "bǎobèi", "Buah hati / pusaka")
        )
    ),

    Exercise(
        id = "u114_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merawat dengan baik",
        sentenceWithBlank = "爱护 (________)",
        targetHanzi = "爱护",
        targetPinyin = "àihù",
        correctAnswer = "aihu",
        keyboardKeys = listOf("a", "i", "h", "u", "e", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "爱护"
    ),

    Exercise(
        id = "u114_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghargai / menjaga",
        sentenceWithBlank = "珍惜 (________)",
        targetHanzi = "珍惜",
        targetPinyin = "zhēnxī",
        correctAnswer = "zhenxi",
        keyboardKeys = listOf("z", "h", "e", "n", "x", "i", "a", "o", "u", "g", "s", "t"),
        audioToSpeak = "珍惜"
    ),

    Exercise(
        id = "u114_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 爱护 公园 花草。",
        targetPinyin = "Qǐng àihù gōngyuán huācǎo.",
        targetTranslation = "Tolong rawat tanaman di taman.",
        correctAnswer = "Tolong rawat tanaman di taman.",
        audioToSpeak = "请爱护公园花草。",
        options = listOf(
            "Tolong rawat tanaman di taman.",
            "Bayi kecil adalah buah hati ayah dan ibu.",
            "Semua orang harus menghargai kesempatan baik ini.",
            "Aku sangat mempercayaimu."
        )
    ),

    Exercise(
        id = "u114_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 珍惜 时间。",
        targetPinyin = "Wǒmen yào zhēnxī shíjiān.",
        targetTranslation = "Kita harus menghargai waktu.",
        correctAnswer = "Kita harus menghargai waktu.",
        illustrationRes = 0,
        audioToSpeak = "我们要珍惜时间。",
        options = listOf(
            "Kita harus menghargai waktu.",
            "Menjadi orang harus menjaga kepercayaan.",
            "Terima kasih atas kepercayaan semuanya kepadaku.",
            "Kredibilitas toko ini selalu sangat baik."
        )
    ),

    Exercise(
        id = "u114_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong rawat tanaman di taman.",
        targetHanzi = "请 爱护 公园 花草。",
        targetPinyin = "Qǐng àihù gōngyuán huācǎo.",
        wordChips = listOf("请:Qǐng", "爱护:àihù", "公园:gōngyuán", "花草。:huācǎo."),
        correctAnswer = "请,爱护,公园,花草。",
        illustrationRes = 0,
        audioToSpeak = "请爱护公园花草。"
    ),

    Exercise(
        id = "u114_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghargai waktu.",
        targetHanzi = "我们 要 珍惜 时间。",
        targetPinyin = "Wǒmen yào zhēnxī shíjiān.",
        wordChips = listOf("时间。:shíjiān.", "我们:Wǒmen", "要:yào", "珍惜:zhēnxī"),
        correctAnswer = "我们,要,珍惜,时间。",
        audioToSpeak = "我们要珍惜时间。"
    )
)

val bab114Stage2Part2Exercises = listOf(
    Exercise(
        id = "u114_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍惜",
        targetPinyin = "zhēnxī",
        targetTranslation = "Menghargai / menjaga",
        correctAnswer = "Menghargai / menjaga",
        audioToSpeak = "珍惜",
        pictureOptions = listOf(
            PictureOption("u114_s2_p2_opt1_1", "Menghargai / menjaga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u114_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u114_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u114_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝贝",
        targetPinyin = "bǎobèi",
        targetTranslation = "Buah hati / pusaka",
        correctAnswer = "Buah hati / pusaka",
        audioToSpeak = "宝贝",
        pictureOptions = listOf(
            PictureOption("u114_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s2_p2_opt2_1", "Buah hati / pusaka", "", R.drawable.art_hobby_painting, true),
            PictureOption("u114_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u114_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u114_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱护",
        targetPinyin = "àihù",
        targetTranslation = "Merawat dengan baik",
        correctAnswer = "Merawat dengan baik",
        audioToSpeak = "爱护",
        pictureOptions = listOf(
            PictureOption("u114_s2_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s2_p2_q3_pc1_opt4", "Merawat dengan baik", "", R.drawable.art_rel_couple, true),
            PictureOption("u114_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s2_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u114_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s2_p2_m3_1", "爱护", "àihù", "Merawat dengan baik"),
            MatchPairItem("u114_s2_p2_m3_2", "珍惜", "zhēnxī", "Menghargai / menjaga"),
            MatchPairItem("u114_s2_p2_m3_3", "宝贝", "bǎobèi", "Buah hati / pusaka")
        )
    ),

    Exercise(
        id = "u114_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghargai / menjaga",
        sentenceWithBlank = "珍惜 (________)",
        targetHanzi = "珍惜",
        targetPinyin = "zhēnxī",
        correctAnswer = "zhenxi",
        keyboardKeys = listOf("z", "h", "e", "n", "x", "i", "a", "o", "u", "g", "s", "t"),
        audioToSpeak = "珍惜"
    ),

    Exercise(
        id = "u114_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buah hati / pusaka",
        sentenceWithBlank = "宝贝 (________)",
        targetHanzi = "宝贝",
        targetPinyin = "bǎobèi",
        correctAnswer = "baobei",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "宝贝"
    ),

    Exercise(
        id = "u114_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小宝宝 是 爸爸 妈妈 的 宝贝。",
        targetPinyin = "Xiǎobǎobao shì bàba māma de bǎobèi.",
        targetTranslation = "Bayi kecil adalah buah hati ayah dan ibu.",
        correctAnswer = "Bayi kecil adalah buah hati ayah dan ibu.",
        audioToSpeak = "小宝宝是爸爸妈妈的宝贝。",
        options = listOf(
            "Bayi kecil adalah buah hati ayah dan ibu.",
            "Semua orang harus menghargai kesempatan baik ini.",
            "Aku sangat mempercayaimu.",
            "Menjadi orang harus menjaga kepercayaan."
        )
    ),

    Exercise(
        id = "u114_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 要 珍惜 这次 好 机会。",
        targetPinyin = "Dàjiā yào zhēnxī zhècì hǎo jīhuì.",
        targetTranslation = "Semua orang harus menghargai kesempatan baik ini.",
        correctAnswer = "Semua orang harus menghargai kesempatan baik ini.",
        illustrationRes = 0,
        audioToSpeak = "大家要珍惜这次好机会。",
        options = listOf(
            "Semua orang harus menghargai kesempatan baik ini.",
            "Terima kasih atas kepercayaan semuanya kepadaku.",
            "Kredibilitas toko ini selalu sangat baik.",
            "Silakan masuk dengan menunjukkan tiket."
        )
    ),

    Exercise(
        id = "u114_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bayi kecil adalah buah hati ayah dan ibu.",
        targetHanzi = "小宝宝 是 爸爸 妈妈 的 宝贝。",
        targetPinyin = "Xiǎobǎobao shì bàba māma de bǎobèi.",
        wordChips = listOf("是:shì", "小宝宝:Xiǎobǎobao", "的:de", "妈妈:māma", "宝贝。:bǎobèi.", "爸爸:bàba"),
        correctAnswer = "小宝宝,是,爸爸,妈妈,的,宝贝。",
        illustrationRes = 0,
        audioToSpeak = "小宝宝是爸爸妈妈的宝贝。"
    ),

    Exercise(
        id = "u114_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang harus menghargai kesempatan baik ini.",
        targetHanzi = "大家 要 珍惜 这次 好 机会。",
        targetPinyin = "Dàjiā yào zhēnxī zhècì hǎo jīhuì.",
        wordChips = listOf("大家:Dàjiā", "这次:zhècì", "要:yào", "珍惜:zhēnxī", "好:hǎo", "机会。:jīhuì."),
        correctAnswer = "大家,要,珍惜,这次,好,机会。",
        audioToSpeak = "大家要珍惜这次好机会。"
    )
)
