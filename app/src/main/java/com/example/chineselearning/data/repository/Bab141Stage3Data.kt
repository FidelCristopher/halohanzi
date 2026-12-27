package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 141 (New HSK 5) — Stage 3: 开幕式, 开水, 来源, 利用
val bab141Stage3Part1Exercises = listOf(
    Exercise(
        id = "u141_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开幕式",
        targetPinyin = "kāimùshì",
        targetTranslation = "upacara pembukaan",
        correctAnswer = "upacara pembukaan",
        audioToSpeak = "开幕式",
        pictureOptions = listOf(
            PictureOption("u141_s3_p1_q1_o_1", "upacara pembukaan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u141_s3_p1_q1_o_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u141_s3_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s3_p1_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u141_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开水",
        targetPinyin = "kāishuǐ",
        targetTranslation = "air mendidih / air matang panas",
        correctAnswer = "air mendidih / air matang panas",
        audioToSpeak = "开水",
        pictureOptions = listOf(
            PictureOption("u141_s3_p1_q2_o_1", "air mendidih / air matang panas", "", R.drawable.art_food_water, true),
            PictureOption("u141_s3_p1_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s3_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u141_s3_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u141_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s3_p1_q3_1", "开幕式", "kāimùshì", "upacara pembukaan"),
            MatchPairItem("u141_s3_p1_q3_2", "开水", "kāishuǐ", "air mendidih"),
            MatchPairItem("u141_s3_p1_q3_3", "精彩", "jīngcǎi", "meriah / memukau"),
            MatchPairItem("u141_s3_p1_q3_4", "泡茶", "pàochá", "menyeduh teh")
        )
    ),

    Exercise(
        id = "u141_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara pembukaan",
        sentenceWithBlank = "开幕式 (________)",
        targetHanzi = "开幕式",
        targetPinyin = "kāimùshì",
        correctAnswer = "kaimushi",
        keyboardKeys = listOf("k", "a", "i", "m", "u", "s", "h", "e", "o", "b", "d", "g"),
        audioToSpeak = "开幕式"
    ),

    Exercise(
        id = "u141_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mendidih / air matang panas",
        sentenceWithBlank = "开水 (________)",
        targetHanzi = "开水",
        targetPinyin = "kāishuǐ",
        correctAnswer = "kaishui",
        keyboardKeys = listOf("k", "a", "i", "s", "h", "u", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "开水"
    ),

    Exercise(
        id = "u141_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 运动会 的 开幕式 表演 融合 了 科技 与 艺术 非常 震撼",
        targetPinyin = "Zuówǎn yùndònghuì de kāimùshì biǎoyǎn rónghé le kējì yǔ yìshù fēicháng zhènhàn",
        targetTranslation = "Pertunjukan upacara pembukaan pekan olahraga semalam memadukan teknologi dan seni, sangat memukau.",
        options = listOf(
            "Pertunjukan upacara pembukaan pekan olahraga semalam memadukan teknologi dan seni, sangat memukau.",
            "Menu sarapan pagi di hotel tepi pantai itu sangat lengkap dan segar.",
            "Perjalanan kereta cepat melintasi lembah pegunungan itu terasa sangat lancar dan nyaman.",
            "Koleksi tanaman anggrek di kebun raya kota itu bermekaran sangat indah bulan ini."
        ),
        correctAnswer = "Pertunjukan upacara pembukaan pekan olahraga semalam memadukan teknologi dan seni, sangat memukau.",
        audioToSpeak = "昨晚运动会的开幕式表演融合了科技与艺术非常震撼。"
    ),

    Exercise(
        id = "u141_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 烧好 的 开水 很 烫 倒 水 时 请 小心 别 烫着 手",
        targetPinyin = "Gāng shāohǎo de kāishuǐ hěn tàng dào shuǐ shí qǐng xiǎoxīn bié tàngzhe shǒu",
        targetTranslation = "Air mendidih yang baru dimasak sangat panas, berhati-hatilah saat menuang agar tangan tidak melepuh.",
        options = listOf(
            "Air mendidih yang baru dimasak sangat panas, berhati-hatilah saat menuang agar tangan tidak melepuh.",
            "Jalan setapak di bukit pagi ini agak basah, pakailah sepatu yang tidak licin.",
            "Buku referensi di rak atas cukup tinggi, gunakan tangga kecil jika ingin mengambilnya.",
            "Cuaca di luar berangin kencang, pastikan semua jendela kamar sudah tertutup rapat."
        ),
        correctAnswer = "Air mendidih yang baru dimasak sangat panas, berhati-hatilah saat menuang agar tangan tidak melepuh.",
        audioToSpeak = "刚烧好的开水很烫倒水时请小心别烫着手。"
    ),

    Exercise(
        id = "u141_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "候车厅 里 设有 免费 饮水处 随时 提供 干净 的 热 开水",
        targetPinyin = "Hòuchētīng lǐ shèyǒu miǎnfèi yǐnshuǐchù suíshí tígōng gānjìng de rè kāishuǐ",
        targetTranslation = "Di ruang tunggu stasiun tersedia dispenser gratis yang selalu menyediakan air matang panas bersih.",
        sentenceWithBlank = "Di ruang tunggu stasiun tersedia dispenser gratis yang selalu menyediakan ________ bersih.",
        options = listOf("air matang panas", "emas", "deposit", "gerbong"),
        correctAnswer = "air matang panas",
        audioToSpeak = "候车厅里设有免费饮水处随时提供干净的热开水。"
    ),

    Exercise(
        id = "u141_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Upacara pembukaan pameran akan disiarkan langsung malam ini.",
        targetHanzi = "展览 开幕式 将 在 今晚 现场 直播",
        targetPinyin = "Zhǎnlǎn kāimùshì jiāng zài jīnwǎn xiànchǎng zhíbō",
        wordChips = listOf("展览:Zhǎnlǎn", "开幕式:kāimùshì", "将:jiāng", "在:zài", "今晚:jīnwǎn", "现场:xiànchǎng", "直播:zhíbō"),
        correctAnswer = "展览,开幕式,将,在,今晚,现场,直播",
        illustrationRes = 0,
        audioToSpeak = "展览开幕式将在今晚现场直播。"
    ),

    Exercise(
        id = "u141_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tuangkan sedikit air mendidih untuk menyeduh teh hijau ini.",
        targetHanzi = "请 倒 点 开水 泡 这 杯 绿茶",
        targetPinyin = "Qǐng dào diǎn kāishuǐ pào zhè bēi lǜchá",
        wordChips = listOf("请:Qǐng", "倒:dào", "点:diǎn", "开水:kāishuǐ", "泡:pào", "这:zhè", "杯:bēi", "绿茶:lǜchá"),
        correctAnswer = "请,倒,点,开水,泡,这,杯,绿茶",
        audioToSpeak = "请倒点开水泡这杯绿茶。"
    )
)

val bab141Stage3Part2Exercises = listOf(
    Exercise(
        id = "u141_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来源",
        targetPinyin = "láiyuán",
        targetTranslation = "sumber / asal mula",
        correctAnswer = "sumber / asal mula",
        audioToSpeak = "来源",
        pictureOptions = listOf(
            PictureOption("u141_s3_p2_q1_o_1", "sumber / asal mula", "", R.drawable.art_food_water, true),
            PictureOption("u141_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s3_p2_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s3_p2_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u141_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利用",
        targetPinyin = "lìyòng",
        targetTranslation = "memanfaatkan / menggunakan",
        correctAnswer = "memanfaatkan / menggunakan",
        audioToSpeak = "利用",
        pictureOptions = listOf(
            PictureOption("u141_s3_p2_q2_o_1", "memanfaatkan / menggunakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u141_s3_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s3_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u141_s3_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u141_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s3_p2_q3_1", "来源", "láiyuán", "sumber / asal"),
            MatchPairItem("u141_s3_p2_q3_2", "利用", "lìyòng", "memanfaatkan"),
            MatchPairItem("u141_s3_p2_q3_3", "电力", "diànlì", "tenaga listrik"),
            MatchPairItem("u141_s3_p2_q3_4", "充分", "chōngfèn", "sepenuhnya")
        )
    ),

    Exercise(
        id = "u141_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber / asal mula",
        sentenceWithBlank = "来源 (________)",
        targetHanzi = "来源",
        targetPinyin = "láiyuán",
        correctAnswer = "laiyuan",
        keyboardKeys = listOf("l", "a", "i", "y", "u", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "来源"
    ),

    Exercise(
        id = "u141_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan / menggunakan",
        sentenceWithBlank = "利用 (________)",
        targetHanzi = "利用",
        targetPinyin = "lìyòng",
        correctAnswer = "liyong",
        keyboardKeys = listOf("l", "i", "y", "o", "n", "g", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "利用"
    ),

    Exercise(
        id = "u141_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "风力 发电 和 水力 发电 正在 成为 重要 的 电力 来源",
        targetPinyin = "Fēnglì fādiàn hé shuǐlì fādiàn zhèngzài chéngwéi zhòngyào de diànlì láiyuán",
        targetTranslation = "Pembangkit listrik tenaga angin dan air kini menjadi sumber listrik yang penting.",
        options = listOf(
            "Pembangkit listrik tenaga angin dan air kini menjadi sumber listrik yang penting.",
            "Pasar petani akhir pekan kini menjadi tempat favorit warga membeli buah organik.",
            "Jalur sepeda tepi danau kini menjadi lokasi olahraga paling ramai di pagi hari.",
            "Perpustakaan digital kampus kini menjadi sarana belajar utama bagi para mahasiswa."
        ),
        correctAnswer = "Pembangkit listrik tenaga angin dan air kini menjadi sumber listrik yang penting.",
        audioToSpeak = "风力发电和水力发电正在成为重要的电力来源。"
    ),

    Exercise(
        id = "u141_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 学会 充分 利用 每一 滴 水 杜绝 浪费 现象",
        targetPinyin = "Wǒmen yào xuéhuì chōngfèn lìyòng měiyī dī shuǐ dùjué làngfèi xiànxiàng",
        targetTranslation = "Kita harus belajar memanfaatkan setiap tetes air sepenuhnya dan menghentikan pemborosan.",
        options = listOf(
            "Kita harus belajar memanfaatkan setiap tetes air sepenuhnya dan menghentikan pemborosan.",
            "Kita harus menyapa tetangga dengan ramah agar lingkungan tempat tinggal semakin akrab.",
            "Kita harus mengecek jadwal kereta sebelum berangkat agar tidak menunggu terlalu lama.",
            "Kita harus mencuci buah segar sebelum dimakan agar kebersihannya selalu terjaga."
        ),
        correctAnswer = "Kita harus belajar memanfaatkan setiap tetes air sepenuhnya dan menghentikan pemborosan.",
        audioToSpeak = "我们要学会充分利用每一滴水杜绝浪费现象。"
    ),

    Exercise(
        id = "u141_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 座 绿色 大楼 巧妙 利用 屋顶 太阳能 为 走廊 照明",
        targetPinyin = "Zhè zuò lǜsè dàlóu qiǎomiào lìyòng wūdǐng tàiyángnéng wèi zǒuláng zhàomíng",
        targetTranslation = "Gedung hijau ini dengan cerdas memanfaatkan tenaga surya di atap untuk menerangi koridor.",
        sentenceWithBlank = "Gedung hijau ini dengan cerdas ________ tenaga surya di atap untuk menerangi koridor.",
        options = listOf("memanfaatkan", "merugikan", "mencoba", "mengadakan"),
        correctAnswer = "memanfaatkan",
        audioToSpeak = "这座绿色大楼巧妙利用屋顶太阳能为走廊照明。"
    ),

    Exercise(
        id = "u141_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pariwisata ramah lingkungan menjadi sumber pendapatan utama desa ini.",
        targetHanzi = "生态 旅游 是 村里 的 主要 收入 来源",
        targetPinyin = "Shēngtài lǚyóu shì cūnlǐ de zhǔyào shōurù láiyuán",
        wordChips = listOf("生态:Shēngtài", "旅游:lǚyóu", "是:shì", "村里:cūnlǐ", "的:de", "主要:zhǔyào", "收入:shōurù", "来源:láiyuán"),
        correctAnswer = "生态,旅游,是,村里,的,主要,收入,来源",
        illustrationRes = 0,
        audioToSpeak = "生态旅游是村里的主要收入来源。"
    ),

    Exercise(
        id = "u141_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memanfaatkan waktu luang di akhir pekan untuk belajar memasak.",
        targetHanzi = "他 利用 周末 空闲 时间 学 做菜",
        targetPinyin = "Tā lìyòng zhōumò kòngxián shíjiān xué zuòcài",
        wordChips = listOf("他:Tā", "利用:lìyòng", "周末:zhōumò", "空闲:kòngxián", "时间:shíjiān", "学:xué", "做菜:zuòcài"),
        correctAnswer = "他,利用,周末,空闲,时间,学,做菜",
        audioToSpeak = "他利用周末空闲时间学做菜。"
    )
)
