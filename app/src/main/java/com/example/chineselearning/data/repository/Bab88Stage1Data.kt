package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage1Part1Exercises = listOf(
    Exercise(
        id = "u88_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烤",
        targetPinyin = "kǎo",
        targetTranslation = "memanggang",
        correctAnswer = "memanggang",
        audioToSpeak = "烤",
        pictureOptions = listOf(
            PictureOption("u88_s1_p1_opt1_1", "memanggang", "", R.drawable.art_food_bread, true),
            PictureOption("u88_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u88_s1_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u88_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u88_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Roti yang baru dipanggang ini harum sekali dan renyah.",
        targetHanzi = "刚 烤 出来 的 面包 又 香 又 脆 。",
        targetPinyin = "Gāng kǎo chūlái de miànbāo yòu xiāng yòu cuì .",
        wordChips = listOf("刚:Gāng", "烤:kǎo", "出来:chūlái", "的:de", "面包:miànbāo", "又:yòu", "香:xiāng", "又:yòu", "脆:cuì", "。:."),
        correctAnswer = "刚,烤,出来,的,面包,又,香,又,脆,。",
        audioToSpeak = "刚烤出来的面包又香又脆。"
    ),

    Exercise(
        id = "u88_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s1_p1_m3_1", "烤", "kǎo", "memanggang"),
            MatchPairItem("u88_s1_p1_m3_2", "苦", "kǔ", "pahit"),
            MatchPairItem("u88_s1_p1_m3_3", "烤鸭", "kǎoyā", "bebek panggang"),
            MatchPairItem("u88_s1_p1_m3_4", "脆", "cuì", "renyah / garing")
        )
    ),

    Exercise(
        id = "u88_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanggang",
        sentenceWithBlank = "烤 (________)",
        targetHanzi = "烤",
        targetPinyin = "kǎo",
        correctAnswer = "kao",
        keyboardKeys = listOf("k", "a", "o", "e", "i", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "烤"
    ),

    Exercise(
        id = "u88_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kopi hitam tanpa gula ini rasanya sedikit pahit namun wangi.",
        targetHanzi = "这 杯 黑 咖啡 有点 苦 ， 但是 很 香 。",
        targetPinyin = "Zhè bēi hēi kāfēi yǒudiǎn kǔ , dànshì hěn xiāng .",
        wordChips = listOf("这:Zhè", "杯:bēi", "黑:hēi", "咖啡:kāfēi", "有点:yǒudiǎn", "苦:kǔ", "，:,", "但是:dànshì", "很:hěn", "香:xiāng", "。:."),
        correctAnswer = "这,杯,黑,咖啡,有点,苦,，,但是,很,香,。",
        illustrationRes = 0,
        audioToSpeak = "这杯黑咖啡有点苦，但是很香。"
    ),

    Exercise(
        id = "u88_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 北京 旅游 时 ， 一定 要 尝尝 著名 的 烤鸭 。",
        targetPinyin = "Qù Běijīng lǚyóu shí , yídìng yào chángchang zhùmíng de kǎoyā .",
        targetTranslation = "Saat berwisata ke Beijing, pastikan mencicipi bebek panggang yang terkenal.",
        correctAnswer = "Qù Běijīng lǚyóu shí , yídìng yào chángchang zhùmíng de kǎoyā .\n去 北京 旅游 时 ， 一定 要 尝尝 著名 的 烤鸭 。",
        options = listOf(
            "Qù Běijīng lǚyóu shí , yídìng yào chángchang zhùmíng de kǎoyā .\n去 北京 旅游 时 ， 一定 要 尝尝 著名 的 烤鸭 。",
            "Jīntiān wǎnshang wǒmen zài jiā yìqǐ kàn zúqiú bǐsài .\n今天 晚上 我们 在 家 一起 看 足球 比赛 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí pǎobù .\n他 每天 早上 都 去 公园 练习 跑步 。"
        ),
        audioToSpeak = "去北京旅游时，一定要尝尝著名的烤鸭。"
    ),

    Exercise(
        id = "u88_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "苦",
        targetPinyin = "kǔ",
        targetTranslation = "pahit",
        correctAnswer = "pahit",
        audioToSpeak = "苦",
        pictureOptions = listOf(
            PictureOption("u88_s1_p1_opt7_1", "pahit", "", R.drawable.art_food_tea, true),
            PictureOption("u88_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u88_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u88_s1_p1_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u88_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pahit",
        sentenceWithBlank = "苦 (________)",
        targetHanzi = "苦",
        targetPinyin = "kǔ",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "苦"
    ),

    Exercise(
        id = "u88_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun obat herbal tradisional agak pahit, khasiatnya sangat bagus.",
        targetHanzi = "中药 虽然 有点 苦 ， 但 对 身体 很 有 帮助 。",
        targetPinyin = "Zhōngyào suīrán yǒudiǎn kǔ , dàn duì shēntǐ hěn yǒu bāngzhù .",
        wordChips = listOf("中药:Zhōngyào", "虽然:suīrán", "有点:yǒudiǎn", "苦:kǔ", "，:,", "但:dàn", "对:duì", "身体:shēntǐ", "很:hěn", "有:yǒu", "帮助:bāngzhù", "。:."),
        correctAnswer = "中药,虽然,有点,苦,，,但,对,身体,很,有,帮助,。",
        audioToSpeak = "中药虽然有点苦，但对身体很有帮助。"
    ),

    Exercise(
        id = "u88_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s1_p1_m10_1", "烤", "kǎo", "bakar / panggang"),
            MatchPairItem("u88_s1_p1_m10_2", "苦", "kǔ", "rasa pahit"),
            MatchPairItem("u88_s1_p1_m10_3", "尝尝", "chángchang", "mencicipi"),
            MatchPairItem("u88_s1_p1_m10_4", "杯", "bēi", "cangkir / gelas")
        )
    )
)

val bab88Stage1Part2Exercises = listOf(
    Exercise(
        id = "u88_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辣",
        targetPinyin = "là",
        targetTranslation = "pedas",
        correctAnswer = "pedas",
        audioToSpeak = "辣",
        pictureOptions = listOf(
            PictureOption("u88_s1_p2_opt1_1", "pedas", "", R.drawable.art_weather_hot, true),
            PictureOption("u88_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u88_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u88_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u88_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidangan Sichuan ini harum sekaligus pedas, sangat menggugah selera.",
        targetHanzi = "这 道 四川 菜 又 香 又 辣 ， 特别 下饭 。",
        targetPinyin = "Zhè dào Sìchuān cài yòu xiāng yòu là , tèbié xiàfàn .",
        wordChips = listOf("这:Zhè", "道:dào", "四川:Sìchuān", "菜:cài", "又:yòu", "香:xiāng", "又:yòu", "辣:là", "，:,", "特别:tèbié", "下饭:xiàfàn", "。:."),
        correctAnswer = "这,道,四川,菜,又,香,又,辣,，,特别,下饭,。",
        audioToSpeak = "这道四川菜又香又辣，特别下饭。"
    ),

    Exercise(
        id = "u88_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s1_p2_m3_1", "辣", "là", "pedas"),
            MatchPairItem("u88_s1_p2_m3_2", "零食", "língshí", "camilan / snack"),
            MatchPairItem("u88_s1_p2_m3_3", "清淡", "qīngdàn", "ringan / tidak berat"),
            MatchPairItem("u88_s1_p2_m3_4", "道", "dào", "satuan hidangan")
        )
    ),

    Exercise(
        id = "u88_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pedas",
        sentenceWithBlank = "辣 (________)",
        targetHanzi = "辣",
        targetPinyin = "là",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "辣"
    ),

    Exercise(
        id = "u88_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi menjaga gizi seimbang, sebaiknya kurangi makan camilan sebelum makan malam.",
        targetHanzi = "为了 营养 均衡 ， 饭前 最好 少 吃 零食 。",
        targetPinyin = "Wèile yíngyǎng jūnhéng , fànqián zuìhǎo shǎo chī língshí .",
        wordChips = listOf("为了:Wèile", "营养:yíngyǎng", "均衡:jūnhéng", "，:,", "饭前:fànqián", "最好:zuìhǎo", "少:shǎo", "吃:chī", "零食:língshí", "。:."),
        correctAnswer = "为了,营养,均衡,，,饭前,最好,少,吃,零食,。",
        illustrationRes = 0,
        audioToSpeak = "为了营养均衡，饭前最好少吃零食。"
    ),

    Exercise(
        id = "u88_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 不 太 能 吃 辣 ， 麻烦 做 得 清淡 一点 。",
        targetPinyin = "Wǒ bú tài néng chī là , máfan zuò de qīngdàn yìdiǎn .",
        targetTranslation = "Saya kurang kuat makan pedas, tolong dimasak lebih ringan sedikit.",
        correctAnswer = "Wǒ bú tài néng chī là , máfan zuò de qīngdàn yìdiǎn .\n我 不 太 能 吃 辣 ， 麻烦 做 得 清淡 一点 。",
        options = listOf(
            "Wǒ bú tài néng chī là , máfan zuò de qīngdàn yìdiǎn .\n我 不 太 能 吃 辣 ， 麻烦 做 得 清淡 一点 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "我不太能吃辣，麻烦做得清淡一点。"
    ),

    Exercise(
        id = "u88_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "零食",
        targetPinyin = "língshí",
        targetTranslation = "camilan",
        correctAnswer = "camilan",
        audioToSpeak = "零食",
        pictureOptions = listOf(
            PictureOption("u88_s1_p2_opt7_1", "camilan", "", R.drawable.art_food_cake, true),
            PictureOption("u88_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u88_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u88_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u88_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "camilan / snack",
        sentenceWithBlank = "零食 (________)",
        targetHanzi = "零食",
        targetPinyin = "língshí",
        correctAnswer = "lingshi",
        keyboardKeys = listOf("l", "i", "n", "g", "s", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "零食"
    ),

    Exercise(
        id = "u88_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kacang-kacangan dan buah kering adalah camilan sehat untuk sore hari.",
        targetHanzi = "坚果 和 果干 都 是 很 健康 的 零食 。",
        targetPinyin = "Jiānguǒ hé guǒgān dōu shì hěn jiànkāng de língshí .",
        wordChips = listOf("坚果:Jiānguǒ", "和:hé", "果干:guǒgān", "都:dōu", "是:shì", "很:hěn", "健康:jiànkāng", "的:de", "零食:língshí", "。:."),
        correctAnswer = "坚果,和,果干,都,是,很,健康,的,零食,。",
        audioToSpeak = "坚果和果干都是很健康的零食。"
    ),

    Exercise(
        id = "u88_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s1_p2_m10_1", "辣", "là", "rasa pedas"),
            MatchPairItem("u88_s1_p2_m10_2", "零食", "língshí", "makanan ringan"),
            MatchPairItem("u88_s1_p2_m10_3", "营养", "yíngyǎng", "gizi / nutrisi"),
            MatchPairItem("u88_s1_p2_m10_4", "均衡", "jūnhéng", "seimbang")
        )
    )
)
