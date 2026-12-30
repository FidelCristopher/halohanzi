package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 4: Siang Hari & Bangun Tidur
 * Kosakata: 白天 (báitiān), 起床 (qǐchuáng)
 */

val bab5Stage4Part1Exercises = listOf(
    Exercise(
        id = "u5_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "白天我在公司上班",
        targetPinyin = "Báitiān wǒ zài gōngsī shàngbān",
        targetTranslation = "Siang hari saya bekerja di kantor.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公司:gōngsī", "在:zài", "白天:Báitiān", "上班:shàngbān", "我:wǒ"),
        correctAnswer = "白天,我,在,公司,上班",
        audioToSpeak = "白天我在公司上班。"
    ),
    Exercise(
        id = "u5_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你几点起床",
        targetPinyin = "Nǐ jǐ diǎn qǐchuáng",
        targetTranslation = "Kamu bangun tidur pukul berapa?",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:Nǐ", "点:diǎn", "起床:qǐchuáng", "几:jǐ"),
        correctAnswer = "你,几,点,起床",
        audioToSpeak = "你几点起床。"
    ),
    Exercise(
        id = "u5_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "白天我在公司上班",
        targetPinyin = "Báitiān wǒ zài gōngsī shàngbān",
        targetTranslation = "Siang hari saya bekerja di kantor.",
        sentenceWithBlank = "____ 我 在 公司 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("白天:Báitiān", "上班:shàngbān", "公司:gōngsī", "在:zài"),
        correctAnswer = "白天,上班",
        audioToSpeak = "白天我在公司上班。"
    ),
    Exercise(
        id = "u5_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你几点起床",
        targetPinyin = "Nǐ jǐ diǎn qǐchuáng",
        targetTranslation = "Kamu bangun tidur pukul berapa?",
        sentenceWithBlank = "____ 几 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "起床:qǐchuáng", "点:diǎn", "几:jǐ"),
        correctAnswer = "你,起床",
        audioToSpeak = "你几点起床。"
    ),
    Exercise(
        id = "u5_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白天",
        targetPinyin = "báitiān",
        targetTranslation = "siang hari",
        correctAnswer = "siang hari",
        audioToSpeak = "白天",
        pictureOptions = listOf(
            PictureOption("u5_s4_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u5_s4_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u5_s4_p1_p1_1", "siang hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s4_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u5_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起床",
        targetPinyin = "qǐchuáng",
        targetTranslation = "bangun tidur",
        correctAnswer = "bangun tidur",
        audioToSpeak = "起床",
        pictureOptions = listOf(
            PictureOption("u5_s4_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u5_s4_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u5_s4_p1_p2_1", "bangun tidur", "", R.drawable.art_action_sleep, true),
            PictureOption("u5_s4_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u5_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s4_p1_q3_pc1_opt3", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s4_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u5_s4_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u5_s4_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u5_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s4_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u5_s4_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u5_s4_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u5_s4_p1_q3_pc2_opt2", "pagi / awal", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u5_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s4_p1_q3_1", "白天", "báitiān", "siang hari"),
            MatchPairItem("u5_s4_p1_q3_2", "起床", "qǐchuáng", "bangun tidur"),
            MatchPairItem("u5_s4_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s4_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siang hari",
        sentenceWithBlank = "白天 (________)",
        targetHanzi = "白天",
        targetPinyin = "báitiān",
        correctAnswer = "baitian",
        keyboardKeys = listOf("b", "a", "i", "t", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "白天"
    ),
    Exercise(
        id = "u5_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangun tidur",
        sentenceWithBlank = "起床 (________)",
        targetHanzi = "起床",
        targetPinyin = "qǐchuáng",
        correctAnswer = "qichuang",
        keyboardKeys = listOf("q", "i", "c", "h", "u", "a", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "起床"
    ),
    Exercise(
        id = "u5_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "白天 我 在 公司 上班",
        targetPinyin = "Báitiān wǒ zài gōngsī shàngbān",
        targetTranslation = "Siang hari saya bekerja di kantor.",
        options = listOf(
            "Siang hari saya bekerja di kantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang hari saya bekerja di kantor.",
        audioToSpeak = "白天我在公司上班。"
    ),
    Exercise(
        id = "u5_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 几 点 起床",
        targetPinyin = "Nǐ jǐ diǎn qǐchuáng",
        targetTranslation = "Kamu bangun tidur pukul berapa?",
        options = listOf(
            "Kamu bangun tidur pukul berapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu bangun tidur pukul berapa?",
        audioToSpeak = "你几点起床。"
    ),
    Exercise(
        id = "u5_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "白天 我 在 公司 上班",
        targetPinyin = "Báitiān wǒ zài gōngsī shàngbān",
        targetTranslation = "Siang hari saya bekerja di kantor.",
        sentenceWithBlank = "________ saya bekerja di kantor.",
        options = listOf("pagi menjelang siang", "pagi", "pagi hari", "siang hari"),
        correctAnswer = "siang hari",
        audioToSpeak = "白天我在公司上班。"
    ),
    Exercise(
        id = "u5_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siang hari saya bekerja di kantor.",
        targetHanzi = "白天 我 在 公司 上班",
        targetPinyin = "Báitiān wǒ zài gōngsī shàngbān",
        wordChips = listOf("公司:gōngsī", "在:zài", "白天:Báitiān", "上班:shàngbān", "我:wǒ"),
        correctAnswer = "白天,我,在,公司,上班",
        illustrationRes = 0,
        audioToSpeak = "白天我在公司上班。"
    ),
    Exercise(
        id = "u5_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamu bangun tidur pukul berapa?",
        targetHanzi = "你 几 点 起床",
        targetPinyin = "Nǐ jǐ diǎn qǐchuáng",
        wordChips = listOf("你:Nǐ", "点:diǎn", "起床:qǐchuáng", "几:jǐ"),
        correctAnswer = "你,几,点,起床",
        audioToSpeak = "你几点起床。"
    )
)

val bab5Stage4Part2Exercises = listOf(
    Exercise(
        id = "u5_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白天",
        targetPinyin = "báitiān",
        targetTranslation = "siang hari",
        correctAnswer = "siang hari",
        audioToSpeak = "白天",
        pictureOptions = listOf(
            PictureOption("u5_s4_p2_p1_1", "siang hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s4_p2_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u5_s4_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u5_s4_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u5_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起床",
        targetPinyin = "qǐchuáng",
        targetTranslation = "bangun tidur",
        correctAnswer = "bangun tidur",
        audioToSpeak = "起床",
        pictureOptions = listOf(
            PictureOption("u5_s4_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u5_s4_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u5_s4_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s4_p2_p2_1", "bangun tidur", "", R.drawable.art_action_sleep, true)
        )
    ),
    Exercise(
        id = "u5_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s4_p2_q3_pc1_opt3", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u5_s4_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u5_s4_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u5_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s4_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u5_s4_p2_q3_pc2_opt1", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s4_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u5_s4_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u5_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s4_p2_q3_1", "白天", "báitiān", "siang hari"),
            MatchPairItem("u5_s4_p2_q3_2", "起床", "qǐchuáng", "bangun tidur"),
            MatchPairItem("u5_s4_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s4_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siang hari",
        sentenceWithBlank = "白天 (________)",
        targetHanzi = "白天",
        targetPinyin = "báitiān",
        correctAnswer = "baitian",
        keyboardKeys = listOf("b", "a", "i", "t", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "白天"
    ),
    Exercise(
        id = "u5_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangun tidur",
        sentenceWithBlank = "起床 (________)",
        targetHanzi = "起床",
        targetPinyin = "qǐchuáng",
        correctAnswer = "qichuang",
        keyboardKeys = listOf("q", "i", "c", "h", "u", "a", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "起床"
    ),
    Exercise(
        id = "u5_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 平时 早上 六点 半 起床",
        targetPinyin = "Wǒ píngshí zǎoshang liùdiǎn bàn qǐchuáng",
        targetTranslation = "Saya biasanya bangun pukul setengah tujuh pagi.",
        options = listOf(
            "Saya biasanya bangun pukul setengah tujuh pagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya biasanya bangun pukul setengah tujuh pagi.",
        audioToSpeak = "我平时早上六点半起床。"
    ),
    Exercise(
        id = "u5_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "白天 很 暖和 晚上 有点儿 冷",
        targetPinyin = "Báitiān hěn nuǎnhuo wǎnshang yǒudiǎnr lěng",
        targetTranslation = "Siang hari cukup hangat, malam hari agak dingin.",
        options = listOf(
            "Siang hari cukup hangat, malam hari agak dingin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang hari cukup hangat, malam hari agak dingin.",
        audioToSpeak = "白天很暖和晚上有点儿冷。"
    ),
    Exercise(
        id = "u5_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 平时 早上 六点 半 起床",
        targetPinyin = "Wǒ píngshí zǎoshang liùdiǎn bàn qǐchuáng",
        targetTranslation = "Saya biasanya bangun pukul setengah tujuh pagi.",
        sentenceWithBlank = "Arti dari 「白天」 adalah ________.",
        options = listOf("siang hari", "pagi hari", "pagi menjelang siang", "pagi"),
        correctAnswer = "siang hari",
        audioToSpeak = "我平时早上六点半起床。"
    ),
    Exercise(
        id = "u5_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya biasanya bangun pukul setengah tujuh pagi.",
        targetHanzi = "我 平时 早上 六点 半 起床",
        targetPinyin = "Wǒ píngshí zǎoshang liùdiǎn bàn qǐchuáng",
        wordChips = listOf("平时:píngshí", "早上:zǎoshang", "起床:qǐchuáng", "我:Wǒ", "六点:liùdiǎn", "半:bàn"),
        correctAnswer = "我,平时,早上,六点,半,起床",
        illustrationRes = 0,
        audioToSpeak = "我平时早上六点半起床。"
    ),
    Exercise(
        id = "u5_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siang hari cukup hangat, malam hari agak dingin.",
        targetHanzi = "白天 很 暖和 晚上 有点儿 冷",
        targetPinyin = "Báitiān hěn nuǎnhuo wǎnshang yǒudiǎnr lěng",
        wordChips = listOf("暖和:nuǎnhuo", "有点儿:yǒudiǎnr", "冷:lěng", "白天:Báitiān", "晚上:wǎnshang", "很:hěn"),
        correctAnswer = "白天,很,暖和,晚上,有点儿,冷",
        audioToSpeak = "白天很暖和晚上有点儿冷。"
    )
)
