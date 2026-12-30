package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 1: Pertandingan, Pekan Olahraga & Atlet
 * Kosakata: 比赛 (bǐsài), 运动会 (yùndònghuì), 运动员 (yùndòngyuán)
 */

val bab46Stage1Part1Exercises = listOf(
    Exercise(
        id = "u46_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天学校举办秋季运动会",
        targetPinyin = "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì",
        targetTranslation = "Besok sekolah mengadakan pekan olahraga musim gugur.",
        dialogueSpeakerText = "运动员们在赛场上奋力拼搏",
        dialogueSpeakerPinyin = "Yùndòngyuán menzài sàichǎngshàng fènlì pīnbó",
        dialogueBlankIsFirst = true,
        wordChips = listOf("运动会:yùndònghuì", "明天:Míngtiān", "举办:jǔbàn", "秋季:qiūjì", "学校:xuéxiào"),
        correctAnswer = "明天,学校,举办,秋季,运动会",
        audioToSpeak = "明天学校举办秋季运动会。"
    ),
    Exercise(
        id = "u46_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "运动员们在赛场上奋力拼搏",
        targetPinyin = "Yùndòngyuán menzài sàichǎngshàng fènlì pīnbó",
        targetTranslation = "Para atlet berjuang sekuat tenaga di arena.",
        dialogueSpeakerText = "明天学校举办秋季运动会",
        dialogueSpeakerPinyin = "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("赛场上:sàichǎngshàng", "拼搏:pīnbó", "奋力:fènlì", "们在:menzài", "运动员:Yùndòngyuán"),
        correctAnswer = "运动员,们在,赛场上,奋力,拼搏",
        audioToSpeak = "运动员们在赛场上奋力拼搏。"
    ),
    Exercise(
        id = "u46_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天学校举办秋季运动会",
        targetPinyin = "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì",
        targetTranslation = "Besok sekolah mengadakan pekan olahraga musim gugur.",
        sentenceWithBlank = "____ 学校 举办 秋季 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "运动会:yùndònghuì", "举办:jǔbàn", "秋季:qiūjì"),
        correctAnswer = "明天,运动会",
        audioToSpeak = "明天学校举办秋季运动会。"
    ),
    Exercise(
        id = "u46_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "运动员们在赛场上奋力拼搏",
        targetPinyin = "Yùndòngyuán menzài sàichǎngshàng fènlì pīnbó",
        targetTranslation = "Para atlet berjuang sekuat tenaga di arena.",
        sentenceWithBlank = "____ 们在 赛场上 奋力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("运动员:Yùndòngyuán", "拼搏:pīnbó", "赛场上:sàichǎngshàng", "奋力:fènlì"),
        correctAnswer = "运动员,拼搏",
        audioToSpeak = "运动员们在赛场上奋力拼搏。"
    ),
    Exercise(
        id = "u46_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s1_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u46_s1_p1_p1_1", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u46_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_p2_1", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u46_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u46_s1_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u46_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        targetTranslation = "atlet / olahragawan",
        correctAnswer = "atlet / olahragawan",
        audioToSpeak = "运动员",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u46_s1_p1_q3_pc1_opt4", "atlet / olahragawan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s1_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s1_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u46_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        targetTranslation = "lapangan bola",
        correctAnswer = "lapangan bola",
        audioToSpeak = "球场",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u46_s1_p1_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u46_s1_p1_q3_pc2_opt3", "lapangan bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u46_s1_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u46_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p1_q3_1", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s1_p1_q3_2", "运动会", "yùndònghuì", "pekan olahraga"),
            MatchPairItem("u46_s1_p1_q3_3", "运动员", "yùndòngyuán", "atlet / olahragawan"),
            MatchPairItem("u46_s1_p1_q3_4", "球场", "qiúchǎng", "lapangan bola")
        )
    ),
    Exercise(
        id = "u46_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertandingan / lomba",
        sentenceWithBlank = "比赛 (________)",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        correctAnswer = "bisai",
        keyboardKeys = listOf("b", "i", "s", "a", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "比赛"
    ),
    Exercise(
        id = "u46_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan olahraga",
        sentenceWithBlank = "运动会 (________)",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        correctAnswer = "yundonghui",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "h", "i", "a", "e", "b", "j"),
        audioToSpeak = "运动会"
    ),
    Exercise(
        id = "u46_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 学校 举办 秋季 运动会",
        targetPinyin = "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì",
        targetTranslation = "Besok sekolah mengadakan pekan olahraga musim gugur.",
        options = listOf(
            "Besok sekolah mengadakan pekan olahraga musim gugur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok sekolah mengadakan pekan olahraga musim gugur.",
        audioToSpeak = "明天学校举办秋季运动会。"
    ),
    Exercise(
        id = "u46_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动员 们在 赛场上 奋力 拼搏",
        targetPinyin = "Yùndòngyuán menzài sàichǎngshàng fènlì pīnbó",
        targetTranslation = "Para atlet berjuang sekuat tenaga di arena.",
        options = listOf(
            "Para atlet berjuang sekuat tenaga di arena.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Para atlet berjuang sekuat tenaga di arena.",
        audioToSpeak = "运动员们在赛场上奋力拼搏。"
    ),
    Exercise(
        id = "u46_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 学校 举办 秋季 运动会",
        targetPinyin = "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì",
        targetTranslation = "Besok sekolah mengadakan pekan olahraga musim gugur.",
        sentenceWithBlank = "Arti dari 「比赛」 adalah ________.",
        options = listOf("atlet", "pekan olahraga", "lapangan bola", "pertandingan"),
        correctAnswer = "pertandingan",
        audioToSpeak = "明天学校举办秋季运动会。"
    ),
    Exercise(
        id = "u46_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok sekolah mengadakan pekan olahraga musim gugur.",
        targetHanzi = "明天 学校 举办 秋季 运动会",
        targetPinyin = "Míngtiān xuéxiào jǔbàn qiūjì yùndònghuì",
        wordChips = listOf("运动会:yùndònghuì", "明天:Míngtiān", "举办:jǔbàn", "秋季:qiūjì", "学校:xuéxiào"),
        correctAnswer = "明天,学校,举办,秋季,运动会",
        illustrationRes = 0,
        audioToSpeak = "明天学校举办秋季运动会。"
    ),
    Exercise(
        id = "u46_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Para atlet berjuang sekuat tenaga di arena.",
        targetHanzi = "运动员 们在 赛场上 奋力 拼搏",
        targetPinyin = "Yùndòngyuán menzài sàichǎngshàng fènlì pīnbó",
        wordChips = listOf("赛场上:sàichǎngshàng", "拼搏:pīnbó", "奋力:fènlì", "们在:menzài", "运动员:Yùndòngyuán"),
        correctAnswer = "运动员,们在,赛场上,奋力,拼搏",
        audioToSpeak = "运动员们在赛场上奋力拼搏。"
    )
)

val bab46Stage1Part2Exercises = listOf(
    Exercise(
        id = "u46_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_p1_1", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s1_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u46_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u46_s1_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u46_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        targetTranslation = "atlet / olahragawan",
        correctAnswer = "atlet / olahragawan",
        audioToSpeak = "运动员",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u46_s1_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u46_s1_p2_p2_1", "atlet / olahragawan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s1_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u46_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u46_s1_p2_q3_pc1_opt1", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s1_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u46_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u46_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        targetTranslation = "lapangan bola",
        correctAnswer = "lapangan bola",
        audioToSpeak = "球场",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_q3_pc2_opt1", "lapangan bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u46_s1_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u46_s1_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u46_s1_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u46_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p2_q3_1", "运动会", "yùndònghuì", "pekan olahraga"),
            MatchPairItem("u46_s1_p2_q3_2", "运动员", "yùndòngyuán", "atlet / olahragawan"),
            MatchPairItem("u46_s1_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s1_p2_q3_4", "球场", "qiúchǎng", "lapangan bola")
        )
    ),
    Exercise(
        id = "u46_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan olahraga",
        sentenceWithBlank = "运动会 (________)",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        correctAnswer = "yundonghui",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "h", "i", "a", "e", "b", "j"),
        audioToSpeak = "运动会"
    ),
    Exercise(
        id = "u46_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atlet / olahragawan",
        sentenceWithBlank = "运动员 (________)",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        correctAnswer = "yundongyuan",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "运动员"
    ),
    Exercise(
        id = "u46_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场篮球 比赛非常 精彩全场 观众不断 鼓掌 欢呼",
        targetPinyin = "Zhèchǎnglánqiú bǐsàifēicháng jīngcǎiquánchǎng guānzhòngbúduàn gǔzhǎng huānhū",
        targetTranslation = "Pertandingan basket ini sangat seru, seluruh penonton terus bertepuk tangan bersorak.",
        options = listOf(
            "Pertandingan basket ini sangat seru, seluruh penonton terus bertepuk tangan bersorak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertandingan basket ini sangat seru, seluruh penonton terus bertepuk tangan bersorak.",
        audioToSpeak = "这场篮球比赛非常精彩全场观众不断鼓掌欢呼。"
    ),
    Exercise(
        id = "u46_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校园运动会 上每位 运动员 都展现 出顽强 的体育精神",
        targetPinyin = "Xiàoyuányùndònghuì shàngměiwèi yùndòngyuán dōuzhǎnxiàn chūwánqiáng detǐyùjīngshén",
        targetTranslation = "Di pekan olahraga kampus setiap atlet menunjukkan semangat sportivitas tangguh.",
        options = listOf(
            "Di pekan olahraga kampus setiap atlet menunjukkan semangat sportivitas tangguh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pekan olahraga kampus setiap atlet menunjukkan semangat sportivitas tangguh.",
        audioToSpeak = "校园运动会上每位运动员都展现出顽强的体育精神。"
    ),
    Exercise(
        id = "u46_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这场篮球 比赛非常 精彩全场 观众不断 鼓掌 欢呼",
        targetPinyin = "Zhèchǎnglánqiú bǐsàifēicháng jīngcǎiquánchǎng guānzhòngbúduàn gǔzhǎng huānhū",
        targetTranslation = "Pertandingan basket ini sangat seru, seluruh penonton terus bertepuk tangan bersorak.",
        sentenceWithBlank = "Arti dari 「运动会」 adalah ________.",
        options = listOf("pertandingan", "pekan olahraga", "atlet", "lapangan bola"),
        correctAnswer = "pekan olahraga",
        audioToSpeak = "这场篮球比赛非常精彩全场观众不断鼓掌欢呼。"
    ),
    Exercise(
        id = "u46_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan basket ini sangat seru, seluruh penonton terus bertepuk tangan bersorak.",
        targetHanzi = "这场篮球 比赛非常 精彩全场 观众不断 鼓掌 欢呼",
        targetPinyin = "Zhèchǎnglánqiú bǐsàifēicháng jīngcǎiquánchǎng guānzhòngbúduàn gǔzhǎng huānhū",
        wordChips = listOf("这场篮球:Zhèchǎnglánqiú", "欢呼:huānhū", "观众不断:guānzhòngbúduàn", "鼓掌:gǔzhǎng", "比赛非常:bǐsàifēicháng", "精彩全场:jīngcǎiquánchǎng"),
        correctAnswer = "这场篮球,比赛非常,精彩全场,观众不断,鼓掌,欢呼",
        illustrationRes = 0,
        audioToSpeak = "这场篮球比赛非常精彩全场观众不断鼓掌欢呼。"
    ),
    Exercise(
        id = "u46_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di pekan olahraga kampus setiap atlet menunjukkan semangat sportivitas tangguh.",
        targetHanzi = "校园运动会 上每位 运动员 都展现 出顽强 的体育精神",
        targetPinyin = "Xiàoyuányùndònghuì shàngměiwèi yùndòngyuán dōuzhǎnxiàn chūwánqiáng detǐyùjīngshén",
        wordChips = listOf("都展现:dōuzhǎnxiàn", "上每位:shàngměiwèi", "校园运动会:Xiàoyuányùndònghuì", "出顽强:chūwánqiáng", "的体育精神:detǐyùjīngshén", "运动员:yùndòngyuán"),
        correctAnswer = "校园运动会,上每位,运动员,都展现,出顽强,的体育精神",
        audioToSpeak = "校园运动会上每位运动员都展现出顽强的体育精神。"
    )
)
