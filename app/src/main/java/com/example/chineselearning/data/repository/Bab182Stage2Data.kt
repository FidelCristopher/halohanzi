package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage2Part1Exercises = listOf(
    Exercise(
        id = "u182_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调",
        targetPinyin = "diào",
        targetTranslation = "memindahkan / nada",
        correctAnswer = "memindahkan / nada",
        audioToSpeak = "调",
        pictureOptions = listOf(
            PictureOption("u182_s2_p1_opt1_1", "memindahkan / nada", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u182_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u182_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反复",
        targetPinyin = "fǎnfù",
        targetTranslation = "berulang kali",
        correctAnswer = "berulang kali",
        audioToSpeak = "反复",
        pictureOptions = listOf(
            PictureOption("u182_s2_p1_opt2_1", "berulang kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u182_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u182_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u182_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s2_p1_m3_1", "调", "diào", "memindahkan / nada"),
            MatchPairItem("u182_s2_p1_m3_2", "反复", "fǎnfù", "berulang kali"),
            MatchPairItem("u182_s2_p1_m3_3", "复制", "fùzhì", "menyalin"),
            MatchPairItem("u182_s2_p1_m3_4", "或是", "huòshì", "ataupun / atau")
        )
    ),

    Exercise(
        id = "u182_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memindahkan / nada",
        sentenceWithBlank = "调 (________)",
        targetHanzi = "调",
        targetPinyin = "diào",
        correctAnswer = "diao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "调"
    ),

    Exercise(
        id = "u182_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berulang kali",
        sentenceWithBlank = "反复 (________)",
        targetHanzi = "反复",
        targetPinyin = "fǎnfù",
        correctAnswer = "fanfu",
        keyboardKeys = listOf("f", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "反复"
    ),

    Exercise(
        id = "u182_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下个月 他 将 被 调 到 上海 分公司 工作 。",
        targetPinyin = "Xiàgèyuè tā jiāng bèi diào dào Shànghǎi fēngōngsī gōngzuò .",
        targetTranslation = "Bulan depan ia akan dipindahkan bekerja ke cabang Shanghai.",
        correctAnswer = "Bulan depan ia akan dipindahkan bekerja ke cabang Shanghai.",
        audioToSpeak = "下个月他将被调到上海分公司工作。",
        options = listOf(
            "Bulan depan ia akan dipindahkan bekerja ke cabang Shanghai.",
            "Saya memeriksa formulir itu berulang kali agar tidak salah.",
            "Tolong salin teks ini ke dalam dokumen baru.",
            "Akhir pekan kita bisa ke taman ataupun menonton film."
        )
    ),

    Exercise(
        id = "u182_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 篇 演讲稿 我 已经 反复 修改 了 好 几 遍 。",
        targetPinyin = "Zhè piān yǎnjiǎnggǎo wǒ yǐjīng fǎnfù xiūgǎi le hǎo jǐ biàn .",
        targetTranslation = "Naskah pidato ini sudah saya revisi berulang kali beberapa kali.",
        correctAnswer = "Naskah pidato ini sudah saya revisi berulang kali beberapa kali.",
        illustrationRes = 0,
        audioToSpeak = "这篇演讲稿我已经反复修改了好几遍。",
        options = listOf(
            "Naskah pidato ini sudah saya revisi berulang kali beberapa kali.",
            "Ia baru saja dipindahkan ke departemen pemasaran.",
            "Jangan lupa menyalin tautan situs webnya.",
            "Kamu mau minum kopi ataupun teh hangat?"
        )
    ),

    Exercise(
        id = "u182_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berbicara Mandarin harus memperhatikan nada setiap huruf.",
        targetHanzi = "说 中文 时 要 注意 每个 字 的 声 调 。",
        targetPinyin = "Shuō Zhōngwén shí yào zhùyì měige zì de shēng diào .",
        wordChips = listOf("说:Shuō", "中文:Zhōngwén", "时:shí", "要:yào", "注意:zhùyì", "每个:měige", "字:zì", "的:de", "声:shēng", "调:diào", "。:."),
        correctAnswer = "说,中文,时,要,注意,每个,字,的,声,调,。",
        illustrationRes = 0,
        audioToSpeak = "说中文时要注意每个字的声调。"
    ),

    Exercise(
        id = "u182_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kosakata baru perlu diulang berkali-kali agar benar-benar hafal.",
        targetHanzi = "生词 需要 反复 复习 才 能 真正 记住 。",
        targetPinyin = "Shēngcí xūyào fǎnfù fùxí cái néng zhēnzhèng jìzhù .",
        wordChips = listOf("生词:Shēngcí", "需要:xūyào", "反复:fǎnfù", "复习:fùxí", "才:cái", "能:néng", "真正:zhēnzhèng", "记住:jìzhù", "。:."),
        correctAnswer = "生词,需要,反复,复习,才,能,真正,记住,。",
        audioToSpeak = "生词需要反复复习才能真正记住。"
    ),

    Exercise(
        id = "u182_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter berulang kali berpesan agar ia minum obat tepat waktu dan beristirahat.",
        targetHanzi = "医生 反复 叮嘱 他 要 按时 吃药 和 休息 。",
        targetPinyin = "Yīshēng fǎnfù dīngzhǔ tā yào ànshí chīyào hé xiūxi .",
        wordChips = listOf("医生:Yīshēng", "反复:fǎnfù", "叮嘱:dīngzhǔ", "他:tā", "要:yào", "按时:ànshí", "吃药:chīyào", "和:hé", "休息:xiūxi", "。:."),
        correctAnswer = "医生,反复,叮嘱,他,要,按时,吃药,和,休息,。",
        audioToSpeak = "医生反复叮嘱他要按时吃药和休息。"
    )
)

val bab182Stage2Part2Exercises = listOf(
    Exercise(
        id = "u182_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复制",
        targetPinyin = "fùzhì",
        targetTranslation = "menyalin",
        correctAnswer = "menyalin",
        audioToSpeak = "复制",
        pictureOptions = listOf(
            PictureOption("u182_s2_p2_opt1_1", "menyalin", "", R.drawable.art_edu_notebook, true),
            PictureOption("u182_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u182_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或是",
        targetPinyin = "huòshì",
        targetTranslation = "ataupun / atau",
        correctAnswer = "ataupun / atau",
        audioToSpeak = "或是",
        pictureOptions = listOf(
            PictureOption("u182_s2_p2_opt2_1", "ataupun / atau", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u182_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u182_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u182_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s2_p2_m3_1", "调", "diào", "memindahkan / nada"),
            MatchPairItem("u182_s2_p2_m3_2", "反复", "fǎnfù", "berulang kali"),
            MatchPairItem("u182_s2_p2_m3_3", "复制", "fùzhì", "menyalin"),
            MatchPairItem("u182_s2_p2_m3_4", "或是", "huòshì", "ataupun / atau")
        )
    ),

    Exercise(
        id = "u182_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalin",
        sentenceWithBlank = "复制 (________)",
        targetHanzi = "复制",
        targetPinyin = "fùzhì",
        correctAnswer = "fuzhi",
        keyboardKeys = listOf("f", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "复制"
    ),

    Exercise(
        id = "u182_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ataupun / atau",
        sentenceWithBlank = "或是 (________)",
        targetHanzi = "或是",
        targetPinyin = "huòshì",
        correctAnswer = "huoshi",
        keyboardKeys = listOf("h", "u", "o", "s", "i", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "或是"
    ),

    Exercise(
        id = "u182_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 可以 直接 复制 这 段 链接 发 给 朋友 。",
        targetPinyin = "Nǐ kěyǐ zhíjiē fùzhì zhè duàn liànjiē fā gěi péngyou .",
        targetTranslation = "Kamu bisa langsung menyalin tautan ini dan mengirimkannya ke teman.",
        correctAnswer = "Kamu bisa langsung menyalin tautan ini dan mengirimkannya ke teman.",
        audioToSpeak = "你可以直接复制这段链接发给朋友。",
        options = listOf(
            "Kamu bisa langsung menyalin tautan ini dan mengirimkannya ke teman.",
            "Kita bisa naik kereta ataupun naik bus ke kota sebelah.",
            "Nada lagu rakyat ini sangat mudah diingat.",
            "Ia berulang kali menanyakan alamat rumah sakit itu."
        )
    ),

    Exercise(
        id = "u182_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 通常 在家 看书 ， 或是 去 公园 散步 。",
        targetPinyin = "Zhōumò wǒ tōngcháng zàijiā kànshū , huòshì qù gōngyuán sànbù .",
        targetTranslation = "Akhir pekan saya biasanya membaca di rumah, ataupun jalan-jalan ke taman.",
        correctAnswer = "Akhir pekan saya biasanya membaca di rumah, ataupun jalan-jalan ke taman.",
        illustrationRes = 0,
        audioToSpeak = "周末我通常在家看书，或是去公园散步。",
        options = listOf(
            "Akhir pekan saya biasanya membaca di rumah, ataupun jalan-jalan ke taman.",
            "Jangan sekadar menyalin jawaban tanpa memahaminya.",
            "Ia dipindahkan ke kantor pusat awal tahun ini.",
            "Kami berdiskusi berulang kali sebelum mengambil keputusan."
        )
    ),

    Exercise(
        id = "u182_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya menyalin foto-foto ini ke dalam hard disk.",
        targetHanzi = "请 帮 我 把 这些 照片 复制 到 硬盘 里 。",
        targetPinyin = "Qǐng bāng wǒ bǎ zhèxiē zhàopiàn fùzhì dào yìngpán lǐ .",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "把:bǎ", "这些:zhèxiē", "照片:zhàopiàn", "复制:fùzhì", "到:dào", "硬盘:yìngpán", "里:lǐ", "。:."),
        correctAnswer = "请,帮,我,把,这些,照片,复制,到,硬盘,里,。",
        illustrationRes = 0,
        audioToSpeak = "请帮我把这些照片复制到硬盘里。"
    ),

    Exercise(
        id = "u182_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa mengirim email ataupun langsung menelepon saya.",
        targetHanzi = "你 可以 发 邮件 或是 直接 打 电话 联系 我 。",
        targetPinyin = "Nǐ kěyǐ fā yóujiàn huòshì zhíjiē dǎ diànhuà liánxì wǒ .",
        wordChips = listOf("你:Nǐ", "可以:kěyǐ", "发:fā", "邮件:yóujiàn", "或是:huòshì", "直接:zhíjiē", "打:dǎ", "电话:diànhuà", "联系:liánxì", "我:wǒ", "。:."),
        correctAnswer = "你,可以,发,邮件,或是,直接,打,电话,联系,我,。",
        audioToSpeak = "你可以发邮件或是直接打电话联系我。"
    ),

    Exercise(
        id = "u182_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pengalaman sukses bisa dijadikan referensi, tetapi tidak bisa disalin begitu saja.",
        targetHanzi = "成功 的 经验 可以 参考 ， 但 不能 简单 复制 。",
        targetPinyin = "Chénggōng de jīngyàn kěyǐ cānkǎo , dàn bùnéng jiǎndān fùzhì .",
        wordChips = listOf("成功:Chénggōng", "的:de", "经验:jīngyàn", "可以:kěyǐ", "参考:cānkǎo", "，:,", "但:dàn", "不能:bùnéng", "简单:jiǎndān", "复制:fùzhì", "。:."),
        correctAnswer = "成功,的,经验,可以,参考,，,但,不能,简单,复制,。",
        audioToSpeak = "成功的经验可以参考，但不能简单复制。"
    )
)
