package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab40Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (校长 -> kepala sekolah)
    Exercise(
        id = "u40_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        targetTranslation = "kepala sekolah",
        correctAnswer = "kepala sekolah",
        audioToSpeak = "校长",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_opt1", "kepala sekolah", "", R.drawable.art_person_guru, true),
            PictureOption("u40_s2_p1_opt2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s2_p1_opt3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u40_s2_p1_opt4", "buku", "", R.drawable.art_edu_notebook, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kepala sekolah berpidato di upacara.)
    Exercise(
        id = "u40_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada upacara pembukaan kepala sekolah menyampaikan pidato.",
        targetHanzi = "开学 典礼 上 校长 发表 讲话 。",
        targetPinyin = "Kāixué diǎnlǐ shang xiàozhǎng fābiǎo jiǎnghuà .",
        wordChips = listOf("开学:kāixué", "典礼:diǎnlǐ", "上:shang", "校长:xiàozhǎng", "发表:fābiǎo", "讲话:jiǎnghuà", "。:."),
        correctAnswer = "开学,典礼,上,校长,发表,讲话,。",
        audioToSpeak = "开学典礼上校长发表了热情洋溢的讲话。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kepala Sekolah & Buku Paket)
    Exercise(
        id = "u40_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p1_m1", "校长", "xiàozhǎng", "kepala sekolah"),
            MatchPairItem("u40_s2_p1_m2", "课本", "kèběn", "buku paket"),
            MatchPairItem("u40_s2_p1_m3", "讲话", "jiǎnghuà", "berbicara / pidato"),
            MatchPairItem("u40_s2_p1_m4", "语文", "yǔwén", "pelajaran bahasa")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kepala sekolah -> xiàozhǎng)
    Exercise(
        id = "u40_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala sekolah",
        sentenceWithBlank = "校长 (________)",
        targetHanzi = "校长",
        targetPinyin = "xiàozhǎng",
        correctAnswer = "xiaozhang",
        keyboardKeys = listOf("x", "i", "a", "o", "z", "h", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "校长"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Murid-murid tolong buka buku pelajaran bahasa.",
        targetHanzi = "请 同学 们 打开 语文 课本 。",
        targetPinyin = "Qǐng tóngxué men dǎkāi yǔwén kèběn .",
        wordChips = listOf("请:qǐng", "同学:tóngxué", "们:men", "打开:dǎkāi", "语文:yǔwén", "课本:kèběn", "。:."),
        correctAnswer = "请,同学,们,打开,语文,课本,。",
        illustrationRes = 0,
        audioToSpeak = "请同学们打开语文课本翻到第二十八页。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校长 非常 关心 同学 们 的 学习 。",
        targetPinyin = "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .",
        targetTranslation = "Kepala sekolah sangat peduli pada belajar para murid.",
        correctAnswer = "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .\n校长 非常 关心 同学 们 的 学习 。",
        options = listOf(
            "Xiàozhǎng fēicháng guānxīn tóngxué men de xuéxí .\n校长 非常 关心 同学 们 的 学习 。",
            "Lǎoshī fēicháng guānxīn tóngxué men de shēnghuó .\n老师 非常 关心 同学 们 的 生活 。",
            "Fùmǔ fēicháng guānxīn háizi men de jiànkāng .\n父母 非常 关心 孩子 们 的 健康 。"
        ),
        audioToSpeak = "校长非常关心同学们的学习。"
    ),

    // 7. Soal 7: Pilihan Gambar (课本 -> buku paket)
    Exercise(
        id = "u40_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课本",
        targetPinyin = "kèběn",
        targetTranslation = "buku paket",
        correctAnswer = "buku paket",
        audioToSpeak = "课本",
        pictureOptions = listOf(
            PictureOption("u40_s2_p1_opt7_1", "buku paket", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s2_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s2_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s2_p1_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (buku paket -> kèběn)
    Exercise(
        id = "u40_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku pelajaran",
        sentenceWithBlank = "课本 (________)",
        targetHanzi = "课本",
        targetPinyin = "kèběn",
        correctAnswer = "keben",
        keyboardKeys = listOf("k", "e", "b", "n", "a", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "课本"
    ),

    // 9. Soal 9: Susun Kalimat (Isi buku paket baru ini sangat kaya.)
    Exercise(
        id = "u40_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Isi buku pelajaran baru ini sangat kaya dan beragam.",
        targetHanzi = "这 本 新 课本 内容 很 丰富 。",
        targetPinyin = "Zhè běn xīn kèběn nèiróng hěn fēngfù .",
        wordChips = listOf("这:zhè", "本:běn", "新:xīn", "课本:kèběn", "内容:nèiróng", "很:hěn", "丰富:fēngfù", "。:."),
        correctAnswer = "这,本,新,课本,内容,很,丰富,。",
        audioToSpeak = "这本新课本内容很丰富。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kepala Sekolah & Buku)
    Exercise(
        id = "u40_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p1_m10_1", "校长", "xiàozhǎng", "kepala sekolah"),
            MatchPairItem("u40_s2_p1_m10_2", "课本", "kèběn", "buku paket"),
            MatchPairItem("u40_s2_p1_m3", "内容", "nèiróng", "isi / materi"),
            MatchPairItem("u40_s2_p1_m4", "丰富", "fēngfù", "beragam")
        )
    )
)

val bab40Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (课文 -> teks bacaan)
    Exercise(
        id = "u40_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课文",
        targetPinyin = "kèwén",
        targetTranslation = "teks bacaan",
        correctAnswer = "teks bacaan",
        audioToSpeak = "课文",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_opt1", "teks bacaan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s2_p2_opt2", "papan tulis", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s2_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s2_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Teks bacaan menceritakan kisah persahabatan.)
    Exercise(
        id = "u40_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teks pelajaran ini menceritakan kisah persahabatan.",
        targetHanzi = "这 篇 课文 讲述 友谊 的 故事 。",
        targetPinyin = "Zhè piān kèwén jiǎngshù yǒuyì de gùshi .",
        wordChips = listOf("这:zhè", "篇:piān", "课文:kèwén", "讲述:jiǎngshù", "友谊:yǒuyì", "的:de", "故事:gùshi", "。:."),
        correctAnswer = "这,篇,课文,讲述,友谊,的,故事,。",
        audioToSpeak = "这篇课文生动地讲述了一个关于友谊的故事。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Teks & Semester)
    Exercise(
        id = "u40_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p2_m1", "课文", "kèwén", "teks bacaan"),
            MatchPairItem("u40_s2_p2_m2", "学期", "xuéqī", "semester"),
            MatchPairItem("u40_s2_p2_m3", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u40_s2_p2_m4", "计划", "jìhuà", "rencana")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (teks -> kèwén)
    Exercise(
        id = "u40_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teks bacaan",
        sentenceWithBlank = "课文 (________)",
        targetHanzi = "课文",
        targetPinyin = "kèwén",
        correctAnswer = "kewen",
        keyboardKeys = listOf("k", "e", "w", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "课文"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester baru semua membuat rencana belajar.",
        targetHanzi = "新 学期 大家 制定 了 学习 计划 。",
        targetPinyin = "Xīn xuéqī dàjiā zhìdìng le xuéxí jìhuà .",
        wordChips = listOf("新:xīn", "学期:xuéqī", "大家:dàjiā", "制定:zhìdìng", "了:le", "学习:xuéxí", "计划:jìhuà", "。:."),
        correctAnswer = "新,学期,大家,制定,了,学习,计划,。",
        illustrationRes = 0,
        audioToSpeak = "新学期伊始，大家都要制定清晰的学习计划。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 让 我们 大声 朗读 这 篇 课文 。",
        targetPinyin = "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .",
        targetTranslation = "Guru meminta kami membaca lantang teks bacaan ini.",
        correctAnswer = "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .\n老师 让 我们 大声 朗读 这 篇 课文 。",
        options = listOf(
            "Lǎoshī ràng wǒmen dàshēng lǎngdú zhè piān kèwén .\n老师 让 我们 大声 朗读 这 篇 课文 。",
            "Lǎoshī ràng wǒmen rènzhēn bèisòng zhè shǒu gǔshī .\n老师 让 我们 认真 背诵 这 首 古诗 。",
            "Lǎoshī ràng wǒmen zǐxì chāoxiě zhè gè jùzi .\n老师 让 我们 仔细 抄写 这 个 句子 。"
        ),
        audioToSpeak = "老师让我们大声朗读这篇课文。"
    ),

    // 7. Soal 7: Pilihan Gambar (学期 -> semester)
    Exercise(
        id = "u40_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        targetTranslation = "semester",
        correctAnswer = "semester",
        audioToSpeak = "学期",
        pictureOptions = listOf(
            PictureOption("u40_s2_p2_opt7_1", "semester", "", R.drawable.art_edu_school, true),
            PictureOption("u40_s2_p2_opt7_2", "buku", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s2_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u40_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (semester -> xuéqī)
    Exercise(
        id = "u40_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semester",
        sentenceWithBlank = "学期 (________)",
        targetHanzi = "学期",
        targetPinyin = "xuéqī",
        correctAnswer = "xueqi",
        keyboardKeys = listOf("x", "u", "e", "q", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "学期"
    ),

    // 9. Soal 9: Susun Kalimat (Semester ini kami belajar banyak hanzi.)
    Exercise(
        id = "u40_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semester ini kami belajar banyak karakter Hanzi baru.",
        targetHanzi = "这个 学期 我们 学 了 很多 新 汉字 。",
        targetPinyin = "Zhège xuéqī wǒmen xué le hěnduō xīn Hànzì .",
        wordChips = listOf("这个:zhège", "学期:xuéqī", "我们:wǒmen", "学:xué", "了:le", "很多:hěnduō", "新:xīn", "汉字:Hànzì", "。:."),
        correctAnswer = "这个,学期,我们,学,了,很多,新,汉字,。",
        audioToSpeak = "这个学期我们学了很多新汉字。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Teks & Semester)
    Exercise(
        id = "u40_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s2_p2_m10_1", "课文", "kèwén", "teks bacaan"),
            MatchPairItem("u40_s2_p2_m10_2", "学期", "xuéqī", "semester"),
            MatchPairItem("u40_s2_p2_m3", "朗读", "lǎngdú", "membaca lantang"),
            MatchPairItem("u40_s2_p2_m4", "汉字", "Hànzì", "karakter Hanzi")
        )
    )
)
