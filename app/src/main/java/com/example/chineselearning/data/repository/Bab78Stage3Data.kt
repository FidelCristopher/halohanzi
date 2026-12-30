package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab78Stage3Part1Exercises = listOf(
    Exercise(
        id = "u78_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌很流行。",
        targetPinyin = "Zhèshǒugē hěn liúxíng.",
        targetTranslation = "Lagu ini sangat populer.",
        dialogueSpeakerText = "今天街上很热闹。",
        dialogueSpeakerPinyin = "Jīntiān jiēshang hěn rènao.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这首歌:Zhèshǒugē", "很:hěn", "流行。:liúxíng."),
        correctAnswer = "这首歌,很,流行。",
        audioToSpeak = "这首歌很流行。"
    ),
    Exercise(
        id = "u78_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天街上很热闹。",
        targetPinyin = "Jīntiān jiēshang hěn rènao.",
        targetTranslation = "Hari ini jalanan sangat ramai.",
        dialogueSpeakerText = "这首歌很流行。",
        dialogueSpeakerPinyin = "Zhèshǒugē hěn liúxíng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热闹。:rènao.", "街上:jiēshang", "很:hěn", "今天:Jīntiān"),
        correctAnswer = "今天,街上,很,热闹。",
        audioToSpeak = "今天街上很热闹。"
    ),
    Exercise(
        id = "u78_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌很流行。",
        targetPinyin = "Zhèshǒugē hěn liúxíng.",
        targetTranslation = "Lagu ini sangat populer.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这首歌:Zhèshǒugē", "流行。:liúxíng.", "很:hěn", "热闹。:rènao."),
        correctAnswer = "这首歌,流行。",
        audioToSpeak = "这首歌很流行。"
    ),
    Exercise(
        id = "u78_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天街上很热闹。",
        targetPinyin = "Jīntiān jiēshang hěn rènao.",
        targetTranslation = "Hari ini jalanan sangat ramai.",
        sentenceWithBlank = "____ 街上 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "热闹。:rènao.", "街上:jiēshang", "很:hěn"),
        correctAnswer = "今天,热闹。",
        audioToSpeak = "今天街上很热闹。"
    ),
    Exercise(
        id = "u78_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流行",
        targetPinyin = "liúxíng",
        targetTranslation = "Populer / tren",
        correctAnswer = "Populer / tren",
        audioToSpeak = "流行",
        pictureOptions = listOf(
            PictureOption("u78_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u78_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u78_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s3_p1_opt1_1", "Populer / tren", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u78_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热闹",
        targetPinyin = "rènao",
        targetTranslation = "Ramai / meriah",
        correctAnswer = "Ramai / meriah",
        audioToSpeak = "热闹",
        pictureOptions = listOf(
            PictureOption("u78_s3_p1_opt2_1", "Ramai / meriah", "", R.drawable.art_social_party, true),
            PictureOption("u78_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u78_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u78_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u78_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发出",
        targetPinyin = "fāchū",
        targetTranslation = "Mengirim / mengeluarkan",
        correctAnswer = "Mengirim / mengeluarkan",
        audioToSpeak = "发出",
        pictureOptions = listOf(
            PictureOption("u78_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s3_p1_q3_pc1_opt4", "Mengirim / mengeluarkan", "", R.drawable.art_pos_out, true),
            PictureOption("u78_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u78_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s3_p1_m3_1", "流行", "liúxíng", "Populer / tren"),
            MatchPairItem("u78_s3_p1_m3_2", "热闹", "rènao", "Ramai / meriah"),
            MatchPairItem("u78_s3_p1_m3_3", "发出", "fāchū", "Mengirim / mengeluarkan")
        )
    ),

    Exercise(
        id = "u78_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Populer / tren",
        sentenceWithBlank = "流行 (________)",
        targetHanzi = "流行",
        targetPinyin = "liúxíng",
        correctAnswer = "liuxing",
        keyboardKeys = listOf("l", "i", "u", "x", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "流行"
    ),

    Exercise(
        id = "u78_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramai / meriah",
        sentenceWithBlank = "热闹 (________)",
        targetHanzi = "热闹",
        targetPinyin = "rènao",
        correctAnswer = "renao",
        keyboardKeys = listOf("r", "e", "n", "a", "o", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "热闹"
    ),

    Exercise(
        id = "u78_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首歌 很 流行。",
        targetPinyin = "Zhèshǒugē hěn liúxíng.",
        targetTranslation = "Lagu ini sangat populer.",
        correctAnswer = "Lagu ini sangat populer.",
        audioToSpeak = "这首歌很流行。",
        options = listOf(
            "Lagu ini sangat populer.",
            "Setelah film selesai, para penonton semua tertawa.",
            "Hari ini jalanan sangat ramai.",
            "Dari luar terdengar suara yang sangat keras."
        )
    ),

    Exercise(
        id = "u78_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 街上 很 热闹。",
        targetPinyin = "Jīntiān jiēshang hěn rènao.",
        targetTranslation = "Hari ini jalanan sangat ramai.",
        correctAnswer = "Hari ini jalanan sangat ramai.",
        illustrationRes = 0,
        audioToSpeak = "今天街上很热闹。",
        options = listOf(
            "Hari ini jalanan sangat ramai.",
            "Dia sudah meminta maaf kepada saya.",
            "Guru menunjukkan kesalahan saya.",
            "Tamu sangat tidak puas dengan hasil ini."
        )
    ),

    Exercise(
        id = "u78_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lagu ini sangat populer.",
        targetHanzi = "这首歌 很 流行。",
        targetPinyin = "Zhèshǒugē hěn liúxíng.",
        wordChips = listOf("这首歌:Zhèshǒugē", "很:hěn", "流行。:liúxíng."),
        correctAnswer = "这首歌,很,流行。",
        illustrationRes = 0,
        audioToSpeak = "这首歌很流行。"
    ),

    Exercise(
        id = "u78_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini jalanan sangat ramai.",
        targetHanzi = "今天 街上 很 热闹。",
        targetPinyin = "Jīntiān jiēshang hěn rènao.",
        wordChips = listOf("热闹。:rènao.", "街上:jiēshang", "很:hěn", "今天:Jīntiān"),
        correctAnswer = "今天,街上,很,热闹。",
        audioToSpeak = "今天街上很热闹。"
    )
)

val bab78Stage3Part2Exercises = listOf(
    Exercise(
        id = "u78_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热闹",
        targetPinyin = "rènao",
        targetTranslation = "Ramai / meriah",
        correctAnswer = "Ramai / meriah",
        audioToSpeak = "热闹",
        pictureOptions = listOf(
            PictureOption("u78_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u78_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u78_s3_p2_opt1_1", "Ramai / meriah", "", R.drawable.art_social_party, true),
            PictureOption("u78_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u78_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发出",
        targetPinyin = "fāchū",
        targetTranslation = "Mengirim / mengeluarkan",
        correctAnswer = "Mengirim / mengeluarkan",
        audioToSpeak = "发出",
        pictureOptions = listOf(
            PictureOption("u78_s3_p2_opt2_1", "Mengirim / mengeluarkan", "", R.drawable.art_pos_out, true),
            PictureOption("u78_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u78_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u78_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u78_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流行",
        targetPinyin = "liúxíng",
        targetTranslation = "Populer / tren",
        correctAnswer = "Populer / tren",
        audioToSpeak = "流行",
        pictureOptions = listOf(
            PictureOption("u78_s3_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u78_s3_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u78_s3_p2_q3_pc1_opt4", "Populer / tren", "", R.drawable.art_trans_go, true),
            PictureOption("u78_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u78_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u78_s3_p2_m3_1", "流行", "liúxíng", "Populer / tren"),
            MatchPairItem("u78_s3_p2_m3_2", "热闹", "rènao", "Ramai / meriah"),
            MatchPairItem("u78_s3_p2_m3_3", "发出", "fāchū", "Mengirim / mengeluarkan")
        )
    ),

    Exercise(
        id = "u78_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ramai / meriah",
        sentenceWithBlank = "热闹 (________)",
        targetHanzi = "热闹",
        targetPinyin = "rènao",
        correctAnswer = "renao",
        keyboardKeys = listOf("r", "e", "n", "a", "o", "i", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "热闹"
    ),

    Exercise(
        id = "u78_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengirim / mengeluarkan",
        sentenceWithBlank = "发出 (________)",
        targetHanzi = "发出",
        targetPinyin = "fāchū",
        correctAnswer = "fachu",
        keyboardKeys = listOf("f", "a", "c", "h", "u", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "发出"
    ),

    Exercise(
        id = "u78_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 发出 了 很大 的 声音。",
        targetPinyin = "Wàimiàn fāchū le hěndà de shēngyīn.",
        targetTranslation = "Dari luar terdengar suara yang sangat keras.",
        correctAnswer = "Dari luar terdengar suara yang sangat keras.",
        audioToSpeak = "外面发出了很大的声音。",
        options = listOf(
            "Dari luar terdengar suara yang sangat keras.",
            "Lagu ini sangat populer.",
            "Hari ini jalanan sangat ramai.",
            "Tahun ini baju dengan warna seperti ini sangat populer."
        )
    ),

    Exercise(
        id = "u78_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 很 流行 这种 颜色 衣服。",
        targetPinyin = "Jīnnián hěn liúxíng zhèzhǒng yánsè yīfu.",
        targetTranslation = "Tahun ini baju dengan warna seperti ini sangat populer.",
        correctAnswer = "Tahun ini baju dengan warna seperti ini sangat populer.",
        illustrationRes = 0,
        audioToSpeak = "今年很流行这种颜色衣服。",
        options = listOf(
            "Tahun ini baju dengan warna seperti ini sangat populer.",
            "Guru menunjukkan kesalahan saya.",
            "Tamu sangat tidak puas dengan hasil ini.",
            "Kamu berbuat salah, seharusnya segera meminta maaf."
        )
    ),

    Exercise(
        id = "u78_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari luar terdengar suara yang sangat keras.",
        targetHanzi = "外面 发出 了 很大 的 声音。",
        targetPinyin = "Wàimiàn fāchū le hěndà de shēngyīn.",
        wordChips = listOf("声音。:shēngyīn.", "发出:fāchū", "外面:Wàimiàn", "的:de", "很大:hěndà", "了:le"),
        correctAnswer = "外面,发出,了,很大,的,声音。",
        illustrationRes = 0,
        audioToSpeak = "外面发出了很大的声音。"
    ),

    Exercise(
        id = "u78_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini baju dengan warna seperti ini sangat populer.",
        targetHanzi = "今年 很 流行 这种 颜色 衣服。",
        targetPinyin = "Jīnnián hěn liúxíng zhèzhǒng yánsè yīfu.",
        wordChips = listOf("衣服。:yīfu.", "很:hěn", "今年:Jīnnián", "流行:liúxíng", "颜色:yánsè", "这种:zhèzhǒng"),
        correctAnswer = "今年,很,流行,这种,颜色,衣服。",
        audioToSpeak = "今年很流行这种颜色衣服。"
    )
)
