package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab82Stage1Part1Exercises = listOf(
    Exercise(
        id = "u82_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车速",
        targetPinyin = "chēsù",
        targetTranslation = "kecepatan kendaraan",
        correctAnswer = "kecepatan kendaraan",
        audioToSpeak = "车速",
        pictureOptions = listOf(
            PictureOption("u82_s1_p1_opt1_1", "kecepatan kendaraan", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u82_s1_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u82_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u82_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat hari hujan jalanan licin, harap kurangi kecepatan kendaraan.",
        targetHanzi = "下雨 天 路 滑 ， 请 控制 好 车速 。",
        targetPinyin = "Xiàyǔ tiān lù huá , qǐng kòngzhì hǎo chēsù .",
        wordChips = listOf("下雨:Xiàyǔ", "天:tiān", "路:lù", "滑:huá", "，:,", "请:qǐng", "控制:kòngzhì", "好:hǎo", "车速:chēsù", "。:."),
        correctAnswer = "下雨,天,路,滑,，,请,控制,好,车速,。",
        audioToSpeak = "下雨天路滑，请控制好车速。"
    ),

    Exercise(
        id = "u82_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s1_p1_m3_1", "车速", "chēsù", "kecepatan kendaraan"),
            MatchPairItem("u82_s1_p1_m3_2", "车位", "chēwèi", "slot parkir"),
            MatchPairItem("u82_s1_p1_m3_3", "控制", "kòngzhì", "mengendalikan"),
            MatchPairItem("u82_s1_p1_m3_4", "安全", "ānquán", "keselamatan")
        )
    ),

    Exercise(
        id = "u82_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecepatan kendaraan",
        sentenceWithBlank = "车速 (________)",
        targetHanzi = "车速",
        targetPinyin = "chēsù",
        correctAnswer = "chesu",
        keyboardKeys = listOf("c", "h", "e", "s", "u", "a", "i", "o", "n", "g", "d", "k"),
        audioToSpeak = "车速"
    ),

    Exercise(
        id = "u82_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada akhir pekan sangat sulit mencari tempat parkir di depan mal.",
        targetHanzi = "周末 商场 门口 很 难 找到 空 车位 。",
        targetPinyin = "Zhōumò shāngchǎng ménkǒu hěn nán zhǎodào kōng chēwèi .",
        wordChips = listOf("周末:Zhōumò", "商场:shāngchǎng", "门口:ménkǒu", "很:hěn", "难:nán", "找到:zhǎodào", "空:kōng", "车位:chēwèi", "。:."),
        correctAnswer = "周末,商场,门口,很,难,找到,空,车位,。",
        illustrationRes = 0,
        audioToSpeak = "周末商场门口很难找到空车位。"
    ),

    Exercise(
        id = "u82_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 附近 禁止 超速 ， 司机 必须 减慢 车速 。",
        targetPinyin = "Xuéxiào fùjìn jìnzhǐ chāosù , sījī bìxū jiǎnmàn chēsù .",
        targetTranslation = "Di sekitar sekolah dilarang ngebut, pengemudi wajib memperlambat laju kendaraan.",
        correctAnswer = "Xuéxiào fùjìn jìnzhǐ chāosù , sījī bìxū jiǎnmàn chēsù .\n学校 附近 禁止 超速 ， 司机 必须 减慢 车速 。",
        options = listOf(
            "Xuéxiào fùjìn jìnzhǐ chāosù , sījī bìxū jiǎnmàn chēsù .\n学校 附近 禁止 超速 ， 司机 必须 减慢 车速 。",
            "Jīntiān wǎnshang wǒmen quánjiā zài jiā chī jiǎozi .\n今天 晚上 我们 全家 在 家 吃 饺子 。",
            "Tā měi gè xīngqīliù dōu qù túshūguǎn kàn shū .\n他 每 个 星期六 都 去 图书馆 看 书 。"
        ),
        audioToSpeak = "学校附近禁止超速，司机必须减慢车速。"
    ),

    Exercise(
        id = "u82_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车位",
        targetPinyin = "chēwèi",
        targetTranslation = "tempat parkir",
        correctAnswer = "tempat parkir",
        audioToSpeak = "车位",
        pictureOptions = listOf(
            PictureOption("u82_s1_p1_opt7_1", "tempat parkir", "", R.drawable.art_pos_in, true),
            PictureOption("u82_s1_p1_opt7_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u82_s1_p1_opt7_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u82_s1_p1_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u82_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat parkir",
        sentenceWithBlank = "车位 (________)",
        targetHanzi = "车位",
        targetPinyin = "chēwèi",
        correctAnswer = "chewei",
        keyboardKeys = listOf("c", "h", "e", "w", "i", "a", "o", "u", "n", "g", "d", "k"),
        audioToSpeak = "车位"
    ),

    Exercise(
        id = "u82_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gedung perkantoran ini menyediakan banyak slot parkir bawah tanah.",
        targetHanzi = "这 栋 办公楼 地下 有 很多 车位 。",
        targetPinyin = "Zhè dòng bàngōnglóu dìxià yǒu hěnduō chēwèi .",
        wordChips = listOf("这:Zhè", "栋:dòng", "办公楼:bàngōnglóu", "地下:dìxià", "有:yǒu", "很多:hěnduō", "车位:chēwèi", "。:."),
        correctAnswer = "这,栋,办公楼,地下,有,很多,车位,。",
        audioToSpeak = "这栋办公楼地下有很多车位。"
    ),

    Exercise(
        id = "u82_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s1_p1_m10_1", "车速", "chēsù", "laju kendaraan"),
            MatchPairItem("u82_s1_p1_m10_2", "车位", "chēwèi", "tempat parkir"),
            MatchPairItem("u82_s1_p1_m10_3", "禁止", "jìnzhǐ", "dilarang"),
            MatchPairItem("u82_s1_p1_m10_4", "司机", "sījī", "pengemudi")
        )
    )
)

val bab82Stage1Part2Exercises = listOf(
    Exercise(
        id = "u82_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "道路",
        targetPinyin = "dàolù",
        targetTranslation = "jalan raya",
        correctAnswer = "jalan raya",
        audioToSpeak = "道路",
        pictureOptions = listOf(
            PictureOption("u82_s1_p2_opt1_1", "jalan raya", "", R.drawable.art_pos_front, true),
            PictureOption("u82_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u82_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u82_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u82_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan di kota ini sangat lebar dan bersih.",
        targetHanzi = "这 座 城市 的 道路 非常 宽阔 干净 。",
        targetPinyin = "Zhè zuò chéngshì de dàolù fēicháng kuānkuò gānjìng .",
        wordChips = listOf("这:Zhè", "座:zuò", "城市:chéngshì", "的:de", "道路:dàolù", "非常:fēicháng", "宽阔:kuānkuò", "干净:gānjìng", "。:."),
        correctAnswer = "这,座,城市,的,道路,非常,宽阔,干净,。",
        audioToSpeak = "这座城市的道路非常宽阔干净。"
    ),

    Exercise(
        id = "u82_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s1_p2_m3_1", "道路", "dàolù", "jalan / jalur"),
            MatchPairItem("u82_s1_p2_m3_2", "电动车", "diàndòngchē", "kendaraan listrik"),
            MatchPairItem("u82_s1_p2_m3_3", "环保", "huánbǎo", "ramah lingkungan"),
            MatchPairItem("u82_s1_p2_m3_4", "头盔", "tóukuī", "helm")
        )
    ),

    Exercise(
        id = "u82_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan",
        sentenceWithBlank = "道路 (________)",
        targetHanzi = "道路",
        targetPinyin = "dàolù",
        correctAnswer = "daolu",
        keyboardKeys = listOf("d", "a", "o", "l", "u", "e", "i", "n", "g", "b", "c", "h"),
        audioToSpeak = "道路"
    ),

    Exercise(
        id = "u82_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengendarai kendaraan listrik ke kantor lebih ramah lingkungan dan hemat.",
        targetHanzi = "骑 电动车 上班 比 开车 更 环保 。",
        targetPinyin = "Qí diàndòngchē shàngbān bǐ kāichē gèng huánbǎo .",
        wordChips = listOf("骑:Qí", "电动车:diàndòngchē", "上班:shàngbān", "比:bǐ", "开车:kāichē", "更:gèng", "环保:huánbǎo", "。:."),
        correctAnswer = "骑,电动车,上班,比,开车,更,环保,。",
        illustrationRes = 0,
        audioToSpeak = "骑电动车上班比开车更环保。"
    ),

    Exercise(
        id = "u82_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "骑 电动车 出门 时 ， 一定 要 戴 好 头盔 。",
        targetPinyin = "Qí diàndòngchē chūmén shí , yídìng yào dài hǎo tóukuī .",
        targetTranslation = "Saat keluar mengendarai motor listrik, pastikan memakai helm dengan benar.",
        correctAnswer = "Qí diàndòngchē chūmén shí , yídìng yào dài hǎo tóukuī .\n骑 电动车 出门 时 ， 一定 要 戴 好 头盔 。",
        options = listOf(
            "Qí diàndòngchē chūmén shí , yídìng yào dài hǎo tóukuī .\n骑 电动车 出门 时 ， 一定 要 戴 好 头盔 。",
            "Mèimei zài kètīng lǐ gēn māma xué bāo jiǎozi .\n妹妹 在 客厅 里 跟 妈妈 学 包 饺子 。",
            "Wǒmen dǎsuàn xià gè yuè qù Bālí dǎo dùjià .\n我们 打算 下 个 月 去 巴厘 岛 度假 。"
        ),
        audioToSpeak = "骑电动车出门时，一定要戴好头盔。"
    ),

    Exercise(
        id = "u82_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电动车",
        targetPinyin = "diàndòngchē",
        targetTranslation = "kendaraan listrik",
        correctAnswer = "kendaraan listrik",
        audioToSpeak = "电动车",
        pictureOptions = listOf(
            PictureOption("u82_s1_p2_opt7_1", "kendaraan listrik", "", R.drawable.art_trans_car, true),
            PictureOption("u82_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u82_s1_p2_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u82_s1_p2_opt7_4", "anak perempuan", "", R.drawable.art_child_girl, false)
        )
    ),

    Exercise(
        id = "u82_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kendaraan listrik",
        sentenceWithBlank = "电动车 (________)",
        targetHanzi = "电动车",
        targetPinyin = "diàndòngchē",
        correctAnswer = "diandongche",
        keyboardKeys = listOf("d", "i", "a", "n", "o", "g", "c", "h", "e", "u", "b", "k"),
        audioToSpeak = "电动车"
    ),

    Exercise(
        id = "u82_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ikuti jalan ini lurus ke depan, lalu belok kanan di depan.",
        targetHanzi = "沿着 这 条 道路 往前 走 再 右转 。",
        targetPinyin = "Yánzhe zhè tiáo dàolù wǎngqián zǒu zài yòuzhuǎn .",
        wordChips = listOf("沿着:Yánzhe", "这:zhè", "条:tiáo", "道路:dàolù", "往前:wǎngqián", "走:zǒu", "再:zài", "右转:yòuzhuǎn", "。:."),
        correctAnswer = "沿着,这,条,道路,往前,走,再,右转,。",
        audioToSpeak = "沿着这条道路往前走再右转。"
    ),

    Exercise(
        id = "u82_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u82_s1_p2_m10_1", "道路", "dàolù", "jalan raya"),
            MatchPairItem("u82_s1_p2_m10_2", "电动车", "diàndòngchē", "motor listrik"),
            MatchPairItem("u82_s1_p2_m10_3", "沿着", "yánzhe", "menyusuri"),
            MatchPairItem("u82_s1_p2_m10_4", "宽阔", "kuānkuò", "lebar / luas")
        )
    )
)
