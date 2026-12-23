package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 111 (NEW HSK 5) - STAGE 3: Percintaan, Pernikahan & Dinamika Keluarga
// =========================================================================

val bab111Stage3Part1Exercises = listOf(
    Exercise(
        id = "u111_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离婚",
        targetPinyin = "líhūn",
        targetTranslation = "bercerai / berpisah",
        correctAnswer = "bercerai / berpisah",
        audioToSpeak = "离婚",
        pictureOptions = listOf(
            PictureOption("u111_s3_p1_o1_1", "bercerai / berpisah", "", R.drawable.art_person_single, true),
            PictureOption("u111_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u111_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u111_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u111_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah bercerai mereka tetap sepakat menjaga anak dengan baik.",
        targetHanzi = "离婚 后 他们 依然 共同 照顾 好 孩子",
        targetPinyin = "Líhūn hòu tāmen yīrán gòngtóng zhàogù hǎo háizi",
        wordChips = listOf("离婚:Líhūn", "后:hòu", "他们:tāmen", "依然:yīrán", "共同:gòngtóng", "照顾:zhàogù", "好:hǎo", "孩子:háizi"),
        correctAnswer = "离婚,后,他们,依然,共同,照顾,好,孩子",
        audioToSpeak = "离婚后，他们依然共同照顾好孩子。"
    ),

    Exercise(
        id = "u111_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s3_p1_m1_1", "离婚", "líhūn", "bercerai"),
            MatchPairItem("u111_s3_p1_m1_2", "恋爱", "liàn'ài", "jatuh cinta / pacaran"),
            MatchPairItem("u111_s3_p1_m1_3", "理解", "lǐjiě", "saling memahami"),
            MatchPairItem("u111_s3_p1_m1_4", "甜蜜", "tiánmì", "manis mesra")
        )
    ),

    Exercise(
        id = "u111_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bercerai",
        sentenceWithBlank = "离婚 (________)",
        targetHanzi = "离婚",
        targetPinyin = "líhūn",
        correctAnswer = "lihun",
        keyboardKeys = listOf("l", "i", "h", "u", "n", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "离婚"
    ),

    Exercise(
        id = "u111_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berdua mulai berpacaran sejak masih kuliah di kampus.",
        targetHanzi = "他们 俩 从 大学 时期 就 开始 恋爱 了",
        targetPinyin = "Tāmen liǎ cóng dàxué shíqī jiù kāishǐ liàn'ài le",
        wordChips = listOf("他们:Tāmen", "俩:liǎ", "从:cóng", "大学:dàxué", "时期:shíqī", "就:jiù", "开始:kāishǐ", "恋爱:liàn'ài", "了:le"),
        correctAnswer = "他们,俩,从,大学,时期,就,开始,恋爱,了",
        illustrationRes = 0,
        audioToSpeak = "他们俩从大学时期就开始恋爱了。"
    ),

    Exercise(
        id = "u111_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "恋爱 中 互相 信任 与 理解 非常 重要",
        targetPinyin = "Liàn'ài zhōng hùxiāng xìnrèn yǔ lǐjiě fēicháng zhòngyào",
        targetTranslation = "Dalam hubungan asmara, saling percaya dan pengertian sangat penting.",
        correctAnswer = "Liàn'ài zhōng hùxiāng xìnrèn yǔ lǐjiě fēicháng zhòngyào\n恋爱 中 互相 信任 与 理解 非常 重要",
        options = listOf(
            "Liàn'ài zhōng hùxiāng xìnrèn yǔ lǐjiě fēicháng zhòngyào\n恋爱 中 互相 信任 与 理解 非常 重要",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "恋爱中，互相信任与理解非常重要。"
    ),

    Exercise(
        id = "u111_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恋爱",
        targetPinyin = "liàn'ài",
        targetTranslation = "jatuh cinta / romansa",
        correctAnswer = "jatuh cinta / romansa",
        audioToSpeak = "恋爱",
        pictureOptions = listOf(
            PictureOption("u111_s3_p1_o7_1", "jatuh cinta / romansa", "", R.drawable.art_nature_flower, true),
            PictureOption("u111_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u111_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u111_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u111_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh cinta / pacaran",
        sentenceWithBlank = "恋爱 (________)",
        targetHanzi = "恋爱",
        targetPinyin = "liàn'ài",
        correctAnswer = "lianai",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "恋爱"
    ),

    Exercise(
        id = "u111_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi yang sabar membantu pasangan menghindari perceraian.",
        targetHanzi = "耐心 沟通 有助于 夫妻 避免 走向 离婚",
        targetPinyin = "Nàixīn gōutōng yǒuzhùyú fūqī bìmiǎn zǒuxiàng líhūn",
        wordChips = listOf("耐心:Nàixīn", "沟通:gōutōng", "有助于:yǒuzhùyú", "夫妻:fūqī", "避免:bìmiǎn", "走向:zǒuxiàng", "离婚:líhūn"),
        correctAnswer = "耐心,沟通,有助于,夫妻,避免,走向,离婚",
        audioToSpeak = "耐心沟通有助于夫妻避免走向离婚。"
    ),

    Exercise(
        id = "u111_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s3_p1_m2_1", "离婚", "líhūn", "perceraian"),
            MatchPairItem("u111_s3_p1_m2_2", "恋爱", "liàn'ài", "berpacaran"),
            MatchPairItem("u111_s3_p1_m2_3", "夫妻", "fūqī", "suami istri"),
            MatchPairItem("u111_s3_p1_m2_4", "信任", "xìnrèn", "kepercayaan")
        )
    )
)

val bab111Stage3Part2Exercises = listOf(
    Exercise(
        id = "u111_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女子",
        targetPinyin = "nǚzǐ",
        targetTranslation = "wanita / putri",
        correctAnswer = "wanita / putri",
        audioToSpeak = "女子",
        pictureOptions = listOf(
            PictureOption("u111_s3_p2_o1_1", "wanita / putri", "", R.drawable.art_sport_swim, true),
            PictureOption("u111_s3_p2_o1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u111_s3_p2_o1_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u111_s3_p2_o1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u111_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim renang putri berhasil memecahkan rekor nasional hari ini.",
        targetHanzi = "女子 游泳队 今天 打破 了 全国 纪录",
        targetPinyin = "Nǚzǐ yóuyǒngduì jīntiān dǎpò le quánguó jìlù",
        wordChips = listOf("女子:Nǚzǐ", "游泳队:yóuyǒngduì", "今天:jīntiān", "打破:dǎpò", "了:le", "全国:quánguó", "纪录:jìlù"),
        correctAnswer = "女子,游泳队,今天,打破,了,全国,纪录",
        audioToSpeak = "女子游泳队今天打破了全国纪录。"
    ),

    Exercise(
        id = "u111_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s3_p2_m1_1", "女子", "nǚzǐ", "wanita / putri"),
            MatchPairItem("u111_s3_p2_m1_2", "配", "pèi", "serasi / cocok"),
            MatchPairItem("u111_s3_p2_m1_3", "纪录", "jìlù", "rekor"),
            MatchPairItem("u111_s3_p2_m1_4", "颜色", "yánsè", "warna")
        )
    ),

    Exercise(
        id = "u111_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wanita / putri",
        sentenceWithBlank = "女子 (________)",
        targetHanzi = "女子",
        targetPinyin = "nǚzǐ",
        correctAnswer = "nuzi",
        keyboardKeys = listOf("n", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "女子"
    ),

    Exercise(
        id = "u111_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja putih ini sangat serasi dipadukan dengan celana biru.",
        targetHanzi = "这 件 白 衬衫 配 蓝 裤子 非常 好看",
        targetPinyin = "Zhè jiàn bái chènshān pèi lán kùzi fēicháng hǎokàn",
        wordChips = listOf("这:Zhè", "件:jiàn", "白:bái", "衬衫:chènshān", "配:pèi", "蓝:lán", "裤子:kùzi", "非常:fēicháng", "好看:hǎokàn"),
        correctAnswer = "这,件,白,衬衫,配,蓝,裤子,非常,好看",
        illustrationRes = 0,
        audioToSpeak = "这件白衬衫配蓝裤子非常好看。"
    ),

    Exercise(
        id = "u111_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 年轻 女子 运动员 赢得 了 跑步 金牌",
        targetPinyin = "Zhèwèi niánqīng nǚzǐ yùndòngyuán yíngdé le pǎobù jīnpái",
        targetTranslation = "Atlet putri muda ini memenangkan medali emas pertandingan lari.",
        correctAnswer = "Zhèwèi niánqīng nǚzǐ yùndòngyuán yíngdé le pǎobù jīnpái\n这位 年轻 女子 运动员 赢得 了 跑步 金牌",
        options = listOf(
            "Zhèwèi niánqīng nǚzǐ yùndòngyuán yíngdé le pǎobù jīnpái\n这位 年轻 女子 运动员 赢得 了 跑步 金牌",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "这位年轻女子运动员赢得了跑步金牌。"
    ),

    Exercise(
        id = "u111_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配",
        targetPinyin = "pèi",
        targetTranslation = "paduan serasi",
        correctAnswer = "paduan serasi",
        audioToSpeak = "配",
        pictureOptions = listOf(
            PictureOption("u111_s3_p2_o7_1", "paduan serasi", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u111_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u111_s3_p2_o7_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u111_s3_p2_o7_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u111_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serasi / mencocokkan",
        sentenceWithBlank = "配 (________)",
        targetHanzi = "配",
        targetPinyin = "pèi",
        correctAnswer = "pei",
        keyboardKeys = listOf("p", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "配"
    ),

    Exercise(
        id = "u111_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia baru saja membuat sepasang kacamata baru di optik.",
        targetHanzi = "他 昨天 在 眼镜店 配 了 一 副 新 眼镜",
        targetPinyin = "Tā zuótiān zài yǎnjìngdiàn pèi le yí fù xīn yǎnjìng",
        wordChips = listOf("他:Tā", "昨天:zuótiān", "在:zài", "眼镜店:yǎnjìngdiàn", "配:pèi", "了:le", "一:yí", "副:fù", "新:xīn", "眼镜:yǎnjìng"),
        correctAnswer = "他,昨天,在,眼镜店,配,了,一,副,新,眼镜",
        audioToSpeak = "他昨天在眼镜店配了一副新眼镜。"
    ),

    Exercise(
        id = "u111_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s3_p2_m2_1", "离婚", "líhūn", "bercerai"),
            MatchPairItem("u111_s3_p2_m2_2", "恋爱", "liàn'ài", "pacaran"),
            MatchPairItem("u111_s3_p2_m2_3", "女子", "nǚzǐ", "wanita / putri"),
            MatchPairItem("u111_s3_p2_m2_4", "配", "pèi", "cocok / serasi")
        )
    )
)
