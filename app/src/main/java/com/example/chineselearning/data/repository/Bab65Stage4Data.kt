package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan - STAGE 4
// =========================================================================

val bab65Stage4Part1Exercises = listOf(
    Exercise(
        id = "u65_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提醒",
        targetPinyin = "tíxǐng",
        targetTranslation = "mengingatkan",
        correctAnswer = "mengingatkan",
        audioToSpeak = "提醒",
        pictureOptions = listOf(
            PictureOption("u65_s4_p1_opt1_1", "mengingatkan", "", R.drawable.art_time_clock, true),
            PictureOption("u65_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u65_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u65_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u65_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih sudah mengingatkan saya membawa kartu identitas.",
        targetHanzi = "谢谢 你 及时 提醒 我 带上 身份证",
        targetPinyin = "Xièxie nǐ jíshí tíxǐng wǒ dàishàng shēnfènzhèng",
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "及时:jíshí", "提醒:tíxǐng", "我:wǒ", "带上:dàishàng", "身份证:shēnfènzhèng"),
        correctAnswer = "谢谢,你,及时,提醒,我,带上,身份证",
        audioToSpeak = "谢谢你及时提醒我带上身份证。"
    ),

    Exercise(
        id = "u65_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s4_p1_m3_1", "提醒", "tíxǐng", "mengingatkan"),
            MatchPairItem("u65_s4_p1_m3_2", "想法", "xiǎngfǎ", "gagasan / pemikiran"),
            MatchPairItem("u65_s4_p1_m3_3", "及时", "jíshí", "tepat waktu"),
            MatchPairItem("u65_s4_p1_m3_4", "创意", "chuàngyì", "kreativitas")
        )
    ),

    Exercise(
        id = "u65_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengingatkan",
        sentenceWithBlank = "提醒 (________)",
        targetHanzi = "提醒",
        targetPinyin = "tíxǐng",
        correctAnswer = "tixing",
        keyboardKeys = listOf("t", "i", "x", "n", "g", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "提醒"
    ),

    Exercise(
        id = "u65_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gagasan baru yang kamu ajukan sungguh kreatif dan praktis.",
        targetHanzi = "你 提出 的 这个 新 想法 非常 有 创意",
        targetPinyin = "Nǐ tíchū de zhège xīn xiǎngfǎ fēicháng yǒu chuàngyì",
        wordChips = listOf("你:Nǐ", "提出:tíchū", "的:de", "这个:zhège", "新:xīn", "想法:xiǎngfǎ", "非常:fēicháng", "有:yǒu", "创意:chuàngyì"),
        correctAnswer = "你,提出,的,这个,新,想法,非常,有,创意",
        illustrationRes = 0,
        audioToSpeak = "你提出的这个新想法非常有创意。"
    ),

    Exercise(
        id = "u65_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关于 这个 计划 ， 大家 还有 什么 别 的 想法 吗 ？",
        targetPinyin = "Guānyú zhège jìhuà , dàjiā háiyǒu shénme bié de xiǎngfǎ ma ?",
        targetTranslation = "Apakah kalian memiliki pemikiran lain mengenai rencana ini?",
        correctAnswer = "Guānyú zhège jìhuà , dàjiā háiyǒu shénme bié de xiǎngfǎ ma ?\n关于 这个 计划 ， 大家 还有 什么 别 的 想法 吗 ？",
        options = listOf(
            "Guānyú zhège jìhuà , dàjiā háiyǒu shénme bié de xiǎngfǎ ma ?\n关于 这个 计划 ， 大家 还有 什么 别 的 想法 吗 ？",
            "Guānyú zhèjiā cāntīng , dàjiā háixiǎng diǎn shénme tèsè càipǐn ma ?\n关于 这家 餐厅 ， 大家 还想 点 什么 特色 菜品 吗 ？",
            "Guānyú zhètàng hángbān , dàjiā háiyǒu shénme dàjiàn xíngli ma ?\n关于 这趟 航班 ， 大家 还有 什么 大件 行李 吗 ？"
        ),
        audioToSpeak = "关于这个计划，大家还有什么别的想法吗？"
    ),

    Exercise(
        id = "u65_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想法",
        targetPinyin = "xiǎngfǎ",
        targetTranslation = "gagasan / pemikiran",
        correctAnswer = "gagasan / pemikiran",
        audioToSpeak = "想法",
        pictureOptions = listOf(
            PictureOption("u65_s4_p1_opt7_1", "gagasan / pemikiran", "", R.drawable.art_hobby_painting, true),
            PictureOption("u65_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u65_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u65_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u65_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gagasan / pemikiran",
        sentenceWithBlank = "想法 (________)",
        targetHanzi = "想法",
        targetPinyin = "xiǎngfǎ",
        correctAnswer = "xiangfa",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "f", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "想法"
    ),

    Exercise(
        id = "u65_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru mengingatkan peserta ujian agar memeriksa lembar jawaban.",
        targetHanzi = "老师 提醒 考生 交卷 前 认真 检查 试卷",
        targetPinyin = "Lǎoshī tíxǐng kǎoshēng jiāojuàn qián rènzhēn jiǎnchá shìjuàn",
        wordChips = listOf("老师:Lǎoshī", "提醒:tíxǐng", "考生:kǎoshēng", "交卷:jiāojuàn", "前:qián", "认真:rènzhēn", "检查:jiǎnchá", "试卷:shìjuàn"),
        correctAnswer = "老师,提醒,考生,交卷,前,认真,检查,试卷",
        audioToSpeak = "老师提醒考生交卷前认真检查试卷。"
    ),

    Exercise(
        id = "u65_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s4_p1_m10_1", "提醒", "tíxǐng", "mengingatkan"),
            MatchPairItem("u65_s4_p1_m10_2", "想法", "xiǎngfǎ", "gagasan / pemikiran"),
            MatchPairItem("u65_s4_p1_m10_3", "计划", "jìhuà", "rencana"),
            MatchPairItem("u65_s4_p1_m10_4", "检查", "jiǎnchá", "memeriksa")
        )
    )
)

val bab65Stage4Part2Exercises = listOf(
    Exercise(
        id = "u65_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醒",
        targetPinyin = "xǐng",
        targetTranslation = "bangun / sadar",
        correctAnswer = "bangun / sadar",
        audioToSpeak = "醒",
        pictureOptions = listOf(
            PictureOption("u65_s4_p2_opt1_1", "bangun / sadar", "", R.drawable.art_weather_sunny, true),
            PictureOption("u65_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u65_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u65_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u65_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi ini jam enam tepat saya sudah bangun dengan segar.",
        targetHanzi = "今天 早上 六点 整 我 就 自然 醒 了",
        targetPinyin = "Jīntiān zǎoshang liùdiǎn zhěng wǒ jiù zìrán xǐng le",
        wordChips = listOf("今天:Jīntiān", "早上:zǎoshang", "六点:liùdiǎn", "整:zhěng", "我:wǒ", "就:jiù", "自然:zìrán", "醒:xǐng", "了:le"),
        correctAnswer = "今天,早上,六点,整,我,就,自然,醒,了",
        audioToSpeak = "今天早上六点整我就自然醒了。"
    ),

    Exercise(
        id = "u65_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s4_p2_m3_1", "醒", "xǐng", "bangun / sadar"),
            MatchPairItem("u65_s4_p2_m3_2", "友好", "yǒuhǎo", "ramah / bersahabat"),
            MatchPairItem("u65_s4_p2_m3_3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u65_s4_p2_m3_4", "态度", "tàidu", "sikap")
        )
    ),

    Exercise(
        id = "u65_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangun / sadar",
        sentenceWithBlank = "醒 (________)",
        targetHanzi = "醒",
        targetPinyin = "xǐng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "醒"
    ),

    Exercise(
        id = "u65_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga baru di sebelah sangat ramah dan suka membantu.",
        targetHanzi = "隔壁 的 新 邻居 对 人 非常 友好 热情",
        targetPinyin = "Gébì de xīn línjū duì rén fēicháng yǒuhǎo rèqíng",
        wordChips = listOf("隔壁:Gébì", "的:de", "新:xīn", "邻居:línjū", "对:duì", "人:rén", "非常:fēicháng", "友好:yǒuhǎo", "热情:rèqíng"),
        correctAnswer = "隔壁,的,新,邻居,对,人,非常,友好,热情",
        illustrationRes = 0,
        audioToSpeak = "隔壁的新邻居对人非常友好热情。"
    ),

    Exercise(
        id = "u65_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两所 学校 之间 保持 着 友好 的 交流 关系 。",
        targetPinyin = "Liǎngsuǒ xuéxiào zhījiān bǎochí zhe yǒuhǎo de jiāoliú guānxi .",
        targetTranslation = "Kedua sekolah menjalin hubungan pertukaran budaya yang ramah.",
        correctAnswer = "Liǎngsuǒ xuéxiào zhījiān bǎochí zhe yǒuhǎo de jiāoliú guānxi .\n两所 学校 之间 保持 着 友好 的 交流 关系 。",
        options = listOf(
            "Liǎngsuǒ xuéxiào zhījiān bǎochí zhe yǒuhǎo de jiāoliú guānxi .\n两所 学校 之间 保持 着 友好 的 交流 关系 。",
            "Liǎngtiáo jiēdào pángbiān zhòngzhí zhe zhěngqí de lǜsè shùmù .\n两条 街道 旁边 种植 着 整齐 的 绿色 树木 。",
            "Liǎngge fángjiān lǐmiàn bǎifàng zhe shūshì de báisè shāfā .\n两个 房间 里面 摆放 着 舒适 的 白色 沙发 。"
        ),
        audioToSpeak = "两所学校之间保持着友好的交流关系。"
    ),

    Exercise(
        id = "u65_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "友好",
        targetPinyin = "yǒuhǎo",
        targetTranslation = "ramah / bersahabat",
        correctAnswer = "ramah / bersahabat",
        audioToSpeak = "友好",
        pictureOptions = listOf(
            PictureOption("u65_s4_p2_opt7_1", "ramah / bersahabat", "", R.drawable.art_two_friends, true),
            PictureOption("u65_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u65_s4_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u65_s4_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u65_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah / bersahabat",
        sentenceWithBlank = "友好 (________)",
        targetHanzi = "友好",
        targetPinyin = "yǒuhǎo",
        correctAnswer = "youhao",
        keyboardKeys = listOf("y", "o", "u", "h", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "友好"
    ),

    Exercise(
        id = "u65_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik baru saja bangun dari tidur siangnya.",
        targetHanzi = "小弟弟 刚才 从 午睡 中 慢慢 醒 过来",
        targetPinyin = "Xiǎodìdi gāngcái cóng wǔshuì zhōng mànmàn xǐng guòlái",
        wordChips = listOf("小弟弟:Xiǎodìdi", "刚才:gāngcái", "从:cóng", "午睡:wǔshuì", "中:zhōng", "慢慢:mànmàn", "醒:xǐng", "过来:guòlái"),
        correctAnswer = "小弟弟,刚才,从,午睡,中,慢慢,醒,过来",
        audioToSpeak = "小弟弟刚才从午睡中慢慢醒过来。"
    ),

    Exercise(
        id = "u65_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s4_p2_m10_1", "提醒", "tíxǐng", "mengingatkan"),
            MatchPairItem("u65_s4_p2_m10_2", "想法", "xiǎngfǎ", "gagasan / pemikiran"),
            MatchPairItem("u65_s4_p2_m10_3", "醒", "xǐng", "bangun / sadar"),
            MatchPairItem("u65_s4_p2_m10_4", "友好", "yǒuhǎo", "ramah / bersahabat")
        )
    )
)
