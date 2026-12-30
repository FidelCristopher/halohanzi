package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage3Part1Exercises = listOf(
    Exercise(
        id = "u111_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很爱老婆。",
        targetPinyin = "Tā hěn ài lǎopo.",
        targetTranslation = "Dia sangat mencintai istrinya.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爱:ài", "老婆。:lǎopo.", "他:Tā", "很:hěn"),
        correctAnswer = "他,很,爱,老婆。",
        audioToSpeak = "他很爱老婆。"
    ),
    Exercise(
        id = "u111_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "亲爱的妈妈，谢谢你！",
        targetPinyin = "Qīn’ài de māma, xièxie nǐ!",
        targetTranslation = "Ibu tersayang, terima kasih!",
        dialogueSpeakerText = "这是给你的，请收下。",
        dialogueSpeakerPinyin = "Zhè shì gěi nǐ de, qǐng shōuxià.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你！:nǐ!", "妈妈，:māma,", "谢谢:xièxie", "的:de", "亲爱:Qīn’ài"),
        correctAnswer = "亲爱,的,妈妈，,谢谢,你！",
        audioToSpeak = "亲爱的妈妈，谢谢你！"
    ),
    Exercise(
        id = "u111_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很爱老婆。",
        targetPinyin = "Tā hěn ài lǎopo.",
        targetTranslation = "Dia sangat mencintai istrinya.",
        sentenceWithBlank = "____ 很 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "老婆。:lǎopo.", "爱:ài", "很:hěn"),
        correctAnswer = "他,老婆。",
        audioToSpeak = "他很爱老婆。"
    ),
    Exercise(
        id = "u111_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "亲爱的妈妈，谢谢你！",
        targetPinyin = "Qīn’ài de māma, xièxie nǐ!",
        targetTranslation = "Ibu tersayang, terima kasih!",
        sentenceWithBlank = "____ 的 妈妈， 谢谢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("亲爱:Qīn’ài", "你！:nǐ!", "妈妈，:māma,", "谢谢:xièxie"),
        correctAnswer = "亲爱,你！",
        audioToSpeak = "亲爱的妈妈，谢谢你！"
    ),
    Exercise(
        id = "u111_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老婆",
        targetPinyin = "lǎopo",
        targetTranslation = "Istri",
        correctAnswer = "Istri",
        audioToSpeak = "老婆",
        pictureOptions = listOf(
            PictureOption("u111_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u111_s3_p1_opt1_1", "Istri", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u111_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u111_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲爱",
        targetPinyin = "qīn’ài",
        targetTranslation = "Tersayang / terkasih",
        correctAnswer = "Tersayang / terkasih",
        audioToSpeak = "亲爱",
        pictureOptions = listOf(
            PictureOption("u111_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u111_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u111_s3_p1_opt2_1", "Tersayang / terkasih", "", R.drawable.art_rel_care, true),
            PictureOption("u111_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u111_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲情",
        targetPinyin = "qīnqíng",
        targetTranslation = "Kasih sayang keluarga",
        correctAnswer = "Kasih sayang keluarga",
        audioToSpeak = "亲情",
        pictureOptions = listOf(
            PictureOption("u111_s3_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u111_s3_p1_q3_pc1_opt3", "Kasih sayang keluarga", "", R.drawable.art_rel_care, true),
            PictureOption("u111_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s3_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u111_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s3_p1_m3_1", "老婆", "lǎopo", "Istri"),
            MatchPairItem("u111_s3_p1_m3_2", "亲爱", "qīn’ài", "Tersayang / terkasih"),
            MatchPairItem("u111_s3_p1_m3_3", "亲情", "qīnqíng", "Kasih sayang keluarga")
        )
    ),

    Exercise(
        id = "u111_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Istri",
        sentenceWithBlank = "老婆 (________)",
        targetHanzi = "老婆",
        targetPinyin = "lǎopo",
        correctAnswer = "laopo",
        keyboardKeys = listOf("l", "a", "o", "p", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "老婆"
    ),

    Exercise(
        id = "u111_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersayang / terkasih",
        sentenceWithBlank = "亲爱 (________)",
        targetHanzi = "亲爱",
        targetPinyin = "qīn’ài",
        correctAnswer = "qinai",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "亲爱"
    ),

    Exercise(
        id = "u111_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 爱 老婆。",
        targetPinyin = "Tā hěn ài lǎopo.",
        targetTranslation = "Dia sangat mencintai istrinya.",
        correctAnswer = "Dia sangat mencintai istrinya.",
        audioToSpeak = "他很爱老婆。",
        options = listOf(
            "Dia sangat mencintai istrinya.",
            "Pasangan suami istri itu memutuskan bercerai tahun lalu.",
            "Ibu tersayang, terima kasih!",
            "Kasih sayang keluarga adalah yang paling hangat di dunia."
        )
    ),

    Exercise(
        id = "u111_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "亲爱 的 妈妈， 谢谢 你！",
        targetPinyin = "Qīn’ài de māma, xièxie nǐ!",
        targetTranslation = "Ibu tersayang, terima kasih!",
        correctAnswer = "Ibu tersayang, terima kasih!",
        illustrationRes = 0,
        audioToSpeak = "亲爱的妈妈，谢谢你！",
        options = listOf(
            "Ibu tersayang, terima kasih!",
            "Orang tua sangat menyayangi putra-putrinya.",
            "Anak-anak harus merawat orang tua.",
            "Putra-putri nenek bekerja di kota besar."
        )
    ),

    Exercise(
        id = "u111_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat mencintai istrinya.",
        targetHanzi = "他 很 爱 老婆。",
        targetPinyin = "Tā hěn ài lǎopo.",
        wordChips = listOf("爱:ài", "老婆。:lǎopo.", "他:Tā", "很:hěn"),
        correctAnswer = "他,很,爱,老婆。",
        illustrationRes = 0,
        audioToSpeak = "他很爱老婆。"
    ),

    Exercise(
        id = "u111_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu tersayang, terima kasih!",
        targetHanzi = "亲爱 的 妈妈， 谢谢 你！",
        targetPinyin = "Qīn’ài de māma, xièxie nǐ!",
        wordChips = listOf("你！:nǐ!", "妈妈，:māma,", "谢谢:xièxie", "的:de", "亲爱:Qīn’ài"),
        correctAnswer = "亲爱,的,妈妈，,谢谢,你！",
        audioToSpeak = "亲爱的妈妈，谢谢你！"
    )
)

val bab111Stage3Part2Exercises = listOf(
    Exercise(
        id = "u111_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲爱",
        targetPinyin = "qīn’ài",
        targetTranslation = "Tersayang / terkasih",
        correctAnswer = "Tersayang / terkasih",
        audioToSpeak = "亲爱",
        pictureOptions = listOf(
            PictureOption("u111_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u111_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u111_s3_p2_opt1_1", "Tersayang / terkasih", "", R.drawable.art_rel_care, true),
            PictureOption("u111_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u111_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲情",
        targetPinyin = "qīnqíng",
        targetTranslation = "Kasih sayang keluarga",
        correctAnswer = "Kasih sayang keluarga",
        audioToSpeak = "亲情",
        pictureOptions = listOf(
            PictureOption("u111_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u111_s3_p2_opt2_1", "Kasih sayang keluarga", "", R.drawable.art_rel_care, true),
            PictureOption("u111_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u111_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老婆",
        targetPinyin = "lǎopo",
        targetTranslation = "Istri",
        correctAnswer = "Istri",
        audioToSpeak = "老婆",
        pictureOptions = listOf(
            PictureOption("u111_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s3_p2_q3_pc1_opt4", "Istri", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u111_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u111_s3_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u111_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s3_p2_m3_1", "老婆", "lǎopo", "Istri"),
            MatchPairItem("u111_s3_p2_m3_2", "亲爱", "qīn’ài", "Tersayang / terkasih"),
            MatchPairItem("u111_s3_p2_m3_3", "亲情", "qīnqíng", "Kasih sayang keluarga")
        )
    ),

    Exercise(
        id = "u111_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersayang / terkasih",
        sentenceWithBlank = "亲爱 (________)",
        targetHanzi = "亲爱",
        targetPinyin = "qīn’ài",
        correctAnswer = "qinai",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "亲爱"
    ),

    Exercise(
        id = "u111_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kasih sayang keluarga",
        sentenceWithBlank = "亲情 (________)",
        targetHanzi = "亲情",
        targetPinyin = "qīnqíng",
        correctAnswer = "qinqing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "亲情"
    ),

    Exercise(
        id = "u111_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "亲情 是 世界上 最 温暖 的。",
        targetPinyin = "Qīnqíng shì shìjièshàng zuì wēnnuǎn de.",
        targetTranslation = "Kasih sayang keluarga adalah yang paling hangat di dunia.",
        correctAnswer = "Kasih sayang keluarga adalah yang paling hangat di dunia.",
        audioToSpeak = "亲情是世界上最温暖的。",
        options = listOf(
            "Kasih sayang keluarga adalah yang paling hangat di dunia.",
            "Dia sangat mencintai istrinya.",
            "Ibu tersayang, terima kasih!",
            "Sepulang kerja dia membelikan istrinya bunga."
        )
    ),

    Exercise(
        id = "u111_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下班 后 他 给 老婆 买花。",
        targetPinyin = "Xiàbān hòu tā gěi lǎopo mǎihuā.",
        targetTranslation = "Sepulang kerja dia membelikan istrinya bunga.",
        correctAnswer = "Sepulang kerja dia membelikan istrinya bunga.",
        illustrationRes = 0,
        audioToSpeak = "下班后他给老婆买花。",
        options = listOf(
            "Sepulang kerja dia membelikan istrinya bunga.",
            "Anak-anak harus merawat orang tua.",
            "Putra-putri nenek bekerja di kota besar.",
            "Setiap orang tua berharap anak-anaknya bahagia."
        )
    ),

    Exercise(
        id = "u111_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kasih sayang keluarga adalah yang paling hangat di dunia.",
        targetHanzi = "亲情 是 世界上 最 温暖 的。",
        targetPinyin = "Qīnqíng shì shìjièshàng zuì wēnnuǎn de.",
        wordChips = listOf("最:zuì", "是:shì", "温暖:wēnnuǎn", "世界上:shìjièshàng", "的。:de.", "亲情:Qīnqíng"),
        correctAnswer = "亲情,是,世界上,最,温暖,的。",
        illustrationRes = 0,
        audioToSpeak = "亲情是世界上最温暖的。"
    ),

    Exercise(
        id = "u111_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepulang kerja dia membelikan istrinya bunga.",
        targetHanzi = "下班 后 他 给 老婆 买花。",
        targetPinyin = "Xiàbān hòu tā gěi lǎopo mǎihuā.",
        wordChips = listOf("后:hòu", "给:gěi", "老婆:lǎopo", "他:tā", "买花。:mǎihuā.", "下班:Xiàbān"),
        correctAnswer = "下班,后,他,给,老婆,买花。",
        audioToSpeak = "下班后他给老婆买花。"
    )
)
