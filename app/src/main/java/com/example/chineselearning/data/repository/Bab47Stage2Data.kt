package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 2: Menampilkan, Pelukis & Cerita
 * Kosakata: 表演 (biǎoyǎn), 画家 (huàjiā), 故事 (gùshi)
 */

val bab47Stage2Part1Exercises = listOf(
    Exercise(
        id = "u47_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们的舞台表演很精彩",
        targetPinyin = "Tāmende wǔtái biǎoyǎn hěn jīngcǎi",
        targetTranslation = "Penampilan panggung mereka sangat memukau.",
        dialogueSpeakerText = "奶奶睡前常给孩子讲故事",
        dialogueSpeakerPinyin = "Nǎinai shuìqián chánggěi háizijiǎng gùshi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("舞台:wǔtái", "表演:biǎoyǎn", "他们的:Tāmende", "很:hěn", "精彩:jīngcǎi"),
        correctAnswer = "他们的,舞台,表演,很,精彩",
        audioToSpeak = "他们的舞台表演很精彩。"
    ),
    Exercise(
        id = "u47_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶睡前常给孩子讲故事",
        targetPinyin = "Nǎinai shuìqián chánggěi háizijiǎng gùshi",
        targetTranslation = "Nenek sebelum tidur sering bercerita kepada anak-anak.",
        dialogueSpeakerText = "他们的舞台表演很精彩",
        dialogueSpeakerPinyin = "Tāmende wǔtái biǎoyǎn hěn jīngcǎi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("睡前:shuìqián", "故事:gùshi", "常给:chánggěi", "孩子讲:háizijiǎng", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,睡前,常给,孩子讲,故事",
        audioToSpeak = "奶奶睡前常给孩子讲故事。"
    ),
    Exercise(
        id = "u47_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们的舞台表演很精彩",
        targetPinyin = "Tāmende wǔtái biǎoyǎn hěn jīngcǎi",
        targetTranslation = "Penampilan panggung mereka sangat memukau.",
        sentenceWithBlank = "____ 舞台 表演 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们的:Tāmende", "精彩:jīngcǎi", "舞台:wǔtái", "表演:biǎoyǎn"),
        correctAnswer = "他们的,精彩",
        audioToSpeak = "他们的舞台表演很精彩。"
    ),
    Exercise(
        id = "u47_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶睡前常给孩子讲故事",
        targetPinyin = "Nǎinai shuìqián chánggěi háizijiǎng gùshi",
        targetTranslation = "Nenek sebelum tidur sering bercerita kepada anak-anak.",
        sentenceWithBlank = "____ 睡前 常给 孩子讲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "故事:gùshi", "睡前:shuìqián", "常给:chánggěi"),
        correctAnswer = "奶奶,故事",
        audioToSpeak = "奶奶睡前常给孩子讲故事。"
    ),
    Exercise(
        id = "u47_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        targetTranslation = "menampilkan / pentas",
        correctAnswer = "menampilkan / pentas",
        audioToSpeak = "表演",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u47_s2_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u47_s2_p1_p1_1", "menampilkan / pentas", "", R.drawable.art_art_actor, true),
            PictureOption("u47_s2_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u47_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        targetTranslation = "pelukis / perupa",
        correctAnswer = "pelukis / perupa",
        audioToSpeak = "画家",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_p2_1", "pelukis / perupa", "", R.drawable.art_fam_home, true),
            PictureOption("u47_s2_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u47_s2_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u47_s2_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u47_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u47_s2_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u47_s2_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u47_s2_p1_q3_pc1_opt2", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_q3_pc2_opt1", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s2_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u47_s2_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u47_s2_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u47_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p1_q3_1", "表演", "biǎoyǎn", "menampilkan / pentas"),
            MatchPairItem("u47_s2_p1_q3_2", "画家", "huàjiā", "pelukis / perupa"),
            MatchPairItem("u47_s2_p1_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s2_p1_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / pentas",
        sentenceWithBlank = "表演 (________)",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        correctAnswer = "biaoyan",
        keyboardKeys = listOf("b", "i", "a", "o", "y", "n", "e", "u", "d", "g", "h", "j"),
        audioToSpeak = "表演"
    ),
    Exercise(
        id = "u47_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelukis / perupa",
        sentenceWithBlank = "画家 (________)",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        correctAnswer = "huajia",
        keyboardKeys = listOf("h", "u", "a", "j", "i", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "画家"
    ),
    Exercise(
        id = "u47_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们的 舞台 表演 很 精彩",
        targetPinyin = "Tāmende wǔtái biǎoyǎn hěn jīngcǎi",
        targetTranslation = "Penampilan panggung mereka sangat memukau.",
        options = listOf(
            "Penampilan panggung mereka sangat memukau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penampilan panggung mereka sangat memukau.",
        audioToSpeak = "他们的舞台表演很精彩。"
    ),
    Exercise(
        id = "u47_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 睡前 常给 孩子讲 故事",
        targetPinyin = "Nǎinai shuìqián chánggěi háizijiǎng gùshi",
        targetTranslation = "Nenek sebelum tidur sering bercerita kepada anak-anak.",
        options = listOf(
            "Nenek sebelum tidur sering bercerita kepada anak-anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nenek sebelum tidur sering bercerita kepada anak-anak.",
        audioToSpeak = "奶奶睡前常给孩子讲故事。"
    ),
    Exercise(
        id = "u47_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他们的 舞台 表演 很 精彩",
        targetPinyin = "Tāmende wǔtái biǎoyǎn hěn jīngcǎi",
        targetTranslation = "Penampilan panggung mereka sangat memukau.",
        sentenceWithBlank = "Arti dari 「表演」 adalah ________.",
        options = listOf("acara pertunjukan", "musik", "menampilkan", "pesta gala malam"),
        correctAnswer = "menampilkan",
        audioToSpeak = "他们的舞台表演很精彩。"
    ),
    Exercise(
        id = "u47_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penampilan panggung mereka sangat memukau.",
        targetHanzi = "他们的 舞台 表演 很 精彩",
        targetPinyin = "Tāmende wǔtái biǎoyǎn hěn jīngcǎi",
        wordChips = listOf("舞台:wǔtái", "表演:biǎoyǎn", "他们的:Tāmende", "很:hěn", "精彩:jīngcǎi"),
        correctAnswer = "他们的,舞台,表演,很,精彩",
        illustrationRes = 0,
        audioToSpeak = "他们的舞台表演很精彩。"
    ),
    Exercise(
        id = "u47_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Nenek sebelum tidur sering bercerita kepada anak-anak.",
        targetHanzi = "奶奶 睡前 常给 孩子讲 故事",
        targetPinyin = "Nǎinai shuìqián chánggěi háizijiǎng gùshi",
        wordChips = listOf("睡前:shuìqián", "故事:gùshi", "常给:chánggěi", "孩子讲:háizijiǎng", "奶奶:Nǎinai"),
        correctAnswer = "奶奶,睡前,常给,孩子讲,故事",
        audioToSpeak = "奶奶睡前常给孩子讲故事。"
    )
)

val bab47Stage2Part2Exercises = listOf(
    Exercise(
        id = "u47_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        targetTranslation = "pelukis / perupa",
        correctAnswer = "pelukis / perupa",
        audioToSpeak = "画家",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u47_s2_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u47_s2_p2_p1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u47_s2_p2_p1_1", "pelukis / perupa", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u47_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故事",
        targetPinyin = "gùshi",
        targetTranslation = "cerita / kisah",
        correctAnswer = "cerita / kisah",
        audioToSpeak = "故事",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s2_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s2_p2_p2_1", "cerita / kisah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u47_s2_p2_p2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u47_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u47_s2_p2_q3_pc1_opt3", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s2_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u47_s2_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u47_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u47_s2_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s2_p2_q3_pc2_opt1", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s2_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u47_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p2_q3_1", "画家", "huàjiā", "pelukis / perupa"),
            MatchPairItem("u47_s2_p2_q3_2", "故事", "gùshi", "cerita / kisah"),
            MatchPairItem("u47_s2_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s2_p2_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelukis / perupa",
        sentenceWithBlank = "画家 (________)",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        correctAnswer = "huajia",
        keyboardKeys = listOf("h", "u", "a", "j", "i", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "画家"
    ),
    Exercise(
        id = "u47_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerita / kisah",
        sentenceWithBlank = "故事 (________)",
        targetHanzi = "故事",
        targetPinyin = "gùshi",
        correctAnswer = "gushi",
        keyboardKeys = listOf("g", "u", "s", "h", "i", "a", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "故事"
    ),
    Exercise(
        id = "u47_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位著名 画家的 山水画 展吸引 了许多艺术 爱好者",
        targetPinyin = "Zhèwèizhùmíng huàjiāde shānshuǐhuà zhǎnxīyǐn lexǔduōyìshù àihàozhě",
        targetTranslation = "Pameran lukisan pemandangan pelukis terkenal ini menarik banyak pecinta seni.",
        options = listOf(
            "Pameran lukisan pemandangan pelukis terkenal ini menarik banyak pecinta seni.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pameran lukisan pemandangan pelukis terkenal ini menarik banyak pecinta seni.",
        audioToSpeak = "这位著名画家的山水画展吸引了许多艺术爱好者。"
    ),
    Exercise(
        id = "u47_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部动画片 用温暖 动人的故事 讲述了 亲情与 梦想",
        targetPinyin = "Zhèbùdònghuàpiàn yòngwēnnuǎn dòngréndegùshi jiǎngshùle qīnqíngyǔ mèngxiǎng",
        targetTranslation = "Film animasi ini menceritakan kisah hangat tentang keluarga dan impian.",
        options = listOf(
            "Film animasi ini menceritakan kisah hangat tentang keluarga dan impian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film animasi ini menceritakan kisah hangat tentang keluarga dan impian.",
        audioToSpeak = "这部动画片用温暖动人的故事讲述了亲情与梦想。"
    ),
    Exercise(
        id = "u47_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位著名 画家的 山水画 展吸引 了许多艺术 爱好者",
        targetPinyin = "Zhèwèizhùmíng huàjiāde shānshuǐhuà zhǎnxīyǐn lexǔduōyìshù àihàozhě",
        targetTranslation = "Pameran lukisan pemandangan pelukis terkenal ini menarik banyak pecinta seni.",
        sentenceWithBlank = "Pameran lukisan pemandangan ________ terkenal ini menarik banyak pecinta seni.",
        options = listOf("pesta gala malam", "pelukis", "musik", "acara pertunjukan"),
        correctAnswer = "pelukis",
        audioToSpeak = "这位著名画家的山水画展吸引了许多艺术爱好者。"
    ),
    Exercise(
        id = "u47_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran lukisan pemandangan pelukis terkenal ini menarik banyak pecinta seni.",
        targetHanzi = "这位著名 画家的 山水画 展吸引 了许多艺术 爱好者",
        targetPinyin = "Zhèwèizhùmíng huàjiāde shānshuǐhuà zhǎnxīyǐn lexǔduōyìshù àihàozhě",
        wordChips = listOf("了许多艺术:lexǔduōyìshù", "这位著名:Zhèwèizhùmíng", "画家的:huàjiāde", "展吸引:zhǎnxīyǐn", "山水画:shānshuǐhuà", "爱好者:àihàozhě"),
        correctAnswer = "这位著名,画家的,山水画,展吸引,了许多艺术,爱好者",
        illustrationRes = 0,
        audioToSpeak = "这位著名画家的山水画展吸引了许多艺术爱好者。"
    ),
    Exercise(
        id = "u47_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film animasi ini menceritakan kisah hangat tentang keluarga dan impian.",
        targetHanzi = "这部动画片 用温暖 动人的故事 讲述了 亲情与 梦想",
        targetPinyin = "Zhèbùdònghuàpiàn yòngwēnnuǎn dòngréndegùshi jiǎngshùle qīnqíngyǔ mèngxiǎng",
        wordChips = listOf("这部动画片:Zhèbùdònghuàpiàn", "动人的故事:dòngréndegùshi", "讲述了:jiǎngshùle", "用温暖:yòngwēnnuǎn", "梦想:mèngxiǎng", "亲情与:qīnqíngyǔ"),
        correctAnswer = "这部动画片,用温暖,动人的故事,讲述了,亲情与,梦想",
        audioToSpeak = "这部动画片用温暖动人的故事讲述了亲情与梦想。"
    )
)
