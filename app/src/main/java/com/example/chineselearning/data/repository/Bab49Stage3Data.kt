package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab49Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (季节 -> musim / kurun)
    Exercise(
        id = "u49_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季节",
        targetPinyin = "jìjié",
        targetTranslation = "musim",
        correctAnswer = "musim",
        audioToSpeak = "季节",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_opt1", "musim", "", R.drawable.ic_weather_really_good, true),
            PictureOption("u49_s3_p1_opt2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u49_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ganti musim harus perhatikan pakaian.)
    Exercise(
        id = "u49_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim pergantian cuaca harus perhatikan menyesuaikan pakaian.",
        targetHanzi = "换季 季节 一定 要 注意 增减 衣物 。",
        targetPinyin = "Huànjì jìjié yídìng yào zhùyì zēngjiǎn yīwù .",
        wordChips = listOf("换季:Huànjì", "季节:jìjié", "一定:yídìng", "要:yào", "注意:zhùyì", "增减:zēngjiǎn", "衣物:yīwù", "。:."),
        correctAnswer = "换季,季节,一定,要,注意,增减,衣物,。",
        audioToSpeak = "换季时节早晚温差显著，一定要根据季节变化增减衣物。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Musim & Kurun)
    Exercise(
        id = "u49_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p1_m1", "季节", "jìjié", "musim / kurun"),
            MatchPairItem("u49_s3_p1_m2", "季", "jì", "periode musim"),
            MatchPairItem("u49_s3_p1_m3", "雨季", "yǔjì", "musim hujan"),
            MatchPairItem("u49_s3_p1_m4", "衣物", "yīwù", "pakaian baju")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (musim -> jìjié)
    Exercise(
        id = "u49_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim",
        sentenceWithBlank = "季节 (________)",
        targetHanzi = "季节",
        targetPinyin = "jìjié",
        correctAnswer = "jijie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "季节"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum musim hujan tiba periksa pipa saluran air.",
        targetHanzi = "雨 季 来临 前 检查 排水 管道 。",
        targetPinyin = "Yǔ jì láilín qián jiǎnchá páishuǐ guǎndào .",
        wordChips = listOf("雨:Yǔ", "季:jì", "来临:láilín", "前:qián", "检查:jiǎnchá", "排水:páishuǐ", "管道:guǎndào", "。:."),
        correctAnswer = "雨,季,来临,前,检查,排水,管道,。",
        illustrationRes = 0,
        audioToSpeak = "雨季来临之前，市政部门对城市所有的排水管道做好了排查。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一年 之中 你 最 喜欢 哪个 季节 ？",
        targetPinyin = "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?",
        targetTranslation = "Dalam setahun musim mana yang paling kamu sukai?",
        correctAnswer = "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?\n一年 之中 你 最 喜欢 哪个 季节 ？",
        options = listOf(
            "Yìnián zhīzhōng nǐ zuì xǐhuan nǎge jìjié ?\n一年 之中 你 最 喜欢 哪个 季节 ？",
            "Sìjì zhīzhōng tā zuì shìyìng hézhǒng qìhòu ?\n四季 之中 他 最 适应 何种 气候 ？",
            "Yìshēng zhīzhōng shuí zuì nánwàng nǎduàn niánhuá ?\n一生 之中 谁 最 难忘 哪段 年华 ？"
        ),
        audioToSpeak = "一年之中你最喜欢哪个季节？"
    ),

    // 7. Soal 7: Pilihan Gambar (季 -> musim periode)
    Exercise(
        id = "u49_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季",
        targetPinyin = "jì",
        targetTranslation = "musim",
        correctAnswer = "musim",
        audioToSpeak = "季",
        pictureOptions = listOf(
            PictureOption("u49_s3_p1_opt7_1", "musim", "", R.drawable.art_weather_rain, true),
            PictureOption("u49_s3_p1_opt7_2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (musim periode -> jì)
    Exercise(
        id = "u49_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim / periode",
        sentenceWithBlank = "季 (________)",
        targetHanzi = "季",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "季"
    ),

    // 9. Soal 9: Susun Kalimat (Masuk musim panas kebun buah sambut panen.)
    Exercise(
        id = "u49_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk musim panas kebun menyambut suasana panen sibuk.",
        targetHanzi = "进入 夏季 果园 迎来 丰收 繁忙 景象 。",
        targetPinyin = "Jìnrù xiàjì guǒyuán yínglái fēngshōu fánmáng jǐngxiàng .",
        wordChips = listOf("进入:Jìnrù", "夏季:xiàjì", "果园:guǒyuán", "迎来:yínglái", "丰收:fēngshōu", "繁忙:fánmáng", "景象:jǐngxiàng", "。:."),
        correctAnswer = "进入,夏季,果园,迎来,丰收,繁忙,景象,。",
        audioToSpeak = "进入夏季果园迎来丰收繁忙景象。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Musim & Kurun)
    Exercise(
        id = "u49_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p1_m10_1", "季节", "jìjié", "musim"),
            MatchPairItem("u49_s3_p1_m10_2", "季", "jì", "periode"),
            MatchPairItem("u49_s3_p1_m3", "景象", "jǐngxiàng", "panorama"),
            MatchPairItem("u49_s3_p1_m4", "管道", "guǎndào", "pipa saluran")
        )
    )
)

val bab49Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (比较 -> dibandingkan / lumayan)
    Exercise(
        id = "u49_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        targetTranslation = "lumayan",
        correctAnswer = "lumayan",
        audioToSpeak = "比较",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_opt1", "lumayan", "", R.drawable.ic_weather_forecast, true),
            PictureOption("u49_s3_p2_opt2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dibandingkan kemarin hari ini lumayan hangat.)
    Exercise(
        id = "u49_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dibandingkan kemarin, cuaca hari ini lumayan hangat.",
        targetHanzi = "比起 昨天 ， 今天 天气 比较 暖和 。",
        targetPinyin = "Bǐqǐ zuótiān , jīntiān tiānqì bǐjiào nuǎnhuo .",
        wordChips = listOf("比起:Bǐqǐ", "昨天:zuótiān", "，:,", "今天:jīntiān", "天气:tiānqì", "比较:bǐjiào", "暖和:nuǎnhuo", "。:."),
        correctAnswer = "比起,昨天,，,今天,天气,比较,暖和,。",
        audioToSpeak = "今年的冬天比起往年来，气温明显感觉要暖和一些。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lumayan & Kurang Buruk)
    Exercise(
        id = "u49_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p2_m1", "比较", "bǐjiào", "lumayan agak"),
            MatchPairItem("u49_s3_p2_m2", "差", "chà", "kurang / buruk"),
            MatchPairItem("u49_s3_p2_m3_1", "质量", "zhìliàng", "mutu kualitas"),
            MatchPairItem("u49_s3_p2_m4", "暖和", "nuǎnhuo", "hangat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lumayan agak -> bǐjiào)
    Exercise(
        id = "u49_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dibandingkan / lumayan",
        sentenceWithBlank = "比较 (________)",
        targetHanzi = "比较",
        targetPinyin = "bǐjiào",
        correctAnswer = "bijiao",
        keyboardKeys = listOf("b", "i", "j", "a", "o", "e", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "比较"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini mutu udara di luar ruangan relatif kurang baik.",
        targetHanzi = "今天 室外 的 空气 质量 比较 差 。",
        targetPinyin = "Jīntiān shìwài de kōngqì zhìliàng bǐjiào chà .",
        wordChips = listOf("今天:Jīntiān", "室外:shìwài", "的:de", "空气:kōngqì", "质量:zhìliàng", "比较:bǐjiào", "差:chà", "。:."),
        correctAnswer = "今天,室外,的,空气,质量,比较,差,。",
        illustrationRes = 0,
        audioToSpeak = "受寒流影响，今天早晨的室外空气质量比较差。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 最近 的 身体 状况 比较 差 。",
        targetPinyin = "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .",
        targetTranslation = "Kondisi tubuhnya akhir-akhir ini lumayan buruk.",
        correctAnswer = "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .\n他 最近 的 身体 状况 比较 差 。",
        options = listOf(
            "Tā zuìjìn de shēntǐ zhuàngkuàng bǐjiào chà .\n他 最近 的 身体 状况 比较 差 。",
            "Tā zuówǎn de shuìmián zhìliàng xiāngduì chà .\n她 昨晚 的 睡眠 质量 相对 差 。",
            "Xiǎo duì gāngcái de jìngjì zhuàngtài jíqí chà .\n小 队 刚才 的 竞技 状态 极其 差 。"
        ),
        audioToSpeak = "他最近的身体状况比较差。"
    ),

    // 7. Soal 7: Pilihan Gambar (差 -> kurang memuaskan)
    Exercise(
        id = "u49_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差",
        targetPinyin = "chà",
        targetTranslation = "kurang",
        correctAnswer = "kurang",
        audioToSpeak = "差",
        pictureOptions = listOf(
            PictureOption("u49_s3_p2_opt7_1", "kurang", "", R.drawable.art_weather_cold, true),
            PictureOption("u49_s3_p2_opt7_2", "cerah", "", R.drawable.ic_weather_sunny_clear, false),
            PictureOption("u49_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kurang buruk -> chà)
    Exercise(
        id = "u49_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurang / buruk",
        sentenceWithBlank = "差 (________)",
        targetHanzi = "差",
        targetPinyin = "chà",
        correctAnswer = "cha",
        keyboardKeys = listOf("c", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "差"
    ),

    // 9. Soal 9: Susun Kalimat (Nilai dua kelas bila dibanding selisihnya tak jauh.)
    Exercise(
        id = "u49_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nilai dua kelas diperbandingkan, selisihnya tidak besar.",
        targetHanzi = "两 班 成绩 比较 ， 相差 不 大 。",
        targetPinyin = "Liǎng bān chéngjì bǐjiào , xiāngchà bù dà .",
        wordChips = listOf("两:Liǎng", "班:bān", "成绩:chéngjì", "比较:bǐjiào", "，:,", "相差:xiāngchà", "不:bù", "大:dà", "。:."),
        correctAnswer = "两,班,成绩,比较,，,相差,不,大,。",
        audioToSpeak = "两班成绩比较，相差不大。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lumayan & Selisih)
    Exercise(
        id = "u49_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s3_p2_m10_1", "比较", "bǐjiào", "dibandingkan"),
            MatchPairItem("u49_s3_p2_m10_2", "差", "chà", "kurang baik"),
            MatchPairItem("u49_s3_p2_m3", "状况", "zhuàngkuàng", "kondisi"),
            MatchPairItem("u49_s3_p2_m4", "相差", "xiāngchà", "selisih")
        )
    )
)
