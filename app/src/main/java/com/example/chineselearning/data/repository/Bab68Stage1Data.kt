package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage1Part1Exercises = listOf(
    Exercise(
        id = "u68_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你在哪个部门？",
        targetPinyin = "Nǐ zài nǎge bùmén?",
        targetTranslation = "Kamu di departemen mana?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "在:zài", "哪个:nǎge", "部门？:bùmén?"),
        correctAnswer = "你,在,哪个,部门？",
        audioToSpeak = "你在哪个部门？"
    ),
    Exercise(
        id = "u68_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们是一组。",
        targetPinyin = "Wǒmen shì yī zǔ.",
        targetTranslation = "Kita satu kelompok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:yī", "我们:Wǒmen", "组。:zǔ.", "是:shì"),
        correctAnswer = "我们,是,一,组。",
        audioToSpeak = "我们是一组。"
    ),
    Exercise(
        id = "u68_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你在哪个部门？",
        targetPinyin = "Nǐ zài nǎge bùmén?",
        targetTranslation = "Kamu di departemen mana?",
        sentenceWithBlank = "____ 在 哪个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "部门？:bùmén?", "在:zài", "哪个:nǎge"),
        correctAnswer = "你,部门？",
        audioToSpeak = "你在哪个部门？"
    ),
    Exercise(
        id = "u68_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们是一组。",
        targetPinyin = "Wǒmen shì yī zǔ.",
        targetTranslation = "Kita satu kelompok.",
        sentenceWithBlank = "____ 是 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "组。:zǔ.", "一:yī", "是:shì"),
        correctAnswer = "我们,组。",
        audioToSpeak = "我们是一组。"
    ),
    Exercise(
        id = "u68_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部门",
        targetPinyin = "bùmén",
        targetTranslation = "Departemen / divisi",
        correctAnswer = "Departemen / divisi",
        audioToSpeak = "部门",
        pictureOptions = listOf(
            PictureOption("u68_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u68_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s1_p1_opt1_1", "Departemen / divisi", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u68_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单位",
        targetPinyin = "dānwèi",
        targetTranslation = "Instansi / satuan",
        correctAnswer = "Instansi / satuan",
        audioToSpeak = "单位",
        pictureOptions = listOf(
            PictureOption("u68_s1_p1_opt2_1", "Instansi / satuan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u68_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u68_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u68_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u68_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组",
        targetPinyin = "zǔ",
        targetTranslation = "Kelompok / tim",
        correctAnswer = "Kelompok / tim",
        audioToSpeak = "组",
        pictureOptions = listOf(
            PictureOption("u68_s1_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u68_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s1_p1_q3_pc1_opt3", "Kelompok / tim", "", R.drawable.art_sport_soccer, true),
            PictureOption("u68_s1_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u68_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s1_p1_m3_1", "部门", "bùmén", "Departemen / divisi"),
            MatchPairItem("u68_s1_p1_m3_2", "单位", "dānwèi", "Instansi / satuan"),
            MatchPairItem("u68_s1_p1_m3_3", "组", "zǔ", "Kelompok / tim")
        )
    ),

    Exercise(
        id = "u68_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Departemen / divisi",
        sentenceWithBlank = "部门 (________)",
        targetHanzi = "部门",
        targetPinyin = "bùmén",
        correctAnswer = "bumen",
        keyboardKeys = listOf("b", "u", "m", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "部门"
    ),

    Exercise(
        id = "u68_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Instansi / satuan",
        sentenceWithBlank = "单位 (________)",
        targetHanzi = "单位",
        targetPinyin = "dānwèi",
        correctAnswer = "danwei",
        keyboardKeys = listOf("d", "a", "n", "w", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "单位"
    ),

    Exercise(
        id = "u68_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 在 哪个 部门？",
        targetPinyin = "Nǐ zài nǎge bùmén?",
        targetTranslation = "Kamu di departemen mana?",
        correctAnswer = "Kamu di departemen mana?",
        audioToSpeak = "你在哪个部门？",
        options = listOf(
            "Kamu di departemen mana?",
            "Siapa yang bertanggung jawab atas hal ini?",
            "Ini adalah tanggung jawab saya.",
            "Dia adalah penanggung jawab proyek ini."
        )
    ),

    Exercise(
        id = "u68_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 是 一 组。",
        targetPinyin = "Wǒmen shì yī zǔ.",
        targetTranslation = "Kita satu kelompok.",
        correctAnswer = "Kita satu kelompok.",
        illustrationRes = 0,
        audioToSpeak = "我们是一组。",
        options = listOf(
            "Kita satu kelompok.",
            "Dia adalah penanggung jawab proyek ini.",
            "Dia sangat bertanggung jawab pada kerja tim.",
            "Dia adalah ketua tim kami."
        )
    ),

    Exercise(
        id = "u68_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu di departemen mana?",
        targetHanzi = "你 在 哪个 部门？",
        targetPinyin = "Nǐ zài nǎge bùmén?",
        wordChips = listOf("你:Nǐ", "在:zài", "哪个:nǎge", "部门？:bùmén?"),
        correctAnswer = "你,在,哪个,部门？",
        illustrationRes = 0,
        audioToSpeak = "你在哪个部门？"
    ),

    Exercise(
        id = "u68_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita satu kelompok.",
        targetHanzi = "我们 是 一 组。",
        targetPinyin = "Wǒmen shì yī zǔ.",
        wordChips = listOf("一:yī", "我们:Wǒmen", "组。:zǔ.", "是:shì"),
        correctAnswer = "我们,是,一,组。",
        audioToSpeak = "我们是一组。"
    )
)

val bab68Stage1Part2Exercises = listOf(
    Exercise(
        id = "u68_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单位",
        targetPinyin = "dānwèi",
        targetTranslation = "Instansi / satuan",
        correctAnswer = "Instansi / satuan",
        audioToSpeak = "单位",
        pictureOptions = listOf(
            PictureOption("u68_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u68_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u68_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s1_p2_opt1_1", "Instansi / satuan", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u68_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "组",
        targetPinyin = "zǔ",
        targetTranslation = "Kelompok / tim",
        correctAnswer = "Kelompok / tim",
        audioToSpeak = "组",
        pictureOptions = listOf(
            PictureOption("u68_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s1_p2_opt2_1", "Kelompok / tim", "", R.drawable.art_sport_soccer, true),
            PictureOption("u68_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u68_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u68_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部门",
        targetPinyin = "bùmén",
        targetTranslation = "Departemen / divisi",
        correctAnswer = "Departemen / divisi",
        audioToSpeak = "部门",
        pictureOptions = listOf(
            PictureOption("u68_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u68_s1_p2_q3_pc1_opt2", "Departemen / divisi", "", R.drawable.art_tour_travel, true),
            PictureOption("u68_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u68_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s1_p2_m3_1", "部门", "bùmén", "Departemen / divisi"),
            MatchPairItem("u68_s1_p2_m3_2", "单位", "dānwèi", "Instansi / satuan"),
            MatchPairItem("u68_s1_p2_m3_3", "组", "zǔ", "Kelompok / tim")
        )
    ),

    Exercise(
        id = "u68_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Instansi / satuan",
        sentenceWithBlank = "单位 (________)",
        targetHanzi = "单位",
        targetPinyin = "dānwèi",
        correctAnswer = "danwei",
        keyboardKeys = listOf("d", "a", "n", "w", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "单位"
    ),

    Exercise(
        id = "u68_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kelompok / tim",
        sentenceWithBlank = "组 (________)",
        targetHanzi = "组",
        targetPinyin = "zǔ",
        correctAnswer = "zu",
        keyboardKeys = listOf("z", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "组"
    ),

    Exercise(
        id = "u68_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 工作 单位 离家 很 近。",
        targetPinyin = "Wǒde gōngzuò dānwèi líjiā hěn jìn.",
        targetTranslation = "Tempat kerja saya sangat dekat dari rumah.",
        correctAnswer = "Tempat kerja saya sangat dekat dari rumah.",
        audioToSpeak = "我的工作单位离家很近。",
        options = listOf(
            "Tempat kerja saya sangat dekat dari rumah.",
            "Ini adalah tanggung jawab saya.",
            "Dia adalah penanggung jawab proyek ini.",
            "Dia sangat bertanggung jawab pada kerja tim."
        )
    ),

    Exercise(
        id = "u68_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 部门 都 有 自己的 任务。",
        targetPinyin = "Měigè bùmén dōu yǒu zìjǐde rènwu.",
        targetTranslation = "Setiap departemen memiliki tugas masing-masing.",
        correctAnswer = "Setiap departemen memiliki tugas masing-masing.",
        illustrationRes = 0,
        audioToSpeak = "每个部门都有自己的任务。",
        options = listOf(
            "Setiap departemen memiliki tugas masing-masing.",
            "Dia sangat bertanggung jawab pada kerja tim.",
            "Dia adalah ketua tim kami.",
            "Harus mematuhi peraturan perusahaan."
        )
    ),

    Exercise(
        id = "u68_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tempat kerja saya sangat dekat dari rumah.",
        targetHanzi = "我的 工作 单位 离家 很 近。",
        targetPinyin = "Wǒde gōngzuò dānwèi líjiā hěn jìn.",
        wordChips = listOf("离家:líjiā", "很:hěn", "单位:dānwèi", "近。:jìn.", "工作:gōngzuò", "我的:Wǒde"),
        correctAnswer = "我的,工作,单位,离家,很,近。",
        illustrationRes = 0,
        audioToSpeak = "我的工作单位离家很近。"
    ),

    Exercise(
        id = "u68_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap departemen memiliki tugas masing-masing.",
        targetHanzi = "每个 部门 都 有 自己的 任务。",
        targetPinyin = "Měigè bùmén dōu yǒu zìjǐde rènwu.",
        wordChips = listOf("任务。:rènwu.", "每个:Měigè", "自己的:zìjǐde", "都:dōu", "有:yǒu", "部门:bùmén"),
        correctAnswer = "每个,部门,都,有,自己的,任务。",
        audioToSpeak = "每个部门都有自己的任务。"
    )
)
