package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage3Part1Exercises = listOf(
    Exercise(
        id = "u215_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "昆明四季如春气候非常适宜居住",
        targetPinyin = "Kūnmíng sìjì rú chūn qìhòu fēicháng shìyí jūzhù",
        targetTranslation = "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
        dialogueSpeakerText = "针对这些问题我们采取了相应的措施",
        dialogueSpeakerPinyin = "Zhēnduì zhèxiē wèntí wǒmen cǎiqǔ le xiāngyìng de cuòshī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("居住:jūzhù", "如:rú", "四季:sìjì", "适宜:shìyí", "昆明:Kūnmíng", "非常:fēicháng", "气候:qìhòu", "春:chūn"),
        correctAnswer = "昆明,四季,如,春,气候,非常,适宜,居住",
        audioToSpeak = "昆明四季如春气候非常适宜居住"
    ),
    Exercise(
        id = "u215_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "针对这些问题我们采取了相应的措施",
        targetPinyin = "Zhēnduì zhèxiē wèntí wǒmen cǎiqǔ le xiāngyìng de cuòshī",
        targetTranslation = "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
        dialogueSpeakerText = "昆明四季如春气候非常适宜居住",
        dialogueSpeakerPinyin = "Kūnmíng sìjì rú chūn qìhòu fēicháng shìyí jūzhù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("措施:cuòshī", "的:de", "针对:Zhēnduì", "相应:xiāngyìng", "采取:cǎiqǔ", "了:le", "我们:wǒmen", "这些:zhèxiē", "问题:wèntí"),
        correctAnswer = "针对,这些,问题,我们,采取,了,相应,的,措施",
        audioToSpeak = "针对这些问题我们采取了相应的措施"
    ),
    Exercise(
        id = "u215_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "昆明四季如春气候非常适宜居住",
        targetPinyin = "Kūnmíng sìjì rú chūn qìhòu fēicháng shìyí jūzhù",
        targetTranslation = "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
        sentenceWithBlank = "____ 四季 如 春 气候 非常 适宜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("昆明:Kūnmíng", "居住:jūzhù", "如:rú", "四季:sìjì"),
        correctAnswer = "昆明,居住",
        audioToSpeak = "昆明四季如春气候非常适宜居住"
    ),
    Exercise(
        id = "u215_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "针对这些问题我们采取了相应的措施",
        targetPinyin = "Zhēnduì zhèxiē wèntí wǒmen cǎiqǔ le xiāngyìng de cuòshī",
        targetTranslation = "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
        sentenceWithBlank = "____ 这些 问题 我们 采取 了 相应 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("针对:Zhēnduì", "措施:cuòshī", "的:de", "相应:xiāngyìng"),
        correctAnswer = "针对,措施",
        audioToSpeak = "针对这些问题我们采取了相应的措施"
    ),
    Exercise(
        id = "u215_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适宜",
        targetPinyin = "shìyí",
        targetTranslation = "cocok / sesuai",
        correctAnswer = "cocok / sesuai",
        audioToSpeak = "适宜",
        pictureOptions = listOf(
            PictureOption("u215_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u215_s3_p1_opt1_1", "cocok / sesuai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u215_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u215_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u215_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相应",
        targetPinyin = "xiāngyìng",
        targetTranslation = "yang sesuai / terkait",
        correctAnswer = "yang sesuai / terkait",
        audioToSpeak = "相应",
        pictureOptions = listOf(
            PictureOption("u215_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u215_s3_p1_opt2_1", "yang sesuai / terkait", "", R.drawable.art_digi_camera, true),
            PictureOption("u215_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u215_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u215_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团结",
        targetPinyin = "tuánjié",
        targetTranslation = "bersatu / kompak",
        correctAnswer = "bersatu / kompak",
        audioToSpeak = "团结",
        pictureOptions = listOf(
            PictureOption("u215_s3_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s3_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u215_s3_p1_q3_pc1_opt1", "bersatu / kompak", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u215_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s3_p1_m3_1", "适宜", "shìyí", "cocok / sesuai"),
            MatchPairItem("u215_s3_p1_m3_2", "相应", "xiāngyìng", "yang sesuai / terkait"),
            MatchPairItem("u215_s3_p1_m3_3", "团结", "tuánjié", "bersatu / kompak")
        )
    ),

    Exercise(
        id = "u215_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cocok / sesuai",
        sentenceWithBlank = "适宜 (________)",
        targetHanzi = "适宜",
        targetPinyin = "shìyí",
        correctAnswer = "shiyi",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "适宜"
    ),

    Exercise(
        id = "u215_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang sesuai / terkait",
        sentenceWithBlank = "相应 (________)",
        targetHanzi = "相应",
        targetPinyin = "xiāngyìng",
        correctAnswer = "xiangying",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "y", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相应"
    ),

    Exercise(
        id = "u215_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昆明 四季 如 春 气候 非常 适宜 居住",
        targetPinyin = "Kūnmíng sìjì rú chūn qìhòu fēicháng shìyí jūzhù",
        targetTranslation = "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
        correctAnswer = "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
        audioToSpeak = "昆明四季如春气候非常适宜居住",
        options = listOf(
            "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
            "Rutin berenang membuat tubuhnya semakin kuat.",
            "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
            "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi."
        )
    ),

    Exercise(
        id = "u215_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "针对 这些 问题 我们 采取 了 相应 的 措施",
        targetPinyin = "Zhēnduì zhèxiē wèntí wǒmen cǎiqǔ le xiāngyìng de cuòshī",
        targetTranslation = "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
        correctAnswer = "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
        illustrationRes = 0,
        audioToSpeak = "针对这些问题我们采取了相应的措施",
        options = listOf(
            "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
            "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
            "Film populer ini diadaptasi dari novel berjudul sama.",
            "Penutup artikel ini ditulis sangat kuat."
        )
    ),

    Exercise(
        id = "u215_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
        targetHanzi = "昆明 四季 如 春 气候 非常 适宜 居住",
        targetPinyin = "Kūnmíng sìjì rú chūn qìhòu fēicháng shìyí jūzhù",
        wordChips = listOf("居住:jūzhù", "如:rú", "四季:sìjì", "适宜:shìyí", "昆明:Kūnmíng", "非常:fēicháng", "气候:qìhòu", "春:chūn"),
        correctAnswer = "昆明,四季,如,春,气候,非常,适宜,居住",
        illustrationRes = 0,
        audioToSpeak = "昆明四季如春气候非常适宜居住"
    ),

    Exercise(
        id = "u215_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
        targetHanzi = "针对 这些 问题 我们 采取 了 相应 的 措施",
        targetPinyin = "Zhēnduì zhèxiē wèntí wǒmen cǎiqǔ le xiāngyìng de cuòshī",
        wordChips = listOf("措施:cuòshī", "的:de", "针对:Zhēnduì", "相应:xiāngyìng", "采取:cǎiqǔ", "了:le", "我们:wǒmen", "这些:zhèxiē", "问题:wèntí"),
        correctAnswer = "针对,这些,问题,我们,采取,了,相应,的,措施",
        audioToSpeak = "针对这些问题我们采取了相应的措施"
    )
)

val bab215Stage3Part2Exercises = listOf(
    Exercise(
        id = "u215_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相应",
        targetPinyin = "xiāngyìng",
        targetTranslation = "yang sesuai / terkait",
        correctAnswer = "yang sesuai / terkait",
        audioToSpeak = "相应",
        pictureOptions = listOf(
            PictureOption("u215_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u215_s3_p2_opt1_1", "yang sesuai / terkait", "", R.drawable.art_digi_camera, true),
            PictureOption("u215_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u215_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u215_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团结",
        targetPinyin = "tuánjié",
        targetTranslation = "bersatu / kompak",
        correctAnswer = "bersatu / kompak",
        audioToSpeak = "团结",
        pictureOptions = listOf(
            PictureOption("u215_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u215_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u215_s3_p2_opt2_1", "bersatu / kompak", "", R.drawable.art_two_friends, true),
            PictureOption("u215_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u215_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适宜",
        targetPinyin = "shìyí",
        targetTranslation = "cocok / sesuai",
        correctAnswer = "cocok / sesuai",
        audioToSpeak = "适宜",
        pictureOptions = listOf(
            PictureOption("u215_s3_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u215_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u215_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u215_s3_p2_q3_pc1_opt4", "cocok / sesuai", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u215_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s3_p2_m3_1", "适宜", "shìyí", "cocok / sesuai"),
            MatchPairItem("u215_s3_p2_m3_2", "相应", "xiāngyìng", "yang sesuai / terkait"),
            MatchPairItem("u215_s3_p2_m3_3", "团结", "tuánjié", "bersatu / kompak")
        )
    ),

    Exercise(
        id = "u215_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang sesuai / terkait",
        sentenceWithBlank = "相应 (________)",
        targetHanzi = "相应",
        targetPinyin = "xiāngyìng",
        correctAnswer = "xiangying",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "y", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相应"
    ),

    Exercise(
        id = "u215_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersatu / kompak",
        sentenceWithBlank = "团结 (________)",
        targetHanzi = "团结",
        targetPinyin = "tuánjié",
        correctAnswer = "tuanjie",
        keyboardKeys = listOf("t", "u", "a", "n", "j", "i", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "团结"
    ),

    Exercise(
        id = "u215_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 大家 团结 一心 没有 克服 不了 的 困难",
        targetPinyin = "Zhǐyào dàjiā tuánjié yìxīn méiyǒu kèfú bùliǎo de kùnnan",
        targetTranslation = "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
        correctAnswer = "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
        audioToSpeak = "只要大家团结一心没有克服不了的困难",
        options = listOf(
            "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
            "Kunming empat musim seperti semi, iklimnya sangat cocok dihuni.",
            "Menghadapi masalah ini kami mengambil langkah yang sesuai.",
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar."
        )
    ),

    Exercise(
        id = "u215_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 天气 凉爽 非常 适宜 户外 徒步",
        targetPinyin = "Jīntiān tiānqì liángshuǎng fēicháng shìyí hùwài túbù",
        targetTranslation = "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
        correctAnswer = "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
        illustrationRes = 0,
        audioToSpeak = "今天天气凉爽非常适宜户外徒步",
        options = listOf(
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
            "Film populer ini diadaptasi dari novel berjudul sama.",
            "Penutup artikel ini ditulis sangat kuat.",
            "Kelahiran kehidupan baru membawa sukacita tak terhingga bagi keluarga."
        )
    ),

    Exercise(
        id = "u215_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asal semua bersatu padu tidak ada kesulitan yang tak bisa diatasi.",
        targetHanzi = "只要 大家 团结 一心 没有 克服 不了 的 困难",
        targetPinyin = "Zhǐyào dàjiā tuánjié yìxīn méiyǒu kèfú bùliǎo de kùnnan",
        wordChips = listOf("团结:tuánjié", "克服:kèfú", "一心:yìxīn", "的:de", "大家:dàjiā", "困难:kùnnan", "不了:bùliǎo", "没有:méiyǒu", "只要:Zhǐyào"),
        correctAnswer = "只要,大家,团结,一心,没有,克服,不了,的,困难",
        illustrationRes = 0,
        audioToSpeak = "只要大家团结一心没有克服不了的困难"
    ),

    Exercise(
        id = "u215_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
        targetHanzi = "今天 天气 凉爽 非常 适宜 户外 徒步",
        targetPinyin = "Jīntiān tiānqì liángshuǎng fēicháng shìyí hùwài túbù",
        wordChips = listOf("户外:hùwài", "今天:Jīntiān", "天气:tiānqì", "非常:fēicháng", "凉爽:liángshuǎng", "徒步:túbù", "适宜:shìyí"),
        correctAnswer = "今天,天气,凉爽,非常,适宜,户外,徒步",
        audioToSpeak = "今天天气凉爽非常适宜户外徒步"
    )
)
