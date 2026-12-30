package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab122Stage5Part1Exercises = listOf(
    Exercise(
        id = "u122_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的手机没话费了。",
        targetPinyin = "Wǒde shǒujī méi huàfèi le.",
        targetTranslation = "Ponsel saya sudah kehabisan pulsa.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我的:Wǒde", "话费:huàfèi", "了。:le.", "没:méi", "手机:shǒujī"),
        correctAnswer = "我的,手机,没,话费,了。",
        audioToSpeak = "我的手机没话费了。"
    ),
    Exercise(
        id = "u122_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次旅游花费不多。",
        targetPinyin = "Zhècì lǚyóu huāfèi bù duō.",
        targetTranslation = "Biaya wisata kali ini tidak banyak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("旅游:lǚyóu", "多。:duō.", "花费:huāfèi", "不:bù", "这次:Zhècì"),
        correctAnswer = "这次,旅游,花费,不,多。",
        audioToSpeak = "这次旅游花费不多。"
    ),
    Exercise(
        id = "u122_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的手机没话费了。",
        targetPinyin = "Wǒde shǒujī méi huàfèi le.",
        targetTranslation = "Ponsel saya sudah kehabisan pulsa.",
        sentenceWithBlank = "____ 手机 没 话费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "了。:le.", "话费:huàfèi", "没:méi"),
        correctAnswer = "我的,了。",
        audioToSpeak = "我的手机没话费了。"
    ),
    Exercise(
        id = "u122_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次旅游花费不多。",
        targetPinyin = "Zhècì lǚyóu huāfèi bù duō.",
        targetTranslation = "Biaya wisata kali ini tidak banyak.",
        sentenceWithBlank = "____ 旅游 花费 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "多。:duō.", "旅游:lǚyóu", "花费:huāfèi"),
        correctAnswer = "这次,多。",
        audioToSpeak = "这次旅游花费不多。"
    ),
    Exercise(
        id = "u122_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花费",
        targetPinyin = "huāfèi",
        targetTranslation = "Menghabiskan / biaya",
        correctAnswer = "Menghabiskan / biaya",
        audioToSpeak = "花费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u122_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u122_s5_p1_opt1_1", "Menghabiskan / biaya", "", R.drawable.art_nature_flower, true),
            PictureOption("u122_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u122_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话费",
        targetPinyin = "huàfèi",
        targetTranslation = "Pulsa / biaya telepon",
        correctAnswer = "Pulsa / biaya telepon",
        audioToSpeak = "话费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u122_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u122_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u122_s5_p1_opt2_1", "Pulsa / biaya telepon", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运费",
        targetPinyin = "yùnfèi",
        targetTranslation = "Ongkos kirim",
        correctAnswer = "Ongkos kirim",
        audioToSpeak = "运费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u122_s5_p1_q3_pc1_opt2", "Ongkos kirim", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u122_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s5_p1_m3_1", "花费", "huāfèi", "Menghabiskan / biaya"),
            MatchPairItem("u122_s5_p1_m3_2", "话费", "huàfèi", "Pulsa / biaya telepon"),
            MatchPairItem("u122_s5_p1_m3_3", "运费", "yùnfèi", "Ongkos kirim")
        )
    ),

    Exercise(
        id = "u122_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghabiskan / biaya",
        sentenceWithBlank = "花费 (________)",
        targetHanzi = "花费",
        targetPinyin = "huāfèi",
        correctAnswer = "huafei",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "花费"
    ),

    Exercise(
        id = "u122_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pulsa / biaya telepon",
        sentenceWithBlank = "话费 (________)",
        targetHanzi = "话费",
        targetPinyin = "huàfèi",
        correctAnswer = "huafei",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "话费"
    ),

    Exercise(
        id = "u122_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 手机 没 话费 了。",
        targetPinyin = "Wǒde shǒujī méi huàfèi le.",
        targetTranslation = "Ponsel saya sudah kehabisan pulsa.",
        correctAnswer = "Ponsel saya sudah kehabisan pulsa.",
        audioToSpeak = "我的手机没话费了。",
        options = listOf(
            "Ponsel saya sudah kehabisan pulsa.",
            "Kabarnya bulan depan sayuran mungkin akan naik harga.",
            "Hari ini baju ada diskon.",
            "Dengan begini bisa menghemat banyak uang."
        )
    ),

    Exercise(
        id = "u122_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这次 旅游 花费 不 多。",
        targetPinyin = "Zhècì lǚyóu huāfèi bù duō.",
        targetTranslation = "Biaya wisata kali ini tidak banyak.",
        correctAnswer = "Biaya wisata kali ini tidak banyak.",
        illustrationRes = 0,
        audioToSpeak = "这次旅游花费不多。",
        options = listOf(
            "Biaya wisata kali ini tidak banyak.",
            "Membeli buku ini di internet gratis ongkos kirim.",
            "Dia menghabiskan dua jam untuk memasak makan malam.",
            "Berbelanja di sini sangat praktis."
        )
    ),

    Exercise(
        id = "u122_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel saya sudah kehabisan pulsa.",
        targetHanzi = "我的 手机 没 话费 了。",
        targetPinyin = "Wǒde shǒujī méi huàfèi le.",
        wordChips = listOf("我的:Wǒde", "话费:huàfèi", "了。:le.", "没:méi", "手机:shǒujī"),
        correctAnswer = "我的,手机,没,话费,了。",
        illustrationRes = 0,
        audioToSpeak = "我的手机没话费了。"
    ),

    Exercise(
        id = "u122_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Biaya wisata kali ini tidak banyak.",
        targetHanzi = "这次 旅游 花费 不 多。",
        targetPinyin = "Zhècì lǚyóu huāfèi bù duō.",
        wordChips = listOf("旅游:lǚyóu", "多。:duō.", "花费:huāfèi", "不:bù", "这次:Zhècì"),
        correctAnswer = "这次,旅游,花费,不,多。",
        audioToSpeak = "这次旅游花费不多。"
    )
)

val bab122Stage5Part2Exercises = listOf(
    Exercise(
        id = "u122_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话费",
        targetPinyin = "huàfèi",
        targetTranslation = "Pulsa / biaya telepon",
        correctAnswer = "Pulsa / biaya telepon",
        audioToSpeak = "话费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u122_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u122_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u122_s5_p2_opt1_1", "Pulsa / biaya telepon", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u122_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运费",
        targetPinyin = "yùnfèi",
        targetTranslation = "Ongkos kirim",
        correctAnswer = "Ongkos kirim",
        audioToSpeak = "运费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p2_opt2_1", "Ongkos kirim", "", R.drawable.art_yuan_currency, true),
            PictureOption("u122_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u122_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u122_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u122_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花费",
        targetPinyin = "huāfèi",
        targetTranslation = "Menghabiskan / biaya",
        correctAnswer = "Menghabiskan / biaya",
        audioToSpeak = "花费",
        pictureOptions = listOf(
            PictureOption("u122_s5_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u122_s5_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u122_s5_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u122_s5_p2_q3_pc1_opt3", "Menghabiskan / biaya", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u122_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u122_s5_p2_m3_1", "花费", "huāfèi", "Menghabiskan / biaya"),
            MatchPairItem("u122_s5_p2_m3_2", "话费", "huàfèi", "Pulsa / biaya telepon"),
            MatchPairItem("u122_s5_p2_m3_3", "运费", "yùnfèi", "Ongkos kirim")
        )
    ),

    Exercise(
        id = "u122_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pulsa / biaya telepon",
        sentenceWithBlank = "话费 (________)",
        targetHanzi = "话费",
        targetPinyin = "huàfèi",
        correctAnswer = "huafei",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "话费"
    ),

    Exercise(
        id = "u122_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ongkos kirim",
        sentenceWithBlank = "运费 (________)",
        targetHanzi = "运费",
        targetPinyin = "yùnfèi",
        correctAnswer = "yunfei",
        keyboardKeys = listOf("y", "u", "n", "f", "e", "i", "a", "o", "g", "h", "s", "t"),
        audioToSpeak = "运费"
    ),

    Exercise(
        id = "u122_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 网上 买 这本 书免 运费。",
        targetPinyin = "Zài wǎngshàng mǎi zhèběn shūmiǎn yùnfèi.",
        targetTranslation = "Membeli buku ini di internet gratis ongkos kirim.",
        correctAnswer = "Membeli buku ini di internet gratis ongkos kirim.",
        audioToSpeak = "在网上买这本书免运费。",
        options = listOf(
            "Membeli buku ini di internet gratis ongkos kirim.",
            "Hari ini baju ada diskon.",
            "Dengan begini bisa menghemat banyak uang.",
            "Naik kereta bawah tanah ke kantor bisa menghemat waktu."
        )
    ),

    Exercise(
        id = "u122_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 花费了 两 小时 做 晚饭。",
        targetPinyin = "Tā huāfèile liǎng xiǎoshí zuò wǎnfàn.",
        targetTranslation = "Dia menghabiskan dua jam untuk memasak makan malam.",
        correctAnswer = "Dia menghabiskan dua jam untuk memasak makan malam.",
        illustrationRes = 0,
        audioToSpeak = "她花费了两小时做晚饭。",
        options = listOf(
            "Dia menghabiskan dua jam untuk memasak makan malam.",
            "Membeli buku ini di internet gratis ongkos kirim.",
            "Berbelanja di sini sangat praktis.",
            "Konsumen menyukai produk yang bagus."
        )
    ),

    Exercise(
        id = "u122_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membeli buku ini di internet gratis ongkos kirim.",
        targetHanzi = "在 网上 买 这本 书免 运费。",
        targetPinyin = "Zài wǎngshàng mǎi zhèběn shūmiǎn yùnfèi.",
        wordChips = listOf("在:Zài", "网上:wǎngshàng", "这本:zhèběn", "运费。:yùnfèi.", "书免:shūmiǎn", "买:mǎi"),
        correctAnswer = "在,网上,买,这本,书免,运费。",
        illustrationRes = 0,
        audioToSpeak = "在网上买这本书免运费。"
    ),

    Exercise(
        id = "u122_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menghabiskan dua jam untuk memasak makan malam.",
        targetHanzi = "她 花费了 两 小时 做 晚饭。",
        targetPinyin = "Tā huāfèile liǎng xiǎoshí zuò wǎnfàn.",
        wordChips = listOf("两:liǎng", "晚饭。:wǎnfàn.", "她:Tā", "花费了:huāfèile", "小时:xiǎoshí", "做:zuò"),
        correctAnswer = "她,花费了,两,小时,做,晚饭。",
        audioToSpeak = "她花费了两小时做晚饭。"
    )
)
