package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage2Part1Exercises = listOf(
    Exercise(
        id = "u131_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夜晚非常静。",
        targetPinyin = "Yèwǎn fēicháng jìng.",
        targetTranslation = "Malam hari sangat sunyi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("夜晚:Yèwǎn", "非常:fēicháng", "静。:jìng."),
        correctAnswer = "夜晚,非常,静。",
        audioToSpeak = "夜晚非常静。"
    ),
    Exercise(
        id = "u131_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这间房间很舒适。",
        targetPinyin = "Zhèjiān fángjiān hěn shūshì.",
        targetTranslation = "Kamar ini sangat nyaman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "舒适。:shūshì.", "房间:fángjiān", "这间:Zhèjiān"),
        correctAnswer = "这间,房间,很,舒适。",
        audioToSpeak = "这间房间很舒适。"
    ),
    Exercise(
        id = "u131_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夜晚非常静。",
        targetPinyin = "Yèwǎn fēicháng jìng.",
        targetTranslation = "Malam hari sangat sunyi.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夜晚:Yèwǎn", "静。:jìng.", "非常:fēicháng", "很:hěn"),
        correctAnswer = "夜晚,静。",
        audioToSpeak = "夜晚非常静。"
    ),
    Exercise(
        id = "u131_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这间房间很舒适。",
        targetPinyin = "Zhèjiān fángjiān hěn shūshì.",
        targetTranslation = "Kamar ini sangat nyaman.",
        sentenceWithBlank = "____ 房间 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这间:Zhèjiān", "舒适。:shūshì.", "很:hěn", "房间:fángjiān"),
        correctAnswer = "这间,舒适。",
        audioToSpeak = "这间房间很舒适。"
    ),
    Exercise(
        id = "u131_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "静",
        targetPinyin = "jìng",
        targetTranslation = "tenang, sunyi",
        correctAnswer = "tenang, sunyi",
        audioToSpeak = "静",
        pictureOptions = listOf(
            PictureOption("u131_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u131_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u131_s2_p1_opt1_1", "tenang, sunyi", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u131_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u131_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平静",
        targetPinyin = "píngjìng",
        targetTranslation = "tenang, damai",
        correctAnswer = "tenang, damai",
        audioToSpeak = "平静",
        pictureOptions = listOf(
            PictureOption("u131_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u131_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u131_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u131_s2_p1_opt2_1", "tenang, damai", "", R.drawable.art_expr_shh_quiet, true)
        )
    ),

    Exercise(
        id = "u131_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒适",
        targetPinyin = "shūshì",
        targetTranslation = "nyaman",
        correctAnswer = "nyaman",
        audioToSpeak = "舒适",
        pictureOptions = listOf(
            PictureOption("u131_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u131_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u131_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u131_s2_p1_q3_pc1_opt1", "nyaman", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u131_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s2_p1_m3_1", "静", "jìng", "tenang, sunyi"),
            MatchPairItem("u131_s2_p1_m3_2", "平静", "píngjìng", "tenang, damai"),
            MatchPairItem("u131_s2_p1_m3_3", "舒适", "shūshì", "nyaman")
        )
    ),

    Exercise(
        id = "u131_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang, sunyi",
        sentenceWithBlank = "静 (________)",
        targetHanzi = "静",
        targetPinyin = "jìng",
        correctAnswer = "jing",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "静"
    ),

    Exercise(
        id = "u131_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang, damai",
        sentenceWithBlank = "平静 (________)",
        targetHanzi = "平静",
        targetPinyin = "píngjìng",
        correctAnswer = "pingjing",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "平静"
    ),

    Exercise(
        id = "u131_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜晚 非常 静。",
        targetPinyin = "Yèwǎn fēicháng jìng.",
        targetTranslation = "Malam hari sangat sunyi.",
        correctAnswer = "Malam hari sangat sunyi.",
        audioToSpeak = "夜晚非常静。",
        options = listOf(
            "Malam hari sangat sunyi.",
            "Setelah mendengar musik, hati saya jauh lebih tenang.",
            "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
            "Hari ini kamu tampak sangat bersemangat."
        )
    ),

    Exercise(
        id = "u131_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这间 房间 很 舒适。",
        targetPinyin = "Zhèjiān fángjiān hěn shūshì.",
        targetTranslation = "Kamar ini sangat nyaman.",
        correctAnswer = "Kamar ini sangat nyaman.",
        illustrationRes = 0,
        audioToSpeak = "这间房间很舒适。",
        options = listOf(
            "Kamar ini sangat nyaman.",
            "Persatuan adalah kekuatan.",
            "Kemampuan keseluruhan tim bola ini sangat kuat.",
            "Dukungan keluarga memberi saya kekuatan yang besar."
        )
    ),

    Exercise(
        id = "u131_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam hari sangat sunyi.",
        targetHanzi = "夜晚 非常 静。",
        targetPinyin = "Yèwǎn fēicháng jìng.",
        wordChips = listOf("夜晚:Yèwǎn", "非常:fēicháng", "静。:jìng."),
        correctAnswer = "夜晚,非常,静。",
        illustrationRes = 0,
        audioToSpeak = "夜晚非常静。"
    ),

    Exercise(
        id = "u131_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar ini sangat nyaman.",
        targetHanzi = "这间 房间 很 舒适。",
        targetPinyin = "Zhèjiān fángjiān hěn shūshì.",
        wordChips = listOf("很:hěn", "舒适。:shūshì.", "房间:fángjiān", "这间:Zhèjiān"),
        correctAnswer = "这间,房间,很,舒适。",
        audioToSpeak = "这间房间很舒适。"
    )
)

val bab131Stage2Part2Exercises = listOf(
    Exercise(
        id = "u131_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平静",
        targetPinyin = "píngjìng",
        targetTranslation = "tenang, damai",
        correctAnswer = "tenang, damai",
        audioToSpeak = "平静",
        pictureOptions = listOf(
            PictureOption("u131_s2_p2_opt1_1", "tenang, damai", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u131_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u131_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u131_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒适",
        targetPinyin = "shūshì",
        targetTranslation = "nyaman",
        correctAnswer = "nyaman",
        audioToSpeak = "舒适",
        pictureOptions = listOf(
            PictureOption("u131_s2_p2_opt2_1", "nyaman", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u131_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u131_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u131_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u131_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "静",
        targetPinyin = "jìng",
        targetTranslation = "tenang, sunyi",
        correctAnswer = "tenang, sunyi",
        audioToSpeak = "静",
        pictureOptions = listOf(
            PictureOption("u131_s2_p2_q3_pc1_opt3", "tenang, sunyi", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u131_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u131_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u131_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u131_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s2_p2_m3_1", "静", "jìng", "tenang, sunyi"),
            MatchPairItem("u131_s2_p2_m3_2", "平静", "píngjìng", "tenang, damai"),
            MatchPairItem("u131_s2_p2_m3_3", "舒适", "shūshì", "nyaman")
        )
    ),

    Exercise(
        id = "u131_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang, damai",
        sentenceWithBlank = "平静 (________)",
        targetHanzi = "平静",
        targetPinyin = "píngjìng",
        correctAnswer = "pingjing",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "平静"
    ),

    Exercise(
        id = "u131_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyaman",
        sentenceWithBlank = "舒适 (________)",
        targetHanzi = "舒适",
        targetPinyin = "shūshì",
        correctAnswer = "shushi",
        keyboardKeys = listOf("s", "h", "u", "i", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "舒适"
    ),

    Exercise(
        id = "u131_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听完 音乐， 我的 心情 平静 很多。",
        targetPinyin = "Tīngwán yīnyuè, wǒde xīnqíng píngjìng hěnduō.",
        targetTranslation = "Setelah mendengar musik, hati saya jauh lebih tenang.",
        correctAnswer = "Setelah mendengar musik, hati saya jauh lebih tenang.",
        audioToSpeak = "听完音乐，我的心情平静很多。",
        options = listOf(
            "Setelah mendengar musik, hati saya jauh lebih tenang.",
            "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
            "Hari ini kamu tampak sangat bersemangat.",
            "Persatuan adalah kekuatan."
        )
    ),

    Exercise(
        id = "u131_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "穿舒适 的 鞋子 走路 才 不累。",
        targetPinyin = "Chuānshūshì de xiézi zǒulù cái búlèi.",
        targetTranslation = "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
        correctAnswer = "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
        illustrationRes = 0,
        audioToSpeak = "穿舒适的鞋子走路才不累。",
        options = listOf(
            "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
            "Kemampuan keseluruhan tim bola ini sangat kuat.",
            "Dukungan keluarga memberi saya kekuatan yang besar.",
            "Performa saya belakangan sangat baik."
        )
    ),

    Exercise(
        id = "u131_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mendengar musik, hati saya jauh lebih tenang.",
        targetHanzi = "听完 音乐， 我的 心情 平静 很多。",
        targetPinyin = "Tīngwán yīnyuè, wǒde xīnqíng píngjìng hěnduō.",
        wordChips = listOf("听完:Tīngwán", "心情:xīnqíng", "我的:wǒde", "很多。:hěnduō.", "音乐，:yīnyuè,", "平静:píngjìng"),
        correctAnswer = "听完,音乐，,我的,心情,平静,很多。",
        illustrationRes = 0,
        audioToSpeak = "听完音乐，我的心情平静很多。"
    ),

    Exercise(
        id = "u131_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memakai sepatu nyaman baru tidak lelah saat berjalan.",
        targetHanzi = "穿舒适 的 鞋子 走路 才 不累。",
        targetPinyin = "Chuānshūshì de xiézi zǒulù cái búlèi.",
        wordChips = listOf("不累。:búlèi.", "走路:zǒulù", "才:cái", "穿舒适:Chuānshūshì", "鞋子:xiézi", "的:de"),
        correctAnswer = "穿舒适,的,鞋子,走路,才,不累。",
        audioToSpeak = "穿舒适的鞋子走路才不累。"
    )
)
