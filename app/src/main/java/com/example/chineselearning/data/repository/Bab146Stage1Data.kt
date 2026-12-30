package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage1Part1Exercises = listOf(
    Exercise(
        id = "u146_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他在中文系。",
        targetPinyin = "Tā zài Zhōngwén xì.",
        targetTranslation = "Dia di jurusan Bahasa Mandarin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "中文:Zhōngwén", "系。:xì.", "他:Tā"),
        correctAnswer = "他,在,中文,系。",
        audioToSpeak = "他在中文系。"
    ),
    Exercise(
        id = "u146_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新学年开始了。",
        targetPinyin = "Xīn xuénián kāishǐ le.",
        targetTranslation = "Tahun akademik baru sudah dimulai.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开始:kāishǐ", "新:Xīn", "了。:le.", "学年:xuénián"),
        correctAnswer = "新,学年,开始,了。",
        audioToSpeak = "新学年开始了。"
    ),
    Exercise(
        id = "u146_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他在中文系。",
        targetPinyin = "Tā zài Zhōngwén xì.",
        targetTranslation = "Dia di jurusan Bahasa Mandarin.",
        sentenceWithBlank = "____ 在 中文 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "系。:xì.", "在:zài", "中文:Zhōngwén"),
        correctAnswer = "他,系。",
        audioToSpeak = "他在中文系。"
    ),
    Exercise(
        id = "u146_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新学年开始了。",
        targetPinyin = "Xīn xuénián kāishǐ le.",
        targetTranslation = "Tahun akademik baru sudah dimulai.",
        sentenceWithBlank = "____ 学年 开始 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "了。:le.", "开始:kāishǐ", "学年:xuénián"),
        correctAnswer = "新,了。",
        audioToSpeak = "新学年开始了。"
    ),
    Exercise(
        id = "u146_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系",
        targetPinyin = "xì",
        targetTranslation = "Jurusan / departemen",
        correctAnswer = "Jurusan / departemen",
        audioToSpeak = "系",
        pictureOptions = listOf(
            PictureOption("u146_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u146_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s1_p1_opt1_1", "Jurusan / departemen", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u146_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学分",
        targetPinyin = "xuéfēn",
        targetTranslation = "Kredit akademik (SKS)",
        correctAnswer = "Kredit akademik (SKS)",
        audioToSpeak = "学分",
        pictureOptions = listOf(
            PictureOption("u146_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u146_s1_p1_opt2_1", "Kredit akademik (SKS)", "", R.drawable.art_time_clock, true),
            PictureOption("u146_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u146_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学年",
        targetPinyin = "xuénián",
        targetTranslation = "Tahun akademik",
        correctAnswer = "Tahun akademik",
        audioToSpeak = "学年",
        pictureOptions = listOf(
            PictureOption("u146_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u146_s1_p1_q3_pc1_opt1", "Tahun akademik", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u146_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u146_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u146_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s1_p1_m3_1", "系", "xì", "Jurusan / departemen"),
            MatchPairItem("u146_s1_p1_m3_2", "学分", "xuéfēn", "Kredit akademik (SKS)"),
            MatchPairItem("u146_s1_p1_m3_3", "学年", "xuénián", "Tahun akademik")
        )
    ),

    Exercise(
        id = "u146_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jurusan / departemen",
        sentenceWithBlank = "系 (________)",
        targetHanzi = "系",
        targetPinyin = "xì",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "系"
    ),

    Exercise(
        id = "u146_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kredit akademik (SKS)",
        sentenceWithBlank = "学分 (________)",
        targetHanzi = "学分",
        targetPinyin = "xuéfēn",
        correctAnswer = "xuefen",
        keyboardKeys = listOf("x", "u", "e", "f", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "学分"
    ),

    Exercise(
        id = "u146_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 中文 系。",
        targetPinyin = "Tā zài Zhōngwén xì.",
        targetTranslation = "Dia di jurusan Bahasa Mandarin.",
        correctAnswer = "Dia di jurusan Bahasa Mandarin.",
        audioToSpeak = "他在中文系。",
        options = listOf(
            "Dia di jurusan Bahasa Mandarin.",
            "Besok ada kuliah umum.",
            "Saya sedang menulis tesis.",
            "Dia suka menelusuri situs berita."
        )
    ),

    Exercise(
        id = "u146_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 学年 开始 了。",
        targetPinyin = "Xīn xuénián kāishǐ le.",
        targetTranslation = "Tahun akademik baru sudah dimulai.",
        correctAnswer = "Tahun akademik baru sudah dimulai.",
        illustrationRes = 0,
        audioToSpeak = "新学年开始了。",
        options = listOf(
            "Tahun akademik baru sudah dimulai.",
            "Dia suka menelusuri situs berita.",
            "Saya pergi mendengarkan sebuah seminar.",
            "Mereka melakukan riset ilmiah."
        )
    ),

    Exercise(
        id = "u146_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia di jurusan Bahasa Mandarin.",
        targetHanzi = "他 在 中文 系。",
        targetPinyin = "Tā zài Zhōngwén xì.",
        wordChips = listOf("在:zài", "中文:Zhōngwén", "系。:xì.", "他:Tā"),
        correctAnswer = "他,在,中文,系。",
        illustrationRes = 0,
        audioToSpeak = "他在中文系。"
    ),

    Exercise(
        id = "u146_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun akademik baru sudah dimulai.",
        targetHanzi = "新 学年 开始 了。",
        targetPinyin = "Xīn xuénián kāishǐ le.",
        wordChips = listOf("开始:kāishǐ", "新:Xīn", "了。:le.", "学年:xuénián"),
        correctAnswer = "新,学年,开始,了。",
        audioToSpeak = "新学年开始了。"
    )
)

val bab146Stage1Part2Exercises = listOf(
    Exercise(
        id = "u146_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学分",
        targetPinyin = "xuéfēn",
        targetTranslation = "Kredit akademik (SKS)",
        correctAnswer = "Kredit akademik (SKS)",
        audioToSpeak = "学分",
        pictureOptions = listOf(
            PictureOption("u146_s1_p2_opt1_1", "Kredit akademik (SKS)", "", R.drawable.art_time_clock, true),
            PictureOption("u146_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u146_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u146_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u146_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学年",
        targetPinyin = "xuénián",
        targetTranslation = "Tahun akademik",
        correctAnswer = "Tahun akademik",
        audioToSpeak = "学年",
        pictureOptions = listOf(
            PictureOption("u146_s1_p2_opt2_1", "Tahun akademik", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u146_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u146_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u146_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u146_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系",
        targetPinyin = "xì",
        targetTranslation = "Jurusan / departemen",
        correctAnswer = "Jurusan / departemen",
        audioToSpeak = "系",
        pictureOptions = listOf(
            PictureOption("u146_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s1_p2_q3_pc1_opt4", "Jurusan / departemen", "", R.drawable.art_edu_school, true),
            PictureOption("u146_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u146_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u146_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s1_p2_m3_1", "系", "xì", "Jurusan / departemen"),
            MatchPairItem("u146_s1_p2_m3_2", "学分", "xuéfēn", "Kredit akademik (SKS)"),
            MatchPairItem("u146_s1_p2_m3_3", "学年", "xuénián", "Tahun akademik")
        )
    ),

    Exercise(
        id = "u146_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kredit akademik (SKS)",
        sentenceWithBlank = "学分 (________)",
        targetHanzi = "学分",
        targetPinyin = "xuéfēn",
        correctAnswer = "xuefen",
        keyboardKeys = listOf("x", "u", "e", "f", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "学分"
    ),

    Exercise(
        id = "u146_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahun akademik",
        sentenceWithBlank = "学年 (________)",
        targetHanzi = "学年",
        targetPinyin = "xuénián",
        correctAnswer = "xuenian",
        keyboardKeys = listOf("x", "u", "e", "n", "i", "a", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "学年"
    ),

    Exercise(
        id = "u146_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 这 学期 修满 了 学分。",
        targetPinyin = "Wǒ zhè xuéqī xiūmǎn le xuéfēn.",
        targetTranslation = "Saya sudah memenuhi SKS semester ini.",
        correctAnswer = "Saya sudah memenuhi SKS semester ini.",
        audioToSpeak = "我这学期修满了学分。",
        options = listOf(
            "Saya sudah memenuhi SKS semester ini.",
            "Saya sedang menulis tesis.",
            "Dia suka menelusuri situs berita.",
            "Saya pergi mendengarkan sebuah seminar."
        )
    ),

    Exercise(
        id = "u146_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 计算机 系 的 学生。",
        targetPinyin = "Tā shì jìsuànjī xì de xuéshēng.",
        targetTranslation = "Dia adalah mahasiswa jurusan komputer.",
        correctAnswer = "Dia adalah mahasiswa jurusan komputer.",
        illustrationRes = 0,
        audioToSpeak = "他是计算机系的学生。",
        options = listOf(
            "Dia adalah mahasiswa jurusan komputer.",
            "Saya pergi mendengarkan sebuah seminar.",
            "Mereka melakukan riset ilmiah.",
            "Tim sedang melakukan riset lapangan."
        )
    ),

    Exercise(
        id = "u146_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah memenuhi SKS semester ini.",
        targetHanzi = "我 这 学期 修满 了 学分。",
        targetPinyin = "Wǒ zhè xuéqī xiūmǎn le xuéfēn.",
        wordChips = listOf("这:zhè", "学分。:xuéfēn.", "学期:xuéqī", "修满:xiūmǎn", "了:le", "我:Wǒ"),
        correctAnswer = "我,这,学期,修满,了,学分。",
        illustrationRes = 0,
        audioToSpeak = "我这学期修满了学分。"
    ),

    Exercise(
        id = "u146_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah mahasiswa jurusan komputer.",
        targetHanzi = "他 是 计算机 系 的 学生。",
        targetPinyin = "Tā shì jìsuànjī xì de xuéshēng.",
        wordChips = listOf("他:Tā", "系:xì", "的:de", "计算机:jìsuànjī", "学生。:xuéshēng.", "是:shì"),
        correctAnswer = "他,是,计算机,系,的,学生。",
        audioToSpeak = "他是计算机系的学生。"
    )
)
