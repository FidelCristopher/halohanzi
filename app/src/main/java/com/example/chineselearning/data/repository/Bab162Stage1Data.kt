package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage1Part1Exercises = listOf(
    Exercise(
        id = "u162_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便",
        targetPinyin = "biàn",
        targetTranslation = "maka / lalu",
        correctAnswer = "maka / lalu",
        audioToSpeak = "便",
        pictureOptions = listOf(
            PictureOption("u162_s1_p1_opt1_1", "maka / lalu", "", R.drawable.art_pos_right, true),
            PictureOption("u162_s1_p1_opt1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s1_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u162_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标志",
        targetPinyin = "biāozhì",
        targetTranslation = "simbol / tanda",
        correctAnswer = "simbol / tanda",
        audioToSpeak = "标志",
        pictureOptions = listOf(
            PictureOption("u162_s1_p1_opt2_1", "simbol / tanda", "", R.drawable.art_eval_trophy, true),
            PictureOption("u162_s1_p1_opt2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u162_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u162_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u162_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s1_p1_m3_1", "便", "biàn", "maka / lalu"),
            MatchPairItem("u162_s1_p1_m3_2", "标志", "biāozhì", "simbol / tanda"),
            MatchPairItem("u162_s1_p1_m3_3", "长远", "chángyuǎn", "jangka panjang"),
            MatchPairItem("u162_s1_p1_m3_4", "成本", "chéngběn", "biaya")
        )
    ),

    Exercise(
        id = "u162_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maka / lalu",
        sentenceWithBlank = "便 (________)",
        targetHanzi = "便",
        targetPinyin = "biàn",
        correctAnswer = "bian",
        keyboardKeys = listOf("b", "i", "a", "n", "o", "z", "h", "c", "g", "y", "u", "e"),
        audioToSpeak = "便"
    ),

    Exercise(
        id = "u162_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "simbol / tanda",
        sentenceWithBlank = "标志 (________)",
        targetHanzi = "标志",
        targetPinyin = "biāozhì",
        correctAnswer = "biaozhi",
        keyboardKeys = listOf("b", "i", "a", "o", "z", "h", "n", "c", "g", "y", "u", "e"),
        audioToSpeak = "标志"
    ),

    Exercise(
        id = "u162_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "双方 达成 一致 后 ， 便 立即 签署 了 合作 协议 。",
        targetPinyin = "Shuāngfāng dáchéng yízhì hòu , biàn lìjí qiānshǔ le hézuò xiéyì .",
        targetTranslation = "Setelah kedua pihak mencapai kesepakatan, maka segera menandatangani perjanjian kerja sama.",
        correctAnswer = "Shuāngfāng dáchéng yízhì hòu , biàn lìjí qiānshǔ le hézuò xiéyì .\n双方 达成 一致 后 ， 便 立即 签署 了 合作 协议 。",
        options = listOf(
            "Shuāngfāng dáchéng yízhì hòu , biàn lìjí qiānshǔ le hézuò xiéyì .\n双方 达成 一致 后 ， 便 立即 签署 了 合作 协议 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "双方达成一致后，便立即签署了合作协议。"
    ),

    Exercise(
        id = "u162_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 绿色 大厦 已经 成为 城市 创新 的 重要 标志 。",
        targetPinyin = "Zhè zuò lǜsè dàshà yǐjīng chéngwéi chéngshì chuàngxīn de zhòngyào biāozhì .",
        targetTranslation = "Gedung hijau ini sudah menjadi simbol penting inovasi kota.",
        correctAnswer = "Zhè zuò lǜsè dàshà yǐjīng chéngwéi chéngshì chuàngxīn de zhòngyào biāozhì .\n这 座 绿色 大厦 已经 成为 城市 创新 的 重要 标志 。",
        options = listOf(
            "Zhè zuò lǜsè dàshà yǐjīng chéngwéi chéngshì chuàngxīn de zhòngyào biāozhì .\n这 座 绿色 大厦 已经 成为 城市 创新 的 重要 标志 。",
            "Jīntiān tiānqì hěn hǎo , wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这座绿色大厦已经成为城市创新的重要标志。"
    ),

    Exercise(
        id = "u162_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desain logo merek ini sangat sederhana namun mudah diingat.",
        targetHanzi = "这 个 品牌 的 标志 设计 简洁 大方 。",
        targetPinyin = "Zhè ge pǐnpái de biāozhì shèjì jiǎnjié dàfāng .",
        wordChips = listOf("这:Zhè", "个:ge", "品牌:pǐnpái", "的:de", "标志:biāozhì", "设计:shèjì", "简洁:jiǎnjié", "大方:dàfāng", "。:."),
        correctAnswer = "这,个,品牌,的,标志,设计,简洁,大方,。",
        illustrationRes = 0,
        audioToSpeak = "这个品牌的标志设计简洁大方。"
    ),

    Exercise(
        id = "u162_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu tiba di kantor pagi hari, ia lalu mulai memeriksa berkas kontrak.",
        targetHanzi = "他 一 到 办公室 便 开始 核对 合同 。",
        targetPinyin = "Tā yí dào bàngōngshì biàn kāishǐ héduì hétóng .",
        wordChips = listOf("他:Tā", "一:yí", "到:dào", "办公室:bàngōngshì", "便:biàn", "开始:kāishǐ", "核对:héduì", "合同:hétóng", "。:."),
        correctAnswer = "他,一,到,办公室,便,开始,核对,合同,。",
        audioToSpeak = "他一到办公室便开始核对合同。"
    ),

    Exercise(
        id = "u162_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rambu keselamatan di pintu masuk gedung ini sangat jelas terlihat.",
        targetHanzi = "大楼 入口 处 的 安全 标志 十分 醒目 。",
        targetPinyin = "Dàlóu rùkǒu chù de ānquán biāozhì shífēn xǐngmù .",
        wordChips = listOf("大楼:Dàlóu", "入口:rùkǒu", "处:chù", "的:de", "安全:ānquán", "标志:biāozhì", "十分:shífēn", "醒目:xǐngmù", "。:."),
        correctAnswer = "大楼,入口,处,的,安全,标志,十分,醒目,。",
        audioToSpeak = "大楼入口处的安全标志十分醒目。"
    )
)

val bab162Stage1Part2Exercises = listOf(
    Exercise(
        id = "u162_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长远",
        targetPinyin = "chángyuǎn",
        targetTranslation = "jangka panjang",
        correctAnswer = "jangka panjang",
        audioToSpeak = "长远",
        pictureOptions = listOf(
            PictureOption("u162_s1_p2_opt1_1", "jangka panjang", "", R.drawable.art_gram_future, true),
            PictureOption("u162_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u162_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u162_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成本",
        targetPinyin = "chéngběn",
        targetTranslation = "biaya",
        correctAnswer = "biaya",
        audioToSpeak = "成本",
        pictureOptions = listOf(
            PictureOption("u162_s1_p2_opt2_1", "biaya", "", R.drawable.art_yuan_currency, true),
            PictureOption("u162_s1_p2_opt2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u162_s1_p2_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u162_s1_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u162_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s1_p2_m3_1", "长远", "chángyuǎn", "jangka panjang"),
            MatchPairItem("u162_s1_p2_m3_2", "成本", "chéngběn", "biaya"),
            MatchPairItem("u162_s1_p2_m3_3", "便", "biàn", "maka / lalu"),
            MatchPairItem("u162_s1_p2_m3_4", "标志", "biāozhì", "simbol / tanda")
        )
    ),

    Exercise(
        id = "u162_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangka panjang",
        sentenceWithBlank = "长远 (________)",
        targetHanzi = "长远",
        targetPinyin = "chángyuǎn",
        correctAnswer = "changyuan",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "y", "u", "e", "b", "i", "o", "z"),
        audioToSpeak = "长远"
    ),

    Exercise(
        id = "u162_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biaya",
        sentenceWithBlank = "成本 (________)",
        targetHanzi = "成本",
        targetPinyin = "chéngběn",
        correctAnswer = "chengben",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "b", "a", "y", "u", "i", "o", "z"),
        audioToSpeak = "成本"
    ),

    Exercise(
        id = "u162_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 长远 来看 ， 绿色 转型 对 企业 发展 十分 有利 。",
        targetPinyin = "Cóng chángyuǎn láikàn , lǜsè zhuǎnxíng duì qǐyè fāzhǎn shífēn yǒulì .",
        targetTranslation = "Dilihat dari jangka panjang, transformasi hijau sangat menguntungkan kemajuan perusahaan.",
        correctAnswer = "Cóng chángyuǎn láikàn , lǜsè zhuǎnxíng duì qǐyè fāzhǎn shífēn yǒulì .\n从 长远 来看 ， 绿色 转型 对 企业 发展 十分 有利 。",
        options = listOf(
            "Cóng chángyuǎn láikàn , lǜsè zhuǎnxíng duì qǐyè fāzhǎn shífēn yǒulì .\n从 长远 来看 ， 绿色 转型 对 企业 发展 十分 有利 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "从长远来看，绿色转型对企业发展十分有利。"
    ),

    Exercise(
        id = "u162_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "采用 环保 新 材料 后 ， 包装 成本 降低 了 百分之十五 。",
        targetPinyin = "Cǎiyòng huánbǎo xīn cáiliào hòu , bāozhuāng chéngběn jiàngdī le bǎifēnzhīshíwǔ .",
        targetTranslation = "Setelah memakai bahan ramah lingkungan baru, biaya kemasan turun lima belas persen.",
        correctAnswer = "Cǎiyòng huánbǎo xīn cáiliào hòu , bāozhuāng chéngběn jiàngdī le bǎifēnzhīshíwǔ .\n采用 环保 新 材料 后 ， 包装 成本 降低 了 百分之十五 。",
        options = listOf(
            "Cǎiyòng huánbǎo xīn cáiliào hòu , bāozhuāng chéngběn jiàngdī le bǎifēnzhīshíwǔ .\n采用 环保 新 材料 后 ， 包装 成本 降低 了 百分之十五 。",
            "Wǒmen xīngqītiān qù bówùguǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "采用环保新材料后，包装成本降低了百分之十五。"
    ),

    Exercise(
        id = "u162_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merancang rencana kerja sama harus memiliki visi jangka panjang.",
        targetHanzi = "制定 合作 战略 要 有 长远 眼光 。",
        targetPinyin = "Zhìdìng hézuò zhànlüè yào yǒu chángyuǎn yǎnguāng .",
        wordChips = listOf("制定:Zhìdìng", "合作:hézuò", "战略:zhànlüè", "要:yào", "有:yǒu", "长远:chángyuǎn", "眼光:yǎnguāng", "。:."),
        correctAnswer = "制定,合作,战略,要,有,长远,眼光,。",
        illustrationRes = 0,
        audioToSpeak = "制定合作战略要有长远眼光。"
    ),

    Exercise(
        id = "u162_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi kepentingan jangka panjang, kita tidak boleh mengabaikan mutu produk.",
        targetHanzi = "为了 长远 利益 ， 我们 不能 忽视 质量 。",
        targetPinyin = "Wèile chángyuǎn lìyì , wǒmen bùnéng hūshì zhìliàng .",
        wordChips = listOf("为了:Wèile", "长远:chángyuǎn", "利益:lìyì", "，:,", "我们:wǒmen", "不能:bùnéng", "忽视:hūshì", "质量:zhìliàng", "。:."),
        correctAnswer = "为了,长远,利益,，,我们,不能,忽视,质量,。",
        audioToSpeak = "为了长远利益，我们不能忽视质量。"
    ),

    Exercise(
        id = "u162_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengiriman terpadu berhasil menekan biaya logistik secara efektif.",
        targetHanzi = "统一 配送 有效 降低 了 物流 成本 。",
        targetPinyin = "Tǒngyī pèisòng yǒuxiào jiàngdī le wùliú chéngběn .",
        wordChips = listOf("统一:Tǒngyī", "配送:pèisòng", "有效:yǒuxiào", "降低:jiàngdī", "了:le", "物流:wùliú", "成本:chéngběn", "。:."),
        correctAnswer = "统一,配送,有效,降低,了,物流,成本,。",
        audioToSpeak = "统一配送有效降低了物流成本。"
    )
)
