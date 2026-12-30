package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage7Part1Exercises = listOf(
    Exercise(
        id = "u145_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小猫藏在门后。",
        targetPinyin = "Xiǎomāo cáng zài mén hòu.",
        targetTranslation = "Kucing kecil bersembunyi di belakang pintu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("门:mén", "在:zài", "后。:hòu.", "藏:cáng", "小猫:Xiǎomāo"),
        correctAnswer = "小猫,藏,在,门,后。",
        audioToSpeak = "小猫藏在门后。"
    ),
    Exercise(
        id = "u145_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们躲雨去吧。",
        targetPinyin = "Wǒmen duǒ yǔ qù ba.",
        targetTranslation = "Ayo kita berteduh dari hujan.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("躲:duǒ", "我们:Wǒmen", "吧。:ba.", "去:qù", "雨:yǔ"),
        correctAnswer = "我们,躲,雨,去,吧。",
        audioToSpeak = "我们躲雨去吧。"
    ),
    Exercise(
        id = "u145_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小猫藏在门后。",
        targetPinyin = "Xiǎomāo cáng zài mén hòu.",
        targetTranslation = "Kucing kecil bersembunyi di belakang pintu.",
        sentenceWithBlank = "____ 藏 在 门 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小猫:Xiǎomāo", "后。:hòu.", "门:mén", "在:zài"),
        correctAnswer = "小猫,后。",
        audioToSpeak = "小猫藏在门后。"
    ),
    Exercise(
        id = "u145_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们躲雨去吧。",
        targetPinyin = "Wǒmen duǒ yǔ qù ba.",
        targetTranslation = "Ayo kita berteduh dari hujan.",
        sentenceWithBlank = "____ 躲 雨 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧。:ba.", "躲:duǒ", "去:qù"),
        correctAnswer = "我们,吧。",
        audioToSpeak = "我们躲雨去吧。"
    ),
    Exercise(
        id = "u145_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "藏",
        targetPinyin = "cáng",
        targetTranslation = "bersembunyi, menyembunyikan",
        correctAnswer = "bersembunyi, menyembunyikan",
        audioToSpeak = "藏",
        pictureOptions = listOf(
            PictureOption("u145_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u145_s7_p1_opt1_1", "bersembunyi, menyembunyikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u145_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u145_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躲",
        targetPinyin = "duǒ",
        targetTranslation = "bersembunyi, menghindar",
        correctAnswer = "bersembunyi, menghindar",
        audioToSpeak = "躲",
        pictureOptions = listOf(
            PictureOption("u145_s7_p1_opt2_1", "bersembunyi, menghindar", "", R.drawable.art_med_healthy, true),
            PictureOption("u145_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u145_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u145_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s7_p1_m3_1", "藏", "cáng", "bersembunyi, menyembunyikan"),
            MatchPairItem("u145_s7_p1_m3_2", "躲", "duǒ", "bersembunyi, menghindar")
        )
    ),

    Exercise(
        id = "u145_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersembunyi, menyembunyikan",
        sentenceWithBlank = "藏 (________)",
        targetHanzi = "藏",
        targetPinyin = "cáng",
        correctAnswer = "cang",
        keyboardKeys = listOf("c", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "藏"
    ),

    Exercise(
        id = "u145_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersembunyi, menghindar",
        sentenceWithBlank = "躲 (________)",
        targetHanzi = "躲",
        targetPinyin = "duǒ",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "躲"
    ),

    Exercise(
        id = "u145_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小猫 藏 在 门 后。",
        targetPinyin = "Xiǎomāo cáng zài mén hòu.",
        targetTranslation = "Kucing kecil bersembunyi di belakang pintu.",
        correctAnswer = "Kucing kecil bersembunyi di belakang pintu.",
        audioToSpeak = "小猫藏在门后。",
        options = listOf(
            "Kucing kecil bersembunyi di belakang pintu.",
            "Setelah beristirahat rona wajahnya membaik.",
            "Ini adalah foto berwarna.",
            "Dia sangat menggemari sepak bola."
        )
    ),

    Exercise(
        id = "u145_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 躲 雨 去 吧。",
        targetPinyin = "Wǒmen duǒ yǔ qù ba.",
        targetTranslation = "Ayo kita berteduh dari hujan.",
        correctAnswer = "Ayo kita berteduh dari hujan.",
        illustrationRes = 0,
        audioToSpeak = "我们躲雨去吧。",
        options = listOf(
            "Ayo kita berteduh dari hujan.",
            "Dari luar kamar tiba-tiba terdengar suara bunyi.",
            "Kucing kecil bersembunyi di belakang pintu.",
            "Adik laki-laki bersembunyi di belakang pohon bermain."
        )
    ),

    Exercise(
        id = "u145_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kucing kecil bersembunyi di belakang pintu.",
        targetHanzi = "小猫 藏 在 门 后。",
        targetPinyin = "Xiǎomāo cáng zài mén hòu.",
        wordChips = listOf("门:mén", "在:zài", "后。:hòu.", "藏:cáng", "小猫:Xiǎomāo"),
        correctAnswer = "小猫,藏,在,门,后。",
        illustrationRes = 0,
        audioToSpeak = "小猫藏在门后。"
    ),

    Exercise(
        id = "u145_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo kita berteduh dari hujan.",
        targetHanzi = "我们 躲 雨 去 吧。",
        targetPinyin = "Wǒmen duǒ yǔ qù ba.",
        wordChips = listOf("躲:duǒ", "我们:Wǒmen", "吧。:ba.", "去:qù", "雨:yǔ"),
        correctAnswer = "我们,躲,雨,去,吧。",
        audioToSpeak = "我们躲雨去吧。"
    )
)

val bab145Stage7Part2Exercises = listOf(
    Exercise(
        id = "u145_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躲",
        targetPinyin = "duǒ",
        targetTranslation = "bersembunyi, menghindar",
        correctAnswer = "bersembunyi, menghindar",
        audioToSpeak = "躲",
        pictureOptions = listOf(
            PictureOption("u145_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u145_s7_p2_opt1_1", "bersembunyi, menghindar", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u145_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u145_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u145_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "藏",
        targetPinyin = "cáng",
        targetTranslation = "bersembunyi, menyembunyikan",
        correctAnswer = "bersembunyi, menyembunyikan",
        audioToSpeak = "藏",
        pictureOptions = listOf(
            PictureOption("u145_s7_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u145_s7_p2_q2_pc1_opt3", "bersembunyi, menyembunyikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u145_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u145_s7_p2_q2_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u145_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s7_p2_m2_1", "藏", "cáng", "bersembunyi, menyembunyikan"),
            MatchPairItem("u145_s7_p2_m2_2", "躲", "duǒ", "bersembunyi, menghindar")
        )
    ),

    Exercise(
        id = "u145_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersembunyi, menghindar",
        sentenceWithBlank = "躲 (________)",
        targetHanzi = "躲",
        targetPinyin = "duǒ",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "躲"
    ),

    Exercise(
        id = "u145_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 躲 在 树 后 玩。",
        targetPinyin = "Dìdi duǒ zài shù hòu wán.",
        targetTranslation = "Adik laki-laki bersembunyi di belakang pohon bermain.",
        correctAnswer = "Adik laki-laki bersembunyi di belakang pohon bermain.",
        audioToSpeak = "弟弟躲在树后玩。",
        options = listOf(
            "Adik laki-laki bersembunyi di belakang pohon bermain.",
            "Ini adalah foto berwarna.",
            "Dia sangat menggemari sepak bola.",
            "Nuansa warna lukisan ini sangat kaya."
        )
    ),

    Exercise(
        id = "u145_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 把 礼物 藏在 书包 里。",
        targetPinyin = "Tā bǎ lǐwù cángzài shūbāo lǐ.",
        targetTranslation = "Dia menyembunyikan hadiah di dalam tas sekolah.",
        correctAnswer = "Dia menyembunyikan hadiah di dalam tas sekolah.",
        illustrationRes = 0,
        audioToSpeak = "她把礼物藏在书包里。",
        options = listOf(
            "Dia menyembunyikan hadiah di dalam tas sekolah.",
            "Kucing kecil bersembunyi di belakang pintu.",
            "Ayo kita berteduh dari hujan.",
            "Adik laki-laki bersembunyi di belakang pohon bermain."
        )
    ),

    Exercise(
        id = "u145_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki bersembunyi di belakang pohon bermain.",
        targetHanzi = "弟弟 躲 在 树 后 玩。",
        targetPinyin = "Dìdi duǒ zài shù hòu wán.",
        wordChips = listOf("躲:duǒ", "玩。:wán.", "弟弟:Dìdi", "树:shù", "后:hòu", "在:zài"),
        correctAnswer = "弟弟,躲,在,树,后,玩。",
        illustrationRes = 0,
        audioToSpeak = "弟弟躲在树后玩。"
    ),

    Exercise(
        id = "u145_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyembunyikan hadiah di dalam tas sekolah.",
        targetHanzi = "她 把 礼物 藏在 书包 里。",
        targetPinyin = "Tā bǎ lǐwù cángzài shūbāo lǐ.",
        wordChips = listOf("把:bǎ", "她:Tā", "藏在:cángzài", "礼物:lǐwù", "书包:shūbāo", "里。:lǐ."),
        correctAnswer = "她,把,礼物,藏在,书包,里。",
        audioToSpeak = "她把礼物藏在书包里。"
    )
)
