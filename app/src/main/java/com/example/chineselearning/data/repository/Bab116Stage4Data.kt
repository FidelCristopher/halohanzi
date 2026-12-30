package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage4Part1Exercises = listOf(
    Exercise(
        id = "u116_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这面墙很白。",
        targetPinyin = "Zhè miàn qiáng hěn bái.",
        targetTranslation = "Dinding ini sangat putih.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("墙:qiáng", "这:Zhè", "面:miàn", "白。:bái.", "很:hěn"),
        correctAnswer = "这,面,墙,很,白。",
        audioToSpeak = "这面墙很白。"
    ),
    Exercise(
        id = "u116_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "窗台上有花。",
        targetPinyin = "Chuāngtái shàng yǒu huā.",
        targetTranslation = "Di atas ambang jendela ada bunga.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "花。:huā.", "上:shàng", "窗台:Chuāngtái"),
        correctAnswer = "窗台,上,有,花。",
        audioToSpeak = "窗台上有花。"
    ),
    Exercise(
        id = "u116_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这面墙很白。",
        targetPinyin = "Zhè miàn qiáng hěn bái.",
        targetTranslation = "Dinding ini sangat putih.",
        sentenceWithBlank = "____ 面 墙 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "白。:bái.", "墙:qiáng", "面:miàn"),
        correctAnswer = "这,白。",
        audioToSpeak = "这面墙很白。"
    ),
    Exercise(
        id = "u116_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "窗台上有花。",
        targetPinyin = "Chuāngtái shàng yǒu huā.",
        targetTranslation = "Di atas ambang jendela ada bunga.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("窗台:Chuāngtái", "花。:huā.", "有:yǒu", "上:shàng"),
        correctAnswer = "窗台,花。",
        audioToSpeak = "窗台上有花。"
    ),
    Exercise(
        id = "u116_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "墙",
        targetPinyin = "qiáng",
        targetTranslation = "Dinding / tembok",
        correctAnswer = "Dinding / tembok",
        audioToSpeak = "墙",
        pictureOptions = listOf(
            PictureOption("u116_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u116_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u116_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u116_s4_p1_opt1_1", "Dinding / tembok", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u116_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗台",
        targetPinyin = "chuāngtái",
        targetTranslation = "Ambang jendela",
        correctAnswer = "Ambang jendela",
        audioToSpeak = "窗台",
        pictureOptions = listOf(
            PictureOption("u116_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u116_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u116_s4_p1_opt2_1", "Ambang jendela", "", R.drawable.art_fam_room, true),
            PictureOption("u116_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u116_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内部",
        targetPinyin = "nèibù",
        targetTranslation = "Bagian dalam / internal",
        correctAnswer = "Bagian dalam / internal",
        audioToSpeak = "内部",
        pictureOptions = listOf(
            PictureOption("u116_s4_p1_q3_pc1_opt4", "Bagian dalam / internal", "", R.drawable.art_pos_in, true),
            PictureOption("u116_s4_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u116_s4_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u116_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s4_p1_m3_1", "墙", "qiáng", "Dinding / tembok"),
            MatchPairItem("u116_s4_p1_m3_2", "窗台", "chuāngtái", "Ambang jendela"),
            MatchPairItem("u116_s4_p1_m3_3", "内部", "nèibù", "Bagian dalam / internal")
        )
    ),

    Exercise(
        id = "u116_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dinding / tembok",
        sentenceWithBlank = "墙 (________)",
        targetHanzi = "墙",
        targetPinyin = "qiáng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "墙"
    ),

    Exercise(
        id = "u116_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ambang jendela",
        sentenceWithBlank = "窗台 (________)",
        targetHanzi = "窗台",
        targetPinyin = "chuāngtái",
        correctAnswer = "chuangtai",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "t", "i", "e", "o", "s", "l"),
        audioToSpeak = "窗台"
    ),

    Exercise(
        id = "u116_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 面 墙 很 白。",
        targetPinyin = "Zhè miàn qiáng hěn bái.",
        targetTranslation = "Dinding ini sangat putih.",
        correctAnswer = "Dinding ini sangat putih.",
        audioToSpeak = "这面墙很白。",
        options = listOf(
            "Dinding ini sangat putih.",
            "Ayah membaca buku di ruang baca.",
            "Ibu suka minum teh di balkon.",
            "Rumah ini memiliki dua kamar tidur."
        )
    ),

    Exercise(
        id = "u116_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "窗台 上 有 花。",
        targetPinyin = "Chuāngtái shàng yǒu huā.",
        targetTranslation = "Di atas ambang jendela ada bunga.",
        correctAnswer = "Di atas ambang jendela ada bunga.",
        illustrationRes = 0,
        audioToSpeak = "窗台上有花。",
        options = listOf(
            "Di atas ambang jendela ada bunga.",
            "Kucing kecil suka duduk di atas ambang jendela.",
            "Kami sedang merenovasi rumah.",
            "Dekorasi kamar sangat bagus."
        )
    ),

    Exercise(
        id = "u116_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dinding ini sangat putih.",
        targetHanzi = "这 面 墙 很 白。",
        targetPinyin = "Zhè miàn qiáng hěn bái.",
        wordChips = listOf("墙:qiáng", "这:Zhè", "面:miàn", "白。:bái.", "很:hěn"),
        correctAnswer = "这,面,墙,很,白。",
        illustrationRes = 0,
        audioToSpeak = "这面墙很白。"
    ),

    Exercise(
        id = "u116_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas ambang jendela ada bunga.",
        targetHanzi = "窗台 上 有 花。",
        targetPinyin = "Chuāngtái shàng yǒu huā.",
        wordChips = listOf("有:yǒu", "花。:huā.", "上:shàng", "窗台:Chuāngtái"),
        correctAnswer = "窗台,上,有,花。",
        audioToSpeak = "窗台上有花。"
    )
)

val bab116Stage4Part2Exercises = listOf(
    Exercise(
        id = "u116_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗台",
        targetPinyin = "chuāngtái",
        targetTranslation = "Ambang jendela",
        correctAnswer = "Ambang jendela",
        audioToSpeak = "窗台",
        pictureOptions = listOf(
            PictureOption("u116_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u116_s4_p2_opt1_1", "Ambang jendela", "", R.drawable.art_fam_room, true),
            PictureOption("u116_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u116_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内部",
        targetPinyin = "nèibù",
        targetTranslation = "Bagian dalam / internal",
        correctAnswer = "Bagian dalam / internal",
        audioToSpeak = "内部",
        pictureOptions = listOf(
            PictureOption("u116_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s4_p2_opt2_1", "Bagian dalam / internal", "", R.drawable.art_pos_in, true),
            PictureOption("u116_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u116_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u116_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "墙",
        targetPinyin = "qiáng",
        targetTranslation = "Dinding / tembok",
        correctAnswer = "Dinding / tembok",
        audioToSpeak = "墙",
        pictureOptions = listOf(
            PictureOption("u116_s4_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u116_s4_p2_q3_pc1_opt2", "Dinding / tembok", "", R.drawable.art_fam_home, true),
            PictureOption("u116_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u116_s4_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u116_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s4_p2_m3_1", "墙", "qiáng", "Dinding / tembok"),
            MatchPairItem("u116_s4_p2_m3_2", "窗台", "chuāngtái", "Ambang jendela"),
            MatchPairItem("u116_s4_p2_m3_3", "内部", "nèibù", "Bagian dalam / internal")
        )
    ),

    Exercise(
        id = "u116_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ambang jendela",
        sentenceWithBlank = "窗台 (________)",
        targetHanzi = "窗台",
        targetPinyin = "chuāngtái",
        correctAnswer = "chuangtai",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "t", "i", "e", "o", "s", "l"),
        audioToSpeak = "窗台"
    ),

    Exercise(
        id = "u116_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian dalam / internal",
        sentenceWithBlank = "内部 (________)",
        targetHanzi = "内部",
        targetPinyin = "nèibù",
        correctAnswer = "neibu",
        keyboardKeys = listOf("n", "e", "i", "b", "u", "a", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "内部"
    ),

    Exercise(
        id = "u116_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 房子 的 内部 很 漂亮。",
        targetPinyin = "Zhèzuò fángzi de nèibù hěn piàoliang.",
        targetTranslation = "Bagian dalam rumah ini sangat indah.",
        correctAnswer = "Bagian dalam rumah ini sangat indah.",
        audioToSpeak = "这座房子的内部很漂亮。",
        options = listOf(
            "Bagian dalam rumah ini sangat indah.",
            "Ibu suka minum teh di balkon.",
            "Rumah ini memiliki dua kamar tidur.",
            "Dinding ini sangat putih."
        )
    ),

    Exercise(
        id = "u116_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小 猫 喜欢 坐 在 窗台上。",
        targetPinyin = "Xiǎo māo xǐhuan zuò zài chuāngtáishàng.",
        targetTranslation = "Kucing kecil suka duduk di atas ambang jendela.",
        correctAnswer = "Kucing kecil suka duduk di atas ambang jendela.",
        illustrationRes = 0,
        audioToSpeak = "小猫喜欢坐在窗台上。",
        options = listOf(
            "Kucing kecil suka duduk di atas ambang jendela.",
            "Kami sedang merenovasi rumah.",
            "Dekorasi kamar sangat bagus.",
            "Dia menghias kamarnya dengan bunga segar."
        )
    ),

    Exercise(
        id = "u116_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagian dalam rumah ini sangat indah.",
        targetHanzi = "这座 房子 的 内部 很 漂亮。",
        targetPinyin = "Zhèzuò fángzi de nèibù hěn piàoliang.",
        wordChips = listOf("漂亮。:piàoliang.", "房子:fángzi", "很:hěn", "的:de", "内部:nèibù", "这座:Zhèzuò"),
        correctAnswer = "这座,房子,的,内部,很,漂亮。",
        illustrationRes = 0,
        audioToSpeak = "这座房子的内部很漂亮。"
    ),

    Exercise(
        id = "u116_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing kecil suka duduk di atas ambang jendela.",
        targetHanzi = "小 猫 喜欢 坐 在 窗台上。",
        targetPinyin = "Xiǎo māo xǐhuan zuò zài chuāngtáishàng.",
        wordChips = listOf("坐:zuò", "在:zài", "喜欢:xǐhuan", "小:Xiǎo", "猫:māo", "窗台上。:chuāngtáishàng."),
        correctAnswer = "小,猫,喜欢,坐,在,窗台上。",
        audioToSpeak = "小猫喜欢坐在窗台上。"
    )
)
