package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 3: Cocok, Mencoba & Sepatu
 * Kosakata: 合适 (héshì), 试 (shì), 鞋 (xié)
 */

val bab33Stage3Part1Exercises = listOf(
    Exercise(
        id = "u33_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问可以试一下吗",
        targetPinyin = "Qǐngwèn kěyǐ shì yíxià ma",
        targetTranslation = "Permisi, boleh saya coba sebentar?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下:yíxià", "试:shì", "吗:ma", "可以:kěyǐ", "请问:Qǐngwèn"),
        correctAnswer = "请问,可以,试,一下,吗",
        audioToSpeak = "请问可以试一下吗。"
    ),
    Exercise(
        id = "u33_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这双运动鞋很轻",
        targetPinyin = "Zhèshuāng yùndòng xié hěn qīng",
        targetTranslation = "Sepatu olahraga ini sangat ringan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "运动:yùndòng", "轻:qīng", "鞋:xié", "这双:Zhèshuāng"),
        correctAnswer = "这双,运动,鞋,很,轻",
        audioToSpeak = "这双运动鞋很轻。"
    ),
    Exercise(
        id = "u33_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问可以试一下吗",
        targetPinyin = "Qǐngwèn kěyǐ shì yíxià ma",
        targetTranslation = "Permisi, boleh saya coba sebentar?",
        sentenceWithBlank = "____ 可以 试 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "吗:ma", "一下:yíxià", "试:shì"),
        correctAnswer = "请问,吗",
        audioToSpeak = "请问可以试一下吗。"
    ),
    Exercise(
        id = "u33_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这双运动鞋很轻",
        targetPinyin = "Zhèshuāng yùndòng xié hěn qīng",
        targetTranslation = "Sepatu olahraga ini sangat ringan.",
        sentenceWithBlank = "____ 运动 鞋 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这双:Zhèshuāng", "轻:qīng", "很:hěn", "运动:yùndòng"),
        correctAnswer = "这双,轻",
        audioToSpeak = "这双运动鞋很轻。"
    ),
    Exercise(
        id = "u33_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合适",
        targetPinyin = "héshì",
        targetTranslation = "cocok / pas",
        correctAnswer = "cocok / pas",
        audioToSpeak = "合适",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s3_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u33_s3_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u33_s3_p1_p1_1", "cocok / pas", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u33_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试",
        targetPinyin = "shì",
        targetTranslation = "mencoba",
        correctAnswer = "mencoba",
        audioToSpeak = "试",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u33_s3_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u33_s3_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u33_s3_p1_p2_1", "mencoba", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u33_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s3_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u33_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u33_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s3_p1_q3_pc2_opt4", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s3_p1_q3_pc2_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u33_s3_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u33_s3_p1_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u33_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p1_q3_1", "合适", "héshì", "cocok / pas"),
            MatchPairItem("u33_s3_p1_q3_2", "试", "shì", "mencoba"),
            MatchPairItem("u33_s3_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s3_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cocok / pas",
        sentenceWithBlank = "合适 (________)",
        targetHanzi = "合适",
        targetPinyin = "héshì",
        correctAnswer = "heshi",
        keyboardKeys = listOf("h", "e", "s", "i", "a", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "合适"
    ),
    Exercise(
        id = "u33_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba",
        sentenceWithBlank = "试 (________)",
        targetHanzi = "试",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "试"
    ),
    Exercise(
        id = "u33_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 可以 试 一下 吗",
        targetPinyin = "Qǐngwèn kěyǐ shì yíxià ma",
        targetTranslation = "Permisi, boleh saya coba sebentar?",
        options = listOf(
            "Permisi, boleh saya coba sebentar?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, boleh saya coba sebentar?",
        audioToSpeak = "请问可以试一下吗。"
    ),
    Exercise(
        id = "u33_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这双 运动 鞋 很 轻",
        targetPinyin = "Zhèshuāng yùndòng xié hěn qīng",
        targetTranslation = "Sepatu olahraga ini sangat ringan.",
        options = listOf(
            "Sepatu olahraga ini sangat ringan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepatu olahraga ini sangat ringan.",
        audioToSpeak = "这双运动鞋很轻。"
    ),
    Exercise(
        id = "u33_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 可以 试 一下 吗",
        targetPinyin = "Qǐngwèn kěyǐ shì yíxià ma",
        targetTranslation = "Permisi, boleh saya coba sebentar?",
        sentenceWithBlank = "Arti dari 「合适」 adalah ________.",
        options = listOf("baju atasan", "kemeja", "cocok", "mantel panjang"),
        correctAnswer = "cocok",
        audioToSpeak = "请问可以试一下吗。"
    ),
    Exercise(
        id = "u33_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, boleh saya coba sebentar?",
        targetHanzi = "请问 可以 试 一下 吗",
        targetPinyin = "Qǐngwèn kěyǐ shì yíxià ma",
        wordChips = listOf("一下:yíxià", "试:shì", "吗:ma", "可以:kěyǐ", "请问:Qǐngwèn"),
        correctAnswer = "请问,可以,试,一下,吗",
        illustrationRes = 0,
        audioToSpeak = "请问可以试一下吗。"
    ),
    Exercise(
        id = "u33_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepatu olahraga ini sangat ringan.",
        targetHanzi = "这双 运动 鞋 很 轻",
        targetPinyin = "Zhèshuāng yùndòng xié hěn qīng",
        wordChips = listOf("很:hěn", "运动:yùndòng", "轻:qīng", "鞋:xié", "这双:Zhèshuāng"),
        correctAnswer = "这双,运动,鞋,很,轻",
        audioToSpeak = "这双运动鞋很轻。"
    )
)

val bab33Stage3Part2Exercises = listOf(
    Exercise(
        id = "u33_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试",
        targetPinyin = "shì",
        targetTranslation = "mencoba",
        correctAnswer = "mencoba",
        audioToSpeak = "试",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u33_s3_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u33_s3_p2_p1_1", "mencoba", "", R.drawable.art_tour_travel, true),
            PictureOption("u33_s3_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u33_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鞋",
        targetPinyin = "xié",
        targetTranslation = "sepatu",
        correctAnswer = "sepatu",
        audioToSpeak = "鞋",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s3_p2_p2_1", "sepatu", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u33_s3_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u33_s3_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u33_s3_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u33_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u33_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s3_p2_q3_pc2_opt3", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s3_p2_q3_pc2_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u33_s3_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u33_s3_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u33_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s3_p2_q3_1", "试", "shì", "mencoba"),
            MatchPairItem("u33_s3_p2_q3_2", "鞋", "xié", "sepatu"),
            MatchPairItem("u33_s3_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s3_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencoba",
        sentenceWithBlank = "试 (________)",
        targetHanzi = "试",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "试"
    ),
    Exercise(
        id = "u33_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepatu",
        sentenceWithBlank = "鞋 (________)",
        targetHanzi = "鞋",
        targetPinyin = "xié",
        correctAnswer = "xie",
        keyboardKeys = listOf("x", "i", "e", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "鞋"
    ),
    Exercise(
        id = "u33_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件衣服 大小 刚刚 合适 我就 买它了",
        targetPinyin = "Zhèjiànyīfu dàxiǎo gānggāng héshì wǒjiù mǎitāle",
        targetTranslation = "Ukuran baju ini pas sekali, saya langsung beli ini.",
        options = listOf(
            "Ukuran baju ini pas sekali, saya langsung beli ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ukuran baju ini pas sekali, saya langsung beli ini.",
        audioToSpeak = "这件衣服大小刚刚合适我就买它了。"
    ),
    Exercise(
        id = "u33_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买鞋 一定要 亲自 试穿 走两 步才行",
        targetPinyin = "Mǎixié yídìngyào qīnzì shìchuān zǒuliǎng bùcáixíng",
        targetTranslation = "Beli sepatu wajib dicoba pakai dan jalan beberapa langkah dulu.",
        options = listOf(
            "Beli sepatu wajib dicoba pakai dan jalan beberapa langkah dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beli sepatu wajib dicoba pakai dan jalan beberapa langkah dulu.",
        audioToSpeak = "买鞋一定要亲自试穿走两步才行。"
    ),
    Exercise(
        id = "u33_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件衣服 大小 刚刚 合适 我就 买它了",
        targetPinyin = "Zhèjiànyīfu dàxiǎo gānggāng héshì wǒjiù mǎitāle",
        targetTranslation = "Ukuran baju ini pas sekali, saya langsung beli ini.",
        sentenceWithBlank = "Arti dari 「试」 adalah ________.",
        options = listOf("mencoba", "baju atasan", "mantel panjang", "kemeja"),
        correctAnswer = "mencoba",
        audioToSpeak = "这件衣服大小刚刚合适我就买它了。"
    ),
    Exercise(
        id = "u33_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ukuran baju ini pas sekali, saya langsung beli ini.",
        targetHanzi = "这件衣服 大小 刚刚 合适 我就 买它了",
        targetPinyin = "Zhèjiànyīfu dàxiǎo gānggāng héshì wǒjiù mǎitāle",
        wordChips = listOf("大小:dàxiǎo", "买它了:mǎitāle", "我就:wǒjiù", "这件衣服:Zhèjiànyīfu", "刚刚:gānggāng", "合适:héshì"),
        correctAnswer = "这件衣服,大小,刚刚,合适,我就,买它了",
        illustrationRes = 0,
        audioToSpeak = "这件衣服大小刚刚合适我就买它了。"
    ),
    Exercise(
        id = "u33_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beli sepatu wajib dicoba pakai dan jalan beberapa langkah dulu.",
        targetHanzi = "买鞋 一定要 亲自 试穿 走两 步才行",
        targetPinyin = "Mǎixié yídìngyào qīnzì shìchuān zǒuliǎng bùcáixíng",
        wordChips = listOf("步才行:bùcáixíng", "一定要:yídìngyào", "亲自:qīnzì", "试穿:shìchuān", "走两:zǒuliǎng", "买鞋:Mǎixié"),
        correctAnswer = "买鞋,一定要,亲自,试穿,走两,步才行",
        audioToSpeak = "买鞋一定要亲自试穿走两步才行。"
    )
)
