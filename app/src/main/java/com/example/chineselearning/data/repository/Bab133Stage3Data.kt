package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 133 (New HSK 5) — Stage 3: 救, 救护车, 抢救, 伤
val bab133Stage3Part1Exercises = listOf(
    Exercise(
        id = "u133_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救",
        targetPinyin = "jiù",
        targetTranslation = "menyelamatkan / menolong",
        correctAnswer = "menyelamatkan / menolong",
        audioToSpeak = "救",
        pictureOptions = listOf(
            PictureOption("u133_s3_p1_q1_o_1", "menyelamatkan / menolong", "", R.drawable.art_rel_care, true),
            PictureOption("u133_s3_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u133_s3_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s3_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u133_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救护车",
        targetPinyin = "jiùhùchē",
        targetTranslation = "ambulans",
        correctAnswer = "ambulans",
        audioToSpeak = "救护车",
        pictureOptions = listOf(
            PictureOption("u133_s3_p1_q2_o_1", "ambulans", "", R.drawable.art_trans_car, true),
            PictureOption("u133_s3_p1_q2_o_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u133_s3_p1_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u133_s3_p1_q2_o_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u133_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s3_p1_q3_1", "救", "jiù", "menyelamatkan"),
            MatchPairItem("u133_s3_p1_q3_2", "救护车", "jiùhùchē", "ambulans"),
            MatchPairItem("u133_s3_p1_q3_3", "生命", "shēngmìng", "nyawa / kehidupan"),
            MatchPairItem("u133_s3_p1_q3_4", "及时", "jíshí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u133_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelamatkan / menolong",
        sentenceWithBlank = "救 (________)",
        targetHanzi = "救",
        targetPinyin = "jiù",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "救"
    ),

    Exercise(
        id = "u133_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ambulans",
        sentenceWithBlank = "救护车 (________)",
        targetHanzi = "救护车",
        targetPinyin = "jiùhùchē",
        correctAnswer = "jiuhuche",
        keyboardKeys = listOf("j", "i", "u", "h", "c", "e", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "救护车"
    ),

    Exercise(
        id = "u133_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 勇敢 的 青年 跳 进 河 里 救 起 了 落水 儿童",
        targetPinyin = "Nà wèi yǒnggǎn de qīngnián tiào jìn hé lǐ jiù qǐ le luòshuǐ értóng",
        targetTranslation = "Pemuda pemberani itu melompat ke sungai dan menyelamatkan anak yang terjatuh ke air.",
        options = listOf(
            "Pemuda pemberani itu melompat ke sungai dan menyelamatkan anak yang terjatuh ke air.",
            "Pelukis berbakat itu duduk di tepi danau sambil melukis pemandangan matahari terbenam.",
            "Koki berpengalaman itu memotong sayuran dengan sangat cepat di dapur restoran.",
            "Pustakawan ramah itu membantu siswa menemukan buku referensi sejarah di rak belakang."
        ),
        correctAnswer = "Pemuda pemberani itu melompat ke sungai dan menyelamatkan anak yang terjatuh ke air.",
        audioToSpeak = "那位勇敢的青年跳进河里救起了落水儿童。"
    ),

    Exercise(
        id = "u133_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 救护车 的 警笛声 前方 车辆 纷纷 主动 让道",
        targetPinyin = "Tīngdào jiùhùchē de jǐngdíshēng qiánfāng chēliàng fēnfēn zhǔdòng ràngdào",
        targetTranslation = "Mendengar suara sirene ambulans, kendaraan di depan serempak memberi jalan.",
        options = listOf(
            "Mendengar suara sirene ambulans, kendaraan di depan serempak memberi jalan.",
            "Mendengar bunyi bel masuk kelas, para siswa segera duduk rapi di kursi masing-masing.",
            "Mendengar pengumuman jadwal kereta, para penumpang mulai berbaris di depan gerbang.",
            "Mendengar suara petir di kejauhan, warga segera mengangkat jemuran di halaman rumah."
        ),
        correctAnswer = "Mendengar suara sirene ambulans, kendaraan di depan serempak memberi jalan.",
        audioToSpeak = "听到救护车的警笛声前方车辆纷纷主动让道。"
    ),

    Exercise(
        id = "u133_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "有人 突然 晕倒 了 请 赶快 拨打 电话 叫 救护车",
        targetPinyin = "Yǒurén tūrán yūndǎo le qǐng gǎnkuài bōdǎ diànhuà jiào jiùhùchē",
        targetTranslation = "Ada seseorang mendadak pingsan, tolong segera telepon untuk memanggil ambulans.",
        sentenceWithBlank = "Ada seseorang mendadak pingsan, tolong segera telepon untuk memanggil ________.",
        options = listOf("ambulans", "taksi", "syal", "asuransi"),
        correctAnswer = "ambulans",
        audioToSpeak = "有人突然晕倒了请赶快拨打电话叫救护车。"
    ),

    Exercise(
        id = "u133_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ambulans tiba di lokasi kejadian dalam waktu kurang dari sepuluh menit.",
        targetHanzi = "救护车 不到 十 分钟 就 赶到 现场",
        targetPinyin = "Jiùhùchē búdào shí fēnzhōng jiù gǎndào xiànchǎng",
        wordChips = listOf("救护车:Jiùhùchē", "不到:búdào", "十:shí", "分钟:fēnzhōng", "就:jiù", "赶到:gǎndào", "现场:xiànchǎng"),
        correctAnswer = "救护车,不到,十,分钟,就,赶到,现场",
        illustrationRes = 0,
        audioToSpeak = "救护车不到十分钟就赶到现场。"
    ),

    Exercise(
        id = "u133_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas pemadam kebakaran berhasil menyelamatkan seluruh warga.",
        targetHanzi = "消防员 成功 救 出 了 所有 被困 居民",
        targetPinyin = "Xiāofángyuán chénggōng jiù chū le suǒyǒu bèikùn jūmín",
        wordChips = listOf("消防员:Xiāofángyuán", "成功:chénggōng", "救:jiù", "出:chū", "了:le", "所有:suǒyǒu", "被困:bèikùn", "居民:jūmín"),
        correctAnswer = "消防员,成功,救,出,了,所有,被困,居民",
        audioToSpeak = "消防员成功救出了所有被困居民。"
    )
)

val bab133Stage3Part2Exercises = listOf(
    Exercise(
        id = "u133_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抢救",
        targetPinyin = "qiǎngjiù",
        targetTranslation = "memberi pertolongan darurat",
        correctAnswer = "memberi pertolongan darurat",
        audioToSpeak = "抢救",
        pictureOptions = listOf(
            PictureOption("u133_s3_p2_q1_o_1", "memberi pertolongan darurat", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s3_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s3_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u133_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤",
        targetPinyin = "shāng",
        targetTranslation = "luka / cedera",
        correctAnswer = "luka / cedera",
        audioToSpeak = "伤",
        pictureOptions = listOf(
            PictureOption("u133_s3_p2_q2_o_1", "luka / cedera", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u133_s3_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s3_p2_q2_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s3_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u133_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s3_p2_q3_1", "抢救", "qiǎngjiù", "pertolongan darurat"),
            MatchPairItem("u133_s3_p2_q3_2", "伤", "shāng", "luka / cedera"),
            MatchPairItem("u133_s3_p2_q3_3", "病人", "bìngrén", "pasien"),
            MatchPairItem("u133_s3_p2_q3_4", "伤口", "shāngkǒu", "bekas luka")
        )
    ),

    Exercise(
        id = "u133_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi pertolongan darurat",
        sentenceWithBlank = "抢救 (________)",
        targetHanzi = "抢救",
        targetPinyin = "qiǎngjiù",
        correctAnswer = "qiangjiu",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "j", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "抢救"
    ),

    Exercise(
        id = "u133_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luka / cedera",
        sentenceWithBlank = "伤 (________)",
        targetHanzi = "伤",
        targetPinyin = "shāng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "伤"
    ),

    Exercise(
        id = "u133_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 医生 三个 小时 的 紧张 抢救 病人 终于 脱离 危险",
        targetPinyin = "Jīngguò yīshēng sāngè xiǎoshí de jǐnzhāng qiǎngjiù bìngrén zhōngyú tuōlí wēixiǎn",
        targetTranslation = "Setelah tiga jam pertolongan darurat oleh dokter, pasien akhirnya melewati masa kritis.",
        options = listOf(
            "Setelah tiga jam pertolongan darurat oleh dokter, pasien akhirnya melewati masa kritis.",
            "Setelah dua jam perjalanan bus wisata, rombongan akhirnya tiba di kaki gunung.",
            "Setelah satu minggu berlatih keras, paduan suara sekolah tampil memukau di panggung.",
            "Setelah beberapa hari turun hujan, langit pagi ini kembali cerah dan biru."
        ),
        correctAnswer = "Setelah tiga jam pertolongan darurat oleh dokter, pasien akhirnya melewati masa kritis.",
        audioToSpeak = "经过医生三个小时的紧张抢救病人终于脱离危险。"
    ),

    Exercise(
        id = "u133_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 打 篮球 时 不小心 扭 伤 了 脚踝 需要 静养 一 周",
        targetPinyin = "Tā dǎ lánqiú shí bùxiǎoxīn niǔ shāng le jiǎohuái xūyào jìngyǎng yì zhōu",
        targetTranslation = "Saat bermain basket ia tidak sengaja terkilir dan cedera pergelangan kaki, perlu istirahat seminggu.",
        options = listOf(
            "Saat bermain basket ia tidak sengaja terkilir dan cedera pergelangan kaki, perlu istirahat seminggu.",
            "Saat memasak makan siang ia menambahkan sedikit lada hitam agar rasanya lebih gurih.",
            "Saat berjalan di taman kota ia bertemu teman lama dari sekolah menengah pertama.",
            "Saat membaca buku di kafe ia memesan secangkir teh hijau hangat tanpa gula."
        ),
        correctAnswer = "Saat bermain basket ia tidak sengaja terkilir dan cedera pergelangan kaki, perlu istirahat seminggu.",
        audioToSpeak = "他打篮球时不小心扭伤了脚踝需要静养一周。"
    ),

    Exercise(
        id = "u133_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医生 们 争分夺秒 全力 抢救 车祸 中 的 重伤 患者",
        targetPinyin = "Yīshēng men zhēngfēnduómiǎo quánlì qiǎngjiù chēhuò zhōng de zhòngshāng huànzhě",
        targetTranslation = "Para dokter berpacu dengan waktu mengerahkan segala upaya menyelamatkan pasien luka berat.",
        sentenceWithBlank = "Para dokter berpacu dengan waktu mengerahkan segala upaya ________ pasien luka berat.",
        options = listOf("menyelamatkan", "mencegah", "memakai", "membeli"),
        correctAnswer = "menyelamatkan",
        audioToSpeak = "医生们争分夺秒全力抢救车祸中的重伤患者。"
    ),

    Exercise(
        id = "u133_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Luka kecil di jarinya sudah dibersihkan dan diperban rapi.",
        targetHanzi = "手指 上 的 小 伤 已经 包扎 好 了",
        targetPinyin = "Shǒuzhǐ shàng de xiǎo shāng yǐjīng bāozā hǎo le",
        wordChips = listOf("手指:Shǒuzhǐ", "上:shàng", "的:de", "小:xiǎo", "伤:shāng", "已经:yǐjīng", "包扎:bāozā", "好:hǎo", "了:le"),
        correctAnswer = "手指,上,的,小,伤,已经,包扎,好,了",
        illustrationRes = 0,
        audioToSpeak = "手指上的小伤已经包扎好了。"
    ),

    Exercise(
        id = "u133_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berkat pertolongan darurat yang cepat, nyawa pasien berhasil diselamatkan.",
        targetHanzi = "幸好 抢救 及时 病人 转危为安 了",
        targetPinyin = "Xìnghǎo qiǎngjiù jíshí bìngrén zhuǎnwēiwéiān le",
        wordChips = listOf("幸好:Xìnghǎo", "抢救:qiǎngjiù", "及时:jíshí", "病人:bìngrén", "转危为安:zhuǎnwēiwéiān", "了:le"),
        correctAnswer = "幸好,抢救,及时,病人,转危为安,了",
        audioToSpeak = "幸好抢救及时病人转危为安了。"
    )
)
