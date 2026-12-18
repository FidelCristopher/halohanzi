package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab83Stage4Part1Exercises = listOf(
    Exercise(
        id = "u83_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客厅",
        targetPinyin = "kètīng",
        targetTranslation = "ruang tamu",
        correctAnswer = "ruang tamu",
        audioToSpeak = "客厅",
        pictureOptions = listOf(
            PictureOption("u83_s4_p1_opt1_1", "ruang tamu", "", R.drawable.art_fam_room, true),
            PictureOption("u83_s4_p1_opt1_2", "naik ke atas", "", R.drawable.art_pos_up, false),
            PictureOption("u83_s4_p1_opt1_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u83_s4_p1_opt1_4", "buku mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u83_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di ruang tamu penginapan ini terdapat sofa yang nyaman dan TV besar.",
        targetHanzi = "这家 民宿 的 客厅 里 有 舒适 的 沙发 。",
        targetPinyin = "Zhèjiā mínsù de kètīng lǐ yǒu shūshì de shāfā .",
        wordChips = listOf("这家:Zhèjiā", "民宿:mínsù", "的:de", "客厅:kètīng", "里:lǐ", "有:yǒu", "舒适:shūshì", "的:de", "沙发:shāfā", "。:."),
        correctAnswer = "这家,民宿,的,客厅,里,有,舒适,的,沙发,。",
        audioToSpeak = "这家民宿的客厅里有舒适的沙发。"
    ),

    Exercise(
        id = "u83_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s4_p1_m3_1", "客厅", "kètīng", "ruang tamu"),
            MatchPairItem("u83_s4_p1_m3_2", "旅馆", "lǚguǎn", "penginapan / hotel"),
            MatchPairItem("u83_s4_p1_m3_3", "舒适", "shūshì", "nyaman"),
            MatchPairItem("u83_s4_p1_m3_4", "整洁", "zhěngjié", "rapi & bersih")
        )
    ),

    Exercise(
        id = "u83_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang tamu",
        sentenceWithBlank = "客厅 (________)",
        targetHanzi = "客厅",
        targetPinyin = "kètīng",
        correctAnswer = "keting",
        keyboardKeys = listOf("k", "e", "t", "i", "n", "g", "a", "o", "u", "b", "c", "h"),
        audioToSpeak = "客厅"
    ),

    Exercise(
        id = "u83_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penginapan kecil dekat stasiun ini bersih dan harganya terjangkau.",
        targetHanzi = "车站 附近 这家 小 旅馆 非常 干净 实惠 。",
        targetPinyin = "Chēzhàn fùjìn zhèjiā xiǎo lǚguǎn fēicháng gānjìng shíhuì .",
        wordChips = listOf("车站:Chēzhàn", "附近:fùjìn", "这家:zhèjiā", "小:xiǎo", "旅馆:lǚguǎn", "非常:fēicháng", "干净:gānjìng", "实惠:shíhuì", "。:."),
        correctAnswer = "车站,附近,这家,小,旅馆,非常,干净,实惠,。",
        illustrationRes = 0,
        audioToSpeak = "车站附近这家小旅馆非常干净实惠。"
    ),

    Exercise(
        id = "u83_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 提前 在 网上 订 了 景区 旁边 的 旅馆 。",
        targetPinyin = "Wǒmen tíqián zài wǎngshàng dìng le jǐngqū pángbiān de lǚguǎn .",
        targetTranslation = "Kami sudah memesan penginapan di sebelah kawasan wisata secara online lebih awal.",
        correctAnswer = "Wǒmen tíqián zài wǎngshàng dìng le jǐngqū pángbiān de lǚguǎn .\n我们 提前 在 网上 订 了 景区 旁边 的 旅馆 。",
        options = listOf(
            "Wǒmen tíqián zài wǎngshàng dìng le jǐngqū pángbiān de lǚguǎn .\n我们 提前 在 网上 订 了 景区 旁边 的 旅馆 。",
            "Tā měi gè zhōumò dōu qù línjū jiā xué zuò miànbāo .\n他 每 个 周末 都 去 邻居 家 学 做 面包 。",
            "Xuéxiào de túshūguǎn jīntiān wǎnshang jiǔdiǎn guānmén .\n学校 的 图书馆 今天 晚上 九点 关门 。"
        ),
        audioToSpeak = "我们提前在网上订了景区旁边的旅馆。"
    ),

    Exercise(
        id = "u83_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅馆",
        targetPinyin = "lǚguǎn",
        targetTranslation = "penginapan / hotel",
        correctAnswer = "penginapan / hotel",
        audioToSpeak = "旅馆",
        pictureOptions = listOf(
            PictureOption("u83_s4_p1_opt7_1", "penginapan / hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u83_s4_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u83_s4_p1_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u83_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u83_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penginapan / hotel",
        sentenceWithBlank = "旅馆 (________)",
        targetHanzi = "旅馆",
        targetPinyin = "lǚguǎn",
        correctAnswer = "lvguan",
        keyboardKeys = listOf("l", "v", "g", "u", "a", "n", "e", "i", "o", "b", "c", "h"),
        audioToSpeak = "旅馆"
    ),

    Exercise(
        id = "u83_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sekeluarga duduk di ruang tamu melihat foto-foto liburan bersama.",
        targetHanzi = "我们 一家人 坐 在 客厅 里 看 旅游 照片 。",
        targetPinyin = "Wǒmen yìjiārén zuò zài kètīng lǐ kàn lǚyóu zhàopiàn .",
        wordChips = listOf("我们:Wǒmen", "一家人:yìjiārén", "坐:zuò", "在:zài", "客厅:kètīng", "里:lǐ", "看:kàn", "旅游:lǚyóu", "照片:zhàopiàn", "。:."),
        correctAnswer = "我们,一家人,坐,在,客厅,里,看,旅游,照片,。",
        audioToSpeak = "我们一家人坐在客厅里看旅游照片。"
    ),

    Exercise(
        id = "u83_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s4_p1_m10_1", "客厅", "kètīng", "ruang keluarga"),
            MatchPairItem("u83_s4_p1_m10_2", "旅馆", "lǚguǎn", "penginapan"),
            MatchPairItem("u83_s4_p1_m10_3", "实惠", "shíhuì", "terjangkau / hemat"),
            MatchPairItem("u83_s4_p1_m10_4", "民宿", "mínsù", "homestay")
        )
    )
)

val bab83Stage4Part2Exercises = listOf(
    Exercise(
        id = "u83_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅行",
        targetPinyin = "lǚxíng",
        targetTranslation = "bepergian / berwisata",
        correctAnswer = "bepergian / berwisata",
        audioToSpeak = "旅行",
        pictureOptions = listOf(
            PictureOption("u83_s4_p2_opt1_1", "bepergian / berwisata", "", R.drawable.art_cloth_bag, true),
            PictureOption("u83_s4_p2_opt1_2", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u83_s4_p2_opt1_3", "keluar", "", R.drawable.art_pos_out, false),
            PictureOption("u83_s4_p2_opt1_4", "masuk", "", R.drawable.art_pos_in, false)
        )
    ),

    Exercise(
        id = "u83_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bepergian bersama sahabat dapat memperluas wawasan dan menambah pengalaman.",
        targetHanzi = "和 好朋友 一起 旅行 可以 开阔 眼界 。",
        targetPinyin = "Hé hǎopéngyou yìqǐ lǚxíng kěyǐ kāikuò yǎnjiè .",
        wordChips = listOf("和:Hé", "好朋友:hǎopéngyou", "一起:yìqǐ", "旅行:lǚxíng", "可以:kěyǐ", "开阔:kāikuò", "眼界:yǎnjiè", "。:."),
        correctAnswer = "和,好朋友,一起,旅行,可以,开阔,眼界,。",
        audioToSpeak = "和好朋友一起旅行可以开阔眼界。"
    ),

    Exercise(
        id = "u83_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s4_p2_m3_1", "旅行", "lǚxíng", "bepergian / wisata"),
            MatchPairItem("u83_s4_p2_m3_2", "美景", "měijǐng", "pemandangan indah"),
            MatchPairItem("u83_s4_p2_m3_3", "眼界", "yǎnjiè", "wawasan"),
            MatchPairItem("u83_s4_p2_m3_4", "回忆", "huíyì", "kenangan")
        )
    ),

    Exercise(
        id = "u83_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bepergian / berwisata",
        sentenceWithBlank = "旅行 (________)",
        targetHanzi = "旅行",
        targetPinyin = "lǚxíng",
        correctAnswer = "lvxing",
        keyboardKeys = listOf("l", "v", "x", "i", "n", "g", "a", "e", "o", "u", "b", "h"),
        audioToSpeak = "旅行"
    ),

    Exercise(
        id = "u83_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan indah sepanjang perjalanan membuat kami melupakan rasa lelah.",
        targetHanzi = "一路 上 的 美景 让 我们 忘记 了 疲劳 。",
        targetPinyin = "Yílù shàng de měijǐng ràng wǒmen wàngjì le píláo .",
        wordChips = listOf("一路:Yílù", "上:shàng", "的:de", "美景:měijǐng", "让:ràng", "我们:wǒmen", "忘记:wàngjì", "了:le", "疲劳:píláo", "。:."),
        correctAnswer = "一路,上,的,美景,让,我们,忘记,了,疲劳,。",
        illustrationRes = 0,
        audioToSpeak = "一路上的美景让我们忘记了疲劳。"
    ),

    Exercise(
        id = "u83_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 云南 旅行 给 我 留下 了 美好 的 回忆 。",
        targetPinyin = "Zhècì Yúnnán lǚxíng gěi wǒ liúxià le měihǎo de huíyì .",
        targetTranslation = "Perjalanan wisata ke Yunnan kali ini meninggalkan kenangan indah bagi saya.",
        correctAnswer = "Zhècì Yúnnán lǚxíng gěi wǒ liúxià le měihǎo de huíyì .\n这次 云南 旅行 给 我 留下 了 美好 的 回忆 。",
        options = listOf(
            "Zhècì Yúnnán lǚxíng gěi wǒ liúxià le měihǎo de huíyì .\n这次 云南 旅行 给 我 留下 了 美好 的 回忆 。",
            "Jīntiān zǎoshang lǎoshī gěi wǒmen jiǎng le xīn yǔfǎ .\n今天 早上 老师 给 我们 讲 了 新 语法 。",
            "Zhè gè gōngyuán de xiàtiān yèwǎn tèbié liángkuai .\n这 个 公园 的 夏天 夜晚 特别 凉快 。"
        ),
        audioToSpeak = "这次云南旅行给我留下了美好的回忆。"
    ),

    Exercise(
        id = "u83_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美景",
        targetPinyin = "měijǐng",
        targetTranslation = "pemandangan indah",
        correctAnswer = "pemandangan indah",
        audioToSpeak = "美景",
        pictureOptions = listOf(
            PictureOption("u83_s4_p2_opt7_1", "pemandangan indah", "", R.drawable.art_nature_flower, true),
            PictureOption("u83_s4_p2_opt7_2", "peduli", "", R.drawable.art_rel_care, false),
            PictureOption("u83_s4_p2_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u83_s4_p2_opt7_4", "wajah", "", R.drawable.art_body_face, false)
        )
    ),

    Exercise(
        id = "u83_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemandangan indah",
        sentenceWithBlank = "美景 (________)",
        targetHanzi = "美景",
        targetPinyin = "měijǐng",
        correctAnswer = "meijing",
        keyboardKeys = listOf("m", "e", "i", "j", "n", "g", "a", "o", "u", "b", "c", "h"),
        audioToSpeak = "美景"
    ),

    Exercise(
        id = "u83_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berdiri di atas jembatan menikmati pemandangan indah saat matahari terbenam.",
        targetHanzi = "我们 站 在 桥 上 欣赏 夕阳 美景 。",
        targetPinyin = "Wǒmen zhàn zài qiáo shàng xīnshǎng xīyáng měijǐng .",
        wordChips = listOf("我们:Wǒmen", "站:zhàn", "在:zài", "桥:qiáo", "上:shàng", "欣赏:xīnshǎng", "夕阳:xīyáng", "美景:měijǐng", "。:."),
        correctAnswer = "我们,站,在,桥,上,欣赏,夕阳,美景,。",
        audioToSpeak = "我们站在桥上欣赏夕阳美景。"
    ),

    Exercise(
        id = "u83_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u83_s4_p2_m10_1", "旅行", "lǚxíng", "perjalanan wisata"),
            MatchPairItem("u83_s4_p2_m10_2", "美景", "měijǐng", "panorama indah"),
            MatchPairItem("u83_s4_p2_m10_3", "欣赏", "xīnshǎng", "menikmati"),
            MatchPairItem("u83_s4_p2_m10_4", "疲劳", "píláo", "kelelahan")
        )
    )
)
