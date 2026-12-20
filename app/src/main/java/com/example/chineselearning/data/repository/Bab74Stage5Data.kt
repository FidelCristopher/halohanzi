package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 74: Kualitas Produk, Merek & Produksi - STAGE 5
// =========================================================================

val bab74Stage5Part1Exercises = listOf(
    Exercise(
        id = "u74_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "缺点",
        targetPinyin = "quēdiǎn",
        targetTranslation = "kekurangan / cacat",
        correctAnswer = "kekurangan / cacat",
        audioToSpeak = "缺点",
        pictureOptions = listOf(
            PictureOption("u74_s5_p1_opt1_1", "kekurangan / cacat", "", R.drawable.art_log_question, true),
            PictureOption("u74_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u74_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u74_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u74_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus berani menemukan kekurangan produk lalu segera memperbaikinya.",
        targetHanzi = "我们 要 及时 发现 产品 的 缺点 并 改进",
        targetPinyin = "Wǒmen yào jíshí fāxiàn chǎnpǐn de quēdiǎn bìng gǎijìn",
        wordChips = listOf("我们:Wǒmen", "要:yào", "及时:jíshí", "发现:fāxiàn", "产品:chǎnpǐn", "的:de", "缺点:quēdiǎn", "并:bìng", "改进:gǎijìn"),
        correctAnswer = "我们,要,及时,发现,产品,的,缺点,并,改进",
        audioToSpeak = "我们要及时发现产品的缺点并改进。"
    ),

    Exercise(
        id = "u74_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s5_p1_m3_1", "缺点", "quēdiǎn", "kekurangan / cacat"),
            MatchPairItem("u74_s5_p1_m3_2", "商量", "shāngliang", "berdiskusi / berunding"),
            MatchPairItem("u74_s5_p1_m3_3", "优点", "yōudiǎn", "keunggulan / kelebihan"),
            MatchPairItem("u74_s5_p1_m3_4", "改进", "gǎijìn", "memperbaiki / menyempurnakan")
        )
    ),

    Exercise(
        id = "u74_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan / cacat",
        sentenceWithBlank = "缺点 (________)",
        targetHanzi = "缺点",
        targetPinyin = "quēdiǎn",
        correctAnswer = "quedian",
        keyboardKeys = listOf("q", "u", "e", "d", "i", "a", "n", "o", "b", "g", "h", "j"),
        audioToSpeak = "缺点"
    ),

    Exercise(
        id = "u74_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim desain sedang berdiskusi bersama mengenai rencana peningkatan kualitas.",
        targetHanzi = "设计 团队 正在 一起 商量 质量 提升 方案",
        targetPinyin = "Shèjì tuánduì zhèngzài yìqǐ shāngliang zhìliàng tíshēng fāng'àn",
        wordChips = listOf("设计:Shèjì", "团队:tuánduì", "正在:zhèngzài", "一起:yìqǐ", "商量:shāngliang", "质量:zhìliàng", "提升:tíshēng", "方案:fāng'àn"),
        correctAnswer = "设计,团队,正在,一起,商量,质量,提升,方案",
        illustrationRes = 0,
        audioToSpeak = "设计团队正在一起商量质量提升方案。"
    ),

    Exercise(
        id = "u74_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 重要 的 事情 我们 最好 一起 商量 一下 。",
        targetPinyin = "Zhèjiàn zhòngyào de shìqing wǒmen zuìhǎo yìqǐ shāngliang yíxià .",
        targetTranslation = "Keputusan penting keluarga ini sebaiknya kita rundingkan bersama dulu.",
        correctAnswer = "Zhèjiàn zhòngyào de shìqing wǒmen zuìhǎo yìqǐ shāngliang yíxià .\n这件 重要 的 事情 我们 最好 一起 商量 一下 。",
        options = listOf(
            "Zhèjiàn zhòngyào de shìqing wǒmen zuìhǎo yìqǐ shāngliang yíxià .\n这件 重要 的 事情 我们 最好 一起 商量 一下 。",
            "Zhèběn yǒuqù de xiǎoshuō wǒ dǎsuàn zhōumò zǐxì dúwán .\n这本 有趣 的 小说 我 打算 周末 仔细 读完 。",
            "Zhèzuò zhùmíng de gǔzhèn měinián dōuyǒu xǔduō yóukè láifǎng .\n这座 著名 的 古镇 每年 都有 许多 游客 来访 。"
        ),
        audioToSpeak = "这件重要的事情我们最好一起商量一下。"
    ),

    Exercise(
        id = "u74_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商量",
        targetPinyin = "shāngliang",
        targetTranslation = "berdiskusi / berunding",
        correctAnswer = "berdiskusi / berunding",
        audioToSpeak = "商量",
        pictureOptions = listOf(
            PictureOption("u74_s5_p1_opt7_1", "berdiskusi / berunding", "", R.drawable.art_two_friends, true),
            PictureOption("u74_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u74_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u74_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u74_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdiskusi / berunding",
        sentenceWithBlank = "商量 (________)",
        targetHanzi = "商量",
        targetPinyin = "shāngliang",
        correctAnswer = "shangliang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "l", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "商量"
    ),

    Exercise(
        id = "u74_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap produk memiliki keunggulan tersendiri sekaligus beberapa kekurangan.",
        targetHanzi = "任何 产品 都 各有 优点 也 有 一些 缺点",
        targetPinyin = "Rènhé chǎnpǐn dōu gèyǒu yōudiǎn yě yǒu yìxiē quēdiǎn",
        wordChips = listOf("任何:Rènhé", "产品:chǎnpǐn", "都:dōu", "各有:gèyǒu", "优点:yōudiǎn", "也:yě", "有:yǒu", "一些:yìxiē", "缺点:quēdiǎn"),
        correctAnswer = "任何,产品,都,各有,优点,也,有,一些,缺点",
        audioToSpeak = "任何产品都各有优点，也有一些缺点。"
    ),

    Exercise(
        id = "u74_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s5_p1_m10_1", "缺点", "quēdiǎn", "kekurangan"),
            MatchPairItem("u74_s5_p1_m10_2", "商量", "shāngliang", "berdiskusi / berunding"),
            MatchPairItem("u74_s5_p1_m10_3", "发现", "fāxiàn", "menemukan"),
            MatchPairItem("u74_s5_p1_m10_4", "提升", "tíshēng", "meningkatkan")
        )
    )
)

val bab74Stage5Part2Exercises = listOf(
    Exercise(
        id = "u74_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塑料",
        targetPinyin = "sùliào",
        targetTranslation = "plastik",
        correctAnswer = "plastik",
        audioToSpeak = "塑料",
        pictureOptions = listOf(
            PictureOption("u74_s5_p2_opt1_1", "plastik", "", R.drawable.art_cloth_bag, true),
            PictureOption("u74_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u74_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u74_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u74_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Untuk melindungi alam kita harus mengurangi penggunaan kantong plastik.",
        targetHanzi = "为了 保护 环境 我们 应该 少 用 塑料 袋",
        targetPinyin = "Wèile bǎohù huánjìng wǒmen yīnggāi shǎo yòng sùliào dài",
        wordChips = listOf("为了:Wèile", "保护:bǎohù", "环境:huánjìng", "我们:wǒmen", "应该:yīnggāi", "少:shǎo", "用:yòng", "塑料:sùliào", "袋:dài"),
        correctAnswer = "为了,保护,环境,我们,应该,少,用,塑料,袋",
        audioToSpeak = "为了保护环境，我们应该少用塑料袋。"
    ),

    Exercise(
        id = "u74_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s5_p2_m3_1", "塑料", "sùliào", "plastik"),
            MatchPairItem("u74_s5_p2_m3_2", "质量", "zhìliàng", "kualitas / mutu"),
            MatchPairItem("u74_s5_p2_m3_3", "减少", "jiǎnshǎo", "mengurangi"),
            MatchPairItem("u74_s5_p2_m3_4", "生命线", "shēngmìngxiàn", "urat nadi / nyawa")
        )
    ),

    Exercise(
        id = "u74_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "plastik",
        sentenceWithBlank = "塑料 (________)",
        targetHanzi = "塑料",
        targetPinyin = "sùliào",
        correctAnswer = "suliao",
        keyboardKeys = listOf("s", "u", "l", "i", "a", "o", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "塑料"
    ),

    Exercise(
        id = "u74_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kualitas produk yang unggul adalah fondasi utama kepercayaan merek.",
        targetHanzi = "过硬 的 产品 质量 是 赢得 品牌 口碑 的 基础",
        targetPinyin = "Guòyìng de chǎnpǐn zhìliàng shì yíngdé pǐnpái kǒubēi de jīchǔ",
        wordChips = listOf("过硬:Guòyìng", "的:de", "产品:chǎnpǐn", "质量:zhìliàng", "是:shì", "赢得:yíngdé", "品牌:pǐnpái", "口碑:kǒubēi", "的:de", "基础:jīchǔ"),
        correctAnswer = "过硬,的,产品,质量,是,赢得,品牌,口碑,的,基础",
        illustrationRes = 0,
        audioToSpeak = "过硬的产品质量是赢得品牌口碑的基础。"
    ),

    Exercise(
        id = "u74_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 牌子 家电 的 质量 很 好 ， 非常 耐用 。",
        targetPinyin = "Zhège páizi jiādiàn de zhìliàng hěn hǎo , fēicháng nàiyòng .",
        targetTranslation = "Kualitas peralatan rumah tangga merek ini sangat baik dan tahan lama.",
        correctAnswer = "Zhège páizi jiādiàn de zhìliàng hěn hǎo , fēicháng nàiyòng .\n这个 牌子 家电 的 质量 很 好 ， 非常 耐用 。",
        options = listOf(
            "Zhège páizi jiādiàn de zhìliàng hěn hǎo , fēicháng nàiyòng .\n这个 牌子 家电 的 质量 很 好 ， 非常 耐用 。",
            "Zhèjiā cānguǎn tāngmiàn de wèidào hěn xiāng , fēicháng kāiwèi .\n这家 餐馆 汤面 的 味道 很 香 ， 非常 开胃 。",
            "Zhèzuò chéngshì dìtiě de xiànlù hěn duō , fēicháng biànjié .\n这座 城市 地铁 的 线路 很 多 ， 非常 便捷 。"
        ),
        audioToSpeak = "这个牌子家电的质量很好，非常耐用。"
    ),

    Exercise(
        id = "u74_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "质量",
        targetPinyin = "zhìliàng",
        targetTranslation = "kualitas / mutu",
        correctAnswer = "kualitas / mutu",
        audioToSpeak = "质量",
        pictureOptions = listOf(
            PictureOption("u74_s5_p2_opt7_1", "kualitas / mutu", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u74_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u74_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u74_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u74_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kualitas / mutu",
        sentenceWithBlank = "质量 (________)",
        targetHanzi = "质量",
        targetPinyin = "zhìliàng",
        correctAnswer = "zhiliang",
        keyboardKeys = listOf("z", "h", "i", "l", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "质量"
    ),

    Exercise(
        id = "u74_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik mengganti kemasan plastik lama dengan bahan kertas daur ulang.",
        targetHanzi = "工厂 用 环保 纸盒 替代 了 旧 的 塑料 包装",
        targetPinyin = "Gōngchǎng yòng huánbǎo zhǐhé tìdài le jiù de sùliào bāozhuāng",
        wordChips = listOf("工厂:Gōngchǎng", "用:yòng", "环保:huánbǎo", "纸盒:zhǐhé", "替代:tìdài", "了:le", "旧:jiù", "的:de", "塑料:sùliào", "包装:bāozhuāng"),
        correctAnswer = "工厂,用,环保,纸盒,替代,了,旧,的,塑料,包装",
        audioToSpeak = "工厂用环保纸盒替代了旧的塑料包装。"
    ),

    Exercise(
        id = "u74_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u74_s5_p2_m10_1", "缺点", "quēdiǎn", "kekurangan"),
            MatchPairItem("u74_s5_p2_m10_2", "商量", "shāngliang", "berdiskusi"),
            MatchPairItem("u74_s5_p2_m10_3", "塑料", "sùliào", "plastik"),
            MatchPairItem("u74_s5_p2_m10_4", "质量", "zhìliàng", "kualitas / mutu")
        )
    )
)
