package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 24 - Stage 1: SMA & Kelas
 * Kosakata: 高中 (gāozhōng), 班 (bān)
 */

val bab24Stage1Part1Exercises = listOf(
    Exercise(
        id = "u24_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹今年上高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妹妹:Mèimei", "今年:jīnnián", "上:shàng", "高中:gāozhōng"),
        correctAnswer = "妹妹,今年,上,高中",
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们班有二十人",
        targetPinyin = "Wǒmen bān yǒu èrshí rén",
        targetTranslation = "Kelas kami ada dua puluh orang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "人:rén", "有:yǒu", "二十:èrshí", "班:bān"),
        correctAnswer = "我们,班,有,二十,人",
        audioToSpeak = "我们班有二十人。"
    ),
    Exercise(
        id = "u24_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹今年上高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        sentenceWithBlank = "____ 今年 上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "高中:gāozhōng", "今年:jīnnián", "上:shàng"),
        correctAnswer = "妹妹,高中",
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们班有二十人",
        targetPinyin = "Wǒmen bān yǒu èrshí rén",
        targetTranslation = "Kelas kami ada dua puluh orang.",
        sentenceWithBlank = "____ 班 有 二十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "人:rén", "有:yǒu", "二十:èrshí"),
        correctAnswer = "我们,人",
        audioToSpeak = "我们班有二十人。"
    ),
    Exercise(
        id = "u24_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s1_p1_p1_1", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s1_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u24_s1_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u24_s1_p1_p1_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u24_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s1_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u24_s1_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u24_s1_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u24_s1_p1_p2_1", "kelas / rombongan", "", R.drawable.art_edu_classroom, true)
        )
    ),
    Exercise(
        id = "u24_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教室",
        targetPinyin = "jiàoshì",
        targetTranslation = "ruang kelas",
        correctAnswer = "ruang kelas",
        audioToSpeak = "教室",
        pictureOptions = listOf(
            PictureOption("u24_s1_p1_q3_pc1_opt2", "ruang kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s1_p1_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u24_s1_p1_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u24_s1_p1_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u24_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开学",
        targetPinyin = "kāixué",
        targetTranslation = "masuk sekolah / awal semester",
        correctAnswer = "masuk sekolah / awal semester",
        audioToSpeak = "开学",
        pictureOptions = listOf(
            PictureOption("u24_s1_p1_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u24_s1_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u24_s1_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u24_s1_p1_q3_pc2_opt3", "masuk sekolah / awal semester", "", R.drawable.art_edu_school, true)
        )
    ),
    Exercise(
        id = "u24_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s1_p1_q3_1", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s1_p1_q3_2", "班", "bān", "kelas / rombongan"),
            MatchPairItem("u24_s1_p1_q3_3", "教室", "jiàoshì", "ruang kelas"),
            MatchPairItem("u24_s1_p1_q3_4", "开学", "kāixué", "masuk sekolah / awal semester")
        )
    ),
    Exercise(
        id = "u24_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMA",
        sentenceWithBlank = "高中 (________)",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        correctAnswer = "gaozhong",
        keyboardKeys = listOf("g", "a", "o", "z", "h", "n", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "高中"
    ),
    Exercise(
        id = "u24_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas / rombongan",
        sentenceWithBlank = "班 (________)",
        targetHanzi = "班",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "班"
    ),
    Exercise(
        id = "u24_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 今年 上 高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        options = listOf(
            "Adik perempuan tahun ini masuk SMA.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan tahun ini masuk SMA.",
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 有 二十 人",
        targetPinyin = "Wǒmen bān yǒu èrshí rén",
        targetTranslation = "Kelas kami ada dua puluh orang.",
        options = listOf(
            "Kelas kami ada dua puluh orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kelas kami ada dua puluh orang.",
        audioToSpeak = "我们班有二十人。"
    ),
    Exercise(
        id = "u24_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 今年 上 高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        sentenceWithBlank = "Adik perempuan tahun ini masuk ________.",
        options = listOf("kelas", "masuk sekolah", "ruang kelas", "SMA"),
        correctAnswer = "SMA",
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan tahun ini masuk SMA.",
        targetHanzi = "妹妹 今年 上 高中",
        targetPinyin = "Mèimei jīnnián shàng gāozhōng",
        wordChips = listOf("妹妹:Mèimei", "今年:jīnnián", "上:shàng", "高中:gāozhōng"),
        correctAnswer = "妹妹,今年,上,高中",
        illustrationRes = 0,
        audioToSpeak = "妹妹今年上高中。"
    ),
    Exercise(
        id = "u24_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kelas kami ada dua puluh orang.",
        targetHanzi = "我们 班 有 二十 人",
        targetPinyin = "Wǒmen bān yǒu èrshí rén",
        wordChips = listOf("我们:Wǒmen", "人:rén", "有:yǒu", "二十:èrshí", "班:bān"),
        correctAnswer = "我们,班,有,二十,人",
        audioToSpeak = "我们班有二十人。"
    )
)

val bab24Stage1Part2Exercises = listOf(
    Exercise(
        id = "u24_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        targetTranslation = "SMA",
        correctAnswer = "SMA",
        audioToSpeak = "高中",
        pictureOptions = listOf(
            PictureOption("u24_s1_p2_p1_1", "SMA", "", R.drawable.art_pos_in, true),
            PictureOption("u24_s1_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u24_s1_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u24_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u24_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "班",
        targetPinyin = "bān",
        targetTranslation = "kelas / rombongan",
        correctAnswer = "kelas / rombongan",
        audioToSpeak = "班",
        pictureOptions = listOf(
            PictureOption("u24_s1_p2_p2_1", "kelas / rombongan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s1_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u24_s1_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u24_s1_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u24_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教室",
        targetPinyin = "jiàoshì",
        targetTranslation = "ruang kelas",
        correctAnswer = "ruang kelas",
        audioToSpeak = "教室",
        pictureOptions = listOf(
            PictureOption("u24_s1_p2_q3_pc1_opt1", "ruang kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u24_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u24_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u24_s1_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u24_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开学",
        targetPinyin = "kāixué",
        targetTranslation = "masuk sekolah / awal semester",
        correctAnswer = "masuk sekolah / awal semester",
        audioToSpeak = "开学",
        pictureOptions = listOf(
            PictureOption("u24_s1_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u24_s1_p2_q3_pc2_opt1", "masuk sekolah / awal semester", "", R.drawable.art_edu_school, true),
            PictureOption("u24_s1_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u24_s1_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u24_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u24_s1_p2_q3_1", "高中", "gāozhōng", "SMA"),
            MatchPairItem("u24_s1_p2_q3_2", "班", "bān", "kelas / rombongan"),
            MatchPairItem("u24_s1_p2_q3_3", "教室", "jiàoshì", "ruang kelas"),
            MatchPairItem("u24_s1_p2_q3_4", "开学", "kāixué", "masuk sekolah / awal semester")
        )
    ),
    Exercise(
        id = "u24_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "SMA",
        sentenceWithBlank = "高中 (________)",
        targetHanzi = "高中",
        targetPinyin = "gāozhōng",
        correctAnswer = "gaozhong",
        keyboardKeys = listOf("g", "a", "o", "z", "h", "n", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "高中"
    ),
    Exercise(
        id = "u24_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas / rombongan",
        sentenceWithBlank = "班 (________)",
        targetHanzi = "班",
        targetPinyin = "bān",
        correctAnswer = "ban",
        keyboardKeys = listOf("b", "a", "n", "e", "i", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "班"
    ),
    Exercise(
        id = "u24_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我高中 时候 认识了 很多 好 朋友",
        targetPinyin = "Wǒgāozhōng shíhou rènshile hěnduō hǎo péngyou",
        targetTranslation = "Saat SMA saya mengenal banyak sahabat baik.",
        options = listOf(
            "Saat SMA saya mengenal banyak sahabat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat SMA saya mengenal banyak sahabat baik.",
        audioToSpeak = "我高中时候认识了很多好朋友。"
    ),
    Exercise(
        id = "u24_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 汉语 班的 气氛 非常 活跃",
        targetPinyin = "Wǒmen Hànyǔ bānde qìfēn fēicháng huóyuè",
        targetTranslation = "Suasana kelas bahasa Mandarin kami sangat hidup.",
        options = listOf(
            "Suasana kelas bahasa Mandarin kami sangat hidup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suasana kelas bahasa Mandarin kami sangat hidup.",
        audioToSpeak = "我们汉语班的气氛非常活跃。"
    ),
    Exercise(
        id = "u24_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我高中 时候 认识了 很多 好 朋友",
        targetPinyin = "Wǒgāozhōng shíhou rènshile hěnduō hǎo péngyou",
        targetTranslation = "Saat SMA saya mengenal banyak sahabat baik.",
        sentenceWithBlank = "Saat ________ saya mengenal banyak sahabat baik.",
        options = listOf("ruang kelas", "kelas", "masuk sekolah", "SMA"),
        correctAnswer = "SMA",
        audioToSpeak = "我高中时候认识了很多好朋友。"
    ),
    Exercise(
        id = "u24_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat SMA saya mengenal banyak sahabat baik.",
        targetHanzi = "我高中 时候 认识了 很多 好 朋友",
        targetPinyin = "Wǒgāozhōng shíhou rènshile hěnduō hǎo péngyou",
        wordChips = listOf("很多:hěnduō", "好:hǎo", "我高中:Wǒgāozhōng", "认识了:rènshile", "时候:shíhou", "朋友:péngyou"),
        correctAnswer = "我高中,时候,认识了,很多,好,朋友",
        illustrationRes = 0,
        audioToSpeak = "我高中时候认识了很多好朋友。"
    ),
    Exercise(
        id = "u24_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suasana kelas bahasa Mandarin kami sangat hidup.",
        targetHanzi = "我们 汉语 班的 气氛 非常 活跃",
        targetPinyin = "Wǒmen Hànyǔ bānde qìfēn fēicháng huóyuè",
        wordChips = listOf("班的:bānde", "我们:Wǒmen", "活跃:huóyuè", "汉语:Hànyǔ", "气氛:qìfēn", "非常:fēicháng"),
        correctAnswer = "我们,汉语,班的,气氛,非常,活跃",
        audioToSpeak = "我们汉语班的气氛非常活跃。"
    )
)
