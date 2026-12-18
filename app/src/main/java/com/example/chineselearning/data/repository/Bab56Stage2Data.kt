package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage2Part1Exercises = listOf(
    Exercise(
        id = "u56_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父亲",
        targetPinyin = "fùqīn",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "父亲",
        pictureOptions = listOf(
            PictureOption("u56_s2_p1_opt1_1", "ayah", "", R.drawable.art_work_gentleman, true),
            PictureOption("u56_s2_p1_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u56_s2_p1_opt1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u56_s2_p1_opt1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u56_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayahku adalah seorang guru sejarah yang sabar.",
        targetHanzi = "我 的 父亲 是 一位 耐心 的 老师",
        targetPinyin = "Wǒ de fùqīn shì yíwèi nàixīn de lǎoshī",
        wordChips = listOf("我:Wǒ", "的:de", "父亲:fùqīn", "是:shì", "一位:yíwèi", "耐心:nàixīn", "的:de", "老师:lǎoshī"),
        correctAnswer = "我,的,父亲,是,一位,耐心,的,老师",
        audioToSpeak = "我的父亲是一位耐心的老师。"
    ),

    Exercise(
        id = "u56_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s2_p1_m3_1", "父亲", "fùqīn", "ayah"),
            MatchPairItem("u56_s2_p1_m3_2", "父子", "fùzǐ", "ayah dan putra"),
            MatchPairItem("u56_s2_p1_m3_3", "耐心", "nàixīn", "sabar"),
            MatchPairItem("u56_s2_p1_m3_4", "相似", "xiāngsì", "mirip")
        )
    ),

    Exercise(
        id = "u56_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayah",
        sentenceWithBlank = "父亲 (________)",
        targetHanzi = "父亲",
        targetPinyin = "fùqīn",
        correctAnswer = "fuqin",
        keyboardKeys = listOf("f", "u", "q", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "父亲"
    ),

    Exercise(
        id = "u56_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah dan anak laki-laki itu memiliki hobi yang sangat mirip.",
        targetHanzi = "这对 父子 的 爱好 非常 相似",
        targetPinyin = "Zhèduì fùzǐ de àihào fēicháng xiāngsì",
        wordChips = listOf("这对:Zhèduì", "父子:fùzǐ", "的:de", "爱好:àihào", "非常:fēicháng", "相似:xiāngsì"),
        correctAnswer = "这对,父子,的,爱好,非常,相似",
        illustrationRes = 0,
        audioToSpeak = "这对父子的爱好非常相似。"
    ),

    Exercise(
        id = "u56_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 家庭 幸福 父亲 每天 努力 工作",
        targetPinyin = "Wèile jiātíng xìngfú fùqīn měitiān nǔlì gōngzuò",
        targetTranslation = "Ayah bekerja keras setiap hari demi kebahagiaan keluarga.",
        correctAnswer = "Wèile jiātíng xìngfú fùqīn měitiān nǔlì gōngzuò\n为了 家庭 幸福 父亲 每天 努力 工作",
        options = listOf(
            "Wèile jiātíng xìngfú fùqīn měitiān nǔlì gōngzuò\n为了 家庭 幸福 父亲 每天 努力 工作",
            "Yīnwèi tiānqì hánlěng dàjiā juédìng liúzài jiālǐ\n因为 天气 寒冷 大家 决定 留在 家里",
            "Chúle xuéxí Hànyǔ tā hái xǐhuan liànxí gāngqín\n除了 学习 汉语 她 还 喜欢 练习 钢琴"
        ),
        audioToSpeak = "为了家庭幸福，父亲每天努力工作。"
    ),

    Exercise(
        id = "u56_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父子",
        targetPinyin = "fùzǐ",
        targetTranslation = "ayah dan putra",
        correctAnswer = "ayah dan putra",
        audioToSpeak = "父子",
        pictureOptions = listOf(
            PictureOption("u56_s2_p1_opt7_1", "ayah dan putra", "", R.drawable.art_child_boy, true),
            PictureOption("u56_s2_p1_opt7_2", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u56_s2_p1_opt7_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u56_s2_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u56_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayah dan anak laki-laki",
        sentenceWithBlank = "父子 (________)",
        targetHanzi = "父子",
        targetPinyin = "fùzǐ",
        correctAnswer = "fuzi",
        keyboardKeys = listOf("f", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "父子"
    ),

    Exercise(
        id = "u56_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah dan putranya bermain sepak bola bersama di lapangan.",
        targetHanzi = "父子 俩 一起 在 球场 踢 足球",
        targetPinyin = "Fùzǐ liǎ yìqǐ zài qiúchǎng tī zúqiú",
        wordChips = listOf("父子:Fùzǐ", "俩:liǎ", "一起:yìqǐ", "在:zài", "球场:qiúchǎng", "踢:tī", "足球:zúqiú"),
        correctAnswer = "父子,俩,一起,在,球场,踢,足球",
        audioToSpeak = "父子俩一起在球场踢足球。"
    ),

    Exercise(
        id = "u56_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s2_p1_m10_1", "父亲", "fùqīn", "ayah"),
            MatchPairItem("u56_s2_p1_m10_2", "父子", "fùzǐ", "ayah dan putra"),
            MatchPairItem("u56_s2_p1_m10_3", "家庭", "jiātíng", "keluarga"),
            MatchPairItem("u56_s2_p1_m10_4", "努力", "nǔlì", "giat berusaha")
        )
    )
)

val bab56Stage2Part2Exercises = listOf(
    Exercise(
        id = "u56_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感谢",
        targetPinyin = "gǎnxiè",
        targetTranslation = "berterima kasih",
        correctAnswer = "berterima kasih",
        audioToSpeak = "感谢",
        pictureOptions = listOf(
            PictureOption("u56_s2_p2_opt1_1", "berterima kasih", "", R.drawable.art_two_friends, true),
            PictureOption("u56_s2_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u56_s2_p2_opt1_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u56_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u56_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih banyak atas bantuan tulus Anda.",
        targetHanzi = "非常 感谢 您 的 真诚 帮助",
        targetPinyin = "Fēicháng gǎnxiè nín de zhēnchéng bāngzhù",
        wordChips = listOf("非常:Fēicháng", "感谢:gǎnxiè", "您:nín", "的:de", "真诚:zhēnchéng", "帮助:bāngzhù"),
        correctAnswer = "非常,感谢,您,的,真诚,帮助",
        audioToSpeak = "非常感谢您的真诚帮助。"
    ),

    Exercise(
        id = "u56_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s2_p2_m3_1", "感谢", "gǎnxiè", "berterima kasih"),
            MatchPairItem("u56_s2_p2_m3_2", "姑娘", "gūniang", "gadis"),
            MatchPairItem("u56_s2_p2_m3_3", "真诚", "zhēnchéng", "tulus ikhlas"),
            MatchPairItem("u56_s2_p2_m3_4", "善良", "shànliáng", "baik hati")
        )
    ),

    Exercise(
        id = "u56_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berterima kasih",
        sentenceWithBlank = "感谢 (________)",
        targetHanzi = "感谢",
        targetPinyin = "gǎnxiè",
        correctAnswer = "ganxie",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "感谢"
    ),

    Exercise(
        id = "u56_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gadis ini tidak hanya cerdas tetapi juga sangat baik hati.",
        targetHanzi = "这位 姑娘 不但 聪明 而且 很 善良",
        targetPinyin = "Zhèwèi gūniang búdàn cōngmíng érqiě hěn shànliáng",
        wordChips = listOf("这位:Zhèwèi", "姑娘:gūniang", "不但:búdàn", "聪明:cōngmíng", "而且:érqiě", "很:hěn", "善良:shànliáng"),
        correctAnswer = "这位,姑娘,不但,聪明,而且,很,善良",
        illustrationRes = 0,
        audioToSpeak = "这位姑娘不但聪明，而且很善良。"
    ),

    Exercise(
        id = "u56_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 都 十分 感谢 老师 的 耐心 指导",
        targetPinyin = "Wǒmen dōu shífēn gǎnxiè lǎoshī de nàixīn zhǐdǎo",
        targetTranslation = "Kami semua sangat berterima kasih atas bimbingan sabar sang guru.",
        correctAnswer = "Wǒmen dōu shífēn gǎnxiè lǎoshī de nàixīn zhǐdǎo\n我们 都 十分 感谢 老师 的 耐心 指导",
        options = listOf(
            "Wǒmen dōu shífēn gǎnxiè lǎoshī de nàixīn zhǐdǎo\n我们 都 十分 感谢 老师 的 耐心 指导",
            "Tāmen zuótiān xiàwǔ cānguān le lìshǐ bówù guǎn\n他们 昨天 下午 参观 了 历史 博物 馆",
            "Jīnnián dōngtiān běifāng xià le yìchǎng hěndà de xuě\n今年 冬天 北方 下 了 一场 很大 的 雪"
        ),
        audioToSpeak = "我们都十分感谢老师的耐心指导。"
    ),

    Exercise(
        id = "u56_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姑娘",
        targetPinyin = "gūniang",
        targetTranslation = "gadis",
        correctAnswer = "gadis",
        audioToSpeak = "姑娘",
        pictureOptions = listOf(
            PictureOption("u56_s2_p2_opt7_1", "gadis", "", R.drawable.art_child_girl, true),
            PictureOption("u56_s2_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u56_s2_p2_opt7_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u56_s2_p2_opt7_4", "tiket", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u56_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gadis",
        sentenceWithBlank = "姑娘 (________)",
        targetHanzi = "姑娘",
        targetPinyin = "gūniang",
        correctAnswer = "guniang",
        keyboardKeys = listOf("g", "u", "n", "i", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "姑娘"
    ),

    Exercise(
        id = "u56_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gadis itu sedang melukis bunga di taman.",
        targetHanzi = "那位 姑娘 正在 花园 里 画 花",
        targetPinyin = "Nàwèi gūniang zhèngzài huāyuán lǐ huà huā",
        wordChips = listOf("那位:Nàwèi", "姑娘:gūniang", "正在:zhèngzài", "花园:huāyuán", "里:lǐ", "画:huà", "花:huā"),
        correctAnswer = "那位,姑娘,正在,花园,里,画,花",
        audioToSpeak = "那位姑娘正在花园里画花。"
    ),

    Exercise(
        id = "u56_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s2_p2_m10_1", "父亲", "fùqīn", "ayah"),
            MatchPairItem("u56_s2_p2_m10_2", "父子", "fùzǐ", "ayah dan putra"),
            MatchPairItem("u56_s2_p2_m10_3", "感谢", "gǎnxiè", "berterima kasih"),
            MatchPairItem("u56_s2_p2_m10_4", "姑娘", "gūniang", "gadis")
        )
    )
)
