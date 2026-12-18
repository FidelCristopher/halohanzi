package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage1Part1Exercises = listOf(
    Exercise(
        id = "u85_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北部",
        targetPinyin = "běibù",
        targetTranslation = "bagian utara",
        correctAnswer = "bagian utara",
        audioToSpeak = "北部",
        pictureOptions = listOf(
            PictureOption("u85_s1_p1_opt1_1", "bagian utara", "", R.drawable.art_pos_up, true),
            PictureOption("u85_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u85_s1_p1_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u85_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u85_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada musim dingin, wilayah bagian utara negara ini sangat dingin dan bersalju.",
        targetHanzi = "冬天 这 个 国家 的 北部 非常 寒冷 。",
        targetPinyin = "Dōngtiān zhè gè guójiā de běibù fēicháng hánlěng .",
        wordChips = listOf("冬天:Dōngtiān", "这:zhè", "个:gè", "国家:guójiā", "的:de", "北部:běibù", "非常:fēicháng", "寒冷:hánlěng", "。:."),
        correctAnswer = "冬天,这,个,国家,的,北部,非常,寒冷,。",
        audioToSpeak = "冬天这个国家的北部非常寒冷。"
    ),

    Exercise(
        id = "u85_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s1_p1_m3_1", "北部", "běibù", "bagian utara"),
            MatchPairItem("u85_s1_p1_m3_2", "从中", "cóngzhōng", "dari antaranya"),
            MatchPairItem("u85_s1_p1_m3_3", "位于", "wèiyú", "terletak di"),
            MatchPairItem("u85_s1_p1_m3_4", "草原", "cǎoyuán", "padang rumput")
        )
    ),

    Exercise(
        id = "u85_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian utara",
        sentenceWithBlank = "北部 (________)",
        targetHanzi = "北部",
        targetPinyin = "běibù",
        correctAnswer = "beibu",
        keyboardKeys = listOf("b", "e", "i", "u", "a", "o", "n", "g", "c", "d", "h", "k"),
        audioToSpeak = "北部"
    ),

    Exercise(
        id = "u85_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari perjalanan geografi ini, kami belajar banyak pengetahuan baru.",
        targetHanzi = "我们 从中 学到 了 很多 地理 知识 。",
        targetPinyin = "Wǒmen cóngzhōng xuédào le hěnduō dìlǐ zhīshi .",
        wordChips = listOf("我们:Wǒmen", "从中:cóngzhōng", "学到:xuédào", "了:le", "很多:hěnduō", "地理:dìlǐ", "知识:zhīshi", "。:."),
        correctAnswer = "我们,从中,学到,了,很多,地理,知识,。",
        illustrationRes = 0,
        audioToSpeak = "我们从中学到了很多地理知识。"
    ),

    Exercise(
        id = "u85_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 片 广阔 的 草原 位于 国家 的 北部 。",
        targetPinyin = "Zhè piàn guǎngkuò de cǎoyuán wèiyú guójiā de běibù .",
        targetTranslation = "Padang rumput yang luas ini terletak di bagian utara negara.",
        correctAnswer = "Zhè piàn guǎngkuò de cǎoyuán wèiyú guójiā de běibù .\n这 片 广阔 的 草原 位于 国家 的 北部 。",
        options = listOf(
            "Zhè piàn guǎngkuò de cǎoyuán wèiyú guójiā de běibù .\n这 片 广阔 的 草原 位于 国家 的 北部 。",
            "Jīntiān wǎnshang wǒmen quánjiā zài jiā chī jiǎozi .\n今天 晚上 我们 全家 在 家 吃 饺子 。",
            "Tā měitiān zǎoshang dōu qù gōngyuán liànxí pǎobù .\n他 每天 早上 都 去 公园 练习 跑步 。"
        ),
        audioToSpeak = "这片广阔的草原位于国家的北部。"
    ),

    Exercise(
        id = "u85_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从中",
        targetPinyin = "cóngzhōng",
        targetTranslation = "dari antaranya",
        correctAnswer = "dari antaranya",
        audioToSpeak = "从中",
        pictureOptions = listOf(
            PictureOption("u85_s1_p1_opt7_1", "dari antaranya", "", R.drawable.art_pos_in, true),
            PictureOption("u85_s1_p1_opt7_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u85_s1_p1_opt7_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u85_s1_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u85_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari antaranya",
        sentenceWithBlank = "从中 (________)",
        targetHanzi = "从中",
        targetPinyin = "cóngzhōng",
        correctAnswer = "congzhong",
        keyboardKeys = listOf("c", "o", "n", "g", "z", "h", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "从中"
    ),

    Exercise(
        id = "u85_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ada banyak rute perjalanan di peta, silakan pilih satu dari antaranya.",
        targetHanzi = "地图 上 有 很多 路线 ， 请 从中 挑选 一 条 。",
        targetPinyin = "Dìtú shàng yǒu hěnduō lùxiàn , qǐng cóngzhōng tiāoxuǎn yì tiáo .",
        wordChips = listOf("地图:Dìtú", "上:shàng", "有:yǒu", "很多:hěnduō", "路线:lùxiàn", "，:,", "请:qǐng", "从中:cóngzhōng", "挑选:tiāoxuǎn", "一:yì", "条:tiáo", "。:."),
        correctAnswer = "地图,上,有,很多,路线,，,请,从中,挑选,一,条,。",
        audioToSpeak = "地图上有很多路线，请从中挑选一条。"
    ),

    Exercise(
        id = "u85_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s1_p1_m10_1", "北部", "běibù", "wilayah utara"),
            MatchPairItem("u85_s1_p1_m10_2", "从中", "cóngzhōng", "dari dalamnya"),
            MatchPairItem("u85_s1_p1_m10_3", "广阔", "guǎngkuò", "luas membentang"),
            MatchPairItem("u85_s1_p1_m10_4", "地理", "dìlǐ", "geografi")
        )
    )
)

val bab85Stage1Part2Exercises = listOf(
    Exercise(
        id = "u85_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到底",
        targetPinyin = "dàodǐ",
        targetTranslation = "sampai akhir / sebenarnya",
        correctAnswer = "sampai akhir / sebenarnya",
        audioToSpeak = "到底",
        pictureOptions = listOf(
            PictureOption("u85_s1_p2_opt1_1", "sampai akhir / sebenarnya", "", R.drawable.art_pos_down, true),
            PictureOption("u85_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u85_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u85_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u85_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebenarnya berapa kilometer jarak dari sini sampai ke tepi laut?",
        targetHanzi = "从 这里 到 海边 到底 有 多 远 ？",
        targetPinyin = "Cóng zhèlǐ dào hǎibiān dàodǐ yǒu duō yuǎn ?",
        wordChips = listOf("从:Cóng", "这里:zhèlǐ", "到:dào", "海边:hǎibiān", "到底:dàodǐ", "有:yǒu", "多:duō", "远:yuǎn", "？:?"),
        correctAnswer = "从,这里,到,海边,到底,有,多,远,？",
        audioToSpeak = "从这里到海边到底有多远？"
    ),

    Exercise(
        id = "u85_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s1_p2_m3_1", "到底", "dàodǐ", "sebenarnya / akhir"),
            MatchPairItem("u85_s1_p2_m3_2", "东部", "dōngbù", "bagian timur"),
            MatchPairItem("u85_s1_p2_m3_3", "沿海", "yánhǎi", "pesisir pantai"),
            MatchPairItem("u85_s1_p2_m3_4", "发达", "fādá", "maju / berkembang")
        )
    ),

    Exercise(
        id = "u85_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya / sampai akhir",
        sentenceWithBlank = "到底 (________)",
        targetHanzi = "到底",
        targetPinyin = "dàodǐ",
        correctAnswer = "daodi",
        keyboardKeys = listOf("d", "a", "o", "i", "e", "u", "n", "g", "b", "c", "h", "k"),
        audioToSpeak = "到底"
    ),

    Exercise(
        id = "u85_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perekonomian di wilayah pesisir bagian timur berkembang sangat maju.",
        targetHanzi = "东部 沿海 地区 的 经济 非常 发达 。",
        targetPinyin = "Dōngbù yánhǎi dìqū de jīngjì fēicháng fādá .",
        wordChips = listOf("东部:Dōngbù", "沿海:yánhǎi", "地区:dìqū", "的:de", "经济:jīngjì", "非常:fēicháng", "发达:fādá", "。:."),
        correctAnswer = "东部,沿海,地区,的,经济,非常,发达,。",
        illustrationRes = 0,
        audioToSpeak = "东部沿海地区的经济非常发达。"
    ),

    Exercise(
        id = "u85_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 港口 城市 位于 国家 的 东部 海岸 。",
        targetPinyin = "Zhèzuò gǎngkǒu chéngshì wèiyú guójiā de dōngbù hǎi’àn .",
        targetTranslation = "Kota pelabuhan ini terletak di pesisir bagian timur negara.",
        correctAnswer = "Zhèzuò gǎngkǒu chéngshì wèiyú guójiā de dōngbù hǎi’àn .\n这座 港口 城市 位于 国家 的 东部 海岸 。",
        options = listOf(
            "Zhèzuò gǎngkǒu chéngshì wèiyú guójiā de dōngbù hǎi’àn .\n这座 港口 城市 位于 国家 的 东部 海岸 。",
            "Mèimei xǐhuan zài fángjiān lǐ tīng yīnyuè huà fēngjǐng .\n妹妹 喜欢 在 房间 里 听 音乐 画 风景 。",
            "Wǒmen bān míngtiān xiàwǔ yào qù cānguān kējìguǎn .\n我们 班 明天 下午 要 去 参观 科技馆 。"
        ),
        audioToSpeak = "这座港口城市位于国家的东部海岸。"
    ),

    Exercise(
        id = "u85_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东部",
        targetPinyin = "dōngbù",
        targetTranslation = "bagian timur",
        correctAnswer = "bagian timur",
        audioToSpeak = "东部",
        pictureOptions = listOf(
            PictureOption("u85_s1_p2_opt7_1", "bagian timur", "", R.drawable.art_weather_sunny, true),
            PictureOption("u85_s1_p2_opt7_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u85_s1_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u85_s1_p2_opt7_4", "belajar", "", R.drawable.art_edu_study, false)
        )
    ),

    Exercise(
        id = "u85_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian timur",
        sentenceWithBlank = "东部 (________)",
        targetHanzi = "东部",
        targetPinyin = "dōngbù",
        correctAnswer = "dongbu",
        keyboardKeys = listOf("d", "o", "n", "g", "b", "u", "a", "e", "i", "c", "h", "k"),
        audioToSpeak = "东部"
    ),

    Exercise(
        id = "u85_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau kita tekun sampai akhir, pasti bisa mencapai puncak gunung.",
        targetHanzi = "只要 坚持 到底 ， 我们 就 一定 能 到达 山顶 。",
        targetPinyin = "Zhǐyào jiānchí dàodǐ , wǒmen jiù yídìng néng dàodá shāndǐng .",
        wordChips = listOf("只要:Zhǐyào", "坚持:jiānchí", "到底:dàodǐ", "，:,", "我们:wǒmen", "就:jiù", "一定:yídìng", "能:néng", "到达:dàodá", "山顶:shāndǐng", "。:."),
        correctAnswer = "只要,坚持,到底,，,我们,就,一定,能,到达,山顶,。",
        audioToSpeak = "只要坚持到底，我们就一定能到达山顶。"
    ),

    Exercise(
        id = "u85_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s1_p2_m10_1", "到底", "dàodǐ", "hingga tuntas"),
            MatchPairItem("u85_s1_p2_m10_2", "东部", "dōngbù", "wilayah timur"),
            MatchPairItem("u85_s1_p2_m10_3", "坚持", "jiānchí", "bertahan tekun"),
            MatchPairItem("u85_s1_p2_m10_4", "港口", "gǎngkǒu", "pelabuhan")
        )
    )
)
