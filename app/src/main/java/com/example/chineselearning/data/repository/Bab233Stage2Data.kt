package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 233 - Stage 2: Pemeriksaan, Verifikasi & Konfirmasi
 * Kosakata: 检验 (jiǎnyàn), 验证 (yànzhèng), 证实 (zhèngshí)
 */

val bab233Stage2Part1Exercises = listOf(
    Exercise(
        id = "u233_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "产品出厂前都经过严格检验",
        targetPinyin = "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn",
        targetTranslation = "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
        dialogueSpeakerText = "登录账号时需要手机短信验证",
        dialogueSpeakerPinyin = "Dēnglù zhànghào shí xūyào shǒujī duǎnxìn yànzhèng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("产品:Chǎnpǐn", "前:qián", "经过:jīngguò", "都:dōu", "出厂:chūchǎng", "严格:yángé", "检验:jiǎnyàn"),
        correctAnswer = "产品,出厂,前,都,经过,严格,检验",
        audioToSpeak = "产品出厂前都经过严格检验。"
    ),
    Exercise(
        id = "u233_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "登录账号时需要手机短信验证",
        targetPinyin = "Dēnglù zhànghào shí xūyào shǒujī duǎnxìn yànzhèng",
        targetTranslation = "Saat masuk akun, diperlukan verifikasi SMS ponsel.",
        dialogueSpeakerText = "产品出厂前都经过严格检验",
        dialogueSpeakerPinyin = "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("登录:Dēnglù", "账号:zhànghào", "短信:duǎnxìn", "时:shí", "验证:yànzhèng", "手机:shǒujī", "需要:xūyào"),
        correctAnswer = "登录,账号,时,需要,手机,短信,验证",
        audioToSpeak = "登录账号时需要手机短信验证。"
    ),
    Exercise(
        id = "u233_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "产品出厂前都经过严格检验",
        targetPinyin = "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn",
        targetTranslation = "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
        sentenceWithBlank = "____ 出厂 前 都 经过 严格 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("产品:Chǎnpǐn", "检验:jiǎnyàn", "前:qián", "经过:jīngguò"),
        correctAnswer = "产品,检验",
        audioToSpeak = "产品出厂前都经过严格检验。"
    ),
    Exercise(
        id = "u233_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "登录账号时需要手机短信验证",
        targetPinyin = "Dēnglù zhànghào shí xūyào shǒujī duǎnxìn yànzhèng",
        targetTranslation = "Saat masuk akun, diperlukan verifikasi SMS ponsel.",
        sentenceWithBlank = "____ 账号 时 需要 手机 短信 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("登录:Dēnglù", "验证:yànzhèng", "账号:zhànghào", "短信:duǎnxìn"),
        correctAnswer = "登录,验证",
        audioToSpeak = "登录账号时需要手机短信验证。"
    ),
    Exercise(
        id = "u233_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检验",
        targetPinyin = "jiǎnyàn",
        targetTranslation = "memeriksa / menguji",
        correctAnswer = "memeriksa / menguji",
        audioToSpeak = "检验",
        pictureOptions = listOf(
            PictureOption("u233_s2_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u233_s2_p1_p1_1", "memeriksa / menguji", "", R.drawable.art_work_clipboard, true),
            PictureOption("u233_s2_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u233_s2_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u233_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "验证",
        targetPinyin = "yànzhèng",
        targetTranslation = "memverifikasi",
        correctAnswer = "memverifikasi",
        audioToSpeak = "验证",
        pictureOptions = listOf(
            PictureOption("u233_s2_p1_p2_1", "memverifikasi", "", R.drawable.art_tour_passport, true),
            PictureOption("u233_s2_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u233_s2_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u233_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u233_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s2_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u233_s2_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u233_s2_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u233_s2_p1_q3_pc1_opt3", "mengukur", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u233_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s2_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u233_s2_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u233_s2_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u233_s2_p1_q3_pc2_opt1", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u233_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s2_p1_q3_1", "检验", "jiǎnyàn", "memeriksa / menguji"),
            MatchPairItem("u233_s2_p1_q3_2", "验证", "yànzhèng", "memverifikasi"),
            MatchPairItem("u233_s2_p1_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s2_p1_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / menguji",
        sentenceWithBlank = "检验 (________)",
        targetHanzi = "检验",
        targetPinyin = "jiǎnyàn",
        correctAnswer = "jianyan",
        keyboardKeys = listOf("j", "i", "a", "n", "y", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "检验"
    ),
    Exercise(
        id = "u233_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memverifikasi",
        sentenceWithBlank = "验证 (________)",
        targetHanzi = "验证",
        targetPinyin = "yànzhèng",
        correctAnswer = "yanzheng",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "验证"
    ),
    Exercise(
        id = "u233_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "产品 出厂 前 都 经过 严格 检验",
        targetPinyin = "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn",
        targetTranslation = "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
        options = listOf(
            "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
        audioToSpeak = "产品出厂前都经过严格检验。"
    ),
    Exercise(
        id = "u233_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "登录 账号 时 需要 手机 短信 验证",
        targetPinyin = "Dēnglù zhànghào shí xūyào shǒujī duǎnxìn yànzhèng",
        targetTranslation = "Saat masuk akun, diperlukan verifikasi SMS ponsel.",
        options = listOf(
            "Saat masuk akun, diperlukan verifikasi SMS ponsel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat masuk akun, diperlukan verifikasi SMS ponsel.",
        audioToSpeak = "登录账号时需要手机短信验证。"
    ),
    Exercise(
        id = "u233_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "产品 出厂 前 都 经过 严格 检验",
        targetPinyin = "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn",
        targetTranslation = "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
        sentenceWithBlank = "Arti dari 「检验」 adalah ________.",
        options = listOf("menguji", "mengukur", "akurat dan tepat", "memeriksa"),
        correctAnswer = "memeriksa",
        audioToSpeak = "产品出厂前都经过严格检验。"
    ),
    Exercise(
        id = "u233_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum keluar pabrik, produk melewati pemeriksaan ketat.",
        targetHanzi = "产品 出厂 前 都 经过 严格 检验",
        targetPinyin = "Chǎnpǐn chūchǎng qián dōu jīngguò yángé jiǎnyàn",
        wordChips = listOf("产品:Chǎnpǐn", "前:qián", "经过:jīngguò", "都:dōu", "出厂:chūchǎng", "严格:yángé", "检验:jiǎnyàn"),
        correctAnswer = "产品,出厂,前,都,经过,严格,检验",
        illustrationRes = 0,
        audioToSpeak = "产品出厂前都经过严格检验。"
    ),
    Exercise(
        id = "u233_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat masuk akun, diperlukan verifikasi SMS ponsel.",
        targetHanzi = "登录 账号 时 需要 手机 短信 验证",
        targetPinyin = "Dēnglù zhànghào shí xūyào shǒujī duǎnxìn yànzhèng",
        wordChips = listOf("登录:Dēnglù", "账号:zhànghào", "短信:duǎnxìn", "时:shí", "验证:yànzhèng", "手机:shǒujī", "需要:xūyào"),
        correctAnswer = "登录,账号,时,需要,手机,短信,验证",
        audioToSpeak = "登录账号时需要手机短信验证。"
    )
)

val bab233Stage2Part2Exercises = listOf(
    Exercise(
        id = "u233_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "验证",
        targetPinyin = "yànzhèng",
        targetTranslation = "memverifikasi",
        correctAnswer = "memverifikasi",
        audioToSpeak = "验证",
        pictureOptions = listOf(
            PictureOption("u233_s2_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u233_s2_p2_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u233_s2_p2_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u233_s2_p2_p1_1", "memverifikasi", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u233_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证实",
        targetPinyin = "zhèngshí",
        targetTranslation = "mengonfirmasi",
        correctAnswer = "mengonfirmasi",
        audioToSpeak = "证实",
        pictureOptions = listOf(
            PictureOption("u233_s2_p2_p2_1", "mengonfirmasi", "", R.drawable.art_tour_passport, true),
            PictureOption("u233_s2_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u233_s2_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u233_s2_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u233_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测量",
        targetPinyin = "cèliáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "测量",
        pictureOptions = listOf(
            PictureOption("u233_s2_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u233_s2_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u233_s2_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u233_s2_p2_q3_pc1_opt1", "mengukur", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u233_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检测",
        targetPinyin = "jiǎncè",
        targetTranslation = "menguji / mendeteksi",
        correctAnswer = "menguji / mendeteksi",
        audioToSpeak = "检测",
        pictureOptions = listOf(
            PictureOption("u233_s2_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u233_s2_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u233_s2_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u233_s2_p2_q3_pc2_opt3", "menguji / mendeteksi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u233_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u233_s2_p2_q3_1", "验证", "yànzhèng", "memverifikasi"),
            MatchPairItem("u233_s2_p2_q3_2", "证实", "zhèngshí", "mengonfirmasi"),
            MatchPairItem("u233_s2_p2_q3_3", "测量", "cèliáng", "mengukur"),
            MatchPairItem("u233_s2_p2_q3_4", "检测", "jiǎncè", "menguji / mendeteksi")
        )
    ),
    Exercise(
        id = "u233_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memverifikasi",
        sentenceWithBlank = "验证 (________)",
        targetHanzi = "验证",
        targetPinyin = "yànzhèng",
        correctAnswer = "yanzheng",
        keyboardKeys = listOf("y", "a", "n", "z", "h", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "验证"
    ),
    Exercise(
        id = "u233_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengonfirmasi",
        sentenceWithBlank = "证实 (________)",
        targetHanzi = "证实",
        targetPinyin = "zhèngshí",
        correctAnswer = "zhengshi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "s", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "证实"
    ),
    Exercise(
        id = "u233_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 消息 已经 得到 了 官方 证实",
        targetPinyin = "Zhège xiāoxi yǐjīng dédào le guānfāng zhèngshí",
        targetTranslation = "Kabar ini sudah mendapatkan konfirmasi resmi.",
        options = listOf(
            "Kabar ini sudah mendapatkan konfirmasi resmi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kabar ini sudah mendapatkan konfirmasi resmi.",
        audioToSpeak = "这个消息已经得到了官方证实。"
    ),
    Exercise(
        id = "u233_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 用 实验 验证 了 这个 想法",
        targetPinyin = "Wǒmen yòng shíyàn yànzhèng le zhège xiǎngfǎ",
        targetTranslation = "Kami memverifikasi gagasan ini dengan eksperimen.",
        options = listOf(
            "Kami memverifikasi gagasan ini dengan eksperimen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami memverifikasi gagasan ini dengan eksperimen.",
        audioToSpeak = "我们用实验验证了这个想法。"
    ),
    Exercise(
        id = "u233_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 消息 已经 得到 了 官方 证实",
        targetPinyin = "Zhège xiāoxi yǐjīng dédào le guānfāng zhèngshí",
        targetTranslation = "Kabar ini sudah mendapatkan konfirmasi resmi.",
        sentenceWithBlank = "Arti dari 「验证」 adalah ________.",
        options = listOf("menguji", "akurat dan tepat", "mengukur", "memverifikasi"),
        correctAnswer = "memverifikasi",
        audioToSpeak = "这个消息已经得到了官方证实。"
    ),
    Exercise(
        id = "u233_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabar ini sudah mendapatkan konfirmasi resmi.",
        targetHanzi = "这个 消息 已经 得到 了 官方 证实",
        targetPinyin = "Zhège xiāoxi yǐjīng dédào le guānfāng zhèngshí",
        wordChips = listOf("证实:zhèngshí", "这个:Zhège", "消息:xiāoxi", "已经:yǐjīng", "官方:guānfāng", "了:le", "得到:dédào"),
        correctAnswer = "这个,消息,已经,得到,了,官方,证实",
        illustrationRes = 0,
        audioToSpeak = "这个消息已经得到了官方证实。"
    ),
    Exercise(
        id = "u233_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami memverifikasi gagasan ini dengan eksperimen.",
        targetHanzi = "我们 用 实验 验证 了 这个 想法",
        targetPinyin = "Wǒmen yòng shíyàn yànzhèng le zhège xiǎngfǎ",
        wordChips = listOf("我们:Wǒmen", "这个:zhège", "验证:yànzhèng", "用:yòng", "实验:shíyàn", "了:le", "想法:xiǎngfǎ"),
        correctAnswer = "我们,用,实验,验证,了,这个,想法",
        audioToSpeak = "我们用实验验证了这个想法。"
    )
)
