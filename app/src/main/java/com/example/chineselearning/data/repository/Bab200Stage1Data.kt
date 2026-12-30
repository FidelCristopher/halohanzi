package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage1Part1Exercises = listOf(
    Exercise(
        id = "u200_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "绿色消费已经成为新的生活潮流",
        targetPinyin = "Lǜsè xiāofèi yǐjīng chéngwéi xīn de shēnghuó cháoliú",
        targetTranslation = "Konsumsi ramah lingkungan sudah menjadi tren hidup baru.",
        dialogueSpeakerText = "姐姐穿衣打扮一直很时尚",
        dialogueSpeakerPinyin = "Jiějie chuānyī dǎban yìzhí hěn shíshàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("已经:yǐjīng", "成为:chéngwéi", "新:xīn", "潮流:cháoliú", "生活:shēnghuó", "绿色:Lǜsè", "的:de", "消费:xiāofèi"),
        correctAnswer = "绿色,消费,已经,成为,新,的,生活,潮流",
        audioToSpeak = "绿色消费已经成为新的生活潮流"
    ),
    Exercise(
        id = "u200_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐穿衣打扮一直很时尚",
        targetPinyin = "Jiějie chuānyī dǎban yìzhí hěn shíshàng",
        targetTranslation = "Cara berpakaian kakak perempuan selalu sangat modis.",
        dialogueSpeakerText = "绿色消费已经成为新的生活潮流",
        dialogueSpeakerPinyin = "Lǜsè xiāofèi yǐjīng chéngwéi xīn de shēnghuó cháoliú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打扮:dǎban", "一直:yìzhí", "穿衣:chuānyī", "时尚:shíshàng", "姐姐:Jiějie", "很:hěn"),
        correctAnswer = "姐姐,穿衣,打扮,一直,很,时尚",
        audioToSpeak = "姐姐穿衣打扮一直很时尚"
    ),
    Exercise(
        id = "u200_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "绿色消费已经成为新的生活潮流",
        targetPinyin = "Lǜsè xiāofèi yǐjīng chéngwéi xīn de shēnghuó cháoliú",
        targetTranslation = "Konsumsi ramah lingkungan sudah menjadi tren hidup baru.",
        sentenceWithBlank = "____ 消费 已经 成为 新 的 生活 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("绿色:Lǜsè", "潮流:cháoliú", "已经:yǐjīng", "成为:chéngwéi"),
        correctAnswer = "绿色,潮流",
        audioToSpeak = "绿色消费已经成为新的生活潮流"
    ),
    Exercise(
        id = "u200_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐穿衣打扮一直很时尚",
        targetPinyin = "Jiějie chuānyī dǎban yìzhí hěn shíshàng",
        targetTranslation = "Cara berpakaian kakak perempuan selalu sangat modis.",
        sentenceWithBlank = "____ 穿衣 打扮 一直 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "时尚:shíshàng", "打扮:dǎban", "一直:yìzhí"),
        correctAnswer = "姐姐,时尚",
        audioToSpeak = "姐姐穿衣打扮一直很时尚"
    ),
    Exercise(
        id = "u200_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "潮流",
        targetPinyin = "cháoliú",
        targetTranslation = "tren / arus zaman",
        correctAnswer = "tren / arus zaman",
        audioToSpeak = "潮流",
        pictureOptions = listOf(
            PictureOption("u200_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u200_s1_p1_opt1_1", "tren / arus zaman", "", R.drawable.art_hobby_painting, true),
            PictureOption("u200_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u200_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时尚",
        targetPinyin = "shíshàng",
        targetTranslation = "modis / bergaya",
        correctAnswer = "modis / bergaya",
        audioToSpeak = "时尚",
        pictureOptions = listOf(
            PictureOption("u200_s1_p1_opt2_1", "modis / bergaya", "", R.drawable.art_hobby_painting, true),
            PictureOption("u200_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u200_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u200_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主流",
        targetPinyin = "zhǔliú",
        targetTranslation = "arus utama / mainstream",
        correctAnswer = "arus utama / mainstream",
        audioToSpeak = "主流",
        pictureOptions = listOf(
            PictureOption("u200_s1_p1_q3_pc1_opt4", "arus utama / mainstream", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u200_s1_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u200_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u200_s1_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u200_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s1_p1_m3_1", "潮流", "cháoliú", "tren / arus zaman"),
            MatchPairItem("u200_s1_p1_m3_2", "时尚", "shíshàng", "modis / bergaya"),
            MatchPairItem("u200_s1_p1_m3_3", "主流", "zhǔliú", "arus utama / mainstream")
        )
    ),

    Exercise(
        id = "u200_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tren / arus zaman",
        sentenceWithBlank = "潮流 (________)",
        targetHanzi = "潮流",
        targetPinyin = "cháoliú",
        correctAnswer = "chaoliu",
        keyboardKeys = listOf("c", "h", "a", "o", "l", "i", "u", "e", "n", "g", "s", "t"),
        audioToSpeak = "潮流"
    ),

    Exercise(
        id = "u200_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "modis / bergaya",
        sentenceWithBlank = "时尚 (________)",
        targetHanzi = "时尚",
        targetPinyin = "shíshàng",
        correctAnswer = "shishang",
        keyboardKeys = listOf("s", "h", "i", "a", "n", "g", "e", "o", "u", "t", "l", "m"),
        audioToSpeak = "时尚"
    ),

    Exercise(
        id = "u200_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 消费 已经 成为 新 的 生活 潮流",
        targetPinyin = "Lǜsè xiāofèi yǐjīng chéngwéi xīn de shēnghuó cháoliú",
        targetTranslation = "Konsumsi ramah lingkungan sudah menjadi tren hidup baru.",
        correctAnswer = "Konsumsi ramah lingkungan sudah menjadi tren hidup baru.",
        audioToSpeak = "绿色消费已经成为新的生活潮流",
        options = listOf(
            "Konsumsi ramah lingkungan sudah menjadi tren hidup baru.",
            "Anak muda masa kini lebih memperhatikan kualitas hidup.",
            "Musik klasik tidak akan pernah ketinggalan zaman.",
            "Kuil ini adalah bangunan tertua yang masih ada di daerah ini."
        )
    ),

    Exercise(
        id = "u200_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 穿衣 打扮 一直 很 时尚",
        targetPinyin = "Jiějie chuānyī dǎban yìzhí hěn shíshàng",
        targetTranslation = "Cara berpakaian kakak perempuan selalu sangat modis.",
        correctAnswer = "Cara berpakaian kakak perempuan selalu sangat modis.",
        illustrationRes = 0,
        audioToSpeak = "姐姐穿衣打扮一直很时尚",
        options = listOf(
            "Cara berpakaian kakak perempuan selalu sangat modis.",
            "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
            "Kebiasaan makan utara dan selatan memiliki perbedaan besar."
        )
    ),

    Exercise(
        id = "u200_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konsumsi ramah lingkungan sudah menjadi tren hidup baru.",
        targetHanzi = "绿色 消费 已经 成为 新 的 生活 潮流",
        targetPinyin = "Lǜsè xiāofèi yǐjīng chéngwéi xīn de shēnghuó cháoliú",
        wordChips = listOf("已经:yǐjīng", "成为:chéngwéi", "新:xīn", "潮流:cháoliú", "生活:shēnghuó", "绿色:Lǜsè", "的:de", "消费:xiāofèi"),
        correctAnswer = "绿色,消费,已经,成为,新,的,生活,潮流",
        illustrationRes = 0,
        audioToSpeak = "绿色消费已经成为新的生活潮流"
    ),

    Exercise(
        id = "u200_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara berpakaian kakak perempuan selalu sangat modis.",
        targetHanzi = "姐姐 穿衣 打扮 一直 很 时尚",
        targetPinyin = "Jiějie chuānyī dǎban yìzhí hěn shíshàng",
        wordChips = listOf("打扮:dǎban", "一直:yìzhí", "穿衣:chuānyī", "时尚:shíshàng", "姐姐:Jiějie", "很:hěn"),
        correctAnswer = "姐姐,穿衣,打扮,一直,很,时尚",
        audioToSpeak = "姐姐穿衣打扮一直很时尚"
    )
)

val bab200Stage1Part2Exercises = listOf(
    Exercise(
        id = "u200_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时尚",
        targetPinyin = "shíshàng",
        targetTranslation = "modis / bergaya",
        correctAnswer = "modis / bergaya",
        audioToSpeak = "时尚",
        pictureOptions = listOf(
            PictureOption("u200_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u200_s1_p2_opt1_1", "modis / bergaya", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u200_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主流",
        targetPinyin = "zhǔliú",
        targetTranslation = "arus utama / mainstream",
        correctAnswer = "arus utama / mainstream",
        audioToSpeak = "主流",
        pictureOptions = listOf(
            PictureOption("u200_s1_p2_opt2_1", "arus utama / mainstream", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u200_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u200_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u200_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u200_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "潮流",
        targetPinyin = "cháoliú",
        targetTranslation = "tren / arus zaman",
        correctAnswer = "tren / arus zaman",
        audioToSpeak = "潮流",
        pictureOptions = listOf(
            PictureOption("u200_s1_p2_q3_pc1_opt3", "tren / arus zaman", "", R.drawable.art_hobby_painting, true),
            PictureOption("u200_s1_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u200_s1_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s1_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u200_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s1_p2_m3_1", "潮流", "cháoliú", "tren / arus zaman"),
            MatchPairItem("u200_s1_p2_m3_2", "时尚", "shíshàng", "modis / bergaya"),
            MatchPairItem("u200_s1_p2_m3_3", "主流", "zhǔliú", "arus utama / mainstream")
        )
    ),

    Exercise(
        id = "u200_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "modis / bergaya",
        sentenceWithBlank = "时尚 (________)",
        targetHanzi = "时尚",
        targetPinyin = "shíshàng",
        correctAnswer = "shishang",
        keyboardKeys = listOf("s", "h", "i", "a", "n", "g", "e", "o", "u", "t", "l", "m"),
        audioToSpeak = "时尚"
    ),

    Exercise(
        id = "u200_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arus utama / mainstream",
        sentenceWithBlank = "主流 (________)",
        targetHanzi = "主流",
        targetPinyin = "zhǔliú",
        correctAnswer = "zhuliu",
        keyboardKeys = listOf("z", "h", "u", "l", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主流"
    ),

    Exercise(
        id = "u200_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "移动 支付 已 是 当下 的 主流 方式",
        targetPinyin = "Yídòng zhīfù yǐ shì dāngxià de zhǔliú fāngshì",
        targetTranslation = "Pembayaran seluler sudah menjadi cara arus utama saat ini.",
        correctAnswer = "Pembayaran seluler sudah menjadi cara arus utama saat ini.",
        audioToSpeak = "移动支付已是当下的主流方式",
        options = listOf(
            "Pembayaran seluler sudah menjadi cara arus utama saat ini.",
            "Musik klasik tidak akan pernah ketinggalan zaman.",
            "Kuil ini adalah bangunan tertua yang masih ada di daerah ini.",
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman."
        )
    ),

    Exercise(
        id = "u200_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "年轻 人 总是 喜欢 追随 时尚 潮流",
        targetPinyin = "Niánqīng rén zǒngshì xǐhuan zhuīsuí shíshàng cháoliú",
        targetTranslation = "Anak muda selalu suka mengikuti tren mode.",
        correctAnswer = "Anak muda selalu suka mengikuti tren mode.",
        illustrationRes = 0,
        audioToSpeak = "年轻人总是喜欢追随时尚潮流",
        options = listOf(
            "Anak muda selalu suka mengikuti tren mode.",
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
            "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
            "Taman di musim semi menampilkan suasana penuh kehidupan."
        )
    ),

    Exercise(
        id = "u200_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembayaran seluler sudah menjadi cara arus utama saat ini.",
        targetHanzi = "移动 支付 已 是 当下 的 主流 方式",
        targetPinyin = "Yídòng zhīfù yǐ shì dāngxià de zhǔliú fāngshì",
        wordChips = listOf("是:shì", "已:yǐ", "当下:dāngxià", "的:de", "支付:zhīfù", "移动:Yídòng", "主流:zhǔliú", "方式:fāngshì"),
        correctAnswer = "移动,支付,已,是,当下,的,主流,方式",
        illustrationRes = 0,
        audioToSpeak = "移动支付已是当下的主流方式"
    ),

    Exercise(
        id = "u200_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak muda selalu suka mengikuti tren mode.",
        targetHanzi = "年轻 人 总是 喜欢 追随 时尚 潮流",
        targetPinyin = "Niánqīng rén zǒngshì xǐhuan zhuīsuí shíshàng cháoliú",
        wordChips = listOf("追随:zhuīsuí", "人:rén", "时尚:shíshàng", "潮流:cháoliú", "喜欢:xǐhuan", "年轻:Niánqīng", "总是:zǒngshì"),
        correctAnswer = "年轻,人,总是,喜欢,追随,时尚,潮流",
        audioToSpeak = "年轻人总是喜欢追随时尚潮流"
    )
)
