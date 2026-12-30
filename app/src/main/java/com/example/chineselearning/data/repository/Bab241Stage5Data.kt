package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 5: Rasio Nilai, Daftar Isi & Mata Pelajaran
 * Kosakata: 性价比 (xìngjiàbǐ), 目录 (mùlù), 科目 (kēmù)
 */

val bab241Stage5Part1Exercises = listOf(
    Exercise(
        id = "u241_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款耳机音质好而且性价比很高",
        targetPinyin = "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo",
        targetTranslation = "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
        dialogueSpeakerText = "看目录可以快速找到需要的章节",
        dialogueSpeakerPinyin = "Kàn mùlù kěyǐ kuàisù zhǎodào xūyào de zhāngjié",
        dialogueBlankIsFirst = true,
        wordChips = listOf("耳机:ěrjī", "很:hěn", "性价比:xìngjiàbǐ", "而且:érqiě", "高:gāo", "音质:yīnzhì", "好:hǎo", "这款:Zhèkuǎn"),
        correctAnswer = "这款,耳机,音质,好,而且,性价比,很,高",
        audioToSpeak = "这款耳机音质好而且性价比很高。"
    ),
    Exercise(
        id = "u241_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看目录可以快速找到需要的章节",
        targetPinyin = "Kàn mùlù kěyǐ kuàisù zhǎodào xūyào de zhāngjié",
        targetTranslation = "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat.",
        dialogueSpeakerText = "这款耳机音质好而且性价比很高",
        dialogueSpeakerPinyin = "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "快速:kuàisù", "章节:zhāngjié", "目录:mùlù", "看:Kàn", "找到:zhǎodào", "需要:xūyào", "可以:kěyǐ"),
        correctAnswer = "看,目录,可以,快速,找到,需要,的,章节",
        audioToSpeak = "看目录可以快速找到需要的章节。"
    ),
    Exercise(
        id = "u241_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款耳机音质好而且性价比很高",
        targetPinyin = "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo",
        targetTranslation = "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
        sentenceWithBlank = "____ 耳机 音质 好 而且 性价比 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "高:gāo", "耳机:ěrjī", "很:hěn"),
        correctAnswer = "这款,高",
        audioToSpeak = "这款耳机音质好而且性价比很高。"
    ),
    Exercise(
        id = "u241_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看目录可以快速找到需要的章节",
        targetPinyin = "Kàn mùlù kěyǐ kuàisù zhǎodào xūyào de zhāngjié",
        targetTranslation = "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat.",
        sentenceWithBlank = "____ 目录 可以 快速 找到 需要 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看:Kàn", "章节:zhāngjié", "的:de", "快速:kuàisù"),
        correctAnswer = "看,章节",
        audioToSpeak = "看目录可以快速找到需要的章节。"
    ),
    Exercise(
        id = "u241_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "性价比",
        targetPinyin = "xìngjiàbǐ",
        targetTranslation = "rasio harga-kualitas",
        correctAnswer = "rasio harga-kualitas",
        audioToSpeak = "性价比",
        pictureOptions = listOf(
            PictureOption("u241_s5_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u241_s5_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u241_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u241_s5_p1_p1_1", "rasio harga-kualitas", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u241_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目录",
        targetPinyin = "mùlù",
        targetTranslation = "daftar isi / katalog",
        correctAnswer = "daftar isi / katalog",
        audioToSpeak = "目录",
        pictureOptions = listOf(
            PictureOption("u241_s5_p1_p2_1", "daftar isi / katalog", "", R.drawable.art_edu_notebook, true),
            PictureOption("u241_s5_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u241_s5_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u241_s5_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u241_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s5_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u241_s5_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u241_s5_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u241_s5_p1_q3_pc1_opt1", "pembagian kerja", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u241_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s5_p1_q3_pc2_opt3", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s5_p1_q3_pc2_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u241_s5_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u241_s5_p1_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u241_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s5_p1_q3_1", "性价比", "xìngjiàbǐ", "rasio harga-kualitas"),
            MatchPairItem("u241_s5_p1_q3_2", "目录", "mùlù", "daftar isi / katalog"),
            MatchPairItem("u241_s5_p1_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s5_p1_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasio harga-kualitas",
        sentenceWithBlank = "性价比 (________)",
        targetHanzi = "性价比",
        targetPinyin = "xìngjiàbǐ",
        correctAnswer = "xingjiabi",
        keyboardKeys = listOf("x", "i", "n", "g", "j", "a", "b", "e", "o", "u", "d", "h"),
        audioToSpeak = "性价比"
    ),
    Exercise(
        id = "u241_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar isi / katalog",
        sentenceWithBlank = "目录 (________)",
        targetHanzi = "目录",
        targetPinyin = "mùlù",
        correctAnswer = "mulu",
        keyboardKeys = listOf("m", "u", "l", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "目录"
    ),
    Exercise(
        id = "u241_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 耳机 音质 好 而且 性价比 很 高",
        targetPinyin = "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo",
        targetTranslation = "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
        options = listOf(
            "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
        audioToSpeak = "这款耳机音质好而且性价比很高。"
    ),
    Exercise(
        id = "u241_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看 目录 可以 快速 找到 需要 的 章节",
        targetPinyin = "Kàn mùlù kěyǐ kuàisù zhǎodào xūyào de zhāngjié",
        targetTranslation = "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat.",
        options = listOf(
            "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat.",
        audioToSpeak = "看目录可以快速找到需要的章节。"
    ),
    Exercise(
        id = "u241_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这款 耳机 音质 好 而且 性价比 很 高",
        targetPinyin = "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo",
        targetTranslation = "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
        sentenceWithBlank = "Headset ini suaranya bagus dan ________nya sangat tinggi.",
        options = listOf("rasio harga-kualitas", "pembagian kerja", "pengawas", "berkoordinasi"),
        correctAnswer = "rasio harga-kualitas",
        audioToSpeak = "这款耳机音质好而且性价比很高。"
    ),
    Exercise(
        id = "u241_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Headset ini suaranya bagus dan rasio harga-kualitasnya sangat tinggi.",
        targetHanzi = "这款 耳机 音质 好 而且 性价比 很 高",
        targetPinyin = "Zhèkuǎn ěrjī yīnzhì hǎo érqiě xìngjiàbǐ hěn gāo",
        wordChips = listOf("耳机:ěrjī", "很:hěn", "性价比:xìngjiàbǐ", "而且:érqiě", "高:gāo", "音质:yīnzhì", "好:hǎo", "这款:Zhèkuǎn"),
        correctAnswer = "这款,耳机,音质,好,而且,性价比,很,高",
        illustrationRes = 0,
        audioToSpeak = "这款耳机音质好而且性价比很高。"
    ),
    Exercise(
        id = "u241_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Melihat daftar isi dapat menemukan bab yang dicari dengan cepat.",
        targetHanzi = "看 目录 可以 快速 找到 需要 的 章节",
        targetPinyin = "Kàn mùlù kěyǐ kuàisù zhǎodào xūyào de zhāngjié",
        wordChips = listOf("的:de", "快速:kuàisù", "章节:zhāngjié", "目录:mùlù", "看:Kàn", "找到:zhǎodào", "需要:xūyào", "可以:kěyǐ"),
        correctAnswer = "看,目录,可以,快速,找到,需要,的,章节",
        audioToSpeak = "看目录可以快速找到需要的章节。"
    )
)

val bab241Stage5Part2Exercises = listOf(
    Exercise(
        id = "u241_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目录",
        targetPinyin = "mùlù",
        targetTranslation = "daftar isi / katalog",
        correctAnswer = "daftar isi / katalog",
        audioToSpeak = "目录",
        pictureOptions = listOf(
            PictureOption("u241_s5_p2_p1_1", "daftar isi / katalog", "", R.drawable.art_edu_notebook, true),
            PictureOption("u241_s5_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u241_s5_p2_p1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u241_s5_p2_p1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u241_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科目",
        targetPinyin = "kēmù",
        targetTranslation = "mata pelajaran / materi",
        correctAnswer = "mata pelajaran / materi",
        audioToSpeak = "科目",
        pictureOptions = listOf(
            PictureOption("u241_s5_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u241_s5_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u241_s5_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u241_s5_p2_p2_1", "mata pelajaran / materi", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u241_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s5_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u241_s5_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u241_s5_p2_q3_pc1_opt4", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s5_p2_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u241_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s5_p2_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u241_s5_p2_q3_pc2_opt3", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s5_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u241_s5_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u241_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s5_p2_q3_1", "目录", "mùlù", "daftar isi / katalog"),
            MatchPairItem("u241_s5_p2_q3_2", "科目", "kēmù", "mata pelajaran / materi"),
            MatchPairItem("u241_s5_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s5_p2_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar isi / katalog",
        sentenceWithBlank = "目录 (________)",
        targetHanzi = "目录",
        targetPinyin = "mùlù",
        correctAnswer = "mulu",
        keyboardKeys = listOf("m", "u", "l", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "目录"
    ),
    Exercise(
        id = "u241_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mata pelajaran / materi",
        sentenceWithBlank = "科目 (________)",
        targetHanzi = "科目",
        targetPinyin = "kēmù",
        correctAnswer = "kemu",
        keyboardKeys = listOf("k", "e", "m", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "科目"
    ),
    Exercise(
        id = "u241_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这学期 我 最 喜欢 的 科目 是 历史",
        targetPinyin = "Zhèxuéqī wǒ zuì xǐhuan de kēmù shì lìshǐ",
        targetTranslation = "Semester ini mata pelajaran yang paling saya sukai adalah sejarah.",
        options = listOf(
            "Semester ini mata pelajaran yang paling saya sukai adalah sejarah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semester ini mata pelajaran yang paling saya sukai adalah sejarah.",
        audioToSpeak = "这学期我最喜欢的科目是历史。"
    ),
    Exercise(
        id = "u241_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 酒店 干净 舒适 性价比 不错",
        targetPinyin = "Zhèjiā jiǔdiàn gānjìng shūshì xìngjiàbǐ búcuò",
        targetTranslation = "Hotel ini bersih, nyaman, dan sepadan dengan harganya.",
        options = listOf(
            "Hotel ini bersih, nyaman, dan sepadan dengan harganya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hotel ini bersih, nyaman, dan sepadan dengan harganya.",
        audioToSpeak = "这家酒店干净舒适性价比不错。"
    ),
    Exercise(
        id = "u241_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这学期 我 最 喜欢 的 科目 是 历史",
        targetPinyin = "Zhèxuéqī wǒ zuì xǐhuan de kēmù shì lìshǐ",
        targetTranslation = "Semester ini mata pelajaran yang paling saya sukai adalah sejarah.",
        sentenceWithBlank = "Arti dari 「目录」 adalah ________.",
        options = listOf("berkoordinasi", "pembagian kerja", "pengawas", "daftar isi"),
        correctAnswer = "daftar isi",
        audioToSpeak = "这学期我最喜欢的科目是历史。"
    ),
    Exercise(
        id = "u241_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester ini mata pelajaran yang paling saya sukai adalah sejarah.",
        targetHanzi = "这学期 我 最 喜欢 的 科目 是 历史",
        targetPinyin = "Zhèxuéqī wǒ zuì xǐhuan de kēmù shì lìshǐ",
        wordChips = listOf("这学期:Zhèxuéqī", "是:shì", "历史:lìshǐ", "喜欢:xǐhuan", "的:de", "科目:kēmù", "我:wǒ", "最:zuì"),
        correctAnswer = "这学期,我,最,喜欢,的,科目,是,历史",
        illustrationRes = 0,
        audioToSpeak = "这学期我最喜欢的科目是历史。"
    ),
    Exercise(
        id = "u241_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hotel ini bersih, nyaman, dan sepadan dengan harganya.",
        targetHanzi = "这家 酒店 干净 舒适 性价比 不错",
        targetPinyin = "Zhèjiā jiǔdiàn gānjìng shūshì xìngjiàbǐ búcuò",
        wordChips = listOf("舒适:shūshì", "这家:Zhèjiā", "干净:gānjìng", "酒店:jiǔdiàn", "性价比:xìngjiàbǐ", "不错:búcuò"),
        correctAnswer = "这家,酒店,干净,舒适,性价比,不错",
        audioToSpeak = "这家酒店干净舒适性价比不错。"
    )
)
