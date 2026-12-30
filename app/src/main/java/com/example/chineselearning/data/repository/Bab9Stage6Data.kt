package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 6: Di Sana & Di Mana
 * Kosakata: 那儿 (nàr), 哪儿 (nǎr)
 */

val bab9Stage6Part1Exercises = listOf(
    Exercise(
        id = "u9_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "车站就在那儿",
        targetPinyin = "Chēzhàn jiù zài nàr",
        targetTranslation = "Haltenya tepat di sana.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("车站:Chēzhàn", "就:jiù", "在:zài", "那儿:nàr"),
        correctAnswer = "车站,就,在,那儿",
        audioToSpeak = "车站就在那儿。"
    ),
    Exercise(
        id = "u9_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问洗手间在哪儿",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎr",
        targetTranslation = "Permisi, toilet ada di mana?",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请问:Qǐngwèn", "哪儿:nǎr", "在:zài", "洗手间:xǐshǒujiān"),
        correctAnswer = "请问,洗手间,在,哪儿",
        audioToSpeak = "请问洗手间在哪儿。"
    ),
    Exercise(
        id = "u9_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "车站就在那儿",
        targetPinyin = "Chēzhàn jiù zài nàr",
        targetTranslation = "Haltenya tepat di sana.",
        sentenceWithBlank = "____ 就 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("车站:Chēzhàn", "那儿:nàr", "就:jiù", "在:zài"),
        correctAnswer = "车站,那儿",
        audioToSpeak = "车站就在那儿。"
    ),
    Exercise(
        id = "u9_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问洗手间在哪儿",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎr",
        targetTranslation = "Permisi, toilet ada di mana?",
        sentenceWithBlank = "____ 洗手间 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "哪儿:nǎr", "在:zài", "洗手间:xǐshǒujiān"),
        correctAnswer = "请问,哪儿",
        audioToSpeak = "请问洗手间在哪儿。"
    ),
    Exercise(
        id = "u9_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那儿",
        targetPinyin = "nàr",
        targetTranslation = "di sana",
        correctAnswer = "di sana",
        audioToSpeak = "那儿",
        pictureOptions = listOf(
            PictureOption("u9_s6_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s6_p1_p1_1", "di sana", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u9_s6_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u9_s6_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u9_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪儿",
        targetPinyin = "nǎr",
        targetTranslation = "di mana",
        correctAnswer = "di mana",
        audioToSpeak = "哪儿",
        pictureOptions = listOf(
            PictureOption("u9_s6_p1_p2_1", "di mana", "", R.drawable.art_log_question, true),
            PictureOption("u9_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u9_s6_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u9_s6_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u9_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u9_s6_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u9_s6_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u9_s6_p1_q3_pc1_opt3", "atas", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u9_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s6_p1_q3_pc2_opt2", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s6_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u9_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u9_s6_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u9_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s6_p1_q3_1", "那儿", "nàr", "di sana"),
            MatchPairItem("u9_s6_p1_q3_2", "哪儿", "nǎr", "di mana"),
            MatchPairItem("u9_s6_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s6_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sana",
        sentenceWithBlank = "那儿 (________)",
        targetHanzi = "那儿",
        targetPinyin = "nàr",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "那儿"
    ),
    Exercise(
        id = "u9_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana",
        sentenceWithBlank = "哪儿 (________)",
        targetHanzi = "哪儿",
        targetPinyin = "nǎr",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "哪儿"
    ),
    Exercise(
        id = "u9_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "车站 就 在 那儿",
        targetPinyin = "Chēzhàn jiù zài nàr",
        targetTranslation = "Haltenya tepat di sana.",
        options = listOf(
            "Haltenya tepat di sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Haltenya tepat di sana.",
        audioToSpeak = "车站就在那儿。"
    ),
    Exercise(
        id = "u9_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 洗手间 在 哪儿",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎr",
        targetTranslation = "Permisi, toilet ada di mana?",
        options = listOf(
            "Permisi, toilet ada di mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, toilet ada di mana?",
        audioToSpeak = "请问洗手间在哪儿。"
    ),
    Exercise(
        id = "u9_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "车站 就 在 那儿",
        targetPinyin = "Chēzhàn jiù zài nàr",
        targetTranslation = "Haltenya tepat di sana.",
        sentenceWithBlank = "Haltenya tepat ________.",
        options = listOf("dalam", "atas", "di sana", "bawah"),
        correctAnswer = "di sana",
        audioToSpeak = "车站就在那儿。"
    ),
    Exercise(
        id = "u9_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Haltenya tepat di sana.",
        targetHanzi = "车站 就 在 那儿",
        targetPinyin = "Chēzhàn jiù zài nàr",
        wordChips = listOf("车站:Chēzhàn", "就:jiù", "在:zài", "那儿:nàr"),
        correctAnswer = "车站,就,在,那儿",
        illustrationRes = 0,
        audioToSpeak = "车站就在那儿。"
    ),
    Exercise(
        id = "u9_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, toilet ada di mana?",
        targetHanzi = "请问 洗手间 在 哪儿",
        targetPinyin = "Qǐngwèn xǐshǒujiān zài nǎr",
        wordChips = listOf("请问:Qǐngwèn", "哪儿:nǎr", "在:zài", "洗手间:xǐshǒujiān"),
        correctAnswer = "请问,洗手间,在,哪儿",
        audioToSpeak = "请问洗手间在哪儿。"
    )
)

val bab9Stage6Part2Exercises = listOf(
    Exercise(
        id = "u9_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那儿",
        targetPinyin = "nàr",
        targetTranslation = "di sana",
        correctAnswer = "di sana",
        audioToSpeak = "那儿",
        pictureOptions = listOf(
            PictureOption("u9_s6_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u9_s6_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u9_s6_p2_p1_1", "di sana", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u9_s6_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u9_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪儿",
        targetPinyin = "nǎr",
        targetTranslation = "di mana",
        correctAnswer = "di mana",
        audioToSpeak = "哪儿",
        pictureOptions = listOf(
            PictureOption("u9_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u9_s6_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s6_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u9_s6_p2_p2_1", "di mana", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u9_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s6_p2_q3_pc1_opt3", "atas", "", R.drawable.art_pos_up, true),
            PictureOption("u9_s6_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u9_s6_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u9_s6_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u9_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s6_p2_q3_pc2_opt2", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s6_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u9_s6_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u9_s6_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u9_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s6_p2_q3_1", "那儿", "nàr", "di sana"),
            MatchPairItem("u9_s6_p2_q3_2", "哪儿", "nǎr", "di mana"),
            MatchPairItem("u9_s6_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s6_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di sana",
        sentenceWithBlank = "那儿 (________)",
        targetHanzi = "那儿",
        targetPinyin = "nàr",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "那儿"
    ),
    Exercise(
        id = "u9_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di mana",
        sentenceWithBlank = "哪儿 (________)",
        targetHanzi = "哪儿",
        targetPinyin = "nǎr",
        correctAnswer = "nar",
        keyboardKeys = listOf("n", "a", "r", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "哪儿"
    ),
    Exercise(
        id = "u9_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 明天去 那儿 喝 咖啡 吧",
        targetPinyin = "Wǒmen míngtiānqù nàr hē kāfēi ba",
        targetTranslation = "Besok kita pergi minum kopi di sana yuk.",
        options = listOf(
            "Besok kita pergi minum kopi di sana yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok kita pergi minum kopi di sana yuk.",
        audioToSpeak = "我们明天去那儿喝咖啡吧。"
    ),
    Exercise(
        id = "u9_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 附近 哪儿有 好吃 的 饭店",
        targetPinyin = "Qǐngwèn fùjìn nǎryǒu hǎochī de fàndiàn",
        targetTranslation = "Permisi, di sekitar sini mana ada restoran enak?",
        options = listOf(
            "Permisi, di sekitar sini mana ada restoran enak?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, di sekitar sini mana ada restoran enak?",
        audioToSpeak = "请问附近哪儿有好吃的饭店。"
    ),
    Exercise(
        id = "u9_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 明天去 那儿 喝 咖啡 吧",
        targetPinyin = "Wǒmen míngtiānqù nàr hē kāfēi ba",
        targetTranslation = "Besok kita pergi minum kopi di sana yuk.",
        sentenceWithBlank = "Besok kita pergi minum kopi ________ yuk.",
        options = listOf("atas", "bawah", "di sana", "dalam"),
        correctAnswer = "di sana",
        audioToSpeak = "我们明天去那儿喝咖啡吧。"
    ),
    Exercise(
        id = "u9_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok kita pergi minum kopi di sana yuk.",
        targetHanzi = "我们 明天去 那儿 喝 咖啡 吧",
        targetPinyin = "Wǒmen míngtiānqù nàr hē kāfēi ba",
        wordChips = listOf("我们:Wǒmen", "喝:hē", "咖啡:kāfēi", "那儿:nàr", "明天去:míngtiānqù", "吧:ba"),
        correctAnswer = "我们,明天去,那儿,喝,咖啡,吧",
        illustrationRes = 0,
        audioToSpeak = "我们明天去那儿喝咖啡吧。"
    ),
    Exercise(
        id = "u9_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, di sekitar sini mana ada restoran enak?",
        targetHanzi = "请问 附近 哪儿有 好吃 的 饭店",
        targetPinyin = "Qǐngwèn fùjìn nǎryǒu hǎochī de fàndiàn",
        wordChips = listOf("附近:fùjìn", "哪儿有:nǎryǒu", "请问:Qǐngwèn", "好吃:hǎochī", "的:de", "饭店:fàndiàn"),
        correctAnswer = "请问,附近,哪儿有,好吃,的,饭店",
        audioToSpeak = "请问附近哪儿有好吃的饭店。"
    )
)
