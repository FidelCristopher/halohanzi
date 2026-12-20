package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage4Part1Exercises = listOf(
    Exercise(
        id = "u104_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稍",
        targetPinyin = "shāo",
        targetTranslation = "sedikit / sebentar",
        correctAnswer = "sedikit / sebentar",
        audioToSpeak = "稍",
        pictureOptions = listOf(
            PictureOption("u104_s4_p1_opt1_1", "sedikit / sebentar", "", R.drawable.art_time_clock, true),
            PictureOption("u104_s4_p1_opt1_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u104_s4_p1_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u104_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u104_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap tunggu sebentar, staf kami sedang menyiapkan berkas konfirmasi untuk Anda.",
        targetHanzi = "请 您 稍 等 片刻 ， 工作人员 马上 为 您 办理 。",
        targetPinyin = "Qǐng nín shāo děng piànkè , gōngzuòrényuán mǎshàng wèi nín bànlǐ .",
        wordChips = listOf("请:Qǐng", "您:nín", "稍:shāo", "等:děng", "片刻:piànkè", "，:,", "工作人员:gōngzuòrényuán", "马上:mǎshàng", "为:wèi", "您:nín", "办理:bànlǐ", "。:."),
        correctAnswer = "请,您,稍,等,片刻,，,工作人员,马上,为,您,办理,。",
        audioToSpeak = "请您稍等片刻，工作人员马上为您办理。"
    ),

    Exercise(
        id = "u104_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s4_p1_m3_1", "稍", "shāo", "sedikit / sebentar"),
            MatchPairItem("u104_s4_p1_m3_2", "十分", "shífēn", "sangat / amat"),
            MatchPairItem("u104_s4_p1_m3_3", "片刻", "piànkè", "sejenak"),
            MatchPairItem("u104_s4_p1_m3_4", "感激", "gǎnjī", "berterima kasih")
        )
    ),

    Exercise(
        id = "u104_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedikit / sebentar",
        sentenceWithBlank = "稍 (________)",
        targetHanzi = "稍",
        targetPinyin = "shāo",
        correctAnswer = "shao",
        keyboardKeys = listOf("s", "h", "a", "o", "e", "i", "u", "n", "g", "b", "d", "t"),
        audioToSpeak = "稍"
    ),

    Exercise(
        id = "u104_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sangat berterima kasih kepada seluruh guru yang membimbing dengan penuh kesabaran.",
        targetHanzi = "我们 十分 感谢 各位 老师 一直以来 的 耐心 指导 。",
        targetPinyin = "Wǒmen shífēn gǎnxiè gèwèi lǎoshī yìzhíyǐlái de nàixīn zhǐdǎo .",
        wordChips = listOf("我们:Wǒmen", "十分:shífēn", "感谢:gǎnxiè", "各位:gèwèi", "老师:lǎoshī", "一直以来:yìzhíyǐlái", "的:de", "耐心:nàixīn", "指导:zhǐdǎo", "。:."),
        correctAnswer = "我们,十分,感谢,各位,老师,一直以来,的,耐心,指导,。",
        illustrationRes = 0,
        audioToSpeak = "我们十分感谢各位老师一直以来的耐心指导。"
    ),

    Exercise(
        id = "u104_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 稍 加 调整 语气 ， 这 句 话 就 会 更 礼貌 。",
        targetPinyin = "Zhǐyào shāo jiā tiáozhěng yǔqì , zhè jù huà jiù huì gèng lǐmào .",
        targetTranslation = "Asalkan sedikit menyesuaikan nada bicara, kalimat ini akan terdengar jauh lebih sopan.",
        correctAnswer = "Zhǐyào shāo jiā tiáozhěng yǔqì , zhè jù huà jiù huì gèng lǐmào .\n只要 稍 加 调整 语气 ， 这 句 话 就 会 更 礼貌 。",
        options = listOf(
            "Zhǐyào shāo jiā tiáozhěng yǔqì , zhè jù huà jiù huì gèng lǐmào .\n只要 稍 加 调整 语气 ， 这 句 话 就 会 更 礼貌 。",
            "Bàba měitiān qīdiǎn bàn qíchē qù gōngsī shàngbān .\n爸爸 每天 七点 半 骑车 去 公司 上班 。",
            "Jīntiān wǎnshang de yuèliang yòu yuán yòu míngliàng .\n今天 晚上 的 月亮 又 圆 又 明亮 。"
        ),
        audioToSpeak = "只要稍加调整语气，这句话就会更礼貌。"
    ),

    Exercise(
        id = "u104_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "十分",
        targetPinyin = "shífēn",
        targetTranslation = "sangat / amat",
        correctAnswer = "sangat / amat",
        audioToSpeak = "十分",
        pictureOptions = listOf(
            PictureOption("u104_s4_p1_opt7_1", "sangat / amat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u104_s4_p1_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u104_s4_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u104_s4_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u104_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat / amat",
        sentenceWithBlank = "十分 (________)",
        targetHanzi = "十分",
        targetPinyin = "shífēn",
        correctAnswer = "shifen",
        keyboardKeys = listOf("s", "h", "i", "f", "e", "n", "a", "o", "u", "g", "b", "d"),
        audioToSpeak = "十分"
    ),

    Exercise(
        id = "u104_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penguasaan nuansa kata keterangan sangat penting agar bahasa Mandarin kita terdengar alami.",
        targetHanzi = "掌握 语气 副词 对 自然 表达 汉语 十分 关键 。",
        targetPinyin = "Zhǎngwò yǔqì fùcí duì zìrán biǎodá Hànyǔ shífēn guānjiàn .",
        wordChips = listOf("掌握:Zhǎngwò", "语气:yǔqì", "副词:fùcí", "对:duì", "自然:zìrán", "表达:biǎodá", "汉语:Hànyǔ", "十分:shífēn", "关键:guānjiàn", "。:."),
        correctAnswer = "掌握,语气,副词,对,自然,表达,汉语,十分,关键,。",
        audioToSpeak = "掌握语气副词对自然表达汉语十分关键。"
    ),

    Exercise(
        id = "u104_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s4_p1_m10_1", "稍等", "shāoděng", "tunggu sejenak"),
            MatchPairItem("u104_s4_p1_m10_2", "十分", "shífēn", "amat sangat"),
            MatchPairItem("u104_s4_p1_m10_3", "语气", "yǔqì", "nada bicara / nuansa"),
            MatchPairItem("u104_s4_p1_m10_4", "耐心", "nàixīn", "kesabaran")
        )
    )
)

val bab104Stage4Part2Exercises = listOf(
    Exercise(
        id = "u104_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实际上",
        targetPinyin = "shíjìshàng",
        targetTranslation = "sebenarnya / faktanya",
        correctAnswer = "sebenarnya / faktanya",
        audioToSpeak = "实际上",
        pictureOptions = listOf(
            PictureOption("u104_s4_p2_opt1_1", "sebenarnya / faktanya", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u104_s4_p2_opt1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u104_s4_p2_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u104_s4_p2_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u104_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia terlihat sangat tenang di luar, sebenarnya di dalam hatinya sudah menyiapkan rencana matang.",
        targetHanzi = "他 表面 看似 轻松 ， 实际上 早已 做好 周密 准备 。",
        targetPinyin = "Tā biǎomiàn kànsì qīngsōng , shíjìshàng zǎoyǐ zuòhǎo zhōumì zhǔnbèi .",
        wordChips = listOf("他:Tā", "表面:biǎomiàn", "看似:kànsì", "轻松:qīngsōng", "，:,", "实际上:shíjìshàng", "早已:zǎoyǐ", "做好:zuòhǎo", "周密:zhōumì", "准备:zhǔnbèi", "。:."),
        correctAnswer = "他,表面,看似,轻松,，,实际上,早已,做好,周密,准备,。",
        audioToSpeak = "他表面看似轻松，实际上早已做好周密准备。"
    ),

    Exercise(
        id = "u104_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s4_p2_m3_1", "实际上", "shíjìshàng", "pada kenyataannya"),
            MatchPairItem("u104_s4_p2_m3_2", "完全", "wánquán", "sepenuhnya / total"),
            MatchPairItem("u104_s4_p2_m3_3", "周密", "zhōumì", "matang & teliti"),
            MatchPairItem("u104_s4_p2_m3_4", "同意", "tóngyì", "menyetujui")
        )
    ),

    Exercise(
        id = "u104_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya / faktanya",
        sentenceWithBlank = "实际上 (________)",
        targetHanzi = "实际上",
        targetPinyin = "shíjìshàng",
        correctAnswer = "shijishang",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "实际上"
    ),

    Exercise(
        id = "u104_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sepenuhnya setuju dengan analisis objektif dan usulan solusimu tadi.",
        targetHanzi = "我 完全 同意 你 刚才 提出 的 客观 分析 和 建议 。",
        targetPinyin = "Wǒ wánquán tóngyì nǐ gāngcái tíchū de kèguān fēnxī hé jiànyì .",
        wordChips = listOf("我:Wǒ", "完全:wánquán", "同意:tóngyì", "你:nǐ", "刚才:gāngcái", "提出:tíchū", "的:de", "客观:kèguān", "分析:fēnxī", "和:hé", "建议:jiànyì", "。:."),
        correctAnswer = "我,完全,同意,你,刚才,提出,的,客观,分析,和,建议,。",
        illustrationRes = 0,
        audioToSpeak = "我完全同意你刚才提出的客观分析和建议。"
    ),

    Exercise(
        id = "u104_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 个 词 看似 相同 ， 实际上 用法 各 有 侧重 。",
        targetPinyin = "Zhè liǎng ge cí kànsì xiāngtóng , shíjìshàng yòngfǎ gè yǒu cèzhòng .",
        targetTranslation = "Kedua kata ini tampak sama, sebenarnya penggunaannya punya penekanan masing-masing.",
        correctAnswer = "Zhè liǎng ge cí kànsì xiāngtóng , shíjìshàng yòngfǎ gè yǒu cèzhòng .\n这 两 个 词 看似 相同 ， 实际上 用法 各 有 侧重 。",
        options = listOf(
            "Zhè liǎng ge cí kànsì xiāngtóng , shíjìshàng yòngfǎ gè yǒu cèzhòng .\n这 两 个 词 看似 相同 ， 实际上 用法 各 有 侧重 。",
            "Wǒmen dǎsuàn míngnián chūntiān qù nánfāng lǚyóu .\n我们 打算 明年 春天 去 南方 旅游 。",
            "Zhè jiā yīyuàn de yīshēng hé hùshi dōu hěn rèqíng .\n这 家 医院 的 医生 和 护士 都 很 热情 。"
        ),
        audioToSpeak = "这两个词看似相同，实际上用法各有侧重。"
    ),

    Exercise(
        id = "u104_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完全",
        targetPinyin = "wánquán",
        targetTranslation = "sepenuhnya / mutlak",
        correctAnswer = "sepenuhnya / mutlak",
        audioToSpeak = "完全",
        pictureOptions = listOf(
            PictureOption("u104_s4_p2_opt7_1", "sepenuhnya / mutlak", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u104_s4_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u104_s4_p2_opt7_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u104_s4_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u104_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepenuhnya / mutlak",
        sentenceWithBlank = "完全 (________)",
        targetHanzi = "完全",
        targetPinyin = "wánquán",
        correctAnswer = "wanquan",
        keyboardKeys = listOf("w", "a", "n", "q", "u", "e", "i", "o", "g", "b", "d", "s"),
        audioToSpeak = "完全"
    ),

    Exercise(
        id = "u104_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah latihan berulang kali, dia kini sepenuhnya memahami cara penggunaan struktur tata bahasa ini.",
        targetHanzi = "反复 练习 后 ， 他 现在 完全 掌握 了 这个 句型 。",
        targetPinyin = "Fǎnfù liànxí hòu , tā xiànzài wánquán zhǎngwò le zhège jùxíng .",
        wordChips = listOf("反复:Fǎnfù", "练习:liànxí", "后:hòu", "，:,", "他:tā", "现在:xiànzài", "完全:wánquán", "掌握:zhǎngwò", "了:le", "这个:zhège", "句型:jùxíng", "。:."),
        correctAnswer = "反复,练习,后,，,他,现在,完全,掌握,了,这个,句型,。",
        audioToSpeak = "反复练习后，他现在完全掌握了这个句型。"
    ),

    Exercise(
        id = "u104_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s4_p2_m10_1", "实际上", "shíjìshàng", "sesungguhnya"),
            MatchPairItem("u104_s4_p2_m10_2", "完全", "wánquán", "seratus persen"),
            MatchPairItem("u104_s4_p2_m10_3", "句型", "jùxíng", "pola kalimat"),
            MatchPairItem("u104_s4_p2_m10_4", "用法", "yòngfǎ", "cara pemakaian")
        )
    )
)
