package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage4Part1Exercises = listOf(
    Exercise(
        id = "u87_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸是个球迷。",
        targetPinyin = "Bàba shì ge qiúmí.",
        targetTranslation = "Ayah adalah seorang penggemar bola.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爸爸:Bàba", "球迷。:qiúmí.", "个:ge", "是:shì"),
        correctAnswer = "爸爸,是,个,球迷。",
        audioToSpeak = "爸爸是个球迷。"
    ),
    Exercise(
        id = "u87_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他决定明天参赛。",
        targetPinyin = "Tā juédìng míngtiān cānsài.",
        targetTranslation = "Dia memutuskan ikut bertanding besok.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "明天:míngtiān", "参赛。:cānsài.", "决定:juédìng"),
        correctAnswer = "他,决定,明天,参赛。",
        audioToSpeak = "他决定明天参赛。"
    ),
    Exercise(
        id = "u87_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸是个球迷。",
        targetPinyin = "Bàba shì ge qiúmí.",
        targetTranslation = "Ayah adalah seorang penggemar bola.",
        sentenceWithBlank = "____ 是 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "球迷。:qiúmí.", "个:ge", "是:shì"),
        correctAnswer = "爸爸,球迷。",
        audioToSpeak = "爸爸是个球迷。"
    ),
    Exercise(
        id = "u87_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他决定明天参赛。",
        targetPinyin = "Tā juédìng míngtiān cānsài.",
        targetTranslation = "Dia memutuskan ikut bertanding besok.",
        sentenceWithBlank = "____ 决定 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "参赛。:cānsài.", "明天:míngtiān", "决定:juédìng"),
        correctAnswer = "他,参赛。",
        audioToSpeak = "他决定明天参赛。"
    ),
    Exercise(
        id = "u87_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球迷",
        targetPinyin = "qiúmí",
        targetTranslation = "Penggemar bola",
        correctAnswer = "Penggemar bola",
        audioToSpeak = "球迷",
        pictureOptions = listOf(
            PictureOption("u87_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u87_s4_p1_opt1_1", "Penggemar bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u87_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大赛",
        targetPinyin = "dàsài",
        targetTranslation = "Kejuaraan besar",
        correctAnswer = "Kejuaraan besar",
        audioToSpeak = "大赛",
        pictureOptions = listOf(
            PictureOption("u87_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u87_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u87_s4_p1_opt2_1", "Kejuaraan besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u87_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u87_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参赛",
        targetPinyin = "cānsài",
        targetTranslation = "Ikut bertanding",
        correctAnswer = "Ikut bertanding",
        audioToSpeak = "参赛",
        pictureOptions = listOf(
            PictureOption("u87_s4_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s4_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u87_s4_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u87_s4_p1_q3_pc1_opt3", "Ikut bertanding", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u87_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s4_p1_m3_1", "球迷", "qiúmí", "Penggemar bola"),
            MatchPairItem("u87_s4_p1_m3_2", "大赛", "dàsài", "Kejuaraan besar"),
            MatchPairItem("u87_s4_p1_m3_3", "参赛", "cānsài", "Ikut bertanding")
        )
    ),

    Exercise(
        id = "u87_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penggemar bola",
        sentenceWithBlank = "球迷 (________)",
        targetHanzi = "球迷",
        targetPinyin = "qiúmí",
        correctAnswer = "qiumi",
        keyboardKeys = listOf("q", "i", "u", "m", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "球迷"
    ),

    Exercise(
        id = "u87_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kejuaraan besar",
        sentenceWithBlank = "大赛 (________)",
        targetHanzi = "大赛",
        targetPinyin = "dàsài",
        correctAnswer = "dasai",
        keyboardKeys = listOf("d", "a", "s", "i", "e", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "大赛"
    ),

    Exercise(
        id = "u87_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 是 个 球迷。",
        targetPinyin = "Bàba shì ge qiúmí.",
        targetTranslation = "Ayah adalah seorang penggemar bola.",
        correctAnswer = "Ayah adalah seorang penggemar bola.",
        audioToSpeak = "爸爸是个球迷。",
        options = listOf(
            "Ayah adalah seorang penggemar bola.",
            "Dia adalah anggota tim sepak bola.",
            "Tim bola ini sangat terkenal.",
            "Semua anggota tim sedang berlatih dengan serius."
        )
    ),

    Exercise(
        id = "u87_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 决定 明天 参赛。",
        targetPinyin = "Tā juédìng míngtiān cānsài.",
        targetTranslation = "Dia memutuskan ikut bertanding besok.",
        correctAnswer = "Dia memutuskan ikut bertanding besok.",
        illustrationRes = 0,
        audioToSpeak = "他决定明天参赛。",
        options = listOf(
            "Dia memutuskan ikut bertanding besok.",
            "Banyak penggemar bola datang menonton pertandingan ini.",
            "Tim kami menang!",
            "Dia mengalahkan lawan."
        )
    ),

    Exercise(
        id = "u87_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah adalah seorang penggemar bola.",
        targetHanzi = "爸爸 是 个 球迷。",
        targetPinyin = "Bàba shì ge qiúmí.",
        wordChips = listOf("爸爸:Bàba", "球迷。:qiúmí.", "个:ge", "是:shì"),
        correctAnswer = "爸爸,是,个,球迷。",
        illustrationRes = 0,
        audioToSpeak = "爸爸是个球迷。"
    ),

    Exercise(
        id = "u87_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memutuskan ikut bertanding besok.",
        targetHanzi = "他 决定 明天 参赛。",
        targetPinyin = "Tā juédìng míngtiān cānsài.",
        wordChips = listOf("他:Tā", "明天:míngtiān", "参赛。:cānsài.", "决定:juédìng"),
        correctAnswer = "他,决定,明天,参赛。",
        audioToSpeak = "他决定明天参赛。"
    )
)

val bab87Stage4Part2Exercises = listOf(
    Exercise(
        id = "u87_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大赛",
        targetPinyin = "dàsài",
        targetTranslation = "Kejuaraan besar",
        correctAnswer = "Kejuaraan besar",
        audioToSpeak = "大赛",
        pictureOptions = listOf(
            PictureOption("u87_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u87_s4_p2_opt1_1", "Kejuaraan besar", "", R.drawable.art_work_gentleman, true)
        )
    ),

    Exercise(
        id = "u87_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参赛",
        targetPinyin = "cānsài",
        targetTranslation = "Ikut bertanding",
        correctAnswer = "Ikut bertanding",
        audioToSpeak = "参赛",
        pictureOptions = listOf(
            PictureOption("u87_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u87_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u87_s4_p2_opt2_1", "Ikut bertanding", "", R.drawable.art_sport_soccer, true)
        )
    ),

    Exercise(
        id = "u87_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "球迷",
        targetPinyin = "qiúmí",
        targetTranslation = "Penggemar bola",
        correctAnswer = "Penggemar bola",
        audioToSpeak = "球迷",
        pictureOptions = listOf(
            PictureOption("u87_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u87_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u87_s4_p2_q3_pc1_opt4", "Penggemar bola", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u87_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s4_p2_m3_1", "球迷", "qiúmí", "Penggemar bola"),
            MatchPairItem("u87_s4_p2_m3_2", "大赛", "dàsài", "Kejuaraan besar"),
            MatchPairItem("u87_s4_p2_m3_3", "参赛", "cānsài", "Ikut bertanding")
        )
    ),

    Exercise(
        id = "u87_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kejuaraan besar",
        sentenceWithBlank = "大赛 (________)",
        targetHanzi = "大赛",
        targetPinyin = "dàsài",
        correctAnswer = "dasai",
        keyboardKeys = listOf("d", "a", "s", "i", "e", "o", "u", "n", "g", "h", "t", "l"),
        audioToSpeak = "大赛"
    ),

    Exercise(
        id = "u87_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ikut bertanding",
        sentenceWithBlank = "参赛 (________)",
        targetHanzi = "参赛",
        targetPinyin = "cānsài",
        correctAnswer = "cansai",
        keyboardKeys = listOf("c", "a", "n", "s", "i", "e", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "参赛"
    ),

    Exercise(
        id = "u87_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 的 国际 大赛 很 精彩。",
        targetPinyin = "Jīnnián de guójì dàsài hěn jīngcǎi.",
        targetTranslation = "Kejuaraan besar internasional tahun ini sangat seru.",
        correctAnswer = "Kejuaraan besar internasional tahun ini sangat seru.",
        audioToSpeak = "今年的国际大赛很精彩。",
        options = listOf(
            "Kejuaraan besar internasional tahun ini sangat seru.",
            "Tim bola ini sangat terkenal.",
            "Semua anggota tim sedang berlatih dengan serius.",
            "Ayah adalah seorang penggemar bola."
        )
    ),

    Exercise(
        id = "u87_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 球迷 来 看 这场 比赛。",
        targetPinyin = "Hěnduō qiúmí lái kàn zhèchǎng bǐsài.",
        targetTranslation = "Banyak penggemar bola datang menonton pertandingan ini.",
        correctAnswer = "Banyak penggemar bola datang menonton pertandingan ini.",
        illustrationRes = 0,
        audioToSpeak = "很多球迷来看这场比赛。",
        options = listOf(
            "Banyak penggemar bola datang menonton pertandingan ini.",
            "Tim kami menang!",
            "Dia mengalahkan lawan.",
            "Dia memenangkan pertandingan kali ini."
        )
    ),

    Exercise(
        id = "u87_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kejuaraan besar internasional tahun ini sangat seru.",
        targetHanzi = "今年 的 国际 大赛 很 精彩。",
        targetPinyin = "Jīnnián de guójì dàsài hěn jīngcǎi.",
        wordChips = listOf("很:hěn", "大赛:dàsài", "精彩。:jīngcǎi.", "国际:guójì", "的:de", "今年:Jīnnián"),
        correctAnswer = "今年,的,国际,大赛,很,精彩。",
        illustrationRes = 0,
        audioToSpeak = "今年的国际大赛很精彩。"
    ),

    Exercise(
        id = "u87_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak penggemar bola datang menonton pertandingan ini.",
        targetHanzi = "很多 球迷 来 看 这场 比赛。",
        targetPinyin = "Hěnduō qiúmí lái kàn zhèchǎng bǐsài.",
        wordChips = listOf("来:lái", "球迷:qiúmí", "比赛。:bǐsài.", "很多:Hěnduō", "看:kàn", "这场:zhèchǎng"),
        correctAnswer = "很多,球迷,来,看,这场,比赛。",
        audioToSpeak = "很多球迷来看这场比赛。"
    )
)
