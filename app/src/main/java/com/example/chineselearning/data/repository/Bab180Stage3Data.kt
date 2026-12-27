package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage3Part1Exercises = listOf(
    Exercise(
        id = "u180_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伙",
        targetPinyin = "huǒ",
        targetTranslation = "kelompok / gerombolan",
        correctAnswer = "kelompok / gerombolan",
        audioToSpeak = "伙",
        pictureOptions = listOf(
            PictureOption("u180_s3_p1_opt1_1", "kelompok / gerombolan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u180_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u180_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集",
        targetPinyin = "jí",
        targetTranslation = "episode / kumpulan",
        correctAnswer = "episode / kumpulan",
        audioToSpeak = "集",
        pictureOptions = listOf(
            PictureOption("u180_s3_p1_opt2_1", "episode / kumpulan", "", R.drawable.art_digi_camera, true),
            PictureOption("u180_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u180_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s3_p1_m3_1", "伙", "huǒ", "kelompok / gerombolan"),
            MatchPairItem("u180_s3_p1_m3_2", "集", "jí", "episode / kumpulan"),
            MatchPairItem("u180_s3_p1_m3_3", "架", "jià", "unit (pesawat/piano) / rak"),
            MatchPairItem("u180_s3_p1_m3_4", "量", "liàng", "jumlah / volume")
        )
    ),

    Exercise(
        id = "u180_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok / gerombolan",
        sentenceWithBlank = "伙 (________)",
        targetHanzi = "伙",
        targetPinyin = "huǒ",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "伙"
    ),

    Exercise(
        id = "u180_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "episode / kumpulan",
        sentenceWithBlank = "集 (________)",
        targetHanzi = "集",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "集"
    ),

    Exercise(
        id = "u180_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "操场 上 有 一 伙 孩子 正 在 踢 足球 。",
        targetPinyin = "Cāochǎng shàng yǒu yì huǒ háizi zhèng zài tī zúqiú .",
        targetTranslation = "Di lapangan ada sekelompok anak sedang bermain sepak bola.",
        correctAnswer = "Di lapangan ada sekelompok anak sedang bermain sepak bola.",
        audioToSpeak = "操场上有一伙孩子正在踢足球。",
        options = listOf(
            "Di lapangan ada sekelompok anak sedang bermain sepak bola.",
            "Serial drama ini totalnya ada dua puluh episode.",
            "Sebuah pesawat penumpang baru saja mendarat dengan mulus.",
            "Jumlah pengunjung museum meningkat tajam saat liburan."
        )
    ),

    Exercise(
        id = "u180_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 部 电视剧 昨晚 更新 了 最新 两 集 。",
        targetPinyin = "Zhè bù diànshìjù zuówǎn gēngxīn le zuìxīn liǎng jí .",
        targetTranslation = "Serial TV ini semalam merilis dua episode terbaru.",
        correctAnswer = "Serial TV ini semalam merilis dua episode terbaru.",
        illustrationRes = 0,
        audioToSpeak = "这部电视剧昨晚更新了最新两集。",
        options = listOf(
            "Serial TV ini semalam merilis dua episode terbaru.",
            "Sekelompok teman lama berkumpul makan malam bersama.",
            "Di ruang musik ada satu unit piano besar.",
            "Minum air dalam jumlah cukup setiap hari baik bagi tubuh."
        )
    ),

    Exercise(
        id = "u180_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kelompok teman sekelas lama kami ini setiap tahun pasti berkumpul.",
        targetHanzi = "我们 这 伙 老 同学 每年 都 会 聚一聚 。",
        targetPinyin = "Wǒmen zhè huǒ lǎo tóngxué měinián dōu huì jùyijù .",
        wordChips = listOf("我们:Wǒmen", "这:zhè", "伙:huǒ", "老:lǎo", "同学:tóngxué", "每年:měinián", "都:dōu", "会:huì", "聚一聚:jùyijù", "。:."),
        correctAnswer = "我们,这,伙,老,同学,每年,都,会,聚一聚,。",
        illustrationRes = 0,
        audioToSpeak = "我们这伙老同学每年都会聚一聚。"
    ),

    Exercise(
        id = "u180_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku kumpulan puisi ini memuat karya-karyanya selama sepuluh tahun.",
        targetHanzi = "这 本 诗 集 收录 了 他 十年 间 的 作品 。",
        targetPinyin = "Zhè běn shī jí shōulù le tā shínián jiān de zuòpǐn .",
        wordChips = listOf("这:Zhè", "本:běn", "诗:shī", "集:jí", "收录:shōulù", "了:le", "他:tā", "十年:shínián", "间:jiān", "的:de", "作品:zuòpǐn", "。:."),
        correctAnswer = "这,本,诗,集,收录,了,他,十年,间,的,作品,。",
        audioToSpeak = "这本诗集收录了他十年间的作品。"
    ),

    Exercise(
        id = "u180_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah menonton sampai episode lima belas, makin ditonton makin seru.",
        targetHanzi = "我 已经 追 到 第十五 集 了 ， 越 看 越 精彩 。",
        targetPinyin = "Wǒ yǐjīng zhuī dào dìshíwǔ jí le , yuè kàn yuè jīngcǎi .",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "追:zhuī", "到:dào", "第十五:dìshíwǔ", "集:jí", "了:le", "，:,", "越:yuè", "看:kàn", "越:yuè", "精彩:jīngcǎi", "。:."),
        correctAnswer = "我,已经,追,到,第十五,集,了,，,越,看,越,精彩,。",
        audioToSpeak = "我已经追到第十五集了，越看越精彩。"
    )
)

val bab180Stage3Part2Exercises = listOf(
    Exercise(
        id = "u180_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "架",
        targetPinyin = "jià",
        targetTranslation = "unit (pesawat/piano) / rak",
        correctAnswer = "unit (pesawat/piano) / rak",
        audioToSpeak = "架",
        pictureOptions = listOf(
            PictureOption("u180_s3_p2_opt1_1", "unit (pesawat/piano) / rak", "", R.drawable.art_fam_home, true),
            PictureOption("u180_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u180_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "量",
        targetPinyin = "liàng",
        targetTranslation = "jumlah / volume",
        correctAnswer = "jumlah / volume",
        audioToSpeak = "量",
        pictureOptions = listOf(
            PictureOption("u180_s3_p2_opt2_1", "jumlah / volume", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u180_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u180_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s3_p2_m3_1", "伙", "huǒ", "kelompok / gerombolan"),
            MatchPairItem("u180_s3_p2_m3_2", "集", "jí", "episode / kumpulan"),
            MatchPairItem("u180_s3_p2_m3_3", "架", "jià", "unit (pesawat/piano) / rak"),
            MatchPairItem("u180_s3_p2_m3_4", "量", "liàng", "jumlah / volume")
        )
    ),

    Exercise(
        id = "u180_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit (pesawat/piano) / rak",
        sentenceWithBlank = "架 (________)",
        targetHanzi = "架",
        targetPinyin = "jià",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "架"
    ),

    Exercise(
        id = "u180_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah / volume",
        sentenceWithBlank = "量 (________)",
        targetHanzi = "量",
        targetPinyin = "liàng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "量"
    ),

    Exercise(
        id = "u180_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 架 客机 刚刚 从 跑道 顺利 起飞 。",
        targetPinyin = "Yí jià kèjī gānggāng cóng pǎodào shùnlì qǐfēi .",
        targetTranslation = "Sebuah pesawat penumpang baru saja lepas landas dengan mulus dari landasan.",
        correctAnswer = "Sebuah pesawat penumpang baru saja lepas landas dengan mulus dari landasan.",
        audioToSpeak = "一架客机刚刚从跑道顺利起飞。",
        options = listOf(
            "Sebuah pesawat penumpang baru saja lepas landas dengan mulus dari landasan.",
            "Volume penjualan toko daring ini melampaui target bulanan.",
            "Sekelompok wisatawan sedang berfoto di depan gerbang.",
            "Episode terakhir drama ini sangat menyentuh."
        )
    ),

    Exercise(
        id = "u180_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "近期 的 订单 量 比 上个月 多 了 一 倍 。",
        targetPinyin = "Jìnqī de dìngdān liàng bǐ shànggèyuè duō le yí bèi .",
        targetTranslation = "Jumlah pesanan baru-baru ini dua kali lipat lebih banyak dari bulan lalu.",
        correctAnswer = "Jumlah pesanan baru-baru ini dua kali lipat lebih banyak dari bulan lalu.",
        illustrationRes = 0,
        audioToSpeak = "近期的订单量比上个月多了一倍。",
        options = listOf(
            "Jumlah pesanan baru-baru ini dua kali lipat lebih banyak dari bulan lalu.",
            "Di sudut ruangan berdiri satu unit rak besi.",
            "Sekelompok anak muda sedang berdiskusi di kafe.",
            "Kumpulan cerpen ini sangat cocok dibaca saat santai."
        )
    ),

    Exercise(
        id = "u180_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di ruang musik terdapat satu unit piano berwarna hitam.",
        targetHanzi = "音乐 教室 里 放 着 一 架 黑色 的 钢琴 。",
        targetPinyin = "Yīnyuè jiàoshì lǐ fàng zhe yí jià hēisè de gāngqín .",
        wordChips = listOf("音乐:Yīnyuè", "教室:jiàoshì", "里:lǐ", "放:fàng", "着:zhe", "一:yí", "架:jià", "黑色:hēisè", "的:de", "钢琴:gāngqín", "。:."),
        correctAnswer = "音乐,教室,里,放,着,一,架,黑色,的,钢琴,。",
        illustrationRes = 0,
        audioToSpeak = "音乐教室里放着一架黑色的钢琴。"
    ),

    Exercise(
        id = "u180_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat makan semuanya harus secukupnya, jangan membuang-buang makanan.",
        targetHanzi = "大家 吃饭 时 要 适量 ， 不要 浪费 粮食 。",
        targetPinyin = "Dàjiā chīfàn shí yào shìliàng , búyào làngfèi liángshi .",
        wordChips = listOf("大家:Dàjiā", "吃饭:chīfàn", "时:shí", "要:yào", "适量:shìliàng", "，:,", "不要:búyào", "浪费:làngfèi", "粮食:liángshi", "。:."),
        correctAnswer = "大家,吃饭,时,要,适量,，,不要,浪费,粮食,。",
        audioToSpeak = "大家吃饭时要适量，不要浪费粮食。"
    ),

    Exercise(
        id = "u180_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah pengunjung taman ini pada akhir pekan sangat besar.",
        targetHanzi = "这个 公园 周末 的 客流 量 非常 大 。",
        targetPinyin = "Zhège gōngyuán zhōumò de kèliú liàng fēicháng dà .",
        wordChips = listOf("这个:Zhège", "公园:gōngyuán", "周末:zhōumò", "的:de", "客流:kèliú", "量:liàng", "非常:fēicháng", "大:dà", "。:."),
        correctAnswer = "这个,公园,周末,的,客流,量,非常,大,。",
        audioToSpeak = "这个公园周末的客流量非常大。"
    )
)
