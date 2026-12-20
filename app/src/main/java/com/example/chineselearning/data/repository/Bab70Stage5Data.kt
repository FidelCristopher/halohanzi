package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 70: Profesi, Industri & Layanan Publik - STAGE 5
// =========================================================================

val bab70Stage5Part1Exercises = listOf(
    Exercise(
        id = "u70_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "使馆",
        targetPinyin = "shǐguǎn",
        targetTranslation = "kedutaan besar",
        correctAnswer = "kedutaan besar",
        audioToSpeak = "使馆",
        pictureOptions = listOf(
            PictureOption("u70_s5_p1_opt1_1", "kedutaan besar", "", R.drawable.art_edu_school, true),
            PictureOption("u70_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u70_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u70_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u70_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok pagi dia pergi ke kedutaan mengurus visa studi.",
        targetHanzi = "明天 上午 他 要 去 使馆 办理 留学 签证",
        targetPinyin = "Míngtiān shàngwǔ tā yào qù shǐguǎn bànlǐ liúxué qiānzhèng",
        wordChips = listOf("明天:Míngtiān", "上午:shàngwǔ", "他:tā", "要:yào", "去:qù", "使馆:shǐguǎn", "办理:bànlǐ", "留学:liúxué", "签证:qiānzhèng"),
        correctAnswer = "明天,上午,他,要,去,使馆,办理,留学,签证",
        audioToSpeak = "明天上午他要去使馆办理留学签证。"
    ),

    Exercise(
        id = "u70_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s5_p1_m3_1", "使馆", "shǐguǎn", "kedutaan besar"),
            MatchPairItem("u70_s5_p1_m3_2", "演员", "yǎnyuán", "aktor / pemeran"),
            MatchPairItem("u70_s5_p1_m3_3", "签证", "qiānzhèng", "visa"),
            MatchPairItem("u70_s5_p1_m3_4", "表演", "biǎoyǎn", "pertunjukan / akting")
        )
    ),

    Exercise(
        id = "u70_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedutaan besar",
        sentenceWithBlank = "使馆 (________)",
        targetHanzi = "使馆",
        targetPinyin = "shǐguǎn",
        correctAnswer = "shiguan",
        keyboardKeys = listOf("s", "h", "i", "g", "u", "a", "n", "e", "o", "b", "d", "j"),
        audioToSpeak = "使馆"
    ),

    Exercise(
        id = "u70_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aktor utama dalam drama panggung ini berakting sangat memukau.",
        targetHanzi = "这部 话剧 的 主角 演员 表演 十分 精彩",
        targetPinyin = "Zhèbù huàjù de zhǔjué yǎnyuán biǎoyǎn shífēn jīngcǎi",
        wordChips = listOf("这部:Zhèbù", "话剧:huàjù", "的:de", "主角:zhǔjué", "演员:yǎnyuán", "表演:biǎoyǎn", "十分:shífēn", "精彩:jīngcǎi"),
        correctAnswer = "这部,话剧,的,主角,演员,表演,十分,精彩",
        illustrationRes = 0,
        audioToSpeak = "这部话剧的主角演员表演十分精彩。"
    ),

    Exercise(
        id = "u70_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "使馆 经常 举办 各国 文化 交流 活动 。",
        targetPinyin = "Shǐguǎn jīngcháng jǔbàn gèguó wénhuà jiāoliú huódòng .",
        targetTranslation = "Kedutaan sering mengadakan festival pertukaran budaya antarnegara.",
        correctAnswer = "Shǐguǎn jīngcháng jǔbàn gèguó wénhuà jiāoliú huódòng .\n使馆 经常 举办 各国 文化 交流 活动 。",
        options = listOf(
            "Shǐguǎn jīngcháng jǔbàn gèguó wénhuà jiāoliú huódòng .\n使馆 经常 举办 各国 文化 交流 活动 。",
            "Shūdiàn jīngcháng tuījiàn jīngdiǎn wénxué yuèdú shūdān .\n书店 经常 推荐 经典 文学 阅读 书单 。",
            "Gōngyuán jīngcháng xīyǐn fùjìn jūmín chénliàn sànbù .\n公园 经常 吸引 附近 居民 晨练 散步 。"
        ),
        audioToSpeak = "使馆经常举办各国文化交流活动。"
    ),

    Exercise(
        id = "u70_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演员",
        targetPinyin = "yǎnyuán",
        targetTranslation = "aktor / pemeran",
        correctAnswer = "aktor / pemeran",
        audioToSpeak = "演员",
        pictureOptions = listOf(
            PictureOption("u70_s5_p1_opt7_1", "aktor / pemeran", "", R.drawable.art_hobby_painting, true),
            PictureOption("u70_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u70_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u70_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aktor / pemeran",
        sentenceWithBlank = "演员 (________)",
        targetHanzi = "演员",
        targetPinyin = "yǎnyuán",
        correctAnswer = "yanyuan",
        keyboardKeys = listOf("y", "a", "n", "u", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "演员"
    ),

    Exercise(
        id = "u70_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah pertunjukan berakhir semua penonton bertepuk tangan bagi para pemeran.",
        targetHanzi = "演出 结束 后 观众 为 演员 热烈 鼓掌",
        targetPinyin = "Yǎnchū jiéshù hòu guānzhòng wèi yǎnyuán rèliè gǔzhǎng",
        wordChips = listOf("演出:Yǎnchū", "结束:jiéshù", "后:hòu", "观众:guānzhòng", "为:wèi", "演员:yǎnyuán", "热烈:rèliè", "鼓掌:gǔzhǎng"),
        correctAnswer = "演出,结束,后,观众,为,演员,热烈,鼓掌",
        audioToSpeak = "演出结束后观众为演员热烈鼓掌。"
    ),

    Exercise(
        id = "u70_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s5_p1_m10_1", "使馆", "shǐguǎn", "kedutaan besar"),
            MatchPairItem("u70_s5_p1_m10_2", "演员", "yǎnyuán", "aktor / pemeran"),
            MatchPairItem("u70_s5_p1_m10_3", "演出", "yǎnchū", "pertunjukan"),
            MatchPairItem("u70_s5_p1_m10_4", "鼓掌", "gǔzhǎng", "bertepuk tangan")
        )
    )
)

val bab70Stage5Part2Exercises = listOf(
    Exercise(
        id = "u70_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用来",
        targetPinyin = "yònglái",
        targetTranslation = "digunakan untuk",
        correctAnswer = "digunakan untuk",
        audioToSpeak = "用来",
        pictureOptions = listOf(
            PictureOption("u70_s5_p2_opt1_1", "digunakan untuk", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u70_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u70_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u70_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u70_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku catatan ini digunakan untuk mencatat kosakata baru setiap hari.",
        targetHanzi = "这个 笔记本 用来 记录 每天 学 的 生词",
        targetPinyin = "Zhège bǐjìběn yònglái jìlù měitiān xué de shēngcí",
        wordChips = listOf("这个:Zhège", "笔记本:bǐjìběn", "用来:yònglái", "记录:jìlù", "每天:měitiān", "学:xué", "的:de", "生词:shēngcí"),
        correctAnswer = "这个,笔记本,用来,记录,每天,学,的,生词",
        audioToSpeak = "这个笔记本用来记录每天学的生词。"
    ),

    Exercise(
        id = "u70_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s5_p2_m3_1", "用来", "yònglái", "digunakan untuk"),
            MatchPairItem("u70_s5_p2_m3_2", "值得", "zhídé", "layak / pantas"),
            MatchPairItem("u70_s5_p2_m3_3", "信任", "xìnrèn", "kepercayaan"),
            MatchPairItem("u70_s5_p2_m3_4", "榜样", "bǎngyàng", "teladan")
        )
    ),

    Exercise(
        id = "u70_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "digunakan untuk",
        sentenceWithBlank = "用来 (________)",
        targetHanzi = "用来",
        targetPinyin = "yònglái",
        correctAnswer = "yonglai",
        keyboardKeys = listOf("y", "o", "n", "g", "l", "a", "i", "e", "u", "b", "d", "h"),
        audioToSpeak = "用来"
    ),

    Exercise(
        id = "u70_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semangat dedikasi para pekerja ini sungguh layak kita teladani.",
        targetHanzi = "这些 敬业 员工 的 精神 非常 值得 我们 学习",
        targetPinyin = "Zhèxiē jìngyè yuángōng de jīngshén fēicháng zhídé wǒmen xuéxí",
        wordChips = listOf("这些:Zhèxiē", "敬业:jìngyè", "员工:yuángōng", "的:de", "精神:jīngshén", "非常:fēicháng", "值得:zhídé", "我们:wǒmen", "学习:xuéxí"),
        correctAnswer = "这些,敬业,员工,的,精神,非常,值得,我们,学习",
        illustrationRes = 0,
        audioToSpeak = "这些敬业员工的精神非常值得我们学习。"
    ),

    Exercise(
        id = "u70_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 的 历史 博物馆 非常 值得 一看 。",
        targetPinyin = "Zhèzuò chéngshì de lìshǐ bówùguǎn fēicháng zhídé yíkàn .",
        targetTranslation = "Museum sejarah kota ini sangat layak untuk dikunjungi sekali.",
        correctAnswer = "Zhèzuò chéngshì de lìshǐ bówùguǎn fēicháng zhídé yíkàn .\n这座 城市 的 历史 博物馆 非常 值得 一看 。",
        options = listOf(
            "Zhèzuò chéngshì de lìshǐ bówùguǎn fēicháng zhídé yíkàn .\n这座 城市 的 历史 博物馆 非常 值得 一看 。",
            "Zhèjiā xiàngkǒu de chuántǒng miànguǎn měitiān shēngyi hónghuo .\n这家 巷口 的 传统 面馆 每天 生意 红火 。",
            "Zhètàng zǎoshang de gāosù lièchē zuòwèi shífēn kuānchǎng .\n这趟 早上 的 高速 列车 座位 十分 宽敞 。"
        ),
        audioToSpeak = "这座城市的历史博物馆非常值得一看。"
    ),

    Exercise(
        id = "u70_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值得",
        targetPinyin = "zhídé",
        targetTranslation = "layak / pantas",
        correctAnswer = "layak / pantas",
        audioToSpeak = "值得",
        pictureOptions = listOf(
            PictureOption("u70_s5_p2_opt7_1", "layak / pantas", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u70_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u70_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u70_s5_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u70_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "layak / pantas",
        sentenceWithBlank = "值得 (________)",
        targetHanzi = "值得",
        targetPinyin = "zhídé",
        correctAnswer = "zhide",
        keyboardKeys = listOf("z", "h", "i", "d", "e", "a", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "值得"
    ),

    Exercise(
        id = "u70_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ruang serbaguna ini digunakan untuk menyelenggarakan seminar dan pameran.",
        targetHanzi = "这间 大厅 用来 举办 学术 讲座 和 展览",
        targetPinyin = "Zhèjiān dàtīng yònglái jǔbàn xuéshù jiǎngzuò hé zhǎnlǎn",
        wordChips = listOf("这间:Zhèjiān", "大厅:dàtīng", "用来:yònglái", "举办:jǔbàn", "学术:xuéshù", "讲座:jiǎngzuò", "和:hé", "展览:zhǎnlǎn"),
        correctAnswer = "这间,大厅,用来,举办,学术,讲座,和,展览",
        audioToSpeak = "这间大厅用来举办学术讲座和展览。"
    ),

    Exercise(
        id = "u70_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s5_p2_m10_1", "使馆", "shǐguǎn", "kedutaan besar"),
            MatchPairItem("u70_s5_p2_m10_2", "演员", "yǎnyuán", "aktor / pemeran"),
            MatchPairItem("u70_s5_p2_m10_3", "用来", "yònglái", "digunakan untuk"),
            MatchPairItem("u70_s5_p2_m10_4", "值得", "zhídé", "layak / pantas")
        )
    )
)
