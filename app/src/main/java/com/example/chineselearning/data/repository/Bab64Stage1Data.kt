package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 64: Keterampilan, Bakat & Pertumbuhan Diri - STAGE 1
// =========================================================================

val bab64Stage1Part1Exercises = listOf(
    Exercise(
        id = "u64_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成功",
        targetPinyin = "chénggōng",
        targetTranslation = "berhasil / sukses",
        correctAnswer = "berhasil / sukses",
        audioToSpeak = "成功",
        pictureOptions = listOf(
            PictureOption("u64_s1_p1_opt1_1", "berhasil / sukses", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u64_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u64_s1_p1_opt1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u64_s1_p1_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u64_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya dengan terus berusaha baru bisa meraih kesuksesan.",
        targetHanzi = "只有 不断 努力 才 能够 取得 成功",
        targetPinyin = "Zhǐyǒu búduàn nǔlì cái nénggòu qǔdé chénggōng",
        wordChips = listOf("只有:Zhǐyǒu", "不断:búduàn", "努力:nǔlì", "才:cái", "能够:nénggòu", "取得:qǔdé", "成功:chénggōng"),
        correctAnswer = "只有,不断,努力,才,能够,取得,成功",
        audioToSpeak = "只有不断努力，才能够取得成功。"
    ),

    Exercise(
        id = "u64_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s1_p1_m3_1", "成功", "chénggōng", "berhasil / sukses"),
            MatchPairItem("u64_s1_p1_m3_2", "成为", "chéngwéi", "menjadi"),
            MatchPairItem("u64_s1_p1_m3_3", "努力", "nǔlì", "berusaha keras"),
            MatchPairItem("u64_s1_p1_m3_4", "医生", "yīshēng", "dokter")
        )
    ),

    Exercise(
        id = "u64_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berhasil / sukses",
        sentenceWithBlank = "成功 (________)",
        targetHanzi = "成功",
        targetPinyin = "chénggōng",
        correctAnswer = "chenggong",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "o", "a", "i", "u", "b", "d", "j"),
        audioToSpeak = "成功"
    ),

    Exercise(
        id = "u64_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah lulus dia menjadi seorang dokter yang unggul.",
        targetHanzi = "毕业 以后 他 成为 了 一名 优秀 医生",
        targetPinyin = "Bìyè yǐhòu tā chéngwéi le yìmíng yōuxiù yīshēng",
        wordChips = listOf("毕业:Bìyè", "以后:yǐhòu", "他:tā", "成为:chéngwéi", "了:le", "一名:yìmíng", "优秀:yōuxiù", "医生:yīshēng"),
        correctAnswer = "毕业,以后,他,成为,了,一名,优秀,医生",
        illustrationRes = 0,
        audioToSpeak = "毕业以后他成为了一名优秀医生。"
    ),

    Exercise(
        id = "u64_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "研究 小组 的 实验 终于 顺利 成功 了 。",
        targetPinyin = "Yánjiū xiǎozǔ de shíyàn zhōngyú shùnlì chénggōng le .",
        targetTranslation = "Eksperimen tim peneliti akhirnya berhasil dengan lancar.",
        correctAnswer = "Yánjiū xiǎozǔ de shíyàn zhōngyú shùnlì chénggōng le .\n研究 小组 的 实验 终于 顺利 成功 了 。",
        options = listOf(
            "Yánjiū xiǎozǔ de shíyàn zhōngyú shùnlì chénggōng le .\n研究 小组 的 实验 终于 顺利 成功 了 。",
            "Yánjiū xiǎozǔ de chéngyuán zhōngyú huídào sùshè le .\n研究 小组 的 成员 终于 回到 宿舍 了 。",
            "Yánjiū xiǎozǔ de tóngxué zhōngyú mǎidào chēpiào le .\n研究 小组 的 同学 终于 买到 车票 了 。"
        ),
        audioToSpeak = "研究小组的实验终于顺利成功了。"
    ),

    Exercise(
        id = "u64_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成为",
        targetPinyin = "chéngwéi",
        targetTranslation = "menjadi",
        correctAnswer = "menjadi",
        audioToSpeak = "成为",
        pictureOptions = listOf(
            PictureOption("u64_s1_p1_opt7_1", "menjadi", "", R.drawable.art_person_dokter, true),
            PictureOption("u64_s1_p1_opt7_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s1_p1_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u64_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u64_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjadi",
        sentenceWithBlank = "成为 (________)",
        targetHanzi = "成为",
        targetPinyin = "chéngwéi",
        correctAnswer = "chengwei",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "w", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成为"
    ),

    Exercise(
        id = "u64_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membaca sudah menjadi bagian tak terpisahkan dari hidupnya.",
        targetHanzi = "阅读 已经 成为 他 生活 中 重要 部分",
        targetPinyin = "Yuèdú yǐjīng chéngwéi tā shēnghuó zhōng zhòngyào bùfen",
        wordChips = listOf("阅读:Yuèdú", "已经:yǐjīng", "成为:chéngwéi", "他:tā", "生活:shēnghuó", "中:zhōng", "重要:zhòngyào", "部分:bùfen"),
        correctAnswer = "阅读,已经,成为,他,生活,中,重要,部分",
        audioToSpeak = "阅读已经成为他生活中重要部分。"
    ),

    Exercise(
        id = "u64_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s1_p1_m10_1", "成功", "chénggōng", "berhasil / sukses"),
            MatchPairItem("u64_s1_p1_m10_2", "成为", "chéngwéi", "menjadi"),
            MatchPairItem("u64_s1_p1_m10_3", "实验", "shíyàn", "eksperimen"),
            MatchPairItem("u64_s1_p1_m10_4", "毕业", "bìyè", "lulus kuliah")
        )
    )
)

val bab64Stage1Part2Exercises = listOf(
    Exercise(
        id = "u64_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发送",
        targetPinyin = "fāsòng",
        targetTranslation = "mengirim",
        correctAnswer = "mengirim",
        audioToSpeak = "发送",
        pictureOptions = listOf(
            PictureOption("u64_s1_p2_opt1_1", "mengirim", "", R.drawable.art_work_office, true),
            PictureOption("u64_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u64_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u64_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah mengirim berkas laporan ke email guru.",
        targetHanzi = "我 已经 把 报告 文件 发送 给 老师 了",
        targetPinyin = "Wǒ yǐjīng bǎ bàogào wénjiàn fāsòng gěi lǎoshī le",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "把:bǎ", "报告:bàogào", "文件:wénjiàn", "发送:fāsòng", "给:gěi", "老师:lǎoshī", "了:le"),
        correctAnswer = "我,已经,把,报告,文件,发送,给,老师,了",
        audioToSpeak = "我已经把报告文件发送给老师了。"
    ),

    Exercise(
        id = "u64_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s1_p2_m3_1", "发送", "fāsòng", "mengirim"),
            MatchPairItem("u64_s1_p2_m3_2", "功夫", "gōngfu", "kungfu / keterampilan"),
            MatchPairItem("u64_s1_p2_m3_3", "文件", "wénjiàn", "berkas / dokumen"),
            MatchPairItem("u64_s1_p2_m3_4", "练习", "liànxí", "berlatih")
        )
    ),

    Exercise(
        id = "u64_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim",
        sentenceWithBlank = "发送 (________)",
        targetHanzi = "发送",
        targetPinyin = "fāsòng",
        correctAnswer = "fasong",
        keyboardKeys = listOf("f", "a", "s", "o", "n", "g", "e", "i", "u", "b", "d", "h"),
        audioToSpeak = "发送"
    ),

    Exercise(
        id = "u64_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat menggemari kungfu tradisional Tiongkok dan rajin berlatih.",
        targetHanzi = "他 非常 喜爱 中国 功夫 并且 刻苦 练习",
        targetPinyin = "Tā fēicháng xǐ'ài Zhōngguó gōngfu bìngqiě kèkǔ liànxí",
        wordChips = listOf("他:Tā", "非常:fēicháng", "喜爱:xǐ'ài", "中国:Zhōngguó", "功夫:gōngfu", "并且:bìngqiě", "刻苦:kèkǔ", "练习:liànxí"),
        correctAnswer = "他,非常,喜爱,中国,功夫,并且,刻苦,练习",
        illustrationRes = 0,
        audioToSpeak = "他非常喜爱中国功夫并且刻苦练习。"
    ),

    Exercise(
        id = "u64_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 厨师 的 做菜 功夫 真是 了不起 。",
        targetPinyin = "Zhèwèi chúshī de zuòcài gōngfu zhēnshì liǎobùqǐ .",
        targetTranslation = "Keterampilan memasak koki ini sungguh luar biasa.",
        correctAnswer = "Zhèwèi chúshī de zuòcài gōngfu zhēnshì liǎobùqǐ .\n这位 厨师 的 做菜 功夫 真是 了不起 。",
        options = listOf(
            "Zhèwèi chúshī de zuòcài gōngfu zhēnshì liǎobùqǐ .\n这位 厨师 的 做菜 功夫 真是 了不起 。",
            "Zhèwèi sījī de kāichē lùxiàn zhēnshì tàiyuǎnle .\n这位 司机 的 开车 路线 真是 太远了 。",
            "Zhèwèi lǚkè de xíngli zhòngliàng zhēnshì tàizhòngle .\n这位 旅客 的 行李 重量 真是 太重了 。"
        ),
        audioToSpeak = "这位厨师的做菜功夫真是了不起。"
    ),

    Exercise(
        id = "u64_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功夫",
        targetPinyin = "gōngfu",
        targetTranslation = "kungfu / keterampilan",
        correctAnswer = "kungfu / keterampilan",
        audioToSpeak = "功夫",
        pictureOptions = listOf(
            PictureOption("u64_s1_p2_opt7_1", "kungfu / keterampilan", "", R.drawable.art_sport_running, true),
            PictureOption("u64_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u64_s1_p2_opt7_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u64_s1_p2_opt7_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u64_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kungfu / keterampilan",
        sentenceWithBlank = "功夫 (________)",
        targetHanzi = "功夫",
        targetPinyin = "gōngfu",
        correctAnswer = "gongfu",
        keyboardKeys = listOf("g", "o", "n", "f", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "功夫"
    ),

    Exercise(
        id = "u64_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap kirim pesan singkat setelah tiba di bandara.",
        targetHanzi = "到达 机场 后 请 给 我 发送 短信",
        targetPinyin = "Dàodá jīchǎng hòu qǐng gěi wǒ fāsòng duǎnxìn",
        wordChips = listOf("到达:Dàodá", "机场:jīchǎng", "后:hòu", "请:qǐng", "给:gěi", "我:wǒ", "发送:fāsòng", "短信:duǎnxìn"),
        correctAnswer = "到达,机场,后,请,给,我,发送,短信",
        audioToSpeak = "到达机场后请给我发送短信。"
    ),

    Exercise(
        id = "u64_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s1_p2_m10_1", "成功", "chénggōng", "berhasil / sukses"),
            MatchPairItem("u64_s1_p2_m10_2", "成为", "chéngwéi", "menjadi"),
            MatchPairItem("u64_s1_p2_m10_3", "发送", "fāsòng", "mengirim"),
            MatchPairItem("u64_s1_p2_m10_4", "功夫", "gōngfu", "kungfu / keterampilan")
        )
    )
)
