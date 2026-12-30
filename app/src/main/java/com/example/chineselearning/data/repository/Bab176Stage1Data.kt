package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage1Part1Exercises = listOf(
    Exercise(
        id = "u176_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年初我来中国。",
        targetPinyin = "Jīnnián chū wǒ lái Zhōngguó.",
        targetTranslation = "Awal tahun ini saya datang ke Tiongkok.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("初:chū", "中国。:Zhōngguó.", "今年:Jīnnián", "来:lái", "我:wǒ"),
        correctAnswer = "今年,初,我,来,中国。",
        audioToSpeak = "今年初我来中国。"
    ),
    Exercise(
        id = "u176_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "初期工作很忙。",
        targetPinyin = "Chūqī gōngzuò hěn máng.",
        targetTranslation = "Pada periode awal, pekerjaan sangat sibuk.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("忙。:máng.", "很:hěn", "初期:Chūqī", "工作:gōngzuò"),
        correctAnswer = "初期,工作,很,忙。",
        audioToSpeak = "初期工作很忙。"
    ),
    Exercise(
        id = "u176_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年初我来中国。",
        targetPinyin = "Jīnnián chū wǒ lái Zhōngguó.",
        targetTranslation = "Awal tahun ini saya datang ke Tiongkok.",
        sentenceWithBlank = "____ 初 我 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "中国。:Zhōngguó.", "初:chū", "来:lái"),
        correctAnswer = "今年,中国。",
        audioToSpeak = "今年初我来中国。"
    ),
    Exercise(
        id = "u176_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "初期工作很忙。",
        targetPinyin = "Chūqī gōngzuò hěn máng.",
        targetTranslation = "Pada periode awal, pekerjaan sangat sibuk.",
        sentenceWithBlank = "____ 工作 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("初期:Chūqī", "忙。:máng.", "很:hěn", "工作:gōngzuò"),
        correctAnswer = "初期,忙。",
        audioToSpeak = "初期工作很忙。"
    ),
    Exercise(
        id = "u176_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初",
        targetPinyin = "chū",
        targetTranslation = "awal, permulaan",
        correctAnswer = "awal, permulaan",
        audioToSpeak = "初",
        pictureOptions = listOf(
            PictureOption("u176_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u176_s1_p1_opt1_1", "awal, permulaan", "", R.drawable.art_pos_front, true),
            PictureOption("u176_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u176_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初期",
        targetPinyin = "chūqī",
        targetTranslation = "periode awal",
        correctAnswer = "periode awal",
        audioToSpeak = "初期",
        pictureOptions = listOf(
            PictureOption("u176_s1_p1_opt2_1", "periode awal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u176_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u176_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早期",
        targetPinyin = "zǎoqī",
        targetTranslation = "tahap awal, masa awal",
        correctAnswer = "tahap awal, masa awal",
        audioToSpeak = "早期",
        pictureOptions = listOf(
            PictureOption("u176_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s1_p1_q3_pc1_opt2", "tahap awal, masa awal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s1_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u176_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s1_p1_m3_1", "初", "chū", "awal, permulaan"),
            MatchPairItem("u176_s1_p1_m3_2", "初期", "chūqī", "periode awal"),
            MatchPairItem("u176_s1_p1_m3_3", "早期", "zǎoqī", "tahap awal, masa awal")
        )
    ),

    Exercise(
        id = "u176_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awal, permulaan",
        sentenceWithBlank = "初 (________)",
        targetHanzi = "初",
        targetPinyin = "chū",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "初"
    ),

    Exercise(
        id = "u176_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periode awal",
        sentenceWithBlank = "初期 (________)",
        targetHanzi = "初期",
        targetPinyin = "chūqī",
        correctAnswer = "chuqi",
        keyboardKeys = listOf("c", "h", "u", "q", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "初期"
    ),

    Exercise(
        id = "u176_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 初 我 来 中国。",
        targetPinyin = "Jīnnián chū wǒ lái Zhōngguó.",
        targetTranslation = "Awal tahun ini saya datang ke Tiongkok.",
        correctAnswer = "Awal tahun ini saya datang ke Tiongkok.",
        audioToSpeak = "今年初我来中国。",
        options = listOf(
            "Awal tahun ini saya datang ke Tiongkok.",
            "Saat ini di luar sedang turun hujan.",
            "Belakangan ini cuaca sangat dingin.",
            "Setelah itu, ia pergi berlari setiap hari."
        )
    ),

    Exercise(
        id = "u176_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "初期 工作 很 忙。",
        targetPinyin = "Chūqī gōngzuò hěn máng.",
        targetTranslation = "Pada periode awal, pekerjaan sangat sibuk.",
        correctAnswer = "Pada periode awal, pekerjaan sangat sibuk.",
        illustrationRes = 0,
        audioToSpeak = "初期工作很忙。",
        options = listOf(
            "Pada periode awal, pekerjaan sangat sibuk.",
            "Setelah itu, ia pergi berlari setiap hari.",
            "Belakangan ini kami memiliki sebuah rencana baru.",
            "Sekarang adalah zaman baru."
        )
    ),

    Exercise(
        id = "u176_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awal tahun ini saya datang ke Tiongkok.",
        targetHanzi = "今年 初 我 来 中国。",
        targetPinyin = "Jīnnián chū wǒ lái Zhōngguó.",
        wordChips = listOf("初:chū", "中国。:Zhōngguó.", "今年:Jīnnián", "来:lái", "我:wǒ"),
        correctAnswer = "今年,初,我,来,中国。",
        illustrationRes = 0,
        audioToSpeak = "今年初我来中国。"
    ),

    Exercise(
        id = "u176_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada periode awal, pekerjaan sangat sibuk.",
        targetHanzi = "初期 工作 很 忙。",
        targetPinyin = "Chūqī gōngzuò hěn máng.",
        wordChips = listOf("忙。:máng.", "很:hěn", "初期:Chūqī", "工作:gōngzuò"),
        correctAnswer = "初期,工作,很,忙。",
        audioToSpeak = "初期工作很忙。"
    )
)

val bab176Stage1Part2Exercises = listOf(
    Exercise(
        id = "u176_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初期",
        targetPinyin = "chūqī",
        targetTranslation = "periode awal",
        correctAnswer = "periode awal",
        audioToSpeak = "初期",
        pictureOptions = listOf(
            PictureOption("u176_s1_p2_opt1_1", "periode awal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u176_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u176_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早期",
        targetPinyin = "zǎoqī",
        targetTranslation = "tahap awal, masa awal",
        correctAnswer = "tahap awal, masa awal",
        audioToSpeak = "早期",
        pictureOptions = listOf(
            PictureOption("u176_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s1_p2_opt2_1", "tahap awal, masa awal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u176_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初",
        targetPinyin = "chū",
        targetTranslation = "awal, permulaan",
        correctAnswer = "awal, permulaan",
        audioToSpeak = "初",
        pictureOptions = listOf(
            PictureOption("u176_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s1_p2_q3_pc1_opt1", "awal, permulaan", "", R.drawable.art_pos_front, true),
            PictureOption("u176_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u176_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s1_p2_m3_1", "初", "chū", "awal, permulaan"),
            MatchPairItem("u176_s1_p2_m3_2", "初期", "chūqī", "periode awal"),
            MatchPairItem("u176_s1_p2_m3_3", "早期", "zǎoqī", "tahap awal, masa awal")
        )
    ),

    Exercise(
        id = "u176_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periode awal",
        sentenceWithBlank = "初期 (________)",
        targetHanzi = "初期",
        targetPinyin = "chūqī",
        correctAnswer = "chuqi",
        keyboardKeys = listOf("c", "h", "u", "q", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "初期"
    ),

    Exercise(
        id = "u176_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap awal, masa awal",
        sentenceWithBlank = "早期 (________)",
        targetHanzi = "早期",
        targetPinyin = "zǎoqī",
        correctAnswer = "zaoqi",
        keyboardKeys = listOf("z", "a", "o", "q", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "早期"
    ),

    Exercise(
        id = "u176_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早期 的 电影 很 有意思。",
        targetPinyin = "Zǎoqī de diànyǐng hěn yǒuyìsi.",
        targetTranslation = "Film-film masa awal sangat menarik.",
        correctAnswer = "Film-film masa awal sangat menarik.",
        audioToSpeak = "早期的电影很有意思。",
        options = listOf(
            "Film-film masa awal sangat menarik.",
            "Belakangan ini cuaca sangat dingin.",
            "Setelah itu, ia pergi berlari setiap hari.",
            "Belakangan ini kami memiliki sebuah rencana baru."
        )
    ),

    Exercise(
        id = "u176_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学 汉语 初期 要 多 听。",
        targetPinyin = "Xué Hànyǔ chūqī yào duō tīng.",
        targetTranslation = "Pada periode awal belajar Mandarin, harus banyak mendengar.",
        correctAnswer = "Pada periode awal belajar Mandarin, harus banyak mendengar.",
        illustrationRes = 0,
        audioToSpeak = "学汉语初期要多听。",
        options = listOf(
            "Pada periode awal belajar Mandarin, harus banyak mendengar.",
            "Belakangan ini kami memiliki sebuah rencana baru.",
            "Sekarang adalah zaman baru.",
            "Ia tinggal di Beijing dalam jangka panjang."
        )
    ),

    Exercise(
        id = "u176_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Film-film masa awal sangat menarik.",
        targetHanzi = "早期 的 电影 很 有意思。",
        targetPinyin = "Zǎoqī de diànyǐng hěn yǒuyìsi.",
        wordChips = listOf("很:hěn", "电影:diànyǐng", "的:de", "早期:Zǎoqī", "有意思。:yǒuyìsi."),
        correctAnswer = "早期,的,电影,很,有意思。",
        illustrationRes = 0,
        audioToSpeak = "早期的电影很有意思。"
    ),

    Exercise(
        id = "u176_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada periode awal belajar Mandarin, harus banyak mendengar.",
        targetHanzi = "学 汉语 初期 要 多 听。",
        targetPinyin = "Xué Hànyǔ chūqī yào duō tīng.",
        wordChips = listOf("多:duō", "初期:chūqī", "要:yào", "学:Xué", "汉语:Hànyǔ", "听。:tīng."),
        correctAnswer = "学,汉语,初期,要,多,听。",
        audioToSpeak = "学汉语初期要多听。"
    )
)
