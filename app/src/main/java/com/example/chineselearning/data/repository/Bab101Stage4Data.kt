package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage4Part1Exercises = listOf(
    Exercise(
        id = "u101_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我永远记得你。",
        targetPinyin = "Wǒ yǒngyuǎn jìde nǐ.",
        targetTranslation = "Aku akan mengingatmu selamanya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你。:nǐ.", "永远:yǒngyuǎn", "记得:jìde", "我:Wǒ"),
        correctAnswer = "我,永远,记得,你。",
        audioToSpeak = "我永远记得你。"
    ),
    Exercise(
        id = "u101_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面仍然在下雨。",
        targetPinyin = "Wàimiàn réngrán zài xiàyǔ.",
        targetTranslation = "Di luar masih saja turun hujan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "外面:Wàimiàn", "仍然:réngrán", "下雨。:xiàyǔ."),
        correctAnswer = "外面,仍然,在,下雨。",
        audioToSpeak = "外面仍然在下雨。"
    ),
    Exercise(
        id = "u101_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我永远记得你。",
        targetPinyin = "Wǒ yǒngyuǎn jìde nǐ.",
        targetTranslation = "Aku akan mengingatmu selamanya.",
        sentenceWithBlank = "____ 永远 记得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "你。:nǐ.", "永远:yǒngyuǎn", "记得:jìde"),
        correctAnswer = "我,你。",
        audioToSpeak = "我永远记得你。"
    ),
    Exercise(
        id = "u101_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面仍然在下雨。",
        targetPinyin = "Wàimiàn réngrán zài xiàyǔ.",
        targetTranslation = "Di luar masih saja turun hujan.",
        sentenceWithBlank = "____ 仍然 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "下雨。:xiàyǔ.", "在:zài", "仍然:réngrán"),
        correctAnswer = "外面,下雨。",
        audioToSpeak = "外面仍然在下雨。"
    ),
    Exercise(
        id = "u101_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍",
        targetPinyin = "réng",
        targetTranslation = "Masih / tetap",
        correctAnswer = "Masih / tetap",
        audioToSpeak = "仍",
        pictureOptions = listOf(
            PictureOption("u101_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s4_p1_opt1_1", "Masih / tetap", "", R.drawable.art_hobby_painting, true),
            PictureOption("u101_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u101_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍然",
        targetPinyin = "réngrán",
        targetTranslation = "Masih tetap",
        correctAnswer = "Masih tetap",
        audioToSpeak = "仍然",
        pictureOptions = listOf(
            PictureOption("u101_s4_p1_opt2_1", "Masih tetap", "", R.drawable.art_log_question, true),
            PictureOption("u101_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u101_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u101_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u101_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "永远",
        targetPinyin = "yǒngyuǎn",
        targetTranslation = "Selamanya",
        correctAnswer = "Selamanya",
        audioToSpeak = "永远",
        pictureOptions = listOf(
            PictureOption("u101_s4_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u101_s4_p1_q3_pc1_opt4", "Selamanya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u101_s4_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u101_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u101_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s4_p1_m3_1", "仍", "réng", "Masih / tetap"),
            MatchPairItem("u101_s4_p1_m3_2", "仍然", "réngrán", "Masih tetap"),
            MatchPairItem("u101_s4_p1_m3_3", "永远", "yǒngyuǎn", "Selamanya")
        )
    ),

    Exercise(
        id = "u101_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masih / tetap",
        sentenceWithBlank = "仍 (________)",
        targetHanzi = "仍",
        targetPinyin = "réng",
        correctAnswer = "reng",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "仍"
    ),

    Exercise(
        id = "u101_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masih tetap",
        sentenceWithBlank = "仍然 (________)",
        targetHanzi = "仍然",
        targetPinyin = "réngrán",
        correctAnswer = "rengran",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "仍然"
    ),

    Exercise(
        id = "u101_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 永远 记得 你。",
        targetPinyin = "Wǒ yǒngyuǎn jìde nǐ.",
        targetTranslation = "Aku akan mengingatmu selamanya.",
        correctAnswer = "Aku akan mengingatmu selamanya.",
        audioToSpeak = "我永远记得你。",
        options = listOf(
            "Aku akan mengingatmu selamanya.",
            "Malam sudah larut, cepat tidur.",
            "Untuk sementara aku tinggal di rumah teman.",
            "Semalam hujan turun semalaman penuh."
        )
    ),

    Exercise(
        id = "u101_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "外面 仍然 在 下雨。",
        targetPinyin = "Wàimiàn réngrán zài xiàyǔ.",
        targetTranslation = "Di luar masih saja turun hujan.",
        correctAnswer = "Di luar masih saja turun hujan.",
        illustrationRes = 0,
        audioToSpeak = "外面仍然在下雨。",
        options = listOf(
            "Di luar masih saja turun hujan.",
            "Kita selamanya adalah teman baik.",
            "Tolong kamu tulis ulang sekali lagi.",
            "Waktu sudah tidak pagi lagi."
        )
    ),

    Exercise(
        id = "u101_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku akan mengingatmu selamanya.",
        targetHanzi = "我 永远 记得 你。",
        targetPinyin = "Wǒ yǒngyuǎn jìde nǐ.",
        wordChips = listOf("你。:nǐ.", "永远:yǒngyuǎn", "记得:jìde", "我:Wǒ"),
        correctAnswer = "我,永远,记得,你。",
        illustrationRes = 0,
        audioToSpeak = "我永远记得你。"
    ),

    Exercise(
        id = "u101_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar masih saja turun hujan.",
        targetHanzi = "外面 仍然 在 下雨。",
        targetPinyin = "Wàimiàn réngrán zài xiàyǔ.",
        wordChips = listOf("在:zài", "外面:Wàimiàn", "仍然:réngrán", "下雨。:xiàyǔ."),
        correctAnswer = "外面,仍然,在,下雨。",
        audioToSpeak = "外面仍然在下雨。"
    )
)

val bab101Stage4Part2Exercises = listOf(
    Exercise(
        id = "u101_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍然",
        targetPinyin = "réngrán",
        targetTranslation = "Masih tetap",
        correctAnswer = "Masih tetap",
        audioToSpeak = "仍然",
        pictureOptions = listOf(
            PictureOption("u101_s4_p2_opt1_1", "Masih tetap", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u101_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u101_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u101_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u101_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "永远",
        targetPinyin = "yǒngyuǎn",
        targetTranslation = "Selamanya",
        correctAnswer = "Selamanya",
        audioToSpeak = "永远",
        pictureOptions = listOf(
            PictureOption("u101_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u101_s4_p2_opt2_1", "Selamanya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u101_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u101_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u101_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍",
        targetPinyin = "réng",
        targetTranslation = "Masih / tetap",
        correctAnswer = "Masih / tetap",
        audioToSpeak = "仍",
        pictureOptions = listOf(
            PictureOption("u101_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s4_p2_q3_pc1_opt1", "Masih / tetap", "", R.drawable.art_hobby_painting, true),
            PictureOption("u101_s4_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u101_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u101_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s4_p2_m3_1", "仍", "réng", "Masih / tetap"),
            MatchPairItem("u101_s4_p2_m3_2", "仍然", "réngrán", "Masih tetap"),
            MatchPairItem("u101_s4_p2_m3_3", "永远", "yǒngyuǎn", "Selamanya")
        )
    ),

    Exercise(
        id = "u101_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masih tetap",
        sentenceWithBlank = "仍然 (________)",
        targetHanzi = "仍然",
        targetPinyin = "réngrán",
        correctAnswer = "rengran",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "仍然"
    ),

    Exercise(
        id = "u101_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selamanya",
        sentenceWithBlank = "永远 (________)",
        targetHanzi = "永远",
        targetPinyin = "yǒngyuǎn",
        correctAnswer = "yongyuan",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "永远"
    ),

    Exercise(
        id = "u101_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "十点 了， 他 仍 在 工作。",
        targetPinyin = "Shídiǎn le, tā réng zài gōngzuò.",
        targetTranslation = "Sudah pukul sepuluh, dia masih bekerja.",
        correctAnswer = "Sudah pukul sepuluh, dia masih bekerja.",
        audioToSpeak = "十点了，他仍在工作。",
        options = listOf(
            "Sudah pukul sepuluh, dia masih bekerja.",
            "Untuk sementara aku tinggal di rumah teman.",
            "Semalam hujan turun semalaman penuh.",
            "Aku akan mengingatmu selamanya."
        )
    ),

    Exercise(
        id = "u101_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 永远 都 是 好 朋友。",
        targetPinyin = "Wǒmen yǒngyuǎn dōu shì hǎo péngyou.",
        targetTranslation = "Kita selamanya adalah teman baik.",
        correctAnswer = "Kita selamanya adalah teman baik.",
        illustrationRes = 0,
        audioToSpeak = "我们永远都是好朋友。",
        options = listOf(
            "Kita selamanya adalah teman baik.",
            "Tolong kamu tulis ulang sekali lagi.",
            "Waktu sudah tidak pagi lagi.",
            "Mereka berdua mengucapkan jawaban bersamaan."
        )
    ),

    Exercise(
        id = "u101_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sudah pukul sepuluh, dia masih bekerja.",
        targetHanzi = "十点 了， 他 仍 在 工作。",
        targetPinyin = "Shídiǎn le, tā réng zài gōngzuò.",
        wordChips = listOf("工作。:gōngzuò.", "十点:Shídiǎn", "在:zài", "仍:réng", "他:tā", "了，:le,"),
        correctAnswer = "十点,了，,他,仍,在,工作。",
        illustrationRes = 0,
        audioToSpeak = "十点了，他仍在工作。"
    ),

    Exercise(
        id = "u101_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita selamanya adalah teman baik.",
        targetHanzi = "我们 永远 都 是 好 朋友。",
        targetPinyin = "Wǒmen yǒngyuǎn dōu shì hǎo péngyou.",
        wordChips = listOf("好:hǎo", "朋友。:péngyou.", "是:shì", "我们:Wǒmen", "都:dōu", "永远:yǒngyuǎn"),
        correctAnswer = "我们,永远,都,是,好,朋友。",
        audioToSpeak = "我们永远都是好朋友。"
    )
)
