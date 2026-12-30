package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage1Part1Exercises = listOf(
    Exercise(
        id = "u155_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老人充满了智慧。",
        targetPinyin = "Lǎorén chōngmǎn le zhìhuì.",
        targetTranslation = "Orang tua itu penuh kebijaksanaan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "充满:chōngmǎn", "老人:Lǎorén", "智慧。:zhìhuì."),
        correctAnswer = "老人,充满,了,智慧。",
        audioToSpeak = "老人充满了智慧。"
    ),
    Exercise(
        id = "u155_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是生活常识。",
        targetPinyin = "Zhè shì shēnghuó chángshí.",
        targetTranslation = "Ini adalah pengetahuan umum sehari-hari.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "常识。:chángshí.", "是:shì", "生活:shēnghuó"),
        correctAnswer = "这,是,生活,常识。",
        audioToSpeak = "这是生活常识。"
    ),
    Exercise(
        id = "u155_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老人充满了智慧。",
        targetPinyin = "Lǎorén chōngmǎn le zhìhuì.",
        targetTranslation = "Orang tua itu penuh kebijaksanaan.",
        sentenceWithBlank = "____ 充满 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老人:Lǎorén", "智慧。:zhìhuì.", "了:le", "充满:chōngmǎn"),
        correctAnswer = "老人,智慧。",
        audioToSpeak = "老人充满了智慧。"
    ),
    Exercise(
        id = "u155_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是生活常识。",
        targetPinyin = "Zhè shì shēnghuó chángshí.",
        targetTranslation = "Ini adalah pengetahuan umum sehari-hari.",
        sentenceWithBlank = "____ 是 生活 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "常识。:chángshí.", "是:shì", "生活:shēnghuó"),
        correctAnswer = "这,常识。",
        audioToSpeak = "这是生活常识。"
    ),
    Exercise(
        id = "u155_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智慧",
        targetPinyin = "zhìhuì",
        targetTranslation = "Kebijaksanaan",
        correctAnswer = "Kebijaksanaan",
        audioToSpeak = "智慧",
        pictureOptions = listOf(
            PictureOption("u155_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s1_p1_opt1_1", "Kebijaksanaan", "", R.drawable.art_edu_study, true),
            PictureOption("u155_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u155_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u155_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常识",
        targetPinyin = "chángshí",
        targetTranslation = "Pengetahuan umum",
        correctAnswer = "Pengetahuan umum",
        audioToSpeak = "常识",
        pictureOptions = listOf(
            PictureOption("u155_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u155_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u155_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u155_s1_p1_opt2_1", "Pengetahuan umum", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u155_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经典",
        targetPinyin = "jīngdiǎn",
        targetTranslation = "Klasik / mahakarya",
        correctAnswer = "Klasik / mahakarya",
        audioToSpeak = "经典",
        pictureOptions = listOf(
            PictureOption("u155_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u155_s1_p1_q3_pc1_opt2", "Klasik / mahakarya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u155_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u155_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u155_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s1_p1_m3_1", "智慧", "zhìhuì", "Kebijaksanaan"),
            MatchPairItem("u155_s1_p1_m3_2", "常识", "chángshí", "Pengetahuan umum"),
            MatchPairItem("u155_s1_p1_m3_3", "经典", "jīngdiǎn", "Klasik / mahakarya")
        )
    ),

    Exercise(
        id = "u155_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kebijaksanaan",
        sentenceWithBlank = "智慧 (________)",
        targetHanzi = "智慧",
        targetPinyin = "zhìhuì",
        correctAnswer = "zhihui",
        keyboardKeys = listOf("z", "h", "i", "u", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "智慧"
    ),

    Exercise(
        id = "u155_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengetahuan umum",
        sentenceWithBlank = "常识 (________)",
        targetHanzi = "常识",
        targetPinyin = "chángshí",
        correctAnswer = "changshi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "常识"
    ),

    Exercise(
        id = "u155_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老人 充满 了 智慧。",
        targetPinyin = "Lǎorén chōngmǎn le zhìhuì.",
        targetTranslation = "Orang tua itu penuh kebijaksanaan.",
        correctAnswer = "Orang tua itu penuh kebijaksanaan.",
        audioToSpeak = "老人充满了智慧。",
        options = listOf(
            "Orang tua itu penuh kebijaksanaan.",
            "Saya sudah menguasai metode ini.",
            "Minggu depan ada pelatihan karyawan.",
            "Anak muda harus banyak belajar keterampilan."
        )
    ),

    Exercise(
        id = "u155_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 生活 常识。",
        targetPinyin = "Zhè shì shēnghuó chángshí.",
        targetTranslation = "Ini adalah pengetahuan umum sehari-hari.",
        correctAnswer = "Ini adalah pengetahuan umum sehari-hari.",
        illustrationRes = 0,
        audioToSpeak = "这是生活常识。",
        options = listOf(
            "Ini adalah pengetahuan umum sehari-hari.",
            "Anak muda harus banyak belajar keterampilan.",
            "Melalui pelatihan, saya menguasai keahlian baru.",
            "Saya pernah pergi ke Shanghai."
        )
    ),

    Exercise(
        id = "u155_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua itu penuh kebijaksanaan.",
        targetHanzi = "老人 充满 了 智慧。",
        targetPinyin = "Lǎorén chōngmǎn le zhìhuì.",
        wordChips = listOf("了:le", "充满:chōngmǎn", "老人:Lǎorén", "智慧。:zhìhuì."),
        correctAnswer = "老人,充满,了,智慧。",
        illustrationRes = 0,
        audioToSpeak = "老人充满了智慧。"
    ),

    Exercise(
        id = "u155_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah pengetahuan umum sehari-hari.",
        targetHanzi = "这 是 生活 常识。",
        targetPinyin = "Zhè shì shēnghuó chángshí.",
        wordChips = listOf("这:Zhè", "常识。:chángshí.", "是:shì", "生活:shēnghuó"),
        correctAnswer = "这,是,生活,常识。",
        audioToSpeak = "这是生活常识。"
    )
)

val bab155Stage1Part2Exercises = listOf(
    Exercise(
        id = "u155_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常识",
        targetPinyin = "chángshí",
        targetTranslation = "Pengetahuan umum",
        correctAnswer = "Pengetahuan umum",
        audioToSpeak = "常识",
        pictureOptions = listOf(
            PictureOption("u155_s1_p2_opt1_1", "Pengetahuan umum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u155_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u155_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u155_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经典",
        targetPinyin = "jīngdiǎn",
        targetTranslation = "Klasik / mahakarya",
        correctAnswer = "Klasik / mahakarya",
        audioToSpeak = "经典",
        pictureOptions = listOf(
            PictureOption("u155_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u155_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u155_s1_p2_opt2_1", "Klasik / mahakarya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u155_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u155_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智慧",
        targetPinyin = "zhìhuì",
        targetTranslation = "Kebijaksanaan",
        correctAnswer = "Kebijaksanaan",
        audioToSpeak = "智慧",
        pictureOptions = listOf(
            PictureOption("u155_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u155_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u155_s1_p2_q3_pc1_opt4", "Kebijaksanaan", "", R.drawable.art_edu_study, true),
            PictureOption("u155_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u155_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s1_p2_m3_1", "智慧", "zhìhuì", "Kebijaksanaan"),
            MatchPairItem("u155_s1_p2_m3_2", "常识", "chángshí", "Pengetahuan umum"),
            MatchPairItem("u155_s1_p2_m3_3", "经典", "jīngdiǎn", "Klasik / mahakarya")
        )
    ),

    Exercise(
        id = "u155_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengetahuan umum",
        sentenceWithBlank = "常识 (________)",
        targetHanzi = "常识",
        targetPinyin = "chángshí",
        correctAnswer = "changshi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "常识"
    ),

    Exercise(
        id = "u155_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Klasik / mahakarya",
        sentenceWithBlank = "经典 (________)",
        targetHanzi = "经典",
        targetPinyin = "jīngdiǎn",
        correctAnswer = "jingdian",
        keyboardKeys = listOf("j", "i", "n", "g", "d", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "经典"
    ),

    Exercise(
        id = "u155_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 是 永远 的 经典。",
        targetPinyin = "Zhèbù diànyǐng shì yǒngyuǎn de jīngdiǎn.",
        targetTranslation = "Film ini adalah mahakarya klasik sepanjang masa.",
        correctAnswer = "Film ini adalah mahakarya klasik sepanjang masa.",
        audioToSpeak = "这部电影是永远的经典。",
        options = listOf(
            "Film ini adalah mahakarya klasik sepanjang masa.",
            "Minggu depan ada pelatihan karyawan.",
            "Anak muda harus banyak belajar keterampilan.",
            "Melalui pelatihan, saya menguasai keahlian baru."
        )
    ),

    Exercise(
        id = "u155_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多读书 可以 增长 我们 的 智慧。",
        targetPinyin = "Duōdúshū kěyǐ zēngzhǎng wǒmen de zhìhuì.",
        targetTranslation = "Banyak membaca bisa menambah kebijaksanaan kita.",
        correctAnswer = "Banyak membaca bisa menambah kebijaksanaan kita.",
        illustrationRes = 0,
        audioToSpeak = "多读书可以增长我们的智慧。",
        options = listOf(
            "Banyak membaca bisa menambah kebijaksanaan kita.",
            "Melalui pelatihan, saya menguasai keahlian baru.",
            "Saya pernah pergi ke Shanghai.",
            "Dia selalu konsisten berolahraga."
        )
    ),

    Exercise(
        id = "u155_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film ini adalah mahakarya klasik sepanjang masa.",
        targetHanzi = "这部 电影 是 永远 的 经典。",
        targetPinyin = "Zhèbù diànyǐng shì yǒngyuǎn de jīngdiǎn.",
        wordChips = listOf("永远:yǒngyuǎn", "是:shì", "的:de", "这部:Zhèbù", "经典。:jīngdiǎn.", "电影:diànyǐng"),
        correctAnswer = "这部,电影,是,永远,的,经典。",
        illustrationRes = 0,
        audioToSpeak = "这部电影是永远的经典。"
    ),

    Exercise(
        id = "u155_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak membaca bisa menambah kebijaksanaan kita.",
        targetHanzi = "多读书 可以 增长 我们 的 智慧。",
        targetPinyin = "Duōdúshū kěyǐ zēngzhǎng wǒmen de zhìhuì.",
        wordChips = listOf("可以:kěyǐ", "的:de", "增长:zēngzhǎng", "智慧。:zhìhuì.", "多读书:Duōdúshū", "我们:wǒmen"),
        correctAnswer = "多读书,可以,增长,我们,的,智慧。",
        audioToSpeak = "多读书可以增长我们的智慧。"
    )
)
