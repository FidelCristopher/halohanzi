package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage3Part1Exercises = listOf(
    Exercise(
        id = "u58_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骄傲",
        targetPinyin = "jiāo’ào",
        targetTranslation = "bangga",
        correctAnswer = "bangga",
        audioToSpeak = "骄傲",
        pictureOptions = listOf(
            PictureOption("u58_s3_p1_opt1_1", "bangga", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u58_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u58_s3_p1_opt1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u58_s3_p1_opt1_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u58_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua merasa sangat bangga atas keberhasilanmu.",
        targetHanzi = "父母 为 你 的 成功 感到 骄傲",
        targetPinyin = "Fùmǔ wèi nǐ de chénggōng gǎndào jiāo’ào",
        wordChips = listOf("父母:Fùmǔ", "为:wèi", "你:nǐ", "的:de", "成功:chénggōng", "感到:gǎndào", "骄傲:jiāo’ào"),
        correctAnswer = "父母,为,你,的,成功,感到,骄傲",
        audioToSpeak = "父母为你的成功感到骄傲。"
    ),

    Exercise(
        id = "u58_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s3_p1_m3_1", "骄傲", "jiāo’ào", "bangga / sombong"),
            MatchPairItem("u58_s3_p1_m3_2", "今后", "jīnhòu", "mulai sekarang / kelak"),
            MatchPairItem("u58_s3_p1_m3_3", "谦虚", "qiānxū", "rendah hati"),
            MatchPairItem("u58_s3_p1_m3_4", "坚持", "jiānchí", "konsisten gigih")
        )
    ),

    Exercise(
        id = "u58_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangga / sombong",
        sentenceWithBlank = "骄傲 (________)",
        targetHanzi = "骄傲",
        targetPinyin = "jiāo’ào",
        correctAnswer = "jiaoao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "骄傲"
    ),

    Exercise(
        id = "u58_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mulai sekarang saya akan lebih giat berlatih berbicara Mandarin.",
        targetHanzi = "今后 我 会 更加 努力 练习 口语",
        targetPinyin = "Jīnhòu wǒ huì gèngjiā nǔlì liànxí kǒuyǔ",
        wordChips = listOf("今后:Jīnhòu", "我:wǒ", "会:huì", "更加:gèngjiā", "努力:nǔlì", "练习:liànxí", "口语:kǒuyǔ"),
        correctAnswer = "今后,我,会,更加,努力,练习,口语",
        illustrationRes = 0,
        audioToSpeak = "今后我会更加努力练习口语。"
    ),

    Exercise(
        id = "u58_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 保持 谦虚 千万 不要 骄傲",
        targetPinyin = "Wǒmen yào bǎochí qiānxū qiānwàn búyào jiāo’ào",
        targetTranslation = "Kita harus rendah hati dan jangan pernah menjadi sombong.",
        correctAnswer = "Wǒmen yào bǎochí qiānxū qiānwàn búyào jiāo’ào\n我们 要 保持 谦虚 千万 不要 骄傲",
        options = listOf(
            "Wǒmen yào bǎochí qiānxū qiānwàn búyào jiāo’ào\n我们 要 保持 谦虚 千万 不要 骄傲",
            "Dàjiā yào bǎohù huánjìng qiānwàn búyào làngfèi\n大家 要 保护 环境 千万 不要 浪费",
            "Háizi yào zūnshǒu guīzé qiānwàn búyào luànpǎo\n孩子 要 遵守 规则 千万 不要 乱跑"
        ),
        audioToSpeak = "我们要保持谦虚，千万不要骄傲。"
    ),

    Exercise(
        id = "u58_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今后",
        targetPinyin = "jīnhòu",
        targetTranslation = "mulai sekarang",
        correctAnswer = "mulai sekarang",
        audioToSpeak = "今后",
        pictureOptions = listOf(
            PictureOption("u58_s3_p1_opt7_1", "mulai sekarang", "", R.drawable.art_calendar_clock, true),
            PictureOption("u58_s3_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u58_s3_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u58_s3_p1_opt7_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u58_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai sekarang / ke depan",
        sentenceWithBlank = "今后 (________)",
        targetHanzi = "今后",
        targetPinyin = "jīnhòu",
        correctAnswer = "jinhou",
        keyboardKeys = listOf("j", "i", "n", "h", "o", "u", "a", "e", "b", "d", "g", "l"),
        audioToSpeak = "今后"
    ),

    Exercise(
        id = "u58_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di masa mendatang semoga kerja sama kita semakin lancar.",
        targetHanzi = "希望 今后 我们 的 合作 更加 顺利",
        targetPinyin = "Xīwàng jīnhòu wǒmen de hézuò gèngjiā shùnlì",
        wordChips = listOf("希望:Xīwàng", "今后:jīnhòu", "我们:wǒmen", "的:de", "合作:hézuò", "更加:gèngjiā", "顺利:shùnlì"),
        correctAnswer = "希望,今后,我们,的,合作,更加,顺利",
        audioToSpeak = "希望今后我们的合作更加顺利。"
    ),

    Exercise(
        id = "u58_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s3_p1_m10_1", "骄傲", "jiāo’ào", "bangga"),
            MatchPairItem("u58_s3_p1_m10_2", "今后", "jīnhòu", "ke depan kelak"),
            MatchPairItem("u58_s3_p1_m10_3", "口语", "kǒuyǔ", "bahasa lisan"),
            MatchPairItem("u58_s3_p1_m10_4", "顺利", "shùnlì", "lancar mulus")
        )
    )
)

val bab58Stage3Part2Exercises = listOf(
    Exercise(
        id = "u58_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧张",
        targetPinyin = "jǐnzhāng",
        targetTranslation = "gugup tegang",
        correctAnswer = "gugup tegang",
        audioToSpeak = "紧张",
        pictureOptions = listOf(
            PictureOption("u58_s3_p2_opt1_1", "gugup tegang", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u58_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u58_s3_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u58_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u58_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan terlalu gugup, tarik napas dalam-dalam sebelum wawancara.",
        targetHanzi = "面试 前 别 太 紧张 深呼吸 一下",
        targetPinyin = "Miànshì qián bié tài jǐnzhāng shēnhūxī yíxià",
        wordChips = listOf("面试:Miànshì", "前:qián", "别:bié", "太:tài", "紧张:jǐnzhāng", "深呼吸:shēnhūxī", "一下:yíxià"),
        correctAnswer = "面试,前,别,太,紧张,深呼吸,一下",
        audioToSpeak = "面试前别太紧张，深呼吸一下。"
    ),

    Exercise(
        id = "u58_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s3_p2_m3_1", "紧张", "jǐnzhāng", "gugup / tegang"),
            MatchPairItem("u58_s3_p2_m3_2", "冷静", "lěngjìng", "tenang / kepala dingin"),
            MatchPairItem("u58_s3_p2_m3_3", "面试", "miànshì", "wawancara"),
            MatchPairItem("u58_s3_p2_m3_4", "思考", "sīkǎo", "berpikir merenung")
        )
    ),

    Exercise(
        id = "u58_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gugup / tegang",
        sentenceWithBlank = "紧张 (________)",
        targetHanzi = "紧张",
        targetPinyin = "jǐnzhāng",
        correctAnswer = "jinzhang",
        keyboardKeys = listOf("j", "i", "n", "z", "h", "a", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "紧张"
    ),

    Exercise(
        id = "u58_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi masalah mendadak kita harus tetap berkepala dingin.",
        targetHanzi = "遇到 紧急 情况 必须 保持 冷静",
        targetPinyin = "Yùdào jǐnjí qíngkuàng bìxū bǎochí lěngjìng",
        wordChips = listOf("遇到:Yùdào", "紧急:jǐnjí", "情况:qíngkuàng", "必须:bìxū", "保持:bǎochí", "冷静:lěngjìng"),
        correctAnswer = "遇到,紧急,情况,必须,保持,冷静",
        illustrationRes = 0,
        audioToSpeak = "遇到紧急情况必须保持冷静。"
    ),

    Exercise(
        id = "u58_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "先 冷静 下来 慢慢 想 一定 有 办法",
        targetPinyin = "Xiān lěngjìng xiàlái mànmàn xiǎng yídìng yǒu bànfǎ",
        targetTranslation = "Tenang dulu dan pikirkan pelan-pelan, pasti ada jalan keluar.",
        correctAnswer = "Xiān lěngjìng xiàlái mànmàn xiǎng yídìng yǒu bànfǎ\n先 冷静 下来 慢慢 想 一定 有 办法",
        options = listOf(
            "Xiān lěngjìng xiàlái mànmàn xiǎng yídìng yǒu bànfǎ\n先 冷静 下来 慢慢 想 一定 有 办法",
            "Xiān xiūxi yíxià hēkǒu chá míngtiān zài chūfā\n先 休息 一下 喝口 茶 明天 再 出发",
            "Xiān fùxí kèwén jìhǎo cí hòutiān qù kǎoshì\n先 复习 课文 记好 词 后天 去 考试"
        ),
        audioToSpeak = "先冷静下来慢慢想，一定有办法。"
    ),

    Exercise(
        id = "u58_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冷静",
        targetPinyin = "lěngjìng",
        targetTranslation = "tenang dingin",
        correctAnswer = "tenang dingin",
        audioToSpeak = "冷静",
        pictureOptions = listOf(
            PictureOption("u58_s3_p2_opt7_1", "tenang dingin", "", R.drawable.art_person_guru, true),
            PictureOption("u58_s3_p2_opt7_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u58_s3_p2_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u58_s3_p2_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u58_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / berkepala dingin",
        sentenceWithBlank = "冷静 (________)",
        targetHanzi = "冷静",
        targetPinyin = "lěngjìng",
        correctAnswer = "lengjing",
        keyboardKeys = listOf("l", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "冷静"
    ),

    Exercise(
        id = "u58_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana babak final hari ini terasa sangat menegangkan.",
        targetHanzi = "今天 的 决赛 气氛 非常 紧张",
        targetPinyin = "Jīntiān de juésài qìfēn fēicháng jǐnzhāng",
        wordChips = listOf("今天:Jīntiān", "的:de", "决赛:juésài", "气氛:qìfēn", "非常:fēicháng", "紧张:jǐnzhāng"),
        correctAnswer = "今天,的,决赛,气氛,非常,紧张",
        audioToSpeak = "今天的决赛气氛非常紧张。"
    ),

    Exercise(
        id = "u58_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s3_p2_m10_1", "骄傲", "jiāo’ào", "bangga"),
            MatchPairItem("u58_s3_p2_m10_2", "今后", "jīnhòu", "ke depan"),
            MatchPairItem("u58_s3_p2_m10_3", "紧张", "jǐnzhāng", "gugup tegang"),
            MatchPairItem("u58_s3_p2_m10_4", "冷静", "lěngjìng", "tenang")
        )
    )
)
