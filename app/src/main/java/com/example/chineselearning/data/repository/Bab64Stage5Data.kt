package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 64: Keterampilan, Bakat & Pertumbuhan Diri - STAGE 5
// =========================================================================

val bab64Stage5Part1Exercises = listOf(
    Exercise(
        id = "u64_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听力",
        targetPinyin = "tīnglì",
        targetTranslation = "kemampuan menyimak",
        correctAnswer = "kemampuan menyimak",
        audioToSpeak = "听力",
        pictureOptions = listOf(
            PictureOption("u64_s5_p1_opt1_1", "kemampuan menyimak", "", R.drawable.art_body_ear, true),
            PictureOption("u64_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u64_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u64_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u64_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengarkan rekaman Mandarin tiap hari meningkatkan kemampuan menyimak.",
        targetHanzi = "每天 听 中文 录音 可以 快速 提高 听力",
        targetPinyin = "Měitiān tīng Zhōngwén lùyīn kěyǐ kuàisù tígāo tīnglì",
        wordChips = listOf("每天:Měitiān", "听:tīng", "中文:Zhōngwén", "录音:lùyīn", "可以:kěyǐ", "快速:kuàisù", "提高:tígāo", "听力:tīnglì"),
        correctAnswer = "每天,听,中文,录音,可以,快速,提高,听力",
        audioToSpeak = "每天听中文录音可以快速提高听力。"
    ),

    Exercise(
        id = "u64_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s5_p1_m3_1", "听力", "tīnglì", "kemampuan menyimak"),
            MatchPairItem("u64_s5_p1_m3_2", "无法", "wúfǎ", "tidak mampu / tak bisa"),
            MatchPairItem("u64_s5_p1_m3_3", "录音", "lùyīn", "rekaman audio"),
            MatchPairItem("u64_s5_p1_m3_4", "参加", "cānjiā", "mengikuti")
        )
    ),

    Exercise(
        id = "u64_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemampuan menyimak",
        sentenceWithBlank = "听力 (________)",
        targetHanzi = "听力",
        targetPinyin = "tīnglì",
        correctAnswer = "tingli",
        keyboardKeys = listOf("t", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "听力"
    ),

    Exercise(
        id = "u64_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena cuaca hujan deras pesawat tidak dapat lepas landas tepat waktu.",
        targetHanzi = "因为 下 大雨 飞机 无法 按时 起飞",
        targetPinyin = "Yīnwèi xià dàyǔ fēijī wúfǎ ànshí qǐfēi",
        wordChips = listOf("因为:Yīnwèi", "下:xià", "大雨:dàyǔ", "飞机:fēijī", "无法:wúfǎ", "按时:ànshí", "起飞:qǐfēi"),
        correctAnswer = "因为,下,大雨,飞机,无法,按时,起飞",
        illustrationRes = 0,
        audioToSpeak = "因为下大雨，飞机无法按时起飞。"
    ),

    Exercise(
        id = "u64_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 汉语 听力 考试 成绩 达到 了 满分 。",
        targetPinyin = "Tā de Hànyǔ tīnglì kǎoshì chéngjì dádào le mǎnfēn .",
        targetTranslation = "Nilai ujian menyimak bahasa Mandarinnya mencapai skor sempurna.",
        correctAnswer = "Tā de Hànyǔ tīnglì kǎoshì chéngjì dádào le mǎnfēn .\n她 的 汉语 听力 考试 成绩 达到 了 满分 。",
        options = listOf(
            "Tā de Hànyǔ tīnglì kǎoshì chéngjì dádào le mǎnfēn .\n她 的 汉语 听力 考试 成绩 达到 了 满分 。",
            "Tā de xiàoyuán chángpǎo bǐsài jùlí dádào le zhōngdiǎn .\n她 的 校园 长跑 比赛 距离 达到 了 终点 。",
            "Tā de gèrén huìhuà zuòpǐn shùliàng dádào le bǎifú .\n她 的 个人 绘画 作品 数量 达到 了 百幅 。"
        ),
        audioToSpeak = "她的汉语听力考试成绩达到了满分。"
    ),

    Exercise(
        id = "u64_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无法",
        targetPinyin = "wúfǎ",
        targetTranslation = "tidak mampu",
        correctAnswer = "tidak mampu",
        audioToSpeak = "无法",
        pictureOptions = listOf(
            PictureOption("u64_s5_p1_opt7_1", "tidak mampu", "", R.drawable.art_weather_cold, true),
            PictureOption("u64_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u64_s5_p1_opt7_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u64_s5_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u64_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak mampu / tak dapat",
        sentenceWithBlank = "无法 (________)",
        targetHanzi = "无法",
        targetPinyin = "wúfǎ",
        correctAnswer = "wufa",
        keyboardKeys = listOf("w", "u", "f", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "无法"
    ),

    Exercise(
        id = "u64_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah mendadak ini sementara tidak dapat segera diselesaikan.",
        targetHanzi = "这个 突然 出现 的 问题 暂时 无法 解决",
        targetPinyin = "Zhège tūrán chūxiàn de wèntí zànshí wúfǎ jiějué",
        wordChips = listOf("这个:Zhège", "突然:tūrán", "出现:chūxiàn", "的:de", "问题:wèntí", "暂时:zànshí", "无法:wúfǎ", "解决:jiějué"),
        correctAnswer = "这个,突然,出现,的,问题,暂时,无法,解决",
        audioToSpeak = "这个突然出现的问题暂时无法解决。"
    ),

    Exercise(
        id = "u64_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s5_p1_m10_1", "听力", "tīnglì", "kemampuan menyimak"),
            MatchPairItem("u64_s5_p1_m10_2", "无法", "wúfǎ", "tidak mampu"),
            MatchPairItem("u64_s5_p1_m10_3", "起飞", "qǐfēi", "lepas landas"),
            MatchPairItem("u64_s5_p1_m10_4", "满分", "mǎnfēn", "nilai sempurna")
        )
    )
)

val bab64Stage5Part2Exercises = listOf(
    Exercise(
        id = "u64_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养成",
        targetPinyin = "yǎngchéng",
        targetTranslation = "membentuk kebiasaan",
        correctAnswer = "membentuk kebiasaan",
        audioToSpeak = "养成",
        pictureOptions = listOf(
            PictureOption("u64_s5_p2_opt1_1", "membentuk kebiasaan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u64_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u64_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u64_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak kecil harus membentuk kebiasaan baik tidur dan bangun pagi.",
        targetHanzi = "从小 要 养成 早睡 早起 的 好 习惯",
        targetPinyin = "Cóngxiǎo yào yǎngchéng zǎoshuì zǎoqǐ de hǎo xíguàn",
        wordChips = listOf("从小:Cóngxiǎo", "要:yào", "养成:yǎngchéng", "早睡:zǎoshuì", "早起:zǎoqǐ", "的:de", "好:hǎo", "习惯:xíguàn"),
        correctAnswer = "从小,要,养成,早睡,早起,的,好,习惯",
        audioToSpeak = "从小要养成早睡早起的好习惯。"
    ),

    Exercise(
        id = "u64_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s5_p2_m3_1", "养成", "yǎngchéng", "membentuk kebiasaan"),
            MatchPairItem("u64_s5_p2_m3_2", "做梦", "zuòmèng", "bermimpi"),
            MatchPairItem("u64_s5_p2_m3_3", "习惯", "xíguàn", "kebiasaan"),
            MatchPairItem("u64_s5_p2_m3_4", "早起", "zǎoqǐ", "bangun pagi")
        )
    ),

    Exercise(
        id = "u64_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentuk kebiasaan",
        sentenceWithBlank = "养成 (________)",
        targetHanzi = "养成",
        targetPinyin = "yǎngchéng",
        correctAnswer = "yangcheng",
        keyboardKeys = listOf("y", "a", "n", "g", "c", "h", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "养成"
    ),

    Exercise(
        id = "u64_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam tadi saya bermimpi sedang berlibur di tepi pantai.",
        targetHanzi = "昨天 晚上 我 做梦 自己 在 海边 度假",
        targetPinyin = "Zuótiān wǎnshang wǒ zuòmèng zìjǐ zài hǎibiān dùjià",
        wordChips = listOf("昨天:Zuótiān", "晚上:wǎnshang", "我:wǒ", "做梦:zuòmèng", "自己:zìjǐ", "在:zài", "海边:hǎibiān", "度假:dùjià"),
        correctAnswer = "昨天,晚上,我,做梦,自己,在,海边,度假",
        illustrationRes = 0,
        audioToSpeak = "昨天晚上我做梦自己在海边度假。"
    ),

    Exercise(
        id = "u64_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不能 只顾着 做梦 而 不 付出 实际 行动 。",
        targetPinyin = "Bùnéng zhǐgùzhe zuòmèng ér bù fùchū shíjì xíngdòng .",
        targetTranslation = "Jangan hanya bermimpi tanpa berusaha mengambil tindakan nyata.",
        correctAnswer = "Bùnéng zhǐgùzhe zuòmèng ér bù fùchū shíjì xíngdòng .\n不能 只顾着 做梦 而 不 付出 实际 行动 。",
        options = listOf(
            "Bùnéng zhǐgùzhe zuòmèng ér bù fùchū shíjì xíngdòng .\n不能 只顾着 做梦 而 不 付出 实际 行动 。",
            "Bùnéng zhǐgùzhe wánshuǎ ér bù wánchéng jiātíng zuòyè .\n不能 只顾着 玩耍 而 不 完成 家庭 作业 。",
            "Bùnéng zhǐgùzhe liáotiān ér bù zhùyì jiāotōng ānquán .\n不能 只顾着 聊天 而 不 注意 交通 安全 。"
        ),
        audioToSpeak = "不能只顾着做梦而不付出实际行动。"
    ),

    Exercise(
        id = "u64_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做梦",
        targetPinyin = "zuòmèng",
        targetTranslation = "bermimpi",
        correctAnswer = "bermimpi",
        audioToSpeak = "做梦",
        pictureOptions = listOf(
            PictureOption("u64_s5_p2_opt7_1", "bermimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u64_s5_p2_opt7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u64_s5_p2_opt7_4", "pasangan", "", R.drawable.art_rel_couple, false)
        )
    ),

    Exercise(
        id = "u64_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermimpi",
        sentenceWithBlank = "做梦 (________)",
        targetHanzi = "做梦",
        targetPinyin = "zuòmèng",
        correctAnswer = "zuomeng",
        keyboardKeys = listOf("z", "u", "o", "m", "e", "n", "g", "a", "i", "b", "d", "h"),
        audioToSpeak = "做梦"
    ),

    Exercise(
        id = "u64_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia telah membentuk kebiasaan rutin mencatat kosakata setiap hari.",
        targetHanzi = "他 已经 养成 了 每天 记 笔记 的 习惯",
        targetPinyin = "Tā yǐjīng yǎngchéng le měitiān jì bǐjì de xíguàn",
        wordChips = listOf("他:Tā", "已经:yǐjīng", "养成:yǎngchéng", "了:le", "每天:měitiān", "记:jì", "笔记:bǐjì", "的:de", "习惯:xíguàn"),
        correctAnswer = "他,已经,养成,了,每天,记,笔记,的,习惯",
        audioToSpeak = "他已经养成了每天记笔记的习惯。"
    ),

    Exercise(
        id = "u64_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s5_p2_m10_1", "听力", "tīnglì", "kemampuan menyimak"),
            MatchPairItem("u64_s5_p2_m10_2", "无法", "wúfǎ", "tidak mampu"),
            MatchPairItem("u64_s5_p2_m10_3", "养成", "yǎngchéng", "membentuk kebiasaan"),
            MatchPairItem("u64_s5_p2_m10_4", "做梦", "zuòmèng", "bermimpi")
        )
    )
)
