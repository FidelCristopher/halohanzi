package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage6Part1Exercises = listOf(
    Exercise(
        id = "u78_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥正在读本科。",
        targetPinyin = "Gēge zhèngzài dú běnkē.",
        targetTranslation = "Kakak laki-laki sedang kuliah S1.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "读:dú", "本科。:běnkē.", "哥哥:Gēge"),
        correctAnswer = "哥哥,正在,读,本科。",
        audioToSpeak = "哥哥正在读本科。"
    ),
    Exercise(
        id = "u78_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那位男士是谁？",
        targetPinyin = "Nàwèi nánshì shì shéi?",
        targetTranslation = "Siapa pria itu?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("谁？:shéi?", "是:shì", "男士:nánshì", "那位:Nàwèi"),
        correctAnswer = "那位,男士,是,谁？",
        audioToSpeak = "那位男士是谁？"
    ),
    Exercise(
        id = "u78_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥正在读本科。",
        targetPinyin = "Gēge zhèngzài dú běnkē.",
        targetTranslation = "Kakak laki-laki sedang kuliah S1.",
        sentenceWithBlank = "____ 正在 读 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "本科。:běnkē.", "正在:zhèngzài", "读:dú"),
        correctAnswer = "哥哥,本科。",
        audioToSpeak = "哥哥正在读本科。"
    ),
    Exercise(
        id = "u78_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那位男士是谁？",
        targetPinyin = "Nàwèi nánshì shì shéi?",
        targetTranslation = "Siapa pria itu?",
        sentenceWithBlank = "____ 男士 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那位:Nàwèi", "谁？:shéi?", "是:shì", "男士:nánshì"),
        correctAnswer = "那位,谁？",
        audioToSpeak = "那位男士是谁？"
    ),
    Exercise(
        id = "u78_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本科",
        targetPinyin = "běnkē",
        targetTranslation = "Program sarjana S1",
        correctAnswer = "Program sarjana S1",
        audioToSpeak = "本科",
        pictureOptions = listOf(
            PictureOption("u78_s6_p1_opt1_1", "Program sarjana S1", "", R.drawable.art_edu_school, true),
            PictureOption("u78_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u78_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u78_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u78_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男士",
        targetPinyin = "nánshì",
        targetTranslation = "Pria / tuan",
        correctAnswer = "Pria / tuan",
        audioToSpeak = "男士",
        pictureOptions = listOf(
            PictureOption("u78_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u78_s6_p1_opt2_1", "Pria / tuan", "", R.drawable.art_child_boy, true),
            PictureOption("u78_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u78_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难道",
        targetPinyin = "nándào",
        targetTranslation = "Mungkinkah / masakan",
        correctAnswer = "Mungkinkah / masakan",
        audioToSpeak = "难道",
        pictureOptions = listOf(
            PictureOption("u78_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s6_p1_q3_pc1_opt4", "Mungkinkah / masakan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u78_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u78_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s6_p1_m3_1", "本科", "běnkē", "Program sarjana S1"),
            MatchPairItem("u78_s6_p1_m3_2", "男士", "nánshì", "Pria / tuan"),
            MatchPairItem("u78_s6_p1_m3_3", "难道", "nándào", "Mungkinkah / masakan")
        )
    ),

    Exercise(
        id = "u78_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Program sarjana S1",
        sentenceWithBlank = "本科 (________)",
        targetHanzi = "本科",
        targetPinyin = "běnkē",
        correctAnswer = "benke",
        keyboardKeys = listOf("b", "e", "n", "k", "a", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "本科"
    ),

    Exercise(
        id = "u78_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pria / tuan",
        sentenceWithBlank = "男士 (________)",
        targetHanzi = "男士",
        targetPinyin = "nánshì",
        correctAnswer = "nanshi",
        keyboardKeys = listOf("n", "a", "s", "h", "i", "e", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "男士"
    ),

    Exercise(
        id = "u78_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 正在 读 本科。",
        targetPinyin = "Gēge zhèngzài dú běnkē.",
        targetTranslation = "Kakak laki-laki sedang kuliah S1.",
        correctAnswer = "Kakak laki-laki sedang kuliah S1.",
        audioToSpeak = "哥哥正在读本科。",
        options = listOf(
            "Kakak laki-laki sedang kuliah S1.",
            "Guru menunjukkan kesalahan saya.",
            "Tamu sangat tidak puas dengan hasil ini.",
            "Kamu berbuat salah, seharusnya segera meminta maaf."
        )
    ),

    Exercise(
        id = "u78_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那位 男士 是 谁？",
        targetPinyin = "Nàwèi nánshì shì shéi?",
        targetTranslation = "Siapa pria itu?",
        correctAnswer = "Siapa pria itu?",
        illustrationRes = 0,
        audioToSpeak = "那位男士是谁？",
        options = listOf(
            "Siapa pria itu?",
            "Kakak laki-laki sedang kuliah S1.",
            "Masakan kamu tidak kenal dia?",
            "Pria ini baru saja lulus kuliah S1."
        )
    ),

    Exercise(
        id = "u78_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki sedang kuliah S1.",
        targetHanzi = "哥哥 正在 读 本科。",
        targetPinyin = "Gēge zhèngzài dú běnkē.",
        wordChips = listOf("正在:zhèngzài", "读:dú", "本科。:běnkē.", "哥哥:Gēge"),
        correctAnswer = "哥哥,正在,读,本科。",
        illustrationRes = 0,
        audioToSpeak = "哥哥正在读本科。"
    ),

    Exercise(
        id = "u78_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siapa pria itu?",
        targetHanzi = "那位 男士 是 谁？",
        targetPinyin = "Nàwèi nánshì shì shéi?",
        wordChips = listOf("谁？:shéi?", "是:shì", "男士:nánshì", "那位:Nàwèi"),
        correctAnswer = "那位,男士,是,谁？",
        audioToSpeak = "那位男士是谁？"
    )
)

val bab78Stage6Part2Exercises = listOf(
    Exercise(
        id = "u78_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男士",
        targetPinyin = "nánshì",
        targetTranslation = "Pria / tuan",
        correctAnswer = "Pria / tuan",
        audioToSpeak = "男士",
        pictureOptions = listOf(
            PictureOption("u78_s6_p2_opt1_1", "Pria / tuan", "", R.drawable.art_child_boy, true),
            PictureOption("u78_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u78_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u78_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难道",
        targetPinyin = "nándào",
        targetTranslation = "Mungkinkah / masakan",
        correctAnswer = "Mungkinkah / masakan",
        audioToSpeak = "难道",
        pictureOptions = listOf(
            PictureOption("u78_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u78_s6_p2_opt2_1", "Mungkinkah / masakan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u78_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u78_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本科",
        targetPinyin = "běnkē",
        targetTranslation = "Program sarjana S1",
        correctAnswer = "Program sarjana S1",
        audioToSpeak = "本科",
        pictureOptions = listOf(
            PictureOption("u78_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u78_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u78_s6_p2_q3_pc1_opt1", "Program sarjana S1", "", R.drawable.art_edu_school, true),
            PictureOption("u78_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u78_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s6_p2_m3_1", "本科", "běnkē", "Program sarjana S1"),
            MatchPairItem("u78_s6_p2_m3_2", "男士", "nánshì", "Pria / tuan"),
            MatchPairItem("u78_s6_p2_m3_3", "难道", "nándào", "Mungkinkah / masakan")
        )
    ),

    Exercise(
        id = "u78_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pria / tuan",
        sentenceWithBlank = "男士 (________)",
        targetHanzi = "男士",
        targetPinyin = "nánshì",
        correctAnswer = "nanshi",
        keyboardKeys = listOf("n", "a", "s", "h", "i", "e", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "男士"
    ),

    Exercise(
        id = "u78_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mungkinkah / masakan",
        sentenceWithBlank = "难道 (________)",
        targetHanzi = "难道",
        targetPinyin = "nándào",
        correctAnswer = "nandao",
        keyboardKeys = listOf("n", "a", "d", "o", "e", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "难道"
    ),

    Exercise(
        id = "u78_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 难道 不 认识 他 吗？",
        targetPinyin = "Nǐ nándào bù rènshi tā ma?",
        targetTranslation = "Masakan kamu tidak kenal dia?",
        correctAnswer = "Masakan kamu tidak kenal dia?",
        audioToSpeak = "你难道不认识他吗？",
        options = listOf(
            "Masakan kamu tidak kenal dia?",
            "Tamu sangat tidak puas dengan hasil ini.",
            "Kamu berbuat salah, seharusnya segera meminta maaf.",
            "Kami sudah tiba di tujuan."
        )
    ),

    Exercise(
        id = "u78_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这位 男士 刚 大学 本科 毕业。",
        targetPinyin = "Zhèwèi nánshì gāng dàxué běnkē bìyè.",
        targetTranslation = "Pria ini baru saja lulus kuliah S1.",
        correctAnswer = "Pria ini baru saja lulus kuliah S1.",
        illustrationRes = 0,
        audioToSpeak = "这位男士刚大学本科毕业。",
        options = listOf(
            "Pria ini baru saja lulus kuliah S1.",
            "Siapa pria itu?",
            "Masakan kamu tidak kenal dia?",
            "Tolong beri saya selembar tisu."
        )
    ),

    Exercise(
        id = "u78_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masakan kamu tidak kenal dia?",
        targetHanzi = "你 难道 不 认识 他 吗？",
        targetPinyin = "Nǐ nándào bù rènshi tā ma?",
        wordChips = listOf("吗？:ma?", "难道:nándào", "认识:rènshi", "不:bù", "他:tā", "你:Nǐ"),
        correctAnswer = "你,难道,不,认识,他,吗？",
        illustrationRes = 0,
        audioToSpeak = "你难道不认识他吗？"
    ),

    Exercise(
        id = "u78_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pria ini baru saja lulus kuliah S1.",
        targetHanzi = "这位 男士 刚 大学 本科 毕业。",
        targetPinyin = "Zhèwèi nánshì gāng dàxué běnkē bìyè.",
        wordChips = listOf("这位:Zhèwèi", "毕业。:bìyè.", "本科:běnkē", "刚:gāng", "大学:dàxué", "男士:nánshì"),
        correctAnswer = "这位,男士,刚,大学,本科,毕业。",
        audioToSpeak = "这位男士刚大学本科毕业。"
    )
)
