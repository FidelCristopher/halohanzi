package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 140 (New HSK 5) — Stage 2: 改天, 果然, 滑, 居然
val bab140Stage2Part1Exercises = listOf(
    Exercise(
        id = "u140_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改天",
        targetPinyin = "gǎitiān",
        targetTranslation = "lain hari / lain kali",
        correctAnswer = "lain hari / lain kali",
        audioToSpeak = "改天",
        pictureOptions = listOf(
            PictureOption("u140_s2_p1_q1_o_1", "lain hari / lain kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u140_s2_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s2_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u140_s2_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u140_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果然",
        targetPinyin = "guǒrán",
        targetTranslation = "benar saja / ternyata benar",
        correctAnswer = "benar saja / ternyata benar",
        audioToSpeak = "果然",
        pictureOptions = listOf(
            PictureOption("u140_s2_p1_q2_o_1", "benar saja / ternyata benar", "", R.drawable.art_log_question, true),
            PictureOption("u140_s2_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s2_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s2_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u140_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s2_p1_q3_1", "改天", "gǎitiān", "lain hari"),
            MatchPairItem("u140_s2_p1_q3_2", "果然", "guǒrán", "benar saja"),
            MatchPairItem("u140_s2_p1_q3_3", "预报", "yùbào", "prakiraan"),
            MatchPairItem("u140_s2_p1_q3_4", "约定", "yuēdìng", "janji")
        )
    ),

    Exercise(
        id = "u140_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lain hari / lain kali",
        sentenceWithBlank = "改天 (________)",
        targetHanzi = "改天",
        targetPinyin = "gǎitiān",
        correctAnswer = "gaitian",
        keyboardKeys = listOf("g", "a", "i", "t", "n", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "改天"
    ),

    Exercise(
        id = "u140_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benar saja / ternyata benar",
        sentenceWithBlank = "果然 (________)",
        targetHanzi = "果然",
        targetPinyin = "guǒrán",
        correctAnswer = "guoran",
        keyboardKeys = listOf("g", "u", "o", "r", "a", "n", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "果然"
    ),

    Exercise(
        id = "u140_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 风雨 太 大 了 咱们 改天 天气 好 再 去 爬山 吧",
        targetPinyin = "Jīntiān fēngyǔ tài dà le zánmen gǎitiān tiānqì hǎo zài qù páshān ba",
        targetTranslation = "Hari ini angin dan hujan terlalu besar, yuk kita mendaki gunung lain hari saat cuaca cerah.",
        options = listOf(
            "Hari ini angin dan hujan terlalu besar, yuk kita mendaki gunung lain hari saat cuaca cerah.",
            "Pagi ini udara sangat sejuk, kami sekeluarga pergi sarapan bubur hangat di pasar.",
            "Sore ini taman kota sangat ramai, banyak anak bermain sepatu roda di lapangan.",
            "Malam ini bulan bersinar terang, kami duduk santai minum teh di teras rumah."
        ),
        correctAnswer = "Hari ini angin dan hujan terlalu besar, yuk kita mendaki gunung lain hari saat cuaca cerah.",
        audioToSpeak = "今天风雨太大了咱们改天天气好再去爬山吧。"
    ),

    Exercise(
        id = "u140_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 预报 说 午后 有 雷阵雨 下午 两点 果然 下起 了 大雨",
        targetPinyin = "Tiānqì yùbào shuō wǔhòu yǒu léizhènyǔ xiàwǔ liǎngdiǎn guǒrán xiàqǐ le dàyǔ",
        targetTranslation = "Prakiraan cuaca mengatakan siang ada hujan petir, benar saja pukul dua sore turun hujan deras.",
        options = listOf(
            "Prakiraan cuaca mengatakan siang ada hujan petir, benar saja pukul dua sore turun hujan deras.",
            "Guru olahraga mengatakan besok ada latihan lari, seluruh siswa menyiapkan sepatu olahraga.",
            "Ibu mengatakan sup ayam sudah matang, seluruh keluarga segera berkumpul di meja makan.",
            "Petugas stasiun mengatakan kereta tiba tepat waktu, penumpang mulai berbaris dengan tertib."
        ),
        correctAnswer = "Prakiraan cuaca mengatakan siang ada hujan petir, benar saja pukul dua sore turun hujan deras.",
        audioToSpeak = "天气预报说午后有雷阵雨下午两点果然下起了大雨。"
    ),

    Exercise(
        id = "u140_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 今天 临时 有 急事 要 处理 改天 再 请 你 喝茶 聊聊天",
        targetPinyin = "Wǒ jīntiān línshí yǒu jíshì yào chǔlǐ gǎitiān zài qǐng nǐ hēchá liáoliaotiān",
        targetTranslation = "Hari ini saya mendadak ada urusan mendesak, lain hari saya traktir kamu minum teh dan mengobrol.",
        sentenceWithBlank = "Hari ini saya mendadak ada urusan mendesak, ________ saya traktir kamu minum teh dan mengobrol.",
        options = listOf("lain hari", "sendirian", "secara pribadi", "otomatis"),
        correctAnswer = "lain hari",
        audioToSpeak = "我今天临时有急事要处理改天再请你喝茶聊聊天。"
    ),

    Exercise(
        id = "u140_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Benar saja, jalan pegunungan ini jauh lebih dingin dari pusat kota.",
        targetHanzi = "山上 果然 比 城里 凉快 多 了",
        targetPinyin = "Shānshàng guǒrán bǐ chénglǐ liángkuai duō le",
        wordChips = listOf("山上:Shānshàng", "果然:guǒrán", "比:bǐ", "城里:chénglǐ", "凉快:liángkuai", "多:duō", "了:le"),
        correctAnswer = "山上,果然,比,城里,凉快,多,了",
        illustrationRes = 0,
        audioToSpeak = "山上果然比城里凉快多了。"
    ),

    Exercise(
        id = "u140_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini sudah malam, lain hari kita bahas rencana ini lagi.",
        targetHanzi = "今天 太 晚 了 咱们 改天 再 聊",
        targetPinyin = "Jīntiān tài wǎn le zánmen gǎitiān zài liáo",
        wordChips = listOf("今天:Jīntiān", "太:tài", "晚:wǎn", "了:le", "咱们:zánmen", "改天:gǎitiān", "再:zài", "聊:liáo"),
        correctAnswer = "今天,太,晚,了,咱们,改天,再,聊",
        audioToSpeak = "今天太晚了咱们改天再聊。"
    )
)

val bab140Stage2Part2Exercises = listOf(
    Exercise(
        id = "u140_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑",
        targetPinyin = "huá",
        targetTranslation = "licin / meluncur",
        correctAnswer = "licin / meluncur",
        audioToSpeak = "滑",
        pictureOptions = listOf(
            PictureOption("u140_s2_p2_q1_o_1", "licin / meluncur", "", R.drawable.art_weather_snow, true),
            PictureOption("u140_s2_p2_q1_o_2", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u140_s2_p2_q1_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s2_p2_q1_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u140_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "居然",
        targetPinyin = "jūrán",
        targetTranslation = "ternyata / tak disangka",
        correctAnswer = "ternyata / tak disangka",
        audioToSpeak = "居然",
        pictureOptions = listOf(
            PictureOption("u140_s2_p2_q2_o_1", "ternyata / tak disangka", "", R.drawable.art_log_question, true),
            PictureOption("u140_s2_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s2_p2_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u140_s2_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u140_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s2_p2_q3_1", "滑", "huá", "licin"),
            MatchPairItem("u140_s2_p2_q3_2", "居然", "jūrán", "tak disangka"),
            MatchPairItem("u140_s2_p2_q3_3", "结冰", "jiébīng", "membeku es"),
            MatchPairItem("u140_s2_p2_q3_4", "小心", "xiǎoxīn", "hati-hati")
        )
    ),

    Exercise(
        id = "u140_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "licin / meluncur",
        sentenceWithBlank = "滑 (________)",
        targetHanzi = "滑",
        targetPinyin = "huá",
        correctAnswer = "hua",
        keyboardKeys = listOf("h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "滑"
    ),

    Exercise(
        id = "u140_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ternyata / tak disangka",
        sentenceWithBlank = "居然 (________)",
        targetHanzi = "居然",
        targetPinyin = "jūrán",
        correctAnswer = "juran",
        keyboardKeys = listOf("j", "u", "r", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "居然"
    ),

    Exercise(
        id = "u140_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雪 后 路面 结冰 特别 滑 骑车 出行 一定 要 慢 一点",
        targetPinyin = "Xiàxuě hòu lùmiàn jiébīng tèbié huá qíchē chūxíng yídìng yào màn yìdiǎn",
        targetTranslation = "Setelah turun salju jalanan membeku dan sangat licin, saat bersepeda wajib melaju lebih pelan.",
        options = listOf(
            "Setelah turun salju jalanan membeku dan sangat licin, saat bersepeda wajib melaju lebih pelan.",
            "Setelah selesai rapat tim desain segera merapikan berkas dan mematikan lampu ruangan.",
            "Setelah bangun pagi ibu membuka tirai jendela agar sinar matahari masuk ke kamar.",
            "Setelah makan malam kami berjalan santai mengelilingi taman kompleks selama setengah jam."
        ),
        correctAnswer = "Setelah turun salju jalanan membeku dan sangat licin, saat bersepeda wajib melaju lebih pelan.",
        audioToSpeak = "下雪后路面结冰特别滑骑车出行一定要慢一点。"
    ),

    Exercise(
        id = "u140_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没想到 都 四 月份 了 山顶 上 居然 还 下起 了 一 场 小雪",
        targetPinyin = "Méixiǎngdào dōu sì yuèfèn le shāndǐng shàng jūrán hái xiàqǐ le yì chǎng xiǎoxuě",
        targetTranslation = "Tak disangka sudah bulan April, di puncak gunung ternyata masih turun salju ringan.",
        options = listOf(
            "Tak disangka sudah bulan April, di puncak gunung ternyata masih turun salju ringan.",
            "Setiap pagi hari Minggu, pasar tradisional di dekat jembatan selalu ramai pembeli.",
            "Setelah menabung selama setahun, ia akhirnya membeli kamera baru untuk memotret alam.",
            "Sebelum berangkat ke bandara, ayah memeriksa kembali paspor dan tiket pesawat di tas."
        ),
        correctAnswer = "Tak disangka sudah bulan April, di puncak gunung ternyata masih turun salju ringan.",
        audioToSpeak = "没想到都四月份了山顶上居然还下起了一场小雪。"
    ),

    Exercise(
        id = "u140_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚 拖 完 地 瓷砖 还 很 滑 走 过去 时 千万 小心",
        targetPinyin = "Gāng tuō wán dì cízhuān hái hěn huá zǒu guòqù shí qiānwàn xiǎoxīn",
        targetTranslation = "Lantai keramik baru saja dipel dan masih sangat licin, berhati-hatilah saat melintas.",
        sentenceWithBlank = "Lantai keramik baru saja dipel dan masih sangat ________, berhati-hatilah saat melintas.",
        options = listOf("licin", "pesimis", "cepat", "jelas"),
        correctAnswer = "licin",
        audioToSpeak = "刚拖完地瓷砖还很滑走过去时千万小心。"
    ),

    Exercise(
        id = "u140_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tak disangka hujan deras ini berhenti dalam sepuluh menit saja.",
        targetHanzi = "这场 大雨 居然 十 分钟 就 停 了",
        targetPinyin = "Zhèchǎng dàyǔ jūrán shí fēnzhōng jiù tíng le",
        wordChips = listOf("这场:Zhèchǎng", "大雨:dàyǔ", "居然:jūrán", "十:shí", "分钟:fēnzhōng", "就:jiù", "停:tíng", "了:le"),
        correctAnswer = "这场,大雨,居然,十,分钟,就,停,了",
        illustrationRes = 0,
        audioToSpeak = "这场大雨居然十分钟就停了。"
    ),

    Exercise(
        id = "u140_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak tangga batu ini sangat licin saat hari hujan.",
        targetHanzi = "下雨 天 这 排 石 台阶 非常 滑",
        targetPinyin = "Xiàyǔ tiān zhè pái shí táijiē fēicháng huá",
        wordChips = listOf("下雨:Xiàyǔ", "天:tiān", "这:zhè", "排:pái", "石:shí", "台阶:táijiē", "非常:fēicháng", "滑:huá"),
        correctAnswer = "下雨,天,这,排,石,台阶,非常,滑",
        audioToSpeak = "下雨天这排石台阶非常滑。"
    )
)
