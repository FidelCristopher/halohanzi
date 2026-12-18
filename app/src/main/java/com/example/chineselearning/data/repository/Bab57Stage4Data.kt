package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage4Part1Exercises = listOf(
    Exercise(
        id = "u57_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目前",
        targetPinyin = "mùqián",
        targetTranslation = "saat ini",
        correctAnswer = "saat ini",
        audioToSpeak = "目前",
        pictureOptions = listOf(
            PictureOption("u57_s4_p1_opt1_1", "saat ini", "", R.drawable.art_calendar_clock, true),
            PictureOption("u57_s4_p1_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u57_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u57_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u57_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ini perkembangan proyek berjalan dengan sangat lancar.",
        targetHanzi = "目前 这个 项目 进展 得 非常 顺利",
        targetPinyin = "Mùqián zhège xiàngmù jìnzhǎn de fēicháng shùnlì",
        wordChips = listOf("目前:Mùqián", "这个:zhège", "项目:xiàngmù", "进展:jìnzhǎn", "得:de", "非常:fēicháng", "顺利:shùnlì"),
        correctAnswer = "目前,这个,项目,进展,得,非常,顺利",
        audioToSpeak = "目前这个项目进展得非常顺利。"
    ),

    Exercise(
        id = "u57_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s4_p1_m3_1", "目前", "mùqián", "saat ini"),
            MatchPairItem("u57_s4_p1_m3_2", "敲", "qiāo", "mengetuk"),
            MatchPairItem("u57_s4_p1_m3_3", "顺利", "shùnlì", "lancar sukses"),
            MatchPairItem("u57_s4_p1_m3_4", "轻轻", "qīngqīng", "dengan pelan")
        )
    ),

    Exercise(
        id = "u57_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saat ini / sekarang",
        sentenceWithBlank = "目前 (________)",
        targetHanzi = "目前",
        targetPinyin = "mùqián",
        correctAnswer = "muqian",
        keyboardKeys = listOf("m", "u", "q", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "目前"
    ),

    Exercise(
        id = "u57_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum masuk kantor sebaiknya mengetuk pintu terlebih dahulu.",
        targetHanzi = "进 办公室 前 最好 先 敲 门",
        targetPinyin = "Jìn bàngōngshì qián zuìhǎo xiān qiāo mén",
        wordChips = listOf("进:Jìn", "办公室:bàngōngshì", "前:qián", "最好:zuìhǎo", "先:xiān", "敲:qiāo", "门:mén"),
        correctAnswer = "进,办公室,前,最好,先,敲,门",
        illustrationRes = 0,
        audioToSpeak = "进办公室前最好先敲门。"
    ),

    Exercise(
        id = "u57_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 有 人 正在 轻轻 敲 门",
        targetPinyin = "Wàimiàn yǒu rén zhèngzài qīngqīng qiāo mén",
        targetTranslation = "Di luar ada seseorang yang sedang mengetuk pintu dengan pelan.",
        correctAnswer = "Wàimiàn yǒu rén zhèngzài qīngqīng qiāo mén\n外面 有 人 正在 轻轻 敲 门",
        options = listOf(
            "Wàimiàn yǒu rén zhèngzài qīngqīng qiāo mén\n外面 有 人 正在 轻轻 敲 门",
            "Gōngyuán lǐ háizi zhèngzài kāixīn fàng fēngzheng\n公园 里 孩子 正在 开心 放 风筝",
            "Jiàoshì lǐ xuésheng zhèngzài rènzhēn zuò bǐjì\n教室 里 学生 正在 认真 做 笔记"
        ),
        audioToSpeak = "外面有人正在轻轻敲门。"
    ),

    Exercise(
        id = "u57_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敲",
        targetPinyin = "qiāo",
        targetTranslation = "mengetuk",
        correctAnswer = "mengetuk",
        audioToSpeak = "敲",
        pictureOptions = listOf(
            PictureOption("u57_s4_p1_opt7_1", "mengetuk", "", R.drawable.art_fam_home, true),
            PictureOption("u57_s4_p1_opt7_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u57_s4_p1_opt7_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u57_s4_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u57_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengetuk",
        sentenceWithBlank = "敲 (________)",
        targetHanzi = "敲",
        targetPinyin = "qiāo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "敲"
    ),

    Exercise(
        id = "u57_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ini dia bekerja di sebuah perusahaan teknologi di Beijing.",
        targetHanzi = "她 目前 在 北京 一家 公司 工作",
        targetPinyin = "Tā mùqián zài Běijīng yìjiā gōngsī gōngzuò",
        wordChips = listOf("她:Tā", "目前:mùqián", "在:zài", "北京:Běijīng", "一家:yìjiā", "公司:gōngsī", "工作:gōngzuò"),
        correctAnswer = "她,目前,在,北京,一家,公司,工作",
        audioToSpeak = "她目前在北京一家公司工作。"
    ),

    Exercise(
        id = "u57_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s4_p1_m10_1", "目前", "mùqián", "saat ini"),
            MatchPairItem("u57_s4_p1_m10_2", "敲", "qiāo", "mengetuk"),
            MatchPairItem("u57_s4_p1_m10_3", "进展", "jìnzhǎn", "perkembangan"),
            MatchPairItem("u57_s4_p1_m10_4", "办公室", "bàngōngshì", "ruang kantor")
        )
    )
)

val bab57Stage4Part2Exercises = listOf(
    Exercise(
        id = "u57_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扔",
        targetPinyin = "rēng",
        targetTranslation = "membuang",
        correctAnswer = "membuang",
        audioToSpeak = "扔",
        pictureOptions = listOf(
            PictureOption("u57_s4_p2_opt1_1", "membuang", "", R.drawable.art_pos_out, true),
            PictureOption("u57_s4_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u57_s4_p2_opt1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u57_s4_p2_opt1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u57_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan membuang sampah sembarangan di tempat umum.",
        targetHanzi = "不要 在 公共 场所 乱 扔 垃圾",
        targetPinyin = "Búyào zài gōnggòng chǎngsuǒ luàn rēng lājī",
        wordChips = listOf("不要:Búyào", "在:zài", "公共:gōnggòng", "场所:chǎngsuǒ", "乱:luàn", "扔:rēng", "垃圾:lājī"),
        correctAnswer = "不要,在,公共,场所,乱,扔,垃圾",
        audioToSpeak = "不要在公共场所乱扔垃圾。"
    ),

    Exercise(
        id = "u57_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s4_p2_m3_1", "扔", "rēng", "melempar / membuang"),
            MatchPairItem("u57_s4_p2_m3_2", "熟悉", "shúxi", "akrab / mengenal baik"),
            MatchPairItem("u57_s4_p2_m3_3", "垃圾", "lājī", "sampah"),
            MatchPairItem("u57_s4_p2_m3_4", "环境", "huánjìng", "lingkungan")
        )
    ),

    Exercise(
        id = "u57_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melempar / membuang",
        sentenceWithBlank = "扔 (________)",
        targetHanzi = "扔",
        targetPinyin = "rēng",
        correctAnswer = "reng",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "扔"
    ),

    Exercise(
        id = "u57_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah sangat mengenal lingkungan sekitar kampus ini.",
        targetHanzi = "她 对 学校 周围 的 环境 很 熟悉",
        targetPinyin = "Tā duì xuéxiào zhōuwéi de huánjìng hěn shúxi",
        wordChips = listOf("她:Tā", "对:duì", "学校:xuéxiào", "周围:zhōuwéi", "的:de", "环境:huánjìng", "很:hěn", "熟悉:shúxi"),
        correctAnswer = "她,对,学校,周围,的,环境,很,熟悉",
        illustrationRes = 0,
        audioToSpeak = "她对学校周围的环境很熟悉。"
    ),

    Exercise(
        id = "u57_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 歌 的 旋律 听起来 非常 熟悉",
        targetPinyin = "Zhèshǒu gē de xuánlǜ tīngqǐlái fēicháng shúxi",
        targetTranslation = "Suara lagu ini terdengar sangat akrab di telinga saya.",
        correctAnswer = "Zhèshǒu gē de xuánlǜ tīngqǐlái fēicháng shúxi\n这首 歌 的 旋律 听起来 非常 熟悉",
        options = listOf(
            "Zhèshǒu gē de xuánlǜ tīngqǐlái fēicháng shúxi\n这首 歌 的 旋律 听起来 非常 熟悉",
            "Zhèbù diànyǐng de huàmiàn kànqǐlái shífēn jīngcǎi\n这部 电影 的 画面 看起来 十分 精彩",
            "Zhèpán cài de wèidào chángqǐlái géwài xiānměi\n这盘 菜 的 味道 尝起来 格外 鲜美"
        ),
        audioToSpeak = "这首歌的旋律听起来非常熟悉。"
    ),

    Exercise(
        id = "u57_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟悉",
        targetPinyin = "shúxi",
        targetTranslation = "mengenal baik",
        correctAnswer = "mengenal baik",
        audioToSpeak = "熟悉",
        pictureOptions = listOf(
            PictureOption("u57_s4_p2_opt7_1", "mengenal baik", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u57_s4_p2_opt7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u57_s4_p2_opt7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u57_s4_p2_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u57_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal dengan baik",
        sentenceWithBlank = "熟悉 (________)",
        targetHanzi = "熟悉",
        targetPinyin = "shúxi",
        correctAnswer = "shuxi",
        keyboardKeys = listOf("s", "h", "u", "x", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "熟悉"
    ),

    Exercise(
        id = "u57_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong buang botol kosong ini ke dalam tempat sampah.",
        targetHanzi = "请 把 空 瓶子 扔 进 垃圾桶",
        targetPinyin = "Qǐng bǎ kōng píngzi rēng jìn lājītǒng",
        wordChips = listOf("请:Qǐng", "把:bǎ", "空:kōng", "瓶子:píngzi", "扔:rēng", "进:jìn", "垃圾桶:lājītǒng"),
        correctAnswer = "请,把,空,瓶子,扔,进,垃圾桶",
        audioToSpeak = "请把空瓶子扔进垃圾桶。"
    ),

    Exercise(
        id = "u57_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s4_p2_m10_1", "目前", "mùqián", "saat ini"),
            MatchPairItem("u57_s4_p2_m10_2", "敲", "qiāo", "mengetuk"),
            MatchPairItem("u57_s4_p2_m10_3", "扔", "rēng", "membuang"),
            MatchPairItem("u57_s4_p2_m10_4", "熟悉", "shúxi", "akrab dikenal")
        )
    )
)
