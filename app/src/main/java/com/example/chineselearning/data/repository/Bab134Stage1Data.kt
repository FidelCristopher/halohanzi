package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 134 (New HSK 5) — Stage 1: 成年, 成人, 成熟, 成员
val bab134Stage1Part1Exercises = listOf(
    Exercise(
        id = "u134_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成年",
        targetPinyin = "chéngnián",
        targetTranslation = "beranjak dewasa",
        correctAnswer = "beranjak dewasa",
        audioToSpeak = "成年",
        pictureOptions = listOf(
            PictureOption("u134_s1_p1_q1_o_1", "beranjak dewasa", "", R.drawable.art_work_gentleman, true),
            PictureOption("u134_s1_p1_q1_o_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u134_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s1_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u134_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成人",
        targetPinyin = "chéngrén",
        targetTranslation = "orang dewasa",
        correctAnswer = "orang dewasa",
        audioToSpeak = "成人",
        pictureOptions = listOf(
            PictureOption("u134_s1_p1_q2_o_1", "orang dewasa", "", R.drawable.art_person_single, true),
            PictureOption("u134_s1_p1_q2_o_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u134_s1_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s1_p1_q2_o_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u134_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s1_p1_q3_1", "成年", "chéngnián", "beranjak dewasa"),
            MatchPairItem("u134_s1_p1_q3_2", "成人", "chéngrén", "orang dewasa"),
            MatchPairItem("u134_s1_p1_q3_3", "责任", "zérèn", "tanggung jawab"),
            MatchPairItem("u134_s1_p1_q3_4", "独立", "dúlì", "mandiri")
        )
    ),

    Exercise(
        id = "u134_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beranjak dewasa",
        sentenceWithBlank = "成年 (________)",
        targetHanzi = "成年",
        targetPinyin = "chéngnián",
        correctAnswer = "chengnian",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "i", "a", "o", "u", "b", "d", "j"),
        audioToSpeak = "成年"
    ),

    Exercise(
        id = "u134_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang dewasa",
        sentenceWithBlank = "成人 (________)",
        targetHanzi = "成人",
        targetPinyin = "chéngrén",
        correctAnswer = "chengren",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "r", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "成人"
    ),

    Exercise(
        id = "u134_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成年 以后 我们 要 学会 为 自己 的 选择 负责",
        targetPinyin = "Chéngnián yǐhòu wǒmen yào xuéhuì wèi zìjǐ de xuǎnzé fùzé",
        targetTranslation = "Setelah beranjak dewasa, kita harus belajar bertanggung jawab atas pilihan sendiri.",
        options = listOf(
            "Setelah beranjak dewasa, kita harus belajar bertanggung jawab atas pilihan sendiri.",
            "Setelah hujan berhenti, udara di sekitar taman terasa jauh lebih sejuk.",
            "Setelah rapat selesai, seluruh peserta langsung menuju ruang makan siang.",
            "Setelah membeli tiket kereta, kami segera menunggu di ruang tunggu peron."
        ),
        correctAnswer = "Setelah beranjak dewasa, kita harus belajar bertanggung jawab atas pilihan sendiri.",
        audioToSpeak = "成年以后我们要学会为自己的选择负责。"
    ),

    Exercise(
        id = "u134_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 游泳馆 同时 开设 了 儿童 班 和 成人 班",
        targetPinyin = "Zhè jiā yóuyǒngguǎn tóngshí kāishè le értóng bān hé chéngrén bān",
        targetTranslation = "Kolam renang ini membuka kelas anak-anak sekaligus kelas orang dewasa.",
        options = listOf(
            "Kolam renang ini membuka kelas anak-anak sekaligus kelas orang dewasa.",
            "Toko buku ini menjual kamus bahasa asing serta novel fiksi terbaru.",
            "Restoran lokal ini menyediakan menu sarapan pagi hingga makan malam.",
            "Museum kota ini memamerkan koleksi lukisan tradisional dan foto sejarah."
        ),
        correctAnswer = "Kolam renang ini membuka kelas anak-anak sekaligus kelas orang dewasa.",
        audioToSpeak = "这家游泳馆同时开设了儿童班和成人班。"
    ),

    Exercise(
        id = "u134_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "满 十八 岁 就 意味着 正式 步入 成年 阶段 了",
        targetPinyin = "Mǎn shíbā suì jiù yìwèizhe zhèngshì bùrù chéngnián jiēduàn le",
        targetTranslation = "Genap delapan belas tahun berarti resmi memasuki tahap dewasa.",
        sentenceWithBlank = "Genap delapan belas tahun berarti resmi memasuki tahap ________.",
        options = listOf("dewasa", "anggota", "nasib", "generasi"),
        correctAnswer = "dewasa",
        audioToSpeak = "满十八岁就意味着正式步入成年阶段了。"
    ),

    Exercise(
        id = "u134_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harga tiket masuk orang dewasa sedikit lebih mahal daripada tiket pelajar.",
        targetHanzi = "公园 的 成人 票 比 学生 票 贵 一点",
        targetPinyin = "Gōngyuán de chéngrén piào bǐ xuésheng piào guì yìdiǎn",
        wordChips = listOf("公园:Gōngyuán", "的:de", "成人:chéngrén", "票:piào", "比:bǐ", "学生:xuésheng", "票:piào", "贵:guì", "一点:yìdiǎn"),
        correctAnswer = "公园,的,成人,票,比,学生,票,贵,一点",
        illustrationRes = 0,
        audioToSpeak = "公园的成人票比学生票贵一点。"
    ),

    Exercise(
        id = "u134_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah dewasa, ia mulai hidup mandiri di kota lain.",
        targetHanzi = "成年 后 他 开始 在 外地 独立 生活",
        targetPinyin = "Chéngnián hòu tā kāishǐ zài wàidì dúlì shēnghuó",
        wordChips = listOf("成年:Chéngnián", "后:hòu", "他:tā", "开始:kāishǐ", "在:zài", "外地:wàidì", "独立:dúlì", "生活:shēnghuó"),
        correctAnswer = "成年,后,他,开始,在,外地,独立,生活",
        audioToSpeak = "成年后他开始在外地独立生活。"
    )
)

val bab134Stage1Part2Exercises = listOf(
    Exercise(
        id = "u134_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成熟",
        targetPinyin = "chéngshú",
        targetTranslation = "matang / dewasa sikap",
        correctAnswer = "matang / dewasa sikap",
        audioToSpeak = "成熟",
        pictureOptions = listOf(
            PictureOption("u134_s1_p2_q1_o_1", "matang / dewasa sikap", "", R.drawable.art_fam_father, true),
            PictureOption("u134_s1_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u134_s1_p2_q1_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s1_p2_q1_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u134_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成员",
        targetPinyin = "chéngyuán",
        targetTranslation = "anggota",
        correctAnswer = "anggota",
        audioToSpeak = "成员",
        pictureOptions = listOf(
            PictureOption("u134_s1_p2_q2_o_1", "anggota", "", R.drawable.art_two_friends, true),
            PictureOption("u134_s1_p2_q2_o_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s1_p2_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u134_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u134_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s1_p2_q3_1", "成熟", "chéngshú", "matang / dewasa"),
            MatchPairItem("u134_s1_p2_q3_2", "成员", "chéngyuán", "anggota"),
            MatchPairItem("u134_s1_p2_q3_3", "家庭", "jiātíng", "keluarga"),
            MatchPairItem("u134_s1_p2_q3_4", "思想", "sīxiǎng", "pola pikir")
        )
    ),

    Exercise(
        id = "u134_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "matang / dewasa sikap",
        sentenceWithBlank = "成熟 (________)",
        targetHanzi = "成熟",
        targetPinyin = "chéngshú",
        correctAnswer = "chengshu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "s", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "成熟"
    ),

    Exercise(
        id = "u134_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota",
        sentenceWithBlank = "成员 (________)",
        targetHanzi = "成员",
        targetPinyin = "chéngyuán",
        correctAnswer = "chengyuan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "y", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "成员"
    ),

    Exercise(
        id = "u134_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经历 过 这些 事情 之后 他 的 想法 变得 成熟 多 了",
        targetPinyin = "Jīnglì guò zhèxiē shìqing zhīhòu tā de xiǎngfǎ biànde chéngshú duō le",
        targetTranslation = "Setelah mengalami semua kejadian ini, cara berpikirnya menjadi jauh lebih matang.",
        options = listOf(
            "Setelah mengalami semua kejadian ini, cara berpikirnya menjadi jauh lebih matang.",
            "Setelah mencuci buah segar ini, ibu menatanya rapi di atas piring kaca.",
            "Setelah berjalan kaki setengah jam, akhirnya kami tiba di gerbang taman.",
            "Setelah menonton film dokumenter itu, kami berdiskusi santai di kedai kopi."
        ),
        correctAnswer = "Setelah mengalami semua kejadian ini, cara berpikirnya menjadi jauh lebih matang.",
        audioToSpeak = "经历过这些事情之后他的想法变得成熟多了。"
    ),

    Exercise(
        id = "u134_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 位 家庭 成员 都 应该 互相 关心 彼此 支持",
        targetPinyin = "Měi wèi jiātíng chéngyuán dōu yīnggāi hùxiāng guānxīn bǐcǐ zhīchí",
        targetTranslation = "Setiap anggota keluarga seharusnya saling peduli dan saling mendukung.",
        options = listOf(
            "Setiap anggota keluarga seharusnya saling peduli dan saling mendukung.",
            "Setiap penumpang kereta diminta menjaga barang bawaan pribadi dengan baik.",
            "Setiap peserta lomba diharapkan hadir tiga puluh menit sebelum acara mulai.",
            "Setiap pengunjung perpustakaan wajib mengembalikan buku tepat pada waktunya."
        ),
        correctAnswer = "Setiap anggota keluarga seharusnya saling peduli dan saling mendukung.",
        audioToSpeak = "每位家庭成员都应该互相关心彼此支持。"
    ),

    Exercise(
        id = "u134_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 到 了 果园 里 的 苹果 都 已经 成熟 了",
        targetPinyin = "Qiūtiān dào le guǒyuán lǐ de píngguǒ dōu yǐjīng chéngshú le",
        targetTranslation = "Musim gugur telah tiba, apel-apel di kebun buah sudah matang semua.",
        sentenceWithBlank = "Musim gugur telah tiba, apel-apel di kebun buah sudah ________ semua.",
        options = listOf("matang", "mahir", "lama", "muda"),
        correctAnswer = "matang",
        audioToSpeak = "秋天到了果园里的苹果都已经成熟了。"
    ),

    Exercise(
        id = "u134_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim proyek kami terdiri dari enam orang anggota.",
        targetHanzi = "我们 项目 组 共有 六 位 成员",
        targetPinyin = "Wǒmen xiàngmù zǔ gòngyǒu liù wèi chéngyuán",
        wordChips = listOf("我们:Wǒmen", "项目:xiàngmù", "组:zǔ", "共有:gòngyǒu", "六:liù", "位:wèi", "成员:chéngyuán"),
        correctAnswer = "我们,项目,组,共有,六,位,成员",
        illustrationRes = 0,
        audioToSpeak = "我们项目组共有六位成员。"
    ),

    Exercise(
        id = "u134_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana ini masih belum cukup matang dan perlu dibahas lagi.",
        targetHanzi = "这 个 方案 还 不够 成熟 需要 讨论",
        targetPinyin = "Zhè gè fāngàn hái búgòu chéngshú xūyào tǎolùn",
        wordChips = listOf("这:Zhè", "个:gè", "方案:fāngàn", "还:hái", "不够:búgòu", "成熟:chéngshú", "需要:xūyào", "讨论:tǎolùn"),
        correctAnswer = "这,个,方案,还,不够,成熟,需要,讨论",
        audioToSpeak = "这个方案还不够成熟需要讨论。"
    )
)
