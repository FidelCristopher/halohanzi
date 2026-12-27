package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 144 (New HSK 5) — Stage 4: 团, 外形, 物质, 形式
val bab144Stage4Part1Exercises = listOf(
    Exercise(
        id = "u144_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "团",
        targetPinyin = "tuán",
        targetTranslation = "gumpalan / rombongan / bulat",
        correctAnswer = "gumpalan / rombongan / bulat",
        audioToSpeak = "团",
        pictureOptions = listOf(
            PictureOption("u144_s4_p1_q1_o_1", "gumpalan / rombongan / bulat", "", R.drawable.art_two_friends, true),
            PictureOption("u144_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u144_s4_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u144_s4_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u144_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外形",
        targetPinyin = "wàixíng",
        targetTranslation = "bentuk luar / wujud",
        correctAnswer = "bentuk luar / wujud",
        audioToSpeak = "外形",
        pictureOptions = listOf(
            PictureOption("u144_s4_p1_q2_o_1", "bentuk luar / wujud", "", R.drawable.art_hobby_painting, true),
            PictureOption("u144_s4_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u144_s4_p1_q2_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u144_s4_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u144_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s4_p1_q3_1", "团", "tuán", "gumpalan / rombongan"),
            MatchPairItem("u144_s4_p1_q3_2", "外形", "wàixíng", "bentuk luar / wujud"),
            MatchPairItem("u144_s4_p1_q3_3", "面团", "miàntuán", "adonan tepung"),
            MatchPairItem("u144_s4_p1_q3_4", "美观", "měiguān", "indah / estetis")
        )
    ),

    Exercise(
        id = "u144_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gumpalan / rombongan / bulat",
        sentenceWithBlank = "团 (________)",
        targetHanzi = "团",
        targetPinyin = "tuán",
        correctAnswer = "tuan",
        keyboardKeys = listOf("t", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "团"
    ),

    Exercise(
        id = "u144_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk luar / wujud",
        sentenceWithBlank = "外形 (________)",
        targetHanzi = "外形",
        targetPinyin = "wàixíng",
        correctAnswer = "waixing",
        keyboardKeys = listOf("w", "a", "i", "x", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "外形"
    ),

    Exercise(
        id = "u144_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 团 团 洁白 柔软 的 云朵 缓缓 飘过 蔚蓝 的 天空",
        targetPinyin = "Yì tuán tuán jiébái róuruǎn de yúnduǒ huǎnhuǎn piāoguò wèilán de tiānkōng",
        targetTranslation = "Gumpalan demi gumpalan awan putih lembut melayang perlahan melintasi langit biru.",
        options = listOf(
            "Gumpalan demi gumpalan awan putih lembut melayang perlahan melintasi langit biru.",
            "Barisan demi barisan pohon pinus berdiri rapi di sepanjang jalan menuju desa.",
            "Lembar demi lembar catatan pelajaran disusun rapi di dalam map biru itu.",
            "Gelombang demi gelombang ombak kecil menyapu pasir putih di tepi pantai."
        ),
        correctAnswer = "Gumpalan demi gumpalan awan putih lembut melayang perlahan melintasi langit biru.",
        audioToSpeak = "一团团洁白柔软的云朵缓缓飘过蔚蓝的天空。"
    ),

    Exercise(
        id = "u144_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 款 环保 水杯 不仅 外形 简约 时尚 而且 保温 效果 极佳",
        targetPinyin = "Zhè kuǎn huánbǎo shuǐbēi bùjǐn wàixíng jiǎnyuē shíshàng érqiě bǎowēn xiàoguǒ jíjiā",
        targetTranslation = "Botol minum ramah lingkungan ini tidak hanya bentuk luarnya simpel modern, daya tahannya juga luar biasa.",
        options = listOf(
            "Botol minum ramah lingkungan ini tidak hanya bentuk luarnya simpel modern, daya tahannya juga luar biasa.",
            "Taman bermain anak ini tidak hanya luas dan bersih, permainannya juga sangat aman.",
            "Kereta cepat jalur baru ini tidak hanya tepat waktu, tempat duduknya juga sangat lega.",
            "Kamus saku bahasa ini tidak hanya mudah dibawa, contoh kalimatnya juga sangat alami."
        ),
        correctAnswer = "Botol minum ramah lingkungan ini tidak hanya bentuk luarnya simpel modern, daya tahannya juga luar biasa.",
        audioToSpeak = "这款环保水杯不仅外形简约时尚而且保温效果极佳。"
    ),

    Exercise(
        id = "u144_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 块 天然 奇石 的 外形 酷似 一 只 展翅 飞翔 的 雄鹰",
        targetPinyin = "Zhè kuài tiānrán qíshí de wàixíng kùsì yì zhī zhǎnchì fēixiáng de xióngyīng",
        targetTranslation = "Bentuk luar batu alam unik ini sangat menyerupai seekor elang yang membentangkan sayap.",
        sentenceWithBlank = "________ batu alam unik ini sangat menyerupai seekor elang yang membentangkan sayap.",
        options = listOf("Bentuk luar", "Ketebalan", "Berat", "Platform"),
        correctAnswer = "Bentuk luar",
        audioToSpeak = "这块天然奇石的外形酷似一只展翅飞翔的雄鹰。"
    ),

    Exercise(
        id = "u144_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rombongan wisata kami akan berangkat menuju danau besok pagi.",
        targetHanzi = "我们 旅游 团 明天 早上 八点 出发",
        targetPinyin = "Wǒmen lǚyóu tuán míngtiān zǎoshang bādiǎn chūfā",
        wordChips = listOf("我们:Wǒmen", "旅游:lǚyóu", "团:tuán", "明天:míngtiān", "早上:zǎoshang", "八点:bādiǎn", "出发:chūfā"),
        correctAnswer = "我们,旅游,团,明天,早上,八点,出发",
        illustrationRes = 0,
        audioToSpeak = "我们旅游团明天早上八点出发。"
    ),

    Exercise(
        id = "u144_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desain bentuk luar gedung museum ini sangat modern dan unik.",
        targetHanzi = "这 座 博物馆 的 外形 设计 很 独特",
        targetPinyin = "Zhè zuò bówùguǎn de wàixíng shèjì hěn dútè",
        wordChips = listOf("这:Zhè", "座:zuò", "博物馆:bówùguǎn", "的:de", "外形:wàixíng", "设计:shèjì", "很:hěn", "独特:dútè"),
        correctAnswer = "这,座,博物馆,的,外形,设计,很,独特",
        audioToSpeak = "这座博物馆的外形设计很独特。"
    )
)

val bab144Stage4Part2Exercises = listOf(
    Exercise(
        id = "u144_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物质",
        targetPinyin = "wùzhì",
        targetTranslation = "materi / zat",
        correctAnswer = "materi / zat",
        audioToSpeak = "物质",
        pictureOptions = listOf(
            PictureOption("u144_s4_p2_q1_o_1", "materi / zat", "", R.drawable.art_food_water, true),
            PictureOption("u144_s4_p2_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u144_s4_p2_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u144_s4_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u144_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形式",
        targetPinyin = "xíngshì",
        targetTranslation = "bentuk / format",
        correctAnswer = "bentuk / format",
        audioToSpeak = "形式",
        pictureOptions = listOf(
            PictureOption("u144_s4_p2_q2_o_1", "bentuk / format", "", R.drawable.art_edu_notebook, true),
            PictureOption("u144_s4_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u144_s4_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u144_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u144_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u144_s4_p2_q3_1", "物质", "wùzhì", "materi / zat"),
            MatchPairItem("u144_s4_p2_q3_2", "形式", "xíngshì", "format / bentuk"),
            MatchPairItem("u144_s4_p2_q3_3", "营养", "yíngyǎng", "nutrisi / gizi"),
            MatchPairItem("u144_s4_p2_q3_4", "多样", "duōyàng", "beragam")
        )
    ),

    Exercise(
        id = "u144_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "materi / zat",
        sentenceWithBlank = "物质 (________)",
        targetHanzi = "物质",
        targetPinyin = "wùzhì",
        correctAnswer = "wuzhi",
        keyboardKeys = listOf("w", "u", "z", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "物质"
    ),

    Exercise(
        id = "u144_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bentuk / format",
        sentenceWithBlank = "形式 (________)",
        targetHanzi = "形式",
        targetPinyin = "xíngshì",
        correctAnswer = "xingshi",
        keyboardKeys = listOf("x", "i", "n", "g", "s", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "形式"
    ),

    Exercise(
        id = "u144_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新鲜 蔬菜 和 水果 中 含有 丰富 的 维生素 等 营养 物质",
        targetPinyin = "Xīnxiān shūcài hé shuǐguǒ zhōng hányǒu fēngfù de wéishēngsù děng yíngyǎng wùzhì",
        targetTranslation = "Sayuran dan buah segar mengandung banyak zat gizi seperti vitamin.",
        options = listOf(
            "Sayuran dan buah segar mengandung banyak zat gizi seperti vitamin.",
            "Perpustakaan dan museum kota buka setiap hari Selasa hingga Minggu.",
            "Kereta cepat dan bus listrik menjadi pilihan utama perjalanan ramah lingkungan.",
            "Sepatu lari dan pakaian katun membuat olahraga pagi terasa lebih nyaman."
        ),
        correctAnswer = "Sayuran dan buah segar mengandung banyak zat gizi seperti vitamin.",
        audioToSpeak = "新鲜蔬菜和水果中含有丰富的维生素等营养物质。"
    ),

    Exercise(
        id = "u144_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 环保 宣传 活动 形式 多样 有 讲座 展览 和 互动 游戏",
        targetPinyin = "Jīnnián huánbǎo xuānchuán huódòng xíngshì duōyàng yǒu jiǎngzuò zhǎnlǎn hé hùdòng yóuxì",
        targetTranslation = "Format kegiatan kampanye lingkungan tahun ini sangat beragam: ada seminar, pameran, dan permainan interaktif.",
        options = listOf(
            "Format kegiatan kampanye lingkungan tahun ini sangat beragam: ada seminar, pameran, dan permainan interaktif.",
            "Pemandangan pantai di sore hari sangat tenang: ada ombak kecil dan angin sepoi-sepoi.",
            "Menu sarapan di kedai sudut jalan sangat lengkap: ada bubur, roti, dan susu kedelai.",
            "Koleksi tanaman di kebun raya sangat kaya: ada anggrek, bambu, dan pohon pinus."
        ),
        correctAnswer = "Format kegiatan kampanye lingkungan tahun ini sangat beragam: ada seminar, pameran, dan permainan interaktif.",
        audioToSpeak = "今年环保宣传活动形式多样有讲座展览和互动游戏。"
    ),

    Exercise(
        id = "u144_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "水 是 维持 一切 生命 活动 不 可 缺少 的 基础 物质",
        targetPinyin = "Shuǐ shì wéichí yíqiè shēngmìng huódòng bù kě quēshǎo de jīchǔ wùzhì",
        targetTranslation = "Air adalah zat dasar yang tak tergantikan untuk menopang seluruh aktivitas kehidupan.",
        sentenceWithBlank = "Air adalah ________ dasar yang tak tergantikan untuk menopang seluruh aktivitas kehidupan.",
        options = listOf("zat", "balon", "platform", "wilayah"),
        correctAnswer = "zat",
        audioToSpeak = "水是维持一切生命活动不可缺少的基础物质。"
    ),

    Exercise(
        id = "u144_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kegiatan klub alam ini diadakan dalam format yang santai dan menarik.",
        targetHanzi = "这 次 活动 的 形式 非常 活泼 有趣",
        targetPinyin = "Zhè cì huódòng de xíngshì fēicháng huópō yǒuqù",
        wordChips = listOf("这:Zhè", "次:cì", "活动:huódòng", "的:de", "形式:xíngshì", "非常:fēicháng", "活泼:huópō", "有趣:yǒuqù"),
        correctAnswer = "这,次,活动,的,形式,非常,活泼,有趣",
        illustrationRes = 0,
        audioToSpeak = "这次活动的形式非常活泼有趣。"
    ),

    Exercise(
        id = "u144_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kehidupan materi yang cukup perlu diimbangi dengan ketenangan batin.",
        targetHanzi = "物质 生活 和 精神 生活 同样 重要",
        targetPinyin = "Wùzhì shēnghuó hé jīngshén shēnghuó tóngyàng zhòngyào",
        wordChips = listOf("物质:Wùzhì", "生活:shēnghuó", "和:hé", "精神:jīngshén", "生活:shēnghuó", "同样:tóngyàng", "重要:zhòngyào"),
        correctAnswer = "物质,生活,和,精神,生活,同样,重要",
        audioToSpeak = "物质生活和精神生活同样重要。"
    )
)
