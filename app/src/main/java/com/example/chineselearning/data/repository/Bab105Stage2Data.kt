package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage2Part1Exercises = listOf(
    Exercise(
        id = "u105_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基本",
        targetPinyin = "jīběn",
        targetTranslation = "mendasar / pada dasarnya",
        correctAnswer = "mendasar / pada dasarnya",
        audioToSpeak = "基本",
        pictureOptions = listOf(
            PictureOption("u105_s2_p1_opt1_1", "mendasar / pada dasarnya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u105_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u105_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u105_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u105_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dilihat secara keseluruhan, kamu pada dasarnya sudah menguasai seluruh kosakata inti HSK 4.",
        targetHanzi = "从 整体 来 看 ， 你 已 基本 掌握 全部 核心 词汇 。",
        targetPinyin = "Cóng zhěngtǐ lái kàn , nǐ yǐ jīběn zhǎngwò quánbù héxīn cíhuì .",
        wordChips = listOf("从:Cóng", "整体:zhěngtǐ", "来:lái", "看:kàn", "，:,", "你:nǐ", "已:yǐ", "基本:jīběn", "掌握:zhǎngwò", "全部:quánbù", "核心:héxīn", "词汇:cíhuì", "。:."),
        correctAnswer = "从,整体,来,看,，,你,已,基本,掌握,全部,核心,词汇,。",
        audioToSpeak = "从整体来看，你已基本掌握全部核心词汇。"
    ),

    Exercise(
        id = "u105_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s2_p1_m3_1", "基本", "jīběn", "mendasar / dasarnya"),
            MatchPairItem("u105_s2_p1_m3_2", "目的", "mùdì", "tujuan / sasaran"),
            MatchPairItem("u105_s2_p1_m3_3", "整体", "zhěngtǐ", "keseluruhan"),
            MatchPairItem("u105_s2_p1_m3_4", "词汇", "cíhuì", "kosakata")
        )
    ),

    Exercise(
        id = "u105_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendasar / pada dasarnya",
        sentenceWithBlank = "基本 (________)",
        targetHanzi = "基本",
        targetPinyin = "jīběn",
        correctAnswer = "jiben",
        keyboardKeys = listOf("j", "i", "b", "e", "n", "a", "o", "u", "g", "d", "h", "s"),
        audioToSpeak = "基本"
    ),

    Exercise(
        id = "u105_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tujuan utama evaluasi komprehensif ini adalah membantu pelajar siap melangkah ke tingkat lanjut.",
        targetHanzi = "本次 测评 的 主要 目的 是 检验 综合 运用 能力 。",
        targetPinyin = "Běncì cèpíng de zhǔyào mùdì shì jiǎnyàn zōnghé yùnyòng nénglì .",
        wordChips = listOf("本次:Běncì", "测评:cèpíng", "的:de", "主要:zhǔyào", "目的:mùdì", "是:shì", "检验:jiǎnyàn", "综合:zōnghé", "运用:yùnyòng", "能力:nénglì", "。:."),
        correctAnswer = "本次,测评,的,主要,目的,是,检验,综合,运用,能力,。",
        illustrationRes = 0,
        audioToSpeak = "本次测评的主要目的是检验综合运用能力。"
    ),

    Exercise(
        id = "u105_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遵守 学术 诚信 是 每 位 研究者 最 基本 的 素养 。",
        targetPinyin = "Zūnshǒu xuéshù chéngxìn shì měi wèi yánjiūzhě zuì jīběn de sùyǎng .",
        targetTranslation = "Mematuhi integritas akademik adalah kualitas paling mendasar setiap peneliti.",
        correctAnswer = "Zūnshǒu xuéshù chéngxìn shì měi wèi yánjiūzhě zuì jīběn de sùyǎng .\n遵守 学术 诚信 是 每 位 研究者 最 基本 的 素养 。",
        options = listOf(
            "Zūnshǒu xuéshù chéngxìn shì měi wèi yánjiūzhě zuì jīběn de sùyǎng .\n遵守 学术 诚信 是 每 位 研究者 最 基本 的 素养 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "遵守学术诚信是每位研究者最基本的素养。"
    ),

    Exercise(
        id = "u105_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目的",
        targetPinyin = "mùdì",
        targetTranslation = "tujuan / sasaran",
        correctAnswer = "tujuan / sasaran",
        audioToSpeak = "目的",
        pictureOptions = listOf(
            PictureOption("u105_s2_p1_opt7_1", "tujuan / sasaran", "", R.drawable.art_eval_trophy, true),
            PictureOption("u105_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u105_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u105_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u105_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tujuan / sasaran",
        sentenceWithBlank = "目的 (________)",
        targetHanzi = "目的",
        targetPinyin = "mùdì",
        correctAnswer = "mudi",
        keyboardKeys = listOf("m", "u", "d", "i", "a", "e", "o", "n", "g", "b", "h", "s"),
        audioToSpeak = "目的"
    ),

    Exercise(
        id = "u105_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan tujuan belajar yang jelas, usaha kita setiap hari akan semakin terarah dan bermakna.",
        targetHanzi = "明确 了 学习 目的 之后 ， 每天 的 努力 更 有 方向 。",
        targetPinyin = "Míngquè le xuéxí mùdì zhīhòu , měitiān de nǔlì gèng yǒu fāngxiàng .",
        wordChips = listOf("明确:Míngquè", "了:le", "学习:xuéxí", "目的:mùdì", "之后:zhīhòu", "，:,", "每天:měitiān", "的:de", "努力:nǔlì", "更:gèng", "有:yǒu", "方向:fāngxiàng", "。:."),
        correctAnswer = "明确,了,学习,目的,之后,，,每天,的,努力,更,有,方向,。",
        audioToSpeak = "明确了学习目的之后，每天的努力更有方向。"
    ),

    Exercise(
        id = "u105_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s2_p1_m10_1", "基本", "jīběn", "esensial / pokok"),
            MatchPairItem("u105_s2_p1_m10_2", "目的", "mùdì", "maksud / target"),
            MatchPairItem("u105_s2_p1_m10_3", "检验", "jiǎnyàn", "menguji / mengecek"),
            MatchPairItem("u105_s2_p1_m10_4", "明确", "míngquè", "jelas dan tegas")
        )
    )
)

val bab105Stage2Part2Exercises = listOf(
    Exercise(
        id = "u105_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偶尔",
        targetPinyin = "ǒu'ěr",
        targetTranslation = "sesekali / kadang-kadang",
        correctAnswer = "sesekali / kadang-kadang",
        audioToSpeak = "偶尔",
        pictureOptions = listOf(
            PictureOption("u105_s2_p2_opt1_1", "sesekali / kadang-kadang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u105_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u105_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u105_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u105_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam proses belajar bahasa, sesekali menemui hambatan adalah hal yang sangat wajar.",
        targetHanzi = "学习 语言 的 过程 中 ， 偶尔 遇到 瓶颈 十分 正常 。",
        targetPinyin = "Xuéxí yǔyán de guòchéng zhōng , ǒu'ěr yùdào píngjǐng shífēn zhèngcháng .",
        wordChips = listOf("学习:Xuéxí", "语言:yǔyán", "的:de", "过程:guòchéng", "中:zhōng", "，:,", "偶尔:ǒu'ěr", "遇到:yùdào", "瓶颈:píngjǐng", "十分:shífēn", "正常:zhèngcháng", "。:."),
        correctAnswer = "学习,语言,的,过程,中,，,偶尔,遇到,瓶颈,十分,正常,。",
        audioToSpeak = "学习语言的过程中，偶尔遇到瓶颈十分正常。"
    ),

    Exercise(
        id = "u105_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s2_p2_m3_1", "偶尔", "ǒu'ěr", "sesekali"),
            MatchPairItem("u105_s2_p2_m3_2", "情况", "qíngkuàng", "situasi / kondisi"),
            MatchPairItem("u105_s2_p2_m3_3", "瓶颈", "píngjǐng", "hambatan / titik jenuh"),
            MatchPairItem("u105_s2_p2_m3_4", "具体", "jùtǐ", "spesifik / konkret")
        )
    ),

    Exercise(
        id = "u105_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesekali / kadang-kadang",
        sentenceWithBlank = "偶尔 (________)",
        targetHanzi = "偶尔",
        targetPinyin = "ǒu'ěr",
        correctAnswer = "ouer",
        keyboardKeys = listOf("o", "u", "e", "r", "a", "i", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "偶尔"
    ),

    Exercise(
        id = "u105_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menganalisis masalah secara fleksibel berdasarkan situasi nyata di lapangan.",
        targetHanzi = "处理 问题 时 要 根据 具体 情况 灵活 调整 策略 。",
        targetPinyin = "Chǔlǐ wèntí shí yào gēnjù jùtǐ qíngkuàng línghuó tiáozhěng cèlüè .",
        wordChips = listOf("处理:Chǔlǐ", "问题:wèntí", "时:shí", "要:yào", "根据:gēnjù", "具体:jùtǐ", "情况:qíngkuàng", "灵活:línghuó", "调整:tiáozhěng", "策略:cèlüè", "。:."),
        correctAnswer = "处理,问题,时,要,根据,具体,情况,灵活,调整,策略,。",
        illustrationRes = 0,
        audioToSpeak = "处理问题时要根据具体情况灵活调整策略。"
    ),

    Exercise(
        id = "u105_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "紧张 备考 之余 ， 偶尔 散步 放松 也 有助于 记忆 。",
        targetPinyin = "Jǐnzhāng bèikǎo zhīyú , ǒu'ěr sànbù fàngsōng yě yǒuzhùyú jìyì .",
        targetTranslation = "Di sela persiapan ujian yang padat, sesekali berjalan santai juga membantu daya ingat.",
        correctAnswer = "Jǐnzhāng bèikǎo zhīyú , ǒu'ěr sànbù fàngsōng yě yǒuzhùyú jìyì .\n紧张 备考 之余 ， 偶尔 散步 放松 也 有助于 记忆 。",
        options = listOf(
            "Jǐnzhāng bèikǎo zhīyú , ǒu'ěr sànbù fàngsōng yě yǒuzhùyú jìyì .\n紧张 备考 之余 ， 偶尔 散步 放松 也 有助于 记忆 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "紧张备考之余，偶尔散步放松也有助于记忆。"
    ),

    Exercise(
        id = "u105_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情况",
        targetPinyin = "qíngkuàng",
        targetTranslation = "situasi / keadaan",
        correctAnswer = "situasi / keadaan",
        audioToSpeak = "情况",
        pictureOptions = listOf(
            PictureOption("u105_s2_p2_opt7_1", "situasi / keadaan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u105_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u105_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u105_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u105_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situasi / keadaan",
        sentenceWithBlank = "情况 (________)",
        targetHanzi = "情况",
        targetPinyin = "qíngkuàng",
        correctAnswer = "qingkuang",
        keyboardKeys = listOf("q", "i", "n", "g", "k", "u", "a", "e", "o", "b", "d", "s"),
        audioToSpeak = "情况"
    ),

    Exercise(
        id = "u105_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam keadaan normal, hasil ujian akan diumumkan secara resmi dalam waktu dua minggu.",
        targetHanzi = "在 一般 情况 下 ， 考试 成绩 将 于 两周 内 公布 。",
        targetPinyin = "Zài yìbān qíngkuàng xià , kǎoshì chéngjì jiāng yú liǎngzhōu nèi gōngbù .",
        wordChips = listOf("在:Zài", "一般:yìbān", "情况:qíngkuàng", "下:xià", "，:,", "考试:kǎoshì", "成绩:chéngjì", "将:jiāng", "于:yú", "两周:liǎngzhōu", "内:nèi", "公布:gōngbù", "。:."),
        correctAnswer = "在,一般,情况,下,，,考试,成绩,将,于,两周,内,公布,。",
        audioToSpeak = "在一般情况下，考试成绩将于两周内公布。"
    ),

    Exercise(
        id = "u105_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s2_p2_m10_1", "偶尔", "ǒu'ěr", "kadang kala"),
            MatchPairItem("u105_s2_p2_m10_2", "情况", "qíngkuàng", "keadaan nyata"),
            MatchPairItem("u105_s2_p2_m10_3", "策略", "cèlüè", "strategi"),
            MatchPairItem("u105_s2_p2_m10_4", "公布", "gōngbù", "mengumumkan")
        )
    )
)
