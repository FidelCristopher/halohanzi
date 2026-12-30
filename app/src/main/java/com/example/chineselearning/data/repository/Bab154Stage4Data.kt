package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage4Part1Exercises = listOf(
    Exercise(
        id = "u154_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她表现非常出色。",
        targetPinyin = "Tā biǎoxiàn fēicháng chūsè.",
        targetTranslation = "Penampilannya sangat luar biasa.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("表现:biǎoxiàn", "非常:fēicháng", "出色。:chūsè.", "她:Tā"),
        correctAnswer = "她,表现,非常,出色。",
        audioToSpeak = "她表现非常出色。"
    ),
    Exercise(
        id = "u154_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他打破了世界纪录。",
        targetPinyin = "Tā dǎpò le shìjiè jìlù.",
        targetTranslation = "Dia memecahkan rekor dunia.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("纪录。:jìlù.", "他:Tā", "了:le", "世界:shìjiè", "打破:dǎpò"),
        correctAnswer = "他,打破,了,世界,纪录。",
        audioToSpeak = "他打破了世界纪录。"
    ),
    Exercise(
        id = "u154_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她表现非常出色。",
        targetPinyin = "Tā biǎoxiàn fēicháng chūsè.",
        targetTranslation = "Penampilannya sangat luar biasa.",
        sentenceWithBlank = "____ 表现 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "出色。:chūsè.", "表现:biǎoxiàn", "非常:fēicháng"),
        correctAnswer = "她,出色。",
        audioToSpeak = "她表现非常出色。"
    ),
    Exercise(
        id = "u154_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他打破了世界纪录。",
        targetPinyin = "Tā dǎpò le shìjiè jìlù.",
        targetTranslation = "Dia memecahkan rekor dunia.",
        sentenceWithBlank = "____ 打破 了 世界 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "纪录。:jìlù.", "了:le", "世界:shìjiè"),
        correctAnswer = "他,纪录。",
        audioToSpeak = "他打破了世界纪录。"
    ),
    Exercise(
        id = "u154_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出色",
        targetPinyin = "chūsè",
        targetTranslation = "Luar biasa / unggul",
        correctAnswer = "Luar biasa / unggul",
        audioToSpeak = "出色",
        pictureOptions = listOf(
            PictureOption("u154_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u154_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u154_s4_p1_opt1_1", "Luar biasa / unggul", "", R.drawable.art_pos_out, true),
            PictureOption("u154_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u154_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优良",
        targetPinyin = "yōuliáng",
        targetTranslation = "Sangat baik / unggul",
        correctAnswer = "Sangat baik / unggul",
        audioToSpeak = "优良",
        pictureOptions = listOf(
            PictureOption("u154_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u154_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u154_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u154_s4_p1_opt2_1", "Sangat baik / unggul", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u154_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪录",
        targetPinyin = "jìlù",
        targetTranslation = "Rekor prestasi",
        correctAnswer = "Rekor prestasi",
        audioToSpeak = "纪录",
        pictureOptions = listOf(
            PictureOption("u154_s4_p1_q3_pc1_opt3", "Rekor prestasi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u154_s4_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u154_s4_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u154_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s4_p1_m3_1", "出色", "chūsè", "Luar biasa / unggul"),
            MatchPairItem("u154_s4_p1_m3_2", "优良", "yōuliáng", "Sangat baik / unggul"),
            MatchPairItem("u154_s4_p1_m3_3", "纪录", "jìlù", "Rekor prestasi")
        )
    ),

    Exercise(
        id = "u154_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Luar biasa / unggul",
        sentenceWithBlank = "出色 (________)",
        targetHanzi = "出色",
        targetPinyin = "chūsè",
        correctAnswer = "chuse",
        keyboardKeys = listOf("c", "h", "u", "s", "e", "a", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "出色"
    ),

    Exercise(
        id = "u154_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat baik / unggul",
        sentenceWithBlank = "优良 (________)",
        targetHanzi = "优良",
        targetPinyin = "yōuliáng",
        correctAnswer = "youliang",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "a", "n", "g", "e", "h", "s", "t"),
        audioToSpeak = "优良"
    ),

    Exercise(
        id = "u154_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 表现 非常 出色。",
        targetPinyin = "Tā biǎoxiàn fēicháng chūsè.",
        targetTranslation = "Penampilannya sangat luar biasa.",
        correctAnswer = "Penampilannya sangat luar biasa.",
        audioToSpeak = "她表现非常出色。",
        options = listOf(
            "Penampilannya sangat luar biasa.",
            "Restoran ini super enak.",
            "Aplikasi ponsel semalam otomatis naik tingkat.",
            "Saya super menantikan film ini."
        )
    ),

    Exercise(
        id = "u154_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 打破 了 世界 纪录。",
        targetPinyin = "Tā dǎpò le shìjiè jìlù.",
        targetTranslation = "Dia memecahkan rekor dunia.",
        correctAnswer = "Dia memecahkan rekor dunia.",
        illustrationRes = 0,
        audioToSpeak = "他打破了世界纪录。",
        options = listOf(
            "Dia memecahkan rekor dunia.",
            "Dia adalah seorang atlet yang unggul.",
            "Saya sudah mendapat sertifikat kelulusan.",
            "Tiga tambah dua sama dengan lima."
        )
    ),

    Exercise(
        id = "u154_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penampilannya sangat luar biasa.",
        targetHanzi = "她 表现 非常 出色。",
        targetPinyin = "Tā biǎoxiàn fēicháng chūsè.",
        wordChips = listOf("表现:biǎoxiàn", "非常:fēicháng", "出色。:chūsè.", "她:Tā"),
        correctAnswer = "她,表现,非常,出色。",
        illustrationRes = 0,
        audioToSpeak = "她表现非常出色。"
    ),

    Exercise(
        id = "u154_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memecahkan rekor dunia.",
        targetHanzi = "他 打破 了 世界 纪录。",
        targetPinyin = "Tā dǎpò le shìjiè jìlù.",
        wordChips = listOf("纪录。:jìlù.", "他:Tā", "了:le", "世界:shìjiè", "打破:dǎpò"),
        correctAnswer = "他,打破,了,世界,纪录。",
        audioToSpeak = "他打破了世界纪录。"
    )
)

val bab154Stage4Part2Exercises = listOf(
    Exercise(
        id = "u154_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优良",
        targetPinyin = "yōuliáng",
        targetTranslation = "Sangat baik / unggul",
        correctAnswer = "Sangat baik / unggul",
        audioToSpeak = "优良",
        pictureOptions = listOf(
            PictureOption("u154_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s4_p2_opt1_1", "Sangat baik / unggul", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u154_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪录",
        targetPinyin = "jìlù",
        targetTranslation = "Rekor prestasi",
        correctAnswer = "Rekor prestasi",
        audioToSpeak = "纪录",
        pictureOptions = listOf(
            PictureOption("u154_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u154_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s4_p2_opt2_1", "Rekor prestasi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u154_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u154_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出色",
        targetPinyin = "chūsè",
        targetTranslation = "Luar biasa / unggul",
        correctAnswer = "Luar biasa / unggul",
        audioToSpeak = "出色",
        pictureOptions = listOf(
            PictureOption("u154_s4_p2_q3_pc1_opt2", "Luar biasa / unggul", "", R.drawable.art_pos_out, true),
            PictureOption("u154_s4_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u154_s4_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u154_s4_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u154_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s4_p2_m3_1", "出色", "chūsè", "Luar biasa / unggul"),
            MatchPairItem("u154_s4_p2_m3_2", "优良", "yōuliáng", "Sangat baik / unggul"),
            MatchPairItem("u154_s4_p2_m3_3", "纪录", "jìlù", "Rekor prestasi")
        )
    ),

    Exercise(
        id = "u154_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat baik / unggul",
        sentenceWithBlank = "优良 (________)",
        targetHanzi = "优良",
        targetPinyin = "yōuliáng",
        correctAnswer = "youliang",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "a", "n", "g", "e", "h", "s", "t"),
        audioToSpeak = "优良"
    ),

    Exercise(
        id = "u154_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rekor prestasi",
        sentenceWithBlank = "纪录 (________)",
        targetHanzi = "纪录",
        targetPinyin = "jìlù",
        correctAnswer = "jilu",
        keyboardKeys = listOf("j", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "纪录"
    ),

    Exercise(
        id = "u154_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 工厂 的 产品 质量 优良。",
        targetPinyin = "Zhèjiā gōngchǎng de chǎnpǐn zhìliàng yōuliáng.",
        targetTranslation = "Kualitas produk pabrik ini sangat baik.",
        correctAnswer = "Kualitas produk pabrik ini sangat baik.",
        audioToSpeak = "这家工厂的产品质量优良。",
        options = listOf(
            "Kualitas produk pabrik ini sangat baik.",
            "Aplikasi ponsel semalam otomatis naik tingkat.",
            "Saya super menantikan film ini.",
            "Penampilannya sangat luar biasa."
        )
    ),

    Exercise(
        id = "u154_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 一位 出色 的 运动员。",
        targetPinyin = "Tā shì yíwèi chūsè de yùndòngyuán.",
        targetTranslation = "Dia adalah seorang atlet yang unggul.",
        correctAnswer = "Dia adalah seorang atlet yang unggul.",
        illustrationRes = 0,
        audioToSpeak = "他是一位出色的运动员。",
        options = listOf(
            "Dia adalah seorang atlet yang unggul.",
            "Saya sudah mendapat sertifikat kelulusan.",
            "Tiga tambah dua sama dengan lima.",
            "Saranmu sangat bernilai untuk dijadikan rujukan."
        )
    ),

    Exercise(
        id = "u154_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kualitas produk pabrik ini sangat baik.",
        targetHanzi = "这家 工厂 的 产品 质量 优良。",
        targetPinyin = "Zhèjiā gōngchǎng de chǎnpǐn zhìliàng yōuliáng.",
        wordChips = listOf("这家:Zhèjiā", "的:de", "工厂:gōngchǎng", "质量:zhìliàng", "产品:chǎnpǐn", "优良。:yōuliáng."),
        correctAnswer = "这家,工厂,的,产品,质量,优良。",
        illustrationRes = 0,
        audioToSpeak = "这家工厂的产品质量优良。"
    ),

    Exercise(
        id = "u154_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah seorang atlet yang unggul.",
        targetHanzi = "他 是 一位 出色 的 运动员。",
        targetPinyin = "Tā shì yíwèi chūsè de yùndòngyuán.",
        wordChips = listOf("运动员。:yùndòngyuán.", "是:shì", "一位:yíwèi", "的:de", "他:Tā", "出色:chūsè"),
        correctAnswer = "他,是,一位,出色,的,运动员。",
        audioToSpeak = "他是一位出色的运动员。"
    )
)
