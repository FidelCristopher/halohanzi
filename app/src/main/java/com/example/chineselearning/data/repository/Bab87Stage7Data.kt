package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage7Part1Exercises = listOf(
    Exercise(
        id = "u87_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的球鞋破了。",
        targetPinyin = "Wǒ de qiúxié pò le.",
        targetTranslation = "Sepatu olahraga saya rusak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "了。:le.", "球鞋:qiúxié", "我:Wǒ", "破:pò"),
        correctAnswer = "我,的,球鞋,破,了。",
        audioToSpeak = "我的球鞋破了。"
    ),
    Exercise(
        id = "u87_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "五加上三等于八。",
        targetPinyin = "Wǔ jiāshàng sān děngyú bā.",
        targetTranslation = "Lima ditambah tiga sama dengan delapan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("五:Wǔ", "等于:děngyú", "加上:jiāshàng", "八。:bā.", "三:sān"),
        correctAnswer = "五,加上,三,等于,八。",
        audioToSpeak = "五加上三等于八。"
    ),
    Exercise(
        id = "u87_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的球鞋破了。",
        targetPinyin = "Wǒ de qiúxié pò le.",
        targetTranslation = "Sepatu olahraga saya rusak.",
        sentenceWithBlank = "____ 的 球鞋 破 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "的:de", "球鞋:qiúxié"),
        correctAnswer = "我,了。",
        audioToSpeak = "我的球鞋破了。"
    ),
    Exercise(
        id = "u87_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "五加上三等于八。",
        targetPinyin = "Wǔ jiāshàng sān děngyú bā.",
        targetTranslation = "Lima ditambah tiga sama dengan delapan.",
        sentenceWithBlank = "____ 加上 三 等于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("五:Wǔ", "八。:bā.", "等于:děngyú", "加上:jiāshàng"),
        correctAnswer = "五,八。",
        audioToSpeak = "五加上三等于八。"
    ),
    Exercise(
        id = "u87_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破",
        targetPinyin = "pò",
        targetTranslation = "Memecahkan / rusak",
        correctAnswer = "Memecahkan / rusak",
        audioToSpeak = "破",
        pictureOptions = listOf(
            PictureOption("u87_s7_p1_opt1_1", "Memecahkan / rusak", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u87_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u87_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加上",
        targetPinyin = "jiāshàng",
        targetTranslation = "Ditambah lagi",
        correctAnswer = "Ditambah lagi",
        audioToSpeak = "加上",
        pictureOptions = listOf(
            PictureOption("u87_s7_p1_opt2_1", "Ditambah lagi", "", R.drawable.art_pos_up, true),
            PictureOption("u87_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u87_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u87_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s7_p1_m3_1", "破", "pò", "Memecahkan / rusak"),
            MatchPairItem("u87_s7_p1_m3_2", "加上", "jiāshàng", "Ditambah lagi")
        )
    ),

    Exercise(
        id = "u87_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memecahkan / rusak",
        sentenceWithBlank = "破 (________)",
        targetHanzi = "破",
        targetPinyin = "pò",
        correctAnswer = "po",
        keyboardKeys = listOf("p", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "破"
    ),

    Exercise(
        id = "u87_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ditambah lagi",
        sentenceWithBlank = "加上 (________)",
        targetHanzi = "加上",
        targetPinyin = "jiāshàng",
        correctAnswer = "jiashang",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "加上"
    ),

    Exercise(
        id = "u87_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 球鞋 破 了。",
        targetPinyin = "Wǒ de qiúxié pò le.",
        targetTranslation = "Sepatu olahraga saya rusak.",
        correctAnswer = "Sepatu olahraga saya rusak.",
        audioToSpeak = "我的球鞋破了。",
        options = listOf(
            "Sepatu olahraga saya rusak.",
            "Banyak penggemar bola datang menonton pertandingan ini.",
            "Tim kami menang!",
            "Dia mengalahkan lawan."
        )
    ),

    Exercise(
        id = "u87_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "五 加上 三 等于 八。",
        targetPinyin = "Wǔ jiāshàng sān děngyú bā.",
        targetTranslation = "Lima ditambah tiga sama dengan delapan.",
        correctAnswer = "Lima ditambah tiga sama dengan delapan.",
        illustrationRes = 0,
        audioToSpeak = "五加上三等于八。",
        options = listOf(
            "Lima ditambah tiga sama dengan delapan.",
            "Atlet ini kemampuannya sangat kuat.",
            "Sepatu olahraga saya rusak.",
            "Dia hari ini memecahkan rekor dunia!"
        )
    ),

    Exercise(
        id = "u87_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepatu olahraga saya rusak.",
        targetHanzi = "我 的 球鞋 破 了。",
        targetPinyin = "Wǒ de qiúxié pò le.",
        wordChips = listOf("的:de", "了。:le.", "球鞋:qiúxié", "我:Wǒ", "破:pò"),
        correctAnswer = "我,的,球鞋,破,了。",
        illustrationRes = 0,
        audioToSpeak = "我的球鞋破了。"
    ),

    Exercise(
        id = "u87_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lima ditambah tiga sama dengan delapan.",
        targetHanzi = "五 加上 三 等于 八。",
        targetPinyin = "Wǔ jiāshàng sān děngyú bā.",
        wordChips = listOf("五:Wǔ", "等于:děngyú", "加上:jiāshàng", "八。:bā.", "三:sān"),
        correctAnswer = "五,加上,三,等于,八。",
        audioToSpeak = "五加上三等于八。"
    )
)

val bab87Stage7Part2Exercises = listOf(
    Exercise(
        id = "u87_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加上",
        targetPinyin = "jiāshàng",
        targetTranslation = "Ditambah lagi",
        correctAnswer = "Ditambah lagi",
        audioToSpeak = "加上",
        pictureOptions = listOf(
            PictureOption("u87_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u87_s7_p2_opt1_1", "Ditambah lagi", "", R.drawable.art_pos_up, true),
            PictureOption("u87_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u87_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破",
        targetPinyin = "pò",
        targetTranslation = "Memecahkan / rusak",
        correctAnswer = "Memecahkan / rusak",
        audioToSpeak = "破",
        pictureOptions = listOf(
            PictureOption("u87_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u87_s7_p2_q2_pc1_opt2", "Memecahkan / rusak", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u87_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s7_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u87_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s7_p2_m2_1", "破", "pò", "Memecahkan / rusak"),
            MatchPairItem("u87_s7_p2_m2_2", "加上", "jiāshàng", "Ditambah lagi")
        )
    ),

    Exercise(
        id = "u87_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ditambah lagi",
        sentenceWithBlank = "加上 (________)",
        targetHanzi = "加上",
        targetPinyin = "jiāshàng",
        correctAnswer = "jiashang",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "加上"
    ),

    Exercise(
        id = "u87_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 今天 破 了 世界 纪录！",
        targetPinyin = "Tā jīntiān pò le shìjiè jìlù!",
        targetTranslation = "Dia hari ini memecahkan rekor dunia!",
        correctAnswer = "Dia hari ini memecahkan rekor dunia!",
        audioToSpeak = "他今天破了世界纪录！",
        options = listOf(
            "Dia hari ini memecahkan rekor dunia!",
            "Tim kami menang!",
            "Dia mengalahkan lawan.",
            "Dia memenangkan pertandingan kali ini."
        )
    ),

    Exercise(
        id = "u87_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 热， 加上 运动， 很 累。",
        targetPinyin = "Tiānqì rè, jiāshàng yùndòng, hěn lèi.",
        targetTranslation = "Cuaca panas, ditambah olahraga, jadi sangat lelah.",
        correctAnswer = "Cuaca panas, ditambah olahraga, jadi sangat lelah.",
        illustrationRes = 0,
        audioToSpeak = "天气热，加上运动，很累。",
        options = listOf(
            "Cuaca panas, ditambah olahraga, jadi sangat lelah.",
            "Sepatu olahraga saya rusak.",
            "Lima ditambah tiga sama dengan delapan.",
            "Dia hari ini memecahkan rekor dunia!"
        )
    ),

    Exercise(
        id = "u87_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia hari ini memecahkan rekor dunia!",
        targetHanzi = "他 今天 破 了 世界 纪录！",
        targetPinyin = "Tā jīntiān pò le shìjiè jìlù!",
        wordChips = listOf("纪录！:jìlù!", "他:Tā", "破:pò", "世界:shìjiè", "了:le", "今天:jīntiān"),
        correctAnswer = "他,今天,破,了,世界,纪录！",
        illustrationRes = 0,
        audioToSpeak = "他今天破了世界纪录！"
    ),

    Exercise(
        id = "u87_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca panas, ditambah olahraga, jadi sangat lelah.",
        targetHanzi = "天气 热， 加上 运动， 很 累。",
        targetPinyin = "Tiānqì rè, jiāshàng yùndòng, hěn lèi.",
        wordChips = listOf("运动，:yùndòng,", "加上:jiāshàng", "累。:lèi.", "热，:rè,", "天气:Tiānqì", "很:hěn"),
        correctAnswer = "天气,热，,加上,运动，,很,累。",
        audioToSpeak = "天气热，加上运动，很累。"
    )
)
