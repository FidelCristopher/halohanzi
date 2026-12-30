package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage5Part1Exercises = listOf(
    Exercise(
        id = "u229_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "把钱存进银行定期可以获得一定利息",
        targetPinyin = "Bǎ qián cún jìn yínháng dìngqī kěyǐ huòdé yídìng lìxī",
        targetTranslation = "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
        dialogueSpeakerText = "你说的这番话非常有理我完全同意",
        dialogueSpeakerPinyin = "Nǐ shuō de zhè fān huà fēicháng yǒu lǐ wǒ wánquán tóngyì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("钱:qián", "一定:yídìng", "可以:kěyǐ", "存:cún", "进:jìn", "利息:lìxī", "银行:yínháng", "定期:dìngqī", "把:Bǎ", "获得:huòdé"),
        correctAnswer = "把,钱,存,进,银行,定期,可以,获得,一定,利息",
        audioToSpeak = "把钱存进银行定期可以获得一定利息"
    ),
    Exercise(
        id = "u229_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你说的这番话非常有理我完全同意",
        targetPinyin = "Nǐ shuō de zhè fān huà fēicháng yǒu lǐ wǒ wánquán tóngyì",
        targetTranslation = "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
        dialogueSpeakerText = "把钱存进银行定期可以获得一定利息",
        dialogueSpeakerPinyin = "Bǎ qián cún jìn yínháng dìngqī kěyǐ huòdé yídìng lìxī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "完全:wánquán", "非常:fēicháng", "说:shuō", "你:Nǐ", "同意:tóngyì", "理:lǐ", "我:wǒ", "有:yǒu", "番:fān", "这:zhè", "话:huà"),
        correctAnswer = "你,说,的,这,番,话,非常,有,理,我,完全,同意",
        audioToSpeak = "你说的这番话非常有理我完全同意"
    ),
    Exercise(
        id = "u229_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "把钱存进银行定期可以获得一定利息",
        targetPinyin = "Bǎ qián cún jìn yínháng dìngqī kěyǐ huòdé yídìng lìxī",
        targetTranslation = "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
        sentenceWithBlank = "____ 钱 存 进 银行 定期 可以 获得 一定 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("把:Bǎ", "利息:lìxī", "钱:qián", "一定:yídìng"),
        correctAnswer = "把,利息",
        audioToSpeak = "把钱存进银行定期可以获得一定利息"
    ),
    Exercise(
        id = "u229_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你说的这番话非常有理我完全同意",
        targetPinyin = "Nǐ shuō de zhè fān huà fēicháng yǒu lǐ wǒ wánquán tóngyì",
        targetTranslation = "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
        sentenceWithBlank = "____ 说 的 这 番 话 非常 有 理 我 完全 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "同意:tóngyì", "的:de", "完全:wánquán"),
        correctAnswer = "你,同意",
        audioToSpeak = "你说的这番话非常有理我完全同意"
    ),
    Exercise(
        id = "u229_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利息",
        targetPinyin = "lìxī",
        targetTranslation = "bunga (bank)",
        correctAnswer = "bunga (bank)",
        audioToSpeak = "利息",
        pictureOptions = listOf(
            PictureOption("u229_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u229_s5_p1_opt1_1", "bunga (bank)", "", R.drawable.art_nature_flower, true),
            PictureOption("u229_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u229_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u229_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理",
        targetPinyin = "lǐ",
        targetTranslation = "mengurus",
        correctAnswer = "mengurus",
        audioToSpeak = "理",
        pictureOptions = listOf(
            PictureOption("u229_s5_p1_opt2_1", "mengurus", "", R.drawable.art_edu_study, true),
            PictureOption("u229_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u229_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u229_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u229_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刹车",
        targetPinyin = "shāchē",
        targetTranslation = "rem / mengerem",
        correctAnswer = "rem / mengerem",
        audioToSpeak = "刹车",
        pictureOptions = listOf(
            PictureOption("u229_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u229_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u229_s5_p1_q3_pc1_opt2", "rem / mengerem", "", R.drawable.art_trans_car, true),
            PictureOption("u229_s5_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u229_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s5_p1_m3_1", "利息", "lìxī", "bunga (bank)"),
            MatchPairItem("u229_s5_p1_m3_2", "理", "lǐ", "mengurus"),
            MatchPairItem("u229_s5_p1_m3_3", "刹车", "shāchē", "rem / mengerem")
        )
    ),

    Exercise(
        id = "u229_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bunga (bank)",
        sentenceWithBlank = "利息 (________)",
        targetHanzi = "利息",
        targetPinyin = "lìxī",
        correctAnswer = "lixi",
        keyboardKeys = listOf("l", "i", "x", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "利息"
    ),

    Exercise(
        id = "u229_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus",
        sentenceWithBlank = "理 (________)",
        targetHanzi = "理",
        targetPinyin = "lǐ",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "理"
    ),

    Exercise(
        id = "u229_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 钱 存 进 银行 定期 可以 获得 一定 利息",
        targetPinyin = "Bǎ qián cún jìn yínháng dìngqī kěyǐ huòdé yídìng lìxī",
        targetTranslation = "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
        correctAnswer = "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
        audioToSpeak = "把钱存进银行定期可以获得一定利息",
        options = listOf(
            "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
            "Mohon periksa daftar harga terbaru di lampiran email.",
            "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
            "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan."
        )
    ),

    Exercise(
        id = "u229_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 说 的 这 番 话 非常 有 理 我 完全 同意",
        targetPinyin = "Nǐ shuō de zhè fān huà fēicháng yǒu lǐ wǒ wánquán tóngyì",
        targetTranslation = "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
        correctAnswer = "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
        illustrationRes = 0,
        audioToSpeak = "你说的这番话非常有理我完全同意",
        options = listOf(
            "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
            "Di depan lampu merah menyala, sopir perlahan menginjak rem.",
            "Sebelum berangkat ingat periksa rem sepeda dulu.",
            "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah."
        )
    ),

    Exercise(
        id = "u229_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
        targetHanzi = "把 钱 存 进 银行 定期 可以 获得 一定 利息",
        targetPinyin = "Bǎ qián cún jìn yínháng dìngqī kěyǐ huòdé yídìng lìxī",
        wordChips = listOf("钱:qián", "一定:yídìng", "可以:kěyǐ", "存:cún", "进:jìn", "利息:lìxī", "银行:yínháng", "定期:dìngqī", "把:Bǎ", "获得:huòdé"),
        correctAnswer = "把,钱,存,进,银行,定期,可以,获得,一定,利息",
        illustrationRes = 0,
        audioToSpeak = "把钱存进银行定期可以获得一定利息"
    ),

    Exercise(
        id = "u229_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
        targetHanzi = "你 说 的 这 番 话 非常 有 理 我 完全 同意",
        targetPinyin = "Nǐ shuō de zhè fān huà fēicháng yǒu lǐ wǒ wánquán tóngyì",
        wordChips = listOf("的:de", "完全:wánquán", "非常:fēicháng", "说:shuō", "你:Nǐ", "同意:tóngyì", "理:lǐ", "我:wǒ", "有:yǒu", "番:fān", "这:zhè", "话:huà"),
        correctAnswer = "你,说,的,这,番,话,非常,有,理,我,完全,同意",
        audioToSpeak = "你说的这番话非常有理我完全同意"
    )
)

val bab229Stage5Part2Exercises = listOf(
    Exercise(
        id = "u229_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理",
        targetPinyin = "lǐ",
        targetTranslation = "mengurus",
        correctAnswer = "mengurus",
        audioToSpeak = "理",
        pictureOptions = listOf(
            PictureOption("u229_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u229_s5_p2_opt1_1", "mengurus", "", R.drawable.art_edu_study, true),
            PictureOption("u229_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u229_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u229_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刹车",
        targetPinyin = "shāchē",
        targetTranslation = "rem / mengerem",
        correctAnswer = "rem / mengerem",
        audioToSpeak = "刹车",
        pictureOptions = listOf(
            PictureOption("u229_s5_p2_opt2_1", "rem / mengerem", "", R.drawable.art_trans_car, true),
            PictureOption("u229_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u229_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u229_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u229_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "利息",
        targetPinyin = "lìxī",
        targetTranslation = "bunga (bank)",
        correctAnswer = "bunga (bank)",
        audioToSpeak = "利息",
        pictureOptions = listOf(
            PictureOption("u229_s5_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u229_s5_p2_q3_pc1_opt1", "bunga (bank)", "", R.drawable.art_nature_flower, true),
            PictureOption("u229_s5_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u229_s5_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u229_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s5_p2_m3_1", "利息", "lìxī", "bunga (bank)"),
            MatchPairItem("u229_s5_p2_m3_2", "理", "lǐ", "mengurus"),
            MatchPairItem("u229_s5_p2_m3_3", "刹车", "shāchē", "rem / mengerem")
        )
    ),

    Exercise(
        id = "u229_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengurus",
        sentenceWithBlank = "理 (________)",
        targetHanzi = "理",
        targetPinyin = "lǐ",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "理"
    ),

    Exercise(
        id = "u229_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rem / mengerem",
        sentenceWithBlank = "刹车 (________)",
        targetHanzi = "刹车",
        targetPinyin = "shāchē",
        correctAnswer = "shache",
        keyboardKeys = listOf("s", "h", "a", "c", "e", "i", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "刹车"
    ),

    Exercise(
        id = "u229_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 亮 红灯 了 司机 慢慢 踩 下 刹车",
        targetPinyin = "Qiánmiàn liàng hóngdēng le sījī mànmàn cǎi xià shāchē",
        targetTranslation = "Di depan lampu merah menyala, sopir perlahan menginjak rem.",
        correctAnswer = "Di depan lampu merah menyala, sopir perlahan menginjak rem.",
        audioToSpeak = "前面亮红灯了司机慢慢踩下刹车",
        options = listOf(
            "Di depan lampu merah menyala, sopir perlahan menginjak rem.",
            "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
            "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
            "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga."
        )
    ),

    Exercise(
        id = "u229_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "出发 前 记得 检查 一下 自行车 的 刹车",
        targetPinyin = "Chūfā qián jìde jiǎnchá yíxià zìxíngchē de shāchē",
        targetTranslation = "Sebelum berangkat ingat periksa rem sepeda dulu.",
        correctAnswer = "Sebelum berangkat ingat periksa rem sepeda dulu.",
        illustrationRes = 0,
        audioToSpeak = "出发前记得检查一下自行车的刹车",
        options = listOf(
            "Sebelum berangkat ingat periksa rem sepeda dulu.",
            "Di depan lampu merah menyala, sopir perlahan menginjak rem.",
            "Ponsel mendadak tak ketemu membuatnya merasa agak gelisah.",
            "Di kampus musim semi di mana-mana terasa suasana muda."
        )
    ),

    Exercise(
        id = "u229_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan lampu merah menyala, sopir perlahan menginjak rem.",
        targetHanzi = "前面 亮 红灯 了 司机 慢慢 踩 下 刹车",
        targetPinyin = "Qiánmiàn liàng hóngdēng le sījī mànmàn cǎi xià shāchē",
        wordChips = listOf("慢慢:mànmàn", "了:le", "红灯:hóngdēng", "踩:cǎi", "下:xià", "刹车:shāchē", "司机:sījī", "前面:Qiánmiàn", "亮:liàng"),
        correctAnswer = "前面,亮,红灯,了,司机,慢慢,踩,下,刹车",
        illustrationRes = 0,
        audioToSpeak = "前面亮红灯了司机慢慢踩下刹车"
    ),

    Exercise(
        id = "u229_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum berangkat ingat periksa rem sepeda dulu.",
        targetHanzi = "出发 前 记得 检查 一下 自行车 的 刹车",
        targetPinyin = "Chūfā qián jìde jiǎnchá yíxià zìxíngchē de shāchē",
        wordChips = listOf("的:de", "记得:jìde", "一下:yíxià", "出发:Chūfā", "前:qián", "检查:jiǎnchá", "自行车:zìxíngchē", "刹车:shāchē"),
        correctAnswer = "出发,前,记得,检查,一下,自行车,的,刹车",
        audioToSpeak = "出发前记得检查一下自行车的刹车"
    )
)
