package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 8 - Stage 4: Total, Mahal & Murah
 * Kosakata: 一共 (yígòng), 贵 (guì), 便宜 (piányi)
 */

val bab8Stage4Part1Exercises = listOf(
    Exercise(
        id = "u8_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "一共多少钱呀",
        targetPinyin = "Yígòng duōshao qián ya",
        targetTranslation = "Semuanya total berapa ya?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("多少:duōshao", "呀:ya", "一共:Yígòng", "钱:qián"),
        correctAnswer = "一共,多少,钱,呀",
        audioToSpeak = "一共多少钱呀。"
    ),
    Exercise(
        id = "u8_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件衣服不贵",
        targetPinyin = "Zhè jiàn yīfu bú guì",
        targetTranslation = "Baju ini tidak mahal.",
        dialogueSpeakerText = "你想买什么东西？",
        dialogueSpeakerPinyin = "Nǐ xiǎng mǎi shénme dōngxi?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("衣服:yīfu", "不:bú", "件:jiàn", "这:Zhè", "贵:guì"),
        correctAnswer = "这,件,衣服,不,贵",
        audioToSpeak = "这件衣服不贵。"
    ),
    Exercise(
        id = "u8_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "一共多少钱呀",
        targetPinyin = "Yígòng duōshao qián ya",
        targetTranslation = "Semuanya total berapa ya?",
        sentenceWithBlank = "____ 多少 钱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("一共:Yígòng", "呀:ya", "多少:duōshao", "钱:qián"),
        correctAnswer = "一共,呀",
        audioToSpeak = "一共多少钱呀。"
    ),
    Exercise(
        id = "u8_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件衣服不贵",
        targetPinyin = "Zhè jiàn yīfu bú guì",
        targetTranslation = "Baju ini tidak mahal.",
        sentenceWithBlank = "____ 件 衣服 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "贵:guì", "衣服:yīfu", "不:bú"),
        correctAnswer = "这,贵",
        audioToSpeak = "这件衣服不贵。"
    ),
    Exercise(
        id = "u8_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一共",
        targetPinyin = "yígòng",
        targetTranslation = "total / semuanya",
        correctAnswer = "total / semuanya",
        audioToSpeak = "一共",
        pictureOptions = listOf(
            PictureOption("u8_s4_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u8_s4_p1_p1_1", "total / semuanya", "", R.drawable.art_num_digits, true),
            PictureOption("u8_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u8_s4_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u8_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵",
        targetPinyin = "guì",
        targetTranslation = "mahal",
        correctAnswer = "mahal",
        audioToSpeak = "贵",
        pictureOptions = listOf(
            PictureOption("u8_s4_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s4_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u8_s4_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u8_s4_p1_p2_1", "mahal", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u8_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s4_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u8_s4_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u8_s4_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u8_s4_p1_q3_pc1_opt1", "membeli", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s4_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u8_s4_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s4_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s4_p1_q3_pc2_opt4", "menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s4_p1_q3_1", "一共", "yígòng", "total / semuanya"),
            MatchPairItem("u8_s4_p1_q3_2", "贵", "guì", "mahal"),
            MatchPairItem("u8_s4_p1_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s4_p1_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "total / semuanya",
        sentenceWithBlank = "一共 (________)",
        targetHanzi = "一共",
        targetPinyin = "yígòng",
        correctAnswer = "yigong",
        keyboardKeys = listOf("y", "i", "g", "o", "n", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "一共"
    ),
    Exercise(
        id = "u8_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahal",
        sentenceWithBlank = "贵 (________)",
        targetHanzi = "贵",
        targetPinyin = "guì",
        correctAnswer = "gui",
        keyboardKeys = listOf("g", "u", "i", "a", "e", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "贵"
    ),
    Exercise(
        id = "u8_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一共 多少 钱 呀",
        targetPinyin = "Yígòng duōshao qián ya",
        targetTranslation = "Semuanya total berapa ya?",
        options = listOf(
            "Semuanya total berapa ya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semuanya total berapa ya?",
        audioToSpeak = "一共多少钱呀。"
    ),
    Exercise(
        id = "u8_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 衣服 不 贵",
        targetPinyin = "Zhè jiàn yīfu bú guì",
        targetTranslation = "Baju ini tidak mahal.",
        options = listOf(
            "Baju ini tidak mahal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baju ini tidak mahal.",
        audioToSpeak = "这件衣服不贵。"
    ),
    Exercise(
        id = "u8_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "一共 多少 钱 呀",
        targetPinyin = "Yígòng duōshao qián ya",
        targetTranslation = "Semuanya total berapa ya?",
        sentenceWithBlank = "Semuanya ________ berapa ya?",
        options = listOf("menjual", "total", "membeli", "barang"),
        correctAnswer = "total",
        audioToSpeak = "一共多少钱呀。"
    ),
    Exercise(
        id = "u8_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semuanya total berapa ya?",
        targetHanzi = "一共 多少 钱 呀",
        targetPinyin = "Yígòng duōshao qián ya",
        wordChips = listOf("多少:duōshao", "呀:ya", "一共:Yígòng", "钱:qián"),
        correctAnswer = "一共,多少,钱,呀",
        illustrationRes = 0,
        audioToSpeak = "一共多少钱呀。"
    ),
    Exercise(
        id = "u8_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Baju ini tidak mahal.",
        targetHanzi = "这 件 衣服 不 贵",
        targetPinyin = "Zhè jiàn yīfu bú guì",
        wordChips = listOf("衣服:yīfu", "不:bú", "件:jiàn", "这:Zhè", "贵:guì"),
        correctAnswer = "这,件,衣服,不,贵",
        audioToSpeak = "这件衣服不贵。"
    )
)

val bab8Stage4Part2Exercises = listOf(
    Exercise(
        id = "u8_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贵",
        targetPinyin = "guì",
        targetTranslation = "mahal",
        correctAnswer = "mahal",
        audioToSpeak = "贵",
        pictureOptions = listOf(
            PictureOption("u8_s4_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u8_s4_p2_p1_1", "mahal", "", R.drawable.art_yuan_currency, true),
            PictureOption("u8_s4_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u8_s4_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u8_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便宜",
        targetPinyin = "piányi",
        targetTranslation = "murah",
        correctAnswer = "murah",
        audioToSpeak = "便宜",
        pictureOptions = listOf(
            PictureOption("u8_s4_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u8_s4_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s4_p2_p2_1", "murah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u8_s4_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u8_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "买",
        targetPinyin = "mǎi",
        targetTranslation = "membeli",
        correctAnswer = "membeli",
        audioToSpeak = "买",
        pictureOptions = listOf(
            PictureOption("u8_s4_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u8_s4_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u8_s4_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u8_s4_p2_q3_pc1_opt4", "membeli", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u8_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卖",
        targetPinyin = "mài",
        targetTranslation = "menjual",
        correctAnswer = "menjual",
        audioToSpeak = "卖",
        pictureOptions = listOf(
            PictureOption("u8_s4_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u8_s4_p2_q3_pc2_opt4", "menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u8_s4_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u8_s4_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u8_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u8_s4_p2_q3_1", "贵", "guì", "mahal"),
            MatchPairItem("u8_s4_p2_q3_2", "便宜", "piányi", "murah"),
            MatchPairItem("u8_s4_p2_q3_3", "买", "mǎi", "membeli"),
            MatchPairItem("u8_s4_p2_q3_4", "卖", "mài", "menjual")
        )
    ),
    Exercise(
        id = "u8_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahal",
        sentenceWithBlank = "贵 (________)",
        targetHanzi = "贵",
        targetPinyin = "guì",
        correctAnswer = "gui",
        keyboardKeys = listOf("g", "u", "i", "a", "e", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "贵"
    ),
    Exercise(
        id = "u8_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murah",
        sentenceWithBlank = "便宜 (________)",
        targetHanzi = "便宜",
        targetPinyin = "piányi",
        correctAnswer = "pianyi",
        keyboardKeys = listOf("p", "i", "a", "n", "y", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "便宜"
    ),
    Exercise(
        id = "u8_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 水果 一共 三十八 块 钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng sānshíbā kuài qián",
        targetTranslation = "Buah-buahan ini total tiga puluh delapan yuan.",
        options = listOf(
            "Buah-buahan ini total tiga puluh delapan yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buah-buahan ini total tiga puluh delapan yuan.",
        audioToSpeak = "这些水果一共三十八块钱。"
    ),
    Exercise(
        id = "u8_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网上 买书 比 书店 便宜 一点",
        targetPinyin = "Wǎngshàng mǎishū bǐ shūdiàn piányi yìdiǎn",
        targetTranslation = "Beli buku online sedikit lebih murah daripada di toko buku.",
        options = listOf(
            "Beli buku online sedikit lebih murah daripada di toko buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beli buku online sedikit lebih murah daripada di toko buku.",
        audioToSpeak = "网上买书比书店便宜一点。"
    ),
    Exercise(
        id = "u8_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这些 水果 一共 三十八 块 钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng sānshíbā kuài qián",
        targetTranslation = "Buah-buahan ini total tiga puluh delapan yuan.",
        sentenceWithBlank = "Arti dari 「贵」 adalah ________.",
        options = listOf("menjual", "mahal", "membeli", "barang"),
        correctAnswer = "mahal",
        audioToSpeak = "这些水果一共三十八块钱。"
    ),
    Exercise(
        id = "u8_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah-buahan ini total tiga puluh delapan yuan.",
        targetHanzi = "这些 水果 一共 三十八 块 钱",
        targetPinyin = "Zhèxiē shuǐguǒ yígòng sānshíbā kuài qián",
        wordChips = listOf("这些:Zhèxiē", "三十八:sānshíbā", "钱:qián", "块:kuài", "水果:shuǐguǒ", "一共:yígòng"),
        correctAnswer = "这些,水果,一共,三十八,块,钱",
        illustrationRes = 0,
        audioToSpeak = "这些水果一共三十八块钱。"
    ),
    Exercise(
        id = "u8_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beli buku online sedikit lebih murah daripada di toko buku.",
        targetHanzi = "网上 买书 比 书店 便宜 一点",
        targetPinyin = "Wǎngshàng mǎishū bǐ shūdiàn piányi yìdiǎn",
        wordChips = listOf("便宜:piányi", "买书:mǎishū", "网上:Wǎngshàng", "比:bǐ", "书店:shūdiàn", "一点:yìdiǎn"),
        correctAnswer = "网上,买书,比,书店,便宜,一点",
        audioToSpeak = "网上买书比书店便宜一点。"
    )
)
