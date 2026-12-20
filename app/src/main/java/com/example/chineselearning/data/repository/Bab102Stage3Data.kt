package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage3Part1Exercises = listOf(
    Exercise(
        id = "u102_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "列",
        targetPinyin = "liè",
        targetTranslation = "satuan kereta / mendaftar",
        correctAnswer = "satuan kereta / mendaftar",
        audioToSpeak = "列",
        pictureOptions = listOf(
            PictureOption("u102_s3_p1_opt1_1", "satuan kereta / mendaftar", "", R.drawable.art_trans_train, true),
            PictureOption("u102_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u102_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u102_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u102_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebuah rangkaian kereta barang melintas perlahan menuju pelabuhan peti kemas.",
        targetHanzi = "一 列 货运 列车 缓缓 驶入 了 港口 车站 。",
        targetPinyin = "Yí liè huòyùn lièchē huǎnhuǎn shǐrù le gǎngkǒu chēzhàn .",
        wordChips = listOf("一:Yí", "列:liè", "货运:huòyùn", "列车:lièchē", "缓缓:huǎnhuǎn", "驶入:shǐrù", "了:le", "港口:gǎngkǒu", "车站:chēzhàn", "。:."),
        correctAnswer = "一,列,货运,列车,缓缓,驶入,了,港口,车站,。",
        audioToSpeak = "一列货运列车缓缓驶入了港口车站。"
    ),

    Exercise(
        id = "u102_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s3_p1_m3_1", "列", "liè", "satuan kereta / daftar"),
            MatchPairItem("u102_s3_p1_m3_2", "排", "pái", "baris / berbaris"),
            MatchPairItem("u102_s3_p1_m3_3", "清单", "qīngdān", "daftar rincian"),
            MatchPairItem("u102_s3_p1_m3_4", "座位", "zuòwèi", "tempat duduk")
        )
    ),

    Exercise(
        id = "u102_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan kereta / mendaftar",
        sentenceWithBlank = "列 (________)",
        targetHanzi = "列",
        targetPinyin = "liè",
        correctAnswer = "lie",
        keyboardKeys = listOf("l", "i", "e", "a", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "列"
    ),

    Exercise(
        id = "u102_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiket konser kami berada di baris ketiga yang sangat dekat dengan panggung utama.",
        targetHanzi = "我们 买 的 音乐会 座位 在 第三 排 正中央 。",
        targetPinyin = "Wǒmen mǎi de yīnyuèhuì zuòwèi zài dìsān pái zhèngzhōngyāng .",
        wordChips = listOf("我们:Wǒmen", "买:mǎi", "的:de", "音乐会:yīnyuèhuì", "座位:zuòwèi", "在:zài", "第三:dìsān", "排:pái", "正中央:zhèngzhōngyāng", "。:."),
        correctAnswer = "我们,买,的,音乐会,座位,在,第三,排,正中央,。",
        illustrationRes = 0,
        audioToSpeak = "我们买的音乐会座位在第三排正中央。"
    ),

    Exercise(
        id = "u102_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出发 前 请 把 需要 携带 的 物品 列 成 清单 。",
        targetPinyin = "Chūfā qián qǐng bǎ xūyào xiédài de wùpǐn liè chéng qīngdān .",
        targetTranslation = "Sebelum berangkat harap buat daftar barang yang perlu dibawa agar tidak tertinggal.",
        correctAnswer = "Chūfā qián qǐng bǎ xūyào xiédài de wùpǐn liè chéng qīngdān .\n出发 前 请 把 需要 携带 的 物品 列 成 清单 。",
        options = listOf(
            "Chūfā qián qǐng bǎ xūyào xiédài de wùpǐn liè chéng qīngdān .\n出发 前 请 把 需要 携带 的 物品 列 成 清单 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "出发前请把需要携带的物品列成清单。"
    ),

    Exercise(
        id = "u102_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排",
        targetPinyin = "pái",
        targetTranslation = "baris / berbaris",
        correctAnswer = "baris / berbaris",
        audioToSpeak = "排",
        pictureOptions = listOf(
            PictureOption("u102_s3_p1_opt7_1", "baris / berbaris", "", R.drawable.art_edu_classroom, true),
            PictureOption("u102_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u102_s3_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u102_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baris / berbaris",
        sentenceWithBlank = "排 (________)",
        targetHanzi = "排",
        targetPinyin = "pái",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "排"
    ),

    Exercise(
        id = "u102_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kedua sisi jalan raya berdiri satu deret pohon hijau yang tertata rapi.",
        targetHanzi = "马路 两旁 整齐 地 种 着 两 排 绿色 大树 。",
        targetPinyin = "Mǎlù liǎngpáng zhěngqí de zhòng zhe liǎng pái lǜsè dàshù .",
        wordChips = listOf("马路:Mǎlù", "两旁:liǎngpáng", "整齐:zhěngqí", "地:de", "种:zhòng", "着:zhe", "两:liǎng", "排:pái", "绿色:lǜsè", "大树:dàshù", "。:."),
        correctAnswer = "马路,两旁,整齐,地,种,着,两,排,绿色,大树,。",
        audioToSpeak = "马路两旁整齐地种着两排绿色大树。"
    ),

    Exercise(
        id = "u102_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s3_p1_m10_1", "列", "liè", "deretan / kolom"),
            MatchPairItem("u102_s3_p1_m10_2", "排", "pái", "barisan sejajar"),
            MatchPairItem("u102_s3_p1_m10_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u102_s3_p1_m10_4", "整齐", "zhěngqí", "rapi teratur")
        )
    )
)

val bab102Stage3Part2Exercises = listOf(
    Exercise(
        id = "u102_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "篇",
        targetPinyin = "piān",
        targetTranslation = "satuan artikel / makalah",
        correctAnswer = "satuan artikel / makalah",
        audioToSpeak = "篇",
        pictureOptions = listOf(
            PictureOption("u102_s3_p2_opt1_1", "satuan artikel / makalah", "", R.drawable.art_edu_notebook, true),
            PictureOption("u102_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u102_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u102_s3_p2_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u102_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makalah penelitian ilmiah ini mengutip data statistik dari puluhan studi sebelumnya.",
        targetHanzi = "这 篇 学术 论文 引用 了 几十 项 统计 数据 。",
        targetPinyin = "Zhè piān xuéshù lùnwén yǐnyòng le jǐshí xiàng tǒngjì shùjù .",
        wordChips = listOf("这:Zhè", "篇:piān", "学术:xuéshù", "论文:lùnwén", "引用:yǐnyòng", "了:le", "几十:jǐshí", "项:xiàng", "统计:tǒngjì", "数据:shùjù", "。:."),
        correctAnswer = "这,篇,学术,论文,引用,了,几十,项,统计,数据,。",
        audioToSpeak = "这篇学术论文引用了几十项统计数据。"
    ),

    Exercise(
        id = "u102_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s3_p2_m3_1", "篇", "piān", "satuan esai/makalah"),
            MatchPairItem("u102_s3_p2_m3_2", "片", "piàn", "keping/hamparan/irisan"),
            MatchPairItem("u102_s3_p2_m3_3", "论文", "lùnwén", "makalah ilmiah"),
            MatchPairItem("u102_s3_p2_m3_4", "草原", "cǎoyuán", "padang rumput")
        )
    ),

    Exercise(
        id = "u102_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan artikel / makalah",
        sentenceWithBlank = "篇 (________)",
        targetHanzi = "篇",
        targetPinyin = "piān",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "篇"
    ),

    Exercise(
        id = "u102_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di balik pegunungan itu terbentang satu hamparan padang rumput hijau yang sangat luas.",
        targetHanzi = "翻过 山岭 后 ， 眼前 出现 一 片 辽阔 的 草原 。",
        targetPinyin = "Fānguò shānlǐng hòu , yǎnqián chūxiàn yí piàn liáokuò de cǎoyuán .",
        wordChips = listOf("翻过:Fānguò", "山岭:shānlǐng", "后:hòu", "，:,", "眼前:yǎnqián", "出现:chūxiàn", "一:yí", "片:piàn", "辽阔:liáokuò", "的:de", "草原:cǎoyuán", "。:."),
        correctAnswer = "翻过,山岭,后,，,眼前,出现,一,片,辽阔,的,草原,。",
        illustrationRes = 0,
        audioToSpeak = "翻过山岭后，眼前出现一片辽阔的草原。"
    ),

    Exercise(
        id = "u102_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 坚持 阅读 两 篇 英文 新闻 提升 语感 。",
        targetPinyin = "Tā měitiān jiānchí yuèdú liǎng piān Yīngwén xīnwén tíshēng yǔgǎn .",
        targetTranslation = "Setiap hari dia tekun membaca dua artikel berita bahasa Inggris untuk melatih kepekaan bahasa.",
        correctAnswer = "Tā měitiān jiānchí yuèdú liǎng piān Yīngwén xīnwén tíshēng yǔgǎn .\n他 每天 坚持 阅读 两 篇 英文 新闻 提升 语感 。",
        options = listOf(
            "Tā měitiān jiānchí yuèdú liǎng piān Yīngwén xīnwén tíshēng yǔgǎn .\n他 每天 坚持 阅读 两 篇 英文 新闻 提升 语感 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "他每天坚持阅读两篇英文新闻提升语感。"
    ),

    Exercise(
        id = "u102_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "片",
        targetPinyin = "piàn",
        targetTranslation = "irisan / hamparan / keping",
        correctAnswer = "irisan / hamparan / keping",
        audioToSpeak = "片",
        pictureOptions = listOf(
            PictureOption("u102_s3_p2_opt7_1", "irisan / hamparan / keping", "", R.drawable.art_food_bread, true),
            PictureOption("u102_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u102_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u102_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u102_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "irisan / hamparan / keping",
        sentenceWithBlank = "片 (________)",
        targetHanzi = "片",
        targetPinyin = "piàn",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "片"
    ),

    Exercise(
        id = "u102_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Untuk sarapan ia makan dua lembar roti gandum dan minum segelas susu hangat.",
        targetHanzi = "早餐 他 吃 了 两 片 全麦 面包 和 一 杯 牛奶 。",
        targetPinyin = "Zǎocān tā chī le liǎng piàn quánmài miànbāo hé yì bēi niúnǎi .",
        wordChips = listOf("早餐:Zǎocān", "他:tā", "吃:chī", "了:le", "两:liǎng", "片:piàn", "全麦:quánmài", "面包:miànbāo", "和:hé", "一:yì", "杯:bēi", "牛奶:niúnǎi", "。:."),
        correctAnswer = "早餐,他,吃,了,两,片,全麦,面包,和,一,杯,牛奶,。",
        audioToSpeak = "早餐他吃了两片全麦面包和一杯牛奶。"
    ),

    Exercise(
        id = "u102_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s3_p2_m10_1", "篇", "piān", "satuan tulisan"),
            MatchPairItem("u102_s3_p2_m10_2", "片", "piàn", "lembar / bidang luas"),
            MatchPairItem("u102_s3_p2_m10_3", "辽阔", "liáokuò", "luas membentang"),
            MatchPairItem("u102_s3_p2_m10_4", "全麦", "quánmài", "gandum utuh")
        )
    )
)
