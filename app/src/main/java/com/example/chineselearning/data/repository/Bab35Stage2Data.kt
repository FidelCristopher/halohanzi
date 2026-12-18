package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab35Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (沙发 -> sofa)
    Exercise(
        id = "u35_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        targetTranslation = "sofa",
        correctAnswer = "sofa",
        audioToSpeak = "沙发",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_opt1", "sofa", "", R.drawable.art_fam_chair, true),
            PictureOption("u35_s2_p1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u35_s2_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s2_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakek duduk di sofa ruang tamu baca koran.)
    Exercise(
        id = "u35_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek suka duduk di sofa ruang tamu membaca koran.",
        targetHanzi = "爷爷 喜欢 坐 在 客厅 沙发 上 看 报纸 。",
        targetPinyin = "Yéye xǐhuan zuò zài kètīng shāfā shang kàn bàozhǐ .",
        wordChips = listOf("爷爷:yéye", "喜欢:xǐhuan", "坐:zuò", "在:zài", "客厅:kètīng", "沙发:shāfā", "上:shang", "看:kàn", "报纸:bàozhǐ", "。:."),
        correctAnswer = "爷爷,喜欢,坐,在,客厅,沙发,上,看,报纸,。",
        audioToSpeak = "爷爷喜欢坐在客厅沙发上看报纸。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sofa & Lampu)
    Exercise(
        id = "u35_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p1_m1", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s2_p1_m2", "灯", "dēng", "lampu"),
            MatchPairItem("u35_s2_p1_m3", "客厅", "kètīng", "ruang tamu"),
            MatchPairItem("u35_s2_p1_m4", "报纸", "bàozhǐ", "koran")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (sofa -> shāfā)
    Exercise(
        id = "u35_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sofa",
        sentenceWithBlank = "沙发 (________)",
        targetHanzi = "沙发",
        targetPinyin = "shāfā",
        correctAnswer = "shafa",
        keyboardKeys = listOf("s", "h", "a", "f", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "沙发"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum tidur tolong matikan lampu meja di kamar.",
        targetHanzi = "睡觉 之前 请 把 房间 的 台灯 关 掉 。",
        targetPinyin = "Shuìjiào zhīqián qǐng bǎ fángjiān de táidēng guān diào .",
        wordChips = listOf("睡觉:shuìjiào", "之前:zhīqián", "请:qǐng", "把:bǎ", "房间:fángjiān", "的:de", "台灯:táidēng", "关:guān", "掉:diào", "。:."),
        correctAnswer = "睡觉,之前,请,把,房间,的,台灯,关,掉,。",
        illustrationRes = 0,
        audioToSpeak = "睡觉之前请把房间里的台灯关掉。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 里 的 沙发 又 软 又 舒服 。",
        targetPinyin = "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .",
        targetTranslation = "Sofa di ruang tamu sangat empuk dan nyaman.",
        correctAnswer = "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .\n客厅 里 的 沙发 又 软 又 舒服 。",
        options = listOf(
            "Kètīng lǐ de shāfā yòu ruǎn yòu shūfu .\n客厅 里 的 沙发 又 软 又 舒服 。",
            "Wòshì lǐ de chuángpù yòu dà yòu nuǎnhuo .\n卧室 里 的 床铺 又 大 又 暖和 。",
            "Shūfáng lǐ de yǐzi yòu gāo yòu jiēshi .\n书房 里 的 椅子 又 高 又 结实 。"
        ),
        audioToSpeak = "客厅里的沙发又软又舒服。"
    ),

    // 7. Soal 7: Pilihan Gambar (灯 -> lampu)
    Exercise(
        id = "u35_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灯",
        targetPinyin = "dēng",
        targetTranslation = "lampu",
        correctAnswer = "lampu",
        audioToSpeak = "灯",
        pictureOptions = listOf(
            PictureOption("u35_s2_p1_opt7_1", "lampu", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p1_opt7_2", "sofa", "", R.drawable.art_fam_chair, false),
            PictureOption("u35_s2_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u35_s2_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lampu -> dēng)
    Exercise(
        id = "u35_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampu",
        sentenceWithBlank = "灯 (________)",
        targetHanzi = "灯",
        targetPinyin = "dēng",
        correctAnswer = "deng",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "i", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "灯"
    ),

    // 9. Soal 9: Susun Kalimat (Kamar gelap, cepat nyalakan lampu.)
    Exercise(
        id = "u35_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar gelap sekali, cepat nyalakan lampu.",
        targetHanzi = "屋子 里 太 暗 ， 快 把 灯 打开 吧 。",
        targetPinyin = "Wūzi lǐ tài àn , kuài bǎ dēng dǎkāi ba .",
        wordChips = listOf("屋子:wūzi", "里:lǐ", "太:tài", "暗:àn", "，:,", "快:kuài", "把:bǎ", "灯:dēng", "打开:dǎkāi", "吧:ba", "。:."),
        correctAnswer = "屋子,里,太,暗,，,快,把,灯,打开,吧,。",
        audioToSpeak = "屋子里太暗，快把灯打开吧。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sofa & Lampu)
    Exercise(
        id = "u35_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p1_m10_1", "沙发", "shāfā", "sofa"),
            MatchPairItem("u35_s2_p1_m2", "灯", "dēng", "lampu"),
            MatchPairItem("u35_s2_p1_m3", "关掉", "guāndiào", "mematikan"),
            MatchPairItem("u35_s2_p1_m4", "打开", "dǎkāi", "menyalakan")
        )
    )
)

val bab35Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (空调 -> AC)
    Exercise(
        id = "u35_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        targetTranslation = "AC / pendingin",
        correctAnswer = "AC / pendingin",
        audioToSpeak = "空调",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_opt1", "AC / pendingin", "", R.drawable.art_weather_cold, true),
            PictureOption("u35_s2_p2_opt2", "sofa", "", R.drawable.art_fam_chair, false),
            PictureOption("u35_s2_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u35_s2_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ponsel hampir habis baterai, harus cas.)
    Exercise(
        id = "u35_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel hampir habis daya baterai, harus segera dicas.",
        targetHanzi = "手机 快 没 电 了 ， 得 马上 充电 。",
        targetPinyin = "Shǒujī kuài méi diàn le , děi mǎshàng chōngdiàn .",
        wordChips = listOf("手机:shǒujī", "快:kuài", "没:méi", "电:diàn", "了:le", "，:,", "得:děi", "马上:mǎshàng", "充电:chōngdiàn", "。:."),
        correctAnswer = "手机,快,没,电,了,，,得,马上,充电,。",
        audioToSpeak = "手机快要没电了，得马上充电。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Listrik & AC)
    Exercise(
        id = "u35_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p2_m1", "电", "diàn", "listrik / daya"),
            MatchPairItem("u35_s2_p2_m2", "空调", "kōngtiáo", "AC / pendingin"),
            MatchPairItem("u35_s2_p2_m3", "手机", "shǒujī", "ponsel"),
            MatchPairItem("u35_s2_p2_m4", "夏天", "xiàtiān", "musim panas")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (listrik -> diàn)
    Exercise(
        id = "u35_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "listrik / daya",
        sentenceWithBlank = "电 (________)",
        targetHanzi = "电",
        targetPinyin = "diàn",
        correctAnswer = "dian",
        keyboardKeys = listOf("d", "i", "a", "n", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "电"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u35_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas kamar panas, cepat nyalakan AC.",
        targetHanzi = "夏天 屋子 太 热 ， 快 把 空调 打开 。",
        targetPinyin = "Xiàtiān wūzi tài rè , kuài bǎ kōngtiáo dǎkāi .",
        wordChips = listOf("夏天:xiàtiān", "屋子:wūzi", "太:tài", "热:rè", "，:,", "快:kuài", "把:bǎ", "空调:kōngtiáo", "打开:dǎkāi", "。:."),
        correctAnswer = "夏天,屋子,太,热,，,快,把,空调,打开,。",
        illustrationRes = 0,
        audioToSpeak = "夏天屋子里太热，快把空调打开。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u35_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 之前 别 忘 了 关掉 空调 。",
        targetPinyin = "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .",
        targetTranslation = "Sebelum keluar jangan lupa matikan pendingin AC.",
        correctAnswer = "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .\n出门 之前 别 忘 了 关掉 空调 。",
        options = listOf(
            "Chūmén zhīqián bié wàng le guāndiào kōngtiáo .\n出门 之前 别 忘 了 关掉 空调 。",
            "Líkāi zhīqián bié wàng le suǒshang ménchuāng .\n离开 之前 别 忘 了 锁上 门窗 。",
            "Shuìjiào zhīqián bié wàng le guānshang diàndēng .\n睡觉 之前 别 忘 了 关上 电灯 。"
        ),
        audioToSpeak = "出门之前别忘了关掉空调。"
    ),

    // 7. Soal 7: Pilihan Gambar (电 -> listrik / daya)
    Exercise(
        id = "u35_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电",
        targetPinyin = "diàn",
        targetTranslation = "listrik / daya",
        correctAnswer = "listrik / daya",
        audioToSpeak = "电",
        pictureOptions = listOf(
            PictureOption("u35_s2_p2_opt7_1", "listrik / daya", "", R.drawable.art_fam_home, true),
            PictureOption("u35_s2_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u35_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u35_s2_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (AC -> kōngtiáo)
    Exercise(
        id = "u35_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "AC / pendingin",
        sentenceWithBlank = "空调 (________)",
        targetHanzi = "空调",
        targetPinyin = "kōngtiáo",
        correctAnswer = "kongtiao",
        keyboardKeys = listOf("k", "o", "n", "g", "t", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "空调"
    ),

    // 9. Soal 9: Susun Kalimat (Kamar mati listrik, tidak bisa menyalakan AC.)
    Exercise(
        id = "u35_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar mati listrik, tidak bisa menyalakan pendingin AC.",
        targetHanzi = "房间 停 电 了 ， 不 能 开 空调 。",
        targetPinyin = "Fángjiān tíng diàn le , bù néng kāi kōngtiáo .",
        wordChips = listOf("房间:fángjiān", "停:tíng", "电:diàn", "了:le", "，:,", "不:bù", "能:néng", "开:kāi", "空调:kōngtiáo", "。:."),
        correctAnswer = "房间,停,电,了,，,不,能,开,空调,。",
        audioToSpeak = "房间停电了，不能开空调。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Listrik & AC)
    Exercise(
        id = "u35_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u35_s2_p2_m10_1", "电", "diàn", "listrik"),
            MatchPairItem("u35_s2_p2_m10_2", "空调", "kōngtiáo", "AC"),
            MatchPairItem("u35_s2_p2_m3", "关掉", "guāndiào", "mematikan"),
            MatchPairItem("u35_s2_p2_m4", "马上", "mǎshàng", "segera")
        )
    )
)
