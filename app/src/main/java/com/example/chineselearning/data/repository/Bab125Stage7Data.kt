package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab125Stage7Part1Exercises = listOf(
    Exercise(
        id = "u125_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她拥有幸福的家庭。",
        targetPinyin = "Tā yōngyǒu xìngfú de jiātíng.",
        targetTranslation = "Dia memiliki keluarga yang bahagia.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("拥有:yōngyǒu", "的:de", "她:Tā", "家庭。:jiātíng.", "幸福:xìngfú"),
        correctAnswer = "她,拥有,幸福,的,家庭。",
        audioToSpeak = "她拥有幸福的家庭。"
    ),
    Exercise(
        id = "u125_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事与我无关。",
        targetPinyin = "Zhèjiàn shì yǔ wǒ wúguān.",
        targetTranslation = "Masalah ini tidak ada hubungannya dengan saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这件:Zhèjiàn", "事:shì", "与:yǔ", "无关。:wúguān.", "我:wǒ"),
        correctAnswer = "这件,事,与,我,无关。",
        audioToSpeak = "这件事与我无关。"
    ),
    Exercise(
        id = "u125_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她拥有幸福的家庭。",
        targetPinyin = "Tā yōngyǒu xìngfú de jiātíng.",
        targetTranslation = "Dia memiliki keluarga yang bahagia.",
        sentenceWithBlank = "____ 拥有 幸福 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "家庭。:jiātíng.", "拥有:yōngyǒu", "的:de"),
        correctAnswer = "她,家庭。",
        audioToSpeak = "她拥有幸福的家庭。"
    ),
    Exercise(
        id = "u125_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事与我无关。",
        targetPinyin = "Zhèjiàn shì yǔ wǒ wúguān.",
        targetTranslation = "Masalah ini tidak ada hubungannya dengan saya.",
        sentenceWithBlank = "____ 事 与 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件:Zhèjiàn", "无关。:wúguān.", "事:shì", "与:yǔ"),
        correctAnswer = "这件,无关。",
        audioToSpeak = "这件事与我无关。"
    ),
    Exercise(
        id = "u125_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥有",
        targetPinyin = "yōngyǒu",
        targetTranslation = "Memiliki",
        correctAnswer = "Memiliki",
        audioToSpeak = "拥有",
        pictureOptions = listOf(
            PictureOption("u125_s7_p1_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u125_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u125_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s7_p1_opt1_1", "Memiliki", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u125_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "穷",
        targetPinyin = "qióng",
        targetTranslation = "Miskin",
        correctAnswer = "Miskin",
        audioToSpeak = "穷",
        pictureOptions = listOf(
            PictureOption("u125_s7_p1_opt2_1", "Miskin", "", R.drawable.art_yuan_currency, true),
            PictureOption("u125_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u125_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u125_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u125_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无关",
        targetPinyin = "wúguān",
        targetTranslation = "Tidak berhubungan",
        correctAnswer = "Tidak berhubungan",
        audioToSpeak = "无关",
        pictureOptions = listOf(
            PictureOption("u125_s7_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u125_s7_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u125_s7_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s7_p1_q3_pc1_opt3", "Tidak berhubungan", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u125_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s7_p1_m3_1", "拥有", "yōngyǒu", "Memiliki"),
            MatchPairItem("u125_s7_p1_m3_2", "穷", "qióng", "Miskin"),
            MatchPairItem("u125_s7_p1_m3_3", "无关", "wúguān", "Tidak berhubungan")
        )
    ),

    Exercise(
        id = "u125_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memiliki",
        sentenceWithBlank = "拥有 (________)",
        targetHanzi = "拥有",
        targetPinyin = "yōngyǒu",
        correctAnswer = "yongyou",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "拥有"
    ),

    Exercise(
        id = "u125_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Miskin",
        sentenceWithBlank = "穷 (________)",
        targetHanzi = "穷",
        targetPinyin = "qióng",
        correctAnswer = "qiong",
        keyboardKeys = listOf("q", "i", "o", "n", "g", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "穷"
    ),

    Exercise(
        id = "u125_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 拥有 幸福 的 家庭。",
        targetPinyin = "Tā yōngyǒu xìngfú de jiātíng.",
        targetTranslation = "Dia memiliki keluarga yang bahagia.",
        correctAnswer = "Dia memiliki keluarga yang bahagia.",
        audioToSpeak = "她拥有幸福的家庭。",
        options = listOf(
            "Dia memiliki keluarga yang bahagia.",
            "Pegawai toko mengemas kue dengan sangat teliti.",
            "Silakan pindai kode QR ini.",
            "Silakan isi formulir sebentar."
        )
    ),

    Exercise(
        id = "u125_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这件 事 与 我 无关。",
        targetPinyin = "Zhèjiàn shì yǔ wǒ wúguān.",
        targetTranslation = "Masalah ini tidak ada hubungannya dengan saya.",
        correctAnswer = "Masalah ini tidak ada hubungannya dengan saya.",
        illustrationRes = 0,
        audioToSpeak = "这件事与我无关。",
        options = listOf(
            "Masalah ini tidak ada hubungannya dengan saya.",
            "Setelah berolahraga harus segera menambah asupan cairan.",
            "Dia memiliki keluarga yang bahagia.",
            "Saat kecil keluarganya miskin tetapi dia sangat tekun."
        )
    ),

    Exercise(
        id = "u125_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memiliki keluarga yang bahagia.",
        targetHanzi = "她 拥有 幸福 的 家庭。",
        targetPinyin = "Tā yōngyǒu xìngfú de jiātíng.",
        wordChips = listOf("拥有:yōngyǒu", "的:de", "她:Tā", "家庭。:jiātíng.", "幸福:xìngfú"),
        correctAnswer = "她,拥有,幸福,的,家庭。",
        illustrationRes = 0,
        audioToSpeak = "她拥有幸福的家庭。"
    ),

    Exercise(
        id = "u125_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masalah ini tidak ada hubungannya dengan saya.",
        targetHanzi = "这件 事 与 我 无关。",
        targetPinyin = "Zhèjiàn shì yǔ wǒ wúguān.",
        wordChips = listOf("这件:Zhèjiàn", "事:shì", "与:yǔ", "无关。:wúguān.", "我:wǒ"),
        correctAnswer = "这件,事,与,我,无关。",
        audioToSpeak = "这件事与我无关。"
    )
)

val bab125Stage7Part2Exercises = listOf(
    Exercise(
        id = "u125_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "穷",
        targetPinyin = "qióng",
        targetTranslation = "Miskin",
        correctAnswer = "Miskin",
        audioToSpeak = "穷",
        pictureOptions = listOf(
            PictureOption("u125_s7_p2_opt1_1", "Miskin", "", R.drawable.art_yuan_currency, true),
            PictureOption("u125_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u125_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u125_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u125_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无关",
        targetPinyin = "wúguān",
        targetTranslation = "Tidak berhubungan",
        correctAnswer = "Tidak berhubungan",
        audioToSpeak = "无关",
        pictureOptions = listOf(
            PictureOption("u125_s7_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s7_p2_opt2_1", "Tidak berhubungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u125_s7_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u125_s7_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u125_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥有",
        targetPinyin = "yōngyǒu",
        targetTranslation = "Memiliki",
        correctAnswer = "Memiliki",
        audioToSpeak = "拥有",
        pictureOptions = listOf(
            PictureOption("u125_s7_p2_q3_pc1_opt4", "Memiliki", "", R.drawable.art_food_noodles, true),
            PictureOption("u125_s7_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s7_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u125_s7_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u125_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s7_p2_m3_1", "拥有", "yōngyǒu", "Memiliki"),
            MatchPairItem("u125_s7_p2_m3_2", "穷", "qióng", "Miskin"),
            MatchPairItem("u125_s7_p2_m3_3", "无关", "wúguān", "Tidak berhubungan")
        )
    ),

    Exercise(
        id = "u125_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Miskin",
        sentenceWithBlank = "穷 (________)",
        targetHanzi = "穷",
        targetPinyin = "qióng",
        correctAnswer = "qiong",
        keyboardKeys = listOf("q", "i", "o", "n", "g", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "穷"
    ),

    Exercise(
        id = "u125_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak berhubungan",
        sentenceWithBlank = "无关 (________)",
        targetHanzi = "无关",
        targetPinyin = "wúguān",
        correctAnswer = "wuguan",
        keyboardKeys = listOf("w", "u", "g", "a", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "无关"
    ),

    Exercise(
        id = "u125_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 小时候 家里 很穷 但是 很努力。",
        targetPinyin = "Tā xiǎoshíhou jiālǐ hěnqióng dànshì hěnnǔlì.",
        targetTranslation = "Saat kecil keluarganya miskin tetapi dia sangat tekun.",
        correctAnswer = "Saat kecil keluarganya miskin tetapi dia sangat tekun.",
        audioToSpeak = "他小时候家里很穷但是很努力。",
        options = listOf(
            "Saat kecil keluarganya miskin tetapi dia sangat tekun.",
            "Silakan pindai kode QR ini.",
            "Silakan isi formulir sebentar.",
            "Di sini baru dibuka satu jalur kereta bawah tanah."
        )
    ),

    Exercise(
        id = "u125_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "健康 比 拥有 很多 钱更 重要。",
        targetPinyin = "Jiànkāng bǐ yōngyǒu hěnduō qiángèng zhòngyào.",
        targetTranslation = "Kesehatan lebih penting daripada memiliki banyak uang.",
        correctAnswer = "Kesehatan lebih penting daripada memiliki banyak uang.",
        illustrationRes = 0,
        audioToSpeak = "健康比拥有很多钱更重要。",
        options = listOf(
            "Kesehatan lebih penting daripada memiliki banyak uang.",
            "Dia memiliki keluarga yang bahagia.",
            "Masalah ini tidak ada hubungannya dengan saya.",
            "Saat kecil keluarganya miskin tetapi dia sangat tekun."
        )
    ),

    Exercise(
        id = "u125_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat kecil keluarganya miskin tetapi dia sangat tekun.",
        targetHanzi = "他 小时候 家里 很穷 但是 很努力。",
        targetPinyin = "Tā xiǎoshíhou jiālǐ hěnqióng dànshì hěnnǔlì.",
        wordChips = listOf("但是:dànshì", "很穷:hěnqióng", "他:Tā", "家里:jiālǐ", "很努力。:hěnnǔlì.", "小时候:xiǎoshíhou"),
        correctAnswer = "他,小时候,家里,很穷,但是,很努力。",
        illustrationRes = 0,
        audioToSpeak = "他小时候家里很穷但是很努力。"
    ),

    Exercise(
        id = "u125_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesehatan lebih penting daripada memiliki banyak uang.",
        targetHanzi = "健康 比 拥有 很多 钱更 重要。",
        targetPinyin = "Jiànkāng bǐ yōngyǒu hěnduō qiángèng zhòngyào.",
        wordChips = listOf("重要。:zhòngyào.", "钱更:qiángèng", "比:bǐ", "很多:hěnduō", "健康:Jiànkāng", "拥有:yōngyǒu"),
        correctAnswer = "健康,比,拥有,很多,钱更,重要。",
        audioToSpeak = "健康比拥有很多钱更重要。"
    )
)
