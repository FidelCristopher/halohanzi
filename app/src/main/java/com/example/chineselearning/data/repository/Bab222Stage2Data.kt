package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage2Part1Exercises = listOf(
    Exercise(
        id = "u222_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天用电高峰期要保障城市电力供应",
        targetPinyin = "Xiàtiān yòngdiàn gāofēngqī yào bǎozhàng chéngshì diànlì gōngyìng",
        targetTranslation = "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
        dialogueSpeakerText = "电脑死机时可以长按电源键重启",
        dialogueSpeakerPinyin = "Diànnǎo sǐjī shí kěyǐ cháng’àn diànyuán jiàn chóngqǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("供应:gōngyìng", "用电:yòngdiàn", "高峰期:gāofēngqī", "要:yào", "夏天:Xiàtiān", "保障:bǎozhàng", "电力:diànlì", "城市:chéngshì"),
        correctAnswer = "夏天,用电,高峰期,要,保障,城市,电力,供应",
        audioToSpeak = "夏天用电高峰期要保障城市电力供应"
    ),
    Exercise(
        id = "u222_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "电脑死机时可以长按电源键重启",
        targetPinyin = "Diànnǎo sǐjī shí kěyǐ cháng’àn diànyuán jiàn chóngqǐ",
        targetTranslation = "Saat komputer hang bisa tekan lama tombol power untuk restart.",
        dialogueSpeakerText = "夏天用电高峰期要保障城市电力供应",
        dialogueSpeakerPinyin = "Xiàtiān yòngdiàn gāofēngqī yào bǎozhàng chéngshì diànlì gōngyìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("电脑:Diànnǎo", "电源:diànyuán", "长按:cháng’àn", "重启:chóngqǐ", "死机:sǐjī", "时:shí", "可以:kěyǐ", "键:jiàn"),
        correctAnswer = "电脑,死机,时,可以,长按,电源,键,重启",
        audioToSpeak = "电脑死机时可以长按电源键重启"
    ),
    Exercise(
        id = "u222_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天用电高峰期要保障城市电力供应",
        targetPinyin = "Xiàtiān yòngdiàn gāofēngqī yào bǎozhàng chéngshì diànlì gōngyìng",
        targetTranslation = "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
        sentenceWithBlank = "____ 用电 高峰期 要 保障 城市 电力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "供应:gōngyìng", "用电:yòngdiàn", "高峰期:gāofēngqī"),
        correctAnswer = "夏天,供应",
        audioToSpeak = "夏天用电高峰期要保障城市电力供应"
    ),
    Exercise(
        id = "u222_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "电脑死机时可以长按电源键重启",
        targetPinyin = "Diànnǎo sǐjī shí kěyǐ cháng’àn diànyuán jiàn chóngqǐ",
        targetTranslation = "Saat komputer hang bisa tekan lama tombol power untuk restart.",
        sentenceWithBlank = "____ 死机 时 可以 长按 电源 键 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("电脑:Diànnǎo", "重启:chóngqǐ", "电源:diànyuán", "长按:cháng’àn"),
        correctAnswer = "电脑,重启",
        audioToSpeak = "电脑死机时可以长按电源键重启"
    ),
    Exercise(
        id = "u222_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电力",
        targetPinyin = "diànlì",
        targetTranslation = "tenaga listrik",
        correctAnswer = "tenaga listrik",
        audioToSpeak = "电力",
        pictureOptions = listOf(
            PictureOption("u222_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u222_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u222_s2_p1_opt1_1", "tenaga listrik", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u222_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电源",
        targetPinyin = "diànyuán",
        targetTranslation = "sumber daya listrik / power",
        correctAnswer = "sumber daya listrik / power",
        audioToSpeak = "电源",
        pictureOptions = listOf(
            PictureOption("u222_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u222_s2_p1_opt2_1", "sumber daya listrik / power", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u222_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u222_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发电",
        targetPinyin = "fādiàn",
        targetTranslation = "membangkitkan listrik",
        correctAnswer = "membangkitkan listrik",
        audioToSpeak = "发电",
        pictureOptions = listOf(
            PictureOption("u222_s2_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u222_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u222_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u222_s2_p1_q3_pc1_opt3", "membangkitkan listrik", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u222_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s2_p1_m3_1", "电力", "diànlì", "tenaga listrik"),
            MatchPairItem("u222_s2_p1_m3_2", "电源", "diànyuán", "sumber daya listrik / power"),
            MatchPairItem("u222_s2_p1_m3_3", "发电", "fādiàn", "membangkitkan listrik")
        )
    ),

    Exercise(
        id = "u222_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenaga listrik",
        sentenceWithBlank = "电力 (________)",
        targetHanzi = "电力",
        targetPinyin = "diànlì",
        correctAnswer = "dianli",
        keyboardKeys = listOf("d", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "电力"
    ),

    Exercise(
        id = "u222_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber daya listrik / power",
        sentenceWithBlank = "电源 (________)",
        targetHanzi = "电源",
        targetPinyin = "diànyuán",
        correctAnswer = "dianyuan",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "电源"
    ),

    Exercise(
        id = "u222_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 用电 高峰期 要 保障 城市 电力 供应",
        targetPinyin = "Xiàtiān yòngdiàn gāofēngqī yào bǎozhàng chéngshì diànlì gōngyìng",
        targetTranslation = "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
        correctAnswer = "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
        audioToSpeak = "夏天用电高峰期要保障城市电力供应",
        options = listOf(
            "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
            "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
            "Saat beli elektronik saya utamakan produk hemat energi kelas satu."
        )
    ),

    Exercise(
        id = "u222_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "电脑 死机 时 可以 长按 电源 键 重启",
        targetPinyin = "Diànnǎo sǐjī shí kěyǐ cháng’àn diànyuán jiàn chóngqǐ",
        targetTranslation = "Saat komputer hang bisa tekan lama tombol power untuk restart.",
        correctAnswer = "Saat komputer hang bisa tekan lama tombol power untuk restart.",
        illustrationRes = 0,
        audioToSpeak = "电脑死机时可以长按电源键重启",
        options = listOf(
            "Saat komputer hang bisa tekan lama tombol power untuk restart.",
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan.",
            "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
            "Dia selalu penuh energi positif membuat orang merasa hangat."
        )
    ),

    Exercise(
        id = "u222_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Puncak pemakaian listrik musim panas harus jamin pasokan listrik kota.",
        targetHanzi = "夏天 用电 高峰期 要 保障 城市 电力 供应",
        targetPinyin = "Xiàtiān yòngdiàn gāofēngqī yào bǎozhàng chéngshì diànlì gōngyìng",
        wordChips = listOf("供应:gōngyìng", "用电:yòngdiàn", "高峰期:gāofēngqī", "要:yào", "夏天:Xiàtiān", "保障:bǎozhàng", "电力:diànlì", "城市:chéngshì"),
        correctAnswer = "夏天,用电,高峰期,要,保障,城市,电力,供应",
        illustrationRes = 0,
        audioToSpeak = "夏天用电高峰期要保障城市电力供应"
    ),

    Exercise(
        id = "u222_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat komputer hang bisa tekan lama tombol power untuk restart.",
        targetHanzi = "电脑 死机 时 可以 长按 电源 键 重启",
        targetPinyin = "Diànnǎo sǐjī shí kěyǐ cháng’àn diànyuán jiàn chóngqǐ",
        wordChips = listOf("电脑:Diànnǎo", "电源:diànyuán", "长按:cháng’àn", "重启:chóngqǐ", "死机:sǐjī", "时:shí", "可以:kěyǐ", "键:jiàn"),
        correctAnswer = "电脑,死机,时,可以,长按,电源,键,重启",
        audioToSpeak = "电脑死机时可以长按电源键重启"
    )
)

val bab222Stage2Part2Exercises = listOf(
    Exercise(
        id = "u222_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电源",
        targetPinyin = "diànyuán",
        targetTranslation = "sumber daya listrik / power",
        correctAnswer = "sumber daya listrik / power",
        audioToSpeak = "电源",
        pictureOptions = listOf(
            PictureOption("u222_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u222_s2_p2_opt1_1", "sumber daya listrik / power", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u222_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u222_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发电",
        targetPinyin = "fādiàn",
        targetTranslation = "membangkitkan listrik",
        correctAnswer = "membangkitkan listrik",
        audioToSpeak = "发电",
        pictureOptions = listOf(
            PictureOption("u222_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u222_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u222_s2_p2_opt2_1", "membangkitkan listrik", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u222_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电力",
        targetPinyin = "diànlì",
        targetTranslation = "tenaga listrik",
        correctAnswer = "tenaga listrik",
        audioToSpeak = "电力",
        pictureOptions = listOf(
            PictureOption("u222_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u222_s2_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u222_s2_p2_q3_pc1_opt4", "tenaga listrik", "", R.drawable.art_digi_internet, true),
            PictureOption("u222_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u222_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s2_p2_m3_1", "电力", "diànlì", "tenaga listrik"),
            MatchPairItem("u222_s2_p2_m3_2", "电源", "diànyuán", "sumber daya listrik / power"),
            MatchPairItem("u222_s2_p2_m3_3", "发电", "fādiàn", "membangkitkan listrik")
        )
    ),

    Exercise(
        id = "u222_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber daya listrik / power",
        sentenceWithBlank = "电源 (________)",
        targetHanzi = "电源",
        targetPinyin = "diànyuán",
        correctAnswer = "dianyuan",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "电源"
    ),

    Exercise(
        id = "u222_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangkitkan listrik",
        sentenceWithBlank = "发电 (________)",
        targetHanzi = "发电",
        targetPinyin = "fādiàn",
        correctAnswer = "fadian",
        keyboardKeys = listOf("f", "a", "d", "i", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "发电"
    ),

    Exercise(
        id = "u222_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "山坡 上 的 大 风车 正在 利用 风力 发电",
        targetPinyin = "Shānpō shàng de dà fēngchē zhèngzài lìyòng fēnglì fādiàn",
        targetTranslation = "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
        correctAnswer = "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
        audioToSpeak = "山坡上的大风车正在利用风力发电",
        options = listOf(
            "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
            "Saat beli elektronik saya utamakan produk hemat energi kelas satu.",
            "Hari ini angin di pantai sangat kencang tidak cocok main layangan."
        )
    ),

    Exercise(
        id = "u222_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "出 远门 前 记得 拔掉 不 必要 的 电器 电源",
        targetPinyin = "Chū yuǎnmén qián jìde bádiào bú bìyào de diànqì diànyuán",
        targetTranslation = "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
        correctAnswer = "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
        illustrationRes = 0,
        audioToSpeak = "出远门前记得拔掉不必要的电器电源",
        options = listOf(
            "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
            "Makan sarapan bergizi bisa mengisi energi untuk seharian.",
            "Dia selalu penuh energi positif membuat orang merasa hangat.",
            "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern."
        )
    ),

    Exercise(
        id = "u222_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kincir angin besar di lereng bukit sedang membangkitkan listrik.",
        targetHanzi = "山坡 上 的 大 风车 正在 利用 风力 发电",
        targetPinyin = "Shānpō shàng de dà fēngchē zhèngzài lìyòng fēnglì fādiàn",
        wordChips = listOf("大:dà", "利用:lìyòng", "上:shàng", "发电:fādiàn", "风力:fēnglì", "山坡:Shānpō", "正在:zhèngzài", "的:de", "风车:fēngchē"),
        correctAnswer = "山坡,上,的,大,风车,正在,利用,风力,发电",
        illustrationRes = 0,
        audioToSpeak = "山坡上的大风车正在利用风力发电"
    ),

    Exercise(
        id = "u222_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum pergi jauh ingat cabut sumber listrik peralatan yang tidak perlu.",
        targetHanzi = "出 远门 前 记得 拔掉 不 必要 的 电器 电源",
        targetPinyin = "Chū yuǎnmén qián jìde bádiào bú bìyào de diànqì diànyuán",
        wordChips = listOf("必要:bìyào", "拔掉:bádiào", "出:Chū", "记得:jìde", "电源:diànyuán", "电器:diànqì", "远门:yuǎnmén", "的:de", "不:bú", "前:qián"),
        correctAnswer = "出,远门,前,记得,拔掉,不,必要,的,电器,电源",
        audioToSpeak = "出远门前记得拔掉不必要的电器电源"
    )
)
