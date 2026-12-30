package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 4: Menggunakan, Berguna & Membantu
 * Kosakata: 用 (yòng), 有用 (yǒuyòng), 帮助 (bāngzhù)
 */

val bab52Stage4Part1Exercises = listOf(
    Exercise(
        id = "u52_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本词典非常有用",
        targetPinyin = "Zhè běn cídiǎn fēicháng yǒuyòng",
        targetTranslation = "Kamus ini sangat berguna.",
        dialogueSpeakerText = "谢谢你一直热情帮助我",
        dialogueSpeakerPinyin = "Xièxienǐ yìzhí rèqíng bāngzhù wǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "这:Zhè", "本:běn", "词典:cídiǎn", "有用:yǒuyòng"),
        correctAnswer = "这,本,词典,非常,有用",
        audioToSpeak = "这本词典非常有用。"
    ),
    Exercise(
        id = "u52_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你一直热情帮助我",
        targetPinyin = "Xièxienǐ yìzhí rèqíng bāngzhù wǒ",
        targetTranslation = "Terima kasih selalu ramah membantu saya.",
        dialogueSpeakerText = "这本词典非常有用",
        dialogueSpeakerPinyin = "Zhè běn cídiǎn fēicháng yǒuyòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("帮助:bāngzhù", "一直:yìzhí", "谢谢你:Xièxienǐ", "我:wǒ", "热情:rèqíng"),
        correctAnswer = "谢谢你,一直,热情,帮助,我",
        audioToSpeak = "谢谢你一直热情帮助我。"
    ),
    Exercise(
        id = "u52_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本词典非常有用",
        targetPinyin = "Zhè běn cídiǎn fēicháng yǒuyòng",
        targetTranslation = "Kamus ini sangat berguna.",
        sentenceWithBlank = "____ 本 词典 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "有用:yǒuyòng", "非常:fēicháng", "本:běn"),
        correctAnswer = "这,有用",
        audioToSpeak = "这本词典非常有用。"
    ),
    Exercise(
        id = "u52_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你一直热情帮助我",
        targetPinyin = "Xièxienǐ yìzhí rèqíng bāngzhù wǒ",
        targetTranslation = "Terima kasih selalu ramah membantu saya.",
        sentenceWithBlank = "____ 一直 热情 帮助 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢你:Xièxienǐ", "我:wǒ", "帮助:bāngzhù", "一直:yìzhí"),
        correctAnswer = "谢谢你,我",
        audioToSpeak = "谢谢你一直热情帮助我。"
    ),
    Exercise(
        id = "u52_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用",
        targetPinyin = "yòng",
        targetTranslation = "menggunakan / memakai",
        correctAnswer = "menggunakan / memakai",
        audioToSpeak = "用",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u52_s4_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u52_s4_p1_p1_1", "menggunakan / memakai", "", R.drawable.art_work_clipboard, true),
            PictureOption("u52_s4_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u52_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        targetTranslation = "berguna / bermanfaat",
        correctAnswer = "berguna / bermanfaat",
        audioToSpeak = "有用",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_p2_1", "berguna / bermanfaat", "", R.drawable.art_edu_study, true),
            PictureOption("u52_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u52_s4_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u52_s4_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u52_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_q3_pc1_opt4", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s4_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u52_s4_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u52_s4_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u52_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s4_p1_q3_pc2_opt3", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s4_p1_q3_pc2_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u52_s4_p1_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u52_s4_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u52_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p1_q3_1", "用", "yòng", "menggunakan / memakai"),
            MatchPairItem("u52_s4_p1_q3_2", "有用", "yǒuyòng", "berguna / bermanfaat"),
            MatchPairItem("u52_s4_p1_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s4_p1_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggunakan / memakai",
        sentenceWithBlank = "用 (________)",
        targetHanzi = "用",
        targetPinyin = "yòng",
        correctAnswer = "yong",
        keyboardKeys = listOf("y", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "用"
    ),
    Exercise(
        id = "u52_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berguna / bermanfaat",
        sentenceWithBlank = "有用 (________)",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        correctAnswer = "youyong",
        keyboardKeys = listOf("y", "o", "u", "n", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "有用"
    ),
    Exercise(
        id = "u52_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 词典 非常 有用",
        targetPinyin = "Zhè běn cídiǎn fēicháng yǒuyòng",
        targetTranslation = "Kamus ini sangat berguna.",
        options = listOf(
            "Kamus ini sangat berguna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamus ini sangat berguna.",
        audioToSpeak = "这本词典非常有用。"
    ),
    Exercise(
        id = "u52_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢你 一直 热情 帮助 我",
        targetPinyin = "Xièxienǐ yìzhí rèqíng bāngzhù wǒ",
        targetTranslation = "Terima kasih selalu ramah membantu saya.",
        options = listOf(
            "Terima kasih selalu ramah membantu saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih selalu ramah membantu saya.",
        audioToSpeak = "谢谢你一直热情帮助我。"
    ),
    Exercise(
        id = "u52_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 本 词典 非常 有用",
        targetPinyin = "Zhè běn cídiǎn fēicháng yǒuyòng",
        targetTranslation = "Kamus ini sangat berguna.",
        sentenceWithBlank = "Arti dari 「用」 adalah ________.",
        options = listOf("oleh (penanda pasif)", "menggunakan", "berubah menjadi", "partikel disposisi bǎ"),
        correctAnswer = "menggunakan",
        audioToSpeak = "这本词典非常有用。"
    ),
    Exercise(
        id = "u52_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamus ini sangat berguna.",
        targetHanzi = "这 本 词典 非常 有用",
        targetPinyin = "Zhè běn cídiǎn fēicháng yǒuyòng",
        wordChips = listOf("非常:fēicháng", "这:Zhè", "本:běn", "词典:cídiǎn", "有用:yǒuyòng"),
        correctAnswer = "这,本,词典,非常,有用",
        illustrationRes = 0,
        audioToSpeak = "这本词典非常有用。"
    ),
    Exercise(
        id = "u52_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih selalu ramah membantu saya.",
        targetHanzi = "谢谢你 一直 热情 帮助 我",
        targetPinyin = "Xièxienǐ yìzhí rèqíng bāngzhù wǒ",
        wordChips = listOf("帮助:bāngzhù", "一直:yìzhí", "谢谢你:Xièxienǐ", "我:wǒ", "热情:rèqíng"),
        correctAnswer = "谢谢你,一直,热情,帮助,我",
        audioToSpeak = "谢谢你一直热情帮助我。"
    )
)

val bab52Stage4Part2Exercises = listOf(
    Exercise(
        id = "u52_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        targetTranslation = "berguna / bermanfaat",
        correctAnswer = "berguna / bermanfaat",
        audioToSpeak = "有用",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u52_s4_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u52_s4_p2_p1_1", "berguna / bermanfaat", "", R.drawable.art_tour_travel, true),
            PictureOption("u52_s4_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u52_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮助",
        targetPinyin = "bāngzhù",
        targetTranslation = "membantu / menolong",
        correctAnswer = "membantu / menolong",
        audioToSpeak = "帮助",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u52_s4_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u52_s4_p2_p2_1", "membantu / menolong", "", R.drawable.art_rel_care, true),
            PictureOption("u52_s4_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u52_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u52_s4_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u52_s4_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u52_s4_p2_q3_pc1_opt4", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u52_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s4_p2_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u52_s4_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u52_s4_p2_q3_pc2_opt1", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s4_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u52_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s4_p2_q3_1", "有用", "yǒuyòng", "berguna / bermanfaat"),
            MatchPairItem("u52_s4_p2_q3_2", "帮助", "bāngzhù", "membantu / menolong"),
            MatchPairItem("u52_s4_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s4_p2_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berguna / bermanfaat",
        sentenceWithBlank = "有用 (________)",
        targetHanzi = "有用",
        targetPinyin = "yǒuyòng",
        correctAnswer = "youyong",
        keyboardKeys = listOf("y", "o", "u", "n", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "有用"
    ),
    Exercise(
        id = "u52_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu / menolong",
        sentenceWithBlank = "帮助 (________)",
        targetHanzi = "帮助",
        targetPinyin = "bāngzhù",
        correctAnswer = "bangzhu",
        keyboardKeys = listOf("b", "a", "n", "g", "z", "h", "u", "e", "i", "o", "d", "j"),
        audioToSpeak = "帮助"
    ),
    Exercise(
        id = "u52_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你分享 的那几个 学习技巧 对我准备 考试特别 有用",
        targetPinyin = "Nǐfēnxiǎng denàjǐgè xuéxíjìqiǎo duìwǒzhǔnbèi kǎoshìtèbié yǒuyòng",
        targetTranslation = "Beberapa tips belajar yang kamu bagikan sangat berguna untuk persiapan ujian saya.",
        options = listOf(
            "Beberapa tips belajar yang kamu bagikan sangat berguna untuk persiapan ujian saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tips belajar yang kamu bagikan sangat berguna untuk persiapan ujian saya.",
        audioToSpeak = "你分享的那几个学习技巧对我准备考试特别有用。"
    ),
    Exercise(
        id = "u52_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在朋友 们的热心 帮助下我们 很快把 新家整理 好了",
        targetPinyin = "Zàipéngyou menderèxīn bāngzhùxiàwǒmen hěnkuàibǎ xīnjiāzhěnglǐ hǎole",
        targetTranslation = "Berkat bantuan ramah teman-teman, kami cepat membereskan rumah baru.",
        options = listOf(
            "Berkat bantuan ramah teman-teman, kami cepat membereskan rumah baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berkat bantuan ramah teman-teman, kami cepat membereskan rumah baru.",
        audioToSpeak = "在朋友们的热心帮助下我们很快把新家整理好了。"
    ),
    Exercise(
        id = "u52_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你分享 的那几个 学习技巧 对我准备 考试特别 有用",
        targetPinyin = "Nǐfēnxiǎng denàjǐgè xuéxíjìqiǎo duìwǒzhǔnbèi kǎoshìtèbié yǒuyòng",
        targetTranslation = "Beberapa tips belajar yang kamu bagikan sangat berguna untuk persiapan ujian saya.",
        sentenceWithBlank = "Beberapa tips belajar yang kamu bagikan sangat ________ untuk persiapan ujian saya.",
        options = listOf("berubah menjadi", "berguna", "partikel disposisi bǎ", "oleh (penanda pasif)"),
        correctAnswer = "berguna",
        audioToSpeak = "你分享的那几个学习技巧对我准备考试特别有用。"
    ),
    Exercise(
        id = "u52_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tips belajar yang kamu bagikan sangat berguna untuk persiapan ujian saya.",
        targetHanzi = "你分享 的那几个 学习技巧 对我准备 考试特别 有用",
        targetPinyin = "Nǐfēnxiǎng denàjǐgè xuéxíjìqiǎo duìwǒzhǔnbèi kǎoshìtèbié yǒuyòng",
        wordChips = listOf("你分享:Nǐfēnxiǎng", "考试特别:kǎoshìtèbié", "有用:yǒuyòng", "的那几个:denàjǐgè", "对我准备:duìwǒzhǔnbèi", "学习技巧:xuéxíjìqiǎo"),
        correctAnswer = "你分享,的那几个,学习技巧,对我准备,考试特别,有用",
        illustrationRes = 0,
        audioToSpeak = "你分享的那几个学习技巧对我准备考试特别有用。"
    ),
    Exercise(
        id = "u52_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berkat bantuan ramah teman-teman, kami cepat membereskan rumah baru.",
        targetHanzi = "在朋友 们的热心 帮助下我们 很快把 新家整理 好了",
        targetPinyin = "Zàipéngyou menderèxīn bāngzhùxiàwǒmen hěnkuàibǎ xīnjiāzhěnglǐ hǎole",
        wordChips = listOf("帮助下我们:bāngzhùxiàwǒmen", "很快把:hěnkuàibǎ", "新家整理:xīnjiāzhěnglǐ", "在朋友:Zàipéngyou", "们的热心:menderèxīn", "好了:hǎole"),
        correctAnswer = "在朋友,们的热心,帮助下我们,很快把,新家整理,好了",
        audioToSpeak = "在朋友们的热心帮助下我们很快把新家整理好了。"
    )
)
