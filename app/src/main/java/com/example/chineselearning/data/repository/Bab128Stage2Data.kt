package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage2Part1Exercises = listOf(
    Exercise(
        id = "u128_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他身体很弱。",
        targetPinyin = "Tā shēntǐ hěn ruò.",
        targetTranslation = "Tubuhnya sangat lemah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("身体:shēntǐ", "弱。:ruò.", "很:hěn", "他:Tā"),
        correctAnswer = "他,身体,很,弱。",
        audioToSpeak = "他身体很弱。"
    ),
    Exercise(
        id = "u128_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的反应真快。",
        targetPinyin = "Nǐde fǎnyìng zhēn kuài.",
        targetTranslation = "Reaksimu cepat sekali.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("反应:fǎnyìng", "快。:kuài.", "你的:Nǐde", "真:zhēn"),
        correctAnswer = "你的,反应,真,快。",
        audioToSpeak = "你的反应真快。"
    ),
    Exercise(
        id = "u128_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他身体很弱。",
        targetPinyin = "Tā shēntǐ hěn ruò.",
        targetTranslation = "Tubuhnya sangat lemah.",
        sentenceWithBlank = "____ 身体 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "弱。:ruò.", "身体:shēntǐ", "很:hěn"),
        correctAnswer = "他,弱。",
        audioToSpeak = "他身体很弱。"
    ),
    Exercise(
        id = "u128_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的反应真快。",
        targetPinyin = "Nǐde fǎnyìng zhēn kuài.",
        targetTranslation = "Reaksimu cepat sekali.",
        sentenceWithBlank = "____ 反应 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "快。:kuài.", "反应:fǎnyìng", "真:zhēn"),
        correctAnswer = "你的,快。",
        audioToSpeak = "你的反应真快。"
    ),
    Exercise(
        id = "u128_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛病",
        targetPinyin = "máobìng",
        targetTranslation = "keluhan",
        correctAnswer = "keluhan",
        audioToSpeak = "毛病",
        pictureOptions = listOf(
            PictureOption("u128_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u128_s2_p1_opt1_1", "keluhan", "", R.drawable.art_med_headache, true),
            PictureOption("u128_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u128_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u128_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弱",
        targetPinyin = "ruò",
        targetTranslation = "lemah",
        correctAnswer = "lemah",
        audioToSpeak = "弱",
        pictureOptions = listOf(
            PictureOption("u128_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u128_s2_p1_opt2_1", "lemah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u128_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u128_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u128_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反应",
        targetPinyin = "fǎnyìng",
        targetTranslation = "reaksi, bereaksi",
        correctAnswer = "reaksi, bereaksi",
        audioToSpeak = "反应",
        pictureOptions = listOf(
            PictureOption("u128_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u128_s2_p1_q3_pc1_opt4", "reaksi, bereaksi", "", R.drawable.art_etq_bow, true),
            PictureOption("u128_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u128_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u128_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s2_p1_m3_1", "毛病", "máobìng", "keluhan"),
            MatchPairItem("u128_s2_p1_m3_2", "弱", "ruò", "lemah"),
            MatchPairItem("u128_s2_p1_m3_3", "反应", "fǎnyìng", "reaksi, bereaksi")
        )
    ),

    Exercise(
        id = "u128_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluhan",
        sentenceWithBlank = "毛病 (________)",
        targetHanzi = "毛病",
        targetPinyin = "máobìng",
        correctAnswer = "maobing",
        keyboardKeys = listOf("m", "a", "o", "b", "i", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "毛病"
    ),

    Exercise(
        id = "u128_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemah",
        sentenceWithBlank = "弱 (________)",
        targetHanzi = "弱",
        targetPinyin = "ruò",
        correctAnswer = "ruo",
        keyboardKeys = listOf("r", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "弱"
    ),

    Exercise(
        id = "u128_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 身体 很 弱。",
        targetPinyin = "Tā shēntǐ hěn ruò.",
        targetTranslation = "Tubuhnya sangat lemah.",
        correctAnswer = "Tubuhnya sangat lemah.",
        audioToSpeak = "他身体很弱。",
        options = listOf(
            "Tubuhnya sangat lemah.",
            "Komputer ini belakangan ada sedikit masalah.",
            "Setelah minum obat tidak ada reaksi buruk.",
            "Saya belakangan kurang tidur."
        )
    ),

    Exercise(
        id = "u128_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你的 反应 真 快。",
        targetPinyin = "Nǐde fǎnyìng zhēn kuài.",
        targetTranslation = "Reaksimu cepat sekali.",
        correctAnswer = "Reaksimu cepat sekali.",
        illustrationRes = 0,
        audioToSpeak = "你的反应真快。",
        options = listOf(
            "Reaksimu cepat sekali.",
            "Ini adalah kebiasaan buruk.",
            "Laporan ini sama sekali tidak sesuai fakta.",
            "Kita harus mengubah kebiasaan buruk begadang."
        )
    ),

    Exercise(
        id = "u128_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tubuhnya sangat lemah.",
        targetHanzi = "他 身体 很 弱。",
        targetPinyin = "Tā shēntǐ hěn ruò.",
        wordChips = listOf("身体:shēntǐ", "弱。:ruò.", "很:hěn", "他:Tā"),
        correctAnswer = "他,身体,很,弱。",
        illustrationRes = 0,
        audioToSpeak = "他身体很弱。"
    ),

    Exercise(
        id = "u128_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Reaksimu cepat sekali.",
        targetHanzi = "你的 反应 真 快。",
        targetPinyin = "Nǐde fǎnyìng zhēn kuài.",
        wordChips = listOf("反应:fǎnyìng", "快。:kuài.", "你的:Nǐde", "真:zhēn"),
        correctAnswer = "你的,反应,真,快。",
        audioToSpeak = "你的反应真快。"
    )
)

val bab128Stage2Part2Exercises = listOf(
    Exercise(
        id = "u128_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弱",
        targetPinyin = "ruò",
        targetTranslation = "lemah",
        correctAnswer = "lemah",
        audioToSpeak = "弱",
        pictureOptions = listOf(
            PictureOption("u128_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u128_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u128_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u128_s2_p2_opt1_1", "lemah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u128_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反应",
        targetPinyin = "fǎnyìng",
        targetTranslation = "reaksi, bereaksi",
        correctAnswer = "reaksi, bereaksi",
        audioToSpeak = "反应",
        pictureOptions = listOf(
            PictureOption("u128_s2_p2_opt2_1", "reaksi, bereaksi", "", R.drawable.art_etq_bow, true),
            PictureOption("u128_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u128_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u128_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u128_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毛病",
        targetPinyin = "máobìng",
        targetTranslation = "keluhan",
        correctAnswer = "keluhan",
        audioToSpeak = "毛病",
        pictureOptions = listOf(
            PictureOption("u128_s2_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u128_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u128_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u128_s2_p2_q3_pc1_opt3", "keluhan", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u128_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s2_p2_m3_1", "毛病", "máobìng", "keluhan"),
            MatchPairItem("u128_s2_p2_m3_2", "弱", "ruò", "lemah"),
            MatchPairItem("u128_s2_p2_m3_3", "反应", "fǎnyìng", "reaksi, bereaksi")
        )
    ),

    Exercise(
        id = "u128_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lemah",
        sentenceWithBlank = "弱 (________)",
        targetHanzi = "弱",
        targetPinyin = "ruò",
        correctAnswer = "ruo",
        keyboardKeys = listOf("r", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "弱"
    ),

    Exercise(
        id = "u128_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "reaksi, bereaksi",
        sentenceWithBlank = "反应 (________)",
        targetHanzi = "反应",
        targetPinyin = "fǎnyìng",
        correctAnswer = "fanying",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "反应"
    ),

    Exercise(
        id = "u128_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这台 电脑 最近 出了 点 毛病。",
        targetPinyin = "Zhètái diànnǎo zuìjìn chūle diǎn máobìng.",
        targetTranslation = "Komputer ini belakangan ada sedikit masalah.",
        correctAnswer = "Komputer ini belakangan ada sedikit masalah.",
        audioToSpeak = "这台电脑最近出了点毛病。",
        options = listOf(
            "Komputer ini belakangan ada sedikit masalah.",
            "Setelah minum obat tidak ada reaksi buruk.",
            "Saya belakangan kurang tidur.",
            "Ini adalah kebiasaan buruk."
        )
    ),

    Exercise(
        id = "u128_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃完 药 后 没有任何 不良 反应。",
        targetPinyin = "Chīwán yào hòu méiyǒurènhé bùliáng fǎnyìng.",
        targetTranslation = "Setelah minum obat tidak ada reaksi buruk.",
        correctAnswer = "Setelah minum obat tidak ada reaksi buruk.",
        illustrationRes = 0,
        audioToSpeak = "吃完药后没有任何不良反应。",
        options = listOf(
            "Setelah minum obat tidak ada reaksi buruk.",
            "Laporan ini sama sekali tidak sesuai fakta.",
            "Kita harus mengubah kebiasaan buruk begadang.",
            "Saya tidak pernah minum kopi."
        )
    ),

    Exercise(
        id = "u128_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Komputer ini belakangan ada sedikit masalah.",
        targetHanzi = "这台 电脑 最近 出了 点 毛病。",
        targetPinyin = "Zhètái diànnǎo zuìjìn chūle diǎn máobìng.",
        wordChips = listOf("这台:Zhètái", "点:diǎn", "毛病。:máobìng.", "电脑:diànnǎo", "出了:chūle", "最近:zuìjìn"),
        correctAnswer = "这台,电脑,最近,出了,点,毛病。",
        illustrationRes = 0,
        audioToSpeak = "这台电脑最近出了点毛病。"
    ),

    Exercise(
        id = "u128_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah minum obat tidak ada reaksi buruk.",
        targetHanzi = "吃完 药 后 没有任何 不良 反应。",
        targetPinyin = "Chīwán yào hòu méiyǒurènhé bùliáng fǎnyìng.",
        wordChips = listOf("吃完:Chīwán", "没有任何:méiyǒurènhé", "后:hòu", "药:yào", "反应。:fǎnyìng.", "不良:bùliáng"),
        correctAnswer = "吃完,药,后,没有任何,不良,反应。",
        audioToSpeak = "吃完药后没有任何不良反应。"
    )
)
