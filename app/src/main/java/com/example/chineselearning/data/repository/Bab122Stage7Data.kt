package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage7Part1Exercises = listOf(
    Exercise(
        id = "u122_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间非常宝贵。",
        targetPinyin = "Shíjiān fēicháng bǎoguì.",
        targetTranslation = "Waktu sangatlah berharga.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时间:Shíjiān", "宝贵。:bǎoguì.", "非常:fēicháng"),
        correctAnswer = "时间,非常,宝贵。",
        audioToSpeak = "时间非常宝贵。"
    ),
    Exercise(
        id = "u122_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是珍贵的礼物。",
        targetPinyin = "Zhè shì zhēnguì de lǐwù.",
        targetTranslation = "Ini adalah hadiah yang berharga.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "这:Zhè", "是:shì", "珍贵:zhēnguì", "礼物。:lǐwù."),
        correctAnswer = "这,是,珍贵,的,礼物。",
        audioToSpeak = "这是珍贵的礼物。"
    ),
    Exercise(
        id = "u122_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间非常宝贵。",
        targetPinyin = "Shíjiān fēicháng bǎoguì.",
        targetTranslation = "Waktu sangatlah berharga.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "宝贵。:bǎoguì.", "非常:fēicháng", "的:de"),
        correctAnswer = "时间,宝贵。",
        audioToSpeak = "时间非常宝贵。"
    ),
    Exercise(
        id = "u122_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是珍贵的礼物。",
        targetPinyin = "Zhè shì zhēnguì de lǐwù.",
        targetTranslation = "Ini adalah hadiah yang berharga.",
        sentenceWithBlank = "____ 是 珍贵 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "礼物。:lǐwù.", "的:de", "是:shì"),
        correctAnswer = "这,礼物。",
        audioToSpeak = "这是珍贵的礼物。"
    ),
    Exercise(
        id = "u122_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝贵",
        targetPinyin = "bǎoguì",
        targetTranslation = "Berharga",
        correctAnswer = "Berharga",
        audioToSpeak = "宝贵",
        pictureOptions = listOf(
            PictureOption("u122_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u122_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s7_p1_opt1_1", "Berharga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u122_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍贵",
        targetPinyin = "zhēnguì",
        targetTranslation = "Bernilai tinggi / berharga",
        correctAnswer = "Bernilai tinggi / berharga",
        audioToSpeak = "珍贵",
        pictureOptions = listOf(
            PictureOption("u122_s7_p1_opt2_1", "Bernilai tinggi / berharga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u122_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u122_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s7_p1_m3_1", "宝贵", "bǎoguì", "Berharga"),
            MatchPairItem("u122_s7_p1_m3_2", "珍贵", "zhēnguì", "Bernilai tinggi / berharga")
        )
    ),

    Exercise(
        id = "u122_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berharga",
        sentenceWithBlank = "宝贵 (________)",
        targetHanzi = "宝贵",
        targetPinyin = "bǎoguì",
        correctAnswer = "baogui",
        keyboardKeys = listOf("b", "a", "o", "g", "u", "i", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "宝贵"
    ),

    Exercise(
        id = "u122_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bernilai tinggi / berharga",
        sentenceWithBlank = "珍贵 (________)",
        targetHanzi = "珍贵",
        targetPinyin = "zhēnguì",
        correctAnswer = "zhengui",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "u", "i", "a", "o", "s", "t", "l"),
        audioToSpeak = "珍贵"
    ),

    Exercise(
        id = "u122_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 非常 宝贵。",
        targetPinyin = "Shíjiān fēicháng bǎoguì.",
        targetTranslation = "Waktu sangatlah berharga.",
        correctAnswer = "Waktu sangatlah berharga.",
        audioToSpeak = "时间非常宝贵。",
        options = listOf(
            "Waktu sangatlah berharga.",
            "Toko ini memberi diskon besar untuk pelanggan lama.",
            "Ponsel saya sudah kehabisan pulsa.",
            "Biaya wisata kali ini tidak banyak."
        )
    ),

    Exercise(
        id = "u122_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 珍贵 的 礼物。",
        targetPinyin = "Zhè shì zhēnguì de lǐwù.",
        targetTranslation = "Ini adalah hadiah yang berharga.",
        correctAnswer = "Ini adalah hadiah yang berharga.",
        illustrationRes = 0,
        audioToSpeak = "这是珍贵的礼物。",
        options = listOf(
            "Ini adalah hadiah yang berharga.",
            "Pada akhir pekan banyak orang berbelanja di mal.",
            "Waktu sangatlah berharga.",
            "Terima kasih telah memberi saya saran yang begitu berharga."
        )
    ),

    Exercise(
        id = "u122_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu sangatlah berharga.",
        targetHanzi = "时间 非常 宝贵。",
        targetPinyin = "Shíjiān fēicháng bǎoguì.",
        wordChips = listOf("时间:Shíjiān", "宝贵。:bǎoguì.", "非常:fēicháng"),
        correctAnswer = "时间,非常,宝贵。",
        illustrationRes = 0,
        audioToSpeak = "时间非常宝贵。"
    ),

    Exercise(
        id = "u122_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah hadiah yang berharga.",
        targetHanzi = "这 是 珍贵 的 礼物。",
        targetPinyin = "Zhè shì zhēnguì de lǐwù.",
        wordChips = listOf("的:de", "这:Zhè", "是:shì", "珍贵:zhēnguì", "礼物。:lǐwù."),
        correctAnswer = "这,是,珍贵,的,礼物。",
        audioToSpeak = "这是珍贵的礼物。"
    )
)

val bab122Stage7Part2Exercises = listOf(
    Exercise(
        id = "u122_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "珍贵",
        targetPinyin = "zhēnguì",
        targetTranslation = "Bernilai tinggi / berharga",
        correctAnswer = "Bernilai tinggi / berharga",
        audioToSpeak = "珍贵",
        pictureOptions = listOf(
            PictureOption("u122_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u122_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u122_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u122_s7_p2_opt1_1", "Bernilai tinggi / berharga", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宝贵",
        targetPinyin = "bǎoguì",
        targetTranslation = "Berharga",
        correctAnswer = "Berharga",
        audioToSpeak = "宝贵",
        pictureOptions = listOf(
            PictureOption("u122_s7_p2_q2_pc1_opt2", "Berharga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s7_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u122_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u122_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u122_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s7_p2_m2_1", "宝贵", "bǎoguì", "Berharga"),
            MatchPairItem("u122_s7_p2_m2_2", "珍贵", "zhēnguì", "Bernilai tinggi / berharga")
        )
    ),

    Exercise(
        id = "u122_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bernilai tinggi / berharga",
        sentenceWithBlank = "珍贵 (________)",
        targetHanzi = "珍贵",
        targetPinyin = "zhēnguì",
        correctAnswer = "zhengui",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "u", "i", "a", "o", "s", "t", "l"),
        audioToSpeak = "珍贵"
    ),

    Exercise(
        id = "u122_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你给 我 这么 宝贵的 建议。",
        targetPinyin = "Xièxie nǐgěi wǒ zhème bǎoguìde jiànyì.",
        targetTranslation = "Terima kasih telah memberi saya saran yang begitu berharga.",
        correctAnswer = "Terima kasih telah memberi saya saran yang begitu berharga.",
        audioToSpeak = "谢谢你给我这么宝贵的建议。",
        options = listOf(
            "Terima kasih telah memberi saya saran yang begitu berharga.",
            "Ponsel saya sudah kehabisan pulsa.",
            "Biaya wisata kali ini tidak banyak.",
            "Membeli buku ini di internet gratis ongkos kirim."
        )
    ),

    Exercise(
        id = "u122_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这张 老照片 对 爷爷 非常 珍贵。",
        targetPinyin = "Zhèzhāng lǎozhàopiàn duì yéye fēicháng zhēnguì.",
        targetTranslation = "Foto lama ini sangat bernilai bagi kakek.",
        correctAnswer = "Foto lama ini sangat bernilai bagi kakek.",
        illustrationRes = 0,
        audioToSpeak = "这张老照片对爷爷非常珍贵。",
        options = listOf(
            "Foto lama ini sangat bernilai bagi kakek.",
            "Waktu sangatlah berharga.",
            "Ini adalah hadiah yang berharga.",
            "Terima kasih telah memberi saya saran yang begitu berharga."
        )
    ),

    Exercise(
        id = "u122_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih telah memberi saya saran yang begitu berharga.",
        targetHanzi = "谢谢 你给 我 这么 宝贵的 建议。",
        targetPinyin = "Xièxie nǐgěi wǒ zhème bǎoguìde jiànyì.",
        wordChips = listOf("这么:zhème", "宝贵的:bǎoguìde", "谢谢:Xièxie", "我:wǒ", "你给:nǐgěi", "建议。:jiànyì."),
        correctAnswer = "谢谢,你给,我,这么,宝贵的,建议。",
        illustrationRes = 0,
        audioToSpeak = "谢谢你给我这么宝贵的建议。"
    ),

    Exercise(
        id = "u122_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Foto lama ini sangat bernilai bagi kakek.",
        targetHanzi = "这张 老照片 对 爷爷 非常 珍贵。",
        targetPinyin = "Zhèzhāng lǎozhàopiàn duì yéye fēicháng zhēnguì.",
        wordChips = listOf("爷爷:yéye", "老照片:lǎozhàopiàn", "这张:Zhèzhāng", "非常:fēicháng", "对:duì", "珍贵。:zhēnguì."),
        correctAnswer = "这张,老照片,对,爷爷,非常,珍贵。",
        audioToSpeak = "这张老照片对爷爷非常珍贵。"
    )
)
