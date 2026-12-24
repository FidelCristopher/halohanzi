package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage3Part1Exercises = listOf(
    Exercise(
        id = "u152_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实验室",
        targetPinyin = "shíyànshì",
        targetTranslation = "laboratorium",
        correctAnswer = "laboratorium",
        audioToSpeak = "实验室",
        pictureOptions = listOf(
            PictureOption("u152_s3_p1_opt1_1", "laboratorium", "", R.drawable.art_edu_classroom, true),
            PictureOption("u152_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u152_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laboratorium baru ini dilengkapi beragam instrumen pengukuran berpresisi tinggi.",
        targetHanzi = "新 实验室 配备 了 许多 精密 仪器 。",
        targetPinyin = "Xīn shíyànshì pèibèi le xǔduō jīngmì yíqì .",
        wordChips = listOf("新:Xīn", "实验室:shíyànshì", "配备:pèibèi", "了:le", "许多:xǔduō", "精密:jīngmì", "仪器:yíqì", "。:."),
        correctAnswer = "新,实验室,配备,了,许多,精密,仪器,。",
        audioToSpeak = "新实验室配备了许多精密仪器。"
    ),

    Exercise(
        id = "u152_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s3_p1_m3_1", "实验室", "shíyànshì", "laboratorium"),
            MatchPairItem("u152_s3_p1_m3_2", "事实", "shìshí", "fakta"),
            MatchPairItem("u152_s3_p1_m3_3", "试验", "shìyàn", "uji coba / menguji"),
            MatchPairItem("u152_s3_p1_m3_4", "搜索", "sōusuǒ", "mencari / menelusuri")
        )
    ),

    Exercise(
        id = "u152_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laboratorium",
        sentenceWithBlank = "实验室 (________)",
        targetHanzi = "实验室",
        targetPinyin = "shíyànshì",
        correctAnswer = "shiyanshi",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "o", "u", "e", "g", "t", "c"),
        audioToSpeak = "实验室"
    ),

    Exercise(
        id = "u152_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fakta membuktikan bahwa kerja sama lintas disiplin menghasilkan terobosan besar.",
        targetHanzi = "事实 证明 跨 学科 合作 能 带来 突破 。",
        targetPinyin = "Shìshí zhèngmíng kuà xuékē hézuò néng dàilái tūpò .",
        wordChips = listOf("事实:Shìshí", "证明:zhèngmíng", "跨:kuà", "学科:xuékē", "合作:hézuò", "能:néng", "带来:dàilái", "突破:tūpò", "。:."),
        correctAnswer = "事实,证明,跨,学科,合作,能,带来,突破,。",
        illustrationRes = 0,
        audioToSpeak = "事实证明跨学科合作能带来突破。"
    ),

    Exercise(
        id = "u152_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 实验室 之前 ， 请 务必 关闭 电源 和 门窗 。",
        targetPinyin = "Líkāi shíyànshì zhīqián , qǐng wùbì guānbì diànyuán hé ménchuāng .",
        targetTranslation = "Sebelum meninggalkan laboratorium, mohon pastikan mematikan listrik serta menutup pintu dan jendela.",
        correctAnswer = "Líkāi shíyànshì zhīqián , qǐng wùbì guānbì diànyuán hé ménchuāng .\n离开 实验室 之前 ， 请 务必 关闭 电源 和 门窗 。",
        options = listOf(
            "Líkāi shíyànshì zhīqián , qǐng wùbì guānbì diànyuán hé ménchuāng .\n离开 实验室 之前 ， 请 务必 关闭 电源 和 门窗 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "离开实验室之前，请务必关闭电源和门窗。"
    ),

    Exercise(
        id = "u152_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事实",
        targetPinyin = "shìshí",
        targetTranslation = "fakta",
        correctAnswer = "fakta",
        audioToSpeak = "事实",
        pictureOptions = listOf(
            PictureOption("u152_s3_p1_opt7_1", "fakta", "", R.drawable.art_work_clipboard, true),
            PictureOption("u152_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u152_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fakta",
        sentenceWithBlank = "事实 (________)",
        targetHanzi = "事实",
        targetPinyin = "shìshí",
        correctAnswer = "shishi",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "o", "u", "e", "g", "t", "c"),
        audioToSpeak = "事实"
    ),

    Exercise(
        id = "u152_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laporan ilmiah harus berpijak pada fakta objektif dan tidak boleh mengada-ada.",
        targetHanzi = "科学 报告 必须 尊重 客观 事实 。",
        targetPinyin = "Kēxué bàogào bìxū zūnzhòng kèguān shìshí .",
        wordChips = listOf("科学:Kēxué", "报告:bàogào", "必须:bìxū", "尊重:zūnzhòng", "客观:kèguān", "事实:shìshí", "。:."),
        correctAnswer = "科学,报告,必须,尊重,客观,事实,。",
        audioToSpeak = "科学报告必须尊重客观事实。"
    ),

    Exercise(
        id = "u152_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "面对 摆 在 眼前 的 事实 ， 大家 立刻 调整 了 方案 。",
        targetPinyin = "Miànduì bǎi zài yǎnqián de shìshí , dàjiā lìkè tiáozhěng le fāng'àn .",
        targetTranslation = "Menghadapi fakta yang terpampang di depan mata, semua segera menyesuaikan rencana.",
        correctAnswer = "Miànduì bǎi zài yǎnqián de shìshí , dàjiā lìkè tiáozhěng le fāng'àn .\n面对 摆 在 眼前 的 事实 ， 大家 立刻 调整 了 方案 。",
        options = listOf(
            "Miànduì bǎi zài yǎnqián de shìshí , dàjiā lìkè tiáozhěng le fāng'àn .\n面对 摆 在 眼前 的 事实 ， 大家 立刻 调整 了 方案 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "面对摆在眼前的事实，大家立刻调整了方案。"
    )
)

val bab152Stage3Part2Exercises = listOf(
    Exercise(
        id = "u152_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试验",
        targetPinyin = "shìyàn",
        targetTranslation = "uji coba / menguji",
        correctAnswer = "uji coba / menguji",
        audioToSpeak = "试验",
        pictureOptions = listOf(
            PictureOption("u152_s3_p2_opt1_1", "uji coba / menguji", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u152_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u152_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biji padi varietas unggul ini telah lulus uji coba lapangan selama dua tahun.",
        targetHanzi = "这 种 新 稻种 通过 了 田间 试验 。",
        targetPinyin = "Zhè zhǒng xīn dàozhǒng tōngguò le tiánjiān shìyàn .",
        wordChips = listOf("这:Zhè", "种:zhǒng", "新:xīn", "稻种:dàozhǒng", "通过:tōngguò", "了:le", "田间:tiánjiān", "试验:shìyàn", "。:."),
        correctAnswer = "这,种,新,稻种,通过,了,田间,试验,。",
        audioToSpeak = "这种新稻种通过了田间试验。"
    ),

    Exercise(
        id = "u152_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s3_p2_m3_1", "试验", "shìyàn", "uji coba / menguji"),
            MatchPairItem("u152_s3_p2_m3_2", "搜索", "sōusuǒ", "mencari / menelusuri"),
            MatchPairItem("u152_s3_p2_m3_3", "实验室", "shíyànshì", "laboratorium"),
            MatchPairItem("u152_s3_p2_m3_4", "事实", "shìshí", "fakta")
        )
    ),

    Exercise(
        id = "u152_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uji coba / menguji",
        sentenceWithBlank = "试验 (________)",
        targetHanzi = "试验",
        targetPinyin = "shìyàn",
        correctAnswer = "shiyan",
        keyboardKeys = listOf("s", "h", "i", "y", "a", "n", "o", "u", "e", "g", "t", "c"),
        audioToSpeak = "试验"
    ),

    Exercise(
        id = "u152_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masukkan kata kunci di kolom pencarian untuk mencari makalah ilmiah terkait.",
        targetHanzi = "输入 关键词 就 能 搜索 相关 学术 文献 。",
        targetPinyin = "Shūrù guānjiàncí jiù néng sōusuǒ xiāngguān xuéshù wénxiàn .",
        wordChips = listOf("输入:Shūrù", "关键词:guānjiàncí", "就:jiù", "能:néng", "搜索:sōusuǒ", "相关:xiāngguān", "学术:xuéshù", "文献:wénxiàn", "。:."),
        correctAnswer = "输入,关键词,就,能,搜索,相关,学术,文献,。",
        illustrationRes = 0,
        audioToSpeak = "输入关键词就能搜索相关学术文献。"
    ),

    Exercise(
        id = "u152_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新型 环保 汽车 在 正式 上市 前 经过 了 严格 试验 。",
        targetPinyin = "Xīnxíng huánbǎo qìchē zài zhèngshì shàngshì qián jīngguò le yángé shìyàn .",
        targetTranslation = "Mobil ramah lingkungan jenis baru menjalani uji coba ketat sebelum resmi dipasarkan.",
        correctAnswer = "Xīnxíng huánbǎo qìchē zài zhèngshì shàngshì qián jīngguò le yángé shìyàn .\n新型 环保 汽车 在 正式 上市 前 经过 了 严格 试验 。",
        options = listOf(
            "Xīnxíng huánbǎo qìchē zài zhèngshì shàngshì qián jīngguò le yángé shìyàn .\n新型 环保 汽车 在 正式 上市 前 经过 了 严格 试验 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "新型环保汽车在正式上市前经过了严格试验。"
    ),

    Exercise(
        id = "u152_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜索",
        targetPinyin = "sōusuǒ",
        targetTranslation = "mencari / menelusuri",
        correctAnswer = "mencari / menelusuri",
        audioToSpeak = "搜索",
        pictureOptions = listOf(
            PictureOption("u152_s3_p2_opt7_1", "mencari / menelusuri", "", R.drawable.art_digi_internet, true),
            PictureOption("u152_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u152_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari / menelusuri",
        sentenceWithBlank = "搜索 (________)",
        targetHanzi = "搜索",
        targetPinyin = "sōusuǒ",
        correctAnswer = "sousuo",
        keyboardKeys = listOf("s", "o", "u", "h", "i", "y", "a", "n", "e", "g", "t", "c"),
        audioToSpeak = "搜索"
    ),

    Exercise(
        id = "u152_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mencari bahan referensi sejarah di basis data daring universitas.",
        targetHanzi = "我 在 数据库 里 搜索 历史 资料 。",
        targetPinyin = "Wǒ zài shùjùkù lǐ sōusuǒ lìshǐ zīliào .",
        wordChips = listOf("我:Wǒ", "在:zài", "数据库:shùjùkù", "里:lǐ", "搜索:sōusuǒ", "历史:lìshǐ", "资料:zīliào", "。:."),
        correctAnswer = "我,在,数据库,里,搜索,历史,资料,。",
        audioToSpeak = "我在数据库里搜索历史资料。"
    ),

    Exercise(
        id = "u152_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "善用 搜索 工具 可以 帮 我们 快速 查证 科学 事实 。",
        targetPinyin = "Shànyòng sōusuǒ gōngjù kěyǐ bāng wǒmen kuàisù cházhèng kēxué shìshí .",
        targetTranslation = "Pandai memakai alat pencarian membantu kita memverifikasi fakta ilmiah dengan cepat.",
        correctAnswer = "Shànyòng sōusuǒ gōngjù kěyǐ bāng wǒmen kuàisù cházhèng kēxué shìshí .\n善用 搜索 工具 可以 帮 我们 快速 查证 科学 事实 。",
        options = listOf(
            "Shànyòng sōusuǒ gōngjù kěyǐ bāng wǒmen kuàisù cházhèng kēxué shìshí .\n善用 搜索 工具 可以 帮 我们 快速 查证 科学 事实 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "善用搜索工具可以帮我们快速查证科学事实。"
    )
)
