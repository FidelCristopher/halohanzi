package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 3: Membatasi, Batas Maksimal & Terbatas Pada
 * Kosakata: 限 (xiàn), 限度 (xiàndù), 限于 (xiànyú)
 */

val bab268Stage3Part1Exercises = listOf(
    Exercise(
        id = "u268_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款特价咖啡每人限购两杯",
        targetPinyin = "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi",
        targetTranslation = "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
        dialogueSpeakerText = "任何事情都有限度凡事要懂得适可而止",
        dialogueSpeakerPinyin = "Rènhé shìqing dōuyǒu xiàndù fánshì yào dǒngde shìkě'érzhǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这款:Zhèkuǎn", "两杯:liǎngbēi", "特价:tèjià", "每人:měirén", "限:xiàn", "购:gòu", "咖啡:kāfēi"),
        correctAnswer = "这款,特价,咖啡,每人,限,购,两杯",
        audioToSpeak = "这款特价咖啡每人限购两杯。"
    ),
    Exercise(
        id = "u268_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "任何事情都有限度凡事要懂得适可而止",
        targetPinyin = "Rènhé shìqing dōuyǒu xiàndù fánshì yào dǒngde shìkě'érzhǐ",
        targetTranslation = "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti.",
        dialogueSpeakerText = "这款特价咖啡每人限购两杯",
        dialogueSpeakerPinyin = "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("限度:xiàndù", "适可而止:shìkě'érzhǐ", "任何:Rènhé", "懂得:dǒngde", "事情:shìqing", "凡事:fánshì", "要:yào", "都有:dōuyǒu"),
        correctAnswer = "任何,事情,都有,限度,凡事,要,懂得,适可而止",
        audioToSpeak = "任何事情都有限度凡事要懂得适可而止。"
    ),
    Exercise(
        id = "u268_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款特价咖啡每人限购两杯",
        targetPinyin = "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi",
        targetTranslation = "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
        sentenceWithBlank = "____ 特价 咖啡 每人 限 购 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "两杯:liǎngbēi", "特价:tèjià", "每人:měirén"),
        correctAnswer = "这款,两杯",
        audioToSpeak = "这款特价咖啡每人限购两杯。"
    ),
    Exercise(
        id = "u268_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "任何事情都有限度凡事要懂得适可而止",
        targetPinyin = "Rènhé shìqing dōuyǒu xiàndù fánshì yào dǒngde shìkě'érzhǐ",
        targetTranslation = "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti.",
        sentenceWithBlank = "____ 事情 都有 限度 凡事 要 懂得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("任何:Rènhé", "适可而止:shìkě'érzhǐ", "限度:xiàndù", "懂得:dǒngde"),
        correctAnswer = "任何,适可而止",
        audioToSpeak = "任何事情都有限度凡事要懂得适可而止。"
    ),
    Exercise(
        id = "u268_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限",
        targetPinyin = "xiàn",
        targetTranslation = "membatasi / kuota",
        correctAnswer = "membatasi / kuota",
        audioToSpeak = "限",
        pictureOptions = listOf(
            PictureOption("u268_s3_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u268_s3_p1_p1_1", "membatasi / kuota", "", R.drawable.art_mod_wrong, true),
            PictureOption("u268_s3_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u268_s3_p1_p1_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u268_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限度",
        targetPinyin = "xiàndù",
        targetTranslation = "batas maksimal",
        correctAnswer = "batas maksimal",
        audioToSpeak = "限度",
        pictureOptions = listOf(
            PictureOption("u268_s3_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s3_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u268_s3_p1_p2_1", "batas maksimal", "", R.drawable.art_pos_up, true),
            PictureOption("u268_s3_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u268_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s3_p1_q3_pc1_opt1", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s3_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u268_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u268_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u268_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s3_p1_q3_pc2_opt2", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s3_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u268_s3_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u268_s3_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u268_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s3_p1_q3_1", "限", "xiàn", "membatasi / kuota"),
            MatchPairItem("u268_s3_p1_q3_2", "限度", "xiàndù", "batas maksimal"),
            MatchPairItem("u268_s3_p1_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s3_p1_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membatasi / kuota",
        sentenceWithBlank = "限 (________)",
        targetHanzi = "限",
        targetPinyin = "xiàn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "限"
    ),
    Exercise(
        id = "u268_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batas maksimal",
        sentenceWithBlank = "限度 (________)",
        targetHanzi = "限度",
        targetPinyin = "xiàndù",
        correctAnswer = "xiandu",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "u", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "限度"
    ),
    Exercise(
        id = "u268_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 特价 咖啡 每人 限 购 两杯",
        targetPinyin = "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi",
        targetTranslation = "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
        options = listOf(
            "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
        audioToSpeak = "这款特价咖啡每人限购两杯。"
    ),
    Exercise(
        id = "u268_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 事情 都有 限度 凡事 要 懂得 适可而止",
        targetPinyin = "Rènhé shìqing dōuyǒu xiàndù fánshì yào dǒngde shìkě'érzhǐ",
        targetTranslation = "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti.",
        options = listOf(
            "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti.",
        audioToSpeak = "任何事情都有限度凡事要懂得适可而止。"
    ),
    Exercise(
        id = "u268_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这款 特价 咖啡 每人 限 购 两杯",
        targetPinyin = "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi",
        targetTranslation = "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
        sentenceWithBlank = "Arti dari 「限」 adalah ________.",
        options = listOf("ekstrem", "hebat", "sangat amat", "membatasi"),
        correctAnswer = "membatasi",
        audioToSpeak = "这款特价咖啡每人限购两杯。"
    ),
    Exercise(
        id = "u268_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kopi promo ini dibatasi pembelian maksimal dua gelas per orang.",
        targetHanzi = "这款 特价 咖啡 每人 限 购 两杯",
        targetPinyin = "Zhèkuǎn tèjià kāfēi měirén xiàn gòu liǎngbēi",
        wordChips = listOf("这款:Zhèkuǎn", "两杯:liǎngbēi", "特价:tèjià", "每人:měirén", "限:xiàn", "购:gòu", "咖啡:kāfēi"),
        correctAnswer = "这款,特价,咖啡,每人,限,购,两杯",
        illustrationRes = 0,
        audioToSpeak = "这款特价咖啡每人限购两杯。"
    ),
    Exercise(
        id = "u268_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Segala sesuatu ada batasnya, kita harus tahu kapan berhenti.",
        targetHanzi = "任何 事情 都有 限度 凡事 要 懂得 适可而止",
        targetPinyin = "Rènhé shìqing dōuyǒu xiàndù fánshì yào dǒngde shìkě'érzhǐ",
        wordChips = listOf("限度:xiàndù", "适可而止:shìkě'érzhǐ", "任何:Rènhé", "懂得:dǒngde", "事情:shìqing", "凡事:fánshì", "要:yào", "都有:dōuyǒu"),
        correctAnswer = "任何,事情,都有,限度,凡事,要,懂得,适可而止",
        audioToSpeak = "任何事情都有限度凡事要懂得适可而止。"
    )
)

val bab268Stage3Part2Exercises = listOf(
    Exercise(
        id = "u268_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限度",
        targetPinyin = "xiàndù",
        targetTranslation = "batas maksimal",
        correctAnswer = "batas maksimal",
        audioToSpeak = "限度",
        pictureOptions = listOf(
            PictureOption("u268_s3_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s3_p2_p1_1", "batas maksimal", "", R.drawable.art_pos_up, true),
            PictureOption("u268_s3_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u268_s3_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u268_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "限于",
        targetPinyin = "xiànyú",
        targetTranslation = "terbatas pada",
        correctAnswer = "terbatas pada",
        audioToSpeak = "限于",
        pictureOptions = listOf(
            PictureOption("u268_s3_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s3_p2_p2_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u268_s3_p2_p2_1", "terbatas pada", "", R.drawable.art_pos_up, true),
            PictureOption("u268_s3_p2_p2_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u268_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s3_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u268_s3_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u268_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u268_s3_p2_q3_pc1_opt1", "sangat amat", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u268_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s3_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u268_s3_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u268_s3_p2_q3_pc2_opt3", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s3_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u268_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s3_p2_q3_1", "限度", "xiàndù", "batas maksimal"),
            MatchPairItem("u268_s3_p2_q3_2", "限于", "xiànyú", "terbatas pada"),
            MatchPairItem("u268_s3_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s3_p2_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batas maksimal",
        sentenceWithBlank = "限度 (________)",
        targetHanzi = "限度",
        targetPinyin = "xiàndù",
        correctAnswer = "xiandu",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "u", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "限度"
    ),
    Exercise(
        id = "u268_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbatas pada",
        sentenceWithBlank = "限于 (________)",
        targetHanzi = "限于",
        targetPinyin = "xiànyú",
        correctAnswer = "xianyu",
        keyboardKeys = listOf("x", "i", "a", "n", "y", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "限于"
    ),
    Exercise(
        id = "u268_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "限于 时间 关系 今天 我们先 讨论 到 这里",
        targetPinyin = "Xiànyú shíjiān guānxi jīntiān wǒmenxiān tǎolùn dào zhèlǐ",
        targetTranslation = "Karena keterbatasan waktu, hari ini diskusi kita cukup sampai di sini.",
        options = listOf(
            "Karena keterbatasan waktu, hari ini diskusi kita cukup sampai di sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena keterbatasan waktu, hari ini diskusi kita cukup sampai di sini.",
        audioToSpeak = "限于时间关系今天我们先讨论到这里。"
    ),
    Exercise(
        id = "u268_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 在 各自 能力 限度 内 互相 帮忙",
        targetPinyin = "Dàjiā zài gèzì nénglì xiàndù nèi hùxiāng bāngmáng",
        targetTranslation = "Semua saling membantu sesuai batas kemampuan masing-masing.",
        options = listOf(
            "Semua saling membantu sesuai batas kemampuan masing-masing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua saling membantu sesuai batas kemampuan masing-masing.",
        audioToSpeak = "大家在各自能力限度内互相帮忙。"
    ),
    Exercise(
        id = "u268_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "限于 时间 关系 今天 我们先 讨论 到 这里",
        targetPinyin = "Xiànyú shíjiān guānxi jīntiān wǒmenxiān tǎolùn dào zhèlǐ",
        targetTranslation = "Karena keterbatasan waktu, hari ini diskusi kita cukup sampai di sini.",
        sentenceWithBlank = "Arti dari 「限度」 adalah ________.",
        options = listOf("sangat amat", "ekstrem", "batas maksimal", "hebat"),
        correctAnswer = "batas maksimal",
        audioToSpeak = "限于时间关系今天我们先讨论到这里。"
    ),
    Exercise(
        id = "u268_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena keterbatasan waktu, hari ini diskusi kita cukup sampai di sini.",
        targetHanzi = "限于 时间 关系 今天 我们先 讨论 到 这里",
        targetPinyin = "Xiànyú shíjiān guānxi jīntiān wǒmenxiān tǎolùn dào zhèlǐ",
        wordChips = listOf("讨论:tǎolùn", "时间:shíjiān", "限于:Xiànyú", "关系:guānxi", "这里:zhèlǐ", "我们先:wǒmenxiān", "到:dào", "今天:jīntiān"),
        correctAnswer = "限于,时间,关系,今天,我们先,讨论,到,这里",
        illustrationRes = 0,
        audioToSpeak = "限于时间关系今天我们先讨论到这里。"
    ),
    Exercise(
        id = "u268_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua saling membantu sesuai batas kemampuan masing-masing.",
        targetHanzi = "大家 在 各自 能力 限度 内 互相 帮忙",
        targetPinyin = "Dàjiā zài gèzì nénglì xiàndù nèi hùxiāng bāngmáng",
        wordChips = listOf("在:zài", "互相:hùxiāng", "能力:nénglì", "帮忙:bāngmáng", "大家:Dàjiā", "各自:gèzì", "限度:xiàndù", "内:nèi"),
        correctAnswer = "大家,在,各自,能力,限度,内,互相,帮忙",
        audioToSpeak = "大家在各自能力限度内互相帮忙。"
    )
)
