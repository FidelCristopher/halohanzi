package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage7Part1Exercises = listOf(
    Exercise(
        id = "u179_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥有驾照了。",
        targetPinyin = "Gēge yǒu jiàzhào le.",
        targetTranslation = "Kakak laki-laki sudah punya SIM.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "哥哥:Gēge", "驾照:jiàzhào", "了。:le."),
        correctAnswer = "哥哥,有,驾照,了。",
        audioToSpeak = "哥哥有驾照了。"
    ),
    Exercise(
        id = "u179_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们分别买了茶。",
        targetPinyin = "Tāmen fēnbié mǎi le chá.",
        targetTranslation = "Mereka masing-masing membeli teh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("分别:fēnbié", "了:le", "茶。:chá.", "他们:Tāmen", "买:mǎi"),
        correctAnswer = "他们,分别,买,了,茶。",
        audioToSpeak = "他们分别买了茶。"
    ),
    Exercise(
        id = "u179_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥有驾照了。",
        targetPinyin = "Gēge yǒu jiàzhào le.",
        targetTranslation = "Kakak laki-laki sudah punya SIM.",
        sentenceWithBlank = "____ 有 驾照 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "了。:le.", "有:yǒu", "驾照:jiàzhào"),
        correctAnswer = "哥哥,了。",
        audioToSpeak = "哥哥有驾照了。"
    ),
    Exercise(
        id = "u179_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们分别买了茶。",
        targetPinyin = "Tāmen fēnbié mǎi le chá.",
        targetTranslation = "Mereka masing-masing membeli teh.",
        sentenceWithBlank = "____ 分别 买 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "茶。:chá.", "分别:fēnbié", "了:le"),
        correctAnswer = "他们,茶。",
        audioToSpeak = "他们分别买了茶。"
    ),
    Exercise(
        id = "u179_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分别",
        targetPinyin = "fēnbié",
        targetTranslation = "masing-masing",
        correctAnswer = "masing-masing",
        audioToSpeak = "分别",
        pictureOptions = listOf(
            PictureOption("u179_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s7_p1_opt1_1", "masing-masing", "", R.drawable.art_time_clock, true),
            PictureOption("u179_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u179_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "驾照",
        targetPinyin = "jiàzhào",
        targetTranslation = "SIM (Surat Izin Mengemudi)",
        correctAnswer = "SIM (Surat Izin Mengemudi)",
        audioToSpeak = "驾照",
        pictureOptions = listOf(
            PictureOption("u179_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s7_p1_opt2_1", "SIM (Surat Izin Mengemudi)", "", R.drawable.art_work_clipboard, true),
            PictureOption("u179_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u179_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s7_p1_m3_1", "分别", "fēnbié", "masing-masing"),
            MatchPairItem("u179_s7_p1_m3_2", "驾照", "jiàzhào", "SIM (Surat Izin Mengemudi)")
        )
    ),

    Exercise(
        id = "u179_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masing-masing",
        sentenceWithBlank = "分别 (________)",
        targetHanzi = "分别",
        targetPinyin = "fēnbié",
        correctAnswer = "fenbie",
        keyboardKeys = listOf("f", "e", "n", "b", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分别"
    ),

    Exercise(
        id = "u179_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SIM (Surat Izin Mengemudi)",
        sentenceWithBlank = "驾照 (________)",
        targetHanzi = "驾照",
        targetPinyin = "jiàzhào",
        correctAnswer = "jiazhao",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "o", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "驾照"
    ),

    Exercise(
        id = "u179_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 有 驾照 了。",
        targetPinyin = "Gēge yǒu jiàzhào le.",
        targetTranslation = "Kakak laki-laki sudah punya SIM.",
        correctAnswer = "Kakak laki-laki sudah punya SIM.",
        audioToSpeak = "哥哥有驾照了。",
        options = listOf(
            "Kakak laki-laki sudah punya SIM.",
            "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
            "Pemandangan di sana amat sangat indah.",
            "Masakan ini lumayan enak."
        )
    ),

    Exercise(
        id = "u179_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 分别 买 了 茶。",
        targetPinyin = "Tāmen fēnbié mǎi le chá.",
        targetTranslation = "Mereka masing-masing membeli teh.",
        correctAnswer = "Mereka masing-masing membeli teh.",
        illustrationRes = 0,
        audioToSpeak = "他们分别买了茶。",
        options = listOf(
            "Mereka masing-masing membeli teh.",
            "Di antaranya dua buah apel berwarna merah.",
            "Kakak laki-laki sudah punya SIM.",
            "Tahun ini saya berencana mengikuti ujian SIM."
        )
    ),

    Exercise(
        id = "u179_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki sudah punya SIM.",
        targetHanzi = "哥哥 有 驾照 了。",
        targetPinyin = "Gēge yǒu jiàzhào le.",
        wordChips = listOf("有:yǒu", "哥哥:Gēge", "驾照:jiàzhào", "了。:le."),
        correctAnswer = "哥哥,有,驾照,了。",
        illustrationRes = 0,
        audioToSpeak = "哥哥有驾照了。"
    ),

    Exercise(
        id = "u179_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka masing-masing membeli teh.",
        targetHanzi = "他们 分别 买 了 茶。",
        targetPinyin = "Tāmen fēnbié mǎi le chá.",
        wordChips = listOf("分别:fēnbié", "了:le", "茶。:chá.", "他们:Tāmen", "买:mǎi"),
        correctAnswer = "他们,分别,买,了,茶。",
        audioToSpeak = "他们分别买了茶。"
    )
)

val bab179Stage7Part2Exercises = listOf(
    Exercise(
        id = "u179_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "驾照",
        targetPinyin = "jiàzhào",
        targetTranslation = "SIM (Surat Izin Mengemudi)",
        correctAnswer = "SIM (Surat Izin Mengemudi)",
        audioToSpeak = "驾照",
        pictureOptions = listOf(
            PictureOption("u179_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s7_p2_opt1_1", "SIM (Surat Izin Mengemudi)", "", R.drawable.art_work_clipboard, true),
            PictureOption("u179_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u179_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分别",
        targetPinyin = "fēnbié",
        targetTranslation = "masing-masing",
        correctAnswer = "masing-masing",
        audioToSpeak = "分别",
        pictureOptions = listOf(
            PictureOption("u179_s7_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s7_p2_q2_pc1_opt4", "masing-masing", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u179_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s7_p2_m2_1", "分别", "fēnbié", "masing-masing"),
            MatchPairItem("u179_s7_p2_m2_2", "驾照", "jiàzhào", "SIM (Surat Izin Mengemudi)")
        )
    ),

    Exercise(
        id = "u179_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SIM (Surat Izin Mengemudi)",
        sentenceWithBlank = "驾照 (________)",
        targetHanzi = "驾照",
        targetPinyin = "jiàzhào",
        correctAnswer = "jiazhao",
        keyboardKeys = listOf("j", "i", "a", "z", "h", "o", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "驾照"
    ),

    Exercise(
        id = "u179_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 今年 打算 去 考 驾照。",
        targetPinyin = "Wǒ jīnnián dǎsuàn qù kǎo jiàzhào.",
        targetTranslation = "Tahun ini saya berencana mengikuti ujian SIM.",
        correctAnswer = "Tahun ini saya berencana mengikuti ujian SIM.",
        audioToSpeak = "我今年打算去考驾照。",
        options = listOf(
            "Tahun ini saya berencana mengikuti ujian SIM.",
            "Pemandangan di sana amat sangat indah.",
            "Masakan ini lumayan enak.",
            "Bekerja berlebihan tidak baik untuk tubuh."
        )
    ),

    Exercise(
        id = "u179_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 两位 老师 分别 教 汉语。",
        targetPinyin = "Zhè liǎngwèi lǎoshī fēnbié jiāo Hànyǔ.",
        targetTranslation = "Kedua guru ini masing-masing mengajar bahasa Mandarin.",
        correctAnswer = "Kedua guru ini masing-masing mengajar bahasa Mandarin.",
        illustrationRes = 0,
        audioToSpeak = "这两位老师分别教汉语。",
        options = listOf(
            "Kedua guru ini masing-masing mengajar bahasa Mandarin.",
            "Kakak laki-laki sudah punya SIM.",
            "Mereka masing-masing membeli teh.",
            "Tahun ini saya berencana mengikuti ujian SIM."
        )
    ),

    Exercise(
        id = "u179_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tahun ini saya berencana mengikuti ujian SIM.",
        targetHanzi = "我 今年 打算 去 考 驾照。",
        targetPinyin = "Wǒ jīnnián dǎsuàn qù kǎo jiàzhào.",
        wordChips = listOf("今年:jīnnián", "我:Wǒ", "去:qù", "驾照。:jiàzhào.", "打算:dǎsuàn", "考:kǎo"),
        correctAnswer = "我,今年,打算,去,考,驾照。",
        illustrationRes = 0,
        audioToSpeak = "我今年打算去考驾照。"
    ),

    Exercise(
        id = "u179_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua guru ini masing-masing mengajar bahasa Mandarin.",
        targetHanzi = "这 两位 老师 分别 教 汉语。",
        targetPinyin = "Zhè liǎngwèi lǎoshī fēnbié jiāo Hànyǔ.",
        wordChips = listOf("这:Zhè", "教:jiāo", "两位:liǎngwèi", "老师:lǎoshī", "分别:fēnbié", "汉语。:Hànyǔ."),
        correctAnswer = "这,两位,老师,分别,教,汉语。",
        audioToSpeak = "这两位老师分别教汉语。"
    )
)
