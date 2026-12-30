package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 234 - Stage 1: Menyampaikan, Transmisi & Komunikasi
 * Kosakata: 传达 (chuándá), 传输 (chuánshū), 通信 (tōngxìn)
 */

val bab234Stage1Part1Exercises = listOf(
    Exercise(
        id = "u234_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我把这个通知传达给大家",
        targetPinyin = "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā",
        targetTranslation = "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
        dialogueSpeakerText = "光纤让数据传输速度变得很快",
        dialogueSpeakerPinyin = "Guāngxiān ràng shùjù chuánshū sùdù biànde hěn kuài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("把:bǎ", "帮我:bāngwǒ", "这个:zhège", "给:gěi", "传达:chuándá", "通知:tōngzhī", "大家:dàjiā", "请:Qǐng"),
        correctAnswer = "请,帮我,把,这个,通知,传达,给,大家",
        audioToSpeak = "请帮我把这个通知传达给大家。"
    ),
    Exercise(
        id = "u234_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "光纤让数据传输速度变得很快",
        targetPinyin = "Guāngxiān ràng shùjù chuánshū sùdù biànde hěn kuài",
        targetTranslation = "Serat optik membuat kecepatan transmisi data menjadi sangat cepat.",
        dialogueSpeakerText = "请帮我把这个通知传达给大家",
        dialogueSpeakerPinyin = "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("让:ràng", "传输:chuánshū", "光纤:Guāngxiān", "很:hěn", "快:kuài", "速度:sùdù", "数据:shùjù", "变得:biànde"),
        correctAnswer = "光纤,让,数据,传输,速度,变得,很,快",
        audioToSpeak = "光纤让数据传输速度变得很快。"
    ),
    Exercise(
        id = "u234_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我把这个通知传达给大家",
        targetPinyin = "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā",
        targetTranslation = "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
        sentenceWithBlank = "____ 帮我 把 这个 通知 传达 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "把:bǎ", "帮我:bāngwǒ"),
        correctAnswer = "请,大家",
        audioToSpeak = "请帮我把这个通知传达给大家。"
    ),
    Exercise(
        id = "u234_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "光纤让数据传输速度变得很快",
        targetPinyin = "Guāngxiān ràng shùjù chuánshū sùdù biànde hěn kuài",
        targetTranslation = "Serat optik membuat kecepatan transmisi data menjadi sangat cepat.",
        sentenceWithBlank = "____ 让 数据 传输 速度 变得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("光纤:Guāngxiān", "快:kuài", "让:ràng", "传输:chuánshū"),
        correctAnswer = "光纤,快",
        audioToSpeak = "光纤让数据传输速度变得很快。"
    ),
    Exercise(
        id = "u234_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s1_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u234_s1_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u234_s1_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u234_s1_p1_p1_1", "menyampaikan", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s1_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u234_s1_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u234_s1_p1_p2_1", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s1_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u234_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通信",
        targetPinyin = "tōngxìn",
        targetTranslation = "komunikasi",
        correctAnswer = "komunikasi",
        audioToSpeak = "通信",
        pictureOptions = listOf(
            PictureOption("u234_s1_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u234_s1_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u234_s1_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u234_s1_p1_q3_pc1_opt3", "komunikasi", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频道",
        targetPinyin = "píndào",
        targetTranslation = "saluran / kanal",
        correctAnswer = "saluran / kanal",
        audioToSpeak = "频道",
        pictureOptions = listOf(
            PictureOption("u234_s1_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u234_s1_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u234_s1_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u234_s1_p1_q3_pc2_opt4", "saluran / kanal", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u234_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s1_p1_q3_1", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s1_p1_q3_2", "传输", "chuánshū", "mengirimkan / transmisi"),
            MatchPairItem("u234_s1_p1_q3_3", "通信", "tōngxìn", "komunikasi"),
            MatchPairItem("u234_s1_p1_q3_4", "频道", "píndào", "saluran / kanal")
        )
    ),
    Exercise(
        id = "u234_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyampaikan",
        sentenceWithBlank = "传达 (________)",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        correctAnswer = "chuanda",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "d", "e", "i", "o", "b", "g", "j"),
        audioToSpeak = "传达"
    ),
    Exercise(
        id = "u234_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirimkan / transmisi",
        sentenceWithBlank = "传输 (________)",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        correctAnswer = "chuanshu",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "s", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "传输"
    ),
    Exercise(
        id = "u234_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮我 把 这个 通知 传达 给 大家",
        targetPinyin = "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā",
        targetTranslation = "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
        options = listOf(
            "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
        audioToSpeak = "请帮我把这个通知传达给大家。"
    ),
    Exercise(
        id = "u234_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "光纤 让 数据 传输 速度 变得 很 快",
        targetPinyin = "Guāngxiān ràng shùjù chuánshū sùdù biànde hěn kuài",
        targetTranslation = "Serat optik membuat kecepatan transmisi data menjadi sangat cepat.",
        options = listOf(
            "Serat optik membuat kecepatan transmisi data menjadi sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Serat optik membuat kecepatan transmisi data menjadi sangat cepat.",
        audioToSpeak = "光纤让数据传输速度变得很快。"
    ),
    Exercise(
        id = "u234_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 帮我 把 这个 通知 传达 给 大家",
        targetPinyin = "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā",
        targetTranslation = "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
        sentenceWithBlank = "Tolong bantu saya ________ pengumuman ini kepada semua orang.",
        options = listOf("mengirimkan", "saluran", "menyampaikan", "komunikasi"),
        correctAnswer = "menyampaikan",
        audioToSpeak = "请帮我把这个通知传达给大家。"
    ),
    Exercise(
        id = "u234_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya menyampaikan pengumuman ini kepada semua orang.",
        targetHanzi = "请 帮我 把 这个 通知 传达 给 大家",
        targetPinyin = "Qǐng bāngwǒ bǎ zhège tōngzhī chuándá gěi dàjiā",
        wordChips = listOf("把:bǎ", "帮我:bāngwǒ", "这个:zhège", "给:gěi", "传达:chuándá", "通知:tōngzhī", "大家:dàjiā", "请:Qǐng"),
        correctAnswer = "请,帮我,把,这个,通知,传达,给,大家",
        illustrationRes = 0,
        audioToSpeak = "请帮我把这个通知传达给大家。"
    ),
    Exercise(
        id = "u234_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Serat optik membuat kecepatan transmisi data menjadi sangat cepat.",
        targetHanzi = "光纤 让 数据 传输 速度 变得 很 快",
        targetPinyin = "Guāngxiān ràng shùjù chuánshū sùdù biànde hěn kuài",
        wordChips = listOf("让:ràng", "传输:chuánshū", "光纤:Guāngxiān", "很:hěn", "快:kuài", "速度:sùdù", "数据:shùjù", "变得:biànde"),
        correctAnswer = "光纤,让,数据,传输,速度,变得,很,快",
        audioToSpeak = "光纤让数据传输速度变得很快。"
    )
)

val bab234Stage1Part2Exercises = listOf(
    Exercise(
        id = "u234_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        targetTranslation = "mengirimkan / transmisi",
        correctAnswer = "mengirimkan / transmisi",
        audioToSpeak = "传输",
        pictureOptions = listOf(
            PictureOption("u234_s1_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u234_s1_p2_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u234_s1_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u234_s1_p2_p1_1", "mengirimkan / transmisi", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通信",
        targetPinyin = "tōngxìn",
        targetTranslation = "komunikasi",
        correctAnswer = "komunikasi",
        audioToSpeak = "通信",
        pictureOptions = listOf(
            PictureOption("u234_s1_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u234_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u234_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u234_s1_p2_p2_1", "komunikasi", "", R.drawable.art_digi_communication, true)
        )
    ),
    Exercise(
        id = "u234_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传达",
        targetPinyin = "chuándá",
        targetTranslation = "menyampaikan",
        correctAnswer = "menyampaikan",
        audioToSpeak = "传达",
        pictureOptions = listOf(
            PictureOption("u234_s1_p2_q3_pc1_opt4", "menyampaikan", "", R.drawable.art_digi_communication, true),
            PictureOption("u234_s1_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u234_s1_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u234_s1_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u234_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "频道",
        targetPinyin = "píndào",
        targetTranslation = "saluran / kanal",
        correctAnswer = "saluran / kanal",
        audioToSpeak = "频道",
        pictureOptions = listOf(
            PictureOption("u234_s1_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u234_s1_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u234_s1_p2_q3_pc2_opt1", "saluran / kanal", "", R.drawable.art_work_clipboard, true),
            PictureOption("u234_s1_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u234_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u234_s1_p2_q3_1", "传输", "chuánshū", "mengirimkan / transmisi"),
            MatchPairItem("u234_s1_p2_q3_2", "通信", "tōngxìn", "komunikasi"),
            MatchPairItem("u234_s1_p2_q3_3", "传达", "chuándá", "menyampaikan"),
            MatchPairItem("u234_s1_p2_q3_4", "频道", "píndào", "saluran / kanal")
        )
    ),
    Exercise(
        id = "u234_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirimkan / transmisi",
        sentenceWithBlank = "传输 (________)",
        targetHanzi = "传输",
        targetPinyin = "chuánshū",
        correctAnswer = "chuanshu",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "s", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "传输"
    ),
    Exercise(
        id = "u234_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komunikasi",
        sentenceWithBlank = "通信 (________)",
        targetHanzi = "通信",
        targetPinyin = "tōngxìn",
        correctAnswer = "tongxin",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "通信"
    ),
    Exercise(
        id = "u234_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "卫星 通信 让 远洋 船只 随时 联系",
        targetPinyin = "Wèixīng tōngxìn ràng yuǎnyáng chuánzhī suíshí liánxì",
        targetTranslation = "Komunikasi satelit memungkinkan kapal samudra terhubung kapan saja.",
        options = listOf(
            "Komunikasi satelit memungkinkan kapal samudra terhubung kapan saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komunikasi satelit memungkinkan kapal samudra terhubung kapan saja.",
        audioToSpeak = "卫星通信让远洋船只随时联系。"
    ),
    Exercise(
        id = "u234_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 蓝牙 传输 照片 非常 方便",
        targetPinyin = "Yòng lányá chuánshū zhàopiàn fēicháng fāngbiàn",
        targetTranslation = "Mengirim foto menggunakan Bluetooth sangat praktis.",
        options = listOf(
            "Mengirim foto menggunakan Bluetooth sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengirim foto menggunakan Bluetooth sangat praktis.",
        audioToSpeak = "用蓝牙传输照片非常方便。"
    ),
    Exercise(
        id = "u234_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "卫星 通信 让 远洋 船只 随时 联系",
        targetPinyin = "Wèixīng tōngxìn ràng yuǎnyáng chuánzhī suíshí liánxì",
        targetTranslation = "Komunikasi satelit memungkinkan kapal samudra terhubung kapan saja.",
        sentenceWithBlank = "Arti dari 「传输」 adalah ________.",
        options = listOf("menyampaikan", "komunikasi", "saluran", "mengirimkan"),
        correctAnswer = "mengirimkan",
        audioToSpeak = "卫星通信让远洋船只随时联系。"
    ),
    Exercise(
        id = "u234_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komunikasi satelit memungkinkan kapal samudra terhubung kapan saja.",
        targetHanzi = "卫星 通信 让 远洋 船只 随时 联系",
        targetPinyin = "Wèixīng tōngxìn ràng yuǎnyáng chuánzhī suíshí liánxì",
        wordChips = listOf("随时:suíshí", "通信:tōngxìn", "联系:liánxì", "远洋:yuǎnyáng", "船只:chuánzhī", "卫星:Wèixīng", "让:ràng"),
        correctAnswer = "卫星,通信,让,远洋,船只,随时,联系",
        illustrationRes = 0,
        audioToSpeak = "卫星通信让远洋船只随时联系。"
    ),
    Exercise(
        id = "u234_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mengirim foto menggunakan Bluetooth sangat praktis.",
        targetHanzi = "用 蓝牙 传输 照片 非常 方便",
        targetPinyin = "Yòng lányá chuánshū zhàopiàn fēicháng fāngbiàn",
        wordChips = listOf("传输:chuánshū", "蓝牙:lányá", "方便:fāngbiàn", "照片:zhàopiàn", "用:Yòng", "非常:fēicháng"),
        correctAnswer = "用,蓝牙,传输,照片,非常,方便",
        audioToSpeak = "用蓝牙传输照片非常方便。"
    )
)
