package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 142 (New HSK 5) — Stage 4: 青, 确保, 收集, 性质
val bab142Stage4Part1Exercises = listOf(
    Exercise(
        id = "u142_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "青",
        targetPinyin = "qīng",
        targetTranslation = "hijau / biru kehijauan / muda",
        correctAnswer = "hijau / biru kehijauan / muda",
        audioToSpeak = "青",
        pictureOptions = listOf(
            PictureOption("u142_s4_p1_q1_o_1", "hijau / biru kehijauan / muda", "", R.drawable.art_nature_flower, true),
            PictureOption("u142_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s4_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s4_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u142_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确保",
        targetPinyin = "quèbǎo",
        targetTranslation = "memastikan / menjamin",
        correctAnswer = "memastikan / menjamin",
        audioToSpeak = "确保",
        pictureOptions = listOf(
            PictureOption("u142_s4_p1_q2_o_1", "memastikan / menjamin", "", R.drawable.art_work_clipboard, true),
            PictureOption("u142_s4_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s4_p1_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u142_s4_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u142_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s4_p1_q3_1", "青", "qīng", "hijau / muda"),
            MatchPairItem("u142_s4_p1_q3_2", "确保", "quèbǎo", "memastikan"),
            MatchPairItem("u142_s4_p1_q3_3", "青草", "qīngcǎo", "rumput hijau"),
            MatchPairItem("u142_s4_p1_q3_4", "安全", "ānquán", "keamanan")
        )
    ),

    Exercise(
        id = "u142_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hijau / biru kehijauan / muda",
        sentenceWithBlank = "青 (________)",
        targetHanzi = "青",
        targetPinyin = "qīng",
        correctAnswer = "qing",
        keyboardKeys = listOf("q", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "青"
    ),

    Exercise(
        id = "u142_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memastikan / menjamin",
        sentenceWithBlank = "确保 (________)",
        targetHanzi = "确保",
        targetPinyin = "quèbǎo",
        correctAnswer = "quebao",
        keyboardKeys = listOf("q", "u", "e", "b", "a", "o", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "确保"
    ),

    Exercise(
        id = "u142_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春雨 过后 山坡 上 的 青 草 长得 格外 鲜嫩 茂密",
        targetPinyin = "Chūnyǔ guòhòu shānpō shàng de qīng cǎo zhǎngde géwài xiānnèn màomì",
        targetTranslation = "Setelah hujan musim semi, rumput hijau di lereng bukit tumbuh sangat segar dan lebat.",
        options = listOf(
            "Setelah hujan musim semi, rumput hijau di lereng bukit tumbuh sangat segar dan lebat.",
            "Setelah jam kerja usai, banyak karyawan berolahraga ringan di pusat kebugaran kantor.",
            "Setelah liburan selesai, para pelajar kembali ke sekolah dengan semangat belajar baru.",
            "Setelah makan malam bersama, keluarga kami berbincang santai di ruang tamu yang hangat."
        ),
        correctAnswer = "Setelah hujan musim semi, rumput hijau di lereng bukit tumbuh sangat segar dan lebat.",
        audioToSpeak = "春雨过后山坡上的青草长得格外鲜嫩茂密。"
    ),

    Exercise(
        id = "u142_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "环保 部门 定期 检测 水质 以 确保 居民 饮水 安全",
        targetPinyin = "Huánbǎo bùmén dìngqī jiǎncè shuǐzhì yǐ quèbǎo jūmín yǐnshuǐ ānquán",
        targetTranslation = "Dinas lingkungan secara rutin menguji kualitas air untuk memastikan keamanan air minum warga.",
        options = listOf(
            "Dinas lingkungan secara rutin menguji kualitas air untuk memastikan keamanan air minum warga.",
            "Toko roti lokal setiap pagi memanggang roti gandum segar untuk pelanggan sekitar.",
            "Museum sejarah daerah membuka pameran keramik kuno gratis sepanjang bulan ini.",
            "Sekolah menengah kota mengadakan lomba kebersihan kelas setiap akhir semester."
        ),
        correctAnswer = "Dinas lingkungan secara rutin menguji kualitas air untuk memastikan keamanan air minum warga.",
        audioToSpeak = "环保部门定期检测水质以确保居民饮水安全。"
    ),

    Exercise(
        id = "u142_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出发 露营 前 请 再 检查 一遍 装备 确保 没有 遗漏",
        targetPinyin = "Chūfā lùyíng qián qǐng zài jiǎnchá yíbiàn zhuāngbèi quèbǎo méiyǒu yílòu",
        targetTranslation = "Sebelum berangkat berkemah, harap periksa sekali lagi perlengkapan untuk memastikan tidak ada yang tertinggal.",
        sentenceWithBlank = "Sebelum berangkat berkemah, harap periksa sekali lagi perlengkapan untuk ________ tidak ada yang tertinggal.",
        options = listOf("memastikan", "mengumpulkan", "menabrak", "ragu-ragu"),
        correctAnswer = "memastikan",
        audioToSpeak = "出发露营前请再检查一遍装备确保没有遗漏。"
    ),

    Exercise(
        id = "u142_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan gunung hijau dan air jernih di desa ini sangat indah.",
        targetHanzi = "这里 青山 绿水 风景 如画",
        targetPinyin = "Zhèlǐ qīngshān lǜshuǐ fēngjǐng rúhuà",
        wordChips = listOf("这里:Zhèlǐ", "青山:qīngshān", "绿水:lǜshuǐ", "风景:fēngjǐng", "如画:rúhuà"),
        correctAnswer = "这里,青山,绿水,风景,如画",
        illustrationRes = 0,
        audioToSpeak = "这里青山绿水风景如画。"
    ),

    Exercise(
        id = "u142_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memastikan seluruh sampah dibawa turun kembali dari gunung.",
        targetHanzi = "要 确保 把 所有 垃圾 带 下山",
        targetPinyin = "Yào quèbǎo bǎ suǒyǒu lājī dài xiàshān",
        wordChips = listOf("要:Yào", "确保:quèbǎo", "把:bǎ", "所有:suǒyǒu", "垃圾:lājī", "带:dài", "下山:xiàshān"),
        correctAnswer = "要,确保,把,所有,垃圾,带,下山",
        audioToSpeak = "要确保把所有垃圾带下山。"
    )
)

val bab142Stage4Part2Exercises = listOf(
    Exercise(
        id = "u142_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收集",
        targetPinyin = "shōují",
        targetTranslation = "mengumpulkan",
        correctAnswer = "mengumpulkan",
        audioToSpeak = "收集",
        pictureOptions = listOf(
            PictureOption("u142_s4_p2_q1_o_1", "mengumpulkan", "", R.drawable.art_cloth_bag, true),
            PictureOption("u142_s4_p2_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u142_s4_p2_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s4_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u142_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性质",
        targetPinyin = "xìngzhì",
        targetTranslation = "sifat / karakter / jenis",
        correctAnswer = "sifat / karakter / jenis",
        audioToSpeak = "性质",
        pictureOptions = listOf(
            PictureOption("u142_s4_p2_q2_o_1", "sifat / karakter / jenis", "", R.drawable.art_edu_notebook, true),
            PictureOption("u142_s4_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s4_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u142_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s4_p2_q3_1", "收集", "shōují", "mengumpulkan"),
            MatchPairItem("u142_s4_p2_q3_2", "性质", "xìngzhì", "sifat / karakter"),
            MatchPairItem("u142_s4_p2_q3_3", "雨水", "yǔshuǐ", "air hujan"),
            MatchPairItem("u142_s4_p2_q3_4", "工作", "gōngzuò", "pekerjaan")
        )
    ),

    Exercise(
        id = "u142_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumpulkan",
        sentenceWithBlank = "收集 (________)",
        targetHanzi = "收集",
        targetPinyin = "shōují",
        correctAnswer = "shouji",
        keyboardKeys = listOf("s", "h", "o", "u", "j", "i", "a", "e", "b", "d", "g", "l"),
        audioToSpeak = "收集"
    ),

    Exercise(
        id = "u142_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sifat / karakter / jenis",
        sentenceWithBlank = "性质 (________)",
        targetHanzi = "性质",
        targetPinyin = "xìngzhì",
        correctAnswer = "xingzhi",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "性质"
    ),

    Exercise(
        id = "u142_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 环保 学校 专门 收集 屋顶 雨水 用来 浇灌 校园 花草",
        targetPinyin = "Zhè zuò huánbǎo xuéxiào zhuānmén shōují wūdǐng yǔshuǐ yònglái jiāoguàn xiàoyuán huācǎo",
        targetTranslation = "Sekolah ramah lingkungan ini khusus mengumpulkan air hujan atap untuk menyiram tanaman sekolah.",
        options = listOf(
            "Sekolah ramah lingkungan ini khusus mengumpulkan air hujan atap untuk menyiram tanaman sekolah.",
            "Pasar tradisional pagi ini ramai dikunjungi warga yang membeli sayuran dan buah segar.",
            "Perpustakaan universitas ini menyediakan komputer gratis untuk mencari referensi ilmiah.",
            "Stasiun kereta cepat ini terhubung langsung dengan jalur bus listrik menuju pusat kota."
        ),
        correctAnswer = "Sekolah ramah lingkungan ini khusus mengumpulkan air hujan atap untuk menyiram tanaman sekolah.",
        audioToSpeak = "这座环保学校专门收集屋顶雨水用来浇灌校园花草。"
    ),

    Exercise(
        id = "u142_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 这 两 项 环保 活动 形式 不同 但 它们 的 公益 性质 相同",
        targetPinyin = "Suīrán zhè liǎng xiàng huánbǎo huódòng xíngshì bùtóng dàn tāmen de gōngyì xìngzhì xiāngtóng",
        targetTranslation = "Meskipun bentuk kedua kegiatan lingkungan ini berbeda, sifat sosialnya tetap sama.",
        options = listOf(
            "Meskipun bentuk kedua kegiatan lingkungan ini berbeda, sifat sosialnya tetap sama.",
            "Meskipun cuaca hari ini agak mendung, suhu udara di luar terasa sangat sejuk.",
            "Meskipun jarak ke taman cukup dekat, kami tetap berjalan santai sambil berbincang.",
            "Meskipun resep masakan ini sederhana, rasanya sangat gurih dan disukai keluarga."
        ),
        correctAnswer = "Meskipun bentuk kedua kegiatan lingkungan ini berbeda, sifat sosialnya tetap sama.",
        audioToSpeak = "虽然这两项环保活动形式不同但它们的公益性质相同。"
    ),

    Exercise(
        id = "u142_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "科研 人员 在 森林 里 收集 了 大量 珍贵 的 土壤 样本",
        targetPinyin = "Kēyán rényuán zài sēnlín lǐ shōují le dàliàng zhēnguì de tǔrǎng yàngběn",
        targetTranslation = "Para peneliti mengumpulkan banyak sampel tanah berharga di dalam hutan.",
        sentenceWithBlank = "Para peneliti ________ banyak sampel tanah berharga di dalam hutan.",
        options = listOf("mengumpulkan", "menabrak", "ragu-ragu", "kembali"),
        correctAnswer = "mengumpulkan",
        audioToSpeak = "科研人员在森林里收集了大量珍贵的土壤样本。"
    ),

    Exercise(
        id = "u142_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka mengumpulkan daun gugur yang indah untuk pembatas buku.",
        targetHanzi = "我 喜欢 收集 漂亮 的 落叶 做 书签",
        targetPinyin = "Wǒ xǐhuan shōují piàoliang de luòyè zuò shūqiān",
        wordChips = listOf("我:Wǒ", "喜欢:xǐhuan", "收集:shōují", "漂亮:piàoliang", "的:de", "落叶:luòyè", "做:zuò", "书签:shūqiān"),
        correctAnswer = "我,喜欢,收集,漂亮,的,落叶,做,书签",
        illustrationRes = 0,
        audioToSpeak = "我喜欢收集漂亮的落叶做书签。"
    ),

    Exercise(
        id = "u142_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua masalah ini memiliki sifat yang sama sekali berbeda.",
        targetHanzi = "这 两 件 事 的 性质 完全 不同",
        targetPinyin = "Zhè liǎng jiàn shì de xìngzhì wánquán bùtóng",
        wordChips = listOf("这:Zhè", "两:liǎng", "件:jiàn", "事:shì", "的:de", "性质:xìngzhì", "完全:wánquán", "不同:bùtóng"),
        correctAnswer = "这,两,件,事,的,性质,完全,不同",
        audioToSpeak = "这两件事的性质完全不同。"
    )
)
