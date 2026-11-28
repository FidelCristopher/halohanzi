package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab45Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (注意 -> memperhatikan)
    Exercise(
        id = "u45_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        targetTranslation = "memperhatikan",
        correctAnswer = "memperhatikan",
        audioToSpeak = "注意",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_opt1", "memperhatikan", "", R.drawable.ic_comm_understand, true),
            PictureOption("u45_s5_p1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Selama minum obat harus jaga makan.)
    Exercise(
        id = "u45_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama minum obat harus memperhatikan makanan hambar.",
        targetHanzi = "吃药 期间 一定 要 注意 饮食 清淡 。",
        targetPinyin = "Chīyào qījiān yídìng yào zhùyì yǐnshí qīngdàn .",
        wordChips = listOf("吃药:Chīyào", "期间:qījiān", "一定:yídìng", "要:yào", "注意:zhùyì", "饮食:yǐnshí", "清淡:qīngdàn", "。:."),
        correctAnswer = "吃药,期间,一定,要,注意,饮食,清淡,。",
        audioToSpeak = "服药期间请务必严格注意饮食清淡禁辛辣。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Perhatian & Dalam Hati)
    Exercise(
        id = "u45_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p1_m1", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u45_s5_p1_m2", "心里", "xīnlǐ", "dalam hati"),
            MatchPairItem("u45_s5_p1_m3", "饮食", "yǐnshí", "pola makan"),
            MatchPairItem("u45_s5_p1_m4", "轻松", "qīngsōng", "santai lega")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memperhatikan -> zhùyì)
    Exercise(
        id = "u45_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperhatikan",
        sentenceWithBlank = "注意 (________)",
        targetHanzi = "注意",
        targetPinyin = "zhùyì",
        correctAnswer = "zhuyi",
        keyboardKeys = listOf("z", "h", "u", "y", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "注意"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar hasil periksa, di hatinya merasa lega.",
        targetHanzi = "听到 诊断 结果 ， 他 心里 感到 轻松 。",
        targetPinyin = "Tīngdào zhěnduàn jiéguǒ , tā xīnlǐ gǎndào qīngsōng .",
        wordChips = listOf("听到:Tīngdào", "诊断:zhěnduàn", "结果:jiéguǒ", "，:,", "他:tā", "心里:xīnlǐ", "感到:gǎndào", "轻松:qīngsōng", "。:."),
        correctAnswer = "听到,诊断,结果,，,他,心里,感到,轻松,。",
        illustrationRes = 0,
        audioToSpeak = "听到身体无恙的诊断结论，他心里感到一块石头落了地。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨天 路滑 ， 走路 一定 要 注意 安全 。",
        targetPinyin = "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .",
        targetTranslation = "Hari hujan jalan licin, berjalan harus berhati-hati.",
        correctAnswer = "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .\n雨天 路滑 ， 走路 一定 要 注意 安全 。",
        options = listOf(
            "Yǔtiān lùhuá , zǒulù yídìng yào zhùyì ānquán .\n雨天 路滑 ， 走路 一定 要 注意 安全 。",
            "Wùdà fēngkuáng , xíngchuán yídìng yào guānzhù qìxiàng .\n雾大 风狂 ， 行船 一定 要 关注 气象 。",
            "Xuěhòu pōdǒu , dēngshān yídìng yào fángbèi huázhuì .\n雪厚 坡陡 ， 登山 一定 要 防备 滑坠 。"
        ),
        audioToSpeak = "雨天路滑，走路一定要注意安全。"
    ),

    // 7. Soal 7: Pilihan Gambar (心里 -> dalam hati)
    Exercise(
        id = "u45_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心里",
        targetPinyin = "xīnlǐ",
        targetTranslation = "dalam hati",
        correctAnswer = "dalam hati",
        audioToSpeak = "心里",
        pictureOptions = listOf(
            PictureOption("u45_s5_p1_opt7_1", "dalam hati", "", R.drawable.art_child_girl, true),
            PictureOption("u45_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s5_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (dalam hati -> xīnlǐ)
    Exercise(
        id = "u45_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam hati",
        sentenceWithBlank = "心里 (________)",
        targetHanzi = "心里",
        targetPinyin = "xīnlǐ",
        correctAnswer = "xinli",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "心里"
    ),

    // 9. Soal 9: Susun Kalimat (Di hati dia sering merindukan kesehatan orang tua.)
    Exercise(
        id = "u45_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hati dia sering memikirkan kesehatan orang tuanya.",
        targetHanzi = "他 心里 常常 挂念 父母 的 健康 。",
        targetPinyin = "Tā xīnlǐ chángcháng guàniàn fùmǔ de jiànkāng .",
        wordChips = listOf("他:Tā", "心里:xīnlǐ", "常常:chángcháng", "挂念:guàniàn", "父母:fùmǔ", "的:de", "健康:jiànkāng", "。:."),
        correctAnswer = "他,心里,常常,挂念,父母,的,健康,。",
        audioToSpeak = "他心里常常挂念父母的健康。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Perhatian & Batin)
    Exercise(
        id = "u45_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p1_m10_1", "注意", "zhùyì", "memperhatikan"),
            MatchPairItem("u45_s5_p1_m10_2", "心里", "xīnlǐ", "dalam hati"),
            MatchPairItem("u45_s5_p1_m3", "安全", "ānquán", "keselamatan"),
            MatchPairItem("u45_s5_p1_m4", "挂念", "guàniàn", "memikirkan")
        )
    )
)

val bab45Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (重要 -> penting)
    Exercise(
        id = "u45_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        targetTranslation = "penting",
        correctAnswer = "penting",
        audioToSpeak = "重要",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_opt1", "penting", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s5_p2_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dalam hidup kesehatan tubuh paling penting.)
    Exercise(
        id = "u45_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hidup manusia kesehatan tubuh paling penting.",
        targetHanzi = "在 人生 中 ， 身体 健康 最 重要 。",
        targetPinyin = "Zài rénshēng zhōng , shēntǐ jiànkāng zuì zhòngyào .",
        wordChips = listOf("在:Zài", "人生:rénshēng", "中:zhōng", "，:,", "身体:shēntǐ", "健康:jiànkāng", "最:zuì", "重要:zhòngyào", "。:."),
        correctAnswer = "在,人生,中,，,身体,健康,最,重要,。",
        audioToSpeak = "在人的一生中，身体健康永远是最重要的财富。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Penting & Dampak)
    Exercise(
        id = "u45_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p2_m1", "重要", "zhòngyào", "penting / krusial"),
            MatchPairItem("u45_s5_p2_m2", "影响", "yǐngxiǎng", "dampak pengaruh"),
            MatchPairItem("u45_s5_p2_m3", "睡眠", "shuìmián", "tidur"),
            MatchPairItem("u45_s5_p2_m4", "财富", "cáifù", "kekayaan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (penting -> zhòngyào)
    Exercise(
        id = "u45_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penting",
        sentenceWithBlank = "重要 (________)",
        targetHanzi = "重要",
        targetPinyin = "zhòngyào",
        correctAnswer = "zhongyao",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "a", "e", "i", "u", "b", "d"),
        audioToSpeak = "重要"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kurang tidur akan berdampak buruk pada imun tubuh.",
        targetHanzi = "缺少 睡眠 会 严重 影响 身体 免疫力 。",
        targetPinyin = "Quēshǎo shuìmián huì yánzhòng yǐngxiǎng shēntǐ miǎnyìlì .",
        wordChips = listOf("缺少:Quēshǎo", "睡眠:shuìmián", "会:huì", "严重:yánzhòng", "影响:yǐngxiǎng", "身体:shēntǐ", "免疫力:miǎnyìlì", "。:."),
        correctAnswer = "缺少,睡眠,会,严重,影响,身体,免疫力,。",
        illustrationRes = 0,
        audioToSpeak = "长期睡眠不足会对身体免疫力产生非常严重的不良影响。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 好 心情 对 健康 有 积极 影响 。",
        targetPinyin = "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .",
        targetTranslation = "Menjaga suasana hati baik berdampak positif bagi kesehatan.",
        correctAnswer = "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .\n保持 好 心情 对 健康 有 积极 影响 。",
        options = listOf(
            "Bǎochí hǎo xīnqíng duì jiànkāng yǒu jījí yǐngxiǎng .\n保持 好 心情 对 健康 有 积极 影响 。",
            "Jiānchí qín yùndòng duì tǐnéng yǒu xiǎnzhù tígāo .\n坚持 勤 运动 对 体能 有 显著 提高 。",
            "Bǎochí héng yǐnshí duì wèicháng yǒu liánghǎo tiáolǐ .\n保持 衡 饮食 对 胃肠 有 良好 调理 。"
        ),
        audioToSpeak = "保持好心情对健康有积极影响。"
    ),

    // 7. Soal 7: Pilihan Gambar (影响 -> dampak / pengaruh)
    Exercise(
        id = "u45_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        targetTranslation = "dampak",
        correctAnswer = "dampak",
        audioToSpeak = "影响",
        pictureOptions = listOf(
            PictureOption("u45_s5_p2_opt7_1", "dampak", "", R.drawable.ic_med_bed_rest, true),
            PictureOption("u45_s5_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u45_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (dampak -> yǐngxiǎng)
    Exercise(
        id = "u45_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dampak / pengaruh",
        sentenceWithBlank = "影响 (________)",
        targetHanzi = "影响",
        targetPinyin = "yǐngxiǎng",
        correctAnswer = "yingxiang",
        keyboardKeys = listOf("y", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "影响"
    ),

    // 9. Soal 9: Susun Kalimat (Nutrisi baik sangat penting bagi pemulihan pasien.)
    Exercise(
        id = "u45_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nutrisi yang baik sangat penting bagi pemulihan pasien.",
        targetHanzi = "良好 营养 对 病人 康复 非常 重要 。",
        targetPinyin = "Liánghǎo yíngyǎng duì bìngrén kāngfù fēicháng zhòngyào .",
        wordChips = listOf("良好:Liánghǎo", "营养:yíngyǎng", "对:duì", "病人:bìngrén", "康复:kāngfù", "非常:fēicháng", "重要:zhòngyào", "。:."),
        correctAnswer = "良好,营养,对,病人,康复,非常,重要,。",
        audioToSpeak = "良好营养对病人康复非常重要。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kesehatan Bab 45)
    Exercise(
        id = "u45_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s5_p2_m10_1", "病人", "bìngrén", "pasien"),
            MatchPairItem("u45_s5_p2_m10_2", "健康", "jiànkāng", "kesehatan"),
            MatchPairItem("u45_s5_p2_m3", "重要", "zhòngyào", "penting"),
            MatchPairItem("u45_s5_p2_m4", "影响", "yǐngxiǎng", "dampak / pengaruh")
        )
    )
)
