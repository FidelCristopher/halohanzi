package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage5Part1Exercises = listOf(
    Exercise(
        id = "u110_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你好运！",
        targetPinyin = "Zhù nǐ hǎoyùn!",
        targetTranslation = "Semoga kamu beruntung!",
        dialogueSpeakerText = "你好！很高兴见到你。",
        dialogueSpeakerPinyin = "Nǐ hǎo! Hěn gāoxìng jiàndào nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好运！:hǎoyùn!", "祝:Zhù", "你:nǐ"),
        correctAnswer = "祝,你,好运！",
        audioToSpeak = "祝你好运！"
    ),
    Exercise(
        id = "u110_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这习惯很良好。",
        targetPinyin = "Zhè xíguàn hěn liánghǎo.",
        targetTranslation = "Kebiasaan ini sangat baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("良好。:liánghǎo.", "这:Zhè", "很:hěn", "习惯:xíguàn"),
        correctAnswer = "这,习惯,很,良好。",
        audioToSpeak = "这习惯很良好。"
    ),
    Exercise(
        id = "u110_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你好运！",
        targetPinyin = "Zhù nǐ hǎoyùn!",
        targetTranslation = "Semoga kamu beruntung!",
        sentenceWithBlank = "____ 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "好运！:hǎoyùn!", "你:nǐ", "良好。:liánghǎo."),
        correctAnswer = "祝,好运！",
        audioToSpeak = "祝你好运！"
    ),
    Exercise(
        id = "u110_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这习惯很良好。",
        targetPinyin = "Zhè xíguàn hěn liánghǎo.",
        targetTranslation = "Kebiasaan ini sangat baik.",
        sentenceWithBlank = "____ 习惯 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "良好。:liánghǎo.", "很:hěn", "习惯:xíguàn"),
        correctAnswer = "这,良好。",
        audioToSpeak = "这习惯很良好。"
    ),
    Exercise(
        id = "u110_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "良好",
        targetPinyin = "liánghǎo",
        targetTranslation = "Baik / positif",
        correctAnswer = "Baik / positif",
        audioToSpeak = "良好",
        pictureOptions = listOf(
            PictureOption("u110_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u110_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u110_s5_p1_opt1_1", "Baik / positif", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u110_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好运",
        targetPinyin = "hǎoyùn",
        targetTranslation = "Keberuntungan",
        correctAnswer = "Keberuntungan",
        audioToSpeak = "好运",
        pictureOptions = listOf(
            PictureOption("u110_s5_p1_opt2_1", "Keberuntungan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u110_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u110_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u110_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有助于",
        targetPinyin = "yǒuzhùyú",
        targetTranslation = "Bermanfaat bagi / membantu",
        correctAnswer = "Bermanfaat bagi / membantu",
        audioToSpeak = "有助于",
        pictureOptions = listOf(
            PictureOption("u110_s5_p1_q3_pc1_opt4", "Bermanfaat bagi / membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u110_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u110_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u110_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s5_p1_m3_1", "良好", "liánghǎo", "Baik / positif"),
            MatchPairItem("u110_s5_p1_m3_2", "好运", "hǎoyùn", "Keberuntungan"),
            MatchPairItem("u110_s5_p1_m3_3", "有助于", "yǒuzhùyú", "Bermanfaat bagi / membantu")
        )
    ),

    Exercise(
        id = "u110_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Baik / positif",
        sentenceWithBlank = "良好 (________)",
        targetHanzi = "良好",
        targetPinyin = "liánghǎo",
        correctAnswer = "lianghao",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "h", "o", "e", "u", "s", "t", "m"),
        audioToSpeak = "良好"
    ),

    Exercise(
        id = "u110_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keberuntungan",
        sentenceWithBlank = "好运 (________)",
        targetHanzi = "好运",
        targetPinyin = "hǎoyùn",
        correctAnswer = "haoyun",
        keyboardKeys = listOf("h", "a", "o", "y", "u", "n", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "好运"
    ),

    Exercise(
        id = "u110_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 好运！",
        targetPinyin = "Zhù nǐ hǎoyùn!",
        targetTranslation = "Semoga kamu beruntung!",
        correctAnswer = "Semoga kamu beruntung!",
        audioToSpeak = "祝你好运！",
        options = listOf(
            "Semoga kamu beruntung!",
            "Dia memapah nenek naik tangga pelan-pelan.",
            "Selamat datang semuanya untuk berkunjung.",
            "Anak-anak duduk melingkar bersama."
        )
    ),

    Exercise(
        id = "u110_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 习惯 很 良好。",
        targetPinyin = "Zhè xíguàn hěn liánghǎo.",
        targetTranslation = "Kebiasaan ini sangat baik.",
        correctAnswer = "Kebiasaan ini sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "这习惯很良好。",
        options = listOf(
            "Kebiasaan ini sangat baik.",
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
            "Kami menjaga kebiasaan belajar yang baik.",
            "Kami berada di sekolah yang sama."
        )
    ),

    Exercise(
        id = "u110_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga kamu beruntung!",
        targetHanzi = "祝 你 好运！",
        targetPinyin = "Zhù nǐ hǎoyùn!",
        wordChips = listOf("好运！:hǎoyùn!", "祝:Zhù", "你:nǐ"),
        correctAnswer = "祝,你,好运！",
        illustrationRes = 0,
        audioToSpeak = "祝你好运！"
    ),

    Exercise(
        id = "u110_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebiasaan ini sangat baik.",
        targetHanzi = "这 习惯 很 良好。",
        targetPinyin = "Zhè xíguàn hěn liánghǎo.",
        wordChips = listOf("良好。:liánghǎo.", "这:Zhè", "很:hěn", "习惯:xíguàn"),
        correctAnswer = "这,习惯,很,良好。",
        audioToSpeak = "这习惯很良好。"
    )
)

val bab110Stage5Part2Exercises = listOf(
    Exercise(
        id = "u110_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好运",
        targetPinyin = "hǎoyùn",
        targetTranslation = "Keberuntungan",
        correctAnswer = "Keberuntungan",
        audioToSpeak = "好运",
        pictureOptions = listOf(
            PictureOption("u110_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u110_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u110_s5_p2_opt1_1", "Keberuntungan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u110_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u110_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有助于",
        targetPinyin = "yǒuzhùyú",
        targetTranslation = "Bermanfaat bagi / membantu",
        correctAnswer = "Bermanfaat bagi / membantu",
        audioToSpeak = "有助于",
        pictureOptions = listOf(
            PictureOption("u110_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u110_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s5_p2_opt2_1", "Bermanfaat bagi / membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u110_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u110_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "良好",
        targetPinyin = "liánghǎo",
        targetTranslation = "Baik / positif",
        correctAnswer = "Baik / positif",
        audioToSpeak = "良好",
        pictureOptions = listOf(
            PictureOption("u110_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u110_s5_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u110_s5_p2_q3_pc1_opt2", "Baik / positif", "", R.drawable.art_digi_internet, true),
            PictureOption("u110_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u110_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s5_p2_m3_1", "良好", "liánghǎo", "Baik / positif"),
            MatchPairItem("u110_s5_p2_m3_2", "好运", "hǎoyùn", "Keberuntungan"),
            MatchPairItem("u110_s5_p2_m3_3", "有助于", "yǒuzhùyú", "Bermanfaat bagi / membantu")
        )
    ),

    Exercise(
        id = "u110_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keberuntungan",
        sentenceWithBlank = "好运 (________)",
        targetHanzi = "好运",
        targetPinyin = "hǎoyùn",
        correctAnswer = "haoyun",
        keyboardKeys = listOf("h", "a", "o", "y", "u", "n", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "好运"
    ),

    Exercise(
        id = "u110_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bermanfaat bagi / membantu",
        sentenceWithBlank = "有助于 (________)",
        targetHanzi = "有助于",
        targetPinyin = "yǒuzhùyú",
        correctAnswer = "youzhuyu",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "a", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "有助于"
    ),

    Exercise(
        id = "u110_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 跑步 有助于 身体 健康。",
        targetPinyin = "Měitiān pǎobù yǒuzhùyú shēntǐ jiànkāng.",
        targetTranslation = "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
        correctAnswer = "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
        audioToSpeak = "每天跑步有助于身体健康。",
        options = listOf(
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
            "Selamat datang semuanya untuk berkunjung.",
            "Anak-anak duduk melingkar bersama.",
            "Banyak teman datang memberi selamat ulang tahun kepadanya."
        )
    ),

    Exercise(
        id = "u110_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 保持 良好 的 学习 习惯。",
        targetPinyin = "Wǒmen bǎochí liánghǎo de xuéxí xíguàn.",
        targetTranslation = "Kami menjaga kebiasaan belajar yang baik.",
        correctAnswer = "Kami menjaga kebiasaan belajar yang baik.",
        illustrationRes = 0,
        audioToSpeak = "我们保持良好的学习习惯。",
        options = listOf(
            "Kami menjaga kebiasaan belajar yang baik.",
            "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
            "Kami berada di sekolah yang sama.",
            "Mereka bagaikan saudara kandung."
        )
    ),

    Exercise(
        id = "u110_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berlari setiap hari bermanfaat bagi kesehatan tubuh.",
        targetHanzi = "每天 跑步 有助于 身体 健康。",
        targetPinyin = "Měitiān pǎobù yǒuzhùyú shēntǐ jiànkāng.",
        wordChips = listOf("有助于:yǒuzhùyú", "每天:Měitiān", "跑步:pǎobù", "健康。:jiànkāng.", "身体:shēntǐ"),
        correctAnswer = "每天,跑步,有助于,身体,健康。",
        illustrationRes = 0,
        audioToSpeak = "每天跑步有助于身体健康。"
    ),

    Exercise(
        id = "u110_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menjaga kebiasaan belajar yang baik.",
        targetHanzi = "我们 保持 良好 的 学习 习惯。",
        targetPinyin = "Wǒmen bǎochí liánghǎo de xuéxí xíguàn.",
        wordChips = listOf("的:de", "良好:liánghǎo", "保持:bǎochí", "习惯。:xíguàn.", "学习:xuéxí", "我们:Wǒmen"),
        correctAnswer = "我们,保持,良好,的,学习,习惯。",
        audioToSpeak = "我们保持良好的学习习惯。"
    )
)
