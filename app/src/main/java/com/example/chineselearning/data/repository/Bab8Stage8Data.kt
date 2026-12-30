package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 8: Beberapa & Setengah
 * Kosakata: 一些 (yìxiē), 一半 (yíbàn)
 */

val bab8Stage8Part1Exercises = listOf(
    Exercise(
        id = "u8_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了一些菜",
        targetPinyin = "Wǒ mǎi le yìxiē cài",
        targetTranslation = "Saya membeli beberapa sayuran.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一些:yìxiē", "了:le", "我:Wǒ", "菜:cài", "买:mǎi"),
        correctAnswer = "我,买,了,一些,菜",
        audioToSpeak = "我买了一些菜。"
    ),
    Exercise(
        id = "u8_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个蛋糕吃了一半",
        targetPinyin = "Zhègè dàngāo chī le yíbàn",
        targetTranslation = "Kue ini sudah dimakan separuh.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "蛋糕:dàngāo", "了:le", "这个:Zhègè", "一半:yíbàn"),
        correctAnswer = "这个,蛋糕,吃,了,一半",
        audioToSpeak = "这个蛋糕吃了一半。"
    ),
    Exercise(
        id = "u8_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了一些菜",
        targetPinyin = "Wǒ mǎi le yìxiē cài",
        targetTranslation = "Saya membeli beberapa sayuran.",
        sentenceWithBlank = "____ 买 了 一些 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "菜:cài", "一些:yìxiē", "了:le"),
        correctAnswer = "我,菜",
        audioToSpeak = "我买了一些菜。"
    ),
    Exercise(
        id = "u8_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个蛋糕吃了一半",
        targetPinyin = "Zhègè dàngāo chī le yíbàn",
        targetTranslation = "Kue ini sudah dimakan separuh.",
        sentenceWithBlank = "____ 蛋糕 吃 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "一半:yíbàn", "吃:chī", "蛋糕:dàngāo"),
        correctAnswer = "这个,一半",
        audioToSpeak = "这个蛋糕吃了一半。"
    ),
    Exercise(
        id = "u8_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一些",
        targetPinyin = "yìxiē",
        targetTranslation = "beberapa / sejumlah",
        correctAnswer = "beberapa / sejumlah",
        audioToSpeak = "一些",
        pictureOptions = listOf(
            PictureOption("u8_s8_p1_p1_1", "beberapa / sejumlah", "", R.drawable.art_num_digits, true),
            PictureOption("u8_s8_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u8_s8_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u8_s8_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u8_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一半",
        targetPinyin = "yíbàn",
        targetTranslation = "setengah / separuh",
        correctAnswer = "setengah / separuh",
        audioToSpeak = "一半",
        pictureOptions = listOf(
            PictureOption("u8_s8_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u8_s8_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u8_s8_p1_p2_1", "setengah / separuh", "", R.drawable.art_num_digits, true),
            PictureOption("u8_s8_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u8_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s8_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s8_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u8_s8_p1_q3_pc1_opt2", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s8_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u8_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s8_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s8_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u8_s8_p1_q3_pc2_opt3", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s8_p1_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u8_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s8_p1_q3_1", "一些", "yìxiē", "beberapa / sejumlah"),
            MatchPairItem("u8_s8_p1_q3_2", "一半", "yíbàn", "setengah / separuh"),
            MatchPairItem("u8_s8_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s8_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beberapa / sejumlah",
        sentenceWithBlank = "一些 (________)",
        targetHanzi = "一些",
        targetPinyin = "yìxiē",
        correctAnswer = "yixie",
        keyboardKeys = listOf("y", "i", "x", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一些"
    ),
    Exercise(
        id = "u8_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah / separuh",
        sentenceWithBlank = "一半 (________)",
        targetHanzi = "一半",
        targetPinyin = "yíbàn",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一半"
    ),
    Exercise(
        id = "u8_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 了 一些 菜",
        targetPinyin = "Wǒ mǎi le yìxiē cài",
        targetTranslation = "Saya membeli beberapa sayuran.",
        options = listOf(
            "Saya membeli beberapa sayuran.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli beberapa sayuran.",
        audioToSpeak = "我买了一些菜。"
    ),
    Exercise(
        id = "u8_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 蛋糕 吃 了 一半",
        targetPinyin = "Zhègè dàngāo chī le yíbàn",
        targetTranslation = "Kue ini sudah dimakan separuh.",
        options = listOf(
            "Kue ini sudah dimakan separuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kue ini sudah dimakan separuh.",
        audioToSpeak = "这个蛋糕吃了一半。"
    ),
    Exercise(
        id = "u8_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 买 了 一些 菜",
        targetPinyin = "Wǒ mǎi le yìxiē cài",
        targetTranslation = "Saya membeli beberapa sayuran.",
        sentenceWithBlank = "Saya membeli ________ sayuran.",
        options = listOf("menjual", "beberapa", "barang", "membeli"),
        correctAnswer = "beberapa",
        audioToSpeak = "我买了一些菜。"
    ),
    Exercise(
        id = "u8_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli beberapa sayuran.",
        targetHanzi = "我 买 了 一些 菜",
        targetPinyin = "Wǒ mǎi le yìxiē cài",
        wordChips = listOf("一些:yìxiē", "了:le", "我:Wǒ", "菜:cài", "买:mǎi"),
        correctAnswer = "我,买,了,一些,菜",
        illustrationRes = 0,
        audioToSpeak = "我买了一些菜。"
    ),
    Exercise(
        id = "u8_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kue ini sudah dimakan separuh.",
        targetHanzi = "这个 蛋糕 吃 了 一半",
        targetPinyin = "Zhègè dàngāo chī le yíbàn",
        wordChips = listOf("吃:chī", "蛋糕:dàngāo", "了:le", "这个:Zhègè", "一半:yíbàn"),
        correctAnswer = "这个,蛋糕,吃,了,一半",
        audioToSpeak = "这个蛋糕吃了一半。"
    )
)

val bab8Stage8Part2Exercises = listOf(
    Exercise(
        id = "u8_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一些",
        targetPinyin = "yìxiē",
        targetTranslation = "beberapa / sejumlah",
        correctAnswer = "beberapa / sejumlah",
        audioToSpeak = "一些",
        pictureOptions = listOf(
            PictureOption("u8_s8_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u8_s8_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u8_s8_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s8_p2_p1_1", "beberapa / sejumlah", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u8_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一半",
        targetPinyin = "yíbàn",
        targetTranslation = "setengah / separuh",
        correctAnswer = "setengah / separuh",
        audioToSpeak = "一半",
        pictureOptions = listOf(
            PictureOption("u8_s8_p2_p2_1", "setengah / separuh", "", R.drawable.art_num_digits, true),
            PictureOption("u8_s8_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u8_s8_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u8_s8_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u8_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s8_p2_q3_pc1_opt3", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s8_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u8_s8_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u8_s8_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u8_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s8_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s8_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u8_s8_p2_q3_pc2_opt2", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s8_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u8_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s8_p2_q3_1", "一些", "yìxiē", "beberapa / sejumlah"),
            MatchPairItem("u8_s8_p2_q3_2", "一半", "yíbàn", "setengah / separuh"),
            MatchPairItem("u8_s8_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s8_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beberapa / sejumlah",
        sentenceWithBlank = "一些 (________)",
        targetHanzi = "一些",
        targetPinyin = "yìxiē",
        correctAnswer = "yixie",
        keyboardKeys = listOf("y", "i", "x", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一些"
    ),
    Exercise(
        id = "u8_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setengah / separuh",
        sentenceWithBlank = "一半 (________)",
        targetHanzi = "一半",
        targetPinyin = "yíbàn",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一半"
    ),
    Exercise(
        id = "u8_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市打折 这些 零食 只卖 一半 价钱",
        targetPinyin = "Chāoshìdǎzhé zhèxiē língshí zhǐmài yíbàn jiàqian",
        targetTranslation = "Supermarket diskon, camilan ini dijual setengah harga saja.",
        options = listOf(
            "Supermarket diskon, camilan ini dijual setengah harga saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supermarket diskon, camilan ini dijual setengah harga saja.",
        audioToSpeak = "超市打折这些零食只卖一半价钱。"
    ),
    Exercise(
        id = "u8_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冰箱 里还有 一些 牛奶 和 水果",
        targetPinyin = "Bīngxiāng lǐháiyǒu yìxiē niúnǎi hé shuǐguǒ",
        targetTranslation = "Di dalam kulkas masih ada beberapa susu dan buah.",
        options = listOf(
            "Di dalam kulkas masih ada beberapa susu dan buah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kulkas masih ada beberapa susu dan buah.",
        audioToSpeak = "冰箱里还有一些牛奶和水果。"
    ),
    Exercise(
        id = "u8_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "超市打折 这些 零食 只卖 一半 价钱",
        targetPinyin = "Chāoshìdǎzhé zhèxiē língshí zhǐmài yíbàn jiàqian",
        targetTranslation = "Supermarket diskon, camilan ini dijual setengah harga saja.",
        sentenceWithBlank = "Arti dari 「一些」 adalah ________.",
        options = listOf("beberapa", "membeli", "barang", "menjual"),
        correctAnswer = "beberapa",
        audioToSpeak = "超市打折这些零食只卖一半价钱。"
    ),
    Exercise(
        id = "u8_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Supermarket diskon, camilan ini dijual setengah harga saja.",
        targetHanzi = "超市打折 这些 零食 只卖 一半 价钱",
        targetPinyin = "Chāoshìdǎzhé zhèxiē língshí zhǐmài yíbàn jiàqian",
        wordChips = listOf("零食:língshí", "这些:zhèxiē", "超市打折:Chāoshìdǎzhé", "只卖:zhǐmài", "价钱:jiàqian", "一半:yíbàn"),
        correctAnswer = "超市打折,这些,零食,只卖,一半,价钱",
        illustrationRes = 0,
        audioToSpeak = "超市打折这些零食只卖一半价钱。"
    ),
    Exercise(
        id = "u8_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dalam kulkas masih ada beberapa susu dan buah.",
        targetHanzi = "冰箱 里还有 一些 牛奶 和 水果",
        targetPinyin = "Bīngxiāng lǐháiyǒu yìxiē niúnǎi hé shuǐguǒ",
        wordChips = listOf("水果:shuǐguǒ", "一些:yìxiē", "冰箱:Bīngxiāng", "里还有:lǐháiyǒu", "和:hé", "牛奶:niúnǎi"),
        correctAnswer = "冰箱,里还有,一些,牛奶,和,水果",
        audioToSpeak = "冰箱里还有一些牛奶和水果。"
    )
)
