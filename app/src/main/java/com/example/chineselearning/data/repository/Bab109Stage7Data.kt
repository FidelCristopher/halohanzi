package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage7Part1Exercises = listOf(
    Exercise(
        id = "u109_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件衣服很薄。",
        targetPinyin = "Zhè jiàn yīfu hěn báo.",
        targetTranslation = "Baju ini sangat tipis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("件:jiàn", "衣服:yīfu", "薄。:báo.", "很:hěn", "这:Zhè"),
        correctAnswer = "这,件,衣服,很,薄。",
        audioToSpeak = "这件衣服很薄。"
    ),
    Exercise(
        id = "u109_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个箱子太沉了。",
        targetPinyin = "Zhège xiāngzi tài chén le.",
        targetTranslation = "Koper ini terlalu berat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("箱子:xiāngzi", "了。:le.", "这个:Zhège", "太:tài", "沉:chén"),
        correctAnswer = "这个,箱子,太,沉,了。",
        audioToSpeak = "这个箱子太沉了。"
    ),
    Exercise(
        id = "u109_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件衣服很薄。",
        targetPinyin = "Zhè jiàn yīfu hěn báo.",
        targetTranslation = "Baju ini sangat tipis.",
        sentenceWithBlank = "____ 件 衣服 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "薄。:báo.", "件:jiàn", "衣服:yīfu"),
        correctAnswer = "这,薄。",
        audioToSpeak = "这件衣服很薄。"
    ),
    Exercise(
        id = "u109_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个箱子太沉了。",
        targetPinyin = "Zhège xiāngzi tài chén le.",
        targetTranslation = "Koper ini terlalu berat.",
        sentenceWithBlank = "____ 箱子 太 沉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "了。:le.", "箱子:xiāngzi", "太:tài"),
        correctAnswer = "这个,了。",
        audioToSpeak = "这个箱子太沉了。"
    ),
    Exercise(
        id = "u109_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薄",
        targetPinyin = "báo",
        targetTranslation = "Tipis",
        correctAnswer = "Tipis",
        audioToSpeak = "薄",
        pictureOptions = listOf(
            PictureOption("u109_s7_p1_opt1_1", "Tipis", "", R.drawable.art_fam_home, true),
            PictureOption("u109_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u109_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u109_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u109_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉",
        targetPinyin = "chén",
        targetTranslation = "Berat / tenggelam",
        correctAnswer = "Berat / tenggelam",
        audioToSpeak = "沉",
        pictureOptions = listOf(
            PictureOption("u109_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u109_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u109_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u109_s7_p1_opt2_1", "Berat / tenggelam", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u109_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s7_p1_m3_1", "薄", "báo", "Tipis"),
            MatchPairItem("u109_s7_p1_m3_2", "沉", "chén", "Berat / tenggelam")
        )
    ),

    Exercise(
        id = "u109_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tipis",
        sentenceWithBlank = "薄 (________)",
        targetHanzi = "薄",
        targetPinyin = "báo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "薄"
    ),

    Exercise(
        id = "u109_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berat / tenggelam",
        sentenceWithBlank = "沉 (________)",
        targetHanzi = "沉",
        targetPinyin = "chén",
        correctAnswer = "chen",
        keyboardKeys = listOf("c", "h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "沉"
    ),

    Exercise(
        id = "u109_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 衣服 很 薄。",
        targetPinyin = "Zhè jiàn yīfu hěn báo.",
        targetTranslation = "Baju ini sangat tipis.",
        correctAnswer = "Baju ini sangat tipis.",
        audioToSpeak = "这件衣服很薄。",
        options = listOf(
            "Baju ini sangat tipis.",
            "Tokoh-tokoh dalam buku ini sangat menarik.",
            "Ini adalah kisah nyata.",
            "Dia pandai melukis."
        )
    ),

    Exercise(
        id = "u109_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 箱子 太 沉 了。",
        targetPinyin = "Zhège xiāngzi tài chén le.",
        targetTranslation = "Koper ini terlalu berat.",
        correctAnswer = "Koper ini terlalu berat.",
        illustrationRes = 0,
        audioToSpeak = "这个箱子太沉了。",
        options = listOf(
            "Koper ini terlalu berat.",
            "Waktunya sangat cukup, tidak perlu terburu-buru.",
            "Baju ini sangat tipis.",
            "Hari ini sangat dingin, jangan pakai baju terlalu tipis."
        )
    ),

    Exercise(
        id = "u109_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju ini sangat tipis.",
        targetHanzi = "这 件 衣服 很 薄。",
        targetPinyin = "Zhè jiàn yīfu hěn báo.",
        wordChips = listOf("件:jiàn", "衣服:yīfu", "薄。:báo.", "很:hěn", "这:Zhè"),
        correctAnswer = "这,件,衣服,很,薄。",
        illustrationRes = 0,
        audioToSpeak = "这件衣服很薄。"
    ),

    Exercise(
        id = "u109_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koper ini terlalu berat.",
        targetHanzi = "这个 箱子 太 沉 了。",
        targetPinyin = "Zhège xiāngzi tài chén le.",
        wordChips = listOf("箱子:xiāngzi", "了。:le.", "这个:Zhège", "太:tài", "沉:chén"),
        correctAnswer = "这个,箱子,太,沉,了。",
        audioToSpeak = "这个箱子太沉了。"
    )
)

val bab109Stage7Part2Exercises = listOf(
    Exercise(
        id = "u109_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沉",
        targetPinyin = "chén",
        targetTranslation = "Berat / tenggelam",
        correctAnswer = "Berat / tenggelam",
        audioToSpeak = "沉",
        pictureOptions = listOf(
            PictureOption("u109_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u109_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u109_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s7_p2_opt1_1", "Berat / tenggelam", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u109_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薄",
        targetPinyin = "báo",
        targetTranslation = "Tipis",
        correctAnswer = "Tipis",
        audioToSpeak = "薄",
        pictureOptions = listOf(
            PictureOption("u109_s7_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u109_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u109_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u109_s7_p2_q2_pc1_opt1", "Tipis", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u109_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s7_p2_m2_1", "薄", "báo", "Tipis"),
            MatchPairItem("u109_s7_p2_m2_2", "沉", "chén", "Berat / tenggelam")
        )
    ),

    Exercise(
        id = "u109_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berat / tenggelam",
        sentenceWithBlank = "沉 (________)",
        targetHanzi = "沉",
        targetPinyin = "chén",
        correctAnswer = "chen",
        keyboardKeys = listOf("c", "h", "e", "n", "a", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "沉"
    ),

    Exercise(
        id = "u109_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 很冷， 别 穿 太 薄。",
        targetPinyin = "Jīntiān hěnlěng, bié chuān tài báo.",
        targetTranslation = "Hari ini sangat dingin, jangan pakai baju terlalu tipis.",
        correctAnswer = "Hari ini sangat dingin, jangan pakai baju terlalu tipis.",
        audioToSpeak = "今天很冷，别穿太薄。",
        options = listOf(
            "Hari ini sangat dingin, jangan pakai baju terlalu tipis.",
            "Ini adalah kisah nyata.",
            "Dia pandai melukis.",
            "Di antara kami terjalin persahabatan yang erat."
        )
    ),

    Exercise(
        id = "u109_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "书包 很沉， 我 帮 你 拿。",
        targetPinyin = "Shūbāo hěnchén, wǒ bāng nǐ ná.",
        targetTranslation = "Tas sekolahnya berat, biar kubantu membawanya.",
        correctAnswer = "Tas sekolahnya berat, biar kubantu membawanya.",
        illustrationRes = 0,
        audioToSpeak = "书包很沉，我帮你拿。",
        options = listOf(
            "Tas sekolahnya berat, biar kubantu membawanya.",
            "Baju ini sangat tipis.",
            "Koper ini terlalu berat.",
            "Hari ini sangat dingin, jangan pakai baju terlalu tipis."
        )
    ),

    Exercise(
        id = "u109_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini sangat dingin, jangan pakai baju terlalu tipis.",
        targetHanzi = "今天 很冷， 别 穿 太 薄。",
        targetPinyin = "Jīntiān hěnlěng, bié chuān tài báo.",
        wordChips = listOf("别:bié", "今天:Jīntiān", "很冷，:hěnlěng,", "太:tài", "穿:chuān", "薄。:báo."),
        correctAnswer = "今天,很冷，,别,穿,太,薄。",
        illustrationRes = 0,
        audioToSpeak = "今天很冷，别穿太薄。"
    ),

    Exercise(
        id = "u109_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tas sekolahnya berat, biar kubantu membawanya.",
        targetHanzi = "书包 很沉， 我 帮 你 拿。",
        targetPinyin = "Shūbāo hěnchén, wǒ bāng nǐ ná.",
        wordChips = listOf("你:nǐ", "帮:bāng", "拿。:ná.", "很沉，:hěnchén,", "书包:Shūbāo", "我:wǒ"),
        correctAnswer = "书包,很沉，,我,帮,你,拿。",
        audioToSpeak = "书包很沉，我帮你拿。"
    )
)
