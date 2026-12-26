package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 118 (New HSK 5) — Stage 2: 贡献, 果实, 教材, 厘米
val bab118Stage2Part1Exercises = listOf(
    Exercise(
        id = "u118_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贡献",
        targetPinyin = "gòngxiàn",
        targetTranslation = "kontribusi",
        correctAnswer = "kontribusi",
        audioToSpeak = "贡献",
        pictureOptions = listOf(
            PictureOption("u118_s2_p1_q1_o_1", "kontribusi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u118_s2_p1_q1_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u118_s2_p1_q1_o_3", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u118_s2_p1_q1_o_4", "mobil taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u118_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果实",
        targetPinyin = "guǒshí",
        targetTranslation = "buah / hasil panen",
        correctAnswer = "buah / hasil panen",
        audioToSpeak = "果实",
        pictureOptions = listOf(
            PictureOption("u118_s2_p1_q2_o_1", "buah / hasil panen", "", R.drawable.art_nature_flower, true),
            PictureOption("u118_s2_p1_q2_o_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u118_s2_p1_q2_o_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u118_s2_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u118_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s2_p1_q3_1", "贡献", "gòngxiàn", "kontribusi"),
            MatchPairItem("u118_s2_p1_q3_2", "果实", "guǒshí", "buah / hasil"),
            MatchPairItem("u118_s2_p1_q3_3", "农业", "nóngyè", "pertanian"),
            MatchPairItem("u118_s2_p1_q3_4", "丰收", "fēngshōu", "panen raya")
        )
    ),

    Exercise(
        id = "u118_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kontribusi",
        sentenceWithBlank = "贡献 (________)",
        targetHanzi = "贡献",
        targetPinyin = "gòngxiàn",
        correctAnswer = "gongxian",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "贡献"
    ),

    Exercise(
        id = "u118_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah / hasil panen",
        sentenceWithBlank = "果实 (________)",
        targetHanzi = "果实",
        targetPinyin = "guǒshí",
        correctAnswer = "guoshi",
        keyboardKeys = listOf("g", "u", "o", "s", "h", "i", "a", "e", "b", "d", "j", "l"),
        audioToSpeak = "果实"
    ),

    Exercise(
        id = "u118_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 科学家 为 现代 农业 发展 做出 了 巨大 贡献",
        targetPinyin = "Xǔduō kēxuéjiā wèi xiàndài nóngyè fāzhǎn zuòchū le jùdà gòngxiàn",
        targetTranslation = "Banyak ilmuwan memberikan kontribusi besar bagi perkembangan pertanian modern.",
        options = listOf(
            "Banyak ilmuwan memberikan kontribusi besar bagi perkembangan pertanian modern.",
            "Banyak arsitek merancang gedung hemat energi di pusat kota metropolitan.",
            "Banyak dokter relawan memberikan pemeriksaan kesehatan gratis di desa terpencil.",
            "Banyak guru muda mengembangkan media belajar digital yang interaktif."
        ),
        correctAnswer = "Banyak ilmuwan memberikan kontribusi besar bagi perkembangan pertanian modern.",
        audioToSpeak = "许多科学家为现代农业发展做出了巨大贡献。"
    ),

    Exercise(
        id = "u118_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 到 了 果园 里 挂满 了 沉甸甸 的 果实",
        targetPinyin = "Qiūtiān dào le guǒyuán lǐ guàmǎn le chéndiàndiàn de guǒshí",
        targetTranslation = "Musim gugur tiba, kebun buah dipenuhi buah-buahan yang ranum dan berat.",
        options = listOf(
            "Musim gugur tiba, kebun buah dipenuhi buah-buahan yang ranum dan berat.",
            "Musim semi tiba, tepi danau dipenuhi bunga-bunga yang bermekaran indah.",
            "Musim dingin tiba, puncak gunung diselimuti salju putih yang tebal.",
            "Musim panas tiba, pantai selatan ramai dikunjungi wisatawan lokal."
        ),
        correctAnswer = "Musim gugur tiba, kebun buah dipenuhi buah-buahan yang ranum dan berat.",
        audioToSpeak = "秋天到了果园里挂满了沉甸甸的果实。"
    ),

    Exercise(
        id = "u118_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 多年 辛勤 努力 我们 终于 收获 了 果实",
        targetPinyin = "Jīngguò duōnián xīnqín nǔlì wǒmen zhōngyú shōuhuò le guǒshí",
        targetTranslation = "Setelah bertahun-tahun bekerja keras, kita akhirnya memetik buah keberhasilan.",
        sentenceWithBlank = "Setelah bertahun-tahun bekerja keras, kita akhirnya memetik ________ keberhasilan.",
        options = listOf("buah", "bensin", "sentimeter", "tahu"),
        correctAnswer = "buah",
        audioToSpeak = "经过多年辛勤努力我们终于收获了果实。"
    ),

    Exercise(
        id = "u118_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anggota tim memberikan kontribusi penting bagi proyek ini.",
        targetHanzi = "每 位 成员 都 做出 了 贡献",
        targetPinyin = "Měi wèi chéngyuán dōu zuòchū le gòngxiàn",
        wordChips = listOf("每:Měi", "位:wèi", "成员:chéngyuán", "都:dōu", "做出:zuòchū", "了:le", "贡献:gòngxiàn"),
        correctAnswer = "每,位,成员,都,做出,了,贡献",
        illustrationRes = 0,
        audioToSpeak = "每位成员都做出了贡献。"
    ),

    Exercise(
        id = "u118_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pohon buah di kebun kakek berbuah lebat tahun ini.",
        targetHanzi = "果树 上 结满 了 甜美 果实",
        targetPinyin = "Guǒshù shang jiémǎn le tiánměi guǒshí",
        wordChips = listOf("果树:Guǒshù", "上:shang", "结满:jiémǎn", "了:le", "甜美:tiánměi", "果实:guǒshí"),
        correctAnswer = "果树,上,结满,了,甜美,果实",
        audioToSpeak = "果树上结满了甜美果实。"
    )
)

val bab118Stage2Part2Exercises = listOf(
    Exercise(
        id = "u118_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教材",
        targetPinyin = "jiàocái",
        targetTranslation = "bahan ajar",
        correctAnswer = "bahan ajar",
        audioToSpeak = "教材",
        pictureOptions = listOf(
            PictureOption("u118_s2_p2_q1_o_1", "bahan ajar", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u118_s2_p2_q1_o_2", "papan tugas", "", R.drawable.art_work_clipboard, false),
            PictureOption("u118_s2_p2_q1_o_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u118_s2_p2_q1_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u118_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厘米",
        targetPinyin = "límǐ",
        targetTranslation = "sentimeter",
        correctAnswer = "sentimeter",
        audioToSpeak = "厘米",
        pictureOptions = listOf(
            PictureOption("u118_s2_p2_q2_o_1", "sentimeter", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u118_s2_p2_q2_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u118_s2_p2_q2_o_3", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u118_s2_p2_q2_o_4", "jam dinding", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u118_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s2_p2_q3_1", "教材", "jiàocái", "bahan ajar"),
            MatchPairItem("u118_s2_p2_q3_2", "厘米", "límǐ", "sentimeter"),
            MatchPairItem("u118_s2_p2_q3_3", "编写", "biānxiě", "menyusun / menulis"),
            MatchPairItem("u118_s2_p2_q3_4", "长度", "chángdù", "ukuran panjang")
        )
    ),

    Exercise(
        id = "u118_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan ajar",
        sentenceWithBlank = "教材 (________)",
        targetHanzi = "教材",
        targetPinyin = "jiàocái",
        correctAnswer = "jiaocai",
        keyboardKeys = listOf("j", "i", "a", "o", "c", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "教材"
    ),

    Exercise(
        id = "u118_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sentimeter",
        sentenceWithBlank = "厘米 (________)",
        targetHanzi = "厘米",
        targetPinyin = "límǐ",
        correctAnswer = "limi",
        keyboardKeys = listOf("l", "i", "m", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "厘米"
    ),

    Exercise(
        id = "u118_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 汉语 教材 内容 实用 且 插图 丰富",
        targetPinyin = "Zhè tào Hànyǔ jiàocái nèiróng shíyòng qiě chātú fēngfù",
        targetTranslation = "Set bahan ajar bahasa Mandarin ini isinya praktis dan ilustrasinya kaya.",
        options = listOf(
            "Set bahan ajar bahasa Mandarin ini isinya praktis dan ilustrasinya kaya.",
            "Set peralatan dapur ini bahannya kuat dan sangat mudah dibersihkan.",
            "Set pakaian olahraga ini kainnya ringan dan cepat menyerap keringat.",
            "Set meja belajar ini ukurannya pas dan cocok untuk kamar minimalis."
        ),
        correctAnswer = "Set bahan ajar bahasa Mandarin ini isinya praktis dan ilustrasinya kaya.",
        audioToSpeak = "这套汉语教材内容实用且插图丰富。"
    ),

    Exercise(
        id = "u118_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 土豆 切 成 两 厘米 见方 的 小 块",
        targetPinyin = "Bǎ tǔdòu qiē chéng liǎng límǐ jiànfāng de xiǎo kuài",
        targetTranslation = "Potong kentang menjadi dadu kecil berukuran dua sentimeter.",
        options = listOf(
            "Potong kentang menjadi dadu kecil berukuran dua sentimeter.",
            "Rebus jagung manis dalam air mendidih selama lima belas menit.",
            "Cuci sayuran hijau di bawah air mengalir sampai benar-benar bersih.",
            "Tambahkan sedikit garam dan lada ke dalam sup tahu hangat."
        ),
        correctAnswer = "Potong kentang menjadi dadu kecil berukuran dua sentimeter.",
        audioToSpeak = "把土豆切成两厘米见方的小块。"
    ),

    Exercise(
        id = "u118_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学校 为 新生 统一 准备 了 免费 教材",
        targetPinyin = "Xuéxiào wèi xīnshēng tǒngyī zhǔnbèi le miǎnfèi jiàocái",
        targetTranslation = "Sekolah menyiapkan bahan ajar gratis secara serentak bagi siswa baru.",
        sentenceWithBlank = "Sekolah menyiapkan ________ gratis secara serentak bagi siswa baru.",
        options = listOf("bahan ajar", "susu kedelai", "sayuran", "bensin"),
        correctAnswer = "bahan ajar",
        audioToSpeak = "学校为新生统一准备了免费教材。"
    ),

    Exercise(
        id = "u118_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Panjang buku catatan baru ini sekitar dua puluh sentimeter.",
        targetHanzi = "这 本 笔记本 长 二十 厘米",
        targetPinyin = "Zhè běn bǐjìběn cháng èrshí límǐ",
        wordChips = listOf("这:Zhè", "本:běn", "笔记本:bǐjìběn", "长:cháng", "二十:èrshí", "厘米:límǐ"),
        correctAnswer = "这,本,笔记本,长,二十,厘米",
        illustrationRes = 0,
        audioToSpeak = "这本笔记本长二十厘米。"
    ),

    Exercise(
        id = "u118_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru memilih bahan ajar terbaru untuk kelas semester ini.",
        targetHanzi = "老师 选用 了 最新 的 教材",
        targetPinyin = "Lǎoshī xuǎnyòng le zuìxīn de jiàocái",
        wordChips = listOf("老师:Lǎoshī", "选用:xuǎnyòng", "了:le", "最新:zuìxīn", "的:de", "教材:jiàocái"),
        correctAnswer = "老师,选用,了,最新,的,教材",
        audioToSpeak = "老师选用了最新的教材。"
    )
)
