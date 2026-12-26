package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 123 (New HSK 5) — Stage 2: 居民, 乐趣, 欧洲, 晒
val bab123Stage2Part1Exercises = listOf(
    Exercise(
        id = "u123_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居民",
        targetPinyin = "jūmín",
        targetTranslation = "warga / penduduk",
        correctAnswer = "warga / penduduk",
        audioToSpeak = "居民",
        pictureOptions = listOf(
            PictureOption("u123_s2_p1_q1_o_1", "warga / penduduk", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u123_s2_p1_q1_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u123_s2_p1_q1_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u123_s2_p1_q1_o_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u123_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐趣",
        targetPinyin = "lèqù",
        targetTranslation = "kesenangan / kenikmatan",
        correctAnswer = "kesenangan / kenikmatan",
        audioToSpeak = "乐趣",
        pictureOptions = listOf(
            PictureOption("u123_s2_p1_q2_o_1", "kesenangan / kenikmatan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u123_s2_p1_q2_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u123_s2_p1_q2_o_3", "istirahat sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u123_s2_p1_q2_o_4", "tanda salah", "", R.drawable.art_mod_wrong, false)
        )
    ),

    Exercise(
        id = "u123_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s2_p1_q3_1", "居民", "jūmín", "warga / penduduk"),
            MatchPairItem("u123_s2_p1_q3_2", "乐趣", "lèqù", "kesenangan"),
            MatchPairItem("u123_s2_p1_q3_3", "社区", "shèqū", "komunitas / lingkungan"),
            MatchPairItem("u123_s2_p1_q3_4", "园艺", "yuányì", "berkebun")
        )
    ),

    Exercise(
        id = "u123_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warga / penduduk",
        sentenceWithBlank = "居民 (________)",
        targetHanzi = "居民",
        targetPinyin = "jūmín",
        correctAnswer = "jumin",
        keyboardKeys = listOf("j", "u", "m", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "居民"
    ),

    Exercise(
        id = "u123_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesenangan / kenikmatan",
        sentenceWithBlank = "乐趣 (________)",
        targetHanzi = "乐趣",
        targetPinyin = "lèqù",
        correctAnswer = "lequ",
        keyboardKeys = listOf("l", "e", "q", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "乐趣"
    ),

    Exercise(
        id = "u123_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社区 公园 建成 后 附近 居民 每天 都 来 散步 锻炼",
        targetPinyin = "Shèqū gōngyuán jiànchéng hòu fùjìn jūmín měitiān dōu lái sànbù duànliàn",
        targetTranslation = "Setelah taman lingkungan selesai dibangun, warga sekitar setiap hari datang berjalan santai.",
        options = listOf(
            "Setelah taman lingkungan selesai dibangun, warga sekitar setiap hari datang berjalan santai.",
            "Setelah toko buku dibuka, para pelajar setiap akhir pekan datang membaca novel.",
            "Setelah jembatan baru diresmikan, arus lalu lintas pagi hari menjadi lancar.",
            "Setelah pameran seni dimulai, wisatawan dari luar kota berdatangan memotret."
        ),
        correctAnswer = "Setelah taman lingkungan selesai dibangun, warga sekitar setiap hari datang berjalan santai.",
        audioToSpeak = "社区公园建成后附近居民每天都来散步锻炼。"
    ),

    Exercise(
        id = "u123_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 阳台 种花 养草 给 爷爷 的 退休 生活 增添 了 乐趣",
        targetPinyin = "Zài yángtái zhònghuā yǎngcǎo gěi yéye de tuìxiū shēnghuó zēngtiān le lèqù",
        targetTranslation = "Menanam bunga di balkon menambah banyak kesenangan bagi masa pensiun kakek.",
        options = listOf(
            "Menanam bunga di balkon menambah banyak kesenangan bagi masa pensiun kakek.",
            "Menulis catatan harian setiap malam melatih kemampuan merangkai kalimat.",
            "Menyiapkan sarapan sehat setiap pagi menjaga stamina bekerja seharian.",
            "Mengikuti kursus bahasa daring membuka peluang kerja sama internasional."
        ),
        correctAnswer = "Menanam bunga di balkon menambah banyak kesenangan bagi masa pensiun kakek.",
        audioToSpeak = "在阳台种花养草给爷爷的退休生活增添了乐趣。"
    ),

    Exercise(
        id = "u123_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "阅读 不仅 能 增长 见识 更 能 带来 无穷 的 乐趣",
        targetPinyin = "Yuèdú bùjǐn néng zēngzhǎng jiànshì gèng néng dàilái wúqióng de lèqù",
        targetTranslation = "Membaca tidak hanya menambah wawasan, tetapi juga menghadirkan kesenangan tiada batas.",
        sentenceWithBlank = "Membaca tidak hanya menambah wawasan, tetapi juga menghadirkan ________ tiada batas.",
        options = listOf("kesenangan", "keheningan", "langkah", "mainan"),
        correctAnswer = "kesenangan",
        audioToSpeak = "阅读不仅能增长见识更能带来无穷的乐趣。"
    ),

    Exercise(
        id = "u123_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warga komunitas ini sangat rukun dan saling peduli satu sama lain.",
        targetHanzi = "这里 的 居民 之间 非常 友好",
        targetPinyin = "Zhèlǐ de jūmín zhījiān fēicháng yǒuhǎo",
        wordChips = listOf("这里:Zhèlǐ", "的:de", "居民:jūmín", "之间:zhījiān", "非常:fēicháng", "友好:yǒuhǎo"),
        correctAnswer = "这里,的,居民,之间,非常,友好",
        illustrationRes = 0,
        audioToSpeak = "这里的居民之间非常友好。"
    ),

    Exercise(
        id = "u123_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Memasak hidangan baru di akhir pekan memberi saya banyak kesenangan.",
        targetHanzi = "周末 下厨 给 我 很多 乐趣",
        targetPinyin = "Zhōumò xiàchú gěi wǒ hěnduō lèqù",
        wordChips = listOf("周末:Zhōumò", "下厨:xiàchú", "给:gěi", "我:wǒ", "很多:hěnduō", "乐趣:lèqù"),
        correctAnswer = "周末,下厨,给,我,很多,乐趣",
        audioToSpeak = "周末下厨给我很多乐趣。"
    )
)

val bab123Stage2Part2Exercises = listOf(
    Exercise(
        id = "u123_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欧洲",
        targetPinyin = "Ōuzhōu",
        targetTranslation = "Eropa",
        correctAnswer = "Eropa",
        audioToSpeak = "欧洲",
        pictureOptions = listOf(
            PictureOption("u123_s2_p2_q1_o_1", "Eropa", "", R.drawable.art_tour_travel, true),
            PictureOption("u123_s2_p2_q1_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u123_s2_p2_q1_o_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u123_s2_p2_q1_o_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u123_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晒",
        targetPinyin = "shài",
        targetTranslation = "menjemur / berjemur",
        correctAnswer = "menjemur / berjemur",
        audioToSpeak = "晒",
        pictureOptions = listOf(
            PictureOption("u123_s2_p2_q2_o_1", "menjemur / berjemur", "", R.drawable.art_sun_morning, true),
            PictureOption("u123_s2_p2_q2_o_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u123_s2_p2_q2_o_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u123_s2_p2_q2_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u123_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s2_p2_q3_1", "欧洲", "Ōuzhōu", "Eropa"),
            MatchPairItem("u123_s2_p2_q3_2", "晒", "shài", "menjemur / berjemur"),
            MatchPairItem("u123_s2_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u123_s2_p2_q3_4", "太阳", "tàiyáng", "matahari")
        )
    ),

    Exercise(
        id = "u123_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Eropa",
        sentenceWithBlank = "欧洲 (________)",
        targetHanzi = "欧洲",
        targetPinyin = "Ōuzhōu",
        correctAnswer = "ouzhou",
        keyboardKeys = listOf("o", "u", "z", "h", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "欧洲"
    ),

    Exercise(
        id = "u123_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjemur / berjemur",
        sentenceWithBlank = "晒 (________)",
        targetHanzi = "晒",
        targetPinyin = "shài",
        correctAnswer = "shai",
        keyboardKeys = listOf("s", "h", "a", "i", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "晒"
    ),

    Exercise(
        id = "u123_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去年 暑假 我们 乘坐 火车 游览 了 几 座 欧洲 古城",
        targetPinyin = "Qùnián shǔjià wǒmen chéngzuò huǒchē yóulǎn le jǐ zuò Ōuzhōu gǔchéng",
        targetTranslation = "Liburan musim panas lalu kami naik kereta menjelajahi beberapa kota tua di Eropa.",
        options = listOf(
            "Liburan musim panas lalu kami naik kereta menjelajahi beberapa kota tua di Eropa.",
            "Liburan musim dingin lalu kami belajar bermain ski di pegunungan utara.",
            "Akhir pekan lalu kami mengunjungi pameran kerajinan tangan di alun-alun.",
            "Bulan lalu kami menghadiri konferensi teknologi hijau di gedung pusat."
        ),
        correctAnswer = "Liburan musim panas lalu kami naik kereta menjelajahi beberapa kota tua di Eropa.",
        audioToSpeak = "去年暑假我们乘坐火车游览了几座欧洲古城。"
    ),

    Exercise(
        id = "u123_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 阳光 明媚 适合 把 冬天 的 棉被 拿 出去 晒一晒",
        targetPinyin = "Jīntiān yángguāng míngmèi shìhé bǎ dōngtiān de miánbèi ná chūqù shàiyíshài",
        targetTranslation = "Hari ini sinar matahari cerah, cocok mengeluarkan selimut musim dingin untuk dijemur.",
        options = listOf(
            "Hari ini sinar matahari cerah, cocok mengeluarkan selimut musim dingin untuk dijemur.",
            "Hari ini angin bertiup kencang, sebaiknya tunda kegiatan berlayar di danau.",
            "Hari ini udara sangat sejuk, cocok menikmati secangkir teh hangat di teras.",
            "Hari ini jalanan cukup padat, sebaiknya berangkat kerja menggunakan kereta."
        ),
        correctAnswer = "Hari ini sinar matahari cerah, cocok mengeluarkan selimut musim dingin untuk dijemur.",
        audioToSpeak = "今天阳光明媚适合把冬天的棉被拿出去晒一晒。"
    ),

    Exercise(
        id = "u123_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小猫 蜷缩 在 温暖 的 窗台 上 惬意 地 晒 太阳",
        targetPinyin = "Xiǎomāo quánsuō zài wēnnuǎn de chuāngtái shang qièyì de shài tàiyáng",
        targetTranslation = "Anak kucing meringkuk di ambang jendela yang hangat sambil santai berjemur matahari.",
        sentenceWithBlank = "Anak kucing meringkuk di ambang jendela yang hangat sambil santai ________ matahari.",
        options = listOf("berjemur", "menghargai", "mengikuti", "menghibur"),
        correctAnswer = "berjemur",
        audioToSpeak = "小猫蜷缩在温暖的窗台上惬意地晒太阳。"
    ),

    Exercise(
        id = "u123_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia sangat menyukai musik klasik dan arsitektur bersejarah Eropa.",
        targetHanzi = "他 很 喜欢 欧洲 古典 音乐",
        targetPinyin = "Tā hěn xǐhuan Ōuzhōu gǔdiǎn yīnyuè",
        wordChips = listOf("他:Tā", "很:hěn", "喜欢:xǐhuan", "欧洲:Ōuzhōu", "古典:gǔdiǎn", "音乐:yīnyuè"),
        correctAnswer = "他,很,喜欢,欧洲,古典,音乐",
        illustrationRes = 0,
        audioToSpeak = "他很喜欢欧洲古典音乐。"
    ),

    Exercise(
        id = "u123_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berlibur di pantai jangan lupa memakai tabir surya agar tidak terbakar matahari.",
        targetHanzi = "海边 阳光 强 别 晒伤 皮肤",
        targetPinyin = "Hǎibiān yángguāng qiáng bié shàishāng pífū",
        wordChips = listOf("海边:Hǎibiān", "阳光:yángguāng", "强:qiáng", "别:bié", "晒伤:shàishāng", "皮肤:pífū"),
        correctAnswer = "海边,阳光,强,别,晒伤,皮肤",
        audioToSpeak = "海边阳光强别晒伤皮肤。"
    )
)
