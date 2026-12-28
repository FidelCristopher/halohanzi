package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 1: Gembira, Sedih & Marah
 * Kosakata: 开心 (kāixīn), 难过 (nánguò), 生气 (shēngqì)
 */

val bab51Stage1Part1Exercises = listOf(
    Exercise(
        id = "u51_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_p1_1", "gembira / bahagia", "", R.drawable.art_tour_travel, true),
            PictureOption("u51_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u51_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u51_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u51_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_p2_1", "sedih / duka", "", R.drawable.art_two_friends, true),
            PictureOption("u51_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u51_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u51_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u51_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p1_q3_1", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s1_p1_q3_2", "难过", "nánguò", "sedih / duka"),
            MatchPairItem("u51_s1_p1_q3_3", "生气", "shēngqì", "marah / gusar"),
            MatchPairItem("u51_s1_p1_q3_4", "着急", "zháojí", "cemas tergesa")
        )
    ),
    Exercise(
        id = "u51_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gembira / bahagia",
        sentenceWithBlank = "开心 (________)",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        correctAnswer = "kaixin",
        keyboardKeys = listOf("k", "a", "i", "x", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "开心"
    ),
    Exercise(
        id = "u51_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / duka",
        sentenceWithBlank = "难过 (________)",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        correctAnswer = "nanguo",
        keyboardKeys = listOf("n", "a", "g", "u", "o", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "难过"
    ),
    Exercise(
        id = "u51_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 见到老 朋友 真 开心",
        targetPinyin = "Jīntiān jiàndàolǎo péngyou zhēn kāixīn",
        targetTranslation = "Hari ini bertemu teman lama sungguh gembira.",
        options = listOf(
            "Hari ini bertemu teman lama sungguh gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini bertemu teman lama sungguh gembira.",
        audioToSpeak = "今天见到老朋友真开心。"
    ),
    Exercise(
        id = "u51_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 生气 有话 好好 说",
        targetPinyin = "Bié shēngqì yǒuhuà hǎohāo shuō",
        targetTranslation = "Jangan marah, ada masalah bicarakan baik-baik.",
        options = listOf(
            "Jangan marah, ada masalah bicarakan baik-baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan marah, ada masalah bicarakan baik-baik.",
        audioToSpeak = "别生气有话好好说。"
    ),
    Exercise(
        id = "u51_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 见到老 朋友 真 开心",
        targetPinyin = "Jīntiān jiàndàolǎo péngyou zhēn kāixīn",
        targetTranslation = "Hari ini bertemu teman lama sungguh gembira.",
        sentenceWithBlank = "Hari ini bertemu teman lama sungguh gembira. (arti 开心 = ________)",
        options = listOf("gembira", "sedih", "marah", "cemas tergesa"),
        correctAnswer = "gembira",
        audioToSpeak = "今天见到老朋友真开心。"
    ),
    Exercise(
        id = "u51_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini bertemu teman lama sungguh gembira.",
        targetHanzi = "今天 见到老 朋友 真 开心",
        targetPinyin = "Jīntiān jiàndàolǎo péngyou zhēn kāixīn",
        wordChips = listOf("今天:Jīntiān", "见到老:jiàndàolǎo", "朋友:péngyou", "真:zhēn", "开心:kāixīn"),
        correctAnswer = "今天,见到老,朋友,真,开心",
        illustrationRes = 0,
        audioToSpeak = "今天见到老朋友真开心。"
    ),
    Exercise(
        id = "u51_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan marah, ada masalah bicarakan baik-baik.",
        targetHanzi = "别 生气 有话 好好 说",
        targetPinyin = "Bié shēngqì yǒuhuà hǎohāo shuō",
        wordChips = listOf("别:Bié", "生气:shēngqì", "有话:yǒuhuà", "好好:hǎohāo", "说:shuō"),
        correctAnswer = "别,生气,有话,好好,说",
        audioToSpeak = "别生气有话好好说。"
    )
)

val bab51Stage1Part2Exercises = listOf(
    Exercise(
        id = "u51_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_p1_1", "sedih / duka", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u51_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u51_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u51_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u51_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        targetTranslation = "marah / gusar",
        correctAnswer = "marah / gusar",
        audioToSpeak = "生气",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_p2_1", "marah / gusar", "", R.drawable.art_work_clipboard, true),
            PictureOption("u51_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u51_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u51_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u51_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s1_p2_q3_1", "难过", "nánguò", "sedih / duka"),
            MatchPairItem("u51_s1_p2_q3_2", "生气", "shēngqì", "marah / gusar"),
            MatchPairItem("u51_s1_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s1_p2_q3_4", "着急", "zháojí", "cemas tergesa")
        )
    ),
    Exercise(
        id = "u51_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / duka",
        sentenceWithBlank = "难过 (________)",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        correctAnswer = "nanguo",
        keyboardKeys = listOf("n", "a", "g", "u", "o", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "难过"
    ),
    Exercise(
        id = "u51_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "marah / gusar",
        sentenceWithBlank = "生气 (________)",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        correctAnswer = "shengqi",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "q", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生气"
    ),
    Exercise(
        id = "u51_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考试没 考好心里 难过很正常 调整好心态 下次再 加油",
        targetPinyin = "Kǎoshìméi kǎohǎoxīnlǐ nánguòhěnzhèngcháng tiáozhěnghǎoxīntài xiàcìzài jiāyóu",
        targetTranslation = "Sedih saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti.",
        options = listOf(
            "Sedih saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sedih saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti.",
        audioToSpeak = "考试没考好心里难过很正常调整好心态下次再加油。"
    ),
    Exercise(
        id = "u51_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到烦心事先 深呼吸 别冲动 生气冷静 下来才好 解决",
        targetPinyin = "Yùdàofánxīnshìxiān shēnhūxī biéchōngdòng shēngqìlěngjìng xiàláicáihǎo jiějué",
        targetTranslation = "Menghadapi hal menjengkelkan tarik napas dulu, jangan cepat marah agar mudah diatasi.",
        options = listOf(
            "Menghadapi hal menjengkelkan tarik napas dulu, jangan cepat marah agar mudah diatasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghadapi hal menjengkelkan tarik napas dulu, jangan cepat marah agar mudah diatasi.",
        audioToSpeak = "遇到烦心事先深呼吸别冲动生气冷静下来才好解决。"
    ),
    Exercise(
        id = "u51_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "考试没 考好心里 难过很正常 调整好心态 下次再 加油",
        targetPinyin = "Kǎoshìméi kǎohǎoxīnlǐ nánguòhěnzhèngcháng tiáozhěnghǎoxīntài xiàcìzài jiāyóu",
        targetTranslation = "Sedih saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti.",
        sentenceWithBlank = "Sedih saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti. (arti 难过 = ________)",
        options = listOf("sedih", "gembira", "marah", "cemas tergesa"),
        correctAnswer = "sedih",
        audioToSpeak = "考试没考好心里难过很正常调整好心态下次再加油。"
    ),
    Exercise(
        id = "u51_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sedih saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti.",
        targetHanzi = "考试没 考好心里 难过很正常 调整好心态 下次再 加油",
        targetPinyin = "Kǎoshìméi kǎohǎoxīnlǐ nánguòhěnzhèngcháng tiáozhěnghǎoxīntài xiàcìzài jiāyóu",
        wordChips = listOf("考试没:Kǎoshìméi", "考好心里:kǎohǎoxīnlǐ", "难过很正常:nánguòhěnzhèngcháng", "调整好心态:tiáozhěnghǎoxīntài", "下次再:xiàcìzài", "加油:jiāyóu"),
        correctAnswer = "考试没,考好心里,难过很正常,调整好心态,下次再,加油",
        illustrationRes = 0,
        audioToSpeak = "考试没考好心里难过很正常调整好心态下次再加油。"
    ),
    Exercise(
        id = "u51_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menghadapi hal menjengkelkan tarik napas dulu, jangan cepat marah agar mudah diatasi.",
        targetHanzi = "遇到烦心事先 深呼吸 别冲动 生气冷静 下来才好 解决",
        targetPinyin = "Yùdàofánxīnshìxiān shēnhūxī biéchōngdòng shēngqìlěngjìng xiàláicáihǎo jiějué",
        wordChips = listOf("遇到烦心事先:Yùdàofánxīnshìxiān", "深呼吸:shēnhūxī", "别冲动:biéchōngdòng", "生气冷静:shēngqìlěngjìng", "下来才好:xiàláicáihǎo", "解决:jiějué"),
        correctAnswer = "遇到烦心事先,深呼吸,别冲动,生气冷静,下来才好,解决",
        audioToSpeak = "遇到烦心事先深呼吸别冲动生气冷静下来才好解决。"
    )
)
