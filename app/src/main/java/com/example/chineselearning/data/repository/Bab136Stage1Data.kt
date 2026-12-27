package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 136 (New HSK 5) — Stage 1: 充满, 洞, 海关, 海鲜
val bab136Stage1Part1Exercises = listOf(
    Exercise(
        id = "u136_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充满",
        targetPinyin = "chōngmǎn",
        targetTranslation = "penuh dengan",
        correctAnswer = "penuh dengan",
        audioToSpeak = "充满",
        pictureOptions = listOf(
            PictureOption("u136_s1_p1_q1_o_1", "penuh dengan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u136_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u136_s1_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s1_p1_q1_o_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u136_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洞",
        targetPinyin = "dòng",
        targetTranslation = "gua / lubang",
        correctAnswer = "gua / lubang",
        audioToSpeak = "洞",
        pictureOptions = listOf(
            PictureOption("u136_s1_p1_q2_o_1", "gua / lubang", "", R.drawable.art_tour_travel, true),
            PictureOption("u136_s1_p1_q2_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s1_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s1_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u136_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s1_p1_q3_1", "充满", "chōngmǎn", "penuh dengan"),
            MatchPairItem("u136_s1_p1_q3_2", "洞", "dòng", "gua / lubang"),
            MatchPairItem("u136_s1_p1_q3_3", "山洞", "shāndòng", "gua gunung"),
            MatchPairItem("u136_s1_p1_q3_4", "希望", "xīwàng", "harapan")
        )
    ),

    Exercise(
        id = "u136_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penuh dengan",
        sentenceWithBlank = "充满 (________)",
        targetHanzi = "充满",
        targetPinyin = "chōngmǎn",
        correctAnswer = "chongman",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "m", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "充满"
    ),

    Exercise(
        id = "u136_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gua / lubang",
        sentenceWithBlank = "洞 (________)",
        targetHanzi = "洞",
        targetPinyin = "dòng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "洞"
    ),

    Exercise(
        id = "u136_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 的 山谷 里 充满 了 新鲜 的 草木 清香",
        targetPinyin = "Qīngchén de shāngǔ lǐ chōngmǎn le xīnxiān de cǎomù qīngxiāng",
        targetTranslation = "Lembah pegunungan di pagi buta dipenuhi aroma segar pepohonan dan rumput.",
        options = listOf(
            "Lembah pegunungan di pagi buta dipenuhi aroma segar pepohonan dan rumput.",
            "Ruang rapat di lantai tiga dilengkapi layar proyektor yang sangat jernih.",
            "Stasiun kereta cepat di pinggir kota mulai ramai sejak pukul enam pagi.",
            "Toko roti di seberang jalan menjual kue hangat buatan sendiri setiap hari."
        ),
        correctAnswer = "Lembah pegunungan di pagi buta dipenuhi aroma segar pepohonan dan rumput.",
        audioToSpeak = "清晨的山谷里充满了新鲜的草木清香。"
    ),

    Exercise(
        id = "u136_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山脚 下 有 一 个 天然 石 洞 里面 夏天 非常 凉快",
        targetPinyin = "Shānjiǎo xià yǒu yí gè tiānrán shí dòng lǐmiàn xiàtiān fēicháng liángkuai",
        targetTranslation = "Di kaki gunung ada sebuah gua batu alami, di dalamnya sangat sejuk saat musim panas.",
        options = listOf(
            "Di kaki gunung ada sebuah gua batu alami, di dalamnya sangat sejuk saat musim panas.",
            "Di depan sekolah ada sebuah toko buku kecil yang menjual kamus bahasa Mandarin.",
            "Di tengah taman kota ada sebuah lapangan basket yang ramai setiap sore hari.",
            "Di sebelah kantor pos ada sebuah kedai teh hangat yang nyaman untuk berbincang."
        ),
        correctAnswer = "Di kaki gunung ada sebuah gua batu alami, di dalamnya sangat sejuk saat musim panas.",
        audioToSpeak = "山脚下有一个天然石洞里面夏天非常凉快。"
    ),

    Exercise(
        id = "u136_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 片 广袤 的 大自然 充满 了 令人 惊叹 的 生机",
        targetPinyin = "Zhè piàn guǎngmào de dàzìrán chōngmǎn le lìngrén jīngtàn de shēngjī",
        targetTranslation = "Alam yang luas ini dipenuhi vitalitas kehidupan yang menakjubkan.",
        sentenceWithBlank = "Alam yang luas ini ________ vitalitas kehidupan yang menakjubkan.",
        options = listOf("dipenuhi", "menggigit", "menggunting", "berkonsultasi"),
        correctAnswer = "dipenuhi",
        audioToSpeak = "这片广袤的大自然充满了令人惊叹的生机。"
    ),

    Exercise(
        id = "u136_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah kecil di tepi danau ini penuh dengan tawa ceria.",
        targetHanzi = "湖边 的 小屋 充满 了 欢声笑语",
        targetPinyin = "Húbiān de xiǎowū chōngmǎn le huānshēngxiàoyǔ",
        wordChips = listOf("湖边:Húbiān", "的:de", "小屋:xiǎowū", "充满:chōngmǎn", "了:le", "欢声笑语:huānshēngxiàoyǔ"),
        correctAnswer = "湖边,的,小屋,充满,了,欢声笑语",
        illustrationRes = 0,
        audioToSpeak = "湖边的小屋充满了欢声笑语。"
    ),

    Exercise(
        id = "u136_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baju lamaku berlubang kecil sehingga perlu dijahit.",
        targetHanzi = "旧 衣服 上 破 了 一 个 小 洞",
        targetPinyin = "Jiù yīfu shàng pò le yí gè xiǎo dòng",
        wordChips = listOf("旧:Jiù", "衣服:yīfu", "上:shàng", "破:pò", "了:le", "一:yí", "个:gè", "小:xiǎo", "洞:dòng"),
        correctAnswer = "旧,衣服,上,破,了,一,个,小,洞",
        audioToSpeak = "旧衣服上破了一个小洞。"
    )
)

val bab136Stage1Part2Exercises = listOf(
    Exercise(
        id = "u136_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海关",
        targetPinyin = "hǎiguān",
        targetTranslation = "bea cukai",
        correctAnswer = "bea cukai",
        audioToSpeak = "海关",
        pictureOptions = listOf(
            PictureOption("u136_s1_p2_q1_o_1", "bea cukai", "", R.drawable.art_tour_passport, true),
            PictureOption("u136_s1_p2_q1_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s1_p2_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u136_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海鲜",
        targetPinyin = "hǎixiān",
        targetTranslation = "makanan laut / seafood",
        correctAnswer = "makanan laut / seafood",
        audioToSpeak = "海鲜",
        pictureOptions = listOf(
            PictureOption("u136_s1_p2_q2_o_1", "makanan laut / seafood", "", R.drawable.art_food_restaurant, true),
            PictureOption("u136_s1_p2_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u136_s1_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u136_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s1_p2_q3_1", "海关", "hǎiguān", "bea cukai"),
            MatchPairItem("u136_s1_p2_q3_2", "海鲜", "hǎixiān", "makanan laut"),
            MatchPairItem("u136_s1_p2_q3_3", "机场", "jīchǎng", "bandara"),
            MatchPairItem("u136_s1_p2_q3_4", "新鲜", "xīnxiān", "segar")
        )
    ),

    Exercise(
        id = "u136_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bea cukai",
        sentenceWithBlank = "海关 (________)",
        targetHanzi = "海关",
        targetPinyin = "hǎiguān",
        correctAnswer = "haiguan",
        keyboardKeys = listOf("h", "a", "i", "g", "u", "n", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "海关"
    ),

    Exercise(
        id = "u136_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan laut / seafood",
        sentenceWithBlank = "海鲜 (________)",
        targetHanzi = "海鲜",
        targetPinyin = "hǎixiān",
        correctAnswer = "haixian",
        keyboardKeys = listOf("h", "a", "i", "x", "n", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "海鲜"
    ),

    Exercise(
        id = "u136_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "入境 通过 海关 时 请 提前 准备 好 护照 和 申报单",
        targetPinyin = "Rùjìng tōngguò hǎiguān shí qǐng tíqián zhǔnbèi hǎo hùzhào hé shēnbàodān",
        targetTranslation = "Saat melewati bea cukai kedatangan, harap siapkan paspor dan formulir deklarasi terlebih dahulu.",
        options = listOf(
            "Saat melewati bea cukai kedatangan, harap siapkan paspor dan formulir deklarasi terlebih dahulu.",
            "Saat berkunjung ke kebun raya, pengunjung dapat menyewa sepeda di gerbang utama.",
            "Saat makan malam di restoran keluarga, kami memesan sup hangat dan sayuran tumis.",
            "Saat belajar di perpustakaan, mahasiswa diimbau menjaga suara tetap pelan."
        ),
        correctAnswer = "Saat melewati bea cukai kedatangan, harap siapkan paspor dan formulir deklarasi terlebih dahulu.",
        audioToSpeak = "入境通过海关时请提前准备好护照和申报单。"
    ),

    Exercise(
        id = "u136_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 海滨 城市 的 夜市 海鲜 既 新鲜 又 实惠",
        targetPinyin = "Zhè zuò hǎibīn chéngshì de yèshì hǎixiān jì xīnxiān yòu shíhuì",
        targetTranslation = "Makanan laut di pasar malam kota pesisir ini segar sekaligus terjangkau harganya.",
        options = listOf(
            "Makanan laut di pasar malam kota pesisir ini segar sekaligus terjangkau harganya.",
            "Koleksi buku di perpustakaan daerah ini sangat lengkap dan mudah dicari.",
            "Pemandangan matahari terbit di puncak gunung ini sangat indah dan memukau.",
            "Layanan kereta bawah tanah di ibu kota ini sangat cepat dan tepat waktu."
        ),
        correctAnswer = "Makanan laut di pasar malam kota pesisir ini segar sekaligus terjangkau harganya.",
        audioToSpeak = "这座海滨城市的夜市海鲜既新鲜又实惠。"
    ),

    Exercise(
        id = "u136_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 去 海边 旅游 那 天 晚上 吃 了 一 顿 丰盛 的 海鲜",
        targetPinyin = "Wǒmen qù hǎibiān lǚyóu nà tiān wǎnshang chī le yí dùn fēngshèng de hǎixiān",
        targetTranslation = "Malam hari saat berwisata ke pantai, kami menyantap hidangan makanan laut yang melimpah.",
        sentenceWithBlank = "Malam hari saat berwisata ke pantai, kami menyantap hidangan ________ yang melimpah.",
        options = listOf("makanan laut", "bea cukai", "gurun", "pasir"),
        correctAnswer = "makanan laut",
        audioToSpeak = "我们去海边旅游那天晚上吃了一顿丰盛的海鲜。"
    ),

    Exercise(
        id = "u136_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Petugas bea cukai memeriksa barang bawaan penumpang dengan teliti.",
        targetHanzi = "海关 人员 仔细 检查 旅客 行李",
        targetPinyin = "Hǎiguān rényuán zǐxì jiǎnchá lǚkè xíngli",
        wordChips = listOf("海关:Hǎiguān", "人员:rényuán", "仔细:zǐxì", "检查:jiǎnchá", "旅客:lǚkè", "行李:xíngli"),
        correctAnswer = "海关,人员,仔细,检查,旅客,行李",
        illustrationRes = 0,
        audioToSpeak = "海关人员仔细检查旅客行李。"
    ),

    Exercise(
        id = "u136_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman saya alergi terhadap makanan laut sehingga tidak makan udang.",
        targetHanzi = "我 朋友 对 海鲜 过敏 不能 吃 虾",
        targetPinyin = "Wǒ péngyou duì hǎixiān guòmǐn bùnéng chī xiā",
        wordChips = listOf("我:Wǒ", "朋友:péngyou", "对:duì", "海鲜:hǎixiān", "过敏:guòmǐn", "不能:bùnéng", "吃:chī", "虾:xiā"),
        correctAnswer = "我,朋友,对,海鲜,过敏,不能,吃,虾",
        audioToSpeak = "我朋友对海鲜过敏不能吃虾。"
    )
)
