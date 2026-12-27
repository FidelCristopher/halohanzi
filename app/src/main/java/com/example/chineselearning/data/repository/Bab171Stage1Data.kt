package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage1Part1Exercises = listOf(
    Exercise(
        id = "u171_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "程序",
        targetPinyin = "chéngxù",
        targetTranslation = "program / prosedur",
        correctAnswer = "program / prosedur",
        audioToSpeak = "程序",
        pictureOptions = listOf(
            PictureOption("u171_s1_p1_opt1_1", "program / prosedur", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疯狂",
        targetPinyin = "fēngkuáng",
        targetTranslation = "gila-gilaan / fanatik",
        correctAnswer = "gila-gilaan / fanatik",
        audioToSpeak = "疯狂",
        pictureOptions = listOf(
            PictureOption("u171_s1_p1_opt2_1", "gila-gilaan / fanatik", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u171_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u171_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u171_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u171_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s1_p1_m3_1", "程序", "chéngxù", "program / prosedur"),
            MatchPairItem("u171_s1_p1_m3_2", "疯狂", "fēngkuáng", "gila-gilaan / fanatik"),
            MatchPairItem("u171_s1_p1_m3_3", "高科技", "gāokējì", "teknologi tinggi"),
            MatchPairItem("u171_s1_p1_m3_4", "工艺", "gōngyì", "kerajinan / teknik proses")
        )
    ),

    Exercise(
        id = "u171_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "program / prosedur",
        sentenceWithBlank = "程序 (________)",
        targetHanzi = "程序",
        targetPinyin = "chéngxù",
        correctAnswer = "chengxu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "x", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "程序"
    ),

    Exercise(
        id = "u171_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gila-gilaan / fanatik",
        sentenceWithBlank = "疯狂 (________)",
        targetHanzi = "疯狂",
        targetPinyin = "fēngkuáng",
        correctAnswer = "fengkuang",
        keyboardKeys = listOf("f", "e", "n", "g", "k", "u", "a", "i", "o", "h", "s", "t"),
        audioToSpeak = "疯狂"
    ),

    Exercise(
        id = "u171_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工程师 正在 认真 检查 这个 新 程序 。",
        targetPinyin = "Gōngchéngshī zhèngzài rènzhēn jiǎnchá zhège xīn chéngxù .",
        targetTranslation = "Insinyur itu sedang memeriksa program baru ini dengan teliti.",
        correctAnswer = "Insinyur itu sedang memeriksa program baru ini dengan teliti.",
        audioToSpeak = "工程师正在认真检查这个新程序。",
        options = listOf(
            "Insinyur itu sedang memeriksa program baru ini dengan teliti.",
            "Penggemar game itu bermain sampai lupa waktu secara gila-gilaan.",
            "Pameran ini menampilkan berbagai produk teknologi tinggi.",
            "Teknik pembuatan keramik di desa ini sangat terkenal."
        )
    ),

    Exercise(
        id = "u171_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "促销 活动 一 开始 ， 大家 就 疯狂 抢购 。",
        targetPinyin = "Cùxiāo huódòng yì kāishǐ , dàjiā jiù fēngkuáng qiǎnggòu .",
        targetTranslation = "Begitu promo dimulai, semua orang langsung berebut belanja gila-gilaan.",
        correctAnswer = "Begitu promo dimulai, semua orang langsung berebut belanja gila-gilaan.",
        illustrationRes = 0,
        audioToSpeak = "促销活动一开始，大家就疯狂抢购。",
        options = listOf(
            "Begitu promo dimulai, semua orang langsung berebut belanja gila-gilaan.",
            "Tolong jalankan program ini di komputer kantor.",
            "Perusahaan teknologi tinggi berkembang pesat di sini.",
            "Kerajinan tangan tradisional ini sangat halus."
        )
    ),

    Exercise(
        id = "u171_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Program ponsel ini sangat praktis saat digunakan.",
        targetHanzi = "这 个 手机 程序 用 起来 特别 方便 。",
        targetPinyin = "Zhè ge shǒujī chéngxù yòng qǐlái tèbié fāngbiàn .",
        wordChips = listOf("这:Zhè", "个:ge", "手机:shǒujī", "程序:chéngxù", "用:yòng", "起来:qǐlái", "特别:tèbié", "方便:fāngbiàn", "。:."),
        correctAnswer = "这,个,手机,程序,用,起来,特别,方便,。",
        illustrationRes = 0,
        audioToSpeak = "这个手机程序用起来特别方便。"
    ),

    Exercise(
        id = "u171_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi mengejar proyek, minggu ini ia lembur gila-gilaan.",
        targetHanzi = "为了 赶 项目 ， 他 这 周 疯狂 加班 。",
        targetPinyin = "Wèile gǎn xiàngmù , tā zhè zhōu fēngkuáng jiābān .",
        wordChips = listOf("为了:Wèile", "赶:gǎn", "项目:xiàngmù", "，:,", "他:tā", "这:zhè", "周:zhōu", "疯狂:fēngkuáng", "加班:jiābān", "。:."),
        correctAnswer = "为了,赶,项目,，,他,这,周,疯狂,加班,。",
        audioToSpeak = "为了赶项目，他这周疯狂加班。"
    ),

    Exercise(
        id = "u171_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Program di komputer tiba-tiba macet.",
        targetHanzi = "电脑 里 的 程序 突然 卡 住 了 。",
        targetPinyin = "Diànnǎo lǐ de chéngxù tūrán kǎ zhù le .",
        wordChips = listOf("电脑:Diànnǎo", "里:lǐ", "的:de", "程序:chéngxù", "突然:tūrán", "卡:kǎ", "住:zhù", "了:le", "。:."),
        correctAnswer = "电脑,里,的,程序,突然,卡,住,了,。",
        audioToSpeak = "电脑里的程序突然卡住了。"
    )
)

val bab171Stage1Part2Exercises = listOf(
    Exercise(
        id = "u171_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高科技",
        targetPinyin = "gāokējì",
        targetTranslation = "teknologi tinggi",
        correctAnswer = "teknologi tinggi",
        audioToSpeak = "高科技",
        pictureOptions = listOf(
            PictureOption("u171_s1_p2_opt1_1", "teknologi tinggi", "", R.drawable.art_gram_future, true),
            PictureOption("u171_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u171_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工艺",
        targetPinyin = "gōngyì",
        targetTranslation = "kerajinan / teknik proses",
        correctAnswer = "kerajinan / teknik proses",
        audioToSpeak = "工艺",
        pictureOptions = listOf(
            PictureOption("u171_s1_p2_opt2_1", "kerajinan / teknik proses", "", R.drawable.art_hobby_painting, true),
            PictureOption("u171_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u171_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u171_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s1_p2_m3_1", "程序", "chéngxù", "program / prosedur"),
            MatchPairItem("u171_s1_p2_m3_2", "疯狂", "fēngkuáng", "gila-gilaan / fanatik"),
            MatchPairItem("u171_s1_p2_m3_3", "高科技", "gāokējì", "teknologi tinggi"),
            MatchPairItem("u171_s1_p2_m3_4", "工艺", "gōngyì", "kerajinan / teknik proses")
        )
    ),

    Exercise(
        id = "u171_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teknologi tinggi",
        sentenceWithBlank = "高科技 (________)",
        targetHanzi = "高科技",
        targetPinyin = "gāokējì",
        correctAnswer = "gaokeji",
        keyboardKeys = listOf("g", "a", "o", "k", "e", "j", "i", "u", "n", "h", "s", "t"),
        audioToSpeak = "高科技"
    ),

    Exercise(
        id = "u171_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerajinan / teknik proses",
        sentenceWithBlank = "工艺 (________)",
        targetHanzi = "工艺",
        targetPinyin = "gōngyì",
        correctAnswer = "gongyi",
        keyboardKeys = listOf("g", "o", "n", "y", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "工艺"
    ),

    Exercise(
        id = "u171_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 公司 专门 研发 高科技 电子 产品 。",
        targetPinyin = "Zhè jiā gōngsī zhuānmén yánfā gāokējì diànzǐ chǎnpǐn .",
        targetTranslation = "Perusahaan ini khusus mengembangkan produk elektronik berteknologi tinggi.",
        correctAnswer = "Perusahaan ini khusus mengembangkan produk elektronik berteknologi tinggi.",
        audioToSpeak = "这家公司专门研发高科技电子产品。",
        options = listOf(
            "Perusahaan ini khusus mengembangkan produk elektronik berteknologi tinggi.",
            "Proses pengerjaan jam tangan ini sangat rumit.",
            "Program komputer ini perlu segera diperbarui.",
            "Antusiasme penonton malam ini benar-benar luar biasa."
        )
    ),

    Exercise(
        id = "u171_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 瓷器 的 制作 工艺 十分 精湛 。",
        targetPinyin = "Zhè jiàn cíqì de zhìzuò gōngyì shífēn jīngzhàn .",
        targetTranslation = "Teknik pengerjaan porselen ini sangat halus dan tinggi mutunya.",
        correctAnswer = "Teknik pengerjaan porselen ini sangat halus dan tinggi mutunya.",
        illustrationRes = 0,
        audioToSpeak = "这件瓷器的制作工艺十分精湛。",
        options = listOf(
            "Teknik pengerjaan porselen ini sangat halus dan tinggi mutunya.",
            "Banyak anak muda tertarik bekerja di industri teknologi tinggi.",
            "Ia sedang belajar menulis program sederhana.",
            "Harga tiket konser itu melonjak gila-gilaan."
        )
    ),

    Exercise(
        id = "u171_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi tinggi membuat kehidupan sehari-hari kita lebih praktis.",
        targetHanzi = "高科技 让 我们 的 日常 生活 更 便利 。",
        targetPinyin = "Gāokējì ràng wǒmen de rìcháng shēnghuó gèng biànlì .",
        wordChips = listOf("高科技:Gāokējì", "让:ràng", "我们:wǒmen", "的:de", "日常:rìcháng", "生活:shēnghuó", "更:gèng", "便利:biànlì", "。:."),
        correctAnswer = "高科技,让,我们,的,日常,生活,更,便利,。",
        illustrationRes = 0,
        audioToSpeak = "高科技让我们的日常生活更便利。"
    ),

    Exercise(
        id = "u171_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerajinan tradisional dan desain modern berpadu dengan sangat baik.",
        targetHanzi = "传统 工艺 和 现代 设计 结合 得 很 好 。",
        targetPinyin = "Chuántǒng gōngyì hé xiàndài shèjì jiéhé de hěn hǎo .",
        wordChips = listOf("传统:Chuántǒng", "工艺:gōngyì", "和:hé", "现代:xiàndài", "设计:shèjì", "结合:jiéhé", "得:de", "很:hěn", "好:hǎo", "。:."),
        correctAnswer = "传统,工艺,和,现代,设计,结合,得,很,好,。",
        audioToSpeak = "传统工艺和现代设计结合得很好。"
    ),

    Exercise(
        id = "u171_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel baru ini menggunakan banyak teknologi tinggi.",
        targetHanzi = "这 款 新 手机 用 了 很多 高科技 。",
        targetPinyin = "Zhè kuǎn xīn shǒujī yòng le hěnduō gāokējì .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "新:xīn", "手机:shǒujī", "用:yòng", "了:le", "很多:hěnduō", "高科技:gāokējì", "。:."),
        correctAnswer = "这,款,新,手机,用,了,很多,高科技,。",
        audioToSpeak = "这款新手机用了很多高科技。"
    )
)
