package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage1Part1Exercises = listOf(
    Exercise(
        id = "u116_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里房屋很新。",
        targetPinyin = "Zhèlǐ fángwū hěn xīn.",
        targetTranslation = "Rumah-rumah di sini sangat baru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:Zhèlǐ", "房屋:fángwū", "很:hěn", "新。:xīn."),
        correctAnswer = "这里,房屋,很,新。",
        audioToSpeak = "这里房屋很新。"
    ),
    Exercise(
        id = "u116_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我居住在北京。",
        targetPinyin = "Wǒ jūzhù zài Běijīng.",
        targetTranslation = "Saya tinggal di Beijing.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("北京。:Běijīng.", "居住:jūzhù", "在:zài", "我:Wǒ"),
        correctAnswer = "我,居住,在,北京。",
        audioToSpeak = "我居住在北京。"
    ),
    Exercise(
        id = "u116_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里房屋很新。",
        targetPinyin = "Zhèlǐ fángwū hěn xīn.",
        targetTranslation = "Rumah-rumah di sini sangat baru.",
        sentenceWithBlank = "____ 房屋 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "新。:xīn.", "房屋:fángwū", "很:hěn"),
        correctAnswer = "这里,新。",
        audioToSpeak = "这里房屋很新。"
    ),
    Exercise(
        id = "u116_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我居住在北京。",
        targetPinyin = "Wǒ jūzhù zài Běijīng.",
        targetTranslation = "Saya tinggal di Beijing.",
        sentenceWithBlank = "____ 居住 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "北京。:Běijīng.", "居住:jūzhù", "在:zài"),
        correctAnswer = "我,北京。",
        audioToSpeak = "我居住在北京。"
    ),
    Exercise(
        id = "u116_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房屋",
        targetPinyin = "fángwū",
        targetTranslation = "Rumah / bangunan",
        correctAnswer = "Rumah / bangunan",
        audioToSpeak = "房屋",
        pictureOptions = listOf(
            PictureOption("u116_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u116_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u116_s1_p1_opt1_1", "Rumah / bangunan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u116_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住房",
        targetPinyin = "zhùfáng",
        targetTranslation = "Hunian / perumahan",
        correctAnswer = "Hunian / perumahan",
        audioToSpeak = "住房",
        pictureOptions = listOf(
            PictureOption("u116_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s1_p1_opt2_1", "Hunian / perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u116_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u116_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u116_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居住",
        targetPinyin = "jūzhù",
        targetTranslation = "Tinggal / bermukim",
        correctAnswer = "Tinggal / bermukim",
        audioToSpeak = "居住",
        pictureOptions = listOf(
            PictureOption("u116_s1_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u116_s1_p1_q3_pc1_opt4", "Tinggal / bermukim", "", R.drawable.art_tour_hotel, true),
            PictureOption("u116_s1_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s1_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u116_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s1_p1_m3_1", "房屋", "fángwū", "Rumah / bangunan"),
            MatchPairItem("u116_s1_p1_m3_2", "住房", "zhùfáng", "Hunian / perumahan"),
            MatchPairItem("u116_s1_p1_m3_3", "居住", "jūzhù", "Tinggal / bermukim")
        )
    ),

    Exercise(
        id = "u116_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rumah / bangunan",
        sentenceWithBlank = "房屋 (________)",
        targetHanzi = "房屋",
        targetPinyin = "fángwū",
        correctAnswer = "fangwu",
        keyboardKeys = listOf("f", "a", "n", "g", "w", "u", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "房屋"
    ),

    Exercise(
        id = "u116_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hunian / perumahan",
        sentenceWithBlank = "住房 (________)",
        targetHanzi = "住房",
        targetPinyin = "zhùfáng",
        correctAnswer = "zhufang",
        keyboardKeys = listOf("z", "h", "u", "f", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "住房"
    ),

    Exercise(
        id = "u116_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 房屋 很 新。",
        targetPinyin = "Zhèlǐ fángwū hěn xīn.",
        targetTranslation = "Rumah-rumah di sini sangat baru.",
        correctAnswer = "Rumah-rumah di sini sangat baru.",
        audioToSpeak = "这里房屋很新。",
        options = listOf(
            "Rumah-rumah di sini sangat baru.",
            "Tolong tulis alamat tempat tinggalmu.",
            "Uang sewa di sini tidak mahal.",
            "Besok kami menginap di hotel ini."
        )
    ),

    Exercise(
        id = "u116_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 居住 在 北京。",
        targetPinyin = "Wǒ jūzhù zài Běijīng.",
        targetTranslation = "Saya tinggal di Beijing.",
        correctAnswer = "Saya tinggal di Beijing.",
        illustrationRes = 0,
        audioToSpeak = "我居住在北京。",
        options = listOf(
            "Saya tinggal di Beijing.",
            "Besok kami menginap di hotel ini.",
            "Uang sewa setiap bulan adalah dua ribu yuan.",
            "Kamar tidur saya sangat bersih."
        )
    ),

    Exercise(
        id = "u116_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah-rumah di sini sangat baru.",
        targetHanzi = "这里 房屋 很 新。",
        targetPinyin = "Zhèlǐ fángwū hěn xīn.",
        wordChips = listOf("这里:Zhèlǐ", "房屋:fángwū", "很:hěn", "新。:xīn."),
        correctAnswer = "这里,房屋,很,新。",
        illustrationRes = 0,
        audioToSpeak = "这里房屋很新。"
    ),

    Exercise(
        id = "u116_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tinggal di Beijing.",
        targetHanzi = "我 居住 在 北京。",
        targetPinyin = "Wǒ jūzhù zài Běijīng.",
        wordChips = listOf("北京。:Běijīng.", "居住:jūzhù", "在:zài", "我:Wǒ"),
        correctAnswer = "我,居住,在,北京。",
        audioToSpeak = "我居住在北京。"
    )
)

val bab116Stage1Part2Exercises = listOf(
    Exercise(
        id = "u116_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住房",
        targetPinyin = "zhùfáng",
        targetTranslation = "Hunian / perumahan",
        correctAnswer = "Hunian / perumahan",
        audioToSpeak = "住房",
        pictureOptions = listOf(
            PictureOption("u116_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u116_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u116_s1_p2_opt1_1", "Hunian / perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u116_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u116_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居住",
        targetPinyin = "jūzhù",
        targetTranslation = "Tinggal / bermukim",
        correctAnswer = "Tinggal / bermukim",
        audioToSpeak = "居住",
        pictureOptions = listOf(
            PictureOption("u116_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u116_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u116_s1_p2_opt2_1", "Tinggal / bermukim", "", R.drawable.art_tour_hotel, true),
            PictureOption("u116_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u116_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "房屋",
        targetPinyin = "fángwū",
        targetTranslation = "Rumah / bangunan",
        correctAnswer = "Rumah / bangunan",
        audioToSpeak = "房屋",
        pictureOptions = listOf(
            PictureOption("u116_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u116_s1_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u116_s1_p2_q3_pc1_opt3", "Rumah / bangunan", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u116_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s1_p2_m3_1", "房屋", "fángwū", "Rumah / bangunan"),
            MatchPairItem("u116_s1_p2_m3_2", "住房", "zhùfáng", "Hunian / perumahan"),
            MatchPairItem("u116_s1_p2_m3_3", "居住", "jūzhù", "Tinggal / bermukim")
        )
    ),

    Exercise(
        id = "u116_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hunian / perumahan",
        sentenceWithBlank = "住房 (________)",
        targetHanzi = "住房",
        targetPinyin = "zhùfáng",
        correctAnswer = "zhufang",
        keyboardKeys = listOf("z", "h", "u", "f", "a", "n", "g", "e", "i", "o", "s", "t"),
        audioToSpeak = "住房"
    ),

    Exercise(
        id = "u116_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tinggal / bermukim",
        sentenceWithBlank = "居住 (________)",
        targetHanzi = "居住",
        targetPinyin = "jūzhù",
        correctAnswer = "juzhu",
        keyboardKeys = listOf("j", "u", "z", "h", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "居住"
    ),

    Exercise(
        id = "u116_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 住房 很大 很 舒服。",
        targetPinyin = "Zhè tào zhùfáng hěndà hěn shūfu.",
        targetTranslation = "Hunian ini sangat besar dan nyaman.",
        correctAnswer = "Hunian ini sangat besar dan nyaman.",
        audioToSpeak = "这套住房很大很舒服。",
        options = listOf(
            "Hunian ini sangat besar dan nyaman.",
            "Uang sewa di sini tidak mahal.",
            "Besok kami menginap di hotel ini.",
            "Uang sewa setiap bulan adalah dua ribu yuan."
        )
    ),

    Exercise(
        id = "u116_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 人 喜欢 在 这里 居住。",
        targetPinyin = "Hěnduō rén xǐhuan zài zhèlǐ jūzhù.",
        targetTranslation = "Banyak orang suka tinggal di sini.",
        correctAnswer = "Banyak orang suka tinggal di sini.",
        illustrationRes = 0,
        audioToSpeak = "很多人喜欢在这里居住。",
        options = listOf(
            "Banyak orang suka tinggal di sini.",
            "Uang sewa setiap bulan adalah dua ribu yuan.",
            "Kamar tidur saya sangat bersih.",
            "Ayah membaca buku di ruang baca."
        )
    ),

    Exercise(
        id = "u116_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hunian ini sangat besar dan nyaman.",
        targetHanzi = "这 套 住房 很大 很 舒服。",
        targetPinyin = "Zhè tào zhùfáng hěndà hěn shūfu.",
        wordChips = listOf("套:tào", "很大:hěndà", "住房:zhùfáng", "这:Zhè", "很:hěn", "舒服。:shūfu."),
        correctAnswer = "这,套,住房,很大,很,舒服。",
        illustrationRes = 0,
        audioToSpeak = "这套住房很大很舒服。"
    ),

    Exercise(
        id = "u116_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak orang suka tinggal di sini.",
        targetHanzi = "很多 人 喜欢 在 这里 居住。",
        targetPinyin = "Hěnduō rén xǐhuan zài zhèlǐ jūzhù.",
        wordChips = listOf("喜欢:xǐhuan", "这里:zhèlǐ", "在:zài", "人:rén", "很多:Hěnduō", "居住。:jūzhù."),
        correctAnswer = "很多,人,喜欢,在,这里,居住。",
        audioToSpeak = "很多人喜欢在这里居住。"
    )
)
