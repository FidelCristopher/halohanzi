package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage3Part1Exercises = listOf(
    Exercise(
        id = "u94_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火",
        targetPinyin = "huǒ",
        targetTranslation = "api / kebakaran",
        correctAnswer = "api / kebakaran",
        audioToSpeak = "火",
        pictureOptions = listOf(
            PictureOption("u94_s3_p1_opt1_1", "api / kebakaran", "", R.drawable.art_weather_hot, true),
            PictureOption("u94_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u94_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u94_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u94_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat musim kemarau kering, dilarang menyalakan api di hutan demi mencegah kebakaran.",
        targetHanzi = "干燥 季节 严禁 在 森林 里 用 火 防止 火灾 。",
        targetPinyin = "Gānzào jìjié yánjìn zài sēnlín lǐ yòng huǒ fángzhǐ huǒzāi .",
        wordChips = listOf("干燥:Gānzào", "季节:jìjié", "严禁:yánjìn", "在:zài", "森林:sēnlín", "里:lǐ", "用:yòng", "火:huǒ", "防止:fángzhǐ", "火灾:huǒzāi", "。:."),
        correctAnswer = "干燥,季节,严禁,在,森林,里,用,火,防止,火灾,。",
        audioToSpeak = "干燥季节严禁在森林里用火防止火灾。"
    ),

    Exercise(
        id = "u94_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s3_p1_m3_1", "火", "huǒ", "api / kebakaran"),
            MatchPairItem("u94_s3_p1_m3_2", "降温", "jiàngwēn", "penurunan suhu"),
            MatchPairItem("u94_s3_p1_m3_3", "森林", "sēnlín", "hutan"),
            MatchPairItem("u94_s3_p1_m3_4", "冷空气", "lěngkōngqì", "udara dingin")
        )
    ),

    Exercise(
        id = "u94_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "api / kebakaran",
        sentenceWithBlank = "火 (________)",
        targetHanzi = "火",
        targetPinyin = "huǒ",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "b", "d", "s", "t"),
        audioToSpeak = "火"
    ),

    Exercise(
        id = "u94_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dipengaruhi massa udara dingin, besok seluruh kota akan mengalami penurunan suhu drastis.",
        targetHanzi = "受 冷空气 影响 ， 明天 全市 将 大幅 降温 。",
        targetPinyin = "Shòu lěngkōngqì yǐngxiǎng , míngtiān quánshì jiāng dàfú jiàngwēn .",
        wordChips = listOf("受:Shòu", "冷空气:lěngkōngqì", "影响:yǐngxiǎng", "，:,", "明天:míngtiān", "全市:quánshì", "将:jiāng", "大幅:dàfú", "降温:jiàngwēn", "。:."),
        correctAnswer = "受,冷空气,影响,，,明天,全市,将,大幅,降温,。",
        illustrationRes = 0,
        audioToSpeak = "受冷空气影响，明天全市将大幅降温。"
    ),

    Exercise(
        id = "u94_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雷电 击中 枯树 引起 了 这 场 山林 大火 。",
        targetPinyin = "Léidiàn jīzhòng kūshù yǐnqǐ le zhè chǎng shānlín dàhuǒ .",
        targetTranslation = "Sambaran petir pada pohon kering memicu kebakaran hutan pegunungan ini.",
        correctAnswer = "Léidiàn jīzhòng kūshù yǐnqǐ le zhè chǎng shānlín dàhuǒ .\n雷电 击中 枯树 引起 了 这 场 山林 大火 。",
        options = listOf(
            "Léidiàn jīzhòng kūshù yǐnqǐ le zhè chǎng shānlín dàhuǒ .\n雷电 击中 枯树 引起 了 这 场 山林 大火 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "雷电击中枯树引起了这场山林大火。"
    ),

    Exercise(
        id = "u94_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降温",
        targetPinyin = "jiàngwēn",
        targetTranslation = "penurunan suhu",
        correctAnswer = "penurunan suhu",
        audioToSpeak = "降温",
        pictureOptions = listOf(
            PictureOption("u94_s3_p1_opt7_1", "penurunan suhu", "", R.drawable.art_weather_cold, true),
            PictureOption("u94_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u94_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u94_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u94_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penurunan suhu",
        sentenceWithBlank = "降温 (________)",
        targetHanzi = "降温",
        targetPinyin = "jiàngwēn",
        correctAnswer = "jiangwen",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "w", "e", "o", "u", "b", "d", "s"),
        audioToSpeak = "降温"
    ),

    Exercise(
        id = "u94_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan gerimis sore ini membawa efek penurunan suhu yang sangat menyegarkan.",
        targetHanzi = "这 场 及时雨 为 炎热 的 城市 带来 了 降温 。",
        targetPinyin = "Zhè chǎng jíshíyǔ wèi yánrè de chéngshì dàilái le jiàngwēn .",
        wordChips = listOf("这:Zhè", "场:chǎng", "及时雨:jíshíyǔ", "为:wèi", "炎热:yánrè", "的:de", "城市:chéngshì", "带来:dàilái", "了:le", "降温:jiàngwēn", "。:."),
        correctAnswer = "这,场,及时雨,为,炎热,的,城市,带来,了,降温,。",
        audioToSpeak = "这场及时雨为炎热的城市带来了降温。"
    ),

    Exercise(
        id = "u94_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s3_p1_m10_1", "火", "huǒ", "nyala api"),
            MatchPairItem("u94_s3_p1_m10_2", "降温", "jiàngwēn", "suhu turun"),
            MatchPairItem("u94_s3_p1_m10_3", "火灾", "huǒzāi", "bencana kebakaran"),
            MatchPairItem("u94_s3_p1_m10_4", "雷电", "léidiàn", "guntur dan petir")
        )
    )
)

val bab94Stage3Part2Exercises = listOf(
    Exercise(
        id = "u94_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空",
        targetPinyin = "kōng",
        targetTranslation = "langit / kosong",
        correctAnswer = "langit / kosong",
        audioToSpeak = "空",
        pictureOptions = listOf(
            PictureOption("u94_s3_p2_opt1_1", "langit / kosong", "", R.drawable.art_sun_morning, true),
            PictureOption("u94_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u94_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u94_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u94_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekawanan burung camar terbang bebas di angkasa biru yang cerah.",
        targetHanzi = "一 群 海鸥 在 蔚蓝 的 空中 自由 飞翔 。",
        targetPinyin = "Yì qún hǎiōu zài wèilán de kōngzhōng zìyóu fēixiáng .",
        wordChips = listOf("一:Yì", "群:qún", "海鸥:hǎiōu", "在:zài", "蔚蓝:wèilán", "的:de", "空中:kōngzhōng", "自由:zìyóu", "飞翔:fēixiáng", "。:."),
        correctAnswer = "一,群,海鸥,在,蔚蓝,的,空中,自由,飞翔,。",
        audioToSpeak = "一群海鸥在蔚蓝的空中自由飞翔。"
    ),

    Exercise(
        id = "u94_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s3_p2_m3_1", "空", "kōng", "langit / kosong"),
            MatchPairItem("u94_s3_p2_m3_2", "凉", "liáng", "sejuk / dingin"),
            MatchPairItem("u94_s3_p2_m3_3", "空气", "kōngqì", "udara"),
            MatchPairItem("u94_s3_p2_m3_4", "溪水", "xīshuǐ", "air sungai kecil")
        )
    ),

    Exercise(
        id = "u94_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langit / kosong",
        sentenceWithBlank = "空 (________)",
        targetHanzi = "空",
        targetPinyin = "kōng",
        correctAnswer = "kong",
        keyboardKeys = listOf("k", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "s"),
        audioToSpeak = "空"
    ),

    Exercise(
        id = "u94_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air sungai kecil di pegunungan sangat jernih dan terasa sejuk di tangan.",
        targetHanzi = "山谷 里 的 溪水 清澈 见底 ， 摸 起来 很 凉 。",
        targetPinyin = "Shāngǔ lǐ de xīshuǐ qīngchè jiàndǐ , mō qǐlái hěn liáng .",
        wordChips = listOf("山谷:Shāngǔ", "里:lǐ", "的:de", "溪水:xīshuǐ", "清澈:qīngchè", "见底:jiàndǐ", "，:,", "摸:mō", "起来:qǐlái", "很:hěn", "凉:liáng", "。:."),
        correctAnswer = "山谷,里,的,溪水,清澈,见底,，,摸,起来,很,凉,。",
        illustrationRes = 0,
        audioToSpeak = "山谷里的溪水清澈见底，摸起来很凉。"
    ),

    Exercise(
        id = "u94_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 森林 里 的 空气 格外 清新 ， 令人 心旷神怡 。",
        targetPinyin = "Qīngchén sēnlín lǐ de kōngqì géwài qīngxīn , lìngrén xīnkuàngshényí .",
        targetTranslation = "Udara pagi di dalam hutan amat segar sehingga menenangkan jiwa.",
        correctAnswer = "Qīngchén sēnlín lǐ de kōngqì géwài qīngxīn , lìngrén xīnkuàngshényí .\n清晨 森林 里 的 空气 格外 清新 ， 令人 心旷神怡 。",
        options = listOf(
            "Qīngchén sēnlín lǐ de kōngqì géwài qīngxīn , lìngrén xīnkuàngshényí .\n清晨 森林 里 的 空气 格外 清新 ， 令人 心旷神怡 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "清晨森林里的空气格外清新，令人心旷神怡。"
    ),

    Exercise(
        id = "u94_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉",
        targetPinyin = "liáng",
        targetTranslation = "sejuk / dingin",
        correctAnswer = "sejuk / dingin",
        audioToSpeak = "凉",
        pictureOptions = listOf(
            PictureOption("u94_s3_p2_opt7_1", "sejuk / dingin", "", R.drawable.art_food_water, true),
            PictureOption("u94_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u94_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u94_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u94_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejuk / dingin",
        sentenceWithBlank = "凉 (________)",
        targetHanzi = "凉",
        targetPinyin = "liáng",
        correctAnswer = "liang",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "凉"
    ),

    Exercise(
        id = "u94_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seiring datangnya musim gugur, udara pagi dan malam perlahan terasa sejuk.",
        targetHanzi = "随着 季节 的 变化 ， 早晚 天气 渐渐 转 凉 。",
        targetPinyin = "Suízhe jìjié de biànhuà , zǎowǎn tiānqì jiànjiàn zhuǎn liáng .",
        wordChips = listOf("随着:Suízhe", "季节:jìjié", "的:de", "变化:biànhuà", "，:,", "早晚:zǎowǎn", "天气:tiānqì", "渐渐:jiànjiàn", "转:zhuǎn", "凉:liáng", "。:."),
        correctAnswer = "随着,季节,的,变化,，,早晚,天气,渐渐,转,凉,。",
        audioToSpeak = "随着季节的变化，早晚天气渐渐转凉。"
    ),

    Exercise(
        id = "u94_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s3_p2_m10_1", "空", "kōng", "angkasa / hampa"),
            MatchPairItem("u94_s3_p2_m10_2", "凉", "liáng", "adem / sejuk"),
            MatchPairItem("u94_s3_p2_m10_3", "山谷", "shāngǔ", "lembah gunung"),
            MatchPairItem("u94_s3_p2_m10_4", "季节", "jìjié", "musim")
        )
    )
)
