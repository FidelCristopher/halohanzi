package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 30 - Stage 3: Kali & Orang (Sopan)
 * Kosakata: 次 (cì), 位 (wèi)
 */

val bab30Stage3Part1Exercises = listOf(
    Exercise(
        id = "u30_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去过上海两次",
        targetPinyin = "Wǒ qùguò Shànghǎi liǎng cì",
        targetTranslation = "Saya pernah ke Shanghai dua kali.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "上海:Shànghǎi", "次:cì", "两:liǎng", "去过:qùguò"),
        correctAnswer = "我,去过,上海,两,次",
        audioToSpeak = "我去过上海两次。"
    ),
    Exercise(
        id = "u30_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问您几位用餐",
        targetPinyin = "Qǐngwèn nín jǐ wèi yòngcān",
        targetTranslation = "Permisi, untuk berapa orang?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("几:jǐ", "请问:Qǐngwèn", "位:wèi", "用餐:yòngcān", "您:nín"),
        correctAnswer = "请问,您,几,位,用餐",
        audioToSpeak = "请问您几位用餐。"
    ),
    Exercise(
        id = "u30_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去过上海两次",
        targetPinyin = "Wǒ qùguò Shànghǎi liǎng cì",
        targetTranslation = "Saya pernah ke Shanghai dua kali.",
        sentenceWithBlank = "____ 去过 上海 两 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "次:cì", "上海:Shànghǎi", "两:liǎng"),
        correctAnswer = "我,次",
        audioToSpeak = "我去过上海两次。"
    ),
    Exercise(
        id = "u30_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问您几位用餐",
        targetPinyin = "Qǐngwèn nín jǐ wèi yòngcān",
        targetTranslation = "Permisi, untuk berapa orang?",
        sentenceWithBlank = "____ 您 几 位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "用餐:yòngcān", "几:jǐ", "位:wèi"),
        correctAnswer = "请问,用餐",
        audioToSpeak = "请问您几位用餐。"
    ),
    Exercise(
        id = "u30_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "次",
        targetPinyin = "cì",
        targetTranslation = "kali (frekuensi)",
        correctAnswer = "kali (frekuensi)",
        audioToSpeak = "次",
        pictureOptions = listOf(
            PictureOption("u30_s3_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u30_s3_p1_p1_1", "kali (frekuensi)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u30_s3_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u30_s3_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u30_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位",
        targetPinyin = "wèi",
        targetTranslation = "orang (kata satuan sopan)",
        correctAnswer = "orang (kata satuan sopan)",
        audioToSpeak = "位",
        pictureOptions = listOf(
            PictureOption("u30_s3_p1_p2_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u30_s3_p1_p2_1", "orang (kata satuan sopan)", "", R.drawable.art_person_single, true),
            PictureOption("u30_s3_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u30_s3_p1_p2_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u30_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s3_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u30_s3_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u30_s3_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u30_s3_p1_q3_pc1_opt1", "sepuluh ribu", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u30_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s3_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u30_s3_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u30_s3_p1_q3_pc2_opt1", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s3_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u30_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s3_p1_q3_1", "次", "cì", "kali (frekuensi)"),
            MatchPairItem("u30_s3_p1_q3_2", "位", "wèi", "orang (kata satuan sopan)"),
            MatchPairItem("u30_s3_p1_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s3_p1_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali (frekuensi)",
        sentenceWithBlank = "次 (________)",
        targetHanzi = "次",
        targetPinyin = "cì",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "次"
    ),
    Exercise(
        id = "u30_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang (kata satuan sopan)",
        sentenceWithBlank = "位 (________)",
        targetHanzi = "位",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "位"
    ),
    Exercise(
        id = "u30_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去过 上海 两 次",
        targetPinyin = "Wǒ qùguò Shànghǎi liǎng cì",
        targetTranslation = "Saya pernah ke Shanghai dua kali.",
        options = listOf(
            "Saya pernah ke Shanghai dua kali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya pernah ke Shanghai dua kali.",
        audioToSpeak = "我去过上海两次。"
    ),
    Exercise(
        id = "u30_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 您 几 位 用餐",
        targetPinyin = "Qǐngwèn nín jǐ wèi yòngcān",
        targetTranslation = "Permisi, untuk berapa orang?",
        options = listOf(
            "Permisi, untuk berapa orang?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, untuk berapa orang?",
        audioToSpeak = "请问您几位用餐。"
    ),
    Exercise(
        id = "u30_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 去过 上海 两 次",
        targetPinyin = "Wǒ qùguò Shànghǎi liǎng cì",
        targetTranslation = "Saya pernah ke Shanghai dua kali.",
        sentenceWithBlank = "Saya pernah ke Shanghai dua ________.",
        options = listOf("kali (frekuensi)", "mal", "pekan", "sepuluh ribu"),
        correctAnswer = "kali (frekuensi)",
        audioToSpeak = "我去过上海两次。"
    ),
    Exercise(
        id = "u30_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pernah ke Shanghai dua kali.",
        targetHanzi = "我 去过 上海 两 次",
        targetPinyin = "Wǒ qùguò Shànghǎi liǎng cì",
        wordChips = listOf("我:Wǒ", "上海:Shànghǎi", "次:cì", "两:liǎng", "去过:qùguò"),
        correctAnswer = "我,去过,上海,两,次",
        illustrationRes = 0,
        audioToSpeak = "我去过上海两次。"
    ),
    Exercise(
        id = "u30_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, untuk berapa orang?",
        targetHanzi = "请问 您 几 位 用餐",
        targetPinyin = "Qǐngwèn nín jǐ wèi yòngcān",
        wordChips = listOf("几:jǐ", "请问:Qǐngwèn", "位:wèi", "用餐:yòngcān", "您:nín"),
        correctAnswer = "请问,您,几,位,用餐",
        audioToSpeak = "请问您几位用餐。"
    )
)

val bab30Stage3Part2Exercises = listOf(
    Exercise(
        id = "u30_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "次",
        targetPinyin = "cì",
        targetTranslation = "kali (frekuensi)",
        correctAnswer = "kali (frekuensi)",
        audioToSpeak = "次",
        pictureOptions = listOf(
            PictureOption("u30_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u30_s3_p2_p1_1", "kali (frekuensi)", "", R.drawable.art_edu_study, true),
            PictureOption("u30_s3_p2_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u30_s3_p2_p1_2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u30_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "位",
        targetPinyin = "wèi",
        targetTranslation = "orang (kata satuan sopan)",
        correctAnswer = "orang (kata satuan sopan)",
        audioToSpeak = "位",
        pictureOptions = listOf(
            PictureOption("u30_s3_p2_p2_1", "orang (kata satuan sopan)", "", R.drawable.art_person_single, true),
            PictureOption("u30_s3_p2_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u30_s3_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u30_s3_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u30_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s3_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u30_s3_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u30_s3_p2_q3_pc1_opt1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s3_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u30_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s3_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u30_s3_p2_q3_pc2_opt3", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s3_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u30_s3_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u30_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s3_p2_q3_1", "次", "cì", "kali (frekuensi)"),
            MatchPairItem("u30_s3_p2_q3_2", "位", "wèi", "orang (kata satuan sopan)"),
            MatchPairItem("u30_s3_p2_q3_3", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s3_p2_q3_4", "商场", "shāngchǎng", "mal / pusat perbelanjaan")
        )
    ),
    Exercise(
        id = "u30_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kali (frekuensi)",
        sentenceWithBlank = "次 (________)",
        targetHanzi = "次",
        targetPinyin = "cì",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "次"
    ),
    Exercise(
        id = "u30_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang (kata satuan sopan)",
        sentenceWithBlank = "位 (________)",
        targetHanzi = "位",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "位"
    ),
    Exercise(
        id = "u30_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是我 第一次 自己 做 印尼 炒饭",
        targetPinyin = "Zhèshìwǒ dìyīcì zìjǐ zuò Yìnní chǎofàn",
        targetTranslation = "Ini pertama kalinya saya memasak nasi goreng Indonesia sendiri.",
        options = listOf(
            "Ini pertama kalinya saya memasak nasi goreng Indonesia sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini pertama kalinya saya memasak nasi goreng Indonesia sendiri.",
        audioToSpeak = "这是我第一次自己做印尼炒饭。"
    ),
    Exercise(
        id = "u30_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位老师 讲课 生动 大家 都很 喜欢",
        targetPinyin = "Zhèwèilǎoshī jiǎngkè shēngdòng dàjiā dōuhěn xǐhuan",
        targetTranslation = "Guru ini mengajarnya hidup, semua siswa sangat menyukainya.",
        options = listOf(
            "Guru ini mengajarnya hidup, semua siswa sangat menyukainya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru ini mengajarnya hidup, semua siswa sangat menyukainya.",
        audioToSpeak = "这位老师讲课生动大家都很喜欢。"
    ),
    Exercise(
        id = "u30_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这是我 第一次 自己 做 印尼 炒饭",
        targetPinyin = "Zhèshìwǒ dìyīcì zìjǐ zuò Yìnní chǎofàn",
        targetTranslation = "Ini pertama kalinya saya memasak nasi goreng Indonesia sendiri.",
        sentenceWithBlank = "Ini pertama ________nya saya memasak nasi goreng Indonesia sendiri.",
        options = listOf("pekan", "mal", "kali (frekuensi)", "sepuluh ribu"),
        correctAnswer = "kali (frekuensi)",
        audioToSpeak = "这是我第一次自己做印尼炒饭。"
    ),
    Exercise(
        id = "u30_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini pertama kalinya saya memasak nasi goreng Indonesia sendiri.",
        targetHanzi = "这是我 第一次 自己 做 印尼 炒饭",
        targetPinyin = "Zhèshìwǒ dìyīcì zìjǐ zuò Yìnní chǎofàn",
        wordChips = listOf("炒饭:chǎofàn", "印尼:Yìnní", "这是我:Zhèshìwǒ", "做:zuò", "第一次:dìyīcì", "自己:zìjǐ"),
        correctAnswer = "这是我,第一次,自己,做,印尼,炒饭",
        illustrationRes = 0,
        audioToSpeak = "这是我第一次自己做印尼炒饭。"
    ),
    Exercise(
        id = "u30_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru ini mengajarnya hidup, semua siswa sangat menyukainya.",
        targetHanzi = "这位老师 讲课 生动 大家 都很 喜欢",
        targetPinyin = "Zhèwèilǎoshī jiǎngkè shēngdòng dàjiā dōuhěn xǐhuan",
        wordChips = listOf("这位老师:Zhèwèilǎoshī", "大家:dàjiā", "生动:shēngdòng", "都很:dōuhěn", "讲课:jiǎngkè", "喜欢:xǐhuan"),
        correctAnswer = "这位老师,讲课,生动,大家,都很,喜欢",
        audioToSpeak = "这位老师讲课生动大家都很喜欢。"
    )
)
