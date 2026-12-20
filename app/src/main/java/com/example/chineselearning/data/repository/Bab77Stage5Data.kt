package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 77: Perangkat Pintar, Komputer & Data - STAGE 5
// =========================================================================

val bab77Stage5Part1Exercises = listOf(
    Exercise(
        id = "u77_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月饼",
        targetPinyin = "yuèbing",
        targetTranslation = "kue bulan",
        correctAnswer = "kue bulan",
        audioToSpeak = "月饼",
        pictureOptions = listOf(
            PictureOption("u77_s5_p1_opt1_1", "kue bulan", "", R.drawable.art_food_cake, true),
            PictureOption("u77_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u77_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u77_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u77_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat Festival Pertengahan Musim Gugur keluarga berkumpul menyantap kue bulan.",
        targetHanzi = "中秋节 晚上 全家人 一起 赏月 吃 月饼",
        targetPinyin = "Zhōngqiūjié wǎnshang quánjiārén yìqǐ shǎngyuè chī yuèbing",
        wordChips = listOf("中秋节:Zhōngqiūjié", "晚上:wǎnshang", "全家人:quánjiārén", "一起:yìqǐ", "赏月:shǎngyuè", "吃:chī", "月饼:yuèbing"),
        correctAnswer = "中秋节,晚上,全家人,一起,赏月,吃,月饼",
        audioToSpeak = "中秋节晚上全家人一起赏月吃月饼。"
    ),

    Exercise(
        id = "u77_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s5_p1_m3_1", "月饼", "yuèbing", "kue bulan"),
            MatchPairItem("u77_s5_p1_m3_2", "暂停", "zàntíng", "menjeda / hentikan sementara"),
            MatchPairItem("u77_s5_p1_m3_3", "播放", "bōfàng", "memutar media"),
            MatchPairItem("u77_s5_p1_m3_4", "中秋节", "Zhōngqiūjié", "Festival Musim Gugur")
        )
    ),

    Exercise(
        id = "u77_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kue bulan",
        sentenceWithBlank = "月饼 (________)",
        targetHanzi = "月饼",
        targetPinyin = "yuèbing",
        correctAnswer = "yuebing",
        keyboardKeys = listOf("y", "u", "e", "b", "i", "n", "g", "a", "o", "d", "h", "j"),
        audioToSpeak = "月饼"
    ),

    Exercise(
        id = "u77_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jeda dulu pemutaran video ini, saya ingin mencatat poin pentingnya.",
        targetHanzi = "请 先 暂停 视频 播放 我 记 一下 重点",
        targetPinyin = "Qǐng xiān zàntíng shìpín bōfàng wǒ jì yíxià zhòngdiǎn",
        wordChips = listOf("请:Qǐng", "先:xiān", "暂停:zàntíng", "视频:shìpín", "播放:bōfàng", "我:wǒ", "记:jì", "一下:yíxià", "重点:zhòngdiǎn"),
        correctAnswer = "请,先,暂停,视频,播放,我,记,一下,重点",
        illustrationRes = 0,
        audioToSpeak = "请先暂停视频播放，我记一下重点。"
    ),

    Exercise(
        id = "u77_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 系统 维护 ， 线上 服务 暂停 一 小时 。",
        targetPinyin = "Yóuyú xìtǒng wéihù , xiànshàng fúwù zàntíng yì xiǎoshí .",
        targetTranslation = "Karena pemeliharaan server, layanan daring dijeda sementara selama satu jam.",
        correctAnswer = "Yóuyú xìtǒng wéihù , xiànshàng fúwù zàntíng yì xiǎoshí .\n由于 系统 维护 ， 线上 服务 暂停 一 小时 。",
        options = listOf(
            "Yóuyú xìtǒng wéihù , xiànshàng fúwù zàntíng yì xiǎoshí .\n由于 系统 维护 ， 线上 服务 暂停 一 小时 。",
            "Yīnwèi tiānqì qínglǎng , yùndònghuì ànshí jǔxíng kāimù .\n因为 天气 晴朗 ， 运动会 按时 举行 开幕 。",
            "Wèile jiéyuē néngyuán , jiàoshì dēngguāng quánbù huànchéng xīnxíng .\n为了 节约 能源 ， 教室 灯光 全部 换成 新型 。"
        ),
        audioToSpeak = "由于系统维护，线上服务暂停一小时。"
    ),

    Exercise(
        id = "u77_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暂停",
        targetPinyin = "zàntíng",
        targetTranslation = "menjeda",
        correctAnswer = "menjeda",
        audioToSpeak = "暂停",
        pictureOptions = listOf(
            PictureOption("u77_s5_p1_opt7_1", "menjeda", "", R.drawable.art_time_clock, true),
            PictureOption("u77_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u77_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u77_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u77_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjeda / hentikan sementara",
        sentenceWithBlank = "暂停 (________)",
        targetHanzi = "暂停",
        targetPinyin = "zàntíng",
        correctAnswer = "zanting",
        keyboardKeys = listOf("z", "a", "n", "t", "i", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "暂停"
    ),

    Exercise(
        id = "u77_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memesan dua kotak kue bulan rendah gula secara daring untuk nenek.",
        targetHanzi = "我 在 网上 给 奶奶 买 了 两盒 低糖 月饼",
        targetPinyin = "Wǒ zài wǎngshang gěi nǎinai mǎi le liǎnghé dītáng yuèbing",
        wordChips = listOf("我:Wǒ", "在:zài", "网上:wǎngshang", "给:gěi", "奶奶:nǎinai", "买:mǎi", "了:le", "两盒:liǎnghé", "低糖:dītáng", "月饼:yuèbing"),
        correctAnswer = "我,在,网上,给,奶奶,买,了,两盒,低糖,月饼",
        audioToSpeak = "我在网上给奶奶买了两盒低糖月饼。"
    ),

    Exercise(
        id = "u77_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s5_p1_m10_1", "月饼", "yuèbing", "kue bulan"),
            MatchPairItem("u77_s5_p1_m10_2", "暂停", "zàntíng", "menjeda"),
            MatchPairItem("u77_s5_p1_m10_3", "维护", "wéihù", "pemeliharaan"),
            MatchPairItem("u77_s5_p1_m10_4", "重点", "zhòngdiǎn", "poin penting")
        )
    )
)

val bab77Stage5Part2Exercises = listOf(
    Exercise(
        id = "u77_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证件",
        targetPinyin = "zhèngjiàn",
        targetTranslation = "kartu identitas / dokumen",
        correctAnswer = "kartu identitas / dokumen",
        audioToSpeak = "证件",
        pictureOptions = listOf(
            PictureOption("u77_s5_p2_opt1_1", "kartu identitas / dokumen", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u77_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u77_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u77_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u77_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bepergian naik pesawat harap simpan baik-baik kartu identitas dan tiket.",
        targetHanzi = "坐 飞机 出行 时 请 保管 好 证件 和 机票",
        targetPinyin = "Zuò fēijī chūxíng shí qǐng bǎoguǎn hǎo zhèngjiàn hé jīpiào",
        wordChips = listOf("坐:Zuò", "飞机:fēijī", "出行:chūxíng", "时:shí", "请:qǐng", "保管:bǎoguǎn", "好:hǎo", "证件:zhèngjiàn", "和:hé", "机票:jīpiào"),
        correctAnswer = "坐,飞机,出行,时,请,保管,好,证件,和,机票",
        audioToSpeak = "坐飞机出行时请保管好证件和机票。"
    ),

    Exercise(
        id = "u77_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s5_p2_m3_1", "证件", "zhèngjiàn", "kartu identitas / dokumen"),
            MatchPairItem("u77_s5_p2_m3_2", "装", "zhuāng", "memasang / memuat"),
            MatchPairItem("u77_s5_p2_m3_3", "软件", "ruǎnjiàn", "perangkat lunak"),
            MatchPairItem("u77_s5_p2_m3_4", "保管", "bǎoguǎn", "menyimpan baik-baik")
        )
    ),

    Exercise(
        id = "u77_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu identitas / dokumen",
        sentenceWithBlank = "证件 (________)",
        targetHanzi = "证件",
        targetPinyin = "zhèngjiàn",
        correctAnswer = "zhengjian",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "证件"
    ),

    Exercise(
        id = "u77_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di komputer baru ini saya sudah memasang aplikasi kamus dan kantor.",
        targetHanzi = "这台 新 电脑 上 我 装 了 词典 和 办公 软件",
        targetPinyin = "Zhètái xīn diànnǎo shang wǒ zhuāng le cídiǎn hé bàngōng ruǎnjiàn",
        wordChips = listOf("这台:Zhètái", "新:xīn", "电脑:diànnǎo", "上:shang", "我:wǒ", "装:zhuāng", "了:le", "词典:cídiǎn", "和:hé", "办公:bàngōng", "软件:ruǎnjiàn"),
        correctAnswer = "这台,新,电脑,上,我,装,了,词典,和,办公,软件",
        illustrationRes = 0,
        audioToSpeak = "这台新电脑上我装了词典和办公软件。"
    ),

    Exercise(
        id = "u77_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 背包 里 装 着 电脑 充电器 和 书本 。",
        targetPinyin = "Zhège bēibāo li zhuāng zhe diànnǎo chōngdiànqì hé shūběn .",
        targetTranslation = "Tas ransel ini dapat memuat komputer jinjing, pengisi daya, dan buku.",
        correctAnswer = "Zhège bēibāo li zhuāng zhe diànnǎo chōngdiànqì hé shūběn .\n这个 背包 里 装 着 电脑 充电器 和 书本 。",
        options = listOf(
            "Zhège bēibāo li zhuāng zhe diànnǎo chōngdiànqì hé shūběn .\n这个 背包 里 装 着 电脑 充电器 和 书本 。",
            "Nàzuò gōngyuán li zhòng zhe xǔduō gāodà de yínxìngshù .\n那座 公园 里 种 着 许多 高大 的 银杏树 。",
            "Zhèjiā cāntīng li zuò mǎn le qiánlái jùcān de péngyou .\n这家 餐厅 里 坐 满 了 前来 聚餐 的 朋友 。"
        ),
        audioToSpeak = "这个背包里装着电脑、充电器和书本。"
    ),

    Exercise(
        id = "u77_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装",
        targetPinyin = "zhuāng",
        targetTranslation = "memasang / memuat",
        correctAnswer = "memasang / memuat",
        audioToSpeak = "装",
        pictureOptions = listOf(
            PictureOption("u77_s5_p2_opt7_1", "memasang / memuat", "", R.drawable.art_cloth_bag, true),
            PictureOption("u77_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u77_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u77_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u77_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasang / memuat / mengemas",
        sentenceWithBlank = "装 (________)",
        targetHanzi = "装",
        targetPinyin = "zhuāng",
        correctAnswer = "zhuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "装"
    ),

    Exercise(
        id = "u77_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk ruang ujian peserta wajib menunjukkan kartu identitas yang sah.",
        targetHanzi = "进入 考场 时 考生 必须 出示 有效 证件",
        targetPinyin = "Jìnrù kǎochǎng shí kǎoshēng bìxū chūshì yǒuxiào zhèngjiàn",
        wordChips = listOf("进入:Jìnrù", "考场:kǎochǎng", "时:shí", "考生:kǎoshēng", "必须:bìxū", "出示:chūshì", "有效:yǒuxiào", "证件:zhèngjiàn"),
        correctAnswer = "进入,考场,时,考生,必须,出示,有效,证件",
        audioToSpeak = "进入考场时考生必须出示有效证件。"
    ),

    Exercise(
        id = "u77_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s5_p2_m10_1", "月饼", "yuèbing", "kue bulan"),
            MatchPairItem("u77_s5_p2_m10_2", "暂停", "zàntíng", "menjeda"),
            MatchPairItem("u77_s5_p2_m10_3", "证件", "zhèngjiàn", "kartu identitas"),
            MatchPairItem("u77_s5_p2_m10_4", "装", "zhuāng", "memasang / memuat")
        )
    )
)
