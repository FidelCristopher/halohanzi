package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage1Part1Exercises = listOf(
    Exercise(
        id = "u152_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们在做实验。",
        targetPinyin = "Wǒmen zài zuò shíyàn.",
        targetTranslation = "Kami sedang melakukan eksperimen.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "实验。:shíyàn.", "做:zuò", "我们:Wǒmen"),
        correctAnswer = "我们,在,做,实验。",
        audioToSpeak = "我们在做实验。"
    ),
    Exercise(
        id = "u152_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他去了实验室。",
        targetPinyin = "Tā qù le shíyànshì.",
        targetTranslation = "Dia pergi ke laboratorium.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "了:le", "去:qù", "实验室。:shíyànshì."),
        correctAnswer = "他,去,了,实验室。",
        audioToSpeak = "他去了实验室。"
    ),
    Exercise(
        id = "u152_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们在做实验。",
        targetPinyin = "Wǒmen zài zuò shíyàn.",
        targetTranslation = "Kami sedang melakukan eksperimen.",
        sentenceWithBlank = "____ 在 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "实验。:shíyàn.", "在:zài", "做:zuò"),
        correctAnswer = "我们,实验。",
        audioToSpeak = "我们在做实验。"
    ),
    Exercise(
        id = "u152_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他去了实验室。",
        targetPinyin = "Tā qù le shíyànshì.",
        targetTranslation = "Dia pergi ke laboratorium.",
        sentenceWithBlank = "____ 去 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "实验室。:shíyànshì.", "了:le", "去:qù"),
        correctAnswer = "他,实验室。",
        audioToSpeak = "他去了实验室。"
    ),
    Exercise(
        id = "u152_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实验",
        targetPinyin = "shíyàn",
        targetTranslation = "Eksperimen / percobaan",
        correctAnswer = "Eksperimen / percobaan",
        audioToSpeak = "实验",
        pictureOptions = listOf(
            PictureOption("u152_s1_p1_opt1_1", "Eksperimen / percobaan", "", R.drawable.art_log_question, true),
            PictureOption("u152_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u152_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u152_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实验室",
        targetPinyin = "shíyànshì",
        targetTranslation = "Laboratorium",
        correctAnswer = "Laboratorium",
        audioToSpeak = "实验室",
        pictureOptions = listOf(
            PictureOption("u152_s1_p1_opt2_1", "Laboratorium", "", R.drawable.art_fam_room, true),
            PictureOption("u152_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试验",
        targetPinyin = "shìyàn",
        targetTranslation = "Uji coba / menguji",
        correctAnswer = "Uji coba / menguji",
        audioToSpeak = "试验",
        pictureOptions = listOf(
            PictureOption("u152_s1_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u152_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u152_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u152_s1_p1_q3_pc1_opt2", "Uji coba / menguji", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u152_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s1_p1_m3_1", "实验", "shíyàn", "Eksperimen / percobaan"),
            MatchPairItem("u152_s1_p1_m3_2", "实验室", "shíyànshì", "Laboratorium"),
            MatchPairItem("u152_s1_p1_m3_3", "试验", "shìyàn", "Uji coba / menguji")
        )
    ),

    Exercise(
        id = "u152_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Eksperimen / percobaan",
        sentenceWithBlank = "实验 (________)",
        targetHanzi = "实验",
        targetPinyin = "shíyàn",
        correctAnswer = "shiyan",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "实验"
    ),

    Exercise(
        id = "u152_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Laboratorium",
        sentenceWithBlank = "实验室 (________)",
        targetHanzi = "实验室",
        targetPinyin = "shíyànshì",
        correctAnswer = "shiyanshi",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "实验室"
    ),

    Exercise(
        id = "u152_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 做 实验。",
        targetPinyin = "Wǒmen zài zuò shíyàn.",
        targetTranslation = "Kami sedang melakukan eksperimen.",
        correctAnswer = "Kami sedang melakukan eksperimen.",
        audioToSpeak = "我们在做实验。",
        options = listOf(
            "Kami sedang melakukan eksperimen.",
            "Saya suka belajar fisika.",
            "Pelajaran kimia sangat menarik.",
            "Di universitas ada banyak disiplin ilmu berbeda."
        )
    ),

    Exercise(
        id = "u152_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 去 了 实验室。",
        targetPinyin = "Tā qù le shíyànshì.",
        targetTranslation = "Dia pergi ke laboratorium.",
        correctAnswer = "Dia pergi ke laboratorium.",
        illustrationRes = 0,
        audioToSpeak = "他去了实验室。",
        options = listOf(
            "Dia pergi ke laboratorium.",
            "Di universitas ada banyak disiplin ilmu berbeda.",
            "Saat SMA nilai fisikanya paling bagus.",
            "Dokter mengukur suhu tubuh saya."
        )
    ),

    Exercise(
        id = "u152_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang melakukan eksperimen.",
        targetHanzi = "我们 在 做 实验。",
        targetPinyin = "Wǒmen zài zuò shíyàn.",
        wordChips = listOf("在:zài", "实验。:shíyàn.", "做:zuò", "我们:Wǒmen"),
        correctAnswer = "我们,在,做,实验。",
        illustrationRes = 0,
        audioToSpeak = "我们在做实验。"
    ),

    Exercise(
        id = "u152_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pergi ke laboratorium.",
        targetHanzi = "他 去 了 实验室。",
        targetPinyin = "Tā qù le shíyànshì.",
        wordChips = listOf("他:Tā", "了:le", "去:qù", "实验室。:shíyànshì."),
        correctAnswer = "他,去,了,实验室。",
        audioToSpeak = "他去了实验室。"
    )
)

val bab152Stage1Part2Exercises = listOf(
    Exercise(
        id = "u152_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实验室",
        targetPinyin = "shíyànshì",
        targetTranslation = "Laboratorium",
        correctAnswer = "Laboratorium",
        audioToSpeak = "实验室",
        pictureOptions = listOf(
            PictureOption("u152_s1_p2_opt1_1", "Laboratorium", "", R.drawable.art_fam_room, true),
            PictureOption("u152_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u152_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u152_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u152_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试验",
        targetPinyin = "shìyàn",
        targetTranslation = "Uji coba / menguji",
        correctAnswer = "Uji coba / menguji",
        audioToSpeak = "试验",
        pictureOptions = listOf(
            PictureOption("u152_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u152_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u152_s1_p2_opt2_1", "Uji coba / menguji", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u152_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u152_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实验",
        targetPinyin = "shíyàn",
        targetTranslation = "Eksperimen / percobaan",
        correctAnswer = "Eksperimen / percobaan",
        audioToSpeak = "实验",
        pictureOptions = listOf(
            PictureOption("u152_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s1_p2_q3_pc1_opt4", "Eksperimen / percobaan", "", R.drawable.art_log_question, true),
            PictureOption("u152_s1_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u152_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s1_p2_m3_1", "实验", "shíyàn", "Eksperimen / percobaan"),
            MatchPairItem("u152_s1_p2_m3_2", "实验室", "shíyànshì", "Laboratorium"),
            MatchPairItem("u152_s1_p2_m3_3", "试验", "shìyàn", "Uji coba / menguji")
        )
    ),

    Exercise(
        id = "u152_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Laboratorium",
        sentenceWithBlank = "实验室 (________)",
        targetHanzi = "实验室",
        targetPinyin = "shíyànshì",
        correctAnswer = "shiyanshi",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "实验室"
    ),

    Exercise(
        id = "u152_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Uji coba / menguji",
        sentenceWithBlank = "试验 (________)",
        targetHanzi = "试验",
        targetPinyin = "shìyàn",
        correctAnswer = "shiyan",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "试验"
    ),

    Exercise(
        id = "u152_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 药物 需要 经过 多次 试验。",
        targetPinyin = "Xīn yàowù xūyào jīngguò duōcì shìyàn.",
        targetTranslation = "Obat baru perlu melewati banyak uji coba.",
        correctAnswer = "Obat baru perlu melewati banyak uji coba.",
        audioToSpeak = "新药物需要经过多次试验。",
        options = listOf(
            "Obat baru perlu melewati banyak uji coba.",
            "Pelajaran kimia sangat menarik.",
            "Di universitas ada banyak disiplin ilmu berbeda.",
            "Saat SMA nilai fisikanya paling bagus."
        )
    ),

    Exercise(
        id = "u152_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "实验室 里 要 保持 安静。",
        targetPinyin = "Shíyànshì lǐ yào bǎochí ānjìng.",
        targetTranslation = "Di dalam laboratorium harus menjaga ketenangan.",
        correctAnswer = "Di dalam laboratorium harus menjaga ketenangan.",
        illustrationRes = 0,
        audioToSpeak = "实验室里要保持安静。",
        options = listOf(
            "Di dalam laboratorium harus menjaga ketenangan.",
            "Saat SMA nilai fisikanya paling bagus.",
            "Dokter mengukur suhu tubuh saya.",
            "Saya merekam sebuah video."
        )
    ),

    Exercise(
        id = "u152_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Obat baru perlu melewati banyak uji coba.",
        targetHanzi = "新 药物 需要 经过 多次 试验。",
        targetPinyin = "Xīn yàowù xūyào jīngguò duōcì shìyàn.",
        wordChips = listOf("试验。:shìyàn.", "需要:xūyào", "经过:jīngguò", "多次:duōcì", "药物:yàowù", "新:Xīn"),
        correctAnswer = "新,药物,需要,经过,多次,试验。",
        illustrationRes = 0,
        audioToSpeak = "新药物需要经过多次试验。"
    ),

    Exercise(
        id = "u152_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam laboratorium harus menjaga ketenangan.",
        targetHanzi = "实验室 里 要 保持 安静。",
        targetPinyin = "Shíyànshì lǐ yào bǎochí ānjìng.",
        wordChips = listOf("里:lǐ", "安静。:ānjìng.", "要:yào", "保持:bǎochí", "实验室:Shíyànshì"),
        correctAnswer = "实验室,里,要,保持,安静。",
        audioToSpeak = "实验室里要保持安静。"
    )
)
