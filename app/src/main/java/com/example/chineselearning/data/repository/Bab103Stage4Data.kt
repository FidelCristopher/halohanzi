package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage4Part1Exercises = listOf(
    Exercise(
        id = "u103_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽管",
        targetPinyin = "jǐnguǎn",
        targetTranslation = "meskipun / jangan ragu",
        correctAnswer = "meskipun / jangan ragu",
        audioToSpeak = "尽管",
        pictureOptions = listOf(
            PictureOption("u103_s4_p1_opt1_1", "meskipun / jangan ragu", "", R.drawable.art_rel_care, true),
            PictureOption("u103_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u103_s4_p1_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u103_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u103_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun waktu persiapan sangat singkat, seluruh panitia tetap menyelenggarakan acara dengan sukses.",
        targetHanzi = "尽管 筹备 时间 紧迫 ， 大家 还是 圆满 完成 了 任务 。",
        targetPinyin = "Jǐnguǎn chóubèi shíjiān jǐnpò , dàjiā háishì yuánmǎn wánchéng le rènwu .",
        wordChips = listOf("尽管:Jǐnguǎn", "筹备:chóubèi", "时间:shíjiān", "紧迫:jǐnpò", "，:,", "大家:dàjiā", "还是:háishì", "圆满:yuánmǎn", "完成:wánchéng", "了:le", "任务:rènwu", "。:."),
        correctAnswer = "尽管,筹备,时间,紧迫,，,大家,还是,圆满,完成,了,任务,。",
        audioToSpeak = "尽管筹备时间紧迫，大家还是圆满完成了任务。"
    ),

    Exercise(
        id = "u103_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s4_p1_m3_1", "尽管", "jǐnguǎn", "walaupun / jangan ragu"),
            MatchPairItem("u103_s4_p1_m3_2", "另外", "lìngwài", "selain itu / yang lain"),
            MatchPairItem("u103_s4_p1_m3_3", "紧迫", "jǐnpò", "mendesak / sempit"),
            MatchPairItem("u103_s4_p1_m3_4", "圆满", "yuánmǎn", "sempurna / sukses")
        )
    ),

    Exercise(
        id = "u103_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meskipun / jangan ragu",
        sentenceWithBlank = "尽管 (________)",
        targetHanzi = "尽管",
        targetPinyin = "jǐnguǎn",
        correctAnswer = "jinguan",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "b", "d", "h", "s"),
        audioToSpeak = "尽管"
    ),

    Exercise(
        id = "u103_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain itu, jangan lupa menyertakan daftar pustaka pada bagian akhir makalah penelitian.",
        targetHanzi = "另外 ， 请 在 论文 结尾 补充 完整 的 参考 资料 。",
        targetPinyin = "Lìngwài , qǐng zài lùnwén jiéwěi bǔchōng wánzhěng de cānkǎo zīliào .",
        wordChips = listOf("另外:Lìngwài", "，:,", "请:qǐng", "在:zài", "论文:lùnwén", "结尾:jiéwěi", "补充:bǔchōng", "完整:wánzhěng", "的:de", "参考:cānkǎo", "资料:zīliào", "。:."),
        correctAnswer = "另外,，,请,在,论文,结尾,补充,完整,的,参考,资料,。",
        illustrationRes = 0,
        audioToSpeak = "另外，请在论文结尾补充完整的参考资料。"
    ),

    Exercise(
        id = "u103_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 你 对 规则 有 疑问 ， 请 尽管 向 我 提问 。",
        targetPinyin = "Rúguǒ nǐ duì guīzé yǒu yíwèn , qǐng jǐnguǎn xiàng wǒ tíwèn .",
        targetTranslation = "Jika kamu punya pertanyaan tentang aturan, silakan jangan ragu bertanya kepada saya.",
        correctAnswer = "Rúguǒ nǐ duì guīzé yǒu yíwèn , qǐng jǐnguǎn xiàng wǒ tíwèn .\n如果 你 对 规则 有 疑问 ， 请 尽管 向 我 提问 。",
        options = listOf(
            "Rúguǒ nǐ duì guīzé yǒu yíwèn , qǐng jǐnguǎn xiàng wǒ tíwèn .\n如果 你 对 规则 有 疑问 ， 请 尽管 向 我 提问 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "如果你对规则有疑问，请尽管向我提问。"
    ),

    Exercise(
        id = "u103_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "另外",
        targetPinyin = "lìngwài",
        targetTranslation = "selain itu / yang lain",
        correctAnswer = "selain itu / yang lain",
        audioToSpeak = "另外",
        pictureOptions = listOf(
            PictureOption("u103_s4_p1_opt7_1", "selain itu / yang lain", "", R.drawable.art_edu_notebook, true),
            PictureOption("u103_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u103_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u103_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain itu / yang lain",
        sentenceWithBlank = "另外 (________)",
        targetHanzi = "另外",
        targetPinyin = "lìngwài",
        correctAnswer = "lingwai",
        keyboardKeys = listOf("l", "i", "n", "g", "w", "a", "e", "o", "u", "b", "d", "s"),
        audioToSpeak = "另外"
    ),

    Exercise(
        id = "u103_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain dua alasan utama ini, faktor iklim juga memengaruhi hasil panen tahun ini.",
        targetHanzi = "除了 这 两 点 ， 另外 一 个 关键 因素 是 气候 。",
        targetPinyin = "Chúle zhè liǎng diǎn , lìngwài yí ge guānjiàn yīnsù shì qìhòu .",
        wordChips = listOf("除了:Chúle", "这:zhè", "两:liǎng", "点:diǎn", "，:,", "另外:lìngwài", "一:yí", "个:ge", "关键:guānjiàn", "因素:yīnsù", "是:shì", "气候:qìhòu", "。:."),
        correctAnswer = "除了,这,两,点,，,另外,一,个,关键,因素,是,气候,。",
        audioToSpeak = "除了这两点，另外一个关键因素是气候。"
    ),

    Exercise(
        id = "u103_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s4_p1_m10_1", "尽管", "jǐnguǎn", "kendatipun"),
            MatchPairItem("u103_s4_p1_m10_2", "另外", "lìngwài", "di samping itu"),
            MatchPairItem("u103_s4_p1_m10_3", "疑问", "yíwèn", "pertanyaan / ragu"),
            MatchPairItem("u103_s4_p1_m10_4", "参考", "cānkǎo", "referensi")
        )
    )
)

val bab103Stage4Part2Exercises = listOf(
    Exercise(
        id = "u103_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "却",
        targetPinyin = "què",
        targetTranslation = "namun / padahal",
        correctAnswer = "namun / padahal",
        audioToSpeak = "却",
        pictureOptions = listOf(
            PictureOption("u103_s4_p2_opt1_1", "namun / padahal", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u103_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u103_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal matematika ini tampak sederhana, namun sebenarnya membutuhkan analisis logika yang teliti.",
        targetHanzi = "这 道 题 看似 简单 ， 实际上 却 很 考验 逻辑 。",
        targetPinyin = "Zhè dào tí kànsì jiǎndān , shíjìshàng què hěn kǎoyàn luójí .",
        wordChips = listOf("这:Zhè", "道:dào", "题:tí", "看似:kànsì", "简单:jiǎndān", "，:,", "实际上:shíjìshàng", "却:què", "很:hěn", "考验:kǎoyàn", "逻辑:luójí", "。:."),
        correctAnswer = "这,道,题,看似,简单,，,实际上,却,很,考验,逻辑,。",
        audioToSpeak = "这道题看似简单，实际上却很考验逻辑。"
    ),

    Exercise(
        id = "u103_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s4_p2_m3_1", "却", "què", "namun / padahal"),
            MatchPairItem("u103_s4_p2_m3_2", "然而", "rán'ér", "akan tetapi"),
            MatchPairItem("u103_s4_p2_m3_3", "考验", "kǎoyàn", "menguji"),
            MatchPairItem("u103_s4_p2_m3_4", "预期", "yùqī", "ekspektasi / perkiraan")
        )
    ),

    Exercise(
        id = "u103_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "namun / padahal",
        sentenceWithBlank = "却 (________)",
        targetHanzi = "却",
        targetPinyin = "què",
        correctAnswer = "que",
        keyboardKeys = listOf("q", "u", "e", "a", "i", "o", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "却"
    ),

    Exercise(
        id = "u103_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana awal tampak sempurna, namun pada praktiknya muncul beberapa kendala tak terduga.",
        targetHanzi = "原 计划 看似 完美 ， 然而 实施 中 遇到 了 新 问题 。",
        targetPinyin = "Yuán jìhuà kànsì wánměi , rán'ér shíshī zhōng yùdào le xīn wèntí .",
        wordChips = listOf("原:Yuán", "计划:jìhuà", "看似:kànsì", "完美:wánměi", "，:,", "然而:rán'ér", "实施:shíshī", "中:zhōng", "遇到:yùdào", "了:le", "新:xīn", "问题:wèntí", "。:."),
        correctAnswer = "原,计划,看似,完美,，,然而,实施,中,遇到,了,新,问题,。",
        illustrationRes = 0,
        audioToSpeak = "原计划看似完美，然而实施中遇到了新问题。"
    ),

    Exercise(
        id = "u103_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 年纪 虽然 不大 ， 思考 问题 却 非常 成熟 。",
        targetPinyin = "Tā niánjì suīrán búdà , sīkǎo wèntí què fēicháng chéngshú .",
        targetTranslation = "Meskipun usianya masih muda, cara berpikirnya dalam menyikapi masalah sangat matang.",
        correctAnswer = "Tā niánjì suīrán búdà , sīkǎo wèntí què fēicháng chéngshú .\n他 年纪 虽然 不大 ， 思考 问题 却 非常 成熟 。",
        options = listOf(
            "Tā niánjì suīrán búdà , sīkǎo wèntí què fēicháng chéngshú .\n他 年纪 虽然 不大 ， 思考 问题 却 非常 成熟 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "他年纪虽然不大，思考问题却非常成熟。"
    ),

    Exercise(
        id = "u103_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "然而",
        targetPinyin = "rán'ér",
        targetTranslation = "namun / akan tetapi",
        correctAnswer = "namun / akan tetapi",
        audioToSpeak = "然而",
        pictureOptions = listOf(
            PictureOption("u103_s4_p2_opt7_1", "namun / akan tetapi", "", R.drawable.art_log_question, true),
            PictureOption("u103_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u103_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u103_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u103_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "namun / akan tetapi",
        sentenceWithBlank = "然而 (________)",
        targetHanzi = "然而",
        targetPinyin = "rán'ér",
        correctAnswer = "raner",
        keyboardKeys = listOf("r", "a", "n", "e", "i", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "然而"
    ),

    Exercise(
        id = "u103_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi membawa kemudahan besar, namun kita juga harus menjaga keseimbangan hidup nyata.",
        targetHanzi = "科技 带来 了 便利 ， 然而 也 要 注意 平衡 生活 。",
        targetPinyin = "Kējì dàilái le biànlì , rán'ér yě yào zhùyì pínghéng shēnghuó .",
        wordChips = listOf("科技:Kējì", "带来:dàilái", "了:le", "便利:biànlì", "，:,", "然而:rán'ér", "也:yě", "要:yào", "注意:zhùyì", "平衡:pínghéng", "生活:shēnghuó", "。:."),
        correctAnswer = "科技,带来,了,便利,，,然而,也,要,注意,平衡,生活,。",
        audioToSpeak = "科技带来了便利，然而也要注意平衡生活。"
    ),

    Exercise(
        id = "u103_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s4_p2_m10_1", "却", "què", "malah / namun"),
            MatchPairItem("u103_s4_p2_m10_2", "然而", "rán'ér", "meski demikian"),
            MatchPairItem("u103_s4_p2_m10_3", "成熟", "chéngshú", "dewasa / matang"),
            MatchPairItem("u103_s4_p2_m10_4", "完美", "wánměi", "sempurna")
        )
    )
)
