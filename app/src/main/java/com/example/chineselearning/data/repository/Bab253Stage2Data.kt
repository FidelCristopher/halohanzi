package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 2: Keluar Negeri, Masuk Negeri & Kawasan
 * Kosakata: 出境 (chūjìng), 入境 (rùjìng), 一带 (yídài)
 */

val bab253Stage2Part1Exercises = listOf(
    Exercise(
        id = "u253_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出境",
        targetPinyin = "chūjìng",
        targetTranslation = "keluar negeri / imigrasi keluar",
        correctAnswer = "keluar negeri / imigrasi keluar",
        audioToSpeak = "出境",
        pictureOptions = listOf(
            PictureOption("u253_s2_p1_p1_1", "keluar negeri / imigrasi keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u253_s2_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u253_s2_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u253_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u253_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入境",
        targetPinyin = "rùjìng",
        targetTranslation = "masuk negeri / imigrasi masuk",
        correctAnswer = "masuk negeri / imigrasi masuk",
        audioToSpeak = "入境",
        pictureOptions = listOf(
            PictureOption("u253_s2_p1_p2_1", "masuk negeri / imigrasi masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s2_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u253_s2_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u253_s2_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u253_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s2_p1_q3_1", "出境", "chūjìng", "keluar negeri / imigrasi keluar"),
            MatchPairItem("u253_s2_p1_q3_2", "入境", "rùjìng", "masuk negeri / imigrasi masuk"),
            MatchPairItem("u253_s2_p1_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s2_p1_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar negeri / imigrasi keluar",
        sentenceWithBlank = "出境 (________)",
        targetHanzi = "出境",
        targetPinyin = "chūjìng",
        correctAnswer = "chujing",
        keyboardKeys = listOf("c", "h", "u", "j", "i", "n", "g", "a", "e", "o", "b", "d"),
        audioToSpeak = "出境"
    ),
    Exercise(
        id = "u253_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk negeri / imigrasi masuk",
        sentenceWithBlank = "入境 (________)",
        targetHanzi = "入境",
        targetPinyin = "rùjìng",
        correctAnswer = "rujing",
        keyboardKeys = listOf("r", "u", "j", "i", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "入境"
    ),
    Exercise(
        id = "u253_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理 出境 手续 时 请 提前 准备好 护照",
        targetPinyin = "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào",
        targetTranslation = "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.",
        options = listOf(
            "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.",
        audioToSpeak = "办理出境手续时请提前准备好护照。"
    ),
    Exercise(
        id = "u253_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外国 游客 入境 时 需要 填写 入境卡",
        targetPinyin = "Wàiguó yóukè rùjìng shí xūyào tiánxiě rùjìngkǎ",
        targetTranslation = "Wisatawan asing perlu mengisi kartu kedatangan saat masuk negeri.",
        options = listOf(
            "Wisatawan asing perlu mengisi kartu kedatangan saat masuk negeri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wisatawan asing perlu mengisi kartu kedatangan saat masuk negeri.",
        audioToSpeak = "外国游客入境时需要填写入境卡。"
    ),
    Exercise(
        id = "u253_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "办理 出境 手续 时 请 提前 准备好 护照",
        targetPinyin = "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào",
        targetTranslation = "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.",
        sentenceWithBlank = "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal. (arti 出境 = ________)",
        options = listOf("keluar negeri", "lokal", "wilayah", "wilayah perairan laut"),
        correctAnswer = "keluar negeri",
        audioToSpeak = "办理出境手续时请提前准备好护照。"
    ),
    Exercise(
        id = "u253_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mengurus prosedur imigrasi keluar, siapkan paspor lebih awal.",
        targetHanzi = "办理 出境 手续 时 请 提前 准备好 护照",
        targetPinyin = "Bànlǐ chūjìng shǒuxù shí qǐng tíqián zhǔnbèihǎo hùzhào",
        wordChips = listOf("办理:Bànlǐ", "出境:chūjìng", "手续:shǒuxù", "时:shí", "请:qǐng", "提前:tíqián", "准备好:zhǔnbèihǎo", "护照:hùzhào"),
        correctAnswer = "办理,出境,手续,时,请,提前,准备好,护照",
        illustrationRes = 0,
        audioToSpeak = "办理出境手续时请提前准备好护照。"
    ),
    Exercise(
        id = "u253_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Wisatawan asing perlu mengisi kartu kedatangan saat masuk negeri.",
        targetHanzi = "外国 游客 入境 时 需要 填写 入境卡",
        targetPinyin = "Wàiguó yóukè rùjìng shí xūyào tiánxiě rùjìngkǎ",
        wordChips = listOf("外国:Wàiguó", "游客:yóukè", "入境:rùjìng", "时:shí", "需要:xūyào", "填写:tiánxiě", "入境卡:rùjìngkǎ"),
        correctAnswer = "外国,游客,入境,时,需要,填写,入境卡",
        audioToSpeak = "外国游客入境时需要填写入境卡。"
    )
)

val bab253Stage2Part2Exercises = listOf(
    Exercise(
        id = "u253_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入境",
        targetPinyin = "rùjìng",
        targetTranslation = "masuk negeri / imigrasi masuk",
        correctAnswer = "masuk negeri / imigrasi masuk",
        audioToSpeak = "入境",
        pictureOptions = listOf(
            PictureOption("u253_s2_p2_p1_1", "masuk negeri / imigrasi masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s2_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u253_s2_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u253_s2_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u253_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一带",
        targetPinyin = "yídài",
        targetTranslation = "sekitar kawasan",
        correctAnswer = "sekitar kawasan",
        audioToSpeak = "一带",
        pictureOptions = listOf(
            PictureOption("u253_s2_p2_p2_1", "sekitar kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s2_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u253_s2_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u253_s2_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u253_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s2_p2_q3_1", "入境", "rùjìng", "masuk negeri / imigrasi masuk"),
            MatchPairItem("u253_s2_p2_q3_2", "一带", "yídài", "sekitar kawasan"),
            MatchPairItem("u253_s2_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s2_p2_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk negeri / imigrasi masuk",
        sentenceWithBlank = "入境 (________)",
        targetHanzi = "入境",
        targetPinyin = "rùjìng",
        correctAnswer = "rujing",
        keyboardKeys = listOf("r", "u", "j", "i", "n", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "入境"
    ),
    Exercise(
        id = "u253_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekitar kawasan",
        sentenceWithBlank = "一带 (________)",
        targetHanzi = "一带",
        targetPinyin = "yídài",
        correctAnswer = "yidai",
        keyboardKeys = listOf("y", "i", "d", "a", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "一带"
    ),
    Exercise(
        id = "u253_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "西湖 一带 的 春天 风景 美得 像 画一样",
        targetPinyin = "Xīhú yídài de chūntiān fēngjǐng měide xiàng huàyíyàng",
        targetTranslation = "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan.",
        options = listOf(
            "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan.",
        audioToSpeak = "西湖一带的春天风景美得像画一样。"
    ),
    Exercise(
        id = "u253_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "机场 开通 了 自助 通关 入境 非常 快",
        targetPinyin = "Jīchǎng kāitōng le zìzhù tōngguān rùjìng fēicháng kuài",
        targetTranslation = "Bandara membuka gerbang otomatis sehingga proses masuk sangat cepat.",
        options = listOf(
            "Bandara membuka gerbang otomatis sehingga proses masuk sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bandara membuka gerbang otomatis sehingga proses masuk sangat cepat.",
        audioToSpeak = "机场开通了自助通关入境非常快。"
    ),
    Exercise(
        id = "u253_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "西湖 一带 的 春天 风景 美得 像 画一样",
        targetPinyin = "Xīhú yídài de chūntiān fēngjǐng měide xiàng huàyíyàng",
        targetTranslation = "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan.",
        sentenceWithBlank = "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan. (arti 入境 = ________)",
        options = listOf("masuk negeri", "lokal", "wilayah", "wilayah perairan laut"),
        correctAnswer = "masuk negeri",
        audioToSpeak = "西湖一带的春天风景美得像画一样。"
    ),
    Exercise(
        id = "u253_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan musim semi di sekitar kawasan Danau Barat indah seperti lukisan.",
        targetHanzi = "西湖 一带 的 春天 风景 美得 像 画一样",
        targetPinyin = "Xīhú yídài de chūntiān fēngjǐng měide xiàng huàyíyàng",
        wordChips = listOf("西湖:Xīhú", "一带:yídài", "的:de", "春天:chūntiān", "风景:fēngjǐng", "美得:měide", "像:xiàng", "画一样:huàyíyàng"),
        correctAnswer = "西湖,一带,的,春天,风景,美得,像,画一样",
        illustrationRes = 0,
        audioToSpeak = "西湖一带的春天风景美得像画一样。"
    ),
    Exercise(
        id = "u253_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bandara membuka gerbang otomatis sehingga proses masuk sangat cepat.",
        targetHanzi = "机场 开通 了 自助 通关 入境 非常 快",
        targetPinyin = "Jīchǎng kāitōng le zìzhù tōngguān rùjìng fēicháng kuài",
        wordChips = listOf("机场:Jīchǎng", "开通:kāitōng", "了:le", "自助:zìzhù", "通关:tōngguān", "入境:rùjìng", "非常:fēicháng", "快:kuài"),
        correctAnswer = "机场,开通,了,自助,通关,入境,非常,快",
        audioToSpeak = "机场开通了自助通关入境非常快。"
    )
)
