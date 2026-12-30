package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage3Part1Exercises = listOf(
    Exercise(
        id = "u125_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我需要一套工具。",
        targetPinyin = "Wǒ xūyào yí tào gōngjù.",
        targetTranslation = "Saya memerlukan satu set perkakas.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "套:tào", "需要:xūyào", "一:yí", "工具。:gōngjù."),
        correctAnswer = "我,需要,一,套,工具。",
        audioToSpeak = "我需要一套工具。"
    ),
    Exercise(
        id = "u125_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我帮妈妈做家务。",
        targetPinyin = "Zhōumò wǒbāng māma zuò jiāwù.",
        targetTranslation = "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("妈妈:māma", "我帮:wǒbāng", "家务。:jiāwù.", "周末:Zhōumò", "做:zuò"),
        correctAnswer = "周末,我帮,妈妈,做,家务。",
        audioToSpeak = "周末我帮妈妈做家务。"
    ),
    Exercise(
        id = "u125_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我需要一套工具。",
        targetPinyin = "Wǒ xūyào yí tào gōngjù.",
        targetTranslation = "Saya memerlukan satu set perkakas.",
        sentenceWithBlank = "____ 需要 一 套 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "工具。:gōngjù.", "套:tào", "需要:xūyào"),
        correctAnswer = "我,工具。",
        audioToSpeak = "我需要一套工具。"
    ),
    Exercise(
        id = "u125_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我帮妈妈做家务。",
        targetPinyin = "Zhōumò wǒbāng māma zuò jiāwù.",
        targetTranslation = "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
        sentenceWithBlank = "____ 我帮 妈妈 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "家务。:jiāwù.", "妈妈:māma", "我帮:wǒbāng"),
        correctAnswer = "周末,家务。",
        audioToSpeak = "周末我帮妈妈做家务。"
    ),
    Exercise(
        id = "u125_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工具",
        targetPinyin = "gōngjù",
        targetTranslation = "Alat / perkakas",
        correctAnswer = "Alat / perkakas",
        audioToSpeak = "工具",
        pictureOptions = listOf(
            PictureOption("u125_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u125_s3_p1_opt1_1", "Alat / perkakas", "", R.drawable.art_fam_home, true),
            PictureOption("u125_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u125_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u125_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家务",
        targetPinyin = "jiāwù",
        targetTranslation = "Pekerjaan rumah tangga",
        correctAnswer = "Pekerjaan rumah tangga",
        audioToSpeak = "家务",
        pictureOptions = listOf(
            PictureOption("u125_s3_p1_opt2_1", "Pekerjaan rumah tangga", "", R.drawable.art_fam_home, true),
            PictureOption("u125_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u125_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u125_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s3_p1_m3_1", "工具", "gōngjù", "Alat / perkakas"),
            MatchPairItem("u125_s3_p1_m3_2", "家务", "jiāwù", "Pekerjaan rumah tangga")
        )
    ),

    Exercise(
        id = "u125_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Alat / perkakas",
        sentenceWithBlank = "工具 (________)",
        targetHanzi = "工具",
        targetPinyin = "gōngjù",
        correctAnswer = "gongju",
        keyboardKeys = listOf("g", "o", "n", "j", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "工具"
    ),

    Exercise(
        id = "u125_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pekerjaan rumah tangga",
        sentenceWithBlank = "家务 (________)",
        targetHanzi = "家务",
        targetPinyin = "jiāwù",
        correctAnswer = "jiawu",
        keyboardKeys = listOf("j", "i", "a", "w", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "家务"
    ),

    Exercise(
        id = "u125_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 需要 一 套 工具。",
        targetPinyin = "Wǒ xūyào yí tào gōngjù.",
        targetTranslation = "Saya memerlukan satu set perkakas.",
        correctAnswer = "Saya memerlukan satu set perkakas.",
        audioToSpeak = "我需要一套工具。",
        options = listOf(
            "Saya memerlukan satu set perkakas.",
            "Tolong periksa apakah jendela sudah terkunci dengan baik?",
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
            "Ayah memperbaiki kursi yang rusak dengan perkakas."
        )
    ),

    Exercise(
        id = "u125_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我帮 妈妈 做 家务。",
        targetPinyin = "Zhōumò wǒbāng māma zuò jiāwù.",
        targetTranslation = "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
        correctAnswer = "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
        illustrationRes = 0,
        audioToSpeak = "周末我帮妈妈做家务。",
        options = listOf(
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
            "Kamu punya sebuah paket baru.",
            "Kemasan hadiah ini sangat indah.",
            "Sore ini saya pergi mengirim paket ini lewat pos."
        )
    ),

    Exercise(
        id = "u125_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya memerlukan satu set perkakas.",
        targetHanzi = "我 需要 一 套 工具。",
        targetPinyin = "Wǒ xūyào yí tào gōngjù.",
        wordChips = listOf("我:Wǒ", "套:tào", "需要:xūyào", "一:yí", "工具。:gōngjù."),
        correctAnswer = "我,需要,一,套,工具。",
        illustrationRes = 0,
        audioToSpeak = "我需要一套工具。"
    ),

    Exercise(
        id = "u125_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
        targetHanzi = "周末 我帮 妈妈 做 家务。",
        targetPinyin = "Zhōumò wǒbāng māma zuò jiāwù.",
        wordChips = listOf("妈妈:māma", "我帮:wǒbāng", "家务。:jiāwù.", "周末:Zhōumò", "做:zuò"),
        correctAnswer = "周末,我帮,妈妈,做,家务。",
        audioToSpeak = "周末我帮妈妈做家务。"
    )
)

val bab125Stage3Part2Exercises = listOf(
    Exercise(
        id = "u125_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家务",
        targetPinyin = "jiāwù",
        targetTranslation = "Pekerjaan rumah tangga",
        correctAnswer = "Pekerjaan rumah tangga",
        audioToSpeak = "家务",
        pictureOptions = listOf(
            PictureOption("u125_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u125_s3_p2_opt1_1", "Pekerjaan rumah tangga", "", R.drawable.art_fam_home, true),
            PictureOption("u125_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u125_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工具",
        targetPinyin = "gōngjù",
        targetTranslation = "Alat / perkakas",
        correctAnswer = "Alat / perkakas",
        audioToSpeak = "工具",
        pictureOptions = listOf(
            PictureOption("u125_s3_p2_q2_pc1_opt2", "Alat / perkakas", "", R.drawable.art_fam_home, true),
            PictureOption("u125_s3_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u125_s3_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u125_s3_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u125_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s3_p2_m2_1", "工具", "gōngjù", "Alat / perkakas"),
            MatchPairItem("u125_s3_p2_m2_2", "家务", "jiāwù", "Pekerjaan rumah tangga")
        )
    ),

    Exercise(
        id = "u125_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pekerjaan rumah tangga",
        sentenceWithBlank = "家务 (________)",
        targetHanzi = "家务",
        targetPinyin = "jiāwù",
        correctAnswer = "jiawu",
        keyboardKeys = listOf("j", "i", "a", "w", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "家务"
    ),

    Exercise(
        id = "u125_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 用 工具 修好了 坏 椅子。",
        targetPinyin = "Bàba yòng gōngjù xiūhǎole huài yǐzi.",
        targetTranslation = "Ayah memperbaiki kursi yang rusak dengan perkakas.",
        correctAnswer = "Ayah memperbaiki kursi yang rusak dengan perkakas.",
        audioToSpeak = "爸爸用工具修好了坏椅子。",
        options = listOf(
            "Ayah memperbaiki kursi yang rusak dengan perkakas.",
            "Saya memerlukan satu set perkakas.",
            "Akhir pekan saya membantu ibu mengerjakan pekerjaan rumah.",
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan."
        )
    ),

    Exercise(
        id = "u125_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "全家人 一起 分担 家务 很 快乐。",
        targetPinyin = "Quánjiārén yìqǐ fēndān jiāwù hěn kuàilè.",
        targetTranslation = "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
        correctAnswer = "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
        illustrationRes = 0,
        audioToSpeak = "全家人一起分担家务很快乐。",
        options = listOf(
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
            "Kemasan hadiah ini sangat indah.",
            "Sore ini saya pergi mengirim paket ini lewat pos.",
            "Pegawai toko mengemas kue dengan sangat teliti."
        )
    ),

    Exercise(
        id = "u125_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah memperbaiki kursi yang rusak dengan perkakas.",
        targetHanzi = "爸爸 用 工具 修好了 坏 椅子。",
        targetPinyin = "Bàba yòng gōngjù xiūhǎole huài yǐzi.",
        wordChips = listOf("修好了:xiūhǎole", "爸爸:Bàba", "坏:huài", "工具:gōngjù", "椅子。:yǐzi.", "用:yòng"),
        correctAnswer = "爸爸,用,工具,修好了,坏,椅子。",
        illustrationRes = 0,
        audioToSpeak = "爸爸用工具修好了坏椅子。"
    ),

    Exercise(
        id = "u125_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
        targetHanzi = "全家人 一起 分担 家务 很 快乐。",
        targetPinyin = "Quánjiārén yìqǐ fēndān jiāwù hěn kuàilè.",
        wordChips = listOf("全家人:Quánjiārén", "快乐。:kuàilè.", "一起:yìqǐ", "很:hěn", "家务:jiāwù", "分担:fēndān"),
        correctAnswer = "全家人,一起,分担,家务,很,快乐。",
        audioToSpeak = "全家人一起分担家务很快乐。"
    )
)
