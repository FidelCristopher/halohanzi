package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage4Part1Exercises = listOf(
    Exercise(
        id = "u56_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陪",
        targetPinyin = "péi",
        targetTranslation = "menemani",
        correctAnswer = "menemani",
        audioToSpeak = "陪",
        pictureOptions = listOf(
            PictureOption("u56_s4_p1_opt1_1", "menemani", "", R.drawable.art_two_friends, true),
            PictureOption("u56_s4_p1_opt1_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u56_s4_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u56_s4_p1_opt1_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u56_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya sering menemani nenek mengobrol di rumah.",
        targetHanzi = "周末 我 常 在 家 陪 奶奶 聊天",
        targetPinyin = "Zhōumò wǒ cháng zài jiā péi nǎinai liáotiān",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "常:cháng", "在:zài", "家:jiā", "陪:péi", "奶奶:nǎinai", "聊天:liáotiān"),
        correctAnswer = "周末,我,常,在,家,陪,奶奶,聊天",
        audioToSpeak = "周末我常在家陪奶奶聊天。"
    ),

    Exercise(
        id = "u56_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s4_p1_m3_1", "陪", "péi", "menemani"),
            MatchPairItem("u56_s4_p1_m3_2", "亲戚", "qīnqi", "kerabat / saudara"),
            MatchPairItem("u56_s4_p1_m3_3", "拜访", "bàifǎng", "berkunjung"),
            MatchPairItem("u56_s4_p1_m3_4", "春节", "Chūnjié", "Tahun Baru Imlek")
        )
    ),

    Exercise(
        id = "u56_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menemani",
        sentenceWithBlank = "陪 (________)",
        targetHanzi = "陪",
        targetPinyin = "péi",
        correctAnswer = "pei",
        keyboardKeys = listOf("p", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "陪"
    ),

    Exercise(
        id = "u56_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Imlek kami sekeluarga mengunjungi banyak kerabat.",
        targetHanzi = "春节 时 我们 全家 去 看望 亲戚",
        targetPinyin = "Chūnjié shí wǒmen quánjiā qù kànwàng qīnqi",
        wordChips = listOf("春节:Chūnjié", "时:shí", "我们:wǒmen", "全家:quánjiā", "去:qù", "看望:kànwàng", "亲戚:qīnqi"),
        correctAnswer = "春节,时,我们,全家,去,看望,亲戚",
        illustrationRes = 0,
        audioToSpeak = "春节时我们全家去看望亲戚。"
    ),

    Exercise(
        id = "u56_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 今天 陪 我 去 医院 检查",
        targetPinyin = "Xièxie nǐ jīntiān péi wǒ qù yīyuàn jiǎnchá",
        targetTranslation = "Terima kasih sudah menemani saya pergi ke rumah sakit hari ini.",
        correctAnswer = "Xièxie nǐ jīntiān péi wǒ qù yīyuàn jiǎnchá\n谢谢 你 今天 陪 我 去 医院 检查",
        options = listOf(
            "Xièxie nǐ jīntiān péi wǒ qù yīyuàn jiǎnchá\n谢谢 你 今天 陪 我 去 医院 检查",
            "Qǐngwèn nín fùjìn nǎr yǒu dìtiě rùkǒu zhàn\n请问 您 附近 哪儿 有 地铁 入口 站",
            "Xīwàng nǐ xiàcì zàilái wǒmen chéngshì lǚyóu\n希望 你 下次 再来 我们 城市 旅游"
        ),
        audioToSpeak = "谢谢你今天陪我去医院检查。"
    ),

    Exercise(
        id = "u56_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲戚",
        targetPinyin = "qīnqi",
        targetTranslation = "kerabat",
        correctAnswer = "kerabat",
        audioToSpeak = "亲戚",
        pictureOptions = listOf(
            PictureOption("u56_s4_p1_opt7_1", "kerabat", "", R.drawable.art_rel_uncle, true),
            PictureOption("u56_s4_p1_opt7_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u56_s4_p1_opt7_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u56_s4_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u56_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerabat / saudara",
        sentenceWithBlank = "亲戚 (________)",
        targetHanzi = "亲戚",
        targetPinyin = "qīnqi",
        correctAnswer = "qinqi",
        keyboardKeys = listOf("q", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "亲戚"
    ),

    Exercise(
        id = "u56_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kerabat kami tinggal di kota yang tidak jauh dari sini.",
        targetHanzi = "我们 的 亲戚 住 在 附近 的 城市",
        targetPinyin = "Wǒmen de qīnqi zhù zài fùjìn de chéngshì",
        wordChips = listOf("我们:Wǒmen", "的:de", "亲戚:qīnqi", "住:zhù", "在:zài", "附近:fùjìn", "的:de", "城市:chéngshì"),
        correctAnswer = "我们,的,亲戚,住,在,附近,的,城市",
        audioToSpeak = "我们的亲戚住在附近的城市。"
    ),

    Exercise(
        id = "u56_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s4_p1_m10_1", "陪", "péi", "menemani"),
            MatchPairItem("u56_s4_p1_m10_2", "亲戚", "qīnqi", "kerabat"),
            MatchPairItem("u56_s4_p1_m10_3", "看望", "kànwàng", "menjenguk"),
            MatchPairItem("u56_s4_p1_m10_4", "附近", "fùjìn", "sekitar dekat")
        )
    )
)

val bab56Stage4Part2Exercises = listOf(
    Exercise(
        id = "u56_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孙女",
        targetPinyin = "sūnnǚ",
        targetTranslation = "cucu perempuan",
        correctAnswer = "cucu perempuan",
        audioToSpeak = "孙女",
        pictureOptions = listOf(
            PictureOption("u56_s4_p2_opt1_1", "cucu perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u56_s4_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u56_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u56_s4_p2_opt1_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u56_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nenek sangat menyayangi cucu perempuannya yang pintar.",
        targetHanzi = "奶奶 非常 疼爱 聪明 的 小 孙女",
        targetPinyin = "Nǎinai fēicháng téngài cōngmíng de xiǎo sūnnǚ",
        wordChips = listOf("奶奶:Nǎinai", "非常:fēicháng", "疼爱:téngài", "聪明:cōngmíng", "的:de", "小:xiǎo", "孙女:sūnnǚ"),
        correctAnswer = "奶奶,非常,疼爱,聪明,的,小,孙女",
        audioToSpeak = "奶奶非常疼爱聪明的小孙女。"
    ),

    Exercise(
        id = "u56_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s4_p2_m3_1", "孙女", "sūnnǚ", "cucu perempuan"),
            MatchPairItem("u56_s4_p2_m3_2", "孙子", "sūnzi", "cucu laki-laki"),
            MatchPairItem("u56_s4_p2_m3_3", "疼爱", "téngài", "sangat menyayangi"),
            MatchPairItem("u56_s4_p2_m3_4", "故事", "gùshi", "cerita dongeng")
        )
    ),

    Exercise(
        id = "u56_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cucu perempuan",
        sentenceWithBlank = "孙女 (________)",
        targetHanzi = "孙女",
        targetPinyin = "sūnnǚ",
        correctAnswer = "sunnv",
        keyboardKeys = listOf("s", "u", "n", "v", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "孙女"
    ),

    Exercise(
        id = "u56_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek setiap malam bercerita kepada cucu laki-lakinya.",
        targetHanzi = "爷爷 每天 晚上 给 孙子 讲 故事",
        targetPinyin = "Yéye měitiān wǎnshang gěi sūnzi jiǎng gùshi",
        wordChips = listOf("爷爷:Yéye", "每天:měitiān", "晚上:wǎnshang", "给:gěi", "孙子:sūnzi", "讲:jiǎng", "故事:gùshi"),
        correctAnswer = "爷爷,每天,晚上,给,孙子,讲,故事",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天晚上给孙子讲故事。"
    ),

    Exercise(
        id = "u56_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孙女 和 孙子 在 院子 里 开心 玩耍",
        targetPinyin = "Sūnnǚ hé sūnzi zài yuànzi lǐ kāixīn wánshuǎ",
        targetTranslation = "Cucu perempuan dan cucu laki-laki bermain gembira di halaman.",
        correctAnswer = "Sūnnǚ hé sūnzi zài yuànzi lǐ kāixīn wánshuǎ\n孙女 和 孙子 在 院子 里 开心 玩耍",
        options = listOf(
            "Sūnnǚ hé sūnzi zài yuànzi lǐ kāixīn wánshuǎ\n孙女 和 孙子 在 院子 里 开心 玩耍",
            "Yīshēng hé hùshi zài bìngfáng lǐ rènzhēn jiǎnchá\n医生 和 护士 在 病房 里 认真 检查",
            "Tóngxué hé lǎoshī zài jiàoshì lǐ zǐxì tǎolùn\n同学 和 老师 在 教室 里 仔细 讨论"
        ),
        audioToSpeak = "孙女和孙子在院子里开心玩耍。"
    ),

    Exercise(
        id = "u56_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孙子",
        targetPinyin = "sūnzi",
        targetTranslation = "cucu laki-laki",
        correctAnswer = "cucu laki-laki",
        audioToSpeak = "孙子",
        pictureOptions = listOf(
            PictureOption("u56_s4_p2_opt7_1", "cucu laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u56_s4_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u56_s4_p2_opt7_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u56_s4_p2_opt7_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),

    Exercise(
        id = "u56_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cucu laki-laki",
        sentenceWithBlank = "孙子 (________)",
        targetHanzi = "孙子",
        targetPinyin = "sūnzi",
        correctAnswer = "sunzi",
        keyboardKeys = listOf("s", "u", "n", "z", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "孙子"
    ),

    Exercise(
        id = "u56_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cucu laki-lakinya tahun ini mulai masuk sekolah dasar.",
        targetHanzi = "他的 小 孙子 今年 开始 上 小学",
        targetPinyin = "Tāde xiǎo sūnzi jīnnián kāishǐ shàng xiǎoxué",
        wordChips = listOf("他的:Tāde", "小:xiǎo", "孙子:sūnzi", "今年:jīnnián", "开始:kāishǐ", "上:shàng", "小学:xiǎoxué"),
        correctAnswer = "他的,小,孙子,今年,开始,上,小学",
        audioToSpeak = "他的小孙子今年开始上小学。"
    ),

    Exercise(
        id = "u56_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s4_p2_m10_1", "陪", "péi", "menemani"),
            MatchPairItem("u56_s4_p2_m10_2", "亲戚", "qīnqi", "kerabat"),
            MatchPairItem("u56_s4_p2_m10_3", "孙女", "sūnnǚ", "cucu perempuan"),
            MatchPairItem("u56_s4_p2_m10_4", "孙子", "sūnzi", "cucu laki-laki")
        )
    )
)
