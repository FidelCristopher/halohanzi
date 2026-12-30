package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage4Part1Exercises = listOf(
    Exercise(
        id = "u149_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请概括文章大意。",
        targetPinyin = "Qǐng gàikuò wénzhāng dàyì.",
        targetTranslation = "Tolong ringkas garis besar artikelnya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("概括:gàikuò", "请:Qǐng", "大意。:dàyì.", "文章:wénzhāng"),
        correctAnswer = "请,概括,文章,大意。",
        audioToSpeak = "请概括文章大意。"
    ),
    Exercise(
        id = "u149_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "效果非常明显。",
        targetPinyin = "Xiàoguǒ fēicháng míngxiǎn.",
        targetTranslation = "Efeknya sangat jelas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "明显。:míngxiǎn.", "效果:Xiàoguǒ"),
        correctAnswer = "效果,非常,明显。",
        audioToSpeak = "效果非常明显。"
    ),
    Exercise(
        id = "u149_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请概括文章大意。",
        targetPinyin = "Qǐng gàikuò wénzhāng dàyì.",
        targetTranslation = "Tolong ringkas garis besar artikelnya.",
        sentenceWithBlank = "____ 概括 文章 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "大意。:dàyì.", "概括:gàikuò", "文章:wénzhāng"),
        correctAnswer = "请,大意。",
        audioToSpeak = "请概括文章大意。"
    ),
    Exercise(
        id = "u149_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "效果非常明显。",
        targetPinyin = "Xiàoguǒ fēicháng míngxiǎn.",
        targetTranslation = "Efeknya sangat jelas.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("效果:Xiàoguǒ", "明显。:míngxiǎn.", "非常:fēicháng", "概括:gàikuò"),
        correctAnswer = "效果,明显。",
        audioToSpeak = "效果非常明显。"
    ),
    Exercise(
        id = "u149_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概括",
        targetPinyin = "gàikuò",
        targetTranslation = "Meringkas / merangkum",
        correctAnswer = "Meringkas / merangkum",
        audioToSpeak = "概括",
        pictureOptions = listOf(
            PictureOption("u149_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u149_s4_p1_opt1_1", "Meringkas / merangkum", "", R.drawable.art_rel_couple, true),
            PictureOption("u149_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u149_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成分",
        targetPinyin = "chéngfèn",
        targetTranslation = "Komponen / kandungan",
        correctAnswer = "Komponen / kandungan",
        audioToSpeak = "成分",
        pictureOptions = listOf(
            PictureOption("u149_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s4_p1_opt2_1", "Komponen / kandungan", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u149_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u149_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明显",
        targetPinyin = "míngxiǎn",
        targetTranslation = "Jelas / mencolok",
        correctAnswer = "Jelas / mencolok",
        audioToSpeak = "明显",
        pictureOptions = listOf(
            PictureOption("u149_s4_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u149_s4_p1_q3_pc1_opt2", "Jelas / mencolok", "", R.drawable.art_sun_morning, true),
            PictureOption("u149_s4_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u149_s4_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u149_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s4_p1_m3_1", "概括", "gàikuò", "Meringkas / merangkum"),
            MatchPairItem("u149_s4_p1_m3_2", "成分", "chéngfèn", "Komponen / kandungan"),
            MatchPairItem("u149_s4_p1_m3_3", "明显", "míngxiǎn", "Jelas / mencolok")
        )
    ),

    Exercise(
        id = "u149_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meringkas / merangkum",
        sentenceWithBlank = "概括 (________)",
        targetHanzi = "概括",
        targetPinyin = "gàikuò",
        correctAnswer = "gaikuo",
        keyboardKeys = listOf("g", "a", "i", "k", "u", "o", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "概括"
    ),

    Exercise(
        id = "u149_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Komponen / kandungan",
        sentenceWithBlank = "成分 (________)",
        targetHanzi = "成分",
        targetPinyin = "chéngfèn",
        correctAnswer = "chengfen",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "f", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "成分"
    ),

    Exercise(
        id = "u149_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 概括 文章 大意。",
        targetPinyin = "Qǐng gàikuò wénzhāng dàyì.",
        targetTranslation = "Tolong ringkas garis besar artikelnya.",
        correctAnswer = "Tolong ringkas garis besar artikelnya.",
        audioToSpeak = "请概括文章大意。",
        options = listOf(
            "Tolong ringkas garis besar artikelnya.",
            "Konsep ini sangat sederhana.",
            "Pandangan konsumsi anak muda sudah berubah.",
            "Guru menjelaskan prinsip yang sangat penting."
        )
    ),

    Exercise(
        id = "u149_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "效果 非常 明显。",
        targetPinyin = "Xiàoguǒ fēicháng míngxiǎn.",
        targetTranslation = "Efeknya sangat jelas.",
        correctAnswer = "Efeknya sangat jelas.",
        illustrationRes = 0,
        audioToSpeak = "效果非常明显。",
        options = listOf(
            "Efeknya sangat jelas.",
            "Kemajuannya sangat mencolok.",
            "Distribusi penduduk tidak merata.",
            "Saya kembali ke kantor semula."
        )
    ),

    Exercise(
        id = "u149_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong ringkas garis besar artikelnya.",
        targetHanzi = "请 概括 文章 大意。",
        targetPinyin = "Qǐng gàikuò wénzhāng dàyì.",
        wordChips = listOf("概括:gàikuò", "请:Qǐng", "大意。:dàyì.", "文章:wénzhāng"),
        correctAnswer = "请,概括,文章,大意。",
        illustrationRes = 0,
        audioToSpeak = "请概括文章大意。"
    ),

    Exercise(
        id = "u149_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Efeknya sangat jelas.",
        targetHanzi = "效果 非常 明显。",
        targetPinyin = "Xiàoguǒ fēicháng míngxiǎn.",
        wordChips = listOf("非常:fēicháng", "明显。:míngxiǎn.", "效果:Xiàoguǒ"),
        correctAnswer = "效果,非常,明显。",
        audioToSpeak = "效果非常明显。"
    )
)

val bab149Stage4Part2Exercises = listOf(
    Exercise(
        id = "u149_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成分",
        targetPinyin = "chéngfèn",
        targetTranslation = "Komponen / kandungan",
        correctAnswer = "Komponen / kandungan",
        audioToSpeak = "成分",
        pictureOptions = listOf(
            PictureOption("u149_s4_p2_opt1_1", "Komponen / kandungan", "", R.drawable.art_time_clock, true),
            PictureOption("u149_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u149_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u149_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u149_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明显",
        targetPinyin = "míngxiǎn",
        targetTranslation = "Jelas / mencolok",
        correctAnswer = "Jelas / mencolok",
        audioToSpeak = "明显",
        pictureOptions = listOf(
            PictureOption("u149_s4_p2_opt2_1", "Jelas / mencolok", "", R.drawable.art_sun_morning, true),
            PictureOption("u149_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u149_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u149_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u149_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "概括",
        targetPinyin = "gàikuò",
        targetTranslation = "Meringkas / merangkum",
        correctAnswer = "Meringkas / merangkum",
        audioToSpeak = "概括",
        pictureOptions = listOf(
            PictureOption("u149_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s4_p2_q3_pc1_opt2", "Meringkas / merangkum", "", R.drawable.art_rel_couple, true),
            PictureOption("u149_s4_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u149_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s4_p2_m3_1", "概括", "gàikuò", "Meringkas / merangkum"),
            MatchPairItem("u149_s4_p2_m3_2", "成分", "chéngfèn", "Komponen / kandungan"),
            MatchPairItem("u149_s4_p2_m3_3", "明显", "míngxiǎn", "Jelas / mencolok")
        )
    ),

    Exercise(
        id = "u149_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Komponen / kandungan",
        sentenceWithBlank = "成分 (________)",
        targetHanzi = "成分",
        targetPinyin = "chéngfèn",
        correctAnswer = "chengfen",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "f", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "成分"
    ),

    Exercise(
        id = "u149_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jelas / mencolok",
        sentenceWithBlank = "明显 (________)",
        targetHanzi = "明显",
        targetPinyin = "míngxiǎn",
        correctAnswer = "mingxian",
        keyboardKeys = listOf("m", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "明显"
    ),

    Exercise(
        id = "u149_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 食品 前 要 看 成分。",
        targetPinyin = "Mǎi shípǐn qián yào kàn chéngfèn.",
        targetTranslation = "Sebelum beli makanan harus cek kandungannya.",
        correctAnswer = "Sebelum beli makanan harus cek kandungannya.",
        audioToSpeak = "买食品前要看成分。",
        options = listOf(
            "Sebelum beli makanan harus cek kandungannya.",
            "Pandangan konsumsi anak muda sudah berubah.",
            "Guru menjelaskan prinsip yang sangat penting.",
            "Tolong ringkas garis besar artikelnya."
        )
    ),

    Exercise(
        id = "u149_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 进步 非常 明显。",
        targetPinyin = "Tā de jìnbù fēicháng míngxiǎn.",
        targetTranslation = "Kemajuannya sangat mencolok.",
        correctAnswer = "Kemajuannya sangat mencolok.",
        illustrationRes = 0,
        audioToSpeak = "他的进步非常明显。",
        options = listOf(
            "Kemajuannya sangat mencolok.",
            "Distribusi penduduk tidak merata.",
            "Saya kembali ke kantor semula.",
            "Mereka sudah terpisah bertahun-tahun."
        )
    ),

    Exercise(
        id = "u149_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum beli makanan harus cek kandungannya.",
        targetHanzi = "买 食品 前 要 看 成分。",
        targetPinyin = "Mǎi shípǐn qián yào kàn chéngfèn.",
        wordChips = listOf("前:qián", "要:yào", "买:Mǎi", "食品:shípǐn", "成分。:chéngfèn.", "看:kàn"),
        correctAnswer = "买,食品,前,要,看,成分。",
        illustrationRes = 0,
        audioToSpeak = "买食品前要看成分。"
    ),

    Exercise(
        id = "u149_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemajuannya sangat mencolok.",
        targetHanzi = "他 的 进步 非常 明显。",
        targetPinyin = "Tā de jìnbù fēicháng míngxiǎn.",
        wordChips = listOf("非常:fēicháng", "他:Tā", "进步:jìnbù", "明显。:míngxiǎn.", "的:de"),
        correctAnswer = "他,的,进步,非常,明显。",
        audioToSpeak = "他的进步非常明显。"
    )
)
