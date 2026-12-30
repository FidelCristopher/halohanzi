package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage1Part1Exercises = listOf(
    Exercise(
        id = "u227_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个园区聚集了众多高新技术企业",
        targetPinyin = "Zhège yuánqū jùjí le zhòngduō gāoxīnjìshù qǐyè",
        targetTranslation = "Kawasan ini menghimpun banyak perusahaan teknologi tinggi.",
        dialogueSpeakerText = "科研团队在电池领域取得了重大突破",
        dialogueSpeakerPinyin = "Kēyán tuánduì zài diànchí lǐngyù qǔdé le zhòngdà tūpò",
        dialogueBlankIsFirst = true,
        wordChips = listOf("园区:yuánqū", "众多:zhòngduō", "聚集:jùjí", "企业:qǐyè", "了:le", "这个:Zhège", "高新技术:gāoxīnjìshù"),
        correctAnswer = "这个,园区,聚集,了,众多,高新技术,企业",
        audioToSpeak = "这个园区聚集了众多高新技术企业"
    ),
    Exercise(
        id = "u227_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "科研团队在电池领域取得了重大突破",
        targetPinyin = "Kēyán tuánduì zài diànchí lǐngyù qǔdé le zhòngdà tūpò",
        targetTranslation = "Tim riset meraih terobosan besar di bidang baterai.",
        dialogueSpeakerText = "这个园区聚集了众多高新技术企业",
        dialogueSpeakerPinyin = "Zhège yuánqū jùjí le zhòngduō gāoxīnjìshù qǐyè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("团队:tuánduì", "取得:qǔdé", "在:zài", "突破:tūpò", "科研:Kēyán", "电池:diànchí", "了:le", "领域:lǐngyù", "重大:zhòngdà"),
        correctAnswer = "科研,团队,在,电池,领域,取得,了,重大,突破",
        audioToSpeak = "科研团队在电池领域取得了重大突破"
    ),
    Exercise(
        id = "u227_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个园区聚集了众多高新技术企业",
        targetPinyin = "Zhège yuánqū jùjí le zhòngduō gāoxīnjìshù qǐyè",
        targetTranslation = "Kawasan ini menghimpun banyak perusahaan teknologi tinggi.",
        sentenceWithBlank = "____ 园区 聚集 了 众多 高新技术 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "企业:qǐyè", "园区:yuánqū", "众多:zhòngduō"),
        correctAnswer = "这个,企业",
        audioToSpeak = "这个园区聚集了众多高新技术企业"
    ),
    Exercise(
        id = "u227_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "科研团队在电池领域取得了重大突破",
        targetPinyin = "Kēyán tuánduì zài diànchí lǐngyù qǔdé le zhòngdà tūpò",
        targetTranslation = "Tim riset meraih terobosan besar di bidang baterai.",
        sentenceWithBlank = "____ 团队 在 电池 领域 取得 了 重大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("科研:Kēyán", "突破:tūpò", "团队:tuánduì", "取得:qǔdé"),
        correctAnswer = "科研,突破",
        audioToSpeak = "科研团队在电池领域取得了重大突破"
    ),
    Exercise(
        id = "u227_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高新技术",
        targetPinyin = "gāoxīnjìshù",
        targetTranslation = "teknologi tinggi / mutakhir",
        correctAnswer = "teknologi tinggi / mutakhir",
        audioToSpeak = "高新技术",
        pictureOptions = listOf(
            PictureOption("u227_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u227_s1_p1_opt1_1", "teknologi tinggi / mutakhir", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u227_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u227_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u227_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突破",
        targetPinyin = "tūpò",
        targetTranslation = "terobosan / menembus",
        correctAnswer = "terobosan / menembus",
        audioToSpeak = "突破",
        pictureOptions = listOf(
            PictureOption("u227_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u227_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u227_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u227_s1_p1_opt2_1", "terobosan / menembus", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u227_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专利",
        targetPinyin = "zhuānlì",
        targetTranslation = "hak paten",
        correctAnswer = "hak paten",
        audioToSpeak = "专利",
        pictureOptions = listOf(
            PictureOption("u227_s1_p1_q3_pc1_opt3", "hak paten", "", R.drawable.art_digi_internet, true),
            PictureOption("u227_s1_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u227_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u227_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u227_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s1_p1_m3_1", "高新技术", "gāoxīnjìshù", "teknologi tinggi / mutakhir"),
            MatchPairItem("u227_s1_p1_m3_2", "突破", "tūpò", "terobosan / menembus"),
            MatchPairItem("u227_s1_p1_m3_3", "专利", "zhuānlì", "hak paten")
        )
    ),

    Exercise(
        id = "u227_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teknologi tinggi / mutakhir",
        sentenceWithBlank = "高新技术 (________)",
        targetHanzi = "高新技术",
        targetPinyin = "gāoxīnjìshù",
        correctAnswer = "gaoxinjishu",
        keyboardKeys = listOf("g", "a", "o", "x", "i", "n", "j", "s", "h", "u", "e", "t"),
        audioToSpeak = "高新技术"
    ),

    Exercise(
        id = "u227_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terobosan / menembus",
        sentenceWithBlank = "突破 (________)",
        targetHanzi = "突破",
        targetPinyin = "tūpò",
        correctAnswer = "tupo",
        keyboardKeys = listOf("t", "u", "p", "o", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "突破"
    ),

    Exercise(
        id = "u227_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 园区 聚集 了 众多 高新技术 企业",
        targetPinyin = "Zhège yuánqū jùjí le zhòngduō gāoxīnjìshù qǐyè",
        targetTranslation = "Kawasan ini menghimpun banyak perusahaan teknologi tinggi.",
        correctAnswer = "Kawasan ini menghimpun banyak perusahaan teknologi tinggi.",
        audioToSpeak = "这个园区聚集了众多高新技术企业",
        options = listOf(
            "Kawasan ini menghimpun banyak perusahaan teknologi tinggi.",
            "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
            "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
            "Stasiun TV malam ini menayangkan program khusus antariksa."
        )
    ),

    Exercise(
        id = "u227_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科研 团队 在 电池 领域 取得 了 重大 突破",
        targetPinyin = "Kēyán tuánduì zài diànchí lǐngyù qǔdé le zhòngdà tūpò",
        targetTranslation = "Tim riset meraih terobosan besar di bidang baterai.",
        correctAnswer = "Tim riset meraih terobosan besar di bidang baterai.",
        illustrationRes = 0,
        audioToSpeak = "科研团队在电池领域取得了重大突破",
        options = listOf(
            "Tim riset meraih terobosan besar di bidang baterai.",
            "Stasiun TV malam ini menayangkan program khusus antariksa.",
            "Dia fokus bermain piano tenggelam dalam musik.",
            "Earphone model terbaru merek ini kualitas suaranya sangat mantap."
        )
    ),

    Exercise(
        id = "u227_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kawasan ini menghimpun banyak perusahaan teknologi tinggi.",
        targetHanzi = "这个 园区 聚集 了 众多 高新技术 企业",
        targetPinyin = "Zhège yuánqū jùjí le zhòngduō gāoxīnjìshù qǐyè",
        wordChips = listOf("园区:yuánqū", "众多:zhòngduō", "聚集:jùjí", "企业:qǐyè", "了:le", "这个:Zhège", "高新技术:gāoxīnjìshù"),
        correctAnswer = "这个,园区,聚集,了,众多,高新技术,企业",
        illustrationRes = 0,
        audioToSpeak = "这个园区聚集了众多高新技术企业"
    ),

    Exercise(
        id = "u227_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim riset meraih terobosan besar di bidang baterai.",
        targetHanzi = "科研 团队 在 电池 领域 取得 了 重大 突破",
        targetPinyin = "Kēyán tuánduì zài diànchí lǐngyù qǔdé le zhòngdà tūpò",
        wordChips = listOf("团队:tuánduì", "取得:qǔdé", "在:zài", "突破:tūpò", "科研:Kēyán", "电池:diànchí", "了:le", "领域:lǐngyù", "重大:zhòngdà"),
        correctAnswer = "科研,团队,在,电池,领域,取得,了,重大,突破",
        audioToSpeak = "科研团队在电池领域取得了重大突破"
    )
)

val bab227Stage1Part2Exercises = listOf(
    Exercise(
        id = "u227_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突破",
        targetPinyin = "tūpò",
        targetTranslation = "terobosan / menembus",
        correctAnswer = "terobosan / menembus",
        audioToSpeak = "突破",
        pictureOptions = listOf(
            PictureOption("u227_s1_p2_opt1_1", "terobosan / menembus", "", R.drawable.art_eval_trophy, true),
            PictureOption("u227_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u227_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u227_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u227_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专利",
        targetPinyin = "zhuānlì",
        targetTranslation = "hak paten",
        correctAnswer = "hak paten",
        audioToSpeak = "专利",
        pictureOptions = listOf(
            PictureOption("u227_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u227_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u227_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u227_s1_p2_opt2_1", "hak paten", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u227_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高新技术",
        targetPinyin = "gāoxīnjìshù",
        targetTranslation = "teknologi tinggi / mutakhir",
        correctAnswer = "teknologi tinggi / mutakhir",
        audioToSpeak = "高新技术",
        pictureOptions = listOf(
            PictureOption("u227_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u227_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u227_s1_p2_q3_pc1_opt3", "teknologi tinggi / mutakhir", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u227_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u227_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s1_p2_m3_1", "高新技术", "gāoxīnjìshù", "teknologi tinggi / mutakhir"),
            MatchPairItem("u227_s1_p2_m3_2", "突破", "tūpò", "terobosan / menembus"),
            MatchPairItem("u227_s1_p2_m3_3", "专利", "zhuānlì", "hak paten")
        )
    ),

    Exercise(
        id = "u227_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terobosan / menembus",
        sentenceWithBlank = "突破 (________)",
        targetHanzi = "突破",
        targetPinyin = "tūpò",
        correctAnswer = "tupo",
        keyboardKeys = listOf("t", "u", "p", "o", "a", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "突破"
    ),

    Exercise(
        id = "u227_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hak paten",
        sentenceWithBlank = "专利 (________)",
        targetHanzi = "专利",
        targetPinyin = "zhuānlì",
        correctAnswer = "zhuanli",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "l", "i", "e", "o", "g", "s", "t"),
        audioToSpeak = "专利"
    ),

    Exercise(
        id = "u227_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 实用 的 新 发明 已经 申请 了 国家 专利",
        targetPinyin = "Zhèxiàng shíyòng de xīn fāmíng yǐjīng shēnqǐng le guójiā zhuānlì",
        targetTranslation = "Penemuan baru yang praktis ini sudah mengajukan hak paten nasional.",
        correctAnswer = "Penemuan baru yang praktis ini sudah mengajukan hak paten nasional.",
        audioToSpeak = "这项实用的新发明已经申请了国家专利",
        options = listOf(
            "Penemuan baru yang praktis ini sudah mengajukan hak paten nasional.",
            "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
            "Stasiun TV malam ini menayangkan program khusus antariksa.",
            "Dia fokus bermain piano tenggelam dalam musik."
        )
    ),

    Exercise(
        id = "u227_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "勇敢 走出 舒适圈 才 能 不断 突破 自己",
        targetPinyin = "Yǒnggǎn zǒuchū shūshìquān cái néng búduàn tūpò zìjǐ",
        targetTranslation = "Berani keluar dari zona nyaman baru bisa terus melampaui diri.",
        correctAnswer = "Berani keluar dari zona nyaman baru bisa terus melampaui diri.",
        illustrationRes = 0,
        audioToSpeak = "勇敢走出舒适圈才能不断突破自己",
        options = listOf(
            "Berani keluar dari zona nyaman baru bisa terus melampaui diri.",
            "Dia fokus bermain piano tenggelam dalam musik.",
            "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
            "Ide iklanmu sangat segar dan langsung menarik perhatian."
        )
    ),

    Exercise(
        id = "u227_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penemuan baru yang praktis ini sudah mengajukan hak paten nasional.",
        targetHanzi = "这项 实用 的 新 发明 已经 申请 了 国家 专利",
        targetPinyin = "Zhèxiàng shíyòng de xīn fāmíng yǐjīng shēnqǐng le guójiā zhuānlì",
        wordChips = listOf("申请:shēnqǐng", "这项:Zhèxiàng", "新:xīn", "的:de", "了:le", "专利:zhuānlì", "实用:shíyòng", "发明:fāmíng", "已经:yǐjīng", "国家:guójiā"),
        correctAnswer = "这项,实用,的,新,发明,已经,申请,了,国家,专利",
        illustrationRes = 0,
        audioToSpeak = "这项实用的新发明已经申请了国家专利"
    ),

    Exercise(
        id = "u227_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berani keluar dari zona nyaman baru bisa terus melampaui diri.",
        targetHanzi = "勇敢 走出 舒适圈 才 能 不断 突破 自己",
        targetPinyin = "Yǒnggǎn zǒuchū shūshìquān cái néng búduàn tūpò zìjǐ",
        wordChips = listOf("舒适圈:shūshìquān", "能:néng", "才:cái", "自己:zìjǐ", "突破:tūpò", "走出:zǒuchū", "勇敢:Yǒnggǎn", "不断:búduàn"),
        correctAnswer = "勇敢,走出,舒适圈,才,能,不断,突破,自己",
        audioToSpeak = "勇敢走出舒适圈才能不断突破自己"
    )
)
