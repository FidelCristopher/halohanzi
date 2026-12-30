package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage7Part1Exercises = listOf(
    Exercise(
        id = "u90_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "眼前的景色真美。",
        targetPinyin = "Yǎnqián de jǐngsè zhēn měi.",
        targetTranslation = "Pemandangan di depan mata sungguh indah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("眼前:Yǎnqián", "景色:jǐngsè", "的:de", "真:zhēn", "美。:měi."),
        correctAnswer = "眼前,的,景色,真,美。",
        audioToSpeak = "眼前的景色真美。"
    ),
    Exercise(
        id = "u90_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们缺少一个人。",
        targetPinyin = "Wǒmen quēshǎo yí ge rén.",
        targetTranslation = "Kami kekurangan satu orang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人。:rén.", "我们:Wǒmen", "缺少:quēshǎo", "一:yí", "个:ge"),
        correctAnswer = "我们,缺少,一,个,人。",
        audioToSpeak = "我们缺少一个人。"
    ),
    Exercise(
        id = "u90_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "眼前的景色真美。",
        targetPinyin = "Yǎnqián de jǐngsè zhēn měi.",
        targetTranslation = "Pemandangan di depan mata sungguh indah.",
        sentenceWithBlank = "____ 的 景色 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("眼前:Yǎnqián", "美。:měi.", "景色:jǐngsè", "的:de"),
        correctAnswer = "眼前,美。",
        audioToSpeak = "眼前的景色真美。"
    ),
    Exercise(
        id = "u90_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们缺少一个人。",
        targetPinyin = "Wǒmen quēshǎo yí ge rén.",
        targetTranslation = "Kami kekurangan satu orang.",
        sentenceWithBlank = "____ 缺少 一 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "人。:rén.", "缺少:quēshǎo", "一:yí"),
        correctAnswer = "我们,人。",
        audioToSpeak = "我们缺少一个人。"
    ),
    Exercise(
        id = "u90_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼前",
        targetPinyin = "yǎnqián",
        targetTranslation = "Di depan mata",
        correctAnswer = "Di depan mata",
        audioToSpeak = "眼前",
        pictureOptions = listOf(
            PictureOption("u90_s7_p1_opt1_1", "Di depan mata", "", R.drawable.art_pos_front, true),
            PictureOption("u90_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u90_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u90_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺少",
        targetPinyin = "quēshǎo",
        targetTranslation = "Kekurangan",
        correctAnswer = "Kekurangan",
        audioToSpeak = "缺少",
        pictureOptions = listOf(
            PictureOption("u90_s7_p1_opt2_1", "Kekurangan", "", R.drawable.art_person_murid, true),
            PictureOption("u90_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u90_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u90_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u90_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s7_p1_m3_1", "眼前", "yǎnqián", "Di depan mata"),
            MatchPairItem("u90_s7_p1_m3_2", "缺少", "quēshǎo", "Kekurangan")
        )
    ),

    Exercise(
        id = "u90_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di depan mata",
        sentenceWithBlank = "眼前 (________)",
        targetHanzi = "眼前",
        targetPinyin = "yǎnqián",
        correctAnswer = "yanqian",
        keyboardKeys = listOf("y", "a", "n", "q", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "眼前"
    ),

    Exercise(
        id = "u90_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kekurangan",
        sentenceWithBlank = "缺少 (________)",
        targetHanzi = "缺少",
        targetPinyin = "quēshǎo",
        correctAnswer = "queshao",
        keyboardKeys = listOf("q", "u", "e", "s", "h", "a", "o", "i", "n", "g", "t", "l"),
        audioToSpeak = "缺少"
    ),

    Exercise(
        id = "u90_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "眼前 的 景色 真 美。",
        targetPinyin = "Yǎnqián de jǐngsè zhēn měi.",
        targetTranslation = "Pemandangan di depan mata sungguh indah.",
        correctAnswer = "Pemandangan di depan mata sungguh indah.",
        audioToSpeak = "眼前的景色真美。",
        options = listOf(
            "Pemandangan di depan mata sungguh indah.",
            "Adik setelah potong rambut terlihat sangat tampan.",
            "Warna ini sangat cocok untukmu.",
            "Dia sudah beradaptasi dengan kehidupan baru."
        )
    ),

    Exercise(
        id = "u90_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 缺少 一 个 人。",
        targetPinyin = "Wǒmen quēshǎo yí ge rén.",
        targetTranslation = "Kami kekurangan satu orang.",
        correctAnswer = "Kami kekurangan satu orang.",
        illustrationRes = 0,
        audioToSpeak = "我们缺少一个人。",
        options = listOf(
            "Kami kekurangan satu orang.",
            "Hari sudah terang, waktunya bangun tidur.",
            "Pemandangan di depan mata sungguh indah.",
            "Selesaikan dulu masalah di depan mata."
        )
    ),

    Exercise(
        id = "u90_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan di depan mata sungguh indah.",
        targetHanzi = "眼前 的 景色 真 美。",
        targetPinyin = "Yǎnqián de jǐngsè zhēn měi.",
        wordChips = listOf("眼前:Yǎnqián", "景色:jǐngsè", "的:de", "真:zhēn", "美。:měi."),
        correctAnswer = "眼前,的,景色,真,美。",
        illustrationRes = 0,
        audioToSpeak = "眼前的景色真美。"
    ),

    Exercise(
        id = "u90_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami kekurangan satu orang.",
        targetHanzi = "我们 缺少 一 个 人。",
        targetPinyin = "Wǒmen quēshǎo yí ge rén.",
        wordChips = listOf("人。:rén.", "我们:Wǒmen", "缺少:quēshǎo", "一:yí", "个:ge"),
        correctAnswer = "我们,缺少,一,个,人。",
        audioToSpeak = "我们缺少一个人。"
    )
)

val bab90Stage7Part2Exercises = listOf(
    Exercise(
        id = "u90_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺少",
        targetPinyin = "quēshǎo",
        targetTranslation = "Kekurangan",
        correctAnswer = "Kekurangan",
        audioToSpeak = "缺少",
        pictureOptions = listOf(
            PictureOption("u90_s7_p2_opt1_1", "Kekurangan", "", R.drawable.art_person_murid, true),
            PictureOption("u90_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u90_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u90_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u90_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼前",
        targetPinyin = "yǎnqián",
        targetTranslation = "Di depan mata",
        correctAnswer = "Di depan mata",
        audioToSpeak = "眼前",
        pictureOptions = listOf(
            PictureOption("u90_s7_p2_q2_pc1_opt1", "Di depan mata", "", R.drawable.art_pos_front, true),
            PictureOption("u90_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u90_s7_p2_q2_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u90_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u90_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s7_p2_m2_1", "眼前", "yǎnqián", "Di depan mata"),
            MatchPairItem("u90_s7_p2_m2_2", "缺少", "quēshǎo", "Kekurangan")
        )
    ),

    Exercise(
        id = "u90_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kekurangan",
        sentenceWithBlank = "缺少 (________)",
        targetHanzi = "缺少",
        targetPinyin = "quēshǎo",
        correctAnswer = "queshao",
        keyboardKeys = listOf("q", "u", "e", "s", "h", "a", "o", "i", "n", "g", "t", "l"),
        audioToSpeak = "缺少"
    ),

    Exercise(
        id = "u90_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "先 解决 眼前 的 问题 吧。",
        targetPinyin = "Xiān jiějué yǎnqián de wèntí ba.",
        targetTranslation = "Selesaikan dulu masalah di depan mata.",
        correctAnswer = "Selesaikan dulu masalah di depan mata.",
        audioToSpeak = "先解决眼前的问题吧。",
        options = listOf(
            "Selesaikan dulu masalah di depan mata.",
            "Warna ini sangat cocok untukmu.",
            "Dia sudah beradaptasi dengan kehidupan baru.",
            "Rencana ini sesuai dengan persyaratan kami."
        )
    ),

    Exercise(
        id = "u90_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 努力， 只是 缺少 经验。",
        targetPinyin = "Tā fēicháng nǔlì, zhǐshì quēshǎo jīngyàn.",
        targetTranslation = "Dia sangat rajin, hanya kurang pengalaman.",
        correctAnswer = "Dia sangat rajin, hanya kurang pengalaman.",
        illustrationRes = 0,
        audioToSpeak = "他非常努力，只是缺少经验。",
        options = listOf(
            "Dia sangat rajin, hanya kurang pengalaman.",
            "Pemandangan di depan mata sungguh indah.",
            "Kami kekurangan satu orang.",
            "Selesaikan dulu masalah di depan mata."
        )
    ),

    Exercise(
        id = "u90_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesaikan dulu masalah di depan mata.",
        targetHanzi = "先 解决 眼前 的 问题 吧。",
        targetPinyin = "Xiān jiějué yǎnqián de wèntí ba.",
        wordChips = listOf("吧。:ba.", "问题:wèntí", "解决:jiějué", "先:Xiān", "眼前:yǎnqián", "的:de"),
        correctAnswer = "先,解决,眼前,的,问题,吧。",
        illustrationRes = 0,
        audioToSpeak = "先解决眼前的问题吧。"
    ),

    Exercise(
        id = "u90_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat rajin, hanya kurang pengalaman.",
        targetHanzi = "他 非常 努力， 只是 缺少 经验。",
        targetPinyin = "Tā fēicháng nǔlì, zhǐshì quēshǎo jīngyàn.",
        wordChips = listOf("非常:fēicháng", "经验。:jīngyàn.", "缺少:quēshǎo", "努力，:nǔlì,", "他:Tā", "只是:zhǐshì"),
        correctAnswer = "他,非常,努力，,只是,缺少,经验。",
        audioToSpeak = "他非常努力，只是缺少经验。"
    )
)
