package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab121Stage7Part1Exercises = listOf(
    Exercise(
        id = "u121_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他发起了这个活动。",
        targetPinyin = "Tā fāqǐ le zhège huódòng.",
        targetTranslation = "Dia memprakarsai kegiatan ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "他:Tā", "活动。:huódòng.", "发起:fāqǐ", "了:le"),
        correctAnswer = "他,发起,了,这个,活动。",
        audioToSpeak = "他发起了这个活动。"
    ),
    Exercise(
        id = "u121_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸经常提起你。",
        targetPinyin = "Bàba jīngcháng tíqǐ nǐ.",
        targetTranslation = "Ayah sering menyebut-nyebut namamu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("经常:jīngcháng", "爸爸:Bàba", "提起:tíqǐ", "你。:nǐ."),
        correctAnswer = "爸爸,经常,提起,你。",
        audioToSpeak = "爸爸经常提起你。"
    ),
    Exercise(
        id = "u121_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他发起了这个活动。",
        targetPinyin = "Tā fāqǐ le zhège huódòng.",
        targetTranslation = "Dia memprakarsai kegiatan ini.",
        sentenceWithBlank = "____ 发起 了 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "活动。:huódòng.", "这个:zhège", "发起:fāqǐ"),
        correctAnswer = "他,活动。",
        audioToSpeak = "他发起了这个活动。"
    ),
    Exercise(
        id = "u121_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸经常提起你。",
        targetPinyin = "Bàba jīngcháng tíqǐ nǐ.",
        targetTranslation = "Ayah sering menyebut-nyebut namamu.",
        sentenceWithBlank = "____ 经常 提起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "你。:nǐ.", "经常:jīngcháng", "提起:tíqǐ"),
        correctAnswer = "爸爸,你。",
        audioToSpeak = "爸爸经常提起你。"
    ),
    Exercise(
        id = "u121_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发起",
        targetPinyin = "fāqǐ",
        targetTranslation = "Memulai / memprakarsai",
        correctAnswer = "Memulai / memprakarsai",
        audioToSpeak = "发起",
        pictureOptions = listOf(
            PictureOption("u121_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u121_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u121_s7_p1_opt1_1", "Memulai / memprakarsai", "", R.drawable.art_body_hair, true),
            PictureOption("u121_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u121_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提起",
        targetPinyin = "tíqǐ",
        targetTranslation = "Menyebutkan",
        correctAnswer = "Menyebutkan",
        audioToSpeak = "提起",
        pictureOptions = listOf(
            PictureOption("u121_s7_p1_opt2_1", "Menyebutkan", "", R.drawable.art_social_discussion, true),
            PictureOption("u121_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u121_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u121_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u121_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "守",
        targetPinyin = "shǒu",
        targetTranslation = "Menjaga / mematuhi",
        correctAnswer = "Menjaga / mematuhi",
        audioToSpeak = "守",
        pictureOptions = listOf(
            PictureOption("u121_s7_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u121_s7_p1_q3_pc1_opt4", "Menjaga / mematuhi", "", R.drawable.art_etq_bow, true),
            PictureOption("u121_s7_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s7_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u121_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s7_p1_m3_1", "发起", "fāqǐ", "Memulai / memprakarsai"),
            MatchPairItem("u121_s7_p1_m3_2", "提起", "tíqǐ", "Menyebutkan"),
            MatchPairItem("u121_s7_p1_m3_3", "守", "shǒu", "Menjaga / mematuhi")
        )
    ),

    Exercise(
        id = "u121_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memulai / memprakarsai",
        sentenceWithBlank = "发起 (________)",
        targetHanzi = "发起",
        targetPinyin = "fāqǐ",
        correctAnswer = "faqi",
        keyboardKeys = listOf("f", "a", "q", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "发起"
    ),

    Exercise(
        id = "u121_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebutkan",
        sentenceWithBlank = "提起 (________)",
        targetHanzi = "提起",
        targetPinyin = "tíqǐ",
        correctAnswer = "tiqi",
        keyboardKeys = listOf("t", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "提起"
    ),

    Exercise(
        id = "u121_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 发起 了 这个 活动。",
        targetPinyin = "Tā fāqǐ le zhège huódòng.",
        targetTranslation = "Dia memprakarsai kegiatan ini.",
        correctAnswer = "Dia memprakarsai kegiatan ini.",
        audioToSpeak = "他发起了这个活动。",
        options = listOf(
            "Dia memprakarsai kegiatan ini.",
            "Saat menyetir harus memperhatikan pejalan kaki di jalan.",
            "Perusahaan membutuhkan talenta yang unggul.",
            "Danau ini adalah buatan manusia."
        )
    ),

    Exercise(
        id = "u121_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 经常 提起 你。",
        targetPinyin = "Bàba jīngcháng tíqǐ nǐ.",
        targetTranslation = "Ayah sering menyebut-nyebut namamu.",
        correctAnswer = "Ayah sering menyebut-nyebut namamu.",
        illustrationRes = 0,
        audioToSpeak = "爸爸经常提起你。",
        options = listOf(
            "Ayah sering menyebut-nyebut namamu.",
            "Kakek adalah seorang dokter yang sangat luar biasa.",
            "Dia memprakarsai kegiatan ini.",
            "Sebagai manusia kita harus menepati janji."
        )
    ),

    Exercise(
        id = "u121_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memprakarsai kegiatan ini.",
        targetHanzi = "他 发起 了 这个 活动。",
        targetPinyin = "Tā fāqǐ le zhège huódòng.",
        wordChips = listOf("这个:zhège", "他:Tā", "活动。:huódòng.", "发起:fāqǐ", "了:le"),
        correctAnswer = "他,发起,了,这个,活动。",
        illustrationRes = 0,
        audioToSpeak = "他发起了这个活动。"
    ),

    Exercise(
        id = "u121_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah sering menyebut-nyebut namamu.",
        targetHanzi = "爸爸 经常 提起 你。",
        targetPinyin = "Bàba jīngcháng tíqǐ nǐ.",
        wordChips = listOf("经常:jīngcháng", "爸爸:Bàba", "提起:tíqǐ", "你。:nǐ."),
        correctAnswer = "爸爸,经常,提起,你。",
        audioToSpeak = "爸爸经常提起你。"
    )
)

val bab121Stage7Part2Exercises = listOf(
    Exercise(
        id = "u121_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提起",
        targetPinyin = "tíqǐ",
        targetTranslation = "Menyebutkan",
        correctAnswer = "Menyebutkan",
        audioToSpeak = "提起",
        pictureOptions = listOf(
            PictureOption("u121_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u121_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u121_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u121_s7_p2_opt1_1", "Menyebutkan", "", R.drawable.art_social_discussion, true)
        )
    ),

    Exercise(
        id = "u121_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "守",
        targetPinyin = "shǒu",
        targetTranslation = "Menjaga / mematuhi",
        correctAnswer = "Menjaga / mematuhi",
        audioToSpeak = "守",
        pictureOptions = listOf(
            PictureOption("u121_s7_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u121_s7_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u121_s7_p2_opt2_1", "Menjaga / mematuhi", "", R.drawable.art_etq_bow, true),
            PictureOption("u121_s7_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u121_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发起",
        targetPinyin = "fāqǐ",
        targetTranslation = "Memulai / memprakarsai",
        correctAnswer = "Memulai / memprakarsai",
        audioToSpeak = "发起",
        pictureOptions = listOf(
            PictureOption("u121_s7_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u121_s7_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u121_s7_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u121_s7_p2_q3_pc1_opt3", "Memulai / memprakarsai", "", R.drawable.art_body_hair, true)
        )
    ),
    Exercise(
        id = "u121_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s7_p2_m3_1", "发起", "fāqǐ", "Memulai / memprakarsai"),
            MatchPairItem("u121_s7_p2_m3_2", "提起", "tíqǐ", "Menyebutkan"),
            MatchPairItem("u121_s7_p2_m3_3", "守", "shǒu", "Menjaga / mematuhi")
        )
    ),

    Exercise(
        id = "u121_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebutkan",
        sentenceWithBlank = "提起 (________)",
        targetHanzi = "提起",
        targetPinyin = "tíqǐ",
        correctAnswer = "tiqi",
        keyboardKeys = listOf("t", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "提起"
    ),

    Exercise(
        id = "u121_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjaga / mematuhi",
        sentenceWithBlank = "守 (________)",
        targetHanzi = "守",
        targetPinyin = "shǒu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "n", "g", "t", "l", "m"),
        audioToSpeak = "守"
    ),

    Exercise(
        id = "u121_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 做人 一定 要 守 信用。",
        targetPinyin = "Wǒmen zuòrén yídìng yào shǒu xìnyòng.",
        targetTranslation = "Sebagai manusia kita harus menepati janji.",
        correctAnswer = "Sebagai manusia kita harus menepati janji.",
        audioToSpeak = "我们做人一定要守信用。",
        options = listOf(
            "Sebagai manusia kita harus menepati janji.",
            "Perusahaan membutuhkan talenta yang unggul.",
            "Danau ini adalah buatan manusia.",
            "Sekarang biaya tenaga manusia semakin tinggi."
        )
    ),

    Exercise(
        id = "u121_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "一 提起 旅游 她就 很 兴奋。",
        targetPinyin = "Yì tíqǐ lǚyóu tājiù hěn xīngfèn.",
        targetTranslation = "Begitu membicarakan wisata, dia langsung sangat bersemangat.",
        correctAnswer = "Begitu membicarakan wisata, dia langsung sangat bersemangat.",
        illustrationRes = 0,
        audioToSpeak = "一提起旅游她就很兴奋。",
        options = listOf(
            "Begitu membicarakan wisata, dia langsung sangat bersemangat.",
            "Dia memprakarsai kegiatan ini.",
            "Ayah sering menyebut-nyebut namamu.",
            "Sebagai manusia kita harus menepati janji."
        )
    ),

    Exercise(
        id = "u121_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebagai manusia kita harus menepati janji.",
        targetHanzi = "我们 做人 一定 要 守 信用。",
        targetPinyin = "Wǒmen zuòrén yídìng yào shǒu xìnyòng.",
        wordChips = listOf("我们:Wǒmen", "守:shǒu", "要:yào", "做人:zuòrén", "一定:yídìng", "信用。:xìnyòng."),
        correctAnswer = "我们,做人,一定,要,守,信用。",
        illustrationRes = 0,
        audioToSpeak = "我们做人一定要守信用。"
    ),

    Exercise(
        id = "u121_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu membicarakan wisata, dia langsung sangat bersemangat.",
        targetHanzi = "一 提起 旅游 她就 很 兴奋。",
        targetPinyin = "Yì tíqǐ lǚyóu tājiù hěn xīngfèn.",
        wordChips = listOf("提起:tíqǐ", "一:Yì", "很:hěn", "兴奋。:xīngfèn.", "旅游:lǚyóu", "她就:tājiù"),
        correctAnswer = "一,提起,旅游,她就,很,兴奋。",
        audioToSpeak = "一提起旅游她就很兴奋。"
    )
)
