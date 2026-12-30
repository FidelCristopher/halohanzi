package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage2Part1Exercises = listOf(
    Exercise(
        id = "u60_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是重点。",
        targetPinyin = "Zhè shì zhòngdiǎn.",
        targetTranslation = "Ini adalah poin utamanya.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "重点。:zhòngdiǎn.", "这:Zhè"),
        correctAnswer = "这,是,重点。",
        audioToSpeak = "这是重点。"
    ),
    Exercise(
        id = "u60_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我帮你提包。",
        targetPinyin = "Wǒ bāng nǐ tí bāo.",
        targetTranslation = "Saya bantu kamu menjinjing tas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "包。:bāo.", "帮:bāng", "提:tí", "你:nǐ"),
        correctAnswer = "我,帮,你,提,包。",
        audioToSpeak = "我帮你提包。"
    ),
    Exercise(
        id = "u60_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是重点。",
        targetPinyin = "Zhè shì zhòngdiǎn.",
        targetTranslation = "Ini adalah poin utamanya.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "重点。:zhòngdiǎn.", "是:shì", "我:Wǒ"),
        correctAnswer = "这,重点。",
        audioToSpeak = "这是重点。"
    ),
    Exercise(
        id = "u60_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我帮你提包。",
        targetPinyin = "Wǒ bāng nǐ tí bāo.",
        targetTranslation = "Saya bantu kamu menjinjing tas.",
        sentenceWithBlank = "____ 帮 你 提 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "包。:bāo.", "帮:bāng", "提:tí"),
        correctAnswer = "我,包。",
        audioToSpeak = "我帮你提包。"
    ),
    Exercise(
        id = "u60_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提",
        targetPinyin = "tí",
        targetTranslation = "Mengajukan / menjinjing",
        correctAnswer = "Mengajukan / menjinjing",
        audioToSpeak = "提",
        pictureOptions = listOf(
            PictureOption("u60_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u60_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u60_s2_p1_opt1_1", "Mengajukan / menjinjing", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u60_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提到",
        targetPinyin = "tídào",
        targetTranslation = "Menyebutkan",
        correctAnswer = "Menyebutkan",
        audioToSpeak = "提到",
        pictureOptions = listOf(
            PictureOption("u60_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u60_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u60_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s2_p1_opt2_1", "Menyebutkan", "", R.drawable.art_social_discussion, true)
        )
    ),

    Exercise(
        id = "u60_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重点",
        targetPinyin = "zhòngdiǎn",
        targetTranslation = "Poin kunci / fokus",
        correctAnswer = "Poin kunci / fokus",
        audioToSpeak = "重点",
        pictureOptions = listOf(
            PictureOption("u60_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u60_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u60_s2_p1_q3_pc1_opt1", "Poin kunci / fokus", "", R.drawable.art_time_clock, true),
            PictureOption("u60_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u60_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s2_p1_m3_1", "提", "tí", "Mengajukan / menjinjing"),
            MatchPairItem("u60_s2_p1_m3_2", "提到", "tídào", "Menyebutkan"),
            MatchPairItem("u60_s2_p1_m3_3", "重点", "zhòngdiǎn", "Poin kunci / fokus")
        )
    ),

    Exercise(
        id = "u60_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengajukan / menjinjing",
        sentenceWithBlank = "提 (________)",
        targetHanzi = "提",
        targetPinyin = "tí",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "提"
    ),

    Exercise(
        id = "u60_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebutkan",
        sentenceWithBlank = "提到 (________)",
        targetHanzi = "提到",
        targetPinyin = "tídào",
        correctAnswer = "tidao",
        keyboardKeys = listOf("t", "i", "d", "a", "o", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "提到"
    ),

    Exercise(
        id = "u60_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 重点。",
        targetPinyin = "Zhè shì zhòngdiǎn.",
        targetTranslation = "Ini adalah poin utamanya.",
        correctAnswer = "Ini adalah poin utamanya.",
        audioToSpeak = "这是重点。",
        options = listOf(
            "Ini adalah poin utamanya.",
            "Guru barusan menyebutkan namamu.",
            "Saat mengulang pelajaran harus melihat poin utama.",
            "Tolong jelaskan sebentar."
        )
    ),

    Exercise(
        id = "u60_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 帮 你 提 包。",
        targetPinyin = "Wǒ bāng nǐ tí bāo.",
        targetTranslation = "Saya bantu kamu menjinjing tas.",
        correctAnswer = "Saya bantu kamu menjinjing tas.",
        illustrationRes = 0,
        audioToSpeak = "我帮你提包。",
        options = listOf(
            "Saya bantu kamu menjinjing tas.",
            "Saya menyatakan terima kasih.",
            "Guru menjelaskan kata ini kepada kami.",
            "Tolong lihat dulu petunjuk ini."
        )
    ),

    Exercise(
        id = "u60_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah poin utamanya.",
        targetHanzi = "这 是 重点。",
        targetPinyin = "Zhè shì zhòngdiǎn.",
        wordChips = listOf("是:shì", "重点。:zhòngdiǎn.", "这:Zhè"),
        correctAnswer = "这,是,重点。",
        illustrationRes = 0,
        audioToSpeak = "这是重点。"
    ),

    Exercise(
        id = "u60_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya bantu kamu menjinjing tas.",
        targetHanzi = "我 帮 你 提 包。",
        targetPinyin = "Wǒ bāng nǐ tí bāo.",
        wordChips = listOf("我:Wǒ", "包。:bāo.", "帮:bāng", "提:tí", "你:nǐ"),
        correctAnswer = "我,帮,你,提,包。",
        audioToSpeak = "我帮你提包。"
    )
)

val bab60Stage2Part2Exercises = listOf(
    Exercise(
        id = "u60_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提到",
        targetPinyin = "tídào",
        targetTranslation = "Menyebutkan",
        correctAnswer = "Menyebutkan",
        audioToSpeak = "提到",
        pictureOptions = listOf(
            PictureOption("u60_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u60_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u60_s2_p2_opt1_1", "Menyebutkan", "", R.drawable.art_social_discussion, true),
            PictureOption("u60_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u60_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重点",
        targetPinyin = "zhòngdiǎn",
        targetTranslation = "Poin kunci / fokus",
        correctAnswer = "Poin kunci / fokus",
        audioToSpeak = "重点",
        pictureOptions = listOf(
            PictureOption("u60_s2_p2_opt2_1", "Poin kunci / fokus", "", R.drawable.art_time_clock, true),
            PictureOption("u60_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u60_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u60_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u60_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提",
        targetPinyin = "tí",
        targetTranslation = "Mengajukan / menjinjing",
        correctAnswer = "Mengajukan / menjinjing",
        audioToSpeak = "提",
        pictureOptions = listOf(
            PictureOption("u60_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u60_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u60_s2_p2_q3_pc1_opt3", "Mengajukan / menjinjing", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u60_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u60_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s2_p2_m3_1", "提", "tí", "Mengajukan / menjinjing"),
            MatchPairItem("u60_s2_p2_m3_2", "提到", "tídào", "Menyebutkan"),
            MatchPairItem("u60_s2_p2_m3_3", "重点", "zhòngdiǎn", "Poin kunci / fokus")
        )
    ),

    Exercise(
        id = "u60_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebutkan",
        sentenceWithBlank = "提到 (________)",
        targetHanzi = "提到",
        targetPinyin = "tídào",
        correctAnswer = "tidao",
        keyboardKeys = listOf("t", "i", "d", "a", "o", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "提到"
    ),

    Exercise(
        id = "u60_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Poin kunci / fokus",
        sentenceWithBlank = "重点 (________)",
        targetHanzi = "重点",
        targetPinyin = "zhòngdiǎn",
        correctAnswer = "zhongdian",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "重点"
    ),

    Exercise(
        id = "u60_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 刚才 提到 你 的 名字。",
        targetPinyin = "Lǎoshī gāngcái tídào nǐ de míngzi.",
        targetTranslation = "Guru barusan menyebutkan namamu.",
        correctAnswer = "Guru barusan menyebutkan namamu.",
        audioToSpeak = "老师刚才提到你的名字。",
        options = listOf(
            "Guru barusan menyebutkan namamu.",
            "Saat mengulang pelajaran harus melihat poin utama.",
            "Tolong jelaskan sebentar.",
            "Saya menyatakan terima kasih."
        )
    ),

    Exercise(
        id = "u60_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "复习 的 时候 要 看 重点。",
        targetPinyin = "Fùxí de shíhou yào kàn zhòngdiǎn.",
        targetTranslation = "Saat mengulang pelajaran harus melihat poin utama.",
        correctAnswer = "Saat mengulang pelajaran harus melihat poin utama.",
        illustrationRes = 0,
        audioToSpeak = "复习的时候要看重点。",
        options = listOf(
            "Saat mengulang pelajaran harus melihat poin utama.",
            "Guru menjelaskan kata ini kepada kami.",
            "Tolong lihat dulu petunjuk ini.",
            "Jawabanmu benar!"
        )
    ),

    Exercise(
        id = "u60_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru barusan menyebutkan namamu.",
        targetHanzi = "老师 刚才 提到 你 的 名字。",
        targetPinyin = "Lǎoshī gāngcái tídào nǐ de míngzi.",
        wordChips = listOf("你:nǐ", "的:de", "刚才:gāngcái", "老师:Lǎoshī", "名字。:míngzi.", "提到:tídào"),
        correctAnswer = "老师,刚才,提到,你,的,名字。",
        illustrationRes = 0,
        audioToSpeak = "老师刚才提到你的名字。"
    ),

    Exercise(
        id = "u60_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat mengulang pelajaran harus melihat poin utama.",
        targetHanzi = "复习 的 时候 要 看 重点。",
        targetPinyin = "Fùxí de shíhou yào kàn zhòngdiǎn.",
        wordChips = listOf("的:de", "重点。:zhòngdiǎn.", "复习:Fùxí", "时候:shíhou", "要:yào", "看:kàn"),
        correctAnswer = "复习,的,时候,要,看,重点。",
        audioToSpeak = "复习的时候要看重点。"
    )
)
