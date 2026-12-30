package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 5: Di Jalan & Berjarak
 * Kosakata: 路上 (lùshang), 离 (lí)
 */

val bab22Stage5Part1Exercises = listOf(
    Exercise(
        id = "u22_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "路上请注意安全",
        targetPinyin = "Lùshang qǐng zhùyì ānquán",
        targetTranslation = "Hati-hati di jalan ya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:qǐng", "路上:Lùshang", "安全:ānquán", "注意:zhùyì"),
        correctAnswer = "路上,请,注意,安全",
        audioToSpeak = "路上请注意安全。"
    ),
    Exercise(
        id = "u22_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校离我家很近",
        targetPinyin = "Xuéxiào lí wǒjiā hěn jìn",
        targetTranslation = "Sekolah sangat dekat dari rumah saya.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我家:wǒjiā", "学校:Xuéxiào", "离:lí", "很:hěn", "近:jìn"),
        correctAnswer = "学校,离,我家,很,近",
        audioToSpeak = "学校离我家很近。"
    ),
    Exercise(
        id = "u22_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "路上请注意安全",
        targetPinyin = "Lùshang qǐng zhùyì ānquán",
        targetTranslation = "Hati-hati di jalan ya.",
        sentenceWithBlank = "____ 请 注意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("路上:Lùshang", "安全:ānquán", "请:qǐng", "注意:zhùyì"),
        correctAnswer = "路上,安全",
        audioToSpeak = "路上请注意安全。"
    ),
    Exercise(
        id = "u22_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校离我家很近",
        targetPinyin = "Xuéxiào lí wǒjiā hěn jìn",
        targetTranslation = "Sekolah sangat dekat dari rumah saya.",
        sentenceWithBlank = "____ 离 我家 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "近:jìn", "我家:wǒjiā", "离:lí"),
        correctAnswer = "学校,近",
        audioToSpeak = "学校离我家很近。"
    ),
    Exercise(
        id = "u22_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路上",
        targetPinyin = "lùshang",
        targetTranslation = "di jalan / dalam perjalanan",
        correctAnswer = "di jalan / dalam perjalanan",
        audioToSpeak = "路上",
        pictureOptions = listOf(
            PictureOption("u22_s5_p1_p1_1", "di jalan / dalam perjalanan", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s5_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u22_s5_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u22_s5_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u22_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离",
        targetPinyin = "lí",
        targetTranslation = "berjarak dari",
        correctAnswer = "berjarak dari",
        audioToSpeak = "离",
        pictureOptions = listOf(
            PictureOption("u22_s5_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u22_s5_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u22_s5_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u22_s5_p1_p2_1", "berjarak dari", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u22_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s5_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u22_s5_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u22_s5_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u22_s5_p1_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u22_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s5_p1_q3_pc2_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u22_s5_p1_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u22_s5_p1_q3_pc2_opt3", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s5_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u22_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s5_p1_q3_1", "路上", "lùshang", "di jalan / dalam perjalanan"),
            MatchPairItem("u22_s5_p1_q3_2", "离", "lí", "berjarak dari"),
            MatchPairItem("u22_s5_p1_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s5_p1_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di jalan / dalam perjalanan",
        sentenceWithBlank = "路上 (________)",
        targetHanzi = "路上",
        targetPinyin = "lùshang",
        correctAnswer = "lushang",
        keyboardKeys = listOf("l", "u", "s", "h", "a", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "路上"
    ),
    Exercise(
        id = "u22_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjarak dari",
        sentenceWithBlank = "离 (________)",
        targetHanzi = "离",
        targetPinyin = "lí",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "离"
    ),
    Exercise(
        id = "u22_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "路上 请 注意 安全",
        targetPinyin = "Lùshang qǐng zhùyì ānquán",
        targetTranslation = "Hati-hati di jalan ya.",
        options = listOf(
            "Hati-hati di jalan ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hati-hati di jalan ya.",
        audioToSpeak = "路上请注意安全。"
    ),
    Exercise(
        id = "u22_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 离 我家 很 近",
        targetPinyin = "Xuéxiào lí wǒjiā hěn jìn",
        targetTranslation = "Sekolah sangat dekat dari rumah saya.",
        options = listOf(
            "Sekolah sangat dekat dari rumah saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sekolah sangat dekat dari rumah saya.",
        audioToSpeak = "学校离我家很近。"
    ),
    Exercise(
        id = "u22_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "路上 请 注意 安全",
        targetPinyin = "Lùshang qǐng zhùyì ānquán",
        targetTranslation = "Hati-hati di jalan ya.",
        sentenceWithBlank = "Hati-hati ________ ya.",
        options = listOf("di jalan", "kereta bawah tanah", "halte", "bus kota"),
        correctAnswer = "di jalan",
        audioToSpeak = "路上请注意安全。"
    ),
    Exercise(
        id = "u22_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hati-hati di jalan ya.",
        targetHanzi = "路上 请 注意 安全",
        targetPinyin = "Lùshang qǐng zhùyì ānquán",
        wordChips = listOf("请:qǐng", "路上:Lùshang", "安全:ānquán", "注意:zhùyì"),
        correctAnswer = "路上,请,注意,安全",
        illustrationRes = 0,
        audioToSpeak = "路上请注意安全。"
    ),
    Exercise(
        id = "u22_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sekolah sangat dekat dari rumah saya.",
        targetHanzi = "学校 离 我家 很 近",
        targetPinyin = "Xuéxiào lí wǒjiā hěn jìn",
        wordChips = listOf("我家:wǒjiā", "学校:Xuéxiào", "离:lí", "很:hěn", "近:jìn"),
        correctAnswer = "学校,离,我家,很,近",
        audioToSpeak = "学校离我家很近。"
    )
)

val bab22Stage5Part2Exercises = listOf(
    Exercise(
        id = "u22_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路上",
        targetPinyin = "lùshang",
        targetTranslation = "di jalan / dalam perjalanan",
        correctAnswer = "di jalan / dalam perjalanan",
        audioToSpeak = "路上",
        pictureOptions = listOf(
            PictureOption("u22_s5_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u22_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u22_s5_p2_p1_1", "di jalan / dalam perjalanan", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s5_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u22_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离",
        targetPinyin = "lí",
        targetTranslation = "berjarak dari",
        correctAnswer = "berjarak dari",
        audioToSpeak = "离",
        pictureOptions = listOf(
            PictureOption("u22_s5_p2_p2_1", "berjarak dari", "", R.drawable.art_work_clipboard, true),
            PictureOption("u22_s5_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u22_s5_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u22_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u22_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s5_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u22_s5_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u22_s5_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u22_s5_p2_q3_pc1_opt4", "bus kota", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u22_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s5_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u22_s5_p2_q3_pc2_opt2", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s5_p2_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u22_s5_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u22_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s5_p2_q3_1", "路上", "lùshang", "di jalan / dalam perjalanan"),
            MatchPairItem("u22_s5_p2_q3_2", "离", "lí", "berjarak dari"),
            MatchPairItem("u22_s5_p2_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s5_p2_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di jalan / dalam perjalanan",
        sentenceWithBlank = "路上 (________)",
        targetHanzi = "路上",
        targetPinyin = "lùshang",
        correctAnswer = "lushang",
        keyboardKeys = listOf("l", "u", "s", "h", "a", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "路上"
    ),
    Exercise(
        id = "u22_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjarak dari",
        sentenceWithBlank = "离 (________)",
        targetHanzi = "离",
        targetPinyin = "lí",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "离"
    ),
    Exercise(
        id = "u22_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才路上 遇到 一位 多年 未见的 朋友",
        targetPinyin = "Gāngcáilùshang yùdào yíwèi duōnián wèijiànde péngyou",
        targetTranslation = "Barusan di jalan bertemu teman lama yang bertahun-tahun tak jumpa.",
        options = listOf(
            "Barusan di jalan bertemu teman lama yang bertahun-tahun tak jumpa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barusan di jalan bertemu teman lama yang bertahun-tahun tak jumpa.",
        audioToSpeak = "刚才路上遇到一位多年未见的朋友。"
    ),
    Exercise(
        id = "u22_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酒店离 海边 很近 走路 五 分钟",
        targetPinyin = "Jiǔdiànlí hǎibiān hěnjìn zǒulù wǔ fēnzhōng",
        targetTranslation = "Hotel sangat dekat dari pantai, jalan kaki lima menit.",
        options = listOf(
            "Hotel sangat dekat dari pantai, jalan kaki lima menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hotel sangat dekat dari pantai, jalan kaki lima menit.",
        audioToSpeak = "酒店离海边很近走路五分钟。"
    ),
    Exercise(
        id = "u22_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚才路上 遇到 一位 多年 未见的 朋友",
        targetPinyin = "Gāngcáilùshang yùdào yíwèi duōnián wèijiànde péngyou",
        targetTranslation = "Barusan di jalan bertemu teman lama yang bertahun-tahun tak jumpa.",
        sentenceWithBlank = "Barusan ________ bertemu teman lama yang bertahun-tahun tak jumpa.",
        options = listOf("kereta bawah tanah", "halte", "di jalan", "bus kota"),
        correctAnswer = "di jalan",
        audioToSpeak = "刚才路上遇到一位多年未见的朋友。"
    ),
    Exercise(
        id = "u22_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barusan di jalan bertemu teman lama yang bertahun-tahun tak jumpa.",
        targetHanzi = "刚才路上 遇到 一位 多年 未见的 朋友",
        targetPinyin = "Gāngcáilùshang yùdào yíwèi duōnián wèijiànde péngyou",
        wordChips = listOf("朋友:péngyou", "未见的:wèijiànde", "刚才路上:Gāngcáilùshang", "多年:duōnián", "一位:yíwèi", "遇到:yùdào"),
        correctAnswer = "刚才路上,遇到,一位,多年,未见的,朋友",
        illustrationRes = 0,
        audioToSpeak = "刚才路上遇到一位多年未见的朋友。"
    ),
    Exercise(
        id = "u22_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hotel sangat dekat dari pantai, jalan kaki lima menit.",
        targetHanzi = "酒店离 海边 很近 走路 五 分钟",
        targetPinyin = "Jiǔdiànlí hǎibiān hěnjìn zǒulù wǔ fēnzhōng",
        wordChips = listOf("酒店离:Jiǔdiànlí", "五:wǔ", "海边:hǎibiān", "走路:zǒulù", "分钟:fēnzhōng", "很近:hěnjìn"),
        correctAnswer = "酒店离,海边,很近,走路,五,分钟",
        audioToSpeak = "酒店离海边很近走路五分钟。"
    )
)
