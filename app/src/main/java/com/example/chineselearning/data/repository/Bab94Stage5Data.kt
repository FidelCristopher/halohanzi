package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage5Part1Exercises = listOf(
    Exercise(
        id = "u94_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温度",
        targetPinyin = "wēndù",
        targetTranslation = "temperatur / suhu",
        correctAnswer = "temperatur / suhu",
        audioToSpeak = "温度",
        pictureOptions = listOf(
            PictureOption("u94_s5_p1_opt1_1", "temperatur / suhu", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u94_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u94_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u94_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u94_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu air laut yang terus meningkat mengancam kelangsungan hidup terumbu karang.",
        targetHanzi = "海水 温度 持续 升高 威胁 着 珊瑚 的 生存 。",
        targetPinyin = "Hǎishuǐ wēndù chíxù shēnggāo wēixié zhe shānhú de shēngcún .",
        wordChips = listOf("海水:Hǎishuǐ", "温度:wēndù", "持续:chíxù", "升高:shēnggāo", "威胁:wēixié", "着:zhe", "珊瑚:shānhú", "的:de", "生存:shēngcún", "。:."),
        correctAnswer = "海水,温度,持续,升高,威胁,着,珊瑚,的,生存,。",
        audioToSpeak = "海水温度持续升高威胁着珊瑚的生存。"
    ),

    Exercise(
        id = "u94_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s5_p1_m3_1", "温度", "wēndù", "temperatur / suhu"),
            MatchPairItem("u94_s5_p1_m3_2", "烟", "yān", "asap / kabut tipis"),
            MatchPairItem("u94_s5_p1_m3_3", "火山", "huǒshān", "gunung berapi"),
            MatchPairItem("u94_s5_p1_m3_4", "珊瑚", "shānhú", "terumbu karang")
        )
    ),

    Exercise(
        id = "u94_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "temperatur / suhu",
        sentenceWithBlank = "温度 (________)",
        targetHanzi = "温度",
        targetPinyin = "wēndù",
        correctAnswer = "wendu",
        keyboardKeys = listOf("w", "e", "n", "d", "u", "a", "i", "o", "g", "b", "h", "s"),
        audioToSpeak = "温度"
    ),

    Exercise(
        id = "u94_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kawah gunung berapi di kejauhan tampak mengepulkan asap putih tipis ke langit.",
        targetHanzi = "远处 的 火山口 正 缓缓 冒出 白色 的 烟 。",
        targetPinyin = "Yuǎnchù de huǒshānkǒu zhèng huǎnhuǎn màochū báisè de yān .",
        wordChips = listOf("远处:Yuǎnchù", "的:de", "火山口:huǒshānkǒu", "正:zhèng", "缓缓:huǎnhuǎn", "冒出:màochū", "白色:báisè", "的:de", "烟:yān", "。:."),
        correctAnswer = "远处,的,火山口,正,缓缓,冒出,白色,的,烟,。",
        illustrationRes = 0,
        audioToSpeak = "远处的火山口正缓缓冒出白色的烟。"
    ),

    Exercise(
        id = "u94_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "温室 里 的 温度 控制 得 非常 适合 植物 生长 。",
        targetPinyin = "Wēnshì lǐ de wēndù kòngzhì de fēicháng shìhé zhíwù shēngzhǎng .",
        targetTranslation = "Suhu di dalam rumah kaca diatur dengan sangat ideal untuk pertumbuhan tanaman.",
        correctAnswer = "Wēnshì lǐ de wēndù kòngzhì de fēicháng shìhé zhíwù shēngzhǎng .\n温室 里 的 温度 控制 得 非常 适合 植物 生长 。",
        options = listOf(
            "Wēnshì lǐ de wēndù kòngzhì de fēicháng shìhé zhíwù shēngzhǎng .\n温室 里 的 温度 控制 得 非常 适合 植物 生长 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "温室里的温度控制得非常适合植物生长。"
    ),

    Exercise(
        id = "u94_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烟",
        targetPinyin = "yān",
        targetTranslation = "asap / kabut tipis",
        correctAnswer = "asap / kabut tipis",
        audioToSpeak = "烟",
        pictureOptions = listOf(
            PictureOption("u94_s5_p1_opt7_1", "asap / kabut tipis", "", R.drawable.art_weather_rain, true),
            PictureOption("u94_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u94_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u94_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u94_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asap / kabut tipis",
        sentenceWithBlank = "烟 (________)",
        targetHanzi = "烟",
        targetPinyin = "yān",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "烟"
    ),

    Exercise(
        id = "u94_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabut pagi menyelimuti permukaan sungai seperti asap tipis yang sangat puitis.",
        targetHanzi = "清晨 江面 笼罩 着 一 层 如 烟 般 的 薄雾 。",
        targetPinyin = "Qīngchén jiāngmiàn lǒngzhào zhe yì céng rú yān bān de bówù .",
        wordChips = listOf("清晨:Qīngchén", "江面:jiāngmiàn", "笼罩:lǒngzhào", "着:zhe", "一:yì", "层:céng", "如:rú", "烟:yān", "般:bān", "的:de", "薄雾:bówù", "。:."),
        correctAnswer = "清晨,江面,笼罩,着,一,层,如,烟,般,的,薄雾,。",
        audioToSpeak = "清晨江面笼罩着一层如烟般的薄雾。"
    ),

    Exercise(
        id = "u94_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s5_p1_m10_1", "温度", "wēndù", "derajat suhu"),
            MatchPairItem("u94_s5_p1_m10_2", "烟", "yān", "asap / uap"),
            MatchPairItem("u94_s5_p1_m10_3", "薄雾", "bówù", "kabut tipis"),
            MatchPairItem("u94_s5_p1_m10_4", "植物", "zhíwù", "tumbuhan")
        )
    )
)

val bab94Stage5Part2Exercises = listOf(
    Exercise(
        id = "u94_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "云",
        targetPinyin = "yún",
        targetTranslation = "awan",
        correctAnswer = "awan",
        audioToSpeak = "云",
        pictureOptions = listOf(
            PictureOption("u94_s5_p2_opt1_1", "awan", "", R.drawable.art_weather_rain, true),
            PictureOption("u94_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u94_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u94_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u94_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan putih di langit biru bergerak perlahan mengikuti tiupan angin gunung.",
        targetHanzi = "蓝天 上 的 白 云 随着 山风 缓缓 飘动 。",
        targetPinyin = "Lántiān shàng de bái yún suízhe shānfēng huǎnhuǎn piāodòng .",
        wordChips = listOf("蓝天:Lántiān", "上:shàng", "的:de", "白:bái", "云:yún", "随着:suízhe", "山风:shānfēng", "缓缓:huǎnhuǎn", "飘动:piāodòng", "。:."),
        correctAnswer = "蓝天,上,的,白,云,随着,山风,缓缓,飘动,。",
        audioToSpeak = "蓝天上的白云随着山风缓缓飘动。"
    ),

    Exercise(
        id = "u94_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s5_p2_m3_1", "云", "yún", "awan"),
            MatchPairItem("u94_s5_p2_m3_2", "着", "zháo", "tersulut / terkena"),
            MatchPairItem("u94_s5_p2_m3_3", "乌云", "wūyún", "awan mendung"),
            MatchPairItem("u94_s5_p2_m3_4", "着凉", "zháoliáng", "masuk angin / kedinginan")
        )
    ),

    Exercise(
        id = "u94_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awan",
        sentenceWithBlank = "云 (________)",
        targetHanzi = "云",
        targetPinyin = "yún",
        correctAnswer = "yun",
        keyboardKeys = listOf("y", "u", "n", "a", "e", "i", "o", "g", "b", "d", "h", "s"),
        audioToSpeak = "云"
    ),

    Exercise(
        id = "u94_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suhu malam ini turun drastis, jangan sampai kedinginan saat berkemah di gunung.",
        targetHanzi = "今晚 气温 骤降 ， 在 山里 露营 千万 别 着 凉 。",
        targetPinyin = "Jīnwǎn qìwēn zhòujiàng , zài shānlǐ lùyíng qiānwàn bié zháo liáng .",
        wordChips = listOf("今晚:Jīnwǎn", "气温:qìwēn", "骤降:zhòujiàng", "，:,", "在:zài", "山里:shānlǐ", "露营:lùyíng", "千万:qiānwàn", "别:bié", "着:zháo", "凉:liáng", "。:."),
        correctAnswer = "今晚,气温,骤降,，,在,山里,露营,千万,别,着,凉,。",
        illustrationRes = 0,
        audioToSpeak = "今晚气温骤降，在山里露营千万别着凉。"
    ),

    Exercise(
        id = "u94_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天边 聚集 了 厚厚 的 乌云 ， 很快 就 要 下雨 了 。",
        targetPinyin = "Tiānbiān jùjí le hòuhòu de wūyún , hěnkuài jiù yào xiàyǔ le .",
        targetTranslation = "Awan mendung tebal berkumpul di cakrawala, sebentar lagi akan turun hujan.",
        correctAnswer = "Tiānbiān jùjí le hòuhòu de wūyún , hěnkuài jiù yào xiàyǔ le .\n天边 聚集 了 厚厚 的 乌云 ， 很快 就 要 下雨 了 。",
        options = listOf(
            "Tiānbiān jùjí le hòuhòu de wūyún , hěnkuài jiù yào xiàyǔ le .\n天边 聚集 了 厚厚 的 乌云 ， 很快 就 要 下雨 了 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "天边聚集了厚厚的乌云，很快就要下雨了。"
    ),

    Exercise(
        id = "u94_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着",
        targetPinyin = "zháo",
        targetTranslation = "tersulut / terkena",
        correctAnswer = "tersulut / terkena",
        audioToSpeak = "着",
        pictureOptions = listOf(
            PictureOption("u94_s5_p2_opt7_1", "tersulut / terkena", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u94_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u94_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u94_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u94_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersulut / terkena",
        sentenceWithBlank = "着 (________)",
        targetHanzi = "着",
        targetPinyin = "zháo",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "着"
    ),

    Exercise(
        id = "u94_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumput kering di padang sangat mudah tersulut api pada cuaca panas ekstrem.",
        targetHanzi = "干枯 的 杂草 在 酷暑 天气 下 极易 着 火 。",
        targetPinyin = "Gānkū de zácǎo zài kùshǔ tiānqì xià jíyì zháo huǒ .",
        wordChips = listOf("干枯:Gānkū", "的:de", "杂草:zácǎo", "在:zài", "酷暑:kùshǔ", "天气:tiānqì", "下:xià", "极易:jíyì", "着:zháo", "火:huǒ", "。:."),
        correctAnswer = "干枯,的,杂草,在,酷暑,天气,下,极易,着,火,。",
        audioToSpeak = "干枯的杂草在酷暑天气下极易着火。"
    ),

    Exercise(
        id = "u94_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s5_p2_m10_1", "云", "yún", "gumpalan awan"),
            MatchPairItem("u94_s5_p2_m10_2", "着火", "zháohuǒ", "terbakar / tersulut api"),
            MatchPairItem("u94_s5_p2_m10_3", "露营", "lùyíng", "berkemah"),
            MatchPairItem("u94_s5_p2_m10_4", "骤降", "zhòujiàng", "turun drastis")
        )
    )
)
