package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage5Part1Exercises = listOf(
    Exercise(
        id = "u70_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "店里顾客很多。",
        targetPinyin = "Diànlǐ gùkè hěn duō.",
        targetTranslation = "Di toko ada banyak pelanggan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("店里:Diànlǐ", "很:hěn", "顾客:gùkè", "多。:duō."),
        correctAnswer = "店里,顾客,很,多。",
        audioToSpeak = "店里顾客很多。"
    ),
    Exercise(
        id = "u70_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你是会员吗？",
        targetPinyin = "Nǐ shì huìyuán ma?",
        targetTranslation = "Apakah kamu anggota member?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会员:huìyuán", "是:shì", "吗？:ma?", "你:Nǐ"),
        correctAnswer = "你,是,会员,吗？",
        audioToSpeak = "你是会员吗？"
    ),
    Exercise(
        id = "u70_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "店里顾客很多。",
        targetPinyin = "Diànlǐ gùkè hěn duō.",
        targetTranslation = "Di toko ada banyak pelanggan.",
        sentenceWithBlank = "____ 顾客 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("店里:Diànlǐ", "多。:duō.", "很:hěn", "顾客:gùkè"),
        correctAnswer = "店里,多。",
        audioToSpeak = "店里顾客很多。"
    ),
    Exercise(
        id = "u70_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你是会员吗？",
        targetPinyin = "Nǐ shì huìyuán ma?",
        targetTranslation = "Apakah kamu anggota member?",
        sentenceWithBlank = "____ 是 会员 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗？:ma?", "会员:huìyuán", "是:shì"),
        correctAnswer = "你,吗？",
        audioToSpeak = "你是会员吗？"
    ),
    Exercise(
        id = "u70_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顾客",
        targetPinyin = "gùkè",
        targetTranslation = "Pelanggan",
        correctAnswer = "Pelanggan",
        audioToSpeak = "顾客",
        pictureOptions = listOf(
            PictureOption("u70_s5_p1_opt1_1", "Pelanggan", "", R.drawable.art_person_guru, true),
            PictureOption("u70_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u70_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u70_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会员",
        targetPinyin = "huìyuán",
        targetTranslation = "Anggota / member",
        correctAnswer = "Anggota / member",
        audioToSpeak = "会员",
        pictureOptions = listOf(
            PictureOption("u70_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u70_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u70_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u70_s5_p1_opt2_1", "Anggota / member", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u70_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人员",
        targetPinyin = "rényuán",
        targetTranslation = "Personel / staf",
        correctAnswer = "Personel / staf",
        audioToSpeak = "人员",
        pictureOptions = listOf(
            PictureOption("u70_s5_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s5_p1_q3_pc1_opt2", "Personel / staf", "", R.drawable.art_edu_study, true),
            PictureOption("u70_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u70_s5_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u70_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s5_p1_m3_1", "顾客", "gùkè", "Pelanggan"),
            MatchPairItem("u70_s5_p1_m3_2", "会员", "huìyuán", "Anggota / member"),
            MatchPairItem("u70_s5_p1_m3_3", "人员", "rényuán", "Personel / staf")
        )
    ),

    Exercise(
        id = "u70_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelanggan",
        sentenceWithBlank = "顾客 (________)",
        targetHanzi = "顾客",
        targetPinyin = "gùkè",
        correctAnswer = "guke",
        keyboardKeys = listOf("g", "u", "k", "e", "a", "i", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "顾客"
    ),

    Exercise(
        id = "u70_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anggota / member",
        sentenceWithBlank = "会员 (________)",
        targetHanzi = "会员",
        targetPinyin = "huìyuán",
        correctAnswer = "huiyuan",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "会员"
    ),

    Exercise(
        id = "u70_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "店里 顾客 很 多。",
        targetPinyin = "Diànlǐ gùkè hěn duō.",
        targetTranslation = "Di toko ada banyak pelanggan.",
        correctAnswer = "Di toko ada banyak pelanggan.",
        audioToSpeak = "店里顾客很多。",
        options = listOf(
            "Di toko ada banyak pelanggan.",
            "Banyak wartawan datang meliput acara ini.",
            "Ayah saya seorang koki.",
            "Kita pergi makan ke kantin."
        )
    ),

    Exercise(
        id = "u70_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 是 会员 吗？",
        targetPinyin = "Nǐ shì huìyuán ma?",
        targetTranslation = "Apakah kamu anggota member?",
        correctAnswer = "Apakah kamu anggota member?",
        illustrationRes = 0,
        audioToSpeak = "你是会员吗？",
        options = listOf(
            "Apakah kamu anggota member?",
            "Pelayanan para staf sangat baik.",
            "Menjadi anggota bisa menikmati banyak diskon.",
            "Cerita ini sangat menyentuh hati."
        )
    ),

    Exercise(
        id = "u70_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di toko ada banyak pelanggan.",
        targetHanzi = "店里 顾客 很 多。",
        targetPinyin = "Diànlǐ gùkè hěn duō.",
        wordChips = listOf("店里:Diànlǐ", "很:hěn", "顾客:gùkè", "多。:duō."),
        correctAnswer = "店里,顾客,很,多。",
        illustrationRes = 0,
        audioToSpeak = "店里顾客很多。"
    ),

    Exercise(
        id = "u70_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu anggota member?",
        targetHanzi = "你 是 会员 吗？",
        targetPinyin = "Nǐ shì huìyuán ma?",
        wordChips = listOf("会员:huìyuán", "是:shì", "吗？:ma?", "你:Nǐ"),
        correctAnswer = "你,是,会员,吗？",
        audioToSpeak = "你是会员吗？"
    )
)

val bab70Stage5Part2Exercises = listOf(
    Exercise(
        id = "u70_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会员",
        targetPinyin = "huìyuán",
        targetTranslation = "Anggota / member",
        correctAnswer = "Anggota / member",
        audioToSpeak = "会员",
        pictureOptions = listOf(
            PictureOption("u70_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s5_p2_opt1_1", "Anggota / member", "", R.drawable.art_work_clipboard, true),
            PictureOption("u70_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u70_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u70_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人员",
        targetPinyin = "rényuán",
        targetTranslation = "Personel / staf",
        correctAnswer = "Personel / staf",
        audioToSpeak = "人员",
        pictureOptions = listOf(
            PictureOption("u70_s5_p2_opt2_1", "Personel / staf", "", R.drawable.art_edu_study, true),
            PictureOption("u70_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u70_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u70_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u70_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顾客",
        targetPinyin = "gùkè",
        targetTranslation = "Pelanggan",
        correctAnswer = "Pelanggan",
        audioToSpeak = "顾客",
        pictureOptions = listOf(
            PictureOption("u70_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s5_p2_q3_pc1_opt2", "Pelanggan", "", R.drawable.art_person_guru, true),
            PictureOption("u70_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u70_s5_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u70_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s5_p2_m3_1", "顾客", "gùkè", "Pelanggan"),
            MatchPairItem("u70_s5_p2_m3_2", "会员", "huìyuán", "Anggota / member"),
            MatchPairItem("u70_s5_p2_m3_3", "人员", "rényuán", "Personel / staf")
        )
    ),

    Exercise(
        id = "u70_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Anggota / member",
        sentenceWithBlank = "会员 (________)",
        targetHanzi = "会员",
        targetPinyin = "huìyuán",
        correctAnswer = "huiyuan",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "会员"
    ),

    Exercise(
        id = "u70_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Personel / staf",
        sentenceWithBlank = "人员 (________)",
        targetHanzi = "人员",
        targetPinyin = "rényuán",
        correctAnswer = "renyuan",
        keyboardKeys = listOf("r", "e", "n", "y", "u", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "人员"
    ),

    Exercise(
        id = "u70_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 人员 的 服务 很 好。",
        targetPinyin = "Gōngzuò rényuán de fúwù hěn hǎo.",
        targetTranslation = "Pelayanan para staf sangat baik.",
        correctAnswer = "Pelayanan para staf sangat baik.",
        audioToSpeak = "工作人员的服务很好。",
        options = listOf(
            "Pelayanan para staf sangat baik.",
            "Ayah saya seorang koki.",
            "Kita pergi makan ke kantin.",
            "Para pekerja pabrik bekerja sangat keras."
        )
    ),

    Exercise(
        id = "u70_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "成为 会员 可以 享受 很多 优惠。",
        targetPinyin = "Chéngwéi huìyuán kěyǐ xiǎngshòu hěnduō yōuhuì.",
        targetTranslation = "Menjadi anggota bisa menikmati banyak diskon.",
        correctAnswer = "Menjadi anggota bisa menikmati banyak diskon.",
        illustrationRes = 0,
        audioToSpeak = "成为会员可以享受很多优惠。",
        options = listOf(
            "Menjadi anggota bisa menikmati banyak diskon.",
            "Pelayanan para staf sangat baik.",
            "Cerita ini sangat menyentuh hati.",
            "Buku ini layak dibaca."
        )
    ),

    Exercise(
        id = "u70_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelayanan para staf sangat baik.",
        targetHanzi = "工作 人员 的 服务 很 好。",
        targetPinyin = "Gōngzuò rényuán de fúwù hěn hǎo.",
        wordChips = listOf("的:de", "好。:hǎo.", "工作:Gōngzuò", "很:hěn", "服务:fúwù", "人员:rényuán"),
        correctAnswer = "工作,人员,的,服务,很,好。",
        illustrationRes = 0,
        audioToSpeak = "工作人员的服务很好。"
    ),

    Exercise(
        id = "u70_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjadi anggota bisa menikmati banyak diskon.",
        targetHanzi = "成为 会员 可以 享受 很多 优惠。",
        targetPinyin = "Chéngwéi huìyuán kěyǐ xiǎngshòu hěnduō yōuhuì.",
        wordChips = listOf("优惠。:yōuhuì.", "会员:huìyuán", "成为:Chéngwéi", "享受:xiǎngshòu", "可以:kěyǐ", "很多:hěnduō"),
        correctAnswer = "成为,会员,可以,享受,很多,优惠。",
        audioToSpeak = "成为会员可以享受很多优惠。"
    )
)
