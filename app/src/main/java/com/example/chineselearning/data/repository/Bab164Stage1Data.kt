package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage1Part1Exercises = listOf(
    Exercise(
        id = "u164_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成果",
        targetPinyin = "chéngguǒ",
        targetTranslation = "hasil / capaian",
        correctAnswer = "hasil / capaian",
        audioToSpeak = "成果",
        pictureOptions = listOf(
            PictureOption("u164_s1_p1_opt1_1", "hasil / capaian", "", R.drawable.art_eval_trophy, true),
            PictureOption("u164_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u164_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u164_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u164_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成就",
        targetPinyin = "chéngjiù",
        targetTranslation = "prestasi / pencapaian",
        correctAnswer = "prestasi / pencapaian",
        audioToSpeak = "成就",
        pictureOptions = listOf(
            PictureOption("u164_s1_p1_opt2_1", "prestasi / pencapaian", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u164_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u164_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u164_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u164_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s1_p1_m3_1", "成果", "chéngguǒ", "hasil / capaian"),
            MatchPairItem("u164_s1_p1_m3_2", "成就", "chéngjiù", "prestasi / pencapaian"),
            MatchPairItem("u164_s1_p1_m3_3", "成立", "chénglì", "mendirikan"),
            MatchPairItem("u164_s1_p1_m3_4", "达成", "dáchéng", "mencapai kesepakatan")
        )
    ),

    Exercise(
        id = "u164_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hasil / capaian",
        sentenceWithBlank = "成果 (________)",
        targetHanzi = "成果",
        targetPinyin = "chéngguǒ",
        correctAnswer = "chengguo",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "u", "o", "j", "i", "l", "d", "a"),
        audioToSpeak = "成果"
    ),

    Exercise(
        id = "u164_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prestasi / pencapaian",
        sentenceWithBlank = "成就 (________)",
        targetHanzi = "成就",
        targetPinyin = "chéngjiù",
        correctAnswer = "chengjiu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "j", "i", "u", "o", "l", "d", "a"),
        audioToSpeak = "成就"
    ),

    Exercise(
        id = "u164_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科研 团队 历时 三 年 终于 取得 了 突破性 成果 。",
        targetPinyin = "Kēyán tuánduì lìshí sān nián zhōngyú qǔdé le tūpòxìng chéngguǒ .",
        targetTranslation = "Tim riset selama tiga tahun akhirnya meraih hasil capaian yang penuh terobosan.",
        correctAnswer = "Kēyán tuánduì lìshí sān nián zhōngyú qǔdé le tūpòxìng chéngguǒ .\n科研 团队 历时 三 年 终于 取得 了 突破性 成果 。",
        options = listOf(
            "Kēyán tuánduì lìshí sān nián zhōngyú qǔdé le tūpòxìng chéngguǒ .\n科研 团队 历时 三 年 终于 取得 了 突破性 成果 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "科研团队历时三年终于取得了突破性成果。"
    ),

    Exercise(
        id = "u164_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每 一 项 伟大 成就 的 背后 都 是 日复一日 的 坚持 。",
        targetPinyin = "Měi yí xiàng wěidà chéngjiù de bèihòu dōu shì rìfùyírì de jiānchí .",
        targetTranslation = "Di balik setiap prestasi besar selalu ada ketekunan hari demi hari.",
        correctAnswer = "Měi yí xiàng wěidà chéngjiù de bèihòu dōu shì rìfùyírì de jiānchí .\n每 一 项 伟大 成就 的 背后 都 是 日复一日 的 坚持 。",
        options = listOf(
            "Měi yí xiàng wěidà chéngjiù de bèihòu dōu shì rìfùyírì de jiānchí .\n每 一 项 伟大 成就 的 背后 都 是 日复一日 的 坚持 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "每一项伟大成就的背后都是日复一日的坚持。"
    ),

    Exercise(
        id = "u164_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami ingin membagikan hasil kerja keras ini kepada seluruh anggota tim.",
        targetHanzi = "我们 与 全体 成员 分享 这 份 劳动 成果 。",
        targetPinyin = "Wǒmen yǔ quántǐ chéngyuán fēnxiǎng zhè fèn láodòng chéngguǒ .",
        wordChips = listOf("我们:Wǒmen", "与:yǔ", "全体:quántǐ", "成员:chéngyuán", "分享:fēnxiǎng", "这:zhè", "份:fèn", "劳动:láodòng", "成果:chéngguǒ", "。:."),
        correctAnswer = "我们,与,全体,成员,分享,这,份,劳动,成果,。",
        illustrationRes = 0,
        audioToSpeak = "我们与全体成员分享这份劳动成果。"
    ),

    Exercise(
        id = "u164_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran ini menampilkan hasil inovasi terbaru dari sepuluh universitas.",
        targetHanzi = "展览 展示 了 十 所 高校 的 最新 成果 。",
        targetPinyin = "Zhǎnlǎn zhǎnshì le shí suǒ gāoxiào de zuìxīn chéngguǒ .",
        wordChips = listOf("展览:Zhǎnlǎn", "展示:zhǎnshì", "了:le", "十:shí", "所:suǒ", "高校:gāoxiào", "的:de", "最新:zuìxīn", "成果:chéngguǒ", "。:."),
        correctAnswer = "展览,展示,了,十,所,高校,的,最新,成果,。",
        audioToSpeak = "展览展示了十所高校的最新成果。"
    ),

    Exercise(
        id = "u164_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ilmuwan senior tersebut meraih prestasi gemilang di bidang energi bersih.",
        targetHanzi = "这 位 科学家 在 环保 领域 取得 卓越 成就 。",
        targetPinyin = "Zhè wèi kēxuéjiā zài huánbǎo lǐngyù qǔdé zhuóyuè chéngjiù .",
        wordChips = listOf("这:Zhè", "位:wèi", "科学家:kēxuéjiā", "在:zài", "环保:huánbǎo", "领域:lǐngyù", "取得:qǔdé", "卓越:zhuóyuè", "成就:chéngjiù", "。:."),
        correctAnswer = "这,位,科学家,在,环保,领域,取得,卓越,成就,。",
        audioToSpeak = "这位科学家在环保领域取得卓越成就。"
    )
)

val bab164Stage1Part2Exercises = listOf(
    Exercise(
        id = "u164_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成立",
        targetPinyin = "chénglì",
        targetTranslation = "mendirikan",
        correctAnswer = "mendirikan",
        audioToSpeak = "成立",
        pictureOptions = listOf(
            PictureOption("u164_s1_p2_opt1_1", "mendirikan", "", R.drawable.art_work_office, true),
            PictureOption("u164_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u164_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u164_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u164_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "达成",
        targetPinyin = "dáchéng",
        targetTranslation = "mencapai kesepakatan",
        correctAnswer = "mencapai kesepakatan",
        audioToSpeak = "达成",
        pictureOptions = listOf(
            PictureOption("u164_s1_p2_opt2_1", "mencapai kesepakatan", "", R.drawable.art_two_friends, true),
            PictureOption("u164_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u164_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u164_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u164_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s1_p2_m3_1", "成立", "chénglì", "mendirikan"),
            MatchPairItem("u164_s1_p2_m3_2", "达成", "dáchéng", "mencapai kesepakatan"),
            MatchPairItem("u164_s1_p2_m3_3", "成果", "chéngguǒ", "hasil / capaian"),
            MatchPairItem("u164_s1_p2_m3_4", "成就", "chéngjiù", "prestasi / pencapaian")
        )
    ),

    Exercise(
        id = "u164_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan",
        sentenceWithBlank = "成立 (________)",
        targetHanzi = "成立",
        targetPinyin = "chénglì",
        correctAnswer = "chengli",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "l", "i", "d", "a", "u", "o", "j"),
        audioToSpeak = "成立"
    ),

    Exercise(
        id = "u164_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencapai kesepakatan",
        sentenceWithBlank = "达成 (________)",
        targetHanzi = "达成",
        targetPinyin = "dáchéng",
        correctAnswer = "dacheng",
        keyboardKeys = listOf("d", "a", "c", "h", "e", "n", "g", "l", "i", "u", "o", "j"),
        audioToSpeak = "达成"
    ),

    Exercise(
        id = "u164_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 专注 清洁 能源 的 公司 成立 于 十 年 前 。",
        targetPinyin = "Zhè jiā zhuānzhù qīngjié néngyuán de gōngsī chénglì yú shí nián qián .",
        targetTranslation = "Perusahaan yang berfokus pada energi bersih ini didirikan sepuluh tahun lalu.",
        correctAnswer = "Zhè jiā zhuānzhù qīngjié néngyuán de gōngsī chénglì yú shí nián qián .\n这 家 专注 清洁 能源 的 公司 成立 于 十 年 前 。",
        options = listOf(
            "Zhè jiā zhuānzhù qīngjié néngyuán de gōngsī chénglì yú shí nián qián .\n这 家 专注 清洁 能源 的 公司 成立 于 十 年 前 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这家专注清洁能源的公司成立于十年前。"
    ),

    Exercise(
        id = "u164_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 充分 沟通 ， 双方 终于 就 价格 达成 了 一致 。",
        targetPinyin = "Jīngguò chōngfèn gōutōng , shuāngfāng zhōngyú jiù jiàgé dáchéng le yízhì .",
        targetTranslation = "Setelah berkomunikasi secara penuh, kedua pihak akhirnya mencapai kesepakatan soal harga.",
        correctAnswer = "Jīngguò chōngfèn gōutōng , shuāngfāng zhōngyú jiù jiàgé dáchéng le yízhì .\n经过 充分 沟通 ， 双方 终于 就 价格 达成 了 一致 。",
        options = listOf(
            "Jīngguò chōngfèn gōutōng , shuāngfāng zhōngyú jiù jiàgé dáchéng le yízhì .\n经过 充分 沟通 ， 双方 终于 就 价格 达成 了 一致 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过充分沟通，双方终于就价格达成了一致。"
    ),

    Exercise(
        id = "u164_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami membentuk kelompok kerja khusus untuk menangani proyek besar ini.",
        targetHanzi = "公司 成立 了 专门 的 项目 工作 组 。",
        targetPinyin = "Gōngsī chénglì le zhuānmén de xiàngmù gōngzuò zǔ .",
        wordChips = listOf("公司:Gōngsī", "成立:chénglì", "了:le", "专门:zhuānmén", "的:de", "项目:xiàngmù", "工作:gōngzuò", "组:zǔ", "。:."),
        correctAnswer = "公司,成立,了,专门,的,项目,工作,组,。",
        illustrationRes = 0,
        audioToSpeak = "公司成立了专门的项目工作组。"
    ),

    Exercise(
        id = "u164_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah kami tahun lalu mendirikan klub robotika bagi para siswa.",
        targetHanzi = "学校 去年 成立 了 机器人 社团 。",
        targetPinyin = "Xuéxiào qùnián chénglì le jīqìrén shètuán .",
        wordChips = listOf("学校:Xuéxiào", "去年:qùnián", "成立:chénglì", "了:le", "机器人:jīqìrén", "社团:shètuán", "。:."),
        correctAnswer = "学校,去年,成立,了,机器人,社团,。",
        audioToSpeak = "学校去年成立了机器人社团。"
    ),

    Exercise(
        id = "u164_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan kerja sama erat seluruh anggota, kami berhasil mencapai target tahunan.",
        targetHanzi = "全体 成员 齐心 协力 达成 了 年度 目标 。",
        targetPinyin = "Quántǐ chéngyuán qíxīn xiélì dáchéng le niándù mùbiāo .",
        wordChips = listOf("全体:Quántǐ", "成员:chéngyuán", "齐心:qíxīn", "协力:xiélì", "达成:dáchéng", "了:le", "年度:niándù", "目标:mùbiāo", "。:."),
        correctAnswer = "全体,成员,齐心,协力,达成,了,年度,目标,。",
        audioToSpeak = "全体成员齐心协力达成了年度目标。"
    )
)
