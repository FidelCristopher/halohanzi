package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab50Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (以前 -> dahulu / sebelum)
    Exercise(
        id = "u50_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "sebelum",
        correctAnswer = "sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_opt1", "sebelum", "", R.drawable.art_calendar_clock, true),
            PictureOption("u50_s1_p1_opt2", "sekarang", "", R.drawable.ic_time_now, false),
            PictureOption("u50_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sebelum datang kuliah dia belum belajar hanzi.)
    Exercise(
        id = "u50_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum kuliah, dia belum pernah belajar aksara Hanzi.",
        targetHanzi = "来 留学 以前 ， 他 没 学过 汉字 。",
        targetPinyin = "Lái liúxué yǐqián , tā méi xuéguo hànzì .",
        wordChips = listOf("来:Lái", "留学:liúxué", "以前:yǐqián", "，:,", "他:tā", "没:méi", "学过:xuéguo", "汉字:hànzì", "。:."),
        correctAnswer = "来,留学,以前,，,他,没,学过,汉字,。",
        audioToSpeak = "来中国留学以前，他完全没有接触过标准的汉语发音。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sebelum & Setelah)
    Exercise(
        id = "u50_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p1_m1", "以前", "yǐqián", "sebelum / dahulu"),
            MatchPairItem("u50_s1_p1_m2", "以后", "yǐhòu", "setelah / kelak"),
            MatchPairItem("u50_s1_p1_m3", "留学", "liúxué", "kuliah luar negeri"),
            MatchPairItem("u50_s1_p1_m4", "毕业", "bìyè", "tamat lulus")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sebelum -> yǐqián)
    Exercise(
        id = "u50_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelum / dahulu",
        sentenceWithBlank = "以前 (________)",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        correctAnswer = "yiqian",
        keyboardKeys = listOf("y", "i", "q", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "以前"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah tamat kuliah dia menetap di kota.",
        targetHanzi = "大学 毕业 以后 ， 他 留 在 城市 。",
        targetPinyin = "Dàxué bìyè yǐhòu , tā liú zài chéngshì .",
        wordChips = listOf("大学:Dàxué", "毕业:bìyè", "以后:yǐhòu", "，:,", "他:tā", "留:liú", "在:zài", "城市:chéngshì", "。:."),
        correctAnswer = "大学,毕业,以后,，,他,留,在,城市,。",
        illustrationRes = 0,
        audioToSpeak = "大学毕业以后，他希望能够留在这座城市从事软件开发。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 晚饭 以前 ， 请 先 洗 干净 双手 。",
        targetPinyin = "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .",
        targetTranslation = "Sebelum makan malam, cucilah kedua tangan sampai bersih.",
        correctAnswer = "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .\n吃 晚饭 以前 ， 请 先 洗 干净 双手 。",
        options = listOf(
            "Chī wǎnfàn yǐqián , qǐng xiān xǐ gānjìng shuāngshǒu .\n吃 晚饭 以前 ， 请 先 洗 干净 双手 。",
            "Chū yuǎnmén yǐqián , qǐng wùbì guān jǐn ménchuāng .\n出 远门 以前 ， 请 务必 关 紧 门窗 。",
            "Rù kǎochǎng yǐqián , qǐng zǐxì jiǎnchá zhǔnkǎo zhèngjiàn .\n入 考场 以前 ， 请 仔细 检查 准考 证件 。"
        ),
        audioToSpeak = "吃晚饭以前，请先洗干净双手。"
    ),

    // 7. Soal 7: Pilihan Gambar (以后 -> setelah / kelak)
    Exercise(
        id = "u50_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah",
        correctAnswer = "setelah",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_opt7_1", "setelah", "", R.drawable.ic_gram_timeline_future, true),
            PictureOption("u50_s1_p1_opt7_2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u50_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u50_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (setelah -> yǐhòu)
    Exercise(
        id = "u50_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah / kelak",
        sentenceWithBlank = "以后 (________)",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        correctAnswer = "yihou",
        keyboardKeys = listOf("y", "i", "h", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "以后"
    ),

    // 9. Soal 9: Susun Kalimat (Setelah rampung tugas kita nonton bioskop.)
    Exercise(
        id = "u50_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menyelesaikan pekerjaan, kami pergi nonton film.",
        targetHanzi = "完成 工作 以后 ， 我们 去 看 电影 。",
        targetPinyin = "Wánchéng gōngzuò yǐhòu , wǒmen qù kàn diànyǐng .",
        wordChips = listOf("完成:Wánchéng", "工作:gōngzuò", "以后:yǐhòu", "，:,", "我们:wǒmen", "去:qù", "看:kàn", "电影:diànyǐng", "。:."),
        correctAnswer = "完成,工作,以后,，,我们,去,看,电影,。",
        audioToSpeak = "完成工作以后，我们去看电影。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sebelum & Sesudah)
    Exercise(
        id = "u50_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p1_m10_1", "以前", "yǐqián", "sebelum"),
            MatchPairItem("u50_s1_p1_m10_2", "以后", "yǐhòu", "setelah itu"),
            MatchPairItem("u50_s1_p1_m3", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u50_s1_p1_m4", "双手", "shuāngshǒu", "kedua tangan")
        )
    )
)

val bab50Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (过去 -> masa lalu / lampau)
    Exercise(
        id = "u50_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        targetTranslation = "masa lalu",
        correctAnswer = "masa lalu",
        audioToSpeak = "过去",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_opt1", "masa lalu", "", R.drawable.ic_cal_yesterday, true),
            PictureOption("u50_s1_p2_opt2", "sekarang", "", R.drawable.ic_time_now, false),
            PictureOption("u50_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u50_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Awalnya tidak terbiasa, kemudian lambat laun suka.)
    Exercise(
        id = "u50_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awalnya tidak begitu terbiasa, kemudian lambat laun menyukainya.",
        targetHanzi = "起初 不 太 习惯 ， 后来 渐渐 喜欢 。",
        targetPinyin = "Qǐchū bù tài xíguàn , hòulái jiànjiàn xǐhuan .",
        wordChips = listOf("起初:Qǐchū", "不:bù", "太:tài", "习惯:xíguàn", "，:,", "后来:hòulái", "渐渐:jiànjiàn", "喜欢:xǐhuan", "。:."),
        correctAnswer = "起初,不,太,习惯,，,后来,渐渐,喜欢,。",
        audioToSpeak = "起初他不太适应这里的饮食，后来慢慢喜欢上了四川菜。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kemudian & Masa Lalu)
    Exercise(
        id = "u50_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p2_m1", "后来", "hòulái", "kemudian / belakangan"),
            MatchPairItem("u50_s1_p2_m2", "过去", "guòqù", "masa lalu"),
            MatchPairItem("u50_s1_p2_m3", "起初", "qǐchū", "pada mulanya"),
            MatchPairItem("u50_s1_p2_m4", "习惯", "xíguàn", "terbiasa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kemudian -> hòulái)
    Exercise(
        id = "u50_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian",
        sentenceWithBlank = "后来 (________)",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        correctAnswer = "houlai",
        keyboardKeys = listOf("h", "o", "u", "l", "a", "i", "e", "b", "d", "g", "j", "m"),
        audioToSpeak = "后来"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u50_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengalaman masa lalu telah menjadi kekayaan berharga.",
        targetHanzi = "过去 的 经历 成 了 宝贵 财富 。",
        targetPinyin = "Guòqù de jīnglì chéng le bǎoguì cáifù .",
        wordChips = listOf("过去:Guòqù", "的:de", "经历:jīnglì", "成:chéng", "了:le", "宝贵:bǎoguì", "财富:cáifù", "。:."),
        correctAnswer = "过去,的,经历,成,了,宝贵,财富,。",
        illustrationRes = 0,
        audioToSpeak = "那些过去经历的风雨如今都已经化为了人生宝贵的财富。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u50_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后来 他 成为 了 一 名 优秀 医生 。",
        targetPinyin = "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .",
        targetTranslation = "Kemudian dia menjadi seorang dokter yang hebat.",
        correctAnswer = "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .\n后来 他 成为 了 一 名 优秀 医生 。",
        options = listOf(
            "Hòulái tā chéngwéi le yì míng yōuxiù yīshēng .\n后来 他 成为 了 一 名 优秀 医生 。",
            "Hòulái tā kǎoqǔ le yì suǒ zhùmíng dàxué .\n后来 她 考取 了 一 所 著名 大学 。",
            "Hòulái tā chuànglì le yì jiā kējì qǐyè .\n后来 他 创立 了 一 家 科技 企业 。"
        ),
        audioToSpeak = "后来他成为了一名优秀医生。"
    ),

    // 7. Soal 7: Pilihan Gambar (后来 -> kemudian / kelanjutan)
    Exercise(
        id = "u50_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        targetTranslation = "kemudian",
        correctAnswer = "kemudian",
        audioToSpeak = "后来",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_opt7_1", "kemudian", "", R.drawable.ic_cal_next_year, true),
            PictureOption("u50_s1_p2_opt7_2", "timer", "", R.drawable.ic_story_timer, false),
            PictureOption("u50_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u50_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (masa lalu -> guòqù)
    Exercise(
        id = "u50_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa lalu",
        sentenceWithBlank = "过去 (________)",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        correctAnswer = "guoqu",
        keyboardKeys = listOf("g", "u", "o", "q", "a", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "过去"
    ),

    // 9. Soal 9: Susun Kalimat (Jangan selalu terikat masa lalu.)
    Exercise(
        id = "u50_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan selalu terpaku pada kenangan sesal masa lalu.",
        targetHanzi = "不要 总是 留恋 过去 的 遗憾 往事 。",
        targetPinyin = "Búyào zǒngshì liúliàn guòqù de yíhàn wǎngshì .",
        wordChips = listOf("不要:Búyào", "总是:zǒngshì", "留恋:liúliàn", "过去:guòqù", "的:de", "遗憾:yíhàn", "往事:wǎngshì", "。:."),
        correctAnswer = "不要,总是,留恋,过去,的,遗憾,往事,。",
        audioToSpeak = "不要总是留恋过去的遗憾往事。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kemudian & Masa Lalu)
    Exercise(
        id = "u50_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p2_m10_1", "后来", "hòulái", "kemudian"),
            MatchPairItem("u50_s1_p2_m10_2", "过去", "guòqù", "masa lalu"),
            MatchPairItem("u50_s1_p2_m3", "经历", "jīnglì", "pengalaman"),
            MatchPairItem("u50_s1_p2_m4", "宝贵", "bǎoguì", "sangat berharga")
        )
    )
)
