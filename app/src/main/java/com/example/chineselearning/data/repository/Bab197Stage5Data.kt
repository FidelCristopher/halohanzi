package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab197Stage5Part1Exercises = listOf(
    Exercise(
        id = "u197_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟这学期学习非常用功",
        targetPinyin = "Dìdi zhè xuéqī xuéxí fēicháng yònggōng",
        targetTranslation = "Adik semester ini belajar sangat giat.",
        dialogueSpeakerText = "恭喜你被心仪的公司正式录用了",
        dialogueSpeakerPinyin = "Gōngxǐ nǐ bèi xīnyí de gōngsī zhèngshì lùyòng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学期:xuéqī", "这:zhè", "非常:fēicháng", "弟弟:Dìdi", "用功:yònggōng", "学习:xuéxí"),
        correctAnswer = "弟弟,这,学期,学习,非常,用功",
        audioToSpeak = "弟弟这学期学习非常用功"
    ),
    Exercise(
        id = "u197_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "恭喜你被心仪的公司正式录用了",
        targetPinyin = "Gōngxǐ nǐ bèi xīnyí de gōngsī zhèngshì lùyòng le",
        targetTranslation = "Selamat kamu resmi diterima di perusahaan impian.",
        dialogueSpeakerText = "弟弟这学期学习非常用功",
        dialogueSpeakerPinyin = "Dìdi zhè xuéqī xuéxí fēicháng yònggōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("恭喜:Gōngxǐ", "了:le", "被:bèi", "录用:lùyòng", "你:nǐ", "正式:zhèngshì", "的:de", "心仪:xīnyí", "公司:gōngsī"),
        correctAnswer = "恭喜,你,被,心仪,的,公司,正式,录用,了",
        audioToSpeak = "恭喜你被心仪的公司正式录用了"
    ),
    Exercise(
        id = "u197_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟这学期学习非常用功",
        targetPinyin = "Dìdi zhè xuéqī xuéxí fēicháng yònggōng",
        targetTranslation = "Adik semester ini belajar sangat giat.",
        sentenceWithBlank = "____ 这 学期 学习 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "用功:yònggōng", "学期:xuéqī", "这:zhè"),
        correctAnswer = "弟弟,用功",
        audioToSpeak = "弟弟这学期学习非常用功"
    ),
    Exercise(
        id = "u197_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "恭喜你被心仪的公司正式录用了",
        targetPinyin = "Gōngxǐ nǐ bèi xīnyí de gōngsī zhèngshì lùyòng le",
        targetTranslation = "Selamat kamu resmi diterima di perusahaan impian.",
        sentenceWithBlank = "____ 你 被 心仪 的 公司 正式 录用 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("恭喜:Gōngxǐ", "了:le", "被:bèi", "录用:lùyòng"),
        correctAnswer = "恭喜,了",
        audioToSpeak = "恭喜你被心仪的公司正式录用了"
    ),
    Exercise(
        id = "u197_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用功",
        targetPinyin = "yònggōng",
        targetTranslation = "giat / tekun belajar",
        correctAnswer = "giat / tekun belajar",
        audioToSpeak = "用功",
        pictureOptions = listOf(
            PictureOption("u197_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u197_s5_p1_opt1_1", "giat / tekun belajar", "", R.drawable.art_edu_study, true),
            PictureOption("u197_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u197_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u197_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录用",
        targetPinyin = "lùyòng",
        targetTranslation = "menerima (pegawai)",
        correctAnswer = "menerima (pegawai)",
        audioToSpeak = "录用",
        pictureOptions = listOf(
            PictureOption("u197_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u197_s5_p1_opt2_1", "menerima (pegawai)", "", R.drawable.art_edu_notebook, true),
            PictureOption("u197_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u197_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u197_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专用",
        targetPinyin = "zhuānyòng",
        targetTranslation = "khusus untuk",
        correctAnswer = "khusus untuk",
        audioToSpeak = "专用",
        pictureOptions = listOf(
            PictureOption("u197_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u197_s5_p1_q3_pc1_opt2", "khusus untuk", "", R.drawable.art_edu_study, true),
            PictureOption("u197_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u197_s5_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u197_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s5_p1_m3_1", "用功", "yònggōng", "giat / tekun belajar"),
            MatchPairItem("u197_s5_p1_m3_2", "录用", "lùyòng", "menerima (pegawai)"),
            MatchPairItem("u197_s5_p1_m3_3", "专用", "zhuānyòng", "khusus untuk")
        )
    ),

    Exercise(
        id = "u197_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "giat / tekun belajar",
        sentenceWithBlank = "用功 (________)",
        targetHanzi = "用功",
        targetPinyin = "yònggōng",
        correctAnswer = "yonggong",
        keyboardKeys = listOf("y", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "用功"
    ),

    Exercise(
        id = "u197_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima (pegawai)",
        sentenceWithBlank = "录用 (________)",
        targetHanzi = "录用",
        targetPinyin = "lùyòng",
        correctAnswer = "luyong",
        keyboardKeys = listOf("l", "u", "y", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "录用"
    ),

    Exercise(
        id = "u197_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 这 学期 学习 非常 用功",
        targetPinyin = "Dìdi zhè xuéqī xuéxí fēicháng yònggōng",
        targetTranslation = "Adik semester ini belajar sangat giat.",
        correctAnswer = "Adik semester ini belajar sangat giat.",
        audioToSpeak = "弟弟这学期学习非常用功",
        options = listOf(
            "Adik semester ini belajar sangat giat.",
            "Teh panas biarkan hangat dulu baru diminum agar tidak melepuh.",
            "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
            "Teknisi bekerja siang malam akhirnya memperbaiki jembatan."
        )
    ),

    Exercise(
        id = "u197_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "恭喜 你 被 心仪 的 公司 正式 录用 了",
        targetPinyin = "Gōngxǐ nǐ bèi xīnyí de gōngsī zhèngshì lùyòng le",
        targetTranslation = "Selamat kamu resmi diterima di perusahaan impian.",
        correctAnswer = "Selamat kamu resmi diterima di perusahaan impian.",
        illustrationRes = 0,
        audioToSpeak = "恭喜你被心仪的公司正式录用了",
        options = listOf(
            "Selamat kamu resmi diterima di perusahaan impian.",
            "Jalur ini khusus untuk bus umum.",
            "Asal sehari-hari giat belajar, saat ujian tidak perlu panik.",
            "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang."
        )
    ),

    Exercise(
        id = "u197_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik semester ini belajar sangat giat.",
        targetHanzi = "弟弟 这 学期 学习 非常 用功",
        targetPinyin = "Dìdi zhè xuéqī xuéxí fēicháng yònggōng",
        wordChips = listOf("学期:xuéqī", "这:zhè", "非常:fēicháng", "弟弟:Dìdi", "用功:yònggōng", "学习:xuéxí"),
        correctAnswer = "弟弟,这,学期,学习,非常,用功",
        illustrationRes = 0,
        audioToSpeak = "弟弟这学期学习非常用功"
    ),

    Exercise(
        id = "u197_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat kamu resmi diterima di perusahaan impian.",
        targetHanzi = "恭喜 你 被 心仪 的 公司 正式 录用 了",
        targetPinyin = "Gōngxǐ nǐ bèi xīnyí de gōngsī zhèngshì lùyòng le",
        wordChips = listOf("恭喜:Gōngxǐ", "了:le", "被:bèi", "录用:lùyòng", "你:nǐ", "正式:zhèngshì", "的:de", "心仪:xīnyí", "公司:gōngsī"),
        correctAnswer = "恭喜,你,被,心仪,的,公司,正式,录用,了",
        audioToSpeak = "恭喜你被心仪的公司正式录用了"
    )
)

val bab197Stage5Part2Exercises = listOf(
    Exercise(
        id = "u197_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录用",
        targetPinyin = "lùyòng",
        targetTranslation = "menerima (pegawai)",
        correctAnswer = "menerima (pegawai)",
        audioToSpeak = "录用",
        pictureOptions = listOf(
            PictureOption("u197_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u197_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u197_s5_p2_opt1_1", "menerima (pegawai)", "", R.drawable.art_edu_notebook, true),
            PictureOption("u197_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u197_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专用",
        targetPinyin = "zhuānyòng",
        targetTranslation = "khusus untuk",
        correctAnswer = "khusus untuk",
        audioToSpeak = "专用",
        pictureOptions = listOf(
            PictureOption("u197_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u197_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u197_s5_p2_opt2_1", "khusus untuk", "", R.drawable.art_edu_study, true),
            PictureOption("u197_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u197_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用功",
        targetPinyin = "yònggōng",
        targetTranslation = "giat / tekun belajar",
        correctAnswer = "giat / tekun belajar",
        audioToSpeak = "用功",
        pictureOptions = listOf(
            PictureOption("u197_s5_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u197_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u197_s5_p2_q3_pc1_opt4", "giat / tekun belajar", "", R.drawable.art_edu_study, true),
            PictureOption("u197_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u197_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u197_s5_p2_m3_1", "用功", "yònggōng", "giat / tekun belajar"),
            MatchPairItem("u197_s5_p2_m3_2", "录用", "lùyòng", "menerima (pegawai)"),
            MatchPairItem("u197_s5_p2_m3_3", "专用", "zhuānyòng", "khusus untuk")
        )
    ),

    Exercise(
        id = "u197_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima (pegawai)",
        sentenceWithBlank = "录用 (________)",
        targetHanzi = "录用",
        targetPinyin = "lùyòng",
        correctAnswer = "luyong",
        keyboardKeys = listOf("l", "u", "y", "o", "n", "g", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "录用"
    ),

    Exercise(
        id = "u197_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khusus untuk",
        sentenceWithBlank = "专用 (________)",
        targetHanzi = "专用",
        targetPinyin = "zhuānyòng",
        correctAnswer = "zhuanyong",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "y", "o", "g", "e", "i", "s", "t"),
        audioToSpeak = "专用"
    ),

    Exercise(
        id = "u197_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 车道 是 公交车 专用 的",
        targetPinyin = "Zhètiáo chēdào shì gōngjiāochē zhuānyòng de",
        targetTranslation = "Jalur ini khusus untuk bus umum.",
        correctAnswer = "Jalur ini khusus untuk bus umum.",
        audioToSpeak = "这条车道是公交车专用的",
        options = listOf(
            "Jalur ini khusus untuk bus umum.",
            "Beberapa hari lalu kebijakan baru ini resmi berlaku.",
            "Teknisi bekerja siang malam akhirnya memperbaiki jembatan.",
            "Seiring kemajuan teknologi hidup kian hari makin praktis."
        )
    ),

    Exercise(
        id = "u197_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 平时 用功 考试 就 不用 慌",
        targetPinyin = "Zhǐyào píngshí yònggōng kǎoshì jiù búyòng huāng",
        targetTranslation = "Asal sehari-hari giat belajar, saat ujian tidak perlu panik.",
        correctAnswer = "Asal sehari-hari giat belajar, saat ujian tidak perlu panik.",
        illustrationRes = 0,
        audioToSpeak = "只要平时用功考试就不用慌",
        options = listOf(
            "Asal sehari-hari giat belajar, saat ujian tidak perlu panik.",
            "Jalur ini khusus untuk bus umum.",
            "Setelah penerbangan tertunda maskapai memberi kompensasi penumpang.",
            "Setelah diskusi semua merasa rencana ini sangat layak."
        )
    ),

    Exercise(
        id = "u197_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalur ini khusus untuk bus umum.",
        targetHanzi = "这条 车道 是 公交车 专用 的",
        targetPinyin = "Zhètiáo chēdào shì gōngjiāochē zhuānyòng de",
        wordChips = listOf("车道:chēdào", "公交车:gōngjiāochē", "这条:Zhètiáo", "的:de", "专用:zhuānyòng", "是:shì"),
        correctAnswer = "这条,车道,是,公交车,专用,的",
        illustrationRes = 0,
        audioToSpeak = "这条车道是公交车专用的"
    ),

    Exercise(
        id = "u197_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asal sehari-hari giat belajar, saat ujian tidak perlu panik.",
        targetHanzi = "只要 平时 用功 考试 就 不用 慌",
        targetPinyin = "Zhǐyào píngshí yònggōng kǎoshì jiù búyòng huāng",
        wordChips = listOf("平时:píngshí", "用功:yònggōng", "慌:huāng", "就:jiù", "只要:Zhǐyào", "不用:búyòng", "考试:kǎoshì"),
        correctAnswer = "只要,平时,用功,考试,就,不用,慌",
        audioToSpeak = "只要平时用功考试就不用慌"
    )
)
