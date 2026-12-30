package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 6: Tiba-tiba, Bersedia & Sulit
 * Kosakata: 突然 (tūrán), 愿意 (yuànyì), 难 (nán)
 */

val bab51Stage6Part1Exercises = listOf(
    Exercise(
        id = "u51_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面突然下起了大雨",
        targetPinyin = "Wàimiàn tūrán xiàqǐ le dàyǔ",
        targetTranslation = "Di luar tiba-tiba turun hujan deras.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("外面:Wàimiàn", "下起:xiàqǐ", "了:le", "大雨:dàyǔ", "突然:tūrán"),
        correctAnswer = "外面,突然,下起,了,大雨",
        audioToSpeak = "外面突然下起了大雨。"
    ),
    Exercise(
        id = "u51_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很愿意帮你这个忙",
        targetPinyin = "Wǒhěn yuànyì bāngnǐ zhègè máng",
        targetTranslation = "Saya sangat bersedia membantumu dalam hal ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("忙:máng", "愿意:yuànyì", "这个:zhègè", "我很:Wǒhěn", "帮你:bāngnǐ"),
        correctAnswer = "我很,愿意,帮你,这个,忙",
        audioToSpeak = "我很愿意帮你这个忙。"
    ),
    Exercise(
        id = "u51_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面突然下起了大雨",
        targetPinyin = "Wàimiàn tūrán xiàqǐ le dàyǔ",
        targetTranslation = "Di luar tiba-tiba turun hujan deras.",
        sentenceWithBlank = "____ 突然 下起 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "大雨:dàyǔ", "下起:xiàqǐ", "了:le"),
        correctAnswer = "外面,大雨",
        audioToSpeak = "外面突然下起了大雨。"
    ),
    Exercise(
        id = "u51_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很愿意帮你这个忙",
        targetPinyin = "Wǒhěn yuànyì bāngnǐ zhègè máng",
        targetTranslation = "Saya sangat bersedia membantumu dalam hal ini.",
        sentenceWithBlank = "____ 愿意 帮你 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我很:Wǒhěn", "忙:máng", "愿意:yuànyì", "这个:zhègè"),
        correctAnswer = "我很,忙",
        audioToSpeak = "我很愿意帮你这个忙。"
    ),
    Exercise(
        id = "u51_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突然",
        targetPinyin = "tūrán",
        targetTranslation = "tiba-tiba",
        correctAnswer = "tiba-tiba",
        audioToSpeak = "突然",
        pictureOptions = listOf(
            PictureOption("u51_s6_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u51_s6_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u51_s6_p1_p1_1", "tiba-tiba", "", R.drawable.art_emotion_surprise, true),
            PictureOption("u51_s6_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u51_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        targetTranslation = "bersedia / rela",
        correctAnswer = "bersedia / rela",
        audioToSpeak = "愿意",
        pictureOptions = listOf(
            PictureOption("u51_s6_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u51_s6_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u51_s6_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u51_s6_p1_p2_1", "bersedia / rela", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u51_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s6_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u51_s6_p1_q3_pc1_opt2", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s6_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u51_s6_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u51_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s6_p1_q3_pc2_opt1", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s6_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u51_s6_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u51_s6_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u51_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s6_p1_q3_1", "突然", "tūrán", "tiba-tiba"),
            MatchPairItem("u51_s6_p1_q3_2", "愿意", "yuànyì", "bersedia / rela"),
            MatchPairItem("u51_s6_p1_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s6_p1_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba-tiba",
        sentenceWithBlank = "突然 (________)",
        targetHanzi = "突然",
        targetPinyin = "tūrán",
        correctAnswer = "turan",
        keyboardKeys = listOf("t", "u", "r", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "突然"
    ),
    Exercise(
        id = "u51_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersedia / rela",
        sentenceWithBlank = "愿意 (________)",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        correctAnswer = "yuanyi",
        keyboardKeys = listOf("y", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "愿意"
    ),
    Exercise(
        id = "u51_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 突然 下起 了 大雨",
        targetPinyin = "Wàimiàn tūrán xiàqǐ le dàyǔ",
        targetTranslation = "Di luar tiba-tiba turun hujan deras.",
        options = listOf(
            "Di luar tiba-tiba turun hujan deras.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar tiba-tiba turun hujan deras.",
        audioToSpeak = "外面突然下起了大雨。"
    ),
    Exercise(
        id = "u51_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我很 愿意 帮你 这个 忙",
        targetPinyin = "Wǒhěn yuànyì bāngnǐ zhègè máng",
        targetTranslation = "Saya sangat bersedia membantumu dalam hal ini.",
        options = listOf(
            "Saya sangat bersedia membantumu dalam hal ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat bersedia membantumu dalam hal ini.",
        audioToSpeak = "我很愿意帮你这个忙。"
    ),
    Exercise(
        id = "u51_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 突然 下起 了 大雨",
        targetPinyin = "Wàimiàn tūrán xiàqǐ le dàyǔ",
        targetTranslation = "Di luar tiba-tiba turun hujan deras.",
        sentenceWithBlank = "Di luar ________ turun hujan deras.",
        options = listOf("marah", "gembira", "sedih", "tiba-tiba"),
        correctAnswer = "tiba-tiba",
        audioToSpeak = "外面突然下起了大雨。"
    ),
    Exercise(
        id = "u51_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar tiba-tiba turun hujan deras.",
        targetHanzi = "外面 突然 下起 了 大雨",
        targetPinyin = "Wàimiàn tūrán xiàqǐ le dàyǔ",
        wordChips = listOf("外面:Wàimiàn", "下起:xiàqǐ", "了:le", "大雨:dàyǔ", "突然:tūrán"),
        correctAnswer = "外面,突然,下起,了,大雨",
        illustrationRes = 0,
        audioToSpeak = "外面突然下起了大雨。"
    ),
    Exercise(
        id = "u51_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sangat bersedia membantumu dalam hal ini.",
        targetHanzi = "我很 愿意 帮你 这个 忙",
        targetPinyin = "Wǒhěn yuànyì bāngnǐ zhègè máng",
        wordChips = listOf("忙:máng", "愿意:yuànyì", "这个:zhègè", "我很:Wǒhěn", "帮你:bāngnǐ"),
        correctAnswer = "我很,愿意,帮你,这个,忙",
        audioToSpeak = "我很愿意帮你这个忙。"
    )
)

val bab51Stage6Part2Exercises = listOf(
    Exercise(
        id = "u51_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        targetTranslation = "bersedia / rela",
        correctAnswer = "bersedia / rela",
        audioToSpeak = "愿意",
        pictureOptions = listOf(
            PictureOption("u51_s6_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u51_s6_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u51_s6_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u51_s6_p2_p1_1", "bersedia / rela", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u51_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难",
        targetPinyin = "nán",
        targetTranslation = "sulit / sukar",
        correctAnswer = "sulit / sukar",
        audioToSpeak = "难",
        pictureOptions = listOf(
            PictureOption("u51_s6_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u51_s6_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u51_s6_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s6_p2_p2_1", "sulit / sukar", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u51_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s6_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u51_s6_p2_q3_pc1_opt1", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s6_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u51_s6_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u51_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s6_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s6_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u51_s6_p2_q3_pc2_opt1", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s6_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u51_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s6_p2_q3_1", "愿意", "yuànyì", "bersedia / rela"),
            MatchPairItem("u51_s6_p2_q3_2", "难", "nán", "sulit / sukar"),
            MatchPairItem("u51_s6_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s6_p2_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersedia / rela",
        sentenceWithBlank = "愿意 (________)",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        correctAnswer = "yuanyi",
        keyboardKeys = listOf("y", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "愿意"
    ),
    Exercise(
        id = "u51_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sulit / sukar",
        sentenceWithBlank = "难 (________)",
        targetHanzi = "难",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "难"
    ),
    Exercise(
        id = "u51_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这门课程 刚开始 学有点 难但掌握 规律后就 顺手多了",
        targetPinyin = "Zhèménkèchéng gāngkāishǐ xuéyǒudiǎn nándànzhǎngwò guīlǜhòujiù shùnshǒuduōle",
        targetTranslation = "Mata kuliah ini awalnya agak sulit, namun setelah paham polanya jadi jauh lebih lancar.",
        options = listOf(
            "Mata kuliah ini awalnya agak sulit, namun setelah paham polanya jadi jauh lebih lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mata kuliah ini awalnya agak sulit, namun setelah paham polanya jadi jauh lebih lancar.",
        audioToSpeak = "这门课程刚开始学有点难但掌握规律后就顺手多了。"
    ),
    Exercise(
        id = "u51_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论遇到 什么 困难他 总是乐于 助人愿意 伸出援手",
        targetPinyin = "Wúlùnyùdào shénme kùnnantā zǒngshìlèyú zhùrényuànyì shēnchūyuánshǒu",
        targetTranslation = "Kesulitan apa pun yang ada, ia selalu senang menolong dan bersedia mengulurkan tangan.",
        options = listOf(
            "Kesulitan apa pun yang ada, ia selalu senang menolong dan bersedia mengulurkan tangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kesulitan apa pun yang ada, ia selalu senang menolong dan bersedia mengulurkan tangan.",
        audioToSpeak = "无论遇到什么困难他总是乐于助人愿意伸出援手。"
    ),
    Exercise(
        id = "u51_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这门课程 刚开始 学有点 难但掌握 规律后就 顺手多了",
        targetPinyin = "Zhèménkèchéng gāngkāishǐ xuéyǒudiǎn nándànzhǎngwò guīlǜhòujiù shùnshǒuduōle",
        targetTranslation = "Mata kuliah ini awalnya agak sulit, namun setelah paham polanya jadi jauh lebih lancar.",
        sentenceWithBlank = "Arti dari 「愿意」 adalah ________.",
        options = listOf("bersedia", "sedih", "gembira", "marah"),
        correctAnswer = "bersedia",
        audioToSpeak = "这门课程刚开始学有点难但掌握规律后就顺手多了。"
    ),
    Exercise(
        id = "u51_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mata kuliah ini awalnya agak sulit, namun setelah paham polanya jadi jauh lebih lancar.",
        targetHanzi = "这门课程 刚开始 学有点 难但掌握 规律后就 顺手多了",
        targetPinyin = "Zhèménkèchéng gāngkāishǐ xuéyǒudiǎn nándànzhǎngwò guīlǜhòujiù shùnshǒuduōle",
        wordChips = listOf("难但掌握:nándànzhǎngwò", "这门课程:Zhèménkèchéng", "刚开始:gāngkāishǐ", "顺手多了:shùnshǒuduōle", "学有点:xuéyǒudiǎn", "规律后就:guīlǜhòujiù"),
        correctAnswer = "这门课程,刚开始,学有点,难但掌握,规律后就,顺手多了",
        illustrationRes = 0,
        audioToSpeak = "这门课程刚开始学有点难但掌握规律后就顺手多了。"
    ),
    Exercise(
        id = "u51_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kesulitan apa pun yang ada, ia selalu senang menolong dan bersedia mengulurkan tangan.",
        targetHanzi = "无论遇到 什么 困难他 总是乐于 助人愿意 伸出援手",
        targetPinyin = "Wúlùnyùdào shénme kùnnantā zǒngshìlèyú zhùrényuànyì shēnchūyuánshǒu",
        wordChips = listOf("总是乐于:zǒngshìlèyú", "无论遇到:Wúlùnyùdào", "助人愿意:zhùrényuànyì", "伸出援手:shēnchūyuánshǒu", "什么:shénme", "困难他:kùnnantā"),
        correctAnswer = "无论遇到,什么,困难他,总是乐于,助人愿意,伸出援手",
        audioToSpeak = "无论遇到什么困难他总是乐于助人愿意伸出援手。"
    )
)
