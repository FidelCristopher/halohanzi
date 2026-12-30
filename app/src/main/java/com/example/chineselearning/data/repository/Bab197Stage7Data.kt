package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage7Part1Exercises = listOf(
    Exercise(
        id = "u197_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这块手表的厚度只有八毫米",
        targetPinyin = "Zhè kuài shǒubiǎo de hòudù zhǐyǒu bā háomǐ",
        targetTranslation = "Ketebalan jam tangan ini hanya delapan milimeter.",
        dialogueSpeakerText = "澳大利亚位于大洋洲面积很大",
        dialogueSpeakerPinyin = "Àodàlìyà wèiyú Dàyángzhōu miànjī hěn dà",
        dialogueBlankIsFirst = true,
        wordChips = listOf("毫米:háomǐ", "手表:shǒubiǎo", "这:Zhè", "的:de", "厚度:hòudù", "块:kuài", "只有:zhǐyǒu", "八:bā"),
        correctAnswer = "这,块,手表,的,厚度,只有,八,毫米",
        audioToSpeak = "这块手表的厚度只有八毫米"
    ),
    Exercise(
        id = "u197_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "澳大利亚位于大洋洲面积很大",
        targetPinyin = "Àodàlìyà wèiyú Dàyángzhōu miànjī hěn dà",
        targetTranslation = "Australia terletak di Oseania dan luasnya sangat besar.",
        dialogueSpeakerText = "这块手表的厚度只有八毫米",
        dialogueSpeakerPinyin = "Zhè kuài shǒubiǎo de hòudù zhǐyǒu bā háomǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("位于:wèiyú", "很:hěn", "澳大利亚:Àodàlìyà", "大:dà", "大洋洲:Dàyángzhōu", "面积:miànjī"),
        correctAnswer = "澳大利亚,位于,大洋洲,面积,很,大",
        audioToSpeak = "澳大利亚位于大洋洲面积很大"
    ),
    Exercise(
        id = "u197_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这块手表的厚度只有八毫米",
        targetPinyin = "Zhè kuài shǒubiǎo de hòudù zhǐyǒu bā háomǐ",
        targetTranslation = "Ketebalan jam tangan ini hanya delapan milimeter.",
        sentenceWithBlank = "____ 块 手表 的 厚度 只有 八 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "毫米:háomǐ", "手表:shǒubiǎo", "的:de"),
        correctAnswer = "这,毫米",
        audioToSpeak = "这块手表的厚度只有八毫米"
    ),
    Exercise(
        id = "u197_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "澳大利亚位于大洋洲面积很大",
        targetPinyin = "Àodàlìyà wèiyú Dàyángzhōu miànjī hěn dà",
        targetTranslation = "Australia terletak di Oseania dan luasnya sangat besar.",
        sentenceWithBlank = "____ 位于 大洋洲 面积 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("澳大利亚:Àodàlìyà", "大:dà", "位于:wèiyú", "很:hěn"),
        correctAnswer = "澳大利亚,大",
        audioToSpeak = "澳大利亚位于大洋洲面积很大"
    ),
    Exercise(
        id = "u197_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫米",
        targetPinyin = "háomǐ",
        targetTranslation = "milimeter",
        correctAnswer = "milimeter",
        audioToSpeak = "毫米",
        pictureOptions = listOf(
            PictureOption("u197_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u197_s7_p1_opt1_1", "milimeter", "", R.drawable.art_body_height, true),
            PictureOption("u197_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u197_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大洋洲",
        targetPinyin = "Dàyángzhōu",
        targetTranslation = "Oseania",
        correctAnswer = "Oseania",
        audioToSpeak = "大洋洲",
        pictureOptions = listOf(
            PictureOption("u197_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u197_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u197_s7_p1_opt2_1", "Oseania", "", R.drawable.art_tour_travel, true),
            PictureOption("u197_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u197_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s7_p1_m3_1", "毫米", "háomǐ", "milimeter"),
            MatchPairItem("u197_s7_p1_m3_2", "大洋洲", "Dàyángzhōu", "Oseania")
        )
    ),

    Exercise(
        id = "u197_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "milimeter",
        sentenceWithBlank = "毫米 (________)",
        targetHanzi = "毫米",
        targetPinyin = "háomǐ",
        correctAnswer = "haomi",
        keyboardKeys = listOf("h", "a", "o", "m", "i", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "毫米"
    ),

    Exercise(
        id = "u197_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Oseania",
        sentenceWithBlank = "大洋洲 (________)",
        targetHanzi = "大洋洲",
        targetPinyin = "Dàyángzhōu",
        correctAnswer = "dayangzhou",
        keyboardKeys = listOf("d", "a", "y", "n", "g", "z", "h", "o", "u", "e", "i", "s"),
        audioToSpeak = "大洋洲"
    ),

    Exercise(
        id = "u197_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 块 手表 的 厚度 只有 八 毫米",
        targetPinyin = "Zhè kuài shǒubiǎo de hòudù zhǐyǒu bā háomǐ",
        targetTranslation = "Ketebalan jam tangan ini hanya delapan milimeter.",
        correctAnswer = "Ketebalan jam tangan ini hanya delapan milimeter.",
        audioToSpeak = "这块手表的厚度只有八毫米",
        options = listOf(
            "Ketebalan jam tangan ini hanya delapan milimeter.",
            "Kesadaran lingkungan masyarakat hari demi hari makin kuat.",
            "Adik semester ini belajar sangat giat.",
            "Selamat kamu resmi diterima di perusahaan impian."
        )
    ),

    Exercise(
        id = "u197_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "澳大利亚 位于 大洋洲 面积 很 大",
        targetPinyin = "Àodàlìyà wèiyú Dàyángzhōu miànjī hěn dà",
        targetTranslation = "Australia terletak di Oseania dan luasnya sangat besar.",
        correctAnswer = "Australia terletak di Oseania dan luasnya sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "澳大利亚位于大洋洲面积很大",
        options = listOf(
            "Australia terletak di Oseania dan luasnya sangat besar.",
            "Saran ini selain hemat juga sangat layak dijalankan.",
            "Ketebalan jam tangan ini hanya delapan milimeter.",
            "Curah hujan hari ini mencapai tiga puluh milimeter."
        )
    ),

    Exercise(
        id = "u197_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketebalan jam tangan ini hanya delapan milimeter.",
        targetHanzi = "这 块 手表 的 厚度 只有 八 毫米",
        targetPinyin = "Zhè kuài shǒubiǎo de hòudù zhǐyǒu bā háomǐ",
        wordChips = listOf("毫米:háomǐ", "手表:shǒubiǎo", "这:Zhè", "的:de", "厚度:hòudù", "块:kuài", "只有:zhǐyǒu", "八:bā"),
        correctAnswer = "这,块,手表,的,厚度,只有,八,毫米",
        illustrationRes = 0,
        audioToSpeak = "这块手表的厚度只有八毫米"
    ),

    Exercise(
        id = "u197_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Australia terletak di Oseania dan luasnya sangat besar.",
        targetHanzi = "澳大利亚 位于 大洋洲 面积 很 大",
        targetPinyin = "Àodàlìyà wèiyú Dàyángzhōu miànjī hěn dà",
        wordChips = listOf("位于:wèiyú", "很:hěn", "澳大利亚:Àodàlìyà", "大:dà", "大洋洲:Dàyángzhōu", "面积:miànjī"),
        correctAnswer = "澳大利亚,位于,大洋洲,面积,很,大",
        audioToSpeak = "澳大利亚位于大洋洲面积很大"
    )
)

val bab197Stage7Part2Exercises = listOf(
    Exercise(
        id = "u197_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大洋洲",
        targetPinyin = "Dàyángzhōu",
        targetTranslation = "Oseania",
        correctAnswer = "Oseania",
        audioToSpeak = "大洋洲",
        pictureOptions = listOf(
            PictureOption("u197_s7_p2_opt1_1", "Oseania", "", R.drawable.art_tour_travel, true),
            PictureOption("u197_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u197_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u197_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u197_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫米",
        targetPinyin = "háomǐ",
        targetTranslation = "milimeter",
        correctAnswer = "milimeter",
        audioToSpeak = "毫米",
        pictureOptions = listOf(
            PictureOption("u197_s7_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u197_s7_p2_q2_pc1_opt1", "milimeter", "", R.drawable.art_body_height, true),
            PictureOption("u197_s7_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u197_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u197_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s7_p2_m2_1", "毫米", "háomǐ", "milimeter"),
            MatchPairItem("u197_s7_p2_m2_2", "大洋洲", "Dàyángzhōu", "Oseania")
        )
    ),

    Exercise(
        id = "u197_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Oseania",
        sentenceWithBlank = "大洋洲 (________)",
        targetHanzi = "大洋洲",
        targetPinyin = "Dàyángzhōu",
        correctAnswer = "dayangzhou",
        keyboardKeys = listOf("d", "a", "y", "n", "g", "z", "h", "o", "u", "e", "i", "s"),
        audioToSpeak = "大洋洲"
    ),

    Exercise(
        id = "u197_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 降雨量 达到 了 三十 毫米",
        targetPinyin = "Jīntiān de jiàngyǔliàng dádào le sānshí háomǐ",
        targetTranslation = "Curah hujan hari ini mencapai tiga puluh milimeter.",
        correctAnswer = "Curah hujan hari ini mencapai tiga puluh milimeter.",
        audioToSpeak = "今天的降雨量达到了三十毫米",
        options = listOf(
            "Curah hujan hari ini mencapai tiga puluh milimeter.",
            "Adik semester ini belajar sangat giat.",
            "Selamat kamu resmi diterima di perusahaan impian.",
            "Jalur ini khusus untuk bus umum."
        )
    ),

    Exercise(
        id = "u197_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大洋洲 有 许多 独特 的 动物",
        targetPinyin = "Dàyángzhōu yǒu xǔduō dútè de dòngwù",
        targetTranslation = "Oseania memiliki banyak satwa yang unik.",
        correctAnswer = "Oseania memiliki banyak satwa yang unik.",
        illustrationRes = 0,
        audioToSpeak = "大洋洲有许多独特的动物",
        options = listOf(
            "Oseania memiliki banyak satwa yang unik.",
            "Ketebalan jam tangan ini hanya delapan milimeter.",
            "Australia terletak di Oseania dan luasnya sangat besar.",
            "Curah hujan hari ini mencapai tiga puluh milimeter."
        )
    ),

    Exercise(
        id = "u197_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Curah hujan hari ini mencapai tiga puluh milimeter.",
        targetHanzi = "今天 的 降雨量 达到 了 三十 毫米",
        targetPinyin = "Jīntiān de jiàngyǔliàng dádào le sānshí háomǐ",
        wordChips = listOf("达到:dádào", "今天:Jīntiān", "降雨量:jiàngyǔliàng", "的:de", "三十:sānshí", "毫米:háomǐ", "了:le"),
        correctAnswer = "今天,的,降雨量,达到,了,三十,毫米",
        illustrationRes = 0,
        audioToSpeak = "今天的降雨量达到了三十毫米"
    ),

    Exercise(
        id = "u197_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Oseania memiliki banyak satwa yang unik.",
        targetHanzi = "大洋洲 有 许多 独特 的 动物",
        targetPinyin = "Dàyángzhōu yǒu xǔduō dútè de dòngwù",
        wordChips = listOf("许多:xǔduō", "大洋洲:Dàyángzhōu", "有:yǒu", "独特:dútè", "的:de", "动物:dòngwù"),
        correctAnswer = "大洋洲,有,许多,独特,的,动物",
        audioToSpeak = "大洋洲有许多独特的动物"
    )
)
