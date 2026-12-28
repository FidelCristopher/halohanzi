package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 256 - Stage 1: Gelar, Pembimbing & Lanjut Studi
 * Kosakata: 学位 (xuéwèi), 导师 (dǎoshī), 升学 (shēngxué)
 */

val bab256Stage1Part1Exercises = listOf(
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
            PictureOption("u256_s1_p1_p1_1", "gelar akademik", "", R.drawable.art_food_noodles, true),
            PictureOption("u256_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u256_s1_p1_p2_1", "dosen pembimbing", "", R.drawable.art_two_friends, true),
            PictureOption("u256_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Musim panas tahun depan kakak sudah meraih gelar magister. (arti 学位 = ________)",
        options = listOf("gelar akademik", "dosen pembimbing", "melanjutkan studi", "tingkat dasar"),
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
        wordChips = listOf("姐姐:Jiějie", "明年:míngnián", "夏天:xiàtiān", "就:jiù", "拿到:nádào", "硕士:shuòshì", "学位:xuéwèi", "了:le"),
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
        wordChips = listOf("我的:Wǒde", "论文:lùnwén", "导师:dǎoshī", "对:duì", "学术:xuéshù", "研究:yánjiū", "非常:fēicháng", "严谨:yánjǐn"),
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
            PictureOption("u256_s1_p2_p1_1", "dosen pembimbing", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u256_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u256_s1_p2_p2_1", "melanjutkan studi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u256_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u256_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u256_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Siswa kelas sembilan sedang giat menyiapkan ujian masuk sekolah lanjut. (arti 导师 = ________)",
        options = listOf("dosen pembimbing", "gelar akademik", "melanjutkan studi", "tingkat dasar"),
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
        wordChips = listOf("初三:Chūsān", "学生:xuésheng", "最近:zuìjìn", "都在:dōuzài", "认真:rènzhēn", "准备:zhǔnbèi", "升学:shēngxué", "考试:kǎoshì"),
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
        wordChips = listOf("遇到:Yùdào", "论文:lùnwén", "难题:nántí", "可以:kěyǐ", "随时:suíshí", "请教:qǐngjiào", "导师:dǎoshī"),
        correctAnswer = "遇到,论文,难题,可以,随时,请教,导师",
        audioToSpeak = "遇到论文难题可以随时请教导师。"
    )
)
