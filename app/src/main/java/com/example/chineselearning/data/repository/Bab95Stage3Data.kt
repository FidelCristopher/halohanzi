package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage3Part1Exercises = listOf(
    Exercise(
        id = "u95_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千万",
        targetPinyin = "qiānwàn",
        targetTranslation = "jangan sekali-kali / pastikan",
        correctAnswer = "jangan sekali-kali / pastikan",
        audioToSpeak = "千万",
        pictureOptions = listOf(
            PictureOption("u95_s3_p1_opt1_1", "jangan sekali-kali / pastikan", "", R.drawable.art_log_question, true),
            PictureOption("u95_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u95_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u95_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u95_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berwisata ke taman nasional, jangan sekali-kali membuang sampah sembarangan.",
        targetHanzi = "去 国家 公园 游玩 时 ， 千万 不要 乱扔 垃圾 。",
        targetPinyin = "Qù guójiā gōngyuán yóuwán shí , qiānwàn búyào luànrēng lājī .",
        wordChips = listOf("去:Qù", "国家:guójiā", "公园:gōngyuán", "游玩:yóuwán", "时:shí", "，:,", "千万:qiānwàn", "不要:búyào", "乱扔:luànrēng", "垃圾:lājī", "。:."),
        correctAnswer = "去,国家,公园,游玩,时,，,千万,不要,乱扔,垃圾,。",
        audioToSpeak = "去国家公园游玩时，千万不要乱扔垃圾。"
    ),

    Exercise(
        id = "u95_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s3_p1_m3_1", "千万", "qiānwàn", "pastikan / jangan pernah"),
            MatchPairItem("u95_s3_p1_m3_2", "生", "shēng", "tumbuh / melahirkan"),
            MatchPairItem("u95_s3_p1_m3_3", "乱扔", "luànrēng", "membuang sembarangan"),
            MatchPairItem("u95_s3_p1_m3_4", "幼崽", "yòuzǎi", "anak hewan")
        )
    ),

    Exercise(
        id = "u95_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangan sekali-kali / pastikan",
        sentenceWithBlank = "千万 (________)",
        targetHanzi = "千万",
        targetPinyin = "qiānwàn",
        correctAnswer = "qianwan",
        keyboardKeys = listOf("q", "i", "a", "n", "w", "e", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "千万"
    ),

    Exercise(
        id = "u95_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Induk panda raksasa di pusat konservasi itu baru saja melahirkan dua ekor anak kembar.",
        targetHanzi = "保护 基地 的 大熊猫 妈妈 刚刚 生 了 双胞胎 。",
        targetPinyin = "Bǎohù jīdì de dàxióngmāo māma gānggāng shēng le shuāngbāotāi .",
        wordChips = listOf("保护:Bǎohù", "基地:jīdì", "的:de", "大熊猫:dàxióngmāo", "妈妈:māma", "刚刚:gānggāng", "生:shēng", "了:le", "双胞胎:shuāngbāotāi", "。:."),
        correctAnswer = "保护,基地,的,大熊猫,妈妈,刚刚,生,了,双胞胎,。",
        illustrationRes = 0,
        audioToSpeak = "保护基地的大熊猫妈妈刚刚生了双胞胎。"
    ),

    Exercise(
        id = "u95_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参观 野生 动物园 时 千万 别 随便 投喂 动物 。",
        targetPinyin = "Cānguān yěshēng dòngwùyuán shí qiānwàn bié suíbiàn tóuwèi dòngwù .",
        targetTranslation = "Saat mengunjungi taman safari, jangan sekali-kali memberi makan hewan sembarangan.",
        correctAnswer = "Cānguān yěshēng dòngwùyuán shí qiānwàn bié suíbiàn tóuwèi dòngwù .\n参观 野生 动物园 时 千万 别 随便 投喂 动物 。",
        options = listOf(
            "Cānguān yěshēng dòngwùyuán shí qiānwàn bié suíbiàn tóuwèi dòngwù .\n参观 野生 动物园 时 千万 别 随便 投喂 动物 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "参观野生动物园时千万别随便投喂动物。"
    ),

    Exercise(
        id = "u95_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生",
        targetPinyin = "shēng",
        targetTranslation = "tumbuh / melahirkan",
        correctAnswer = "tumbuh / melahirkan",
        audioToSpeak = "生",
        pictureOptions = listOf(
            PictureOption("u95_s3_p1_opt7_1", "tumbuh / melahirkan", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u95_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u95_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u95_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh / melahirkan",
        sentenceWithBlank = "生 (________)",
        targetHanzi = "生",
        targetPinyin = "shēng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "t"),
        audioToSpeak = "生"
    ),

    Exercise(
        id = "u95_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di tanah yang subur dan bersih, beragam tumbuhan liar tumbuh penuh kehidupan.",
        targetHanzi = "在 肥沃 的 土地 上 ， 野生 植物 生长 旺盛 。",
        targetPinyin = "Zài féiwò de tǔdì shàng , yěshēng zhíwù shēngzhǎng wàngshèng .",
        wordChips = listOf("在:Zài", "肥沃:féiwò", "的:de", "土地:tǔdì", "上:shàng", "，:,", "野生:yěshēng", "植物:zhíwù", "生长:shēngzhǎng", "旺盛:wàngshèng", "。:."),
        correctAnswer = "在,肥沃,的,土地,上,，,野生,植物,生长,旺盛,。",
        audioToSpeak = "在肥沃的土地上，野生植物生长旺盛。"
    ),

    Exercise(
        id = "u95_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s3_p1_m10_1", "千万", "qiānwàn", "harus selalu / jangan"),
            MatchPairItem("u95_s3_p1_m10_2", "生", "shēng", "melahirkan / hidup"),
            MatchPairItem("u95_s3_p1_m10_3", "大熊猫", "dàxióngmāo", "panda raksasa"),
            MatchPairItem("u95_s3_p1_m10_4", "生长", "shēngzhǎng", "bertumbuh")
        )
    )
)

val bab95Stage3Part2Exercises = listOf(
    Exercise(
        id = "u95_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食物",
        targetPinyin = "shíwù",
        targetTranslation = "makanan",
        correctAnswer = "makanan",
        audioToSpeak = "食物",
        pictureOptions = listOf(
            PictureOption("u95_s3_p2_opt1_1", "makanan", "", R.drawable.art_food_bread, true),
            PictureOption("u95_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u95_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u95_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u95_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bambu segar merupakan makanan utama panda raksasa di hutan pegunungan.",
        targetHanzi = "新鲜 的 竹子 是 大熊猫 最 主要 的 食物 。",
        targetPinyin = "Xīnxiān de zhúzi shì dàxióngmāo zuì zhǔyào de shíwù .",
        wordChips = listOf("新鲜:Xīnxiān", "的:de", "竹子:zhúzi", "是:shì", "大熊猫:dàxióngmāo", "最:zuì", "主要:zhǔyào", "的:de", "食物:shíwù", "。:."),
        correctAnswer = "新鲜,的,竹子,是,大熊猫,最,主要,的,食物,。",
        audioToSpeak = "新鲜的竹子是大熊猫最主要的食物。"
    ),

    Exercise(
        id = "u95_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s3_p2_m3_1", "食物", "shíwù", "makanan"),
            MatchPairItem("u95_s3_p2_m3_2", "树林", "shùlín", "hutan / rimba"),
            MatchPairItem("u95_s3_p2_m3_3", "竹子", "zhúzi", "bambu"),
            MatchPairItem("u95_s3_p2_m3_4", "食物链", "shíwùliàn", "rantai makanan")
        )
    ),

    Exercise(
        id = "u95_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan",
        sentenceWithBlank = "食物 (________)",
        targetHanzi = "食物",
        targetPinyin = "shíwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "食物"
    ),

    Exercise(
        id = "u95_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam hutan yang rimbun itu tinggal kawanan burung dan tupai kecil.",
        targetHanzi = "那 片 茂密 的 树林 里 住 着 一 群 小鸟 。",
        targetPinyin = "Nà piàn màomì de shùlín lǐ zhù zhe yì qún xiǎoniǎo .",
        wordChips = listOf("那:Nà", "片:piàn", "茂密:màomì", "的:de", "树林:shùlín", "里:lǐ", "住:zhù", "着:zhe", "一:yì", "群:qún", "小鸟:xiǎoniǎo", "。:."),
        correctAnswer = "那,片,茂密,的,树林,里,住,着,一,群,小鸟,。",
        illustrationRes = 0,
        audioToSpeak = "那片茂密的树林里住着一群小鸟。"
    ),

    Exercise(
        id = "u95_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应当 珍惜 粮食 ， 绝不 浪费 任何 食物 。",
        targetPinyin = "Wǒmen yīngdāng zhēnxī liángshi , juébù làngfèi rènhé shíwù .",
        targetTranslation = "Kita seharusnya menghargai pangan dan tidak pernah menyia-nyiakan makanan.",
        correctAnswer = "Wǒmen yīngdāng zhēnxī liángshi , juébù làngfèi rènhé shíwù .\n我们 应当 珍惜 粮食 ， 绝不 浪费 任何 食物 。",
        options = listOf(
            "Wǒmen yīngdāng zhēnxī liángshi , juébù làngfèi rènhé shíwù .\n我们 应当 珍惜 粮食 ， 绝不 浪费 任何 食物 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "我们应当珍惜粮食，绝不浪费任何食物。"
    ),

    Exercise(
        id = "u95_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "树林",
        targetPinyin = "shùlín",
        targetTranslation = "hutan / rimba",
        correctAnswer = "hutan / rimba",
        audioToSpeak = "树林",
        pictureOptions = listOf(
            PictureOption("u95_s3_p2_opt7_1", "hutan / rimba", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u95_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u95_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hutan / rimba",
        sentenceWithBlank = "树林 (________)",
        targetHanzi = "树林",
        targetPinyin = "shùlín",
        correctAnswer = "shulin",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "n", "a", "e", "o", "g", "b", "d"),
        audioToSpeak = "树林"
    ),

    Exercise(
        id = "u95_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika hutan ini ditebang habis, banyak hewan kecil akan kehilangan rumah.",
        targetHanzi = "如果 砍伐 这 片 树林 ， 动物 就 会 失去 家园 。",
        targetPinyin = "Rúguǒ kǎnfá zhè piàn shùlín , dòngwù jiù huì shīqù jiāyuán .",
        wordChips = listOf("如果:Rúguǒ", "砍伐:kǎnfá", "这:zhè", "片:piàn", "树林:shùlín", "，:,", "动物:dòngwù", "就:jiù", "会:huì", "失去:shīqù", "家园:jiāyuán", "。:."),
        correctAnswer = "如果,砍伐,这,片,树林,，,动物,就,会,失去,家园,。",
        audioToSpeak = "如果砍伐这片树林，动物就会失去家园。"
    ),

    Exercise(
        id = "u95_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s3_p2_m10_1", "食物", "shíwù", "pangan / makanan"),
            MatchPairItem("u95_s3_p2_m10_2", "树林", "shùlín", "pepohonan / hutan"),
            MatchPairItem("u95_s3_p2_m10_3", "家园", "jiāyuán", "rumah / habitat"),
            MatchPairItem("u95_s3_p2_m10_4", "浪费", "làngfèi", "memboroskan")
        )
    )
)
