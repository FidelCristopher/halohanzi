package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 261 - Stage 5: Menunda Jadwal, Piket & Teliti Melayani
 * Kosakata: 延期 (yánqī), 值班 (zhíbān), 周到 (zhōudào)
 */

val bab261Stage5Part1Exercises = listOf(
    Exercise(
        id = "u261_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "因为下大雨户外音乐节决定延期举行",
        targetPinyin = "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng",
        targetTranslation = "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
        dialogueSpeakerText = "今晚轮到我在医院急诊科值班",
        dialogueSpeakerPinyin = "Jīnwǎn lúndào wǒ zài yīyuàn jízhěnkē zhíbān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("因为:Yīnwèi", "延期:yánqī", "音乐节:yīnyuèjié", "决定:juédìng", "举行:jǔxíng", "下大雨:xiàdàyǔ", "户外:hùwài"),
        correctAnswer = "因为,下大雨,户外,音乐节,决定,延期,举行",
        audioToSpeak = "因为下大雨户外音乐节决定延期举行。"
    ),
    Exercise(
        id = "u261_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚轮到我在医院急诊科值班",
        targetPinyin = "Jīnwǎn lúndào wǒ zài yīyuàn jízhěnkē zhíbān",
        targetTranslation = "Malam ini giliran saya bertugas jaga di UGD rumah sakit.",
        dialogueSpeakerText = "因为下大雨户外音乐节决定延期举行",
        dialogueSpeakerPinyin = "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("值班:zhíbān", "在:zài", "医院:yīyuàn", "急诊科:jízhěnkē", "今晚:Jīnwǎn", "轮到:lúndào", "我:wǒ"),
        correctAnswer = "今晚,轮到,我,在,医院,急诊科,值班",
        audioToSpeak = "今晚轮到我在医院急诊科值班。"
    ),
    Exercise(
        id = "u261_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "因为下大雨户外音乐节决定延期举行",
        targetPinyin = "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng",
        targetTranslation = "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
        sentenceWithBlank = "____ 下大雨 户外 音乐节 决定 延期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("因为:Yīnwèi", "举行:jǔxíng", "延期:yánqī", "音乐节:yīnyuèjié"),
        correctAnswer = "因为,举行",
        audioToSpeak = "因为下大雨户外音乐节决定延期举行。"
    ),
    Exercise(
        id = "u261_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚轮到我在医院急诊科值班",
        targetPinyin = "Jīnwǎn lúndào wǒ zài yīyuàn jízhěnkē zhíbān",
        targetTranslation = "Malam ini giliran saya bertugas jaga di UGD rumah sakit.",
        sentenceWithBlank = "____ 轮到 我 在 医院 急诊科 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "值班:zhíbān", "在:zài", "医院:yīyuàn"),
        correctAnswer = "今晚,值班",
        audioToSpeak = "今晚轮到我在医院急诊科值班。"
    ),
    Exercise(
        id = "u261_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延期",
        targetPinyin = "yánqī",
        targetTranslation = "ditunda / diperpanjang",
        correctAnswer = "ditunda / diperpanjang",
        audioToSpeak = "延期",
        pictureOptions = listOf(
            PictureOption("u261_s5_p1_p1_1", "ditunda / diperpanjang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u261_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u261_s5_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u261_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u261_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值班",
        targetPinyin = "zhíbān",
        targetTranslation = "bertugas piket / jaga",
        correctAnswer = "bertugas piket / jaga",
        audioToSpeak = "值班",
        pictureOptions = listOf(
            PictureOption("u261_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u261_s5_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u261_s5_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u261_s5_p1_p2_1", "bertugas piket / jaga", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u261_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s5_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u261_s5_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u261_s5_p1_q3_pc1_opt1", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s5_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u261_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s5_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u261_s5_p1_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u261_s5_p1_q3_pc2_opt2", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s5_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u261_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s5_p1_q3_1", "延期", "yánqī", "ditunda / diperpanjang"),
            MatchPairItem("u261_s5_p1_q3_2", "值班", "zhíbān", "bertugas piket / jaga"),
            MatchPairItem("u261_s5_p1_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s5_p1_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ditunda / diperpanjang",
        sentenceWithBlank = "延期 (________)",
        targetHanzi = "延期",
        targetPinyin = "yánqī",
        correctAnswer = "yanqi",
        keyboardKeys = listOf("y", "a", "n", "q", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "延期"
    ),
    Exercise(
        id = "u261_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertugas piket / jaga",
        sentenceWithBlank = "值班 (________)",
        targetHanzi = "值班",
        targetPinyin = "zhíbān",
        correctAnswer = "zhiban",
        keyboardKeys = listOf("z", "h", "i", "b", "a", "n", "e", "o", "u", "d", "g", "j"),
        audioToSpeak = "值班"
    ),
    Exercise(
        id = "u261_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 下大雨 户外 音乐节 决定 延期 举行",
        targetPinyin = "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng",
        targetTranslation = "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
        options = listOf(
            "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
        audioToSpeak = "因为下大雨户外音乐节决定延期举行。"
    ),
    Exercise(
        id = "u261_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 轮到 我 在 医院 急诊科 值班",
        targetPinyin = "Jīnwǎn lúndào wǒ zài yīyuàn jízhěnkē zhíbān",
        targetTranslation = "Malam ini giliran saya bertugas jaga di UGD rumah sakit.",
        options = listOf(
            "Malam ini giliran saya bertugas jaga di UGD rumah sakit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam ini giliran saya bertugas jaga di UGD rumah sakit.",
        audioToSpeak = "今晚轮到我在医院急诊科值班。"
    ),
    Exercise(
        id = "u261_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "因为 下大雨 户外 音乐节 决定 延期 举行",
        targetPinyin = "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng",
        targetTranslation = "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
        sentenceWithBlank = "Karena hujan deras, festival musik luar ruangan diputuskan ________.",
        options = listOf("membayangkan", "ditunda", "alur pemikiran", "konsep"),
        correctAnswer = "ditunda",
        audioToSpeak = "因为下大雨户外音乐节决定延期举行。"
    ),
    Exercise(
        id = "u261_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena hujan deras, festival musik luar ruangan diputuskan ditunda.",
        targetHanzi = "因为 下大雨 户外 音乐节 决定 延期 举行",
        targetPinyin = "Yīnwèi xiàdàyǔ hùwài yīnyuèjié juédìng yánqī jǔxíng",
        wordChips = listOf("因为:Yīnwèi", "延期:yánqī", "音乐节:yīnyuèjié", "决定:juédìng", "举行:jǔxíng", "下大雨:xiàdàyǔ", "户外:hùwài"),
        correctAnswer = "因为,下大雨,户外,音乐节,决定,延期,举行",
        illustrationRes = 0,
        audioToSpeak = "因为下大雨户外音乐节决定延期举行。"
    ),
    Exercise(
        id = "u261_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam ini giliran saya bertugas jaga di UGD rumah sakit.",
        targetHanzi = "今晚 轮到 我 在 医院 急诊科 值班",
        targetPinyin = "Jīnwǎn lúndào wǒ zài yīyuàn jízhěnkē zhíbān",
        wordChips = listOf("值班:zhíbān", "在:zài", "医院:yīyuàn", "急诊科:jízhěnkē", "今晚:Jīnwǎn", "轮到:lúndào", "我:wǒ"),
        correctAnswer = "今晚,轮到,我,在,医院,急诊科,值班",
        audioToSpeak = "今晚轮到我在医院急诊科值班。"
    )
)

val bab261Stage5Part2Exercises = listOf(
    Exercise(
        id = "u261_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "值班",
        targetPinyin = "zhíbān",
        targetTranslation = "bertugas piket / jaga",
        correctAnswer = "bertugas piket / jaga",
        audioToSpeak = "值班",
        pictureOptions = listOf(
            PictureOption("u261_s5_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u261_s5_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u261_s5_p2_p1_1", "bertugas piket / jaga", "", R.drawable.art_tour_travel, true),
            PictureOption("u261_s5_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u261_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周到",
        targetPinyin = "zhōudào",
        targetTranslation = "penuh perhatian / teliti",
        correctAnswer = "penuh perhatian / teliti",
        audioToSpeak = "周到",
        pictureOptions = listOf(
            PictureOption("u261_s5_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u261_s5_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u261_s5_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u261_s5_p2_p2_1", "penuh perhatian / teliti", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u261_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理念",
        targetPinyin = "lǐniàn",
        targetTranslation = "konsep / prinsip",
        correctAnswer = "konsep / prinsip",
        audioToSpeak = "理念",
        pictureOptions = listOf(
            PictureOption("u261_s5_p2_q3_pc1_opt3", "konsep / prinsip", "", R.drawable.art_action_think, true),
            PictureOption("u261_s5_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u261_s5_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u261_s5_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u261_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "思路",
        targetPinyin = "sīlù",
        targetTranslation = "alur pemikiran",
        correctAnswer = "alur pemikiran",
        audioToSpeak = "思路",
        pictureOptions = listOf(
            PictureOption("u261_s5_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u261_s5_p2_q3_pc2_opt1", "alur pemikiran", "", R.drawable.art_edu_study, true),
            PictureOption("u261_s5_p2_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u261_s5_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u261_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u261_s5_p2_q3_1", "值班", "zhíbān", "bertugas piket / jaga"),
            MatchPairItem("u261_s5_p2_q3_2", "周到", "zhōudào", "penuh perhatian / teliti"),
            MatchPairItem("u261_s5_p2_q3_3", "理念", "lǐniàn", "konsep / prinsip"),
            MatchPairItem("u261_s5_p2_q3_4", "思路", "sīlù", "alur pemikiran")
        )
    ),
    Exercise(
        id = "u261_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertugas piket / jaga",
        sentenceWithBlank = "值班 (________)",
        targetHanzi = "值班",
        targetPinyin = "zhíbān",
        correctAnswer = "zhiban",
        keyboardKeys = listOf("z", "h", "i", "b", "a", "n", "e", "o", "u", "d", "g", "j"),
        audioToSpeak = "值班"
    ),
    Exercise(
        id = "u261_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penuh perhatian / teliti",
        sentenceWithBlank = "周到 (________)",
        targetHanzi = "周到",
        targetPinyin = "zhōudào",
        correctAnswer = "zhoudao",
        keyboardKeys = listOf("z", "h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "周到"
    ),
    Exercise(
        id = "u261_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 酒店 的 服务 非常 周到 让人 宾至如归",
        targetPinyin = "Zhèjiā jiǔdiàn de fúwù fēicháng zhōudào ràngrén bīnzhìrúguī",
        targetTranslation = "Layanan hotel ini sangat penuh perhatian membuat tamu merasa nyaman.",
        options = listOf(
            "Layanan hotel ini sangat penuh perhatian membuat tamu merasa nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Layanan hotel ini sangat penuh perhatian membuat tamu merasa nyaman.",
        audioToSpeak = "这家酒店的服务非常周到让人宾至如归。"
    ),
    Exercise(
        id = "u261_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 考虑 问题 总是 这么 细致 周到",
        targetPinyin = "Nǐ kǎolǜ wèntí zǒngshì zhème xìzhì zhōudào",
        targetTranslation = "Kamu selalu memikirkan segala hal dengan sangat teliti dan matang.",
        options = listOf(
            "Kamu selalu memikirkan segala hal dengan sangat teliti dan matang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu selalu memikirkan segala hal dengan sangat teliti dan matang.",
        audioToSpeak = "你考虑问题总是这么细致周到。"
    ),
    Exercise(
        id = "u261_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 酒店 的 服务 非常 周到 让人 宾至如归",
        targetPinyin = "Zhèjiā jiǔdiàn de fúwù fēicháng zhōudào ràngrén bīnzhìrúguī",
        targetTranslation = "Layanan hotel ini sangat penuh perhatian membuat tamu merasa nyaman.",
        sentenceWithBlank = "Arti dari 「值班」 adalah ________.",
        options = listOf("bertugas piket", "alur pemikiran", "konsep", "membayangkan"),
        correctAnswer = "bertugas piket",
        audioToSpeak = "这家酒店的服务非常周到让人宾至如归。"
    ),
    Exercise(
        id = "u261_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Layanan hotel ini sangat penuh perhatian membuat tamu merasa nyaman.",
        targetHanzi = "这家 酒店 的 服务 非常 周到 让人 宾至如归",
        targetPinyin = "Zhèjiā jiǔdiàn de fúwù fēicháng zhōudào ràngrén bīnzhìrúguī",
        wordChips = listOf("服务:fúwù", "的:de", "周到:zhōudào", "酒店:jiǔdiàn", "让人:ràngrén", "这家:Zhèjiā", "宾至如归:bīnzhìrúguī", "非常:fēicháng"),
        correctAnswer = "这家,酒店,的,服务,非常,周到,让人,宾至如归",
        illustrationRes = 0,
        audioToSpeak = "这家酒店的服务非常周到让人宾至如归。"
    ),
    Exercise(
        id = "u261_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamu selalu memikirkan segala hal dengan sangat teliti dan matang.",
        targetHanzi = "你 考虑 问题 总是 这么 细致 周到",
        targetPinyin = "Nǐ kǎolǜ wèntí zǒngshì zhème xìzhì zhōudào",
        wordChips = listOf("考虑:kǎolǜ", "细致:xìzhì", "这么:zhème", "你:Nǐ", "总是:zǒngshì", "问题:wèntí", "周到:zhōudào"),
        correctAnswer = "你,考虑,问题,总是,这么,细致,周到",
        audioToSpeak = "你考虑问题总是这么细致周到。"
    )
)
