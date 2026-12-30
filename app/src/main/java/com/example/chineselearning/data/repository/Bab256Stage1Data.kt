package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 1: Gelar, Pembimbing & Lanjut Studi
 * Kosakata: 学位 (xuéwèi), 导师 (dǎoshī), 升学 (shēngxué)
 */

val bab256Stage1Part1Exercises = listOf(
    Exercise(
        id = "u256_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐明年夏天就拿到硕士学位了",
        targetPinyin = "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le",
        targetTranslation = "Musim panas tahun depan kakak sudah meraih gelar magister.",
        dialogueSpeakerText = "我的论文导师对学术研究非常严谨",
        dialogueSpeakerPinyin = "Wǒde lùnwén dǎoshī duì xuéshù yánjiū fēicháng yánjǐn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("夏天:xiàtiān", "姐姐:Jiějie", "拿到:nádào", "明年:míngnián", "就:jiù", "了:le", "学位:xuéwèi", "硕士:shuòshì"),
        correctAnswer = "姐姐,明年,夏天,就,拿到,硕士,学位,了",
        audioToSpeak = "姐姐明年夏天就拿到硕士学位了。"
    ),
    Exercise(
        id = "u256_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我的论文导师对学术研究非常严谨",
        targetPinyin = "Wǒde lùnwén dǎoshī duì xuéshù yánjiū fēicháng yánjǐn",
        targetTranslation = "Dosen pembimbing skripsi saya sangat teliti dalam penelitian.",
        dialogueSpeakerText = "姐姐明年夏天就拿到硕士学位了",
        dialogueSpeakerPinyin = "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("研究:yánjiū", "学术:xuéshù", "严谨:yánjǐn", "论文:lùnwén", "对:duì", "导师:dǎoshī", "非常:fēicháng", "我的:Wǒde"),
        correctAnswer = "我的,论文,导师,对,学术,研究,非常,严谨",
        audioToSpeak = "我的论文导师对学术研究非常严谨。"
    ),
    Exercise(
        id = "u256_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐明年夏天就拿到硕士学位了",
        targetPinyin = "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le",
        targetTranslation = "Musim panas tahun depan kakak sudah meraih gelar magister.",
        sentenceWithBlank = "____ 明年 夏天 就 拿到 硕士 学位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "了:le", "夏天:xiàtiān", "拿到:nádào"),
        correctAnswer = "姐姐,了",
        audioToSpeak = "姐姐明年夏天就拿到硕士学位了。"
    ),
    Exercise(
        id = "u256_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我的论文导师对学术研究非常严谨",
        targetPinyin = "Wǒde lùnwén dǎoshī duì xuéshù yánjiū fēicháng yánjǐn",
        targetTranslation = "Dosen pembimbing skripsi saya sangat teliti dalam penelitian.",
        sentenceWithBlank = "____ 论文 导师 对 学术 研究 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我的:Wǒde", "严谨:yánjǐn", "研究:yánjiū", "学术:xuéshù"),
        correctAnswer = "我的,严谨",
        audioToSpeak = "我的论文导师对学术研究非常严谨。"
    ),
    Exercise(
        id = "u256_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s1_p1_p1_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u256_s1_p1_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u256_s1_p1_p1_1", "gelar akademik", "", R.drawable.art_edu_school, true),
            PictureOption("u256_s1_p1_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u256_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s1_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u256_s1_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u256_s1_p1_p2_1", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s1_p1_p2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u256_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升学",
        targetPinyin = "shēngxué",
        targetTranslation = "melanjutkan studi",
        correctAnswer = "melanjutkan studi",
        audioToSpeak = "升学",
        pictureOptions = listOf(
            PictureOption("u256_s1_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u256_s1_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u256_s1_p1_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u256_s1_p1_q3_pc1_opt1", "melanjutkan studi", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u256_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初等",
        targetPinyin = "chūděng",
        targetTranslation = "tingkat dasar",
        correctAnswer = "tingkat dasar",
        audioToSpeak = "初等",
        pictureOptions = listOf(
            PictureOption("u256_s1_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u256_s1_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u256_s1_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u256_s1_p1_q3_pc2_opt2", "tingkat dasar", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u256_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s1_p1_q3_1", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s1_p1_q3_2", "导师", "dǎoshī", "dosen pembimbing"),
            MatchPairItem("u256_s1_p1_q3_3", "升学", "shēngxué", "melanjutkan studi"),
            MatchPairItem("u256_s1_p1_q3_4", "初等", "chūděng", "tingkat dasar")
        )
    ),
    Exercise(
        id = "u256_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelar akademik",
        sentenceWithBlank = "学位 (________)",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        correctAnswer = "xuewei",
        keyboardKeys = listOf("x", "u", "e", "w", "i", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "学位"
    ),
    Exercise(
        id = "u256_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dosen pembimbing",
        sentenceWithBlank = "导师 (________)",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        correctAnswer = "daoshi",
        keyboardKeys = listOf("d", "a", "o", "s", "h", "i", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "导师"
    ),
    Exercise(
        id = "u256_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 明年 夏天 就 拿到 硕士 学位 了",
        targetPinyin = "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le",
        targetTranslation = "Musim panas tahun depan kakak sudah meraih gelar magister.",
        options = listOf(
            "Musim panas tahun depan kakak sudah meraih gelar magister.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas tahun depan kakak sudah meraih gelar magister.",
        audioToSpeak = "姐姐明年夏天就拿到硕士学位了。"
    ),
    Exercise(
        id = "u256_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我的 论文 导师 对 学术 研究 非常 严谨",
        targetPinyin = "Wǒde lùnwén dǎoshī duì xuéshù yánjiū fēicháng yánjǐn",
        targetTranslation = "Dosen pembimbing skripsi saya sangat teliti dalam penelitian.",
        options = listOf(
            "Dosen pembimbing skripsi saya sangat teliti dalam penelitian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dosen pembimbing skripsi saya sangat teliti dalam penelitian.",
        audioToSpeak = "我的论文导师对学术研究非常严谨。"
    ),
    Exercise(
        id = "u256_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 明年 夏天 就 拿到 硕士 学位 了",
        targetPinyin = "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le",
        targetTranslation = "Musim panas tahun depan kakak sudah meraih gelar magister.",
        sentenceWithBlank = "Arti dari 「学位」 adalah ________.",
        options = listOf("dosen pembimbing", "gelar akademik", "tingkat dasar", "melanjutkan studi"),
        correctAnswer = "gelar akademik",
        audioToSpeak = "姐姐明年夏天就拿到硕士学位了。"
    ),
    Exercise(
        id = "u256_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas tahun depan kakak sudah meraih gelar magister.",
        targetHanzi = "姐姐 明年 夏天 就 拿到 硕士 学位 了",
        targetPinyin = "Jiějie míngnián xiàtiān jiù nádào shuòshì xuéwèi le",
        wordChips = listOf("夏天:xiàtiān", "姐姐:Jiějie", "拿到:nádào", "明年:míngnián", "就:jiù", "了:le", "学位:xuéwèi", "硕士:shuòshì"),
        correctAnswer = "姐姐,明年,夏天,就,拿到,硕士,学位,了",
        illustrationRes = 0,
        audioToSpeak = "姐姐明年夏天就拿到硕士学位了。"
    ),
    Exercise(
        id = "u256_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dosen pembimbing skripsi saya sangat teliti dalam penelitian.",
        targetHanzi = "我的 论文 导师 对 学术 研究 非常 严谨",
        targetPinyin = "Wǒde lùnwén dǎoshī duì xuéshù yánjiū fēicháng yánjǐn",
        wordChips = listOf("研究:yánjiū", "学术:xuéshù", "严谨:yánjǐn", "论文:lùnwén", "对:duì", "导师:dǎoshī", "非常:fēicháng", "我的:Wǒde"),
        correctAnswer = "我的,论文,导师,对,学术,研究,非常,严谨",
        audioToSpeak = "我的论文导师对学术研究非常严谨。"
    )
)

val bab256Stage1Part2Exercises = listOf(
    Exercise(
        id = "u256_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        targetTranslation = "dosen pembimbing",
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "导师",
        pictureOptions = listOf(
            PictureOption("u256_s1_p2_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u256_s1_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u256_s1_p2_p1_1", "dosen pembimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u256_s1_p2_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u256_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "升学",
        targetPinyin = "shēngxué",
        targetTranslation = "melanjutkan studi",
        correctAnswer = "melanjutkan studi",
        audioToSpeak = "升学",
        pictureOptions = listOf(
            PictureOption("u256_s1_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u256_s1_p2_p2_1", "melanjutkan studi", "", R.drawable.art_edu_study, true),
            PictureOption("u256_s1_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u256_s1_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u256_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学位",
        targetPinyin = "xuéwèi",
        targetTranslation = "gelar akademik",
        correctAnswer = "gelar akademik",
        audioToSpeak = "学位",
        pictureOptions = listOf(
            PictureOption("u256_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u256_s1_p2_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u256_s1_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u256_s1_p2_q3_pc1_opt2", "gelar akademik", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u256_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初等",
        targetPinyin = "chūděng",
        targetTranslation = "tingkat dasar",
        correctAnswer = "tingkat dasar",
        audioToSpeak = "初等",
        pictureOptions = listOf(
            PictureOption("u256_s1_p2_q3_pc2_opt1", "tingkat dasar", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u256_s1_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u256_s1_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u256_s1_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u256_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u256_s1_p2_q3_1", "导师", "dǎoshī", "dosen pembimbing"),
            MatchPairItem("u256_s1_p2_q3_2", "升学", "shēngxué", "melanjutkan studi"),
            MatchPairItem("u256_s1_p2_q3_3", "学位", "xuéwèi", "gelar akademik"),
            MatchPairItem("u256_s1_p2_q3_4", "初等", "chūděng", "tingkat dasar")
        )
    ),
    Exercise(
        id = "u256_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dosen pembimbing",
        sentenceWithBlank = "导师 (________)",
        targetHanzi = "导师",
        targetPinyin = "dǎoshī",
        correctAnswer = "daoshi",
        keyboardKeys = listOf("d", "a", "o", "s", "h", "i", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "导师"
    ),
    Exercise(
        id = "u256_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melanjutkan studi",
        sentenceWithBlank = "升学 (________)",
        targetHanzi = "升学",
        targetPinyin = "shēngxué",
        correctAnswer = "shengxue",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "x", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "升学"
    ),
    Exercise(
        id = "u256_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "初三 学生 最近 都在 认真 准备 升学 考试",
        targetPinyin = "Chūsān xuésheng zuìjìn dōuzài rènzhēn zhǔnbèi shēngxué kǎoshì",
        targetTranslation = "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut.",
        options = listOf(
            "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut.",
        audioToSpeak = "初三学生最近都在认真准备升学考试。"
    ),
    Exercise(
        id = "u256_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 论文 难题 可以 随时 请教 导师",
        targetPinyin = "Yùdào lùnwén nántí kěyǐ suíshí qǐngjiào dǎoshī",
        targetTranslation = "Jika menemui kesulitan skripsi, bisa berkonsultasi ke pembimbing kapan saja.",
        options = listOf(
            "Jika menemui kesulitan skripsi, bisa berkonsultasi ke pembimbing kapan saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika menemui kesulitan skripsi, bisa berkonsultasi ke pembimbing kapan saja.",
        audioToSpeak = "遇到论文难题可以随时请教导师。"
    ),
    Exercise(
        id = "u256_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "初三 学生 最近 都在 认真 准备 升学 考试",
        targetPinyin = "Chūsān xuésheng zuìjìn dōuzài rènzhēn zhǔnbèi shēngxué kǎoshì",
        targetTranslation = "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut.",
        sentenceWithBlank = "Arti dari 「导师」 adalah ________.",
        options = listOf("melanjutkan studi", "tingkat dasar", "gelar akademik", "dosen pembimbing"),
        correctAnswer = "dosen pembimbing",
        audioToSpeak = "初三学生最近都在认真准备升学考试。"
    ),
    Exercise(
        id = "u256_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut.",
        targetHanzi = "初三 学生 最近 都在 认真 准备 升学 考试",
        targetPinyin = "Chūsān xuésheng zuìjìn dōuzài rènzhēn zhǔnbèi shēngxué kǎoshì",
        wordChips = listOf("都在:dōuzài", "认真:rènzhēn", "准备:zhǔnbèi", "初三:Chūsān", "考试:kǎoshì", "学生:xuésheng", "最近:zuìjìn", "升学:shēngxué"),
        correctAnswer = "初三,学生,最近,都在,认真,准备,升学,考试",
        illustrationRes = 0,
        audioToSpeak = "初三学生最近都在认真准备升学考试。"
    ),
    Exercise(
        id = "u256_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika menemui kesulitan skripsi, bisa berkonsultasi ke pembimbing kapan saja.",
        targetHanzi = "遇到 论文 难题 可以 随时 请教 导师",
        targetPinyin = "Yùdào lùnwén nántí kěyǐ suíshí qǐngjiào dǎoshī",
        wordChips = listOf("随时:suíshí", "导师:dǎoshī", "请教:qǐngjiào", "遇到:Yùdào", "可以:kěyǐ", "难题:nántí", "论文:lùnwén"),
        correctAnswer = "遇到,论文,难题,可以,随时,请教,导师",
        audioToSpeak = "遇到论文难题可以随时请教导师。"
    )
)
