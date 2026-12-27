package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 144 (New HSK 5) — Stage 2: 地下, 厚度, 颗, 平台
val bab144Stage2Part1Exercises = listOf(
    Exercise(
        id = "u144_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地下",
        targetPinyin = "dìxià",
        targetTranslation = "bawah tanah",
        correctAnswer = "bawah tanah",
        audioToSpeak = "地下",
        pictureOptions = listOf(
            PictureOption("u144_s2_p1_q1_o_1", "bawah tanah", "", R.drawable.art_pos_down, true),
            PictureOption("u144_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u144_s2_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u144_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u144_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厚度",
        targetPinyin = "hòudù",
        targetTranslation = "ketebalan",
        correctAnswer = "ketebalan",
        audioToSpeak = "厚度",
        pictureOptions = listOf(
            PictureOption("u144_s2_p1_q2_o_1", "ketebalan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u144_s2_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u144_s2_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u144_s2_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u144_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s2_p1_q3_1", "地下", "dìxià", "bawah tanah"),
            MatchPairItem("u144_s2_p1_q3_2", "厚度", "hòudù", "ketebalan"),
            MatchPairItem("u144_s2_p1_q3_3", "矿产", "kuàngchǎn", "mineral"),
            MatchPairItem("u144_s2_p1_q3_4", "冰层", "bīngcéng", "lapisan es")
        )
    ),

    Exercise(
        id = "u144_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bawah tanah",
        sentenceWithBlank = "地下 (________)",
        targetHanzi = "地下",
        targetPinyin = "dìxià",
        correctAnswer = "dixia",
        keyboardKeys = listOf("d", "i", "x", "a", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "地下"
    ),

    Exercise(
        id = "u144_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketebalan",
        sentenceWithBlank = "厚度 (________)",
        targetHanzi = "厚度",
        targetPinyin = "hòudù",
        correctAnswer = "houdu",
        keyboardKeys = listOf("h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "厚度"
    ),

    Exercise(
        id = "u144_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 现代 城市 修建 了 四通八达 的 地下 铁路 网络",
        targetPinyin = "Zhè zuò xiàndài chéngshì xiūjiàn le sìtōngbādá de dìxià tiělù wǎngluò",
        targetTranslation = "Kota modern ini membangun jaringan kereta bawah tanah yang terhubung ke segala penjuru.",
        options = listOf(
            "Kota modern ini membangun jaringan kereta bawah tanah yang terhubung ke segala penjuru.",
            "Desa pegunungan ini terkenal dengan perkebunan teh hijau yang luas dan asri.",
            "Perpustakaan universitas ini menyediakan ribuan jurnal ilmiah digital bagi mahasiswa.",
            "Pasar tradisional ini selalu ramai pembeli sejak matahari belum terbit setiap pagi."
        ),
        correctAnswer = "Kota modern ini membangun jaringan kereta bawah tanah yang terhubung ke segala penjuru.",
        audioToSpeak = "这座现代城市修建了四通八达的地下铁路网络。"
    ),

    Exercise(
        id = "u144_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科考 队员 正在 测量 湖面 冰层 的 厚度 以 确保 冰上 安全",
        targetPinyin = "Kēkǎo duìyuán zhèngzài cèliáng húmiàn bīngcéng de hòudù yǐ quèbǎo bīngshàng ānquán",
        targetTranslation = "Tim peneliti sedang mengukur ketebalan lapisan es permukaan danau untuk memastikan keselamatan.",
        options = listOf(
            "Tim peneliti sedang mengukur ketebalan lapisan es permukaan danau untuk memastikan keselamatan.",
            "Tim koki sedang menyiapkan hidangan makan malam spesial untuk tamu festival budaya.",
            "Tim relawan sedang membagikan bibit pohon buah kepada warga di balai komunitas.",
            "Tim atlet sedang melakukan peregangan ringan di pinggir lapangan sebelum berlari."
        ),
        correctAnswer = "Tim peneliti sedang mengukur ketebalan lapisan es permukaan danau untuk memastikan keselamatan.",
        audioToSpeak = "科考队员正在测量湖面冰层的厚度以确保冰上安全。"
    ),

    Exercise(
        id = "u144_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 块 实木 桌板 的 厚度 足足 有 五 厘米 非常 结实",
        targetPinyin = "Zhè kuài shímù zhuōbǎn de hòudù zúzú yǒu wǔ límǐ fēicháng jiēshi",
        targetTranslation = "Ketebalan papan meja kayu solid ini penuh lima sentimeter, sangat kokoh.",
        sentenceWithBlank = "________ papan meja kayu solid ini penuh lima sentimeter, sangat kokoh.",
        options = listOf("Ketebalan", "Berat", "Bentuk", "Ciri"),
        correctAnswer = "Ketebalan",
        audioToSpeak = "这块实木桌板的厚度足足有五厘米非常结实。"
    ),

    Exercise(
        id = "u144_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air bawah tanah di daerah ini sangat jernih dan kaya mineral.",
        targetHanzi = "这里 的 地下 水质 非常 清澈",
        targetPinyin = "Zhèlǐ de dìxià shuǐzhì fēicháng qīngchè",
        wordChips = listOf("这里:Zhèlǐ", "的:de", "地下:dìxià", "水质:shuǐzhì", "非常:fēicháng", "清澈:qīngchè"),
        correctAnswer = "这里,的,地下,水质,非常,清澈",
        illustrationRes = 0,
        audioToSpeak = "这里的地下水质非常清澈。"
    ),

    Exercise(
        id = "u144_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketebalan salju di jalan semalam mencapai sepuluh sentimeter.",
        targetHanzi = "昨晚 积雪 的 厚度 达到 十 厘米",
        targetPinyin = "Zuówǎn jīxuě de hòudù dádào shí límǐ",
        wordChips = listOf("昨晚:Zuówǎn", "积雪:jīxuě", "的:de", "厚度:hòudù", "达到:dádào", "十:shí", "厘米:límǐ"),
        correctAnswer = "昨晚,积雪,的,厚度,达到,十,厘米",
        audioToSpeak = "昨晚积雪的厚度达到十厘米。"
    )
)

val bab144Stage2Part2Exercises = listOf(
    Exercise(
        id = "u144_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "颗",
        targetPinyin = "kē",
        targetTranslation = "butir / buah (kata bantu benda kecil bulat)",
        correctAnswer = "butir / buah (kata bantu benda kecil bulat)",
        audioToSpeak = "颗",
        pictureOptions = listOf(
            PictureOption("u144_s2_p2_q1_o_1", "butir / buah (kata bantu benda kecil bulat)", "", R.drawable.art_food_rice, true),
            PictureOption("u144_s2_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s2_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s2_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u144_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平台",
        targetPinyin = "píngtái",
        targetTranslation = "platform / anjungan",
        correctAnswer = "platform / anjungan",
        audioToSpeak = "平台",
        pictureOptions = listOf(
            PictureOption("u144_s2_p2_q2_o_1", "platform / anjungan", "", R.drawable.art_digi_internet, true),
            PictureOption("u144_s2_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s2_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s2_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u144_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s2_p2_q3_1", "颗", "kē", "butir / buah"),
            MatchPairItem("u144_s2_p2_q3_2", "平台", "píngtái", "platform / anjungan"),
            MatchPairItem("u144_s2_p2_q3_3", "星星", "xīngxing", "bintang"),
            MatchPairItem("u144_s2_p2_q3_4", "交流", "jiāoliú", "pertukaran / komunikasi")
        )
    ),

    Exercise(
        id = "u144_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "butir / buah (kata bantu benda kecil bulat)",
        sentenceWithBlank = "颗 (________)",
        targetHanzi = "颗",
        targetPinyin = "kē",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "颗"
    ),

    Exercise(
        id = "u144_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "platform / anjungan",
        sentenceWithBlank = "平台 (________)",
        targetHanzi = "平台",
        targetPinyin = "píngtái",
        correctAnswer = "pingtai",
        keyboardKeys = listOf("p", "i", "n", "g", "t", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "平台"
    ),

    Exercise(
        id = "u144_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晴朗 的 夜空 中 闪烁 着 一 颗 颗 明亮 的 星星",
        targetPinyin = "Qínglǎng de yèkōng zhōng shǎnshuò zhe yì kē kē míngliàng de xīngxing",
        targetTranslation = "Di langit malam yang cerah berkelap-kelip butiran bintang yang terang benderang.",
        options = listOf(
            "Di langit malam yang cerah berkelap-kelip butiran bintang yang terang benderang.",
            "Di taman kota pada pagi hari banyak warga bersepeda mengelilingi danau.",
            "Di ruang kelas bahasa Mandarin para siswa berlatih menulis aksara dengan tekun.",
            "Di pasar buah sore ini ibu membeli dua kilogram jeruk manis untuk keluarga."
        ),
        correctAnswer = "Di langit malam yang cerah berkelap-kelip butiran bintang yang terang benderang.",
        audioToSpeak = "晴朗的夜空中闪烁着一颗颗明亮的星星。"
    ),

    Exercise(
        id = "u144_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 在线 学习 平台 为 大家 提供 了 丰富 的 科普 课程",
        targetPinyin = "Zhè gè zàixiàn xuéxí píngtái wèi dàjiā tígōng le fēngfù de kēpǔ kèchéng",
        targetTranslation = "Platform belajar daring ini menyediakan beragam kursus sains populer bagi semua orang.",
        options = listOf(
            "Platform belajar daring ini menyediakan beragam kursus sains populer bagi semua orang.",
            "Restoran keluarga ini menyajikan sup hangat dan tumisan segar setiap hari.",
            "Stasiun kereta cepat ini terhubung langsung dengan jalur bus menuju bandara.",
            "Taman nasional ini memiliki jembatan kayu yang membentang di atas lembah hijau."
        ),
        correctAnswer = "Platform belajar daring ini menyediakan beragam kursus sains populer bagi semua orang.",
        audioToSpeak = "这个在线学习平台为大家提供了丰富的科普课程。"
    ),

    Exercise(
        id = "u144_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 在 海滩 上 捡 到 了 一 颗 晶莹 剔透 的 圆 石子",
        targetPinyin = "Tā zài hǎitān shàng jiǎn dào le yì kē jīngyíng tītòu de yuán shízi",
        targetTranslation = "Ia memungut sebutir kerikil bulat yang bening berkilau di tepi pantai.",
        sentenceWithBlank = "Ia memungut ________ kerikil bulat yang bening berkilau di tepi pantai.",
        options = listOf("sebutir", "platform", "ketebalan", "balon"),
        correctAnswer = "sebutir",
        audioToSpeak = "她在海滩上捡到了一颗晶莹剔透的圆石子。"
    ),

    Exercise(
        id = "u144_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anjungan pandang di lereng bukit ini menghadap langsung ke laut.",
        targetHanzi = "山腰 的 观景 平台 正 对着 大海",
        targetPinyin = "Shānyāo de guānjǐng píngtái zhèng duìzhe dàhǎi",
        wordChips = listOf("山腰:Shānyāo", "的:de", "观景:guānjǐng", "平台:píngtái", "正:zhèng", "对着:duìzhe", "大海:dàhǎi"),
        correctAnswer = "山腰,的,观景,平台,正,对着,大海",
        illustrationRes = 0,
        audioToSpeak = "山腰的观景平台正对着大海。"
    ),

    Exercise(
        id = "u144_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja terdapat sebutir mutiara putih yang berkilau.",
        targetHanzi = "盒子 里 放着 一 颗 白色 珍珠",
        targetPinyin = "Hézi lǐ fàngzhe yì kē báisè zhēnzhū",
        wordChips = listOf("盒子:Hézi", "里:lǐ", "放着:fàngzhe", "一:yì", "颗:kē", "白色:báisè", "珍珠:zhēnzhū"),
        correctAnswer = "盒子,里,放着,一,颗,白色,珍珠",
        audioToSpeak = "盒子里放着一颗白色珍珠。"
    )
)
