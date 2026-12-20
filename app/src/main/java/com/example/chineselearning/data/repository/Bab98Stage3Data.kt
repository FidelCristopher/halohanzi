package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage3Part1Exercises = listOf(
    Exercise(
        id = "u98_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "困难",
        targetPinyin = "kùnnan",
        targetTranslation = "kesulitan / sulit",
        correctAnswer = "kesulitan / sulit",
        audioToSpeak = "困难",
        pictureOptions = listOf(
            PictureOption("u98_s3_p1_opt1_1", "kesulitan / sulit", "", R.drawable.art_log_question, true),
            PictureOption("u98_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u98_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u98_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u98_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama seluruh tim bersatu padu, kesulitan sebesar apa pun pasti dapat diatasi.",
        targetHanzi = "只要 大家 齐心协力 ， 再 大 的 困难 也 能 克服 。",
        targetPinyin = "Zhǐyào dàjiā qíxīnxiélì , zài dà de kùnnan yě néng kèfú .",
        wordChips = listOf("只要:Zhǐyào", "大家:dàjiā", "齐心协力:qíxīnxiélì", "，:,", "再:zài", "大:dà", "的:de", "困难:kùnnan", "也:yě", "能:néng", "克服:kèfú", "。:."),
        correctAnswer = "只要,大家,齐心协力,，,再,大,的,困难,也,能,克服,。",
        audioToSpeak = "只要大家齐心协力，再大的困难也能克服。"
    ),

    Exercise(
        id = "u98_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s3_p1_m3_1", "困难", "kùnnan", "kesulitan / sulit"),
            MatchPairItem("u98_s3_p1_m3_2", "麻烦", "máfan", "merepotkan / masalah"),
            MatchPairItem("u98_s3_p1_m3_3", "克服", "kèfú", "mengatasi"),
            MatchPairItem("u98_s3_p1_m3_4", "应对", "yìngduì", "menghadapi / menangani")
        )
    ),

    Exercise(
        id = "u98_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesulitan / sulit",
        sentenceWithBlank = "困难 (________)",
        targetHanzi = "困难",
        targetPinyin = "kùnnan",
        correctAnswer = "kunnan",
        keyboardKeys = listOf("k", "u", "n", "a", "e", "i", "o", "g", "b", "d", "h", "s"),
        audioToSpeak = "困难"
    ),

    Exercise(
        id = "u98_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika masalah kecil tidak segera ditangani, nanti akan menimbulkan kerepotan yang lebih besar.",
        targetHanzi = "小 问题 不 及时 处理 ， 以后 会 带来 大 麻烦 。",
        targetPinyin = "Xiǎo wèntí bù jíshí chǔlǐ , yǐhòu huì dàilái dà máfan .",
        wordChips = listOf("小:Xiǎo", "问题:wèntí", "不:bù", "及时:jíshí", "处理:chǔlǐ", "，:,", "以后:yǐhòu", "会:huì", "带来:dàilái", "大:dà", "麻烦:máfan", "。:."),
        correctAnswer = "小,问题,不,及时,处理,，,以后,会,带来,大,麻烦,。",
        illustrationRes = 0,
        audioToSpeak = "小问题不及时处理，以后会带来大麻烦。"
    ),

    Exercise(
        id = "u98_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即使 遇到 暂时 的 困难 ， 我们 也 不要 轻易 放弃 。",
        targetPinyin = "Jíshǐ yùdào zànshí de kùnnan , wǒmen yě búyào qīngyì fàngqì .",
        targetTranslation = "Meskipun menghadapi kesulitan sementara, kita jangan mudah menyerah.",
        correctAnswer = "Jíshǐ yùdào zànshí de kùnnan , wǒmen yě búyào qīngyì fàngqì .\n即使 遇到 暂时 的 困难 ， 我们 也 不要 轻易 放弃 。",
        options = listOf(
            "Jíshǐ yùdào zànshí de kùnnan , wǒmen yě búyào qīngyì fàngqì .\n即使 遇到 暂时 的 困难 ， 我们 也 不要 轻易 放弃 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "即使遇到暂时的困难，我们也不要轻易放弃。"
    ),

    Exercise(
        id = "u98_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "麻烦",
        targetPinyin = "máfan",
        targetTranslation = "merepotkan / masalah",
        correctAnswer = "merepotkan / masalah",
        audioToSpeak = "麻烦",
        pictureOptions = listOf(
            PictureOption("u98_s3_p1_opt7_1", "merepotkan / masalah", "", R.drawable.art_work_office, true),
            PictureOption("u98_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u98_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u98_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u98_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merepotkan / masalah",
        sentenceWithBlank = "麻烦 (________)",
        targetHanzi = "麻烦",
        targetPinyin = "máfan",
        correctAnswer = "mafan",
        keyboardKeys = listOf("m", "a", "f", "n", "e", "i", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "麻烦"
    ),

    Exercise(
        id = "u98_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Maaf merepotkan Anda membantu memeriksa ulang data laporan ini sekali lagi.",
        targetHanzi = "麻烦 您 帮忙 再 核对 一下 这 份 报告 的 数据 。",
        targetPinyin = "Máfan nín bāngmáng zài héduì yíxià zhè fèn bàogào de shùjù .",
        wordChips = listOf("麻烦:Máfan", "您:nín", "帮忙:bāngmáng", "再:zài", "核对:héduì", "一下:yíxià", "这:zhè", "份:fèn", "报告:bàogào", "的:de", "数据:shùjù", "。:."),
        correctAnswer = "麻烦,您,帮忙,再,核对,一下,这,份,报告,的,数据,。",
        audioToSpeak = "麻烦您帮忙再核对一下这份报告的数据。"
    ),

    Exercise(
        id = "u98_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s3_p1_m10_1", "困难", "kùnnan", "tantangan berat"),
            MatchPairItem("u98_s3_p1_m10_2", "麻烦", "máfan", "kerepotan"),
            MatchPairItem("u98_s3_p1_m10_3", "处理", "chǔlǐ", "menangani"),
            MatchPairItem("u98_s3_p1_m10_4", "核对", "héduì", "memeriksa ulang")
        )
    )
)

val bab98Stage3Part2Exercises = listOf(
    Exercise(
        id = "u98_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面对",
        targetPinyin = "miànduì",
        targetTranslation = "menghadapi",
        correctAnswer = "menghadapi",
        audioToSpeak = "面对",
        pictureOptions = listOf(
            PictureOption("u98_s3_p2_opt1_1", "menghadapi", "", R.drawable.art_pos_front, true),
            PictureOption("u98_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u98_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u98_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u98_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menghadapi tantangan tak terduga, kita harus tetap optimistis dan mencari solusi konstruktif.",
        targetHanzi = "面对 突发 挑战 ， 我们 要 积极 寻找 解决 办法 。",
        targetPinyin = "Miànduì tūfā tiǎozhàn , wǒmen yào jījí xúnzhǎo jiějué bànfǎ .",
        wordChips = listOf("面对:Miànduì", "突发:tūfā", "挑战:tiǎozhàn", "，:,", "我们:wǒmen", "要:yào", "积极:jījí", "寻找:xúnzhǎo", "解决:jiějué", "办法:bànfǎ", "。:."),
        correctAnswer = "面对,突发,挑战,，,我们,要,积极,寻找,解决,办法,。",
        audioToSpeak = "面对突发挑战，我们要积极寻找解决办法。"
    ),

    Exercise(
        id = "u98_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s3_p2_m3_1", "面对", "miànduì", "menghadapi"),
            MatchPairItem("u98_s3_p2_m3_2", "嗯", "èn", "hmm / ya (seruan)"),
            MatchPairItem("u98_s3_p2_m3_3", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u98_s3_p2_m3_4", "勇敢", "yǒnggǎn", "berani")
        )
    ),

    Exercise(
        id = "u98_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghadapi",
        sentenceWithBlank = "面对 (________)",
        targetHanzi = "面对",
        targetPinyin = "miànduì",
        correctAnswer = "miandui",
        keyboardKeys = listOf("m", "i", "a", "n", "d", "u", "e", "o", "g", "b", "h", "s"),
        audioToSpeak = "面对"
    ),

    Exercise(
        id = "u98_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hmm, usulan penyelesaian konflik yang kamu ajukan memang sangat masuk akal.",
        targetHanzi = "嗯 ， 你 提出 的 调解 方案 确实 非常 合理 。",
        targetPinyin = "Èn , nǐ tíchū de tiáojiě fāngàn quèshí fēicháng hélǐ .",
        wordChips = listOf("嗯:Èn", "，:,", "你:nǐ", "提出:tíchū", "的:de", "调解:tiáojiě", "方案:fāngàn", "确实:quèshí", "非常:fēicháng", "合理:hélǐ", "。:."),
        correctAnswer = "嗯,，,你,提出,的,调解,方案,确实,非常,合理,。",
        illustrationRes = 0,
        audioToSpeak = "嗯，你提出的调解方案确实非常合理。"
    ),

    Exercise(
        id = "u98_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有 勇敢 面对 现实 ， 才能 找到 真正 的 出路 。",
        targetPinyin = "Zhǐyǒu yǒnggǎn miànduì xiànshí , cáinéng zhǎodào zhēnzhèng de chūlù .",
        targetTranslation = "Hanya dengan berani menghadapi kenyataan, barulah kita dapat menemukan jalan keluar sejati.",
        correctAnswer = "Zhǐyǒu yǒnggǎn miànduì xiànshí , cáinéng zhǎodào zhēnzhèng de chūlù .\n只有 勇敢 面对 现实 ， 才能 找到 真正 的 出路 。",
        options = listOf(
            "Zhǐyǒu yǒnggǎn miànduì xiànshí , cáinéng zhǎodào zhēnzhèng de chūlù .\n只有 勇敢 面对 现实 ， 才能 找到 真正 的 出路 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "只有勇敢面对现实，才能找到真正的出路。"
    ),

    Exercise(
        id = "u98_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嗯",
        targetPinyin = "èn",
        targetTranslation = "hmm / ya (seruan)",
        correctAnswer = "hmm / ya (seruan)",
        audioToSpeak = "嗯",
        pictureOptions = listOf(
            PictureOption("u98_s3_p2_opt7_1", "hmm / ya (seruan)", "", R.drawable.art_rel_care, true),
            PictureOption("u98_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u98_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u98_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u98_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hmm / ya (seruan)",
        sentenceWithBlank = "嗯 (________)",
        targetHanzi = "嗯",
        targetPinyin = "èn",
        correctAnswer = "en",
        keyboardKeys = listOf("e", "n", "a", "i", "o", "u", "g", "b", "d", "h", "s", "t"),
        audioToSpeak = "嗯"
    ),

    Exercise(
        id = "u98_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ya, saya mengerti maksudmu, mari kita segera perbaiki bagian yang kurang tepat.",
        targetHanzi = "嗯 ， 我 明白 你 的 意思 ， 马上 修改 细节 。",
        targetPinyin = "Èn , wǒ míngbai nǐ de yìsi , mǎshàng xiūgǎi xìjié .",
        wordChips = listOf("嗯:Èn", "，:,", "我:wǒ", "明白:míngbai", "你:nǐ", "的:de", "意思:yìsi", "，:,", "马上:mǎshàng", "修改:xiūgǎi", "细节:xìjié", "。:."),
        correctAnswer = "嗯,，,我,明白,你,的,意思,，,马上,修改,细节,。",
        audioToSpeak = "嗯，我明白你的意思，马上修改细节。"
    ),

    Exercise(
        id = "u98_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s3_p2_m10_1", "面对", "miànduì", "berhadapan dengan"),
            MatchPairItem("u98_s3_p2_m10_2", "嗯", "èn", "iya / setuju"),
            MatchPairItem("u98_s3_p2_m10_3", "调解", "tiáojiě", "mediasi"),
            MatchPairItem("u98_s3_p2_m10_4", "现实", "xiànshí", "kenyataan")
        )
    )
)
