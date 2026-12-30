package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage7Part1Exercises = listOf(
    Exercise(
        id = "u214_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "加拿大和美国都位于北美洲",
        targetPinyin = "Jiānádà hé Měiguó dōu wèiyú Běiměizhōu",
        targetTranslation = "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
        dialogueSpeakerText = "巴西是南美洲面积最大的国家",
        dialogueSpeakerPinyin = "Bāxī shì Nánměizhōu miànjī zuìdà de guójiā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("位于:wèiyú", "加拿大:Jiānádà", "北美洲:Běiměizhōu", "都:dōu", "美国:Měiguó", "和:hé"),
        correctAnswer = "加拿大,和,美国,都,位于,北美洲",
        audioToSpeak = "加拿大和美国都位于北美洲"
    ),
    Exercise(
        id = "u214_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "巴西是南美洲面积最大的国家",
        targetPinyin = "Bāxī shì Nánměizhōu miànjī zuìdà de guójiā",
        targetTranslation = "Brasil adalah negara terluas di Amerika Selatan.",
        dialogueSpeakerText = "加拿大和美国都位于北美洲",
        dialogueSpeakerPinyin = "Jiānádà hé Měiguó dōu wèiyú Běiměizhōu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "南美洲:Nánměizhōu", "最大:zuìdà", "国家:guójiā", "面积:miànjī", "是:shì", "巴西:Bāxī"),
        correctAnswer = "巴西,是,南美洲,面积,最大,的,国家",
        audioToSpeak = "巴西是南美洲面积最大的国家"
    ),
    Exercise(
        id = "u214_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "加拿大和美国都位于北美洲",
        targetPinyin = "Jiānádà hé Měiguó dōu wèiyú Běiměizhōu",
        targetTranslation = "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
        sentenceWithBlank = "____ 和 美国 都 位于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("加拿大:Jiānádà", "北美洲:Běiměizhōu", "位于:wèiyú", "都:dōu"),
        correctAnswer = "加拿大,北美洲",
        audioToSpeak = "加拿大和美国都位于北美洲"
    ),
    Exercise(
        id = "u214_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "巴西是南美洲面积最大的国家",
        targetPinyin = "Bāxī shì Nánměizhōu miànjī zuìdà de guójiā",
        targetTranslation = "Brasil adalah negara terluas di Amerika Selatan.",
        sentenceWithBlank = "____ 是 南美洲 面积 最大 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("巴西:Bāxī", "国家:guójiā", "的:de", "南美洲:Nánměizhōu"),
        correctAnswer = "巴西,国家",
        audioToSpeak = "巴西是南美洲面积最大的国家"
    ),
    Exercise(
        id = "u214_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北美洲",
        targetPinyin = "Běiměizhōu",
        targetTranslation = "Amerika Utara",
        correctAnswer = "Amerika Utara",
        audioToSpeak = "北美洲",
        pictureOptions = listOf(
            PictureOption("u214_s7_p1_opt1_1", "Amerika Utara", "", R.drawable.art_tour_travel, true),
            PictureOption("u214_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u214_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南美洲",
        targetPinyin = "Nánměizhōu",
        targetTranslation = "Amerika Selatan",
        correctAnswer = "Amerika Selatan",
        audioToSpeak = "南美洲",
        pictureOptions = listOf(
            PictureOption("u214_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u214_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u214_s7_p1_opt2_1", "Amerika Selatan", "", R.drawable.art_tour_travel, true),
            PictureOption("u214_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u214_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s7_p1_m3_1", "北美洲", "Běiměizhōu", "Amerika Utara"),
            MatchPairItem("u214_s7_p1_m3_2", "南美洲", "Nánměizhōu", "Amerika Selatan")
        )
    ),

    Exercise(
        id = "u214_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Amerika Utara",
        sentenceWithBlank = "北美洲 (________)",
        targetHanzi = "北美洲",
        targetPinyin = "Běiměizhōu",
        correctAnswer = "beimeizhou",
        keyboardKeys = listOf("b", "e", "i", "m", "z", "h", "o", "u", "a", "n", "g", "s"),
        audioToSpeak = "北美洲"
    ),

    Exercise(
        id = "u214_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Amerika Selatan",
        sentenceWithBlank = "南美洲 (________)",
        targetHanzi = "南美洲",
        targetPinyin = "Nánměizhōu",
        correctAnswer = "nanmeizhou",
        keyboardKeys = listOf("n", "a", "m", "e", "i", "z", "h", "o", "u", "g", "s", "t"),
        audioToSpeak = "南美洲"
    ),

    Exercise(
        id = "u214_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "加拿大 和 美国 都 位于 北美洲",
        targetPinyin = "Jiānádà hé Měiguó dōu wèiyú Běiměizhōu",
        targetTranslation = "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
        correctAnswer = "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
        audioToSpeak = "加拿大和美国都位于北美洲",
        options = listOf(
            "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
            "Harap baca petunjuk dengan teliti lalu konsumsi sesuai dosis.",
            "Bepergian wisata, keselamatan adalah faktor utama.",
            "Matematika lanjutan adalah mata kuliah wajib jurusan kami."
        )
    ),

    Exercise(
        id = "u214_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "巴西 是 南美洲 面积 最大 的 国家",
        targetPinyin = "Bāxī shì Nánměizhōu miànjī zuìdà de guójiā",
        targetTranslation = "Brasil adalah negara terluas di Amerika Selatan.",
        correctAnswer = "Brasil adalah negara terluas di Amerika Selatan.",
        illustrationRes = 0,
        audioToSpeak = "巴西是南美洲面积最大的国家",
        options = listOf(
            "Brasil adalah negara terluas di Amerika Selatan.",
            "Saat tangan basah jangan sekali-kali menyentuh stopkontak listrik.",
            "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
            "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional."
        )
    ),

    Exercise(
        id = "u214_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
        targetHanzi = "加拿大 和 美国 都 位于 北美洲",
        targetPinyin = "Jiānádà hé Měiguó dōu wèiyú Běiměizhōu",
        wordChips = listOf("位于:wèiyú", "加拿大:Jiānádà", "北美洲:Běiměizhōu", "都:dōu", "美国:Měiguó", "和:hé"),
        correctAnswer = "加拿大,和,美国,都,位于,北美洲",
        illustrationRes = 0,
        audioToSpeak = "加拿大和美国都位于北美洲"
    ),

    Exercise(
        id = "u214_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Brasil adalah negara terluas di Amerika Selatan.",
        targetHanzi = "巴西 是 南美洲 面积 最大 的 国家",
        targetPinyin = "Bāxī shì Nánměizhōu miànjī zuìdà de guójiā",
        wordChips = listOf("的:de", "南美洲:Nánměizhōu", "最大:zuìdà", "国家:guójiā", "面积:miànjī", "是:shì", "巴西:Bāxī"),
        correctAnswer = "巴西,是,南美洲,面积,最大,的,国家",
        audioToSpeak = "巴西是南美洲面积最大的国家"
    )
)

val bab214Stage7Part2Exercises = listOf(
    Exercise(
        id = "u214_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南美洲",
        targetPinyin = "Nánměizhōu",
        targetTranslation = "Amerika Selatan",
        correctAnswer = "Amerika Selatan",
        audioToSpeak = "南美洲",
        pictureOptions = listOf(
            PictureOption("u214_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u214_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u214_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u214_s7_p2_opt1_1", "Amerika Selatan", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u214_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北美洲",
        targetPinyin = "Běiměizhōu",
        targetTranslation = "Amerika Utara",
        correctAnswer = "Amerika Utara",
        audioToSpeak = "北美洲",
        pictureOptions = listOf(
            PictureOption("u214_s7_p2_q2_pc1_opt3", "Amerika Utara", "", R.drawable.art_tour_travel, true),
            PictureOption("u214_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s7_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u214_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u214_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s7_p2_m2_1", "北美洲", "Běiměizhōu", "Amerika Utara"),
            MatchPairItem("u214_s7_p2_m2_2", "南美洲", "Nánměizhōu", "Amerika Selatan")
        )
    ),

    Exercise(
        id = "u214_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Amerika Selatan",
        sentenceWithBlank = "南美洲 (________)",
        targetHanzi = "南美洲",
        targetPinyin = "Nánměizhōu",
        correctAnswer = "nanmeizhou",
        keyboardKeys = listOf("n", "a", "m", "e", "i", "z", "h", "o", "u", "g", "s", "t"),
        audioToSpeak = "南美洲"
    ),

    Exercise(
        id = "u214_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 计划 明年 去 北美洲 参观 国家 公园",
        targetPinyin = "Tā jìhuà míngnián qù Běiměizhōu cānguān guójiā gōngyuán",
        targetTranslation = "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional.",
        correctAnswer = "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional.",
        audioToSpeak = "他计划明年去北美洲参观国家公园",
        options = listOf(
            "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional.",
            "Bepergian wisata, keselamatan adalah faktor utama.",
            "Matematika lanjutan adalah mata kuliah wajib jurusan kami.",
            "Tim editor sedang merevisi edisi baru kamus ini."
        )
    ),

    Exercise(
        id = "u214_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "南美洲 的 热带 雨林 生态 非常 丰富",
        targetPinyin = "Nánměizhōu de rèdài yǔlín shēngtài fēicháng fēngfù",
        targetTranslation = "Ekosistem hutan hujan tropis Amerika Selatan sangat kaya.",
        correctAnswer = "Ekosistem hutan hujan tropis Amerika Selatan sangat kaya.",
        illustrationRes = 0,
        audioToSpeak = "南美洲的热带雨林生态非常丰富",
        options = listOf(
            "Ekosistem hutan hujan tropis Amerika Selatan sangat kaya.",
            "Kanada dan Amerika Serikat keduanya terletak di Amerika Utara.",
            "Brasil adalah negara terluas di Amerika Selatan.",
            "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional."
        )
    ),

    Exercise(
        id = "u214_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berencana tahun depan ke Amerika Utara mengunjungi taman nasional.",
        targetHanzi = "他 计划 明年 去 北美洲 参观 国家 公园",
        targetPinyin = "Tā jìhuà míngnián qù Běiměizhōu cānguān guójiā gōngyuán",
        wordChips = listOf("明年:míngnián", "北美洲:Běiměizhōu", "公园:gōngyuán", "他:Tā", "参观:cānguān", "去:qù", "国家:guójiā", "计划:jìhuà"),
        correctAnswer = "他,计划,明年,去,北美洲,参观,国家,公园",
        illustrationRes = 0,
        audioToSpeak = "他计划明年去北美洲参观国家公园"
    ),

    Exercise(
        id = "u214_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekosistem hutan hujan tropis Amerika Selatan sangat kaya.",
        targetHanzi = "南美洲 的 热带 雨林 生态 非常 丰富",
        targetPinyin = "Nánměizhōu de rèdài yǔlín shēngtài fēicháng fēngfù",
        wordChips = listOf("的:de", "丰富:fēngfù", "热带:rèdài", "南美洲:Nánměizhōu", "雨林:yǔlín", "生态:shēngtài", "非常:fēicháng"),
        correctAnswer = "南美洲,的,热带,雨林,生态,非常,丰富",
        audioToSpeak = "南美洲的热带雨林生态非常丰富"
    )
)
