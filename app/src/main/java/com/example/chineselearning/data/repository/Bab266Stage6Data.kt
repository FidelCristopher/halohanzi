package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 6: Sengketa, Duta Besar & Mengerahkan Tenaga
 * Kosakata: 纠纷 (jiūfēn), 大使 (dàshǐ), 使劲 (shǐjìn)
 */

val bab266Stage6Part1Exercises = listOf(
    Exercise(
        id = "u266_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "邻里之间发生小纠纷最好友好协商",
        targetPinyin = "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng",
        targetTranslation = "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
        dialogueSpeakerText = "文化大使为两国友谊做出了重要贡献",
        dialogueSpeakerPinyin = "Wénhuà dàshǐwèi liǎngguó yǒuyì zuòchū le zhòngyào gòngxiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("邻里:Línlǐ", "纠纷:jiūfēn", "协商:xiéshāng", "发生:fāshēng", "之间:zhījiān", "最好:zuìhǎo", "友好:yǒuhǎo", "小:xiǎo"),
        correctAnswer = "邻里,之间,发生,小,纠纷,最好,友好,协商",
        audioToSpeak = "邻里之间发生小纠纷最好友好协商。"
    ),
    Exercise(
        id = "u266_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "文化大使为两国友谊做出了重要贡献",
        targetPinyin = "Wénhuà dàshǐwèi liǎngguó yǒuyì zuòchū le zhòngyào gòngxiàn",
        targetTranslation = "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara.",
        dialogueSpeakerText = "邻里之间发生小纠纷最好友好协商",
        dialogueSpeakerPinyin = "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("两国:liǎngguó", "重要:zhòngyào", "了:le", "大使为:dàshǐwèi", "友谊:yǒuyì", "文化:Wénhuà", "做出:zuòchū", "贡献:gòngxiàn"),
        correctAnswer = "文化,大使为,两国,友谊,做出,了,重要,贡献",
        audioToSpeak = "文化大使为两国友谊做出了重要贡献。"
    ),
    Exercise(
        id = "u266_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "邻里之间发生小纠纷最好友好协商",
        targetPinyin = "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng",
        targetTranslation = "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
        sentenceWithBlank = "____ 之间 发生 小 纠纷 最好 友好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("邻里:Línlǐ", "协商:xiéshāng", "纠纷:jiūfēn", "发生:fāshēng"),
        correctAnswer = "邻里,协商",
        audioToSpeak = "邻里之间发生小纠纷最好友好协商。"
    ),
    Exercise(
        id = "u266_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "文化大使为两国友谊做出了重要贡献",
        targetPinyin = "Wénhuà dàshǐwèi liǎngguó yǒuyì zuòchū le zhòngyào gòngxiàn",
        targetTranslation = "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara.",
        sentenceWithBlank = "____ 大使为 两国 友谊 做出 了 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("文化:Wénhuà", "贡献:gòngxiàn", "两国:liǎngguó", "重要:zhòngyào"),
        correctAnswer = "文化,贡献",
        audioToSpeak = "文化大使为两国友谊做出了重要贡献。"
    ),
    Exercise(
        id = "u266_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纠纷",
        targetPinyin = "jiūfēn",
        targetTranslation = "perselisihan / sengketa",
        correctAnswer = "perselisihan / sengketa",
        audioToSpeak = "纠纷",
        pictureOptions = listOf(
            PictureOption("u266_s6_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u266_s6_p1_p1_1", "perselisihan / sengketa", "", R.drawable.art_tour_travel, true),
            PictureOption("u266_s6_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u266_s6_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u266_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大使",
        targetPinyin = "dàshǐ",
        targetTranslation = "duta besar",
        correctAnswer = "duta besar",
        audioToSpeak = "大使",
        pictureOptions = listOf(
            PictureOption("u266_s6_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u266_s6_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u266_s6_p1_p2_1", "duta besar", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s6_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u266_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s6_p1_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u266_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u266_s6_p1_q3_pc1_opt2", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s6_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u266_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s6_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u266_s6_p1_q3_pc2_opt4", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s6_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u266_s6_p1_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u266_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s6_p1_q3_1", "纠纷", "jiūfēn", "perselisihan / sengketa"),
            MatchPairItem("u266_s6_p1_q3_2", "大使", "dàshǐ", "duta besar"),
            MatchPairItem("u266_s6_p1_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s6_p1_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perselisihan / sengketa",
        sentenceWithBlank = "纠纷 (________)",
        targetHanzi = "纠纷",
        targetPinyin = "jiūfēn",
        correctAnswer = "jiufen",
        keyboardKeys = listOf("j", "i", "u", "f", "e", "n", "a", "o", "b", "d", "g", "h"),
        audioToSpeak = "纠纷"
    ),
    Exercise(
        id = "u266_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "duta besar",
        sentenceWithBlank = "大使 (________)",
        targetHanzi = "大使",
        targetPinyin = "dàshǐ",
        correctAnswer = "dashi",
        keyboardKeys = listOf("d", "a", "s", "h", "i", "e", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "大使"
    ),
    Exercise(
        id = "u266_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邻里 之间 发生 小 纠纷 最好 友好 协商",
        targetPinyin = "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng",
        targetTranslation = "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
        options = listOf(
            "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
        audioToSpeak = "邻里之间发生小纠纷最好友好协商。"
    ),
    Exercise(
        id = "u266_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文化 大使为 两国 友谊 做出 了 重要 贡献",
        targetPinyin = "Wénhuà dàshǐwèi liǎngguó yǒuyì zuòchū le zhòngyào gòngxiàn",
        targetTranslation = "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara.",
        options = listOf(
            "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara.",
        audioToSpeak = "文化大使为两国友谊做出了重要贡献。"
    ),
    Exercise(
        id = "u266_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "邻里 之间 发生 小 纠纷 最好 友好 协商",
        targetPinyin = "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng",
        targetTranslation = "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
        sentenceWithBlank = "Jika terjadi ________ kecil antartetangga, sebaiknya musyawarah baik-baik.",
        options = listOf("makna", "perselisihan", "andaikan", "syarat utama"),
        correctAnswer = "perselisihan",
        audioToSpeak = "邻里之间发生小纠纷最好友好协商。"
    ),
    Exercise(
        id = "u266_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika terjadi perselisihan kecil antartetangga, sebaiknya musyawarah baik-baik.",
        targetHanzi = "邻里 之间 发生 小 纠纷 最好 友好 协商",
        targetPinyin = "Línlǐ zhījiān fāshēng xiǎo jiūfēn zuìhǎo yǒuhǎo xiéshāng",
        wordChips = listOf("邻里:Línlǐ", "纠纷:jiūfēn", "协商:xiéshāng", "发生:fāshēng", "之间:zhījiān", "最好:zuìhǎo", "友好:yǒuhǎo", "小:xiǎo"),
        correctAnswer = "邻里,之间,发生,小,纠纷,最好,友好,协商",
        illustrationRes = 0,
        audioToSpeak = "邻里之间发生小纠纷最好友好协商。"
    ),
    Exercise(
        id = "u266_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Duta budaya memberi kontribusi penting bagi persahabatan kedua negara.",
        targetHanzi = "文化 大使为 两国 友谊 做出 了 重要 贡献",
        targetPinyin = "Wénhuà dàshǐwèi liǎngguó yǒuyì zuòchū le zhòngyào gòngxiàn",
        wordChips = listOf("两国:liǎngguó", "重要:zhòngyào", "了:le", "大使为:dàshǐwèi", "友谊:yǒuyì", "文化:Wénhuà", "做出:zuòchū", "贡献:gòngxiàn"),
        correctAnswer = "文化,大使为,两国,友谊,做出,了,重要,贡献",
        audioToSpeak = "文化大使为两国友谊做出了重要贡献。"
    )
)

val bab266Stage6Part2Exercises = listOf(
    Exercise(
        id = "u266_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大使",
        targetPinyin = "dàshǐ",
        targetTranslation = "duta besar",
        correctAnswer = "duta besar",
        audioToSpeak = "大使",
        pictureOptions = listOf(
            PictureOption("u266_s6_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u266_s6_p2_p1_1", "duta besar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u266_s6_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u266_s6_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u266_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使劲",
        targetPinyin = "shǐjìn",
        targetTranslation = "mengerahkan tenaga",
        correctAnswer = "mengerahkan tenaga",
        audioToSpeak = "使劲",
        pictureOptions = listOf(
            PictureOption("u266_s6_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u266_s6_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u266_s6_p2_p2_1", "mengerahkan tenaga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u266_s6_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u266_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s6_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u266_s6_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u266_s6_p2_q3_pc1_opt1", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s6_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u266_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s6_p2_q3_pc2_opt4", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s6_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u266_s6_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u266_s6_p2_q3_pc2_opt2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u266_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s6_p2_q3_1", "大使", "dàshǐ", "duta besar"),
            MatchPairItem("u266_s6_p2_q3_2", "使劲", "shǐjìn", "mengerahkan tenaga"),
            MatchPairItem("u266_s6_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s6_p2_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "duta besar",
        sentenceWithBlank = "大使 (________)",
        targetHanzi = "大使",
        targetPinyin = "dàshǐ",
        correctAnswer = "dashi",
        keyboardKeys = listOf("d", "a", "s", "h", "i", "e", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "大使"
    ),
    Exercise(
        id = "u266_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengerahkan tenaga",
        sentenceWithBlank = "使劲 (________)",
        targetHanzi = "使劲",
        targetPinyin = "shǐjìn",
        correctAnswer = "shijin",
        keyboardKeys = listOf("s", "h", "i", "j", "n", "a", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "使劲"
    ),
    Exercise(
        id = "u266_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "瓶盖 拧得 太紧 我 使劲 才把 它 打开",
        targetPinyin = "Pínggài nǐngde tàijǐn wǒ shǐjìn cáibǎ tā dǎkāi",
        targetTranslation = "Tutup botol terlalu kencang, saya mengerahkan tenaga baru bisa membukanya.",
        options = listOf(
            "Tutup botol terlalu kencang, saya mengerahkan tenaga baru bisa membukanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tutup botol terlalu kencang, saya mengerahkan tenaga baru bisa membukanya.",
        audioToSpeak = "瓶盖拧得太紧我使劲才把它打开。"
    ),
    Exercise(
        id = "u266_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "拔河 比赛 时 大家 使劲 往后 拉 绳子",
        targetPinyin = "Báhé bǐsài shí dàjiā shǐjìn wǎnghòu lā shéngzi",
        targetTranslation = "Saat lomba tarik tambang, semua mengerahkan tenaga menarik tali ke belakang.",
        options = listOf(
            "Saat lomba tarik tambang, semua mengerahkan tenaga menarik tali ke belakang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat lomba tarik tambang, semua mengerahkan tenaga menarik tali ke belakang.",
        audioToSpeak = "拔河比赛时大家使劲往后拉绳子。"
    ),
    Exercise(
        id = "u266_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "瓶盖 拧得 太紧 我 使劲 才把 它 打开",
        targetPinyin = "Pínggài nǐngde tàijǐn wǒ shǐjìn cáibǎ tā dǎkāi",
        targetTranslation = "Tutup botol terlalu kencang, saya mengerahkan tenaga baru bisa membukanya.",
        sentenceWithBlank = "Arti dari 「大使」 adalah ________.",
        options = listOf("duta besar", "makna", "andaikan", "syarat utama"),
        correctAnswer = "duta besar",
        audioToSpeak = "瓶盖拧得太紧我使劲才把它打开。"
    ),
    Exercise(
        id = "u266_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tutup botol terlalu kencang, saya mengerahkan tenaga baru bisa membukanya.",
        targetHanzi = "瓶盖 拧得 太紧 我 使劲 才把 它 打开",
        targetPinyin = "Pínggài nǐngde tàijǐn wǒ shǐjìn cáibǎ tā dǎkāi",
        wordChips = listOf("瓶盖:Pínggài", "它:tā", "太紧:tàijǐn", "打开:dǎkāi", "我:wǒ", "使劲:shǐjìn", "才把:cáibǎ", "拧得:nǐngde"),
        correctAnswer = "瓶盖,拧得,太紧,我,使劲,才把,它,打开",
        illustrationRes = 0,
        audioToSpeak = "瓶盖拧得太紧我使劲才把它打开。"
    ),
    Exercise(
        id = "u266_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat lomba tarik tambang, semua mengerahkan tenaga menarik tali ke belakang.",
        targetHanzi = "拔河 比赛 时 大家 使劲 往后 拉 绳子",
        targetPinyin = "Báhé bǐsài shí dàjiā shǐjìn wǎnghòu lā shéngzi",
        wordChips = listOf("拔河:Báhé", "使劲:shǐjìn", "拉:lā", "比赛:bǐsài", "往后:wǎnghòu", "绳子:shéngzi", "时:shí", "大家:dàjiā"),
        correctAnswer = "拔河,比赛,时,大家,使劲,往后,拉,绳子",
        audioToSpeak = "拔河比赛时大家使劲往后拉绳子。"
    )
)
