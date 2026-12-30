package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 1: Gembira, Sedih & Marah
 * Kosakata: 开心 (kāixīn), 难过 (nánguò), 生气 (shēngqì)
 */

val bab51Stage1Part1Exercises = listOf(
    Exercise(
        id = "u51_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天见到老朋友真开心",
        targetPinyin = "Jīntiān jiàndàolǎo péngyou zhēn kāixīn",
        targetTranslation = "Hari ini bertemu teman lama sungguh gembira.",
        dialogueSpeakerText = "别生气有话好好说",
        dialogueSpeakerPinyin = "Bié shēngqì yǒuhuà hǎohāo shuō",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "见到老:jiàndàolǎo", "真:zhēn", "朋友:péngyou", "开心:kāixīn"),
        correctAnswer = "今天,见到老,朋友,真,开心",
        audioToSpeak = "今天见到老朋友真开心。"
    ),
    Exercise(
        id = "u51_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别生气有话好好说",
        targetPinyin = "Bié shēngqì yǒuhuà hǎohāo shuō",
        targetTranslation = "Jangan marah, ada masalah bicarakan baik-baik.",
        dialogueSpeakerText = "今天见到老朋友真开心",
        dialogueSpeakerPinyin = "Jīntiān jiàndàolǎo péngyou zhēn kāixīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("说:shuō", "好好:hǎohāo", "别:Bié", "生气:shēngqì", "有话:yǒuhuà"),
        correctAnswer = "别,生气,有话,好好,说",
        audioToSpeak = "别生气有话好好说。"
    ),
    Exercise(
        id = "u51_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天见到老朋友真开心",
        targetPinyin = "Jīntiān jiàndàolǎo péngyou zhēn kāixīn",
        targetTranslation = "Hari ini bertemu teman lama sungguh gembira.",
        sentenceWithBlank = "____ 见到老 朋友 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "开心:kāixīn", "见到老:jiàndàolǎo", "真:zhēn"),
        correctAnswer = "今天,开心",
        audioToSpeak = "今天见到老朋友真开心。"
    ),
    Exercise(
        id = "u51_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别生气有话好好说",
        targetPinyin = "Bié shēngqì yǒuhuà hǎohāo shuō",
        targetTranslation = "Jangan marah, ada masalah bicarakan baik-baik.",
        sentenceWithBlank = "____ 生气 有话 好好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "说:shuō", "好好:hǎohāo", "生气:shēngqì"),
        correctAnswer = "别,说",
        audioToSpeak = "别生气有话好好说。"
    ),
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
            PictureOption("u51_s1_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u51_s1_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u51_s1_p1_p1_1", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s1_p1_p1_4", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u51_s1_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u51_s1_p1_p2_1", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s1_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u51_s1_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u51_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生气",
        targetPinyin = "shēngqì",
        targetTranslation = "marah / gusar",
        correctAnswer = "marah / gusar",
        audioToSpeak = "生气",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u51_s1_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s1_p1_q3_pc1_opt4", "marah / gusar", "", R.drawable.art_mod_wrong, true),
            PictureOption("u51_s1_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u51_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        targetTranslation = "cemas tergesa",
        correctAnswer = "cemas tergesa",
        audioToSpeak = "着急",
        pictureOptions = listOf(
            PictureOption("u51_s1_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u51_s1_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u51_s1_p1_q3_pc2_opt2", "cemas tergesa", "", R.drawable.art_emotion_worry, true),
            PictureOption("u51_s1_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false)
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
        sentenceWithBlank = "Hari ini bertemu teman lama sungguh ________.",
        options = listOf("cemas tergesa", "marah", "sedih", "gembira"),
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
        wordChips = listOf("今天:Jīntiān", "见到老:jiàndàolǎo", "真:zhēn", "朋友:péngyou", "开心:kāixīn"),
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
        wordChips = listOf("说:shuō", "好好:hǎohāo", "别:Bié", "生气:shēngqì", "有话:yǒuhuà"),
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
            PictureOption("u51_s1_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u51_s1_p2_p1_1", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s1_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u51_s1_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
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
            PictureOption("u51_s1_p2_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u51_s1_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u51_s1_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s1_p2_p2_1", "marah / gusar", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u51_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u51_s1_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u51_s1_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u51_s1_p2_q3_pc1_opt3", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true)
        )
    ),
    Exercise(
        id = "u51_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        targetTranslation = "cemas tergesa",
        correctAnswer = "cemas tergesa",
        audioToSpeak = "着急",
        pictureOptions = listOf(
            PictureOption("u51_s1_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s1_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u51_s1_p2_q3_pc2_opt2", "cemas tergesa", "", R.drawable.art_emotion_worry, true),
            PictureOption("u51_s1_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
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
        sentenceWithBlank = "________ saat hasil ujian kurang baik itu wajar, atur hati dan semangat lagi nanti.",
        options = listOf("gembira", "cemas tergesa", "sedih", "marah"),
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
        wordChips = listOf("考好心里:kǎohǎoxīnlǐ", "下次再:xiàcìzài", "难过很正常:nánguòhěnzhèngcháng", "考试没:Kǎoshìméi", "加油:jiāyóu", "调整好心态:tiáozhěnghǎoxīntài"),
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
        wordChips = listOf("遇到烦心事先:Yùdàofánxīnshìxiān", "深呼吸:shēnhūxī", "解决:jiějué", "生气冷静:shēngqìlěngjìng", "别冲动:biéchōngdòng", "下来才好:xiàláicáihǎo"),
        correctAnswer = "遇到烦心事先,深呼吸,别冲动,生气冷静,下来才好,解决",
        audioToSpeak = "遇到烦心事先深呼吸别冲动生气冷静下来才好解决。"
    )
)
