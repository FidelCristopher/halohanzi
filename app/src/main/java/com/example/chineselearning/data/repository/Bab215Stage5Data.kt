package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab215Stage5Part1Exercises = listOf(
    Exercise(
        id = "u215_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "排队等了半小时有几个人开始不耐烦了",
        targetPinyin = "Páiduì děng le bàn xiǎoshí yǒu jǐ gè rén kāishǐ búnàifán le",
        targetTranslation = "Mengantre setengah jam beberapa orang mulai tidak sabar.",
        dialogueSpeakerText = "台风让沿海地区遭受了严重的经济损失",
        dialogueSpeakerPinyin = "Táifēng ràng yánhǎi dìqū zāoshòu le yánzhòng de jīngjì sǔnshī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("半:bàn", "几:jǐ", "个:gè", "人:rén", "有:yǒu", "开始:kāishǐ", "等:děng", "不耐烦:búnàifán", "小时:xiǎoshí", "了:le", "了:le", "排队:Páiduì"),
        correctAnswer = "排队,等,了,半,小时,有,几,个,人,开始,不耐烦,了",
        audioToSpeak = "排队等了半小时有几个人开始不耐烦了"
    ),
    Exercise(
        id = "u215_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "台风让沿海地区遭受了严重的经济损失",
        targetPinyin = "Táifēng ràng yánhǎi dìqū zāoshòu le yánzhòng de jīngjì sǔnshī",
        targetTranslation = "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
        dialogueSpeakerText = "排队等了半小时有几个人开始不耐烦了",
        dialogueSpeakerPinyin = "Páiduì děng le bàn xiǎoshí yǒu jǐ gè rén kāishǐ búnàifán le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("地区:dìqū", "台风:Táifēng", "经济:jīngjì", "沿海:yánhǎi", "让:ràng", "的:de", "严重:yánzhòng", "了:le", "损失:sǔnshī", "遭受:zāoshòu"),
        correctAnswer = "台风,让,沿海,地区,遭受,了,严重,的,经济,损失",
        audioToSpeak = "台风让沿海地区遭受了严重的经济损失"
    ),
    Exercise(
        id = "u215_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "排队等了半小时有几个人开始不耐烦了",
        targetPinyin = "Páiduì děng le bàn xiǎoshí yǒu jǐ gè rén kāishǐ búnàifán le",
        targetTranslation = "Mengantre setengah jam beberapa orang mulai tidak sabar.",
        sentenceWithBlank = "____ 等 了 半 小时 有 几 个 人 开始 不耐烦 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("排队:Páiduì", "了:le", "半:bàn", "几:jǐ"),
        correctAnswer = "排队,了",
        audioToSpeak = "排队等了半小时有几个人开始不耐烦了"
    ),
    Exercise(
        id = "u215_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "台风让沿海地区遭受了严重的经济损失",
        targetPinyin = "Táifēng ràng yánhǎi dìqū zāoshòu le yánzhòng de jīngjì sǔnshī",
        targetTranslation = "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
        sentenceWithBlank = "____ 让 沿海 地区 遭受 了 严重 的 经济 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("台风:Táifēng", "损失:sǔnshī", "地区:dìqū", "经济:jīngjì"),
        correctAnswer = "台风,损失",
        audioToSpeak = "台风让沿海地区遭受了严重的经济损失"
    ),
    Exercise(
        id = "u215_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不耐烦",
        targetPinyin = "búnàifán",
        targetTranslation = "tidak sabaran / jengkel",
        correctAnswer = "tidak sabaran / jengkel",
        audioToSpeak = "不耐烦",
        pictureOptions = listOf(
            PictureOption("u215_s5_p1_opt1_1", "tidak sabaran / jengkel", "", R.drawable.art_rel_care, true),
            PictureOption("u215_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u215_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u215_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u215_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遭受",
        targetPinyin = "zāoshòu",
        targetTranslation = "mengalami",
        correctAnswer = "mengalami",
        audioToSpeak = "遭受",
        pictureOptions = listOf(
            PictureOption("u215_s5_p1_opt2_1", "mengalami", "", R.drawable.art_nature_flower, true),
            PictureOption("u215_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u215_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u215_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u215_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逗",
        targetPinyin = "dòu",
        targetTranslation = "menggoda / menghibur",
        correctAnswer = "menggoda / menghibur",
        audioToSpeak = "逗",
        pictureOptions = listOf(
            PictureOption("u215_s5_p1_q3_pc1_opt2", "menggoda / menghibur", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u215_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u215_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u215_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u215_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s5_p1_m3_1", "不耐烦", "búnàifán", "tidak sabaran / jengkel"),
            MatchPairItem("u215_s5_p1_m3_2", "遭受", "zāoshòu", "mengalami"),
            MatchPairItem("u215_s5_p1_m3_3", "逗", "dòu", "menggoda / menghibur")
        )
    ),

    Exercise(
        id = "u215_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak sabaran / jengkel",
        sentenceWithBlank = "不耐烦 (________)",
        targetHanzi = "不耐烦",
        targetPinyin = "búnàifán",
        correctAnswer = "bunaifan",
        keyboardKeys = listOf("b", "u", "n", "a", "i", "f", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "不耐烦"
    ),

    Exercise(
        id = "u215_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami",
        sentenceWithBlank = "遭受 (________)",
        targetHanzi = "遭受",
        targetPinyin = "zāoshòu",
        correctAnswer = "zaoshou",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "u", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "遭受"
    ),

    Exercise(
        id = "u215_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "排队 等 了 半 小时 有 几 个 人 开始 不耐烦 了",
        targetPinyin = "Páiduì děng le bàn xiǎoshí yǒu jǐ gè rén kāishǐ búnàifán le",
        targetTranslation = "Mengantre setengah jam beberapa orang mulai tidak sabar.",
        correctAnswer = "Mengantre setengah jam beberapa orang mulai tidak sabar.",
        audioToSpeak = "排队等了半小时有几个人开始不耐烦了",
        options = listOf(
            "Mengantre setengah jam beberapa orang mulai tidak sabar.",
            "Cuaca hari ini sejuk, sangat cocok untuk mendaki santai di luar.",
            "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
            "Film populer ini diadaptasi dari novel berjudul sama."
        )
    ),

    Exercise(
        id = "u215_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "台风 让 沿海 地区 遭受 了 严重 的 经济 损失",
        targetPinyin = "Táifēng ràng yánhǎi dìqū zāoshòu le yánzhòng de jīngjì sǔnshī",
        targetTranslation = "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
        correctAnswer = "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
        illustrationRes = 0,
        audioToSpeak = "台风让沿海地区遭受了严重的经济损失",
        options = listOf(
            "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
            "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.",
            "Berbicara pada orang tua harus sabar, jangan tidak sabaran.",
            "Pohon apel di halaman tahun ini berbuah sangat banyak."
        )
    ),

    Exercise(
        id = "u215_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengantre setengah jam beberapa orang mulai tidak sabar.",
        targetHanzi = "排队 等 了 半 小时 有 几 个 人 开始 不耐烦 了",
        targetPinyin = "Páiduì děng le bàn xiǎoshí yǒu jǐ gè rén kāishǐ búnàifán le",
        wordChips = listOf("半:bàn", "几:jǐ", "个:gè", "人:rén", "有:yǒu", "开始:kāishǐ", "等:děng", "不耐烦:búnàifán", "小时:xiǎoshí", "了:le", "了:le", "排队:Páiduì"),
        correctAnswer = "排队,等,了,半,小时,有,几,个,人,开始,不耐烦,了",
        illustrationRes = 0,
        audioToSpeak = "排队等了半小时有几个人开始不耐烦了"
    ),

    Exercise(
        id = "u215_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Topan membuat wilayah pesisir mengalami kerugian ekonomi berat.",
        targetHanzi = "台风 让 沿海 地区 遭受 了 严重 的 经济 损失",
        targetPinyin = "Táifēng ràng yánhǎi dìqū zāoshòu le yánzhòng de jīngjì sǔnshī",
        wordChips = listOf("地区:dìqū", "台风:Táifēng", "经济:jīngjì", "沿海:yánhǎi", "让:ràng", "的:de", "严重:yánzhòng", "了:le", "损失:sǔnshī", "遭受:zāoshòu"),
        correctAnswer = "台风,让,沿海,地区,遭受,了,严重,的,经济,损失",
        audioToSpeak = "台风让沿海地区遭受了严重的经济损失"
    )
)

val bab215Stage5Part2Exercises = listOf(
    Exercise(
        id = "u215_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遭受",
        targetPinyin = "zāoshòu",
        targetTranslation = "mengalami",
        correctAnswer = "mengalami",
        audioToSpeak = "遭受",
        pictureOptions = listOf(
            PictureOption("u215_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u215_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u215_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u215_s5_p2_opt1_1", "mengalami", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u215_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逗",
        targetPinyin = "dòu",
        targetTranslation = "menggoda / menghibur",
        correctAnswer = "menggoda / menghibur",
        audioToSpeak = "逗",
        pictureOptions = listOf(
            PictureOption("u215_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u215_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u215_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u215_s5_p2_opt2_1", "menggoda / menghibur", "", R.drawable.art_trophy_celebration, true)
        )
    ),

    Exercise(
        id = "u215_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不耐烦",
        targetPinyin = "búnàifán",
        targetTranslation = "tidak sabaran / jengkel",
        correctAnswer = "tidak sabaran / jengkel",
        audioToSpeak = "不耐烦",
        pictureOptions = listOf(
            PictureOption("u215_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u215_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u215_s5_p2_q3_pc1_opt1", "tidak sabaran / jengkel", "", R.drawable.art_rel_care, true),
            PictureOption("u215_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u215_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u215_s5_p2_m3_1", "不耐烦", "búnàifán", "tidak sabaran / jengkel"),
            MatchPairItem("u215_s5_p2_m3_2", "遭受", "zāoshòu", "mengalami"),
            MatchPairItem("u215_s5_p2_m3_3", "逗", "dòu", "menggoda / menghibur")
        )
    ),

    Exercise(
        id = "u215_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami",
        sentenceWithBlank = "遭受 (________)",
        targetHanzi = "遭受",
        targetPinyin = "zāoshòu",
        correctAnswer = "zaoshou",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "u", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "遭受"
    ),

    Exercise(
        id = "u215_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggoda / menghibur",
        sentenceWithBlank = "逗 (________)",
        targetHanzi = "逗",
        targetPinyin = "dòu",
        correctAnswer = "dou",
        keyboardKeys = listOf("d", "o", "u", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "逗"
    ),

    Exercise(
        id = "u215_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 拿着 玩具 逗 得 小 孙子 哈哈 大笑",
        targetPinyin = "Yéye názhe wánjù dòu de xiǎo sūnzi hāhā dàxiào",
        targetTranslation = "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.",
        correctAnswer = "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.",
        audioToSpeak = "爷爷拿着玩具逗得小孙子哈哈大笑",
        options = listOf(
            "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.",
            "Banyak penemuan hebat lahir dari kebutuhan sehari-hari.",
            "Film populer ini diadaptasi dari novel berjudul sama.",
            "Penutup artikel ini ditulis sangat kuat."
        )
    ),

    Exercise(
        id = "u215_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "对 老人 说话 要 有 耐心 千万 别 不耐烦",
        targetPinyin = "Duì lǎorén shuōhuà yào yǒu nàixīn qiānwàn bié búnàifán",
        targetTranslation = "Berbicara pada orang tua harus sabar, jangan tidak sabaran.",
        correctAnswer = "Berbicara pada orang tua harus sabar, jangan tidak sabaran.",
        illustrationRes = 0,
        audioToSpeak = "对老人说话要有耐心千万别不耐烦",
        options = listOf(
            "Berbicara pada orang tua harus sabar, jangan tidak sabaran.",
            "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.",
            "Pohon apel di halaman tahun ini berbuah sangat banyak.",
            "Benda apa pun di bumi akan mengalami gaya gravitasi."
        )
    ),

    Exercise(
        id = "u215_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek memegang mainan menghibur cucu kecil hingga tertawa terbahak.",
        targetHanzi = "爷爷 拿着 玩具 逗 得 小 孙子 哈哈 大笑",
        targetPinyin = "Yéye názhe wánjù dòu de xiǎo sūnzi hāhā dàxiào",
        wordChips = listOf("拿着:názhe", "爷爷:Yéye", "逗:dòu", "大笑:dàxiào", "得:de", "孙子:sūnzi", "小:xiǎo", "哈哈:hāhā", "玩具:wánjù"),
        correctAnswer = "爷爷,拿着,玩具,逗,得,小,孙子,哈哈,大笑",
        illustrationRes = 0,
        audioToSpeak = "爷爷拿着玩具逗得小孙子哈哈大笑"
    ),

    Exercise(
        id = "u215_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbicara pada orang tua harus sabar, jangan tidak sabaran.",
        targetHanzi = "对 老人 说话 要 有 耐心 千万 别 不耐烦",
        targetPinyin = "Duì lǎorén shuōhuà yào yǒu nàixīn qiānwàn bié búnàifán",
        wordChips = listOf("对:Duì", "不耐烦:búnàifán", "有:yǒu", "说话:shuōhuà", "耐心:nàixīn", "要:yào", "千万:qiānwàn", "老人:lǎorén", "别:bié"),
        correctAnswer = "对,老人,说话,要,有,耐心,千万,别,不耐烦",
        audioToSpeak = "对老人说话要有耐心千万别不耐烦"
    )
)
