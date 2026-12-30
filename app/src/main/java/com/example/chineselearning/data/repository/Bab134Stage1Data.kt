package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage1Part1Exercises = listOf(
    Exercise(
        id = "u134_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子每天都在成长。",
        targetPinyin = "Háizi měitiān dōu zài chéngzhǎng.",
        targetTranslation = "Anak-anak bertumbuh setiap hari.",
        dialogueSpeakerText = "他思想非常成熟。",
        dialogueSpeakerPinyin = "Tā sīxiǎng fēicháng chéngshú.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("每天:měitiān", "成长。:chéngzhǎng.", "孩子:Háizi", "都:dōu", "在:zài"),
        correctAnswer = "孩子,每天,都,在,成长。",
        audioToSpeak = "孩子每天都在成长。"
    ),
    Exercise(
        id = "u134_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他思想非常成熟。",
        targetPinyin = "Tā sīxiǎng fēicháng chéngshú.",
        targetTranslation = "Pemikirannya sangat dewasa.",
        dialogueSpeakerText = "孩子每天都在成长。",
        dialogueSpeakerPinyin = "Háizi měitiān dōu zài chéngzhǎng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "思想:sīxiǎng", "非常:fēicháng", "成熟。:chéngshú."),
        correctAnswer = "他,思想,非常,成熟。",
        audioToSpeak = "他思想非常成熟。"
    ),
    Exercise(
        id = "u134_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子每天都在成长。",
        targetPinyin = "Háizi měitiān dōu zài chéngzhǎng.",
        targetTranslation = "Anak-anak bertumbuh setiap hari.",
        sentenceWithBlank = "____ 每天 都 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "成长。:chéngzhǎng.", "每天:měitiān", "都:dōu"),
        correctAnswer = "孩子,成长。",
        audioToSpeak = "孩子每天都在成长。"
    ),
    Exercise(
        id = "u134_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他思想非常成熟。",
        targetPinyin = "Tā sīxiǎng fēicháng chéngshú.",
        targetTranslation = "Pemikirannya sangat dewasa.",
        sentenceWithBlank = "____ 思想 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "成熟。:chéngshú.", "思想:sīxiǎng", "非常:fēicháng"),
        correctAnswer = "他,成熟。",
        audioToSpeak = "他思想非常成熟。"
    ),
    Exercise(
        id = "u134_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成长",
        targetPinyin = "chéngzhǎng",
        targetTranslation = "tumbuh dewasa",
        correctAnswer = "tumbuh dewasa",
        audioToSpeak = "成长",
        pictureOptions = listOf(
            PictureOption("u134_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u134_s1_p1_opt1_1", "tumbuh dewasa", "", R.drawable.art_body_height, true),
            PictureOption("u134_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u134_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成年",
        targetPinyin = "chéngnián",
        targetTranslation = "mencapai usia dewasa",
        correctAnswer = "mencapai usia dewasa",
        audioToSpeak = "成年",
        pictureOptions = listOf(
            PictureOption("u134_s1_p1_opt2_1", "mencapai usia dewasa", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u134_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u134_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成熟",
        targetPinyin = "chéngshú",
        targetTranslation = "dewasa, matang",
        correctAnswer = "dewasa, matang",
        audioToSpeak = "成熟",
        pictureOptions = listOf(
            PictureOption("u134_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u134_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u134_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u134_s1_p1_q3_pc1_opt1", "dewasa, matang", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u134_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s1_p1_m3_1", "成长", "chéngzhǎng", "tumbuh dewasa"),
            MatchPairItem("u134_s1_p1_m3_2", "成年", "chéngnián", "mencapai usia dewasa"),
            MatchPairItem("u134_s1_p1_m3_3", "成熟", "chéngshú", "dewasa, matang")
        )
    ),

    Exercise(
        id = "u134_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh dewasa",
        sentenceWithBlank = "成长 (________)",
        targetHanzi = "成长",
        targetPinyin = "chéngzhǎng",
        correctAnswer = "chengzhang",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "成长"
    ),

    Exercise(
        id = "u134_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencapai usia dewasa",
        sentenceWithBlank = "成年 (________)",
        targetHanzi = "成年",
        targetPinyin = "chéngnián",
        correctAnswer = "chengnian",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "i", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "成年"
    ),

    Exercise(
        id = "u134_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 每天 都 在 成长。",
        targetPinyin = "Háizi měitiān dōu zài chéngzhǎng.",
        targetTranslation = "Anak-anak bertumbuh setiap hari.",
        correctAnswer = "Anak-anak bertumbuh setiap hari.",
        audioToSpeak = "孩子每天都在成长。",
        options = listOf(
            "Anak-anak bertumbuh setiap hari.",
            "Tolong beli satu tiket dewasa.",
            "Usia kakek sudah tua.",
            "Setiap anggota keluarga kami sangat rukun."
        )
    ),

    Exercise(
        id = "u134_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 思想 非常 成熟。",
        targetPinyin = "Tā sīxiǎng fēicháng chéngshú.",
        targetTranslation = "Pemikirannya sangat dewasa.",
        correctAnswer = "Pemikirannya sangat dewasa.",
        illustrationRes = 0,
        audioToSpeak = "他思想非常成熟。",
        options = listOf(
            "Pemikirannya sangat dewasa.",
            "Setiap anggota keluarga kami sangat rukun.",
            "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
            "Proyek memasuki tahap baru."
        )
    ),

    Exercise(
        id = "u134_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak bertumbuh setiap hari.",
        targetHanzi = "孩子 每天 都 在 成长。",
        targetPinyin = "Háizi měitiān dōu zài chéngzhǎng.",
        wordChips = listOf("每天:měitiān", "成长。:chéngzhǎng.", "孩子:Háizi", "都:dōu", "在:zài"),
        correctAnswer = "孩子,每天,都,在,成长。",
        illustrationRes = 0,
        audioToSpeak = "孩子每天都在成长。"
    ),

    Exercise(
        id = "u134_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemikirannya sangat dewasa.",
        targetHanzi = "他 思想 非常 成熟。",
        targetPinyin = "Tā sīxiǎng fēicháng chéngshú.",
        wordChips = listOf("他:Tā", "思想:sīxiǎng", "非常:fēicháng", "成熟。:chéngshú."),
        correctAnswer = "他,思想,非常,成熟。",
        audioToSpeak = "他思想非常成熟。"
    )
)

val bab134Stage1Part2Exercises = listOf(
    Exercise(
        id = "u134_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成年",
        targetPinyin = "chéngnián",
        targetTranslation = "mencapai usia dewasa",
        correctAnswer = "mencapai usia dewasa",
        audioToSpeak = "成年",
        pictureOptions = listOf(
            PictureOption("u134_s1_p2_opt1_1", "mencapai usia dewasa", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u134_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u134_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成熟",
        targetPinyin = "chéngshú",
        targetTranslation = "dewasa, matang",
        correctAnswer = "dewasa, matang",
        audioToSpeak = "成熟",
        pictureOptions = listOf(
            PictureOption("u134_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u134_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u134_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u134_s1_p2_opt2_1", "dewasa, matang", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u134_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成长",
        targetPinyin = "chéngzhǎng",
        targetTranslation = "tumbuh dewasa",
        correctAnswer = "tumbuh dewasa",
        audioToSpeak = "成长",
        pictureOptions = listOf(
            PictureOption("u134_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s1_p2_q3_pc1_opt1", "tumbuh dewasa", "", R.drawable.art_body_height, true),
            PictureOption("u134_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u134_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u134_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s1_p2_m3_1", "成长", "chéngzhǎng", "tumbuh dewasa"),
            MatchPairItem("u134_s1_p2_m3_2", "成年", "chéngnián", "mencapai usia dewasa"),
            MatchPairItem("u134_s1_p2_m3_3", "成熟", "chéngshú", "dewasa, matang")
        )
    ),

    Exercise(
        id = "u134_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencapai usia dewasa",
        sentenceWithBlank = "成年 (________)",
        targetHanzi = "成年",
        targetPinyin = "chéngnián",
        correctAnswer = "chengnian",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "i", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "成年"
    ),

    Exercise(
        id = "u134_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dewasa, matang",
        sentenceWithBlank = "成熟 (________)",
        targetHanzi = "成熟",
        targetPinyin = "chéngshú",
        correctAnswer = "chengshu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "u", "a", "i", "o", "t", "l"),
        audioToSpeak = "成熟"
    ),

    Exercise(
        id = "u134_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "满 十八 岁就 意味着 已经 成年。",
        targetPinyin = "Mǎn shíbā suìjiù yìwèizhe yǐjīng chéngnián.",
        targetTranslation = "Genap delapan belas tahun berarti sudah dewasa.",
        correctAnswer = "Genap delapan belas tahun berarti sudah dewasa.",
        audioToSpeak = "满十八岁就意味着已经成年。",
        options = listOf(
            "Genap delapan belas tahun berarti sudah dewasa.",
            "Usia kakek sudah tua.",
            "Setiap anggota keluarga kami sangat rukun.",
            "Meski usia nenek sudah tua, tubuhnya sangat bugar."
        )
    ),

    Exercise(
        id = "u134_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经历过 挫折 后， 他变得 更 成熟。",
        targetPinyin = "Jīnglìguò cuòzhé hòu, tābiànde gèng chéngshú.",
        targetTranslation = "Setelah mengalami kegagalan, dia menjadi lebih dewasa.",
        correctAnswer = "Setelah mengalami kegagalan, dia menjadi lebih dewasa.",
        illustrationRes = 0,
        audioToSpeak = "经历过挫折后，他变得更成熟。",
        options = listOf(
            "Setelah mengalami kegagalan, dia menjadi lebih dewasa.",
            "Meski usia nenek sudah tua, tubuhnya sangat bugar.",
            "Proyek memasuki tahap baru.",
            "Tanaman membutuhkan sinar matahari untuk tumbuh."
        )
    ),

    Exercise(
        id = "u134_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Genap delapan belas tahun berarti sudah dewasa.",
        targetHanzi = "满 十八 岁就 意味着 已经 成年。",
        targetPinyin = "Mǎn shíbā suìjiù yìwèizhe yǐjīng chéngnián.",
        wordChips = listOf("岁就:suìjiù", "十八:shíbā", "意味着:yìwèizhe", "成年。:chéngnián.", "满:Mǎn", "已经:yǐjīng"),
        correctAnswer = "满,十八,岁就,意味着,已经,成年。",
        illustrationRes = 0,
        audioToSpeak = "满十八岁就意味着已经成年。"
    ),

    Exercise(
        id = "u134_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah mengalami kegagalan, dia menjadi lebih dewasa.",
        targetHanzi = "经历过 挫折 后， 他变得 更 成熟。",
        targetPinyin = "Jīnglìguò cuòzhé hòu, tābiànde gèng chéngshú.",
        wordChips = listOf("挫折:cuòzhé", "经历过:Jīnglìguò", "成熟。:chéngshú.", "他变得:tābiànde", "更:gèng", "后，:hòu,"),
        correctAnswer = "经历过,挫折,后，,他变得,更,成熟。",
        audioToSpeak = "经历过挫折后，他变得更成熟。"
    )
)
