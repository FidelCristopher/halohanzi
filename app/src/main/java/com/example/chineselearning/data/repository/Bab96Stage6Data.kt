package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage6Part1Exercises = listOf(
    Exercise(
        id = "u96_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有许多人。",
        targetPinyin = "Zhèlǐ yǒu xǔduō rén.",
        targetTranslation = "Di sini ada banyak sekali orang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:Zhèlǐ", "人。:rén.", "有:yǒu", "许多:xǔduō"),
        correctAnswer = "这里,有,许多,人。",
        audioToSpeak = "这里有许多人。"
    ),
    Exercise(
        id = "u96_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们俩是朋友。",
        targetPinyin = "Wǒmen liǎ shì péngyou.",
        targetTranslation = "Kami berdua adalah teman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "朋友。:péngyou.", "俩:liǎ", "是:shì"),
        correctAnswer = "我们,俩,是,朋友。",
        audioToSpeak = "我们俩是朋友。"
    ),
    Exercise(
        id = "u96_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有许多人。",
        targetPinyin = "Zhèlǐ yǒu xǔduō rén.",
        targetTranslation = "Di sini ada banyak sekali orang.",
        sentenceWithBlank = "____ 有 许多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "人。:rén.", "有:yǒu", "许多:xǔduō"),
        correctAnswer = "这里,人。",
        audioToSpeak = "这里有许多人。"
    ),
    Exercise(
        id = "u96_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们俩是朋友。",
        targetPinyin = "Wǒmen liǎ shì péngyou.",
        targetTranslation = "Kami berdua adalah teman.",
        sentenceWithBlank = "____ 俩 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "朋友。:péngyou.", "俩:liǎ", "是:shì"),
        correctAnswer = "我们,朋友。",
        audioToSpeak = "我们俩是朋友。"
    ),
    Exercise(
        id = "u96_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "许多",
        targetPinyin = "xǔduō",
        targetTranslation = "Banyak sekali",
        correctAnswer = "Banyak sekali",
        audioToSpeak = "许多",
        pictureOptions = listOf(
            PictureOption("u96_s6_p1_opt1_1", "Banyak sekali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u96_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u96_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "俩",
        targetPinyin = "liǎ",
        targetTranslation = "Berdua / keduanya",
        correctAnswer = "Berdua / keduanya",
        audioToSpeak = "俩",
        pictureOptions = listOf(
            PictureOption("u96_s6_p1_opt2_1", "Berdua / keduanya", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u96_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u96_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u96_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u96_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿童",
        targetPinyin = "értóng",
        targetTranslation = "Anak-anak",
        correctAnswer = "Anak-anak",
        audioToSpeak = "儿童",
        pictureOptions = listOf(
            PictureOption("u96_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u96_s6_p1_q3_pc1_opt2", "Anak-anak", "", R.drawable.art_person_murid, true),
            PictureOption("u96_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u96_s6_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u96_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s6_p1_m3_1", "许多", "xǔduō", "Banyak sekali"),
            MatchPairItem("u96_s6_p1_m3_2", "俩", "liǎ", "Berdua / keduanya"),
            MatchPairItem("u96_s6_p1_m3_3", "儿童", "értóng", "Anak-anak")
        )
    ),

    Exercise(
        id = "u96_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Banyak sekali",
        sentenceWithBlank = "许多 (________)",
        targetHanzi = "许多",
        targetPinyin = "xǔduō",
        correctAnswer = "xuduo",
        keyboardKeys = listOf("x", "u", "d", "o", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "许多"
    ),

    Exercise(
        id = "u96_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdua / keduanya",
        sentenceWithBlank = "俩 (________)",
        targetHanzi = "俩",
        targetPinyin = "liǎ",
        correctAnswer = "lia",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "俩"
    ),

    Exercise(
        id = "u96_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 有 许多 人。",
        targetPinyin = "Zhèlǐ yǒu xǔduō rén.",
        targetTranslation = "Di sini ada banyak sekali orang.",
        correctAnswer = "Di sini ada banyak sekali orang.",
        audioToSpeak = "这里有许多人。",
        options = listOf(
            "Di sini ada banyak sekali orang.",
            "Sampai jumpa sekitar pukul delapan.",
            "Sekarang sudah abad ke-21.",
            "Kebetulan aku juga ingin pergi membeli buku."
        )
    ),

    Exercise(
        id = "u96_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 俩 是 朋友。",
        targetPinyin = "Wǒmen liǎ shì péngyou.",
        targetTranslation = "Kami berdua adalah teman.",
        correctAnswer = "Kami berdua adalah teman.",
        illustrationRes = 0,
        audioToSpeak = "我们俩是朋友。",
        options = listOf(
            "Kami berdua adalah teman.",
            "Di sini ada banyak sekali orang.",
            "Di dalam taman ada banyak sekali anak-anak.",
            "Mereka berdua pergi membeli buku bersama."
        )
    ),

    Exercise(
        id = "u96_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada banyak sekali orang.",
        targetHanzi = "这里 有 许多 人。",
        targetPinyin = "Zhèlǐ yǒu xǔduō rén.",
        wordChips = listOf("这里:Zhèlǐ", "人。:rén.", "有:yǒu", "许多:xǔduō"),
        correctAnswer = "这里,有,许多,人。",
        illustrationRes = 0,
        audioToSpeak = "这里有许多人。"
    ),

    Exercise(
        id = "u96_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berdua adalah teman.",
        targetHanzi = "我们 俩 是 朋友。",
        targetPinyin = "Wǒmen liǎ shì péngyou.",
        wordChips = listOf("我们:Wǒmen", "朋友。:péngyou.", "俩:liǎ", "是:shì"),
        correctAnswer = "我们,俩,是,朋友。",
        audioToSpeak = "我们俩是朋友。"
    )
)

val bab96Stage6Part2Exercises = listOf(
    Exercise(
        id = "u96_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "俩",
        targetPinyin = "liǎ",
        targetTranslation = "Berdua / keduanya",
        correctAnswer = "Berdua / keduanya",
        audioToSpeak = "俩",
        pictureOptions = listOf(
            PictureOption("u96_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u96_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u96_s6_p2_opt1_1", "Berdua / keduanya", "", R.drawable.art_digi_camera, true),
            PictureOption("u96_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u96_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿童",
        targetPinyin = "értóng",
        targetTranslation = "Anak-anak",
        correctAnswer = "Anak-anak",
        audioToSpeak = "儿童",
        pictureOptions = listOf(
            PictureOption("u96_s6_p2_opt2_1", "Anak-anak", "", R.drawable.art_person_murid, true),
            PictureOption("u96_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u96_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u96_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u96_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "许多",
        targetPinyin = "xǔduō",
        targetTranslation = "Banyak sekali",
        correctAnswer = "Banyak sekali",
        audioToSpeak = "许多",
        pictureOptions = listOf(
            PictureOption("u96_s6_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u96_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u96_s6_p2_q3_pc1_opt4", "Banyak sekali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u96_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s6_p2_m3_1", "许多", "xǔduō", "Banyak sekali"),
            MatchPairItem("u96_s6_p2_m3_2", "俩", "liǎ", "Berdua / keduanya"),
            MatchPairItem("u96_s6_p2_m3_3", "儿童", "értóng", "Anak-anak")
        )
    ),

    Exercise(
        id = "u96_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdua / keduanya",
        sentenceWithBlank = "俩 (________)",
        targetHanzi = "俩",
        targetPinyin = "liǎ",
        correctAnswer = "lia",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "俩"
    ),

    Exercise(
        id = "u96_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anak-anak",
        sentenceWithBlank = "儿童 (________)",
        targetHanzi = "儿童",
        targetPinyin = "értóng",
        correctAnswer = "ertong",
        keyboardKeys = listOf("e", "r", "t", "o", "n", "g", "a", "i", "u", "h", "s", "l"),
        audioToSpeak = "儿童"
    ),

    Exercise(
        id = "u96_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 里 有 许多 儿童。",
        targetPinyin = "Gōngyuán lǐ yǒu xǔduō értóng.",
        targetTranslation = "Di dalam taman ada banyak sekali anak-anak.",
        correctAnswer = "Di dalam taman ada banyak sekali anak-anak.",
        audioToSpeak = "公园里有许多儿童。",
        options = listOf(
            "Di dalam taman ada banyak sekali anak-anak.",
            "Sekarang sudah abad ke-21.",
            "Kebetulan aku juga ingin pergi membeli buku.",
            "Ayah bekerja dari rumah."
        )
    ),

    Exercise(
        id = "u96_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 俩 一起 去 买 书。",
        targetPinyin = "Tāmen liǎ yìqǐ qù mǎi shū.",
        targetTranslation = "Mereka berdua pergi membeli buku bersama.",
        correctAnswer = "Mereka berdua pergi membeli buku bersama.",
        illustrationRes = 0,
        audioToSpeak = "他们俩一起去买书。",
        options = listOf(
            "Mereka berdua pergi membeli buku bersama.",
            "Kami berdua adalah teman.",
            "Di dalam taman ada banyak sekali anak-anak.",
            "Pisau ini sangat tajam."
        )
    ),

    Exercise(
        id = "u96_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam taman ada banyak sekali anak-anak.",
        targetHanzi = "公园 里 有 许多 儿童。",
        targetPinyin = "Gōngyuán lǐ yǒu xǔduō értóng.",
        wordChips = listOf("里:lǐ", "有:yǒu", "公园:Gōngyuán", "许多:xǔduō", "儿童。:értóng."),
        correctAnswer = "公园,里,有,许多,儿童。",
        illustrationRes = 0,
        audioToSpeak = "公园里有许多儿童。"
    ),

    Exercise(
        id = "u96_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka berdua pergi membeli buku bersama.",
        targetHanzi = "他们 俩 一起 去 买 书。",
        targetPinyin = "Tāmen liǎ yìqǐ qù mǎi shū.",
        wordChips = listOf("书。:shū.", "他们:Tāmen", "买:mǎi", "一起:yìqǐ", "俩:liǎ", "去:qù"),
        correctAnswer = "他们,俩,一起,去,买,书。",
        audioToSpeak = "他们俩一起去买书。"
    )
)
