package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 112 (NEW HSK 5) - STAGE 3: Etika Pergaulan, Sopan Santun & Penghormatan
// =========================================================================

val bab112Stage3Part1Exercises = listOf(
    Exercise(
        id = "u112_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期待",
        targetPinyin = "qīdài",
        targetTranslation = "menantikan",
        correctAnswer = "menantikan",
        audioToSpeak = "期待",
        pictureOptions = listOf(
            PictureOption("u112_s3_p1_o1_1", "menantikan", "", R.drawable.art_gram_future, true),
            PictureOption("u112_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u112_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u112_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u112_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami semua sangat menantikan pertemuan kembali pada musim semi.",
        targetHanzi = "我们 都 非常 期待 明年 春天 再次 相聚",
        targetPinyin = "Wǒmen dōu fēicháng qīdài míngnián chūntiān zàicì xiāngjù",
        wordChips = listOf("我们:Wǒmen", "都:dōu", "非常:fēicháng", "期待:qīdài", "明年:míngnián", "春天:chūntiān", "再次:zàicì", "相聚:xiāngjù"),
        correctAnswer = "我们,都,非常,期待,明年,春天,再次,相聚",
        audioToSpeak = "我们都非常期待明年春天再次相聚。"
    ),

    Exercise(
        id = "u112_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s3_p1_m1_1", "期待", "qīdài", "menantikan"),
            MatchPairItem("u112_s3_p1_m1_2", "人际", "rénjì", "antarpribadi"),
            MatchPairItem("u112_s3_p1_m1_3", "交往", "jiāowǎng", "pergaulan"),
            MatchPairItem("u112_s3_p1_m1_4", "相聚", "xiāngjù", "bertemu kembali")
        )
    ),

    Exercise(
        id = "u112_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menantikan",
        sentenceWithBlank = "期待 (________)",
        targetHanzi = "期待",
        targetPinyin = "qīdài",
        correctAnswer = "qidai",
        keyboardKeys = listOf("q", "i", "d", "a", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "期待"
    ),

    Exercise(
        id = "u112_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan antarpribadi yang harmonis membuat pekerjaan lebih lancar.",
        targetHanzi = "和谐 的 人际 关系 让 工作 更加 顺利",
        targetPinyin = "Héxié de rénjì guānxi ràng gōngzuò gèngjiā shùnlì",
        wordChips = listOf("和谐:Héxié", "的:de", "人际:rénjì", "关系:guānxi", "让:ràng", "工作:gōngzuò", "更加:gèngjiā", "顺利:shùnlì"),
        correctAnswer = "和谐,的,人际,关系,让,工作,更加,顺利",
        illustrationRes = 0,
        audioToSpeak = "和谐的人际关系让工作更加顺利。"
    ),

    Exercise(
        id = "u112_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互相 尊重 是 维护 良好 人际 关系 的 关键",
        targetPinyin = "Hùxiāng zūnzhòng shì wéihù liánghǎo rénjì guānxi de guānjiàn",
        targetTranslation = "Saling menghormati adalah kunci menjaga hubungan antarpribadi yang baik.",
        correctAnswer = "Hùxiāng zūnzhòng shì wéihù liánghǎo rénjì guānxi de guānjiàn\n互相 尊重 是 维护 良好 人际 关系 的 关键",
        options = listOf(
            "Hùxiāng zūnzhòng shì wéihù liánghǎo rénjì guānxi de guānjiàn\n互相 尊重 是 维护 良好 人际 关系 的 关键",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "互相尊重是维护良好人际关系的关键。"
    ),

    Exercise(
        id = "u112_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人际",
        targetPinyin = "rénjì",
        targetTranslation = "hubungan antarpribadi",
        correctAnswer = "hubungan antarpribadi",
        audioToSpeak = "人际",
        pictureOptions = listOf(
            PictureOption("u112_s3_p1_o7_1", "hubungan antarpribadi", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u112_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u112_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u112_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u112_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "antarpribadi",
        sentenceWithBlank = "人际 (________)",
        targetHanzi = "人际",
        targetPinyin = "rénjì",
        correctAnswer = "renji",
        keyboardKeys = listOf("r", "e", "n", "j", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "人际"
    ),

    Exercise(
        id = "u112_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penonton sangat menantikan penampilan grup musik tradisional itu.",
        targetHanzi = "观众 们 十分 期待 民族 乐团 的 演出",
        targetPinyin = "Guānzhòng men shífēn qīdài mínzú yuètuán de yǎnchū",
        wordChips = listOf("观众:Guānzhòng", "们:men", "十分:shífēn", "期待:qīdài", "民族:mínzú", "乐团:yuètuán", "的:de", "演出:yǎnchū"),
        correctAnswer = "观众,们,十分,期待,民族,乐团,的,演出",
        audioToSpeak = "观众们十分期待民族乐团的演出。"
    ),

    Exercise(
        id = "u112_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s3_p1_m2_1", "期待", "qīdài", "berharap / menanti"),
            MatchPairItem("u112_s3_p1_m2_2", "人际", "rénjì", "interpersonal"),
            MatchPairItem("u112_s3_p1_m2_3", "和谐", "héxié", "harmonis"),
            MatchPairItem("u112_s3_p1_m2_4", "演出", "yǎnchū", "pertunjukan")
        )
    )
)

val bab112Stage3Part2Exercises = listOf(
    Exercise(
        id = "u112_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗人",
        targetPinyin = "shīrén",
        targetTranslation = "penyair",
        correctAnswer = "penyair",
        audioToSpeak = "诗人",
        pictureOptions = listOf(
            PictureOption("u112_s3_p2_o1_1", "penyair", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u112_s3_p2_o1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u112_s3_p2_o1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u112_s3_p2_o1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u112_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Li Bai adalah penyair termasyhur dari Dinasti Tang di Tiongkok.",
        targetHanzi = "李白 是 中国 唐代 著名 的 伟大 诗人",
        targetPinyin = "LǐBái shì Zhōngguó Tángdài zhùmíng de wěidà shīrén",
        wordChips = listOf("李白:LǐBái", "是:shì", "中国:Zhōngguó", "唐代:Tángdài", "著名:zhùmíng", "的:de", "伟大:wěidà", "诗人:shīrén"),
        correctAnswer = "李白,是,中国,唐代,著名,的,伟大,诗人",
        audioToSpeak = "李白是中国唐代著名的伟大诗人。"
    ),

    Exercise(
        id = "u112_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s3_p2_m1_1", "诗人", "shīrén", "penyair"),
            MatchPairItem("u112_s3_p2_m1_2", "私人", "sīrén", "pribadi / privat"),
            MatchPairItem("u112_s3_p2_m1_3", "空间", "kōngjiān", "ruang"),
            MatchPairItem("u112_s3_p2_m1_4", "作品", "zuòpǐn", "karya")
        )
    ),

    Exercise(
        id = "u112_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyair",
        sentenceWithBlank = "诗人 (________)",
        targetHanzi = "诗人",
        targetPinyin = "shīrén",
        correctAnswer = "shiren",
        keyboardKeys = listOf("s", "h", "i", "r", "e", "n", "a", "o", "u", "b", "d", "g"),
        audioToSpeak = "诗人"
    ),

    Exercise(
        id = "u112_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam pergaulan kita wajib menghormati ruang pribadi orang lain.",
        targetHanzi = "交往 中 我们 必须 尊重 别人 的 私人 空间",
        targetPinyin = "Jiāowǎng zhōng wǒmen bìxū zūnzhòng biérén de sīrén kōngjiān",
        wordChips = listOf("交往:Jiāowǎng", "中:zhōng", "我们:wǒmen", "必须:bìxū", "尊重:zūnzhòng", "别人:biérén", "的:de", "私人:sīrén", "空间:kōngjiān"),
        correctAnswer = "交往,中,我们,必须,尊重,别人,的,私人,空间",
        illustrationRes = 0,
        audioToSpeak = "交往中我们必须尊重别人的私人空间。"
    ),

    Exercise(
        id = "u112_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 问题 涉及 私人 事务 最好 别 问",
        targetPinyin = "Zhège wèntí shèjí sīrén shìwù zuìhǎo bié wèn",
        targetTranslation = "Pertanyaan ini menyangkut urusan pribadi, sebaiknya jangan langsung ditanyakan.",
        correctAnswer = "Zhège wèntí shèjí sīrén shìwù zuìhǎo bié wèn\n这个 问题 涉及 私人 事务 最好 别 问",
        options = listOf(
            "Zhège wèntí shèjí sīrén shìwù zuìhǎo bié wèn\n这个 问题 涉及 私人 事务 最好 别 问",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "这个问题涉及私人事务，最好别问。"
    ),

    Exercise(
        id = "u112_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "私人",
        targetPinyin = "sīrén",
        targetTranslation = "pribadi / ruang privat",
        correctAnswer = "pribadi / ruang privat",
        audioToSpeak = "私人",
        pictureOptions = listOf(
            PictureOption("u112_s3_p2_o7_1", "pribadi / ruang privat", "", R.drawable.art_person_single, true),
            PictureOption("u112_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u112_s3_p2_o7_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u112_s3_p2_o7_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u112_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pribadi / privat",
        sentenceWithBlank = "私人 (________)",
        targetHanzi = "私人",
        targetPinyin = "sīrén",
        correctAnswer = "siren",
        keyboardKeys = listOf("s", "i", "r", "e", "n", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "私人"
    ),

    Exercise(
        id = "u112_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Puisi karya penyair ini menggambarkan keindahan pegunungan dan sungai.",
        targetHanzi = "这位 诗人 的 作品 描绘 了 美丽 山河",
        targetPinyin = "Zhèwèi shīrén de zuòpǐn miáohuì le měilì shānhé",
        wordChips = listOf("这位:Zhèwèi", "诗人:shīrén", "的:de", "作品:zuòpǐn", "描绘:miáohuì", "了:le", "美丽:měilì", "山河:shānhé"),
        correctAnswer = "这位,诗人,的,作品,描绘,了,美丽,山河",
        audioToSpeak = "这位诗人的作品描绘了美丽山河。"
    ),

    Exercise(
        id = "u112_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s3_p2_m2_1", "期待", "qīdài", "menantikan"),
            MatchPairItem("u112_s3_p2_m2_2", "人际", "rénjì", "antarpribadi"),
            MatchPairItem("u112_s3_p2_m2_3", "诗人", "shīrén", "penyair"),
            MatchPairItem("u112_s3_p2_m2_4", "私人", "sīrén", "pribadi / privat")
        )
    )
)
