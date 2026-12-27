package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage4Part1Exercises = listOf(
    Exercise(
        id = "u183_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调整",
        targetPinyin = "tiáozhěng",
        targetTranslation = "menyesuaikan",
        correctAnswer = "menyesuaikan",
        audioToSpeak = "调整",
        pictureOptions = listOf(
            PictureOption("u183_s4_p1_opt1_1", "menyesuaikan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u183_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u183_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u183_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推动",
        targetPinyin = "tuīdòng",
        targetTranslation = "mendorong / memajukan",
        correctAnswer = "mendorong / memajukan",
        audioToSpeak = "推动",
        pictureOptions = listOf(
            PictureOption("u183_s4_p1_opt2_1", "mendorong / memajukan", "", R.drawable.art_pos_right, true),
            PictureOption("u183_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u183_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u183_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u183_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s4_p1_m3_1", "调整", "tiáozhěng", "menyesuaikan"),
            MatchPairItem("u183_s4_p1_m3_2", "推动", "tuīdòng", "mendorong / memajukan"),
            MatchPairItem("u183_s4_p1_m3_3", "推进", "tuījìn", "memajukan / menjalankan"),
            MatchPairItem("u183_s4_p1_m3_4", "完整", "wánzhěng", "utuh / lengkap")
        )
    ),

    Exercise(
        id = "u183_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyesuaikan",
        sentenceWithBlank = "调整 (________)",
        targetHanzi = "调整",
        targetPinyin = "tiáozhěng",
        correctAnswer = "tiaozheng",
        keyboardKeys = listOf("t", "i", "a", "o", "z", "h", "e", "n", "g", "u", "s", "l"),
        audioToSpeak = "调整"
    ),

    Exercise(
        id = "u183_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong / memajukan",
        sentenceWithBlank = "推动 (________)",
        targetHanzi = "推动",
        targetPinyin = "tuīdòng",
        correctAnswer = "tuidong",
        keyboardKeys = listOf("t", "u", "i", "d", "o", "n", "g", "a", "e", "h", "s", "l"),
        audioToSpeak = "推动"
    ),

    Exercise(
        id = "u183_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "根据 最新 反馈 ， 我们 及时 调整 了 活动 方案 。",
        targetPinyin = "Gēnjù zuìxīn fǎnkuì , wǒmen jíshí tiáozhěng le huódòng fāng'àn .",
        targetTranslation = "Berdasarkan masukan terbaru, kami segera menyesuaikan rencana acara.",
        correctAnswer = "Berdasarkan masukan terbaru, kami segera menyesuaikan rencana acara.",
        audioToSpeak = "根据最新反馈，我们及时调整了活动方案。",
        options = listOf(
            "Berdasarkan masukan terbaru, kami segera menyesuaikan rencana acara.",
            "Inovasi teknologi mendorong kemajuan berbagai sektor industri.",
            "Pembangunan jalur kereta baru terus berjalan sesuai jadwal.",
            "Tolong pastikan dokumen yang dikumpulkan sudah lengkap."
        )
    ),

    Exercise(
        id = "u183_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科技 创新 正在 不断 推动 社会 向前 发展 。",
        targetPinyin = "Kējì chuàngxīn zhèngzài búduàn tuīdòng shèhuì xiàngqián fāzhǎn .",
        targetTranslation = "Inovasi teknologi terus mendorong masyarakat berkembang maju.",
        correctAnswer = "Inovasi teknologi terus mendorong masyarakat berkembang maju.",
        illustrationRes = 0,
        audioToSpeak = "科技创新正在不断推动社会向前发展。",
        options = listOf(
            "Inovasi teknologi terus mendorong masyarakat berkembang maju.",
            "Ia cepat menyesuaikan diri dengan lingkungan kerja baru.",
            "Kami menjalankan proyek ini tahap demi tahap dengan mantap.",
            "Ia menceritakan kronologi kejadian itu secara utuh."
        )
    ),

    Exercise(
        id = "u183_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum bertanding harus mengatur napas dan mentalitas sendiri dulu.",
        targetHanzi = "比赛 前 要 先 调整 好 自己 的 呼吸 和 心态 。",
        targetPinyin = "Bǐsài qián yào xiān tiáozhěng hǎo zìjǐ de hūxī hé xīntài .",
        wordChips = listOf("比赛:Bǐsài", "前:qián", "要:yào", "先:xiān", "调整:tiáozhěng", "好:hǎo", "自己:zìjǐ", "的:de", "呼吸:hūxī", "和:hé", "心态:xīntài", "。:."),
        correctAnswer = "比赛,前,要,先,调整,好,自己,的,呼吸,和,心态,。",
        illustrationRes = 0,
        audioToSpeak = "比赛前要先调整好自己的呼吸和心态。"
    ),

    Exercise(
        id = "u183_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebijakan ini mendorong penyebaran mobil energi baru secara kuat.",
        targetHanzi = "这 项 政策 有力 地 推动 了 新能源 汽车 的 普及 。",
        targetPinyin = "Zhè xiàng zhèngcè yǒulì de tuīdòng le xīnnéngyuán qìchē de pǔjí .",
        wordChips = listOf("这:Zhè", "项:xiàng", "政策:zhèngcè", "有力:yǒulì", "地:de", "推动:tuīdòng", "了:le", "新能源:xīnnéngyuán", "汽车:qìchē", "的:de", "普及:pǔjí", "。:."),
        correctAnswer = "这,项,政策,有力,地,推动,了,新能源,汽车,的,普及,。",
        audioToSpeak = "这项政策有力地推动了新能源汽车的普及。"
    ),

    Exercise(
        id = "u183_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena faktor cuaca, jadwal penerbangan disesuaikan seperlunya.",
        targetHanzi = "由于 天气 原因 ， 航班 时间 做 了 适当 调整 。",
        targetPinyin = "Yóuyú tiānqì yuányīn , hángbān shíjiān zuò le shìdàng tiáozhěng .",
        wordChips = listOf("由于:Yóuyú", "天气:tiānqì", "原因:yuányīn", "，:,", "航班:hángbān", "时间:shíjiān", "做:zuò", "了:le", "适当:shìdàng", "调整:tiáozhěng", "。:."),
        correctAnswer = "由于,天气,原因,，,航班,时间,做,了,适当,调整,。",
        audioToSpeak = "由于天气原因，航班时间做了适当调整。"
    )
)

val bab183Stage4Part2Exercises = listOf(
    Exercise(
        id = "u183_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推进",
        targetPinyin = "tuījìn",
        targetTranslation = "memajukan / menjalankan",
        correctAnswer = "memajukan / menjalankan",
        audioToSpeak = "推进",
        pictureOptions = listOf(
            PictureOption("u183_s4_p2_opt1_1", "memajukan / menjalankan", "", R.drawable.art_pos_front, true),
            PictureOption("u183_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u183_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u183_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u183_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完整",
        targetPinyin = "wánzhěng",
        targetTranslation = "utuh / lengkap",
        correctAnswer = "utuh / lengkap",
        audioToSpeak = "完整",
        pictureOptions = listOf(
            PictureOption("u183_s4_p2_opt2_1", "utuh / lengkap", "", R.drawable.art_eval_trophy, true),
            PictureOption("u183_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u183_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s4_p2_m3_1", "调整", "tiáozhěng", "menyesuaikan"),
            MatchPairItem("u183_s4_p2_m3_2", "推动", "tuīdòng", "mendorong / memajukan"),
            MatchPairItem("u183_s4_p2_m3_3", "推进", "tuījìn", "memajukan / menjalankan"),
            MatchPairItem("u183_s4_p2_m3_4", "完整", "wánzhěng", "utuh / lengkap")
        )
    ),

    Exercise(
        id = "u183_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memajukan / menjalankan",
        sentenceWithBlank = "推进 (________)",
        targetHanzi = "推进",
        targetPinyin = "tuījìn",
        correctAnswer = "tuijin",
        keyboardKeys = listOf("t", "u", "i", "j", "n", "a", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "推进"
    ),

    Exercise(
        id = "u183_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utuh / lengkap",
        sentenceWithBlank = "完整 (________)",
        targetHanzi = "完整",
        targetPinyin = "wánzhěng",
        correctAnswer = "wanzheng",
        keyboardKeys = listOf("w", "a", "n", "z", "h", "e", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "完整"
    ),

    Exercise(
        id = "u183_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "各项 准备 工作 正 按照 计划 稳步 推进 。",
        targetPinyin = "Gèxiàng zhǔnbèi gōngzuò zhèng ànzhào jìhuà wěnbù tuījìn .",
        targetTranslation = "Berbagai pekerjaan persiapan sedang berjalan maju dengan mantap sesuai rencana.",
        correctAnswer = "Berbagai pekerjaan persiapan sedang berjalan maju dengan mantap sesuai rencana.",
        audioToSpeak = "各项准备工作正按照计划稳步推进。",
        options = listOf(
            "Berbagai pekerjaan persiapan sedang berjalan maju dengan mantap sesuai rencana.",
            "Museum ini menyimpan kerangka fosil yang sangat utuh.",
            "Kami perlu menyesuaikan anggaran belanja bulan ini.",
            "Kerja sama antarnegara mendorong pertumbuhan perdagangan."
        )
    ),

    Exercise(
        id = "u183_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 填写 完整 的 个人 信息 后 再 点击 提交 。",
        targetPinyin = "Qǐng tiánxiě wánzhěng de gèrén xìnxī hòu zài diǎnjī tíjiāo .",
        targetTranslation = "Silakan isi data pribadi secara lengkap lalu klik kirim.",
        correctAnswer = "Silakan isi data pribadi secara lengkap lalu klik kirim.",
        illustrationRes = 0,
        audioToSpeak = "请填写完整的个人信息后再点击提交。",
        options = listOf(
            "Silakan isi data pribadi secara lengkap lalu klik kirim.",
            "Proyek perbaikan taman kota terus dijalankan sepanjang musim semi.",
            "Saya sedang menyesuaikan jadwal olahraga pagi.",
            "Pendidikan bermutu mendorong kemajuan generasi muda."
        )
    ),

    Exercise(
        id = "u183_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sedang aktif memajukan proyek kerja sama lingkungan ini.",
        targetHanzi = "我们 正在 积极 推进 这 项 环保 合作 项目 。",
        targetPinyin = "Wǒmen zhèngzài jījí tuījìn zhè xiàng huánbǎo hézuò xiàngmù .",
        wordChips = listOf("我们:Wǒmen", "正在:zhèngzài", "积极:jījí", "推进:tuījìn", "这:zhè", "项:xiàng", "环保:huánbǎo", "合作:hézuò", "项目:xiàngmù", "。:."),
        correctAnswer = "我们,正在,积极,推进,这,项,环保,合作,项目,。",
        illustrationRes = 0,
        audioToSpeak = "我们正在积极推进这项环保合作项目。"
    ),

    Exercise(
        id = "u183_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tembok kota tua ini hingga kini terjaga dengan sangat utuh.",
        targetHanzi = "这 座 古城 的 城墙 至今 保存 得 非常 完整 。",
        targetPinyin = "Zhè zuò gǔchéng de chéngqiáng zhìjīn bǎocún de fēicháng wánzhěng .",
        wordChips = listOf("这:Zhè", "座:zuò", "古城:gǔchéng", "的:de", "城墙:chéngqiáng", "至今:zhìjīn", "保存:bǎocún", "得:de", "非常:fēicháng", "完整:wánzhěng", "。:."),
        correctAnswer = "这,座,古城,的,城墙,至今,保存,得,非常,完整,。",
        audioToSpeak = "这座古城的城墙至今保存得非常完整。"
    ),

    Exercise(
        id = "u183_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong ceritakan kisah barusan sekali lagi secara utuh ya.",
        targetHanzi = "请 把 刚才 的 故事 完整 地 讲 一遍 吧 。",
        targetPinyin = "Qǐng bǎ gāngcái de gùshi wánzhěng de jiǎng yíbiàn ba .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "刚才:gāngcái", "的:de", "故事:gùshi", "完整:wánzhěng", "地:de", "讲:jiǎng", "一遍:yíbiàn", "吧:ba", "。:."),
        correctAnswer = "请,把,刚才,的,故事,完整,地,讲,一遍,吧,。",
        audioToSpeak = "请把刚才的故事完整地讲一遍吧。"
    )
)
