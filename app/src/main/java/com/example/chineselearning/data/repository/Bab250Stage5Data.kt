package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 5: Mengalahkan, Berjuang & Perang
 * Kosakata: 战胜 (zhànshèng), 战斗 (zhàndòu), 战争 (zhànzhēng)
 */

val bab250Stage5Part1Exercises = listOf(
    Exercise(
        id = "u250_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要保持信心我们一定能战胜困难",
        targetPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan",
        targetTranslation = "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
        dialogueSpeakerText = "人类历史上的战争带来了无数痛苦",
        dialogueSpeakerPinyin = "Rénlèi lìshǐ shàngde zhànzhēng dàilái le wúshù tòngkǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("战胜:zhànshèng", "一定:yídìng", "信心:xìnxīn", "我们:wǒmen", "困难:kùnnan", "保持:bǎochí", "能:néng", "只要:Zhǐyào"),
        correctAnswer = "只要,保持,信心,我们,一定,能,战胜,困难",
        audioToSpeak = "只要保持信心我们一定能战胜困难。"
    ),
    Exercise(
        id = "u250_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "人类历史上的战争带来了无数痛苦",
        targetPinyin = "Rénlèi lìshǐ shàngde zhànzhēng dàilái le wúshù tòngkǔ",
        targetTranslation = "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga.",
        dialogueSpeakerText = "只要保持信心我们一定能战胜困难",
        dialogueSpeakerPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan",
        dialogueBlankIsFirst = false,
        wordChips = listOf("历史:lìshǐ", "无数:wúshù", "人类:Rénlèi", "痛苦:tòngkǔ", "战争:zhànzhēng", "上的:shàngde", "了:le", "带来:dàilái"),
        correctAnswer = "人类,历史,上的,战争,带来,了,无数,痛苦",
        audioToSpeak = "人类历史上的战争带来了无数痛苦。"
    ),
    Exercise(
        id = "u250_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要保持信心我们一定能战胜困难",
        targetPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan",
        targetTranslation = "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
        sentenceWithBlank = "____ 保持 信心 我们 一定 能 战胜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "困难:kùnnan", "战胜:zhànshèng", "一定:yídìng"),
        correctAnswer = "只要,困难",
        audioToSpeak = "只要保持信心我们一定能战胜困难。"
    ),
    Exercise(
        id = "u250_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "人类历史上的战争带来了无数痛苦",
        targetPinyin = "Rénlèi lìshǐ shàngde zhànzhēng dàilái le wúshù tòngkǔ",
        targetTranslation = "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga.",
        sentenceWithBlank = "____ 历史 上的 战争 带来 了 无数 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("人类:Rénlèi", "痛苦:tòngkǔ", "历史:lìshǐ", "无数:wúshù"),
        correctAnswer = "人类,痛苦",
        audioToSpeak = "人类历史上的战争带来了无数痛苦。"
    ),
    Exercise(
        id = "u250_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "战胜",
        targetPinyin = "zhànshèng",
        targetTranslation = "mengalahkan / mengatasi",
        correctAnswer = "mengalahkan / mengatasi",
        audioToSpeak = "战胜",
        pictureOptions = listOf(
            PictureOption("u250_s5_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u250_s5_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u250_s5_p1_p1_1", "mengalahkan / mengatasi", "", R.drawable.art_law_police_station, true),
            PictureOption("u250_s5_p1_p1_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u250_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "战斗",
        targetPinyin = "zhàndòu",
        targetTranslation = "bertempur / berjuang",
        correctAnswer = "bertempur / berjuang",
        audioToSpeak = "战斗",
        pictureOptions = listOf(
            PictureOption("u250_s5_p1_p2_1", "bertempur / berjuang", "", R.drawable.art_action_fight, true),
            PictureOption("u250_s5_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s5_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u250_s5_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u250_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s5_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u250_s5_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s5_p1_q3_pc1_opt3", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s5_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u250_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s5_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u250_s5_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s5_p1_q3_pc2_opt1", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s5_p1_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u250_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s5_p1_q3_1", "战胜", "zhànshèng", "mengalahkan / mengatasi"),
            MatchPairItem("u250_s5_p1_q3_2", "战斗", "zhàndòu", "bertempur / berjuang"),
            MatchPairItem("u250_s5_p1_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s5_p1_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalahkan / mengatasi",
        sentenceWithBlank = "战胜 (________)",
        targetHanzi = "战胜",
        targetPinyin = "zhànshèng",
        correctAnswer = "zhansheng",
        keyboardKeys = listOf("z", "h", "a", "n", "s", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "战胜"
    ),
    Exercise(
        id = "u250_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertempur / berjuang",
        sentenceWithBlank = "战斗 (________)",
        targetHanzi = "战斗",
        targetPinyin = "zhàndòu",
        correctAnswer = "zhandou",
        keyboardKeys = listOf("z", "h", "a", "n", "d", "o", "u", "e", "i", "b", "g", "j"),
        audioToSpeak = "战斗"
    ),
    Exercise(
        id = "u250_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 保持 信心 我们 一定 能 战胜 困难",
        targetPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan",
        targetTranslation = "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
        options = listOf(
            "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
        audioToSpeak = "只要保持信心我们一定能战胜困难。"
    ),
    Exercise(
        id = "u250_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人类 历史 上的 战争 带来 了 无数 痛苦",
        targetPinyin = "Rénlèi lìshǐ shàngde zhànzhēng dàilái le wúshù tòngkǔ",
        targetTranslation = "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga.",
        options = listOf(
            "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga.",
        audioToSpeak = "人类历史上的战争带来了无数痛苦。"
    ),
    Exercise(
        id = "u250_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "只要 保持 信心 我们 一定 能 战胜 困难",
        targetPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan",
        targetTranslation = "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
        sentenceWithBlank = "Arti dari 「战胜」 adalah ________.",
        options = listOf("perdamaian", "mengalahkan", "lembut", "harmonis"),
        correctAnswer = "mengalahkan",
        audioToSpeak = "只要保持信心我们一定能战胜困难。"
    ),
    Exercise(
        id = "u250_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asal menjaga keyakinan, kita pasti bisa mengatasi kesulitan.",
        targetHanzi = "只要 保持 信心 我们 一定 能 战胜 困难",
        targetPinyin = "Zhǐyào bǎochí xìnxīn wǒmen yídìng néng zhànshèng kùnnan",
        wordChips = listOf("战胜:zhànshèng", "一定:yídìng", "信心:xìnxīn", "我们:wǒmen", "困难:kùnnan", "保持:bǎochí", "能:néng", "只要:Zhǐyào"),
        correctAnswer = "只要,保持,信心,我们,一定,能,战胜,困难",
        illustrationRes = 0,
        audioToSpeak = "只要保持信心我们一定能战胜困难。"
    ),
    Exercise(
        id = "u250_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Peperangan dalam sejarah manusia membawa penderitaan tak terhingga.",
        targetHanzi = "人类 历史 上的 战争 带来 了 无数 痛苦",
        targetPinyin = "Rénlèi lìshǐ shàngde zhànzhēng dàilái le wúshù tòngkǔ",
        wordChips = listOf("历史:lìshǐ", "无数:wúshù", "人类:Rénlèi", "痛苦:tòngkǔ", "战争:zhànzhēng", "上的:shàngde", "了:le", "带来:dàilái"),
        correctAnswer = "人类,历史,上的,战争,带来,了,无数,痛苦",
        audioToSpeak = "人类历史上的战争带来了无数痛苦。"
    )
)

val bab250Stage5Part2Exercises = listOf(
    Exercise(
        id = "u250_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "战斗",
        targetPinyin = "zhàndòu",
        targetTranslation = "bertempur / berjuang",
        correctAnswer = "bertempur / berjuang",
        audioToSpeak = "战斗",
        pictureOptions = listOf(
            PictureOption("u250_s5_p2_p1_1", "bertempur / berjuang", "", R.drawable.art_action_fight, true),
            PictureOption("u250_s5_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s5_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u250_s5_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u250_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "战争",
        targetPinyin = "zhànzhēng",
        targetTranslation = "peperangan",
        correctAnswer = "peperangan",
        audioToSpeak = "战争",
        pictureOptions = listOf(
            PictureOption("u250_s5_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u250_s5_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u250_s5_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u250_s5_p2_p2_1", "peperangan", "", R.drawable.art_action_fight, true)
        )
    ),
    Exercise(
        id = "u250_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s5_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u250_s5_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u250_s5_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u250_s5_p2_q3_pc1_opt1", "perdamaian", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u250_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s5_p2_q3_pc2_opt2", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s5_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u250_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u250_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u250_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s5_p2_q3_1", "战斗", "zhàndòu", "bertempur / berjuang"),
            MatchPairItem("u250_s5_p2_q3_2", "战争", "zhànzhēng", "peperangan"),
            MatchPairItem("u250_s5_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s5_p2_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertempur / berjuang",
        sentenceWithBlank = "战斗 (________)",
        targetHanzi = "战斗",
        targetPinyin = "zhàndòu",
        correctAnswer = "zhandou",
        keyboardKeys = listOf("z", "h", "a", "n", "d", "o", "u", "e", "i", "b", "g", "j"),
        audioToSpeak = "战斗"
    ),
    Exercise(
        id = "u250_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peperangan",
        sentenceWithBlank = "战争 (________)",
        targetHanzi = "战争",
        targetPinyin = "zhànzhēng",
        correctAnswer = "zhanzheng",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "g", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "战争"
    ),
    Exercise(
        id = "u250_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医护 人员 始终 战斗 在 救死扶伤 的 一线",
        targetPinyin = "Yīhù rényuán shǐzhōng zhàndòu zài jiùsǐfúshāng de yíxiàn",
        targetTranslation = "Tenaga medis selalu berjuang di garis depan menyelamatkan nyawa.",
        options = listOf(
            "Tenaga medis selalu berjuang di garis depan menyelamatkan nyawa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tenaga medis selalu berjuang di garis depan menyelamatkan nyawa.",
        audioToSpeak = "医护人员始终战斗在救死扶伤的一线。"
    ),
    Exercise(
        id = "u250_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他战胜 了 内心 的 紧张 顺利 完成 演讲",
        targetPinyin = "Tāzhànshèng le nèixīn de jǐnzhāng shùnlì wánchéng yǎnjiǎng",
        targetTranslation = "Dia mengatasi rasa gugupnya dan menyelesaikan pidato dengan lancar.",
        options = listOf(
            "Dia mengatasi rasa gugupnya dan menyelesaikan pidato dengan lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia mengatasi rasa gugupnya dan menyelesaikan pidato dengan lancar.",
        audioToSpeak = "他战胜了内心的紧张顺利完成演讲。"
    ),
    Exercise(
        id = "u250_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医护 人员 始终 战斗 在 救死扶伤 的 一线",
        targetPinyin = "Yīhù rényuán shǐzhōng zhàndòu zài jiùsǐfúshāng de yíxiàn",
        targetTranslation = "Tenaga medis selalu berjuang di garis depan menyelamatkan nyawa.",
        sentenceWithBlank = "Arti dari 「战斗」 adalah ________.",
        options = listOf("lembut", "bertempur", "harmonis", "perdamaian"),
        correctAnswer = "bertempur",
        audioToSpeak = "医护人员始终战斗在救死扶伤的一线。"
    ),
    Exercise(
        id = "u250_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tenaga medis selalu berjuang di garis depan menyelamatkan nyawa.",
        targetHanzi = "医护 人员 始终 战斗 在 救死扶伤 的 一线",
        targetPinyin = "Yīhù rényuán shǐzhōng zhàndòu zài jiùsǐfúshāng de yíxiàn",
        wordChips = listOf("在:zài", "医护:Yīhù", "人员:rényuán", "战斗:zhàndòu", "救死扶伤:jiùsǐfúshāng", "一线:yíxiàn", "的:de", "始终:shǐzhōng"),
        correctAnswer = "医护,人员,始终,战斗,在,救死扶伤,的,一线",
        illustrationRes = 0,
        audioToSpeak = "医护人员始终战斗在救死扶伤的一线。"
    ),
    Exercise(
        id = "u250_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia mengatasi rasa gugupnya dan menyelesaikan pidato dengan lancar.",
        targetHanzi = "他战胜 了 内心 的 紧张 顺利 完成 演讲",
        targetPinyin = "Tāzhànshèng le nèixīn de jǐnzhāng shùnlì wánchéng yǎnjiǎng",
        wordChips = listOf("完成:wánchéng", "紧张:jǐnzhāng", "了:le", "的:de", "他战胜:Tāzhànshèng", "内心:nèixīn", "演讲:yǎnjiǎng", "顺利:shùnlì"),
        correctAnswer = "他战胜,了,内心,的,紧张,顺利,完成,演讲",
        audioToSpeak = "他战胜了内心的紧张顺利完成演讲。"
    )
)
