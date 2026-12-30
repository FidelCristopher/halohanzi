package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 6: Kosakata & Mulai
 * Kosakata: 词 (cí), 开始 (kāishǐ)
 */

val bab24Stage6Part1Exercises = listOf(
    Exercise(
        id = "u24_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天学了十个新词",
        targetPinyin = "Jīntiān xuéle shígè xīn cí",
        targetTranslation = "Hari ini belajar sepuluh kata baru.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "学了:xuéle", "词:cí", "十个:shígè", "新:xīn"),
        correctAnswer = "今天,学了,十个,新,词",
        audioToSpeak = "今天学了十个新词。"
    ),
    Exercise(
        id = "u24_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛马上要开始了",
        targetPinyin = "Bǐsài mǎshàng yào kāishǐ le",
        targetTranslation = "Pertandingan sebentar lagi akan dimulai.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开始:kāishǐ", "要:yào", "了:le", "马上:mǎshàng", "比赛:Bǐsài"),
        correctAnswer = "比赛,马上,要,开始,了",
        audioToSpeak = "比赛马上要开始了。"
    ),
    Exercise(
        id = "u24_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天学了十个新词",
        targetPinyin = "Jīntiān xuéle shígè xīn cí",
        targetTranslation = "Hari ini belajar sepuluh kata baru.",
        sentenceWithBlank = "____ 学了 十个 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "词:cí", "学了:xuéle", "十个:shígè"),
        correctAnswer = "今天,词",
        audioToSpeak = "今天学了十个新词。"
    ),
    Exercise(
        id = "u24_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛马上要开始了",
        targetPinyin = "Bǐsài mǎshàng yào kāishǐ le",
        targetTranslation = "Pertandingan sebentar lagi akan dimulai.",
        sentenceWithBlank = "____ 马上 要 开始 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "了:le", "开始:kāishǐ", "要:yào"),
        correctAnswer = "比赛,了",
        audioToSpeak = "比赛马上要开始了。"
    ),
    Exercise(
        id = "u24_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词",
        targetPinyin = "cí",
        targetTranslation = "kata / kosakata",
        correctAnswer = "kata / kosakata",
        audioToSpeak = "词",
        pictureOptions = listOf(
            PictureOption("u24_s6_p1_p1_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s6_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u24_s6_p1_p1_1", "kata / kosakata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u24_s6_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u24_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开始",
        targetPinyin = "kāishǐ",
        targetTranslation = "mulai",
        correctAnswer = "mulai",
        audioToSpeak = "开始",
        pictureOptions = listOf(
            PictureOption("u24_s6_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u24_s6_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u24_s6_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u24_s6_p1_p2_1", "mulai", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u24_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s6_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u24_s6_p1_q3_pc1_opt4", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s6_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u24_s6_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u24_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s6_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u24_s6_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u24_s6_p1_q3_pc2_opt4", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s6_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u24_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s6_p1_q3_1", "词", "cí", "kata / kosakata"),
            MatchPairItem("u24_s6_p1_q3_2", "开始", "kāishǐ", "mulai"),
            MatchPairItem("u24_s6_p1_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s6_p1_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata / kosakata",
        sentenceWithBlank = "词 (________)",
        targetHanzi = "词",
        targetPinyin = "cí",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "词"
    ),
    Exercise(
        id = "u24_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai",
        sentenceWithBlank = "开始 (________)",
        targetHanzi = "开始",
        targetPinyin = "kāishǐ",
        correctAnswer = "kaishi",
        keyboardKeys = listOf("k", "a", "i", "s", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "开始"
    ),
    Exercise(
        id = "u24_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 学了 十个 新 词",
        targetPinyin = "Jīntiān xuéle shígè xīn cí",
        targetTranslation = "Hari ini belajar sepuluh kata baru.",
        options = listOf(
            "Hari ini belajar sepuluh kata baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini belajar sepuluh kata baru.",
        audioToSpeak = "今天学了十个新词。"
    ),
    Exercise(
        id = "u24_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 马上 要 开始 了",
        targetPinyin = "Bǐsài mǎshàng yào kāishǐ le",
        targetTranslation = "Pertandingan sebentar lagi akan dimulai.",
        options = listOf(
            "Pertandingan sebentar lagi akan dimulai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertandingan sebentar lagi akan dimulai.",
        audioToSpeak = "比赛马上要开始了。"
    ),
    Exercise(
        id = "u24_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 学了 十个 新 词",
        targetPinyin = "Jīntiān xuéle shígè xīn cí",
        targetTranslation = "Hari ini belajar sepuluh kata baru.",
        sentenceWithBlank = "Hari ini belajar sepuluh ________ baru.",
        options = listOf("ruang kelas", "SMA", "kata", "kelas"),
        correctAnswer = "kata",
        audioToSpeak = "今天学了十个新词。"
    ),
    Exercise(
        id = "u24_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini belajar sepuluh kata baru.",
        targetHanzi = "今天 学了 十个 新 词",
        targetPinyin = "Jīntiān xuéle shígè xīn cí",
        wordChips = listOf("今天:Jīntiān", "学了:xuéle", "词:cí", "十个:shígè", "新:xīn"),
        correctAnswer = "今天,学了,十个,新,词",
        illustrationRes = 0,
        audioToSpeak = "今天学了十个新词。"
    ),
    Exercise(
        id = "u24_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pertandingan sebentar lagi akan dimulai.",
        targetHanzi = "比赛 马上 要 开始 了",
        targetPinyin = "Bǐsài mǎshàng yào kāishǐ le",
        wordChips = listOf("开始:kāishǐ", "要:yào", "了:le", "马上:mǎshàng", "比赛:Bǐsài"),
        correctAnswer = "比赛,马上,要,开始,了",
        audioToSpeak = "比赛马上要开始了。"
    )
)

val bab24Stage6Part2Exercises = listOf(
    Exercise(
        id = "u24_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词",
        targetPinyin = "cí",
        targetTranslation = "kata / kosakata",
        correctAnswer = "kata / kosakata",
        audioToSpeak = "词",
        pictureOptions = listOf(
            PictureOption("u24_s6_p2_p1_1", "kata / kosakata", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u24_s6_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u24_s6_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u24_s6_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u24_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开始",
        targetPinyin = "kāishǐ",
        targetTranslation = "mulai",
        correctAnswer = "mulai",
        audioToSpeak = "开始",
        pictureOptions = listOf(
            PictureOption("u24_s6_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u24_s6_p2_p2_1", "mulai", "", R.drawable.art_nature_flower, true),
            PictureOption("u24_s6_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u24_s6_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u24_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s6_p2_q3_pc1_opt2", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s6_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u24_s6_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u24_s6_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u24_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s6_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u24_s6_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u24_s6_p2_q3_pc2_opt2", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s6_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u24_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s6_p2_q3_1", "词", "cí", "kata / kosakata"),
            MatchPairItem("u24_s6_p2_q3_2", "开始", "kāishǐ", "mulai"),
            MatchPairItem("u24_s6_p2_q3_3", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s6_p2_q3_4", "班", "bān", "kelas / rombongan")
        )
    ),
    Exercise(
        id = "u24_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata / kosakata",
        sentenceWithBlank = "词 (________)",
        targetHanzi = "词",
        targetPinyin = "cí",
        correctAnswer = "ci",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "词"
    ),
    Exercise(
        id = "u24_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai",
        sentenceWithBlank = "开始 (________)",
        targetHanzi = "开始",
        targetPinyin = "kāishǐ",
        correctAnswer = "kaishi",
        keyboardKeys = listOf("k", "a", "i", "s", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "开始"
    ),
    Exercise(
        id = "u24_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请用 这个 新词 造一 个 句子",
        targetPinyin = "Qǐngyòng zhège xīncí zàoyí gè jùzi",
        targetTranslation = "Silakan buat satu kalimat menggunakan kata baru ini.",
        options = listOf(
            "Silakan buat satu kalimat menggunakan kata baru ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan buat satu kalimat menggunakan kata baru ini.",
        audioToSpeak = "请用这个新词造一个句子。"
    ),
    Exercise(
        id = "u24_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从今天 开始我 每天 坚持 读 中文",
        targetPinyin = "Cóngjīntiān kāishǐwǒ měitiān jiānchí dú Zhōngwén",
        targetTranslation = "Mulai hari ini saya rutin membaca Mandarin setiap hari.",
        options = listOf(
            "Mulai hari ini saya rutin membaca Mandarin setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mulai hari ini saya rutin membaca Mandarin setiap hari.",
        audioToSpeak = "从今天开始我每天坚持读中文。"
    ),
    Exercise(
        id = "u24_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请用 这个 新词 造一 个 句子",
        targetPinyin = "Qǐngyòng zhège xīncí zàoyí gè jùzi",
        targetTranslation = "Silakan buat satu kalimat menggunakan kata baru ini.",
        sentenceWithBlank = "Silakan buat satu kalimat menggunakan ________ baru ini.",
        options = listOf("SMA", "kata", "ruang kelas", "kelas"),
        correctAnswer = "kata",
        audioToSpeak = "请用这个新词造一个句子。"
    ),
    Exercise(
        id = "u24_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan buat satu kalimat menggunakan kata baru ini.",
        targetHanzi = "请用 这个 新词 造一 个 句子",
        targetPinyin = "Qǐngyòng zhège xīncí zàoyí gè jùzi",
        wordChips = listOf("这个:zhège", "个:gè", "句子:jùzi", "造一:zàoyí", "新词:xīncí", "请用:Qǐngyòng"),
        correctAnswer = "请用,这个,新词,造一,个,句子",
        illustrationRes = 0,
        audioToSpeak = "请用这个新词造一个句子。"
    ),
    Exercise(
        id = "u24_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mulai hari ini saya rutin membaca Mandarin setiap hari.",
        targetHanzi = "从今天 开始我 每天 坚持 读 中文",
        targetPinyin = "Cóngjīntiān kāishǐwǒ měitiān jiānchí dú Zhōngwén",
        wordChips = listOf("开始我:kāishǐwǒ", "读:dú", "坚持:jiānchí", "每天:měitiān", "中文:Zhōngwén", "从今天:Cóngjīntiān"),
        correctAnswer = "从今天,开始我,每天,坚持,读,中文",
        audioToSpeak = "从今天开始我每天坚持读中文。"
    )
)
