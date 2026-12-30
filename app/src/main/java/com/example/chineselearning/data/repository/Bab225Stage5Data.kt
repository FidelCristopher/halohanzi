package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage5Part1Exercises = listOf(
    Exercise(
        id = "u225_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你挑礼物的眼光真好大家都很喜欢",
        targetPinyin = "Nǐ tiāo lǐwù de yǎnguāng zhēn hǎo dàjiā dōu hěn xǐhuan",
        targetTranslation = "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
        dialogueSpeakerText = "这部动画片的画面场景制作得十分精美",
        dialogueSpeakerPinyin = "Zhè bù dònghuàpiàn de huàmiàn chǎngjǐng zhìzuò de shífēn jīngměi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "你:Nǐ", "好:hǎo", "的:de", "眼光:yǎnguāng", "大家:dàjiā", "真:zhēn", "礼物:lǐwù", "挑:tiāo", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "你,挑,礼物,的,眼光,真,好,大家,都,很,喜欢",
        audioToSpeak = "你挑礼物的眼光真好大家都很喜欢"
    ),
    Exercise(
        id = "u225_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部动画片的画面场景制作得十分精美",
        targetPinyin = "Zhè bù dònghuàpiàn de huàmiàn chǎngjǐng zhìzuò de shífēn jīngměi",
        targetTranslation = "Adegan visual film animasi ini dibuat sangat indah.",
        dialogueSpeakerText = "你挑礼物的眼光真好大家都很喜欢",
        dialogueSpeakerPinyin = "Nǐ tiāo lǐwù de yǎnguāng zhēn hǎo dàjiā dōu hěn xǐhuan",
        dialogueBlankIsFirst = false,
        wordChips = listOf("画面:huàmiàn", "部:bù", "场景:chǎngjǐng", "制作:zhìzuò", "得:de", "的:de", "动画片:dònghuàpiàn", "这:Zhè", "精美:jīngměi", "十分:shífēn"),
        correctAnswer = "这,部,动画片,的,画面,场景,制作,得,十分,精美",
        audioToSpeak = "这部动画片的画面场景制作得十分精美"
    ),
    Exercise(
        id = "u225_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你挑礼物的眼光真好大家都很喜欢",
        targetPinyin = "Nǐ tiāo lǐwù de yǎnguāng zhēn hǎo dàjiā dōu hěn xǐhuan",
        targetTranslation = "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
        sentenceWithBlank = "____ 挑 礼物 的 眼光 真 好 大家 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "喜欢:xǐhuan", "都:dōu", "好:hǎo"),
        correctAnswer = "你,喜欢",
        audioToSpeak = "你挑礼物的眼光真好大家都很喜欢"
    ),
    Exercise(
        id = "u225_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部动画片的画面场景制作得十分精美",
        targetPinyin = "Zhè bù dònghuàpiàn de huàmiàn chǎngjǐng zhìzuò de shífēn jīngměi",
        targetTranslation = "Adegan visual film animasi ini dibuat sangat indah.",
        sentenceWithBlank = "____ 部 动画片 的 画面 场景 制作 得 十分 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "精美:jīngměi", "画面:huàmiàn", "部:bù"),
        correctAnswer = "这,精美",
        audioToSpeak = "这部动画片的画面场景制作得十分精美"
    ),
    Exercise(
        id = "u225_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼光",
        targetPinyin = "yǎnguāng",
        targetTranslation = "selera / visi / pandangan",
        correctAnswer = "selera / visi / pandangan",
        audioToSpeak = "眼光",
        pictureOptions = listOf(
            PictureOption("u225_s5_p1_opt1_1", "selera / visi / pandangan", "", R.drawable.art_sun_morning, true),
            PictureOption("u225_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u225_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u225_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u225_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场景",
        targetPinyin = "chǎngjǐng",
        targetTranslation = "adegan / latar suasana",
        correctAnswer = "adegan / latar suasana",
        audioToSpeak = "场景",
        pictureOptions = listOf(
            PictureOption("u225_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u225_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u225_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u225_s5_p1_opt2_1", "adegan / latar suasana", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u225_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细致",
        targetPinyin = "xìzhì",
        targetTranslation = "teliti / halus / detail",
        correctAnswer = "teliti / halus / detail",
        audioToSpeak = "细致",
        pictureOptions = listOf(
            PictureOption("u225_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u225_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u225_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u225_s5_p1_q3_pc1_opt4", "teliti / halus / detail", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u225_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s5_p1_m3_1", "眼光", "yǎnguāng", "selera / visi / pandangan"),
            MatchPairItem("u225_s5_p1_m3_2", "场景", "chǎngjǐng", "adegan / latar suasana"),
            MatchPairItem("u225_s5_p1_m3_3", "细致", "xìzhì", "teliti / halus / detail")
        )
    ),

    Exercise(
        id = "u225_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selera / visi / pandangan",
        sentenceWithBlank = "眼光 (________)",
        targetHanzi = "眼光",
        targetPinyin = "yǎnguāng",
        correctAnswer = "yanguang",
        keyboardKeys = listOf("y", "a", "n", "g", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "眼光"
    ),

    Exercise(
        id = "u225_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adegan / latar suasana",
        sentenceWithBlank = "场景 (________)",
        targetHanzi = "场景",
        targetPinyin = "chǎngjǐng",
        correctAnswer = "changjing",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "场景"
    ),

    Exercise(
        id = "u225_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 挑 礼物 的 眼光 真 好 大家 都 很 喜欢",
        targetPinyin = "Nǐ tiāo lǐwù de yǎnguāng zhēn hǎo dàjiā dōu hěn xǐhuan",
        targetTranslation = "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
        correctAnswer = "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
        audioToSpeak = "你挑礼物的眼光真好大家都很喜欢",
        options = listOf(
            "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
            "Akhir pekan saya suka pulang ke desa menghirup udara segar.",
            "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
            "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya."
        )
    ),

    Exercise(
        id = "u225_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 部 动画片 的 画面 场景 制作 得 十分 精美",
        targetPinyin = "Zhè bù dònghuàpiàn de huàmiàn chǎngjǐng zhìzuò de shífēn jīngměi",
        targetTranslation = "Adegan visual film animasi ini dibuat sangat indah.",
        correctAnswer = "Adegan visual film animasi ini dibuat sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这部动画片的画面场景制作得十分精美",
        options = listOf(
            "Adegan visual film animasi ini dibuat sangat indah.",
            "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.",
            "Melihat masalah harus menggunakan visi jangka panjang.",
            "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar."
        )
    ),

    Exercise(
        id = "u225_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seleramu memilih hadiah sangat bagus, semua orang menyukainya.",
        targetHanzi = "你 挑 礼物 的 眼光 真 好 大家 都 很 喜欢",
        targetPinyin = "Nǐ tiāo lǐwù de yǎnguāng zhēn hǎo dàjiā dōu hěn xǐhuan",
        wordChips = listOf("都:dōu", "你:Nǐ", "好:hǎo", "的:de", "眼光:yǎnguāng", "大家:dàjiā", "真:zhēn", "礼物:lǐwù", "挑:tiāo", "很:hěn", "喜欢:xǐhuan"),
        correctAnswer = "你,挑,礼物,的,眼光,真,好,大家,都,很,喜欢",
        illustrationRes = 0,
        audioToSpeak = "你挑礼物的眼光真好大家都很喜欢"
    ),

    Exercise(
        id = "u225_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adegan visual film animasi ini dibuat sangat indah.",
        targetHanzi = "这 部 动画片 的 画面 场景 制作 得 十分 精美",
        targetPinyin = "Zhè bù dònghuàpiàn de huàmiàn chǎngjǐng zhìzuò de shífēn jīngměi",
        wordChips = listOf("画面:huàmiàn", "部:bù", "场景:chǎngjǐng", "制作:zhìzuò", "得:de", "的:de", "动画片:dònghuàpiàn", "这:Zhè", "精美:jīngměi", "十分:shífēn"),
        correctAnswer = "这,部,动画片,的,画面,场景,制作,得,十分,精美",
        audioToSpeak = "这部动画片的画面场景制作得十分精美"
    )
)

val bab225Stage5Part2Exercises = listOf(
    Exercise(
        id = "u225_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场景",
        targetPinyin = "chǎngjǐng",
        targetTranslation = "adegan / latar suasana",
        correctAnswer = "adegan / latar suasana",
        audioToSpeak = "场景",
        pictureOptions = listOf(
            PictureOption("u225_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u225_s5_p2_opt1_1", "adegan / latar suasana", "", R.drawable.art_digi_camera, true),
            PictureOption("u225_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u225_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细致",
        targetPinyin = "xìzhì",
        targetTranslation = "teliti / halus / detail",
        correctAnswer = "teliti / halus / detail",
        audioToSpeak = "细致",
        pictureOptions = listOf(
            PictureOption("u225_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u225_s5_p2_opt2_1", "teliti / halus / detail", "", R.drawable.art_hobby_painting, true),
            PictureOption("u225_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u225_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u225_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "眼光",
        targetPinyin = "yǎnguāng",
        targetTranslation = "selera / visi / pandangan",
        correctAnswer = "selera / visi / pandangan",
        audioToSpeak = "眼光",
        pictureOptions = listOf(
            PictureOption("u225_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u225_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u225_s5_p2_q3_pc1_opt2", "selera / visi / pandangan", "", R.drawable.art_sun_morning, true),
            PictureOption("u225_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u225_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s5_p2_m3_1", "眼光", "yǎnguāng", "selera / visi / pandangan"),
            MatchPairItem("u225_s5_p2_m3_2", "场景", "chǎngjǐng", "adegan / latar suasana"),
            MatchPairItem("u225_s5_p2_m3_3", "细致", "xìzhì", "teliti / halus / detail")
        )
    ),

    Exercise(
        id = "u225_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adegan / latar suasana",
        sentenceWithBlank = "场景 (________)",
        targetHanzi = "场景",
        targetPinyin = "chǎngjǐng",
        correctAnswer = "changjing",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "j", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "场景"
    ),

    Exercise(
        id = "u225_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teliti / halus / detail",
        sentenceWithBlank = "细致 (________)",
        targetHanzi = "细致",
        targetPinyin = "xìzhì",
        correctAnswer = "xizhi",
        keyboardKeys = listOf("x", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "细致"
    ),

    Exercise(
        id = "u225_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 做 财务 工作 非常 细致 从来 没 出过 错",
        targetPinyin = "Tā zuò cáiwù gōngzuò fēicháng xìzhì cónglái méi chūguò cuò",
        targetTranslation = "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.",
        correctAnswer = "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.",
        audioToSpeak = "她做财务工作非常细致从来没出过错",
        options = listOf(
            "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.",
            "Cahaya bulan yang lembut menyinari permukaan danau yang tenang.",
            "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
            "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat."
        )
    ),

    Exercise(
        id = "u225_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 问题 要 用 长远 的 眼光",
        targetPinyin = "Kàn wèntí yào yòng chángyuǎn de yǎnguāng",
        targetTranslation = "Melihat masalah harus menggunakan visi jangka panjang.",
        correctAnswer = "Melihat masalah harus menggunakan visi jangka panjang.",
        illustrationRes = 0,
        audioToSpeak = "看问题要用长远的眼光",
        options = listOf(
            "Melihat masalah harus menggunakan visi jangka panjang.",
            "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.",
            "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
            "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat."
        )
    ),

    Exercise(
        id = "u225_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bekerja di keuangan sangat teliti, tidak pernah membuat kesalahan.",
        targetHanzi = "她 做 财务 工作 非常 细致 从来 没 出过 错",
        targetPinyin = "Tā zuò cáiwù gōngzuò fēicháng xìzhì cónglái méi chūguò cuò",
        wordChips = listOf("她:Tā", "做:zuò", "工作:gōngzuò", "细致:xìzhì", "财务:cáiwù", "出过:chūguò", "没:méi", "非常:fēicháng", "从来:cónglái", "错:cuò"),
        correctAnswer = "她,做,财务,工作,非常,细致,从来,没,出过,错",
        illustrationRes = 0,
        audioToSpeak = "她做财务工作非常细致从来没出过错"
    ),

    Exercise(
        id = "u225_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat masalah harus menggunakan visi jangka panjang.",
        targetHanzi = "看 问题 要 用 长远 的 眼光",
        targetPinyin = "Kàn wèntí yào yòng chángyuǎn de yǎnguāng",
        wordChips = listOf("的:de", "用:yòng", "问题:wèntí", "长远:chángyuǎn", "眼光:yǎnguāng", "看:Kàn", "要:yào"),
        correctAnswer = "看,问题,要,用,长远,的,眼光",
        audioToSpeak = "看问题要用长远的眼光"
    )
)
