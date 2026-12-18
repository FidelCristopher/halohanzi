package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage4Part1Exercises = listOf(
    Exercise(
        id = "u61_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入学",
        targetPinyin = "rùxué",
        targetTranslation = "masuk sekolah",
        correctAnswer = "masuk sekolah",
        audioToSpeak = "入学",
        pictureOptions = listOf(
            PictureOption("u61_s4_p1_opt1_1", "masuk sekolah", "", R.drawable.art_edu_school, true),
            PictureOption("u61_s4_p1_opt1_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u61_s4_p1_opt1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u61_s4_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u61_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap bulan September mahasiswa baru mengurus prosedur masuk kampus.",
        targetHanzi = "每年 九月 新生 办理 入学 手续",
        targetPinyin = "Měinián jiǔyuè xīnshēng bànlǐ rùxué shǒuxù",
        wordChips = listOf("每年:Měinián", "九月:jiǔyuè", "新生:xīnshēng", "办理:bànlǐ", "入学:rùxué", "手续:shǒuxù"),
        correctAnswer = "每年,九月,新生,办理,入学,手续",
        audioToSpeak = "每年九月新生办理入学手续。"
    ),

    Exercise(
        id = "u61_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s4_p1_m3_1", "入学", "rùxué", "masuk sekolah / kuliah"),
            MatchPairItem("u61_s4_p1_m3_2", "身份证", "shēnfènzhèng", "kartu identitas"),
            MatchPairItem("u61_s4_p1_m3_3", "手续", "shǒuxù", "prosedur administrasi"),
            MatchPairItem("u61_s4_p1_m3_4", "新生", "xīnshēng", "mahasiswa baru")
        )
    ),

    Exercise(
        id = "u61_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk sekolah / mendaftar",
        sentenceWithBlank = "入学 (________)",
        targetHanzi = "入学",
        targetPinyin = "rùxué",
        correctAnswer = "ruxue",
        keyboardKeys = listOf("r", "u", "x", "e", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "入学"
    ),

    Exercise(
        id = "u61_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mendaftar masuk kampus harap bawa kartu identitas asli.",
        targetHanzi = "办理 入学 时 请 带好 身份证",
        targetPinyin = "Bànlǐ rùxué shí qǐng dàihǎo shēnfènzhèng",
        wordChips = listOf("办理:Bànlǐ", "入学:rùxué", "时:shí", "请:qǐng", "带好:dàihǎo", "身份证:shēnfènzhèng"),
        correctAnswer = "办理,入学,时,请,带好,身份证",
        illustrationRes = 0,
        audioToSpeak = "办理入学时请带好身份证。"
    ),

    Exercise(
        id = "u61_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 火车票 和 住 酒店 都 需要 身份证",
        targetPinyin = "Mǎi huǒchēpiào hé zhù jiǔdiàn dōu xūyào shēnfènzhèng",
        targetTranslation = "Membeli tiket kereta dan menginap di hotel memerlukan kartu identitas.",
        correctAnswer = "Mǎi huǒchēpiào hé zhù jiǔdiàn dōu xūyào shēnfènzhèng\n买 火车票 和 住 酒店 都 需要 身份证",
        options = listOf(
            "Mǎi huǒchēpiào hé zhù jiǔdiàn dōu xūyào shēnfènzhèng\n买 火车票 和 住 酒店 都 需要 身份证",
            "Zuò shùxuétí hé xiě zuòwén dōu xūyào xìxīn\n做 数学题 和 写 作文 都 需要 细心",
            "Xué chànggē hé liàn tiàowǔ dōu xūyào nàixīn\n学 唱歌 和 练 跳舞 都 需要 耐心"
        ),
        audioToSpeak = "买火车票和住酒店都需要身份证。"
    ),

    Exercise(
        id = "u61_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身份证",
        targetPinyin = "shēnfènzhèng",
        targetTranslation = "kartu identitas",
        correctAnswer = "kartu identitas",
        audioToSpeak = "身份证",
        pictureOptions = listOf(
            PictureOption("u61_s4_p1_opt7_1", "kartu identitas", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u61_s4_p1_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u61_s4_p1_opt7_3", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u61_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u61_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu identitas",
        sentenceWithBlank = "身份证 (________)",
        targetHanzi = "身份证",
        targetPinyin = "shēnfènzhèng",
        correctAnswer = "shenfenzheng",
        keyboardKeys = listOf("s", "h", "e", "n", "f", "z", "g", "a", "i", "o", "u", "b"),
        audioToSpeak = "身份证"
    ),

    Exercise(
        id = "u61_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Simpan baik-baik kartu identitasmu agar tidak hilang saat bepergian.",
        targetHanzi = "出门 旅行 一定 要 保管 好 身份证",
        targetPinyin = "Chūmén lǚxíng yídìng yào bǎoguǎn hǎo shēnfènzhèng",
        wordChips = listOf("出门:Chūmén", "旅行:lǚxíng", "一定:yídìng", "要:yào", "保管:bǎoguǎn", "好:hǎo", "身份证:shēnfènzhèng"),
        correctAnswer = "出门,旅行,一定,要,保管,好,身份证",
        audioToSpeak = "出门旅行一定要保管好身份证。"
    ),

    Exercise(
        id = "u61_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s4_p1_m10_1", "入学", "rùxué", "masuk kampus"),
            MatchPairItem("u61_s4_p1_m10_2", "身份证", "shēnfènzhèng", "kartu identitas"),
            MatchPairItem("u61_s4_p1_m10_3", "保管", "bǎoguǎn", "menyimpan baik"),
            MatchPairItem("u61_s4_p1_m10_4", "办理", "bànlǐ", "mengurus")
        )
    )
)

val bab61Stage4Part2Exercises = listOf(
    Exercise(
        id = "u61_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "申请",
        targetPinyin = "shēnqǐng",
        targetTranslation = "mengajukan lamaran",
        correctAnswer = "mengajukan lamaran",
        audioToSpeak = "申请",
        pictureOptions = listOf(
            PictureOption("u61_s4_p2_opt1_1", "mengajukan lamaran", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u61_s4_p2_opt1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u61_s4_p2_opt1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s4_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u61_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang menyiapkan dokumen untuk mengajukan beasiswa luar negeri.",
        targetHanzi = "她 正在 准备 材料 申请 留学 奖学金",
        targetPinyin = "Tā zhèngzài zhǔnbèi cáiliào shēnqǐng liúxué jiǎngxuéjīn",
        wordChips = listOf("她:Tā", "正在:zhèngzài", "准备:zhǔnbèi", "材料:cáiliào", "申请:shēnqǐng", "留学:liúxué", "奖学金:jiǎngxuéjīn"),
        correctAnswer = "她,正在,准备,材料,申请,留学,奖学金",
        audioToSpeak = "她正在准备材料申请留学奖学金。"
    ),

    Exercise(
        id = "u61_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s4_p2_m3_1", "申请", "shēnqǐng", "melamar / mengajukan"),
            MatchPairItem("u61_s4_p2_m3_2", "师生", "shīshēng", "guru dan murid"),
            MatchPairItem("u61_s4_p2_m3_3", "材料", "cáiliào", "berkas dokumen"),
            MatchPairItem("u61_s4_p2_m3_4", "关系", "guānxi", "hubungan")
        )
    ),

    Exercise(
        id = "u61_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengajukan / melamar",
        sentenceWithBlank = "申请 (________)",
        targetHanzi = "申请",
        targetPinyin = "shēnqǐng",
        correctAnswer = "shenqing",
        keyboardKeys = listOf("s", "h", "e", "n", "q", "i", "g", "a", "o", "u", "b", "d"),
        audioToSpeak = "申请"
    ),

    Exercise(
        id = "u61_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan antara guru dan murid di sekolah ini sangat akrab harmonis.",
        targetHanzi = "这所 学校 的 师生 关系 非常 融洽",
        targetPinyin = "Zhèsuǒ xuéxiào de shīshēng guānxi fēicháng róngqià",
        wordChips = listOf("这所:Zhèsuǒ", "学校:xuéxiào", "的:de", "师生:shīshēng", "关系:guānxi", "非常:fēicháng", "融洽:róngqià"),
        correctAnswer = "这所,学校,的,师生,关系,非常,融洽",
        illustrationRes = 0,
        audioToSpeak = "这所学校的师生关系非常融洽。"
    ),

    Exercise(
        id = "u61_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全校 师生 共同 庆祝 校园 纪念日",
        targetPinyin = "Quánxiào shīshēng gòngtóng qìngzhù xiàoyuán jìniànrì",
        targetTranslation = "Seluruh guru dan murid bersama-sama merayakan hari jadi kampus.",
        correctAnswer = "Quánxiào shīshēng gòngtóng qìngzhù xiàoyuán jìniànrì\n全校 师生 共同 庆祝 校园 纪念日",
        options = listOf(
            "Quánxiào shīshēng gòngtóng qìngzhù xiàoyuán jìniànrì\n全校 师生 共同 庆祝 校园 纪念日",
            "Quánjiā lǎoshào yìqǐ cānguān chéngshì dòngwùyuán\n全家 老少 一起 参观 城市 动物园",
            "Quánbān tóngxué zhōumò zǔzhī hùwài yǔmáoqiú\n全班 同学 周末 组织 户外 羽毛球"
        ),
        audioToSpeak = "全校师生共同庆祝校园纪念日。"
    ),

    Exercise(
        id = "u61_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师生",
        targetPinyin = "shīshēng",
        targetTranslation = "guru dan murid",
        correctAnswer = "guru dan murid",
        audioToSpeak = "师生",
        pictureOptions = listOf(
            PictureOption("u61_s4_p2_opt7_1", "guru dan murid", "", R.drawable.art_two_friends, true),
            PictureOption("u61_s4_p2_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u61_s4_p2_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u61_s4_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u61_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "guru dan murid",
        sentenceWithBlank = "师生 (________)",
        targetHanzi = "师生",
        targetPinyin = "shīshēng",
        correctAnswer = "shisheng",
        keyboardKeys = listOf("s", "h", "i", "e", "n", "g", "a", "o", "u", "b", "d", "j"),
        audioToSpeak = "师生"
    ),

    Exercise(
        id = "u61_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permohonan asrama mahasiswa barunya telah resmi disetujui.",
        targetHanzi = "他的 学生 宿舍 申请 已经 通过 了",
        targetPinyin = "Tāde xuésheng sùshè shēnqǐng yǐjīng tōngguò le",
        wordChips = listOf("他的:Tāde", "学生:xuésheng", "宿舍:sùshè", "申请:shēnqǐng", "已经:yǐjīng", "通过:tōngguò", "了:le"),
        correctAnswer = "他的,学生,宿舍,申请,已经,通过,了",
        audioToSpeak = "他的学生宿舍申请已经通过了。"
    ),

    Exercise(
        id = "u61_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s4_p2_m10_1", "入学", "rùxué", "masuk kuliah"),
            MatchPairItem("u61_s4_p2_m10_2", "身份证", "shēnfènzhèng", "kartu identitas"),
            MatchPairItem("u61_s4_p2_m10_3", "申请", "shēnqǐng", "mengajukan"),
            MatchPairItem("u61_s4_p2_m10_4", "师生", "shīshēng", "guru dan murid")
        )
    )
)
