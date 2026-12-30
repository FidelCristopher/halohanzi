package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage5Part1Exercises = listOf(
    Exercise(
        id = "u101_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你重写一遍。",
        targetPinyin = "Qǐng nǐ chóng xiě yíbiàn.",
        targetTranslation = "Tolong kamu tulis ulang sekali lagi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一遍。:yíbiàn.", "你:nǐ", "请:Qǐng", "写:xiě", "重:chóng"),
        correctAnswer = "请,你,重,写,一遍。",
        audioToSpeak = "请你重写一遍。"
    ),
    Exercise(
        id = "u101_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间已不早了。",
        targetPinyin = "Shíjiān yǐ bù zǎo le.",
        targetTranslation = "Waktu sudah tidak pagi lagi.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("已:yǐ", "不:bù", "时间:Shíjiān", "早:zǎo", "了。:le."),
        correctAnswer = "时间,已,不,早,了。",
        audioToSpeak = "时间已不早了。"
    ),
    Exercise(
        id = "u101_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你重写一遍。",
        targetPinyin = "Qǐng nǐ chóng xiě yíbiàn.",
        targetTranslation = "Tolong kamu tulis ulang sekali lagi.",
        sentenceWithBlank = "____ 你 重 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一遍。:yíbiàn.", "你:nǐ", "写:xiě"),
        correctAnswer = "请,一遍。",
        audioToSpeak = "请你重写一遍。"
    ),
    Exercise(
        id = "u101_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间已不早了。",
        targetPinyin = "Shíjiān yǐ bù zǎo le.",
        targetTranslation = "Waktu sudah tidak pagi lagi.",
        sentenceWithBlank = "____ 已 不 早 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了。:le.", "已:yǐ", "不:bù"),
        correctAnswer = "时间,了。",
        audioToSpeak = "时间已不早了。"
    ),
    Exercise(
        id = "u101_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重",
        targetPinyin = "chóng",
        targetTranslation = "Mengulangi / sekali lagi",
        correctAnswer = "Mengulangi / sekali lagi",
        audioToSpeak = "重",
        pictureOptions = listOf(
            PictureOption("u101_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u101_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u101_s5_p1_opt1_1", "Mengulangi / sekali lagi", "", R.drawable.art_body_height, true),
            PictureOption("u101_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u101_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同时",
        targetPinyin = "tóngshí",
        targetTranslation = "Pada saat bersamaan",
        correctAnswer = "Pada saat bersamaan",
        audioToSpeak = "同时",
        pictureOptions = listOf(
            PictureOption("u101_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u101_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u101_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u101_s5_p1_opt2_1", "Pada saat bersamaan", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u101_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "已",
        targetPinyin = "yǐ",
        targetTranslation = "Sudah / telah",
        correctAnswer = "Sudah / telah",
        audioToSpeak = "已",
        pictureOptions = listOf(
            PictureOption("u101_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u101_s5_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u101_s5_p1_q3_pc1_opt1", "Sudah / telah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u101_s5_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u101_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s5_p1_m3_1", "重", "chóng", "Mengulangi / sekali lagi"),
            MatchPairItem("u101_s5_p1_m3_2", "同时", "tóngshí", "Pada saat bersamaan"),
            MatchPairItem("u101_s5_p1_m3_3", "已", "yǐ", "Sudah / telah")
        )
    ),

    Exercise(
        id = "u101_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengulangi / sekali lagi",
        sentenceWithBlank = "重 (________)",
        targetHanzi = "重",
        targetPinyin = "chóng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "重"
    ),

    Exercise(
        id = "u101_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada saat bersamaan",
        sentenceWithBlank = "同时 (________)",
        targetHanzi = "同时",
        targetPinyin = "tóngshí",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "l", "m"),
        audioToSpeak = "同时"
    ),

    Exercise(
        id = "u101_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 重 写 一遍。",
        targetPinyin = "Qǐng nǐ chóng xiě yíbiàn.",
        targetTranslation = "Tolong kamu tulis ulang sekali lagi.",
        correctAnswer = "Tolong kamu tulis ulang sekali lagi.",
        audioToSpeak = "请你重写一遍。",
        options = listOf(
            "Tolong kamu tulis ulang sekali lagi.",
            "Semalam hujan turun semalaman penuh.",
            "Aku akan mengingatmu selamanya.",
            "Di luar masih saja turun hujan."
        )
    ),

    Exercise(
        id = "u101_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 已 不 早 了。",
        targetPinyin = "Shíjiān yǐ bù zǎo le.",
        targetTranslation = "Waktu sudah tidak pagi lagi.",
        correctAnswer = "Waktu sudah tidak pagi lagi.",
        illustrationRes = 0,
        audioToSpeak = "时间已不早了。",
        options = listOf(
            "Waktu sudah tidak pagi lagi.",
            "Mereka berdua mengucapkan jawaban bersamaan.",
            "Yang ini tidak berhasil, ayo kita buat ulang.",
            "Dia ternyata lupa!"
        )
    ),

    Exercise(
        id = "u101_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kamu tulis ulang sekali lagi.",
        targetHanzi = "请 你 重 写 一遍。",
        targetPinyin = "Qǐng nǐ chóng xiě yíbiàn.",
        wordChips = listOf("一遍。:yíbiàn.", "你:nǐ", "请:Qǐng", "写:xiě", "重:chóng"),
        correctAnswer = "请,你,重,写,一遍。",
        illustrationRes = 0,
        audioToSpeak = "请你重写一遍。"
    ),

    Exercise(
        id = "u101_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu sudah tidak pagi lagi.",
        targetHanzi = "时间 已 不 早 了。",
        targetPinyin = "Shíjiān yǐ bù zǎo le.",
        wordChips = listOf("已:yǐ", "不:bù", "时间:Shíjiān", "早:zǎo", "了。:le."),
        correctAnswer = "时间,已,不,早,了。",
        audioToSpeak = "时间已不早了。"
    )
)

val bab101Stage5Part2Exercises = listOf(
    Exercise(
        id = "u101_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同时",
        targetPinyin = "tóngshí",
        targetTranslation = "Pada saat bersamaan",
        correctAnswer = "Pada saat bersamaan",
        audioToSpeak = "同时",
        pictureOptions = listOf(
            PictureOption("u101_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u101_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u101_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u101_s5_p2_opt1_1", "Pada saat bersamaan", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u101_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "已",
        targetPinyin = "yǐ",
        targetTranslation = "Sudah / telah",
        correctAnswer = "Sudah / telah",
        audioToSpeak = "已",
        pictureOptions = listOf(
            PictureOption("u101_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u101_s5_p2_opt2_1", "Sudah / telah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u101_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u101_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u101_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重",
        targetPinyin = "chóng",
        targetTranslation = "Mengulangi / sekali lagi",
        correctAnswer = "Mengulangi / sekali lagi",
        audioToSpeak = "重",
        pictureOptions = listOf(
            PictureOption("u101_s5_p2_q3_pc1_opt1", "Mengulangi / sekali lagi", "", R.drawable.art_body_height, true),
            PictureOption("u101_s5_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u101_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u101_s5_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u101_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s5_p2_m3_1", "重", "chóng", "Mengulangi / sekali lagi"),
            MatchPairItem("u101_s5_p2_m3_2", "同时", "tóngshí", "Pada saat bersamaan"),
            MatchPairItem("u101_s5_p2_m3_3", "已", "yǐ", "Sudah / telah")
        )
    ),

    Exercise(
        id = "u101_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pada saat bersamaan",
        sentenceWithBlank = "同时 (________)",
        targetHanzi = "同时",
        targetPinyin = "tóngshí",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "l", "m"),
        audioToSpeak = "同时"
    ),

    Exercise(
        id = "u101_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sudah / telah",
        sentenceWithBlank = "已 (________)",
        targetHanzi = "已",
        targetPinyin = "yǐ",
        correctAnswer = "yi",
        keyboardKeys = listOf("y", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "已"
    ),

    Exercise(
        id = "u101_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 俩 同时 说出 了 答案。",
        targetPinyin = "Tāmen liǎ tóngshí shuōchū le dá'àn.",
        targetTranslation = "Mereka berdua mengucapkan jawaban bersamaan.",
        correctAnswer = "Mereka berdua mengucapkan jawaban bersamaan.",
        audioToSpeak = "他们俩同时说出了答案。",
        options = listOf(
            "Mereka berdua mengucapkan jawaban bersamaan.",
            "Aku akan mengingatmu selamanya.",
            "Di luar masih saja turun hujan.",
            "Sudah pukul sepuluh, dia masih bekerja."
        )
    ),

    Exercise(
        id = "u101_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 不行， 我们 重 做 吧。",
        targetPinyin = "Zhège bùxíng, wǒmen chóng zuò ba.",
        targetTranslation = "Yang ini tidak berhasil, ayo kita buat ulang.",
        correctAnswer = "Yang ini tidak berhasil, ayo kita buat ulang.",
        illustrationRes = 0,
        audioToSpeak = "这个不行，我们重做吧。",
        options = listOf(
            "Yang ini tidak berhasil, ayo kita buat ulang.",
            "Mereka berdua mengucapkan jawaban bersamaan.",
            "Dia ternyata lupa!",
            "Urusan ini dibahas besok saja."
        )
    ),

    Exercise(
        id = "u101_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka berdua mengucapkan jawaban bersamaan.",
        targetHanzi = "他们 俩 同时 说出 了 答案。",
        targetPinyin = "Tāmen liǎ tóngshí shuōchū le dá'àn.",
        wordChips = listOf("答案。:dá'àn.", "俩:liǎ", "他们:Tāmen", "了:le", "说出:shuōchū", "同时:tóngshí"),
        correctAnswer = "他们,俩,同时,说出,了,答案。",
        illustrationRes = 0,
        audioToSpeak = "他们俩同时说出了答案。"
    ),

    Exercise(
        id = "u101_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Yang ini tidak berhasil, ayo kita buat ulang.",
        targetHanzi = "这个 不行， 我们 重 做 吧。",
        targetPinyin = "Zhège bùxíng, wǒmen chóng zuò ba.",
        wordChips = listOf("不行，:bùxíng,", "这个:Zhège", "吧。:ba.", "我们:wǒmen", "做:zuò", "重:chóng"),
        correctAnswer = "这个,不行，,我们,重,做,吧。",
        audioToSpeak = "这个不行，我们重做吧。"
    )
)
