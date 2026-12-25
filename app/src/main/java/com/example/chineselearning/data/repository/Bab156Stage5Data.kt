package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage5Part1Exercises = listOf(
    Exercise(
        id = "u156_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退休",
        targetPinyin = "tuìxiū",
        targetTranslation = "pensiun",
        correctAnswer = "pensiun",
        audioToSpeak = "退休",
        pictureOptions = listOf(
            PictureOption("u156_s5_p1_opt1_1", "pensiun", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u156_s5_p1_opt1_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u156_s5_p1_opt1_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u156_s5_p1_opt1_4", "wisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u156_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宣传",
        targetPinyin = "xuānchuán",
        targetTranslation = "mempromosikan / publikasi",
        correctAnswer = "mempromosikan / publikasi",
        audioToSpeak = "宣传",
        pictureOptions = listOf(
            PictureOption("u156_s5_p1_opt2_1", "mempromosikan / publikasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u156_s5_p1_opt2_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u156_s5_p1_opt2_3", "mata uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u156_s5_p1_opt2_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u156_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s5_p1_m3_1", "退休", "tuìxiū", "pensiun"),
            MatchPairItem("u156_s5_p1_m3_2", "宣传", "xuānchuán", "mempromosikan / publikasi"),
            MatchPairItem("u156_s5_p1_m3_3", "应用", "yìngyòng", "menerapkan / aplikasi"),
            MatchPairItem("u156_s5_p1_m3_4", "足够", "zúgòu", "cukup / memadai")
        )
    ),

    Exercise(
        id = "u156_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pensiun",
        sentenceWithBlank = "退休 (________)",
        targetHanzi = "退休",
        targetPinyin = "tuìxiū",
        correctAnswer = "tuixiu",
        keyboardKeys = listOf("t", "u", "i", "x", "a", "n", "c", "h", "y", "g", "o", "z"),
        audioToSpeak = "退休"
    ),

    Exercise(
        id = "u156_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempromosikan / publikasi",
        sentenceWithBlank = "宣传 (________)",
        targetHanzi = "宣传",
        targetPinyin = "xuānchuán",
        correctAnswer = "xuanchuan",
        keyboardKeys = listOf("x", "u", "a", "n", "c", "h", "t", "i", "y", "g", "o", "z"),
        audioToSpeak = "宣传"
    ),

    Exercise(
        id = "u156_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老 教授 退休 后 依然 热爱 写作 与 园艺 生活 。",
        targetPinyin = "Lǎo jiàoshòu tuìxiū hòu yīrán rè'ài xiězuò yǔ yuányì shēnghuó .",
        targetTranslation = "Setelah pensiun, profesor senior itu tetap menggemari kegiatan menulis dan berkebun.",
        correctAnswer = "Lǎo jiàoshòu tuìxiū hòu yīrán rè'ài xiězuò yǔ yuányì shēnghuó .\n老 教授 退休 后 依然 热爱 写作 与 园艺 生活 。",
        options = listOf(
            "Lǎo jiàoshòu tuìxiū hòu yīrán rè'ài xiězuò yǔ yuányì shēnghuó .\n老 教授 退休 后 依然 热爱 写作 与 园艺 生活 。",
            "Wǒmen měitiān wǎnshang bā diǎn kàn xīnwén .\n我们 每天 晚上 八 点 看 新闻 。",
            "Tā bǎ xīn mǎi de huā fàng zài le kètīng lǐ .\n她 把 新 买 的 花 放 在 了 客厅 里 。"
        ),
        audioToSpeak = "老教授退休后依然热爱写作与园艺生活。"
    ),

    Exercise(
        id = "u156_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "市场 团队 策划 了 一 场 创意 十足 的 品牌 宣传 活动 。",
        targetPinyin = "Shìchǎng tuánduì cèhuà le yì chǎng chuàngyì shízú de pǐnpái xuānchuán huódòng .",
        targetTranslation = "Tim pemasaran merancang sebuah kampanye promosi merek yang penuh kreativitas.",
        correctAnswer = "Shìchǎng tuánduì cèhuà le yì chǎng chuàngyì shízú de pǐnpái xuānchuán huódòng .\n市场 团队 策划 了 一 场 创意 十足 的 品牌 宣传 活动 。",
        options = listOf(
            "Shìchǎng tuánduì cèhuà le yì chǎng chuàngyì shízú de pǐnpái xuānchuán huódòng .\n市场 团队 策划 了 一 场 创意 十足 的 品牌 宣传 活动 。",
            "Zhōumò wǒ dǎsuàn hé jiārén qù jiāowài yěcān .\n周末 我 打算 和 家人 去 郊外 野餐 。",
            "Lǎoshī shuō míngtiān de kè gǎi zài xiàwǔ shàng .\n老师 说 明天 的 课 改 在 下午 上 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "市场团队策划了一场创意十足的品牌宣传活动。"
    ),

    Exercise(
        id = "u156_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melalui publikasi media daring, semakin banyak orang mengenal produk ramah lingkungan ini.",
        targetHanzi = "通过 网络 宣传 ， 更 多 人 了解 了 这 款 环保 产品 。",
        targetPinyin = "Tōngguò wǎngluò xuānchuán , gèng duō rén liǎojiě le zhè kuǎn huánbǎo chǎnpǐn .",
        wordChips = listOf("通过:Tōngguò", "网络:wǎngluò", "宣传:xuānchuán", "，:,", "更:gèng", "多:duō", "人:rén", "了解:liǎojiě", "了:le", "这:zhè", "款:kuǎn", "环保:huánbǎo", "产品:chǎnpǐn", "。:."),
        correctAnswer = "通过,网络,宣传,，,更,多,人,了解,了,这,款,环保,产品,。",
        illustrationRes = 0,
        audioToSpeak = "通过网络宣传，更多人了解了这款环保产品。"
    ),

    Exercise(
        id = "u156_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek saya berencana berkeliling mengunjungi berbagai kota bersejarah setelah pensiun.",
        targetHanzi = "爷爷 退休 后 打算 去 各 地 旅游 看看 。",
        targetPinyin = "Yéye tuìxiū hòu dǎsuàn qù gè dì lǚyóu kànkan .",
        wordChips = listOf("爷爷:Yéye", "退休:tuìxiū", "后:hòu", "打算:dǎsuàn", "去:qù", "各:gè", "地:dì", "旅游:lǚyóu", "看看:kànkan", "。:."),
        correctAnswer = "爷爷,退休,后,打算,去,各,地,旅游,看看,。",
        audioToSpeak = "爷爷退休后打算去各地旅游看看。"
    ),

    Exercise(
        id = "u156_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Departemen promosi sedang menyiapkan brosur untuk pameran karier minggu depan.",
        targetHanzi = "宣传 部门 正在 准备 招聘会 的 介绍 手册 。",
        targetPinyin = "Xuānchuán bùmén zhèngzài zhǔnbèi zhāopìnhuì de jièshào shǒucè .",
        wordChips = listOf("宣传:Xuānchuán", "部门:bùmén", "正在:zhèngzài", "准备:zhǔnbèi", "招聘会:zhāopìnhuì", "的:de", "介绍:jièshào", "手册:shǒucè", "。:."),
        correctAnswer = "宣传,部门,正在,准备,招聘会,的,介绍,手册,。",
        audioToSpeak = "宣传部门正在准备招聘会的介绍手册。"
    )
)

val bab156Stage5Part2Exercises = listOf(
    Exercise(
        id = "u156_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应用",
        targetPinyin = "yìngyòng",
        targetTranslation = "menerapkan / aplikasi",
        correctAnswer = "menerapkan / aplikasi",
        audioToSpeak = "应用",
        pictureOptions = listOf(
            PictureOption("u156_s5_p2_opt1_1", "menerapkan / aplikasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u156_s5_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u156_s5_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u156_s5_p2_opt1_4", "kalender", "", R.drawable.art_cal_today, false)
        )
    ),

    Exercise(
        id = "u156_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足够",
        targetPinyin = "zúgòu",
        targetTranslation = "cukup / memadai",
        correctAnswer = "cukup / memadai",
        audioToSpeak = "足够",
        pictureOptions = listOf(
            PictureOption("u156_s5_p2_opt2_1", "cukup / memadai", "", R.drawable.art_eval_trophy, true),
            PictureOption("u156_s5_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u156_s5_p2_opt2_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u156_s5_p2_opt2_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u156_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s5_p2_m3_1", "应用", "yìngyòng", "menerapkan / aplikasi"),
            MatchPairItem("u156_s5_p2_m3_2", "足够", "zúgòu", "cukup / memadai"),
            MatchPairItem("u156_s5_p2_m3_3", "退休", "tuìxiū", "pensiun"),
            MatchPairItem("u156_s5_p2_m3_4", "宣传", "xuānchuán", "mempromosikan / publikasi")
        )
    ),

    Exercise(
        id = "u156_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan / aplikasi",
        sentenceWithBlank = "应用 (________)",
        targetHanzi = "应用",
        targetPinyin = "yìngyòng",
        correctAnswer = "yingyong",
        keyboardKeys = listOf("y", "i", "n", "g", "o", "z", "u", "t", "x", "a", "c", "h"),
        audioToSpeak = "应用"
    ),

    Exercise(
        id = "u156_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / memadai",
        sentenceWithBlank = "足够 (________)",
        targetHanzi = "足够",
        targetPinyin = "zúgòu",
        correctAnswer = "zugou",
        keyboardKeys = listOf("z", "u", "g", "o", "y", "i", "n", "t", "x", "a", "c", "h"),
        audioToSpeak = "足够"
    ),

    Exercise(
        id = "u156_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工 智能 技术 已经 广泛 应用 于 医疗 与 教育 领域 。",
        targetPinyin = "Réngōng zhìnéng jìshù yǐjīng guǎngfàn yìngyòng yú yīliáo yǔ jiàoyù lǐngyù .",
        targetTranslation = "Teknologi kecerdasan buatan sudah diterapkan secara luas di bidang medis dan pendidikan.",
        correctAnswer = "Réngōng zhìnéng jìshù yǐjīng guǎngfàn yìngyòng yú yīliáo yǔ jiàoyù lǐngyù .\n人工 智能 技术 已经 广泛 应用 于 医疗 与 教育 领域 。",
        options = listOf(
            "Réngōng zhìnéng jìshù yǐjīng guǎngfàn yìngyòng yú yīliáo yǔ jiàoyù lǐngyù .\n人工 智能 技术 已经 广泛 应用 于 医疗 与 教育 领域 。",
            "Wǒ jīntiān zǎoshang qí zìxíngchē qù gōngsī .\n我 今天 早上 骑 自行车 去 公司 。",
            "Nǎinai zài huāyuán lǐ zhòng le hěn duō méiguī .\n奶奶 在 花园 里 种 了 很 多 玫瑰 。"
        ),
        audioToSpeak = "人工智能技术已经广泛应用于医疗与教育领域。"
    ),

    Exercise(
        id = "u156_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 确保 项目 启动 前 准备 了 足够 的 资金 和 人员 。",
        targetPinyin = "Qǐng quèbǎo xiàngmù qǐdòng qián zhǔnbèi le zúgòu de zījīn hé rényuán .",
        targetTranslation = "Harap pastikan dana dan personel yang memadai telah disiapkan sebelum proyek dimulai.",
        correctAnswer = "Qǐng quèbǎo xiàngmù qǐdòng qián zhǔnbèi le zúgòu de zījīn hé rényuán .\n请 确保 项目 启动 前 准备 了 足够 的 资金 和 人员 。",
        options = listOf(
            "Qǐng quèbǎo xiàngmù qǐdòng qián zhǔnbèi le zúgòu de zījīn hé rényuán .\n请 确保 项目 启动 前 准备 了 足够 的 资金 和 人员 。",
            "Wǒmen xīngqīwǔ wǎnshang qù kàn yì chǎng yīnyuèhuì .\n我们 星期五 晚上 去 看 一 场 音乐会 。",
            "Zhè bēi níngméngchá fàng diǎnr bīngkuài gèng hǎohē .\n这 杯 柠檬茶 放 点儿 冰块 更 好喝 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "请确保项目启动前准备了足够的资金和人员。"
    ),

    Exercise(
        id = "u156_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita masih memiliki cukup waktu untuk menyempurnakan presentasi lamaran ini.",
        targetHanzi = "我们 还 有 足够 时间 完善 这 份 方案 。",
        targetPinyin = "Wǒmen hái yǒu zúgòu shíjiān wánshàn zhè fèn fāng'àn .",
        wordChips = listOf("我们:Wǒmen", "还:hái", "有:yǒu", "足够:zúgòu", "时间:shíjiān", "完善:wánshàn", "这:zhè", "份:fèn", "方案:fāng'àn", "。:."),
        correctAnswer = "我们,还,有,足够,时间,完善,这,份,方案,。",
        illustrationRes = 0,
        audioToSpeak = "我们还有足够时间完善这份方案。"
    ),

    Exercise(
        id = "u156_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menerapkan ilmu yang dipelajari di kelas ke dalam pekerjaan nyata.",
        targetHanzi = "要 把 课堂 知识 应用 到 实际 工作 中 。",
        targetPinyin = "Yào bǎ kètáng zhīshi yìngyòng dào shíjì gōngzuò zhōng .",
        wordChips = listOf("要:Yào", "把:bǎ", "课堂:kètáng", "知识:zhīshi", "应用:yìngyòng", "到:dào", "实际:shíjì", "工作:gōngzuò", "中:zhōng", "。:."),
        correctAnswer = "要,把,课堂,知识,应用,到,实际,工作,中,。",
        audioToSpeak = "要把课堂知识应用到实际工作中。"
    ),

    Exercise(
        id = "u156_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan persiapan yang cukup, ia menghadiri wawancara kerja dengan penuh percaya diri.",
        targetHanzi = "做好 足够 准备 后 ， 她 自信 地 参加 面试 。",
        targetPinyin = "Zuòhǎo zúgòu zhǔnbèi hòu , tā zìxìn de cānjiā miànshì .",
        wordChips = listOf("做好:Zuòhǎo", "足够:zúgòu", "准备:zhǔnbèi", "后:hòu", "，:,", "她:tā", "自信:zìxìn", "地:de", "参加:cānjiā", "面试:miànshì", "。:."),
        correctAnswer = "做好,足够,准备,后,，,她,自信,地,参加,面试,。",
        audioToSpeak = "做好足够准备后，她自信地参加面试。"
    )
)
