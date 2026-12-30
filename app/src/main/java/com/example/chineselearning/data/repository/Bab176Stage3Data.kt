package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage3Part1Exercises = listOf(
    Exercise(
        id = "u176_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在是新时代。",
        targetPinyin = "Xiànzài shì xīn shídài.",
        targetTranslation = "Sekarang adalah zaman baru.",
        dialogueSpeakerText = "他长期住在北京。",
        dialogueSpeakerPinyin = "Tā chángqī zhù zài Běijīng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "时代。:shídài.", "现在:Xiànzài", "新:xīn"),
        correctAnswer = "现在,是,新,时代。",
        audioToSpeak = "现在是新时代。"
    ),
    Exercise(
        id = "u176_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他长期住在北京。",
        targetPinyin = "Tā chángqī zhù zài Běijīng.",
        targetTranslation = "Ia tinggal di Beijing dalam jangka panjang.",
        dialogueSpeakerText = "现在是新时代。",
        dialogueSpeakerPinyin = "Xiànzài shì xīn shídài.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("北京。:Běijīng.", "住:zhù", "在:zài", "长期:chángqī", "他:Tā"),
        correctAnswer = "他,长期,住,在,北京。",
        audioToSpeak = "他长期住在北京。"
    ),
    Exercise(
        id = "u176_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在是新时代。",
        targetPinyin = "Xiànzài shì xīn shídài.",
        targetTranslation = "Sekarang adalah zaman baru.",
        sentenceWithBlank = "____ 是 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "时代。:shídài.", "是:shì", "新:xīn"),
        correctAnswer = "现在,时代。",
        audioToSpeak = "现在是新时代。"
    ),
    Exercise(
        id = "u176_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他长期住在北京。",
        targetPinyin = "Tā chángqī zhù zài Běijīng.",
        targetTranslation = "Ia tinggal di Beijing dalam jangka panjang.",
        sentenceWithBlank = "____ 长期 住 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "北京。:Běijīng.", "住:zhù", "在:zài"),
        correctAnswer = "他,北京。",
        audioToSpeak = "他长期住在北京。"
    ),
    Exercise(
        id = "u176_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时期",
        targetPinyin = "shíqī",
        targetTranslation = "periode, masa",
        correctAnswer = "periode, masa",
        audioToSpeak = "时期",
        pictureOptions = listOf(
            PictureOption("u176_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u176_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s3_p1_opt1_1", "periode, masa", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u176_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时代",
        targetPinyin = "shídài",
        targetTranslation = "zaman, era",
        correctAnswer = "zaman, era",
        audioToSpeak = "时代",
        pictureOptions = listOf(
            PictureOption("u176_s3_p1_opt2_1", "zaman, era", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u176_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长期",
        targetPinyin = "chángqī",
        targetTranslation = "jangka panjang",
        correctAnswer = "jangka panjang",
        audioToSpeak = "长期",
        pictureOptions = listOf(
            PictureOption("u176_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s3_p1_q3_pc1_opt2", "jangka panjang", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u176_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u176_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s3_p1_m3_1", "时期", "shíqī", "periode, masa"),
            MatchPairItem("u176_s3_p1_m3_2", "时代", "shídài", "zaman, era"),
            MatchPairItem("u176_s3_p1_m3_3", "长期", "chángqī", "jangka panjang")
        )
    ),

    Exercise(
        id = "u176_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periode, masa",
        sentenceWithBlank = "时期 (________)",
        targetHanzi = "时期",
        targetPinyin = "shíqī",
        correctAnswer = "shiqi",
        keyboardKeys = listOf("s", "h", "i", "q", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时期"
    ),

    Exercise(
        id = "u176_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zaman, era",
        sentenceWithBlank = "时代 (________)",
        targetHanzi = "时代",
        targetPinyin = "shídài",
        correctAnswer = "shidai",
        keyboardKeys = listOf("s", "h", "i", "d", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时代"
    ),

    Exercise(
        id = "u176_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 是 新 时代。",
        targetPinyin = "Xiànzài shì xīn shídài.",
        targetTranslation = "Sekarang adalah zaman baru.",
        correctAnswer = "Sekarang adalah zaman baru.",
        audioToSpeak = "现在是新时代。",
        options = listOf(
            "Sekarang adalah zaman baru.",
            "Belakangan ini kami memiliki sebuah rencana baru.",
            "Ia tinggal di Beijing dalam jangka panjang.",
            "Pada masa itu semua orang sangat giat berusaha."
        )
    ),

    Exercise(
        id = "u176_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 长期 住 在 北京。",
        targetPinyin = "Tā chángqī zhù zài Běijīng.",
        targetTranslation = "Ia tinggal di Beijing dalam jangka panjang.",
        correctAnswer = "Ia tinggal di Beijing dalam jangka panjang.",
        illustrationRes = 0,
        audioToSpeak = "他长期住在北京。",
        options = listOf(
            "Ia tinggal di Beijing dalam jangka panjang.",
            "Selama perjalanan saya sangat senang.",
            "Pagi dan malam cuacanya cukup sejuk.",
            "Kedua negara ini memiliki perbedaan waktu."
        )
    ),

    Exercise(
        id = "u176_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang adalah zaman baru.",
        targetHanzi = "现在 是 新 时代。",
        targetPinyin = "Xiànzài shì xīn shídài.",
        wordChips = listOf("是:shì", "时代。:shídài.", "现在:Xiànzài", "新:xīn"),
        correctAnswer = "现在,是,新,时代。",
        illustrationRes = 0,
        audioToSpeak = "现在是新时代。"
    ),

    Exercise(
        id = "u176_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tinggal di Beijing dalam jangka panjang.",
        targetHanzi = "他 长期 住 在 北京。",
        targetPinyin = "Tā chángqī zhù zài Běijīng.",
        wordChips = listOf("北京。:Běijīng.", "住:zhù", "在:zài", "长期:chángqī", "他:Tā"),
        correctAnswer = "他,长期,住,在,北京。",
        audioToSpeak = "他长期住在北京。"
    )
)

val bab176Stage3Part2Exercises = listOf(
    Exercise(
        id = "u176_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时代",
        targetPinyin = "shídài",
        targetTranslation = "zaman, era",
        correctAnswer = "zaman, era",
        audioToSpeak = "时代",
        pictureOptions = listOf(
            PictureOption("u176_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s3_p2_opt1_1", "zaman, era", "", R.drawable.art_time_clock, true),
            PictureOption("u176_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u176_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长期",
        targetPinyin = "chángqī",
        targetTranslation = "jangka panjang",
        correctAnswer = "jangka panjang",
        audioToSpeak = "长期",
        pictureOptions = listOf(
            PictureOption("u176_s3_p2_opt2_1", "jangka panjang", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u176_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u176_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时期",
        targetPinyin = "shíqī",
        targetTranslation = "periode, masa",
        correctAnswer = "periode, masa",
        audioToSpeak = "时期",
        pictureOptions = listOf(
            PictureOption("u176_s3_p2_q3_pc1_opt1", "periode, masa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s3_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s3_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u176_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s3_p2_m3_1", "时期", "shíqī", "periode, masa"),
            MatchPairItem("u176_s3_p2_m3_2", "时代", "shídài", "zaman, era"),
            MatchPairItem("u176_s3_p2_m3_3", "长期", "chángqī", "jangka panjang")
        )
    ),

    Exercise(
        id = "u176_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zaman, era",
        sentenceWithBlank = "时代 (________)",
        targetHanzi = "时代",
        targetPinyin = "shídài",
        correctAnswer = "shidai",
        keyboardKeys = listOf("s", "h", "i", "d", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时代"
    ),

    Exercise(
        id = "u176_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangka panjang",
        sentenceWithBlank = "长期 (________)",
        targetHanzi = "长期",
        targetPinyin = "chángqī",
        correctAnswer = "changqi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "q", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "长期"
    ),

    Exercise(
        id = "u176_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那个 时期 大家 都 很 努力。",
        targetPinyin = "Nàgè shíqī dàjiā dōu hěn nǔlì.",
        targetTranslation = "Pada masa itu semua orang sangat giat berusaha.",
        correctAnswer = "Pada masa itu semua orang sangat giat berusaha.",
        audioToSpeak = "那个时期大家都很努力。",
        options = listOf(
            "Pada masa itu semua orang sangat giat berusaha.",
            "Sekarang adalah zaman baru.",
            "Ia tinggal di Beijing dalam jangka panjang.",
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus."
        )
    ),

    Exercise(
        id = "u176_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长期 学习 能让 汉语 变 好。",
        targetPinyin = "Chángqī xuéxí néngràng Hànyǔ biàn hǎo.",
        targetTranslation = "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
        correctAnswer = "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
        illustrationRes = 0,
        audioToSpeak = "长期学习能让汉语变好。",
        options = listOf(
            "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
            "Pagi dan malam cuacanya cukup sejuk.",
            "Kedua negara ini memiliki perbedaan waktu.",
            "Cepat atau lambat kamu akan mengerti hal ini."
        )
    ),

    Exercise(
        id = "u176_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada masa itu semua orang sangat giat berusaha.",
        targetHanzi = "那个 时期 大家 都 很 努力。",
        targetPinyin = "Nàgè shíqī dàjiā dōu hěn nǔlì.",
        wordChips = listOf("很:hěn", "时期:shíqī", "那个:Nàgè", "都:dōu", "努力。:nǔlì.", "大家:dàjiā"),
        correctAnswer = "那个,时期,大家,都,很,努力。",
        illustrationRes = 0,
        audioToSpeak = "那个时期大家都很努力。"
    ),

    Exercise(
        id = "u176_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar jangka panjang bisa membuat bahasa Mandarin menjadi bagus.",
        targetHanzi = "长期 学习 能让 汉语 变 好。",
        targetPinyin = "Chángqī xuéxí néngràng Hànyǔ biàn hǎo.",
        wordChips = listOf("长期:Chángqī", "汉语:Hànyǔ", "好。:hǎo.", "学习:xuéxí", "变:biàn", "能让:néngràng"),
        correctAnswer = "长期,学习,能让,汉语,变,好。",
        audioToSpeak = "长期学习能让汉语变好。"
    )
)
