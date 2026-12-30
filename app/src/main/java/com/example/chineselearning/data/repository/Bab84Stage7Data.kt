package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage7Part1Exercises = listOf(
    Exercise(
        id = "u84_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这种现象很普遍。",
        targetPinyin = "Zhèzhǒng xiànxiàng hěn pǔbiàn.",
        targetTranslation = "Fenomena seperti ini sangat umum.",
        dialogueSpeakerText = "这里需要大量的水。",
        dialogueSpeakerPinyin = "Zhèlǐ xūyào dàliàng de shuǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("现象:xiànxiàng", "这种:Zhèzhǒng", "很:hěn", "普遍。:pǔbiàn."),
        correctAnswer = "这种,现象,很,普遍。",
        audioToSpeak = "这种现象很普遍。"
    ),
    Exercise(
        id = "u84_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里需要大量的水。",
        targetPinyin = "Zhèlǐ xūyào dàliàng de shuǐ.",
        targetTranslation = "Di sini memerlukan air dalam jumlah besar.",
        dialogueSpeakerText = "这种现象很普遍。",
        dialogueSpeakerPinyin = "Zhèzhǒng xiànxiàng hěn pǔbiàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("需要:xūyào", "大量:dàliàng", "这里:Zhèlǐ", "水。:shuǐ.", "的:de"),
        correctAnswer = "这里,需要,大量,的,水。",
        audioToSpeak = "这里需要大量的水。"
    ),
    Exercise(
        id = "u84_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这种现象很普遍。",
        targetPinyin = "Zhèzhǒng xiànxiàng hěn pǔbiàn.",
        targetTranslation = "Fenomena seperti ini sangat umum.",
        sentenceWithBlank = "____ 现象 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这种:Zhèzhǒng", "普遍。:pǔbiàn.", "现象:xiànxiàng", "很:hěn"),
        correctAnswer = "这种,普遍。",
        audioToSpeak = "这种现象很普遍。"
    ),
    Exercise(
        id = "u84_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里需要大量的水。",
        targetPinyin = "Zhèlǐ xūyào dàliàng de shuǐ.",
        targetTranslation = "Di sini memerlukan air dalam jumlah besar.",
        sentenceWithBlank = "____ 需要 大量 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "水。:shuǐ.", "需要:xūyào", "大量:dàliàng"),
        correctAnswer = "这里,水。",
        audioToSpeak = "这里需要大量的水。"
    ),
    Exercise(
        id = "u84_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大量",
        targetPinyin = "dàliàng",
        targetTranslation = "Jumlah besar",
        correctAnswer = "Jumlah besar",
        audioToSpeak = "大量",
        pictureOptions = listOf(
            PictureOption("u84_s7_p1_opt1_1", "Jumlah besar", "", R.drawable.art_body_height, true),
            PictureOption("u84_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u84_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普遍",
        targetPinyin = "pǔbiàn",
        targetTranslation = "Umum / meluas",
        correctAnswer = "Umum / meluas",
        audioToSpeak = "普遍",
        pictureOptions = listOf(
            PictureOption("u84_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u84_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u84_s7_p1_opt2_1", "Umum / meluas", "", R.drawable.art_work_clipboard, true),
            PictureOption("u84_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u84_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s7_p1_m3_1", "大量", "dàliàng", "Jumlah besar"),
            MatchPairItem("u84_s7_p1_m3_2", "普遍", "pǔbiàn", "Umum / meluas")
        )
    ),

    Exercise(
        id = "u84_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jumlah besar",
        sentenceWithBlank = "大量 (________)",
        targetHanzi = "大量",
        targetPinyin = "dàliàng",
        correctAnswer = "daliang",
        keyboardKeys = listOf("d", "a", "l", "i", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "大量"
    ),

    Exercise(
        id = "u84_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Umum / meluas",
        sentenceWithBlank = "普遍 (________)",
        targetHanzi = "普遍",
        targetPinyin = "pǔbiàn",
        correctAnswer = "pubian",
        keyboardKeys = listOf("p", "u", "b", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "普遍"
    ),

    Exercise(
        id = "u84_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 现象 很 普遍。",
        targetPinyin = "Zhèzhǒng xiànxiàng hěn pǔbiàn.",
        targetTranslation = "Fenomena seperti ini sangat umum.",
        correctAnswer = "Fenomena seperti ini sangat umum.",
        audioToSpeak = "这种现象很普遍。",
        options = listOf(
            "Fenomena seperti ini sangat umum.",
            "Kita bertemu di bagian pintu masuk bioskop.",
            "Saya menyewa sebuah rumah.",
            "Pemilik rumah sangat baik kepada kami."
        )
    ),

    Exercise(
        id = "u84_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 需要 大量 的 水。",
        targetPinyin = "Zhèlǐ xūyào dàliàng de shuǐ.",
        targetTranslation = "Di sini memerlukan air dalam jumlah besar.",
        correctAnswer = "Di sini memerlukan air dalam jumlah besar.",
        illustrationRes = 0,
        audioToSpeak = "这里需要大量的水。",
        options = listOf(
            "Di sini memerlukan air dalam jumlah besar.",
            "Setiap tanggal satu tiap bulan saya selalu membayar uang sewa rumah.",
            "Fenomena seperti ini sangat umum.",
            "Sekarang membayar dengan ponsel sangat umum."
        )
    ),

    Exercise(
        id = "u84_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fenomena seperti ini sangat umum.",
        targetHanzi = "这种 现象 很 普遍。",
        targetPinyin = "Zhèzhǒng xiànxiàng hěn pǔbiàn.",
        wordChips = listOf("现象:xiànxiàng", "这种:Zhèzhǒng", "很:hěn", "普遍。:pǔbiàn."),
        correctAnswer = "这种,现象,很,普遍。",
        illustrationRes = 0,
        audioToSpeak = "这种现象很普遍。"
    ),

    Exercise(
        id = "u84_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini memerlukan air dalam jumlah besar.",
        targetHanzi = "这里 需要 大量 的 水。",
        targetPinyin = "Zhèlǐ xūyào dàliàng de shuǐ.",
        wordChips = listOf("需要:xūyào", "大量:dàliàng", "这里:Zhèlǐ", "水。:shuǐ.", "的:de"),
        correctAnswer = "这里,需要,大量,的,水。",
        audioToSpeak = "这里需要大量的水。"
    )
)

val bab84Stage7Part2Exercises = listOf(
    Exercise(
        id = "u84_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普遍",
        targetPinyin = "pǔbiàn",
        targetTranslation = "Umum / meluas",
        correctAnswer = "Umum / meluas",
        audioToSpeak = "普遍",
        pictureOptions = listOf(
            PictureOption("u84_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u84_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s7_p2_opt1_1", "Umum / meluas", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u84_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大量",
        targetPinyin = "dàliàng",
        targetTranslation = "Jumlah besar",
        correctAnswer = "Jumlah besar",
        audioToSpeak = "大量",
        pictureOptions = listOf(
            PictureOption("u84_s7_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s7_p2_q2_pc1_opt3", "Jumlah besar", "", R.drawable.art_body_height, true),
            PictureOption("u84_s7_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u84_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u84_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s7_p2_m2_1", "大量", "dàliàng", "Jumlah besar"),
            MatchPairItem("u84_s7_p2_m2_2", "普遍", "pǔbiàn", "Umum / meluas")
        )
    ),

    Exercise(
        id = "u84_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Umum / meluas",
        sentenceWithBlank = "普遍 (________)",
        targetHanzi = "普遍",
        targetPinyin = "pǔbiàn",
        correctAnswer = "pubian",
        keyboardKeys = listOf("p", "u", "b", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "普遍"
    ),

    Exercise(
        id = "u84_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 用 手机 付款 非常 普遍。",
        targetPinyin = "Xiànzài yòng shǒujī fùkuǎn fēicháng pǔbiàn.",
        targetTranslation = "Sekarang membayar dengan ponsel sangat umum.",
        correctAnswer = "Sekarang membayar dengan ponsel sangat umum.",
        audioToSpeak = "现在用手机付款非常普遍。",
        options = listOf(
            "Sekarang membayar dengan ponsel sangat umum.",
            "Saya menyewa sebuah rumah.",
            "Pemilik rumah sangat baik kepada kami.",
            "Dia punya sebuah kamar rumah yang akan disewakan."
        )
    ),

    Exercise(
        id = "u84_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学 语言 要 读 大量 书。",
        targetPinyin = "Xué yǔyán yào dú dàliàng shū.",
        targetTranslation = "Belajar bahasa perlu membaca buku dalam jumlah besar.",
        correctAnswer = "Belajar bahasa perlu membaca buku dalam jumlah besar.",
        illustrationRes = 0,
        audioToSpeak = "学语言要读大量书。",
        options = listOf(
            "Belajar bahasa perlu membaca buku dalam jumlah besar.",
            "Fenomena seperti ini sangat umum.",
            "Di sini memerlukan air dalam jumlah besar.",
            "Sekarang membayar dengan ponsel sangat umum."
        )
    ),

    Exercise(
        id = "u84_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang membayar dengan ponsel sangat umum.",
        targetHanzi = "现在 用 手机 付款 非常 普遍。",
        targetPinyin = "Xiànzài yòng shǒujī fùkuǎn fēicháng pǔbiàn.",
        wordChips = listOf("普遍。:pǔbiàn.", "付款:fùkuǎn", "用:yòng", "现在:Xiànzài", "手机:shǒujī", "非常:fēicháng"),
        correctAnswer = "现在,用,手机,付款,非常,普遍。",
        illustrationRes = 0,
        audioToSpeak = "现在用手机付款非常普遍。"
    ),

    Exercise(
        id = "u84_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar bahasa perlu membaca buku dalam jumlah besar.",
        targetHanzi = "学 语言 要 读 大量 书。",
        targetPinyin = "Xué yǔyán yào dú dàliàng shū.",
        wordChips = listOf("读:dú", "要:yào", "学:Xué", "书。:shū.", "大量:dàliàng", "语言:yǔyán"),
        correctAnswer = "学,语言,要,读,大量,书。",
        audioToSpeak = "学语言要读大量书。"
    )
)
