package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage4Part1Exercises = listOf(
    Exercise(
        id = "u157_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配合",
        targetPinyin = "pèihé",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "配合",
        pictureOptions = listOf(
            PictureOption("u157_s4_p1_opt1_1", "berkoordinasi", "", R.drawable.art_two_friends, true),
            PictureOption("u157_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u157_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u157_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u157_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实践",
        targetPinyin = "shíjiàn",
        targetTranslation = "mempraktikkan / praktik",
        correctAnswer = "mempraktikkan / praktik",
        audioToSpeak = "实践",
        pictureOptions = listOf(
            PictureOption("u157_s4_p1_opt2_1", "mempraktikkan / praktik", "", R.drawable.art_edu_study, true),
            PictureOption("u157_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u157_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u157_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u157_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s4_p1_m3_1", "配合", "pèihé", "berkoordinasi"),
            MatchPairItem("u157_s4_p1_m3_2", "实践", "shíjiàn", "mempraktikkan / praktik"),
            MatchPairItem("u157_s4_p1_m3_3", "实习", "shíxí", "magang"),
            MatchPairItem("u157_s4_p1_m3_4", "所", "suǒ", "satuan lembaga / kantor")
        )
    ),

    Exercise(
        id = "u157_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkoordinasi",
        sentenceWithBlank = "配合 (________)",
        targetHanzi = "配合",
        targetPinyin = "pèihé",
        correctAnswer = "peihe",
        keyboardKeys = listOf("p", "e", "i", "h", "s", "j", "a", "n", "x", "u", "o", "t"),
        audioToSpeak = "配合"
    ),

    Exercise(
        id = "u157_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempraktikkan / praktik",
        sentenceWithBlank = "实践 (________)",
        targetHanzi = "实践",
        targetPinyin = "shíjiàn",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "p", "e", "x", "u", "o", "t"),
        audioToSpeak = "实践"
    ),

    Exercise(
        id = "u157_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 大家 的 密切 配合 下 ， 活动 取得 了 圆满 成功 。",
        targetPinyin = "Zài dàjiā de mìqiè pèihé xià , huódòng qǔdé le yuánmǎn chénggōng .",
        targetTranslation = "Berkat koordinasi erat semua pihak, acara ini meraih kesuksesan penuh.",
        correctAnswer = "Zài dàjiā de mìqiè pèihé xià , huódòng qǔdé le yuánmǎn chénggōng .\n在 大家 的 密切 配合 下 ， 活动 取得 了 圆满 成功 。",
        options = listOf(
            "Zài dàjiā de mìqiè pèihé xià , huódòng qǔdé le yuánmǎn chénggōng .\n在 大家 的 密切 配合 下 ， 活动 取得 了 圆满 成功 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "在大家的密切配合下，活动取得了圆满成功。"
    ),

    Exercise(
        id = "u157_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "纸上谈兵 不如 亲身 实践 来 得 深刻 。",
        targetPinyin = "Zhǐshàngtánbīng bùrú qīnshēn shíjiàn lái de shēnkè .",
        targetTranslation = "Hanya berteori di atas kertas tidak sebanding dengan praktik langsung yang mendalam.",
        correctAnswer = "Zhǐshàngtánbīng bùrú qīnshēn shíjiàn lái de shēnkè .\n纸上谈兵 不如 亲身 实践 来 得 深刻 。",
        options = listOf(
            "Zhǐshàngtánbīng bùrú qīnshēn shíjiàn lái de shēnkè .\n纸上谈兵 不如 亲身 实践 来 得 深刻 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "纸上谈兵不如亲身实践来得深刻。"
    ),

    Exercise(
        id = "u157_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih kepada seluruh rekan atas dukungan dan koordinasi aktifnya.",
        targetHanzi = "感谢 各位 同事 的 积极 配合 。",
        targetPinyin = "Gǎnxiè gèwèi tóngshì de jījí pèihé .",
        wordChips = listOf("感谢:Gǎnxiè", "各位:gèwèi", "同事:tóngshì", "的:de", "积极:jījí", "配合:pèihé", "。:."),
        correctAnswer = "感谢,各位,同事,的,积极,配合,。",
        illustrationRes = 0,
        audioToSpeak = "感谢各位同事的积极配合。"
    ),

    Exercise(
        id = "u157_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim desain dan tim teknik berkoordinasi sangat serasi pada peluncuran ini.",
        targetHanzi = "设计 组 与 技术 组 配合 得 非常 默契 。",
        targetPinyin = "Shèjì zǔ yǔ jìshù zǔ pèihé de fēicháng mòqì .",
        wordChips = listOf("设计:Shèjì", "组:zǔ", "与:yǔ", "技术:jìshù", "组:zǔ", "配合:pèihé", "得:de", "非常:fēicháng", "默契:mòqì", "。:."),
        correctAnswer = "设计,组,与,技术,组,配合,得,非常,默契,。",
        audioToSpeak = "设计组与技术组配合得非常默契。"
    ),

    Exercise(
        id = "u157_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gagasan yang baik harus diuji melalui praktik nyata di lapangan.",
        targetHanzi = "好 的 想法 需要 通过 实践 来 检验 。",
        targetPinyin = "Hǎo de xiǎngfǎ xūyào tōngguò shíjiàn lái jiǎnyàn .",
        wordChips = listOf("好:Hǎo", "的:de", "想法:xiǎngfǎ", "需要:xūyào", "通过:tōngguò", "实践:shíjiàn", "来:lái", "检验:jiǎnyàn", "。:."),
        correctAnswer = "好,的,想法,需要,通过,实践,来,检验,。",
        audioToSpeak = "好的想法需要通过实践来检验。"
    )
)

val bab157Stage4Part2Exercises = listOf(
    Exercise(
        id = "u157_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实习",
        targetPinyin = "shíxí",
        targetTranslation = "magang",
        correctAnswer = "magang",
        audioToSpeak = "实习",
        pictureOptions = listOf(
            PictureOption("u157_s4_p2_opt1_1", "magang", "", R.drawable.art_person_murid, true),
            PictureOption("u157_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u157_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u157_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u157_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        targetTranslation = "satuan lembaga / kantor",
        correctAnswer = "satuan lembaga / kantor",
        audioToSpeak = "所",
        pictureOptions = listOf(
            PictureOption("u157_s4_p2_opt2_1", "satuan lembaga / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u157_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u157_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u157_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u157_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s4_p2_m3_1", "实习", "shíxí", "magang"),
            MatchPairItem("u157_s4_p2_m3_2", "所", "suǒ", "satuan lembaga / kantor"),
            MatchPairItem("u157_s4_p2_m3_3", "配合", "pèihé", "berkoordinasi"),
            MatchPairItem("u157_s4_p2_m3_4", "实践", "shíjiàn", "mempraktikkan / praktik")
        )
    ),

    Exercise(
        id = "u157_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "magang",
        sentenceWithBlank = "实习 (________)",
        targetHanzi = "实习",
        targetPinyin = "shíxí",
        correctAnswer = "shixi",
        keyboardKeys = listOf("s", "h", "i", "x", "u", "o", "p", "e", "j", "a", "n", "t"),
        audioToSpeak = "实习"
    ),

    Exercise(
        id = "u157_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan lembaga / kantor",
        sentenceWithBlank = "所 (________)",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "h", "i", "x", "p", "e", "j", "a", "n", "t"),
        audioToSpeak = "所"
    ),

    Exercise(
        id = "u157_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暑假 期间 她 在 一 家 知名 互联网 公司 实习 。",
        targetPinyin = "Shǔjià qījiān tā zài yì jiā zhīmíng hùliánwǎng gōngsī shíxí .",
        targetTranslation = "Selama liburan musim panas ia magang di sebuah perusahaan internet ternama.",
        correctAnswer = "Shǔjià qījiān tā zài yì jiā zhīmíng hùliánwǎng gōngsī shíxí .\n暑假 期间 她 在 一 家 知名 互联网 公司 实习 。",
        options = listOf(
            "Shǔjià qījiān tā zài yì jiā zhīmíng hùliánwǎng gōngsī shíxí .\n暑假 期间 她 在 一 家 知名 互联网 公司 实习 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "暑假期间她在一家知名互联网公司实习。"
    ),

    Exercise(
        id = "u157_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 所 研究 机构 每年 培养 大量 优秀 科研 人才 。",
        targetPinyin = "Zhè suǒ yánjiū jīgòu měinián péiyǎng dàliàng yōuxiù kēyán réncái .",
        targetTranslation = "Lembaga penelitian ini setiap tahun membina banyak talenta riset unggul.",
        correctAnswer = "Zhè suǒ yánjiū jīgòu měinián péiyǎng dàliàng yōuxiù kēyán réncái .\n这 所 研究 机构 每年 培养 大量 优秀 科研 人才 。",
        options = listOf(
            "Zhè suǒ yánjiū jīgòu měinián péiyǎng dàliàng yōuxiù kēyán réncái .\n这 所 研究 机构 每年 培养 大量 优秀 科研 人才 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这所研究机构每年培养大量优秀科研人才。"
    ),

    Exercise(
        id = "u157_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiga bulan masa magang membuatnya cepat memahami alur kerja nyata.",
        targetHanzi = "三 个 月 的 实习 让 他 收获 颇丰 。",
        targetPinyin = "Sān ge yuè de shíxí ràng tā shōuhuò pōfēng .",
        wordChips = listOf("三:Sān", "个:ge", "月:yuè", "的:de", "实习:shíxí", "让:ràng", "他:tā", "收获:shōuhuò", "颇丰:pōfēng", "。:."),
        correctAnswer = "三,个,月,的,实习,让,他,收获,颇丰,。",
        illustrationRes = 0,
        audioToSpeak = "三个月的实习让他收获颇丰。"
    ),

    Exercise(
        id = "u157_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para mahasiswa magang itu bekerja dengan sangat rajin dan antusias.",
        targetHanzi = "这 几 位 实习 生 工作 非常 认真 踏实 。",
        targetPinyin = "Zhè jǐ wèi shíxí shēng gōngzuò fēicháng rènzhēn tāshi .",
        wordChips = listOf("这:Zhè", "几:jǐ", "位:wèi", "实习:shíxí", "生:shēng", "工作:gōngzuò", "非常:fēicháng", "认真:rènzhēn", "踏实:tāshi", "。:."),
        correctAnswer = "这,几,位,实习,生,工作,非常,认真,踏实,。",
        audioToSpeak = "这几位实习生工作非常认真踏实。"
    ),

    Exercise(
        id = "u157_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kantor pengacara ini menyediakan layanan konsultasi hukum bagi perusahaan rintisan.",
        targetHanzi = "这 所 律师 事务所 服务 很 多 创业 公司 。",
        targetPinyin = "Zhè suǒ lǜshī shìwùsuǒ fúwù hěn duō chuàngyè gōngsī .",
        wordChips = listOf("这:Zhè", "所:suǒ", "律师:lǜshī", "事务所:shìwùsuǒ", "服务:fúwù", "很:hěn", "多:duō", "创业:chuàngyè", "公司:gōngsī", "。:."),
        correctAnswer = "这,所,律师,事务所,服务,很,多,创业,公司,。",
        audioToSpeak = "这所律师事务所服务很多创业公司。"
    )
)
