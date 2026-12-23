package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage2Part1Exercises = listOf(
    Exercise(
        id = "u151_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记忆",
        targetPinyin = "jìyì",
        targetTranslation = "ingatan / mengingat",
        correctAnswer = "ingatan / mengingat",
        audioToSpeak = "记忆",
        pictureOptions = listOf(
            PictureOption("u151_s2_p1_opt1_1", "ingatan / mengingat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u151_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u151_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengulang pelajaran secara berkala dapat memperkuat daya ingat jangka panjang.",
        targetHanzi = "定期 复习 能够 有效 增强 记忆 力 。",
        targetPinyin = "Dìngqī fùxí nénggòu yǒuxiào zēngqiáng jìyì lì .",
        wordChips = listOf("定期:Dìngqī", "复习:fùxí", "能够:nénggòu", "有效:yǒuxiào", "增强:zēngqiáng", "记忆:jìyì", "力:lì", "。:."),
        correctAnswer = "定期,复习,能够,有效,增强,记忆,力,。",
        audioToSpeak = "定期复习能够有效增强记忆力。"
    ),

    Exercise(
        id = "u151_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s2_p1_m3_1", "记忆", "jìyì", "ingatan / mengingat"),
            MatchPairItem("u151_s2_p1_m3_2", "记载", "jìzǎi", "mencatat sejarah"),
            MatchPairItem("u151_s2_p1_m3_3", "领", "lǐng", "memimpin / kerah"),
            MatchPairItem("u151_s2_p1_m3_4", "领取", "lǐngqǔ", "mengambil / menerima")
        )
    ),

    Exercise(
        id = "u151_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ingatan / mengingat",
        sentenceWithBlank = "记忆 (________)",
        targetHanzi = "记忆",
        targetPinyin = "jìyì",
        correctAnswer = "jiyi",
        keyboardKeys = listOf("j", "i", "y", "z", "a", "l", "n", "g", "q", "u", "e", "o"),
        audioToSpeak = "记忆"
    ),

    Exercise(
        id = "u151_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kitab sejarah kuno mencatat dengan rinci jalur perdagangan sutra zaman dahulu.",
        targetHanzi = "历史 典籍 详细 记载 了 丝绸之路 的 故事 。",
        targetPinyin = "Lìshǐ diǎnjí xiángxì jìzǎi le Sīchóuzhīlù de gùshi .",
        wordChips = listOf("历史:Lìshǐ", "典籍:diǎnjí", "详细:xiángxì", "记载:jìzǎi", "了:le", "丝绸之路:Sīchóuzhīlù", "的:de", "故事:gùshi", "。:."),
        correctAnswer = "历史,典籍,详细,记载,了,丝绸之路,的,故事,。",
        illustrationRes = 0,
        audioToSpeak = "历史典籍详细记载了丝绸之路的故事。"
    ),

    Exercise(
        id = "u151_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "童年 在 乡下 观察 星空 的 记忆 至今 仍 很 清晰 。",
        targetPinyin = "Tóngnián zài xiāngxià guānchá xīngkōng de jìyì zhìjīn réng hěn qīngxī .",
        targetTranslation = "Ingatan masa kecil mengamati langit berbintang di desa masih sangat jelas hingga kini.",
        correctAnswer = "Tóngnián zài xiāngxià guānchá xīngkōng de jìyì zhìjīn réng hěn qīngxī .\n童年 在 乡下 观察 星空 的 记忆 至今 仍 很 清晰 。",
        options = listOf(
            "Tóngnián zài xiāngxià guānchá xīngkōng de jìyì zhìjīn réng hěn qīngxī .\n童年 在 乡下 观察 星空 的 记忆 至今 仍 很 清晰 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "童年在乡下观察星空的记忆至今仍很清晰。"
    ),

    Exercise(
        id = "u151_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记载",
        targetPinyin = "jìzǎi",
        targetTranslation = "mencatat sejarah / catatan",
        correctAnswer = "mencatat sejarah / catatan",
        audioToSpeak = "记载",
        pictureOptions = listOf(
            PictureOption("u151_s2_p1_opt7_1", "mencatat sejarah / catatan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u151_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u151_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencatat sejarah / catatan",
        sentenceWithBlank = "记载 (________)",
        targetHanzi = "记载",
        targetPinyin = "jìzǎi",
        correctAnswer = "jizai",
        keyboardKeys = listOf("j", "i", "z", "a", "y", "l", "n", "g", "q", "u", "e", "o"),
        audioToSpeak = "记载"
    ),

    Exercise(
        id = "u151_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam catatan kuno tertulis bagaimana penduduk membangun jembatan batu ini.",
        targetHanzi = "古书 中 记载 了 石桥 的 建造 过程 。",
        targetPinyin = "Gǔshū zhōng jìzǎi le shíqiáo de jiànzào guòchéng .",
        wordChips = listOf("古书:Gǔshū", "中:zhōng", "记载:jìzǎi", "了:le", "石桥:shíqiáo", "的:de", "建造:jiànzào", "过程:guòchéng", "。:."),
        correctAnswer = "古书,中,记载,了,石桥,的,建造,过程,。",
        audioToSpeak = "古书中记载了石桥的建造过程。"
    ),

    Exercise(
        id = "u151_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "文字 记载 让 人类 宝贵 的 智慧 得以 代代 相传 。",
        targetPinyin = "Wénzì jìzǎi ràng rénlèi bǎoguì de zhìhuì déyǐ dàidài xiāngchuán .",
        targetTranslation = "Catatan tertulis memungkinkan kebijaksanaan berharga umat manusia diwariskan turun-temurun.",
        correctAnswer = "Wénzì jìzǎi ràng rénlèi bǎoguì de zhìhuì déyǐ dàidài xiāngchuán .\n文字 记载 让 人类 宝贵 的 智慧 得以 代代 相传 。",
        options = listOf(
            "Wénzì jìzǎi ràng rénlèi bǎoguì de zhìhuì déyǐ dàidài xiāngchuán .\n文字 记载 让 人类 宝贵 的 智慧 得以 代代 相传 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "文字记载让人类宝贵的智慧得以代代相传。"
    )
)

val bab151Stage2Part2Exercises = listOf(
    Exercise(
        id = "u151_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领",
        targetPinyin = "lǐng",
        targetTranslation = "memimpin / kerah",
        correctAnswer = "memimpin / kerah",
        audioToSpeak = "领",
        pictureOptions = listOf(
            PictureOption("u151_s2_p2_opt1_1", "memimpin / kerah", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u151_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u151_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandu wisata memimpin rombongan mahasiswa berkeliling museum sains.",
        targetHanzi = "导游 领 着 学生 们 参观 科技 馆 。",
        targetPinyin = "Dǎoyóu lǐng zhe xuésheng men cānguān kējì guǎn .",
        wordChips = listOf("导游:Dǎoyóu", "领:lǐng", "着:zhe", "学生:xuésheng", "们:men", "参观:cānguān", "科技:kējì", "馆:guǎn", "。:."),
        correctAnswer = "导游,领,着,学生,们,参观,科技,馆,。",
        audioToSpeak = "导游领着学生们参观科技馆。"
    ),

    Exercise(
        id = "u151_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s2_p2_m3_1", "领", "lǐng", "memimpin / kerah"),
            MatchPairItem("u151_s2_p2_m3_2", "领取", "lǐngqǔ", "mengambil / menerima"),
            MatchPairItem("u151_s2_p2_m3_3", "记忆", "jìyì", "ingatan"),
            MatchPairItem("u151_s2_p2_m3_4", "记载", "jìzǎi", "mencatat sejarah")
        )
    ),

    Exercise(
        id = "u151_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin / kerah",
        sentenceWithBlank = "领 (________)",
        targetHanzi = "领",
        targetPinyin = "lǐng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "q", "u", "j", "y", "z", "a", "e", "o"),
        audioToSpeak = "领"
    ),

    Exercise(
        id = "u151_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mahasiswa baru dapat mengambil buku teks di lantai satu gedung akademik besok.",
        targetHanzi = "新生 明天 可以 去 一楼 领取 教材 。",
        targetPinyin = "Xīnshēng míngtiān kěyǐ qù yīlóu lǐngqǔ jiàocái .",
        wordChips = listOf("新生:Xīnshēng", "明天:míngtiān", "可以:kěyǐ", "去:qù", "一楼:yīlóu", "领取:lǐngqǔ", "教材:jiàocái", "。:."),
        correctAnswer = "新生,明天,可以,去,一楼,领取,教材,。",
        illustrationRes = 0,
        audioToSpeak = "新生明天可以去一楼领取教材。"
    ),

    Exercise(
        id = "u151_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 凭 报名 编号 到 窗口 领取 参赛 证件 。",
        targetPinyin = "Qǐng píng bàomíng biānhào dào chuāngkǒu lǐngqǔ cānsài zhèngjiàn .",
        targetTranslation = "Silakan tunjukkan nomor pendaftaran ke loket untuk mengambil kartu peserta lomba.",
        correctAnswer = "Qǐng píng bàomíng biānhào dào chuāngkǒu lǐngqǔ cānsài zhèngjiàn .\n请 凭 报名 编号 到 窗口 领取 参赛 证件 。",
        options = listOf(
            "Qǐng píng bàomíng biānhào dào chuāngkǒu lǐngqǔ cānsài zhèngjiàn .\n请 凭 报名 编号 到 窗口 领取 参赛 证件 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "请凭报名编号到窗口领取参赛证件。"
    ),

    Exercise(
        id = "u151_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领取",
        targetPinyin = "lǐngqǔ",
        targetTranslation = "mengambil / menerima",
        correctAnswer = "mengambil / menerima",
        audioToSpeak = "领取",
        pictureOptions = listOf(
            PictureOption("u151_s2_p2_opt7_1", "mengambil / menerima", "", R.drawable.art_etq_gift, true),
            PictureOption("u151_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u151_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u151_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u151_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil / menerima",
        sentenceWithBlank = "领取 (________)",
        targetHanzi = "领取",
        targetPinyin = "lǐngqǔ",
        correctAnswer = "lingqu",
        keyboardKeys = listOf("l", "i", "n", "g", "q", "u", "j", "y", "z", "a", "e", "o"),
        audioToSpeak = "领取"
    ),

    Exercise(
        id = "u151_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Peserta yang lulus ujian dapat menerima sertifikat kelulusan minggu depan.",
        targetHanzi = "通过 考试 的 学员 下周 领取 证书 。",
        targetPinyin = "Tōngguò kǎoshì de xuéyuán xiàzhōu lǐngqǔ zhèngshū .",
        wordChips = listOf("通过:Tōngguò", "考试:kǎoshì", "的:de", "学员:xuéyuán", "下周:xiàzhōu", "领取:lǐngqǔ", "证书:zhèngshū", "。:."),
        correctAnswer = "通过,考试,的,学员,下周,领取,证书,。",
        audioToSpeak = "通过考试的学员下周领取证书。"
    ),

    Exercise(
        id = "u151_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下 飞机 后 ， 旅客 按 指示牌 去 行李 处 领取 托运 箱 。",
        targetPinyin = "Xià fēijī hòu , lǚkè àn zhǐshìpái qù xíngli chù lǐngqǔ tuōyùn xiāng .",
        targetTranslation = "Setelah turun pesawat, penumpang mengikuti petunjuk ke area bagasi untuk mengambil koper.",
        correctAnswer = "Xià fēijī hòu , lǚkè àn zhǐshìpái qù xíngli chù lǐngqǔ tuōyùn xiāng .\n下 飞机 后 ， 旅客 按 指示牌 去 行李 处 领取 托运 箱 。",
        options = listOf(
            "Xià fēijī hòu , lǚkè àn zhǐshìpái qù xíngli chù lǐngqǔ tuōyùn xiāng .\n下 飞机 后 ， 旅客 按 指示牌 去 行李 处 领取 托运 箱 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "下飞机后，旅客按指示牌去行李处领取托运箱。"
    )
)
