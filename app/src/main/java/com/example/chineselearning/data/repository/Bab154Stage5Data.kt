package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage5Part1Exercises = listOf(
    Exercise(
        id = "u154_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我拿到了毕业证书。",
        targetPinyin = "Wǒ nádào le bìyè zhèngshū.",
        targetTranslation = "Saya sudah mendapat sertifikat kelulusan.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("证书。:zhèngshū.", "了:le", "我:Wǒ", "毕业:bìyè", "拿到:nádào"),
        correctAnswer = "我,拿到,了,毕业,证书。",
        audioToSpeak = "我拿到了毕业证书。"
    ),
    Exercise(
        id = "u154_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "三加二等于五。",
        targetPinyin = "Sān jiā èr děngyú wǔ.",
        targetTranslation = "Tiga tambah dua sama dengan lima.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("二:èr", "加:jiā", "等于:děngyú", "三:Sān", "五。:wǔ."),
        correctAnswer = "三,加,二,等于,五。",
        audioToSpeak = "三加二等于五。"
    ),
    Exercise(
        id = "u154_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我拿到了毕业证书。",
        targetPinyin = "Wǒ nádào le bìyè zhèngshū.",
        targetTranslation = "Saya sudah mendapat sertifikat kelulusan.",
        sentenceWithBlank = "____ 拿到 了 毕业 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "证书。:zhèngshū.", "了:le", "毕业:bìyè"),
        correctAnswer = "我,证书。",
        audioToSpeak = "我拿到了毕业证书。"
    ),
    Exercise(
        id = "u154_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "三加二等于五。",
        targetPinyin = "Sān jiā èr děngyú wǔ.",
        targetTranslation = "Tiga tambah dua sama dengan lima.",
        sentenceWithBlank = "____ 加 二 等于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("三:Sān", "五。:wǔ.", "二:èr", "加:jiā"),
        correctAnswer = "三,五。",
        audioToSpeak = "三加二等于五。"
    ),
    Exercise(
        id = "u154_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证书",
        targetPinyin = "zhèngshū",
        targetTranslation = "Sertifikat",
        correctAnswer = "Sertifikat",
        audioToSpeak = "证书",
        pictureOptions = listOf(
            PictureOption("u154_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u154_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u154_s5_p1_opt1_1", "Sertifikat", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u154_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u154_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参考",
        targetPinyin = "cānkǎo",
        targetTranslation = "Merujuk / referensi",
        correctAnswer = "Merujuk / referensi",
        audioToSpeak = "参考",
        pictureOptions = listOf(
            PictureOption("u154_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u154_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u154_s5_p1_opt2_1", "Merujuk / referensi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u154_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等于",
        targetPinyin = "děngyú",
        targetTranslation = "Sama dengan",
        correctAnswer = "Sama dengan",
        audioToSpeak = "等于",
        pictureOptions = listOf(
            PictureOption("u154_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s5_p1_q3_pc1_opt3", "Sama dengan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u154_s5_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u154_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u154_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s5_p1_m3_1", "证书", "zhèngshū", "Sertifikat"),
            MatchPairItem("u154_s5_p1_m3_2", "参考", "cānkǎo", "Merujuk / referensi"),
            MatchPairItem("u154_s5_p1_m3_3", "等于", "děngyú", "Sama dengan")
        )
    ),

    Exercise(
        id = "u154_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sertifikat",
        sentenceWithBlank = "证书 (________)",
        targetHanzi = "证书",
        targetPinyin = "zhèngshū",
        correctAnswer = "zhengshu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "s", "u", "a", "i", "o", "t", "l"),
        audioToSpeak = "证书"
    ),

    Exercise(
        id = "u154_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merujuk / referensi",
        sentenceWithBlank = "参考 (________)",
        targetHanzi = "参考",
        targetPinyin = "cānkǎo",
        correctAnswer = "cankao",
        keyboardKeys = listOf("c", "a", "n", "k", "o", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "参考"
    ),

    Exercise(
        id = "u154_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 拿到 了 毕业 证书。",
        targetPinyin = "Wǒ nádào le bìyè zhèngshū.",
        targetTranslation = "Saya sudah mendapat sertifikat kelulusan.",
        correctAnswer = "Saya sudah mendapat sertifikat kelulusan.",
        audioToSpeak = "我拿到了毕业证书。",
        options = listOf(
            "Saya sudah mendapat sertifikat kelulusan.",
            "Saya super menantikan film ini.",
            "Penampilannya sangat luar biasa.",
            "Dia memecahkan rekor dunia."
        )
    ),

    Exercise(
        id = "u154_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "三 加 二 等于 五。",
        targetPinyin = "Sān jiā èr děngyú wǔ.",
        targetTranslation = "Tiga tambah dua sama dengan lima.",
        correctAnswer = "Tiga tambah dua sama dengan lima.",
        illustrationRes = 0,
        audioToSpeak = "三加二等于五。",
        options = listOf(
            "Tiga tambah dua sama dengan lima.",
            "Saranmu sangat bernilai untuk dijadikan rujukan.",
            "Setelah lulus akan diberikan sertifikat resmi.",
            "Jangan lari, saya tidak terkejar!"
        )
    ),

    Exercise(
        id = "u154_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mendapat sertifikat kelulusan.",
        targetHanzi = "我 拿到 了 毕业 证书。",
        targetPinyin = "Wǒ nádào le bìyè zhèngshū.",
        wordChips = listOf("证书。:zhèngshū.", "了:le", "我:Wǒ", "毕业:bìyè", "拿到:nádào"),
        correctAnswer = "我,拿到,了,毕业,证书。",
        illustrationRes = 0,
        audioToSpeak = "我拿到了毕业证书。"
    ),

    Exercise(
        id = "u154_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiga tambah dua sama dengan lima.",
        targetHanzi = "三 加 二 等于 五。",
        targetPinyin = "Sān jiā èr děngyú wǔ.",
        wordChips = listOf("二:èr", "加:jiā", "等于:děngyú", "三:Sān", "五。:wǔ."),
        correctAnswer = "三,加,二,等于,五。",
        audioToSpeak = "三加二等于五。"
    )
)

val bab154Stage5Part2Exercises = listOf(
    Exercise(
        id = "u154_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参考",
        targetPinyin = "cānkǎo",
        targetTranslation = "Merujuk / referensi",
        correctAnswer = "Merujuk / referensi",
        audioToSpeak = "参考",
        pictureOptions = listOf(
            PictureOption("u154_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u154_s5_p2_opt1_1", "Merujuk / referensi", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u154_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等于",
        targetPinyin = "děngyú",
        targetTranslation = "Sama dengan",
        correctAnswer = "Sama dengan",
        audioToSpeak = "等于",
        pictureOptions = listOf(
            PictureOption("u154_s5_p2_opt2_1", "Sama dengan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u154_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u154_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u154_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u154_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证书",
        targetPinyin = "zhèngshū",
        targetTranslation = "Sertifikat",
        correctAnswer = "Sertifikat",
        audioToSpeak = "证书",
        pictureOptions = listOf(
            PictureOption("u154_s5_p2_q3_pc1_opt3", "Sertifikat", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u154_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u154_s5_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u154_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u154_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s5_p2_m3_1", "证书", "zhèngshū", "Sertifikat"),
            MatchPairItem("u154_s5_p2_m3_2", "参考", "cānkǎo", "Merujuk / referensi"),
            MatchPairItem("u154_s5_p2_m3_3", "等于", "děngyú", "Sama dengan")
        )
    ),

    Exercise(
        id = "u154_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merujuk / referensi",
        sentenceWithBlank = "参考 (________)",
        targetHanzi = "参考",
        targetPinyin = "cānkǎo",
        correctAnswer = "cankao",
        keyboardKeys = listOf("c", "a", "n", "k", "o", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "参考"
    ),

    Exercise(
        id = "u154_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sama dengan",
        sentenceWithBlank = "等于 (________)",
        targetHanzi = "等于",
        targetPinyin = "děngyú",
        correctAnswer = "dengyu",
        keyboardKeys = listOf("d", "e", "n", "g", "y", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "等于"
    ),

    Exercise(
        id = "u154_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 建议 很有 参考 价值。",
        targetPinyin = "Nǐ de jiànyì hěnyǒu cānkǎo jiàzhí.",
        targetTranslation = "Saranmu sangat bernilai untuk dijadikan rujukan.",
        correctAnswer = "Saranmu sangat bernilai untuk dijadikan rujukan.",
        audioToSpeak = "你的建议很有参考价值。",
        options = listOf(
            "Saranmu sangat bernilai untuk dijadikan rujukan.",
            "Penampilannya sangat luar biasa.",
            "Dia memecahkan rekor dunia.",
            "Kualitas produk pabrik ini sangat baik."
        )
    ),

    Exercise(
        id = "u154_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考过 后 会 发放 正式 证书。",
        targetPinyin = "Kǎoguò hòu huì fāfàng zhèngshì zhèngshū.",
        targetTranslation = "Setelah lulus akan diberikan sertifikat resmi.",
        correctAnswer = "Setelah lulus akan diberikan sertifikat resmi.",
        illustrationRes = 0,
        audioToSpeak = "考过后会发放正式证书。",
        options = listOf(
            "Setelah lulus akan diberikan sertifikat resmi.",
            "Saranmu sangat bernilai untuk dijadikan rujukan.",
            "Jangan lari, saya tidak terkejar!",
            "Tim kami sangat kompak."
        )
    ),

    Exercise(
        id = "u154_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saranmu sangat bernilai untuk dijadikan rujukan.",
        targetHanzi = "你 的 建议 很有 参考 价值。",
        targetPinyin = "Nǐ de jiànyì hěnyǒu cānkǎo jiàzhí.",
        wordChips = listOf("价值。:jiàzhí.", "你:Nǐ", "参考:cānkǎo", "建议:jiànyì", "很有:hěnyǒu", "的:de"),
        correctAnswer = "你,的,建议,很有,参考,价值。",
        illustrationRes = 0,
        audioToSpeak = "你的建议很有参考价值。"
    ),

    Exercise(
        id = "u154_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus akan diberikan sertifikat resmi.",
        targetHanzi = "考过 后 会 发放 正式 证书。",
        targetPinyin = "Kǎoguò hòu huì fāfàng zhèngshì zhèngshū.",
        wordChips = listOf("会:huì", "考过:Kǎoguò", "后:hòu", "证书。:zhèngshū.", "正式:zhèngshì", "发放:fāfàng"),
        correctAnswer = "考过,后,会,发放,正式,证书。",
        audioToSpeak = "考过后会发放正式证书。"
    )
)
