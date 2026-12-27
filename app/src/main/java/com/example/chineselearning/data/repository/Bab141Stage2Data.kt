package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 141 (New HSK 5) — Stage 2: 发言, 黄金, 开发, 开幕
val bab141Stage2Part1Exercises = listOf(
    Exercise(
        id = "u141_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发言",
        targetPinyin = "fāyán",
        targetTranslation = "berbicara / menyampaikan pendapat",
        correctAnswer = "berbicara / menyampaikan pendapat",
        audioToSpeak = "发言",
        pictureOptions = listOf(
            PictureOption("u141_s2_p1_q1_o_1", "berbicara / menyampaikan pendapat", "", R.drawable.art_person_guru, true),
            PictureOption("u141_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s2_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u141_s2_p1_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u141_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄金",
        targetPinyin = "huángjīn",
        targetTranslation = "emas",
        correctAnswer = "emas",
        audioToSpeak = "黄金",
        pictureOptions = listOf(
            PictureOption("u141_s2_p1_q2_o_1", "emas", "", R.drawable.art_yuan_currency, true),
            PictureOption("u141_s2_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s2_p1_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s2_p1_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u141_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s2_p1_q3_1", "发言", "fāyán", "berbicara / berpidato"),
            MatchPairItem("u141_s2_p1_q3_2", "黄金", "huángjīn", "emas"),
            MatchPairItem("u141_s2_p1_q3_3", "会议", "huìyì", "rapat / konferensi"),
            MatchPairItem("u141_s2_p1_q3_4", "珍贵", "zhēnguì", "berharga")
        )
    ),

    Exercise(
        id = "u141_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / menyampaikan pendapat",
        sentenceWithBlank = "发言 (________)",
        targetHanzi = "发言",
        targetPinyin = "fāyán",
        correctAnswer = "fayan",
        keyboardKeys = listOf("f", "a", "y", "n", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "发言"
    ),

    Exercise(
        id = "u141_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "emas",
        sentenceWithBlank = "黄金 (________)",
        targetHanzi = "黄金",
        targetPinyin = "huángjīn",
        correctAnswer = "huangjin",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "j", "i", "e", "o", "b", "d", "l"),
        audioToSpeak = "黄金"
    ),

    Exercise(
        id = "u141_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 清洁 能源 论坛 上 专家 的 发言 赢得 了 全场 掌声",
        targetPinyin = "Zài qīngjié néngyuán lùntán shàng zhuānjiā de fāyán yíngdé le quánchǎng zhǎngshēng",
        targetTranslation = "Di forum energi bersih, pidato pakar tersebut meraih tepuk tangan meriah seluruh hadirin.",
        options = listOf(
            "Di forum energi bersih, pidato pakar tersebut meraih tepuk tangan meriah seluruh hadirin.",
            "Di pasar tradisional pagi ini, harga sayuran hijau dan tomat segar sangat terjangkau.",
            "Di taman kota sore ini, banyak warga bermain bulu tangkis bersama keluarga.",
            "Di ruang baca kampus, para mahasiswa sedang menyusun tugas akhir dengan tekun."
        ),
        correctAnswer = "Di forum energi bersih, pidato pakar tersebut meraih tepuk tangan meriah seluruh hadirin.",
        audioToSpeak = "在清洁能源论坛上专家的发言赢得了全场掌声。"
    ),

    Exercise(
        id = "u141_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "黄金 是 一 种 珍贵 的 金属 广泛 用于 工业 和 金融 领域",
        targetPinyin = "Huángjīn shì yì zhǒng zhēnguì de jīnshǔ guǎngfàn yòngyú gōngyè hé jīnróng lǐngyù",
        targetTranslation = "Emas adalah logam berharga yang digunakan secara luas di bidang industri dan keuangan.",
        options = listOf(
            "Emas adalah logam berharga yang digunakan secara luas di bidang industri dan keuangan.",
            "Teh hijau adalah minuman tradisional yang sangat digemari di berbagai negara Asia.",
            "Bambu adalah tanaman cepat tumbuh yang banyak dimanfaatkan untuk kerajinan ramah lingkungan.",
            "Kereta listrik adalah angkutan massal yang sangat efisien untuk mengurangi kemacetan kota."
        ),
        correctAnswer = "Emas adalah logam berharga yang digunakan secara luas di bidang industri dan keuangan.",
        audioToSpeak = "黄金是一种珍贵的金属广泛用于工业和金融领域。"
    ),

    Exercise(
        id = "u141_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "现在 进入 自由 讨论 环节 欢迎 各位 代表 踊跃 发言",
        targetPinyin = "Xiànzài jìnrù zìyóu tǎolùn huánjié huānyíng gèwèi dàibiǎo yǒngyuè fāyán",
        targetTranslation = "Sekarang memasuki sesi diskusi bebas, silakan para delegasi aktif menyampaikan pendapat.",
        sentenceWithBlank = "Sekarang memasuki sesi diskusi bebas, silakan para delegasi aktif ________.",
        options = listOf("menyampaikan pendapat", "mengisi daya", "mengembangkan", "mencoba"),
        correctAnswer = "menyampaikan pendapat",
        audioToSpeak = "现在进入自由讨论环节欢迎各位代表踊跃发言。"
    ),

    Exercise(
        id = "u141_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu pagi adalah masa emas terbaik untuk belajar dan membaca.",
        targetHanzi = "清晨 是 学习 记忆 的 黄金 时间",
        targetPinyin = "Qīngchén shì xuéxí jìyì de huángjīn shíjiān",
        wordChips = listOf("清晨:Qīngchén", "是:shì", "学习:xuéxí", "记忆:jìyì", "的:de", "黄金:huángjīn", "时间:shíjiān"),
        correctAnswer = "清晨,是,学习,记忆,的,黄金,时间",
        illustrationRes = 0,
        audioToSpeak = "清晨是学习记忆的黄金时间。"
    ),

    Exercise(
        id = "u141_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia telah menyiapkan naskah pidatonya untuk konferensi besok.",
        targetHanzi = "她 已经 写好 了 明天 的 发言稿",
        targetPinyin = "Tā yǐjīng xiěhǎo le míngtiān de fāyángǎo",
        wordChips = listOf("她:Tā", "已经:yǐjīng", "写好:xiěhǎo", "了:le", "明天:míngtiān", "的:de", "发言稿:fāyángǎo"),
        correctAnswer = "她,已经,写好,了,明天,的,发言稿",
        audioToSpeak = "她已经写好了明天的发言稿。"
    )
)

val bab141Stage2Part2Exercises = listOf(
    Exercise(
        id = "u141_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开发",
        targetPinyin = "kāifā",
        targetTranslation = "mengembangkan / mengeksplorasi",
        correctAnswer = "mengembangkan / mengeksplorasi",
        audioToSpeak = "开发",
        pictureOptions = listOf(
            PictureOption("u141_s2_p2_q1_o_1", "mengembangkan / mengeksplorasi", "", R.drawable.art_work_office, true),
            PictureOption("u141_s2_p2_q1_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u141_s2_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s2_p2_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u141_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开幕",
        targetPinyin = "kāimù",
        targetTranslation = "dibuka secara resmi / pembukaan",
        correctAnswer = "dibuka secara resmi / pembukaan",
        audioToSpeak = "开幕",
        pictureOptions = listOf(
            PictureOption("u141_s2_p2_q2_o_1", "dibuka secara resmi / pembukaan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u141_s2_p2_q2_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s2_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s2_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u141_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s2_p2_q3_1", "开发", "kāifā", "mengembangkan"),
            MatchPairItem("u141_s2_p2_q3_2", "开幕", "kāimù", "resmi dibuka"),
            MatchPairItem("u141_s2_p2_q3_3", "能源", "néngyuán", "energi"),
            MatchPairItem("u141_s2_p2_q3_4", "展览", "zhǎnlǎn", "pameran")
        )
    ),

    Exercise(
        id = "u141_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengembangkan / mengeksplorasi",
        sentenceWithBlank = "开发 (________)",
        targetHanzi = "开发",
        targetPinyin = "kāifā",
        correctAnswer = "kaifa",
        keyboardKeys = listOf("k", "a", "i", "f", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "开发"
    ),

    Exercise(
        id = "u141_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibuka secara resmi / pembukaan",
        sentenceWithBlank = "开幕 (________)",
        targetHanzi = "开幕",
        targetPinyin = "kāimù",
        correctAnswer = "kaimu",
        keyboardKeys = listOf("k", "a", "i", "m", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "开幕"
    ),

    Exercise(
        id = "u141_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 大力 开发 太阳能 和 风能 等 清洁 能源",
        targetPinyin = "Wǒmen yīnggāi dàlì kāifā tàiyángnéng hé fēngnéng děng qīngjié néngyuán",
        targetTranslation = "Kita harus giat mengembangkan energi bersih seperti tenaga surya dan tenaga angin.",
        options = listOf(
            "Kita harus giat mengembangkan energi bersih seperti tenaga surya dan tenaga angin.",
            "Kita harus rutin membersihkan kamar tidur setiap minggu agar udara tetap segar.",
            "Kita harus membawa payung lipat saat bepergian di musim hujan agar tidak basah.",
            "Kita harus tiba di stasiun setengah jam lebih awal sebelum kereta berangkat."
        ),
        correctAnswer = "Kita harus giat mengembangkan energi bersih seperti tenaga surya dan tenaga angin.",
        audioToSpeak = "我们应该大力开发太阳能和风能等清洁能源。"
    ),

    Exercise(
        id = "u141_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国际 绿色 科技 博览会 将于 本 周五 上午 正式 开幕",
        targetPinyin = "Guójì lǜsè kējì bólǎnhuì jiāngyú běn zhōuwǔ shàngwǔ zhèngshì kāimù",
        targetTranslation = "Pameran Teknologi Hijau Internasional akan resmi dibuka pada Jumat pagi pekan ini.",
        options = listOf(
            "Pameran Teknologi Hijau Internasional akan resmi dibuka pada Jumat pagi pekan ini.",
            "Pertandingan persahabatan basket antarkampus akan berlangsung di stadion utama besok.",
            "Kelas memasak masakan sehat untuk pemula akan diadakan di aula komunitas minggu depan.",
            "Perpustakaan keliling gratis akan berkunjung ke desa pegunungan setiap hari Rabu."
        ),
        correctAnswer = "Pameran Teknologi Hijau Internasional akan resmi dibuka pada Jumat pagi pekan ini.",
        audioToSpeak = "国际绿色科技博览会将于本周五上午正式开幕。"
    ),

    Exercise(
        id = "u141_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "研发 团队 历时 两 年 成功 开发 了 一 款 节能 新 产品",
        targetPinyin = "Yánfā tuánduì lìshí liǎng nián chénggōng kāifā le yì kuǎn jiénéng xīn chǎnpǐn",
        targetTranslation = "Tim riset selama dua tahun berhasil mengembangkan sebuah produk baru hemat energi.",
        sentenceWithBlank = "Tim riset selama dua tahun berhasil ________ sebuah produk baru hemat energi.",
        options = listOf("mengembangkan", "mengisi daya", "mengadakan", "mencoba"),
        correctAnswer = "mengembangkan",
        audioToSpeak = "研发团队历时两年成功开发了一款节能新产品。"
    ),

    Exercise(
        id = "u141_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran seni musim gugur resmi dibuka di museum kota hari ini.",
        targetHanzi = "秋季 艺术展 今天 在 博物馆 开幕",
        targetPinyin = "Qiūjì yìshùzhǎn jīntiān zài bówùguǎn kāimù",
        wordChips = listOf("秋季:Qiūjì", "艺术展:yìshùzhǎn", "今天:jīntiān", "在:zài", "博物馆:bówùguǎn", "开幕:kāimù"),
        correctAnswer = "秋季,艺术展,今天,在,博物馆,开幕",
        illustrationRes = 0,
        audioToSpeak = "秋季艺术展今天在博物馆开幕。"
    ),

    Exercise(
        id = "u141_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemanfaatan sumber daya alam harus berjalan seiring dengan pelestarian.",
        targetHanzi = "开发 自然 资源 必须 注重 环保",
        targetPinyin = "Kāifā zìrán zīyuán bìxū zhùzhòng huánbǎo",
        wordChips = listOf("开发:Kāifā", "自然:zìrán", "资源:zīyuán", "必须:bìxū", "注重:zhùzhòng", "环保:huánbǎo"),
        correctAnswer = "开发,自然,资源,必须,注重,环保",
        audioToSpeak = "开发自然资源必须注重环保。"
    )
)
