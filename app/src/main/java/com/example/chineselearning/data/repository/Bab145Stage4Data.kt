package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 145 (New HSK 5) — Stage 4: 灰色, 脸色, 迷, 闹
val bab145Stage4Part1Exercises = listOf(
    Exercise(
        id = "u145_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灰色",
        targetPinyin = "huīsè",
        targetTranslation = "warna abu-abu",
        correctAnswer = "warna abu-abu",
        audioToSpeak = "灰色",
        pictureOptions = listOf(
            PictureOption("u145_s4_p1_q1_o_1", "warna abu-abu", "", R.drawable.art_cloth_coat, true),
            PictureOption("u145_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s4_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s4_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u145_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脸色",
        targetPinyin = "liǎnsè",
        targetTranslation = "rona wajah / ekspresi muka",
        correctAnswer = "rona wajah / ekspresi muka",
        audioToSpeak = "脸色",
        pictureOptions = listOf(
            PictureOption("u145_s4_p1_q2_o_1", "rona wajah / ekspresi muka", "", R.drawable.art_body_face, true),
            PictureOption("u145_s4_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s4_p1_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u145_s4_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u145_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s4_p1_q3_1", "灰色", "huīsè", "warna abu-abu"),
            MatchPairItem("u145_s4_p1_q3_2", "脸色", "liǎnsè", "rona wajah"),
            MatchPairItem("u145_s4_p1_q3_3", "乌云", "wūyún", "awan gelap"),
            MatchPairItem("u145_s4_p1_q3_4", "红润", "hóngrùn", "segar merona")
        )
    ),

    Exercise(
        id = "u145_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna abu-abu",
        sentenceWithBlank = "灰色 (________)",
        targetHanzi = "灰色",
        targetPinyin = "huīsè",
        correctAnswer = "huise",
        keyboardKeys = listOf("h", "u", "i", "s", "e", "a", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "灰色"
    ),

    Exercise(
        id = "u145_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rona wajah / ekspresi muka",
        sentenceWithBlank = "脸色 (________)",
        targetHanzi = "脸色",
        targetPinyin = "liǎnsè",
        correctAnswer = "lianse",
        keyboardKeys = listOf("l", "i", "a", "n", "s", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "脸色"
    ),

    Exercise(
        id = "u145_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 下雨 了 原本 蔚蓝 的 天空 渐渐 变成 了 灰 沉 的 灰色",
        targetPinyin = "Kuài xiàyǔ le yuánběn wèilán de tiānkōng jiànjiàn biànchéng le huī chén de huīsè",
        targetTranslation = "Sebentar lagi turun hujan, langit yang semula biru perlahan berubah menjadi warna abu-abu mendung.",
        options = listOf(
            "Sebentar lagi turun hujan, langit yang semula biru perlahan berubah menjadi warna abu-abu mendung.",
            "Sebentar lagi kereta berangkat, para penumpang segera menuju pintu gerbong masing-masing.",
            "Sebentar lagi makan malam siap, seluruh anggota keluarga berkumpul di sekitar meja makan.",
            "Sebentar lagi konser dimulai, lampu di dalam aula perlahan diredupkan oleh petugas."
        ),
        correctAnswer = "Sebentar lagi turun hujan, langit yang semula biru perlahan berubah menjadi warna abu-abu mendung.",
        audioToSpeak = "快下雨了原本蔚蓝的天空渐渐变成了灰沉的灰色。"
    ),

    Exercise(
        id = "u145_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看 你 脸色 有点 苍白 是不是 最近 太 累 没 休息 好",
        targetPinyin = "Kàn nǐ liǎnsè yǒudiǎn cāngbái shìbushì zuìjìn tài lèi méi xiūxi hǎo",
        targetTranslation = "Rona wajahmu tampak agak pucat, apakah belakangan ini terlalu lelah dan kurang istirahat?",
        options = listOf(
            "Rona wajahmu tampak agak pucat, apakah belakangan ini terlalu lelah dan kurang istirahat?",
            "Sepatu barumu tampak sangat ringan, apakah kamu membelinya di toko dekat taman?",
            "Masakan supmu harum sekali, apakah kamu menambahkan jahe dan daun bawang segar?",
            "Jadwal kerjamu padat sekali, apakah akhir pekan ini sempat ikut piknik bersama?"
        ),
        correctAnswer = "Rona wajahmu tampak agak pucat, apakah belakangan ini terlalu lelah dan kurang istirahat?",
        audioToSpeak = "看你脸色有点苍白是不是最近太累没休息好。"
    ),

    Exercise(
        id = "u145_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 锻炼 一 个 月 后 她 的 脸色 变得 红润 有 光泽 多 了",
        targetPinyin = "Jiānchí duànliàn yí gè yuè hòu tā de liǎnsè biànde hóngrùn yǒu guāngzé duō le",
        targetTranslation = "Setelah rutin berolahraga sebulan, rona wajahnya menjadi jauh lebih segar dan cerah.",
        sentenceWithBlank = "Setelah rutin berolahraga sebulan, ________ menjadi jauh lebih segar dan cerah.",
        options = listOf("rona wajahnya", "volumenya", "mentimunnya", "suaranya"),
        correctAnswer = "rona wajahnya",
        audioToSpeak = "坚持锻炼一个月后她的脸色变得红润有光泽多了。"
    ),

    Exercise(
        id = "u145_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia mengenakan jaket abu-abu yang sederhana dan rapi hari ini.",
        targetHanzi = "他 今天 穿 了 一 件 灰色 外套",
        targetPinyin = "Tā jīntiān chuān le yí jiàn huīsè wàitào",
        wordChips = listOf("他:Tā", "今天:jīntiān", "穿:chuān", "了:le", "一:yí", "件:jiàn", "灰色:huīsè", "外套:wàitào"),
        correctAnswer = "他,今天,穿,了,一,件,灰色,外套",
        illustrationRes = 0,
        audioToSpeak = "他今天穿了一件灰色外套。"
    ),

    Exercise(
        id = "u145_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah tidur nyenyak, rona wajahnya terlihat jauh lebih segar.",
        targetHanzi = "睡 好 觉 后 他 脸色 好 多 了",
        targetPinyin = "Shuì hǎo jiào hòu tā liǎnsè hǎo duō le",
        wordChips = listOf("睡:Shuì", "好:hǎo", "觉:jiào", "后:hòu", "他:tā", "脸色:liǎnsè", "好:hǎo", "多:duō", "了:le"),
        correctAnswer = "睡,好,觉,后,他,脸色,好,多,了",
        audioToSpeak = "睡好觉后他脸色好多了。"
    )
)

val bab145Stage4Part2Exercises = listOf(
    Exercise(
        id = "u145_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迷",
        targetPinyin = "mí",
        targetTranslation = "terpesona / tersesat / penggemar",
        correctAnswer = "terpesona / tersesat / penggemar",
        audioToSpeak = "迷",
        pictureOptions = listOf(
            PictureOption("u145_s4_p2_q1_o_1", "terpesona / tersesat / penggemar", "", R.drawable.art_tour_travel, true),
            PictureOption("u145_s4_p2_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s4_p2_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s4_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u145_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闹",
        targetPinyin = "nào",
        targetTranslation = "ramai / gaduh / berisik",
        correctAnswer = "ramai / gaduh / berisik",
        audioToSpeak = "闹",
        pictureOptions = listOf(
            PictureOption("u145_s4_p2_q2_o_1", "ramai / gaduh / berisik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u145_s4_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s4_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u145_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s4_p2_q3_1", "迷", "mí", "terpesona / tersesat"),
            MatchPairItem("u145_s4_p2_q3_2", "闹", "nào", "ramai / gaduh"),
            MatchPairItem("u145_s4_p2_q3_3", "迷路", "mílù", "tersesat"),
            MatchPairItem("u145_s4_p2_q3_4", "安静", "ānjìng", "tenang")
        )
    ),

    Exercise(
        id = "u145_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpesona / tersesat / penggemar",
        sentenceWithBlank = "迷 (________)",
        targetHanzi = "迷",
        targetPinyin = "mí",
        correctAnswer = "mi",
        keyboardKeys = listOf("m", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "迷"
    ),

    Exercise(
        id = "u145_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramai / gaduh / berisik",
        sentenceWithBlank = "闹 (________)",
        targetHanzi = "闹",
        targetPinyin = "nào",
        correctAnswer = "nao",
        keyboardKeys = listOf("n", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "闹"
    ),

    Exercise(
        id = "u145_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山谷 里 雾气 很 浓 徒步 时 要 紧跟 队伍 别 迷 路 了",
        targetPinyin = "Shāngǔ lǐ wùqì hěn nóng túbù shí yào jǐngēn duìwu bié mí lù le",
        targetTranslation = "Kabut di lembah sangat tebal, saat mendaki ikuti rombongan erat-erat agar tidak tersesat.",
        options = listOf(
            "Kabut di lembah sangat tebal, saat mendaki ikuti rombongan erat-erat agar tidak tersesat.",
            "Suasana di kafe sangat nyaman, sambil minum kopi hangat kami membaca buku bersama.",
            "Pemandangan di pantai sangat cerah, anak-anak bermain pasir hingga matahari terbenam.",
            "Koleksi di museum sangat lengkap, pengunjung bisa belajar sejarah daerah dengan mudah."
        ),
        correctAnswer = "Kabut di lembah sangat tebal, saat mendaki ikuti rombongan erat-erat agar tidak tersesat.",
        audioToSpeak = "山谷里雾气很浓徒步时要紧跟队伍别迷路了。"
    ),

    Exercise(
        id = "u145_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 的 夜市 人声 鼎沸 十分 热 闹 充满 了 生活 气息",
        targetPinyin = "Bàngwǎn de yèshì rénshēng dǐngfèi shífēn rè nào chōngmǎn le shēnghuó qìxī",
        targetTranslation = "Pasar malam menjelang senja sangat ramai penuh hiruk-pikuk dan nuansa kehidupan sehari-hari.",
        options = listOf(
            "Pasar malam menjelang senja sangat ramai penuh hiruk-pikuk dan nuansa kehidupan sehari-hari.",
            "Ruang baca perpustakaan pagi ini sangat hening sehingga cocok untuk belajar fokus.",
            "Taman bunga di pinggir kota sangat asri dengan aroma melati yang semerbak.",
            "Kereta cepat menuju selatan melaju stabil melintasi jembatan panjang di atas sungai."
        ),
        correctAnswer = "Pasar malam menjelang senja sangat ramai penuh hiruk-pikuk dan nuansa kehidupan sehari-hari.",
        audioToSpeak = "傍晚的夜市人声鼎沸十分热闹充满了生活气息。"
    ),

    Exercise(
        id = "u145_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大草原 上 的 星空 美 得 让 所有 游客 都 着 了 迷",
        targetPinyin = "Dàcǎoyuán shàng de xīngkōng měi de ràng suǒyǒu yóukè dōu zháo le mí",
        targetTranslation = "Langit berbintang di padang rumput begitu indah hingga membuat semua wisatawan terpesona.",
        sentenceWithBlank = "Langit berbintang di padang rumput begitu indah hingga membuat semua wisatawan ________.",
        options = listOf("terpesona", "berisik", "abu-abu", "gelap"),
        correctAnswer = "terpesona",
        audioToSpeak = "大草原上的星空美得让所有游客都着了迷。"
    ),

    Exercise(
        id = "u145_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan membuat gaduh di ruang baca agar tidak mengganggu orang lain.",
        targetHanzi = "在 阅览室 里 别 吵 闹 保持 安静",
        targetPinyin = "Zài yuèlǎnshì lǐ bié chǎo nào bǎochí ānjìng",
        wordChips = listOf("在:Zài", "阅览室:yuèlǎnshì", "里:lǐ", "别:bié", "吵:chǎo", "闹:nào", "保持:bǎochí", "安静:ānjìng"),
        correctAnswer = "在,阅览室,里,别,吵,闹,保持,安静",
        illustrationRes = 0,
        audioToSpeak = "在阅览室里别吵闹保持安静。"
    ),

    Exercise(
        id = "u145_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah penggemar berat fotografi alam yang suka memotret burung.",
        targetHanzi = "他 是 个 热爱 自然 的 摄影 迷",
        targetPinyin = "Tā shì gè rèài zìrán de shèyǐng mí",
        wordChips = listOf("他:Tā", "是:shì", "个:gè", "热爱:rèài", "自然:zìrán", "的:de", "摄影:shèyǐng", "迷:mí"),
        correctAnswer = "他,是,个,热爱,自然,的,摄影,迷",
        audioToSpeak = "他是个热爱自然的摄影迷。"
    )
)
