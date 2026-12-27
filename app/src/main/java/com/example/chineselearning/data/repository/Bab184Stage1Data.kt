package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage1Part1Exercises = listOf(
    Exercise(
        id = "u184_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大多",
        targetPinyin = "dàduō",
        targetTranslation = "sebagian besar",
        correctAnswer = "sebagian besar",
        audioToSpeak = "大多",
        pictureOptions = listOf(
            PictureOption("u184_s1_p1_opt1_1", "sebagian besar", "", R.drawable.art_edu_school, true),
            PictureOption("u184_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u184_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大批",
        targetPinyin = "dàpī",
        targetTranslation = "sejumlah besar",
        correctAnswer = "sejumlah besar",
        audioToSpeak = "大批",
        pictureOptions = listOf(
            PictureOption("u184_s1_p1_opt2_1", "sejumlah besar", "", R.drawable.art_etq_gift, true),
            PictureOption("u184_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u184_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u184_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u184_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s1_p1_m3_1", "大多", "dàduō", "sebagian besar"),
            MatchPairItem("u184_s1_p1_m3_2", "大批", "dàpī", "sejumlah besar"),
            MatchPairItem("u184_s1_p1_m3_3", "单元", "dānyuán", "unit / bab pelajaran"),
            MatchPairItem("u184_s1_p1_m3_4", "点赞", "diǎnzàn", "memberi jempol / suka")
        )
    ),

    Exercise(
        id = "u184_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagian besar",
        sentenceWithBlank = "大多 (________)",
        targetHanzi = "大多",
        targetPinyin = "dàduō",
        correctAnswer = "daduo",
        keyboardKeys = listOf("d", "a", "u", "o", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "大多"
    ),

    Exercise(
        id = "u184_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejumlah besar",
        sentenceWithBlank = "大批 (________)",
        targetHanzi = "大批",
        targetPinyin = "dàpī",
        correctAnswer = "dapi",
        keyboardKeys = listOf("d", "a", "p", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大批"
    ),

    Exercise(
        id = "u184_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 来 公园 锻炼 的 人 大多 是 附近 居民 。",
        targetPinyin = "Zhōumò lái gōngyuán duànliàn de rén dàduō shì fùjìn jūmín .",
        targetTranslation = "Orang yang berolahraga di taman saat akhir pekan sebagian besar warga sekitar.",
        correctAnswer = "Orang yang berolahraga di taman saat akhir pekan sebagian besar warga sekitar.",
        audioToSpeak = "周末来公园锻炼的人大多是附近居民。",
        options = listOf(
            "Orang yang berolahraga di taman saat akhir pekan sebagian besar warga sekitar.",
            "Pameran kuliner itu menarik sejumlah besar wisatawan muda.",
            "Hari ini kita mulai mempelajari unit pelajaran kelima.",
            "Video memasak itu mendapat ribuan tanda suka dari warganet."
        )
    ),

    Exercise(
        id = "u184_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 科技园 吸引 了 大批 优秀 的 创业 人才 。",
        targetPinyin = "Zhè zuò kējìyuán xīyǐn le dàpī yōuxiù de chuàngyè réncái .",
        targetTranslation = "Taman teknologi ini menarik sejumlah besar talenta wirausaha unggul.",
        correctAnswer = "Taman teknologi ini menarik sejumlah besar talenta wirausaha unggul.",
        illustrationRes = 0,
        audioToSpeak = "这座科技园吸引了大批优秀的创业人才。",
        options = listOf(
            "Taman teknologi ini menarik sejumlah besar talenta wirausaha unggul.",
            "Sebagian besar siswa sudah mengumpulkan tugas tepat waktu.",
            "Kami tinggal di unit apartemen lantai delapan.",
            "Semua orang memberi jempol atas tindakan jujur sopir itu."
        )
    ),

    Exercise(
        id = "u184_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para pembaca ini sebagian besar sangat tertarik pada kisah sejarah.",
        targetHanzi = "这些 读者 大多 对 历史 故事 很 感 兴趣 。",
        targetPinyin = "Zhèxiē dúzhě dàduō duì lìshǐ gùshi hěn gǎn xìngqù .",
        wordChips = listOf("这些:Zhèxiē", "读者:dúzhě", "大多:dàduō", "对:duì", "历史:lìshǐ", "故事:gùshi", "很:hěn", "感:gǎn", "兴趣:xìngqù", "。:."),
        correctAnswer = "这些,读者,大多,对,历史,故事,很,感,兴趣,。",
        illustrationRes = 0,
        audioToSpeak = "这些读者大多对历史故事很感兴趣。"
    ),

    Exercise(
        id = "u184_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selama hari raya, mal menyiapkan sejumlah besar barang diskon.",
        targetHanzi = "节日 期间 ， 商场 准备 了 大批 优惠 商品 。",
        targetPinyin = "Jiérì qījiān , shāngchǎng zhǔnbèi le dàpī yōuhuì shāngpǐn .",
        wordChips = listOf("节日:Jiérì", "期间:qījiān", "，:,", "商场:shāngchǎng", "准备:zhǔnbèi", "了:le", "大批:dàpī", "优惠:yōuhuì", "商品:shāngpǐn", "。:."),
        correctAnswer = "节日,期间,，,商场,准备,了,大批,优惠,商品,。",
        audioToSpeak = "节日期间，商场准备了大批优惠商品。"
    ),

    Exercise(
        id = "u184_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman di kelas kami sebagian besar suka mendengarkan musik.",
        targetHanzi = "我们 班 的 同学 大多 喜欢 听 音乐 。",
        targetPinyin = "Wǒmen bān de tóngxué dàduō xǐhuan tīng yīnyuè .",
        wordChips = listOf("我们:Wǒmen", "班:bān", "的:de", "同学:tóngxué", "大多:dàduō", "喜欢:xǐhuan", "听:tīng", "音乐:yīnyuè", "。:."),
        correctAnswer = "我们,班,的,同学,大多,喜欢,听,音乐,。",
        audioToSpeak = "我们班的同学大多喜欢听音乐。"
    )
)

val bab184Stage1Part2Exercises = listOf(
    Exercise(
        id = "u184_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单元",
        targetPinyin = "dānyuán",
        targetTranslation = "unit / bab pelajaran",
        correctAnswer = "unit / bab pelajaran",
        audioToSpeak = "单元",
        pictureOptions = listOf(
            PictureOption("u184_s1_p2_opt1_1", "unit / bab pelajaran", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u184_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u184_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u184_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "点赞",
        targetPinyin = "diǎnzàn",
        targetTranslation = "memberi jempol / suka",
        correctAnswer = "memberi jempol / suka",
        audioToSpeak = "点赞",
        pictureOptions = listOf(
            PictureOption("u184_s1_p2_opt2_1", "memberi jempol / suka", "", R.drawable.art_eval_trophy, true),
            PictureOption("u184_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u184_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u184_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u184_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s1_p2_m3_1", "大多", "dàduō", "sebagian besar"),
            MatchPairItem("u184_s1_p2_m3_2", "大批", "dàpī", "sejumlah besar"),
            MatchPairItem("u184_s1_p2_m3_3", "单元", "dānyuán", "unit / bab pelajaran"),
            MatchPairItem("u184_s1_p2_m3_4", "点赞", "diǎnzàn", "memberi jempol / suka")
        )
    ),

    Exercise(
        id = "u184_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit / bab pelajaran",
        sentenceWithBlank = "单元 (________)",
        targetHanzi = "单元",
        targetPinyin = "dānyuán",
        correctAnswer = "danyuan",
        keyboardKeys = listOf("d", "a", "n", "y", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "单元"
    ),

    Exercise(
        id = "u184_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi jempol / suka",
        sentenceWithBlank = "点赞 (________)",
        targetHanzi = "点赞",
        targetPinyin = "diǎnzàn",
        correctAnswer = "dianzan",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "点赞"
    ),

    Exercise(
        id = "u184_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 教材 一共 分为 十 个 学习 单元 。",
        targetPinyin = "Zhè běn jiàocái yígòng fēnwéi shí ge xuéxí dānyuán .",
        targetTranslation = "Buku pelajaran ini seluruhnya dibagi menjadi sepuluh unit belajar.",
        correctAnswer = "Buku pelajaran ini seluruhnya dibagi menjadi sepuluh unit belajar.",
        audioToSpeak = "这本教材一共分为十个学习单元。",
        options = listOf(
            "Buku pelajaran ini seluruhnya dibagi menjadi sepuluh unit belajar.",
            "Banyak orang memberi jempol untuk foto pemandangan yang kamu unggah.",
            "Sebagian besar peserta datang tepat waktu.",
            "Sejumlah besar buku baru sudah tiba di perpustakaan."
        )
    ),

    Exercise(
        id = "u184_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 纷纷 为 这 位 热心 助人 的 小伙子 点赞 。",
        targetPinyin = "Dàjiā fēnfēn wèi zhè wèi rèxīn zhùrén de xiǎohuǒzi diǎnzàn .",
        targetTranslation = "Semua orang ramai-ramai memberi jempol untuk pemuda yang suka menolong ini.",
        correctAnswer = "Semua orang ramai-ramai memberi jempol untuk pemuda yang suka menolong ini.",
        illustrationRes = 0,
        audioToSpeak = "大家纷纷为这位热心助人的小伙子点赞。",
        options = listOf(
            "Semua orang ramai-ramai memberi jempol untuk pemuda yang suka menolong ini.",
            "Besok ada kuis kecil untuk menguji unit ketiga.",
            "Sebagian besar toko di sini buka sampai pukul sepuluh malam.",
            "Sejumlah besar sukarelawan membantu membersihkan pantai."
        )
    ),

    Exercise(
        id = "u184_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tinggal di Gedung 3 Unit 2.",
        targetHanzi = "我 住 在 三 号 楼 二 单元 。",
        targetPinyin = "Wǒ zhù zài sān hào lóu èr dānyuán .",
        wordChips = listOf("我:Wǒ", "住:zhù", "在:zài", "三:sān", "号:hào", "楼:lóu", "二:èr", "单元:dānyuán", "。:."),
        correctAnswer = "我,住,在,三,号,楼,二,单元,。",
        illustrationRes = 0,
        audioToSpeak = "我住在三号楼二单元。"
    ),

    Exercise(
        id = "u184_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau merasa videonya bermanfaat, silakan beri jempol dan simpan.",
        targetHanzi = "如果 觉得 视频 有用 ， 欢迎 大家 点赞 收藏 。",
        targetPinyin = "Rúguǒ juéde shìpín yǒuyòng , huānyíng dàjiā diǎnzàn shōucáng .",
        wordChips = listOf("如果:Rúguǒ", "觉得:juéde", "视频:shìpín", "有用:yǒuyòng", "，:,", "欢迎:huānyíng", "大家:dàjiā", "点赞:diǎnzàn", "收藏:shōucáng", "。:."),
        correctAnswer = "如果,觉得,视频,有用,，,欢迎,大家,点赞,收藏,。",
        audioToSpeak = "如果觉得视频有用，欢迎大家点赞收藏。"
    ),

    Exercise(
        id = "u184_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap selesai belajar satu unit, saya selalu segera mengulanginya.",
        targetHanzi = "每 学 完 一 个 单元 ， 我 都 会 及时 复习 。",
        targetPinyin = "Měi xué wán yí ge dānyuán , wǒ dōu huì jíshí fùxí .",
        wordChips = listOf("每:Měi", "学:xué", "完:wán", "一:yí", "个:ge", "单元:dānyuán", "，:,", "我:wǒ", "都:dōu", "会:huì", "及时:jíshí", "复习:fùxí", "。:."),
        correctAnswer = "每,学,完,一,个,单元,，,我,都,会,及时,复习,。",
        audioToSpeak = "每学完一个单元，我都会及时复习。"
    )
)
