package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage6Part1Exercises = listOf(
    Exercise(
        id = "u91_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他今天表现很好。",
        targetPinyin = "Tā jīntiān biǎoxiàn hěn hǎo.",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        dialogueSpeakerText = "我们要不断学习。",
        dialogueSpeakerPinyin = "Wǒmen yào búduàn xuéxí.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:jīntiān", "他:Tā", "好。:hǎo.", "表现:biǎoxiàn", "很:hěn"),
        correctAnswer = "他,今天,表现,很,好。",
        audioToSpeak = "他今天表现很好。"
    ),
    Exercise(
        id = "u91_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要不断学习。",
        targetPinyin = "Wǒmen yào búduàn xuéxí.",
        targetTranslation = "Kita harus belajar terus-menerus.",
        dialogueSpeakerText = "他今天表现很好。",
        dialogueSpeakerPinyin = "Tā jīntiān biǎoxiàn hěn hǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学习。:xuéxí.", "不断:búduàn", "要:yào", "我们:Wǒmen"),
        correctAnswer = "我们,要,不断,学习。",
        audioToSpeak = "我们要不断学习。"
    ),
    Exercise(
        id = "u91_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他今天表现很好。",
        targetPinyin = "Tā jīntiān biǎoxiàn hěn hǎo.",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        sentenceWithBlank = "____ 今天 表现 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "好。:hǎo.", "今天:jīntiān", "表现:biǎoxiàn"),
        correctAnswer = "他,好。",
        audioToSpeak = "他今天表现很好。"
    ),
    Exercise(
        id = "u91_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要不断学习。",
        targetPinyin = "Wǒmen yào búduàn xuéxí.",
        targetTranslation = "Kita harus belajar terus-menerus.",
        sentenceWithBlank = "____ 要 不断 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "学习。:xuéxí.", "不断:búduàn", "要:yào"),
        correctAnswer = "我们,学习。",
        audioToSpeak = "我们要不断学习。"
    ),
    Exercise(
        id = "u91_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表现",
        targetPinyin = "biǎoxiàn",
        targetTranslation = "Penampilan / menunjukkan",
        correctAnswer = "Penampilan / menunjukkan",
        audioToSpeak = "表现",
        pictureOptions = listOf(
            PictureOption("u91_s6_p1_opt1_1", "Penampilan / menunjukkan", "", R.drawable.art_time_clock, true),
            PictureOption("u91_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u91_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u91_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u91_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不断",
        targetPinyin = "búduàn",
        targetTranslation = "Terus-menerus",
        correctAnswer = "Terus-menerus",
        audioToSpeak = "不断",
        pictureOptions = listOf(
            PictureOption("u91_s6_p1_opt2_1", "Terus-menerus", "", R.drawable.art_digi_internet, true),
            PictureOption("u91_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u91_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u91_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u91_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起到",
        targetPinyin = "qǐdào",
        targetTranslation = "Berperan / memberikan efek",
        correctAnswer = "Berperan / memberikan efek",
        audioToSpeak = "起到",
        pictureOptions = listOf(
            PictureOption("u91_s6_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u91_s6_p1_q3_pc1_opt4", "Berperan / memberikan efek", "", R.drawable.art_work_clipboard, true),
            PictureOption("u91_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u91_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u91_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s6_p1_m3_1", "表现", "biǎoxiàn", "Penampilan / menunjukkan"),
            MatchPairItem("u91_s6_p1_m3_2", "不断", "búduàn", "Terus-menerus"),
            MatchPairItem("u91_s6_p1_m3_3", "起到", "qǐdào", "Berperan / memberikan efek")
        )
    ),

    Exercise(
        id = "u91_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penampilan / menunjukkan",
        sentenceWithBlank = "表现 (________)",
        targetHanzi = "表现",
        targetPinyin = "biǎoxiàn",
        correctAnswer = "biaoxian",
        keyboardKeys = listOf("b", "i", "a", "o", "x", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "表现"
    ),

    Exercise(
        id = "u91_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terus-menerus",
        sentenceWithBlank = "不断 (________)",
        targetHanzi = "不断",
        targetPinyin = "búduàn",
        correctAnswer = "buduan",
        keyboardKeys = listOf("b", "u", "d", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不断"
    ),

    Exercise(
        id = "u91_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 今天 表现 很 好。",
        targetPinyin = "Tā jīntiān biǎoxiàn hěn hǎo.",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        correctAnswer = "Penampilannya hari ini sangat baik.",
        audioToSpeak = "他今天表现很好。",
        options = listOf(
            "Penampilannya hari ini sangat baik.",
            "Saya membeli tiket dari penjual tiket.",
            "Ayah membeli satu unit televisi.",
            "Penjual tiket bekerja di pintu masuk gedung teater."
        )
    ),

    Exercise(
        id = "u91_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 不断 学习。",
        targetPinyin = "Wǒmen yào búduàn xuéxí.",
        targetTranslation = "Kita harus belajar terus-menerus.",
        correctAnswer = "Kita harus belajar terus-menerus.",
        illustrationRes = 0,
        audioToSpeak = "我们要不断学习。",
        options = listOf(
            "Kita harus belajar terus-menerus.",
            "Penampilannya hari ini sangat baik.",
            "Musik memainkan peran yang penting.",
            "Dia terus berusaha dan penampilannya sangat hebat."
        )
    ),

    Exercise(
        id = "u91_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        targetHanzi = "他 今天 表现 很 好。",
        targetPinyin = "Tā jīntiān biǎoxiàn hěn hǎo.",
        wordChips = listOf("今天:jīntiān", "他:Tā", "好。:hǎo.", "表现:biǎoxiàn", "很:hěn"),
        correctAnswer = "他,今天,表现,很,好。",
        illustrationRes = 0,
        audioToSpeak = "他今天表现很好。"
    ),

    Exercise(
        id = "u91_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus belajar terus-menerus.",
        targetHanzi = "我们 要 不断 学习。",
        targetPinyin = "Wǒmen yào búduàn xuéxí.",
        wordChips = listOf("学习。:xuéxí.", "不断:búduàn", "要:yào", "我们:Wǒmen"),
        correctAnswer = "我们,要,不断,学习。",
        audioToSpeak = "我们要不断学习。"
    )
)

val bab91Stage6Part2Exercises = listOf(
    Exercise(
        id = "u91_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不断",
        targetPinyin = "búduàn",
        targetTranslation = "Terus-menerus",
        correctAnswer = "Terus-menerus",
        audioToSpeak = "不断",
        pictureOptions = listOf(
            PictureOption("u91_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u91_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u91_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u91_s6_p2_opt1_1", "Terus-menerus", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u91_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起到",
        targetPinyin = "qǐdào",
        targetTranslation = "Berperan / memberikan efek",
        correctAnswer = "Berperan / memberikan efek",
        audioToSpeak = "起到",
        pictureOptions = listOf(
            PictureOption("u91_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u91_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u91_s6_p2_opt2_1", "Berperan / memberikan efek", "", R.drawable.art_work_clipboard, true),
            PictureOption("u91_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u91_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表现",
        targetPinyin = "biǎoxiàn",
        targetTranslation = "Penampilan / menunjukkan",
        correctAnswer = "Penampilan / menunjukkan",
        audioToSpeak = "表现",
        pictureOptions = listOf(
            PictureOption("u91_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u91_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u91_s6_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u91_s6_p2_q3_pc1_opt2", "Penampilan / menunjukkan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u91_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s6_p2_m3_1", "表现", "biǎoxiàn", "Penampilan / menunjukkan"),
            MatchPairItem("u91_s6_p2_m3_2", "不断", "búduàn", "Terus-menerus"),
            MatchPairItem("u91_s6_p2_m3_3", "起到", "qǐdào", "Berperan / memberikan efek")
        )
    ),

    Exercise(
        id = "u91_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terus-menerus",
        sentenceWithBlank = "不断 (________)",
        targetHanzi = "不断",
        targetPinyin = "búduàn",
        correctAnswer = "buduan",
        keyboardKeys = listOf("b", "u", "d", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不断"
    ),

    Exercise(
        id = "u91_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berperan / memberikan efek",
        sentenceWithBlank = "起到 (________)",
        targetHanzi = "起到",
        targetPinyin = "qǐdào",
        correctAnswer = "qidao",
        keyboardKeys = listOf("q", "i", "d", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "起到"
    ),

    Exercise(
        id = "u91_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "音乐 起到 了 重要 作用。",
        targetPinyin = "Yīnyuè qǐdào le zhòngyào zuòyòng.",
        targetTranslation = "Musik memainkan peran yang penting.",
        correctAnswer = "Musik memainkan peran yang penting.",
        audioToSpeak = "音乐起到了重要作用。",
        options = listOf(
            "Musik memainkan peran yang penting.",
            "Ayah membeli satu unit televisi.",
            "Penjual tiket bekerja di pintu masuk gedung teater.",
            "Kami pergi berekreasi ke taman."
        )
    ),

    Exercise(
        id = "u91_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 不断 努力 表现 很 棒。",
        targetPinyin = "Tā búduàn nǔlì biǎoxiàn hěn bàng.",
        targetTranslation = "Dia terus berusaha dan penampilannya sangat hebat.",
        correctAnswer = "Dia terus berusaha dan penampilannya sangat hebat.",
        illustrationRes = 0,
        audioToSpeak = "她不断努力表现很棒。",
        options = listOf(
            "Dia terus berusaha dan penampilannya sangat hebat.",
            "Kita harus belajar terus-menerus.",
            "Musik memainkan peran yang penting.",
            "Silakan datang sesuai waktu."
        )
    ),

    Exercise(
        id = "u91_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musik memainkan peran yang penting.",
        targetHanzi = "音乐 起到 了 重要 作用。",
        targetPinyin = "Yīnyuè qǐdào le zhòngyào zuòyòng.",
        wordChips = listOf("音乐:Yīnyuè", "了:le", "起到:qǐdào", "重要:zhòngyào", "作用。:zuòyòng."),
        correctAnswer = "音乐,起到,了,重要,作用。",
        illustrationRes = 0,
        audioToSpeak = "音乐起到了重要作用。"
    ),

    Exercise(
        id = "u91_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia terus berusaha dan penampilannya sangat hebat.",
        targetHanzi = "她 不断 努力 表现 很 棒。",
        targetPinyin = "Tā búduàn nǔlì biǎoxiàn hěn bàng.",
        wordChips = listOf("不断:búduàn", "努力:nǔlì", "表现:biǎoxiàn", "很:hěn", "棒。:bàng.", "她:Tā"),
        correctAnswer = "她,不断,努力,表现,很,棒。",
        audioToSpeak = "她不断努力表现很棒。"
    )
)
