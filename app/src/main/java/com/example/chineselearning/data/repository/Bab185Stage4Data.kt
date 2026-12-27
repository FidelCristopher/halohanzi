package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage4Part1Exercises = listOf(
    Exercise(
        id = "u185_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "通行",
        targetPinyin = "tōngxíng",
        targetTranslation = "melintas / berlaku umum",
        correctAnswer = "melintas / berlaku umum",
        audioToSpeak = "通行",
        pictureOptions = listOf(
            PictureOption("u185_s4_p1_opt1_1", "melintas / berlaku umum", "", R.drawable.art_pos_front, true),
            PictureOption("u185_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u185_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u185_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唯一",
        targetPinyin = "wéiyī",
        targetTranslation = "satu-satunya",
        correctAnswer = "satu-satunya",
        audioToSpeak = "唯一",
        pictureOptions = listOf(
            PictureOption("u185_s4_p1_opt2_1", "satu-satunya", "", R.drawable.art_person_single, true),
            PictureOption("u185_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u185_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u185_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s4_p1_m3_1", "通行", "tōngxíng", "melintas / berlaku umum"),
            MatchPairItem("u185_s4_p1_m3_2", "唯一", "wéiyī", "satu-satunya"),
            MatchPairItem("u185_s4_p1_m3_3", "五颜六色", "wǔyánliùsè", "beraneka warna"),
            MatchPairItem("u185_s4_p1_m3_4", "新人", "xīnrén", "pendatang / pengantin baru")
        )
    ),

    Exercise(
        id = "u185_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melintas / berlaku umum",
        sentenceWithBlank = "通行 (________)",
        targetHanzi = "通行",
        targetPinyin = "tōngxíng",
        correctAnswer = "tongxing",
        keyboardKeys = listOf("t", "o", "n", "g", "x", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "通行"
    ),

    Exercise(
        id = "u185_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu-satunya",
        sentenceWithBlank = "唯一 (________)",
        targetHanzi = "唯一",
        targetPinyin = "wéiyī",
        correctAnswer = "weiyi",
        keyboardKeys = listOf("w", "e", "i", "y", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "唯一"
    ),

    Exercise(
        id = "u185_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前方 道路 正在 施工 ， 车辆 请 绕道 通行 。",
        targetPinyin = "Qiánfāng dàolù zhèngzài shīgōng , chēliàng qǐng ràodào tōngxíng .",
        targetTranslation = "Jalan di depan sedang diperbaiki, kendaraan harap memutar untuk melintas.",
        correctAnswer = "Jalan di depan sedang diperbaiki, kendaraan harap memutar untuk melintas.",
        audioToSpeak = "前方道路正在施工，车辆请绕道通行。",
        options = listOf(
            "Jalan di depan sedang diperbaiki, kendaraan harap memutar untuk melintas.",
            "Ini adalah satu-satunya jalan menuju puncak bukit itu.",
            "Di taman mekar bunga-bunga yang beraneka warna.",
            "Semua rekan menyambut hangat pendatang baru di tim."
        )
    ),

    Exercise(
        id = "u185_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "成功 没有 捷径 ， 坚持 是 唯一 的 秘诀 。",
        targetPinyin = "Chénggōng méiyǒu jiéjìng , jiānchí shì wéiyī de mìjué .",
        targetTranslation = "Kesuksesan tidak punya jalan pintas, ketekunan adalah satu-satunya rahasia.",
        correctAnswer = "Kesuksesan tidak punya jalan pintas, ketekunan adalah satu-satunya rahasia.",
        illustrationRes = 0,
        audioToSpeak = "成功没有捷径，坚持是唯一的秘诀。",
        options = listOf(
            "Kesuksesan tidak punya jalan pintas, ketekunan adalah satu-satunya rahasia.",
            "Jembatan ini sudah dibuka kembali untuk dilintasi kendaraan.",
            "Lampu lampion beraneka warna menerangi malam festival.",
            "Selamat kepada pasangan pengantin baru yang berbahagia!"
        )
    ),

    Exercise(
        id = "u185_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kartu transportasi ini berlaku di semua bus dan kereta bawah tanah se-kota.",
        targetHanzi = "这 张 交通卡 在 全市 公交 和 地铁 都 可以 通行 。",
        targetPinyin = "Zhè zhāng jiāotōngkǎ zài quánshì gōngjiāo hé dìtiě dōu kěyǐ tōngxíng .",
        wordChips = listOf("这:Zhè", "张:zhāng", "交通卡:jiāotōngkǎ", "在:zài", "全市:quánshì", "公交:gōngjiāo", "和:hé", "地铁:dìtiě", "都:dōu", "可以:kěyǐ", "通行:tōngxíng", "。:."),
        correctAnswer = "这,张,交通卡,在,全市,公交,和,地铁,都,可以,通行,。",
        illustrationRes = 0,
        audioToSpeak = "这张交通卡在全市公交和地铁都可以通行。"
    ),

    Exercise(
        id = "u185_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah satu-satunya siswa di kelas kami yang bisa bicara empat bahasa.",
        targetHanzi = "她 是 我们 班 唯一 会 说 四 种 语言 的 学生 。",
        targetPinyin = "Tā shì wǒmen bān wéiyī huì shuō sì zhǒng yǔyán de xuésheng .",
        wordChips = listOf("她:Tā", "是:shì", "我们:wǒmen", "班:bān", "唯一:wéiyī", "会:huì", "说:shuō", "四:sì", "种:zhǒng", "语言:yǔyán", "的:de", "学生:xuésheng", "。:."),
        correctAnswer = "她,是,我们,班,唯一,会,说,四,种,语言,的,学生,。",
        audioToSpeak = "她是我们班唯一会说四种语言的学生。"
    ),

    Exercise(
        id = "u185_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara ini adalah satu-satunya pilihan yang bisa dijalankan saat ini.",
        targetHanzi = "这个 办法 是 目前 唯一 可行 的 选择 。",
        targetPinyin = "Zhège bànfǎ shì mùqián wéiyī kěxíng de xuǎnzé .",
        wordChips = listOf("这个:Zhège", "办法:bànfǎ", "是:shì", "目前:mùqián", "唯一:wéiyī", "可行:kěxíng", "的:de", "选择:xuǎnzé", "。:."),
        correctAnswer = "这个,办法,是,目前,唯一,可行,的,选择,。",
        audioToSpeak = "这个办法是目前唯一可行的选择。"
    )
)

val bab185Stage4Part2Exercises = listOf(
    Exercise(
        id = "u185_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "五颜六色",
        targetPinyin = "wǔyánliùsè",
        targetTranslation = "beraneka warna",
        correctAnswer = "beraneka warna",
        audioToSpeak = "五颜六色",
        pictureOptions = listOf(
            PictureOption("u185_s4_p2_opt1_1", "beraneka warna", "", R.drawable.art_nature_flower, true),
            PictureOption("u185_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u185_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u185_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u185_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新人",
        targetPinyin = "xīnrén",
        targetTranslation = "pendatang / pengantin baru",
        correctAnswer = "pendatang / pengantin baru",
        audioToSpeak = "新人",
        pictureOptions = listOf(
            PictureOption("u185_s4_p2_opt2_1", "pendatang / pengantin baru", "", R.drawable.art_rel_wedding, true),
            PictureOption("u185_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u185_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s4_p2_m3_1", "通行", "tōngxíng", "melintas / berlaku umum"),
            MatchPairItem("u185_s4_p2_m3_2", "唯一", "wéiyī", "satu-satunya"),
            MatchPairItem("u185_s4_p2_m3_3", "五颜六色", "wǔyánliùsè", "beraneka warna"),
            MatchPairItem("u185_s4_p2_m3_4", "新人", "xīnrén", "pendatang / pengantin baru")
        )
    ),

    Exercise(
        id = "u185_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beraneka warna",
        sentenceWithBlank = "五颜六色 (________)",
        targetHanzi = "五颜六色",
        targetPinyin = "wǔyánliùsè",
        correctAnswer = "wuyanliuse",
        keyboardKeys = listOf("w", "u", "y", "a", "n", "l", "i", "s", "e", "o", "g", "h"),
        audioToSpeak = "五颜六色"
    ),

    Exercise(
        id = "u185_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendatang / pengantin baru",
        sentenceWithBlank = "新人 (________)",
        targetHanzi = "新人",
        targetPinyin = "xīnrén",
        correctAnswer = "xinren",
        keyboardKeys = listOf("x", "i", "n", "r", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "新人"
    ),

    Exercise(
        id = "u185_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 的 植物园 里 开 满 了 五颜六色 的 鲜花 。",
        targetPinyin = "Chūntiān de zhíwùyuán lǐ kāi mǎn le wǔyánliùsè de xiānhuā .",
        targetTranslation = "Di kebun raya musim semi bermekaran bunga segar yang beraneka warna.",
        correctAnswer = "Di kebun raya musim semi bermekaran bunga segar yang beraneka warna.",
        audioToSpeak = "春天的植物园里开满了五颜六色的鲜花。",
        options = listOf(
            "Di kebun raya musim semi bermekaran bunga segar yang beraneka warna.",
            "Sebagai pendatang baru di kantor, ia sangat rajin belajar.",
            "Pejalan kaki dipersilakan melintas lewat jembatan penyeberangan.",
            "Kamu adalah satu-satunya orang yang tahu rencana kejutan ini."
        )
    ),

    Exercise(
        id = "u185_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "作为 职场 新人 ， 虚心 请教 能 让 你 成长 得 更 快 。",
        targetPinyin = "Zuòwéi zhíchǎng xīnrén , xūxīn qǐngjiào néng ràng nǐ chéngzhǎng de gèng kuài .",
        targetTranslation = "Sebagai pendatang baru di dunia kerja, rendah hati bertanya membuatmu tumbuh lebih cepat.",
        correctAnswer = "Sebagai pendatang baru di dunia kerja, rendah hati bertanya membuatmu tumbuh lebih cepat.",
        illustrationRes = 0,
        audioToSpeak = "作为职场新人，虚心请教能让你成长得更快。",
        options = listOf(
            "Sebagai pendatang baru di dunia kerja, rendah hati bertanya membuatmu tumbuh lebih cepat.",
            "Balon beraneka warna menghiasi panggung acara anak-anak.",
            "Jalan tol baru ini memperlancar arus lalu lintas.",
            "Ini satu-satunya tiket tersisa untuk konser malam ini."
        )
    ),

    Exercise(
        id = "u185_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah hujan di langit muncul pelangi yang beraneka warna.",
        targetHanzi = "雨后 天空 出现 了 五颜六色 的 彩虹 。",
        targetPinyin = "Yǔhòu tiānkōng chūxiàn le wǔyánliùsè de cǎihóng .",
        wordChips = listOf("雨后:Yǔhòu", "天空:tiānkōng", "出现:chūxiàn", "了:le", "五颜六色:wǔyánliùsè", "的:de", "彩虹:cǎihóng", "。:."),
        correctAnswer = "雨后,天空,出现,了,五颜六色,的,彩虹,。",
        illustrationRes = 0,
        audioToSpeak = "雨后天空出现了五颜六色的彩虹。"
    ),

    Exercise(
        id = "u185_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pesta pernikahan, semua mengangkat gelas mendoakan pasangan pengantin baru bahagia selamanya.",
        targetHanzi = "婚礼 上 ， 大家 举杯 祝福 这 对 新人 百年好合 。",
        targetPinyin = "Hūnlǐ shàng , dàjiā jǔbēi zhùfú zhè duì xīnrén bǎiniánhǎohé .",
        wordChips = listOf("婚礼:Hūnlǐ", "上:shàng", "，:,", "大家:dàjiā", "举杯:jǔbēi", "祝福:zhùfú", "这:zhè", "对:duì", "新人:xīnrén", "百年好合:bǎiniánhǎohé", "。:."),
        correctAnswer = "婚礼,上,，,大家,举杯,祝福,这,对,新人,百年好合,。",
        audioToSpeak = "婚礼上，大家举杯祝福这对新人百年好合。"
    ),

    Exercise(
        id = "u185_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Departemen kami minggu depan akan kedatangan dua orang pegawai baru.",
        targetHanzi = "我们 部门 下周 会 来 两 位 新人 。",
        targetPinyin = "Wǒmen bùmén xiàzhōu huì lái liǎng wèi xīnrén .",
        wordChips = listOf("我们:Wǒmen", "部门:bùmén", "下周:xiàzhōu", "会:huì", "来:lái", "两:liǎng", "位:wèi", "新人:xīnrén", "。:."),
        correctAnswer = "我们,部门,下周,会,来,两,位,新人,。",
        audioToSpeak = "我们部门下周会来两位新人。"
    )
)
