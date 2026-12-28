package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage7Part1Exercises = listOf(
    Exercise(
        id = "u203_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "煤",
        targetPinyin = "méi",
        targetTranslation = "batu bara",
        correctAnswer = "batu bara",
        audioToSpeak = "煤",
        pictureOptions = listOf(
            PictureOption("u203_s7_p1_opt1_1", "batu bara", "", R.drawable.art_edu_notebook, true),
            PictureOption("u203_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u203_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钻",
        targetPinyin = "zuān",
        targetTranslation = "menyelinap masuk",
        correctAnswer = "menyelinap masuk",
        audioToSpeak = "钻",
        pictureOptions = listOf(
            PictureOption("u203_s7_p1_opt2_1", "menyelinap masuk", "", R.drawable.art_edu_study, true),
            PictureOption("u203_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u203_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u203_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u203_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s7_p1_m3_1", "煤", "méi", "batu bara"),
            MatchPairItem("u203_s7_p1_m3_2", "钻", "zuān", "menyelinap masuk")
        )
    ),

    Exercise(
        id = "u203_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batu bara",
        sentenceWithBlank = "煤 (________)",
        targetHanzi = "煤",
        targetPinyin = "méi",
        correctAnswer = "mei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "煤"
    ),

    Exercise(
        id = "u203_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelinap masuk",
        sentenceWithBlank = "钻 (________)",
        targetHanzi = "钻",
        targetPinyin = "zuān",
        correctAnswer = "zuan",
        keyboardKeys = listOf("z", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "钻"
    ),

    Exercise(
        id = "u203_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 许多 地方 用 天然气 代替 了 烧 煤",
        targetPinyin = "Xiànzài xǔduō dìfang yòng tiānránqì dàitì le shāo méi",
        targetTranslation = "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
        correctAnswer = "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
        audioToSpeak = "现在许多地方用天然气代替了烧煤",
        options = listOf(
            "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
            "Mohon guru mencontohkan sekali lagi pelafalan ini.",
            "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
            "Silakan tiba lebih awal agar bisa bersiap dengan baik."
        )
    ),

    Exercise(
        id = "u203_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小猫 一下 钻 进 了 纸箱 里",
        targetPinyin = "Xiǎomāo yíxià zuān jìn le zhǐxiāng lǐ",
        targetTranslation = "Anak kucing langsung menyelinap masuk ke dalam kardus.",
        correctAnswer = "Anak kucing langsung menyelinap masuk ke dalam kardus.",
        illustrationRes = 0,
        audioToSpeak = "小猫一下钻进了纸箱里",
        options = listOf(
            "Anak kucing langsung menyelinap masuk ke dalam kardus.",
            "Selama promo 11.11 pesanan toko naik tiga kali lipat.",
            "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
            "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara."
        )
    ),

    Exercise(
        id = "u203_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
        targetHanzi = "现在 许多 地方 用 天然气 代替 了 烧 煤",
        targetPinyin = "Xiànzài xǔduō dìfang yòng tiānránqì dàitì le shāo méi",
        wordChips = listOf("现在:Xiànzài", "许多:xǔduō", "地方:dìfang", "用:yòng", "天然气:tiānránqì", "代替:dàitì", "了:le", "烧:shāo", "煤:méi"),
        correctAnswer = "现在,许多,地方,用,天然气,代替,了,烧,煤",
        illustrationRes = 0,
        audioToSpeak = "现在许多地方用天然气代替了烧煤"
    ),

    Exercise(
        id = "u203_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kucing langsung menyelinap masuk ke dalam kardus.",
        targetHanzi = "小猫 一下 钻 进 了 纸箱 里",
        targetPinyin = "Xiǎomāo yíxià zuān jìn le zhǐxiāng lǐ",
        wordChips = listOf("小猫:Xiǎomāo", "一下:yíxià", "钻:zuān", "进:jìn", "了:le", "纸箱:zhǐxiāng", "里:lǐ"),
        correctAnswer = "小猫,一下,钻,进,了,纸箱,里",
        audioToSpeak = "小猫一下钻进了纸箱里"
    )
)

val bab203Stage7Part2Exercises = listOf(
    Exercise(
        id = "u203_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钻",
        targetPinyin = "zuān",
        targetTranslation = "menyelinap masuk",
        correctAnswer = "menyelinap masuk",
        audioToSpeak = "钻",
        pictureOptions = listOf(
            PictureOption("u203_s7_p2_opt1_1", "menyelinap masuk", "", R.drawable.art_edu_classroom, true),
            PictureOption("u203_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u203_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u203_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s7_p2_m2_1", "煤", "méi", "batu bara"),
            MatchPairItem("u203_s7_p2_m2_2", "钻", "zuān", "menyelinap masuk")
        )
    ),

    Exercise(
        id = "u203_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelinap masuk",
        sentenceWithBlank = "钻 (________)",
        targetHanzi = "钻",
        targetPinyin = "zuān",
        correctAnswer = "zuan",
        keyboardKeys = listOf("z", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "钻"
    ),

    Exercise(
        id = "u203_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "减少 烧 煤 有助于 改善 空气 质量",
        targetPinyin = "Jiǎnshǎo shāo méi yǒuzhùyú gǎishàn kōngqì zhìliàng",
        targetTranslation = "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara.",
        correctAnswer = "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara.",
        audioToSpeak = "减少烧煤有助于改善空气质量",
        options = listOf(
            "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara.",
            "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
            "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
            "Dokter dengan sabar menanyakan gejala pasien."
        )
    ),

    Exercise(
        id = "u203_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 对 专业 技术 非常 爱 钻 研",
        targetPinyin = "Tā duì zhuānyè jìshù fēicháng ài zuān yán",
        targetTranslation = "Dia sangat suka mendalami teknologi profesional.",
        correctAnswer = "Dia sangat suka mendalami teknologi profesional.",
        illustrationRes = 0,
        audioToSpeak = "他对专业技术非常爱钻研",
        options = listOf(
            "Dia sangat suka mendalami teknologi profesional.",
            "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
            "Anak kucing langsung menyelinap masuk ke dalam kardus.",
            "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara."
        )
    ),

    Exercise(
        id = "u203_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengurangi pembakaran batu bara membantu memperbaiki kualitas udara.",
        targetHanzi = "减少 烧 煤 有助于 改善 空气 质量",
        targetPinyin = "Jiǎnshǎo shāo méi yǒuzhùyú gǎishàn kōngqì zhìliàng",
        wordChips = listOf("减少:Jiǎnshǎo", "烧:shāo", "煤:méi", "有助于:yǒuzhùyú", "改善:gǎishàn", "空气:kōngqì", "质量:zhìliàng"),
        correctAnswer = "减少,烧,煤,有助于,改善,空气,质量",
        illustrationRes = 0,
        audioToSpeak = "减少烧煤有助于改善空气质量"
    ),

    Exercise(
        id = "u203_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat suka mendalami teknologi profesional.",
        targetHanzi = "他 对 专业 技术 非常 爱 钻 研",
        targetPinyin = "Tā duì zhuānyè jìshù fēicháng ài zuān yán",
        wordChips = listOf("他:Tā", "对:duì", "专业:zhuānyè", "技术:jìshù", "非常:fēicháng", "爱:ài", "钻:zuān", "研:yán"),
        correctAnswer = "他,对,专业,技术,非常,爱,钻,研",
        audioToSpeak = "他对专业技术非常爱钻研"
    )
)
