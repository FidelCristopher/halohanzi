package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage5Part1Exercises = listOf(
    Exercise(
        id = "u161_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里交通很便利。",
        targetPinyin = "Zhèlǐ jiāotōng hěn biànlì.",
        targetTranslation = "Transportasi di sini sangat praktis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这里:Zhèlǐ", "便利。:biànlì.", "交通:jiāotōng", "很:hěn"),
        correctAnswer = "这里,交通,很,便利。",
        audioToSpeak = "这里交通很便利。"
    ),
    Exercise(
        id = "u161_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我预订了房间。",
        targetPinyin = "Wǒ yùdìng le fángjiān.",
        targetTranslation = "Saya sudah memesan kamar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "房间。:fángjiān.", "预订:yùdìng", "了:le"),
        correctAnswer = "我,预订,了,房间。",
        audioToSpeak = "我预订了房间。"
    ),
    Exercise(
        id = "u161_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里交通很便利。",
        targetPinyin = "Zhèlǐ jiāotōng hěn biànlì.",
        targetTranslation = "Transportasi di sini sangat praktis.",
        sentenceWithBlank = "____ 交通 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "便利。:biànlì.", "交通:jiāotōng", "很:hěn"),
        correctAnswer = "这里,便利。",
        audioToSpeak = "这里交通很便利。"
    ),
    Exercise(
        id = "u161_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我预订了房间。",
        targetPinyin = "Wǒ yùdìng le fángjiān.",
        targetTranslation = "Saya sudah memesan kamar.",
        sentenceWithBlank = "____ 预订 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "房间。:fángjiān.", "预订:yùdìng", "了:le"),
        correctAnswer = "我,房间。",
        audioToSpeak = "我预订了房间。"
    ),
    Exercise(
        id = "u161_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便利",
        targetPinyin = "biànlì",
        targetTranslation = "Nyaman / memudahkan",
        correctAnswer = "Nyaman / memudahkan",
        audioToSpeak = "便利",
        pictureOptions = listOf(
            PictureOption("u161_s5_p1_opt1_1", "Nyaman / memudahkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u161_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u161_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u161_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预订",
        targetPinyin = "yùdìng",
        targetTranslation = "Memesan / reservasi",
        correctAnswer = "Memesan / reservasi",
        audioToSpeak = "预订",
        pictureOptions = listOf(
            PictureOption("u161_s5_p1_opt2_1", "Memesan / reservasi", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u161_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u161_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u161_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u161_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接收",
        targetPinyin = "jiēshōu",
        targetTranslation = "Menerima",
        correctAnswer = "Menerima",
        audioToSpeak = "接收",
        pictureOptions = listOf(
            PictureOption("u161_s5_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u161_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u161_s5_p1_q3_pc1_opt2", "Menerima", "", R.drawable.art_etq_gift, true),
            PictureOption("u161_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u161_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s5_p1_m3_1", "便利", "biànlì", "Nyaman / memudahkan"),
            MatchPairItem("u161_s5_p1_m3_2", "预订", "yùdìng", "Memesan / reservasi"),
            MatchPairItem("u161_s5_p1_m3_3", "接收", "jiēshōu", "Menerima")
        )
    ),

    Exercise(
        id = "u161_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nyaman / memudahkan",
        sentenceWithBlank = "便利 (________)",
        targetHanzi = "便利",
        targetPinyin = "biànlì",
        correctAnswer = "bianli",
        keyboardKeys = listOf("b", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "便利"
    ),

    Exercise(
        id = "u161_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memesan / reservasi",
        sentenceWithBlank = "预订 (________)",
        targetHanzi = "预订",
        targetPinyin = "yùdìng",
        correctAnswer = "yuding",
        keyboardKeys = listOf("y", "u", "d", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "预订"
    ),

    Exercise(
        id = "u161_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 交通 很 便利。",
        targetPinyin = "Zhèlǐ jiāotōng hěn biànlì.",
        targetTranslation = "Transportasi di sini sangat praktis.",
        correctAnswer = "Transportasi di sini sangat praktis.",
        audioToSpeak = "这里交通很便利。",
        options = listOf(
            "Transportasi di sini sangat praktis.",
            "Berbisnis kadang untung kadang rugi.",
            "Setiap orang harus membayar pajak.",
            "Melakukan ini menguntungkan bagimu."
        )
    ),

    Exercise(
        id = "u161_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 预订 了 房间。",
        targetPinyin = "Wǒ yùdìng le fángjiān.",
        targetTranslation = "Saya sudah memesan kamar.",
        correctAnswer = "Saya sudah memesan kamar.",
        illustrationRes = 0,
        audioToSpeak = "我预订了房间。",
        options = listOf(
            "Saya sudah memesan kamar.",
            "Ponsel bisa menerima pesan dengan sangat cepat.",
            "Saya memesan dua lembar tiket secara daring.",
            "Meja ini sangat makan tempat."
        )
    ),

    Exercise(
        id = "u161_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Transportasi di sini sangat praktis.",
        targetHanzi = "这里 交通 很 便利。",
        targetPinyin = "Zhèlǐ jiāotōng hěn biànlì.",
        wordChips = listOf("这里:Zhèlǐ", "便利。:biànlì.", "交通:jiāotōng", "很:hěn"),
        correctAnswer = "这里,交通,很,便利。",
        illustrationRes = 0,
        audioToSpeak = "这里交通很便利。"
    ),

    Exercise(
        id = "u161_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah memesan kamar.",
        targetHanzi = "我 预订 了 房间。",
        targetPinyin = "Wǒ yùdìng le fángjiān.",
        wordChips = listOf("我:Wǒ", "房间。:fángjiān.", "预订:yùdìng", "了:le"),
        correctAnswer = "我,预订,了,房间。",
        audioToSpeak = "我预订了房间。"
    )
)

val bab161Stage5Part2Exercises = listOf(
    Exercise(
        id = "u161_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预订",
        targetPinyin = "yùdìng",
        targetTranslation = "Memesan / reservasi",
        correctAnswer = "Memesan / reservasi",
        audioToSpeak = "预订",
        pictureOptions = listOf(
            PictureOption("u161_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s5_p2_opt1_1", "Memesan / reservasi", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u161_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u161_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接收",
        targetPinyin = "jiēshōu",
        targetTranslation = "Menerima",
        correctAnswer = "Menerima",
        audioToSpeak = "接收",
        pictureOptions = listOf(
            PictureOption("u161_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u161_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u161_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u161_s5_p2_opt2_1", "Menerima", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u161_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便利",
        targetPinyin = "biànlì",
        targetTranslation = "Nyaman / memudahkan",
        correctAnswer = "Nyaman / memudahkan",
        audioToSpeak = "便利",
        pictureOptions = listOf(
            PictureOption("u161_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u161_s5_p2_q3_pc1_opt3", "Nyaman / memudahkan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u161_s5_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u161_s5_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u161_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s5_p2_m3_1", "便利", "biànlì", "Nyaman / memudahkan"),
            MatchPairItem("u161_s5_p2_m3_2", "预订", "yùdìng", "Memesan / reservasi"),
            MatchPairItem("u161_s5_p2_m3_3", "接收", "jiēshōu", "Menerima")
        )
    ),

    Exercise(
        id = "u161_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memesan / reservasi",
        sentenceWithBlank = "预订 (________)",
        targetHanzi = "预订",
        targetPinyin = "yùdìng",
        correctAnswer = "yuding",
        keyboardKeys = listOf("y", "u", "d", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "预订"
    ),

    Exercise(
        id = "u161_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerima",
        sentenceWithBlank = "接收 (________)",
        targetHanzi = "接收",
        targetPinyin = "jiēshōu",
        correctAnswer = "jieshou",
        keyboardKeys = listOf("j", "i", "e", "s", "h", "o", "u", "a", "n", "g", "t", "l"),
        audioToSpeak = "接收"
    ),

    Exercise(
        id = "u161_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 可以 很 快 接收 信息。",
        targetPinyin = "Shǒujī kěyǐ hěn kuài jiēshōu xìnxī.",
        targetTranslation = "Ponsel bisa menerima pesan dengan sangat cepat.",
        correctAnswer = "Ponsel bisa menerima pesan dengan sangat cepat.",
        audioToSpeak = "手机可以很快接收信息。",
        options = listOf(
            "Ponsel bisa menerima pesan dengan sangat cepat.",
            "Setiap orang harus membayar pajak.",
            "Melakukan ini menguntungkan bagimu.",
            "Parkir di sini akan dikenakan denda."
        )
    ),

    Exercise(
        id = "u161_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 网上 预订了 两张 票。",
        targetPinyin = "Wǒ zài wǎngshàng yùdìngle liǎngzhāng piào.",
        targetTranslation = "Saya memesan dua lembar tiket secara daring.",
        correctAnswer = "Saya memesan dua lembar tiket secara daring.",
        illustrationRes = 0,
        audioToSpeak = "我在网上预订了两张票。",
        options = listOf(
            "Saya memesan dua lembar tiket secara daring.",
            "Ponsel bisa menerima pesan dengan sangat cepat.",
            "Meja ini sangat makan tempat.",
            "Dia punya syarat untuk ikut lomba."
        )
    ),

    Exercise(
        id = "u161_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel bisa menerima pesan dengan sangat cepat.",
        targetHanzi = "手机 可以 很 快 接收 信息。",
        targetPinyin = "Shǒujī kěyǐ hěn kuài jiēshōu xìnxī.",
        wordChips = listOf("可以:kěyǐ", "很:hěn", "快:kuài", "接收:jiēshōu", "手机:Shǒujī", "信息。:xìnxī."),
        correctAnswer = "手机,可以,很,快,接收,信息。",
        illustrationRes = 0,
        audioToSpeak = "手机可以很快接收信息。"
    ),

    Exercise(
        id = "u161_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memesan dua lembar tiket secara daring.",
        targetHanzi = "我 在 网上 预订了 两张 票。",
        targetPinyin = "Wǒ zài wǎngshàng yùdìngle liǎngzhāng piào.",
        wordChips = listOf("我:Wǒ", "在:zài", "两张:liǎngzhāng", "票。:piào.", "网上:wǎngshàng", "预订了:yùdìngle"),
        correctAnswer = "我,在,网上,预订了,两张,票。",
        audioToSpeak = "我在网上预订了两张票。"
    )
)
