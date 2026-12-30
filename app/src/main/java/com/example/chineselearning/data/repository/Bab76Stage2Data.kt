package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage2Part1Exercises = listOf(
    Exercise(
        id = "u76_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈喜欢网购。",
        targetPinyin = "Māma xǐhuan wǎnggòu.",
        targetTranslation = "Ibu suka belanja daring.",
        dialogueSpeakerText = "我们今天线上上课。",
        dialogueSpeakerPinyin = "Wǒmen jīntiān xiànshàng shàngkè.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:Māma", "网购。:wǎnggòu.", "喜欢:xǐhuan"),
        correctAnswer = "妈妈,喜欢,网购。",
        audioToSpeak = "妈妈喜欢网购。"
    ),
    Exercise(
        id = "u76_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们今天线上上课。",
        targetPinyin = "Wǒmen jīntiān xiànshàng shàngkè.",
        targetTranslation = "Hari ini kita belajar secara daring.",
        dialogueSpeakerText = "妈妈喜欢网购。",
        dialogueSpeakerPinyin = "Māma xǐhuan wǎnggòu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:jīntiān", "我们:Wǒmen", "上课。:shàngkè.", "线上:xiànshàng"),
        correctAnswer = "我们,今天,线上,上课。",
        audioToSpeak = "我们今天线上上课。"
    ),
    Exercise(
        id = "u76_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈喜欢网购。",
        targetPinyin = "Māma xǐhuan wǎnggòu.",
        targetTranslation = "Ibu suka belanja daring.",
        sentenceWithBlank = "____ 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "网购。:wǎnggòu.", "喜欢:xǐhuan", "今天:jīntiān"),
        correctAnswer = "妈妈,网购。",
        audioToSpeak = "妈妈喜欢网购。"
    ),
    Exercise(
        id = "u76_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们今天线上上课。",
        targetPinyin = "Wǒmen jīntiān xiànshàng shàngkè.",
        targetTranslation = "Hari ini kita belajar secara daring.",
        sentenceWithBlank = "____ 今天 线上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "上课。:shàngkè.", "今天:jīntiān", "线上:xiànshàng"),
        correctAnswer = "我们,上课。",
        audioToSpeak = "我们今天线上上课。"
    ),
    Exercise(
        id = "u76_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线上",
        targetPinyin = "xiànshàng",
        targetTranslation = "Daring / online",
        correctAnswer = "Daring / online",
        audioToSpeak = "线上",
        pictureOptions = listOf(
            PictureOption("u76_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u76_s2_p1_opt1_1", "Daring / online", "", R.drawable.art_log_question, true),
            PictureOption("u76_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u76_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线下",
        targetPinyin = "xiànxià",
        targetTranslation = "Luring / offline",
        correctAnswer = "Luring / offline",
        audioToSpeak = "线下",
        pictureOptions = listOf(
            PictureOption("u76_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u76_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u76_s2_p1_opt2_1", "Luring / offline", "", R.drawable.art_log_question, true),
            PictureOption("u76_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u76_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网购",
        targetPinyin = "wǎnggòu",
        targetTranslation = "Belanja daring",
        correctAnswer = "Belanja daring",
        audioToSpeak = "网购",
        pictureOptions = listOf(
            PictureOption("u76_s2_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u76_s2_p1_q3_pc1_opt2", "Belanja daring", "", R.drawable.art_yuan_currency, true),
            PictureOption("u76_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u76_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s2_p1_m3_1", "线上", "xiànshàng", "Daring / online"),
            MatchPairItem("u76_s2_p1_m3_2", "线下", "xiànxià", "Luring / offline"),
            MatchPairItem("u76_s2_p1_m3_3", "网购", "wǎnggòu", "Belanja daring")
        )
    ),

    Exercise(
        id = "u76_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daring / online",
        sentenceWithBlank = "线上 (________)",
        targetHanzi = "线上",
        targetPinyin = "xiànshàng",
        correctAnswer = "xianshang",
        keyboardKeys = listOf("x", "i", "a", "n", "s", "h", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "线上"
    ),

    Exercise(
        id = "u76_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luring / offline",
        sentenceWithBlank = "线下 (________)",
        targetHanzi = "线下",
        targetPinyin = "xiànxià",
        correctAnswer = "xianxia",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "线下"
    ),

    Exercise(
        id = "u76_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 喜欢 网购。",
        targetPinyin = "Māma xǐhuan wǎnggòu.",
        targetTranslation = "Ibu suka belanja daring.",
        correctAnswer = "Ibu suka belanja daring.",
        audioToSpeak = "妈妈喜欢网购。",
        options = listOf(
            "Ibu suka belanja daring.",
            "Toko ini memiliki kegiatan luring.",
            "Banyak anak muda suka belanja secara daring.",
            "Saya menerima sebuah pesan singkat."
        )
    ),

    Exercise(
        id = "u76_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 今天 线上 上课。",
        targetPinyin = "Wǒmen jīntiān xiànshàng shàngkè.",
        targetTranslation = "Hari ini kita belajar secara daring.",
        correctAnswer = "Hari ini kita belajar secara daring.",
        illustrationRes = 0,
        audioToSpeak = "我们今天线上上课。",
        options = listOf(
            "Hari ini kita belajar secara daring.",
            "Ini berita bagus!",
            "Silakan tulis informasi pribadimu.",
            "Dia mengirim pesan singkat kepada saya."
        )
    ),

    Exercise(
        id = "u76_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu suka belanja daring.",
        targetHanzi = "妈妈 喜欢 网购。",
        targetPinyin = "Māma xǐhuan wǎnggòu.",
        wordChips = listOf("妈妈:Māma", "网购。:wǎnggòu.", "喜欢:xǐhuan"),
        correctAnswer = "妈妈,喜欢,网购。",
        illustrationRes = 0,
        audioToSpeak = "妈妈喜欢网购。"
    ),

    Exercise(
        id = "u76_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini kita belajar secara daring.",
        targetHanzi = "我们 今天 线上 上课。",
        targetPinyin = "Wǒmen jīntiān xiànshàng shàngkè.",
        wordChips = listOf("今天:jīntiān", "我们:Wǒmen", "上课。:shàngkè.", "线上:xiànshàng"),
        correctAnswer = "我们,今天,线上,上课。",
        audioToSpeak = "我们今天线上上课。"
    )
)

val bab76Stage2Part2Exercises = listOf(
    Exercise(
        id = "u76_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线下",
        targetPinyin = "xiànxià",
        targetTranslation = "Luring / offline",
        correctAnswer = "Luring / offline",
        audioToSpeak = "线下",
        pictureOptions = listOf(
            PictureOption("u76_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u76_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u76_s2_p2_opt1_1", "Luring / offline", "", R.drawable.art_log_question, true),
            PictureOption("u76_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u76_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网购",
        targetPinyin = "wǎnggòu",
        targetTranslation = "Belanja daring",
        correctAnswer = "Belanja daring",
        audioToSpeak = "网购",
        pictureOptions = listOf(
            PictureOption("u76_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s2_p2_opt2_1", "Belanja daring", "", R.drawable.art_yuan_currency, true),
            PictureOption("u76_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u76_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u76_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "线上",
        targetPinyin = "xiànshàng",
        targetTranslation = "Daring / online",
        correctAnswer = "Daring / online",
        audioToSpeak = "线上",
        pictureOptions = listOf(
            PictureOption("u76_s2_p2_q3_pc1_opt3", "Daring / online", "", R.drawable.art_log_question, true),
            PictureOption("u76_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u76_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u76_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u76_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s2_p2_m3_1", "线上", "xiànshàng", "Daring / online"),
            MatchPairItem("u76_s2_p2_m3_2", "线下", "xiànxià", "Luring / offline"),
            MatchPairItem("u76_s2_p2_m3_3", "网购", "wǎnggòu", "Belanja daring")
        )
    ),

    Exercise(
        id = "u76_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luring / offline",
        sentenceWithBlank = "线下 (________)",
        targetHanzi = "线下",
        targetPinyin = "xiànxià",
        correctAnswer = "xianxia",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "线下"
    ),

    Exercise(
        id = "u76_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Belanja daring",
        sentenceWithBlank = "网购 (________)",
        targetHanzi = "网购",
        targetPinyin = "wǎnggòu",
        correctAnswer = "wanggou",
        keyboardKeys = listOf("w", "a", "n", "g", "o", "u", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "网购"
    ),

    Exercise(
        id = "u76_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 店 有 线下 活动。",
        targetPinyin = "Zhège diàn yǒu xiànxià huódòng.",
        targetTranslation = "Toko ini memiliki kegiatan luring.",
        correctAnswer = "Toko ini memiliki kegiatan luring.",
        audioToSpeak = "这个店有线下活动。",
        options = listOf(
            "Toko ini memiliki kegiatan luring.",
            "Banyak anak muda suka belanja secara daring.",
            "Saya menerima sebuah pesan singkat.",
            "Ini berita bagus!"
        )
    ),

    Exercise(
        id = "u76_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 年轻人 喜欢 线上 网购。",
        targetPinyin = "Hěnduō niánqīngrén xǐhuan xiànshàng wǎnggòu.",
        targetTranslation = "Banyak anak muda suka belanja secara daring.",
        correctAnswer = "Banyak anak muda suka belanja secara daring.",
        illustrationRes = 0,
        audioToSpeak = "很多年轻人喜欢线上网购。",
        options = listOf(
            "Banyak anak muda suka belanja secara daring.",
            "Silakan tulis informasi pribadimu.",
            "Dia mengirim pesan singkat kepada saya.",
            "Di sini tidak ada sinyal."
        )
    ),

    Exercise(
        id = "u76_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini memiliki kegiatan luring.",
        targetHanzi = "这个 店 有 线下 活动。",
        targetPinyin = "Zhège diàn yǒu xiànxià huódòng.",
        wordChips = listOf("店:diàn", "线下:xiànxià", "活动。:huódòng.", "这个:Zhège", "有:yǒu"),
        correctAnswer = "这个,店,有,线下,活动。",
        illustrationRes = 0,
        audioToSpeak = "这个店有线下活动。"
    ),

    Exercise(
        id = "u76_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak anak muda suka belanja secara daring.",
        targetHanzi = "很多 年轻人 喜欢 线上 网购。",
        targetPinyin = "Hěnduō niánqīngrén xǐhuan xiànshàng wǎnggòu.",
        wordChips = listOf("线上:xiànshàng", "网购。:wǎnggòu.", "喜欢:xǐhuan", "年轻人:niánqīngrén", "很多:Hěnduō"),
        correctAnswer = "很多,年轻人,喜欢,线上,网购。",
        audioToSpeak = "很多年轻人喜欢线上网购。"
    )
)
