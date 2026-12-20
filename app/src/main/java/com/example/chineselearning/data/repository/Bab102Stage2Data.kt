package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage2Part1Exercises = listOf(
    Exercise(
        id = "u102_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "份",
        targetPinyin = "fèn",
        targetTranslation = "satuan salinan / porsi",
        correctAnswer = "satuan salinan / porsi",
        audioToSpeak = "份",
        pictureOptions = listOf(
            PictureOption("u102_s2_p1_opt1_1", "satuan salinan / porsi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u102_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u102_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u102_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u102_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap mencetak dua puluh salinan materi rapat dan bagikan kepada setiap peserta.",
        targetHanzi = "请 打印 二十 份 会议 资料 发 给 每位 代表 。",
        targetPinyin = "Qǐng dǎyìn èrshí fèn huìyì zīliào fā gěi měiwèi dàibiǎo .",
        wordChips = listOf("请:Qǐng", "打印:dǎyìn", "二十:èrshí", "份:fèn", "会议:huìyì", "资料:zīliào", "发:fā", "给:gěi", "每位:měiwèi", "代表:dàibiǎo", "。:."),
        correctAnswer = "请,打印,二十,份,会议,资料,发,给,每位,代表,。",
        audioToSpeak = "请打印二十份会议资料发给每位代表。"
    ),

    Exercise(
        id = "u102_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s2_p1_m3_1", "份", "fèn", "satuan salinan/porsi"),
            MatchPairItem("u102_s2_p1_m3_2", "公里", "gōnglǐ", "kilometer"),
            MatchPairItem("u102_s2_p1_m3_3", "距离", "jùlí", "jarak"),
            MatchPairItem("u102_s2_p1_m3_4", "马拉松", "mǎlāsōng", "maraton")
        )
    ),

    Exercise(
        id = "u102_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan salinan / porsi",
        sentenceWithBlank = "份 (________)",
        targetHanzi = "份",
        targetPinyin = "fèn",
        correctAnswer = "fen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "份"
    ),

    Exercise(
        id = "u102_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jarak dari pusat kota menuju bandara internasional kurang lebih tiga puluh kilometer.",
        targetHanzi = "从 市中心 到 国际 机场 距离 大约 三十 公里 。",
        targetPinyin = "Cóng shìzhōngxīn dào guójì jīchǎng jùlí dàyuē sānshí gōnglǐ .",
        wordChips = listOf("从:Cóng", "市中心:shìzhōngxīn", "到:dào", "国际:guójì", "机场:jīchǎng", "距离:jùlí", "大约:dàyuē", "三十:sānshí", "公里:gōnglǐ", "。:."),
        correctAnswer = "从,市中心,到,国际,机场,距离,大约,三十,公里,。",
        illustrationRes = 0,
        audioToSpeak = "从市中心到国际机场距离大约三十公里。"
    ),

    Exercise(
        id = "u102_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 调查 报告 的 数据 统计 得 十分 详尽 。",
        targetPinyin = "Zhè fèn diàochá bàogào de shùjù tǒngjì de shífēn xiángjìn .",
        targetTranslation = "Data statistik dalam laporan survei ini disusun dengan sangat terperinci.",
        correctAnswer = "Zhè fèn diàochá bàogào de shùjù tǒngjì de shífēn xiángjìn .\n这 份 调查 报告 的 数据 统计 得 十分 详尽 。",
        options = listOf(
            "Zhè fèn diàochá bàogào de shùjù tǒngjì de shífēn xiángjìn .\n这 份 调查 报告 的 数据 统计 得 十分 详尽 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "这份调查报告的数据统计得十分详尽。"
    ),

    Exercise(
        id = "u102_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公里",
        targetPinyin = "gōnglǐ",
        targetTranslation = "kilometer",
        correctAnswer = "kilometer",
        audioToSpeak = "公里",
        pictureOptions = listOf(
            PictureOption("u102_s2_p1_opt7_1", "kilometer", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u102_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u102_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u102_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u102_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilometer",
        sentenceWithBlank = "公里 (________)",
        targetHanzi = "公里",
        targetPinyin = "gōnglǐ",
        correctAnswer = "gongli",
        keyboardKeys = listOf("g", "o", "n", "l", "i", "a", "e", "u", "b", "d", "h", "s"),
        audioToSpeak = "公里"
    ),

    Exercise(
        id = "u102_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah berlari pagi sejauh lima kilometer setiap hari untuk menjaga kebugaran tubuh.",
        targetHanzi = "爸爸 每天 清晨 坚持 慢跑 五 公里 锻炼 身体 。",
        targetPinyin = "Bàba měitiān qīngchén jiānchí mànpǎo wǔ gōnglǐ duànliàn shēntǐ .",
        wordChips = listOf("爸爸:Bàba", "每天:měitiān", "清晨:qīngchén", "坚持:jiānchí", "慢跑:mànpǎo", "五:wǔ", "公里:gōnglǐ", "锻炼:duànliàn", "身体:shēntǐ", "。:."),
        correctAnswer = "爸爸,每天,清晨,坚持,慢跑,五,公里,锻炼,身体,。",
        audioToSpeak = "爸爸每天清晨坚持慢跑五公里锻炼身体。"
    ),

    Exercise(
        id = "u102_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s2_p1_m10_1", "份", "fèn", "rangkap / bagian"),
            MatchPairItem("u102_s2_p1_m10_2", "公里", "gōnglǐ", "satuan jarak km"),
            MatchPairItem("u102_s2_p1_m10_3", "打印", "dǎyìn", "mencetak"),
            MatchPairItem("u102_s2_p1_m10_4", "慢跑", "mànpǎo", "jogging / lari santai")
        )
    )
)

val bab102Stage2Part2Exercises = listOf(
    Exercise(
        id = "u102_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "够",
        targetPinyin = "gòu",
        targetTranslation = "cukup",
        correctAnswer = "cukup",
        audioToSpeak = "够",
        pictureOptions = listOf(
            PictureOption("u102_s2_p2_opt1_1", "cukup", "", R.drawable.art_eval_trophy, true),
            PictureOption("u102_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u102_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u102_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u102_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persediaan air minum dan makanan yang kita bawa sudah cukup untuk tiga hari.",
        targetHanzi = "我们 带 的 饮用水 和 食物 已经 足够 吃 三天 。",
        targetPinyin = "Wǒmen dài de yǐnyòngshuǐ hé shíwù yǐjīng zúgòu chī sāntiān .",
        wordChips = listOf("我们:Wǒmen", "带:dài", "的:de", "饮用水:yǐnyòngshuǐ", "和:hé", "食物:shíwù", "已经:yǐjīng", "足够:zúgòu", "吃:chī", "三天:sāntiān", "。:."),
        correctAnswer = "我们,带,的,饮用水,和,食物,已经,足够,吃,三天,。",
        audioToSpeak = "我们带的饮用水和食物已经足够吃三天。"
    ),

    Exercise(
        id = "u102_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s2_p2_m3_1", "够", "gòu", "cukup / memadai"),
            MatchPairItem("u102_s2_p2_m3_2", "克", "kè", "gram"),
            MatchPairItem("u102_s2_p2_m3_3", "足够", "zúgòu", "sangat cukup"),
            MatchPairItem("u102_s2_p2_m3_4", "称重", "chēngzhòng", "menimbang berat")
        )
    ),

    Exercise(
        id = "u102_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup",
        sentenceWithBlank = "够 (________)",
        targetHanzi = "够",
        targetPinyin = "gòu",
        correctAnswer = "gou",
        keyboardKeys = listOf("g", "o", "u", "a", "e", "i", "n", "b", "d", "h", "s", "t"),
        audioToSpeak = "够"
    ),

    Exercise(
        id = "u102_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Resep kue ini membutuhkan dua ratus gram tepung terigu dan lima puluh gram gula.",
        targetHanzi = "做 这 款 蛋糕 需要 两百 克 面粉 和 五十 克 糖 。",
        targetPinyin = "Zuò zhè kuǎn dàngāo xūyào liǎngbǎi kè miànfěn hé wǔshí kè táng .",
        wordChips = listOf("做:Zuò", "这:zhè", "款:kuǎn", "蛋糕:dàngāo", "需要:xūyào", "两百:liǎngbǎi", "克:kè", "面粉:miànfěn", "和:hé", "五十:wǔshí", "克:kè", "糖:táng", "。:."),
        correctAnswer = "做,这,款,蛋糕,需要,两百,克,面粉,和,五十,克,糖,。",
        illustrationRes = 0,
        audioToSpeak = "做这款蛋糕需要两百克面粉和五十克糖。"
    ),

    Exercise(
        id = "u102_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "预算 资金 已经 够 用 ， 可以 顺利 启动 研发 了 。",
        targetPinyin = "Yùsuàn zījīn yǐjīng gòu yòng , kěyǐ shùnlì qǐdòng yánfā le .",
        targetTranslation = "Dana anggaran sudah cukup digunakan sehingga riset dapat segera dimulai dengan lancar.",
        correctAnswer = "Yùsuàn zījīn yǐjīng gòu yòng , kěyǐ shùnlì qǐdòng yánfā le .\n预算 资金 已经 够 用 ， 可以 顺利 启动 研发 了 。",
        options = listOf(
            "Yùsuàn zījīn yǐjīng gòu yòng , kěyǐ shùnlì qǐdòng yánfā le .\n预算 资金 已经 够 用 ， 可以 顺利 启动 研发 了 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "预算资金已经够用，可以顺利启动研发了。"
    ),

    Exercise(
        id = "u102_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "克",
        targetPinyin = "kè",
        targetTranslation = "gram",
        correctAnswer = "gram",
        audioToSpeak = "克",
        pictureOptions = listOf(
            PictureOption("u102_s2_p2_opt7_1", "gram", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u102_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u102_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u102_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u102_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gram",
        sentenceWithBlank = "克 (________)",
        targetHanzi = "克",
        targetPinyin = "kè",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "克"
    ),

    Exercise(
        id = "u102_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter menyarankan asupan garam setiap hari sebaiknya tidak melebihi lima gram.",
        targetHanzi = "医生 建议 每人 每天 摄入 盐量 不 超过 五 克 。",
        targetPinyin = "Yīshēng jiànyì měirén měitiān shèrù yánliàng bù chāoguò wǔ kè .",
        wordChips = listOf("医生:Yīshēng", "建议:jiànyì", "每人:měirén", "每天:měitiān", "摄入:shèrù", "盐量:yánliàng", "不:bù", "超过:chāoguò", "五:wǔ", "克:kè", "。:."),
        correctAnswer = "医生,建议,每人,每天,摄入,盐量,不,超过,五,克,。",
        audioToSpeak = "医生建议每人每天摄入盐量不超过五克。"
    ),

    Exercise(
        id = "u102_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s2_p2_m10_1", "够", "gòu", "mencukupi"),
            MatchPairItem("u102_s2_p2_m10_2", "克", "kè", "satuan berat gram"),
            MatchPairItem("u102_s2_p2_m10_3", "面粉", "miànfěn", "tepung terigu"),
            MatchPairItem("u102_s2_p2_m10_4", "预算", "yùsuàn", "anggaran biaya")
        )
    )
)
