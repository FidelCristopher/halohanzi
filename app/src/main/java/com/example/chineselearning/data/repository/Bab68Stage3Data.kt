package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan - STAGE 3
// =========================================================================

val bab68Stage3Part1Exercises = listOf(
    Exercise(
        id = "u68_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分为",
        targetPinyin = "fēnwéi",
        targetTranslation = "dibagi menjadi",
        correctAnswer = "dibagi menjadi",
        audioToSpeak = "分为",
        pictureOptions = listOf(
            PictureOption("u68_s3_p1_opt1_1", "dibagi menjadi", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u68_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u68_s3_p1_opt1_3", "gelas", "", R.drawable.art_food_cup, false),
            PictureOption("u68_s3_p1_opt1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u68_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Program pelatihan ini dibagi menjadi tahap dasar dan lanjutan.",
        targetHanzi = "这次 培训 课程 分为 基础 和 提高 两个 阶段",
        targetPinyin = "Zhècì péixùn kèchéng fēnwéi jīchǔ hé tígāo liǎngge jiēduàn",
        wordChips = listOf("这次:Zhècì", "培训:péixùn", "课程:kèchéng", "分为:fēnwéi", "基础:jīchǔ", "和:hé", "提高:tígāo", "两个:liǎngge", "阶段:jiēduàn"),
        correctAnswer = "这次,培训,课程,分为,基础,和,提高,两个,阶段",
        audioToSpeak = "这次培训课程分为基础和提高两个阶段。"
    ),

    Exercise(
        id = "u68_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s3_p1_m3_1", "分为", "fēnwéi", "dibagi menjadi"),
            MatchPairItem("u68_s3_p1_m3_2", "负责", "fùzé", "bertanggung jawab"),
            MatchPairItem("u68_s3_p1_m3_3", "阶段", "jiēduàn", "tahap"),
            MatchPairItem("u68_s3_p1_m3_4", "认真", "rènzhēn", "sungguh-sungguh")
        )
    ),

    Exercise(
        id = "u68_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibagi menjadi",
        sentenceWithBlank = "分为 (________)",
        targetHanzi = "分为",
        targetPinyin = "fēnwéi",
        correctAnswer = "fenwei",
        keyboardKeys = listOf("f", "e", "n", "w", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "分为"
    ),

    Exercise(
        id = "u68_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proyek penting ini dipimpin dan ditanggungjawabi langsung oleh Manajer Wang.",
        targetHanzi = "这项 重要 工作 由 王 经理 亲自 负责",
        targetPinyin = "Zhèxiàng zhòngyào gōngzuò yóu Wáng jīnglǐ qīnzì fùzé",
        wordChips = listOf("这项:Zhèxiàng", "重要:zhòngyào", "工作:gōngzuò", "由:yóu", "王:Wáng", "经理:jīnglǐ", "亲自:qīnzì", "负责:fùzé"),
        correctAnswer = "这项,重要,工作,由,王,经理,亲自,负责",
        illustrationRes = 0,
        audioToSpeak = "这项重要工作由王经理亲自负责。"
    ),

    Exercise(
        id = "u68_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 一位 对 工作 非常 认真 负责 的 员工 。",
        targetPinyin = "Tā shì yíwèi duì gōngzuò fēicháng rènzhēn fùzé de yuángōng .",
        targetTranslation = "Dia adalah karyawan yang sangat bertanggung jawab terhadap pekerjaannya.",
        correctAnswer = "Tā shì yíwèi duì gōngzuò fēicháng rènzhēn fùzé de yuángōng .\n她 是 一位 对 工作 非常 认真 负责 的 员工 。",
        options = listOf(
            "Tā shì yíwèi duì gōngzuò fēicháng rènzhēn fùzé de yuángōng .\n她 是 一位 对 工作 非常 认真 负责 的 员工 。",
            "Zhè shì yízuò lí dìtiě fēicháng jìnbiàn ānjìng de gōngyuán .\n这 是 一座 离 地铁 非常 近便 安静 的 公园 。",
            "Nà shì yìběn xiě gùshi fēicháng shēngdòng yǒuqù de xiǎoshuō .\n那 是 一本 写 故事 非常 生动 有趣 的 小说 。"
        ),
        audioToSpeak = "她是一位对工作非常认真负责的员工。"
    ),

    Exercise(
        id = "u68_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负责",
        targetPinyin = "fùzé",
        targetTranslation = "bertanggung jawab",
        correctAnswer = "bertanggung jawab",
        audioToSpeak = "负责",
        pictureOptions = listOf(
            PictureOption("u68_s3_p1_opt7_1", "bertanggung jawab", "", R.drawable.art_eval_trophy, true),
            PictureOption("u68_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u68_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u68_s3_p1_opt7_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u68_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertanggung jawab",
        sentenceWithBlank = "负责 (________)",
        targetHanzi = "负责",
        targetPinyin = "fùzé",
        correctAnswer = "fuze",
        keyboardKeys = listOf("f", "u", "z", "e", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "负责"
    ),

    Exercise(
        id = "u68_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh peserta seminar dibagi menjadi empat kelompok diskusi.",
        targetHanzi = "所有 参会 人员 分为 四个 小组 进行 讨论",
        targetPinyin = "Suǒyǒu cānhuì rényuán fēnwéi sìge xiǎozǔ jìnxíng tǎolùn",
        wordChips = listOf("所有:Suǒyǒu", "参会:cānhuì", "人员:rényuán", "分为:fēnwéi", "四个:sìge", "小组:xiǎozǔ", "进行:jìnxíng", "讨论:tǎolùn"),
        correctAnswer = "所有,参会,人员,分为,四个,小组,进行,讨论",
        audioToSpeak = "所有参会人员分为四个小组进行讨论。"
    ),

    Exercise(
        id = "u68_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s3_p1_m10_1", "分为", "fēnwéi", "dibagi menjadi"),
            MatchPairItem("u68_s3_p1_m10_2", "负责", "fùzé", "bertanggung jawab"),
            MatchPairItem("u68_s3_p1_m10_3", "小组", "xiǎozǔ", "kelompok kecil"),
            MatchPairItem("u68_s3_p1_m10_4", "亲自", "qīnzì", "secara langsung")
        )
    )
)

val bab68Stage3Part2Exercises = listOf(
    Exercise(
        id = "u68_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负责人",
        targetPinyin = "fùzérén",
        targetTranslation = "penanggung jawab",
        correctAnswer = "penanggung jawab",
        audioToSpeak = "负责人",
        pictureOptions = listOf(
            PictureOption("u68_s3_p2_opt1_1", "penanggung jawab", "", R.drawable.art_person_guru, true),
            PictureOption("u68_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u68_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u68_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u68_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada kendala silakan langsung hubungi penanggung jawab proyek.",
        targetHanzi = "如果 有 问题 请 直接 联系 项目 负责人",
        targetPinyin = "Rúguǒ yǒu wèntí qǐng zhíjiē liánxì xiàngmù fùzérén",
        wordChips = listOf("如果:Rúguǒ", "有:yǒu", "问题:wèntí", "请:qǐng", "直接:zhíjiē", "联系:liánxì", "项目:xiàngmù", "负责人:fùzérén"),
        correctAnswer = "如果,有,问题,请,直接,联系,项目,负责人",
        audioToSpeak = "如果有问题，请直接联系项目负责人。"
    ),

    Exercise(
        id = "u68_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s3_p2_m3_1", "负责人", "fùzérén", "penanggung jawab"),
            MatchPairItem("u68_s3_p2_m3_2", "管理", "guǎnlǐ", "mengelola / manajemen"),
            MatchPairItem("u68_s3_p2_m3_3", "企业", "qǐyè", "perusahaan / korporasi"),
            MatchPairItem("u68_s3_p2_m3_4", "联系", "liánxì", "menghubungi")
        )
    ),

    Exercise(
        id = "u68_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penanggung jawab",
        sentenceWithBlank = "负责人 (________)",
        targetHanzi = "负责人",
        targetPinyin = "fùzérén",
        correctAnswer = "fuzeren",
        keyboardKeys = listOf("f", "u", "z", "e", "r", "n", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "负责人"
    ),

    Exercise(
        id = "u68_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memiliki pengalaman manajemen perusahaan yang sangat kaya.",
        targetHanzi = "他 拥有 十 多年 丰富 的 企业 管理 经验",
        targetPinyin = "Tā yōngyǒu shí duōnián fēngfù de qǐyè guǎnlǐ jīngyàn",
        wordChips = listOf("他:Tā", "拥有:yōngyǒu", "十:shí", "多年:duōnián", "丰富:fēngfù", "的:de", "企业:qǐyè", "管理:guǎnlǐ", "经验:jīngyàn"),
        correctAnswer = "他,拥有,十,多年,丰富,的,企业,管理,经验",
        illustrationRes = 0,
        audioToSpeak = "他拥有十多年丰富的企业管理经验。"
    ),

    Exercise(
        id = "u68_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科学 的 时间 管理 能 提高 我们 的 效率 。",
        targetPinyin = "Kēxué de shíjiān guǎnlǐ néng tígāo wǒmen de xiàolǜ .",
        targetTranslation = "Manajemen waktu yang efektif membantu kita bekerja lebih produktif.",
        correctAnswer = "Kēxué de shíjiān guǎnlǐ néng tígāo wǒmen de xiàolǜ .\n科学 的 时间 管理 能 提高 我们 的 效率 。",
        options = listOf(
            "Kēxué de shíjiān guǎnlǐ néng tígāo wǒmen de xiàolǜ .\n科学 的 时间 管理 能 提高 我们 的 效率 。",
            "Xīnxiān de shūcài shuǐguǒ néng bǔchōng réntǐ de yíngyǎng .\n新鲜 的 蔬菜 水果 能 补充 人体 的 营养 。",
            "Shūshì de yùndòng xiézi néng bǎohù pǎobù de shuāngjiǎo .\n舒适 的 运动 鞋子 能 保护 跑步 的 双脚 。"
        ),
        audioToSpeak = "科学的时间管理能提高我们的效率。"
    ),

    Exercise(
        id = "u68_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管理",
        targetPinyin = "guǎnlǐ",
        targetTranslation = "mengelola / manajemen",
        correctAnswer = "mengelola / manajemen",
        audioToSpeak = "管理",
        pictureOptions = listOf(
            PictureOption("u68_s3_p2_opt7_1", "mengelola / manajemen", "", R.drawable.art_work_office, true),
            PictureOption("u68_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u68_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u68_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u68_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola / manajemen",
        sentenceWithBlank = "管理 (________)",
        targetHanzi = "管理",
        targetPinyin = "guǎnlǐ",
        correctAnswer = "guanli",
        keyboardKeys = listOf("g", "u", "a", "n", "l", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "管理"
    ),

    Exercise(
        id = "u68_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penanggung jawab kegiatan sedang menjelaskan alur acara kepada tim.",
        targetHanzi = "活动 负责人 正在 向 大家 介绍 流程",
        targetPinyin = "Huódòng fùzérén zhèngzài xiàng dàjiā jièshào liúchéng",
        wordChips = listOf("活动:Huódòng", "负责人:fùzérén", "正在:zhèngzài", "向:xiàng", "大家:dàjiā", "介绍:jièshào", "流程:liúchéng"),
        correctAnswer = "活动,负责人,正在,向,大家,介绍,流程",
        audioToSpeak = "活动负责人正在向大家介绍流程。"
    ),

    Exercise(
        id = "u68_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s3_p2_m10_1", "分为", "fēnwéi", "dibagi menjadi"),
            MatchPairItem("u68_s3_p2_m10_2", "负责", "fùzé", "bertanggung jawab"),
            MatchPairItem("u68_s3_p2_m10_3", "负责人", "fùzérén", "penanggung jawab"),
            MatchPairItem("u68_s3_p2_m10_4", "管理", "guǎnlǐ", "mengelola")
        )
    )
)
