package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 112 (NEW HSK 5) - STAGE 2: Etika Pergaulan, Sopan Santun & Penghormatan
// =========================================================================

val bab112Stage2Part1Exercises = listOf(
    Exercise(
        id = "u112_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "光临",
        targetPinyin = "guānglín",
        targetTranslation = "selamat datang (hormat)",
        correctAnswer = "selamat datang (hormat)",
        audioToSpeak = "光临",
        pictureOptions = listOf(
            PictureOption("u112_s2_p1_o1_1", "selamat datang (hormat)", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u112_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u112_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u112_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat datang di restoran kami, silakan duduk di sebelah sini.",
        targetHanzi = "欢迎 光临 本 餐厅 请 往 这边 请",
        targetPinyin = "Huānyíng guānglín běn cāntīng qǐng wǎng zhèbiān qǐng",
        wordChips = listOf("欢迎:Huānyíng", "光临:guānglín", "本:běn", "餐厅:cāntīng", "请:qǐng", "往:wǎng", "这边:zhèbiān", "请:qǐng"),
        correctAnswer = "欢迎,光临,本,餐厅,请,往,这边,请",
        audioToSpeak = "欢迎光临本餐厅，请往这边请。"
    ),

    Exercise(
        id = "u112_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s2_p1_m1_1", "光临", "guānglín", "berkenan hadir"),
            MatchPairItem("u112_s2_p1_m1_2", "贵姓", "guìxìng", "marga Anda (hormat)"),
            MatchPairItem("u112_s2_p1_m1_3", "餐厅", "cāntīng", "restoran"),
            MatchPairItem("u112_s2_p1_m1_4", "荣幸", "róngxìng", "terhormat")
        )
    ),

    Exercise(
        id = "u112_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkenan hadir",
        sentenceWithBlank = "光临 (________)",
        targetHanzi = "光临",
        targetPinyin = "guānglín",
        correctAnswer = "guanglin",
        keyboardKeys = listOf("g", "u", "a", "n", "l", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "光临"
    ),

    Exercise(
        id = "u112_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi Bapak, bolehkah saya tahu marga Anda?",
        targetHanzi = "请问 这位 先生 您 贵姓 呀",
        targetPinyin = "Qǐngwèn zhèwèi xiānsheng nín guìxìng ya",
        wordChips = listOf("请问:Qǐngwèn", "这位:zhèwèi", "先生:xiānsheng", "您:nín", "贵姓:guìxìng", "呀:ya"),
        correctAnswer = "请问,这位,先生,您,贵姓,呀",
        illustrationRes = 0,
        audioToSpeak = "请问这位先生，您贵姓呀？"
    ),

    Exercise(
        id = "u112_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "非常 感谢 各位 朋友 拨冗 光临 开幕式",
        targetPinyin = "Fēicháng gǎnxiè gèwèi péngyou bōrǒng guānglín kāimùshì",
        targetTranslation = "Terima kasih atas kehadiran Anda sekalian di acara pembukaan ini.",
        correctAnswer = "Fēicháng gǎnxiè gèwèi péngyou bōrǒng guānglín kāimùshì\n非常 感谢 各位 朋友 拨冗 光临 开幕式",
        options = listOf(
            "Fēicháng gǎnxiè gèwèi péngyou bōrǒng guānglín kāimùshì\n非常 感谢 各位 朋友 拨冗 光临 开幕式",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "非常感谢各位朋友拨冗光临开幕式。"
    ),

    Exercise(
        id = "u112_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵姓",
        targetPinyin = "guìxìng",
        targetTranslation = "bertanya marga (hormat)",
        correctAnswer = "bertanya marga (hormat)",
        audioToSpeak = "贵姓",
        pictureOptions = listOf(
            PictureOption("u112_s2_p1_o7_1", "bertanya marga (hormat)", "", R.drawable.art_work_gentleman, true),
            PictureOption("u112_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u112_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u112_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u112_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "marga Anda (hormat)",
        sentenceWithBlank = "贵姓 (________)",
        targetHanzi = "贵姓",
        targetPinyin = "guìxìng",
        correctAnswer = "guixing",
        keyboardKeys = listOf("g", "u", "i", "x", "n", "a", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "贵姓"
    ),

    Exercise(
        id = "u112_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi Nyonya, boleh tahu marga Anda untuk pendaftaran?",
        targetHanzi = "您好 请问 女士 您 贵姓 我 帮 您 登记",
        targetPinyin = "Nínhǎo qǐngwèn nǚshì nín guìxìng wǒ bāng nín dēngjì",
        wordChips = listOf("您好:Nínhǎo", "请问:qǐngwèn", "女士:nǚshì", "您:nín", "贵姓:guìxìng", "我:wǒ", "帮:bāng", "您:nín", "登记:dēngjì"),
        correctAnswer = "您好,请问,女士,您,贵姓,我,帮,您,登记",
        audioToSpeak = "您好，请问女士您贵姓？我帮您登记。"
    ),

    Exercise(
        id = "u112_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s2_p1_m2_1", "光临", "guānglín", "selamat datang"),
            MatchPairItem("u112_s2_p1_m2_2", "贵姓", "guìxìng", "nama marga Anda"),
            MatchPairItem("u112_s2_p1_m2_3", "登记", "dēngjì", "mendaftar"),
            MatchPairItem("u112_s2_p1_m2_4", "开幕式", "kāimùshì", "upacara pembukaan")
        )
    )
)

val bab112Stage2Part2Exercises = listOf(
    Exercise(
        id = "u112_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘉宾",
        targetPinyin = "jiābīn",
        targetTranslation = "tamu kehormatan",
        correctAnswer = "tamu kehormatan",
        audioToSpeak = "嘉宾",
        pictureOptions = listOf(
            PictureOption("u112_s2_p2_o1_1", "tamu kehormatan", "", R.drawable.art_two_friends, true),
            PictureOption("u112_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u112_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u112_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u112_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara malam ini mengundang banyak tamu kehormatan terkenal.",
        targetHanzi = "今晚 节目 邀请 了 许多 著名 嘉宾 出席",
        targetPinyin = "Jīnwǎn jiémù yāoqǐng le xǔduō zhùmíng jiābīn chūxí",
        wordChips = listOf("今晚:Jīnwǎn", "节目:jiémù", "邀请:yāoqǐng", "了:le", "许多:xǔduō", "著名:zhùmíng", "嘉宾:jiābīn", "出席:chūxí"),
        correctAnswer = "今晚,节目,邀请,了,许多,著名,嘉宾,出席",
        audioToSpeak = "今晚节目邀请了许多著名嘉宾出席。"
    ),

    Exercise(
        id = "u112_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s2_p2_m1_1", "嘉宾", "jiābīn", "tamu kehormatan"),
            MatchPairItem("u112_s2_p2_m1_2", "接待", "jiēdài", "menjamu / menerima"),
            MatchPairItem("u112_s2_p2_m1_3", "邀请", "yāoqǐng", "mengundang"),
            MatchPairItem("u112_s2_p2_m1_4", "出席", "chūxí", "menghadiri")
        )
    ),

    Exercise(
        id = "u112_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tamu kehormatan",
        sentenceWithBlank = "嘉宾 (________)",
        targetHanzi = "嘉宾",
        targetPinyin = "jiābīn",
        correctAnswer = "jiabin",
        keyboardKeys = listOf("j", "i", "a", "b", "n", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "嘉宾"
    ),

    Exercise(
        id = "u112_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluarga tuan rumah menyambut dan menjamu kami dengan sangat hangat.",
        targetHanzi = "主人 一家 非常 热情 地 接待 了 我们",
        targetPinyin = "Zhǔrén yìjiā fēicháng rèqíng de jiēdài le wǒmen",
        wordChips = listOf("主人:Zhǔrén", "一家:yìjiā", "非常:fēicháng", "热情:rèqíng", "地:de", "接待:jiēdài", "了:le", "我们:wǒmen"),
        correctAnswer = "主人,一家,非常,热情,地,接待,了,我们",
        illustrationRes = 0,
        audioToSpeak = "主人一家非常热情地接待了我们。"
    ),

    Exercise(
        id = "u112_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酒店 前台 微笑 着 接待 每 位 来宾",
        targetPinyin = "Jiǔdiàn qiántái wēixiào zhe jiēdài měi wèi láibīn",
        targetTranslation = "Resepsionis hotel menerima setiap tamu asing dengan senyuman ramah.",
        correctAnswer = "Jiǔdiàn qiántái wēixiào zhe jiēdài měi wèi láibīn\n酒店 前台 微笑 着 接待 每 位 来宾",
        options = listOf(
            "Jiǔdiàn qiántái wēixiào zhe jiēdài měi wèi láibīn\n酒店 前台 微笑 着 接待 每 位 来宾",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "酒店前台微笑着接待每位来宾。"
    ),

    Exercise(
        id = "u112_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接待",
        targetPinyin = "jiēdài",
        targetTranslation = "menjamu tamu",
        correctAnswer = "menjamu tamu",
        audioToSpeak = "接待",
        pictureOptions = listOf(
            PictureOption("u112_s2_p2_o7_1", "menjamu tamu", "", R.drawable.art_tour_hotel, true),
            PictureOption("u112_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u112_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u112_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjamu / menerima",
        sentenceWithBlank = "接待 (________)",
        targetHanzi = "接待",
        targetPinyin = "jiēdài",
        correctAnswer = "jiedai",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "b", "g", "h", "l", "m"),
        audioToSpeak = "接待"
    ),

    Exercise(
        id = "u112_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para tamu kehormatan naik ke panggung untuk memberikan sambutan.",
        targetHanzi = "各位 嘉宾 依次 走 上 舞台 发表 讲话",
        targetPinyin = "Gèwèi jiābīn yīcì zǒu shàng wǔtái fābiǎo jiǎnghuà",
        wordChips = listOf("各位:Gèwèi", "嘉宾:jiābīn", "依次:yīcì", "走:zǒu", "上:shàng", "舞台:wǔtái", "发表:fābiǎo", "讲话:jiǎnghuà"),
        correctAnswer = "各位,嘉宾,依次,走,上,舞台,发表,讲话",
        audioToSpeak = "各位嘉宾依次走上舞台发表讲话。"
    ),

    Exercise(
        id = "u112_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s2_p2_m2_1", "光临", "guānglín", "berkenan hadir"),
            MatchPairItem("u112_s2_p2_m2_2", "贵姓", "guìxìng", "marga Anda"),
            MatchPairItem("u112_s2_p2_m2_3", "嘉宾", "jiābīn", "tamu kehormatan"),
            MatchPairItem("u112_s2_p2_m2_4", "接待", "jiēdài", "menjamu tamu")
        )
    )
)
