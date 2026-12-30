package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage2Part1Exercises = listOf(
    Exercise(
        id = "u158_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师指导我们学习。",
        targetPinyin = "Lǎoshī zhǐdǎo wǒmen xuéxí.",
        targetTranslation = "Guru membimbing kami belajar.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("指导:zhǐdǎo", "学习。:xuéxí.", "老师:Lǎoshī", "我们:wǒmen"),
        correctAnswer = "老师,指导,我们,学习。",
        audioToSpeak = "老师指导我们学习。"
    ),
    Exercise(
        id = "u158_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是著名导演。",
        targetPinyin = "Tā shì zhùmíng dǎoyǎn.",
        targetTranslation = "Dia adalah sutradara terkenal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("导演。:dǎoyǎn.", "是:shì", "著名:zhùmíng", "他:Tā"),
        correctAnswer = "他,是,著名,导演。",
        audioToSpeak = "他是著名导演。"
    ),
    Exercise(
        id = "u158_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师指导我们学习。",
        targetPinyin = "Lǎoshī zhǐdǎo wǒmen xuéxí.",
        targetTranslation = "Guru membimbing kami belajar.",
        sentenceWithBlank = "____ 指导 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "学习。:xuéxí.", "指导:zhǐdǎo", "我们:wǒmen"),
        correctAnswer = "老师,学习。",
        audioToSpeak = "老师指导我们学习。"
    ),
    Exercise(
        id = "u158_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是著名导演。",
        targetPinyin = "Tā shì zhùmíng dǎoyǎn.",
        targetTranslation = "Dia adalah sutradara terkenal.",
        sentenceWithBlank = "____ 是 著名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "导演。:dǎoyǎn.", "是:shì", "著名:zhùmíng"),
        correctAnswer = "他,导演。",
        audioToSpeak = "他是著名导演。"
    ),
    Exercise(
        id = "u158_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领导",
        targetPinyin = "lǐngdǎo",
        targetTranslation = "Memimpin / pemimpin",
        correctAnswer = "Memimpin / pemimpin",
        audioToSpeak = "领导",
        pictureOptions = listOf(
            PictureOption("u158_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s2_p1_opt1_1", "Memimpin / pemimpin", "", R.drawable.art_action_sleep, true),
            PictureOption("u158_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u158_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u158_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指导",
        targetPinyin = "zhǐdǎo",
        targetTranslation = "Membimbing / mengarahkan",
        correctAnswer = "Membimbing / mengarahkan",
        audioToSpeak = "指导",
        pictureOptions = listOf(
            PictureOption("u158_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u158_s2_p1_opt2_1", "Membimbing / mengarahkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u158_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u158_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u158_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导演",
        targetPinyin = "dǎoyǎn",
        targetTranslation = "Sutradara / mengarahkan",
        correctAnswer = "Sutradara / mengarahkan",
        audioToSpeak = "导演",
        pictureOptions = listOf(
            PictureOption("u158_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u158_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u158_s2_p1_q3_pc1_opt4", "Sutradara / mengarahkan", "", R.drawable.art_art_actor, true)
        )
    ),
    Exercise(
        id = "u158_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s2_p1_m3_1", "领导", "lǐngdǎo", "Memimpin / pemimpin"),
            MatchPairItem("u158_s2_p1_m3_2", "指导", "zhǐdǎo", "Membimbing / mengarahkan"),
            MatchPairItem("u158_s2_p1_m3_3", "导演", "dǎoyǎn", "Sutradara / mengarahkan")
        )
    ),

    Exercise(
        id = "u158_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memimpin / pemimpin",
        sentenceWithBlank = "领导 (________)",
        targetHanzi = "领导",
        targetPinyin = "lǐngdǎo",
        correctAnswer = "lingdao",
        keyboardKeys = listOf("l", "i", "n", "g", "d", "a", "o", "e", "u", "h", "s", "t"),
        audioToSpeak = "领导"
    ),

    Exercise(
        id = "u158_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membimbing / mengarahkan",
        sentenceWithBlank = "指导 (________)",
        targetHanzi = "指导",
        targetPinyin = "zhǐdǎo",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "指导"
    ),

    Exercise(
        id = "u158_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 指导 我们 学习。",
        targetPinyin = "Lǎoshī zhǐdǎo wǒmen xuéxí.",
        targetTranslation = "Guru membimbing kami belajar.",
        correctAnswer = "Guru membimbing kami belajar.",
        audioToSpeak = "老师指导我们学习。",
        options = listOf(
            "Guru membimbing kami belajar.",
            "Pemimpin kami sangat baik kepada semua orang.",
            "Terima kasih atas bimbingan pemimpin kepada saya.",
            "Sekolah mengorganisasi sebuah acara."
        )
    ),

    Exercise(
        id = "u158_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 著名 导演。",
        targetPinyin = "Tā shì zhùmíng dǎoyǎn.",
        targetTranslation = "Dia adalah sutradara terkenal.",
        correctAnswer = "Dia adalah sutradara terkenal.",
        illustrationRes = 0,
        audioToSpeak = "他是著名导演。",
        options = listOf(
            "Dia adalah sutradara terkenal.",
            "Tolong pilah sampahnya.",
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Ayo kita adakan perjalanan wisata akhir pekan ini."
        )
    ),

    Exercise(
        id = "u158_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru membimbing kami belajar.",
        targetHanzi = "老师 指导 我们 学习。",
        targetPinyin = "Lǎoshī zhǐdǎo wǒmen xuéxí.",
        wordChips = listOf("指导:zhǐdǎo", "学习。:xuéxí.", "老师:Lǎoshī", "我们:wǒmen"),
        correctAnswer = "老师,指导,我们,学习。",
        illustrationRes = 0,
        audioToSpeak = "老师指导我们学习。"
    ),

    Exercise(
        id = "u158_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah sutradara terkenal.",
        targetHanzi = "他 是 著名 导演。",
        targetPinyin = "Tā shì zhùmíng dǎoyǎn.",
        wordChips = listOf("导演。:dǎoyǎn.", "是:shì", "著名:zhùmíng", "他:Tā"),
        correctAnswer = "他,是,著名,导演。",
        audioToSpeak = "他是著名导演。"
    )
)

val bab158Stage2Part2Exercises = listOf(
    Exercise(
        id = "u158_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指导",
        targetPinyin = "zhǐdǎo",
        targetTranslation = "Membimbing / mengarahkan",
        correctAnswer = "Membimbing / mengarahkan",
        audioToSpeak = "指导",
        pictureOptions = listOf(
            PictureOption("u158_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u158_s2_p2_opt1_1", "Membimbing / mengarahkan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u158_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u158_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u158_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导演",
        targetPinyin = "dǎoyǎn",
        targetTranslation = "Sutradara / mengarahkan",
        correctAnswer = "Sutradara / mengarahkan",
        audioToSpeak = "导演",
        pictureOptions = listOf(
            PictureOption("u158_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u158_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u158_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u158_s2_p2_opt2_1", "Sutradara / mengarahkan", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u158_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领导",
        targetPinyin = "lǐngdǎo",
        targetTranslation = "Memimpin / pemimpin",
        correctAnswer = "Memimpin / pemimpin",
        audioToSpeak = "领导",
        pictureOptions = listOf(
            PictureOption("u158_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u158_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u158_s2_p2_q3_pc1_opt1", "Memimpin / pemimpin", "", R.drawable.art_action_sleep, true),
            PictureOption("u158_s2_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u158_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s2_p2_m3_1", "领导", "lǐngdǎo", "Memimpin / pemimpin"),
            MatchPairItem("u158_s2_p2_m3_2", "指导", "zhǐdǎo", "Membimbing / mengarahkan"),
            MatchPairItem("u158_s2_p2_m3_3", "导演", "dǎoyǎn", "Sutradara / mengarahkan")
        )
    ),

    Exercise(
        id = "u158_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membimbing / mengarahkan",
        sentenceWithBlank = "指导 (________)",
        targetHanzi = "指导",
        targetPinyin = "zhǐdǎo",
        correctAnswer = "zhidao",
        keyboardKeys = listOf("z", "h", "i", "d", "a", "o", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "指导"
    ),

    Exercise(
        id = "u158_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sutradara / mengarahkan",
        sentenceWithBlank = "导演 (________)",
        targetHanzi = "导演",
        targetPinyin = "dǎoyǎn",
        correctAnswer = "daoyan",
        keyboardKeys = listOf("d", "a", "o", "y", "n", "e", "i", "u", "g", "h", "s", "t"),
        audioToSpeak = "导演"
    ),

    Exercise(
        id = "u158_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们的 领导 对 大家 很 好。",
        targetPinyin = "Wǒmende lǐngdǎo duì dàjiā hěn hǎo.",
        targetTranslation = "Pemimpin kami sangat baik kepada semua orang.",
        correctAnswer = "Pemimpin kami sangat baik kepada semua orang.",
        audioToSpeak = "我们的领导对大家很好。",
        options = listOf(
            "Pemimpin kami sangat baik kepada semua orang.",
            "Terima kasih atas bimbingan pemimpin kepada saya.",
            "Sekolah mengorganisasi sebuah acara.",
            "Tolong pilah sampahnya."
        )
    ),

    Exercise(
        id = "u158_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 领导 对 我 的 指导。",
        targetPinyin = "Xièxie lǐngdǎo duì wǒ de zhǐdǎo.",
        targetTranslation = "Terima kasih atas bimbingan pemimpin kepada saya.",
        correctAnswer = "Terima kasih atas bimbingan pemimpin kepada saya.",
        illustrationRes = 0,
        audioToSpeak = "谢谢领导对我的指导。",
        options = listOf(
            "Terima kasih atas bimbingan pemimpin kepada saya.",
            "Buku-buku di atas meja tersusun sangat rapi.",
            "Ayo kita adakan perjalanan wisata akhir pekan ini.",
            "Hal ini membuat saya senang."
        )
    ),

    Exercise(
        id = "u158_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemimpin kami sangat baik kepada semua orang.",
        targetHanzi = "我们的 领导 对 大家 很 好。",
        targetPinyin = "Wǒmende lǐngdǎo duì dàjiā hěn hǎo.",
        wordChips = listOf("我们的:Wǒmende", "领导:lǐngdǎo", "好。:hǎo.", "很:hěn", "对:duì", "大家:dàjiā"),
        correctAnswer = "我们的,领导,对,大家,很,好。",
        illustrationRes = 0,
        audioToSpeak = "我们的领导对大家很好。"
    ),

    Exercise(
        id = "u158_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas bimbingan pemimpin kepada saya.",
        targetHanzi = "谢谢 领导 对 我 的 指导。",
        targetPinyin = "Xièxie lǐngdǎo duì wǒ de zhǐdǎo.",
        wordChips = listOf("谢谢:Xièxie", "领导:lǐngdǎo", "对:duì", "我:wǒ", "指导。:zhǐdǎo.", "的:de"),
        correctAnswer = "谢谢,领导,对,我,的,指导。",
        audioToSpeak = "谢谢领导对我的指导。"
    )
)
