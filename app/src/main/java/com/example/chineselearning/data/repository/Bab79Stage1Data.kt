package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage1Part1Exercises = listOf(
    Exercise(
        id = "u79_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢学科学。",
        targetPinyin = "Wǒ xǐhuan xué kēxué.",
        targetTranslation = "Saya suka belajar sains.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("科学。:kēxué.", "我:Wǒ", "学:xué", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,学,科学。",
        audioToSpeak = "我喜欢学科学。"
    ),
    Exercise(
        id = "u79_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现代科技发展很快。",
        targetPinyin = "Xiàndài kējì fāzhǎn hěn kuài.",
        targetTranslation = "Sains dan teknologi modern berkembang sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "科技:kējì", "现代:Xiàndài", "发展:fāzhǎn", "快。:kuài."),
        correctAnswer = "现代,科技,发展,很,快。",
        audioToSpeak = "现代科技发展很快。"
    ),
    Exercise(
        id = "u79_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢学科学。",
        targetPinyin = "Wǒ xǐhuan xué kēxué.",
        targetTranslation = "Saya suka belajar sains.",
        sentenceWithBlank = "____ 喜欢 学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "科学。:kēxué.", "学:xué", "喜欢:xǐhuan"),
        correctAnswer = "我,科学。",
        audioToSpeak = "我喜欢学科学。"
    ),
    Exercise(
        id = "u79_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现代科技发展很快。",
        targetPinyin = "Xiàndài kējì fāzhǎn hěn kuài.",
        targetTranslation = "Sains dan teknologi modern berkembang sangat cepat.",
        sentenceWithBlank = "____ 科技 发展 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现代:Xiàndài", "快。:kuài.", "很:hěn", "科技:kējì"),
        correctAnswer = "现代,快。",
        audioToSpeak = "现代科技发展很快。"
    ),
    Exercise(
        id = "u79_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科学",
        targetPinyin = "kēxué",
        targetTranslation = "Sains / ilmiah",
        correctAnswer = "Sains / ilmiah",
        audioToSpeak = "科学",
        pictureOptions = listOf(
            PictureOption("u79_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u79_s1_p1_opt1_1", "Sains / ilmiah", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u79_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技术",
        targetPinyin = "jìshù",
        targetTranslation = "Teknologi / teknik",
        correctAnswer = "Teknologi / teknik",
        audioToSpeak = "技术",
        pictureOptions = listOf(
            PictureOption("u79_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u79_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u79_s1_p1_opt2_1", "Teknologi / teknik", "", R.drawable.art_digi_internet, true),
            PictureOption("u79_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u79_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科技",
        targetPinyin = "kējì",
        targetTranslation = "Sains & teknologi",
        correctAnswer = "Sains & teknologi",
        audioToSpeak = "科技",
        pictureOptions = listOf(
            PictureOption("u79_s1_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u79_s1_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u79_s1_p1_q3_pc1_opt4", "Sains & teknologi", "", R.drawable.art_digi_internet, true),
            PictureOption("u79_s1_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u79_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s1_p1_m3_1", "科学", "kēxué", "Sains / ilmiah"),
            MatchPairItem("u79_s1_p1_m3_2", "技术", "jìshù", "Teknologi / teknik"),
            MatchPairItem("u79_s1_p1_m3_3", "科技", "kējì", "Sains & teknologi")
        )
    ),

    Exercise(
        id = "u79_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sains / ilmiah",
        sentenceWithBlank = "科学 (________)",
        targetHanzi = "科学",
        targetPinyin = "kēxué",
        correctAnswer = "kexue",
        keyboardKeys = listOf("k", "e", "x", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "科学"
    ),

    Exercise(
        id = "u79_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Teknologi / teknik",
        sentenceWithBlank = "技术 (________)",
        targetHanzi = "技术",
        targetPinyin = "jìshù",
        correctAnswer = "jishu",
        keyboardKeys = listOf("j", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "技术"
    ),

    Exercise(
        id = "u79_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 学 科学。",
        targetPinyin = "Wǒ xǐhuan xué kēxué.",
        targetTranslation = "Saya suka belajar sains.",
        correctAnswer = "Saya suka belajar sains.",
        audioToSpeak = "我喜欢学科学。",
        options = listOf(
            "Saya suka belajar sains.",
            "Dasar bahasa Mandarin sangat penting.",
            "Pekerjaan pada dasarnya sudah selesai.",
            "Perusahaan tahun depan akan meluncurkan ponsel baru."
        )
    ),

    Exercise(
        id = "u79_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现代 科技 发展 很 快。",
        targetPinyin = "Xiàndài kējì fāzhǎn hěn kuài.",
        targetTranslation = "Sains dan teknologi modern berkembang sangat cepat.",
        correctAnswer = "Sains dan teknologi modern berkembang sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "现代科技发展很快。",
        options = listOf(
            "Sains dan teknologi modern berkembang sangat cepat.",
            "Perusahaan tahun depan akan meluncurkan ponsel baru.",
            "Dia pada dasarnya pergi lari setiap hari.",
            "Tolong kembali dalam tiga hari."
        )
    ),

    Exercise(
        id = "u79_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka belajar sains.",
        targetHanzi = "我 喜欢 学 科学。",
        targetPinyin = "Wǒ xǐhuan xué kēxué.",
        wordChips = listOf("科学。:kēxué.", "我:Wǒ", "学:xué", "喜欢:xǐhuan"),
        correctAnswer = "我,喜欢,学,科学。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢学科学。"
    ),

    Exercise(
        id = "u79_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sains dan teknologi modern berkembang sangat cepat.",
        targetHanzi = "现代 科技 发展 很 快。",
        targetPinyin = "Xiàndài kējì fāzhǎn hěn kuài.",
        wordChips = listOf("很:hěn", "科技:kējì", "现代:Xiàndài", "发展:fāzhǎn", "快。:kuài."),
        correctAnswer = "现代,科技,发展,很,快。",
        audioToSpeak = "现代科技发展很快。"
    )
)

val bab79Stage1Part2Exercises = listOf(
    Exercise(
        id = "u79_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技术",
        targetPinyin = "jìshù",
        targetTranslation = "Teknologi / teknik",
        correctAnswer = "Teknologi / teknik",
        audioToSpeak = "技术",
        pictureOptions = listOf(
            PictureOption("u79_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u79_s1_p2_opt1_1", "Teknologi / teknik", "", R.drawable.art_digi_internet, true),
            PictureOption("u79_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u79_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科技",
        targetPinyin = "kējì",
        targetTranslation = "Sains & teknologi",
        correctAnswer = "Sains & teknologi",
        audioToSpeak = "科技",
        pictureOptions = listOf(
            PictureOption("u79_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u79_s1_p2_opt2_1", "Sains & teknologi", "", R.drawable.art_digi_internet, true),
            PictureOption("u79_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u79_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u79_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科学",
        targetPinyin = "kēxué",
        targetTranslation = "Sains / ilmiah",
        correctAnswer = "Sains / ilmiah",
        audioToSpeak = "科学",
        pictureOptions = listOf(
            PictureOption("u79_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u79_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s1_p2_q3_pc1_opt3", "Sains / ilmiah", "", R.drawable.art_edu_study, true),
            PictureOption("u79_s1_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u79_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s1_p2_m3_1", "科学", "kēxué", "Sains / ilmiah"),
            MatchPairItem("u79_s1_p2_m3_2", "技术", "jìshù", "Teknologi / teknik"),
            MatchPairItem("u79_s1_p2_m3_3", "科技", "kējì", "Sains & teknologi")
        )
    ),

    Exercise(
        id = "u79_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Teknologi / teknik",
        sentenceWithBlank = "技术 (________)",
        targetHanzi = "技术",
        targetPinyin = "jìshù",
        correctAnswer = "jishu",
        keyboardKeys = listOf("j", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "技术"
    ),

    Exercise(
        id = "u79_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sains & teknologi",
        sentenceWithBlank = "科技 (________)",
        targetHanzi = "科技",
        targetPinyin = "kējì",
        correctAnswer = "keji",
        keyboardKeys = listOf("k", "e", "j", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "科技"
    ),

    Exercise(
        id = "u79_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 电脑 技术 非常 好。",
        targetPinyin = "Tā de diànnǎo jìshù fēicháng hǎo.",
        targetTranslation = "Keahlian komputernya sangat bagus.",
        correctAnswer = "Keahlian komputernya sangat bagus.",
        audioToSpeak = "他的电脑技术非常好。",
        options = listOf(
            "Keahlian komputernya sangat bagus.",
            "Pekerjaan pada dasarnya sudah selesai.",
            "Perusahaan tahun depan akan meluncurkan ponsel baru.",
            "Dia pada dasarnya pergi lari setiap hari."
        )
    ),

    Exercise(
        id = "u79_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这种 方法 很 科学 也 实用。",
        targetPinyin = "Zhèzhǒng fāngfǎ hěn kēxué yě shíyòng.",
        targetTranslation = "Cara ini sangat ilmiah dan juga praktis.",
        correctAnswer = "Cara ini sangat ilmiah dan juga praktis.",
        illustrationRes = 0,
        audioToSpeak = "这种方法很科学也实用。",
        options = listOf(
            "Cara ini sangat ilmiah dan juga praktis.",
            "Dia pada dasarnya pergi lari setiap hari.",
            "Tolong kembali dalam tiga hari.",
            "Jumlah buku-buku ini sangat banyak."
        )
    ),

    Exercise(
        id = "u79_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keahlian komputernya sangat bagus.",
        targetHanzi = "他 的 电脑 技术 非常 好。",
        targetPinyin = "Tā de diànnǎo jìshù fēicháng hǎo.",
        wordChips = listOf("非常:fēicháng", "他:Tā", "好。:hǎo.", "技术:jìshù", "电脑:diànnǎo", "的:de"),
        correctAnswer = "他,的,电脑,技术,非常,好。",
        illustrationRes = 0,
        audioToSpeak = "他的电脑技术非常好。"
    ),

    Exercise(
        id = "u79_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara ini sangat ilmiah dan juga praktis.",
        targetHanzi = "这种 方法 很 科学 也 实用。",
        targetPinyin = "Zhèzhǒng fāngfǎ hěn kēxué yě shíyòng.",
        wordChips = listOf("科学:kēxué", "实用。:shíyòng.", "也:yě", "方法:fāngfǎ", "这种:Zhèzhǒng", "很:hěn"),
        correctAnswer = "这种,方法,很,科学,也,实用。",
        audioToSpeak = "这种方法很科学也实用。"
    )
)
