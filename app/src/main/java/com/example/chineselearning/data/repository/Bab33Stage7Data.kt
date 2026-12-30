package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 7: Sikat Gigi & Mandi
 * Kosakata: 牙刷 (yáshuā), 洗澡 (xǐzǎo)
 */

val bab33Stage7Part1Exercises = listOf(
    Exercise(
        id = "u33_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "旅游要自带牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("自带:zìdài", "要:yào", "牙刷:yáshuā", "旅游:Lǚyóu"),
        correctAnswer = "旅游,要,自带,牙刷",
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "运动后洗澡很舒服",
        targetPinyin = "Yùndòng hòu xǐzǎo hěn shūfu",
        targetTranslation = "Mandi setelah olahraga terasa sangat segar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "运动:Yùndòng", "后:hòu", "舒服:shūfu", "洗澡:xǐzǎo"),
        correctAnswer = "运动,后,洗澡,很,舒服",
        audioToSpeak = "运动后洗澡很舒服。"
    ),
    Exercise(
        id = "u33_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "旅游要自带牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        sentenceWithBlank = "____ 要 自带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("旅游:Lǚyóu", "牙刷:yáshuā", "自带:zìdài", "要:yào"),
        correctAnswer = "旅游,牙刷",
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "运动后洗澡很舒服",
        targetPinyin = "Yùndòng hòu xǐzǎo hěn shūfu",
        targetTranslation = "Mandi setelah olahraga terasa sangat segar.",
        sentenceWithBlank = "____ 后 洗澡 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("运动:Yùndòng", "舒服:shūfu", "很:hěn", "后:hòu"),
        correctAnswer = "运动,舒服",
        audioToSpeak = "运动后洗澡很舒服。"
    ),
    Exercise(
        id = "u33_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        targetTranslation = "sikat gigi",
        correctAnswer = "sikat gigi",
        audioToSpeak = "牙刷",
        pictureOptions = listOf(
            PictureOption("u33_s7_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u33_s7_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u33_s7_p1_p1_1", "sikat gigi", "", R.drawable.art_body_mouth, true),
            PictureOption("u33_s7_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u33_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        targetTranslation = "mandi",
        correctAnswer = "mandi",
        audioToSpeak = "洗澡",
        pictureOptions = listOf(
            PictureOption("u33_s7_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u33_s7_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u33_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u33_s7_p1_p2_1", "mandi", "", R.drawable.art_clean_bath, true)
        )
    ),
    Exercise(
        id = "u33_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s7_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u33_s7_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u33_s7_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u33_s7_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, true)
        )
    ),
    Exercise(
        id = "u33_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s7_p1_q3_pc2_opt2", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s7_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u33_s7_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u33_s7_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u33_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s7_p1_q3_1", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u33_s7_p1_q3_2", "洗澡", "xǐzǎo", "mandi"),
            MatchPairItem("u33_s7_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s7_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikat gigi",
        sentenceWithBlank = "牙刷 (________)",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        correctAnswer = "yashua",
        keyboardKeys = listOf("y", "a", "s", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "牙刷"
    ),
    Exercise(
        id = "u33_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandi",
        sentenceWithBlank = "洗澡 (________)",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        correctAnswer = "xizao",
        keyboardKeys = listOf("x", "i", "z", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "洗澡"
    ),
    Exercise(
        id = "u33_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "旅游 要 自带 牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        options = listOf(
            "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 后 洗澡 很 舒服",
        targetPinyin = "Yùndòng hòu xǐzǎo hěn shūfu",
        targetTranslation = "Mandi setelah olahraga terasa sangat segar.",
        options = listOf(
            "Mandi setelah olahraga terasa sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mandi setelah olahraga terasa sangat segar.",
        audioToSpeak = "运动后洗澡很舒服。"
    ),
    Exercise(
        id = "u33_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "旅游 要 自带 牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        sentenceWithBlank = "Saat berwisata sebaiknya bawa ________ sendiri.",
        options = listOf("sikat gigi", "baju atasan", "kemeja", "mantel panjang"),
        correctAnswer = "sikat gigi",
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berwisata sebaiknya bawa sikat gigi sendiri.",
        targetHanzi = "旅游 要 自带 牙刷",
        targetPinyin = "Lǚyóu yào zìdài yáshuā",
        wordChips = listOf("自带:zìdài", "要:yào", "牙刷:yáshuā", "旅游:Lǚyóu"),
        correctAnswer = "旅游,要,自带,牙刷",
        illustrationRes = 0,
        audioToSpeak = "旅游要自带牙刷。"
    ),
    Exercise(
        id = "u33_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mandi setelah olahraga terasa sangat segar.",
        targetHanzi = "运动 后 洗澡 很 舒服",
        targetPinyin = "Yùndòng hòu xǐzǎo hěn shūfu",
        wordChips = listOf("很:hěn", "运动:Yùndòng", "后:hòu", "舒服:shūfu", "洗澡:xǐzǎo"),
        correctAnswer = "运动,后,洗澡,很,舒服",
        audioToSpeak = "运动后洗澡很舒服。"
    )
)

val bab33Stage7Part2Exercises = listOf(
    Exercise(
        id = "u33_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        targetTranslation = "sikat gigi",
        correctAnswer = "sikat gigi",
        audioToSpeak = "牙刷",
        pictureOptions = listOf(
            PictureOption("u33_s7_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u33_s7_p2_p1_1", "sikat gigi", "", R.drawable.art_body_mouth, true),
            PictureOption("u33_s7_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u33_s7_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u33_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        targetTranslation = "mandi",
        correctAnswer = "mandi",
        audioToSpeak = "洗澡",
        pictureOptions = listOf(
            PictureOption("u33_s7_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u33_s7_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u33_s7_p2_p2_1", "mandi", "", R.drawable.art_clean_bath, true),
            PictureOption("u33_s7_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u33_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s7_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s7_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u33_s7_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u33_s7_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u33_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s7_p2_q3_pc2_opt3", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s7_p2_q3_pc2_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s7_p2_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u33_s7_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u33_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s7_p2_q3_1", "牙刷", "yáshuā", "sikat gigi"),
            MatchPairItem("u33_s7_p2_q3_2", "洗澡", "xǐzǎo", "mandi"),
            MatchPairItem("u33_s7_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s7_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sikat gigi",
        sentenceWithBlank = "牙刷 (________)",
        targetHanzi = "牙刷",
        targetPinyin = "yáshuā",
        correctAnswer = "yashua",
        keyboardKeys = listOf("y", "a", "s", "h", "u", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "牙刷"
    ),
    Exercise(
        id = "u33_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mandi",
        sentenceWithBlank = "洗澡 (________)",
        targetHanzi = "洗澡",
        targetPinyin = "xǐzǎo",
        correctAnswer = "xizao",
        keyboardKeys = listOf("x", "i", "z", "a", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "洗澡"
    ),
    Exercise(
        id = "u33_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生建议 每三 个月 换一 把新 牙刷",
        targetPinyin = "Yīshēngjiànyì měisān gèyuè huànyì bǎxīn yáshuā",
        targetTranslation = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        options = listOf(
            "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        audioToSpeak = "医生建议每三个月换一把新牙刷。"
    ),
    Exercise(
        id = "u33_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "忙了一天 回家 洗个 热水澡 特别 解乏",
        targetPinyin = "Mángleyìtiān huíjiā xǐgè rèshuǐzǎo tèbié jiěfá",
        targetTranslation = "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
        options = listOf(
            "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
        audioToSpeak = "忙了一天回家洗个热水澡特别解乏。"
    ),
    Exercise(
        id = "u33_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医生建议 每三 个月 换一 把新 牙刷",
        targetPinyin = "Yīshēngjiànyì měisān gèyuè huànyì bǎxīn yáshuā",
        targetTranslation = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        sentenceWithBlank = "Dokter menyarankan mengganti ________ baru setiap tiga bulan.",
        options = listOf("kemeja", "sikat gigi", "baju atasan", "mantel panjang"),
        correctAnswer = "sikat gigi",
        audioToSpeak = "医生建议每三个月换一把新牙刷。"
    ),
    Exercise(
        id = "u33_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter menyarankan mengganti sikat gigi baru setiap tiga bulan.",
        targetHanzi = "医生建议 每三 个月 换一 把新 牙刷",
        targetPinyin = "Yīshēngjiànyì měisān gèyuè huànyì bǎxīn yáshuā",
        wordChips = listOf("医生建议:Yīshēngjiànyì", "换一:huànyì", "牙刷:yáshuā", "每三:měisān", "把新:bǎxīn", "个月:gèyuè"),
        correctAnswer = "医生建议,每三,个月,换一,把新,牙刷",
        illustrationRes = 0,
        audioToSpeak = "医生建议每三个月换一把新牙刷。"
    ),
    Exercise(
        id = "u33_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sibuk seharian, pulang mandi air hangat sangat menghilangkan lelah.",
        targetHanzi = "忙了一天 回家 洗个 热水澡 特别 解乏",
        targetPinyin = "Mángleyìtiān huíjiā xǐgè rèshuǐzǎo tèbié jiěfá",
        wordChips = listOf("忙了一天:Mángleyìtiān", "热水澡:rèshuǐzǎo", "解乏:jiěfá", "回家:huíjiā", "特别:tèbié", "洗个:xǐgè"),
        correctAnswer = "忙了一天,回家,洗个,热水澡,特别,解乏",
        audioToSpeak = "忙了一天回家洗个热水澡特别解乏。"
    )
)
