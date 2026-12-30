package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage4Part1Exercises = listOf(
    Exercise(
        id = "u90_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你今天真帅！",
        targetPinyin = "Nǐ jīntiān zhēn shuài!",
        targetTranslation = "Kamu hari ini sungguh tampan!",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("真:zhēn", "帅！:shuài!", "今天:jīntiān", "你:Nǐ"),
        correctAnswer = "你,今天,真,帅！",
        audioToSpeak = "你今天真帅！"
    ),
    Exercise(
        id = "u90_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我周末去理发。",
        targetPinyin = "Wǒ zhōumò qù lǐfà.",
        targetTranslation = "Saya akhir pekan pergi potong rambut.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("去:qù", "理发。:lǐfà.", "周末:zhōumò", "我:Wǒ"),
        correctAnswer = "我,周末,去,理发。",
        audioToSpeak = "我周末去理发。"
    ),
    Exercise(
        id = "u90_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你今天真帅！",
        targetPinyin = "Nǐ jīntiān zhēn shuài!",
        targetTranslation = "Kamu hari ini sungguh tampan!",
        sentenceWithBlank = "____ 今天 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "帅！:shuài!", "真:zhēn", "今天:jīntiān"),
        correctAnswer = "你,帅！",
        audioToSpeak = "你今天真帅！"
    ),
    Exercise(
        id = "u90_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我周末去理发。",
        targetPinyin = "Wǒ zhōumò qù lǐfà.",
        targetTranslation = "Saya akhir pekan pergi potong rambut.",
        sentenceWithBlank = "____ 周末 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "理发。:lǐfà.", "去:qù", "周末:zhōumò"),
        correctAnswer = "我,理发。",
        audioToSpeak = "我周末去理发。"
    ),
    Exercise(
        id = "u90_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帅",
        targetPinyin = "shuài",
        targetTranslation = "Tampan / gagah",
        correctAnswer = "Tampan / gagah",
        audioToSpeak = "帅",
        pictureOptions = listOf(
            PictureOption("u90_s4_p1_opt1_1", "Tampan / gagah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u90_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u90_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u90_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u90_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样子",
        targetPinyin = "yàngzi",
        targetTranslation = "Penampilan / rupa",
        correctAnswer = "Penampilan / rupa",
        audioToSpeak = "样子",
        pictureOptions = listOf(
            PictureOption("u90_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u90_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u90_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u90_s4_p1_opt2_1", "Penampilan / rupa", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u90_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理发",
        targetPinyin = "lǐfà",
        targetTranslation = "Potong rambut",
        correctAnswer = "Potong rambut",
        audioToSpeak = "理发",
        pictureOptions = listOf(
            PictureOption("u90_s4_p1_q3_pc1_opt1", "Potong rambut", "", R.drawable.art_body_hair, true),
            PictureOption("u90_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u90_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u90_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u90_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s4_p1_m3_1", "帅", "shuài", "Tampan / gagah"),
            MatchPairItem("u90_s4_p1_m3_2", "样子", "yàngzi", "Penampilan / rupa"),
            MatchPairItem("u90_s4_p1_m3_3", "理发", "lǐfà", "Potong rambut")
        )
    ),

    Exercise(
        id = "u90_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tampan / gagah",
        sentenceWithBlank = "帅 (________)",
        targetHanzi = "帅",
        targetPinyin = "shuài",
        correctAnswer = "shuai",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "帅"
    ),

    Exercise(
        id = "u90_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penampilan / rupa",
        sentenceWithBlank = "样子 (________)",
        targetHanzi = "样子",
        targetPinyin = "yàngzi",
        correctAnswer = "yangzi",
        keyboardKeys = listOf("y", "a", "n", "g", "z", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "样子"
    ),

    Exercise(
        id = "u90_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 今天 真 帅！",
        targetPinyin = "Nǐ jīntiān zhēn shuài!",
        targetTranslation = "Kamu hari ini sungguh tampan!",
        correctAnswer = "Kamu hari ini sungguh tampan!",
        audioToSpeak = "你今天真帅！",
        options = listOf(
            "Kamu hari ini sungguh tampan!",
            "Dia adalah gadis yang cantik.",
            "Semoga harimu indah.",
            "Langit senja hari ini sangat cantik."
        )
    ),

    Exercise(
        id = "u90_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 周末 去 理发。",
        targetPinyin = "Wǒ zhōumò qù lǐfà.",
        targetTranslation = "Saya akhir pekan pergi potong rambut.",
        correctAnswer = "Saya akhir pekan pergi potong rambut.",
        illustrationRes = 0,
        audioToSpeak = "我周末去理发。",
        options = listOf(
            "Saya akhir pekan pergi potong rambut.",
            "Adik setelah potong rambut terlihat sangat tampan.",
            "Warna ini sangat cocok untukmu.",
            "Dia sudah beradaptasi dengan kehidupan baru."
        )
    ),

    Exercise(
        id = "u90_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu hari ini sungguh tampan!",
        targetHanzi = "你 今天 真 帅！",
        targetPinyin = "Nǐ jīntiān zhēn shuài!",
        wordChips = listOf("真:zhēn", "帅！:shuài!", "今天:jīntiān", "你:Nǐ"),
        correctAnswer = "你,今天,真,帅！",
        illustrationRes = 0,
        audioToSpeak = "你今天真帅！"
    ),

    Exercise(
        id = "u90_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya akhir pekan pergi potong rambut.",
        targetHanzi = "我 周末 去 理发。",
        targetPinyin = "Wǒ zhōumò qù lǐfà.",
        wordChips = listOf("去:qù", "理发。:lǐfà.", "周末:zhōumò", "我:Wǒ"),
        correctAnswer = "我,周末,去,理发。",
        audioToSpeak = "我周末去理发。"
    )
)

val bab90Stage4Part2Exercises = listOf(
    Exercise(
        id = "u90_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样子",
        targetPinyin = "yàngzi",
        targetTranslation = "Penampilan / rupa",
        correctAnswer = "Penampilan / rupa",
        audioToSpeak = "样子",
        pictureOptions = listOf(
            PictureOption("u90_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u90_s4_p2_opt1_1", "Penampilan / rupa", "", R.drawable.art_body_face, true),
            PictureOption("u90_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u90_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理发",
        targetPinyin = "lǐfà",
        targetTranslation = "Potong rambut",
        correctAnswer = "Potong rambut",
        audioToSpeak = "理发",
        pictureOptions = listOf(
            PictureOption("u90_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u90_s4_p2_opt2_1", "Potong rambut", "", R.drawable.art_body_hair, true),
            PictureOption("u90_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u90_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u90_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帅",
        targetPinyin = "shuài",
        targetTranslation = "Tampan / gagah",
        correctAnswer = "Tampan / gagah",
        audioToSpeak = "帅",
        pictureOptions = listOf(
            PictureOption("u90_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u90_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u90_s4_p2_q3_pc1_opt4", "Tampan / gagah", "", R.drawable.art_expr_oh_my, true)
        )
    ),
    Exercise(
        id = "u90_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s4_p2_m3_1", "帅", "shuài", "Tampan / gagah"),
            MatchPairItem("u90_s4_p2_m3_2", "样子", "yàngzi", "Penampilan / rupa"),
            MatchPairItem("u90_s4_p2_m3_3", "理发", "lǐfà", "Potong rambut")
        )
    ),

    Exercise(
        id = "u90_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penampilan / rupa",
        sentenceWithBlank = "样子 (________)",
        targetHanzi = "样子",
        targetPinyin = "yàngzi",
        correctAnswer = "yangzi",
        keyboardKeys = listOf("y", "a", "n", "g", "z", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "样子"
    ),

    Exercise(
        id = "u90_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Potong rambut",
        sentenceWithBlank = "理发 (________)",
        targetHanzi = "理发",
        targetPinyin = "lǐfà",
        correctAnswer = "lifa",
        keyboardKeys = listOf("l", "i", "f", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "理发"
    ),

    Exercise(
        id = "u90_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 这件 衣服 的 样子。",
        targetPinyin = "Wǒ xǐhuan zhèjiàn yīfu de yàngzi.",
        targetTranslation = "Saya suka model baju ini.",
        correctAnswer = "Saya suka model baju ini.",
        audioToSpeak = "我喜欢这件衣服的样子。",
        options = listOf(
            "Saya suka model baju ini.",
            "Semoga harimu indah.",
            "Langit senja hari ini sangat cantik.",
            "Kamu hari ini sungguh tampan!"
        )
    ),

    Exercise(
        id = "u90_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 理发 后 看起来 很 帅。",
        targetPinyin = "Dìdi lǐfà hòu kànqǐlái hěn shuài.",
        targetTranslation = "Adik setelah potong rambut terlihat sangat tampan.",
        correctAnswer = "Adik setelah potong rambut terlihat sangat tampan.",
        illustrationRes = 0,
        audioToSpeak = "弟弟理发后看起来很帅。",
        options = listOf(
            "Adik setelah potong rambut terlihat sangat tampan.",
            "Warna ini sangat cocok untukmu.",
            "Dia sudah beradaptasi dengan kehidupan baru.",
            "Rencana ini sesuai dengan persyaratan kami."
        )
    ),

    Exercise(
        id = "u90_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka model baju ini.",
        targetHanzi = "我 喜欢 这件 衣服 的 样子。",
        targetPinyin = "Wǒ xǐhuan zhèjiàn yīfu de yàngzi.",
        wordChips = listOf("这件:zhèjiàn", "的:de", "我:Wǒ", "样子。:yàngzi.", "喜欢:xǐhuan", "衣服:yīfu"),
        correctAnswer = "我,喜欢,这件,衣服,的,样子。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢这件衣服的样子。"
    ),

    Exercise(
        id = "u90_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik setelah potong rambut terlihat sangat tampan.",
        targetHanzi = "弟弟 理发 后 看起来 很 帅。",
        targetPinyin = "Dìdi lǐfà hòu kànqǐlái hěn shuài.",
        wordChips = listOf("理发:lǐfà", "帅。:shuài.", "看起来:kànqǐlái", "很:hěn", "后:hòu", "弟弟:Dìdi"),
        correctAnswer = "弟弟,理发,后,看起来,很,帅。",
        audioToSpeak = "弟弟理发后看起来很帅。"
    )
)
