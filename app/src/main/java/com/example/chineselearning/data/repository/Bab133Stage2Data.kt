package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 133 (New HSK 5) — Stage 2: 急忙, 急需, 急诊, 甲
val bab133Stage2Part1Exercises = listOf(
    Exercise(
        id = "u133_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急忙",
        targetPinyin = "jímáng",
        targetTranslation = "tergesa-gesa / buru-buru",
        correctAnswer = "tergesa-gesa / buru-buru",
        audioToSpeak = "急忙",
        pictureOptions = listOf(
            PictureOption("u133_s2_p1_q1_o_1", "tergesa-gesa / buru-buru", "", R.drawable.art_sport_running, true),
            PictureOption("u133_s2_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u133_s2_p1_q1_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u133_s2_p1_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u133_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急需",
        targetPinyin = "jíxū",
        targetTranslation = "sangat membutuhkan segera",
        correctAnswer = "sangat membutuhkan segera",
        audioToSpeak = "急需",
        pictureOptions = listOf(
            PictureOption("u133_s2_p1_q2_o_1", "sangat membutuhkan segera", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u133_s2_p1_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s2_p1_q2_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s2_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u133_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s2_p1_q3_1", "急忙", "jímáng", "buru-buru"),
            MatchPairItem("u133_s2_p1_q3_2", "急需", "jíxū", "sangat butuh"),
            MatchPairItem("u133_s2_p1_q3_3", "帮助", "bāngzhù", "bantuan"),
            MatchPairItem("u133_s2_p1_q3_4", "赶快", "gǎnkuài", "segera")
        )
    ),

    Exercise(
        id = "u133_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tergesa-gesa / buru-buru",
        sentenceWithBlank = "急忙 (________)",
        targetHanzi = "急忙",
        targetPinyin = "jímáng",
        correctAnswer = "jimang",
        keyboardKeys = listOf("j", "i", "m", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "急忙"
    ),

    Exercise(
        id = "u133_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat membutuhkan segera",
        sentenceWithBlank = "急需 (________)",
        targetHanzi = "急需",
        targetPinyin = "jíxū",
        correctAnswer = "jixu",
        keyboardKeys = listOf("j", "i", "x", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "急需"
    ),

    Exercise(
        id = "u133_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 孩子 哭声 妈妈 急忙 放下 手里 的 活 跑 过去",
        targetPinyin = "Tīngdào háizi kūshēng māma jímáng fàngxià shǒulǐ de huó pǎo guòqù",
        targetTranslation = "Mendengar tangisan anak, ibu buru-buru meletakkan pekerjaannya dan berlari menghampiri.",
        options = listOf(
            "Mendengar tangisan anak, ibu buru-buru meletakkan pekerjaannya dan berlari menghampiri.",
            "Mendengar lagu favoritnya diputar, adik ikut bernyanyi pelan sambil menggambar.",
            "Mendengar kabar kelulusan itu, seluruh keluarga bersorak gembira di ruang tamu.",
            "Mendengar suara hujan di luar jendela, ayah langsung menyeduh teh hangat."
        ),
        correctAnswer = "Mendengar tangisan anak, ibu buru-buru meletakkan pekerjaannya dan berlari menghampiri.",
        audioToSpeak = "听到孩子哭声妈妈急忙放下手里的活跑过去。"
    ),

    Exercise(
        id = "u133_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "灾区 群众 目前 急需 干净 的 饮用水 和 常用 药品",
        targetPinyin = "Zāiqū qúnzhòng mùqián jíxū gānjìng de yǐnyòngshuǐ hé chángyòng yàopǐn",
        targetTranslation = "Warga di daerah bencana saat ini sangat membutuhkan air minum bersih dan obat-obatan umum.",
        options = listOf(
            "Warga di daerah bencana saat ini sangat membutuhkan air minum bersih dan obat-obatan umum.",
            "Pengunjung taman hiburan hari ini sangat menikmati wahana baru yang baru dibuka.",
            "Mahasiswa tingkat akhir sedang sibuk menyusun laporan penelitian di perpustakaan.",
            "Warga desa bergotong royong membersihkan saluran air sebelum musim hujan tiba."
        ),
        correctAnswer = "Warga di daerah bencana saat ini sangat membutuhkan air minum bersih dan obat-obatan umum.",
        audioToSpeak = "灾区群众目前急需干净的饮用水和常用药品。"
    ),

    Exercise(
        id = "u133_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 看到 快 迟到 了 急忙 拎起 书包 冲出 家门",
        targetPinyin = "Tā kàndào kuài chídào le jímáng līnqǐ shūbāo chōngchū jiāmén",
        targetTranslation = "Melihat hampir terlambat, ia buru-buru menyambar tas dan berlari keluar rumah.",
        sentenceWithBlank = "Melihat hampir terlambat, ia ________ menyambar tas dan berlari keluar rumah.",
        options = listOf("buru-buru", "santai", "pelan", "beruntung"),
        correctAnswer = "buru-buru",
        audioToSpeak = "他看到快迟到了急忙拎起书包冲出家门。"
    ),

    Exercise(
        id = "u133_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Klinik kecil itu sedang sangat membutuhkan tenaga relawan medis.",
        targetHanzi = "那 家 诊所 目前 急需 医疗 志愿者",
        targetPinyin = "Nà jiā zhěnsuǒ mùqián jíxū yīliáo zhìyuànzhě",
        wordChips = listOf("那:Nà", "家:jiā", "诊所:zhěnsuǒ", "目前:mùqián", "急需:jíxū", "医疗:yīliáo", "志愿者:zhìyuànzhě"),
        correctAnswer = "那,家,诊所,目前,急需,医疗,志愿者",
        illustrationRes = 0,
        audioToSpeak = "那家诊所目前急需医疗志愿者。"
    ),

    Exercise(
        id = "u133_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat nenek terjatuh, pejalan kaki buru-buru menolongnya.",
        targetHanzi = "路人 急忙 上前 扶起 摔倒 的 老人",
        targetPinyin = "Lùrén jímáng shàngqián fúqǐ shuāidǎo de lǎorén",
        wordChips = listOf("路人:Lùrén", "急忙:jímáng", "上前:shàngqián", "扶起:fúqǐ", "摔倒:shuāidǎo", "的:de", "老人:lǎorén"),
        correctAnswer = "路人,急忙,上前,扶起,摔倒,的,老人",
        audioToSpeak = "路人急忙上前扶起摔倒的老人。"
    )
)

val bab133Stage2Part2Exercises = listOf(
    Exercise(
        id = "u133_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急诊",
        targetPinyin = "jízhěn",
        targetTranslation = "unit gawat darurat (IGD)",
        correctAnswer = "unit gawat darurat (IGD)",
        audioToSpeak = "急诊",
        pictureOptions = listOf(
            PictureOption("u133_s2_p2_q1_o_1", "unit gawat darurat (IGD)", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s2_p2_q1_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u133_s2_p2_q1_o_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u133_s2_p2_q1_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u133_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "甲",
        targetPinyin = "jiǎ",
        targetTranslation = "pertama / pihak A / kuku",
        correctAnswer = "pertama / pihak A / kuku",
        audioToSpeak = "甲",
        pictureOptions = listOf(
            PictureOption("u133_s2_p2_q2_o_1", "pertama / pihak A / kuku", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u133_s2_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s2_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s2_p2_q2_o_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u133_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s2_p2_q3_1", "急诊", "jízhěn", "gawat darurat / IGD"),
            MatchPairItem("u133_s2_p2_q3_2", "甲", "jiǎ", "pihak A / peringkat A"),
            MatchPairItem("u133_s2_p2_q3_3", "医院", "yīyuàn", "rumah sakit"),
            MatchPairItem("u133_s2_p2_q3_4", "医生", "yīshēng", "dokter")
        )
    ),

    Exercise(
        id = "u133_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit gawat darurat (IGD)",
        sentenceWithBlank = "急诊 (________)",
        targetHanzi = "急诊",
        targetPinyin = "jízhěn",
        correctAnswer = "jizhen",
        keyboardKeys = listOf("j", "i", "z", "h", "e", "n", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "急诊"
    ),

    Exercise(
        id = "u133_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertama / pihak A / kuku",
        sentenceWithBlank = "甲 (________)",
        targetHanzi = "甲",
        targetPinyin = "jiǎ",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "甲"
    ),

    Exercise(
        id = "u133_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "半夜 突然 发 高烧 家人 立刻 送 他 去 医院 挂 急诊",
        targetPinyin = "Bànyè tūrán fā gāoshāo jiārén lìkè sòng tā qù yīyuàn guà jízhěn",
        targetTranslation = "Tengah malam mendadak demam tinggi, keluarga segera membawanya ke IGD rumah sakit.",
        options = listOf(
            "Tengah malam mendadak demam tinggi, keluarga segera membawanya ke IGD rumah sakit.",
            "Pagi hari cuaca sangat cerah, keluarga kami pergi bersepeda santai di taman kota.",
            "Sore hari setelah pulang kerja, ia mampir ke toko buku membeli novel terbaru.",
            "Akhir pekan lalu, teman-teman lama berkumpul makan malam di restoran dekat kampus."
        ),
        correctAnswer = "Tengah malam mendadak demam tinggi, keluarga segera membawanya ke IGD rumah sakit.",
        audioToSpeak = "半夜突然发高烧家人立刻送他去医院挂急诊。"
    ),

    Exercise(
        id = "u133_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "合同 上 清楚 写着 甲 乙 双方 的 权利 与 义务",
        targetPinyin = "Hétong shàng qīngchu xiězhe jiǎ yǐ shuāngfāng de quánlì yǔ yìwù",
        targetTranslation = "Di dalam kontrak tertulis jelas hak dan kewajiban pihak A dan pihak B.",
        options = listOf(
            "Di dalam kontrak tertulis jelas hak dan kewajiban pihak A dan pihak B.",
            "Di papan pengumuman tertulis jadwal keberangkatan bus wisata esok pagi.",
            "Di sampul buku catatan itu tertulis nama lengkap serta nomor kelas pemiliknya.",
            "Di daftar menu restoran tertulis harga setiap paket makan siang dengan rapi."
        ),
        correctAnswer = "Di dalam kontrak tertulis jelas hak dan kewajiban pihak A dan pihak B.",
        audioToSpeak = "合同上清楚写着甲乙双方的权利与义务。"
    ),

    Exercise(
        id = "u133_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医院 的 急诊 室 全天 二十四 小时 为 患者 开放",
        targetPinyin = "Yīyuàn de jízhěn shì quántiān èrshísì xiǎoshí wèi huànzhě kāifàng",
        targetTranslation = "Ruang IGD rumah sakit buka dua puluh empat jam penuh untuk melayani pasien.",
        sentenceWithBlank = "Ruang ________ rumah sakit buka dua puluh empat jam penuh untuk melayani pasien.",
        options = listOf("IGD", "asuransi", "syal", "kecelakaan"),
        correctAnswer = "IGD",
        audioToSpeak = "医院的急诊室全天二十四小时为患者开放。"
    ),

    Exercise(
        id = "u133_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pihak A bertanggung jawab menyediakan perlengkapan keselamatan kerja.",
        targetHanzi = "甲 方 负责 提供 安全 防护 装备",
        targetPinyin = "Jiǎ fāng fùzé tígōng ānquán fánghù zhuāngbèi",
        wordChips = listOf("甲:Jiǎ", "方:fāng", "负责:fùzé", "提供:tígōng", "安全:ānquán", "防护:fánghù", "装备:zhuāngbèi"),
        correctAnswer = "甲,方,负责,提供,安全,防护,装备",
        illustrationRes = 0,
        audioToSpeak = "甲方负责提供安全防护装备。"
    ),

    Exercise(
        id = "u133_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika luka cukup parah, segera pergi ke IGD rumah sakit.",
        targetHanzi = "伤势 较 重 请 马上 去 急诊",
        targetPinyin = "Shāngshì jiào zhòng qǐng mǎshàng qù jízhěn",
        wordChips = listOf("伤势:Shāngshì", "较:jiào", "重:zhòng", "请:qǐng", "马上:mǎshàng", "去:qù", "急诊:jízhěn"),
        correctAnswer = "伤势,较,重,请,马上,去,急诊",
        audioToSpeak = "伤势较重请马上去急诊。"
    )
)
