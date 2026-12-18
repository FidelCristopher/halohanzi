package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage4Part1Exercises = listOf(
    Exercise(
        id = "u60_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈",
        targetPinyin = "tán",
        targetTranslation = "berbincang",
        correctAnswer = "berbincang",
        audioToSpeak = "谈",
        pictureOptions = listOf(
            PictureOption("u60_s4_p1_opt1_1", "berbincang", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u60_s4_p1_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u60_s4_p1_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u60_s4_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u60_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore ini kami duduk minum teh sambil berbincang tentang rencana masa depan.",
        targetHanzi = "下午 我们 喝茶 谈 了 未来 的 计划",
        targetPinyin = "Xiàwǔ wǒmen hēchá tán le wèilái de jìhuà",
        wordChips = listOf("下午:Xiàwǔ", "我们:wǒmen", "喝茶:hēchá", "谈:tán", "了:le", "未来:wèilái", "的:de", "计划:jìhuà"),
        correctAnswer = "下午,我们,喝茶,谈,了,未来,的,计划",
        audioToSpeak = "下午我们喝茶谈了未来的计划。"
    ),

    Exercise(
        id = "u60_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s4_p1_m3_1", "谈", "tán", "berbicara / berbincang"),
            MatchPairItem("u60_s4_p1_m3_2", "讨论", "tǎolùn", "berdiskusi"),
            MatchPairItem("u60_s4_p1_m3_3", "话题", "huàtí", "topik bahasan"),
            MatchPairItem("u60_s4_p1_m3_4", "方案", "fāng’àn", "rancangan solusi")
        )
    ),

    Exercise(
        id = "u60_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / berdiskusi",
        sentenceWithBlank = "谈 (________)",
        targetHanzi = "谈",
        targetPinyin = "tán",
        correctAnswer = "tan",
        keyboardKeys = listOf("t", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "谈"
    ),

    Exercise(
        id = "u60_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di ruang rapat semua orang sedang berdiskusi hangat tentang rencana baru.",
        targetHanzi = "大家 正在 会议室 热烈 讨论 新 方案",
        targetPinyin = "Dàjiā zhèngzài huìyìshì rèliè tǎolùn xīn fāng’àn",
        wordChips = listOf("大家:Dàjiā", "正在:zhèngzài", "会议室:huìyìshì", "热烈:rèliè", "讨论:tǎolùn", "新:xīn", "方案:fāng’àn"),
        correctAnswer = "大家,正在,会议室,热烈,讨论,新,方案",
        illustrationRes = 0,
        audioToSpeak = "大家正在会议室热烈讨论新方案。"
    ),

    Exercise(
        id = "u60_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 话题 很 有趣 值得 我们 一起 讨论",
        targetPinyin = "Zhège huàtí hěn yǒuqù zhídé wǒmen yìqǐ tǎolùn",
        targetTranslation = "Topik ini sangat menarik sehingga layak kita diskusikan bersama.",
        correctAnswer = "Zhège huàtí hěn yǒuqù zhídé wǒmen yìqǐ tǎolùn\n这个 话题 很 有趣 值得 我们 一起 讨论",
        options = listOf(
            "Zhège huàtí hěn yǒuqù zhídé wǒmen yìqǐ tǎolùn\n这个 话题 很 有趣 值得 我们 一起 讨论",
            "Zhèzuò shānfēng hěn zhuàngguān shìhé dàjiā zhōumò pāndēng\n这座 山峰 很 壮观 适合 大家 周末 攀登",
            "Zhèjiā fànguǎn hěn shíhuì fāngbiàn dàjiā zhōngwǔ yòngcān\n这家 饭馆 很 实惠 方便 大家 中午 用餐"
        ),
        audioToSpeak = "这个话题很有趣，值得我们一起讨论。"
    ),

    Exercise(
        id = "u60_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讨论",
        targetPinyin = "tǎolùn",
        targetTranslation = "berdiskusi",
        correctAnswer = "berdiskusi",
        audioToSpeak = "讨论",
        pictureOptions = listOf(
            PictureOption("u60_s4_p1_opt7_1", "berdiskusi", "", R.drawable.art_edu_classroom, true),
            PictureOption("u60_s4_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u60_s4_p1_opt7_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u60_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u60_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdiskusi",
        sentenceWithBlank = "讨论 (________)",
        targetHanzi = "讨论",
        targetPinyin = "tǎolùn",
        correctAnswer = "taolun",
        keyboardKeys = listOf("t", "a", "o", "l", "u", "n", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "讨论"
    ),

    Exercise(
        id = "u60_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya ingin berbincang sebentar denganmu tentang tugas minggu depan.",
        targetHanzi = "我 想 和 你 谈 一下 下周 的 工作",
        targetPinyin = "Wǒ xiǎng hé nǐ tán yíxià xiàzhōu de gōngzuò",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "和:hé", "你:nǐ", "谈:tán", "一下:yíxià", "下周:xiàzhōu", "的:de", "工作:gōngzuò"),
        correctAnswer = "我,想,和,你,谈,一下,下周,的,工作",
        audioToSpeak = "我想和你谈一下下周的工作。"
    ),

    Exercise(
        id = "u60_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s4_p1_m10_1", "谈", "tán", "berbincang"),
            MatchPairItem("u60_s4_p1_m10_2", "讨论", "tǎolùn", "berdiskusi"),
            MatchPairItem("u60_s4_p1_m10_3", "热烈", "rèliè", "hangat meriah"),
            MatchPairItem("u60_s4_p1_m10_4", "未来", "wèilái", "masa depan")
        )
    )
)

val bab60Stage4Part2Exercises = listOf(
    Exercise(
        id = "u60_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提",
        targetPinyin = "tí",
        targetTranslation = "menjinjing",
        correctAnswer = "menjinjing",
        audioToSpeak = "提",
        pictureOptions = listOf(
            PictureOption("u60_s4_p2_opt1_1", "menjinjing", "", R.drawable.art_cloth_bag, true),
            PictureOption("u60_s4_p2_opt1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u60_s4_p2_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u60_s4_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u60_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam kelas hari ini siswa boleh mengajukan berbagai pertanyaan.",
        targetHanzi = "今天 课堂 上 大家 可以 提 问题",
        targetPinyin = "Jīntiān kètáng shang dàjiā kěyǐ tí wèntí",
        wordChips = listOf("今天:Jīntiān", "课堂:kètáng", "上:shang", "大家:dàjiā", "可以:kěyǐ", "提:tí", "问题:wèntí"),
        correctAnswer = "今天,课堂,上,大家,可以,提,问题",
        audioToSpeak = "今天课堂上大家可以提问题。"
    ),

    Exercise(
        id = "u60_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s4_p2_m3_1", "提", "tí", "mengajukan / menjinjing"),
            MatchPairItem("u60_s4_p2_m3_2", "提到", "tídào", "menyebutkan"),
            MatchPairItem("u60_s4_p2_m3_3", "演讲", "yǎnjiǎng", "pidato"),
            MatchPairItem("u60_s4_p2_m3_4", "行李", "xíngli", "barang bagasi")
        )
    ),

    Exercise(
        id = "u60_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengangkat / menyebutkan",
        sentenceWithBlank = "提 (________)",
        targetHanzi = "提",
        targetPinyin = "tí",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "提"
    ),

    Exercise(
        id = "u60_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam pidatonya dia menyebutkan pengalaman belajarnya di Tiongkok.",
        targetHanzi = "他 在 演讲 中 提到 了 留学 经历",
        targetPinyin = "Tā zài yǎnjiǎng zhōng tídào le liúxué jīnglì",
        wordChips = listOf("他:Tā", "在:zài", "演讲:yǎnjiǎng", "中:zhōng", "提到:tídào", "了:le", "留学:liúxué", "经历:jīnglì"),
        correctAnswer = "他,在,演讲,中,提到,了,留学,经历",
        illustrationRes = 0,
        audioToSpeak = "他在演讲中提到了留学经历。"
    ),

    Exercise(
        id = "u60_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文章 里 提到 了 几个 保持 健康 的 方法",
        targetPinyin = "Wénzhāng lǐ tídào le jǐgè bǎochí jiànkāng de fāngfǎ",
        targetTranslation = "Artikel itu menyebutkan beberapa cara efektif menjaga kesehatan.",
        correctAnswer = "Wénzhāng lǐ tídào le jǐgè bǎochí jiànkāng de fāngfǎ\n文章 里 提到 了 几个 保持 健康 的 方法",
        options = listOf(
            "Wénzhāng lǐ tídào le jǐgè bǎochí jiànkāng de fāngfǎ\n文章 里 提到 了 几个 保持 健康 的 方法",
            "Gōngyuán lǐ zhòngzhí le xǔduō yánsè xiānyàn de xiānhuā\n公园 里 种植 了 许多 颜色 鲜艳 的 鲜花",
            "Túshūguǎn lǐ shōucáng le dàliàng zhēnguì lìshǐ de zīliào\n图书馆 里 收藏 了 大量 珍贵 历史 的 资料"
        ),
        audioToSpeak = "文章里提到了几个保持健康的方法。"
    ),

    Exercise(
        id = "u60_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提到",
        targetPinyin = "tídào",
        targetTranslation = "menyebutkan",
        correctAnswer = "menyebutkan",
        audioToSpeak = "提到",
        pictureOptions = listOf(
            PictureOption("u60_s4_p2_opt7_1", "menyebutkan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u60_s4_p2_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u60_s4_p2_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u60_s4_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u60_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebutkan / merujuk",
        sentenceWithBlank = "提到 (________)",
        targetHanzi = "提到",
        targetPinyin = "tídào",
        correctAnswer = "tidao",
        keyboardKeys = listOf("t", "i", "d", "a", "o", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "提到"
    ),

    Exercise(
        id = "u60_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari saya bantu menjinjing tas belanjaan yang berat ini.",
        targetHanzi = "让 我 帮 您 提 这个 重 袋子 吧",
        targetPinyin = "Ràng wǒ bāng nín tí zhège zhòng dàizi ba",
        wordChips = listOf("让:Ràng", "我:wǒ", "帮:bāng", "您:nín", "提:tí", "这个:zhège", "重:zhòng", "袋子:dàizi", "吧:ba"),
        correctAnswer = "让,我,帮,您,提,这个,重,袋子,吧",
        audioToSpeak = "让我帮您提这个重袋子吧。"
    ),

    Exercise(
        id = "u60_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s4_p2_m10_1", "谈", "tán", "berbincang"),
            MatchPairItem("u60_s4_p2_m10_2", "讨论", "tǎolùn", "berdiskusi"),
            MatchPairItem("u60_s4_p2_m10_3", "提", "tí", "mengajukan / menjinjing"),
            MatchPairItem("u60_s4_p2_m10_4", "提到", "tídào", "menyebutkan")
        )
    )
)
