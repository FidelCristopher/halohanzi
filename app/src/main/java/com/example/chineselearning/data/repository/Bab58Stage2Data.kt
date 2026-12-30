package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage2Part1Exercises = listOf(
    Exercise(
        id = "u58_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他今天很兴奋。",
        targetPinyin = "Tā jīntiān hěn xīngfèn.",
        targetTranslation = "Dia sangat bersemangat hari ini.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "今天:jīntiān", "兴奋。:xīngfèn.", "很:hěn"),
        correctAnswer = "他,今天,很,兴奋。",
        audioToSpeak = "他今天很兴奋。"
    ),
    Exercise(
        id = "u58_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我心里非常激动。",
        targetPinyin = "Wǒ xīnlǐ fēicháng jīdòng.",
        targetTranslation = "Hati saya sangat terharu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("激动。:jīdòng.", "非常:fēicháng", "我:Wǒ", "心里:xīnlǐ"),
        correctAnswer = "我,心里,非常,激动。",
        audioToSpeak = "我心里非常激动。"
    ),
    Exercise(
        id = "u58_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他今天很兴奋。",
        targetPinyin = "Tā jīntiān hěn xīngfèn.",
        targetTranslation = "Dia sangat bersemangat hari ini.",
        sentenceWithBlank = "____ 今天 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "兴奋。:xīngfèn.", "今天:jīntiān", "很:hěn"),
        correctAnswer = "他,兴奋。",
        audioToSpeak = "他今天很兴奋。"
    ),
    Exercise(
        id = "u58_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我心里非常激动。",
        targetPinyin = "Wǒ xīnlǐ fēicháng jīdòng.",
        targetTranslation = "Hati saya sangat terharu.",
        sentenceWithBlank = "____ 心里 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "激动。:jīdòng.", "非常:fēicháng", "心里:xīnlǐ"),
        correctAnswer = "我,激动。",
        audioToSpeak = "我心里非常激动。"
    ),
    Exercise(
        id = "u58_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激动",
        targetPinyin = "jīdòng",
        targetTranslation = "Terharu / bersemangat",
        correctAnswer = "Terharu / bersemangat",
        audioToSpeak = "激动",
        pictureOptions = listOf(
            PictureOption("u58_s2_p1_opt1_1", "Terharu / bersemangat", "", R.drawable.art_gram_future, true),
            PictureOption("u58_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u58_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u58_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴奋",
        targetPinyin = "xīngfèn",
        targetTranslation = "Bersemangat gembira",
        correctAnswer = "Bersemangat gembira",
        audioToSpeak = "兴奋",
        pictureOptions = listOf(
            PictureOption("u58_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u58_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u58_s2_p1_opt2_1", "Bersemangat gembira", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u58_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u58_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得意",
        targetPinyin = "déyì",
        targetTranslation = "Puas diri / bangga",
        correctAnswer = "Puas diri / bangga",
        audioToSpeak = "得意",
        pictureOptions = listOf(
            PictureOption("u58_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s2_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u58_s2_p1_q3_pc1_opt1", "Puas diri / bangga", "", R.drawable.art_eval_trophy, true),
            PictureOption("u58_s2_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u58_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s2_p1_m3_1", "激动", "jīdòng", "Terharu / bersemangat"),
            MatchPairItem("u58_s2_p1_m3_2", "兴奋", "xīngfèn", "Bersemangat gembira"),
            MatchPairItem("u58_s2_p1_m3_3", "得意", "déyì", "Puas diri / bangga")
        )
    ),

    Exercise(
        id = "u58_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terharu / bersemangat",
        sentenceWithBlank = "激动 (________)",
        targetHanzi = "激动",
        targetPinyin = "jīdòng",
        correctAnswer = "jidong",
        keyboardKeys = listOf("j", "i", "d", "o", "n", "g", "a", "e", "u", "h", "s", "t"),
        audioToSpeak = "激动"
    ),

    Exercise(
        id = "u58_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersemangat gembira",
        sentenceWithBlank = "兴奋 (________)",
        targetHanzi = "兴奋",
        targetPinyin = "xīngfèn",
        correctAnswer = "xingfen",
        keyboardKeys = listOf("x", "i", "n", "g", "f", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "兴奋"
    ),

    Exercise(
        id = "u58_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 今天 很 兴奋。",
        targetPinyin = "Tā jīntiān hěn xīngfèn.",
        targetTranslation = "Dia sangat bersemangat hari ini.",
        correctAnswer = "Dia sangat bersemangat hari ini.",
        audioToSpeak = "他今天很兴奋。",
        options = listOf(
            "Dia sangat bersemangat hari ini.",
            "Dia mendapat nilai bagus, sangat puas diri.",
            "Melihat teman lama, saya sangat terharu.",
            "Saya sangat mengagumimu."
        )
    ),

    Exercise(
        id = "u58_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 心里 非常 激动。",
        targetPinyin = "Wǒ xīnlǐ fēicháng jīdòng.",
        targetTranslation = "Hati saya sangat terharu.",
        correctAnswer = "Hati saya sangat terharu.",
        illustrationRes = 0,
        audioToSpeak = "我心里非常激动。",
        options = listOf(
            "Hati saya sangat terharu.",
            "Jangan terlalu sombong.",
            "Mulai sekarang saya akan belajar lebih giat.",
            "Ayah dan ibu merasa bangga padaku."
        )
    ),

    Exercise(
        id = "u58_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat bersemangat hari ini.",
        targetHanzi = "他 今天 很 兴奋。",
        targetPinyin = "Tā jīntiān hěn xīngfèn.",
        wordChips = listOf("他:Tā", "今天:jīntiān", "兴奋。:xīngfèn.", "很:hěn"),
        correctAnswer = "他,今天,很,兴奋。",
        illustrationRes = 0,
        audioToSpeak = "他今天很兴奋。"
    ),

    Exercise(
        id = "u58_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati saya sangat terharu.",
        targetHanzi = "我 心里 非常 激动。",
        targetPinyin = "Wǒ xīnlǐ fēicháng jīdòng.",
        wordChips = listOf("激动。:jīdòng.", "非常:fēicháng", "我:Wǒ", "心里:xīnlǐ"),
        correctAnswer = "我,心里,非常,激动。",
        audioToSpeak = "我心里非常激动。"
    )
)

val bab58Stage2Part2Exercises = listOf(
    Exercise(
        id = "u58_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴奋",
        targetPinyin = "xīngfèn",
        targetTranslation = "Bersemangat gembira",
        correctAnswer = "Bersemangat gembira",
        audioToSpeak = "兴奋",
        pictureOptions = listOf(
            PictureOption("u58_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u58_s2_p2_opt1_1", "Bersemangat gembira", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u58_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u58_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u58_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得意",
        targetPinyin = "déyì",
        targetTranslation = "Puas diri / bangga",
        correctAnswer = "Puas diri / bangga",
        audioToSpeak = "得意",
        pictureOptions = listOf(
            PictureOption("u58_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u58_s2_p2_opt2_1", "Puas diri / bangga", "", R.drawable.art_eval_trophy, true),
            PictureOption("u58_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u58_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u58_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激动",
        targetPinyin = "jīdòng",
        targetTranslation = "Terharu / bersemangat",
        correctAnswer = "Terharu / bersemangat",
        audioToSpeak = "激动",
        pictureOptions = listOf(
            PictureOption("u58_s2_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u58_s2_p2_q3_pc1_opt2", "Terharu / bersemangat", "", R.drawable.art_gram_future, true),
            PictureOption("u58_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u58_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u58_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s2_p2_m3_1", "激动", "jīdòng", "Terharu / bersemangat"),
            MatchPairItem("u58_s2_p2_m3_2", "兴奋", "xīngfèn", "Bersemangat gembira"),
            MatchPairItem("u58_s2_p2_m3_3", "得意", "déyì", "Puas diri / bangga")
        )
    ),

    Exercise(
        id = "u58_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bersemangat gembira",
        sentenceWithBlank = "兴奋 (________)",
        targetHanzi = "兴奋",
        targetPinyin = "xīngfèn",
        correctAnswer = "xingfen",
        keyboardKeys = listOf("x", "i", "n", "g", "f", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "兴奋"
    ),

    Exercise(
        id = "u58_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Puas diri / bangga",
        sentenceWithBlank = "得意 (________)",
        targetHanzi = "得意",
        targetPinyin = "déyì",
        correctAnswer = "deyi",
        keyboardKeys = listOf("d", "e", "y", "i", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "得意"
    ),

    Exercise(
        id = "u58_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 考 得 好， 非常 得意。",
        targetPinyin = "Tā kǎo de hǎo, fēicháng déyì.",
        targetTranslation = "Dia mendapat nilai bagus, sangat puas diri.",
        correctAnswer = "Dia mendapat nilai bagus, sangat puas diri.",
        audioToSpeak = "他考得好，非常得意。",
        options = listOf(
            "Dia mendapat nilai bagus, sangat puas diri.",
            "Melihat teman lama, saya sangat terharu.",
            "Saya sangat mengagumimu.",
            "Jangan terlalu sombong."
        )
    ),

    Exercise(
        id = "u58_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看到 老 朋友， 我 很 激动。",
        targetPinyin = "Kàndào lǎo péngyou, wǒ hěn jīdòng.",
        targetTranslation = "Melihat teman lama, saya sangat terharu.",
        correctAnswer = "Melihat teman lama, saya sangat terharu.",
        illustrationRes = 0,
        audioToSpeak = "看到老朋友，我很激动。",
        options = listOf(
            "Melihat teman lama, saya sangat terharu.",
            "Mulai sekarang saya akan belajar lebih giat.",
            "Ayah dan ibu merasa bangga padaku.",
            "Tolong tenanglah sebentar."
        )
    ),

    Exercise(
        id = "u58_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mendapat nilai bagus, sangat puas diri.",
        targetHanzi = "他 考 得 好， 非常 得意。",
        targetPinyin = "Tā kǎo de hǎo, fēicháng déyì.",
        wordChips = listOf("非常:fēicháng", "得意。:déyì.", "得:de", "考:kǎo", "他:Tā", "好，:hǎo,"),
        correctAnswer = "他,考,得,好，,非常,得意。",
        illustrationRes = 0,
        audioToSpeak = "他考得好，非常得意。"
    ),

    Exercise(
        id = "u58_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat teman lama, saya sangat terharu.",
        targetHanzi = "看到 老 朋友， 我 很 激动。",
        targetPinyin = "Kàndào lǎo péngyou, wǒ hěn jīdòng.",
        wordChips = listOf("看到:Kàndào", "朋友，:péngyou,", "我:wǒ", "激动。:jīdòng.", "老:lǎo", "很:hěn"),
        correctAnswer = "看到,老,朋友，,我,很,激动。",
        audioToSpeak = "看到老朋友，我很激动。"
    )
)
