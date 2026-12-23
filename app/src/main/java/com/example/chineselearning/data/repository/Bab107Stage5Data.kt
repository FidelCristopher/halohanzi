package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 107 (NEW HSK 5) - STAGE 5: Sukacita, Optimisme & Kehangatan Hati
// =========================================================================

val bab107Stage5Part1Exercises = listOf(
    Exercise(
        id = "u107_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如下",
        targetPinyin = "rúxià",
        targetTranslation = "sebagai berikut",
        correctAnswer = "sebagai berikut",
        audioToSpeak = "如下",
        pictureOptions = listOf(
            PictureOption("u107_s5_p1_o1_1", "sebagai berikut", "", R.drawable.art_work_clipboard, true),
            PictureOption("u107_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u107_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u107_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u107_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jadwal kegiatan pekan ini diatur sebagai berikut.",
        targetHanzi = "本 周 的 活动 安排 具体 如下",
        targetPinyin = "Běn zhōu de huódòng ānpái jùtǐ rúxià",
        wordChips = listOf("本:Běn", "周:zhōu", "的:de", "活动:huódòng", "安排:ānpái", "具体:jùtǐ", "如下:rúxià"),
        correctAnswer = "本,周,的,活动,安排,具体,如下",
        audioToSpeak = "本周的活动安排具体如下。"
    ),

    Exercise(
        id = "u107_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s5_p1_m1_1", "如下", "rúxià", "sebagai berikut"),
            MatchPairItem("u107_s5_p1_m1_2", "微笑", "wēixiào", "tersenyum"),
            MatchPairItem("u107_s5_p1_m1_3", "具体", "jùtǐ", "rinci / spesifik"),
            MatchPairItem("u107_s5_p1_m1_4", "礼貌", "lǐmào", "sopan santun")
        )
    ),

    Exercise(
        id = "u107_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebagai berikut",
        sentenceWithBlank = "如下 (________)",
        targetHanzi = "如下",
        targetPinyin = "rúxià",
        correctAnswer = "ruxia",
        keyboardKeys = listOf("r", "u", "x", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "如下"
    ),

    Exercise(
        id = "u107_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia selalu menyambut setiap tamu dengan senyuman ramah.",
        targetHanzi = "她 总是 面带 微笑 迎接 每 位 客人",
        targetPinyin = "Tā zǒngshì miàndài wēixiào yíngjiē měi wèi kèrén",
        wordChips = listOf("她:Tā", "总是:zǒngshì", "面带:miàndài", "微笑:wēixiào", "迎接:yíngjiē", "每:měi", "位:wèi", "客人:kèrén"),
        correctAnswer = "她,总是,面带,微笑,迎接,每,位,客人",
        illustrationRes = 0,
        audioToSpeak = "她总是面带微笑迎接每位客人。"
    ),

    Exercise(
        id = "u107_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真诚 的 微笑 能 拉近 人 与 人 的 距离",
        targetPinyin = "Zhēnchéng de wēixiào néng lājìn rén yǔ rén de jùlí",
        targetTranslation = "Senyuman tulus dapat memperdekat jarak di antara manusia.",
        correctAnswer = "Zhēnchéng de wēixiào néng lājìn rén yǔ rén de jùlí\n真诚 的 微笑 能 拉近 人 与 人 的 距离",
        options = listOf(
            "Zhēnchéng de wēixiào néng lājìn rén yǔ rén de jùlí\n真诚 的 微笑 能 拉近 人 与 人 的 距离",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "真诚的微笑能拉近人与人的距离。"
    ),

    Exercise(
        id = "u107_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "微笑",
        targetPinyin = "wēixiào",
        targetTranslation = "senyuman ramah",
        correctAnswer = "senyuman ramah",
        audioToSpeak = "微笑",
        pictureOptions = listOf(
            PictureOption("u107_s5_p1_o7_1", "senyuman ramah", "", R.drawable.art_two_friends, true),
            PictureOption("u107_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u107_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u107_s5_p1_o7_4", "ruang kelas", "", R.drawable.art_edu_classroom, false)
        )
    ),

    Exercise(
        id = "u107_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersenyum",
        sentenceWithBlank = "微笑 (________)",
        targetHanzi = "微笑",
        targetPinyin = "wēixiào",
        correctAnswer = "weixiao",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "微笑"
    ),

    Exercise(
        id = "u107_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aturan lomba dan syarat pendaftaran tercantum sebagai berikut.",
        targetHanzi = "比赛 规则 和 报名 条件 如下",
        targetPinyin = "Bǐsài guīzé hé bàomíng tiáojiàn rúxià",
        wordChips = listOf("比赛:Bǐsài", "规则:guīzé", "和:hé", "报名:bàomíng", "条件:tiáojiàn", "如下:rúxià"),
        correctAnswer = "比赛,规则,和,报名,条件,如下",
        audioToSpeak = "比赛规则和报名条件如下。"
    ),

    Exercise(
        id = "u107_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s5_p1_m2_1", "如下", "rúxià", "sebagai berikut"),
            MatchPairItem("u107_s5_p1_m2_2", "微笑", "wēixiào", "senyuman"),
            MatchPairItem("u107_s5_p1_m2_3", "真诚", "zhēnchéng", "tulus ikhlas"),
            MatchPairItem("u107_s5_p1_m2_4", "规则", "guīzé", "peraturan")
        )
    )
)

val bab107Stage5Part2Exercises = listOf(
    Exercise(
        id = "u107_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "温暖",
        targetPinyin = "wēnnuǎn",
        targetTranslation = "hangat / menghangatkan",
        correctAnswer = "hangat / menghangatkan",
        audioToSpeak = "温暖",
        pictureOptions = listOf(
            PictureOption("u107_s5_p2_o1_1", "hangat / menghangatkan", "", R.drawable.art_weather_sunny, true),
            PictureOption("u107_s5_p2_o1_2", "istirahat sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u107_s5_p2_o1_3", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u107_s5_p2_o1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    Exercise(
        id = "u107_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sinar matahari musim semi terasa sangat hangat dan nyaman.",
        targetHanzi = "春天 的 阳光 照 在 身上 非常 温暖",
        targetPinyin = "Chūntiān de yángguāng zhào zài shēnshang fēicháng wēnnuǎn",
        wordChips = listOf("春天:Chūntiān", "的:de", "阳光:yángguāng", "照:zhào", "在:zài", "身上:shēnshang", "非常:fēicháng", "温暖:wēnnuǎn"),
        correctAnswer = "春天,的,阳光,照,在,身上,非常,温暖",
        audioToSpeak = "春天的阳光照在身上非常温暖。"
    ),

    Exercise(
        id = "u107_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s5_p2_m1_1", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u107_s5_p2_m1_2", "主观", "zhǔguān", "subjektif"),
            MatchPairItem("u107_s5_p2_m1_3", "阳光", "yángguāng", "sinar matahari"),
            MatchPairItem("u107_s5_p2_m1_4", "判断", "pànduàn", "penilaian")
        )
    ),

    Exercise(
        id = "u107_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hangat",
        sentenceWithBlank = "温暖 (________)",
        targetHanzi = "温暖",
        targetPinyin = "wēnnuǎn",
        correctAnswer = "wennuan",
        keyboardKeys = listOf("w", "e", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "温暖"
    ),

    Exercise(
        id = "u107_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan menilai orang lain hanya berdasarkan kesan subjektif.",
        targetHanzi = "不要 只 凭 主观 印象 去 判断 别人",
        targetPinyin = "Búyào zhǐ píng zhǔguān yìnxiàng qù pànduàn biérén",
        wordChips = listOf("不要:Búyào", "只:zhǐ", "凭:píng", "主观:zhǔguān", "印象:yìnxiàng", "去:qù", "判断:pànduàn", "别人:biérén"),
        correctAnswer = "不要,只,凭,主观,印象,去,判断,别人",
        illustrationRes = 0,
        audioToSpeak = "不要只凭主观印象去判断别人。"
    ),

    Exercise(
        id = "u107_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 看法 太 主观 了 需要 看 事实",
        targetPinyin = "Zhège kànfǎ tài zhǔguān le xūyào kàn shìshí",
        targetTranslation = "Pandangan ini terlalu subjektif, kita perlu melihat data nyata.",
        correctAnswer = "Zhège kànfǎ tài zhǔguān le xūyào kàn shìshí\n这个 看法 太 主观 了 需要 看 事实",
        options = listOf(
            "Zhège kànfǎ tài zhǔguān le xūyào kàn shìshí\n这个 看法 太 主观 了 需要 看 事实",
            "Zhège gōngyuán de huāduǒ kāi de fēicháng piàoliang\n这个 公园 的 花朵 开 得 非常 漂亮",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "这个看法太主观了，需要看事实。"
    ),

    Exercise(
        id = "u107_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主观",
        targetPinyin = "zhǔguān",
        targetTranslation = "subjektif / opini pribadi",
        correctAnswer = "subjektif / opini pribadi",
        audioToSpeak = "主观",
        pictureOptions = listOf(
            PictureOption("u107_s5_p2_o7_1", "subjektif / opini pribadi", "", R.drawable.art_person_single, true),
            PictureOption("u107_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u107_s5_p2_o7_3", "piala lomba", "", R.drawable.art_eval_trophy, false),
            PictureOption("u107_s5_p2_o7_4", "menghormat", "", R.drawable.art_etq_bow, false)
        )
    ),

    Exercise(
        id = "u107_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subjektif",
        sentenceWithBlank = "主观 (________)",
        targetHanzi = "主观",
        targetPinyin = "zhǔguān",
        correctAnswer = "zhuguan",
        keyboardKeys = listOf("z", "h", "u", "g", "a", "n", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "主观"
    ),

    Exercise(
        id = "u107_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ucapan penyemangat dari keluarga membuat hatiku terasa hangat.",
        targetHanzi = "家人 鼓励 的 话语 让 我 心里 很 温暖",
        targetPinyin = "Jiārén gǔlì de huàyǔ ràng wǒ xīnlǐ hěn wēnnuǎn",
        wordChips = listOf("家人:Jiārén", "鼓励:gǔlì", "的:de", "话语:huàyǔ", "让:ràng", "我:wǒ", "心里:xīnlǐ", "很:hěn", "温暖:wēnnuǎn"),
        correctAnswer = "家人,鼓励,的,话语,让,我,心里,很,温暖",
        audioToSpeak = "家人鼓励的话语让我心里很温暖。"
    ),

    Exercise(
        id = "u107_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s5_p2_m2_1", "如下", "rúxià", "sebagai berikut"),
            MatchPairItem("u107_s5_p2_m2_2", "微笑", "wēixiào", "tersenyum"),
            MatchPairItem("u107_s5_p2_m2_3", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u107_s5_p2_m2_4", "主观", "zhǔguān", "subjektif")
        )
    )
)
