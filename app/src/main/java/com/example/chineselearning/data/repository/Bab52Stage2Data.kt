package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab52Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (结束 -> selesai berakhir)
    Exercise(
        id = "u52_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        targetTranslation = "selesai",
        correctAnswer = "selesai",
        audioToSpeak = "结束",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_opt1", "selesai", "", R.drawable.ic_work_clock_out, true),
            PictureOption("u52_s2_p1_opt2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u52_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Bel berbunyi ujian akhir selesai sempurna.)
    Exercise(
        id = "u52_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bel berbunyi, ujian akhir semester berakhir sempurna.",
        targetHanzi = "铃声 响起 ， 期末 考试 圆满 结束 。",
        targetPinyin = "Língshēng xiǎngqǐ , qīmò kǎoshì yuánmǎn jiéshù .",
        wordChips = listOf("铃声:Língshēng", "响起:xiǎngqǐ", "，:,", "期末:qīmò", "考试:kǎoshì", "圆满:yuánmǎn", "结束:jiéshù", "。:."),
        correctAnswer = "铃声,响起,，,期末,考试,圆满,结束,。",
        audioToSpeak = "随着清脆的交卷铃声响起，全国期末统考圆满结束。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Selesai & Menjumpai)
    Exercise(
        id = "u52_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p1_m1", "结束", "jiéshù", "berakhir / selesai"),
            MatchPairItem("u52_s2_p1_m2", "遇到", "yùdào", "menjumpai kendala"),
            MatchPairItem("u52_s2_p1_m3", "挫折", "cuòzhé", "rintangan hidup"),
            MatchPairItem("u52_s2_p1_m4", "铃声", "língshēng", "suara bel dering")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berakhir -> jiéshù)
    Exercise(
        id = "u52_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berakhir / selesai",
        sentenceWithBlank = "结束 (________)",
        targetHanzi = "结束",
        targetPinyin = "jiéshù",
        correctAnswer = "jieshu",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "u", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "结束"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan hidup tak pelak menjumpai ragam rintangan.",
        targetHanzi = "人生 路上 难免 遇到 各种 挫折 。",
        targetPinyin = "Rénshēng lùshang nánmiǎn yùdào gèzhǒng cuòzhé .",
        wordChips = listOf("人生:Rénshēng", "路上:lùshang", "难免:nánmiǎn", "遇到:yùdào", "各种:gèzhǒng", "挫折:cuòzhé", "。:."),
        correctAnswer = "人生,路上,难免,遇到,各种,挫折,。",
        illustrationRes = 0,
        audioToSpeak = "在漫长的人生旅途中遇到风雨挫折是在所难免的。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场 激烈 的 比赛 终于 正式 结束 了 。",
        targetPinyin = "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .",
        targetTranslation = "Pertandingan sengit ini akhirnya telah usai.",
        correctAnswer = "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .\n这场 激烈 的 比赛 终于 正式 结束 了 。",
        options = listOf(
            "Zhèchǎng jīliè de bǐsài zhōngyú zhèngshì jiéshù le .\n这场 激烈 的 比赛 终于 正式 结束 了 。",
            "Nàchǎng lóngzhòng de wǎnhuì zuìzhōng shùnlì luòxià wéimù .\n那场 隆重 的 晚会 最终 顺利 落下 帷幕 。",
            "Běnjiè shèngdà de sàihuì rìqián wánměi shōuguān bìmù .\n本届 盛大 的 赛会 日前 完美 收官 闭幕 。"
        ),
        audioToSpeak = "这场激烈的比赛终于正式结束了。"
    ),

    // 7. Soal 7: Pilihan Gambar (遇到 -> menjumpai masalah)
    Exercise(
        id = "u52_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遇到",
        targetPinyin = "yùdào",
        targetTranslation = "menjumpai",
        correctAnswer = "menjumpai",
        audioToSpeak = "遇到",
        pictureOptions = listOf(
            PictureOption("u52_s2_p1_opt7_1", "menjumpai", "", R.drawable.art_body_face, true),
            PictureOption("u52_s2_p1_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u52_s2_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menjumpai -> yùdào)
    Exercise(
        id = "u52_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjumpai kendala",
        sentenceWithBlank = "遇到 (________)",
        targetHanzi = "遇到",
        targetPinyin = "yùdào",
        correctAnswer = "yudao",
        keyboardKeys = listOf("y", "u", "d", "a", "o", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "遇到"
    ),

    // 9. Soal 9: Susun Kalimat (Bila jumpa soal sulit segeralah tanya guru.)
    Exercise(
        id = "u52_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjumpai soal sulit, tepat waktu mintalah petunjuk guru.",
        targetHanzi = "遇到 难题 及时 向 老师 请教 。",
        targetPinyin = "Yùdào nántí jíshí xiàng lǎoshī qǐngjiào .",
        wordChips = listOf("遇到:Yùdào", "难题:nántí", "及时:jíshí", "向:xiàng", "老师:lǎoshī", "请教:qǐngjiào", "。:."),
        correctAnswer = "遇到,难题,及时,向,老师,请教,。",
        audioToSpeak = "遇到难题及时向老师请教。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Selesai & Menjumpai)
    Exercise(
        id = "u52_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p1_m10_1", "结束", "jiéshù", "selesai"),
            MatchPairItem("u52_s2_p1_m10_2", "遇到", "yùdào", "menjumpai"),
            MatchPairItem("u52_s2_p1_m3", "难题", "nántí", "soal sulit"),
            MatchPairItem("u52_s2_p1_m4", "请教", "qǐngjiào", "meminta petunjuk")
        )
    )
)

val bab52Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (遇见 -> bertemu kebetulan)
    Exercise(
        id = "u52_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遇见",
        targetPinyin = "yùjiàn",
        targetTranslation = "bertemu",
        correctAnswer = "bertemu",
        audioToSpeak = "遇见",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_opt1", "bertemu", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u52_s2_p2_opt2", "jam", "", R.drawable.art_time_clock, false),
            PictureOption("u52_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kemarin petang tak sengaja bertemu tetangga.)
    Exercise(
        id = "u52_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemarin petang saya tak sengaja bertemu tetangga lama.",
        targetHanzi = "昨天 傍晚 我 意外 遇见 了 老邻居 。",
        targetPinyin = "Zuótiān bàngwǎn wǒ yìwài yùjiàn le lǎolínjū .",
        wordChips = listOf("昨天:Zuótiān", "傍晚:bàngwǎn", "我:wǒ", "意外:yìwài", "遇见:yùjiàn", "了:le", "老邻居:lǎolínjū", "。:."),
        correctAnswer = "昨天,傍晚,我,意外,遇见,了,老邻居,。",
        audioToSpeak = "昨天傍晚在市中心商场门口我意外遇见了老邻居。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Berjumpa & Bangkit)
    Exercise(
        id = "u52_s2_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p2_m1", "遇见", "yùjiàn", "bertemu kebetulan"),
            MatchPairItem("u52_s2_p2_m2", "起", "qǐ", "bangkit / mulai"),
            MatchPairItem("u52_s2_p2_m3_1", "晨跑", "chénpǎo", "lari pagi"),
            MatchPairItem("u52_s2_p2_m4", "意外", "yìwài", "tak sengaja")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bertemu kebetulan -> yùjiàn)
    Exercise(
        id = "u52_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu tak sengaja",
        sentenceWithBlank = "遇见 (________)",
        targetHanzi = "遇见",
        targetPinyin = "yùjiàn",
        correctAnswer = "yujian",
        keyboardKeys = listOf("y", "u", "j", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "遇见"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar aba-aba dia segera berdiri bangkit.",
        targetHanzi = "听到 号令 他 立刻 站立 起来 。",
        targetPinyin = "Tīngdào hàolìng tā lìkè zhànlì qǐlai .",
        wordChips = listOf("听到:Tīngdào", "号令:hàolìng", "他:tā", "立刻:lìkè", "站立:zhànlì", "起来:qǐlai", "。:."),
        correctAnswer = "听到,号令,他,立刻,站立,起来,。",
        illustrationRes = 0,
        audioToSpeak = "听到嘹亮的军号声，全体战士立刻翻身起跑集合。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "能 在 这里 遇见 你们 真是 缘分 。",
        targetPinyin = "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .",
        targetTranslation = "Bisa jumpa kalian di sini sungguh berjodoh.",
        correctAnswer = "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .\n能 在 这里 遇见 你们 真是 缘分 。",
        options = listOf(
            "Néng zài zhèlǐ yùjiàn nǐmen zhēnshì yuánfèn .\n能 在 这里 遇见 你们 真是 缘分 。",
            "Kě yú cǐshí féngzhe zhūjūn chéngnǎi xìngshì .\n可 于 此时 逢着 诸君 诚乃 幸事 。",
            "Xìng zài yìxiāng huìmiàn zūnzhǎng shíshǔ xīnwèi .\n幸 在 异乡 会面 尊长 实属 欣慰 。"
        ),
        audioToSpeak = "能在这里遇见你们真是缘分。"
    ),

    // 7. Soal 7: Pilihan Gambar (起 -> bangkit / bangun)
    Exercise(
        id = "u52_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        targetTranslation = "bangkit",
        correctAnswer = "bangkit",
        audioToSpeak = "起",
        pictureOptions = listOf(
            PictureOption("u52_s2_p2_opt7_1", "bangkit", "", R.drawable.art_sun_morning, true),
            PictureOption("u52_s2_p2_opt7_2", "bulan", "", R.drawable.ic_moon_night, false),
            PictureOption("u52_s2_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u52_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (bangkit -> qǐ)
    Exercise(
        id = "u52_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangkit / mulai bangun",
        sentenceWithBlank = "起 (________)",
        targetHanzi = "起",
        targetPinyin = "qǐ",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "起"
    ),

    // 9. Soal 9: Susun Kalimat (Tiap hari bangun pagi lari pagi berolahraga.)
    Exercise(
        id = "u52_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tiap hari bangun pagi keluar lari pagi olahraga.",
        targetHanzi = "他 每天 早起 出门 去 晨跑 锻炼 。",
        targetPinyin = "Tā měitiān zǎoqǐ chūmén qù chénpǎo duànliàn .",
        wordChips = listOf("他:Tā", "每天:měitiān", "早起:zǎoqǐ", "出门:chūmén", "去:qù", "晨跑:chénpǎo", "锻炼:duànliàn", "。:."),
        correctAnswer = "他,每天,早起,出门,去,晨跑,锻炼,。",
        audioToSpeak = "他每天早起出门去晨跑锻炼。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jumpa & Bangkit)
    Exercise(
        id = "u52_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s2_p2_m10_1", "遇见", "yùjiàn", "berjumpa tak sengaja"),
            MatchPairItem("u52_s2_p2_m10_2", "起", "qǐ", "bangun / bangkit"),
            MatchPairItem("u52_s2_p2_m3", "老邻居", "lǎolínjū", "tetangga lama"),
            MatchPairItem("u52_s2_p2_m4", "锻炼", "duànliàn", "olahraga fisik")
        )
    )
)
