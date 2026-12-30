package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage7Part1Exercises = listOf(
    Exercise(
        id = "u60_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个笑话很好玩。",
        targetPinyin = "Zhège xiàohua hěn hǎowán.",
        targetTranslation = "Lelucon ini sangat lucu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "这个:Zhège", "笑话:xiàohua", "好玩。:hǎowán."),
        correctAnswer = "这个,笑话,很,好玩。",
        audioToSpeak = "这个笑话很好玩。"
    ),
    Exercise(
        id = "u60_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们想法相反。",
        targetPinyin = "Wǒmen xiǎngfǎ xiāngfǎn.",
        targetTranslation = "Pemikiran kami berlawanan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("想法:xiǎngfǎ", "我们:Wǒmen", "相反。:xiāngfǎn."),
        correctAnswer = "我们,想法,相反。",
        audioToSpeak = "我们想法相反。"
    ),
    Exercise(
        id = "u60_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个笑话很好玩。",
        targetPinyin = "Zhège xiàohua hěn hǎowán.",
        targetTranslation = "Lelucon ini sangat lucu.",
        sentenceWithBlank = "____ 笑话 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好玩。:hǎowán.", "很:hěn", "笑话:xiàohua"),
        correctAnswer = "这个,好玩。",
        audioToSpeak = "这个笑话很好玩。"
    ),
    Exercise(
        id = "u60_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们想法相反。",
        targetPinyin = "Wǒmen xiǎngfǎ xiāngfǎn.",
        targetTranslation = "Pemikiran kami berlawanan.",
        sentenceWithBlank = "____ 想法 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "相反。:xiāngfǎn.", "想法:xiǎngfǎ", "很:hěn"),
        correctAnswer = "我们,相反。",
        audioToSpeak = "我们想法相反。"
    ),
    Exercise(
        id = "u60_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相反",
        targetPinyin = "xiāngfǎn",
        targetTranslation = "Sebaliknya / berlawanan",
        correctAnswer = "Sebaliknya / berlawanan",
        audioToSpeak = "相反",
        pictureOptions = listOf(
            PictureOption("u60_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u60_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s7_p1_opt1_1", "Sebaliknya / berlawanan", "", R.drawable.art_digi_camera, true),
            PictureOption("u60_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u60_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑话",
        targetPinyin = "xiàohua",
        targetTranslation = "Lelucon / candaan",
        correctAnswer = "Lelucon / candaan",
        audioToSpeak = "笑话",
        pictureOptions = listOf(
            PictureOption("u60_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s7_p1_opt2_1", "Lelucon / candaan", "", R.drawable.art_body_face, true),
            PictureOption("u60_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u60_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s7_p1_m3_1", "相反", "xiāngfǎn", "Sebaliknya / berlawanan"),
            MatchPairItem("u60_s7_p1_m3_2", "笑话", "xiàohua", "Lelucon / candaan")
        )
    ),

    Exercise(
        id = "u60_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebaliknya / berlawanan",
        sentenceWithBlank = "相反 (________)",
        targetHanzi = "相反",
        targetPinyin = "xiāngfǎn",
        correctAnswer = "xiangfan",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "f", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相反"
    ),

    Exercise(
        id = "u60_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lelucon / candaan",
        sentenceWithBlank = "笑话 (________)",
        targetHanzi = "笑话",
        targetPinyin = "xiàohua",
        correctAnswer = "xiaohua",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "笑话"
    ),

    Exercise(
        id = "u60_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 笑话 很 好玩。",
        targetPinyin = "Zhège xiàohua hěn hǎowán.",
        targetTranslation = "Lelucon ini sangat lucu.",
        correctAnswer = "Lelucon ini sangat lucu.",
        audioToSpeak = "这个笑话很好玩。",
        options = listOf(
            "Lelucon ini sangat lucu.",
            "Saya belum menerima balasannya.",
            "Saya menerima saranmu.",
            "Dia menolak saya."
        )
    ),

    Exercise(
        id = "u60_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 想法 相反。",
        targetPinyin = "Wǒmen xiǎngfǎ xiāngfǎn.",
        targetTranslation = "Pemikiran kami berlawanan.",
        correctAnswer = "Pemikiran kami berlawanan.",
        illustrationRes = 0,
        audioToSpeak = "我们想法相反。",
        options = listOf(
            "Pemikiran kami berlawanan.",
            "Ayah berjanji mengajak saya bermain di akhir pekan.",
            "Lelucon ini sangat lucu.",
            "Dia suka menceritakan lelucon kepada teman-teman."
        )
    ),

    Exercise(
        id = "u60_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lelucon ini sangat lucu.",
        targetHanzi = "这个 笑话 很 好玩。",
        targetPinyin = "Zhège xiàohua hěn hǎowán.",
        wordChips = listOf("很:hěn", "这个:Zhège", "笑话:xiàohua", "好玩。:hǎowán."),
        correctAnswer = "这个,笑话,很,好玩。",
        illustrationRes = 0,
        audioToSpeak = "这个笑话很好玩。"
    ),

    Exercise(
        id = "u60_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemikiran kami berlawanan.",
        targetHanzi = "我们 想法 相反。",
        targetPinyin = "Wǒmen xiǎngfǎ xiāngfǎn.",
        wordChips = listOf("想法:xiǎngfǎ", "我们:Wǒmen", "相反。:xiāngfǎn."),
        correctAnswer = "我们,想法,相反。",
        audioToSpeak = "我们想法相反。"
    )
)

val bab60Stage7Part2Exercises = listOf(
    Exercise(
        id = "u60_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笑话",
        targetPinyin = "xiàohua",
        targetTranslation = "Lelucon / candaan",
        correctAnswer = "Lelucon / candaan",
        audioToSpeak = "笑话",
        pictureOptions = listOf(
            PictureOption("u60_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s7_p2_opt1_1", "Lelucon / candaan", "", R.drawable.art_body_face, true),
            PictureOption("u60_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u60_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相反",
        targetPinyin = "xiāngfǎn",
        targetTranslation = "Sebaliknya / berlawanan",
        correctAnswer = "Sebaliknya / berlawanan",
        audioToSpeak = "相反",
        pictureOptions = listOf(
            PictureOption("u60_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u60_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u60_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u60_s7_p2_q2_pc1_opt3", "Sebaliknya / berlawanan", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u60_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s7_p2_m2_1", "相反", "xiāngfǎn", "Sebaliknya / berlawanan"),
            MatchPairItem("u60_s7_p2_m2_2", "笑话", "xiàohua", "Lelucon / candaan")
        )
    ),

    Exercise(
        id = "u60_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lelucon / candaan",
        sentenceWithBlank = "笑话 (________)",
        targetHanzi = "笑话",
        targetPinyin = "xiàohua",
        correctAnswer = "xiaohua",
        keyboardKeys = listOf("x", "i", "a", "o", "h", "u", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "笑话"
    ),

    Exercise(
        id = "u60_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 喜欢 给 朋友 讲 笑话。",
        targetPinyin = "Tā xǐhuan gěi péngyou jiǎng xiàohua.",
        targetTranslation = "Dia suka menceritakan lelucon kepada teman-teman.",
        correctAnswer = "Dia suka menceritakan lelucon kepada teman-teman.",
        audioToSpeak = "他喜欢给朋友讲笑话。",
        options = listOf(
            "Dia suka menceritakan lelucon kepada teman-teman.",
            "Saya menerima saranmu.",
            "Dia menolak saya.",
            "Saya menyarankan kita berangkat lebih awal besok."
        )
    ),

    Exercise(
        id = "u60_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 喜欢 热， 妹妹 刚好 相反。",
        targetPinyin = "Jiějie xǐhuan rè, mèimei gānghǎo xiāngfǎn.",
        targetTranslation = "Kakak suka panas, adik justru sebaliknya.",
        correctAnswer = "Kakak suka panas, adik justru sebaliknya.",
        illustrationRes = 0,
        audioToSpeak = "姐姐喜欢热，妹妹刚好相反。",
        options = listOf(
            "Kakak suka panas, adik justru sebaliknya.",
            "Lelucon ini sangat lucu.",
            "Pemikiran kami berlawanan.",
            "Dia suka menceritakan lelucon kepada teman-teman."
        )
    ),

    Exercise(
        id = "u60_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia suka menceritakan lelucon kepada teman-teman.",
        targetHanzi = "他 喜欢 给 朋友 讲 笑话。",
        targetPinyin = "Tā xǐhuan gěi péngyou jiǎng xiàohua.",
        wordChips = listOf("笑话。:xiàohua.", "给:gěi", "喜欢:xǐhuan", "他:Tā", "朋友:péngyou", "讲:jiǎng"),
        correctAnswer = "他,喜欢,给,朋友,讲,笑话。",
        illustrationRes = 0,
        audioToSpeak = "他喜欢给朋友讲笑话。"
    ),

    Exercise(
        id = "u60_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak suka panas, adik justru sebaliknya.",
        targetHanzi = "姐姐 喜欢 热， 妹妹 刚好 相反。",
        targetPinyin = "Jiějie xǐhuan rè, mèimei gānghǎo xiāngfǎn.",
        wordChips = listOf("相反。:xiāngfǎn.", "热，:rè,", "刚好:gānghǎo", "姐姐:Jiějie", "妹妹:mèimei", "喜欢:xǐhuan"),
        correctAnswer = "姐姐,喜欢,热，,妹妹,刚好,相反。",
        audioToSpeak = "姐姐喜欢热，妹妹刚好相反。"
    )
)
