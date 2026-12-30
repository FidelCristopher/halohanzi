package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 3: Perpustakaan, Minat & Tertarik
 * Kosakata: 图书馆 (túshūguǎn), 兴趣 (xìngqù), 感兴趣 (gǎnxìngqù)
 */

val bab47Stage3Part1Exercises = listOf(
    Exercise(
        id = "u47_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我爱去图书馆看书",
        targetPinyin = "Zhōumò wǒài qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya suka ke perpustakaan membaca buku.",
        dialogueSpeakerText = "我对中国书法很感兴趣",
        dialogueSpeakerPinyin = "Wǒduì Zhōngguó shūfǎ hěn gǎnxìngqù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("图书馆:túshūguǎn", "看书:kànshū", "周末:Zhōumò", "我爱:wǒài", "去:qù"),
        correctAnswer = "周末,我爱,去,图书馆,看书",
        audioToSpeak = "周末我爱去图书馆看书。"
    ),
    Exercise(
        id = "u47_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我对中国书法很感兴趣",
        targetPinyin = "Wǒduì Zhōngguó shūfǎ hěn gǎnxìngqù",
        targetTranslation = "Saya sangat tertarik dengan kaligrafi Tiongkok.",
        dialogueSpeakerText = "周末我爱去图书馆看书",
        dialogueSpeakerPinyin = "Zhōumò wǒài qù túshūguǎn kànshū",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "感兴趣:gǎnxìngqù", "书法:shūfǎ", "中国:Zhōngguó", "我对:Wǒduì"),
        correctAnswer = "我对,中国,书法,很,感兴趣",
        audioToSpeak = "我对中国书法很感兴趣。"
    ),
    Exercise(
        id = "u47_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我爱去图书馆看书",
        targetPinyin = "Zhōumò wǒài qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya suka ke perpustakaan membaca buku.",
        sentenceWithBlank = "____ 我爱 去 图书馆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "看书:kànshū", "图书馆:túshūguǎn", "我爱:wǒài"),
        correctAnswer = "周末,看书",
        audioToSpeak = "周末我爱去图书馆看书。"
    ),
    Exercise(
        id = "u47_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我对中国书法很感兴趣",
        targetPinyin = "Wǒduì Zhōngguó shūfǎ hěn gǎnxìngqù",
        targetTranslation = "Saya sangat tertarik dengan kaligrafi Tiongkok.",
        sentenceWithBlank = "____ 中国 书法 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我对:Wǒduì", "感兴趣:gǎnxìngqù", "很:hěn", "书法:shūfǎ"),
        correctAnswer = "我对,感兴趣",
        audioToSpeak = "我对中国书法很感兴趣。"
    ),
    Exercise(
        id = "u47_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图书馆",
        targetPinyin = "túshūguǎn",
        targetTranslation = "perpustakaan",
        correctAnswer = "perpustakaan",
        audioToSpeak = "图书馆",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_p1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u47_s3_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u47_s3_p1_p1_4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u47_s3_p1_p1_1", "perpustakaan", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u47_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        targetTranslation = "minat / hobi",
        correctAnswer = "minat / hobi",
        audioToSpeak = "兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_p2_1", "minat / hobi", "", R.drawable.art_food_noodles, true),
            PictureOption("u47_s3_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s3_p1_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s3_p1_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u47_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u47_s3_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u47_s3_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u47_s3_p1_q3_pc1_opt3", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u47_s3_p1_q3_pc2_opt2", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s3_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s3_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u47_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p1_q3_1", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u47_s3_p1_q3_2", "兴趣", "xìngqù", "minat / hobi"),
            MatchPairItem("u47_s3_p1_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s3_p1_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perpustakaan",
        sentenceWithBlank = "图书馆 (________)",
        targetHanzi = "图书馆",
        targetPinyin = "túshūguǎn",
        correctAnswer = "tushuguan",
        keyboardKeys = listOf("t", "u", "s", "h", "g", "a", "n", "e", "i", "o", "b", "d"),
        audioToSpeak = "图书馆"
    ),
    Exercise(
        id = "u47_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minat / hobi",
        sentenceWithBlank = "兴趣 (________)",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        correctAnswer = "xingqu",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "兴趣"
    ),
    Exercise(
        id = "u47_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我爱 去 图书馆 看书",
        targetPinyin = "Zhōumò wǒài qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya suka ke perpustakaan membaca buku.",
        options = listOf(
            "Akhir pekan saya suka ke perpustakaan membaca buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya suka ke perpustakaan membaca buku.",
        audioToSpeak = "周末我爱去图书馆看书。"
    ),
    Exercise(
        id = "u47_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我对 中国 书法 很 感兴趣",
        targetPinyin = "Wǒduì Zhōngguó shūfǎ hěn gǎnxìngqù",
        targetTranslation = "Saya sangat tertarik dengan kaligrafi Tiongkok.",
        options = listOf(
            "Saya sangat tertarik dengan kaligrafi Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat tertarik dengan kaligrafi Tiongkok.",
        audioToSpeak = "我对中国书法很感兴趣。"
    ),
    Exercise(
        id = "u47_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我爱 去 图书馆 看书",
        targetPinyin = "Zhōumò wǒài qù túshūguǎn kànshū",
        targetTranslation = "Akhir pekan saya suka ke perpustakaan membaca buku.",
        sentenceWithBlank = "Akhir pekan saya suka ke ________ membaca buku.",
        options = listOf("pesta gala malam", "musik", "perpustakaan", "acara pertunjukan"),
        correctAnswer = "perpustakaan",
        audioToSpeak = "周末我爱去图书馆看书。"
    ),
    Exercise(
        id = "u47_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya suka ke perpustakaan membaca buku.",
        targetHanzi = "周末 我爱 去 图书馆 看书",
        targetPinyin = "Zhōumò wǒài qù túshūguǎn kànshū",
        wordChips = listOf("图书馆:túshūguǎn", "看书:kànshū", "周末:Zhōumò", "我爱:wǒài", "去:qù"),
        correctAnswer = "周末,我爱,去,图书馆,看书",
        illustrationRes = 0,
        audioToSpeak = "周末我爱去图书馆看书。"
    ),
    Exercise(
        id = "u47_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sangat tertarik dengan kaligrafi Tiongkok.",
        targetHanzi = "我对 中国 书法 很 感兴趣",
        targetPinyin = "Wǒduì Zhōngguó shūfǎ hěn gǎnxìngqù",
        wordChips = listOf("很:hěn", "感兴趣:gǎnxìngqù", "书法:shūfǎ", "中国:Zhōngguó", "我对:Wǒduì"),
        correctAnswer = "我对,中国,书法,很,感兴趣",
        audioToSpeak = "我对中国书法很感兴趣。"
    )
)

val bab47Stage3Part2Exercises = listOf(
    Exercise(
        id = "u47_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        targetTranslation = "minat / hobi",
        correctAnswer = "minat / hobi",
        audioToSpeak = "兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s3_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s3_p2_p1_4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u47_s3_p2_p1_1", "minat / hobi", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u47_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感兴趣",
        targetPinyin = "gǎnxìngqù",
        targetTranslation = "tertarik / berminat",
        correctAnswer = "tertarik / berminat",
        audioToSpeak = "感兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u47_s3_p2_p2_1", "tertarik / berminat", "", R.drawable.art_emotion_like, true),
            PictureOption("u47_s3_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u47_s3_p2_p2_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u47_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u47_s3_p2_q3_pc1_opt3", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s3_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s3_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u47_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u47_s3_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u47_s3_p2_q3_pc2_opt3", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s3_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u47_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p2_q3_1", "兴趣", "xìngqù", "minat / hobi"),
            MatchPairItem("u47_s3_p2_q3_2", "感兴趣", "gǎnxìngqù", "tertarik / berminat"),
            MatchPairItem("u47_s3_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s3_p2_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minat / hobi",
        sentenceWithBlank = "兴趣 (________)",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        correctAnswer = "xingqu",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "兴趣"
    ),
    Exercise(
        id = "u47_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertarik / berminat",
        sentenceWithBlank = "感兴趣 (________)",
        targetHanzi = "感兴趣",
        targetPinyin = "gǎnxìngqù",
        correctAnswer = "ganxingqu",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "q", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "感兴趣"
    ),
    Exercise(
        id = "u47_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "市图书馆 周末经常 举办免费 讲座我对 摄影课特别 感兴趣",
        targetPinyin = "Shìtúshūguǎn zhōumòjīngcháng jǔbànmiǎnfèi jiǎngzuòwǒduì shèyǐngkètèbié gǎnxìngqù",
        targetTranslation = "Perpustakaan kota sering adakan seminar gratis, saya sangat tertarik kelas fotografi.",
        options = listOf(
            "Perpustakaan kota sering adakan seminar gratis, saya sangat tertarik kelas fotografi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perpustakaan kota sering adakan seminar gratis, saya sangat tertarik kelas fotografi.",
        audioToSpeak = "市图书馆周末经常举办免费讲座我对摄影课特别感兴趣。"
    ),
    Exercise(
        id = "u47_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "培养一两项 自己真正 喜欢的 兴趣爱好 能让生活更 有趣",
        targetPinyin = "Péiyǎngyīliǎngxiàng zìjǐzhēnzhèng xǐhuande xìngqùàihào néngràngshēnghuógèng yǒuqù",
        targetTranslation = "Mengembangkan satu dua hobi yang disukai membuat hidup jauh lebih berwarna.",
        options = listOf(
            "Mengembangkan satu dua hobi yang disukai membuat hidup jauh lebih berwarna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengembangkan satu dua hobi yang disukai membuat hidup jauh lebih berwarna.",
        audioToSpeak = "培养一两项自己真正喜欢的兴趣爱好能让生活更有趣。"
    ),
    Exercise(
        id = "u47_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "市图书馆 周末经常 举办免费 讲座我对 摄影课特别 感兴趣",
        targetPinyin = "Shìtúshūguǎn zhōumòjīngcháng jǔbànmiǎnfèi jiǎngzuòwǒduì shèyǐngkètèbié gǎnxìngqù",
        targetTranslation = "Perpustakaan kota sering adakan seminar gratis, saya sangat tertarik kelas fotografi.",
        sentenceWithBlank = "Arti dari 「兴趣」 adalah ________.",
        options = listOf("acara pertunjukan", "musik", "pesta gala malam", "minat"),
        correctAnswer = "minat",
        audioToSpeak = "市图书馆周末经常举办免费讲座我对摄影课特别感兴趣。"
    ),
    Exercise(
        id = "u47_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perpustakaan kota sering adakan seminar gratis, saya sangat tertarik kelas fotografi.",
        targetHanzi = "市图书馆 周末经常 举办免费 讲座我对 摄影课特别 感兴趣",
        targetPinyin = "Shìtúshūguǎn zhōumòjīngcháng jǔbànmiǎnfèi jiǎngzuòwǒduì shèyǐngkètèbié gǎnxìngqù",
        wordChips = listOf("讲座我对:jiǎngzuòwǒduì", "市图书馆:Shìtúshūguǎn", "摄影课特别:shèyǐngkètèbié", "感兴趣:gǎnxìngqù", "周末经常:zhōumòjīngcháng", "举办免费:jǔbànmiǎnfèi"),
        correctAnswer = "市图书馆,周末经常,举办免费,讲座我对,摄影课特别,感兴趣",
        illustrationRes = 0,
        audioToSpeak = "市图书馆周末经常举办免费讲座我对摄影课特别感兴趣。"
    ),
    Exercise(
        id = "u47_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mengembangkan satu dua hobi yang disukai membuat hidup jauh lebih berwarna.",
        targetHanzi = "培养一两项 自己真正 喜欢的 兴趣爱好 能让生活更 有趣",
        targetPinyin = "Péiyǎngyīliǎngxiàng zìjǐzhēnzhèng xǐhuande xìngqùàihào néngràngshēnghuógèng yǒuqù",
        wordChips = listOf("能让生活更:néngràngshēnghuógèng", "培养一两项:Péiyǎngyīliǎngxiàng", "喜欢的:xǐhuande", "兴趣爱好:xìngqùàihào", "自己真正:zìjǐzhēnzhèng", "有趣:yǒuqù"),
        correctAnswer = "培养一两项,自己真正,喜欢的,兴趣爱好,能让生活更,有趣",
        audioToSpeak = "培养一两项自己真正喜欢的兴趣爱好能让生活更有趣。"
    )
)
