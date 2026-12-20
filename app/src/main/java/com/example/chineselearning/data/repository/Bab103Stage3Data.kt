package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage3Part1Exercises = listOf(
    Exercise(
        id = "u103_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "否则",
        targetPinyin = "fǒuzé",
        targetTranslation = "jika tidak / kalau tidak",
        correctAnswer = "jika tidak / kalau tidak",
        audioToSpeak = "否则",
        pictureOptions = listOf(
            PictureOption("u103_s3_p1_opt1_1", "jika tidak / kalau tidak", "", R.drawable.art_log_question, true),
            PictureOption("u103_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u103_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u103_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u103_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus segera berangkat sekarang, jika tidak kita akan terjebak macet jam pulang kerja.",
        targetHanzi = "我们 必须 现在 就 出发 ， 否则 会 赶上 晚高峰 。",
        targetPinyin = "Wǒmen bìxū xiànzài jiù chūfā , fǒuzé huì gǎnshàng wǎngāofēng .",
        wordChips = listOf("我们:Wǒmen", "必须:bìxū", "现在:xiànzài", "就:jiù", "出发:chūfā", "，:,", "否则:fǒuzé", "会:huì", "赶上:gǎnshàng", "晚高峰:wǎngāofēng", "。:."),
        correctAnswer = "我们,必须,现在,就,出发,，,否则,会,赶上,晚高峰,。",
        audioToSpeak = "我们必须现在就出发，否则会赶上晚高峰。"
    ),

    Exercise(
        id = "u103_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s3_p1_m3_1", "否则", "fǒuzé", "jika tidak"),
            MatchPairItem("u103_s3_p1_m3_2", "管", "guǎn", "mengelola / mengurus"),
            MatchPairItem("u103_s3_p1_m3_3", "备份", "bèifèn", "mencadangkan data"),
            MatchPairItem("u103_s3_p1_m3_4", "管理", "guǎnlǐ", "manajemen")
        )
    ),

    Exercise(
        id = "u103_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika tidak / kalau tidak",
        sentenceWithBlank = "否则 (________)",
        targetHanzi = "否则",
        targetPinyin = "fǒuzé",
        correctAnswer = "fouze",
        keyboardKeys = listOf("f", "o", "u", "z", "e", "a", "i", "n", "g", "b", "d", "s"),
        audioToSpeak = "否则"
    ),

    Exercise(
        id = "u103_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anggota tim harus mengelola jadwal tugasnya sendiri dengan penuh tanggung jawab.",
        targetHanzi = "每 个 成员 都 要 管 好 自己 负责 的 模块 。",
        targetPinyin = "Měi ge chéngyuán dōu yào guǎn hǎo zìjǐ fùzé de mókuài .",
        wordChips = listOf("每:Měi", "个:ge", "成员:chéngyuán", "都:dōu", "要:yào", "管:guǎn", "好:hǎo", "自己:zìjǐ", "负责:fùzé", "的:de", "模块:mókuài", "。:."),
        correctAnswer = "每,个,成员,都,要,管,好,自己,负责,的,模块,。",
        illustrationRes = 0,
        audioToSpeak = "每个成员都要管好自己负责的模块。"
    ),

    Exercise(
        id = "u103_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "重要 数据 请 及时 备份 ， 否则 丢失 后 难以 恢复 。",
        targetPinyin = "Zhòngyào shùjù qǐng jíshí bèifèn , fǒuzé diūshī hòu nányǐ huīfù .",
        targetTranslation = "Data penting harap segera dicadangkan, jika tidak akan sulit dipulihkan bila hilang.",
        correctAnswer = "Zhòngyào shùjù qǐng jíshí bèifèn , fǒuzé diūshī hòu nányǐ huīfù .\n重要 数据 请 及时 备份 ， 否则 丢失 后 难以 恢复 。",
        options = listOf(
            "Zhòngyào shùjù qǐng jíshí bèifèn , fǒuzé diūshī hòu nányǐ huīfù .\n重要 数据 请 及时 备份 ， 否则 丢失 后 难以 恢复 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "重要数据请及时备份，否则丢失后难以恢复。"
    ),

    Exercise(
        id = "u103_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管",
        targetPinyin = "guǎn",
        targetTranslation = "mengelola / mengurus",
        correctAnswer = "mengelola / mengurus",
        audioToSpeak = "管",
        pictureOptions = listOf(
            PictureOption("u103_s3_p1_opt7_1", "mengelola / mengurus", "", R.drawable.art_work_office, true),
            PictureOption("u103_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u103_s3_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u103_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u103_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola / mengurus",
        sentenceWithBlank = "管 (________)",
        targetHanzi = "管",
        targetPinyin = "guǎn",
        correctAnswer = "guan",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "b", "d", "h", "s", "t"),
        audioToSpeak = "管"
    ),

    Exercise(
        id = "u103_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagian logistik di kantor kami diurus dengan sangat teliti oleh manajer senior.",
        targetHanzi = "公司 的 后勤 事务 由 经验 丰富 的 经理 管 。",
        targetPinyin = "Gōngsī de hòuqín shìwù yóu jīngyàn fēngfù de jīnglǐ guǎn .",
        wordChips = listOf("公司:Gōngsī", "的:de", "后勤:hòuqín", "事务:shìwù", "由:yóu", "经验:jīngyàn", "丰富:fēngfù", "的:de", "经理:jīnglǐ", "管:guǎn", "。:."),
        correctAnswer = "公司,的,后勤,事务,由,经验,丰富,的,经理,管,。",
        audioToSpeak = "公司的后勤事务由经验丰富的经理管。"
    ),

    Exercise(
        id = "u103_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s3_p1_m10_1", "否则", "fǒuzé", "kalau tidak begitu"),
            MatchPairItem("u103_s3_p1_m10_2", "管", "guǎn", "menangani / peduli"),
            MatchPairItem("u103_s3_p1_m10_3", "负责", "fùzé", "bertanggung jawab"),
            MatchPairItem("u103_s3_p1_m10_4", "恢复", "huīfù", "memulihkan")
        )
    )
)

val bab103Stage3Part2Exercises = listOf(
    Exercise(
        id = "u103_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即使",
        targetPinyin = "jíshǐ",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即使",
        pictureOptions = listOf(
            PictureOption("u103_s3_p2_opt1_1", "meskipun / sekalipun", "", R.drawable.art_weather_rain, true),
            PictureOption("u103_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u103_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u103_s3_p2_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u103_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekalipun hari ini turun hujan deras, kegiatan sukarelawan tetap dilaksanakan sesuai rencana.",
        targetHanzi = "即使 今天 下 大雨 ， 志愿 活动 也 照常 举行 。",
        targetPinyin = "Jíshǐ jīntiān xià dàyǔ , zhìyuàn huódòng yě zhàocháng jǔxíng .",
        wordChips = listOf("即使:Jíshǐ", "今天:jīntiān", "下:xià", "大雨:dàyǔ", "，:,", "志愿:zhìyuàn", "活动:huódòng", "也:yě", "照常:zhàocháng", "举行:jǔxíng", "。:."),
        correctAnswer = "即使,今天,下,大雨,，,志愿,活动,也,照常,举行,。",
        audioToSpeak = "即使今天下大雨，志愿活动也照常举行。"
    ),

    Exercise(
        id = "u103_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s3_p2_m3_1", "即使", "jíshǐ", "sekalipun / walau"),
            MatchPairItem("u103_s3_p2_m3_2", "既", "jì", "baik ... maupun ..."),
            MatchPairItem("u103_s3_p2_m3_3", "照常", "zhàocháng", "seperti biasa"),
            MatchPairItem("u103_s3_p2_m3_4", "兼顾", "jiāngù", "menyeimbangkan keduanya")
        )
    ),

    Exercise(
        id = "u103_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meskipun / sekalipun",
        sentenceWithBlank = "即使 (________)",
        targetHanzi = "即使",
        targetPinyin = "jíshǐ",
        correctAnswer = "jishi",
        keyboardKeys = listOf("j", "i", "s", "h", "a", "e", "o", "u", "n", "g", "b", "d"),
        audioToSpeak = "即使"
    ),

    Exercise(
        id = "u103_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desain arsitektur ini memadukan keindahan estetika sekaligus fungsionalitas yang tinggi.",
        targetHanzi = "这座 建筑 设计 既 美观 大方 ， 又 非常 实用 。",
        targetPinyin = "Zhèzuò jiànzhù shèjì jì měiguān dàfāng , yòu fēicháng shíyòng .",
        wordChips = listOf("这座:Zhèzuò", "建筑:jiànzhù", "设计:shèjì", "既:jì", "美观:měiguān", "大方:dàfāng", "，:,", "又:yòu", "非常:fēicháng", "实用:shíyòng", "。:."),
        correctAnswer = "这座,建筑,设计,既,美观,大方,，,又,非常,实用,。",
        illustrationRes = 0,
        audioToSpeak = "这座建筑设计既美观大方，又非常实用。"
    ),

    Exercise(
        id = "u103_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即使 只有 百分之一 的 希望 ， 我们 也 要 尽全力 。",
        targetPinyin = "Jíshǐ zhǐyǒu bǎifēnzhīyī de xīwàng , wǒmen yě yào jìnquánlì .",
        targetTranslation = "Sekalipun hanya ada satu persen harapan, kita tetap harus berusaha sekuat tenaga.",
        correctAnswer = "Jíshǐ zhǐyǒu bǎifēnzhīyī de xīwàng , wǒmen yě yào jìnquánlì .\n即使 只有 百分之一 的 希望 ， 我们 也 要 尽全力 。",
        options = listOf(
            "Jíshǐ zhǐyǒu bǎifēnzhīyī de xīwàng , wǒmen yě yào jìnquánlì .\n即使 只有 百分之一 的 希望 ， 我们 也 要 尽全力 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "即使只有百分之一的希望，我们也要尽全力。"
    ),

    Exercise(
        id = "u103_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "既",
        targetPinyin = "jì",
        targetTranslation = "baik ... maupun ...",
        correctAnswer = "baik ... maupun ...",
        audioToSpeak = "既",
        pictureOptions = listOf(
            PictureOption("u103_s3_p2_opt7_1", "baik ... maupun ...", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u103_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u103_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u103_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baik ... maupun ...",
        sentenceWithBlank = "既 (________)",
        targetHanzi = "既",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "既"
    ),

    Exercise(
        id = "u103_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berolahraga rutin baik menyehatkan tubuh maupun membantu meredakan tekanan pekerjaan.",
        targetHanzi = "规律 运动 既 能 强健 体魄 ， 又 能 缓解 压力 。",
        targetPinyin = "Guīlǜ yùndòng jì néng qiángjiàn tǐpò , yòu néng huǎnjiě yālì .",
        wordChips = listOf("规律:Guīlǜ", "运动:yùndòng", "既:jì", "能:néng", "强健:qiángjiàn", "体魄:tǐpò", "，:,", "又:yòu", "能:néng", "缓解:huǎnjiě", "压力:yālì", "。:."),
        correctAnswer = "规律,运动,既,能,强健,体魄,，,又,能,缓解,压力,。",
        audioToSpeak = "规律运动既能强健体魄，又能缓解压力。"
    ),

    Exercise(
        id = "u103_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s3_p2_m10_1", "即使", "jíshǐ", "andaipun"),
            MatchPairItem("u103_s3_p2_m10_2", "既", "jì", "sekaligus / keduanya"),
            MatchPairItem("u103_s3_p2_m10_3", "希望", "xīwàng", "harapan"),
            MatchPairItem("u103_s3_p2_m10_4", "缓解", "huǎnjiě", "meredakan")
        )
    )
)
