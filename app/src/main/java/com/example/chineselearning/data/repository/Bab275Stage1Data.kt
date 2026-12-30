package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 1: Menguasai Mahir, Konsisten & Tingkatan
 * Kosakata: 精通 (jīngtōng), 一贯 (yíguàn), 层次 (céngcì)
 */

val bab275Stage1Part1Exercises = listOf(
    Exercise(
        id = "u275_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她不仅精通中文还熟练掌握了日语",
        targetPinyin = "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ",
        targetTranslation = "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
        dialogueSpeakerText = "这家老店一贯坚持用新鲜食材做菜",
        dialogueSpeakerPinyin = "Zhèjiā lǎodiàn yíguàn jiānchí yòng xīnxiān shícái zuòcài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("熟练:shúliàn", "了:le", "掌握:zhǎngwò", "中文:Zhōngwén", "还:hái", "她不仅:Tābùjǐn", "日语:Rìyǔ", "精通:jīngtōng"),
        correctAnswer = "她不仅,精通,中文,还,熟练,掌握,了,日语",
        audioToSpeak = "她不仅精通中文还熟练掌握了日语。"
    ),
    Exercise(
        id = "u275_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家老店一贯坚持用新鲜食材做菜",
        targetPinyin = "Zhèjiā lǎodiàn yíguàn jiānchí yòng xīnxiān shícái zuòcài",
        targetTranslation = "Restoran lama ini selalu konsisten memasak memakai bahan segar.",
        dialogueSpeakerText = "她不仅精通中文还熟练掌握了日语",
        dialogueSpeakerPinyin = "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坚持:jiānchí", "老店:lǎodiàn", "食材:shícái", "用:yòng", "新鲜:xīnxiān", "做菜:zuòcài", "这家:Zhèjiā", "一贯:yíguàn"),
        correctAnswer = "这家,老店,一贯,坚持,用,新鲜,食材,做菜",
        audioToSpeak = "这家老店一贯坚持用新鲜食材做菜。"
    ),
    Exercise(
        id = "u275_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她不仅精通中文还熟练掌握了日语",
        targetPinyin = "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ",
        targetTranslation = "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
        sentenceWithBlank = "____ 精通 中文 还 熟练 掌握 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她不仅:Tābùjǐn", "日语:Rìyǔ", "熟练:shúliàn", "了:le"),
        correctAnswer = "她不仅,日语",
        audioToSpeak = "她不仅精通中文还熟练掌握了日语。"
    ),
    Exercise(
        id = "u275_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家老店一贯坚持用新鲜食材做菜",
        targetPinyin = "Zhèjiā lǎodiàn yíguàn jiānchí yòng xīnxiān shícái zuòcài",
        targetTranslation = "Restoran lama ini selalu konsisten memasak memakai bahan segar.",
        sentenceWithBlank = "____ 老店 一贯 坚持 用 新鲜 食材 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "做菜:zuòcài", "坚持:jiānchí", "老店:lǎodiàn"),
        correctAnswer = "这家,做菜",
        audioToSpeak = "这家老店一贯坚持用新鲜食材做菜。"
    ),
    Exercise(
        id = "u275_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s1_p1_p1_1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s1_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u275_s1_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u275_s1_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u275_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s1_p1_p2_1", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s1_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u275_s1_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u275_s1_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u275_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层次",
        targetPinyin = "céngcì",
        targetTranslation = "tingkatan / lapisan",
        correctAnswer = "tingkatan / lapisan",
        audioToSpeak = "层次",
        pictureOptions = listOf(
            PictureOption("u275_s1_p1_q3_pc1_opt2", "tingkatan / lapisan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u275_s1_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u275_s1_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u275_s1_p1_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u275_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高峰",
        targetPinyin = "gāofēng",
        targetTranslation = "puncak / jam sibuk",
        correctAnswer = "puncak / jam sibuk",
        audioToSpeak = "高峰",
        pictureOptions = listOf(
            PictureOption("u275_s1_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u275_s1_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u275_s1_p1_q3_pc2_opt3", "puncak / jam sibuk", "", R.drawable.art_city_village, true),
            PictureOption("u275_s1_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u275_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s1_p1_q3_1", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s1_p1_q3_2", "一贯", "yíguàn", "konsisten / selalu"),
            MatchPairItem("u275_s1_p1_q3_3", "层次", "céngcì", "tingkatan / lapisan"),
            MatchPairItem("u275_s1_p1_q3_4", "高峰", "gāofēng", "puncak / jam sibuk")
        )
    ),
    Exercise(
        id = "u275_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguasai dengan mahir",
        sentenceWithBlank = "精通 (________)",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        correctAnswer = "jingtong",
        keyboardKeys = listOf("j", "i", "n", "g", "t", "o", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "精通"
    ),
    Exercise(
        id = "u275_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsisten / selalu",
        sentenceWithBlank = "一贯 (________)",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        correctAnswer = "yiguan",
        keyboardKeys = listOf("y", "i", "g", "u", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "一贯"
    ),
    Exercise(
        id = "u275_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她不仅 精通 中文 还 熟练 掌握 了 日语",
        targetPinyin = "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ",
        targetTranslation = "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
        options = listOf(
            "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
        audioToSpeak = "她不仅精通中文还熟练掌握了日语。"
    ),
    Exercise(
        id = "u275_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 老店 一贯 坚持 用 新鲜 食材 做菜",
        targetPinyin = "Zhèjiā lǎodiàn yíguàn jiānchí yòng xīnxiān shícái zuòcài",
        targetTranslation = "Restoran lama ini selalu konsisten memasak memakai bahan segar.",
        options = listOf(
            "Restoran lama ini selalu konsisten memasak memakai bahan segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Restoran lama ini selalu konsisten memasak memakai bahan segar.",
        audioToSpeak = "这家老店一贯坚持用新鲜食材做菜。"
    ),
    Exercise(
        id = "u275_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她不仅 精通 中文 还 熟练 掌握 了 日语",
        targetPinyin = "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ",
        targetTranslation = "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
        sentenceWithBlank = "Arti dari 「精通」 adalah ________.",
        options = listOf("tingkatan", "menguasai dengan mahir", "konsisten", "puncak"),
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "她不仅精通中文还熟练掌握了日语。"
    ),
    Exercise(
        id = "u275_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tidak hanya mahir bahasa Mandarin, juga fasih berbahasa Jepang.",
        targetHanzi = "她不仅 精通 中文 还 熟练 掌握 了 日语",
        targetPinyin = "Tābùjǐn jīngtōng Zhōngwén hái shúliàn zhǎngwò le Rìyǔ",
        wordChips = listOf("熟练:shúliàn", "了:le", "掌握:zhǎngwò", "中文:Zhōngwén", "还:hái", "她不仅:Tābùjǐn", "日语:Rìyǔ", "精通:jīngtōng"),
        correctAnswer = "她不仅,精通,中文,还,熟练,掌握,了,日语",
        illustrationRes = 0,
        audioToSpeak = "她不仅精通中文还熟练掌握了日语。"
    ),
    Exercise(
        id = "u275_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Restoran lama ini selalu konsisten memasak memakai bahan segar.",
        targetHanzi = "这家 老店 一贯 坚持 用 新鲜 食材 做菜",
        targetPinyin = "Zhèjiā lǎodiàn yíguàn jiānchí yòng xīnxiān shícái zuòcài",
        wordChips = listOf("坚持:jiānchí", "老店:lǎodiàn", "食材:shícái", "用:yòng", "新鲜:xīnxiān", "做菜:zuòcài", "这家:Zhèjiā", "一贯:yíguàn"),
        correctAnswer = "这家,老店,一贯,坚持,用,新鲜,食材,做菜",
        audioToSpeak = "这家老店一贯坚持用新鲜食材做菜。"
    )
)

val bab275Stage1Part2Exercises = listOf(
    Exercise(
        id = "u275_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u275_s1_p2_p1_1", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s1_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u275_s1_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u275_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "层次",
        targetPinyin = "céngcì",
        targetTranslation = "tingkatan / lapisan",
        correctAnswer = "tingkatan / lapisan",
        audioToSpeak = "层次",
        pictureOptions = listOf(
            PictureOption("u275_s1_p2_p2_1", "tingkatan / lapisan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u275_s1_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u275_s1_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u275_s1_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u275_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s1_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u275_s1_p2_q3_pc1_opt1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s1_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u275_s1_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u275_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高峰",
        targetPinyin = "gāofēng",
        targetTranslation = "puncak / jam sibuk",
        correctAnswer = "puncak / jam sibuk",
        audioToSpeak = "高峰",
        pictureOptions = listOf(
            PictureOption("u275_s1_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u275_s1_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u275_s1_p2_q3_pc2_opt3", "puncak / jam sibuk", "", R.drawable.art_city_village, true),
            PictureOption("u275_s1_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u275_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s1_p2_q3_1", "一贯", "yíguàn", "konsisten / selalu"),
            MatchPairItem("u275_s1_p2_q3_2", "层次", "céngcì", "tingkatan / lapisan"),
            MatchPairItem("u275_s1_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s1_p2_q3_4", "高峰", "gāofēng", "puncak / jam sibuk")
        )
    ),
    Exercise(
        id = "u275_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konsisten / selalu",
        sentenceWithBlank = "一贯 (________)",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        correctAnswer = "yiguan",
        keyboardKeys = listOf("y", "i", "g", "u", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "一贯"
    ),
    Exercise(
        id = "u275_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkatan / lapisan",
        sentenceWithBlank = "层次 (________)",
        targetHanzi = "层次",
        targetPinyin = "céngcì",
        correctAnswer = "cengci",
        keyboardKeys = listOf("c", "e", "n", "g", "i", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "层次"
    ),
    Exercise(
        id = "u275_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这道 甜品 口感 层次 丰富 甜而 不腻",
        targetPinyin = "Zhèdào tiánpǐn kǒugǎn céngcì fēngfù tián'ér búnì",
        targetTranslation = "Hidangan penutup ini lapisan rasanya kaya, manis tapi tidak enek.",
        options = listOf(
            "Hidangan penutup ini lapisan rasanya kaya, manis tapi tidak enek.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hidangan penutup ini lapisan rasanya kaya, manis tapi tidak enek.",
        audioToSpeak = "这道甜品口感层次丰富甜而不腻。"
    ),
    Exercise(
        id = "u275_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 每天 练习 你也 能 精通 这门 技能",
        targetPinyin = "Jiānchí měitiān liànxí nǐyě néng jīngtōng zhèmén jìnéng",
        targetTranslation = "Rutin berlatih setiap hari, kamu juga bisa menguasai keahlian ini.",
        options = listOf(
            "Rutin berlatih setiap hari, kamu juga bisa menguasai keahlian ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin berlatih setiap hari, kamu juga bisa menguasai keahlian ini.",
        audioToSpeak = "坚持每天练习你也能精通这门技能。"
    ),
    Exercise(
        id = "u275_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这道 甜品 口感 层次 丰富 甜而 不腻",
        targetPinyin = "Zhèdào tiánpǐn kǒugǎn céngcì fēngfù tián'ér búnì",
        targetTranslation = "Hidangan penutup ini lapisan rasanya kaya, manis tapi tidak enek.",
        sentenceWithBlank = "Arti dari 「一贯」 adalah ________.",
        options = listOf("konsisten", "puncak", "menguasai dengan mahir", "tingkatan"),
        correctAnswer = "konsisten",
        audioToSpeak = "这道甜品口感层次丰富甜而不腻。"
    ),
    Exercise(
        id = "u275_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hidangan penutup ini lapisan rasanya kaya, manis tapi tidak enek.",
        targetHanzi = "这道 甜品 口感 层次 丰富 甜而 不腻",
        targetPinyin = "Zhèdào tiánpǐn kǒugǎn céngcì fēngfù tián'ér búnì",
        wordChips = listOf("层次:céngcì", "丰富:fēngfù", "这道:Zhèdào", "甜而:tián'ér", "甜品:tiánpǐn", "不腻:búnì", "口感:kǒugǎn"),
        correctAnswer = "这道,甜品,口感,层次,丰富,甜而,不腻",
        illustrationRes = 0,
        audioToSpeak = "这道甜品口感层次丰富甜而不腻。"
    ),
    Exercise(
        id = "u275_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rutin berlatih setiap hari, kamu juga bisa menguasai keahlian ini.",
        targetHanzi = "坚持 每天 练习 你也 能 精通 这门 技能",
        targetPinyin = "Jiānchí měitiān liànxí nǐyě néng jīngtōng zhèmén jìnéng",
        wordChips = listOf("坚持:Jiānchí", "技能:jìnéng", "你也:nǐyě", "这门:zhèmén", "每天:měitiān", "精通:jīngtōng", "练习:liànxí", "能:néng"),
        correctAnswer = "坚持,每天,练习,你也,能,精通,这门,技能",
        audioToSpeak = "坚持每天练习你也能精通这门技能。"
    )
)
