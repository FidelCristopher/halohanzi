package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan - STAGE 1
// =========================================================================

val bab68Stage1Part1Exercises = listOf(
    Exercise(
        id = "u68_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部分",
        targetPinyin = "bùfen",
        targetTranslation = "bagian / porsi",
        correctAnswer = "bagian / porsi",
        audioToSpeak = "部分",
        pictureOptions = listOf(
            PictureOption("u68_s1_p1_opt1_1", "bagian / porsi", "", R.drawable.art_food_cake, true),
            PictureOption("u68_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u68_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u68_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan proyek ini dibagi menjadi tiga bagian utama.",
        targetHanzi = "这份 项目 报告 包括 三个 主要 部分",
        targetPinyin = "Zhèfèn xiàngmù bàogào bāokuò sānge zhǔyào bùfen",
        wordChips = listOf("这份:Zhèfèn", "项目:xiàngmù", "报告:bàogào", "包括:bāokuò", "三个:sānge", "主要:zhǔyào", "部分:bùfen"),
        correctAnswer = "这份,项目,报告,包括,三个,主要,部分",
        audioToSpeak = "这份项目报告包括三个主要部分。"
    ),

    Exercise(
        id = "u68_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s1_p1_m3_1", "部分", "bùfen", "bagian / porsi"),
            MatchPairItem("u68_s1_p1_m3_2", "部门", "bùmén", "departemen / divisi"),
            MatchPairItem("u68_s1_p1_m3_3", "报告", "bàogào", "laporan"),
            MatchPairItem("u68_s1_p1_m3_4", "合作", "hézuò", "kerja sama")
        )
    ),

    Exercise(
        id = "u68_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian / porsi",
        sentenceWithBlank = "部分 (________)",
        targetHanzi = "部分",
        targetPinyin = "bùfen",
        correctAnswer = "bufen",
        keyboardKeys = listOf("b", "u", "f", "e", "n", "a", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "部分"
    ),

    Exercise(
        id = "u68_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Departemen teknologi dan departemen pemasaran bekerja sama erat.",
        targetHanzi = "技术 部门 和 市场 部门 保持 密切 合作",
        targetPinyin = "Jìshù bùmén hé shìchǎng bùmén bǎochí mìqiè hézuò",
        wordChips = listOf("技术:Jìshù", "部门:bùmén", "和:hé", "市场:shìchǎng", "部门:bùmén", "保持:bǎochí", "密切:mìqiè", "合作:hézuò"),
        correctAnswer = "技术,部门,和,市场,部门,保持,密切,合作",
        illustrationRes = 0,
        audioToSpeak = "技术部门和市场部门保持密切合作。"
    ),

    Exercise(
        id = "u68_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大 部分 员工 都 赞成 这项 调整 方案 。",
        targetPinyin = "Dà bùfen yuángōng dōu zànchéng zhèxiàng tiáozhěng fāng'àn .",
        targetTranslation = "Sebagian besar karyawan setuju dengan usulan perubahan jadwal ini.",
        correctAnswer = "Dà bùfen yuángōng dōu zànchéng zhèxiàng tiáozhěng fāng'àn .\n大 部分 员工 都 赞成 这项 调整 方案 。",
        options = listOf(
            "Dà bùfen yuángōng dōu zànchéng zhèxiàng tiáozhěng fāng'àn .\n大 部分 员工 都 赞成 这项 调整 方案 。",
            "Dà cāochǎng shàngmian dōu tíngmǎn gèzhǒng báisè chēliàng .\n大 操场 上面 都 停满 各种 白色 车辆 。",
            "Dà shūfáng lǐmiàn dōu bǎimǎn gèzhǒng lìshǐ túshū .\n大 书房 里面 都 摆满 各种 历史 图书 。"
        ),
        audioToSpeak = "大部分员工都赞成这项调整方案。"
    ),

    Exercise(
        id = "u68_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部门",
        targetPinyin = "bùmén",
        targetTranslation = "departemen / divisi",
        correctAnswer = "departemen / divisi",
        audioToSpeak = "部门",
        pictureOptions = listOf(
            PictureOption("u68_s1_p1_opt7_1", "departemen / divisi", "", R.drawable.art_work_office, true),
            PictureOption("u68_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u68_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u68_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u68_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "departemen / divisi",
        sentenceWithBlank = "部门 (________)",
        targetHanzi = "部门",
        targetPinyin = "bùmén",
        correctAnswer = "bumen",
        keyboardKeys = listOf("b", "u", "m", "e", "n", "a", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "部门"
    ),

    Exercise(
        id = "u68_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap departemen mengirimkan perwakilan menghadiri rapat bulanan.",
        targetHanzi = "每个 部门 都 派 代表 参加 月度 会议",
        targetPinyin = "Měige bùmén dōu pài dàibiǎo cānjiā yuèdù huìyì",
        wordChips = listOf("每个:Měige", "部门:bùmén", "都:dōu", "派:pài", "代表:dàibiǎo", "参加:cānjiā", "月度:yuèdù", "会议:huìyì"),
        correctAnswer = "每个,部门,都,派,代表,参加,月度,会议",
        audioToSpeak = "每个部门都派代表参加月度会议。"
    ),

    Exercise(
        id = "u68_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s1_p1_m10_1", "部分", "bùfen", "bagian / porsi"),
            MatchPairItem("u68_s1_p1_m10_2", "部门", "bùmén", "departemen / divisi"),
            MatchPairItem("u68_s1_p1_m10_3", "代表", "dàibiǎo", "perwakilan"),
            MatchPairItem("u68_s1_p1_m10_4", "方案", "fāng'àn", "rancangan / skema")
        )
    )
)

val bab68Stage1Part2Exercises = listOf(
    Exercise(
        id = "u68_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查看",
        targetPinyin = "chákàn",
        targetTranslation = "memeriksa / melihat",
        correctAnswer = "memeriksa / melihat",
        audioToSpeak = "查看",
        pictureOptions = listOf(
            PictureOption("u68_s1_p2_opt1_1", "memeriksa / melihat", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u68_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u68_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u68_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan buka kotak surat untuk memeriksa pengumuman terbaru perusahaan.",
        targetHanzi = "请 打开 邮箱 查看 公司 的 最新 通知",
        targetPinyin = "Qǐng dǎkāi yóuxiāng chákàn gōngsī de zuìxīn tōngzhī",
        wordChips = listOf("请:Qǐng", "打开:dǎkāi", "邮箱:yóuxiāng", "查看:chákàn", "公司:gōngsī", "的:de", "最新:zuìxīn", "通知:tōngzhī"),
        correctAnswer = "请,打开,邮箱,查看,公司,的,最新,通知",
        audioToSpeak = "请打开邮箱查看公司的最新通知。"
    ),

    Exercise(
        id = "u68_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s1_p2_m3_1", "查看", "chákàn", "memeriksa / melihat"),
            MatchPairItem("u68_s1_p2_m3_2", "查找", "cházhǎo", "mencari data"),
            MatchPairItem("u68_s1_p2_m3_3", "资料", "zīliào", "data / bahan"),
            MatchPairItem("u68_s1_p2_m3_4", "最新", "zuìxīn", "terbaru")
        )
    ),

    Exercise(
        id = "u68_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa / melihat",
        sentenceWithBlank = "查看 (________)",
        targetHanzi = "查看",
        targetPinyin = "chákàn",
        correctAnswer = "chakan",
        keyboardKeys = listOf("c", "h", "a", "k", "n", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "查看"
    ),

    Exercise(
        id = "u68_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sedang mencari dokumen arsip tahun lalu di komputer.",
        targetHanzi = "她 正在 电脑 里 查找 去年 的 档案 资料",
        targetPinyin = "Tā zhèngzài diànnǎo li cházhǎo qùnián de dàng'àn zīliào",
        wordChips = listOf("她:Tā", "正在:zhèngzài", "电脑:diànnǎo", "里:li", "查找:cházhǎo", "去年:qùnián", "的:de", "档案:dàng'àn", "资料:zīliào"),
        correctAnswer = "她,正在,电脑,里,查找,去年,的,档案,资料",
        illustrationRes = 0,
        audioToSpeak = "她正在电脑里查找去年的档案资料。"
    ),

    Exercise(
        id = "u68_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 仔细 查找 ， 我们 找到 了 故障 原因 。",
        targetPinyin = "Jīngguò zǐxì cházhǎo , wǒmen zhǎodào le gùzhàng yuányīn .",
        targetTranslation = "Kami menemukan penyebab gangguan sistem setelah melakukan pencarian teliti.",
        correctAnswer = "Jīngguò zǐxì cházhǎo , wǒmen zhǎodào le gùzhàng yuányīn .\n经过 仔细 查找 ， 我们 找到 了 故障 原因 。",
        options = listOf(
            "Jīngguò zǐxì cházhǎo , wǒmen zhǎodào le gùzhàng yuányīn .\n经过 仔细 查找 ， 我们 找到 了 故障 原因 。",
            "Jīngguò rènzhēn zhǔnbèi , wǒmen yíngdé le zúqiú bǐsài .\n经过 认真 准备 ， 我们 赢得 了 足球 比赛 。",
            "Jīngguò rèliè tǎolùn , wǒmen quèdìng le lǚyóu lùxiàn .\n经过 热烈 讨论 ， 我们 确定 了 旅游 路线 。"
        ),
        audioToSpeak = "经过仔细查找，我们找到了故障原因。"
    ),

    Exercise(
        id = "u68_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查找",
        targetPinyin = "cházhǎo",
        targetTranslation = "mencari data",
        correctAnswer = "mencari data",
        audioToSpeak = "查找",
        pictureOptions = listOf(
            PictureOption("u68_s1_p2_opt7_1", "mencari data", "", R.drawable.art_edu_study, true),
            PictureOption("u68_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u68_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u68_s1_p2_opt7_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u68_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari data / informasi",
        sentenceWithBlank = "查找 (________)",
        targetHanzi = "查找",
        targetPinyin = "cházhǎo",
        correctAnswer = "chazhao",
        keyboardKeys = listOf("c", "h", "a", "z", "o", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "查找"
    ),

    Exercise(
        id = "u68_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer datang ke lokasi proyek untuk memeriksa kemajuan kerja.",
        targetHanzi = "经理 亲自 去 现场 查看 工程 进度",
        targetPinyin = "Jīnglǐ qīnzì qù xiànchǎng chákàn gōngchéng jìndù",
        wordChips = listOf("经理:Jīnglǐ", "亲自:qīnzì", "去:qù", "现场:xiànchǎng", "查看:chákàn", "工程:gōngchéng", "进度:jìndù"),
        correctAnswer = "经理,亲自,去,现场,查看,工程,进度",
        audioToSpeak = "经理亲自去现场查看工程进度。"
    ),

    Exercise(
        id = "u68_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s1_p2_m10_1", "部分", "bùfen", "bagian / porsi"),
            MatchPairItem("u68_s1_p2_m10_2", "部门", "bùmén", "departemen"),
            MatchPairItem("u68_s1_p2_m10_3", "查看", "chákàn", "memeriksa"),
            MatchPairItem("u68_s1_p2_m10_4", "查找", "cházhǎo", "mencari data")
        )
    )
)
