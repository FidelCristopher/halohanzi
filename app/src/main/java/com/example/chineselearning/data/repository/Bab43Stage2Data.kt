package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 2: Koran, Berita & Surat
 * Kosakata: 报纸 (bàozhǐ), 新闻 (xīnwén), 信 (xìn)
 */

val bab43Stage2Part1Exercises = listOf(
    Exercise(
        id = "u43_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷早上爱看报纸",
        targetPinyin = "Yéye zǎoshang ài kàn bàozhǐ",
        targetTranslation = "Kakek pagi hari suka membaca koran.",
        dialogueSpeakerText = "今天的新闻你看了吗",
        dialogueSpeakerPinyin = "Jīntiān de xīnwén nǐkàn lema",
        dialogueBlankIsFirst = true,
        wordChips = listOf("报纸:bàozhǐ", "爷爷:Yéye", "早上:zǎoshang", "看:kàn", "爱:ài"),
        correctAnswer = "爷爷,早上,爱,看,报纸",
        audioToSpeak = "爷爷早上爱看报纸。"
    ),
    Exercise(
        id = "u43_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的新闻你看了吗",
        targetPinyin = "Jīntiān de xīnwén nǐkàn lema",
        targetTranslation = "Apakah kamu sudah lihat berita hari ini?",
        dialogueSpeakerText = "爷爷早上爱看报纸",
        dialogueSpeakerPinyin = "Yéye zǎoshang ài kàn bàozhǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你看:nǐkàn", "新闻:xīnwén", "今天:Jīntiān", "了吗:lema", "的:de"),
        correctAnswer = "今天,的,新闻,你看,了吗",
        audioToSpeak = "今天的新闻你看了吗。"
    ),
    Exercise(
        id = "u43_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷早上爱看报纸",
        targetPinyin = "Yéye zǎoshang ài kàn bàozhǐ",
        targetTranslation = "Kakek pagi hari suka membaca koran.",
        sentenceWithBlank = "____ 早上 爱 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "报纸:bàozhǐ", "早上:zǎoshang", "看:kàn"),
        correctAnswer = "爷爷,报纸",
        audioToSpeak = "爷爷早上爱看报纸。"
    ),
    Exercise(
        id = "u43_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的新闻你看了吗",
        targetPinyin = "Jīntiān de xīnwén nǐkàn lema",
        targetTranslation = "Apakah kamu sudah lihat berita hari ini?",
        sentenceWithBlank = "____ 的 新闻 你看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了吗:lema", "你看:nǐkàn", "新闻:xīnwén"),
        correctAnswer = "今天,了吗",
        audioToSpeak = "今天的新闻你看了吗。"
    ),
    Exercise(
        id = "u43_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        targetTranslation = "koran cetak",
        correctAnswer = "koran cetak",
        audioToSpeak = "报纸",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u43_s2_p1_p1_1", "koran cetak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s2_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u43_s2_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u43_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        targetTranslation = "berita",
        correctAnswer = "berita",
        audioToSpeak = "新闻",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s2_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u43_s2_p1_p2_1", "berita", "", R.drawable.art_digi_camera, true),
            PictureOption("u43_s2_p1_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u43_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u43_s2_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u43_s2_p1_q3_pc1_opt1", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s2_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u43_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s2_p1_q3_pc2_opt1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s2_p1_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u43_s2_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u43_s2_p1_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u43_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p1_q3_1", "报纸", "bàozhǐ", "koran cetak"),
            MatchPairItem("u43_s2_p1_q3_2", "新闻", "xīnwén", "berita"),
            MatchPairItem("u43_s2_p1_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s2_p1_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koran cetak",
        sentenceWithBlank = "报纸 (________)",
        targetHanzi = "报纸",
        targetPinyin = "bàozhǐ",
        correctAnswer = "baozhi",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "i", "e", "u", "d", "g", "j", "l"),
        audioToSpeak = "报纸"
    ),
    Exercise(
        id = "u43_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berita",
        sentenceWithBlank = "新闻 (________)",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        correctAnswer = "xinwen",
        keyboardKeys = listOf("x", "i", "n", "w", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "新闻"
    ),
    Exercise(
        id = "u43_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 早上 爱 看 报纸",
        targetPinyin = "Yéye zǎoshang ài kàn bàozhǐ",
        targetTranslation = "Kakek pagi hari suka membaca koran.",
        options = listOf(
            "Kakek pagi hari suka membaca koran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek pagi hari suka membaca koran.",
        audioToSpeak = "爷爷早上爱看报纸。"
    ),
    Exercise(
        id = "u43_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 的 新闻 你看 了吗",
        targetPinyin = "Jīntiān de xīnwén nǐkàn lema",
        targetTranslation = "Apakah kamu sudah lihat berita hari ini?",
        options = listOf(
            "Apakah kamu sudah lihat berita hari ini?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu sudah lihat berita hari ini?",
        audioToSpeak = "今天的新闻你看了吗。"
    ),
    Exercise(
        id = "u43_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 早上 爱 看 报纸",
        targetPinyin = "Yéye zǎoshang ài kàn bàozhǐ",
        targetTranslation = "Kakek pagi hari suka membaca koran.",
        sentenceWithBlank = "Arti dari 「报纸」 adalah ________.",
        options = listOf("buku elektronik", "situs web", "headphone", "koran cetak"),
        correctAnswer = "koran cetak",
        audioToSpeak = "爷爷早上爱看报纸。"
    ),
    Exercise(
        id = "u43_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek pagi hari suka membaca koran.",
        targetHanzi = "爷爷 早上 爱 看 报纸",
        targetPinyin = "Yéye zǎoshang ài kàn bàozhǐ",
        wordChips = listOf("报纸:bàozhǐ", "爷爷:Yéye", "早上:zǎoshang", "看:kàn", "爱:ài"),
        correctAnswer = "爷爷,早上,爱,看,报纸",
        illustrationRes = 0,
        audioToSpeak = "爷爷早上爱看报纸。"
    ),
    Exercise(
        id = "u43_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah kamu sudah lihat berita hari ini?",
        targetHanzi = "今天 的 新闻 你看 了吗",
        targetPinyin = "Jīntiān de xīnwén nǐkàn lema",
        wordChips = listOf("你看:nǐkàn", "新闻:xīnwén", "今天:Jīntiān", "了吗:lema", "的:de"),
        correctAnswer = "今天,的,新闻,你看,了吗",
        audioToSpeak = "今天的新闻你看了吗。"
    )
)

val bab43Stage2Part2Exercises = listOf(
    Exercise(
        id = "u43_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        targetTranslation = "berita",
        correctAnswer = "berita",
        audioToSpeak = "新闻",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s2_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u43_s2_p2_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u43_s2_p2_p1_1", "berita", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u43_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信",
        targetPinyin = "xìn",
        targetTranslation = "surat pos",
        correctAnswer = "surat pos",
        audioToSpeak = "信",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s2_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u43_s2_p2_p2_1", "surat pos", "", R.drawable.art_edu_notebook, true),
            PictureOption("u43_s2_p2_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u43_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u43_s2_p2_q3_pc1_opt4", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s2_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s2_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u43_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s2_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u43_s2_p2_q3_pc2_opt2", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s2_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u43_s2_p2_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u43_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s2_p2_q3_1", "新闻", "xīnwén", "berita"),
            MatchPairItem("u43_s2_p2_q3_2", "信", "xìn", "surat pos"),
            MatchPairItem("u43_s2_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s2_p2_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berita",
        sentenceWithBlank = "新闻 (________)",
        targetHanzi = "新闻",
        targetPinyin = "xīnwén",
        correctAnswer = "xinwen",
        keyboardKeys = listOf("x", "i", "n", "w", "e", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "新闻"
    ),
    Exercise(
        id = "u43_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "surat pos",
        sentenceWithBlank = "信 (________)",
        targetHanzi = "信",
        targetPinyin = "xìn",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "信"
    ),
    Exercise(
        id = "u43_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然现在 手机看新闻 很快但 爸爸还是 喜欢订 报纸",
        targetPinyin = "Suīránxiànzài shǒujīkànxīnwén hěnkuàidàn bàbaháishì xǐhuandìng bàozhǐ",
        targetTranslation = "Meski baca berita di ponsel cepat, ayah tetap suka berlangganan koran.",
        options = listOf(
            "Meski baca berita di ponsel cepat, ayah tetap suka berlangganan koran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski baca berita di ponsel cepat, ayah tetap suka berlangganan koran.",
        audioToSpeak = "虽然现在手机看新闻很快但爸爸还是喜欢订报纸。"
    ),
    Exercise(
        id = "u43_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "收到老 同学手写 的一 封信我 心里特别 温暖",
        targetPinyin = "Shōudàolǎo tóngxuéshǒuxiě deyì fēngxìnwǒ xīnlǐtèbié wēnnuǎn",
        targetTranslation = "Menerima sepucuk surat tulisan tangan teman lama membuat hati sangat hangat.",
        options = listOf(
            "Menerima sepucuk surat tulisan tangan teman lama membuat hati sangat hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menerima sepucuk surat tulisan tangan teman lama membuat hati sangat hangat.",
        audioToSpeak = "收到老同学手写的一封信我心里特别温暖。"
    ),
    Exercise(
        id = "u43_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "虽然现在 手机看新闻 很快但 爸爸还是 喜欢订 报纸",
        targetPinyin = "Suīránxiànzài shǒujīkànxīnwén hěnkuàidàn bàbaháishì xǐhuandìng bàozhǐ",
        targetTranslation = "Meski baca berita di ponsel cepat, ayah tetap suka berlangganan koran.",
        sentenceWithBlank = "Meski baca ________ di ponsel cepat, ayah tetap suka berlangganan koran.",
        options = listOf("situs web", "buku elektronik", "berita", "headphone"),
        correctAnswer = "berita",
        audioToSpeak = "虽然现在手机看新闻很快但爸爸还是喜欢订报纸。"
    ),
    Exercise(
        id = "u43_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski baca berita di ponsel cepat, ayah tetap suka berlangganan koran.",
        targetHanzi = "虽然现在 手机看新闻 很快但 爸爸还是 喜欢订 报纸",
        targetPinyin = "Suīránxiànzài shǒujīkànxīnwén hěnkuàidàn bàbaháishì xǐhuandìng bàozhǐ",
        wordChips = listOf("报纸:bàozhǐ", "爸爸还是:bàbaháishì", "手机看新闻:shǒujīkànxīnwén", "虽然现在:Suīránxiànzài", "喜欢订:xǐhuandìng", "很快但:hěnkuàidàn"),
        correctAnswer = "虽然现在,手机看新闻,很快但,爸爸还是,喜欢订,报纸",
        illustrationRes = 0,
        audioToSpeak = "虽然现在手机看新闻很快但爸爸还是喜欢订报纸。"
    ),
    Exercise(
        id = "u43_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menerima sepucuk surat tulisan tangan teman lama membuat hati sangat hangat.",
        targetHanzi = "收到老 同学手写 的一 封信我 心里特别 温暖",
        targetPinyin = "Shōudàolǎo tóngxuéshǒuxiě deyì fēngxìnwǒ xīnlǐtèbié wēnnuǎn",
        wordChips = listOf("温暖:wēnnuǎn", "同学手写:tóngxuéshǒuxiě", "的一:deyì", "封信我:fēngxìnwǒ", "收到老:Shōudàolǎo", "心里特别:xīnlǐtèbié"),
        correctAnswer = "收到老,同学手写,的一,封信我,心里特别,温暖",
        audioToSpeak = "收到老同学手写的一封信我心里特别温暖。"
    )
)
