package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab130Stage3Part1Exercises = listOf(
    Exercise(
        id = "u130_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这杯茶太浓。",
        targetPinyin = "Zhèbēi chá tài nóng.",
        targetTranslation = "Teh segelas ini terlalu pekat.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("茶:chá", "这杯:Zhèbēi", "太:tài", "浓。:nóng."),
        correctAnswer = "这杯,茶,太,浓。",
        audioToSpeak = "这杯茶太浓。"
    ),
    Exercise(
        id = "u130_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们享受周末时光。",
        targetPinyin = "Wǒmen xiǎngshòu zhōumò shíguāng.",
        targetTranslation = "Kami menikmati waktu akhir pekan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("周末:zhōumò", "我们:Wǒmen", "享受:xiǎngshòu", "时光。:shíguāng."),
        correctAnswer = "我们,享受,周末,时光。",
        audioToSpeak = "我们享受周末时光。"
    ),
    Exercise(
        id = "u130_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这杯茶太浓。",
        targetPinyin = "Zhèbēi chá tài nóng.",
        targetTranslation = "Teh segelas ini terlalu pekat.",
        sentenceWithBlank = "____ 茶 太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这杯:Zhèbēi", "浓。:nóng.", "茶:chá", "太:tài"),
        correctAnswer = "这杯,浓。",
        audioToSpeak = "这杯茶太浓。"
    ),
    Exercise(
        id = "u130_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们享受周末时光。",
        targetPinyin = "Wǒmen xiǎngshòu zhōumò shíguāng.",
        targetTranslation = "Kami menikmati waktu akhir pekan.",
        sentenceWithBlank = "____ 享受 周末 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "时光。:shíguāng.", "周末:zhōumò", "享受:xiǎngshòu"),
        correctAnswer = "我们,时光。",
        audioToSpeak = "我们享受周末时光。"
    ),
    Exercise(
        id = "u130_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保质期",
        targetPinyin = "bǎozhìqī",
        targetTranslation = "masa simpan, kedaluwarsa",
        correctAnswer = "masa simpan, kedaluwarsa",
        audioToSpeak = "保质期",
        pictureOptions = listOf(
            PictureOption("u130_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u130_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u130_s3_p1_opt1_1", "masa simpan, kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u130_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u130_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浓",
        targetPinyin = "nóng",
        targetTranslation = "kental, pekat",
        correctAnswer = "kental, pekat",
        audioToSpeak = "浓",
        pictureOptions = listOf(
            PictureOption("u130_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u130_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u130_s3_p1_opt2_1", "kental, pekat", "", R.drawable.art_fam_home, true),
            PictureOption("u130_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u130_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "享受",
        targetPinyin = "xiǎngshòu",
        targetTranslation = "menikmati",
        correctAnswer = "menikmati",
        audioToSpeak = "享受",
        pictureOptions = listOf(
            PictureOption("u130_s3_p1_q3_pc1_opt4", "menikmati", "", R.drawable.art_edu_study, true),
            PictureOption("u130_s3_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u130_s3_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u130_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s3_p1_m3_1", "保质期", "bǎozhìqī", "masa simpan, kedaluwarsa"),
            MatchPairItem("u130_s3_p1_m3_2", "浓", "nóng", "kental, pekat"),
            MatchPairItem("u130_s3_p1_m3_3", "享受", "xiǎngshòu", "menikmati")
        )
    ),

    Exercise(
        id = "u130_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa simpan, kedaluwarsa",
        sentenceWithBlank = "保质期 (________)",
        targetHanzi = "保质期",
        targetPinyin = "bǎozhìqī",
        correctAnswer = "baozhiqi",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "i", "q", "e", "u", "n", "g", "s"),
        audioToSpeak = "保质期"
    ),

    Exercise(
        id = "u130_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kental, pekat",
        sentenceWithBlank = "浓 (________)",
        targetHanzi = "浓",
        targetPinyin = "nóng",
        correctAnswer = "nong",
        keyboardKeys = listOf("n", "o", "g", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "浓"
    ),

    Exercise(
        id = "u130_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这杯 茶 太 浓。",
        targetPinyin = "Zhèbēi chá tài nóng.",
        targetTranslation = "Teh segelas ini terlalu pekat.",
        correctAnswer = "Teh segelas ini terlalu pekat.",
        audioToSpeak = "这杯茶太浓。",
        options = listOf(
            "Teh segelas ini terlalu pekat.",
            "Bernapas dalam-dalam bisa membuatmu merasa rileks.",
            "Kami menikmati waktu akhir pekan.",
            "Sebelum membeli susu harus melihat tanggal kedaluwarsa."
        )
    ),

    Exercise(
        id = "u130_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 享受 周末 时光。",
        targetPinyin = "Wǒmen xiǎngshòu zhōumò shíguāng.",
        targetTranslation = "Kami menikmati waktu akhir pekan.",
        correctAnswer = "Kami menikmati waktu akhir pekan.",
        illustrationRes = 0,
        audioToSpeak = "我们享受周末时光。",
        options = listOf(
            "Kami menikmati waktu akhir pekan.",
            "Dia gadis yang tegar.",
            "Air adalah kebutuhan pokok bertahan hidup.",
            "Saat menghadapi kesulitan kita harus tetap tegar."
        )
    ),

    Exercise(
        id = "u130_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teh segelas ini terlalu pekat.",
        targetHanzi = "这杯 茶 太 浓。",
        targetPinyin = "Zhèbēi chá tài nóng.",
        wordChips = listOf("茶:chá", "这杯:Zhèbēi", "太:tài", "浓。:nóng."),
        correctAnswer = "这杯,茶,太,浓。",
        illustrationRes = 0,
        audioToSpeak = "这杯茶太浓。"
    ),

    Exercise(
        id = "u130_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menikmati waktu akhir pekan.",
        targetHanzi = "我们 享受 周末 时光。",
        targetPinyin = "Wǒmen xiǎngshòu zhōumò shíguāng.",
        wordChips = listOf("周末:zhōumò", "我们:Wǒmen", "享受:xiǎngshòu", "时光。:shíguāng."),
        correctAnswer = "我们,享受,周末,时光。",
        audioToSpeak = "我们享受周末时光。"
    )
)

val bab130Stage3Part2Exercises = listOf(
    Exercise(
        id = "u130_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浓",
        targetPinyin = "nóng",
        targetTranslation = "kental, pekat",
        correctAnswer = "kental, pekat",
        audioToSpeak = "浓",
        pictureOptions = listOf(
            PictureOption("u130_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u130_s3_p2_opt1_1", "kental, pekat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u130_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u130_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u130_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "享受",
        targetPinyin = "xiǎngshòu",
        targetTranslation = "menikmati",
        correctAnswer = "menikmati",
        audioToSpeak = "享受",
        pictureOptions = listOf(
            PictureOption("u130_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u130_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u130_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u130_s3_p2_opt2_1", "menikmati", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u130_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保质期",
        targetPinyin = "bǎozhìqī",
        targetTranslation = "masa simpan, kedaluwarsa",
        correctAnswer = "masa simpan, kedaluwarsa",
        audioToSpeak = "保质期",
        pictureOptions = listOf(
            PictureOption("u130_s3_p2_q3_pc1_opt2", "masa simpan, kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u130_s3_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u130_s3_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u130_s3_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u130_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s3_p2_m3_1", "保质期", "bǎozhìqī", "masa simpan, kedaluwarsa"),
            MatchPairItem("u130_s3_p2_m3_2", "浓", "nóng", "kental, pekat"),
            MatchPairItem("u130_s3_p2_m3_3", "享受", "xiǎngshòu", "menikmati")
        )
    ),

    Exercise(
        id = "u130_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kental, pekat",
        sentenceWithBlank = "浓 (________)",
        targetHanzi = "浓",
        targetPinyin = "nóng",
        correctAnswer = "nong",
        keyboardKeys = listOf("n", "o", "g", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "浓"
    ),

    Exercise(
        id = "u130_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikmati",
        sentenceWithBlank = "享受 (________)",
        targetHanzi = "享受",
        targetPinyin = "xiǎngshòu",
        correctAnswer = "xiangshou",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "o", "u", "e", "t", "l"),
        audioToSpeak = "享受"
    ),

    Exercise(
        id = "u130_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 牛奶 前 一定 要看 保质期。",
        targetPinyin = "Mǎi niúnǎi qián yídìng yàokàn bǎozhìqī.",
        targetTranslation = "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
        correctAnswer = "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
        audioToSpeak = "买牛奶前一定要看保质期。",
        options = listOf(
            "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
            "Teh segelas ini terlalu pekat.",
            "Kami menikmati waktu akhir pekan.",
            "Akhir pekan minum teh di rumah sungguh nikmat."
        )
    ),

    Exercise(
        id = "u130_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 在家 喝茶 真 是 享受。",
        targetPinyin = "Zhōumò zàijiā hēchá zhēn shì xiǎngshòu.",
        targetTranslation = "Akhir pekan minum teh di rumah sungguh nikmat.",
        correctAnswer = "Akhir pekan minum teh di rumah sungguh nikmat.",
        illustrationRes = 0,
        audioToSpeak = "周末在家喝茶真是享受。",
        options = listOf(
            "Akhir pekan minum teh di rumah sungguh nikmat.",
            "Air adalah kebutuhan pokok bertahan hidup.",
            "Saat menghadapi kesulitan kita harus tetap tegar.",
            "Kekuatan tim ini sangat besar."
        )
    ),

    Exercise(
        id = "u130_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum membeli susu harus melihat tanggal kedaluwarsa.",
        targetHanzi = "买 牛奶 前 一定 要看 保质期。",
        targetPinyin = "Mǎi niúnǎi qián yídìng yàokàn bǎozhìqī.",
        wordChips = listOf("要看:yàokàn", "买:Mǎi", "保质期。:bǎozhìqī.", "牛奶:niúnǎi", "前:qián", "一定:yídìng"),
        correctAnswer = "买,牛奶,前,一定,要看,保质期。",
        illustrationRes = 0,
        audioToSpeak = "买牛奶前一定要看保质期。"
    ),

    Exercise(
        id = "u130_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan minum teh di rumah sungguh nikmat.",
        targetHanzi = "周末 在家 喝茶 真 是 享受。",
        targetPinyin = "Zhōumò zàijiā hēchá zhēn shì xiǎngshòu.",
        wordChips = listOf("喝茶:hēchá", "周末:Zhōumò", "享受。:xiǎngshòu.", "是:shì", "在家:zàijiā", "真:zhēn"),
        correctAnswer = "周末,在家,喝茶,真,是,享受。",
        audioToSpeak = "周末在家喝茶真是享受。"
    )
)
