package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 3: Hanya Saja, Hanya & Jika
 * Kosakata: 只是 (zhǐshì), 只 (zhǐ), 如果 (rúguǒ)
 */

val bab53Stage3Part1Exercises = listOf(
    Exercise(
        id = "u53_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "如果明早下雨就坐地铁",
        targetPinyin = "Rúguǒ míngzǎo xiàyǔ jiùzuò dìtiě",
        targetTranslation = "Jika besok pagi hujan naik MRT saja.",
        dialogueSpeakerText = "别紧张我只是随便问问",
        dialogueSpeakerPinyin = "Biéjǐnzhāng wǒ zhǐshì suíbiàn wènwen",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就坐:jiùzuò", "明早:míngzǎo", "如果:Rúguǒ", "地铁:dìtiě", "下雨:xiàyǔ"),
        correctAnswer = "如果,明早,下雨,就坐,地铁",
        audioToSpeak = "如果明早下雨就坐地铁。"
    ),
    Exercise(
        id = "u53_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别紧张我只是随便问问",
        targetPinyin = "Biéjǐnzhāng wǒ zhǐshì suíbiàn wènwen",
        targetTranslation = "Jangan tegang, saya hanya sekadar bertanya.",
        dialogueSpeakerText = "如果明早下雨就坐地铁",
        dialogueSpeakerPinyin = "Rúguǒ míngzǎo xiàyǔ jiùzuò dìtiě",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别紧张:Biéjǐnzhāng", "只是:zhǐshì", "我:wǒ", "随便:suíbiàn", "问问:wènwen"),
        correctAnswer = "别紧张,我,只是,随便,问问",
        audioToSpeak = "别紧张我只是随便问问。"
    ),
    Exercise(
        id = "u53_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "如果明早下雨就坐地铁",
        targetPinyin = "Rúguǒ míngzǎo xiàyǔ jiùzuò dìtiě",
        targetTranslation = "Jika besok pagi hujan naik MRT saja.",
        sentenceWithBlank = "____ 明早 下雨 就坐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("如果:Rúguǒ", "地铁:dìtiě", "就坐:jiùzuò", "明早:míngzǎo"),
        correctAnswer = "如果,地铁",
        audioToSpeak = "如果明早下雨就坐地铁。"
    ),
    Exercise(
        id = "u53_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别紧张我只是随便问问",
        targetPinyin = "Biéjǐnzhāng wǒ zhǐshì suíbiàn wènwen",
        targetTranslation = "Jangan tegang, saya hanya sekadar bertanya.",
        sentenceWithBlank = "____ 我 只是 随便 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别紧张:Biéjǐnzhāng", "问问:wènwen", "只是:zhǐshì", "我:wǒ"),
        correctAnswer = "别紧张,问问",
        audioToSpeak = "别紧张我只是随便问问。"
    ),
    Exercise(
        id = "u53_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只是",
        targetPinyin = "zhǐshì",
        targetTranslation = "hanya saja",
        correctAnswer = "hanya saja",
        audioToSpeak = "只是",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u53_s3_p1_p1_1", "hanya saja", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u53_s3_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u53_s3_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u53_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        targetTranslation = "hanya / cuma",
        correctAnswer = "hanya / cuma",
        audioToSpeak = "只",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u53_s3_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u53_s3_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u53_s3_p1_p2_1", "hanya / cuma", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u53_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u53_s3_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u53_s3_p1_q3_pc1_opt3", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u53_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s3_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u53_s3_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u53_s3_p1_q3_pc2_opt3", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s3_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u53_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p1_q3_1", "只是", "zhǐshì", "hanya saja"),
            MatchPairItem("u53_s3_p1_q3_2", "只", "zhǐ", "hanya / cuma"),
            MatchPairItem("u53_s3_p1_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s3_p1_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya saja",
        sentenceWithBlank = "只是 (________)",
        targetHanzi = "只是",
        targetPinyin = "zhǐshì",
        correctAnswer = "zhishi",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "只是"
    ),
    Exercise(
        id = "u53_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya / cuma",
        sentenceWithBlank = "只 (________)",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "只"
    ),
    Exercise(
        id = "u53_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 明早 下雨 就坐 地铁",
        targetPinyin = "Rúguǒ míngzǎo xiàyǔ jiùzuò dìtiě",
        targetTranslation = "Jika besok pagi hujan naik MRT saja.",
        options = listOf(
            "Jika besok pagi hujan naik MRT saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika besok pagi hujan naik MRT saja.",
        audioToSpeak = "如果明早下雨就坐地铁。"
    ),
    Exercise(
        id = "u53_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别紧张 我 只是 随便 问问",
        targetPinyin = "Biéjǐnzhāng wǒ zhǐshì suíbiàn wènwen",
        targetTranslation = "Jangan tegang, saya hanya sekadar bertanya.",
        options = listOf(
            "Jangan tegang, saya hanya sekadar bertanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan tegang, saya hanya sekadar bertanya.",
        audioToSpeak = "别紧张我只是随便问问。"
    ),
    Exercise(
        id = "u53_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "如果 明早 下雨 就坐 地铁",
        targetPinyin = "Rúguǒ míngzǎo xiàyǔ jiùzuò dìtiě",
        targetTranslation = "Jika besok pagi hujan naik MRT saja.",
        sentenceWithBlank = "Arti dari 「只是」 adalah ________.",
        options = listOf("tidak hanya", "makin bertambah", "bahkan", "hanya saja"),
        correctAnswer = "hanya saja",
        audioToSpeak = "如果明早下雨就坐地铁。"
    ),
    Exercise(
        id = "u53_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika besok pagi hujan naik MRT saja.",
        targetHanzi = "如果 明早 下雨 就坐 地铁",
        targetPinyin = "Rúguǒ míngzǎo xiàyǔ jiùzuò dìtiě",
        wordChips = listOf("就坐:jiùzuò", "明早:míngzǎo", "如果:Rúguǒ", "地铁:dìtiě", "下雨:xiàyǔ"),
        correctAnswer = "如果,明早,下雨,就坐,地铁",
        illustrationRes = 0,
        audioToSpeak = "如果明早下雨就坐地铁。"
    ),
    Exercise(
        id = "u53_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan tegang, saya hanya sekadar bertanya.",
        targetHanzi = "别紧张 我 只是 随便 问问",
        targetPinyin = "Biéjǐnzhāng wǒ zhǐshì suíbiàn wènwen",
        wordChips = listOf("别紧张:Biéjǐnzhāng", "只是:zhǐshì", "我:wǒ", "随便:suíbiàn", "问问:wènwen"),
        correctAnswer = "别紧张,我,只是,随便,问问",
        audioToSpeak = "别紧张我只是随便问问。"
    )
)

val bab53Stage3Part2Exercises = listOf(
    Exercise(
        id = "u53_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        targetTranslation = "hanya / cuma",
        correctAnswer = "hanya / cuma",
        audioToSpeak = "只",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u53_s3_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u53_s3_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u53_s3_p2_p1_1", "hanya / cuma", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u53_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如果",
        targetPinyin = "rúguǒ",
        targetTranslation = "jika / seandainya",
        correctAnswer = "jika / seandainya",
        audioToSpeak = "如果",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u53_s3_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u53_s3_p2_p2_1", "jika / seandainya", "", R.drawable.art_food_tomato, true),
            PictureOption("u53_s3_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u53_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u53_s3_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u53_s3_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u53_s3_p2_q3_pc1_opt4", "makin bertambah", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u53_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s3_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u53_s3_p2_q3_pc2_opt2", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s3_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u53_s3_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u53_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s3_p2_q3_1", "只", "zhǐ", "hanya / cuma"),
            MatchPairItem("u53_s3_p2_q3_2", "如果", "rúguǒ", "jika / seandainya"),
            MatchPairItem("u53_s3_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s3_p2_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya / cuma",
        sentenceWithBlank = "只 (________)",
        targetHanzi = "只",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "只"
    ),
    Exercise(
        id = "u53_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika / seandainya",
        sentenceWithBlank = "如果 (________)",
        targetHanzi = "如果",
        targetPinyin = "rúguǒ",
        correctAnswer = "ruguo",
        keyboardKeys = listOf("r", "u", "g", "o", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "如果"
    ),
    Exercise(
        id = "u53_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这双 运动鞋 款式很 好看只是 尺码稍微 有点偏小",
        targetPinyin = "Zhèshuāng yùndòngxié kuǎnshìhěn hǎokànzhǐshì chǐmǎshāowēi yǒudiǎnpiānxiǎo",
        targetTranslation = "Sepatu olahraga ini modelnya bagus, hanya saja ukurannya agak sedikit kecil.",
        options = listOf(
            "Sepatu olahraga ini modelnya bagus, hanya saja ukurannya agak sedikit kecil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepatu olahraga ini modelnya bagus, hanya saja ukurannya agak sedikit kecil.",
        audioToSpeak = "这双运动鞋款式很好看只是尺码稍微有点偏小。"
    ),
    Exercise(
        id = "u53_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果你对 这个岗位有 兴趣欢迎 随时把 简历发给 我们",
        targetPinyin = "Rúguǒnǐduì zhègègǎngwèiyǒu xìngqùhuānyíng suíshíbǎ jiǎnlìfāgěi wǒmen",
        targetTranslation = "Jika kamu berminat pada posisi ini, silakan kirim CV kapan saja kepada kami.",
        options = listOf(
            "Jika kamu berminat pada posisi ini, silakan kirim CV kapan saja kepada kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika kamu berminat pada posisi ini, silakan kirim CV kapan saja kepada kami.",
        audioToSpeak = "如果你对这个岗位有兴趣欢迎随时把简历发给我们。"
    ),
    Exercise(
        id = "u53_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这双 运动鞋 款式很 好看只是 尺码稍微 有点偏小",
        targetPinyin = "Zhèshuāng yùndòngxié kuǎnshìhěn hǎokànzhǐshì chǐmǎshāowēi yǒudiǎnpiānxiǎo",
        targetTranslation = "Sepatu olahraga ini modelnya bagus, hanya saja ukurannya agak sedikit kecil.",
        sentenceWithBlank = "Sepatu olahraga ini modelnya bagus, ________ saja ukurannya agak sedikit kecil.",
        options = listOf("hanya", "makin bertambah", "tidak hanya", "bahkan"),
        correctAnswer = "hanya",
        audioToSpeak = "这双运动鞋款式很好看只是尺码稍微有点偏小。"
    ),
    Exercise(
        id = "u53_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepatu olahraga ini modelnya bagus, hanya saja ukurannya agak sedikit kecil.",
        targetHanzi = "这双 运动鞋 款式很 好看只是 尺码稍微 有点偏小",
        targetPinyin = "Zhèshuāng yùndòngxié kuǎnshìhěn hǎokànzhǐshì chǐmǎshāowēi yǒudiǎnpiānxiǎo",
        wordChips = listOf("这双:Zhèshuāng", "有点偏小:yǒudiǎnpiānxiǎo", "好看只是:hǎokànzhǐshì", "运动鞋:yùndòngxié", "款式很:kuǎnshìhěn", "尺码稍微:chǐmǎshāowēi"),
        correctAnswer = "这双,运动鞋,款式很,好看只是,尺码稍微,有点偏小",
        illustrationRes = 0,
        audioToSpeak = "这双运动鞋款式很好看只是尺码稍微有点偏小。"
    ),
    Exercise(
        id = "u53_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika kamu berminat pada posisi ini, silakan kirim CV kapan saja kepada kami.",
        targetHanzi = "如果你对 这个岗位有 兴趣欢迎 随时把 简历发给 我们",
        targetPinyin = "Rúguǒnǐduì zhègègǎngwèiyǒu xìngqùhuānyíng suíshíbǎ jiǎnlìfāgěi wǒmen",
        wordChips = listOf("这个岗位有:zhègègǎngwèiyǒu", "简历发给:jiǎnlìfāgěi", "如果你对:Rúguǒnǐduì", "我们:wǒmen", "兴趣欢迎:xìngqùhuānyíng", "随时把:suíshíbǎ"),
        correctAnswer = "如果你对,这个岗位有,兴趣欢迎,随时把,简历发给,我们",
        audioToSpeak = "如果你对这个岗位有兴趣欢迎随时把简历发给我们。"
    )
)
