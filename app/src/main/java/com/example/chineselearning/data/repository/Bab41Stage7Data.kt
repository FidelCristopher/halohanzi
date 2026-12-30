package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 7: Memeriksa & Bahasa Asing
 * Kosakata: 查 (chá), 外语 (wàiyǔ)
 */

val bab41Stage7Part1Exercises = listOf(
    Exercise(
        id = "u41_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我上网查一下资料",
        targetPinyin = "Wǒ shàngwǎng chá yíxià zīliào",
        targetTranslation = "Saya cari informasi sebentar di internet.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("资料:zīliào", "我:Wǒ", "一下:yíxià", "查:chá", "上网:shàngwǎng"),
        correctAnswer = "我,上网,查,一下,资料",
        audioToSpeak = "我上网查一下资料。"
    ),
    Exercise(
        id = "u41_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "掌握一门外语很有用",
        targetPinyin = "Zhǎngwò yìmén wàiyǔ hěn yǒuyòng",
        targetTranslation = "Menguasai satu bahasa asing sangat berguna.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有用:yǒuyòng", "外语:wàiyǔ", "很:hěn", "一门:yìmén", "掌握:Zhǎngwò"),
        correctAnswer = "掌握,一门,外语,很,有用",
        audioToSpeak = "掌握一门外语很有用。"
    ),
    Exercise(
        id = "u41_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我上网查一下资料",
        targetPinyin = "Wǒ shàngwǎng chá yíxià zīliào",
        targetTranslation = "Saya cari informasi sebentar di internet.",
        sentenceWithBlank = "____ 上网 查 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "资料:zīliào", "一下:yíxià", "查:chá"),
        correctAnswer = "我,资料",
        audioToSpeak = "我上网查一下资料。"
    ),
    Exercise(
        id = "u41_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "掌握一门外语很有用",
        targetPinyin = "Zhǎngwò yìmén wàiyǔ hěn yǒuyòng",
        targetTranslation = "Menguasai satu bahasa asing sangat berguna.",
        sentenceWithBlank = "____ 一门 外语 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("掌握:Zhǎngwò", "有用:yǒuyòng", "外语:wàiyǔ", "很:hěn"),
        correctAnswer = "掌握,有用",
        audioToSpeak = "掌握一门外语很有用。"
    ),
    Exercise(
        id = "u41_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查",
        targetPinyin = "chá",
        targetTranslation = "memeriksa / mencari info",
        correctAnswer = "memeriksa / mencari info",
        audioToSpeak = "查",
        pictureOptions = listOf(
            PictureOption("u41_s7_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s7_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u41_s7_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u41_s7_p1_p1_1", "memeriksa / mencari info", "", R.drawable.art_action_search, true)
        )
    ),
    Exercise(
        id = "u41_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        targetTranslation = "bahasa asing",
        correctAnswer = "bahasa asing",
        audioToSpeak = "外语",
        pictureOptions = listOf(
            PictureOption("u41_s7_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u41_s7_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u41_s7_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u41_s7_p1_p2_1", "bahasa asing", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s7_p1_q3_pc1_opt1", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s7_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u41_s7_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u41_s7_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u41_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s7_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u41_s7_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u41_s7_p1_q3_pc2_opt4", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s7_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u41_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s7_p1_q3_1", "查", "chá", "memeriksa / mencari info"),
            MatchPairItem("u41_s7_p1_q3_2", "外语", "wàiyǔ", "bahasa asing"),
            MatchPairItem("u41_s7_p1_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s7_p1_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / mencari info",
        sentenceWithBlank = "查 (________)",
        targetHanzi = "查",
        targetPinyin = "chá",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "查"
    ),
    Exercise(
        id = "u41_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa asing",
        sentenceWithBlank = "外语 (________)",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        correctAnswer = "waiyu",
        keyboardKeys = listOf("w", "a", "i", "y", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "外语"
    ),
    Exercise(
        id = "u41_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 上网 查 一下 资料",
        targetPinyin = "Wǒ shàngwǎng chá yíxià zīliào",
        targetTranslation = "Saya cari informasi sebentar di internet.",
        options = listOf(
            "Saya cari informasi sebentar di internet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya cari informasi sebentar di internet.",
        audioToSpeak = "我上网查一下资料。"
    ),
    Exercise(
        id = "u41_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "掌握 一门 外语 很 有用",
        targetPinyin = "Zhǎngwò yìmén wàiyǔ hěn yǒuyòng",
        targetTranslation = "Menguasai satu bahasa asing sangat berguna.",
        options = listOf(
            "Menguasai satu bahasa asing sangat berguna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menguasai satu bahasa asing sangat berguna.",
        audioToSpeak = "掌握一门外语很有用。"
    ),
    Exercise(
        id = "u41_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 上网 查 一下 资料",
        targetPinyin = "Wǒ shàngwǎng chá yíxià zīliào",
        targetTranslation = "Saya cari informasi sebentar di internet.",
        sentenceWithBlank = "Arti dari 「查」 adalah ________.",
        options = listOf("bahasa", "memeriksa", "kalimat (satuan)", "kamus bahasa"),
        correctAnswer = "memeriksa",
        audioToSpeak = "我上网查一下资料。"
    ),
    Exercise(
        id = "u41_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya cari informasi sebentar di internet.",
        targetHanzi = "我 上网 查 一下 资料",
        targetPinyin = "Wǒ shàngwǎng chá yíxià zīliào",
        wordChips = listOf("资料:zīliào", "我:Wǒ", "一下:yíxià", "查:chá", "上网:shàngwǎng"),
        correctAnswer = "我,上网,查,一下,资料",
        illustrationRes = 0,
        audioToSpeak = "我上网查一下资料。"
    ),
    Exercise(
        id = "u41_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menguasai satu bahasa asing sangat berguna.",
        targetHanzi = "掌握 一门 外语 很 有用",
        targetPinyin = "Zhǎngwò yìmén wàiyǔ hěn yǒuyòng",
        wordChips = listOf("有用:yǒuyòng", "外语:wàiyǔ", "很:hěn", "一门:yìmén", "掌握:Zhǎngwò"),
        correctAnswer = "掌握,一门,外语,很,有用",
        audioToSpeak = "掌握一门外语很有用。"
    )
)

val bab41Stage7Part2Exercises = listOf(
    Exercise(
        id = "u41_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查",
        targetPinyin = "chá",
        targetTranslation = "memeriksa / mencari info",
        correctAnswer = "memeriksa / mencari info",
        audioToSpeak = "查",
        pictureOptions = listOf(
            PictureOption("u41_s7_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u41_s7_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u41_s7_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u41_s7_p2_p1_1", "memeriksa / mencari info", "", R.drawable.art_action_search, true)
        )
    ),
    Exercise(
        id = "u41_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        targetTranslation = "bahasa asing",
        correctAnswer = "bahasa asing",
        audioToSpeak = "外语",
        pictureOptions = listOf(
            PictureOption("u41_s7_p2_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u41_s7_p2_p2_1", "bahasa asing", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s7_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u41_s7_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u41_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s7_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u41_s7_p2_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u41_s7_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u41_s7_p2_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s7_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u41_s7_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u41_s7_p2_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u41_s7_p2_q3_pc2_opt1", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s7_p2_q3_1", "查", "chá", "memeriksa / mencari info"),
            MatchPairItem("u41_s7_p2_q3_2", "外语", "wàiyǔ", "bahasa asing"),
            MatchPairItem("u41_s7_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s7_p2_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / mencari info",
        sentenceWithBlank = "查 (________)",
        targetHanzi = "查",
        targetPinyin = "chá",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "查"
    ),
    Exercise(
        id = "u41_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa asing",
        sentenceWithBlank = "外语 (________)",
        targetHanzi = "外语",
        targetPinyin = "wàiyǔ",
        correctAnswer = "waiyu",
        keyboardKeys = listOf("w", "a", "i", "y", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "外语"
    ),
    Exercise(
        id = "u41_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到不确定 的用法 随时 可以查 词典确认 一下",
        targetPinyin = "Yùdàobúquèdìng deyòngfǎ suíshí kěyǐchá cídiǎnquèrèn yíxià",
        targetTranslation = "Menemui pemakaian kata yang ragu, kapan saja bisa cek kamus memastikan.",
        options = listOf(
            "Menemui pemakaian kata yang ragu, kapan saja bisa cek kamus memastikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menemui pemakaian kata yang ragu, kapan saja bisa cek kamus memastikan.",
        audioToSpeak = "遇到不确定的用法随时可以查词典确认一下。"
    ),
    Exercise(
        id = "u41_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习外语 没有捷径 唯有 日积月累 才能流利 表达",
        targetPinyin = "Xuéxíwàiyǔ méiyǒujiéjìng wéiyǒu rìjīyuèlěi cáinéngliúlì biǎodá",
        targetTranslation = "Belajar bahasa asing tak ada jalan pintas, hanya ketekunan tiap hari membuatnya lancar.",
        options = listOf(
            "Belajar bahasa asing tak ada jalan pintas, hanya ketekunan tiap hari membuatnya lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar bahasa asing tak ada jalan pintas, hanya ketekunan tiap hari membuatnya lancar.",
        audioToSpeak = "学习外语没有捷径唯有日积月累才能流利表达。"
    ),
    Exercise(
        id = "u41_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到不确定 的用法 随时 可以查 词典确认 一下",
        targetPinyin = "Yùdàobúquèdìng deyòngfǎ suíshí kěyǐchá cídiǎnquèrèn yíxià",
        targetTranslation = "Menemui pemakaian kata yang ragu, kapan saja bisa cek kamus memastikan.",
        sentenceWithBlank = "Arti dari 「查」 adalah ________.",
        options = listOf("bahasa", "kalimat (satuan)", "kamus bahasa", "memeriksa"),
        correctAnswer = "memeriksa",
        audioToSpeak = "遇到不确定的用法随时可以查词典确认一下。"
    ),
    Exercise(
        id = "u41_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menemui pemakaian kata yang ragu, kapan saja bisa cek kamus memastikan.",
        targetHanzi = "遇到不确定 的用法 随时 可以查 词典确认 一下",
        targetPinyin = "Yùdàobúquèdìng deyòngfǎ suíshí kěyǐchá cídiǎnquèrèn yíxià",
        wordChips = listOf("的用法:deyòngfǎ", "一下:yíxià", "可以查:kěyǐchá", "随时:suíshí", "遇到不确定:Yùdàobúquèdìng", "词典确认:cídiǎnquèrèn"),
        correctAnswer = "遇到不确定,的用法,随时,可以查,词典确认,一下",
        illustrationRes = 0,
        audioToSpeak = "遇到不确定的用法随时可以查词典确认一下。"
    ),
    Exercise(
        id = "u41_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belajar bahasa asing tak ada jalan pintas, hanya ketekunan tiap hari membuatnya lancar.",
        targetHanzi = "学习外语 没有捷径 唯有 日积月累 才能流利 表达",
        targetPinyin = "Xuéxíwàiyǔ méiyǒujiéjìng wéiyǒu rìjīyuèlěi cáinéngliúlì biǎodá",
        wordChips = listOf("表达:biǎodá", "日积月累:rìjīyuèlěi", "才能流利:cáinéngliúlì", "唯有:wéiyǒu", "学习外语:Xuéxíwàiyǔ", "没有捷径:méiyǒujiéjìng"),
        correctAnswer = "学习外语,没有捷径,唯有,日积月累,才能流利,表达",
        audioToSpeak = "学习外语没有捷径唯有日积月累才能流利表达。"
    )
)
