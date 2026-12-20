package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage2Part1Exercises = listOf(
    Exercise(
        id = "u103_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不光",
        targetPinyin = "bùguāng",
        targetTranslation = "tidak hanya",
        correctAnswer = "tidak hanya",
        audioToSpeak = "不光",
        pictureOptions = listOf(
            PictureOption("u103_s2_p1_opt1_1", "tidak hanya", "", R.drawable.art_pos_up, true),
            PictureOption("u103_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u103_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u103_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u103_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar bahasa tidak hanya membutuhkan hafalan kosakata, tetapi juga latihan komunikasi langsung.",
        targetHanzi = "学 语言 不光 要 记 单词 ， 而且 要 多 练习 表达 。",
        targetPinyin = "Xué yǔyán bùguāng yào jì dāncí , érqiě yào duō liànxí biǎodá .",
        wordChips = listOf("学:Xué", "语言:yǔyán", "不光:bùguāng", "要:yào", "记:jì", "单词:dāncí", "，:,", "而且:érqiě", "要:yào", "多:duō", "练习:liànxí", "表达:biǎodá", "。:."),
        correctAnswer = "学,语言,不光,要,记,单词,，,而且,要,多,练习,表达,。",
        audioToSpeak = "学语言不光要记单词，而且要多练习表达。"
    ),

    Exercise(
        id = "u103_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s2_p1_m3_1", "不光", "bùguāng", "tidak hanya"),
            MatchPairItem("u103_s2_p1_m3_2", "此外", "cǐwài", "selain itu"),
            MatchPairItem("u103_s2_p1_m3_3", "表达", "biǎodá", "mengungkapkan"),
            MatchPairItem("u103_s2_p1_m3_4", "补充", "bǔchōng", "menambahkan")
        )
    ),

    Exercise(
        id = "u103_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak hanya",
        sentenceWithBlank = "不光 (________)",
        targetHanzi = "不光",
        targetPinyin = "bùguāng",
        correctAnswer = "buguang",
        keyboardKeys = listOf("b", "u", "g", "a", "n", "e", "i", "o", "d", "h", "s", "t"),
        audioToSpeak = "不光"
    ),

    Exercise(
        id = "u103_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain itu, laporan ini juga melampirkan grafik perbandingan tren lima tahun terakhir.",
        targetHanzi = "此外 ， 报告 还 附带 了 近 五年 的 趋势 图表 。",
        targetPinyin = "Cǐwài , bàogào hái fùdài le jìn wǔnián de qūshì túbiǎo .",
        wordChips = listOf("此外:Cǐwài", "，:,", "报告:bàogào", "还:hái", "附带:fùdài", "了:le", "近:jìn", "五年:wǔnián", "的:de", "趋势:qūshì", "图表:túbiǎo", "。:."),
        correctAnswer = "此外,，,报告,还,附带,了,近,五年,的,趋势,图表,。",
        illustrationRes = 0,
        audioToSpeak = "此外，报告还附带了近五年的趋势图表。"
    ),

    Exercise(
        id = "u103_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 不光 自己 成绩 优异 ， 还 经常 辅导 同学 。",
        targetPinyin = "Tā bùguāng zìjǐ chéngjì yōuyì , hái jīngcháng fǔdǎo tóngxué .",
        targetTranslation = "Dia tidak hanya berprestasi gemilang sendiri, tetapi juga sering membimbing teman sekelas.",
        correctAnswer = "Tā bùguāng zìjǐ chéngjì yōuyì , hái jīngcháng fǔdǎo tóngxué .\n他 不光 自己 成绩 优异 ， 还 经常 辅导 同学 。",
        options = listOf(
            "Tā bùguāng zìjǐ chéngjì yōuyì , hái jīngcháng fǔdǎo tóngxué .\n他 不光 自己 成绩 优异 ， 还 经常 辅导 同学 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "他不光自己成绩优异，还经常辅导同学。"
    ),

    Exercise(
        id = "u103_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此外",
        targetPinyin = "cǐwài",
        targetTranslation = "selain itu / tambahan",
        correctAnswer = "selain itu / tambahan",
        audioToSpeak = "此外",
        pictureOptions = listOf(
            PictureOption("u103_s2_p1_opt7_1", "selain itu / tambahan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u103_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u103_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u103_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u103_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain itu / tambahan",
        sentenceWithBlank = "此外 (________)",
        targetHanzi = "此外",
        targetPinyin = "cǐwài",
        correctAnswer = "ciwai",
        keyboardKeys = listOf("c", "i", "w", "a", "e", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "此外"
    ),

    Exercise(
        id = "u103_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain itu, kita perlu menyiapkan rencana cadangan untuk mengantisipasi perubahan cuaca.",
        targetHanzi = "此外 ， 我们 还 应该 准备 备用 方案 应对 变化 。",
        targetPinyin = "Cǐwài , wǒmen hái yīnggāi zhǔnbèi bèiyòng fāngàn yìngduì biànhuà .",
        wordChips = listOf("此外:Cǐwài", "，:,", "我们:wǒmen", "还:hái", "应该:yīnggāi", "准备:zhǔnbèi", "备用:bèiyòng", "方案:fāngàn", "应对:yìngduì", "变化:biànhuà", "。:."),
        correctAnswer = "此外,，,我们,还,应该,准备,备用,方案,应对,变化,。",
        audioToSpeak = "此外，我们还应该准备备用方案应对变化。"
    ),

    Exercise(
        id = "u103_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s2_p1_m10_1", "不光", "bùguāng", "bukan sekadar"),
            MatchPairItem("u103_s2_p1_m10_2", "此外", "cǐwài", "di samping itu"),
            MatchPairItem("u103_s2_p1_m10_3", "图表", "túbiǎo", "grafik / bagan"),
            MatchPairItem("u103_s2_p1_m10_4", "备用", "bèiyòng", "cadangan")
        )
    )
)

val bab103Stage2Part2Exercises = listOf(
    Exercise(
        id = "u103_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对于",
        targetPinyin = "duìyú",
        targetTranslation = "mengenai / terhadap",
        correctAnswer = "mengenai / terhadap",
        audioToSpeak = "对于",
        pictureOptions = listOf(
            PictureOption("u103_s2_p2_opt1_1", "mengenai / terhadap", "", R.drawable.art_log_question, true),
            PictureOption("u103_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u103_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u103_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u103_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengenai usulan reformasi tersebut, semua peserta rapat sepakat memberikan dukungan penuh.",
        targetHanzi = "对于 这 项 改革 提议 ， 大家 一致 表示 赞同 。",
        targetPinyin = "Duìyú zhè xiàng gǎigé tíyì , dàjiā yízhì biǎoshì zàntóng .",
        wordChips = listOf("对于:Duìyú", "这:zhè", "项:xiàng", "改革:gǎigé", "提议:tíyì", "，:,", "大家:dàjiā", "一致:yízhì", "表示:biǎoshì", "赞同:zàntóng", "。:."),
        correctAnswer = "对于,这,项,改革,提议,，,大家,一致,表示,赞同,。",
        audioToSpeak = "对于这项改革提议，大家一致表示赞同。"
    ),

    Exercise(
        id = "u103_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s2_p2_m3_1", "对于", "duìyú", "mengenai / terhadap"),
            MatchPairItem("u103_s2_p2_m3_2", "而", "ér", "sedangkan / namun"),
            MatchPairItem("u103_s2_p2_m3_3", "提议", "tíyì", "usulan"),
            MatchPairItem("u103_s2_p2_m3_4", "一致", "yízhì", "sepakat / seragam")
        )
    ),

    Exercise(
        id = "u103_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenai / terhadap",
        sentenceWithBlank = "对于 (________)",
        targetHanzi = "对于",
        targetPinyin = "duìyú",
        correctAnswer = "duiyu",
        keyboardKeys = listOf("d", "u", "i", "y", "a", "e", "o", "n", "g", "b", "h", "s"),
        audioToSpeak = "对于"
    ),

    Exercise(
        id = "u103_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak menyukai penelitian sains, sedangkan adik lebih gemar berkarya di bidang sastra.",
        targetHanzi = "哥哥 偏爱 科学 研究 ， 而 妹妹 更 喜欢 文学 创作 。",
        targetPinyin = "Gēge piānài kēxué yánjiū , ér mèimei gèng xǐhuan wénxué chuàngzuò .",
        wordChips = listOf("哥哥:Gēge", "偏爱:piānài", "科学:kēxué", "研究:yánjiū", "，:,", "而:ér", "妹妹:mèimei", "更:gèng", "喜欢:xǐhuan", "文学:wénxué", "创作:chuàngzuò", "。:."),
        correctAnswer = "哥哥,偏爱,科学,研究,，,而,妹妹,更,喜欢,文学,创作,。",
        illustrationRes = 0,
        audioToSpeak = "哥哥偏爱科学研究，而妹妹更喜欢文学创作。"
    ),

    Exercise(
        id = "u103_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "对于 初学者 来说 ， 打好 语音 基础 尤为 重要 。",
        targetPinyin = "Duìyú chūxuézhě láishuō , dǎhǎo yǔyīn jīchǔ yóuwéi zhòngyào .",
        targetTranslation = "Bagi para pemula, membangun fondasi pelafalan yang kuat amatlah penting.",
        correctAnswer = "Duìyú chūxuézhě láishuō , dǎhǎo yǔyīn jīchǔ yóuwéi zhòngyào .\n对于 初学者 来说 ， 打好 语音 基础 尤为 重要 。",
        options = listOf(
            "Duìyú chūxuézhě láishuō , dǎhǎo yǔyīn jīchǔ yóuwéi zhòngyào .\n对于 初学者 来说 ， 打好 语音 基础 尤为 重要 。",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "对于初学者来说，打好语音基础尤为重要。"
    ),

    Exercise(
        id = "u103_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而",
        targetPinyin = "ér",
        targetTranslation = "sedangkan / namun",
        correctAnswer = "sedangkan / namun",
        audioToSpeak = "而",
        pictureOptions = listOf(
            PictureOption("u103_s2_p2_opt7_1", "sedangkan / namun", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u103_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u103_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u103_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedangkan / namun",
        sentenceWithBlank = "而 (________)",
        targetHanzi = "而",
        targetPinyin = "ér",
        correctAnswer = "er",
        keyboardKeys = listOf("e", "r", "a", "i", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "而"
    ),

    Exercise(
        id = "u103_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil penelitian tidak berasal dari keberuntungan, melainkan dari ketekunan jangka panjang.",
        targetHanzi = "成功 并 非 源于 运气 ， 而 是 源于 长期 坚持 。",
        targetPinyin = "Chénggōng bìng fēi yuányú yùnqì , ér shì yuányú chángqī jiānchí .",
        wordChips = listOf("成功:Chénggōng", "并:bìng", "非:fēi", "源于:yuányú", "运气:yùnqì", "，:,", "而:ér", "是:shì", "源于:yuányú", "长期:chángqī", "坚持:jiānchí", "。:."),
        correctAnswer = "成功,并,非,源于,运气,，,而,是,源于,长期,坚持,。",
        audioToSpeak = "成功并非源于运气，而是源于长期坚持。"
    ),

    Exercise(
        id = "u103_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s2_p2_m10_1", "对于", "duìyú", "terkait dengan"),
            MatchPairItem("u103_s2_p2_m10_2", "而是", "érshì", "melainkan"),
            MatchPairItem("u103_s2_p2_m10_3", "基础", "jīchǔ", "dasar / fondasi"),
            MatchPairItem("u103_s2_p2_m10_4", "赞同", "zàntóng", "menyetujui")
        )
    )
)
