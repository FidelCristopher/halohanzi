package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage6Part1Exercises = listOf(
    Exercise(
        id = "u224_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "面对困难绝不能后退要迎难而上",
        targetPinyin = "Miànduì kùnnan jué bùnéng hòutuì yào yíngnán’érshàng",
        targetTranslation = "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
        dialogueSpeakerText = "咖啡和茶相比我更喜欢后者",
        dialogueSpeakerPinyin = "Kāfēi hé chá xiāngbǐ wǒ gèng xǐhuan hòuzhě",
        dialogueBlankIsFirst = true,
        wordChips = listOf("后退:hòutuì", "要:yào", "绝:jué", "迎难而上:yíngnán’érshàng", "面对:Miànduì", "困难:kùnnan", "不能:bùnéng"),
        correctAnswer = "面对,困难,绝,不能,后退,要,迎难而上",
        audioToSpeak = "面对困难绝不能后退要迎难而上"
    ),
    Exercise(
        id = "u224_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "咖啡和茶相比我更喜欢后者",
        targetPinyin = "Kāfēi hé chá xiāngbǐ wǒ gèng xǐhuan hòuzhě",
        targetTranslation = "Dibanding kopi dan teh saya lebih suka yang kedua.",
        dialogueSpeakerText = "面对困难绝不能后退要迎难而上",
        dialogueSpeakerPinyin = "Miànduì kùnnan jué bùnéng hòutuì yào yíngnán’érshàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("和:hé", "我:wǒ", "相比:xiāngbǐ", "咖啡:Kāfēi", "茶:chá", "喜欢:xǐhuan", "更:gèng", "后者:hòuzhě"),
        correctAnswer = "咖啡,和,茶,相比,我,更,喜欢,后者",
        audioToSpeak = "咖啡和茶相比我更喜欢后者"
    ),
    Exercise(
        id = "u224_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "面对困难绝不能后退要迎难而上",
        targetPinyin = "Miànduì kùnnan jué bùnéng hòutuì yào yíngnán’érshàng",
        targetTranslation = "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
        sentenceWithBlank = "____ 困难 绝 不能 后退 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("面对:Miànduì", "迎难而上:yíngnán’érshàng", "后退:hòutuì", "要:yào"),
        correctAnswer = "面对,迎难而上",
        audioToSpeak = "面对困难绝不能后退要迎难而上"
    ),
    Exercise(
        id = "u224_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "咖啡和茶相比我更喜欢后者",
        targetPinyin = "Kāfēi hé chá xiāngbǐ wǒ gèng xǐhuan hòuzhě",
        targetTranslation = "Dibanding kopi dan teh saya lebih suka yang kedua.",
        sentenceWithBlank = "____ 和 茶 相比 我 更 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("咖啡:Kāfēi", "后者:hòuzhě", "和:hé", "我:wǒ"),
        correctAnswer = "咖啡,后者",
        audioToSpeak = "咖啡和茶相比我更喜欢后者"
    ),
    Exercise(
        id = "u224_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后退",
        targetPinyin = "hòutuì",
        targetTranslation = "mundur",
        correctAnswer = "mundur",
        audioToSpeak = "后退",
        pictureOptions = listOf(
            PictureOption("u224_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u224_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u224_s6_p1_opt1_1", "mundur", "", R.drawable.art_trans_go, true),
            PictureOption("u224_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u224_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后者",
        targetPinyin = "hòuzhě",
        targetTranslation = "yang terakhir disebut",
        correctAnswer = "yang terakhir disebut",
        audioToSpeak = "后者",
        pictureOptions = listOf(
            PictureOption("u224_s6_p1_opt2_1", "yang terakhir disebut", "", R.drawable.art_rel_couple, true),
            PictureOption("u224_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u224_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u224_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u224_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对应",
        targetPinyin = "duìyìng",
        targetTranslation = "sesuai dengan",
        correctAnswer = "sesuai dengan",
        audioToSpeak = "对应",
        pictureOptions = listOf(
            PictureOption("u224_s6_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u224_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u224_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s6_p1_q3_pc1_opt4", "sesuai dengan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u224_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s6_p1_m3_1", "后退", "hòutuì", "mundur"),
            MatchPairItem("u224_s6_p1_m3_2", "后者", "hòuzhě", "yang terakhir disebut"),
            MatchPairItem("u224_s6_p1_m3_3", "对应", "duìyìng", "sesuai dengan")
        )
    ),

    Exercise(
        id = "u224_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mundur",
        sentenceWithBlank = "后退 (________)",
        targetHanzi = "后退",
        targetPinyin = "hòutuì",
        correctAnswer = "houtui",
        keyboardKeys = listOf("h", "o", "u", "t", "i", "a", "e", "n", "g", "s", "l", "m"),
        audioToSpeak = "后退"
    ),

    Exercise(
        id = "u224_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang terakhir disebut",
        sentenceWithBlank = "后者 (________)",
        targetHanzi = "后者",
        targetPinyin = "hòuzhě",
        correctAnswer = "houzhe",
        keyboardKeys = listOf("h", "o", "u", "z", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "后者"
    ),

    Exercise(
        id = "u224_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 困难 绝 不能 后退 要 迎难而上",
        targetPinyin = "Miànduì kùnnan jué bùnéng hòutuì yào yíngnán’érshàng",
        targetTranslation = "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
        correctAnswer = "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
        audioToSpeak = "面对困难绝不能后退要迎难而上",
        options = listOf(
            "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
            "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
            "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
            "Merokok merugikan kesehatan diri sendiri dan keluarga."
        )
    ),

    Exercise(
        id = "u224_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "咖啡 和 茶 相比 我 更 喜欢 后者",
        targetPinyin = "Kāfēi hé chá xiāngbǐ wǒ gèng xǐhuan hòuzhě",
        targetTranslation = "Dibanding kopi dan teh saya lebih suka yang kedua.",
        correctAnswer = "Dibanding kopi dan teh saya lebih suka yang kedua.",
        illustrationRes = 0,
        audioToSpeak = "咖啡和茶相比我更喜欢后者",
        options = listOf(
            "Dibanding kopi dan teh saya lebih suka yang kedua.",
            "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
            "Tolong hubungkan setiap kosakata dengan arti yang sesuai.",
            "Tombol ini sesuai dengan fungsi pengatur volume."
        )
    ),

    Exercise(
        id = "u224_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi kesulitan tak boleh mundur, harus berani maju.",
        targetHanzi = "面对 困难 绝 不能 后退 要 迎难而上",
        targetPinyin = "Miànduì kùnnan jué bùnéng hòutuì yào yíngnán’érshàng",
        wordChips = listOf("后退:hòutuì", "要:yào", "绝:jué", "迎难而上:yíngnán’érshàng", "面对:Miànduì", "困难:kùnnan", "不能:bùnéng"),
        correctAnswer = "面对,困难,绝,不能,后退,要,迎难而上",
        illustrationRes = 0,
        audioToSpeak = "面对困难绝不能后退要迎难而上"
    ),

    Exercise(
        id = "u224_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibanding kopi dan teh saya lebih suka yang kedua.",
        targetHanzi = "咖啡 和 茶 相比 我 更 喜欢 后者",
        targetPinyin = "Kāfēi hé chá xiāngbǐ wǒ gèng xǐhuan hòuzhě",
        wordChips = listOf("和:hé", "我:wǒ", "相比:xiāngbǐ", "咖啡:Kāfēi", "茶:chá", "喜欢:xǐhuan", "更:gèng", "后者:hòuzhě"),
        correctAnswer = "咖啡,和,茶,相比,我,更,喜欢,后者",
        audioToSpeak = "咖啡和茶相比我更喜欢后者"
    )
)

val bab224Stage6Part2Exercises = listOf(
    Exercise(
        id = "u224_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后者",
        targetPinyin = "hòuzhě",
        targetTranslation = "yang terakhir disebut",
        correctAnswer = "yang terakhir disebut",
        audioToSpeak = "后者",
        pictureOptions = listOf(
            PictureOption("u224_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u224_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u224_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u224_s6_p2_opt1_1", "yang terakhir disebut", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u224_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对应",
        targetPinyin = "duìyìng",
        targetTranslation = "sesuai dengan",
        correctAnswer = "sesuai dengan",
        audioToSpeak = "对应",
        pictureOptions = listOf(
            PictureOption("u224_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s6_p2_opt2_1", "sesuai dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u224_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u224_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u224_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后退",
        targetPinyin = "hòutuì",
        targetTranslation = "mundur",
        correctAnswer = "mundur",
        audioToSpeak = "后退",
        pictureOptions = listOf(
            PictureOption("u224_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u224_s6_p2_q3_pc1_opt3", "mundur", "", R.drawable.art_trans_go, true),
            PictureOption("u224_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u224_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u224_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s6_p2_m3_1", "后退", "hòutuì", "mundur"),
            MatchPairItem("u224_s6_p2_m3_2", "后者", "hòuzhě", "yang terakhir disebut"),
            MatchPairItem("u224_s6_p2_m3_3", "对应", "duìyìng", "sesuai dengan")
        )
    ),

    Exercise(
        id = "u224_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang terakhir disebut",
        sentenceWithBlank = "后者 (________)",
        targetHanzi = "后者",
        targetPinyin = "hòuzhě",
        correctAnswer = "houzhe",
        keyboardKeys = listOf("h", "o", "u", "z", "e", "a", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "后者"
    ),

    Exercise(
        id = "u224_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesuai dengan",
        sentenceWithBlank = "对应 (________)",
        targetHanzi = "对应",
        targetPinyin = "duìyìng",
        correctAnswer = "duiying",
        keyboardKeys = listOf("d", "u", "i", "y", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "对应"
    ),

    Exercise(
        id = "u224_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 每 个 单词 和 对应 的 解释 连 起来",
        targetPinyin = "Qǐng bǎ měi gè dāncí hé duìyìng de jiěshì lián qǐlái",
        targetTranslation = "Tolong hubungkan setiap kosakata dengan arti yang sesuai.",
        correctAnswer = "Tolong hubungkan setiap kosakata dengan arti yang sesuai.",
        audioToSpeak = "请把每个单词和对应的解释连起来",
        options = listOf(
            "Tolong hubungkan setiap kosakata dengan arti yang sesuai.",
            "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
            "Merokok merugikan kesehatan diri sendiri dan keluarga.",
            "Setelah hujan badai udara luar biasa segar dan sejuk."
        )
    ),

    Exercise(
        id = "u224_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 按钮 对应 的 是 音量 调节 功能",
        targetPinyin = "Zhège ànniǔ duìyìng de shì yīnliàng tiáojié gōngnéng",
        targetTranslation = "Tombol ini sesuai dengan fungsi pengatur volume.",
        correctAnswer = "Tombol ini sesuai dengan fungsi pengatur volume.",
        illustrationRes = 0,
        audioToSpeak = "这个按钮对应的是音量调节功能",
        options = listOf(
            "Tombol ini sesuai dengan fungsi pengatur volume.",
            "Dibanding kopi dan teh saya lebih suka yang kedua.",
            "Tolong hubungkan setiap kosakata dengan arti yang sesuai.",
            "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti."
        )
    ),

    Exercise(
        id = "u224_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong hubungkan setiap kosakata dengan arti yang sesuai.",
        targetHanzi = "请 把 每 个 单词 和 对应 的 解释 连 起来",
        targetPinyin = "Qǐng bǎ měi gè dāncí hé duìyìng de jiěshì lián qǐlái",
        wordChips = listOf("的:de", "连:lián", "每:měi", "解释:jiěshì", "单词:dāncí", "把:bǎ", "个:gè", "和:hé", "对应:duìyìng", "起来:qǐlái", "请:Qǐng"),
        correctAnswer = "请,把,每,个,单词,和,对应,的,解释,连,起来",
        illustrationRes = 0,
        audioToSpeak = "请把每个单词和对应的解释连起来"
    ),

    Exercise(
        id = "u224_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tombol ini sesuai dengan fungsi pengatur volume.",
        targetHanzi = "这个 按钮 对应 的 是 音量 调节 功能",
        targetPinyin = "Zhège ànniǔ duìyìng de shì yīnliàng tiáojié gōngnéng",
        wordChips = listOf("音量:yīnliàng", "这个:Zhège", "是:shì", "按钮:ànniǔ", "调节:tiáojié", "对应:duìyìng", "的:de", "功能:gōngnéng"),
        correctAnswer = "这个,按钮,对应,的,是,音量,调节,功能",
        audioToSpeak = "这个按钮对应的是音量调节功能"
    )
)
