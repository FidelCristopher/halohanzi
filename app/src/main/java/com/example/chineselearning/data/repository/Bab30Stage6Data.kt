package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 30 - Stage 6: Selesai & Bersama-sama
 * Kosakata: 完 (wán), 一起 (yìqǐ)
 */

val bab30Stage6Part1Exercises = listOf(
    Exercise(
        id = "u30_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "作业已经写完了",
        targetPinyin = "Zuòyè yǐjīng xiě wán le",
        targetTranslation = "PR-nya sudah selesai ditulis.",
        dialogueSpeakerText = "我们一起学中文吧",
        dialogueSpeakerPinyin = "Wǒmen yìqǐ xué Zhōngwén ba",
        dialogueBlankIsFirst = true,
        wordChips = listOf("作业:Zuòyè", "完:wán", "了:le", "已经:yǐjīng", "写:xiě"),
        correctAnswer = "作业,已经,写,完,了",
        audioToSpeak = "作业已经写完了。"
    ),
    Exercise(
        id = "u30_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起学中文吧",
        targetPinyin = "Wǒmen yìqǐ xué Zhōngwén ba",
        targetTranslation = "Yuk kita belajar Mandarin bersama.",
        dialogueSpeakerText = "作业已经写完了",
        dialogueSpeakerPinyin = "Zuòyè yǐjīng xiě wán le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "学:xué", "中文:Zhōngwén", "一起:yìqǐ", "吧:ba"),
        correctAnswer = "我们,一起,学,中文,吧",
        audioToSpeak = "我们一起学中文吧。"
    ),
    Exercise(
        id = "u30_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "作业已经写完了",
        targetPinyin = "Zuòyè yǐjīng xiě wán le",
        targetTranslation = "PR-nya sudah selesai ditulis.",
        sentenceWithBlank = "____ 已经 写 完 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("作业:Zuòyè", "了:le", "完:wán", "已经:yǐjīng"),
        correctAnswer = "作业,了",
        audioToSpeak = "作业已经写完了。"
    ),
    Exercise(
        id = "u30_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起学中文吧",
        targetPinyin = "Wǒmen yìqǐ xué Zhōngwén ba",
        targetTranslation = "Yuk kita belajar Mandarin bersama.",
        sentenceWithBlank = "____ 一起 学 中文 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧:ba", "学:xué", "中文:Zhōngwén"),
        correctAnswer = "我们,吧",
        audioToSpeak = "我们一起学中文吧。"
    ),
    Exercise(
        id = "u30_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完",
        targetPinyin = "wán",
        targetTranslation = "selesai",
        correctAnswer = "selesai",
        audioToSpeak = "完",
        pictureOptions = listOf(
            PictureOption("u30_s6_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u30_s6_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u30_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u30_s6_p1_p1_1", "selesai", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u30_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一起",
        targetPinyin = "yìqǐ",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一起",
        pictureOptions = listOf(
            PictureOption("u30_s6_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u30_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u30_s6_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u30_s6_p1_p2_1", "bersama-sama", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u30_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s6_p1_q3_pc1_opt1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s6_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u30_s6_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u30_s6_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u30_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s6_p1_q3_pc2_opt3", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s6_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u30_s6_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u30_s6_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u30_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s6_p1_q3_1", "完", "wán", "selesai"),
            MatchPairItem("u30_s6_p1_q3_2", "一起", "yìqǐ", "bersama-sama"),
            MatchPairItem("u30_s6_p1_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s6_p1_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selesai",
        sentenceWithBlank = "完 (________)",
        targetHanzi = "完",
        targetPinyin = "wán",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "完"
    ),
    Exercise(
        id = "u30_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama-sama",
        sentenceWithBlank = "一起 (________)",
        targetHanzi = "一起",
        targetPinyin = "yìqǐ",
        correctAnswer = "yiqi",
        keyboardKeys = listOf("y", "i", "q", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一起"
    ),
    Exercise(
        id = "u30_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作业 已经 写 完 了",
        targetPinyin = "Zuòyè yǐjīng xiě wán le",
        targetTranslation = "PR-nya sudah selesai ditulis.",
        options = listOf(
            "PR-nya sudah selesai ditulis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "PR-nya sudah selesai ditulis.",
        audioToSpeak = "作业已经写完了。"
    ),
    Exercise(
        id = "u30_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 学 中文 吧",
        targetPinyin = "Wǒmen yìqǐ xué Zhōngwén ba",
        targetTranslation = "Yuk kita belajar Mandarin bersama.",
        options = listOf(
            "Yuk kita belajar Mandarin bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Yuk kita belajar Mandarin bersama.",
        audioToSpeak = "我们一起学中文吧。"
    ),
    Exercise(
        id = "u30_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "作业 已经 写 完 了",
        targetPinyin = "Zuòyè yǐjīng xiě wán le",
        targetTranslation = "PR-nya sudah selesai ditulis.",
        sentenceWithBlank = "PR-nya sudah ________ ditulis.",
        options = listOf("sepuluh ribu", "pekan", "selesai", "mal"),
        correctAnswer = "selesai",
        audioToSpeak = "作业已经写完了。"
    ),
    Exercise(
        id = "u30_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "PR-nya sudah selesai ditulis.",
        targetHanzi = "作业 已经 写 完 了",
        targetPinyin = "Zuòyè yǐjīng xiě wán le",
        wordChips = listOf("作业:Zuòyè", "完:wán", "了:le", "已经:yǐjīng", "写:xiě"),
        correctAnswer = "作业,已经,写,完,了",
        illustrationRes = 0,
        audioToSpeak = "作业已经写完了。"
    ),
    Exercise(
        id = "u30_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Yuk kita belajar Mandarin bersama.",
        targetHanzi = "我们 一起 学 中文 吧",
        targetPinyin = "Wǒmen yìqǐ xué Zhōngwén ba",
        wordChips = listOf("我们:Wǒmen", "学:xué", "中文:Zhōngwén", "一起:yìqǐ", "吧:ba"),
        correctAnswer = "我们,一起,学,中文,吧",
        audioToSpeak = "我们一起学中文吧。"
    )
)

val bab30Stage6Part2Exercises = listOf(
    Exercise(
        id = "u30_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完",
        targetPinyin = "wán",
        targetTranslation = "selesai",
        correctAnswer = "selesai",
        audioToSpeak = "完",
        pictureOptions = listOf(
            PictureOption("u30_s6_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u30_s6_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u30_s6_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u30_s6_p2_p1_1", "selesai", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u30_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一起",
        targetPinyin = "yìqǐ",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一起",
        pictureOptions = listOf(
            PictureOption("u30_s6_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u30_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u30_s6_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u30_s6_p2_p2_1", "bersama-sama", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u30_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s6_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u30_s6_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u30_s6_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u30_s6_p2_q3_pc1_opt3", "sepuluh ribu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u30_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s6_p2_q3_pc2_opt4", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s6_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u30_s6_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u30_s6_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u30_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s6_p2_q3_1", "完", "wán", "selesai"),
            MatchPairItem("u30_s6_p2_q3_2", "一起", "yìqǐ", "bersama-sama"),
            MatchPairItem("u30_s6_p2_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s6_p2_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selesai",
        sentenceWithBlank = "完 (________)",
        targetHanzi = "完",
        targetPinyin = "wán",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "完"
    ),
    Exercise(
        id = "u30_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama-sama",
        sentenceWithBlank = "一起 (________)",
        targetHanzi = "一起",
        targetPinyin = "yìqǐ",
        correctAnswer = "yiqi",
        keyboardKeys = listOf("y", "i", "q", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一起"
    ),
    Exercise(
        id = "u30_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做完 作业 记得 整理好 自己的 书桌",
        targetPinyin = "Zuòwán zuòyè jìde zhěnglǐhǎo zìjǐde shūzhuō",
        targetTranslation = "Selesai mengerjakan PR ingat rapikan meja belajar sendiri.",
        options = listOf(
            "Selesai mengerjakan PR ingat rapikan meja belajar sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selesai mengerjakan PR ingat rapikan meja belajar sendiri.",
        audioToSpeak = "做完作业记得整理好自己的书桌。"
    ),
    Exercise(
        id = "u30_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家一起 努力恭喜 顺利 完成 HSK 二级",
        targetPinyin = "Dàjiāyìqǐ nǔlìgōngxǐ shùnlì wánchéng HSK èrjí",
        targetTranslation = "Berjuang bersama, selamat menuntaskan HSK 2 dengan lancar!",
        options = listOf(
            "Berjuang bersama, selamat menuntaskan HSK 2 dengan lancar!",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berjuang bersama, selamat menuntaskan HSK 2 dengan lancar!",
        audioToSpeak = "大家一起努力恭喜顺利完成HSK二级。"
    ),
    Exercise(
        id = "u30_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "做完 作业 记得 整理好 自己的 书桌",
        targetPinyin = "Zuòwán zuòyè jìde zhěnglǐhǎo zìjǐde shūzhuō",
        targetTranslation = "Selesai mengerjakan PR ingat rapikan meja belajar sendiri.",
        sentenceWithBlank = "________ mengerjakan PR ingat rapikan meja belajar sendiri.",
        options = listOf("pekan", "mal", "sepuluh ribu", "selesai"),
        correctAnswer = "selesai",
        audioToSpeak = "做完作业记得整理好自己的书桌。"
    ),
    Exercise(
        id = "u30_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai mengerjakan PR ingat rapikan meja belajar sendiri.",
        targetHanzi = "做完 作业 记得 整理好 自己的 书桌",
        targetPinyin = "Zuòwán zuòyè jìde zhěnglǐhǎo zìjǐde shūzhuō",
        wordChips = listOf("作业:zuòyè", "做完:Zuòwán", "整理好:zhěnglǐhǎo", "书桌:shūzhuō", "自己的:zìjǐde", "记得:jìde"),
        correctAnswer = "做完,作业,记得,整理好,自己的,书桌",
        illustrationRes = 0,
        audioToSpeak = "做完作业记得整理好自己的书桌。"
    ),
    Exercise(
        id = "u30_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berjuang bersama, selamat menuntaskan HSK 2 dengan lancar!",
        targetHanzi = "大家一起 努力恭喜 顺利 完成 HSK 二级",
        targetPinyin = "Dàjiāyìqǐ nǔlìgōngxǐ shùnlì wánchéng HSK èrjí",
        wordChips = listOf("顺利:shùnlì", "完成:wánchéng", "HSK:HSK", "努力恭喜:nǔlìgōngxǐ", "大家一起:Dàjiāyìqǐ", "二级:èrjí"),
        correctAnswer = "大家一起,努力恭喜,顺利,完成,HSK,二级",
        audioToSpeak = "大家一起努力恭喜顺利完成HSK二级。"
    )
)
