package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage1Part1Exercises = listOf(
    Exercise(
        id = "u62_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去教室自习。",
        targetPinyin = "Wǒ qù jiàoshì zìxí.",
        targetTranslation = "Saya pergi ke kelas untuk belajar mandiri.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "自习。:zìxí.", "去:qù", "教室:jiàoshì"),
        correctAnswer = "我,去,教室,自习。",
        audioToSpeak = "我去教室自习。"
    ),
    Exercise(
        id = "u62_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请先预习新课。",
        targetPinyin = "Qǐng xiān yùxí xīn kè.",
        targetTranslation = "Tolong pelajari dulu pelajaran baru.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("预习:yùxí", "请:Qǐng", "课。:kè.", "先:xiān", "新:xīn"),
        correctAnswer = "请,先,预习,新,课。",
        audioToSpeak = "请先预习新课。"
    ),
    Exercise(
        id = "u62_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去教室自习。",
        targetPinyin = "Wǒ qù jiàoshì zìxí.",
        targetTranslation = "Saya pergi ke kelas untuk belajar mandiri.",
        sentenceWithBlank = "____ 去 教室 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "自习。:zìxí.", "去:qù", "教室:jiàoshì"),
        correctAnswer = "我,自习。",
        audioToSpeak = "我去教室自习。"
    ),
    Exercise(
        id = "u62_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请先预习新课。",
        targetPinyin = "Qǐng xiān yùxí xīn kè.",
        targetTranslation = "Tolong pelajari dulu pelajaran baru.",
        sentenceWithBlank = "____ 先 预习 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "课。:kè.", "预习:yùxí", "先:xiān"),
        correctAnswer = "请,课。",
        audioToSpeak = "请先预习新课。"
    ),
    Exercise(
        id = "u62_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预习",
        targetPinyin = "yùxí",
        targetTranslation = "Mempelajari lebih dulu",
        correctAnswer = "Mempelajari lebih dulu",
        audioToSpeak = "预习",
        pictureOptions = listOf(
            PictureOption("u62_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u62_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s1_p1_opt1_1", "Mempelajari lebih dulu", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u62_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自习",
        targetPinyin = "zìxí",
        targetTranslation = "Belajar mandiri",
        correctAnswer = "Belajar mandiri",
        audioToSpeak = "自习",
        pictureOptions = listOf(
            PictureOption("u62_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u62_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s1_p1_opt2_1", "Belajar mandiri", "", R.drawable.art_edu_study, true),
            PictureOption("u62_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u62_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方式",
        targetPinyin = "fāngshì",
        targetTranslation = "Cara / metode",
        correctAnswer = "Cara / metode",
        audioToSpeak = "方式",
        pictureOptions = listOf(
            PictureOption("u62_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u62_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u62_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u62_s1_p1_q3_pc1_opt1", "Cara / metode", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u62_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s1_p1_m3_1", "预习", "yùxí", "Mempelajari lebih dulu"),
            MatchPairItem("u62_s1_p1_m3_2", "自习", "zìxí", "Belajar mandiri"),
            MatchPairItem("u62_s1_p1_m3_3", "方式", "fāngshì", "Cara / metode")
        )
    ),

    Exercise(
        id = "u62_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempelajari lebih dulu",
        sentenceWithBlank = "预习 (________)",
        targetHanzi = "预习",
        targetPinyin = "yùxí",
        correctAnswer = "yuxi",
        keyboardKeys = listOf("y", "u", "x", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "预习"
    ),

    Exercise(
        id = "u62_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Belajar mandiri",
        sentenceWithBlank = "自习 (________)",
        targetHanzi = "自习",
        targetPinyin = "zìxí",
        correctAnswer = "zixi",
        keyboardKeys = listOf("z", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "自习"
    ),

    Exercise(
        id = "u62_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 教室 自习。",
        targetPinyin = "Wǒ qù jiàoshì zìxí.",
        targetTranslation = "Saya pergi ke kelas untuk belajar mandiri.",
        correctAnswer = "Saya pergi ke kelas untuk belajar mandiri.",
        audioToSpeak = "我去教室自习。",
        options = listOf(
            "Saya pergi ke kelas untuk belajar mandiri.",
            "Besok ada ujian tertulis.",
            "Adik tahun ini mengikuti ujian masuk universitas.",
            "Dia ingin mendaftar ujian universitas di Beijing."
        )
    ),

    Exercise(
        id = "u62_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 先 预习 新 课。",
        targetPinyin = "Qǐng xiān yùxí xīn kè.",
        targetTranslation = "Tolong pelajari dulu pelajaran baru.",
        correctAnswer = "Tolong pelajari dulu pelajaran baru.",
        illustrationRes = 0,
        audioToSpeak = "请先预习新课。",
        options = listOf(
            "Tolong pelajari dulu pelajaran baru.",
            "Dia ingin mendaftar ujian universitas di Beijing.",
            "Waktu ujian tertulis kali ini adalah dua jam.",
            "Saya lulus ujian!"
        )
    ),

    Exercise(
        id = "u62_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke kelas untuk belajar mandiri.",
        targetHanzi = "我 去 教室 自习。",
        targetPinyin = "Wǒ qù jiàoshì zìxí.",
        wordChips = listOf("我:Wǒ", "自习。:zìxí.", "去:qù", "教室:jiàoshì"),
        correctAnswer = "我,去,教室,自习。",
        illustrationRes = 0,
        audioToSpeak = "我去教室自习。"
    ),

    Exercise(
        id = "u62_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong pelajari dulu pelajaran baru.",
        targetHanzi = "请 先 预习 新 课。",
        targetPinyin = "Qǐng xiān yùxí xīn kè.",
        wordChips = listOf("预习:yùxí", "请:Qǐng", "课。:kè.", "先:xiān", "新:xīn"),
        correctAnswer = "请,先,预习,新,课。",
        audioToSpeak = "请先预习新课。"
    )
)

val bab62Stage1Part2Exercises = listOf(
    Exercise(
        id = "u62_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自习",
        targetPinyin = "zìxí",
        targetTranslation = "Belajar mandiri",
        correctAnswer = "Belajar mandiri",
        audioToSpeak = "自习",
        pictureOptions = listOf(
            PictureOption("u62_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u62_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u62_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u62_s1_p2_opt1_1", "Belajar mandiri", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u62_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方式",
        targetPinyin = "fāngshì",
        targetTranslation = "Cara / metode",
        correctAnswer = "Cara / metode",
        audioToSpeak = "方式",
        pictureOptions = listOf(
            PictureOption("u62_s1_p2_opt2_1", "Cara / metode", "", R.drawable.art_etq_gift, true),
            PictureOption("u62_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u62_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u62_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u62_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预习",
        targetPinyin = "yùxí",
        targetTranslation = "Mempelajari lebih dulu",
        correctAnswer = "Mempelajari lebih dulu",
        audioToSpeak = "预习",
        pictureOptions = listOf(
            PictureOption("u62_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u62_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s1_p2_q3_pc1_opt4", "Mempelajari lebih dulu", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u62_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s1_p2_m3_1", "预习", "yùxí", "Mempelajari lebih dulu"),
            MatchPairItem("u62_s1_p2_m3_2", "自习", "zìxí", "Belajar mandiri"),
            MatchPairItem("u62_s1_p2_m3_3", "方式", "fāngshì", "Cara / metode")
        )
    ),

    Exercise(
        id = "u62_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Belajar mandiri",
        sentenceWithBlank = "自习 (________)",
        targetHanzi = "自习",
        targetPinyin = "zìxí",
        correctAnswer = "zixi",
        keyboardKeys = listOf("z", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "自习"
    ),

    Exercise(
        id = "u62_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cara / metode",
        sentenceWithBlank = "方式 (________)",
        targetHanzi = "方式",
        targetPinyin = "fāngshì",
        correctAnswer = "fangshi",
        keyboardKeys = listOf("f", "a", "n", "g", "s", "h", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "方式"
    ),

    Exercise(
        id = "u62_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 的 学习 方式 不 一样。",
        targetPinyin = "Dàjiā de xuéxí fāngshì bù yíyàng.",
        targetTranslation = "Cara belajar setiap orang berbeda-beda.",
        correctAnswer = "Cara belajar setiap orang berbeda-beda.",
        audioToSpeak = "大家的学习方式不一样。",
        options = listOf(
            "Cara belajar setiap orang berbeda-beda.",
            "Adik tahun ini mengikuti ujian masuk universitas.",
            "Dia ingin mendaftar ujian universitas di Beijing.",
            "Waktu ujian tertulis kali ini adalah dua jam."
        )
    ),

    Exercise(
        id = "u62_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 晚上 我 都 预习 课文。",
        targetPinyin = "Měitiān wǎnshang wǒ dōu yùxí kèwén.",
        targetTranslation = "Setiap malam saya mempelajari teks pelajaran lebih dulu.",
        correctAnswer = "Setiap malam saya mempelajari teks pelajaran lebih dulu.",
        illustrationRes = 0,
        audioToSpeak = "每天晚上我都预习课文。",
        options = listOf(
            "Setiap malam saya mempelajari teks pelajaran lebih dulu.",
            "Waktu ujian tertulis kali ini adalah dua jam.",
            "Saya lulus ujian!",
            "Nilainya sangat tinggi."
        )
    ),

    Exercise(
        id = "u62_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cara belajar setiap orang berbeda-beda.",
        targetHanzi = "大家 的 学习 方式 不 一样。",
        targetPinyin = "Dàjiā de xuéxí fāngshì bù yíyàng.",
        wordChips = listOf("学习:xuéxí", "的:de", "方式:fāngshì", "大家:Dàjiā", "不:bù", "一样。:yíyàng."),
        correctAnswer = "大家,的,学习,方式,不,一样。",
        illustrationRes = 0,
        audioToSpeak = "大家的学习方式不一样。"
    ),

    Exercise(
        id = "u62_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap malam saya mempelajari teks pelajaran lebih dulu.",
        targetHanzi = "每天 晚上 我 都 预习 课文。",
        targetPinyin = "Měitiān wǎnshang wǒ dōu yùxí kèwén.",
        wordChips = listOf("我:wǒ", "每天:Měitiān", "预习:yùxí", "晚上:wǎnshang", "课文。:kèwén.", "都:dōu"),
        correctAnswer = "每天,晚上,我,都,预习,课文。",
        audioToSpeak = "每天晚上我都预习课文。"
    )
)
