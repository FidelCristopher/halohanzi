package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage7Part1Exercises = listOf(
    Exercise(
        id = "u86_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那位护士很温柔。",
        targetPinyin = "Nà wèi hùshi hěn wēnróu.",
        targetTranslation = "Perawat itu sangat lembut.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "那:Nà", "温柔。:wēnróu.", "护士:hùshi", "位:wèi"),
        correctAnswer = "那,位,护士,很,温柔。",
        audioToSpeak = "那位护士很温柔。"
    ),
    Exercise(
        id = "u86_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小孩怕打针。",
        targetPinyin = "Xiǎohái pà dǎzhēn.",
        targetTranslation = "Anak kecil takut disuntik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小孩:Xiǎohái", "怕:pà", "打针。:dǎzhēn."),
        correctAnswer = "小孩,怕,打针。",
        audioToSpeak = "小孩怕打针。"
    ),
    Exercise(
        id = "u86_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那位护士很温柔。",
        targetPinyin = "Nà wèi hùshi hěn wēnróu.",
        targetTranslation = "Perawat itu sangat lembut.",
        sentenceWithBlank = "____ 位 护士 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "温柔。:wēnróu.", "很:hěn", "护士:hùshi"),
        correctAnswer = "那,温柔。",
        audioToSpeak = "那位护士很温柔。"
    ),
    Exercise(
        id = "u86_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小孩怕打针。",
        targetPinyin = "Xiǎohái pà dǎzhēn.",
        targetTranslation = "Anak kecil takut disuntik.",
        sentenceWithBlank = "____ 怕 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小孩:Xiǎohái", "打针。:dǎzhēn.", "怕:pà", "很:hěn"),
        correctAnswer = "小孩,打针。",
        audioToSpeak = "小孩怕打针。"
    ),
    Exercise(
        id = "u86_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护士",
        targetPinyin = "hùshi",
        targetTranslation = "Perawat",
        correctAnswer = "Perawat",
        audioToSpeak = "护士",
        pictureOptions = listOf(
            PictureOption("u86_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s7_p1_opt1_1", "Perawat", "", R.drawable.art_tour_passport, true),
            PictureOption("u86_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u86_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u86_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打针",
        targetPinyin = "dǎzhēn",
        targetTranslation = "Disuntik / vaksin",
        correctAnswer = "Disuntik / vaksin",
        audioToSpeak = "打针",
        pictureOptions = listOf(
            PictureOption("u86_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u86_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u86_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u86_s7_p1_opt2_1", "Disuntik / vaksin", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u86_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s7_p1_m3_1", "护士", "hùshi", "Perawat"),
            MatchPairItem("u86_s7_p1_m3_2", "打针", "dǎzhēn", "Disuntik / vaksin")
        )
    ),

    Exercise(
        id = "u86_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perawat",
        sentenceWithBlank = "护士 (________)",
        targetHanzi = "护士",
        targetPinyin = "hùshi",
        correctAnswer = "hushi",
        keyboardKeys = listOf("h", "u", "s", "i", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "护士"
    ),

    Exercise(
        id = "u86_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Disuntik / vaksin",
        sentenceWithBlank = "打针 (________)",
        targetHanzi = "打针",
        targetPinyin = "dǎzhēn",
        correctAnswer = "dazhen",
        keyboardKeys = listOf("d", "a", "z", "h", "e", "n", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "打针"
    ),

    Exercise(
        id = "u86_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 护士 很 温柔。",
        targetPinyin = "Nà wèi hùshi hěn wēnróu.",
        targetTranslation = "Perawat itu sangat lembut.",
        correctAnswer = "Perawat itu sangat lembut.",
        audioToSpeak = "那位护士很温柔。",
        options = listOf(
            "Perawat itu sangat lembut.",
            "Saat bermain bola hati-hati jangan sampai cedera.",
            "Hatinya sangat baik.",
            "Di dalam hatinya dia sangat senang."
        )
    ),

    Exercise(
        id = "u86_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小孩 怕 打针。",
        targetPinyin = "Xiǎohái pà dǎzhēn.",
        targetTranslation = "Anak kecil takut disuntik.",
        correctAnswer = "Anak kecil takut disuntik.",
        illustrationRes = 0,
        audioToSpeak = "小孩怕打针。",
        options = listOf(
            "Anak kecil takut disuntik.",
            "Pemeriksaan medis setahun sekali sangat penting.",
            "Perawat itu sangat lembut.",
            "Dokter bilang saya hari ini harus disuntik."
        )
    ),

    Exercise(
        id = "u86_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perawat itu sangat lembut.",
        targetHanzi = "那 位 护士 很 温柔。",
        targetPinyin = "Nà wèi hùshi hěn wēnróu.",
        wordChips = listOf("很:hěn", "那:Nà", "温柔。:wēnróu.", "护士:hùshi", "位:wèi"),
        correctAnswer = "那,位,护士,很,温柔。",
        illustrationRes = 0,
        audioToSpeak = "那位护士很温柔。"
    ),

    Exercise(
        id = "u86_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kecil takut disuntik.",
        targetHanzi = "小孩 怕 打针。",
        targetPinyin = "Xiǎohái pà dǎzhēn.",
        wordChips = listOf("小孩:Xiǎohái", "怕:pà", "打针。:dǎzhēn."),
        correctAnswer = "小孩,怕,打针。",
        audioToSpeak = "小孩怕打针。"
    )
)

val bab86Stage7Part2Exercises = listOf(
    Exercise(
        id = "u86_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打针",
        targetPinyin = "dǎzhēn",
        targetTranslation = "Disuntik / vaksin",
        correctAnswer = "Disuntik / vaksin",
        audioToSpeak = "打针",
        pictureOptions = listOf(
            PictureOption("u86_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u86_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u86_s7_p2_opt1_1", "Disuntik / vaksin", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u86_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护士",
        targetPinyin = "hùshi",
        targetTranslation = "Perawat",
        correctAnswer = "Perawat",
        audioToSpeak = "护士",
        pictureOptions = listOf(
            PictureOption("u86_s7_p2_q2_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u86_s7_p2_q2_pc1_opt3", "Perawat", "", R.drawable.art_tour_passport, true),
            PictureOption("u86_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u86_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u86_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s7_p2_m2_1", "护士", "hùshi", "Perawat"),
            MatchPairItem("u86_s7_p2_m2_2", "打针", "dǎzhēn", "Disuntik / vaksin")
        )
    ),

    Exercise(
        id = "u86_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Disuntik / vaksin",
        sentenceWithBlank = "打针 (________)",
        targetHanzi = "打针",
        targetPinyin = "dǎzhēn",
        correctAnswer = "dazhen",
        keyboardKeys = listOf("d", "a", "z", "h", "e", "n", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "打针"
    ),

    Exercise(
        id = "u86_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 说 我 今天 要 打针。",
        targetPinyin = "Yīshēng shuō wǒ jīntiān yào dǎzhēn.",
        targetTranslation = "Dokter bilang saya hari ini harus disuntik.",
        correctAnswer = "Dokter bilang saya hari ini harus disuntik.",
        audioToSpeak = "医生说我今天要打针。",
        options = listOf(
            "Dokter bilang saya hari ini harus disuntik.",
            "Hatinya sangat baik.",
            "Di dalam hatinya dia sangat senang.",
            "Tempat ini memberi saya rasa aman."
        )
    ),

    Exercise(
        id = "u86_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "护士 正在 给 病人 量 体温。",
        targetPinyin = "Hùshi zhèngzài gěi bìngrén liáng tǐwēn.",
        targetTranslation = "Perawat sedang mengukur suhu tubuh pasien.",
        correctAnswer = "Perawat sedang mengukur suhu tubuh pasien.",
        illustrationRes = 0,
        audioToSpeak = "护士正在给病人量体温。",
        options = listOf(
            "Perawat sedang mengukur suhu tubuh pasien.",
            "Perawat itu sangat lembut.",
            "Anak kecil takut disuntik.",
            "Dokter bilang saya hari ini harus disuntik."
        )
    ),

    Exercise(
        id = "u86_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter bilang saya hari ini harus disuntik.",
        targetHanzi = "医生 说 我 今天 要 打针。",
        targetPinyin = "Yīshēng shuō wǒ jīntiān yào dǎzhēn.",
        wordChips = listOf("要:yào", "说:shuō", "医生:Yīshēng", "打针。:dǎzhēn.", "今天:jīntiān", "我:wǒ"),
        correctAnswer = "医生,说,我,今天,要,打针。",
        illustrationRes = 0,
        audioToSpeak = "医生说我今天要打针。"
    ),

    Exercise(
        id = "u86_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perawat sedang mengukur suhu tubuh pasien.",
        targetHanzi = "护士 正在 给 病人 量 体温。",
        targetPinyin = "Hùshi zhèngzài gěi bìngrén liáng tǐwēn.",
        wordChips = listOf("护士:Hùshi", "正在:zhèngzài", "给:gěi", "量:liáng", "病人:bìngrén", "体温。:tǐwēn."),
        correctAnswer = "护士,正在,给,病人,量,体温。",
        audioToSpeak = "护士正在给病人量体温。"
    )
)
