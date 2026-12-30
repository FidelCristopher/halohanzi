package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 3: Edisi, Versi & Model
 * Kosakata: 版 (bǎn), 版本 (bǎnběn), 款 (kuǎn)
 */

val bab242Stage3Part1Exercises = listOf(
    Exercise(
        id = "u242_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了这本词典的最新修订版",
        targetPinyin = "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn",
        targetTranslation = "Saya membeli edisi revisi terbaru dari kamus ini.",
        dialogueSpeakerText = "请把手机软件更新到最新版本",
        dialogueSpeakerPinyin = "Qǐng bǎ shǒujī ruǎnjiàn gēngxīn dào zuìxīn bǎnběn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这本:zhèběn", "版:bǎn", "修订:xiūdìng", "最新:zuìxīn", "词典:cídiǎn", "我:Wǒ", "的:de", "买了:mǎile"),
        correctAnswer = "我,买了,这本,词典,的,最新,修订,版",
        audioToSpeak = "我买了这本词典的最新修订版。"
    ),
    Exercise(
        id = "u242_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把手机软件更新到最新版本",
        targetPinyin = "Qǐng bǎ shǒujī ruǎnjiàn gēngxīn dào zuìxīn bǎnběn",
        targetTranslation = "Silakan perbarui aplikasi ponsel ke versi terbaru.",
        dialogueSpeakerText = "我买了这本词典的最新修订版",
        dialogueSpeakerPinyin = "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("更新:gēngxīn", "把:bǎ", "到:dào", "最新:zuìxīn", "版本:bǎnběn", "请:Qǐng", "软件:ruǎnjiàn", "手机:shǒujī"),
        correctAnswer = "请,把,手机,软件,更新,到,最新,版本",
        audioToSpeak = "请把手机软件更新到最新版本。"
    ),
    Exercise(
        id = "u242_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了这本词典的最新修订版",
        targetPinyin = "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn",
        targetTranslation = "Saya membeli edisi revisi terbaru dari kamus ini.",
        sentenceWithBlank = "____ 买了 这本 词典 的 最新 修订 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "版:bǎn", "这本:zhèběn", "修订:xiūdìng"),
        correctAnswer = "我,版",
        audioToSpeak = "我买了这本词典的最新修订版。"
    ),
    Exercise(
        id = "u242_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把手机软件更新到最新版本",
        targetPinyin = "Qǐng bǎ shǒujī ruǎnjiàn gēngxīn dào zuìxīn bǎnběn",
        targetTranslation = "Silakan perbarui aplikasi ponsel ke versi terbaru.",
        sentenceWithBlank = "____ 把 手机 软件 更新 到 最新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "版本:bǎnběn", "更新:gēngxīn", "把:bǎ"),
        correctAnswer = "请,版本",
        audioToSpeak = "请把手机软件更新到最新版本。"
    ),
    Exercise(
        id = "u242_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "版",
        targetPinyin = "bǎn",
        targetTranslation = "edisi / cetakan",
        correctAnswer = "edisi / cetakan",
        audioToSpeak = "版",
        pictureOptions = listOf(
            PictureOption("u242_s3_p1_p1_1", "edisi / cetakan", "", R.drawable.art_two_friends, true),
            PictureOption("u242_s3_p1_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u242_s3_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u242_s3_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u242_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "版本",
        targetPinyin = "bǎnběn",
        targetTranslation = "versi",
        correctAnswer = "versi",
        audioToSpeak = "版本",
        pictureOptions = listOf(
            PictureOption("u242_s3_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u242_s3_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u242_s3_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u242_s3_p1_p2_1", "versi", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u242_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s3_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u242_s3_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u242_s3_p1_q3_pc1_opt1", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s3_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u242_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s3_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u242_s3_p1_q3_pc2_opt3", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s3_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s3_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u242_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s3_p1_q3_1", "版", "bǎn", "edisi / cetakan"),
            MatchPairItem("u242_s3_p1_q3_2", "版本", "bǎnběn", "versi"),
            MatchPairItem("u242_s3_p1_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s3_p1_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "edisi / cetakan",
        sentenceWithBlank = "版 (________)",
        targetHanzi = "版",
        targetPinyin = "bǎn",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "版"
    ),
    Exercise(
        id = "u242_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "versi",
        sentenceWithBlank = "版本 (________)",
        targetHanzi = "版本",
        targetPinyin = "bǎnběn",
        correctAnswer = "banben",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "版本"
    ),
    Exercise(
        id = "u242_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买了 这本 词典 的 最新 修订 版",
        targetPinyin = "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn",
        targetTranslation = "Saya membeli edisi revisi terbaru dari kamus ini.",
        options = listOf(
            "Saya membeli edisi revisi terbaru dari kamus ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli edisi revisi terbaru dari kamus ini.",
        audioToSpeak = "我买了这本词典的最新修订版。"
    ),
    Exercise(
        id = "u242_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 手机 软件 更新 到 最新 版本",
        targetPinyin = "Qǐng bǎ shǒujī ruǎnjiàn gēngxīn dào zuìxīn bǎnběn",
        targetTranslation = "Silakan perbarui aplikasi ponsel ke versi terbaru.",
        options = listOf(
            "Silakan perbarui aplikasi ponsel ke versi terbaru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan perbarui aplikasi ponsel ke versi terbaru.",
        audioToSpeak = "请把手机软件更新到最新版本。"
    ),
    Exercise(
        id = "u242_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 买了 这本 词典 的 最新 修订 版",
        targetPinyin = "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn",
        targetTranslation = "Saya membeli edisi revisi terbaru dari kamus ini.",
        sentenceWithBlank = "Saya membeli ________ revisi terbaru dari kamus ini.",
        options = listOf("bernegosiasi", "wawancara", "membicarakan", "edisi"),
        correctAnswer = "edisi",
        audioToSpeak = "我买了这本词典的最新修订版。"
    ),
    Exercise(
        id = "u242_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli edisi revisi terbaru dari kamus ini.",
        targetHanzi = "我 买了 这本 词典 的 最新 修订 版",
        targetPinyin = "Wǒ mǎile zhèběn cídiǎn de zuìxīn xiūdìng bǎn",
        wordChips = listOf("这本:zhèběn", "版:bǎn", "修订:xiūdìng", "最新:zuìxīn", "词典:cídiǎn", "我:Wǒ", "的:de", "买了:mǎile"),
        correctAnswer = "我,买了,这本,词典,的,最新,修订,版",
        illustrationRes = 0,
        audioToSpeak = "我买了这本词典的最新修订版。"
    ),
    Exercise(
        id = "u242_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan perbarui aplikasi ponsel ke versi terbaru.",
        targetHanzi = "请 把 手机 软件 更新 到 最新 版本",
        targetPinyin = "Qǐng bǎ shǒujī ruǎnjiàn gēngxīn dào zuìxīn bǎnběn",
        wordChips = listOf("更新:gēngxīn", "把:bǎ", "到:dào", "最新:zuìxīn", "版本:bǎnběn", "请:Qǐng", "软件:ruǎnjiàn", "手机:shǒujī"),
        correctAnswer = "请,把,手机,软件,更新,到,最新,版本",
        audioToSpeak = "请把手机软件更新到最新版本。"
    )
)

val bab242Stage3Part2Exercises = listOf(
    Exercise(
        id = "u242_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "版本",
        targetPinyin = "bǎnběn",
        targetTranslation = "versi",
        correctAnswer = "versi",
        audioToSpeak = "版本",
        pictureOptions = listOf(
            PictureOption("u242_s3_p2_p1_1", "versi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u242_s3_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u242_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u242_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u242_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "款",
        targetPinyin = "kuǎn",
        targetTranslation = "model / jenis / dana",
        correctAnswer = "model / jenis / dana",
        audioToSpeak = "款",
        pictureOptions = listOf(
            PictureOption("u242_s3_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u242_s3_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u242_s3_p2_p2_1", "model / jenis / dana", "", R.drawable.art_edu_study, true),
            PictureOption("u242_s3_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u242_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s3_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u242_s3_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s3_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u242_s3_p2_q3_pc1_opt3", "bernegosiasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s3_p2_q3_pc2_opt1", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s3_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u242_s3_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s3_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u242_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s3_p2_q3_1", "版本", "bǎnběn", "versi"),
            MatchPairItem("u242_s3_p2_q3_2", "款", "kuǎn", "model / jenis / dana"),
            MatchPairItem("u242_s3_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s3_p2_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "versi",
        sentenceWithBlank = "版本 (________)",
        targetHanzi = "版本",
        targetPinyin = "bǎnběn",
        correctAnswer = "banben",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "版本"
    ),
    Exercise(
        id = "u242_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model / jenis / dana",
        sentenceWithBlank = "款 (________)",
        targetHanzi = "款",
        targetPinyin = "kuǎn",
        correctAnswer = "kuan",
        keyboardKeys = listOf("k", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "款"
    ),
    Exercise(
        id = "u242_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 背包 轻便 耐用 很 受 欢迎",
        targetPinyin = "Zhèkuǎn bēibāo qīngbiàn nàiyòng hěn shòu huānyíng",
        targetTranslation = "Tas ransel model ini ringan, awet, dan sangat digemari.",
        options = listOf(
            "Tas ransel model ini ringan, awet, dan sangat digemari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tas ransel model ini ringan, awet, dan sangat digemari.",
        audioToSpeak = "这款背包轻便耐用很受欢迎。"
    ),
    Exercise(
        id = "u242_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 版本 修复 了 之前 的 卡顿 问题",
        targetPinyin = "Xīn bǎnběn xiūfù le zhīqián de kǎdùn wèntí",
        targetTranslation = "Versi baru memperbaiki masalah macet sebelumnya.",
        options = listOf(
            "Versi baru memperbaiki masalah macet sebelumnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Versi baru memperbaiki masalah macet sebelumnya.",
        audioToSpeak = "新版本修复了之前的卡顿问题。"
    ),
    Exercise(
        id = "u242_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这款 背包 轻便 耐用 很 受 欢迎",
        targetPinyin = "Zhèkuǎn bēibāo qīngbiàn nàiyòng hěn shòu huānyíng",
        targetTranslation = "Tas ransel model ini ringan, awet, dan sangat digemari.",
        sentenceWithBlank = "Arti dari 「版本」 adalah ________.",
        options = listOf("versi", "wawancara", "bernegosiasi", "membicarakan"),
        correctAnswer = "versi",
        audioToSpeak = "这款背包轻便耐用很受欢迎。"
    ),
    Exercise(
        id = "u242_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tas ransel model ini ringan, awet, dan sangat digemari.",
        targetHanzi = "这款 背包 轻便 耐用 很 受 欢迎",
        targetPinyin = "Zhèkuǎn bēibāo qīngbiàn nàiyòng hěn shòu huānyíng",
        wordChips = listOf("轻便:qīngbiàn", "很:hěn", "受:shòu", "耐用:nàiyòng", "欢迎:huānyíng", "背包:bēibāo", "这款:Zhèkuǎn"),
        correctAnswer = "这款,背包,轻便,耐用,很,受,欢迎",
        illustrationRes = 0,
        audioToSpeak = "这款背包轻便耐用很受欢迎。"
    ),
    Exercise(
        id = "u242_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Versi baru memperbaiki masalah macet sebelumnya.",
        targetHanzi = "新 版本 修复 了 之前 的 卡顿 问题",
        targetPinyin = "Xīn bǎnběn xiūfù le zhīqián de kǎdùn wèntí",
        wordChips = listOf("卡顿:kǎdùn", "之前:zhīqián", "修复:xiūfù", "的:de", "了:le", "新:Xīn", "问题:wèntí", "版本:bǎnběn"),
        correctAnswer = "新,版本,修复,了,之前,的,卡顿,问题",
        audioToSpeak = "新版本修复了之前的卡顿问题。"
    )
)
