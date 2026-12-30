package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage4Part1Exercises = listOf(
    Exercise(
        id = "u107_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很敏感。",
        targetPinyin = "Tā hěn mǐngǎn.",
        targetTranslation = "Dia sangat peka.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她:Tā", "很:hěn", "敏感。:mǐngǎn."),
        correctAnswer = "她,很,敏感。",
        audioToSpeak = "她很敏感。"
    ),
    Exercise(
        id = "u107_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别骗我！",
        targetPinyin = "Bié piàn wǒ!",
        targetTranslation = "Jangan menipuku!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我！:wǒ!", "别:Bié", "骗:piàn"),
        correctAnswer = "别,骗,我！",
        audioToSpeak = "别骗我！"
    ),
    Exercise(
        id = "u107_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很敏感。",
        targetPinyin = "Tā hěn mǐngǎn.",
        targetTranslation = "Dia sangat peka.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "敏感。:mǐngǎn.", "很:hěn", "我！:wǒ!"),
        correctAnswer = "她,敏感。",
        audioToSpeak = "她很敏感。"
    ),
    Exercise(
        id = "u107_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别骗我！",
        targetPinyin = "Bié piàn wǒ!",
        targetTranslation = "Jangan menipuku!",
        sentenceWithBlank = "____ 骗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "我！:wǒ!", "骗:piàn", "她:Tā"),
        correctAnswer = "别,我！",
        audioToSpeak = "别骗我！"
    ),
    Exercise(
        id = "u107_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敏感",
        targetPinyin = "mǐngǎn",
        targetTranslation = "Peka / sensitif",
        correctAnswer = "Peka / sensitif",
        audioToSpeak = "敏感",
        pictureOptions = listOf(
            PictureOption("u107_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u107_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u107_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s4_p1_opt1_1", "Peka / sensitif", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u107_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骗",
        targetPinyin = "piàn",
        targetTranslation = "Menipu",
        correctAnswer = "Menipu",
        audioToSpeak = "骗",
        pictureOptions = listOf(
            PictureOption("u107_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s4_p1_opt2_1", "Menipu", "", R.drawable.art_person_single, true),
            PictureOption("u107_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u107_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s4_p1_m3_1", "敏感", "mǐngǎn", "Peka / sensitif"),
            MatchPairItem("u107_s4_p1_m3_2", "骗", "piàn", "Menipu")
        )
    ),

    Exercise(
        id = "u107_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Peka / sensitif",
        sentenceWithBlank = "敏感 (________)",
        targetHanzi = "敏感",
        targetPinyin = "mǐngǎn",
        correctAnswer = "mingan",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "敏感"
    ),

    Exercise(
        id = "u107_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menipu",
        sentenceWithBlank = "骗 (________)",
        targetHanzi = "骗",
        targetPinyin = "piàn",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "骗"
    ),

    Exercise(
        id = "u107_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 很 敏感。",
        targetPinyin = "Tā hěn mǐngǎn.",
        targetTranslation = "Dia sangat peka.",
        correctAnswer = "Dia sangat peka.",
        audioToSpeak = "她很敏感。",
        options = listOf(
            "Dia sangat peka.",
            "Pandangan ini sangat objektif.",
            "Pemikiran ini agak terlalu subjektif.",
            "Kita harus menghadapi hidup dengan optimis."
        )
    ),

    Exercise(
        id = "u107_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 骗 我！",
        targetPinyin = "Bié piàn wǒ!",
        targetTranslation = "Jangan menipuku!",
        correctAnswer = "Jangan menipuku!",
        illustrationRes = 0,
        audioToSpeak = "别骗我！",
        options = listOf(
            "Jangan menipuku!",
            "Anak anjing sangat peka terhadap suara.",
            "Tolong panaskan susu.",
            "Kalori kue sangat tinggi."
        )
    ),

    Exercise(
        id = "u107_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat peka.",
        targetHanzi = "她 很 敏感。",
        targetPinyin = "Tā hěn mǐngǎn.",
        wordChips = listOf("她:Tā", "很:hěn", "敏感。:mǐngǎn."),
        correctAnswer = "她,很,敏感。",
        illustrationRes = 0,
        audioToSpeak = "她很敏感。"
    ),

    Exercise(
        id = "u107_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan menipuku!",
        targetHanzi = "别 骗 我！",
        targetPinyin = "Bié piàn wǒ!",
        wordChips = listOf("我！:wǒ!", "别:Bié", "骗:piàn"),
        correctAnswer = "别,骗,我！",
        audioToSpeak = "别骗我！"
    )
)

val bab107Stage4Part2Exercises = listOf(
    Exercise(
        id = "u107_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骗",
        targetPinyin = "piàn",
        targetTranslation = "Menipu",
        correctAnswer = "Menipu",
        audioToSpeak = "骗",
        pictureOptions = listOf(
            PictureOption("u107_s4_p2_opt1_1", "Menipu", "", R.drawable.art_person_single, true),
            PictureOption("u107_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u107_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u107_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敏感",
        targetPinyin = "mǐngǎn",
        targetTranslation = "Peka / sensitif",
        correctAnswer = "Peka / sensitif",
        audioToSpeak = "敏感",
        pictureOptions = listOf(
            PictureOption("u107_s4_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s4_p2_q2_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u107_s4_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u107_s4_p2_q2_pc1_opt1", "Peka / sensitif", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u107_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s4_p2_m2_1", "敏感", "mǐngǎn", "Peka / sensitif"),
            MatchPairItem("u107_s4_p2_m2_2", "骗", "piàn", "Menipu")
        )
    ),

    Exercise(
        id = "u107_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menipu",
        sentenceWithBlank = "骗 (________)",
        targetHanzi = "骗",
        targetPinyin = "piàn",
        correctAnswer = "pian",
        keyboardKeys = listOf("p", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "骗"
    ),

    Exercise(
        id = "u107_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好朋友 之间 不 应该 骗 人。",
        targetPinyin = "Hǎopéngyou zhījiān bù yīnggāi piàn rén.",
        targetTranslation = "Sesama teman baik tidak seharusnya saling menipu.",
        correctAnswer = "Sesama teman baik tidak seharusnya saling menipu.",
        audioToSpeak = "好朋友之间不应该骗人。",
        options = listOf(
            "Sesama teman baik tidak seharusnya saling menipu.",
            "Pemikiran ini agak terlalu subjektif.",
            "Kita harus menghadapi hidup dengan optimis.",
            "Dia sangat peka."
        )
    ),

    Exercise(
        id = "u107_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 对 声音 特别 敏感。",
        targetPinyin = "Xiǎogǒu duì shēngyīn tèbié mǐngǎn.",
        targetTranslation = "Anak anjing sangat peka terhadap suara.",
        correctAnswer = "Anak anjing sangat peka terhadap suara.",
        illustrationRes = 0,
        audioToSpeak = "小狗对声音特别敏感。",
        options = listOf(
            "Anak anjing sangat peka terhadap suara.",
            "Tolong panaskan susu.",
            "Kalori kue sangat tinggi.",
            "Nasinya sudah dingin, tolong panaskan sebentar."
        )
    ),

    Exercise(
        id = "u107_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sesama teman baik tidak seharusnya saling menipu.",
        targetHanzi = "好朋友 之间 不 应该 骗 人。",
        targetPinyin = "Hǎopéngyou zhījiān bù yīnggāi piàn rén.",
        wordChips = listOf("好朋友:Hǎopéngyou", "不:bù", "之间:zhījiān", "骗:piàn", "人。:rén.", "应该:yīnggāi"),
        correctAnswer = "好朋友,之间,不,应该,骗,人。",
        illustrationRes = 0,
        audioToSpeak = "好朋友之间不应该骗人。"
    ),

    Exercise(
        id = "u107_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak anjing sangat peka terhadap suara.",
        targetHanzi = "小狗 对 声音 特别 敏感。",
        targetPinyin = "Xiǎogǒu duì shēngyīn tèbié mǐngǎn.",
        wordChips = listOf("敏感。:mǐngǎn.", "特别:tèbié", "小狗:Xiǎogǒu", "对:duì", "声音:shēngyīn"),
        correctAnswer = "小狗,对,声音,特别,敏感。",
        audioToSpeak = "小狗对声音特别敏感。"
    )
)
