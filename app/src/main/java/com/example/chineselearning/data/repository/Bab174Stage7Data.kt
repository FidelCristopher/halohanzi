package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab174Stage7Part1Exercises = listOf(
    Exercise(
        id = "u174_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥非常高大。",
        targetPinyin = "Gēge fēicháng gāodà.",
        targetTranslation = "Kakak laki-laki sangat tinggi besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "高大。:gāodà.", "哥哥:Gēge"),
        correctAnswer = "哥哥,非常,高大。",
        audioToSpeak = "哥哥非常高大。"
    ),
    Exercise(
        id = "u174_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他悄悄地进来。",
        targetPinyin = "Tā qiāoqiāo de jìnlái.",
        targetTranslation = "Dia masuk dengan diam-diam.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "悄悄:qiāoqiāo", "进来。:jìnlái.", "地:de"),
        correctAnswer = "他,悄悄,地,进来。",
        audioToSpeak = "他悄悄地进来。"
    ),
    Exercise(
        id = "u174_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥非常高大。",
        targetPinyin = "Gēge fēicháng gāodà.",
        targetTranslation = "Kakak laki-laki sangat tinggi besar.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "高大。:gāodà.", "非常:fēicháng", "他:Tā"),
        correctAnswer = "哥哥,高大。",
        audioToSpeak = "哥哥非常高大。"
    ),
    Exercise(
        id = "u174_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他悄悄地进来。",
        targetPinyin = "Tā qiāoqiāo de jìnlái.",
        targetTranslation = "Dia masuk dengan diam-diam.",
        sentenceWithBlank = "____ 悄悄 地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "进来。:jìnlái.", "悄悄:qiāoqiāo", "地:de"),
        correctAnswer = "他,进来。",
        audioToSpeak = "他悄悄地进来。"
    ),
    Exercise(
        id = "u174_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隔",
        targetPinyin = "gé",
        targetTranslation = "Memisahkan / berjarak",
        correctAnswer = "Memisahkan / berjarak",
        audioToSpeak = "隔",
        pictureOptions = listOf(
            PictureOption("u174_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s7_p1_opt1_1", "Memisahkan / berjarak", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u174_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u174_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高大",
        targetPinyin = "gāodà",
        targetTranslation = "Tinggi besar",
        correctAnswer = "Tinggi besar",
        audioToSpeak = "高大",
        pictureOptions = listOf(
            PictureOption("u174_s7_p1_opt2_1", "Tinggi besar", "", R.drawable.art_body_height, true),
            PictureOption("u174_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u174_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u174_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u174_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悄悄",
        targetPinyin = "qiāoqiāo",
        targetTranslation = "Diam-diam / pelan-pelan",
        correctAnswer = "Diam-diam / pelan-pelan",
        audioToSpeak = "悄悄",
        pictureOptions = listOf(
            PictureOption("u174_s7_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s7_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u174_s7_p1_q3_pc1_opt2", "Diam-diam / pelan-pelan", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u174_s7_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u174_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s7_p1_m3_1", "隔", "gé", "Memisahkan / berjarak"),
            MatchPairItem("u174_s7_p1_m3_2", "高大", "gāodà", "Tinggi besar"),
            MatchPairItem("u174_s7_p1_m3_3", "悄悄", "qiāoqiāo", "Diam-diam / pelan-pelan")
        )
    ),

    Exercise(
        id = "u174_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memisahkan / berjarak",
        sentenceWithBlank = "隔 (________)",
        targetHanzi = "隔",
        targetPinyin = "gé",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "隔"
    ),

    Exercise(
        id = "u174_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tinggi besar",
        sentenceWithBlank = "高大 (________)",
        targetHanzi = "高大",
        targetPinyin = "gāodà",
        correctAnswer = "gaoda",
        keyboardKeys = listOf("g", "a", "o", "d", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高大"
    ),

    Exercise(
        id = "u174_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 非常 高大。",
        targetPinyin = "Gēge fēicháng gāodà.",
        targetTranslation = "Kakak laki-laki sangat tinggi besar.",
        correctAnswer = "Kakak laki-laki sangat tinggi besar.",
        audioToSpeak = "哥哥非常高大。",
        options = listOf(
            "Kakak laki-laki sangat tinggi besar.",
            "Kemarin saya pergi memeriksakan diri ke seorang dokter TCM.",
            "Di sini ada banyak produk khas daerah.",
            "Silakan bayar menggunakan Renminbi."
        )
    ),

    Exercise(
        id = "u174_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 悄悄 地 进来。",
        targetPinyin = "Tā qiāoqiāo de jìnlái.",
        targetTranslation = "Dia masuk dengan diam-diam.",
        correctAnswer = "Dia masuk dengan diam-diam.",
        illustrationRes = 0,
        audioToSpeak = "他悄悄地进来。",
        options = listOf(
            "Dia masuk dengan diam-diam.",
            "Benda yang terlalu berat tidak dapat ditahan meja.",
            "Kakak laki-laki sangat tinggi besar.",
            "Rumah saya berjarak hanya sepuluh menit dari sekolah."
        )
    ),

    Exercise(
        id = "u174_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak laki-laki sangat tinggi besar.",
        targetHanzi = "哥哥 非常 高大。",
        targetPinyin = "Gēge fēicháng gāodà.",
        wordChips = listOf("非常:fēicháng", "高大。:gāodà.", "哥哥:Gēge"),
        correctAnswer = "哥哥,非常,高大。",
        illustrationRes = 0,
        audioToSpeak = "哥哥非常高大。"
    ),

    Exercise(
        id = "u174_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia masuk dengan diam-diam.",
        targetHanzi = "他 悄悄 地 进来。",
        targetPinyin = "Tā qiāoqiāo de jìnlái.",
        wordChips = listOf("他:Tā", "悄悄:qiāoqiāo", "进来。:jìnlái.", "地:de"),
        correctAnswer = "他,悄悄,地,进来。",
        audioToSpeak = "他悄悄地进来。"
    )
)

val bab174Stage7Part2Exercises = listOf(
    Exercise(
        id = "u174_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高大",
        targetPinyin = "gāodà",
        targetTranslation = "Tinggi besar",
        correctAnswer = "Tinggi besar",
        audioToSpeak = "高大",
        pictureOptions = listOf(
            PictureOption("u174_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u174_s7_p2_opt1_1", "Tinggi besar", "", R.drawable.art_body_height, true),
            PictureOption("u174_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u174_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u174_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悄悄",
        targetPinyin = "qiāoqiāo",
        targetTranslation = "Diam-diam / pelan-pelan",
        correctAnswer = "Diam-diam / pelan-pelan",
        audioToSpeak = "悄悄",
        pictureOptions = listOf(
            PictureOption("u174_s7_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u174_s7_p2_opt2_1", "Diam-diam / pelan-pelan", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u174_s7_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u174_s7_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u174_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "隔",
        targetPinyin = "gé",
        targetTranslation = "Memisahkan / berjarak",
        correctAnswer = "Memisahkan / berjarak",
        audioToSpeak = "隔",
        pictureOptions = listOf(
            PictureOption("u174_s7_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u174_s7_p2_q3_pc1_opt2", "Memisahkan / berjarak", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u174_s7_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u174_s7_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u174_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u174_s7_p2_m3_1", "隔", "gé", "Memisahkan / berjarak"),
            MatchPairItem("u174_s7_p2_m3_2", "高大", "gāodà", "Tinggi besar"),
            MatchPairItem("u174_s7_p2_m3_3", "悄悄", "qiāoqiāo", "Diam-diam / pelan-pelan")
        )
    ),

    Exercise(
        id = "u174_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tinggi besar",
        sentenceWithBlank = "高大 (________)",
        targetHanzi = "高大",
        targetPinyin = "gāodà",
        correctAnswer = "gaoda",
        keyboardKeys = listOf("g", "a", "o", "d", "e", "i", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "高大"
    ),

    Exercise(
        id = "u174_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diam-diam / pelan-pelan",
        sentenceWithBlank = "悄悄 (________)",
        targetHanzi = "悄悄",
        targetPinyin = "qiāoqiāo",
        correctAnswer = "qiaoqiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "悄悄"
    ),

    Exercise(
        id = "u174_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家 隔 学校 只有 十 分钟。",
        targetPinyin = "Wǒjiā gé xuéxiào zhǐyǒu shí fēnzhōng.",
        targetTranslation = "Rumah saya berjarak hanya sepuluh menit dari sekolah.",
        correctAnswer = "Rumah saya berjarak hanya sepuluh menit dari sekolah.",
        audioToSpeak = "我家隔学校只有十分钟。",
        options = listOf(
            "Rumah saya berjarak hanya sepuluh menit dari sekolah.",
            "Di sini ada banyak produk khas daerah.",
            "Silakan bayar menggunakan Renminbi.",
            "Sekolah kami memakai seragam sekolah yang seragam."
        )
    ),

    Exercise(
        id = "u174_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 睡着了， 我们 悄悄 出去。",
        targetPinyin = "Dìdi shuìzháole, wǒmen qiāoqiāo chūqù.",
        targetTranslation = "Adik sudah tertidur, mari kita keluar pelan-pelan.",
        correctAnswer = "Adik sudah tertidur, mari kita keluar pelan-pelan.",
        illustrationRes = 0,
        audioToSpeak = "弟弟睡着了，我们悄悄出去。",
        options = listOf(
            "Adik sudah tertidur, mari kita keluar pelan-pelan.",
            "Kakak laki-laki sangat tinggi besar.",
            "Dia masuk dengan diam-diam.",
            "Rumah saya berjarak hanya sepuluh menit dari sekolah."
        )
    ),

    Exercise(
        id = "u174_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah saya berjarak hanya sepuluh menit dari sekolah.",
        targetHanzi = "我家 隔 学校 只有 十 分钟。",
        targetPinyin = "Wǒjiā gé xuéxiào zhǐyǒu shí fēnzhōng.",
        wordChips = listOf("只有:zhǐyǒu", "分钟。:fēnzhōng.", "隔:gé", "十:shí", "我家:Wǒjiā", "学校:xuéxiào"),
        correctAnswer = "我家,隔,学校,只有,十,分钟。",
        illustrationRes = 0,
        audioToSpeak = "我家隔学校只有十分钟。"
    ),

    Exercise(
        id = "u174_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik sudah tertidur, mari kita keluar pelan-pelan.",
        targetHanzi = "弟弟 睡着了， 我们 悄悄 出去。",
        targetPinyin = "Dìdi shuìzháole, wǒmen qiāoqiāo chūqù.",
        wordChips = listOf("出去。:chūqù.", "我们:wǒmen", "睡着了，:shuìzháole,", "弟弟:Dìdi", "悄悄:qiāoqiāo"),
        correctAnswer = "弟弟,睡着了，,我们,悄悄,出去。",
        audioToSpeak = "弟弟睡着了，我们悄悄出去。"
    )
)
