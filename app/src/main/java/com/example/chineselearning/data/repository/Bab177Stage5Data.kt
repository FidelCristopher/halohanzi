package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage5Part1Exercises = listOf(
    Exercise(
        id = "u177_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "研发",
        targetPinyin = "yánfā",
        targetTranslation = "riset & pengembangan",
        correctAnswer = "riset & pengembangan",
        audioToSpeak = "研发",
        pictureOptions = listOf(
            PictureOption("u177_s5_p1_opt1_1", "riset & pengembangan", "", R.drawable.art_digi_internet, true),
            PictureOption("u177_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u177_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增",
        targetPinyin = "zēng",
        targetTranslation = "bertambah / meningkat",
        correctAnswer = "bertambah / meningkat",
        audioToSpeak = "增",
        pictureOptions = listOf(
            PictureOption("u177_s5_p1_opt2_1", "bertambah / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u177_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u177_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s5_p1_m3_1", "研发", "yánfā", "riset & pengembangan"),
            MatchPairItem("u177_s5_p1_m3_2", "增", "zēng", "bertambah / meningkat"),
            MatchPairItem("u177_s5_p1_m3_3", "展览", "zhǎnlǎn", "pameran"),
            MatchPairItem("u177_s5_p1_m3_4", "转变", "zhuǎnbiàn", "berubah / bertransformasi")
        )
    ),

    Exercise(
        id = "u177_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "riset & pengembangan",
        sentenceWithBlank = "研发 (________)",
        targetHanzi = "研发",
        targetPinyin = "yánfā",
        correctAnswer = "yanfa",
        keyboardKeys = listOf("y", "a", "n", "f", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "研发"
    ),

    Exercise(
        id = "u177_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertambah / meningkat",
        sentenceWithBlank = "增 (________)",
        targetHanzi = "增",
        targetPinyin = "zēng",
        correctAnswer = "zeng",
        keyboardKeys = listOf("z", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "增"
    ),

    Exercise(
        id = "u177_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 每年 都 投入 大量 资金 用于 新 产品 研发 。",
        targetPinyin = "Gōngsī měinián dōu tóurù dàliàng zījīn yòngyú xīn chǎnpǐn yánfā .",
        targetTranslation = "Perusahaan setiap tahun menginvestasikan dana besar untuk riset dan pengembangan produk baru.",
        correctAnswer = "Perusahaan setiap tahun menginvestasikan dana besar untuk riset dan pengembangan produk baru.",
        audioToSpeak = "公司每年都投入大量资金用于新产品研发。",
        options = listOf(
            "Perusahaan setiap tahun menginvestasikan dana besar untuk riset dan pengembangan produk baru.",
            "Jumlah pengunjung taman kota bertambah drastis saat akhir pekan.",
            "Akhir pekan ini saya ingin melihat pameran seni di museum.",
            "Setelah berdiskusi panjang, cara pandangnya mulai berubah."
        )
    ),

    Exercise(
        id = "u177_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 报名 学习 中文 的 学生 人数 只 增 不 减 。",
        targetPinyin = "Jīnnián bàomíng xuéxí Zhōngwén de xuésheng rénshù zhǐ zēng bù jiǎn .",
        targetTranslation = "Tahun ini jumlah siswa yang mendaftar belajar Mandarin terus bertambah tanpa berkurang.",
        correctAnswer = "Tahun ini jumlah siswa yang mendaftar belajar Mandarin terus bertambah tanpa berkurang.",
        illustrationRes = 0,
        audioToSpeak = "今年报名学习中文的学生人数只增不减。",
        options = listOf(
            "Tahun ini jumlah siswa yang mendaftar belajar Mandarin terus bertambah tanpa berkurang.",
            "Tim riset dan pengembangan berhasil menciptakan baterai tahan lama.",
            "Pameran teknologi ini terbuka gratis untuk umum.",
            "Perusahaan tradisional mulai bertransformasi ke arah digital."
        )
    ),

    Exercise(
        id = "u177_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim ini khusus menangani riset dan pengembangan kecerdasan buatan.",
        targetHanzi = "这 支 团队 专门 负责 人工智能 的 研发 。",
        targetPinyin = "Zhè zhī tuánduì zhuānmén fùzé réngōngzhìnéng de yánfā .",
        wordChips = listOf("这:Zhè", "支:zhī", "团队:tuánduì", "专门:zhuānmén", "负责:fùzé", "人工智能:réngōngzhìnéng", "的:de", "研发:yánfā", "。:."),
        correctAnswer = "这,支,团队,专门,负责,人工智能,的,研发,。",
        illustrationRes = 0,
        audioToSpeak = "这支团队专门负责人工智能的研发。"
    ),

    Exercise(
        id = "u177_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir-akhir ini cuaca menghangat, pengunjung taman meningkat tajam.",
        targetHanzi = "最近 天气 转 暖 ， 公园 里 的 游客 猛 增 。",
        targetPinyin = "Zuìjìn tiānqì zhuǎn nuǎn , gōngyuán lǐ de yóukè měng zēng .",
        wordChips = listOf("最近:Zuìjìn", "天气:tiānqì", "转:zhuǎn", "暖:nuǎn", "，:,", "公园:gōngyuán", "里:lǐ", "的:de", "游客:yóukè", "猛:měng", "增:zēng", "。:."),
        correctAnswer = "最近,天气,转,暖,，,公园,里,的,游客,猛,增,。",
        audioToSpeak = "最近天气转暖，公园里的游客猛增。"
    ),

    Exercise(
        id = "u177_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perangkat lunak hasil riset mandiri mereka sudah mulai digunakan.",
        targetHanzi = "他们 自主 研发 的 软件 已经 投入 使用 了 。",
        targetPinyin = "Tāmen zìzhǔ yánfā de ruǎnjiàn yǐjīng tóurù shǐyòng le .",
        wordChips = listOf("他们:Tāmen", "自主:zìzhǔ", "研发:yánfā", "的:de", "软件:ruǎnjiàn", "已经:yǐjīng", "投入:tóurù", "使用:shǐyòng", "了:le", "。:."),
        correctAnswer = "他们,自主,研发,的,软件,已经,投入,使用,了,。",
        audioToSpeak = "他们自主研发的软件已经投入使用了。"
    )
)

val bab177Stage5Part2Exercises = listOf(
    Exercise(
        id = "u177_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展览",
        targetPinyin = "zhǎnlǎn",
        targetTranslation = "pameran",
        correctAnswer = "pameran",
        audioToSpeak = "展览",
        pictureOptions = listOf(
            PictureOption("u177_s5_p2_opt1_1", "pameran", "", R.drawable.art_hobby_painting, true),
            PictureOption("u177_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u177_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u177_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转变",
        targetPinyin = "zhuǎnbiàn",
        targetTranslation = "berubah / bertransformasi",
        correctAnswer = "berubah / bertransformasi",
        audioToSpeak = "转变",
        pictureOptions = listOf(
            PictureOption("u177_s5_p2_opt2_1", "berubah / bertransformasi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u177_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u177_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s5_p2_m3_1", "研发", "yánfā", "riset & pengembangan"),
            MatchPairItem("u177_s5_p2_m3_2", "增", "zēng", "bertambah / meningkat"),
            MatchPairItem("u177_s5_p2_m3_3", "展览", "zhǎnlǎn", "pameran"),
            MatchPairItem("u177_s5_p2_m3_4", "转变", "zhuǎnbiàn", "berubah / bertransformasi")
        )
    ),

    Exercise(
        id = "u177_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pameran",
        sentenceWithBlank = "展览 (________)",
        targetHanzi = "展览",
        targetPinyin = "zhǎnlǎn",
        correctAnswer = "zhanlan",
        keyboardKeys = listOf("z", "h", "a", "n", "l", "e", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "展览"
    ),

    Exercise(
        id = "u177_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah / bertransformasi",
        sentenceWithBlank = "转变 (________)",
        targetHanzi = "转变",
        targetPinyin = "zhuǎnbiàn",
        correctAnswer = "zhuanbian",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "b", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "转变"
    ),

    Exercise(
        id = "u177_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 下午 我们 一起 去 艺术馆 看 摄影 展览 吧 。",
        targetPinyin = "Míngtiān xiàwǔ wǒmen yìqǐ qù yìshùguǎn kàn shèyǐng zhǎnlǎn ba .",
        targetTranslation = "Besok sore ayo kita pergi ke galeri seni melihat pameran fotografi.",
        correctAnswer = "Besok sore ayo kita pergi ke galeri seni melihat pameran fotografi.",
        audioToSpeak = "明天下午我们一起去艺术馆看摄影展览吧。",
        options = listOf(
            "Besok sore ayo kita pergi ke galeri seni melihat pameran fotografi.",
            "Sikapnya terhadap olahraga berubah total sejak tahun lalu.",
            "Pusat riset dan pengembangan itu mempekerjakan ratusan insinyur.",
            "Penjualan toko daring mereka meningkat tajam bulan ini."
        )
    ),

    Exercise(
        id = "u177_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "随着 年龄 增长 ， 他 对 生活 的 态度 发生 了 转变 。",
        targetPinyin = "Suízhe niánlíng zēngzhǎng , tā duì shēnghuó de tàidù fāshēng le zhuǎnbiàn .",
        targetTranslation = "Seiring bertambahnya usia, sikapnya terhadap hidup mengalami perubahan.",
        correctAnswer = "Seiring bertambahnya usia, sikapnya terhadap hidup mengalami perubahan.",
        illustrationRes = 0,
        audioToSpeak = "随着年龄增长，他对生活的态度发生了转变。",
        options = listOf(
            "Seiring bertambahnya usia, sikapnya terhadap hidup mengalami perubahan.",
            "Pameran buku internasional itu akan berlangsung selama seminggu.",
            "Mereka sedang mengembangkan obat baru di laboratorium.",
            "Volume pesanan bertambah dua kali lipat menjelang liburan."
        )
    ),

    Exercise(
        id = "u177_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran teknologi kali ini menarik banyak keluarga datang berkunjung.",
        targetHanzi = "这 次 科技 展览 吸引 了 很 多 家庭 来 参观 。",
        targetPinyin = "Zhè cì kējì zhǎnlǎn xīyǐn le hěn duō jiātíng lái cānguān .",
        wordChips = listOf("这:Zhè", "次:cì", "科技:kējì", "展览:zhǎnlǎn", "吸引:xīyǐn", "了:le", "很:hěn", "多:duō", "家庭:jiātíng", "来:lái", "参观:cānguān", "。:."),
        correctAnswer = "这,次,科技,展览,吸引,了,很,多,家庭,来,参观,。",
        illustrationRes = 0,
        audioToSpeak = "这次科技展览吸引了很多家庭来参观。"
    ),

    Exercise(
        id = "u177_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pola pikirnya sedang perlahan mengalami perubahan.",
        targetHanzi = "他 的 观念 正在 慢慢 发生 转变 。",
        targetPinyin = "Tā de guānniàn zhèngzài mànmàn fāshēng zhuǎnbiàn .",
        wordChips = listOf("他:Tā", "的:de", "观念:guānniàn", "正在:zhèngzài", "慢慢:mànmàn", "发生:fāshēng", "转变:zhuǎnbiàn", "。:."),
        correctAnswer = "他,的,观念,正在,慢慢,发生,转变,。",
        audioToSpeak = "他的观念正在慢慢发生转变。"
    ),

    Exercise(
        id = "u177_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu mengubah pola pikir dan mencari cara yang lebih efektif.",
        targetHanzi = "我们 需要 转变 思路 ， 寻找 更 有效 的 办法 。",
        targetPinyin = "Wǒmen xūyào zhuǎnbiàn sīlù , xúnzhǎo gèng yǒuxiào de bànfǎ .",
        wordChips = listOf("我们:Wǒmen", "需要:xūyào", "转变:zhuǎnbiàn", "思路:sīlù", "，:,", "寻找:xúnzhǎo", "更:gèng", "有效:yǒuxiào", "的:de", "办法:bànfǎ", "。:."),
        correctAnswer = "我们,需要,转变,思路,，,寻找,更,有效,的,办法,。",
        audioToSpeak = "我们需要转变思路，寻找更有效的办法。"
    )
)
