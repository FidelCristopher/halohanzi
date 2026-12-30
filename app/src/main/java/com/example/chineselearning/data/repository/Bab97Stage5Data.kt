package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage5Part1Exercises = listOf(
    Exercise(
        id = "u97_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我平常很忙。",
        targetPinyin = "Wǒ píngcháng hěn máng.",
        targetTranslation = "Aku biasanya sangat sibuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "很:hěn", "平常:píngcháng", "忙。:máng."),
        correctAnswer = "我,平常,很,忙。",
        audioToSpeak = "我平常很忙。"
    ),
    Exercise(
        id = "u97_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他老是迟到。",
        targetPinyin = "Tā lǎoshì chídào.",
        targetTranslation = "Dia selalu datang terlambat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老是:lǎoshì", "他:Tā", "迟到。:chídào."),
        correctAnswer = "他,老是,迟到。",
        audioToSpeak = "他老是迟到。"
    ),
    Exercise(
        id = "u97_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我平常很忙。",
        targetPinyin = "Wǒ píngcháng hěn máng.",
        targetTranslation = "Aku biasanya sangat sibuk.",
        sentenceWithBlank = "____ 平常 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "忙。:máng.", "很:hěn", "平常:píngcháng"),
        correctAnswer = "我,忙。",
        audioToSpeak = "我平常很忙。"
    ),
    Exercise(
        id = "u97_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他老是迟到。",
        targetPinyin = "Tā lǎoshì chídào.",
        targetTranslation = "Dia selalu datang terlambat.",
        sentenceWithBlank = "____ 老是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "迟到。:chídào.", "老是:lǎoshì", "我:Wǒ"),
        correctAnswer = "他,迟到。",
        audioToSpeak = "他老是迟到。"
    ),
    Exercise(
        id = "u97_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平常",
        targetPinyin = "píngcháng",
        targetTranslation = "Biasa / biasanya",
        correctAnswer = "Biasa / biasanya",
        audioToSpeak = "平常",
        pictureOptions = listOf(
            PictureOption("u97_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u97_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u97_s5_p1_opt1_1", "Biasa / biasanya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u97_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u97_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老是",
        targetPinyin = "lǎoshì",
        targetTranslation = "Selalu / terus-menerus",
        correctAnswer = "Selalu / terus-menerus",
        audioToSpeak = "老是",
        pictureOptions = listOf(
            PictureOption("u97_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u97_s5_p1_opt2_1", "Selalu / terus-menerus", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u97_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u97_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u97_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年底",
        targetPinyin = "niándǐ",
        targetTranslation = "Akhir tahun",
        correctAnswer = "Akhir tahun",
        audioToSpeak = "年底",
        pictureOptions = listOf(
            PictureOption("u97_s5_p1_q3_pc1_opt2", "Akhir tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u97_s5_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u97_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u97_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u97_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s5_p1_m3_1", "平常", "píngcháng", "Biasa / biasanya"),
            MatchPairItem("u97_s5_p1_m3_2", "老是", "lǎoshì", "Selalu / terus-menerus"),
            MatchPairItem("u97_s5_p1_m3_3", "年底", "niándǐ", "Akhir tahun")
        )
    ),

    Exercise(
        id = "u97_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Biasa / biasanya",
        sentenceWithBlank = "平常 (________)",
        targetHanzi = "平常",
        targetPinyin = "píngcháng",
        correctAnswer = "pingchang",
        keyboardKeys = listOf("p", "i", "n", "g", "c", "h", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "平常"
    ),

    Exercise(
        id = "u97_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selalu / terus-menerus",
        sentenceWithBlank = "老是 (________)",
        targetHanzi = "老是",
        targetPinyin = "lǎoshì",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "n", "g", "t", "m"),
        audioToSpeak = "老是"
    ),

    Exercise(
        id = "u97_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 平常 很 忙。",
        targetPinyin = "Wǒ píngcháng hěn máng.",
        targetTranslation = "Aku biasanya sangat sibuk.",
        correctAnswer = "Aku biasanya sangat sibuk.",
        audioToSpeak = "我平常很忙。",
        options = listOf(
            "Aku biasanya sangat sibuk.",
            "Pekerjaan ini tidak memandang jenis kelamin.",
            "Jumlah orang di kelas kami banyak.",
            "Mereka adalah saudara yang akrab."
        )
    ),

    Exercise(
        id = "u97_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 老是 迟到。",
        targetPinyin = "Tā lǎoshì chídào.",
        targetTranslation = "Dia selalu datang terlambat.",
        correctAnswer = "Dia selalu datang terlambat.",
        illustrationRes = 0,
        audioToSpeak = "他老是迟到。",
        options = listOf(
            "Dia selalu datang terlambat.",
            "Akhir tahun perusahaan kami akan sangat sibuk.",
            "Biasanya di akhir pekan aku membaca di rumah.",
            "Sungguh maaf, aku terlambat."
        )
    ),

    Exercise(
        id = "u97_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku biasanya sangat sibuk.",
        targetHanzi = "我 平常 很 忙。",
        targetPinyin = "Wǒ píngcháng hěn máng.",
        wordChips = listOf("我:Wǒ", "很:hěn", "平常:píngcháng", "忙。:máng."),
        correctAnswer = "我,平常,很,忙。",
        illustrationRes = 0,
        audioToSpeak = "我平常很忙。"
    ),

    Exercise(
        id = "u97_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia selalu datang terlambat.",
        targetHanzi = "他 老是 迟到。",
        targetPinyin = "Tā lǎoshì chídào.",
        wordChips = listOf("老是:lǎoshì", "他:Tā", "迟到。:chídào."),
        correctAnswer = "他,老是,迟到。",
        audioToSpeak = "他老是迟到。"
    )
)

val bab97Stage5Part2Exercises = listOf(
    Exercise(
        id = "u97_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老是",
        targetPinyin = "lǎoshì",
        targetTranslation = "Selalu / terus-menerus",
        correctAnswer = "Selalu / terus-menerus",
        audioToSpeak = "老是",
        pictureOptions = listOf(
            PictureOption("u97_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u97_s5_p2_opt1_1", "Selalu / terus-menerus", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u97_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u97_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u97_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年底",
        targetPinyin = "niándǐ",
        targetTranslation = "Akhir tahun",
        correctAnswer = "Akhir tahun",
        audioToSpeak = "年底",
        pictureOptions = listOf(
            PictureOption("u97_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u97_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u97_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u97_s5_p2_opt2_1", "Akhir tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u97_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平常",
        targetPinyin = "píngcháng",
        targetTranslation = "Biasa / biasanya",
        correctAnswer = "Biasa / biasanya",
        audioToSpeak = "平常",
        pictureOptions = listOf(
            PictureOption("u97_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u97_s5_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u97_s5_p2_q3_pc1_opt1", "Biasa / biasanya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u97_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u97_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s5_p2_m3_1", "平常", "píngcháng", "Biasa / biasanya"),
            MatchPairItem("u97_s5_p2_m3_2", "老是", "lǎoshì", "Selalu / terus-menerus"),
            MatchPairItem("u97_s5_p2_m3_3", "年底", "niándǐ", "Akhir tahun")
        )
    ),

    Exercise(
        id = "u97_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Selalu / terus-menerus",
        sentenceWithBlank = "老是 (________)",
        targetHanzi = "老是",
        targetPinyin = "lǎoshì",
        correctAnswer = "laoshi",
        keyboardKeys = listOf("l", "a", "o", "s", "h", "i", "e", "u", "n", "g", "t", "m"),
        audioToSpeak = "老是"
    ),

    Exercise(
        id = "u97_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akhir tahun",
        sentenceWithBlank = "年底 (________)",
        targetHanzi = "年底",
        targetPinyin = "niándǐ",
        correctAnswer = "niandi",
        keyboardKeys = listOf("n", "i", "a", "d", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "年底"
    ),

    Exercise(
        id = "u97_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年底 我们 公司 会 很 忙。",
        targetPinyin = "Niándǐ wǒmen gōngsī huì hěn máng.",
        targetTranslation = "Akhir tahun perusahaan kami akan sangat sibuk.",
        correctAnswer = "Akhir tahun perusahaan kami akan sangat sibuk.",
        audioToSpeak = "年底我们公司会很忙。",
        options = listOf(
            "Akhir tahun perusahaan kami akan sangat sibuk.",
            "Jumlah orang di kelas kami banyak.",
            "Mereka adalah saudara yang akrab.",
            "Hari ini total ada dua puluh orang yang datang."
        )
    ),

    Exercise(
        id = "u97_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "平常 周末 我 在 家 看书。",
        targetPinyin = "Píngcháng zhōumò wǒ zài jiā kànshū.",
        targetTranslation = "Biasanya di akhir pekan aku membaca di rumah.",
        correctAnswer = "Biasanya di akhir pekan aku membaca di rumah.",
        illustrationRes = 0,
        audioToSpeak = "平常周末我在家看书。",
        options = listOf(
            "Biasanya di akhir pekan aku membaca di rumah.",
            "Akhir tahun perusahaan kami akan sangat sibuk.",
            "Sungguh maaf, aku terlambat.",
            "Cara bicara guru sangat humoris."
        )
    ),

    Exercise(
        id = "u97_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir tahun perusahaan kami akan sangat sibuk.",
        targetHanzi = "年底 我们 公司 会 很 忙。",
        targetPinyin = "Niándǐ wǒmen gōngsī huì hěn máng.",
        wordChips = listOf("很:hěn", "忙。:máng.", "会:huì", "年底:Niándǐ", "我们:wǒmen", "公司:gōngsī"),
        correctAnswer = "年底,我们,公司,会,很,忙。",
        illustrationRes = 0,
        audioToSpeak = "年底我们公司会很忙。"
    ),

    Exercise(
        id = "u97_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biasanya di akhir pekan aku membaca di rumah.",
        targetHanzi = "平常 周末 我 在 家 看书。",
        targetPinyin = "Píngcháng zhōumò wǒ zài jiā kànshū.",
        wordChips = listOf("周末:zhōumò", "在:zài", "看书。:kànshū.", "我:wǒ", "平常:Píngcháng", "家:jiā"),
        correctAnswer = "平常,周末,我,在,家,看书。",
        audioToSpeak = "平常周末我在家看书。"
    )
)
