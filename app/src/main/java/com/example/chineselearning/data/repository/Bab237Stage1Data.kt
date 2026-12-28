package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 1: Korporasi, Merger & Tata Kelola
 * Kosakata: 集团 (jítuán), 合并 (hébìng), 治理 (zhìlǐ)
 */

val bab237Stage1Part1Exercises = listOf(
    Exercise(
        id = "u237_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s1_p1_p1_1", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s1_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u237_s1_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u237_s1_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u237_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s1_p1_p2_1", "menggabungkan / merger", "", R.drawable.art_work_clipboard, true),
            PictureOption("u237_s1_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u237_s1_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u237_s1_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u237_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s1_p1_q3_1", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s1_p1_q3_2", "合并", "hébìng", "menggabungkan / merger"),
            MatchPairItem("u237_s1_p1_q3_3", "治理", "zhìlǐ", "mengelola / menata"),
            MatchPairItem("u237_s1_p1_q3_4", "团体", "tuántǐ", "kelompok / rombongan")
        )
    ),
    Exercise(
        id = "u237_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "grup perusahaan / korporasi",
        sentenceWithBlank = "集团 (________)",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        correctAnswer = "jituan",
        keyboardKeys = listOf("j", "i", "t", "u", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "集团"
    ),
    Exercise(
        id = "u237_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggabungkan / merger",
        sentenceWithBlank = "合并 (________)",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        correctAnswer = "hebing",
        keyboardKeys = listOf("h", "e", "b", "i", "n", "g", "a", "o", "u", "d", "j", "l"),
        audioToSpeak = "合并"
    ),
    Exercise(
        id = "u237_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两家 公司 决定 明年 正式 合并",
        targetPinyin = "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng",
        targetTranslation = "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.",
        options = listOf(
            "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.",
        audioToSpeak = "这两家公司决定明年正式合并。"
    ),
    Exercise(
        id = "u237_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 毕业 后 进入 一家 大型 集团 工作",
        targetPinyin = "Tā bìyè hòu jìnrù yìjiā dàxíng jítuán gōngzuò",
        targetTranslation = "Setelah lulus, dia masuk bekerja di sebuah grup perusahaan besar.",
        options = listOf(
            "Setelah lulus, dia masuk bekerja di sebuah grup perusahaan besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah lulus, dia masuk bekerja di sebuah grup perusahaan besar.",
        audioToSpeak = "他毕业后进入一家大型集团工作。"
    ),
    Exercise(
        id = "u237_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 两家 公司 决定 明年 正式 合并",
        targetPinyin = "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng",
        targetTranslation = "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.",
        sentenceWithBlank = "Kedua perusahaan ini memutuskan resmi bergabung tahun depan. (arti 集团 = ________)",
        options = listOf("grup perusahaan", "menggabungkan", "mengelola", "kelompok"),
        correctAnswer = "grup perusahaan",
        audioToSpeak = "这两家公司决定明年正式合并。"
    ),
    Exercise(
        id = "u237_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua perusahaan ini memutuskan resmi bergabung tahun depan.",
        targetHanzi = "这 两家 公司 决定 明年 正式 合并",
        targetPinyin = "Zhè liǎngjiā gōngsī juédìng míngnián zhèngshì hébìng",
        wordChips = listOf("这:Zhè", "两家:liǎngjiā", "公司:gōngsī", "决定:juédìng", "明年:míngnián", "正式:zhèngshì", "合并:hébìng"),
        correctAnswer = "这,两家,公司,决定,明年,正式,合并",
        illustrationRes = 0,
        audioToSpeak = "这两家公司决定明年正式合并。"
    ),
    Exercise(
        id = "u237_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah lulus, dia masuk bekerja di sebuah grup perusahaan besar.",
        targetHanzi = "他 毕业 后 进入 一家 大型 集团 工作",
        targetPinyin = "Tā bìyè hòu jìnrù yìjiā dàxíng jítuán gōngzuò",
        wordChips = listOf("他:Tā", "毕业:bìyè", "后:hòu", "进入:jìnrù", "一家:yìjiā", "大型:dàxíng", "集团:jítuán", "工作:gōngzuò"),
        correctAnswer = "他,毕业,后,进入,一家,大型,集团,工作",
        audioToSpeak = "他毕业后进入一家大型集团工作。"
    )
)

val bab237Stage1Part2Exercises = listOf(
    Exercise(
        id = "u237_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s1_p2_p1_1", "menggabungkan / merger", "", R.drawable.art_edu_study, true),
            PictureOption("u237_s1_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u237_s1_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u237_s1_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u237_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治理",
        targetPinyin = "zhìlǐ",
        targetTranslation = "mengelola / menata",
        correctAnswer = "mengelola / menata",
        audioToSpeak = "治理",
        pictureOptions = listOf(
            PictureOption("u237_s1_p2_p2_1", "mengelola / menata", "", R.drawable.art_work_clipboard, true),
            PictureOption("u237_s1_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u237_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u237_s1_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u237_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s1_p2_q3_1", "合并", "hébìng", "menggabungkan / merger"),
            MatchPairItem("u237_s1_p2_q3_2", "治理", "zhìlǐ", "mengelola / menata"),
            MatchPairItem("u237_s1_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s1_p2_q3_4", "团体", "tuántǐ", "kelompok / rombongan")
        )
    ),
    Exercise(
        id = "u237_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggabungkan / merger",
        sentenceWithBlank = "合并 (________)",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        correctAnswer = "hebing",
        keyboardKeys = listOf("h", "e", "b", "i", "n", "g", "a", "o", "u", "d", "j", "l"),
        audioToSpeak = "合并"
    ),
    Exercise(
        id = "u237_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengelola / menata",
        sentenceWithBlank = "治理 (________)",
        targetHanzi = "治理",
        targetPinyin = "zhìlǐ",
        correctAnswer = "zhili",
        keyboardKeys = listOf("z", "h", "i", "l", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "治理"
    ),
    Exercise(
        id = "u237_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 多年 治理 这条 河水 变 清澈 了",
        targetPinyin = "Jīngguò duōnián zhìlǐ zhètiáo héshuǐ biàn qīngchè le",
        targetTranslation = "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih.",
        options = listOf(
            "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih.",
        audioToSpeak = "经过多年治理这条河水变清澈了。"
    ),
    Exercise(
        id = "u237_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这 两个 表格 合并 成 一个",
        targetPinyin = "Qǐng bǎ zhè liǎnggè biǎogé hébìng chéng yígè",
        targetTranslation = "Tolong gabungkan kedua tabel ini menjadi satu.",
        options = listOf(
            "Tolong gabungkan kedua tabel ini menjadi satu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong gabungkan kedua tabel ini menjadi satu.",
        audioToSpeak = "请把这两个表格合并成一个。"
    ),
    Exercise(
        id = "u237_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过 多年 治理 这条 河水 变 清澈 了",
        targetPinyin = "Jīngguò duōnián zhìlǐ zhètiáo héshuǐ biàn qīngchè le",
        targetTranslation = "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih.",
        sentenceWithBlank = "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih. (arti 合并 = ________)",
        options = listOf("menggabungkan", "grup perusahaan", "mengelola", "kelompok"),
        correctAnswer = "menggabungkan",
        audioToSpeak = "经过多年治理这条河水变清澈了。"
    ),
    Exercise(
        id = "u237_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah ditata bertahun-tahun, air sungai ini menjadi jernih.",
        targetHanzi = "经过 多年 治理 这条 河水 变 清澈 了",
        targetPinyin = "Jīngguò duōnián zhìlǐ zhètiáo héshuǐ biàn qīngchè le",
        wordChips = listOf("经过:Jīngguò", "多年:duōnián", "治理:zhìlǐ", "这条:zhètiáo", "河水:héshuǐ", "变:biàn", "清澈:qīngchè", "了:le"),
        correctAnswer = "经过,多年,治理,这条,河水,变,清澈,了",
        illustrationRes = 0,
        audioToSpeak = "经过多年治理这条河水变清澈了。"
    ),
    Exercise(
        id = "u237_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong gabungkan kedua tabel ini menjadi satu.",
        targetHanzi = "请 把 这 两个 表格 合并 成 一个",
        targetPinyin = "Qǐng bǎ zhè liǎnggè biǎogé hébìng chéng yígè",
        wordChips = listOf("请:Qǐng", "把:bǎ", "这:zhè", "两个:liǎnggè", "表格:biǎogé", "合并:hébìng", "成:chéng", "一个:yígè"),
        correctAnswer = "请,把,这,两个,表格,合并,成,一个",
        audioToSpeak = "请把这两个表格合并成一个。"
    )
)
