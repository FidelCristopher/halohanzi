package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage6Part1Exercises = listOf(
    Exercise(
        id = "u115_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "橙子非常甜。",
        targetPinyin = "Chéngzi fēicháng tián.",
        targetTranslation = "Jeruk manisnya sangat manis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("橙子:Chéngzi", "非常:fēicháng", "甜。:tián."),
        correctAnswer = "橙子,非常,甜。",
        audioToSpeak = "橙子非常甜。"
    ),
    Exercise(
        id = "u115_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "熊猫爱吃竹子。",
        targetPinyin = "Xióngmāo ài chī zhúzi.",
        targetTranslation = "Panda suka makan bambu.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("熊猫:Xióngmāo", "吃:chī", "竹子。:zhúzi.", "爱:ài"),
        correctAnswer = "熊猫,爱,吃,竹子。",
        audioToSpeak = "熊猫爱吃竹子。"
    ),
    Exercise(
        id = "u115_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "橙子非常甜。",
        targetPinyin = "Chéngzi fēicháng tián.",
        targetTranslation = "Jeruk manisnya sangat manis.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("橙子:Chéngzi", "甜。:tián.", "非常:fēicháng", "熊猫:Xióngmāo"),
        correctAnswer = "橙子,甜。",
        audioToSpeak = "橙子非常甜。"
    ),
    Exercise(
        id = "u115_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "熊猫爱吃竹子。",
        targetPinyin = "Xióngmāo ài chī zhúzi.",
        targetTranslation = "Panda suka makan bambu.",
        sentenceWithBlank = "____ 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("熊猫:Xióngmāo", "竹子。:zhúzi.", "吃:chī", "爱:ài"),
        correctAnswer = "熊猫,竹子。",
        audioToSpeak = "熊猫爱吃竹子。"
    ),
    Exercise(
        id = "u115_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橙子",
        targetPinyin = "chéngzi",
        targetTranslation = "Jeruk manis",
        correctAnswer = "Jeruk manis",
        audioToSpeak = "橙子",
        pictureOptions = listOf(
            PictureOption("u115_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u115_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s6_p1_opt1_1", "Jeruk manis", "", R.drawable.art_food_cake, true),
            PictureOption("u115_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u115_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橘子",
        targetPinyin = "júzi",
        targetTranslation = "Jeruk mandarin",
        correctAnswer = "Jeruk mandarin",
        audioToSpeak = "橘子",
        pictureOptions = listOf(
            PictureOption("u115_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u115_s6_p1_opt2_1", "Jeruk mandarin", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u115_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u115_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竹子",
        targetPinyin = "zhúzi",
        targetTranslation = "Bambu",
        correctAnswer = "Bambu",
        audioToSpeak = "竹子",
        pictureOptions = listOf(
            PictureOption("u115_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s6_p1_q3_pc1_opt3", "Bambu", "", R.drawable.art_child_boy, true),
            PictureOption("u115_s6_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u115_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u115_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s6_p1_m3_1", "橙子", "chéngzi", "Jeruk manis"),
            MatchPairItem("u115_s6_p1_m3_2", "橘子", "júzi", "Jeruk mandarin"),
            MatchPairItem("u115_s6_p1_m3_3", "竹子", "zhúzi", "Bambu")
        )
    ),

    Exercise(
        id = "u115_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jeruk manis",
        sentenceWithBlank = "橙子 (________)",
        targetHanzi = "橙子",
        targetPinyin = "chéngzi",
        correctAnswer = "chengzi",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "橙子"
    ),

    Exercise(
        id = "u115_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jeruk mandarin",
        sentenceWithBlank = "橘子 (________)",
        targetHanzi = "橘子",
        targetPinyin = "júzi",
        correctAnswer = "juzi",
        keyboardKeys = listOf("j", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "橘子"
    ),

    Exercise(
        id = "u115_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "橙子 非常 甜。",
        targetPinyin = "Chéngzi fēicháng tián.",
        targetTranslation = "Jeruk manisnya sangat manis.",
        correctAnswer = "Jeruk manisnya sangat manis.",
        audioToSpeak = "橙子非常甜。",
        options = listOf(
            "Jeruk manisnya sangat manis.",
            "Pendarahannya sudah berhenti.",
            "Siapa pun tidak bisa menghalangiku belajar.",
            "Setelah minum obat, rasa sakitnya pun berhenti."
        )
    ),

    Exercise(
        id = "u115_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "熊猫 爱 吃 竹子。",
        targetPinyin = "Xióngmāo ài chī zhúzi.",
        targetTranslation = "Panda suka makan bambu.",
        correctAnswer = "Panda suka makan bambu.",
        illustrationRes = 0,
        audioToSpeak = "熊猫爱吃竹子。",
        options = listOf(
            "Panda suka makan bambu.",
            "Jeruk manisnya sangat manis.",
            "Jeruk mandarin musim gugur manis dan lezat.",
            "Di gunung tumbuh banyak bambu hijau."
        )
    ),

    Exercise(
        id = "u115_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jeruk manisnya sangat manis.",
        targetHanzi = "橙子 非常 甜。",
        targetPinyin = "Chéngzi fēicháng tián.",
        wordChips = listOf("橙子:Chéngzi", "非常:fēicháng", "甜。:tián."),
        correctAnswer = "橙子,非常,甜。",
        illustrationRes = 0,
        audioToSpeak = "橙子非常甜。"
    ),

    Exercise(
        id = "u115_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panda suka makan bambu.",
        targetHanzi = "熊猫 爱 吃 竹子。",
        targetPinyin = "Xióngmāo ài chī zhúzi.",
        wordChips = listOf("熊猫:Xióngmāo", "吃:chī", "竹子。:zhúzi.", "爱:ài"),
        correctAnswer = "熊猫,爱,吃,竹子。",
        audioToSpeak = "熊猫爱吃竹子。"
    )
)

val bab115Stage6Part2Exercises = listOf(
    Exercise(
        id = "u115_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橘子",
        targetPinyin = "júzi",
        targetTranslation = "Jeruk mandarin",
        correctAnswer = "Jeruk mandarin",
        audioToSpeak = "橘子",
        pictureOptions = listOf(
            PictureOption("u115_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u115_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u115_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u115_s6_p2_opt1_1", "Jeruk mandarin", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u115_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竹子",
        targetPinyin = "zhúzi",
        targetTranslation = "Bambu",
        correctAnswer = "Bambu",
        audioToSpeak = "竹子",
        pictureOptions = listOf(
            PictureOption("u115_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u115_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u115_s6_p2_opt2_1", "Bambu", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u115_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橙子",
        targetPinyin = "chéngzi",
        targetTranslation = "Jeruk manis",
        correctAnswer = "Jeruk manis",
        audioToSpeak = "橙子",
        pictureOptions = listOf(
            PictureOption("u115_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u115_s6_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u115_s6_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s6_p2_q3_pc1_opt2", "Jeruk manis", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u115_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s6_p2_m3_1", "橙子", "chéngzi", "Jeruk manis"),
            MatchPairItem("u115_s6_p2_m3_2", "橘子", "júzi", "Jeruk mandarin"),
            MatchPairItem("u115_s6_p2_m3_3", "竹子", "zhúzi", "Bambu")
        )
    ),

    Exercise(
        id = "u115_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jeruk mandarin",
        sentenceWithBlank = "橘子 (________)",
        targetHanzi = "橘子",
        targetPinyin = "júzi",
        correctAnswer = "juzi",
        keyboardKeys = listOf("j", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "橘子"
    ),

    Exercise(
        id = "u115_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bambu",
        sentenceWithBlank = "竹子 (________)",
        targetHanzi = "竹子",
        targetPinyin = "zhúzi",
        correctAnswer = "zhuzi",
        keyboardKeys = listOf("z", "h", "u", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "竹子"
    ),

    Exercise(
        id = "u115_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 的 橘子 又甜 又 好吃。",
        targetPinyin = "Qiūtiān de júzi yòutián yòu hǎochī.",
        targetTranslation = "Jeruk mandarin musim gugur manis dan lezat.",
        correctAnswer = "Jeruk mandarin musim gugur manis dan lezat.",
        audioToSpeak = "秋天的橘子又甜又好吃。",
        options = listOf(
            "Jeruk mandarin musim gugur manis dan lezat.",
            "Siapa pun tidak bisa menghalangiku belajar.",
            "Setelah minum obat, rasa sakitnya pun berhenti.",
            "Harap serahkan tugas besok."
        )
    ),

    Exercise(
        id = "u115_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "山上 长 着 很多 绿色 竹子。",
        targetPinyin = "Shānshàng zhǎng zhe hěnduō lǜsè zhúzi.",
        targetTranslation = "Di gunung tumbuh banyak bambu hijau.",
        correctAnswer = "Di gunung tumbuh banyak bambu hijau.",
        illustrationRes = 0,
        audioToSpeak = "山上长着很多绿色竹子。",
        options = listOf(
            "Di gunung tumbuh banyak bambu hijau.",
            "Panda suka makan bambu.",
            "Jeruk mandarin musim gugur manis dan lezat.",
            "Kelinci putih kecil sangat lucu."
        )
    ),

    Exercise(
        id = "u115_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jeruk mandarin musim gugur manis dan lezat.",
        targetHanzi = "秋天 的 橘子 又甜 又 好吃。",
        targetPinyin = "Qiūtiān de júzi yòutián yòu hǎochī.",
        wordChips = listOf("橘子:júzi", "又甜:yòutián", "秋天:Qiūtiān", "的:de", "好吃。:hǎochī.", "又:yòu"),
        correctAnswer = "秋天,的,橘子,又甜,又,好吃。",
        illustrationRes = 0,
        audioToSpeak = "秋天的橘子又甜又好吃。"
    ),

    Exercise(
        id = "u115_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di gunung tumbuh banyak bambu hijau.",
        targetHanzi = "山上 长 着 很多 绿色 竹子。",
        targetPinyin = "Shānshàng zhǎng zhe hěnduō lǜsè zhúzi.",
        wordChips = listOf("着:zhe", "竹子。:zhúzi.", "长:zhǎng", "绿色:lǜsè", "山上:Shānshàng", "很多:hěnduō"),
        correctAnswer = "山上,长,着,很多,绿色,竹子。",
        audioToSpeak = "山上长着很多绿色竹子。"
    )
)
