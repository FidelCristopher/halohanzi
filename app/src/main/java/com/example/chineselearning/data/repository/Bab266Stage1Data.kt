package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 1: Premis, Hipotesis & Makna Tersirat
 * Kosakata: 前提 (qiántí), 假设 (jiǎshè), 含义 (hányì)
 */

val bab266Stage1Part1Exercises = listOf(
    Exercise(
        id = "u266_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "安全是我们出行旅游的第一前提",
        targetPinyin = "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí",
        targetTranslation = "Keamanan adalah syarat utama kita saat bepergian wisata.",
        dialogueSpeakerText = "假设明天下雨我们就改去博物馆",
        dialogueSpeakerPinyin = "Jiǎshè míngtiān xiàyǔ wǒmen jiù gǎiqù bówùguǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("安全:Ānquán", "旅游:lǚyóu", "前提:qiántí", "是:shì", "第一:dìyī", "的:de", "我们:wǒmen", "出行:chūxíng"),
        correctAnswer = "安全,是,我们,出行,旅游,的,第一,前提",
        audioToSpeak = "安全是我们出行旅游的第一前提。"
    ),
    Exercise(
        id = "u266_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "假设明天下雨我们就改去博物馆",
        targetPinyin = "Jiǎshè míngtiān xiàyǔ wǒmen jiù gǎiqù bówùguǎn",
        targetTranslation = "Andaikan besok hujan, kita ganti pergi ke museum.",
        dialogueSpeakerText = "安全是我们出行旅游的第一前提",
        dialogueSpeakerPinyin = "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("改去:gǎiqù", "博物馆:bówùguǎn", "就:jiù", "下雨:xiàyǔ", "假设:Jiǎshè", "我们:wǒmen", "明天:míngtiān"),
        correctAnswer = "假设,明天,下雨,我们,就,改去,博物馆",
        audioToSpeak = "假设明天下雨我们就改去博物馆。"
    ),
    Exercise(
        id = "u266_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "安全是我们出行旅游的第一前提",
        targetPinyin = "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí",
        targetTranslation = "Keamanan adalah syarat utama kita saat bepergian wisata.",
        sentenceWithBlank = "____ 是 我们 出行 旅游 的 第一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("安全:Ānquán", "前提:qiántí", "旅游:lǚyóu", "是:shì"),
        correctAnswer = "安全,前提",
        audioToSpeak = "安全是我们出行旅游的第一前提。"
    ),
    Exercise(
        id = "u266_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "假设明天下雨我们就改去博物馆",
        targetPinyin = "Jiǎshè míngtiān xiàyǔ wǒmen jiù gǎiqù bówùguǎn",
        targetTranslation = "Andaikan besok hujan, kita ganti pergi ke museum.",
        sentenceWithBlank = "____ 明天 下雨 我们 就 改去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("假设:Jiǎshè", "博物馆:bówùguǎn", "改去:gǎiqù", "就:jiù"),
        correctAnswer = "假设,博物馆",
        audioToSpeak = "假设明天下雨我们就改去博物馆。"
    ),
    Exercise(
        id = "u266_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s1_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u266_s1_p1_p1_1", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s1_p1_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u266_s1_p1_p1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u266_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s1_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u266_s1_p1_p2_1", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s1_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u266_s1_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u266_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含义",
        targetPinyin = "hányì",
        targetTranslation = "makna / arti mendalam",
        correctAnswer = "makna / arti mendalam",
        audioToSpeak = "含义",
        pictureOptions = listOf(
            PictureOption("u266_s1_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u266_s1_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u266_s1_p1_q3_pc1_opt4", "makna / arti mendalam", "", R.drawable.art_pos_in, true),
            PictureOption("u266_s1_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u266_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暗示",
        targetPinyin = "ànshì",
        targetTranslation = "mengisyaratkan / kode",
        correctAnswer = "mengisyaratkan / kode",
        audioToSpeak = "暗示",
        pictureOptions = listOf(
            PictureOption("u266_s1_p1_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u266_s1_p1_q3_pc2_opt1", "mengisyaratkan / kode", "", R.drawable.art_work_computer, true),
            PictureOption("u266_s1_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s1_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u266_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s1_p1_q3_1", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s1_p1_q3_2", "假设", "jiǎshè", "andaikan / hipotesis"),
            MatchPairItem("u266_s1_p1_q3_3", "含义", "hányì", "makna / arti mendalam"),
            MatchPairItem("u266_s1_p1_q3_4", "暗示", "ànshì", "mengisyaratkan / kode")
        )
    ),
    Exercise(
        id = "u266_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syarat utama / premis",
        sentenceWithBlank = "前提 (________)",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        correctAnswer = "qianti",
        keyboardKeys = listOf("q", "i", "a", "n", "t", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前提"
    ),
    Exercise(
        id = "u266_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "andaikan / hipotesis",
        sentenceWithBlank = "假设 (________)",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        correctAnswer = "jiashe",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "e", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "假设"
    ),
    Exercise(
        id = "u266_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "安全 是 我们 出行 旅游 的 第一 前提",
        targetPinyin = "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí",
        targetTranslation = "Keamanan adalah syarat utama kita saat bepergian wisata.",
        options = listOf(
            "Keamanan adalah syarat utama kita saat bepergian wisata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keamanan adalah syarat utama kita saat bepergian wisata.",
        audioToSpeak = "安全是我们出行旅游的第一前提。"
    ),
    Exercise(
        id = "u266_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "假设 明天 下雨 我们 就 改去 博物馆",
        targetPinyin = "Jiǎshè míngtiān xiàyǔ wǒmen jiù gǎiqù bówùguǎn",
        targetTranslation = "Andaikan besok hujan, kita ganti pergi ke museum.",
        options = listOf(
            "Andaikan besok hujan, kita ganti pergi ke museum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Andaikan besok hujan, kita ganti pergi ke museum.",
        audioToSpeak = "假设明天下雨我们就改去博物馆。"
    ),
    Exercise(
        id = "u266_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "安全 是 我们 出行 旅游 的 第一 前提",
        targetPinyin = "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí",
        targetTranslation = "Keamanan adalah syarat utama kita saat bepergian wisata.",
        sentenceWithBlank = "Keamanan adalah ________ kita saat bepergian wisata.",
        options = listOf("andaikan", "makna", "syarat utama", "mengisyaratkan"),
        correctAnswer = "syarat utama",
        audioToSpeak = "安全是我们出行旅游的第一前提。"
    ),
    Exercise(
        id = "u266_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keamanan adalah syarat utama kita saat bepergian wisata.",
        targetHanzi = "安全 是 我们 出行 旅游 的 第一 前提",
        targetPinyin = "Ānquán shì wǒmen chūxíng lǚyóu de dìyī qiántí",
        wordChips = listOf("安全:Ānquán", "旅游:lǚyóu", "前提:qiántí", "是:shì", "第一:dìyī", "的:de", "我们:wǒmen", "出行:chūxíng"),
        correctAnswer = "安全,是,我们,出行,旅游,的,第一,前提",
        illustrationRes = 0,
        audioToSpeak = "安全是我们出行旅游的第一前提。"
    ),
    Exercise(
        id = "u266_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Andaikan besok hujan, kita ganti pergi ke museum.",
        targetHanzi = "假设 明天 下雨 我们 就 改去 博物馆",
        targetPinyin = "Jiǎshè míngtiān xiàyǔ wǒmen jiù gǎiqù bówùguǎn",
        wordChips = listOf("改去:gǎiqù", "博物馆:bówùguǎn", "就:jiù", "下雨:xiàyǔ", "假设:Jiǎshè", "我们:wǒmen", "明天:míngtiān"),
        correctAnswer = "假设,明天,下雨,我们,就,改去,博物馆",
        audioToSpeak = "假设明天下雨我们就改去博物馆。"
    )
)

val bab266Stage1Part2Exercises = listOf(
    Exercise(
        id = "u266_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s1_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u266_s1_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u266_s1_p2_p1_1", "andaikan / hipotesis", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u266_s1_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u266_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含义",
        targetPinyin = "hányì",
        targetTranslation = "makna / arti mendalam",
        correctAnswer = "makna / arti mendalam",
        audioToSpeak = "含义",
        pictureOptions = listOf(
            PictureOption("u266_s1_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u266_s1_p2_p2_1", "makna / arti mendalam", "", R.drawable.art_pos_in, true),
            PictureOption("u266_s1_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u266_s1_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u266_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u266_s1_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s1_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u266_s1_p2_q3_pc1_opt3", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u266_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暗示",
        targetPinyin = "ànshì",
        targetTranslation = "mengisyaratkan / kode",
        correctAnswer = "mengisyaratkan / kode",
        audioToSpeak = "暗示",
        pictureOptions = listOf(
            PictureOption("u266_s1_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u266_s1_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u266_s1_p2_q3_pc2_opt2", "mengisyaratkan / kode", "", R.drawable.art_work_computer, true),
            PictureOption("u266_s1_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u266_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s1_p2_q3_1", "假设", "jiǎshè", "andaikan / hipotesis"),
            MatchPairItem("u266_s1_p2_q3_2", "含义", "hányì", "makna / arti mendalam"),
            MatchPairItem("u266_s1_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s1_p2_q3_4", "暗示", "ànshì", "mengisyaratkan / kode")
        )
    ),
    Exercise(
        id = "u266_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "andaikan / hipotesis",
        sentenceWithBlank = "假设 (________)",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        correctAnswer = "jiashe",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "e", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "假设"
    ),
    Exercise(
        id = "u266_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makna / arti mendalam",
        sentenceWithBlank = "含义 (________)",
        targetHanzi = "含义",
        targetPinyin = "hányì",
        correctAnswer = "hanyi",
        keyboardKeys = listOf("h", "a", "n", "y", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "含义"
    ),
    Exercise(
        id = "u266_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这句 古代 诗句 蕴含 着 深刻 的 含义",
        targetPinyin = "Zhèjù gǔdài shījù yùnhán zhe shēnkè de hányì",
        targetTranslation = "Bait puisi kuno ini mengandung makna yang sangat mendalam.",
        options = listOf(
            "Bait puisi kuno ini mengandung makna yang sangat mendalam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bait puisi kuno ini mengandung makna yang sangat mendalam.",
        audioToSpeak = "这句古代诗句蕴含着深刻的含义。"
    ),
    Exercise(
        id = "u266_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互相 信任 是 长期 合作 的 重要 前提",
        targetPinyin = "Hùxiāng xìnrèn shì chángqī hézuò de zhòngyào qiántí",
        targetTranslation = "Saling percaya adalah premis penting bagi kerja sama jangka panjang.",
        options = listOf(
            "Saling percaya adalah premis penting bagi kerja sama jangka panjang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saling percaya adalah premis penting bagi kerja sama jangka panjang.",
        audioToSpeak = "互相信任是长期合作的重要前提。"
    ),
    Exercise(
        id = "u266_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这句 古代 诗句 蕴含 着 深刻 的 含义",
        targetPinyin = "Zhèjù gǔdài shījù yùnhán zhe shēnkè de hányì",
        targetTranslation = "Bait puisi kuno ini mengandung makna yang sangat mendalam.",
        sentenceWithBlank = "Arti dari 「假设」 adalah ________.",
        options = listOf("mengisyaratkan", "makna", "andaikan", "syarat utama"),
        correctAnswer = "andaikan",
        audioToSpeak = "这句古代诗句蕴含着深刻的含义。"
    ),
    Exercise(
        id = "u266_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bait puisi kuno ini mengandung makna yang sangat mendalam.",
        targetHanzi = "这句 古代 诗句 蕴含 着 深刻 的 含义",
        targetPinyin = "Zhèjù gǔdài shījù yùnhán zhe shēnkè de hányì",
        wordChips = listOf("深刻:shēnkè", "的:de", "诗句:shījù", "着:zhe", "这句:Zhèjù", "含义:hányì", "古代:gǔdài", "蕴含:yùnhán"),
        correctAnswer = "这句,古代,诗句,蕴含,着,深刻,的,含义",
        illustrationRes = 0,
        audioToSpeak = "这句古代诗句蕴含着深刻的含义。"
    ),
    Exercise(
        id = "u266_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saling percaya adalah premis penting bagi kerja sama jangka panjang.",
        targetHanzi = "互相 信任 是 长期 合作 的 重要 前提",
        targetPinyin = "Hùxiāng xìnrèn shì chángqī hézuò de zhòngyào qiántí",
        wordChips = listOf("前提:qiántí", "互相:Hùxiāng", "是:shì", "长期:chángqī", "的:de", "重要:zhòngyào", "合作:hézuò", "信任:xìnrèn"),
        correctAnswer = "互相,信任,是,长期,合作,的,重要,前提",
        audioToSpeak = "互相信任是长期合作的重要前提。"
    )
)
