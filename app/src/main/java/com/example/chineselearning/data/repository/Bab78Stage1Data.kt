package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage1Part1Exercises = listOf(
    Exercise(
        id = "u78_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷喜欢听广播。",
        targetPinyin = "Yéye xǐhuan tīng guǎngbō.",
        targetTranslation = "Kakek suka mendengarkan siaran radio.",
        dialogueSpeakerText = "电视在播放新闻。",
        dialogueSpeakerPinyin = "Diànshì zài bōfàng xīnwén.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("广播。:guǎngbō.", "喜欢:xǐhuan", "爷爷:Yéye", "听:tīng"),
        correctAnswer = "爷爷,喜欢,听,广播。",
        audioToSpeak = "爷爷喜欢听广播。"
    ),
    Exercise(
        id = "u78_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电视在播放新闻。",
        targetPinyin = "Diànshì zài bōfàng xīnwén.",
        targetTranslation = "Televisi sedang menyiarkan berita.",
        dialogueSpeakerText = "爷爷喜欢听广播。",
        dialogueSpeakerPinyin = "Yéye xǐhuan tīng guǎngbō.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "播放:bōfàng", "电视:Diànshì", "新闻。:xīnwén."),
        correctAnswer = "电视,在,播放,新闻。",
        audioToSpeak = "电视在播放新闻。"
    ),
    Exercise(
        id = "u78_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷喜欢听广播。",
        targetPinyin = "Yéye xǐhuan tīng guǎngbō.",
        targetTranslation = "Kakek suka mendengarkan siaran radio.",
        sentenceWithBlank = "____ 喜欢 听 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "广播。:guǎngbō.", "喜欢:xǐhuan", "听:tīng"),
        correctAnswer = "爷爷,广播。",
        audioToSpeak = "爷爷喜欢听广播。"
    ),
    Exercise(
        id = "u78_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电视在播放新闻。",
        targetPinyin = "Diànshì zài bōfàng xīnwén.",
        targetTranslation = "Televisi sedang menyiarkan berita.",
        sentenceWithBlank = "____ 在 播放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电视:Diànshì", "新闻。:xīnwén.", "在:zài", "播放:bōfàng"),
        correctAnswer = "电视,新闻。",
        audioToSpeak = "电视在播放新闻。"
    ),
    Exercise(
        id = "u78_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广播",
        targetPinyin = "guǎngbō",
        targetTranslation = "Siaran radio",
        correctAnswer = "Siaran radio",
        audioToSpeak = "广播",
        pictureOptions = listOf(
            PictureOption("u78_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u78_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s1_p1_opt1_1", "Siaran radio", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u78_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播放",
        targetPinyin = "bōfàng",
        targetTranslation = "Menyiarkan / memutar",
        correctAnswer = "Menyiarkan / memutar",
        audioToSpeak = "播放",
        pictureOptions = listOf(
            PictureOption("u78_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u78_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u78_s1_p1_opt2_1", "Menyiarkan / memutar", "", R.drawable.art_digi_camera, true),
            PictureOption("u78_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u78_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听众",
        targetPinyin = "tīngzhòng",
        targetTranslation = "Pendengar",
        correctAnswer = "Pendengar",
        audioToSpeak = "听众",
        pictureOptions = listOf(
            PictureOption("u78_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u78_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u78_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u78_s1_p1_q3_pc1_opt1", "Pendengar", "", R.drawable.art_body_ear, true)
        )
    ),
    Exercise(
        id = "u78_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s1_p1_m3_1", "广播", "guǎngbō", "Siaran radio"),
            MatchPairItem("u78_s1_p1_m3_2", "播放", "bōfàng", "Menyiarkan / memutar"),
            MatchPairItem("u78_s1_p1_m3_3", "听众", "tīngzhòng", "Pendengar")
        )
    ),

    Exercise(
        id = "u78_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Siaran radio",
        sentenceWithBlank = "广播 (________)",
        targetHanzi = "广播",
        targetPinyin = "guǎngbō",
        correctAnswer = "guangbo",
        keyboardKeys = listOf("g", "u", "a", "n", "b", "o", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "广播"
    ),

    Exercise(
        id = "u78_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyiarkan / memutar",
        sentenceWithBlank = "播放 (________)",
        targetHanzi = "播放",
        targetPinyin = "bōfàng",
        correctAnswer = "bofang",
        keyboardKeys = listOf("b", "o", "f", "a", "n", "g", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "播放"
    ),

    Exercise(
        id = "u78_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 喜欢 听 广播。",
        targetPinyin = "Yéye xǐhuan tīng guǎngbō.",
        targetTranslation = "Kakek suka mendengarkan siaran radio.",
        correctAnswer = "Kakek suka mendengarkan siaran radio.",
        audioToSpeak = "爷爷喜欢听广播。",
        options = listOf(
            "Kakek suka mendengarkan siaran radio.",
            "Saya membeli sebuah majalah.",
            "Penonton hari ini sangat banyak.",
            "Majalah ini memiliki banyak pembaca muda."
        )
    ),

    Exercise(
        id = "u78_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "电视 在 播放 新闻。",
        targetPinyin = "Diànshì zài bōfàng xīnwén.",
        targetTranslation = "Televisi sedang menyiarkan berita.",
        correctAnswer = "Televisi sedang menyiarkan berita.",
        illustrationRes = 0,
        audioToSpeak = "电视在播放新闻。",
        options = listOf(
            "Televisi sedang menyiarkan berita.",
            "Majalah ini memiliki banyak pembaca muda.",
            "Setelah film selesai, para penonton semua tertawa.",
            "Lagu ini sangat populer."
        )
    ),

    Exercise(
        id = "u78_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka mendengarkan siaran radio.",
        targetHanzi = "爷爷 喜欢 听 广播。",
        targetPinyin = "Yéye xǐhuan tīng guǎngbō.",
        wordChips = listOf("广播。:guǎngbō.", "喜欢:xǐhuan", "爷爷:Yéye", "听:tīng"),
        correctAnswer = "爷爷,喜欢,听,广播。",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢听广播。"
    ),

    Exercise(
        id = "u78_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Televisi sedang menyiarkan berita.",
        targetHanzi = "电视 在 播放 新闻。",
        targetPinyin = "Diànshì zài bōfàng xīnwén.",
        wordChips = listOf("在:zài", "播放:bōfàng", "电视:Diànshì", "新闻。:xīnwén."),
        correctAnswer = "电视,在,播放,新闻。",
        audioToSpeak = "电视在播放新闻。"
    )
)

val bab78Stage1Part2Exercises = listOf(
    Exercise(
        id = "u78_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播放",
        targetPinyin = "bōfàng",
        targetTranslation = "Menyiarkan / memutar",
        correctAnswer = "Menyiarkan / memutar",
        audioToSpeak = "播放",
        pictureOptions = listOf(
            PictureOption("u78_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s1_p2_opt1_1", "Menyiarkan / memutar", "", R.drawable.art_digi_camera, true),
            PictureOption("u78_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u78_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听众",
        targetPinyin = "tīngzhòng",
        targetTranslation = "Pendengar",
        correctAnswer = "Pendengar",
        audioToSpeak = "听众",
        pictureOptions = listOf(
            PictureOption("u78_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u78_s1_p2_opt2_1", "Pendengar", "", R.drawable.art_body_ear, true),
            PictureOption("u78_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u78_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u78_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广播",
        targetPinyin = "guǎngbō",
        targetTranslation = "Siaran radio",
        correctAnswer = "Siaran radio",
        audioToSpeak = "广播",
        pictureOptions = listOf(
            PictureOption("u78_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u78_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s1_p2_q3_pc1_opt2", "Siaran radio", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u78_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s1_p2_m3_1", "广播", "guǎngbō", "Siaran radio"),
            MatchPairItem("u78_s1_p2_m3_2", "播放", "bōfàng", "Menyiarkan / memutar"),
            MatchPairItem("u78_s1_p2_m3_3", "听众", "tīngzhòng", "Pendengar")
        )
    ),

    Exercise(
        id = "u78_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyiarkan / memutar",
        sentenceWithBlank = "播放 (________)",
        targetHanzi = "播放",
        targetPinyin = "bōfàng",
        correctAnswer = "bofang",
        keyboardKeys = listOf("b", "o", "f", "a", "n", "g", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "播放"
    ),

    Exercise(
        id = "u78_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pendengar",
        sentenceWithBlank = "听众 (________)",
        targetHanzi = "听众",
        targetPinyin = "tīngzhòng",
        correctAnswer = "tingzhong",
        keyboardKeys = listOf("t", "i", "n", "g", "z", "h", "o", "a", "e", "u", "s", "l"),
        audioToSpeak = "听众"
    ),

    Exercise(
        id = "u78_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 广播 节目 有 很多 听众。",
        targetPinyin = "Zhège guǎngbō jiémù yǒu hěnduō tīngzhòng.",
        targetTranslation = "Acara radio ini memiliki banyak pendengar.",
        correctAnswer = "Acara radio ini memiliki banyak pendengar.",
        audioToSpeak = "这个广播节目有很多听众。",
        options = listOf(
            "Acara radio ini memiliki banyak pendengar.",
            "Penonton hari ini sangat banyak.",
            "Majalah ini memiliki banyak pembaca muda.",
            "Setelah film selesai, para penonton semua tertawa."
        )
    ),

    Exercise(
        id = "u78_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 播放 那首 好听 的 歌。",
        targetPinyin = "Qǐng bōfàng nàshǒu hǎotīng de gē.",
        targetTranslation = "Tolong putar lagu yang merdu itu.",
        correctAnswer = "Tolong putar lagu yang merdu itu.",
        illustrationRes = 0,
        audioToSpeak = "请播放那首好听的歌。",
        options = listOf(
            "Tolong putar lagu yang merdu itu.",
            "Setelah film selesai, para penonton semua tertawa.",
            "Lagu ini sangat populer.",
            "Hari ini jalanan sangat ramai."
        )
    ),

    Exercise(
        id = "u78_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Acara radio ini memiliki banyak pendengar.",
        targetHanzi = "这个 广播 节目 有 很多 听众。",
        targetPinyin = "Zhège guǎngbō jiémù yǒu hěnduō tīngzhòng.",
        wordChips = listOf("有:yǒu", "听众。:tīngzhòng.", "节目:jiémù", "这个:Zhège", "广播:guǎngbō", "很多:hěnduō"),
        correctAnswer = "这个,广播,节目,有,很多,听众。",
        illustrationRes = 0,
        audioToSpeak = "这个广播节目有很多听众。"
    ),

    Exercise(
        id = "u78_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong putar lagu yang merdu itu.",
        targetHanzi = "请 播放 那首 好听 的 歌。",
        targetPinyin = "Qǐng bōfàng nàshǒu hǎotīng de gē.",
        wordChips = listOf("好听:hǎotīng", "请:Qǐng", "播放:bōfàng", "的:de", "那首:nàshǒu", "歌。:gē."),
        correctAnswer = "请,播放,那首,好听,的,歌。",
        audioToSpeak = "请播放那首好听的歌。"
    )
)
