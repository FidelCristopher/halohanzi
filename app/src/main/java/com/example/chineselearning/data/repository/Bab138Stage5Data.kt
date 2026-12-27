package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 138 (New HSK 5) — Stage 5: 拥抱, 种类, 种子, 种植
val bab138Stage5Part1Exercises = listOf(
    Exercise(
        id = "u138_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥抱",
        targetPinyin = "yōngbào",
        targetTranslation = "memeluk",
        correctAnswer = "memeluk",
        audioToSpeak = "拥抱",
        pictureOptions = listOf(
            PictureOption("u138_s5_p1_q1_o_1", "memeluk", "", R.drawable.art_rel_couple, true),
            PictureOption("u138_s5_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u138_s5_p1_q1_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u138_s5_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u138_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种类",
        targetPinyin = "zhǒnglèi",
        targetTranslation = "jenis / macam",
        correctAnswer = "jenis / macam",
        audioToSpeak = "种类",
        pictureOptions = listOf(
            PictureOption("u138_s5_p1_q2_o_1", "jenis / macam", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s5_p1_q2_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u138_s5_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u138_s5_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u138_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s5_p1_q3_1", "拥抱", "yōngbào", "memeluk"),
            MatchPairItem("u138_s5_p1_q3_2", "种类", "zhǒnglèi", "jenis / macam"),
            MatchPairItem("u138_s5_p1_q3_3", "自然", "zìrán", "alam"),
            MatchPairItem("u138_s5_p1_q3_4", "植物", "zhíwù", "tumbuhan")
        )
    ),

    Exercise(
        id = "u138_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeluk",
        sentenceWithBlank = "拥抱 (________)",
        targetHanzi = "拥抱",
        targetPinyin = "yōngbào",
        correctAnswer = "yongbao",
        keyboardKeys = listOf("y", "o", "n", "g", "b", "a", "e", "i", "u", "d", "h", "j"),
        audioToSpeak = "拥抱"
    ),

    Exercise(
        id = "u138_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenis / macam",
        sentenceWithBlank = "种类 (________)",
        targetHanzi = "种类",
        targetPinyin = "zhǒnglèi",
        correctAnswer = "zhonglei",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "l", "e", "i", "a", "u", "b", "d"),
        audioToSpeak = "种类"
    ),

    Exercise(
        id = "u138_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 走出 城市 去 郊外 拥抱 大自然 真是 太 放松 了",
        targetPinyin = "Zhōumò zǒuchū chéngshì qù jiāowài yōngbào dàzìrán zhēnshì tài fàngsōng le",
        targetTranslation = "Akhir pekan keluar dari kota menuju pinggiran untuk memeluk alam sungguh sangat menenangkan.",
        options = listOf(
            "Akhir pekan keluar dari kota menuju pinggiran untuk memeluk alam sungguh sangat menenangkan.",
            "Pagi hari menyusun jadwal kerja dengan rapi membuat seluruh tugas selesai tepat waktu.",
            "Siang hari makan sayur segar dan buah lokal membantu tubuh tetap bertenaga.",
            "Malam hari membaca buku favorit sambil minum susu hangat membuat tidur lebih nyenyak."
        ),
        correctAnswer = "Akhir pekan keluar dari kota menuju pinggiran untuk memeluk alam sungguh sangat menenangkan.",
        audioToSpeak = "周末走出城市去郊外拥抱大自然真是太放松了。"
    ),

    Exercise(
        id = "u138_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 植物园 里 收集 了 上 千 种 不同 种类 的 花草",
        targetPinyin = "Zhè zuò zhíwùyuán lǐ shōují le shàng qiān zhǒng bùtóng zhǒnglèi de huācǎo",
        targetTranslation = "Kebun raya ini mengoleksi ribuan jenis tanaman hias dan bunga yang berbeda.",
        options = listOf(
            "Kebun raya ini mengoleksi ribuan jenis tanaman hias dan bunga yang berbeda.",
            "Toko buku ini menyediakan ruang baca anak yang nyaman dengan karpet empuk.",
            "Restoran ini membuka cabang baru di dekat stasiun kereta cepat bulan depan.",
            "Museum ini menyimpan ribuan foto lama yang merekam perkembangan kota sejak dulu."
        ),
        correctAnswer = "Kebun raya ini mengoleksi ribuan jenis tanaman hias dan bunga yang berbeda.",
        audioToSpeak = "这座植物园里收集了上千种不同种类的花草。"
    ),

    Exercise(
        id = "u138_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "超市 水果区 的 水果 种类 繁多 令人 挑花 了 眼",
        targetPinyin = "Chāoshì shuǐguǒqū de shuǐguǒ zhǒnglèi fánduō lìngrén tiāohuā le yǎn",
        targetTranslation = "Jenis buah di bagian buah supermarket sangat beragam sampai membuat bingung memilih.",
        sentenceWithBlank = "________ buah di bagian buah supermarket sangat beragam sampai membuat bingung memilih.",
        options = listOf("Jenis", "Benih", "Kayu", "Shio"),
        correctAnswer = "Jenis",
        audioToSpeak = "超市水果区的水果种类繁多令人挑花了眼。"
    ),

    Exercise(
        id = "u138_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu tersenyum hangat dan memeluk anak yang baru pulang dari luar kota.",
        targetHanzi = "妈妈 微笑 着 拥抱 了 回家 的 孩子",
        targetPinyin = "Māma wēixiào zhe yōngbào le huíjiā de háizi",
        wordChips = listOf("妈妈:Māma", "微笑:wēixiào", "着:zhe", "拥抱:yōngbào", "了:le", "回家:huíjiā", "的:de", "孩子:háizi"),
        correctAnswer = "妈妈,微笑,着,拥抱,了,回家,的,孩子",
        illustrationRes = 0,
        audioToSpeak = "妈妈微笑着拥抱了回家的孩子。"
    ),

    Exercise(
        id = "u138_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jenis tumbuhan di hutan hujan tropis sangat kaya dan beragam.",
        targetHanzi = "热带 雨林 里 的 植物 种类 非常 丰富",
        targetPinyin = "Rèdài yǔlín lǐ de zhíwù zhǒnglèi fēicháng fēngfù",
        wordChips = listOf("热带:Rèdài", "雨林:yǔlín", "里:lǐ", "的:de", "植物:zhíwù", "种类:zhǒnglèi", "非常:fēicháng", "丰富:fēngfù"),
        correctAnswer = "热带,雨林,里,的,植物,种类,非常,丰富",
        audioToSpeak = "热带雨林里的植物种类非常丰富。"
    )
)

val bab138Stage5Part2Exercises = listOf(
    Exercise(
        id = "u138_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种子",
        targetPinyin = "zhǒngzi",
        targetTranslation = "benih / biji",
        correctAnswer = "benih / biji",
        audioToSpeak = "种子",
        pictureOptions = listOf(
            PictureOption("u138_s5_p2_q1_o_1", "benih / biji", "", R.drawable.art_food_rice, true),
            PictureOption("u138_s5_p2_q1_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u138_s5_p2_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u138_s5_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u138_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种植",
        targetPinyin = "zhòngzhí",
        targetTranslation = "menanam / bercocok tanam",
        correctAnswer = "menanam / bercocok tanam",
        audioToSpeak = "种植",
        pictureOptions = listOf(
            PictureOption("u138_s5_p2_q2_o_1", "menanam / bercocok tanam", "", R.drawable.art_nature_flower, true),
            PictureOption("u138_s5_p2_q2_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u138_s5_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u138_s5_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u138_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u138_s5_p2_q3_1", "种子", "zhǒngzi", "benih / biji"),
            MatchPairItem("u138_s5_p2_q3_2", "种植", "zhòngzhí", "menanam"),
            MatchPairItem("u138_s5_p2_q3_3", "发芽", "fāyá", "bertunas"),
            MatchPairItem("u138_s5_p2_q3_4", "蔬菜", "shūcài", "sayuran")
        )
    ),

    Exercise(
        id = "u138_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benih / biji",
        sentenceWithBlank = "种子 (________)",
        targetHanzi = "种子",
        targetPinyin = "zhǒngzi",
        correctAnswer = "zhongzi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "b", "d", "j"),
        audioToSpeak = "种子"
    ),

    Exercise(
        id = "u138_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanam / bercocok tanam",
        sentenceWithBlank = "种植 (________)",
        targetHanzi = "种植",
        targetPinyin = "zhòngzhí",
        correctAnswer = "zhongzhi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "i", "a", "e", "u", "b", "d", "j"),
        audioToSpeak = "种植"
    ),

    Exercise(
        id = "u138_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 播 下 一 颗 小小 的 种子 秋天 就 会 收获 希望",
        targetPinyin = "Chūntiān bō xià yì kē xiǎoxiǎo de zhǒngzi qiūtiān jiù huì shōuhuò xīwàng",
        targetTranslation = "Menabur sebutir benih kecil di musim semi, pada musim gugur akan menuai harapan.",
        options = listOf(
            "Menabur sebutir benih kecil di musim semi, pada musim gugur akan menuai harapan.",
            "Membaca satu bab buku setiap malam, dalam setahun kita akan menamatkan banyak karya.",
            "Menabung sedikit demi sedikit setiap bulan, lama-kelamaan tabungan akan terkumpul banyak.",
            "Berlatih berbicara sedikit setiap hari, kemampuan bahasa Mandarin akan meningkat pesat."
        ),
        correctAnswer = "Menabur sebutir benih kecil di musim semi, pada musim gugur akan menuai harapan.",
        audioToSpeak = "春天播下一颗小小的种子秋天就会收获希望。"
    ),

    Exercise(
        id = "u138_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 山坡 气候 温和 非常 适合 种植 高山 绿茶",
        targetPinyin = "Zhè piàn shānpō qìhòu wēnhé fēicháng shìhé zhòngzhí gāoshān lǜchá",
        targetTranslation = "Lereng bukit ini beriklim sejuk dan sangat cocok untuk menanam teh hijau pegunungan.",
        options = listOf(
            "Lereng bukit ini beriklim sejuk dan sangat cocok untuk menanam teh hijau pegunungan.",
            "Ruang belajar ini pencahayaannya terang dan sangat nyaman untuk mengerjakan tugas.",
            "Sepatu lari ini solnya empuk dan sangat cocok dipakai berolahraga di lintasan.",
            "Jaket ringan ini tahan angin dan sangat praktis dibawa saat bepergian ke luar kota."
        ),
        correctAnswer = "Lereng bukit ini beriklim sejuk dan sangat cocok untuk menanam teh hijau pegunungan.",
        audioToSpeak = "这片山坡气候温和非常适合种植高山绿茶。"
    ),

    Exercise(
        id = "u138_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "社区 鼓励 居民 在 阳台 上 种植 绿植 装点 绿色 家园",
        targetPinyin = "Shèqū gǔlì jūmín zài yángtái shàng zhòngzhí lǜzhí zhuāngdiǎn lǜsè jiāyuán",
        targetTranslation = "Komunitas mendorong warga menanam tanaman hijau di balkon untuk mempercantik rumah hijau.",
        sentenceWithBlank = "Komunitas mendorong warga ________ tanaman hijau di balkon untuk mempercantik rumah hijau.",
        options = listOf("menanam", "begadang", "memeluk", "menyumbang"),
        correctAnswer = "menanam",
        audioToSpeak = "社区鼓励居民在阳台上种植绿植装点绿色家园。"
    ),

    Exercise(
        id = "u138_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah disiram air hujan, benih-benih itu mulai bertunas.",
        targetHanzi = "浇 了 雨水 后 种子 开始 发芽 了",
        targetPinyin = "Jiāo le yǔshuǐ hòu zhǒngzi kāishǐ fāyá le",
        wordChips = listOf("浇:Jiāo", "了:le", "雨水:yǔshuǐ", "后:hòu", "种子:zhǒngzi", "开始:kāishǐ", "发芽:fāyá", "了:le"),
        correctAnswer = "浇,了,雨水,后,种子,开始,发芽,了",
        illustrationRes = 0,
        audioToSpeak = "浇了雨水后种子开始发芽了。"
    ),

    Exercise(
        id = "u138_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desa ini menanam berbagai sayuran organik yang segar dan sehat.",
        targetHanzi = "这个 村子 种植 了 许多 有机 蔬菜",
        targetPinyin = "Zhège cūnzi zhòngzhí le xǔduō yǒujī shūcài",
        wordChips = listOf("这个:Zhège", "村子:cūnzi", "种植:zhòngzhí", "了:le", "许多:xǔduō", "有机:yǒujī", "蔬菜:shūcài"),
        correctAnswer = "这个,村子,种植,了,许多,有机,蔬菜",
        audioToSpeak = "这个村子种植了许多有机蔬菜。"
    )
)
