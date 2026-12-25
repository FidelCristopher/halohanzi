package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 122 (New HSK 5) — Stage 3: 省份, 售价, 挑选, 物价
val bab122Stage3Part1Exercises = listOf(
    Exercise(
        id = "u122_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "省份",
        targetPinyin = "shěngfèn",
        targetTranslation = "provinsi",
        correctAnswer = "provinsi",
        audioToSpeak = "省份",
        pictureOptions = listOf(
            PictureOption("u122_s3_p1_q1_o_1", "provinsi", "", R.drawable.art_tour_airport, true),
            PictureOption("u122_s3_p1_q1_o_2", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u122_s3_p1_q1_o_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u122_s3_p1_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u122_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "售价",
        targetPinyin = "shòujià",
        targetTranslation = "harga jual",
        correctAnswer = "harga jual",
        audioToSpeak = "售价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p1_q2_o_1", "harga jual", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s3_p1_q2_o_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u122_s3_p1_q2_o_3", "pena", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u122_s3_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u122_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s3_p1_q3_1", "省份", "shěngfèn", "provinsi"),
            MatchPairItem("u122_s3_p1_q3_2", "售价", "shòujià", "harga jual"),
            MatchPairItem("u122_s3_p1_q3_3", "特产", "tèchǎn", "produk khas daerah"),
            MatchPairItem("u122_s3_p1_q3_4", "标明", "biāomíng", "mencantumkan jelas")
        )
    ),

    Exercise(
        id = "u122_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "provinsi",
        sentenceWithBlank = "省份 (________)",
        targetHanzi = "省份",
        targetPinyin = "shěngfèn",
        correctAnswer = "shengfen",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "f", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "省份"
    ),

    Exercise(
        id = "u122_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga jual",
        sentenceWithBlank = "售价 (________)",
        targetHanzi = "售价",
        targetPinyin = "shòujià",
        correctAnswer = "shoujia",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "b", "d", "g", "l"),
        audioToSpeak = "售价"
    ),

    Exercise(
        id = "u122_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 不同 省份 都 有 各自 独特 的 美食 与 风俗",
        targetPinyin = "Zhōngguó bùtóng shěngfèn dōu yǒu gèzì dútè de měishí yǔ fēngsú",
        targetTranslation = "Berbagai provinsi di Tiongkok masing-masing memiliki kuliner dan adat istiadat yang unik.",
        options = listOf(
            "Berbagai provinsi di Tiongkok masing-masing memiliki kuliner dan adat istiadat yang unik.",
            "Berbagai jurusan di universitas masing-masing memiliki program magang unggulan.",
            "Berbagai cabang restoran ini masing-masing memiliki menu hidangan penutup spesial.",
            "Berbagai taman di kota ini masing-masing memiliki jalur lari yang nyaman."
        ),
        correctAnswer = "Berbagai provinsi di Tiongkok masing-masing memiliki kuliner dan adat istiadat yang unik.",
        audioToSpeak = "中国不同省份都有各自独特的美食与风俗。"
    ),

    Exercise(
        id = "u122_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商店 里 每 件 商品 都 清楚 标明 了 售价",
        targetPinyin = "Shāngdiàn lǐ měi jiàn shāngpǐn dōu qīngchu biāomíng le shòujià",
        targetTranslation = "Setiap produk di dalam toko mencantumkan harga jual dengan jelas.",
        options = listOf(
            "Setiap produk di dalam toko mencantumkan harga jual dengan jelas.",
            "Setiap buku di dalam rak disusun berdasarkan urutan abjad judul.",
            "Setiap kamar di dalam hotel dilengkapi pemandangan taman yang asri.",
            "Setiap penumpang di dalam pesawat wajib menyimpan koper di kompartemen atas."
        ),
        correctAnswer = "Setiap produk di dalam toko mencantumkan harga jual dengan jelas.",
        audioToSpeak = "商店里每件商品都清楚标明了售价。"
    ),

    Exercise(
        id = "u122_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 款 新款 电脑 性价比 很 高 售价 也 很 亲民",
        targetPinyin = "Zhè kuǎn xīnkuǎn diànnǎo xìngjiàbǐ hěn gāo shòujià yě hěn qīnmín",
        targetTranslation = "Komputer model baru ini bernilai tinggi dan harga jualnya pun ramah di kantong.",
        sentenceWithBlank = "Komputer model baru ini bernilai tinggi dan ________ pun ramah di kantong.",
        options = listOf("harga jualnya", "provinsinya", "jam bekernya", "koper besarnya"),
        correctAnswer = "harga jualnya",
        audioToSpeak = "这款新款电脑性价比很高售价也很亲民。"
    ),

    Exercise(
        id = "u122_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami telah berkunjung ke lebih dari sepuluh provinsi dalam dua tahun.",
        targetHanzi = "我 去 过 中国 十 几个 省份",
        targetPinyin = "Wǒ qù guo Zhōngguó shí jǐgè shěngfèn",
        wordChips = listOf("我:Wǒ", "去:qù", "过:guo", "中国:Zhōngguó", "十:shí", "几个:jǐgè", "省份:shěngfèn"),
        correctAnswer = "我,去,过,中国,十,几个,省份",
        illustrationRes = 0,
        audioToSpeak = "我去过中国十几个省份。"
    ),

    Exercise(
        id = "u122_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga jual buah musiman di pasar pagi jauh lebih murah.",
        targetHanzi = "早市 水果 的 售价 更 便宜",
        targetPinyin = "Zǎoshì shuǐguǒ de shòujià gèng piányi",
        wordChips = listOf("早市:Zǎoshì", "水果:shuǐguǒ", "的:de", "售价:shòujià", "更:gèng", "便宜:piányi"),
        correctAnswer = "早市,水果,的,售价,更,便宜",
        audioToSpeak = "早市水果的售价更便宜。"
    )
)

val bab122Stage3Part2Exercises = listOf(
    Exercise(
        id = "u122_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挑选",
        targetPinyin = "tiāoxuǎn",
        targetTranslation = "memilih dengan teliti",
        correctAnswer = "memilih dengan teliti",
        audioToSpeak = "挑选",
        pictureOptions = listOf(
            PictureOption("u122_s3_p2_q1_o_1", "memilih dengan teliti", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u122_s3_p2_q1_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u122_s3_p2_q1_o_3", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u122_s3_p2_q1_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u122_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物价",
        targetPinyin = "wùjià",
        targetTranslation = "harga kebutuhan",
        correctAnswer = "harga kebutuhan",
        audioToSpeak = "物价",
        pictureOptions = listOf(
            PictureOption("u122_s3_p2_q2_o_1", "harga kebutuhan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u122_s3_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u122_s3_p2_q2_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u122_s3_p2_q2_o_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u122_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s3_p2_q3_1", "挑选", "tiāoxuǎn", "memilih teliti"),
            MatchPairItem("u122_s3_p2_q3_2", "物价", "wùjià", "harga kebutuhan"),
            MatchPairItem("u122_s3_p2_q3_3", "仔细", "zǐxì", "teliti / cermat"),
            MatchPairItem("u122_s3_p2_q3_4", "稳定", "wěndìng", "stabil")
        )
    ),

    Exercise(
        id = "u122_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih dengan teliti",
        sentenceWithBlank = "挑选 (________)",
        targetHanzi = "挑选",
        targetPinyin = "tiāoxuǎn",
        correctAnswer = "tiaoxuan",
        keyboardKeys = listOf("t", "i", "a", "o", "x", "u", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "挑选"
    ),

    Exercise(
        id = "u122_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harga kebutuhan",
        sentenceWithBlank = "物价 (________)",
        targetHanzi = "物价",
        targetPinyin = "wùjià",
        correctAnswer = "wujia",
        keyboardKeys = listOf("w", "u", "j", "i", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "物价"
    ),

    Exercise(
        id = "u122_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 在 市场 里 仔细 挑选 了 最 新鲜 的 蔬果",
        targetPinyin = "Māma zài shìchǎng lǐ zǐxì tiāoxuǎn le zuì xīnxiān de shūguǒ",
        targetTranslation = "Ibu memilih dengan teliti sayur dan buah paling segar di pasar.",
        options = listOf(
            "Ibu memilih dengan teliti sayur dan buah paling segar di pasar.",
            "Ayah memarkir mobil dengan rapi di halaman depan kantor.",
            "Kakak menyiapkan materi presentasi dengan cermat di ruang baca.",
            "Adik menyusun potongan puzzle dengan sabar di ruang tamu."
        ),
        correctAnswer = "Ibu memilih dengan teliti sayur dan buah paling segar di pasar.",
        audioToSpeak = "妈妈在市场里仔细挑选了最新鲜的蔬果。"
    ),

    Exercise(
        id = "u122_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 以来 市场 供应 充足 整体 物价 保持 稳定",
        targetPinyin = "Jīnnián yǐlái shìchǎng gōngyìng chōngzú zhěngtǐ wùjià bǎochí wěndìng",
        targetTranslation = "Sejak awal tahun pasokan pasar melimpah, harga kebutuhan secara umum tetap stabil.",
        options = listOf(
            "Sejak awal tahun pasokan pasar melimpah, harga kebutuhan secara umum tetap stabil.",
            "Sejak bulan lalu cuaca cerah terus, kunjungan wisatawan meningkat tajam.",
            "Sejak semester baru dimulai, jumlah anggota klub membaca terus bertambah.",
            "Sejak jalur baru dibuka, waktu tempuh menuju bandara jauh lebih singkat."
        ),
        correctAnswer = "Sejak awal tahun pasokan pasar melimpah, harga kebutuhan secara umum tetap stabil.",
        audioToSpeak = "今年以来市场供应充足整体物价保持稳定。"
    ),

    Exercise(
        id = "u122_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 花 了 半 小时 给 朋友 挑选 了 一 份 礼物",
        targetPinyin = "Wǒ huā le bàn xiǎoshí gěi péngyou tiāoxuǎn le yí fèn lǐwù",
        targetTranslation = "Saya menghabiskan setengah jam memilih sebuah hadiah untuk teman.",
        sentenceWithBlank = "Saya menghabiskan setengah jam ________ sebuah hadiah untuk teman.",
        options = listOf("memilih", "mengirim", "menghemat", "menyetel"),
        correctAnswer = "memilih",
        audioToSpeak = "我花了半小时给朋友挑选了一份礼物。"
    ),

    Exercise(
        id = "u122_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga kebutuhan pokok di kota kecil ini relatif stabil dan terjangkau.",
        targetHanzi = "这座 小城 的 物价 比较 稳定",
        targetPinyin = "Zhèzuò xiǎochéng de wùjià bǐjiào wěndìng",
        wordChips = listOf("这座:Zhèzuò", "小城:xiǎochéng", "的:de", "物价:wùjià", "比较:bǐjiào", "稳定:wěndìng"),
        correctAnswer = "这座,小城,的,物价,比较,稳定",
        illustrationRes = 0,
        audioToSpeak = "这座小城的物价比较稳定。"
    ),

    Exercise(
        id = "u122_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan memilih warna kemeja yang paling kamu sukai.",
        targetHanzi = "请 挑选 你 最 喜欢 的 颜色",
        targetPinyin = "Qǐng tiāoxuǎn nǐ zuì xǐhuan de yánsè",
        wordChips = listOf("请:Qǐng", "挑选:tiāoxuǎn", "你:nǐ", "最:zuì", "喜欢:xǐhuan", "的:de", "颜色:yánsè"),
        correctAnswer = "请,挑选,你,最,喜欢,的,颜色",
        audioToSpeak = "请挑选你最喜欢的颜色。"
    )
)
