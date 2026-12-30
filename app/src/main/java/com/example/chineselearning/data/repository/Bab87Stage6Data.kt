package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage6Part1Exercises = listOf(
    Exercise(
        id = "u87_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别失望，下次再来。",
        targetPinyin = "Bié shīwàng, xiàcì zài lái.",
        targetTranslation = "Jangan kecewa, lain kali coba lagi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("失望，:shīwàng,", "再:zài", "别:Bié", "来。:lái.", "下次:xiàcì"),
        correctAnswer = "别,失望，,下次,再,来。",
        audioToSpeak = "别失望，下次再来。"
    ),
    Exercise(
        id = "u87_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "对手非常强。",
        targetPinyin = "Duìshǒu fēicháng qiáng.",
        targetTranslation = "Lawannya sangat tangguh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("强。:qiáng.", "对手:Duìshǒu", "非常:fēicháng"),
        correctAnswer = "对手,非常,强。",
        audioToSpeak = "对手非常强。"
    ),
    Exercise(
        id = "u87_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别失望，下次再来。",
        targetPinyin = "Bié shīwàng, xiàcì zài lái.",
        targetTranslation = "Jangan kecewa, lain kali coba lagi.",
        sentenceWithBlank = "____ 失望， 下次 再 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "来。:lái.", "失望，:shīwàng,", "再:zài"),
        correctAnswer = "别,来。",
        audioToSpeak = "别失望，下次再来。"
    ),
    Exercise(
        id = "u87_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "对手非常强。",
        targetPinyin = "Duìshǒu fēicháng qiáng.",
        targetTranslation = "Lawannya sangat tangguh.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("对手:Duìshǒu", "强。:qiáng.", "非常:fēicháng", "失望，:shīwàng,"),
        correctAnswer = "对手,强。",
        audioToSpeak = "对手非常强。"
    ),
    Exercise(
        id = "u87_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输",
        targetPinyin = "shū",
        targetTranslation = "Kalah",
        correctAnswer = "Kalah",
        audioToSpeak = "输",
        pictureOptions = listOf(
            PictureOption("u87_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u87_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s6_p1_opt1_1", "Kalah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u87_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u87_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失望",
        targetPinyin = "shīwàng",
        targetTranslation = "Kecewa",
        correctAnswer = "Kecewa",
        audioToSpeak = "失望",
        pictureOptions = listOf(
            PictureOption("u87_s6_p1_opt2_1", "Kecewa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u87_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u87_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强",
        targetPinyin = "qiáng",
        targetTranslation = "Kuat / tangguh",
        correctAnswer = "Kuat / tangguh",
        audioToSpeak = "强",
        pictureOptions = listOf(
            PictureOption("u87_s6_p1_q3_pc1_opt1", "Kuat / tangguh", "", R.drawable.art_sport_fitness, true),
            PictureOption("u87_s6_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u87_s6_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u87_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s6_p1_m3_1", "输", "shū", "Kalah"),
            MatchPairItem("u87_s6_p1_m3_2", "失望", "shīwàng", "Kecewa"),
            MatchPairItem("u87_s6_p1_m3_3", "强", "qiáng", "Kuat / tangguh")
        )
    ),

    Exercise(
        id = "u87_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kalah",
        sentenceWithBlank = "输 (________)",
        targetHanzi = "输",
        targetPinyin = "shū",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "输"
    ),

    Exercise(
        id = "u87_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kecewa",
        sentenceWithBlank = "失望 (________)",
        targetHanzi = "失望",
        targetPinyin = "shīwàng",
        correctAnswer = "shiwang",
        keyboardKeys = listOf("s", "h", "i", "w", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "失望"
    ),

    Exercise(
        id = "u87_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 失望， 下次 再 来。",
        targetPinyin = "Bié shīwàng, xiàcì zài lái.",
        targetTranslation = "Jangan kecewa, lain kali coba lagi.",
        correctAnswer = "Jangan kecewa, lain kali coba lagi.",
        audioToSpeak = "别失望，下次再来。",
        options = listOf(
            "Jangan kecewa, lain kali coba lagi.",
            "Dia memutuskan ikut bertanding besok.",
            "Kejuaraan besar internasional tahun ini sangat seru.",
            "Banyak penggemar bola datang menonton pertandingan ini."
        )
    ),

    Exercise(
        id = "u87_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "对手 非常 强。",
        targetPinyin = "Duìshǒu fēicháng qiáng.",
        targetTranslation = "Lawannya sangat tangguh.",
        correctAnswer = "Lawannya sangat tangguh.",
        illustrationRes = 0,
        audioToSpeak = "对手非常强。",
        options = listOf(
            "Lawannya sangat tangguh.",
            "Jangan kecewa, lain kali coba lagi.",
            "Meskipun kalah, kami tetap senang.",
            "Atlet ini kemampuannya sangat kuat."
        )
    ),

    Exercise(
        id = "u87_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan kecewa, lain kali coba lagi.",
        targetHanzi = "别 失望， 下次 再 来。",
        targetPinyin = "Bié shīwàng, xiàcì zài lái.",
        wordChips = listOf("失望，:shīwàng,", "再:zài", "别:Bié", "来。:lái.", "下次:xiàcì"),
        correctAnswer = "别,失望，,下次,再,来。",
        illustrationRes = 0,
        audioToSpeak = "别失望，下次再来。"
    ),

    Exercise(
        id = "u87_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lawannya sangat tangguh.",
        targetHanzi = "对手 非常 强。",
        targetPinyin = "Duìshǒu fēicháng qiáng.",
        wordChips = listOf("强。:qiáng.", "对手:Duìshǒu", "非常:fēicháng"),
        correctAnswer = "对手,非常,强。",
        audioToSpeak = "对手非常强。"
    )
)

val bab87Stage6Part2Exercises = listOf(
    Exercise(
        id = "u87_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失望",
        targetPinyin = "shīwàng",
        targetTranslation = "Kecewa",
        correctAnswer = "Kecewa",
        audioToSpeak = "失望",
        pictureOptions = listOf(
            PictureOption("u87_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u87_s6_p2_opt1_1", "Kecewa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u87_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u87_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u87_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强",
        targetPinyin = "qiáng",
        targetTranslation = "Kuat / tangguh",
        correctAnswer = "Kuat / tangguh",
        audioToSpeak = "强",
        pictureOptions = listOf(
            PictureOption("u87_s6_p2_opt2_1", "Kuat / tangguh", "", R.drawable.art_sport_fitness, true),
            PictureOption("u87_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u87_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u87_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输",
        targetPinyin = "shū",
        targetTranslation = "Kalah",
        correctAnswer = "Kalah",
        audioToSpeak = "输",
        pictureOptions = listOf(
            PictureOption("u87_s6_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u87_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u87_s6_p2_q3_pc1_opt1", "Kalah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u87_s6_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u87_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s6_p2_m3_1", "输", "shū", "Kalah"),
            MatchPairItem("u87_s6_p2_m3_2", "失望", "shīwàng", "Kecewa"),
            MatchPairItem("u87_s6_p2_m3_3", "强", "qiáng", "Kuat / tangguh")
        )
    ),

    Exercise(
        id = "u87_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kecewa",
        sentenceWithBlank = "失望 (________)",
        targetHanzi = "失望",
        targetPinyin = "shīwàng",
        correctAnswer = "shiwang",
        keyboardKeys = listOf("s", "h", "i", "w", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "失望"
    ),

    Exercise(
        id = "u87_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuat / tangguh",
        sentenceWithBlank = "强 (________)",
        targetHanzi = "强",
        targetPinyin = "qiáng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "强"
    ),

    Exercise(
        id = "u87_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 输 了， 我们 很 开心。",
        targetPinyin = "Suīrán shū le, wǒmen hěn kāixīn.",
        targetTranslation = "Meskipun kalah, kami tetap senang.",
        correctAnswer = "Meskipun kalah, kami tetap senang.",
        audioToSpeak = "虽然输了，我们很开心。",
        options = listOf(
            "Meskipun kalah, kami tetap senang.",
            "Kejuaraan besar internasional tahun ini sangat seru.",
            "Banyak penggemar bola datang menonton pertandingan ini.",
            "Tim kami menang!"
        )
    ),

    Exercise(
        id = "u87_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 运动员 实力 很 强。",
        targetPinyin = "Zhè ge yùndòngyuán shílì hěn qiáng.",
        targetTranslation = "Atlet ini kemampuannya sangat kuat.",
        correctAnswer = "Atlet ini kemampuannya sangat kuat.",
        illustrationRes = 0,
        audioToSpeak = "这个运动员实力很强。",
        options = listOf(
            "Atlet ini kemampuannya sangat kuat.",
            "Lawannya sangat tangguh.",
            "Meskipun kalah, kami tetap senang.",
            "Sepatu olahraga saya rusak."
        )
    ),

    Exercise(
        id = "u87_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun kalah, kami tetap senang.",
        targetHanzi = "虽然 输 了， 我们 很 开心。",
        targetPinyin = "Suīrán shū le, wǒmen hěn kāixīn.",
        wordChips = listOf("输:shū", "了，:le,", "开心。:kāixīn.", "虽然:Suīrán", "我们:wǒmen", "很:hěn"),
        correctAnswer = "虽然,输,了，,我们,很,开心。",
        illustrationRes = 0,
        audioToSpeak = "虽然输了，我们很开心。"
    ),

    Exercise(
        id = "u87_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Atlet ini kemampuannya sangat kuat.",
        targetHanzi = "这 个 运动员 实力 很 强。",
        targetPinyin = "Zhè ge yùndòngyuán shílì hěn qiáng.",
        wordChips = listOf("实力:shílì", "强。:qiáng.", "很:hěn", "运动员:yùndòngyuán", "这:Zhè", "个:ge"),
        correctAnswer = "这,个,运动员,实力,很,强。",
        audioToSpeak = "这个运动员实力很强。"
    )
)
