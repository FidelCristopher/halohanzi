package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 2: Berangkat & Pulang Kerja
 * Kosakata: 上班 (shàngbān), 下班 (xiàbān)
 */

val bab12Stage2Part1Exercises = listOf(
    Exercise(
        id = "u12_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我九点上班",
        targetPinyin = "Wǒ jiǔ diǎn shàngbān",
        targetTranslation = "Saya masuk kerja pukul sembilan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("点:diǎn", "上班:shàngbān", "我:Wǒ", "九:jiǔ"),
        correctAnswer = "我,九,点,上班",
        audioToSpeak = "我九点上班。"
    ),
    Exercise(
        id = "u12_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下班后一起吃饭",
        targetPinyin = "Xiàbān hòu yìqǐ chīfàn",
        targetTranslation = "Sepulang kerja makan bersama yuk.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下班:Xiàbān", "吃饭:chīfàn", "一起:yìqǐ", "后:hòu"),
        correctAnswer = "下班,后,一起,吃饭",
        audioToSpeak = "下班后一起吃饭。"
    ),
    Exercise(
        id = "u12_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我九点上班",
        targetPinyin = "Wǒ jiǔ diǎn shàngbān",
        targetTranslation = "Saya masuk kerja pukul sembilan.",
        sentenceWithBlank = "____ 九 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "上班:shàngbān", "点:diǎn", "九:jiǔ"),
        correctAnswer = "我,上班",
        audioToSpeak = "我九点上班。"
    ),
    Exercise(
        id = "u12_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下班后一起吃饭",
        targetPinyin = "Xiàbān hòu yìqǐ chīfàn",
        targetTranslation = "Sepulang kerja makan bersama yuk.",
        sentenceWithBlank = "____ 后 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下班:Xiàbān", "吃饭:chīfàn", "一起:yìqǐ", "后:hòu"),
        correctAnswer = "下班,吃饭",
        audioToSpeak = "下班后一起吃饭。"
    ),
    Exercise(
        id = "u12_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上班",
        targetPinyin = "shàngbān",
        targetTranslation = "berangkat kerja",
        correctAnswer = "berangkat kerja",
        audioToSpeak = "上班",
        pictureOptions = listOf(
            PictureOption("u12_s2_p1_p1_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u12_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u12_s2_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u12_s2_p1_p1_1", "berangkat kerja", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u12_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下班",
        targetPinyin = "xiàbān",
        targetTranslation = "pulang kerja",
        correctAnswer = "pulang kerja",
        audioToSpeak = "下班",
        pictureOptions = listOf(
            PictureOption("u12_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u12_s2_p1_p2_1", "pulang kerja", "", R.drawable.art_fam_home, true),
            PictureOption("u12_s2_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u12_s2_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u12_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u12_s2_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u12_s2_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u12_s2_p1_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s2_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u12_s2_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u12_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u12_s2_p1_q3_pc2_opt4", "perusahaan / kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s2_p1_q3_1", "上班", "shàngbān", "berangkat kerja"),
            MatchPairItem("u12_s2_p1_q3_2", "下班", "xiàbān", "pulang kerja"),
            MatchPairItem("u12_s2_p1_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s2_p1_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangkat kerja",
        sentenceWithBlank = "上班 (________)",
        targetHanzi = "上班",
        targetPinyin = "shàngbān",
        correctAnswer = "shangban",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "b", "e", "i", "o", "u", "d", "j"),
        audioToSpeak = "上班"
    ),
    Exercise(
        id = "u12_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang kerja",
        sentenceWithBlank = "下班 (________)",
        targetHanzi = "下班",
        targetPinyin = "xiàbān",
        correctAnswer = "xiaban",
        keyboardKeys = listOf("x", "i", "a", "b", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "下班"
    ),
    Exercise(
        id = "u12_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 九 点 上班",
        targetPinyin = "Wǒ jiǔ diǎn shàngbān",
        targetTranslation = "Saya masuk kerja pukul sembilan.",
        options = listOf(
            "Saya masuk kerja pukul sembilan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya masuk kerja pukul sembilan.",
        audioToSpeak = "我九点上班。"
    ),
    Exercise(
        id = "u12_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班 后 一起 吃饭",
        targetPinyin = "Xiàbān hòu yìqǐ chīfàn",
        targetTranslation = "Sepulang kerja makan bersama yuk.",
        options = listOf(
            "Sepulang kerja makan bersama yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang kerja makan bersama yuk.",
        audioToSpeak = "下班后一起吃饭。"
    ),
    Exercise(
        id = "u12_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 九 点 上班",
        targetPinyin = "Wǒ jiǔ diǎn shàngbān",
        targetTranslation = "Saya masuk kerja pukul sembilan.",
        sentenceWithBlank = "Arti dari 「上班」 adalah ________.",
        options = listOf("berangkat kerja", "pulang kerja", "perusahaan", "bekerja"),
        correctAnswer = "berangkat kerja",
        audioToSpeak = "我九点上班。"
    ),
    Exercise(
        id = "u12_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya masuk kerja pukul sembilan.",
        targetHanzi = "我 九 点 上班",
        targetPinyin = "Wǒ jiǔ diǎn shàngbān",
        wordChips = listOf("点:diǎn", "上班:shàngbān", "我:Wǒ", "九:jiǔ"),
        correctAnswer = "我,九,点,上班",
        illustrationRes = 0,
        audioToSpeak = "我九点上班。"
    ),
    Exercise(
        id = "u12_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepulang kerja makan bersama yuk.",
        targetHanzi = "下班 后 一起 吃饭",
        targetPinyin = "Xiàbān hòu yìqǐ chīfàn",
        wordChips = listOf("下班:Xiàbān", "吃饭:chīfàn", "一起:yìqǐ", "后:hòu"),
        correctAnswer = "下班,后,一起,吃饭",
        audioToSpeak = "下班后一起吃饭。"
    )
)

val bab12Stage2Part2Exercises = listOf(
    Exercise(
        id = "u12_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上班",
        targetPinyin = "shàngbān",
        targetTranslation = "berangkat kerja",
        correctAnswer = "berangkat kerja",
        audioToSpeak = "上班",
        pictureOptions = listOf(
            PictureOption("u12_s2_p2_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u12_s2_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u12_s2_p2_p1_1", "berangkat kerja", "", R.drawable.art_pos_out, true),
            PictureOption("u12_s2_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u12_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下班",
        targetPinyin = "xiàbān",
        targetTranslation = "pulang kerja",
        correctAnswer = "pulang kerja",
        audioToSpeak = "下班",
        pictureOptions = listOf(
            PictureOption("u12_s2_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u12_s2_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u12_s2_p2_p2_1", "pulang kerja", "", R.drawable.art_fam_home, true),
            PictureOption("u12_s2_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u12_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u12_s2_p2_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s2_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u12_s2_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u12_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s2_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u12_s2_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u12_s2_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u12_s2_p2_q3_pc2_opt3", "perusahaan / kantor", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s2_p2_q3_1", "上班", "shàngbān", "berangkat kerja"),
            MatchPairItem("u12_s2_p2_q3_2", "下班", "xiàbān", "pulang kerja"),
            MatchPairItem("u12_s2_p2_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s2_p2_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangkat kerja",
        sentenceWithBlank = "上班 (________)",
        targetHanzi = "上班",
        targetPinyin = "shàngbān",
        correctAnswer = "shangban",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "b", "e", "i", "o", "u", "d", "j"),
        audioToSpeak = "上班"
    ),
    Exercise(
        id = "u12_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang kerja",
        sentenceWithBlank = "下班 (________)",
        targetHanzi = "下班",
        targetPinyin = "xiàbān",
        correctAnswer = "xiaban",
        keyboardKeys = listOf("x", "i", "a", "b", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "下班"
    ),
    Exercise(
        id = "u12_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我每天 坐 地铁 去 公司 上班",
        targetPinyin = "Wǒměitiān zuò dìtiě qù gōngsī shàngbān",
        targetTranslation = "Saya setiap hari naik MRT pergi kerja ke kantor.",
        options = listOf(
            "Saya setiap hari naik MRT pergi kerja ke kantor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap hari naik MRT pergi kerja ke kantor.",
        audioToSpeak = "我每天坐地铁去公司上班。"
    ),
    Exercise(
        id = "u12_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下班早 我们 去逛 超市 吧",
        targetPinyin = "Jīntiān xiàbānzǎo wǒmen qùguàng chāoshì ba",
        targetTranslation = "Hari ini pulang kerja awal, yuk kita ke supermarket.",
        options = listOf(
            "Hari ini pulang kerja awal, yuk kita ke supermarket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini pulang kerja awal, yuk kita ke supermarket.",
        audioToSpeak = "今天下班早我们去逛超市吧。"
    ),
    Exercise(
        id = "u12_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我每天 坐 地铁 去 公司 上班",
        targetPinyin = "Wǒměitiān zuò dìtiě qù gōngsī shàngbān",
        targetTranslation = "Saya setiap hari naik MRT pergi kerja ke kantor.",
        sentenceWithBlank = "Arti dari 「上班」 adalah ________.",
        options = listOf("berangkat kerja", "perusahaan", "pulang kerja", "bekerja"),
        correctAnswer = "berangkat kerja",
        audioToSpeak = "我每天坐地铁去公司上班。"
    ),
    Exercise(
        id = "u12_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya setiap hari naik MRT pergi kerja ke kantor.",
        targetHanzi = "我每天 坐 地铁 去 公司 上班",
        targetPinyin = "Wǒměitiān zuò dìtiě qù gōngsī shàngbān",
        wordChips = listOf("去:qù", "公司:gōngsī", "地铁:dìtiě", "上班:shàngbān", "坐:zuò", "我每天:Wǒměitiān"),
        correctAnswer = "我每天,坐,地铁,去,公司,上班",
        illustrationRes = 0,
        audioToSpeak = "我每天坐地铁去公司上班。"
    ),
    Exercise(
        id = "u12_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini pulang kerja awal, yuk kita ke supermarket.",
        targetHanzi = "今天 下班早 我们 去逛 超市 吧",
        targetPinyin = "Jīntiān xiàbānzǎo wǒmen qùguàng chāoshì ba",
        wordChips = listOf("超市:chāoshì", "吧:ba", "今天:Jīntiān", "去逛:qùguàng", "我们:wǒmen", "下班早:xiàbānzǎo"),
        correctAnswer = "今天,下班早,我们,去逛,超市,吧",
        audioToSpeak = "今天下班早我们去逛超市吧。"
    )
)
