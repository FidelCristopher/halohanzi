package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 78: Media Massa, Berita & Iklan - STAGE 1
// =========================================================================

val bab78Stage1Part1Exercises = listOf(
    Exercise(
        id = "u78_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本科",
        targetPinyin = "běnkē",
        targetTranslation = "program sarjana S1",
        correctAnswer = "program sarjana S1",
        audioToSpeak = "本科",
        pictureOptions = listOf(
            PictureOption("u78_s1_p1_opt1_1", "program sarjana S1", "", R.drawable.art_edu_school, true),
            PictureOption("u78_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u78_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u78_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u78_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jurusan sarjana S1 yang dia ambil di universitas adalah jurnalistik.",
        targetHanzi = "她 大学 本科 学 的 专业 是 新闻 传播",
        targetPinyin = "Tā dàxué běnkē xué de zhuānyè shì xīnwén chuánbō",
        wordChips = listOf("她:Tā", "大学:dàxué", "本科:běnkē", "学:xué", "的:de", "专业:zhuānyè", "是:shì", "新闻:xīnwén", "传播:chuánbō"),
        correctAnswer = "她,大学,本科,学,的,专业,是,新闻,传播",
        audioToSpeak = "她大学本科学的专业是新闻传播。"
    ),

    Exercise(
        id = "u78_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s1_p1_m3_1", "本科", "běnkē", "program sarjana S1"),
            MatchPairItem("u78_s1_p1_m3_2", "播放", "bōfàng", "menyiarkan / memutar"),
            MatchPairItem("u78_s1_p1_m3_3", "新闻", "xīnwén", "berita"),
            MatchPairItem("u78_s1_p1_m3_4", "节目", "jiémù", "acara / program")
        )
    ),

    Exercise(
        id = "u78_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "program sarjana S1",
        sentenceWithBlank = "本科 (________)",
        targetHanzi = "本科",
        targetPinyin = "běnkē",
        correctAnswer = "benke",
        keyboardKeys = listOf("b", "e", "n", "k", "a", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "本科"
    ),

    Exercise(
        id = "u78_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Stasiun televisi malam ini pukul delapan menyiarkan film dokumenter baru.",
        targetHanzi = "电视台 今晚 八点 准时 播放 最新 纪录片",
        targetPinyin = "Diànshìtái jīnwǎn bādiǎn zhǔnshí bōfàng zuìxīn jìlùpiàn",
        wordChips = listOf("电视台:Diànshìtái", "今晚:jīnwǎn", "八点:bādiǎn", "准时:zhǔnshí", "播放:bōfàng", "最新:zuìxīn", "纪录片:jìlùpiàn"),
        correctAnswer = "电视台,今晚,八点,准时,播放,最新,纪录片",
        illustrationRes = 0,
        audioToSpeak = "电视台今晚八点准时播放最新纪录片。"
    ),

    Exercise(
        id = "u78_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广场 大屏幕 正在 播放 公益 宣传 广告 。",
        targetPinyin = "Guǎngchǎng dàpíngmù zhèngzài bōfàng gōngyì xuānchuán guǎnggào .",
        targetTranslation = "Layar besar di alun-alun sedang menayangkan iklan layanan masyarakat.",
        correctAnswer = "Guǎngchǎng dàpíngmù zhèngzài bōfàng gōngyì xuānchuán guǎnggào .\n广场 大屏幕 正在 播放 公益 宣传 广告 。",
        options = listOf(
            "Guǎngchǎng dàpíngmù zhèngzài bōfàng gōngyì xuānchuán guǎnggào .\n广场 大屏幕 正在 播放 公益 宣传 广告 。",
            "Xuéxiào túshūguǎn měitiān jiēdài xǔduō jièshū xuésheng .\n学校 图书馆 每天 接待 许多 借书 学生 。",
            "Shèqū càishìchǎng zǎoshang bǎimǎn gèzhǒng xīnxiān shūcài .\n社区 菜市场 早上 摆满 各种 新鲜 蔬菜 。"
        ),
        audioToSpeak = "广场大屏幕正在播放公益宣传广告。"
    ),

    Exercise(
        id = "u78_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播放",
        targetPinyin = "bōfàng",
        targetTranslation = "menyiarkan / memutar",
        correctAnswer = "menyiarkan / memutar",
        audioToSpeak = "播放",
        pictureOptions = listOf(
            PictureOption("u78_s1_p1_opt7_1", "menyiarkan / memutar", "", R.drawable.art_digi_camera, true),
            PictureOption("u78_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u78_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u78_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u78_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiarkan / memutar",
        sentenceWithBlank = "播放 (________)",
        targetHanzi = "播放",
        targetPinyin = "bōfàng",
        correctAnswer = "bofang",
        keyboardKeys = listOf("b", "o", "f", "a", "n", "g", "e", "i", "u", "d", "h", "j"),
        audioToSpeak = "播放"
    ),

    Exercise(
        id = "u78_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus sarjana S1 dia langsung bekerja di kantor berita.",
        targetHanzi = "本科 毕业 后 他 直接 进入 报社 工作",
        targetPinyin = "Běnkē bìyè hòu tā zhíjiē jìnrù bàoshè gōngzuò",
        wordChips = listOf("本科:Běnkē", "毕业:bìyè", "后:hòu", "他:tā", "直接:zhíjiē", "进入:jìnrù", "报社:bàoshè", "工作:gōngzuò"),
        correctAnswer = "本科,毕业,后,他,直接,进入,报社,工作",
        audioToSpeak = "本科毕业后他直接进入报社工作。"
    ),

    Exercise(
        id = "u78_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s1_p1_m10_1", "本科", "běnkē", "sarjana S1"),
            MatchPairItem("u78_s1_p1_m10_2", "播放", "bōfàng", "menyiarkan / memutar"),
            MatchPairItem("u78_s1_p1_m10_3", "报社", "bàoshè", "kantor surat kabar"),
            MatchPairItem("u78_s1_p1_m10_4", "屏幕", "píngmù", "layar")
        )
    )
)

val bab78Stage1Part2Exercises = listOf(
    Exercise(
        id = "u78_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不满",
        targetPinyin = "bùmǎn",
        targetTranslation = "tidak puas",
        correctAnswer = "tidak puas",
        audioToSpeak = "不满",
        pictureOptions = listOf(
            PictureOption("u78_s1_p2_opt1_1", "tidak puas", "", R.drawable.art_weather_rain, true),
            PictureOption("u78_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u78_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u78_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u78_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagian penonton menyatakan tidak puas terhadap penundaan siaran acara.",
        targetHanzi = "部分 观众 对 节目 推迟 播出 表示 不满",
        targetPinyin = "Bùfen guānzhòng duì jiémù tuīchí bōchū biǎoshì bùmǎn",
        wordChips = listOf("部分:Bùfen", "观众:guānzhòng", "对:duì", "节目:jiémù", "推迟:tuīchí", "播出:bōchū", "表示:biǎoshì", "不满:bùmǎn"),
        correctAnswer = "部分,观众,对,节目,推迟,播出,表示,不满",
        audioToSpeak = "部分观众对节目推迟播出表示不满。"
    ),

    Exercise(
        id = "u78_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s1_p2_m3_1", "不满", "bùmǎn", "tidak puas"),
            MatchPairItem("u78_s1_p2_m3_2", "出行", "chūxíng", "bepergian"),
            MatchPairItem("u78_s1_p2_m3_3", "推迟", "tuīchí", "menunda"),
            MatchPairItem("u78_s1_p2_m3_4", "环保", "huánbǎo", "ramah lingkungan")
        )
    ),

    Exercise(
        id = "u78_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak puas",
        sentenceWithBlank = "不满 (________)",
        targetHanzi = "不满",
        targetPinyin = "bùmǎn",
        correctAnswer = "buman",
        keyboardKeys = listOf("b", "u", "m", "a", "n", "e", "i", "o", "d", "g", "h", "j"),
        audioToSpeak = "不满"
    ),

    Exercise(
        id = "u78_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Laporan berita pagi mengingatkan warga memperhatikan cuaca saat bepergian.",
        targetHanzi = "早间 新闻 提醒 市民 出行 时 注意 天气",
        targetPinyin = "Zǎojiān xīnwén tíxǐng shìmín chūxíng shí zhùyì tiānqì",
        wordChips = listOf("早间:Zǎojiān", "新闻:xīnwén", "提醒:tíxǐng", "市民:shìmín", "出行:chūxíng", "时:shí", "注意:zhùyì", "天气:tiānqì"),
        correctAnswer = "早间,新闻,提醒,市民,出行,时,注意,天气",
        illustrationRes = 0,
        audioToSpeak = "早间新闻提醒市民出行时注意天气。"
    ),

    Exercise(
        id = "u78_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 地铁 开通 让 市民 日常 出行 更 方便 。",
        targetPinyin = "Xīn dìtiě kāitōng ràng shìmín rìcháng chūxíng gèng fāngbiàn .",
        targetTranslation = "Jaringan kereta bawah tanah baru membuat perjalanan warga makin mudah.",
        correctAnswer = "Xīn dìtiě kāitōng ràng shìmín rìcháng chūxíng gèng fāngbiàn .\n新 地铁 开通 让 市民 日常 出行 更 方便 。",
        options = listOf(
            "Xīn dìtiě kāitōng ràng shìmín rìcháng chūxíng gèng fāngbiàn .\n新 地铁 开通 让 市民 日常 出行 更 方便 。",
            "Xīn gōngyuán jiànchéng ràng lǎorén měitiān sànbù gèng qièyì .\n新 公园 建成 让 老人 每天 散步 更 惬意 。",
            "Xīn cāntīng kāiyè ràng fùjìn tóngshì wǔcān gèng fēngfù .\n新 餐厅 开业 让 附近 同事 午餐 更 丰富 。"
        ),
        audioToSpeak = "新地铁开通让市民日常出行更方便。"
    ),

    Exercise(
        id = "u78_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出行",
        targetPinyin = "chūxíng",
        targetTranslation = "bepergian",
        correctAnswer = "bepergian",
        audioToSpeak = "出行",
        pictureOptions = listOf(
            PictureOption("u78_s1_p2_opt7_1", "bepergian", "", R.drawable.art_tour_travel, true),
            PictureOption("u78_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u78_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u78_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bepergian",
        sentenceWithBlank = "出行 (________)",
        targetHanzi = "出行",
        targetPinyin = "chūxíng",
        correctAnswer = "chuxing",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "n", "g", "a", "e", "o", "b", "d"),
        audioToSpeak = "出行"
    ),

    Exercise(
        id = "u78_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika pelanggan tidak puas dengan layanan kita harus segera memperbaiki.",
        targetHanzi = "如果 顾客 表示 不满 我们 必须 及时 改进",
        targetPinyin = "Rúguǒ gùkè biǎoshì bùmǎn wǒmen bìxū jíshí gǎijìn",
        wordChips = listOf("如果:Rúguǒ", "顾客:gùkè", "表示:biǎoshì", "不满:bùmǎn", "我们:wǒmen", "必须:bìxū", "及时:jíshí", "改进:gǎijìn"),
        correctAnswer = "如果,顾客,表示,不满,我们,必须,及时,改进",
        audioToSpeak = "如果顾客表示不满，我们必须及时改进。"
    ),

    Exercise(
        id = "u78_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s1_p2_m10_1", "本科", "běnkē", "sarjana S1"),
            MatchPairItem("u78_s1_p2_m10_2", "播放", "bōfàng", "menyiarkan"),
            MatchPairItem("u78_s1_p2_m10_3", "不满", "bùmǎn", "tidak puas"),
            MatchPairItem("u78_s1_p2_m10_4", "出行", "chūxíng", "bepergian")
        )
    )
)
