package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 7: Tidak Boleh & Boleh
 * Kosakata: 不行 (bùxíng), 行 (xíng)
 */

val bab52Stage7Part1Exercises = listOf(
    Exercise(
        id = "u52_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "行就这么愉快决定了",
        targetPinyin = "Xíngjiù zhème yúkuài juédìng le",
        targetTranslation = "Oke, diputuskan dengan gembira begitu ya.",
        dialogueSpeakerText = "熬夜伤身体这样可不行",
        dialogueSpeakerPinyin = "Áoyèshāng shēntǐ zhèyàng kě bùxíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("愉快:yúkuài", "决定:juédìng", "行就:Xíngjiù", "了:le", "这么:zhème"),
        correctAnswer = "行就,这么,愉快,决定,了",
        audioToSpeak = "行就这么愉快决定了。"
    ),
    Exercise(
        id = "u52_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "熬夜伤身体这样可不行",
        targetPinyin = "Áoyèshāng shēntǐ zhèyàng kě bùxíng",
        targetTranslation = "Begadang merusak tubuh, begini tidak boleh ya.",
        dialogueSpeakerText = "行就这么愉快决定了",
        dialogueSpeakerPinyin = "Xíngjiù zhème yúkuài juédìng le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("身体:shēntǐ", "可:kě", "熬夜伤:Áoyèshāng", "这样:zhèyàng", "不行:bùxíng"),
        correctAnswer = "熬夜伤,身体,这样,可,不行",
        audioToSpeak = "熬夜伤身体这样可不行。"
    ),
    Exercise(
        id = "u52_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "行就这么愉快决定了",
        targetPinyin = "Xíngjiù zhème yúkuài juédìng le",
        targetTranslation = "Oke, diputuskan dengan gembira begitu ya.",
        sentenceWithBlank = "____ 这么 愉快 决定 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("行就:Xíngjiù", "了:le", "愉快:yúkuài", "决定:juédìng"),
        correctAnswer = "行就,了",
        audioToSpeak = "行就这么愉快决定了。"
    ),
    Exercise(
        id = "u52_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "熬夜伤身体这样可不行",
        targetPinyin = "Áoyèshāng shēntǐ zhèyàng kě bùxíng",
        targetTranslation = "Begadang merusak tubuh, begini tidak boleh ya.",
        sentenceWithBlank = "____ 身体 这样 可 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("熬夜伤:Áoyèshāng", "不行:bùxíng", "身体:shēntǐ", "可:kě"),
        correctAnswer = "熬夜伤,不行",
        audioToSpeak = "熬夜伤身体这样可不行。"
    ),
    Exercise(
        id = "u52_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        targetTranslation = "tidak boleh / tak bisa",
        correctAnswer = "tidak boleh / tak bisa",
        audioToSpeak = "不行",
        pictureOptions = listOf(
            PictureOption("u52_s7_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u52_s7_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u52_s7_p1_p1_1", "tidak boleh / tak bisa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u52_s7_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u52_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "xíng",
        targetTranslation = "boleh / bisa / oke",
        correctAnswer = "boleh / bisa / oke",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u52_s7_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u52_s7_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u52_s7_p1_p2_1", "boleh / bisa / oke", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u52_s7_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u52_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s7_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u52_s7_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u52_s7_p1_q3_pc1_opt2", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s7_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u52_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s7_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u52_s7_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u52_s7_p1_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u52_s7_p1_q3_pc2_opt3", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u52_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s7_p1_q3_1", "不行", "bùxíng", "tidak boleh / tak bisa"),
            MatchPairItem("u52_s7_p1_q3_2", "行", "xíng", "boleh / bisa / oke"),
            MatchPairItem("u52_s7_p1_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s7_p1_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak boleh / tak bisa",
        sentenceWithBlank = "不行 (________)",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "a", "e", "o", "d", "h", "j"),
        audioToSpeak = "不行"
    ),
    Exercise(
        id = "u52_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "boleh / bisa / oke",
        sentenceWithBlank = "行 (________)",
        targetHanzi = "行",
        targetPinyin = "xíng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "行"
    ),
    Exercise(
        id = "u52_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "行就 这么 愉快 决定 了",
        targetPinyin = "Xíngjiù zhème yúkuài juédìng le",
        targetTranslation = "Oke, diputuskan dengan gembira begitu ya.",
        options = listOf(
            "Oke, diputuskan dengan gembira begitu ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Oke, diputuskan dengan gembira begitu ya.",
        audioToSpeak = "行就这么愉快决定了。"
    ),
    Exercise(
        id = "u52_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "熬夜伤 身体 这样 可 不行",
        targetPinyin = "Áoyèshāng shēntǐ zhèyàng kě bùxíng",
        targetTranslation = "Begadang merusak tubuh, begini tidak boleh ya.",
        options = listOf(
            "Begadang merusak tubuh, begini tidak boleh ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Begadang merusak tubuh, begini tidak boleh ya.",
        audioToSpeak = "熬夜伤身体这样可不行。"
    ),
    Exercise(
        id = "u52_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "行就 这么 愉快 决定 了",
        targetPinyin = "Xíngjiù zhème yúkuài juédìng le",
        targetTranslation = "Oke, diputuskan dengan gembira begitu ya.",
        sentenceWithBlank = "Arti dari 「不行」 adalah ________.",
        options = listOf("berubah menjadi", "partikel disposisi bǎ", "oleh (penanda pasif)", "tidak boleh"),
        correctAnswer = "tidak boleh",
        audioToSpeak = "行就这么愉快决定了。"
    ),
    Exercise(
        id = "u52_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Oke, diputuskan dengan gembira begitu ya.",
        targetHanzi = "行就 这么 愉快 决定 了",
        targetPinyin = "Xíngjiù zhème yúkuài juédìng le",
        wordChips = listOf("愉快:yúkuài", "决定:juédìng", "行就:Xíngjiù", "了:le", "这么:zhème"),
        correctAnswer = "行就,这么,愉快,决定,了",
        illustrationRes = 0,
        audioToSpeak = "行就这么愉快决定了。"
    ),
    Exercise(
        id = "u52_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Begadang merusak tubuh, begini tidak boleh ya.",
        targetHanzi = "熬夜伤 身体 这样 可 不行",
        targetPinyin = "Áoyèshāng shēntǐ zhèyàng kě bùxíng",
        wordChips = listOf("身体:shēntǐ", "可:kě", "熬夜伤:Áoyèshāng", "这样:zhèyàng", "不行:bùxíng"),
        correctAnswer = "熬夜伤,身体,这样,可,不行",
        audioToSpeak = "熬夜伤身体这样可不行。"
    )
)

val bab52Stage7Part2Exercises = listOf(
    Exercise(
        id = "u52_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        targetTranslation = "tidak boleh / tak bisa",
        correctAnswer = "tidak boleh / tak bisa",
        audioToSpeak = "不行",
        pictureOptions = listOf(
            PictureOption("u52_s7_p2_p1_1", "tidak boleh / tak bisa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u52_s7_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u52_s7_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u52_s7_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u52_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "xíng",
        targetTranslation = "boleh / bisa / oke",
        correctAnswer = "boleh / bisa / oke",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u52_s7_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u52_s7_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u52_s7_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u52_s7_p2_p2_1", "boleh / bisa / oke", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u52_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s7_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u52_s7_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u52_s7_p2_q3_pc1_opt1", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s7_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u52_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s7_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u52_s7_p2_q3_pc2_opt3", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s7_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u52_s7_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u52_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s7_p2_q3_1", "不行", "bùxíng", "tidak boleh / tak bisa"),
            MatchPairItem("u52_s7_p2_q3_2", "行", "xíng", "boleh / bisa / oke"),
            MatchPairItem("u52_s7_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s7_p2_q3_4", "被", "bèi", "oleh (penanda pasif)")
        )
    ),
    Exercise(
        id = "u52_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak boleh / tak bisa",
        sentenceWithBlank = "不行 (________)",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "a", "e", "o", "d", "h", "j"),
        audioToSpeak = "不行"
    ),
    Exercise(
        id = "u52_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "boleh / bisa / oke",
        sentenceWithBlank = "行 (________)",
        targetHanzi = "行",
        targetPinyin = "xíng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "行"
    ),
    Exercise(
        id = "u52_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "光有好 想法还 不行必须 付诸实际 行动才能 见效",
        targetPinyin = "Guāngyǒuhǎo xiǎngfǎhái bùxíngbìxū fùzhūshíjì xíngdòngcáinéng jiànxiào",
        targetTranslation = "Hanya punya ide bagus saja tidak cukup, harus dijalankan nyata baru terlihat hasilnya.",
        options = listOf(
            "Hanya punya ide bagus saja tidak cukup, harus dijalankan nyata baru terlihat hasilnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hanya punya ide bagus saja tidak cukup, harus dijalankan nyata baru terlihat hasilnya.",
        audioToSpeak = "光有好想法还不行必须付诸实际行动才能见效。"
    ),
    Exercise(
        id = "u52_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天上午 十点在 咖啡馆 见面聊 方案你看 行不行",
        targetPinyin = "Míngtiānshàngwǔ shídiǎnzài kāfēiguǎn jiànmiànliáo fāngànnǐkàn xíngbùxíng",
        targetTranslation = "Besok pagi jam sepuluh bertemu di kafe membahas rencana, menurutmu oke tidak?",
        options = listOf(
            "Besok pagi jam sepuluh bertemu di kafe membahas rencana, menurutmu oke tidak?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok pagi jam sepuluh bertemu di kafe membahas rencana, menurutmu oke tidak?",
        audioToSpeak = "明天上午十点在咖啡馆见面聊方案你看行不行。"
    ),
    Exercise(
        id = "u52_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "光有好 想法还 不行必须 付诸实际 行动才能 见效",
        targetPinyin = "Guāngyǒuhǎo xiǎngfǎhái bùxíngbìxū fùzhūshíjì xíngdòngcáinéng jiànxiào",
        targetTranslation = "Hanya punya ide bagus saja tidak cukup, harus dijalankan nyata baru terlihat hasilnya.",
        sentenceWithBlank = "Arti dari 「不行」 adalah ________.",
        options = listOf("berubah menjadi", "partikel disposisi bǎ", "oleh (penanda pasif)", "tidak boleh"),
        correctAnswer = "tidak boleh",
        audioToSpeak = "光有好想法还不行必须付诸实际行动才能见效。"
    ),
    Exercise(
        id = "u52_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hanya punya ide bagus saja tidak cukup, harus dijalankan nyata baru terlihat hasilnya.",
        targetHanzi = "光有好 想法还 不行必须 付诸实际 行动才能 见效",
        targetPinyin = "Guāngyǒuhǎo xiǎngfǎhái bùxíngbìxū fùzhūshíjì xíngdòngcáinéng jiànxiào",
        wordChips = listOf("光有好:Guāngyǒuhǎo", "想法还:xiǎngfǎhái", "不行必须:bùxíngbìxū", "行动才能:xíngdòngcáinéng", "见效:jiànxiào", "付诸实际:fùzhūshíjì"),
        correctAnswer = "光有好,想法还,不行必须,付诸实际,行动才能,见效",
        illustrationRes = 0,
        audioToSpeak = "光有好想法还不行必须付诸实际行动才能见效。"
    ),
    Exercise(
        id = "u52_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok pagi jam sepuluh bertemu di kafe membahas rencana, menurutmu oke tidak?",
        targetHanzi = "明天上午 十点在 咖啡馆 见面聊 方案你看 行不行",
        targetPinyin = "Míngtiānshàngwǔ shídiǎnzài kāfēiguǎn jiànmiànliáo fāngànnǐkàn xíngbùxíng",
        wordChips = listOf("咖啡馆:kāfēiguǎn", "方案你看:fāngànnǐkàn", "十点在:shídiǎnzài", "见面聊:jiànmiànliáo", "行不行:xíngbùxíng", "明天上午:Míngtiānshàngwǔ"),
        correctAnswer = "明天上午,十点在,咖啡馆,见面聊,方案你看,行不行",
        audioToSpeak = "明天上午十点在咖啡馆见面聊方案你看行不行。"
    )
)
