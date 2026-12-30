package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab91Stage5Part1Exercises = listOf(
    Exercise(
        id = "u91_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去公园游玩。",
        targetPinyin = "Wǒmen qù gōngyuán yóuwán.",
        targetTranslation = "Kami pergi berekreasi ke taman.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "游玩。:yóuwán.", "我们:Wǒmen", "公园:gōngyuán"),
        correctAnswer = "我们,去,公园,游玩。",
        audioToSpeak = "我们去公园游玩。"
    ),
    Exercise(
        id = "u91_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚上有很多星星。",
        targetPinyin = "Wǎnshang yǒu hěnduō xīngxing.",
        targetTranslation = "Di malam hari ada banyak bintang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "晚上:Wǎnshang", "很多:hěnduō", "星星。:xīngxing."),
        correctAnswer = "晚上,有,很多,星星。",
        audioToSpeak = "晚上有很多星星。"
    ),
    Exercise(
        id = "u91_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去公园游玩。",
        targetPinyin = "Wǒmen qù gōngyuán yóuwán.",
        targetTranslation = "Kami pergi berekreasi ke taman.",
        sentenceWithBlank = "____ 去 公园 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "游玩。:yóuwán.", "去:qù", "公园:gōngyuán"),
        correctAnswer = "我们,游玩。",
        audioToSpeak = "我们去公园游玩。"
    ),
    Exercise(
        id = "u91_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚上有很多星星。",
        targetPinyin = "Wǎnshang yǒu hěnduō xīngxing.",
        targetTranslation = "Di malam hari ada banyak bintang.",
        sentenceWithBlank = "____ 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚上:Wǎnshang", "星星。:xīngxing.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "晚上,星星。",
        audioToSpeak = "晚上有很多星星。"
    ),
    Exercise(
        id = "u91_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游玩",
        targetPinyin = "yóuwán",
        targetTranslation = "Berekreasi / jalan-jalan",
        correctAnswer = "Berekreasi / jalan-jalan",
        audioToSpeak = "游玩",
        pictureOptions = listOf(
            PictureOption("u91_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u91_s5_p1_opt1_1", "Berekreasi / jalan-jalan", "", R.drawable.art_tour_travel, true),
            PictureOption("u91_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u91_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星星",
        targetPinyin = "xīngxing",
        targetTranslation = "Bintang",
        correctAnswer = "Bintang",
        audioToSpeak = "星星",
        pictureOptions = listOf(
            PictureOption("u91_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u91_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u91_s5_p1_opt2_1", "Bintang", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u91_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u91_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s5_p1_m3_1", "游玩", "yóuwán", "Berekreasi / jalan-jalan"),
            MatchPairItem("u91_s5_p1_m3_2", "星星", "xīngxing", "Bintang")
        )
    ),

    Exercise(
        id = "u91_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berekreasi / jalan-jalan",
        sentenceWithBlank = "游玩 (________)",
        targetHanzi = "游玩",
        targetPinyin = "yóuwán",
        correctAnswer = "youwan",
        keyboardKeys = listOf("y", "o", "u", "w", "a", "n", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "游玩"
    ),

    Exercise(
        id = "u91_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bintang",
        sentenceWithBlank = "星星 (________)",
        targetHanzi = "星星",
        targetPinyin = "xīngxing",
        correctAnswer = "xingxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "星星"
    ),

    Exercise(
        id = "u91_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 公园 游玩。",
        targetPinyin = "Wǒmen qù gōngyuán yóuwán.",
        targetTranslation = "Kami pergi berekreasi ke taman.",
        correctAnswer = "Kami pergi berekreasi ke taman.",
        audioToSpeak = "我们去公园游玩。",
        options = listOf(
            "Kami pergi berekreasi ke taman.",
            "Semua orang menyukai suara nyanyiannya.",
            "Gedung teater ini sangat besar.",
            "Saya membeli tiket dari penjual tiket."
        )
    ),

    Exercise(
        id = "u91_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 有 很多 星星。",
        targetPinyin = "Wǎnshang yǒu hěnduō xīngxing.",
        targetTranslation = "Di malam hari ada banyak bintang.",
        correctAnswer = "Di malam hari ada banyak bintang.",
        illustrationRes = 0,
        audioToSpeak = "晚上有很多星星。",
        options = listOf(
            "Di malam hari ada banyak bintang.",
            "Akhir pekan ayah mengajak kami pergi jalan-jalan.",
            "Bintang di langit sungguh indah!",
            "Penampilannya hari ini sangat baik."
        )
    ),

    Exercise(
        id = "u91_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami pergi berekreasi ke taman.",
        targetHanzi = "我们 去 公园 游玩。",
        targetPinyin = "Wǒmen qù gōngyuán yóuwán.",
        wordChips = listOf("去:qù", "游玩。:yóuwán.", "我们:Wǒmen", "公园:gōngyuán"),
        correctAnswer = "我们,去,公园,游玩。",
        illustrationRes = 0,
        audioToSpeak = "我们去公园游玩。"
    ),

    Exercise(
        id = "u91_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di malam hari ada banyak bintang.",
        targetHanzi = "晚上 有 很多 星星。",
        targetPinyin = "Wǎnshang yǒu hěnduō xīngxing.",
        wordChips = listOf("有:yǒu", "晚上:Wǎnshang", "很多:hěnduō", "星星。:xīngxing."),
        correctAnswer = "晚上,有,很多,星星。",
        audioToSpeak = "晚上有很多星星。"
    )
)

val bab91Stage5Part2Exercises = listOf(
    Exercise(
        id = "u91_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星星",
        targetPinyin = "xīngxing",
        targetTranslation = "Bintang",
        correctAnswer = "Bintang",
        audioToSpeak = "星星",
        pictureOptions = listOf(
            PictureOption("u91_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u91_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u91_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u91_s5_p2_opt1_1", "Bintang", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u91_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游玩",
        targetPinyin = "yóuwán",
        targetTranslation = "Berekreasi / jalan-jalan",
        correctAnswer = "Berekreasi / jalan-jalan",
        audioToSpeak = "游玩",
        pictureOptions = listOf(
            PictureOption("u91_s5_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u91_s5_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u91_s5_p2_q2_pc1_opt2", "Berekreasi / jalan-jalan", "", R.drawable.art_tour_travel, true),
            PictureOption("u91_s5_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u91_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u91_s5_p2_m2_1", "游玩", "yóuwán", "Berekreasi / jalan-jalan"),
            MatchPairItem("u91_s5_p2_m2_2", "星星", "xīngxing", "Bintang")
        )
    ),

    Exercise(
        id = "u91_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bintang",
        sentenceWithBlank = "星星 (________)",
        targetHanzi = "星星",
        targetPinyin = "xīngxing",
        correctAnswer = "xingxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "星星"
    ),

    Exercise(
        id = "u91_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 爸爸 带 我们 去 游玩。",
        targetPinyin = "Zhōumò bàba dài wǒmen qù yóuwán.",
        targetTranslation = "Akhir pekan ayah mengajak kami pergi jalan-jalan.",
        correctAnswer = "Akhir pekan ayah mengajak kami pergi jalan-jalan.",
        audioToSpeak = "周末爸爸带我们去游玩。",
        options = listOf(
            "Akhir pekan ayah mengajak kami pergi jalan-jalan.",
            "Gedung teater ini sangat besar.",
            "Saya membeli tiket dari penjual tiket.",
            "Ayah membeli satu unit televisi."
        )
    ),

    Exercise(
        id = "u91_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天上 的 星星 真 漂亮！",
        targetPinyin = "Tiānshang de xīngxing zhēn piàoliang!",
        targetTranslation = "Bintang di langit sungguh indah!",
        correctAnswer = "Bintang di langit sungguh indah!",
        illustrationRes = 0,
        audioToSpeak = "天上的星星真漂亮！",
        options = listOf(
            "Bintang di langit sungguh indah!",
            "Akhir pekan ayah mengajak kami pergi jalan-jalan.",
            "Penampilannya hari ini sangat baik.",
            "Kita harus belajar terus-menerus."
        )
    ),

    Exercise(
        id = "u91_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ayah mengajak kami pergi jalan-jalan.",
        targetHanzi = "周末 爸爸 带 我们 去 游玩。",
        targetPinyin = "Zhōumò bàba dài wǒmen qù yóuwán.",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "去:qù", "带:dài", "游玩。:yóuwán.", "爸爸:bàba"),
        correctAnswer = "周末,爸爸,带,我们,去,游玩。",
        illustrationRes = 0,
        audioToSpeak = "周末爸爸带我们去游玩。"
    ),

    Exercise(
        id = "u91_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bintang di langit sungguh indah!",
        targetHanzi = "天上 的 星星 真 漂亮！",
        targetPinyin = "Tiānshang de xīngxing zhēn piàoliang!",
        wordChips = listOf("天上:Tiānshang", "漂亮！:piàoliang!", "真:zhēn", "的:de", "星星:xīngxing"),
        correctAnswer = "天上,的,星星,真,漂亮！",
        audioToSpeak = "天上的星星真漂亮！"
    )
)
