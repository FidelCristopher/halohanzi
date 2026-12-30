package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 6: Potong (Baju) & Baru
 * Kosakata: 件 (jiàn), 新 (xīn)
 */

val bab8Stage6Part1Exercises = listOf(
    Exercise(
        id = "u8_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买两件衣服",
        targetPinyin = "Wǒ mǎi liǎng jiàn yīfu",
        targetTranslation = "Saya beli dua potong baju.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("件:jiàn", "买:mǎi", "我:Wǒ", "衣服:yīfu", "两:liǎng"),
        correctAnswer = "我,买,两,件,衣服",
        audioToSpeak = "我买两件衣服。"
    ),
    Exercise(
        id = "u8_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我新手机",
        targetPinyin = "Zhè shì wǒ xīn shǒujī",
        targetTranslation = "Ini ponsel baru saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "是:shì", "手机:shǒujī", "新:xīn", "这:Zhè"),
        correctAnswer = "这,是,我,新,手机",
        audioToSpeak = "这是我新手机。"
    ),
    Exercise(
        id = "u8_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买两件衣服",
        targetPinyin = "Wǒ mǎi liǎng jiàn yīfu",
        targetTranslation = "Saya beli dua potong baju.",
        sentenceWithBlank = "____ 买 两 件 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "衣服:yīfu", "件:jiàn", "买:mǎi"),
        correctAnswer = "我,衣服",
        audioToSpeak = "我买两件衣服。"
    ),
    Exercise(
        id = "u8_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我新手机",
        targetPinyin = "Zhè shì wǒ xīn shǒujī",
        targetTranslation = "Ini ponsel baru saya.",
        sentenceWithBlank = "____ 是 我 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "手机:shǒujī", "我:wǒ", "是:shì"),
        correctAnswer = "这,手机",
        audioToSpeak = "这是我新手机。"
    ),
    Exercise(
        id = "u8_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "件",
        targetPinyin = "jiàn",
        targetTranslation = "helai / potong (baju)",
        correctAnswer = "helai / potong (baju)",
        audioToSpeak = "件",
        pictureOptions = listOf(
            PictureOption("u8_s6_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s6_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s6_p1_p1_1", "helai / potong (baju)", "", R.drawable.art_cloth_coat, true),
            PictureOption("u8_s6_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u8_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新",
        targetPinyin = "xīn",
        targetTranslation = "baru",
        correctAnswer = "baru",
        audioToSpeak = "新",
        pictureOptions = listOf(
            PictureOption("u8_s6_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u8_s6_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u8_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u8_s6_p1_p2_1", "baru", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u8_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s6_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u8_s6_p1_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s6_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u8_s6_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u8_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s6_p1_q3_pc2_opt1", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s6_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u8_s6_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u8_s6_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u8_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s6_p1_q3_1", "件", "jiàn", "helai / potong (baju)"),
            MatchPairItem("u8_s6_p1_q3_2", "新", "xīn", "baru"),
            MatchPairItem("u8_s6_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s6_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "helai / potong (baju)",
        sentenceWithBlank = "件 (________)",
        targetHanzi = "件",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "件"
    ),
    Exercise(
        id = "u8_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru",
        sentenceWithBlank = "新 (________)",
        targetHanzi = "新",
        targetPinyin = "xīn",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "新"
    ),
    Exercise(
        id = "u8_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 两 件 衣服",
        targetPinyin = "Wǒ mǎi liǎng jiàn yīfu",
        targetTranslation = "Saya beli dua potong baju.",
        options = listOf(
            "Saya beli dua potong baju.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya beli dua potong baju.",
        audioToSpeak = "我买两件衣服。"
    ),
    Exercise(
        id = "u8_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 我 新 手机",
        targetPinyin = "Zhè shì wǒ xīn shǒujī",
        targetTranslation = "Ini ponsel baru saya.",
        options = listOf(
            "Ini ponsel baru saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini ponsel baru saya.",
        audioToSpeak = "这是我新手机。"
    ),
    Exercise(
        id = "u8_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 买 两 件 衣服",
        targetPinyin = "Wǒ mǎi liǎng jiàn yīfu",
        targetTranslation = "Saya beli dua potong baju.",
        sentenceWithBlank = "Arti dari 「件」 adalah ________.",
        options = listOf("helai", "membeli", "barang", "menjual"),
        correctAnswer = "helai",
        audioToSpeak = "我买两件衣服。"
    ),
    Exercise(
        id = "u8_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya beli dua potong baju.",
        targetHanzi = "我 买 两 件 衣服",
        targetPinyin = "Wǒ mǎi liǎng jiàn yīfu",
        wordChips = listOf("件:jiàn", "买:mǎi", "我:Wǒ", "衣服:yīfu", "两:liǎng"),
        correctAnswer = "我,买,两,件,衣服",
        illustrationRes = 0,
        audioToSpeak = "我买两件衣服。"
    ),
    Exercise(
        id = "u8_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ini ponsel baru saya.",
        targetHanzi = "这 是 我 新 手机",
        targetPinyin = "Zhè shì wǒ xīn shǒujī",
        wordChips = listOf("我:wǒ", "是:shì", "手机:shǒujī", "新:xīn", "这:Zhè"),
        correctAnswer = "这,是,我,新,手机",
        audioToSpeak = "这是我新手机。"
    )
)

val bab8Stage6Part2Exercises = listOf(
    Exercise(
        id = "u8_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "件",
        targetPinyin = "jiàn",
        targetTranslation = "helai / potong (baju)",
        correctAnswer = "helai / potong (baju)",
        audioToSpeak = "件",
        pictureOptions = listOf(
            PictureOption("u8_s6_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u8_s6_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u8_s6_p2_p1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u8_s6_p2_p1_1", "helai / potong (baju)", "", R.drawable.art_cloth_coat, true)
        )
    ),
    Exercise(
        id = "u8_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新",
        targetPinyin = "xīn",
        targetTranslation = "baru",
        correctAnswer = "baru",
        audioToSpeak = "新",
        pictureOptions = listOf(
            PictureOption("u8_s6_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u8_s6_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u8_s6_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s6_p2_p2_1", "baru", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u8_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s6_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u8_s6_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u8_s6_p2_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u8_s6_p2_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s6_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u8_s6_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u8_s6_p2_q3_pc2_opt4", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s6_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u8_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s6_p2_q3_1", "件", "jiàn", "helai / potong (baju)"),
            MatchPairItem("u8_s6_p2_q3_2", "新", "xīn", "baru"),
            MatchPairItem("u8_s6_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s6_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "helai / potong (baju)",
        sentenceWithBlank = "件 (________)",
        targetHanzi = "件",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "件"
    ),
    Exercise(
        id = "u8_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru",
        sentenceWithBlank = "新 (________)",
        targetHanzi = "新",
        targetPinyin = "xīn",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "新"
    ),
    Exercise(
        id = "u8_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我想 给 妈妈 买一 件新 外套",
        targetPinyin = "Wǒxiǎng gěi māma mǎiyí jiànxīn wàitào",
        targetTranslation = "Saya ingin membelikan ibu satu potong jaket baru.",
        options = listOf(
            "Saya ingin membelikan ibu satu potong jaket baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ingin membelikan ibu satu potong jaket baru.",
        audioToSpeak = "我想给妈妈买一件新外套。"
    ),
    Exercise(
        id = "u8_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件新 衬衫 穿 起来 很 舒服",
        targetPinyin = "Zhèjiànxīn chènshān chuān qǐlái hěn shūfu",
        targetTranslation = "Kemeja baru ini sangat nyaman dipakai.",
        options = listOf(
            "Kemeja baru ini sangat nyaman dipakai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemeja baru ini sangat nyaman dipakai.",
        audioToSpeak = "这件新衬衫穿起来很舒服。"
    ),
    Exercise(
        id = "u8_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我想 给 妈妈 买一 件新 外套",
        targetPinyin = "Wǒxiǎng gěi māma mǎiyí jiànxīn wàitào",
        targetTranslation = "Saya ingin membelikan ibu satu potong jaket baru.",
        sentenceWithBlank = "Arti dari 「件」 adalah ________.",
        options = listOf("barang", "menjual", "membeli", "helai"),
        correctAnswer = "helai",
        audioToSpeak = "我想给妈妈买一件新外套。"
    ),
    Exercise(
        id = "u8_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin membelikan ibu satu potong jaket baru.",
        targetHanzi = "我想 给 妈妈 买一 件新 外套",
        targetPinyin = "Wǒxiǎng gěi māma mǎiyí jiànxīn wàitào",
        wordChips = listOf("我想:Wǒxiǎng", "外套:wàitào", "妈妈:māma", "给:gěi", "买一:mǎiyí", "件新:jiànxīn"),
        correctAnswer = "我想,给,妈妈,买一,件新,外套",
        illustrationRes = 0,
        audioToSpeak = "我想给妈妈买一件新外套。"
    ),
    Exercise(
        id = "u8_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kemeja baru ini sangat nyaman dipakai.",
        targetHanzi = "这件新 衬衫 穿 起来 很 舒服",
        targetPinyin = "Zhèjiànxīn chènshān chuān qǐlái hěn shūfu",
        wordChips = listOf("穿:chuān", "很:hěn", "衬衫:chènshān", "这件新:Zhèjiànxīn", "舒服:shūfu", "起来:qǐlái"),
        correctAnswer = "这件新,衬衫,穿,起来,很,舒服",
        audioToSpeak = "这件新衬衫穿起来很舒服。"
    )
)
