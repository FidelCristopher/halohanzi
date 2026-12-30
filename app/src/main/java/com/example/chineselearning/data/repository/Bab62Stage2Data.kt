package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage2Part1Exercises = listOf(
    Exercise(
        id = "u62_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天有笔试。",
        targetPinyin = "Míngtiān yǒu bǐshì.",
        targetTranslation = "Besok ada ujian tertulis.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "笔试。:bǐshì.", "明天:Míngtiān"),
        correctAnswer = "明天,有,笔试。",
        audioToSpeak = "明天有笔试。"
    ),
    Exercise(
        id = "u62_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟今年参加高考。",
        targetPinyin = "Dìdi jīnnián cānjiā gāokǎo.",
        targetTranslation = "Adik tahun ini mengikuti ujian masuk universitas.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("参加:cānjiā", "弟弟:Dìdi", "今年:jīnnián", "高考。:gāokǎo."),
        correctAnswer = "弟弟,今年,参加,高考。",
        audioToSpeak = "弟弟今年参加高考。"
    ),
    Exercise(
        id = "u62_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天有笔试。",
        targetPinyin = "Míngtiān yǒu bǐshì.",
        targetTranslation = "Besok ada ujian tertulis.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "笔试。:bǐshì.", "有:yǒu", "参加:cānjiā"),
        correctAnswer = "明天,笔试。",
        audioToSpeak = "明天有笔试。"
    ),
    Exercise(
        id = "u62_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟今年参加高考。",
        targetPinyin = "Dìdi jīnnián cānjiā gāokǎo.",
        targetTranslation = "Adik tahun ini mengikuti ujian masuk universitas.",
        sentenceWithBlank = "____ 今年 参加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "高考。:gāokǎo.", "参加:cānjiā", "今年:jīnnián"),
        correctAnswer = "弟弟,高考。",
        audioToSpeak = "弟弟今年参加高考。"
    ),
    Exercise(
        id = "u62_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报考",
        targetPinyin = "bàokǎo",
        targetTranslation = "Mendaftar ujian",
        correctAnswer = "Mendaftar ujian",
        audioToSpeak = "报考",
        pictureOptions = listOf(
            PictureOption("u62_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s2_p1_opt1_1", "Mendaftar ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u62_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u62_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高考",
        targetPinyin = "gāokǎo",
        targetTranslation = "Ujian masuk universitas",
        correctAnswer = "Ujian masuk universitas",
        audioToSpeak = "高考",
        pictureOptions = listOf(
            PictureOption("u62_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u62_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u62_s2_p1_opt2_1", "Ujian masuk universitas", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u62_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔试",
        targetPinyin = "bǐshì",
        targetTranslation = "Ujian tertulis",
        correctAnswer = "Ujian tertulis",
        audioToSpeak = "笔试",
        pictureOptions = listOf(
            PictureOption("u62_s2_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u62_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u62_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s2_p1_q3_pc1_opt2", "Ujian tertulis", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u62_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s2_p1_m3_1", "报考", "bàokǎo", "Mendaftar ujian"),
            MatchPairItem("u62_s2_p1_m3_2", "高考", "gāokǎo", "Ujian masuk universitas"),
            MatchPairItem("u62_s2_p1_m3_3", "笔试", "bǐshì", "Ujian tertulis")
        )
    ),

    Exercise(
        id = "u62_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaftar ujian",
        sentenceWithBlank = "报考 (________)",
        targetHanzi = "报考",
        targetPinyin = "bàokǎo",
        correctAnswer = "baokao",
        keyboardKeys = listOf("b", "a", "o", "k", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "报考"
    ),

    Exercise(
        id = "u62_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ujian masuk universitas",
        sentenceWithBlank = "高考 (________)",
        targetHanzi = "高考",
        targetPinyin = "gāokǎo",
        correctAnswer = "gaokao",
        keyboardKeys = listOf("g", "a", "o", "k", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高考"
    ),

    Exercise(
        id = "u62_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 有 笔试。",
        targetPinyin = "Míngtiān yǒu bǐshì.",
        targetTranslation = "Besok ada ujian tertulis.",
        correctAnswer = "Besok ada ujian tertulis.",
        audioToSpeak = "明天有笔试。",
        options = listOf(
            "Besok ada ujian tertulis.",
            "Dia ingin mendaftar ujian universitas di Beijing.",
            "Waktu ujian tertulis kali ini adalah dua jam.",
            "Saya lulus ujian!"
        )
    ),

    Exercise(
        id = "u62_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 今年 参加 高考。",
        targetPinyin = "Dìdi jīnnián cānjiā gāokǎo.",
        targetTranslation = "Adik tahun ini mengikuti ujian masuk universitas.",
        correctAnswer = "Adik tahun ini mengikuti ujian masuk universitas.",
        illustrationRes = 0,
        audioToSpeak = "弟弟今年参加高考。",
        options = listOf(
            "Adik tahun ini mengikuti ujian masuk universitas.",
            "Nilainya sangat tinggi.",
            "Soal ujian kali ini tidak terlalu sulit.",
            "Melalui kerja keras, dia mendapat nilai tinggi."
        )
    ),

    Exercise(
        id = "u62_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ada ujian tertulis.",
        targetHanzi = "明天 有 笔试。",
        targetPinyin = "Míngtiān yǒu bǐshì.",
        wordChips = listOf("有:yǒu", "笔试。:bǐshì.", "明天:Míngtiān"),
        correctAnswer = "明天,有,笔试。",
        illustrationRes = 0,
        audioToSpeak = "明天有笔试。"
    ),

    Exercise(
        id = "u62_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik tahun ini mengikuti ujian masuk universitas.",
        targetHanzi = "弟弟 今年 参加 高考。",
        targetPinyin = "Dìdi jīnnián cānjiā gāokǎo.",
        wordChips = listOf("参加:cānjiā", "弟弟:Dìdi", "今年:jīnnián", "高考。:gāokǎo."),
        correctAnswer = "弟弟,今年,参加,高考。",
        audioToSpeak = "弟弟今年参加高考。"
    )
)

val bab62Stage2Part2Exercises = listOf(
    Exercise(
        id = "u62_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高考",
        targetPinyin = "gāokǎo",
        targetTranslation = "Ujian masuk universitas",
        correctAnswer = "Ujian masuk universitas",
        audioToSpeak = "高考",
        pictureOptions = listOf(
            PictureOption("u62_s2_p2_opt1_1", "Ujian masuk universitas", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u62_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u62_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u62_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔试",
        targetPinyin = "bǐshì",
        targetTranslation = "Ujian tertulis",
        correctAnswer = "Ujian tertulis",
        audioToSpeak = "笔试",
        pictureOptions = listOf(
            PictureOption("u62_s2_p2_opt2_1", "Ujian tertulis", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u62_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u62_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u62_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u62_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报考",
        targetPinyin = "bàokǎo",
        targetTranslation = "Mendaftar ujian",
        correctAnswer = "Mendaftar ujian",
        audioToSpeak = "报考",
        pictureOptions = listOf(
            PictureOption("u62_s2_p2_q3_pc1_opt1", "Mendaftar ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u62_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u62_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s2_p2_m3_1", "报考", "bàokǎo", "Mendaftar ujian"),
            MatchPairItem("u62_s2_p2_m3_2", "高考", "gāokǎo", "Ujian masuk universitas"),
            MatchPairItem("u62_s2_p2_m3_3", "笔试", "bǐshì", "Ujian tertulis")
        )
    ),

    Exercise(
        id = "u62_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ujian masuk universitas",
        sentenceWithBlank = "高考 (________)",
        targetHanzi = "高考",
        targetPinyin = "gāokǎo",
        correctAnswer = "gaokao",
        keyboardKeys = listOf("g", "a", "o", "k", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高考"
    ),

    Exercise(
        id = "u62_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ujian tertulis",
        sentenceWithBlank = "笔试 (________)",
        targetHanzi = "笔试",
        targetPinyin = "bǐshì",
        correctAnswer = "bishi",
        keyboardKeys = listOf("b", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "笔试"
    ),

    Exercise(
        id = "u62_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 想 报考 北京 的 大学。",
        targetPinyin = "Tā xiǎng bàokǎo Běijīng de dàxué.",
        targetTranslation = "Dia ingin mendaftar ujian universitas di Beijing.",
        correctAnswer = "Dia ingin mendaftar ujian universitas di Beijing.",
        audioToSpeak = "他想报考北京的大学。",
        options = listOf(
            "Dia ingin mendaftar ujian universitas di Beijing.",
            "Waktu ujian tertulis kali ini adalah dua jam.",
            "Saya lulus ujian!",
            "Nilainya sangat tinggi."
        )
    ),

    Exercise(
        id = "u62_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这次 笔试 时间 是 两 小时。",
        targetPinyin = "Zhècì bǐshì shíjiān shì liǎng xiǎoshí.",
        targetTranslation = "Waktu ujian tertulis kali ini adalah dua jam.",
        correctAnswer = "Waktu ujian tertulis kali ini adalah dua jam.",
        illustrationRes = 0,
        audioToSpeak = "这次笔试时间是两小时。",
        options = listOf(
            "Waktu ujian tertulis kali ini adalah dua jam.",
            "Soal ujian kali ini tidak terlalu sulit.",
            "Melalui kerja keras, dia mendapat nilai tinggi.",
            "Tolong tunjukkan kartu pelajar."
        )
    ),

    Exercise(
        id = "u62_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia ingin mendaftar ujian universitas di Beijing.",
        targetHanzi = "他 想 报考 北京 的 大学。",
        targetPinyin = "Tā xiǎng bàokǎo Běijīng de dàxué.",
        wordChips = listOf("报考:bàokǎo", "想:xiǎng", "北京:Běijīng", "他:Tā", "大学。:dàxué.", "的:de"),
        correctAnswer = "他,想,报考,北京,的,大学。",
        illustrationRes = 0,
        audioToSpeak = "他想报考北京的大学。"
    ),

    Exercise(
        id = "u62_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu ujian tertulis kali ini adalah dua jam.",
        targetHanzi = "这次 笔试 时间 是 两 小时。",
        targetPinyin = "Zhècì bǐshì shíjiān shì liǎng xiǎoshí.",
        wordChips = listOf("时间:shíjiān", "笔试:bǐshì", "两:liǎng", "这次:Zhècì", "是:shì", "小时。:xiǎoshí."),
        correctAnswer = "这次,笔试,时间,是,两,小时。",
        audioToSpeak = "这次笔试时间是两小时。"
    )
)
