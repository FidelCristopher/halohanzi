package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage1Part1Exercises = listOf(
    Exercise(
        id = "u124_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝大家元旦快乐！",
        targetPinyin = "Zhù dàjiā Yuándàn kuàilè!",
        targetTranslation = "Selamat Tahun Baru untuk semuanya!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("快乐！:kuàilè!", "大家:dàjiā", "祝:Zhù", "元旦:Yuándàn"),
        correctAnswer = "祝,大家,元旦,快乐！",
        audioToSpeak = "祝大家元旦快乐！"
    ),
    Exercise(
        id = "u124_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年初我们很忙。",
        targetPinyin = "Niánchū wǒmen hěn máng.",
        targetTranslation = "Pada awal tahun kami sangat sibuk.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "忙。:máng.", "很:hěn", "年初:Niánchū"),
        correctAnswer = "年初,我们,很,忙。",
        audioToSpeak = "年初我们很忙。"
    ),
    Exercise(
        id = "u124_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝大家元旦快乐！",
        targetPinyin = "Zhù dàjiā Yuándàn kuàilè!",
        targetTranslation = "Selamat Tahun Baru untuk semuanya!",
        sentenceWithBlank = "____ 大家 元旦 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "快乐！:kuàilè!", "大家:dàjiā", "元旦:Yuándàn"),
        correctAnswer = "祝,快乐！",
        audioToSpeak = "祝大家元旦快乐！"
    ),
    Exercise(
        id = "u124_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年初我们很忙。",
        targetPinyin = "Niánchū wǒmen hěn máng.",
        targetTranslation = "Pada awal tahun kami sangat sibuk.",
        sentenceWithBlank = "____ 我们 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年初:Niánchū", "忙。:máng.", "我们:wǒmen", "很:hěn"),
        correctAnswer = "年初,忙。",
        audioToSpeak = "年初我们很忙。"
    ),
    Exercise(
        id = "u124_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元旦",
        targetPinyin = "Yuándàn",
        targetTranslation = "Tahun Baru Masehi",
        correctAnswer = "Tahun Baru Masehi",
        audioToSpeak = "元旦",
        pictureOptions = listOf(
            PictureOption("u124_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u124_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u124_s1_p1_opt1_1", "Tahun Baru Masehi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u124_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u124_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国庆",
        targetPinyin = "guóqìng",
        targetTranslation = "Hari Nasional",
        correctAnswer = "Hari Nasional",
        audioToSpeak = "国庆",
        pictureOptions = listOf(
            PictureOption("u124_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s1_p1_opt2_1", "Hari Nasional", "", R.drawable.art_trophy_celebration, true)
        )
    ),

    Exercise(
        id = "u124_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年初",
        targetPinyin = "niánchū",
        targetTranslation = "Awal tahun",
        correctAnswer = "Awal tahun",
        audioToSpeak = "年初",
        pictureOptions = listOf(
            PictureOption("u124_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u124_s1_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u124_s1_p1_q3_pc1_opt3", "Awal tahun", "", R.drawable.art_pos_front, true),
            PictureOption("u124_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u124_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s1_p1_m3_1", "元旦", "Yuándàn", "Tahun Baru Masehi"),
            MatchPairItem("u124_s1_p1_m3_2", "国庆", "guóqìng", "Hari Nasional"),
            MatchPairItem("u124_s1_p1_m3_3", "年初", "niánchū", "Awal tahun")
        )
    ),

    Exercise(
        id = "u124_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahun Baru Masehi",
        sentenceWithBlank = "元旦 (________)",
        targetHanzi = "元旦",
        targetPinyin = "Yuándàn",
        correctAnswer = "yuandan",
        keyboardKeys = listOf("y", "u", "a", "n", "d", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "元旦"
    ),

    Exercise(
        id = "u124_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari Nasional",
        sentenceWithBlank = "国庆 (________)",
        targetHanzi = "国庆",
        targetPinyin = "guóqìng",
        correctAnswer = "guoqing",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "n", "a", "e", "h", "s", "t", "l"),
        audioToSpeak = "国庆"
    ),

    Exercise(
        id = "u124_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 大家 元旦 快乐！",
        targetPinyin = "Zhù dàjiā Yuándàn kuàilè!",
        targetTranslation = "Selamat Tahun Baru untuk semuanya!",
        correctAnswer = "Selamat Tahun Baru untuk semuanya!",
        audioToSpeak = "祝大家元旦快乐！",
        options = listOf(
            "Selamat Tahun Baru untuk semuanya!",
            "Selamat kamu mendapat pekerjaan baru!",
            "Kami saling melambaikan tangan berpamitan.",
            "Sebelum meninggalkan sekolah saya berpamitan kepada guru."
        )
    ),

    Exercise(
        id = "u124_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "年初 我们 很 忙。",
        targetPinyin = "Niánchū wǒmen hěn máng.",
        targetTranslation = "Pada awal tahun kami sangat sibuk.",
        correctAnswer = "Pada awal tahun kami sangat sibuk.",
        illustrationRes = 0,
        audioToSpeak = "年初我们很忙。",
        options = listOf(
            "Pada awal tahun kami sangat sibuk.",
            "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
            "Buku ini saya hadiahkan untukmu."
        )
    ),

    Exercise(
        id = "u124_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat Tahun Baru untuk semuanya!",
        targetHanzi = "祝 大家 元旦 快乐！",
        targetPinyin = "Zhù dàjiā Yuándàn kuàilè!",
        wordChips = listOf("快乐！:kuàilè!", "大家:dàjiā", "祝:Zhù", "元旦:Yuándàn"),
        correctAnswer = "祝,大家,元旦,快乐！",
        illustrationRes = 0,
        audioToSpeak = "祝大家元旦快乐！"
    ),

    Exercise(
        id = "u124_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada awal tahun kami sangat sibuk.",
        targetHanzi = "年初 我们 很 忙。",
        targetPinyin = "Niánchū wǒmen hěn máng.",
        wordChips = listOf("我们:wǒmen", "忙。:máng.", "很:hěn", "年初:Niánchū"),
        correctAnswer = "年初,我们,很,忙。",
        audioToSpeak = "年初我们很忙。"
    )
)

val bab124Stage1Part2Exercises = listOf(
    Exercise(
        id = "u124_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国庆",
        targetPinyin = "guóqìng",
        targetTranslation = "Hari Nasional",
        correctAnswer = "Hari Nasional",
        audioToSpeak = "国庆",
        pictureOptions = listOf(
            PictureOption("u124_s1_p2_opt1_1", "Hari Nasional", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u124_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u124_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u124_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u124_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年初",
        targetPinyin = "niánchū",
        targetTranslation = "Awal tahun",
        correctAnswer = "Awal tahun",
        audioToSpeak = "年初",
        pictureOptions = listOf(
            PictureOption("u124_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u124_s1_p2_opt2_1", "Awal tahun", "", R.drawable.art_pos_front, true),
            PictureOption("u124_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u124_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u124_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元旦",
        targetPinyin = "Yuándàn",
        targetTranslation = "Tahun Baru Masehi",
        correctAnswer = "Tahun Baru Masehi",
        audioToSpeak = "元旦",
        pictureOptions = listOf(
            PictureOption("u124_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u124_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u124_s1_p2_q3_pc1_opt1", "Tahun Baru Masehi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u124_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u124_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s1_p2_m3_1", "元旦", "Yuándàn", "Tahun Baru Masehi"),
            MatchPairItem("u124_s1_p2_m3_2", "国庆", "guóqìng", "Hari Nasional"),
            MatchPairItem("u124_s1_p2_m3_3", "年初", "niánchū", "Awal tahun")
        )
    ),

    Exercise(
        id = "u124_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hari Nasional",
        sentenceWithBlank = "国庆 (________)",
        targetHanzi = "国庆",
        targetPinyin = "guóqìng",
        correctAnswer = "guoqing",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "n", "a", "e", "h", "s", "t", "l"),
        audioToSpeak = "国庆"
    ),

    Exercise(
        id = "u124_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Awal tahun",
        sentenceWithBlank = "年初 (________)",
        targetHanzi = "年初",
        targetPinyin = "niánchū",
        correctAnswer = "nianchu",
        keyboardKeys = listOf("n", "i", "a", "c", "h", "u", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "年初"
    ),

    Exercise(
        id = "u124_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国庆 放假 我们 打算 去 旅游。",
        targetPinyin = "Guóqìng fàngjià wǒmen dǎsuàn qù lǚyóu.",
        targetTranslation = "Saat libur Hari Nasional kami berencana pergi berwisata.",
        correctAnswer = "Saat libur Hari Nasional kami berencana pergi berwisata.",
        audioToSpeak = "国庆放假我们打算去旅游。",
        options = listOf(
            "Saat libur Hari Nasional kami berencana pergi berwisata.",
            "Kami saling melambaikan tangan berpamitan.",
            "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas."
        )
    ),

    Exercise(
        id = "u124_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 元旦 晚上 有 一场 晚会。",
        targetPinyin = "Xuéxiào Yuándàn wǎnshang yǒu yìchǎng wǎnhuì.",
        targetTranslation = "Pada malam Tahun Baru sekolah mengadakan sebuah pesta malam.",
        correctAnswer = "Pada malam Tahun Baru sekolah mengadakan sebuah pesta malam.",
        illustrationRes = 0,
        audioToSpeak = "学校元旦晚上有一场晚会。",
        options = listOf(
            "Pada malam Tahun Baru sekolah mengadakan sebuah pesta malam.",
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
            "Buku ini saya hadiahkan untukmu.",
            "Toko memberikan hadiah yang cantik."
        )
    ),

    Exercise(
        id = "u124_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat libur Hari Nasional kami berencana pergi berwisata.",
        targetHanzi = "国庆 放假 我们 打算 去 旅游。",
        targetPinyin = "Guóqìng fàngjià wǒmen dǎsuàn qù lǚyóu.",
        wordChips = listOf("去:qù", "打算:dǎsuàn", "放假:fàngjià", "我们:wǒmen", "旅游。:lǚyóu.", "国庆:Guóqìng"),
        correctAnswer = "国庆,放假,我们,打算,去,旅游。",
        illustrationRes = 0,
        audioToSpeak = "国庆放假我们打算去旅游。"
    ),

    Exercise(
        id = "u124_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada malam Tahun Baru sekolah mengadakan sebuah pesta malam.",
        targetHanzi = "学校 元旦 晚上 有 一场 晚会。",
        targetPinyin = "Xuéxiào Yuándàn wǎnshang yǒu yìchǎng wǎnhuì.",
        wordChips = listOf("晚会。:wǎnhuì.", "一场:yìchǎng", "学校:Xuéxiào", "有:yǒu", "元旦:Yuándàn", "晚上:wǎnshang"),
        correctAnswer = "学校,元旦,晚上,有,一场,晚会。",
        audioToSpeak = "学校元旦晚上有一场晚会。"
    )
)
