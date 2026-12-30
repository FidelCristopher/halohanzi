package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage2Part1Exercises = listOf(
    Exercise(
        id = "u143_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公园在市中心。",
        targetPinyin = "Gōngyuán zài shì zhōngxīn.",
        targetTranslation = "Taman ada di pusat kota.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "中心。:zhōngxīn.", "市:shì", "公园:Gōngyuán"),
        correctAnswer = "公园,在,市,中心。",
        audioToSpeak = "公园在市中心。"
    ),
    Exercise(
        id = "u143_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们住在高处。",
        targetPinyin = "Wǒmen zhù zài gāo chù.",
        targetTranslation = "Kami tinggal di tempat tinggi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("高:gāo", "处。:chù.", "住:zhù", "我们:Wǒmen", "在:zài"),
        correctAnswer = "我们,住,在,高,处。",
        audioToSpeak = "我们住在高处。"
    ),
    Exercise(
        id = "u143_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公园在市中心。",
        targetPinyin = "Gōngyuán zài shì zhōngxīn.",
        targetTranslation = "Taman ada di pusat kota.",
        sentenceWithBlank = "____ 在 市 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公园:Gōngyuán", "中心。:zhōngxīn.", "在:zài", "市:shì"),
        correctAnswer = "公园,中心。",
        audioToSpeak = "公园在市中心。"
    ),
    Exercise(
        id = "u143_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们住在高处。",
        targetPinyin = "Wǒmen zhù zài gāo chù.",
        targetTranslation = "Kami tinggal di tempat tinggi.",
        sentenceWithBlank = "____ 住 在 高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "处。:chù.", "高:gāo", "住:zhù"),
        correctAnswer = "我们,处。",
        audioToSpeak = "我们住在高处。"
    ),
    Exercise(
        id = "u143_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中心",
        targetPinyin = "zhōngxīn",
        targetTranslation = "pusat, tengah",
        correctAnswer = "pusat, tengah",
        audioToSpeak = "中心",
        pictureOptions = listOf(
            PictureOption("u143_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u143_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s2_p1_opt1_1", "pusat, tengah", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u143_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当中",
        targetPinyin = "dāngzhōng",
        targetTranslation = "di tengah, di antara",
        correctAnswer = "di tengah, di antara",
        audioToSpeak = "当中",
        pictureOptions = listOf(
            PictureOption("u143_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u143_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u143_s2_p1_opt2_1", "di tengah, di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u143_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u143_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处",
        targetPinyin = "chù",
        targetTranslation = "tempat, lokasi",
        correctAnswer = "tempat, lokasi",
        audioToSpeak = "处",
        pictureOptions = listOf(
            PictureOption("u143_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u143_s2_p1_q3_pc1_opt3", "tempat, lokasi", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u143_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s2_p1_m3_1", "中心", "zhōngxīn", "pusat, tengah"),
            MatchPairItem("u143_s2_p1_m3_2", "当中", "dāngzhōng", "di tengah, di antara"),
            MatchPairItem("u143_s2_p1_m3_3", "处", "chù", "tempat, lokasi")
        )
    ),

    Exercise(
        id = "u143_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusat, tengah",
        sentenceWithBlank = "中心 (________)",
        targetHanzi = "中心",
        targetPinyin = "zhōngxīn",
        correctAnswer = "zhongxin",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "x", "i", "a", "e", "u", "s", "t"),
        audioToSpeak = "中心"
    ),

    Exercise(
        id = "u143_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah, di antara",
        sentenceWithBlank = "当中 (________)",
        targetHanzi = "当中",
        targetPinyin = "dāngzhōng",
        correctAnswer = "dangzhong",
        keyboardKeys = listOf("d", "a", "n", "g", "z", "h", "o", "e", "i", "u", "s", "t"),
        audioToSpeak = "当中"
    ),

    Exercise(
        id = "u143_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 在 市 中心。",
        targetPinyin = "Gōngyuán zài shì zhōngxīn.",
        targetTranslation = "Taman ada di pusat kota.",
        correctAnswer = "Taman ada di pusat kota.",
        audioToSpeak = "公园在市中心。",
        options = listOf(
            "Taman ada di pusat kota.",
            "Di antara teman sekelas, siapa yang berlari paling cepat?",
            "Di tengah alun-alun ada sebuah jam besar.",
            "Ruang kamar ini sangat besar."
        )
    ),

    Exercise(
        id = "u143_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 住 在 高 处。",
        targetPinyin = "Wǒmen zhù zài gāo chù.",
        targetTranslation = "Kami tinggal di tempat tinggi.",
        correctAnswer = "Kami tinggal di tempat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "我们住在高处。",
        options = listOf(
            "Kami tinggal di tempat tinggi.",
            "Pesawat terbang di udara.",
            "Permukaan meja dilap dengan sangat bersih.",
            "Kita membutuhkan lebih banyak ruang bebas."
        )
    ),

    Exercise(
        id = "u143_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman ada di pusat kota.",
        targetHanzi = "公园 在 市 中心。",
        targetPinyin = "Gōngyuán zài shì zhōngxīn.",
        wordChips = listOf("在:zài", "中心。:zhōngxīn.", "市:shì", "公园:Gōngyuán"),
        correctAnswer = "公园,在,市,中心。",
        illustrationRes = 0,
        audioToSpeak = "公园在市中心。"
    ),

    Exercise(
        id = "u143_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami tinggal di tempat tinggi.",
        targetHanzi = "我们 住 在 高 处。",
        targetPinyin = "Wǒmen zhù zài gāo chù.",
        wordChips = listOf("高:gāo", "处。:chù.", "住:zhù", "我们:Wǒmen", "在:zài"),
        correctAnswer = "我们,住,在,高,处。",
        audioToSpeak = "我们住在高处。"
    )
)

val bab143Stage2Part2Exercises = listOf(
    Exercise(
        id = "u143_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当中",
        targetPinyin = "dāngzhōng",
        targetTranslation = "di tengah, di antara",
        correctAnswer = "di tengah, di antara",
        audioToSpeak = "当中",
        pictureOptions = listOf(
            PictureOption("u143_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u143_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u143_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u143_s2_p2_opt1_1", "di tengah, di antara", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u143_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处",
        targetPinyin = "chù",
        targetTranslation = "tempat, lokasi",
        correctAnswer = "tempat, lokasi",
        audioToSpeak = "处",
        pictureOptions = listOf(
            PictureOption("u143_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u143_s2_p2_opt2_1", "tempat, lokasi", "", R.drawable.art_digi_camera, true),
            PictureOption("u143_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u143_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u143_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中心",
        targetPinyin = "zhōngxīn",
        targetTranslation = "pusat, tengah",
        correctAnswer = "pusat, tengah",
        audioToSpeak = "中心",
        pictureOptions = listOf(
            PictureOption("u143_s2_p2_q3_pc1_opt4", "pusat, tengah", "", R.drawable.art_med_healthy, true),
            PictureOption("u143_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s2_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u143_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s2_p2_m3_1", "中心", "zhōngxīn", "pusat, tengah"),
            MatchPairItem("u143_s2_p2_m3_2", "当中", "dāngzhōng", "di tengah, di antara"),
            MatchPairItem("u143_s2_p2_m3_3", "处", "chù", "tempat, lokasi")
        )
    ),

    Exercise(
        id = "u143_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di tengah, di antara",
        sentenceWithBlank = "当中 (________)",
        targetHanzi = "当中",
        targetPinyin = "dāngzhōng",
        correctAnswer = "dangzhong",
        keyboardKeys = listOf("d", "a", "n", "g", "z", "h", "o", "e", "i", "u", "s", "t"),
        audioToSpeak = "当中"
    ),

    Exercise(
        id = "u143_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat, lokasi",
        sentenceWithBlank = "处 (________)",
        targetHanzi = "处",
        targetPinyin = "chù",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "处"
    ),

    Exercise(
        id = "u143_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "同学 当中 谁 跑 最 快？",
        targetPinyin = "Tóngxué dāngzhōng shéi pǎo zuì kuài?",
        targetTranslation = "Di antara teman sekelas, siapa yang berlari paling cepat?",
        correctAnswer = "Di antara teman sekelas, siapa yang berlari paling cepat?",
        audioToSpeak = "同学当中谁跑最快？",
        options = listOf(
            "Di antara teman sekelas, siapa yang berlari paling cepat?",
            "Di tengah alun-alun ada sebuah jam besar.",
            "Ruang kamar ini sangat besar.",
            "Pesawat terbang di udara."
        )
    ),

    Exercise(
        id = "u143_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "广场 中心 有 一座 大 钟。",
        targetPinyin = "Guǎngchǎng zhōngxīn yǒu yīzuò dà zhōng.",
        targetTranslation = "Di tengah alun-alun ada sebuah jam besar.",
        correctAnswer = "Di tengah alun-alun ada sebuah jam besar.",
        illustrationRes = 0,
        audioToSpeak = "广场中心有一座大钟。",
        options = listOf(
            "Di tengah alun-alun ada sebuah jam besar.",
            "Permukaan meja dilap dengan sangat bersih.",
            "Kita membutuhkan lebih banyak ruang bebas.",
            "Kotak ini berbentuk persegi."
        )
    ),

    Exercise(
        id = "u143_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di antara teman sekelas, siapa yang berlari paling cepat?",
        targetHanzi = "同学 当中 谁 跑 最 快？",
        targetPinyin = "Tóngxué dāngzhōng shéi pǎo zuì kuài?",
        wordChips = listOf("谁:shéi", "同学:Tóngxué", "跑:pǎo", "快？:kuài?", "最:zuì", "当中:dāngzhōng"),
        correctAnswer = "同学,当中,谁,跑,最,快？",
        illustrationRes = 0,
        audioToSpeak = "同学当中谁跑最快？"
    ),

    Exercise(
        id = "u143_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di tengah alun-alun ada sebuah jam besar.",
        targetHanzi = "广场 中心 有 一座 大 钟。",
        targetPinyin = "Guǎngchǎng zhōngxīn yǒu yīzuò dà zhōng.",
        wordChips = listOf("大:dà", "广场:Guǎngchǎng", "钟。:zhōng.", "一座:yīzuò", "有:yǒu", "中心:zhōngxīn"),
        correctAnswer = "广场,中心,有,一座,大,钟。",
        audioToSpeak = "广场中心有一座大钟。"
    )
)
