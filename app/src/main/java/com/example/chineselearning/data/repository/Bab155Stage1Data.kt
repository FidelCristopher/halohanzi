package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage1Part1Exercises = listOf(
    Exercise(
        id = "u155_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝",
        targetPinyin = "bǎo",
        targetTranslation = "harta berharga / pusaka",
        correctAnswer = "harta berharga / pusaka",
        audioToSpeak = "宝",
        pictureOptions = listOf(
            PictureOption("u155_s1_p1_opt1_1", "harta berharga / pusaka", "", R.drawable.art_etq_gift, true),
            PictureOption("u155_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u155_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u155_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本领",
        targetPinyin = "běnlǐng",
        targetTranslation = "keterampilan / kemampuan",
        correctAnswer = "keterampilan / kemampuan",
        audioToSpeak = "本领",
        pictureOptions = listOf(
            PictureOption("u155_s1_p1_opt2_1", "keterampilan / kemampuan", "", R.drawable.art_edu_study, true),
            PictureOption("u155_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u155_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u155_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u155_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s1_p1_m3_1", "宝", "bǎo", "harta berharga / pusaka"),
            MatchPairItem("u155_s1_p1_m3_2", "本领", "běnlǐng", "keterampilan / kemampuan"),
            MatchPairItem("u155_s1_p1_m3_3", "玻璃", "bōli", "kaca"),
            MatchPairItem("u155_s1_p1_m3_4", "曾经", "céngjīng", "pernah")
        )
    ),

    Exercise(
        id = "u155_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harta berharga / pusaka",
        sentenceWithBlank = "宝 (________)",
        targetHanzi = "宝",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "n", "l", "i", "g", "c", "j", "s", "h"),
        audioToSpeak = "宝"
    ),

    Exercise(
        id = "u155_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keterampilan / kemampuan",
        sentenceWithBlank = "本领 (________)",
        targetHanzi = "本领",
        targetPinyin = "běnlǐng",
        correctAnswer = "benling",
        keyboardKeys = listOf("b", "e", "n", "l", "i", "g", "a", "o", "c", "j", "s", "h"),
        audioToSpeak = "本领"
    ),

    Exercise(
        id = "u155_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "丰富 的 实践 经验 是 人生 最 宝贵 的 财 宝 。",
        targetPinyin = "Fēngfù de shíjiàn jīngyàn shì rénshēng zuì bǎoguì de cái bǎo .",
        targetTranslation = "Pengalaman praktik yang kaya adalah harta paling berharga dalam hidup.",
        correctAnswer = "Fēngfù de shíjiàn jīngyàn shì rénshēng zuì bǎoguì de cái bǎo .\n丰富 的 实践 经验 是 人生 最 宝贵 的 财 宝 。",
        options = listOf(
            "Fēngfù de shíjiàn jīngyàn shì rénshēng zuì bǎoguì de cái bǎo .\n丰富 的 实践 经验 是 人生 最 宝贵 的 财 宝 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "丰富的实践经验是人生最宝贵的财宝。"
    ),

    Exercise(
        id = "u155_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只有 勤奋 刻苦 ， 才 能 练 就 过硬 的 本领 。",
        targetPinyin = "Zhǐyǒu qínfèn kèkǔ , cái néng liàn jiù guòyìng de běnlǐng .",
        targetTranslation = "Hanya dengan rajin dan tekun, seseorang bisa melatih keterampilan yang tangguh.",
        correctAnswer = "Zhǐyǒu qínfèn kèkǔ , cái néng liàn jiù guòyìng de běnlǐng .\n只有 勤奋 刻苦 ， 才 能 练 就 过硬 的 本领 。",
        options = listOf(
            "Zhǐyǒu qínfèn kèkǔ , cái néng liàn jiù guòyìng de běnlǐng .\n只有 勤奋 刻苦 ， 才 能 练 就 过硬 的 本领 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "只有勤奋刻苦，才能练就过硬的本领。"
    ),

    Exercise(
        id = "u155_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Generasi muda harus giat belajar agar memiliki kemampuan nyata.",
        targetHanzi = "年轻人 要 努力 学习 真 本领 。",
        targetPinyin = "Niánqīngrén yào nǔlì xuéxí zhēn běnlǐng .",
        wordChips = listOf("年轻人:Niánqīngrén", "要:yào", "努力:nǔlì", "学习:xuéxí", "真:zhēn", "本领:běnlǐng", "。:."),
        correctAnswer = "年轻人,要,努力,学习,真,本领,。",
        illustrationRes = 0,
        audioToSpeak = "年轻人要努力学习真本领。"
    ),

    Exercise(
        id = "u155_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Museum ini menyimpan sebuah pusaka kuno yang sangat berharga.",
        targetHanzi = "博物馆 里 珍藏 着 一 件 古代 国 宝 。",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe yí jiàn gǔdài guó bǎo .",
        wordChips = listOf("博物馆:Bówùguǎn", "里:lǐ", "珍藏:zhēncáng", "着:zhe", "一:yí", "件:jiàn", "古代:gǔdài", "国:guó", "宝:bǎo", "。:."),
        correctAnswer = "博物馆,里,珍藏,着,一,件,古代,国,宝,。",
        audioToSpeak = "博物馆里珍藏着一件古代国宝。"
    ),

    Exercise(
        id = "u155_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia memiliki keterampilan luar biasa dalam menyelesaikan persoalan rumit.",
        targetHanzi = "他 有 解决 复杂 问题 的 本领 。",
        targetPinyin = "Tā yǒu jiějué fùzá wèntí de běnlǐng .",
        wordChips = listOf("他:Tā", "有:yǒu", "解决:jiějué", "复杂:fùzá", "问题:wèntí", "的:de", "本领:běnlǐng", "。:."),
        correctAnswer = "他,有,解决,复杂,问题,的,本领,。",
        audioToSpeak = "他有解决复杂问题的本领。"
    )
)

val bab155Stage1Part2Exercises = listOf(
    Exercise(
        id = "u155_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玻璃",
        targetPinyin = "bōli",
        targetTranslation = "kaca",
        correctAnswer = "kaca",
        audioToSpeak = "玻璃",
        pictureOptions = listOf(
            PictureOption("u155_s1_p2_opt1_1", "kaca", "", R.drawable.art_food_cup, true),
            PictureOption("u155_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u155_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u155_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u155_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曾经",
        targetPinyin = "céngjīng",
        targetTranslation = "pernah",
        correctAnswer = "pernah",
        audioToSpeak = "曾经",
        pictureOptions = listOf(
            PictureOption("u155_s1_p2_opt2_1", "pernah", "", R.drawable.art_calendar_clock, true),
            PictureOption("u155_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u155_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u155_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u155_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s1_p2_m3_1", "玻璃", "bōli", "kaca"),
            MatchPairItem("u155_s1_p2_m3_2", "曾经", "céngjīng", "pernah"),
            MatchPairItem("u155_s1_p2_m3_3", "宝", "bǎo", "harta berharga / pusaka"),
            MatchPairItem("u155_s1_p2_m3_4", "本领", "běnlǐng", "keterampilan / kemampuan")
        )
    ),

    Exercise(
        id = "u155_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaca",
        sentenceWithBlank = "玻璃 (________)",
        targetHanzi = "玻璃",
        targetPinyin = "bōli",
        correctAnswer = "boli",
        keyboardKeys = listOf("b", "o", "l", "i", "c", "e", "n", "g", "j", "a", "s", "h"),
        audioToSpeak = "玻璃"
    ),

    Exercise(
        id = "u155_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pernah",
        sentenceWithBlank = "曾经 (________)",
        targetHanzi = "曾经",
        targetPinyin = "céngjīng",
        correctAnswer = "cengjing",
        keyboardKeys = listOf("c", "e", "n", "g", "j", "i", "b", "o", "l", "a", "s", "h"),
        audioToSpeak = "曾经"
    ),

    Exercise(
        id = "u155_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳光 透过 明亮 的 玻璃 窗 照 进 了 教室 。",
        targetPinyin = "Yángguāng tòuguò míngliàng de bōli chuāng zhào jìn le jiàoshì .",
        targetTranslation = "Cahaya matahari menembus jendela kaca yang bening masuk ke ruang kelas.",
        correctAnswer = "Yángguāng tòuguò míngliàng de bōli chuāng zhào jìn le jiàoshì .\n阳光 透过 明亮 的 玻璃 窗 照 进 了 教室 。",
        options = listOf(
            "Yángguāng tòuguò míngliàng de bōli chuāng zhào jìn le jiàoshì .\n阳光 透过 明亮 的 玻璃 窗 照 进 了 教室 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "阳光透过明亮的玻璃窗照进了教室。"
    ),

    Exercise(
        id = "u155_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 曾经 在 这 所 大学 担任 过 汉语 教授 。",
        targetPinyin = "Tā céngjīng zài zhè suǒ dàxué dānrèn guo Hànyǔ jiàoshòu .",
        targetTranslation = "Ia pernah menjabat sebagai profesor bahasa Mandarin di universitas ini.",
        correctAnswer = "Tā céngjīng zài zhè suǒ dàxué dānrèn guo Hànyǔ jiàoshòu .\n她 曾经 在 这 所 大学 担任 过 汉语 教授 。",
        options = listOf(
            "Tā céngjīng zài zhè suǒ dàxué dānrèn guo Hànyǔ jiàoshòu .\n她 曾经 在 这 所 大学 担任 过 汉语 教授 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "她曾经在这所大学担任过汉语教授。"
    ),

    Exercise(
        id = "u155_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kegagalan yang pernah kita alami justru mengajarkan pelajaran paling berharga.",
        targetHanzi = "曾经 的 失败 教会 了 我们 宝贵 经验 。",
        targetPinyin = "Céngjīng de shībài jiāohuì le wǒmen bǎoguì jīngyàn .",
        wordChips = listOf("曾经:Céngjīng", "的:de", "失败:shībài", "教会:jiāohuì", "了:le", "我们:wǒmen", "宝贵:bǎoguì", "经验:jīngyàn", "。:."),
        correctAnswer = "曾经,的,失败,教会,了,我们,宝贵,经验,。",
        illustrationRes = 0,
        audioToSpeak = "曾经的失败教会了我们宝贵经验。"
    ),

    Exercise(
        id = "u155_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati saat memegang gelas kaca agar tidak jatuh dan pecah.",
        targetHanzi = "拿 玻璃 杯 时 请 小心 别 摔 碎 。",
        targetPinyin = "Ná bōli bēi shí qǐng xiǎoxīn bié shuāi suì .",
        wordChips = listOf("拿:Ná", "玻璃:bōli", "杯:bēi", "时:shí", "请:qǐng", "小心:xiǎoxīn", "别:bié", "摔:shuāi", "碎:suì", "。:."),
        correctAnswer = "拿,玻璃,杯,时,请,小心,别,摔,碎,。",
        audioToSpeak = "拿玻璃杯时请小心别摔碎。"
    ),

    Exercise(
        id = "u155_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya pernah tinggal di kota pesisir itu selama tiga tahun.",
        targetHanzi = "我 曾经 在 那 座 海滨 城市 生活 过 三 年 。",
        targetPinyin = "Wǒ céngjīng zài nà zuò hǎibīn chéngshì shēnghuó guo sān nián .",
        wordChips = listOf("我:Wǒ", "曾经:céngjīng", "在:zài", "那:nà", "座:zuò", "海滨:hǎibīn", "城市:chéngshì", "生活:shēnghuó", "过:guo", "三:sān", "年:nián", "。:."),
        correctAnswer = "我,曾经,在,那,座,海滨,城市,生活,过,三,年,。",
        audioToSpeak = "我曾经在那座海滨城市生活过三年。"
    )
)
