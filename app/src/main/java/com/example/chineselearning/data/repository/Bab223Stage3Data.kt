package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage3Part1Exercises = listOf(
    Exercise(
        id = "u223_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出国旅行记得带上万能电源转换插头",
        targetPinyin = "Chūguó lǚxíng jìde dài shàng wànnéng diànyuán zhuǎnhuàn chātóu",
        targetTranslation = "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
        dialogueSpeakerText = "新款笔记本电脑的散热性能非常出色",
        dialogueSpeakerPinyin = "Xīnkuǎn bǐjìběn diànnǎo de sànrè xìngnéng fēicháng chūsè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("插头:chātóu", "上:shàng", "万能:wànnéng", "电源:diànyuán", "出国:Chūguó", "带:dài", "转换:zhuǎnhuàn", "旅行:lǚxíng", "记得:jìde"),
        correctAnswer = "出国,旅行,记得,带,上,万能,电源,转换,插头",
        audioToSpeak = "出国旅行记得带上万能电源转换插头"
    ),
    Exercise(
        id = "u223_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新款笔记本电脑的散热性能非常出色",
        targetPinyin = "Xīnkuǎn bǐjìběn diànnǎo de sànrè xìngnéng fēicháng chūsè",
        targetTranslation = "Performa pendinginan laptop keluaran baru ini sangat unggul.",
        dialogueSpeakerText = "出国旅行记得带上万能电源转换插头",
        dialogueSpeakerPinyin = "Chūguó lǚxíng jìde dài shàng wànnéng diànyuán zhuǎnhuàn chātóu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("电脑:diànnǎo", "的:de", "性能:xìngnéng", "出色:chūsè", "散热:sànrè", "新款:Xīnkuǎn", "非常:fēicháng", "笔记本:bǐjìběn"),
        correctAnswer = "新款,笔记本,电脑,的,散热,性能,非常,出色",
        audioToSpeak = "新款笔记本电脑的散热性能非常出色"
    ),
    Exercise(
        id = "u223_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出国旅行记得带上万能电源转换插头",
        targetPinyin = "Chūguó lǚxíng jìde dài shàng wànnéng diànyuán zhuǎnhuàn chātóu",
        targetTranslation = "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
        sentenceWithBlank = "____ 旅行 记得 带 上 万能 电源 转换 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出国:Chūguó", "插头:chātóu", "上:shàng", "万能:wànnéng"),
        correctAnswer = "出国,插头",
        audioToSpeak = "出国旅行记得带上万能电源转换插头"
    ),
    Exercise(
        id = "u223_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新款笔记本电脑的散热性能非常出色",
        targetPinyin = "Xīnkuǎn bǐjìběn diànnǎo de sànrè xìngnéng fēicháng chūsè",
        targetTranslation = "Performa pendinginan laptop keluaran baru ini sangat unggul.",
        sentenceWithBlank = "____ 笔记本 电脑 的 散热 性能 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新款:Xīnkuǎn", "出色:chūsè", "电脑:diànnǎo", "的:de"),
        correctAnswer = "新款,出色",
        audioToSpeak = "新款笔记本电脑的散热性能非常出色"
    ),
    Exercise(
        id = "u223_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转换",
        targetPinyin = "zhuǎnhuàn",
        targetTranslation = "mengonversi / mengganti",
        correctAnswer = "mengonversi / mengganti",
        audioToSpeak = "转换",
        pictureOptions = listOf(
            PictureOption("u223_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u223_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u223_s3_p1_opt1_1", "mengonversi / mengganti", "", R.drawable.art_rel_care, true),
            PictureOption("u223_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u223_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性能",
        targetPinyin = "xìngnéng",
        targetTranslation = "performa",
        correctAnswer = "performa",
        audioToSpeak = "性能",
        pictureOptions = listOf(
            PictureOption("u223_s3_p1_opt2_1", "performa", "", R.drawable.art_digi_internet, true),
            PictureOption("u223_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u223_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u223_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u223_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发育",
        targetPinyin = "fāyù",
        targetTranslation = "tumbuh kembang",
        correctAnswer = "tumbuh kembang",
        audioToSpeak = "发育",
        pictureOptions = listOf(
            PictureOption("u223_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s3_p1_q3_pc1_opt2", "tumbuh kembang", "", R.drawable.art_med_healthy, true),
            PictureOption("u223_s3_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u223_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s3_p1_m3_1", "转换", "zhuǎnhuàn", "mengonversi / mengganti"),
            MatchPairItem("u223_s3_p1_m3_2", "性能", "xìngnéng", "performa"),
            MatchPairItem("u223_s3_p1_m3_3", "发育", "fāyù", "tumbuh kembang")
        )
    ),

    Exercise(
        id = "u223_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengonversi / mengganti",
        sentenceWithBlank = "转换 (________)",
        targetHanzi = "转换",
        targetPinyin = "zhuǎnhuàn",
        correctAnswer = "zhuanhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "转换"
    ),

    Exercise(
        id = "u223_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "performa",
        sentenceWithBlank = "性能 (________)",
        targetHanzi = "性能",
        targetPinyin = "xìngnéng",
        correctAnswer = "xingneng",
        keyboardKeys = listOf("x", "i", "n", "g", "e", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "性能"
    ),

    Exercise(
        id = "u223_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出国 旅行 记得 带 上 万能 电源 转换 插头",
        targetPinyin = "Chūguó lǚxíng jìde dài shàng wànnéng diànyuán zhuǎnhuàn chātóu",
        targetTranslation = "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
        correctAnswer = "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
        audioToSpeak = "出国旅行记得带上万能电源转换插头",
        options = listOf(
            "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
            "Es krim kalau tidak segera dimakan akan meleleh.",
            "Performa pendinginan laptop keluaran baru ini sangat unggul.",
            "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja."
        )
    ),

    Exercise(
        id = "u223_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新款 笔记本 电脑 的 散热 性能 非常 出色",
        targetPinyin = "Xīnkuǎn bǐjìběn diànnǎo de sànrè xìngnéng fēicháng chūsè",
        targetTranslation = "Performa pendinginan laptop keluaran baru ini sangat unggul.",
        correctAnswer = "Performa pendinginan laptop keluaran baru ini sangat unggul.",
        illustrationRes = 0,
        audioToSpeak = "新款笔记本电脑的散热性能非常出色",
        options = listOf(
            "Performa pendinginan laptop keluaran baru ini sangat unggul.",
            "Eksperimen seru membangkitkan kecintaan anak-anak pada sains.",
            "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
            "Menghadapi promo diskon kita harus tetap berbelanja rasional."
        )
    ),

    Exercise(
        id = "u223_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
        targetHanzi = "出国 旅行 记得 带 上 万能 电源 转换 插头",
        targetPinyin = "Chūguó lǚxíng jìde dài shàng wànnéng diànyuán zhuǎnhuàn chātóu",
        wordChips = listOf("插头:chātóu", "上:shàng", "万能:wànnéng", "电源:diànyuán", "出国:Chūguó", "带:dài", "转换:zhuǎnhuàn", "旅行:lǚxíng", "记得:jìde"),
        correctAnswer = "出国,旅行,记得,带,上,万能,电源,转换,插头",
        illustrationRes = 0,
        audioToSpeak = "出国旅行记得带上万能电源转换插头"
    ),

    Exercise(
        id = "u223_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Performa pendinginan laptop keluaran baru ini sangat unggul.",
        targetHanzi = "新款 笔记本 电脑 的 散热 性能 非常 出色",
        targetPinyin = "Xīnkuǎn bǐjìběn diànnǎo de sànrè xìngnéng fēicháng chūsè",
        wordChips = listOf("电脑:diànnǎo", "的:de", "性能:xìngnéng", "出色:chūsè", "散热:sànrè", "新款:Xīnkuǎn", "非常:fēicháng", "笔记本:bǐjìběn"),
        correctAnswer = "新款,笔记本,电脑,的,散热,性能,非常,出色",
        audioToSpeak = "新款笔记本电脑的散热性能非常出色"
    )
)

val bab223Stage3Part2Exercises = listOf(
    Exercise(
        id = "u223_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性能",
        targetPinyin = "xìngnéng",
        targetTranslation = "performa",
        correctAnswer = "performa",
        audioToSpeak = "性能",
        pictureOptions = listOf(
            PictureOption("u223_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u223_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u223_s3_p2_opt1_1", "performa", "", R.drawable.art_digi_internet, true),
            PictureOption("u223_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u223_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发育",
        targetPinyin = "fāyù",
        targetTranslation = "tumbuh kembang",
        correctAnswer = "tumbuh kembang",
        audioToSpeak = "发育",
        pictureOptions = listOf(
            PictureOption("u223_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s3_p2_opt2_1", "tumbuh kembang", "", R.drawable.art_med_healthy, true),
            PictureOption("u223_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u223_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转换",
        targetPinyin = "zhuǎnhuàn",
        targetTranslation = "mengonversi / mengganti",
        correctAnswer = "mengonversi / mengganti",
        audioToSpeak = "转换",
        pictureOptions = listOf(
            PictureOption("u223_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u223_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u223_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u223_s3_p2_q3_pc1_opt4", "mengonversi / mengganti", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u223_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s3_p2_m3_1", "转换", "zhuǎnhuàn", "mengonversi / mengganti"),
            MatchPairItem("u223_s3_p2_m3_2", "性能", "xìngnéng", "performa"),
            MatchPairItem("u223_s3_p2_m3_3", "发育", "fāyù", "tumbuh kembang")
        )
    ),

    Exercise(
        id = "u223_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "performa",
        sentenceWithBlank = "性能 (________)",
        targetHanzi = "性能",
        targetPinyin = "xìngnéng",
        correctAnswer = "xingneng",
        keyboardKeys = listOf("x", "i", "n", "g", "e", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "性能"
    ),

    Exercise(
        id = "u223_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh kembang",
        sentenceWithBlank = "发育 (________)",
        targetHanzi = "发育",
        targetPinyin = "fāyù",
        correctAnswer = "fayu",
        keyboardKeys = listOf("f", "a", "y", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "发育"
    ),

    Exercise(
        id = "u223_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "充足 的 营养 对 青少年 身体 发育 很 关键",
        targetPinyin = "Chōngzú de yíngyǎng duì qīngshàonián shēntǐ fāyù hěn guānjiàn",
        targetTranslation = "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
        correctAnswer = "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
        audioToSpeak = "充足的营养对青少年身体发育很关键",
        options = listOf(
            "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
            "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
            "Performa pendinginan laptop keluaran baru ini sangat unggul.",
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana."
        )
    ),

    Exercise(
        id = "u223_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "换 个 角度 转换 一下 思路 问题 就 简单 了",
        targetPinyin = "Huàn ge jiǎodù zhuǎnhuàn yíxià sīlù wèntí jiù jiǎndān le",
        targetTranslation = "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
        correctAnswer = "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
        illustrationRes = 0,
        audioToSpeak = "换个角度转换一下思路问题就简单了",
        options = listOf(
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
            "Ucapanmu barusan memberi saya inspirasi yang sangat besar.",
            "Menghadapi promo diskon kita harus tetap berbelanja rasional.",
            "Buku ini menginspirasi saya memikirkan ulang tujuan hidup."
        )
    ),

    Exercise(
        id = "u223_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
        targetHanzi = "充足 的 营养 对 青少年 身体 发育 很 关键",
        targetPinyin = "Chōngzú de yíngyǎng duì qīngshàonián shēntǐ fāyù hěn guānjiàn",
        wordChips = listOf("对:duì", "青少年:qīngshàonián", "关键:guānjiàn", "充足:Chōngzú", "很:hěn", "发育:fāyù", "营养:yíngyǎng", "身体:shēntǐ", "的:de"),
        correctAnswer = "充足,的,营养,对,青少年,身体,发育,很,关键",
        illustrationRes = 0,
        audioToSpeak = "充足的营养对青少年身体发育很关键"
    ),

    Exercise(
        id = "u223_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
        targetHanzi = "换 个 角度 转换 一下 思路 问题 就 简单 了",
        targetPinyin = "Huàn ge jiǎodù zhuǎnhuàn yíxià sīlù wèntí jiù jiǎndān le",
        wordChips = listOf("简单:jiǎndān", "一下:yíxià", "思路:sīlù", "换:Huàn", "问题:wèntí", "转换:zhuǎnhuàn", "了:le", "角度:jiǎodù", "就:jiù", "个:ge"),
        correctAnswer = "换,个,角度,转换,一下,思路,问题,就,简单,了",
        audioToSpeak = "换个角度转换一下思路问题就简单了"
    )
)
