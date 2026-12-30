package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 5: Tegas Lugas, Tidak Biasa & Memperbincangkan
 * Kosakata: 干脆 (gāncuì), 异常 (yìcháng), 议论 (yìlùn)
 */

val bab266Stage5Part1Exercises = listOf(
    Exercise(
        id = "u266_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面雨越下越大我们干脆在家做饭吧",
        targetPinyin = "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba",
        targetTranslation = "Di luar hujan makin deras, langsung saja kita masak di rumah.",
        dialogueSpeakerText = "今天晚霞异常美丽大家纷纷拍照",
        dialogueSpeakerPinyin = "Jīntiān wǎnxiá yìcháng měilì dàjiā fēnfēn pāizhào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("吧:ba", "越下越大:yuèxiàyuèdà", "雨:yǔ", "干脆:gāncuì", "外面:Wàimiàn", "做饭:zuòfàn", "我们:wǒmen", "在家:zàijiā"),
        correctAnswer = "外面,雨,越下越大,我们,干脆,在家,做饭,吧",
        audioToSpeak = "外面雨越下越大我们干脆在家做饭吧。"
    ),
    Exercise(
        id = "u266_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天晚霞异常美丽大家纷纷拍照",
        targetPinyin = "Jīntiān wǎnxiá yìcháng měilì dàjiā fēnfēn pāizhào",
        targetTranslation = "Awan senja hari ini luar biasa indah, semua ramai memotret.",
        dialogueSpeakerText = "外面雨越下越大我们干脆在家做饭吧",
        dialogueSpeakerPinyin = "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("美丽:měilì", "晚霞:wǎnxiá", "今天:Jīntiān", "异常:yìcháng", "拍照:pāizhào", "大家:dàjiā", "纷纷:fēnfēn"),
        correctAnswer = "今天,晚霞,异常,美丽,大家,纷纷,拍照",
        audioToSpeak = "今天晚霞异常美丽大家纷纷拍照。"
    ),
    Exercise(
        id = "u266_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面雨越下越大我们干脆在家做饭吧",
        targetPinyin = "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba",
        targetTranslation = "Di luar hujan makin deras, langsung saja kita masak di rumah.",
        sentenceWithBlank = "____ 雨 越下越大 我们 干脆 在家 做饭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "吧:ba", "越下越大:yuèxiàyuèdà", "雨:yǔ"),
        correctAnswer = "外面,吧",
        audioToSpeak = "外面雨越下越大我们干脆在家做饭吧。"
    ),
    Exercise(
        id = "u266_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天晚霞异常美丽大家纷纷拍照",
        targetPinyin = "Jīntiān wǎnxiá yìcháng měilì dàjiā fēnfēn pāizhào",
        targetTranslation = "Awan senja hari ini luar biasa indah, semua ramai memotret.",
        sentenceWithBlank = "____ 晚霞 异常 美丽 大家 纷纷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "拍照:pāizhào", "美丽:měilì", "晚霞:wǎnxiá"),
        correctAnswer = "今天,拍照",
        audioToSpeak = "今天晚霞异常美丽大家纷纷拍照。"
    ),
    Exercise(
        id = "u266_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干脆",
        targetPinyin = "gāncuì",
        targetTranslation = "langsung saja / tegas",
        correctAnswer = "langsung saja / tegas",
        audioToSpeak = "干脆",
        pictureOptions = listOf(
            PictureOption("u266_s5_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u266_s5_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u266_s5_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u266_s5_p1_p1_1", "langsung saja / tegas", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u266_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "异常",
        targetPinyin = "yìcháng",
        targetTranslation = "tidak biasa / sangat",
        correctAnswer = "tidak biasa / sangat",
        audioToSpeak = "异常",
        pictureOptions = listOf(
            PictureOption("u266_s5_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u266_s5_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u266_s5_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u266_s5_p1_p2_1", "tidak biasa / sangat", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u266_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s5_p1_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u266_s5_p1_q3_pc1_opt2", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s5_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u266_s5_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u266_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s5_p1_q3_pc2_opt2", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s5_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u266_s5_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u266_s5_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u266_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s5_p1_q3_1", "干脆", "gāncuì", "langsung saja / tegas"),
            MatchPairItem("u266_s5_p1_q3_2", "异常", "yìcháng", "tidak biasa / sangat"),
            MatchPairItem("u266_s5_p1_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s5_p1_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langsung saja / tegas",
        sentenceWithBlank = "干脆 (________)",
        targetHanzi = "干脆",
        targetPinyin = "gāncuì",
        correctAnswer = "gancui",
        keyboardKeys = listOf("g", "a", "n", "c", "u", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "干脆"
    ),
    Exercise(
        id = "u266_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak biasa / sangat",
        sentenceWithBlank = "异常 (________)",
        targetHanzi = "异常",
        targetPinyin = "yìcháng",
        correctAnswer = "yichang",
        keyboardKeys = listOf("y", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "异常"
    ),
    Exercise(
        id = "u266_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 雨 越下越大 我们 干脆 在家 做饭 吧",
        targetPinyin = "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba",
        targetTranslation = "Di luar hujan makin deras, langsung saja kita masak di rumah.",
        options = listOf(
            "Di luar hujan makin deras, langsung saja kita masak di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar hujan makin deras, langsung saja kita masak di rumah.",
        audioToSpeak = "外面雨越下越大我们干脆在家做饭吧。"
    ),
    Exercise(
        id = "u266_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晚霞 异常 美丽 大家 纷纷 拍照",
        targetPinyin = "Jīntiān wǎnxiá yìcháng měilì dàjiā fēnfēn pāizhào",
        targetTranslation = "Awan senja hari ini luar biasa indah, semua ramai memotret.",
        options = listOf(
            "Awan senja hari ini luar biasa indah, semua ramai memotret.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Awan senja hari ini luar biasa indah, semua ramai memotret.",
        audioToSpeak = "今天晚霞异常美丽大家纷纷拍照。"
    ),
    Exercise(
        id = "u266_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外面 雨 越下越大 我们 干脆 在家 做饭 吧",
        targetPinyin = "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba",
        targetTranslation = "Di luar hujan makin deras, langsung saja kita masak di rumah.",
        sentenceWithBlank = "Di luar hujan makin deras, ________ kita masak di rumah.",
        options = listOf("andaikan", "langsung saja", "makna", "syarat utama"),
        correctAnswer = "langsung saja",
        audioToSpeak = "外面雨越下越大我们干脆在家做饭吧。"
    ),
    Exercise(
        id = "u266_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar hujan makin deras, langsung saja kita masak di rumah.",
        targetHanzi = "外面 雨 越下越大 我们 干脆 在家 做饭 吧",
        targetPinyin = "Wàimiàn yǔ yuèxiàyuèdà wǒmen gāncuì zàijiā zuòfàn ba",
        wordChips = listOf("吧:ba", "越下越大:yuèxiàyuèdà", "雨:yǔ", "干脆:gāncuì", "外面:Wàimiàn", "做饭:zuòfàn", "我们:wǒmen", "在家:zàijiā"),
        correctAnswer = "外面,雨,越下越大,我们,干脆,在家,做饭,吧",
        illustrationRes = 0,
        audioToSpeak = "外面雨越下越大我们干脆在家做饭吧。"
    ),
    Exercise(
        id = "u266_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Awan senja hari ini luar biasa indah, semua ramai memotret.",
        targetHanzi = "今天 晚霞 异常 美丽 大家 纷纷 拍照",
        targetPinyin = "Jīntiān wǎnxiá yìcháng měilì dàjiā fēnfēn pāizhào",
        wordChips = listOf("美丽:měilì", "晚霞:wǎnxiá", "今天:Jīntiān", "异常:yìcháng", "拍照:pāizhào", "大家:dàjiā", "纷纷:fēnfēn"),
        correctAnswer = "今天,晚霞,异常,美丽,大家,纷纷,拍照",
        audioToSpeak = "今天晚霞异常美丽大家纷纷拍照。"
    )
)

val bab266Stage5Part2Exercises = listOf(
    Exercise(
        id = "u266_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "异常",
        targetPinyin = "yìcháng",
        targetTranslation = "tidak biasa / sangat",
        correctAnswer = "tidak biasa / sangat",
        audioToSpeak = "异常",
        pictureOptions = listOf(
            PictureOption("u266_s5_p2_p1_1", "tidak biasa / sangat", "", R.drawable.art_mod_wrong, true),
            PictureOption("u266_s5_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u266_s5_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u266_s5_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u266_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "议论",
        targetPinyin = "yìlùn",
        targetTranslation = "memperbincangkan",
        correctAnswer = "memperbincangkan",
        audioToSpeak = "议论",
        pictureOptions = listOf(
            PictureOption("u266_s5_p2_p2_1", "memperbincangkan", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u266_s5_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u266_s5_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u266_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s5_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u266_s5_p2_q3_pc1_opt3", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s5_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u266_s5_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u266_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u266_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u266_s5_p2_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u266_s5_p2_q3_pc2_opt2", "andaikan / hipotesis", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u266_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s5_p2_q3_1", "异常", "yìcháng", "tidak biasa / sangat"),
            MatchPairItem("u266_s5_p2_q3_2", "议论", "yìlùn", "memperbincangkan"),
            MatchPairItem("u266_s5_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s5_p2_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak biasa / sangat",
        sentenceWithBlank = "异常 (________)",
        targetHanzi = "异常",
        targetPinyin = "yìcháng",
        correctAnswer = "yichang",
        keyboardKeys = listOf("y", "i", "c", "h", "a", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "异常"
    ),
    Exercise(
        id = "u266_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbincangkan",
        sentenceWithBlank = "议论 (________)",
        targetHanzi = "议论",
        targetPinyin = "yìlùn",
        correctAnswer = "yilun",
        keyboardKeys = listOf("y", "i", "l", "u", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "议论"
    ),
    Exercise(
        id = "u266_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课 后 同学们 都在 热烈 议论 这部 新电影",
        targetPinyin = "Xiàkè hòu tóngxuémen dōuzài rèliè yìlùn zhèbù xīndiànyǐng",
        targetTranslation = "Seusai kelas, siswa ramai memperbincangkan film baru ini.",
        options = listOf(
            "Seusai kelas, siswa ramai memperbincangkan film baru ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seusai kelas, siswa ramai memperbincangkan film baru ini.",
        audioToSpeak = "下课后同学们都在热烈议论这部新电影。"
    ),
    Exercise(
        id = "u266_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 机器 出现 异常 声音 请 立刻 停机",
        targetPinyin = "Rúguǒ jīqì chūxiàn yìcháng shēngyīn qǐng lìkè tíngjī",
        targetTranslation = "Jika mesin mengeluarkan bunyi tidak biasa, segera matikan.",
        options = listOf(
            "Jika mesin mengeluarkan bunyi tidak biasa, segera matikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika mesin mengeluarkan bunyi tidak biasa, segera matikan.",
        audioToSpeak = "如果机器出现异常声音请立刻停机。"
    ),
    Exercise(
        id = "u266_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下课 后 同学们 都在 热烈 议论 这部 新电影",
        targetPinyin = "Xiàkè hòu tóngxuémen dōuzài rèliè yìlùn zhèbù xīndiànyǐng",
        targetTranslation = "Seusai kelas, siswa ramai memperbincangkan film baru ini.",
        sentenceWithBlank = "Arti dari 「异常」 adalah ________.",
        options = listOf("syarat utama", "tidak biasa", "makna", "andaikan"),
        correctAnswer = "tidak biasa",
        audioToSpeak = "下课后同学们都在热烈议论这部新电影。"
    ),
    Exercise(
        id = "u266_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seusai kelas, siswa ramai memperbincangkan film baru ini.",
        targetHanzi = "下课 后 同学们 都在 热烈 议论 这部 新电影",
        targetPinyin = "Xiàkè hòu tóngxuémen dōuzài rèliè yìlùn zhèbù xīndiànyǐng",
        wordChips = listOf("热烈:rèliè", "这部:zhèbù", "都在:dōuzài", "新电影:xīndiànyǐng", "后:hòu", "同学们:tóngxuémen", "下课:Xiàkè", "议论:yìlùn"),
        correctAnswer = "下课,后,同学们,都在,热烈,议论,这部,新电影",
        illustrationRes = 0,
        audioToSpeak = "下课后同学们都在热烈议论这部新电影。"
    ),
    Exercise(
        id = "u266_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika mesin mengeluarkan bunyi tidak biasa, segera matikan.",
        targetHanzi = "如果 机器 出现 异常 声音 请 立刻 停机",
        targetPinyin = "Rúguǒ jīqì chūxiàn yìcháng shēngyīn qǐng lìkè tíngjī",
        wordChips = listOf("立刻:lìkè", "请:qǐng", "停机:tíngjī", "声音:shēngyīn", "异常:yìcháng", "如果:Rúguǒ", "出现:chūxiàn", "机器:jīqì"),
        correctAnswer = "如果,机器,出现,异常,声音,请,立刻,停机",
        audioToSpeak = "如果机器出现异常声音请立刻停机。"
    )
)
