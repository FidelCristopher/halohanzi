package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 7: Boneka & Kemunculan Baru
 * Kosakata: 娃娃 (wáwa), 涌现 (yǒngxiàn)
 */

val bab231Stage7Part1Exercises = listOf(
    Exercise(
        id = "u231_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妹妹抱着她最喜欢的布娃娃",
        targetPinyin = "Mèimei bàozhe tā zuì xǐhuan de bù wáwa",
        targetTranslation = "Adik perempuan memeluk boneka kain kesukaannya.",
        dialogueSpeakerText = "这几年涌现了很多新物流公司",
        dialogueSpeakerPinyin = "Zhèjǐnián yǒngxiàn le hěnduō xīn wùliú gōngsī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("布:bù", "妹妹:Mèimei", "喜欢:xǐhuan", "抱着:bàozhe", "最:zuì", "娃娃:wáwa", "的:de", "她:tā"),
        correctAnswer = "妹妹,抱着,她,最,喜欢,的,布,娃娃",
        audioToSpeak = "妹妹抱着她最喜欢的布娃娃。"
    ),
    Exercise(
        id = "u231_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这几年涌现了很多新物流公司",
        targetPinyin = "Zhèjǐnián yǒngxiàn le hěnduō xīn wùliú gōngsī",
        targetTranslation = "Beberapa tahun ini bermunculan banyak perusahaan logistik baru.",
        dialogueSpeakerText = "妹妹抱着她最喜欢的布娃娃",
        dialogueSpeakerPinyin = "Mèimei bàozhe tā zuì xǐhuan de bù wáwa",
        dialogueBlankIsFirst = false,
        wordChips = listOf("涌现:yǒngxiàn", "物流:wùliú", "新:xīn", "公司:gōngsī", "很多:hěnduō", "这几年:Zhèjǐnián", "了:le"),
        correctAnswer = "这几年,涌现,了,很多,新,物流,公司",
        audioToSpeak = "这几年涌现了很多新物流公司。"
    ),
    Exercise(
        id = "u231_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妹妹抱着她最喜欢的布娃娃",
        targetPinyin = "Mèimei bàozhe tā zuì xǐhuan de bù wáwa",
        targetTranslation = "Adik perempuan memeluk boneka kain kesukaannya.",
        sentenceWithBlank = "____ 抱着 她 最 喜欢 的 布 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妹妹:Mèimei", "娃娃:wáwa", "布:bù", "喜欢:xǐhuan"),
        correctAnswer = "妹妹,娃娃",
        audioToSpeak = "妹妹抱着她最喜欢的布娃娃。"
    ),
    Exercise(
        id = "u231_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这几年涌现了很多新物流公司",
        targetPinyin = "Zhèjǐnián yǒngxiàn le hěnduō xīn wùliú gōngsī",
        targetTranslation = "Beberapa tahun ini bermunculan banyak perusahaan logistik baru.",
        sentenceWithBlank = "____ 涌现 了 很多 新 物流 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这几年:Zhèjǐnián", "公司:gōngsī", "涌现:yǒngxiàn", "物流:wùliú"),
        correctAnswer = "这几年,公司",
        audioToSpeak = "这几年涌现了很多新物流公司。"
    ),
    Exercise(
        id = "u231_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娃娃",
        targetPinyin = "wáwa",
        targetTranslation = "boneka",
        correctAnswer = "boneka",
        audioToSpeak = "娃娃",
        pictureOptions = listOf(
            PictureOption("u231_s7_p1_p1_1", "boneka", "", R.drawable.art_toy_doll, true),
            PictureOption("u231_s7_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u231_s7_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u231_s7_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u231_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涌现",
        targetPinyin = "yǒngxiàn",
        targetTranslation = "bermunculan",
        correctAnswer = "bermunculan",
        audioToSpeak = "涌现",
        pictureOptions = listOf(
            PictureOption("u231_s7_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u231_s7_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u231_s7_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u231_s7_p1_p2_1", "bermunculan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u231_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s7_p1_q3_pc1_opt1", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s7_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u231_s7_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u231_s7_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u231_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s7_p1_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u231_s7_p1_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u231_s7_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u231_s7_p1_q3_pc2_opt2", "penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u231_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s7_p1_q3_1", "娃娃", "wáwa", "boneka"),
            MatchPairItem("u231_s7_p1_q3_2", "涌现", "yǒngxiàn", "bermunculan"),
            MatchPairItem("u231_s7_p1_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s7_p1_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "boneka",
        sentenceWithBlank = "娃娃 (________)",
        targetHanzi = "娃娃",
        targetPinyin = "wáwa",
        correctAnswer = "wawa",
        keyboardKeys = listOf("w", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "娃娃"
    ),
    Exercise(
        id = "u231_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermunculan",
        sentenceWithBlank = "涌现 (________)",
        targetHanzi = "涌现",
        targetPinyin = "yǒngxiàn",
        correctAnswer = "yongxian",
        keyboardKeys = listOf("y", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "涌现"
    ),
    Exercise(
        id = "u231_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 抱着 她 最 喜欢 的 布 娃娃",
        targetPinyin = "Mèimei bàozhe tā zuì xǐhuan de bù wáwa",
        targetTranslation = "Adik perempuan memeluk boneka kain kesukaannya.",
        options = listOf(
            "Adik perempuan memeluk boneka kain kesukaannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik perempuan memeluk boneka kain kesukaannya.",
        audioToSpeak = "妹妹抱着她最喜欢的布娃娃。"
    ),
    Exercise(
        id = "u231_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这几年 涌现 了 很多 新 物流 公司",
        targetPinyin = "Zhèjǐnián yǒngxiàn le hěnduō xīn wùliú gōngsī",
        targetTranslation = "Beberapa tahun ini bermunculan banyak perusahaan logistik baru.",
        options = listOf(
            "Beberapa tahun ini bermunculan banyak perusahaan logistik baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tahun ini bermunculan banyak perusahaan logistik baru.",
        audioToSpeak = "这几年涌现了很多新物流公司。"
    ),
    Exercise(
        id = "u231_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 抱着 她 最 喜欢 的 布 娃娃",
        targetPinyin = "Mèimei bàozhe tā zuì xǐhuan de bù wáwa",
        targetTranslation = "Adik perempuan memeluk boneka kain kesukaannya.",
        sentenceWithBlank = "Adik perempuan memeluk ________ kain kesukaannya.",
        options = listOf("penerbangan", "pelabuhan", "boneka", "truk barang"),
        correctAnswer = "boneka",
        audioToSpeak = "妹妹抱着她最喜欢的布娃娃。"
    ),
    Exercise(
        id = "u231_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan memeluk boneka kain kesukaannya.",
        targetHanzi = "妹妹 抱着 她 最 喜欢 的 布 娃娃",
        targetPinyin = "Mèimei bàozhe tā zuì xǐhuan de bù wáwa",
        wordChips = listOf("布:bù", "妹妹:Mèimei", "喜欢:xǐhuan", "抱着:bàozhe", "最:zuì", "娃娃:wáwa", "的:de", "她:tā"),
        correctAnswer = "妹妹,抱着,她,最,喜欢,的,布,娃娃",
        illustrationRes = 0,
        audioToSpeak = "妹妹抱着她最喜欢的布娃娃。"
    ),
    Exercise(
        id = "u231_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Beberapa tahun ini bermunculan banyak perusahaan logistik baru.",
        targetHanzi = "这几年 涌现 了 很多 新 物流 公司",
        targetPinyin = "Zhèjǐnián yǒngxiàn le hěnduō xīn wùliú gōngsī",
        wordChips = listOf("涌现:yǒngxiàn", "物流:wùliú", "新:xīn", "公司:gōngsī", "很多:hěnduō", "这几年:Zhèjǐnián", "了:le"),
        correctAnswer = "这几年,涌现,了,很多,新,物流,公司",
        audioToSpeak = "这几年涌现了很多新物流公司。"
    )
)

val bab231Stage7Part2Exercises = listOf(
    Exercise(
        id = "u231_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "娃娃",
        targetPinyin = "wáwa",
        targetTranslation = "boneka",
        correctAnswer = "boneka",
        audioToSpeak = "娃娃",
        pictureOptions = listOf(
            PictureOption("u231_s7_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u231_s7_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u231_s7_p2_p1_1", "boneka", "", R.drawable.art_toy_doll, true),
            PictureOption("u231_s7_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u231_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "涌现",
        targetPinyin = "yǒngxiàn",
        targetTranslation = "bermunculan",
        correctAnswer = "bermunculan",
        audioToSpeak = "涌现",
        pictureOptions = listOf(
            PictureOption("u231_s7_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u231_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u231_s7_p2_p2_1", "bermunculan", "", R.drawable.art_tour_travel, true),
            PictureOption("u231_s7_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u231_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s7_p2_q3_pc1_opt4", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s7_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u231_s7_p2_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u231_s7_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u231_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s7_p2_q3_pc2_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u231_s7_p2_q3_pc2_opt3", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s7_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u231_s7_p2_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u231_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s7_p2_q3_1", "娃娃", "wáwa", "boneka"),
            MatchPairItem("u231_s7_p2_q3_2", "涌现", "yǒngxiàn", "bermunculan"),
            MatchPairItem("u231_s7_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s7_p2_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "boneka",
        sentenceWithBlank = "娃娃 (________)",
        targetHanzi = "娃娃",
        targetPinyin = "wáwa",
        correctAnswer = "wawa",
        keyboardKeys = listOf("w", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "娃娃"
    ),
    Exercise(
        id = "u231_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermunculan",
        sentenceWithBlank = "涌现 (________)",
        targetHanzi = "涌现",
        targetPinyin = "yǒngxiàn",
        correctAnswer = "yongxian",
        keyboardKeys = listOf("y", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "涌现"
    ),
    Exercise(
        id = "u231_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 从 机场 给 女儿 带回 一个 娃娃",
        targetPinyin = "Tā cóng jīchǎng gěi nǚ'ér dàihuí yígè wáwa",
        targetTranslation = "Dia membawakan sebuah boneka dari bandara untuk putrinya.",
        options = listOf(
            "Dia membawakan sebuah boneka dari bandara untuk putrinya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia membawakan sebuah boneka dari bandara untuk putrinya.",
        audioToSpeak = "他从机场给女儿带回一个娃娃。"
    ),
    Exercise(
        id = "u231_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科技 领域 不断 涌现 优秀 人才",
        targetPinyin = "Kējì lǐngyù búduàn yǒngxiàn yōuxiù réncái",
        targetTranslation = "Bidang teknologi terus memunculkan talenta-talenta unggul.",
        options = listOf(
            "Bidang teknologi terus memunculkan talenta-talenta unggul.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bidang teknologi terus memunculkan talenta-talenta unggul.",
        audioToSpeak = "科技领域不断涌现优秀人才。"
    ),
    Exercise(
        id = "u231_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 从 机场 给 女儿 带回 一个 娃娃",
        targetPinyin = "Tā cóng jīchǎng gěi nǚ'ér dàihuí yígè wáwa",
        targetTranslation = "Dia membawakan sebuah boneka dari bandara untuk putrinya.",
        sentenceWithBlank = "Dia membawakan sebuah ________ dari bandara untuk putrinya.",
        options = listOf("truk barang", "boneka", "pelabuhan", "penerbangan"),
        correctAnswer = "boneka",
        audioToSpeak = "他从机场给女儿带回一个娃娃。"
    ),
    Exercise(
        id = "u231_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membawakan sebuah boneka dari bandara untuk putrinya.",
        targetHanzi = "他 从 机场 给 女儿 带回 一个 娃娃",
        targetPinyin = "Tā cóng jīchǎng gěi nǚ'ér dàihuí yígè wáwa",
        wordChips = listOf("带回:dàihuí", "给:gěi", "女儿:nǚ'ér", "娃娃:wáwa", "他:Tā", "一个:yígè", "从:cóng", "机场:jīchǎng"),
        correctAnswer = "他,从,机场,给,女儿,带回,一个,娃娃",
        illustrationRes = 0,
        audioToSpeak = "他从机场给女儿带回一个娃娃。"
    ),
    Exercise(
        id = "u231_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bidang teknologi terus memunculkan talenta-talenta unggul.",
        targetHanzi = "科技 领域 不断 涌现 优秀 人才",
        targetPinyin = "Kējì lǐngyù búduàn yǒngxiàn yōuxiù réncái",
        wordChips = listOf("人才:réncái", "科技:Kējì", "不断:búduàn", "优秀:yōuxiù", "涌现:yǒngxiàn", "领域:lǐngyù"),
        correctAnswer = "科技,领域,不断,涌现,优秀,人才",
        audioToSpeak = "科技领域不断涌现优秀人才。"
    )
)
