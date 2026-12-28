package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 4: Realistis, Hemat & Kuota Data
 * Kosakata: 切实 (qièshí), 实惠 (shíhuì), 流量 (liúliàng)
 */

val bab233Stage4Part1Exercises = listOf(
    Exercise(
        id = "u233_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "切实",
        targetPinyin = "qièshí",
        targetTranslation = "realistis dan nyata",
        correctAnswer = "realistis dan nyata",
        audioToSpeak = "切实",
        pictureOptions = listOf(
            PictureOption("u233_s4_p1_p1_1", "realistis dan nyata", "", R.drawable.art_tour_travel, true),
            PictureOption("u233_s4_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u233_s4_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u233_s4_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u233_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实惠",
        targetPinyin = "shíhuì",
        targetTranslation = "hemat / terjangkau",
        correctAnswer = "hemat / terjangkau",
        audioToSpeak = "实惠",
        pictureOptions = listOf(
            PictureOption("u233_s4_p1_p2_1", "hemat / terjangkau", "", R.drawable.art_two_friends, true),
            PictureOption("u233_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u233_s4_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u233_s4_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u233_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s4_p1_q3_1", "切实", "qièshí", "realistis dan nyata"),
            MatchPairItem("u233_s4_p1_q3_2", "实惠", "shíhuì", "hemat / terjangkau"),
            MatchPairItem("u233_s4_p1_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s4_p1_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "realistis dan nyata",
        sentenceWithBlank = "切实 (________)",
        targetHanzi = "切实",
        targetPinyin = "qièshí",
        correctAnswer = "qieshi",
        keyboardKeys = listOf("q", "i", "e", "s", "h", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "切实"
    ),
    Exercise(
        id = "u233_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hemat / terjangkau",
        sentenceWithBlank = "实惠 (________)",
        targetHanzi = "实惠",
        targetPinyin = "shíhuì",
        correctAnswer = "shihui",
        keyboardKeys = listOf("s", "h", "i", "u", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "实惠"
    ),
    Exercise(
        id = "u233_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 制定 一个 切实 可行 的 计划",
        targetPinyin = "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà",
        targetTranslation = "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
        options = listOf(
            "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
        audioToSpeak = "我们要制定一个切实可行的计划。"
    ),
    Exercise(
        id = "u233_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 小 饭馆 菜 好吃 又 实惠",
        targetPinyin = "Zhè jiā xiǎo fànguǎn cài hǎochī yòu shíhuì",
        targetTranslation = "Rumah makan kecil ini masakannya enak dan terjangkau.",
        options = listOf(
            "Rumah makan kecil ini masakannya enak dan terjangkau.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rumah makan kecil ini masakannya enak dan terjangkau.",
        audioToSpeak = "这家小饭馆菜好吃又实惠。"
    ),
    Exercise(
        id = "u233_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 要 制定 一个 切实 可行 的 计划",
        targetPinyin = "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà",
        targetTranslation = "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
        sentenceWithBlank = "Kita harus menyusun rencana yang realistis dan dapat dijalankan. (arti 切实 = ________)",
        options = listOf("realistis dan nyata", "mengukur", "menguji", "akurat dan tepat"),
        correctAnswer = "realistis dan nyata",
        audioToSpeak = "我们要制定一个切实可行的计划。"
    ),
    Exercise(
        id = "u233_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
        targetHanzi = "我们 要 制定 一个 切实 可行 的 计划",
        targetPinyin = "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà",
        wordChips = listOf("我们:Wǒmen", "要:yào", "制定:zhìdìng", "一个:yígè", "切实:qièshí", "可行:kěxíng", "的:de", "计划:jìhuà"),
        correctAnswer = "我们,要,制定,一个,切实,可行,的,计划",
        illustrationRes = 0,
        audioToSpeak = "我们要制定一个切实可行的计划。"
    ),
    Exercise(
        id = "u233_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rumah makan kecil ini masakannya enak dan terjangkau.",
        targetHanzi = "这 家 小 饭馆 菜 好吃 又 实惠",
        targetPinyin = "Zhè jiā xiǎo fànguǎn cài hǎochī yòu shíhuì",
        wordChips = listOf("这:Zhè", "家:jiā", "小:xiǎo", "饭馆:fànguǎn", "菜:cài", "好吃:hǎochī", "又:yòu", "实惠:shíhuì"),
        correctAnswer = "这,家,小,饭馆,菜,好吃,又,实惠",
        audioToSpeak = "这家小饭馆菜好吃又实惠。"
    )
)

val bab233Stage4Part2Exercises = listOf(
    Exercise(
        id = "u233_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实惠",
        targetPinyin = "shíhuì",
        targetTranslation = "hemat / terjangkau",
        correctAnswer = "hemat / terjangkau",
        audioToSpeak = "实惠",
        pictureOptions = listOf(
            PictureOption("u233_s4_p2_p1_1", "hemat / terjangkau", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u233_s4_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u233_s4_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u233_s4_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u233_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流量",
        targetPinyin = "liúliàng",
        targetTranslation = "kuota data / arus",
        correctAnswer = "kuota data / arus",
        audioToSpeak = "流量",
        pictureOptions = listOf(
            PictureOption("u233_s4_p2_p2_1", "kuota data / arus", "", R.drawable.art_digi_internet, true),
            PictureOption("u233_s4_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u233_s4_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u233_s4_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u233_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s4_p2_q3_1", "实惠", "shíhuì", "hemat / terjangkau"),
            MatchPairItem("u233_s4_p2_q3_2", "流量", "liúliàng", "kuota data / arus"),
            MatchPairItem("u233_s4_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s4_p2_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hemat / terjangkau",
        sentenceWithBlank = "实惠 (________)",
        targetHanzi = "实惠",
        targetPinyin = "shíhuì",
        correctAnswer = "shihui",
        keyboardKeys = listOf("s", "h", "i", "u", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "实惠"
    ),
    Exercise(
        id = "u233_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuota data / arus",
        sentenceWithBlank = "流量 (________)",
        targetHanzi = "流量",
        targetPinyin = "liúliàng",
        correctAnswer = "liuliang",
        keyboardKeys = listOf("l", "i", "u", "a", "n", "g", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "流量"
    ),
    Exercise(
        id = "u233_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看 高清 视频 会 消耗 很多 手机 流量",
        targetPinyin = "Kàn gāoqīng shìpín huì xiāohào hěnduō shǒujī liúliàng",
        targetTranslation = "Menonton video HD akan menghabiskan banyak kuota data ponsel.",
        options = listOf(
            "Menonton video HD akan menghabiskan banyak kuota data ponsel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menonton video HD akan menghabiskan banyak kuota data ponsel.",
        audioToSpeak = "看高清视频会消耗很多手机流量。"
    ),
    Exercise(
        id = "u233_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 打折 时 买 日用品 很 实惠",
        targetPinyin = "Chāoshì dǎzhé shí mǎi rìyòngpǐn hěn shíhuì",
        targetTranslation = "Membeli kebutuhan harian saat supermarket diskon sangat hemat.",
        options = listOf(
            "Membeli kebutuhan harian saat supermarket diskon sangat hemat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membeli kebutuhan harian saat supermarket diskon sangat hemat.",
        audioToSpeak = "超市打折时买日用品很实惠。"
    ),
    Exercise(
        id = "u233_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看 高清 视频 会 消耗 很多 手机 流量",
        targetPinyin = "Kàn gāoqīng shìpín huì xiāohào hěnduō shǒujī liúliàng",
        targetTranslation = "Menonton video HD akan menghabiskan banyak kuota data ponsel.",
        sentenceWithBlank = "Menonton video HD akan menghabiskan banyak kuota data ponsel. (arti 实惠 = ________)",
        options = listOf("hemat", "mengukur", "menguji", "akurat dan tepat"),
        correctAnswer = "hemat",
        audioToSpeak = "看高清视频会消耗很多手机流量。"
    ),
    Exercise(
        id = "u233_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menonton video HD akan menghabiskan banyak kuota data ponsel.",
        targetHanzi = "看 高清 视频 会 消耗 很多 手机 流量",
        targetPinyin = "Kàn gāoqīng shìpín huì xiāohào hěnduō shǒujī liúliàng",
        wordChips = listOf("看:Kàn", "高清:gāoqīng", "视频:shìpín", "会:huì", "消耗:xiāohào", "很多:hěnduō", "手机:shǒujī", "流量:liúliàng"),
        correctAnswer = "看,高清,视频,会,消耗,很多,手机,流量",
        illustrationRes = 0,
        audioToSpeak = "看高清视频会消耗很多手机流量。"
    ),
    Exercise(
        id = "u233_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Membeli kebutuhan harian saat supermarket diskon sangat hemat.",
        targetHanzi = "超市 打折 时 买 日用品 很 实惠",
        targetPinyin = "Chāoshì dǎzhé shí mǎi rìyòngpǐn hěn shíhuì",
        wordChips = listOf("超市:Chāoshì", "打折:dǎzhé", "时:shí", "买:mǎi", "日用品:rìyòngpǐn", "很:hěn", "实惠:shíhuì"),
        correctAnswer = "超市,打折,时,买,日用品,很,实惠",
        audioToSpeak = "超市打折时买日用品很实惠。"
    )
)
