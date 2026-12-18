package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 63: Membaca, Menulis & Literasi Bahasa - STAGE 4
// =========================================================================

val bab63Stage4Part1Exercises = listOf(
    Exercise(
        id = "u63_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文章",
        targetPinyin = "wénzhāng",
        targetTranslation = "artikel / esai",
        correctAnswer = "artikel / esai",
        audioToSpeak = "文章",
        pictureOptions = listOf(
            PictureOption("u63_s4_p1_opt1_1", "artikel / esai", "", R.drawable.art_edu_notebook, true),
            PictureOption("u63_s4_p1_opt1_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u63_s4_p1_opt1_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u63_s4_p1_opt1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u63_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Struktur artikel ini jelas dan gagasan utamanya menonjol.",
        targetHanzi = "这篇 文章 结构 清楚 观点 十分 明确",
        targetPinyin = "Zhèpiān wénzhāng jiégòu qīngchu guāndiǎn shífēn míngquè",
        wordChips = listOf("这篇:Zhèpiān", "文章:wénzhāng", "结构:jiégòu", "清楚:qīngchu", "观点:guāndiǎn", "十分:shífēn", "明确:míngquè"),
        correctAnswer = "这篇,文章,结构,清楚,观点,十分,明确",
        audioToSpeak = "这篇文章结构清楚，观点十分明确。"
    ),

    Exercise(
        id = "u63_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s4_p1_m3_1", "文章", "wénzhāng", "artikel / esai"),
            MatchPairItem("u63_s4_p1_m3_2", "文字", "wénzì", "aksara / tulisan"),
            MatchPairItem("u63_s4_p1_m3_3", "结构", "jiégòu", "struktur"),
            MatchPairItem("u63_s4_p1_m3_4", "历史", "lìshǐ", "sejarah")
        )
    ),

    Exercise(
        id = "u63_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "artikel / esai",
        sentenceWithBlank = "文章 (________)",
        targetHanzi = "文章",
        targetPinyin = "wénzhāng",
        correctAnswer = "wenzhang",
        keyboardKeys = listOf("w", "e", "n", "z", "h", "a", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "文章"
    ),

    Exercise(
        id = "u63_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aksara Tionghoa adalah salah satu tulisan tertua di dunia.",
        targetHanzi = "汉字 是 世界上 最 古老 的 文字 之一",
        targetPinyin = "Hànzì shì shìjièshang zuì gǔlǎo de wénzì zhīyī",
        wordChips = listOf("汉字:Hànzì", "是:shì", "世界上:shìjièshang", "最:zuì", "古老:gǔlǎo", "的:de", "文字:wénzì", "之一:zhīyī"),
        correctAnswer = "汉字,是,世界上,最,古老,的,文字,之一",
        illustrationRes = 0,
        audioToSpeak = "汉字是世界上最古老的文字之一。"
    ),

    Exercise(
        id = "u63_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这篇 文章 的 第二段 再 修改 一下 。",
        targetPinyin = "Qǐng bǎ zhèpiān wénzhāng de dì-èrduàn zài xiūgǎi yíxià .",
        targetTranslation = "Tolong sunting kembali paragraf kedua dari artikel ini.",
        correctAnswer = "Qǐng bǎ zhèpiān wénzhāng de dì-èrduàn zài xiūgǎi yíxià .\n请 把 这篇 文章 的 第二段 再 修改 一下 。",
        options = listOf(
            "Qǐng bǎ zhèpiān wénzhāng de dì-èrduàn zài xiūgǎi yíxià .\n请 把 这篇 文章 的 第二段 再 修改 一下 。",
            "Qǐng bǎ zhètào fángjiān de chuānghu zài cāshì yíxià .\n请 把 这套 房间 的 窗户 再 擦拭 一下 。",
            "Qǐng bǎ zhèwǎn tāngmiàn de wèidào zài pǐncháng yíxià .\n请 把 这碗 汤面 的 味道 再 品尝 一下 。"
        ),
        audioToSpeak = "请把这篇文章的第二段再修改一下。"
    ),

    Exercise(
        id = "u63_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文字",
        targetPinyin = "wénzì",
        targetTranslation = "aksara / tulisan",
        correctAnswer = "aksara / tulisan",
        audioToSpeak = "文字",
        pictureOptions = listOf(
            PictureOption("u63_s4_p1_opt7_1", "aksara / tulisan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u63_s4_p1_opt7_3", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u63_s4_p1_opt7_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u63_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "aksara / tulisan",
        sentenceWithBlank = "文字 (________)",
        targetHanzi = "文字",
        targetPinyin = "wénzì",
        correctAnswer = "wenzi",
        keyboardKeys = listOf("w", "e", "n", "z", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "文字"
    ),

    Exercise(
        id = "u63_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tulisan yang indah dapat menyentuh hati pembaca.",
        targetHanzi = "优美 的 文字 往往 能 打动 读者 的 心",
        targetPinyin = "Yōuměi de wénzì wǎngwǎng néng dǎdòng dúzhě de xīn",
        wordChips = listOf("优美:Yōuměi", "的:de", "文字:wénzì", "往往:wǎngwǎng", "能:néng", "打动:dǎdòng", "读者:dúzhě", "的:de", "心:xīn"),
        correctAnswer = "优美,的,文字,往往,能,打动,读者,的,心",
        audioToSpeak = "优美的文字往往能打动读者的心。"
    ),

    Exercise(
        id = "u63_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s4_p1_m10_1", "文章", "wénzhāng", "artikel / esai"),
            MatchPairItem("u63_s4_p1_m10_2", "文字", "wénzì", "aksara / tulisan"),
            MatchPairItem("u63_s4_p1_m10_3", "修改", "xiūgǎi", "menyunting"),
            MatchPairItem("u63_s4_p1_m10_4", "优美", "yōuměi", "indah / elegan")
        )
    )
)

val bab63Stage4Part2Exercises = listOf(
    Exercise(
        id = "u63_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语法",
        targetPinyin = "yǔfǎ",
        targetTranslation = "tata bahasa",
        correctAnswer = "tata bahasa",
        audioToSpeak = "语法",
        pictureOptions = listOf(
            PictureOption("u63_s4_p2_opt1_1", "tata bahasa", "", R.drawable.art_edu_classroom, true),
            PictureOption("u63_s4_p2_opt1_2", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u63_s4_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u63_s4_p2_opt1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u63_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar tata bahasa dengan baik membantu menulis kalimat tepat.",
        targetHanzi = "学好 语法 有助于 我们 写出 准确 的 句子",
        targetPinyin = "Xuéhǎo yǔfǎ yǒuzhùyú wǒmen xiěchū zhǔnquè de jùzi",
        wordChips = listOf("学好:Xuéhǎo", "语法:yǔfǎ", "有助于:yǒuzhùyú", "我们:wǒmen", "写出:xiěchū", "准确:zhǔnquè", "的:de", "句子:jùzi"),
        correctAnswer = "学好,语法,有助于,我们,写出,准确,的,句子",
        audioToSpeak = "学好语法有助于我们写出准确的句子。"
    ),

    Exercise(
        id = "u63_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s4_p2_m3_1", "语法", "yǔfǎ", "tata bahasa"),
            MatchPairItem("u63_s4_p2_m3_2", "阅读", "yuèdú", "membaca"),
            MatchPairItem("u63_s4_p2_m3_3", "句子", "jùzi", "kalimat"),
            MatchPairItem("u63_s4_p2_m3_4", "习惯", "xíguàn", "kebiasaan")
        )
    ),

    Exercise(
        id = "u63_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tata bahasa",
        sentenceWithBlank = "语法 (________)",
        targetHanzi = "语法",
        targetPinyin = "yǔfǎ",
        correctAnswer = "yufa",
        keyboardKeys = listOf("y", "u", "f", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "语法"
    ),

    Exercise(
        id = "u63_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membiasakan membaca setiap hari dapat memperluas wawasan.",
        targetHanzi = "养成 每天 阅读 的 好 习惯 能 开阔 眼界",
        targetPinyin = "Yǎngchéng měitiān yuèdú de hǎo xíguàn néng kāikuò yǎnjiè",
        wordChips = listOf("养成:Yǎngchéng", "每天:měitiān", "阅读:yuèdú", "的:de", "好:hǎo", "习惯:xíguàn", "能:néng", "开阔:kāikuò", "眼界:yǎnjiè"),
        correctAnswer = "养成,每天,阅读,的,好,习惯,能,开阔,眼界",
        illustrationRes = 0,
        audioToSpeak = "养成每天阅读的好习惯能开阔眼界。"
    ),

    Exercise(
        id = "u63_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 中文 阅读 速度 提高 得 非常 快 。",
        targetPinyin = "Tā de Zhōngwén yuèdú sùdù tígāo de fēicháng kuài .",
        targetTranslation = "Kecepatan membaca bahasa Mandarinnya meningkat sangat pesat.",
        correctAnswer = "Tā de Zhōngwén yuèdú sùdù tígāo de fēicháng kuài .\n她 的 中文 阅读 速度 提高 得 非常 快 。",
        options = listOf(
            "Tā de Zhōngwén yuèdú sùdù tígāo de fēicháng kuài .\n她 的 中文 阅读 速度 提高 得 非常 快 。",
            "Tā de zǎochen pǎobù jùlí yáncháng de fēicháng duō .\n她 的 早晨 跑步 距离 延长 得 非常 多 。",
            "Tā de chúfáng zuòcài jìshù jìnbù de fēicháng dà .\n她 的 厨房 做菜 技术 进步 得 非常 大 。"
        ),
        audioToSpeak = "她的中文阅读速度提高得非常快。"
    ),

    Exercise(
        id = "u63_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阅读",
        targetPinyin = "yuèdú",
        targetTranslation = "membaca",
        correctAnswer = "membaca",
        audioToSpeak = "阅读",
        pictureOptions = listOf(
            PictureOption("u63_s4_p2_opt7_1", "membaca", "", R.drawable.art_edu_study, true),
            PictureOption("u63_s4_p2_opt7_2", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u63_s4_p2_opt7_3", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u63_s4_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u63_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca",
        sentenceWithBlank = "阅读 (________)",
        targetHanzi = "阅读",
        targetPinyin = "yuèdú",
        correctAnswer = "yuedu",
        keyboardKeys = listOf("y", "u", "e", "d", "a", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "阅读"
    ),

    Exercise(
        id = "u63_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Poin tata bahasa ini sering muncul dalam ujian.",
        targetHanzi = "这个 语法 重点 经常 在 考试 中 出现",
        targetPinyin = "Zhège yǔfǎ zhòngdiǎn jīngcháng zài kǎoshì zhōng chūxiàn",
        wordChips = listOf("这个:Zhège", "语法:yǔfǎ", "重点:zhòngdiǎn", "经常:jīngcháng", "在:zài", "考试:kǎoshì", "中:zhōng", "出现:chūxiàn"),
        correctAnswer = "这个,语法,重点,经常,在,考试,中,出现",
        audioToSpeak = "这个语法重点经常在考试中出现。"
    ),

    Exercise(
        id = "u63_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s4_p2_m10_1", "文章", "wénzhāng", "artikel / esai"),
            MatchPairItem("u63_s4_p2_m10_2", "文字", "wénzì", "aksara / tulisan"),
            MatchPairItem("u63_s4_p2_m10_3", "语法", "yǔfǎ", "tata bahasa"),
            MatchPairItem("u63_s4_p2_m10_4", "阅读", "yuèdú", "membaca")
        )
    )
)
