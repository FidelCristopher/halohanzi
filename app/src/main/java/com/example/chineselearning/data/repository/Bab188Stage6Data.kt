package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage6Part1Exercises = listOf(
    Exercise(
        id = "u188_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷每天早上都会量血压",
        targetPinyin = "Yéye měitiān zǎoshang dōu huì liáng xuèyā",
        targetTranslation = "Kakek setiap pagi selalu mengukur tekanan darah.",
        dialogueSpeakerText = "请把这个文件压缩一下再发",
        dialogueSpeakerPinyin = "Qǐng bǎ zhège wénjiàn yāsuō yíxià zài fā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爷爷:Yéye", "血压:xuèyā", "早上:zǎoshang", "会:huì", "每天:měitiān", "量:liáng", "都:dōu"),
        correctAnswer = "爷爷,每天,早上,都,会,量,血压",
        audioToSpeak = "爷爷每天早上都会量血压"
    ),
    Exercise(
        id = "u188_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把这个文件压缩一下再发",
        targetPinyin = "Qǐng bǎ zhège wénjiàn yāsuō yíxià zài fā",
        targetTranslation = "Tolong kompres file ini dulu sebelum dikirim.",
        dialogueSpeakerText = "爷爷每天早上都会量血压",
        dialogueSpeakerPinyin = "Yéye měitiān zǎoshang dōu huì liáng xuèyā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("再:zài", "文件:wénjiàn", "把:bǎ", "发:fā", "请:Qǐng", "这个:zhège", "一下:yíxià", "压缩:yāsuō"),
        correctAnswer = "请,把,这个,文件,压缩,一下,再,发",
        audioToSpeak = "请把这个文件压缩一下再发"
    ),
    Exercise(
        id = "u188_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷每天早上都会量血压",
        targetPinyin = "Yéye měitiān zǎoshang dōu huì liáng xuèyā",
        targetTranslation = "Kakek setiap pagi selalu mengukur tekanan darah.",
        sentenceWithBlank = "____ 每天 早上 都 会 量 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "血压:xuèyā", "早上:zǎoshang", "会:huì"),
        correctAnswer = "爷爷,血压",
        audioToSpeak = "爷爷每天早上都会量血压"
    ),
    Exercise(
        id = "u188_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把这个文件压缩一下再发",
        targetPinyin = "Qǐng bǎ zhège wénjiàn yāsuō yíxià zài fā",
        targetTranslation = "Tolong kompres file ini dulu sebelum dikirim.",
        sentenceWithBlank = "____ 把 这个 文件 压缩 一下 再 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "发:fā", "再:zài", "文件:wénjiàn"),
        correctAnswer = "请,发",
        audioToSpeak = "请把这个文件压缩一下再发"
    ),
    Exercise(
        id = "u188_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血压",
        targetPinyin = "xuèyā",
        targetTranslation = "tekanan darah",
        correctAnswer = "tekanan darah",
        audioToSpeak = "血压",
        pictureOptions = listOf(
            PictureOption("u188_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u188_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u188_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u188_s6_p1_opt1_1", "tekanan darah", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u188_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压缩",
        targetPinyin = "yāsuō",
        targetTranslation = "memampatkan / memangkas",
        correctAnswer = "memampatkan / memangkas",
        audioToSpeak = "压缩",
        pictureOptions = listOf(
            PictureOption("u188_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u188_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u188_s6_p1_opt2_1", "memampatkan / memangkas", "", R.drawable.art_digi_internet, true),
            PictureOption("u188_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u188_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "望",
        targetPinyin = "wàng",
        targetTranslation = "memandang jauh / berharap",
        correctAnswer = "memandang jauh / berharap",
        audioToSpeak = "望",
        pictureOptions = listOf(
            PictureOption("u188_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u188_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u188_s6_p1_q3_pc1_opt3", "memandang jauh / berharap", "", R.drawable.art_gram_future, true),
            PictureOption("u188_s6_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u188_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s6_p1_m3_1", "血压", "xuèyā", "tekanan darah"),
            MatchPairItem("u188_s6_p1_m3_2", "压缩", "yāsuō", "memampatkan / memangkas"),
            MatchPairItem("u188_s6_p1_m3_3", "望", "wàng", "memandang jauh / berharap")
        )
    ),

    Exercise(
        id = "u188_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tekanan darah",
        sentenceWithBlank = "血压 (________)",
        targetHanzi = "血压",
        targetPinyin = "xuèyā",
        correctAnswer = "xueya",
        keyboardKeys = listOf("x", "u", "e", "y", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "血压"
    ),

    Exercise(
        id = "u188_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memampatkan / memangkas",
        sentenceWithBlank = "压缩 (________)",
        targetHanzi = "压缩",
        targetPinyin = "yāsuō",
        correctAnswer = "yasuo",
        keyboardKeys = listOf("y", "a", "s", "u", "o", "e", "i", "n", "g", "h", "t", "l"),
        audioToSpeak = "压缩"
    ),

    Exercise(
        id = "u188_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 每天 早上 都 会 量 血压",
        targetPinyin = "Yéye měitiān zǎoshang dōu huì liáng xuèyā",
        targetTranslation = "Kakek setiap pagi selalu mengukur tekanan darah.",
        correctAnswer = "Kakek setiap pagi selalu mengukur tekanan darah.",
        audioToSpeak = "爷爷每天早上都会量血压",
        options = listOf(
            "Kakek setiap pagi selalu mengukur tekanan darah.",
            "Guru dengan sabar menjawab keraguan saya.",
            "Pekerjaan berulang ini agak membosankan.",
            "Dia menatapku dengan wajah penuh kebingungan."
        )
    ),

    Exercise(
        id = "u188_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 这个 文件 压缩 一下 再 发",
        targetPinyin = "Qǐng bǎ zhège wénjiàn yāsuō yíxià zài fā",
        targetTranslation = "Tolong kompres file ini dulu sebelum dikirim.",
        correctAnswer = "Tolong kompres file ini dulu sebelum dikirim.",
        illustrationRes = 0,
        audioToSpeak = "请把这个文件压缩一下再发",
        options = listOf(
            "Tolong kompres file ini dulu sebelum dikirim.",
            "Kakek setiap pagi selalu mengukur tekanan darah.",
            "Dia berdiri di tepi jendela memandang kejauhan.",
            "Pola makan ringan membantu mengontrol tekanan darah."
        )
    ),

    Exercise(
        id = "u188_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek setiap pagi selalu mengukur tekanan darah.",
        targetHanzi = "爷爷 每天 早上 都 会 量 血压",
        targetPinyin = "Yéye měitiān zǎoshang dōu huì liáng xuèyā",
        wordChips = listOf("爷爷:Yéye", "血压:xuèyā", "早上:zǎoshang", "会:huì", "每天:měitiān", "量:liáng", "都:dōu"),
        correctAnswer = "爷爷,每天,早上,都,会,量,血压",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早上都会量血压"
    ),

    Exercise(
        id = "u188_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong kompres file ini dulu sebelum dikirim.",
        targetHanzi = "请 把 这个 文件 压缩 一下 再 发",
        targetPinyin = "Qǐng bǎ zhège wénjiàn yāsuō yíxià zài fā",
        wordChips = listOf("再:zài", "文件:wénjiàn", "把:bǎ", "发:fā", "请:Qǐng", "这个:zhège", "一下:yíxià", "压缩:yāsuō"),
        correctAnswer = "请,把,这个,文件,压缩,一下,再,发",
        audioToSpeak = "请把这个文件压缩一下再发"
    )
)

val bab188Stage6Part2Exercises = listOf(
    Exercise(
        id = "u188_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压缩",
        targetPinyin = "yāsuō",
        targetTranslation = "memampatkan / memangkas",
        correctAnswer = "memampatkan / memangkas",
        audioToSpeak = "压缩",
        pictureOptions = listOf(
            PictureOption("u188_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u188_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u188_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u188_s6_p2_opt1_1", "memampatkan / memangkas", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u188_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "望",
        targetPinyin = "wàng",
        targetTranslation = "memandang jauh / berharap",
        correctAnswer = "memandang jauh / berharap",
        audioToSpeak = "望",
        pictureOptions = listOf(
            PictureOption("u188_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u188_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u188_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u188_s6_p2_opt2_1", "memandang jauh / berharap", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u188_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "血压",
        targetPinyin = "xuèyā",
        targetTranslation = "tekanan darah",
        correctAnswer = "tekanan darah",
        audioToSpeak = "血压",
        pictureOptions = listOf(
            PictureOption("u188_s6_p2_q3_pc1_opt1", "tekanan darah", "", R.drawable.art_med_healthy, true),
            PictureOption("u188_s6_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u188_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u188_s6_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u188_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s6_p2_m3_1", "血压", "xuèyā", "tekanan darah"),
            MatchPairItem("u188_s6_p2_m3_2", "压缩", "yāsuō", "memampatkan / memangkas"),
            MatchPairItem("u188_s6_p2_m3_3", "望", "wàng", "memandang jauh / berharap")
        )
    ),

    Exercise(
        id = "u188_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memampatkan / memangkas",
        sentenceWithBlank = "压缩 (________)",
        targetHanzi = "压缩",
        targetPinyin = "yāsuō",
        correctAnswer = "yasuo",
        keyboardKeys = listOf("y", "a", "s", "u", "o", "e", "i", "n", "g", "h", "t", "l"),
        audioToSpeak = "压缩"
    ),

    Exercise(
        id = "u188_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memandang jauh / berharap",
        sentenceWithBlank = "望 (________)",
        targetHanzi = "望",
        targetPinyin = "wàng",
        correctAnswer = "wang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "望"
    ),

    Exercise(
        id = "u188_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 站 在 窗 边 望 着 远方",
        targetPinyin = "Tā zhàn zài chuāng biān wàng zhe yuǎnfāng",
        targetTranslation = "Dia berdiri di tepi jendela memandang kejauhan.",
        correctAnswer = "Dia berdiri di tepi jendela memandang kejauhan.",
        audioToSpeak = "她站在窗边望着远方",
        options = listOf(
            "Dia berdiri di tepi jendela memandang kejauhan.",
            "Pekerjaan berulang ini agak membosankan.",
            "Dia menatapku dengan wajah penuh kebingungan.",
            "Jangan kehilangan percaya diri hanya karena rintangan."
        )
    ),

    Exercise(
        id = "u188_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "饮食 清淡 有助于 控制 血压",
        targetPinyin = "Yǐnshí qīngdàn yǒuzhùyú kòngzhì xuèyā",
        targetTranslation = "Pola makan ringan membantu mengontrol tekanan darah.",
        correctAnswer = "Pola makan ringan membantu mengontrol tekanan darah.",
        illustrationRes = 0,
        audioToSpeak = "饮食清淡有助于控制血压",
        options = listOf(
            "Pola makan ringan membantu mengontrol tekanan darah.",
            "Tolong kompres file ini dulu sebelum dikirim.",
            "Dia berdiri di tepi jendela memandang kejauhan.",
            "Pakaian dalam katun murni lebih sejuk dipakai."
        )
    ),

    Exercise(
        id = "u188_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berdiri di tepi jendela memandang kejauhan.",
        targetHanzi = "她 站 在 窗 边 望 着 远方",
        targetPinyin = "Tā zhàn zài chuāng biān wàng zhe yuǎnfāng",
        wordChips = listOf("她:Tā", "窗:chuāng", "远方:yuǎnfāng", "着:zhe", "在:zài", "望:wàng", "站:zhàn", "边:biān"),
        correctAnswer = "她,站,在,窗,边,望,着,远方",
        illustrationRes = 0,
        audioToSpeak = "她站在窗边望着远方"
    ),

    Exercise(
        id = "u188_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pola makan ringan membantu mengontrol tekanan darah.",
        targetHanzi = "饮食 清淡 有助于 控制 血压",
        targetPinyin = "Yǐnshí qīngdàn yǒuzhùyú kòngzhì xuèyā",
        wordChips = listOf("有助于:yǒuzhùyú", "饮食:Yǐnshí", "血压:xuèyā", "控制:kòngzhì", "清淡:qīngdàn"),
        correctAnswer = "饮食,清淡,有助于,控制,血压",
        audioToSpeak = "饮食清淡有助于控制血压"
    )
)
