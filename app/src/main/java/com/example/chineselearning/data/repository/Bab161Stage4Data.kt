package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage4Part1Exercises = listOf(
    Exercise(
        id = "u161_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行为",
        targetPinyin = "xíngwéi",
        targetTranslation = "perilaku / tindakan",
        correctAnswer = "perilaku / tindakan",
        audioToSpeak = "行为",
        pictureOptions = listOf(
            PictureOption("u161_s4_p1_opt1_1", "perilaku / tindakan", "", R.drawable.art_etq_bow, true),
            PictureOption("u161_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u161_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u161_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u161_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有利",
        targetPinyin = "yǒulì",
        targetTranslation = "menguntungkan",
        correctAnswer = "menguntungkan",
        audioToSpeak = "有利",
        pictureOptions = listOf(
            PictureOption("u161_s4_p1_opt2_1", "menguntungkan", "", R.drawable.art_pos_up, true),
            PictureOption("u161_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u161_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u161_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u161_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s4_p1_m3_1", "行为", "xíngwéi", "perilaku / tindakan"),
            MatchPairItem("u161_s4_p1_m3_2", "有利", "yǒulì", "menguntungkan"),
            MatchPairItem("u161_s4_p1_m3_3", "预订", "yùdìng", "memesan / reservasi"),
            MatchPairItem("u161_s4_p1_m3_4", "占", "zhàn", "menempati / mencakup")
        )
    ),

    Exercise(
        id = "u161_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perilaku / tindakan",
        sentenceWithBlank = "行为 (________)",
        targetHanzi = "行为",
        targetPinyin = "xíngwéi",
        correctAnswer = "xingwei",
        keyboardKeys = listOf("x", "i", "n", "g", "w", "e", "y", "o", "u", "l", "d", "z"),
        audioToSpeak = "行为"
    ),

    Exercise(
        id = "u161_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menguntungkan",
        sentenceWithBlank = "有利 (________)",
        targetHanzi = "有利",
        targetPinyin = "yǒulì",
        correctAnswer = "youli",
        keyboardKeys = listOf("y", "o", "u", "l", "i", "x", "n", "g", "w", "e", "d", "z"),
        audioToSpeak = "有利"
    ),

    Exercise(
        id = "u161_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "理性 的 消费 行为 有助于 家庭 财务 健康 稳定 。",
        targetPinyin = "Lǐxìng de xiāofèi xíngwéi yǒuzhùyú jiātíng cáiwù jiànkāng wěndìng .",
        targetTranslation = "Perilaku konsumsi yang rasional membantu menjaga keuangan keluarga sehat dan stabil.",
        correctAnswer = "Lǐxìng de xiāofèi xíngwéi yǒuzhùyú jiātíng cáiwù jiànkāng wěndìng .\n理性 的 消费 行为 有助于 家庭 财务 健康 稳定 。",
        options = listOf(
            "Lǐxìng de xiāofèi xíngwéi yǒuzhùyú jiātíng cáiwù jiànkāng wěndìng .\n理性 的 消费 行为 有助于 家庭 财务 健康 稳定 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "理性的消费行为有助于家庭财务健康稳定。"
    ),

    Exercise(
        id = "u161_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "降低 贷款 利率 对 中小 企业 发展 非常 有利 。",
        targetPinyin = "Jiàngdī dàikuǎn lìlǜ duì zhōngxiǎo qǐyè fāzhǎn fēicháng yǒulì .",
        targetTranslation = "Penurunan suku bunga pinjaman sangat menguntungkan bagi perkembangan usaha kecil menengah.",
        correctAnswer = "Jiàngdī dàikuǎn lìlǜ duì zhōngxiǎo qǐyè fāzhǎn fēicháng yǒulì .\n降低 贷款 利率 对 中小 企业 发展 非常 有利 。",
        options = listOf(
            "Jiàngdī dàikuǎn lìlǜ duì zhōngxiǎo qǐyè fāzhǎn fēicháng yǒulì .\n降低 贷款 利率 对 中小 企业 发展 非常 有利 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "降低贷款利率对中小企业发展非常有利。"
    ),

    Exercise(
        id = "u161_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca cerah hari ini sangat menguntungkan bagi kelancaran acara luar ruang.",
        targetHanzi = "晴朗 的 天气 对 户外 活动 十分 有利 。",
        targetPinyin = "Qínglǎng de tiānqì duì hùwài huódòng shífēn yǒulì .",
        wordChips = listOf("晴朗:Qínglǎng", "的:de", "天气:tiānqì", "对:duì", "户外:hùwài", "活动:huódòng", "十分:shífēn", "有利:yǒulì", "。:."),
        correctAnswer = "晴朗,的,天气,对,户外,活动,十分,有利,。",
        illustrationRes = 0,
        audioToSpeak = "晴朗的天气对户外活动十分有利。"
    ),

    Exercise(
        id = "u161_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang harus bertanggung jawab atas perkataan dan perilakunya sendiri.",
        targetHanzi = "每个 人 都 应当 为 自己 的 行为 负责 。",
        targetPinyin = "Měigè rén dōu yīngdāng wèi zìjǐ de xíngwéi fùzé .",
        wordChips = listOf("每个:Měigè", "人:rén", "都:dōu", "应当:yīngdāng", "为:wèi", "自己:zìjǐ", "的:de", "行为:xíngwéi", "负责:fùzé", "。:."),
        correctAnswer = "每个,人,都,应当,为,自己,的,行为,负责,。",
        audioToSpeak = "每个人都应当为自己的行为负责。"
    ),

    Exercise(
        id = "u161_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana baru ini menciptakan kondisi yang menguntungkan bagi perdagangan ekspor.",
        targetHanzi = "新 方案 为 出口 贸易 创造 了 有利 条件 。",
        targetPinyin = "Xīn fāng'àn wèi chūkǒu màoyì chuàngzào le yǒulì tiáojiàn .",
        wordChips = listOf("新:Xīn", "方案:fāng'àn", "为:wèi", "出口:chūkǒu", "贸易:màoyì", "创造:chuàngzào", "了:le", "有利:yǒulì", "条件:tiáojiàn", "。:."),
        correctAnswer = "新,方案,为,出口,贸易,创造,了,有利,条件,。",
        audioToSpeak = "新方案为出口贸易创造了有利条件。"
    )
)

val bab161Stage4Part2Exercises = listOf(
    Exercise(
        id = "u161_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预订",
        targetPinyin = "yùdìng",
        targetTranslation = "memesan / reservasi",
        correctAnswer = "memesan / reservasi",
        audioToSpeak = "预订",
        pictureOptions = listOf(
            PictureOption("u161_s4_p2_opt1_1", "memesan / reservasi", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u161_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u161_s4_p2_opt1_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u161_s4_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u161_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占",
        targetPinyin = "zhàn",
        targetTranslation = "menempati / mencakup",
        correctAnswer = "menempati / mencakup",
        audioToSpeak = "占",
        pictureOptions = listOf(
            PictureOption("u161_s4_p2_opt2_1", "menempati / mencakup", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u161_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u161_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u161_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u161_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s4_p2_m3_1", "预订", "yùdìng", "memesan / reservasi"),
            MatchPairItem("u161_s4_p2_m3_2", "占", "zhàn", "menempati / mencakup"),
            MatchPairItem("u161_s4_p2_m3_3", "行为", "xíngwéi", "perilaku / tindakan"),
            MatchPairItem("u161_s4_p2_m3_4", "有利", "yǒulì", "menguntungkan")
        )
    ),

    Exercise(
        id = "u161_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memesan / reservasi",
        sentenceWithBlank = "预订 (________)",
        targetHanzi = "预订",
        targetPinyin = "yùdìng",
        correctAnswer = "yuding",
        keyboardKeys = listOf("y", "u", "d", "i", "n", "g", "z", "h", "a", "x", "w", "e"),
        audioToSpeak = "预订"
    ),

    Exercise(
        id = "u161_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempati / mencakup",
        sentenceWithBlank = "占 (________)",
        targetHanzi = "占",
        targetPinyin = "zhàn",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "y", "u", "d", "i", "g", "x", "w", "e"),
        audioToSpeak = "占"
    ),

    Exercise(
        id = "u161_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出差 之前 助理 已经 提前 预订 了 机票 和 酒店 。",
        targetPinyin = "Chūchāi zhīqián zhùlǐ yǐjīng tíqián yùdìng le jīpiào hé jiǔdiàn .",
        targetTranslation = "Sebelum dinas luar kota, asisten sudah memesan tiket pesawat dan hotel lebih awal.",
        correctAnswer = "Chūchāi zhīqián zhùlǐ yǐjīng tíqián yùdìng le jīpiào hé jiǔdiàn .\n出差 之前 助理 已经 提前 预订 了 机票 和 酒店 。",
        options = listOf(
            "Chūchāi zhīqián zhùlǐ yǐjīng tíqián yùdìng le jīpiào hé jiǔdiàn .\n出差 之前 助理 已经 提前 预订 了 机票 和 酒店 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "出差之前助理已经提前预订了机票和酒店。"
    ),

    Exercise(
        id = "u161_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 公司 总 预算 中 ， 研发 费用 占 了 三分之一 。",
        targetPinyin = "Zài gōngsī zǒng yùsuàn zhōng , yánfā fèiyòng zhàn le sānfēnzhīyī .",
        targetTranslation = "Dalam total anggaran perusahaan, biaya riset mencakup sepertiga bagian.",
        correctAnswer = "Zài gōngsī zǒng yùsuàn zhōng , yánfā fèiyòng zhàn le sānfēnzhīyī .\n在 公司 总 预算 中 ， 研发 费用 占 了 三分之一 。",
        options = listOf(
            "Zài gōngsī zǒng yùsuàn zhōng , yánfā fèiyòng zhàn le sānfēnzhīyī .\n在 公司 总 预算 中 ， 研发 费用 占 了 三分之一 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "在公司总预算中，研发费用占了三分之一。"
    ),

    Exercise(
        id = "u161_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap pesan ruang rapat lantai tiga lebih awal untuk presentasi besok.",
        targetHanzi = "请 提前 预订 明天 上午 的 会议室 。",
        targetPinyin = "Qǐng tíqián yùdìng míngtiān shàngwǔ de huìyìshì .",
        wordChips = listOf("请:Qǐng", "提前:tíqián", "预订:yùdìng", "明天:míngtiān", "上午:shàngwǔ", "的:de", "会议室:huìyìshì", "。:."),
        correctAnswer = "请,提前,预订,明天,上午,的,会议室,。",
        illustrationRes = 0,
        audioToSpeak = "请提前预订明天上午的会议室。"
    ),

    Exercise(
        id = "u161_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sudah memesan satu meja di restoran itu untuk menjamu tamu.",
        targetHanzi = "我们 已 在 餐厅 预订 了 靠 窗 座位 。",
        targetPinyin = "Wǒmen yǐ zài cāntīng yùdìng le kào chuāng zuòwèi .",
        wordChips = listOf("我们:Wǒmen", "已:yǐ", "在:zài", "餐厅:cāntīng", "预订:yùdìng", "了:le", "靠:kào", "窗:chuāng", "座位:zuòwèi", "。:."),
        correctAnswer = "我们,已,在,餐厅,预订,了,靠,窗,座位,。",
        audioToSpeak = "我们已在餐厅预订了靠窗座位。"
    ),

    Exercise(
        id = "u161_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penjualan daring saat ini mencakup lebih dari separuh total pendapatan toko.",
        targetHanzi = "线上 销售 目前 占 总 收入 的 一半 以上 。",
        targetPinyin = "Xiànshàng xiāoshòu mùqián zhàn zǒng shōurù de yíbàn yǐshàng .",
        wordChips = listOf("线上:Xiànshàng", "销售:xiāoshòu", "目前:mùqián", "占:zhàn", "总:zǒng", "收入:shōurù", "的:de", "一半:yíbàn", "以上:yǐshàng", "。:."),
        correctAnswer = "线上,销售,目前,占,总,收入,的,一半,以上,。",
        audioToSpeak = "线上销售目前占总收入的一半以上。"
    )
)
