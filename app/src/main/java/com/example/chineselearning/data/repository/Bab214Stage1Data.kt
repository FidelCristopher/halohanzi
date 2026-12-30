package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab214Stage1Part1Exercises = listOf(
    Exercise(
        id = "u214_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐出门参加婚礼前化了淡妆化妆",
        targetPinyin = "Jiějie chūmén cānjiā hūnlǐ qián huàle dànzhuāng huàzhuāng",
        targetTranslation = "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan.",
        dialogueSpeakerText = "这本纪念册印刷得非常精美",
        dialogueSpeakerPinyin = "Zhè běn jìniàncè yìnshuā de fēicháng jīngměi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("化妆:huàzhuāng", "姐姐:Jiějie", "出门:chūmén", "前:qián", "化了:huàle", "参加:cānjiā", "淡妆:dànzhuāng", "婚礼:hūnlǐ"),
        correctAnswer = "姐姐,出门,参加,婚礼,前,化了,淡妆,化妆",
        audioToSpeak = "姐姐出门参加婚礼前化了淡妆化妆"
    ),
    Exercise(
        id = "u214_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本纪念册印刷得非常精美",
        targetPinyin = "Zhè běn jìniàncè yìnshuā de fēicháng jīngměi",
        targetTranslation = "Buku kenangan ini dicetak sangat indah.",
        dialogueSpeakerText = "姐姐出门参加婚礼前化了淡妆化妆",
        dialogueSpeakerPinyin = "Jiějie chūmén cānjiā hūnlǐ qián huàle dànzhuāng huàzhuāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "非常:fēicháng", "精美:jīngměi", "纪念册:jìniàncè", "印刷:yìnshuā", "本:běn", "得:de"),
        correctAnswer = "这,本,纪念册,印刷,得,非常,精美",
        audioToSpeak = "这本纪念册印刷得非常精美"
    ),
    Exercise(
        id = "u214_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐出门参加婚礼前化了淡妆化妆",
        targetPinyin = "Jiějie chūmén cānjiā hūnlǐ qián huàle dànzhuāng huàzhuāng",
        targetTranslation = "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan.",
        sentenceWithBlank = "____ 出门 参加 婚礼 前 化了 淡妆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "化妆:huàzhuāng", "出门:chūmén", "前:qián"),
        correctAnswer = "姐姐,化妆",
        audioToSpeak = "姐姐出门参加婚礼前化了淡妆化妆"
    ),
    Exercise(
        id = "u214_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本纪念册印刷得非常精美",
        targetPinyin = "Zhè běn jìniàncè yìnshuā de fēicháng jīngměi",
        targetTranslation = "Buku kenangan ini dicetak sangat indah.",
        sentenceWithBlank = "____ 本 纪念册 印刷 得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "精美:jīngměi", "非常:fēicháng", "纪念册:jìniàncè"),
        correctAnswer = "这,精美",
        audioToSpeak = "这本纪念册印刷得非常精美"
    ),
    Exercise(
        id = "u214_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化妆",
        targetPinyin = "huàzhuāng",
        targetTranslation = "berdandan / merias wajah",
        correctAnswer = "berdandan / merias wajah",
        audioToSpeak = "化妆",
        pictureOptions = listOf(
            PictureOption("u214_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u214_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u214_s1_p1_opt1_1", "berdandan / merias wajah", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u214_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精美",
        targetPinyin = "jīngměi",
        targetTranslation = "indah sekali / elok",
        correctAnswer = "indah sekali / elok",
        audioToSpeak = "精美",
        pictureOptions = listOf(
            PictureOption("u214_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u214_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u214_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u214_s1_p1_opt2_1", "indah sekali / elok", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u214_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精致",
        targetPinyin = "jīngzhì",
        targetTranslation = "halus / detail rapi / elegan",
        correctAnswer = "halus / detail rapi / elegan",
        audioToSpeak = "精致",
        pictureOptions = listOf(
            PictureOption("u214_s1_p1_q3_pc1_opt2", "halus / detail rapi / elegan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u214_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u214_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u214_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u214_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s1_p1_m3_1", "化妆", "huàzhuāng", "berdandan / merias wajah"),
            MatchPairItem("u214_s1_p1_m3_2", "精美", "jīngměi", "indah sekali / elok"),
            MatchPairItem("u214_s1_p1_m3_3", "精致", "jīngzhì", "halus / detail rapi / elegan")
        )
    ),

    Exercise(
        id = "u214_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdandan / merias wajah",
        sentenceWithBlank = "化妆 (________)",
        targetHanzi = "化妆",
        targetPinyin = "huàzhuāng",
        correctAnswer = "huazhuang",
        keyboardKeys = listOf("h", "u", "a", "z", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "化妆"
    ),

    Exercise(
        id = "u214_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah sekali / elok",
        sentenceWithBlank = "精美 (________)",
        targetHanzi = "精美",
        targetPinyin = "jīngměi",
        correctAnswer = "jingmei",
        keyboardKeys = listOf("j", "i", "n", "g", "m", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "精美"
    ),

    Exercise(
        id = "u214_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 出门 参加 婚礼 前 化了 淡妆 化妆",
        targetPinyin = "Jiějie chūmén cānjiā hūnlǐ qián huàle dànzhuāng huàzhuāng",
        targetTranslation = "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan.",
        correctAnswer = "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan.",
        audioToSpeak = "姐姐出门参加婚礼前化了淡妆化妆",
        options = listOf(
            "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan.",
            "Ibu memakai kalung mutiara ini tampak sangat anggun.",
            "Di lantai satu mal ada banyak merek perhiasan ternama.",
            "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan."
        )
    ),

    Exercise(
        id = "u214_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 纪念册 印刷 得 非常 精美",
        targetPinyin = "Zhè běn jìniàncè yìnshuā de fēicháng jīngměi",
        targetTranslation = "Buku kenangan ini dicetak sangat indah.",
        correctAnswer = "Buku kenangan ini dicetak sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "这本纪念册印刷得非常精美",
        options = listOf(
            "Buku kenangan ini dicetak sangat indah.",
            "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
            "Segelas boba milk tea ini tingkat manisnya pas sekali.",
            "Di wajahnya selalu tersungging senyuman hangat."
        )
    ),

    Exercise(
        id = "u214_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak merias wajah tipis sebelum berangkat ke pesta pernikahan.",
        targetHanzi = "姐姐 出门 参加 婚礼 前 化了 淡妆 化妆",
        targetPinyin = "Jiějie chūmén cānjiā hūnlǐ qián huàle dànzhuāng huàzhuāng",
        wordChips = listOf("化妆:huàzhuāng", "姐姐:Jiějie", "出门:chūmén", "前:qián", "化了:huàle", "参加:cānjiā", "淡妆:dànzhuāng", "婚礼:hūnlǐ"),
        correctAnswer = "姐姐,出门,参加,婚礼,前,化了,淡妆,化妆",
        illustrationRes = 0,
        audioToSpeak = "姐姐出门参加婚礼前化了淡妆化妆"
    ),

    Exercise(
        id = "u214_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku kenangan ini dicetak sangat indah.",
        targetHanzi = "这 本 纪念册 印刷 得 非常 精美",
        targetPinyin = "Zhè běn jìniàncè yìnshuā de fēicháng jīngměi",
        wordChips = listOf("这:Zhè", "非常:fēicháng", "精美:jīngměi", "纪念册:jìniàncè", "印刷:yìnshuā", "本:běn", "得:de"),
        correctAnswer = "这,本,纪念册,印刷,得,非常,精美",
        audioToSpeak = "这本纪念册印刷得非常精美"
    )
)

val bab214Stage1Part2Exercises = listOf(
    Exercise(
        id = "u214_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精美",
        targetPinyin = "jīngměi",
        targetTranslation = "indah sekali / elok",
        correctAnswer = "indah sekali / elok",
        audioToSpeak = "精美",
        pictureOptions = listOf(
            PictureOption("u214_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u214_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u214_s1_p2_opt1_1", "indah sekali / elok", "", R.drawable.art_hobby_painting, true),
            PictureOption("u214_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u214_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精致",
        targetPinyin = "jīngzhì",
        targetTranslation = "halus / detail rapi / elegan",
        correctAnswer = "halus / detail rapi / elegan",
        audioToSpeak = "精致",
        pictureOptions = listOf(
            PictureOption("u214_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u214_s1_p2_opt2_1", "halus / detail rapi / elegan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u214_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u214_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u214_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化妆",
        targetPinyin = "huàzhuāng",
        targetTranslation = "berdandan / merias wajah",
        correctAnswer = "berdandan / merias wajah",
        audioToSpeak = "化妆",
        pictureOptions = listOf(
            PictureOption("u214_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u214_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u214_s1_p2_q3_pc1_opt2", "berdandan / merias wajah", "", R.drawable.art_body_face, true),
            PictureOption("u214_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u214_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u214_s1_p2_m3_1", "化妆", "huàzhuāng", "berdandan / merias wajah"),
            MatchPairItem("u214_s1_p2_m3_2", "精美", "jīngměi", "indah sekali / elok"),
            MatchPairItem("u214_s1_p2_m3_3", "精致", "jīngzhì", "halus / detail rapi / elegan")
        )
    ),

    Exercise(
        id = "u214_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah sekali / elok",
        sentenceWithBlank = "精美 (________)",
        targetHanzi = "精美",
        targetPinyin = "jīngměi",
        correctAnswer = "jingmei",
        keyboardKeys = listOf("j", "i", "n", "g", "m", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "精美"
    ),

    Exercise(
        id = "u214_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halus / detail rapi / elegan",
        sentenceWithBlank = "精致 (________)",
        targetHanzi = "精致",
        targetPinyin = "jīngzhì",
        correctAnswer = "jingzhi",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "h", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "精致"
    ),

    Exercise(
        id = "u214_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 甜品店 的 小 蛋糕 做 得 特别 精致",
        targetPinyin = "Zhèjiā tiánpǐndiàn de xiǎo dàngāo zuò de tèbié jīngzhì",
        targetTranslation = "Kue kecil di toko dessert ini dibuat sangat halus dan cantik.",
        correctAnswer = "Kue kecil di toko dessert ini dibuat sangat halus dan cantik.",
        audioToSpeak = "这家甜品店的小蛋糕做得特别精致",
        options = listOf(
            "Kue kecil di toko dessert ini dibuat sangat halus dan cantik.",
            "Di lantai satu mal ada banyak merek perhiasan ternama.",
            "Salju turun, pakai jaket bulu angsa tebal baru tidak kedinginan.",
            "Segelas boba milk tea ini tingkat manisnya pas sekali."
        )
    ),

    Exercise(
        id = "u214_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这份 礼物 包装 精美 一 看 就 很 用心",
        targetPinyin = "Zhèfèn lǐwù bāozhuāng jīngměi yí kàn jiù hěn yòngxīn",
        targetTranslation = "Kemasan hadiah ini sangat elok, sekali lihat terasa penuh perhatian.",
        correctAnswer = "Kemasan hadiah ini sangat elok, sekali lihat terasa penuh perhatian.",
        illustrationRes = 0,
        audioToSpeak = "这份礼物包装精美一看就很用心",
        options = listOf(
            "Kemasan hadiah ini sangat elok, sekali lihat terasa penuh perhatian.",
            "Segelas boba milk tea ini tingkat manisnya pas sekali.",
            "Di wajahnya selalu tersungging senyuman hangat.",
            "Contoh ini sangat tepat dan mudah dipahami."
        )
    ),

    Exercise(
        id = "u214_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kue kecil di toko dessert ini dibuat sangat halus dan cantik.",
        targetHanzi = "这家 甜品店 的 小 蛋糕 做 得 特别 精致",
        targetPinyin = "Zhèjiā tiánpǐndiàn de xiǎo dàngāo zuò de tèbié jīngzhì",
        wordChips = listOf("做:zuò", "小:xiǎo", "的:de", "特别:tèbié", "这家:Zhèjiā", "得:de", "甜品店:tiánpǐndiàn", "精致:jīngzhì", "蛋糕:dàngāo"),
        correctAnswer = "这家,甜品店,的,小,蛋糕,做,得,特别,精致",
        illustrationRes = 0,
        audioToSpeak = "这家甜品店的小蛋糕做得特别精致"
    ),

    Exercise(
        id = "u214_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemasan hadiah ini sangat elok, sekali lihat terasa penuh perhatian.",
        targetHanzi = "这份 礼物 包装 精美 一 看 就 很 用心",
        targetPinyin = "Zhèfèn lǐwù bāozhuāng jīngměi yí kàn jiù hěn yòngxīn",
        wordChips = listOf("用心:yòngxīn", "精美:jīngměi", "很:hěn", "看:kàn", "就:jiù", "一:yí", "这份:Zhèfèn", "礼物:lǐwù", "包装:bāozhuāng"),
        correctAnswer = "这份,礼物,包装,精美,一,看,就,很,用心",
        audioToSpeak = "这份礼物包装精美一看就很用心"
    )
)
