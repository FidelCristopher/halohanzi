package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 117 (New HSK 5) — Stage 5: 收看, 台灯, 整齐, 整整
val bab117Stage5Part1Exercises = listOf(
    Exercise(
        id = "u117_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收看",
        targetPinyin = "shōukàn",
        targetTranslation = "menonton siaran",
        correctAnswer = "menonton siaran",
        audioToSpeak = "收看",
        pictureOptions = listOf(
            PictureOption("u117_s5_p1_q1_o_1", "menonton siaran", "", R.drawable.art_rel_couple, true),
            PictureOption("u117_s5_p1_q1_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u117_s5_p1_q1_o_3", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u117_s5_p1_q1_o_4", "kalender pekan", "", R.drawable.art_cal_week_cycle, false)
        )
    ),

    Exercise(
        id = "u117_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台灯",
        targetPinyin = "táidēng",
        targetTranslation = "lampu meja",
        correctAnswer = "lampu meja",
        audioToSpeak = "台灯",
        pictureOptions = listOf(
            PictureOption("u117_s5_p1_q2_o_1", "lampu meja", "", R.drawable.art_edu_notebook, true),
            PictureOption("u117_s5_p1_q2_o_2", "pena", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u117_s5_p1_q2_o_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u117_s5_p1_q2_o_4", "koper wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u117_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s5_p1_q3_1", "收看", "shōukàn", "menonton siaran"),
            MatchPairItem("u117_s5_p1_q3_2", "台灯", "táidēng", "lampu meja"),
            MatchPairItem("u117_s5_p1_q3_3", "节目", "jiémù", "acara / program"),
            MatchPairItem("u117_s5_p1_q3_4", "护眼", "hùyǎn", "melindungi mata")
        )
    ),

    Exercise(
        id = "u117_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menonton siaran",
        sentenceWithBlank = "收看 (________)",
        targetHanzi = "收看",
        targetPinyin = "shōukàn",
        correctAnswer = "shoukan",
        keyboardKeys = listOf("s", "h", "o", "u", "k", "a", "n", "e", "i", "b", "d", "g"),
        audioToSpeak = "收看"
    ),

    Exercise(
        id = "u117_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu meja",
        sentenceWithBlank = "台灯 (________)",
        targetHanzi = "台灯",
        targetPinyin = "táidēng",
        correctAnswer = "taideng",
        keyboardKeys = listOf("t", "a", "i", "d", "e", "n", "g", "o", "u", "b", "h", "j"),
        audioToSpeak = "台灯"
    ),

    Exercise(
        id = "u117_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感谢 各位 观众 朋友 准时 收看 今晚 的 新闻",
        targetPinyin = "Gǎnxiè gèwèi guānzhòng péngyou zhǔnshí shōukàn jīnwǎn de xīnwén",
        targetTranslation = "Terima kasih kepada para pemirsa yang tepat waktu menonton siaran berita malam ini.",
        options = listOf(
            "Terima kasih kepada para pemirsa yang tepat waktu menonton siaran berita malam ini.",
            "Terima kasih kepada para tamu yang hadir meramaikan acara pembukaan pameran.",
            "Terima kasih kepada para guru yang sabar membimbing kami selama satu semester.",
            "Terima kasih kepada para relawan yang membantu kelancaran kegiatan sosial ini."
        ),
        correctAnswer = "Terima kasih kepada para pemirsa yang tepat waktu menonton siaran berita malam ini.",
        audioToSpeak = "感谢各位观众朋友准时收看今晚的新闻。"
    ),

    Exercise(
        id = "u117_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 看书 时 记得 打开 书桌 上 的 护眼 台灯",
        targetPinyin = "Wǎnshang kànshū shí jìde dǎkāi shūzhuō shang de hùyǎn táidēng",
        targetTranslation = "Saat membaca buku di malam hari, ingat nyalakan lampu meja pelindung mata di meja belajar.",
        options = listOf(
            "Saat membaca buku di malam hari, ingat nyalakan lampu meja pelindung mata di meja belajar.",
            "Saat bekerja di depan layar, ingat istirahatkan mata setiap satu jam sekali.",
            "Saat belajar di perpustakaan, ingat atur ponsel ke mode senyap terlebih dahulu.",
            "Saat keluar ruangan, ingat matikan pendingin udara untuk menghemat listrik."
        ),
        correctAnswer = "Saat membaca buku di malam hari, ingat nyalakan lampu meja pelindung mata di meja belajar.",
        audioToSpeak = "晚上看书时记得打开书桌上的护眼台灯。"
    ),

    Exercise(
        id = "u117_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爸爸 买 了 一 盏 亮度 可以 调节 的 台灯",
        targetPinyin = "Bàba mǎi le yì zhǎn liàngdù kěyǐ tiáojié de táidēng",
        targetTranslation = "Ayah membeli sebuah lampu meja yang tingkat terangnya bisa diatur.",
        sentenceWithBlank = "Ayah membeli sebuah ________ yang tingkat terangnya bisa diatur.",
        options = listOf("lampu meja", "lemari", "selimut", "baskom"),
        correctAnswer = "lampu meja",
        audioToSpeak = "爸爸买了一盏亮度可以调节的台灯。"
    ),

    Exercise(
        id = "u117_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluarga kami sering bersama-sama menonton acara dokumenter budaya.",
        targetHanzi = "我们 一起 收看 文化 纪录片",
        targetPinyin = "Wǒmen yìqǐ shōukàn wénhuà jìlùpiàn",
        wordChips = listOf("我们:Wǒmen", "一起:yìqǐ", "收看:shōukàn", "文化:wénhuà", "纪录片:jìlùpiàn"),
        correctAnswer = "我们,一起,收看,文化,纪录片",
        illustrationRes = 0,
        audioToSpeak = "我们一起收看文化纪录片。"
    ),

    Exercise(
        id = "u117_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja belajar terdapat sebuah lampu meja berwarna putih.",
        targetHanzi = "书桌 上 放着 一 盏 白 台灯",
        targetPinyin = "Shūzhuō shang fàngzhe yì zhǎn bái táidēng",
        wordChips = listOf("书桌:Shūzhuō", "上:shang", "放着:fàngzhe", "一:yì", "盏:zhǎn", "白:bái", "台灯:táidēng"),
        correctAnswer = "书桌,上,放着,一,盏,白,台灯",
        audioToSpeak = "书桌上放着一盏白台灯。"
    )
)

val bab117Stage5Part2Exercises = listOf(
    Exercise(
        id = "u117_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整齐",
        targetPinyin = "zhěngqí",
        targetTranslation = "rapi / teratur",
        correctAnswer = "rapi / teratur",
        audioToSpeak = "整齐",
        pictureOptions = listOf(
            PictureOption("u117_s5_p2_q1_o_1", "rapi / teratur", "", R.drawable.art_work_office, true),
            PictureOption("u117_s5_p2_q1_o_2", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u117_s5_p2_q1_o_3", "kesehatan", "", R.drawable.art_med_healthy, false),
            PictureOption("u117_s5_p2_q1_o_4", "ujian", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u117_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整整",
        targetPinyin = "zhěngzhěng",
        targetTranslation = "utuh / penuh",
        correctAnswer = "utuh / penuh",
        audioToSpeak = "整整",
        pictureOptions = listOf(
            PictureOption("u117_s5_p2_q2_o_1", "utuh / penuh", "", R.drawable.art_calendar_clock, true),
            PictureOption("u117_s5_p2_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u117_s5_p2_q2_o_3", "pertanyaan", "", R.drawable.art_log_question, false),
            PictureOption("u117_s5_p2_q2_o_4", "membungkuk", "", R.drawable.art_etq_bow, false)
        )
    ),

    Exercise(
        id = "u117_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s5_p2_q3_1", "整齐", "zhěngqí", "rapi / teratur"),
            MatchPairItem("u117_s5_p2_q3_2", "整整", "zhěngzhěng", "utuh / penuh"),
            MatchPairItem("u117_s5_p2_q3_3", "摆放", "bǎifàng", "menata letak"),
            MatchPairItem("u117_s5_p2_q3_4", "坚持", "jiānchí", "tekun bertahan")
        )
    ),

    Exercise(
        id = "u117_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapi / teratur",
        sentenceWithBlank = "整齐 (________)",
        targetHanzi = "整齐",
        targetPinyin = "zhěngqí",
        correctAnswer = "zhengqi",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "整齐"
    ),

    Exercise(
        id = "u117_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utuh / penuh",
        sentenceWithBlank = "整整 (________)",
        targetHanzi = "整整",
        targetPinyin = "zhěngzhěng",
        correctAnswer = "zhengzheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "整整"
    ),

    Exercise(
        id = "u117_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书架 上 的 每 一 本 书 都 摆放 得 非常 整齐",
        targetPinyin = "Shūjià shang de měi yì běn shū dōu bǎifàng de fēicháng zhěngqí",
        targetTranslation = "Setiap buku di atas rak ditata dengan sangat rapi dan teratur.",
        options = listOf(
            "Setiap buku di atas rak ditata dengan sangat rapi dan teratur.",
            "Setiap kamar di lantai dua dibersihkan dengan cepat setiap pagi.",
            "Setiap siswa di kelas ini mengumpulkan tugas tepat pada waktunya.",
            "Setiap hidangan di meja makan dimasak dengan bumbu tradisional pilihan."
        ),
        correctAnswer = "Setiap buku di atas rak ditata dengan sangat rapi dan teratur.",
        audioToSpeak = "书架上的每一本书都摆放得非常整齐。"
    ),

    Exercise(
        id = "u117_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 整理 新家 我们 连续 忙碌 了 整整 两 天",
        targetPinyin = "Wèile zhěnglǐ xīnjiā wǒmen liánxù mánglù le zhěngzhěng liǎng tiān",
        targetTranslation = "Demi merapikan rumah baru, kami sibuk terus-menerus selama dua hari penuh.",
        options = listOf(
            "Demi merapikan rumah baru, kami sibuk terus-menerus selama dua hari penuh.",
            "Demi menyiapkan presentasi penting, kami berlatih berbicara di ruang rapat.",
            "Demi menjaga kebugaran tubuh, kami rutin berjalan kaki setiap sore hari.",
            "Demi lulus ujian bahasa, kami mengulang catatan kosakata setiap malam."
        ),
        correctAnswer = "Demi merapikan rumah baru, kami sibuk terus-menerus selama dua hari penuh.",
        audioToSpeak = "为了整理新家我们连续忙碌了整整两天。"
    ),

    Exercise(
        id = "u117_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大扫除 之后 整个 房间 变得 干净 又 整齐",
        targetPinyin = "Dàsǎochú zhīhòu zhěnggè fángjiān biànde gānjìng yòu zhěngqí",
        targetTranslation = "Setelah kerja bakti bersih-bersih, seluruh ruangan menjadi bersih dan rapi.",
        sentenceWithBlank = "Setelah kerja bakti bersih-bersih, seluruh ruangan menjadi bersih dan ________.",
        options = listOf("rapi", "panas", "mahal", "jauh"),
        correctAnswer = "rapi",
        audioToSpeak = "大扫除之后整个房间变得干净又整齐。"
    ),

    Exercise(
        id = "u117_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan musim semi ini turun selama satu hari penuh tanpa henti.",
        targetHanzi = "这场 春雨 下 了 整整 一 天",
        targetPinyin = "Zhèchǎng chūnyǔ xià le zhěngzhěng yì tiān",
        wordChips = listOf("这场:Zhèchǎng", "春雨:chūnyǔ", "下:xià", "了:le", "整整:zhěngzhěng", "一:yì", "天:tiān"),
        correctAnswer = "这场,春雨,下,了,整整,一,天",
        illustrationRes = 0,
        audioToSpeak = "这场春雨下了整整一天。"
    ),

    Exercise(
        id = "u117_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia selalu merapikan meja kerjanya dengan sangat rapi sebelum pulang.",
        targetHanzi = "他 把 办公桌 收拾 得 很 整齐",
        targetPinyin = "Tā bǎ bàngōngzhuō shōushi de hěn zhěngqí",
        wordChips = listOf("他:Tā", "把:bǎ", "办公桌:bàngōngzhuō", "收拾:shōushi", "得:de", "很:hěn", "整齐:zhěngqí"),
        correctAnswer = "他,把,办公桌,收拾,得,很,整齐",
        audioToSpeak = "他把办公桌收拾得很整齐。"
    )
)
