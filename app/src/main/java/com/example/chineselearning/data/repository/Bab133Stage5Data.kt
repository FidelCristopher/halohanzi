package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage5Part1Exercises = listOf(
    Exercise(
        id = "u133_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吸烟对身体有害。",
        targetPinyin = "Xīyān duì shēntǐ yǒuhài.",
        targetTranslation = "Merokok berbahaya bagi tubuh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吸烟:Xīyān", "对:duì", "有害。:yǒuhài.", "身体:shēntǐ"),
        correctAnswer = "吸烟,对,身体,有害。",
        audioToSpeak = "吸烟对身体有害。"
    ),
    Exercise(
        id = "u133_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门要防晒。",
        targetPinyin = "Chūmén yào fáng shài.",
        targetTranslation = "Keluar rumah harus melindungi diri dari matahari.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "晒。:shài.", "防:fáng", "出门:Chūmén"),
        correctAnswer = "出门,要,防,晒。",
        audioToSpeak = "出门要防晒。"
    ),
    Exercise(
        id = "u133_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吸烟对身体有害。",
        targetPinyin = "Xīyān duì shēntǐ yǒuhài.",
        targetTranslation = "Merokok berbahaya bagi tubuh.",
        sentenceWithBlank = "____ 对 身体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吸烟:Xīyān", "有害。:yǒuhài.", "对:duì", "身体:shēntǐ"),
        correctAnswer = "吸烟,有害。",
        audioToSpeak = "吸烟对身体有害。"
    ),
    Exercise(
        id = "u133_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门要防晒。",
        targetPinyin = "Chūmén yào fáng shài.",
        targetTranslation = "Keluar rumah harus melindungi diri dari matahari.",
        sentenceWithBlank = "____ 要 防 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "晒。:shài.", "要:yào", "防:fáng"),
        correctAnswer = "出门,晒。",
        audioToSpeak = "出门要防晒。"
    ),
    Exercise(
        id = "u133_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有害",
        targetPinyin = "yǒu hài",
        targetTranslation = "berbahaya",
        correctAnswer = "berbahaya",
        audioToSpeak = "有害",
        pictureOptions = listOf(
            PictureOption("u133_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u133_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s5_p1_opt1_1", "berbahaya", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u133_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防",
        targetPinyin = "fáng",
        targetTranslation = "mencegah, waspada",
        correctAnswer = "mencegah, waspada",
        audioToSpeak = "防",
        pictureOptions = listOf(
            PictureOption("u133_s5_p1_opt2_1", "mencegah, waspada", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u133_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u133_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u133_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u133_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防止",
        targetPinyin = "fángzhǐ",
        targetTranslation = "mencegah",
        correctAnswer = "mencegah",
        audioToSpeak = "防止",
        pictureOptions = listOf(
            PictureOption("u133_s5_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u133_s5_p1_q3_pc1_opt4", "mencegah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u133_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u133_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s5_p1_m3_1", "有害", "yǒu hài", "berbahaya"),
            MatchPairItem("u133_s5_p1_m3_2", "防", "fáng", "mencegah, waspada"),
            MatchPairItem("u133_s5_p1_m3_3", "防止", "fángzhǐ", "mencegah")
        )
    ),

    Exercise(
        id = "u133_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbahaya",
        sentenceWithBlank = "有害 (________)",
        targetHanzi = "有害",
        targetPinyin = "yǒu hài",
        correctAnswer = "youhai",
        keyboardKeys = listOf("y", "o", "u", "h", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "有害"
    ),

    Exercise(
        id = "u133_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah, waspada",
        sentenceWithBlank = "防 (________)",
        targetHanzi = "防",
        targetPinyin = "fáng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "防"
    ),

    Exercise(
        id = "u133_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吸烟 对 身体 有害。",
        targetPinyin = "Xīyān duì shēntǐ yǒuhài.",
        targetTranslation = "Merokok berbahaya bagi tubuh.",
        correctAnswer = "Merokok berbahaya bagi tubuh.",
        audioToSpeak = "吸烟对身体有害。",
        options = listOf(
            "Merokok berbahaya bagi tubuh.",
            "Mendengar teriakan minta tolong, semua bergegas membantu.",
            "Lukanya sudah sembuh.",
            "Jangan menyakiti hewan kecil."
        )
    ),

    Exercise(
        id = "u133_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "出门 要 防 晒。",
        targetPinyin = "Chūmén yào fáng shài.",
        targetTranslation = "Keluar rumah harus melindungi diri dari matahari.",
        correctAnswer = "Keluar rumah harus melindungi diri dari matahari.",
        illustrationRes = 0,
        audioToSpeak = "出门要防晒。",
        options = listOf(
            "Keluar rumah harus melindungi diri dari matahari.",
            "Kita harus mengambil langkah mencegah terjadinya kebakaran.",
            "Terlalu banyak makan manis sangat berbahaya bagi gigi.",
            "Rajin cuci tangan bisa mencegah flu."
        )
    ),

    Exercise(
        id = "u133_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merokok berbahaya bagi tubuh.",
        targetHanzi = "吸烟 对 身体 有害。",
        targetPinyin = "Xīyān duì shēntǐ yǒuhài.",
        wordChips = listOf("吸烟:Xīyān", "对:duì", "有害。:yǒuhài.", "身体:shēntǐ"),
        correctAnswer = "吸烟,对,身体,有害。",
        illustrationRes = 0,
        audioToSpeak = "吸烟对身体有害。"
    ),

    Exercise(
        id = "u133_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluar rumah harus melindungi diri dari matahari.",
        targetHanzi = "出门 要 防 晒。",
        targetPinyin = "Chūmén yào fáng shài.",
        wordChips = listOf("要:yào", "晒。:shài.", "防:fáng", "出门:Chūmén"),
        correctAnswer = "出门,要,防,晒。",
        audioToSpeak = "出门要防晒。"
    )
)

val bab133Stage5Part2Exercises = listOf(
    Exercise(
        id = "u133_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防",
        targetPinyin = "fáng",
        targetTranslation = "mencegah, waspada",
        correctAnswer = "mencegah, waspada",
        audioToSpeak = "防",
        pictureOptions = listOf(
            PictureOption("u133_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s5_p2_opt1_1", "mencegah, waspada", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u133_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u133_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防止",
        targetPinyin = "fángzhǐ",
        targetTranslation = "mencegah",
        correctAnswer = "mencegah",
        audioToSpeak = "防止",
        pictureOptions = listOf(
            PictureOption("u133_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u133_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u133_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s5_p2_opt2_1", "mencegah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u133_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有害",
        targetPinyin = "yǒu hài",
        targetTranslation = "berbahaya",
        correctAnswer = "berbahaya",
        audioToSpeak = "有害",
        pictureOptions = listOf(
            PictureOption("u133_s5_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u133_s5_p2_q3_pc1_opt2", "berbahaya", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u133_s5_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u133_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s5_p2_m3_1", "有害", "yǒu hài", "berbahaya"),
            MatchPairItem("u133_s5_p2_m3_2", "防", "fáng", "mencegah, waspada"),
            MatchPairItem("u133_s5_p2_m3_3", "防止", "fángzhǐ", "mencegah")
        )
    ),

    Exercise(
        id = "u133_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah, waspada",
        sentenceWithBlank = "防 (________)",
        targetHanzi = "防",
        targetPinyin = "fáng",
        correctAnswer = "fang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "防"
    ),

    Exercise(
        id = "u133_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah",
        sentenceWithBlank = "防止 (________)",
        targetHanzi = "防止",
        targetPinyin = "fángzhǐ",
        correctAnswer = "fangzhi",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "h", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "防止"
    ),

    Exercise(
        id = "u133_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们要 采取 措施 防止 火灾 发生。",
        targetPinyin = "Wǒmenyào cǎiqǔ cuòshī fángzhǐ huǒzāi fāshēng.",
        targetTranslation = "Kita harus mengambil langkah mencegah terjadinya kebakaran.",
        correctAnswer = "Kita harus mengambil langkah mencegah terjadinya kebakaran.",
        audioToSpeak = "我们要采取措施防止火灾发生。",
        options = listOf(
            "Kita harus mengambil langkah mencegah terjadinya kebakaran.",
            "Lukanya sudah sembuh.",
            "Jangan menyakiti hewan kecil.",
            "Polusi udara akan membahayakan kesehatan masyarakat."
        )
    ),

    Exercise(
        id = "u133_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过多吃 甜食 对 牙齿 非常 有害。",
        targetPinyin = "Guòduōchī tiánshí duì yáchǐ fēicháng yǒuhài.",
        targetTranslation = "Terlalu banyak makan manis sangat berbahaya bagi gigi.",
        correctAnswer = "Terlalu banyak makan manis sangat berbahaya bagi gigi.",
        illustrationRes = 0,
        audioToSpeak = "过多吃甜食对牙齿非常有害。",
        options = listOf(
            "Terlalu banyak makan manis sangat berbahaya bagi gigi.",
            "Kita harus mengambil langkah mencegah terjadinya kebakaran.",
            "Rajin cuci tangan bisa mencegah flu.",
            "Ini pertama kalinya saya naik pesawat."
        )
    ),

    Exercise(
        id = "u133_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mengambil langkah mencegah terjadinya kebakaran.",
        targetHanzi = "我们要 采取 措施 防止 火灾 发生。",
        targetPinyin = "Wǒmenyào cǎiqǔ cuòshī fángzhǐ huǒzāi fāshēng.",
        wordChips = listOf("我们要:Wǒmenyào", "防止:fángzhǐ", "发生。:fāshēng.", "措施:cuòshī", "采取:cǎiqǔ", "火灾:huǒzāi"),
        correctAnswer = "我们要,采取,措施,防止,火灾,发生。",
        illustrationRes = 0,
        audioToSpeak = "我们要采取措施防止火灾发生。"
    ),

    Exercise(
        id = "u133_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terlalu banyak makan manis sangat berbahaya bagi gigi.",
        targetHanzi = "过多吃 甜食 对 牙齿 非常 有害。",
        targetPinyin = "Guòduōchī tiánshí duì yáchǐ fēicháng yǒuhài.",
        wordChips = listOf("牙齿:yáchǐ", "非常:fēicháng", "甜食:tiánshí", "对:duì", "过多吃:Guòduōchī", "有害。:yǒuhài."),
        correctAnswer = "过多吃,甜食,对,牙齿,非常,有害。",
        audioToSpeak = "过多吃甜食对牙齿非常有害。"
    )
)
