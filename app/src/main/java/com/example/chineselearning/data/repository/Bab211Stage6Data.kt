package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage6Part1Exercises = listOf(
    Exercise(
        id = "u211_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新地铁线路明天正式投入运营",
        targetPinyin = "Xīn dìtiě xiànlù míngtiān zhèngshì tóurù yùnyíng",
        targetTranslation = "Jalur MRT baru besok resmi mulai beroperasi.",
        dialogueSpeakerText = "这次知识竞赛准备了丰厚的奖品",
        dialogueSpeakerPinyin = "Zhècì zhīshi jìngsài zhǔnbèi le fēnghòu de jiǎngpǐn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正式:zhèngshì", "新:Xīn", "地铁:dìtiě", "运营:yùnyíng", "明天:míngtiān", "线路:xiànlù", "投入:tóurù"),
        correctAnswer = "新,地铁,线路,明天,正式,投入,运营",
        audioToSpeak = "新地铁线路明天正式投入运营"
    ),
    Exercise(
        id = "u211_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次知识竞赛准备了丰厚的奖品",
        targetPinyin = "Zhècì zhīshi jìngsài zhǔnbèi le fēnghòu de jiǎngpǐn",
        targetTranslation = "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
        dialogueSpeakerText = "新地铁线路明天正式投入运营",
        dialogueSpeakerPinyin = "Xīn dìtiě xiànlù míngtiān zhèngshì tóurù yùnyíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("竞赛:jìngsài", "准备:zhǔnbèi", "奖品:jiǎngpǐn", "了:le", "丰厚:fēnghòu", "这次:Zhècì", "的:de", "知识:zhīshi"),
        correctAnswer = "这次,知识,竞赛,准备,了,丰厚,的,奖品",
        audioToSpeak = "这次知识竞赛准备了丰厚的奖品"
    ),
    Exercise(
        id = "u211_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新地铁线路明天正式投入运营",
        targetPinyin = "Xīn dìtiě xiànlù míngtiān zhèngshì tóurù yùnyíng",
        targetTranslation = "Jalur MRT baru besok resmi mulai beroperasi.",
        sentenceWithBlank = "____ 地铁 线路 明天 正式 投入 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "运营:yùnyíng", "正式:zhèngshì", "地铁:dìtiě"),
        correctAnswer = "新,运营",
        audioToSpeak = "新地铁线路明天正式投入运营"
    ),
    Exercise(
        id = "u211_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次知识竞赛准备了丰厚的奖品",
        targetPinyin = "Zhècì zhīshi jìngsài zhǔnbèi le fēnghòu de jiǎngpǐn",
        targetTranslation = "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
        sentenceWithBlank = "____ 知识 竞赛 准备 了 丰厚 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "奖品:jiǎngpǐn", "竞赛:jìngsài", "准备:zhǔnbèi"),
        correctAnswer = "这次,奖品",
        audioToSpeak = "这次知识竞赛准备了丰厚的奖品"
    ),
    Exercise(
        id = "u211_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运营",
        targetPinyin = "yùnyíng",
        targetTranslation = "mengoperasikan / operasional",
        correctAnswer = "mengoperasikan / operasional",
        audioToSpeak = "运营",
        pictureOptions = listOf(
            PictureOption("u211_s6_p1_opt1_1", "mengoperasikan / operasional", "", R.drawable.art_work_office, true),
            PictureOption("u211_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u211_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u211_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u211_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖品",
        targetPinyin = "jiǎngpǐn",
        targetTranslation = "hadiah lomba",
        correctAnswer = "hadiah lomba",
        audioToSpeak = "奖品",
        pictureOptions = listOf(
            PictureOption("u211_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u211_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s6_p1_opt2_1", "hadiah lomba", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u211_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跌",
        targetPinyin = "diē",
        targetTranslation = "jatuh / turun drastis",
        correctAnswer = "jatuh / turun drastis",
        audioToSpeak = "跌",
        pictureOptions = listOf(
            PictureOption("u211_s6_p1_q3_pc1_opt2", "jatuh / turun drastis", "", R.drawable.art_pos_down, true),
            PictureOption("u211_s6_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u211_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s6_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u211_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s6_p1_m3_1", "运营", "yùnyíng", "mengoperasikan / operasional"),
            MatchPairItem("u211_s6_p1_m3_2", "奖品", "jiǎngpǐn", "hadiah lomba"),
            MatchPairItem("u211_s6_p1_m3_3", "跌", "diē", "jatuh / turun drastis")
        )
    ),

    Exercise(
        id = "u211_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoperasikan / operasional",
        sentenceWithBlank = "运营 (________)",
        targetHanzi = "运营",
        targetPinyin = "yùnyíng",
        correctAnswer = "yunying",
        keyboardKeys = listOf("y", "u", "n", "i", "g", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "运营"
    ),

    Exercise(
        id = "u211_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hadiah lomba",
        sentenceWithBlank = "奖品 (________)",
        targetHanzi = "奖品",
        targetPinyin = "jiǎngpǐn",
        correctAnswer = "jiangpin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "p", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "奖品"
    ),

    Exercise(
        id = "u211_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 地铁 线路 明天 正式 投入 运营",
        targetPinyin = "Xīn dìtiě xiànlù míngtiān zhèngshì tóurù yùnyíng",
        targetTranslation = "Jalur MRT baru besok resmi mulai beroperasi.",
        correctAnswer = "Jalur MRT baru besok resmi mulai beroperasi.",
        audioToSpeak = "新地铁线路明天正式投入运营",
        options = listOf(
            "Jalur MRT baru besok resmi mulai beroperasi.",
            "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
            "Tema film ini sangat segar dan dekat dengan kenyataan.",
            "Cara guru mengajar penuh keseruan, semua murid suka menyimak."
        )
    ),

    Exercise(
        id = "u211_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这次 知识 竞赛 准备 了 丰厚 的 奖品",
        targetPinyin = "Zhècì zhīshi jìngsài zhǔnbèi le fēnghòu de jiǎngpǐn",
        targetTranslation = "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
        correctAnswer = "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
        illustrationRes = 0,
        audioToSpeak = "这次知识竞赛准备了丰厚的奖品",
        options = listOf(
            "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
            "Jalur MRT baru besok resmi mulai beroperasi.",
            "Jalan licin, jalan hati-hati jangan sampai terjatuh.",
            "Belakangan pasokan sayur melimpah, harganya turun cukup banyak."
        )
    ),

    Exercise(
        id = "u211_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalur MRT baru besok resmi mulai beroperasi.",
        targetHanzi = "新 地铁 线路 明天 正式 投入 运营",
        targetPinyin = "Xīn dìtiě xiànlù míngtiān zhèngshì tóurù yùnyíng",
        wordChips = listOf("正式:zhèngshì", "新:Xīn", "地铁:dìtiě", "运营:yùnyíng", "明天:míngtiān", "线路:xiànlù", "投入:tóurù"),
        correctAnswer = "新,地铁,线路,明天,正式,投入,运营",
        illustrationRes = 0,
        audioToSpeak = "新地铁线路明天正式投入运营"
    ),

    Exercise(
        id = "u211_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
        targetHanzi = "这次 知识 竞赛 准备 了 丰厚 的 奖品",
        targetPinyin = "Zhècì zhīshi jìngsài zhǔnbèi le fēnghòu de jiǎngpǐn",
        wordChips = listOf("竞赛:jìngsài", "准备:zhǔnbèi", "奖品:jiǎngpǐn", "了:le", "丰厚:fēnghòu", "这次:Zhècì", "的:de", "知识:zhīshi"),
        correctAnswer = "这次,知识,竞赛,准备,了,丰厚,的,奖品",
        audioToSpeak = "这次知识竞赛准备了丰厚的奖品"
    )
)

val bab211Stage6Part2Exercises = listOf(
    Exercise(
        id = "u211_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖品",
        targetPinyin = "jiǎngpǐn",
        targetTranslation = "hadiah lomba",
        correctAnswer = "hadiah lomba",
        audioToSpeak = "奖品",
        pictureOptions = listOf(
            PictureOption("u211_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u211_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u211_s6_p2_opt1_1", "hadiah lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u211_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u211_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跌",
        targetPinyin = "diē",
        targetTranslation = "jatuh / turun drastis",
        correctAnswer = "jatuh / turun drastis",
        audioToSpeak = "跌",
        pictureOptions = listOf(
            PictureOption("u211_s6_p2_opt2_1", "jatuh / turun drastis", "", R.drawable.art_pos_down, true),
            PictureOption("u211_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u211_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u211_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运营",
        targetPinyin = "yùnyíng",
        targetTranslation = "mengoperasikan / operasional",
        correctAnswer = "mengoperasikan / operasional",
        audioToSpeak = "运营",
        pictureOptions = listOf(
            PictureOption("u211_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u211_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u211_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u211_s6_p2_q3_pc1_opt3", "mengoperasikan / operasional", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u211_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s6_p2_m3_1", "运营", "yùnyíng", "mengoperasikan / operasional"),
            MatchPairItem("u211_s6_p2_m3_2", "奖品", "jiǎngpǐn", "hadiah lomba"),
            MatchPairItem("u211_s6_p2_m3_3", "跌", "diē", "jatuh / turun drastis")
        )
    ),

    Exercise(
        id = "u211_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hadiah lomba",
        sentenceWithBlank = "奖品 (________)",
        targetHanzi = "奖品",
        targetPinyin = "jiǎngpǐn",
        correctAnswer = "jiangpin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "p", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "奖品"
    ),

    Exercise(
        id = "u211_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh / turun drastis",
        sentenceWithBlank = "跌 (________)",
        targetHanzi = "跌",
        targetPinyin = "diē",
        correctAnswer = "die",
        keyboardKeys = listOf("d", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "跌"
    ),

    Exercise(
        id = "u211_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路滑 小心 走路 千万 别 跌 倒 了",
        targetPinyin = "Lùhuá xiǎoxīn zǒulù qiānwàn bié diē dǎo le",
        targetTranslation = "Jalan licin, jalan hati-hati jangan sampai terjatuh.",
        correctAnswer = "Jalan licin, jalan hati-hati jangan sampai terjatuh.",
        audioToSpeak = "路滑小心走路千万别跌倒了",
        options = listOf(
            "Jalan licin, jalan hati-hati jangan sampai terjatuh.",
            "Tema film ini sangat segar dan dekat dengan kenyataan.",
            "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
            "Mendengarkan musik adalah cara bagus mengatur emosi."
        )
    ),

    Exercise(
        id = "u211_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "最近 蔬菜 供应 充足 价格 跌 了 不少",
        targetPinyin = "Zuìjìn shūcài gōngyìng chōngzú jiàgé diē le bùshǎo",
        targetTranslation = "Belakangan pasokan sayur melimpah, harganya turun cukup banyak.",
        correctAnswer = "Belakangan pasokan sayur melimpah, harganya turun cukup banyak.",
        illustrationRes = 0,
        audioToSpeak = "最近蔬菜供应充足价格跌了不少",
        options = listOf(
            "Belakangan pasokan sayur melimpah, harganya turun cukup banyak.",
            "Lomba cerdas cermat kali ini menyiapkan hadiah yang melimpah.",
            "Jalan licin, jalan hati-hati jangan sampai terjatuh.",
            "Kakek waktu muda pernah menjadi prajurit di tentara."
        )
    ),

    Exercise(
        id = "u211_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan licin, jalan hati-hati jangan sampai terjatuh.",
        targetHanzi = "路滑 小心 走路 千万 别 跌 倒 了",
        targetPinyin = "Lùhuá xiǎoxīn zǒulù qiānwàn bié diē dǎo le",
        wordChips = listOf("走路:zǒulù", "了:le", "路滑:Lùhuá", "千万:qiānwàn", "跌:diē", "小心:xiǎoxīn", "倒:dǎo", "别:bié"),
        correctAnswer = "路滑,小心,走路,千万,别,跌,倒,了",
        illustrationRes = 0,
        audioToSpeak = "路滑小心走路千万别跌倒了"
    ),

    Exercise(
        id = "u211_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belakangan pasokan sayur melimpah, harganya turun cukup banyak.",
        targetHanzi = "最近 蔬菜 供应 充足 价格 跌 了 不少",
        targetPinyin = "Zuìjìn shūcài gōngyìng chōngzú jiàgé diē le bùshǎo",
        wordChips = listOf("充足:chōngzú", "价格:jiàgé", "供应:gōngyìng", "蔬菜:shūcài", "跌:diē", "最近:Zuìjìn", "不少:bùshǎo", "了:le"),
        correctAnswer = "最近,蔬菜,供应,充足,价格,跌,了,不少",
        audioToSpeak = "最近蔬菜供应充足价格跌了不少"
    )
)
