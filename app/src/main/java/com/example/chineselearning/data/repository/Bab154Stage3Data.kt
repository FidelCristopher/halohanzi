package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage3Part1Exercises = listOf(
    Exercise(
        id = "u154_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他考过了五级。",
        targetPinyin = "Tā kǎoguò le wǔ jí.",
        targetTranslation = "Dia sudah lulus tingkat lima.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "考过:kǎoguò", "级。:jí.", "五:wǔ", "他:Tā"),
        correctAnswer = "他,考过,了,五,级。",
        audioToSpeak = "他考过了五级。"
    ),
    Exercise(
        id = "u154_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店超级好吃。",
        targetPinyin = "Zhèjiā diàn chāojí hǎochī.",
        targetTranslation = "Restoran ini super enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("超级:chāojí", "好吃。:hǎochī.", "这家:Zhèjiā", "店:diàn"),
        correctAnswer = "这家,店,超级,好吃。",
        audioToSpeak = "这家店超级好吃。"
    ),
    Exercise(
        id = "u154_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他考过了五级。",
        targetPinyin = "Tā kǎoguò le wǔ jí.",
        targetTranslation = "Dia sudah lulus tingkat lima.",
        sentenceWithBlank = "____ 考过 了 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "级。:jí.", "了:le", "考过:kǎoguò"),
        correctAnswer = "他,级。",
        audioToSpeak = "他考过了五级。"
    ),
    Exercise(
        id = "u154_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店超级好吃。",
        targetPinyin = "Zhèjiā diàn chāojí hǎochī.",
        targetTranslation = "Restoran ini super enak.",
        sentenceWithBlank = "____ 店 超级 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "好吃。:hǎochī.", "超级:chāojí", "店:diàn"),
        correctAnswer = "这家,好吃。",
        audioToSpeak = "这家店超级好吃。"
    ),
    Exercise(
        id = "u154_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "级",
        targetPinyin = "jí",
        targetTranslation = "Tingkat / level",
        correctAnswer = "Tingkat / level",
        audioToSpeak = "级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u154_s3_p1_opt1_1", "Tingkat / level", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u154_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升级",
        targetPinyin = "shēngjí",
        targetTranslation = "Naik tingkat / upgrade",
        correctAnswer = "Naik tingkat / upgrade",
        audioToSpeak = "升级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u154_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u154_s3_p1_opt2_1", "Naik tingkat / upgrade", "", R.drawable.art_pos_up, true),
            PictureOption("u154_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u154_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超级",
        targetPinyin = "chāojí",
        targetTranslation = "Super / sangat",
        correctAnswer = "Super / sangat",
        audioToSpeak = "超级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s3_p1_q3_pc1_opt1", "Super / sangat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u154_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s3_p1_m3_1", "级", "jí", "Tingkat / level"),
            MatchPairItem("u154_s3_p1_m3_2", "升级", "shēngjí", "Naik tingkat / upgrade"),
            MatchPairItem("u154_s3_p1_m3_3", "超级", "chāojí", "Super / sangat")
        )
    ),

    Exercise(
        id = "u154_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tingkat / level",
        sentenceWithBlank = "级 (________)",
        targetHanzi = "级",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "级"
    ),

    Exercise(
        id = "u154_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik tingkat / upgrade",
        sentenceWithBlank = "升级 (________)",
        targetHanzi = "升级",
        targetPinyin = "shēngjí",
        correctAnswer = "shengji",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "j", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "升级"
    ),

    Exercise(
        id = "u154_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 考过 了 五 级。",
        targetPinyin = "Tā kǎoguò le wǔ jí.",
        targetTranslation = "Dia sudah lulus tingkat lima.",
        correctAnswer = "Dia sudah lulus tingkat lima.",
        audioToSpeak = "他考过了五级。",
        options = listOf(
            "Dia sudah lulus tingkat lima.",
            "Semester depan saya mau daftar kelas lanjutan.",
            "Restoran ini super enak.",
            "Aplikasi ponsel semalam otomatis naik tingkat."
        )
    ),

    Exercise(
        id = "u154_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 超级 好吃。",
        targetPinyin = "Zhèjiā diàn chāojí hǎochī.",
        targetTranslation = "Restoran ini super enak.",
        correctAnswer = "Restoran ini super enak.",
        illustrationRes = 0,
        audioToSpeak = "这家店超级好吃。",
        options = listOf(
            "Restoran ini super enak.",
            "Penampilannya sangat luar biasa.",
            "Dia memecahkan rekor dunia.",
            "Kualitas produk pabrik ini sangat baik."
        )
    ),

    Exercise(
        id = "u154_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah lulus tingkat lima.",
        targetHanzi = "他 考过 了 五 级。",
        targetPinyin = "Tā kǎoguò le wǔ jí.",
        wordChips = listOf("了:le", "考过:kǎoguò", "级。:jí.", "五:wǔ", "他:Tā"),
        correctAnswer = "他,考过,了,五,级。",
        illustrationRes = 0,
        audioToSpeak = "他考过了五级。"
    ),

    Exercise(
        id = "u154_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran ini super enak.",
        targetHanzi = "这家 店 超级 好吃。",
        targetPinyin = "Zhèjiā diàn chāojí hǎochī.",
        wordChips = listOf("超级:chāojí", "好吃。:hǎochī.", "这家:Zhèjiā", "店:diàn"),
        correctAnswer = "这家,店,超级,好吃。",
        audioToSpeak = "这家店超级好吃。"
    )
)

val bab154Stage3Part2Exercises = listOf(
    Exercise(
        id = "u154_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升级",
        targetPinyin = "shēngjí",
        targetTranslation = "Naik tingkat / upgrade",
        correctAnswer = "Naik tingkat / upgrade",
        audioToSpeak = "升级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u154_s3_p2_opt1_1", "Naik tingkat / upgrade", "", R.drawable.art_pos_up, true),
            PictureOption("u154_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u154_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u154_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超级",
        targetPinyin = "chāojí",
        targetTranslation = "Super / sangat",
        correctAnswer = "Super / sangat",
        audioToSpeak = "超级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p2_opt2_1", "Super / sangat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u154_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "级",
        targetPinyin = "jí",
        targetTranslation = "Tingkat / level",
        correctAnswer = "Tingkat / level",
        audioToSpeak = "级",
        pictureOptions = listOf(
            PictureOption("u154_s3_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u154_s3_p2_q3_pc1_opt1", "Tingkat / level", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u154_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s3_p2_m3_1", "级", "jí", "Tingkat / level"),
            MatchPairItem("u154_s3_p2_m3_2", "升级", "shēngjí", "Naik tingkat / upgrade"),
            MatchPairItem("u154_s3_p2_m3_3", "超级", "chāojí", "Super / sangat")
        )
    ),

    Exercise(
        id = "u154_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Naik tingkat / upgrade",
        sentenceWithBlank = "升级 (________)",
        targetHanzi = "升级",
        targetPinyin = "shēngjí",
        correctAnswer = "shengji",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "j", "i", "a", "o", "u", "t", "l"),
        audioToSpeak = "升级"
    ),

    Exercise(
        id = "u154_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Super / sangat",
        sentenceWithBlank = "超级 (________)",
        targetHanzi = "超级",
        targetPinyin = "chāojí",
        correctAnswer = "chaoji",
        keyboardKeys = listOf("c", "h", "a", "o", "j", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "超级"
    ),

    Exercise(
        id = "u154_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 软件 昨晚 自动 升级 了。",
        targetPinyin = "Shǒujī ruǎnjiàn zuówǎn zìdòng shēngjí le.",
        targetTranslation = "Aplikasi ponsel semalam otomatis naik tingkat.",
        correctAnswer = "Aplikasi ponsel semalam otomatis naik tingkat.",
        audioToSpeak = "手机软件昨晚自动升级了。",
        options = listOf(
            "Aplikasi ponsel semalam otomatis naik tingkat.",
            "Dia sudah lulus tingkat lima.",
            "Restoran ini super enak.",
            "Saya super menantikan film ini."
        )
    ),

    Exercise(
        id = "u154_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 对 这场 电影 超级 期待。",
        targetPinyin = "Wǒ duì zhèchǎng diànyǐng chāojí qīdài.",
        targetTranslation = "Saya super menantikan film ini.",
        correctAnswer = "Saya super menantikan film ini.",
        illustrationRes = 0,
        audioToSpeak = "我对这场电影超级期待。",
        options = listOf(
            "Saya super menantikan film ini.",
            "Dia memecahkan rekor dunia.",
            "Kualitas produk pabrik ini sangat baik.",
            "Dia adalah seorang atlet yang unggul."
        )
    ),

    Exercise(
        id = "u154_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aplikasi ponsel semalam otomatis naik tingkat.",
        targetHanzi = "手机 软件 昨晚 自动 升级 了。",
        targetPinyin = "Shǒujī ruǎnjiàn zuówǎn zìdòng shēngjí le.",
        wordChips = listOf("了。:le.", "升级:shēngjí", "自动:zìdòng", "软件:ruǎnjiàn", "手机:Shǒujī", "昨晚:zuówǎn"),
        correctAnswer = "手机,软件,昨晚,自动,升级,了。",
        illustrationRes = 0,
        audioToSpeak = "手机软件昨晚自动升级了。"
    ),

    Exercise(
        id = "u154_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya super menantikan film ini.",
        targetHanzi = "我 对 这场 电影 超级 期待。",
        targetPinyin = "Wǒ duì zhèchǎng diànyǐng chāojí qīdài.",
        wordChips = listOf("我:Wǒ", "超级:chāojí", "对:duì", "电影:diànyǐng", "期待。:qīdài.", "这场:zhèchǎng"),
        correctAnswer = "我,对,这场,电影,超级,期待。",
        audioToSpeak = "我对这场电影超级期待。"
    )
)
