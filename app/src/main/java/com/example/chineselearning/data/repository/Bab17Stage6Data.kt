package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 6: Marga & Nama Lengkap
 * Kosakata: 姓 (xìng), 姓名 (xìngmíng)
 */

val bab17Stage6Part1Exercises = listOf(
    Exercise(
        id = "u17_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问您贵姓",
        targetPinyin = "Qǐngwèn nín guì xìng",
        targetTranslation = "Permisi, marga Anda apa?",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("贵:guì", "请问:Qǐngwèn", "姓:xìng", "您:nín"),
        correctAnswer = "请问,您,贵,姓",
        audioToSpeak = "请问您贵姓。"
    ),
    Exercise(
        id = "u17_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写您的姓名",
        targetPinyin = "Qǐng xiě nínde xìngmíng",
        targetTranslation = "Silakan tulis nama lengkap Anda.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "您的:nínde", "写:xiě", "姓名:xìngmíng"),
        correctAnswer = "请,写,您的,姓名",
        audioToSpeak = "请写您的姓名。"
    ),
    Exercise(
        id = "u17_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问您贵姓",
        targetPinyin = "Qǐngwèn nín guì xìng",
        targetTranslation = "Permisi, marga Anda apa?",
        sentenceWithBlank = "____ 您 贵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "姓:xìng", "贵:guì", "您:nín"),
        correctAnswer = "请问,姓",
        audioToSpeak = "请问您贵姓。"
    ),
    Exercise(
        id = "u17_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写您的姓名",
        targetPinyin = "Qǐng xiě nínde xìngmíng",
        targetTranslation = "Silakan tulis nama lengkap Anda.",
        sentenceWithBlank = "____ 写 您的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "姓名:xìngmíng", "您的:nínde", "写:xiě"),
        correctAnswer = "请,姓名",
        audioToSpeak = "请写您的姓名。"
    ),
    Exercise(
        id = "u17_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姓",
        targetPinyin = "xìng",
        targetTranslation = "bermarga",
        correctAnswer = "bermarga",
        audioToSpeak = "姓",
        pictureOptions = listOf(
            PictureOption("u17_s6_p1_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u17_s6_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u17_s6_p1_p1_1", "bermarga", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u17_s6_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u17_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姓名",
        targetPinyin = "xìngmíng",
        targetTranslation = "nama lengkap",
        correctAnswer = "nama lengkap",
        audioToSpeak = "姓名",
        pictureOptions = listOf(
            PictureOption("u17_s6_p1_p2_1", "nama lengkap", "", R.drawable.art_work_clipboard, true),
            PictureOption("u17_s6_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u17_s6_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u17_s6_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u17_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s6_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u17_s6_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u17_s6_p1_q3_pc1_opt4", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s6_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u17_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s6_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u17_s6_p1_q3_pc2_opt4", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s6_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u17_s6_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u17_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s6_p1_q3_1", "姓", "xìng", "bermarga"),
            MatchPairItem("u17_s6_p1_q3_2", "姓名", "xìngmíng", "nama lengkap"),
            MatchPairItem("u17_s6_p1_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s6_p1_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermarga",
        sentenceWithBlank = "姓 (________)",
        targetHanzi = "姓",
        targetPinyin = "xìng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "姓"
    ),
    Exercise(
        id = "u17_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nama lengkap",
        sentenceWithBlank = "姓名 (________)",
        targetHanzi = "姓名",
        targetPinyin = "xìngmíng",
        correctAnswer = "xingming",
        keyboardKeys = listOf("x", "i", "n", "g", "m", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "姓名"
    ),
    Exercise(
        id = "u17_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 您 贵 姓",
        targetPinyin = "Qǐngwèn nín guì xìng",
        targetTranslation = "Permisi, marga Anda apa?",
        options = listOf(
            "Permisi, marga Anda apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, marga Anda apa?",
        audioToSpeak = "请问您贵姓。"
    ),
    Exercise(
        id = "u17_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 写 您的 姓名",
        targetPinyin = "Qǐng xiě nínde xìngmíng",
        targetTranslation = "Silakan tulis nama lengkap Anda.",
        options = listOf(
            "Silakan tulis nama lengkap Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan tulis nama lengkap Anda.",
        audioToSpeak = "请写您的姓名。"
    ),
    Exercise(
        id = "u17_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 您 贵 姓",
        targetPinyin = "Qǐngwèn nín guì xìng",
        targetTranslation = "Permisi, marga Anda apa?",
        sentenceWithBlank = "Arti dari 「姓」 adalah ________.",
        options = listOf("nenek", "suami", "bermarga", "kakek"),
        correctAnswer = "bermarga",
        audioToSpeak = "请问您贵姓。"
    ),
    Exercise(
        id = "u17_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, marga Anda apa?",
        targetHanzi = "请问 您 贵 姓",
        targetPinyin = "Qǐngwèn nín guì xìng",
        wordChips = listOf("贵:guì", "请问:Qǐngwèn", "姓:xìng", "您:nín"),
        correctAnswer = "请问,您,贵,姓",
        illustrationRes = 0,
        audioToSpeak = "请问您贵姓。"
    ),
    Exercise(
        id = "u17_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan tulis nama lengkap Anda.",
        targetHanzi = "请 写 您的 姓名",
        targetPinyin = "Qǐng xiě nínde xìngmíng",
        wordChips = listOf("请:Qǐng", "您的:nínde", "写:xiě", "姓名:xìngmíng"),
        correctAnswer = "请,写,您的,姓名",
        audioToSpeak = "请写您的姓名。"
    )
)

val bab17Stage6Part2Exercises = listOf(
    Exercise(
        id = "u17_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姓",
        targetPinyin = "xìng",
        targetTranslation = "bermarga",
        correctAnswer = "bermarga",
        audioToSpeak = "姓",
        pictureOptions = listOf(
            PictureOption("u17_s6_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u17_s6_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u17_s6_p2_p1_1", "bermarga", "", R.drawable.art_edu_study, true),
            PictureOption("u17_s6_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u17_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姓名",
        targetPinyin = "xìngmíng",
        targetTranslation = "nama lengkap",
        correctAnswer = "nama lengkap",
        audioToSpeak = "姓名",
        pictureOptions = listOf(
            PictureOption("u17_s6_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u17_s6_p2_p2_1", "nama lengkap", "", R.drawable.art_work_clipboard, true),
            PictureOption("u17_s6_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u17_s6_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u17_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s6_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u17_s6_p2_q3_pc1_opt4", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s6_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u17_s6_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u17_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s6_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u17_s6_p2_q3_pc2_opt2", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s6_p2_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u17_s6_p2_q3_pc2_opt4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u17_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s6_p2_q3_1", "姓", "xìng", "bermarga"),
            MatchPairItem("u17_s6_p2_q3_2", "姓名", "xìngmíng", "nama lengkap"),
            MatchPairItem("u17_s6_p2_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s6_p2_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermarga",
        sentenceWithBlank = "姓 (________)",
        targetHanzi = "姓",
        targetPinyin = "xìng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "姓"
    ),
    Exercise(
        id = "u17_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nama lengkap",
        sentenceWithBlank = "姓名 (________)",
        targetHanzi = "姓名",
        targetPinyin = "xìngmíng",
        correctAnswer = "xingming",
        keyboardKeys = listOf("x", "i", "n", "g", "m", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "姓名"
    ),
    Exercise(
        id = "u17_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我姓 林 朋友 们都 叫我 小林",
        targetPinyin = "Wǒxìng Lín péngyou mendōu jiàowǒ Xiǎolín",
        targetTranslation = "Marga saya Lin, teman-teman memanggil saya Xiaolin.",
        options = listOf(
            "Marga saya Lin, teman-teman memanggil saya Xiaolin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Marga saya Lin, teman-teman memanggil saya Xiaolin.",
        audioToSpeak = "我姓林朋友们都叫我小林。"
    ),
    Exercise(
        id = "u17_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请在 表格上 填好 姓名 和 电话",
        targetPinyin = "Qǐngzài biǎogéshàng tiánhǎo xìngmíng hé diànhuà",
        targetTranslation = "Silakan isi nama lengkap dan nomor telepon di formulir.",
        options = listOf(
            "Silakan isi nama lengkap dan nomor telepon di formulir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan isi nama lengkap dan nomor telepon di formulir.",
        audioToSpeak = "请在表格上填好姓名和电话。"
    ),
    Exercise(
        id = "u17_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我姓 林 朋友 们都 叫我 小林",
        targetPinyin = "Wǒxìng Lín péngyou mendōu jiàowǒ Xiǎolín",
        targetTranslation = "Marga saya Lin, teman-teman memanggil saya Xiaolin.",
        sentenceWithBlank = "Arti dari 「姓」 adalah ________.",
        options = listOf("suami", "nenek", "bermarga", "kakek"),
        correctAnswer = "bermarga",
        audioToSpeak = "我姓林朋友们都叫我小林。"
    ),
    Exercise(
        id = "u17_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Marga saya Lin, teman-teman memanggil saya Xiaolin.",
        targetHanzi = "我姓 林 朋友 们都 叫我 小林",
        targetPinyin = "Wǒxìng Lín péngyou mendōu jiàowǒ Xiǎolín",
        wordChips = listOf("林:Lín", "叫我:jiàowǒ", "朋友:péngyou", "们都:mendōu", "小林:Xiǎolín", "我姓:Wǒxìng"),
        correctAnswer = "我姓,林,朋友,们都,叫我,小林",
        illustrationRes = 0,
        audioToSpeak = "我姓林朋友们都叫我小林。"
    ),
    Exercise(
        id = "u17_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Silakan isi nama lengkap dan nomor telepon di formulir.",
        targetHanzi = "请在 表格上 填好 姓名 和 电话",
        targetPinyin = "Qǐngzài biǎogéshàng tiánhǎo xìngmíng hé diànhuà",
        wordChips = listOf("请在:Qǐngzài", "电话:diànhuà", "姓名:xìngmíng", "和:hé", "填好:tiánhǎo", "表格上:biǎogéshàng"),
        correctAnswer = "请在,表格上,填好,姓名,和,电话",
        audioToSpeak = "请在表格上填好姓名和电话。"
    )
)
