package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 121 (New HSK 5) — Stage 3: 了不起, 某, 年夜饭, 人才
val bab121Stage3Part1Exercises = listOf(
    Exercise(
        id = "u121_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了不起",
        targetPinyin = "liǎobuqǐ",
        targetTranslation = "luar biasa / hebat",
        correctAnswer = "luar biasa / hebat",
        audioToSpeak = "了不起",
        pictureOptions = listOf(
            PictureOption("u121_s3_p1_q1_o_1", "luar biasa / hebat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u121_s3_p1_q1_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u121_s3_p1_q1_o_3", "istirahat sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u121_s3_p1_q1_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u121_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "某",
        targetPinyin = "mǒu",
        targetTranslation = "tertentu / suatu",
        correctAnswer = "tertentu / suatu",
        audioToSpeak = "某",
        pictureOptions = listOf(
            PictureOption("u121_s3_p1_q2_o_1", "tertentu / suatu", "", R.drawable.art_log_question, true),
            PictureOption("u121_s3_p1_q2_o_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u121_s3_p1_q2_o_3", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u121_s3_p1_q2_o_4", "jam dinding", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u121_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s3_p1_q3_1", "了不起", "liǎobuqǐ", "luar biasa / hebat"),
            MatchPairItem("u121_s3_p1_q3_2", "某", "mǒu", "tertentu / suatu"),
            MatchPairItem("u121_s3_p1_q3_3", "成就", "chéngjiù", "pencapaian"),
            MatchPairItem("u121_s3_p1_q3_4", "领域", "lǐngyù", "bidang")
        )
    ),

    Exercise(
        id = "u121_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar biasa / hebat",
        sentenceWithBlank = "了不起 (________)",
        targetHanzi = "了不起",
        targetPinyin = "liǎobuqǐ",
        correctAnswer = "liaobuqi",
        keyboardKeys = listOf("l", "i", "a", "o", "b", "u", "q", "e", "d", "g", "h", "j"),
        audioToSpeak = "了不起"
    ),

    Exercise(
        id = "u121_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertentu / suatu",
        sentenceWithBlank = "某 (________)",
        targetHanzi = "某",
        targetPinyin = "mǒu",
        correctAnswer = "mou",
        keyboardKeys = listOf("m", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "某"
    ),

    Exercise(
        id = "u121_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 仅 用 两 年 就 掌握 了 三 门 外语 真 了不起",
        targetPinyin = "Tā jǐn yòng liǎng nián jiù zhǎngwò le sān mén wàiyǔ zhēn liǎobuqǐ",
        targetTranslation = "Ia hanya butuh dua tahun untuk menguasai tiga bahasa asing, sungguh luar biasa.",
        options = listOf(
            "Ia hanya butuh dua tahun untuk menguasai tiga bahasa asing, sungguh luar biasa.",
            "Ia rutin bangun pukul lima pagi untuk berlatih renang di kolam kota.",
            "Ia selalu membawa buku catatan kecil setiap kali menghadiri seminar.",
            "Ia gemar memasak hidangan sehat untuk seluruh anggota keluarganya."
        ),
        correctAnswer = "Ia hanya butuh dua tahun untuk menguasai tiga bahasa asing, sungguh luar biasa.",
        audioToSpeak = "他仅用两年就掌握了三门外语真了不起。"
    ),

    Exercise(
        id = "u121_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 感人 的 故事 发生 在 南部 某 座 古城",
        targetPinyin = "Zhè gè gǎnrén de gùshi fāshēng zài nánbù mǒu zuò gǔchéng",
        targetTranslation = "Kisah menyentuh ini terjadi di suatu kota kuno di wilayah selatan.",
        options = listOf(
            "Kisah menyentuh ini terjadi di suatu kota kuno di wilayah selatan.",
            "Pameran lukisan ini digelar di aula utama museum seni nasional.",
            "Pertemuan bisnis ini dihadiri para perwakilan dari sepuluh negara.",
            "Pelatihan bahasa ini berlangsung selama empat pekan di kampus timur."
        ),
        correctAnswer = "Kisah menyentuh ini terjadi di suatu kota kuno di wilayah selatan.",
        audioToSpeak = "这个感人的故事发生在南部某座古城。"
    ),

    Exercise(
        id = "u121_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "能 坚持 十 年 公益 助学 实在 是 件 了不起 的 事",
        targetPinyin = "Néng jiānchí shí nián gōngyì zhùxué shízài shì jiàn liǎobuqǐ de shì",
        targetTranslation = "Mampu tekun sepuluh tahun membantu pendidikan sosial sungguh hal yang luar biasa.",
        sentenceWithBlank = "Mampu tekun sepuluh tahun membantu pendidikan sosial sungguh hal yang ________.",
        options = listOf("luar biasa", "tertentu", "buatan", "singkat"),
        correctAnswer = "luar biasa",
        audioToSpeak = "能坚持十年公益助学实在是件了不起的事。"
    ),

    Exercise(
        id = "u121_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada suatu sore musim gugur, saya bertemu kembali sahabat lama.",
        targetHanzi = "在 某个 秋天 下午 我 遇见 了 他",
        targetPinyin = "Zài mǒugè qiūtiān xiàwǔ wǒ yùjiàn le tā",
        wordChips = listOf("在:Zài", "某个:mǒugè", "秋天:qiūtiān", "下午:xiàwǔ", "我:wǒ", "遇见:yùjiàn", "了:le", "他:tā"),
        correctAnswer = "在,某个,秋天,下午,我,遇见,了,他",
        illustrationRes = 0,
        audioToSpeak = "在某个秋天下午我遇见了他。"
    ),

    Exercise(
        id = "u121_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pencapaian para ilmuwan muda ini sungguh luar biasa membanggakan.",
        targetHanzi = "他们 的 成就 真 了不起",
        targetPinyin = "Tāmen de chéngjiù zhēn liǎobuqǐ",
        wordChips = listOf("他们:Tāmen", "的:de", "成就:chéngjiù", "真:zhēn", "了不起:liǎobuqǐ"),
        correctAnswer = "他们,的,成就,真,了不起",
        audioToSpeak = "他们的成就真了不起。"
    )
)

val bab121Stage3Part2Exercises = listOf(
    Exercise(
        id = "u121_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年夜饭",
        targetPinyin = "niányèfàn",
        targetTranslation = "makan malam Imlek",
        correctAnswer = "makan malam Imlek",
        audioToSpeak = "年夜饭",
        pictureOptions = listOf(
            PictureOption("u121_s3_p2_q1_o_1", "makan malam Imlek", "", R.drawable.art_food_restaurant, true),
            PictureOption("u121_s3_p2_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u121_s3_p2_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u121_s3_p2_q1_o_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u121_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人才",
        targetPinyin = "réncái",
        targetTranslation = "talenta / SDM unggul",
        correctAnswer = "talenta / SDM unggul",
        audioToSpeak = "人才",
        pictureOptions = listOf(
            PictureOption("u121_s3_p2_q2_o_1", "talenta / SDM unggul", "", R.drawable.art_eval_trophy, true),
            PictureOption("u121_s3_p2_q2_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u121_s3_p2_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u121_s3_p2_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u121_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s3_p2_q3_1", "年夜饭", "niányèfàn", "makan malam Imlek"),
            MatchPairItem("u121_s3_p2_q3_2", "人才", "réncái", "talenta / SDM unggul"),
            MatchPairItem("u121_s3_p2_q3_3", "团圆", "tuányuán", "berkumpul kembali"),
            MatchPairItem("u121_s3_p2_q3_4", "培养", "péiyǎng", "membina / mencetak")
        )
    ),

    Exercise(
        id = "u121_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makan malam Imlek",
        sentenceWithBlank = "年夜饭 (________)",
        targetHanzi = "年夜饭",
        targetPinyin = "niányèfàn",
        correctAnswer = "nianyefan",
        keyboardKeys = listOf("n", "i", "a", "y", "e", "f", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "年夜饭"
    ),

    Exercise(
        id = "u121_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "talenta / SDM unggul",
        sentenceWithBlank = "人才 (________)",
        targetHanzi = "人才",
        targetPinyin = "réncái",
        correctAnswer = "rencai",
        keyboardKeys = listOf("r", "e", "n", "c", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "人才"
    ),

    Exercise(
        id = "u121_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除夕 晚上 全家 围坐 一起 吃 丰盛 的 年夜饭",
        targetPinyin = "Chúxī wǎnshang quánjiā wéizuò yìqǐ chī fēngshèng de niányèfàn",
        targetTranslation = "Pada malam Tahun Baru Imlek, seluruh keluarga duduk bersama menikmati makan malam Imlek yang meriah.",
        options = listOf(
            "Pada malam Tahun Baru Imlek, seluruh keluarga duduk bersama menikmati makan malam Imlek yang meriah.",
            "Pada pagi hari Minggu, seluruh tetangga bergotong royong membersihkan taman.",
            "Pada sore hari Jumat, para siswa berkumpul di aula menyaksikan pertunjukan seni.",
            "Pada awal musim semi, para petani mulai menanam bibit padi di sawah."
        ),
        correctAnswer = "Pada malam Tahun Baru Imlek, seluruh keluarga duduk bersama menikmati makan malam Imlek yang meriah.",
        audioToSpeak = "除夕晚上全家围坐一起吃丰盛的年夜饭。"
    ),

    Exercise(
        id = "u121_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高素质 专业 人才 是 企业 持续 创新 的 关键",
        targetPinyin = "Gāosùzhì zhuānyè réncái shì qǐyè chíxù chuàngxīn de guānjiàn",
        targetTranslation = "Talenta profesional berkualitas tinggi adalah kunci inovasi berkelanjutan perusahaan.",
        options = listOf(
            "Talenta profesional berkualitas tinggi adalah kunci inovasi berkelanjutan perusahaan.",
            "Bahan pangan organik segar adalah kunci cita rasa hidangan sehat keluarga.",
            "Pencahayaan alami yang cukup adalah kunci kenyamanan ruang belajar rumah.",
            "Disiplin latihan harian adalah kunci peningkatan kemampuan berbahasa asing."
        ),
        correctAnswer = "Talenta profesional berkualitas tinggi adalah kunci inovasi berkelanjutan perusahaan.",
        audioToSpeak = "高素质专业人才是企业持续创新的关键。"
    ),

    Exercise(
        id = "u121_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "无论 离家 多 远 大家 都 盼着 回家 吃 年夜饭",
        targetPinyin = "Wúlùn líjiā duō yuǎn dàjiā dōu pànzhe huíjiā chī niányèfàn",
        targetTranslation = "Sejauh apa pun dari rumah, semua orang menantikan pulang menyantap makan malam Imlek.",
        sentenceWithBlank = "Sejauh apa pun dari rumah, semua orang menantikan pulang menyantap ________.",
        options = listOf("makan malam Imlek", "pejalan kaki", "populasi", "kenalan"),
        correctAnswer = "makan malam Imlek",
        audioToSpeak = "无论离家多远大家都盼着回家吃年夜饭。"
    ),

    Exercise(
        id = "u121_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Universitas ini telah mencetak banyak talenta unggul di bidang teknologi.",
        targetHanzi = "这 所 大学 培养 了 许多 人才",
        targetPinyin = "Zhè suǒ dàxué péiyǎng le xǔduō réncái",
        wordChips = listOf("这:Zhè", "所:suǒ", "大学:dàxué", "培养:péiyǎng", "了:le", "许多:xǔduō", "人才:réncái"),
        correctAnswer = "这,所,大学,培养,了,许多,人才",
        illustrationRes = 0,
        audioToSpeak = "这所大学培养了许多人才。"
    ),

    Exercise(
        id = "u121_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makan malam Imlek tahun ini dimasak bersama oleh seluruh keluarga.",
        targetHanzi = "今年 的 年夜饭 特别 丰盛",
        targetPinyin = "Jīnnián de niányèfàn tèbié fēngshèng",
        wordChips = listOf("今年:Jīnnián", "的:de", "年夜饭:niányèfàn", "特别:tèbié", "丰盛:fēngshèng"),
        correctAnswer = "今年,的,年夜饭,特别,丰盛",
        audioToSpeak = "今年的年夜饭特别丰盛。"
    )
)
