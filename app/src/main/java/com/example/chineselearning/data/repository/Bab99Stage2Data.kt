package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage2Part1Exercises = listOf(
    Exercise(
        id = "u99_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存",
        targetPinyin = "cún",
        targetTranslation = "menyimpan / menabung",
        correctAnswer = "menyimpan / menabung",
        audioToSpeak = "存",
        pictureOptions = listOf(
            PictureOption("u99_s2_p1_opt1_1", "menyimpan / menabung", "", R.drawable.art_yuan_currency, true),
            PictureOption("u99_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u99_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u99_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u99_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kini orang tidak perlu lagi menyimpan berkas di lemari karena semuanya tersimpan di awan.",
        targetHanzi = "如今 人们 习惯 把 重要 资料 直接 存 在 云端 。",
        targetPinyin = "Rújīn rénmen xíguàn bǎ zhòngyào zīliào zhíjiē cún zài yúnduān .",
        wordChips = listOf("如今:Rújīn", "人们:rénmen", "习惯:xíguàn", "把:bǎ", "重要:zhòngyào", "资料:zīliào", "直接:zhíjiē", "存:cún", "在:zài", "云端:yúnduān", "。:."),
        correctAnswer = "如今,人们,习惯,把,重要,资料,直接,存,在,云端,。",
        audioToSpeak = "如今人们习惯把重要资料直接存在云端。"
    ),

    Exercise(
        id = "u99_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s2_p1_m3_1", "存", "cún", "menyimpan / ada"),
            MatchPairItem("u99_s2_p1_m3_2", "当", "dāng", "saat / menjadi"),
            MatchPairItem("u99_s2_p1_m3_3", "云端", "yúnduān", "komputasi awan"),
            MatchPairItem("u99_s2_p1_m3_4", "机遇", "jīyù", "peluang zaman")
        )
    ),

    Exercise(
        id = "u99_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyimpan / menabung",
        sentenceWithBlank = "存 (________)",
        targetHanzi = "存",
        targetPinyin = "cún",
        correctAnswer = "cun",
        keyboardKeys = listOf("c", "u", "n", "a", "e", "i", "o", "g", "b", "d", "h", "s"),
        audioToSpeak = "存"
    ),

    Exercise(
        id = "u99_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat teknologi baru hadir, peluang dan tantangan selalu datang bersamaan.",
        targetHanzi = "当 新 技术 普及 时 ， 机遇 与 挑战 并存 。",
        targetPinyin = "Dāng xīn jìshù pǔjí shí , jīyù yǔ tiǎozhàn bìngcún .",
        wordChips = listOf("当:Dāng", "新:xīn", "技术:jìshù", "普及:pǔjí", "时:shí", "，:,", "机遇:jīyù", "与:yǔ", "挑战:tiǎozhàn", "并存:bìngcún", "。:."),
        correctAnswer = "当,新,技术,普及,时,，,机遇,与,挑战,并存,。",
        illustrationRes = 0,
        audioToSpeak = "当新技术普及时，机遇与挑战并存。"
    ),

    Exercise(
        id = "u99_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过去 人们 去 银行 存 钱 ， 而 如今 手机 一键 完成 。",
        targetPinyin = "Guòqù rénmen qù yínháng cún qián , ér rújīn shǒujī yíjiàn wánchéng .",
        targetTranslation = "Dahulu orang pergi ke bank menabung uang, sedangkan kini cukup sekali klik di ponsel.",
        correctAnswer = "Guòqù rénmen qù yínháng cún qián , ér rújīn shǒujī yíjiàn wánchéng .\n过去 人们 去 银行 存 钱 ， 而 如今 手机 一键 完成 。",
        options = listOf(
            "Guòqù rénmen qù yínháng cún qián , ér rújīn shǒujī yíjiàn wánchéng .\n过去 人们 去 银行 存 钱 ， 而 如今 手机 一键 完成 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "过去人们去银行存钱，而如今手机一键完成。"
    ),

    Exercise(
        id = "u99_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当",
        targetPinyin = "dāng",
        targetTranslation = "saat / menjadi",
        correctAnswer = "saat / menjadi",
        audioToSpeak = "当",
        pictureOptions = listOf(
            PictureOption("u99_s2_p1_opt7_1", "saat / menjadi", "", R.drawable.art_time_clock, true),
            PictureOption("u99_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u99_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u99_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u99_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat / menjadi",
        sentenceWithBlank = "当 (________)",
        targetHanzi = "当",
        targetPinyin = "dāng",
        correctAnswer = "dang",
        keyboardKeys = listOf("d", "a", "n", "g", "e", "i", "o", "u", "b", "h", "s", "t"),
        audioToSpeak = "当"
    ),

    Exercise(
        id = "u99_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak lulusan baru bercita-cita menjadi peneliti energi hijau di masa depan.",
        targetHanzi = "越来越多 青年 立志 将来 当 新能源 领域 专家 。",
        targetPinyin = "Yuèláiyuèduō qīngnián lìzhì jiānglái dāng xīnnéngyuán lǐngyù zhuānjiā .",
        wordChips = listOf("越来越多:Yuèláiyuèduō", "青年:qīngnián", "立志:lìzhì", "将来:jiānglái", "当:dāng", "新能源:xīnnéngyuán", "领域:lǐngyù", "专家:zhuānjiā", "。:."),
        correctAnswer = "越来越多,青年,立志,将来,当,新能源,领域,专家,。",
        audioToSpeak = "越来越多青年立志将来当新能源领域专家。"
    ),

    Exercise(
        id = "u99_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s2_p1_m10_1", "存", "cún", "tersimpan"),
            MatchPairItem("u99_s2_p1_m10_2", "当", "dāng", "ketika / menjabat"),
            MatchPairItem("u99_s2_p1_m10_3", "普及", "pǔjí", "meluas / merata"),
            MatchPairItem("u99_s2_p1_m10_4", "新能源", "xīnnéngyuán", "energi terbarukan")
        )
    )
)

val bab99Stage2Part2Exercises = listOf(
    Exercise(
        id = "u99_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当时",
        targetPinyin = "dāngshí",
        targetTranslation = "pada saat itu",
        correctAnswer = "pada saat itu",
        audioToSpeak = "当时",
        pictureOptions = listOf(
            PictureOption("u99_s2_p2_opt1_1", "pada saat itu", "", R.drawable.art_calendar_clock, true),
            PictureOption("u99_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u99_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u99_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua puluh tahun lalu jalan ini masih sempit, pada saat itu belum ada kereta cepat.",
        targetHanzi = "二十 年 前 当时 这里 还 没有 高速 铁路 。",
        targetPinyin = "Èrshí nián qián dāngshí zhèlǐ hái méiyǒu gāosù tiělù .",
        wordChips = listOf("二十:Èrshí", "年:nián", "前:qián", "当时:dāngshí", "这里:zhèlǐ", "还:hái", "没有:méiyǒu", "高速:gāosù", "铁路:tiělù", "。:."),
        correctAnswer = "二十,年,前,当时,这里,还,没有,高速,铁路,。",
        audioToSpeak = "二十年前当时这里还没有高速铁路。"
    ),

    Exercise(
        id = "u99_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s2_p2_m3_1", "当时", "dāngshí", "pada waktu itu"),
            MatchPairItem("u99_s2_p2_m3_2", "多么", "duōme", "betapa / sungguh"),
            MatchPairItem("u99_s2_p2_m3_3", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u99_s2_p2_m3_4", "飞速", "fēisù", "sangat pesat")
        )
    ),

    Exercise(
        id = "u99_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada saat itu",
        sentenceWithBlank = "当时 (________)",
        targetHanzi = "当时",
        targetPinyin = "dāngshí",
        correctAnswer = "dangshi",
        keyboardKeys = listOf("d", "a", "n", "g", "s", "h", "i", "e", "o", "u", "b", "t"),
        audioToSpeak = "当时"
    ),

    Exercise(
        id = "u99_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Betapa menakjubkan perkembangan pesat kota ini dalam sepuluh tahun terakhir!",
        targetHanzi = "这 座 城市 近 十年 的 变化 是 多么 惊人 啊 ！",
        targetPinyin = "Zhè zuò chéngshì jìn shínián de biànhuà shì duōme jīngrén a !",
        wordChips = listOf("这:Zhè", "座:zuò", "城市:chéngshì", "近:jìn", "十年:shínián", "的:de", "变化:biànhuà", "是:shì", "多么:duōme", "惊人:jīngrén", "啊:a", "！:!"),
        correctAnswer = "这,座,城市,近,十年,的,变化,是,多么,惊人,啊,！",
        illustrationRes = 0,
        audioToSpeak = "这座城市近十年的变化是多么惊人啊！"
    ),

    Exercise(
        id = "u99_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当时 谁 也 没 料到 互联网 会 如此 改变 生活 。",
        targetPinyin = "Dāngshí shéi yě méi liàodào hùliánwǎng huì rúcǐ gǎibiàn shēnghuó .",
        targetTranslation = "Pada saat itu tidak ada yang menyangka internet akan mengubah kehidupan sedahsyat ini.",
        correctAnswer = "Dāngshí shéi yě méi liàodào hùliánwǎng huì rúcǐ gǎibiàn shēnghuó .\n当时 谁 也 没 料到 互联网 会 如此 改变 生活 。",
        options = listOf(
            "Dāngshí shéi yě méi liàodào hùliánwǎng huì rúcǐ gǎibiàn shēnghuó .\n当时 谁 也 没 料到 互联网 会 如此 改变 生活 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "当时谁也没料到互联网会如此改变生活。"
    ),

    Exercise(
        id = "u99_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多么",
        targetPinyin = "duōme",
        targetTranslation = "betapa / sungguh",
        correctAnswer = "betapa / sungguh",
        audioToSpeak = "多么",
        pictureOptions = listOf(
            PictureOption("u99_s2_p2_opt7_1", "betapa / sungguh", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u99_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u99_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u99_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u99_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "betapa / sungguh",
        sentenceWithBlank = "多么 (________)",
        targetHanzi = "多么",
        targetPinyin = "duōme",
        correctAnswer = "duome",
        keyboardKeys = listOf("d", "u", "o", "m", "e", "a", "i", "n", "g", "b", "h", "s"),
        audioToSpeak = "多么"
    ),

    Exercise(
        id = "u99_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Betapa pentingnya memiliki kemampuan belajar sepanjang hayat di era digital!",
        targetHanzi = "在 数字 时代 ， 终身 学习 是 多么 重要 啊 ！",
        targetPinyin = "Zài shùzì shídài , zhōngshēn xuéxí shì duōme zhòngyào a !",
        wordChips = listOf("在:Zài", "数字:shùzì", "时代:shídài", "，:,", "终身:zhōngshēn", "学习:xuéxí", "是:shì", "多么:duōme", "重要:zhòngyào", "啊:a", "！:!"),
        correctAnswer = "在,数字,时代,，,终身,学习,是,多么,重要,啊,！",
        audioToSpeak = "在数字时代，终身学习是多么重要啊！"
    ),

    Exercise(
        id = "u99_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s2_p2_m10_1", "当时", "dāngshí", "kala itu"),
            MatchPairItem("u99_s2_p2_m10_2", "多么", "duōme", "alangkah"),
            MatchPairItem("u99_s2_p2_m10_3", "互联网", "hùliánwǎng", "internet"),
            MatchPairItem("u99_s2_p2_m10_4", "数字", "shùzì", "digital / angka")
        )
    )
)
