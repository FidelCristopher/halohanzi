package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab128Stage7Part1Exercises = listOf(
    Exercise(
        id = "u128_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们参加集体活动。",
        targetPinyin = "Wǒmen cānjiā jítǐ huódòng.",
        targetTranslation = "Kami mengikuti kegiatan bersama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("集体:jítǐ", "活动。:huódòng.", "我们:Wǒmen", "参加:cānjiā"),
        correctAnswer = "我们,参加,集体,活动。",
        audioToSpeak = "我们参加集体活动。"
    ),
    Exercise(
        id = "u128_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我舍不得离开家。",
        targetPinyin = "Wǒ shěbude líkāi jiā.",
        targetTranslation = "Saya berat hati meninggalkan rumah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("舍不得:shěbude", "我:Wǒ", "家。:jiā.", "离开:líkāi"),
        correctAnswer = "我,舍不得,离开,家。",
        audioToSpeak = "我舍不得离开家。"
    ),
    Exercise(
        id = "u128_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们参加集体活动。",
        targetPinyin = "Wǒmen cānjiā jítǐ huódòng.",
        targetTranslation = "Kami mengikuti kegiatan bersama.",
        sentenceWithBlank = "____ 参加 集体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "活动。:huódòng.", "集体:jítǐ", "参加:cānjiā"),
        correctAnswer = "我们,活动。",
        audioToSpeak = "我们参加集体活动。"
    ),
    Exercise(
        id = "u128_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我舍不得离开家。",
        targetPinyin = "Wǒ shěbude líkāi jiā.",
        targetTranslation = "Saya berat hati meninggalkan rumah.",
        sentenceWithBlank = "____ 舍不得 离开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "家。:jiā.", "舍不得:shěbude", "离开:líkāi"),
        correctAnswer = "我,家。",
        audioToSpeak = "我舍不得离开家。"
    ),
    Exercise(
        id = "u128_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集体",
        targetPinyin = "jítǐ",
        targetTranslation = "kolektif, bersama",
        correctAnswer = "kolektif, bersama",
        audioToSpeak = "集体",
        pictureOptions = listOf(
            PictureOption("u128_s7_p1_opt1_1", "kolektif, bersama", "", R.drawable.art_med_healthy, true),
            PictureOption("u128_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u128_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u128_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舍不得",
        targetPinyin = "shěbude",
        targetTranslation = "berat hati, sayang",
        correctAnswer = "berat hati, sayang",
        audioToSpeak = "舍不得",
        pictureOptions = listOf(
            PictureOption("u128_s7_p1_opt2_1", "berat hati, sayang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u128_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u128_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u128_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u128_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s7_p1_m3_1", "集体", "jítǐ", "kolektif, bersama"),
            MatchPairItem("u128_s7_p1_m3_2", "舍不得", "shěbude", "berat hati, sayang")
        )
    ),

    Exercise(
        id = "u128_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kolektif, bersama",
        sentenceWithBlank = "集体 (________)",
        targetHanzi = "集体",
        targetPinyin = "jítǐ",
        correctAnswer = "jiti",
        keyboardKeys = listOf("j", "i", "t", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "集体"
    ),

    Exercise(
        id = "u128_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat hati, sayang",
        sentenceWithBlank = "舍不得 (________)",
        targetHanzi = "舍不得",
        targetPinyin = "shěbude",
        correctAnswer = "shebude",
        keyboardKeys = listOf("s", "h", "e", "b", "u", "d", "a", "i", "o", "n", "g", "t"),
        audioToSpeak = "舍不得"
    ),

    Exercise(
        id = "u128_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 参加 集体 活动。",
        targetPinyin = "Wǒmen cānjiā jítǐ huódòng.",
        targetTranslation = "Kami mengikuti kegiatan bersama.",
        correctAnswer = "Kami mengikuti kegiatan bersama.",
        audioToSpeak = "我们参加集体活动。",
        options = listOf(
            "Kami mengikuti kegiatan bersama.",
            "Perut sakit luar biasa, cepat ke rumah sakit.",
            "Masakan ini terlalu hambar.",
            "Silakan istirahat secukupnya sebentar."
        )
    ),

    Exercise(
        id = "u128_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 舍不得 离开 家。",
        targetPinyin = "Wǒ shěbude líkāi jiā.",
        targetTranslation = "Saya berat hati meninggalkan rumah.",
        correctAnswer = "Saya berat hati meninggalkan rumah.",
        illustrationRes = 0,
        audioToSpeak = "我舍不得离开家。",
        options = listOf(
            "Saya berat hati meninggalkan rumah.",
            "Semua orang tidak seharusnya melanggar peraturan perusahaan.",
            "Kami mengikuti kegiatan bersama.",
            "Dia sungguh tidak tega membuang baju lama ini."
        )
    ),

    Exercise(
        id = "u128_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami mengikuti kegiatan bersama.",
        targetHanzi = "我们 参加 集体 活动。",
        targetPinyin = "Wǒmen cānjiā jítǐ huódòng.",
        wordChips = listOf("集体:jítǐ", "活动。:huódòng.", "我们:Wǒmen", "参加:cānjiā"),
        correctAnswer = "我们,参加,集体,活动。",
        illustrationRes = 0,
        audioToSpeak = "我们参加集体活动。"
    ),

    Exercise(
        id = "u128_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berat hati meninggalkan rumah.",
        targetHanzi = "我 舍不得 离开 家。",
        targetPinyin = "Wǒ shěbude líkāi jiā.",
        wordChips = listOf("舍不得:shěbude", "我:Wǒ", "家。:jiā.", "离开:líkāi"),
        correctAnswer = "我,舍不得,离开,家。",
        audioToSpeak = "我舍不得离开家。"
    )
)

val bab128Stage7Part2Exercises = listOf(
    Exercise(
        id = "u128_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舍不得",
        targetPinyin = "shěbude",
        targetTranslation = "berat hati, sayang",
        correctAnswer = "berat hati, sayang",
        audioToSpeak = "舍不得",
        pictureOptions = listOf(
            PictureOption("u128_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u128_s7_p2_opt1_1", "berat hati, sayang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u128_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u128_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u128_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集体",
        targetPinyin = "jítǐ",
        targetTranslation = "kolektif, bersama",
        correctAnswer = "kolektif, bersama",
        audioToSpeak = "集体",
        pictureOptions = listOf(
            PictureOption("u128_s7_p2_q2_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u128_s7_p2_q2_pc1_opt3", "kolektif, bersama", "", R.drawable.art_med_healthy, true),
            PictureOption("u128_s7_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u128_s7_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u128_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s7_p2_m2_1", "集体", "jítǐ", "kolektif, bersama"),
            MatchPairItem("u128_s7_p2_m2_2", "舍不得", "shěbude", "berat hati, sayang")
        )
    ),

    Exercise(
        id = "u128_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat hati, sayang",
        sentenceWithBlank = "舍不得 (________)",
        targetHanzi = "舍不得",
        targetPinyin = "shěbude",
        correctAnswer = "shebude",
        keyboardKeys = listOf("s", "h", "e", "b", "u", "d", "a", "i", "o", "n", "g", "t"),
        audioToSpeak = "舍不得"
    ),

    Exercise(
        id = "u128_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她实在 舍不得 扔掉 这件 旧 衣服。",
        targetPinyin = "Tāshízài shěbude rēngdiào zhèjiàn jiù yīfu.",
        targetTranslation = "Dia sungguh tidak tega membuang baju lama ini.",
        correctAnswer = "Dia sungguh tidak tega membuang baju lama ini.",
        audioToSpeak = "她实在舍不得扔掉这件旧衣服。",
        options = listOf(
            "Dia sungguh tidak tega membuang baju lama ini.",
            "Masakan ini terlalu hambar.",
            "Silakan istirahat secukupnya sebentar.",
            "Berlari bisa membantu tubuh membakar lemak."
        )
    ),

    Exercise(
        id = "u128_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "全班 同学 一起 拍了 集体 照。",
        targetPinyin = "Quánbān tóngxué yìqǐ pāile jítǐ zhào.",
        targetTranslation = "Seluruh teman sekelas berfoto bersama.",
        correctAnswer = "Seluruh teman sekelas berfoto bersama.",
        illustrationRes = 0,
        audioToSpeak = "全班同学一起拍了集体照。",
        options = listOf(
            "Seluruh teman sekelas berfoto bersama.",
            "Kami mengikuti kegiatan bersama.",
            "Saya berat hati meninggalkan rumah.",
            "Dia sungguh tidak tega membuang baju lama ini."
        )
    ),

    Exercise(
        id = "u128_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sungguh tidak tega membuang baju lama ini.",
        targetHanzi = "她实在 舍不得 扔掉 这件 旧 衣服。",
        targetPinyin = "Tāshízài shěbude rēngdiào zhèjiàn jiù yīfu.",
        wordChips = listOf("衣服。:yīfu.", "这件:zhèjiàn", "旧:jiù", "扔掉:rēngdiào", "她实在:Tāshízài", "舍不得:shěbude"),
        correctAnswer = "她实在,舍不得,扔掉,这件,旧,衣服。",
        illustrationRes = 0,
        audioToSpeak = "她实在舍不得扔掉这件旧衣服。"
    ),

    Exercise(
        id = "u128_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh teman sekelas berfoto bersama.",
        targetHanzi = "全班 同学 一起 拍了 集体 照。",
        targetPinyin = "Quánbān tóngxué yìqǐ pāile jítǐ zhào.",
        wordChips = listOf("照。:zhào.", "一起:yìqǐ", "集体:jítǐ", "拍了:pāile", "同学:tóngxué", "全班:Quánbān"),
        correctAnswer = "全班,同学,一起,拍了,集体,照。",
        audioToSpeak = "全班同学一起拍了集体照。"
    )
)
