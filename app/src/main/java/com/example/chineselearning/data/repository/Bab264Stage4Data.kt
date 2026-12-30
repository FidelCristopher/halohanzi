package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 4: Dialek, Daerah & Mikrofon
 * Kosakata: 方言 (fāngyán), 地方 (dìfāng), 话筒 (huàtǒng)
 */

val bab264Stage4Part1Exercises = listOf(
    Exercise(
        id = "u264_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然各省方言不同但大家都说普通话",
        targetPinyin = "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà",
        targetTranslation = "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
        dialogueSpeakerText = "我很喜欢品尝不同地方的特色小吃",
        dialogueSpeakerPinyin = "Wǒhěn xǐhuan pǐncháng bùtóng dìfāng de tèsè xiǎochī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("方言:fāngyán", "不同:bùtóng", "大家都:dàjiādōu", "各省:gèshěng", "普通话:Pǔtōnghuà", "虽然:Suīrán", "说:shuō", "但:dàn"),
        correctAnswer = "虽然,各省,方言,不同,但,大家都,说,普通话",
        audioToSpeak = "虽然各省方言不同但大家都说普通话。"
    ),
    Exercise(
        id = "u264_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很喜欢品尝不同地方的特色小吃",
        targetPinyin = "Wǒhěn xǐhuan pǐncháng bùtóng dìfāng de tèsè xiǎochī",
        targetTranslation = "Saya sangat suka mencicipi jajanan khas dari berbagai daerah.",
        dialogueSpeakerText = "虽然各省方言不同但大家都说普通话",
        dialogueSpeakerPinyin = "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("特色:tèsè", "小吃:xiǎochī", "品尝:pǐncháng", "我很:Wǒhěn", "喜欢:xǐhuan", "的:de", "不同:bùtóng", "地方:dìfāng"),
        correctAnswer = "我很,喜欢,品尝,不同,地方,的,特色,小吃",
        audioToSpeak = "我很喜欢品尝不同地方的特色小吃。"
    ),
    Exercise(
        id = "u264_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然各省方言不同但大家都说普通话",
        targetPinyin = "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà",
        targetTranslation = "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
        sentenceWithBlank = "____ 各省 方言 不同 但 大家都 说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "普通话:Pǔtōnghuà", "方言:fāngyán", "不同:bùtóng"),
        correctAnswer = "虽然,普通话",
        audioToSpeak = "虽然各省方言不同但大家都说普通话。"
    ),
    Exercise(
        id = "u264_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很喜欢品尝不同地方的特色小吃",
        targetPinyin = "Wǒhěn xǐhuan pǐncháng bùtóng dìfāng de tèsè xiǎochī",
        targetTranslation = "Saya sangat suka mencicipi jajanan khas dari berbagai daerah.",
        sentenceWithBlank = "____ 喜欢 品尝 不同 地方 的 特色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我很:Wǒhěn", "小吃:xiǎochī", "特色:tèsè", "品尝:pǐncháng"),
        correctAnswer = "我很,小吃",
        audioToSpeak = "我很喜欢品尝不同地方的特色小吃。"
    ),
    Exercise(
        id = "u264_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方言",
        targetPinyin = "fāngyán",
        targetTranslation = "bahasa daerah / dialek",
        correctAnswer = "bahasa daerah / dialek",
        audioToSpeak = "方言",
        pictureOptions = listOf(
            PictureOption("u264_s4_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u264_s4_p1_p1_1", "bahasa daerah / dialek", "", R.drawable.art_city_plaza, true),
            PictureOption("u264_s4_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u264_s4_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u264_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地方",
        targetPinyin = "dìfāng",
        targetTranslation = "daerah / tempat",
        correctAnswer = "daerah / tempat",
        audioToSpeak = "地方",
        pictureOptions = listOf(
            PictureOption("u264_s4_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u264_s4_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u264_s4_p1_p2_1", "daerah / tempat", "", R.drawable.art_city_plaza, true),
            PictureOption("u264_s4_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u264_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s4_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u264_s4_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u264_s4_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u264_s4_p1_q3_pc1_opt4", "jiwa / batin", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u264_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s4_p1_q3_pc2_opt4", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s4_p1_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u264_s4_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u264_s4_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u264_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s4_p1_q3_1", "方言", "fāngyán", "bahasa daerah / dialek"),
            MatchPairItem("u264_s4_p1_q3_2", "地方", "dìfāng", "daerah / tempat"),
            MatchPairItem("u264_s4_p1_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s4_p1_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa daerah / dialek",
        sentenceWithBlank = "方言 (________)",
        targetHanzi = "方言",
        targetPinyin = "fāngyán",
        correctAnswer = "fangyan",
        keyboardKeys = listOf("f", "a", "n", "g", "y", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "方言"
    ),
    Exercise(
        id = "u264_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah / tempat",
        sentenceWithBlank = "地方 (________)",
        targetHanzi = "地方",
        targetPinyin = "dìfāng",
        correctAnswer = "difang",
        keyboardKeys = listOf("d", "i", "f", "a", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "地方"
    ),
    Exercise(
        id = "u264_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 各省 方言 不同 但 大家都 说 普通话",
        targetPinyin = "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà",
        targetTranslation = "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
        options = listOf(
            "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
        audioToSpeak = "虽然各省方言不同但大家都说普通话。"
    ),
    Exercise(
        id = "u264_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我很 喜欢 品尝 不同 地方 的 特色 小吃",
        targetPinyin = "Wǒhěn xǐhuan pǐncháng bùtóng dìfāng de tèsè xiǎochī",
        targetTranslation = "Saya sangat suka mencicipi jajanan khas dari berbagai daerah.",
        options = listOf(
            "Saya sangat suka mencicipi jajanan khas dari berbagai daerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat suka mencicipi jajanan khas dari berbagai daerah.",
        audioToSpeak = "我很喜欢品尝不同地方的特色小吃。"
    ),
    Exercise(
        id = "u264_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "虽然 各省 方言 不同 但 大家都 说 普通话",
        targetPinyin = "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà",
        targetTranslation = "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
        sentenceWithBlank = "Arti dari 「方言」 adalah ________.",
        options = listOf("keyakinan teguh", "jiwa", "bahasa daerah", "ajaib"),
        correctAnswer = "bahasa daerah",
        audioToSpeak = "虽然各省方言不同但大家都说普通话。"
    ),
    Exercise(
        id = "u264_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski dialek tiap provinsi berbeda, semua berbicara bahasa Mandarin baku.",
        targetHanzi = "虽然 各省 方言 不同 但 大家都 说 普通话",
        targetPinyin = "Suīrán gèshěng fāngyán bùtóng dàn dàjiādōu shuō Pǔtōnghuà",
        wordChips = listOf("方言:fāngyán", "不同:bùtóng", "大家都:dàjiādōu", "各省:gèshěng", "普通话:Pǔtōnghuà", "虽然:Suīrán", "说:shuō", "但:dàn"),
        correctAnswer = "虽然,各省,方言,不同,但,大家都,说,普通话",
        illustrationRes = 0,
        audioToSpeak = "虽然各省方言不同但大家都说普通话。"
    ),
    Exercise(
        id = "u264_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sangat suka mencicipi jajanan khas dari berbagai daerah.",
        targetHanzi = "我很 喜欢 品尝 不同 地方 的 特色 小吃",
        targetPinyin = "Wǒhěn xǐhuan pǐncháng bùtóng dìfāng de tèsè xiǎochī",
        wordChips = listOf("特色:tèsè", "小吃:xiǎochī", "品尝:pǐncháng", "我很:Wǒhěn", "喜欢:xǐhuan", "的:de", "不同:bùtóng", "地方:dìfāng"),
        correctAnswer = "我很,喜欢,品尝,不同,地方,的,特色,小吃",
        audioToSpeak = "我很喜欢品尝不同地方的特色小吃。"
    )
)

val bab264Stage4Part2Exercises = listOf(
    Exercise(
        id = "u264_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地方",
        targetPinyin = "dìfāng",
        targetTranslation = "daerah / tempat",
        correctAnswer = "daerah / tempat",
        audioToSpeak = "地方",
        pictureOptions = listOf(
            PictureOption("u264_s4_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u264_s4_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u264_s4_p2_p1_1", "daerah / tempat", "", R.drawable.art_city_plaza, true),
            PictureOption("u264_s4_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u264_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话筒",
        targetPinyin = "huàtǒng",
        targetTranslation = "mikrofon",
        correctAnswer = "mikrofon",
        audioToSpeak = "话筒",
        pictureOptions = listOf(
            PictureOption("u264_s4_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u264_s4_p2_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u264_s4_p2_p2_1", "mikrofon", "", R.drawable.art_body_mouth, true),
            PictureOption("u264_s4_p2_p2_3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u264_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s4_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u264_s4_p2_q3_pc1_opt4", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s4_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u264_s4_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u264_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s4_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u264_s4_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u264_s4_p2_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u264_s4_p2_q3_pc2_opt1", "keyakinan teguh", "", R.drawable.art_action_think, true)
        )
    ),
    Exercise(
        id = "u264_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s4_p2_q3_1", "地方", "dìfāng", "daerah / tempat"),
            MatchPairItem("u264_s4_p2_q3_2", "话筒", "huàtǒng", "mikrofon"),
            MatchPairItem("u264_s4_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s4_p2_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah / tempat",
        sentenceWithBlank = "地方 (________)",
        targetHanzi = "地方",
        targetPinyin = "dìfāng",
        correctAnswer = "difang",
        keyboardKeys = listOf("d", "i", "f", "a", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "地方"
    ),
    Exercise(
        id = "u264_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mikrofon",
        sentenceWithBlank = "话筒 (________)",
        targetHanzi = "话筒",
        targetPinyin = "huàtǒng",
        correctAnswer = "huatong",
        keyboardKeys = listOf("h", "u", "a", "t", "o", "n", "g", "e", "i", "b", "d", "j"),
        audioToSpeak = "话筒"
    ),
    Exercise(
        id = "u264_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "主持人 拿起 话筒 宣布 晚会 正式 开始",
        targetPinyin = "Zhǔchírén náqǐ huàtǒng xuānbù wǎnhuì zhèngshì kāishǐ",
        targetTranslation = "Pembawa acara mengangkat mikrofon dan mengumumkan acara resmi dimulai.",
        options = listOf(
            "Pembawa acara mengangkat mikrofon dan mengumumkan acara resmi dimulai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pembawa acara mengangkat mikrofon dan mengumumkan acara resmi dimulai.",
        audioToSpeak = "主持人拿起话筒宣布晚会正式开始。"
    ),
    Exercise(
        id = "u264_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 试一下 这个 话筒 看看 声音 够不够 大",
        targetPinyin = "Qǐng shìyíxià zhège huàtǒng kànkan shēngyīn gòubúgòu dà",
        targetTranslation = "Silakan coba mikrofon ini untuk mengecek apakah suaranya cukup keras.",
        options = listOf(
            "Silakan coba mikrofon ini untuk mengecek apakah suaranya cukup keras.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan coba mikrofon ini untuk mengecek apakah suaranya cukup keras.",
        audioToSpeak = "请试一下这个话筒看看声音够不够大。"
    ),
    Exercise(
        id = "u264_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "主持人 拿起 话筒 宣布 晚会 正式 开始",
        targetPinyin = "Zhǔchírén náqǐ huàtǒng xuānbù wǎnhuì zhèngshì kāishǐ",
        targetTranslation = "Pembawa acara mengangkat mikrofon dan mengumumkan acara resmi dimulai.",
        sentenceWithBlank = "Arti dari 「地方」 adalah ________.",
        options = listOf("ajaib", "daerah", "jiwa", "keyakinan teguh"),
        correctAnswer = "daerah",
        audioToSpeak = "主持人拿起话筒宣布晚会正式开始。"
    ),
    Exercise(
        id = "u264_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembawa acara mengangkat mikrofon dan mengumumkan acara resmi dimulai.",
        targetHanzi = "主持人 拿起 话筒 宣布 晚会 正式 开始",
        targetPinyin = "Zhǔchírén náqǐ huàtǒng xuānbù wǎnhuì zhèngshì kāishǐ",
        wordChips = listOf("拿起:náqǐ", "主持人:Zhǔchírén", "晚会:wǎnhuì", "宣布:xuānbù", "正式:zhèngshì", "话筒:huàtǒng", "开始:kāishǐ"),
        correctAnswer = "主持人,拿起,话筒,宣布,晚会,正式,开始",
        illustrationRes = 0,
        audioToSpeak = "主持人拿起话筒宣布晚会正式开始。"
    ),
    Exercise(
        id = "u264_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan coba mikrofon ini untuk mengecek apakah suaranya cukup keras.",
        targetHanzi = "请 试一下 这个 话筒 看看 声音 够不够 大",
        targetPinyin = "Qǐng shìyíxià zhège huàtǒng kànkan shēngyīn gòubúgòu dà",
        wordChips = listOf("大:dà", "声音:shēngyīn", "请:Qǐng", "这个:zhège", "够不够:gòubúgòu", "看看:kànkan", "话筒:huàtǒng", "试一下:shìyíxià"),
        correctAnswer = "请,试一下,这个,话筒,看看,声音,够不够,大",
        audioToSpeak = "请试一下这个话筒看看声音够不够大。"
    )
)
