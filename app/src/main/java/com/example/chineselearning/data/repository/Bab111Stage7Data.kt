package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage7Part1Exercises = listOf(
    Exercise(
        id = "u111_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这颜色很配你。",
        targetPinyin = "Zhè yánsè hěn pèi nǐ.",
        targetTranslation = "Warna ini sangat cocok denganmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("配:pèi", "你。:nǐ.", "颜色:yánsè", "这:Zhè", "很:hěn"),
        correctAnswer = "这,颜色,很,配,你。",
        audioToSpeak = "这颜色很配你。"
    ),
    Exercise(
        id = "u111_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店免费配送。",
        targetPinyin = "Zhèjiā diàn miǎnfèi pèisòng.",
        targetTranslation = "Toko ini gratis pengantaran.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("店:diàn", "免费:miǎnfèi", "配送。:pèisòng.", "这家:Zhèjiā"),
        correctAnswer = "这家,店,免费,配送。",
        audioToSpeak = "这家店免费配送。"
    ),
    Exercise(
        id = "u111_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这颜色很配你。",
        targetPinyin = "Zhè yánsè hěn pèi nǐ.",
        targetTranslation = "Warna ini sangat cocok denganmu.",
        sentenceWithBlank = "____ 颜色 很 配 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "你。:nǐ.", "配:pèi", "颜色:yánsè"),
        correctAnswer = "这,你。",
        audioToSpeak = "这颜色很配你。"
    ),
    Exercise(
        id = "u111_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店免费配送。",
        targetPinyin = "Zhèjiā diàn miǎnfèi pèisòng.",
        targetTranslation = "Toko ini gratis pengantaran.",
        sentenceWithBlank = "____ 店 免费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "配送。:pèisòng.", "店:diàn", "免费:miǎnfèi"),
        correctAnswer = "这家,配送。",
        audioToSpeak = "这家店免费配送。"
    ),
    Exercise(
        id = "u111_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配",
        targetPinyin = "pèi",
        targetTranslation = "Serasi / mencocokkan",
        correctAnswer = "Serasi / mencocokkan",
        audioToSpeak = "配",
        pictureOptions = listOf(
            PictureOption("u111_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u111_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s7_p1_opt1_1", "Serasi / mencocokkan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u111_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u111_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配送",
        targetPinyin = "pèisòng",
        targetTranslation = "Pengiriman / antar",
        correctAnswer = "Pengiriman / antar",
        audioToSpeak = "配送",
        pictureOptions = listOf(
            PictureOption("u111_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u111_s7_p1_opt2_1", "Pengiriman / antar", "", R.drawable.art_etq_gift, true),
            PictureOption("u111_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u111_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u111_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s7_p1_m3_1", "配", "pèi", "Serasi / mencocokkan"),
            MatchPairItem("u111_s7_p1_m3_2", "配送", "pèisòng", "Pengiriman / antar")
        )
    ),

    Exercise(
        id = "u111_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Serasi / mencocokkan",
        sentenceWithBlank = "配 (________)",
        targetHanzi = "配",
        targetPinyin = "pèi",
        correctAnswer = "pei",
        keyboardKeys = listOf("p", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "配"
    ),

    Exercise(
        id = "u111_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengiriman / antar",
        sentenceWithBlank = "配送 (________)",
        targetHanzi = "配送",
        targetPinyin = "pèisòng",
        correctAnswer = "peisong",
        keyboardKeys = listOf("p", "e", "i", "s", "o", "n", "g", "a", "u", "h", "t", "l"),
        audioToSpeak = "配送"
    ),

    Exercise(
        id = "u111_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 颜色 很 配 你。",
        targetPinyin = "Zhè yánsè hěn pèi nǐ.",
        targetTranslation = "Warna ini sangat cocok denganmu.",
        correctAnswer = "Warna ini sangat cocok denganmu.",
        audioToSpeak = "这颜色很配你。",
        options = listOf(
            "Warna ini sangat cocok denganmu.",
            "Setiap orang tua berharap anak-anaknya bahagia.",
            "Halo, Bibi!",
            "Kakek suka minum teh."
        )
    ),

    Exercise(
        id = "u111_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 店 免费 配送。",
        targetPinyin = "Zhèjiā diàn miǎnfèi pèisòng.",
        targetTranslation = "Toko ini gratis pengantaran.",
        correctAnswer = "Toko ini gratis pengantaran.",
        illustrationRes = 0,
        audioToSpeak = "这家店免费配送。",
        options = listOf(
            "Toko ini gratis pengantaran.",
            "Masyarakat semakin menghormati kaum wanita.",
            "Warna ini sangat cocok denganmu.",
            "Kemeja putih dipadukan celana hitam sangat bagus."
        )
    ),

    Exercise(
        id = "u111_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warna ini sangat cocok denganmu.",
        targetHanzi = "这 颜色 很 配 你。",
        targetPinyin = "Zhè yánsè hěn pèi nǐ.",
        wordChips = listOf("配:pèi", "你。:nǐ.", "颜色:yánsè", "这:Zhè", "很:hěn"),
        correctAnswer = "这,颜色,很,配,你。",
        illustrationRes = 0,
        audioToSpeak = "这颜色很配你。"
    ),

    Exercise(
        id = "u111_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko ini gratis pengantaran.",
        targetHanzi = "这家 店 免费 配送。",
        targetPinyin = "Zhèjiā diàn miǎnfèi pèisòng.",
        wordChips = listOf("店:diàn", "免费:miǎnfèi", "配送。:pèisòng.", "这家:Zhèjiā"),
        correctAnswer = "这家,店,免费,配送。",
        audioToSpeak = "这家店免费配送。"
    )
)

val bab111Stage7Part2Exercises = listOf(
    Exercise(
        id = "u111_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配送",
        targetPinyin = "pèisòng",
        targetTranslation = "Pengiriman / antar",
        correctAnswer = "Pengiriman / antar",
        audioToSpeak = "配送",
        pictureOptions = listOf(
            PictureOption("u111_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u111_s7_p2_opt1_1", "Pengiriman / antar", "", R.drawable.art_etq_gift, true),
            PictureOption("u111_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u111_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u111_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "配",
        targetPinyin = "pèi",
        targetTranslation = "Serasi / mencocokkan",
        correctAnswer = "Serasi / mencocokkan",
        audioToSpeak = "配",
        pictureOptions = listOf(
            PictureOption("u111_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u111_s7_p2_q2_pc1_opt4", "Serasi / mencocokkan", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u111_s7_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s7_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u111_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s7_p2_m2_1", "配", "pèi", "Serasi / mencocokkan"),
            MatchPairItem("u111_s7_p2_m2_2", "配送", "pèisòng", "Pengiriman / antar")
        )
    ),

    Exercise(
        id = "u111_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengiriman / antar",
        sentenceWithBlank = "配送 (________)",
        targetHanzi = "配送",
        targetPinyin = "pèisòng",
        correctAnswer = "peisong",
        keyboardKeys = listOf("p", "e", "i", "s", "o", "n", "g", "a", "u", "h", "t", "l"),
        audioToSpeak = "配送"
    ),

    Exercise(
        id = "u111_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "白 衬衫 配 黑 裤子 很好看。",
        targetPinyin = "Bái chènshān pèi hēi kùzi hěnhǎokàn.",
        targetTranslation = "Kemeja putih dipadukan celana hitam sangat bagus.",
        correctAnswer = "Kemeja putih dipadukan celana hitam sangat bagus.",
        audioToSpeak = "白衬衫配黑裤子很好看。",
        options = listOf(
            "Kemeja putih dipadukan celana hitam sangat bagus.",
            "Halo, Bibi!",
            "Kakek suka minum teh.",
            "Paman berjalan santai di taman setiap pagi."
        )
    ),

    Exercise(
        id = "u111_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "网上 买 的 东西 明天 配送。",
        targetPinyin = "Wǎngshàng mǎi de dōngxi míngtiān pèisòng.",
        targetTranslation = "Barang yang dibeli online akan diantar besok.",
        correctAnswer = "Barang yang dibeli online akan diantar besok.",
        illustrationRes = 0,
        audioToSpeak = "网上买的东西明天配送。",
        options = listOf(
            "Barang yang dibeli online akan diantar besok.",
            "Warna ini sangat cocok denganmu.",
            "Toko ini gratis pengantaran.",
            "Kemeja putih dipadukan celana hitam sangat bagus."
        )
    ),

    Exercise(
        id = "u111_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja putih dipadukan celana hitam sangat bagus.",
        targetHanzi = "白 衬衫 配 黑 裤子 很好看。",
        targetPinyin = "Bái chènshān pèi hēi kùzi hěnhǎokàn.",
        wordChips = listOf("很好看。:hěnhǎokàn.", "配:pèi", "衬衫:chènshān", "黑:hēi", "白:Bái", "裤子:kùzi"),
        correctAnswer = "白,衬衫,配,黑,裤子,很好看。",
        illustrationRes = 0,
        audioToSpeak = "白衬衫配黑裤子很好看。"
    ),

    Exercise(
        id = "u111_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Barang yang dibeli online akan diantar besok.",
        targetHanzi = "网上 买 的 东西 明天 配送。",
        targetPinyin = "Wǎngshàng mǎi de dōngxi míngtiān pèisòng.",
        wordChips = listOf("明天:míngtiān", "的:de", "网上:Wǎngshàng", "东西:dōngxi", "配送。:pèisòng.", "买:mǎi"),
        correctAnswer = "网上,买,的,东西,明天,配送。",
        audioToSpeak = "网上买的东西明天配送。"
    )
)
