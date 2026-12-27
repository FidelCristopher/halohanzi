package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 132 (New HSK 5) — Stage 2: 冠军, 决赛, 拼, 拼音
val bab132Stage2Part1Exercises = listOf(
    Exercise(
        id = "u132_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冠军",
        targetPinyin = "guànjūn",
        targetTranslation = "juara pertama",
        correctAnswer = "juara pertama",
        audioToSpeak = "冠军",
        pictureOptions = listOf(
            PictureOption("u132_s2_p1_q1_o_1", "juara pertama", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s2_p1_q1_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s2_p1_q1_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s2_p1_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u132_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决赛",
        targetPinyin = "juésài",
        targetTranslation = "babak final",
        correctAnswer = "babak final",
        audioToSpeak = "决赛",
        pictureOptions = listOf(
            PictureOption("u132_s2_p1_q2_o_1", "babak final", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u132_s2_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u132_s2_p1_q2_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s2_p1_q2_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u132_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s2_p1_q3_1", "冠军", "guànjūn", "juara pertama"),
            MatchPairItem("u132_s2_p1_q3_2", "决赛", "juésài", "babak final"),
            MatchPairItem("u132_s2_p1_q3_3", "奖牌", "jiǎngpái", "medali"),
            MatchPairItem("u132_s2_p1_q3_4", "观众", "guānzhòng", "penonton")
        )
    ),

    Exercise(
        id = "u132_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara pertama",
        sentenceWithBlank = "冠军 (________)",
        targetHanzi = "冠军",
        targetPinyin = "guànjūn",
        correctAnswer = "guanjun",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "e", "i", "o", "b", "d", "h", "l"),
        audioToSpeak = "冠军"
    ),

    Exercise(
        id = "u132_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "babak final",
        sentenceWithBlank = "决赛 (________)",
        targetHanzi = "决赛",
        targetPinyin = "juésài",
        correctAnswer = "juesai",
        keyboardKeys = listOf("j", "u", "e", "s", "a", "i", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "决赛"
    ),

    Exercise(
        id = "u132_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 多年 刻苦 训练 她 终于 拿到 了 世界 冠军",
        targetPinyin = "Jīngguò duōnián kèkǔ xùnliàn tā zhōngyú nádào le shìjiè guànjūn",
        targetTranslation = "Setelah bertahun-tahun berlatih keras, ia akhirnya meraih gelar juara dunia.",
        options = listOf(
            "Setelah bertahun-tahun berlatih keras, ia akhirnya meraih gelar juara dunia.",
            "Setelah beberapa jam perjalanan kereta, kami akhirnya tiba di kota pesisir.",
            "Setelah menabung selama dua tahun, mereka akhirnya membuka kedai kopi sendiri.",
            "Setelah membaca seluruh catatan, ia akhirnya memahami rumus matematika tersebut."
        ),
        correctAnswer = "Setelah bertahun-tahun berlatih keras, ia akhirnya meraih gelar juara dunia.",
        audioToSpeak = "经过多年刻苦训练她终于拿到了世界冠军。"
    ),

    Exercise(
        id = "u132_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明晚 的 篮球 决赛 门票 早在 一 周 前 就 卖光 了",
        targetPinyin = "Míngwǎn de lánqiú juésài ménpiào zǎozài yì zhōu qián jiù màiguāng le",
        targetTranslation = "Tiket babak final basket besok malam sudah habis terjual sejak seminggu lalu.",
        options = listOf(
            "Tiket babak final basket besok malam sudah habis terjual sejak seminggu lalu.",
            "Jadwal keberangkatan pesawat pagi ini ditunda setengah jam karena kabut tebal.",
            "Menu spesial akhir pekan di restoran itu selalu habis sebelum pukul tujuh malam.",
            "Pameran lukisan modern di museum kota akan berlangsung hingga akhir bulan depan."
        ),
        correctAnswer = "Tiket babak final basket besok malam sudah habis terjual sejak seminggu lalu.",
        audioToSpeak = "明晚的篮球决赛门票早在一周前就卖光了。"
    ),

    Exercise(
        id = "u132_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 队 顺利 晋级 了 今年 校园 足球赛 的 决赛",
        targetPinyin = "Wǒmen duì shùnlì jìnjí le jīnnián xiàoyuán zúqiúsài de juésài",
        targetTranslation = "Tim kami berhasil melaju ke babak final turnamen sepak bola kampus tahun ini.",
        sentenceWithBlank = "Tim kami berhasil melaju ke ________ turnamen sepak bola kampus tahun ini.",
        options = listOf("babak final", "juara", "ejaan", "wasit"),
        correctAnswer = "babak final",
        audioToSpeak = "我们队顺利晋级了今年校园足球赛的决赛。"
    ),

    Exercise(
        id = "u132_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh penonton bertepuk tangan meriah untuk sang juara.",
        targetHanzi = "全场 观众 为 冠军 热烈 鼓掌",
        targetPinyin = "Quánchǎng guānzhòng wèi guànjūn rèliè gǔzhǎng",
        wordChips = listOf("全场:Quánchǎng", "观众:guānzhòng", "为:wèi", "冠军:guànjūn", "热烈:rèliè", "鼓掌:gǔzhǎng"),
        correctAnswer = "全场,观众,为,冠军,热烈,鼓掌",
        illustrationRes = 0,
        audioToSpeak = "全场观众为冠军热烈鼓掌。"
    ),

    Exercise(
        id = "u132_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua tim tampil luar biasa di babak final malam ini.",
        targetHanzi = "两 支 队伍 在 决赛 中 表现 出色",
        targetPinyin = "Liǎng zhī duìwu zài juésài zhōng biǎoxiàn chūsè",
        wordChips = listOf("两:Liǎng", "支:zhī", "队伍:duìwu", "在:zài", "决赛:juésài", "中:zhōng", "表现:biǎoxiàn", "出色:chūsè"),
        correctAnswer = "两,支,队伍,在,决赛,中,表现,出色",
        audioToSpeak = "两支队伍在决赛中表现出色。"
    )
)

val bab132Stage2Part2Exercises = listOf(
    Exercise(
        id = "u132_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拼",
        targetPinyin = "pīn",
        targetTranslation = "berjuang habis-habisan",
        correctAnswer = "berjuang habis-habisan",
        audioToSpeak = "拼",
        pictureOptions = listOf(
            PictureOption("u132_s2_p2_q1_o_1", "berjuang habis-habisan", "", R.drawable.art_sport_running, true),
            PictureOption("u132_s2_p2_q1_o_2", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u132_s2_p2_q1_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s2_p2_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u132_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拼音",
        targetPinyin = "pīnyīn",
        targetTranslation = "pinyin / ejaan fonetik",
        correctAnswer = "pinyin / ejaan fonetik",
        audioToSpeak = "拼音",
        pictureOptions = listOf(
            PictureOption("u132_s2_p2_q2_o_1", "pinyin / ejaan fonetik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u132_s2_p2_q2_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s2_p2_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u132_s2_p2_q2_o_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u132_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s2_p2_q3_1", "拼", "pīn", "berjuang keras"),
            MatchPairItem("u132_s2_p2_q3_2", "拼音", "pīnyīn", "ejaan pinyin"),
            MatchPairItem("u132_s2_p2_q3_3", "努力", "nǔlì", "berusaha"),
            MatchPairItem("u132_s2_p2_q3_4", "汉字", "hànzì", "aksara Hanzi")
        )
    ),

    Exercise(
        id = "u132_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjuang habis-habisan",
        sentenceWithBlank = "拼 (________)",
        targetHanzi = "拼",
        targetPinyin = "pīn",
        correctAnswer = "pin",
        keyboardKeys = listOf("p", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "拼"
    ),

    Exercise(
        id = "u132_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinyin / ejaan fonetik",
        sentenceWithBlank = "拼音 (________)",
        targetHanzi = "拼音",
        targetPinyin = "pīnyīn",
        correctAnswer = "pinyin",
        keyboardKeys = listOf("p", "i", "n", "y", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "拼音"
    ),

    Exercise(
        id = "u132_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 还有 一 分钟 我们 就 要 拼 到 最后",
        targetPinyin = "Zhǐyào háiyǒu yì fēnzhōng wǒmen jiù yào pīn dào zuìhòu",
        targetTranslation = "Selama masih ada satu menit tersisa, kita harus berjuang habis-habisan sampai akhir.",
        options = listOf(
            "Selama masih ada satu menit tersisa, kita harus berjuang habis-habisan sampai akhir.",
            "Selama cuaca masih cerah, kita bisa berjalan santai menyusuri tepi danau.",
            "Selama persediaan masih ada, pelanggan bisa menukar kupon di meja kasir.",
            "Selama lampu masih menyala, ruang baca perpustakaan tetap terbuka untuk mahasiswa."
        ),
        correctAnswer = "Selama masih ada satu menit tersisa, kita harus berjuang habis-habisan sampai akhir.",
        audioToSpeak = "只要还有一分钟我们就要拼到最后。"
    ),

    Exercise(
        id = "u132_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学 好 拼音 能 帮助 初学者 更 快 掌握 标准 发音",
        targetPinyin = "Xué hǎo pīnyīn néng bāngzhù chūxuézhě gèng kuài zhǎngwò biāozhǔn fāyīn",
        targetTranslation = "Menguasai pinyin dengan baik membantu pemula lebih cepat menguasai pelafalan standar.",
        options = listOf(
            "Menguasai pinyin dengan baik membantu pemula lebih cepat menguasai pelafalan standar.",
            "Minum air hangat di pagi hari membantu tubuh terasa lebih segar dan bertenaga.",
            "Mencatat pengeluaran harian membantu kita mengatur anggaran bulanan lebih rapi.",
            "Berolahraga ringan sebelum bekerja membantu pikiran tetap fokus sepanjang hari."
        ),
        correctAnswer = "Menguasai pinyin dengan baik membantu pemula lebih cepat menguasai pelafalan standar.",
        audioToSpeak = "学好拼音能帮助初学者更快掌握标准发音。"
    ),

    Exercise(
        id = "u132_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 个 生词 旁边 标 了 拼音 读 起来 很 方便",
        targetPinyin = "Zhè gè shēngcí pángbiān biāo le pīnyīn dú qǐlái hěn fāngbiàn",
        targetTranslation = "Di samping kosakata baru ini tertera pinyin sehingga sangat mudah dibaca.",
        sentenceWithBlank = "Di samping kosakata baru ini tertera ________ sehingga sangat mudah dibaca.",
        options = listOf("pinyin", "skor", "juara", "wasit"),
        correctAnswer = "pinyin",
        audioToSpeak = "这个生词旁边标了拼音读起来很方便。"
    ),

    Exercise(
        id = "u132_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk mewujudkan impian, anak muda harus berani berjuang keras.",
        targetHanzi = "为了 梦想 我们 要 勇敢 去 拼",
        targetPinyin = "Wèile mèngxiǎng wǒmen yào yǒnggǎn qù pīn",
        wordChips = listOf("为了:Wèile", "梦想:mèngxiǎng", "我们:wǒmen", "要:yào", "勇敢:yǒnggǎn", "去:qù", "拼:pīn"),
        correctAnswer = "为了,梦想,我们,要,勇敢,去,拼",
        illustrationRes = 0,
        audioToSpeak = "为了梦想我们要勇敢去拼。"
    ),

    Exercise(
        id = "u132_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mengetik aksara Mandarin di ponsel menggunakan pinyin.",
        targetHanzi = "我 习惯 用 拼音 在 手机 上 打字",
        targetPinyin = "Wǒ xíguàn yòng pīnyīn zài shǒujī shàng dǎzì",
        wordChips = listOf("我:Wǒ", "习惯:xíguàn", "用:yòng", "拼音:pīnyīn", "在:zài", "手机:shǒujī", "上:shàng", "打字:dǎzì"),
        correctAnswer = "我,习惯,用,拼音,在,手机,上,打字",
        audioToSpeak = "我习惯用拼音在手机上打字。"
    )
)
