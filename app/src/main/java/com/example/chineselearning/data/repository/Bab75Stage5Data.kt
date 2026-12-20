package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 75: Investasi, Pendapatan & Pembangunan Ekonomi - STAGE 5
// =========================================================================

val bab75Stage5Part1Exercises = listOf(
    Exercise(
        id = "u75_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下降",
        targetPinyin = "xiàjiàng",
        targetTranslation = "menurun / turun",
        correctAnswer = "menurun / turun",
        audioToSpeak = "下降",
        pictureOptions = listOf(
            PictureOption("u75_s5_p1_opt1_1", "menurun / turun", "", R.drawable.art_pos_down, true),
            PictureOption("u75_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u75_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u75_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini biaya produksi perusahaan menurun sebesar sepuluh persen.",
        targetHanzi = "今年 公司 的 运营 成本 下降 了 百分之十",
        targetPinyin = "Jīnnián gōngsī de yùnyíng chéngběn xiàjiàng le bǎifēnzhīshí",
        wordChips = listOf("今年:Jīnnián", "公司:gōngsī", "的:de", "运营:yùnyíng", "成本:chéngběn", "下降:xiàjiàng", "了:le", "百分之十:bǎifēnzhīshí"),
        correctAnswer = "今年,公司,的,运营,成本,下降,了,百分之十",
        audioToSpeak = "今年公司的运营成本下降了百分之十。"
    ),

    Exercise(
        id = "u75_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s5_p1_m3_1", "下降", "xiàjiàng", "menurun / turun"),
            MatchPairItem("u75_s5_p1_m3_2", "增加", "zēngjiā", "menambah / meningkat"),
            MatchPairItem("u75_s5_p1_m3_3", "就业", "jiùyè", "lapangan kerja"),
            MatchPairItem("u75_s5_p1_m3_4", "比例", "bǐlì", "proporsi / rasio")
        )
    ),

    Exercise(
        id = "u75_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menurun / turun",
        sentenceWithBlank = "下降 (________)",
        targetHanzi = "下降",
        targetPinyin = "xiàjiàng",
        correctAnswer = "xiajiang",
        keyboardKeys = listOf("x", "i", "a", "j", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "下降"
    ),

    Exercise(
        id = "u75_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembangunan kawasan industri baru menambah banyak lapangan kerja bagi warga.",
        targetHanzi = "新 园区 建设 为 当地 增加 了 大量 就业 机会",
        targetPinyin = "Xīn yuánqū jiànshè wèi dāngdì zēngjiā le dàliàng jiùyè jīhuì",
        wordChips = listOf("新:Xīn", "园区:yuánqū", "建设:jiànshè", "为:wèi", "当地:dāngdì", "增加:zēngjiā", "了:le", "大量:dàliàng", "就业:jiùyè", "机会:jīhuì"),
        correctAnswer = "新,园区,建设,为,当地,增加,了,大量,就业,机会",
        illustrationRes = 0,
        audioToSpeak = "新园区建设为当地增加了大量就业机会。"
    ),

    Exercise(
        id = "u75_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 订单 不断 增加 ， 工厂 决定 招聘 新 员工 。",
        targetPinyin = "Suízhe dìngdān búduàn zēngjiā , gōngchǎng juédìng zhāopìn xīn yuángōng .",
        targetTranslation = "Dengan bertambahnya pesanan, pabrik perlu menambah tenaga kerja.",
        correctAnswer = "Suízhe dìngdān búduàn zēngjiā , gōngchǎng juédìng zhāopìn xīn yuángōng .\n随着 订单 不断 增加 ， 工厂 决定 招聘 新 员工 。",
        options = listOf(
            "Suízhe dìngdān búduàn zēngjiā , gōngchǎng juédìng zhāopìn xīn yuángōng .\n随着 订单 不断 增加 ， 工厂 决定 招聘 新 员工 。",
            "Suízhe chūntiān qiāoqiāo dàolái , gōngyuán lǐmiàn kāimǎn xiānyàn huāduǒ .\n随着 春天 悄悄 到来 ， 公园 里面 开满 鲜艳 花朵 。",
            "Suízhe yīnyuè huǎnhuǎn xiǎngqǐ , wǔtái dēngguāng biànde shífēn xuànlì .\n随着 音乐 缓缓 响起 ， 舞台 灯光 变得 十分 绚丽 。"
        ),
        audioToSpeak = "随着订单不断增加，工厂决定招聘新员工。"
    ),

    Exercise(
        id = "u75_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增加",
        targetPinyin = "zēngjiā",
        targetTranslation = "menambah / meningkat",
        correctAnswer = "menambah / meningkat",
        audioToSpeak = "增加",
        pictureOptions = listOf(
            PictureOption("u75_s5_p1_opt7_1", "menambah / meningkat", "", R.drawable.art_pos_up, true),
            PictureOption("u75_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u75_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u75_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambah / meningkat",
        sentenceWithBlank = "增加 (________)",
        targetHanzi = "增加",
        targetPinyin = "zēngjiā",
        correctAnswer = "zengjia",
        keyboardKeys = listOf("z", "e", "n", "g", "j", "i", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "增加"
    ),

    Exercise(
        id = "u75_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena perubahan musim, harga beberapa produk pertanian sedikit menurun.",
        targetHanzi = "由于 季节 变化 部分 农产品 价格 有所 下降",
        targetPinyin = "Yóuyú jìjié biànhuà bùfen nóngchǎnpǐn jiàgé yǒusuǒ xiàjiàng",
        wordChips = listOf("由于:Yóuyú", "季节:jìjié", "变化:biànhuà", "部分:bùfen", "农产品:nóngchǎnpǐn", "价格:jiàgé", "有所:yǒusuǒ", "下降:xiàjiàng"),
        correctAnswer = "由于,季节,变化,部分,农产品,价格,有所,下降",
        audioToSpeak = "由于季节变化，部分农产品价格有所下降。"
    ),

    Exercise(
        id = "u75_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s5_p1_m10_1", "下降", "xiàjiàng", "menurun"),
            MatchPairItem("u75_s5_p1_m10_2", "增加", "zēngjiā", "menambah"),
            MatchPairItem("u75_s5_p1_m10_3", "订单", "dìngdān", "pesanan"),
            MatchPairItem("u75_s5_p1_m10_4", "当地", "dāngdì", "setempat / lokal")
        )
    )
)

val bab75Stage5Part2Exercises = listOf(
    Exercise(
        id = "u75_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "增长",
        targetPinyin = "zēngzhǎng",
        targetTranslation = "bertumbuh / meningkat",
        correctAnswer = "bertumbuh / meningkat",
        audioToSpeak = "增长",
        pictureOptions = listOf(
            PictureOption("u75_s5_p2_opt1_1", "bertumbuh / meningkat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u75_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u75_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u75_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u75_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Volume ekspor tahun ini bertumbuh sebesar dua puluh persen dibanding tahun lalu.",
        targetHanzi = "今年 出口额 比 去年 增长 了 百分之二十",
        targetPinyin = "Jīnnián chūkǒu'é bǐ qùnián zēngzhǎng le bǎifēnzhī'èrshí",
        wordChips = listOf("今年:Jīnnián", "出口额:chūkǒu'é", "比:bǐ", "去年:qùnián", "增长:zēngzhǎng", "了:le", "百分之二十:bǎifēnzhī'èrshí"),
        correctAnswer = "今年,出口额,比,去年,增长,了,百分之二十",
        audioToSpeak = "今年出口额比去年增长了百分之二十。"
    ),

    Exercise(
        id = "u75_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s5_p2_m3_1", "增长", "zēngzhǎng", "bertumbuh / meningkat"),
            MatchPairItem("u75_s5_p2_m3_2", "至少", "zhìshǎo", "setidaknya"),
            MatchPairItem("u75_s5_p2_m3_3", "稳定", "wěndìng", "stabil"),
            MatchPairItem("u75_s5_p2_m3_4", "储蓄", "chǔxù", "tabungan")
        )
    ),

    Exercise(
        id = "u75_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertumbuh / meningkat",
        sentenceWithBlank = "增长 (________)",
        targetHanzi = "增长",
        targetPinyin = "zēngzhǎng",
        correctAnswer = "zengzhang",
        keyboardKeys = listOf("z", "e", "n", "g", "h", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "增长"
    ),

    Exercise(
        id = "u75_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap bulan sebaiknya kita menabung setidaknya dua puluh persen pendapatan.",
        targetHanzi = "每个月 我们 至少 应该 存下 百分之二十 收入",
        targetPinyin = "Měigèyuè wǒmen zhìshǎo yīnggāi cúnxià bǎifēnzhī'èrshí shōurù",
        wordChips = listOf("每个月:Měigèyuè", "我们:wǒmen", "至少:zhìshǎo", "应该:yīnggāi", "存下:cúnxià", "百分之二十:bǎifēnzhī'èrshí", "收入:shōurù"),
        correctAnswer = "每个月,我们,至少,应该,存下,百分之二十,收入",
        illustrationRes = 0,
        audioToSpeak = "每个月我们至少应该存下百分之二十收入。"
    ),

    Exercise(
        id = "u75_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "完成 这项 大型 工程 至少 需要 半年 时间 。",
        targetPinyin = "Wánchéng zhèxiàng dàxíng gōngchéng zhìshǎo xūyào bànnián shíjiān .",
        targetTranslation = "Untuk menyelesaikan proyek besar ini dibutuhkan waktu setidaknya setengah tahun.",
        correctAnswer = "Wánchéng zhèxiàng dàxíng gōngchéng zhìshǎo xūyào bànnián shíjiān .\n完成 这项 大型 工程 至少 需要 半年 时间 。",
        options = listOf(
            "Wánchéng zhèxiàng dàxíng gōngchéng zhìshǎo xūyào bànnián shíjiān .\n完成 这项 大型 工程 至少 需要 半年 时间 。",
            "Zhǔnbèi zhèzhuō fēngshèng wǎncān dàgài xūyào liǎngxiǎoshí shíjiān .\n准备 这桌 丰盛 晚餐 大概 需要 两小时 时间 。",
            "Bùxíng qiánwǎng fùjìn dìtiězhàn zhǐyào shífēnzhōng shíjiān .\n步行 前往 附近 地铁站 只要 十分钟 时间 。"
        ),
        audioToSpeak = "完成这项大型工程至少需要半年时间。"
    ),

    Exercise(
        id = "u75_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至少",
        targetPinyin = "zhìshǎo",
        targetTranslation = "setidaknya",
        correctAnswer = "setidaknya",
        audioToSpeak = "至少",
        pictureOptions = listOf(
            PictureOption("u75_s5_p2_opt7_1", "setidaknya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u75_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u75_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u75_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u75_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setidaknya / paling sedikit",
        sentenceWithBlank = "至少 (________)",
        targetHanzi = "至少",
        targetPinyin = "zhìshǎo",
        correctAnswer = "zhishao",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "至少"
    ),

    Exercise(
        id = "u75_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekonomi negara kita mempertahankan tren pertumbuhan yang sehat dan stabil.",
        targetHanzi = "经济 保持 着 健康 稳定 的 增长 势头",
        targetPinyin = "Jīngjì bǎochí zhe jiànkāng wěndìng de zēngzhǎng shìtóu",
        wordChips = listOf("经济:Jīngjì", "保持:bǎochí", "着:zhe", "健康:jiànkāng", "稳定:wěndìng", "的:de", "增长:zēngzhǎng", "势头:shìtóu"),
        correctAnswer = "经济,保持,着,健康,稳定,的,增长,势头",
        audioToSpeak = "经济保持着健康稳定的增长势头。"
    ),

    Exercise(
        id = "u75_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s5_p2_m10_1", "下降", "xiàjiàng", "menurun"),
            MatchPairItem("u75_s5_p2_m10_2", "增加", "zēngjiā", "menambah"),
            MatchPairItem("u75_s5_p2_m10_3", "增长", "zēngzhǎng", "bertumbuh"),
            MatchPairItem("u75_s5_p2_m10_4", "至少", "zhìshǎo", "setidaknya")
        )
    )
)
