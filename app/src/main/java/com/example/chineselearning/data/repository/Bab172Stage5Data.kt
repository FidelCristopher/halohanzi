package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage5Part1Exercises = listOf(
    Exercise(
        id = "u172_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢现代音乐。",
        targetPinyin = "Wǒ xǐhuan xiàndài yīnyuè.",
        targetTranslation = "Saya suka musik modern.",
        dialogueSpeakerText = "这座城市很现代化。",
        dialogueSpeakerPinyin = "Zhèzuò chéngshì hěn xiàndàihuà.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("现代:xiàndài", "我:Wǒ", "喜欢:xǐhuan", "音乐。:yīnyuè."),
        correctAnswer = "我,喜欢,现代,音乐。",
        audioToSpeak = "我喜欢现代音乐。"
    ),
    Exercise(
        id = "u172_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市很现代化。",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndàihuà.",
        targetTranslation = "Kota ini sangat modern.",
        dialogueSpeakerText = "我喜欢现代音乐。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan xiàndài yīnyuè.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("城市:chéngshì", "很:hěn", "这座:Zhèzuò", "现代化。:xiàndàihuà."),
        correctAnswer = "这座,城市,很,现代化。",
        audioToSpeak = "这座城市很现代化。"
    ),
    Exercise(
        id = "u172_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢现代音乐。",
        targetPinyin = "Wǒ xǐhuan xiàndài yīnyuè.",
        targetTranslation = "Saya suka musik modern.",
        sentenceWithBlank = "____ 喜欢 现代 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "音乐。:yīnyuè.", "现代:xiàndài", "喜欢:xǐhuan"),
        correctAnswer = "我,音乐。",
        audioToSpeak = "我喜欢现代音乐。"
    ),
    Exercise(
        id = "u172_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市很现代化。",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndàihuà.",
        targetTranslation = "Kota ini sangat modern.",
        sentenceWithBlank = "____ 城市 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "现代化。:xiàndàihuà.", "城市:chéngshì", "很:hěn"),
        correctAnswer = "这座,现代化。",
        audioToSpeak = "这座城市很现代化。"
    ),
    Exercise(
        id = "u172_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近代",
        targetPinyin = "jìndài",
        targetTranslation = "Zaman modern awal",
        correctAnswer = "Zaman modern awal",
        audioToSpeak = "近代",
        pictureOptions = listOf(
            PictureOption("u172_s5_p1_opt1_1", "Zaman modern awal", "", R.drawable.art_pos_front, true),
            PictureOption("u172_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u172_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u172_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现代",
        targetPinyin = "xiàndài",
        targetTranslation = "Zaman modern / modern",
        correctAnswer = "Zaman modern / modern",
        audioToSpeak = "现代",
        pictureOptions = listOf(
            PictureOption("u172_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u172_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u172_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u172_s5_p1_opt2_1", "Zaman modern / modern", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u172_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现代化",
        targetPinyin = "xiàndàihuà",
        targetTranslation = "Modernisasi",
        correctAnswer = "Modernisasi",
        audioToSpeak = "现代化",
        pictureOptions = listOf(
            PictureOption("u172_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u172_s5_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s5_p1_q3_pc1_opt3", "Modernisasi", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u172_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s5_p1_m3_1", "近代", "jìndài", "Zaman modern awal"),
            MatchPairItem("u172_s5_p1_m3_2", "现代", "xiàndài", "Zaman modern / modern"),
            MatchPairItem("u172_s5_p1_m3_3", "现代化", "xiàndàihuà", "Modernisasi")
        )
    ),

    Exercise(
        id = "u172_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Zaman modern awal",
        sentenceWithBlank = "近代 (________)",
        targetHanzi = "近代",
        targetPinyin = "jìndài",
        correctAnswer = "jindai",
        keyboardKeys = listOf("j", "i", "n", "d", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近代"
    ),

    Exercise(
        id = "u172_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Zaman modern / modern",
        sentenceWithBlank = "现代 (________)",
        targetHanzi = "现代",
        targetPinyin = "xiàndài",
        correctAnswer = "xiandai",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "现代"
    ),

    Exercise(
        id = "u172_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 现代 音乐。",
        targetPinyin = "Wǒ xǐhuan xiàndài yīnyuè.",
        targetTranslation = "Saya suka musik modern.",
        correctAnswer = "Saya suka musik modern.",
        audioToSpeak = "我喜欢现代音乐。",
        options = listOf(
            "Saya suka musik modern.",
            "Tolong serahkan buku itu kepada guru.",
            "Upacara penutupannya sangat meriah.",
            "Semua orang memanggilnya guru."
        )
    ),

    Exercise(
        id = "u172_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这座 城市 很 现代化。",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndàihuà.",
        targetTranslation = "Kota ini sangat modern.",
        correctAnswer = "Kota ini sangat modern.",
        illustrationRes = 0,
        audioToSpeak = "这座城市很现代化。",
        options = listOf(
            "Kota ini sangat modern.",
            "Saya sedang belajar sejarah modern awal Tiongkok.",
            "Masyarakat modern berkembang dengan sangat cepat.",
            "Waktunya sudah dipersingkat banyak."
        )
    ),

    Exercise(
        id = "u172_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka musik modern.",
        targetHanzi = "我 喜欢 现代 音乐。",
        targetPinyin = "Wǒ xǐhuan xiàndài yīnyuè.",
        wordChips = listOf("现代:xiàndài", "我:Wǒ", "喜欢:xǐhuan", "音乐。:yīnyuè."),
        correctAnswer = "我,喜欢,现代,音乐。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢现代音乐。"
    ),

    Exercise(
        id = "u172_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota ini sangat modern.",
        targetHanzi = "这座 城市 很 现代化。",
        targetPinyin = "Zhèzuò chéngshì hěn xiàndàihuà.",
        wordChips = listOf("城市:chéngshì", "很:hěn", "这座:Zhèzuò", "现代化。:xiàndàihuà."),
        correctAnswer = "这座,城市,很,现代化。",
        audioToSpeak = "这座城市很现代化。"
    )
)

val bab172Stage5Part2Exercises = listOf(
    Exercise(
        id = "u172_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现代",
        targetPinyin = "xiàndài",
        targetTranslation = "Zaman modern / modern",
        correctAnswer = "Zaman modern / modern",
        audioToSpeak = "现代",
        pictureOptions = listOf(
            PictureOption("u172_s5_p2_opt1_1", "Zaman modern / modern", "", R.drawable.art_log_question, true),
            PictureOption("u172_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u172_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现代化",
        targetPinyin = "xiàndàihuà",
        targetTranslation = "Modernisasi",
        correctAnswer = "Modernisasi",
        audioToSpeak = "现代化",
        pictureOptions = listOf(
            PictureOption("u172_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u172_s5_p2_opt2_1", "Modernisasi", "", R.drawable.art_cal_today, true),
            PictureOption("u172_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u172_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近代",
        targetPinyin = "jìndài",
        targetTranslation = "Zaman modern awal",
        correctAnswer = "Zaman modern awal",
        audioToSpeak = "近代",
        pictureOptions = listOf(
            PictureOption("u172_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u172_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s5_p2_q3_pc1_opt4", "Zaman modern awal", "", R.drawable.art_pos_front, true),
            PictureOption("u172_s5_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u172_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s5_p2_m3_1", "近代", "jìndài", "Zaman modern awal"),
            MatchPairItem("u172_s5_p2_m3_2", "现代", "xiàndài", "Zaman modern / modern"),
            MatchPairItem("u172_s5_p2_m3_3", "现代化", "xiàndàihuà", "Modernisasi")
        )
    ),

    Exercise(
        id = "u172_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Zaman modern / modern",
        sentenceWithBlank = "现代 (________)",
        targetHanzi = "现代",
        targetPinyin = "xiàndài",
        correctAnswer = "xiandai",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "现代"
    ),

    Exercise(
        id = "u172_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Modernisasi",
        sentenceWithBlank = "现代化 (________)",
        targetHanzi = "现代化",
        targetPinyin = "xiàndàihuà",
        correctAnswer = "xiandaihua",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "h", "u", "e", "o", "g", "s", "t"),
        audioToSpeak = "现代化"
    ),

    Exercise(
        id = "u172_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 学习 中国 近代 历史。",
        targetPinyin = "Wǒ zài xuéxí Zhōngguó jìndài lìshǐ.",
        targetTranslation = "Saya sedang belajar sejarah modern awal Tiongkok.",
        correctAnswer = "Saya sedang belajar sejarah modern awal Tiongkok.",
        audioToSpeak = "我在学习中国近代历史。",
        options = listOf(
            "Saya sedang belajar sejarah modern awal Tiongkok.",
            "Upacara penutupannya sangat meriah.",
            "Semua orang memanggilnya guru.",
            "Kepala sekolah menyampaikan pidato pada upacara penutupan."
        )
    ),

    Exercise(
        id = "u172_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现代 社会 发展 得 非常 快。",
        targetPinyin = "Xiàndài shèhuì fāzhǎn de fēicháng kuài.",
        targetTranslation = "Masyarakat modern berkembang dengan sangat cepat.",
        correctAnswer = "Masyarakat modern berkembang dengan sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "现代社会发展得非常快。",
        options = listOf(
            "Masyarakat modern berkembang dengan sangat cepat.",
            "Saya sedang belajar sejarah modern awal Tiongkok.",
            "Waktunya sudah dipersingkat banyak.",
            "Ini adalah pola yang baru."
        )
    ),

    Exercise(
        id = "u172_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang belajar sejarah modern awal Tiongkok.",
        targetHanzi = "我 在 学习 中国 近代 历史。",
        targetPinyin = "Wǒ zài xuéxí Zhōngguó jìndài lìshǐ.",
        wordChips = listOf("学习:xuéxí", "近代:jìndài", "我:Wǒ", "中国:Zhōngguó", "历史。:lìshǐ.", "在:zài"),
        correctAnswer = "我,在,学习,中国,近代,历史。",
        illustrationRes = 0,
        audioToSpeak = "我在学习中国近代历史。"
    ),

    Exercise(
        id = "u172_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat modern berkembang dengan sangat cepat.",
        targetHanzi = "现代 社会 发展 得 非常 快。",
        targetPinyin = "Xiàndài shèhuì fāzhǎn de fēicháng kuài.",
        wordChips = listOf("发展:fāzhǎn", "快。:kuài.", "社会:shèhuì", "现代:Xiàndài", "得:de", "非常:fēicháng"),
        correctAnswer = "现代,社会,发展,得,非常,快。",
        audioToSpeak = "现代社会发展得非常快。"
    )
)
