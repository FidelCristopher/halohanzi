package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage5Part1Exercises = listOf(
    Exercise(
        id = "u91_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演唱",
        targetPinyin = "yǎnchàng",
        targetTranslation = "menyanyi di panggung",
        correctAnswer = "menyanyi di panggung",
        audioToSpeak = "演唱",
        pictureOptions = listOf(
            PictureOption("u91_s5_p1_opt1_1", "menyanyi di panggung", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u91_s5_p1_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u91_s5_p1_opt1_3", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u91_s5_p1_opt1_4", "hidung", "", R.drawable.art_body_nose, false)
        )
    ),

    Exercise(
        id = "u91_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada pesta malam itu dia menyanyikan sebuah lagu klasik yang sangat populer.",
        targetHanzi = "晚会 上 她 演唱 了 一 首 经典 歌曲 。",
        targetPinyin = "Wǎnhuì shàng tā yǎnchàng le yì shǒu jīngdiǎn gēqǔ .",
        wordChips = listOf("晚会:Wǎnhuì", "上:shàng", "她:tā", "演唱:yǎnchàng", "了:le", "一:yì", "首:shǒu", "经典:jīngdiǎn", "歌曲:gēqǔ", "。:."),
        correctAnswer = "晚会,上,她,演唱,了,一,首,经典,歌曲,。",
        audioToSpeak = "晚会上她演唱了一首经典歌曲。"
    ),

    Exercise(
        id = "u91_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s5_p1_m3_1", "演唱", "yǎnchàng", "menyanyi di pentas"),
            MatchPairItem("u91_s5_p1_m3_2", "演出", "yǎnchū", "pertunjukan / tampil"),
            MatchPairItem("u91_s5_p1_m3_3", "晚会", "wǎnhuì", "pesta malam"),
            MatchPairItem("u91_s5_p1_m3_4", "歌曲", "gēqǔ", "lagu")
        )
    ),

    Exercise(
        id = "u91_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyanyi di panggung",
        sentenceWithBlank = "演唱 (________)",
        targetHanzi = "演唱",
        targetPinyin = "yǎnchàng",
        correctAnswer = "yanchang",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "演唱"
    ),

    Exercise(
        id = "u91_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertunjukan seni malam ini berlangsung sangat sukses dan mendapat pujian hangat.",
        targetHanzi = "今晚 的 文艺 演出 取得 了 圆满 成功 。",
        targetPinyin = "Jīnwǎn de wényì yǎnchū qǔdé le yuánmǎn chénggōng .",
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "文艺:wényì", "演出:yǎnchū", "取得:qǔdé", "了:le", "圆满:yuánmǎn", "成功:chénggōng", "。:."),
        correctAnswer = "今晚,的,文艺,演出,取得,了,圆满,成功,。",
        illustrationRes = 0,
        audioToSpeak = "今晚的文艺演出取得了圆满成功。"
    ),

    Exercise(
        id = "u91_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 准备 这 场 演出 ， 乐队 排练 了 整整 两 个 月 。",
        targetPinyin = "Wèile zhǔnbèi zhè chǎng yǎnchū , yuèduì páiliàn le zhěngzhěng liǎng gè yuè .",
        targetTranslation = "Demi menyiapkan pertunjukan ini, grup musik berlatih penuh selama dua bulan.",
        correctAnswer = "Wèile zhǔnbèi zhè chǎng yǎnchū , yuèduì páiliàn le zhěngzhěng liǎng gè yuè .\n为了 准备 这 场 演出 ， 乐队 排练 了 整整 两 个 月 。",
        options = listOf(
            "Wèile zhǔnbèi zhè chǎng yǎnchū , yuèduì páiliàn le zhěngzhěng liǎng gè yuè .\n为了 准备 这 场 演出 ， 乐队 排练 了 整整 两 个 月 。",
            "Wǒmen měitiān wǎnshang dōu zài jiā liànxí tán gāngqín .\n我们 每天 晚上 都 在 家 练习 弹 钢琴 。",
            "Zhè jiā cāntīng de dàn’gāo hé kāfēi dōu hěn xiāng .\n这 家 餐厅 的 蛋糕 和 咖啡 都 很 香 。"
        ),
        audioToSpeak = "为了准备这场演出，乐队排练了整整两个月。"
    ),

    Exercise(
        id = "u91_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "演出",
        targetPinyin = "yǎnchū",
        targetTranslation = "pertunjukan / tampil",
        correctAnswer = "pertunjukan / tampil",
        audioToSpeak = "演出",
        pictureOptions = listOf(
            PictureOption("u91_s5_p1_opt7_1", "pertunjukan / tampil", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u91_s5_p1_opt7_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u91_s5_p1_opt7_3", "tinggi badan", "", R.drawable.art_body_height, false),
            PictureOption("u91_s5_p1_opt7_4", "mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u91_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertunjukan / tampil",
        sentenceWithBlank = "演出 (________)",
        targetHanzi = "演出",
        targetPinyin = "yǎnchū",
        correctAnswer = "yanchu",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "u", "e", "i", "o", "g", "b", "d"),
        audioToSpeak = "演出"
    ),

    Exercise(
        id = "u91_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paduan suara mahasiswa itu menyanyikan lagu daerah dengan sangat kompak.",
        targetHanzi = "合唱团 深情 演唱 了 一 首 传统 民歌 。",
        targetPinyin = "Héchàngtuán shēnqíng yǎnchàng le yì shǒu chuántǒng míngē .",
        wordChips = listOf("合唱团:Héchàngtuán", "深情:shēnqíng", "演唱:yǎnchàng", "了:le", "一:yì", "首:shǒu", "传统:chuántǒng", "民歌:míngē", "。:."),
        correctAnswer = "合唱团,深情,演唱,了,一,首,传统,民歌,。",
        audioToSpeak = "合唱团深情演唱了一首传统民歌。"
    ),

    Exercise(
        id = "u91_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s5_p1_m10_1", "演唱", "yǎnchàng", "tampil menyanyi"),
            MatchPairItem("u91_s5_p1_m10_2", "演出", "yǎnchū", "pementasan"),
            MatchPairItem("u91_s5_p1_m10_3", "乐队", "yuèduì", "grup musik / band"),
            MatchPairItem("u91_s5_p1_m10_4", "民歌", "míngē", "lagu daerah")
        )
    )
)

val bab91Stage5Part2Exercises = listOf(
    Exercise(
        id = "u91_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游玩",
        targetPinyin = "yóuwán",
        targetTranslation = "berekreasi / jalan-jalan",
        correctAnswer = "berekreasi / jalan-jalan",
        audioToSpeak = "游玩",
        pictureOptions = listOf(
            PictureOption("u91_s5_p2_opt1_1", "berekreasi / jalan-jalan", "", R.drawable.art_tour_travel, true),
            PictureOption("u91_s5_p2_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u91_s5_p2_opt1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u91_s5_p2_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u91_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari libur ini kami berencana pergi berekreasi ke taman hiburan bersama.",
        targetHanzi = "这个 假日 我们 打算 一起 去 游乐园 游玩 。",
        targetPinyin = "Zhège jiàrì wǒmen dǎsuàn yìqǐ qù yóulèyuán yóuwán .",
        wordChips = listOf("这个:Zhège", "假日:jiàrì", "我们:wǒmen", "打算:dǎsuàn", "一起:yìqǐ", "去:qù", "游乐园:yóulèyuán", "游玩:yóuwán", "。:."),
        correctAnswer = "这个,假日,我们,打算,一起,去,游乐园,游玩,。",
        audioToSpeak = "这个假日我们打算一起去游乐园游玩。"
    ),

    Exercise(
        id = "u91_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s5_p2_m3_1", "游玩", "yóuwán", "berekreasi / wisata"),
            MatchPairItem("u91_s5_p2_m3_2", "作为", "zuòwéi", "sebagai"),
            MatchPairItem("u91_s5_p2_m3_3", "游乐园", "yóulèyuán", "taman hiburan"),
            MatchPairItem("u91_s5_p2_m3_4", "艺术家", "yìshùjiā", "seniman")
        )
    ),

    Exercise(
        id = "u91_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berekreasi / jalan-jalan",
        sentenceWithBlank = "游玩 (________)",
        targetHanzi = "游玩",
        targetPinyin = "yóuwán",
        correctAnswer = "youwan",
        keyboardKeys = listOf("y", "o", "u", "w", "a", "n", "e", "i", "g", "b", "c", "h"),
        audioToSpeak = "游玩"
    ),

    Exercise(
        id = "u91_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebagai seorang aktor profesional, dia selalu menghargai setiap peran kecil.",
        targetHanzi = "作为 一 名 专业 演员 ， 他 珍惜 每个 角色 。",
        targetPinyin = "Zuòwéi yì míng zhuānyè yǎnyuán , tā zhēnxī měigè juésè .",
        wordChips = listOf("作为:Zuòwéi", "一:yì", "名:míng", "专业:zhuānyè", "演员:yǎnyuán", "，:,", "他:tā", "珍惜:zhēnxī", "每个:měigè", "角色:juésè", "。:."),
        correctAnswer = "作为,一,名,专业,演员,，,他,珍惜,每个,角色,。",
        illustrationRes = 0,
        audioToSpeak = "作为一名专业演员，他珍惜每个角色。"
    ),

    Exercise(
        id = "u91_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作为 艺术 爱好者 ， 我 经常 去 剧院 欣赏 演出 。",
        targetPinyin = "Zuòwéi yìshù àihàozhě , wǒ jīngcháng qù jùyuàn xīnshǎng yǎnchū .",
        targetTranslation = "Sebagai pencinta seni, saya sering pergi ke gedung teater menikmati pertunjukan.",
        correctAnswer = "Zuòwéi yìshù àihàozhě , wǒ jīngcháng qù jùyuàn xīnshǎng yǎnchū .\n作为 艺术 爱好者 ， 我 经常 去 剧院 欣赏 演出 。",
        options = listOf(
            "Zuòwéi yìshù àihàozhě , wǒ jīngcháng qù jùyuàn xīnshǎng yǎnchū .\n作为 艺术 爱好者 ， 我 经常 去 剧院 欣赏 演出 。",
            "Jīntiān tiānqì fēicháng nuǎnhuo , shìhé qù jiāowài yěcān .\n今天 天气 非常 暖和 ， 适合 去 郊外 野餐 。",
            "Dìdi měitiān fàngxué hòu dōu zài cāochǎng tī zúqiú .\n弟弟 每天 放学 后 都 在 操场 踢 足球 。"
        ),
        audioToSpeak = "作为艺术爱好者，我经常去剧院欣赏演出。"
    ),

    Exercise(
        id = "u91_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作为",
        targetPinyin = "zuòwéi",
        targetTranslation = "sebagai",
        correctAnswer = "sebagai",
        audioToSpeak = "作为",
        pictureOptions = listOf(
            PictureOption("u91_s5_p2_opt7_1", "sebagai", "", R.drawable.art_person_single, true),
            PictureOption("u91_s5_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u91_s5_p2_opt7_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u91_s5_p2_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u91_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagai",
        sentenceWithBlank = "作为 (________)",
        targetHanzi = "作为",
        targetPinyin = "zuòwéi",
        correctAnswer = "zuowei",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "i", "a", "n", "g", "b", "c", "h"),
        audioToSpeak = "作为"
    ),

    Exercise(
        id = "u91_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman budaya di pusat kota sangat cocok untuk dikunjungi saat akhir pekan.",
        targetHanzi = "市中心 的 文化 公园 很 适合 周末 去 游玩 。",
        targetPinyin = "Shìzhōngxīn de wénhuà gōngyuán hěn shìhé zhōumò qù yóuwán .",
        wordChips = listOf("市中心:Shìzhōngxīn", "的:de", "文化:wénhuà", "公园:gōngyuán", "很:hěn", "适合:shìhé", "周末:zhōumò", "去:qù", "游玩:yóuwán", "。:."),
        correctAnswer = "市中心,的,文化,公园,很,适合,周末,去,游玩,。",
        audioToSpeak = "市中心的文化公园很适合周末去游玩。"
    ),

    Exercise(
        id = "u91_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s5_p2_m10_1", "游玩", "yóuwán", "bermain wisata"),
            MatchPairItem("u91_s5_p2_m10_2", "作为", "zuòwéi", "selaku / sebagai"),
            MatchPairItem("u91_s5_p2_m10_3", "爱好者", "àihàozhě", "penggemar / pencinta"),
            MatchPairItem("u91_s5_p2_m10_4", "欣赏", "xīnshǎng", "mengapresiasi")
        )
    )
)
