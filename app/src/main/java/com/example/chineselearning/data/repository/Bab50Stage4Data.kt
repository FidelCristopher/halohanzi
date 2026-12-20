package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab50Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (后天 -> lusa)
    Exercise(
        id = "u50_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后天",
        targetPinyin = "hòutiān",
        targetTranslation = "lusa",
        correctAnswer = "lusa",
        audioToSpeak = "后天",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_opt1", "lusa", "", R.drawable.ic_cal_tomorrow, true),
            PictureOption("u50_s4_p1_opt2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u50_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Lusa sore perusahaan adakan pelatihan.)
    Exercise(
        id = "u50_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lusa sore perusahaan menggelar pembukaan pelatihan karyawan.",
        targetHanzi = "后天 下午 公司 举行 员工 培训 开幕 。",
        targetPinyin = "Hòutiān xiàwǔ gōngsī jǔxíng yuángōng péixùn kāimù .",
        wordChips = listOf("后天:Hòutiān", "下午:xiàwǔ", "公司:gōngsī", "举行:jǔxíng", "员工:yuángōng", "培训:péixùn", "开幕:kāimù", "。:."),
        correctAnswer = "后天,下午,公司,举行,员工,培训,开幕,。",
        audioToSpeak = "后天下午公司将举行新入职员工岗位培训开班仪式。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lusa & Dua Tahun Depan)
    Exercise(
        id = "u50_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p1_m1", "后天", "hòutiān", "lusa mendatang"),
            MatchPairItem("u50_s4_p1_m2", "后年", "hòunián", "dua tahun lagi"),
            MatchPairItem("u50_s4_p1_m3", "培训", "péixùn", "pelatihan"),
            MatchPairItem("u50_s4_p1_m4", "开幕", "kāimù", "pembukaan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lusa -> hòutiān)
    Exercise(
        id = "u50_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lusa",
        sentenceWithBlank = "后天 (________)",
        targetHanzi = "后天",
        targetPinyin = "hòutiān",
        correctAnswer = "houtian",
        keyboardKeys = listOf("h", "o", "u", "t", "i", "a", "n", "e", "b", "d", "g", "j"),
        audioToSpeak = "后天"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka akan lulus lancar pada musim panas dua tahun depan.",
        targetHanzi = "他们 将 在 后年 夏天 顺利 毕业 。",
        targetPinyin = "Tāmen jiāng zài hòunián xiàtiān shùnlì bìyè .",
        wordChips = listOf("他们:Tāmen", "将:jiāng", "在:zài", "后年:hòunián", "夏天:xiàtiān", "顺利:shùnlì", "毕业:bìyè", "。:."),
        correctAnswer = "他们,将,在,后年,夏天,顺利,毕业,。",
        illustrationRes = 0,
        audioToSpeak = "按照学制规划，这批优秀的研究生将在后年夏天毕业。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后天 我们 坐 高铁 出发 去 上海 。",
        targetPinyin = "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .",
        targetTranslation = "Lusa kami naik kereta cepat berangkat ke Shanghai.",
        correctAnswer = "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .\n后天 我们 坐 高铁 出发 去 上海 。",
        options = listOf(
            "Hòutiān wǒmen zuò gāotiě chūfā qù Shànghǎi .\n后天 我们 坐 高铁 出发 去 上海 。",
            "Míngtiān tāmen chéng fēijī qǐchéng wǎng Běijīng .\n明天 他们 乘 飞机 启程 往 北京 。",
            "Dàhòutiān dàjiā dā yóulún yuǎnháng fù Hǎinán .\n大后天 大家 搭 邮轮 远航 赴 海南 。"
        ),
        audioToSpeak = "后天我们坐高铁出发去上海。"
    ),

    // 7. Soal 7: Pilihan Gambar (后年 -> dua tahun depan)
    Exercise(
        id = "u50_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        targetTranslation = "dua tahun lagi",
        correctAnswer = "dua tahun lagi",
        audioToSpeak = "后年",
        pictureOptions = listOf(
            PictureOption("u50_s4_p1_opt7_1", "dua tahun lagi", "", R.drawable.ic_cal_next_year, true),
            PictureOption("u50_s4_p1_opt7_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u50_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (dua tahun depan -> hòunián)
    Exercise(
        id = "u50_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dua tahun lagi",
        sentenceWithBlank = "后年 (________)",
        targetHanzi = "后年",
        targetPinyin = "hòunián",
        correctAnswer = "hounian",
        keyboardKeys = listOf("h", "o", "u", "n", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "后年"
    ),

    // 9. Soal 9: Susun Kalimat (GOR baru akan resmi selesai dua tahun lagi.)
    Exercise(
        id = "u50_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gedung olahraga baru akan resmi selesai dua tahun mendatang.",
        targetHanzi = "新 体育馆 将 在 后年 正式 竣工 。",
        targetPinyin = "Xīn tǐyùguǎn jiāng zài hòunián zhèngshì jùngōng .",
        wordChips = listOf("新:Xīn", "体育馆:tǐyùguǎn", "将:jiāng", "在:zài", "后年:hòunián", "正式:zhèngshì", "竣工:jùngōng", "。:."),
        correctAnswer = "新,体育馆,将,在,后年,正式,竣工,。",
        audioToSpeak = "新体育馆将在后年正式竣工。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lusa & Dua Tahun Depan)
    Exercise(
        id = "u50_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p1_m10_1", "后天", "hòutiān", "lusa"),
            MatchPairItem("u50_s4_p1_m10_2", "后年", "hòunián", "dua tahun lagi"),
            MatchPairItem("u50_s4_p1_m3", "高铁", "gāotiě", "kereta cepat"),
            MatchPairItem("u50_s4_p1_m4", "竣工", "jùngōng", "selesai rampung")
        )
    )
)

val bab50Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (刚才 -> tadi / baru saja)
    Exercise(
        id = "u50_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚才",
        targetPinyin = "gāngcái",
        targetTranslation = "tadi",
        correctAnswer = "tadi",
        audioToSpeak = "刚才",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_opt1", "tadi", "", R.drawable.ic_time_now, true),
            PictureOption("u50_s4_p2_opt2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u50_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Surat di meja tadi baru saja diambil.)
    Exercise(
        id = "u50_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Surat yang ditaruh di meja tadi diambil pergi.",
        targetHanzi = "刚才 放在 桌上 的 信件 被 取走 。",
        targetPinyin = "Gāngcái fàngzài zhuōshang de xìnjiàn bèi qǔzǒu .",
        wordChips = listOf("刚才:Gāngcái", "放在:fàngzài", "桌上:zhuōshang", "的:de", "信件:xìnjiàn", "被:bèi", "取走:qǔzǒu", "。:."),
        correctAnswer = "刚才,放在,桌上,的,信件,被,取走,。",
        audioToSpeak = "刚才放在办公桌上的那份加急信件被前台服务员取走了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tadi & Baru Saja)
    Exercise(
        id = "u50_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p2_m1", "刚才", "gāngcái", "baru saja tadi"),
            MatchPairItem("u50_s4_p2_m2", "刚", "gāng", "baru saja (seketika)"),
            MatchPairItem("u50_s4_p2_m3_1", "进站", "jìnzhàn", "masuk peron"),
            MatchPairItem("u50_s4_p2_m4", "停稳", "tíngwěn", "berhenti stabil")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tadi -> gāngcái)
    Exercise(
        id = "u50_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tadi / baru saja",
        sentenceWithBlank = "刚才 (________)",
        targetHanzi = "刚才",
        targetPinyin = "gāngcái",
        correctAnswer = "gangcai",
        keyboardKeys = listOf("g", "a", "n", "c", "i", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "刚才"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kereta baru saja masuk stasiun penumpang antre turun.",
        targetHanzi = "列车 刚 进站 ， 旅客 就 排队 下车 。",
        targetPinyin = "Lièchē gāng jìnzhàn , lǚkè jiù páiduì xiàchē .",
        wordChips = listOf("列车:Lièchē", "刚:gāng", "进站:jìnzhàn", "，:,", "旅客:lǚkè", "就:jiù", "排队:páiduì", "下车:xiàchē", "。:."),
        correctAnswer = "列车,刚,进站,，,旅客,就,排队,下车,。",
        illustrationRes = 0,
        audioToSpeak = "列车刚缓缓进站停稳，旅客们就秩序井然地排队下车。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 是 谁 在 门 外 叫 我 ？",
        targetPinyin = "Gāngcái shì shuí zài mén wài jiào wǒ ?",
        targetTranslation = "Tadi siapa yang memanggil saya di luar pintu?",
        correctAnswer = "Gāngcái shì shuí zài mén wài jiào wǒ ?\n刚才 是 谁 在 门 外 叫 我 ？",
        options = listOf(
            "Gāngcái shì shuí zài mén wài jiào wǒ ?\n刚才 是 谁 在 门 外 叫 我 ？",
            "Gāngcái shì shuí zài chuāng qián qiāo mén ?\n刚才 是 谁 在 窗 前 敲 门 ？",
            "Fāngcái shì shuí zài lóu xià huàn tā ?\n方才 是 谁 在 楼 下 唤 他 ？"
        ),
        audioToSpeak = "刚才谁在门外叫我？"
    ),

    // 7. Soal 7: Pilihan Gambar (刚 -> baru saja)
    Exercise(
        id = "u50_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚",
        targetPinyin = "gāng",
        targetTranslation = "baru saja",
        correctAnswer = "baru saja",
        audioToSpeak = "刚",
        pictureOptions = listOf(
            PictureOption("u50_s4_p2_opt7_1", "baru saja", "", R.drawable.ic_time_moment, true),
            PictureOption("u50_s2_p1_opt1", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u50_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (baru saja -> gāng)
    Exercise(
        id = "u50_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚 (________)",
        targetHanzi = "刚",
        targetPinyin = "gāng",
        correctAnswer = "gang",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "刚"
    ),

    // 9. Soal 9: Susun Kalimat (Saya baru sampai rumah telepon berdering.)
    Exercise(
        id = "u50_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya baru saja sampai di rumah, telepon pun berdering.",
        targetHanzi = "我 刚 到 家 ， 电话 就 响起 。",
        targetPinyin = "Wǒ gāng dào jiā , diànhuà jiù xiǎngqǐ .",
        wordChips = listOf("我:Wǒ", "刚:gāng", "到:dào", "家:jiā", "，:,", "电话:diànhuà", "就:jiù", "响起:xiǎngqǐ", "。:."),
        correctAnswer = "我,刚,到,家,，,电话,就,响起,。",
        audioToSpeak = "我刚到家，电话就响起。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tadi & Baru Saja)
    Exercise(
        id = "u50_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s4_p2_m10_1", "刚才", "gāngcái", "tadi"),
            MatchPairItem("u50_s4_p2_m10_2", "刚", "gāng", "baru saja"),
            MatchPairItem("u50_s4_p2_m3", "下车", "xiàchē", "turun kendaraan"),
            MatchPairItem("u50_s4_p2_m4", "响起", "xiǎngqǐ", "berdering")
        )
    )
)
