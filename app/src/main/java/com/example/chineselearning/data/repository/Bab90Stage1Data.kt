package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab90Stage1Part1Exercises = listOf(
    Exercise(
        id = "u90_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "餐厅",
        targetPinyin = "cāntīng",
        targetTranslation = "restoran / ruang makan",
        correctAnswer = "restoran / ruang makan",
        audioToSpeak = "餐厅",
        pictureOptions = listOf(
            PictureOption("u90_s1_p1_opt1_1", "restoran / ruang makan", "", R.drawable.art_action_eat, true),
            PictureOption("u90_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u90_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u90_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u90_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pergi makan malam di restoran resmi sebaiknya mengenakan pakaian rapi.",
        targetHanzi = "去 正式 餐厅 用餐 最好 穿 得 整齐 一些 。",
        targetPinyin = "Qù zhèngshì cāntīng yòngcān zuìhǎo chuān de zhěngqí yìxiē .",
        wordChips = listOf("去:Qù", "正式:zhèngshì", "餐厅:cāntīng", "用餐:yòngcān", "最好:zuìhǎo", "穿:chuān", "得:de", "整齐:zhěngqí", "一些:yìxiē", "。:."),
        correctAnswer = "去,正式,餐厅,用餐,最好,穿,得,整齐,一些,。",
        audioToSpeak = "去正式餐厅用餐最好穿得整齐一些。"
    ),

    Exercise(
        id = "u90_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s1_p1_m3_1", "餐厅", "cāntīng", "restoran / ruang makan"),
            MatchPairItem("u90_s1_p1_m3_2", "戴", "dài", "memakai aksesori"),
            MatchPairItem("u90_s1_p1_m3_3", "手表", "shǒubiǎo", "jam tangan"),
            MatchPairItem("u90_s1_p1_m3_4", "搭配", "dāpèi", "memadukan gaya")
        )
    ),

    Exercise(
        id = "u90_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "restoran / ruang makan",
        sentenceWithBlank = "餐厅 (________)",
        targetHanzi = "餐厅",
        targetPinyin = "cāntīng",
        correctAnswer = "canting",
        keyboardKeys = listOf("c", "a", "n", "t", "i", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "餐厅"
    ),

    Exercise(
        id = "u90_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia suka memakai jam tangan dan kacamata agar terlihat sangat bersemangat.",
        targetHanzi = "他 喜欢 戴 手表 和 眼镜 ， 显得 很 精神 。",
        targetPinyin = "Tā xǐhuan dài shǒubiǎo hé yǎnjìng , xiǎnde hěn jīngshén .",
        wordChips = listOf("他:Tā", "喜欢:xǐhuan", "戴:dài", "手表:shǒubiǎo", "和:hé", "眼镜:yǎnjìng", "，:,", "显得:xiǎnde", "很:hěn", "精神:jīngshén", "。:."),
        correctAnswer = "他,喜欢,戴,手表,和,眼镜,，,显得,很,精神,。",
        illustrationRes = 0,
        audioToSpeak = "他喜欢戴手表和眼镜，显得很精神。"
    ),

    Exercise(
        id = "u90_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 外面 风 大 ， 出门 记得 戴 上 帽子 。",
        targetPinyin = "Dōngtiān wàimiàn fēng dà , chūmén jìde dài shàng màozi .",
        targetTranslation = "Musim dingin angin di luar kencang, ingat memakai topi saat keluar rumah.",
        correctAnswer = "Dōngtiān wàimiàn fēng dà , chūmén jìde dài shàng màozi .\n冬天 外面 风 大 ， 出门 记得 戴 上 帽子 。",
        options = listOf(
            "Dōngtiān wàimiàn fēng dà , chūmén jìde dài shàng màozi .\n冬天 外面 风 大 ， 出门 记得 戴 上 帽子 。",
            "Jīntiān wǎnshang wǒmen zài jiā yìqǐ kàn zúqiú bǐsài .\n今天 晚上 我们 在 家 一起 看 足球 比赛 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí pǎobù .\n他 每天 早上 都 去 公园 练习 跑步 。"
        ),
        audioToSpeak = "冬天外面风大，出门记得戴上帽子。"
    ),

    Exercise(
        id = "u90_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戴",
        targetPinyin = "dài",
        targetTranslation = "memakai aksesori",
        correctAnswer = "memakai aksesori",
        audioToSpeak = "戴",
        pictureOptions = listOf(
            PictureOption("u90_s1_p1_opt7_1", "memakai aksesori", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u90_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u90_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u90_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u90_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memakai aksesori",
        sentenceWithBlank = "戴 (________)",
        targetHanzi = "戴",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "b", "c", "h", "k"),
        audioToSpeak = "戴"
    ),

    Exercise(
        id = "u90_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dekorasi restoran ini elegan dan suasananya sangat nyaman.",
        targetHanzi = "这家 餐厅 装修 优雅 ， 环境 非常 舒适 。",
        targetPinyin = "Zhèjiā cāntīng zhuāngxiū yōuyǎ , huánjìng fēicháng shūshì .",
        wordChips = listOf("这家:Zhèjiā", "餐厅:cāntīng", "装修:zhuāngxiū", "优雅:yōuyǎ", "，:,", "环境:huánjìng", "非常:fēicháng", "舒适:shūshì", "。:."),
        correctAnswer = "这家,餐厅,装修,优雅,，,环境,非常,舒适,。",
        audioToSpeak = "这家餐厅装修优雅，环境非常舒适。"
    ),

    Exercise(
        id = "u90_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s1_p1_m10_1", "餐厅", "cāntīng", "ruang makan"),
            MatchPairItem("u90_s1_p1_m10_2", "戴", "dài", "kenakan aksesori"),
            MatchPairItem("u90_s1_p1_m10_3", "显得", "xiǎnde", "tampak / terlihat"),
            MatchPairItem("u90_s1_p1_m10_4", "精神", "jīngshén", "segar bersemangat")
        )
    )
)

val bab90Stage1Part2Exercises = listOf(
    Exercise(
        id = "u90_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "符合",
        targetPinyin = "fúhé",
        targetTranslation = "sesuai / cocok",
        correctAnswer = "sesuai / cocok",
        audioToSpeak = "符合",
        pictureOptions = listOf(
            PictureOption("u90_s1_p2_opt1_1", "sesuai / cocok", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u90_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u90_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u90_s1_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u90_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaya busana sederhana ini sangat sesuai dengan selera anak muda.",
        targetHanzi = "这种 简约 风格 非常 符合 年轻人 的 审美 。",
        targetPinyin = "Zhèzhǒng jiǎnyuē fēnggé fēicháng fúhé niánqīngrén de shěnměi .",
        wordChips = listOf("这种:Zhèzhǒng", "简约:jiǎnyuē", "风格:fēnggé", "非常:fēicháng", "符合:fúhé", "年轻人:niánqīngrén", "的:de", "审美:shěnměi", "。:."),
        correctAnswer = "这种,简约,风格,非常,符合,年轻人,的,审美,。",
        audioToSpeak = "这种简约风格非常符合年轻人的审美。"
    ),

    Exercise(
        id = "u90_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s1_p2_m3_1", "符合", "fúhé", "sesuai / memenuhi"),
            MatchPairItem("u90_s1_p2_m3_2", "理发", "lǐfà", "potong rambut"),
            MatchPairItem("u90_s1_p2_m3_3", "发型", "fàxíng", "gaya rambut"),
            MatchPairItem("u90_s1_p2_m3_4", "审美", "shěnměi", "selera estetika")
        )
    ),

    Exercise(
        id = "u90_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesuai / cocok",
        sentenceWithBlank = "符合 (________)",
        targetHanzi = "符合",
        targetPinyin = "fúhé",
        correctAnswer = "fuhe",
        keyboardKeys = listOf("f", "u", "h", "e", "a", "i", "o", "n", "g", "b", "c", "d"),
        audioToSpeak = "符合"
    ),

    Exercise(
        id = "u90_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rambut saya sudah agak panjang, akhir pekan ini ingin pergi potong rambut.",
        targetHanzi = "我 的 头发 长 了 ， 这个 周末 想 去 理发 。",
        targetPinyin = "Wǒ de tóufa cháng le , zhège zhōumò xiǎng qù lǐfà .",
        wordChips = listOf("我:Wǒ", "的:de", "头发:tóufa", "长:cháng", "了:le", "，:,", "这个:zhège", "周末:zhōumò", "想:xiǎng", "去:qù", "理发:lǐfà", "。:."),
        correctAnswer = "我,的,头发,长,了,，,这个,周末,想,去,理发,。",
        illustrationRes = 0,
        audioToSpeak = "我的头发长了，这个周末想去理发。"
    ),

    Exercise(
        id = "u90_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "理发 之后 ， 他 整个 人 看起来 显得 更加 精神 。",
        targetPinyin = "Lǐfà zhīhòu , tā zhěnggè rén kànqǐlái xiǎnde gèngjiā jīngshén .",
        targetTranslation = "Setelah potong rambut, keseluruhan penampilannya terlihat semakin segar.",
        correctAnswer = "Lǐfà zhīhòu , tā zhěnggè rén kànqǐlái xiǎnde gèngjiā jīngshén .\n理发 之后 ， 他 整个 人 看起来 显得 更加 精神 。",
        options = listOf(
            "Lǐfà zhīhòu , tā zhěnggè rén kànqǐlái xiǎnde gèngjiā jīngshén .\n理发 之后 ， 他 整个 人 看起来 显得 更加 精神 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "理发之后，他整个人看起来显得更加精神。"
    ),

    Exercise(
        id = "u90_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理发",
        targetPinyin = "lǐfà",
        targetTranslation = "potong rambut",
        correctAnswer = "potong rambut",
        audioToSpeak = "理发",
        pictureOptions = listOf(
            PictureOption("u90_s1_p2_opt7_1", "potong rambut", "", R.drawable.art_body_hair, true),
            PictureOption("u90_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u90_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u90_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u90_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "potong rambut",
        sentenceWithBlank = "理发 (________)",
        targetHanzi = "理发",
        targetPinyin = "lǐfà",
        correctAnswer = "lifa",
        keyboardKeys = listOf("l", "i", "f", "a", "e", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "理发"
    ),

    Exercise(
        id = "u90_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pakaian kerja ini modelnya rapi dan sepenuhnya memenuhi standar perusahaan.",
        targetHanzi = "这 套 职业装 完全 符合 公司 的 着装 要求 。",
        targetPinyin = "Zhè tào zhíyèzhuāng wánquán fúhé gōngsī de zhuózhuāng yāoqiú .",
        wordChips = listOf("这:Zhè", "套:tào", "职业装:zhíyèzhuāng", "完全:wánquán", "符合:fúhé", "公司:gōngsī", "的:de", "着装:zhuózhuāng", "要求:yāoqiú", "。:."),
        correctAnswer = "这,套,职业装,完全,符合,公司,的,着装,要求,。",
        audioToSpeak = "这套职业装完全符合公司的着装要求。"
    ),

    Exercise(
        id = "u90_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u90_s1_p2_m10_1", "符合", "fúhé", "cocok standar"),
            MatchPairItem("u90_s1_p2_m10_2", "理发", "lǐfà", "pangkas rambut"),
            MatchPairItem("u90_s1_p2_m10_3", "风格", "fēnggé", "gaya / style"),
            MatchPairItem("u90_s1_p2_m10_4", "着装", "zhuózhuāng", "cara berpakaian")
        )
    )
)
