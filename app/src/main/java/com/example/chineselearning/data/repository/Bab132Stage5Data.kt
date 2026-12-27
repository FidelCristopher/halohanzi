package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 132 (New HSK 5) — Stage 5: 需, 训练, 直, 职场
val bab132Stage5Part1Exercises = listOf(
    Exercise(
        id = "u132_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需",
        targetPinyin = "xū",
        targetTranslation = "memerlukan / butuh",
        correctAnswer = "memerlukan / butuh",
        audioToSpeak = "需",
        pictureOptions = listOf(
            PictureOption("u132_s5_p1_q1_o_1", "memerlukan / butuh", "", R.drawable.art_work_clipboard, true),
            PictureOption("u132_s5_p1_q1_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s5_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u132_s5_p1_q1_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u132_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "训练",
        targetPinyin = "xùnliàn",
        targetTranslation = "latihan / melatih",
        correctAnswer = "latihan / melatih",
        audioToSpeak = "训练",
        pictureOptions = listOf(
            PictureOption("u132_s5_p1_q2_o_1", "latihan / melatih", "", R.drawable.art_sport_fitness, true),
            PictureOption("u132_s5_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u132_s5_p1_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u132_s5_p1_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u132_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s5_p1_q3_1", "需", "xū", "memerlukan"),
            MatchPairItem("u132_s5_p1_q3_2", "训练", "xùnliàn", "latihan"),
            MatchPairItem("u132_s5_p1_q3_3", "体力", "tǐlì", "stamina"),
            MatchPairItem("u132_s5_p1_q3_4", "坚持", "jiānchí", "konsisten")
        )
    ),

    Exercise(
        id = "u132_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memerlukan / butuh",
        sentenceWithBlank = "需 (________)",
        targetHanzi = "需",
        targetPinyin = "xū",
        correctAnswer = "xu",
        keyboardKeys = listOf("x", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "需"
    ),

    Exercise(
        id = "u132_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latihan / melatih",
        sentenceWithBlank = "训练 (________)",
        targetHanzi = "训练",
        targetPinyin = "xùnliàn",
        correctAnswer = "xunlian",
        keyboardKeys = listOf("x", "u", "n", "l", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "训练"
    ),

    Exercise(
        id = "u132_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参加 马拉松 比赛 需 提前 做好 充分 的 热身 准备",
        targetPinyin = "Cānjiā mǎlāsōng bǐsài xū tíqián zuòhǎo chōngfèn de rèshēn zhǔnbèi",
        targetTranslation = "Mengikuti lomba maraton memerlukan persiapan pemanasan yang matang sebelumnya.",
        options = listOf(
            "Mengikuti lomba maraton memerlukan persiapan pemanasan yang matang sebelumnya.",
            "Mengunjungi museum seni di akhir pekan memberikan banyak inspirasi baru.",
            "Menanam sayuran organik di halaman rumah sangat menyenangkan bagi keluarga.",
            "Menonton film komedi bersama teman dapat membantu menghilangkan rasa lelah."
        ),
        correctAnswer = "Mengikuti lomba maraton memerlukan persiapan pemanasan yang matang sebelumnya.",
        audioToSpeak = "参加马拉松比赛需提前做好充分的热身准备。"
    ),

    Exercise(
        id = "u132_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教练 为 队员 们 制定 了 科学 的 体能 训练 计划",
        targetPinyin = "Jiàoliàn wèi duìyuán men zhìdìng le kēxué de tǐnéng xùnliàn jìhuà",
        targetTranslation = "Pelatih menyusun rencana latihan fisik yang ilmiah bagi para pemain.",
        options = listOf(
            "Pelatih menyusun rencana latihan fisik yang ilmiah bagi para pemain.",
            "Koki menyiapkan menu makan malam yang lezat bagi para tamu undangan.",
            "Arsitek merancang tata ruang kantor yang terang dan ramah lingkungan.",
            "Pustakawan menata koleksi buku baru di rak lantai dua perpustakaan."
        ),
        correctAnswer = "Pelatih menyusun rencana latihan fisik yang ilmiah bagi para pemain.",
        audioToSpeak = "教练为队员们制定了科学的体能训练计划。"
    ),

    Exercise(
        id = "u132_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "无论 刮风 下雨 运动员 们 每天 都 坚持 刻苦 训练",
        targetPinyin = "Wúlùn guāfēng xiàyǔ yùndòngyuán men měitiān dōu jiānchí kèkǔ xùnliàn",
        targetTranslation = "Baik berangin maupun hujan, para atlet tetap tekun menjalani latihan setiap hari.",
        sentenceWithBlank = "Baik berangin maupun hujan, para atlet tetap tekun menjalani ________ setiap hari.",
        options = listOf("latihan", "kemenangan", "animasi", "persik"),
        correctAnswer = "latihan",
        audioToSpeak = "无论刮风下雨运动员们每天都坚持刻苦训练。"
    ),

    Exercise(
        id = "u132_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengurus kartu anggota ini memerlukan tanda pengenal yang sah.",
        targetHanzi = "办理 会员卡 需 出示 有效 证件",
        targetPinyin = "Bànlǐ huìyuánkǎ xū chūshì yǒuxiào zhèngjiàn",
        wordChips = listOf("办理:Bànlǐ", "会员卡:huìyuánkǎ", "需:xū", "出示:chūshì", "有效:yǒuxiào", "证件:zhèngjiàn"),
        correctAnswer = "办理,会员卡,需,出示,有效,证件",
        illustrationRes = 0,
        audioToSpeak = "办理会员卡需出示有效证件。"
    ),

    Exercise(
        id = "u132_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Latihan rutin setiap pagi membuat tubuh jauh lebih bugar.",
        targetHanzi = "每天 坚持 训练 让 身体 更 强壮",
        targetPinyin = "Měitiān jiānchí xùnliàn ràng shēntǐ gèng qiángzhuàng",
        wordChips = listOf("每天:Měitiān", "坚持:jiānchí", "训练:xùnliàn", "让:ràng", "身体:shēntǐ", "更:gèng", "强壮:qiángzhuàng"),
        correctAnswer = "每天,坚持,训练,让,身体,更,强壮",
        audioToSpeak = "每天坚持训练让身体更强壮。"
    )
)

val bab132Stage5Part2Exercises = listOf(
    Exercise(
        id = "u132_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直",
        targetPinyin = "zhí",
        targetTranslation = "lurus",
        correctAnswer = "lurus",
        audioToSpeak = "直",
        pictureOptions = listOf(
            PictureOption("u132_s5_p2_q1_o_1", "lurus", "", R.drawable.art_pos_front, true),
            PictureOption("u132_s5_p2_q1_o_2", "kiri", "", R.drawable.art_pos_left, false),
            PictureOption("u132_s5_p2_q1_o_3", "kanan", "", R.drawable.art_pos_right, false),
            PictureOption("u132_s5_p2_q1_o_4", "bawah", "", R.drawable.art_pos_down, false)
        )
    ),

    Exercise(
        id = "u132_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职场",
        targetPinyin = "zhíchǎng",
        targetTranslation = "dunia kerja / tempat kerja",
        correctAnswer = "dunia kerja / tempat kerja",
        audioToSpeak = "职场",
        pictureOptions = listOf(
            PictureOption("u132_s5_p2_q2_o_1", "dunia kerja / tempat kerja", "", R.drawable.art_work_office, true),
            PictureOption("u132_s5_p2_q2_o_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u132_s5_p2_q2_o_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u132_s5_p2_q2_o_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u132_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s5_p2_q3_1", "直", "zhí", "lurus"),
            MatchPairItem("u132_s5_p2_q3_2", "职场", "zhíchǎng", "dunia kerja"),
            MatchPairItem("u132_s5_p2_q3_3", "方向", "fāngxiàng", "arah"),
            MatchPairItem("u132_s5_p2_q3_4", "沟通", "gōutōng", "komunikasi")
        )
    ),

    Exercise(
        id = "u132_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lurus",
        sentenceWithBlank = "直 (________)",
        targetHanzi = "直",
        targetPinyin = "zhí",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "直"
    ),

    Exercise(
        id = "u132_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia kerja / tempat kerja",
        sentenceWithBlank = "职场 (________)",
        targetHanzi = "职场",
        targetPinyin = "zhíchǎng",
        correctAnswer = "zhichang",
        keyboardKeys = listOf("z", "h", "i", "c", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "职场"
    ),

    Exercise(
        id = "u132_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沿着 这 条 马路 一直 往前 走 就 能 看到 体育馆",
        targetPinyin = "Yánzhe zhè tiáo mǎlù yìzhí wǎngqián zǒu jiù néng kàndào tǐyùguǎn",
        targetTranslation = "Jalan lurus terus menyusuri jalan raya ini, kamu akan langsung melihat gedung olahraga.",
        options = listOf(
            "Jalan lurus terus menyusuri jalan raya ini, kamu akan langsung melihat gedung olahraga.",
            "Belok kanan di persimpangan kedua, kamu akan melihat apotek di sebelah bank.",
            "Naik bus nomor delapan dari depan sekolah, kamu bisa langsung sampai ke stasiun.",
            "Tunggu sebentar di lobi lantai satu, resepsionis akan segera memanggil namamu."
        ),
        correctAnswer = "Jalan lurus terus menyusuri jalan raya ini, kamu akan langsung melihat gedung olahraga.",
        audioToSpeak = "沿着这条马路一直往前走就能看到体育馆。"
    ),

    Exercise(
        id = "u132_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 职场 中 良好 的 团队 合作 意识 同样 非常 重要",
        targetPinyin = "Zài zhíchǎng zhōng liánghǎo de tuánduì hézuò yìshí tóngyàng fēicháng zhòngyào",
        targetTranslation = "Di dunia kerja, kesadaran kerja sama tim yang baik juga sangat penting.",
        options = listOf(
            "Di dunia kerja, kesadaran kerja sama tim yang baik juga sangat penting.",
            "Di ruang kelas, keberanian bertanya kepada guru membantu siswa cepat paham.",
            "Di perjalanan jauh, membawa air minum dan obat ringan sangat berguna.",
            "Di dapur rumah, menjaga kebersihan alat masak adalah kebiasaan yang baik."
        ),
        correctAnswer = "Di dunia kerja, kesadaran kerja sama tim yang baik juga sangat penting.",
        audioToSpeak = "在职场中良好的团队合作意识同样非常重要。"
    ),

    Exercise(
        id = "u132_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚 进入 职场 的 年轻人 要 多 学习 多 积累 经验",
        targetPinyin = "Gāng jìnrù zhíchǎng de niánqīngrén yào duō xuéxí duō jīlěi jīngyàn",
        targetTranslation = "Anak muda yang baru memasuki dunia kerja perlu banyak belajar dan mengumpulkan pengalaman.",
        sentenceWithBlank = "Anak muda yang baru memasuki ________ perlu banyak belajar dan mengumpulkan pengalaman.",
        options = listOf("dunia kerja", "arena", "babak final", "animasi"),
        correctAnswer = "dunia kerja",
        audioToSpeak = "刚进入职场的年轻人要多学习多积累经验。"
    ),

    Exercise(
        id = "u132_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia orangnya sangat terus terang dan tidak suka berbelit-belit.",
        targetHanzi = "他 说话 很 直 从不 绕弯子",
        targetPinyin = "Tā shuōhuà hěn zhí cóngbù ràowānzi",
        wordChips = listOf("他:Tā", "说话:shuōhuà", "很:hěn", "直:zhí", "从不:cóngbù", "绕弯子:ràowānzi"),
        correctAnswer = "他,说话,很,直,从不,绕弯子",
        illustrationRes = 0,
        audioToSpeak = "他说话很直从不绕弯子。"
    ),

    Exercise(
        id = "u132_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunikasi yang jujur sangat dibutuhkan di dunia kerja.",
        targetHanzi = "职场 中 非常 需要 真诚 的 沟通",
        targetPinyin = "Zhíchǎng zhōng fēicháng xūyào zhēnchéng de gōutōng",
        wordChips = listOf("职场:Zhíchǎng", "中:zhōng", "非常:fēicháng", "需要:xūyào", "真诚:zhēnchéng", "的:de", "沟通:gōutōng"),
        correctAnswer = "职场,中,非常,需要,真诚,的,沟通",
        audioToSpeak = "职场中非常需要真诚的沟通。"
    )
)
