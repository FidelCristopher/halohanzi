package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage4Part1Exercises = listOf(
    Exercise(
        id = "u96_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你来得正好！",
        targetPinyin = "Nǐ lái de zhènghǎo!",
        targetTranslation = "Kamu datang tepat sekali!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "得:de", "你:Nǐ", "正好！:zhènghǎo!"),
        correctAnswer = "你,来,得,正好！",
        audioToSpeak = "你来得正好！"
    ),
    Exercise(
        id = "u96_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "八点左右见。",
        targetPinyin = "Bādiǎn zuǒyòu jiàn.",
        targetTranslation = "Sampai jumpa sekitar pukul delapan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("见。:jiàn.", "左右:zuǒyòu", "八点:Bādiǎn"),
        correctAnswer = "八点,左右,见。",
        audioToSpeak = "八点左右见。"
    ),
    Exercise(
        id = "u96_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你来得正好！",
        targetPinyin = "Nǐ lái de zhènghǎo!",
        targetTranslation = "Kamu datang tepat sekali!",
        sentenceWithBlank = "____ 来 得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "正好！:zhènghǎo!", "来:lái", "得:de"),
        correctAnswer = "你,正好！",
        audioToSpeak = "你来得正好！"
    ),
    Exercise(
        id = "u96_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "八点左右见。",
        targetPinyin = "Bādiǎn zuǒyòu jiàn.",
        targetTranslation = "Sampai jumpa sekitar pukul delapan.",
        sentenceWithBlank = "____ 左右 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("八点:Bādiǎn", "见。:jiàn.", "左右:zuǒyòu", "来:lái"),
        correctAnswer = "八点,见。",
        audioToSpeak = "八点左右见。"
    ),
    Exercise(
        id = "u96_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正好",
        targetPinyin = "zhènghǎo",
        targetTranslation = "Kebetulan / tepat sekali",
        correctAnswer = "Kebetulan / tepat sekali",
        audioToSpeak = "正好",
        pictureOptions = listOf(
            PictureOption("u96_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u96_s4_p1_opt1_1", "Kebetulan / tepat sekali", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u96_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u96_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "世纪",
        targetPinyin = "shìjì",
        targetTranslation = "Abad",
        correctAnswer = "Abad",
        audioToSpeak = "世纪",
        pictureOptions = listOf(
            PictureOption("u96_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u96_s4_p1_opt2_1", "Abad", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u96_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u96_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左右",
        targetPinyin = "zuǒyòu",
        targetTranslation = "Sekitar / kiri-kanan",
        correctAnswer = "Sekitar / kiri-kanan",
        audioToSpeak = "左右",
        pictureOptions = listOf(
            PictureOption("u96_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u96_s4_p1_q3_pc1_opt3", "Sekitar / kiri-kanan", "", R.drawable.art_pos_right, true),
            PictureOption("u96_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u96_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u96_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s4_p1_m3_1", "正好", "zhènghǎo", "Kebetulan / tepat sekali"),
            MatchPairItem("u96_s4_p1_m3_2", "世纪", "shìjì", "Abad"),
            MatchPairItem("u96_s4_p1_m3_3", "左右", "zuǒyòu", "Sekitar / kiri-kanan")
        )
    ),

    Exercise(
        id = "u96_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kebetulan / tepat sekali",
        sentenceWithBlank = "正好 (________)",
        targetHanzi = "正好",
        targetPinyin = "zhènghǎo",
        correctAnswer = "zhenghao",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "o", "i", "u", "s", "t", "l"),
        audioToSpeak = "正好"
    ),

    Exercise(
        id = "u96_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Abad",
        sentenceWithBlank = "世纪 (________)",
        targetHanzi = "世纪",
        targetPinyin = "shìjì",
        correctAnswer = "shiji",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "世纪"
    ),

    Exercise(
        id = "u96_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 来 得 正好！",
        targetPinyin = "Nǐ lái de zhènghǎo!",
        targetTranslation = "Kamu datang tepat sekali!",
        correctAnswer = "Kamu datang tepat sekali!",
        audioToSpeak = "你来得正好！",
        options = listOf(
            "Kamu datang tepat sekali!",
            "Semuanya sangat normal.",
            "Silakan semuanya duduk sesuai urutan.",
            "Jawaban ini sangat tepat, tidak ada masalah."
        )
    ),

    Exercise(
        id = "u96_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "八点 左右 见。",
        targetPinyin = "Bādiǎn zuǒyòu jiàn.",
        targetTranslation = "Sampai jumpa sekitar pukul delapan.",
        correctAnswer = "Sampai jumpa sekitar pukul delapan.",
        illustrationRes = 0,
        audioToSpeak = "八点左右见。",
        options = listOf(
            "Sampai jumpa sekitar pukul delapan.",
            "Kebetulan aku juga ingin pergi membeli buku.",
            "Ayah bekerja dari rumah.",
            "Aku sudah makan sarapan."
        )
    ),

    Exercise(
        id = "u96_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu datang tepat sekali!",
        targetHanzi = "你 来 得 正好！",
        targetPinyin = "Nǐ lái de zhènghǎo!",
        wordChips = listOf("来:lái", "得:de", "你:Nǐ", "正好！:zhènghǎo!"),
        correctAnswer = "你,来,得,正好！",
        illustrationRes = 0,
        audioToSpeak = "你来得正好！"
    ),

    Exercise(
        id = "u96_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sampai jumpa sekitar pukul delapan.",
        targetHanzi = "八点 左右 见。",
        targetPinyin = "Bādiǎn zuǒyòu jiàn.",
        wordChips = listOf("见。:jiàn.", "左右:zuǒyòu", "八点:Bādiǎn"),
        correctAnswer = "八点,左右,见。",
        audioToSpeak = "八点左右见。"
    )
)

val bab96Stage4Part2Exercises = listOf(
    Exercise(
        id = "u96_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "世纪",
        targetPinyin = "shìjì",
        targetTranslation = "Abad",
        correctAnswer = "Abad",
        audioToSpeak = "世纪",
        pictureOptions = listOf(
            PictureOption("u96_s4_p2_opt1_1", "Abad", "", R.drawable.art_work_clipboard, true),
            PictureOption("u96_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u96_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u96_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u96_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左右",
        targetPinyin = "zuǒyòu",
        targetTranslation = "Sekitar / kiri-kanan",
        correctAnswer = "Sekitar / kiri-kanan",
        audioToSpeak = "左右",
        pictureOptions = listOf(
            PictureOption("u96_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u96_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u96_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s4_p2_opt2_1", "Sekitar / kiri-kanan", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u96_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正好",
        targetPinyin = "zhènghǎo",
        targetTranslation = "Kebetulan / tepat sekali",
        correctAnswer = "Kebetulan / tepat sekali",
        audioToSpeak = "正好",
        pictureOptions = listOf(
            PictureOption("u96_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u96_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u96_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u96_s4_p2_q3_pc1_opt2", "Kebetulan / tepat sekali", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u96_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s4_p2_m3_1", "正好", "zhènghǎo", "Kebetulan / tepat sekali"),
            MatchPairItem("u96_s4_p2_m3_2", "世纪", "shìjì", "Abad"),
            MatchPairItem("u96_s4_p2_m3_3", "左右", "zuǒyòu", "Sekitar / kiri-kanan")
        )
    ),

    Exercise(
        id = "u96_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Abad",
        sentenceWithBlank = "世纪 (________)",
        targetHanzi = "世纪",
        targetPinyin = "shìjì",
        correctAnswer = "shiji",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "世纪"
    ),

    Exercise(
        id = "u96_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sekitar / kiri-kanan",
        sentenceWithBlank = "左右 (________)",
        targetHanzi = "左右",
        targetPinyin = "zuǒyòu",
        correctAnswer = "zuoyou",
        keyboardKeys = listOf("z", "u", "o", "y", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "左右"
    ),

    Exercise(
        id = "u96_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 是 二十一 世纪 了。",
        targetPinyin = "Xiànzài shì èrshíyī shìjì le.",
        targetTranslation = "Sekarang sudah abad ke-21.",
        correctAnswer = "Sekarang sudah abad ke-21.",
        audioToSpeak = "现在是二十一世纪了。",
        options = listOf(
            "Sekarang sudah abad ke-21.",
            "Silakan semuanya duduk sesuai urutan.",
            "Jawaban ini sangat tepat, tidak ada masalah.",
            "Kamu datang tepat sekali!"
        )
    ),

    Exercise(
        id = "u96_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 正好 也 想 去 买书。",
        targetPinyin = "Wǒ zhènghǎo yě xiǎng qù mǎishū.",
        targetTranslation = "Kebetulan aku juga ingin pergi membeli buku.",
        correctAnswer = "Kebetulan aku juga ingin pergi membeli buku.",
        illustrationRes = 0,
        audioToSpeak = "我正好也想去买书。",
        options = listOf(
            "Kebetulan aku juga ingin pergi membeli buku.",
            "Ayah bekerja dari rumah.",
            "Aku sudah makan sarapan.",
            "Di atas meja hanya tersisa satu buah apel."
        )
    ),

    Exercise(
        id = "u96_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang sudah abad ke-21.",
        targetHanzi = "现在 是 二十一 世纪 了。",
        targetPinyin = "Xiànzài shì èrshíyī shìjì le.",
        wordChips = listOf("现在:Xiànzài", "世纪:shìjì", "二十一:èrshíyī", "是:shì", "了。:le."),
        correctAnswer = "现在,是,二十一,世纪,了。",
        illustrationRes = 0,
        audioToSpeak = "现在是二十一世纪了。"
    ),

    Exercise(
        id = "u96_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebetulan aku juga ingin pergi membeli buku.",
        targetHanzi = "我 正好 也 想 去 买书。",
        targetPinyin = "Wǒ zhènghǎo yě xiǎng qù mǎishū.",
        wordChips = listOf("想:xiǎng", "正好:zhènghǎo", "也:yě", "买书。:mǎishū.", "我:Wǒ", "去:qù"),
        correctAnswer = "我,正好,也,想,去,买书。",
        audioToSpeak = "我正好也想去买书。"
    )
)
