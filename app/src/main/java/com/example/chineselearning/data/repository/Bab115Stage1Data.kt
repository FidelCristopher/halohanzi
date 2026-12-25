package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 115 (New HSK 5) — Stage 1: 叉子, 长度, 橙子, 风格
val bab115Stage1Part1Exercises = listOf(
    Exercise(
        id = "u115_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叉子",
        targetPinyin = "chāzi",
        targetTranslation = "garpu",
        correctAnswer = "garpu",
        audioToSpeak = "叉子",
        pictureOptions = listOf(
            PictureOption("u115_s1_p1_q1_o_1", "garpu", "", R.drawable.art_food_restaurant, true),
            PictureOption("u115_s1_p1_q1_o_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u115_s1_p1_q1_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u115_s1_p1_q1_o_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u115_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长度",
        targetPinyin = "chángdù",
        targetTranslation = "ukuran panjang",
        correctAnswer = "ukuran panjang",
        audioToSpeak = "长度",
        pictureOptions = listOf(
            PictureOption("u115_s1_p1_q2_o_1", "ukuran panjang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u115_s1_p1_q2_o_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u115_s1_p1_q2_o_3", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u115_s1_p1_q2_o_4", "koper", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u115_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s1_p1_q3_1", "叉子", "chāzi", "garpu"),
            MatchPairItem("u115_s1_p1_q3_2", "长度", "chángdù", "ukuran panjang"),
            MatchPairItem("u115_s1_p1_q3_3", "餐桌", "cānzhuō", "meja makan"),
            MatchPairItem("u115_s1_p1_q3_4", "测量", "cèliáng", "mengukur")
        )
    ),

    Exercise(
        id = "u115_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garpu",
        sentenceWithBlank = "叉子 (________)",
        targetHanzi = "叉子",
        targetPinyin = "chāzi",
        correctAnswer = "chazi",
        keyboardKeys = listOf("c", "h", "a", "z", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "叉子"
    ),

    Exercise(
        id = "u115_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ukuran panjang",
        sentenceWithBlank = "长度 (________)",
        targetHanzi = "长度",
        targetPinyin = "chángdù",
        correctAnswer = "changdu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "d", "u", "e", "i", "o", "b", "j"),
        audioToSpeak = "长度"
    ),

    Exercise(
        id = "u115_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 西餐 时 我们 习惯 用 刀 和 叉子",
        targetPinyin = "Chī xīcān shí wǒmen xíguàn yòng dāo hé chāzi",
        targetTranslation = "Saat makan hidangan Barat kita terbiasa memakai pisau dan garpu.",
        options = listOf(
            "Saat makan hidangan Barat kita terbiasa memakai pisau dan garpu.",
            "Saat makan sup hangat kita selalu meminta sendok kayu baru.",
            "Saat berkunjung ke restoran kita memesan teh hijau segar.",
            "Saat sarapan pagi kita menyiapkan roti tawar di atas meja."
        ),
        correctAnswer = "Saat makan hidangan Barat kita terbiasa memakai pisau dan garpu.",
        audioToSpeak = "吃西餐时我们习惯用刀和叉子。"
    ),

    Exercise(
        id = "u115_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 先 量 一下 这 张 桌子 的 长度",
        targetPinyin = "Qǐng xiān liáng yíxià zhè zhāng zhuōzi de chángdù",
        targetTranslation = "Tolong ukur dulu panjang meja ini.",
        options = listOf(
            "Tolong ukur dulu panjang meja ini.",
            "Tolong bersihkan dulu permukaan kursi kayu ini.",
            "Tolong pindahkan dulu rak buku besar di sudut itu.",
            "Tolong pilih warna taplak meja yang paling cerah."
        ),
        correctAnswer = "Tolong ukur dulu panjang meja ini.",
        audioToSpeak = "请先量一下这张桌子的长度。"
    ),

    Exercise(
        id = "u115_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "服务员 递 过来 一 把 干净 的 叉子",
        targetPinyin = "Fúwùyuán dì guòlái yì bǎ gānjìng de chāzi",
        targetTranslation = "Pelayan menyerahkan sebatang garpu yang bersih.",
        sentenceWithBlank = "Pelayan menyerahkan sebatang ________ yang bersih.",
        options = listOf("garpu", "payung", "kunci", "pena"),
        correctAnswer = "garpu",
        audioToSpeak = "服务员递过来一把干净的叉子。"
    ),

    Exercise(
        id = "u115_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "这条裙子的长度刚好适合你。",
        targetHanzi = "这 条 裙子 的 长度 刚好 适合 你",
        targetPinyin = "Zhè tiáo qúnzi de chángdù gānghǎo shìhé nǐ",
        wordChips = listOf("这:Zhè", "条:tiáo", "裙子:qúnzi", "的:de", "长度:chángdù", "刚好:gānghǎo", "适合:shìhé", "你:nǐ"),
        correctAnswer = "这,条,裙子,的,长度,刚好,适合,你",
        illustrationRes = 0,
        audioToSpeak = "这条裙子的长度刚好适合你。"
    ),

    Exercise(
        id = "u115_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di meja makan sudah disiapkan garpu dan piring bersih.",
        targetHanzi = "餐桌 上 放着 干净 的 叉子",
        targetPinyin = "Cānzhuō shang fàngzhe gānjìng de chāzi",
        wordChips = listOf("餐桌:Cānzhuō", "上:shang", "放着:fàngzhe", "干净:gānjìng", "的:de", "叉子:chāzi"),
        correctAnswer = "餐桌,上,放着,干净,的,叉子",
        audioToSpeak = "餐桌上放着干净的叉子。"
    )
)

val bab115Stage1Part2Exercises = listOf(
    Exercise(
        id = "u115_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橙子",
        targetPinyin = "chéngzi",
        targetTranslation = "jeruk manis",
        correctAnswer = "jeruk manis",
        audioToSpeak = "橙子",
        pictureOptions = listOf(
            PictureOption("u115_s1_p2_q1_o_1", "jeruk manis", "", R.drawable.art_food_cake, true),
            PictureOption("u115_s1_p2_q1_o_2", "secangkir teh", "", R.drawable.art_food_tea, false),
            PictureOption("u115_s1_p2_q1_o_3", "semangkuk mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u115_s1_p2_q1_o_4", "air putih", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u115_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风格",
        targetPinyin = "fēnggé",
        targetTranslation = "gaya khas",
        correctAnswer = "gaya khas",
        audioToSpeak = "风格",
        pictureOptions = listOf(
            PictureOption("u115_s1_p2_q2_o_1", "gaya khas", "", R.drawable.art_hobby_painting, true),
            PictureOption("u115_s1_p2_q2_o_2", "hujan deras", "", R.drawable.art_weather_rain, false),
            PictureOption("u115_s1_p2_q2_o_3", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u115_s1_p2_q2_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u115_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s1_p2_q3_1", "橙子", "chéngzi", "jeruk manis"),
            MatchPairItem("u115_s1_p2_q3_2", "风格", "fēnggé", "gaya khas"),
            MatchPairItem("u115_s1_p2_q3_3", "设计", "shèjì", "desain"),
            MatchPairItem("u115_s1_p2_q3_4", "新鲜", "xīnxiān", "segar")
        )
    ),

    Exercise(
        id = "u115_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jeruk manis",
        sentenceWithBlank = "橙子 (________)",
        targetHanzi = "橙子",
        targetPinyin = "chéngzi",
        correctAnswer = "chengzi",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "橙子"
    ),

    Exercise(
        id = "u115_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gaya khas",
        sentenceWithBlank = "风格 (________)",
        targetHanzi = "风格",
        targetPinyin = "fēnggé",
        correctAnswer = "fengge",
        keyboardKeys = listOf("f", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "风格"
    ),

    Exercise(
        id = "u115_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 季节 的 橙子 又 甜 又 多汁",
        targetPinyin = "Zhège jìjié de chéngzi yòu tián yòu duōzhī",
        targetTranslation = "Jeruk manis musim ini sangat manis dan berair.",
        options = listOf(
            "Jeruk manis musim ini sangat manis dan berair.",
            "Kopi panas pagi ini terasa cukup pahit dan harum.",
            "Roti panggang toko itu sangat lembut dan gurih.",
            "Sayuran segar pasar ini dijual dengan harga murah."
        ),
        correctAnswer = "Jeruk manis musim ini sangat manis dan berair.",
        audioToSpeak = "这个季节的橙子又甜又多汁。"
    ),

    Exercise(
        id = "u115_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 咖啡馆 的 装修 风格 非常 独特",
        targetPinyin = "Zhè jiā kāfēiguǎn de zhuāngxiū fēnggé fēicháng dútè",
        targetTranslation = "Gaya dekorasi kafe ini sangat unik.",
        options = listOf(
            "Gaya dekorasi kafe ini sangat unik.",
            "Lokasi pintu masuk gedung ini sangat strategis.",
            "Menu sarapan restoran ini sangat terjangkau.",
            "Jadwal buka perpustakaan ini sangat teratur."
        ),
        correctAnswer = "Gaya dekorasi kafe ini sangat unik.",
        audioToSpeak = "这家咖啡馆的装修风格非常独特。"
    ),

    Exercise(
        id = "u115_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每位 画家 都 有 自己 独特 的 风格",
        targetPinyin = "Měiwèi huàjiā dōu yǒu zìjǐ dútè de fēnggé",
        targetTranslation = "Setiap pelukis memiliki gaya khasnya sendiri.",
        sentenceWithBlank = "Setiap pelukis memiliki ________ khasnya sendiri.",
        options = listOf("gaya", "tiket", "sepatu", "jam"),
        correctAnswer = "gaya",
        audioToSpeak = "每位画家都有自己独特的风格。"
    ),

    Exercise(
        id = "u115_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat menyukai gaya tulisan penulis muda ini.",
        targetHanzi = "我 很 喜欢 这位 作家 的 风格",
        targetPinyin = "Wǒ hěn xǐhuan zhèwèi zuòjiā de fēnggé",
        wordChips = listOf("我:Wǒ", "很:hěn", "喜欢:xǐhuan", "这位:zhèwèi", "作家:zuòjiā", "的:de", "风格:fēnggé"),
        correctAnswer = "我,很,喜欢,这位,作家,的,风格",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢这位作家的风格。"
    ),

    Exercise(
        id = "u115_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membeli sekantong jeruk manis segar di pasar buah.",
        targetHanzi = "妈妈 买 了 一 袋 新鲜 橙子",
        targetPinyin = "Māma mǎi le yí dài xīnxiān chéngzi",
        wordChips = listOf("妈妈:Māma", "买:mǎi", "了:le", "一:yí", "袋:dài", "新鲜:xīnxiān", "橙子:chéngzi"),
        correctAnswer = "妈妈,买,了,一,袋,新鲜,橙子",
        audioToSpeak = "妈妈买了一袋新鲜橙子。"
    )
)
