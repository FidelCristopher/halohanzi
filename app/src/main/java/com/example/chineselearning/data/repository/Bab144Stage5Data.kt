package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 144 (New HSK 5) — Stage 5: 形状, 硬, 圆, 重量
val bab144Stage5Part1Exercises = listOf(
    Exercise(
        id = "u144_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形状",
        targetPinyin = "xíngzhuàng",
        targetTranslation = "bentuk (geometris)",
        correctAnswer = "bentuk (geometris)",
        audioToSpeak = "形状",
        pictureOptions = listOf(
            PictureOption("u144_s5_p1_q1_o_1", "bentuk (geometris)", "", R.drawable.art_hobby_painting, true),
            PictureOption("u144_s5_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u144_s5_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s5_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u144_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硬",
        targetPinyin = "yìng",
        targetTranslation = "keras / padat",
        correctAnswer = "keras / padat",
        audioToSpeak = "硬",
        pictureOptions = listOf(
            PictureOption("u144_s5_p1_q2_o_1", "keras / padat", "", R.drawable.art_fam_chair, true),
            PictureOption("u144_s5_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s5_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s5_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u144_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s5_p1_q3_1", "形状", "xíngzhuàng", "bentuk"),
            MatchPairItem("u144_s5_p1_q3_2", "硬", "yìng", "keras"),
            MatchPairItem("u144_s5_p1_q3_3", "石头", "shítou", "batu"),
            MatchPairItem("u144_s5_p1_q3_4", "云彩", "yúncai", "awan")
        )
    ),

    Exercise(
        id = "u144_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk (geometris)",
        sentenceWithBlank = "形状 (________)",
        targetHanzi = "形状",
        targetPinyin = "xíngzhuàng",
        correctAnswer = "xingzhuang",
        keyboardKeys = listOf("x", "i", "n", "g", "z", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "形状"
    ),

    Exercise(
        id = "u144_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keras / padat",
        sentenceWithBlank = "硬 (________)",
        targetHanzi = "硬",
        targetPinyin = "yìng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "硬"
    ),

    Exercise(
        id = "u144_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天上 的 白云 随 风 变幻 着 各种 各样 有趣 的 形状",
        targetPinyin = "Tiānshàng de báiyún suí fēng biànhuàn zhe gèzhǒng gèyàng yǒuqù de xíngzhuàng",
        targetTranslation = "Awan putih di langit berubah-ubah mengikuti angin membentuk aneka rupa yang menarik.",
        options = listOf(
            "Awan putih di langit berubah-ubah mengikuti angin membentuk aneka rupa yang menarik.",
            "Kereta cepat di jalur selatan melaju mulus menembus terowongan pegunungan.",
            "Penjual buah di pasar pagi menata jeruk dan apel dengan rapi di keranjang.",
            "Para pelajar di aula sekolah berlatih paduan suara menyambut hari kemerdekaan."
        ),
        correctAnswer = "Awan putih di langit berubah-ubah mengikuti angin membentuk aneka rupa yang menarik.",
        audioToSpeak = "天上的白云随风变幻着各种各样有趣的形状。"
    ),

    Exercise(
        id = "u144_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 天然 花岗岩 质地 非常 硬 常 被 用来 修建 桥梁",
        targetPinyin = "Zhè zhǒng tiānrán huāgāngyán zhìdì fēicháng yìng cháng bèi yònglái xiūjiàn qiáoliáng",
        targetTranslation = "Batu granit alami ini teksturnya sangat keras dan sering digunakan untuk membangun jembatan.",
        options = listOf(
            "Batu granit alami ini teksturnya sangat keras dan sering digunakan untuk membangun jembatan.",
            "Kain katun organik ini teksturnya sangat lembut dan nyaman dipakai saat cuaca panas.",
            "Teh melati pegunungan ini aromanya sangat harum dan cocok diminum di sore hari.",
            "Bantal tidur baru ini bahannya sangat empuk dan membuat istirahat malam lebih nyenyak."
        ),
        correctAnswer = "Batu granit alami ini teksturnya sangat keras dan sering digunakan untuk membangun jembatan.",
        audioToSpeak = "这种天然花岗岩质地非常硬常被用来修建桥梁。"
    ),

    Exercise(
        id = "u144_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "不同 树种 的 叶子 形状 各异 仔细 观察 特别 有意思",
        targetPinyin = "Bùtóng shùzhǒng de yèzi xíngzhuàng gèyì zǐxì guānchá tèbié yǒuyìsi",
        targetTranslation = "Bentuk daun dari berbagai jenis pohon berbeda-beda, sangat menarik jika diamati dengan teliti.",
        sentenceWithBlank = "________ daun dari berbagai jenis pohon berbeda-beda, sangat menarik jika diamati dengan teliti.",
        options = listOf("Bentuk", "Berat", "Ketebalan", "Platform"),
        correctAnswer = "Bentuk",
        audioToSpeak = "不同树种的叶子形状各异仔细观察特别有意思。"
    ),

    Exercise(
        id = "u144_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Batu kerikil ini sangat keras tetapi permukaannya halus.",
        targetHanzi = "这 块 石头 虽然 很 硬 但 很 光滑",
        targetPinyin = "Zhè kuài shítou suīrán hěn yìng dàn hěn guānghuá",
        wordChips = listOf("这:Zhè", "块:kuài", "石头:shítou", "虽然:suīrán", "很:hěn", "硬:yìng", "但:dàn", "很:hěn", "光滑:guānghuá"),
        correctAnswer = "这,块,石头,虽然,很,硬,但,很,光滑",
        illustrationRes = 0,
        audioToSpeak = "这块石头虽然很硬但很光滑。"
    ),

    Exercise(
        id = "u144_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap kepingan salju memiliki bentuk geometris yang unik.",
        targetHanzi = "每 片 雪花 都 有 独特 的 形状",
        targetPinyin = "Měi piàn xuěhuā dōu yǒu dútè de xíngzhuàng",
        wordChips = listOf("每:Měi", "片:piàn", "雪花:xuěhuā", "都:dōu", "有:yǒu", "独特:dútè", "的:de", "形状:xíngzhuàng"),
        correctAnswer = "每,片,雪花,都,有,独特,的,形状",
        audioToSpeak = "每片雪花都有独特的形状。"
    )
)

val bab144Stage5Part2Exercises = listOf(
    Exercise(
        id = "u144_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "圆",
        targetPinyin = "yuán",
        targetTranslation = "bulat / bundar",
        correctAnswer = "bulat / bundar",
        audioToSpeak = "圆",
        pictureOptions = listOf(
            PictureOption("u144_s5_p2_q1_o_1", "bulat / bundar", "", R.drawable.art_sun_morning, true),
            PictureOption("u144_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s5_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s5_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u144_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重量",
        targetPinyin = "zhòngliàng",
        targetTranslation = "berat / bobot",
        correctAnswer = "berat / bobot",
        audioToSpeak = "重量",
        pictureOptions = listOf(
            PictureOption("u144_s5_p2_q2_o_1", "berat / bobot", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u144_s5_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s5_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s5_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u144_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s5_p2_q3_1", "圆", "yuán", "bulat / bundar"),
            MatchPairItem("u144_s5_p2_q3_2", "重量", "zhòngliàng", "berat / bobot"),
            MatchPairItem("u144_s5_p2_q3_3", "月亮", "yuèliang", "bulan"),
            MatchPairItem("u144_s5_p2_q3_4", "行李", "xíngli", "bagasi / koper")
        )
    ),

    Exercise(
        id = "u144_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulat / bundar",
        sentenceWithBlank = "圆 (________)",
        targetHanzi = "圆",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "圆"
    ),

    Exercise(
        id = "u144_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat / bobot",
        sentenceWithBlank = "重量 (________)",
        targetHanzi = "重量",
        targetPinyin = "zhòngliàng",
        correctAnswer = "zhongliang",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "l", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "重量"
    ),

    Exercise(
        id = "u144_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "十五 的 月亮 又 大 又 圆 柔和 的 月光 照亮 了 整个 院子",
        targetPinyin = "Shíwǔ de yuèliang yòu dà yòu yuán róuhé de yuèguāng zhàoliàng le zhěnggè yuànzi",
        targetTranslation = "Bulan purnama sangat besar dan bulat, cahaya bulannya yang lembut menerangi seluruh halaman.",
        options = listOf(
            "Bulan purnama sangat besar dan bulat, cahaya bulannya yang lembut menerangi seluruh halaman.",
            "Sarapan pagi hari ini sangat sederhana dan bergizi, terdiri dari roti gandum dan susu hangat.",
            "Jalan setapak menuju air terjun sangat rindang dan sejuk, banyak wisatawan berjalan santai.",
            "Perpustakaan kota yang baru sangat luas dan terang, memudahkan pelajar mencari buku."
        ),
        correctAnswer = "Bulan purnama sangat besar dan bulat, cahaya bulannya yang lembut menerangi seluruh halaman.",
        audioToSpeak = "十五的月亮又大又圆柔和的月光照亮了整个院子。"
    ),

    Exercise(
        id = "u144_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "托运 行李 时 工作人员 会 先 称量 每个 箱子 的 重量",
        targetPinyin = "Tuōyùn xíngli shí gōngzuòrényuán huì xiān chēngliáng měigè xiāngzi de zhòngliàng",
        targetTranslation = "Saat menitipkan bagasi, petugas akan menimbang berat setiap koper terlebih dahulu.",
        options = listOf(
            "Saat menitipkan bagasi, petugas akan menimbang berat setiap koper terlebih dahulu.",
            "Saat memesan makanan di kafe, kasir akan menanyakan tingkat kemanisan minuman.",
            "Saat memasuki museum seni, pemandu akan membagikan panduan audio kepada pengunjung.",
            "Saat memulai latihan lari, pelatih akan memimpin gerakan pemanasan bersama tim."
        ),
        correctAnswer = "Saat menitipkan bagasi, petugas akan menimbang berat setiap koper terlebih dahulu.",
        audioToSpeak = "托运行李时工作人员会先称量每个箱子的重量。"
    ),

    Exercise(
        id = "u144_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 款 轻便 登山 帐篷 的 重量 不到 两 公斤 非常 好 携带",
        targetPinyin = "Zhè kuǎn qīngbiàn dēngshān zhàngpéng de zhòngliàng búdào liǎng gōngjīn fēicháng hǎo xiédài",
        targetTranslation = "Berat tenda pendakian ringan ini kurang dari dua kilogram sehingga sangat mudah dibawa.",
        sentenceWithBlank = "________ tenda pendakian ringan ini kurang dari dua kilogram sehingga sangat mudah dibawa.",
        options = listOf("Berat", "Bentuk", "Ketebalan", "Wilayah"),
        correctAnswer = "Berat",
        audioToSpeak = "这款轻便登山帐篷的重量不到两公斤非常好携带。"
    ),

    Exercise(
        id = "u144_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerikil di dasar sungai tergosok air hingga menjadi bulat halus.",
        targetHanzi = "河底 的 鹅卵石 被 水 冲 得 又 圆 又 滑",
        targetPinyin = "Hédǐ de éluǎnshí bèi shuǐ chōng de yòu yuán yòu huá",
        wordChips = listOf("河底:Hédǐ", "的:de", "鹅卵石:éluǎnshí", "被:bèi", "水:shuǐ", "冲:chōng", "得:de", "又:yòu", "圆:yuán", "又:yòu", "滑:huá"),
        correctAnswer = "河底,的,鹅卵石,被,水,冲,得,又,圆,又,滑",
        illustrationRes = 0,
        audioToSpeak = "河底的鹅卵石被水冲得又圆又滑。"
    ),

    Exercise(
        id = "u144_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berat koper ini tidak melebihi batas maksimum maskapai.",
        targetHanzi = "这 个 行李箱 的 重量 没有 超标",
        targetPinyin = "Zhè gè xínglixiāng de zhòngliàng méiyǒu chāobiāo",
        wordChips = listOf("这:Zhè", "个:gè", "行李箱:xínglixiāng", "的:de", "重量:zhòngliàng", "没有:méiyǒu", "超标:chāobiāo"),
        correctAnswer = "这,个,行李箱,的,重量,没有,超标",
        audioToSpeak = "这个行李箱的重量没有超标。"
    )
)
