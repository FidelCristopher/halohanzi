package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage3Part1Exercises = listOf(
    Exercise(
        id = "u148_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匹",
        targetPinyin = "pǐ",
        targetTranslation = "satuan kuda / kain",
        correctAnswer = "satuan kuda / kain",
        audioToSpeak = "匹",
        pictureOptions = listOf(
            PictureOption("u148_s3_p1_opt1_1", "satuan kuda / kain", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u148_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u148_s3_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u148_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di padang rumput luas itu terlihat seekor kuda putih berlari kencang.",
        targetHanzi = "草原 上 有 一 匹 白马 在 奔跑 。",
        targetPinyin = "Cǎoyuán shàng yǒu yì pǐ báimǎ zài bēnpǎo .",
        wordChips = listOf("草原:Cǎoyuán", "上:shàng", "有:yǒu", "一:yì", "匹:pǐ", "白马:báimǎ", "在:zài", "奔跑:bēnpǎo", "。:."),
        correctAnswer = "草原,上,有,一,匹,白马,在,奔跑,。",
        audioToSpeak = "草原上有一匹白马在奔跑。"
    ),

    Exercise(
        id = "u148_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s3_p1_m3_1", "匹", "pǐ", "satuan kuda / kain"),
            MatchPairItem("u148_s3_p1_m3_2", "书法", "shūfǎ", "kaligrafi"),
            MatchPairItem("u148_s3_p1_m3_3", "束", "shù", "satuan ikat / berkas"),
            MatchPairItem("u148_s3_p1_m3_4", "特有", "tèyǒu", "khas / unik milik")
        )
    ),

    Exercise(
        id = "u148_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan kuda / kain",
        sentenceWithBlank = "匹 (________)",
        targetHanzi = "匹",
        targetPinyin = "pǐ",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "s", "h", "u", "f", "a", "t", "e", "y", "o", "n"),
        audioToSpeak = "匹"
    ),

    Exercise(
        id = "u148_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek setiap pagi berlatih kaligrafi Tiongkok dengan kuas tinta di ruang belajar.",
        targetHanzi = "爷爷 每天 早上 在 书房 练习 中国 书法 。",
        targetPinyin = "Yéye měitiān zǎoshang zài shūfáng liànxí Zhōngguó shūfǎ .",
        wordChips = listOf("爷爷:Yéye", "每天:měitiān", "早上:zǎoshang", "在:zài", "书房:shūfáng", "练习:liànxí", "中国:Zhōngguó", "书法:shūfǎ", "。:."),
        correctAnswer = "爷爷,每天,早上,在,书房,练习,中国,书法,。",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早上在书房练习中国书法。"
    ),

    Exercise(
        id = "u148_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 汉语 里 ， 形容 马 和 布料 通常 用 量词 匹 。",
        targetPinyin = "Zài Hànyǔ lǐ , xíngróng mǎ hé bùliào tōngcháng yòng liàngcí pǐ .",
        targetTranslation = "Dalam bahasa Mandarin, untuk kuda dan kain biasanya digunakan kata bantu bilangan pǐ.",
        correctAnswer = "Zài Hànyǔ lǐ , xíngróng mǎ hé bùliào tōngcháng yòng liàngcí pǐ .\n在 汉语 里 ， 形容 马 和 布料 通常 用 量词 匹 。",
        options = listOf(
            "Zài Hànyǔ lǐ , xíngróng mǎ hé bùliào tōngcháng yòng liàngcí pǐ .\n在 汉语 里 ， 形容 马 和 布料 通常 用 量词 匹 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "在汉语里，形容马和布料通常用量词匹。"
    ),

    Exercise(
        id = "u148_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书法",
        targetPinyin = "shūfǎ",
        targetTranslation = "kaligrafi",
        correctAnswer = "kaligrafi",
        audioToSpeak = "书法",
        pictureOptions = listOf(
            PictureOption("u148_s3_p1_opt7_1", "kaligrafi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u148_s3_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u148_s3_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u148_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u148_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaligrafi",
        sentenceWithBlank = "书法 (________)",
        targetHanzi = "书法",
        targetPinyin = "shūfǎ",
        correctAnswer = "shufa",
        keyboardKeys = listOf("s", "h", "u", "f", "a", "p", "i", "t", "e", "y", "o", "n"),
        audioToSpeak = "书法"
    ),

    Exercise(
        id = "u148_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya kaligrafi yang dipajang di galeri ini tampak sangat bertenaga dan anggun.",
        targetHanzi = "展厅 里 的 书法 作品 十分 优雅 。",
        targetPinyin = "Zhǎntīng lǐ de shūfǎ zuòpǐn shífēn yōuyǎ .",
        wordChips = listOf("展厅:Zhǎntīng", "里:lǐ", "的:de", "书法:shūfǎ", "作品:zuòpǐn", "十分:shífēn", "优雅:yōuyǎ", "。:."),
        correctAnswer = "展厅,里,的,书法,作品,十分,优雅,。",
        audioToSpeak = "展厅里的书法作品十分优雅。"
    ),

    Exercise(
        id = "u148_s3_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学习 中国 书法 不仅 练字 ， 还 能 让人 静心 。",
        targetPinyin = "Xuéxí Zhōngguó shūfǎ bùjǐn liànzì , hái néng ràngrén jìngxīn .",
        targetTranslation = "Belajar kaligrafi Tiongkok tidak hanya melatih tulisan, tetapi juga menenangkan hati.",
        correctAnswer = "Xuéxí Zhōngguó shūfǎ bùjǐn liànzì , hái néng ràngrén jìngxīn .\n学习 中国 书法 不仅 练字 ， 还 能 让人 静心 。",
        options = listOf(
            "Xuéxí Zhōngguó shūfǎ bùjǐn liànzì , hái néng ràngrén jìngxīn .\n学习 中国 书法 不仅 练字 ， 还 能 让人 静心 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "学习中国书法不仅练字，还能让人静心。"
    )
)

val bab148Stage3Part2Exercises = listOf(
    Exercise(
        id = "u148_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "束",
        targetPinyin = "shù",
        targetTranslation = "satuan ikat / berkas",
        correctAnswer = "satuan ikat / berkas",
        audioToSpeak = "束",
        pictureOptions = listOf(
            PictureOption("u148_s3_p2_opt1_1", "satuan ikat / berkas", "", R.drawable.art_nature_flower, true),
            PictureOption("u148_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u148_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s3_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u148_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada Hari Guru, para siswa mempersembahkan seikat bunga segar kepada wali kelas.",
        targetHanzi = "教师节 那 天 ， 学生 送 给 老师 一 束 鲜花 。",
        targetPinyin = "Jiàoshījié nà tiān , xuésheng sòng gěi lǎoshī yí shù xiānhuā .",
        wordChips = listOf("教师节:Jiàoshījié", "那:nà", "天:tiān", "，:,", "学生:xuésheng", "送:sòng", "给:gěi", "老师:lǎoshī", "一:yí", "束:shù", "鲜花:xiānhuā", "。:."),
        correctAnswer = "教师节,那,天,，,学生,送,给,老师,一,束,鲜花,。",
        audioToSpeak = "教师节那天，学生送给老师一束鲜花。"
    ),

    Exercise(
        id = "u148_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s3_p2_m3_1", "束", "shù", "satuan ikat / berkas"),
            MatchPairItem("u148_s3_p2_m3_2", "特有", "tèyǒu", "khas / unik milik"),
            MatchPairItem("u148_s3_p2_m3_3", "匹", "pǐ", "satuan kuda / kain"),
            MatchPairItem("u148_s3_p2_m3_4", "书法", "shūfǎ", "kaligrafi")
        )
    ),

    Exercise(
        id = "u148_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satuan ikat / berkas",
        sentenceWithBlank = "束 (________)",
        targetHanzi = "束",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "t", "e", "y", "o", "p", "i", "f", "a", "n"),
        audioToSpeak = "束"
    ),

    Exercise(
        id = "u148_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peribahasa empat karakter merupakan daya tarik khas bahasa Mandarin.",
        targetHanzi = "成语 是 汉语 特有 的 语言 魅力 。",
        targetPinyin = "Chéngyǔ shì Hànyǔ tèyǒu de yǔyán mèilì .",
        wordChips = listOf("成语:Chéngyǔ", "是:shì", "汉语:Hànyǔ", "特有:tèyǒu", "的:de", "语言:yǔyán", "魅力:mèilì", "。:."),
        correctAnswer = "成语,是,汉语,特有,的,语言,魅力,。",
        illustrationRes = 0,
        audioToSpeak = "成语是汉语特有的语言魅力。"
    ),

    Exercise(
        id = "u148_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 一 束 温暖 的 阳光 照 进 了 安静 的 书房 。",
        targetPinyin = "Qīngchén yí shù wēnnuǎn de yángguāng zhào jìn le ānjìng de shūfáng .",
        targetTranslation = "Di pagi hari seberkas cahaya matahari hangat menyinari ruang belajar yang tenang.",
        correctAnswer = "Qīngchén yí shù wēnnuǎn de yángguāng zhào jìn le ānjìng de shūfáng .\n清晨 一 束 温暖 的 阳光 照 进 了 安静 的 书房 。",
        options = listOf(
            "Qīngchén yí shù wēnnuǎn de yángguāng zhào jìn le ānjìng de shūfáng .\n清晨 一 束 温暖 的 阳光 照 进 了 安静 的 书房 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "清晨一束温暖的阳光照进了安静的书房。"
    ),

    Exercise(
        id = "u148_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特有",
        targetPinyin = "tèyǒu",
        targetTranslation = "khas / unik milik",
        correctAnswer = "khas / unik milik",
        audioToSpeak = "特有",
        pictureOptions = listOf(
            PictureOption("u148_s3_p2_opt7_1", "khas / unik milik", "", R.drawable.art_etq_gift, true),
            PictureOption("u148_s3_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u148_s3_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s3_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u148_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khas / unik milik",
        sentenceWithBlank = "特有 (________)",
        targetHanzi = "特有",
        targetPinyin = "tèyǒu",
        correctAnswer = "teyou",
        keyboardKeys = listOf("t", "e", "y", "o", "u", "s", "h", "p", "i", "f", "a", "n"),
        audioToSpeak = "特有"
    ),

    Exercise(
        id = "u148_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap daerah memiliki adat istiadat dan ungkapan dialek yang khas.",
        targetHanzi = "每 个 地区 都 有 自己 特有 的 文化 。",
        targetPinyin = "Měi ge dìqū dōu yǒu zìjǐ tèyǒu de wénhuà .",
        wordChips = listOf("每:Měi", "个:ge", "地区:dìqū", "都:dōu", "有:yǒu", "自己:zìjǐ", "特有:tèyǒu", "的:de", "文化:wénhuà", "。:."),
        correctAnswer = "每,个,地区,都,有,自己,特有,的,文化,。",
        audioToSpeak = "每个地区都有自己特有的文化。"
    ),

    Exercise(
        id = "u148_s3_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "四声 变化 是 汉语 语音 特有 的 重要 特征 。",
        targetPinyin = "Sìshēng biànhuà shì Hànyǔ yǔyīn tèyǒu de zhòngyào tèzhēng .",
        targetTranslation = "Perubahan empat nada adalah ciri penting khas fonetik bahasa Mandarin.",
        correctAnswer = "Sìshēng biànhuà shì Hànyǔ yǔyīn tèyǒu de zhòngyào tèzhēng .\n四声 变化 是 汉语 语音 特有 的 重要 特征 。",
        options = listOf(
            "Sìshēng biànhuà shì Hànyǔ yǔyīn tèyǒu de zhòngyào tèzhēng .\n四声 变化 是 汉语 语音 特有 的 重要 特征 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "四声变化是汉语语音特有的重要特征。"
    )
)
