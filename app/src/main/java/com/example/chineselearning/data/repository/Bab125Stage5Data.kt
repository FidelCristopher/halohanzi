package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage5Part1Exercises = listOf(
    Exercise(
        id = "u125_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请扫这个二维码。",
        targetPinyin = "Qǐng sǎo zhège èrwéimǎ.",
        targetTranslation = "Silakan pindai kode QR ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("二维码。:èrwéimǎ.", "请:Qǐng", "扫:sǎo", "这个:zhège"),
        correctAnswer = "请,扫,这个,二维码。",
        audioToSpeak = "请扫这个二维码。"
    ),
    Exercise(
        id = "u125_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请填一下表格。",
        targetPinyin = "Qǐng tián yí xià biǎogé.",
        targetTranslation = "Silakan isi formulir sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:yí", "下:xià", "填:tián", "表格。:biǎogé.", "请:Qǐng"),
        correctAnswer = "请,填,一,下,表格。",
        audioToSpeak = "请填一下表格。"
    ),
    Exercise(
        id = "u125_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请扫这个二维码。",
        targetPinyin = "Qǐng sǎo zhège èrwéimǎ.",
        targetTranslation = "Silakan pindai kode QR ini.",
        sentenceWithBlank = "____ 扫 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "二维码。:èrwéimǎ.", "扫:sǎo", "这个:zhège"),
        correctAnswer = "请,二维码。",
        audioToSpeak = "请扫这个二维码。"
    ),
    Exercise(
        id = "u125_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请填一下表格。",
        targetPinyin = "Qǐng tián yí xià biǎogé.",
        targetTranslation = "Silakan isi formulir sebentar.",
        sentenceWithBlank = "____ 填 一 下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "表格。:biǎogé.", "一:yí", "下:xià"),
        correctAnswer = "请,表格。",
        audioToSpeak = "请填一下表格。"
    ),
    Exercise(
        id = "u125_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开通",
        targetPinyin = "kāitōng",
        targetTranslation = "Mengaktifkan layanan",
        correctAnswer = "Mengaktifkan layanan",
        audioToSpeak = "开通",
        pictureOptions = listOf(
            PictureOption("u125_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u125_s5_p1_opt1_1", "Mengaktifkan layanan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u125_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u125_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二维码",
        targetPinyin = "èrwéimǎ",
        targetTranslation = "Kode QR",
        correctAnswer = "Kode QR",
        audioToSpeak = "二维码",
        pictureOptions = listOf(
            PictureOption("u125_s5_p1_opt2_1", "Kode QR", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u125_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u125_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u125_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u125_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "填",
        targetPinyin = "tián",
        targetTranslation = "Mengisi formulir",
        correctAnswer = "Mengisi formulir",
        audioToSpeak = "填",
        pictureOptions = listOf(
            PictureOption("u125_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u125_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u125_s5_p1_q3_pc1_opt3", "Mengisi formulir", "", R.drawable.art_edu_notebook, true),
            PictureOption("u125_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u125_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s5_p1_m3_1", "开通", "kāitōng", "Mengaktifkan layanan"),
            MatchPairItem("u125_s5_p1_m3_2", "二维码", "èrwéimǎ", "Kode QR"),
            MatchPairItem("u125_s5_p1_m3_3", "填", "tián", "Mengisi formulir")
        )
    ),

    Exercise(
        id = "u125_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengaktifkan layanan",
        sentenceWithBlank = "开通 (________)",
        targetHanzi = "开通",
        targetPinyin = "kāitōng",
        correctAnswer = "kaitong",
        keyboardKeys = listOf("k", "a", "i", "t", "o", "n", "g", "e", "u", "h", "s", "l"),
        audioToSpeak = "开通"
    ),

    Exercise(
        id = "u125_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kode QR",
        sentenceWithBlank = "二维码 (________)",
        targetHanzi = "二维码",
        targetPinyin = "èrwéimǎ",
        correctAnswer = "erweima",
        keyboardKeys = listOf("e", "r", "w", "i", "m", "a", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "二维码"
    ),

    Exercise(
        id = "u125_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 扫 这个 二维码。",
        targetPinyin = "Qǐng sǎo zhège èrwéimǎ.",
        targetTranslation = "Silakan pindai kode QR ini.",
        correctAnswer = "Silakan pindai kode QR ini.",
        audioToSpeak = "请扫这个二维码。",
        options = listOf(
            "Silakan pindai kode QR ini.",
            "Seluruh keluarga berbagi pekerjaan rumah bersama sangat menyenangkan.",
            "Kamu punya sebuah paket baru.",
            "Kemasan hadiah ini sangat indah."
        )
    ),

    Exercise(
        id = "u125_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 填 一 下 表格。",
        targetPinyin = "Qǐng tián yí xià biǎogé.",
        targetTranslation = "Silakan isi formulir sebentar.",
        correctAnswer = "Silakan isi formulir sebentar.",
        illustrationRes = 0,
        audioToSpeak = "请填一下表格。",
        options = listOf(
            "Silakan isi formulir sebentar.",
            "Di sini baru dibuka satu jalur kereta bawah tanah.",
            "Membayar dengan memindai kode QR di ponsel sangat praktis.",
            "Apakah biayanya termasuk sarapan?"
        )
    ),

    Exercise(
        id = "u125_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan pindai kode QR ini.",
        targetHanzi = "请 扫 这个 二维码。",
        targetPinyin = "Qǐng sǎo zhège èrwéimǎ.",
        wordChips = listOf("二维码。:èrwéimǎ.", "请:Qǐng", "扫:sǎo", "这个:zhège"),
        correctAnswer = "请,扫,这个,二维码。",
        illustrationRes = 0,
        audioToSpeak = "请扫这个二维码。"
    ),

    Exercise(
        id = "u125_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan isi formulir sebentar.",
        targetHanzi = "请 填 一 下 表格。",
        targetPinyin = "Qǐng tián yí xià biǎogé.",
        wordChips = listOf("一:yí", "下:xià", "填:tián", "表格。:biǎogé.", "请:Qǐng"),
        correctAnswer = "请,填,一,下,表格。",
        audioToSpeak = "请填一下表格。"
    )
)

val bab125Stage5Part2Exercises = listOf(
    Exercise(
        id = "u125_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二维码",
        targetPinyin = "èrwéimǎ",
        targetTranslation = "Kode QR",
        correctAnswer = "Kode QR",
        audioToSpeak = "二维码",
        pictureOptions = listOf(
            PictureOption("u125_s5_p2_opt1_1", "Kode QR", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u125_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u125_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u125_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "填",
        targetPinyin = "tián",
        targetTranslation = "Mengisi formulir",
        correctAnswer = "Mengisi formulir",
        audioToSpeak = "填",
        pictureOptions = listOf(
            PictureOption("u125_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u125_s5_p2_opt2_1", "Mengisi formulir", "", R.drawable.art_edu_notebook, true),
            PictureOption("u125_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u125_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u125_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开通",
        targetPinyin = "kāitōng",
        targetTranslation = "Mengaktifkan layanan",
        correctAnswer = "Mengaktifkan layanan",
        audioToSpeak = "开通",
        pictureOptions = listOf(
            PictureOption("u125_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s5_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u125_s5_p2_q3_pc1_opt1", "Mengaktifkan layanan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u125_s5_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u125_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s5_p2_m3_1", "开通", "kāitōng", "Mengaktifkan layanan"),
            MatchPairItem("u125_s5_p2_m3_2", "二维码", "èrwéimǎ", "Kode QR"),
            MatchPairItem("u125_s5_p2_m3_3", "填", "tián", "Mengisi formulir")
        )
    ),

    Exercise(
        id = "u125_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kode QR",
        sentenceWithBlank = "二维码 (________)",
        targetHanzi = "二维码",
        targetPinyin = "èrwéimǎ",
        correctAnswer = "erweima",
        keyboardKeys = listOf("e", "r", "w", "i", "m", "a", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "二维码"
    ),

    Exercise(
        id = "u125_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengisi formulir",
        sentenceWithBlank = "填 (________)",
        targetHanzi = "填",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "g", "h", "s", "l", "m"),
        audioToSpeak = "填"
    ),

    Exercise(
        id = "u125_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 新 开通了 一条 地铁 线。",
        targetPinyin = "Zhèlǐ xīn kāitōngle yìtiáo dìtiě xiàn.",
        targetTranslation = "Di sini baru dibuka satu jalur kereta bawah tanah.",
        correctAnswer = "Di sini baru dibuka satu jalur kereta bawah tanah.",
        audioToSpeak = "这里新开通了一条地铁线。",
        options = listOf(
            "Di sini baru dibuka satu jalur kereta bawah tanah.",
            "Kamu punya sebuah paket baru.",
            "Kemasan hadiah ini sangat indah.",
            "Sore ini saya pergi mengirim paket ini lewat pos."
        )
    ),

    Exercise(
        id = "u125_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手机 扫 二维码 付款 非常 方便。",
        targetPinyin = "Shǒujī sǎo èrwéimǎ fùkuǎn fēicháng fāngbiàn.",
        targetTranslation = "Membayar dengan memindai kode QR di ponsel sangat praktis.",
        correctAnswer = "Membayar dengan memindai kode QR di ponsel sangat praktis.",
        illustrationRes = 0,
        audioToSpeak = "手机扫二维码付款非常方便。",
        options = listOf(
            "Membayar dengan memindai kode QR di ponsel sangat praktis.",
            "Di sini baru dibuka satu jalur kereta bawah tanah.",
            "Apakah biayanya termasuk sarapan?",
            "Saya ingin menambahkan satu kalimat."
        )
    ),

    Exercise(
        id = "u125_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini baru dibuka satu jalur kereta bawah tanah.",
        targetHanzi = "这里 新 开通了 一条 地铁 线。",
        targetPinyin = "Zhèlǐ xīn kāitōngle yìtiáo dìtiě xiàn.",
        wordChips = listOf("线。:xiàn.", "一条:yìtiáo", "新:xīn", "地铁:dìtiě", "开通了:kāitōngle", "这里:Zhèlǐ"),
        correctAnswer = "这里,新,开通了,一条,地铁,线。",
        illustrationRes = 0,
        audioToSpeak = "这里新开通了一条地铁线。"
    ),

    Exercise(
        id = "u125_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membayar dengan memindai kode QR di ponsel sangat praktis.",
        targetHanzi = "手机 扫 二维码 付款 非常 方便。",
        targetPinyin = "Shǒujī sǎo èrwéimǎ fùkuǎn fēicháng fāngbiàn.",
        wordChips = listOf("扫:sǎo", "非常:fēicháng", "二维码:èrwéimǎ", "方便。:fāngbiàn.", "手机:Shǒujī", "付款:fùkuǎn"),
        correctAnswer = "手机,扫,二维码,付款,非常,方便。",
        audioToSpeak = "手机扫二维码付款非常方便。"
    )
)
