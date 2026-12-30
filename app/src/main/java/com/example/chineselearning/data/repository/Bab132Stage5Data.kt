package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage5Part1Exercises = listOf(
    Exercise(
        id = "u132_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公共场所禁止吸烟。",
        targetPinyin = "Gōnggòng chǎngsuǒ jìnzhǐ xīyān.",
        targetTranslation = "Di tempat umum dilarang merokok.",
        dialogueSpeakerText = "职场竞争很激烈。",
        dialogueSpeakerPinyin = "Zhíchǎng jìngzhēng hěn jīliè.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公共:Gōnggòng", "场所:chǎngsuǒ", "吸烟。:xīyān.", "禁止:jìnzhǐ"),
        correctAnswer = "公共,场所,禁止,吸烟。",
        audioToSpeak = "公共场所禁止吸烟。"
    ),
    Exercise(
        id = "u132_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "职场竞争很激烈。",
        targetPinyin = "Zhíchǎng jìngzhēng hěn jīliè.",
        targetTranslation = "Persaingan di dunia kerja sangat sengit.",
        dialogueSpeakerText = "公共场所禁止吸烟。",
        dialogueSpeakerPinyin = "Gōnggòng chǎngsuǒ jìnzhǐ xīyān.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("职场:Zhíchǎng", "很:hěn", "竞争:jìngzhēng", "激烈。:jīliè."),
        correctAnswer = "职场,竞争,很,激烈。",
        audioToSpeak = "职场竞争很激烈。"
    ),
    Exercise(
        id = "u132_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公共场所禁止吸烟。",
        targetPinyin = "Gōnggòng chǎngsuǒ jìnzhǐ xīyān.",
        targetTranslation = "Di tempat umum dilarang merokok.",
        sentenceWithBlank = "____ 场所 禁止 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公共:Gōnggòng", "吸烟。:xīyān.", "场所:chǎngsuǒ", "禁止:jìnzhǐ"),
        correctAnswer = "公共,吸烟。",
        audioToSpeak = "公共场所禁止吸烟。"
    ),
    Exercise(
        id = "u132_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "职场竞争很激烈。",
        targetPinyin = "Zhíchǎng jìngzhēng hěn jīliè.",
        targetTranslation = "Persaingan di dunia kerja sangat sengit.",
        sentenceWithBlank = "____ 竞争 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("职场:Zhíchǎng", "激烈。:jīliè.", "很:hěn", "竞争:jìngzhēng"),
        correctAnswer = "职场,激烈。",
        audioToSpeak = "职场竞争很激烈。"
    ),
    Exercise(
        id = "u132_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场所",
        targetPinyin = "chǎngsuǒ",
        targetTranslation = "tempat, lokasi",
        correctAnswer = "tempat, lokasi",
        audioToSpeak = "场所",
        pictureOptions = listOf(
            PictureOption("u132_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u132_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u132_s5_p1_opt1_1", "tempat, lokasi", "", R.drawable.art_sport_soccer, true),
            PictureOption("u132_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u132_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职场",
        targetPinyin = "zhíchǎng",
        targetTranslation = "dunia kerja, tempat kerja",
        correctAnswer = "dunia kerja, tempat kerja",
        audioToSpeak = "职场",
        pictureOptions = listOf(
            PictureOption("u132_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u132_s5_p1_opt2_1", "dunia kerja, tempat kerja", "", R.drawable.art_work_office, true),
            PictureOption("u132_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u132_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体现",
        targetPinyin = "tǐxiàn",
        targetTranslation = "mencerminkan, mewujudkan",
        correctAnswer = "mencerminkan, mewujudkan",
        audioToSpeak = "体现",
        pictureOptions = listOf(
            PictureOption("u132_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s5_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u132_s5_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s5_p1_q3_pc1_opt3", "mencerminkan, mewujudkan", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u132_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s5_p1_m3_1", "场所", "chǎngsuǒ", "tempat, lokasi"),
            MatchPairItem("u132_s5_p1_m3_2", "职场", "zhíchǎng", "dunia kerja, tempat kerja"),
            MatchPairItem("u132_s5_p1_m3_3", "体现", "tǐxiàn", "mencerminkan, mewujudkan")
        )
    ),

    Exercise(
        id = "u132_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat, lokasi",
        sentenceWithBlank = "场所 (________)",
        targetHanzi = "场所",
        targetPinyin = "chǎngsuǒ",
        correctAnswer = "changsuo",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "u", "o", "e", "i", "t", "l"),
        audioToSpeak = "场所"
    ),

    Exercise(
        id = "u132_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia kerja, tempat kerja",
        sentenceWithBlank = "职场 (________)",
        targetHanzi = "职场",
        targetPinyin = "zhíchǎng",
        correctAnswer = "zhichang",
        keyboardKeys = listOf("z", "h", "i", "c", "a", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "职场"
    ),

    Exercise(
        id = "u132_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公共 场所 禁止 吸烟。",
        targetPinyin = "Gōnggòng chǎngsuǒ jìnzhǐ xīyān.",
        targetTranslation = "Di tempat umum dilarang merokok.",
        correctAnswer = "Di tempat umum dilarang merokok.",
        audioToSpeak = "公共场所禁止吸烟。",
        options = listOf(
            "Di tempat umum dilarang merokok.",
            "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
            "Jalan ini sangat lurus.",
            "Dia bekerja sangat keras."
        )
    ),

    Exercise(
        id = "u132_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "职场 竞争 很 激烈。",
        targetPinyin = "Zhíchǎng jìngzhēng hěn jīliè.",
        targetTranslation = "Persaingan di dunia kerja sangat sengit.",
        correctAnswer = "Persaingan di dunia kerja sangat sengit.",
        illustrationRes = 0,
        audioToSpeak = "职场竞争很激烈。",
        options = listOf(
            "Persaingan di dunia kerja sangat sengit.",
            "Detail sering kali mencerminkan kualitas seseorang.",
            "Baru masuk dunia kerja perlu terus belajar ilmu baru.",
            "Saya ingin meminta nasihat Anda."
        )
    ),

    Exercise(
        id = "u132_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tempat umum dilarang merokok.",
        targetHanzi = "公共 场所 禁止 吸烟。",
        targetPinyin = "Gōnggòng chǎngsuǒ jìnzhǐ xīyān.",
        wordChips = listOf("公共:Gōnggòng", "场所:chǎngsuǒ", "吸烟。:xīyān.", "禁止:jìnzhǐ"),
        correctAnswer = "公共,场所,禁止,吸烟。",
        illustrationRes = 0,
        audioToSpeak = "公共场所禁止吸烟。"
    ),

    Exercise(
        id = "u132_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persaingan di dunia kerja sangat sengit.",
        targetHanzi = "职场 竞争 很 激烈。",
        targetPinyin = "Zhíchǎng jìngzhēng hěn jīliè.",
        wordChips = listOf("职场:Zhíchǎng", "很:hěn", "竞争:jìngzhēng", "激烈。:jīliè."),
        correctAnswer = "职场,竞争,很,激烈。",
        audioToSpeak = "职场竞争很激烈。"
    )
)

val bab132Stage5Part2Exercises = listOf(
    Exercise(
        id = "u132_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职场",
        targetPinyin = "zhíchǎng",
        targetTranslation = "dunia kerja, tempat kerja",
        correctAnswer = "dunia kerja, tempat kerja",
        audioToSpeak = "职场",
        pictureOptions = listOf(
            PictureOption("u132_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s5_p2_opt1_1", "dunia kerja, tempat kerja", "", R.drawable.art_work_office, true),
            PictureOption("u132_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u132_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u132_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体现",
        targetPinyin = "tǐxiàn",
        targetTranslation = "mencerminkan, mewujudkan",
        correctAnswer = "mencerminkan, mewujudkan",
        audioToSpeak = "体现",
        pictureOptions = listOf(
            PictureOption("u132_s5_p2_opt2_1", "mencerminkan, mewujudkan", "", R.drawable.art_med_healthy, true),
            PictureOption("u132_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u132_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场所",
        targetPinyin = "chǎngsuǒ",
        targetTranslation = "tempat, lokasi",
        correctAnswer = "tempat, lokasi",
        audioToSpeak = "场所",
        pictureOptions = listOf(
            PictureOption("u132_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u132_s5_p2_q3_pc1_opt3", "tempat, lokasi", "", R.drawable.art_sport_soccer, true),
            PictureOption("u132_s5_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u132_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u132_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s5_p2_m3_1", "场所", "chǎngsuǒ", "tempat, lokasi"),
            MatchPairItem("u132_s5_p2_m3_2", "职场", "zhíchǎng", "dunia kerja, tempat kerja"),
            MatchPairItem("u132_s5_p2_m3_3", "体现", "tǐxiàn", "mencerminkan, mewujudkan")
        )
    ),

    Exercise(
        id = "u132_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia kerja, tempat kerja",
        sentenceWithBlank = "职场 (________)",
        targetHanzi = "职场",
        targetPinyin = "zhíchǎng",
        correctAnswer = "zhichang",
        keyboardKeys = listOf("z", "h", "i", "c", "a", "n", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "职场"
    ),

    Exercise(
        id = "u132_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencerminkan, mewujudkan",
        sentenceWithBlank = "体现 (________)",
        targetHanzi = "体现",
        targetPinyin = "tǐxiàn",
        correctAnswer = "tixian",
        keyboardKeys = listOf("t", "i", "x", "a", "n", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "体现"
    ),

    Exercise(
        id = "u132_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "细节 往往 能 体现 一个人的 素质。",
        targetPinyin = "Xìjié wǎngwǎng néng tǐxiàn yígèrénde sùzhì.",
        targetTranslation = "Detail sering kali mencerminkan kualitas seseorang.",
        correctAnswer = "Detail sering kali mencerminkan kualitas seseorang.",
        audioToSpeak = "细节往往能体现一个人的素质。",
        options = listOf(
            "Detail sering kali mencerminkan kualitas seseorang.",
            "Jalan ini sangat lurus.",
            "Dia bekerja sangat keras.",
            "Menyelesaikan tugas ini membutuhkan usaha bersama."
        )
    ),

    Exercise(
        id = "u132_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚进入 职场 需要 不断 学习新 知识。",
        targetPinyin = "Gāngjìnrù zhíchǎng xūyào búduàn xuéxíxīn zhīshi.",
        targetTranslation = "Baru masuk dunia kerja perlu terus belajar ilmu baru.",
        correctAnswer = "Baru masuk dunia kerja perlu terus belajar ilmu baru.",
        illustrationRes = 0,
        audioToSpeak = "刚进入职场需要不断学习新知识。",
        options = listOf(
            "Baru masuk dunia kerja perlu terus belajar ilmu baru.",
            "Detail sering kali mencerminkan kualitas seseorang.",
            "Saya ingin meminta nasihat Anda.",
            "Anak-anak suka menonton kartun."
        )
    ),

    Exercise(
        id = "u132_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Detail sering kali mencerminkan kualitas seseorang.",
        targetHanzi = "细节 往往 能 体现 一个人的 素质。",
        targetPinyin = "Xìjié wǎngwǎng néng tǐxiàn yígèrénde sùzhì.",
        wordChips = listOf("体现:tǐxiàn", "一个人的:yígèrénde", "往往:wǎngwǎng", "能:néng", "细节:Xìjié", "素质。:sùzhì."),
        correctAnswer = "细节,往往,能,体现,一个人的,素质。",
        illustrationRes = 0,
        audioToSpeak = "细节往往能体现一个人的素质。"
    ),

    Exercise(
        id = "u132_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baru masuk dunia kerja perlu terus belajar ilmu baru.",
        targetHanzi = "刚进入 职场 需要 不断 学习新 知识。",
        targetPinyin = "Gāngjìnrù zhíchǎng xūyào búduàn xuéxíxīn zhīshi.",
        wordChips = listOf("知识。:zhīshi.", "职场:zhíchǎng", "不断:búduàn", "需要:xūyào", "学习新:xuéxíxīn", "刚进入:Gāngjìnrù"),
        correctAnswer = "刚进入,职场,需要,不断,学习新,知识。",
        audioToSpeak = "刚进入职场需要不断学习新知识。"
    )
)
