package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab67Stage3Part1Exercises = listOf(
    Exercise(
        id = "u67_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我打印。",
        targetPinyin = "Qǐng bāng wǒ dǎyìn.",
        targetTranslation = "Tolong bantu saya mencetak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮:bāng", "打印。:dǎyìn.", "请:Qǐng", "我:wǒ"),
        correctAnswer = "请,帮,我,打印。",
        audioToSpeak = "请帮我打印。"
    ),
    Exercise(
        id = "u67_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "打印机坏了。",
        targetPinyin = "Dǎyìnjī huài le.",
        targetTranslation = "Printernya rusak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坏:huài", "了。:le.", "打印机:Dǎyìnjī"),
        correctAnswer = "打印机,坏,了。",
        audioToSpeak = "打印机坏了。"
    ),
    Exercise(
        id = "u67_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我打印。",
        targetPinyin = "Qǐng bāng wǒ dǎyìn.",
        targetTranslation = "Tolong bantu saya mencetak.",
        sentenceWithBlank = "____ 帮 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "打印。:dǎyìn.", "帮:bāng", "我:wǒ"),
        correctAnswer = "请,打印。",
        audioToSpeak = "请帮我打印。"
    ),
    Exercise(
        id = "u67_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "打印机坏了。",
        targetPinyin = "Dǎyìnjī huài le.",
        targetTranslation = "Printernya rusak.",
        sentenceWithBlank = "____ 坏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("打印机:Dǎyìnjī", "了。:le.", "坏:huài", "帮:bāng"),
        correctAnswer = "打印机,了。",
        audioToSpeak = "打印机坏了。"
    ),
    Exercise(
        id = "u67_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打印",
        targetPinyin = "dǎyìn",
        targetTranslation = "Mencetak",
        correctAnswer = "Mencetak",
        audioToSpeak = "打印",
        pictureOptions = listOf(
            PictureOption("u67_s3_p1_opt1_1", "Mencetak", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u67_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u67_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u67_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打印机",
        targetPinyin = "dǎyìnjī",
        targetTranslation = "Mesin pencetak / printer",
        correctAnswer = "Mesin pencetak / printer",
        audioToSpeak = "打印机",
        pictureOptions = listOf(
            PictureOption("u67_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u67_s3_p1_opt2_1", "Mesin pencetak / printer", "", R.drawable.art_digi_internet, true),
            PictureOption("u67_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u67_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u67_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复印",
        targetPinyin = "fùyìn",
        targetTranslation = "Memfotokopi",
        correctAnswer = "Memfotokopi",
        audioToSpeak = "复印",
        pictureOptions = listOf(
            PictureOption("u67_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s3_p1_q3_pc1_opt2", "Memfotokopi", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u67_s3_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u67_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s3_p1_m3_1", "打印", "dǎyìn", "Mencetak"),
            MatchPairItem("u67_s3_p1_m3_2", "打印机", "dǎyìnjī", "Mesin pencetak / printer"),
            MatchPairItem("u67_s3_p1_m3_3", "复印", "fùyìn", "Memfotokopi")
        )
    ),

    Exercise(
        id = "u67_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencetak",
        sentenceWithBlank = "打印 (________)",
        targetHanzi = "打印",
        targetPinyin = "dǎyìn",
        correctAnswer = "dayin",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "打印"
    ),

    Exercise(
        id = "u67_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mesin pencetak / printer",
        sentenceWithBlank = "打印机 (________)",
        targetHanzi = "打印机",
        targetPinyin = "dǎyìnjī",
        correctAnswer = "dayinji",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "j", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "打印机"
    ),

    Exercise(
        id = "u67_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 打印。",
        targetPinyin = "Qǐng bāng wǒ dǎyìn.",
        targetTranslation = "Tolong bantu saya mencetak.",
        correctAnswer = "Tolong bantu saya mencetak.",
        audioToSpeak = "请帮我打印。",
        options = listOf(
            "Tolong bantu saya mencetak.",
            "Tolong simpan dokumen penting dengan baik.",
            "Printernya rusak.",
            "Tolong fotokopi dokumen ini dua rangkap."
        )
    ),

    Exercise(
        id = "u67_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "打印机 坏 了。",
        targetPinyin = "Dǎyìnjī huài le.",
        targetTranslation = "Printernya rusak.",
        correctAnswer = "Printernya rusak.",
        illustrationRes = 0,
        audioToSpeak = "打印机坏了。",
        options = listOf(
            "Printernya rusak.",
            "Malam ini saya harus lembur.",
            "Besok menyerahkan laporan.",
            "Tugas ini sangat penting, tolong kerjakan serius."
        )
    ),

    Exercise(
        id = "u67_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya mencetak.",
        targetHanzi = "请 帮 我 打印。",
        targetPinyin = "Qǐng bāng wǒ dǎyìn.",
        wordChips = listOf("帮:bāng", "打印。:dǎyìn.", "请:Qǐng", "我:wǒ"),
        correctAnswer = "请,帮,我,打印。",
        illustrationRes = 0,
        audioToSpeak = "请帮我打印。"
    ),

    Exercise(
        id = "u67_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Printernya rusak.",
        targetHanzi = "打印机 坏 了。",
        targetPinyin = "Dǎyìnjī huài le.",
        wordChips = listOf("坏:huài", "了。:le.", "打印机:Dǎyìnjī"),
        correctAnswer = "打印机,坏,了。",
        audioToSpeak = "打印机坏了。"
    )
)

val bab67Stage3Part2Exercises = listOf(
    Exercise(
        id = "u67_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打印机",
        targetPinyin = "dǎyìnjī",
        targetTranslation = "Mesin pencetak / printer",
        correctAnswer = "Mesin pencetak / printer",
        audioToSpeak = "打印机",
        pictureOptions = listOf(
            PictureOption("u67_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u67_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u67_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u67_s3_p2_opt1_1", "Mesin pencetak / printer", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u67_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复印",
        targetPinyin = "fùyìn",
        targetTranslation = "Memfotokopi",
        correctAnswer = "Memfotokopi",
        audioToSpeak = "复印",
        pictureOptions = listOf(
            PictureOption("u67_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u67_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u67_s3_p2_opt2_1", "Memfotokopi", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u67_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u67_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打印",
        targetPinyin = "dǎyìn",
        targetTranslation = "Mencetak",
        correctAnswer = "Mencetak",
        audioToSpeak = "打印",
        pictureOptions = listOf(
            PictureOption("u67_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u67_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u67_s3_p2_q3_pc1_opt3", "Mencetak", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u67_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s3_p2_m3_1", "打印", "dǎyìn", "Mencetak"),
            MatchPairItem("u67_s3_p2_m3_2", "打印机", "dǎyìnjī", "Mesin pencetak / printer"),
            MatchPairItem("u67_s3_p2_m3_3", "复印", "fùyìn", "Memfotokopi")
        )
    ),

    Exercise(
        id = "u67_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mesin pencetak / printer",
        sentenceWithBlank = "打印机 (________)",
        targetHanzi = "打印机",
        targetPinyin = "dǎyìnjī",
        correctAnswer = "dayinji",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "j", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "打印机"
    ),

    Exercise(
        id = "u67_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memfotokopi",
        sentenceWithBlank = "复印 (________)",
        targetHanzi = "复印",
        targetPinyin = "fùyìn",
        correctAnswer = "fuyin",
        keyboardKeys = listOf("f", "u", "y", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "复印"
    ),

    Exercise(
        id = "u67_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这份 文件 复印 两份。",
        targetPinyin = "Qǐng bǎ zhèfèn wénjiàn fùyìn liǎngfèn.",
        targetTranslation = "Tolong fotokopi dokumen ini dua rangkap.",
        correctAnswer = "Tolong fotokopi dokumen ini dua rangkap.",
        audioToSpeak = "请把这份文件复印两份。",
        options = listOf(
            "Tolong fotokopi dokumen ini dua rangkap.",
            "Tolong bantu saya mencetak.",
            "Printernya rusak.",
            "Printer kantor kehabisan kertas."
        )
    ),

    Exercise(
        id = "u67_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "办公室 的 打印机 没 纸 了。",
        targetPinyin = "Bàngōngshì de dǎyìnjī méi zhǐ le.",
        targetTranslation = "Printer kantor kehabisan kertas.",
        correctAnswer = "Printer kantor kehabisan kertas.",
        illustrationRes = 0,
        audioToSpeak = "办公室的打印机没纸了。",
        options = listOf(
            "Printer kantor kehabisan kertas.",
            "Besok menyerahkan laporan.",
            "Tugas ini sangat penting, tolong kerjakan serius.",
            "Dia setiap hari mengumpulkan tugas tepat waktu."
        )
    ),

    Exercise(
        id = "u67_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong fotokopi dokumen ini dua rangkap.",
        targetHanzi = "请 把 这份 文件 复印 两份。",
        targetPinyin = "Qǐng bǎ zhèfèn wénjiàn fùyìn liǎngfèn.",
        wordChips = listOf("把:bǎ", "复印:fùyìn", "请:Qǐng", "文件:wénjiàn", "两份。:liǎngfèn.", "这份:zhèfèn"),
        correctAnswer = "请,把,这份,文件,复印,两份。",
        illustrationRes = 0,
        audioToSpeak = "请把这份文件复印两份。"
    ),

    Exercise(
        id = "u67_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Printer kantor kehabisan kertas.",
        targetHanzi = "办公室 的 打印机 没 纸 了。",
        targetPinyin = "Bàngōngshì de dǎyìnjī méi zhǐ le.",
        wordChips = listOf("的:de", "打印机:dǎyìnjī", "办公室:Bàngōngshì", "纸:zhǐ", "了。:le.", "没:méi"),
        correctAnswer = "办公室,的,打印机,没,纸,了。",
        audioToSpeak = "办公室的打印机没纸了。"
    )
)
