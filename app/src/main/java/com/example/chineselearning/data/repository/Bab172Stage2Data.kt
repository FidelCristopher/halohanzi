package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage2Part1Exercises = listOf(
    Exercise(
        id = "u172_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "递",
        targetPinyin = "dì",
        targetTranslation = "mengoper / menyerahkan",
        correctAnswer = "mengoper / menyerahkan",
        audioToSpeak = "递",
        pictureOptions = listOf(
            PictureOption("u172_s2_p1_opt1_1", "mengoper / menyerahkan", "", R.drawable.art_pos_right, true),
            PictureOption("u172_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u172_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u172_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沟通",
        targetPinyin = "gōutōng",
        targetTranslation = "berkomunikasi",
        correctAnswer = "berkomunikasi",
        audioToSpeak = "沟通",
        pictureOptions = listOf(
            PictureOption("u172_s2_p1_opt2_1", "berkomunikasi", "", R.drawable.art_rel_couple, true),
            PictureOption("u172_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u172_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u172_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u172_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s2_p1_m3_1", "递", "dì", "mengoper / menyerahkan"),
            MatchPairItem("u172_s2_p1_m3_2", "沟通", "gōutōng", "berkomunikasi"),
            MatchPairItem("u172_s2_p1_m3_3", "挂号", "guàhào", "mendaftar antrean / tercatat"),
            MatchPairItem("u172_s2_p1_m3_4", "将近", "jiāngjìn", "hampir / mendekati")
        )
    ),

    Exercise(
        id = "u172_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoper / menyerahkan",
        sentenceWithBlank = "递 (________)",
        targetHanzi = "递",
        targetPinyin = "dì",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "递"
    ),

    Exercise(
        id = "u172_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkomunikasi",
        sentenceWithBlank = "沟通 (________)",
        targetHanzi = "沟通",
        targetPinyin = "gōutōng",
        correctAnswer = "goutong",
        keyboardKeys = listOf("g", "o", "u", "t", "n", "a", "e", "i", "h", "s", "l", "m"),
        audioToSpeak = "沟通"
    ),

    Exercise(
        id = "u172_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "麻烦 把 桌上 的 纸巾 递 给 我 一下 。",
        targetPinyin = "Máfan bǎ zhuōshàng de zhǐjīn dì gěi wǒ yíxià .",
        targetTranslation = "Tolong oper tisu di atas meja itu ke saya sebentar.",
        correctAnswer = "Tolong oper tisu di atas meja itu ke saya sebentar.",
        audioToSpeak = "麻烦把桌上的纸巾递给我一下。",
        options = listOf(
            "Tolong oper tisu di atas meja itu ke saya sebentar.",
            "Komunikasi yang baik bisa mencegah banyak kesalahpahaman.",
            "Sekarang mendaftar berobat di rumah sakit bisa lewat ponsel.",
            "Ia sudah menunggu di stasiun hampir satu jam."
        )
    ),

    Exercise(
        id = "u172_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "遇到 问题 时 ， 团队 成员 应该 多 沟通 。",
        targetPinyin = "Yùdào wèntí shí , tuánduì chéngyuán yīnggāi duō gōutōng .",
        targetTranslation = "Saat menghadapi masalah, anggota tim sebaiknya lebih banyak berkomunikasi.",
        correctAnswer = "Saat menghadapi masalah, anggota tim sebaiknya lebih banyak berkomunikasi.",
        illustrationRes = 0,
        audioToSpeak = "遇到问题时，团队成员应该多沟通。",
        options = listOf(
            "Saat menghadapi masalah, anggota tim sebaiknya lebih banyak berkomunikasi.",
            "Tolong serahkan formulir ini ke petugas loket.",
            "Saya mengirim surat penting itu lewat pos tercatat.",
            "Jarak dari rumah ke kantor hampir sepuluh kilometer."
        )
    ),

    Exercise(
        id = "u172_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia menyerahkan secangkir teh hangat kepada saya sambil tersenyum.",
        targetHanzi = "她 微笑 着 递 给 我 一 杯 热茶 。",
        targetPinyin = "Tā wēixiào zhe dì gěi wǒ yì bēi rèchá .",
        wordChips = listOf("她:Tā", "微笑:wēixiào", "着:zhe", "递:dì", "给:gěi", "我:wǒ", "一:yì", "杯:bēi", "热茶:rèchá", "。:."),
        correctAnswer = "她,微笑,着,递,给,我,一,杯,热茶,。",
        illustrationRes = 0,
        audioToSpeak = "她微笑着递给我一杯热茶。"
    ),

    Exercise(
        id = "u172_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Antara orang tua dan anak perlu berkomunikasi dengan sabar.",
        targetHanzi = "父母 和 孩子 之间 需要 耐心地 沟通 。",
        targetPinyin = "Fùmǔ hé háizi zhījiān xūyào nàixīnde gōutōng .",
        wordChips = listOf("父母:Fùmǔ", "和:hé", "孩子:háizi", "之间:zhījiān", "需要:xūyào", "耐心地:nàixīnde", "沟通:gōutōng", "。:."),
        correctAnswer = "父母,和,孩子,之间,需要,耐心地,沟通,。",
        audioToSpeak = "父母和孩子之间需要耐心地沟通。"
    ),

    Exercise(
        id = "u172_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melalui komunikasi telepon, kami cepat mencapai kesepakatan.",
        targetHanzi = "通过 电话 沟通 ， 我们 很快 达成 了 一致 。",
        targetPinyin = "Tōngguò diànhuà gōutōng , wǒmen hěnkuài dáchéng le yízhì .",
        wordChips = listOf("通过:Tōngguò", "电话:diànhuà", "沟通:gōutōng", "，:,", "我们:wǒmen", "很快:hěnkuài", "达成:dáchéng", "了:le", "一致:yízhì", "。:."),
        correctAnswer = "通过,电话,沟通,，,我们,很快,达成,了,一致,。",
        audioToSpeak = "通过电话沟通，我们很快达成了一致。"
    )
)

val bab172Stage2Part2Exercises = listOf(
    Exercise(
        id = "u172_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挂号",
        targetPinyin = "guàhào",
        targetTranslation = "mendaftar antrean / tercatat",
        correctAnswer = "mendaftar antrean / tercatat",
        audioToSpeak = "挂号",
        pictureOptions = listOf(
            PictureOption("u172_s2_p2_opt1_1", "mendaftar antrean / tercatat", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u172_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u172_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u172_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将近",
        targetPinyin = "jiāngjìn",
        targetTranslation = "hampir / mendekati",
        correctAnswer = "hampir / mendekati",
        audioToSpeak = "将近",
        pictureOptions = listOf(
            PictureOption("u172_s2_p2_opt2_1", "hampir / mendekati", "", R.drawable.art_calendar_clock, true),
            PictureOption("u172_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u172_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s2_p2_m3_1", "递", "dì", "mengoper / menyerahkan"),
            MatchPairItem("u172_s2_p2_m3_2", "沟通", "gōutōng", "berkomunikasi"),
            MatchPairItem("u172_s2_p2_m3_3", "挂号", "guàhào", "mendaftar antrean / tercatat"),
            MatchPairItem("u172_s2_p2_m3_4", "将近", "jiāngjìn", "hampir / mendekati")
        )
    ),

    Exercise(
        id = "u172_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaftar antrean / tercatat",
        sentenceWithBlank = "挂号 (________)",
        targetHanzi = "挂号",
        targetPinyin = "guàhào",
        correctAnswer = "guahao",
        keyboardKeys = listOf("g", "u", "a", "h", "o", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "挂号"
    ),

    Exercise(
        id = "u172_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hampir / mendekati",
        sentenceWithBlank = "将近 (________)",
        targetHanzi = "将近",
        targetPinyin = "jiāngjìn",
        correctAnswer = "jiangjin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "将近"
    ),

    Exercise(
        id = "u172_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 去 医院 看病 可以 提前 在 网上 挂号 。",
        targetPinyin = "Xiànzài qù yīyuàn kànbìng kěyǐ tíqián zài wǎngshàng guàhào .",
        targetTranslation = "Sekarang pergi berobat ke rumah sakit bisa daftar antrean online lebih dulu.",
        correctAnswer = "Sekarang pergi berobat ke rumah sakit bisa daftar antrean online lebih dulu.",
        audioToSpeak = "现在去医院看病可以提前在网上挂号。",
        options = listOf(
            "Sekarang pergi berobat ke rumah sakit bisa daftar antrean online lebih dulu.",
            "Acara diskusi ini berlangsung hampir dua jam.",
            "Tolong operkan pena itu kepada saya.",
            "Mereka sering berkomunikasi lewat pesan suara."
        )
    ),

    Exercise(
        id = "u172_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 这 座 城市 已经 生活 了 将近 五 年 。",
        targetPinyin = "Wǒ zài zhè zuò chéngshì yǐjīng shēnghuó le jiāngjìn wǔ nián .",
        targetTranslation = "Saya sudah tinggal di kota ini hampir lima tahun.",
        correctAnswer = "Saya sudah tinggal di kota ini hampir lima tahun.",
        illustrationRes = 0,
        audioToSpeak = "我在这座城市已经生活了将近五年。",
        options = listOf(
            "Saya sudah tinggal di kota ini hampir lima tahun.",
            "Pagi ini antrean pendaftaran di klinik sangat panjang.",
            "Ia menyerahkan kartu namanya dengan sopan.",
            "Komunikasi tatap muka terasa lebih akrab."
        )
    ),

    Exercise(
        id = "u172_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah mendaftarkan antrean untuk ibu, besok pagi pergi periksa.",
        targetHanzi = "我 已经 帮 妈妈 挂号 了 ， 明天 上午 去 检查 。",
        targetPinyin = "Wǒ yǐjīng bāng māma guàhào le , míngtiān shàngwǔ qù jiǎnchá .",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "帮:bāng", "妈妈:māma", "挂号:guàhào", "了:le", "，:,", "明天:míngtiān", "上午:shàngwǔ", "去:qù", "检查:jiǎnchá", "。:."),
        correctAnswer = "我,已经,帮,妈妈,挂号,了,，,明天,上午,去,检查,。",
        illustrationRes = 0,
        audioToSpeak = "我已经帮妈妈挂号了，明天上午去检查。"
    ),

    Exercise(
        id = "u172_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah peserta yang menghadiri seminar hari ini hampir tiga ratus orang.",
        targetHanzi = "今天 参加 讲座 的 人数 将近 三百 人 。",
        targetPinyin = "Jīntiān cānjiā jiǎngzuò de rénshù jiāngjìn sānbǎi rén .",
        wordChips = listOf("今天:Jīntiān", "参加:cānjiā", "讲座:jiǎngzuò", "的:de", "人数:rénshù", "将近:jiāngjìn", "三百:sānbǎi", "人:rén", "。:."),
        correctAnswer = "今天,参加,讲座,的,人数,将近,三百,人,。",
        audioToSpeak = "今天参加讲座的人数将近三百人。"
    ),

    Exercise(
        id = "u172_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami naik kereta selama hampir enam jam.",
        targetHanzi = "我们 坐 火车 坐 了 将近 六 个 小时 。",
        targetPinyin = "Wǒmen zuò huǒchē zuò le jiāngjìn liù ge xiǎoshí .",
        wordChips = listOf("我们:Wǒmen", "坐:zuò", "火车:huǒchē", "坐:zuò", "了:le", "将近:jiāngjìn", "六:liù", "个:ge", "小时:xiǎoshí", "。:."),
        correctAnswer = "我们,坐,火车,坐,了,将近,六,个,小时,。",
        audioToSpeak = "我们坐火车坐了将近六个小时。"
    )
)
