package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 140 (New HSK 5) — Stage 1: 车库, 倒, 地震, 独自
val bab140Stage1Part1Exercises = listOf(
    Exercise(
        id = "u140_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车库",
        targetPinyin = "chēkù",
        targetTranslation = "garasi mobil",
        correctAnswer = "garasi mobil",
        audioToSpeak = "车库",
        pictureOptions = listOf(
            PictureOption("u140_s1_p1_q1_o_1", "garasi mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u140_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u140_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u140_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒",
        targetPinyin = "dǎo",
        targetTranslation = "roboh / jatuh",
        correctAnswer = "roboh / jatuh",
        audioToSpeak = "倒",
        pictureOptions = listOf(
            PictureOption("u140_s1_p1_q2_o_1", "roboh / jatuh", "", R.drawable.art_pos_down, true),
            PictureOption("u140_s1_p1_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u140_s1_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u140_s1_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u140_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s1_p1_q3_1", "车库", "chēkù", "garasi mobil"),
            MatchPairItem("u140_s1_p1_q3_2", "倒", "dǎo", "roboh / tumbang"),
            MatchPairItem("u140_s1_p1_q3_3", "台风", "táifēng", "angin topan"),
            MatchPairItem("u140_s1_p1_q3_4", "安全", "ānquán", "aman")
        )
    ),

    Exercise(
        id = "u140_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garasi mobil",
        sentenceWithBlank = "车库 (________)",
        targetHanzi = "车库",
        targetPinyin = "chēkù",
        correctAnswer = "cheku",
        keyboardKeys = listOf("c", "h", "e", "k", "u", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "车库"
    ),

    Exercise(
        id = "u140_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "roboh / jatuh",
        sentenceWithBlank = "倒 (________)",
        targetHanzi = "倒",
        targetPinyin = "dǎo",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "倒"
    ),

    Exercise(
        id = "u140_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "台风 来临 前 爸爸 赶紧 把 汽车 停 进 了 地下 车库",
        targetPinyin = "Táifēng láilín qián bàba gǎnjǐn bǎ qìchē tíng jìn le dìxià chēkù",
        targetTranslation = "Sebelum angin topan datang, ayah buru-buru memarkir mobil ke dalam garasi bawah tanah.",
        options = listOf(
            "Sebelum angin topan datang, ayah buru-buru memarkir mobil ke dalam garasi bawah tanah.",
            "Sebelum makan siang dimulai, ibu menyiapkan sup hangat dan sayuran segar di meja.",
            "Sebelum ujian berlangsung, para siswa merapikan meja dan menyiapkan alat tulis.",
            "Sebelum kereta berangkat, petugas memeriksa tiket penumpang di depan gerbang."
        ),
        correctAnswer = "Sebelum angin topan datang, ayah buru-buru memarkir mobil ke dalam garasi bawah tanah.",
        audioToSpeak = "台风来临前爸爸赶紧把汽车停进了地下车库。"
    ),

    Exercise(
        id = "u140_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 的 狂风 刮 倒 了 公园 门口 的 两 棵 老树",
        targetPinyin = "Zuówǎn de kuángfēng guā dǎo le gōngyuán ménkǒu de liǎng kē lǎoshù",
        targetTranslation = "Angin kencang semalam menumbangkan dua pohon tua di depan gerbang taman.",
        options = listOf(
            "Angin kencang semalam menumbangkan dua pohon tua di depan gerbang taman.",
            "Hujan ringan pagi ini membuat udara di sekitar pegunungan terasa sangat segar.",
            "Pameran seni akhir pekan ini menarik banyak pengunjung dari berbagai kota.",
            "Restoran baru di seberang stasiun ini menawarkan menu sarapan yang lezat."
        ),
        correctAnswer = "Angin kencang semalam menumbangkan dua pohon tua di depan gerbang taman.",
        audioToSpeak = "昨晚的狂风刮倒了公园门口的两棵老树。"
    ),

    Exercise(
        id = "u140_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "暴雨 期间 请 勿 将 车辆 停放 在 容易 积水 的 地下 车库",
        targetPinyin = "Bàoyǔ qījiān qǐng wù jiāng chēliàng tíngfàng zài róngyì jīshuǐ de dìxià chēkù",
        targetTranslation = "Selama hujan badai, harap jangan memarkir kendaraan di garasi bawah tanah yang rawan genangan.",
        sentenceWithBlank = "Selama hujan badai, harap jangan memarkir kendaraan di ________ bawah tanah yang rawan genangan.",
        options = listOf("garasi", "peron", "anak tangga", "gempa"),
        correctAnswer = "garasi",
        audioToSpeak = "暴雨期间请勿将车辆停放在容易积水的地下车库。"
    ),

    Exercise(
        id = "u140_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berhati-hatilah saat lantai licin agar tidak terjatuh.",
        targetHanzi = "地面 湿滑 走路 小心 别 摔 倒",
        targetPinyin = "Dìmiàn shīhuá zǒulù xiǎoxīn bié shuāi dǎo",
        wordChips = listOf("地面:Dìmiàn", "湿滑:shīhuá", "走路:zǒulù", "小心:xiǎoxīn", "别:bié", "摔:shuāi", "倒:dǎo"),
        correctAnswer = "地面,湿滑,走路,小心,别,摔,倒",
        illustrationRes = 0,
        audioToSpeak = "地面湿滑走路小心别摔倒。"
    ),

    Exercise(
        id = "u140_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Garasi rumah kami cukup luas untuk menyimpan mobil dan sepeda.",
        targetHanzi = "我家 车库 能 停 汽车 和 自行车",
        targetPinyin = "Wǒjiā chēkù néng tíng qìchē hé zìxíngchē",
        wordChips = listOf("我家:Wǒjiā", "车库:chēkù", "能:néng", "停:tíng", "汽车:qìchē", "和:hé", "自行车:zìxíngchē"),
        correctAnswer = "我家,车库,能,停,汽车,和,自行车",
        audioToSpeak = "我家车库能停汽车和自行车。"
    )
)

val bab140Stage1Part2Exercises = listOf(
    Exercise(
        id = "u140_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地震",
        targetPinyin = "dìzhèn",
        targetTranslation = "gempa bumi",
        correctAnswer = "gempa bumi",
        audioToSpeak = "地震",
        pictureOptions = listOf(
            PictureOption("u140_s1_p2_q1_o_1", "gempa bumi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s1_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u140_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "独自",
        targetPinyin = "dúzì",
        targetTranslation = "sendirian",
        correctAnswer = "sendirian",
        audioToSpeak = "独自",
        pictureOptions = listOf(
            PictureOption("u140_s1_p2_q2_o_1", "sendirian", "", R.drawable.art_person_single, true),
            PictureOption("u140_s1_p2_q2_o_2", "dua teman", "", R.drawable.art_two_friends, false),
            PictureOption("u140_s1_p2_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u140_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s1_p2_q3_1", "地震", "dìzhèn", "gempa bumi"),
            MatchPairItem("u140_s1_p2_q3_2", "独自", "dúzì", "sendirian"),
            MatchPairItem("u140_s1_p2_q3_3", "演练", "yǎnliàn", "simulasi / latihan"),
            MatchPairItem("u140_s1_p2_q3_4", "冷静", "lěngjìng", "tenang")
        )
    ),

    Exercise(
        id = "u140_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gempa bumi",
        sentenceWithBlank = "地震 (________)",
        targetHanzi = "地震",
        targetPinyin = "dìzhèn",
        correctAnswer = "dizhen",
        keyboardKeys = listOf("d", "i", "z", "h", "e", "n", "a", "o", "u", "b", "g", "j"),
        audioToSpeak = "地震"
    ),

    Exercise(
        id = "u140_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendirian",
        sentenceWithBlank = "独自 (________)",
        targetHanzi = "独自",
        targetPinyin = "dúzì",
        correctAnswer = "duzi",
        keyboardKeys = listOf("d", "u", "z", "i", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "独自"
    ),

    Exercise(
        id = "u140_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 每 学期 都 会 组织 防 地震 应急 疏散 演练",
        targetPinyin = "Xuéxiào měi xuéqī dōu huì zǔzhī fáng dìzhèn yìngjí shūsàn yǎnliàn",
        targetTranslation = "Sekolah setiap semester selalu mengadakan simulasi evakuasi darurat menghadapi gempa bumi.",
        options = listOf(
            "Sekolah setiap semester selalu mengadakan simulasi evakuasi darurat menghadapi gempa bumi.",
            "Perpustakaan setiap bulan selalu menambah koleksi buku cerita anak dan novel baru.",
            "Komunitas setiap akhir pekan selalu mengadakan kelas olahraga pagi bersama warga.",
            "Toko buah setiap pagi selalu menerima pasokan jeruk dan apel segar dari petani."
        ),
        correctAnswer = "Sekolah setiap semester selalu mengadakan simulasi evakuasi darurat menghadapi gempa bumi.",
        audioToSpeak = "学校每学期都会组织防地震应急疏散演练。"
    ),

    Exercise(
        id = "u140_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暴风雨 天气 里 千万 不要 独自 前往 偏僻 的 山区 徒步",
        targetPinyin = "Bàofēngyǔ tiānqì lǐ qiānwàn búyào dúzì qiánwǎng piānpì de shānqū túbù",
        targetTranslation = "Saat cuaca badai, jangan sekali-kali pergi mendaki sendirian ke daerah pegunungan terpencil.",
        options = listOf(
            "Saat cuaca badai, jangan sekali-kali pergi mendaki sendirian ke daerah pegunungan terpencil.",
            "Saat musim semi tiba, banyak wisatawan datang berfoto di kebun bunga dekat danau.",
            "Saat jam makan siang, kantin kantor selalu ramai dengan karyawan yang berbincang santai.",
            "Saat malam hari tiba, lampu-lampu di sepanjang jembatan menyala sangat indah."
        ),
        correctAnswer = "Saat cuaca badai, jangan sekali-kali pergi mendaki sendirian ke daerah pegunungan terpencil.",
        audioToSpeak = "暴风雨天气里千万不要独自前往偏僻的山区徒步。"
    ),

    Exercise(
        id = "u140_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "发生 地震 时 要 保持 冷静 迅速 躲 到 坚固 桌子 下面",
        targetPinyin = "Fāshēng dìzhèn shí yào bǎochí lěngjìng xùnsù duǒ dào jiāngù zhuōzi xiàmiàn",
        targetTranslation = "Saat terjadi gempa bumi, tetaplah tenang dan segera berlindung di bawah meja yang kokoh.",
        sentenceWithBlank = "Saat terjadi ________, tetaplah tenang dan segera berlindung di bawah meja yang kokoh.",
        options = listOf("gempa bumi", "garasi", "peron", "anak tangga"),
        correctAnswer = "gempa bumi",
        audioToSpeak = "发生地震时要保持冷静迅速躲到坚固桌子下面。"
    ),

    Exercise(
        id = "u140_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan biarkan anak kecil tinggal sendirian di rumah tanpa pengawasan.",
        targetHanzi = "别 让 小孩 独自 待 在 家 里",
        targetPinyin = "Bié ràng xiǎohái dúzì dāi zài jiā lǐ",
        wordChips = listOf("别:Bié", "让:ràng", "小孩:xiǎohái", "独自:dúzì", "待:dāi", "在:zài", "家:jiā", "里:lǐ"),
        correctAnswer = "别,让,小孩,独自,待,在,家,里",
        illustrationRes = 0,
        audioToSpeak = "别让小孩独自待在家里。"
    ),

    Exercise(
        id = "u140_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bangunan baru di kota ini dirancang tahan terhadap gempa bumi.",
        targetHanzi = "这里 的 新 建筑 都 能 抗 地震",
        targetPinyin = "Zhèlǐ de xīn jiànzhù dōu néng kàng dìzhèn",
        wordChips = listOf("这里:Zhèlǐ", "的:de", "新:xīn", "建筑:jiànzhù", "都:dōu", "能:néng", "抗:kàng", "地震:dìzhèn"),
        correctAnswer = "这里,的,新,建筑,都,能,抗,地震",
        audioToSpeak = "这里的新建筑都能抗地震。"
    )
)
