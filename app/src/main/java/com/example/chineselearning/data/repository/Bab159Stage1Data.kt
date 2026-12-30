package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab159Stage1Part1Exercises = listOf(
    Exercise(
        id = "u159_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是大企业。",
        targetPinyin = "Zhè shì dà qǐyè.",
        targetTranslation = "Ini adalah perusahaan besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大:dà", "企业。:qǐyè.", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,大,企业。",
        audioToSpeak = "这是大企业。"
    ),
    Exercise(
        id = "u159_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "旅游产业发展很快。",
        targetPinyin = "Lǚyóu chǎnyè fāzhǎn hěn kuài.",
        targetTranslation = "Industri pariwisata berkembang sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "发展:fāzhǎn", "快。:kuài.", "产业:chǎnyè", "旅游:Lǚyóu"),
        correctAnswer = "旅游,产业,发展,很,快。",
        audioToSpeak = "旅游产业发展很快。"
    ),
    Exercise(
        id = "u159_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是大企业。",
        targetPinyin = "Zhè shì dà qǐyè.",
        targetTranslation = "Ini adalah perusahaan besar.",
        sentenceWithBlank = "____ 是 大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "企业。:qǐyè.", "大:dà", "是:shì"),
        correctAnswer = "这,企业。",
        audioToSpeak = "这是大企业。"
    ),
    Exercise(
        id = "u159_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "旅游产业发展很快。",
        targetPinyin = "Lǚyóu chǎnyè fāzhǎn hěn kuài.",
        targetTranslation = "Industri pariwisata berkembang sangat cepat.",
        sentenceWithBlank = "____ 产业 发展 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("旅游:Lǚyóu", "快。:kuài.", "很:hěn", "发展:fāzhǎn"),
        correctAnswer = "旅游,快。",
        audioToSpeak = "旅游产业发展很快。"
    ),
    Exercise(
        id = "u159_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "企业",
        targetPinyin = "qǐyè",
        targetTranslation = "Perusahaan / korporasi",
        correctAnswer = "Perusahaan / korporasi",
        audioToSpeak = "企业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s1_p1_opt1_1", "Perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u159_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u159_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u159_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产业",
        targetPinyin = "chǎnyè",
        targetTranslation = "Industri / sektor usaha",
        correctAnswer = "Industri / sektor usaha",
        audioToSpeak = "产业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u159_s1_p1_opt2_1", "Industri / sektor usaha", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u159_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u159_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u159_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工业",
        targetPinyin = "gōngyè",
        targetTranslation = "Industri manufaktur",
        correctAnswer = "Industri manufaktur",
        audioToSpeak = "工业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u159_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u159_s1_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s1_p1_q3_pc1_opt3", "Industri manufaktur", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u159_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s1_p1_m3_1", "企业", "qǐyè", "Perusahaan / korporasi"),
            MatchPairItem("u159_s1_p1_m3_2", "产业", "chǎnyè", "Industri / sektor usaha"),
            MatchPairItem("u159_s1_p1_m3_3", "工业", "gōngyè", "Industri manufaktur")
        )
    ),

    Exercise(
        id = "u159_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perusahaan / korporasi",
        sentenceWithBlank = "企业 (________)",
        targetHanzi = "企业",
        targetPinyin = "qǐyè",
        correctAnswer = "qiye",
        keyboardKeys = listOf("q", "i", "y", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "企业"
    ),

    Exercise(
        id = "u159_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Industri / sektor usaha",
        sentenceWithBlank = "产业 (________)",
        targetHanzi = "产业",
        targetPinyin = "chǎnyè",
        correctAnswer = "chanye",
        keyboardKeys = listOf("c", "h", "a", "n", "y", "e", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "产业"
    ),

    Exercise(
        id = "u159_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 大 企业。",
        targetPinyin = "Zhè shì dà qǐyè.",
        targetTranslation = "Ini adalah perusahaan besar.",
        correctAnswer = "Ini adalah perusahaan besar.",
        audioToSpeak = "这是大企业。",
        options = listOf(
            "Ini adalah perusahaan besar.",
            "Di sini menghasilkan teh yang enak.",
            "Pabrik memproduksi mobil.",
            "Hasil produksi apel tahun ini sangat tinggi."
        )
    ),

    Exercise(
        id = "u159_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "旅游 产业 发展 很 快。",
        targetPinyin = "Lǚyóu chǎnyè fāzhǎn hěn kuài.",
        targetTranslation = "Industri pariwisata berkembang sangat cepat.",
        correctAnswer = "Industri pariwisata berkembang sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "旅游产业发展很快。",
        options = listOf(
            "Industri pariwisata berkembang sangat cepat.",
            "Hasil produksi apel tahun ini sangat tinggi.",
            "Pabrik ini memproduksi ponsel.",
            "Mereka sedang membangun jembatan."
        )
    ),

    Exercise(
        id = "u159_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah perusahaan besar.",
        targetHanzi = "这 是 大 企业。",
        targetPinyin = "Zhè shì dà qǐyè.",
        wordChips = listOf("大:dà", "企业。:qǐyè.", "这:Zhè", "是:shì"),
        correctAnswer = "这,是,大,企业。",
        illustrationRes = 0,
        audioToSpeak = "这是大企业。"
    ),

    Exercise(
        id = "u159_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Industri pariwisata berkembang sangat cepat.",
        targetHanzi = "旅游 产业 发展 很 快。",
        targetPinyin = "Lǚyóu chǎnyè fāzhǎn hěn kuài.",
        wordChips = listOf("很:hěn", "发展:fāzhǎn", "快。:kuài.", "产业:chǎnyè", "旅游:Lǚyóu"),
        correctAnswer = "旅游,产业,发展,很,快。",
        audioToSpeak = "旅游产业发展很快。"
    )
)

val bab159Stage1Part2Exercises = listOf(
    Exercise(
        id = "u159_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产业",
        targetPinyin = "chǎnyè",
        targetTranslation = "Industri / sektor usaha",
        correctAnswer = "Industri / sektor usaha",
        audioToSpeak = "产业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u159_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u159_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u159_s1_p2_opt1_1", "Industri / sektor usaha", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u159_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工业",
        targetPinyin = "gōngyè",
        targetTranslation = "Industri manufaktur",
        correctAnswer = "Industri manufaktur",
        audioToSpeak = "工业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u159_s1_p2_opt2_1", "Industri manufaktur", "", R.drawable.art_edu_school, true),
            PictureOption("u159_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u159_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u159_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "企业",
        targetPinyin = "qǐyè",
        targetTranslation = "Perusahaan / korporasi",
        correctAnswer = "Perusahaan / korporasi",
        audioToSpeak = "企业",
        pictureOptions = listOf(
            PictureOption("u159_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u159_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u159_s1_p2_q3_pc1_opt3", "Perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u159_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u159_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u159_s1_p2_m3_1", "企业", "qǐyè", "Perusahaan / korporasi"),
            MatchPairItem("u159_s1_p2_m3_2", "产业", "chǎnyè", "Industri / sektor usaha"),
            MatchPairItem("u159_s1_p2_m3_3", "工业", "gōngyè", "Industri manufaktur")
        )
    ),

    Exercise(
        id = "u159_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Industri / sektor usaha",
        sentenceWithBlank = "产业 (________)",
        targetHanzi = "产业",
        targetPinyin = "chǎnyè",
        correctAnswer = "chanye",
        keyboardKeys = listOf("c", "h", "a", "n", "y", "e", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "产业"
    ),

    Exercise(
        id = "u159_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Industri manufaktur",
        sentenceWithBlank = "工业 (________)",
        targetHanzi = "工业",
        targetPinyin = "gōngyè",
        correctAnswer = "gongye",
        keyboardKeys = listOf("g", "o", "n", "y", "e", "a", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "工业"
    ),

    Exercise(
        id = "u159_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 城市 的 工业 很 发达。",
        targetPinyin = "Zhège chéngshì de gōngyè hěn fādá.",
        targetTranslation = "Industri manufaktur kota ini sangat maju.",
        correctAnswer = "Industri manufaktur kota ini sangat maju.",
        audioToSpeak = "这个城市的工业很发达。",
        options = listOf(
            "Industri manufaktur kota ini sangat maju.",
            "Pabrik memproduksi mobil.",
            "Hasil produksi apel tahun ini sangat tinggi.",
            "Pabrik ini memproduksi ponsel."
        )
    ),

    Exercise(
        id = "u159_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很多 年轻人 去 大 企业 工作。",
        targetPinyin = "Hěnduō niánqīngrén qù dà qǐyè gōngzuò.",
        targetTranslation = "Banyak anak muda bekerja di perusahaan besar.",
        correctAnswer = "Banyak anak muda bekerja di perusahaan besar.",
        illustrationRes = 0,
        audioToSpeak = "很多年轻人去大企业工作。",
        options = listOf(
            "Banyak anak muda bekerja di perusahaan besar.",
            "Pabrik ini memproduksi ponsel.",
            "Mereka sedang membangun jembatan.",
            "Saya bisa membuat kue."
        )
    ),

    Exercise(
        id = "u159_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Industri manufaktur kota ini sangat maju.",
        targetHanzi = "这个 城市 的 工业 很 发达。",
        targetPinyin = "Zhège chéngshì de gōngyè hěn fādá.",
        wordChips = listOf("工业:gōngyè", "这个:Zhège", "城市:chéngshì", "的:de", "很:hěn", "发达。:fādá."),
        correctAnswer = "这个,城市,的,工业,很,发达。",
        illustrationRes = 0,
        audioToSpeak = "这个城市的工业很发达。"
    ),

    Exercise(
        id = "u159_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak anak muda bekerja di perusahaan besar.",
        targetHanzi = "很多 年轻人 去 大 企业 工作。",
        targetPinyin = "Hěnduō niánqīngrén qù dà qǐyè gōngzuò.",
        wordChips = listOf("企业:qǐyè", "很多:Hěnduō", "工作。:gōngzuò.", "去:qù", "大:dà", "年轻人:niánqīngrén"),
        correctAnswer = "很多,年轻人,去,大,企业,工作。",
        audioToSpeak = "很多年轻人去大企业工作。"
    )
)
