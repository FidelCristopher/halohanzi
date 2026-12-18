package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage1Part1Exercises = listOf(
    Exercise(
        id = "u56_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱情",
        targetPinyin = "àiqíng",
        targetTranslation = "cinta",
        correctAnswer = "cinta",
        audioToSpeak = "爱情",
        pictureOptions = listOf(
            PictureOption("u56_s1_p1_opt1_1", "cinta", "", R.drawable.art_rel_couple, true),
            PictureOption("u56_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u56_s1_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u56_s1_p1_opt1_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u56_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kisah cinta mereka sangat mengharukan.",
        targetHanzi = "他们的 爱情 故事 非常 感人",
        targetPinyin = "Tāmende àiqíng gùshi fēicháng gǎnrén",
        wordChips = listOf("他们的:Tāmende", "爱情:àiqíng", "故事:gùshi", "非常:fēicháng", "感人:gǎnrén"),
        correctAnswer = "他们的,爱情,故事,非常,感人",
        audioToSpeak = "他们的爱情故事非常感人。"
    ),

    Exercise(
        id = "u56_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s1_p1_m3_1", "爱情", "àiqíng", "cinta"),
            MatchPairItem("u56_s1_p1_m3_2", "爱心", "àixīn", "kasih sayang"),
            MatchPairItem("u56_s1_p1_m3_3", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u56_s1_p1_m3_4", "感人", "gǎnrén", "mengharukan")
        )
    ),

    Exercise(
        id = "u56_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cinta",
        sentenceWithBlank = "爱情 (________)",
        targetHanzi = "爱情",
        targetPinyin = "àiqíng",
        correctAnswer = "aiqing",
        keyboardKeys = listOf("a", "i", "q", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "爱情"
    ),

    Exercise(
        id = "u56_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah seorang dokter yang penuh kasih sayang.",
        targetHanzi = "她 是 一位 充满 爱心 的 医生",
        targetPinyin = "Tā shì yíwèi chōngmǎn àixīn de yīshēng",
        wordChips = listOf("她:Tā", "是:shì", "一位:yíwèi", "充满:chōngmǎn", "爱心:àixīn", "的:de", "医生:yīshēng"),
        correctAnswer = "她,是,一位,充满,爱心,的,医生",
        illustrationRes = 0,
        audioToSpeak = "她是一位充满爱心的医生。"
    ),

    Exercise(
        id = "u56_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真正 的 爱情 需要 互相 信任 和 理解",
        targetPinyin = "Zhēnzhèng de àiqíng xūyào hùxiāng xìnrèn hé lǐjiě",
        targetTranslation = "Cinta sejati membutuhkan saling percaya dan pengertian.",
        correctAnswer = "Zhēnzhèng de àiqíng xūyào hùxiāng xìnrèn hé lǐjiě\n真正 的 爱情 需要 互相 信任 和 理解",
        options = listOf(
            "Zhēnzhèng de àiqíng xūyào hùxiāng xìnrèn hé lǐjiě\n真正 的 爱情 需要 互相 信任 和 理解",
            "Míngtiān de huìyì xūyào tíqián zhǔnbèi hé tǎolùn\n明天 的 会议 需要 提前 准备 和 讨论",
            "Qiūtiān de gōngyuán chōngmǎn xiānhuā lǜshù hé gēshēng\n秋天 的 公园 充满 鲜花 绿树 和 歌声"
        ),
        audioToSpeak = "真正的爱情需要互相信任和理解。"
    ),

    Exercise(
        id = "u56_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱心",
        targetPinyin = "àixīn",
        targetTranslation = "kasih sayang",
        correctAnswer = "kasih sayang",
        audioToSpeak = "爱心",
        pictureOptions = listOf(
            PictureOption("u56_s1_p1_opt7_1", "kasih sayang", "", R.drawable.art_rel_care, true),
            PictureOption("u56_s1_p1_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u56_s1_p1_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u56_s1_p1_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u56_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kasih sayang / perhatian",
        sentenceWithBlank = "爱心 (________)",
        targetHanzi = "爱心",
        targetPinyin = "àixīn",
        correctAnswer = "aixin",
        keyboardKeys = listOf("a", "i", "x", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "爱心"
    ),

    Exercise(
        id = "u56_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyumbangkan kasih sayang untuk anak-anak di desa.",
        targetHanzi = "大家 为 乡村 孩子 奉献 爱心",
        targetPinyin = "Dàjiā wèi xiāngcūn háizi fèngxiàn àixīn",
        wordChips = listOf("大家:Dàjiā", "为:wèi", "乡村:xiāngcūn", "孩子:háizi", "奉献:fèngxiàn", "爱心:àixīn"),
        correctAnswer = "大家,为,乡村,孩子,奉献,爱心",
        audioToSpeak = "大家为乡村孩子奉献爱心。"
    ),

    Exercise(
        id = "u56_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s1_p1_m10_1", "爱情", "àiqíng", "cinta"),
            MatchPairItem("u56_s1_p1_m10_2", "爱心", "àixīn", "kasih sayang"),
            MatchPairItem("u56_s1_p1_m10_3", "信任", "xìnrèn", "kepercayaan"),
            MatchPairItem("u56_s1_p1_m10_4", "理解", "lǐjiě", "pengertian")
        )
    )
)

val bab56Stage1Part2Exercises = listOf(
    Exercise(
        id = "u56_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱",
        targetPinyin = "bào",
        targetTranslation = "memeluk",
        correctAnswer = "memeluk",
        audioToSpeak = "抱",
        pictureOptions = listOf(
            PictureOption("u56_s1_p2_opt1_1", "memeluk", "", R.drawable.art_rel_care, true),
            PictureOption("u56_s1_p2_opt1_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u56_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u56_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u56_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu dengan lembut memeluk anak kecilnya.",
        targetHanzi = "妈妈 轻轻 抱 起 了 小 孩子",
        targetPinyin = "Māma qīngqīng bào qǐ le xiǎo háizi",
        wordChips = listOf("妈妈:Māma", "轻轻:qīngqīng", "抱:bào", "起:qǐ", "了:le", "小:xiǎo", "孩子:háizi"),
        correctAnswer = "妈妈,轻轻,抱,起,了,小,孩子",
        audioToSpeak = "妈妈轻轻抱起了小孩子。"
    ),

    Exercise(
        id = "u56_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s1_p2_m3_1", "抱", "bào", "memeluk / menggendong"),
            MatchPairItem("u56_s1_p2_m3_2", "父女", "fùnǚ", "ayah dan anak perempuan"),
            MatchPairItem("u56_s1_p2_m3_3", "感情", "gǎnqíng", "perasaan kasih"),
            MatchPairItem("u56_s1_p2_m3_4", "散步", "sànbù", "berjalan santai")
        )
    ),

    Exercise(
        id = "u56_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeluk / merangkul",
        sentenceWithBlank = "抱 (________)",
        targetHanzi = "抱",
        targetPinyin = "bào",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "抱"
    ),

    Exercise(
        id = "u56_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan ayah dan anak perempuan itu sangat harmonis.",
        targetHanzi = "这对 父女 的 感情 非常 深厚",
        targetPinyin = "Zhèduì fùnǚ de gǎnqíng fēicháng shēnhòu",
        wordChips = listOf("这对:Zhèduì", "父女:fùnǚ", "的:de", "感情:gǎnqíng", "非常:fēicháng", "深厚:shēnhòu"),
        correctAnswer = "这对,父女,的,感情,非常,深厚",
        illustrationRes = 0,
        audioToSpeak = "这对父女的感情非常深厚。"
    ),

    Exercise(
        id = "u56_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父女 俩 周末 常常 在 公园 散步",
        targetPinyin = "Fùnǚ liǎ zhōumò chángcháng zài gōngyuán sànbù",
        targetTranslation = "Ayah dan putrinya sering berjalan santai di taman pada akhir pekan.",
        correctAnswer = "Fùnǚ liǎ zhōumò chángcháng zài gōngyuán sànbù\n父女 俩 周末 常常 在 公园 散步",
        options = listOf(
            "Fùnǚ liǎ zhōumò chángcháng zài gōngyuán sànbù\n父女 俩 周末 常常 在 公园 散步",
            "Tóngxué men měitiān zǎoshang zài cāochǎng pǎobù\n同学 们 每天 早上 在 操场 跑步",
            "Lǎoshī men xiàwǔ yìqǐ zài bàngōngshì kāihuì\n老师 们 下午 一起 在 办公室 开会"
        ),
        audioToSpeak = "父女俩周末常常在公园散步。"
    ),

    Exercise(
        id = "u56_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父女",
        targetPinyin = "fùnǚ",
        targetTranslation = "ayah dan putri",
        correctAnswer = "ayah dan putri",
        audioToSpeak = "父女",
        pictureOptions = listOf(
            PictureOption("u56_s1_p2_opt7_1", "ayah dan putri", "", R.drawable.art_child_girl, true),
            PictureOption("u56_s1_p2_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u56_s1_p2_opt7_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u56_s1_p2_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u56_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayah dan anak perempuan",
        sentenceWithBlank = "父女 (________)",
        targetHanzi = "父女",
        targetPinyin = "fùnǚ",
        correctAnswer = "funv",
        keyboardKeys = listOf("f", "u", "n", "v", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "父女"
    ),

    Exercise(
        id = "u56_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memeluk anjing kecil dengan sangat gembira.",
        targetHanzi = "她 开心 地 抱 着 小 狗",
        targetPinyin = "Tā kāixīn de bào zhe xiǎo gǒu",
        wordChips = listOf("她:Tā", "开心:kāixīn", "地:de", "抱:bào", "着:zhe", "小:xiǎo", "狗:gǒu"),
        correctAnswer = "她,开心,地,抱,着,小,狗",
        audioToSpeak = "她开心地抱着小狗。"
    ),

    Exercise(
        id = "u56_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s1_p2_m10_1", "爱情", "àiqíng", "cinta"),
            MatchPairItem("u56_s1_p2_m10_2", "爱心", "àixīn", "kasih sayang"),
            MatchPairItem("u56_s1_p2_m10_3", "抱", "bào", "memeluk"),
            MatchPairItem("u56_s1_p2_m10_4", "父女", "fùnǚ", "ayah dan putri")
        )
    )
)
