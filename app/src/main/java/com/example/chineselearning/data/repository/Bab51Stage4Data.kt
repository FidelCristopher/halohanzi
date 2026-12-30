package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 4: Percaya, Aneh & Berpendapat
 * Kosakata: 相信 (xiāngxìn), 奇怪 (qíguài), 认为 (rènwéi)
 */

val bab51Stage4Part1Exercises = listOf(
    Exercise(
        id = "u51_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我相信你一定能成功",
        targetPinyin = "Wǒxiāngxìn nǐ yídìng néng chénggōng",
        targetTranslation = "Saya percaya kamu pasti bisa berhasil.",
        dialogueSpeakerText = "真奇怪钥匙怎么不见了",
        dialogueSpeakerPinyin = "Zhēnqíguài yàoshi zěnme bújiàn le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("能:néng", "成功:chénggōng", "一定:yídìng", "我相信:Wǒxiāngxìn", "你:nǐ"),
        correctAnswer = "我相信,你,一定,能,成功",
        audioToSpeak = "我相信你一定能成功。"
    ),
    Exercise(
        id = "u51_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真奇怪钥匙怎么不见了",
        targetPinyin = "Zhēnqíguài yàoshi zěnme bújiàn le",
        targetTranslation = "Sungguh aneh, kenapa kuncinya hilang?",
        dialogueSpeakerText = "我相信你一定能成功",
        dialogueSpeakerPinyin = "Wǒxiāngxìn nǐ yídìng néng chénggōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真奇怪:Zhēnqíguài", "钥匙:yàoshi", "不见:bújiàn", "怎么:zěnme", "了:le"),
        correctAnswer = "真奇怪,钥匙,怎么,不见,了",
        audioToSpeak = "真奇怪钥匙怎么不见了。"
    ),
    Exercise(
        id = "u51_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我相信你一定能成功",
        targetPinyin = "Wǒxiāngxìn nǐ yídìng néng chénggōng",
        targetTranslation = "Saya percaya kamu pasti bisa berhasil.",
        sentenceWithBlank = "____ 你 一定 能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我相信:Wǒxiāngxìn", "成功:chénggōng", "能:néng", "一定:yídìng"),
        correctAnswer = "我相信,成功",
        audioToSpeak = "我相信你一定能成功。"
    ),
    Exercise(
        id = "u51_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真奇怪钥匙怎么不见了",
        targetPinyin = "Zhēnqíguài yàoshi zěnme bújiàn le",
        targetTranslation = "Sungguh aneh, kenapa kuncinya hilang?",
        sentenceWithBlank = "____ 钥匙 怎么 不见 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真奇怪:Zhēnqíguài", "了:le", "钥匙:yàoshi", "不见:bújiàn"),
        correctAnswer = "真奇怪,了",
        audioToSpeak = "真奇怪钥匙怎么不见了。"
    ),
    Exercise(
        id = "u51_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相信",
        targetPinyin = "xiāngxìn",
        targetTranslation = "percaya / meyakini",
        correctAnswer = "percaya / meyakini",
        audioToSpeak = "相信",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u51_s4_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u51_s4_p1_p1_1", "percaya / meyakini", "", R.drawable.art_rel_handshake, true),
            PictureOption("u51_s4_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u51_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        targetTranslation = "aneh / janggal",
        correctAnswer = "aneh / janggal",
        audioToSpeak = "奇怪",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u51_s4_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u51_s4_p1_p2_1", "aneh / janggal", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u51_s4_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u51_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u51_s4_p1_q3_pc1_opt2", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s4_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s4_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u51_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u51_s4_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s4_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u51_s4_p1_q3_pc2_opt3", "sedih / duka", "", R.drawable.art_expr_sigh, true)
        )
    ),
    Exercise(
        id = "u51_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p1_q3_1", "相信", "xiāngxìn", "percaya / meyakini"),
            MatchPairItem("u51_s4_p1_q3_2", "奇怪", "qíguài", "aneh / janggal"),
            MatchPairItem("u51_s4_p1_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s4_p1_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "percaya / meyakini",
        sentenceWithBlank = "相信 (________)",
        targetHanzi = "相信",
        targetPinyin = "xiāngxìn",
        correctAnswer = "xiangxin",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "相信"
    ),
    Exercise(
        id = "u51_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aneh / janggal",
        sentenceWithBlank = "奇怪 (________)",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        correctAnswer = "qiguai",
        keyboardKeys = listOf("q", "i", "g", "u", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "奇怪"
    ),
    Exercise(
        id = "u51_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我相信 你 一定 能 成功",
        targetPinyin = "Wǒxiāngxìn nǐ yídìng néng chénggōng",
        targetTranslation = "Saya percaya kamu pasti bisa berhasil.",
        options = listOf(
            "Saya percaya kamu pasti bisa berhasil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya percaya kamu pasti bisa berhasil.",
        audioToSpeak = "我相信你一定能成功。"
    ),
    Exercise(
        id = "u51_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真奇怪 钥匙 怎么 不见 了",
        targetPinyin = "Zhēnqíguài yàoshi zěnme bújiàn le",
        targetTranslation = "Sungguh aneh, kenapa kuncinya hilang?",
        options = listOf(
            "Sungguh aneh, kenapa kuncinya hilang?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sungguh aneh, kenapa kuncinya hilang?",
        audioToSpeak = "真奇怪钥匙怎么不见了。"
    ),
    Exercise(
        id = "u51_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我相信 你 一定 能 成功",
        targetPinyin = "Wǒxiāngxìn nǐ yídìng néng chénggōng",
        targetTranslation = "Saya percaya kamu pasti bisa berhasil.",
        sentenceWithBlank = "Saya ________ kamu pasti bisa berhasil.",
        options = listOf("sedih", "marah", "gembira", "percaya"),
        correctAnswer = "percaya",
        audioToSpeak = "我相信你一定能成功。"
    ),
    Exercise(
        id = "u51_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya percaya kamu pasti bisa berhasil.",
        targetHanzi = "我相信 你 一定 能 成功",
        targetPinyin = "Wǒxiāngxìn nǐ yídìng néng chénggōng",
        wordChips = listOf("能:néng", "成功:chénggōng", "一定:yídìng", "我相信:Wǒxiāngxìn", "你:nǐ"),
        correctAnswer = "我相信,你,一定,能,成功",
        illustrationRes = 0,
        audioToSpeak = "我相信你一定能成功。"
    ),
    Exercise(
        id = "u51_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sungguh aneh, kenapa kuncinya hilang?",
        targetHanzi = "真奇怪 钥匙 怎么 不见 了",
        targetPinyin = "Zhēnqíguài yàoshi zěnme bújiàn le",
        wordChips = listOf("真奇怪:Zhēnqíguài", "钥匙:yàoshi", "不见:bújiàn", "怎么:zěnme", "了:le"),
        correctAnswer = "真奇怪,钥匙,怎么,不见,了",
        audioToSpeak = "真奇怪钥匙怎么不见了。"
    )
)

val bab51Stage4Part2Exercises = listOf(
    Exercise(
        id = "u51_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        targetTranslation = "aneh / janggal",
        correctAnswer = "aneh / janggal",
        audioToSpeak = "奇怪",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_p1_1", "aneh / janggal", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u51_s4_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u51_s4_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u51_s4_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u51_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认为",
        targetPinyin = "rènwéi",
        targetTranslation = "berpendapat",
        correctAnswer = "berpendapat",
        audioToSpeak = "认为",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u51_s4_p2_p2_1", "berpendapat", "", R.drawable.art_expr_hmm_think, true),
            PictureOption("u51_s4_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u51_s4_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u51_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u51_s4_p2_q3_pc1_opt2", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s4_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s4_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u51_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u51_s4_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u51_s4_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u51_s4_p2_q3_pc2_opt3", "sedih / duka", "", R.drawable.art_expr_sigh, true)
        )
    ),
    Exercise(
        id = "u51_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p2_q3_1", "奇怪", "qíguài", "aneh / janggal"),
            MatchPairItem("u51_s4_p2_q3_2", "认为", "rènwéi", "berpendapat"),
            MatchPairItem("u51_s4_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s4_p2_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aneh / janggal",
        sentenceWithBlank = "奇怪 (________)",
        targetHanzi = "奇怪",
        targetPinyin = "qíguài",
        correctAnswer = "qiguai",
        keyboardKeys = listOf("q", "i", "g", "u", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "奇怪"
    ),
    Exercise(
        id = "u51_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berpendapat",
        sentenceWithBlank = "认为 (________)",
        targetHanzi = "认为",
        targetPinyin = "rènwéi",
        correctAnswer = "renwei",
        keyboardKeys = listOf("r", "e", "n", "w", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "认为"
    ),
    Exercise(
        id = "u51_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我认为 每天坚持 阅读半 小时是最 值得的 自我投资",
        targetPinyin = "Wǒrènwéi měitiānjiānchí yuèdúbàn xiǎoshíshìzuì zhídede zìwǒtóuzī",
        targetTranslation = "Saya berpendapat membaca rutin setengah jam tiap hari adalah investasi diri terbaik.",
        options = listOf(
            "Saya berpendapat membaca rutin setengah jam tiap hari adalah investasi diri terbaik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya berpendapat membaca rutin setengah jam tiap hari adalah investasi diri terbaik.",
        audioToSpeak = "我认为每天坚持阅读半小时是最值得的自我投资。"
    ),
    Exercise(
        id = "u51_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "彼此信任 互相相信是 维系良好 合作 关系的 重要基础",
        targetPinyin = "Bǐcǐxìnrèn hùxiāngxiāngxìnshì wéixìliánghǎo hézuò guānxide zhòngyàojīchǔ",
        targetTranslation = "Saling percaya adalah fondasi penting menjaga hubungan kerja sama yang baik.",
        options = listOf(
            "Saling percaya adalah fondasi penting menjaga hubungan kerja sama yang baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saling percaya adalah fondasi penting menjaga hubungan kerja sama yang baik.",
        audioToSpeak = "彼此信任互相相信是维系良好合作关系的重要基础。"
    ),
    Exercise(
        id = "u51_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我认为 每天坚持 阅读半 小时是最 值得的 自我投资",
        targetPinyin = "Wǒrènwéi měitiānjiānchí yuèdúbàn xiǎoshíshìzuì zhídede zìwǒtóuzī",
        targetTranslation = "Saya berpendapat membaca rutin setengah jam tiap hari adalah investasi diri terbaik.",
        sentenceWithBlank = "Arti dari 「奇怪」 adalah ________.",
        options = listOf("gembira", "aneh", "marah", "sedih"),
        correctAnswer = "aneh",
        audioToSpeak = "我认为每天坚持阅读半小时是最值得的自我投资。"
    ),
    Exercise(
        id = "u51_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya berpendapat membaca rutin setengah jam tiap hari adalah investasi diri terbaik.",
        targetHanzi = "我认为 每天坚持 阅读半 小时是最 值得的 自我投资",
        targetPinyin = "Wǒrènwéi měitiānjiānchí yuèdúbàn xiǎoshíshìzuì zhídede zìwǒtóuzī",
        wordChips = listOf("阅读半:yuèdúbàn", "自我投资:zìwǒtóuzī", "我认为:Wǒrènwéi", "小时是最:xiǎoshíshìzuì", "值得的:zhídede", "每天坚持:měitiānjiānchí"),
        correctAnswer = "我认为,每天坚持,阅读半,小时是最,值得的,自我投资",
        illustrationRes = 0,
        audioToSpeak = "我认为每天坚持阅读半小时是最值得的自我投资。"
    ),
    Exercise(
        id = "u51_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saling percaya adalah fondasi penting menjaga hubungan kerja sama yang baik.",
        targetHanzi = "彼此信任 互相相信是 维系良好 合作 关系的 重要基础",
        targetPinyin = "Bǐcǐxìnrèn hùxiāngxiāngxìnshì wéixìliánghǎo hézuò guānxide zhòngyàojīchǔ",
        wordChips = listOf("彼此信任:Bǐcǐxìnrèn", "关系的:guānxide", "合作:hézuò", "重要基础:zhòngyàojīchǔ", "互相相信是:hùxiāngxiāngxìnshì", "维系良好:wéixìliánghǎo"),
        correctAnswer = "彼此信任,互相相信是,维系良好,合作,关系的,重要基础",
        audioToSpeak = "彼此信任互相相信是维系良好合作关系的重要基础。"
    )
)
