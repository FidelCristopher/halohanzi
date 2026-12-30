package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 6: Marah, Menembak & Kalung
 * Kosakata: 愤怒 (fènnù), 射击 (shèjī), 项链 (xiàngliàn)
 */

val bab241Stage6Part1Exercises = listOf(
    Exercise(
        id = "u241_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "愤怒时先深呼吸让自己冷静下来",
        targetPinyin = "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái",
        targetTranslation = "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
        dialogueSpeakerText = "他在奥运会射击比赛中赢得金牌",
        dialogueSpeakerPinyin = "Tā zài Àoyùnhuì shèjī bǐsài zhōng yíngdé jīnpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("深呼吸:shēnhūxī", "先:xiān", "时:shí", "让自己:ràngzìjǐ", "愤怒:Fènnù", "下来:xiàlái", "冷静:lěngjìng"),
        correctAnswer = "愤怒,时,先,深呼吸,让自己,冷静,下来",
        audioToSpeak = "愤怒时先深呼吸让自己冷静下来。"
    ),
    Exercise(
        id = "u241_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他在奥运会射击比赛中赢得金牌",
        targetPinyin = "Tā zài Àoyùnhuì shèjī bǐsài zhōng yíngdé jīnpái",
        targetTranslation = "Dia memenangkan medali emas pada cabang menembak Olimpiade.",
        dialogueSpeakerText = "愤怒时先深呼吸让自己冷静下来",
        dialogueSpeakerPinyin = "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("金牌:jīnpái", "射击:shèjī", "在:zài", "比赛:bǐsài", "中:zhōng", "赢得:yíngdé", "奥运会:Àoyùnhuì", "他:Tā"),
        correctAnswer = "他,在,奥运会,射击,比赛,中,赢得,金牌",
        audioToSpeak = "他在奥运会射击比赛中赢得金牌。"
    ),
    Exercise(
        id = "u241_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "愤怒时先深呼吸让自己冷静下来",
        targetPinyin = "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái",
        targetTranslation = "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
        sentenceWithBlank = "____ 时 先 深呼吸 让自己 冷静 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("愤怒:Fènnù", "下来:xiàlái", "深呼吸:shēnhūxī", "先:xiān"),
        correctAnswer = "愤怒,下来",
        audioToSpeak = "愤怒时先深呼吸让自己冷静下来。"
    ),
    Exercise(
        id = "u241_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他在奥运会射击比赛中赢得金牌",
        targetPinyin = "Tā zài Àoyùnhuì shèjī bǐsài zhōng yíngdé jīnpái",
        targetTranslation = "Dia memenangkan medali emas pada cabang menembak Olimpiade.",
        sentenceWithBlank = "____ 在 奥运会 射击 比赛 中 赢得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "金牌:jīnpái", "射击:shèjī", "在:zài"),
        correctAnswer = "他,金牌",
        audioToSpeak = "他在奥运会射击比赛中赢得金牌。"
    ),
    Exercise(
        id = "u241_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愤怒",
        targetPinyin = "fènnù",
        targetTranslation = "marah / geram",
        correctAnswer = "marah / geram",
        audioToSpeak = "愤怒",
        pictureOptions = listOf(
            PictureOption("u241_s6_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u241_s6_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u241_s6_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u241_s6_p1_p1_1", "marah / geram", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u241_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "射击",
        targetPinyin = "shèjī",
        targetTranslation = "menembak (olahraga)",
        correctAnswer = "menembak (olahraga)",
        audioToSpeak = "射击",
        pictureOptions = listOf(
            PictureOption("u241_s6_p1_p2_1", "menembak (olahraga)", "", R.drawable.art_sport_fitness, true),
            PictureOption("u241_s6_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u241_s6_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u241_s6_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u241_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u241_s6_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u241_s6_p1_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s6_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u241_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s6_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u241_s6_p1_q3_pc2_opt2", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s6_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u241_s6_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u241_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s6_p1_q3_1", "愤怒", "fènnù", "marah / geram"),
            MatchPairItem("u241_s6_p1_q3_2", "射击", "shèjī", "menembak (olahraga)"),
            MatchPairItem("u241_s6_p1_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s6_p1_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "marah / geram",
        sentenceWithBlank = "愤怒 (________)",
        targetHanzi = "愤怒",
        targetPinyin = "fènnù",
        correctAnswer = "fennu",
        keyboardKeys = listOf("f", "e", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "愤怒"
    ),
    Exercise(
        id = "u241_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menembak (olahraga)",
        sentenceWithBlank = "射击 (________)",
        targetHanzi = "射击",
        targetPinyin = "shèjī",
        correctAnswer = "sheji",
        keyboardKeys = listOf("s", "h", "e", "j", "i", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "射击"
    ),
    Exercise(
        id = "u241_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "愤怒 时 先 深呼吸 让自己 冷静 下来",
        targetPinyin = "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái",
        targetTranslation = "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
        options = listOf(
            "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
        audioToSpeak = "愤怒时先深呼吸让自己冷静下来。"
    ),
    Exercise(
        id = "u241_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 奥运会 射击 比赛 中 赢得 金牌",
        targetPinyin = "Tā zài Àoyùnhuì shèjī bǐsài zhōng yíngdé jīnpái",
        targetTranslation = "Dia memenangkan medali emas pada cabang menembak Olimpiade.",
        options = listOf(
            "Dia memenangkan medali emas pada cabang menembak Olimpiade.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia memenangkan medali emas pada cabang menembak Olimpiade.",
        audioToSpeak = "他在奥运会射击比赛中赢得金牌。"
    ),
    Exercise(
        id = "u241_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "愤怒 时 先 深呼吸 让自己 冷静 下来",
        targetPinyin = "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái",
        targetTranslation = "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
        sentenceWithBlank = "Saat ________, tarik napas dalam dulu agar diri sendiri tenang.",
        options = listOf("marah", "pengawas", "pembagian kerja", "berkoordinasi"),
        correctAnswer = "marah",
        audioToSpeak = "愤怒时先深呼吸让自己冷静下来。"
    ),
    Exercise(
        id = "u241_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat marah, tarik napas dalam dulu agar diri sendiri tenang.",
        targetHanzi = "愤怒 时 先 深呼吸 让自己 冷静 下来",
        targetPinyin = "Fènnù shí xiān shēnhūxī ràngzìjǐ lěngjìng xiàlái",
        wordChips = listOf("深呼吸:shēnhūxī", "先:xiān", "时:shí", "让自己:ràngzìjǐ", "愤怒:Fènnù", "下来:xiàlái", "冷静:lěngjìng"),
        correctAnswer = "愤怒,时,先,深呼吸,让自己,冷静,下来",
        illustrationRes = 0,
        audioToSpeak = "愤怒时先深呼吸让自己冷静下来。"
    ),
    Exercise(
        id = "u241_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia memenangkan medali emas pada cabang menembak Olimpiade.",
        targetHanzi = "他 在 奥运会 射击 比赛 中 赢得 金牌",
        targetPinyin = "Tā zài Àoyùnhuì shèjī bǐsài zhōng yíngdé jīnpái",
        wordChips = listOf("金牌:jīnpái", "射击:shèjī", "在:zài", "比赛:bǐsài", "中:zhōng", "赢得:yíngdé", "奥运会:Àoyùnhuì", "他:Tā"),
        correctAnswer = "他,在,奥运会,射击,比赛,中,赢得,金牌",
        audioToSpeak = "他在奥运会射击比赛中赢得金牌。"
    )
)

val bab241Stage6Part2Exercises = listOf(
    Exercise(
        id = "u241_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "射击",
        targetPinyin = "shèjī",
        targetTranslation = "menembak (olahraga)",
        correctAnswer = "menembak (olahraga)",
        audioToSpeak = "射击",
        pictureOptions = listOf(
            PictureOption("u241_s6_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u241_s6_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u241_s6_p2_p1_1", "menembak (olahraga)", "", R.drawable.art_sport_fitness, true),
            PictureOption("u241_s6_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u241_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项链",
        targetPinyin = "xiàngliàn",
        targetTranslation = "kalung",
        correctAnswer = "kalung",
        audioToSpeak = "项链",
        pictureOptions = listOf(
            PictureOption("u241_s6_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u241_s6_p2_p2_1", "kalung", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u241_s6_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u241_s6_p2_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u241_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s6_p2_q3_pc1_opt3", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s6_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u241_s6_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u241_s6_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u241_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s6_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u241_s6_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u241_s6_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u241_s6_p2_q3_pc2_opt3", "berkoordinasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u241_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s6_p2_q3_1", "射击", "shèjī", "menembak (olahraga)"),
            MatchPairItem("u241_s6_p2_q3_2", "项链", "xiàngliàn", "kalung"),
            MatchPairItem("u241_s6_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s6_p2_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menembak (olahraga)",
        sentenceWithBlank = "射击 (________)",
        targetHanzi = "射击",
        targetPinyin = "shèjī",
        correctAnswer = "sheji",
        keyboardKeys = listOf("s", "h", "e", "j", "i", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "射击"
    ),
    Exercise(
        id = "u241_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalung",
        sentenceWithBlank = "项链 (________)",
        targetHanzi = "项链",
        targetPinyin = "xiàngliàn",
        correctAnswer = "xianglian",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "l", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "项链"
    ),
    Exercise(
        id = "u241_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 生日 时 我 送了 她 一条 项链",
        targetPinyin = "Māma shēngrì shí wǒ sòngle tā yìtiáo xiàngliàn",
        targetTranslation = "Saat ulang tahun Ibu, saya memberinya seuntai kalung.",
        options = listOf(
            "Saat ulang tahun Ibu, saya memberinya seuntai kalung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat ulang tahun Ibu, saya memberinya seuntai kalung.",
        audioToSpeak = "妈妈生日时我送了她一条项链。"
    ),
    Exercise(
        id = "u241_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 银色 项链 戴 起来 非常 优雅",
        targetPinyin = "Zhètiáo yínsè xiàngliàn dài qǐlái fēicháng yōuyǎ",
        targetTranslation = "Kalung perak ini terlihat sangat anggun saat dipakai.",
        options = listOf(
            "Kalung perak ini terlihat sangat anggun saat dipakai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalung perak ini terlihat sangat anggun saat dipakai.",
        audioToSpeak = "这条银色项链戴起来非常优雅。"
    ),
    Exercise(
        id = "u241_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 生日 时 我 送了 她 一条 项链",
        targetPinyin = "Māma shēngrì shí wǒ sòngle tā yìtiáo xiàngliàn",
        targetTranslation = "Saat ulang tahun Ibu, saya memberinya seuntai kalung.",
        sentenceWithBlank = "Arti dari 「射击」 adalah ________.",
        options = listOf("menembak (olahraga)", "pembagian kerja", "berkoordinasi", "pengawas"),
        correctAnswer = "menembak (olahraga)",
        audioToSpeak = "妈妈生日时我送了她一条项链。"
    ),
    Exercise(
        id = "u241_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ulang tahun Ibu, saya memberinya seuntai kalung.",
        targetHanzi = "妈妈 生日 时 我 送了 她 一条 项链",
        targetPinyin = "Māma shēngrì shí wǒ sòngle tā yìtiáo xiàngliàn",
        wordChips = listOf("项链:xiàngliàn", "生日:shēngrì", "时:shí", "她:tā", "我:wǒ", "妈妈:Māma", "一条:yìtiáo", "送了:sòngle"),
        correctAnswer = "妈妈,生日,时,我,送了,她,一条,项链",
        illustrationRes = 0,
        audioToSpeak = "妈妈生日时我送了她一条项链。"
    ),
    Exercise(
        id = "u241_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalung perak ini terlihat sangat anggun saat dipakai.",
        targetHanzi = "这条 银色 项链 戴 起来 非常 优雅",
        targetPinyin = "Zhètiáo yínsè xiàngliàn dài qǐlái fēicháng yōuyǎ",
        wordChips = listOf("起来:qǐlái", "项链:xiàngliàn", "非常:fēicháng", "戴:dài", "银色:yínsè", "这条:Zhètiáo", "优雅:yōuyǎ"),
        correctAnswer = "这条,银色,项链,戴,起来,非常,优雅",
        audioToSpeak = "这条银色项链戴起来非常优雅。"
    )
)
