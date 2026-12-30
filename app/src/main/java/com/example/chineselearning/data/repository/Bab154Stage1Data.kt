package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab154Stage1Part1Exercises = listOf(
    Exercise(
        id = "u154_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天有听力测试。",
        targetPinyin = "Míngtiān yǒu tīnglì cèshì.",
        targetTranslation = "Besok ada tes menyimak.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("测试。:cèshì.", "听力:tīnglì", "明天:Míngtiān", "有:yǒu"),
        correctAnswer = "明天,有,听力,测试。",
        audioToSpeak = "明天有听力测试。"
    ),
    Exercise(
        id = "u154_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我这次考试及格了。",
        targetPinyin = "Wǒ zhècì kǎoshì jígé le.",
        targetTranslation = "Saya lulus ujian kali ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("及格:jígé", "了。:le.", "考试:kǎoshì", "我:Wǒ", "这次:zhècì"),
        correctAnswer = "我,这次,考试,及格,了。",
        audioToSpeak = "我这次考试及格了。"
    ),
    Exercise(
        id = "u154_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天有听力测试。",
        targetPinyin = "Míngtiān yǒu tīnglì cèshì.",
        targetTranslation = "Besok ada tes menyimak.",
        sentenceWithBlank = "____ 有 听力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "测试。:cèshì.", "听力:tīnglì", "有:yǒu"),
        correctAnswer = "明天,测试。",
        audioToSpeak = "明天有听力测试。"
    ),
    Exercise(
        id = "u154_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我这次考试及格了。",
        targetPinyin = "Wǒ zhècì kǎoshì jígé le.",
        targetTranslation = "Saya lulus ujian kali ini.",
        sentenceWithBlank = "____ 这次 考试 及格 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "及格:jígé", "考试:kǎoshì"),
        correctAnswer = "我,了。",
        audioToSpeak = "我这次考试及格了。"
    ),
    Exercise(
        id = "u154_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测试",
        targetPinyin = "cèshì",
        targetTranslation = "Menguji / tes",
        correctAnswer = "Menguji / tes",
        audioToSpeak = "测试",
        pictureOptions = listOf(
            PictureOption("u154_s1_p1_opt1_1", "Menguji / tes", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u154_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试卷",
        targetPinyin = "shìjuàn",
        targetTranslation = "Lembar ujian",
        correctAnswer = "Lembar ujian",
        audioToSpeak = "试卷",
        pictureOptions = listOf(
            PictureOption("u154_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u154_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u154_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u154_s1_p1_opt2_1", "Lembar ujian", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u154_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及格",
        targetPinyin = "jígé",
        targetTranslation = "Lulus ujian",
        correctAnswer = "Lulus ujian",
        audioToSpeak = "及格",
        pictureOptions = listOf(
            PictureOption("u154_s1_p1_q3_pc1_opt2", "Lulus ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u154_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u154_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u154_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s1_p1_m3_1", "测试", "cèshì", "Menguji / tes"),
            MatchPairItem("u154_s1_p1_m3_2", "试卷", "shìjuàn", "Lembar ujian"),
            MatchPairItem("u154_s1_p1_m3_3", "及格", "jígé", "Lulus ujian")
        )
    ),

    Exercise(
        id = "u154_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menguji / tes",
        sentenceWithBlank = "测试 (________)",
        targetHanzi = "测试",
        targetPinyin = "cèshì",
        correctAnswer = "ceshi",
        keyboardKeys = listOf("c", "e", "s", "h", "i", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "测试"
    ),

    Exercise(
        id = "u154_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lembar ujian",
        sentenceWithBlank = "试卷 (________)",
        targetHanzi = "试卷",
        targetPinyin = "shìjuàn",
        correctAnswer = "shijuan",
        keyboardKeys = listOf("s", "h", "i", "j", "u", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "试卷"
    ),

    Exercise(
        id = "u154_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 有 听力 测试。",
        targetPinyin = "Míngtiān yǒu tīnglì cèshì.",
        targetTranslation = "Besok ada tes menyimak.",
        correctAnswer = "Besok ada tes menyimak.",
        audioToSpeak = "明天有听力测试。",
        options = listOf(
            "Besok ada tes menyimak.",
            "Saya sedang ikut kelas tingkat dasar.",
            "Dia sudah sampai tingkat lanjut.",
            "Buku ini cocok untuk pelajar tingkat menengah."
        )
    ),

    Exercise(
        id = "u154_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 这次 考试 及格 了。",
        targetPinyin = "Wǒ zhècì kǎoshì jígé le.",
        targetTranslation = "Saya lulus ujian kali ini.",
        correctAnswer = "Saya lulus ujian kali ini.",
        illustrationRes = 0,
        audioToSpeak = "我这次考试及格了。",
        options = listOf(
            "Saya lulus ujian kali ini.",
            "Buku ini cocok untuk pelajar tingkat menengah.",
            "Semester depan saya mau daftar kelas lanjutan.",
            "Dia sudah lulus tingkat lima."
        )
    ),

    Exercise(
        id = "u154_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ada tes menyimak.",
        targetHanzi = "明天 有 听力 测试。",
        targetPinyin = "Míngtiān yǒu tīnglì cèshì.",
        wordChips = listOf("测试。:cèshì.", "听力:tīnglì", "明天:Míngtiān", "有:yǒu"),
        correctAnswer = "明天,有,听力,测试。",
        illustrationRes = 0,
        audioToSpeak = "明天有听力测试。"
    ),

    Exercise(
        id = "u154_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lulus ujian kali ini.",
        targetHanzi = "我 这次 考试 及格 了。",
        targetPinyin = "Wǒ zhècì kǎoshì jígé le.",
        wordChips = listOf("及格:jígé", "了。:le.", "考试:kǎoshì", "我:Wǒ", "这次:zhècì"),
        correctAnswer = "我,这次,考试,及格,了。",
        audioToSpeak = "我这次考试及格了。"
    )
)

val bab154Stage1Part2Exercises = listOf(
    Exercise(
        id = "u154_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "试卷",
        targetPinyin = "shìjuàn",
        targetTranslation = "Lembar ujian",
        correctAnswer = "Lembar ujian",
        audioToSpeak = "试卷",
        pictureOptions = listOf(
            PictureOption("u154_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u154_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u154_s1_p2_opt1_1", "Lembar ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u154_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及格",
        targetPinyin = "jígé",
        targetTranslation = "Lulus ujian",
        correctAnswer = "Lulus ujian",
        audioToSpeak = "及格",
        pictureOptions = listOf(
            PictureOption("u154_s1_p2_opt2_1", "Lulus ujian", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u154_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u154_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u154_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u154_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "测试",
        targetPinyin = "cèshì",
        targetTranslation = "Menguji / tes",
        correctAnswer = "Menguji / tes",
        audioToSpeak = "测试",
        pictureOptions = listOf(
            PictureOption("u154_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u154_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u154_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u154_s1_p2_q3_pc1_opt1", "Menguji / tes", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u154_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u154_s1_p2_m3_1", "测试", "cèshì", "Menguji / tes"),
            MatchPairItem("u154_s1_p2_m3_2", "试卷", "shìjuàn", "Lembar ujian"),
            MatchPairItem("u154_s1_p2_m3_3", "及格", "jígé", "Lulus ujian")
        )
    ),

    Exercise(
        id = "u154_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lembar ujian",
        sentenceWithBlank = "试卷 (________)",
        targetHanzi = "试卷",
        targetPinyin = "shìjuàn",
        correctAnswer = "shijuan",
        keyboardKeys = listOf("s", "h", "i", "j", "u", "a", "n", "e", "o", "g", "t", "l"),
        audioToSpeak = "试卷"
    ),

    Exercise(
        id = "u154_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lulus ujian",
        sentenceWithBlank = "及格 (________)",
        targetHanzi = "及格",
        targetPinyin = "jígé",
        correctAnswer = "jige",
        keyboardKeys = listOf("j", "i", "g", "e", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "及格"
    ),

    Exercise(
        id = "u154_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 正在 批改 期末 试卷。",
        targetPinyin = "Lǎoshī zhèngzài pīgǎi qīmò shìjuàn.",
        targetTranslation = "Guru sedang memeriksa lembar ujian akhir.",
        correctAnswer = "Guru sedang memeriksa lembar ujian akhir.",
        audioToSpeak = "老师正在批改期末试卷。",
        options = listOf(
            "Guru sedang memeriksa lembar ujian akhir.",
            "Dia sudah sampai tingkat lanjut.",
            "Buku ini cocok untuk pelajar tingkat menengah.",
            "Semester depan saya mau daftar kelas lanjutan."
        )
    ),

    Exercise(
        id = "u154_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 认真 做完 了 测试 题。",
        targetPinyin = "Dàjiā rènzhēn zuòwán le cèshì tí.",
        targetTranslation = "Semua orang mengerjakan soal tes dengan serius.",
        correctAnswer = "Semua orang mengerjakan soal tes dengan serius.",
        illustrationRes = 0,
        audioToSpeak = "大家认真做完了测试题。",
        options = listOf(
            "Semua orang mengerjakan soal tes dengan serius.",
            "Semester depan saya mau daftar kelas lanjutan.",
            "Dia sudah lulus tingkat lima.",
            "Restoran ini super enak."
        )
    ),

    Exercise(
        id = "u154_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru sedang memeriksa lembar ujian akhir.",
        targetHanzi = "老师 正在 批改 期末 试卷。",
        targetPinyin = "Lǎoshī zhèngzài pīgǎi qīmò shìjuàn.",
        wordChips = listOf("期末:qīmò", "正在:zhèngzài", "批改:pīgǎi", "试卷。:shìjuàn.", "老师:Lǎoshī"),
        correctAnswer = "老师,正在,批改,期末,试卷。",
        illustrationRes = 0,
        audioToSpeak = "老师正在批改期末试卷。"
    ),

    Exercise(
        id = "u154_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang mengerjakan soal tes dengan serius.",
        targetHanzi = "大家 认真 做完 了 测试 题。",
        targetPinyin = "Dàjiā rènzhēn zuòwán le cèshì tí.",
        wordChips = listOf("测试:cèshì", "做完:zuòwán", "大家:Dàjiā", "了:le", "认真:rènzhēn", "题。:tí."),
        correctAnswer = "大家,认真,做完,了,测试,题。",
        audioToSpeak = "大家认真做完了测试题。"
    )
)
