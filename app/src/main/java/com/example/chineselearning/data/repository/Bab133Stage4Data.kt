package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage4Part1Exercises = listOf(
    Exercise(
        id = "u133_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的伤已经好了。",
        targetPinyin = "Tāde shāng yǐjīng hǎole.",
        targetTranslation = "Lukanya sudah sembuh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("伤:shāng", "已经:yǐjīng", "好了。:hǎole.", "他的:Tāde"),
        correctAnswer = "他的,伤,已经,好了。",
        audioToSpeak = "他的伤已经好了。"
    ),
    Exercise(
        id = "u133_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别伤害小动物。",
        targetPinyin = "Bié shānghài xiǎo dòngwù.",
        targetTranslation = "Jangan menyakiti hewan kecil.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别:Bié", "伤害:shānghài", "动物。:dòngwù.", "小:xiǎo"),
        correctAnswer = "别,伤害,小,动物。",
        audioToSpeak = "别伤害小动物。"
    ),
    Exercise(
        id = "u133_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的伤已经好了。",
        targetPinyin = "Tāde shāng yǐjīng hǎole.",
        targetTranslation = "Lukanya sudah sembuh.",
        sentenceWithBlank = "____ 伤 已经 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他的:Tāde", "好了。:hǎole.", "伤:shāng", "已经:yǐjīng"),
        correctAnswer = "他的,好了。",
        audioToSpeak = "他的伤已经好了。"
    ),
    Exercise(
        id = "u133_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别伤害小动物。",
        targetPinyin = "Bié shānghài xiǎo dòngwù.",
        targetTranslation = "Jangan menyakiti hewan kecil.",
        sentenceWithBlank = "____ 伤害 小 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "动物。:dòngwù.", "伤害:shānghài", "小:xiǎo"),
        correctAnswer = "别,动物。",
        audioToSpeak = "别伤害小动物。"
    ),
    Exercise(
        id = "u133_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤",
        targetPinyin = "shāng",
        targetTranslation = "luka, cedera",
        correctAnswer = "luka, cedera",
        audioToSpeak = "伤",
        pictureOptions = listOf(
            PictureOption("u133_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u133_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s4_p1_opt1_1", "luka, cedera", "", R.drawable.art_med_headache, true),
            PictureOption("u133_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u133_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤害",
        targetPinyin = "shānghài",
        targetTranslation = "menyakiti, melukai",
        correctAnswer = "menyakiti, melukai",
        audioToSpeak = "伤害",
        pictureOptions = listOf(
            PictureOption("u133_s4_p1_opt2_1", "menyakiti, melukai", "", R.drawable.art_med_headache, true),
            PictureOption("u133_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u133_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危害",
        targetPinyin = "wēihài",
        targetTranslation = "membahayakan",
        correctAnswer = "membahayakan",
        audioToSpeak = "危害",
        pictureOptions = listOf(
            PictureOption("u133_s4_p1_q3_pc1_opt1", "membahayakan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u133_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s4_p1_m3_1", "伤", "shāng", "luka, cedera"),
            MatchPairItem("u133_s4_p1_m3_2", "伤害", "shānghài", "menyakiti, melukai"),
            MatchPairItem("u133_s4_p1_m3_3", "危害", "wēihài", "membahayakan")
        )
    ),

    Exercise(
        id = "u133_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luka, cedera",
        sentenceWithBlank = "伤 (________)",
        targetHanzi = "伤",
        targetPinyin = "shāng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "伤"
    ),

    Exercise(
        id = "u133_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyakiti, melukai",
        sentenceWithBlank = "伤害 (________)",
        targetHanzi = "伤害",
        targetPinyin = "shānghài",
        correctAnswer = "shanghai",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "i", "e", "o", "u", "t", "l", "m"),
        audioToSpeak = "伤害"
    ),

    Exercise(
        id = "u133_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他的 伤 已经 好了。",
        targetPinyin = "Tāde shāng yǐjīng hǎole.",
        targetTranslation = "Lukanya sudah sembuh.",
        correctAnswer = "Lukanya sudah sembuh.",
        audioToSpeak = "他的伤已经好了。",
        options = listOf(
            "Lukanya sudah sembuh.",
            "Dia tergesa-gesa berlari keluar pintu.",
            "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
            "Mendengar teriakan minta tolong, semua bergegas membantu."
        )
    ),

    Exercise(
        id = "u133_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 伤害 小 动物。",
        targetPinyin = "Bié shānghài xiǎo dòngwù.",
        targetTranslation = "Jangan menyakiti hewan kecil.",
        correctAnswer = "Jangan menyakiti hewan kecil.",
        illustrationRes = 0,
        audioToSpeak = "别伤害小动物。",
        options = listOf(
            "Jangan menyakiti hewan kecil.",
            "Kalimat itu tanpa sengaja melukai harga dirinya.",
            "Merokok berbahaya bagi tubuh.",
            "Keluar rumah harus melindungi diri dari matahari."
        )
    ),

    Exercise(
        id = "u133_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lukanya sudah sembuh.",
        targetHanzi = "他的 伤 已经 好了。",
        targetPinyin = "Tāde shāng yǐjīng hǎole.",
        wordChips = listOf("伤:shāng", "已经:yǐjīng", "好了。:hǎole.", "他的:Tāde"),
        correctAnswer = "他的,伤,已经,好了。",
        illustrationRes = 0,
        audioToSpeak = "他的伤已经好了。"
    ),

    Exercise(
        id = "u133_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan menyakiti hewan kecil.",
        targetHanzi = "别 伤害 小 动物。",
        targetPinyin = "Bié shānghài xiǎo dòngwù.",
        wordChips = listOf("别:Bié", "伤害:shānghài", "动物。:dòngwù.", "小:xiǎo"),
        correctAnswer = "别,伤害,小,动物。",
        audioToSpeak = "别伤害小动物。"
    )
)

val bab133Stage4Part2Exercises = listOf(
    Exercise(
        id = "u133_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤害",
        targetPinyin = "shānghài",
        targetTranslation = "menyakiti, melukai",
        correctAnswer = "menyakiti, melukai",
        audioToSpeak = "伤害",
        pictureOptions = listOf(
            PictureOption("u133_s4_p2_opt1_1", "menyakiti, melukai", "", R.drawable.art_med_headache, true),
            PictureOption("u133_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u133_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u133_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u133_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危害",
        targetPinyin = "wēihài",
        targetTranslation = "membahayakan",
        correctAnswer = "membahayakan",
        audioToSpeak = "危害",
        pictureOptions = listOf(
            PictureOption("u133_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s4_p2_opt2_1", "membahayakan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u133_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤",
        targetPinyin = "shāng",
        targetTranslation = "luka, cedera",
        correctAnswer = "luka, cedera",
        audioToSpeak = "伤",
        pictureOptions = listOf(
            PictureOption("u133_s4_p2_q3_pc1_opt2", "luka, cedera", "", R.drawable.art_med_headache, true),
            PictureOption("u133_s4_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u133_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u133_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u133_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s4_p2_m3_1", "伤", "shāng", "luka, cedera"),
            MatchPairItem("u133_s4_p2_m3_2", "伤害", "shānghài", "menyakiti, melukai"),
            MatchPairItem("u133_s4_p2_m3_3", "危害", "wēihài", "membahayakan")
        )
    ),

    Exercise(
        id = "u133_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyakiti, melukai",
        sentenceWithBlank = "伤害 (________)",
        targetHanzi = "伤害",
        targetPinyin = "shānghài",
        correctAnswer = "shanghai",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "i", "e", "o", "u", "t", "l", "m"),
        audioToSpeak = "伤害"
    ),

    Exercise(
        id = "u133_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membahayakan",
        sentenceWithBlank = "危害 (________)",
        targetHanzi = "危害",
        targetPinyin = "wēihài",
        correctAnswer = "weihai",
        keyboardKeys = listOf("w", "e", "i", "h", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "危害"
    ),

    Exercise(
        id = "u133_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "空气 污染 会 危害 人们的 健康。",
        targetPinyin = "Kōngqì wūrǎn huì wēihài rénmende jiànkāng.",
        targetTranslation = "Polusi udara akan membahayakan kesehatan masyarakat.",
        correctAnswer = "Polusi udara akan membahayakan kesehatan masyarakat.",
        audioToSpeak = "空气污染会危害人们的健康。",
        options = listOf(
            "Polusi udara akan membahayakan kesehatan masyarakat.",
            "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
            "Mendengar teriakan minta tolong, semua bergegas membantu.",
            "Lukanya sudah sembuh."
        )
    ),

    Exercise(
        id = "u133_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那句话 无意中 伤害 了 她的 自尊心。",
        targetPinyin = "Nàjùhuà wúyìzhōng shānghài le tāde zìzūnxīn.",
        targetTranslation = "Kalimat itu tanpa sengaja melukai harga dirinya.",
        correctAnswer = "Kalimat itu tanpa sengaja melukai harga dirinya.",
        illustrationRes = 0,
        audioToSpeak = "那句话无意中伤害了她的自尊心。",
        options = listOf(
            "Kalimat itu tanpa sengaja melukai harga dirinya.",
            "Merokok berbahaya bagi tubuh.",
            "Keluar rumah harus melindungi diri dari matahari.",
            "Kita harus mengambil langkah mencegah terjadinya kebakaran."
        )
    ),

    Exercise(
        id = "u133_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Polusi udara akan membahayakan kesehatan masyarakat.",
        targetHanzi = "空气 污染 会 危害 人们的 健康。",
        targetPinyin = "Kōngqì wūrǎn huì wēihài rénmende jiànkāng.",
        wordChips = listOf("会:huì", "危害:wēihài", "污染:wūrǎn", "人们的:rénmende", "健康。:jiànkāng.", "空气:Kōngqì"),
        correctAnswer = "空气,污染,会,危害,人们的,健康。",
        illustrationRes = 0,
        audioToSpeak = "空气污染会危害人们的健康。"
    ),

    Exercise(
        id = "u133_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalimat itu tanpa sengaja melukai harga dirinya.",
        targetHanzi = "那句话 无意中 伤害 了 她的 自尊心。",
        targetPinyin = "Nàjùhuà wúyìzhōng shānghài le tāde zìzūnxīn.",
        wordChips = listOf("伤害:shānghài", "了:le", "她的:tāde", "自尊心。:zìzūnxīn.", "那句话:Nàjùhuà", "无意中:wúyìzhōng"),
        correctAnswer = "那句话,无意中,伤害,了,她的,自尊心。",
        audioToSpeak = "那句话无意中伤害了她的自尊心。"
    )
)
