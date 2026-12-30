package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage7Part1Exercises = listOf(
    Exercise(
        id = "u203_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在许多地方用天然气代替了烧煤",
        targetPinyin = "Xiànzài xǔduō dìfang yòng tiānránqì dàitì le shāo méi",
        targetTranslation = "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
        dialogueSpeakerText = "小猫一下钻进了纸箱里",
        dialogueSpeakerPinyin = "Xiǎomāo yíxià zuān jìn le zhǐxiāng lǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("代替:dàitì", "用:yòng", "许多:xǔduō", "地方:dìfang", "了:le", "煤:méi", "现在:Xiànzài", "烧:shāo", "天然气:tiānránqì"),
        correctAnswer = "现在,许多,地方,用,天然气,代替,了,烧,煤",
        audioToSpeak = "现在许多地方用天然气代替了烧煤"
    ),
    Exercise(
        id = "u203_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小猫一下钻进了纸箱里",
        targetPinyin = "Xiǎomāo yíxià zuān jìn le zhǐxiāng lǐ",
        targetTranslation = "Anak kucing langsung menyelinap masuk ke dalam kardus.",
        dialogueSpeakerText = "现在许多地方用天然气代替了烧煤",
        dialogueSpeakerPinyin = "Xiànzài xǔduō dìfang yòng tiānránqì dàitì le shāo méi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小猫:Xiǎomāo", "纸箱:zhǐxiāng", "了:le", "里:lǐ", "钻:zuān", "进:jìn", "一下:yíxià"),
        correctAnswer = "小猫,一下,钻,进,了,纸箱,里",
        audioToSpeak = "小猫一下钻进了纸箱里"
    ),
    Exercise(
        id = "u203_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在许多地方用天然气代替了烧煤",
        targetPinyin = "Xiànzài xǔduō dìfang yòng tiānránqì dàitì le shāo méi",
        targetTranslation = "Sekarang banyak daerah memakai gas alam menggantikan batu bara.",
        sentenceWithBlank = "____ 许多 地方 用 天然气 代替 了 烧 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "煤:méi", "代替:dàitì", "用:yòng"),
        correctAnswer = "现在,煤",
        audioToSpeak = "现在许多地方用天然气代替了烧煤"
    ),
    Exercise(
        id = "u203_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小猫一下钻进了纸箱里",
        targetPinyin = "Xiǎomāo yíxià zuān jìn le zhǐxiāng lǐ",
        targetTranslation = "Anak kucing langsung menyelinap masuk ke dalam kardus.",
        sentenceWithBlank = "____ 一下 钻 进 了 纸箱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小猫:Xiǎomāo", "里:lǐ", "纸箱:zhǐxiāng", "了:le"),
        correctAnswer = "小猫,里",
        audioToSpeak = "小猫一下钻进了纸箱里"
    ),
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
            PictureOption("u203_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u203_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u203_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s7_p1_opt1_1", "batu bara", "", R.drawable.art_edu_notebook, true)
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
            PictureOption("u203_s7_p1_opt2_1", "menyelinap masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u203_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u203_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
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
        wordChips = listOf("代替:dàitì", "用:yòng", "许多:xǔduō", "地方:dìfang", "了:le", "煤:méi", "现在:Xiànzài", "烧:shāo", "天然气:tiānránqì"),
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
        wordChips = listOf("小猫:Xiǎomāo", "纸箱:zhǐxiāng", "了:le", "里:lǐ", "钻:zuān", "进:jìn", "一下:yíxià"),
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
            PictureOption("u203_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u203_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u203_s7_p2_opt1_1", "menyelinap masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u203_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u203_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "煤",
        targetPinyin = "méi",
        targetTranslation = "batu bara",
        correctAnswer = "batu bara",
        audioToSpeak = "煤",
        pictureOptions = listOf(
            PictureOption("u203_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u203_s7_p2_q2_pc1_opt4", "batu bara", "", R.drawable.art_edu_notebook, true),
            PictureOption("u203_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u203_s7_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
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
        wordChips = listOf("有助于:yǒuzhùyú", "改善:gǎishàn", "煤:méi", "空气:kōngqì", "质量:zhìliàng", "减少:Jiǎnshǎo", "烧:shāo"),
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
        wordChips = listOf("对:duì", "技术:jìshù", "研:yán", "他:Tā", "钻:zuān", "专业:zhuānyè", "爱:ài", "非常:fēicháng"),
        correctAnswer = "他,对,专业,技术,非常,爱,钻,研",
        audioToSpeak = "他对专业技术非常爱钻研"
    )
)
