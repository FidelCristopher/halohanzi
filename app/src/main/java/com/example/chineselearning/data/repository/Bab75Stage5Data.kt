package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage5Part1Exercises = listOf(
    Exercise(
        id = "u75_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "十减三等于七。",
        targetPinyin = "Shí jiǎn sān děngyú qī.",
        targetTranslation = "Sepuluh dikurangi tiga sama dengan tujuh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("十:Shí", "三:sān", "减:jiǎn", "等于:děngyú", "七。:qī."),
        correctAnswer = "十,减,三,等于,七。",
        audioToSpeak = "十减三等于七。"
    ),
    Exercise(
        id = "u75_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天零下五度。",
        targetPinyin = "Jīntiān língxià wǔ dù.",
        targetTranslation = "Hari ini lima derajat di bawah nol.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "度。:dù.", "五:wǔ", "零下:língxià"),
        correctAnswer = "今天,零下,五,度。",
        audioToSpeak = "今天零下五度。"
    ),
    Exercise(
        id = "u75_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "十减三等于七。",
        targetPinyin = "Shí jiǎn sān děngyú qī.",
        targetTranslation = "Sepuluh dikurangi tiga sama dengan tujuh.",
        sentenceWithBlank = "____ 减 三 等于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("十:Shí", "七。:qī.", "三:sān", "减:jiǎn"),
        correctAnswer = "十,七。",
        audioToSpeak = "十减三等于七。"
    ),
    Exercise(
        id = "u75_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天零下五度。",
        targetPinyin = "Jīntiān língxià wǔ dù.",
        targetTranslation = "Hari ini lima derajat di bawah nol.",
        sentenceWithBlank = "____ 零下 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "度。:dù.", "五:wǔ", "零下:língxià"),
        correctAnswer = "今天,度。",
        audioToSpeak = "今天零下五度。"
    ),
    Exercise(
        id = "u75_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减",
        targetPinyin = "jiǎn",
        targetTranslation = "Mengurangi / kurang",
        correctAnswer = "Mengurangi / kurang",
        audioToSpeak = "减",
        pictureOptions = listOf(
            PictureOption("u75_s5_p1_opt1_1", "Mengurangi / kurang", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u75_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u75_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u75_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u75_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掉",
        targetPinyin = "diào",
        targetTranslation = "Jatuh / turun",
        correctAnswer = "Jatuh / turun",
        audioToSpeak = "掉",
        pictureOptions = listOf(
            PictureOption("u75_s5_p1_opt2_1", "Jatuh / turun", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u75_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u75_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u75_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零下",
        targetPinyin = "língxià",
        targetTranslation = "Di bawah nol",
        correctAnswer = "Di bawah nol",
        audioToSpeak = "零下",
        pictureOptions = listOf(
            PictureOption("u75_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s5_p1_q3_pc1_opt4", "Di bawah nol", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s5_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u75_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u75_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s5_p1_m3_1", "减", "jiǎn", "Mengurangi / kurang"),
            MatchPairItem("u75_s5_p1_m3_2", "掉", "diào", "Jatuh / turun"),
            MatchPairItem("u75_s5_p1_m3_3", "零下", "língxià", "Di bawah nol")
        )
    ),

    Exercise(
        id = "u75_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurangi / kurang",
        sentenceWithBlank = "减 (________)",
        targetHanzi = "减",
        targetPinyin = "jiǎn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "减"
    ),

    Exercise(
        id = "u75_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh / turun",
        sentenceWithBlank = "掉 (________)",
        targetHanzi = "掉",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "掉"
    ),

    Exercise(
        id = "u75_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "十 减 三 等于 七。",
        targetPinyin = "Shí jiǎn sān děngyú qī.",
        targetTranslation = "Sepuluh dikurangi tiga sama dengan tujuh.",
        correctAnswer = "Sepuluh dikurangi tiga sama dengan tujuh.",
        audioToSpeak = "十减三等于七。",
        options = listOf(
            "Sepuluh dikurangi tiga sama dengan tujuh.",
            "Banyak berolahraga dapat meringankan stres kerja.",
            "Suhu udaranya turun.",
            "Harganya turun cukup banyak."
        )
    ),

    Exercise(
        id = "u75_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 零下 五 度。",
        targetPinyin = "Jīntiān língxià wǔ dù.",
        targetTranslation = "Hari ini lima derajat di bawah nol.",
        correctAnswer = "Hari ini lima derajat di bawah nol.",
        illustrationRes = 0,
        audioToSpeak = "今天零下五度。",
        options = listOf(
            "Hari ini lima derajat di bawah nol.",
            "Dompetmu jatuh di lantai.",
            "Musim dingin di sini sering sepuluh derajat di bawah nol.",
            "Pengalamannya sangat kaya."
        )
    ),

    Exercise(
        id = "u75_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepuluh dikurangi tiga sama dengan tujuh.",
        targetHanzi = "十 减 三 等于 七。",
        targetPinyin = "Shí jiǎn sān děngyú qī.",
        wordChips = listOf("十:Shí", "三:sān", "减:jiǎn", "等于:děngyú", "七。:qī."),
        correctAnswer = "十,减,三,等于,七。",
        illustrationRes = 0,
        audioToSpeak = "十减三等于七。"
    ),

    Exercise(
        id = "u75_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini lima derajat di bawah nol.",
        targetHanzi = "今天 零下 五 度。",
        targetPinyin = "Jīntiān língxià wǔ dù.",
        wordChips = listOf("今天:Jīntiān", "度。:dù.", "五:wǔ", "零下:língxià"),
        correctAnswer = "今天,零下,五,度。",
        audioToSpeak = "今天零下五度。"
    )
)

val bab75Stage5Part2Exercises = listOf(
    Exercise(
        id = "u75_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "掉",
        targetPinyin = "diào",
        targetTranslation = "Jatuh / turun",
        correctAnswer = "Jatuh / turun",
        audioToSpeak = "掉",
        pictureOptions = listOf(
            PictureOption("u75_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u75_s5_p2_opt1_1", "Jatuh / turun", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u75_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零下",
        targetPinyin = "língxià",
        targetTranslation = "Di bawah nol",
        correctAnswer = "Di bawah nol",
        audioToSpeak = "零下",
        pictureOptions = listOf(
            PictureOption("u75_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u75_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u75_s5_p2_opt2_1", "Di bawah nol", "", R.drawable.art_pos_down, true)
        )
    ),

    Exercise(
        id = "u75_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减",
        targetPinyin = "jiǎn",
        targetTranslation = "Mengurangi / kurang",
        correctAnswer = "Mengurangi / kurang",
        audioToSpeak = "减",
        pictureOptions = listOf(
            PictureOption("u75_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u75_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u75_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u75_s5_p2_q3_pc1_opt2", "Mengurangi / kurang", "", R.drawable.art_rel_neighbor, true)
        )
    ),
    Exercise(
        id = "u75_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s5_p2_m3_1", "减", "jiǎn", "Mengurangi / kurang"),
            MatchPairItem("u75_s5_p2_m3_2", "掉", "diào", "Jatuh / turun"),
            MatchPairItem("u75_s5_p2_m3_3", "零下", "língxià", "Di bawah nol")
        )
    ),

    Exercise(
        id = "u75_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh / turun",
        sentenceWithBlank = "掉 (________)",
        targetHanzi = "掉",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "掉"
    ),

    Exercise(
        id = "u75_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di bawah nol",
        sentenceWithBlank = "零下 (________)",
        targetHanzi = "零下",
        targetPinyin = "língxià",
        correctAnswer = "lingxia",
        keyboardKeys = listOf("l", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "零下"
    ),

    Exercise(
        id = "u75_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 钱包 掉 在 地上 了。",
        targetPinyin = "Nǐde qiánbāo diào zài dìshàng le.",
        targetTranslation = "Dompetmu jatuh di lantai.",
        correctAnswer = "Dompetmu jatuh di lantai.",
        audioToSpeak = "你的钱包掉在地上了。",
        options = listOf(
            "Dompetmu jatuh di lantai.",
            "Suhu udaranya turun.",
            "Harganya turun cukup banyak.",
            "Perusahaan sedang mencari cara untuk menurunkan biaya."
        )
    ),

    Exercise(
        id = "u75_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冬天 这里 常常 零下 十 度。",
        targetPinyin = "Dōngtiān zhèlǐ chángcháng língxià shí dù.",
        targetTranslation = "Musim dingin di sini sering sepuluh derajat di bawah nol.",
        correctAnswer = "Musim dingin di sini sering sepuluh derajat di bawah nol.",
        illustrationRes = 0,
        audioToSpeak = "冬天这里常常零下十度。",
        options = listOf(
            "Musim dingin di sini sering sepuluh derajat di bawah nol.",
            "Dompetmu jatuh di lantai.",
            "Pengalamannya sangat kaya.",
            "Kita berhasil mengejar kereta."
        )
    ),

    Exercise(
        id = "u75_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dompetmu jatuh di lantai.",
        targetHanzi = "你的 钱包 掉 在 地上 了。",
        targetPinyin = "Nǐde qiánbāo diào zài dìshàng le.",
        wordChips = listOf("掉:diào", "了。:le.", "钱包:qiánbāo", "地上:dìshàng", "你的:Nǐde", "在:zài"),
        correctAnswer = "你的,钱包,掉,在,地上,了。",
        illustrationRes = 0,
        audioToSpeak = "你的钱包掉在地上了。"
    ),

    Exercise(
        id = "u75_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin di sini sering sepuluh derajat di bawah nol.",
        targetHanzi = "冬天 这里 常常 零下 十 度。",
        targetPinyin = "Dōngtiān zhèlǐ chángcháng língxià shí dù.",
        wordChips = listOf("度。:dù.", "冬天:Dōngtiān", "十:shí", "这里:zhèlǐ", "零下:língxià", "常常:chángcháng"),
        correctAnswer = "冬天,这里,常常,零下,十,度。",
        audioToSpeak = "冬天这里常常零下十度。"
    )
)
