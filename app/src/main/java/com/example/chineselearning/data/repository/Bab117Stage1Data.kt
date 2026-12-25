package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 117 (New HSK 5) — Stage 1: 被子, 采用, 床单, 电器
val bab117Stage1Part1Exercises = listOf(
    Exercise(
        id = "u117_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被子",
        targetPinyin = "bèizi",
        targetTranslation = "selimut",
        correctAnswer = "selimut",
        audioToSpeak = "被子",
        pictureOptions = listOf(
            PictureOption("u117_s1_p1_q1_o_1", "selimut", "", R.drawable.art_action_sleep, true),
            PictureOption("u117_s1_p1_q1_o_2", "meja kayu", "", R.drawable.art_fam_table, false),
            PictureOption("u117_s1_p1_q1_o_3", "tas punggung", "", R.drawable.art_cloth_bag, false),
            PictureOption("u117_s1_p1_q1_o_4", "payung hujan", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u117_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采用",
        targetPinyin = "cǎiyòng",
        targetTranslation = "menerapkan / memakai",
        correctAnswer = "menerapkan / memakai",
        audioToSpeak = "采用",
        pictureOptions = listOf(
            PictureOption("u117_s1_p1_q2_o_1", "menerapkan / memakai", "", R.drawable.art_work_clipboard, true),
            PictureOption("u117_s1_p1_q2_o_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u117_s1_p1_q2_o_3", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u117_s1_p1_q2_o_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u117_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s1_p1_q3_1", "被子", "bèizi", "selimut"),
            MatchPairItem("u117_s1_p1_q3_2", "采用", "cǎiyòng", "menerapkan"),
            MatchPairItem("u117_s1_p1_q3_3", "棉被", "miánbèi", "selimut katun"),
            MatchPairItem("u117_s1_p1_q3_4", "方案", "fāng'àn", "rencana / skema")
        )
    ),

    Exercise(
        id = "u117_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selimut",
        sentenceWithBlank = "被子 (________)",
        targetHanzi = "被子",
        targetPinyin = "bèizi",
        correctAnswer = "beizi",
        keyboardKeys = listOf("b", "e", "i", "z", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "被子"
    ),

    Exercise(
        id = "u117_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan / memakai",
        sentenceWithBlank = "采用 (________)",
        targetHanzi = "采用",
        targetPinyin = "cǎiyòng",
        correctAnswer = "caiyong",
        keyboardKeys = listOf("c", "a", "i", "y", "o", "n", "g", "e", "u", "b", "d", "h"),
        audioToSpeak = "采用"
    ),

    Exercise(
        id = "u117_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 变 冷 了 晚上 要 盖 厚 被子",
        targetPinyin = "Tiānqì biàn lěng le wǎnshang yào gài hòu bèizi",
        targetTranslation = "Cuaca mulai dingin, malam hari harus memakai selimut tebal.",
        options = listOf(
            "Cuaca mulai dingin, malam hari harus memakai selimut tebal.",
            "Cuaca cerah sekali, pagi hari sangat cocok menjemur pakaian.",
            "Angin bertiup kencang, segera tutup semua jendela ruang tamu.",
            "Hujan baru saja reda, udara di luar terasa sangat segar."
        ),
        correctAnswer = "Cuaca mulai dingin, malam hari harus memakai selimut tebal.",
        audioToSpeak = "天气变冷了晚上要盖厚被子。"
    ),

    Exercise(
        id = "u117_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 新 家具 采用 了 天然 环保 木材",
        targetPinyin = "Zhè kuǎn xīn jiājù cǎiyòng le tiānrán huánbǎo mùcái",
        targetTranslation = "Perabotan baru ini menggunakan kayu alami yang ramah lingkungan.",
        options = listOf(
            "Perabotan baru ini menggunakan kayu alami yang ramah lingkungan.",
            "Gedung perkantoran ini memiliki taman hijau di lantai paling atas.",
            "Toko buku ini menyediakan ruang baca tenang bagi semua pengunjung.",
            "Kafe kecil ini menyajikan kopi panggang segar setiap akhir pekan."
        ),
        correctAnswer = "Perabotan baru ini menggunakan kayu alami yang ramah lingkungan.",
        audioToSpeak = "这款新家具采用了天然环保木材。"
    ),

    Exercise(
        id = "u117_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早上 起床 后 我 习惯 把 被子 叠 整齐",
        targetPinyin = "Zǎoshang qǐchuáng hòu wǒ xíguàn bǎ bèizi dié zhěngqí",
        targetTranslation = "Setelah bangun pagi, saya terbiasa melipat selimut dengan rapi.",
        sentenceWithBlank = "Setelah bangun pagi, saya terbiasa melipat ________ dengan rapi.",
        options = listOf("selimut", "panci", "lampu", "baskom"),
        correctAnswer = "selimut",
        audioToSpeak = "早上起床后我习惯把被子叠整齐。"
    ),

    Exercise(
        id = "u117_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami memutuskan menerapkan metode kerja yang lebih efisien.",
        targetHanzi = "我们 决定 采用 这 个 新 方法",
        targetPinyin = "Wǒmen juédìng cǎiyòng zhè gè xīn fāngfǎ",
        wordChips = listOf("我们:Wǒmen", "决定:juédìng", "采用:cǎiyòng", "这:zhè", "个:gè", "新:xīn", "方法:fāngfǎ"),
        correctAnswer = "我们,决定,采用,这,个,新,方法",
        illustrationRes = 0,
        audioToSpeak = "我们决定采用这个新方法。"
    ),

    Exercise(
        id = "u117_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu menjemur selimut di bawah sinar matahari pagi yang hangat.",
        targetHanzi = "妈妈 在 阳台 晒 被子",
        targetPinyin = "Māma zài yángtái shài bèizi",
        wordChips = listOf("妈妈:Māma", "在:zài", "阳台:yángtái", "晒:shài", "被子:bèizi"),
        correctAnswer = "妈妈,在,阳台,晒,被子",
        audioToSpeak = "妈妈在阳台晒被子。"
    )
)

val bab117Stage1Part2Exercises = listOf(
    Exercise(
        id = "u117_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "床单",
        targetPinyin = "chuángdān",
        targetTranslation = "seprai",
        correctAnswer = "seprai",
        audioToSpeak = "床单",
        pictureOptions = listOf(
            PictureOption("u117_s1_p2_q1_o_1", "seprai", "", R.drawable.art_fam_room, true),
            PictureOption("u117_s1_p2_q1_o_2", "kursi santai", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s1_p2_q1_o_3", "sepatu lari", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u117_s1_p2_q1_o_4", "cangkir teh", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u117_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电器",
        targetPinyin = "diànqì",
        targetTranslation = "peralatan listrik",
        correctAnswer = "peralatan listrik",
        audioToSpeak = "电器",
        pictureOptions = listOf(
            PictureOption("u117_s1_p2_q2_o_1", "peralatan listrik", "", R.drawable.art_digi_internet, true),
            PictureOption("u117_s1_p2_q2_o_2", "bunga segar", "", R.drawable.art_nature_flower, false),
            PictureOption("u117_s1_p2_q2_o_3", "roti tawar", "", R.drawable.art_food_bread, false),
            PictureOption("u117_s1_p2_q2_o_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),

    Exercise(
        id = "u117_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s1_p2_q3_1", "床单", "chuángdān", "seprai"),
            MatchPairItem("u117_s1_p2_q3_2", "电器", "diànqì", "peralatan listrik"),
            MatchPairItem("u117_s1_p2_q3_3", "清洗", "qīngxǐ", "mencuci bersih"),
            MatchPairItem("u117_s1_p2_q3_4", "节能", "jiénéng", "hemat energi")
        )
    ),

    Exercise(
        id = "u117_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seprai",
        sentenceWithBlank = "床单 (________)",
        targetHanzi = "床单",
        targetPinyin = "chuángdān",
        correctAnswer = "chuangdan",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "d", "e", "i", "o", "b", "j"),
        audioToSpeak = "床单"
    ),

    Exercise(
        id = "u117_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peralatan listrik",
        sentenceWithBlank = "电器 (________)",
        targetHanzi = "电器",
        targetPinyin = "diànqì",
        correctAnswer = "dianqi",
        keyboardKeys = listOf("d", "i", "a", "n", "q", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "电器"
    ),

    Exercise(
        id = "u117_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酒店 每天 都 会 更换 干净 的 白色 床单",
        targetPinyin = "Jiǔdiàn měitiān dōu huì gēnghuàn gānjìng de báisè chuángdān",
        targetTranslation = "Hotel setiap hari mengganti seprai putih yang bersih.",
        options = listOf(
            "Hotel setiap hari mengganti seprai putih yang bersih.",
            "Restoran setiap pagi menyiapkan menu sarapan hangat bagi tamu.",
            "Perpustakaan setiap bulan menambah koleksi novel populer terbaru.",
            "Sekolah setiap pekan mengadakan kegiatan kebersihan kelas bersama."
        ),
        correctAnswer = "Hotel setiap hari mengganti seprai putih yang bersih.",
        audioToSpeak = "酒店每天都会更换干净的白色床单。"
    ),

    Exercise(
        id = "u117_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 前 请 务必 关闭 家里 所有 的 电器",
        targetPinyin = "Chūmén qián qǐng wùbì guānbì jiālǐ suǒyǒu de diànqì",
        targetTranslation = "Sebelum keluar rumah, harap pastikan mematikan semua peralatan listrik.",
        options = listOf(
            "Sebelum keluar rumah, harap pastikan mematikan semua peralatan listrik.",
            "Sebelum tidur malam, harap pastikan mengunci rapat pintu pagar depan.",
            "Sebelum berangkat kerja, harap periksa kembali jadwal rapat harian.",
            "Sebelum mulai memasak, harap cuci bersih seluruh sayuran segar."
        ),
        correctAnswer = "Sebelum keluar rumah, harap pastikan mematikan semua peralatan listrik.",
        audioToSpeak = "出门前请务必关闭家里所有的电器。"
    ),

    Exercise(
        id = "u117_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 刚 换 上 了 一 套 新 洗 好 的 床单",
        targetPinyin = "Māma gāng huàn shang le yí tào xīn xǐ hǎo de chuángdān",
        targetTranslation = "Ibu baru saja memasang seperangkat seprai yang baru dicuci bersih.",
        sentenceWithBlank = "Ibu baru saja memasang seperangkat ________ yang baru dicuci bersih.",
        options = listOf("seprai", "lemari", "wajan", "lampu"),
        correctAnswer = "seprai",
        audioToSpeak = "妈妈刚换上了一套新洗好的床单。"
    ),

    Exercise(
        id = "u117_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peralatan listrik hemat energi membantu mengurangi tagihan bulanan.",
        targetHanzi = "节能 电器 非常 环保 实用",
        targetPinyin = "Jiénéng diànqì fēicháng huánbǎo shíyòng",
        wordChips = listOf("节能:Jiénéng", "电器:diànqì", "非常:fēicháng", "环保:huánbǎo", "实用:shíyòng"),
        correctAnswer = "节能,电器,非常,环保,实用",
        illustrationRes = 0,
        audioToSpeak = "节能电器非常环保实用。"
    ),

    Exercise(
        id = "u117_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seprai biru muda ini terasa sangat lembut dan nyaman.",
        targetHanzi = "这 条 浅蓝色 床单 很 柔软",
        targetPinyin = "Zhè tiáo qiǎnlánsè chuángdān hěn róuruǎn",
        wordChips = listOf("这:Zhè", "条:tiáo", "浅蓝色:qiǎnlánsè", "床单:chuángdān", "很:hěn", "柔软:róuruǎn"),
        correctAnswer = "这,条,浅蓝色,床单,很,柔软",
        audioToSpeak = "这条浅蓝色床单很柔软。"
    )
)
