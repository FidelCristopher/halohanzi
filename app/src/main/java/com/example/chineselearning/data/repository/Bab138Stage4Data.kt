package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 138 (New HSK 5) — Stage 4: 生肖, 树木, 随后, 县
val bab138Stage4Part1Exercises = listOf(
    Exercise(
        id = "u138_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生肖",
        targetPinyin = "shēngxiào",
        targetTranslation = "shio / zodiak Tionghoa",
        correctAnswer = "shio / zodiak Tionghoa",
        audioToSpeak = "生肖",
        pictureOptions = listOf(
            PictureOption("u138_s4_p1_q1_o_1", "shio / zodiak Tionghoa", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u138_s4_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u138_s4_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s4_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u138_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树木",
        targetPinyin = "shùmù",
        targetTranslation = "pepohonan",
        correctAnswer = "pepohonan",
        audioToSpeak = "树木",
        pictureOptions = listOf(
            PictureOption("u138_s4_p1_q2_o_1", "pepohonan", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s4_p1_q2_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u138_s4_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u138_s4_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u138_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s4_p1_q3_1", "生肖", "shēngxiào", "shio"),
            MatchPairItem("u138_s4_p1_q3_2", "树木", "shùmù", "pepohonan"),
            MatchPairItem("u138_s4_p1_q3_3", "文化", "wénhuà", "budaya"),
            MatchPairItem("u138_s4_p1_q3_4", "茂盛", "màoshèng", "rimbun")
        )
    ),

    Exercise(
        id = "u138_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "shio / zodiak Tionghoa",
        sentenceWithBlank = "生肖 (________)",
        targetHanzi = "生肖",
        targetPinyin = "shēngxiào",
        correctAnswer = "shengxiao",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "x", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生肖"
    ),

    Exercise(
        id = "u138_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pepohonan",
        sentenceWithBlank = "树木 (________)",
        targetHanzi = "树木",
        targetPinyin = "shùmù",
        correctAnswer = "shumu",
        keyboardKeys = listOf("s", "h", "u", "m", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "树木"
    ),

    Exercise(
        id = "u138_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 传统 文化 中 有 十二 生肖 你 知道 自己 属 什么 吗",
        targetPinyin = "Zhōngguó chuántǒng wénhuà zhōng yǒu shíèr shēngxiào nǐ zhīdào zìjǐ shǔ shénme ma",
        targetTranslation = "Dalam budaya tradisional Tiongkok ada dua belas shio, tahukah kamu apa shiomu?",
        options = listOf(
            "Dalam budaya tradisional Tiongkok ada dua belas shio, tahukah kamu apa shiomu?",
            "Di taman kota ada banyak jalur lari pagi, apakah kamu sering berolahraga di sana?",
            "Di perpustakaan kampus ada ruang diskusi kelompok, apakah kita perlu memesan dulu?",
            "Di pasar malam ada banyak jajanan tradisional, makanan mana yang paling kamu suka?"
        ),
        correctAnswer = "Dalam budaya tradisional Tiongkok ada dua belas shio, tahukah kamu apa shiomu?",
        audioToSpeak = "中国传统文化中有十二生肖你知道自己属什么吗。"
    ),

    Exercise(
        id = "u138_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "道路 两旁 高大 茂盛 的 树木 为 行人 挡住 了 烈日",
        targetPinyin = "Dàolù liǎngpáng gāodà màoshèng de shùmù wèi xíngrén dǎngzhù le lièrì",
        targetTranslation = "Pepohonan tinggi dan rimbun di kedua sisi jalan meneduhkan pejalan kaki dari terik matahari.",
        options = listOf(
            "Pepohonan tinggi dan rimbun di kedua sisi jalan meneduhkan pejalan kaki dari terik matahari.",
            "Lampu jalan terang di sepanjang jembatan menerangi kendaraan saat malam berkabut.",
            "Bangku kayu bersih di pinggir danau menjadi tempat favorit warga beristirahat sore.",
            "Papan petunjuk arah yang jelas di stasiun memudahkan wisatawan mencari peron kereta."
        ),
        correctAnswer = "Pepohonan tinggi dan rimbun di kedua sisi jalan meneduhkan pejalan kaki dari terik matahari.",
        audioToSpeak = "道路两旁高大茂盛的树木为行人挡住了烈日。"
    ),

    Exercise(
        id = "u138_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多 植 树木 不仅 能 美化 环境 还 能 净化 空气",
        targetPinyin = "Duō zhí shùmù bùjǐn néng měihuà huánjìng hái néng jìnghuà kōngqì",
        targetTranslation = "Banyak menanam pepohonan tidak hanya memperindah lingkungan, tetapi juga menyegarkan udara.",
        sentenceWithBlank = "Banyak menanam ________ tidak hanya memperindah lingkungan, tetapi juga menyegarkan udara.",
        options = listOf("pepohonan", "shio", "kayu", "kabupaten"),
        correctAnswer = "pepohonan",
        audioToSpeak = "多植树木不仅能美化环境还能净化空气。"
    ),

    Exercise(
        id = "u138_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap tahun baru Imlek memiliki satu hewan shio yang melambangkannya.",
        targetHanzi = "每 个 农历 新年 都 有 对应 的 生肖",
        targetPinyin = "Měi gè nónglì xīnnián dōu yǒu duìyìng de shēngxiào",
        wordChips = listOf("每:Měi", "个:gè", "农历:nónglì", "新年:xīnnián", "都:dōu", "有:yǒu", "对应:duìyìng", "的:de", "生肖:shēngxiào"),
        correctAnswer = "每,个,农历,新年,都,有,对应,的,生肖",
        illustrationRes = 0,
        audioToSpeak = "每个农历新年都有对应的生肖。"
    ),

    Exercise(
        id = "u138_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pepohonan di lereng bukit ini tumbuh sangat hijau dan rimbun.",
        targetHanzi = "山坡 上 的 树木 长得 郁郁葱葱",
        targetPinyin = "Shānpō shàng de shùmù zhǎngde yùyùcōngcōng",
        wordChips = listOf("山坡:Shānpō", "上:shàng", "的:de", "树木:shùmù", "长得:zhǎngde", "郁郁葱葱:yùyùcōngcōng"),
        correctAnswer = "山坡,上,的,树木,长得,郁郁葱葱",
        audioToSpeak = "山坡上的树木长得郁郁葱葱。"
    )
)

val bab138Stage4Part2Exercises = listOf(
    Exercise(
        id = "u138_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随后",
        targetPinyin = "suíhòu",
        targetTranslation = "kemudian / segera setelahnya",
        correctAnswer = "kemudian / segera setelahnya",
        audioToSpeak = "随后",
        pictureOptions = listOf(
            PictureOption("u138_s4_p2_q1_o_1", "kemudian / segera setelahnya", "", R.drawable.art_time_clock, true),
            PictureOption("u138_s4_p2_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u138_s4_p2_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u138_s4_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u138_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "县",
        targetPinyin = "xiàn",
        targetTranslation = "kabupaten",
        correctAnswer = "kabupaten",
        audioToSpeak = "县",
        pictureOptions = listOf(
            PictureOption("u138_s4_p2_q2_o_1", "kabupaten", "", R.drawable.art_fam_home, true),
            PictureOption("u138_s4_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u138_s4_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s4_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u138_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s4_p2_q3_1", "随后", "suíhòu", "segera setelahnya"),
            MatchPairItem("u138_s4_p2_q3_2", "县", "xiàn", "kabupaten"),
            MatchPairItem("u138_s4_p2_q3_3", "出发", "chūfā", "berangkat"),
            MatchPairItem("u138_s4_p2_q3_4", "特产", "tèchǎn", "produk khas")
        )
    ),

    Exercise(
        id = "u138_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian / segera setelahnya",
        sentenceWithBlank = "随后 (________)",
        targetHanzi = "随后",
        targetPinyin = "suíhòu",
        correctAnswer = "suihou",
        keyboardKeys = listOf("s", "u", "i", "h", "o", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "随后"
    ),

    Exercise(
        id = "u138_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabupaten",
        sentenceWithBlank = "县 (________)",
        targetHanzi = "县",
        targetPinyin = "xiàn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "县"
    ),

    Exercise(
        id = "u138_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "向导 先 介绍 了 森林 路线 随后 带领 大家 沿着 小路 出发",
        targetPinyin = "Xiàngdǎo xiān jièshào le sēnlín lùxiàn suíhòu dàilǐng dàjiā yánzhe xiǎolù chūfā",
        targetTranslation = "Pemandu menjelaskan rute hutan terlebih dahulu, kemudian memimpin rombongan berangkat menyusuri jalan setapak.",
        options = listOf(
            "Pemandu menjelaskan rute hutan terlebih dahulu, kemudian memimpin rombongan berangkat menyusuri jalan setapak.",
            "Koki menyiapkan bumbu masakan terlebih dahulu, lalu menumis sayuran segar di wajan.",
            "Guru membagikan lembar soal terlebih dahulu, lalu meminta siswa membaca petunjuk dengan teliti.",
            "Dokter memeriksa suhu tubuh pasien terlebih dahulu, lalu menanyakan gejala yang dirasakan."
        ),
        correctAnswer = "Pemandu menjelaskan rute hutan terlebih dahulu, kemudian memimpin rombongan berangkat menyusuri jalan setapak.",
        audioToSpeak = "向导先介绍了森林路线随后带领大家沿着小路出发。"
    ),

    Exercise(
        id = "u138_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 县 盛产 优质 茶叶 每年 春天 都 吸引 很多 客商",
        targetPinyin = "Wǒmen xiàn shèngchǎn yōuzhì cháyè měinián chūntiān dōu xīyǐn hěnduō kèshāng",
        targetTranslation = "Kabupaten kami kaya akan daun teh berkualitas tinggi dan setiap musim semi menarik banyak pedagang.",
        options = listOf(
            "Kabupaten kami kaya akan daun teh berkualitas tinggi dan setiap musim semi menarik banyak pedagang.",
            "Sekolah kami mengadakan pentas seni tahunan yang selalu ditunggu-tunggu oleh para orang tua.",
            "Kantor kami menyediakan ruang istirahat nyaman dengan mesin kopi dan rak buku bacaan.",
            "Taman kami dilengkapi lintasan lari sepanjang dua kilometer yang ramai setiap pagi hari."
        ),
        correctAnswer = "Kabupaten kami kaya akan daun teh berkualitas tinggi dan setiap musim semi menarik banyak pedagang.",
        audioToSpeak = "我们县盛产优质茶叶每年春天都吸引很多客商。"
    ),

    Exercise(
        id = "u138_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 先 过去 准备 吧 我 拿 上 工具 随后 就 到",
        targetPinyin = "Nǐ xiān guòqù zhǔnbèi ba wǒ ná shàng gōngjù suíhòu jiù dào",
        targetTranslation = "Kamu duluan saja ke sana bersiap-siap, saya ambil peralatan lalu segera menyusul.",
        sentenceWithBlank = "Kamu duluan saja ke sana bersiap-siap, saya ambil peralatan lalu ________ menyusul.",
        options = listOf("segera", "begitu", "asing", "mendasar"),
        correctAnswer = "segera",
        audioToSpeak = "你先过去准备吧我拿上工具随后就到。"
    ),

    Exercise(
        id = "u138_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabupaten kecil di kaki gunung ini terkenal dengan udaranya yang sejuk.",
        targetHanzi = "这 个 山区 小 县 空气 非常 清新",
        targetPinyin = "Zhè gè shānqū xiǎo xiàn kōngqì fēicháng qīngxīn",
        wordChips = listOf("这:Zhè", "个:gè", "山区:shānqū", "小:xiǎo", "县:xiàn", "空气:kōngqì", "非常:fēicháng", "清新:qīngxīn"),
        correctAnswer = "这,个,山区,小,县,空气,非常,清新",
        illustrationRes = 0,
        audioToSpeak = "这个山区小县空气非常清新。"
    ),

    Exercise(
        id = "u138_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan baru saja berhenti, kemudian matahari pun segera bersinar.",
        targetHanzi = "雨 刚 停 太阳 随后 就 出来 了",
        targetPinyin = "Yǔ gāng tíng tàiyáng suíhòu jiù chūlái le",
        wordChips = listOf("雨:Yǔ", "刚:gāng", "停:tíng", "太阳:tàiyáng", "随后:suíhòu", "就:jiù", "出来:chūlái", "了:le"),
        correctAnswer = "雨,刚,停,太阳,随后,就,出来,了",
        audioToSpeak = "雨刚停太阳随后就出来了。"
    )
)
