package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 4: Realistis, Hemat & Kuota Data
 * Kosakata: 切实 (qièshí), 实惠 (shíhuì), 流量 (liúliàng)
 */

val bab233Stage4Part1Exercises = listOf(
    Exercise(
        id = "u233_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要制定一个切实可行的计划",
        targetPinyin = "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà",
        targetTranslation = "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
        dialogueSpeakerText = "这家小饭馆菜好吃又实惠",
        dialogueSpeakerPinyin = "Zhè jiā xiǎo fànguǎn cài hǎochī yòu shíhuì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一个:yígè", "切实:qièshí", "计划:jìhuà", "可行:kěxíng", "制定:zhìdìng", "要:yào", "的:de", "我们:Wǒmen"),
        correctAnswer = "我们,要,制定,一个,切实,可行,的,计划",
        audioToSpeak = "我们要制定一个切实可行的计划。"
    ),
    Exercise(
        id = "u233_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家小饭馆菜好吃又实惠",
        targetPinyin = "Zhè jiā xiǎo fànguǎn cài hǎochī yòu shíhuì",
        targetTranslation = "Rumah makan kecil ini masakannya enak dan terjangkau.",
        dialogueSpeakerText = "我们要制定一个切实可行的计划",
        dialogueSpeakerPinyin = "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("家:jiā", "好吃:hǎochī", "这:Zhè", "又:yòu", "菜:cài", "小:xiǎo", "实惠:shíhuì", "饭馆:fànguǎn"),
        correctAnswer = "这,家,小,饭馆,菜,好吃,又,实惠",
        audioToSpeak = "这家小饭馆菜好吃又实惠。"
    ),
    Exercise(
        id = "u233_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要制定一个切实可行的计划",
        targetPinyin = "Wǒmen yào zhìdìng yígè qièshí kěxíng de jìhuà",
        targetTranslation = "Kita harus menyusun rencana yang realistis dan dapat dijalankan.",
        sentenceWithBlank = "____ 要 制定 一个 切实 可行 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "计划:jìhuà", "一个:yígè", "切实:qièshí"),
        correctAnswer = "我们,计划",
        audioToSpeak = "我们要制定一个切实可行的计划。"
    ),
    Exercise(
        id = "u233_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家小饭馆菜好吃又实惠",
        targetPinyin = "Zhè jiā xiǎo fànguǎn cài hǎochī yòu shíhuì",
        targetTranslation = "Rumah makan kecil ini masakannya enak dan terjangkau.",
        sentenceWithBlank = "____ 家 小 饭馆 菜 好吃 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "实惠:shíhuì", "家:jiā", "好吃:hǎochī"),
        correctAnswer = "这,实惠",
        audioToSpeak = "这家小饭馆菜好吃又实惠。"
    ),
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
            PictureOption("u233_s4_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u233_s4_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u233_s4_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
            PictureOption("u233_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u233_s4_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u233_s4_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u233_s4_p1_p2_1", "hemat / terjangkau", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u233_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s4_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u233_s4_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u233_s4_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u233_s4_p1_q3_pc1_opt1", "mengukur", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u233_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s4_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u233_s4_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u233_s4_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u233_s4_p1_q3_pc2_opt1", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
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
        sentenceWithBlank = "Arti dari 「切实」 adalah ________.",
        options = listOf("akurat dan tepat", "realistis dan nyata", "mengukur", "menguji"),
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
        wordChips = listOf("一个:yígè", "切实:qièshí", "计划:jìhuà", "可行:kěxíng", "制定:zhìdìng", "要:yào", "的:de", "我们:Wǒmen"),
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
        wordChips = listOf("家:jiā", "好吃:hǎochī", "这:Zhè", "又:yòu", "菜:cài", "小:xiǎo", "实惠:shíhuì", "饭馆:fànguǎn"),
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
            PictureOption("u233_s4_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u233_s4_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u233_s4_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u233_s4_p2_p1_1", "hemat / terjangkau", "", R.drawable.art_cal_week_cycle, true)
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
            PictureOption("u233_s4_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u233_s4_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u233_s4_p2_p2_1", "kuota data / arus", "", R.drawable.art_digi_internet, true),
            PictureOption("u233_s4_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u233_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s4_p2_q3_pc1_opt3", "mengukur", "", R.drawable.art_edu_study, true),
            PictureOption("u233_s4_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u233_s4_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u233_s4_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u233_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s4_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u233_s4_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u233_s4_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u233_s4_p2_q3_pc2_opt4", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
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
        sentenceWithBlank = "Arti dari 「实惠」 adalah ________.",
        options = listOf("akurat dan tepat", "hemat", "menguji", "mengukur"),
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
        wordChips = listOf("流量:liúliàng", "会:huì", "手机:shǒujī", "很多:hěnduō", "高清:gāoqīng", "看:Kàn", "消耗:xiāohào", "视频:shìpín"),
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
        wordChips = listOf("日用品:rìyòngpǐn", "打折:dǎzhé", "买:mǎi", "时:shí", "超市:Chāoshì", "实惠:shíhuì", "很:hěn"),
        correctAnswer = "超市,打折,时,买,日用品,很,实惠",
        audioToSpeak = "超市打折时买日用品很实惠。"
    )
)
