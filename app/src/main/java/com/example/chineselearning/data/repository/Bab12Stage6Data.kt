package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 6: Mengerjakan & Memberi
 * Kosakata: 做 (zuò), 给 (gěi)
 */

val bab12Stage6Part1Exercises = listOf(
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
            PictureOption("u12_s6_p1_p1_1", "melakukan / membuat", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u12_s6_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u12_s6_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u12_s6_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u12_s6_p1_p2_1", "memberi / untuk", "", R.drawable.art_work_clipboard, true),
            PictureOption("u12_s6_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u12_s6_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u12_s6_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Kamu sedang mengerjakan apa? (arti 做 = ________)",
        options = listOf("melakukan", "bekerja", "perusahaan", "berangkat kerja"),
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
        wordChips = listOf("你:Nǐ", "在:zài", "做:zuò", "什么:shénme"),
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
        wordChips = listOf("请给:Qǐnggěi", "我:wǒ", "一:yì", "杯:bēi", "水:shuǐ"),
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
            PictureOption("u12_s6_p2_p1_1", "melakukan / membuat", "", R.drawable.art_edu_study, true),
            PictureOption("u12_s6_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u12_s6_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u12_s6_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u12_s6_p2_p2_1", "memberi / untuk", "", R.drawable.art_tour_travel, true),
            PictureOption("u12_s6_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u12_s6_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u12_s6_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Saya sudah selesai mengerjakan laporan hari ini. (arti 做 = ________)",
        options = listOf("melakukan", "bekerja", "perusahaan", "berangkat kerja"),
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
        wordChips = listOf("我已经:Wǒyǐjīng", "做完:zuòwán", "今天:jīntiān", "的:de", "报告:bàogào", "了:le"),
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
        wordChips = listOf("请把:Qǐngbǎ", "这份:zhèfèn", "文件:wénjiàn", "交给:jiāogěi", "王:Wáng", "经理:jīnglǐ"),
        correctAnswer = "请把,这份,文件,交给,王,经理",
        audioToSpeak = "请把这份文件交给王经理。"
    )
)
