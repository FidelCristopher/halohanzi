package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab48Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (可爱 -> lucu menggemaskan)
    Exercise(
        id = "u48_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可爱",
        targetPinyin = "kě’ài",
        targetTranslation = "lucu",
        correctAnswer = "lucu",
        audioToSpeak = "可爱",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_opt1", "lucu", "", R.drawable.ic_pet_cat, true),
            PictureOption("u48_s2_p1_opt2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kucing di atas karpet sangat menggemaskan.)
    Exercise(
        id = "u48_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing di karpet tampangnya sangat lucu menggemaskan.",
        targetHanzi = "地毯 上 的 小猫 样子 非常 可爱 。",
        targetPinyin = "Dìtǎn shang de xiǎomāo yàngzi fēicháng kě’ài .",
        wordChips = listOf("地毯:Dìtǎn", "上:shang", "的:de", "小猫:xiǎomāo", "样子:yàngzi", "非常:fēicháng", "可爱:kě’ài", "。:."),
        correctAnswer = "地毯,上,的,小猫,样子,非常,可爱,。",
        audioToSpeak = "那只刚满月的小猫咪趴在毛毯上，样子特别可爱。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lucu & Mekar Bunga)
    Exercise(
        id = "u48_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p1_m1", "可爱", "kě’ài", "lucu menggemaskan"),
            MatchPairItem("u48_s2_p1_m2", "开花", "kāihuā", "berbunga / mekar"),
            MatchPairItem("u48_s2_p1_m3", "春天", "chūntiān", "musim semi"),
            MatchPairItem("u48_s2_p1_m4", "地毯", "dìtǎn", "karpet permadani")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lucu -> kě’ài)
    Exercise(
        id = "u48_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lucu / menggemaskan",
        sentenceWithBlank = "可爱 (________)",
        targetHanzi = "可爱",
        targetPinyin = "kě’ài",
        correctAnswer = "keai",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "可爱"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, pepohonan taman berbunga mekar.",
        targetHanzi = "春天 到来 ， 公园 的 树木 开花 了 。",
        targetPinyin = "Chūntiān dàolái , gōngyuán de shùmù kāihuā le .",
        wordChips = listOf("春天:Chūntiān", "到来:dàolái", "，:,", "公园:gōngyuán", "的:de", "树木:shùmù", "开花:kāihuā", "了:le", "。:."),
        correctAnswer = "春天,到来,，,公园,的,树木,开花,了,。",
        illustrationRes = 0,
        audioToSpeak = "春风吹拂大地，公园里的红桃花和白梨花竞相开花。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "院子 里 的 红色 玫瑰 渐渐 开花 。",
        targetPinyin = "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .",
        targetTranslation = "Mawar merah di halaman perlahan berbunga mekar.",
        correctAnswer = "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .\n院子 里 的 红色 玫瑰 渐渐 开花 。",
        options = listOf(
            "Yuànzi lǐ de hóngsè méigui jiànjiàn kāihuā .\n院子 里 的 红色 玫瑰 渐渐 开花 。",
            "Shānpō shang de yěshēng láncǎo qiāoqiāo tǔruǐ .\n山坡 上 的 野生 兰草 悄悄 吐蕊 。",
            "Hé’àn biān de cuìlǜ chuíliǔ mànmàn fāyá .\n河岸 边 的 翠绿 垂柳 慢慢 发芽 。"
        ),
        audioToSpeak = "院子里的红色玫瑰渐渐开花。"
    ),

    // 7. Soal 7: Pilihan Gambar (开花 -> berbunga mekar)
    Exercise(
        id = "u48_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开花",
        targetPinyin = "kāihuā",
        targetTranslation = "berbunga",
        correctAnswer = "berbunga",
        audioToSpeak = "开花",
        pictureOptions = listOf(
            PictureOption("u48_s2_p1_opt7_1", "berbunga", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u48_s2_p1_opt7_2", "kucing", "", R.drawable.ic_pet_cat, false),
            PictureOption("u48_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u48_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berbunga -> kāihuā)
    Exercise(
        id = "u48_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbunga / mekar",
        sentenceWithBlank = "开花 (________)",
        targetHanzi = "开花",
        targetPinyin = "kāihuā",
        correctAnswer = "kaihua",
        keyboardKeys = listOf("k", "a", "i", "h", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "开花"
    ),

    // 9. Soal 9: Susun Kalimat (Melihat bunga mekar membuat rasa nyaman.)
    Exercise(
        id = "u48_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menonton bunga mekar membuat orang merasa sangat nyaman.",
        targetHanzi = "看 鲜花 开花 让人 感觉 特别 舒适 。",
        targetPinyin = "Kàn xiānhuā kāihuā ràngrén gǎnjué tèbié shūshì .",
        wordChips = listOf("看:Kàn", "鲜花:xiānhuā", "开花:kāihuā", "让人:ràngrén", "感觉:gǎnjué", "特别:tèbié", "舒适:shūshì", "。:."),
        correctAnswer = "看,鲜花,开花,让人,感觉,特别,舒适,。",
        audioToSpeak = "看鲜花开花让人感觉特别舒适。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lucu & Berbunga)
    Exercise(
        id = "u48_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p1_m10_1", "可爱", "kě’ài", "lucu"),
            MatchPairItem("u48_s2_p1_m10_2", "开花", "kāihuā", "mekar berbunga"),
            MatchPairItem("u48_s2_p1_m3", "鲜花", "xiānhuā", "bunga segar"),
            MatchPairItem("u48_s2_p1_m4", "舒适", "shūshì", "nyaman")
        )
    )
)

val bab48Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (太阳 -> matahari / mentari)
    Exercise(
        id = "u48_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "太阳",
        targetPinyin = "tàiyáng",
        targetTranslation = "matahari",
        correctAnswer = "matahari",
        audioToSpeak = "太阳",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_opt1", "matahari", "", R.drawable.ic_sun_morning, true),
            PictureOption("u48_s2_p2_opt2", "bulan", "", R.drawable.ic_moon_night, false),
            PictureOption("u48_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u48_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Matahari pagi menyinari bumi dengan hangat.)
    Exercise(
        id = "u48_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari pagi yang hangat menyinari persada bumi.",
        targetHanzi = "早晨 温暖 的 太阳 照耀 着 大地 。",
        targetPinyin = "Zǎochen wēnnuǎn de tàiyáng zhàoyào zhe dàdì .",
        wordChips = listOf("早晨:Zǎochen", "温暖:wēnnuǎn", "的:de", "太阳:tàiyáng", "照耀:zhàoyào", "着:zhe", "大地:dàdì", "。:."),
        correctAnswer = "早晨,温暖,的,太阳,照耀,着,大地,。",
        audioToSpeak = "温暖明亮的太阳驱散了清晨笼罩在山林间的浓浓晨雾。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Surya & Rembulan)
    Exercise(
        id = "u48_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p2_m1", "太阳", "tàiyáng", "matahari / mentari"),
            MatchPairItem("u48_s2_p2_m2", "月亮", "yuèliang", "bulan purnama"),
            MatchPairItem("u48_s2_p2_m3", "照耀", "zhàoyào", "menyinari"),
            MatchPairItem("u48_s2_p2_m4", "大地", "dàdì", "persada bumi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (matahari -> tàiyáng)
    Exercise(
        id = "u48_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matahari",
        sentenceWithBlank = "太阳 (________)",
        targetHanzi = "太阳",
        targetPinyin = "tàiyáng",
        correctAnswer = "taiyang",
        keyboardKeys = listOf("t", "a", "i", "y", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "太阳"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u48_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bulan di langit malam bulat dan amat terang.",
        targetHanzi = "夜空 中 的 月亮 又 圆 又 明亮 。",
        targetPinyin = "Yèkōng zhōng de yuèliang yòu yuán yòu míngliàng .",
        wordChips = listOf("夜空:Yèkōng", "中:zhōng", "的:de", "月亮:yuèliang", "又:yòu", "圆:yuán", "又:yòu", "明亮:míngliàng", "。:."),
        correctAnswer = "夜空,中,的,月亮,又,圆,又,明亮,。",
        illustrationRes = 0,
        audioToSpeak = "农历八月十五的月亮又圆又大，照亮了整个大地。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u48_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚 太阳 落下 ， 天边 一片 金黄 。",
        targetPinyin = "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .",
        targetTranslation = "Kala senja mentari tenggelam, langit keemasan.",
        correctAnswer = "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .\n傍晚 太阳 落下 ， 天边 一片 金黄 。",
        options = listOf(
            "Bàngwǎn tàiyáng luòxià , tiānbiān yípiàn jīnhuáng .\n傍晚 太阳 落下 ， 天边 一片 金黄 。",
            "Qīngchén nóngwù sànjìn , yǎnqián yípiàn qínglǎng .\n清晨 浓雾 散尽 ， 眼前 一片 晴朗 。",
            "Shēnqiū fēngyè piāoluò , dìshang yípiàn huǒhóng .\n深秋 枫叶 飘落 ， 地上 一片 火红 。"
        ),
        audioToSpeak = "傍晚太阳落下，天边一片金黄。"
    ),

    // 7. Soal 7: Pilihan Gambar (月亮 -> bulan malam)
    Exercise(
        id = "u48_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        targetTranslation = "bulan",
        correctAnswer = "bulan",
        audioToSpeak = "月亮",
        pictureOptions = listOf(
            PictureOption("u48_s2_p2_opt7_1", "bulan", "", R.drawable.ic_moon_night, true),
            PictureOption("u48_s2_p2_opt7_2", "matahari", "", R.drawable.ic_sun_morning, false),
            PictureOption("u48_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u48_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bulan -> yuèliang)
    Exercise(
        id = "u48_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bulan",
        sentenceWithBlank = "月亮 (________)",
        targetHanzi = "月亮",
        targetPinyin = "yuèliang",
        correctAnswer = "yueliang",
        keyboardKeys = listOf("y", "u", "e", "l", "i", "a", "n", "g", "o", "b", "d", "h"),
        audioToSpeak = "月亮"
    ),

    // 9. Soal 9: Susun Kalimat (Di bawah sinar rembulan kami berjalan santai.)
    Exercise(
        id = "u48_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di bawah terang rembulan kami berjalan santai mengobrol.",
        targetHanzi = "在 明亮 月亮 下 我们 散步 聊天 。",
        targetPinyin = "Zài míngliàng yuèliang xià wǒmen sànbù liáotiān .",
        wordChips = listOf("在:Zài", "明亮:míngliàng", "月亮:yuèliang", "下:xià", "我们:wǒmen", "散步:sànbù", "聊天:liáotiān", "。:."),
        correctAnswer = "在,明亮,月亮,下,我们,散步,聊天,。",
        audioToSpeak = "在明亮月亮下我们散步聊天。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mentari & Rembulan)
    Exercise(
        id = "u48_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s2_p2_m10_1", "太阳", "tàiyáng", "matahari"),
            MatchPairItem("u48_s2_p2_m10_2", "月亮", "yuèliang", "bulan"),
            MatchPairItem("u48_s2_p2_m3", "夜空", "yèkōng", "langit malam"),
            MatchPairItem("u48_s2_p2_m4", "散步", "sànbù", "jalan santai")
        )
    )
)
