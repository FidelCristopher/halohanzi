package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 120 (New HSK 5) — Stage 3: 画面, 克服, 毛笔, 秘书
val bab120Stage3Part1Exercises = listOf(
    Exercise(
        id = "u120_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画面",
        targetPinyin = "huàmiàn",
        targetTranslation = "adegan / gambar layar",
        correctAnswer = "adegan / gambar layar",
        audioToSpeak = "画面",
        pictureOptions = listOf(
            PictureOption("u120_s3_p1_q1_o_1", "adegan / gambar layar", "", R.drawable.art_hobby_painting, true),
            PictureOption("u120_s3_p1_q1_o_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u120_s3_p1_q1_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u120_s3_p1_q1_o_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u120_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "克服",
        targetPinyin = "kèfú",
        targetTranslation = "mengatasi",
        correctAnswer = "mengatasi",
        audioToSpeak = "克服",
        pictureOptions = listOf(
            PictureOption("u120_s3_p1_q2_o_1", "mengatasi", "", R.drawable.art_sport_fitness, true),
            PictureOption("u120_s3_p1_q2_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u120_s3_p1_q2_o_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u120_s3_p1_q2_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u120_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s3_p1_q3_1", "画面", "huàmiàn", "adegan / tampilan"),
            MatchPairItem("u120_s3_p1_q3_2", "克服", "kèfú", "mengatasi"),
            MatchPairItem("u120_s3_p1_q3_3", "清晰", "qīngxī", "jernih / jelas"),
            MatchPairItem("u120_s3_p1_q3_4", "困难", "kùnnan", "kesulitan")
        )
    ),

    Exercise(
        id = "u120_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "adegan / gambar layar",
        sentenceWithBlank = "画面 (________)",
        targetHanzi = "画面",
        targetPinyin = "huàmiàn",
        correctAnswer = "huamian",
        keyboardKeys = listOf("h", "u", "a", "m", "i", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "画面"
    ),

    Exercise(
        id = "u120_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatasi",
        sentenceWithBlank = "克服 (________)",
        targetHanzi = "克服",
        targetPinyin = "kèfú",
        correctAnswer = "kefu",
        keyboardKeys = listOf("k", "e", "f", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "克服"
    ),

    Exercise(
        id = "u120_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 动画 电影 的 色彩 和 画面 非常 精美",
        targetPinyin = "Zhè bù dònghuà diànyǐng de sècǎi hé huàmiàn fēicháng jīngměi",
        targetTranslation = "Warna dan tampilan gambar film animasi ini sangat indah memukau.",
        options = listOf(
            "Warna dan tampilan gambar film animasi ini sangat indah memukau.",
            "Suara dan irama musik orkestra malam ini terdengar sangat megah.",
            "Alur dan tokoh novel sejarah ini ditulis dengan sangat menyentuh.",
            "Ruang dan pencahayaan pameran foto ini tertata dengan sangat apik."
        ),
        correctAnswer = "Warna dan tampilan gambar film animasi ini sangat indah memukau.",
        audioToSpeak = "这部动画电影的色彩和画面非常精美。"
    ),

    Exercise(
        id = "u120_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 保持 信心 我们 一定 能 克服 眼前 的 困难",
        targetPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng kèfú yǎnqián de kùnnan",
        targetTranslation = "Asalkan menjaga keyakinan, kita pasti mampu mengatasi kesulitan di depan mata.",
        options = listOf(
            "Asalkan menjaga keyakinan, kita pasti mampu mengatasi kesulitan di depan mata.",
            "Asalkan rajin mencatat kosakata, kita pasti cepat menguasai percakapan harian.",
            "Asalkan berangkat tepat waktu, kita pasti terhindar dari kemacetan pagi.",
            "Asalkan beristirahat cukup, kita pasti kembali bugar untuk bekerja besok."
        ),
        correctAnswer = "Asalkan menjaga keyakinan, kita pasti mampu mengatasi kesulitan di depan mata.",
        audioToSpeak = "只要保持信心我们一定能克服眼前的困难。"
    ),

    Exercise(
        id = "u120_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "为了 学好 汉语 他 努力 克服 了 发音 障碍",
        targetPinyin = "Wèile xuéhǎo Hànyǔ tā nǔlì kèfú le fāyīn zhàng'ài",
        targetTranslation = "Demi menguasai bahasa Mandarin, ia gigih mengatasi hambatan pelafalan.",
        sentenceWithBlank = "Demi menguasai bahasa Mandarin, ia gigih ________ hambatan pelafalan.",
        options = listOf("mengatasi", "menyela", "mengemas", "menelepon"),
        correctAnswer = "mengatasi",
        audioToSpeak = "为了学好汉语他努力克服了发音障碍。"
    ),

    Exercise(
        id = "u120_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adegan hangat pertemuan keluarga itu membuat penonton terharu.",
        targetHanzi = "这个 温馨 的 画面 令人 感动",
        targetPinyin = "Zhège wēnxīn de huàmiàn lìngrén gǎndòng",
        wordChips = listOf("这个:Zhège", "温馨:wēnxīn", "的:de", "画面:huàmiàn", "令人:lìngrén", "感动:gǎndòng"),
        correctAnswer = "这个,温馨,的,画面,令人,感动",
        illustrationRes = 0,
        audioToSpeak = "这个温馨的画面令人感动。"
    ),

    Exercise(
        id = "u120_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan kerja sama tim, kami berhasil mengatasi semua tantangan.",
        targetHanzi = "大家 齐心 克服 了 所有 困难",
        targetPinyin = "Dàjiā qíxīn kèfú le suǒyǒu kùnnan",
        wordChips = listOf("大家:Dàjiā", "齐心:qíxīn", "克服:kèfú", "了:le", "所有:suǒyǒu", "困难:kùnnan"),
        correctAnswer = "大家,齐心,克服,了,所有,困难",
        audioToSpeak = "大家齐心克服了所有困难。"
    )
)

val bab120Stage3Part2Exercises = listOf(
    Exercise(
        id = "u120_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛笔",
        targetPinyin = "máobǐ",
        targetTranslation = "kuas kaligrafi",
        correctAnswer = "kuas kaligrafi",
        audioToSpeak = "毛笔",
        pictureOptions = listOf(
            PictureOption("u120_s3_p2_q1_o_1", "kuas kaligrafi", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u120_s3_p2_q1_o_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u120_s3_p2_q1_o_3", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u120_s3_p2_q1_o_4", "ujian", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u120_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秘书",
        targetPinyin = "mìshū",
        targetTranslation = "sekretaris",
        correctAnswer = "sekretaris",
        audioToSpeak = "秘书",
        pictureOptions = listOf(
            PictureOption("u120_s3_p2_q2_o_1", "sekretaris", "", R.drawable.art_work_clipboard, true),
            PictureOption("u120_s3_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u120_s3_p2_q2_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u120_s3_p2_q2_o_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u120_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s3_p2_q3_1", "毛笔", "máobǐ", "kuas kaligrafi"),
            MatchPairItem("u120_s3_p2_q3_2", "秘书", "mìshū", "sekretaris"),
            MatchPairItem("u120_s3_p2_q3_3", "书法", "shūfǎ", "kaligrafi"),
            MatchPairItem("u120_s3_p2_q3_4", "日程", "rìchéng", "jadwal harian")
        )
    ),

    Exercise(
        id = "u120_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuas kaligrafi",
        sentenceWithBlank = "毛笔 (________)",
        targetHanzi = "毛笔",
        targetPinyin = "máobǐ",
        correctAnswer = "maobi",
        keyboardKeys = listOf("m", "a", "o", "b", "i", "e", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "毛笔"
    ),

    Exercise(
        id = "u120_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekretaris",
        sentenceWithBlank = "秘书 (________)",
        targetHanzi = "秘书",
        targetPinyin = "mìshū",
        correctAnswer = "mishu",
        keyboardKeys = listOf("m", "i", "s", "h", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "秘书"
    ),

    Exercise(
        id = "u120_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 每天 清晨 都 用 毛笔 练习 传统 书法",
        targetPinyin = "Yéye měitiān qīngchén dōu yòng máobǐ liànxí chuántǒng shūfǎ",
        targetTranslation = "Kakek setiap pagi menggunakan kuas kaligrafi untuk berlatih kaligrafi tradisional.",
        options = listOf(
            "Kakek setiap pagi menggunakan kuas kaligrafi untuk berlatih kaligrafi tradisional.",
            "Nenek setiap sore menyiram bunga melati di halaman belakang rumah.",
            "Ayah setiap malam membaca koran ekonomi di ruang kerja lantai dua.",
            "Ibu setiap akhir pekan membuat kue tradisional di dapur rumah."
        ),
        correctAnswer = "Kakek setiap pagi menggunakan kuas kaligrafi untuk berlatih kaligrafi tradisional.",
        audioToSpeak = "爷爷每天清晨都用毛笔练习传统书法。"
    ),

    Exercise(
        id = "u120_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 秘书 提前 为 经理 安排 好 了 下周 的 出差 日程",
        targetPinyin = "Wáng mìshū tíqián wèi jīnglǐ ānpái hǎo le xiàzhōu de chūchāi rìchéng",
        targetTranslation = "Sekretaris Wang terlebih dahulu mengatur jadwal perjalanan dinas minggu depan untuk manajer.",
        options = listOf(
            "Sekretaris Wang terlebih dahulu mengatur jadwal perjalanan dinas minggu depan untuk manajer.",
            "Dokter Li terlebih dahulu memeriksa hasil laboratorium pasien sebelum konsultasi.",
            "Guru Chen terlebih dahulu menyiapkan daftar kosakata baru sebelum kelas dimulai.",
            "Koki Zhang terlebih dahulu memilih bahan sayuran segar di pasar pagi."
        ),
        correctAnswer = "Sekretaris Wang terlebih dahulu mengatur jadwal perjalanan dinas minggu depan untuk manajer.",
        audioToSpeak = "王秘书提前为经理安排好了下周的出差日程。"
    ),

    Exercise(
        id = "u120_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 幅 春联 是 用 毛笔 蘸 墨 亲手 写 成 的",
        targetPinyin = "Zhè fú chūnlián shì yòng máobǐ zhàn mò qīnshǒu xiě chéng de",
        targetTranslation = "Bait Imlek ini ditulis tangan sendiri menggunakan kuas kaligrafi bertinta.",
        sentenceWithBlank = "Bait Imlek ini ditulis tangan sendiri menggunakan ________ bertinta.",
        options = listOf("kuas kaligrafi", "sandal", "penghapus", "busana"),
        correctAnswer = "kuas kaligrafi",
        audioToSpeak = "这幅春联是用毛笔蘸墨亲手写成的。"
    ),

    Exercise(
        id = "u120_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekretaris itu bekerja dengan sangat teliti dan efisien setiap hari.",
        targetHanzi = "这位 秘书 做事 细心 又 高效",
        targetPinyin = "Zhèwèi mìshū zuòshì xìxīn yòu gāoxiào",
        wordChips = listOf("这位:Zhèwèi", "秘书:mìshū", "做事:zuòshì", "细心:xìxīn", "又:yòu", "高效:gāoxiào"),
        correctAnswer = "这位,秘书,做事,细心,又,高效",
        illustrationRes = 0,
        audioToSpeak = "这位秘书做事细心又高效。"
    ),

    Exercise(
        id = "u120_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru mulai belajar menulis karakter Hanzi dengan kuas kaligrafi.",
        targetHanzi = "我 开始 学 用 毛笔 写 汉字",
        targetPinyin = "Wǒ kāishǐ xué yòng máobǐ xiě Hànzì",
        wordChips = listOf("我:Wǒ", "开始:kāishǐ", "学:xué", "用:yòng", "毛笔:máobǐ", "写:xiě", "汉字:Hànzì"),
        correctAnswer = "我,开始,学,用,毛笔,写,汉字",
        audioToSpeak = "我开始学用毛笔写汉字。"
    )
)
