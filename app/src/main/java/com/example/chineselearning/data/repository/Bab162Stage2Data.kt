package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage2Part1Exercises = listOf(
    Exercise(
        id = "u162_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请在这里签字。",
        targetPinyin = "Qǐng zài zhèlǐ qiānzì.",
        targetTranslation = "Silakan tanda tangan di sini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:zhèlǐ", "签字。:qiānzì.", "在:zài", "请:Qǐng"),
        correctAnswer = "请,在,这里,签字。",
        audioToSpeak = "请在这里签字。"
    ),
    Exercise(
        id = "u162_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们签了合同。",
        targetPinyin = "Wǒmen qiān le hétóng.",
        targetTranslation = "Kami sudah menandatangani kontrak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "我们:Wǒmen", "签:qiān", "合同。:hétóng."),
        correctAnswer = "我们,签,了,合同。",
        audioToSpeak = "我们签了合同。"
    ),
    Exercise(
        id = "u162_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请在这里签字。",
        targetPinyin = "Qǐng zài zhèlǐ qiānzì.",
        targetTranslation = "Silakan tanda tangan di sini.",
        sentenceWithBlank = "____ 在 这里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "签字。:qiānzì.", "这里:zhèlǐ", "在:zài"),
        correctAnswer = "请,签字。",
        audioToSpeak = "请在这里签字。"
    ),
    Exercise(
        id = "u162_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们签了合同。",
        targetPinyin = "Wǒmen qiān le hétóng.",
        targetTranslation = "Kami sudah menandatangani kontrak.",
        sentenceWithBlank = "____ 签 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "合同。:hétóng.", "了:le", "签:qiān"),
        correctAnswer = "我们,合同。",
        audioToSpeak = "我们签了合同。"
    ),
    Exercise(
        id = "u162_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签",
        targetPinyin = "qiān",
        targetTranslation = "Menandatangani",
        correctAnswer = "Menandatangani",
        audioToSpeak = "签",
        pictureOptions = listOf(
            PictureOption("u162_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u162_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s2_p1_opt1_1", "Menandatangani", "", R.drawable.art_digi_internet, true),
            PictureOption("u162_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u162_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签订",
        targetPinyin = "qiāndìng",
        targetTranslation = "Meneken kontrak",
        correctAnswer = "Meneken kontrak",
        audioToSpeak = "签订",
        pictureOptions = listOf(
            PictureOption("u162_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u162_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s2_p1_opt2_1", "Meneken kontrak", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u162_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签字",
        targetPinyin = "qiānzì",
        targetTranslation = "Membubuhkan tanda tangan",
        correctAnswer = "Membubuhkan tanda tangan",
        audioToSpeak = "签字",
        pictureOptions = listOf(
            PictureOption("u162_s2_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u162_s2_p1_q3_pc1_opt4", "Membubuhkan tanda tangan", "", R.drawable.art_fam_home, true),
            PictureOption("u162_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u162_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u162_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s2_p1_m3_1", "签", "qiān", "Menandatangani"),
            MatchPairItem("u162_s2_p1_m3_2", "签订", "qiāndìng", "Meneken kontrak"),
            MatchPairItem("u162_s2_p1_m3_3", "签字", "qiānzì", "Membubuhkan tanda tangan")
        )
    ),

    Exercise(
        id = "u162_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menandatangani",
        sentenceWithBlank = "签 (________)",
        targetHanzi = "签",
        targetPinyin = "qiān",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "签"
    ),

    Exercise(
        id = "u162_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meneken kontrak",
        sentenceWithBlank = "签订 (________)",
        targetHanzi = "签订",
        targetPinyin = "qiāndìng",
        correctAnswer = "qianding",
        keyboardKeys = listOf("q", "i", "a", "n", "d", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "签订"
    ),

    Exercise(
        id = "u162_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 这里 签字。",
        targetPinyin = "Qǐng zài zhèlǐ qiānzì.",
        targetTranslation = "Silakan tanda tangan di sini.",
        correctAnswer = "Silakan tanda tangan di sini.",
        audioToSpeak = "请在这里签字。",
        options = listOf(
            "Silakan tanda tangan di sini.",
            "Kedua pihak resmi meneken kontrak besok.",
            "Setelah selesai membaca baru tanda tangan.",
            "Saya sudah membuat janji dokter sebelumnya."
        )
    ),

    Exercise(
        id = "u162_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 签 了 合同。",
        targetPinyin = "Wǒmen qiān le hétóng.",
        targetTranslation = "Kami sudah menandatangani kontrak.",
        correctAnswer = "Kami sudah menandatangani kontrak.",
        illustrationRes = 0,
        audioToSpeak = "我们签了合同。",
        options = listOf(
            "Kami sudah menandatangani kontrak.",
            "Dia adalah rekan baik saya.",
            "Tolong beri saya tanda tangan!",
            "Pergi ke museum itu perlu reservasi terlebih dahulu."
        )
    ),

    Exercise(
        id = "u162_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan tanda tangan di sini.",
        targetHanzi = "请 在 这里 签字。",
        targetPinyin = "Qǐng zài zhèlǐ qiānzì.",
        wordChips = listOf("这里:zhèlǐ", "签字。:qiānzì.", "在:zài", "请:Qǐng"),
        correctAnswer = "请,在,这里,签字。",
        illustrationRes = 0,
        audioToSpeak = "请在这里签字。"
    ),

    Exercise(
        id = "u162_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sudah menandatangani kontrak.",
        targetHanzi = "我们 签 了 合同。",
        targetPinyin = "Wǒmen qiān le hétóng.",
        wordChips = listOf("了:le", "我们:Wǒmen", "签:qiān", "合同。:hétóng."),
        correctAnswer = "我们,签,了,合同。",
        audioToSpeak = "我们签了合同。"
    )
)

val bab162Stage2Part2Exercises = listOf(
    Exercise(
        id = "u162_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签订",
        targetPinyin = "qiāndìng",
        targetTranslation = "Meneken kontrak",
        correctAnswer = "Meneken kontrak",
        audioToSpeak = "签订",
        pictureOptions = listOf(
            PictureOption("u162_s2_p2_opt1_1", "Meneken kontrak", "", R.drawable.art_med_healthy, true),
            PictureOption("u162_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u162_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u162_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签字",
        targetPinyin = "qiānzì",
        targetTranslation = "Membubuhkan tanda tangan",
        correctAnswer = "Membubuhkan tanda tangan",
        audioToSpeak = "签字",
        pictureOptions = listOf(
            PictureOption("u162_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u162_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u162_s2_p2_opt2_1", "Membubuhkan tanda tangan", "", R.drawable.art_fam_home, true),
            PictureOption("u162_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u162_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签",
        targetPinyin = "qiān",
        targetTranslation = "Menandatangani",
        correctAnswer = "Menandatangani",
        audioToSpeak = "签",
        pictureOptions = listOf(
            PictureOption("u162_s2_p2_q3_pc1_opt4", "Menandatangani", "", R.drawable.art_digi_internet, true),
            PictureOption("u162_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s2_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u162_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u162_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s2_p2_m3_1", "签", "qiān", "Menandatangani"),
            MatchPairItem("u162_s2_p2_m3_2", "签订", "qiāndìng", "Meneken kontrak"),
            MatchPairItem("u162_s2_p2_m3_3", "签字", "qiānzì", "Membubuhkan tanda tangan")
        )
    ),

    Exercise(
        id = "u162_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meneken kontrak",
        sentenceWithBlank = "签订 (________)",
        targetHanzi = "签订",
        targetPinyin = "qiāndìng",
        correctAnswer = "qianding",
        keyboardKeys = listOf("q", "i", "a", "n", "d", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "签订"
    ),

    Exercise(
        id = "u162_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membubuhkan tanda tangan",
        sentenceWithBlank = "签字 (________)",
        targetHanzi = "签字",
        targetPinyin = "qiānzì",
        correctAnswer = "qianzi",
        keyboardKeys = listOf("q", "i", "a", "n", "z", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "签字"
    ),

    Exercise(
        id = "u162_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "双方 明天 正式 签订 合同。",
        targetPinyin = "Shuāngfāng míngtiān zhèngshì qiāndìng hétóng.",
        targetTranslation = "Kedua pihak resmi meneken kontrak besok.",
        correctAnswer = "Kedua pihak resmi meneken kontrak besok.",
        audioToSpeak = "双方明天正式签订合同。",
        options = listOf(
            "Kedua pihak resmi meneken kontrak besok.",
            "Setelah selesai membaca baru tanda tangan.",
            "Saya sudah membuat janji dokter sebelumnya.",
            "Dia adalah rekan baik saya."
        )
    ),

    Exercise(
        id = "u162_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 看 完 以后 再 签字。",
        targetPinyin = "Nǐ kàn wán yǐhòu zài qiānzì.",
        targetTranslation = "Setelah selesai membaca baru tanda tangan.",
        correctAnswer = "Setelah selesai membaca baru tanda tangan.",
        illustrationRes = 0,
        audioToSpeak = "你看完以后再签字。",
        options = listOf(
            "Setelah selesai membaca baru tanda tangan.",
            "Tolong beri saya tanda tangan!",
            "Pergi ke museum itu perlu reservasi terlebih dahulu.",
            "Ayah pergi menghadiri rapat bisnis."
        )
    ),

    Exercise(
        id = "u162_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua pihak resmi meneken kontrak besok.",
        targetHanzi = "双方 明天 正式 签订 合同。",
        targetPinyin = "Shuāngfāng míngtiān zhèngshì qiāndìng hétóng.",
        wordChips = listOf("合同。:hétóng.", "签订:qiāndìng", "双方:Shuāngfāng", "明天:míngtiān", "正式:zhèngshì"),
        correctAnswer = "双方,明天,正式,签订,合同。",
        illustrationRes = 0,
        audioToSpeak = "双方明天正式签订合同。"
    ),

    Exercise(
        id = "u162_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai membaca baru tanda tangan.",
        targetHanzi = "你 看 完 以后 再 签字。",
        targetPinyin = "Nǐ kàn wán yǐhòu zài qiānzì.",
        wordChips = listOf("看:kàn", "完:wán", "签字。:qiānzì.", "你:Nǐ", "以后:yǐhòu", "再:zài"),
        correctAnswer = "你,看,完,以后,再,签字。",
        audioToSpeak = "你看完以后再签字。"
    )
)
