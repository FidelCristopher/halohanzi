package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 73: Perusahaan, Pasar & Pemasaran - STAGE 5
// =========================================================================

val bab73Stage5Part1Exercises = listOf(
    Exercise(
        id = "u73_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亚洲",
        targetPinyin = "Yàzhōu",
        targetTranslation = "Asia",
        correctAnswer = "Asia",
        audioToSpeak = "亚洲",
        pictureOptions = listOf(
            PictureOption("u73_s5_p1_opt1_1", "Asia", "", R.drawable.art_tour_travel, true),
            PictureOption("u73_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u73_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u73_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u73_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Produk perusahaan kami sudah dipasarkan luas ke berbagai negara Asia.",
        targetHanzi = "我们 公司 的 产品 远销 亚洲 多个 国家",
        targetPinyin = "Wǒmen gōngsī de chǎnpǐn yuǎnxiāo Yàzhōu duōge guójiā",
        wordChips = listOf("我们:Wǒmen", "公司:gōngsī", "的:de", "产品:chǎnpǐn", "远销:yuǎnxiāo", "亚洲:Yàzhōu", "多个:duōge", "国家:guójiā"),
        correctAnswer = "我们,公司,的,产品,远销,亚洲,多个,国家",
        audioToSpeak = "我们公司的产品远销亚洲多个国家。"
    ),

    Exercise(
        id = "u73_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s5_p1_m3_1", "亚洲", "Yàzhōu", "Asia"),
            MatchPairItem("u73_s5_p1_m3_2", "有着", "yǒuzhe", "memiliki"),
            MatchPairItem("u73_s5_p1_m3_3", "悠久", "yōujiǔ", "panjang / bersejarah"),
            MatchPairItem("u73_s5_p1_m3_4", "贸易", "màoyì", "perdagangan")
        )
    ),

    Exercise(
        id = "u73_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asia",
        sentenceWithBlank = "亚洲 (________)",
        targetHanzi = "亚洲",
        targetPinyin = "Yàzhōu",
        correctAnswer = "yazhou",
        keyboardKeys = listOf("y", "a", "z", "h", "o", "u", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "亚洲"
    ),

    Exercise(
        id = "u73_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merek teh tradisional ini memiliki sejarah lebih dari seratus tahun.",
        targetHanzi = "这个 传统 茶叶 品牌 有着 超过 百年 的 历史",
        targetPinyin = "Zhège chuántǒng cháyè pǐnpái yǒuzhe chāoguò bǎinián de lìshǐ",
        wordChips = listOf("这个:Zhège", "传统:chuántǒng", "茶叶:cháyè", "品牌:pǐnpái", "有着:yǒuzhe", "超过:chāoguò", "百年:bǎinián", "的:de", "历史:lìshǐ"),
        correctAnswer = "这个,传统,茶叶,品牌,有着,超过,百年,的,历史",
        illustrationRes = 0,
        audioToSpeak = "这个传统茶叶品牌有着超过百年的历史。"
    ),

    Exercise(
        id = "u73_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "亚洲 地区 的 电商 市场 有着 巨大 潜力 。",
        targetPinyin = "Yàzhōu dìqū de diànshāng shìchǎng yǒuzhe jùdà qiánlì .",
        targetTranslation = "Pasar e-commerce di kawasan Asia memiliki potensi pertumbuhan sangat besar.",
        correctAnswer = "Yàzhōu dìqū de diànshāng shìchǎng yǒuzhe jùdà qiánlì .\n亚洲 地区 的 电商 市场 有着 巨大 潜力 。",
        options = listOf(
            "Yàzhōu dìqū de diànshāng shìchǎng yǒuzhe jùdà qiánlì .\n亚洲 地区 的 电商 市场 有着 巨大 潜力 。",
            "Xuéxiào túshūguǎn de yuèlǎn fángjiān bǎochí shífēn ānjìng .\n学校 图书馆 的 阅览 房间 保持 十分 安静 。",
            "Chūntiān gōngyuán li de cǎisè huāduǒ sànfāchū dàndàn qīngxiāng .\n春天 公园 里 的 彩色 花朵 散发出 淡淡 清香 。"
        ),
        audioToSpeak = "亚洲地区的电商市场有着巨大潜力。"
    ),

    Exercise(
        id = "u73_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有着",
        targetPinyin = "yǒuzhe",
        targetTranslation = "memiliki",
        correctAnswer = "memiliki",
        audioToSpeak = "有着",
        pictureOptions = listOf(
            PictureOption("u73_s5_p1_opt7_1", "memiliki", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u73_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u73_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u73_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u73_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memiliki / mempunyai",
        sentenceWithBlank = "有着 (________)",
        targetHanzi = "有着",
        targetPinyin = "yǒuzhe",
        correctAnswer = "youzhe",
        keyboardKeys = listOf("y", "o", "u", "z", "h", "e", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "有着"
    ),

    Exercise(
        id = "u73_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiongkok dan Indonesia sama-sama terletak di benua Asia.",
        targetHanzi = "中国 和 印度尼西亚 都 位于 亚洲 地区",
        targetPinyin = "Zhōngguó hé Yìndùníxīyà dōu wèiyú Yàzhōu dìqū",
        wordChips = listOf("中国:Zhōngguó", "和:hé", "印度尼西亚:Yìndùníxīyà", "都:dōu", "位于:wèiyú", "亚洲:Yàzhōu", "地区:dìqū"),
        correctAnswer = "中国,和,印度尼西亚,都,位于,亚洲,地区",
        audioToSpeak = "中国和印度尼西亚都位于亚洲地区。"
    ),

    Exercise(
        id = "u73_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s5_p1_m10_1", "亚洲", "Yàzhōu", "Asia"),
            MatchPairItem("u73_s5_p1_m10_2", "有着", "yǒuzhe", "memiliki"),
            MatchPairItem("u73_s5_p1_m10_3", "潜力", "qiánlì", "potensi"),
            MatchPairItem("u73_s5_p1_m10_4", "地区", "dìqū", "kawasan / wilayah")
        )
    )
)

val bab73Stage5Part2Exercises = listOf(
    Exercise(
        id = "u73_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赚",
        targetPinyin = "zhuàn",
        targetTranslation = "menghasilkan uang / untung",
        correctAnswer = "menghasilkan uang / untung",
        audioToSpeak = "赚",
        pictureOptions = listOf(
            PictureOption("u73_s5_p2_opt1_1", "menghasilkan uang / untung", "", R.drawable.art_yuan_currency, true),
            PictureOption("u73_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u73_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u73_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u73_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko daring mereka tahun ini menghasilkan keuntungan yang sangat baik.",
        targetHanzi = "他们 的 网店 今年 赚 了 不少 利润",
        targetPinyin = "Tāmen de wǎngdiàn jīnnián zhuàn le bùshǎo lìrùn",
        wordChips = listOf("他们:Tāmen", "的:de", "网店:wǎngdiàn", "今年:jīnnián", "赚:zhuàn", "了:le", "不少:bùshǎo", "利润:lìrùn"),
        correctAnswer = "他们,的,网店,今年,赚,了,不少,利润",
        audioToSpeak = "他们的网店今年赚了不少利润。"
    ),

    Exercise(
        id = "u73_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s5_p2_m3_1", "赚", "zhuàn", "menghasilkan untung"),
            MatchPairItem("u73_s5_p2_m3_2", "最终", "zuìzhōng", "akhirnya / final"),
            MatchPairItem("u73_s5_p2_m3_3", "利润", "lìrùn", "keuntungan / profit"),
            MatchPairItem("u73_s5_p2_m3_4", "协议", "xiéyì", "kesepakatan / perjanjian")
        )
    ),

    Exercise(
        id = "u73_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghasilkan uang / untung",
        sentenceWithBlank = "赚 (________)",
        targetHanzi = "赚",
        targetPinyin = "zhuàn",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "赚"
    ),

    Exercise(
        id = "u73_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah perundingan panjang kedua perusahaan akhirnya menandatangani perjanjian kerja sama.",
        targetHanzi = "经过 多次 谈判 两家 公司 最终 签署 合作 协议",
        targetPinyin = "Jīngguò duōcì tánpàn liǎngjiā gōngsī zuìzhōng qiānshǔ hézuò xiéyì",
        wordChips = listOf("经过:Jīngguò", "多次:duōcì", "谈判:tánpàn", "两家:liǎngjiā", "公司:gōngsī", "最终:zuìzhōng", "签署:qiānshǔ", "合作:hézuò", "协议:xiéyì"),
        correctAnswer = "经过,多次,谈判,两家,公司,最终,签署,合作,协议",
        illustrationRes = 0,
        audioToSpeak = "经过多次谈判，两家公司最终签署合作协议。"
    ),

    Exercise(
        id = "u73_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "诚信 经营 的 企业 最终 一定 赢得 市场 。",
        targetPinyin = "Chéngxìn jīngyíng de qǐyè zuìzhōng yídìng yíngdé shìchǎng .",
        targetTranslation = "Perusahaan yang jujur pada akhirnya pasti meraih kepercayaan pasar.",
        correctAnswer = "Chéngxìn jīngyíng de qǐyè zuìzhōng yídìng yíngdé shìchǎng .\n诚信 经营 的 企业 最终 一定 赢得 市场 。",
        options = listOf(
            "Chéngxìn jīngyíng de qǐyè zuìzhōng yídìng yíngdé shìchǎng .\n诚信 经营 的 企业 最终 一定 赢得 市场 。",
            "Xǐhuan yīnyuè de péngyou zhōumò yìqǐ cānjiā yīnyuèhuì .\n喜欢 音乐 的 朋友 周末 一起 参加 音乐会 。",
            "Zǎoqǐ duànliàn de lǎorén shēntǐ biànde fēicháng yìnglǎng .\n早起 锻炼 的 老人 身体 变得 非常 硬朗 。"
        ),
        audioToSpeak = "诚信经营的企业最终一定赢得市场。"
    ),

    Exercise(
        id = "u73_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最终",
        targetPinyin = "zuìzhōng",
        targetTranslation = "akhirnya / final",
        correctAnswer = "akhirnya / final",
        audioToSpeak = "最终",
        pictureOptions = listOf(
            PictureOption("u73_s5_p2_opt7_1", "akhirnya / final", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u73_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u73_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u73_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u73_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhirnya / final",
        sentenceWithBlank = "最终 (________)",
        targetHanzi = "最终",
        targetPinyin = "zuìzhōng",
        correctAnswer = "zuizhong",
        keyboardKeys = listOf("z", "u", "i", "h", "o", "n", "g", "a", "e", "b", "d", "j"),
        audioToSpeak = "最终"
    ),

    Exercise(
        id = "u73_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tujuan bisnis bukan sekadar mencari untung melainkan juga memberi nilai.",
        targetHanzi = "做 企业 不仅 要 赚 钱 更 要 创造 价值",
        targetPinyin = "Zuò qǐyè bùjǐn yào zhuàn qián gèng yào chuàngzào jiàzhí",
        wordChips = listOf("做:Zuò", "企业:qǐyè", "不仅:bùjǐn", "要:yào", "赚:zhuàn", "钱:qián", "更:gèng", "要:yào", "创造:chuàngzào", "价值:jiàzhí"),
        correctAnswer = "做,企业,不仅,要,赚,钱,更,要,创造,价值",
        audioToSpeak = "做企业不仅要赚钱，更要创造价值。"
    ),

    Exercise(
        id = "u73_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u73_s5_p2_m10_1", "亚洲", "Yàzhōu", "Asia"),
            MatchPairItem("u73_s5_p2_m10_2", "有着", "yǒuzhe", "memiliki"),
            MatchPairItem("u73_s5_p2_m10_3", "赚", "zhuàn", "menghasilkan untung"),
            MatchPairItem("u73_s5_p2_m10_4", "最终", "zuìzhōng", "akhirnya / final")
        )
    )
)
