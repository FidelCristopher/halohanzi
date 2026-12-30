package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 6: Mengerjakan & Memberi
 * Kosakata: 做 (zuò), 给 (gěi)
 */

val bab12Stage6Part1Exercises = listOf(
    Exercise(
        id = "u12_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你在做什么",
        targetPinyin = "Nǐ zài zuò shénme",
        targetTranslation = "Kamu sedang mengerjakan apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:Nǐ", "什么:shénme", "在:zài", "做:zuò"),
        correctAnswer = "你,在,做,什么",
        audioToSpeak = "你在做什么。"
    ),
    Exercise(
        id = "u12_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请给我一杯水",
        targetPinyin = "Qǐnggěi wǒ yì bēi shuǐ",
        targetTranslation = "Tolong beri saya segelas air.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("水:shuǐ", "我:wǒ", "一:yì", "请给:Qǐnggěi", "杯:bēi"),
        correctAnswer = "请给,我,一,杯,水",
        audioToSpeak = "请给我一杯水。"
    ),
    Exercise(
        id = "u12_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你在做什么",
        targetPinyin = "Nǐ zài zuò shénme",
        targetTranslation = "Kamu sedang mengerjakan apa?",
        sentenceWithBlank = "____ 在 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "什么:shénme", "在:zài", "做:zuò"),
        correctAnswer = "你,什么",
        audioToSpeak = "你在做什么。"
    ),
    Exercise(
        id = "u12_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请给我一杯水",
        targetPinyin = "Qǐnggěi wǒ yì bēi shuǐ",
        targetTranslation = "Tolong beri saya segelas air.",
        sentenceWithBlank = "____ 我 一 杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请给:Qǐnggěi", "水:shuǐ", "我:wǒ", "一:yì"),
        correctAnswer = "请给,水",
        audioToSpeak = "请给我一杯水。"
    ),
    Exercise(
        id = "u12_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做",
        targetPinyin = "zuò",
        targetTranslation = "melakukan / membuat",
        correctAnswer = "melakukan / membuat",
        audioToSpeak = "做",
        pictureOptions = listOf(
            PictureOption("u12_s6_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u12_s6_p1_p1_1", "melakukan / membuat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u12_s6_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u12_s6_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u12_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "给",
        targetPinyin = "gěi",
        targetTranslation = "memberi / untuk",
        correctAnswer = "memberi / untuk",
        audioToSpeak = "给",
        pictureOptions = listOf(
            PictureOption("u12_s6_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u12_s6_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u12_s6_p1_p2_1", "memberi / untuk", "", R.drawable.art_etq_gift, true),
            PictureOption("u12_s6_p1_p2_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u12_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s6_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u12_s6_p1_q3_pc1_opt1", "bekerja / pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u12_s6_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u12_s6_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u12_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s6_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u12_s6_p1_q3_pc2_opt1", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s6_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u12_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u12_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s6_p1_q3_1", "做", "zuò", "melakukan / membuat"),
            MatchPairItem("u12_s6_p1_q3_2", "给", "gěi", "memberi / untuk"),
            MatchPairItem("u12_s6_p1_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s6_p1_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melakukan / membuat",
        sentenceWithBlank = "做 (________)",
        targetHanzi = "做",
        targetPinyin = "zuò",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "做"
    ),
    Exercise(
        id = "u12_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi / untuk",
        sentenceWithBlank = "给 (________)",
        targetHanzi = "给",
        targetPinyin = "gěi",
        correctAnswer = "gei",
        keyboardKeys = listOf("g", "e", "i", "a", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "给"
    ),
    Exercise(
        id = "u12_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 在 做 什么",
        targetPinyin = "Nǐ zài zuò shénme",
        targetTranslation = "Kamu sedang mengerjakan apa?",
        options = listOf(
            "Kamu sedang mengerjakan apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu sedang mengerjakan apa?",
        audioToSpeak = "你在做什么。"
    ),
    Exercise(
        id = "u12_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请给 我 一 杯 水",
        targetPinyin = "Qǐnggěi wǒ yì bēi shuǐ",
        targetTranslation = "Tolong beri saya segelas air.",
        options = listOf(
            "Tolong beri saya segelas air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong beri saya segelas air.",
        audioToSpeak = "请给我一杯水。"
    ),
    Exercise(
        id = "u12_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 在 做 什么",
        targetPinyin = "Nǐ zài zuò shénme",
        targetTranslation = "Kamu sedang mengerjakan apa?",
        sentenceWithBlank = "Arti dari 「做」 adalah ________.",
        options = listOf("melakukan", "bekerja", "berangkat kerja", "perusahaan"),
        correctAnswer = "melakukan",
        audioToSpeak = "你在做什么。"
    ),
    Exercise(
        id = "u12_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu sedang mengerjakan apa?",
        targetHanzi = "你 在 做 什么",
        targetPinyin = "Nǐ zài zuò shénme",
        wordChips = listOf("你:Nǐ", "什么:shénme", "在:zài", "做:zuò"),
        correctAnswer = "你,在,做,什么",
        illustrationRes = 0,
        audioToSpeak = "你在做什么。"
    ),
    Exercise(
        id = "u12_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong beri saya segelas air.",
        targetHanzi = "请给 我 一 杯 水",
        targetPinyin = "Qǐnggěi wǒ yì bēi shuǐ",
        wordChips = listOf("水:shuǐ", "我:wǒ", "一:yì", "请给:Qǐnggěi", "杯:bēi"),
        correctAnswer = "请给,我,一,杯,水",
        audioToSpeak = "请给我一杯水。"
    )
)

val bab12Stage6Part2Exercises = listOf(
    Exercise(
        id = "u12_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做",
        targetPinyin = "zuò",
        targetTranslation = "melakukan / membuat",
        correctAnswer = "melakukan / membuat",
        audioToSpeak = "做",
        pictureOptions = listOf(
            PictureOption("u12_s6_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u12_s6_p2_p1_1", "melakukan / membuat", "", R.drawable.art_edu_study, true),
            PictureOption("u12_s6_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u12_s6_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u12_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "给",
        targetPinyin = "gěi",
        targetTranslation = "memberi / untuk",
        correctAnswer = "memberi / untuk",
        audioToSpeak = "给",
        pictureOptions = listOf(
            PictureOption("u12_s6_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u12_s6_p2_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u12_s6_p2_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u12_s6_p2_p2_1", "memberi / untuk", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u12_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作",
        targetPinyin = "gōngzuò",
        targetTranslation = "bekerja / pekerjaan",
        correctAnswer = "bekerja / pekerjaan",
        audioToSpeak = "工作",
        pictureOptions = listOf(
            PictureOption("u12_s6_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u12_s6_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u12_s6_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u12_s6_p2_q3_pc1_opt2", "bekerja / pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u12_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公司",
        targetPinyin = "gōngsī",
        targetTranslation = "perusahaan / kantor",
        correctAnswer = "perusahaan / kantor",
        audioToSpeak = "公司",
        pictureOptions = listOf(
            PictureOption("u12_s6_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u12_s6_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u12_s6_p2_q3_pc2_opt3", "perusahaan / kantor", "", R.drawable.art_work_office, true),
            PictureOption("u12_s6_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u12_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u12_s6_p2_q3_1", "做", "zuò", "melakukan / membuat"),
            MatchPairItem("u12_s6_p2_q3_2", "给", "gěi", "memberi / untuk"),
            MatchPairItem("u12_s6_p2_q3_3", "工作", "gōngzuò", "bekerja / pekerjaan"),
            MatchPairItem("u12_s6_p2_q3_4", "公司", "gōngsī", "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melakukan / membuat",
        sentenceWithBlank = "做 (________)",
        targetHanzi = "做",
        targetPinyin = "zuò",
        correctAnswer = "zuo",
        keyboardKeys = listOf("z", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "做"
    ),
    Exercise(
        id = "u12_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi / untuk",
        sentenceWithBlank = "给 (________)",
        targetHanzi = "给",
        targetPinyin = "gěi",
        correctAnswer = "gei",
        keyboardKeys = listOf("g", "e", "i", "a", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "给"
    ),
    Exercise(
        id = "u12_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我已经 做完 今天 的 报告 了",
        targetPinyin = "Wǒyǐjīng zuòwán jīntiān de bàogào le",
        targetTranslation = "Saya sudah selesai mengerjakan laporan hari ini.",
        options = listOf(
            "Saya sudah selesai mengerjakan laporan hari ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah selesai mengerjakan laporan hari ini.",
        audioToSpeak = "我已经做完今天的报告了。"
    ),
    Exercise(
        id = "u12_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把 这份 文件 交给 王 经理",
        targetPinyin = "Qǐngbǎ zhèfèn wénjiàn jiāogěi Wáng jīnglǐ",
        targetTranslation = "Tolong serahkan dokumen ini kepada Manajer Wang.",
        options = listOf(
            "Tolong serahkan dokumen ini kepada Manajer Wang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong serahkan dokumen ini kepada Manajer Wang.",
        audioToSpeak = "请把这份文件交给王经理。"
    ),
    Exercise(
        id = "u12_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我已经 做完 今天 的 报告 了",
        targetPinyin = "Wǒyǐjīng zuòwán jīntiān de bàogào le",
        targetTranslation = "Saya sudah selesai mengerjakan laporan hari ini.",
        sentenceWithBlank = "Arti dari 「做」 adalah ________.",
        options = listOf("bekerja", "perusahaan", "berangkat kerja", "melakukan"),
        correctAnswer = "melakukan",
        audioToSpeak = "我已经做完今天的报告了。"
    ),
    Exercise(
        id = "u12_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah selesai mengerjakan laporan hari ini.",
        targetHanzi = "我已经 做完 今天 的 报告 了",
        targetPinyin = "Wǒyǐjīng zuòwán jīntiān de bàogào le",
        wordChips = listOf("今天:jīntiān", "的:de", "我已经:Wǒyǐjīng", "了:le", "做完:zuòwán", "报告:bàogào"),
        correctAnswer = "我已经,做完,今天,的,报告,了",
        illustrationRes = 0,
        audioToSpeak = "我已经做完今天的报告了。"
    ),
    Exercise(
        id = "u12_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong serahkan dokumen ini kepada Manajer Wang.",
        targetHanzi = "请把 这份 文件 交给 王 经理",
        targetPinyin = "Qǐngbǎ zhèfèn wénjiàn jiāogěi Wáng jīnglǐ",
        wordChips = listOf("经理:jīnglǐ", "交给:jiāogěi", "王:Wáng", "这份:zhèfèn", "文件:wénjiàn", "请把:Qǐngbǎ"),
        correctAnswer = "请把,这份,文件,交给,王,经理",
        audioToSpeak = "请把这份文件交给王经理。"
    )
)
