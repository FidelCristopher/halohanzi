package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage7Part1Exercises = listOf(
    Exercise(
        id = "u187_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她毫不犹豫地答应了请求",
        targetPinyin = "Tā háobù yóuyù de dāying le qǐngqiú",
        targetTranslation = "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
        dialogueSpeakerText = "节日的广场上好不热闹",
        dialogueSpeakerPinyin = "Jiérì de guǎngchǎng shàng hǎobù rènao",
        dialogueBlankIsFirst = true,
        wordChips = listOf("犹豫:yóuyù", "答应:dāying", "毫不:háobù", "她:Tā", "请求:qǐngqiú", "地:de", "了:le"),
        correctAnswer = "她,毫不,犹豫,地,答应,了,请求",
        audioToSpeak = "她毫不犹豫地答应了请求"
    ),
    Exercise(
        id = "u187_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "节日的广场上好不热闹",
        targetPinyin = "Jiérì de guǎngchǎng shàng hǎobù rènao",
        targetTranslation = "Alun-alun pada hari raya sungguh sangat ramai.",
        dialogueSpeakerText = "她毫不犹豫地答应了请求",
        dialogueSpeakerPinyin = "Tā háobù yóuyù de dāying le qǐngqiú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上:shàng", "广场:guǎngchǎng", "好不:hǎobù", "节日:Jiérì", "热闹:rènao", "的:de"),
        correctAnswer = "节日,的,广场,上,好不,热闹",
        audioToSpeak = "节日的广场上好不热闹"
    ),
    Exercise(
        id = "u187_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她毫不犹豫地答应了请求",
        targetPinyin = "Tā háobù yóuyù de dāying le qǐngqiú",
        targetTranslation = "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
        sentenceWithBlank = "____ 毫不 犹豫 地 答应 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "请求:qǐngqiú", "犹豫:yóuyù", "答应:dāying"),
        correctAnswer = "她,请求",
        audioToSpeak = "她毫不犹豫地答应了请求"
    ),
    Exercise(
        id = "u187_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "节日的广场上好不热闹",
        targetPinyin = "Jiérì de guǎngchǎng shàng hǎobù rènao",
        targetTranslation = "Alun-alun pada hari raya sungguh sangat ramai.",
        sentenceWithBlank = "____ 的 广场 上 好不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("节日:Jiérì", "热闹:rènao", "上:shàng", "广场:guǎngchǎng"),
        correctAnswer = "节日,热闹",
        audioToSpeak = "节日的广场上好不热闹"
    ),
    Exercise(
        id = "u187_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫不",
        targetPinyin = "háobù",
        targetTranslation = "sama sekali tidak",
        correctAnswer = "sama sekali tidak",
        audioToSpeak = "毫不",
        pictureOptions = listOf(
            PictureOption("u187_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u187_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s7_p1_opt1_1", "sama sekali tidak", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u187_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好不",
        targetPinyin = "hǎobù",
        targetTranslation = "sangat / alangkah",
        correctAnswer = "sangat / alangkah",
        audioToSpeak = "好不",
        pictureOptions = listOf(
            PictureOption("u187_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u187_s7_p1_opt2_1", "sangat / alangkah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u187_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u187_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u187_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s7_p1_m3_1", "毫不", "háobù", "sama sekali tidak"),
            MatchPairItem("u187_s7_p1_m3_2", "好不", "hǎobù", "sangat / alangkah")
        )
    ),

    Exercise(
        id = "u187_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama sekali tidak",
        sentenceWithBlank = "毫不 (________)",
        targetHanzi = "毫不",
        targetPinyin = "háobù",
        correctAnswer = "haobu",
        keyboardKeys = listOf("h", "a", "o", "b", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "毫不"
    ),

    Exercise(
        id = "u187_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat / alangkah",
        sentenceWithBlank = "好不 (________)",
        targetHanzi = "好不",
        targetPinyin = "hǎobù",
        correctAnswer = "haobu",
        keyboardKeys = listOf("h", "a", "o", "b", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "好不"
    ),

    Exercise(
        id = "u187_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 毫不 犹豫 地 答应 了 请求",
        targetPinyin = "Tā háobù yóuyù de dāying le qǐngqiú",
        targetTranslation = "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
        correctAnswer = "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
        audioToSpeak = "她毫不犹豫地答应了请求",
        options = listOf(
            "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
            "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
            "Di dalam perpustakaan dilarang berbicara keras.",
            "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari."
        )
    ),

    Exercise(
        id = "u187_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "节日 的 广场 上 好不 热闹",
        targetPinyin = "Jiérì de guǎngchǎng shàng hǎobù rènao",
        targetTranslation = "Alun-alun pada hari raya sungguh sangat ramai.",
        correctAnswer = "Alun-alun pada hari raya sungguh sangat ramai.",
        illustrationRes = 0,
        audioToSpeak = "节日的广场上好不热闹",
        options = listOf(
            "Alun-alun pada hari raya sungguh sangat ramai.",
            "Dia memuji lukisan ini tiada henti.",
            "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
            "Menghadapi tantangan dia sama sekali tidak mundur."
        )
    ),

    Exercise(
        id = "u187_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
        targetHanzi = "她 毫不 犹豫 地 答应 了 请求",
        targetPinyin = "Tā háobù yóuyù de dāying le qǐngqiú",
        wordChips = listOf("犹豫:yóuyù", "答应:dāying", "毫不:háobù", "她:Tā", "请求:qǐngqiú", "地:de", "了:le"),
        correctAnswer = "她,毫不,犹豫,地,答应,了,请求",
        illustrationRes = 0,
        audioToSpeak = "她毫不犹豫地答应了请求"
    ),

    Exercise(
        id = "u187_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Alun-alun pada hari raya sungguh sangat ramai.",
        targetHanzi = "节日 的 广场 上 好不 热闹",
        targetPinyin = "Jiérì de guǎngchǎng shàng hǎobù rènao",
        wordChips = listOf("上:shàng", "广场:guǎngchǎng", "好不:hǎobù", "节日:Jiérì", "热闹:rènao", "的:de"),
        correctAnswer = "节日,的,广场,上,好不,热闹",
        audioToSpeak = "节日的广场上好不热闹"
    )
)

val bab187Stage7Part2Exercises = listOf(
    Exercise(
        id = "u187_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好不",
        targetPinyin = "hǎobù",
        targetTranslation = "sangat / alangkah",
        correctAnswer = "sangat / alangkah",
        audioToSpeak = "好不",
        pictureOptions = listOf(
            PictureOption("u187_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u187_s7_p2_opt1_1", "sangat / alangkah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u187_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u187_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u187_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫不",
        targetPinyin = "háobù",
        targetTranslation = "sama sekali tidak",
        correctAnswer = "sama sekali tidak",
        audioToSpeak = "毫不",
        pictureOptions = listOf(
            PictureOption("u187_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u187_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s7_p2_q2_pc1_opt4", "sama sekali tidak", "", R.drawable.art_fam_home, true),
            PictureOption("u187_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u187_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s7_p2_m2_1", "毫不", "háobù", "sama sekali tidak"),
            MatchPairItem("u187_s7_p2_m2_2", "好不", "hǎobù", "sangat / alangkah")
        )
    ),

    Exercise(
        id = "u187_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat / alangkah",
        sentenceWithBlank = "好不 (________)",
        targetHanzi = "好不",
        targetPinyin = "hǎobù",
        correctAnswer = "haobu",
        keyboardKeys = listOf("h", "a", "o", "b", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "好不"
    ),

    Exercise(
        id = "u187_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 挑战 他 毫不 退缩",
        targetPinyin = "Miànduì tiǎozhàn tā háobù tuìsuō",
        targetTranslation = "Menghadapi tantangan dia sama sekali tidak mundur.",
        correctAnswer = "Menghadapi tantangan dia sama sekali tidak mundur.",
        audioToSpeak = "面对挑战他毫不退缩",
        options = listOf(
            "Menghadapi tantangan dia sama sekali tidak mundur.",
            "Di dalam perpustakaan dilarang berbicara keras.",
            "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
            "Setelah makan sebaiknya tidak langsung berolahraga berat."
        )
    ),

    Exercise(
        id = "u187_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 场 演出 真是 好不 精彩",
        targetPinyin = "Zhè chǎng yǎnchū zhēnshì hǎobù jīngcǎi",
        targetTranslation = "Pertunjukan ini sungguh amat memukau.",
        correctAnswer = "Pertunjukan ini sungguh amat memukau.",
        illustrationRes = 0,
        audioToSpeak = "这场演出真是好不精彩",
        options = listOf(
            "Pertunjukan ini sungguh amat memukau.",
            "Dia menyetujui permintaan itu tanpa ragu sedikit pun.",
            "Alun-alun pada hari raya sungguh sangat ramai.",
            "Menghadapi tantangan dia sama sekali tidak mundur."
        )
    ),

    Exercise(
        id = "u187_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi tantangan dia sama sekali tidak mundur.",
        targetHanzi = "面对 挑战 他 毫不 退缩",
        targetPinyin = "Miànduì tiǎozhàn tā háobù tuìsuō",
        wordChips = listOf("他:tā", "毫不:háobù", "退缩:tuìsuō", "面对:Miànduì", "挑战:tiǎozhàn"),
        correctAnswer = "面对,挑战,他,毫不,退缩",
        illustrationRes = 0,
        audioToSpeak = "面对挑战他毫不退缩"
    ),

    Exercise(
        id = "u187_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan ini sungguh amat memukau.",
        targetHanzi = "这 场 演出 真是 好不 精彩",
        targetPinyin = "Zhè chǎng yǎnchū zhēnshì hǎobù jīngcǎi",
        wordChips = listOf("好不:hǎobù", "这:Zhè", "场:chǎng", "精彩:jīngcǎi", "真是:zhēnshì", "演出:yǎnchū"),
        correctAnswer = "这,场,演出,真是,好不,精彩",
        audioToSpeak = "这场演出真是好不精彩"
    )
)
