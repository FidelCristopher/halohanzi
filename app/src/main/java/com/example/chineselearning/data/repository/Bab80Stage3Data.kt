package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 80: Energi, Mesin & Infrastruktur Modern - STAGE 3
// =========================================================================

val bab80Stage3Part1Exercises = listOf(
    Exercise(
        id = "u80_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叫作",
        targetPinyin = "jiàozuò",
        targetTranslation = "disebut / dinamakan",
        correctAnswer = "disebut / dinamakan",
        audioToSpeak = "叫作",
        pictureOptions = listOf(
            PictureOption("u80_s3_p1_opt1_1", "disebut / dinamakan", "", R.drawable.art_body_mouth, true),
            PictureOption("u80_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u80_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u80_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u80_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sumber energi ramah lingkungan seperti angin dan surya disebut energi bersih.",
        targetHanzi = "风能 和 太阳能 这类 能源 叫作 清洁 能源",
        targetPinyin = "Fēngnéng hé tàiyángnéng zhèlèi néngyuán jiàozuò qīngjié néngyuán",
        wordChips = listOf("风能:Fēngnéng", "和:hé", "太阳能:tàiyángnéng", "这类:zhèlèi", "能源:néngyuán", "叫作:jiàozuò", "清洁:qīngjié", "能源:néngyuán"),
        correctAnswer = "风能,和,太阳能,这类,能源,叫作,清洁,能源",
        audioToSpeak = "风能和太阳能这类能源叫作清洁能源。"
    ),

    Exercise(
        id = "u80_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s3_p1_m3_1", "叫作", "jiàozuò", "disebut / dinamakan"),
            MatchPairItem("u80_s3_p1_m3_2", "空气", "kōngqì", "udara / atmosfer"),
            MatchPairItem("u80_s3_p1_m3_3", "清新", "qīngxīn", "segar / bersih"),
            MatchPairItem("u80_s3_p1_m3_4", "绿化", "lǜhuà", "penghijauan")
        )
    ),

    Exercise(
        id = "u80_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disebut / dinamakan",
        sentenceWithBlank = "叫作 (________)",
        targetHanzi = "叫作",
        targetPinyin = "jiàozuò",
        correctAnswer = "jiaozuo",
        keyboardKeys = listOf("j", "i", "a", "o", "z", "u", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "叫作"
    ),

    Exercise(
        id = "u80_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berkat penghijauan kota dan energi bersih udara di sini makin segar.",
        targetHanzi = "城市 绿化 改善 后 这里 的 空气 越来越 清新",
        targetPinyin = "Chéngshì lǜhuà gǎishàn hòu zhèlǐ de kōngqì yuèláiyuè qīngxīn",
        wordChips = listOf("城市:Chéngshì", "绿化:lǜhuà", "改善:gǎishàn", "后:hòu", "这里:zhèlǐ", "的:de", "空气:kōngqì", "越来越:yuèláiyuè", "清新:qīngxīn"),
        correctAnswer = "城市,绿化,改善,后,这里,的,空气,越来越,清新",
        illustrationRes = 0,
        audioToSpeak = "城市绿化改善后，这里的空气越来越清新。"
    ),

    Exercise(
        id = "u80_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "打开 窗户 让 室外 新鲜 空气 流通 进来 。",
        targetPinyin = "Dǎkāi chuānghu ràng shìwài xīnxiān kōngqì liútōng jìnlái .",
        targetTranslation = "Buka jendela ruangan supaya udara segar dapat mengalir masuk.",
        correctAnswer = "Dǎkāi chuānghu ràng shìwài xīnxiān kōngqì liútōng jìnlái .\n打开 窗户 让 室外 新鲜 空气 流通 进来 。",
        options = listOf(
            "Dǎkāi chuānghu ràng shìwài xīnxiān kōngqì liútōng jìnlái .\n打开 窗户 让 室外 新鲜 空气 流通 进来 。",
            "Chéngzuò gāotiě qù gébì chéngshì zhǐxū bànxiǎoshí shíjiān .\n乘坐 高铁 去 隔壁 城市 只需 半小时 时间 。",
            "Bǎocún zhòngyào wénjiàn zuìhǎo bèifèn liǎngfèn fángzhǐ diūshī .\n保存 重要 文件 最好 备份 两份 防止 丢失 。"
        ),
        audioToSpeak = "打开窗户让室外新鲜空气流通进来。"
    ),

    Exercise(
        id = "u80_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空气",
        targetPinyin = "kōngqì",
        targetTranslation = "udara / atmosfer",
        correctAnswer = "udara / atmosfer",
        audioToSpeak = "空气",
        pictureOptions = listOf(
            PictureOption("u80_s3_p1_opt7_1", "udara / atmosfer", "", R.drawable.art_weather_sunny, true),
            PictureOption("u80_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u80_s3_p1_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u80_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "udara / atmosfer",
        sentenceWithBlank = "空气 (________)",
        targetHanzi = "空气",
        targetPinyin = "kōngqì",
        correctAnswer = "kongqi",
        keyboardKeys = listOf("k", "o", "n", "g", "q", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "空气"
    ),

    Exercise(
        id = "u80_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jembatan megah di atas sungai ini dinamakan Jembatan Persahabatan.",
        targetHanzi = "这座 横跨 大江 的 大桥 叫作 友谊 桥",
        targetPinyin = "Zhèzuò héngkuà dàjiāng de dàqiáo jiàozuò Yǒuyì Qiáo",
        wordChips = listOf("这座:Zhèzuò", "横跨:héngkuà", "大江:dàjiāng", "的:de", "大桥:dàqiáo", "叫作:jiàozuò", "友谊:Yǒuyì", "桥:Qiáo"),
        correctAnswer = "这座,横跨,大江,的,大桥,叫作,友谊,桥",
        audioToSpeak = "这座横跨大江的大桥叫作友谊桥。"
    ),

    Exercise(
        id = "u80_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s3_p1_m10_1", "叫作", "jiàozuò", "disebut / dinamakan"),
            MatchPairItem("u80_s3_p1_m10_2", "空气", "kōngqì", "udara / atmosfer"),
            MatchPairItem("u80_s3_p1_m10_3", "流通", "liútōng", "mengalir / sirkulasi"),
            MatchPairItem("u80_s3_p1_m10_4", "清洁", "qīngjié", "bersih")
        )
    )
)

val bab80Stage3Part2Exercises = listOf(
    Exercise(
        id = "u80_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "力气",
        targetPinyin = "lìqi",
        targetTranslation = "tenaga fisik",
        correctAnswer = "tenaga fisik",
        audioToSpeak = "力气",
        pictureOptions = listOf(
            PictureOption("u80_s3_p2_opt1_1", "tenaga fisik", "", R.drawable.art_sport_fitness, true),
            PictureOption("u80_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u80_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u80_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mesin pengangkat otomatis menghemat sangat banyak tenaga fisik pekerja.",
        targetHanzi = "自动 起重 机器 为 工人 省下 许多 力气",
        targetPinyin = "Zìdòng qǐzhòng jīqì wèi gōngrén shěngxià xǔduō lìqi",
        wordChips = listOf("自动:Zìdòng", "起重:qǐzhòng", "机器:jīqì", "为:wèi", "工人:gōngrén", "省下:shěngxià", "许多:xǔduō", "力气:lìqi"),
        correctAnswer = "自动,起重,机器,为,工人,省下,许多,力气",
        audioToSpeak = "自动起重机器为工人省下许多力气。"
    ),

    Exercise(
        id = "u80_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s3_p2_m3_1", "力气", "lìqi", "tenaga fisik"),
            MatchPairItem("u80_s3_p2_m3_2", "能否", "néngfǒu", "apakah bisa / dapatkah"),
            MatchPairItem("u80_s3_p2_m3_3", "省下", "shěngxià", "menghemat"),
            MatchPairItem("u80_s3_p2_m3_4", "按期", "ànqī", "sesuai jadwal")
        )
    ),

    Exercise(
        id = "u80_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga fisik",
        sentenceWithBlank = "力气 (________)",
        targetHanzi = "力气",
        targetPinyin = "lìqi",
        correctAnswer = "liqi",
        keyboardKeys = listOf("l", "i", "q", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "力气"
    ),

    Exercise(
        id = "u80_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dapatkah proyek jembatan baru ini diselesaikan tepat sesuai jadwal?",
        targetHanzi = "请问 这座 新 大桥 能否 按期 建成 通车",
        targetPinyin = "Qǐngwèn zhèzuò xīn dàqiáo néngfǒu ànqī jiànchéng tōngchē",
        wordChips = listOf("请问:Qǐngwèn", "这座:zhèzuò", "新:xīn", "大桥:dàqiáo", "能否:néngfǒu", "按期:ànqī", "建成:jiànchéng", "通车:tōngchē"),
        correctAnswer = "请问,这座,新,大桥,能否,按期,建成,通车",
        illustrationRes = 0,
        audioToSpeak = "请问这座新大桥能否按期建成通车？"
    ),

    Exercise(
        id = "u80_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 维修 师傅 今天 能否 修好 这台 空调 ？",
        targetPinyin = "Qǐngwèn wéixiū shīfu jīntiān néngfǒu xiūhǎo zhètái kōngtiáo ?",
        targetTranslation = "Dapatkah teknisi memperbaiki mesin pendingin ini hari ini juga?",
        correctAnswer = "Qǐngwèn wéixiū shīfu jīntiān néngfǒu xiūhǎo zhètái kōngtiáo ?\n请问 维修 师傅 今天 能否 修好 这台 空调 ？",
        options = listOf(
            "Qǐngwèn wéixiū shīfu jīntiān néngfǒu xiūhǎo zhètái kōngtiáo ?\n请问 维修 师傅 今天 能否 修好 这台 空调 ？",
            "Qǐngwèn cāntīng chúshī zhōngwǔ zhǔnbèi shénme tèsè càipǐn ?\n请问 餐厅 厨师 中午 准备 什么 特色 菜品 ？",
            "Qǐngwèn huǒchē zhàntái jǐdiǎn kāishǐ jiǎnpiào zǔzhī jìnzhàn ?\n请问 火车 站台 几点 开始 检票 组织 进站 ？"
        ),
        audioToSpeak = "请问维修师傅今天能否修好这台空调？"
    ),

    Exercise(
        id = "u80_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能否",
        targetPinyin = "néngfǒu",
        targetTranslation = "apakah bisa",
        correctAnswer = "apakah bisa",
        audioToSpeak = "能否",
        pictureOptions = listOf(
            PictureOption("u80_s3_p2_opt7_1", "apakah bisa", "", R.drawable.art_log_question, true),
            PictureOption("u80_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u80_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u80_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u80_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "apakah bisa / dapatkah",
        sentenceWithBlank = "能否 (________)",
        targetHanzi = "能否",
        targetPinyin = "néngfǒu",
        correctAnswer = "nengfou",
        keyboardKeys = listOf("n", "e", "g", "f", "o", "u", "a", "i", "b", "d", "h", "j"),
        audioToSpeak = "能否"
    ),

    Exercise(
        id = "u80_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kotak peralatan ini sangat berat, perlu dua orang untuk mengangkatnya.",
        targetHanzi = "这个 工具箱 太 重 我 一个人 没 力气 搬",
        targetPinyin = "Zhège gōngjùxiāng tài zhòng wǒ yígèrén méi lìqi bān",
        wordChips = listOf("这个:Zhège", "工具箱:gōngjùxiāng", "太:tài", "重:zhòng", "我:wǒ", "一个人:yígèrén", "没:méi", "力气:lìqi", "搬:bān"),
        correctAnswer = "这个,工具箱,太,重,我,一个人,没,力气,搬",
        audioToSpeak = "这个工具箱太重，我一个人没力气搬。"
    ),

    Exercise(
        id = "u80_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s3_p2_m10_1", "叫作", "jiàozuò", "disebut"),
            MatchPairItem("u80_s3_p2_m10_2", "空气", "kōngqì", "udara"),
            MatchPairItem("u80_s3_p2_m10_3", "力气", "lìqi", "tenaga fisik"),
            MatchPairItem("u80_s3_p2_m10_4", "能否", "néngfǒu", "apakah bisa")
        )
    )
)
