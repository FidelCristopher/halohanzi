package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab49Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (风 -> angin)
    Exercise(
        id = "u49_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风",
        targetPinyin = "fēng",
        targetTranslation = "angin",
        correctAnswer = "angin",
        audioToSpeak = "风",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_opt1", "angin", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u49_s1_p1_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u49_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di pantai bertiup sepoi angin nyaman.)
    Exercise(
        id = "u49_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari arah laut bertiup hembusan angin sepoi yang nyaman.",
        targetHanzi = "海边 吹 来 一 阵阵 舒适 微风 。",
        targetPinyin = "Hǎibiān chuī lái yí zhènzhèn shūshì wēifēng .",
        wordChips = listOf("海边:Hǎibiān", "吹:chuī", "来:lái", "一:yí", "阵阵:zhènzhèn", "舒适:shūshì", "微风:wēifēng", "。:."),
        correctAnswer = "海边,吹,来,一,阵阵,舒适,微风,。",
        audioToSpeak = "夏日傍晚海面上吹来了一阵阵舒适宜人的微风。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Angin & Bertiup)
    Exercise(
        id = "u49_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p1_m1", "风", "fēng", "angin"),
            MatchPairItem("u49_s1_p1_m2", "刮", "guā", "bertiup kencang"),
            MatchPairItem("u49_s1_p1_m3", "微风", "wēifēng", "angin sepoi"),
            MatchPairItem("u49_s1_p1_m4", "寒冷", "hánlěng", "dingin membeku")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (angin -> fēng)
    Exercise(
        id = "u49_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angin",
        sentenceWithBlank = "风 (________)",
        targetHanzi = "风",
        targetPinyin = "fēng",
        correctAnswer = "feng",
        keyboardKeys = listOf("f", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "风"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini di luar sedang bertiup angin utara menusuk.",
        targetHanzi = "今天 外面 正 刮 着 刺骨 北风 。",
        targetPinyin = "Jīntiān wàimiàn zhèng guā zhe cìgǔ běifēng .",
        wordChips = listOf("今天:Jīntiān", "外面:wàimiàn", "正:zhèng", "刮:guā", "着:zhe", "刺骨:cìgǔ", "北风:běifēng", "。:."),
        correctAnswer = "今天,外面,正,刮,着,刺骨,北风,。",
        illustrationRes = 0,
        audioToSpeak = "今天气象台发布了寒潮预警，外面正刮着刺骨的北风。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天空中 突然 刮 起 了 阵阵 大风 。",
        targetPinyin = "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .",
        targetTranslation = "Di langit tiba-tiba bertiup kencang hembusan angin besar.",
        correctAnswer = "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .\n天空中 突然 刮 起 了 阵阵 大风 。",
        options = listOf(
            "Tiānkōngzhōng tūrán guā qǐ le zhènzhèn dàfēng .\n天空中 突然 刮 起 了 阵阵 大风 。",
            "Yuànzilǐ qiāoqiāo luòxià le xǔduō luòyè .\n院子里 悄悄 落下 了 许多 落叶 。",
            "Húmiànshang yǐnyuē fànqǐ le céngcéng liányī .\n湖面上 隐约 泛起 了 层层 涟漪 。"
        ),
        audioToSpeak = "天空中突然刮起了阵阵大风。"
    ),

    // 7. Soal 7: Pilihan Gambar (刮 -> bertiup kencang)
    Exercise(
        id = "u49_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刮",
        targetPinyin = "guā",
        targetTranslation = "bertiup",
        correctAnswer = "bertiup",
        audioToSpeak = "刮",
        pictureOptions = listOf(
            PictureOption("u49_s1_p1_opt7_1", "bertiup", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s1_p1_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u49_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bertiup -> guā)
    Exercise(
        id = "u49_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertiup kencang",
        sentenceWithBlank = "刮 (________)",
        targetHanzi = "刮",
        targetPinyin = "guā",
        correctAnswer = "gua",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "刮"
    ),

    // 9. Soal 9: Susun Kalimat (Angin gugur bertiup pohon bergoyang pelan.)
    Exercise(
        id = "u49_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin musim gugur berhembus, pepohonan bergoyang pelan.",
        targetHanzi = "秋风 吹 拂 ， 树木 轻轻 摇晃 。",
        targetPinyin = "Qiūfēng chuī fú , shùmù qīngqīng yáohuàng .",
        wordChips = listOf("秋风:Qiūfēng", "吹:chuī", "拂:fú", "，:,", "树木:shùmù", "轻轻:qīngqīng", "摇晃:yáohuàng", "。:."),
        correctAnswer = "秋风,吹,拂,，,树木,轻轻,摇晃,。",
        audioToSpeak = "秋风吹拂，树木轻轻摇晃。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Angin & Tiupan)
    Exercise(
        id = "u49_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p1_m10_1", "风", "fēng", "angin"),
            MatchPairItem("u49_s1_p1_m10_2", "刮", "guā", "bertiup"),
            MatchPairItem("u49_s1_p1_m3", "大风", "dàfēng", "angin kencang"),
            MatchPairItem("u49_s1_p1_m4", "摇晃", "yáohuàng", "bergoyang")
        )
    )
)

val bab49Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (凉快 -> sejuk menyegarkan)
    Exercise(
        id = "u49_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        targetTranslation = "sejuk",
        correctAnswer = "sejuk",
        audioToSpeak = "凉快",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_opt1", "sejuk", "", R.drawable.ic_weather_cold, true),
            PictureOption("u49_s1_p2_opt2", "panas", "", R.drawable.ic_weather_hot, false),
            PictureOption("u49_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sehabis hujan cuaca jadi sejuk.)
    Exercise(
        id = "u49_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sehabis hujan cuaca menjadi amat sangat sejuk menyegarkan.",
        targetHanzi = "下雨 之后 天气 变得 非常 凉快 。",
        targetPinyin = "Xiàyǔ zhīhòu tiānqì biànde fēicháng liángkuai .",
        wordChips = listOf("下雨:Xiàyǔ", "之后:zhīhòu", "天气:tiānqì", "变得:biànde", "非常:fēicháng", "凉快:liángkuai", "。:."),
        correctAnswer = "下雨,之后,天气,变得,非常,凉快,。",
        audioToSpeak = "暴雨过后，原本炎热闷塞的天气立刻变得凉快起来。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sejuk & Musim Semi)
    Exercise(
        id = "u49_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p2_m1", "凉快", "liángkuai", "sejuk / adem"),
            MatchPairItem("u49_s1_p2_m2", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u49_s1_p2_m3", "万物", "wànwù", "makhluk alam"),
            MatchPairItem("u49_s1_p2_m4", "复苏", "fùsū", "bangkit pulih")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sejuk -> liángkuai)
    Exercise(
        id = "u49_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejuk / adem",
        sentenceWithBlank = "凉快 (________)",
        targetHanzi = "凉快",
        targetPinyin = "liángkuai",
        correctAnswer = "liangkuai",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "k", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "凉快"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi adalah musim indah alam kembali bersemi.",
        targetHanzi = "春天 是 万物 复苏 的 美丽 季节 。",
        targetPinyin = "Chūntiān shì wànwù fùsū de měilì jìjié .",
        wordChips = listOf("春天:Chūntiān", "是:shì", "万物:wànwù", "复苏:fùsū", "的:de", "美丽:měilì", "季节:jìjié", "。:."),
        correctAnswer = "春天,是,万物,复苏,的,美丽,季节,。",
        illustrationRes = 0,
        audioToSpeak = "春天是大自然万物复苏、生机盎然的最美好季节。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大树 底下 的 空气 十分 凉快 舒适 。",
        targetPinyin = "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .",
        targetTranslation = "Udara di bawah pohon besar amat sejuk nyaman.",
        correctAnswer = "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .\n大树 底下 的 空气 十分 凉快 舒适 。",
        options = listOf(
            "Dàshù dǐxià de kōngqì shífēn liángkuai shūshì .\n大树 底下 的 空气 十分 凉快 舒适 。",
            "Zhúlín shēnchù de huánjìng géwài qīngyōu yírén .\n竹林 深处 的 环境 格外 清幽 怡人 。",
            "Quánshuǐ pángbiān de qìhòu jíqí shīrùn qièyì .\n泉水 旁边 的 气候 极其 湿润 惬意 。"
        ),
        audioToSpeak = "大树底下的空气十分凉快舒适。"
    ),

    // 7. Soal 7: Pilihan Gambar (春天 -> musim semi)
    Exercise(
        id = "u49_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        targetTranslation = "musim semi",
        correctAnswer = "musim semi",
        audioToSpeak = "春天",
        pictureOptions = listOf(
            PictureOption("u49_s1_p2_opt7_1", "musim semi", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u49_s1_p2_opt7_2", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u49_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (musim semi -> chūntiān)
    Exercise(
        id = "u49_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim semi",
        sentenceWithBlank = "春天 (________)",
        targetHanzi = "春天",
        targetPinyin = "chūntiān",
        correctAnswer = "chuntian",
        keyboardKeys = listOf("c", "h", "u", "n", "t", "i", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "春天"
    ),

    // 9. Soal 9: Susun Kalimat (Musim semi tiba orang pergi tamasya ke taman.)
    Exercise(
        id = "u49_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi tiba, orang-orang pergi ke taman bertamasya.",
        targetHanzi = "春天 到来 ， 人们 去 公园 踏青 。",
        targetPinyin = "Chūntiān dàolái , rénmen qù gōngyuán tàqīng .",
        wordChips = listOf("春天:Chūntiān", "到来:dàolái", "，:,", "人们:rénmen", "去:qù", "公园:gōngyuán", "踏青:tàqīng", "。:."),
        correctAnswer = "春天,到来,，,人们,去,公园,踏青,。",
        audioToSpeak = "春天到来，人们去公园踏青。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sejuk & Musim Semi)
    Exercise(
        id = "u49_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s1_p2_m10_1", "凉快", "liángkuai", "sejuk"),
            MatchPairItem("u49_s1_p2_m10_2", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u49_s1_p2_m3", "踏青", "tàqīng", "tamasya semi"),
            MatchPairItem("u49_s1_p2_m4", "空气", "kōngqì", "udara segar")
        )
    )
)
