package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage5Part1Exercises = listOf(
    Exercise(
        id = "u192_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年的气候条件较为温和",
        targetPinyin = "Jīnnián de qìhòu tiáojiàn jiàowéi wēnhé",
        targetTranslation = "Kondisi iklim tahun ini relatif sejuk.",
        dialogueSpeakerText = "这项计划面临着诸多挑战",
        dialogueSpeakerPinyin = "Zhè xiàng jìhuà miànlín zhe zhūduō tiǎozhàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "条件:tiáojiàn", "今年:Jīnnián", "温和:wēnhé", "较为:jiàowéi", "气候:qìhòu"),
        correctAnswer = "今年,的,气候,条件,较为,温和",
        audioToSpeak = "今年的气候条件较为温和"
    ),
    Exercise(
        id = "u192_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这项计划面临着诸多挑战",
        targetPinyin = "Zhè xiàng jìhuà miànlín zhe zhūduō tiǎozhàn",
        targetTranslation = "Rencana ini menghadapi berbagai tantangan.",
        dialogueSpeakerText = "今年的气候条件较为温和",
        dialogueSpeakerPinyin = "Jīnnián de qìhòu tiáojiàn jiàowéi wēnhé",
        dialogueBlankIsFirst = false,
        wordChips = listOf("计划:jìhuà", "项:xiàng", "诸多:zhūduō", "面临:miànlín", "挑战:tiǎozhàn", "着:zhe", "这:Zhè"),
        correctAnswer = "这,项,计划,面临,着,诸多,挑战",
        audioToSpeak = "这项计划面临着诸多挑战"
    ),
    Exercise(
        id = "u192_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年的气候条件较为温和",
        targetPinyin = "Jīnnián de qìhòu tiáojiàn jiàowéi wēnhé",
        targetTranslation = "Kondisi iklim tahun ini relatif sejuk.",
        sentenceWithBlank = "____ 的 气候 条件 较为 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "温和:wēnhé", "的:de", "条件:tiáojiàn"),
        correctAnswer = "今年,温和",
        audioToSpeak = "今年的气候条件较为温和"
    ),
    Exercise(
        id = "u192_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这项计划面临着诸多挑战",
        targetPinyin = "Zhè xiàng jìhuà miànlín zhe zhūduō tiǎozhàn",
        targetTranslation = "Rencana ini menghadapi berbagai tantangan.",
        sentenceWithBlank = "____ 项 计划 面临 着 诸多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "挑战:tiǎozhàn", "计划:jìhuà", "项:xiàng"),
        correctAnswer = "这,挑战",
        audioToSpeak = "这项计划面临着诸多挑战"
    ),
    Exercise(
        id = "u192_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "较为",
        targetPinyin = "jiàowéi",
        targetTranslation = "relatif / cukup",
        correctAnswer = "relatif / cukup",
        audioToSpeak = "较为",
        pictureOptions = listOf(
            PictureOption("u192_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u192_s5_p1_opt1_1", "relatif / cukup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u192_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u192_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u192_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诸多",
        targetPinyin = "zhūduō",
        targetTranslation = "berbagai / banyak",
        correctAnswer = "berbagai / banyak",
        audioToSpeak = "诸多",
        pictureOptions = listOf(
            PictureOption("u192_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u192_s5_p1_opt2_1", "berbagai / banyak", "", R.drawable.art_digi_internet, true),
            PictureOption("u192_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u192_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u192_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为何",
        targetPinyin = "wèihé",
        targetTranslation = "mengapa (formal)",
        correctAnswer = "mengapa (formal)",
        audioToSpeak = "为何",
        pictureOptions = listOf(
            PictureOption("u192_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u192_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u192_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u192_s5_p1_q3_pc1_opt4", "mengapa (formal)", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u192_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s5_p1_m3_1", "较为", "jiàowéi", "relatif / cukup"),
            MatchPairItem("u192_s5_p1_m3_2", "诸多", "zhūduō", "berbagai / banyak"),
            MatchPairItem("u192_s5_p1_m3_3", "为何", "wèihé", "mengapa (formal)")
        )
    ),

    Exercise(
        id = "u192_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "relatif / cukup",
        sentenceWithBlank = "较为 (________)",
        targetHanzi = "较为",
        targetPinyin = "jiàowéi",
        correctAnswer = "jiaowei",
        keyboardKeys = listOf("j", "i", "a", "o", "w", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "较为"
    ),

    Exercise(
        id = "u192_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbagai / banyak",
        sentenceWithBlank = "诸多 (________)",
        targetHanzi = "诸多",
        targetPinyin = "zhūduō",
        correctAnswer = "zhuduo",
        keyboardKeys = listOf("z", "h", "u", "d", "o", "a", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "诸多"
    ),

    Exercise(
        id = "u192_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 的 气候 条件 较为 温和",
        targetPinyin = "Jīnnián de qìhòu tiáojiàn jiàowéi wēnhé",
        targetTranslation = "Kondisi iklim tahun ini relatif sejuk.",
        correctAnswer = "Kondisi iklim tahun ini relatif sejuk.",
        audioToSpeak = "今年的气候条件较为温和",
        options = listOf(
            "Kondisi iklim tahun ini relatif sejuk.",
            "Pasar wisata kota ini potensinya sangat besar.",
            "Produk perawatan kulit ini memakai bahan alami.",
            "Kebakaran ini disebabkan oleh faktor manusia."
        )
    ),

    Exercise(
        id = "u192_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 项 计划 面临 着 诸多 挑战",
        targetPinyin = "Zhè xiàng jìhuà miànlín zhe zhūduō tiǎozhàn",
        targetTranslation = "Rencana ini menghadapi berbagai tantangan.",
        correctAnswer = "Rencana ini menghadapi berbagai tantangan.",
        illustrationRes = 0,
        audioToSpeak = "这项计划面临着诸多挑战",
        options = listOf(
            "Rencana ini menghadapi berbagai tantangan.",
            "Mengapa kamu tiba-tiba mengubah keputusan?",
            "Rencana ini cukup aman dan layak diterapkan.",
            "Jangan mempersulit dia, dia juga tidak bisa memutuskan."
        )
    ),

    Exercise(
        id = "u192_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kondisi iklim tahun ini relatif sejuk.",
        targetHanzi = "今年 的 气候 条件 较为 温和",
        targetPinyin = "Jīnnián de qìhòu tiáojiàn jiàowéi wēnhé",
        wordChips = listOf("的:de", "条件:tiáojiàn", "今年:Jīnnián", "温和:wēnhé", "较为:jiàowéi", "气候:qìhòu"),
        correctAnswer = "今年,的,气候,条件,较为,温和",
        illustrationRes = 0,
        audioToSpeak = "今年的气候条件较为温和"
    ),

    Exercise(
        id = "u192_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana ini menghadapi berbagai tantangan.",
        targetHanzi = "这 项 计划 面临 着 诸多 挑战",
        targetPinyin = "Zhè xiàng jìhuà miànlín zhe zhūduō tiǎozhàn",
        wordChips = listOf("计划:jìhuà", "项:xiàng", "诸多:zhūduō", "面临:miànlín", "挑战:tiǎozhàn", "着:zhe", "这:Zhè"),
        correctAnswer = "这,项,计划,面临,着,诸多,挑战",
        audioToSpeak = "这项计划面临着诸多挑战"
    )
)

val bab192Stage5Part2Exercises = listOf(
    Exercise(
        id = "u192_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诸多",
        targetPinyin = "zhūduō",
        targetTranslation = "berbagai / banyak",
        correctAnswer = "berbagai / banyak",
        audioToSpeak = "诸多",
        pictureOptions = listOf(
            PictureOption("u192_s5_p2_opt1_1", "berbagai / banyak", "", R.drawable.art_digi_internet, true),
            PictureOption("u192_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u192_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u192_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为何",
        targetPinyin = "wèihé",
        targetTranslation = "mengapa (formal)",
        correctAnswer = "mengapa (formal)",
        audioToSpeak = "为何",
        pictureOptions = listOf(
            PictureOption("u192_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u192_s5_p2_opt2_1", "mengapa (formal)", "", R.drawable.art_log_question, true),
            PictureOption("u192_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u192_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u192_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "较为",
        targetPinyin = "jiàowéi",
        targetTranslation = "relatif / cukup",
        correctAnswer = "relatif / cukup",
        audioToSpeak = "较为",
        pictureOptions = listOf(
            PictureOption("u192_s5_p2_q3_pc1_opt4", "relatif / cukup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u192_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u192_s5_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u192_s5_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u192_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s5_p2_m3_1", "较为", "jiàowéi", "relatif / cukup"),
            MatchPairItem("u192_s5_p2_m3_2", "诸多", "zhūduō", "berbagai / banyak"),
            MatchPairItem("u192_s5_p2_m3_3", "为何", "wèihé", "mengapa (formal)")
        )
    ),

    Exercise(
        id = "u192_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbagai / banyak",
        sentenceWithBlank = "诸多 (________)",
        targetHanzi = "诸多",
        targetPinyin = "zhūduō",
        correctAnswer = "zhuduo",
        keyboardKeys = listOf("z", "h", "u", "d", "o", "a", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "诸多"
    ),

    Exercise(
        id = "u192_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapa (formal)",
        sentenceWithBlank = "为何 (________)",
        targetHanzi = "为何",
        targetPinyin = "wèihé",
        correctAnswer = "weihe",
        keyboardKeys = listOf("w", "e", "i", "h", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "为何"
    ),

    Exercise(
        id = "u192_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 为何 突然 改变 了 主意",
        targetPinyin = "Nǐ wèihé tūrán gǎibiàn le zhǔyi",
        targetTranslation = "Mengapa kamu tiba-tiba mengubah keputusan?",
        correctAnswer = "Mengapa kamu tiba-tiba mengubah keputusan?",
        audioToSpeak = "你为何突然改变了主意",
        options = listOf(
            "Mengapa kamu tiba-tiba mengubah keputusan?",
            "Produk perawatan kulit ini memakai bahan alami.",
            "Kebakaran ini disebabkan oleh faktor manusia.",
            "Di dunia ini tidak ada makan siang gratis."
        )
    ),

    Exercise(
        id = "u192_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 方案 较为 稳妥 值得 采纳",
        targetPinyin = "Zhège fāng’àn jiàowéi wěntuǒ zhídé cǎinà",
        targetTranslation = "Rencana ini cukup aman dan layak diterapkan.",
        correctAnswer = "Rencana ini cukup aman dan layak diterapkan.",
        illustrationRes = 0,
        audioToSpeak = "这个方案较为稳妥值得采纳",
        options = listOf(
            "Rencana ini cukup aman dan layak diterapkan.",
            "Mengapa kamu tiba-tiba mengubah keputusan?",
            "Jangan mempersulit dia, dia juga tidak bisa memutuskan.",
            "Kami mengikuti pelatihan selama tiga hari."
        )
    ),

    Exercise(
        id = "u192_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengapa kamu tiba-tiba mengubah keputusan?",
        targetHanzi = "你 为何 突然 改变 了 主意",
        targetPinyin = "Nǐ wèihé tūrán gǎibiàn le zhǔyi",
        wordChips = listOf("主意:zhǔyi", "为何:wèihé", "改变:gǎibiàn", "突然:tūrán", "你:Nǐ", "了:le"),
        correctAnswer = "你,为何,突然,改变,了,主意",
        illustrationRes = 0,
        audioToSpeak = "你为何突然改变了主意"
    ),

    Exercise(
        id = "u192_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana ini cukup aman dan layak diterapkan.",
        targetHanzi = "这个 方案 较为 稳妥 值得 采纳",
        targetPinyin = "Zhège fāng’àn jiàowéi wěntuǒ zhídé cǎinà",
        wordChips = listOf("这个:Zhège", "稳妥:wěntuǒ", "采纳:cǎinà", "较为:jiàowéi", "值得:zhídé", "方案:fāng’àn"),
        correctAnswer = "这个,方案,较为,稳妥,值得,采纳",
        audioToSpeak = "这个方案较为稳妥值得采纳"
    )
)
