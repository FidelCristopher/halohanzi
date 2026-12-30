package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 5: Pesimis, Memperberat & Meraih
 * Kosakata: 悲观 (bēiguān), 加重 (jiāzhòng), 夺取 (duóqǔ)
 */

val bab271Stage5Part1Exercises = listOf(
    Exercise(
        id = "u271_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到困难别太悲观办法总比困难多",
        targetPinyin = "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō",
        targetTranslation = "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
        dialogueSpeakerText = "感冒了要多休息熬夜会加重病情",
        dialogueSpeakerPinyin = "Gǎnmào leyào duō xiūxi áoyè huì jiāzhòng bìngqíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("困难:kùnnan", "困难:kùnnan", "悲观:bēiguān", "多:duō", "遇到:Yùdào", "总比:zǒngbǐ", "别太:biétài", "办法:bànfǎ"),
        correctAnswer = "遇到,困难,别太,悲观,办法,总比,困难,多",
        audioToSpeak = "遇到困难别太悲观办法总比困难多。"
    ),
    Exercise(
        id = "u271_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "感冒了要多休息熬夜会加重病情",
        targetPinyin = "Gǎnmào leyào duō xiūxi áoyè huì jiāzhòng bìngqíng",
        targetTranslation = "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit.",
        dialogueSpeakerText = "遇到困难别太悲观办法总比困难多",
        dialogueSpeakerPinyin = "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō",
        dialogueBlankIsFirst = false,
        wordChips = listOf("感冒:Gǎnmào", "熬夜:áoyè", "加重:jiāzhòng", "多:duō", "病情:bìngqíng", "会:huì", "了要:leyào", "休息:xiūxi"),
        correctAnswer = "感冒,了要,多,休息,熬夜,会,加重,病情",
        audioToSpeak = "感冒了要多休息熬夜会加重病情。"
    ),
    Exercise(
        id = "u271_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到困难别太悲观办法总比困难多",
        targetPinyin = "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō",
        targetTranslation = "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
        sentenceWithBlank = "____ 困难 别太 悲观 办法 总比 困难 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "多:duō", "困难:kùnnan", "悲观:bēiguān"),
        correctAnswer = "遇到,多",
        audioToSpeak = "遇到困难别太悲观办法总比困难多。"
    ),
    Exercise(
        id = "u271_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "感冒了要多休息熬夜会加重病情",
        targetPinyin = "Gǎnmào leyào duō xiūxi áoyè huì jiāzhòng bìngqíng",
        targetTranslation = "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit.",
        sentenceWithBlank = "____ 了要 多 休息 熬夜 会 加重 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("感冒:Gǎnmào", "病情:bìngqíng", "熬夜:áoyè", "加重:jiāzhòng"),
        correctAnswer = "感冒,病情",
        audioToSpeak = "感冒了要多休息熬夜会加重病情。"
    ),
    Exercise(
        id = "u271_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悲观",
        targetPinyin = "bēiguān",
        targetTranslation = "pesimis",
        correctAnswer = "pesimis",
        audioToSpeak = "悲观",
        pictureOptions = listOf(
            PictureOption("u271_s5_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u271_s5_p1_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u271_s5_p1_p1_1", "pesimis", "", R.drawable.art_expr_sigh, true),
            PictureOption("u271_s5_p1_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u271_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加重",
        targetPinyin = "jiāzhòng",
        targetTranslation = "memperberat / makin parah",
        correctAnswer = "memperberat / makin parah",
        audioToSpeak = "加重",
        pictureOptions = listOf(
            PictureOption("u271_s5_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u271_s5_p1_p2_1", "memperberat / makin parah", "", R.drawable.art_pos_up, true),
            PictureOption("u271_s5_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u271_s5_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u271_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s5_p1_q3_pc1_opt2", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s5_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u271_s5_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u271_s5_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u271_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s5_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u271_s5_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u271_s5_p1_q3_pc2_opt2", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s5_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u271_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s5_p1_q3_1", "悲观", "bēiguān", "pesimis"),
            MatchPairItem("u271_s5_p1_q3_2", "加重", "jiāzhòng", "memperberat / makin parah"),
            MatchPairItem("u271_s5_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s5_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesimis",
        sentenceWithBlank = "悲观 (________)",
        targetHanzi = "悲观",
        targetPinyin = "bēiguān",
        correctAnswer = "beiguan",
        keyboardKeys = listOf("b", "e", "i", "g", "u", "a", "n", "o", "d", "h", "j", "l"),
        audioToSpeak = "悲观"
    ),
    Exercise(
        id = "u271_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperberat / makin parah",
        sentenceWithBlank = "加重 (________)",
        targetHanzi = "加重",
        targetPinyin = "jiāzhòng",
        correctAnswer = "jiazhong",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "o", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "加重"
    ),
    Exercise(
        id = "u271_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 困难 别太 悲观 办法 总比 困难 多",
        targetPinyin = "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō",
        targetTranslation = "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
        options = listOf(
            "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
        audioToSpeak = "遇到困难别太悲观办法总比困难多。"
    ),
    Exercise(
        id = "u271_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感冒 了要 多 休息 熬夜 会 加重 病情",
        targetPinyin = "Gǎnmào leyào duō xiūxi áoyè huì jiāzhòng bìngqíng",
        targetTranslation = "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit.",
        options = listOf(
            "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit.",
        audioToSpeak = "感冒了要多休息熬夜会加重病情。"
    ),
    Exercise(
        id = "u271_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到 困难 别太 悲观 办法 总比 困难 多",
        targetPinyin = "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō",
        targetTranslation = "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
        sentenceWithBlank = "Saat menemui kesulitan jangan terlalu ________, selalu ada jalan keluar.",
        options = listOf("poin utama", "unsur penting", "pesimis", "menimbang"),
        correctAnswer = "pesimis",
        audioToSpeak = "遇到困难别太悲观办法总比困难多。"
    ),
    Exercise(
        id = "u271_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menemui kesulitan jangan terlalu pesimis, selalu ada jalan keluar.",
        targetHanzi = "遇到 困难 别太 悲观 办法 总比 困难 多",
        targetPinyin = "Yùdào kùnnan biétài bēiguān bànfǎ zǒngbǐ kùnnan duō",
        wordChips = listOf("困难:kùnnan", "困难:kùnnan", "悲观:bēiguān", "多:duō", "遇到:Yùdào", "总比:zǒngbǐ", "别太:biétài", "办法:bànfǎ"),
        correctAnswer = "遇到,困难,别太,悲观,办法,总比,困难,多",
        illustrationRes = 0,
        audioToSpeak = "遇到困难别太悲观办法总比困难多。"
    ),
    Exercise(
        id = "u271_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalau sedang flu banyaklah istirahat, begadang akan memperparah sakit.",
        targetHanzi = "感冒 了要 多 休息 熬夜 会 加重 病情",
        targetPinyin = "Gǎnmào leyào duō xiūxi áoyè huì jiāzhòng bìngqíng",
        wordChips = listOf("感冒:Gǎnmào", "熬夜:áoyè", "加重:jiāzhòng", "多:duō", "病情:bìngqíng", "会:huì", "了要:leyào", "休息:xiūxi"),
        correctAnswer = "感冒,了要,多,休息,熬夜,会,加重,病情",
        audioToSpeak = "感冒了要多休息熬夜会加重病情。"
    )
)

val bab271Stage5Part2Exercises = listOf(
    Exercise(
        id = "u271_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加重",
        targetPinyin = "jiāzhòng",
        targetTranslation = "memperberat / makin parah",
        correctAnswer = "memperberat / makin parah",
        audioToSpeak = "加重",
        pictureOptions = listOf(
            PictureOption("u271_s5_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u271_s5_p2_p1_1", "memperberat / makin parah", "", R.drawable.art_pos_up, true),
            PictureOption("u271_s5_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u271_s5_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u271_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夺取",
        targetPinyin = "duóqǔ",
        targetTranslation = "meraih / merebut",
        correctAnswer = "meraih / merebut",
        audioToSpeak = "夺取",
        pictureOptions = listOf(
            PictureOption("u271_s5_p2_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u271_s5_p2_p2_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u271_s5_p2_p2_2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u271_s5_p2_p2_1", "meraih / merebut", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u271_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s5_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u271_s5_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u271_s5_p2_q3_pc1_opt2", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s5_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u271_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s5_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u271_s5_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u271_s5_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u271_s5_p2_q3_pc2_opt2", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u271_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s5_p2_q3_1", "加重", "jiāzhòng", "memperberat / makin parah"),
            MatchPairItem("u271_s5_p2_q3_2", "夺取", "duóqǔ", "meraih / merebut"),
            MatchPairItem("u271_s5_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s5_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperberat / makin parah",
        sentenceWithBlank = "加重 (________)",
        targetHanzi = "加重",
        targetPinyin = "jiāzhòng",
        correctAnswer = "jiazhong",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "o", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "加重"
    ),
    Exercise(
        id = "u271_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih / merebut",
        sentenceWithBlank = "夺取 (________)",
        targetHanzi = "夺取",
        targetPinyin = "duóqǔ",
        correctAnswer = "duoqu",
        keyboardKeys = listOf("d", "u", "o", "q", "a", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "夺取"
    ),
    Exercise(
        id = "u271_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "球队 团结 拼搏 最终 夺取 了 本赛季 冠军",
        targetPinyin = "Qiúduì tuánjié pīnbó zuìzhōng duóqǔ le běnsàijì guànjūn",
        targetTranslation = "Tim berjuang kompak dan akhirnya meraih gelar juara musim ini.",
        options = listOf(
            "Tim berjuang kompak dan akhirnya meraih gelar juara musim ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim berjuang kompak dan akhirnya meraih gelar juara musim ini.",
        audioToSpeak = "球队团结拼搏最终夺取了本赛季冠军。"
    ),
    Exercise(
        id = "u271_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 乐观 心态 不要 为 小事 感到 悲观",
        targetPinyin = "Bǎochí lèguān xīntài búyào wèi xiǎoshì gǎndào bēiguān",
        targetTranslation = "Jaga sikap optimis, jangan merasa pesimis karena hal kecil.",
        options = listOf(
            "Jaga sikap optimis, jangan merasa pesimis karena hal kecil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jaga sikap optimis, jangan merasa pesimis karena hal kecil.",
        audioToSpeak = "保持乐观心态不要为小事感到悲观。"
    ),
    Exercise(
        id = "u271_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "球队 团结 拼搏 最终 夺取 了 本赛季 冠军",
        targetPinyin = "Qiúduì tuánjié pīnbó zuìzhōng duóqǔ le běnsàijì guànjūn",
        targetTranslation = "Tim berjuang kompak dan akhirnya meraih gelar juara musim ini.",
        sentenceWithBlank = "Arti dari 「加重」 adalah ________.",
        options = listOf("poin utama", "memperberat", "menimbang", "unsur penting"),
        correctAnswer = "memperberat",
        audioToSpeak = "球队团结拼搏最终夺取了本赛季冠军。"
    ),
    Exercise(
        id = "u271_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim berjuang kompak dan akhirnya meraih gelar juara musim ini.",
        targetHanzi = "球队 团结 拼搏 最终 夺取 了 本赛季 冠军",
        targetPinyin = "Qiúduì tuánjié pīnbó zuìzhōng duóqǔ le běnsàijì guànjūn",
        wordChips = listOf("最终:zuìzhōng", "球队:Qiúduì", "团结:tuánjié", "夺取:duóqǔ", "本赛季:běnsàijì", "拼搏:pīnbó", "了:le", "冠军:guànjūn"),
        correctAnswer = "球队,团结,拼搏,最终,夺取,了,本赛季,冠军",
        illustrationRes = 0,
        audioToSpeak = "球队团结拼搏最终夺取了本赛季冠军。"
    ),
    Exercise(
        id = "u271_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jaga sikap optimis, jangan merasa pesimis karena hal kecil.",
        targetHanzi = "保持 乐观 心态 不要 为 小事 感到 悲观",
        targetPinyin = "Bǎochí lèguān xīntài búyào wèi xiǎoshì gǎndào bēiguān",
        wordChips = listOf("心态:xīntài", "悲观:bēiguān", "乐观:lèguān", "感到:gǎndào", "为:wèi", "小事:xiǎoshì", "保持:Bǎochí", "不要:búyào"),
        correctAnswer = "保持,乐观,心态,不要,为,小事,感到,悲观",
        audioToSpeak = "保持乐观心态不要为小事感到悲观。"
    )
)
