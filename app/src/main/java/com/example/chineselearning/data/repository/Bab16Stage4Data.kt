package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 16 - Stage 4: Bisa (Keahlian) & Ingin
 * Kosakata: 会 (huì), 要 (yào)
 */

val bab16Stage4Part1Exercises = listOf(
    Exercise(
        id = "u16_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我会说汉语",
        targetPinyin = "Wǒ huì shuō Hànyǔ",
        targetTranslation = "Saya bisa berbicara bahasa Mandarin.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("汉语:Hànyǔ", "我:Wǒ", "说:shuō", "会:huì"),
        correctAnswer = "我,会,说,汉语",
        audioToSpeak = "我会说汉语。"
    ),
    Exercise(
        id = "u16_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我要一杯热茶",
        targetPinyin = "Wǒ yào yì bēi rèchá",
        targetTranslation = "Saya mau secangkir teh hangat.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("一:yì", "我:Wǒ", "杯:bēi", "要:yào", "热茶:rèchá"),
        correctAnswer = "我,要,一,杯,热茶",
        audioToSpeak = "我要一杯热茶。"
    ),
    Exercise(
        id = "u16_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我会说汉语",
        targetPinyin = "Wǒ huì shuō Hànyǔ",
        targetTranslation = "Saya bisa berbicara bahasa Mandarin.",
        sentenceWithBlank = "____ 会 说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "汉语:Hànyǔ", "说:shuō", "会:huì"),
        correctAnswer = "我,汉语",
        audioToSpeak = "我会说汉语。"
    ),
    Exercise(
        id = "u16_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我要一杯热茶",
        targetPinyin = "Wǒ yào yì bēi rèchá",
        targetTranslation = "Saya mau secangkir teh hangat.",
        sentenceWithBlank = "____ 要 一 杯 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "热茶:rèchá", "一:yì", "杯:bēi"),
        correctAnswer = "我,热茶",
        audioToSpeak = "我要一杯热茶。"
    ),
    Exercise(
        id = "u16_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会",
        targetPinyin = "huì",
        targetTranslation = "bisa (keahlian) / akan",
        correctAnswer = "bisa (keahlian) / akan",
        audioToSpeak = "会",
        pictureOptions = listOf(
            PictureOption("u16_s4_p1_p1_1", "bisa (keahlian) / akan", "", R.drawable.art_gram_future, true),
            PictureOption("u16_s4_p1_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u16_s4_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u16_s4_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u16_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要",
        targetPinyin = "yào",
        targetTranslation = "ingin / harus",
        correctAnswer = "ingin / harus",
        audioToSpeak = "要",
        pictureOptions = listOf(
            PictureOption("u16_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u16_s4_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u16_s4_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u16_s4_p1_p2_1", "ingin / harus", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u16_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s4_p1_q3_pc1_opt1", "sakit", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u16_s4_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u16_s4_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u16_s4_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u16_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s4_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u16_s4_p1_q3_pc2_opt2", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u16_s4_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u16_s4_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u16_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s4_p1_q3_1", "会", "huì", "bisa (keahlian) / akan"),
            MatchPairItem("u16_s4_p1_q3_2", "要", "yào", "ingin / harus"),
            MatchPairItem("u16_s4_p1_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s4_p1_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa (keahlian) / akan",
        sentenceWithBlank = "会 (________)",
        targetHanzi = "会",
        targetPinyin = "huì",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "会"
    ),
    Exercise(
        id = "u16_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ingin / harus",
        sentenceWithBlank = "要 (________)",
        targetHanzi = "要",
        targetPinyin = "yào",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "要"
    ),
    Exercise(
        id = "u16_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 会 说 汉语",
        targetPinyin = "Wǒ huì shuō Hànyǔ",
        targetTranslation = "Saya bisa berbicara bahasa Mandarin.",
        options = listOf(
            "Saya bisa berbicara bahasa Mandarin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bisa berbicara bahasa Mandarin.",
        audioToSpeak = "我会说汉语。"
    ),
    Exercise(
        id = "u16_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 要 一 杯 热茶",
        targetPinyin = "Wǒ yào yì bēi rèchá",
        targetTranslation = "Saya mau secangkir teh hangat.",
        options = listOf(
            "Saya mau secangkir teh hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mau secangkir teh hangat.",
        audioToSpeak = "我要一杯热茶。"
    ),
    Exercise(
        id = "u16_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 会 说 汉语",
        targetPinyin = "Wǒ huì shuō Hànyǔ",
        targetTranslation = "Saya bisa berbicara bahasa Mandarin.",
        sentenceWithBlank = "Saya ________ berbicara bahasa Mandarin.",
        options = listOf("sakit", "rumah sakit", "berobat", "bisa (keahlian)"),
        correctAnswer = "bisa (keahlian)",
        audioToSpeak = "我会说汉语。"
    ),
    Exercise(
        id = "u16_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bisa berbicara bahasa Mandarin.",
        targetHanzi = "我 会 说 汉语",
        targetPinyin = "Wǒ huì shuō Hànyǔ",
        wordChips = listOf("汉语:Hànyǔ", "我:Wǒ", "说:shuō", "会:huì"),
        correctAnswer = "我,会,说,汉语",
        illustrationRes = 0,
        audioToSpeak = "我会说汉语。"
    ),
    Exercise(
        id = "u16_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya mau secangkir teh hangat.",
        targetHanzi = "我 要 一 杯 热茶",
        targetPinyin = "Wǒ yào yì bēi rèchá",
        wordChips = listOf("一:yì", "我:Wǒ", "杯:bēi", "要:yào", "热茶:rèchá"),
        correctAnswer = "我,要,一,杯,热茶",
        audioToSpeak = "我要一杯热茶。"
    )
)

val bab16Stage4Part2Exercises = listOf(
    Exercise(
        id = "u16_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会",
        targetPinyin = "huì",
        targetTranslation = "bisa (keahlian) / akan",
        correctAnswer = "bisa (keahlian) / akan",
        audioToSpeak = "会",
        pictureOptions = listOf(
            PictureOption("u16_s4_p2_p1_1", "bisa (keahlian) / akan", "", R.drawable.art_gram_future, true),
            PictureOption("u16_s4_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u16_s4_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u16_s4_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u16_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要",
        targetPinyin = "yào",
        targetTranslation = "ingin / harus",
        correctAnswer = "ingin / harus",
        audioToSpeak = "要",
        pictureOptions = listOf(
            PictureOption("u16_s4_p2_p2_1", "ingin / harus", "", R.drawable.art_edu_study, true),
            PictureOption("u16_s4_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u16_s4_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u16_s4_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u16_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生病",
        targetPinyin = "shēngbìng",
        targetTranslation = "sakit",
        correctAnswer = "sakit",
        audioToSpeak = "生病",
        pictureOptions = listOf(
            PictureOption("u16_s4_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u16_s4_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u16_s4_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u16_s4_p2_q3_pc1_opt3", "sakit", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u16_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看病",
        targetPinyin = "kànbìng",
        targetTranslation = "berobat / periksa dokter",
        correctAnswer = "berobat / periksa dokter",
        audioToSpeak = "看病",
        pictureOptions = listOf(
            PictureOption("u16_s4_p2_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u16_s4_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u16_s4_p2_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u16_s4_p2_q3_pc2_opt2", "berobat / periksa dokter", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u16_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u16_s4_p2_q3_1", "会", "huì", "bisa (keahlian) / akan"),
            MatchPairItem("u16_s4_p2_q3_2", "要", "yào", "ingin / harus"),
            MatchPairItem("u16_s4_p2_q3_3", "生病", "shēngbìng", "sakit"),
            MatchPairItem("u16_s4_p2_q3_4", "看病", "kànbìng", "berobat / periksa dokter")
        )
    ),
    Exercise(
        id = "u16_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa (keahlian) / akan",
        sentenceWithBlank = "会 (________)",
        targetHanzi = "会",
        targetPinyin = "huì",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "会"
    ),
    Exercise(
        id = "u16_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ingin / harus",
        sentenceWithBlank = "要 (________)",
        targetHanzi = "要",
        targetPinyin = "yào",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "要"
    ),
    Exercise(
        id = "u16_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 不仅会 做饭 还会 做 蛋糕",
        targetPinyin = "Jiějie bùjǐnhuì zuòfàn háihuì zuò dàngāo",
        targetTranslation = "Kakak tidak hanya bisa memasak, juga bisa membuat kue.",
        options = listOf(
            "Kakak tidak hanya bisa memasak, juga bisa membuat kue.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak tidak hanya bisa memasak, juga bisa membuat kue.",
        audioToSpeak = "姐姐不仅会做饭还会做蛋糕。"
    ),
    Exercise(
        id = "u16_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天有 考试 今晚 我要 好好 复习",
        targetPinyin = "Míngtiānyǒu kǎoshì jīnwǎn wǒyào hǎohāo fùxí",
        targetTranslation = "Besok ada ujian, malam ini saya harus giat mengulang.",
        options = listOf(
            "Besok ada ujian, malam ini saya harus giat mengulang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok ada ujian, malam ini saya harus giat mengulang.",
        audioToSpeak = "明天有考试今晚我要好好复习。"
    ),
    Exercise(
        id = "u16_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 不仅会 做饭 还会 做 蛋糕",
        targetPinyin = "Jiějie bùjǐnhuì zuòfàn háihuì zuò dàngāo",
        targetTranslation = "Kakak tidak hanya bisa memasak, juga bisa membuat kue.",
        sentenceWithBlank = "Kakak tidak hanya ________ memasak, juga bisa membuat kue.",
        options = listOf("berobat", "sakit", "bisa (keahlian)", "rumah sakit"),
        correctAnswer = "bisa (keahlian)",
        audioToSpeak = "姐姐不仅会做饭还会做蛋糕。"
    ),
    Exercise(
        id = "u16_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak tidak hanya bisa memasak, juga bisa membuat kue.",
        targetHanzi = "姐姐 不仅会 做饭 还会 做 蛋糕",
        targetPinyin = "Jiějie bùjǐnhuì zuòfàn háihuì zuò dàngāo",
        wordChips = listOf("蛋糕:dàngāo", "还会:háihuì", "姐姐:Jiějie", "不仅会:bùjǐnhuì", "做饭:zuòfàn", "做:zuò"),
        correctAnswer = "姐姐,不仅会,做饭,还会,做,蛋糕",
        illustrationRes = 0,
        audioToSpeak = "姐姐不仅会做饭还会做蛋糕。"
    ),
    Exercise(
        id = "u16_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok ada ujian, malam ini saya harus giat mengulang.",
        targetHanzi = "明天有 考试 今晚 我要 好好 复习",
        targetPinyin = "Míngtiānyǒu kǎoshì jīnwǎn wǒyào hǎohāo fùxí",
        wordChips = listOf("复习:fùxí", "好好:hǎohāo", "明天有:Míngtiānyǒu", "我要:wǒyào", "今晚:jīnwǎn", "考试:kǎoshì"),
        correctAnswer = "明天有,考试,今晚,我要,好好,复习",
        audioToSpeak = "明天有考试今晚我要好好复习。"
    )
)
