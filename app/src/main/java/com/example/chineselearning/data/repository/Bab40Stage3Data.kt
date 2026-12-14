package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab40Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (纸 -> kertas)
    Exercise(
        id = "u40_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纸",
        targetPinyin = "zhǐ",
        targetTranslation = "kertas",
        correctAnswer = "kertas",
        audioToSpeak = "纸",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_opt1", "kertas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s3_p1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s3_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di atas meja ada selembar kertas putih.)
    Exercise(
        id = "u40_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada selembar kertas putih bersih.",
        targetHanzi = "桌 上 放 着 一 张 白 纸 。",
        targetPinyin = "Zhuō shang fàng zhe yì zhāng bái zhǐ .",
        wordChips = listOf("桌:zhuō", "上:shang", "放:fàng", "着:zhe", "一:yì", "张:zhāng", "白:bái", "纸:zhǐ", "。:."),
        correctAnswer = "桌,上,放,着,一,张,白,纸,。",
        audioToSpeak = "桌上放着一张白纸。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kertas & Catatan)
    Exercise(
        id = "u40_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p1_m1", "纸", "zhǐ", "kertas"),
            MatchPairItem("u40_s3_p1_m2", "笔记", "bǐjì", "catatan ringkas"),
            MatchPairItem("u40_s3_p1_m3", "白纸", "báizhǐ", "kertas putih"),
            MatchPairItem("u40_s3_p1_m4", "工整", "gōngzhěng", "rapi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kertas -> zhǐ)
    Exercise(
        id = "u40_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kertas",
        sentenceWithBlank = "纸 (________)",
        targetHanzi = "纸",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "纸"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Catatan di kelasnya sangat rapi.",
        targetHanzi = "他 上课 记 的 笔记 非常 工整 。",
        targetPinyin = "Tā shàngkè jì de bǐjì fēicháng gōngzhěng .",
        wordChips = listOf("他:tā", "上课:shàngkè", "记:jì", "的:de", "笔记:bǐjì", "非常:fēicháng", "工整:gōngzhěng", "。:."),
        correctAnswer = "他,上课,记,的,笔记,非常,工整,。",
        illustrationRes = 0,
        audioToSpeak = "他在课堂上记下的笔记非常工整详尽。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 这 张 纸 上 写 名字 。",
        targetPinyin = "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .",
        targetTranslation = "Tolong tuliskan nama di atas kertas ini.",
        correctAnswer = "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .\n请 在 这 张 纸 上 写 名字 。",
        options = listOf(
            "Qǐng zài zhè zhāng zhǐ shang xiě míngzi .\n请 在 这 张 纸 上 写 名字 。",
            "Qǐng zài nà běn cè shang qiān xìngmíng .\n请 在 那 本 册 上 签 姓名 。",
            "Qǐng zài zhè zhāng biǎo shang tián diànhuà .\n请 在 这 张 表 上 填 电话 。"
        ),
        audioToSpeak = "请在这张纸上写名字。"
    ),

    // 7. Soal 7: Pilihan Gambar (笔记 -> catatan)
    Exercise(
        id = "u40_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记",
        targetPinyin = "bǐjì",
        targetTranslation = "catatan",
        correctAnswer = "catatan",
        audioToSpeak = "笔记",
        pictureOptions = listOf(
            PictureOption("u40_s3_p1_opt7_1", "catatan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s3_p1_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (catatan -> bǐjì)
    Exercise(
        id = "u40_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "catatan ringkas",
        sentenceWithBlank = "笔记 (________)",
        targetHanzi = "笔记",
        targetPinyin = "bǐjì",
        correctAnswer = "biji",
        keyboardKeys = listOf("b", "i", "j", "a", "e", "o", "u", "d", "g", "h", "l", "m"),
        audioToSpeak = "笔记"
    ),

    // 9. Soal 9: Susun Kalimat (Mengulang catatan memperkuat ingatan.)
    Exercise(
        id = "u40_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengulang catatan kelas dapat menguatkan ingatan.",
        targetHanzi = "复习 课堂 笔记 能 巩固 记忆 。",
        targetPinyin = "Fùxí kètáng bǐjì néng gǒnggù jìyì .",
        wordChips = listOf("复习:fùxí", "课堂:kètáng", "笔记:bǐjì", "能:néng", "巩固:gǒnggù", "记忆:jìyì", "。:."),
        correctAnswer = "复习,课堂,笔记,能,巩固,记忆,。",
        audioToSpeak = "复习课堂笔记能巩固记忆。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kertas & Catatan)
    Exercise(
        id = "u40_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p1_m10_1", "纸", "zhǐ", "kertas"),
            MatchPairItem("u40_s3_p1_m10_2", "笔记", "bǐjì", "catatan"),
            MatchPairItem("u40_s3_p1_m3", "复习", "fùxí", "mengulang"),
            MatchPairItem("u40_s3_p1_m4", "写名字", "xiě míngzi", "menulis nama")
        )
    )
)

val bab40Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (笔记本 -> buku catatan)
    Exercise(
        id = "u40_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        targetTranslation = "buku catatan",
        correctAnswer = "buku catatan",
        audioToSpeak = "笔记本",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s3_p2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s3_p2_opt3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s3_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Saya mencatat ide di buku catatan.)
    Exercise(
        id = "u40_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mencatat ide di buku catatan.",
        targetHanzi = "我 在 笔记本 上 记录 想法 。",
        targetPinyin = "Wǒ zài bǐjìběn shang jìlù xiǎngfǎ .",
        wordChips = listOf("我:wǒ", "在:zài", "笔记本:bǐjìběn", "上:shang", "记录:jìlù", "想法:xiǎngfǎ", "。:."),
        correctAnswer = "我,在,笔记本,上,记录,想法,。",
        audioToSpeak = "我习惯在随身带的笔记本上记录灵感。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Buku Catatan & Pensil)
    Exercise(
        id = "u40_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p2_m1", "笔记本", "bǐjìběn", "buku catatan"),
            MatchPairItem("u40_s3_p2_m2", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u40_s3_p2_m3", "灵感", "línggǎn", "inspirasi"),
            MatchPairItem("u40_s3_p2_m4", "答题", "dātí", "menjawab soal")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (buku catatan -> bǐjìběn)
    Exercise(
        id = "u40_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buku catatan",
        sentenceWithBlank = "笔记本 (________)",
        targetHanzi = "笔记本",
        targetPinyin = "bǐjìběn",
        correctAnswer = "bijiben",
        keyboardKeys = listOf("b", "i", "j", "e", "n", "a", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "笔记本"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ujian menjawab soal harus menggunakan pensil 2B.",
        targetHanzi = "考试 答题 必须 用 2B 铅笔 。",
        targetPinyin = "Kǎoshì dātí bìxū yòng 2B qiānbǐ .",
        wordChips = listOf("考试:kǎoshì", "答题:dātí", "必须:bìxū", "用:yòng", "2B:2B", "铅笔:qiānbǐ", "。:."),
        correctAnswer = "考试,答题,必须,用,2B,铅笔,。",
        illustrationRes = 0,
        audioToSpeak = "做选择题答题卡必须使用标准的2B铅笔填涂。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 笔记本 的 封皮 很 漂亮 。",
        targetPinyin = "Zhè gè bǐjìběn de fēngpí hěn piàoliang .",
        targetTranslation = "Sampul buku catatan ini sangat indah.",
        correctAnswer = "Zhè gè bǐjìběn de fēngpí hěn piàoliang .\n这 个 笔记本 的 封皮 很 漂亮 。",
        options = listOf(
            "Zhè gè bǐjìběn de fēngpí hěn piàoliang .\n这 个 笔记本 的 封皮 很 漂亮 。",
            "Nà zhī gāngbǐ de bǐjiān hěn shùnhuá .\n那 支 钢笔 的 笔尖 很 顺滑 。",
            "Zhè kuài xiàngpí de zhìdì hěn róuruǎn .\n这 块 橡皮 的 质地 很 柔软 。"
        ),
        audioToSpeak = "这个笔记本的封皮很漂亮。"
    ),

    // 7. Soal 7: Pilihan Gambar (铅笔 -> pensil)
    Exercise(
        id = "u40_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铅笔",
        targetPinyin = "qiānbǐ",
        targetTranslation = "pensil",
        correctAnswer = "pensil",
        audioToSpeak = "铅笔",
        pictureOptions = listOf(
            PictureOption("u40_s3_p2_opt7_1", "pensil", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u40_s3_p2_opt7_2", "buku", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s3_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u40_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pensil -> qiānbǐ)
    Exercise(
        id = "u40_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pensil",
        sentenceWithBlank = "铅笔 (________)",
        targetHanzi = "铅笔",
        targetPinyin = "qiānbǐ",
        correctAnswer = "qianbi",
        keyboardKeys = listOf("q", "i", "a", "n", "b", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "铅笔"
    ),

    // 9. Soal 9: Susun Kalimat (Adik memakai pensil warna menggambar bunga.)
    Exercise(
        id = "u40_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik memakai pensil warna menggambar sekuntum bunga.",
        targetHanzi = "弟弟 用 彩色 铅笔 画 了 一 朵 花 。",
        targetPinyin = "Dìdi yòng cǎisè qiānbǐ huà le yì duǒ huā .",
        wordChips = listOf("弟弟:dìdi", "用:yòng", "彩色:cǎisè", "铅笔:qiānbǐ", "画:huà", "了:le", "一:yì", "朵:duǒ", "花:huā", "。:."),
        correctAnswer = "弟弟,用,彩色,铅笔,画,了,一,朵,花,。",
        audioToSpeak = "弟弟用彩色铅笔画了一朵花。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Buku Catatan & Pensil)
    Exercise(
        id = "u40_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s3_p2_m10_1", "笔记本", "bǐjìběn", "buku catatan"),
            MatchPairItem("u40_s3_p2_m10_2", "铅笔", "qiānbǐ", "pensil"),
            MatchPairItem("u40_s3_p2_m3", "画花", "huàhuā", "gambar bunga"),
            MatchPairItem("u40_s3_p2_m4", "彩色", "cǎisè", "warna-warni")
        )
    )
)
