package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 2: Bermain & Seru
 * Kosakata: 玩 (wán), 好玩儿 (hǎowánr)
 */

val bab14Stage2Part1Exercises = listOf(
    Exercise(
        id = "u14_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末去公园玩",
        targetPinyin = "Zhōumò qù gōngyuán wán",
        targetTranslation = "Akhir pekan pergi main ke taman.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("周末:Zhōumò", "玩:wán", "去:qù", "公园:gōngyuán"),
        correctAnswer = "周末,去,公园,玩",
        audioToSpeak = "周末去公园玩。"
    ),
    Exercise(
        id = "u14_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个游戏真好玩儿",
        targetPinyin = "Zhè gè yóuxì zhēn hǎowánr",
        targetTranslation = "Permainan ini benar-benar seru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "游戏:yóuxì", "这:Zhè", "个:gè", "好玩儿:hǎowánr"),
        correctAnswer = "这,个,游戏,真,好玩儿",
        audioToSpeak = "这个游戏真好玩儿。"
    ),
    Exercise(
        id = "u14_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末去公园玩",
        targetPinyin = "Zhōumò qù gōngyuán wán",
        targetTranslation = "Akhir pekan pergi main ke taman.",
        sentenceWithBlank = "____ 去 公园 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "玩:wán", "去:qù", "公园:gōngyuán"),
        correctAnswer = "周末,玩",
        audioToSpeak = "周末去公园玩。"
    ),
    Exercise(
        id = "u14_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个游戏真好玩儿",
        targetPinyin = "Zhè gè yóuxì zhēn hǎowánr",
        targetTranslation = "Permainan ini benar-benar seru.",
        sentenceWithBlank = "____ 个 游戏 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好玩儿:hǎowánr", "真:zhēn", "游戏:yóuxì"),
        correctAnswer = "这,好玩儿",
        audioToSpeak = "这个游戏真好玩儿。"
    ),
    Exercise(
        id = "u14_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩",
        targetPinyin = "wán",
        targetTranslation = "bermain / jalan-jalan",
        correctAnswer = "bermain / jalan-jalan",
        audioToSpeak = "玩",
        pictureOptions = listOf(
            PictureOption("u14_s2_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u14_s2_p1_p1_1", "bermain / jalan-jalan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u14_s2_p1_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u14_s2_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u14_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好玩儿",
        targetPinyin = "hǎowánr",
        targetTranslation = "seru / menyenangkan",
        correctAnswer = "seru / menyenangkan",
        audioToSpeak = "好玩儿",
        pictureOptions = listOf(
            PictureOption("u14_s2_p1_p2_1", "seru / menyenangkan", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u14_s2_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u14_s2_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u14_s2_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u14_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u14_s2_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u14_s2_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s2_p1_q3_pc1_opt1", "suka", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s2_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u14_s2_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u14_s2_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u14_s2_p1_q3_pc2_opt2", "cinta / gemar", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s2_p1_q3_1", "玩", "wán", "bermain / jalan-jalan"),
            MatchPairItem("u14_s2_p1_q3_2", "好玩儿", "hǎowánr", "seru / menyenangkan"),
            MatchPairItem("u14_s2_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s2_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain / jalan-jalan",
        sentenceWithBlank = "玩 (________)",
        targetHanzi = "玩",
        targetPinyin = "wán",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "玩"
    ),
    Exercise(
        id = "u14_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seru / menyenangkan",
        sentenceWithBlank = "好玩儿 (________)",
        targetHanzi = "好玩儿",
        targetPinyin = "hǎowánr",
        correctAnswer = "haowanr",
        keyboardKeys = listOf("h", "a", "o", "w", "n", "r", "e", "i", "u", "b", "d", "g"),
        audioToSpeak = "好玩儿"
    ),
    Exercise(
        id = "u14_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 去 公园 玩",
        targetPinyin = "Zhōumò qù gōngyuán wán",
        targetTranslation = "Akhir pekan pergi main ke taman.",
        options = listOf(
            "Akhir pekan pergi main ke taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan pergi main ke taman.",
        audioToSpeak = "周末去公园玩。"
    ),
    Exercise(
        id = "u14_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 游戏 真 好玩儿",
        targetPinyin = "Zhè gè yóuxì zhēn hǎowánr",
        targetTranslation = "Permainan ini benar-benar seru.",
        options = listOf(
            "Permainan ini benar-benar seru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permainan ini benar-benar seru.",
        audioToSpeak = "这个游戏真好玩儿。"
    ),
    Exercise(
        id = "u14_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 去 公园 玩",
        targetPinyin = "Zhōumò qù gōngyuán wán",
        targetTranslation = "Akhir pekan pergi main ke taman.",
        sentenceWithBlank = "Arti dari 「玩」 adalah ________.",
        options = listOf("seru", "cinta", "bermain", "suka"),
        correctAnswer = "bermain",
        audioToSpeak = "周末去公园玩。"
    ),
    Exercise(
        id = "u14_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan pergi main ke taman.",
        targetHanzi = "周末 去 公园 玩",
        targetPinyin = "Zhōumò qù gōngyuán wán",
        wordChips = listOf("周末:Zhōumò", "玩:wán", "去:qù", "公园:gōngyuán"),
        correctAnswer = "周末,去,公园,玩",
        illustrationRes = 0,
        audioToSpeak = "周末去公园玩。"
    ),
    Exercise(
        id = "u14_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permainan ini benar-benar seru.",
        targetHanzi = "这 个 游戏 真 好玩儿",
        targetPinyin = "Zhè gè yóuxì zhēn hǎowánr",
        wordChips = listOf("真:zhēn", "游戏:yóuxì", "这:Zhè", "个:gè", "好玩儿:hǎowánr"),
        correctAnswer = "这,个,游戏,真,好玩儿",
        audioToSpeak = "这个游戏真好玩儿。"
    )
)

val bab14Stage2Part2Exercises = listOf(
    Exercise(
        id = "u14_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玩",
        targetPinyin = "wán",
        targetTranslation = "bermain / jalan-jalan",
        correctAnswer = "bermain / jalan-jalan",
        audioToSpeak = "玩",
        pictureOptions = listOf(
            PictureOption("u14_s2_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u14_s2_p2_p1_1", "bermain / jalan-jalan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u14_s2_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u14_s2_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u14_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好玩儿",
        targetPinyin = "hǎowánr",
        targetTranslation = "seru / menyenangkan",
        correctAnswer = "seru / menyenangkan",
        audioToSpeak = "好玩儿",
        pictureOptions = listOf(
            PictureOption("u14_s2_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u14_s2_p2_p2_1", "seru / menyenangkan", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u14_s2_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u14_s2_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u14_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s2_p2_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u14_s2_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u14_s2_p2_q3_pc1_opt1", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s2_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u14_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s2_p2_q3_pc2_opt2", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s2_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u14_s2_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u14_s2_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u14_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s2_p2_q3_1", "玩", "wán", "bermain / jalan-jalan"),
            MatchPairItem("u14_s2_p2_q3_2", "好玩儿", "hǎowánr", "seru / menyenangkan"),
            MatchPairItem("u14_s2_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s2_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain / jalan-jalan",
        sentenceWithBlank = "玩 (________)",
        targetHanzi = "玩",
        targetPinyin = "wán",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "玩"
    ),
    Exercise(
        id = "u14_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seru / menyenangkan",
        sentenceWithBlank = "好玩儿 (________)",
        targetHanzi = "好玩儿",
        targetPinyin = "hǎowánr",
        correctAnswer = "haowanr",
        keyboardKeys = listOf("h", "a", "o", "w", "n", "r", "e", "i", "u", "b", "d", "g"),
        audioToSpeak = "好玩儿"
    ),
    Exercise(
        id = "u14_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友们 一起去 海边 玩得 很 开心",
        targetPinyin = "Péngyoumen yìqǐqù hǎibiān wánde hěn kāixīn",
        targetTranslation = "Teman-teman bermain bersama di pantai dengan sangat gembira.",
        options = listOf(
            "Teman-teman bermain bersama di pantai dengan sangat gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman-teman bermain bersama di pantai dengan sangat gembira.",
        audioToSpeak = "朋友们一起去海边玩得很开心。"
    ),
    Exercise(
        id = "u14_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说 那 座 游乐园 非常 好玩儿",
        targetPinyin = "Tīngshuō nà zuò yóulèyuán fēicháng hǎowánr",
        targetTranslation = "Kabarnya taman hiburan itu sangat seru.",
        options = listOf(
            "Kabarnya taman hiburan itu sangat seru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kabarnya taman hiburan itu sangat seru.",
        audioToSpeak = "听说那座游乐园非常好玩儿。"
    ),
    Exercise(
        id = "u14_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "朋友们 一起去 海边 玩得 很 开心",
        targetPinyin = "Péngyoumen yìqǐqù hǎibiān wánde hěn kāixīn",
        targetTranslation = "Teman-teman bermain bersama di pantai dengan sangat gembira.",
        sentenceWithBlank = "Teman-teman ________ bersama di pantai dengan sangat gembira.",
        options = listOf("bermain", "seru", "cinta", "suka"),
        correctAnswer = "bermain",
        audioToSpeak = "朋友们一起去海边玩得很开心。"
    ),
    Exercise(
        id = "u14_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teman-teman bermain bersama di pantai dengan sangat gembira.",
        targetHanzi = "朋友们 一起去 海边 玩得 很 开心",
        targetPinyin = "Péngyoumen yìqǐqù hǎibiān wánde hěn kāixīn",
        wordChips = listOf("玩得:wánde", "很:hěn", "一起去:yìqǐqù", "朋友们:Péngyoumen", "开心:kāixīn", "海边:hǎibiān"),
        correctAnswer = "朋友们,一起去,海边,玩得,很,开心",
        illustrationRes = 0,
        audioToSpeak = "朋友们一起去海边玩得很开心。"
    ),
    Exercise(
        id = "u14_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kabarnya taman hiburan itu sangat seru.",
        targetHanzi = "听说 那 座 游乐园 非常 好玩儿",
        targetPinyin = "Tīngshuō nà zuò yóulèyuán fēicháng hǎowánr",
        wordChips = listOf("好玩儿:hǎowánr", "非常:fēicháng", "游乐园:yóulèyuán", "座:zuò", "听说:Tīngshuō", "那:nà"),
        correctAnswer = "听说,那,座,游乐园,非常,好玩儿",
        audioToSpeak = "听说那座游乐园非常好玩儿。"
    )
)
