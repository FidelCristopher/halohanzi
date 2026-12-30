package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 4: Pinjaman, Transfer & Sisa
 * Kosakata: 贷款 (dàikuǎn), 汇款 (huìkuǎn), 剩余 (shèngyú)
 */

val bab242Stage4Part1Exercises = listOf(
    Exercise(
        id = "u242_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们夫妻申请了银行贷款买新房",
        targetPinyin = "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng",
        targetTranslation = "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
        dialogueSpeakerText = "通过手机银行汇款几秒钟就到账",
        dialogueSpeakerPinyin = "Tōngguò shǒujī yínháng huìkuǎn jǐmiǎozhōng jiù dàozhàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("贷款:dàikuǎn", "了:le", "夫妻:fūqī", "银行:yínháng", "他们:Tāmen", "新房:xīnfáng", "申请:shēnqǐng", "买:mǎi"),
        correctAnswer = "他们,夫妻,申请,了,银行,贷款,买,新房",
        audioToSpeak = "他们夫妻申请了银行贷款买新房。"
    ),
    Exercise(
        id = "u242_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "通过手机银行汇款几秒钟就到账",
        targetPinyin = "Tōngguò shǒujī yínháng huìkuǎn jǐmiǎozhōng jiù dàozhàng",
        targetTranslation = "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik.",
        dialogueSpeakerText = "他们夫妻申请了银行贷款买新房",
        dialogueSpeakerPinyin = "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("就:jiù", "手机:shǒujī", "银行:yínháng", "汇款:huìkuǎn", "通过:Tōngguò", "到账:dàozhàng", "几秒钟:jǐmiǎozhōng"),
        correctAnswer = "通过,手机,银行,汇款,几秒钟,就,到账",
        audioToSpeak = "通过手机银行汇款几秒钟就到账。"
    ),
    Exercise(
        id = "u242_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们夫妻申请了银行贷款买新房",
        targetPinyin = "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng",
        targetTranslation = "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
        sentenceWithBlank = "____ 夫妻 申请 了 银行 贷款 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "新房:xīnfáng", "贷款:dàikuǎn", "了:le"),
        correctAnswer = "他们,新房",
        audioToSpeak = "他们夫妻申请了银行贷款买新房。"
    ),
    Exercise(
        id = "u242_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "通过手机银行汇款几秒钟就到账",
        targetPinyin = "Tōngguò shǒujī yínháng huìkuǎn jǐmiǎozhōng jiù dàozhàng",
        targetTranslation = "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik.",
        sentenceWithBlank = "____ 手机 银行 汇款 几秒钟 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("通过:Tōngguò", "到账:dàozhàng", "就:jiù", "手机:shǒujī"),
        correctAnswer = "通过,到账",
        audioToSpeak = "通过手机银行汇款几秒钟就到账。"
    ),
    Exercise(
        id = "u242_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贷款",
        targetPinyin = "dàikuǎn",
        targetTranslation = "pinjaman / kredit",
        correctAnswer = "pinjaman / kredit",
        audioToSpeak = "贷款",
        pictureOptions = listOf(
            PictureOption("u242_s4_p1_p1_1", "pinjaman / kredit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u242_s4_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s4_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u242_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u242_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇款",
        targetPinyin = "huìkuǎn",
        targetTranslation = "mengirim uang / transfer",
        correctAnswer = "mengirim uang / transfer",
        audioToSpeak = "汇款",
        pictureOptions = listOf(
            PictureOption("u242_s4_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s4_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u242_s4_p1_p2_1", "mengirim uang / transfer", "", R.drawable.art_yuan_currency, true),
            PictureOption("u242_s4_p1_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u242_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s4_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u242_s4_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u242_s4_p1_q3_pc1_opt2", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s4_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u242_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s4_p1_q3_pc2_opt2", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s4_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u242_s4_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s4_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u242_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s4_p1_q3_1", "贷款", "dàikuǎn", "pinjaman / kredit"),
            MatchPairItem("u242_s4_p1_q3_2", "汇款", "huìkuǎn", "mengirim uang / transfer"),
            MatchPairItem("u242_s4_p1_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s4_p1_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinjaman / kredit",
        sentenceWithBlank = "贷款 (________)",
        targetHanzi = "贷款",
        targetPinyin = "dàikuǎn",
        correctAnswer = "daikuan",
        keyboardKeys = listOf("d", "a", "i", "k", "u", "n", "e", "o", "b", "g", "h", "j"),
        audioToSpeak = "贷款"
    ),
    Exercise(
        id = "u242_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim uang / transfer",
        sentenceWithBlank = "汇款 (________)",
        targetHanzi = "汇款",
        targetPinyin = "huìkuǎn",
        correctAnswer = "huikuan",
        keyboardKeys = listOf("h", "u", "i", "k", "a", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "汇款"
    ),
    Exercise(
        id = "u242_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 夫妻 申请 了 银行 贷款 买 新房",
        targetPinyin = "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng",
        targetTranslation = "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
        options = listOf(
            "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
        audioToSpeak = "他们夫妻申请了银行贷款买新房。"
    ),
    Exercise(
        id = "u242_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过 手机 银行 汇款 几秒钟 就 到账",
        targetPinyin = "Tōngguò shǒujī yínháng huìkuǎn jǐmiǎozhōng jiù dàozhàng",
        targetTranslation = "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik.",
        options = listOf(
            "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik.",
        audioToSpeak = "通过手机银行汇款几秒钟就到账。"
    ),
    Exercise(
        id = "u242_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他们 夫妻 申请 了 银行 贷款 买 新房",
        targetPinyin = "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng",
        targetTranslation = "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
        sentenceWithBlank = "Arti dari 「贷款」 adalah ________.",
        options = listOf("membicarakan", "wawancara", "pinjaman", "bernegosiasi"),
        correctAnswer = "pinjaman",
        audioToSpeak = "他们夫妻申请了银行贷款买新房。"
    ),
    Exercise(
        id = "u242_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasangan suami istri itu mengajukan kredit bank untuk membeli rumah baru.",
        targetHanzi = "他们 夫妻 申请 了 银行 贷款 买 新房",
        targetPinyin = "Tāmen fūqī shēnqǐng le yínháng dàikuǎn mǎi xīnfáng",
        wordChips = listOf("贷款:dàikuǎn", "了:le", "夫妻:fūqī", "银行:yínháng", "他们:Tāmen", "新房:xīnfáng", "申请:shēnqǐng", "买:mǎi"),
        correctAnswer = "他们,夫妻,申请,了,银行,贷款,买,新房",
        illustrationRes = 0,
        audioToSpeak = "他们夫妻申请了银行贷款买新房。"
    ),
    Exercise(
        id = "u242_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Transfer uang lewat mobile banking masuk hanya dalam beberapa detik.",
        targetHanzi = "通过 手机 银行 汇款 几秒钟 就 到账",
        targetPinyin = "Tōngguò shǒujī yínháng huìkuǎn jǐmiǎozhōng jiù dàozhàng",
        wordChips = listOf("就:jiù", "手机:shǒujī", "银行:yínháng", "汇款:huìkuǎn", "通过:Tōngguò", "到账:dàozhàng", "几秒钟:jǐmiǎozhōng"),
        correctAnswer = "通过,手机,银行,汇款,几秒钟,就,到账",
        audioToSpeak = "通过手机银行汇款几秒钟就到账。"
    )
)

val bab242Stage4Part2Exercises = listOf(
    Exercise(
        id = "u242_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汇款",
        targetPinyin = "huìkuǎn",
        targetTranslation = "mengirim uang / transfer",
        correctAnswer = "mengirim uang / transfer",
        audioToSpeak = "汇款",
        pictureOptions = listOf(
            PictureOption("u242_s4_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s4_p2_p1_1", "mengirim uang / transfer", "", R.drawable.art_yuan_currency, true),
            PictureOption("u242_s4_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u242_s4_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u242_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剩余",
        targetPinyin = "shèngyú",
        targetTranslation = "tersisa / sisa",
        correctAnswer = "tersisa / sisa",
        audioToSpeak = "剩余",
        pictureOptions = listOf(
            PictureOption("u242_s4_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u242_s4_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u242_s4_p2_p2_1", "tersisa / sisa", "", R.drawable.art_two_friends, true),
            PictureOption("u242_s4_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u242_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s4_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u242_s4_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u242_s4_p2_q3_pc1_opt4", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s4_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u242_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s4_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u242_s4_p2_q3_pc2_opt1", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s4_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u242_s4_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u242_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s4_p2_q3_1", "汇款", "huìkuǎn", "mengirim uang / transfer"),
            MatchPairItem("u242_s4_p2_q3_2", "剩余", "shèngyú", "tersisa / sisa"),
            MatchPairItem("u242_s4_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s4_p2_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim uang / transfer",
        sentenceWithBlank = "汇款 (________)",
        targetHanzi = "汇款",
        targetPinyin = "huìkuǎn",
        correctAnswer = "huikuan",
        keyboardKeys = listOf("h", "u", "i", "k", "a", "n", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "汇款"
    ),
    Exercise(
        id = "u242_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersisa / sisa",
        sentenceWithBlank = "剩余 (________)",
        targetHanzi = "剩余",
        targetPinyin = "shèngyú",
        correctAnswer = "shengyu",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "y", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "剩余"
    ),
    Exercise(
        id = "u242_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "距离 考试 结束 还有 剩余 十 分钟",
        targetPinyin = "Jùlí kǎoshì jiéshù háiyǒu shèngyú shí fēnzhōng",
        targetTranslation = "Menjelang ujian selesai masih tersisa sepuluh menit.",
        options = listOf(
            "Menjelang ujian selesai masih tersisa sepuluh menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjelang ujian selesai masih tersisa sepuluh menit.",
        audioToSpeak = "距离考试结束还有剩余十分钟。"
    ),
    Exercise(
        id = "u242_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "剩余 的 饭菜 请 放进 冰箱 保鲜",
        targetPinyin = "Shèngyú de fàncài qǐng fàngjìn bīngxiāng bǎoxiān",
        targetTranslation = "Sisa makanan tolong masukkan ke kulkas agar tetap segar.",
        options = listOf(
            "Sisa makanan tolong masukkan ke kulkas agar tetap segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sisa makanan tolong masukkan ke kulkas agar tetap segar.",
        audioToSpeak = "剩余的饭菜请放进冰箱保鲜。"
    ),
    Exercise(
        id = "u242_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "距离 考试 结束 还有 剩余 十 分钟",
        targetPinyin = "Jùlí kǎoshì jiéshù háiyǒu shèngyú shí fēnzhōng",
        targetTranslation = "Menjelang ujian selesai masih tersisa sepuluh menit.",
        sentenceWithBlank = "Arti dari 「汇款」 adalah ________.",
        options = listOf("membicarakan", "bernegosiasi", "mengirim uang", "wawancara"),
        correctAnswer = "mengirim uang",
        audioToSpeak = "距离考试结束还有剩余十分钟。"
    ),
    Exercise(
        id = "u242_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjelang ujian selesai masih tersisa sepuluh menit.",
        targetHanzi = "距离 考试 结束 还有 剩余 十 分钟",
        targetPinyin = "Jùlí kǎoshì jiéshù háiyǒu shèngyú shí fēnzhōng",
        wordChips = listOf("剩余:shèngyú", "距离:Jùlí", "还有:háiyǒu", "考试:kǎoshì", "分钟:fēnzhōng", "结束:jiéshù", "十:shí"),
        correctAnswer = "距离,考试,结束,还有,剩余,十,分钟",
        illustrationRes = 0,
        audioToSpeak = "距离考试结束还有剩余十分钟。"
    ),
    Exercise(
        id = "u242_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sisa makanan tolong masukkan ke kulkas agar tetap segar.",
        targetHanzi = "剩余 的 饭菜 请 放进 冰箱 保鲜",
        targetPinyin = "Shèngyú de fàncài qǐng fàngjìn bīngxiāng bǎoxiān",
        wordChips = listOf("剩余:Shèngyú", "饭菜:fàncài", "的:de", "请:qǐng", "冰箱:bīngxiāng", "放进:fàngjìn", "保鲜:bǎoxiān"),
        correctAnswer = "剩余,的,饭菜,请,放进,冰箱,保鲜",
        audioToSpeak = "剩余的饭菜请放进冰箱保鲜。"
    )
)
