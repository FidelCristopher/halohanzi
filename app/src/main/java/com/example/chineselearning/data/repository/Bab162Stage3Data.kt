package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage3Part1Exercises = listOf(
    Exercise(
        id = "u162_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我提前预约了医生。",
        targetPinyin = "Wǒ tíqián yùyuē le yīshēng.",
        targetTranslation = "Saya sudah membuat janji dokter sebelumnya.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "我:Wǒ", "医生。:yīshēng.", "提前:tíqián", "预约:yùyuē"),
        correctAnswer = "我,提前,预约,了,医生。",
        audioToSpeak = "我提前预约了医生。"
    ),
    Exercise(
        id = "u162_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是我的好伙伴。",
        targetPinyin = "Tā shì wǒde hǎo huǒbàn.",
        targetTranslation = "Dia adalah rekan baik saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "好:hǎo", "是:shì", "伙伴。:huǒbàn.", "我的:wǒde"),
        correctAnswer = "他,是,我的,好,伙伴。",
        audioToSpeak = "他是我的好伙伴。"
    ),
    Exercise(
        id = "u162_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我提前预约了医生。",
        targetPinyin = "Wǒ tíqián yùyuē le yīshēng.",
        targetTranslation = "Saya sudah membuat janji dokter sebelumnya.",
        sentenceWithBlank = "____ 提前 预约 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "医生。:yīshēng.", "了:le", "提前:tíqián"),
        correctAnswer = "我,医生。",
        audioToSpeak = "我提前预约了医生。"
    ),
    Exercise(
        id = "u162_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是我的好伙伴。",
        targetPinyin = "Tā shì wǒde hǎo huǒbàn.",
        targetTranslation = "Dia adalah rekan baik saya.",
        sentenceWithBlank = "____ 是 我的 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "伙伴。:huǒbàn.", "好:hǎo", "是:shì"),
        correctAnswer = "他,伙伴。",
        audioToSpeak = "他是我的好伙伴。"
    ),
    Exercise(
        id = "u162_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签名",
        targetPinyin = "qiānmíng",
        targetTranslation = "Tanda tangan nama",
        correctAnswer = "Tanda tangan nama",
        audioToSpeak = "签名",
        pictureOptions = listOf(
            PictureOption("u162_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s3_p1_opt1_1", "Tanda tangan nama", "", R.drawable.art_eval_trophy, true),
            PictureOption("u162_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u162_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预约",
        targetPinyin = "yùyuē",
        targetTranslation = "Membuat janji / reservasi",
        correctAnswer = "Membuat janji / reservasi",
        audioToSpeak = "预约",
        pictureOptions = listOf(
            PictureOption("u162_s3_p1_opt2_1", "Membuat janji / reservasi", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u162_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u162_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u162_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伙伴",
        targetPinyin = "huǒbàn",
        targetTranslation = "Mitra / rekan",
        correctAnswer = "Mitra / rekan",
        audioToSpeak = "伙伴",
        pictureOptions = listOf(
            PictureOption("u162_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s3_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u162_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u162_s3_p1_q3_pc1_opt1", "Mitra / rekan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u162_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s3_p1_m3_1", "签名", "qiānmíng", "Tanda tangan nama"),
            MatchPairItem("u162_s3_p1_m3_2", "预约", "yùyuē", "Membuat janji / reservasi"),
            MatchPairItem("u162_s3_p1_m3_3", "伙伴", "huǒbàn", "Mitra / rekan")
        )
    ),

    Exercise(
        id = "u162_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tanda tangan nama",
        sentenceWithBlank = "签名 (________)",
        targetHanzi = "签名",
        targetPinyin = "qiānmíng",
        correctAnswer = "qianming",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "签名"
    ),

    Exercise(
        id = "u162_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuat janji / reservasi",
        sentenceWithBlank = "预约 (________)",
        targetHanzi = "预约",
        targetPinyin = "yùyuē",
        correctAnswer = "yuyue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "预约"
    ),

    Exercise(
        id = "u162_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 提前 预约 了 医生。",
        targetPinyin = "Wǒ tíqián yùyuē le yīshēng.",
        targetTranslation = "Saya sudah membuat janji dokter sebelumnya.",
        correctAnswer = "Saya sudah membuat janji dokter sebelumnya.",
        audioToSpeak = "我提前预约了医生。",
        options = listOf(
            "Saya sudah membuat janji dokter sebelumnya.",
            "Setelah selesai membaca baru tanda tangan.",
            "Dia adalah rekan baik saya.",
            "Tolong beri saya tanda tangan!"
        )
    ),

    Exercise(
        id = "u162_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 是 我的 好 伙伴。",
        targetPinyin = "Tā shì wǒde hǎo huǒbàn.",
        targetTranslation = "Dia adalah rekan baik saya.",
        correctAnswer = "Dia adalah rekan baik saya.",
        illustrationRes = 0,
        audioToSpeak = "他是我的好伙伴。",
        options = listOf(
            "Dia adalah rekan baik saya.",
            "Ayah pergi menghadiri rapat bisnis.",
            "Biaya produk ini sangat rendah.",
            "Transaksi ini sangat berhasil."
        )
    ),

    Exercise(
        id = "u162_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah membuat janji dokter sebelumnya.",
        targetHanzi = "我 提前 预约 了 医生。",
        targetPinyin = "Wǒ tíqián yùyuē le yīshēng.",
        wordChips = listOf("了:le", "我:Wǒ", "医生。:yīshēng.", "提前:tíqián", "预约:yùyuē"),
        correctAnswer = "我,提前,预约,了,医生。",
        illustrationRes = 0,
        audioToSpeak = "我提前预约了医生。"
    ),

    Exercise(
        id = "u162_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah rekan baik saya.",
        targetHanzi = "他 是 我的 好 伙伴。",
        targetPinyin = "Tā shì wǒde hǎo huǒbàn.",
        wordChips = listOf("他:Tā", "好:hǎo", "是:shì", "伙伴。:huǒbàn.", "我的:wǒde"),
        correctAnswer = "他,是,我的,好,伙伴。",
        audioToSpeak = "他是我的好伙伴。"
    )
)

val bab162Stage3Part2Exercises = listOf(
    Exercise(
        id = "u162_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预约",
        targetPinyin = "yùyuē",
        targetTranslation = "Membuat janji / reservasi",
        correctAnswer = "Membuat janji / reservasi",
        audioToSpeak = "预约",
        pictureOptions = listOf(
            PictureOption("u162_s3_p2_opt1_1", "Membuat janji / reservasi", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u162_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u162_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u162_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u162_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伙伴",
        targetPinyin = "huǒbàn",
        targetTranslation = "Mitra / rekan",
        correctAnswer = "Mitra / rekan",
        audioToSpeak = "伙伴",
        pictureOptions = listOf(
            PictureOption("u162_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u162_s3_p2_opt2_1", "Mitra / rekan", "", R.drawable.art_two_friends, true),
            PictureOption("u162_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u162_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签名",
        targetPinyin = "qiānmíng",
        targetTranslation = "Tanda tangan nama",
        correctAnswer = "Tanda tangan nama",
        audioToSpeak = "签名",
        pictureOptions = listOf(
            PictureOption("u162_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u162_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u162_s3_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u162_s3_p2_q3_pc1_opt3", "Tanda tangan nama", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u162_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s3_p2_m3_1", "签名", "qiānmíng", "Tanda tangan nama"),
            MatchPairItem("u162_s3_p2_m3_2", "预约", "yùyuē", "Membuat janji / reservasi"),
            MatchPairItem("u162_s3_p2_m3_3", "伙伴", "huǒbàn", "Mitra / rekan")
        )
    ),

    Exercise(
        id = "u162_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membuat janji / reservasi",
        sentenceWithBlank = "预约 (________)",
        targetHanzi = "预约",
        targetPinyin = "yùyuē",
        correctAnswer = "yuyue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "预约"
    ),

    Exercise(
        id = "u162_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mitra / rekan",
        sentenceWithBlank = "伙伴 (________)",
        targetHanzi = "伙伴",
        targetPinyin = "huǒbàn",
        correctAnswer = "huoban",
        keyboardKeys = listOf("h", "u", "o", "b", "a", "n", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "伙伴"
    ),

    Exercise(
        id = "u162_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 签 一个 名吧！",
        targetPinyin = "Qǐng gěi wǒ qiān yígè míngba!",
        targetTranslation = "Tolong beri saya tanda tangan!",
        correctAnswer = "Tolong beri saya tanda tangan!",
        audioToSpeak = "请给我签一个名吧！",
        options = listOf(
            "Tolong beri saya tanda tangan!",
            "Saya sudah membuat janji dokter sebelumnya.",
            "Dia adalah rekan baik saya.",
            "Pergi ke museum itu perlu reservasi terlebih dahulu."
        )
    ),

    Exercise(
        id = "u162_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "去 那个 博物馆 需要 提前 预约。",
        targetPinyin = "Qù nàgè bówùguǎn xūyào tíqián yùyuē.",
        targetTranslation = "Pergi ke museum itu perlu reservasi terlebih dahulu.",
        correctAnswer = "Pergi ke museum itu perlu reservasi terlebih dahulu.",
        illustrationRes = 0,
        audioToSpeak = "去那个博物馆需要提前预约。",
        options = listOf(
            "Pergi ke museum itu perlu reservasi terlebih dahulu.",
            "Biaya produk ini sangat rendah.",
            "Transaksi ini sangat berhasil.",
            "Perusahaan ingin menurunkan biaya produksi."
        )
    ),

    Exercise(
        id = "u162_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong beri saya tanda tangan!",
        targetHanzi = "请 给 我 签 一个 名吧！",
        targetPinyin = "Qǐng gěi wǒ qiān yígè míngba!",
        wordChips = listOf("一个:yígè", "我:wǒ", "名吧！:míngba!", "给:gěi", "请:Qǐng", "签:qiān"),
        correctAnswer = "请,给,我,签,一个,名吧！",
        illustrationRes = 0,
        audioToSpeak = "请给我签一个名吧！"
    ),

    Exercise(
        id = "u162_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pergi ke museum itu perlu reservasi terlebih dahulu.",
        targetHanzi = "去 那个 博物馆 需要 提前 预约。",
        targetPinyin = "Qù nàgè bówùguǎn xūyào tíqián yùyuē.",
        wordChips = listOf("那个:nàgè", "预约。:yùyuē.", "需要:xūyào", "提前:tíqián", "博物馆:bówùguǎn", "去:Qù"),
        correctAnswer = "去,那个,博物馆,需要,提前,预约。",
        audioToSpeak = "去那个博物馆需要提前预约。"
    )
)
