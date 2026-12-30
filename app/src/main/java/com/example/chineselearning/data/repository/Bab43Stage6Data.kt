package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 6: Memperhatikan, Tentang & Berkaitan
 * Kosakata: 关注 (guānzhù), 关于 (guānyú), 有关 (yǒuguān)
 */

val bab43Stage6Part1Exercises = listOf(
    Exercise(
        id = "u43_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家很关注环保问题",
        targetPinyin = "Dàjiā hěn guānzhù huánbǎo wèntí",
        targetTranslation = "Semua orang sangat memperhatikan isu lingkungan.",
        dialogueSpeakerText = "这本书是关于历史的",
        dialogueSpeakerPinyin = "Zhèběn shūshì guānyú lìshǐ de",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "问题:wèntí", "关注:guānzhù", "环保:huánbǎo", "大家:Dàjiā"),
        correctAnswer = "大家,很,关注,环保,问题",
        audioToSpeak = "大家很关注环保问题。"
    ),
    Exercise(
        id = "u43_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书是关于历史的",
        targetPinyin = "Zhèběn shūshì guānyú lìshǐ de",
        targetTranslation = "Buku ini adalah tentang sejarah.",
        dialogueSpeakerText = "大家很关注环保问题",
        dialogueSpeakerPinyin = "Dàjiā hěn guānzhù huánbǎo wèntí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("关于:guānyú", "历史:lìshǐ", "的:de", "书是:shūshì", "这本:Zhèběn"),
        correctAnswer = "这本,书是,关于,历史,的",
        audioToSpeak = "这本书是关于历史的。"
    ),
    Exercise(
        id = "u43_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家很关注环保问题",
        targetPinyin = "Dàjiā hěn guānzhù huánbǎo wèntí",
        targetTranslation = "Semua orang sangat memperhatikan isu lingkungan.",
        sentenceWithBlank = "____ 很 关注 环保 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "问题:wèntí", "很:hěn", "关注:guānzhù"),
        correctAnswer = "大家,问题",
        audioToSpeak = "大家很关注环保问题。"
    ),
    Exercise(
        id = "u43_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书是关于历史的",
        targetPinyin = "Zhèběn shūshì guānyú lìshǐ de",
        targetTranslation = "Buku ini adalah tentang sejarah.",
        sentenceWithBlank = "____ 书是 关于 历史 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "的:de", "关于:guānyú", "历史:lìshǐ"),
        correctAnswer = "这本,的",
        audioToSpeak = "这本书是关于历史的。"
    ),
    Exercise(
        id = "u43_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关注",
        targetPinyin = "guānzhù",
        targetTranslation = "menaruh perhatian / follow",
        correctAnswer = "menaruh perhatian / follow",
        audioToSpeak = "关注",
        pictureOptions = listOf(
            PictureOption("u43_s6_p1_p1_1", "menaruh perhatian / follow", "", R.drawable.art_rel_care, true),
            PictureOption("u43_s6_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u43_s6_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u43_s6_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u43_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        targetTranslation = "tentang / mengenai",
        correctAnswer = "tentang / mengenai",
        audioToSpeak = "关于",
        pictureOptions = listOf(
            PictureOption("u43_s6_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u43_s6_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u43_s6_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u43_s6_p1_p2_1", "tentang / mengenai", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u43_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s6_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u43_s6_p1_q3_pc1_opt1", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s6_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u43_s6_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u43_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s6_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u43_s6_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u43_s6_p1_q3_pc2_opt4", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s6_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u43_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s6_p1_q3_1", "关注", "guānzhù", "menaruh perhatian / follow"),
            MatchPairItem("u43_s6_p1_q3_2", "关于", "guānyú", "tentang / mengenai"),
            MatchPairItem("u43_s6_p1_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s6_p1_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menaruh perhatian / follow",
        sentenceWithBlank = "关注 (________)",
        targetHanzi = "关注",
        targetPinyin = "guānzhù",
        correctAnswer = "guanzhu",
        keyboardKeys = listOf("g", "u", "a", "n", "z", "h", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "关注"
    ),
    Exercise(
        id = "u43_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentang / mengenai",
        sentenceWithBlank = "关于 (________)",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        correctAnswer = "guanyu",
        keyboardKeys = listOf("g", "u", "a", "n", "y", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "关于"
    ),
    Exercise(
        id = "u43_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 很 关注 环保 问题",
        targetPinyin = "Dàjiā hěn guānzhù huánbǎo wèntí",
        targetTranslation = "Semua orang sangat memperhatikan isu lingkungan.",
        options = listOf(
            "Semua orang sangat memperhatikan isu lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang sangat memperhatikan isu lingkungan.",
        audioToSpeak = "大家很关注环保问题。"
    ),
    Exercise(
        id = "u43_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书是 关于 历史 的",
        targetPinyin = "Zhèběn shūshì guānyú lìshǐ de",
        targetTranslation = "Buku ini adalah tentang sejarah.",
        options = listOf(
            "Buku ini adalah tentang sejarah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku ini adalah tentang sejarah.",
        audioToSpeak = "这本书是关于历史的。"
    ),
    Exercise(
        id = "u43_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 很 关注 环保 问题",
        targetPinyin = "Dàjiā hěn guānzhù huánbǎo wèntí",
        targetTranslation = "Semua orang sangat memperhatikan isu lingkungan.",
        sentenceWithBlank = "Arti dari 「关注」 adalah ________.",
        options = listOf("situs web", "menaruh perhatian", "headphone", "buku elektronik"),
        correctAnswer = "menaruh perhatian",
        audioToSpeak = "大家很关注环保问题。"
    ),
    Exercise(
        id = "u43_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang sangat memperhatikan isu lingkungan.",
        targetHanzi = "大家 很 关注 环保 问题",
        targetPinyin = "Dàjiā hěn guānzhù huánbǎo wèntí",
        wordChips = listOf("很:hěn", "问题:wèntí", "关注:guānzhù", "环保:huánbǎo", "大家:Dàjiā"),
        correctAnswer = "大家,很,关注,环保,问题",
        illustrationRes = 0,
        audioToSpeak = "大家很关注环保问题。"
    ),
    Exercise(
        id = "u43_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku ini adalah tentang sejarah.",
        targetHanzi = "这本 书是 关于 历史 的",
        targetPinyin = "Zhèběn shūshì guānyú lìshǐ de",
        wordChips = listOf("关于:guānyú", "历史:lìshǐ", "的:de", "书是:shūshì", "这本:Zhèběn"),
        correctAnswer = "这本,书是,关于,历史,的",
        audioToSpeak = "这本书是关于历史的。"
    )
)

val bab43Stage6Part2Exercises = listOf(
    Exercise(
        id = "u43_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        targetTranslation = "tentang / mengenai",
        correctAnswer = "tentang / mengenai",
        audioToSpeak = "关于",
        pictureOptions = listOf(
            PictureOption("u43_s6_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u43_s6_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u43_s6_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u43_s6_p2_p1_1", "tentang / mengenai", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u43_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有关",
        targetPinyin = "yǒuguān",
        targetTranslation = "berkaitan / relevan",
        correctAnswer = "berkaitan / relevan",
        audioToSpeak = "有关",
        pictureOptions = listOf(
            PictureOption("u43_s6_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u43_s6_p2_p2_1", "berkaitan / relevan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u43_s6_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u43_s6_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u43_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s6_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u43_s6_p2_q3_pc1_opt3", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s6_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u43_s6_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u43_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s6_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u43_s6_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u43_s6_p2_q3_pc2_opt4", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s6_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u43_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s6_p2_q3_1", "关于", "guānyú", "tentang / mengenai"),
            MatchPairItem("u43_s6_p2_q3_2", "有关", "yǒuguān", "berkaitan / relevan"),
            MatchPairItem("u43_s6_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s6_p2_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tentang / mengenai",
        sentenceWithBlank = "关于 (________)",
        targetHanzi = "关于",
        targetPinyin = "guānyú",
        correctAnswer = "guanyu",
        keyboardKeys = listOf("g", "u", "a", "n", "y", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "关于"
    ),
    Exercise(
        id = "u43_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkaitan / relevan",
        sentenceWithBlank = "有关 (________)",
        targetHanzi = "有关",
        targetPinyin = "yǒuguān",
        correctAnswer = "youguan",
        keyboardKeys = listOf("y", "o", "u", "g", "a", "n", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "有关"
    ),
    Exercise(
        id = "u43_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关于明早的 行程 安排请 关注 群里的 最新通知",
        targetPinyin = "Guānyúmíngzǎode xíngchéng ānpáiqǐng guānzhù qúnlǐde zuìxīntōngzhī",
        targetTranslation = "Mengenai jadwal besok pagi harap pantau pengumuman terbaru di grup.",
        options = listOf(
            "Mengenai jadwal besok pagi harap pantau pengumuman terbaru di grup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengenai jadwal besok pagi harap pantau pengumuman terbaru di grup.",
        audioToSpeak = "关于明早的行程安排请关注群里的最新通知。"
    ),
    Exercise(
        id = "u43_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这篇报道 详细介绍 了与 人工智能 有关的 最新进展",
        targetPinyin = "Zhèpiānbàodào xiángxìjièshào leyǔ réngōngzhìnéng yǒuguānde zuìxīnjìnzhǎn",
        targetTranslation = "Laporan ini mengulas rinci perkembangan terbaru yang berkaitan dengan AI.",
        options = listOf(
            "Laporan ini mengulas rinci perkembangan terbaru yang berkaitan dengan AI.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Laporan ini mengulas rinci perkembangan terbaru yang berkaitan dengan AI.",
        audioToSpeak = "这篇报道详细介绍了与人工智能有关的最新进展。"
    ),
    Exercise(
        id = "u43_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "关于明早的 行程 安排请 关注 群里的 最新通知",
        targetPinyin = "Guānyúmíngzǎode xíngchéng ānpáiqǐng guānzhù qúnlǐde zuìxīntōngzhī",
        targetTranslation = "Mengenai jadwal besok pagi harap pantau pengumuman terbaru di grup.",
        sentenceWithBlank = "Arti dari 「关于」 adalah ________.",
        options = listOf("tentang", "headphone", "situs web", "buku elektronik"),
        correctAnswer = "tentang",
        audioToSpeak = "关于明早的行程安排请关注群里的最新通知。"
    ),
    Exercise(
        id = "u43_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengenai jadwal besok pagi harap pantau pengumuman terbaru di grup.",
        targetHanzi = "关于明早的 行程 安排请 关注 群里的 最新通知",
        targetPinyin = "Guānyúmíngzǎode xíngchéng ānpáiqǐng guānzhù qúnlǐde zuìxīntōngzhī",
        wordChips = listOf("群里的:qúnlǐde", "最新通知:zuìxīntōngzhī", "行程:xíngchéng", "关于明早的:Guānyúmíngzǎode", "安排请:ānpáiqǐng", "关注:guānzhù"),
        correctAnswer = "关于明早的,行程,安排请,关注,群里的,最新通知",
        illustrationRes = 0,
        audioToSpeak = "关于明早的行程安排请关注群里的最新通知。"
    ),
    Exercise(
        id = "u43_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Laporan ini mengulas rinci perkembangan terbaru yang berkaitan dengan AI.",
        targetHanzi = "这篇报道 详细介绍 了与 人工智能 有关的 最新进展",
        targetPinyin = "Zhèpiānbàodào xiángxìjièshào leyǔ réngōngzhìnéng yǒuguānde zuìxīnjìnzhǎn",
        wordChips = listOf("了与:leyǔ", "人工智能:réngōngzhìnéng", "有关的:yǒuguānde", "这篇报道:Zhèpiānbàodào", "详细介绍:xiángxìjièshào", "最新进展:zuìxīnjìnzhǎn"),
        correctAnswer = "这篇报道,详细介绍,了与,人工智能,有关的,最新进展",
        audioToSpeak = "这篇报道详细介绍了与人工智能有关的最新进展。"
    )
)
