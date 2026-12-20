package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 74: Kualitas Produk, Merek & Produksi - STAGE 3
// =========================================================================

val bab74Stage3Part1Exercises = listOf(
    Exercise(
        id = "u74_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "量",
        targetPinyin = "liáng",
        targetTranslation = "mengukur",
        correctAnswer = "mengukur",
        audioToSpeak = "量",
        pictureOptions = listOf(
            PictureOption("u74_s3_p1_opt1_1", "mengukur", "", R.drawable.art_body_height, true),
            PictureOption("u74_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u74_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u74_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u74_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum memesan lemari baru harap ukur panjang dan lebar ruangan.",
        targetHanzi = "买 新 柜子 前 请 先 量 一下 房间 尺寸",
        targetPinyin = "Mǎi xīn guìzi qián qǐng xiān liáng yíxià fángjiān chǐcùn",
        wordChips = listOf("买:Mǎi", "新:xīn", "柜子:guìzi", "前:qián", "请:qǐng", "先:xiān", "量:liáng", "一下:yíxià", "房间:fángjiān", "尺寸:chǐcùn"),
        correctAnswer = "买,新,柜子,前,请,先,量,一下,房间,尺寸",
        audioToSpeak = "买新柜子前请先量一下房间尺寸。"
    ),

    Exercise(
        id = "u74_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s3_p1_m3_1", "量", "liáng", "mengukur"),
            MatchPairItem("u74_s3_p1_m3_2", "难受", "nánshòu", "tidak nyaman / sakit"),
            MatchPairItem("u74_s3_p1_m3_3", "尺寸", "chǐcùn", "ukuran / dimensi"),
            MatchPairItem("u74_s3_p1_m3_4", "体温", "tǐwēn", "suhu tubuh")
        )
    ),

    Exercise(
        id = "u74_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengukur",
        sentenceWithBlank = "量 (________)",
        targetHanzi = "量",
        targetPinyin = "liáng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "量"
    ),

    Exercise(
        id = "u74_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepatu ini terlalu sempit sehingga kaki terasa sangat tidak nyaman.",
        targetHanzi = "这双 鞋子 太 紧 穿 起来 脚 很 难受",
        targetPinyin = "Zhèshuāng xiézi tài jǐn chuān qǐlái jiǎo hěn nánshòu",
        wordChips = listOf("这双:Zhèshuāng", "鞋子:xiézi", "太:tài", "紧:jǐn", "穿:chuān", "起来:qǐlái", "脚:jiǎo", "很:hěn", "难受:nánshòu"),
        correctAnswer = "这双,鞋子,太,紧,穿,起来,脚,很,难受",
        illustrationRes = 0,
        audioToSpeak = "这双鞋子太紧，穿起来脚很难受。"
    ),

    Exercise(
        id = "u74_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "护士 正在 细心 地 给 病人 量 体温 。",
        targetPinyin = "Hùshi zhèngzài xìxīn de gěi bìngrén liáng tǐwēn .",
        targetTranslation = "Perawat mengukur suhu tubuh pasien dengan sangat cermat.",
        correctAnswer = "Hùshi zhèngzài xìxīn de gěi bìngrén liáng tǐwēn .\n护士 正在 细心 地 给 病人 量 体温 。",
        options = listOf(
            "Hùshi zhèngzài xìxīn de gěi bìngrén liáng tǐwēn .\n护士 正在 细心 地 给 病人 量 体温 。",
            "Lǎoshī zhèngzài nàixīn de gěi xuésheng jiǎng yǔfǎ .\n老师 正在 耐心 地 给 学生 讲 语法 。",
            "Chúshī zhèngzài rènzhēn de gěi kèrén zuò wǎncān .\n厨师 正在 认真 地 给 客人 做 晚餐 。"
        ),
        audioToSpeak = "护士正在细心地给病人量体温。"
    ),

    Exercise(
        id = "u74_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难受",
        targetPinyin = "nánshòu",
        targetTranslation = "tidak nyaman / sakit",
        correctAnswer = "tidak nyaman / sakit",
        audioToSpeak = "难受",
        pictureOptions = listOf(
            PictureOption("u74_s3_p1_opt7_1", "tidak nyaman / sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u74_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u74_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u74_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u74_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak nyaman / sakit",
        sentenceWithBlank = "难受 (________)",
        targetHanzi = "难受",
        targetPinyin = "nánshòu",
        correctAnswer = "nanshou",
        keyboardKeys = listOf("n", "a", "s", "h", "o", "u", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "难受"
    ),

    Exercise(
        id = "u74_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika perut terasa tidak nyaman sebaiknya segera istirahat dan minum hangat.",
        targetHanzi = "要是 肚子 感觉 难受 最好 赶紧 休息 喝 热水",
        targetPinyin = "Yàoshì dùzi gǎnjué nánshòu zuìhǎo gǎnjǐn xiūxi hē rèshuǐ",
        wordChips = listOf("要是:Yàoshì", "肚子:dùzi", "感觉:gǎnjué", "难受:nánshòu", "最好:zuìhǎo", "赶紧:gǎnjǐn", "休息:xiūxi", "喝:hē", "热水:rèshuǐ"),
        correctAnswer = "要是,肚子,感觉,难受,最好,赶紧,休息,喝,热水",
        audioToSpeak = "要是肚子感觉难受，最好赶紧休息喝热水。"
    ),

    Exercise(
        id = "u74_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s3_p1_m10_1", "量", "liáng", "mengukur"),
            MatchPairItem("u74_s3_p1_m10_2", "难受", "nánshòu", "tidak nyaman"),
            MatchPairItem("u74_s3_p1_m10_3", "护士", "hùshi", "perawat"),
            MatchPairItem("u74_s3_p1_m10_4", "紧", "jǐn", "sempit / ketat")
        )
    )
)

val bab74Stage3Part2Exercises = listOf(
    Exercise(
        id = "u74_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牌",
        targetPinyin = "pái",
        targetTranslation = "papan tanda / merek / kartu",
        correctAnswer = "papan tanda / merek / kartu",
        audioToSpeak = "牌",
        pictureOptions = listOf(
            PictureOption("u74_s3_p2_opt1_1", "papan tanda / merek / kartu", "", R.drawable.art_eval_trophy, true),
            PictureOption("u74_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u74_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u74_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u74_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pintu masuk taman terpasang papan petunjuk jalur yang sangat jelas.",
        targetHanzi = "公园 入口 处 挂着 清晰 的 路线 指示 牌",
        targetPinyin = "Gōngyuán rùkǒu chù guàzhe qīngxī de lùxiàn zhǐshì pái",
        wordChips = listOf("公园:Gōngyuán", "入口:rùkǒu", "处:chù", "挂着:guàzhe", "清晰:qīngxī", "的:de", "路线:lùxiàn", "指示:zhǐshì", "牌:pái"),
        correctAnswer = "公园,入口,处,挂着,清晰,的,路线,指示,牌",
        audioToSpeak = "公园入口处挂着清晰的路线指示牌。"
    ),

    Exercise(
        id = "u74_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s3_p2_m3_1", "牌", "pái", "papan tanda / merek"),
            MatchPairItem("u74_s3_p2_m3_2", "牌子", "páizi", "merek / label"),
            MatchPairItem("u74_s3_p2_m3_3", "口碑", "kǒubēi", "reputasi / ulasan"),
            MatchPairItem("u74_s3_p2_m3_4", "信赖", "xìnlài", "memercayai")
        )
    ),

    Exercise(
        id = "u74_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "papan tanda / merek / kartu",
        sentenceWithBlank = "牌 (________)",
        targetHanzi = "牌",
        targetPinyin = "pái",
        correctAnswer = "pai",
        keyboardKeys = listOf("p", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牌"
    ),

    Exercise(
        id = "u74_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merek sepatu olahraga lokal ini kualitasnya bagus dan reputasinya tinggi.",
        targetHanzi = "这个 国产 运动鞋 牌子 质量 好 口碑 非常 高",
        targetPinyin = "Zhège guóchǎn yùndòngxié páizi zhìliàng hǎo kǒubēi fēicháng gāo",
        wordChips = listOf("这个:Zhège", "国产:guóchǎn", "运动鞋:yùndòngxié", "牌子:páizi", "质量:zhìliàng", "好:hǎo", "口碑:kǒubēi", "非常:fēicháng", "高:gāo"),
        correctAnswer = "这个,国产,运动鞋,牌子,质量,好,口碑,非常,高",
        illustrationRes = 0,
        audioToSpeak = "这个国产运动鞋牌子质量好，口碑非常高。"
    ),

    Exercise(
        id = "u74_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 平时 工作 最 喜欢 用 哪个 牌子 的 手机 ？",
        targetPinyin = "Nǐ píngshí gōngzuò zuì xǐhuan yòng nǎge páizi de shǒujī ?",
        targetTranslation = "Merek ponsel mana yang paling kamu sukai untuk bekerja sehari-hari?",
        correctAnswer = "Nǐ píngshí gōngzuò zuì xǐhuan yòng nǎge páizi de shǒujī ?\n你 平时 工作 最 喜欢 用 哪个 牌子 的 手机 ？",
        options = listOf(
            "Nǐ píngshí gōngzuò zuì xǐhuan yòng nǎge páizi de shǒujī ?\n你 平时 工作 最 喜欢 用 哪个 牌子 的 手机 ？",
            "Nǐ zhōumò xiàwǔ zuì xǐhuan qù nǎzuò gōngyuán de húbiān ?\n你 周末 下午 最 喜欢 去 哪座 公园 的 湖边 ？",
            "Nǐ dōngtiān wǎnshang zuì xǐhuan hē nǎzhǒng kǒuwèi de rètāng ?\n你 冬天 晚上 最 喜欢 喝 哪种 口味 的 热汤 ？"
        ),
        audioToSpeak = "你平时工作最喜欢用哪个牌子的手机？"
    ),

    Exercise(
        id = "u74_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牌子",
        targetPinyin = "páizi",
        targetTranslation = "merek / label",
        correctAnswer = "merek / label",
        audioToSpeak = "牌子",
        pictureOptions = listOf(
            PictureOption("u74_s3_p2_opt7_1", "merek / label", "", R.drawable.art_shop_mall, true),
            PictureOption("u74_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u74_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u74_s3_p2_opt7_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u74_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merek / label",
        sentenceWithBlank = "牌子 (________)",
        targetHanzi = "牌子",
        targetPinyin = "páizi",
        correctAnswer = "paizi",
        keyboardKeys = listOf("p", "a", "i", "z", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "牌子"
    ),

    Exercise(
        id = "u74_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami meraih medali emas dalam kompetisi desain produk tahunan.",
        targetHanzi = "我们 团队 在 设计 大赛 中 赢得 了 金 牌",
        targetPinyin = "Wǒmen tuánduì zài shèjì dàsài zhōng yíngdé le jīn pái",
        wordChips = listOf("我们:Wǒmen", "团队:tuánduì", "在:zài", "设计:shèjì", "大赛:dàsài", "中:zhōng", "赢得:yíngdé", "了:le", "金:jīn", "牌:pái"),
        correctAnswer = "我们,团队,在,设计,大赛,中,赢得,了,金,牌",
        audioToSpeak = "我们团队在设计大赛中赢得了金牌。"
    ),

    Exercise(
        id = "u74_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s3_p2_m10_1", "量", "liáng", "mengukur"),
            MatchPairItem("u74_s3_p2_m10_2", "难受", "nánshòu", "tidak nyaman"),
            MatchPairItem("u74_s3_p2_m10_3", "牌", "pái", "papan tanda / medali"),
            MatchPairItem("u74_s3_p2_m10_4", "牌子", "páizi", "merek / label")
        )
    )
)
