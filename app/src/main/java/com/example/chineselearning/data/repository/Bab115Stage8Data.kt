package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage8Part1Exercises = listOf(
    Exercise(
        id = "u115_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我用叉子吃面。",
        targetPinyin = "Wǒ yòng chāzi chī miàn.",
        targetTranslation = "Aku makan mi pakai garpu.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("面。:miàn.", "我:Wǒ", "叉子:chāzi", "吃:chī", "用:yòng"),
        correctAnswer = "我,用,叉子,吃,面。",
        audioToSpeak = "我用叉子吃面。"
    ),
    Exercise(
        id = "u115_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "上课铃响了。",
        targetPinyin = "Shàngkè líng xiǎng le.",
        targetTranslation = "Bel masuk kelas sudah berbunyi.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "铃:líng", "响:xiǎng", "上课:Shàngkè"),
        correctAnswer = "上课,铃,响,了。",
        audioToSpeak = "上课铃响了。"
    ),
    Exercise(
        id = "u115_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我用叉子吃面。",
        targetPinyin = "Wǒ yòng chāzi chī miàn.",
        targetTranslation = "Aku makan mi pakai garpu.",
        sentenceWithBlank = "____ 用 叉子 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "面。:miàn.", "叉子:chāzi", "吃:chī"),
        correctAnswer = "我,面。",
        audioToSpeak = "我用叉子吃面。"
    ),
    Exercise(
        id = "u115_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "上课铃响了。",
        targetPinyin = "Shàngkè líng xiǎng le.",
        targetTranslation = "Bel masuk kelas sudah berbunyi.",
        sentenceWithBlank = "____ 铃 响 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("上课:Shàngkè", "了。:le.", "铃:líng", "响:xiǎng"),
        correctAnswer = "上课,了。",
        audioToSpeak = "上课铃响了。"
    ),
    Exercise(
        id = "u115_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叉子",
        targetPinyin = "chāzi",
        targetTranslation = "Garpu",
        correctAnswer = "Garpu",
        audioToSpeak = "叉子",
        pictureOptions = listOf(
            PictureOption("u115_s8_p1_opt1_1", "Garpu", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s8_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u115_s8_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s8_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u115_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇子",
        targetPinyin = "shànzi",
        targetTranslation = "Kipas tangan",
        correctAnswer = "Kipas tangan",
        audioToSpeak = "扇子",
        pictureOptions = listOf(
            PictureOption("u115_s8_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u115_s8_p1_opt2_1", "Kipas tangan", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s8_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u115_s8_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u115_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铃",
        targetPinyin = "líng",
        targetTranslation = "Bel / lonceng",
        correctAnswer = "Bel / lonceng",
        audioToSpeak = "铃",
        pictureOptions = listOf(
            PictureOption("u115_s8_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u115_s8_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u115_s8_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s8_p1_q3_pc1_opt4", "Bel / lonceng", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u115_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s8_p1_m3_1", "叉子", "chāzi", "Garpu"),
            MatchPairItem("u115_s8_p1_m3_2", "扇子", "shànzi", "Kipas tangan"),
            MatchPairItem("u115_s8_p1_m3_3", "铃", "líng", "Bel / lonceng")
        )
    ),

    Exercise(
        id = "u115_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Garpu",
        sentenceWithBlank = "叉子 (________)",
        targetHanzi = "叉子",
        targetPinyin = "chāzi",
        correctAnswer = "chazi",
        keyboardKeys = listOf("c", "h", "a", "z", "i", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "叉子"
    ),

    Exercise(
        id = "u115_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kipas tangan",
        sentenceWithBlank = "扇子 (________)",
        targetHanzi = "扇子",
        targetPinyin = "shànzi",
        correctAnswer = "shanzi",
        keyboardKeys = listOf("s", "h", "a", "n", "z", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "扇子"
    ),

    Exercise(
        id = "u115_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 用 叉子 吃 面。",
        targetPinyin = "Wǒ yòng chāzi chī miàn.",
        targetTranslation = "Aku makan mi pakai garpu.",
        correctAnswer = "Aku makan mi pakai garpu.",
        audioToSpeak = "我用叉子吃面。",
        options = listOf(
            "Aku makan mi pakai garpu.",
            "Aku membelinya menggantikanmu.",
            "Tolong sampaikan salamku kepada orang tua.",
            "Aku sudah mengajukan permohonan secara daring."
        )
    ),

    Exercise(
        id = "u115_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "上课 铃 响 了。",
        targetPinyin = "Shàngkè líng xiǎng le.",
        targetTranslation = "Bel masuk kelas sudah berbunyi.",
        correctAnswer = "Bel masuk kelas sudah berbunyi.",
        illustrationRes = 0,
        audioToSpeak = "上课铃响了。",
        options = listOf(
            "Bel masuk kelas sudah berbunyi.",
            "Beberapa ekor bebek berenang riang di sungai.",
            "Kelinci kecil sedang makan wortel di padang rumput.",
            "Aku makan mi pakai garpu."
        )
    ),

    Exercise(
        id = "u115_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku makan mi pakai garpu.",
        targetHanzi = "我 用 叉子 吃 面。",
        targetPinyin = "Wǒ yòng chāzi chī miàn.",
        wordChips = listOf("面。:miàn.", "我:Wǒ", "叉子:chāzi", "吃:chī", "用:yòng"),
        correctAnswer = "我,用,叉子,吃,面。",
        illustrationRes = 0,
        audioToSpeak = "我用叉子吃面。"
    ),

    Exercise(
        id = "u115_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bel masuk kelas sudah berbunyi.",
        targetHanzi = "上课 铃 响 了。",
        targetPinyin = "Shàngkè líng xiǎng le.",
        wordChips = listOf("了。:le.", "铃:líng", "响:xiǎng", "上课:Shàngkè"),
        correctAnswer = "上课,铃,响,了。",
        audioToSpeak = "上课铃响了。"
    )
)

val bab115Stage8Part2Exercises = listOf(
    Exercise(
        id = "u115_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇子",
        targetPinyin = "shànzi",
        targetTranslation = "Kipas tangan",
        correctAnswer = "Kipas tangan",
        audioToSpeak = "扇子",
        pictureOptions = listOf(
            PictureOption("u115_s8_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u115_s8_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s8_p2_opt1_1", "Kipas tangan", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s8_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u115_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铃",
        targetPinyin = "líng",
        targetTranslation = "Bel / lonceng",
        correctAnswer = "Bel / lonceng",
        audioToSpeak = "铃",
        pictureOptions = listOf(
            PictureOption("u115_s8_p2_opt2_1", "Bel / lonceng", "", R.drawable.art_gram_future, true),
            PictureOption("u115_s8_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u115_s8_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s8_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u115_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "叉子",
        targetPinyin = "chāzi",
        targetTranslation = "Garpu",
        correctAnswer = "Garpu",
        audioToSpeak = "叉子",
        pictureOptions = listOf(
            PictureOption("u115_s8_p2_q3_pc1_opt1", "Garpu", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s8_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u115_s8_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s8_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u115_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s8_p2_m3_1", "叉子", "chāzi", "Garpu"),
            MatchPairItem("u115_s8_p2_m3_2", "扇子", "shànzi", "Kipas tangan"),
            MatchPairItem("u115_s8_p2_m3_3", "铃", "líng", "Bel / lonceng")
        )
    ),

    Exercise(
        id = "u115_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kipas tangan",
        sentenceWithBlank = "扇子 (________)",
        targetHanzi = "扇子",
        targetPinyin = "shànzi",
        correctAnswer = "shanzi",
        keyboardKeys = listOf("s", "h", "a", "n", "z", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "扇子"
    ),

    Exercise(
        id = "u115_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bel / lonceng",
        sentenceWithBlank = "铃 (________)",
        targetHanzi = "铃",
        targetPinyin = "líng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "铃"
    ),

    Exercise(
        id = "u115_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 奶奶 喜欢 拿 着 扇子。",
        targetPinyin = "Xiàtiān nǎinai xǐhuan ná zhe shànzi.",
        targetTranslation = "Di musim panas nenek suka memegang kipas tangan.",
        correctAnswer = "Di musim panas nenek suka memegang kipas tangan.",
        audioToSpeak = "夏天奶奶喜欢拿着扇子。",
        options = listOf(
            "Di musim panas nenek suka memegang kipas tangan.",
            "Tolong sampaikan salamku kepada orang tua.",
            "Aku sudah mengajukan permohonan secara daring.",
            "Jeruk manisnya sangat manis."
        )
    ),

    Exercise(
        id = "u115_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "门铃 响 了， 快 去 开门。",
        targetPinyin = "Ménlíng xiǎng le, kuài qù kāimén.",
        targetTranslation = "Bel pintu berbunyi, cepat pergi buka pintu.",
        correctAnswer = "Bel pintu berbunyi, cepat pergi buka pintu.",
        illustrationRes = 0,
        audioToSpeak = "门铃响了，快去开门。",
        options = listOf(
            "Bel pintu berbunyi, cepat pergi buka pintu.",
            "Kelinci kecil sedang makan wortel di padang rumput.",
            "Aku makan mi pakai garpu.",
            "Bel masuk kelas sudah berbunyi."
        )
    ),

    Exercise(
        id = "u115_s8_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di musim panas nenek suka memegang kipas tangan.",
        targetHanzi = "夏天 奶奶 喜欢 拿 着 扇子。",
        targetPinyin = "Xiàtiān nǎinai xǐhuan ná zhe shànzi.",
        wordChips = listOf("夏天:Xiàtiān", "喜欢:xǐhuan", "奶奶:nǎinai", "拿:ná", "着:zhe", "扇子。:shànzi."),
        correctAnswer = "夏天,奶奶,喜欢,拿,着,扇子。",
        illustrationRes = 0,
        audioToSpeak = "夏天奶奶喜欢拿着扇子。"
    ),

    Exercise(
        id = "u115_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bel pintu berbunyi, cepat pergi buka pintu.",
        targetHanzi = "门铃 响 了， 快 去 开门。",
        targetPinyin = "Ménlíng xiǎng le, kuài qù kāimén.",
        wordChips = listOf("了，:le,", "去:qù", "门铃:Ménlíng", "快:kuài", "响:xiǎng", "开门。:kāimén."),
        correctAnswer = "门铃,响,了，,快,去,开门。",
        audioToSpeak = "门铃响了，快去开门。"
    )
)
