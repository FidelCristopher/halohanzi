package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 6: Kesempatan, Mendapatkan & Memperoleh
 * Kosakata: 机会 (jīhuì), 得到 (dédào), 得 (dé)
 */

val bab46Stage6Part1Exercises = listOf(
    Exercise(
        id = "u46_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次比赛是难得的机会",
        targetPinyin = "Zhècì bǐsàishì nándé de jīhuì",
        targetTranslation = "Pertandingan ini adalah kesempatan yang langka.",
        dialogueSpeakerText = "她凭借实力得到了冠军",
        dialogueSpeakerPinyin = "Tāpíngjiè shílì dédào le guànjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("难得:nándé", "机会:jīhuì", "这次:Zhècì", "比赛是:bǐsàishì", "的:de"),
        correctAnswer = "这次,比赛是,难得,的,机会",
        audioToSpeak = "这次比赛是难得的机会。"
    ),
    Exercise(
        id = "u46_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她凭借实力得到了冠军",
        targetPinyin = "Tāpíngjiè shílì dédào le guànjūn",
        targetTranslation = "Ia meraih gelar juara berkat kemampuannya.",
        dialogueSpeakerText = "这次比赛是难得的机会",
        dialogueSpeakerPinyin = "Zhècì bǐsàishì nándé de jīhuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "冠军:guànjūn", "实力:shílì", "得到:dédào", "她凭借:Tāpíngjiè"),
        correctAnswer = "她凭借,实力,得到,了,冠军",
        audioToSpeak = "她凭借实力得到了冠军。"
    ),
    Exercise(
        id = "u46_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次比赛是难得的机会",
        targetPinyin = "Zhècì bǐsàishì nándé de jīhuì",
        targetTranslation = "Pertandingan ini adalah kesempatan yang langka.",
        sentenceWithBlank = "____ 比赛是 难得 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "机会:jīhuì", "难得:nándé", "比赛是:bǐsàishì"),
        correctAnswer = "这次,机会",
        audioToSpeak = "这次比赛是难得的机会。"
    ),
    Exercise(
        id = "u46_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她凭借实力得到了冠军",
        targetPinyin = "Tāpíngjiè shílì dédào le guànjūn",
        targetTranslation = "Ia meraih gelar juara berkat kemampuannya.",
        sentenceWithBlank = "____ 实力 得到 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她凭借:Tāpíngjiè", "冠军:guànjūn", "了:le", "实力:shílì"),
        correctAnswer = "她凭借,冠军",
        audioToSpeak = "她凭借实力得到了冠军。"
    ),
    Exercise(
        id = "u46_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机会",
        targetPinyin = "jīhuì",
        targetTranslation = "peluang / kesempatan",
        correctAnswer = "peluang / kesempatan",
        audioToSpeak = "机会",
        pictureOptions = listOf(
            PictureOption("u46_s6_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u46_s6_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u46_s6_p1_p1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u46_s6_p1_p1_1", "peluang / kesempatan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u46_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        targetTranslation = "mendapatkan / meraih",
        correctAnswer = "mendapatkan / meraih",
        audioToSpeak = "得到",
        pictureOptions = listOf(
            PictureOption("u46_s6_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u46_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u46_s6_p1_p2_1", "mendapatkan / meraih", "", R.drawable.art_trans_go, true),
            PictureOption("u46_s6_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u46_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s6_p1_q3_pc1_opt2", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u46_s6_p1_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u46_s6_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u46_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s6_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s6_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u46_s6_p1_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u46_s6_p1_q3_pc2_opt1", "pekan olahraga", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u46_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s6_p1_q3_1", "机会", "jīhuì", "peluang / kesempatan"),
            MatchPairItem("u46_s6_p1_q3_2", "得到", "dédào", "mendapatkan / meraih"),
            MatchPairItem("u46_s6_p1_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s6_p1_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peluang / kesempatan",
        sentenceWithBlank = "机会 (________)",
        targetHanzi = "机会",
        targetPinyin = "jīhuì",
        correctAnswer = "jihui",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "机会"
    ),
    Exercise(
        id = "u46_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendapatkan / meraih",
        sentenceWithBlank = "得到 (________)",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        correctAnswer = "dedao",
        keyboardKeys = listOf("d", "e", "a", "o", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得到"
    ),
    Exercise(
        id = "u46_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 比赛是 难得 的 机会",
        targetPinyin = "Zhècì bǐsàishì nándé de jīhuì",
        targetTranslation = "Pertandingan ini adalah kesempatan yang langka.",
        options = listOf(
            "Pertandingan ini adalah kesempatan yang langka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertandingan ini adalah kesempatan yang langka.",
        audioToSpeak = "这次比赛是难得的机会。"
    ),
    Exercise(
        id = "u46_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她凭借 实力 得到 了 冠军",
        targetPinyin = "Tāpíngjiè shílì dédào le guànjūn",
        targetTranslation = "Ia meraih gelar juara berkat kemampuannya.",
        options = listOf(
            "Ia meraih gelar juara berkat kemampuannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia meraih gelar juara berkat kemampuannya.",
        audioToSpeak = "她凭借实力得到了冠军。"
    ),
    Exercise(
        id = "u46_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次 比赛是 难得 的 机会",
        targetPinyin = "Zhècì bǐsàishì nándé de jīhuì",
        targetTranslation = "Pertandingan ini adalah kesempatan yang langka.",
        sentenceWithBlank = "Arti dari 「机会」 adalah ________.",
        options = listOf("pekan olahraga", "peluang", "atlet", "pertandingan"),
        correctAnswer = "peluang",
        audioToSpeak = "这次比赛是难得的机会。"
    ),
    Exercise(
        id = "u46_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan ini adalah kesempatan yang langka.",
        targetHanzi = "这次 比赛是 难得 的 机会",
        targetPinyin = "Zhècì bǐsàishì nándé de jīhuì",
        wordChips = listOf("难得:nándé", "机会:jīhuì", "这次:Zhècì", "比赛是:bǐsàishì", "的:de"),
        correctAnswer = "这次,比赛是,难得,的,机会",
        illustrationRes = 0,
        audioToSpeak = "这次比赛是难得的机会。"
    ),
    Exercise(
        id = "u46_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia meraih gelar juara berkat kemampuannya.",
        targetHanzi = "她凭借 实力 得到 了 冠军",
        targetPinyin = "Tāpíngjiè shílì dédào le guànjūn",
        wordChips = listOf("了:le", "冠军:guànjūn", "实力:shílì", "得到:dédào", "她凭借:Tāpíngjiè"),
        correctAnswer = "她凭借,实力,得到,了,冠军",
        audioToSpeak = "她凭借实力得到了冠军。"
    )
)

val bab46Stage6Part2Exercises = listOf(
    Exercise(
        id = "u46_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        targetTranslation = "mendapatkan / meraih",
        correctAnswer = "mendapatkan / meraih",
        audioToSpeak = "得到",
        pictureOptions = listOf(
            PictureOption("u46_s6_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u46_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u46_s6_p2_p1_1", "mendapatkan / meraih", "", R.drawable.art_trans_go, true),
            PictureOption("u46_s6_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u46_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "dé",
        targetTranslation = "memperoleh",
        correctAnswer = "memperoleh",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u46_s6_p2_p2_1", "memperoleh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u46_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u46_s6_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u46_s6_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u46_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u46_s6_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u46_s6_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u46_s6_p2_q3_pc1_opt3", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u46_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s6_p2_q3_pc2_opt1", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s6_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s6_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s6_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u46_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s6_p2_q3_1", "得到", "dédào", "mendapatkan / meraih"),
            MatchPairItem("u46_s6_p2_q3_2", "得", "dé", "memperoleh"),
            MatchPairItem("u46_s6_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s6_p2_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendapatkan / meraih",
        sentenceWithBlank = "得到 (________)",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        correctAnswer = "dedao",
        keyboardKeys = listOf("d", "e", "a", "o", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得到"
    ),
    Exercise(
        id = "u46_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "dé",
        correctAnswer = "de",
        keyboardKeys = listOf("d", "e", "a", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得"
    ),
    Exercise(
        id = "u46_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "平时认真 准备机会 来临 时才能 稳稳 抓住",
        targetPinyin = "Píngshírènzhēn zhǔnbèijīhuì láilín shícáinéng wěnwěn zhuāzhù",
        targetTranslation = "Persiapkan diri dengan tekun sehari-hari agar bisa menangkap peluang saat datang.",
        options = listOf(
            "Persiapkan diri dengan tekun sehari-hari agar bisa menangkap peluang saat datang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Persiapkan diri dengan tekun sehari-hari agar bisa menangkap peluang saat datang.",
        audioToSpeak = "平时认真准备机会来临时才能稳稳抓住。"
    ),
    Exercise(
        id = "u46_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过团队 协作我们 不仅得了 奖牌还 收获了 珍贵友谊",
        targetPinyin = "Tōngguòtuánduì xiézuòwǒmen bùjǐndéle jiǎngpáihái shōuhuòle zhēnguìyǒuyì",
        targetTranslation = "Lewat kerja tim kita bukan hanya memperoleh medali, tapi juga persahabatan berharga.",
        options = listOf(
            "Lewat kerja tim kita bukan hanya memperoleh medali, tapi juga persahabatan berharga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lewat kerja tim kita bukan hanya memperoleh medali, tapi juga persahabatan berharga.",
        audioToSpeak = "通过团队协作我们不仅得了奖牌还收获了珍贵友谊。"
    ),
    Exercise(
        id = "u46_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "平时认真 准备机会 来临 时才能 稳稳 抓住",
        targetPinyin = "Píngshírènzhēn zhǔnbèijīhuì láilín shícáinéng wěnwěn zhuāzhù",
        targetTranslation = "Persiapkan diri dengan tekun sehari-hari agar bisa menangkap peluang saat datang.",
        sentenceWithBlank = "Arti dari 「得到」 adalah ________.",
        options = listOf("pertandingan", "atlet", "pekan olahraga", "mendapatkan"),
        correctAnswer = "mendapatkan",
        audioToSpeak = "平时认真准备机会来临时才能稳稳抓住。"
    ),
    Exercise(
        id = "u46_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persiapkan diri dengan tekun sehari-hari agar bisa menangkap peluang saat datang.",
        targetHanzi = "平时认真 准备机会 来临 时才能 稳稳 抓住",
        targetPinyin = "Píngshírènzhēn zhǔnbèijīhuì láilín shícáinéng wěnwěn zhuāzhù",
        wordChips = listOf("稳稳:wěnwěn", "来临:láilín", "平时认真:Píngshírènzhēn", "准备机会:zhǔnbèijīhuì", "抓住:zhuāzhù", "时才能:shícáinéng"),
        correctAnswer = "平时认真,准备机会,来临,时才能,稳稳,抓住",
        illustrationRes = 0,
        audioToSpeak = "平时认真准备机会来临时才能稳稳抓住。"
    ),
    Exercise(
        id = "u46_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lewat kerja tim kita bukan hanya memperoleh medali, tapi juga persahabatan berharga.",
        targetHanzi = "通过团队 协作我们 不仅得了 奖牌还 收获了 珍贵友谊",
        targetPinyin = "Tōngguòtuánduì xiézuòwǒmen bùjǐndéle jiǎngpáihái shōuhuòle zhēnguìyǒuyì",
        wordChips = listOf("不仅得了:bùjǐndéle", "协作我们:xiézuòwǒmen", "收获了:shōuhuòle", "珍贵友谊:zhēnguìyǒuyì", "通过团队:Tōngguòtuánduì", "奖牌还:jiǎngpáihái"),
        correctAnswer = "通过团队,协作我们,不仅得了,奖牌还,收获了,珍贵友谊",
        audioToSpeak = "通过团队协作我们不仅得了奖牌还收获了珍贵友谊。"
    )
)
