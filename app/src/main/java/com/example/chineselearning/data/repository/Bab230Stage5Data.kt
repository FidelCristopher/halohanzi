package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage5Part1Exercises = listOf(
    Exercise(
        id = "u230_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这份新工作不仅薪水丰厚发展空间也大",
        targetPinyin = "Zhèfèn xīn gōngzuò bùjǐn xīnshui fēnghòu fāzhǎn kōngjiān yě dà",
        targetTranslation = "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
        dialogueSpeakerText = "她喜欢味道清淡的花香型香水",
        dialogueSpeakerPinyin = "Tā xǐhuan wèidào qīngdàn de huāxiāng xíng xiāngshuǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不仅:bùjǐn", "大:dà", "发展:fāzhǎn", "空间:kōngjiān", "这份:Zhèfèn", "也:yě", "新:xīn", "薪水:xīnshui", "丰厚:fēnghòu", "工作:gōngzuò"),
        correctAnswer = "这份,新,工作,不仅,薪水,丰厚,发展,空间,也,大",
        audioToSpeak = "这份新工作不仅薪水丰厚发展空间也大"
    ),
    Exercise(
        id = "u230_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她喜欢味道清淡的花香型香水",
        targetPinyin = "Tā xǐhuan wèidào qīngdàn de huāxiāng xíng xiāngshuǐ",
        targetTranslation = "Dia suka parfum beraroma bunga yang lembut.",
        dialogueSpeakerText = "这份新工作不仅薪水丰厚发展空间也大",
        dialogueSpeakerPinyin = "Zhèfèn xīn gōngzuò bùjǐn xīnshui fēnghòu fāzhǎn kōngjiān yě dà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("清淡:qīngdàn", "喜欢:xǐhuan", "的:de", "香水:xiāngshuǐ", "花香:huāxiāng", "味道:wèidào", "型:xíng", "她:Tā"),
        correctAnswer = "她,喜欢,味道,清淡,的,花香,型,香水",
        audioToSpeak = "她喜欢味道清淡的花香型香水"
    ),
    Exercise(
        id = "u230_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这份新工作不仅薪水丰厚发展空间也大",
        targetPinyin = "Zhèfèn xīn gōngzuò bùjǐn xīnshui fēnghòu fāzhǎn kōngjiān yě dà",
        targetTranslation = "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
        sentenceWithBlank = "____ 新 工作 不仅 薪水 丰厚 发展 空间 也 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这份:Zhèfèn", "大:dà", "不仅:bùjǐn", "发展:fāzhǎn"),
        correctAnswer = "这份,大",
        audioToSpeak = "这份新工作不仅薪水丰厚发展空间也大"
    ),
    Exercise(
        id = "u230_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她喜欢味道清淡的花香型香水",
        targetPinyin = "Tā xǐhuan wèidào qīngdàn de huāxiāng xíng xiāngshuǐ",
        targetTranslation = "Dia suka parfum beraroma bunga yang lembut.",
        sentenceWithBlank = "____ 喜欢 味道 清淡 的 花香 型 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "香水:xiāngshuǐ", "清淡:qīngdàn", "喜欢:xǐhuan"),
        correctAnswer = "她,香水",
        audioToSpeak = "她喜欢味道清淡的花香型香水"
    ),
    Exercise(
        id = "u230_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薪水",
        targetPinyin = "xīnshui",
        targetTranslation = "gaji / upah",
        correctAnswer = "gaji / upah",
        audioToSpeak = "薪水",
        pictureOptions = listOf(
            PictureOption("u230_s5_p1_opt1_1", "gaji / upah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u230_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u230_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u230_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u230_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香水",
        targetPinyin = "xiāngshuǐ",
        targetTranslation = "parfum",
        correctAnswer = "parfum",
        audioToSpeak = "香水",
        pictureOptions = listOf(
            PictureOption("u230_s5_p1_opt2_1", "parfum", "", R.drawable.art_body_nose, true),
            PictureOption("u230_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u230_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u230_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u230_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胶水",
        targetPinyin = "jiāoshuǐ",
        targetTranslation = "lem cair",
        correctAnswer = "lem cair",
        audioToSpeak = "胶水",
        pictureOptions = listOf(
            PictureOption("u230_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u230_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u230_s5_p1_q3_pc1_opt2", "lem cair", "", R.drawable.art_food_water, true),
            PictureOption("u230_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u230_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s5_p1_m3_1", "薪水", "xīnshui", "gaji / upah"),
            MatchPairItem("u230_s5_p1_m3_2", "香水", "xiāngshuǐ", "parfum"),
            MatchPairItem("u230_s5_p1_m3_3", "胶水", "jiāoshuǐ", "lem cair")
        )
    ),

    Exercise(
        id = "u230_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gaji / upah",
        sentenceWithBlank = "薪水 (________)",
        targetHanzi = "薪水",
        targetPinyin = "xīnshui",
        correctAnswer = "xinshui",
        keyboardKeys = listOf("x", "i", "n", "s", "h", "u", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "薪水"
    ),

    Exercise(
        id = "u230_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parfum",
        sentenceWithBlank = "香水 (________)",
        targetHanzi = "香水",
        targetPinyin = "xiāngshuǐ",
        correctAnswer = "xiangshui",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "u", "e", "o", "t", "l"),
        audioToSpeak = "香水"
    ),

    Exercise(
        id = "u230_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 新 工作 不仅 薪水 丰厚 发展 空间 也 大",
        targetPinyin = "Zhèfèn xīn gōngzuò bùjǐn xīnshui fēnghòu fāzhǎn kōngjiān yě dà",
        targetTranslation = "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
        correctAnswer = "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
        audioToSpeak = "这份新工作不仅薪水丰厚发展空间也大",
        options = listOf(
            "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
            "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
            "Angin sepoi bertiup, permukaan air tenang beriak-riak."
        )
    ),

    Exercise(
        id = "u230_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 喜欢 味道 清淡 的 花香 型 香水",
        targetPinyin = "Tā xǐhuan wèidào qīngdàn de huāxiāng xíng xiāngshuǐ",
        targetTranslation = "Dia suka parfum beraroma bunga yang lembut.",
        correctAnswer = "Dia suka parfum beraroma bunga yang lembut.",
        illustrationRes = 0,
        audioToSpeak = "她喜欢味道清淡的花香型香水",
        options = listOf(
            "Dia suka parfum beraroma bunga yang lembut.",
            "Anak kecil menempel kertas warna di buku gambar dengan lem.",
            "Kinerja kerja unggul, akhir tahun gaji naik cukup banyak.",
            "Permisi Bapak Ibu ingin memesan teh atau minuman apa?"
        )
    ),

    Exercise(
        id = "u230_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan baru ini bukan hanya gajinya bagus tapi prospeknya juga luas.",
        targetHanzi = "这份 新 工作 不仅 薪水 丰厚 发展 空间 也 大",
        targetPinyin = "Zhèfèn xīn gōngzuò bùjǐn xīnshui fēnghòu fāzhǎn kōngjiān yě dà",
        wordChips = listOf("不仅:bùjǐn", "大:dà", "发展:fāzhǎn", "空间:kōngjiān", "这份:Zhèfèn", "也:yě", "新:xīn", "薪水:xīnshui", "丰厚:fēnghòu", "工作:gōngzuò"),
        correctAnswer = "这份,新,工作,不仅,薪水,丰厚,发展,空间,也,大",
        illustrationRes = 0,
        audioToSpeak = "这份新工作不仅薪水丰厚发展空间也大"
    ),

    Exercise(
        id = "u230_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia suka parfum beraroma bunga yang lembut.",
        targetHanzi = "她 喜欢 味道 清淡 的 花香 型 香水",
        targetPinyin = "Tā xǐhuan wèidào qīngdàn de huāxiāng xíng xiāngshuǐ",
        wordChips = listOf("清淡:qīngdàn", "喜欢:xǐhuan", "的:de", "香水:xiāngshuǐ", "花香:huāxiāng", "味道:wèidào", "型:xíng", "她:Tā"),
        correctAnswer = "她,喜欢,味道,清淡,的,花香,型,香水",
        audioToSpeak = "她喜欢味道清淡的花香型香水"
    )
)

val bab230Stage5Part2Exercises = listOf(
    Exercise(
        id = "u230_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "香水",
        targetPinyin = "xiāngshuǐ",
        targetTranslation = "parfum",
        correctAnswer = "parfum",
        audioToSpeak = "香水",
        pictureOptions = listOf(
            PictureOption("u230_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u230_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u230_s5_p2_opt1_1", "parfum", "", R.drawable.art_body_nose, true),
            PictureOption("u230_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u230_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胶水",
        targetPinyin = "jiāoshuǐ",
        targetTranslation = "lem cair",
        correctAnswer = "lem cair",
        audioToSpeak = "胶水",
        pictureOptions = listOf(
            PictureOption("u230_s5_p2_opt2_1", "lem cair", "", R.drawable.art_food_water, true),
            PictureOption("u230_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u230_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u230_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u230_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "薪水",
        targetPinyin = "xīnshui",
        targetTranslation = "gaji / upah",
        correctAnswer = "gaji / upah",
        audioToSpeak = "薪水",
        pictureOptions = listOf(
            PictureOption("u230_s5_p2_q3_pc1_opt4", "gaji / upah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u230_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u230_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u230_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u230_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s5_p2_m3_1", "薪水", "xīnshui", "gaji / upah"),
            MatchPairItem("u230_s5_p2_m3_2", "香水", "xiāngshuǐ", "parfum"),
            MatchPairItem("u230_s5_p2_m3_3", "胶水", "jiāoshuǐ", "lem cair")
        )
    ),

    Exercise(
        id = "u230_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "parfum",
        sentenceWithBlank = "香水 (________)",
        targetHanzi = "香水",
        targetPinyin = "xiāngshuǐ",
        correctAnswer = "xiangshui",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "u", "e", "o", "t", "l"),
        audioToSpeak = "香水"
    ),

    Exercise(
        id = "u230_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lem cair",
        sentenceWithBlank = "胶水 (________)",
        targetHanzi = "胶水",
        targetPinyin = "jiāoshuǐ",
        correctAnswer = "jiaoshui",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "u", "e", "n", "g", "t", "l"),
        audioToSpeak = "胶水"
    ),

    Exercise(
        id = "u230_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 用 胶水 把 彩纸 粘 在 了 画本 上",
        targetPinyin = "Xiǎopéngyou yòng jiāoshuǐ bǎ cǎizhǐ zhān zài le huàběn shàng",
        targetTranslation = "Anak kecil menempel kertas warna di buku gambar dengan lem.",
        correctAnswer = "Anak kecil menempel kertas warna di buku gambar dengan lem.",
        audioToSpeak = "小朋友用胶水把彩纸粘在了画本上",
        options = listOf(
            "Anak kecil menempel kertas warna di buku gambar dengan lem.",
            "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
            "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
            "Air limbah kota wajib melalui proses pemurnian sebelum dibuang."
        )
    ),

    Exercise(
        id = "u230_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工作 表现 优秀 年底 薪水 涨 了 不少",
        targetPinyin = "Gōngzuò biǎoxiàn yōuxiù niándǐ xīnshui zhǎng le bùshǎo",
        targetTranslation = "Kinerja kerja unggul, akhir tahun gaji naik cukup banyak.",
        correctAnswer = "Kinerja kerja unggul, akhir tahun gaji naik cukup banyak.",
        illustrationRes = 0,
        audioToSpeak = "工作表现优秀年底薪水涨了不少",
        options = listOf(
            "Kinerja kerja unggul, akhir tahun gaji naik cukup banyak.",
            "Anak kecil menempel kertas warna di buku gambar dengan lem.",
            "Permisi Bapak Ibu ingin memesan teh atau minuman apa?",
            "Tim loncat indah Tiongkok berulang kali meraih prestasi gemilang."
        )
    ),

    Exercise(
        id = "u230_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil menempel kertas warna di buku gambar dengan lem.",
        targetHanzi = "小朋友 用 胶水 把 彩纸 粘 在 了 画本 上",
        targetPinyin = "Xiǎopéngyou yòng jiāoshuǐ bǎ cǎizhǐ zhān zài le huàběn shàng",
        wordChips = listOf("胶水:jiāoshuǐ", "把:bǎ", "在:zài", "了:le", "小朋友:Xiǎopéngyou", "画本:huàběn", "上:shàng", "粘:zhān", "彩纸:cǎizhǐ", "用:yòng"),
        correctAnswer = "小朋友,用,胶水,把,彩纸,粘,在,了,画本,上",
        illustrationRes = 0,
        audioToSpeak = "小朋友用胶水把彩纸粘在了画本上"
    ),

    Exercise(
        id = "u230_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kinerja kerja unggul, akhir tahun gaji naik cukup banyak.",
        targetHanzi = "工作 表现 优秀 年底 薪水 涨 了 不少",
        targetPinyin = "Gōngzuò biǎoxiàn yōuxiù niándǐ xīnshui zhǎng le bùshǎo",
        wordChips = listOf("表现:biǎoxiàn", "年底:niándǐ", "了:le", "工作:Gōngzuò", "涨:zhǎng", "优秀:yōuxiù", "不少:bùshǎo", "薪水:xīnshui"),
        correctAnswer = "工作,表现,优秀,年底,薪水,涨,了,不少",
        audioToSpeak = "工作表现优秀年底薪水涨了不少"
    )
)
