package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage2Part1Exercises = listOf(
    Exercise(
        id = "u179_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对比",
        targetPinyin = "duìbǐ",
        targetTranslation = "membandingkan / kontras",
        correctAnswer = "membandingkan / kontras",
        audioToSpeak = "对比",
        pictureOptions = listOf(
            PictureOption("u179_s2_p1_opt1_1", "membandingkan / kontras", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u179_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分别",
        targetPinyin = "fēnbié",
        targetTranslation = "masing-masing / berpisah",
        correctAnswer = "masing-masing / berpisah",
        audioToSpeak = "分别",
        pictureOptions = listOf(
            PictureOption("u179_s2_p1_opt2_1", "masing-masing / berpisah", "", R.drawable.art_pos_left, true),
            PictureOption("u179_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u179_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u179_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s2_p1_m3_1", "对比", "duìbǐ", "membandingkan / kontras"),
            MatchPairItem("u179_s2_p1_m3_2", "分别", "fēnbié", "masing-masing / berpisah"),
            MatchPairItem("u179_s2_p1_m3_3", "过度", "guòdù", "berlebihan"),
            MatchPairItem("u179_s2_p1_m3_4", "极其", "jíqí", "sangat / amat")
        )
    ),

    Exercise(
        id = "u179_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membandingkan / kontras",
        sentenceWithBlank = "对比 (________)",
        targetHanzi = "对比",
        targetPinyin = "duìbǐ",
        correctAnswer = "duibi",
        keyboardKeys = listOf("d", "u", "i", "b", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "对比"
    ),

    Exercise(
        id = "u179_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masing-masing / berpisah",
        sentenceWithBlank = "分别 (________)",
        targetHanzi = "分别",
        targetPinyin = "fēnbié",
        correctAnswer = "fenbie",
        keyboardKeys = listOf("f", "e", "n", "b", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分别"
    ),

    Exercise(
        id = "u179_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 仔细 对比 ， 我 最终 选 了 性价比 更 高 的 那 款 。",
        targetPinyin = "Tōngguò zǐxì duìbǐ , wǒ zuìzhōng xuǎn le xìngjiàbǐ gèng gāo de nà kuǎn .",
        targetTranslation = "Setelah membandingkan dengan teliti, saya akhirnya memilih yang lebih sepadan harganya.",
        correctAnswer = "Setelah membandingkan dengan teliti, saya akhirnya memilih yang lebih sepadan harganya.",
        audioToSpeak = "通过仔细对比，我最终选了性价比更高的那款。",
        options = listOf(
            "Setelah membandingkan dengan teliti, saya akhirnya memilih yang lebih sepadan harganya.",
            "Mereka masing-masing memesan kopi dan teh hangat.",
            "Olahraga berlebihan justru bisa melukai lutut.",
            "Pemandangan matahari terbit di puncak gunung amat indah."
        )
    ),

    Exercise(
        id = "u179_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 两 人 分别 负责 市场 推广 和 客户 服务 。",
        targetPinyin = "Tāmen liǎng rén fēnbié fùzé shìchǎng tuīguǎng hé kèhù fúwù .",
        targetTranslation = "Mereka berdua masing-masing bertanggung jawab atas pemasaran dan layanan pelanggan.",
        correctAnswer = "Mereka berdua masing-masing bertanggung jawab atas pemasaran dan layanan pelanggan.",
        illustrationRes = 0,
        audioToSpeak = "他们两人分别负责市场推广和客户服务。",
        options = listOf(
            "Mereka berdua masing-masing bertanggung jawab atas pemasaran dan layanan pelanggan.",
            "Kontras warna lukisan ini sangat kuat dan mencolok.",
            "Jangan bekerja berlebihan sampai lupa makan siang.",
            "Kesempatan kerja sama ini amat berharga bagi kami."
        )
    ),

    Exercise(
        id = "u179_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taruh kedua foto berdampingan untuk dibandingkan, perubahannya besar sekali.",
        targetHanzi = "把 两 张 照片 放 在 一起 对比 ， 变化 太 大 了 。",
        targetPinyin = "Bǎ liǎng zhāng zhàopiàn fàng zài yìqǐ duìbǐ , biànhuà tài dà le .",
        wordChips = listOf("把:Bǎ", "两:liǎng", "张:zhāng", "照片:zhàopiàn", "放:fàng", "在:zài", "一起:yìqǐ", "对比:duìbǐ", "，:,", "变化:biànhuà", "太:tài", "大:dà", "了:le", "。:."),
        correctAnswer = "把,两,张,照片,放,在,一起,对比,，,变化,太,大,了,。",
        illustrationRes = 0,
        audioToSpeak = "把两张照片放在一起对比，变化太大了。"
    ),

    Exercise(
        id = "u179_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketiga guru ini masing-masing berasal dari Beijing, Shanghai, dan Chengdu.",
        targetHanzi = "这 三 位 老师 分别 来自 北京 、 上海 和 成都 。",
        targetPinyin = "Zhè sān wèi lǎoshī fēnbié láizì Běijīng , Shànghǎi hé Chéngdū .",
        wordChips = listOf("这:Zhè", "三:sān", "位:wèi", "老师:lǎoshī", "分别:fēnbié", "来自:láizì", "北京:Běijīng", "、:,", "上海:Shànghǎi", "和:hé", "成都:Chéngdū", "。:."),
        correctAnswer = "这,三,位,老师,分别,来自,北京,、,上海,和,成都,。",
        audioToSpeak = "这三位老师分别来自北京、上海和成都。"
    ),

    Exercise(
        id = "u179_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum membeli barang, membandingkan dulu tidak pernah salah.",
        targetHanzi = "买 东西 前 货比三家 对比 一下 总 没 错 。",
        targetPinyin = "Mǎi dōngxi qián huòbǐsānjiā duìbǐ yíxià zǒng méi cuò .",
        wordChips = listOf("买:Mǎi", "东西:dōngxi", "前:qián", "货比三家:huòbǐsānjiā", "对比:duìbǐ", "一下:yíxià", "总:zǒng", "没:méi", "错:cuò", "。:."),
        correctAnswer = "买,东西,前,货比三家,对比,一下,总,没,错,。",
        audioToSpeak = "买东西前货比三家对比一下总没错。"
    )
)

val bab179Stage2Part2Exercises = listOf(
    Exercise(
        id = "u179_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过度",
        targetPinyin = "guòdù",
        targetTranslation = "berlebihan",
        correctAnswer = "berlebihan",
        audioToSpeak = "过度",
        pictureOptions = listOf(
            PictureOption("u179_s2_p2_opt1_1", "berlebihan", "", R.drawable.art_med_headache, true),
            PictureOption("u179_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u179_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u179_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极其",
        targetPinyin = "jíqí",
        targetTranslation = "sangat / amat",
        correctAnswer = "sangat / amat",
        audioToSpeak = "极其",
        pictureOptions = listOf(
            PictureOption("u179_s2_p2_opt2_1", "sangat / amat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u179_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u179_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u179_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s2_p2_m3_1", "对比", "duìbǐ", "membandingkan / kontras"),
            MatchPairItem("u179_s2_p2_m3_2", "分别", "fēnbié", "masing-masing / berpisah"),
            MatchPairItem("u179_s2_p2_m3_3", "过度", "guòdù", "berlebihan"),
            MatchPairItem("u179_s2_p2_m3_4", "极其", "jíqí", "sangat / amat")
        )
    ),

    Exercise(
        id = "u179_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlebihan",
        sentenceWithBlank = "过度 (________)",
        targetHanzi = "过度",
        targetPinyin = "guòdù",
        correctAnswer = "guodu",
        keyboardKeys = listOf("g", "u", "o", "d", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "过度"
    ),

    Exercise(
        id = "u179_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat / amat",
        sentenceWithBlank = "极其 (________)",
        targetHanzi = "极其",
        targetPinyin = "jíqí",
        correctAnswer = "jiqi",
        keyboardKeys = listOf("j", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "极其"
    ),

    Exercise(
        id = "u179_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过度 劳累 会 降低 人体 的 免疫力 。",
        targetPinyin = "Guòdù láolèi huì jiàngdī réntǐ de miǎnyìlì .",
        targetTranslation = "Kelelahan berlebihan dapat menurunkan daya tahan tubuh.",
        correctAnswer = "Kelelahan berlebihan dapat menurunkan daya tahan tubuh.",
        audioToSpeak = "过度劳累会降低人体的免疫力。",
        options = listOf(
            "Kelelahan berlebihan dapat menurunkan daya tahan tubuh.",
            "Ia mengerjakan setiap detail tugasnya dengan amat teliti.",
            "Mari kita bandingkan data penjualan tahun ini dan tahun lalu.",
            "Setelah lulus, teman-teman pun berpisah ke kota masing-masing."
        )
    ),

    Exercise(
        id = "u179_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 位 教授 对 学生 的 论文 要求 极其 严格 。",
        targetPinyin = "Zhè wèi jiàoshòu duì xuésheng de lùnwén yāoqiú jíqí yángé .",
        targetTranslation = "Profesor ini amat ketat terhadap skripsi mahasiswanya.",
        correctAnswer = "Profesor ini amat ketat terhadap skripsi mahasiswanya.",
        illustrationRes = 0,
        audioToSpeak = "这位教授对学生的论文要求极其严格。",
        options = listOf(
            "Profesor ini amat ketat terhadap skripsi mahasiswanya.",
            "Penggunaan ponsel berlebihan membuat mata cepat lelah.",
            "Perbandingan kedua metode ini sangat jelas.",
            "Kedua tim masing-masing mendapat medali emas dan perak."
        )
    ),

    Exercise(
        id = "u179_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jangan mengemas barang secara berlebihan, usahakan lebih ramah lingkungan.",
        targetHanzi = "请 不要 过度 包装 商品 ， 尽量 环保 一些 。",
        targetPinyin = "Qǐng búyào guòdù bāozhuāng shāngpǐn , jǐnliàng huánbǎo yìxiē .",
        wordChips = listOf("请:Qǐng", "不要:búyào", "过度:guòdù", "包装:bāozhuāng", "商品:shāngpǐn", "，:,", "尽量:jǐnliàng", "环保:huánbǎo", "一些:yìxiē", "。:."),
        correctAnswer = "请,不要,过度,包装,商品,，,尽量,环保,一些,。",
        illustrationRes = 0,
        audioToSpeak = "请不要过度包装商品，尽量环保一些。"
    ),

    Exercise(
        id = "u179_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman kali ini amat berharga bagi saya.",
        targetHanzi = "这 次 经历 对 我 来说 极其 宝贵 。",
        targetPinyin = "Zhè cì jīnglì duì wǒ láishuō jíqí bǎoguì .",
        wordChips = listOf("这:Zhè", "次:cì", "经历:jīnglì", "对:duì", "我:wǒ", "来说:láishuō", "极其:jíqí", "宝贵:bǎoguì", "。:."),
        correctAnswer = "这,次,经历,对,我,来说,极其,宝贵,。",
        audioToSpeak = "这次经历对我来说极其宝贵。"
    ),

    Exercise(
        id = "u179_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tampak amat tenang saat menjawab pertanyaan.",
        targetHanzi = "他 回答 问题 时 表现 得 极其 冷静 。",
        targetPinyin = "Tā huídá wèntí shí biǎoxiàn de jíqí lěngjìng .",
        wordChips = listOf("他:Tā", "回答:huídá", "问题:wèntí", "时:shí", "表现:biǎoxiàn", "得:de", "极其:jíqí", "冷静:lěngjìng", "。:."),
        correctAnswer = "他,回答,问题,时,表现,得,极其,冷静,。",
        audioToSpeak = "他回答问题时表现得极其冷静。"
    )
)
