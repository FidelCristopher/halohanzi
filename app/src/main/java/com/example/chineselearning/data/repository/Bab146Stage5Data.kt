package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage5Part1Exercises = listOf(
    Exercise(
        id = "u146_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有限",
        targetPinyin = "yǒuxiàn",
        targetTranslation = "terbatas",
        correctAnswer = "terbatas",
        audioToSpeak = "有限",
        pictureOptions = listOf(
            PictureOption("u146_s5_p1_opt1_1", "terbatas", "", R.drawable.art_time_clock, true),
            PictureOption("u146_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u146_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kita terbatas, jadi kita harus memanfaatkan setiap hari untuk belajar dengan baik.",
        targetHanzi = "时间 有限 ， 我们 要 珍惜 每 一 天 。",
        targetPinyin = "Shíjiān yǒuxiàn , wǒmen yào zhēnxī měi yì tiān .",
        wordChips = listOf("时间:Shíjiān", "有限:yǒuxiàn", "，:,", "我们:wǒmen", "要:yào", "珍惜:zhēnxī", "每:měi", "一:yì", "天:tiān", "。:."),
        correctAnswer = "时间,有限,，,我们,要,珍惜,每,一,天,。",
        audioToSpeak = "时间有限，我们要珍惜每一天。"
    ),

    Exercise(
        id = "u146_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s5_p1_m3_1", "有限", "yǒuxiàn", "terbatas"),
            MatchPairItem("u146_s5_p1_m3_2", "幼儿园", "yòu'éryuán", "taman kanak-kanak"),
            MatchPairItem("u146_s5_p1_m3_3", "哲学", "zhéxué", "filsafat"),
            MatchPairItem("u146_s5_p1_m3_4", "醉", "zuì", "mabuk / terpesona")
        )
    ),

    Exercise(
        id = "u146_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbatas",
        sentenceWithBlank = "有限 (________)",
        targetHanzi = "有限",
        targetPinyin = "yǒuxiàn",
        correctAnswer = "youxian",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "n", "e", "r", "z", "h", "g"),
        audioToSpeak = "有限"
    ),

    Exercise(
        id = "u146_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuanku mulai bersekolah di taman kanak-kanak dekat rumah tahun ini.",
        targetHanzi = "妹妹 今年 开始 上 家 附近 的 幼儿园 。",
        targetPinyin = "Mèimei jīnnián kāishǐ shàng jiā fùjìn de yòu'éryuán .",
        wordChips = listOf("妹妹:Mèimei", "今年:jīnnián", "开始:kāishǐ", "上:shàng", "家:jiā", "附近:fùjìn", "的:de", "幼儿园:yòu'éryuán", "。:."),
        correctAnswer = "妹妹,今年,开始,上,家,附近,的,幼儿园,。",
        illustrationRes = 0,
        audioToSpeak = "妹妹今年开始上家附近的幼儿园。"
    ),

    Exercise(
        id = "u146_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自然 资源 是 有限 的 ， 我们 应当 节约 利用 。",
        targetPinyin = "Zìrán zīyuán shì yǒuxiàn de , wǒmen yīngdāng jiéyuē lìyòng .",
        targetTranslation = "Sumber daya alam itu terbatas, kita hendaknya memanfaatkannya secara hemat.",
        correctAnswer = "Zìrán zīyuán shì yǒuxiàn de , wǒmen yīngdāng jiéyuē lìyòng .\n自然 资源 是 有限 的 ， 我们 应当 节约 利用 。",
        options = listOf(
            "Zìrán zīyuán shì yǒuxiàn de , wǒmen yīngdāng jiéyuē lìyòng .\n自然 资源 是 有限 的 ， 我们 应当 节约 利用 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "自然资源是有限的，我们应当节约利用。"
    ),

    Exercise(
        id = "u146_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幼儿园",
        targetPinyin = "yòu'éryuán",
        targetTranslation = "taman kanak-kanak",
        correctAnswer = "taman kanak-kanak",
        audioToSpeak = "幼儿园",
        pictureOptions = listOf(
            PictureOption("u146_s5_p1_opt7_1", "taman kanak-kanak", "", R.drawable.art_child_girl, true),
            PictureOption("u146_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u146_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u146_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "taman kanak-kanak",
        sentenceWithBlank = "幼儿园 (________)",
        targetHanzi = "幼儿园",
        targetPinyin = "yòu'éryuán",
        correctAnswer = "youeryuan",
        keyboardKeys = listOf("y", "o", "u", "e", "r", "a", "n", "x", "i", "z", "h", "g"),
        audioToSpeak = "幼儿园"
    ),

    Exercise(
        id = "u146_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru taman kanak-kanak mengajar anak-anak bernyanyi dan melukis dengan sabar.",
        targetHanzi = "幼儿园 老师 耐心 教 孩子 唱歌 和 画画 。",
        targetPinyin = "Yòu'éryuán lǎoshī nàixīn jiāo háizi chànggē hé huàhuà .",
        wordChips = listOf("幼儿园:Yòu'éryuán", "老师:lǎoshī", "耐心:nàixīn", "教:jiāo", "孩子:háizi", "唱歌:chànggē", "和:hé", "画画:huàhuà", "。:."),
        correctAnswer = "幼儿园,老师,耐心,教,孩子,唱歌,和,画画,。",
        audioToSpeak = "幼儿园老师耐心教孩子唱歌和画画。"
    ),

    Exercise(
        id = "u146_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 个人 精力 有限 ， 但 团队 合作 力量 无穷 。",
        targetPinyin = "Suīrán gèrén jīnglì yǒuxiàn , dàn tuánduì hézuò lìliàng wúqióng .",
        targetTranslation = "Meskipun tenaga individu terbatas, kekuatan kerja sama tim tidak terbatas.",
        correctAnswer = "Suīrán gèrén jīnglì yǒuxiàn , dàn tuánduì hézuò lìliàng wúqióng .\n虽然 个人 精力 有限 ， 但 团队 合作 力量 无穷 。",
        options = listOf(
            "Suīrán gèrén jīnglì yǒuxiàn , dàn tuánduì hézuò lìliàng wúqióng .\n虽然 个人 精力 有限 ， 但 团队 合作 力量 无穷 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "虽然个人精力有限，但团队合作力量无穷。"
    )
)

val bab146Stage5Part2Exercises = listOf(
    Exercise(
        id = "u146_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哲学",
        targetPinyin = "zhéxué",
        targetTranslation = "filsafat",
        correctAnswer = "filsafat",
        audioToSpeak = "哲学",
        pictureOptions = listOf(
            PictureOption("u146_s5_p2_opt1_1", "filsafat", "", R.drawable.art_log_question, true),
            PictureOption("u146_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u146_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membaca buku filsafat membantu kita berpikir lebih mendalam tentang makna kehidupan.",
        targetHanzi = "读 哲学 书 帮助 我们 深入 思考 人生 。",
        targetPinyin = "Dú zhéxué shū bāngzhù wǒmen shēnrù sīkǎo rénshēng .",
        wordChips = listOf("读:Dú", "哲学:zhéxué", "书:shū", "帮助:bāngzhù", "我们:wǒmen", "深入:shēnrù", "思考:sīkǎo", "人生:rénshēng", "。:."),
        correctAnswer = "读,哲学,书,帮助,我们,深入,思考,人生,。",
        audioToSpeak = "读哲学书帮助我们深入思考人生。"
    ),

    Exercise(
        id = "u146_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s5_p2_m3_1", "哲学", "zhéxué", "filsafat"),
            MatchPairItem("u146_s5_p2_m3_2", "醉", "zuì", "mabuk / terpesona"),
            MatchPairItem("u146_s5_p2_m3_3", "有限", "yǒuxiàn", "terbatas"),
            MatchPairItem("u146_s5_p2_m3_4", "幼儿园", "yòu'éryuán", "taman kanak-kanak")
        )
    ),

    Exercise(
        id = "u146_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "filsafat",
        sentenceWithBlank = "哲学 (________)",
        targetHanzi = "哲学",
        targetPinyin = "zhéxué",
        correctAnswer = "zhexue",
        keyboardKeys = listOf("z", "h", "e", "x", "u", "i", "y", "o", "a", "n", "r", "g"),
        audioToSpeak = "哲学"
    ),

    Exercise(
        id = "u146_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia hanya minum sedikit arak tetapi sudah agak mabuk, jadi jangan menyetir.",
        targetHanzi = "他 喝 醉 了 酒 ， 千万 别 开车 。",
        targetPinyin = "Tā hē zuì le jiǔ , qiānwàn bié kāichē .",
        wordChips = listOf("他:Tā", "喝:hē", "醉:zuì", "了:le", "酒:jiǔ", "，:,", "千万:qiānwàn", "别:bié", "开车:kāichē", "。:."),
        correctAnswer = "他,喝,醉,了,酒,，,千万,别,开车,。",
        illustrationRes = 0,
        audioToSpeak = "他喝醉了酒，千万别开车。"
    ),

    Exercise(
        id = "u146_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 在 大学 主修 哲学 ， 经常 参加 辩论 活动 。",
        targetPinyin = "Tā zài dàxué zhǔxiū zhéxué , jīngcháng cānjiā biànlùn huódòng .",
        targetTranslation = "Dia mengambil jurusan utama filsafat di universitas dan sering ikut kegiatan debat.",
        correctAnswer = "Tā zài dàxué zhǔxiū zhéxué , jīngcháng cānjiā biànlùn huódòng .\n她 在 大学 主修 哲学 ， 经常 参加 辩论 活动 。",
        options = listOf(
            "Tā zài dàxué zhǔxiū zhéxué , jīngcháng cānjiā biànlùn huódòng .\n她 在 大学 主修 哲学 ， 经常 参加 辩论 活动 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "她在大学主修哲学，经常参加辩论活动。"
    ),

    Exercise(
        id = "u146_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醉",
        targetPinyin = "zuì",
        targetTranslation = "mabuk / terpesona",
        correctAnswer = "mabuk / terpesona",
        audioToSpeak = "醉",
        pictureOptions = listOf(
            PictureOption("u146_s5_p2_opt7_1", "mabuk / terpesona", "", R.drawable.art_action_drink, true),
            PictureOption("u146_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u146_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u146_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mabuk / terpesona",
        sentenceWithBlank = "醉 (________)",
        targetHanzi = "醉",
        targetPinyin = "zuì",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "h", "e", "x", "y", "o", "a", "n", "r", "g"),
        audioToSpeak = "醉"
    ),

    Exercise(
        id = "u146_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan musim gugur di kampus membuat para pengunjung benar-benar terpesona.",
        targetHanzi = "校园 的 秋景 让 游人 陶醉 不已 。",
        targetPinyin = "Xiàoyuán de qiūjǐng ràng yóurén táozuì bùyǐ .",
        wordChips = listOf("校园:Xiàoyuán", "的:de", "秋景:qiūjǐng", "让:ràng", "游人:yóurén", "陶醉:táozuì", "不已:bùyǐ", "。:."),
        correctAnswer = "校园,的,秋景,让,游人,陶醉,不已,。",
        audioToSpeak = "校园的秋景让游人陶醉不已。"
    ),

    Exercise(
        id = "u146_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从 幼儿园 到 大学 哲学 系 ， 终身 学习 永 无 止境 。",
        targetPinyin = "Cóng yòu'éryuán dào dàxué zhéxué xì , zhōngshēn xuéxí yǒng wú zhǐjìng .",
        targetTranslation = "Dari taman kanak-kanak hingga jurusan filsafat universitas, belajar sepanjang hayat tiada batasnya.",
        correctAnswer = "Cóng yòu'éryuán dào dàxué zhéxué xì , zhōngshēn xuéxí yǒng wú zhǐjìng .\n从 幼儿园 到 大学 哲学 系 ， 终身 学习 永 无 止境 。",
        options = listOf(
            "Cóng yòu'éryuán dào dàxué zhéxué xì , zhōngshēn xuéxí yǒng wú zhǐjìng .\n从 幼儿园 到 大学 哲学 系 ， 终身 学习 永 无 止境 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "从幼儿园到大学哲学系，终身学习永无止境。"
    )
)
