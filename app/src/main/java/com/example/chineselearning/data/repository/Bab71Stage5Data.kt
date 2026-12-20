package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 71: Belanja, Harga & Transaksi Konsumen - STAGE 5
// =========================================================================

val bab71Stage5Part1Exercises = listOf(
    Exercise(
        id = "u71_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "少量",
        targetPinyin = "shǎoliàng",
        targetTranslation = "jumlah sedikit",
        correctAnswer = "jumlah sedikit",
        audioToSpeak = "少量",
        pictureOptions = listOf(
            PictureOption("u71_s5_p1_opt1_1", "jumlah sedikit", "", R.drawable.art_food_cup, true),
            PictureOption("u71_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u71_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u71_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u71_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Edisi terbatas buku ini di toko hanya tersisa dalam jumlah sedikit.",
        targetHanzi = "这本 纪念版 图书 店里 只 剩 少量 库存",
        targetPinyin = "Zhèběn jìniànbǎn túshū diànlǐ zhǐ shèng shǎoliàng kùcún",
        wordChips = listOf("这本:Zhèběn", "纪念版:jìniànbǎn", "图书:túshū", "店里:diànlǐ", "只:zhǐ", "剩:shèng", "少量:shǎoliàng", "库存:kùcún"),
        correctAnswer = "这本,纪念版,图书,店里,只,剩,少量,库存",
        audioToSpeak = "这本纪念版图书店里只剩少量库存。"
    ),

    Exercise(
        id = "u71_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s5_p1_m3_1", "少量", "shǎoliàng", "jumlah sedikit"),
            MatchPairItem("u71_s5_p1_m3_2", "收费", "shōufèi", "memungut biaya"),
            MatchPairItem("u71_s5_p1_m3_3", "停车", "tíngchē", "parkir kendaraan"),
            MatchPairItem("u71_s5_p1_m3_4", "透明", "tòumíng", "transparan")
        )
    ),

    Exercise(
        id = "u71_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah sedikit",
        sentenceWithBlank = "少量 (________)",
        targetHanzi = "少量",
        targetPinyin = "shǎoliàng",
        correctAnswer = "shaoliang",
        keyboardKeys = listOf("s", "h", "a", "o", "l", "i", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "少量"
    ),

    Exercise(
        id = "u71_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Standar tarif parkir di pusat perbelanjaan ini tertera sangat transparan.",
        targetHanzi = "这个 商场 停车场 的 收费 标准 十分 透明",
        targetPinyin = "Zhège shāngchǎng tíngchēchǎng de shōufèi biāozhǔn shífēn tòumíng",
        wordChips = listOf("这个:Zhège", "商场:shāngchǎng", "停车场:tíngchēchǎng", "的:de", "收费:shōufèi", "标准:biāozhǔn", "十分:shífēn", "透明:tòumíng"),
        correctAnswer = "这个,商场,停车场,的,收费,标准,十分,透明",
        illustrationRes = 0,
        audioToSpeak = "这个商场停车场的收费标准十分透明。"
    ),

    Exercise(
        id = "u71_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 今天 的 汉语 体验课 需要 收费 吗 ？",
        targetPinyin = "Qǐngwèn jīntiān de Hànyǔ tǐyànkè xūyào shōufèi ma ?",
        targetTranslation = "Apakah kursus percobaan bahasa Mandarin hari ini dipungut biaya?",
        correctAnswer = "Qǐngwèn jīntiān de Hànyǔ tǐyànkè xūyào shōufèi ma ?\n请问 今天 的 汉语 体验课 需要 收费 吗 ？",
        options = listOf(
            "Qǐngwèn jīntiān de Hànyǔ tǐyànkè xūyào shōufèi ma ?\n请问 今天 的 汉语 体验课 需要 收费 吗 ？",
            "Qǐngwèn míngtiān de guójì hángbān zhǔnshí qǐfēi ma ?\n请问 明天 的 国际 航班 准时 起飞 吗 ？",
            "Qǐngwèn fùjìn de shèqū yīyuàn zhōumò kāimén ma ?\n请问 附近 的 社区 医院 周末 开门 吗 ？"
        ),
        audioToSpeak = "请问今天的汉语体验课需要收费吗？"
    ),

    Exercise(
        id = "u71_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收费",
        targetPinyin = "shōufèi",
        targetTranslation = "memungut biaya",
        correctAnswer = "memungut biaya",
        audioToSpeak = "收费",
        pictureOptions = listOf(
            PictureOption("u71_s5_p1_opt7_1", "memungut biaya", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u71_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u71_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u71_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u71_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memungut biaya",
        sentenceWithBlank = "收费 (________)",
        targetHanzi = "收费",
        targetPinyin = "shōufèi",
        correctAnswer = "shoufei",
        keyboardKeys = listOf("s", "h", "o", "u", "f", "e", "i", "a", "b", "d", "g", "j"),
        audioToSpeak = "收费"
    ),

    Exercise(
        id = "u71_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat memasak sup ini cukup tambahkan sedikit garam saja.",
        targetHanzi = "煮 这道 汤 时 只需 加入 少量 盐 就 行",
        targetPinyin = "Zhǔ zhèdào tāng shí zhǐxū jiārù shǎoliàng yán jiù xíng",
        wordChips = listOf("煮:Zhǔ", "这道:zhèdào", "汤:tāng", "时:shí", "只需:zhǐxū", "加入:jiārù", "少量:shǎoliàng", "盐:yán", "就:jiù", "行:xíng"),
        correctAnswer = "煮,这道,汤,时,只需,加入,少量,盐,就,行",
        audioToSpeak = "煮这道汤时只需加入少量盐就行。"
    ),

    Exercise(
        id = "u71_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s5_p1_m10_1", "少量", "shǎoliàng", "jumlah sedikit"),
            MatchPairItem("u71_s5_p1_m10_2", "收费", "shōufèi", "memungut biaya"),
            MatchPairItem("u71_s5_p1_m10_3", "库存", "kùcún", "stok barang"),
            MatchPairItem("u71_s5_p1_m10_4", "标准", "biāozhǔn", "standar / tarif")
        )
    )
)

val bab71Stage5Part2Exercises = listOf(
    Exercise(
        id = "u71_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现金",
        targetPinyin = "xiànjīn",
        targetTranslation = "uang tunai",
        correctAnswer = "uang tunai",
        audioToSpeak = "现金",
        pictureOptions = listOf(
            PictureOption("u71_s5_p2_opt1_1", "uang tunai", "", R.drawable.art_yuan_currency, true),
            PictureOption("u71_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u71_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u71_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u71_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat bepergian ke luar kota sebaiknya tetap membawa sedikit uang tunai.",
        targetHanzi = "外出 旅游 时 最好 还是 带上 少量 现金",
        targetPinyin = "Wàichū lǚyóu shí zuìhǎo háishì dàishàng shǎoliàng xiànjīn",
        wordChips = listOf("外出:Wàichū", "旅游:lǚyóu", "时:shí", "最好:zuìhǎo", "还是:háishì", "带上:dàishàng", "少量:shǎoliàng", "现金:xiànjīn"),
        correctAnswer = "外出,旅游,时,最好,还是,带上,少量,现金",
        audioToSpeak = "外出旅游时最好还是带上少量现金。"
    ),

    Exercise(
        id = "u71_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s5_p2_m3_1", "现金", "xiànjīn", "uang tunai"),
            MatchPairItem("u71_s5_p2_m3_2", "重视", "zhòngshì", "mementingkan / menghargai"),
            MatchPairItem("u71_s5_p2_m3_3", "信誉", "xìnyù", "reputasi / kepercayaan"),
            MatchPairItem("u71_s5_p2_m3_4", "反馈", "fǎnkuì", "masukan / umpan balik")
        )
    ),

    Exercise(
        id = "u71_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "uang tunai",
        sentenceWithBlank = "现金 (________)",
        targetHanzi = "现金",
        targetPinyin = "xiànjīn",
        correctAnswer = "xianjin",
        keyboardKeys = listOf("x", "i", "a", "n", "j", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "现金"
    ),

    Exercise(
        id = "u71_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan sangat mementingkan masukan serta pengalaman belanja setiap pelanggan.",
        targetHanzi = "公司 非常 重视 每位 顾客 的 购物 体验",
        targetPinyin = "Gōngsī fēicháng zhòngshì měiwèi gùkè de gòuwù tǐyàn",
        wordChips = listOf("公司:Gōngsī", "非常:fēicháng", "重视:zhòngshì", "每位:měiwèi", "顾客:gùkè", "的:de", "购物:gòuwù", "体验:tǐyàn"),
        correctAnswer = "公司,非常,重视,每位,顾客,的,购物,体验",
        illustrationRes = 0,
        audioToSpeak = "公司非常重视每位顾客的购物体验。"
    ),

    Exercise(
        id = "u71_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 老字号 商店 非常 重视 商业 信誉 。",
        targetPinyin = "Zhèjiā lǎozìhào shāngdiàn fēicháng zhòngshì shāngyè xìnyù .",
        targetTranslation = "Toko lama ini sangat menjaga reputasi dan kualitas pelayanannya.",
        correctAnswer = "Zhèjiā lǎozìhào shāngdiàn fēicháng zhòngshì shāngyè xìnyù .\n这家 老字号 商店 非常 重视 商业 信誉 。",
        options = listOf(
            "Zhèjiā lǎozìhào shāngdiàn fēicháng zhòngshì shāngyè xìnyù .\n这家 老字号 商店 非常 重视 商业 信誉 。",
            "Zhèwèi tǐyù jiàoliàn měitiān jiānchí dàilǐng duìyuán pǎobù .\n这位 体育 教练 每天 坚持 带领 队员 跑步 。",
            "Zhèsuǒ dàxué túshūguǎn guǎncáng túshū fēicháng fēngfù .\n这所 大学 图书馆 馆藏 图书 非常 丰富 。"
        ),
        audioToSpeak = "这家老字号商店非常重视商业信誉。"
    ),

    Exercise(
        id = "u71_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重视",
        targetPinyin = "zhòngshì",
        targetTranslation = "mementingkan / menghargai",
        correctAnswer = "mementingkan / menghargai",
        audioToSpeak = "重视",
        pictureOptions = listOf(
            PictureOption("u71_s5_p2_opt7_1", "mementingkan / menghargai", "", R.drawable.art_rel_care, true),
            PictureOption("u71_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u71_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u71_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u71_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mementingkan / menghargai",
        sentenceWithBlank = "重视 (________)",
        targetHanzi = "重视",
        targetPinyin = "zhòngshì",
        correctAnswer = "zhongshi",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "s", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "重视"
    ),

    Exercise(
        id = "u71_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ini banyak konsumen jarang menggunakan uang tunai untuk berbelanja.",
        targetHanzi = "如今 许多 消费者 购物 很少 使用 现金 了",
        targetPinyin = "Rújīn xǔduō xiāofèizhě gòuwù hěnshǎo shǐyòng xiànjīn le",
        wordChips = listOf("如今:Rújīn", "许多:xǔduō", "消费者:xiāofèizhě", "购物:gòuwù", "很少:hěnshǎo", "使用:shǐyòng", "现金:xiànjīn", "了:le"),
        correctAnswer = "如今,许多,消费者,购物,很少,使用,现金,了",
        audioToSpeak = "如今许多消费者购物很少使用现金了。"
    ),

    Exercise(
        id = "u71_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u71_s5_p2_m10_1", "少量", "shǎoliàng", "jumlah sedikit"),
            MatchPairItem("u71_s5_p2_m10_2", "收费", "shōufèi", "memungut biaya"),
            MatchPairItem("u71_s5_p2_m10_3", "现金", "xiànjīn", "uang tunai"),
            MatchPairItem("u71_s5_p2_m10_4", "重视", "zhòngshì", "mementingkan")
        )
    )
)
