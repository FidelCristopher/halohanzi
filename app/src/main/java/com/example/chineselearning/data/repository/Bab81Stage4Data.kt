package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage4Part1Exercises = listOf(
    Exercise(
        id = "u81_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "落",
        targetPinyin = "luò",
        targetTranslation = "jatuh / mendarat",
        correctAnswer = "jatuh / mendarat",
        audioToSpeak = "落",
        pictureOptions = listOf(
            PictureOption("u81_s4_p1_opt1_1", "jatuh / mendarat", "", R.drawable.art_pos_down, true),
            PictureOption("u81_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u81_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u81_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u81_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan sampai paspor dan barang berharga tertinggal di pesawat.",
        targetHanzi = "别 把 护照 落 在 飞机 上 了 。",
        targetPinyin = "Bié bǎ hùzhào luò zài fēijī shàng le .",
        wordChips = listOf("别:Bié", "把:bǎ", "护照:hùzhào", "落:luò", "在:zài", "飞机:fēijī", "上:shàng", "了:le", "。:."),
        correctAnswer = "别,把,护照,落,在,飞机,上,了,。",
        audioToSpeak = "别把护照落在飞机上了。"
    ),

    Exercise(
        id = "u81_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s4_p1_m3_1", "落", "luò", "jatuh / tertinggal"),
            MatchPairItem("u81_s4_p1_m3_2", "签证", "qiānzhèng", "visa"),
            MatchPairItem("u81_s4_p1_m3_3", "大使馆", "dàshǐguǎn", "kedutaan besar"),
            MatchPairItem("u81_s4_p1_m3_4", "出国", "chūguó", "pergi ke luar negeri")
        )
    ),

    Exercise(
        id = "u81_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh / mendarat",
        sentenceWithBlank = "落 (________)",
        targetHanzi = "落",
        targetPinyin = "luò",
        correctAnswer = "luo",
        keyboardKeys = listOf("l", "u", "o", "a", "e", "i", "n", "g", "d", "h", "j", "k"),
        audioToSpeak = "落"
    ),

    Exercise(
        id = "u81_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergi ke luar negeri untuk berwisata harus mengurus visa lebih awal.",
        targetHanzi = "出国 旅游 需要 提前 办理 签证 。",
        targetPinyin = "Chūguó lǚyóu xūyào tíqián bànlǐ qiānzhèng .",
        wordChips = listOf("出国:Chūguó", "旅游:lǚyóu", "需要:xūyào", "提前:tíqián", "办理:bànlǐ", "签证:qiānzhèng", "。:."),
        correctAnswer = "出国,旅游,需要,提前,办理,签证,。",
        illustrationRes = 0,
        audioToSpeak = "出国旅游需要提前办理签证。"
    ),

    Exercise(
        id = "u81_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 旅游 签证 已经 顺利 办 下来 了 。",
        targetPinyin = "Wǒ de lǚyóu qiānzhèng yǐjīng shùnlì bàn xiàlái le .",
        targetTranslation = "Visa wisata saya sudah berhasil diurus dengan lancar.",
        correctAnswer = "Wǒ de lǚyóu qiānzhèng yǐjīng shùnlì bàn xiàlái le .\n我 的 旅游 签证 已经 顺利 办 下来 了 。",
        options = listOf(
            "Wǒ de lǚyóu qiānzhèng yǐjīng shùnlì bàn xiàlái le .\n我 的 旅游 签证 已经 顺利 办 下来 了 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang bādiǎn guānmén .\n学校 的 图书馆 今天 晚上 八点 关门 。"
        ),
        audioToSpeak = "我的旅游签证已经顺利办下来了。"
    ),

    Exercise(
        id = "u81_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签证",
        targetPinyin = "qiānzhèng",
        targetTranslation = "visa",
        correctAnswer = "visa",
        audioToSpeak = "签证",
        pictureOptions = listOf(
            PictureOption("u81_s4_p1_opt7_1", "visa", "", R.drawable.art_edu_notebook, true),
            PictureOption("u81_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u81_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u81_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u81_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "visa",
        sentenceWithBlank = "签证 (________)",
        targetHanzi = "签证",
        targetPinyin = "qiānzhèng",
        correctAnswer = "qianzheng",
        keyboardKeys = listOf("q", "i", "a", "n", "z", "h", "e", "g", "o", "u", "d", "k"),
        audioToSpeak = "签证"
    ),

    Exercise(
        id = "u81_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur tiba, daun-daun pohon berguguran satu per satu.",
        targetHanzi = "秋天 到 了 ， 树叶 慢慢 落 下来 了 。",
        targetPinyin = "Qiūtiān dào le , shùyè mànmàn luò xiàlái le .",
        wordChips = listOf("秋天:Qiūtiān", "到:dào", "了:le", "，:,", "树叶:shùyè", "慢慢:mànmàn", "落:luò", "下来:xiàlái", "了:le", "。:."),
        correctAnswer = "秋天,到,了,，,树叶,慢慢,落,下来,了,。",
        audioToSpeak = "秋天到了，树叶慢慢落下来了。"
    ),

    Exercise(
        id = "u81_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s4_p1_m10_1", "落", "luò", "jatuh / mendarat"),
            MatchPairItem("u81_s4_p1_m10_2", "签证", "qiānzhèng", "dokumen visa"),
            MatchPairItem("u81_s4_p1_m10_3", "顺利", "shùnlì", "lancar"),
            MatchPairItem("u81_s4_p1_m10_4", "办理", "bànlǐ", "mengurus")
        )
    )
)

val bab81Stage4Part2Exercises = listOf(
    Exercise(
        id = "u81_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取",
        targetPinyin = "qǔ",
        targetTranslation = "mengambil",
        correctAnswer = "mengambil",
        audioToSpeak = "取",
        pictureOptions = listOf(
            PictureOption("u81_s4_p2_opt1_1", "mengambil", "", R.drawable.art_cloth_bag, true),
            PictureOption("u81_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u81_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u81_s4_p2_opt1_4", "masuk", "", R.drawable.art_pos_in, false)
        )
    ),

    Exercise(
        id = "u81_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah turun dari pesawat, kita pergi mengambil bagasi terlebih dahulu.",
        targetHanzi = "下 飞机 后 ， 我们 先 去 取 行李 。",
        targetPinyin = "Xià fēijī hòu , wǒmen xiān qù qǔ xíngli .",
        wordChips = listOf("下:Xià", "飞机:fēijī", "后:hòu", "，:,", "我们:wǒmen", "先:xiān", "去:qù", "取:qǔ", "行李:xíngli", "。:."),
        correctAnswer = "下,飞机,后,，,我们,先,去,取,行李,。",
        audioToSpeak = "下飞机后，我们先去取行李。"
    ),

    Exercise(
        id = "u81_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s4_p2_m3_1", "取", "qǔ", "mengambil"),
            MatchPairItem("u81_s4_p2_m3_2", "取消", "qǔxiāo", "membatalkan"),
            MatchPairItem("u81_s4_p2_m3_3", "托运", "tuōyùn", "cek-in bagasi"),
            MatchPairItem("u81_s4_p2_m3_4", "暴雨", "bàoyǔ", "hujan deras")
        )
    ),

    Exercise(
        id = "u81_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil",
        sentenceWithBlank = "取 (________)",
        targetHanzi = "取",
        targetPinyin = "qǔ",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "b", "c", "h", "x"),
        audioToSpeak = "取"
    ),

    Exercise(
        id = "u81_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena hujan badai lebat, penerbangan malam ini terpaksa dibatalkan.",
        targetHanzi = "由于 暴雨 天气 ， 今晚 的 航班 被 取消 了 。",
        targetPinyin = "Yóuyú bàoyǔ tiānqì , jīnwǎn de hángbān bèi qǔxiāo le .",
        wordChips = listOf("由于:Yóuyú", "暴雨:bàoyǔ", "天气:tiānqì", "，:,", "今晚:jīnwǎn", "的:de", "航班:hángbān", "被:bèi", "取消:qǔxiāo", "了:le", "。:."),
        correctAnswer = "由于,暴雨,天气,，,今晚,的,航班,被,取消,了,。",
        illustrationRes = 0,
        audioToSpeak = "由于暴雨天气，今晚的航班被取消了。"
    ),

    Exercise(
        id = "u81_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 银行 取 点 现金 ， 顺便 换 外币 。",
        targetPinyin = "Wǒ qù yínháng qǔ diǎn xiànjīn , shùnbiàn huàn wàibì .",
        targetTranslation = "Saya pergi ke bank mengambil sedikit uang tunai, sekalian menukar valuta asing.",
        correctAnswer = "Wǒ qù yínháng qǔ diǎn xiànjīn , shùnbiàn huàn wàibì .\n我 去 银行 取 点 现金 ， 顺便 换 外币 。",
        options = listOf(
            "Wǒ qù yínháng qǔ diǎn xiànjīn , shùnbiàn huàn wàibì .\n我 去 银行 取 点 现金 ， 顺便 换 外币 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn kèwén .\n今天 早上 老师 给 我们 讲 了 新 课文 。",
            "Zhè gè gōngyuán de qiūtiān fēngjǐng tèbié měilì .\n这 个 公园 的 秋天 风景 特别 美丽 。"
        ),
        audioToSpeak = "我去银行取点现金，顺便换外币。"
    ),

    Exercise(
        id = "u81_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取消",
        targetPinyin = "qǔxiāo",
        targetTranslation = "membatalkan",
        correctAnswer = "membatalkan",
        audioToSpeak = "取消",
        pictureOptions = listOf(
            PictureOption("u81_s4_p2_opt7_1", "membatalkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u81_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u81_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u81_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u81_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membatalkan",
        sentenceWithBlank = "取消 (________)",
        targetHanzi = "取消",
        targetPinyin = "qǔxiāo",
        correctAnswer = "quxiao",
        keyboardKeys = listOf("q", "u", "x", "i", "a", "o", "e", "n", "g", "b", "d", "h"),
        audioToSpeak = "取消"
    ),

    Exercise(
        id = "u81_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena agenda berubah, kami terpaksa membatalkan pesanan hotel.",
        targetHanzi = "因为 计划 有 变 ， 我们 只好 取消 预订 。",
        targetPinyin = "Yīnwèi jìhuà yǒu biàn , wǒmen zhǐhǎo qǔxiāo yùdìng .",
        wordChips = listOf("因为:Yīnwèi", "计划:jìhuà", "有:yǒu", "变:biàn", "，:,", "我们:wǒmen", "只好:zhǐhǎo", "取消:qǔxiāo", "预订:yùdìng", "。:."),
        correctAnswer = "因为,计划,有,变,，,我们,只好,取消,预订,。",
        audioToSpeak = "因为计划有变，我们只好取消预订。"
    ),

    Exercise(
        id = "u81_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s4_p2_m10_1", "取", "qǔ", "ambil / peroleh"),
            MatchPairItem("u81_s4_p2_m10_2", "取消", "qǔxiāo", "batalkan"),
            MatchPairItem("u81_s4_p2_m10_3", "现金", "xiànjīn", "uang tunai"),
            MatchPairItem("u81_s4_p2_m10_4", "预订", "yùdìng", "reservasi")
        )
    )
)
