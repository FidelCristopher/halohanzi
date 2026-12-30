package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 27 - Stage 5: Bahagia & Setiap
 * Kosakata: 快乐 (kuàilè), 每 (měi)
 */

val bab27Stage5Part1Exercises = listOf(
    Exercise(
        id = "u27_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝大家周末快乐",
        targetPinyin = "Zhù dàjiā zhōumò kuàilè",
        targetTranslation = "Selamat berakhir pekan semuanya.",
        dialogueSpeakerText = "我每天读十分钟中文",
        dialogueSpeakerPinyin = "Wǒměi tiāndú shí fēnzhōng Zhōngwén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家:dàjiā", "周末:zhōumò", "祝:Zhù", "快乐:kuàilè"),
        correctAnswer = "祝,大家,周末,快乐",
        audioToSpeak = "祝大家周末快乐。"
    ),
    Exercise(
        id = "u27_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每天读十分钟中文",
        targetPinyin = "Wǒměi tiāndú shí fēnzhōng Zhōngwén",
        targetTranslation = "Saya setiap hari membaca Mandarin sepuluh menit.",
        dialogueSpeakerText = "祝大家周末快乐",
        dialogueSpeakerPinyin = "Zhù dàjiā zhōumò kuàilè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("分钟:fēnzhōng", "中文:Zhōngwén", "我每:Wǒměi", "天读:tiāndú", "十:shí"),
        correctAnswer = "我每,天读,十,分钟,中文",
        audioToSpeak = "我每天读十分钟中文。"
    ),
    Exercise(
        id = "u27_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝大家周末快乐",
        targetPinyin = "Zhù dàjiā zhōumò kuàilè",
        targetTranslation = "Selamat berakhir pekan semuanya.",
        sentenceWithBlank = "____ 大家 周末 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "快乐:kuàilè", "大家:dàjiā", "周末:zhōumò"),
        correctAnswer = "祝,快乐",
        audioToSpeak = "祝大家周末快乐。"
    ),
    Exercise(
        id = "u27_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每天读十分钟中文",
        targetPinyin = "Wǒměi tiāndú shí fēnzhōng Zhōngwén",
        targetTranslation = "Saya setiap hari membaca Mandarin sepuluh menit.",
        sentenceWithBlank = "____ 天读 十 分钟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我每:Wǒměi", "中文:Zhōngwén", "分钟:fēnzhōng", "天读:tiāndú"),
        correctAnswer = "我每,中文",
        audioToSpeak = "我每天读十分钟中文。"
    ),
    Exercise(
        id = "u27_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快乐",
        targetPinyin = "kuàilè",
        targetTranslation = "bahagia / gembira",
        correctAnswer = "bahagia / gembira",
        audioToSpeak = "快乐",
        pictureOptions = listOf(
            PictureOption("u27_s5_p1_p1_1", "bahagia / gembira", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u27_s5_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u27_s5_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u27_s5_p1_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u27_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "每",
        targetPinyin = "měi",
        targetTranslation = "setiap",
        correctAnswer = "setiap",
        audioToSpeak = "每",
        pictureOptions = listOf(
            PictureOption("u27_s5_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u27_s5_p1_p2_1", "setiap", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u27_s5_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u27_s5_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u27_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s5_p1_q3_pc1_opt2", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s5_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u27_s5_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u27_s5_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u27_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s5_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u27_s5_p1_q3_pc2_opt2", "melukis / lukisan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u27_s5_p1_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u27_s5_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u27_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s5_p1_q3_1", "快乐", "kuàilè", "bahagia / gembira"),
            MatchPairItem("u27_s5_p1_q3_2", "每", "měi", "setiap"),
            MatchPairItem("u27_s5_p1_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s5_p1_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahagia / gembira",
        sentenceWithBlank = "快乐 (________)",
        targetHanzi = "快乐",
        targetPinyin = "kuàilè",
        correctAnswer = "kuaile",
        keyboardKeys = listOf("k", "u", "a", "i", "l", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "快乐"
    ),
    Exercise(
        id = "u27_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setiap",
        sentenceWithBlank = "每 (________)",
        targetHanzi = "每",
        targetPinyin = "měi",
        correctAnswer = "mei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "每"
    ),
    Exercise(
        id = "u27_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 大家 周末 快乐",
        targetPinyin = "Zhù dàjiā zhōumò kuàilè",
        targetTranslation = "Selamat berakhir pekan semuanya.",
        options = listOf(
            "Selamat berakhir pekan semuanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat berakhir pekan semuanya.",
        audioToSpeak = "祝大家周末快乐。"
    ),
    Exercise(
        id = "u27_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我每 天读 十 分钟 中文",
        targetPinyin = "Wǒměi tiāndú shí fēnzhōng Zhōngwén",
        targetTranslation = "Saya setiap hari membaca Mandarin sepuluh menit.",
        options = listOf(
            "Saya setiap hari membaca Mandarin sepuluh menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya setiap hari membaca Mandarin sepuluh menit.",
        audioToSpeak = "我每天读十分钟中文。"
    ),
    Exercise(
        id = "u27_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "祝 大家 周末 快乐",
        targetPinyin = "Zhù dàjiā zhōumò kuàilè",
        targetTranslation = "Selamat berakhir pekan semuanya.",
        sentenceWithBlank = "Arti dari 「快乐」 adalah ________.",
        options = listOf("bunga", "melukis", "bahagia", "hobi"),
        correctAnswer = "bahagia",
        audioToSpeak = "祝大家周末快乐。"
    ),
    Exercise(
        id = "u27_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat berakhir pekan semuanya.",
        targetHanzi = "祝 大家 周末 快乐",
        targetPinyin = "Zhù dàjiā zhōumò kuàilè",
        wordChips = listOf("大家:dàjiā", "周末:zhōumò", "祝:Zhù", "快乐:kuàilè"),
        correctAnswer = "祝,大家,周末,快乐",
        illustrationRes = 0,
        audioToSpeak = "祝大家周末快乐。"
    ),
    Exercise(
        id = "u27_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya setiap hari membaca Mandarin sepuluh menit.",
        targetHanzi = "我每 天读 十 分钟 中文",
        targetPinyin = "Wǒměi tiāndú shí fēnzhōng Zhōngwén",
        wordChips = listOf("分钟:fēnzhōng", "中文:Zhōngwén", "我每:Wǒměi", "天读:tiāndú", "十:shí"),
        correctAnswer = "我每,天读,十,分钟,中文",
        audioToSpeak = "我每天读十分钟中文。"
    )
)

val bab27Stage5Part2Exercises = listOf(
    Exercise(
        id = "u27_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快乐",
        targetPinyin = "kuàilè",
        targetTranslation = "bahagia / gembira",
        correctAnswer = "bahagia / gembira",
        audioToSpeak = "快乐",
        pictureOptions = listOf(
            PictureOption("u27_s5_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u27_s5_p2_p1_1", "bahagia / gembira", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u27_s5_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u27_s5_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u27_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "每",
        targetPinyin = "měi",
        targetTranslation = "setiap",
        correctAnswer = "setiap",
        audioToSpeak = "每",
        pictureOptions = listOf(
            PictureOption("u27_s5_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u27_s5_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u27_s5_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u27_s5_p2_p2_1", "setiap", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u27_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱好",
        targetPinyin = "àihào",
        targetTranslation = "hobi",
        correctAnswer = "hobi",
        audioToSpeak = "爱好",
        pictureOptions = listOf(
            PictureOption("u27_s5_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u27_s5_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u27_s5_p2_q3_pc1_opt4", "hobi", "", R.drawable.art_emotion_like, true),
            PictureOption("u27_s5_p2_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u27_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画",
        targetPinyin = "huà",
        targetTranslation = "melukis / lukisan",
        correctAnswer = "melukis / lukisan",
        audioToSpeak = "画",
        pictureOptions = listOf(
            PictureOption("u27_s5_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u27_s5_p2_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u27_s5_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u27_s5_p2_q3_pc2_opt4", "melukis / lukisan", "", R.drawable.art_hobby_painting, true)
        )
    ),
    Exercise(
        id = "u27_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u27_s5_p2_q3_1", "快乐", "kuàilè", "bahagia / gembira"),
            MatchPairItem("u27_s5_p2_q3_2", "每", "měi", "setiap"),
            MatchPairItem("u27_s5_p2_q3_3", "爱好", "àihào", "hobi"),
            MatchPairItem("u27_s5_p2_q3_4", "画", "huà", "melukis / lukisan")
        )
    ),
    Exercise(
        id = "u27_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahagia / gembira",
        sentenceWithBlank = "快乐 (________)",
        targetHanzi = "快乐",
        targetPinyin = "kuàilè",
        correctAnswer = "kuaile",
        keyboardKeys = listOf("k", "u", "a", "i", "l", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "快乐"
    ),
    Exercise(
        id = "u27_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setiap",
        sentenceWithBlank = "每 (________)",
        targetHanzi = "每",
        targetPinyin = "měi",
        correctAnswer = "mei",
        keyboardKeys = listOf("m", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "每"
    ),
    Exercise(
        id = "u27_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "和家人 在一起 的时光 总是 简单又 快乐",
        targetPinyin = "Héjiārén zàiyìqǐ deshíguāng zǒngshì jiǎndānyòu kuàilè",
        targetTranslation = "Waktu bersama keluarga selalu sederhana dan membahagiakan.",
        options = listOf(
            "Waktu bersama keluarga selalu sederhana dan membahagiakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu bersama keluarga selalu sederhana dan membahagiakan.",
        audioToSpeak = "和家人在一起的时光总是简单又快乐。"
    ),
    Exercise(
        id = "u27_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 星期天 我都 会去 图书馆 借新书",
        targetPinyin = "Měigè xīngqītiān wǒdōu huìqù túshūguǎn jièxīnshū",
        targetTranslation = "Setiap hari Minggu saya pergi ke perpustakaan meminjam buku baru.",
        options = listOf(
            "Setiap hari Minggu saya pergi ke perpustakaan meminjam buku baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap hari Minggu saya pergi ke perpustakaan meminjam buku baru.",
        audioToSpeak = "每个星期天我都会去图书馆借新书。"
    ),
    Exercise(
        id = "u27_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "和家人 在一起 的时光 总是 简单又 快乐",
        targetPinyin = "Héjiārén zàiyìqǐ deshíguāng zǒngshì jiǎndānyòu kuàilè",
        targetTranslation = "Waktu bersama keluarga selalu sederhana dan membahagiakan.",
        sentenceWithBlank = "Waktu bersama keluarga selalu sederhana dan mem________kan.",
        options = listOf("hobi", "bahagia", "bunga", "melukis"),
        correctAnswer = "bahagia",
        audioToSpeak = "和家人在一起的时光总是简单又快乐。"
    ),
    Exercise(
        id = "u27_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktu bersama keluarga selalu sederhana dan membahagiakan.",
        targetHanzi = "和家人 在一起 的时光 总是 简单又 快乐",
        targetPinyin = "Héjiārén zàiyìqǐ deshíguāng zǒngshì jiǎndānyòu kuàilè",
        wordChips = listOf("和家人:Héjiārén", "在一起:zàiyìqǐ", "总是:zǒngshì", "简单又:jiǎndānyòu", "的时光:deshíguāng", "快乐:kuàilè"),
        correctAnswer = "和家人,在一起,的时光,总是,简单又,快乐",
        illustrationRes = 0,
        audioToSpeak = "和家人在一起的时光总是简单又快乐。"
    ),
    Exercise(
        id = "u27_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap hari Minggu saya pergi ke perpustakaan meminjam buku baru.",
        targetHanzi = "每个 星期天 我都 会去 图书馆 借新书",
        targetPinyin = "Měigè xīngqītiān wǒdōu huìqù túshūguǎn jièxīnshū",
        wordChips = listOf("星期天:xīngqītiān", "会去:huìqù", "我都:wǒdōu", "每个:Měigè", "借新书:jièxīnshū", "图书馆:túshūguǎn"),
        correctAnswer = "每个,星期天,我都,会去,图书馆,借新书",
        audioToSpeak = "每个星期天我都会去图书馆借新书。"
    )
)
