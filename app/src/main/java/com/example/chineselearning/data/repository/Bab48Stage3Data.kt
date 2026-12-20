package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab48Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (山 -> gunung / bukit)
    Exercise(
        id = "u48_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山",
        targetPinyin = "shān",
        targetTranslation = "gunung",
        correctAnswer = "gunung",
        audioToSpeak = "山",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_opt1", "gunung", "", R.drawable.art_hobby_painting, true),
            PictureOption("u48_s3_p1_opt2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Gunung tinggi di kejauhan tampak megah.)
    Exercise(
        id = "u48_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gunung tinggi di kejauhan tampak amat megah mengagumkan.",
        targetHanzi = "远方 的 高 山 显得 格外 壮观 。",
        targetPinyin = "Yuǎnfāng de gāo shān xiǎnde géwài zhuàngguān .",
        wordChips = listOf("远方:Yuǎnfāng", "的:de", "高:gāo", "山:shān", "显得:xiǎnde", "格外:géwài", "壮观:zhuàngguān", "。:."),
        correctAnswer = "远方,的,高,山,显得,格外,壮观,。",
        audioToSpeak = "远处的群山在晚霞的映衬下显得格外巍峨雄壮。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Gunung & Sungai)
    Exercise(
        id = "u48_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p1_m1", "山", "shān", "gunung / bukit"),
            MatchPairItem("u48_s3_p1_m2", "河", "hé", "sungai / kali"),
            MatchPairItem("u48_s3_p1_m3", "清澈", "qīngchè", "jernih bening"),
            MatchPairItem("u48_s3_p1_m4", "壮观", "zhuàngguān", "megah memesona")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (gunung -> shān)
    Exercise(
        id = "u48_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gunung",
        sentenceWithBlank = "山 (________)",
        targetHanzi = "山",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "山"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebuah sungai kecil mengalir di kaki bukit gunung.",
        targetHanzi = "一条 小 河 从 山 脚下 流过 。",
        targetPinyin = "Yìtiáo xiǎo hé cóng shān jiǎoxià liúguò .",
        wordChips = listOf("一条:Yìtiáo", "小:xiǎo", "河:hé", "从:cóng", "山:shān", "脚下:jiǎoxià", "流过:liúguò", "。:."),
        correctAnswer = "一条,小,河,从,山,脚下,流过,。",
        illustrationRes = 0,
        audioToSpeak = "一条清澈见底的小河蜿蜒从群山峡谷间穿流而过。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 河水 非常 清澈 ， 味道 清凉 。",
        targetPinyin = "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .",
        targetTranslation = "Air sungai ini amat jernih dan berasa sejuk.",
        correctAnswer = "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .\n这条 河水 非常 清澈 ， 味道 清凉 。",
        options = listOf(
            "Zhètiáo héshuǐ fēicháng qīngchè , wèidào qīngliáng .\n这条 河水 非常 清澈 ， 味道 清凉 。",
            "Nàpiàn húpō shífēn níngjìng , dàoyǐng xiùměi .\n那片 湖泊 十分 宁静 ， 倒影 秀美 。",
            "Nàtiáo xiǎoxī jíqí gāntián , shuǐcǎo fēngmào .\n那条 小溪 极其 甘甜 ， 水草 丰茂 。"
        ),
        audioToSpeak = "这条河水非常清澈，味道清凉。"
    ),

    // 7. Soal 7: Pilihan Gambar (河 -> sungai / kali)
    Exercise(
        id = "u48_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "河",
        targetPinyin = "hé",
        targetTranslation = "sungai",
        correctAnswer = "sungai",
        audioToSpeak = "河",
        pictureOptions = listOf(
            PictureOption("u48_s3_p1_opt7_1", "sungai", "", R.drawable.art_hobby_painting, true),
            PictureOption("u48_s3_p1_opt7_2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u48_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u48_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sungai -> hé)
    Exercise(
        id = "u48_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungai",
        sentenceWithBlank = "河 (________)",
        targetHanzi = "河",
        targetPinyin = "hé",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "河"
    ),

    // 9. Soal 9: Susun Kalimat (Semua orang suka mendaki gunung dan dekati sungai.)
    Exercise(
        id = "u48_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang suka naik gunung dan menikmati sungai.",
        targetHanzi = "大家 喜欢 爬 山 和 亲近 河流 。",
        targetPinyin = "Dàjiā xǐhuan pá shān hé qīnjìn héliú .",
        wordChips = listOf("大家:Dàjiā", "喜欢:xǐhuan", "爬:pá", "山:shān", "和:hé", "亲近:qīnjìn", "河流:héliú", "。:."),
        correctAnswer = "大家,喜欢,爬,山,和,亲近,河流,。",
        audioToSpeak = "大家喜欢爬山和亲近河流。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gunung & Sungai)
    Exercise(
        id = "u48_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p1_m10_1", "山", "shān", "gunung"),
            MatchPairItem("u48_s3_p1_m10_2", "河", "hé", "sungai"),
            MatchPairItem("u48_s3_p1_m3", "河流", "héliú", "aliran sungai"),
            MatchPairItem("u48_s3_p1_m4", "脚下", "jiǎoxià", "kaki bukit")
        )
    )
)

val bab48Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (海 -> laut / samudra)
    Exercise(
        id = "u48_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        targetTranslation = "laut",
        correctAnswer = "laut",
        audioToSpeak = "海",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_opt1", "laut", "", R.drawable.art_hobby_painting, true),
            PictureOption("u48_s3_p2_opt2", "bulan", "", R.drawable.ic_moon_night, false),
            PictureOption("u48_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Berdiri di pantai memandang samudra biru.)
    Exercise(
        id = "u48_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berdiri di tepi pantai memandang luasnya lautan biru.",
        targetHanzi = "站 在 海边 远望 蔚蓝 的 大海 。",
        targetPinyin = "Zhàn zài hǎibiān yuǎnwàng wèilán de dàhǎi .",
        wordChips = listOf("站:Zhàn", "在:zài", "海边:hǎibiān", "远望:yuǎnwàng", "蔚蓝:wèilán", "的:de", "大海:dàhǎi", "。:."),
        correctAnswer = "站,在,海边,远望,蔚蓝,的,大海,。",
        audioToSpeak = "站在高高的海边悬崖上，眼前是一望无际的蔚蓝大海。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lautan & Daratan Bumi)
    Exercise(
        id = "u48_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p2_m1", "海", "hǎi", "laut / samudra"),
            MatchPairItem("u48_s3_p2_m2", "地", "dì", "tanah daratan bumi"),
            MatchPairItem("u48_s3_p2_m3", "蔚蓝", "wèilán", "biru membentang"),
            MatchPairItem("u48_s3_p2_m4", "肥沃", "féiwò", "subur makmur")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (laut -> hǎi)
    Exercise(
        id = "u48_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laut",
        sentenceWithBlank = "海 (________)",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        correctAnswer = "hai",
        keyboardKeys = listOf("h", "a", "i", "e", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "海"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas tanah subur ombak gandum bergelombang.",
        targetHanzi = "肥沃 的 黑 土地 上 麦浪 翻滚 。",
        targetPinyin = "Féiwò de hēi tǔdì shang màilàng fāngǔn .",
        wordChips = listOf("肥沃:Féiwò", "的:de", "黑:hēi", "土地:tǔdì", "上:shang", "麦浪:màilàng", "翻滚:fāngǔn", "。:."),
        correctAnswer = "肥沃,的,黑,土地,上,麦浪,翻滚,。",
        illustrationRes = 0,
        audioToSpeak = "肥沃广袤的黑土地上丰收着沉甸甸的小麦和玉米。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "海浪 轻轻 拍打 着 金色 的 沙滩 。",
        targetPinyin = "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .",
        targetTranslation = "Ombak laut pelan memukul pantai keemasan.",
        correctAnswer = "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .\n海浪 轻轻 拍打 着 金色 的 沙滩 。",
        options = listOf(
            "Hǎilàng qīngqīng pāidǎ zhe jīnsè de shātān .\n海浪 轻轻 拍打 着 金色 的 沙滩 。",
            "Wēifēng wēiwēi chuīfú zhe nènlǜ de shùshāo .\n微风 微微 吹拂 着 嫩绿 的 树梢 。",
            "Xìyǔ huǎnhuǎn zīrùn zhe gānzào de nítǔ .\n细雨 缓缓 滋润 着 干燥 的 泥土 。"
        ),
        audioToSpeak = "海浪轻轻拍打着金色的沙滩。"
    ),

    // 7. Soal 7: Pilihan Gambar (地 -> tanah daratan)
    Exercise(
        id = "u48_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "dì",
        targetTranslation = "tanah",
        correctAnswer = "tanah",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u48_s3_p2_opt7_1", "tanah", "", R.drawable.art_fam_home, true),
            PictureOption("u48_s3_p2_opt7_2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u48_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tanah -> dì)
    Exercise(
        id = "u48_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah / daratan bumi",
        sentenceWithBlank = "地 (________)",
        targetHanzi = "地",
        targetPinyin = "dì",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "地"
    ),

    // 9. Soal 9: Susun Kalimat (Hamparan bumi merawat kehidupan yang kaya.)
    Exercise(
        id = "u48_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bumi ini menumbuhkan kehidupan yang sangat kaya.",
        targetHanzi = "这 片 土地 孕育 着 丰富 生命 。",
        targetPinyin = "Zhè piàn tǔdì yùnyù zhe fēngfù shēngmìng .",
        wordChips = listOf("这:Zhè", "片:piàn", "土地:tǔdì", "孕育:yùnyù", "着:zhe", "丰富:fēngfù", "生命:shēngmìng", "。:."),
        correctAnswer = "这,片,土地,孕育,着,丰富,生命,。",
        audioToSpeak = "这片土地孕育着丰富生命。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Laut & Daratan)
    Exercise(
        id = "u48_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s3_p2_m10_1", "海", "hǎi", "laut"),
            MatchPairItem("u48_s3_p2_m10_2", "地", "dì", "tanah daratan"),
            MatchPairItem("u48_s3_p2_m3", "沙滩", "shātān", "pantai pasir"),
            MatchPairItem("u48_s3_p2_m4", "土地", "tǔdì", "tanah bumi")
        )
    )
)
