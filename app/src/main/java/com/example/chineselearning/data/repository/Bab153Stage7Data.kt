package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab153Stage7Part1Exercises = listOf(
    Exercise(
        id = "u153_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她最近在减肥。",
        targetPinyin = "Tā zuìjìn zài jiǎnféi.",
        targetTranslation = "Dia belakangan ini sedang diet.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她:Tā", "最近:zuìjìn", "减肥。:jiǎnféi.", "在:zài"),
        correctAnswer = "她,最近,在,减肥。",
        audioToSpeak = "她最近在减肥。"
    ),
    Exercise(
        id = "u153_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天就是除夕了。",
        targetPinyin = "Míngtiān jiùshì chúxī le.",
        targetTranslation = "Besok sudah Malam Tahun Baru Imlek.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("除夕:chúxī", "明天:Míngtiān", "就是:jiùshì", "了。:le."),
        correctAnswer = "明天,就是,除夕,了。",
        audioToSpeak = "明天就是除夕了。"
    ),
    Exercise(
        id = "u153_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她最近在减肥。",
        targetPinyin = "Tā zuìjìn zài jiǎnféi.",
        targetTranslation = "Dia belakangan ini sedang diet.",
        sentenceWithBlank = "____ 最近 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "减肥。:jiǎnféi.", "最近:zuìjìn", "在:zài"),
        correctAnswer = "她,减肥。",
        audioToSpeak = "她最近在减肥。"
    ),
    Exercise(
        id = "u153_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天就是除夕了。",
        targetPinyin = "Míngtiān jiùshì chúxī le.",
        targetTranslation = "Besok sudah Malam Tahun Baru Imlek.",
        sentenceWithBlank = "____ 就是 除夕 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "了。:le.", "除夕:chúxī", "就是:jiùshì"),
        correctAnswer = "明天,了。",
        audioToSpeak = "明天就是除夕了。"
    ),
    Exercise(
        id = "u153_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减肥",
        targetPinyin = "jiǎnféi",
        targetTranslation = "Menurunkan berat badan",
        correctAnswer = "Menurunkan berat badan",
        audioToSpeak = "减肥",
        pictureOptions = listOf(
            PictureOption("u153_s7_p1_opt1_1", "Menurunkan berat badan", "", R.drawable.art_body_height, true),
            PictureOption("u153_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u153_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u153_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除夕",
        targetPinyin = "chúxī",
        targetTranslation = "Malam Tahun Baru Imlek",
        correctAnswer = "Malam Tahun Baru Imlek",
        audioToSpeak = "除夕",
        pictureOptions = listOf(
            PictureOption("u153_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u153_s7_p1_opt2_1", "Malam Tahun Baru Imlek", "", R.drawable.art_time_clock, true),
            PictureOption("u153_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u153_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u153_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s7_p1_m3_1", "减肥", "jiǎnféi", "Menurunkan berat badan"),
            MatchPairItem("u153_s7_p1_m3_2", "除夕", "chúxī", "Malam Tahun Baru Imlek")
        )
    ),

    Exercise(
        id = "u153_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menurunkan berat badan",
        sentenceWithBlank = "减肥 (________)",
        targetHanzi = "减肥",
        targetPinyin = "jiǎnféi",
        correctAnswer = "jianfei",
        keyboardKeys = listOf("j", "i", "a", "n", "f", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "减肥"
    ),

    Exercise(
        id = "u153_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam Tahun Baru Imlek",
        sentenceWithBlank = "除夕 (________)",
        targetHanzi = "除夕",
        targetPinyin = "chúxī",
        correctAnswer = "chuxi",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "除夕"
    ),

    Exercise(
        id = "u153_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 最近 在 减肥。",
        targetPinyin = "Tā zuìjìn zài jiǎnféi.",
        targetTranslation = "Dia belakangan ini sedang diet.",
        correctAnswer = "Dia belakangan ini sedang diet.",
        audioToSpeak = "她最近在减肥。",
        options = listOf(
            "Dia belakangan ini sedang diet.",
            "Tolong gambar garis lurus pakai penggaris.",
            "Mobil tiba-tiba mempercepat laju.",
            "Sistem komputer perlu diperbarui."
        )
    ),

    Exercise(
        id = "u153_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 就是 除夕 了。",
        targetPinyin = "Míngtiān jiùshì chúxī le.",
        targetTranslation = "Besok sudah Malam Tahun Baru Imlek.",
        correctAnswer = "Besok sudah Malam Tahun Baru Imlek.",
        illustrationRes = 0,
        audioToSpeak = "明天就是除夕了。",
        options = listOf(
            "Besok sudah Malam Tahun Baru Imlek.",
            "Kesempatan sebagus ini sangat langka.",
            "Dia belakangan ini sedang diet.",
            "Malam Imlek sekeluarga makan malam bersama."
        )
    ),

    Exercise(
        id = "u153_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belakangan ini sedang diet.",
        targetHanzi = "她 最近 在 减肥。",
        targetPinyin = "Tā zuìjìn zài jiǎnféi.",
        wordChips = listOf("她:Tā", "最近:zuìjìn", "减肥。:jiǎnféi.", "在:zài"),
        correctAnswer = "她,最近,在,减肥。",
        illustrationRes = 0,
        audioToSpeak = "她最近在减肥。"
    ),

    Exercise(
        id = "u153_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok sudah Malam Tahun Baru Imlek.",
        targetHanzi = "明天 就是 除夕 了。",
        targetPinyin = "Míngtiān jiùshì chúxī le.",
        wordChips = listOf("除夕:chúxī", "明天:Míngtiān", "就是:jiùshì", "了。:le."),
        correctAnswer = "明天,就是,除夕,了。",
        audioToSpeak = "明天就是除夕了。"
    )
)

val bab153Stage7Part2Exercises = listOf(
    Exercise(
        id = "u153_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除夕",
        targetPinyin = "chúxī",
        targetTranslation = "Malam Tahun Baru Imlek",
        correctAnswer = "Malam Tahun Baru Imlek",
        audioToSpeak = "除夕",
        pictureOptions = listOf(
            PictureOption("u153_s7_p2_opt1_1", "Malam Tahun Baru Imlek", "", R.drawable.art_time_clock, true),
            PictureOption("u153_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u153_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u153_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u153_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "减肥",
        targetPinyin = "jiǎnféi",
        targetTranslation = "Menurunkan berat badan",
        correctAnswer = "Menurunkan berat badan",
        audioToSpeak = "减肥",
        pictureOptions = listOf(
            PictureOption("u153_s7_p2_q2_pc1_opt2", "Menurunkan berat badan", "", R.drawable.art_body_height, true),
            PictureOption("u153_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u153_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u153_s7_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u153_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u153_s7_p2_m2_1", "减肥", "jiǎnféi", "Menurunkan berat badan"),
            MatchPairItem("u153_s7_p2_m2_2", "除夕", "chúxī", "Malam Tahun Baru Imlek")
        )
    ),

    Exercise(
        id = "u153_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Malam Tahun Baru Imlek",
        sentenceWithBlank = "除夕 (________)",
        targetHanzi = "除夕",
        targetPinyin = "chúxī",
        correctAnswer = "chuxi",
        keyboardKeys = listOf("c", "h", "u", "x", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "除夕"
    ),

    Exercise(
        id = "u153_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除夕 夜 全家 一起 吃 年夜饭。",
        targetPinyin = "Chúxī yè quánjiā yìqǐ chī niányèfàn.",
        targetTranslation = "Malam Imlek sekeluarga makan malam bersama.",
        correctAnswer = "Malam Imlek sekeluarga makan malam bersama.",
        audioToSpeak = "除夕夜全家一起吃年夜饭。",
        options = listOf(
            "Malam Imlek sekeluarga makan malam bersama.",
            "Mobil tiba-tiba mempercepat laju.",
            "Sistem komputer perlu diperbarui.",
            "Komunikasi bisa memperdalam pemahaman satu sama lain."
        )
    ),

    Exercise(
        id = "u153_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 减肥， 他 每天 都 跑步。",
        targetPinyin = "Wèile jiǎnféi, tā měitiān dōu pǎobù.",
        targetTranslation = "Demi menurunkan berat badan, dia lari setiap hari.",
        correctAnswer = "Demi menurunkan berat badan, dia lari setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "为了减肥，他每天都跑步。",
        options = listOf(
            "Demi menurunkan berat badan, dia lari setiap hari.",
            "Dia belakangan ini sedang diet.",
            "Besok sudah Malam Tahun Baru Imlek.",
            "Malam Imlek sekeluarga makan malam bersama."
        )
    ),

    Exercise(
        id = "u153_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Malam Imlek sekeluarga makan malam bersama.",
        targetHanzi = "除夕 夜 全家 一起 吃 年夜饭。",
        targetPinyin = "Chúxī yè quánjiā yìqǐ chī niányèfàn.",
        wordChips = listOf("夜:yè", "年夜饭。:niányèfàn.", "全家:quánjiā", "一起:yìqǐ", "除夕:Chúxī", "吃:chī"),
        correctAnswer = "除夕,夜,全家,一起,吃,年夜饭。",
        illustrationRes = 0,
        audioToSpeak = "除夕夜全家一起吃年夜饭。"
    ),

    Exercise(
        id = "u153_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi menurunkan berat badan, dia lari setiap hari.",
        targetHanzi = "为了 减肥， 他 每天 都 跑步。",
        targetPinyin = "Wèile jiǎnféi, tā měitiān dōu pǎobù.",
        wordChips = listOf("为了:Wèile", "跑步。:pǎobù.", "都:dōu", "他:tā", "减肥，:jiǎnféi,", "每天:měitiān"),
        correctAnswer = "为了,减肥，,他,每天,都,跑步。",
        audioToSpeak = "为了减肥，他每天都跑步。"
    )
)
