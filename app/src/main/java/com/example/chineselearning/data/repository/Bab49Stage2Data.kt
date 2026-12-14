package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab49Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (夏天 -> musim panas)
    Exercise(
        id = "u49_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        targetTranslation = "musim panas",
        correctAnswer = "musim panas",
        audioToSpeak = "夏天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_opt1", "musim panas", "", R.drawable.ic_weather_hot, true),
            PictureOption("u49_s2_p1_opt2", "musim dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u49_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Musim panas banyak orang suka berenang di laut.)
    Exercise(
        id = "u49_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas banyak orang suka pergi ke pantai berenang.",
        targetHanzi = "夏天 很多人 喜欢 去 海边 游泳 。",
        targetPinyin = "Xiàtiān hěnduōrén xǐhuan qù hǎibiān yóuyǒng .",
        wordChips = listOf("夏天:Xiàtiān", "很多人:hěnduōrén", "喜欢:xǐhuan", "去:qù", "海边:hǎibiān", "游泳:yóuyǒng", "。:."),
        correctAnswer = "夏天,很多人,喜欢,去,海边,游泳,。",
        audioToSpeak = "炎热的夏天，去林木葱郁的森林山区避暑十分惬意。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Panas & Gugur)
    Exercise(
        id = "u49_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p1_m1", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u49_s2_p1_m2", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u49_s2_p1_m3", "游泳", "yóuyǒng", "berenang"),
            MatchPairItem("u49_s2_p1_m4", "丰收", "fēngshōu", "panen raya")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (musim panas -> xiàtiān)
    Exercise(
        id = "u49_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim panas",
        sentenceWithBlank = "夏天 (________)",
        targetHanzi = "夏天",
        targetPinyin = "xiàtiān",
        correctAnswer = "xiatian",
        keyboardKeys = listOf("x", "i", "a", "t", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "夏天"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur adalah musim keemasan buah-buahan panen raya.",
        targetHanzi = "秋天 是 水果 丰收 的 金色 季节 。",
        targetPinyin = "Qiūtiān shì shuǐguǒ fēngshōu de jīnsè jìjié .",
        wordChips = listOf("秋天:Qiūtiān", "是:shì", "水果:shuǐguǒ", "丰收:fēngshōu", "的:de", "金色:jīnsè", "季节:jìjié", "。:."),
        correctAnswer = "秋天,是,水果,丰收,的,金色,季节,。",
        illustrationRes = 0,
        audioToSpeak = "秋天是农家收获丰硕果实、层林尽染的金色季节。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南方 的 夏天 天气 往往 非常 炎热 。",
        targetPinyin = "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .",
        targetTranslation = "Musim panas di selatan cuacanya kerap amat terik.",
        correctAnswer = "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .\n南方 的 夏天 天气 往往 非常 炎热 。",
        options = listOf(
            "Nánfāng de xiàtiān tiānqì wǎngwǎng fēicháng yánrè .\n南方 的 夏天 天气 往往 非常 炎热 。",
            "Běifāng de dōngjì qìhòu jīngcháng jíqí yánhán .\n北方 的 冬季 气候 经常 极其 严寒 。",
            "Gāoyuán de chūnjì qìwēn tōngcháng xiāngdāng liángshuǎng .\n高原 的 春季 气温 通常 相当 凉爽 。"
        ),
        audioToSpeak = "南方的夏天天气往往非常炎热。"
    ),

    // 7. Soal 7: Pilihan Gambar (秋天 -> musim gugur)
    Exercise(
        id = "u49_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秋天",
        targetPinyin = "qiūtiān",
        targetTranslation = "musim gugur",
        correctAnswer = "musim gugur",
        audioToSpeak = "秋天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p1_opt7_1", "musim gugur", "", R.drawable.ic_weather_good, true),
            PictureOption("u49_s2_p1_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u49_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u49_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (musim gugur -> qiūtiān)
    Exercise(
        id = "u49_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim gugur",
        sentenceWithBlank = "秋天 (________)",
        targetHanzi = "秋天",
        targetPinyin = "qiūtiān",
        correctAnswer = "qiutian",
        keyboardKeys = listOf("q", "i", "u", "t", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "秋天"
    ),

    // 9. Soal 9: Susun Kalimat (Musim gugur daun maple di gunung memerah.)
    Exercise(
        id = "u49_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur daun maple di bukit semuanya berubah merah.",
        targetHanzi = "秋天 山上 的 枫叶 全部 变红 了 。",
        targetPinyin = "Qiūtiān shānshang de fēngyè quánbù biànhóng le .",
        wordChips = listOf("秋天:Qiūtiān", "山上:shānshang", "的:de", "枫叶:fēngyè", "全部:quánbù", "变红:biànhóng", "了:le", "。:."),
        correctAnswer = "秋天,山上,的,枫叶,全部,变红,了,。",
        audioToSpeak = "秋天山上的枫叶全部变红了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Panas & Gugur)
    Exercise(
        id = "u49_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p1_m10_1", "夏天", "xiàtiān", "musim panas"),
            MatchPairItem("u49_s2_p1_m10_2", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u49_s2_p1_m3", "枫叶", "fēngyè", "daun maple"),
            MatchPairItem("u49_s2_p1_m4", "炎热", "yánrè", "terik panas")
        )
    )
)

val bab49Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (冬天 -> musim dingin)
    Exercise(
        id = "u49_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冬天",
        targetPinyin = "dōngtiān",
        targetTranslation = "musim dingin",
        correctAnswer = "musim dingin",
        audioToSpeak = "冬天",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_opt1", "musim dingin", "", R.drawable.ic_weather_snow, true),
            PictureOption("u49_s2_p2_opt2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Musim dingin di utara sering turun salju.)
    Exercise(
        id = "u49_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin di wilayah utara sering turun salju lebat.",
        targetHanzi = "北方 的 冬天 经常 下 鹅毛 大雪 。",
        targetPinyin = "Běifāng de dōngtiān jīngcháng xià émáo dàxuě .",
        wordChips = listOf("北方:Běifāng", "的:de", "冬天:dōngtiān", "经常:jīngcháng", "下:xià", "鹅毛:émáo", "大雪:dàxuě", "。:."),
        correctAnswer = "北方,的,冬天,经常,下,鹅毛,大雪,。",
        audioToSpeak = "北方冬天白雪皑皑，江面被厚实的冰层牢牢冻住。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dingin & Empat Musim)
    Exercise(
        id = "u49_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p2_m1", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u49_s2_p2_m2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s2_p2_m3", "大雪", "dàxuě", "salju lebat"),
            MatchPairItem("u49_s2_p2_m4", "气候", "qìhòu", "iklim hawa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (musim dingin -> dōngtiān)
    Exercise(
        id = "u49_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim dingin",
        sentenceWithBlank = "冬天 (________)",
        targetHanzi = "冬天",
        targetPinyin = "dōngtiān",
        correctAnswer = "dongtian",
        keyboardKeys = listOf("d", "o", "n", "g", "t", "i", "a", "e", "u", "b", "h", "j"),
        audioToSpeak = "冬天"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota pantai ini sepanjang tahun empat musim iklimnya nyaman.",
        targetHanzi = "这座 海滨 城市 一年 四季 气候 宜人 。",
        targetPinyin = "Zhèzuò hǎibīn chéngshì yìnián sìjì qìhòu yírén .",
        wordChips = listOf("这座:Zhèzuò", "海滨:hǎibīn", "城市:chéngshì", "一年:yìnián", "四季:sìjì", "气候:qìhòu", "宜人:yírén", "。:."),
        correctAnswer = "这座,海滨,城市,一年,四季,气候,宜人,。",
        illustrationRes = 0,
        audioToSpeak = "这座海滨花园城市气候温暖湿润，一年四季都绿树成荫。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "寒冷 冬天 河面 结 了 厚厚 冰层 。",
        targetPinyin = "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .",
        targetTranslation = "Musim dingin permukaan kali membeku es tebal.",
        correctAnswer = "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .\n寒冷 冬天 河面 结 了 厚厚 冰层 。",
        options = listOf(
            "Hánlěng dōngtiān hémiàn jié le hòuhòu bīngcéng .\n寒冷 冬天 河面 结 了 厚厚 冰层 。",
            "Gānzào jìfēng línqū jī qǐ hòuhòu kūyè .\n干燥 季风 林区 积 起 厚厚 枯叶 。",
            "Cháoshī yǔjì wādì jù qǐ wāngwāng shuǐwā .\n潮湿 雨季 洼地 聚 起 汪汪 水洼 。"
        ),
        audioToSpeak = "寒冷冬天河面结了厚厚冰层。"
    ),

    // 7. Soal 7: Pilihan Gambar (四季 -> empat musim)
    Exercise(
        id = "u49_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        targetTranslation = "empat musim",
        correctAnswer = "empat musim",
        audioToSpeak = "四季",
        pictureOptions = listOf(
            PictureOption("u49_s2_p2_opt7_1", "empat musim", "", R.drawable.ic_weather_sunny_clear, true),
            PictureOption("u49_s2_p2_opt7_2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u49_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (empat musim -> sìjì)
    Exercise(
        id = "u49_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empat musim",
        sentenceWithBlank = "四季 (________)",
        targetHanzi = "四季",
        targetPinyin = "sìjì",
        correctAnswer = "siji",
        keyboardKeys = listOf("s", "i", "j", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "四季"
    ),

    // 9. Soal 9: Susun Kalimat (Empat musim setahun hadirkan panorama menawan.)
    Exercise(
        id = "u49_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Empat musim setahun menampilkan pemandangan kaya memikat.",
        targetHanzi = "一年 四季 展现 出 丰富 迷人 景色 。",
        targetPinyin = "Yìnián sìjì zhǎnxiàn chū fēngfù mírén jǐngsè .",
        wordChips = listOf("一年:Yìnián", "四季:sìjì", "展现:zhǎnxiàn", "出:chū", "丰富:fēngfù", "迷人:mírén", "景色:jǐngsè", "。:."),
        correctAnswer = "一年,四季,展现,出,丰富,迷人,景色,。",
        audioToSpeak = "一年四季展现出丰富迷人景色。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dingin & Empat Musim)
    Exercise(
        id = "u49_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s2_p2_m10_1", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u49_s2_p2_m10_2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s2_p2_m3", "景色", "jǐngsè", "pemandangan"),
            MatchPairItem("u49_s2_p2_m4", "宜人", "yírén", "menyenangkan")
        )
    )
)
