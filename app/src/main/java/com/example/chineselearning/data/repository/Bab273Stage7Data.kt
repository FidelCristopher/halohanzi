package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 7: Anak di Bawah Umur & Karbon Dioksida
 * Kosakata: 未成年人 (wèichéngniánrén), 二氧化碳 (èryǎnghuàtàn)
 */

val bab273Stage7Part1Exercises = listOf(
    Exercise(
        id = "u273_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "社会各界都应该共同保护未成年人成长",
        targetPinyin = "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng",
        targetTranslation = "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
        dialogueSpeakerText = "绿色植物可以吸收空气中的二氧化碳",
        dialogueSpeakerPinyin = "Lǜsè zhíwù kěyǐ xīshōu kōngqì zhōngde èryǎnghuàtàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("应该:yīnggāi", "各界:gèjiè", "保护:bǎohù", "未成年人:wèichéngniánrén", "都:dōu", "共同:gòngtóng", "成长:chéngzhǎng", "社会:Shèhuì"),
        correctAnswer = "社会,各界,都,应该,共同,保护,未成年人,成长",
        audioToSpeak = "社会各界都应该共同保护未成年人成长。"
    ),
    Exercise(
        id = "u273_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "绿色植物可以吸收空气中的二氧化碳",
        targetPinyin = "Lǜsè zhíwù kěyǐ xīshōu kōngqì zhōngde èryǎnghuàtàn",
        targetTranslation = "Tanaman hijau dapat menyerap karbon dioksida di udara.",
        dialogueSpeakerText = "社会各界都应该共同保护未成年人成长",
        dialogueSpeakerPinyin = "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "植物:zhíwù", "二氧化碳:èryǎnghuàtàn", "中的:zhōngde", "空气:kōngqì", "吸收:xīshōu", "绿色:Lǜsè"),
        correctAnswer = "绿色,植物,可以,吸收,空气,中的,二氧化碳",
        audioToSpeak = "绿色植物可以吸收空气中的二氧化碳。"
    ),
    Exercise(
        id = "u273_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "社会各界都应该共同保护未成年人成长",
        targetPinyin = "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng",
        targetTranslation = "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
        sentenceWithBlank = "____ 各界 都 应该 共同 保护 未成年人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("社会:Shèhuì", "成长:chéngzhǎng", "应该:yīnggāi", "各界:gèjiè"),
        correctAnswer = "社会,成长",
        audioToSpeak = "社会各界都应该共同保护未成年人成长。"
    ),
    Exercise(
        id = "u273_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "绿色植物可以吸收空气中的二氧化碳",
        targetPinyin = "Lǜsè zhíwù kěyǐ xīshōu kōngqì zhōngde èryǎnghuàtàn",
        targetTranslation = "Tanaman hijau dapat menyerap karbon dioksida di udara.",
        sentenceWithBlank = "____ 植物 可以 吸收 空气 中的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("绿色:Lǜsè", "二氧化碳:èryǎnghuàtàn", "可以:kěyǐ", "植物:zhíwù"),
        correctAnswer = "绿色,二氧化碳",
        audioToSpeak = "绿色植物可以吸收空气中的二氧化碳。"
    ),
    Exercise(
        id = "u273_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未成年人",
        targetPinyin = "wèichéngniánrén",
        targetTranslation = "anak di bawah umur",
        correctAnswer = "anak di bawah umur",
        audioToSpeak = "未成年人",
        pictureOptions = listOf(
            PictureOption("u273_s7_p1_p1_1", "anak di bawah umur", "", R.drawable.art_child_boy, true),
            PictureOption("u273_s7_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u273_s7_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u273_s7_p1_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u273_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二氧化碳",
        targetPinyin = "èryǎnghuàtàn",
        targetTranslation = "karbon dioksida",
        correctAnswer = "karbon dioksida",
        audioToSpeak = "二氧化碳",
        pictureOptions = listOf(
            PictureOption("u273_s7_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u273_s7_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u273_s7_p1_p2_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u273_s7_p1_p2_1", "karbon dioksida", "", R.drawable.art_med_pharmacy, true)
        )
    ),
    Exercise(
        id = "u273_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s7_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u273_s7_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u273_s7_p1_q3_pc1_opt2", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s7_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u273_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s7_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u273_s7_p1_q3_pc2_opt3", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s7_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u273_s7_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u273_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s7_p1_q3_1", "未成年人", "wèichéngniánrén", "anak di bawah umur"),
            MatchPairItem("u273_s7_p1_q3_2", "二氧化碳", "èryǎnghuàtàn", "karbon dioksida"),
            MatchPairItem("u273_s7_p1_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s7_p1_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak di bawah umur",
        sentenceWithBlank = "未成年人 (________)",
        targetHanzi = "未成年人",
        targetPinyin = "wèichéngniánrén",
        correctAnswer = "weichengnianren",
        keyboardKeys = listOf("w", "e", "i", "c", "h", "n", "g", "a", "r", "o", "u", "b"),
        audioToSpeak = "未成年人"
    ),
    Exercise(
        id = "u273_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karbon dioksida",
        sentenceWithBlank = "二氧化碳 (________)",
        targetHanzi = "二氧化碳",
        targetPinyin = "èryǎnghuàtàn",
        correctAnswer = "eryanghuatan",
        keyboardKeys = listOf("e", "r", "y", "a", "n", "g", "h", "u", "t", "i", "o", "b"),
        audioToSpeak = "二氧化碳"
    ),
    Exercise(
        id = "u273_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "社会 各界 都 应该 共同 保护 未成年人 成长",
        targetPinyin = "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng",
        targetTranslation = "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
        options = listOf(
            "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
        audioToSpeak = "社会各界都应该共同保护未成年人成长。"
    ),
    Exercise(
        id = "u273_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 植物 可以 吸收 空气 中的 二氧化碳",
        targetPinyin = "Lǜsè zhíwù kěyǐ xīshōu kōngqì zhōngde èryǎnghuàtàn",
        targetTranslation = "Tanaman hijau dapat menyerap karbon dioksida di udara.",
        options = listOf(
            "Tanaman hijau dapat menyerap karbon dioksida di udara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tanaman hijau dapat menyerap karbon dioksida di udara.",
        audioToSpeak = "绿色植物可以吸收空气中的二氧化碳。"
    ),
    Exercise(
        id = "u273_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "社会 各界 都 应该 共同 保护 未成年人 成长",
        targetPinyin = "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng",
        targetTranslation = "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
        sentenceWithBlank = "Arti dari 「未成年人」 adalah ________.",
        options = listOf("idiom", "lancar jaya tanpa hambatan", "anak di bawah umur", "serba bisa"),
        correctAnswer = "anak di bawah umur",
        audioToSpeak = "社会各界都应该共同保护未成年人成长。"
    ),
    Exercise(
        id = "u273_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh lapisan masyarakat harus bersama melindungi tumbuh kembang anak.",
        targetHanzi = "社会 各界 都 应该 共同 保护 未成年人 成长",
        targetPinyin = "Shèhuì gèjiè dōu yīnggāi gòngtóng bǎohù wèichéngniánrén chéngzhǎng",
        wordChips = listOf("应该:yīnggāi", "各界:gèjiè", "保护:bǎohù", "未成年人:wèichéngniánrén", "都:dōu", "共同:gòngtóng", "成长:chéngzhǎng", "社会:Shèhuì"),
        correctAnswer = "社会,各界,都,应该,共同,保护,未成年人,成长",
        illustrationRes = 0,
        audioToSpeak = "社会各界都应该共同保护未成年人成长。"
    ),
    Exercise(
        id = "u273_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tanaman hijau dapat menyerap karbon dioksida di udara.",
        targetHanzi = "绿色 植物 可以 吸收 空气 中的 二氧化碳",
        targetPinyin = "Lǜsè zhíwù kěyǐ xīshōu kōngqì zhōngde èryǎnghuàtàn",
        wordChips = listOf("可以:kěyǐ", "植物:zhíwù", "二氧化碳:èryǎnghuàtàn", "中的:zhōngde", "空气:kōngqì", "吸收:xīshōu", "绿色:Lǜsè"),
        correctAnswer = "绿色,植物,可以,吸收,空气,中的,二氧化碳",
        audioToSpeak = "绿色植物可以吸收空气中的二氧化碳。"
    )
)

val bab273Stage7Part2Exercises = listOf(
    Exercise(
        id = "u273_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "未成年人",
        targetPinyin = "wèichéngniánrén",
        targetTranslation = "anak di bawah umur",
        correctAnswer = "anak di bawah umur",
        audioToSpeak = "未成年人",
        pictureOptions = listOf(
            PictureOption("u273_s7_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u273_s7_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u273_s7_p2_p1_1", "anak di bawah umur", "", R.drawable.art_child_boy, true),
            PictureOption("u273_s7_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u273_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二氧化碳",
        targetPinyin = "èryǎnghuàtàn",
        targetTranslation = "karbon dioksida",
        correctAnswer = "karbon dioksida",
        audioToSpeak = "二氧化碳",
        pictureOptions = listOf(
            PictureOption("u273_s7_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u273_s7_p2_p2_1", "karbon dioksida", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u273_s7_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u273_s7_p2_p2_3", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u273_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s7_p2_q3_pc1_opt1", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s7_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u273_s7_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u273_s7_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u273_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s7_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u273_s7_p2_q3_pc2_opt1", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s7_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u273_s7_p2_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u273_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s7_p2_q3_1", "未成年人", "wèichéngniánrén", "anak di bawah umur"),
            MatchPairItem("u273_s7_p2_q3_2", "二氧化碳", "èryǎnghuàtàn", "karbon dioksida"),
            MatchPairItem("u273_s7_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s7_p2_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak di bawah umur",
        sentenceWithBlank = "未成年人 (________)",
        targetHanzi = "未成年人",
        targetPinyin = "wèichéngniánrén",
        correctAnswer = "weichengnianren",
        keyboardKeys = listOf("w", "e", "i", "c", "h", "n", "g", "a", "r", "o", "u", "b"),
        audioToSpeak = "未成年人"
    ),
    Exercise(
        id = "u273_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "karbon dioksida",
        sentenceWithBlank = "二氧化碳 (________)",
        targetHanzi = "二氧化碳",
        targetPinyin = "èryǎnghuàtàn",
        correctAnswer = "eryanghuatan",
        keyboardKeys = listOf("e", "r", "y", "a", "n", "g", "h", "u", "t", "i", "o", "b"),
        audioToSpeak = "二氧化碳"
    ),
    Exercise(
        id = "u273_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "绿色 出行 能 减少 汽车 排放 的 二氧化碳",
        targetPinyin = "Lǜsè chūxíng néng jiǎnshǎo qìchē páifàng de èryǎnghuàtàn",
        targetTranslation = "Transportasi ramah lingkungan mengurangi emisi karbon dioksida mobil.",
        options = listOf(
            "Transportasi ramah lingkungan mengurangi emisi karbon dioksida mobil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Transportasi ramah lingkungan mengurangi emisi karbon dioksida mobil.",
        audioToSpeak = "绿色出行能减少汽车排放的二氧化碳。"
    ),
    Exercise(
        id = "u273_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家长 要 引导 未成年人 合理 控制 上网 时间",
        targetPinyin = "Jiāzhǎng yào yǐndǎo wèichéngniánrén hélǐ kòngzhì shàngwǎng shíjiān",
        targetTranslation = "Orang tua perlu membimbing anak di bawah umur mengatur waktu internet.",
        options = listOf(
            "Orang tua perlu membimbing anak di bawah umur mengatur waktu internet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang tua perlu membimbing anak di bawah umur mengatur waktu internet.",
        audioToSpeak = "家长要引导未成年人合理控制上网时间。"
    ),
    Exercise(
        id = "u273_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "绿色 出行 能 减少 汽车 排放 的 二氧化碳",
        targetPinyin = "Lǜsè chūxíng néng jiǎnshǎo qìchē páifàng de èryǎnghuàtàn",
        targetTranslation = "Transportasi ramah lingkungan mengurangi emisi karbon dioksida mobil.",
        sentenceWithBlank = "Arti dari 「未成年人」 adalah ________.",
        options = listOf("idiom", "lancar jaya tanpa hambatan", "anak di bawah umur", "serba bisa"),
        correctAnswer = "anak di bawah umur",
        audioToSpeak = "绿色出行能减少汽车排放的二氧化碳。"
    ),
    Exercise(
        id = "u273_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Transportasi ramah lingkungan mengurangi emisi karbon dioksida mobil.",
        targetHanzi = "绿色 出行 能 减少 汽车 排放 的 二氧化碳",
        targetPinyin = "Lǜsè chūxíng néng jiǎnshǎo qìchē páifàng de èryǎnghuàtàn",
        wordChips = listOf("减少:jiǎnshǎo", "排放:páifàng", "汽车:qìchē", "二氧化碳:èryǎnghuàtàn", "能:néng", "绿色:Lǜsè", "出行:chūxíng", "的:de"),
        correctAnswer = "绿色,出行,能,减少,汽车,排放,的,二氧化碳",
        illustrationRes = 0,
        audioToSpeak = "绿色出行能减少汽车排放的二氧化碳。"
    ),
    Exercise(
        id = "u273_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Orang tua perlu membimbing anak di bawah umur mengatur waktu internet.",
        targetHanzi = "家长 要 引导 未成年人 合理 控制 上网 时间",
        targetPinyin = "Jiāzhǎng yào yǐndǎo wèichéngniánrén hélǐ kòngzhì shàngwǎng shíjiān",
        wordChips = listOf("未成年人:wèichéngniánrén", "要:yào", "控制:kòngzhì", "上网:shàngwǎng", "家长:Jiāzhǎng", "合理:hélǐ", "引导:yǐndǎo", "时间:shíjiān"),
        correctAnswer = "家长,要,引导,未成年人,合理,控制,上网,时间",
        audioToSpeak = "家长要引导未成年人合理控制上网时间。"
    )
)
