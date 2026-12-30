package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage3Part1Exercises = listOf(
    Exercise(
        id = "u206_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈喜欢去超市买新鲜的有机蔬菜",
        targetPinyin = "Māma xǐhuan qù chāoshì mǎi xīnxiān de yǒujī shūcài",
        targetTranslation = "Ibu suka membeli sayuran organik segar di supermarket.",
        dialogueSpeakerText = "这盘炒花生又香又脆",
        dialogueSpeakerPinyin = "Zhè pán chǎo huāshēng yòu xiāng yòu cuì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:Māma", "去:qù", "超市:chāoshì", "有机:yǒujī", "的:de", "喜欢:xǐhuan", "蔬菜:shūcài", "新鲜:xīnxiān", "买:mǎi"),
        correctAnswer = "妈妈,喜欢,去,超市,买,新鲜,的,有机,蔬菜",
        audioToSpeak = "妈妈喜欢去超市买新鲜的有机蔬菜"
    ),
    Exercise(
        id = "u206_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这盘炒花生又香又脆",
        targetPinyin = "Zhè pán chǎo huāshēng yòu xiāng yòu cuì",
        targetTranslation = "Sepiring kacang tanah goreng ini harum dan renyah.",
        dialogueSpeakerText = "妈妈喜欢去超市买新鲜的有机蔬菜",
        dialogueSpeakerPinyin = "Māma xǐhuan qù chāoshì mǎi xīnxiān de yǒujī shūcài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "香:xiāng", "花生:huāshēng", "又:yòu", "又:yòu", "炒:chǎo", "脆:cuì", "盘:pán"),
        correctAnswer = "这,盘,炒,花生,又,香,又,脆",
        audioToSpeak = "这盘炒花生又香又脆"
    ),
    Exercise(
        id = "u206_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈喜欢去超市买新鲜的有机蔬菜",
        targetPinyin = "Māma xǐhuan qù chāoshì mǎi xīnxiān de yǒujī shūcài",
        targetTranslation = "Ibu suka membeli sayuran organik segar di supermarket.",
        sentenceWithBlank = "____ 喜欢 去 超市 买 新鲜 的 有机 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "蔬菜:shūcài", "去:qù", "超市:chāoshì"),
        correctAnswer = "妈妈,蔬菜",
        audioToSpeak = "妈妈喜欢去超市买新鲜的有机蔬菜"
    ),
    Exercise(
        id = "u206_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这盘炒花生又香又脆",
        targetPinyin = "Zhè pán chǎo huāshēng yòu xiāng yòu cuì",
        targetTranslation = "Sepiring kacang tanah goreng ini harum dan renyah.",
        sentenceWithBlank = "____ 盘 炒 花生 又 香 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "脆:cuì", "香:xiāng", "花生:huāshēng"),
        correctAnswer = "这,脆",
        audioToSpeak = "这盘炒花生又香又脆"
    ),
    Exercise(
        id = "u206_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有机",
        targetPinyin = "yǒujī",
        targetTranslation = "organik",
        correctAnswer = "organik",
        audioToSpeak = "有机",
        pictureOptions = listOf(
            PictureOption("u206_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u206_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u206_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u206_s3_p1_opt1_1", "organik", "", R.drawable.art_tour_airport, true)
        )
    ),

    Exercise(
        id = "u206_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花生",
        targetPinyin = "huāshēng",
        targetTranslation = "kacang tanah",
        correctAnswer = "kacang tanah",
        audioToSpeak = "花生",
        pictureOptions = listOf(
            PictureOption("u206_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u206_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u206_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u206_s3_p1_opt2_1", "kacang tanah", "", R.drawable.art_food_bread, true)
        )
    ),

    Exercise(
        id = "u206_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棉",
        targetPinyin = "mián",
        targetTranslation = "kapas / katun",
        correctAnswer = "kapas / katun",
        audioToSpeak = "棉",
        pictureOptions = listOf(
            PictureOption("u206_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s3_p1_q3_pc1_opt1", "kapas / katun", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u206_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u206_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s3_p1_m3_1", "有机", "yǒujī", "organik"),
            MatchPairItem("u206_s3_p1_m3_2", "花生", "huāshēng", "kacang tanah"),
            MatchPairItem("u206_s3_p1_m3_3", "棉", "mián", "kapas / katun")
        )
    ),

    Exercise(
        id = "u206_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "organik",
        sentenceWithBlank = "有机 (________)",
        targetHanzi = "有机",
        targetPinyin = "yǒujī",
        correctAnswer = "youji",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "有机"
    ),

    Exercise(
        id = "u206_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kacang tanah",
        sentenceWithBlank = "花生 (________)",
        targetHanzi = "花生",
        targetPinyin = "huāshēng",
        correctAnswer = "huasheng",
        keyboardKeys = listOf("h", "u", "a", "s", "e", "n", "g", "i", "o", "t", "l", "m"),
        audioToSpeak = "花生"
    ),

    Exercise(
        id = "u206_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 喜欢 去 超市 买 新鲜 的 有机 蔬菜",
        targetPinyin = "Māma xǐhuan qù chāoshì mǎi xīnxiān de yǒujī shūcài",
        targetTranslation = "Ibu suka membeli sayuran organik segar di supermarket.",
        correctAnswer = "Ibu suka membeli sayuran organik segar di supermarket.",
        audioToSpeak = "妈妈喜欢去超市买新鲜的有机蔬菜",
        options = listOf(
            "Ibu suka membeli sayuran organik segar di supermarket.",
            "Mengisi daya dengan benar bisa memperpanjang umur baterai ponsel.",
            "Sepiring kacang tanah goreng ini harum dan renyah.",
            "Kemeja katun murni ini sangat lembut dipakai."
        )
    ),

    Exercise(
        id = "u206_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 盘 炒 花生 又 香 又 脆",
        targetPinyin = "Zhè pán chǎo huāshēng yòu xiāng yòu cuì",
        targetTranslation = "Sepiring kacang tanah goreng ini harum dan renyah.",
        correctAnswer = "Sepiring kacang tanah goreng ini harum dan renyah.",
        illustrationRes = 0,
        audioToSpeak = "这盘炒花生又香又脆",
        options = listOf(
            "Sepiring kacang tanah goreng ini harum dan renyah.",
            "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
            "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
            "Porselen biru putih Jingdezhen terkenal di seluruh dunia."
        )
    ),

    Exercise(
        id = "u206_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu suka membeli sayuran organik segar di supermarket.",
        targetHanzi = "妈妈 喜欢 去 超市 买 新鲜 的 有机 蔬菜",
        targetPinyin = "Māma xǐhuan qù chāoshì mǎi xīnxiān de yǒujī shūcài",
        wordChips = listOf("妈妈:Māma", "去:qù", "超市:chāoshì", "有机:yǒujī", "的:de", "喜欢:xǐhuan", "蔬菜:shūcài", "新鲜:xīnxiān", "买:mǎi"),
        correctAnswer = "妈妈,喜欢,去,超市,买,新鲜,的,有机,蔬菜",
        illustrationRes = 0,
        audioToSpeak = "妈妈喜欢去超市买新鲜的有机蔬菜"
    ),

    Exercise(
        id = "u206_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepiring kacang tanah goreng ini harum dan renyah.",
        targetHanzi = "这 盘 炒 花生 又 香 又 脆",
        targetPinyin = "Zhè pán chǎo huāshēng yòu xiāng yòu cuì",
        wordChips = listOf("这:Zhè", "香:xiāng", "花生:huāshēng", "又:yòu", "又:yòu", "炒:chǎo", "脆:cuì", "盘:pán"),
        correctAnswer = "这,盘,炒,花生,又,香,又,脆",
        audioToSpeak = "这盘炒花生又香又脆"
    )
)

val bab206Stage3Part2Exercises = listOf(
    Exercise(
        id = "u206_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "花生",
        targetPinyin = "huāshēng",
        targetTranslation = "kacang tanah",
        correctAnswer = "kacang tanah",
        audioToSpeak = "花生",
        pictureOptions = listOf(
            PictureOption("u206_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u206_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u206_s3_p2_opt1_1", "kacang tanah", "", R.drawable.art_food_bread, true),
            PictureOption("u206_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u206_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棉",
        targetPinyin = "mián",
        targetTranslation = "kapas / katun",
        correctAnswer = "kapas / katun",
        audioToSpeak = "棉",
        pictureOptions = listOf(
            PictureOption("u206_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u206_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u206_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u206_s3_p2_opt2_1", "kapas / katun", "", R.drawable.art_cloth_shirt, true)
        )
    ),

    Exercise(
        id = "u206_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有机",
        targetPinyin = "yǒujī",
        targetTranslation = "organik",
        correctAnswer = "organik",
        audioToSpeak = "有机",
        pictureOptions = listOf(
            PictureOption("u206_s3_p2_q3_pc1_opt1", "organik", "", R.drawable.art_tour_airport, true),
            PictureOption("u206_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u206_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u206_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u206_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s3_p2_m3_1", "有机", "yǒujī", "organik"),
            MatchPairItem("u206_s3_p2_m3_2", "花生", "huāshēng", "kacang tanah"),
            MatchPairItem("u206_s3_p2_m3_3", "棉", "mián", "kapas / katun")
        )
    ),

    Exercise(
        id = "u206_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kacang tanah",
        sentenceWithBlank = "花生 (________)",
        targetHanzi = "花生",
        targetPinyin = "huāshēng",
        correctAnswer = "huasheng",
        keyboardKeys = listOf("h", "u", "a", "s", "e", "n", "g", "i", "o", "t", "l", "m"),
        audioToSpeak = "花生"
    ),

    Exercise(
        id = "u206_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapas / katun",
        sentenceWithBlank = "棉 (________)",
        targetHanzi = "棉",
        targetPinyin = "mián",
        correctAnswer = "mian",
        keyboardKeys = listOf("m", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "棉"
    ),

    Exercise(
        id = "u206_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 纯 棉 衬衫 穿 起来 非常 柔软",
        targetPinyin = "Zhè jiàn chún mián chènshān chuān qǐlái fēicháng róuruǎn",
        targetTranslation = "Kemeja katun murni ini sangat lembut dipakai.",
        correctAnswer = "Kemeja katun murni ini sangat lembut dipakai.",
        audioToSpeak = "这件纯棉衬衫穿起来非常柔软",
        options = listOf(
            "Kemeja katun murni ini sangat lembut dipakai.",
            "Ibu suka membeli sayuran organik segar di supermarket.",
            "Sepiring kacang tanah goreng ini harum dan renyah.",
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi."
        )
    ),

    Exercise(
        id = "u206_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "如果 对 花生 过敏 买 零食 时 要 看 配料表",
        targetPinyin = "Rúguǒ duì huāshēng guòmǐn mǎi língshí shí yào kàn pèiliàobiǎo",
        targetTranslation = "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
        correctAnswer = "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
        illustrationRes = 0,
        audioToSpeak = "如果对花生过敏买零食时要看配料表",
        options = listOf(
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
            "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
            "Porselen biru putih Jingdezhen terkenal di seluruh dunia.",
            "Di dinding pintu dapur terpasang dua buah sakelar."
        )
    ),

    Exercise(
        id = "u206_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja katun murni ini sangat lembut dipakai.",
        targetHanzi = "这 件 纯 棉 衬衫 穿 起来 非常 柔软",
        targetPinyin = "Zhè jiàn chún mián chènshān chuān qǐlái fēicháng róuruǎn",
        wordChips = listOf("件:jiàn", "棉:mián", "起来:qǐlái", "这:Zhè", "穿:chuān", "非常:fēicháng", "柔软:róuruǎn", "衬衫:chènshān", "纯:chún"),
        correctAnswer = "这,件,纯,棉,衬衫,穿,起来,非常,柔软",
        illustrationRes = 0,
        audioToSpeak = "这件纯棉衬衫穿起来非常柔软"
    ),

    Exercise(
        id = "u206_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
        targetHanzi = "如果 对 花生 过敏 买 零食 时 要 看 配料表",
        targetPinyin = "Rúguǒ duì huāshēng guòmǐn mǎi língshí shí yào kàn pèiliàobiǎo",
        wordChips = listOf("要:yào", "如果:Rúguǒ", "花生:huāshēng", "对:duì", "过敏:guòmǐn", "买:mǎi", "看:kàn", "配料表:pèiliàobiǎo", "时:shí", "零食:língshí"),
        correctAnswer = "如果,对,花生,过敏,买,零食,时,要,看,配料表",
        audioToSpeak = "如果对花生过敏买零食时要看配料表"
    )
)
