package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage5Part1Exercises = listOf(
    Exercise(
        id = "u104_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "也许",
        targetPinyin = "yěxǔ",
        targetTranslation = "mungkin / barangkali",
        correctAnswer = "mungkin / barangkali",
        audioToSpeak = "也许",
        pictureOptions = listOf(
            PictureOption("u104_s5_p1_opt1_1", "mungkin / barangkali", "", R.drawable.art_log_question, true),
            PictureOption("u104_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u104_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u104_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u104_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengubah sudut pandang berpikir barangkali akan membawamu menemukan solusi yang lebih sederhana.",
        targetHanzi = "换 个 角度 思考 ， 也许 会 找到 更 简单 的 办法 。",
        targetPinyin = "Huàn ge jiǎodù sīkǎo , yěxǔ huì zhǎodào gèng jiǎndān de bànfǎ .",
        wordChips = listOf("换:Huàn", "个:ge", "角度:jiǎodù", "思考:sīkǎo", "，:,", "也许:yěxǔ", "会:huì", "找到:zhǎodào", "更:gèng", "简单:jiǎndān", "的:de", "办法:bànfǎ", "。:."),
        correctAnswer = "换,个,角度,思考,，,也许,会,找到,更,简单,的,办法,。",
        audioToSpeak = "换个角度思考，也许会找到更简单的办法。"
    ),

    Exercise(
        id = "u104_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s5_p1_m3_1", "也许", "yěxǔ", "barangkali / mungkin"),
            MatchPairItem("u104_s5_p1_m3_2", "尤其", "yóuqí", "khususnya / terutama"),
            MatchPairItem("u104_s5_p1_m3_3", "思考", "sīkǎo", "berpikir mendalam"),
            MatchPairItem("u104_s5_p1_m3_4", "语境", "yǔjìng", "konteks kalimat")
        )
    ),

    Exercise(
        id = "u104_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mungkin / barangkali",
        sentenceWithBlank = "也许 (________)",
        targetHanzi = "也许",
        targetPinyin = "yěxǔ",
        correctAnswer = "yexu",
        keyboardKeys = listOf("y", "e", "x", "u", "a", "i", "o", "n", "g", "b", "d", "s"),
        audioToSpeak = "也许"
    ),

    Exercise(
        id = "u104_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh bab HSK 4 sangat bermanfaat, khususnya bagian pemahaman nuansa percakapan penutur asli.",
        targetHanzi = "每 个 单元 都 很 实用 ， 尤其 是 语气 表达 部分 。",
        targetPinyin = "Měi ge dānyuán dōu hěn shíyòng , yóuqí shì yǔqì biǎodá bùfen .",
        wordChips = listOf("每:Měi", "个:ge", "单元:dānyuán", "都:dōu", "很:hěn", "实用:shíyòng", "，:,", "尤其:yóuqí", "是:shì", "语气:yǔqì", "表达:biǎodá", "部分:bùfen", "。:."),
        correctAnswer = "每,个,单元,都,很,实用,，,尤其,是,语气,表达,部分,。",
        illustrationRes = 0,
        audioToSpeak = "每个单元都很实用，尤其是语气表达部分。"
    ),

    Exercise(
        id = "u104_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 平时 很 准时 ， 今天 迟到 也许 是 路上 堵车 了 。",
        targetPinyin = "Tā píngshí hěn zhǔnshí , jīntiān chídào yěxǔ shì lùshàng dǔchē le .",
        targetTranslation = "Dia biasanya sangat tepat waktu, hari ini terlambat barangkali karena macet di jalan.",
        correctAnswer = "Tā píngshí hěn zhǔnshí , jīntiān chídào yěxǔ shì lùshàng dǔchē le .\n他 平时 很 准时 ， 今天 迟到 也许 是 路上 堵车 了 。",
        options = listOf(
            "Tā píngshí hěn zhǔnshí , jīntiān chídào yěxǔ shì lùshàng dǔchē le .\n他 平时 很 准时 ， 今天 迟到 也许 是 路上 堵车 了 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "他平时很准时，今天迟到也许是路上堵车了。"
    ),

    Exercise(
        id = "u104_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尤其",
        targetPinyin = "yóuqí",
        targetTranslation = "khususnya / terutama",
        correctAnswer = "khususnya / terutama",
        audioToSpeak = "尤其",
        pictureOptions = listOf(
            PictureOption("u104_s5_p1_opt7_1", "khususnya / terutama", "", R.drawable.art_eval_trophy, true),
            PictureOption("u104_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u104_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u104_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u104_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khususnya / terutama",
        sentenceWithBlank = "尤其 (________)",
        targetHanzi = "尤其",
        targetPinyin = "yóuqí",
        correctAnswer = "youqi",
        keyboardKeys = listOf("y", "o", "u", "q", "i", "a", "e", "n", "g", "b", "d", "s"),
        audioToSpeak = "尤其"
    ),

    Exercise(
        id = "u104_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berbicara dalam forum resmi, kita khususnya harus memperhatikan ketepatan pemilihan kata.",
        targetHanzi = "正式 发言 时 ， 尤其 要 注意 措辞 准确 得体 。",
        targetPinyin = "Zhèngshì fāyán shí , yóuqí yào zhùyì cuòcí zhǔnquè détǐ .",
        wordChips = listOf("正式:Zhèngshì", "发言:fāyán", "时:shí", "，:,", "尤其:yóuqí", "要:yào", "注意:zhùyì", "措辞:cuòcí", "准确:zhǔnquè", "得体:détǐ", "。:."),
        correctAnswer = "正式,发言,时,，,尤其,要,注意,措辞,准确,得体,。",
        audioToSpeak = "正式发言时，尤其要注意措辞准确得体。"
    ),

    Exercise(
        id = "u104_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s5_p1_m10_1", "也许", "yěxǔ", "boleh jadi"),
            MatchPairItem("u104_s5_p1_m10_2", "尤其", "yóuqí", "teristimewa"),
            MatchPairItem("u104_s5_p1_m10_3", "发言", "fāyán", "berpidato / berbicara"),
            MatchPairItem("u104_s5_p1_m10_4", "得体", "détǐ", "sopan dan pantas")
        )
    )
)

val bab104Stage5Part2Exercises = listOf(
    Exercise(
        id = "u104_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "真正",
        targetPinyin = "zhēnzhèng",
        targetTranslation = "sejati / sungguh-sungguh",
        correctAnswer = "sejati / sungguh-sungguh",
        audioToSpeak = "真正",
        pictureOptions = listOf(
            PictureOption("u104_s5_p2_opt1_1", "sejati / sungguh-sungguh", "", R.drawable.art_rel_care, true),
            PictureOption("u104_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u104_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u104_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u104_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hanya dengan mempraktikkannya dalam percakapan nyata, kita sungguh-sungguh menguasai bahasa.",
        targetHanzi = "只有 在 交流 中 运用 ， 才 算 真正 掌握 了 语言 。",
        targetPinyin = "Zhǐyǒu zài jiāoliú zhōng yùnyòng , cái suàn zhēnzhèng zhǎngwò le yǔyán .",
        wordChips = listOf("只有:Zhǐyǒu", "在:zài", "交流:jiāoliú", "中:zhōng", "运用:yùnyòng", "，:,", "才:cái", "算:suàn", "真正:zhēnzhèng", "掌握:zhǎngwò", "了:le", "语言:yǔyán", "。:."),
        correctAnswer = "只有,在,交流,中,运用,，,才,算,真正,掌握,了,语言,。",
        audioToSpeak = "只有在交流中运用，才算真正掌握了语言。"
    ),

    Exercise(
        id = "u104_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s5_p2_m3_1", "真正", "zhēnzhèng", "sejati / sungguh"),
            MatchPairItem("u104_s5_p2_m3_2", "自然", "zìrán", "alami / tentu saja"),
            MatchPairItem("u104_s5_p2_m3_3", "运用", "yùnyòng", "menerapkan"),
            MatchPairItem("u104_s5_p2_m3_4", "流利", "liúlì", "fasih / lancar")
        )
    ),

    Exercise(
        id = "u104_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejati / sungguh-sungguh",
        sentenceWithBlank = "真正 (________)",
        targetHanzi = "真正",
        targetPinyin = "zhēnzhèng",
        correctAnswer = "zhenzheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "s"),
        audioToSpeak = "真正"
    ),

    Exercise(
        id = "u104_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama kamu tekun berlatih setiap hari, kemampuan bicaramu tentu saja akan semakin fasih.",
        targetHanzi = "只要 每天 坚持 练习 ， 口语 自然 会 越来越 流利 。",
        targetPinyin = "Zhǐyào měitiān jiānchí liànxí , kǒuyǔ zìrán huì yuèláiyuè liúlì .",
        wordChips = listOf("只要:Zhǐyào", "每天:měitiān", "坚持:jiānchí", "练习:liànxí", "，:,", "口语:kǒuyǔ", "自然:zìrán", "会:huì", "越来越:yuèláiyuè", "流利:liúlì", "。:."),
        correctAnswer = "只要,每天,坚持,练习,，,口语,自然,会,越来越,流利,。",
        illustrationRes = 0,
        audioToSpeak = "只要每天坚持练习，口语自然会越来越流利。"
    ),

    Exercise(
        id = "u104_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真正 的 朋友 总是 在 你 最 需要 时 伸出 援手 。",
        targetPinyin = "Zhēnzhèng de péngyou zǒngshì zài nǐ zuì xūyào shí shēnchū yuánshǒu .",
        targetTranslation = "Sahabat sejati selalu mengulurkan tangan pada saat kamu paling membutuhkan.",
        correctAnswer = "Zhēnzhèng de péngyou zǒngshì zài nǐ zuì xūyào shí shēnchū yuánshǒu .\n真正 的 朋友 总是 在 你 最 需要 时 伸出 援手 。",
        options = listOf(
            "Zhēnzhèng de péngyou zǒngshì zài nǐ zuì xūyào shí shēnchū yuánshǒu .\n真正 的 朋友 总是 在 你 最 需要 时 伸出 援手 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "真正的朋友总是在你最需要时伸出援手。"
    ),

    Exercise(
        id = "u104_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自然",
        targetPinyin = "zìrán",
        targetTranslation = "alami / tentu saja",
        correctAnswer = "alami / tentu saja",
        audioToSpeak = "自然",
        pictureOptions = listOf(
            PictureOption("u104_s5_p2_opt7_1", "alami / tentu saja", "", R.drawable.art_nature_flower, true),
            PictureOption("u104_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u104_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u104_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u104_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alami / tentu saja",
        sentenceWithBlank = "自然 (________)",
        targetHanzi = "自然",
        targetPinyin = "zìrán",
        correctAnswer = "ziran",
        keyboardKeys = listOf("z", "i", "r", "a", "n", "e", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "自然"
    ),

    Exercise(
        id = "u104_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara bicaranya santai dan sangat alami sehingga seluruh hadirin merasa nyaman mendengarkan.",
        targetHanzi = "他 演讲 时 语气 十分 自然 ， 听众 觉得 很 亲切 。",
        targetPinyin = "Tā yǎnjiǎng shí yǔqì shífēn zìrán , tīngzhòng juéde hěn qīnqiè .",
        wordChips = listOf("他:Tā", "演讲:yǎnjiǎng", "时:shí", "语气:yǔqì", "十分:shífēn", "自然:zìrán", "，:,", "听众:tīngzhòng", "觉得:juéde", "很:hěn", "亲切:qīnqiè", "。:."),
        correctAnswer = "他,演讲,时,语气,十分,自然,，,听众,觉得,很,亲切,。",
        audioToSpeak = "他演讲时语气十分自然，听众觉得很亲切。"
    ),

    Exercise(
        id = "u104_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s5_p2_m10_1", "真正", "zhēnzhèng", "asli / hakiki"),
            MatchPairItem("u104_s5_p2_m10_2", "自然", "zìrán", "wajar / lumrah"),
            MatchPairItem("u104_s5_p2_m10_3", "亲切", "qīnqiè", "ramah / hangat"),
            MatchPairItem("u104_s5_p2_m10_4", "口语", "kǒuyǔ", "bahasa lisan")
        )
    )
)
