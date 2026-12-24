package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 114 (NEW HSK 5) - STAGE 3: Empati, Kepedulian & Dukungan Moral
// =========================================================================

val bab114Stage3Part1Exercises = listOf(
    Exercise(
        id = "u114_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赔",
        targetPinyin = "péi",
        targetTranslation = "mengganti rugi",
        correctAnswer = "mengganti rugi",
        audioToSpeak = "赔",
        pictureOptions = listOf(
            PictureOption("u114_s3_p1_o1_1", "mengganti rugi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u114_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u114_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u114_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u114_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika tidak sengaja memecahkan barang orang, kita harus bertanggung jawab menggantinya.",
        targetHanzi = "不 小心 弄坏 别人 东西 应该 主动 赔",
        targetPinyin = "Bù xiǎoxīn nònghuài biérén dōngxi yīnggāi zhǔdòng péi",
        wordChips = listOf("不:Bù", "小心:xiǎoxīn", "弄坏:nònghuài", "别人:biérén", "东西:dōngxi", "应该:yīnggāi", "主动:zhǔdòng", "赔:péi"),
        correctAnswer = "不,小心,弄坏,别人,东西,应该,主动,赔",
        audioToSpeak = "不小心弄坏别人东西，应该主动赔。"
    ),

    Exercise(
        id = "u114_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s3_p1_m1_1", "赔", "péi", "mengganti rugi"),
            MatchPairItem("u114_s3_p1_m1_2", "凭", "píng", "berdasarkan / tunjukkan"),
            MatchPairItem("u114_s3_p1_m1_3", "学生证", "xuéshengzhèng", "kartu pelajar"),
            MatchPairItem("u114_s3_p1_m1_4", "主动", "zhǔdòng", "berinisiatif")
        )
    ),

    Exercise(
        id = "u114_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganti rugi",
        sentenceWithBlank = "赔 (________)",
        targetHanzi = "赔",
        targetPinyin = "péi",
        correctAnswer = "pei",
        keyboardKeys = listOf("p", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "赔"
    ),

    Exercise(
        id = "u114_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siswa dapat membeli tiket setengah harga dengan menunjukkan kartu pelajar.",
        targetHanzi = "学生 凭 学生证 可以 购买 半价 门票",
        targetPinyin = "Xuésheng píng xuéshengzhèng kěyǐ gòumǎi bànjià ménpiào",
        wordChips = listOf("学生:Xuésheng", "凭:píng", "学生证:xuéshengzhèng", "可以:kěyǐ", "购买:gòumǎi", "半价:bànjià", "门票:ménpiào"),
        correctAnswer = "学生,凭,学生证,可以,购买,半价,门票",
        illustrationRes = 0,
        audioToSpeak = "学生凭学生证可以购买半价门票。"
    ),

    Exercise(
        id = "u114_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "说话 做事 要 凭 事实 不能 随便 猜测",
        targetPinyin = "Shuōhuà zuòshì yào píng shìshí bùnéng suíbiàn cāicè",
        targetTranslation = "Kita harus berbicara berdasarkan fakta, tidak boleh menebak sembarangan.",
        correctAnswer = "Shuōhuà zuòshì yào píng shìshí bùnéng suíbiàn cāicè\n说话 做事 要 凭 事实 不能 随便 猜测",
        options = listOf(
            "Shuōhuà zuòshì yào píng shìshí bùnéng suíbiàn cāicè\n说话 做事 要 凭 事实 不能 随便 猜测",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "说话做事要凭事实，不能随便猜测。"
    ),

    Exercise(
        id = "u114_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凭",
        targetPinyin = "píng",
        targetTranslation = "tunjukkan tiket / kartu",
        correctAnswer = "tunjukkan tiket / kartu",
        audioToSpeak = "凭",
        pictureOptions = listOf(
            PictureOption("u114_s3_p1_o7_1", "tunjukkan tiket / kartu", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u114_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u114_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u114_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdasarkan / kartu",
        sentenceWithBlank = "凭 (________)",
        targetHanzi = "凭",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "凭"
    ),

    Exercise(
        id = "u114_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penjual segera meminta maaf dan mengganti paket yang rusak di jalan.",
        targetHanzi = "商家 诚恳 道歉 并 及时 赔 了 新 货",
        targetPinyin = "Shāngjiā chéngkěn dàoqiàn bìng jíshí péi le xīn huò",
        wordChips = listOf("商家:Shāngjiā", "诚恳:chéngkěn", "道歉:dàoqiàn", "并:bìng", "及时:jíshí", "赔:péi", "了:le", "新:xīn", "货:huò"),
        correctAnswer = "商家,诚恳,道歉,并,及时,赔,了,新,货",
        audioToSpeak = "商家诚恳道歉，并及时赔了新货。"
    ),

    Exercise(
        id = "u114_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s3_p1_m2_1", "赔", "péi", "ganti rugi"),
            MatchPairItem("u114_s3_p1_m2_2", "凭", "píng", "berdasarkan"),
            MatchPairItem("u114_s3_p1_m2_3", "半价", "bànjià", "setengah harga"),
            MatchPairItem("u114_s3_p1_m2_4", "事实", "shìshí", "fakta nyata")
        )
    )
)

val bab114Stage3Part2Exercises = listOf(
    Exercise(
        id = "u114_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凭借",
        targetPinyin = "píngjiè",
        targetTranslation = "mengandalkan usaha",
        correctAnswer = "mengandalkan usaha",
        audioToSpeak = "凭借",
        pictureOptions = listOf(
            PictureOption("u114_s3_p2_o1_1", "mengandalkan usaha", "", R.drawable.art_sport_running, true),
            PictureOption("u114_s3_p2_o1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u114_s3_p2_o1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u114_s3_p2_o1_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u114_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan mengandalkan ketekunan, ia akhirnya meraih medali emas.",
        targetHanzi = "他 凭借 多年 的 坚持 终于 赢得 金牌",
        targetPinyin = "Tā píngjiè duōnián de jiānchí zhōngyú yíngdé jīnpái",
        wordChips = listOf("他:Tā", "凭借:píngjiè", "多年:duōnián", "的:de", "坚持:jiānchí", "终于:zhōngyú", "赢得:yíngdé", "金牌:jīnpái"),
        correctAnswer = "他,凭借,多年,的,坚持,终于,赢得,金牌",
        audioToSpeak = "他凭借多年的坚持，终于赢得金牌。"
    ),

    Exercise(
        id = "u114_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s3_p2_m1_1", "凭借", "píngjiè", "mengandalkan"),
            MatchPairItem("u114_s3_p2_m1_2", "贴", "tiē", "menempelkan"),
            MatchPairItem("u114_s3_p2_m1_3", "春联", "chūnlián", "kuplet Imlek"),
            MatchPairItem("u114_s3_p2_m1_4", "金牌", "jīnpái", "medali emas")
        )
    ),

    Exercise(
        id = "u114_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengandalkan",
        sentenceWithBlank = "凭借 (________)",
        targetHanzi = "凭借",
        targetPinyin = "píngjiè",
        correctAnswer = "pingjie",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "凭借"
    ),

    Exercise(
        id = "u114_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjelang Tahun Baru Imlek, semua keluarga menempelkan kuplet merah di pintu.",
        targetHanzi = "春节 前 家家户户 都 在 门上 贴 红 春联",
        targetPinyin = "Chūnjié qián jiājiāhùhù dōu zài ménshang tiē hóng chūnlián",
        wordChips = listOf("春节:Chūnjié", "前:qián", "家家户户:jiājiāhùhù", "都:dōu", "在:zài", "门上:ménshang", "贴:tiē", "红:hóng", "春联:chūnlián"),
        correctAnswer = "春节,前,家家户户,都,在,门上,贴,红,春联",
        illustrationRes = 0,
        audioToSpeak = "春节前，家家户户都在门上贴红春联。"
    ),

    Exercise(
        id = "u114_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这 张 会议 通知 贴 在 公告栏 上",
        targetPinyin = "Qǐng bǎ zhè zhāng huìyì tōngzhī tiē zài gōnggàolán shang",
        targetTranslation = "Tolong tempelkan pemberitahuan rapat ini di papan pengumuman kelas.",
        correctAnswer = "Qǐng bǎ zhè zhāng huìyì tōngzhī tiē zài gōnggàolán shang\n请 把 这 张 会议 通知 贴 在 公告栏 上",
        options = listOf(
            "Qǐng bǎ zhè zhāng huìyì tōngzhī tiē zài gōnggàolán shang\n请 把 这 张 会议 通知 贴 在 公告栏 上",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "请把这张会议通知贴在公告栏上。"
    ),

    Exercise(
        id = "u114_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贴",
        targetPinyin = "tiē",
        targetTranslation = "menempelkan kertas",
        correctAnswer = "menempelkan kertas",
        audioToSpeak = "贴",
        pictureOptions = listOf(
            PictureOption("u114_s3_p2_o7_1", "menempelkan kertas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u114_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u114_s3_p2_o7_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u114_s3_p2_o7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u114_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempelkan",
        sentenceWithBlank = "贴 (________)",
        targetHanzi = "贴",
        targetPinyin = "tiē",
        correctAnswer = "tie",
        keyboardKeys = listOf("t", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "贴"
    ),

    Exercise(
        id = "u114_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbekal pengalaman kaya, tim ini menyelesaikan proyek dengan gemilang.",
        targetHanzi = "团队 凭借 丰富 经验 顺利 完成 任务",
        targetPinyin = "Tuánduì píngjiè fēngfù jīngyàn shùnlì wánchéng rènwu",
        wordChips = listOf("团队:Tuánduì", "凭借:píngjiè", "丰富:fēngfù", "经验:jīngyàn", "顺利:shùnlì", "完成:wánchéng", "任务:rènwu"),
        correctAnswer = "团队,凭借,丰富,经验,顺利,完成,任务",
        audioToSpeak = "团队凭借丰富经验顺利完成了任务。"
    ),

    Exercise(
        id = "u114_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s3_p2_m2_1", "赔", "péi", "mengganti rugi"),
            MatchPairItem("u114_s3_p2_m2_2", "凭", "píng", "berdasarkan"),
            MatchPairItem("u114_s3_p2_m2_3", "凭借", "píngjiè", "mengandalkan"),
            MatchPairItem("u114_s3_p2_m2_4", "贴", "tiē", "menempelkan")
        )
    )
)
