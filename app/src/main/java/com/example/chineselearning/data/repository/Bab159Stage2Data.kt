package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage2Part1Exercises = listOf(
    Exercise(
        id = "u159_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称为",
        targetPinyin = "chēngwéi",
        targetTranslation = "disebut sebagai",
        correctAnswer = "disebut sebagai",
        audioToSpeak = "称为",
        pictureOptions = listOf(
            PictureOption("u159_s2_p1_opt1_1", "disebut sebagai", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u159_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u159_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u159_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u159_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "池",
        targetPinyin = "chí",
        targetTranslation = "kolam",
        correctAnswer = "kolam",
        audioToSpeak = "池",
        pictureOptions = listOf(
            PictureOption("u159_s2_p1_opt2_1", "kolam", "", R.drawable.art_sport_swim, true),
            PictureOption("u159_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u159_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u159_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u159_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s2_p1_m3_1", "称为", "chēngwéi", "disebut sebagai"),
            MatchPairItem("u159_s2_p1_m3_2", "池", "chí", "kolam"),
            MatchPairItem("u159_s2_p1_m3_3", "工业", "gōngyè", "industri manufaktur"),
            MatchPairItem("u159_s2_p1_m3_4", "控制", "kòngzhì", "mengendalikan / kontrol")
        )
    ),

    Exercise(
        id = "u159_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disebut sebagai",
        sentenceWithBlank = "称为 (________)",
        targetHanzi = "称为",
        targetPinyin = "chēngwéi",
        correctAnswer = "chengwei",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "w", "i", "o", "y", "k", "z", "a"),
        audioToSpeak = "称为"
    ),

    Exercise(
        id = "u159_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kolam",
        sentenceWithBlank = "池 (________)",
        targetHanzi = "池",
        targetPinyin = "chí",
        correctAnswer = "chi",
        keyboardKeys = listOf("c", "h", "i", "e", "n", "g", "w", "o", "y", "k", "z", "a"),
        audioToSpeak = "池"
    ),

    Exercise(
        id = "u159_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 历史 悠久 的 城市 被 人们 称为 丝绸 之 乡 。",
        targetPinyin = "Zhè zuò lìshǐ yōujiǔ de chéngshì bèi rénmen chēngwéi sīchóu zhī xiāng .",
        targetTranslation = "Kota bersejarah panjang ini dikenal orang sebagai negeri sutra.",
        correctAnswer = "Zhè zuò lìshǐ yōujiǔ de chéngshì bèi rénmen chēngwéi sīchóu zhī xiāng .\n这 座 历史 悠久 的 城市 被 人们 称为 丝绸 之 乡 。",
        options = listOf(
            "Zhè zuò lìshǐ yōujiǔ de chéngshì bèi rénmen chēngwéi sīchóu zhī xiāng .\n这 座 历史 悠久 的 城市 被 人们 称为 丝绸 之 乡 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "这座历史悠久的城市被人们称为丝绸之乡。"
    ),

    Exercise(
        id = "u159_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工厂 旁边 建 了 一 座 环保 水 净化 池 。",
        targetPinyin = "Gōngchǎng pángbiān jiàn le yí zuò huánbǎo shuǐ jìnghuà chí .",
        targetTranslation = "Di samping pabrik dibangun sebuah kolam penjernihan air ramah lingkungan.",
        correctAnswer = "Gōngchǎng pángbiān jiàn le yí zuò huánbǎo shuǐ jìnghuà chí .\n工厂 旁边 建 了 一 座 环保 水 净化 池 。",
        options = listOf(
            "Gōngchǎng pángbiān jiàn le yí zuò huánbǎo shuǐ jìnghuà chí .\n工厂 旁边 建 了 一 座 环保 水 净化 池 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "工厂旁边建了一座环保水净化池。"
    ),

    Exercise(
        id = "u159_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi canggih ini disebut sebagai tonggak penting dalam sejarah industri.",
        targetHanzi = "这 项 技术 被 称为 行业 里程碑 。",
        targetPinyin = "Zhè xiàng jìshù bèi chēngwéi hángyè lǐchéngbēi .",
        wordChips = listOf("这:Zhè", "项:xiàng", "技术:jìshù", "被:bèi", "称为:chēngwéi", "行业:hángyè", "里程碑:lǐchéngbēi", "。:."),
        correctAnswer = "这,项,技术,被,称为,行业,里程碑,。",
        illustrationRes = 0,
        audioToSpeak = "这项技术被称为行业里程碑。"
    ),

    Exercise(
        id = "u159_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kualitas baterai ponsel baru ini mampu bertahan sepanjang hari.",
        targetHanzi = "新 手机 电 池 的 续航 能力 很 强 。",
        targetPinyin = "Xīn shǒujī diàn chí de xùháng nénglì hěn qiáng .",
        wordChips = listOf("新:Xīn", "手机:shǒujī", "电:diàn", "池:chí", "的:de", "续航:xùháng", "能力:nénglì", "很:hěn", "强:qiáng", "。:."),
        correctAnswer = "新,手机,电,池,的,续航,能力,很,强,。",
        audioToSpeak = "新手机电池的续航能力很强。"
    ),

    Exercise(
        id = "u159_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di tengah taman teknologi itu terdapat sebuah kolam teratai yang jernih.",
        targetHanzi = "科技 园区 中央 有 一 座 清澈 的 莲花 池 。",
        targetPinyin = "Kējì yuánqū zhōngyāng yǒu yí zuò qīngchè de liánhuā chí .",
        wordChips = listOf("科技:Kējì", "园区:yuánqū", "中央:zhōngyāng", "有:yǒu", "一:yí", "座:zuò", "清澈:qīngchè", "的:de", "莲花:liánhuā", "池:chí", "。:."),
        correctAnswer = "科技,园区,中央,有,一,座,清澈,的,莲花,池,。",
        audioToSpeak = "科技园区中央有一座清澈的莲花池。"
    )
)

val bab159Stage2Part2Exercises = listOf(
    Exercise(
        id = "u159_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工业",
        targetPinyin = "gōngyè",
        targetTranslation = "industri manufaktur",
        correctAnswer = "industri manufaktur",
        audioToSpeak = "工业",
        pictureOptions = listOf(
            PictureOption("u159_s2_p2_opt1_1", "industri manufaktur", "", R.drawable.art_work_office, true),
            PictureOption("u159_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u159_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u159_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u159_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "控制",
        targetPinyin = "kòngzhì",
        targetTranslation = "mengendalikan / kontrol",
        correctAnswer = "mengendalikan / kontrol",
        audioToSpeak = "控制",
        pictureOptions = listOf(
            PictureOption("u159_s2_p2_opt2_1", "mengendalikan / kontrol", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u159_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u159_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u159_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s2_p2_m3_1", "工业", "gōngyè", "industri manufaktur"),
            MatchPairItem("u159_s2_p2_m3_2", "控制", "kòngzhì", "mengendalikan / kontrol"),
            MatchPairItem("u159_s2_p2_m3_3", "称为", "chēngwéi", "disebut sebagai"),
            MatchPairItem("u159_s2_p2_m3_4", "池", "chí", "kolam")
        )
    ),

    Exercise(
        id = "u159_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "industri manufaktur",
        sentenceWithBlank = "工业 (________)",
        targetHanzi = "工业",
        targetPinyin = "gōngyè",
        correctAnswer = "gongye",
        keyboardKeys = listOf("g", "o", "n", "y", "e", "k", "z", "h", "i", "c", "w", "a"),
        audioToSpeak = "工业"
    ),

    Exercise(
        id = "u159_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengendalikan / kontrol",
        sentenceWithBlank = "控制 (________)",
        targetHanzi = "控制",
        targetPinyin = "kòngzhì",
        correctAnswer = "kongzhi",
        keyboardKeys = listOf("k", "o", "n", "g", "z", "h", "i", "y", "e", "c", "w", "a"),
        audioToSpeak = "控制"
    ),

    Exercise(
        id = "u159_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代 智能 工业 极大 提高 了 生产 效率 与 安全 性 。",
        targetPinyin = "Xiàndài zhìnéng gōngyè jídà tígāo le shēngchǎn xiàolǜ yǔ ānquán xìng .",
        targetTranslation = "Industri cerdas modern sangat meningkatkan efisiensi produksi serta keamanan.",
        correctAnswer = "Xiàndài zhìnéng gōngyè jídà tígāo le shēngchǎn xiàolǜ yǔ ānquán xìng .\n现代 智能 工业 极大 提高 了 生产 效率 与 安全 性 。",
        options = listOf(
            "Xiàndài zhìnéng gōngyè jídà tígāo le shēngchǎn xiàolǜ yǔ ānquán xìng .\n现代 智能 工业 极大 提高 了 生产 效率 与 安全 性 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "现代智能工业极大提高了生产效率与安全性。"
    ),

    Exercise(
        id = "u159_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "企业 必须 严格 控制 生产 成本 才能 保持 竞争 优势 。",
        targetPinyin = "Qǐyè bìxū yángé kòngzhì shēngchǎn chéngběn cáinéng bǎochí jìngzhēng yōushì .",
        targetTranslation = "Perusahaan wajib mengendalikan biaya produksi secara ketat agar menjaga keunggulan bersaing.",
        correctAnswer = "Qǐyè bìxū yángé kòngzhì shēngchǎn chéngběn cáinéng bǎochí jìngzhēng yōushì .\n企业 必须 严格 控制 生产 成本 才能 保持 竞争 优势 。",
        options = listOf(
            "Qǐyè bìxū yángé kòngzhì shēngchǎn chéngběn cáinéng bǎochí jìngzhēng yōushì .\n企业 必须 严格 控制 生产 成本 才能 保持 竞争 优势 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "企业必须严格控制生产成本才能保持竞争优势。"
    ),

    Exercise(
        id = "u159_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komputer secara otomatis mengendalikan suhu di dalam ruang produksi.",
        targetHanzi = "电脑 系统 自动 控制 车间 温度 。",
        targetPinyin = "Diànnǎo xìtǒng zìdòng kòngzhì chējiān wēndù .",
        wordChips = listOf("电脑:Diànnǎo", "系统:xìtǒng", "自动:zìdòng", "控制:kòngzhì", "车间:chējiān", "温度:wēndù", "。:."),
        correctAnswer = "电脑,系统,自动,控制,车间,温度,。",
        illustrationRes = 0,
        audioToSpeak = "电脑系统自动控制车间温度。"
    ),

    Exercise(
        id = "u159_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desain industri yang baik memadukan keindahan bentuk dan kemudahan pemakaian.",
        targetHanzi = "优秀 的 工业 设计 兼顾 美观 与 实用 。",
        targetPinyin = "Yōuxiù de gōngyè shèjì jiāngù měiguān yǔ shíyòng .",
        wordChips = listOf("优秀:Yōuxiù", "的:de", "工业:gōngyè", "设计:shèjì", "兼顾:jiāngù", "美观:měiguān", "与:yǔ", "实用:shíyòng", "。:."),
        correctAnswer = "优秀,的,工业,设计,兼顾,美观,与,实用,。",
        audioToSpeak = "优秀的工业设计兼顾美观与实用。"
    ),

    Exercise(
        id = "u159_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam diskusi penting kita harus pandai mengendalikan emosi diri.",
        targetHanzi = "沟通 时 要 学会 控制 自己 的 情绪 。",
        targetPinyin = "Gōutōng shí yào xuéhuì kòngzhì zìjǐ de qíngxù .",
        wordChips = listOf("沟通:Gōutōng", "时:shí", "要:yào", "学会:xuéhuì", "控制:kòngzhì", "自己:zìjǐ", "的:de", "情绪:qíngxù", "。:."),
        correctAnswer = "沟通,时,要,学会,控制,自己,的,情绪,。",
        audioToSpeak = "沟通时要学会控制自己的情绪。"
    )
)
