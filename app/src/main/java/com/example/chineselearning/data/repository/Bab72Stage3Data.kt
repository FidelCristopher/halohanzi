package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 72: Keuangan Pribadi, Bank & Anggaran - STAGE 3
// =========================================================================

val bab72Stage3Part1Exercises = listOf(
    Exercise(
        id = "u72_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精彩",
        targetPinyin = "jīngcǎi",
        targetTranslation = "memukau / cemerlang",
        correctAnswer = "memukau / cemerlang",
        audioToSpeak = "精彩",
        pictureOptions = listOf(
            PictureOption("u72_s3_p1_opt1_1", "memukau / cemerlang", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u72_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u72_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u72_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u72_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ceramah pengelolaan keuangan hari ini sangat memukau dan praktis.",
        targetHanzi = "今天 的 理财 讲座 讲得 非常 精彩 实用",
        targetPinyin = "Jīntiān de lǐcái jiǎngzuò jiǎngde fēicháng jīngcǎi shíyòng",
        wordChips = listOf("今天:Jīntiān", "的:de", "理财:lǐcái", "讲座:jiǎngzuò", "讲得:jiǎngde", "非常:fēicháng", "精彩:jīngcǎi", "实用:shíyòng"),
        correctAnswer = "今天,的,理财,讲座,讲得,非常,精彩,实用",
        audioToSpeak = "今天的理财讲座讲得非常精彩实用。"
    ),

    Exercise(
        id = "u72_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s3_p1_m3_1", "精彩", "jīngcǎi", "memukau / cemerlang"),
            MatchPairItem("u72_s3_p1_m3_2", "举例", "jǔlì", "memberi contoh"),
            MatchPairItem("u72_s3_p1_m3_3", "讲座", "jiǎngzuò", "seminar / kuliah umum"),
            MatchPairItem("u72_s3_p1_m3_4", "说明", "shuōmíng", "menjelaskan")
        )
    ),

    Exercise(
        id = "u72_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memukau / cemerlang",
        sentenceWithBlank = "精彩 (________)",
        targetHanzi = "精彩",
        targetPinyin = "jīngcǎi",
        correctAnswer = "jingcai",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "精彩"
    ),

    Exercise(
        id = "u72_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberi contoh cara membuat anggaran bulanan agar mudah dipahami.",
        targetHanzi = "老师 举例 说明 如何 制定 每月 预算",
        targetPinyin = "Lǎoshī jǔlì shuōmíng rúhé zhìdìng měiyuè yùsuàn",
        wordChips = listOf("老师:Lǎoshī", "举例:jǔlì", "说明:shuōmíng", "如何:rúhé", "制定:zhìdìng", "每月:měiyuè", "预算:yùsuàn"),
        correctAnswer = "老师,举例,说明,如何,制定,每月,预算",
        illustrationRes = 0,
        audioToSpeak = "老师举例说明如何制定每月预算。"
    ),

    Exercise(
        id = "u72_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下午 的 决赛 十分 精彩 ， 观众 连连 鼓掌 。",
        targetPinyin = "Jīntiān xiàwǔ de juésài shífēn jīngcǎi , guānzhòng liánlián gǔzhǎng .",
        targetTranslation = "Pertandingan final sore ini sungguh seru, penonton bersorak gembira.",
        correctAnswer = "Jīntiān xiàwǔ de juésài shífēn jīngcǎi , guānzhòng liánlián gǔzhǎng .\n今天 下午 的 决赛 十分 精彩 ， 观众 连连 鼓掌 。",
        options = listOf(
            "Jīntiān xiàwǔ de juésài shífēn jīngcǎi , guānzhòng liánlián gǔzhǎng .\n今天 下午 的 决赛 十分 精彩 ， 观众 连连 鼓掌 。",
            "Jīntiān zǎoshang de jiāotōng shífēn shùnchàng , dàjiā zhǔnshí dàoxiào .\n今天 早上 的 交通 十分 顺畅 ， 大家 准时 到校 。",
            "Jīntiān zhōngwǔ de fàncài shífēn qīngdàn , lǎorén chīde kāixīn .\n今天 中午 的 饭菜 十分 清淡 ， 老人 吃得 开心 。"
        ),
        audioToSpeak = "今天下午的决赛十分精彩，观众连连鼓掌。"
    ),

    Exercise(
        id = "u72_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举例",
        targetPinyin = "jǔlì",
        targetTranslation = "memberi contoh",
        correctAnswer = "memberi contoh",
        audioToSpeak = "举例",
        pictureOptions = listOf(
            PictureOption("u72_s3_p1_opt7_1", "memberi contoh", "", R.drawable.art_person_guru, true),
            PictureOption("u72_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u72_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u72_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u72_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi contoh",
        sentenceWithBlank = "举例 (________)",
        targetHanzi = "举例",
        targetPinyin = "jǔlì",
        correctAnswer = "juli",
        keyboardKeys = listOf("j", "u", "l", "i", "a", "e", "o", "b", "d", "g", "h", "m"),
        audioToSpeak = "举例"
    ),

    Exercise(
        id = "u72_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Agar pembaca lebih paham, penulis memberi banyak contoh kehidupan nyata.",
        targetHanzi = "为了 方便 理解 作者 举例 介绍 许多 案例",
        targetPinyin = "Wèile fāngbiàn lǐjiě zuòzhě jǔlì jièshào xǔduō ànlì",
        wordChips = listOf("为了:Wèile", "方便:fāngbiàn", "理解:lǐjiě", "作者:zuòzhě", "举例:jǔlì", "介绍:jièshào", "许多:xǔduō", "案例:ànlì"),
        correctAnswer = "为了,方便,理解,作者,举例,介绍,许多,案例",
        audioToSpeak = "为了方便理解，作者举例介绍许多案例。"
    ),

    Exercise(
        id = "u72_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s3_p1_m10_1", "精彩", "jīngcǎi", "memukau / cemerlang"),
            MatchPairItem("u72_s3_p1_m10_2", "举例", "jǔlì", "memberi contoh"),
            MatchPairItem("u72_s3_p1_m10_3", "预算", "yùsuàn", "anggaran"),
            MatchPairItem("u72_s3_p1_m10_4", "案例", "ànlì", "kasus / contoh nyata")
        )
    )
)

val bab72Stage3Part2Exercises = listOf(
    Exercise(
        id = "u72_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浪费",
        targetPinyin = "làngfèi",
        targetTranslation = "memboroskan",
        correctAnswer = "memboroskan",
        audioToSpeak = "浪费",
        pictureOptions = listOf(
            PictureOption("u72_s3_p2_opt1_1", "memboroskan", "", R.drawable.art_food_water, true),
            PictureOption("u72_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u72_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u72_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u72_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus membiasakan hemat dan tidak memboroskan makanan ataupun air.",
        targetHanzi = "我们 要 养成 节约 习惯 不要 浪费 粮食 和 水",
        targetPinyin = "Wǒmen yào yǎngchéng jiéyuē xíguàn búyào làngfèi liángshi hé shuǐ",
        wordChips = listOf("我们:Wǒmen", "要:yào", "养成:yǎngchéng", "节约:jiéyuē", "习惯:xíguàn", "不要:búyào", "浪费:làngfèi", "粮食:liángshi", "和:hé", "水:shuǐ"),
        correctAnswer = "我们,要,养成,节约,习惯,不要,浪费,粮食,和,水",
        audioToSpeak = "我们要养成节约习惯，不要浪费粮食和水。"
    ),

    Exercise(
        id = "u72_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s3_p2_m3_1", "浪费", "làngfèi", "memboroskan"),
            MatchPairItem("u72_s3_p2_m3_2", "浪漫", "làngmàn", "romantis"),
            MatchPairItem("u72_s3_p2_m3_3", "节约", "jiéyuē", "berhemat"),
            MatchPairItem("u72_s3_p2_m3_4", "婚礼", "hūnlǐ", "pernikahan")
        )
    ),

    Exercise(
        id = "u72_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memboroskan / menyia-nyiakan",
        sentenceWithBlank = "浪费 (________)",
        targetHanzi = "浪费",
        targetPinyin = "làngfèi",
        correctAnswer = "langfei",
        keyboardKeys = listOf("l", "a", "n", "g", "f", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "浪费"
    ),

    Exercise(
        id = "u72_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan matahari terbenam di tepi laut sungguh sangat romantis.",
        targetHanzi = "海边 傍晚 的 夕阳 风景 显得 十分 浪漫",
        targetPinyin = "Hǎibiān bàngwǎn de xīyáng fēngjǐng xiǎnde shífēn làngmàn",
        wordChips = listOf("海边:Hǎibiān", "傍晚:bàngwǎn", "的:de", "夕阳:xīyáng", "风景:fēngjǐng", "显得:xiǎnde", "十分:shífēn", "浪漫:làngmàn"),
        correctAnswer = "海边,傍晚,的,夕阳,风景,显得,十分,浪漫",
        illustrationRes = 0,
        audioToSpeak = "海边傍晚的夕阳风景显得十分浪漫。"
    ),

    Exercise(
        id = "u72_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做好 预算 能 避免 浪费 时间 和 金钱 。",
        targetPinyin = "Zuòhǎo yùsuàn néng bìmiǎn làngfèi shíjiān hé jīnqián .",
        targetTranslation = "Menyusun rencana keuangan dapat menghindari pemborosan waktu dan uang.",
        correctAnswer = "Zuòhǎo yùsuàn néng bìmiǎn làngfèi shíjiān hé jīnqián .\n做好 预算 能 避免 浪费 时间 和 金钱 。",
        options = listOf(
            "Zuòhǎo yùsuàn néng bìmiǎn làngfèi shíjiān hé jīnqián .\n做好 预算 能 避免 浪费 时间 和 金钱 。",
            "Dǎkāi chuānghu néng ràng shìnèi kōngqì gèng xīnxiān .\n打开 窗户 能 让 室内 空气 更 新鲜 。",
            "Tíqián yùdìng néng mǎidào jiàgé shíhuì de jīpiào .\n提前 预订 能 买到 价格 实惠 的 机票 。"
        ),
        audioToSpeak = "做好预算能避免浪费时间和金钱。"
    ),

    Exercise(
        id = "u72_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浪漫",
        targetPinyin = "làngmàn",
        targetTranslation = "romantis",
        correctAnswer = "romantis",
        audioToSpeak = "浪漫",
        pictureOptions = listOf(
            PictureOption("u72_s3_p2_opt7_1", "romantis", "", R.drawable.art_rel_wedding, true),
            PictureOption("u72_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u72_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u72_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u72_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "romantis",
        sentenceWithBlank = "浪漫 (________)",
        targetHanzi = "浪漫",
        targetPinyin = "làngmàn",
        correctAnswer = "langman",
        keyboardKeys = listOf("l", "a", "n", "g", "m", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "浪漫"
    ),

    Exercise(
        id = "u72_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasangan itu menggelar upacara pernikahan yang hangat dan romantis.",
        targetHanzi = "那对 新人 举办 了 一场 温馨 浪漫 的 婚礼",
        targetPinyin = "Nàduì xīnrén jǔbàn le yìchǎng wēnxīn làngmàn de hūnlǐ",
        wordChips = listOf("那对:Nàduì", "新人:xīnrén", "举办:jǔbàn", "了:le", "一场:yìchǎng", "温馨:wēnxīn", "浪漫:làngmàn", "的:de", "婚礼:hūnlǐ"),
        correctAnswer = "那对,新人,举办,了,一场,温馨,浪漫,的,婚礼",
        audioToSpeak = "那对新人举办了一场温馨浪漫的婚礼。"
    ),

    Exercise(
        id = "u72_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u72_s3_p2_m10_1", "精彩", "jīngcǎi", "memukau"),
            MatchPairItem("u72_s3_p2_m10_2", "举例", "jǔlì", "memberi contoh"),
            MatchPairItem("u72_s3_p2_m10_3", "浪费", "làngfèi", "memboroskan"),
            MatchPairItem("u72_s3_p2_m10_4", "浪漫", "làngmàn", "romantis")
        )
    )
)
