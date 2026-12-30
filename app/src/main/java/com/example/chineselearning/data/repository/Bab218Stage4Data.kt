package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage4Part1Exercises = listOf(
    Exercise(
        id = "u218_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我把这篇实用的菜谱收藏到手机里了",
        targetPinyin = "Wǒ bǎ zhè piān shíyòng de càipǔ shōucáng dào shǒujī lǐ le",
        targetTranslation = "Saya menyimpan resep praktis ini di ponsel.",
        dialogueSpeakerText = "合作社每年秋天都会上门收购新鲜苹果",
        dialogueSpeakerPinyin = "Hézuòshè měinián qiūtiān dōu huì shàngmén shōugòu xīnxiān píngguǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "这:zhè", "里:lǐ", "实用:shíyòng", "把:bǎ", "我:Wǒ", "收藏:shōucáng", "菜谱:càipǔ", "到:dào", "手机:shǒujī", "篇:piān", "了:le"),
        correctAnswer = "我,把,这,篇,实用,的,菜谱,收藏,到,手机,里,了",
        audioToSpeak = "我把这篇实用的菜谱收藏到手机里了"
    ),
    Exercise(
        id = "u218_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "合作社每年秋天都会上门收购新鲜苹果",
        targetPinyin = "Hézuòshè měinián qiūtiān dōu huì shàngmén shōugòu xīnxiān píngguǒ",
        targetTranslation = "Koperasi setiap musim gugur datang membeli apel segar langsung.",
        dialogueSpeakerText = "我把这篇实用的菜谱收藏到手机里了",
        dialogueSpeakerPinyin = "Wǒ bǎ zhè piān shíyòng de càipǔ shōucáng dào shǒujī lǐ le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("会:huì", "合作社:Hézuòshè", "秋天:qiūtiān", "新鲜:xīnxiān", "上门:shàngmén", "收购:shōugòu", "苹果:píngguǒ", "都:dōu", "每年:měinián"),
        correctAnswer = "合作社,每年,秋天,都,会,上门,收购,新鲜,苹果",
        audioToSpeak = "合作社每年秋天都会上门收购新鲜苹果"
    ),
    Exercise(
        id = "u218_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我把这篇实用的菜谱收藏到手机里了",
        targetPinyin = "Wǒ bǎ zhè piān shíyòng de càipǔ shōucáng dào shǒujī lǐ le",
        targetTranslation = "Saya menyimpan resep praktis ini di ponsel.",
        sentenceWithBlank = "____ 把 这 篇 实用 的 菜谱 收藏 到 手机 里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "的:de", "这:zhè"),
        correctAnswer = "我,了",
        audioToSpeak = "我把这篇实用的菜谱收藏到手机里了"
    ),
    Exercise(
        id = "u218_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "合作社每年秋天都会上门收购新鲜苹果",
        targetPinyin = "Hézuòshè měinián qiūtiān dōu huì shàngmén shōugòu xīnxiān píngguǒ",
        targetTranslation = "Koperasi setiap musim gugur datang membeli apel segar langsung.",
        sentenceWithBlank = "____ 每年 秋天 都 会 上门 收购 新鲜 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("合作社:Hézuòshè", "苹果:píngguǒ", "会:huì", "秋天:qiūtiān"),
        correctAnswer = "合作社,苹果",
        audioToSpeak = "合作社每年秋天都会上门收购新鲜苹果"
    ),
    Exercise(
        id = "u218_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收藏",
        targetPinyin = "shōucáng",
        targetTranslation = "mengoleksi",
        correctAnswer = "mengoleksi",
        audioToSpeak = "收藏",
        pictureOptions = listOf(
            PictureOption("u218_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u218_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u218_s4_p1_opt1_1", "mengoleksi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u218_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u218_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收购",
        targetPinyin = "shōugòu",
        targetTranslation = "membeli hasil panen",
        correctAnswer = "membeli hasil panen",
        audioToSpeak = "收购",
        pictureOptions = listOf(
            PictureOption("u218_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u218_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u218_s4_p1_opt2_1", "membeli hasil panen", "", R.drawable.art_yuan_currency, true),
            PictureOption("u218_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u218_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收益",
        targetPinyin = "shōuyì",
        targetTranslation = "keuntungan / imbal hasil",
        correctAnswer = "keuntungan / imbal hasil",
        audioToSpeak = "收益",
        pictureOptions = listOf(
            PictureOption("u218_s4_p1_q3_pc1_opt4", "keuntungan / imbal hasil", "", R.drawable.art_yuan_currency, true),
            PictureOption("u218_s4_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u218_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s4_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u218_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s4_p1_m3_1", "收藏", "shōucáng", "mengoleksi"),
            MatchPairItem("u218_s4_p1_m3_2", "收购", "shōugòu", "membeli hasil panen"),
            MatchPairItem("u218_s4_p1_m3_3", "收益", "shōuyì", "keuntungan / imbal hasil")
        )
    ),

    Exercise(
        id = "u218_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoleksi",
        sentenceWithBlank = "收藏 (________)",
        targetHanzi = "收藏",
        targetPinyin = "shōucáng",
        correctAnswer = "shoucang",
        keyboardKeys = listOf("s", "h", "o", "u", "c", "a", "n", "g", "e", "i", "t", "l"),
        audioToSpeak = "收藏"
    ),

    Exercise(
        id = "u218_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membeli hasil panen",
        sentenceWithBlank = "收购 (________)",
        targetHanzi = "收购",
        targetPinyin = "shōugòu",
        correctAnswer = "shougou",
        keyboardKeys = listOf("s", "h", "o", "u", "g", "a", "e", "i", "n", "t", "l", "m"),
        audioToSpeak = "收购"
    ),

    Exercise(
        id = "u218_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 这 篇 实用 的 菜谱 收藏 到 手机 里 了",
        targetPinyin = "Wǒ bǎ zhè piān shíyòng de càipǔ shōucáng dào shǒujī lǐ le",
        targetTranslation = "Saya menyimpan resep praktis ini di ponsel.",
        correctAnswer = "Saya menyimpan resep praktis ini di ponsel.",
        audioToSpeak = "我把这篇实用的菜谱收藏到手机里了",
        options = listOf(
            "Saya menyimpan resep praktis ini di ponsel.",
            "Set perabot ini dibuat dari kayu berkualitas ramah lingkungan.",
            "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati."
        )
    ),

    Exercise(
        id = "u218_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "合作社 每年 秋天 都 会 上门 收购 新鲜 苹果",
        targetPinyin = "Hézuòshè měinián qiūtiān dōu huì shàngmén shōugòu xīnxiān píngguǒ",
        targetTranslation = "Koperasi setiap musim gugur datang membeli apel segar langsung.",
        correctAnswer = "Koperasi setiap musim gugur datang membeli apel segar langsung.",
        illustrationRes = 0,
        audioToSpeak = "合作社每年秋天都会上门收购新鲜苹果",
        options = listOf(
            "Koperasi setiap musim gugur datang membeli apel segar langsung.",
            "Kakek suka mengoleksi berbagai perangko antik.",
            "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
            "Kami baru menanam tiga batang pohon osmanthus di halaman."
        )
    ),

    Exercise(
        id = "u218_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyimpan resep praktis ini di ponsel.",
        targetHanzi = "我 把 这 篇 实用 的 菜谱 收藏 到 手机 里 了",
        targetPinyin = "Wǒ bǎ zhè piān shíyòng de càipǔ shōucáng dào shǒujī lǐ le",
        wordChips = listOf("的:de", "这:zhè", "里:lǐ", "实用:shíyòng", "把:bǎ", "我:Wǒ", "收藏:shōucáng", "菜谱:càipǔ", "到:dào", "手机:shǒujī", "篇:piān", "了:le"),
        correctAnswer = "我,把,这,篇,实用,的,菜谱,收藏,到,手机,里,了",
        illustrationRes = 0,
        audioToSpeak = "我把这篇实用的菜谱收藏到手机里了"
    ),

    Exercise(
        id = "u218_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koperasi setiap musim gugur datang membeli apel segar langsung.",
        targetHanzi = "合作社 每年 秋天 都 会 上门 收购 新鲜 苹果",
        targetPinyin = "Hézuòshè měinián qiūtiān dōu huì shàngmén shōugòu xīnxiān píngguǒ",
        wordChips = listOf("会:huì", "合作社:Hézuòshè", "秋天:qiūtiān", "新鲜:xīnxiān", "上门:shàngmén", "收购:shōugòu", "苹果:píngguǒ", "都:dōu", "每年:měinián"),
        correctAnswer = "合作社,每年,秋天,都,会,上门,收购,新鲜,苹果",
        audioToSpeak = "合作社每年秋天都会上门收购新鲜苹果"
    )
)

val bab218Stage4Part2Exercises = listOf(
    Exercise(
        id = "u218_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收购",
        targetPinyin = "shōugòu",
        targetTranslation = "membeli hasil panen",
        correctAnswer = "membeli hasil panen",
        audioToSpeak = "收购",
        pictureOptions = listOf(
            PictureOption("u218_s4_p2_opt1_1", "membeli hasil panen", "", R.drawable.art_yuan_currency, true),
            PictureOption("u218_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u218_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u218_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u218_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收益",
        targetPinyin = "shōuyì",
        targetTranslation = "keuntungan / imbal hasil",
        correctAnswer = "keuntungan / imbal hasil",
        audioToSpeak = "收益",
        pictureOptions = listOf(
            PictureOption("u218_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u218_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s4_p2_opt2_1", "keuntungan / imbal hasil", "", R.drawable.art_yuan_currency, true),
            PictureOption("u218_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u218_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收藏",
        targetPinyin = "shōucáng",
        targetTranslation = "mengoleksi",
        correctAnswer = "mengoleksi",
        audioToSpeak = "收藏",
        pictureOptions = listOf(
            PictureOption("u218_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u218_s4_p2_q3_pc1_opt4", "mengoleksi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u218_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u218_s4_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u218_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s4_p2_m3_1", "收藏", "shōucáng", "mengoleksi"),
            MatchPairItem("u218_s4_p2_m3_2", "收购", "shōugòu", "membeli hasil panen"),
            MatchPairItem("u218_s4_p2_m3_3", "收益", "shōuyì", "keuntungan / imbal hasil")
        )
    ),

    Exercise(
        id = "u218_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membeli hasil panen",
        sentenceWithBlank = "收购 (________)",
        targetHanzi = "收购",
        targetPinyin = "shōugòu",
        correctAnswer = "shougou",
        keyboardKeys = listOf("s", "h", "o", "u", "g", "a", "e", "i", "n", "t", "l", "m"),
        audioToSpeak = "收购"
    ),

    Exercise(
        id = "u218_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keuntungan / imbal hasil",
        sentenceWithBlank = "收益 (________)",
        targetHanzi = "收益",
        targetPinyin = "shōuyì",
        correctAnswer = "shouyi",
        keyboardKeys = listOf("s", "h", "o", "u", "y", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "收益"
    ),

    Exercise(
        id = "u218_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 果园 的 经济 收益 比 去年 增长 了 两成",
        targetPinyin = "Jīnnián guǒyuán de jīngjì shōuyì bǐ qùnián zēngzhǎng le liǎngchéng",
        targetTranslation = "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
        correctAnswer = "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
        audioToSpeak = "今年果园的经济收益比去年增长了两成",
        options = listOf(
            "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
            "Di musim dingin yang membeku bunga plum tetap mekar gagah.",
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
            "Saya menyimpan resep praktis ini di ponsel."
        )
    ),

    Exercise(
        id = "u218_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 喜欢 收藏 各种 老式 邮票",
        targetPinyin = "Yéye xǐhuan shōucáng gèzhǒng lǎoshì yóupiào",
        targetTranslation = "Kakek suka mengoleksi berbagai perangko antik.",
        correctAnswer = "Kakek suka mengoleksi berbagai perangko antik.",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢收藏各种老式邮票",
        options = listOf(
            "Kakek suka mengoleksi berbagai perangko antik.",
            "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
            "Kami baru menanam tiga batang pohon osmanthus di halaman.",
            "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru."
        )
    ),

    Exercise(
        id = "u218_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
        targetHanzi = "今年 果园 的 经济 收益 比 去年 增长 了 两成",
        targetPinyin = "Jīnnián guǒyuán de jīngjì shōuyì bǐ qùnián zēngzhǎng le liǎngchéng",
        wordChips = listOf("增长:zēngzhǎng", "果园:guǒyuán", "收益:shōuyì", "两成:liǎngchéng", "了:le", "比:bǐ", "今年:Jīnnián", "去年:qùnián", "的:de", "经济:jīngjì"),
        correctAnswer = "今年,果园,的,经济,收益,比,去年,增长,了,两成",
        illustrationRes = 0,
        audioToSpeak = "今年果园的经济收益比去年增长了两成"
    ),

    Exercise(
        id = "u218_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek suka mengoleksi berbagai perangko antik.",
        targetHanzi = "爷爷 喜欢 收藏 各种 老式 邮票",
        targetPinyin = "Yéye xǐhuan shōucáng gèzhǒng lǎoshì yóupiào",
        wordChips = listOf("喜欢:xǐhuan", "老式:lǎoshì", "各种:gèzhǒng", "爷爷:Yéye", "邮票:yóupiào", "收藏:shōucáng"),
        correctAnswer = "爷爷,喜欢,收藏,各种,老式,邮票",
        audioToSpeak = "爷爷喜欢收藏各种老式邮票"
    )
)
