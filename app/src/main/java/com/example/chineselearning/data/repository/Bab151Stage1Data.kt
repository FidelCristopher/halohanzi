package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage1Part1Exercises = listOf(
    Exercise(
        id = "u151_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请集中注意力。",
        targetPinyin = "Qǐng jízhōng zhùyìlì.",
        targetTranslation = "Tolong pusatkan perhatian.",
        dialogueSpeakerText = "他正在专心看书。",
        dialogueSpeakerPinyin = "Tā zhèngzài zhuānxīn kànshū.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("集中:jízhōng", "请:Qǐng", "注意力。:zhùyìlì."),
        correctAnswer = "请,集中,注意力。",
        audioToSpeak = "请集中注意力。"
    ),
    Exercise(
        id = "u151_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他正在专心看书。",
        targetPinyin = "Tā zhèngzài zhuānxīn kànshū.",
        targetTranslation = "Dia sedang tekun membaca buku.",
        dialogueSpeakerText = "请集中注意力。",
        dialogueSpeakerPinyin = "Qǐng jízhōng zhùyìlì.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "专心:zhuānxīn", "他:Tā", "看书。:kànshū."),
        correctAnswer = "他,正在,专心,看书。",
        audioToSpeak = "他正在专心看书。"
    ),
    Exercise(
        id = "u151_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请集中注意力。",
        targetPinyin = "Qǐng jízhōng zhùyìlì.",
        targetTranslation = "Tolong pusatkan perhatian.",
        sentenceWithBlank = "____ 集中 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "注意力。:zhùyìlì.", "集中:jízhōng", "正在:zhèngzài"),
        correctAnswer = "请,注意力。",
        audioToSpeak = "请集中注意力。"
    ),
    Exercise(
        id = "u151_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他正在专心看书。",
        targetPinyin = "Tā zhèngzài zhuānxīn kànshū.",
        targetTranslation = "Dia sedang tekun membaca buku.",
        sentenceWithBlank = "____ 正在 专心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "看书。:kànshū.", "正在:zhèngzài", "专心:zhuānxīn"),
        correctAnswer = "他,看书。",
        audioToSpeak = "他正在专心看书。"
    ),
    Exercise(
        id = "u151_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集中",
        targetPinyin = "jízhōng",
        targetTranslation = "Berkonsentrasi / terpusat",
        correctAnswer = "Berkonsentrasi / terpusat",
        audioToSpeak = "集中",
        pictureOptions = listOf(
            PictureOption("u151_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s1_p1_opt1_1", "Berkonsentrasi / terpusat", "", R.drawable.art_pos_right, true),
            PictureOption("u151_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u151_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u151_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专心",
        targetPinyin = "zhuānxīn",
        targetTranslation = "Tekun / penuh perhatian",
        correctAnswer = "Tekun / penuh perhatian",
        audioToSpeak = "专心",
        pictureOptions = listOf(
            PictureOption("u151_s1_p1_opt2_1", "Tekun / penuh perhatian", "", R.drawable.art_edu_study, true),
            PictureOption("u151_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观察",
        targetPinyin = "guānchá",
        targetTranslation = "Mengamati",
        correctAnswer = "Mengamati",
        audioToSpeak = "观察",
        pictureOptions = listOf(
            PictureOption("u151_s1_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u151_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u151_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u151_s1_p1_q3_pc1_opt4", "Mengamati", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u151_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s1_p1_m3_1", "集中", "jízhōng", "Berkonsentrasi / terpusat"),
            MatchPairItem("u151_s1_p1_m3_2", "专心", "zhuānxīn", "Tekun / penuh perhatian"),
            MatchPairItem("u151_s1_p1_m3_3", "观察", "guānchá", "Mengamati")
        )
    ),

    Exercise(
        id = "u151_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkonsentrasi / terpusat",
        sentenceWithBlank = "集中 (________)",
        targetHanzi = "集中",
        targetPinyin = "jízhōng",
        correctAnswer = "jizhong",
        keyboardKeys = listOf("j", "i", "z", "h", "o", "n", "g", "a", "e", "u", "s", "t"),
        audioToSpeak = "集中"
    ),

    Exercise(
        id = "u151_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tekun / penuh perhatian",
        sentenceWithBlank = "专心 (________)",
        targetHanzi = "专心",
        targetPinyin = "zhuānxīn",
        correctAnswer = "zhuanxin",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "x", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "专心"
    ),

    Exercise(
        id = "u151_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 集中 注意力。",
        targetPinyin = "Qǐng jízhōng zhùyìlì.",
        targetTranslation = "Tolong pusatkan perhatian.",
        correctAnswer = "Tolong pusatkan perhatian.",
        audioToSpeak = "请集中注意力。",
        options = listOf(
            "Tolong pusatkan perhatian.",
            "Ingatan saya sangat mendalam.",
            "Saya memahami perasaanmu.",
            "Dia akhirnya menyadari dirinya salah."
        )
    ),

    Exercise(
        id = "u151_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 正在 专心 看书。",
        targetPinyin = "Tā zhèngzài zhuānxīn kànshū.",
        targetTranslation = "Dia sedang tekun membaca buku.",
        correctAnswer = "Dia sedang tekun membaca buku.",
        illustrationRes = 0,
        audioToSpeak = "他正在专心看书。",
        options = listOf(
            "Dia sedang tekun membaca buku.",
            "Dia akhirnya menyadari dirinya salah.",
            "Kenangan masa kecil membuat hati hangat.",
            "Semua orang sangat sadar diri."
        )
    ),

    Exercise(
        id = "u151_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pusatkan perhatian.",
        targetHanzi = "请 集中 注意力。",
        targetPinyin = "Qǐng jízhōng zhùyìlì.",
        wordChips = listOf("集中:jízhōng", "请:Qǐng", "注意力。:zhùyìlì."),
        correctAnswer = "请,集中,注意力。",
        illustrationRes = 0,
        audioToSpeak = "请集中注意力。"
    ),

    Exercise(
        id = "u151_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang tekun membaca buku.",
        targetHanzi = "他 正在 专心 看书。",
        targetPinyin = "Tā zhèngzài zhuānxīn kànshū.",
        wordChips = listOf("正在:zhèngzài", "专心:zhuānxīn", "他:Tā", "看书。:kànshū."),
        correctAnswer = "他,正在,专心,看书。",
        audioToSpeak = "他正在专心看书。"
    )
)

val bab151Stage1Part2Exercises = listOf(
    Exercise(
        id = "u151_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专心",
        targetPinyin = "zhuānxīn",
        targetTranslation = "Tekun / penuh perhatian",
        correctAnswer = "Tekun / penuh perhatian",
        audioToSpeak = "专心",
        pictureOptions = listOf(
            PictureOption("u151_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s1_p2_opt1_1", "Tekun / penuh perhatian", "", R.drawable.art_edu_study, true),
            PictureOption("u151_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u151_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观察",
        targetPinyin = "guānchá",
        targetTranslation = "Mengamati",
        correctAnswer = "Mengamati",
        audioToSpeak = "观察",
        pictureOptions = listOf(
            PictureOption("u151_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u151_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u151_s1_p2_opt2_1", "Mengamati", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u151_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u151_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集中",
        targetPinyin = "jízhōng",
        targetTranslation = "Berkonsentrasi / terpusat",
        correctAnswer = "Berkonsentrasi / terpusat",
        audioToSpeak = "集中",
        pictureOptions = listOf(
            PictureOption("u151_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s1_p2_q3_pc1_opt1", "Berkonsentrasi / terpusat", "", R.drawable.art_pos_right, true),
            PictureOption("u151_s1_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u151_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u151_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s1_p2_m3_1", "集中", "jízhōng", "Berkonsentrasi / terpusat"),
            MatchPairItem("u151_s1_p2_m3_2", "专心", "zhuānxīn", "Tekun / penuh perhatian"),
            MatchPairItem("u151_s1_p2_m3_3", "观察", "guānchá", "Mengamati")
        )
    ),

    Exercise(
        id = "u151_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tekun / penuh perhatian",
        sentenceWithBlank = "专心 (________)",
        targetHanzi = "专心",
        targetPinyin = "zhuānxīn",
        correctAnswer = "zhuanxin",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "x", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "专心"
    ),

    Exercise(
        id = "u151_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengamati",
        sentenceWithBlank = "观察 (________)",
        targetHanzi = "观察",
        targetPinyin = "guānchá",
        correctAnswer = "guancha",
        keyboardKeys = listOf("g", "u", "a", "n", "c", "h", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "观察"
    ),

    Exercise(
        id = "u151_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 仔细 观察 周围 环境。",
        targetPinyin = "Wǒmen yào zǐxì guānchá zhōuwéi huánjìng.",
        targetTranslation = "Kita harus mengamati lingkungan sekitar dengan teliti.",
        correctAnswer = "Kita harus mengamati lingkungan sekitar dengan teliti.",
        audioToSpeak = "我们要仔细观察周围环境。",
        options = listOf(
            "Kita harus mengamati lingkungan sekitar dengan teliti.",
            "Saya memahami perasaanmu.",
            "Dia akhirnya menyadari dirinya salah.",
            "Kenangan masa kecil membuat hati hangat."
        )
    ),

    Exercise(
        id = "u151_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "上课 时 必须 专心 听讲。",
        targetPinyin = "Shàngkè shí bìxū zhuānxīn tīngjiǎng.",
        targetTranslation = "Saat kelas harus penuh perhatian mendengarkan.",
        correctAnswer = "Saat kelas harus penuh perhatian mendengarkan.",
        illustrationRes = 0,
        audioToSpeak = "上课时必须专心听讲。",
        options = listOf(
            "Saat kelas harus penuh perhatian mendengarkan.",
            "Kenangan masa kecil membuat hati hangat.",
            "Semua orang sangat sadar diri.",
            "Tolong konfirmasi waktunya sebentar."
        )
    ),

    Exercise(
        id = "u151_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengamati lingkungan sekitar dengan teliti.",
        targetHanzi = "我们 要 仔细 观察 周围 环境。",
        targetPinyin = "Wǒmen yào zǐxì guānchá zhōuwéi huánjìng.",
        wordChips = listOf("要:yào", "环境。:huánjìng.", "观察:guānchá", "周围:zhōuwéi", "仔细:zǐxì", "我们:Wǒmen"),
        correctAnswer = "我们,要,仔细,观察,周围,环境。",
        illustrationRes = 0,
        audioToSpeak = "我们要仔细观察周围环境。"
    ),

    Exercise(
        id = "u151_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat kelas harus penuh perhatian mendengarkan.",
        targetHanzi = "上课 时 必须 专心 听讲。",
        targetPinyin = "Shàngkè shí bìxū zhuānxīn tīngjiǎng.",
        wordChips = listOf("专心:zhuānxīn", "时:shí", "上课:Shàngkè", "必须:bìxū", "听讲。:tīngjiǎng."),
        correctAnswer = "上课,时,必须,专心,听讲。",
        audioToSpeak = "上课时必须专心听讲。"
    )
)
