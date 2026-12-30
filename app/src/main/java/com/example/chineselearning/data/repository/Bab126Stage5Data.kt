package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab126Stage5Part1Exercises = listOf(
    Exercise(
        id = "u126_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "机器人会扫地。",
        targetPinyin = "Jīqìrén huì sǎodì.",
        targetTranslation = "Robot bisa menyapu lantai.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("机器人:Jīqìrén", "会:huì", "扫地。:sǎodì."),
        correctAnswer = "机器人,会,扫地。",
        audioToSpeak = "机器人会扫地。"
    ),
    Exercise(
        id = "u126_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是研究机构。",
        targetPinyin = "Zhèshì yánjiū jīgòu.",
        targetTranslation = "Ini adalah lembaga penelitian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("研究:yánjiū", "这是:Zhèshì", "机构。:jīgòu."),
        correctAnswer = "这是,研究,机构。",
        audioToSpeak = "这是研究机构。"
    ),
    Exercise(
        id = "u126_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "机器人会扫地。",
        targetPinyin = "Jīqìrén huì sǎodì.",
        targetTranslation = "Robot bisa menyapu lantai.",
        sentenceWithBlank = "____ 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("机器人:Jīqìrén", "扫地。:sǎodì.", "会:huì", "研究:yánjiū"),
        correctAnswer = "机器人,扫地。",
        audioToSpeak = "机器人会扫地。"
    ),
    Exercise(
        id = "u126_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是研究机构。",
        targetPinyin = "Zhèshì yánjiū jīgòu.",
        targetTranslation = "Ini adalah lembaga penelitian.",
        sentenceWithBlank = "____ 研究 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "机构。:jīgòu.", "研究:yánjiū", "机器人:Jīqìrén"),
        correctAnswer = "这是,机构。",
        audioToSpeak = "这是研究机构。"
    ),
    Exercise(
        id = "u126_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人类",
        targetPinyin = "rénlèi",
        targetTranslation = "umat manusia",
        correctAnswer = "umat manusia",
        audioToSpeak = "人类",
        pictureOptions = listOf(
            PictureOption("u126_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u126_s5_p1_opt1_1", "umat manusia", "", R.drawable.art_work_clipboard, true),
            PictureOption("u126_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u126_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u126_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机器人",
        targetPinyin = "jīqìrén",
        targetTranslation = "robot",
        correctAnswer = "robot",
        audioToSpeak = "机器人",
        pictureOptions = listOf(
            PictureOption("u126_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u126_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u126_s5_p1_opt2_1", "robot", "", R.drawable.art_digi_internet, true),
            PictureOption("u126_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u126_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机构",
        targetPinyin = "jīgòu",
        targetTranslation = "lembaga, institusi",
        correctAnswer = "lembaga, institusi",
        audioToSpeak = "机构",
        pictureOptions = listOf(
            PictureOption("u126_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u126_s5_p1_q3_pc1_opt4", "lembaga, institusi", "", R.drawable.art_tour_airport, true),
            PictureOption("u126_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u126_s5_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u126_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s5_p1_m3_1", "人类", "rénlèi", "umat manusia"),
            MatchPairItem("u126_s5_p1_m3_2", "机器人", "jīqìrén", "robot"),
            MatchPairItem("u126_s5_p1_m3_3", "机构", "jīgòu", "lembaga, institusi")
        )
    ),

    Exercise(
        id = "u126_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umat manusia",
        sentenceWithBlank = "人类 (________)",
        targetHanzi = "人类",
        targetPinyin = "rénlèi",
        correctAnswer = "renlei",
        keyboardKeys = listOf("r", "e", "n", "l", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人类"
    ),

    Exercise(
        id = "u126_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "robot",
        sentenceWithBlank = "机器人 (________)",
        targetHanzi = "机器人",
        targetPinyin = "jīqìrén",
        correctAnswer = "jiqiren",
        keyboardKeys = listOf("j", "i", "q", "r", "e", "n", "a", "o", "u", "g", "h", "s"),
        audioToSpeak = "机器人"
    ),

    Exercise(
        id = "u126_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "机器人 会 扫地。",
        targetPinyin = "Jīqìrén huì sǎodì.",
        targetTranslation = "Robot bisa menyapu lantai.",
        correctAnswer = "Robot bisa menyapu lantai.",
        audioToSpeak = "机器人会扫地。",
        options = listOf(
            "Robot bisa menyapu lantai.",
            "Menyikat gigi setiap hari bisa menjaga gigi.",
            "Di dalam kotak ada buku.",
            "Dia berdiri di belakang."
        )
    ),

    Exercise(
        id = "u126_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 研究 机构。",
        targetPinyin = "Zhèshì yánjiū jīgòu.",
        targetTranslation = "Ini adalah lembaga penelitian.",
        correctAnswer = "Ini adalah lembaga penelitian.",
        illustrationRes = 0,
        audioToSpeak = "这是研究机构。",
        options = listOf(
            "Ini adalah lembaga penelitian.",
            "Teknologi membawa banyak kemudahan bagi manusia.",
            "Lembaga itu sedang mengembangkan robot baru.",
            "Di tanah ada banyak batu."
        )
    ),

    Exercise(
        id = "u126_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Robot bisa menyapu lantai.",
        targetHanzi = "机器人 会 扫地。",
        targetPinyin = "Jīqìrén huì sǎodì.",
        wordChips = listOf("机器人:Jīqìrén", "会:huì", "扫地。:sǎodì."),
        correctAnswer = "机器人,会,扫地。",
        illustrationRes = 0,
        audioToSpeak = "机器人会扫地。"
    ),

    Exercise(
        id = "u126_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah lembaga penelitian.",
        targetHanzi = "这是 研究 机构。",
        targetPinyin = "Zhèshì yánjiū jīgòu.",
        wordChips = listOf("研究:yánjiū", "这是:Zhèshì", "机构。:jīgòu."),
        correctAnswer = "这是,研究,机构。",
        audioToSpeak = "这是研究机构。"
    )
)

val bab126Stage5Part2Exercises = listOf(
    Exercise(
        id = "u126_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机器人",
        targetPinyin = "jīqìrén",
        targetTranslation = "robot",
        correctAnswer = "robot",
        audioToSpeak = "机器人",
        pictureOptions = listOf(
            PictureOption("u126_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u126_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u126_s5_p2_opt1_1", "robot", "", R.drawable.art_digi_internet, true),
            PictureOption("u126_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u126_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机构",
        targetPinyin = "jīgòu",
        targetTranslation = "lembaga, institusi",
        correctAnswer = "lembaga, institusi",
        audioToSpeak = "机构",
        pictureOptions = listOf(
            PictureOption("u126_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u126_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u126_s5_p2_opt2_1", "lembaga, institusi", "", R.drawable.art_tour_airport, true),
            PictureOption("u126_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u126_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人类",
        targetPinyin = "rénlèi",
        targetTranslation = "umat manusia",
        correctAnswer = "umat manusia",
        audioToSpeak = "人类",
        pictureOptions = listOf(
            PictureOption("u126_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u126_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u126_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u126_s5_p2_q3_pc1_opt2", "umat manusia", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u126_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s5_p2_m3_1", "人类", "rénlèi", "umat manusia"),
            MatchPairItem("u126_s5_p2_m3_2", "机器人", "jīqìrén", "robot"),
            MatchPairItem("u126_s5_p2_m3_3", "机构", "jīgòu", "lembaga, institusi")
        )
    ),

    Exercise(
        id = "u126_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "robot",
        sentenceWithBlank = "机器人 (________)",
        targetHanzi = "机器人",
        targetPinyin = "jīqìrén",
        correctAnswer = "jiqiren",
        keyboardKeys = listOf("j", "i", "q", "r", "e", "n", "a", "o", "u", "g", "h", "s"),
        audioToSpeak = "机器人"
    ),

    Exercise(
        id = "u126_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembaga, institusi",
        sentenceWithBlank = "机构 (________)",
        targetHanzi = "机构",
        targetPinyin = "jīgòu",
        correctAnswer = "jigou",
        keyboardKeys = listOf("j", "i", "g", "o", "u", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "机构"
    ),

    Exercise(
        id = "u126_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科技 给 人类 带来 很多 方便。",
        targetPinyin = "Kējì gěi rénlèi dàilái hěnduō fāngbiàn.",
        targetTranslation = "Teknologi membawa banyak kemudahan bagi manusia.",
        correctAnswer = "Teknologi membawa banyak kemudahan bagi manusia.",
        audioToSpeak = "科技给人类带来很多方便。",
        options = listOf(
            "Teknologi membawa banyak kemudahan bagi manusia.",
            "Di dalam kotak ada buku.",
            "Dia berdiri di belakang.",
            "Jangan membicarakan keburukan orang di belakangnya."
        )
    ),

    Exercise(
        id = "u126_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那家 机构 正在 开发 新 机器人。",
        targetPinyin = "Nàjiā jīgòu zhèngzài kāifā xīn jīqìrén.",
        targetTranslation = "Lembaga itu sedang mengembangkan robot baru.",
        correctAnswer = "Lembaga itu sedang mengembangkan robot baru.",
        illustrationRes = 0,
        audioToSpeak = "那家机构正在开发新机器人。",
        options = listOf(
            "Lembaga itu sedang mengembangkan robot baru.",
            "Teknologi membawa banyak kemudahan bagi manusia.",
            "Di tanah ada banyak batu.",
            "Kamu jangan bicara hal bodoh."
        )
    ),

    Exercise(
        id = "u126_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi membawa banyak kemudahan bagi manusia.",
        targetHanzi = "科技 给 人类 带来 很多 方便。",
        targetPinyin = "Kējì gěi rénlèi dàilái hěnduō fāngbiàn.",
        wordChips = listOf("人类:rénlèi", "方便。:fāngbiàn.", "给:gěi", "很多:hěnduō", "带来:dàilái", "科技:Kējì"),
        correctAnswer = "科技,给,人类,带来,很多,方便。",
        illustrationRes = 0,
        audioToSpeak = "科技给人类带来很多方便。"
    ),

    Exercise(
        id = "u126_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lembaga itu sedang mengembangkan robot baru.",
        targetHanzi = "那家 机构 正在 开发 新 机器人。",
        targetPinyin = "Nàjiā jīgòu zhèngzài kāifā xīn jīqìrén.",
        wordChips = listOf("开发:kāifā", "机构:jīgòu", "机器人。:jīqìrén.", "那家:Nàjiā", "新:xīn", "正在:zhèngzài"),
        correctAnswer = "那家,机构,正在,开发,新,机器人。",
        audioToSpeak = "那家机构正在开发新机器人。"
    )
)
