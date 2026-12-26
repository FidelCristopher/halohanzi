package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 127 (New HSK 5) — Stage 4: 跳远, 弯, 摇, 移
val bab127Stage4Part1Exercises = listOf(
    Exercise(
        id = "u127_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳远",
        targetPinyin = "tiàoyuǎn",
        targetTranslation = "lompat jauh",
        correctAnswer = "lompat jauh",
        audioToSpeak = "跳远",
        pictureOptions = listOf(
            PictureOption("u127_s4_p1_q1_o_1", "lompat jauh", "", R.drawable.art_sport_running, true),
            PictureOption("u127_s4_p1_q1_o_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u127_s4_p1_q1_o_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u127_s4_p1_q1_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u127_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弯",
        targetPinyin = "wān",
        targetTranslation = "membungkuk / tikungan",
        correctAnswer = "membungkuk / tikungan",
        audioToSpeak = "弯",
        pictureOptions = listOf(
            PictureOption("u127_s4_p1_q2_o_1", "membungkuk / tikungan", "", R.drawable.art_etq_bow, true),
            PictureOption("u127_s4_p1_q2_o_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u127_s4_p1_q2_o_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u127_s4_p1_q2_o_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u127_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s4_p1_q3_1", "跳远", "tiàoyuǎn", "lompat jauh"),
            MatchPairItem("u127_s4_p1_q3_2", "弯", "wān", "membungkuk / tikungan"),
            MatchPairItem("u127_s4_p1_q3_3", "沙坑", "shākēng", "bak pasir"),
            MatchPairItem("u127_s4_p1_q3_4", "弯腰", "wānyāo", "membungkukkan pinggang")
        )
    ),

    Exercise(
        id = "u127_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lompat jauh",
        sentenceWithBlank = "跳远 (________)",
        targetHanzi = "跳远",
        targetPinyin = "tiàoyuǎn",
        correctAnswer = "tiaoyuan",
        keyboardKeys = listOf("t", "i", "a", "o", "y", "u", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "跳远"
    ),

    Exercise(
        id = "u127_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membungkuk / tikungan",
        sentenceWithBlank = "弯 (________)",
        targetHanzi = "弯",
        targetPinyin = "wān",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "弯"
    ),

    Exercise(
        id = "u127_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "体育课 上 老师 示范 了 助跑 起跳 的 跳远 技巧",
        targetPinyin = "Tǐyùkè shang lǎoshī shìfàn le zhùpǎo qǐtiào de tiàoyuǎn jìqiǎo",
        targetTranslation = "Di kelas olahraga, guru mencontohkan teknik awalan lari dan tolakan lompat jauh.",
        options = listOf(
            "Di kelas olahraga, guru mencontohkan teknik awalan lari dan tolakan lompat jauh.",
            "Di kelas musik, guru mengajarkan cara membaca partitur lagu rakyat.",
            "Di kelas seni, guru membimbing siswa mencampur warna cat air yang serasi.",
            "Di kelas bahasa, guru melatih siswa membedakan nada kedua dan nada ketiga."
        ),
        correctAnswer = "Di kelas olahraga, guru mencontohkan teknik awalan lari dan tolakan lompat jauh.",
        audioToSpeak = "体育课上老师示范了助跑起跳的跳远技巧。"
    ),

    Exercise(
        id = "u127_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前方 山路 有 一 个 急 弯 请 提前 减速 鸣笛",
        targetPinyin = "Qiánfāng shānlù yǒu yí gè jí wān qǐng tíqián jiǎnsù míngdí",
        targetTranslation = "Di depan jalan gunung ada tikungan tajam, harap kurangi kecepatan lebih awal.",
        options = listOf(
            "Di depan jalan gunung ada tikungan tajam, harap kurangi kecepatan lebih awal.",
            "Di ujung taman kota ada danau tenang tempat warga duduk bersantai sore.",
            "Di samping stasiun baru ada pusat kuliner khas daerah yang ramai.",
            "Di lantai atas gedung ini ada ruang pameran fotografi terbuka untuk umum."
        ),
        correctAnswer = "Di depan jalan gunung ada tikungan tajam, harap kurangi kecepatan lebih awal.",
        audioToSpeak = "前方山路有一个急弯请提前减速鸣笛。"
    ),

    Exercise(
        id = "u127_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 弯 下 腰 顺手 捡起 了 地 上 的 废纸 放 进 垃圾桶",
        targetPinyin = "Tā wān xià yāo shùnshǒu jiǎnqǐ le dì shang de fèizhǐ fàng jìn lājītǒng",
        targetTranslation = "Ia membungkukkan badan, memungut kertas bekas di lantai lalu membuangnya ke tempat sampah.",
        sentenceWithBlank = "Ia ________ badan, memungut kertas bekas di lantai lalu membuangnya ke tempat sampah.",
        options = listOf("membungkukkan", "menggelengkan", "melambaikan", "memotret"),
        correctAnswer = "membungkukkan",
        audioToSpeak = "他弯下腰顺手捡起了地上的废纸放进垃圾桶。"
    ),

    Exercise(
        id = "u127_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia memenangkan medali emas lomba lompat jauh antar sekolah tahun ini.",
        targetHanzi = "她 获得 了 跳远 比赛 的 金牌",
        targetPinyin = "Tā huòdé le tiàoyuǎn bǐsài de jīnpái",
        wordChips = listOf("她:Tā", "获得:huòdé", "了:le", "跳远:tiàoyuǎn", "比赛:bǐsài", "的:de", "金牌:jīnpái"),
        correctAnswer = "她,获得,了,跳远,比赛,的,金牌",
        illustrationRes = 0,
        audioToSpeak = "她获得了跳远比赛的金牌。"
    ),

    Exercise(
        id = "u127_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan setapak berkelok-kelok itu membawa kami menuju puncak bukit.",
        targetHanzi = "这条 弯 曲 的 小路 风景 很 美",
        targetPinyin = "Zhètiáo wān qū de xiǎolù fēngjǐng hěn měi",
        wordChips = listOf("这条:Zhètiáo", "弯:wān", "曲:qū", "的:de", "小路:xiǎolù", "风景:fēngjǐng", "很:hěn", "美:měi"),
        correctAnswer = "这条,弯,曲,的,小路,风景,很,美",
        audioToSpeak = "这条弯曲的小路风景很美。"
    )
)

val bab127Stage4Part2Exercises = listOf(
    Exercise(
        id = "u127_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摇",
        targetPinyin = "yáo",
        targetTranslation = "menggeleng / menggoyang",
        correctAnswer = "menggeleng / menggoyang",
        audioToSpeak = "摇",
        pictureOptions = listOf(
            PictureOption("u127_s4_p2_q1_o_1", "menggeleng / menggoyang", "", R.drawable.art_body_face, true),
            PictureOption("u127_s4_p2_q1_o_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u127_s4_p2_q1_o_3", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u127_s4_p2_q1_o_4", "mulut", "", R.drawable.art_body_mouth, false)
        )
    ),

    Exercise(
        id = "u127_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "移",
        targetPinyin = "yí",
        targetTranslation = "memindahkan",
        correctAnswer = "memindahkan",
        audioToSpeak = "移",
        pictureOptions = listOf(
            PictureOption("u127_s4_p2_q2_o_1", "memindahkan", "", R.drawable.art_fam_chair, true),
            PictureOption("u127_s4_p2_q2_o_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u127_s4_p2_q2_o_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u127_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u127_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s4_p2_q3_1", "摇", "yáo", "menggeleng / menggoyang"),
            MatchPairItem("u127_s4_p2_q3_2", "移", "yí", "memindahkan"),
            MatchPairItem("u127_s4_p2_q3_3", "摇头", "yáotóu", "menggelengkan kepala"),
            MatchPairItem("u127_s4_p2_q3_4", "移开", "yíkāi", "menggeser pergi")
        )
    ),

    Exercise(
        id = "u127_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggeleng / menggoyang",
        sentenceWithBlank = "摇 (________)",
        targetHanzi = "摇",
        targetPinyin = "yáo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "摇"
    ),

    Exercise(
        id = "u127_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan",
        sentenceWithBlank = "移 (________)",
        targetHanzi = "移",
        targetPinyin = "yí",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "移"
    ),

    Exercise(
        id = "u127_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "微风 吹过 湖边 的 柳枝 轻轻 摇 摆 起来",
        targetPinyin = "Wēifēng chuīguò húbiān de liǔzhī qīngqīng yáo bǎi qǐlái",
        targetTranslation = "Angin sepoi bertiup, ranting pohon willow di tepi danau bergoyang pelan.",
        options = listOf(
            "Angin sepoi bertiup, ranting pohon willow di tepi danau bergoyang pelan.",
            "Hujan reda, permukaan air danau kembali tenang memantulkan awan putih.",
            "Matahari terbit, burung-burung di dahan mulai berkicau menyambut pagi.",
            "Malam tiba, lampu-lampu di sepanjang jembatan mulai menyala serentak."
        ),
        correctAnswer = "Angin sepoi bertiup, ranting pohon willow di tepi danau bergoyang pelan.",
        audioToSpeak = "微风吹过湖边的柳枝轻轻摇摆起来。"
    ),

    Exercise(
        id = "u127_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮忙 把 这 张 桌子 往 窗边 移 一下 吧",
        targetPinyin = "Qǐng bāngmáng bǎ zhè zhāng zhuōzi wǎng chuāngbiān yí yíxià ba",
        targetTranslation = "Tolong bantu geser meja ini sedikit ke arah dekat jendela.",
        options = listOf(
            "Tolong bantu geser meja ini sedikit ke arah dekat jendela.",
            "Tolong bantu nyalakan lampu utama di ruang rapat lantai dua.",
            "Tolong bantu simpan buku panduan ini di rak sebelah kiri.",
            "Tolong bantu ambilkan handuk bersih dari dalam lemari kamar."
        ),
        correctAnswer = "Tolong bantu geser meja ini sedikit ke arah dekat jendela.",
        audioToSpeak = "请帮忙把这张桌子往窗边移一下吧。"
    ),

    Exercise(
        id = "u127_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喝 果汁 之前 先 轻轻 摇 一 摇 味道 会 更 均匀",
        targetPinyin = "Hē guǒzhī zhīqián xiān qīngqīng yáo yì yáo wèidào huì gèng jūnyún",
        targetTranslation = "Sebelum minum jus buah, kocok perlahan dulu agar rasanya lebih merata.",
        sentenceWithBlank = "Sebelum minum jus buah, ________ perlahan dulu agar rasanya lebih merata.",
        options = listOf("kocok", "lompat", "sentuh", "potret"),
        correctAnswer = "kocok",
        audioToSpeak = "喝果汁之前先轻轻摇一摇味道会更均匀。"
    ),

    Exercise(
        id = "u127_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar pertanyaan itu, ia tersenyum sambil menggelengkan kepala.",
        targetHanzi = "他 微笑 着 轻轻 摇 了 摇头",
        targetPinyin = "Tā wēixiào zhe qīngqīng yáo le yáotóu",
        wordChips = listOf("他:Tā", "微笑:wēixiào", "着:zhe", "轻轻:qīngqīng", "摇:yáo", "了:le", "摇头:yáotóu"),
        correctAnswer = "他,微笑,着,轻轻,摇,了,摇头",
        illustrationRes = 0,
        audioToSpeak = "他微笑着轻轻摇了摇头。"
    ),

    Exercise(
        id = "u127_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mari kita pindahkan pot bunga ini ke tempat yang mendapat sinar matahari.",
        targetHanzi = "把 这 盆 花 移 到 阳光 下",
        targetPinyin = "Bǎ zhè pén huā yí dào yángguāng xià",
        wordChips = listOf("把:Bǎ", "这:zhè", "盆:pén", "花:huā", "移:yí", "到:dào", "阳光:yángguāng", "下:xià"),
        correctAnswer = "把,这,盆,花,移,到,阳光,下",
        audioToSpeak = "把这盆花移到阳光下。"
    )
)
