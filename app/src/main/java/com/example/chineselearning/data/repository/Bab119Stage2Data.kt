package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 119 (New HSK 5) — Stage 2: 艰苦, 口味, 粮食, 玫瑰
val bab119Stage2Part1Exercises = listOf(
    Exercise(
        id = "u119_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰苦",
        targetPinyin = "jiānkǔ",
        targetTranslation = "berat / penuh perjuangan",
        correctAnswer = "berat / penuh perjuangan",
        audioToSpeak = "艰苦",
        pictureOptions = listOf(
            PictureOption("u119_s2_p1_q1_o_1", "berat / penuh perjuangan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u119_s2_p1_q1_o_2", "piala perayaan", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u119_s2_p1_q1_o_3", "wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u119_s2_p1_q1_o_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u119_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口味",
        targetPinyin = "kǒuwèi",
        targetTranslation = "cita rasa / selera",
        correctAnswer = "cita rasa / selera",
        audioToSpeak = "口味",
        pictureOptions = listOf(
            PictureOption("u119_s2_p1_q2_o_1", "cita rasa / selera", "", R.drawable.art_body_mouth, true),
            PictureOption("u119_s2_p1_q2_o_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u119_s2_p1_q2_o_3", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u119_s2_p1_q2_o_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u119_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s2_p1_q3_1", "艰苦", "jiānkǔ", "berat / perjuangan"),
            MatchPairItem("u119_s2_p1_q3_2", "口味", "kǒuwèi", "cita rasa / selera"),
            MatchPairItem("u119_s2_p1_q3_3", "奋斗", "fèndòu", "berjuang"),
            MatchPairItem("u119_s2_p1_q3_4", "清淡", "qīngdàn", "ringan")
        )
    ),

    Exercise(
        id = "u119_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat / penuh perjuangan",
        sentenceWithBlank = "艰苦 (________)",
        targetHanzi = "艰苦",
        targetPinyin = "jiānkǔ",
        correctAnswer = "jianku",
        keyboardKeys = listOf("j", "i", "a", "n", "k", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "艰苦"
    ),

    Exercise(
        id = "u119_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cita rasa / selera",
        sentenceWithBlank = "口味 (________)",
        targetHanzi = "口味",
        targetPinyin = "kǒuwèi",
        correctAnswer = "kouwei",
        keyboardKeys = listOf("k", "o", "u", "w", "e", "i", "a", "b", "d", "g", "h", "j"),
        audioToSpeak = "口味"
    ),

    Exercise(
        id = "u119_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 多年 艰苦 奋斗 他 终于 创办 了 自己 的 餐厅",
        targetPinyin = "Jīngguò duōnián jiānkǔ fèndòu tā zhōngyú chuàngbàn le zìjǐ de cāntīng",
        targetTranslation = "Setelah bertahun-tahun berjuang keras, ia akhirnya mendirikan restorannya sendiri.",
        options = listOf(
            "Setelah bertahun-tahun berjuang keras, ia akhirnya mendirikan restorannya sendiri.",
            "Setelah beberapa bulan berlatih rutin, ia akhirnya menjuarai lomba lari kota.",
            "Setelah menempuh perjalanan panjang, ia akhirnya tiba di rumah orang tuanya.",
            "Setelah membaca banyak referensi, ia akhirnya menyelesaikan makalah penelitiannya."
        ),
        correctAnswer = "Setelah bertahun-tahun berjuang keras, ia akhirnya mendirikan restorannya sendiri.",
        audioToSpeak = "经过多年艰苦奋斗他终于创办了自己的餐厅。"
    ),

    Exercise(
        id = "u119_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同 地区 的 居民 在 饮食 口味 上 各 有 特色",
        targetPinyin = "Bùtóng dìqū de jūmín zài yǐnshí kǒuwèi shang gè yǒu tèsè",
        targetTranslation = "Penduduk dari berbagai daerah memiliki ciri khas masing-masing dalam cita rasa makanan.",
        options = listOf(
            "Penduduk dari berbagai daerah memiliki ciri khas masing-masing dalam cita rasa makanan.",
            "Pelajar dari berbagai negara saling bertukar pengalaman budaya di kampus.",
            "Perusahaan dari berbagai sektor menerapkan teknologi hijau di kantor.",
            "Seniman dari berbagai kota menampilkan karya lukis terbaru di galeri."
        ),
        correctAnswer = "Penduduk dari berbagai daerah memiliki ciri khas masing-masing dalam cita rasa makanan.",
        audioToSpeak = "不同地区的居民在饮食口味上各有特色。"
    ),

    Exercise(
        id = "u119_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 年纪 大 了 平时 口味 偏 清淡",
        targetPinyin = "Yéye niánjì dà le píngshí kǒuwèi piān qīngdàn",
        targetTranslation = "Kakek sudah lanjut usia, sehari-hari seleranya cenderung ringan tidak terlalu berbumbu.",
        sentenceWithBlank = "Kakek sudah lanjut usia, sehari-hari ________ cenderung ringan tidak terlalu berbumbu.",
        options = listOf("seleranya", "kantornya", "bukunya", "jaketnya"),
        correctAnswer = "seleranya",
        audioToSpeak = "爷爷年纪大了平时口味偏清淡。"
    ),

    Exercise(
        id = "u119_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun kondisinya berat, tim relawan tetap semangat membantu warga.",
        targetHanzi = "虽然 条件 艰苦 但 大家 很 乐观",
        targetPinyin = "Suīrán tiáojiàn jiānkǔ dàn dàjiā hěn lèguān",
        wordChips = listOf("虽然:Suīrán", "条件:tiáojiàn", "艰苦:jiānkǔ", "但:dàn", "大家:dàjiā", "很:hěn", "乐观:lèguān"),
        correctAnswer = "虽然,条件,艰苦,但,大家,很,乐观",
        illustrationRes = 0,
        audioToSpeak = "虽然条件艰苦但大家很乐观。"
    ),

    Exercise(
        id = "u119_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cita rasa masakan rumahan ibu selalu membuat saya rindu pulang.",
        targetHanzi = "妈妈 做 的 菜 最 合 我 口味",
        targetPinyin = "Māma zuò de cài zuì hé wǒ kǒuwèi",
        wordChips = listOf("妈妈:Māma", "做:zuò", "的:de", "菜:cài", "最:zuì", "合:hé", "我:wǒ", "口味:kǒuwèi"),
        correctAnswer = "妈妈,做,的,菜,最,合,我,口味",
        audioToSpeak = "妈妈做的菜最合我口味。"
    )
)

val bab119Stage2Part2Exercises = listOf(
    Exercise(
        id = "u119_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粮食",
        targetPinyin = "liángshi",
        targetTranslation = "bahan pangan",
        correctAnswer = "bahan pangan",
        audioToSpeak = "粮食",
        pictureOptions = listOf(
            PictureOption("u119_s2_p2_q1_o_1", "bahan pangan", "", R.drawable.art_food_rice, true),
            PictureOption("u119_s2_p2_q1_o_2", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u119_s2_p2_q1_o_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u119_s2_p2_q1_o_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u119_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玫瑰",
        targetPinyin = "méigui",
        targetTranslation = "bunga mawar",
        correctAnswer = "bunga mawar",
        audioToSpeak = "玫瑰",
        pictureOptions = listOf(
            PictureOption("u119_s2_p2_q2_o_1", "bunga mawar", "", R.drawable.art_nature_flower, true),
            PictureOption("u119_s2_p2_q2_o_2", "burung kecil", "", R.drawable.art_nature_bird, false),
            PictureOption("u119_s2_p2_q2_o_3", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u119_s2_p2_q2_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u119_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s2_p2_q3_1", "粮食", "liángshi", "bahan pangan"),
            MatchPairItem("u119_s2_p2_q3_2", "玫瑰", "méigui", "bunga mawar"),
            MatchPairItem("u119_s2_p2_q3_3", "珍惜", "zhēnxī", "menghargai"),
            MatchPairItem("u119_s2_p2_q3_4", "芬芳", "fēnfāng", "harum semerbak")
        )
    ),

    Exercise(
        id = "u119_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan pangan",
        sentenceWithBlank = "粮食 (________)",
        targetHanzi = "粮食",
        targetPinyin = "liángshi",
        correctAnswer = "liangshi",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "s", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "粮食"
    ),

    Exercise(
        id = "u119_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga mawar",
        sentenceWithBlank = "玫瑰 (________)",
        targetHanzi = "玫瑰",
        targetPinyin = "méigui",
        correctAnswer = "meigui",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "玫瑰"
    ),

    Exercise(
        id = "u119_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 从小 就 应该 养成 珍惜 粮食 不 浪费 的 好习惯",
        targetPinyin = "Wǒmen cóngxiǎo jiù yīnggāi yǎngchéng zhēnxī liángshi bù làngfèi de hǎoxíguàn",
        targetTranslation = "Sejak kecil kita harus membiasakan diri menghargai bahan pangan dan tidak membuang makanan.",
        options = listOf(
            "Sejak kecil kita harus membiasakan diri menghargai bahan pangan dan tidak membuang makanan.",
            "Sejak dini kita harus membiasakan diri membaca buku sebelum tidur malam.",
            "Sejak sekolah dasar kita harus membiasakan diri menjaga kebersihan lingkungan kelas.",
            "Sejak awal semester kita harus menyusun jadwal belajar mingguan dengan disiplin."
        ),
        correctAnswer = "Sejak kecil kita harus membiasakan diri menghargai bahan pangan dan tidak membuang makanan.",
        audioToSpeak = "我们从小就应该养成珍惜粮食不浪费的好习惯。"
    ),

    Exercise(
        id = "u119_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚宴 餐桌 中央 摆放 着 一 束 鲜艳 的 红 玫瑰",
        targetPinyin = "Wǎnyàn cānzhuō zhōngyāng bǎifàng zhe yí shù xiānyàn de hóng méigui",
        targetTranslation = "Di tengah meja jamuan makan malam terpasang seikat bunga mawar merah yang segar.",
        options = listOf(
            "Di tengah meja jamuan makan malam terpasang seikat bunga mawar merah yang segar.",
            "Di sudut ruang pertemuan terpasang layar besar untuk menampilkan presentasi.",
            "Di samping jendela kamar tidur tersusun rapi koleksi novel sastra klasik.",
            "Di depan gerbang taman kota terpasang papan petunjuk arah wisata."
        ),
        correctAnswer = "Di tengah meja jamuan makan malam terpasang seikat bunga mawar merah yang segar.",
        audioToSpeak = "晚宴餐桌中央摆放着一束鲜艳的红玫瑰。"
    ),

    Exercise(
        id = "u119_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今年 风调雨顺 各地 的 粮食 都 迎来 了 大丰收",
        targetPinyin = "Jīnnián fēngtiáoyǔshùn gèdì de liángshi dōu yínglái le dàfēngshōu",
        targetTranslation = "Tahun ini cuaca bersahabat, hasil bahan pangan di berbagai daerah panen raya.",
        sentenceWithBlank = "Tahun ini cuaca bersahabat, hasil ________ di berbagai daerah panen raya.",
        options = listOf("bahan pangan", "kantor pos", "setelan jas", "sepatu"),
        correctAnswer = "bahan pangan",
        audioToSpeak = "今年风调雨顺各地的粮食都迎来了大丰收。"
    ),

    Exercise(
        id = "u119_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teh kelopak mawar ini memiliki aroma harum yang sangat lembut.",
        targetHanzi = "这 杯 玫瑰 花茶 非常 清香",
        targetPinyin = "Zhè bēi méigui huāchá fēicháng qīngxiāng",
        wordChips = listOf("这:Zhè", "杯:bēi", "玫瑰:méigui", "花茶:huāchá", "非常:fēicháng", "清香:qīngxiāng"),
        correctAnswer = "这,杯,玫瑰,花茶,非常,清香",
        illustrationRes = 0,
        audioToSpeak = "这杯玫瑰花茶非常清香。"
    ),

    Exercise(
        id = "u119_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang perlu menghemat dan menghargai setiap butir bahan pangan.",
        targetHanzi = "每个 人 都 应 节约 粮食",
        targetPinyin = "Měigè rén dōu yīng jiéyuē liángshi",
        wordChips = listOf("每个:Měigè", "人:rén", "都:dōu", "应:yīng", "节约:jiéyuē", "粮食:liángshi"),
        correctAnswer = "每个,人,都,应,节约,粮食",
        audioToSpeak = "每个人都应节约粮食。"
    )
)
