package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 79: Sains, Eksperimen & Inovasi Teknologi - STAGE 2
// =========================================================================

val bab79Stage2Part1Exercises = listOf(
    Exercise(
        id = "u79_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挂",
        targetPinyin = "guà",
        targetTranslation = "menggantung",
        correctAnswer = "menggantung",
        audioToSpeak = "挂",
        pictureOptions = listOf(
            PictureOption("u79_s2_p1_opt1_1", "menggantung", "", R.drawable.art_hobby_painting, true),
            PictureOption("u79_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u79_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u79_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u79_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding laboratorium terpasang sebuah peta langit berbintang yang besar.",
        targetHanzi = "实验室 的 墙 上 挂着 一幅 巨大 的 星空图",
        targetPinyin = "Shíyànshì de qiáng shang guàzhe yìfú jùdà de xīngkōngtú",
        wordChips = listOf("实验室:Shíyànshì", "的:de", "墙:qiáng", "上:shang", "挂着:guàzhe", "一幅:yìfú", "巨大:jùdà", "的:de", "星空图:xīngkōngtú"),
        correctAnswer = "实验室,的,墙,上,挂着,一幅,巨大,的,星空图",
        audioToSpeak = "实验室的墙上挂着一幅巨大的星空图。"
    ),

    Exercise(
        id = "u79_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s2_p1_m3_1", "挂", "guà", "menggantung"),
            MatchPairItem("u79_s2_p1_m3_2", "基本上", "jīběnshàng", "pada dasarnya"),
            MatchPairItem("u79_s2_p1_m3_3", "墙上", "qiángshang", "di dinding"),
            MatchPairItem("u79_s2_p1_m3_4", "完成", "wánchéng", "selesai / menuntaskan")
        )
    ),

    Exercise(
        id = "u79_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantung",
        sentenceWithBlank = "挂 (________)",
        targetHanzi = "挂",
        targetPinyin = "guà",
        correctAnswer = "gua",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "挂"
    ),

    Exercise(
        id = "u79_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahap uji coba pertama perangkat baru ini pada dasarnya sudah selesai.",
        targetHanzi = "新 设备 的 第一 阶段 测试 基本上 完成 了",
        targetPinyin = "Xīn shèbèi de dì-yī jiēduàn cèshì jīběnshàng wánchéng le",
        wordChips = listOf("新:Xīn", "设备:shèbèi", "的:de", "第一:dì-yī", "阶段:jiēduàn", "测试:cèshì", "基本上:jīběnshàng", "完成:wánchéng", "了:le"),
        correctAnswer = "新,设备,的,第一,阶段,测试,基本上,完成,了",
        illustrationRes = 0,
        audioToSpeak = "新设备的第一阶段测试基本上完成了。"
    ),

    Exercise(
        id = "u79_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 实验 数据 基本上 符合 理论 预测 。",
        targetPinyin = "Zhècì shíyàn shùjù jīběnshàng fúhé lǐlùn yùcè .",
        targetTranslation = "Hasil eksperimen kali ini pada dasarnya sesuai dengan perkiraan teori.",
        correctAnswer = "Zhècì shíyàn shùjù jīběnshàng fúhé lǐlùn yùcè .\n这次 实验 数据 基本上 符合 理论 预测 。",
        options = listOf(
            "Zhècì shíyàn shùjù jīběnshàng fúhé lǐlùn yùcè .\n这次 实验 数据 基本上 符合 理论 预测 。",
            "Zhèjiā cāntīng càidān zuìjìn xīnzēng xǔduō tèsè xiǎochī .\n这家 餐厅 菜单 最近 新增 许多 特色 小吃 。",
            "Zhètàng guójì lièchē túzhōng jīngguò duōge fēngjǐng chéngshì .\n这趟 国际 列车 途中 经过 多个 风景 城市 。"
        ),
        audioToSpeak = "这次实验数据基本上符合理论预测。"
    ),

    Exercise(
        id = "u79_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基本上",
        targetPinyin = "jīběnshàng",
        targetTranslation = "pada dasarnya",
        correctAnswer = "pada dasarnya",
        audioToSpeak = "基本上",
        pictureOptions = listOf(
            PictureOption("u79_s2_p1_opt7_1", "pada dasarnya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u79_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u79_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u79_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u79_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada dasarnya",
        sentenceWithBlank = "基本上 (________)",
        targetHanzi = "基本上",
        targetPinyin = "jīběnshàng",
        correctAnswer = "jibenshang",
        keyboardKeys = listOf("j", "i", "b", "e", "n", "s", "h", "a", "g", "o", "u", "d"),
        audioToSpeak = "基本上"
    ),

    Exercise(
        id = "u79_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk ruang kerja silakan gantung jas hujan di dekat pintu.",
        targetHanzi = "进门 后 请 把 外套 挂 在 门口 衣架 上",
        targetPinyin = "Jìnmén hòu qǐng bǎ wàitào guà zài ménkǒu yījià shang",
        wordChips = listOf("进门:Jìnmén", "后:hòu", "请:qǐng", "把:bǎ", "外套:wàitào", "挂:guà", "在:zài", "门口:ménkǒu", "衣架:yījià", "上:shang"),
        correctAnswer = "进门,后,请,把,外套,挂,在,门口,衣架,上",
        audioToSpeak = "进门后请把外套挂在门口衣架上。"
    ),

    Exercise(
        id = "u79_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s2_p1_m10_1", "挂", "guà", "menggantung"),
            MatchPairItem("u79_s2_p1_m10_2", "基本上", "jīběnshàng", "pada dasarnya"),
            MatchPairItem("u79_s2_p1_m10_3", "预测", "yùcè", "perkiraan / prediksi"),
            MatchPairItem("u79_s2_p1_m10_4", "测试", "cèshì", "pengujian")
        )
    )
)

val bab79Stage2Part2Exercises = listOf(
    Exercise(
        id = "u79_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基础",
        targetPinyin = "jīchǔ",
        targetTranslation = "dasar / fondasi",
        correctAnswer = "dasar / fondasi",
        audioToSpeak = "基础",
        pictureOptions = listOf(
            PictureOption("u79_s2_p2_opt1_1", "dasar / fondasi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u79_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u79_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u79_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matematika dan fisika merupakan fondasi penting bagi penelitian ilmu pengetahuan.",
        targetHanzi = "数学 和 物理 是 科学 研究 的 重要 基础",
        targetPinyin = "Shùxué hé wùlǐ shì kēxué yánjiū de zhòngyào jīchǔ",
        wordChips = listOf("数学:Shùxué", "和:hé", "物理:wùlǐ", "是:shì", "科学:kēxué", "研究:yánjiū", "的:de", "重要:zhòngyào", "基础:jīchǔ"),
        correctAnswer = "数学,和,物理,是,科学,研究,的,重要,基础",
        audioToSpeak = "数学和物理是科学研究的重要基础。"
    ),

    Exercise(
        id = "u79_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s2_p2_m3_1", "基础", "jīchǔ", "dasar / fondasi"),
            MatchPairItem("u79_s2_p2_m3_2", "技术", "jìshù", "teknologi"),
            MatchPairItem("u79_s2_p2_m3_3", "研发", "yánfā", "riset & pengembangan"),
            MatchPairItem("u79_s2_p2_m3_4", "物理", "wùlǐ", "fisika")
        )
    ),

    Exercise(
        id = "u79_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dasar / fondasi",
        sentenceWithBlank = "基础 (________)",
        targetHanzi = "基础",
        targetPinyin = "jīchǔ",
        correctAnswer = "jichu",
        keyboardKeys = listOf("j", "i", "c", "h", "u", "a", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "基础"
    ),

    Exercise(
        id = "u79_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi kecerdasan buatan mengubah cara kerja dan belajar manusia modern.",
        targetHanzi = "人工智能 技术 正在 深刻 改变 人类 生活 方式",
        targetPinyin = "Réngōngzhìnéng jìshù zhèngzài shēnkè gǎibiàn rénlèi shēnghuó fāngshì",
        wordChips = listOf("人工智能:Réngōngzhìnéng", "技术:jìshù", "正在:zhèngzài", "深刻:shēnkè", "改变:gǎibiàn", "人类:rénlèi", "生活:shēnghuó", "方式:fāngshì"),
        correctAnswer = "人工智能,技术,正在,深刻,改变,人类,生活,方式",
        illustrationRes = 0,
        audioToSpeak = "人工智能技术正在深刻改变人类生活方式。"
    ),

    Exercise(
        id = "u79_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学 汉语 从 一开始 就 要 打好 发音 基础 。",
        targetPinyin = "Xué Hànyǔ cóng yìkāishǐ jiù yào dǎhǎo fāyīn jīchǔ .",
        targetTranslation = "Belajar bahasa Mandarin sejak awal perlu membangun fondasi pelafalan kuat.",
        correctAnswer = "Xué Hànyǔ cóng yìkāishǐ jiù yào dǎhǎo fāyīn jīchǔ .\n学 汉语 从 一开始 就 要 打好 发音 基础 。",
        options = listOf(
            "Xué Hànyǔ cóng yìkāishǐ jiù yào dǎhǎo fāyīn jīchǔ .\n学 汉语 从 一开始 就 要 打好 发音 基础 。",
            "Qù gōngyuán sànbù de shíhou shùnbiàn pāile xǔduō zhàopiàn .\n去 公园 散步 的 时候 顺便 拍了 许多 照片 。",
            "Zài chúfáng zuòcài de shíhou jìde fàngrù shǎoliàng shíyán .\n在 厨房 做菜 的 时候 记得 放入 少量 食盐 。"
        ),
        audioToSpeak = "学汉语从一开始就要打好发音基础。"
    ),

    Exercise(
        id = "u79_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技术",
        targetPinyin = "jìshù",
        targetTranslation = "teknologi",
        correctAnswer = "teknologi",
        audioToSpeak = "技术",
        pictureOptions = listOf(
            PictureOption("u79_s2_p2_opt7_1", "teknologi", "", R.drawable.art_work_office, true),
            PictureOption("u79_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u79_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u79_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u79_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teknologi",
        sentenceWithBlank = "技术 (________)",
        targetHanzi = "技术",
        targetPinyin = "jìshù",
        correctAnswer = "jishu",
        keyboardKeys = listOf("j", "i", "s", "h", "u", "a", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "技术"
    ),

    Exercise(
        id = "u79_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi baru ini bukan hanya hemat energi melainkan juga ramah lingkungan.",
        targetHanzi = "这项 新 技术 不仅 节能 而且 非常 环保",
        targetPinyin = "Zhèxiàng xīn jìshù bùjǐn jiénéng érqiě fēicháng huánbǎo",
        wordChips = listOf("这项:Zhèxiàng", "新:xīn", "技术:jìshù", "不仅:bùjǐn", "节能:jiénéng", "而且:érqiě", "非常:fēicháng", "环保:huánbǎo"),
        correctAnswer = "这项,新,技术,不仅,节能,而且,非常,环保",
        audioToSpeak = "这项新技术不仅节能而且非常环保。"
    ),

    Exercise(
        id = "u79_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s2_p2_m10_1", "挂", "guà", "menggantung"),
            MatchPairItem("u79_s2_p2_m10_2", "基本上", "jīběnshàng", "pada dasarnya"),
            MatchPairItem("u79_s2_p2_m10_3", "基础", "jīchǔ", "dasar / fondasi"),
            MatchPairItem("u79_s2_p2_m10_4", "技术", "jìshù", "teknologi")
        )
    )
)
