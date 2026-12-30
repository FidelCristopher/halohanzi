package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage1Part1Exercises = listOf(
    Exercise(
        id = "u221_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "保护湿地生态让更多候鸟回来了",
        targetPinyin = "Bǎohù shīdì shēngtài ràng gèng duō hòuniǎo huílái le",
        targetTranslation = "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali.",
        dialogueSpeakerText = "骑自行车上班是非常健康的低碳出行",
        dialogueSpeakerPinyin = "Qí zìxíngchē shàngbān shì fēicháng jiànkāng de dītàn chūxíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "让:ràng", "湿地:shīdì", "生态:shēngtài", "更:gèng", "多:duō", "保护:Bǎohù", "回来:huílái", "候鸟:hòuniǎo"),
        correctAnswer = "保护,湿地,生态,让,更,多,候鸟,回来,了",
        audioToSpeak = "保护湿地生态让更多候鸟回来了"
    ),
    Exercise(
        id = "u221_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "骑自行车上班是非常健康的低碳出行",
        targetPinyin = "Qí zìxíngchē shàngbān shì fēicháng jiànkāng de dītàn chūxíng",
        targetTranslation = "Bersepeda ke kantor adalah perjalanan rendah karbon yang sangat sehat.",
        dialogueSpeakerText = "保护湿地生态让更多候鸟回来了",
        dialogueSpeakerPinyin = "Bǎohù shīdì shēngtài ràng gèng duō hòuniǎo huílái le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "低碳:dītàn", "自行车:zìxíngchē", "出行:chūxíng", "健康:jiànkāng", "骑:Qí", "是:shì", "的:de", "上班:shàngbān"),
        correctAnswer = "骑,自行车,上班,是,非常,健康,的,低碳,出行",
        audioToSpeak = "骑自行车上班是非常健康的低碳出行"
    ),
    Exercise(
        id = "u221_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "保护湿地生态让更多候鸟回来了",
        targetPinyin = "Bǎohù shīdì shēngtài ràng gèng duō hòuniǎo huílái le",
        targetTranslation = "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali.",
        sentenceWithBlank = "____ 湿地 生态 让 更 多 候鸟 回来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("保护:Bǎohù", "了:le", "让:ràng", "湿地:shīdì"),
        correctAnswer = "保护,了",
        audioToSpeak = "保护湿地生态让更多候鸟回来了"
    ),
    Exercise(
        id = "u221_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "骑自行车上班是非常健康的低碳出行",
        targetPinyin = "Qí zìxíngchē shàngbān shì fēicháng jiànkāng de dītàn chūxíng",
        targetTranslation = "Bersepeda ke kantor adalah perjalanan rendah karbon yang sangat sehat.",
        sentenceWithBlank = "____ 自行车 上班 是 非常 健康 的 低碳 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("骑:Qí", "出行:chūxíng", "非常:fēicháng", "低碳:dītàn"),
        correctAnswer = "骑,出行",
        audioToSpeak = "骑自行车上班是非常健康的低碳出行"
    ),
    Exercise(
        id = "u221_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生态",
        targetPinyin = "shēngtài",
        targetTranslation = "ekologi / ekosistem",
        correctAnswer = "ekologi / ekosistem",
        audioToSpeak = "生态",
        pictureOptions = listOf(
            PictureOption("u221_s1_p1_opt1_1", "ekologi / ekosistem", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u221_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u221_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低碳",
        targetPinyin = "dītàn",
        targetTranslation = "rendah karbon",
        correctAnswer = "rendah karbon",
        audioToSpeak = "低碳",
        pictureOptions = listOf(
            PictureOption("u221_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u221_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u221_s1_p1_opt2_1", "rendah karbon", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u221_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绿化",
        targetPinyin = "lǜhuà",
        targetTranslation = "penghijauan",
        correctAnswer = "penghijauan",
        audioToSpeak = "绿化",
        pictureOptions = listOf(
            PictureOption("u221_s1_p1_q3_pc1_opt2", "penghijauan", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u221_s1_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u221_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u221_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s1_p1_m3_1", "生态", "shēngtài", "ekologi / ekosistem"),
            MatchPairItem("u221_s1_p1_m3_2", "低碳", "dītàn", "rendah karbon"),
            MatchPairItem("u221_s1_p1_m3_3", "绿化", "lǜhuà", "penghijauan")
        )
    ),

    Exercise(
        id = "u221_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekologi / ekosistem",
        sentenceWithBlank = "生态 (________)",
        targetHanzi = "生态",
        targetPinyin = "shēngtài",
        correctAnswer = "shengtai",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "t", "a", "i", "o", "u", "l", "m"),
        audioToSpeak = "生态"
    ),

    Exercise(
        id = "u221_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rendah karbon",
        sentenceWithBlank = "低碳 (________)",
        targetHanzi = "低碳",
        targetPinyin = "dītàn",
        correctAnswer = "ditan",
        keyboardKeys = listOf("d", "i", "t", "a", "n", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "低碳"
    ),

    Exercise(
        id = "u221_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 湿地 生态 让 更 多 候鸟 回来 了",
        targetPinyin = "Bǎohù shīdì shēngtài ràng gèng duō hòuniǎo huílái le",
        targetTranslation = "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali.",
        correctAnswer = "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali.",
        audioToSpeak = "保护湿地生态让更多候鸟回来了",
        options = listOf(
            "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali.",
            "Pabrik wajib mengontrol ketat standar emisi gas buang.",
            "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
            "Energi angin dan surya keduanya termasuk sumber daya terbarukan."
        )
    ),

    Exercise(
        id = "u221_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "骑 自行车 上班 是 非常 健康 的 低碳 出行",
        targetPinyin = "Qí zìxíngchē shàngbān shì fēicháng jiànkāng de dītàn chūxíng",
        targetTranslation = "Bersepeda ke kantor adalah perjalanan rendah karbon yang sangat sehat.",
        correctAnswer = "Bersepeda ke kantor adalah perjalanan rendah karbon yang sangat sehat.",
        illustrationRes = 0,
        audioToSpeak = "骑自行车上班是非常健康的低碳出行",
        options = listOf(
            "Bersepeda ke kantor adalah perjalanan rendah karbon yang sangat sehat.",
            "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
            "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang."
        )
    ),

    Exercise(
        id = "u221_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melindungi ekosistem lahan basah membuat lebih banyak burung migran kembali.",
        targetHanzi = "保护 湿地 生态 让 更 多 候鸟 回来 了",
        targetPinyin = "Bǎohù shīdì shēngtài ràng gèng duō hòuniǎo huílái le",
        wordChips = listOf("了:le", "让:ràng", "湿地:shīdì", "生态:shēngtài", "更:gèng", "多:duō", "保护:Bǎohù", "回来:huílái", "候鸟:hòuniǎo"),
        correctAnswer = "保护,湿地,生态,让,更,多,候鸟,回来,了",
        illustrationRes = 0,
        audioToSpeak = "保护湿地生态让更多候鸟回来了"
    ),

    Exercise(
        id = "u221_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bersepeda ke kantor adalah perjalanan rendah karbon yang sangat sehat.",
        targetHanzi = "骑 自行车 上班 是 非常 健康 的 低碳 出行",
        targetPinyin = "Qí zìxíngchē shàngbān shì fēicháng jiànkāng de dītàn chūxíng",
        wordChips = listOf("非常:fēicháng", "低碳:dītàn", "自行车:zìxíngchē", "出行:chūxíng", "健康:jiànkāng", "骑:Qí", "是:shì", "的:de", "上班:shàngbān"),
        correctAnswer = "骑,自行车,上班,是,非常,健康,的,低碳,出行",
        audioToSpeak = "骑自行车上班是非常健康的低碳出行"
    )
)

val bab221Stage1Part2Exercises = listOf(
    Exercise(
        id = "u221_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低碳",
        targetPinyin = "dītàn",
        targetTranslation = "rendah karbon",
        correctAnswer = "rendah karbon",
        audioToSpeak = "低碳",
        pictureOptions = listOf(
            PictureOption("u221_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u221_s1_p2_opt1_1", "rendah karbon", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u221_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绿化",
        targetPinyin = "lǜhuà",
        targetTranslation = "penghijauan",
        correctAnswer = "penghijauan",
        audioToSpeak = "绿化",
        pictureOptions = listOf(
            PictureOption("u221_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u221_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u221_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u221_s1_p2_opt2_1", "penghijauan", "", R.drawable.art_eco_recycle, true)
        )
    ),

    Exercise(
        id = "u221_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生态",
        targetPinyin = "shēngtài",
        targetTranslation = "ekologi / ekosistem",
        correctAnswer = "ekologi / ekosistem",
        audioToSpeak = "生态",
        pictureOptions = listOf(
            PictureOption("u221_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u221_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s1_p2_q3_pc1_opt4", "ekologi / ekosistem", "", R.drawable.art_eco_recycle, true),
            PictureOption("u221_s1_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u221_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s1_p2_m3_1", "生态", "shēngtài", "ekologi / ekosistem"),
            MatchPairItem("u221_s1_p2_m3_2", "低碳", "dītàn", "rendah karbon"),
            MatchPairItem("u221_s1_p2_m3_3", "绿化", "lǜhuà", "penghijauan")
        )
    ),

    Exercise(
        id = "u221_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rendah karbon",
        sentenceWithBlank = "低碳 (________)",
        targetHanzi = "低碳",
        targetPinyin = "dītàn",
        correctAnswer = "ditan",
        keyboardKeys = listOf("d", "i", "t", "a", "n", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "低碳"
    ),

    Exercise(
        id = "u221_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penghijauan",
        sentenceWithBlank = "绿化 (________)",
        targetHanzi = "绿化",
        targetPinyin = "lǜhuà",
        correctAnswer = "luhua",
        keyboardKeys = listOf("l", "u", "h", "a", "e", "i", "o", "n", "g", "s", "t", "m"),
        audioToSpeak = "绿化"
    ),

    Exercise(
        id = "u221_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 的 绿化 面积 很 大 空气 特别 清新",
        targetPinyin = "Xiǎoqū de lǜhuà miànjī hěn dà kōngqì tèbié qīngxīn",
        targetTranslation = "Area penghijauan kompleks sangat luas, udaranya sangat segar.",
        correctAnswer = "Area penghijauan kompleks sangat luas, udaranya sangat segar.",
        audioToSpeak = "小区的绿化面积很大空气特别清新",
        options = listOf(
            "Area penghijauan kompleks sangat luas, udaranya sangat segar.",
            "Kertas bekas dan botol plastik setelah didaur ulang bisa dipakai kembali.",
            "Energi angin dan surya keduanya termasuk sumber daya terbarukan.",
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan."
        )
    ),

    Exercise(
        id = "u221_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "越来越多 的 年轻人 支持 低碳 环保 生活",
        targetPinyin = "Yuèláiyuèduō de niánqīngrén zhīchí dītàn huánbǎo shēnghuó",
        targetTranslation = "Semakin banyak anak muda mendukung gaya hidup ramah lingkungan rendah karbon.",
        correctAnswer = "Semakin banyak anak muda mendukung gaya hidup ramah lingkungan rendah karbon.",
        illustrationRes = 0,
        audioToSpeak = "越来越多的年轻人支持低碳环保生活",
        options = listOf(
            "Semakin banyak anak muda mendukung gaya hidup ramah lingkungan rendah karbon.",
            "Buku catatan ini dibuat dari kertas daur ulang ramah lingkungan.",
            "Belajar bahasa membutuhkan kesabaran dan ketekunan jangka panjang.",
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum."
        )
    ),

    Exercise(
        id = "u221_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Area penghijauan kompleks sangat luas, udaranya sangat segar.",
        targetHanzi = "小区 的 绿化 面积 很 大 空气 特别 清新",
        targetPinyin = "Xiǎoqū de lǜhuà miànjī hěn dà kōngqì tèbié qīngxīn",
        wordChips = listOf("很:hěn", "面积:miànjī", "小区:Xiǎoqū", "空气:kōngqì", "的:de", "大:dà", "特别:tèbié", "清新:qīngxīn", "绿化:lǜhuà"),
        correctAnswer = "小区,的,绿化,面积,很,大,空气,特别,清新",
        illustrationRes = 0,
        audioToSpeak = "小区的绿化面积很大空气特别清新"
    ),

    Exercise(
        id = "u221_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak anak muda mendukung gaya hidup ramah lingkungan rendah karbon.",
        targetHanzi = "越来越多 的 年轻人 支持 低碳 环保 生活",
        targetPinyin = "Yuèláiyuèduō de niánqīngrén zhīchí dītàn huánbǎo shēnghuó",
        wordChips = listOf("支持:zhīchí", "环保:huánbǎo", "的:de", "年轻人:niánqīngrén", "低碳:dītàn", "生活:shēnghuó", "越来越多:Yuèláiyuèduō"),
        correctAnswer = "越来越多,的,年轻人,支持,低碳,环保,生活",
        audioToSpeak = "越来越多的年轻人支持低碳环保生活"
    )
)
