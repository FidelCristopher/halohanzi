package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab46Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (比赛 -> pertandingan)
    Exercise(
        id = "u46_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan",
        correctAnswer = "pertandingan",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_opt1", "pertandingan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u46_s1_p1_opt2", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u46_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dua tim bertanding sengit di final.)
    Exercise(
        id = "u46_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua tim di babak final bertanding sangat sengit.",
        targetHanzi = "两 队 在 决赛 中 展开 激烈 比赛 。",
        targetPinyin = "Liǎng duì zài juésài zhōng zhǎnkāi jīliè bǐsài .",
        wordChips = listOf("两:Liǎng", "队:duì", "在:zài", "决赛:juésài", "中:zhōng", "展开:zhǎnkāi", "激烈:jīliè", "比赛:bǐsài", "。:."),
        correctAnswer = "两,队,在,决赛,中,展开,激烈,比赛,。",
        audioToSpeak = "两支实力强劲的足球队在决赛中展开了激烈的比赛。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pertandingan & Pekan Olahraga)
    Exercise(
        id = "u46_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p1_m1", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s1_p1_m2", "运动会", "yùndònghuì", "pekan olahraga"),
            MatchPairItem("u46_s1_p1_m3", "决赛", "juésài", "babak final"),
            MatchPairItem("u46_s1_p1_m4", "举办", "jǔbàn", "menyelenggarakan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pertandingan -> bǐsài)
    Exercise(
        id = "u46_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pertandingan",
        sentenceWithBlank = "比赛 (________)",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        correctAnswer = "bisai",
        keyboardKeys = listOf("b", "i", "s", "a", "e", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "比赛"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah tiap musim gugur mengadakan pekan olahraga.",
        targetHanzi = "学校 每年 秋季 举办 盛大 运动会 。",
        targetPinyin = "Xuéxiào měinián qiūjì jǔbàn shèngdà yùndònghuì .",
        wordChips = listOf("学校:Xuéxiào", "每年:měinián", "秋季:qiūjì", "举办:jǔbàn", "盛大:shèngdà", "运动会:yùndònghuì", "。:."),
        correctAnswer = "学校,每年,秋季,举办,盛大,运动会,。",
        illustrationRes = 0,
        audioToSpeak = "学校每年金秋十月都会如期举办盛大的田径运动会。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 下午 的 足球 比赛 非常 精彩 。",
        targetPinyin = "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .",
        targetTranslation = "Pertandingan sepak bola sore ini sangat seru.",
        correctAnswer = "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .\n今天 下午 的 足球 比赛 非常 精彩 。",
        options = listOf(
            "Jīntiān xiàwǔ de zúqiú bǐsài fēicháng jīngcǎi .\n今天 下午 的 足球 比赛 非常 精彩 。",
            "Míngtiān shàngwǔ de lánqiú bǐsài fēicháng rèliè .\n明天 上午 的 篮球 比赛 非常 热烈 。",
            "Zuótiān bàngwǎn de páiqiú bǐsài fēicháng jǐnzhāng .\n昨天 傍晚 的 排球 比赛 非常 紧张 。"
        ),
        audioToSpeak = "今天下午的足球比赛非常精彩。"
    ),

    // 7. Soal 7: Pilihan Gambar (运动会 -> pekan olahraga)
    Exercise(
        id = "u46_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s1_p1_opt7_1", "pekan olahraga", "", R.drawable.art_sport_running, true),
            PictureOption("u46_s1_p1_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u46_s1_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u46_s1_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pekan olahraga -> yùndònghuì)
    Exercise(
        id = "u46_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekan olahraga",
        sentenceWithBlank = "运动会 (________)",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        correctAnswer = "yundonghui",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "h", "i", "a", "e", "b", "j"),
        audioToSpeak = "运动会"
    ),

    // 9. Soal 9: Susun Kalimat (Kami mendaftar ikut pekan olahraga kampus.)
    Exercise(
        id = "u46_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami aktif mendaftar ikut pekan olahraga sekolah.",
        targetHanzi = "我们 积极 报名 参加 校园 运动会 。",
        targetPinyin = "Wǒmen jījí bàomíng cānjiā xiàoyuán yùndònghuì .",
        wordChips = listOf("我们:Wǒmen", "积极:jījí", "报名:bàomíng", "参加:cānjiā", "校园:xiàoyuán", "运动会:yùndònghuì", "。:."),
        correctAnswer = "我们,积极,报名,参加,校园,运动会,。",
        audioToSpeak = "我们积极报名参加校园运动会。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lomba & Pekan Olahraga)
    Exercise(
        id = "u46_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p1_m10_1", "比赛", "bǐsài", "pertandingan"),
            MatchPairItem("u46_s1_p1_m10_2", "运动会", "yùndònghuì", "pekan olahraga"),
            MatchPairItem("u46_s1_p1_m3", "精彩", "jīngcǎi", "seru menarik"),
            MatchPairItem("u46_s1_p1_m4", "参加", "cānjiā", "mengikuti")
        )
    )
)

val bab46Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (运动员 -> atlet / olahragawan)
    Exercise(
        id = "u46_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        targetTranslation = "atlet",
        correctAnswer = "atlet",
        audioToSpeak = "运动员",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_opt1", "atlet", "", R.drawable.art_sport_running, true),
            PictureOption("u46_s1_p2_opt2", "lapangan", "", R.drawable.art_sport_soccer, false),
            PictureOption("u46_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Atlet berjuang gigih di lapangan.)
    Exercise(
        id = "u46_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para atlet berjuang gigih di lapangan olahraga.",
        targetHanzi = "运动员 在 运动场 上 顽强 拼搏 。",
        targetPinyin = "Yùndòngyuán zài yùndòngchǎng shang wánqiáng pīnbó .",
        wordChips = listOf("运动员:Yùndòngyuán", "在:zài", "运动场:yùndòngchǎng", "上:shang", "顽强:wánqiáng", "拼搏:pīnbó", "。:."),
        correctAnswer = "运动员,在,运动场,上,顽强,拼搏,。",
        audioToSpeak = "优秀运动员在运动场上顽强拼搏，为国争光。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Atlet & Lapangan Bola)
    Exercise(
        id = "u46_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p2_m1", "运动员", "yùndòngyuán", "atlet / olahragawan"),
            MatchPairItem("u46_s1_p2_m2", "球场", "qiúchǎng", "lapangan bola / court"),
            MatchPairItem("u46_s1_p2_m3", "篮球", "lánqiú", "bola basket"),
            MatchPairItem("u46_s1_p2_m4", "拼搏", "pīnbó", "berjuang gigih")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (atlet -> yùndòngyuán)
    Exercise(
        id = "u46_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atlet",
        sentenceWithBlank = "运动员 (________)",
        targetHanzi = "运动员",
        targetPinyin = "yùndòngyuán",
        correctAnswer = "yundongyuan",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "运动员"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai kelas lapangan basket dipenuhi murid.",
        targetHanzi = "下课 后 篮球 场 聚满 了 学生 。",
        targetPinyin = "Xiàkè hòu lánqiú chǎng jùmǎn le xuésheng .",
        wordChips = listOf("下课:Xiàkè", "后:hòu", "篮球:lánqiú", "场:chǎng", "聚满:jùmǎn", "了:le", "学生:xuésheng", "。:."),
        correctAnswer = "下课,后,篮球,场,聚满,了,学生,。",
        illustrationRes = 0,
        audioToSpeak = "下课后篮球场上聚满了热情洋溢的年轻学生。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 一 名 优秀 的 跑步 运动员 。",
        targetPinyin = "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .",
        targetTranslation = "Dia adalah seorang atlet lari yang hebat.",
        correctAnswer = "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .\n他 是 一 名 优秀 的 跑步 运动员 。",
        options = listOf(
            "Tā shì yì míng yōuxiù de pǎobù yùndòngyuán .\n他 是 一 名 优秀 的 跑步 运动员 。",
            "Tā shì yì míng chūsè de yóuyǒng xuǎnshǒu yuán .\n她 是 一 名 出色 的 游泳 选手 员 。",
            "Tā shì yì míng yōuxiù de zúqiú qiánfēng shǒu .\n他 是 一 名 优秀 的 足球 前锋 手 。"
        ),
        audioToSpeak = "他是一名优秀的跑步运动员。"
    ),

    // 7. Soal 7: Pilihan Gambar (球场 -> lapangan bola)
    Exercise(
        id = "u46_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        targetTranslation = "lapangan bola",
        correctAnswer = "lapangan bola",
        audioToSpeak = "球场",
        pictureOptions = listOf(
            PictureOption("u46_s1_p2_opt7_1", "lapangan bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u46_s1_p2_opt7_2", "atlet", "", R.drawable.art_sport_running, false),
            PictureOption("u46_s1_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u46_s1_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lapangan bola -> qiúchǎng)
    Exercise(
        id = "u46_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapangan bola / court",
        sentenceWithBlank = "球场 (________)",
        targetHanzi = "球场",
        targetPinyin = "qiúchǎng",
        correctAnswer = "qiuchang",
        keyboardKeys = listOf("q", "i", "u", "c", "h", "a", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "球场"
    ),

    // 9. Soal 9: Susun Kalimat (Akhir pekan kami main bola di lapangan rumput.)
    Exercise(
        id = "u46_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kami bermain bola di lapangan rumput.",
        targetHanzi = "周末 我们 在 草地 球场 踢球 。",
        targetPinyin = "Zhōumò wǒmen zài cǎodì qiúchǎng tīqiú .",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "在:zài", "草地:cǎodì", "球场:qiúchǎng", "踢球:tīqiú", "。:."),
        correctAnswer = "周末,我们,在,草地,球场,踢球,。",
        audioToSpeak = "周末我们在草地球场踢球。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Atlet & Lapangan)
    Exercise(
        id = "u46_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s1_p2_m10_1", "运动员", "yùndòngyuán", "atlet"),
            MatchPairItem("u46_s1_p2_m10_2", "球场", "qiúchǎng", "lapangan bola"),
            MatchPairItem("u46_s1_p2_m3", "踢球", "tīqiú", "main bola"),
            MatchPairItem("u46_s1_p2_m4", "优秀", "yōuxiù", "unggul")
        )
    )
)
