package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage5Part1Exercises = listOf(
    Exercise(
        id = "u174_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有很多特产。",
        targetPinyin = "Zhèlǐ yǒu hěnduō tèchǎn.",
        targetTranslation = "Di sini ada banyak produk khas daerah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("特产。:tèchǎn.", "有:yǒu", "很多:hěnduō", "这里:Zhèlǐ"),
        correctAnswer = "这里,有,很多,特产。",
        audioToSpeak = "这里有很多特产。"
    ),
    Exercise(
        id = "u174_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请用人民币付款。",
        targetPinyin = "Qǐng yòng rénmínbì fùkuǎn.",
        targetTranslation = "Silakan bayar menggunakan Renminbi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人民币:rénmínbì", "用:yòng", "付款。:fùkuǎn.", "请:Qǐng"),
        correctAnswer = "请,用,人民币,付款。",
        audioToSpeak = "请用人民币付款。"
    ),
    Exercise(
        id = "u174_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有很多特产。",
        targetPinyin = "Zhèlǐ yǒu hěnduō tèchǎn.",
        targetTranslation = "Di sini ada banyak produk khas daerah.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "特产。:tèchǎn.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "这里,特产。",
        audioToSpeak = "这里有很多特产。"
    ),
    Exercise(
        id = "u174_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请用人民币付款。",
        targetPinyin = "Qǐng yòng rénmínbì fùkuǎn.",
        targetTranslation = "Silakan bayar menggunakan Renminbi.",
        sentenceWithBlank = "____ 用 人民币 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "付款。:fùkuǎn.", "人民币:rénmínbì", "用:yòng"),
        correctAnswer = "请,付款。",
        audioToSpeak = "请用人民币付款。"
    ),
    Exercise(
        id = "u174_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人民币",
        targetPinyin = "rénmínbì",
        targetTranslation = "Renminbi",
        correctAnswer = "Renminbi",
        audioToSpeak = "人民币",
        pictureOptions = listOf(
            PictureOption("u174_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s5_p1_opt1_1", "Renminbi", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特产",
        targetPinyin = "tèchǎn",
        targetTranslation = "Produk khas daerah",
        correctAnswer = "Produk khas daerah",
        audioToSpeak = "特产",
        pictureOptions = listOf(
            PictureOption("u174_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u174_s5_p1_opt2_1", "Produk khas daerah", "", R.drawable.art_tour_travel, true),
            PictureOption("u174_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u174_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u174_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "统一",
        targetPinyin = "tǒngyī",
        targetTranslation = "Menyatukan / seragam",
        correctAnswer = "Menyatukan / seragam",
        audioToSpeak = "统一",
        pictureOptions = listOf(
            PictureOption("u174_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s5_p1_q3_pc1_opt3", "Menyatukan / seragam", "", R.drawable.art_edu_study, true),
            PictureOption("u174_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u174_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u174_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s5_p1_m3_1", "人民币", "rénmínbì", "Renminbi"),
            MatchPairItem("u174_s5_p1_m3_2", "特产", "tèchǎn", "Produk khas daerah"),
            MatchPairItem("u174_s5_p1_m3_3", "统一", "tǒngyī", "Menyatukan / seragam")
        )
    ),

    Exercise(
        id = "u174_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Renminbi",
        sentenceWithBlank = "人民币 (________)",
        targetHanzi = "人民币",
        targetPinyin = "rénmínbì",
        correctAnswer = "renminbi",
        keyboardKeys = listOf("r", "e", "n", "m", "i", "b", "a", "o", "u", "g", "h", "s"),
        audioToSpeak = "人民币"
    ),

    Exercise(
        id = "u174_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Produk khas daerah",
        sentenceWithBlank = "特产 (________)",
        targetHanzi = "特产",
        targetPinyin = "tèchǎn",
        correctAnswer = "techan",
        keyboardKeys = listOf("t", "e", "c", "h", "a", "n", "i", "o", "u", "g", "s", "l"),
        audioToSpeak = "特产"
    ),

    Exercise(
        id = "u174_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 有 很多 特产。",
        targetPinyin = "Zhèlǐ yǒu hěnduō tèchǎn.",
        targetTranslation = "Di sini ada banyak produk khas daerah.",
        correctAnswer = "Di sini ada banyak produk khas daerah.",
        audioToSpeak = "这里有很多特产。",
        options = listOf(
            "Di sini ada banyak produk khas daerah.",
            "Di sini ada banyak teman dari berbagai suku.",
            "Nenek sedang minum obat tradisional Tiongkok.",
            "Kakek adalah dokter pengobatan tradisional Tiongkok."
        )
    ),

    Exercise(
        id = "u174_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 用 人民币 付款。",
        targetPinyin = "Qǐng yòng rénmínbì fùkuǎn.",
        targetTranslation = "Silakan bayar menggunakan Renminbi.",
        correctAnswer = "Silakan bayar menggunakan Renminbi.",
        illustrationRes = 0,
        audioToSpeak = "请用人民币付款。",
        options = listOf(
            "Silakan bayar menggunakan Renminbi.",
            "Sekolah kami memakai seragam sekolah yang seragam.",
            "Saya membelikan teman produk khas kampung halaman.",
            "Saya mencari agen untuk menyewa rumah."
        )
    ),

    Exercise(
        id = "u174_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada banyak produk khas daerah.",
        targetHanzi = "这里 有 很多 特产。",
        targetPinyin = "Zhèlǐ yǒu hěnduō tèchǎn.",
        wordChips = listOf("特产。:tèchǎn.", "有:yǒu", "很多:hěnduō", "这里:Zhèlǐ"),
        correctAnswer = "这里,有,很多,特产。",
        illustrationRes = 0,
        audioToSpeak = "这里有很多特产。"
    ),

    Exercise(
        id = "u174_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan bayar menggunakan Renminbi.",
        targetHanzi = "请 用 人民币 付款。",
        targetPinyin = "Qǐng yòng rénmínbì fùkuǎn.",
        wordChips = listOf("人民币:rénmínbì", "用:yòng", "付款。:fùkuǎn.", "请:Qǐng"),
        correctAnswer = "请,用,人民币,付款。",
        audioToSpeak = "请用人民币付款。"
    )
)

val bab174Stage5Part2Exercises = listOf(
    Exercise(
        id = "u174_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特产",
        targetPinyin = "tèchǎn",
        targetTranslation = "Produk khas daerah",
        correctAnswer = "Produk khas daerah",
        audioToSpeak = "特产",
        pictureOptions = listOf(
            PictureOption("u174_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u174_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u174_s5_p2_opt1_1", "Produk khas daerah", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u174_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "统一",
        targetPinyin = "tǒngyī",
        targetTranslation = "Menyatukan / seragam",
        correctAnswer = "Menyatukan / seragam",
        audioToSpeak = "统一",
        pictureOptions = listOf(
            PictureOption("u174_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u174_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u174_s5_p2_opt2_1", "Menyatukan / seragam", "", R.drawable.art_edu_study, true),
            PictureOption("u174_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u174_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人民币",
        targetPinyin = "rénmínbì",
        targetTranslation = "Renminbi",
        correctAnswer = "Renminbi",
        audioToSpeak = "人民币",
        pictureOptions = listOf(
            PictureOption("u174_s5_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s5_p2_q3_pc1_opt1", "Renminbi", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s5_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s5_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u174_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s5_p2_m3_1", "人民币", "rénmínbì", "Renminbi"),
            MatchPairItem("u174_s5_p2_m3_2", "特产", "tèchǎn", "Produk khas daerah"),
            MatchPairItem("u174_s5_p2_m3_3", "统一", "tǒngyī", "Menyatukan / seragam")
        )
    ),

    Exercise(
        id = "u174_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Produk khas daerah",
        sentenceWithBlank = "特产 (________)",
        targetHanzi = "特产",
        targetPinyin = "tèchǎn",
        correctAnswer = "techan",
        keyboardKeys = listOf("t", "e", "c", "h", "a", "n", "i", "o", "u", "g", "s", "l"),
        audioToSpeak = "特产"
    ),

    Exercise(
        id = "u174_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyatukan / seragam",
        sentenceWithBlank = "统一 (________)",
        targetHanzi = "统一",
        targetPinyin = "tǒngyī",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "统一"
    ),

    Exercise(
        id = "u174_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 学校 穿 统一 的 校服。",
        targetPinyin = "Wǒmen xuéxiào chuān tǒngyī de xiàofú.",
        targetTranslation = "Sekolah kami memakai seragam sekolah yang seragam.",
        correctAnswer = "Sekolah kami memakai seragam sekolah yang seragam.",
        audioToSpeak = "我们学校穿统一的校服。",
        options = listOf(
            "Sekolah kami memakai seragam sekolah yang seragam.",
            "Nenek sedang minum obat tradisional Tiongkok.",
            "Kakek adalah dokter pengobatan tradisional Tiongkok.",
            "Obat tradisional ini walaupun pahit tetapi manjur."
        )
    ),

    Exercise(
        id = "u174_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 给 朋友 买了 家乡 特产。",
        targetPinyin = "Wǒ gěi péngyou mǎile jiāxiāng tèchǎn.",
        targetTranslation = "Saya membelikan teman produk khas kampung halaman.",
        correctAnswer = "Saya membelikan teman produk khas kampung halaman.",
        illustrationRes = 0,
        audioToSpeak = "我给朋友买了家乡特产。",
        options = listOf(
            "Saya membelikan teman produk khas kampung halaman.",
            "Sekolah kami memakai seragam sekolah yang seragam.",
            "Saya mencari agen untuk menyewa rumah.",
            "Dia bisa menanggung tekanan."
        )
    ),

    Exercise(
        id = "u174_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah kami memakai seragam sekolah yang seragam.",
        targetHanzi = "我们 学校 穿 统一 的 校服。",
        targetPinyin = "Wǒmen xuéxiào chuān tǒngyī de xiàofú.",
        wordChips = listOf("我们:Wǒmen", "统一:tǒngyī", "穿:chuān", "校服。:xiàofú.", "的:de", "学校:xuéxiào"),
        correctAnswer = "我们,学校,穿,统一,的,校服。",
        illustrationRes = 0,
        audioToSpeak = "我们学校穿统一的校服。"
    ),

    Exercise(
        id = "u174_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membelikan teman produk khas kampung halaman.",
        targetHanzi = "我 给 朋友 买了 家乡 特产。",
        targetPinyin = "Wǒ gěi péngyou mǎile jiāxiāng tèchǎn.",
        wordChips = listOf("给:gěi", "我:Wǒ", "特产。:tèchǎn.", "家乡:jiāxiāng", "买了:mǎile", "朋友:péngyou"),
        correctAnswer = "我,给,朋友,买了,家乡,特产。",
        audioToSpeak = "我给朋友买了家乡特产。"
    )
)
