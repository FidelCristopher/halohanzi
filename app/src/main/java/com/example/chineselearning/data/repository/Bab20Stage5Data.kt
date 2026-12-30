package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 5: Di Dalam & Di Luar
 * Kosakata: 里面 (lǐmiàn), 外面 (wàimiàn)
 */

val bab20Stage5Part1Exercises = listOf(
    Exercise(
        id = "u20_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "盒子里面是什么",
        targetPinyin = "Hézi lǐmiàn shì shénme",
        targetTranslation = "Di dalam kotak ada apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "里面:lǐmiàn", "什么:shénme", "盒子:Hézi"),
        correctAnswer = "盒子,里面,是,什么",
        audioToSpeak = "盒子里面是什么。"
    ),
    Exercise(
        id = "u20_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面太阳很暖和",
        targetPinyin = "Wàimiàn tàiyáng hěn nuǎnhuo",
        targetTranslation = "Di luar sinar matahari sangat hangat.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "暖和:nuǎnhuo", "外面:Wàimiàn", "太阳:tàiyáng"),
        correctAnswer = "外面,太阳,很,暖和",
        audioToSpeak = "外面太阳很暖和。"
    ),
    Exercise(
        id = "u20_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "盒子里面是什么",
        targetPinyin = "Hézi lǐmiàn shì shénme",
        targetTranslation = "Di dalam kotak ada apa?",
        sentenceWithBlank = "____ 里面 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("盒子:Hézi", "什么:shénme", "是:shì", "里面:lǐmiàn"),
        correctAnswer = "盒子,什么",
        audioToSpeak = "盒子里面是什么。"
    ),
    Exercise(
        id = "u20_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面太阳很暖和",
        targetPinyin = "Wàimiàn tàiyáng hěn nuǎnhuo",
        targetTranslation = "Di luar sinar matahari sangat hangat.",
        sentenceWithBlank = "____ 太阳 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "暖和:nuǎnhuo", "很:hěn", "太阳:tàiyáng"),
        correctAnswer = "外面,暖和",
        audioToSpeak = "外面太阳很暖和。"
    ),
    Exercise(
        id = "u20_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里面",
        targetPinyin = "lǐmiàn",
        targetTranslation = "di dalam",
        correctAnswer = "di dalam",
        audioToSpeak = "里面",
        pictureOptions = listOf(
            PictureOption("u20_s5_p1_p1_1", "di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u20_s5_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u20_s5_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u20_s5_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u20_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外面",
        targetPinyin = "wàimiàn",
        targetTranslation = "di luar",
        correctAnswer = "di luar",
        audioToSpeak = "外面",
        pictureOptions = listOf(
            PictureOption("u20_s5_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u20_s5_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u20_s5_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u20_s5_p1_p2_1", "di luar", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u20_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s5_p1_q3_pc1_opt4", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u20_s5_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u20_s5_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u20_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s5_p1_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u20_s5_p1_q3_pc2_opt3", "sebelah kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s5_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u20_s5_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u20_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s5_p1_q3_1", "里面", "lǐmiàn", "di dalam"),
            MatchPairItem("u20_s5_p1_q3_2", "外面", "wàimiàn", "di luar"),
            MatchPairItem("u20_s5_p1_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s5_p1_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di dalam",
        sentenceWithBlank = "里面 (________)",
        targetHanzi = "里面",
        targetPinyin = "lǐmiàn",
        correctAnswer = "limian",
        keyboardKeys = listOf("l", "i", "m", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "里面"
    ),
    Exercise(
        id = "u20_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di luar",
        sentenceWithBlank = "外面 (________)",
        targetHanzi = "外面",
        targetPinyin = "wàimiàn",
        correctAnswer = "waimian",
        keyboardKeys = listOf("w", "a", "i", "m", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "外面"
    ),
    Exercise(
        id = "u20_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "盒子 里面 是 什么",
        targetPinyin = "Hézi lǐmiàn shì shénme",
        targetTranslation = "Di dalam kotak ada apa?",
        options = listOf(
            "Di dalam kotak ada apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kotak ada apa?",
        audioToSpeak = "盒子里面是什么。"
    ),
    Exercise(
        id = "u20_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 太阳 很 暖和",
        targetPinyin = "Wàimiàn tàiyáng hěn nuǎnhuo",
        targetTranslation = "Di luar sinar matahari sangat hangat.",
        options = listOf(
            "Di luar sinar matahari sangat hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar sinar matahari sangat hangat.",
        audioToSpeak = "外面太阳很暖和。"
    ),
    Exercise(
        id = "u20_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "盒子 里面 是 什么",
        targetPinyin = "Hézi lǐmiàn shì shénme",
        targetTranslation = "Di dalam kotak ada apa?",
        sentenceWithBlank = "________ kotak ada apa?",
        options = listOf("kiri", "di dalam", "kanan", "sebelah kiri"),
        correctAnswer = "di dalam",
        audioToSpeak = "盒子里面是什么。"
    ),
    Exercise(
        id = "u20_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kotak ada apa?",
        targetHanzi = "盒子 里面 是 什么",
        targetPinyin = "Hézi lǐmiàn shì shénme",
        wordChips = listOf("是:shì", "里面:lǐmiàn", "什么:shénme", "盒子:Hézi"),
        correctAnswer = "盒子,里面,是,什么",
        illustrationRes = 0,
        audioToSpeak = "盒子里面是什么。"
    ),
    Exercise(
        id = "u20_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar sinar matahari sangat hangat.",
        targetHanzi = "外面 太阳 很 暖和",
        targetPinyin = "Wàimiàn tàiyáng hěn nuǎnhuo",
        wordChips = listOf("很:hěn", "暖和:nuǎnhuo", "外面:Wàimiàn", "太阳:tàiyáng"),
        correctAnswer = "外面,太阳,很,暖和",
        audioToSpeak = "外面太阳很暖和。"
    )
)

val bab20Stage5Part2Exercises = listOf(
    Exercise(
        id = "u20_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里面",
        targetPinyin = "lǐmiàn",
        targetTranslation = "di dalam",
        correctAnswer = "di dalam",
        audioToSpeak = "里面",
        pictureOptions = listOf(
            PictureOption("u20_s5_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u20_s5_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u20_s5_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u20_s5_p2_p1_1", "di dalam", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u20_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外面",
        targetPinyin = "wàimiàn",
        targetTranslation = "di luar",
        correctAnswer = "di luar",
        audioToSpeak = "外面",
        pictureOptions = listOf(
            PictureOption("u20_s5_p2_p2_1", "di luar", "", R.drawable.art_pos_out, true),
            PictureOption("u20_s5_p2_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u20_s5_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u20_s5_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u20_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s5_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u20_s5_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u20_s5_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u20_s5_p2_q3_pc1_opt1", "kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s5_p2_q3_pc2_opt3", "sebelah kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s5_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u20_s5_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u20_s5_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u20_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s5_p2_q3_1", "里面", "lǐmiàn", "di dalam"),
            MatchPairItem("u20_s5_p2_q3_2", "外面", "wàimiàn", "di luar"),
            MatchPairItem("u20_s5_p2_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s5_p2_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di dalam",
        sentenceWithBlank = "里面 (________)",
        targetHanzi = "里面",
        targetPinyin = "lǐmiàn",
        correctAnswer = "limian",
        keyboardKeys = listOf("l", "i", "m", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "里面"
    ),
    Exercise(
        id = "u20_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di luar",
        sentenceWithBlank = "外面 (________)",
        targetHanzi = "外面",
        targetPinyin = "wàimiàn",
        correctAnswer = "waimian",
        keyboardKeys = listOf("w", "a", "i", "m", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "外面"
    ),
    Exercise(
        id = "u20_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "屋子 里面 开着 空调 非常 凉快",
        targetPinyin = "Wūzi lǐmiàn kāizhe kōngtiáo fēicháng liángkuai",
        targetTranslation = "Di dalam ruangan AC menyala, sangat sejuk.",
        options = listOf(
            "Di dalam ruangan AC menyala, sangat sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam ruangan AC menyala, sangat sejuk.",
        audioToSpeak = "屋子里面开着空调非常凉快。"
    ),
    Exercise(
        id = "u20_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 下着 小雨 出门 记得带 雨伞",
        targetPinyin = "Wàimiàn xiàzhe xiǎoyǔ chūmén jìdedài yǔsǎn",
        targetTranslation = "Di luar turun hujan gerimis, ingat bawa payung saat keluar.",
        options = listOf(
            "Di luar turun hujan gerimis, ingat bawa payung saat keluar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar turun hujan gerimis, ingat bawa payung saat keluar.",
        audioToSpeak = "外面下着小雨出门记得带雨伞。"
    ),
    Exercise(
        id = "u20_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "屋子 里面 开着 空调 非常 凉快",
        targetPinyin = "Wūzi lǐmiàn kāizhe kōngtiáo fēicháng liángkuai",
        targetTranslation = "Di dalam ruangan AC menyala, sangat sejuk.",
        sentenceWithBlank = "________ ruangan AC menyala, sangat sejuk.",
        options = listOf("sebelah kiri", "kiri", "di dalam", "kanan"),
        correctAnswer = "di dalam",
        audioToSpeak = "屋子里面开着空调非常凉快。"
    ),
    Exercise(
        id = "u20_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam ruangan AC menyala, sangat sejuk.",
        targetHanzi = "屋子 里面 开着 空调 非常 凉快",
        targetPinyin = "Wūzi lǐmiàn kāizhe kōngtiáo fēicháng liángkuai",
        wordChips = listOf("凉快:liángkuai", "开着:kāizhe", "空调:kōngtiáo", "非常:fēicháng", "屋子:Wūzi", "里面:lǐmiàn"),
        correctAnswer = "屋子,里面,开着,空调,非常,凉快",
        illustrationRes = 0,
        audioToSpeak = "屋子里面开着空调非常凉快。"
    ),
    Exercise(
        id = "u20_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar turun hujan gerimis, ingat bawa payung saat keluar.",
        targetHanzi = "外面 下着 小雨 出门 记得带 雨伞",
        targetPinyin = "Wàimiàn xiàzhe xiǎoyǔ chūmén jìdedài yǔsǎn",
        wordChips = listOf("下着:xiàzhe", "小雨:xiǎoyǔ", "出门:chūmén", "记得带:jìdedài", "外面:Wàimiàn", "雨伞:yǔsǎn"),
        correctAnswer = "外面,下着,小雨,出门,记得带,雨伞",
        audioToSpeak = "外面下着小雨出门记得带雨伞。"
    )
)
