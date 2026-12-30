package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 2: Jaminan, Memberikan & Melanggar Aturan
 * Kosakata: 保障 (bǎozhàng), 给予 (jǐyǔ), 违规 (wéiguī)
 */

val bab242Stage2Part1Exercises = listOf(
    Exercise(
        id = "u242_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "完善的制度能保障消费者权益",
        targetPinyin = "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì",
        targetTranslation = "Sistem yang baik dapat menjamin hak-hak konsumen.",
        dialogueSpeakerText = "感谢老师在学习上给予我很多帮助",
        dialogueSpeakerPinyin = "Gǎnxiè lǎoshī zài xuéxíshàng jǐyǔ wǒ hěnduō bāngzhù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("保障:bǎozhàng", "完善:Wánshàn", "权益:quányì", "的:de", "制度:zhìdù", "消费者:xiāofèizhě", "能:néng"),
        correctAnswer = "完善,的,制度,能,保障,消费者,权益",
        audioToSpeak = "完善的制度能保障消费者权益。"
    ),
    Exercise(
        id = "u242_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "感谢老师在学习上给予我很多帮助",
        targetPinyin = "Gǎnxiè lǎoshī zài xuéxíshàng jǐyǔ wǒ hěnduō bāngzhù",
        targetTranslation = "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar.",
        dialogueSpeakerText = "完善的制度能保障消费者权益",
        dialogueSpeakerPinyin = "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师:lǎoshī", "给予:jǐyǔ", "帮助:bāngzhù", "很多:hěnduō", "感谢:Gǎnxiè", "学习上:xuéxíshàng", "我:wǒ", "在:zài"),
        correctAnswer = "感谢,老师,在,学习上,给予,我,很多,帮助",
        audioToSpeak = "感谢老师在学习上给予我很多帮助。"
    ),
    Exercise(
        id = "u242_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "完善的制度能保障消费者权益",
        targetPinyin = "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì",
        targetTranslation = "Sistem yang baik dapat menjamin hak-hak konsumen.",
        sentenceWithBlank = "____ 的 制度 能 保障 消费者 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("完善:Wánshàn", "权益:quányì", "保障:bǎozhàng", "的:de"),
        correctAnswer = "完善,权益",
        audioToSpeak = "完善的制度能保障消费者权益。"
    ),
    Exercise(
        id = "u242_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "感谢老师在学习上给予我很多帮助",
        targetPinyin = "Gǎnxiè lǎoshī zài xuéxíshàng jǐyǔ wǒ hěnduō bāngzhù",
        targetTranslation = "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar.",
        sentenceWithBlank = "____ 老师 在 学习上 给予 我 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("感谢:Gǎnxiè", "帮助:bāngzhù", "老师:lǎoshī", "给予:jǐyǔ"),
        correctAnswer = "感谢,帮助",
        audioToSpeak = "感谢老师在学习上给予我很多帮助。"
    ),
    Exercise(
        id = "u242_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保障",
        targetPinyin = "bǎozhàng",
        targetTranslation = "menjamin / perlindungan",
        correctAnswer = "menjamin / perlindungan",
        audioToSpeak = "保障",
        pictureOptions = listOf(
            PictureOption("u242_s2_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u242_s2_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u242_s2_p1_p1_1", "menjamin / perlindungan", "", R.drawable.art_law_police_station, true),
            PictureOption("u242_s2_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u242_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "给予",
        targetPinyin = "jǐyǔ",
        targetTranslation = "memberikan",
        correctAnswer = "memberikan",
        audioToSpeak = "给予",
        pictureOptions = listOf(
            PictureOption("u242_s2_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s2_p1_p2_1", "memberikan", "", R.drawable.art_etq_gift, true),
            PictureOption("u242_s2_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u242_s2_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u242_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s2_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u242_s2_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u242_s2_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u242_s2_p1_q3_pc1_opt4", "bernegosiasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s2_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u242_s2_p1_q3_pc2_opt2", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s2_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u242_s2_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u242_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s2_p1_q3_1", "保障", "bǎozhàng", "menjamin / perlindungan"),
            MatchPairItem("u242_s2_p1_q3_2", "给予", "jǐyǔ", "memberikan"),
            MatchPairItem("u242_s2_p1_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s2_p1_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjamin / perlindungan",
        sentenceWithBlank = "保障 (________)",
        targetHanzi = "保障",
        targetPinyin = "bǎozhàng",
        correctAnswer = "baozhang",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "n", "g", "e", "i", "u", "d", "j"),
        audioToSpeak = "保障"
    ),
    Exercise(
        id = "u242_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberikan",
        sentenceWithBlank = "给予 (________)",
        targetHanzi = "给予",
        targetPinyin = "jǐyǔ",
        correctAnswer = "jiyu",
        keyboardKeys = listOf("j", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "给予"
    ),
    Exercise(
        id = "u242_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "完善 的 制度 能 保障 消费者 权益",
        targetPinyin = "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì",
        targetTranslation = "Sistem yang baik dapat menjamin hak-hak konsumen.",
        options = listOf(
            "Sistem yang baik dapat menjamin hak-hak konsumen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sistem yang baik dapat menjamin hak-hak konsumen.",
        audioToSpeak = "完善的制度能保障消费者权益。"
    ),
    Exercise(
        id = "u242_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感谢 老师 在 学习上 给予 我 很多 帮助",
        targetPinyin = "Gǎnxiè lǎoshī zài xuéxíshàng jǐyǔ wǒ hěnduō bāngzhù",
        targetTranslation = "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar.",
        options = listOf(
            "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar.",
        audioToSpeak = "感谢老师在学习上给予我很多帮助。"
    ),
    Exercise(
        id = "u242_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "完善 的 制度 能 保障 消费者 权益",
        targetPinyin = "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì",
        targetTranslation = "Sistem yang baik dapat menjamin hak-hak konsumen.",
        sentenceWithBlank = "Sistem yang baik dapat ________ hak-hak konsumen.",
        options = listOf("membicarakan", "menjamin", "bernegosiasi", "wawancara"),
        correctAnswer = "menjamin",
        audioToSpeak = "完善的制度能保障消费者权益。"
    ),
    Exercise(
        id = "u242_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sistem yang baik dapat menjamin hak-hak konsumen.",
        targetHanzi = "完善 的 制度 能 保障 消费者 权益",
        targetPinyin = "Wánshàn de zhìdù néng bǎozhàng xiāofèizhě quányì",
        wordChips = listOf("保障:bǎozhàng", "完善:Wánshàn", "权益:quányì", "的:de", "制度:zhìdù", "消费者:xiāofèizhě", "能:néng"),
        correctAnswer = "完善,的,制度,能,保障,消费者,权益",
        illustrationRes = 0,
        audioToSpeak = "完善的制度能保障消费者权益。"
    ),
    Exercise(
        id = "u242_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih kepada guru yang memberi saya banyak bantuan dalam belajar.",
        targetHanzi = "感谢 老师 在 学习上 给予 我 很多 帮助",
        targetPinyin = "Gǎnxiè lǎoshī zài xuéxíshàng jǐyǔ wǒ hěnduō bāngzhù",
        wordChips = listOf("老师:lǎoshī", "给予:jǐyǔ", "帮助:bāngzhù", "很多:hěnduō", "感谢:Gǎnxiè", "学习上:xuéxíshàng", "我:wǒ", "在:zài"),
        correctAnswer = "感谢,老师,在,学习上,给予,我,很多,帮助",
        audioToSpeak = "感谢老师在学习上给予我很多帮助。"
    )
)

val bab242Stage2Part2Exercises = listOf(
    Exercise(
        id = "u242_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "给予",
        targetPinyin = "jǐyǔ",
        targetTranslation = "memberikan",
        correctAnswer = "memberikan",
        audioToSpeak = "给予",
        pictureOptions = listOf(
            PictureOption("u242_s2_p2_p1_1", "memberikan", "", R.drawable.art_etq_gift, true),
            PictureOption("u242_s2_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s2_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u242_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u242_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "违规",
        targetPinyin = "wéiguī",
        targetTranslation = "melanggar aturan",
        correctAnswer = "melanggar aturan",
        audioToSpeak = "违规",
        pictureOptions = listOf(
            PictureOption("u242_s2_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u242_s2_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u242_s2_p2_p2_1", "melanggar aturan", "", R.drawable.art_law_court, true),
            PictureOption("u242_s2_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u242_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s2_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u242_s2_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u242_s2_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u242_s2_p2_q3_pc1_opt3", "bernegosiasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s2_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u242_s2_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s2_p2_q3_pc2_opt2", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s2_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u242_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s2_p2_q3_1", "给予", "jǐyǔ", "memberikan"),
            MatchPairItem("u242_s2_p2_q3_2", "违规", "wéiguī", "melanggar aturan"),
            MatchPairItem("u242_s2_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s2_p2_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberikan",
        sentenceWithBlank = "给予 (________)",
        targetHanzi = "给予",
        targetPinyin = "jǐyǔ",
        correctAnswer = "jiyu",
        keyboardKeys = listOf("j", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "给予"
    ),
    Exercise(
        id = "u242_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melanggar aturan",
        sentenceWithBlank = "违规 (________)",
        targetHanzi = "违规",
        targetPinyin = "wéiguī",
        correctAnswer = "weigui",
        keyboardKeys = listOf("w", "e", "i", "g", "u", "a", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "违规"
    ),
    Exercise(
        id = "u242_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 路边 违规 停车 会 被 贴 罚单",
        targetPinyin = "Zài lùbiān wéiguī tíngchē huì bèi tiē fádān",
        targetTranslation = "Parkir melanggar aturan di pinggir jalan akan kena surat tilang.",
        options = listOf(
            "Parkir melanggar aturan di pinggir jalan akan kena surat tilang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Parkir melanggar aturan di pinggir jalan akan kena surat tilang.",
        audioToSpeak = "在路边违规停车会被贴罚单。"
    ),
    Exercise(
        id = "u242_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "充足 的 睡眠 是 健康 生活 的 保障",
        targetPinyin = "Chōngzú de shuìmián shì jiànkāng shēnghuó de bǎozhàng",
        targetTranslation = "Tidur yang cukup adalah jaminan hidup sehat.",
        options = listOf(
            "Tidur yang cukup adalah jaminan hidup sehat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidur yang cukup adalah jaminan hidup sehat.",
        audioToSpeak = "充足的睡眠是健康生活的保障。"
    ),
    Exercise(
        id = "u242_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在 路边 违规 停车 会 被 贴 罚单",
        targetPinyin = "Zài lùbiān wéiguī tíngchē huì bèi tiē fádān",
        targetTranslation = "Parkir melanggar aturan di pinggir jalan akan kena surat tilang.",
        sentenceWithBlank = "Arti dari 「给予」 adalah ________.",
        options = listOf("bernegosiasi", "membicarakan", "memberikan", "wawancara"),
        correctAnswer = "memberikan",
        audioToSpeak = "在路边违规停车会被贴罚单。"
    ),
    Exercise(
        id = "u242_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Parkir melanggar aturan di pinggir jalan akan kena surat tilang.",
        targetHanzi = "在 路边 违规 停车 会 被 贴 罚单",
        targetPinyin = "Zài lùbiān wéiguī tíngchē huì bèi tiē fádān",
        wordChips = listOf("会:huì", "在:Zài", "贴:tiē", "路边:lùbiān", "停车:tíngchē", "违规:wéiguī", "罚单:fádān", "被:bèi"),
        correctAnswer = "在,路边,违规,停车,会,被,贴,罚单",
        illustrationRes = 0,
        audioToSpeak = "在路边违规停车会被贴罚单。"
    ),
    Exercise(
        id = "u242_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidur yang cukup adalah jaminan hidup sehat.",
        targetHanzi = "充足 的 睡眠 是 健康 生活 的 保障",
        targetPinyin = "Chōngzú de shuìmián shì jiànkāng shēnghuó de bǎozhàng",
        wordChips = listOf("生活:shēnghuó", "充足:Chōngzú", "是:shì", "的:de", "健康:jiànkāng", "睡眠:shuìmián", "保障:bǎozhàng", "的:de"),
        correctAnswer = "充足,的,睡眠,是,健康,生活,的,保障",
        audioToSpeak = "充足的睡眠是健康生活的保障。"
    )
)
