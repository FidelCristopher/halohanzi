package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 1: Sesi, Adegan & Mengagumi
 * Kosakata: 场次 (chǎngcì), 场面 (chǎngmiàn), 观赏 (guānshǎng)
 */

val bab236Stage1Part1Exercises = listOf(
    Exercise(
        id = "u236_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末电影院增加了不少热门场次",
        targetPinyin = "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì",
        targetTranslation = "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
        dialogueSpeakerText = "音乐会结束时现场场面非常热烈",
        dialogueSpeakerPinyin = "Yīnyuèhuì jiéshù shí xiànchǎng chǎngmiàn fēicháng rèliè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电影院:diànyǐngyuàn", "热门:rèmén", "场次:chǎngcì", "增加了:zēngjiāle", "周末:Zhōumò", "不少:bùshǎo"),
        correctAnswer = "周末,电影院,增加了,不少,热门,场次",
        audioToSpeak = "周末电影院增加了不少热门场次。"
    ),
    Exercise(
        id = "u236_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "音乐会结束时现场场面非常热烈",
        targetPinyin = "Yīnyuèhuì jiéshù shí xiànchǎng chǎngmiàn fēicháng rèliè",
        targetTranslation = "Saat konser berakhir, suasana di lokasi sangat meriah.",
        dialogueSpeakerText = "周末电影院增加了不少热门场次",
        dialogueSpeakerPinyin = "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("结束:jiéshù", "音乐会:Yīnyuèhuì", "时:shí", "场面:chǎngmiàn", "现场:xiànchǎng", "热烈:rèliè", "非常:fēicháng"),
        correctAnswer = "音乐会,结束,时,现场,场面,非常,热烈",
        audioToSpeak = "音乐会结束时现场场面非常热烈。"
    ),
    Exercise(
        id = "u236_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末电影院增加了不少热门场次",
        targetPinyin = "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì",
        targetTranslation = "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
        sentenceWithBlank = "____ 电影院 增加了 不少 热门 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "场次:chǎngcì", "电影院:diànyǐngyuàn", "热门:rèmén"),
        correctAnswer = "周末,场次",
        audioToSpeak = "周末电影院增加了不少热门场次。"
    ),
    Exercise(
        id = "u236_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "音乐会结束时现场场面非常热烈",
        targetPinyin = "Yīnyuèhuì jiéshù shí xiànchǎng chǎngmiàn fēicháng rèliè",
        targetTranslation = "Saat konser berakhir, suasana di lokasi sangat meriah.",
        sentenceWithBlank = "____ 结束 时 现场 场面 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("音乐会:Yīnyuèhuì", "热烈:rèliè", "结束:jiéshù", "时:shí"),
        correctAnswer = "音乐会,热烈",
        audioToSpeak = "音乐会结束时现场场面非常热烈。"
    ),
    Exercise(
        id = "u236_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s1_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u236_s1_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u236_s1_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u236_s1_p1_p1_1", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u236_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s1_p1_p2_1", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s1_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u236_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u236_s1_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u236_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观赏",
        targetPinyin = "guānshǎng",
        targetTranslation = "menikmati pemandangan",
        correctAnswer = "menikmati pemandangan",
        audioToSpeak = "观赏",
        pictureOptions = listOf(
            PictureOption("u236_s1_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u236_s1_p1_q3_pc1_opt4", "menikmati pemandangan", "", R.drawable.art_tour_travel, true),
            PictureOption("u236_s1_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u236_s1_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u236_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宏大",
        targetPinyin = "hóngdà",
        targetTranslation = "megah / berskala besar",
        correctAnswer = "megah / berskala besar",
        audioToSpeak = "宏大",
        pictureOptions = listOf(
            PictureOption("u236_s1_p1_q3_pc2_opt3", "megah / berskala besar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u236_s1_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u236_s1_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u236_s1_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u236_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s1_p1_q3_1", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s1_p1_q3_2", "场面", "chǎngmiàn", "suasana / adegan"),
            MatchPairItem("u236_s1_p1_q3_3", "观赏", "guānshǎng", "menikmati pemandangan"),
            MatchPairItem("u236_s1_p1_q3_4", "宏大", "hóngdà", "megah / berskala besar")
        )
    ),
    Exercise(
        id = "u236_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah sesi / jadwal",
        sentenceWithBlank = "场次 (________)",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        correctAnswer = "changci",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "场次"
    ),
    Exercise(
        id = "u236_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana / adegan",
        sentenceWithBlank = "场面 (________)",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        correctAnswer = "changmian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "m", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "场面"
    ),
    Exercise(
        id = "u236_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 电影院 增加了 不少 热门 场次",
        targetPinyin = "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì",
        targetTranslation = "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
        options = listOf(
            "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
        audioToSpeak = "周末电影院增加了不少热门场次。"
    ),
    Exercise(
        id = "u236_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "音乐会 结束 时 现场 场面 非常 热烈",
        targetPinyin = "Yīnyuèhuì jiéshù shí xiànchǎng chǎngmiàn fēicháng rèliè",
        targetTranslation = "Saat konser berakhir, suasana di lokasi sangat meriah.",
        options = listOf(
            "Saat konser berakhir, suasana di lokasi sangat meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat konser berakhir, suasana di lokasi sangat meriah.",
        audioToSpeak = "音乐会结束时现场场面非常热烈。"
    ),
    Exercise(
        id = "u236_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 电影院 增加了 不少 热门 场次",
        targetPinyin = "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì",
        targetTranslation = "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
        sentenceWithBlank = "Arti dari 「场次」 adalah ________.",
        options = listOf("suasana", "megah", "jumlah sesi", "menikmati pemandangan"),
        correctAnswer = "jumlah sesi",
        audioToSpeak = "周末电影院增加了不少热门场次。"
    ),
    Exercise(
        id = "u236_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan bioskop menambah banyak jadwal tayang populer.",
        targetHanzi = "周末 电影院 增加了 不少 热门 场次",
        targetPinyin = "Zhōumò diànyǐngyuàn zēngjiāle bùshǎo rèmén chǎngcì",
        wordChips = listOf("电影院:diànyǐngyuàn", "热门:rèmén", "场次:chǎngcì", "增加了:zēngjiāle", "周末:Zhōumò", "不少:bùshǎo"),
        correctAnswer = "周末,电影院,增加了,不少,热门,场次",
        illustrationRes = 0,
        audioToSpeak = "周末电影院增加了不少热门场次。"
    ),
    Exercise(
        id = "u236_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat konser berakhir, suasana di lokasi sangat meriah.",
        targetHanzi = "音乐会 结束 时 现场 场面 非常 热烈",
        targetPinyin = "Yīnyuèhuì jiéshù shí xiànchǎng chǎngmiàn fēicháng rèliè",
        wordChips = listOf("结束:jiéshù", "音乐会:Yīnyuèhuì", "时:shí", "场面:chǎngmiàn", "现场:xiànchǎng", "热烈:rèliè", "非常:fēicháng"),
        correctAnswer = "音乐会,结束,时,现场,场面,非常,热烈",
        audioToSpeak = "音乐会结束时现场场面非常热烈。"
    )
)

val bab236Stage1Part2Exercises = listOf(
    Exercise(
        id = "u236_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s1_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u236_s1_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u236_s1_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u236_s1_p2_p1_1", "suasana / adegan", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u236_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观赏",
        targetPinyin = "guānshǎng",
        targetTranslation = "menikmati pemandangan",
        correctAnswer = "menikmati pemandangan",
        audioToSpeak = "观赏",
        pictureOptions = listOf(
            PictureOption("u236_s1_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u236_s1_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u236_s1_p2_p2_1", "menikmati pemandangan", "", R.drawable.art_tour_travel, true),
            PictureOption("u236_s1_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u236_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s1_p2_q3_pc1_opt2", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s1_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u236_s1_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u236_s1_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u236_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宏大",
        targetPinyin = "hóngdà",
        targetTranslation = "megah / berskala besar",
        correctAnswer = "megah / berskala besar",
        audioToSpeak = "宏大",
        pictureOptions = listOf(
            PictureOption("u236_s1_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u236_s1_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u236_s1_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u236_s1_p2_q3_pc2_opt1", "megah / berskala besar", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u236_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s1_p2_q3_1", "场面", "chǎngmiàn", "suasana / adegan"),
            MatchPairItem("u236_s1_p2_q3_2", "观赏", "guānshǎng", "menikmati pemandangan"),
            MatchPairItem("u236_s1_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s1_p2_q3_4", "宏大", "hóngdà", "megah / berskala besar")
        )
    ),
    Exercise(
        id = "u236_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana / adegan",
        sentenceWithBlank = "场面 (________)",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        correctAnswer = "changmian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "m", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "场面"
    ),
    Exercise(
        id = "u236_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menikmati pemandangan",
        sentenceWithBlank = "观赏 (________)",
        targetHanzi = "观赏",
        targetPinyin = "guānshǎng",
        correctAnswer = "guanshang",
        keyboardKeys = listOf("g", "u", "a", "n", "s", "h", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "观赏"
    ),
    Exercise(
        id = "u236_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 我们 去 公园 观赏 樱花 吧",
        targetPinyin = "Chūntiān wǒmen qù gōngyuán guānshǎng yīnghuā ba",
        targetTranslation = "Musim semi ayo kita pergi ke taman menikmati bunga sakura.",
        options = listOf(
            "Musim semi ayo kita pergi ke taman menikmati bunga sakura.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi ayo kita pergi ke taman menikmati bunga sakura.",
        audioToSpeak = "春天我们去公园观赏樱花吧。"
    ),
    Exercise(
        id = "u236_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 这部 电影 晚上 还有 两场 场次",
        targetPinyin = "Jīntiān zhèbù diànyǐng wǎnshang háiyǒu liǎngchǎng chǎngcì",
        targetTranslation = "Hari ini film ini masih ada dua jadwal tayang malam.",
        options = listOf(
            "Hari ini film ini masih ada dua jadwal tayang malam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini film ini masih ada dua jadwal tayang malam.",
        audioToSpeak = "今天这部电影晚上还有两场场次。"
    ),
    Exercise(
        id = "u236_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 我们 去 公园 观赏 樱花 吧",
        targetPinyin = "Chūntiān wǒmen qù gōngyuán guānshǎng yīnghuā ba",
        targetTranslation = "Musim semi ayo kita pergi ke taman menikmati bunga sakura.",
        sentenceWithBlank = "Arti dari 「场面」 adalah ________.",
        options = listOf("menikmati pemandangan", "jumlah sesi", "megah", "suasana"),
        correctAnswer = "suasana",
        audioToSpeak = "春天我们去公园观赏樱花吧。"
    ),
    Exercise(
        id = "u236_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi ayo kita pergi ke taman menikmati bunga sakura.",
        targetHanzi = "春天 我们 去 公园 观赏 樱花 吧",
        targetPinyin = "Chūntiān wǒmen qù gōngyuán guānshǎng yīnghuā ba",
        wordChips = listOf("我们:wǒmen", "春天:Chūntiān", "吧:ba", "观赏:guānshǎng", "樱花:yīnghuā", "公园:gōngyuán", "去:qù"),
        correctAnswer = "春天,我们,去,公园,观赏,樱花,吧",
        illustrationRes = 0,
        audioToSpeak = "春天我们去公园观赏樱花吧。"
    ),
    Exercise(
        id = "u236_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini film ini masih ada dua jadwal tayang malam.",
        targetHanzi = "今天 这部 电影 晚上 还有 两场 场次",
        targetPinyin = "Jīntiān zhèbù diànyǐng wǎnshang háiyǒu liǎngchǎng chǎngcì",
        wordChips = listOf("两场:liǎngchǎng", "今天:Jīntiān", "电影:diànyǐng", "晚上:wǎnshang", "场次:chǎngcì", "这部:zhèbù", "还有:háiyǒu"),
        correctAnswer = "今天,这部,电影,晚上,还有,两场,场次",
        audioToSpeak = "今天这部电影晚上还有两场场次。"
    )
)
