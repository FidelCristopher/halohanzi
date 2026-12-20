package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab105Stage5Part1Exercises = listOf(
    Exercise(
        id = "u105_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "与",
        targetPinyin = "yǔ",
        targetTranslation = "dengan / dan",
        correctAnswer = "dengan / dan",
        audioToSpeak = "与",
        pictureOptions = listOf(
            PictureOption("u105_s5_p1_opt1_1", "dengan / dan", "", R.drawable.art_two_friends, true),
            PictureOption("u105_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u105_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u105_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u105_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perpaduan teknologi dan pendidikan telah membawa banyak peluang belajar baru.",
        targetHanzi = "科技 与 教育 的 结合 带来 了 许多 新 机会 。",
        targetPinyin = "Kējì yǔ jiàoyù de jiéhé dàilái le xǔduō xīn jīhuì .",
        wordChips = listOf("科技:Kējì", "与:yǔ", "教育:jiàoyù", "的:de", "结合:jiéhé", "带来:dàilái", "了:le", "许多:xǔduō", "新:xīn", "机会:jīhuì", "。:."),
        correctAnswer = "科技,与,教育,的,结合,带来,了,许多,新,机会,。",
        audioToSpeak = "科技与教育的结合带来了许多新机会。"
    ),

    Exercise(
        id = "u105_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s5_p1_m3_1", "与", "yǔ", "dengan / dan"),
            MatchPairItem("u105_s5_p1_m3_2", "整", "zhěng", "utuh / seluruh"),
            MatchPairItem("u105_s5_p1_m3_3", "整体", "zhěngtǐ", "keseluruhan"),
            MatchPairItem("u105_s5_p1_m3_4", "结合", "jiéhé", "perpaduan")
        )
    ),

    Exercise(
        id = "u105_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dengan / dan",
        sentenceWithBlank = "与 (________)",
        targetHanzi = "与",
        targetPinyin = "yǔ",
        correctAnswer = "yu",
        keyboardKeys = listOf("y", "u", "z", "h", "e", "n", "g", "a", "i", "o", "j", "s"),
        audioToSpeak = "与"
    ),

    Exercise(
        id = "u105_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dilihat secara keseluruhan, kemajuan bahasa Mandarinmu sungguh sangat jelas.",
        targetHanzi = "从 整体 来 看 ， 你 的 汉语 进步 很 明显 。",
        targetPinyin = "Cóng zhěngtǐ lái kàn , nǐ de Hànyǔ jìnbù hěn míngxiǎn .",
        wordChips = listOf("从:Cóng", "整体:zhěngtǐ", "来:lái", "看:kàn", "，:,", "你:nǐ", "的:de", "汉语:Hànyǔ", "进步:jìnbù", "很:hěn", "明显:míngxiǎn", "。:."),
        correctAnswer = "从,整体,来,看,，,你,的,汉语,进步,很,明显,。",
        illustrationRes = 0,
        audioToSpeak = "从整体来看，你的汉语进步很明显。"
    ),

    Exercise(
        id = "u105_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 已经 顺利 完成 了 整个 HSK4 课程 ！",
        targetPinyin = "Nǐ yǐjīng shùnlì wánchéng le zhěnggè HSK4 kèchéng !",
        targetTranslation = "Kamu telah berhasil menyelesaikan seluruh kursus HSK 4 dengan lancar!",
        correctAnswer = "Nǐ yǐjīng shùnlì wánchéng le zhěnggè HSK4 kèchéng !\n你 已经 顺利 完成 了 整个 HSK4 课程 ！",
        options = listOf(
            "Nǐ yǐjīng shùnlì wánchéng le zhěnggè HSK4 kèchéng !\n你 已经 顺利 完成 了 整个 HSK4 课程 ！",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "你已经顺利完成了整个HSK4课程！"
    ),

    Exercise(
        id = "u105_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整",
        targetPinyin = "zhěng",
        targetTranslation = "utuh / genap / seluruh",
        correctAnswer = "utuh / genap / seluruh",
        audioToSpeak = "整",
        pictureOptions = listOf(
            PictureOption("u105_s5_p1_opt7_1", "utuh / genap / seluruh", "", R.drawable.art_time_clock, true),
            PictureOption("u105_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u105_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u105_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u105_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utuh / genap / seluruh",
        sentenceWithBlank = "整 (________)",
        targetHanzi = "整",
        targetPinyin = "zhěng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "y", "j", "s"),
        audioToSpeak = "整"
    ),

    Exercise(
        id = "u105_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menghabiskan waktu satu hari penuh untuk menyelesaikan laporan penelitian.",
        targetHanzi = "他 花 了 整 一 天 时间 完成 报告 。",
        targetPinyin = "Tā huā le zhěng yì tiān shíjiān wánchéng bàogào .",
        wordChips = listOf("他:Tā", "花:huā", "了:le", "整:zhěng", "一:yì", "天:tiān", "时间:shíjiān", "完成:wánchéng", "报告:bàogào", "。:."),
        correctAnswer = "他,花,了,整,一,天,时间,完成,报告,。",
        audioToSpeak = "他花了整一天时间完成报告。"
    ),

    Exercise(
        id = "u105_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "语言 学习 与 文化 理解 密不可分 。",
        targetPinyin = "Yǔyán xuéxí yǔ wénhuà lǐjiě mìbùkěfēn .",
        targetTranslation = "Pembelajaran bahasa dan pemahaman budaya tidak dapat dipisahkan.",
        correctAnswer = "Yǔyán xuéxí yǔ wénhuà lǐjiě mìbùkěfēn .\n语言 学习 与 文化 理解 密不可分 。",
        options = listOf(
            "Yǔyán xuéxí yǔ wénhuà lǐjiě mìbùkěfēn .\n语言 学习 与 文化 理解 密不可分 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "语言学习与文化理解密不可分。"
    )
)

val bab105Stage5Part2Exercises = listOf(
    Exercise(
        id = "u105_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总结",
        targetPinyin = "zǒngjié",
        targetTranslation = "menyimpulkan / ringkasan",
        correctAnswer = "menyimpulkan / ringkasan",
        audioToSpeak = "总结",
        pictureOptions = listOf(
            PictureOption("u105_s5_p2_opt1_1", "menyimpulkan / ringkasan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u105_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u105_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u105_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u105_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita menyimpulkan pengalaman belajar dari seluruh seratus lima bab ini.",
        targetHanzi = "我们 来 总结 全部 课程 的 学习 经验 。",
        targetPinyin = "Wǒmen lái zǒngjié quánbù kèchéng de xuéxí jīngyàn .",
        wordChips = listOf("我们:Wǒmen", "来:lái", "总结:zǒngjié", "全部:quánbù", "课程:kèchéng", "的:de", "学习:xuéxí", "经验:jīngyàn", "。:."),
        correctAnswer = "我们,来,总结,全部,课程,的,学习,经验,。",
        audioToSpeak = "我们来总结全部课程的学习经验。"
    ),

    Exercise(
        id = "u105_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u105_s5_p2_m3_1", "总结", "zǒngjié", "menyimpulkan"),
            MatchPairItem("u105_s5_p2_m3_2", "作用", "zuòyòng", "peran / fungsi"),
            MatchPairItem("u105_s5_p2_m3_3", "与", "yǔ", "dengan / dan"),
            MatchPairItem("u105_s5_p2_m3_4", "整", "zhěng", "utuh / seluruh")
        )
    ),

    Exercise(
        id = "u105_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpulkan / ringkasan",
        sentenceWithBlank = "总结 (________)",
        targetHanzi = "总结",
        targetPinyin = "zǒngjié",
        correctAnswer = "zongjie",
        keyboardKeys = listOf("z", "o", "n", "g", "j", "i", "e", "u", "y", "a", "h", "s"),
        audioToSpeak = "总结"
    ),

    Exercise(
        id = "u105_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca banyak bacaan memiliki peran penting bagi kemajuan kemampuan bahasa.",
        targetHanzi = "大量 阅读 对 语言 进步 起 重要 作用 。",
        targetPinyin = "Dàliàng yuèdú duì yǔyán jìnbù qǐ zhòngyào zuòyòng .",
        wordChips = listOf("大量:Dàliàng", "阅读:yuèdú", "对:duì", "语言:yǔyán", "进步:jìnbù", "起:qǐ", "重要:zhòngyào", "作用:zuòyòng", "。:."),
        correctAnswer = "大量,阅读,对,语言,进步,起,重要,作用,。",
        illustrationRes = 0,
        audioToSpeak = "大量阅读对语言进步起重要作用。"
    ),

    Exercise(
        id = "u105_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总而言之 ， 每天 坚持 练习 与 及时 总结 都 很 关键 。",
        targetPinyin = "Zǒng'éryánzhī , měitiān jiānchí liànxí yǔ jíshí zǒngjié dōu hěn guānjiàn .",
        targetTranslation = "Singkatnya, ketekunan berlatih setiap hari dan penyimpulan tepat waktu sama-sama krusial.",
        correctAnswer = "Zǒng'éryánzhī , měitiān jiānchí liànxí yǔ jíshí zǒngjié dōu hěn guānjiàn .\n总而言之 ， 每天 坚持 练习 与 及时 总结 都 很 关键 。",
        options = listOf(
            "Zǒng'éryánzhī , měitiān jiānchí liànxí yǔ jíshí zǒngjié dōu hěn guānjiàn .\n总而言之 ， 每天 坚持 练习 与 及时 总结 都 很 关键 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "总而言之，每天坚持练习与及时总结都很关键。"
    ),

    Exercise(
        id = "u105_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作用",
        targetPinyin = "zuòyòng",
        targetTranslation = "peran / fungsi",
        correctAnswer = "peran / fungsi",
        audioToSpeak = "作用",
        pictureOptions = listOf(
            PictureOption("u105_s5_p2_opt7_1", "peran / fungsi", "", R.drawable.art_eval_trophy, true),
            PictureOption("u105_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u105_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u105_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u105_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peran / fungsi",
        sentenceWithBlank = "作用 (________)",
        targetHanzi = "作用",
        targetPinyin = "zuòyòng",
        correctAnswer = "zuoyong",
        keyboardKeys = listOf("z", "u", "o", "y", "n", "g", "a", "e", "i", "j", "h", "s"),
        audioToSpeak = "作用"
    ),

    Exercise(
        id = "u105_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa memainkan peran penting dalam pertukaran budaya antarbangsa.",
        targetHanzi = "语言 在 文化 交流 中 发挥 着 重要 作用 。",
        targetPinyin = "Yǔyán zài wénhuà jiāoliú zhōng fāhuī zhe zhòngyào zuòyòng .",
        wordChips = listOf("语言:Yǔyán", "在:zài", "文化:wénhuà", "交流:jiāoliú", "中:zhōng", "发挥:fāhuī", "着:zhe", "重要:zhòngyào", "作用:zuòyòng", "。:."),
        correctAnswer = "语言,在,文化,交流,中,发挥,着,重要,作用,。",
        audioToSpeak = "语言在文化交流中发挥着重要作用。"
    ),

    Exercise(
        id = "u105_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "综上所述 ， 你 已经 具备 了 迈向 HSK5 的 扎实 基础 ！",
        targetPinyin = "Zōngshàngsuǒshù , nǐ yǐjīng jùbèi le màixiàng HSK5 de zhāshi jīchǔ !",
        targetTranslation = "Berdasarkan uraian di atas, kamu telah memiliki fondasi kokoh untuk melangkah ke HSK 5!",
        correctAnswer = "Zōngshàngsuǒshù , nǐ yǐjīng jùbèi le màixiàng HSK5 de zhāshi jīchǔ !\n综上所述 ， 你 已经 具备 了 迈向 HSK5 的 扎实 基础 ！",
        options = listOf(
            "Zōngshàngsuǒshù , nǐ yǐjīng jùbèi le màixiàng HSK5 de zhāshi jīchǔ !\n综上所述 ， 你 已经 具备 了 迈向 HSK5 的 扎实 基础 ！",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "综上所述，你已经具备了迈向HSK5的扎实基础！"
    )
)
