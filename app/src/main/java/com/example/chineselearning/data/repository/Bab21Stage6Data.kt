package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 6: Turun ke Sana & Datang ke Sini
 * Kosakata: 下去 (xiàqù), 过来 (guòlái)
 */

val bab21Stage6Part1Exercises = listOf(
    Exercise(
        id = "u21_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我下去拿个快递",
        targetPinyin = "Wǒ xiàqù ná gè kuàidì",
        targetTranslation = "Saya turun sebentar mengambil paket.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快递:kuàidì", "拿:ná", "我:Wǒ", "个:gè", "下去:xiàqù"),
        correctAnswer = "我,下去,拿,个,快递",
        audioToSpeak = "我下去拿个快递。"
    ),
    Exercise(
        id = "u21_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请过来坐这儿聊",
        targetPinyin = "Qǐng guòlái zuò zhèr liáo",
        targetTranslation = "Silakan kemari duduk ngobrol di sini.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("过来:guòlái", "聊:liáo", "坐:zuò", "请:Qǐng", "这儿:zhèr"),
        correctAnswer = "请,过来,坐,这儿,聊",
        audioToSpeak = "请过来坐这儿聊。"
    ),
    Exercise(
        id = "u21_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我下去拿个快递",
        targetPinyin = "Wǒ xiàqù ná gè kuàidì",
        targetTranslation = "Saya turun sebentar mengambil paket.",
        sentenceWithBlank = "____ 下去 拿 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "快递:kuàidì", "拿:ná", "个:gè"),
        correctAnswer = "我,快递",
        audioToSpeak = "我下去拿个快递。"
    ),
    Exercise(
        id = "u21_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请过来坐这儿聊",
        targetPinyin = "Qǐng guòlái zuò zhèr liáo",
        targetTranslation = "Silakan kemari duduk ngobrol di sini.",
        sentenceWithBlank = "____ 过来 坐 这儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "聊:liáo", "过来:guòlái", "坐:zuò"),
        correctAnswer = "请,聊",
        audioToSpeak = "请过来坐这儿聊。"
    ),
    Exercise(
        id = "u21_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下去",
        targetPinyin = "xiàqù",
        targetTranslation = "turun ke sana",
        correctAnswer = "turun ke sana",
        audioToSpeak = "下去",
        pictureOptions = listOf(
            PictureOption("u21_s6_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u21_s6_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u21_s6_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u21_s6_p1_p1_1", "turun ke sana", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u21_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过来",
        targetPinyin = "guòlái",
        targetTranslation = "kemari / menyeberang ke sini",
        correctAnswer = "kemari / menyeberang ke sini",
        audioToSpeak = "过来",
        pictureOptions = listOf(
            PictureOption("u21_s6_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u21_s6_p1_p2_1", "kemari / menyeberang ke sini", "", R.drawable.art_trans_go, true),
            PictureOption("u21_s6_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u21_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u21_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s6_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u21_s6_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u21_s6_p1_q3_pc1_opt1", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s6_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u21_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s6_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u21_s6_p1_q3_pc2_opt4", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s6_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u21_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u21_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s6_p1_q3_1", "下去", "xiàqù", "turun ke sana"),
            MatchPairItem("u21_s6_p1_q3_2", "过来", "guòlái", "kemari / menyeberang ke sini"),
            MatchPairItem("u21_s6_p1_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s6_p1_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun ke sana",
        sentenceWithBlank = "下去 (________)",
        targetHanzi = "下去",
        targetPinyin = "xiàqù",
        correctAnswer = "xiaqu",
        keyboardKeys = listOf("x", "i", "a", "q", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下去"
    ),
    Exercise(
        id = "u21_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemari / menyeberang ke sini",
        sentenceWithBlank = "过来 (________)",
        targetHanzi = "过来",
        targetPinyin = "guòlái",
        correctAnswer = "guolai",
        keyboardKeys = listOf("g", "u", "o", "l", "a", "i", "e", "b", "d", "h", "j", "m"),
        audioToSpeak = "过来"
    ),
    Exercise(
        id = "u21_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 下去 拿 个 快递",
        targetPinyin = "Wǒ xiàqù ná gè kuàidì",
        targetTranslation = "Saya turun sebentar mengambil paket.",
        options = listOf(
            "Saya turun sebentar mengambil paket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya turun sebentar mengambil paket.",
        audioToSpeak = "我下去拿个快递。"
    ),
    Exercise(
        id = "u21_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 过来 坐 这儿 聊",
        targetPinyin = "Qǐng guòlái zuò zhèr liáo",
        targetTranslation = "Silakan kemari duduk ngobrol di sini.",
        options = listOf(
            "Silakan kemari duduk ngobrol di sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan kemari duduk ngobrol di sini.",
        audioToSpeak = "请过来坐这儿聊。"
    ),
    Exercise(
        id = "u21_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 下去 拿 个 快递",
        targetPinyin = "Wǒ xiàqù ná gè kuàidì",
        targetTranslation = "Saya turun sebentar mengambil paket.",
        sentenceWithBlank = "Arti dari 「下去」 adalah ________.",
        options = listOf("turun ke sana", "masuk ke sana", "masuk ke sini", "masuk"),
        correctAnswer = "turun ke sana",
        audioToSpeak = "我下去拿个快递。"
    ),
    Exercise(
        id = "u21_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya turun sebentar mengambil paket.",
        targetHanzi = "我 下去 拿 个 快递",
        targetPinyin = "Wǒ xiàqù ná gè kuàidì",
        wordChips = listOf("快递:kuàidì", "拿:ná", "我:Wǒ", "个:gè", "下去:xiàqù"),
        correctAnswer = "我,下去,拿,个,快递",
        illustrationRes = 0,
        audioToSpeak = "我下去拿个快递。"
    ),
    Exercise(
        id = "u21_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan kemari duduk ngobrol di sini.",
        targetHanzi = "请 过来 坐 这儿 聊",
        targetPinyin = "Qǐng guòlái zuò zhèr liáo",
        wordChips = listOf("过来:guòlái", "聊:liáo", "坐:zuò", "请:Qǐng", "这儿:zhèr"),
        correctAnswer = "请,过来,坐,这儿,聊",
        audioToSpeak = "请过来坐这儿聊。"
    )
)

val bab21Stage6Part2Exercises = listOf(
    Exercise(
        id = "u21_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下去",
        targetPinyin = "xiàqù",
        targetTranslation = "turun ke sana",
        correctAnswer = "turun ke sana",
        audioToSpeak = "下去",
        pictureOptions = listOf(
            PictureOption("u21_s6_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u21_s6_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u21_s6_p2_p1_1", "turun ke sana", "", R.drawable.art_pos_down, true),
            PictureOption("u21_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u21_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过来",
        targetPinyin = "guòlái",
        targetTranslation = "kemari / menyeberang ke sini",
        correctAnswer = "kemari / menyeberang ke sini",
        audioToSpeak = "过来",
        pictureOptions = listOf(
            PictureOption("u21_s6_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u21_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u21_s6_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u21_s6_p2_p2_1", "kemari / menyeberang ke sini", "", R.drawable.art_trans_go, true)
        )
    ),
    Exercise(
        id = "u21_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s6_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u21_s6_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u21_s6_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u21_s6_p2_q3_pc1_opt1", "masuk", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u21_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s6_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u21_s6_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u21_s6_p2_q3_pc2_opt2", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s6_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u21_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s6_p2_q3_1", "下去", "xiàqù", "turun ke sana"),
            MatchPairItem("u21_s6_p2_q3_2", "过来", "guòlái", "kemari / menyeberang ke sini"),
            MatchPairItem("u21_s6_p2_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s6_p2_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun ke sana",
        sentenceWithBlank = "下去 (________)",
        targetHanzi = "下去",
        targetPinyin = "xiàqù",
        correctAnswer = "xiaqu",
        keyboardKeys = listOf("x", "i", "a", "q", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下去"
    ),
    Exercise(
        id = "u21_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemari / menyeberang ke sini",
        sentenceWithBlank = "过来 (________)",
        targetHanzi = "过来",
        targetPinyin = "guòlái",
        correctAnswer = "guolai",
        keyboardKeys = listOf("g", "u", "o", "l", "a", "i", "e", "b", "d", "h", "j", "m"),
        audioToSpeak = "过来"
    ),
    Exercise(
        id = "u21_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "楼梯 有点儿 滑下去 时 扶好 扶手",
        targetPinyin = "Lóutī yǒudiǎnr huáxiàqù shí fúhǎo fúshǒu",
        targetTranslation = "Tangga agak licin, saat turun pegang pegangannya.",
        options = listOf(
            "Tangga agak licin, saat turun pegang pegangannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tangga agak licin, saat turun pegang pegangannya.",
        audioToSpeak = "楼梯有点儿滑下去时扶好扶手。"
    ),
    Exercise(
        id = "u21_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友们 听到 消息 立刻跑 过来 祝贺",
        targetPinyin = "Péngyoumen tīngdào xiāoxi lìkèpǎo guòlái zhùhè",
        targetTranslation = "Teman-teman mendengar kabar langsung berlari kemari memberi selamat.",
        options = listOf(
            "Teman-teman mendengar kabar langsung berlari kemari memberi selamat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman-teman mendengar kabar langsung berlari kemari memberi selamat.",
        audioToSpeak = "朋友们听到消息立刻跑过来祝贺。"
    ),
    Exercise(
        id = "u21_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "楼梯 有点儿 滑下去 时 扶好 扶手",
        targetPinyin = "Lóutī yǒudiǎnr huáxiàqù shí fúhǎo fúshǒu",
        targetTranslation = "Tangga agak licin, saat turun pegang pegangannya.",
        sentenceWithBlank = "Arti dari 「下去」 adalah ________.",
        options = listOf("turun ke sana", "masuk ke sana", "masuk", "masuk ke sini"),
        correctAnswer = "turun ke sana",
        audioToSpeak = "楼梯有点儿滑下去时扶好扶手。"
    ),
    Exercise(
        id = "u21_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tangga agak licin, saat turun pegang pegangannya.",
        targetHanzi = "楼梯 有点儿 滑下去 时 扶好 扶手",
        targetPinyin = "Lóutī yǒudiǎnr huáxiàqù shí fúhǎo fúshǒu",
        wordChips = listOf("楼梯:Lóutī", "滑下去:huáxiàqù", "时:shí", "扶好:fúhǎo", "扶手:fúshǒu", "有点儿:yǒudiǎnr"),
        correctAnswer = "楼梯,有点儿,滑下去,时,扶好,扶手",
        illustrationRes = 0,
        audioToSpeak = "楼梯有点儿滑下去时扶好扶手。"
    ),
    Exercise(
        id = "u21_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman-teman mendengar kabar langsung berlari kemari memberi selamat.",
        targetHanzi = "朋友们 听到 消息 立刻跑 过来 祝贺",
        targetPinyin = "Péngyoumen tīngdào xiāoxi lìkèpǎo guòlái zhùhè",
        wordChips = listOf("过来:guòlái", "朋友们:Péngyoumen", "听到:tīngdào", "立刻跑:lìkèpǎo", "祝贺:zhùhè", "消息:xiāoxi"),
        correctAnswer = "朋友们,听到,消息,立刻跑,过来,祝贺",
        audioToSpeak = "朋友们听到消息立刻跑过来祝贺。"
    )
)
