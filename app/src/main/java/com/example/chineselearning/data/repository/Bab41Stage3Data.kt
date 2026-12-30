package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 3: Dialog, Berbicara & Menjawab
 * Kosakata: 对话 (duìhuà), 讲 (jiǎng), 回答 (huídá)
 */

val bab41Stage3Part1Exercises = listOf(
    Exercise(
        id = "u41_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请听下面这段对话",
        targetPinyin = "Qǐngtīng xiàmiàn zhè duàn duìhuà",
        targetTranslation = "Silakan dengarkan dialog berikut ini.",
        dialogueSpeakerText = "她积极举手回答问题",
        dialogueSpeakerPinyin = "Tā jījí jǔshǒu huídá wèntí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("段:duàn", "对话:duìhuà", "请听:Qǐngtīng", "下面:xiàmiàn", "这:zhè"),
        correctAnswer = "请听,下面,这,段,对话",
        audioToSpeak = "请听下面这段对话。"
    ),
    Exercise(
        id = "u41_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她积极举手回答问题",
        targetPinyin = "Tā jījí jǔshǒu huídá wèntí",
        targetTranslation = "Ia aktif mengangkat tangan menjawab pertanyaan.",
        dialogueSpeakerText = "请听下面这段对话",
        dialogueSpeakerPinyin = "Qǐngtīng xiàmiàn zhè duàn duìhuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("问题:wèntí", "举手:jǔshǒu", "她:Tā", "积极:jījí", "回答:huídá"),
        correctAnswer = "她,积极,举手,回答,问题",
        audioToSpeak = "她积极举手回答问题。"
    ),
    Exercise(
        id = "u41_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请听下面这段对话",
        targetPinyin = "Qǐngtīng xiàmiàn zhè duàn duìhuà",
        targetTranslation = "Silakan dengarkan dialog berikut ini.",
        sentenceWithBlank = "____ 下面 这 段 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请听:Qǐngtīng", "对话:duìhuà", "段:duàn", "下面:xiàmiàn"),
        correctAnswer = "请听,对话",
        audioToSpeak = "请听下面这段对话。"
    ),
    Exercise(
        id = "u41_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她积极举手回答问题",
        targetPinyin = "Tā jījí jǔshǒu huídá wèntí",
        targetTranslation = "Ia aktif mengangkat tangan menjawab pertanyaan.",
        sentenceWithBlank = "____ 积极 举手 回答 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "问题:wèntí", "举手:jǔshǒu", "积极:jījí"),
        correctAnswer = "她,问题",
        audioToSpeak = "她积极举手回答问题。"
    ),
    Exercise(
        id = "u41_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对话",
        targetPinyin = "duìhuà",
        targetTranslation = "dialog percakapan",
        correctAnswer = "dialog percakapan",
        audioToSpeak = "对话",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s3_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u41_s3_p1_p1_1", "dialog percakapan", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u41_s3_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u41_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        targetTranslation = "berbicara / menjelaskan",
        correctAnswer = "berbicara / menjelaskan",
        audioToSpeak = "讲",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u41_s3_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u41_s3_p1_p2_1", "berbicara / menjelaskan", "", R.drawable.art_gram_podium, true)
        )
    ),
    Exercise(
        id = "u41_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u41_s3_p1_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s3_p1_q3_pc1_opt1", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u41_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_q3_pc2_opt4", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s3_p1_q3_pc2_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u41_s3_p1_q3_pc2_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s3_p1_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u41_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p1_q3_1", "对话", "duìhuà", "dialog percakapan"),
            MatchPairItem("u41_s3_p1_q3_2", "讲", "jiǎng", "berbicara / menjelaskan"),
            MatchPairItem("u41_s3_p1_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s3_p1_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dialog percakapan",
        sentenceWithBlank = "对话 (________)",
        targetHanzi = "对话",
        targetPinyin = "duìhuà",
        correctAnswer = "duihua",
        keyboardKeys = listOf("d", "u", "i", "h", "a", "e", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "对话"
    ),
    Exercise(
        id = "u41_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / menjelaskan",
        sentenceWithBlank = "讲 (________)",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "讲"
    ),
    Exercise(
        id = "u41_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请听 下面 这 段 对话",
        targetPinyin = "Qǐngtīng xiàmiàn zhè duàn duìhuà",
        targetTranslation = "Silakan dengarkan dialog berikut ini.",
        options = listOf(
            "Silakan dengarkan dialog berikut ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan dengarkan dialog berikut ini.",
        audioToSpeak = "请听下面这段对话。"
    ),
    Exercise(
        id = "u41_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 积极 举手 回答 问题",
        targetPinyin = "Tā jījí jǔshǒu huídá wèntí",
        targetTranslation = "Ia aktif mengangkat tangan menjawab pertanyaan.",
        options = listOf(
            "Ia aktif mengangkat tangan menjawab pertanyaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia aktif mengangkat tangan menjawab pertanyaan.",
        audioToSpeak = "她积极举手回答问题。"
    ),
    Exercise(
        id = "u41_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请听 下面 这 段 对话",
        targetPinyin = "Qǐngtīng xiàmiàn zhè duàn duìhuà",
        targetTranslation = "Silakan dengarkan dialog berikut ini.",
        sentenceWithBlank = "Arti dari 「对话」 adalah ________.",
        options = listOf("bahasa", "kamus bahasa", "kalimat (satuan)", "dialog percakapan"),
        correctAnswer = "dialog percakapan",
        audioToSpeak = "请听下面这段对话。"
    ),
    Exercise(
        id = "u41_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan dengarkan dialog berikut ini.",
        targetHanzi = "请听 下面 这 段 对话",
        targetPinyin = "Qǐngtīng xiàmiàn zhè duàn duìhuà",
        wordChips = listOf("段:duàn", "对话:duìhuà", "请听:Qǐngtīng", "下面:xiàmiàn", "这:zhè"),
        correctAnswer = "请听,下面,这,段,对话",
        illustrationRes = 0,
        audioToSpeak = "请听下面这段对话。"
    ),
    Exercise(
        id = "u41_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia aktif mengangkat tangan menjawab pertanyaan.",
        targetHanzi = "她 积极 举手 回答 问题",
        targetPinyin = "Tā jījí jǔshǒu huídá wèntí",
        wordChips = listOf("问题:wèntí", "举手:jǔshǒu", "她:Tā", "积极:jījí", "回答:huídá"),
        correctAnswer = "她,积极,举手,回答,问题",
        audioToSpeak = "她积极举手回答问题。"
    )
)

val bab41Stage3Part2Exercises = listOf(
    Exercise(
        id = "u41_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        targetTranslation = "berbicara / menjelaskan",
        correctAnswer = "berbicara / menjelaskan",
        audioToSpeak = "讲",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s3_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u41_s3_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u41_s3_p2_p1_1", "berbicara / menjelaskan", "", R.drawable.art_gram_podium, true)
        )
    ),
    Exercise(
        id = "u41_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回答",
        targetPinyin = "huídá",
        targetTranslation = "menjawab",
        correctAnswer = "menjawab",
        audioToSpeak = "回答",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s3_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u41_s3_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u41_s3_p2_p2_1", "menjawab", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u41_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u41_s3_p2_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s3_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u41_s3_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u41_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_q3_pc2_opt3", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s3_p2_q3_pc2_opt1", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u41_s3_p2_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u41_s3_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u41_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p2_q3_1", "讲", "jiǎng", "berbicara / menjelaskan"),
            MatchPairItem("u41_s3_p2_q3_2", "回答", "huídá", "menjawab"),
            MatchPairItem("u41_s3_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s3_p2_q3_4", "词典", "cídiǎn", "kamus bahasa")
        )
    ),
    Exercise(
        id = "u41_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara / menjelaskan",
        sentenceWithBlank = "讲 (________)",
        targetHanzi = "讲",
        targetPinyin = "jiǎng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "讲"
    ),
    Exercise(
        id = "u41_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjawab",
        sentenceWithBlank = "回答 (________)",
        targetHanzi = "回答",
        targetPinyin = "huídá",
        correctAnswer = "huida",
        keyboardKeys = listOf("h", "u", "i", "d", "a", "e", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "回答"
    ),
    Exercise(
        id = "u41_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师讲得 非常 生动 同学 们听得 津津有味",
        targetPinyin = "Lǎoshījiǎngde fēicháng shēngdòng tóngxué mentīngde jīnjīnyǒuwèi",
        targetTranslation = "Guru menjelaskan dengan sangat hidup sehingga siswa menyimak antusias.",
        options = listOf(
            "Guru menjelaskan dengan sangat hidup sehingga siswa menyimak antusias.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menjelaskan dengan sangat hidup sehingga siswa menyimak antusias.",
        audioToSpeak = "老师讲得非常生动同学们听得津津有味。"
    ),
    Exercise(
        id = "u41_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "和语伴 每天练习 日常对话 口语 进步 特别快",
        targetPinyin = "Héyǔbàn měitiānliànxí rìchángduìhuà kǒuyǔ jìnbù tèbiékuài",
        targetTranslation = "Berlatih dialog harian bersama teman bahasa membuat berbicara cepat maju.",
        options = listOf(
            "Berlatih dialog harian bersama teman bahasa membuat berbicara cepat maju.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berlatih dialog harian bersama teman bahasa membuat berbicara cepat maju.",
        audioToSpeak = "和语伴每天练习日常对话口语进步特别快。"
    ),
    Exercise(
        id = "u41_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老师讲得 非常 生动 同学 们听得 津津有味",
        targetPinyin = "Lǎoshījiǎngde fēicháng shēngdòng tóngxué mentīngde jīnjīnyǒuwèi",
        targetTranslation = "Guru menjelaskan dengan sangat hidup sehingga siswa menyimak antusias.",
        sentenceWithBlank = "Arti dari 「讲」 adalah ________.",
        options = listOf("bahasa", "kamus bahasa", "kalimat (satuan)", "berbicara"),
        correctAnswer = "berbicara",
        audioToSpeak = "老师讲得非常生动同学们听得津津有味。"
    ),
    Exercise(
        id = "u41_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menjelaskan dengan sangat hidup sehingga siswa menyimak antusias.",
        targetHanzi = "老师讲得 非常 生动 同学 们听得 津津有味",
        targetPinyin = "Lǎoshījiǎngde fēicháng shēngdòng tóngxué mentīngde jīnjīnyǒuwèi",
        wordChips = listOf("非常:fēicháng", "津津有味:jīnjīnyǒuwèi", "生动:shēngdòng", "们听得:mentīngde", "同学:tóngxué", "老师讲得:Lǎoshījiǎngde"),
        correctAnswer = "老师讲得,非常,生动,同学,们听得,津津有味",
        illustrationRes = 0,
        audioToSpeak = "老师讲得非常生动同学们听得津津有味。"
    ),
    Exercise(
        id = "u41_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berlatih dialog harian bersama teman bahasa membuat berbicara cepat maju.",
        targetHanzi = "和语伴 每天练习 日常对话 口语 进步 特别快",
        targetPinyin = "Héyǔbàn měitiānliànxí rìchángduìhuà kǒuyǔ jìnbù tèbiékuài",
        wordChips = listOf("口语:kǒuyǔ", "每天练习:měitiānliànxí", "进步:jìnbù", "和语伴:Héyǔbàn", "特别快:tèbiékuài", "日常对话:rìchángduìhuà"),
        correctAnswer = "和语伴,每天练习,日常对话,口语,进步,特别快",
        audioToSpeak = "和语伴每天练习日常对话口语进步特别快。"
    )
)
