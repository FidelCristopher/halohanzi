package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 73: Perusahaan, Pasar & Pemasaran - STAGE 3
// =========================================================================

val bab73Stage3Part1Exercises = listOf(
    Exercise(
        id = "u73_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竞争",
        targetPinyin = "jìngzhēng",
        targetTranslation = "bersaing / kompetisi",
        correctAnswer = "bersaing / kompetisi",
        audioToSpeak = "竞争",
        pictureOptions = listOf(
            PictureOption("u73_s3_p1_opt1_1", "bersaing / kompetisi", "", R.drawable.art_sport_running, true),
            PictureOption("u73_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u73_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u73_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u73_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Persaingan sehat mendorong perusahaan terus meningkatkan mutu layanan.",
        targetHanzi = "良性 竞争 促使 企业 不断 提升 服务 质量",
        targetPinyin = "Liángxìng jìngzhēng cùshǐ qǐyè búduàn tíshēng fúwù zhìliàng",
        wordChips = listOf("良性:Liángxìng", "竞争:jìngzhēng", "促使:cùshǐ", "企业:qǐyè", "不断:búduàn", "提升:tíshēng", "服务:fúwù", "质量:zhìliàng"),
        correctAnswer = "良性,竞争,促使,企业,不断,提升,服务,质量",
        audioToSpeak = "良性竞争促使企业不断提升服务质量。"
    ),

    Exercise(
        id = "u73_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s3_p1_m3_1", "竞争", "jìngzhēng", "bersaing / kompetisi"),
            MatchPairItem("u73_s3_p1_m3_2", "生意", "shēngyi", "bisnis / dagang"),
            MatchPairItem("u73_s3_p1_m3_3", "企业", "qǐyè", "perusahaan"),
            MatchPairItem("u73_s3_p1_m3_4", "红火", "hónghuo", "ramai / maju pesat")
        )
    ),

    Exercise(
        id = "u73_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersaing / kompetisi",
        sentenceWithBlank = "竞争 (________)",
        targetHanzi = "竞争",
        targetPinyin = "jìngzhēng",
        correctAnswer = "jingzheng",
        keyboardKeys = listOf("j", "i", "n", "g", "z", "h", "e", "a", "o", "u", "b", "d"),
        audioToSpeak = "竞争"
    ),

    Exercise(
        id = "u73_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bisnis kedai teh miliknya semakin hari semakin ramai dan laris.",
        targetHanzi = "他 经营 的 茶馆 生意 越 做 越 红火",
        targetPinyin = "Tā jīngyíng de cháguǎn shēngyi yuè zuò yuè hónghuo",
        wordChips = listOf("他:Tā", "经营:jīngyíng", "的:de", "茶馆:cháguǎn", "生意:shēngyi", "越:yuè", "做:zuò", "越:yuè", "红火:hónghuo"),
        correctAnswer = "他,经营,的,茶馆,生意,越,做,越,红火",
        illustrationRes = 0,
        audioToSpeak = "他经营的茶馆生意越做越红火。"
    ),

    Exercise(
        id = "u73_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 生意 最 重要 的 就是 讲究 诚实 守信 。",
        targetPinyin = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎngjiu chéngshí shǒuxìn .",
        targetTranslation = "Dalam berbisnis kejujuran adalah modal utama untuk berkembang panjang.",
        correctAnswer = "Zuò shēngyi zuì zhòngyào de jiùshì jiǎngjiu chéngshí shǒuxìn .\n做 生意 最 重要 的 就是 讲究 诚实 守信 。",
        options = listOf(
            "Zuò shēngyi zuì zhòngyào de jiùshì jiǎngjiu chéngshí shǒuxìn .\n做 生意 最 重要 的 就是 讲究 诚实 守信 。",
            "Qù lǚyóu zuì kāixīn de jiùshì pǐncháng dāngdì měishí .\n去 旅游 最 开心 的 就是 品尝 当地 美食 。",
            "Xué Hànyǔ zuì yǒuxiào de jiùshì měitiān dàshēng lǎngdú .\n学 汉语 最 有效 的 就是 每天 大声 朗读 。"
        ),
        audioToSpeak = "做生意最重要的就是讲究诚实守信。"
    ),

    Exercise(
        id = "u73_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生意",
        targetPinyin = "shēngyi",
        targetTranslation = "bisnis / dagang",
        correctAnswer = "bisnis / dagang",
        audioToSpeak = "生意",
        pictureOptions = listOf(
            PictureOption("u73_s3_p1_opt7_1", "bisnis / dagang", "", R.drawable.art_work_office, true),
            PictureOption("u73_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u73_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u73_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u73_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisnis / dagang",
        sentenceWithBlank = "生意 (________)",
        targetHanzi = "生意",
        targetPinyin = "shēngyi",
        correctAnswer = "shengyi",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "y", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生意"
    ),

    Exercise(
        id = "u73_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus meningkatkan daya saing inti produk di pasar global.",
        targetHanzi = "企业 要 提高 产品 在 国际 上 的 竞争 力",
        targetPinyin = "Qǐyè yào tígāo chǎnpǐn zài guójì shang de jìngzhēng lì",
        wordChips = listOf("企业:Qǐyè", "要:yào", "提高:tígāo", "产品:chǎnpǐn", "在:zài", "国际:guójì", "上:shang", "的:de", "竞争:jìngzhēng", "力:lì"),
        correctAnswer = "企业,要,提高,产品,在,国际,上,的,竞争,力",
        audioToSpeak = "企业要提高产品在国际上的竞争力。"
    ),

    Exercise(
        id = "u73_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s3_p1_m10_1", "竞争", "jìngzhēng", "bersaing"),
            MatchPairItem("u73_s3_p1_m10_2", "生意", "shēngyi", "bisnis / dagang"),
            MatchPairItem("u73_s3_p1_m10_3", "经营", "jīngyíng", "mengelola usaha"),
            MatchPairItem("u73_s3_p1_m10_4", "诚信", "chéngxìn", "kejujuran / integritas")
        )
    )
)

val bab73Stage3Part2Exercises = listOf(
    Exercise(
        id = "u73_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市场",
        targetPinyin = "shìchǎng",
        targetTranslation = "pasar",
        correctAnswer = "pasar",
        audioToSpeak = "市场",
        pictureOptions = listOf(
            PictureOption("u73_s3_p2_opt1_1", "pasar", "", R.drawable.art_shop_mall, true),
            PictureOption("u73_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u73_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u73_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u73_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seiring perkembangan ekonomi, permintaan pasar terus meningkat pesat.",
        targetHanzi = "随着 经济 发展 消费 市场 需求 不断 扩大",
        targetPinyin = "Suízhe jīngjì fāzhǎn xiāofèi shìchǎng xūqiú búduàn kuòdà",
        wordChips = listOf("随着:Suízhe", "经济:jīngjì", "发展:fāzhǎn", "消费:xiāofèi", "市场:shìchǎng", "需求:xūqiú", "不断:búduàn", "扩大:kuòdà"),
        correctAnswer = "随着,经济,发展,消费,市场,需求,不断,扩大",
        audioToSpeak = "随着经济发展，消费市场需求不断扩大。"
    ),

    Exercise(
        id = "u73_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s3_p2_m3_1", "市场", "shìchǎng", "pasar"),
            MatchPairItem("u73_s3_p2_m3_2", "酸奶", "suānnǎi", "yogurt"),
            MatchPairItem("u73_s3_p2_m3_3", "扩大", "kuòdà", "memperluas"),
            MatchPairItem("u73_s3_p2_m3_4", "健康", "jiànkāng", "sehat")
        )
    ),

    Exercise(
        id = "u73_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasar",
        sentenceWithBlank = "市场 (________)",
        targetHanzi = "市场",
        targetPinyin = "shìchǎng",
        correctAnswer = "shichang",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "市场"
    ),

    Exercise(
        id = "u73_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minuman yogurt rasa buah alami ini sangat digemari pembeli.",
        targetHanzi = "这款 天然 果味 酸奶 在 超市 销量 非常 高",
        targetPinyin = "Zhèkuǎn tiānrán guǒwèi suānnǎi zài chāoshì xiāoliàng fēicháng gāo",
        wordChips = listOf("这款:Zhèkuǎn", "天然:tiānrán", "果味:guǒwèi", "酸奶:suānnǎi", "在:zài", "超市:chāoshì", "销量:xiāoliàng", "非常:fēicháng", "高:gāo"),
        correctAnswer = "这款,天然,果味,酸奶,在,超市,销量,非常,高",
        illustrationRes = 0,
        audioToSpeak = "这款天然果味酸奶在超市销量非常高。"
    ),

    Exercise(
        id = "u73_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 早上 我 喝 了 一杯 新鲜 酸奶 配 面包 。",
        targetPinyin = "Jīntiān zǎoshang wǒ hē le yìbēi xīnxiān suānnǎi pèi miànbāo .",
        targetTranslation = "Pagi ini saya minum segelas yogurt segar sambil makan roti.",
        correctAnswer = "Jīntiān zǎoshang wǒ hē le yìbēi xīnxiān suānnǎi pèi miànbāo .\n今天 早上 我 喝 了 一杯 新鲜 酸奶 配 面包 。",
        options = listOf(
            "Jīntiān zǎoshang wǒ hē le yìbēi xīnxiān suānnǎi pèi miànbāo .\n今天 早上 我 喝 了 一杯 新鲜 酸奶 配 面包 。",
            "Jīntiān zhōngwǔ wǒ qù le yítàng yóujú jìsòng kuàidì .\n今天 中午 我 去 了 一趟 邮局 寄送 快递 。",
            "Jīntiān wǎnshang wǒ xiě le yìpiān Zhōngwén dúshū rìjì .\n今天 晚上 我 写 了 一篇 中文 读书 日记 。"
        ),
        audioToSpeak = "今天早上我喝了一杯新鲜酸奶配面包。"
    ),

    Exercise(
        id = "u73_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸奶",
        targetPinyin = "suānnǎi",
        targetTranslation = "yogurt",
        correctAnswer = "yogurt",
        audioToSpeak = "酸奶",
        pictureOptions = listOf(
            PictureOption("u73_s3_p2_opt7_1", "yogurt", "", R.drawable.art_food_cup, true),
            PictureOption("u73_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u73_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u73_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u73_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yogurt",
        sentenceWithBlank = "酸奶 (________)",
        targetHanzi = "酸奶",
        targetPinyin = "suānnǎi",
        correctAnswer = "suannai",
        keyboardKeys = listOf("s", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "酸奶"
    ),

    Exercise(
        id = "u73_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim pemasaran sedang meneliti tren konsumen di pasar anak muda.",
        targetHanzi = "营销 团队 正在 调研 年轻人 的 消费 市场",
        targetPinyin = "Yíngxiāo tuánduì zhèngzài diàoyán niánqīngrén de xiāofèi shìchǎng",
        wordChips = listOf("营销:Yíngxiāo", "团队:tuánduì", "正在:zhèngzài", "调研:diàoyán", "年轻人:niánqīngrén", "的:de", "消费:xiāofèi", "市场:shìchǎng"),
        correctAnswer = "营销,团队,正在,调研,年轻人,的,消费,市场",
        audioToSpeak = "营销团队正在调研年轻人的消费市场。"
    ),

    Exercise(
        id = "u73_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s3_p2_m10_1", "竞争", "jìngzhēng", "bersaing"),
            MatchPairItem("u73_s3_p2_m10_2", "生意", "shēngyi", "bisnis"),
            MatchPairItem("u73_s3_p2_m10_3", "市场", "shìchǎng", "pasar"),
            MatchPairItem("u73_s3_p2_m10_4", "酸奶", "suānnǎi", "yogurt")
        )
    )
)
