package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage1Part1Exercises = listOf(
    Exercise(
        id = "u101_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请按时吃药。",
        targetPinyin = "Qǐng ànshí chī yào.",
        targetTranslation = "Tolong minum obat tepat waktu.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("按时:ànshí", "药。:yào.", "吃:chī", "请:Qǐng"),
        correctAnswer = "请,按时,吃,药。",
        audioToSpeak = "请按时吃药。"
    ),
    Exercise(
        id = "u101_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "火车准时到了。",
        targetPinyin = "Huǒchē zhǔnshí dào le.",
        targetTranslation = "Kereta tiba tepat waktu.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "火车:Huǒchē", "到:dào", "准时:zhǔnshí"),
        correctAnswer = "火车,准时,到,了。",
        audioToSpeak = "火车准时到了。"
    ),
    Exercise(
        id = "u101_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请按时吃药。",
        targetPinyin = "Qǐng ànshí chī yào.",
        targetTranslation = "Tolong minum obat tepat waktu.",
        sentenceWithBlank = "____ 按时 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "药。:yào.", "按时:ànshí", "吃:chī"),
        correctAnswer = "请,药。",
        audioToSpeak = "请按时吃药。"
    ),
    Exercise(
        id = "u101_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "火车准时到了。",
        targetPinyin = "Huǒchē zhǔnshí dào le.",
        targetTranslation = "Kereta tiba tepat waktu.",
        sentenceWithBlank = "____ 准时 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("火车:Huǒchē", "了。:le.", "到:dào", "准时:zhǔnshí"),
        correctAnswer = "火车,了。",
        audioToSpeak = "火车准时到了。"
    ),
    Exercise(
        id = "u101_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按时",
        targetPinyin = "ànshí",
        targetTranslation = "Tepat waktu / sesuai jadwal",
        correctAnswer = "Tepat waktu / sesuai jadwal",
        audioToSpeak = "按时",
        pictureOptions = listOf(
            PictureOption("u101_s1_p1_opt1_1", "Tepat waktu / sesuai jadwal", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u101_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准时",
        targetPinyin = "zhǔnshí",
        targetTranslation = "Tepat waktu",
        correctAnswer = "Tepat waktu",
        audioToSpeak = "准时",
        pictureOptions = listOf(
            PictureOption("u101_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u101_s1_p1_opt2_1", "Tepat waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u101_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u101_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提前",
        targetPinyin = "tíqián",
        targetTranslation = "Lebih awal / memajukan",
        correctAnswer = "Lebih awal / memajukan",
        audioToSpeak = "提前",
        pictureOptions = listOf(
            PictureOption("u101_s1_p1_q3_pc1_opt1", "Lebih awal / memajukan", "", R.drawable.art_pos_front, true),
            PictureOption("u101_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u101_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u101_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u101_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s1_p1_m3_1", "按时", "ànshí", "Tepat waktu / sesuai jadwal"),
            MatchPairItem("u101_s1_p1_m3_2", "准时", "zhǔnshí", "Tepat waktu"),
            MatchPairItem("u101_s1_p1_m3_3", "提前", "tíqián", "Lebih awal / memajukan")
        )
    ),

    Exercise(
        id = "u101_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tepat waktu / sesuai jadwal",
        sentenceWithBlank = "按时 (________)",
        targetHanzi = "按时",
        targetPinyin = "ànshí",
        correctAnswer = "anshi",
        keyboardKeys = listOf("a", "n", "s", "h", "i", "e", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "按时"
    ),

    Exercise(
        id = "u101_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tepat waktu",
        sentenceWithBlank = "准时 (________)",
        targetHanzi = "准时",
        targetPinyin = "zhǔnshí",
        correctAnswer = "zhunshi",
        keyboardKeys = listOf("z", "h", "u", "n", "s", "i", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "准时"
    ),

    Exercise(
        id = "u101_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按时 吃 药。",
        targetPinyin = "Qǐng ànshí chī yào.",
        targetTranslation = "Tolong minum obat tepat waktu.",
        correctAnswer = "Tolong minum obat tepat waktu.",
        audioToSpeak = "请按时吃药。",
        options = listOf(
            "Tolong minum obat tepat waktu.",
            "Pergi sekarang masih sempat.",
            "Besok kamu ada waktu luang?",
            "Maaf, aku datang terlambat."
        )
    ),

    Exercise(
        id = "u101_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "火车 准时 到 了。",
        targetPinyin = "Huǒchē zhǔnshí dào le.",
        targetTranslation = "Kereta tiba tepat waktu.",
        correctAnswer = "Kereta tiba tepat waktu.",
        illustrationRes = 0,
        audioToSpeak = "火车准时到了。",
        options = listOf(
            "Kereta tiba tepat waktu.",
            "Maaf, aku datang terlambat.",
            "Kalau ada waktu luang, mainlah ke rumahku.",
            "Tolong tunggu aku tiga puluh detik."
        )
    ),

    Exercise(
        id = "u101_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong minum obat tepat waktu.",
        targetHanzi = "请 按时 吃 药。",
        targetPinyin = "Qǐng ànshí chī yào.",
        wordChips = listOf("按时:ànshí", "药。:yào.", "吃:chī", "请:Qǐng"),
        correctAnswer = "请,按时,吃,药。",
        illustrationRes = 0,
        audioToSpeak = "请按时吃药。"
    ),

    Exercise(
        id = "u101_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta tiba tepat waktu.",
        targetHanzi = "火车 准时 到 了。",
        targetPinyin = "Huǒchē zhǔnshí dào le.",
        wordChips = listOf("了。:le.", "火车:Huǒchē", "到:dào", "准时:zhǔnshí"),
        correctAnswer = "火车,准时,到,了。",
        audioToSpeak = "火车准时到了。"
    )
)

val bab101Stage1Part2Exercises = listOf(
    Exercise(
        id = "u101_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准时",
        targetPinyin = "zhǔnshí",
        targetTranslation = "Tepat waktu",
        correctAnswer = "Tepat waktu",
        audioToSpeak = "准时",
        pictureOptions = listOf(
            PictureOption("u101_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u101_s1_p2_opt1_1", "Tepat waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u101_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提前",
        targetPinyin = "tíqián",
        targetTranslation = "Lebih awal / memajukan",
        correctAnswer = "Lebih awal / memajukan",
        audioToSpeak = "提前",
        pictureOptions = listOf(
            PictureOption("u101_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u101_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u101_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u101_s1_p2_opt2_1", "Lebih awal / memajukan", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u101_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按时",
        targetPinyin = "ànshí",
        targetTranslation = "Tepat waktu / sesuai jadwal",
        correctAnswer = "Tepat waktu / sesuai jadwal",
        audioToSpeak = "按时",
        pictureOptions = listOf(
            PictureOption("u101_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s1_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s1_p2_q3_pc1_opt2", "Tepat waktu / sesuai jadwal", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u101_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s1_p2_m3_1", "按时", "ànshí", "Tepat waktu / sesuai jadwal"),
            MatchPairItem("u101_s1_p2_m3_2", "准时", "zhǔnshí", "Tepat waktu"),
            MatchPairItem("u101_s1_p2_m3_3", "提前", "tíqián", "Lebih awal / memajukan")
        )
    ),

    Exercise(
        id = "u101_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tepat waktu",
        sentenceWithBlank = "准时 (________)",
        targetHanzi = "准时",
        targetPinyin = "zhǔnshí",
        correctAnswer = "zhunshi",
        keyboardKeys = listOf("z", "h", "u", "n", "s", "i", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "准时"
    ),

    Exercise(
        id = "u101_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lebih awal / memajukan",
        sentenceWithBlank = "提前 (________)",
        targetHanzi = "提前",
        targetPinyin = "tíqián",
        correctAnswer = "tiqian",
        keyboardKeys = listOf("t", "i", "q", "a", "n", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "提前"
    ),

    Exercise(
        id = "u101_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 提前 十 分钟 到 学校。",
        targetPinyin = "Wǒ tíqián shí fēnzhōng dào xuéxiào.",
        targetTranslation = "Aku tiba di sekolah sepuluh menit lebih awal.",
        correctAnswer = "Aku tiba di sekolah sepuluh menit lebih awal.",
        audioToSpeak = "我提前十分钟到学校。",
        options = listOf(
            "Aku tiba di sekolah sepuluh menit lebih awal.",
            "Besok kamu ada waktu luang?",
            "Maaf, aku datang terlambat.",
            "Kalau ada waktu luang, mainlah ke rumahku."
        )
    ),

    Exercise(
        id = "u101_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 准时 来 参加 会议。",
        targetPinyin = "Dàjiā dōu zhǔnshí lái cānjiā huìyì.",
        targetTranslation = "Semua orang datang tepat waktu ke rapat.",
        correctAnswer = "Semua orang datang tepat waktu ke rapat.",
        illustrationRes = 0,
        audioToSpeak = "大家都准时来参加会议。",
        options = listOf(
            "Semua orang datang tepat waktu ke rapat.",
            "Kalau ada waktu luang, mainlah ke rumahku.",
            "Tolong tunggu aku tiga puluh detik.",
            "Malam sudah larut, cepat tidur."
        )
    ),

    Exercise(
        id = "u101_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku tiba di sekolah sepuluh menit lebih awal.",
        targetHanzi = "我 提前 十 分钟 到 学校。",
        targetPinyin = "Wǒ tíqián shí fēnzhōng dào xuéxiào.",
        wordChips = listOf("提前:tíqián", "我:Wǒ", "十:shí", "学校。:xuéxiào.", "到:dào", "分钟:fēnzhōng"),
        correctAnswer = "我,提前,十,分钟,到,学校。",
        illustrationRes = 0,
        audioToSpeak = "我提前十分钟到学校。"
    ),

    Exercise(
        id = "u101_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang datang tepat waktu ke rapat.",
        targetHanzi = "大家 都 准时 来 参加 会议。",
        targetPinyin = "Dàjiā dōu zhǔnshí lái cānjiā huìyì.",
        wordChips = listOf("准时:zhǔnshí", "来:lái", "都:dōu", "参加:cānjiā", "大家:Dàjiā", "会议。:huìyì."),
        correctAnswer = "大家,都,准时,来,参加,会议。",
        audioToSpeak = "大家都准时来参加会议。"
    )
)
