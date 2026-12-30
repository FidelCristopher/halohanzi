package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage5Part1Exercises = listOf(
    Exercise(
        id = "u98_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们应该互相帮助。",
        targetPinyin = "Wǒmen yīnggāi hùxiāng bāngzhù.",
        targetTranslation = "Kita seharusnya saling membantu.",
        dialogueSpeakerText = "你将来想做什么？",
        dialogueSpeakerPinyin = "Nǐ jiānglái xiǎng zuò shénme?",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮助。:bāngzhù.", "我们:Wǒmen", "互相:hùxiāng", "应该:yīnggāi"),
        correctAnswer = "我们,应该,互相,帮助。",
        audioToSpeak = "我们应该互相帮助。"
    ),
    Exercise(
        id = "u98_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你将来想做什么？",
        targetPinyin = "Nǐ jiānglái xiǎng zuò shénme?",
        targetTranslation = "Di masa depan kamu ingin melakukan apa?",
        dialogueSpeakerText = "我们应该互相帮助。",
        dialogueSpeakerPinyin = "Wǒmen yīnggāi hùxiāng bāngzhù.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("什么？:shénme?", "做:zuò", "想:xiǎng", "将来:jiānglái", "你:Nǐ"),
        correctAnswer = "你,将来,想,做,什么？",
        audioToSpeak = "你将来想做什么？"
    ),
    Exercise(
        id = "u98_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们应该互相帮助。",
        targetPinyin = "Wǒmen yīnggāi hùxiāng bāngzhù.",
        targetTranslation = "Kita seharusnya saling membantu.",
        sentenceWithBlank = "____ 应该 互相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "帮助。:bāngzhù.", "互相:hùxiāng", "应该:yīnggāi"),
        correctAnswer = "我们,帮助。",
        audioToSpeak = "我们应该互相帮助。"
    ),
    Exercise(
        id = "u98_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你将来想做什么？",
        targetPinyin = "Nǐ jiānglái xiǎng zuò shénme?",
        targetTranslation = "Di masa depan kamu ingin melakukan apa?",
        sentenceWithBlank = "____ 将来 想 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "什么？:shénme?", "做:zuò", "想:xiǎng"),
        correctAnswer = "你,什么？",
        audioToSpeak = "你将来想做什么？"
    ),
    Exercise(
        id = "u98_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互相",
        targetPinyin = "hùxiāng",
        targetTranslation = "Saling / satu sama lain",
        correctAnswer = "Saling / satu sama lain",
        audioToSpeak = "互相",
        pictureOptions = listOf(
            PictureOption("u98_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u98_s5_p1_opt1_1", "Saling / satu sama lain", "", R.drawable.art_two_friends, true),
            PictureOption("u98_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u98_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u98_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相互",
        targetPinyin = "xiānghù",
        targetTranslation = "Saling / timbal balik",
        correctAnswer = "Saling / timbal balik",
        audioToSpeak = "相互",
        pictureOptions = listOf(
            PictureOption("u98_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u98_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u98_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u98_s5_p1_opt2_1", "Saling / timbal balik", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u98_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将来",
        targetPinyin = "jiānglái",
        targetTranslation = "Masa depan",
        correctAnswer = "Masa depan",
        audioToSpeak = "将来",
        pictureOptions = listOf(
            PictureOption("u98_s5_p1_q3_pc1_opt2", "Masa depan", "", R.drawable.art_gram_future, true),
            PictureOption("u98_s5_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u98_s5_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u98_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s5_p1_m3_1", "互相", "hùxiāng", "Saling / satu sama lain"),
            MatchPairItem("u98_s5_p1_m3_2", "相互", "xiānghù", "Saling / timbal balik"),
            MatchPairItem("u98_s5_p1_m3_3", "将来", "jiānglái", "Masa depan")
        )
    ),

    Exercise(
        id = "u98_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saling / satu sama lain",
        sentenceWithBlank = "互相 (________)",
        targetHanzi = "互相",
        targetPinyin = "hùxiāng",
        correctAnswer = "huxiang",
        keyboardKeys = listOf("h", "u", "x", "i", "a", "n", "g", "e", "o", "s", "t", "l"),
        audioToSpeak = "互相"
    ),

    Exercise(
        id = "u98_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saling / timbal balik",
        sentenceWithBlank = "相互 (________)",
        targetHanzi = "相互",
        targetPinyin = "xiānghù",
        correctAnswer = "xianghu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "h", "u", "e", "o", "s", "t", "l"),
        audioToSpeak = "相互"
    ),

    Exercise(
        id = "u98_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 互相 帮助。",
        targetPinyin = "Wǒmen yīnggāi hùxiāng bāngzhù.",
        targetTranslation = "Kita seharusnya saling membantu.",
        correctAnswer = "Kita seharusnya saling membantu.",
        audioToSpeak = "我们应该互相帮助。",
        options = listOf(
            "Kita seharusnya saling membantu.",
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
            "Aku sudah membereskannya.",
            "Acara kali ini sangat sukses."
        )
    ),

    Exercise(
        id = "u98_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 将来 想 做 什么？",
        targetPinyin = "Nǐ jiānglái xiǎng zuò shénme?",
        targetTranslation = "Di masa depan kamu ingin melakukan apa?",
        correctAnswer = "Di masa depan kamu ingin melakukan apa?",
        illustrationRes = 0,
        audioToSpeak = "你将来想做什么？",
        options = listOf(
            "Di masa depan kamu ingin melakukan apa?",
            "Antara teman baik harus saling memahami.",
            "Aku berharap di masa depan bisa berwisata ke Tiongkok.",
            "Udara pagi hari sangat segar."
        )
    ),

    Exercise(
        id = "u98_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita seharusnya saling membantu.",
        targetHanzi = "我们 应该 互相 帮助。",
        targetPinyin = "Wǒmen yīnggāi hùxiāng bāngzhù.",
        wordChips = listOf("帮助。:bāngzhù.", "我们:Wǒmen", "互相:hùxiāng", "应该:yīnggāi"),
        correctAnswer = "我们,应该,互相,帮助。",
        illustrationRes = 0,
        audioToSpeak = "我们应该互相帮助。"
    ),

    Exercise(
        id = "u98_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di masa depan kamu ingin melakukan apa?",
        targetHanzi = "你 将来 想 做 什么？",
        targetPinyin = "Nǐ jiānglái xiǎng zuò shénme?",
        wordChips = listOf("什么？:shénme?", "做:zuò", "想:xiǎng", "将来:jiānglái", "你:Nǐ"),
        correctAnswer = "你,将来,想,做,什么？",
        audioToSpeak = "你将来想做什么？"
    )
)

val bab98Stage5Part2Exercises = listOf(
    Exercise(
        id = "u98_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相互",
        targetPinyin = "xiānghù",
        targetTranslation = "Saling / timbal balik",
        correctAnswer = "Saling / timbal balik",
        audioToSpeak = "相互",
        pictureOptions = listOf(
            PictureOption("u98_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s5_p2_opt1_1", "Saling / timbal balik", "", R.drawable.art_two_friends, true),
            PictureOption("u98_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u98_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u98_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将来",
        targetPinyin = "jiānglái",
        targetTranslation = "Masa depan",
        correctAnswer = "Masa depan",
        audioToSpeak = "将来",
        pictureOptions = listOf(
            PictureOption("u98_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u98_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u98_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u98_s5_p2_opt2_1", "Masa depan", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u98_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互相",
        targetPinyin = "hùxiāng",
        targetTranslation = "Saling / satu sama lain",
        correctAnswer = "Saling / satu sama lain",
        audioToSpeak = "互相",
        pictureOptions = listOf(
            PictureOption("u98_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u98_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u98_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u98_s5_p2_q3_pc1_opt1", "Saling / satu sama lain", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u98_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s5_p2_m3_1", "互相", "hùxiāng", "Saling / satu sama lain"),
            MatchPairItem("u98_s5_p2_m3_2", "相互", "xiānghù", "Saling / timbal balik"),
            MatchPairItem("u98_s5_p2_m3_3", "将来", "jiānglái", "Masa depan")
        )
    ),

    Exercise(
        id = "u98_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saling / timbal balik",
        sentenceWithBlank = "相互 (________)",
        targetHanzi = "相互",
        targetPinyin = "xiānghù",
        correctAnswer = "xianghu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "h", "u", "e", "o", "s", "t", "l"),
        audioToSpeak = "相互"
    ),

    Exercise(
        id = "u98_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Masa depan",
        sentenceWithBlank = "将来 (________)",
        targetHanzi = "将来",
        targetPinyin = "jiānglái",
        correctAnswer = "jianglai",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "将来"
    ),

    Exercise(
        id = "u98_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好 朋友 之间 要 相互 理解。",
        targetPinyin = "Hǎo péngyou zhījiān yào xiānghù lǐjiě.",
        targetTranslation = "Antara teman baik harus saling memahami.",
        correctAnswer = "Antara teman baik harus saling memahami.",
        audioToSpeak = "好朋友之间要相互理解。",
        options = listOf(
            "Antara teman baik harus saling memahami.",
            "Aku sudah membereskannya.",
            "Acara kali ini sangat sukses.",
            "Kita harus berani menghadapi kesulitan."
        )
    ),

    Exercise(
        id = "u98_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 希望 将来 去 中国 旅游。",
        targetPinyin = "Wǒ xīwàng jiānglái qù Zhōngguó lǚyóu.",
        targetTranslation = "Aku berharap di masa depan bisa berwisata ke Tiongkok.",
        correctAnswer = "Aku berharap di masa depan bisa berwisata ke Tiongkok.",
        illustrationRes = 0,
        audioToSpeak = "我希望将来去中国旅游。",
        options = listOf(
            "Aku berharap di masa depan bisa berwisata ke Tiongkok.",
            "Antara teman baik harus saling memahami.",
            "Udara pagi hari sangat segar.",
            "Ayo kita pergi makan siang."
        )
    ),

    Exercise(
        id = "u98_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Antara teman baik harus saling memahami.",
        targetHanzi = "好 朋友 之间 要 相互 理解。",
        targetPinyin = "Hǎo péngyou zhījiān yào xiānghù lǐjiě.",
        wordChips = listOf("要:yào", "相互:xiānghù", "好:Hǎo", "之间:zhījiān", "朋友:péngyou", "理解。:lǐjiě."),
        correctAnswer = "好,朋友,之间,要,相互,理解。",
        illustrationRes = 0,
        audioToSpeak = "好朋友之间要相互理解。"
    ),

    Exercise(
        id = "u98_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku berharap di masa depan bisa berwisata ke Tiongkok.",
        targetHanzi = "我 希望 将来 去 中国 旅游。",
        targetPinyin = "Wǒ xīwàng jiānglái qù Zhōngguó lǚyóu.",
        wordChips = listOf("我:Wǒ", "去:qù", "中国:Zhōngguó", "希望:xīwàng", "将来:jiānglái", "旅游。:lǚyóu."),
        correctAnswer = "我,希望,将来,去,中国,旅游。",
        audioToSpeak = "我希望将来去中国旅游。"
    )
)
