package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage7Part1Exercises = listOf(
    Exercise(
        id = "u184_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气逐渐变冷。",
        targetPinyin = "Tiānqì zhújiàn biàn lěng.",
        targetTranslation = "Cuaca perlahan-lahan menjadi dingin.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("冷。:lěng.", "天气:Tiānqì", "变:biàn", "逐渐:zhújiàn"),
        correctAnswer = "天气,逐渐,变,冷。",
        audioToSpeak = "天气逐渐变冷。"
    ),
    Exercise(
        id = "u184_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天学第三单元。",
        targetPinyin = "Jīntiān xué dì sān dānyuán.",
        targetTranslation = "Hari ini belajar unit ketiga.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学:xué", "单元。:dānyuán.", "第:dì", "三:sān", "今天:Jīntiān"),
        correctAnswer = "今天,学,第,三,单元。",
        audioToSpeak = "今天学第三单元。"
    ),
    Exercise(
        id = "u184_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气逐渐变冷。",
        targetPinyin = "Tiānqì zhújiàn biàn lěng.",
        targetTranslation = "Cuaca perlahan-lahan menjadi dingin.",
        sentenceWithBlank = "____ 逐渐 变 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "冷。:lěng.", "变:biàn", "逐渐:zhújiàn"),
        correctAnswer = "天气,冷。",
        audioToSpeak = "天气逐渐变冷。"
    ),
    Exercise(
        id = "u184_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天学第三单元。",
        targetPinyin = "Jīntiān xué dì sān dānyuán.",
        targetTranslation = "Hari ini belajar unit ketiga.",
        sentenceWithBlank = "____ 学 第 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "单元。:dānyuán.", "学:xué", "第:dì"),
        correctAnswer = "今天,单元。",
        audioToSpeak = "今天学第三单元。"
    ),
    Exercise(
        id = "u184_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单元",
        targetPinyin = "dānyuán",
        targetTranslation = "unit, bab, blok",
        correctAnswer = "unit, bab, blok",
        audioToSpeak = "单元",
        pictureOptions = listOf(
            PictureOption("u184_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u184_s7_p1_opt1_1", "unit, bab, blok", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u184_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逐渐",
        targetPinyin = "zhújiàn",
        targetTranslation = "perlahan-lahan",
        correctAnswer = "perlahan-lahan",
        audioToSpeak = "逐渐",
        pictureOptions = listOf(
            PictureOption("u184_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s7_p1_opt2_1", "perlahan-lahan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u184_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u184_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u184_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s7_p1_m3_1", "单元", "dānyuán", "unit, bab, blok"),
            MatchPairItem("u184_s7_p1_m3_2", "逐渐", "zhújiàn", "perlahan-lahan")
        )
    ),

    Exercise(
        id = "u184_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit, bab, blok",
        sentenceWithBlank = "单元 (________)",
        targetHanzi = "单元",
        targetPinyin = "dānyuán",
        correctAnswer = "danyuan",
        keyboardKeys = listOf("d", "a", "n", "y", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "单元"
    ),

    Exercise(
        id = "u184_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perlahan-lahan",
        sentenceWithBlank = "逐渐 (________)",
        targetHanzi = "逐渐",
        targetPinyin = "zhújiàn",
        correctAnswer = "zhujian",
        keyboardKeys = listOf("z", "h", "u", "j", "i", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "逐渐"
    ),

    Exercise(
        id = "u184_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 逐渐 变 冷。",
        targetPinyin = "Tiānqì zhújiàn biàn lěng.",
        targetTranslation = "Cuaca perlahan-lahan menjadi dingin.",
        correctAnswer = "Cuaca perlahan-lahan menjadi dingin.",
        audioToSpeak = "天气逐渐变冷。",
        options = listOf(
            "Cuaca perlahan-lahan menjadi dingin.",
            "Tarian yang ia bawakan sangat anggun.",
            "Ia kekurangan pengalaman kerja.",
            "Saya berutang sepuluh yuan padanya."
        )
    ),

    Exercise(
        id = "u184_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 学 第 三 单元。",
        targetPinyin = "Jīntiān xué dì sān dānyuán.",
        targetTranslation = "Hari ini belajar unit ketiga.",
        correctAnswer = "Hari ini belajar unit ketiga.",
        illustrationRes = 0,
        audioToSpeak = "今天学第三单元。",
        options = listOf(
            "Hari ini belajar unit ketiga.",
            "Sebagian besar toko di sini buka pukul delapan.",
            "Cuaca perlahan-lahan menjadi dingin.",
            "Ia perlahan-lahan terbiasa dengan tempat ini."
        )
    ),

    Exercise(
        id = "u184_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca perlahan-lahan menjadi dingin.",
        targetHanzi = "天气 逐渐 变 冷。",
        targetPinyin = "Tiānqì zhújiàn biàn lěng.",
        wordChips = listOf("冷。:lěng.", "天气:Tiānqì", "变:biàn", "逐渐:zhújiàn"),
        correctAnswer = "天气,逐渐,变,冷。",
        illustrationRes = 0,
        audioToSpeak = "天气逐渐变冷。"
    ),

    Exercise(
        id = "u184_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini belajar unit ketiga.",
        targetHanzi = "今天 学 第 三 单元。",
        targetPinyin = "Jīntiān xué dì sān dānyuán.",
        wordChips = listOf("学:xué", "单元。:dānyuán.", "第:dì", "三:sān", "今天:Jīntiān"),
        correctAnswer = "今天,学,第,三,单元。",
        audioToSpeak = "今天学第三单元。"
    )
)

val bab184Stage7Part2Exercises = listOf(
    Exercise(
        id = "u184_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逐渐",
        targetPinyin = "zhújiàn",
        targetTranslation = "perlahan-lahan",
        correctAnswer = "perlahan-lahan",
        audioToSpeak = "逐渐",
        pictureOptions = listOf(
            PictureOption("u184_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s7_p2_opt1_1", "perlahan-lahan", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u184_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单元",
        targetPinyin = "dānyuán",
        targetTranslation = "unit, bab, blok",
        correctAnswer = "unit, bab, blok",
        audioToSpeak = "单元",
        pictureOptions = listOf(
            PictureOption("u184_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s7_p2_q2_pc1_opt4", "unit, bab, blok", "", R.drawable.art_edu_notebook, true),
            PictureOption("u184_s7_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u184_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s7_p2_m2_1", "单元", "dānyuán", "unit, bab, blok"),
            MatchPairItem("u184_s7_p2_m2_2", "逐渐", "zhújiàn", "perlahan-lahan")
        )
    ),

    Exercise(
        id = "u184_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perlahan-lahan",
        sentenceWithBlank = "逐渐 (________)",
        targetHanzi = "逐渐",
        targetPinyin = "zhújiàn",
        correctAnswer = "zhujian",
        keyboardKeys = listOf("z", "h", "u", "j", "i", "a", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "逐渐"
    ),

    Exercise(
        id = "u184_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 逐渐 习惯 了 这 里。",
        targetPinyin = "Tā zhújiàn xíguàn le zhè lǐ.",
        targetTranslation = "Ia perlahan-lahan terbiasa dengan tempat ini.",
        correctAnswer = "Ia perlahan-lahan terbiasa dengan tempat ini.",
        audioToSpeak = "他逐渐习惯了这里。",
        options = listOf(
            "Ia perlahan-lahan terbiasa dengan tempat ini.",
            "Ia kekurangan pengalaman kerja.",
            "Saya berutang sepuluh yuan padanya.",
            "Setiap orang memiliki kekurangannya sendiri."
        )
    ),

    Exercise(
        id = "u184_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 住 在 一 单元 三楼。",
        targetPinyin = "Wǒ zhù zài yī dānyuán sānlóu.",
        targetTranslation = "Saya tinggal di blok satu lantai tiga.",
        correctAnswer = "Saya tinggal di blok satu lantai tiga.",
        illustrationRes = 0,
        audioToSpeak = "我住在一单元三楼。",
        options = listOf(
            "Saya tinggal di blok satu lantai tiga.",
            "Cuaca perlahan-lahan menjadi dingin.",
            "Hari ini belajar unit ketiga.",
            "Ia perlahan-lahan terbiasa dengan tempat ini."
        )
    ),

    Exercise(
        id = "u184_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia perlahan-lahan terbiasa dengan tempat ini.",
        targetHanzi = "他 逐渐 习惯 了 这 里。",
        targetPinyin = "Tā zhújiàn xíguàn le zhè lǐ.",
        wordChips = listOf("里。:lǐ.", "这:zhè", "了:le", "逐渐:zhújiàn", "他:Tā", "习惯:xíguàn"),
        correctAnswer = "他,逐渐,习惯,了,这,里。",
        illustrationRes = 0,
        audioToSpeak = "他逐渐习惯了这里。"
    ),

    Exercise(
        id = "u184_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tinggal di blok satu lantai tiga.",
        targetHanzi = "我 住 在 一 单元 三楼。",
        targetPinyin = "Wǒ zhù zài yī dānyuán sānlóu.",
        wordChips = listOf("一:yī", "单元:dānyuán", "在:zài", "住:zhù", "三楼。:sānlóu.", "我:Wǒ"),
        correctAnswer = "我,住,在,一,单元,三楼。",
        audioToSpeak = "我住在一单元三楼。"
    )
)
