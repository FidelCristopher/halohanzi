package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 7: Gedung & Ruangan
 * Kosakata: 楼 (lóu), 间 (jiān)
 */

val bab20Stage7Part1Exercises = listOf(
    Exercise(
        id = "u20_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们住在五楼",
        targetPinyin = "Wǒmen zhù zài wǔ lóu",
        targetTranslation = "Kami tinggal di lantai lima.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "五:wǔ", "我们:Wǒmen", "住:zhù", "楼:lóu"),
        correctAnswer = "我们,住,在,五,楼",
        audioToSpeak = "我们住在五楼。"
    ),
    Exercise(
        id = "u20_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这间教室很亮堂",
        targetPinyin = "Zhè jiān jiàoshì hěn liàngtang",
        targetTranslation = "Ruang kelas ini sangat terang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "这:Zhè", "间:jiān", "亮堂:liàngtang", "教室:jiàoshì"),
        correctAnswer = "这,间,教室,很,亮堂",
        audioToSpeak = "这间教室很亮堂。"
    ),
    Exercise(
        id = "u20_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们住在五楼",
        targetPinyin = "Wǒmen zhù zài wǔ lóu",
        targetTranslation = "Kami tinggal di lantai lima.",
        sentenceWithBlank = "____ 住 在 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "楼:lóu", "在:zài", "五:wǔ"),
        correctAnswer = "我们,楼",
        audioToSpeak = "我们住在五楼。"
    ),
    Exercise(
        id = "u20_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这间教室很亮堂",
        targetPinyin = "Zhè jiān jiàoshì hěn liàngtang",
        targetTranslation = "Ruang kelas ini sangat terang.",
        sentenceWithBlank = "____ 间 教室 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "亮堂:liàngtang", "很:hěn", "间:jiān"),
        correctAnswer = "这,亮堂",
        audioToSpeak = "这间教室很亮堂。"
    ),
    Exercise(
        id = "u20_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼",
        targetPinyin = "lóu",
        targetTranslation = "gedung / lantai",
        correctAnswer = "gedung / lantai",
        audioToSpeak = "楼",
        pictureOptions = listOf(
            PictureOption("u20_s7_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u20_s7_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u20_s7_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u20_s7_p1_p1_1", "gedung / lantai", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u20_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "间",
        targetPinyin = "jiān",
        targetTranslation = "ruang / satuan kamar",
        correctAnswer = "ruang / satuan kamar",
        audioToSpeak = "间",
        pictureOptions = listOf(
            PictureOption("u20_s7_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u20_s7_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u20_s7_p1_p2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u20_s7_p1_p2_1", "ruang / satuan kamar", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u20_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s7_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u20_s7_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u20_s7_p1_q3_pc1_opt3", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s7_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u20_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s7_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u20_s7_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u20_s7_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u20_s7_p1_q3_pc2_opt2", "sebelah kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s7_p1_q3_1", "楼", "lóu", "gedung / lantai"),
            MatchPairItem("u20_s7_p1_q3_2", "间", "jiān", "ruang / satuan kamar"),
            MatchPairItem("u20_s7_p1_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s7_p1_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung / lantai",
        sentenceWithBlank = "楼 (________)",
        targetHanzi = "楼",
        targetPinyin = "lóu",
        correctAnswer = "lou",
        keyboardKeys = listOf("l", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "楼"
    ),
    Exercise(
        id = "u20_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang / satuan kamar",
        sentenceWithBlank = "间 (________)",
        targetHanzi = "间",
        targetPinyin = "jiān",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "间"
    ),
    Exercise(
        id = "u20_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 住 在 五 楼",
        targetPinyin = "Wǒmen zhù zài wǔ lóu",
        targetTranslation = "Kami tinggal di lantai lima.",
        options = listOf(
            "Kami tinggal di lantai lima.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami tinggal di lantai lima.",
        audioToSpeak = "我们住在五楼。"
    ),
    Exercise(
        id = "u20_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 教室 很 亮堂",
        targetPinyin = "Zhè jiān jiàoshì hěn liàngtang",
        targetTranslation = "Ruang kelas ini sangat terang.",
        options = listOf(
            "Ruang kelas ini sangat terang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ruang kelas ini sangat terang.",
        audioToSpeak = "这间教室很亮堂。"
    ),
    Exercise(
        id = "u20_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 住 在 五 楼",
        targetPinyin = "Wǒmen zhù zài wǔ lóu",
        targetTranslation = "Kami tinggal di lantai lima.",
        sentenceWithBlank = "Arti dari 「楼」 adalah ________.",
        options = listOf("gedung", "kiri", "kanan", "sebelah kiri"),
        correctAnswer = "gedung",
        audioToSpeak = "我们住在五楼。"
    ),
    Exercise(
        id = "u20_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami tinggal di lantai lima.",
        targetHanzi = "我们 住 在 五 楼",
        targetPinyin = "Wǒmen zhù zài wǔ lóu",
        wordChips = listOf("在:zài", "五:wǔ", "我们:Wǒmen", "住:zhù", "楼:lóu"),
        correctAnswer = "我们,住,在,五,楼",
        illustrationRes = 0,
        audioToSpeak = "我们住在五楼。"
    ),
    Exercise(
        id = "u20_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ruang kelas ini sangat terang.",
        targetHanzi = "这 间 教室 很 亮堂",
        targetPinyin = "Zhè jiān jiàoshì hěn liàngtang",
        wordChips = listOf("很:hěn", "这:Zhè", "间:jiān", "亮堂:liàngtang", "教室:jiàoshì"),
        correctAnswer = "这,间,教室,很,亮堂",
        audioToSpeak = "这间教室很亮堂。"
    )
)

val bab20Stage7Part2Exercises = listOf(
    Exercise(
        id = "u20_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "楼",
        targetPinyin = "lóu",
        targetTranslation = "gedung / lantai",
        correctAnswer = "gedung / lantai",
        audioToSpeak = "楼",
        pictureOptions = listOf(
            PictureOption("u20_s7_p2_p1_1", "gedung / lantai", "", R.drawable.art_fam_room, true),
            PictureOption("u20_s7_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u20_s7_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u20_s7_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u20_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "间",
        targetPinyin = "jiān",
        targetTranslation = "ruang / satuan kamar",
        correctAnswer = "ruang / satuan kamar",
        audioToSpeak = "间",
        pictureOptions = listOf(
            PictureOption("u20_s7_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u20_s7_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u20_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u20_s7_p2_p2_1", "ruang / satuan kamar", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u20_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s7_p2_q3_pc1_opt3", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s7_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u20_s7_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u20_s7_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u20_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s7_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u20_s7_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u20_s7_p2_q3_pc2_opt2", "sebelah kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s7_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u20_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s7_p2_q3_1", "楼", "lóu", "gedung / lantai"),
            MatchPairItem("u20_s7_p2_q3_2", "间", "jiān", "ruang / satuan kamar"),
            MatchPairItem("u20_s7_p2_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s7_p2_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung / lantai",
        sentenceWithBlank = "楼 (________)",
        targetHanzi = "楼",
        targetPinyin = "lóu",
        correctAnswer = "lou",
        keyboardKeys = listOf("l", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "楼"
    ),
    Exercise(
        id = "u20_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang / satuan kamar",
        sentenceWithBlank = "间 (________)",
        targetHanzi = "间",
        targetPinyin = "jiān",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "间"
    ),
    Exercise(
        id = "u20_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 那栋 新 楼 非常 气派",
        targetPinyin = "Túshūguǎn nàdòng xīn lóu fēicháng qìpài",
        targetTranslation = "Gedung perpustakaan baru itu sangat megah.",
        options = listOf(
            "Gedung perpustakaan baru itu sangat megah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gedung perpustakaan baru itu sangat megah.",
        audioToSpeak = "图书馆那栋新楼非常气派。"
    ),
    Exercise(
        id = "u20_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我租 了一 间 朝南 的小 房间",
        targetPinyin = "Wǒzū leyì jiān cháonán dexiǎo fángjiān",
        targetTranslation = "Saya menyewa sebuah kamar kecil menghadap selatan.",
        options = listOf(
            "Saya menyewa sebuah kamar kecil menghadap selatan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menyewa sebuah kamar kecil menghadap selatan.",
        audioToSpeak = "我租了一间朝南的小房间。"
    ),
    Exercise(
        id = "u20_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "图书馆 那栋 新 楼 非常 气派",
        targetPinyin = "Túshūguǎn nàdòng xīn lóu fēicháng qìpài",
        targetTranslation = "Gedung perpustakaan baru itu sangat megah.",
        sentenceWithBlank = "________ perpustakaan baru itu sangat megah.",
        options = listOf("kiri", "gedung", "kanan", "sebelah kiri"),
        correctAnswer = "gedung",
        audioToSpeak = "图书馆那栋新楼非常气派。"
    ),
    Exercise(
        id = "u20_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gedung perpustakaan baru itu sangat megah.",
        targetHanzi = "图书馆 那栋 新 楼 非常 气派",
        targetPinyin = "Túshūguǎn nàdòng xīn lóu fēicháng qìpài",
        wordChips = listOf("新:xīn", "图书馆:Túshūguǎn", "气派:qìpài", "非常:fēicháng", "楼:lóu", "那栋:nàdòng"),
        correctAnswer = "图书馆,那栋,新,楼,非常,气派",
        illustrationRes = 0,
        audioToSpeak = "图书馆那栋新楼非常气派。"
    ),
    Exercise(
        id = "u20_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya menyewa sebuah kamar kecil menghadap selatan.",
        targetHanzi = "我租 了一 间 朝南 的小 房间",
        targetPinyin = "Wǒzū leyì jiān cháonán dexiǎo fángjiān",
        wordChips = listOf("的小:dexiǎo", "朝南:cháonán", "了一:leyì", "间:jiān", "我租:Wǒzū", "房间:fángjiān"),
        correctAnswer = "我租,了一,间,朝南,的小,房间",
        audioToSpeak = "我租了一间朝南的小房间。"
    )
)
