package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab173Stage4Part1Exercises = listOf(
    Exercise(
        id = "u173_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舞台",
        targetPinyin = "wǔtái",
        targetTranslation = "panggung",
        correctAnswer = "panggung",
        audioToSpeak = "舞台",
        pictureOptions = listOf(
            PictureOption("u173_s4_p1_opt1_1", "panggung", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u173_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u173_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u173_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u173_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏",
        targetPinyin = "xì",
        targetTranslation = "pertunjukan / drama",
        correctAnswer = "pertunjukan / drama",
        audioToSpeak = "戏",
        pictureOptions = listOf(
            PictureOption("u173_s4_p1_opt2_1", "pertunjukan / drama", "", R.drawable.art_etq_bow, true),
            PictureOption("u173_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u173_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u173_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u173_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s4_p1_m3_1", "舞台", "wǔtái", "panggung"),
            MatchPairItem("u173_s4_p1_m3_2", "戏", "xì", "pertunjukan / drama"),
            MatchPairItem("u173_s4_p1_m3_3", "戏剧", "xìjù", "seni drama / teater"),
            MatchPairItem("u173_s4_p1_m3_4", "小姐", "xiǎojiě", "nona / mbak")
        )
    ),

    Exercise(
        id = "u173_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panggung",
        sentenceWithBlank = "舞台 (________)",
        targetHanzi = "舞台",
        targetPinyin = "wǔtái",
        correctAnswer = "wutai",
        keyboardKeys = listOf("w", "u", "t", "a", "i", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "舞台"
    ),

    Exercise(
        id = "u173_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertunjukan / drama",
        sentenceWithBlank = "戏 (________)",
        targetHanzi = "戏",
        targetPinyin = "xì",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "戏"
    ),

    Exercise(
        id = "u173_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "灯光 亮 起 时 ， 歌手 走 上 了 舞台 。",
        targetPinyin = "Dēngguāng liàng qǐ shí , gēshǒu zǒu shàng le wǔtái .",
        targetTranslation = "Saat lampu menyala, penyanyi itu melangkah naik ke atas panggung.",
        correctAnswer = "Saat lampu menyala, penyanyi itu melangkah naik ke atas panggung.",
        audioToSpeak = "灯光亮起时，歌手走上了舞台。",
        options = listOf(
            "Saat lampu menyala, penyanyi itu melangkah naik ke atas panggung.",
            "Kakek paling suka menonton pertunjukan opera tradisional.",
            "Festival seni drama tahun ini diikuti banyak kelompok teater.",
            "Permisi Nona, apakah kursi di sebelah ini kosong?"
        )
    ),

    Exercise(
        id = "u173_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 部 戏 演 得 太 感人 了 ， 很 多 观众 都 哭 了 。",
        targetPinyin = "Zhè bù xì yǎn de tài gǎnrén le , hěn duō guānzhòng dōu kū le .",
        targetTranslation = "Drama ini dimainkan sangat menyentuh, banyak penonton sampai menangis.",
        correctAnswer = "Drama ini dimainkan sangat menyentuh, banyak penonton sampai menangis.",
        illustrationRes = 0,
        audioToSpeak = "这部戏演得太感人了，很多观众都哭了。",
        options = listOf(
            "Drama ini dimainkan sangat menyentuh, banyak penonton sampai menangis.",
            "Panggung konser malam ini dihias dengan sangat megah.",
            "Ia sedang mempelajari sejarah seni drama dunia.",
            "Nona itu adalah pemain biola utama di orkestra ini."
        )
    ),

    Exercise(
        id = "u173_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertama kali berdiri di panggung sebesar ini, saya agak gugup.",
        targetHanzi = "第一次 站 在 这么 大 的 舞台 上 ， 我 有点 紧张 。",
        targetPinyin = "Dìyīcì zhàn zài zhème dà de wǔtái shàng , wǒ yǒudiǎn jǐnzhāng .",
        wordChips = listOf("第一次:Dìyīcì", "站:zhàn", "在:zài", "这么:zhème", "大:dà", "的:de", "舞台:wǔtái", "上:shàng", "，:,", "我:wǒ", "有点:yǒudiǎn", "紧张:jǐnzhāng", "。:."),
        correctAnswer = "第一次,站,在,这么,大,的,舞台,上,，,我,有点,紧张,。",
        illustrationRes = 0,
        audioToSpeak = "第一次站在这么大的舞台上，我有点紧张。"
    ),

    Exercise(
        id = "u173_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan ini saya menemani nenek menonton satu pertunjukan drama tradisional.",
        targetHanzi = "周末 我 陪 奶奶 去 看 了 一 场 传统 戏 。",
        targetPinyin = "Zhōumò wǒ péi nǎinai qù kàn le yì chǎng chuántǒng xì .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "陪:péi", "奶奶:nǎinai", "去:qù", "看:kàn", "了:le", "一:yì", "场:chǎng", "传统:chuántǒng", "戏:xì", "。:."),
        correctAnswer = "周末,我,陪,奶奶,去,看,了,一,场,传统,戏,。",
        audioToSpeak = "周末我陪奶奶去看了一场传统戏。"
    ),

    Exercise(
        id = "u173_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para kru di belakang panggung semuanya sedang sibuk.",
        targetHanzi = "舞台 后面 的 工作 人员 都 在 忙碌 着 。",
        targetPinyin = "Wǔtái hòumiàn de gōngzuò rényuán dōu zài mánglù zhe .",
        wordChips = listOf("舞台:Wǔtái", "后面:hòumiàn", "的:de", "工作:gōngzuò", "人员:rényuán", "都:dōu", "在:zài", "忙碌:mánglù", "着:zhe", "。:."),
        correctAnswer = "舞台,后面,的,工作,人员,都,在,忙碌,着,。",
        audioToSpeak = "舞台后面的工作人员都在忙碌着。"
    )
)

val bab173Stage4Part2Exercises = listOf(
    Exercise(
        id = "u173_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏剧",
        targetPinyin = "xìjù",
        targetTranslation = "seni drama / teater",
        correctAnswer = "seni drama / teater",
        audioToSpeak = "戏剧",
        pictureOptions = listOf(
            PictureOption("u173_s4_p2_opt1_1", "seni drama / teater", "", R.drawable.art_edu_classroom, true),
            PictureOption("u173_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u173_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u173_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u173_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小姐",
        targetPinyin = "xiǎojiě",
        targetTranslation = "nona / mbak",
        correctAnswer = "nona / mbak",
        audioToSpeak = "小姐",
        pictureOptions = listOf(
            PictureOption("u173_s4_p2_opt2_1", "nona / mbak", "", R.drawable.art_child_girl, true),
            PictureOption("u173_s4_p2_opt2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u173_s4_p2_opt2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u173_s4_p2_opt2_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u173_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u173_s4_p2_m3_1", "舞台", "wǔtái", "panggung"),
            MatchPairItem("u173_s4_p2_m3_2", "戏", "xì", "pertunjukan / drama"),
            MatchPairItem("u173_s4_p2_m3_3", "戏剧", "xìjù", "seni drama / teater"),
            MatchPairItem("u173_s4_p2_m3_4", "小姐", "xiǎojiě", "nona / mbak")
        )
    ),

    Exercise(
        id = "u173_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seni drama / teater",
        sentenceWithBlank = "戏剧 (________)",
        targetHanzi = "戏剧",
        targetPinyin = "xìjù",
        correctAnswer = "xiju",
        keyboardKeys = listOf("x", "i", "j", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "戏剧"
    ),

    Exercise(
        id = "u173_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nona / mbak",
        sentenceWithBlank = "小姐 (________)",
        targetHanzi = "小姐",
        targetPinyin = "xiǎojiě",
        correctAnswer = "xiaojie",
        keyboardKeys = listOf("x", "i", "a", "o", "j", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "小姐"
    ),

    Exercise(
        id = "u173_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "戏剧 艺术 让 观众 在 短短 两 小时 内 体验 不同 人生 。",
        targetPinyin = "Xìjù yìshù ràng guānzhòng zài duǎnduǎn liǎng xiǎoshí nèi tǐyàn bùtóng rénshēng .",
        targetTranslation = "Seni drama membuat penonton merasakan berbagai kehidupan dalam dua jam singkat.",
        correctAnswer = "Seni drama membuat penonton merasakan berbagai kehidupan dalam dua jam singkat.",
        audioToSpeak = "戏剧艺术让观众在短短两小时内体验不同人生。",
        options = listOf(
            "Seni drama membuat penonton merasakan berbagai kehidupan dalam dua jam singkat.",
            "Nona di resepsionis itu sangat ramah membantu tamu.",
            "Desain panggung pertunjukan ini sangat kreatif.",
            "Pertunjukan malam ini tiketnya sudah habis terjual."
        )
    ),

    Exercise(
        id = "u173_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请问 这 位 小姐 ， 去 音乐厅 怎么 走 ？",
        targetPinyin = "Qǐngwèn zhè wèi xiǎojiě , qù yīnyuètīng zěnme zǒu ?",
        targetTranslation = "Permisi Nona, bagaimana jalan menuju gedung konser?",
        correctAnswer = "Permisi Nona, bagaimana jalan menuju gedung konser?",
        illustrationRes = 0,
        audioToSpeak = "请问这位小姐，去音乐厅怎么走？",
        options = listOf(
            "Permisi Nona, bagaimana jalan menuju gedung konser?",
            "Ia bergabung dengan klub seni drama di kampusnya.",
            "Para penari berlatih keras di atas panggung.",
            "Drama komedi ini membuat seluruh ruangan tertawa."
        )
    ),

    Exercise(
        id = "u173_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia memiliki kajian mendalam tentang seni drama klasik Barat.",
        targetHanzi = "她 对 西方 古典 戏剧 有 很 深 的 研究 。",
        targetPinyin = "Tā duì xīfāng gǔdiǎn xìjù yǒu hěn shēn de yánjiū .",
        wordChips = listOf("她:Tā", "对:duì", "西方:xīfāng", "古典:gǔdiǎn", "戏剧:xìjù", "有:yǒu", "很:hěn", "深:shēn", "的:de", "研究:yánjiū", "。:."),
        correctAnswer = "她,对,西方,古典,戏剧,有,很,深,的,研究,。",
        illustrationRes = 0,
        audioToSpeak = "她对西方古典戏剧有很深的研究。"
    ),

    Exercise(
        id = "u173_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nona Li besok akan menghadiri forum seni ini.",
        targetHanzi = "李 小姐 明天 会 出席 这 场 艺术 沙龙 。",
        targetPinyin = "Lǐ xiǎojiě míngtiān huì chūxí zhè chǎng yìshù shālóng .",
        wordChips = listOf("李:Lǐ", "小姐:xiǎojiě", "明天:míngtiān", "会:huì", "出席:chūxí", "这:zhè", "场:chǎng", "艺术:yìshù", "沙龙:shālóng", "。:."),
        correctAnswer = "李,小姐,明天,会,出席,这,场,艺术,沙龙,。",
        audioToSpeak = "李小姐明天会出席这场艺术沙龙。"
    ),

    Exercise(
        id = "u173_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akademi ini telah mendidik banyak talenta seni drama yang unggul.",
        targetHanzi = "这 所 学院 培养 了 许多 优秀 的 戏剧 人才 。",
        targetPinyin = "Zhè suǒ xuéyuàn péiyǎng le xǔduō yōuxiù de xìjù réncái .",
        wordChips = listOf("这:Zhè", "所:suǒ", "学院:xuéyuàn", "培养:péiyǎng", "了:le", "许多:xǔduō", "优秀:yōuxiù", "的:de", "戏剧:xìjù", "人才:réncái", "。:."),
        correctAnswer = "这,所,学院,培养,了,许多,优秀,的,戏剧,人才,。",
        audioToSpeak = "这所学院培养了许多优秀的戏剧人才。"
    )
)
