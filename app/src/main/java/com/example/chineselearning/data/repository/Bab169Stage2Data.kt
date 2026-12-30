package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage2Part1Exercises = listOf(
    Exercise(
        id = "u169_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里的人民很热情。",
        targetPinyin = "Zhèlǐ de rénmín hěnrèqíng.",
        targetTranslation = "Rakyat di sini sangat ramah.",
        dialogueSpeakerText = "很多市民来公园。",
        dialogueSpeakerPinyin = "Hěnduō shìmín lái gōngyuán.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "人民:rénmín", "很热情。:hěnrèqíng.", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,人民,很热情。",
        audioToSpeak = "这里的人民很热情。"
    ),
    Exercise(
        id = "u169_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "很多市民来公园。",
        targetPinyin = "Hěnduō shìmín lái gōngyuán.",
        targetTranslation = "Banyak warga kota datang ke taman.",
        dialogueSpeakerText = "这里的人民很热情。",
        dialogueSpeakerPinyin = "Zhèlǐ de rénmín hěnrèqíng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("来:lái", "市民:shìmín", "很多:Hěnduō", "公园。:gōngyuán."),
        correctAnswer = "很多,市民,来,公园。",
        audioToSpeak = "很多市民来公园。"
    ),
    Exercise(
        id = "u169_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里的人民很热情。",
        targetPinyin = "Zhèlǐ de rénmín hěnrèqíng.",
        targetTranslation = "Rakyat di sini sangat ramah.",
        sentenceWithBlank = "____ 的 人民 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "很热情。:hěnrèqíng.", "的:de", "人民:rénmín"),
        correctAnswer = "这里,很热情。",
        audioToSpeak = "这里的人民很热情。"
    ),
    Exercise(
        id = "u169_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "很多市民来公园。",
        targetPinyin = "Hěnduō shìmín lái gōngyuán.",
        targetTranslation = "Banyak warga kota datang ke taman.",
        sentenceWithBlank = "____ 市民 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("很多:Hěnduō", "公园。:gōngyuán.", "来:lái", "市民:shìmín"),
        correctAnswer = "很多,公园。",
        audioToSpeak = "很多市民来公园。"
    ),
    Exercise(
        id = "u169_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人民",
        targetPinyin = "rénmín",
        targetTranslation = "Rakyat",
        correctAnswer = "Rakyat",
        audioToSpeak = "人民",
        pictureOptions = listOf(
            PictureOption("u169_s2_p1_opt1_1", "Rakyat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u169_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u169_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市民",
        targetPinyin = "shìmín",
        targetTranslation = "Warga kota",
        correctAnswer = "Warga kota",
        audioToSpeak = "市民",
        pictureOptions = listOf(
            PictureOption("u169_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u169_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u169_s2_p1_opt2_1", "Warga kota", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u169_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大众",
        targetPinyin = "dàzhòng",
        targetTranslation = "Masyarakat umum / publik",
        correctAnswer = "Masyarakat umum / publik",
        audioToSpeak = "大众",
        pictureOptions = listOf(
            PictureOption("u169_s2_p1_q3_pc1_opt4", "Masyarakat umum / publik", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u169_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u169_s2_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u169_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s2_p1_m3_1", "人民", "rénmín", "Rakyat"),
            MatchPairItem("u169_s2_p1_m3_2", "市民", "shìmín", "Warga kota"),
            MatchPairItem("u169_s2_p1_m3_3", "大众", "dàzhòng", "Masyarakat umum / publik")
        )
    ),

    Exercise(
        id = "u169_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rakyat",
        sentenceWithBlank = "人民 (________)",
        targetHanzi = "人民",
        targetPinyin = "rénmín",
        correctAnswer = "renmin",
        keyboardKeys = listOf("r", "e", "n", "m", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人民"
    ),

    Exercise(
        id = "u169_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Warga kota",
        sentenceWithBlank = "市民 (________)",
        targetHanzi = "市民",
        targetPinyin = "shìmín",
        correctAnswer = "shimin",
        keyboardKeys = listOf("s", "h", "i", "m", "n", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "市民"
    ),

    Exercise(
        id = "u169_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 人民 很热情。",
        targetPinyin = "Zhèlǐ de rénmín hěnrèqíng.",
        targetTranslation = "Rakyat di sini sangat ramah.",
        correctAnswer = "Rakyat di sini sangat ramah.",
        audioToSpeak = "这里的人民很热情。",
        options = listOf(
            "Rakyat di sini sangat ramah.",
            "Lagu ini sangat disukai masyarakat umum.",
            "Sekarang kehidupan rakyat semakin baik.",
            "Kita harus menyempurnakan metode."
        )
    ),

    Exercise(
        id = "u169_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 市民 来 公园。",
        targetPinyin = "Hěnduō shìmín lái gōngyuán.",
        targetTranslation = "Banyak warga kota datang ke taman.",
        correctAnswer = "Banyak warga kota datang ke taman.",
        illustrationRes = 0,
        audioToSpeak = "很多市民来公园。",
        options = listOf(
            "Banyak warga kota datang ke taman.",
            "Lingkungan di sini sudah membaik.",
            "Sekolah memulai reformasi pendidikan yang baru.",
            "Banyak berolahraga bisa memperbaiki kondisi tubuh."
        )
    ),

    Exercise(
        id = "u169_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rakyat di sini sangat ramah.",
        targetHanzi = "这里 的 人民 很热情。",
        targetPinyin = "Zhèlǐ de rénmín hěnrèqíng.",
        wordChips = listOf("的:de", "人民:rénmín", "很热情。:hěnrèqíng.", "这里:Zhèlǐ"),
        correctAnswer = "这里,的,人民,很热情。",
        illustrationRes = 0,
        audioToSpeak = "这里的人民很热情。"
    ),

    Exercise(
        id = "u169_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak warga kota datang ke taman.",
        targetHanzi = "很多 市民 来 公园。",
        targetPinyin = "Hěnduō shìmín lái gōngyuán.",
        wordChips = listOf("来:lái", "市民:shìmín", "很多:Hěnduō", "公园。:gōngyuán."),
        correctAnswer = "很多,市民,来,公园。",
        audioToSpeak = "很多市民来公园。"
    )
)

val bab169Stage2Part2Exercises = listOf(
    Exercise(
        id = "u169_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市民",
        targetPinyin = "shìmín",
        targetTranslation = "Warga kota",
        correctAnswer = "Warga kota",
        audioToSpeak = "市民",
        pictureOptions = listOf(
            PictureOption("u169_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u169_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s2_p2_opt1_1", "Warga kota", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u169_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大众",
        targetPinyin = "dàzhòng",
        targetTranslation = "Masyarakat umum / publik",
        correctAnswer = "Masyarakat umum / publik",
        audioToSpeak = "大众",
        pictureOptions = listOf(
            PictureOption("u169_s2_p2_opt2_1", "Masyarakat umum / publik", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u169_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u169_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u169_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人民",
        targetPinyin = "rénmín",
        targetTranslation = "Rakyat",
        correctAnswer = "Rakyat",
        audioToSpeak = "人民",
        pictureOptions = listOf(
            PictureOption("u169_s2_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u169_s2_p2_q3_pc1_opt2", "Rakyat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u169_s2_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u169_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s2_p2_m3_1", "人民", "rénmín", "Rakyat"),
            MatchPairItem("u169_s2_p2_m3_2", "市民", "shìmín", "Warga kota"),
            MatchPairItem("u169_s2_p2_m3_3", "大众", "dàzhòng", "Masyarakat umum / publik")
        )
    ),

    Exercise(
        id = "u169_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Warga kota",
        sentenceWithBlank = "市民 (________)",
        targetHanzi = "市民",
        targetPinyin = "shìmín",
        correctAnswer = "shimin",
        keyboardKeys = listOf("s", "h", "i", "m", "n", "a", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "市民"
    ),

    Exercise(
        id = "u169_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masyarakat umum / publik",
        sentenceWithBlank = "大众 (________)",
        targetHanzi = "大众",
        targetPinyin = "dàzhòng",
        correctAnswer = "dazhong",
        keyboardKeys = listOf("d", "a", "z", "h", "o", "n", "g", "e", "i", "u", "s", "t"),
        audioToSpeak = "大众"
    ),

    Exercise(
        id = "u169_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 歌 很 受 大众 欢迎。",
        targetPinyin = "Zhèshǒu gē hěn shòu dàzhòng huānyíng.",
        targetTranslation = "Lagu ini sangat disukai masyarakat umum.",
        correctAnswer = "Lagu ini sangat disukai masyarakat umum.",
        audioToSpeak = "这首歌很受大众欢迎。",
        options = listOf(
            "Lagu ini sangat disukai masyarakat umum.",
            "Sekarang kehidupan rakyat semakin baik.",
            "Kita harus menyempurnakan metode.",
            "Lingkungan di sini sudah membaik."
        )
    ),

    Exercise(
        id = "u169_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 人民 的 生活 越来越 好。",
        targetPinyin = "Xiànzài rénmín de shēnghuó yuèláiyuè hǎo.",
        targetTranslation = "Sekarang kehidupan rakyat semakin baik.",
        correctAnswer = "Sekarang kehidupan rakyat semakin baik.",
        illustrationRes = 0,
        audioToSpeak = "现在人民的生活越来越好。",
        options = listOf(
            "Sekarang kehidupan rakyat semakin baik.",
            "Sekolah memulai reformasi pendidikan yang baru.",
            "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
            "Silakan betulkan kesalahan ini."
        )
    ),

    Exercise(
        id = "u169_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lagu ini sangat disukai masyarakat umum.",
        targetHanzi = "这首 歌 很 受 大众 欢迎。",
        targetPinyin = "Zhèshǒu gē hěn shòu dàzhòng huānyíng.",
        wordChips = listOf("歌:gē", "很:hěn", "这首:Zhèshǒu", "受:shòu", "大众:dàzhòng", "欢迎。:huānyíng."),
        correctAnswer = "这首,歌,很,受,大众,欢迎。",
        illustrationRes = 0,
        audioToSpeak = "这首歌很受大众欢迎。"
    ),

    Exercise(
        id = "u169_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang kehidupan rakyat semakin baik.",
        targetHanzi = "现在 人民 的 生活 越来越 好。",
        targetPinyin = "Xiànzài rénmín de shēnghuó yuèláiyuè hǎo.",
        wordChips = listOf("的:de", "好。:hǎo.", "人民:rénmín", "现在:Xiànzài", "生活:shēnghuó", "越来越:yuèláiyuè"),
        correctAnswer = "现在,人民,的,生活,越来越,好。",
        audioToSpeak = "现在人民的生活越来越好。"
    )
)
