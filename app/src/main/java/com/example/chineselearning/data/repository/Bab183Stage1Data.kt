package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage1Part1Exercises = listOf(
    Exercise(
        id = "u183_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请大家保持安静。",
        targetPinyin = "Qǐng dàjiā bǎochí ānjìng.",
        targetTranslation = "Mohon semuanya menjaga ketenangan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "安静。:ānjìng.", "大家:dàjiā", "保持:bǎochí"),
        correctAnswer = "请,大家,保持,安静。",
        audioToSpeak = "请大家保持安静。"
    ),
    Exercise(
        id = "u183_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大雨持续了三天。",
        targetPinyin = "Dàyǔ chíxù le sāntiān.",
        targetTranslation = "Hujan deras berlangsung selama tiga hari.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "持续:chíxù", "三天。:sāntiān.", "大雨:Dàyǔ"),
        correctAnswer = "大雨,持续,了,三天。",
        audioToSpeak = "大雨持续了三天。"
    ),
    Exercise(
        id = "u183_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请大家保持安静。",
        targetPinyin = "Qǐng dàjiā bǎochí ānjìng.",
        targetTranslation = "Mohon semuanya menjaga ketenangan.",
        sentenceWithBlank = "____ 大家 保持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "安静。:ānjìng.", "大家:dàjiā", "保持:bǎochí"),
        correctAnswer = "请,安静。",
        audioToSpeak = "请大家保持安静。"
    ),
    Exercise(
        id = "u183_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大雨持续了三天。",
        targetPinyin = "Dàyǔ chíxù le sāntiān.",
        targetTranslation = "Hujan deras berlangsung selama tiga hari.",
        sentenceWithBlank = "____ 持续 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大雨:Dàyǔ", "三天。:sāntiān.", "了:le", "持续:chíxù"),
        correctAnswer = "大雨,三天。",
        audioToSpeak = "大雨持续了三天。"
    ),
    Exercise(
        id = "u183_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保持",
        targetPinyin = "bǎochí",
        targetTranslation = "menjaga, mempertahankan",
        correctAnswer = "menjaga, mempertahankan",
        audioToSpeak = "保持",
        pictureOptions = listOf(
            PictureOption("u183_s1_p1_opt1_1", "menjaga, mempertahankan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u183_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u183_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维持",
        targetPinyin = "wéichí",
        targetTranslation = "mempertahankan, memelihara",
        correctAnswer = "mempertahankan, memelihara",
        audioToSpeak = "维持",
        pictureOptions = listOf(
            PictureOption("u183_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u183_s1_p1_opt2_1", "mempertahankan, memelihara", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u183_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持续",
        targetPinyin = "chíxù",
        targetTranslation = "berlanjut, berlangsung terus",
        correctAnswer = "berlanjut, berlangsung terus",
        audioToSpeak = "持续",
        pictureOptions = listOf(
            PictureOption("u183_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u183_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u183_s1_p1_q3_pc1_opt3", "berlanjut, berlangsung terus", "", R.drawable.art_tour_passport, true),
            PictureOption("u183_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u183_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s1_p1_m3_1", "保持", "bǎochí", "menjaga, mempertahankan"),
            MatchPairItem("u183_s1_p1_m3_2", "维持", "wéichí", "mempertahankan, memelihara"),
            MatchPairItem("u183_s1_p1_m3_3", "持续", "chíxù", "berlanjut, berlangsung terus")
        )
    ),

    Exercise(
        id = "u183_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga, mempertahankan",
        sentenceWithBlank = "保持 (________)",
        targetHanzi = "保持",
        targetPinyin = "bǎochí",
        correctAnswer = "baochi",
        keyboardKeys = listOf("b", "a", "o", "c", "h", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "保持"
    ),

    Exercise(
        id = "u183_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertahankan, memelihara",
        sentenceWithBlank = "维持 (________)",
        targetHanzi = "维持",
        targetPinyin = "wéichí",
        correctAnswer = "weichi",
        keyboardKeys = listOf("w", "e", "i", "c", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "维持"
    ),

    Exercise(
        id = "u183_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 保持 安静。",
        targetPinyin = "Qǐng dàjiā bǎochí ānjìng.",
        targetTranslation = "Mohon semuanya menjaga ketenangan.",
        correctAnswer = "Mohon semuanya menjaga ketenangan.",
        audioToSpeak = "请大家保持安静。",
        options = listOf(
            "Mohon semuanya menjaga ketenangan.",
            "Saya sedang menangani pekerjaan.",
            "Ia sangat mudah diajak bergaul.",
            "Kita harus menghadapi kesulitan dengan tenang."
        )
    ),

    Exercise(
        id = "u183_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大雨 持续 了 三天。",
        targetPinyin = "Dàyǔ chíxù le sāntiān.",
        targetTranslation = "Hujan deras berlangsung selama tiga hari.",
        correctAnswer = "Hujan deras berlangsung selama tiga hari.",
        illustrationRes = 0,
        audioToSpeak = "大雨持续了三天。",
        options = listOf(
            "Hujan deras berlangsung selama tiga hari.",
            "Kita harus menghadapi kesulitan dengan tenang.",
            "Urusan ini sudah selesai ditangani.",
            "Kita bertindak sekarang juga."
        )
    ),

    Exercise(
        id = "u183_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon semuanya menjaga ketenangan.",
        targetHanzi = "请 大家 保持 安静。",
        targetPinyin = "Qǐng dàjiā bǎochí ānjìng.",
        wordChips = listOf("请:Qǐng", "安静。:ānjìng.", "大家:dàjiā", "保持:bǎochí"),
        correctAnswer = "请,大家,保持,安静。",
        illustrationRes = 0,
        audioToSpeak = "请大家保持安静。"
    ),

    Exercise(
        id = "u183_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan deras berlangsung selama tiga hari.",
        targetHanzi = "大雨 持续 了 三天。",
        targetPinyin = "Dàyǔ chíxù le sāntiān.",
        wordChips = listOf("了:le", "持续:chíxù", "三天。:sāntiān.", "大雨:Dàyǔ"),
        correctAnswer = "大雨,持续,了,三天。",
        audioToSpeak = "大雨持续了三天。"
    )
)

val bab183Stage1Part2Exercises = listOf(
    Exercise(
        id = "u183_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维持",
        targetPinyin = "wéichí",
        targetTranslation = "mempertahankan, memelihara",
        correctAnswer = "mempertahankan, memelihara",
        audioToSpeak = "维持",
        pictureOptions = listOf(
            PictureOption("u183_s1_p2_opt1_1", "mempertahankan, memelihara", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u183_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u183_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持续",
        targetPinyin = "chíxù",
        targetTranslation = "berlanjut, berlangsung terus",
        correctAnswer = "berlanjut, berlangsung terus",
        audioToSpeak = "持续",
        pictureOptions = listOf(
            PictureOption("u183_s1_p2_opt2_1", "berlanjut, berlangsung terus", "", R.drawable.art_tour_passport, true),
            PictureOption("u183_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u183_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u183_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u183_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保持",
        targetPinyin = "bǎochí",
        targetTranslation = "menjaga, mempertahankan",
        correctAnswer = "menjaga, mempertahankan",
        audioToSpeak = "保持",
        pictureOptions = listOf(
            PictureOption("u183_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u183_s1_p2_q3_pc1_opt2", "menjaga, mempertahankan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u183_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u183_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s1_p2_m3_1", "保持", "bǎochí", "menjaga, mempertahankan"),
            MatchPairItem("u183_s1_p2_m3_2", "维持", "wéichí", "mempertahankan, memelihara"),
            MatchPairItem("u183_s1_p2_m3_3", "持续", "chíxù", "berlanjut, berlangsung terus")
        )
    ),

    Exercise(
        id = "u183_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertahankan, memelihara",
        sentenceWithBlank = "维持 (________)",
        targetHanzi = "维持",
        targetPinyin = "wéichí",
        correctAnswer = "weichi",
        keyboardKeys = listOf("w", "e", "i", "c", "h", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "维持"
    ),

    Exercise(
        id = "u183_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlanjut, berlangsung terus",
        sentenceWithBlank = "持续 (________)",
        targetHanzi = "持续",
        targetPinyin = "chíxù",
        correctAnswer = "chixu",
        keyboardKeys = listOf("c", "h", "i", "x", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "持续"
    ),

    Exercise(
        id = "u183_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 保持 房间 干净。",
        targetPinyin = "Wǒmen yào bǎochí fángjiān gānjìng.",
        targetTranslation = "Kita harus menjaga kamar tetap bersih.",
        correctAnswer = "Kita harus menjaga kamar tetap bersih.",
        audioToSpeak = "我们要保持房间干净。",
        options = listOf(
            "Kita harus menjaga kamar tetap bersih.",
            "Ia sangat mudah diajak bergaul.",
            "Kita harus menghadapi kesulitan dengan tenang.",
            "Urusan ini sudah selesai ditangani."
        )
    ),

    Exercise(
        id = "u183_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 一直 维持 着 好 关系。",
        targetPinyin = "Tāmen yìzhí wéichí zhe hǎo guānxì.",
        targetTranslation = "Mereka terus mempertahankan hubungan baik.",
        correctAnswer = "Mereka terus mempertahankan hubungan baik.",
        illustrationRes = 0,
        audioToSpeak = "他们一直维持着好关系。",
        options = listOf(
            "Mereka terus mempertahankan hubungan baik.",
            "Urusan ini sudah selesai ditangani.",
            "Kita bertindak sekarang juga.",
            "Semua orang bersama-sama mulai memasak."
        )
    ),

    Exercise(
        id = "u183_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menjaga kamar tetap bersih.",
        targetHanzi = "我们 要 保持 房间 干净。",
        targetPinyin = "Wǒmen yào bǎochí fángjiān gānjìng.",
        wordChips = listOf("房间:fángjiān", "干净。:gānjìng.", "要:yào", "保持:bǎochí", "我们:Wǒmen"),
        correctAnswer = "我们,要,保持,房间,干净。",
        illustrationRes = 0,
        audioToSpeak = "我们要保持房间干净。"
    ),

    Exercise(
        id = "u183_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka terus mempertahankan hubungan baik.",
        targetHanzi = "他们 一直 维持 着 好 关系。",
        targetPinyin = "Tāmen yìzhí wéichí zhe hǎo guānxì.",
        wordChips = listOf("关系。:guānxì.", "一直:yìzhí", "他们:Tāmen", "着:zhe", "维持:wéichí", "好:hǎo"),
        correctAnswer = "他们,一直,维持,着,好,关系。",
        audioToSpeak = "他们一直维持着好关系。"
    )
)
