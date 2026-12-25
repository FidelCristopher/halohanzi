package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 115 (New HSK 5) — Stage 5: 样式, 止, 竹子, 阻止
val bab115Stage5Part1Exercises = listOf(
    Exercise(
        id = "u115_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样式",
        targetPinyin = "yàngshì",
        targetTranslation = "model / corak",
        correctAnswer = "model / corak",
        audioToSpeak = "样式",
        pictureOptions = listOf(
            PictureOption("u115_s5_p1_q1_o_1", "model / corak", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u115_s5_p1_q1_o_2", "kalender pekan", "", R.drawable.art_cal_week_cycle, false),
            PictureOption("u115_s5_p1_q1_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u115_s5_p1_q1_o_4", "istirahat di ranjang", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u115_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "止",
        targetPinyin = "zhǐ",
        targetTranslation = "berhenti / batas",
        correctAnswer = "berhenti / batas",
        audioToSpeak = "止",
        pictureOptions = listOf(
            PictureOption("u115_s5_p1_q2_o_1", "berhenti / batas", "", R.drawable.art_mod_wrong, true),
            PictureOption("u115_s5_p1_q2_o_2", "perayaan piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u115_s5_p1_q2_o_3", "olahraga lari", "", R.drawable.art_sport_running, false),
            PictureOption("u115_s5_p1_q2_o_4", "bernyanyi", "", R.drawable.art_digi_music_sing, false)
        )
    ),

    Exercise(
        id = "u115_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s5_p1_q3_1", "样式", "yàngshì", "model / corak"),
            MatchPairItem("u115_s5_p1_q3_2", "止", "zhǐ", "berhenti / batas"),
            MatchPairItem("u115_s5_p1_q3_3", "新颖", "xīnyǐng", "baru & segar"),
            MatchPairItem("u115_s5_p1_q3_4", "为止", "wéizhǐ", "hingga batas")
        )
    ),

    Exercise(
        id = "u115_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model / corak",
        sentenceWithBlank = "样式 (________)",
        targetHanzi = "样式",
        targetPinyin = "yàngshì",
        correctAnswer = "yangshi",
        keyboardKeys = listOf("y", "a", "n", "g", "s", "h", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "样式"
    ),

    Exercise(
        id = "u115_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berhenti / batas",
        sentenceWithBlank = "止 (________)",
        targetHanzi = "止",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "止"
    ),

    Exercise(
        id = "u115_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 批 新款 服装 的 样式 非常 新颖 时尚",
        targetPinyin = "Zhè pī xīnkuǎn fúzhuāng de yàngshì fēicháng xīnyǐng shíshàng",
        targetTranslation = "Model koleksi pakaian terbaru ini sangat segar dan modis.",
        options = listOf(
            "Model koleksi pakaian terbaru ini sangat segar dan modis.",
            "Bahan kain sutra alami ini terasa sangat halus dan sejuk.",
            "Ukuran sepatu olahraga ini tersedia lengkap di semua cabang.",
            "Warna tas kulit asli ini sangat serasi dengan jas formal."
        ),
        correctAnswer = "Model koleksi pakaian terbaru ini sangat segar dan modis.",
        audioToSpeak = "这批新款服装的样式非常新颖时尚。"
    ),

    Exercise(
        id = "u115_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "目前 为 止 所有 筹备 工作 都 进展 顺利",
        targetPinyin = "Mùqián wéi zhǐ suǒyǒu chóubèi gōngzuò dōu jìnzhǎn shùnlì",
        targetTranslation = "Hingga saat ini seluruh pekerjaan persiapan berjalan lancar.",
        options = listOf(
            "Hingga saat ini seluruh pekerjaan persiapan berjalan lancar.",
            "Sejak bulan lalu jumlah peserta pelatihan terus meningkat.",
            "Setelah acara usai panitia langsung mengevaluasi hasil kegiatan.",
            "Sebelum rapat dimulai semua dokumen telah dibagikan kepada peserta."
        ),
        correctAnswer = "Hingga saat ini seluruh pekerjaan persiapan berjalan lancar.",
        audioToSpeak = "目前为止所有筹备工作都进展顺利。"
    ),

    Exercise(
        id = "u115_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "店 里 展示 着 各种 不同 样式 的 茶具",
        targetPinyin = "Diàn lǐ zhǎnshì zhe gèzhǒng bùtóng yàngshì de chájù",
        targetTranslation = "Di dalam toko dipajang berbagai model perangkat teh yang berbeda.",
        sentenceWithBlank = "Di dalam toko dipajang berbagai ________ perangkat teh yang berbeda.",
        options = listOf("model", "rasa", "berat", "suhu"),
        correctAnswer = "model",
        audioToSpeak = "店里展示着各种不同样式的茶具。"
    ),

    Exercise(
        id = "u115_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hingga hari ini hujan masih belum berhenti turun.",
        targetHanzi = "到 今天 为 止 雨 还 没 停",
        targetPinyin = "Dào jīntiān wéi zhǐ yǔ hái méi tíng",
        wordChips = listOf("到:Dào", "今天:jīntiān", "为:wéi", "止:zhǐ", "雨:yǔ", "还:hái", "没:méi", "停:tíng"),
        correctAnswer = "到,今天,为,止,雨,还,没,停",
        illustrationRes = 0,
        audioToSpeak = "到今天为止雨还没停。"
    ),

    Exercise(
        id = "u115_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Model meja kayu ini sangat sederhana dan elegan.",
        targetHanzi = "这 张 桌子 的 样式 很 简洁",
        targetPinyin = "Zhè zhāng zhuōzi de yàngshì hěn jiǎnjié",
        wordChips = listOf("这:Zhè", "张:zhāng", "桌子:zhuōzi", "的:de", "样式:yàngshì", "很:hěn", "简洁:jiǎnjié"),
        correctAnswer = "这,张,桌子,的,样式,很,简洁",
        audioToSpeak = "这张桌子的样式很简洁。"
    )
)

val bab115Stage5Part2Exercises = listOf(
    Exercise(
        id = "u115_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竹子",
        targetPinyin = "zhúzi",
        targetTranslation = "bambu",
        correctAnswer = "bambu",
        audioToSpeak = "竹子",
        pictureOptions = listOf(
            PictureOption("u115_s5_p2_q1_o_1", "bambu", "", R.drawable.art_rel_care, true),
            PictureOption("u115_s5_p2_q1_o_2", "internet", "", R.drawable.art_digi_internet, false),
            PictureOption("u115_s5_p2_q1_o_3", "guru kelas", "", R.drawable.art_person_guru, false),
            PictureOption("u115_s5_p2_q1_o_4", "olahraga kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u115_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻止",
        targetPinyin = "zǔzhǐ",
        targetTranslation = "mencegah / menghentikan",
        correctAnswer = "mencegah / menghentikan",
        audioToSpeak = "阻止",
        pictureOptions = listOf(
            PictureOption("u115_s5_p2_q2_o_1", "mencegah / menghentikan", "", R.drawable.art_log_question, true),
            PictureOption("u115_s5_p2_q2_o_2", "belajar bersama", "", R.drawable.art_edu_study, false),
            PictureOption("u115_s5_p2_q2_o_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u115_s5_p2_q2_o_4", "cuaca dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u115_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s5_p2_q3_1", "竹子", "zhúzi", "bambu"),
            MatchPairItem("u115_s5_p2_q3_2", "阻止", "zǔzhǐ", "mencegah"),
            MatchPairItem("u115_s5_p2_q3_3", "翠绿", "cuìlǜ", "hijau zamrud"),
            MatchPairItem("u115_s5_p2_q3_4", "及时", "jíshí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u115_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bambu",
        sentenceWithBlank = "竹子 (________)",
        targetHanzi = "竹子",
        targetPinyin = "zhúzi",
        correctAnswer = "zhuzi",
        keyboardKeys = listOf("z", "h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "竹子"
    ),

    Exercise(
        id = "u115_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah / menghentikan",
        sentenceWithBlank = "阻止 (________)",
        targetHanzi = "阻止",
        targetPinyin = "zǔzhǐ",
        correctAnswer = "zuzhi",
        keyboardKeys = listOf("z", "u", "h", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "阻止"
    ),

    Exercise(
        id = "u115_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山坡 上 种满 了 翠绿 挺拔 的 竹子",
        targetPinyin = "Shānpō shang zhòngmǎn le cuìlǜ tǐngbá de zhúzi",
        targetTranslation = "Di lereng bukit ditanami penuh bambu yang hijau zamrud dan tegak.",
        options = listOf(
            "Di lereng bukit ditanami penuh bambu yang hijau zamrud dan tegak.",
            "Di tepi pantai berjajar rapi pohon kelapa yang rindang.",
            "Di halaman rumah tumbuh subur berbagai tanaman obat tradisional.",
            "Di tengah hutan mengalir sungai kecil yang sangat jernih."
        ),
        correctAnswer = "Di lereng bukit ditanami penuh bambu yang hijau zamrud dan tegak.",
        audioToSpeak = "山坡上种满了翠绿挺拔的竹子。"
    ),

    Exercise(
        id = "u115_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保安 及时 阻止 了 这 起 危险 事故 的 发生",
        targetPinyin = "Bǎoān jíshí zǔzhǐ le zhè qǐ wēixiǎn shìgù de fāshēng",
        targetTranslation = "Petugas keamanan tepat waktu mencegah terjadinya kecelakaan berbahaya ini.",
        options = listOf(
            "Petugas keamanan tepat waktu mencegah terjadinya kecelakaan berbahaya ini.",
            "Dokter jaga segera memeriksa kondisi pasien di ruang darurat.",
            "Guru pembimbing membantu siswa menyelesaikan tugas penelitian ilmiah.",
            "Relawan lingkungan membersihkan sampah plastik di sepanjang sungai."
        ),
        correctAnswer = "Petugas keamanan tepat waktu mencegah terjadinya kecelakaan berbahaya ini.",
        audioToSpeak = "保安及时阻止了这起危险事故的发生。"
    ),

    Exercise(
        id = "u115_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "任何 困难 都 无法 阻止 我们 前进 的 脚步",
        targetPinyin = "Rènhé kùnnan dōu wúfǎ zǔzhǐ wǒmen qiánjìn de jiǎobù",
        targetTranslation = "Kesulitan apa pun tidak dapat menghentikan langkah kita untuk maju.",
        sentenceWithBlank = "Kesulitan apa pun tidak dapat ________ langkah kita untuk maju.",
        options = listOf("menghentikan", "mempercepat", "mengukur", "menyerahkan"),
        correctAnswer = "menghentikan",
        audioToSpeak = "任何困难都无法阻止我们前进的脚步。"
    ),

    Exercise(
        id = "u115_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus segera mencegah perilaku yang merusak lingkungan.",
        targetHanzi = "我们 必须 及时 阻止 破坏 环境",
        targetPinyin = "Wǒmen bìxū jíshí zǔzhǐ pòhuài huánjìng",
        wordChips = listOf("我们:Wǒmen", "必须:bìxū", "及时:jíshí", "阻止:zǔzhǐ", "破坏:pòhuài", "环境:huánjìng"),
        correctAnswer = "我们,必须,及时,阻止,破坏,环境",
        illustrationRes = 0,
        audioToSpeak = "我们必须及时阻止破坏环境。"
    ),

    Exercise(
        id = "u115_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam budaya Tionghoa, bambu melambangkan keteguhan dan kerendahan hati.",
        targetHanzi = "竹子 象征 着 坚韧 与 谦虚",
        targetPinyin = "Zhúzi xiàngzhēng zhe jiānrèn yǔ qiānxū",
        wordChips = listOf("竹子:Zhúzi", "象征:xiàngzhēng", "着:zhe", "坚韧:jiānrèn", "与:yǔ", "谦虚:qiānxū"),
        correctAnswer = "竹子,象征,着,坚韧,与,谦虚",
        audioToSpeak = "竹子象征着坚韧与谦虚。"
    )
)
