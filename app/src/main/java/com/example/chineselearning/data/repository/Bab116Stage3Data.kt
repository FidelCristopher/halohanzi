package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage3Part1Exercises = listOf(
    Exercise(
        id = "u116_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的卧室很干净。",
        targetPinyin = "Wǒde wòshì hěn gānjìng.",
        targetTranslation = "Kamar tidur saya sangat bersih.",
        dialogueSpeakerText = "爸爸在书房看书。",
        dialogueSpeakerPinyin = "Bàba zài shūfáng kànshū.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我的:Wǒde", "卧室:wòshì", "干净。:gānjìng.", "很:hěn"),
        correctAnswer = "我的,卧室,很,干净。",
        audioToSpeak = "我的卧室很干净。"
    ),
    Exercise(
        id = "u116_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸在书房看书。",
        targetPinyin = "Bàba zài shūfáng kànshū.",
        targetTranslation = "Ayah membaca buku di ruang baca.",
        dialogueSpeakerText = "我的卧室很干净。",
        dialogueSpeakerPinyin = "Wǒde wòshì hěn gānjìng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "看书。:kànshū.", "书房:shūfáng", "爸爸:Bàba"),
        correctAnswer = "爸爸,在,书房,看书。",
        audioToSpeak = "爸爸在书房看书。"
    ),
    Exercise(
        id = "u116_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的卧室很干净。",
        targetPinyin = "Wǒde wòshì hěn gānjìng.",
        targetTranslation = "Kamar tidur saya sangat bersih.",
        sentenceWithBlank = "____ 卧室 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "干净。:gānjìng.", "卧室:wòshì", "很:hěn"),
        correctAnswer = "我的,干净。",
        audioToSpeak = "我的卧室很干净。"
    ),
    Exercise(
        id = "u116_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸在书房看书。",
        targetPinyin = "Bàba zài shūfáng kànshū.",
        targetTranslation = "Ayah membaca buku di ruang baca.",
        sentenceWithBlank = "____ 在 书房 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "看书。:kànshū.", "在:zài", "书房:shūfáng"),
        correctAnswer = "爸爸,看书。",
        audioToSpeak = "爸爸在书房看书。"
    ),
    Exercise(
        id = "u116_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卧室",
        targetPinyin = "wòshì",
        targetTranslation = "Kamar tidur",
        correctAnswer = "Kamar tidur",
        audioToSpeak = "卧室",
        pictureOptions = listOf(
            PictureOption("u116_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u116_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u116_s3_p1_opt1_1", "Kamar tidur", "", R.drawable.art_fam_room, true),
            PictureOption("u116_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u116_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书房",
        targetPinyin = "shūfáng",
        targetTranslation = "Ruang baca / kerja",
        correctAnswer = "Ruang baca / kerja",
        audioToSpeak = "书房",
        pictureOptions = listOf(
            PictureOption("u116_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u116_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u116_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u116_s3_p1_opt2_1", "Ruang baca / kerja", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u116_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阳台",
        targetPinyin = "yángtái",
        targetTranslation = "Balkon",
        correctAnswer = "Balkon",
        audioToSpeak = "阳台",
        pictureOptions = listOf(
            PictureOption("u116_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u116_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s3_p1_q3_pc1_opt4", "Balkon", "", R.drawable.art_sun_morning, true),
            PictureOption("u116_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u116_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s3_p1_m3_1", "卧室", "wòshì", "Kamar tidur"),
            MatchPairItem("u116_s3_p1_m3_2", "书房", "shūfáng", "Ruang baca / kerja"),
            MatchPairItem("u116_s3_p1_m3_3", "阳台", "yángtái", "Balkon")
        )
    ),

    Exercise(
        id = "u116_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kamar tidur",
        sentenceWithBlank = "卧室 (________)",
        targetHanzi = "卧室",
        targetPinyin = "wòshì",
        correctAnswer = "woshi",
        keyboardKeys = listOf("w", "o", "s", "h", "i", "a", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "卧室"
    ),

    Exercise(
        id = "u116_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ruang baca / kerja",
        sentenceWithBlank = "书房 (________)",
        targetHanzi = "书房",
        targetPinyin = "shūfáng",
        correctAnswer = "shufang",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "n", "g", "e", "i", "o", "t", "l"),
        audioToSpeak = "书房"
    ),

    Exercise(
        id = "u116_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 卧室 很 干净。",
        targetPinyin = "Wǒde wòshì hěn gānjìng.",
        targetTranslation = "Kamar tidur saya sangat bersih.",
        correctAnswer = "Kamar tidur saya sangat bersih.",
        audioToSpeak = "我的卧室很干净。",
        options = listOf(
            "Kamar tidur saya sangat bersih.",
            "Uang sewa setiap bulan adalah dua ribu yuan.",
            "Ayah membaca buku di ruang baca.",
            "Ibu suka minum teh di balkon."
        )
    ),

    Exercise(
        id = "u116_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 在 书房 看书。",
        targetPinyin = "Bàba zài shūfáng kànshū.",
        targetTranslation = "Ayah membaca buku di ruang baca.",
        correctAnswer = "Ayah membaca buku di ruang baca.",
        illustrationRes = 0,
        audioToSpeak = "爸爸在书房看书。",
        options = listOf(
            "Ayah membaca buku di ruang baca.",
            "Dinding ini sangat putih.",
            "Di atas ambang jendela ada bunga.",
            "Bagian dalam rumah ini sangat indah."
        )
    ),

    Exercise(
        id = "u116_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamar tidur saya sangat bersih.",
        targetHanzi = "我的 卧室 很 干净。",
        targetPinyin = "Wǒde wòshì hěn gānjìng.",
        wordChips = listOf("我的:Wǒde", "卧室:wòshì", "干净。:gānjìng.", "很:hěn"),
        correctAnswer = "我的,卧室,很,干净。",
        illustrationRes = 0,
        audioToSpeak = "我的卧室很干净。"
    ),

    Exercise(
        id = "u116_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah membaca buku di ruang baca.",
        targetHanzi = "爸爸 在 书房 看书。",
        targetPinyin = "Bàba zài shūfáng kànshū.",
        wordChips = listOf("在:zài", "看书。:kànshū.", "书房:shūfáng", "爸爸:Bàba"),
        correctAnswer = "爸爸,在,书房,看书。",
        audioToSpeak = "爸爸在书房看书。"
    )
)

val bab116Stage3Part2Exercises = listOf(
    Exercise(
        id = "u116_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书房",
        targetPinyin = "shūfáng",
        targetTranslation = "Ruang baca / kerja",
        correctAnswer = "Ruang baca / kerja",
        audioToSpeak = "书房",
        pictureOptions = listOf(
            PictureOption("u116_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u116_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u116_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u116_s3_p2_opt1_1", "Ruang baca / kerja", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u116_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阳台",
        targetPinyin = "yángtái",
        targetTranslation = "Balkon",
        correctAnswer = "Balkon",
        audioToSpeak = "阳台",
        pictureOptions = listOf(
            PictureOption("u116_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u116_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s3_p2_opt2_1", "Balkon", "", R.drawable.art_sun_morning, true),
            PictureOption("u116_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u116_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卧室",
        targetPinyin = "wòshì",
        targetTranslation = "Kamar tidur",
        correctAnswer = "Kamar tidur",
        audioToSpeak = "卧室",
        pictureOptions = listOf(
            PictureOption("u116_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u116_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u116_s3_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u116_s3_p2_q3_pc1_opt2", "Kamar tidur", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u116_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s3_p2_m3_1", "卧室", "wòshì", "Kamar tidur"),
            MatchPairItem("u116_s3_p2_m3_2", "书房", "shūfáng", "Ruang baca / kerja"),
            MatchPairItem("u116_s3_p2_m3_3", "阳台", "yángtái", "Balkon")
        )
    ),

    Exercise(
        id = "u116_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ruang baca / kerja",
        sentenceWithBlank = "书房 (________)",
        targetHanzi = "书房",
        targetPinyin = "shūfáng",
        correctAnswer = "shufang",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "n", "g", "e", "i", "o", "t", "l"),
        audioToSpeak = "书房"
    ),

    Exercise(
        id = "u116_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Balkon",
        sentenceWithBlank = "阳台 (________)",
        targetHanzi = "阳台",
        targetPinyin = "yángtái",
        correctAnswer = "yangtai",
        keyboardKeys = listOf("y", "a", "n", "g", "t", "i", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "阳台"
    ),

    Exercise(
        id = "u116_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 喜欢 在 阳台 喝 茶。",
        targetPinyin = "Māma xǐhuan zài yángtái hē chá.",
        targetTranslation = "Ibu suka minum teh di balkon.",
        correctAnswer = "Ibu suka minum teh di balkon.",
        audioToSpeak = "妈妈喜欢在阳台喝茶。",
        options = listOf(
            "Ibu suka minum teh di balkon.",
            "Kamar tidur saya sangat bersih.",
            "Ayah membaca buku di ruang baca.",
            "Rumah ini memiliki dua kamar tidur."
        )
    ),

    Exercise(
        id = "u116_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 家 有 两 间 卧室。",
        targetPinyin = "Zhège jiā yǒu liǎng jiān wòshì.",
        targetTranslation = "Rumah ini memiliki dua kamar tidur.",
        correctAnswer = "Rumah ini memiliki dua kamar tidur.",
        illustrationRes = 0,
        audioToSpeak = "这个家有两间卧室。",
        options = listOf(
            "Rumah ini memiliki dua kamar tidur.",
            "Di atas ambang jendela ada bunga.",
            "Bagian dalam rumah ini sangat indah.",
            "Kucing kecil suka duduk di atas ambang jendela."
        )
    ),

    Exercise(
        id = "u116_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu suka minum teh di balkon.",
        targetHanzi = "妈妈 喜欢 在 阳台 喝 茶。",
        targetPinyin = "Māma xǐhuan zài yángtái hē chá.",
        wordChips = listOf("在:zài", "阳台:yángtái", "喜欢:xǐhuan", "茶。:chá.", "喝:hē", "妈妈:Māma"),
        correctAnswer = "妈妈,喜欢,在,阳台,喝,茶。",
        illustrationRes = 0,
        audioToSpeak = "妈妈喜欢在阳台喝茶。"
    ),

    Exercise(
        id = "u116_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah ini memiliki dua kamar tidur.",
        targetHanzi = "这个 家 有 两 间 卧室。",
        targetPinyin = "Zhège jiā yǒu liǎng jiān wòshì.",
        wordChips = listOf("这个:Zhège", "间:jiān", "卧室。:wòshì.", "两:liǎng", "有:yǒu", "家:jiā"),
        correctAnswer = "这个,家,有,两,间,卧室。",
        audioToSpeak = "这个家有两间卧室。"
    )
)
