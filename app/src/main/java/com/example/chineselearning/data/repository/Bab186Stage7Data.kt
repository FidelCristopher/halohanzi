package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage7Part1Exercises = listOf(
    Exercise(
        id = "u186_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "嘿你今天怎么来得这么早",
        targetPinyin = "Hēi nǐ jīntiān zěnme lái de zhème zǎo",
        targetTranslation = "Hei kenapa hari ini kamu datang sepagi ini?",
        dialogueSpeakerText = "夏天跑步穿背心比较凉快",
        dialogueSpeakerPinyin = "Xiàtiān pǎobù chuān bèixīn bǐjiào liángkuai",
        dialogueBlankIsFirst = true,
        wordChips = listOf("嘿:Hēi", "怎么:zěnme", "这么:zhème", "得:de", "来:lái", "早:zǎo", "今天:jīntiān", "你:nǐ"),
        correctAnswer = "嘿,你,今天,怎么,来,得,这么,早",
        audioToSpeak = "嘿你今天怎么来得这么早"
    ),
    Exercise(
        id = "u186_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天跑步穿背心比较凉快",
        targetPinyin = "Xiàtiān pǎobù chuān bèixīn bǐjiào liángkuai",
        targetTranslation = "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
        dialogueSpeakerText = "嘿你今天怎么来得这么早",
        dialogueSpeakerPinyin = "Hēi nǐ jīntiān zěnme lái de zhème zǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("背心:bèixīn", "跑步:pǎobù", "夏天:Xiàtiān", "比较:bǐjiào", "凉快:liángkuai", "穿:chuān"),
        correctAnswer = "夏天,跑步,穿,背心,比较,凉快",
        audioToSpeak = "夏天跑步穿背心比较凉快"
    ),
    Exercise(
        id = "u186_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "嘿你今天怎么来得这么早",
        targetPinyin = "Hēi nǐ jīntiān zěnme lái de zhème zǎo",
        targetTranslation = "Hei kenapa hari ini kamu datang sepagi ini?",
        sentenceWithBlank = "____ 你 今天 怎么 来 得 这么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("嘿:Hēi", "早:zǎo", "怎么:zěnme", "这么:zhème"),
        correctAnswer = "嘿,早",
        audioToSpeak = "嘿你今天怎么来得这么早"
    ),
    Exercise(
        id = "u186_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天跑步穿背心比较凉快",
        targetPinyin = "Xiàtiān pǎobù chuān bèixīn bǐjiào liángkuai",
        targetTranslation = "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
        sentenceWithBlank = "____ 跑步 穿 背心 比较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "凉快:liángkuai", "背心:bèixīn", "跑步:pǎobù"),
        correctAnswer = "夏天,凉快",
        audioToSpeak = "夏天跑步穿背心比较凉快"
    ),
    Exercise(
        id = "u186_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘿",
        targetPinyin = "hēi",
        targetTranslation = "hei (seruan sapaan)",
        correctAnswer = "hei (seruan sapaan)",
        audioToSpeak = "嘿",
        pictureOptions = listOf(
            PictureOption("u186_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u186_s7_p1_opt1_1", "hei (seruan sapaan)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u186_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u186_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背心",
        targetPinyin = "bèixīn",
        targetTranslation = "rompi / kaus tanpa lengan",
        correctAnswer = "rompi / kaus tanpa lengan",
        audioToSpeak = "背心",
        pictureOptions = listOf(
            PictureOption("u186_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u186_s7_p1_opt2_1", "rompi / kaus tanpa lengan", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u186_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u186_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u186_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s7_p1_m3_1", "嘿", "hēi", "hei (seruan sapaan)"),
            MatchPairItem("u186_s7_p1_m3_2", "背心", "bèixīn", "rompi / kaus tanpa lengan")
        )
    ),

    Exercise(
        id = "u186_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hei (seruan sapaan)",
        sentenceWithBlank = "嘿 (________)",
        targetHanzi = "嘿",
        targetPinyin = "hēi",
        correctAnswer = "hei",
        keyboardKeys = listOf("h", "e", "i", "a", "o", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "嘿"
    ),

    Exercise(
        id = "u186_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rompi / kaus tanpa lengan",
        sentenceWithBlank = "背心 (________)",
        targetHanzi = "背心",
        targetPinyin = "bèixīn",
        correctAnswer = "beixin",
        keyboardKeys = listOf("b", "e", "i", "x", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "背心"
    ),

    Exercise(
        id = "u186_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "嘿 你 今天 怎么 来 得 这么 早",
        targetPinyin = "Hēi nǐ jīntiān zěnme lái de zhème zǎo",
        targetTranslation = "Hei kenapa hari ini kamu datang sepagi ini?",
        correctAnswer = "Hei kenapa hari ini kamu datang sepagi ini?",
        audioToSpeak = "嘿你今天怎么来得这么早",
        options = listOf(
            "Hei kenapa hari ini kamu datang sepagi ini?",
            "Dia menghibur temannya yang sedih dengan lembut.",
            "Hari ini mengobrol dengan teman lama sungguh puas.",
            "Akhir pekan ayo kita nonton komedi bersama."
        )
    ),

    Exercise(
        id = "u186_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 跑步 穿 背心 比较 凉快",
        targetPinyin = "Xiàtiān pǎobù chuān bèixīn bǐjiào liángkuai",
        targetTranslation = "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
        correctAnswer = "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
        illustrationRes = 0,
        audioToSpeak = "夏天跑步穿背心比较凉快",
        options = listOf(
            "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
            "Buah ini teksturnya renyah dan sangat enak.",
            "Hei kenapa hari ini kamu datang sepagi ini?",
            "Hei jangan lupa membawa kartumu."
        )
    ),

    Exercise(
        id = "u186_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hei kenapa hari ini kamu datang sepagi ini?",
        targetHanzi = "嘿 你 今天 怎么 来 得 这么 早",
        targetPinyin = "Hēi nǐ jīntiān zěnme lái de zhème zǎo",
        wordChips = listOf("嘿:Hēi", "怎么:zěnme", "这么:zhème", "得:de", "来:lái", "早:zǎo", "今天:jīntiān", "你:nǐ"),
        correctAnswer = "嘿,你,今天,怎么,来,得,这么,早",
        illustrationRes = 0,
        audioToSpeak = "嘿你今天怎么来得这么早"
    ),

    Exercise(
        id = "u186_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
        targetHanzi = "夏天 跑步 穿 背心 比较 凉快",
        targetPinyin = "Xiàtiān pǎobù chuān bèixīn bǐjiào liángkuai",
        wordChips = listOf("背心:bèixīn", "跑步:pǎobù", "夏天:Xiàtiān", "比较:bǐjiào", "凉快:liángkuai", "穿:chuān"),
        correctAnswer = "夏天,跑步,穿,背心,比较,凉快",
        audioToSpeak = "夏天跑步穿背心比较凉快"
    )
)

val bab186Stage7Part2Exercises = listOf(
    Exercise(
        id = "u186_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背心",
        targetPinyin = "bèixīn",
        targetTranslation = "rompi / kaus tanpa lengan",
        correctAnswer = "rompi / kaus tanpa lengan",
        audioToSpeak = "背心",
        pictureOptions = listOf(
            PictureOption("u186_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u186_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u186_s7_p2_opt1_1", "rompi / kaus tanpa lengan", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u186_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u186_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘿",
        targetPinyin = "hēi",
        targetTranslation = "hei (seruan sapaan)",
        correctAnswer = "hei (seruan sapaan)",
        audioToSpeak = "嘿",
        pictureOptions = listOf(
            PictureOption("u186_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u186_s7_p2_q2_pc1_opt3", "hei (seruan sapaan)", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u186_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u186_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s7_p2_m2_1", "嘿", "hēi", "hei (seruan sapaan)"),
            MatchPairItem("u186_s7_p2_m2_2", "背心", "bèixīn", "rompi / kaus tanpa lengan")
        )
    ),

    Exercise(
        id = "u186_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rompi / kaus tanpa lengan",
        sentenceWithBlank = "背心 (________)",
        targetHanzi = "背心",
        targetPinyin = "bèixīn",
        correctAnswer = "beixin",
        keyboardKeys = listOf("b", "e", "i", "x", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "背心"
    ),

    Exercise(
        id = "u186_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "嘿 别 忘 了 带 你 的 卡片",
        targetPinyin = "Hēi bié wàng le dài nǐ de kǎpiàn",
        targetTranslation = "Hei jangan lupa membawa kartumu.",
        correctAnswer = "Hei jangan lupa membawa kartumu.",
        audioToSpeak = "嘿别忘了带你的卡片",
        options = listOf(
            "Hei jangan lupa membawa kartumu.",
            "Hari ini mengobrol dengan teman lama sungguh puas.",
            "Akhir pekan ayo kita nonton komedi bersama.",
            "Kudengar keluarga kalian baru-baru ini ada kabar bahagia."
        )
    ),

    Exercise(
        id = "u186_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 白色 背心 穿 起来 很 舒服",
        targetPinyin = "Zhè jiàn báisè bèixīn chuān qǐlái hěn shūfu",
        targetTranslation = "Kaus tanpa lengan putih ini sangat nyaman dipakai.",
        correctAnswer = "Kaus tanpa lengan putih ini sangat nyaman dipakai.",
        illustrationRes = 0,
        audioToSpeak = "这件白色背心穿起来很舒服",
        options = listOf(
            "Kaus tanpa lengan putih ini sangat nyaman dipakai.",
            "Hei kenapa hari ini kamu datang sepagi ini?",
            "Musim panas lari memakai kaus tanpa lengan lebih sejuk.",
            "Hei jangan lupa membawa kartumu."
        )
    ),

    Exercise(
        id = "u186_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hei jangan lupa membawa kartumu.",
        targetHanzi = "嘿 别 忘 了 带 你 的 卡片",
        targetPinyin = "Hēi bié wàng le dài nǐ de kǎpiàn",
        wordChips = listOf("别:bié", "嘿:Hēi", "了:le", "你:nǐ", "带:dài", "的:de", "卡片:kǎpiàn", "忘:wàng"),
        correctAnswer = "嘿,别,忘,了,带,你,的,卡片",
        illustrationRes = 0,
        audioToSpeak = "嘿别忘了带你的卡片"
    ),

    Exercise(
        id = "u186_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaus tanpa lengan putih ini sangat nyaman dipakai.",
        targetHanzi = "这 件 白色 背心 穿 起来 很 舒服",
        targetPinyin = "Zhè jiàn báisè bèixīn chuān qǐlái hěn shūfu",
        wordChips = listOf("这:Zhè", "很:hěn", "起来:qǐlái", "件:jiàn", "白色:báisè", "背心:bèixīn", "穿:chuān", "舒服:shūfu"),
        correctAnswer = "这,件,白色,背心,穿,起来,很,舒服",
        audioToSpeak = "这件白色背心穿起来很舒服"
    )
)
