package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage8Part1Exercises = listOf(
    Exercise(
        id = "u85_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下周有期中考试。",
        targetPinyin = "Xiàzhōu yǒu qīzhōng kǎoshì.",
        targetTranslation = "Minggu depan ada ujian tengah semester.",
        dialogueSpeakerText = "那位是一位中年男士。",
        dialogueSpeakerPinyin = "Nàwèi shì yíwèi zhōngnián nánshì.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("期中:qīzhōng", "有:yǒu", "考试。:kǎoshì.", "下周:Xiàzhōu"),
        correctAnswer = "下周,有,期中,考试。",
        audioToSpeak = "下周有期中考试。"
    ),
    Exercise(
        id = "u85_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那位是一位中年男士。",
        targetPinyin = "Nàwèi shì yíwèi zhōngnián nánshì.",
        targetTranslation = "Itu adalah seorang pria paruh baya.",
        dialogueSpeakerText = "下周有期中考试。",
        dialogueSpeakerPinyin = "Xiàzhōu yǒu qīzhōng kǎoshì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("男士。:nánshì.", "那位:Nàwèi", "一位:yíwèi", "是:shì", "中年:zhōngnián"),
        correctAnswer = "那位,是,一位,中年,男士。",
        audioToSpeak = "那位是一位中年男士。"
    ),
    Exercise(
        id = "u85_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下周有期中考试。",
        targetPinyin = "Xiàzhōu yǒu qīzhōng kǎoshì.",
        targetTranslation = "Minggu depan ada ujian tengah semester.",
        sentenceWithBlank = "____ 有 期中 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下周:Xiàzhōu", "考试。:kǎoshì.", "期中:qīzhōng", "有:yǒu"),
        correctAnswer = "下周,考试。",
        audioToSpeak = "下周有期中考试。"
    ),
    Exercise(
        id = "u85_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那位是一位中年男士。",
        targetPinyin = "Nàwèi shì yíwèi zhōngnián nánshì.",
        targetTranslation = "Itu adalah seorang pria paruh baya.",
        sentenceWithBlank = "____ 是 一位 中年 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那位:Nàwèi", "男士。:nánshì.", "一位:yíwèi", "是:shì"),
        correctAnswer = "那位,男士。",
        audioToSpeak = "那位是一位中年男士。"
    ),
    Exercise(
        id = "u85_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期中",
        targetPinyin = "qīzhōng",
        targetTranslation = "Tengah semester",
        correctAnswer = "Tengah semester",
        audioToSpeak = "期中",
        pictureOptions = listOf(
            PictureOption("u85_s8_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s8_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u85_s8_p1_opt1_1", "Tengah semester", "", R.drawable.art_calendar_clock, true),
            PictureOption("u85_s8_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u85_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中年",
        targetPinyin = "zhōngnián",
        targetTranslation = "Usia paruh baya",
        correctAnswer = "Usia paruh baya",
        audioToSpeak = "中年",
        pictureOptions = listOf(
            PictureOption("u85_s8_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u85_s8_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u85_s8_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s8_p1_opt2_1", "Usia paruh baya", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u85_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s8_p1_m3_1", "期中", "qīzhōng", "Tengah semester"),
            MatchPairItem("u85_s8_p1_m3_2", "中年", "zhōngnián", "Usia paruh baya")
        )
    ),

    Exercise(
        id = "u85_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tengah semester",
        sentenceWithBlank = "期中 (________)",
        targetHanzi = "期中",
        targetPinyin = "qīzhōng",
        correctAnswer = "qizhong",
        keyboardKeys = listOf("q", "i", "z", "h", "o", "n", "g", "a", "e", "u", "s", "t"),
        audioToSpeak = "期中"
    ),

    Exercise(
        id = "u85_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Usia paruh baya",
        sentenceWithBlank = "中年 (________)",
        targetHanzi = "中年",
        targetPinyin = "zhōngnián",
        correctAnswer = "zhongnian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "中年"
    ),

    Exercise(
        id = "u85_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下周 有 期中 考试。",
        targetPinyin = "Xiàzhōu yǒu qīzhōng kǎoshì.",
        targetTranslation = "Minggu depan ada ujian tengah semester.",
        correctAnswer = "Minggu depan ada ujian tengah semester.",
        audioToSpeak = "下周有期中考试。",
        options = listOf(
            "Minggu depan ada ujian tengah semester.",
            "Silakan lihat gambar ini.",
            "Kakek dan nenek selalu tinggal di pedesaan.",
            "Gambar di buku ini digambar dengan sangat jelas."
        )
    ),

    Exercise(
        id = "u85_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那位 是 一位 中年 男士。",
        targetPinyin = "Nàwèi shì yíwèi zhōngnián nánshì.",
        targetTranslation = "Itu adalah seorang pria paruh baya.",
        correctAnswer = "Itu adalah seorang pria paruh baya.",
        illustrationRes = 0,
        audioToSpeak = "那位是一位中年男士。",
        options = listOf(
            "Itu adalah seorang pria paruh baya.",
            "Saya belajar banyak hal baru dari situ.",
            "Belajar bahasa Mandarin harus tekun sampai akhir.",
            "Minggu depan ada ujian tengah semester."
        )
    ),

    Exercise(
        id = "u85_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minggu depan ada ujian tengah semester.",
        targetHanzi = "下周 有 期中 考试。",
        targetPinyin = "Xiàzhōu yǒu qīzhōng kǎoshì.",
        wordChips = listOf("期中:qīzhōng", "有:yǒu", "考试。:kǎoshì.", "下周:Xiàzhōu"),
        correctAnswer = "下周,有,期中,考试。",
        illustrationRes = 0,
        audioToSpeak = "下周有期中考试。"
    ),

    Exercise(
        id = "u85_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Itu adalah seorang pria paruh baya.",
        targetHanzi = "那位 是 一位 中年 男士。",
        targetPinyin = "Nàwèi shì yíwèi zhōngnián nánshì.",
        wordChips = listOf("男士。:nánshì.", "那位:Nàwèi", "一位:yíwèi", "是:shì", "中年:zhōngnián"),
        correctAnswer = "那位,是,一位,中年,男士。",
        audioToSpeak = "那位是一位中年男士。"
    )
)

val bab85Stage8Part2Exercises = listOf(
    Exercise(
        id = "u85_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中年",
        targetPinyin = "zhōngnián",
        targetTranslation = "Usia paruh baya",
        correctAnswer = "Usia paruh baya",
        audioToSpeak = "中年",
        pictureOptions = listOf(
            PictureOption("u85_s8_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u85_s8_p2_opt1_1", "Usia paruh baya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u85_s8_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s8_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u85_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期中",
        targetPinyin = "qīzhōng",
        targetTranslation = "Tengah semester",
        correctAnswer = "Tengah semester",
        audioToSpeak = "期中",
        pictureOptions = listOf(
            PictureOption("u85_s8_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s8_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u85_s8_p2_q2_pc1_opt1", "Tengah semester", "", R.drawable.art_calendar_clock, true),
            PictureOption("u85_s8_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u85_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s8_p2_m2_1", "期中", "qīzhōng", "Tengah semester"),
            MatchPairItem("u85_s8_p2_m2_2", "中年", "zhōngnián", "Usia paruh baya")
        )
    ),

    Exercise(
        id = "u85_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Usia paruh baya",
        sentenceWithBlank = "中年 (________)",
        targetHanzi = "中年",
        targetPinyin = "zhōngnián",
        correctAnswer = "zhongnian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "中年"
    ),

    Exercise(
        id = "u85_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 正在 认真 准备 期中 考试。",
        targetPinyin = "Wǒ zhèngzài rènzhēn zhǔnbèi qīzhōng kǎoshì.",
        targetTranslation = "Saya sedang bersungguh-sungguh menyiapkan ujian tengah semester.",
        correctAnswer = "Saya sedang bersungguh-sungguh menyiapkan ujian tengah semester.",
        audioToSpeak = "我正在认真准备期中考试。",
        options = listOf(
            "Saya sedang bersungguh-sungguh menyiapkan ujian tengah semester.",
            "Kakek dan nenek selalu tinggal di pedesaan.",
            "Gambar di buku ini digambar dengan sangat jelas.",
            "Di seberang sekolah adalah taman."
        )
    ),

    Exercise(
        id = "u85_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "中年人 通常 工作 和 家庭 都很忙。",
        targetPinyin = "Zhōngniánrén tōngcháng gōngzuò hé jiātíng dōuhěnmáng.",
        targetTranslation = "Orang usia paruh baya biasanya sibuk dengan pekerjaan dan keluarga.",
        correctAnswer = "Orang usia paruh baya biasanya sibuk dengan pekerjaan dan keluarga.",
        illustrationRes = 0,
        audioToSpeak = "中年人通常工作和家庭都很忙。",
        options = listOf(
            "Orang usia paruh baya biasanya sibuk dengan pekerjaan dan keluarga.",
            "Belajar bahasa Mandarin harus tekun sampai akhir.",
            "Minggu depan ada ujian tengah semester.",
            "Itu adalah seorang pria paruh baya."
        )
    ),

    Exercise(
        id = "u85_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang bersungguh-sungguh menyiapkan ujian tengah semester.",
        targetHanzi = "我 正在 认真 准备 期中 考试。",
        targetPinyin = "Wǒ zhèngzài rènzhēn zhǔnbèi qīzhōng kǎoshì.",
        wordChips = listOf("期中:qīzhōng", "我:Wǒ", "认真:rènzhēn", "考试。:kǎoshì.", "准备:zhǔnbèi", "正在:zhèngzài"),
        correctAnswer = "我,正在,认真,准备,期中,考试。",
        illustrationRes = 0,
        audioToSpeak = "我正在认真准备期中考试。"
    ),

    Exercise(
        id = "u85_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang usia paruh baya biasanya sibuk dengan pekerjaan dan keluarga.",
        targetHanzi = "中年人 通常 工作 和 家庭 都很忙。",
        targetPinyin = "Zhōngniánrén tōngcháng gōngzuò hé jiātíng dōuhěnmáng.",
        wordChips = listOf("和:hé", "通常:tōngcháng", "都很忙。:dōuhěnmáng.", "中年人:Zhōngniánrén", "家庭:jiātíng", "工作:gōngzuò"),
        correctAnswer = "中年人,通常,工作,和,家庭,都很忙。",
        audioToSpeak = "中年人通常工作和家庭都很忙。"
    )
)
