package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 129 (New HSK 5) — Stage 3: 手续, 威胁, 握手, 选手
val bab129Stage3Part1Exercises = listOf(
    Exercise(
        id = "u129_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手续",
        targetPinyin = "shǒuxù",
        targetTranslation = "prosedur / administrasi",
        correctAnswer = "prosedur / administrasi",
        audioToSpeak = "手续",
        pictureOptions = listOf(
            PictureOption("u129_s3_p1_q1_o_1", "prosedur / administrasi", "", R.drawable.art_tour_passport, true),
            PictureOption("u129_s3_p1_q1_o_2", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u129_s3_p1_q1_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u129_s3_p1_q1_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u129_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "威胁",
        targetPinyin = "wēixié",
        targetTranslation = "mengancam",
        correctAnswer = "mengancam",
        audioToSpeak = "威胁",
        pictureOptions = listOf(
            PictureOption("u129_s3_p1_q2_o_1", "mengancam", "", R.drawable.art_med_headache, true),
            PictureOption("u129_s3_p1_q2_o_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u129_s3_p1_q2_o_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u129_s3_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u129_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s3_p1_q3_1", "手续", "shǒuxù", "prosedur / administrasi"),
            MatchPairItem("u129_s3_p1_q3_2", "威胁", "wēixié", "mengancam"),
            MatchPairItem("u129_s3_p1_q3_3", "住院", "zhùyuàn", "rawat inap"),
            MatchPairItem("u129_s3_p1_q3_4", "健康", "jiànkāng", "kesehatan")
        )
    ),

    Exercise(
        id = "u129_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prosedur / administrasi",
        sentenceWithBlank = "手续 (________)",
        targetHanzi = "手续",
        targetPinyin = "shǒuxù",
        correctAnswer = "shouxu",
        keyboardKeys = listOf("s", "h", "o", "u", "x", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "手续"
    ),

    Exercise(
        id = "u129_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengancam",
        sentenceWithBlank = "威胁 (________)",
        targetHanzi = "威胁",
        targetPinyin = "wēixié",
        correctAnswer = "weixie",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "威胁"
    ),

    Exercise(
        id = "u129_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 护士 热情 引导 下 我们 很快 办 好 了 出院 手续",
        targetPinyin = "Zài hùshi rèqíng yǐndǎo xià wǒmen hěnkuài bàn hǎo le chūyuàn shǒuxù",
        targetTranslation = "Dengan panduan ramah perawat, kami cepat menyelesaikan prosedur keluar rumah sakit.",
        options = listOf(
            "Dengan panduan ramah perawat, kami cepat menyelesaikan prosedur keluar rumah sakit.",
            "Dengan bantuan peta kota, kami mudah menemukan stasiun kereta bawah tanah terdekat.",
            "Dengan kerja sama tim, kami berhasil menyelesaikan laporan proyek sebelum tenggat.",
            "Dengan latihan rutin setiap pagi, kami sanggup menyelesaikan lari lima kilometer."
        ),
        correctAnswer = "Dengan panduan ramah perawat, kami cepat menyelesaikan prosedur keluar rumah sakit.",
        audioToSpeak = "在护士热情引导下我们很快办好了出院手续。"
    ),

    Exercise(
        id = "u129_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "空气 污染 和 缺乏 运动 正 成为 威胁 健康 的 隐患",
        targetPinyin = "Kōngqì wūrǎn hé quēfá yùndòng zhèng chéngwéi wēixié jiànkāng de yǐnhuàn",
        targetTranslation = "Polusi udara dan kurang bergerak menjadi risiko yang mengancam kesehatan.",
        options = listOf(
            "Polusi udara dan kurang bergerak menjadi risiko yang mengancam kesehatan.",
            "Sayuran organik dan buah segar menjadi sumber vitamin alami setiap hari.",
            "Jalur sepeda baru dan taman kota menjadi fasilitas favorit warga akhir pekan.",
            "Kamus digital dan audio pelafalan menjadi alat bantu efektif belajar Mandarin."
        ),
        correctAnswer = "Polusi udara dan kurang bergerak menjadi risiko yang mengancam kesehatan.",
        audioToSpeak = "空气污染和缺乏运动正成为威胁健康的隐患。"
    ),

    Exercise(
        id = "u129_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 很多 医院 住院 手续 都 可以 在 自助机 上 办理",
        targetPinyin = "Xiànzài hěnduō yīyuàn zhùyuàn shǒuxù dōu kěyǐ zài zìzhùjī shang bànlǐ",
        targetTranslation = "Kini banyak prosedur rawat inap rumah sakit bisa diurus melalui mesin layanan mandiri.",
        sentenceWithBlank = "Kini banyak ________ rawat inap rumah sakit bisa diurus melalui mesin layanan mandiri.",
        options = listOf("prosedur", "sarung tangan", "atlet", "diagnosis"),
        correctAnswer = "prosedur",
        audioToSpeak = "现在很多医院住院手续都可以在自助机上办理。"
    ),

    Exercise(
        id = "u129_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menjaga hutan agar satwa liar tidak terancam punah.",
        targetHanzi = "保护 生态 减少 对 动物 的 威胁",
        targetPinyin = "Bǎohù shēngtài jiǎnshǎo duì dòngwù de wēixié",
        wordChips = listOf("保护:Bǎohù", "生态:shēngtài", "减少:jiǎnshǎo", "对:duì", "动物:dòngwù", "的:de", "威胁:wēixié"),
        correctAnswer = "保护,生态,减少,对,动物,的,威胁",
        illustrationRes = 0,
        audioToSpeak = "保护生态减少对动物的威胁。"
    ),

    Exercise(
        id = "u129_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bawa kartu identitas untuk mengurus prosedur pendaftaran.",
        targetHanzi = "请 带 证件 办理 入院 手续",
        targetPinyin = "Qǐng dài zhèngjiàn bànlǐ rùyuàn shǒuxù",
        wordChips = listOf("请:Qǐng", "带:dài", "证件:zhèngjiàn", "办理:bànlǐ", "入院:rùyuàn", "手续:shǒuxù"),
        correctAnswer = "请,带,证件,办理,入院,手续",
        audioToSpeak = "请带证件办理入院手续。"
    )
)

val bab129Stage3Part2Exercises = listOf(
    Exercise(
        id = "u129_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "握手",
        targetPinyin = "wòshǒu",
        targetTranslation = "berjabat tangan",
        correctAnswer = "berjabat tangan",
        audioToSpeak = "握手",
        pictureOptions = listOf(
            PictureOption("u129_s3_p2_q1_o_1", "berjabat tangan", "", R.drawable.art_two_friends, true),
            PictureOption("u129_s3_p2_q1_o_2", "membungkuk", "", R.drawable.art_etq_bow, false),
            PictureOption("u129_s3_p2_q1_o_3", "satu orang", "", R.drawable.art_person_single, false),
            PictureOption("u129_s3_p2_q1_o_4", "tetangga", "", R.drawable.art_rel_neighbor, false)
        )
    ),

    Exercise(
        id = "u129_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选手",
        targetPinyin = "xuǎnshǒu",
        targetTranslation = "peserta / atlet",
        correctAnswer = "peserta / atlet",
        audioToSpeak = "选手",
        pictureOptions = listOf(
            PictureOption("u129_s3_p2_q2_o_1", "peserta / atlet", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u129_s3_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u129_s3_p2_q2_o_3", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u129_s3_p2_q2_o_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u129_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s3_p2_q3_1", "握手", "wòshǒu", "berjabat tangan"),
            MatchPairItem("u129_s3_p2_q3_2", "选手", "xuǎnshǒu", "peserta / atlet"),
            MatchPairItem("u129_s3_p2_q3_3", "致谢", "zhìxiè", "mengucapkan terima kasih"),
            MatchPairItem("u129_s3_p2_q3_4", "参赛", "cānsài", "mengikuti lomba")
        )
    ),

    Exercise(
        id = "u129_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjabat tangan",
        sentenceWithBlank = "握手 (________)",
        targetHanzi = "握手",
        targetPinyin = "wòshǒu",
        correctAnswer = "woshou",
        keyboardKeys = listOf("w", "o", "s", "h", "u", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "握手"
    ),

    Exercise(
        id = "u129_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peserta / atlet",
        sentenceWithBlank = "选手 (________)",
        targetHanzi = "选手",
        targetPinyin = "xuǎnshǒu",
        correctAnswer = "xuanshou",
        keyboardKeys = listOf("x", "u", "a", "n", "s", "h", "o", "e", "i", "b", "d", "g"),
        audioToSpeak = "选手"
    ),

    Exercise(
        id = "u129_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "康复 出院 时 病人 感激 地 与 主治 医生 握手 致谢",
        targetPinyin = "Kāngfù chūyuàn shí bìngrén gǎnjī de yǔ zhǔzhì yīshēng wòshǒu zhìxiè",
        targetTranslation = "Saat sembuh dan keluar rumah sakit, pasien berjabat tangan penuh syukur dengan dokter.",
        options = listOf(
            "Saat sembuh dan keluar rumah sakit, pasien berjabat tangan penuh syukur dengan dokter.",
            "Saat tiba di hotel pantai, wisatawan memotret pemandangan laut dari balkon.",
            "Saat membuka pameran buku, panitia membagikan katalog acara kepada pengunjung.",
            "Saat selesai jam pelajaran, siswa merapikan meja dan kursi di ruang kelas."
        ),
        correctAnswer = "Saat sembuh dan keluar rumah sakit, pasien berjabat tangan penuh syukur dengan dokter.",
        audioToSpeak = "康复出院时病人感激地与主治医生握手致谢。"
    ),

    Exercise(
        id = "u129_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医疗 保障 团队 全程 守护 着 每 位 马拉松 选手 的 安全",
        targetPinyin = "Yīliáo bǎozhàng tuánduì quánchéng shǒuhù zhe měi wèi mǎlāsōng xuǎnshǒu de ānquán",
        targetTranslation = "Tim medis siaga penuh menjaga keselamatan setiap peserta lomba maraton sepanjang rute.",
        options = listOf(
            "Tim medis siaga penuh menjaga keselamatan setiap peserta lomba maraton sepanjang rute.",
            "Tim kurator museum menata rapi seluruh koleksi lukisan kuno di galeri timur.",
            "Tim koki restoran menyiapkan hidangan pembuka hangat sebelum tamu undangan tiba.",
            "Tim insinyur memeriksa kelayakan jalur kereta sebelum operasi perdana besok."
        ),
        correctAnswer = "Tim medis siaga penuh menjaga keselamatan setiap peserta lomba maraton sepanjang rute.",
        audioToSpeak = "医疗保障团队全程守护着每位马拉松选手的安全。"
    ),

    Exercise(
        id = "u129_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "比赛 结束 后 两位 选手 微笑 着 互相 握手 鼓励",
        targetPinyin = "Bǐsài jiéshù hòu liǎngwèi xuǎnshǒu wēixiào zhe hùxiāng wòshǒu gǔlì",
        targetTranslation = "Usai pertandingan, kedua atlet tersenyum saling berjabat tangan memberi semangat.",
        sentenceWithBlank = "Usai pertandingan, kedua ________ tersenyum saling berjabat tangan memberi semangat.",
        options = listOf("atlet", "obat", "prosedur", "operasi"),
        correctAnswer = "atlet",
        audioToSpeak = "比赛结束后两位选手微笑着互相握手鼓励。"
    ),

    Exercise(
        id = "u129_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat pertama kali berkenalan, mereka tersenyum dan berjabat tangan ramah.",
        targetHanzi = "初次 见面 大家 友好 地 握手",
        targetPinyin = "Chūcì jiànmiàn dàjiā yǒuhǎo de wòshǒu",
        wordChips = listOf("初次:Chūcì", "见面:jiànmiàn", "大家:dàjiā", "友好:yǒuhǎo", "地:de", "握手:wòshǒu"),
        correctAnswer = "初次,见面,大家,友好,地,握手",
        illustrationRes = 0,
        audioToSpeak = "初次见面大家友好地握手。"
    ),

    Exercise(
        id = "u129_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para peserta lomba pidato tampil percaya diri di atas panggung.",
        targetHanzi = "参赛 选手 们 表现 得 很 出色",
        targetPinyin = "Cānsài xuǎnshǒu men biǎoxiàn de hěn chūsè",
        wordChips = listOf("参赛:Cānsài", "选手:xuǎnshǒu", "们:men", "表现:biǎoxiàn", "得:de", "很:hěn", "出色:chūsè"),
        correctAnswer = "参赛,选手,们,表现,得,很,出色",
        audioToSpeak = "参赛选手们表现得很出色。"
    )
)
