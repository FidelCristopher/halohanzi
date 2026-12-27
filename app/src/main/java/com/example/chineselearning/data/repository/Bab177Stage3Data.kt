package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage3Part1Exercises = listOf(
    Exercise(
        id = "u177_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "化",
        targetPinyin = "huà",
        targetTranslation = "mencair / mengubah",
        correctAnswer = "mencair / mengubah",
        audioToSpeak = "化",
        pictureOptions = listOf(
            PictureOption("u177_s3_p1_opt1_1", "mencair / mengubah", "", R.drawable.art_food_water, true),
            PictureOption("u177_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u177_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加工",
        targetPinyin = "jiāgōng",
        targetTranslation = "mengolah / memproses",
        correctAnswer = "mengolah / memproses",
        audioToSpeak = "加工",
        pictureOptions = listOf(
            PictureOption("u177_s3_p1_opt2_1", "mengolah / memproses", "", R.drawable.art_action_eat, true),
            PictureOption("u177_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u177_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s3_p1_m3_1", "化", "huà", "mencair / mengubah"),
            MatchPairItem("u177_s3_p1_m3_2", "加工", "jiāgōng", "mengolah / memproses"),
            MatchPairItem("u177_s3_p1_m3_3", "降水", "jiàngshuǐ", "curah hujan"),
            MatchPairItem("u177_s3_p1_m3_4", "开展", "kāizhǎn", "melaksanakan / menggelar")
        )
    ),

    Exercise(
        id = "u177_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencair / mengubah",
        sentenceWithBlank = "化 (________)",
        targetHanzi = "化",
        targetPinyin = "huà",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "化"
    ),

    Exercise(
        id = "u177_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengolah / memproses",
        sentenceWithBlank = "加工 (________)",
        targetHanzi = "加工",
        targetPinyin = "jiāgōng",
        correctAnswer = "jiagong",
        keyboardKeys = listOf("j", "i", "a", "g", "o", "n", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "加工"
    ),

    Exercise(
        id = "u177_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 出来 了 ， 路边 的 积雪 很快 就 化 了 。",
        targetPinyin = "Tàiyáng chūlái le , lùbiān de jīxuě hěnkuài jiù huà le .",
        targetTranslation = "Matahari sudah keluar, tumpukan salju di pinggir jalan cepat mencair.",
        correctAnswer = "Matahari sudah keluar, tumpukan salju di pinggir jalan cepat mencair.",
        audioToSpeak = "太阳出来了，路边的积雪很快就化了。",
        options = listOf(
            "Matahari sudah keluar, tumpukan salju di pinggir jalan cepat mencair.",
            "Pabrik ini mengolah buah segar menjadi jus kemasan.",
            "Curah hujan bulan ini lebih tinggi dari tahun lalu.",
            "Sekolah menggelar berbagai kegiatan ekstrakurikuler menarik."
        )
    ),

    Exercise(
        id = "u177_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 工厂 主要 负责 农产品 的 深 加工 。",
        targetPinyin = "Zhè jiā gōngchǎng zhǔyào fùzé nóngchǎnpǐn de shēn jiāgōng .",
        targetTranslation = "Pabrik ini terutama bertugas mengolah produk pertanian secara mendalam.",
        correctAnswer = "Pabrik ini terutama bertugas mengolah produk pertanian secara mendalam.",
        illustrationRes = 0,
        audioToSpeak = "这家工厂主要负责农产品的深加工。",
        options = listOf(
            "Pabrik ini terutama bertugas mengolah produk pertanian secara mendalam.",
            "Es krimnya cepat sekali mencair di cuaca panas ini.",
            "Curah hujan yang merata baik bagi tanaman di sawah.",
            "Komunitas kami akan melaksanakan kerja bakti akhir pekan ini."
        )
    ),

    Exercise(
        id = "u177_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cepat makan ya, es krimnya sudah hampir mencair!",
        targetHanzi = "快 吃 吧 ， 冰淇淋 都 快 化 了 ！",
        targetPinyin = "Kuài chī ba , bīngqílín dōu kuài huà le !",
        wordChips = listOf("快:Kuài", "吃:chī", "吧:ba", "，:,", "冰淇淋:bīngqílín", "都:dōu", "快:kuài", "化:huà", "了:le", "！:!"),
        correctAnswer = "快,吃,吧,，,冰淇淋,都,快,化,了,！",
        illustrationRes = 0,
        audioToSpeak = "快吃吧，冰淇淋都快化了！"
    ),

    Exercise(
        id = "u177_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Batu giok ini setelah diolah dengan halus menjadi sangat indah.",
        targetHanzi = "这 块 玉石 经过 精细 加工 变得 非常 漂亮 。",
        targetPinyin = "Zhè kuài yùshí jīngguò jīngxì jiāgōng biànde fēicháng piàoliang .",
        wordChips = listOf("这:Zhè", "块:kuài", "玉石:yùshí", "经过:jīngguò", "精细:jīngxì", "加工:jiāgōng", "变得:biànde", "非常:fēicháng", "漂亮:piàoliang", "。:."),
        correctAnswer = "这,块,玉石,经过,精细,加工,变得,非常,漂亮,。",
        audioToSpeak = "这块玉石经过精细加工变得非常漂亮。"
    ),

    Exercise(
        id = "u177_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masukkan gula ke teh panas lalu aduk sebentar langsung larut.",
        targetHanzi = "把 糖 放进 热茶 里 搅拌 一下 就 化 了 。",
        targetPinyin = "Bǎ táng fàngjìn rèchá lǐ jiǎobàn yíxià jiù huà le .",
        wordChips = listOf("把:Bǎ", "糖:táng", "放进:fàngjìn", "热茶:rèchá", "里:lǐ", "搅拌:jiǎobàn", "一下:yíxià", "就:jiù", "化:huà", "了:le", "。:."),
        correctAnswer = "把,糖,放进,热茶,里,搅拌,一下,就,化,了,。",
        audioToSpeak = "把糖放进热茶里搅拌一下就化了。"
    )
)

val bab177Stage3Part2Exercises = listOf(
    Exercise(
        id = "u177_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降水",
        targetPinyin = "jiàngshuǐ",
        targetTranslation = "curah hujan",
        correctAnswer = "curah hujan",
        audioToSpeak = "降水",
        pictureOptions = listOf(
            PictureOption("u177_s3_p2_opt1_1", "curah hujan", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u177_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u177_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开展",
        targetPinyin = "kāizhǎn",
        targetTranslation = "melaksanakan / menggelar",
        correctAnswer = "melaksanakan / menggelar",
        audioToSpeak = "开展",
        pictureOptions = listOf(
            PictureOption("u177_s3_p2_opt2_1", "melaksanakan / menggelar", "", R.drawable.art_edu_school, true),
            PictureOption("u177_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u177_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u177_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s3_p2_m3_1", "化", "huà", "mencair / mengubah"),
            MatchPairItem("u177_s3_p2_m3_2", "加工", "jiāgōng", "mengolah / memproses"),
            MatchPairItem("u177_s3_p2_m3_3", "降水", "jiàngshuǐ", "curah hujan"),
            MatchPairItem("u177_s3_p2_m3_4", "开展", "kāizhǎn", "melaksanakan / menggelar")
        )
    ),

    Exercise(
        id = "u177_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "curah hujan",
        sentenceWithBlank = "降水 (________)",
        targetHanzi = "降水",
        targetPinyin = "jiàngshuǐ",
        correctAnswer = "jiangshui",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "s", "h", "u", "e", "o", "t", "l"),
        audioToSpeak = "降水"
    ),

    Exercise(
        id = "u177_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaksanakan / menggelar",
        sentenceWithBlank = "开展 (________)",
        targetHanzi = "开展",
        targetPinyin = "kāizhǎn",
        correctAnswer = "kaizhan",
        keyboardKeys = listOf("k", "a", "i", "z", "h", "n", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "开展"
    ),

    Exercise(
        id = "u177_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "气象台 预测 明后 两 天 将 有 明显 降水 。",
        targetPinyin = "Qìxiàngtái yùcè mínghòu liǎng tiān jiāng yǒu míngxiǎn jiàngshuǐ .",
        targetTranslation = "Badan meteorologi memprediksi dua hari ke depan akan ada curah hujan yang nyata.",
        correctAnswer = "Badan meteorologi memprediksi dua hari ke depan akan ada curah hujan yang nyata.",
        audioToSpeak = "气象台预测明后两天将有明显降水。",
        options = listOf(
            "Badan meteorologi memprediksi dua hari ke depan akan ada curah hujan yang nyata.",
            "Perusahaan kami sedang melaksanakan pelatihan karyawan baru.",
            "Salju di atap rumah mulai mencair perlahan.",
            "Makanan olahan pabrik sebaiknya tidak dikonsumsi berlebihan."
        )
    ),

    Exercise(
        id = "u177_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 积极 开展 环保 主题 的 宣传 活动 。",
        targetPinyin = "Xuéxiào jījí kāizhǎn huánbǎo zhǔtí de xuānchuán huódòng .",
        targetTranslation = "Sekolah aktif menggelar kegiatan kampanye bertema lingkungan hidup.",
        correctAnswer = "Sekolah aktif menggelar kegiatan kampanye bertema lingkungan hidup.",
        illustrationRes = 0,
        audioToSpeak = "学校积极开展环保主题的宣传活动。",
        options = listOf(
            "Sekolah aktif menggelar kegiatan kampanye bertema lingkungan hidup.",
            "Curah hujan musim kemarau tahun ini sangat sedikit.",
            "Es batu di gelas sudah mencair semuanya.",
            "Bahan mentah ini perlu diproses lebih lanjut."
        )
    ),

    Exercise(
        id = "u177_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas tahun ini curah hujan di wilayah selatan cukup terpusat.",
        targetHanzi = "今年 夏季 南方 地区 的 降水 比较 集中 。",
        targetPinyin = "Jīnnián xiàjì nánfāng dìqū de jiàngshuǐ bǐjiào jízhōng .",
        wordChips = listOf("今年:Jīnnián", "夏季:xiàjì", "南方:nánfāng", "地区:dìqū", "的:de", "降水:jiàngshuǐ", "比较:bǐjiào", "集中:jízhōng", "。:."),
        correctAnswer = "今年,夏季,南方,地区,的,降水,比较,集中,。",
        illustrationRes = 0,
        audioToSpeak = "今年夏季南方地区的降水比较集中。"
    ),

    Exercise(
        id = "u177_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan penelitian ini sudah mulai terlaksana dengan lancar.",
        targetHanzi = "这 项 研究 工作 已经 顺利 开展 起来 了 。",
        targetPinyin = "Zhè xiàng yánjiū gōngzuò yǐjīng shùnlì kāizhǎn qǐlái le .",
        wordChips = listOf("这:Zhè", "项:xiàng", "研究:yánjiū", "工作:gōngzuò", "已经:yǐjīng", "顺利:shùnlì", "开展:kāizhǎn", "起来:qǐlái", "了:le", "。:."),
        correctAnswer = "这,项,研究,工作,已经,顺利,开展,起来,了,。",
        audioToSpeak = "这项研究工作已经顺利开展起来了。"
    ),

    Exercise(
        id = "u177_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berencana minggu depan melaksanakan satu survei pasar.",
        targetHanzi = "我们 计划 下周 开展 一 次 市场 调研 。",
        targetPinyin = "Wǒmen jìhuà xiàzhōu kāizhǎn yí cì shìchǎng diàoyán .",
        wordChips = listOf("我们:Wǒmen", "计划:jìhuà", "下周:xiàzhōu", "开展:kāizhǎn", "一:yí", "次:cì", "市场:shìchǎng", "调研:diàoyán", "。:."),
        correctAnswer = "我们,计划,下周,开展,一,次,市场,调研,。",
        audioToSpeak = "我们计划下周开展一次市场调研。"
    )
)
