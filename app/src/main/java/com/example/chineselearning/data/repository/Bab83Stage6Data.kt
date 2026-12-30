package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage6Part1Exercises = listOf(
    Exercise(
        id = "u83_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家旅馆很干净。",
        targetPinyin = "Zhèjiā lǚguǎn hěn gānjìng.",
        targetTranslation = "Penginapan ini sangat bersih.",
        dialogueSpeakerText = "爸爸在客厅看电视。",
        dialogueSpeakerPinyin = "Bàba zài kètīng kàn diànshì.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("干净。:gānjìng.", "旅馆:lǚguǎn", "这家:Zhèjiā", "很:hěn"),
        correctAnswer = "这家,旅馆,很,干净。",
        audioToSpeak = "这家旅馆很干净。"
    ),
    Exercise(
        id = "u83_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸在客厅看电视。",
        targetPinyin = "Bàba zài kètīng kàn diànshì.",
        targetTranslation = "Ayah menonton televisi di ruang tamu.",
        dialogueSpeakerText = "这家旅馆很干净。",
        dialogueSpeakerPinyin = "Zhèjiā lǚguǎn hěn gānjìng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "客厅:kètīng", "爸爸:Bàba", "看:kàn", "电视。:diànshì."),
        correctAnswer = "爸爸,在,客厅,看,电视。",
        audioToSpeak = "爸爸在客厅看电视。"
    ),
    Exercise(
        id = "u83_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家旅馆很干净。",
        targetPinyin = "Zhèjiā lǚguǎn hěn gānjìng.",
        targetTranslation = "Penginapan ini sangat bersih.",
        sentenceWithBlank = "____ 旅馆 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "干净。:gānjìng.", "旅馆:lǚguǎn", "很:hěn"),
        correctAnswer = "这家,干净。",
        audioToSpeak = "这家旅馆很干净。"
    ),
    Exercise(
        id = "u83_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸在客厅看电视。",
        targetPinyin = "Bàba zài kètīng kàn diànshì.",
        targetTranslation = "Ayah menonton televisi di ruang tamu.",
        sentenceWithBlank = "____ 在 客厅 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "电视。:diànshì.", "在:zài", "客厅:kètīng"),
        correctAnswer = "爸爸,电视。",
        audioToSpeak = "爸爸在客厅看电视。"
    ),
    Exercise(
        id = "u83_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅馆",
        targetPinyin = "lǚguǎn",
        targetTranslation = "Penginapan / hotel",
        correctAnswer = "Penginapan / hotel",
        audioToSpeak = "旅馆",
        pictureOptions = listOf(
            PictureOption("u83_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u83_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u83_s6_p1_opt1_1", "Penginapan / hotel", "", R.drawable.art_tour_hotel, true)
        )
    ),

    Exercise(
        id = "u83_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大厅",
        targetPinyin = "dàtīng",
        targetTranslation = "Lobi / aula",
        correctAnswer = "Lobi / aula",
        audioToSpeak = "大厅",
        pictureOptions = listOf(
            PictureOption("u83_s6_p1_opt2_1", "Lobi / aula", "", R.drawable.art_work_gentleman, true),
            PictureOption("u83_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u83_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u83_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u83_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客厅",
        targetPinyin = "kètīng",
        targetTranslation = "Ruang tamu",
        correctAnswer = "Ruang tamu",
        audioToSpeak = "客厅",
        pictureOptions = listOf(
            PictureOption("u83_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s6_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u83_s6_p1_q3_pc1_opt3", "Ruang tamu", "", R.drawable.art_yuan_currency, true),
            PictureOption("u83_s6_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u83_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s6_p1_m3_1", "旅馆", "lǚguǎn", "Penginapan / hotel"),
            MatchPairItem("u83_s6_p1_m3_2", "大厅", "dàtīng", "Lobi / aula"),
            MatchPairItem("u83_s6_p1_m3_3", "客厅", "kètīng", "Ruang tamu")
        )
    ),

    Exercise(
        id = "u83_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penginapan / hotel",
        sentenceWithBlank = "旅馆 (________)",
        targetHanzi = "旅馆",
        targetPinyin = "lǚguǎn",
        correctAnswer = "luguan",
        keyboardKeys = listOf("l", "u", "g", "a", "n", "e", "i", "o", "h", "s", "t", "m"),
        audioToSpeak = "旅馆"
    ),

    Exercise(
        id = "u83_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lobi / aula",
        sentenceWithBlank = "大厅 (________)",
        targetHanzi = "大厅",
        targetPinyin = "dàtīng",
        correctAnswer = "dating",
        keyboardKeys = listOf("d", "a", "t", "i", "n", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "大厅"
    ),

    Exercise(
        id = "u83_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 旅馆 很 干净。",
        targetPinyin = "Zhèjiā lǚguǎn hěn gānjìng.",
        targetTranslation = "Penginapan ini sangat bersih.",
        correctAnswer = "Penginapan ini sangat bersih.",
        audioToSpeak = "这家旅馆很干净。",
        options = listOf(
            "Penginapan ini sangat bersih.",
            "Panorama musim gugur sangat cantik.",
            "Di puncak gunung bisa melihat banyak pemandangan indah.",
            "Saya suka naik kereta sambil melihat pemandangan luar jendela."
        )
    ),

    Exercise(
        id = "u83_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 在 客厅 看 电视。",
        targetPinyin = "Bàba zài kètīng kàn diànshì.",
        targetTranslation = "Ayah menonton televisi di ruang tamu.",
        correctAnswer = "Ayah menonton televisi di ruang tamu.",
        illustrationRes = 0,
        audioToSpeak = "爸爸在客厅看电视。",
        options = listOf(
            "Ayah menonton televisi di ruang tamu.",
            "Penginapan ini sangat bersih.",
            "Kami menunggumu di lobi penginapan.",
            "Ruang tamu rumah saya luas dan terang."
        )
    ),

    Exercise(
        id = "u83_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penginapan ini sangat bersih.",
        targetHanzi = "这家 旅馆 很 干净。",
        targetPinyin = "Zhèjiā lǚguǎn hěn gānjìng.",
        wordChips = listOf("干净。:gānjìng.", "旅馆:lǚguǎn", "这家:Zhèjiā", "很:hěn"),
        correctAnswer = "这家,旅馆,很,干净。",
        illustrationRes = 0,
        audioToSpeak = "这家旅馆很干净。"
    ),

    Exercise(
        id = "u83_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah menonton televisi di ruang tamu.",
        targetHanzi = "爸爸 在 客厅 看 电视。",
        targetPinyin = "Bàba zài kètīng kàn diànshì.",
        wordChips = listOf("在:zài", "客厅:kètīng", "爸爸:Bàba", "看:kàn", "电视。:diànshì."),
        correctAnswer = "爸爸,在,客厅,看,电视。",
        audioToSpeak = "爸爸在客厅看电视。"
    )
)

val bab83Stage6Part2Exercises = listOf(
    Exercise(
        id = "u83_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大厅",
        targetPinyin = "dàtīng",
        targetTranslation = "Lobi / aula",
        correctAnswer = "Lobi / aula",
        audioToSpeak = "大厅",
        pictureOptions = listOf(
            PictureOption("u83_s6_p2_opt1_1", "Lobi / aula", "", R.drawable.art_work_gentleman, true),
            PictureOption("u83_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u83_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u83_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u83_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客厅",
        targetPinyin = "kètīng",
        targetTranslation = "Ruang tamu",
        correctAnswer = "Ruang tamu",
        audioToSpeak = "客厅",
        pictureOptions = listOf(
            PictureOption("u83_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u83_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u83_s6_p2_opt2_1", "Ruang tamu", "", R.drawable.art_yuan_currency, true),
            PictureOption("u83_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u83_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅馆",
        targetPinyin = "lǚguǎn",
        targetTranslation = "Penginapan / hotel",
        correctAnswer = "Penginapan / hotel",
        audioToSpeak = "旅馆",
        pictureOptions = listOf(
            PictureOption("u83_s6_p2_q3_pc1_opt2", "Penginapan / hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u83_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u83_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u83_s6_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u83_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s6_p2_m3_1", "旅馆", "lǚguǎn", "Penginapan / hotel"),
            MatchPairItem("u83_s6_p2_m3_2", "大厅", "dàtīng", "Lobi / aula"),
            MatchPairItem("u83_s6_p2_m3_3", "客厅", "kètīng", "Ruang tamu")
        )
    ),

    Exercise(
        id = "u83_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lobi / aula",
        sentenceWithBlank = "大厅 (________)",
        targetHanzi = "大厅",
        targetPinyin = "dàtīng",
        correctAnswer = "dating",
        keyboardKeys = listOf("d", "a", "t", "i", "n", "g", "e", "o", "u", "h", "s", "l"),
        audioToSpeak = "大厅"
    ),

    Exercise(
        id = "u83_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ruang tamu",
        sentenceWithBlank = "客厅 (________)",
        targetHanzi = "客厅",
        targetPinyin = "kètīng",
        correctAnswer = "keting",
        keyboardKeys = listOf("k", "e", "t", "i", "n", "g", "a", "o", "u", "h", "s", "l"),
        audioToSpeak = "客厅"
    ),

    Exercise(
        id = "u83_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 旅馆 大厅 等 你。",
        targetPinyin = "Wǒmen zài lǚguǎn dàtīng děng nǐ.",
        targetTranslation = "Kami menunggumu di lobi penginapan.",
        correctAnswer = "Kami menunggumu di lobi penginapan.",
        audioToSpeak = "我们在旅馆大厅等你。",
        options = listOf(
            "Kami menunggumu di lobi penginapan.",
            "Di puncak gunung bisa melihat banyak pemandangan indah.",
            "Saya suka naik kereta sambil melihat pemandangan luar jendela.",
            "Kami pergi mengunjungi museum."
        )
    ),

    Exercise(
        id = "u83_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我家 的 客厅 又大 又 明亮。",
        targetPinyin = "Wǒjiā de kètīng yòudà yòu míngliàng.",
        targetTranslation = "Ruang tamu rumah saya luas dan terang.",
        correctAnswer = "Ruang tamu rumah saya luas dan terang.",
        illustrationRes = 0,
        audioToSpeak = "我家的客厅又大又明亮。",
        options = listOf(
            "Ruang tamu rumah saya luas dan terang.",
            "Ayah menonton televisi di ruang tamu.",
            "Kami menunggumu di lobi penginapan.",
            "Gambar ini sangat bagus."
        )
    ),

    Exercise(
        id = "u83_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menunggumu di lobi penginapan.",
        targetHanzi = "我们 在 旅馆 大厅 等 你。",
        targetPinyin = "Wǒmen zài lǚguǎn dàtīng děng nǐ.",
        wordChips = listOf("在:zài", "大厅:dàtīng", "旅馆:lǚguǎn", "我们:Wǒmen", "等:děng", "你。:nǐ."),
        correctAnswer = "我们,在,旅馆,大厅,等,你。",
        illustrationRes = 0,
        audioToSpeak = "我们在旅馆大厅等你。"
    ),

    Exercise(
        id = "u83_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ruang tamu rumah saya luas dan terang.",
        targetHanzi = "我家 的 客厅 又大 又 明亮。",
        targetPinyin = "Wǒjiā de kètīng yòudà yòu míngliàng.",
        wordChips = listOf("的:de", "明亮。:míngliàng.", "又大:yòudà", "客厅:kètīng", "我家:Wǒjiā", "又:yòu"),
        correctAnswer = "我家,的,客厅,又大,又,明亮。",
        audioToSpeak = "我家的客厅又大又明亮。"
    )
)
