package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 79: Sains, Eksperimen & Inovasi Teknologi - STAGE 4
// =========================================================================

val bab79Stage4Part1Exercises = listOf(
    Exercise(
        id = "u79_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数量",
        targetPinyin = "shùliàng",
        targetTranslation = "jumlah / kuantitas",
        correctAnswer = "jumlah / kuantitas",
        audioToSpeak = "数量",
        pictureOptions = listOf(
            PictureOption("u79_s4_p1_opt1_1", "jumlah / kuantitas", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u79_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u79_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u79_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u79_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah paten teknologi yang didaftarkan tahun ini meningkat pesat.",
        targetHanzi = "今年 申请 的 科技 专利 数量 大幅 增长",
        targetPinyin = "Jīnnián shēnqǐng de kējì zhuānlì shùliàng dàfú zēngzhǎng",
        wordChips = listOf("今年:Jīnnián", "申请:shēnqǐng", "的:de", "科技:kējì", "专利:zhuānlì", "数量:shùliàng", "大幅:dàfú", "增长:zēngzhǎng"),
        correctAnswer = "今年,申请,的,科技,专利,数量,大幅,增长",
        audioToSpeak = "今年申请的科技专利数量大幅增长。"
    ),

    Exercise(
        id = "u79_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s4_p1_m3_1", "数量", "shùliàng", "jumlah / kuantitas"),
            MatchPairItem("u79_s4_p1_m3_2", "说法", "shuōfǎ", "pernyataan / pendapat"),
            MatchPairItem("u79_s4_p1_m3_3", "专利", "zhuānlì", "hak paten"),
            MatchPairItem("u79_s4_p1_m3_4", "依据", "yījù", "dasar / landasan")
        )
    ),

    Exercise(
        id = "u79_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah / kuantitas",
        sentenceWithBlank = "数量 (________)",
        targetHanzi = "数量",
        targetPinyin = "shùliàng",
        correctAnswer = "shuliang",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "a", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "数量"
    ),

    Exercise(
        id = "u79_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pernyataan itu tidak memiliki dasar ilmiah sehingga tidak dapat dipercaya.",
        targetHanzi = "那种 说法 没有 科学 依据 不能 随便 相信",
        targetPinyin = "Nàzhǒng shuōfǎ méiyǒu kēxué yījù bùnéng suíbiàn xiāngxìn",
        wordChips = listOf("那种:Nàzhǒng", "说法:shuōfǎ", "没有:méiyǒu", "科学:kēxué", "依据:yījù", "不能:bùnéng", "随便:suíbiàn", "相信:xiāngxìn"),
        correctAnswer = "那种,说法,没有,科学,依据,不能,随便,相信",
        illustrationRes = 0,
        audioToSpeak = "那种说法没有科学依据，不能随便相信。"
    ),

    Exercise(
        id = "u79_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关于 这个 现象 专家 们 有 不同 的 说法 。",
        targetPinyin = "Guānyú zhège xiànxiàng zhuānjiā men yǒu bùtóng de shuōfǎ .",
        targetTranslation = "Mengenai fenomena alam ini para pakar memiliki berbagai pandangan.",
        correctAnswer = "Guānyú zhège xiànxiàng zhuānjiā men yǒu bùtóng de shuōfǎ .\n关于 这个 现象 专家 们 有 不同 的 说法 。",
        options = listOf(
            "Guānyú zhège xiànxiàng zhuānjiā men yǒu bùtóng de shuōfǎ .\n关于 这个 现象 专家 们 有 不同 的 说法 。",
            "Yánzhe zhètiáo jiēdào wǎngqián zǒu jiù dào dìtiězhàn .\n沿着 这条 街道 往前 走 就 到 地铁站 。",
            "Dǎkāi zhèshàn chuānghu nénggòu kànjiàn měilì de hújǐng .\n打开 这扇 窗户 能够 看见 美丽 的 湖景 。"
        ),
        audioToSpeak = "关于这个现象专家们有不同的说法。"
    ),

    Exercise(
        id = "u79_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说法",
        targetPinyin = "shuōfǎ",
        targetTranslation = "pernyataan / pendapat",
        correctAnswer = "pernyataan / pendapat",
        audioToSpeak = "说法",
        pictureOptions = listOf(
            PictureOption("u79_s4_p1_opt7_1", "pernyataan / pendapat", "", R.drawable.art_body_mouth, true),
            PictureOption("u79_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u79_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u79_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u79_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pernyataan / pendapat",
        sentenceWithBlank = "说法 (________)",
        targetHanzi = "说法",
        targetPinyin = "shuōfǎ",
        correctAnswer = "shuofa",
        keyboardKeys = listOf("s", "h", "u", "o", "f", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "说法"
    ),

    Exercise(
        id = "u79_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita bukan hanya memperhatikan jumlah melainkan juga kualitas penelitian.",
        targetHanzi = "我们 不仅 看重 数量 更 要 保证 研究 质量",
        targetPinyin = "Wǒmen bùjǐn kànzhòng shùliàng gèng yào bǎozhèng yánjiū zhìliàng",
        wordChips = listOf("我们:Wǒmen", "不仅:bùjǐn", "看重:kànzhòng", "数量:shùliàng", "更:gèng", "要:yào", "保证:bǎozhèng", "研究:yánjiū", "质量:zhìliàng"),
        correctAnswer = "我们,不仅,看重,数量,更,要,保证,研究,质量",
        audioToSpeak = "我们不仅看重数量，更要保证研究质量。"
    ),

    Exercise(
        id = "u79_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s4_p1_m10_1", "数量", "shùliàng", "jumlah / kuantitas"),
            MatchPairItem("u79_s4_p1_m10_2", "说法", "shuōfǎ", "pernyataan / pendapat"),
            MatchPairItem("u79_s4_p1_m10_3", "现象", "xiànxiàng", "fenomena"),
            MatchPairItem("u79_s4_p1_m10_4", "看重", "kànzhòng", "mengutamakan")
        )
    )
)

val bab79Stage4Part2Exercises = listOf(
    Exercise(
        id = "u79_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推出",
        targetPinyin = "tuīchū",
        targetTranslation = "meluncurkan",
        correctAnswer = "meluncurkan",
        audioToSpeak = "推出",
        pictureOptions = listOf(
            PictureOption("u79_s4_p2_opt1_1", "meluncurkan", "", R.drawable.art_pos_front, true),
            PictureOption("u79_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u79_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u79_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u79_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Laboratorium inovasi meluncurkan kendaraan listrik hemat energi generasi baru.",
        targetHanzi = "公司 正式 推出 了 新 一代 节能 电动 汽车",
        targetPinyin = "Gōngsī zhèngshì tuīchū le xīn yídài jiénéng diàndòng qìchē",
        wordChips = listOf("公司:Gōngsī", "正式:zhèngshì", "推出:tuīchū", "了:le", "新:xīn", "一代:yídài", "节能:jiénéng", "电动:diàndòng", "汽车:qìchē"),
        correctAnswer = "公司,正式,推出,了,新,一代,节能,电动,汽车",
        audioToSpeak = "公司正式推出了新一代节能电动汽车。"
    ),

    Exercise(
        id = "u79_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s4_p2_m3_1", "推出", "tuīchū", "meluncurkan"),
            MatchPairItem("u79_s4_p2_m3_2", "无聊", "wúliáo", "membosankan"),
            MatchPairItem("u79_s4_p2_m3_3", "正式", "zhèngshì", "resmi"),
            MatchPairItem("u79_s4_p2_m3_4", "充实", "chōngshí", "penuh makna / padat")
        )
    ),

    Exercise(
        id = "u79_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meluncurkan / memperkenalkan",
        sentenceWithBlank = "推出 (________)",
        targetHanzi = "推出",
        targetPinyin = "tuīchū",
        correctAnswer = "tuichu",
        keyboardKeys = listOf("t", "u", "i", "c", "h", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "推出"
    ),

    Exercise(
        id = "u79_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Eksperimen sains praktis ini sangat seru dan sama sekali tidak membosankan.",
        targetHanzi = "这些 动手 科学 实验 非常 有趣 一点 也不 无聊",
        targetPinyin = "Zhèxiē dòngshǒu kēxué shíyàn fēicháng yǒuqù yìdiǎn yěbù wúliáo",
        wordChips = listOf("这些:Zhèxiē", "动手:dòngshǒu", "科学:kēxué", "实验:shíyàn", "非常:fēicháng", "有趣:yǒuqù", "一点:yìdiǎn", "也不:yěbù", "无聊:wúliáo"),
        correctAnswer = "这些,动手,科学,实验,非常,有趣,一点,也不,无聊",
        illustrationRes = 0,
        audioToSpeak = "这些动手科学实验非常有趣，一点也不无聊。"
    ),

    Exercise(
        id = "u79_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 觉得 无聊 时 我 喜欢 看 科普 书籍 。",
        targetPinyin = "Zhōumò juéde wúliáo shí wǒ xǐhuan kàn kēpǔ shūjí .",
        targetTranslation = "Saat merasa bosan di akhir pekan saya suka membaca buku sains populer.",
        correctAnswer = "Zhōumò juéde wúliáo shí wǒ xǐhuan kàn kēpǔ shūjí .\n周末 觉得 无聊 时 我 喜欢 看 科普 书籍 。",
        options = listOf(
            "Zhōumò juéde wúliáo shí wǒ xǐhuan kàn kēpǔ shūjí .\n周末 觉得 无聊 时 我 喜欢 看 科普 书籍 。",
            "Měitiān zǎochen qǐchuáng hòu wǒ xíguàn hēbēi wēnrè báishuǐ .\n每天 早晨 起床 后 我 习惯 喝杯 温热 白水 。",
            "Fàngxué huíjiā lùshang jīngcháng yùjiàn rèqíng de línjū .\n放学 回家 路上 经常 遇见 热情 的 邻居 。"
        ),
        audioToSpeak = "周末觉得无聊时我喜欢看科普书籍。"
    ),

    Exercise(
        id = "u79_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无聊",
        targetPinyin = "wúliáo",
        targetTranslation = "membosankan",
        correctAnswer = "membosankan",
        audioToSpeak = "无聊",
        pictureOptions = listOf(
            PictureOption("u79_s4_p2_opt7_1", "membosankan", "", R.drawable.art_action_sleep, true),
            PictureOption("u79_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u79_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u79_s4_p2_opt7_4", "kantor", "", R.drawable.art_work_office, false)
        )
    ),

    Exercise(
        id = "u79_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membosankan",
        sentenceWithBlank = "无聊 (________)",
        targetHanzi = "无聊",
        targetPinyin = "wúliáo",
        correctAnswer = "wuliao",
        keyboardKeys = listOf("w", "u", "l", "i", "a", "o", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "无聊"
    ),

    Exercise(
        id = "u79_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini mereka meluncurkan perangkat lunak terjemahan suara real-time.",
        targetHanzi = "他们 今年 推出 了 实时 语音 翻译 软件",
        targetPinyin = "Tāmen jīnnián tuīchū le shíshí yǔyīn fānyì ruǎnjiàn",
        wordChips = listOf("他们:Tāmen", "今年:jīnnián", "推出:tuīchū", "了:le", "实时:shíshí", "语音:yǔyīn", "翻译:fānyì", "软件:ruǎnjiàn"),
        correctAnswer = "他们,今年,推出,了,实时,语音,翻译,软件",
        audioToSpeak = "他们今年推出了实时语音翻译软件。"
    ),

    Exercise(
        id = "u79_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s4_p2_m10_1", "数量", "shùliàng", "jumlah / kuantitas"),
            MatchPairItem("u79_s4_p2_m10_2", "说法", "shuōfǎ", "pernyataan"),
            MatchPairItem("u79_s4_p2_m10_3", "推出", "tuīchū", "meluncurkan"),
            MatchPairItem("u79_s4_p2_m10_4", "无聊", "wúliáo", "membosankan")
        )
    )
)
