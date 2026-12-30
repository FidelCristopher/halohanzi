package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage2Part1Exercises = listOf(
    Exercise(
        id = "u129_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹在学医学。",
        targetPinyin = "Mèimei zài xué yīxué.",
        targetTranslation = "Adik perempuan sedang belajar ilmu kedokteran.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "妹妹:Mèimei", "学:xué", "医学。:yīxué."),
        correctAnswer = "妹妹,在,学,医学。",
        audioToSpeak = "妹妹在学医学。"
    ),
    Exercise(
        id = "u129_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这药能治感冒。",
        targetPinyin = "Zhèyào néng zhì gǎnmào.",
        targetTranslation = "Obat ini bisa menyembuhkan flu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("感冒。:gǎnmào.", "治:zhì", "这药:Zhèyào", "能:néng"),
        correctAnswer = "这药,能,治,感冒。",
        audioToSpeak = "这药能治感冒。"
    ),
    Exercise(
        id = "u129_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹在学医学。",
        targetPinyin = "Mèimei zài xué yīxué.",
        targetTranslation = "Adik perempuan sedang belajar ilmu kedokteran.",
        sentenceWithBlank = "____ 在 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "医学。:yīxué.", "在:zài", "学:xué"),
        correctAnswer = "妹妹,医学。",
        audioToSpeak = "妹妹在学医学。"
    ),
    Exercise(
        id = "u129_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这药能治感冒。",
        targetPinyin = "Zhèyào néng zhì gǎnmào.",
        targetTranslation = "Obat ini bisa menyembuhkan flu.",
        sentenceWithBlank = "____ 能 治 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这药:Zhèyào", "感冒。:gǎnmào.", "治:zhì", "能:néng"),
        correctAnswer = "这药,感冒。",
        audioToSpeak = "这药能治感冒。"
    ),
    Exercise(
        id = "u129_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医疗",
        targetPinyin = "yīliáo",
        targetTranslation = "perawatan medis",
        correctAnswer = "perawatan medis",
        audioToSpeak = "医疗",
        pictureOptions = listOf(
            PictureOption("u129_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s2_p1_opt1_1", "perawatan medis", "", R.drawable.art_person_dokter, true),
            PictureOption("u129_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u129_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医学",
        targetPinyin = "yīxué",
        targetTranslation = "ilmu kedokteran",
        correctAnswer = "ilmu kedokteran",
        audioToSpeak = "医学",
        pictureOptions = listOf(
            PictureOption("u129_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u129_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u129_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u129_s2_p1_opt2_1", "ilmu kedokteran", "", R.drawable.art_person_dokter, true)
        )
    ),

    Exercise(
        id = "u129_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治",
        targetPinyin = "zhì",
        targetTranslation = "mengobati, menyembuhkan",
        correctAnswer = "mengobati, menyembuhkan",
        audioToSpeak = "治",
        pictureOptions = listOf(
            PictureOption("u129_s2_p1_q3_pc1_opt2", "mengobati, menyembuhkan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u129_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u129_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u129_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u129_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s2_p1_m3_1", "医疗", "yīliáo", "perawatan medis"),
            MatchPairItem("u129_s2_p1_m3_2", "医学", "yīxué", "ilmu kedokteran"),
            MatchPairItem("u129_s2_p1_m3_3", "治", "zhì", "mengobati, menyembuhkan")
        )
    ),

    Exercise(
        id = "u129_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perawatan medis",
        sentenceWithBlank = "医疗 (________)",
        targetHanzi = "医疗",
        targetPinyin = "yīliáo",
        correctAnswer = "yiliao",
        keyboardKeys = listOf("y", "i", "l", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "医疗"
    ),

    Exercise(
        id = "u129_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ilmu kedokteran",
        sentenceWithBlank = "医学 (________)",
        targetHanzi = "医学",
        targetPinyin = "yīxué",
        correctAnswer = "yixue",
        keyboardKeys = listOf("y", "i", "x", "u", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "医学"
    ),

    Exercise(
        id = "u129_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 在 学 医学。",
        targetPinyin = "Mèimei zài xué yīxué.",
        targetTranslation = "Adik perempuan sedang belajar ilmu kedokteran.",
        correctAnswer = "Adik perempuan sedang belajar ilmu kedokteran.",
        audioToSpeak = "妹妹在学医学。",
        options = listOf(
            "Adik perempuan sedang belajar ilmu kedokteran.",
            "Fasilitas medis rumah sakit ini sangat baik.",
            "Dokter dengan cepat menyembuhkan batuk saya.",
            "Harap simpan obat-obatan dengan baik."
        )
    ),

    Exercise(
        id = "u129_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这药 能 治 感冒。",
        targetPinyin = "Zhèyào néng zhì gǎnmào.",
        targetTranslation = "Obat ini bisa menyembuhkan flu.",
        correctAnswer = "Obat ini bisa menyembuhkan flu.",
        illustrationRes = 0,
        audioToSpeak = "这药能治感冒。",
        options = listOf(
            "Obat ini bisa menyembuhkan flu.",
            "Buah mengandung banyak vitamin.",
            "Obat ini mengandung sedikit kandungan alkohol.",
            "Saat membeli obat harus melihat tanggal produksi dengan jelas."
        )
    ),

    Exercise(
        id = "u129_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan sedang belajar ilmu kedokteran.",
        targetHanzi = "妹妹 在 学 医学。",
        targetPinyin = "Mèimei zài xué yīxué.",
        wordChips = listOf("在:zài", "妹妹:Mèimei", "学:xué", "医学。:yīxué."),
        correctAnswer = "妹妹,在,学,医学。",
        illustrationRes = 0,
        audioToSpeak = "妹妹在学医学。"
    ),

    Exercise(
        id = "u129_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Obat ini bisa menyembuhkan flu.",
        targetHanzi = "这药 能 治 感冒。",
        targetPinyin = "Zhèyào néng zhì gǎnmào.",
        wordChips = listOf("感冒。:gǎnmào.", "治:zhì", "这药:Zhèyào", "能:néng"),
        correctAnswer = "这药,能,治,感冒。",
        audioToSpeak = "这药能治感冒。"
    )
)

val bab129Stage2Part2Exercises = listOf(
    Exercise(
        id = "u129_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医学",
        targetPinyin = "yīxué",
        targetTranslation = "ilmu kedokteran",
        correctAnswer = "ilmu kedokteran",
        audioToSpeak = "医学",
        pictureOptions = listOf(
            PictureOption("u129_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u129_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u129_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u129_s2_p2_opt1_1", "ilmu kedokteran", "", R.drawable.art_person_dokter, true)
        )
    ),

    Exercise(
        id = "u129_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治",
        targetPinyin = "zhì",
        targetTranslation = "mengobati, menyembuhkan",
        correctAnswer = "mengobati, menyembuhkan",
        audioToSpeak = "治",
        pictureOptions = listOf(
            PictureOption("u129_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u129_s2_p2_opt2_1", "mengobati, menyembuhkan", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u129_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u129_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u129_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医疗",
        targetPinyin = "yīliáo",
        targetTranslation = "perawatan medis",
        correctAnswer = "perawatan medis",
        audioToSpeak = "医疗",
        pictureOptions = listOf(
            PictureOption("u129_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s2_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u129_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s2_p2_q3_pc1_opt3", "perawatan medis", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u129_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s2_p2_m3_1", "医疗", "yīliáo", "perawatan medis"),
            MatchPairItem("u129_s2_p2_m3_2", "医学", "yīxué", "ilmu kedokteran"),
            MatchPairItem("u129_s2_p2_m3_3", "治", "zhì", "mengobati, menyembuhkan")
        )
    ),

    Exercise(
        id = "u129_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ilmu kedokteran",
        sentenceWithBlank = "医学 (________)",
        targetHanzi = "医学",
        targetPinyin = "yīxué",
        correctAnswer = "yixue",
        keyboardKeys = listOf("y", "i", "x", "u", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "医学"
    ),

    Exercise(
        id = "u129_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobati, menyembuhkan",
        sentenceWithBlank = "治 (________)",
        targetHanzi = "治",
        targetPinyin = "zhì",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "治"
    ),

    Exercise(
        id = "u129_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 医院的 医疗 条件 很 好。",
        targetPinyin = "Zhèjiā yīyuànde yīliáo tiáojiàn hěn hǎo.",
        targetTranslation = "Fasilitas medis rumah sakit ini sangat baik.",
        correctAnswer = "Fasilitas medis rumah sakit ini sangat baik.",
        audioToSpeak = "这家医院的医疗条件很好。",
        options = listOf(
            "Fasilitas medis rumah sakit ini sangat baik.",
            "Dokter dengan cepat menyembuhkan batuk saya.",
            "Harap simpan obat-obatan dengan baik.",
            "Buah mengandung banyak vitamin."
        )
    ),

    Exercise(
        id = "u129_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 很快 就治 好了 我的 咳嗽。",
        targetPinyin = "Yīshēng hěnkuài jiùzhì hǎole wǒde késou.",
        targetTranslation = "Dokter dengan cepat menyembuhkan batuk saya.",
        correctAnswer = "Dokter dengan cepat menyembuhkan batuk saya.",
        illustrationRes = 0,
        audioToSpeak = "医生很快就治好了我的咳嗽。",
        options = listOf(
            "Dokter dengan cepat menyembuhkan batuk saya.",
            "Obat ini mengandung sedikit kandungan alkohol.",
            "Saat membeli obat harus melihat tanggal produksi dengan jelas.",
            "Operasinya sangat berhasil."
        )
    ),

    Exercise(
        id = "u129_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fasilitas medis rumah sakit ini sangat baik.",
        targetHanzi = "这家 医院的 医疗 条件 很 好。",
        targetPinyin = "Zhèjiā yīyuànde yīliáo tiáojiàn hěn hǎo.",
        wordChips = listOf("这家:Zhèjiā", "条件:tiáojiàn", "很:hěn", "好。:hǎo.", "医疗:yīliáo", "医院的:yīyuànde"),
        correctAnswer = "这家,医院的,医疗,条件,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这家医院的医疗条件很好。"
    ),

    Exercise(
        id = "u129_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter dengan cepat menyembuhkan batuk saya.",
        targetHanzi = "医生 很快 就治 好了 我的 咳嗽。",
        targetPinyin = "Yīshēng hěnkuài jiùzhì hǎole wǒde késou.",
        wordChips = listOf("咳嗽。:késou.", "就治:jiùzhì", "医生:Yīshēng", "我的:wǒde", "好了:hǎole", "很快:hěnkuài"),
        correctAnswer = "医生,很快,就治,好了,我的,咳嗽。",
        audioToSpeak = "医生很快就治好了我的咳嗽。"
    )
)
