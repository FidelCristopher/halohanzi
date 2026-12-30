package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 5: Selama Bertahun-tahun, Menggantikan & Keahlian
 * Kosakata: 历年 (lìnián), 取代 (qǔdài), 特长 (tècháng)
 */

val bab260Stage5Part1Exercises = listOf(
    Exercise(
        id = "u260_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "考前多做历年真题能熟悉考试题型",
        targetPinyin = "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng",
        targetTranslation = "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
        dialogueSpeakerText = "移动支付已经逐渐取代了现金付款",
        dialogueSpeakerPinyin = "Yídòng zhīfù yǐjīng zhújiàn qǔdài le xiànjīn fùkuǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("考前:Kǎoqián", "历年:lìnián", "题型:tíxíng", "熟悉:shúxī", "能:néng", "考试:kǎoshì", "真题:zhēntí", "多做:duōzuò"),
        correctAnswer = "考前,多做,历年,真题,能,熟悉,考试,题型",
        audioToSpeak = "考前多做历年真题能熟悉考试题型。"
    ),
    Exercise(
        id = "u260_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "移动支付已经逐渐取代了现金付款",
        targetPinyin = "Yídòng zhīfù yǐjīng zhújiàn qǔdài le xiànjīn fùkuǎn",
        targetTranslation = "Pembayaran digital perlahan sudah menggantikan pembayaran tunai.",
        dialogueSpeakerText = "考前多做历年真题能熟悉考试题型",
        dialogueSpeakerPinyin = "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("取代:qǔdài", "已经:yǐjīng", "逐渐:zhújiàn", "移动:Yídòng", "了:le", "支付:zhīfù", "付款:fùkuǎn", "现金:xiànjīn"),
        correctAnswer = "移动,支付,已经,逐渐,取代,了,现金,付款",
        audioToSpeak = "移动支付已经逐渐取代了现金付款。"
    ),
    Exercise(
        id = "u260_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "考前多做历年真题能熟悉考试题型",
        targetPinyin = "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng",
        targetTranslation = "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
        sentenceWithBlank = "____ 多做 历年 真题 能 熟悉 考试 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("考前:Kǎoqián", "题型:tíxíng", "历年:lìnián", "熟悉:shúxī"),
        correctAnswer = "考前,题型",
        audioToSpeak = "考前多做历年真题能熟悉考试题型。"
    ),
    Exercise(
        id = "u260_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "移动支付已经逐渐取代了现金付款",
        targetPinyin = "Yídòng zhīfù yǐjīng zhújiàn qǔdài le xiànjīn fùkuǎn",
        targetTranslation = "Pembayaran digital perlahan sudah menggantikan pembayaran tunai.",
        sentenceWithBlank = "____ 支付 已经 逐渐 取代 了 现金 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("移动:Yídòng", "付款:fùkuǎn", "取代:qǔdài", "已经:yǐjīng"),
        correctAnswer = "移动,付款",
        audioToSpeak = "移动支付已经逐渐取代了现金付款。"
    ),
    Exercise(
        id = "u260_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "历年",
        targetPinyin = "lìnián",
        targetTranslation = "tahun-tahun sebelumnya",
        correctAnswer = "tahun-tahun sebelumnya",
        audioToSpeak = "历年",
        pictureOptions = listOf(
            PictureOption("u260_s5_p1_p1_1", "tahun-tahun sebelumnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u260_s5_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u260_s5_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u260_s5_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u260_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取代",
        targetPinyin = "qǔdài",
        targetTranslation = "menggantikan",
        correctAnswer = "menggantikan",
        audioToSpeak = "取代",
        pictureOptions = listOf(
            PictureOption("u260_s5_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u260_s5_p1_p2_1", "menggantikan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u260_s5_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u260_s5_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u260_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s5_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u260_s5_p1_q3_pc1_opt1", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s5_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u260_s5_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u260_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s5_p1_q3_pc2_opt3", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s5_p1_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u260_s5_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u260_s5_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u260_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s5_p1_q3_1", "历年", "lìnián", "tahun-tahun sebelumnya"),
            MatchPairItem("u260_s5_p1_q3_2", "取代", "qǔdài", "menggantikan"),
            MatchPairItem("u260_s5_p1_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s5_p1_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun-tahun sebelumnya",
        sentenceWithBlank = "历年 (________)",
        targetHanzi = "历年",
        targetPinyin = "lìnián",
        correctAnswer = "linian",
        keyboardKeys = listOf("l", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "历年"
    ),
    Exercise(
        id = "u260_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantikan",
        sentenceWithBlank = "取代 (________)",
        targetHanzi = "取代",
        targetPinyin = "qǔdài",
        correctAnswer = "qudai",
        keyboardKeys = listOf("q", "u", "d", "a", "i", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "取代"
    ),
    Exercise(
        id = "u260_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考前 多做 历年 真题 能 熟悉 考试 题型",
        targetPinyin = "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng",
        targetTranslation = "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
        options = listOf(
            "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
        audioToSpeak = "考前多做历年真题能熟悉考试题型。"
    ),
    Exercise(
        id = "u260_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "移动 支付 已经 逐渐 取代 了 现金 付款",
        targetPinyin = "Yídòng zhīfù yǐjīng zhújiàn qǔdài le xiànjīn fùkuǎn",
        targetTranslation = "Pembayaran digital perlahan sudah menggantikan pembayaran tunai.",
        options = listOf(
            "Pembayaran digital perlahan sudah menggantikan pembayaran tunai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pembayaran digital perlahan sudah menggantikan pembayaran tunai.",
        audioToSpeak = "移动支付已经逐渐取代了现金付款。"
    ),
    Exercise(
        id = "u260_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "考前 多做 历年 真题 能 熟悉 考试 题型",
        targetPinyin = "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng",
        targetTranslation = "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
        sentenceWithBlank = "Arti dari 「历年」 adalah ________.",
        options = listOf("peradaban", "situs bersejarah", "benda cagar budaya", "tahun-tahun sebelumnya"),
        correctAnswer = "tahun-tahun sebelumnya",
        audioToSpeak = "考前多做历年真题能熟悉考试题型。"
    ),
    Exercise(
        id = "u260_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ujian, banyak berlatih soal tahun-tahun lalu membantu mengenali pola soal.",
        targetHanzi = "考前 多做 历年 真题 能 熟悉 考试 题型",
        targetPinyin = "Kǎoqián duōzuò lìnián zhēntí néng shúxī kǎoshì tíxíng",
        wordChips = listOf("考前:Kǎoqián", "历年:lìnián", "题型:tíxíng", "熟悉:shúxī", "能:néng", "考试:kǎoshì", "真题:zhēntí", "多做:duōzuò"),
        correctAnswer = "考前,多做,历年,真题,能,熟悉,考试,题型",
        illustrationRes = 0,
        audioToSpeak = "考前多做历年真题能熟悉考试题型。"
    ),
    Exercise(
        id = "u260_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pembayaran digital perlahan sudah menggantikan pembayaran tunai.",
        targetHanzi = "移动 支付 已经 逐渐 取代 了 现金 付款",
        targetPinyin = "Yídòng zhīfù yǐjīng zhújiàn qǔdài le xiànjīn fùkuǎn",
        wordChips = listOf("取代:qǔdài", "已经:yǐjīng", "逐渐:zhújiàn", "移动:Yídòng", "了:le", "支付:zhīfù", "付款:fùkuǎn", "现金:xiànjīn"),
        correctAnswer = "移动,支付,已经,逐渐,取代,了,现金,付款",
        audioToSpeak = "移动支付已经逐渐取代了现金付款。"
    )
)

val bab260Stage5Part2Exercises = listOf(
    Exercise(
        id = "u260_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "取代",
        targetPinyin = "qǔdài",
        targetTranslation = "menggantikan",
        correctAnswer = "menggantikan",
        audioToSpeak = "取代",
        pictureOptions = listOf(
            PictureOption("u260_s5_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u260_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u260_s5_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u260_s5_p2_p1_1", "menggantikan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u260_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特长",
        targetPinyin = "tècháng",
        targetTranslation = "bakat / keahlian khusus",
        correctAnswer = "bakat / keahlian khusus",
        audioToSpeak = "特长",
        pictureOptions = listOf(
            PictureOption("u260_s5_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u260_s5_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u260_s5_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u260_s5_p2_p2_1", "bakat / keahlian khusus", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u260_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s5_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u260_s5_p2_q3_pc1_opt3", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s5_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u260_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u260_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s5_p2_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u260_s5_p2_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u260_s5_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u260_s5_p2_q3_pc2_opt1", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u260_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s5_p2_q3_1", "取代", "qǔdài", "menggantikan"),
            MatchPairItem("u260_s5_p2_q3_2", "特长", "tècháng", "bakat / keahlian khusus"),
            MatchPairItem("u260_s5_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s5_p2_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggantikan",
        sentenceWithBlank = "取代 (________)",
        targetHanzi = "取代",
        targetPinyin = "qǔdài",
        correctAnswer = "qudai",
        keyboardKeys = listOf("q", "u", "d", "a", "i", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "取代"
    ),
    Exercise(
        id = "u260_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakat / keahlian khusus",
        sentenceWithBlank = "特长 (________)",
        targetHanzi = "特长",
        targetPinyin = "tècháng",
        correctAnswer = "techang",
        keyboardKeys = listOf("t", "e", "c", "h", "a", "n", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "特长"
    ),
    Exercise(
        id = "u260_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 孩子 都有 自己 独特的 兴趣 和 特长",
        targetPinyin = "Měigè háizi dōuyǒu zìjǐ dútède xìngqù hé tècháng",
        targetTranslation = "Setiap anak memiliki minat dan keahlian uniknya masing-masing.",
        options = listOf(
            "Setiap anak memiliki minat dan keahlian uniknya masing-masing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap anak memiliki minat dan keahlian uniknya masing-masing.",
        audioToSpeak = "每个孩子都有自己独特的兴趣和特长。"
    ),
    Exercise(
        id = "u260_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电子书 很 方便 但 无法 完全 取代 纸质书",
        targetPinyin = "Diànzǐshū hěn fāngbiàn dàn wúfǎ wánquán qǔdài zhǐzhìshū",
        targetTranslation = "Buku elektronik praktis, tapi tidak bisa sepenuhnya menggantikan buku cetak.",
        options = listOf(
            "Buku elektronik praktis, tapi tidak bisa sepenuhnya menggantikan buku cetak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Buku elektronik praktis, tapi tidak bisa sepenuhnya menggantikan buku cetak.",
        audioToSpeak = "电子书很方便但无法完全取代纸质书。"
    ),
    Exercise(
        id = "u260_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每个 孩子 都有 自己 独特的 兴趣 和 特长",
        targetPinyin = "Měigè háizi dōuyǒu zìjǐ dútède xìngqù hé tècháng",
        targetTranslation = "Setiap anak memiliki minat dan keahlian uniknya masing-masing.",
        sentenceWithBlank = "Arti dari 「取代」 adalah ________.",
        options = listOf("peradaban", "situs bersejarah", "menggantikan", "benda cagar budaya"),
        correctAnswer = "menggantikan",
        audioToSpeak = "每个孩子都有自己独特的兴趣和特长。"
    ),
    Exercise(
        id = "u260_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anak memiliki minat dan keahlian uniknya masing-masing.",
        targetHanzi = "每个 孩子 都有 自己 独特的 兴趣 和 特长",
        targetPinyin = "Měigè háizi dōuyǒu zìjǐ dútède xìngqù hé tècháng",
        wordChips = listOf("和:hé", "孩子:háizi", "特长:tècháng", "独特的:dútède", "自己:zìjǐ", "都有:dōuyǒu", "每个:Měigè", "兴趣:xìngqù"),
        correctAnswer = "每个,孩子,都有,自己,独特的,兴趣,和,特长",
        illustrationRes = 0,
        audioToSpeak = "每个孩子都有自己独特的兴趣和特长。"
    ),
    Exercise(
        id = "u260_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Buku elektronik praktis, tapi tidak bisa sepenuhnya menggantikan buku cetak.",
        targetHanzi = "电子书 很 方便 但 无法 完全 取代 纸质书",
        targetPinyin = "Diànzǐshū hěn fāngbiàn dàn wúfǎ wánquán qǔdài zhǐzhìshū",
        wordChips = listOf("无法:wúfǎ", "电子书:Diànzǐshū", "完全:wánquán", "取代:qǔdài", "方便:fāngbiàn", "但:dàn", "很:hěn", "纸质书:zhǐzhìshū"),
        correctAnswer = "电子书,很,方便,但,无法,完全,取代,纸质书",
        audioToSpeak = "电子书很方便但无法完全取代纸质书。"
    )
)
