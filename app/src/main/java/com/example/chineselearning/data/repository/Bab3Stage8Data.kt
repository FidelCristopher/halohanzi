package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 8: Usia & Tahun Ini
 * Kosakata: 岁 (suì), 今年 (jīnnián)
 */

val bab3Stage8Part1Exercises = listOf(
    Exercise(
        id = "u3_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹今年八岁",
        targetPinyin = "Mèimei jīnnián bā suì",
        targetTranslation = "Adik perempuan tahun ini delapan tahun.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今年:jīnnián", "妹妹:Mèimei", "岁:suì", "八:bā"),
        correctAnswer = "妹妹,今年,八,岁",
        audioToSpeak = "妹妹今年八岁。"
    ),
    Exercise(
        id = "u3_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年我二十岁",
        targetPinyin = "Jīnnián wǒ èrshí suì",
        targetTranslation = "Tahun ini saya berumur dua puluh tahun.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("岁:suì", "二十:èrshí", "今年:Jīnnián", "我:wǒ"),
        correctAnswer = "今年,我,二十,岁",
        audioToSpeak = "今年我二十岁。"
    ),
    Exercise(
        id = "u3_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹今年八岁",
        targetPinyin = "Mèimei jīnnián bā suì",
        targetTranslation = "Adik perempuan tahun ini delapan tahun.",
        sentenceWithBlank = "____ 今年 八 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "岁:suì", "今年:jīnnián", "八:bā"),
        correctAnswer = "妹妹,岁",
        audioToSpeak = "妹妹今年八岁。"
    ),
    Exercise(
        id = "u3_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年我二十岁",
        targetPinyin = "Jīnnián wǒ èrshí suì",
        targetTranslation = "Tahun ini saya berumur dua puluh tahun.",
        sentenceWithBlank = "____ 我 二十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "岁:suì", "二十:èrshí", "我:wǒ"),
        correctAnswer = "今年,岁",
        audioToSpeak = "今年我二十岁。"
    ),
    Exercise(
        id = "u3_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁",
        targetPinyin = "suì",
        targetTranslation = "tahun (usia)",
        correctAnswer = "tahun (usia)",
        audioToSpeak = "岁",
        pictureOptions = listOf(
            PictureOption("u3_s8_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u3_s8_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u3_s8_p1_p1_1", "tahun (usia)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u3_s8_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u3_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        targetTranslation = "tahun ini",
        correctAnswer = "tahun ini",
        audioToSpeak = "今年",
        pictureOptions = listOf(
            PictureOption("u3_s8_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u3_s8_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u3_s8_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s8_p1_p2_1", "tahun ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u3_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s8_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u3_s8_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u3_s8_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u3_s8_p1_q3_pc1_opt2", "satu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s8_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s8_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u3_s8_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u3_s8_p1_q3_pc2_opt4", "dua", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s8_p1_q3_1", "岁", "suì", "tahun (usia)"),
            MatchPairItem("u3_s8_p1_q3_2", "今年", "jīnnián", "tahun ini"),
            MatchPairItem("u3_s8_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s8_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun (usia)",
        sentenceWithBlank = "岁 (________)",
        targetHanzi = "岁",
        targetPinyin = "suì",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "岁"
    ),
    Exercise(
        id = "u3_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun ini",
        sentenceWithBlank = "今年 (________)",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        correctAnswer = "jinnian",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "今年"
    ),
    Exercise(
        id = "u3_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 今年 八 岁",
        targetPinyin = "Mèimei jīnnián bā suì",
        targetTranslation = "Adik perempuan tahun ini delapan tahun.",
        options = listOf(
            "Adik perempuan tahun ini delapan tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan tahun ini delapan tahun.",
        audioToSpeak = "妹妹今年八岁。"
    ),
    Exercise(
        id = "u3_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 我 二十 岁",
        targetPinyin = "Jīnnián wǒ èrshí suì",
        targetTranslation = "Tahun ini saya berumur dua puluh tahun.",
        options = listOf(
            "Tahun ini saya berumur dua puluh tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tahun ini saya berumur dua puluh tahun.",
        audioToSpeak = "今年我二十岁。"
    ),
    Exercise(
        id = "u3_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 今年 八 岁",
        targetPinyin = "Mèimei jīnnián bā suì",
        targetTranslation = "Adik perempuan tahun ini delapan tahun.",
        sentenceWithBlank = "Adik perempuan ________ ini delapan tahun.",
        options = listOf("tahun (usia)", "dua", "tiga", "satu"),
        correctAnswer = "tahun (usia)",
        audioToSpeak = "妹妹今年八岁。"
    ),
    Exercise(
        id = "u3_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan tahun ini delapan tahun.",
        targetHanzi = "妹妹 今年 八 岁",
        targetPinyin = "Mèimei jīnnián bā suì",
        wordChips = listOf("今年:jīnnián", "妹妹:Mèimei", "岁:suì", "八:bā"),
        correctAnswer = "妹妹,今年,八,岁",
        illustrationRes = 0,
        audioToSpeak = "妹妹今年八岁。"
    ),
    Exercise(
        id = "u3_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tahun ini saya berumur dua puluh tahun.",
        targetHanzi = "今年 我 二十 岁",
        targetPinyin = "Jīnnián wǒ èrshí suì",
        wordChips = listOf("岁:suì", "二十:èrshí", "今年:Jīnnián", "我:wǒ"),
        correctAnswer = "今年,我,二十,岁",
        audioToSpeak = "今年我二十岁。"
    )
)

val bab3Stage8Part2Exercises = listOf(
    Exercise(
        id = "u3_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁",
        targetPinyin = "suì",
        targetTranslation = "tahun (usia)",
        correctAnswer = "tahun (usia)",
        audioToSpeak = "岁",
        pictureOptions = listOf(
            PictureOption("u3_s8_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u3_s8_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u3_s8_p2_p1_1", "tahun (usia)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u3_s8_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u3_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        targetTranslation = "tahun ini",
        correctAnswer = "tahun ini",
        audioToSpeak = "今年",
        pictureOptions = listOf(
            PictureOption("u3_s8_p2_p2_1", "tahun ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u3_s8_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u3_s8_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u3_s8_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u3_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s8_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s8_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u3_s8_p2_q3_pc1_opt4", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s8_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u3_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s8_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u3_s8_p2_q3_pc2_opt3", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s8_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u3_s8_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u3_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s8_p2_q3_1", "岁", "suì", "tahun (usia)"),
            MatchPairItem("u3_s8_p2_q3_2", "今年", "jīnnián", "tahun ini"),
            MatchPairItem("u3_s8_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s8_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun (usia)",
        sentenceWithBlank = "岁 (________)",
        targetHanzi = "岁",
        targetPinyin = "suì",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "岁"
    ),
    Exercise(
        id = "u3_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun ini",
        sentenceWithBlank = "今年 (________)",
        targetHanzi = "今年",
        targetPinyin = "jīnnián",
        correctAnswer = "jinnian",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "今年"
    ),
    Exercise(
        id = "u3_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 你 儿子 今年 几岁 了",
        targetPinyin = "Qǐngwèn nǐ érzi jīnnián jǐsuì le",
        targetTranslation = "Permisi, anak laki-lakimu tahun ini umur berapa?",
        options = listOf(
            "Permisi, anak laki-lakimu tahun ini umur berapa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, anak laki-lakimu tahun ini umur berapa?",
        audioToSpeak = "请问你儿子今年几岁了。"
    ),
    Exercise(
        id = "u3_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 今年 七十 岁 身体 很好",
        targetPinyin = "Nǎinai jīnnián qīshí suì shēntǐ hěnhǎo",
        targetTranslation = "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat.",
        options = listOf(
            "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat.",
        audioToSpeak = "奶奶今年七十岁身体很好。"
    ),
    Exercise(
        id = "u3_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 你 儿子 今年 几岁 了",
        targetPinyin = "Qǐngwèn nǐ érzi jīnnián jǐsuì le",
        targetTranslation = "Permisi, anak laki-lakimu tahun ini umur berapa?",
        sentenceWithBlank = "Permisi, anak laki-lakimu ________ ini umur berapa?",
        options = listOf("tiga", "tahun (usia)", "satu", "dua"),
        correctAnswer = "tahun (usia)",
        audioToSpeak = "请问你儿子今年几岁了。"
    ),
    Exercise(
        id = "u3_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, anak laki-lakimu tahun ini umur berapa?",
        targetHanzi = "请问 你 儿子 今年 几岁 了",
        targetPinyin = "Qǐngwèn nǐ érzi jīnnián jǐsuì le",
        wordChips = listOf("儿子:érzi", "几岁:jǐsuì", "请问:Qǐngwèn", "你:nǐ", "了:le", "今年:jīnnián"),
        correctAnswer = "请问,你,儿子,今年,几岁,了",
        illustrationRes = 0,
        audioToSpeak = "请问你儿子今年几岁了。"
    ),
    Exercise(
        id = "u3_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Nenek tahun ini tujuh puluh tahun dan tubuhnya sangat sehat.",
        targetHanzi = "奶奶 今年 七十 岁 身体 很好",
        targetPinyin = "Nǎinai jīnnián qīshí suì shēntǐ hěnhǎo",
        wordChips = listOf("身体:shēntǐ", "很好:hěnhǎo", "七十:qīshí", "今年:jīnnián", "奶奶:Nǎinai", "岁:suì"),
        correctAnswer = "奶奶,今年,七十,岁,身体,很好",
        audioToSpeak = "奶奶今年七十岁身体很好。"
    )
)
