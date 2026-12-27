package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 137 (New HSK 5) — Stage 1: 暴雨, 等候, 电池, 电子版
val bab137Stage1Part1Exercises = listOf(
    Exercise(
        id = "u137_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴雨",
        targetPinyin = "bàoyǔ",
        targetTranslation = "hujan badai / hujan deras",
        correctAnswer = "hujan badai / hujan deras",
        audioToSpeak = "暴雨",
        pictureOptions = listOf(
            PictureOption("u137_s1_p1_q1_o_1", "hujan badai / hujan deras", "", R.drawable.art_weather_rain, true),
            PictureOption("u137_s1_p1_q1_o_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u137_s1_p1_q1_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u137_s1_p1_q1_o_4", "kopi", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u137_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等候",
        targetPinyin = "děnghòu",
        targetTranslation = "menunggu",
        correctAnswer = "menunggu",
        audioToSpeak = "等候",
        pictureOptions = listOf(
            PictureOption("u137_s1_p1_q2_o_1", "menunggu", "", R.drawable.art_time_clock, true),
            PictureOption("u137_s1_p1_q2_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u137_s1_p1_q2_o_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u137_s1_p1_q2_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u137_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s1_p1_q3_1", "暴雨", "bàoyǔ", "hujan badai"),
            MatchPairItem("u137_s1_p1_q3_2", "等候", "děnghòu", "menunggu"),
            MatchPairItem("u137_s1_p1_q3_3", "天气", "tiānqì", "cuaca"),
            MatchPairItem("u137_s1_p1_q3_4", "耐心", "nàixīn", "sabar")
        )
    ),

    Exercise(
        id = "u137_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hujan badai / hujan deras",
        sentenceWithBlank = "暴雨 (________)",
        targetHanzi = "暴雨",
        targetPinyin = "bàoyǔ",
        correctAnswer = "baoyu",
        keyboardKeys = listOf("b", "a", "o", "y", "u", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "暴雨"
    ),

    Exercise(
        id = "u137_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunggu",
        sentenceWithBlank = "等候 (________)",
        targetHanzi = "等候",
        targetPinyin = "děnghòu",
        correctAnswer = "denghou",
        keyboardKeys = listOf("d", "e", "n", "g", "h", "o", "u", "a", "i", "b", "j", "l"),
        audioToSpeak = "等候"
    ),

    Exercise(
        id = "u137_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "气象台 发布 暴雨 预警 提醒 市民 尽量 减少 外出",
        targetPinyin = "Qìxiàngtái fābù bàoyǔ yùjǐng tíxǐng shìmín jǐnliàng jiǎnshǎo wàichū",
        targetTranslation = "Badan meteorologi merilis peringatan hujan badai dan mengingatkan warga agar mengurangi aktivitas di luar.",
        options = listOf(
            "Badan meteorologi merilis peringatan hujan badai dan mengingatkan warga agar mengurangi aktivitas di luar.",
            "Perpustakaan kota mengumumkan jam buka baru yang lebih panjang selama liburan sekolah.",
            "Panitia lomba lari membagikan nomor peserta di gerbang utama stadion sejak pagi.",
            "Restoran keluarga itu meluncurkan menu sup hangat spesial untuk menyambut musim dingin."
        ),
        correctAnswer = "Badan meteorologi merilis peringatan hujan badai dan mengingatkan warga agar mengurangi aktivitas di luar.",
        audioToSpeak = "气象台发布暴雨预警提醒市民尽量减少外出。"
    ),

    Exercise(
        id = "u137_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 大厅 休息区 稍作 等候 工作人员 马上 来 叫 您",
        targetPinyin = "Qǐng zài dàtīng xiūxiqū shāozuò děnghòu gōngzuòrényuán mǎshàng lái jiào nín",
        targetTranslation = "Silakan menunggu sebentar di area istirahat lobi, petugas akan segera memanggil Anda.",
        options = listOf(
            "Silakan menunggu sebentar di area istirahat lobi, petugas akan segera memanggil Anda.",
            "Silakan mencuci tangan terlebih dahulu sebelum memasuki ruang makan bersama.",
            "Silakan memilih kursi di dekat jendela jika ingin melihat pemandangan pegunungan.",
            "Silakan simpan kuitansi pembayaran ini sebagai bukti untuk penukaran barang."
        ),
        correctAnswer = "Silakan menunggu sebentar di area istirahat lobi, petugas akan segera memanggil Anda.",
        audioToSpeak = "请在大厅休息区稍作等候工作人员马上来叫您。"
    ),

    Exercise(
        id = "u137_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "突如其来 的 一 场 暴雨 把 街道 冲刷 得 干干净净",
        targetPinyin = "Tūrúqílái de yì chǎng bàoyǔ bǎ jiēdào chōngshuā de gāngānjìngjìng",
        targetTranslation = "Hujan badai yang datang tiba-tiba membilas jalanan hingga bersih sekali.",
        sentenceWithBlank = "________ yang datang tiba-tiba membilas jalanan hingga bersih sekali.",
        options = listOf("Hujan badai", "Es krim", "Baterai", "Kabut"),
        correctAnswer = "Hujan badai",
        audioToSpeak = "突如其来的一场暴雨把街道冲刷得干干净净。"
    ),

    Exercise(
        id = "u137_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak penumpang sedang menunggu keberangkatan bus di halte.",
        targetHanzi = "许多 乘客 正在 站台 等候 公交车",
        targetPinyin = "Xǔduō chéngkè zhèngzài zhàntái děnghòu gōngjiāochē",
        wordChips = listOf("许多:Xǔduō", "乘客:chéngkè", "正在:zhèngzài", "站台:zhàntái", "等候:děnghòu", "公交车:gōngjiāochē"),
        correctAnswer = "许多,乘客,正在,站台,等候,公交车",
        illustrationRes = 0,
        audioToSpeak = "许多乘客正在站台等候公交车。"
    ),

    Exercise(
        id = "u137_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore ini mungkin turun hujan badai, jangan lupa membawa payung.",
        targetHanzi = "今天 下午 可能 有 暴雨 记得 带伞",
        targetPinyin = "Jīntiān xiàwǔ kěnéng yǒu bàoyǔ jìde dàisǎn",
        wordChips = listOf("今天:Jīntiān", "下午:xiàwǔ", "可能:kěnéng", "有:yǒu", "暴雨:bàoyǔ", "记得:jìde", "带伞:dàisǎn"),
        correctAnswer = "今天,下午,可能,有,暴雨,记得,带伞",
        audioToSpeak = "今天下午可能有暴雨记得带伞。"
    )
)

val bab137Stage1Part2Exercises = listOf(
    Exercise(
        id = "u137_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电池",
        targetPinyin = "diànchí",
        targetTranslation = "baterai",
        correctAnswer = "baterai",
        audioToSpeak = "电池",
        pictureOptions = listOf(
            PictureOption("u137_s1_p2_q1_o_1", "baterai", "", R.drawable.art_digi_camera, true),
            PictureOption("u137_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s1_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s1_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u137_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子版",
        targetPinyin = "diànzǐbǎn",
        targetTranslation = "versi elektronik / digital",
        correctAnswer = "versi elektronik / digital",
        audioToSpeak = "电子版",
        pictureOptions = listOf(
            PictureOption("u137_s1_p2_q2_o_1", "versi elektronik / digital", "", R.drawable.art_digi_internet, true),
            PictureOption("u137_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s1_p2_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u137_s1_p2_q2_o_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u137_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s1_p2_q3_1", "电池", "diànchí", "baterai"),
            MatchPairItem("u137_s1_p2_q3_2", "电子版", "diànzǐbǎn", "versi digital"),
            MatchPairItem("u137_s1_p2_q3_3", "充电", "chōngdiàn", "mengisi daya"),
            MatchPairItem("u137_s1_p2_q3_4", "资料", "zīliào", "materi / dokumen")
        )
    ),

    Exercise(
        id = "u137_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baterai",
        sentenceWithBlank = "电池 (________)",
        targetHanzi = "电池",
        targetPinyin = "diànchí",
        correctAnswer = "dianchi",
        keyboardKeys = listOf("d", "i", "a", "n", "c", "h", "e", "o", "u", "b", "g", "j"),
        audioToSpeak = "电池"
    ),

    Exercise(
        id = "u137_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "versi elektronik / digital",
        sentenceWithBlank = "电子版 (________)",
        targetHanzi = "电子版",
        targetPinyin = "diànzǐbǎn",
        correctAnswer = "dianziban",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "b", "e", "o", "u", "g", "h", "j"),
        audioToSpeak = "电子版"
    ),

    Exercise(
        id = "u137_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 电池 电量 快 用完 了 赶快 找 插座 充 会儿 电",
        targetPinyin = "Shǒujī diànchí diànliàng kuài yòngwán le gǎnkuài zhǎo chāzuò chōng huìr diàn",
        targetTranslation = "Daya baterai ponsel hampir habis, cepat cari stopkontak untuk mengisi daya sebentar.",
        options = listOf(
            "Daya baterai ponsel hampir habis, cepat cari stopkontak untuk mengisi daya sebentar.",
            "Air di teko hampir mendidih, cepat siapkan daun teh hijau di dalam cangkir.",
            "Langit di luar mulai gelap, cepat angkat pakaian yang dijemur di balkon.",
            "Waktu rapat hampir tiba, cepat rapikan catatan presentasi di atas meja."
        ),
        correctAnswer = "Daya baterai ponsel hampir habis, cepat cari stopkontak untuk mengisi daya sebentar.",
        audioToSpeak = "手机电池电量快用完了赶快找插座充会儿电。"
    ),

    Exercise(
        id = "u137_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 节约 纸张 这 次 会议 材料 全都 提供 电子版",
        targetPinyin = "Wèile jiéyuē zhǐzhāng zhè cì huìyì cáiliào quándōu tígōng diànzǐbǎn",
        targetTranslation = "Demi menghemat kertas, seluruh materi rapat kali ini disediakan dalam versi digital.",
        options = listOf(
            "Demi menghemat kertas, seluruh materi rapat kali ini disediakan dalam versi digital.",
            "Demi menjaga kesehatan mata, setiap satu jam kita sebaiknya beristirahat sejenak.",
            "Demi kelancaran acara besok, seluruh panitia sudah mengecek pengeras suara di aula.",
            "Demi kenyamanan perjalanan jauh, penumpang bisa memesan kursi dekat lorong."
        ),
        correctAnswer = "Demi menghemat kertas, seluruh materi rapat kali ini disediakan dalam versi digital.",
        audioToSpeak = "为了节约纸张这次会议材料全都提供电子版。"
    ),

    Exercise(
        id = "u137_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 把 报名表 的 电子版 发 到 办公室 的 邮箱 里",
        targetPinyin = "Qǐng bǎ bàomíngbiǎo de diànzǐbǎn fā dào bàngōngshì de yóuxiāng lǐ",
        targetTranslation = "Tolong kirimkan versi digital formulir pendaftaran ke email kantor.",
        sentenceWithBlank = "Tolong kirimkan ________ formulir pendaftaran ke email kantor.",
        options = listOf("versi digital", "hujan badai", "es krim", "kabut"),
        correctAnswer = "versi digital",
        audioToSpeak = "请把报名表的电子版发到办公室的邮箱里。"
    ),

    Exercise(
        id = "u137_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jam dinding ini berhenti berputar, sepertinya perlu ganti baterai baru.",
        targetHanzi = "挂钟 停 了 应该 需要 换 新 电池",
        targetPinyin = "Guàzhōng tíng le yīnggāi xūyào huàn xīn diànchí",
        wordChips = listOf("挂钟:Guàzhōng", "停:tíng", "了:le", "应该:yīnggāi", "需要:xūyào", "换:huàn", "新:xīn", "电池:diànchí"),
        correctAnswer = "挂钟,停,了,应该,需要,换,新,电池",
        illustrationRes = 0,
        audioToSpeak = "挂钟停了应该需要换新电池。"
    ),

    Exercise(
        id = "u137_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lebih suka membaca buku versi digital saat bepergian.",
        targetHanzi = "出门 时 我 习惯 看 电子版 图书",
        targetPinyin = "Chūmén shí wǒ xíguàn kàn diànzǐbǎn túshū",
        wordChips = listOf("出门:Chūmén", "时:shí", "我:wǒ", "习惯:xíguàn", "看:kàn", "电子版:diànzǐbǎn", "图书:túshū"),
        correctAnswer = "出门,时,我,习惯,看,电子版,图书",
        audioToSpeak = "出门时我习惯看电子版图书。"
    )
)
