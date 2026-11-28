package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab45Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (发烧 -> demam)
    Exercise(
        id = "u45_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        targetTranslation = "demam",
        correctAnswer = "demam",
        audioToSpeak = "发烧",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_opt1", "demam", "", R.drawable.ic_med_thermometer_fever, true),
            PictureOption("u45_s2_p1_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mengukur suhu, anak demam.)
    Exercise(
        id = "u45_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah diukur suhu badannya, anak itu demam.",
        targetHanzi = "量 了 体温 ， 孩子 发烧 了 。",
        targetPinyin = "Liáng le tǐwēn , háizi fāshāo le .",
        wordChips = listOf("量:liáng", "了:le", "体温:tǐwēn", "，:,", "孩子:háizi", "发烧:fāshāo", "了:le", "。:."),
        correctAnswer = "量,了,体温,，,孩子,发烧,了,。",
        audioToSpeak = "量了一下体温，孩子发烧到了三十八度五。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Demam & Flu)
    Exercise(
        id = "u45_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p1_m1", "发烧", "fāshāo", "demam"),
            MatchPairItem("u45_s2_p1_m2", "感冒", "gǎnmào", "flu / masuk angin"),
            MatchPairItem("u45_s2_p1_m3", "体温", "tǐwēn", "suhu badan"),
            MatchPairItem("u45_s2_p1_m4", "换季", "huànjì", "ganti musim")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (demam -> fāshāo)
    Exercise(
        id = "u45_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demam",
        sentenceWithBlank = "发烧 (________)",
        targetHanzi = "发烧",
        targetPinyin = "fāshāo",
        correctAnswer = "fashao",
        keyboardKeys = listOf("f", "a", "s", "h", "o", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "发烧"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca jadi dingin, mudah terserang flu.",
        targetHanzi = "天气 变 冷 ， 很 容易 着凉 感冒 。",
        targetPinyin = "Tiānqì biàn lěng , hěn róngyì zháoliáng gǎnmào .",
        wordChips = listOf("天气:tiānqì", "变:biàn", "冷:lěng", "，:,", "很:hěn", "容易:róngyì", "着凉:zháoliáng", "感冒:gǎnmào", "。:."),
        correctAnswer = "天气,变,冷,，,很,容易,着凉,感冒,。",
        illustrationRes = 0,
        audioToSpeak = "换季的时候气温骤降，很容易着凉感冒。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 昨天 淋雨 ， 今天 感冒 发烧 了 。",
        targetPinyin = "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .",
        targetTranslation = "Kemarin dia kehujanan, hari ini flu dan demam.",
        correctAnswer = "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .\n他 昨天 淋雨 ， 今天 感冒 发烧 了 。",
        options = listOf(
            "Tā zuótiān línyǔ , jīntiān gǎnmào fāshāo le .\n他 昨天 淋雨 ， 今天 感冒 发烧 了 。",
            "Tā zuówǎn zháoliáng , jīntiān tóuténg fāshāo le .\n他 昨晚 着凉 ， 今天 头疼 发烧 了 。",
            "Tā qiántiān shòudòng , jīntiān késou fārè le .\n他 前天 受冻 ， 今天 咳嗽 发热 了 。"
        ),
        audioToSpeak = "他昨天淋雨，今天感冒发烧了。"
    ),

    // 7. Soal 7: Pilihan Gambar (感冒 -> flu / masuk angin)
    Exercise(
        id = "u45_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感冒",
        targetPinyin = "gǎnmào",
        targetTranslation = "flu / masuk angin",
        correctAnswer = "flu / masuk angin",
        audioToSpeak = "感冒",
        pictureOptions = listOf(
            PictureOption("u45_s2_p1_opt7_1", "flu / masuk angin", "", R.drawable.ic_med_thermometer_fever, true),
            PictureOption("u45_s2_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (flu -> gǎnmào)
    Exercise(
        id = "u45_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "flu / masuk angin",
        sentenceWithBlank = "感冒 (________)",
        targetHanzi = "感冒",
        targetPinyin = "gǎnmào",
        correctAnswer = "ganmao",
        keyboardKeys = listOf("g", "a", "n", "m", "o", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "感冒"
    ),

    // 9. Soal 9: Susun Kalimat (Saat flu harus banyak minum air hangat.)
    Exercise(
        id = "u45_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika flu harus banyak minum air hangat.",
        targetHanzi = "感冒 的 时候 要 多 喝 热水 。",
        targetPinyin = "Gǎnmào de shíhou yào duō hē rèshuǐ .",
        wordChips = listOf("感冒:gǎnmào", "的:de", "时候:shíhou", "要:yào", "多:duō", "喝:hē", "热水:rèshuǐ", "。:."),
        correctAnswer = "感冒,的,时候,要,多,喝,热水,。",
        audioToSpeak = "感冒的时候要多喝热水。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Demam & Flu)
    Exercise(
        id = "u45_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p1_m10_1", "发烧", "fāshāo", "demam"),
            MatchPairItem("u45_s2_p1_m10_2", "感冒", "gǎnmào", "flu"),
            MatchPairItem("u45_s2_p1_m3", "热水", "rèshuǐ", "air panas"),
            MatchPairItem("u45_s2_p1_m4", "容易", "róngyì", "mudah")
        )
    )
)

val bab45Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (检查 -> memeriksa)
    Exercise(
        id = "u45_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "检查",
        targetPinyin = "jiǎnchá",
        targetTranslation = "memeriksa",
        correctAnswer = "memeriksa",
        audioToSpeak = "检查",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_opt1", "memeriksa", "", R.drawable.art_person_dokter, true),
            PictureOption("u45_s2_p2_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dokter memeriksa tubuh pasien dengan cermat.)
    Exercise(
        id = "u45_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memeriksa tubuh pasien dengan teliti.",
        targetHanzi = "医生 仔细 检查 病人 的 身体 。",
        targetPinyin = "Yīshēng zǐxì jiǎnchá bìngrén de shēntǐ .",
        wordChips = listOf("医生:yīshēng", "仔细:zǐxì", "检查:jiǎnchá", "病人:bìngrén", "的:de", "身体:shēntǐ", "。:."),
        correctAnswer = "医生,仔细,检查,病人,的,身体,。",
        audioToSpeak = "医生拿起听诊器仔细地检查病人的肺部心音。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memeriksa & Merasa)
    Exercise(
        id = "u45_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p2_m1", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u45_s2_p2_m2", "感到", "gǎndào", "merasa / merasakan"),
            MatchPairItem("u45_s2_p2_m3", "仔细", "zǐxì", "teliti"),
            MatchPairItem("u45_s2_p2_m4", "疲劳", "píláo", "lelah letih")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memeriksa -> jiǎnchá)
    Exercise(
        id = "u45_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memeriksa",
        sentenceWithBlank = "检查 (________)",
        targetHanzi = "检查",
        targetPinyin = "jiǎnchá",
        correctAnswer = "jiancha",
        keyboardKeys = listOf("j", "i", "a", "n", "c", "h", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "检查"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah kerja dokter merasa sangat lelah.",
        targetHanzi = "工作 之后 ， 医生 感到 非常 疲劳 。",
        targetPinyin = "Gōngzuò zhīhòu , yīshēng gǎndào fēicháng píláo .",
        wordChips = listOf("工作:gōngzuò", "之后:zhīhòu", "，:,", "医生:yīshēng", "感到:gǎndào", "非常:fēicháng", "疲劳:píláo", "。:."),
        correctAnswer = "工作,之后,，,医生,感到,非常,疲劳,。",
        illustrationRes = 0,
        audioToSpeak = "经过一整天紧张的手术，主治医生感到非常疲劳。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 检查 结果 证明 他 很 健康 。",
        targetPinyin = "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .",
        targetTranslation = "Hasil pemeriksaan tubuh membuktikan dia sehat.",
        correctAnswer = "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .\n身体 检查 结果 证明 他 很 健康 。",
        options = listOf(
            "Shēntǐ jiǎnchá jiéguǒ zhèngmíng tā hěn jiànkāng .\n身体 检查 结果 证明 他 很 健康 。",
            "Xīnlǐ cèpíng jiélùn zhèngshí tā hěn lèguān .\n心理 测评 结论 证实 她 很 乐观 。",
            "Chángguī tǐjiǎn bàogào xiǎnshì tā hěn jiànzhuàng .\n常规 体检 报告 显示 他 很 健壮 。"
        ),
        audioToSpeak = "身体检查结果证明他很健康。"
    ),

    // 7. Soal 7: Pilihan Gambar (感到 -> merasa)
    Exercise(
        id = "u45_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        targetTranslation = "merasa",
        correctAnswer = "merasa",
        audioToSpeak = "感到",
        pictureOptions = listOf(
            PictureOption("u45_s2_p2_opt7_1", "merasa", "", R.drawable.art_child_boy, true),
            PictureOption("u45_s2_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (merasa -> gǎndào)
    Exercise(
        id = "u45_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merasa",
        sentenceWithBlank = "感到 (________)",
        targetHanzi = "感到",
        targetPinyin = "gǎndào",
        correctAnswer = "gandao",
        keyboardKeys = listOf("g", "a", "n", "d", "o", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "感到"
    ),

    // 9. Soal 9: Susun Kalimat (Melihat anak pulih, ibu merasa gembira.)
    Exercise(
        id = "u45_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat anak pulih sembuh, ibu merasa sangat senang.",
        targetHanzi = "看到 孩子 康复 ， 妈妈 感到 高兴 。",
        targetPinyin = "Kàndào háizi kāngfù , māma gǎndào gāoxìng .",
        wordChips = listOf("看到:kàndào", "孩子:háizi", "康复:kāngfù", "，:,", "妈妈:māma", "感到:gǎndào", "高兴:gāoxìng", "。:."),
        correctAnswer = "看到,孩子,康复,，,妈妈,感到,高兴,。",
        audioToSpeak = "看到孩子康复，妈妈感到高兴。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Periksa & Merasa)
    Exercise(
        id = "u45_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s2_p2_m10_1", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u45_s2_p2_m10_2", "感到", "gǎndào", "merasa"),
            MatchPairItem("u45_s2_p2_m3", "结果", "jiéguǒ", "hasil"),
            MatchPairItem("u45_s2_p2_m4", "康复", "kāngfù", "sembuh")
        )
    )
)
