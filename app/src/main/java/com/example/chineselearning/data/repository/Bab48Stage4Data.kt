package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab48Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (地图 -> peta geografis)
    Exercise(
        id = "u48_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地图",
        targetPinyin = "dìtú",
        targetTranslation = "peta",
        correctAnswer = "peta",
        audioToSpeak = "地图",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_opt1", "peta", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u48_s4_p1_opt2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u48_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sebelum berangkat periksa peta jalan.)
    Exercise(
        id = "u48_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum berangkat silakan cermati peta transportasi.",
        targetHanzi = "出发 前 请 仔细 查看 交通 地图 。",
        targetPinyin = "Chūfā qián qǐng zǐxì chákàn jiāotōng dìtú .",
        wordChips = listOf("出发:Chūfā", "前:qián", "请:qǐng", "仔细:zǐxì", "查看:chákàn", "交通:jiāotōng", "地图:dìtú", "。:."),
        correctAnswer = "出发,前,请,仔细,查看,交通,地图,。",
        audioToSpeak = "出发前大家围在桌前仔细查看路线详细的全国交通地图。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Peta & Di Mana-mana)
    Exercise(
        id = "u48_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p1_m1", "地图", "dìtú", "peta geografis"),
            MatchPairItem("u48_s4_p1_m2", "到处", "dàochù", "di mana-mana"),
            MatchPairItem("u48_s4_p1_m3", "交通", "jiāotōng", "lalu lintas"),
            MatchPairItem("u48_s4_p1_m4", "花香", "huāxiāng", "wangi bunga")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (peta -> dìtú)
    Exercise(
        id = "u48_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peta",
        sentenceWithBlank = "地图 (________)",
        targetHanzi = "地图",
        targetPinyin = "dìtú",
        correctAnswer = "ditu",
        keyboardKeys = listOf("d", "i", "t", "u", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "地图"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi di hutan di mana-mana tercium wangi bunga.",
        targetHanzi = "春天 树林 里 到处 飘 着 花香 。",
        targetPinyin = "Chūntiān shùlín lǐ dàochù piāo zhe huāxiāng .",
        wordChips = listOf("春天:Chūntiān", "树林:shùlín", "里:lǐ", "到处:dàochù", "飘:piāo", "着:zhe", "花香:huāxiāng", "。:."),
        correctAnswer = "春天,树林,里,到处,飘,着,花香,。",
        illustrationRes = 0,
        audioToSpeak = "春天百花盛开，田野郊外到处弥漫着醉人的芳香。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 书店 摆放 着 各种 地图 。",
        targetPinyin = "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .",
        targetTranslation = "Toko buku ini memajang aneka ragam peta.",
        correctAnswer = "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .\n这 家 书店 摆放 着 各种 地图 。",
        options = listOf(
            "Zhè jiā shūdiàn bǎifàng zhe gèzhǒng dìtú .\n这 家 书店 摆放 着 各种 地图 。",
            "Nà jiān zhǎntīng chénliè zhe gèlèi huàjuàn .\n那 间 展厅 陈列 着 各类 画卷 。",
            "Nà zuò kùfáng chǔcáng zhe duōliàng biāoběn .\n那 座 库房 储藏 着 多量 标本 。"
        ),
        audioToSpeak = "这家书店摆放着各种地图。"
    ),

    // 7. Soal 7: Pilihan Gambar (到处 -> di mana-mana)
    Exercise(
        id = "u48_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        targetTranslation = "di mana-mana",
        correctAnswer = "di mana-mana",
        audioToSpeak = "到处",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_opt7_1", "di mana-mana", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u48_s4_p1_opt7_2", "tiket", "", R.drawable.ic_tour_flight_ticket, false),
            PictureOption("u48_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u48_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (di mana-mana -> dàochù)
    Exercise(
        id = "u48_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana-mana",
        sentenceWithBlank = "到处 (________)",
        targetHanzi = "到处",
        targetPinyin = "dàochù",
        correctAnswer = "daochu",
        keyboardKeys = listOf("d", "a", "o", "c", "h", "u", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "到处"
    ),

    // 9. Soal 9: Susun Kalimat (Di kebun binatang di mana-mana ada wisatawan gembira.)
    Exercise(
        id = "u48_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kebun binatang di segala penjuru dipenuhi pengunjung riang.",
        targetHanzi = "动物园 里 到处 是 欢乐 的 游人 。",
        targetPinyin = "Dòngwùyuán lǐ dàochù shì huānlè de yóurén .",
        wordChips = listOf("动物园:Dòngwùyuán", "里:lǐ", "到处:dàochù", "是:shì", "欢乐:huānlè", "的:de", "游人:yóurén", "。:."),
        correctAnswer = "动物园,里,到处,是,欢乐,的,游人,。",
        audioToSpeak = "动物园里到处是欢乐的游人。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Peta & Persebaran)
    Exercise(
        id = "u48_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p1_m10_1", "地图", "dìtú", "peta"),
            MatchPairItem("u48_s4_p1_m10_2", "到处", "dàochù", "di mana-mana"),
            MatchPairItem("u48_s4_p1_m3", "游人", "yóurén", "pengunjung"),
            MatchPairItem("u48_s4_p1_m4", "查看", "chákàn", "memeriksa")
        )
    )
)

val bab48Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (带 -> membawa)
    Exercise(
        id = "u48_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带",
        targetPinyin = "dài",
        targetTranslation = "membawa",
        correctAnswer = "membawa",
        audioToSpeak = "带",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_opt1", "membawa", "", R.drawable.ic_tour_flight_ticket, true),
            PictureOption("u48_s4_p2_opt2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Bepergian ingatlah bawa payung.)
    Exercise(
        id = "u48_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bepergian ke luar ingat bawa serta sebuah payung.",
        targetHanzi = "出门 旅行 记得 随身 带 一 把 伞 。",
        targetPinyin = "Chūmén lǚxíng jìde suíshēn dài yì bǎ sǎn .",
        wordChips = listOf("出门:Chūmén", "旅行:lǚxíng", "记得:jìde", "随身:suíshēn", "带:dài", "一:yì", "把:bǎ", "伞:sǎn", "。:."),
        correctAnswer = "出门,旅行,记得,随身,带,一,把,伞,。",
        audioToSpeak = "去热带雨林考察务必要随身带足应急物品。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Akhiran Benda & Membawa)
    Exercise(
        id = "u48_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p2_m1", "子", "zi", "akhiran benda"),
            MatchPairItem("u48_s4_p2_m2", "带", "dài", "membawa"),
            MatchPairItem("u48_s4_p2_m3", "杯子", "bēizi", "cangkir gelas"),
            MatchPairItem("u48_s4_p2_m4", "果子", "guǒzi", "buah biji")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (akhiran benda -> zi)
    Exercise(
        id = "u48_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran benda",
        sentenceWithBlank = "子 (________)",
        targetHanzi = "子",
        targetPinyin = "zi",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak memungut biji buah pohon di padang rumput.",
        targetHanzi = "孩子们 在 草地 拾起 松 果子 。",
        targetPinyin = "Háizimen zài cǎodì shíqǐ sōng guǒzi .",
        wordChips = listOf("孩子们:Háizimen", "在:zài", "草地:cǎodì", "拾起:shíqǐ", "松:sōng", "果子:guǒzi", "。:."),
        correctAnswer = "孩子们,在,草地,拾起,松,果子,。",
        illustrationRes = 0,
        audioToSpeak = "孩子们在草地上捡起许多掉落的小树枝和松果子。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这个 杯子 带 到 餐厅 去 。",
        targetPinyin = "Qǐng bǎ zhège bēizi dài dào cāntīng qù .",
        targetTranslation = "Tolong bawa cangkir ini ke ruang makan.",
        correctAnswer = "Qǐng bǎ zhège bēizi dài dào cāntīng qù .\n请 把 这个 杯子 带 到 餐厅 去 。",
        options = listOf(
            "Qǐng bǎ zhège bēizi dài dào cāntīng qù .\n请 把 这个 杯子 带 到 餐厅 去 。",
            "Qǐng bǎ nàfèn bàokān dì dào kètīng lái .\n请 把 那份 报刊 递 到 客厅 来 。",
            "Qǐng jiāng zhèběn zìdiǎn sòng dào shūfáng zhōng .\n请 将 这本 字典 送 到 书房 中 。"
        ),
        audioToSpeak = "请把这个杯子带到餐厅去。"
    ),

    // 7. Soal 7: Pilihan Gambar (子 -> akhiran nomina benda)
    Exercise(
        id = "u48_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "子",
        targetPinyin = "zi",
        targetTranslation = "akhiran kata",
        correctAnswer = "akhiran kata",
        audioToSpeak = "子",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_opt7_1", "akhiran kata", "", R.drawable.ic_edu_study, true),
            PictureOption("u48_s4_p2_opt7_2", "burung", "", R.drawable.ic_nature_bird_singing, false),
            PictureOption("u48_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u48_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (membawa -> dài)
    Exercise(
        id = "u48_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa",
        sentenceWithBlank = "带 (________)",
        targetHanzi = "带",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "带"
    ),

    // 9. Soal 9: Susun Kalimat (Ibu membawa anak berjalan di tepi danau.)
    Exercise(
        id = "u48_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu membawa serta anak berjalan santai di tepi danau.",
        targetHanzi = "妈妈 带 着 孩子 在 湖边 散步 。",
        targetPinyin = "Māma dài zhe háizi zài húbiān sànbù .",
        wordChips = listOf("妈妈:Māma", "带:dài", "着:zhe", "孩子:háizi", "在:zài", "湖边:húbiān", "散步:sànbù", "。:."),
        correctAnswer = "妈妈,带,着,孩子,在,湖边,散步,。",
        audioToSpeak = "妈妈带着孩子在湖边散步。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akhiran & Membawa)
    Exercise(
        id = "u48_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p2_m10_1", "子", "zi", "akhiran nomina"),
            MatchPairItem("u48_s4_p2_m10_2", "带", "dài", "membawa"),
            MatchPairItem("u48_s4_p2_m3", "湖边", "húbiān", "tepi danau"),
            MatchPairItem("u48_s4_p2_m4", "随身", "suíshēn", "pada diri")
        )
    )
)
