package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage2Part1Exercises = listOf(
    Exercise(
        id = "u221_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工厂必须严格控制废气的排放标准",
        targetPinyin = "Gōngchǎng bìxū yángé kòngzhì fèiqì de páifàng biāozhǔn",
        targetTranslation = "Pabrik wajib mengontrol ketat standar emisi gas buang.",
        dialogueSpeakerText = "废纸和塑料瓶回收后可以循环利用",
        dialogueSpeakerPinyin = "Fèizhǐ hé sùliàopíng huíshōu hòu kěyǐ xúnhuán lìyòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("排放:páifàng", "工厂:Gōngchǎng", "必须:bìxū", "严格:yángé", "废气:fèiqì", "的:de", "标准:biāozhǔn", "控制:kòngzhì"),
        correctAnswer = "工厂,必须,严格,控制,废气,的,排放,标准",
        audioToSpeak = "工厂必须严格控制废气的排放标准"
    ),
    Exercise(
        id = "u221_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "废纸和塑料瓶回收后可以循环利用",
        targetPinyin = "Fèizhǐ hé sùliàopíng huíshōu hòu kěyǐ xúnhuán lìyòng",
        targetTranslation = "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
        dialogueSpeakerText = "工厂必须严格控制废气的排放标准",
        dialogueSpeakerPinyin = "Gōngchǎng bìxū yángé kòngzhì fèiqì de páifàng biāozhǔn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("循环:xúnhuán", "利用:lìyòng", "回收:huíshōu", "和:hé", "可以:kěyǐ", "塑料瓶:sùliàopíng", "后:hòu", "废纸:Fèizhǐ"),
        correctAnswer = "废纸,和,塑料瓶,回收,后,可以,循环,利用",
        audioToSpeak = "废纸和塑料瓶回收后可以循环利用"
    ),
    Exercise(
        id = "u221_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工厂必须严格控制废气的排放标准",
        targetPinyin = "Gōngchǎng bìxū yángé kòngzhì fèiqì de páifàng biāozhǔn",
        targetTranslation = "Pabrik wajib mengontrol ketat standar emisi gas buang.",
        sentenceWithBlank = "____ 必须 严格 控制 废气 的 排放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工厂:Gōngchǎng", "标准:biāozhǔn", "排放:páifàng", "必须:bìxū"),
        correctAnswer = "工厂,标准",
        audioToSpeak = "工厂必须严格控制废气的排放标准"
    ),
    Exercise(
        id = "u221_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "废纸和塑料瓶回收后可以循环利用",
        targetPinyin = "Fèizhǐ hé sùliàopíng huíshōu hòu kěyǐ xúnhuán lìyòng",
        targetTranslation = "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
        sentenceWithBlank = "____ 和 塑料瓶 回收 后 可以 循环 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("废纸:Fèizhǐ", "利用:lìyòng", "循环:xúnhuán", "回收:huíshōu"),
        correctAnswer = "废纸,利用",
        audioToSpeak = "废纸和塑料瓶回收后可以循环利用"
    ),
    Exercise(
        id = "u221_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排放",
        targetPinyin = "páifàng",
        targetTranslation = "emisi / pembuangan",
        correctAnswer = "emisi / pembuangan",
        audioToSpeak = "排放",
        pictureOptions = listOf(
            PictureOption("u221_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u221_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u221_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s2_p1_opt1_1", "emisi / pembuangan", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u221_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "循环",
        targetPinyin = "xúnhuán",
        targetTranslation = "siklus / daur ulang",
        correctAnswer = "siklus / daur ulang",
        audioToSpeak = "循环",
        pictureOptions = listOf(
            PictureOption("u221_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u221_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u221_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u221_s2_p1_opt2_1", "siklus / daur ulang", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u221_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再生",
        targetPinyin = "zàishēng",
        targetTranslation = "terbarukan / daur ulang",
        correctAnswer = "terbarukan / daur ulang",
        audioToSpeak = "再生",
        pictureOptions = listOf(
            PictureOption("u221_s2_p1_q3_pc1_opt1", "terbarukan / daur ulang", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u221_s2_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u221_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u221_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s2_p1_m3_1", "排放", "páifàng", "emisi / pembuangan"),
            MatchPairItem("u221_s2_p1_m3_2", "循环", "xúnhuán", "siklus / daur ulang"),
            MatchPairItem("u221_s2_p1_m3_3", "再生", "zàishēng", "terbarukan / daur ulang")
        )
    ),

    Exercise(
        id = "u221_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "emisi / pembuangan",
        sentenceWithBlank = "排放 (________)",
        targetHanzi = "排放",
        targetPinyin = "páifàng",
        correctAnswer = "paifang",
        keyboardKeys = listOf("p", "a", "i", "f", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "排放"
    ),

    Exercise(
        id = "u221_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siklus / daur ulang",
        sentenceWithBlank = "循环 (________)",
        targetHanzi = "循环",
        targetPinyin = "xúnhuán",
        correctAnswer = "xunhuan",
        keyboardKeys = listOf("x", "u", "n", "h", "a", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "循环"
    ),

    Exercise(
        id = "u221_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工厂 必须 严格 控制 废气 的 排放 标准",
        targetPinyin = "Gōngchǎng bìxū yángé kòngzhì fèiqì de páifàng biāozhǔn",
        targetTranslation = "Pabrik wajib mengontrol ketat standar emisi gas buang.",
        correctAnswer = "Pabrik wajib mengontrol ketat standar emisi gas buang.",
        audioToSpeak = "工厂必须严格控制废气的排放标准",
        options = listOf(
            "Pabrik wajib mengontrol ketat standar emisi gas buang.",
            "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
            "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang."
        )
    ),

    Exercise(
        id = "u221_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "废纸 和 塑料瓶 回收 后 可以 循环 利用",
        targetPinyin = "Fèizhǐ hé sùliàopíng huíshōu hòu kěyǐ xúnhuán lìyòng",
        targetTranslation = "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
        correctAnswer = "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
        illustrationRes = 0,
        audioToSpeak = "废纸和塑料瓶回收后可以循环利用",
        options = listOf(
            "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
            "Buku-buku di rak tertata sangat rapi.",
            "Daya tahan baterai ini sangat awet."
        )
    ),

    Exercise(
        id = "u221_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pabrik wajib mengontrol ketat standar emisi gas buang.",
        targetHanzi = "工厂 必须 严格 控制 废气 的 排放 标准",
        targetPinyin = "Gōngchǎng bìxū yángé kòngzhì fèiqì de páifàng biāozhǔn",
        wordChips = listOf("排放:páifàng", "工厂:Gōngchǎng", "必须:bìxū", "严格:yángé", "废气:fèiqì", "的:de", "标准:biāozhǔn", "控制:kòngzhì"),
        correctAnswer = "工厂,必须,严格,控制,废气,的,排放,标准",
        illustrationRes = 0,
        audioToSpeak = "工厂必须严格控制废气的排放标准"
    ),

    Exercise(
        id = "u221_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
        targetHanzi = "废纸 和 塑料瓶 回收 后 可以 循环 利用",
        targetPinyin = "Fèizhǐ hé sùliàopíng huíshōu hòu kěyǐ xúnhuán lìyòng",
        wordChips = listOf("循环:xúnhuán", "利用:lìyòng", "回收:huíshōu", "和:hé", "可以:kěyǐ", "塑料瓶:sùliàopíng", "后:hòu", "废纸:Fèizhǐ"),
        correctAnswer = "废纸,和,塑料瓶,回收,后,可以,循环,利用",
        audioToSpeak = "废纸和塑料瓶回收后可以循环利用"
    )
)

val bab221Stage2Part2Exercises = listOf(
    Exercise(
        id = "u221_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "循环",
        targetPinyin = "xúnhuán",
        targetTranslation = "siklus / daur ulang",
        correctAnswer = "siklus / daur ulang",
        audioToSpeak = "循环",
        pictureOptions = listOf(
            PictureOption("u221_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u221_s2_p2_opt1_1", "siklus / daur ulang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u221_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u221_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u221_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再生",
        targetPinyin = "zàishēng",
        targetTranslation = "terbarukan / daur ulang",
        correctAnswer = "terbarukan / daur ulang",
        audioToSpeak = "再生",
        pictureOptions = listOf(
            PictureOption("u221_s2_p2_opt2_1", "terbarukan / daur ulang", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u221_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u221_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u221_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排放",
        targetPinyin = "páifàng",
        targetTranslation = "emisi / pembuangan",
        correctAnswer = "emisi / pembuangan",
        audioToSpeak = "排放",
        pictureOptions = listOf(
            PictureOption("u221_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u221_s2_p2_q3_pc1_opt1", "emisi / pembuangan", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u221_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s2_p2_m3_1", "排放", "páifàng", "emisi / pembuangan"),
            MatchPairItem("u221_s2_p2_m3_2", "循环", "xúnhuán", "siklus / daur ulang"),
            MatchPairItem("u221_s2_p2_m3_3", "再生", "zàishēng", "terbarukan / daur ulang")
        )
    ),

    Exercise(
        id = "u221_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siklus / daur ulang",
        sentenceWithBlank = "循环 (________)",
        targetHanzi = "循环",
        targetPinyin = "xúnhuán",
        correctAnswer = "xunhuan",
        keyboardKeys = listOf("x", "u", "n", "h", "a", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "循环"
    ),

    Exercise(
        id = "u221_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbarukan / daur ulang",
        sentenceWithBlank = "再生 (________)",
        targetHanzi = "再生",
        targetPinyin = "zàishēng",
        correctAnswer = "zaisheng",
        keyboardKeys = listOf("z", "a", "i", "s", "h", "e", "n", "g", "o", "u", "t", "l"),
        audioToSpeak = "再生"
    ),

    Exercise(
        id = "u221_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "风能 和 太阳能 都 属于 可 再生 资源",
        targetPinyin = "Fēngnéng hé tàiyángnéng dōu shǔyú kě zàishēng zīyuán",
        targetTranslation = "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
        correctAnswer = "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
        audioToSpeak = "风能和太阳能都属于可再生资源",
        options = listOf(
            "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
            "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum."
        )
    ),

    Exercise(
        id = "u221_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 本 笔记本 是 用 环保 再生 纸 做 的",
        targetPinyin = "Zhè běn bǐjìběn shì yòng huánbǎo zàishēng zhǐ zuò de",
        targetTranslation = "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
        correctAnswer = "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "这本笔记本是用环保再生纸做的",
        options = listOf(
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
            "Buku-buku di rak tertata sangat rapi.",
            "Daya tahan baterai ini sangat awet.",
            "Tulisan di gambar terlalu kecil, tolong perbesar sedikit."
        )
    ),

    Exercise(
        id = "u221_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
        targetHanzi = "风能 和 太阳能 都 属于 可 再生 资源",
        targetPinyin = "Fēngnéng hé tàiyángnéng dōu shǔyú kě zàishēng zīyuán",
        wordChips = listOf("再生:zàishēng", "资源:zīyuán", "可:kě", "风能:Fēngnéng", "都:dōu", "太阳能:tàiyángnéng", "和:hé", "属于:shǔyú"),
        correctAnswer = "风能,和,太阳能,都,属于,可,再生,资源",
        illustrationRes = 0,
        audioToSpeak = "风能和太阳能都属于可再生资源"
    ),

    Exercise(
        id = "u221_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
        targetHanzi = "这 本 笔记本 是 用 环保 再生 纸 做 的",
        targetPinyin = "Zhè běn bǐjìběn shì yòng huánbǎo zàishēng zhǐ zuò de",
        wordChips = listOf("笔记本:bǐjìběn", "做:zuò", "再生:zàishēng", "的:de", "是:shì", "纸:zhǐ", "本:běn", "这:Zhè", "用:yòng", "环保:huánbǎo"),
        correctAnswer = "这,本,笔记本,是,用,环保,再生,纸,做,的",
        audioToSpeak = "这本笔记本是用环保再生纸做的"
    )
)
