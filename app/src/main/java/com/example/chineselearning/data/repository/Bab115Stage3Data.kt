package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage3Part1Exercises = listOf(
    Exercise(
        id = "u115_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这桌子长度两米。",
        targetPinyin = "Zhè zhuōzi chángdù liǎng mǐ.",
        targetTranslation = "Panjang meja ini dua meter.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("米。:mǐ.", "两:liǎng", "桌子:zhuōzi", "这:Zhè", "长度:chángdù"),
        correctAnswer = "这,桌子,长度,两,米。",
        audioToSpeak = "这桌子长度两米。"
    ),
    Exercise(
        id = "u115_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请量一下宽度。",
        targetPinyin = "Qǐng liáng yīxià kuāndù.",
        targetTranslation = "Tolong ukur lebarnya sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "量:liáng", "宽度。:kuāndù.", "一下:yīxià"),
        correctAnswer = "请,量,一下,宽度。",
        audioToSpeak = "请量一下宽度。"
    ),
    Exercise(
        id = "u115_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这桌子长度两米。",
        targetPinyin = "Zhè zhuōzi chángdù liǎng mǐ.",
        targetTranslation = "Panjang meja ini dua meter.",
        sentenceWithBlank = "____ 桌子 长度 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "米。:mǐ.", "两:liǎng", "桌子:zhuōzi"),
        correctAnswer = "这,米。",
        audioToSpeak = "这桌子长度两米。"
    ),
    Exercise(
        id = "u115_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请量一下宽度。",
        targetPinyin = "Qǐng liáng yīxià kuāndù.",
        targetTranslation = "Tolong ukur lebarnya sebentar.",
        sentenceWithBlank = "____ 量 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "宽度。:kuāndù.", "量:liáng", "一下:yīxià"),
        correctAnswer = "请,宽度。",
        audioToSpeak = "请量一下宽度。"
    ),
    Exercise(
        id = "u115_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长度",
        targetPinyin = "chángdù",
        targetTranslation = "Ukuran panjang",
        correctAnswer = "Ukuran panjang",
        audioToSpeak = "长度",
        pictureOptions = listOf(
            PictureOption("u115_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u115_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u115_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u115_s3_p1_opt1_1", "Ukuran panjang", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u115_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宽度",
        targetPinyin = "kuāndù",
        targetTranslation = "Ukuran lebar",
        correctAnswer = "Ukuran lebar",
        audioToSpeak = "宽度",
        pictureOptions = listOf(
            PictureOption("u115_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u115_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s3_p1_opt2_1", "Ukuran lebar", "", R.drawable.art_body_height, true),
            PictureOption("u115_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u115_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s3_p1_m3_1", "长度", "chángdù", "Ukuran panjang"),
            MatchPairItem("u115_s3_p1_m3_2", "宽度", "kuāndù", "Ukuran lebar")
        )
    ),

    Exercise(
        id = "u115_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ukuran panjang",
        sentenceWithBlank = "长度 (________)",
        targetHanzi = "长度",
        targetPinyin = "chángdù",
        correctAnswer = "changdu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "d", "u", "e", "i", "o", "s", "t"),
        audioToSpeak = "长度"
    ),

    Exercise(
        id = "u115_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ukuran lebar",
        sentenceWithBlank = "宽度 (________)",
        targetHanzi = "宽度",
        targetPinyin = "kuāndù",
        correctAnswer = "kuandu",
        keyboardKeys = listOf("k", "u", "a", "n", "d", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "宽度"
    ),

    Exercise(
        id = "u115_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 桌子 长度 两 米。",
        targetPinyin = "Zhè zhuōzi chángdù liǎng mǐ.",
        targetTranslation = "Panjang meja ini dua meter.",
        correctAnswer = "Panjang meja ini dua meter.",
        audioToSpeak = "这桌子长度两米。",
        options = listOf(
            "Panjang meja ini dua meter.",
            "Saat ujian jagalah sikap mental yang santai.",
            "Tolong ukur lebarnya sebentar.",
            "Lebar jalan ini cukup untuk dua mobil."
        )
    ),

    Exercise(
        id = "u115_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 量 一下 宽度。",
        targetPinyin = "Qǐng liáng yīxià kuāndù.",
        targetTranslation = "Tolong ukur lebarnya sebentar.",
        correctAnswer = "Tolong ukur lebarnya sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请量一下宽度。",
        options = listOf(
            "Tolong ukur lebarnya sebentar.",
            "Cepat hentikan dia!",
            "Pendarahannya sudah berhenti.",
            "Siapa pun tidak bisa menghalangiku belajar."
        )
    ),

    Exercise(
        id = "u115_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Panjang meja ini dua meter.",
        targetHanzi = "这 桌子 长度 两 米。",
        targetPinyin = "Zhè zhuōzi chángdù liǎng mǐ.",
        wordChips = listOf("米。:mǐ.", "两:liǎng", "桌子:zhuōzi", "这:Zhè", "长度:chángdù"),
        correctAnswer = "这,桌子,长度,两,米。",
        illustrationRes = 0,
        audioToSpeak = "这桌子长度两米。"
    ),

    Exercise(
        id = "u115_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong ukur lebarnya sebentar.",
        targetHanzi = "请 量 一下 宽度。",
        targetPinyin = "Qǐng liáng yīxià kuāndù.",
        wordChips = listOf("请:Qǐng", "量:liáng", "宽度。:kuāndù.", "一下:yīxià"),
        correctAnswer = "请,量,一下,宽度。",
        audioToSpeak = "请量一下宽度。"
    )
)

val bab115Stage3Part2Exercises = listOf(
    Exercise(
        id = "u115_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宽度",
        targetPinyin = "kuāndù",
        targetTranslation = "Ukuran lebar",
        correctAnswer = "Ukuran lebar",
        audioToSpeak = "宽度",
        pictureOptions = listOf(
            PictureOption("u115_s3_p2_opt1_1", "Ukuran lebar", "", R.drawable.art_body_height, true),
            PictureOption("u115_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u115_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u115_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u115_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长度",
        targetPinyin = "chángdù",
        targetTranslation = "Ukuran panjang",
        correctAnswer = "Ukuran panjang",
        audioToSpeak = "长度",
        pictureOptions = listOf(
            PictureOption("u115_s3_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u115_s3_p2_q2_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u115_s3_p2_q2_pc1_opt3", "Ukuran panjang", "", R.drawable.art_body_height, true),
            PictureOption("u115_s3_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u115_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s3_p2_m2_1", "长度", "chángdù", "Ukuran panjang"),
            MatchPairItem("u115_s3_p2_m2_2", "宽度", "kuāndù", "Ukuran lebar")
        )
    ),

    Exercise(
        id = "u115_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ukuran lebar",
        sentenceWithBlank = "宽度 (________)",
        targetHanzi = "宽度",
        targetPinyin = "kuāndù",
        correctAnswer = "kuandu",
        keyboardKeys = listOf("k", "u", "a", "n", "d", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "宽度"
    ),

    Exercise(
        id = "u115_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条路 的 宽度 够 两辆 车。",
        targetPinyin = "Zhètiáolù de kuāndù gòu liǎngliàng chē.",
        targetTranslation = "Lebar jalan ini cukup untuk dua mobil.",
        correctAnswer = "Lebar jalan ini cukup untuk dua mobil.",
        audioToSpeak = "这条路的宽度够两辆车。",
        options = listOf(
            "Lebar jalan ini cukup untuk dua mobil.",
            "Panjang meja ini dua meter.",
            "Tolong ukur lebarnya sebentar.",
            "Saat membeli celana harus melihat panjangnya."
        )
    ),

    Exercise(
        id = "u115_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买 裤子 时 要 看 长度。",
        targetPinyin = "Mǎi kùzi shí yào kàn chángdù.",
        targetTranslation = "Saat membeli celana harus melihat panjangnya.",
        correctAnswer = "Saat membeli celana harus melihat panjangnya.",
        illustrationRes = 0,
        audioToSpeak = "买裤子时要看长度。",
        options = listOf(
            "Saat membeli celana harus melihat panjangnya.",
            "Pendarahannya sudah berhenti.",
            "Siapa pun tidak bisa menghalangiku belajar.",
            "Setelah minum obat, rasa sakitnya pun berhenti."
        )
    ),

    Exercise(
        id = "u115_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lebar jalan ini cukup untuk dua mobil.",
        targetHanzi = "这条路 的 宽度 够 两辆 车。",
        targetPinyin = "Zhètiáolù de kuāndù gòu liǎngliàng chē.",
        wordChips = listOf("车。:chē.", "两辆:liǎngliàng", "的:de", "够:gòu", "这条路:Zhètiáolù", "宽度:kuāndù"),
        correctAnswer = "这条路,的,宽度,够,两辆,车。",
        illustrationRes = 0,
        audioToSpeak = "这条路的宽度够两辆车。"
    ),

    Exercise(
        id = "u115_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat membeli celana harus melihat panjangnya.",
        targetHanzi = "买 裤子 时 要 看 长度。",
        targetPinyin = "Mǎi kùzi shí yào kàn chángdù.",
        wordChips = listOf("时:shí", "长度。:chángdù.", "看:kàn", "要:yào", "买:Mǎi", "裤子:kùzi"),
        correctAnswer = "买,裤子,时,要,看,长度。",
        audioToSpeak = "买裤子时要看长度。"
    )
)
