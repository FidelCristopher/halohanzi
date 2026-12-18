package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage2Part1Exercises = listOf(
    Exercise(
        id = "u85_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对面",
        targetPinyin = "duìmiàn",
        targetTranslation = "seberang / hadapan",
        correctAnswer = "seberang / hadapan",
        audioToSpeak = "对面",
        pictureOptions = listOf(
            PictureOption("u85_s2_p1_opt1_1", "seberang / hadapan", "", R.drawable.art_pos_front, true),
            PictureOption("u85_s2_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u85_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u85_s2_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u85_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tepat di seberang sekolah kami terdapat sebuah perpustakaan besar.",
        targetHanzi = "我们 学校 的 对面 有 一 座 大 图书馆 。",
        targetPinyin = "Wǒmen xuéxiào de duìmiàn yǒu yí zuò dà túshūguǎn .",
        wordChips = listOf("我们:Wǒmen", "学校:xuéxiào", "的:de", "对面:duìmiàn", "有:yǒu", "一:yí", "座:zuò", "大:dà", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "我们,学校,的,对面,有,一,座,大,图书馆,。",
        audioToSpeak = "我们学校的对面有一座大图书馆。"
    ),

    Exercise(
        id = "u85_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s2_p1_m3_1", "对面", "duìmiàn", "seberang / hadapan"),
            MatchPairItem("u85_s2_p1_m3_2", "方面", "fāngmiàn", "aspek / bidang"),
            MatchPairItem("u85_s2_p1_m3_3", "周围", "zhōuwéi", "sekeliling"),
            MatchPairItem("u85_s2_p1_m3_4", "中央", "zhōngyāng", "pusat / tengah")
        )
    ),

    Exercise(
        id = "u85_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seberang / hadapan",
        sentenceWithBlank = "对面 (________)",
        targetHanzi = "对面",
        targetPinyin = "duìmiàn",
        correctAnswer = "duimian",
        keyboardKeys = listOf("d", "u", "i", "m", "a", "n", "e", "o", "g", "b", "c", "h"),
        audioToSpeak = "对面"
    ),

    Exercise(
        id = "u85_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua kota ini memiliki keunggulan masing-masing dalam aspek iklim dan transportasi.",
        targetHanzi = "两 座 城市 在 气候 和 交通 方面 各有 特点 。",
        targetPinyin = "Liǎng zuò chéngshì zài qìhòu hé jiāotōng fāngmiàn gèyǒu tèdiǎn .",
        wordChips = listOf("两:Liǎng", "座:zuò", "城市:chéngshì", "在:zài", "气候:qìhòu", "和:hé", "交通:jiāotōng", "方面:fāngmiàn", "各有:gèyǒu", "特点:tèdiǎn", "。:."),
        correctAnswer = "两,座,城市,在,气候,和,交通,方面,各有,特点,。",
        illustrationRes = 0,
        audioToSpeak = "两座城市在气候和交通方面各有特点。"
    ),

    Exercise(
        id = "u85_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 地理 方面 很 感兴趣 ， 喜欢 研究 地图 。",
        targetPinyin = "Wǒ zài dìlǐ fāngmiàn hěn gǎnxìngqù , xǐhuan yánjiū dìtú .",
        targetTranslation = "Saya sangat tertarik pada bidang geografi dan suka mempelajari peta.",
        correctAnswer = "Wǒ zài dìlǐ fāngmiàn hěn gǎnxìngqù , xǐhuan yánjiū dìtú .\n我 在 地理 方面 很 感兴趣 ， 喜欢 研究 地图 。",
        options = listOf(
            "Wǒ zài dìlǐ fāngmiàn hěn gǎnxìngqù , xǐhuan yánjiū dìtú .\n我 在 地理 方面 很 感兴趣 ， 喜欢 研究 地图 。",
            "Zhè jiā cāntīng de miàntiáo wèidao tèbié xiāngtián kěkǒu .\n这 家 餐厅 的 面条 味道 特别 香甜 可口 。",
            "Wǒ zài túshūguǎn jiè le sān běn lìshǐ gùshi shū .\n我 在 图书馆 借 了 三 本 历史 故事 书 。"
        ),
        audioToSpeak = "我在地理方面很感兴趣，喜欢研究地图。"
    ),

    Exercise(
        id = "u85_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方面",
        targetPinyin = "fāngmiàn",
        targetTranslation = "aspek / sisi",
        correctAnswer = "aspek / sisi",
        audioToSpeak = "方面",
        pictureOptions = listOf(
            PictureOption("u85_s2_p1_opt7_1", "aspek / sisi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u85_s2_p1_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u85_s2_p1_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u85_s2_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u85_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aspek / sisi",
        sentenceWithBlank = "方面 (________)",
        targetHanzi = "方面",
        targetPinyin = "fāngmiàn",
        correctAnswer = "fangmian",
        keyboardKeys = listOf("f", "a", "n", "g", "m", "i", "e", "o", "u", "b", "c", "h"),
        audioToSpeak = "方面"
    ),

    Exercise(
        id = "u85_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di seberang jalan itu baru dibuka sebuah taman bunga yang indah.",
        targetHanzi = "马路 对面 新 建 了 一个 漂亮 的 公园 。",
        targetPinyin = "Mǎlù duìmiàn xīn jiàn le yígè piàoliang de gōngyuán .",
        wordChips = listOf("马路:Mǎlù", "对面:duìmiàn", "新:xīn", "建:jiàn", "了:le", "一个:yígè", "漂亮:piàoliang", "的:de", "公园:gōngyuán", "。:."),
        correctAnswer = "马路,对面,新,建,了,一个,漂亮,的,公园,。",
        audioToSpeak = "马路对面新建了一个漂亮的公园。"
    ),

    Exercise(
        id = "u85_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s2_p1_m10_1", "对面", "duìmiàn", "di seberang"),
            MatchPairItem("u85_s2_p1_m10_2", "方面", "fāngmiàn", "segi / bidang"),
            MatchPairItem("u85_s2_p1_m10_3", "气候", "qìhòu", "iklim"),
            MatchPairItem("u85_s2_p1_m10_4", "研究", "yánjiū", "meneliti")
        )
    )
)

val bab85Stage2Part2Exercises = listOf(
    Exercise(
        id = "u85_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海洋",
        targetPinyin = "hǎiyáng",
        targetTranslation = "samudra / lautan",
        correctAnswer = "samudra / lautan",
        audioToSpeak = "海洋",
        pictureOptions = listOf(
            PictureOption("u85_s2_p2_opt1_1", "samudra / lautan", "", R.drawable.art_food_water, true),
            PictureOption("u85_s2_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u85_s2_p2_opt1_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u85_s2_p2_opt1_4", "piala", "", R.drawable.art_trophy_celebration, false)
        )
    ),

    Exercise(
        id = "u85_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Samudra menutupi sebagian besar luas permukaan bumi kita.",
        targetHanzi = "海洋 占 了 地球 表面 的 大部分 面积 。",
        targetPinyin = "Hǎiyáng zhàn le dìqiú biǎomiàn de dàbùfen miànjī .",
        wordChips = listOf("海洋:Hǎiyáng", "占:zhàn", "了:le", "地球:dìqiú", "表面:biǎomiàn", "的:de", "大部分:dàbùfen", "面积:miànjī", "。:."),
        correctAnswer = "海洋,占,了,地球,表面,的,大部分,面积,。",
        audioToSpeak = "海洋占了地球表面的大部分面积。"
    ),

    Exercise(
        id = "u85_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s2_p2_m3_1", "海洋", "hǎiyáng", "samudra / lautan"),
            MatchPairItem("u85_s2_p2_m3_2", "江", "jiāng", "sungai besar"),
            MatchPairItem("u85_s2_p2_m3_3", "地球", "dìqiú", "bumi"),
            MatchPairItem("u85_s2_p2_m3_4", "面积", "miànjī", "luas wilayah")
        )
    ),

    Exercise(
        id = "u85_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "samudra / lautan",
        sentenceWithBlank = "海洋 (________)",
        targetHanzi = "海洋",
        targetPinyin = "hǎiyáng",
        correctAnswer = "haiyang",
        keyboardKeys = listOf("h", "a", "i", "y", "n", "g", "e", "o", "u", "b", "c", "d"),
        audioToSpeak = "海洋"
    ),

    Exercise(
        id = "u85_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai Yangtze adalah sungai terpanjang di Tiongkok.",
        targetHanzi = "长江 是 中国 最 长 的 一 条 大 江 。",
        targetPinyin = "Chángjiāng shì Zhōngguó zuì cháng de yì tiáo dà jiāng .",
        wordChips = listOf("长江:Chángjiāng", "是:shì", "中国:Zhōngguó", "最:zuì", "长:cháng", "的:de", "一:yì", "条:tiáo", "大:dà", "江:jiāng", "。:."),
        correctAnswer = "长江,是,中国,最,长,的,一,条,大,江,。",
        illustrationRes = 0,
        audioToSpeak = "长江是中国最长的一条大江。"
    ),

    Exercise(
        id = "u85_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 海洋 生态 环境 是 全人类 共同 的 责任 。",
        targetPinyin = "Bǎohù hǎiyáng shēngtài huánjìng shì quánrénlèi gòngtóng de zérèn .",
        targetTranslation = "Melindungi lingkungan ekosistem laut adalah tanggung jawab bersama umat manusia.",
        correctAnswer = "Bǎohù hǎiyáng shēngtài huánjìng shì quánrénlèi gòngtóng de zérèn .\n保护 海洋 生态 环境 是 全人类 共同 的 责任 。",
        options = listOf(
            "Bǎohù hǎiyáng shēngtài huánjìng shì quánrénlèi gòngtóng de zérèn .\n保护 海洋 生态 环境 是 全人类 共同 的 责任 。",
            "Zhè běn xiǎoshuō de gùshi qíngjié fēicháng gǎnrén dòngtīng .\n这 本 小说 的 故事 情节 非常 感人 动听 。",
            "Míngtiān xiàwǔ wǒmen qù tǐyùguǎn dǎ lánqiú hé pīngpāngqiú .\n明天 下午 我们 去 体育馆 打 篮球 和 乒乓球 。"
        ),
        audioToSpeak = "保护海洋生态环境是全人类共同的责任。"
    ),

    Exercise(
        id = "u85_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "江",
        targetPinyin = "jiāng",
        targetTranslation = "sungai besar",
        correctAnswer = "sungai besar",
        audioToSpeak = "江",
        pictureOptions = listOf(
            PictureOption("u85_s2_p2_opt7_1", "sungai besar", "", R.drawable.art_nature_flower, true),
            PictureOption("u85_s2_p2_opt7_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u85_s2_p2_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u85_s2_p2_opt7_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u85_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungai besar",
        sentenceWithBlank = "江 (________)",
        targetHanzi = "江",
        targetPinyin = "jiāng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "江"
    ),

    Exercise(
        id = "u85_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam hari berjalan santai di tepi sungai anginnya sejuk sekali.",
        targetHanzi = "晚上 在 江 边 散步 ， 微风 非常 凉爽 。",
        targetPinyin = "Wǎnshang zài jiāng biān sànbù , wēifēng fēicháng liángshuǎng .",
        wordChips = listOf("晚上:Wǎnshang", "在:zài", "江:jiāng", "边:biān", "散步:sànbù", "，:,", "微风:wēifēng", "非常:fēicháng", "凉爽:liángshuǎng", "。:."),
        correctAnswer = "晚上,在,江,边,散步,，,微风,非常,凉爽,。",
        audioToSpeak = "晚上在江边散步，微风非常凉爽。"
    ),

    Exercise(
        id = "u85_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s2_p2_m10_1", "海洋", "hǎiyáng", "lautan luas"),
            MatchPairItem("u85_s2_p2_m10_2", "江", "jiāng", "sungai besar"),
            MatchPairItem("u85_s2_p2_m10_3", "长江", "Chángjiāng", "Sungai Yangtze"),
            MatchPairItem("u85_s2_p2_m10_4", "生态", "shēngtài", "ekosistem")
        )
    )
)
