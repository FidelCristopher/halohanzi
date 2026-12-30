package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage5Part1Exercises = listOf(
    Exercise(
        id = "u169_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "成绩明天公布。",
        targetPinyin = "Chéngjì míngtiān gōngbù.",
        targetTranslation = "Nilai akan diumumkan besok.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("明天:míngtiān", "公布。:gōngbù.", "成绩:Chéngjì"),
        correctAnswer = "成绩,明天,公布。",
        audioToSpeak = "成绩明天公布。"
    ),
    Exercise(
        id = "u169_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新年即将到来。",
        targetPinyin = "Xīn nián jíjiāng dàolái.",
        targetTranslation = "Tahun baru akan segera tiba.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("年:nián", "到来。:dàolái.", "新:Xīn", "即将:jíjiāng"),
        correctAnswer = "新,年,即将,到来。",
        audioToSpeak = "新年即将到来。"
    ),
    Exercise(
        id = "u169_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "成绩明天公布。",
        targetPinyin = "Chéngjì míngtiān gōngbù.",
        targetTranslation = "Nilai akan diumumkan besok.",
        sentenceWithBlank = "____ 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("成绩:Chéngjì", "公布。:gōngbù.", "明天:míngtiān", "年:nián"),
        correctAnswer = "成绩,公布。",
        audioToSpeak = "成绩明天公布。"
    ),
    Exercise(
        id = "u169_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新年即将到来。",
        targetPinyin = "Xīn nián jíjiāng dàolái.",
        targetTranslation = "Tahun baru akan segera tiba.",
        sentenceWithBlank = "____ 年 即将 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "到来。:dàolái.", "年:nián", "即将:jíjiāng"),
        correctAnswer = "新,到来。",
        audioToSpeak = "新年即将到来。"
    ),
    Exercise(
        id = "u169_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公布",
        targetPinyin = "gōngbù",
        targetTranslation = "Mengumumkan resmi",
        correctAnswer = "Mengumumkan resmi",
        audioToSpeak = "公布",
        pictureOptions = listOf(
            PictureOption("u169_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u169_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s5_p1_opt1_1", "Mengumumkan resmi", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u169_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共享",
        targetPinyin = "gòngxiǎng",
        targetTranslation = "Berbagi bersama",
        correctAnswer = "Berbagi bersama",
        audioToSpeak = "共享",
        pictureOptions = listOf(
            PictureOption("u169_s5_p1_opt2_1", "Berbagi bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u169_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u169_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u169_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u169_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即将",
        targetPinyin = "jíjiāng",
        targetTranslation = "Akan segera",
        correctAnswer = "Akan segera",
        audioToSpeak = "即将",
        pictureOptions = listOf(
            PictureOption("u169_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u169_s5_p1_q3_pc1_opt3", "Akan segera", "", R.drawable.art_gram_future, true),
            PictureOption("u169_s5_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u169_s5_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u169_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s5_p1_m3_1", "公布", "gōngbù", "Mengumumkan resmi"),
            MatchPairItem("u169_s5_p1_m3_2", "共享", "gòngxiǎng", "Berbagi bersama"),
            MatchPairItem("u169_s5_p1_m3_3", "即将", "jíjiāng", "Akan segera")
        )
    ),

    Exercise(
        id = "u169_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengumumkan resmi",
        sentenceWithBlank = "公布 (________)",
        targetHanzi = "公布",
        targetPinyin = "gōngbù",
        correctAnswer = "gongbu",
        keyboardKeys = listOf("g", "o", "n", "b", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "公布"
    ),

    Exercise(
        id = "u169_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbagi bersama",
        sentenceWithBlank = "共享 (________)",
        targetHanzi = "共享",
        targetPinyin = "gòngxiǎng",
        correctAnswer = "gongxiang",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "共享"
    ),

    Exercise(
        id = "u169_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成绩 明天 公布。",
        targetPinyin = "Chéngjì míngtiān gōngbù.",
        targetTranslation = "Nilai akan diumumkan besok.",
        correctAnswer = "Nilai akan diumumkan besok.",
        audioToSpeak = "成绩明天公布。",
        options = listOf(
            "Nilai akan diumumkan besok.",
            "Banyak berolahraga bisa memperbaiki kondisi tubuh.",
            "Silakan betulkan kesalahan ini.",
            "Saya mau merevisi pekerjaan rumah."
        )
    ),

    Exercise(
        id = "u169_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 年 即将 到来。",
        targetPinyin = "Xīn nián jíjiāng dàolái.",
        targetTranslation = "Tahun baru akan segera tiba.",
        correctAnswer = "Tahun baru akan segera tiba.",
        illustrationRes = 0,
        audioToSpeak = "新年即将到来。",
        options = listOf(
            "Tahun baru akan segera tiba.",
            "Kita bisa berbagi bersama materi belajar ini.",
            "Sekolah akan segera mengumumkan waktu libur.",
            "Saya tinggal di dalam apartemen."
        )
    ),

    Exercise(
        id = "u169_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nilai akan diumumkan besok.",
        targetHanzi = "成绩 明天 公布。",
        targetPinyin = "Chéngjì míngtiān gōngbù.",
        wordChips = listOf("明天:míngtiān", "公布。:gōngbù.", "成绩:Chéngjì"),
        correctAnswer = "成绩,明天,公布。",
        illustrationRes = 0,
        audioToSpeak = "成绩明天公布。"
    ),

    Exercise(
        id = "u169_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun baru akan segera tiba.",
        targetHanzi = "新 年 即将 到来。",
        targetPinyin = "Xīn nián jíjiāng dàolái.",
        wordChips = listOf("年:nián", "到来。:dàolái.", "新:Xīn", "即将:jíjiāng"),
        correctAnswer = "新,年,即将,到来。",
        audioToSpeak = "新年即将到来。"
    )
)

val bab169Stage5Part2Exercises = listOf(
    Exercise(
        id = "u169_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共享",
        targetPinyin = "gòngxiǎng",
        targetTranslation = "Berbagi bersama",
        correctAnswer = "Berbagi bersama",
        audioToSpeak = "共享",
        pictureOptions = listOf(
            PictureOption("u169_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u169_s5_p2_opt1_1", "Berbagi bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u169_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u169_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即将",
        targetPinyin = "jíjiāng",
        targetTranslation = "Akan segera",
        correctAnswer = "Akan segera",
        audioToSpeak = "即将",
        pictureOptions = listOf(
            PictureOption("u169_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u169_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u169_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u169_s5_p2_opt2_1", "Akan segera", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u169_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公布",
        targetPinyin = "gōngbù",
        targetTranslation = "Mengumumkan resmi",
        correctAnswer = "Mengumumkan resmi",
        audioToSpeak = "公布",
        pictureOptions = listOf(
            PictureOption("u169_s5_p2_q3_pc1_opt4", "Mengumumkan resmi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u169_s5_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s5_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s5_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u169_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s5_p2_m3_1", "公布", "gōngbù", "Mengumumkan resmi"),
            MatchPairItem("u169_s5_p2_m3_2", "共享", "gòngxiǎng", "Berbagi bersama"),
            MatchPairItem("u169_s5_p2_m3_3", "即将", "jíjiāng", "Akan segera")
        )
    ),

    Exercise(
        id = "u169_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbagi bersama",
        sentenceWithBlank = "共享 (________)",
        targetHanzi = "共享",
        targetPinyin = "gòngxiǎng",
        correctAnswer = "gongxiang",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "共享"
    ),

    Exercise(
        id = "u169_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akan segera",
        sentenceWithBlank = "即将 (________)",
        targetHanzi = "即将",
        targetPinyin = "jíjiāng",
        correctAnswer = "jijiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "即将"
    ),

    Exercise(
        id = "u169_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 可以 共享 这些 学习 资料。",
        targetPinyin = "Wǒmen kěyǐ gòngxiǎng zhèxiē xuéxí zīliào.",
        targetTranslation = "Kita bisa berbagi bersama materi belajar ini.",
        correctAnswer = "Kita bisa berbagi bersama materi belajar ini.",
        audioToSpeak = "我们可以共享这些学习资料。",
        options = listOf(
            "Kita bisa berbagi bersama materi belajar ini.",
            "Silakan betulkan kesalahan ini.",
            "Saya mau merevisi pekerjaan rumah.",
            "Jika tahu salah harus segera dibetulkan."
        )
    ),

    Exercise(
        id = "u169_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 即将 公布 放假 的 时间。",
        targetPinyin = "Xuéxiào jíjiāng gōngbù fàngjià de shíjiān.",
        targetTranslation = "Sekolah akan segera mengumumkan waktu libur.",
        correctAnswer = "Sekolah akan segera mengumumkan waktu libur.",
        illustrationRes = 0,
        audioToSpeak = "学校即将公布放假的时间。",
        options = listOf(
            "Sekolah akan segera mengumumkan waktu libur.",
            "Kita bisa berbagi bersama materi belajar ini.",
            "Saya tinggal di dalam apartemen.",
            "Suami saya sangat pintar memasak."
        )
    ),

    Exercise(
        id = "u169_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita bisa berbagi bersama materi belajar ini.",
        targetHanzi = "我们 可以 共享 这些 学习 资料。",
        targetPinyin = "Wǒmen kěyǐ gòngxiǎng zhèxiē xuéxí zīliào.",
        wordChips = listOf("共享:gòngxiǎng", "这些:zhèxiē", "资料。:zīliào.", "学习:xuéxí", "可以:kěyǐ", "我们:Wǒmen"),
        correctAnswer = "我们,可以,共享,这些,学习,资料。",
        illustrationRes = 0,
        audioToSpeak = "我们可以共享这些学习资料。"
    ),

    Exercise(
        id = "u169_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah akan segera mengumumkan waktu libur.",
        targetHanzi = "学校 即将 公布 放假 的 时间。",
        targetPinyin = "Xuéxiào jíjiāng gōngbù fàngjià de shíjiān.",
        wordChips = listOf("学校:Xuéxiào", "的:de", "放假:fàngjià", "时间。:shíjiān.", "即将:jíjiāng", "公布:gōngbù"),
        correctAnswer = "学校,即将,公布,放假,的,时间。",
        audioToSpeak = "学校即将公布放假的时间。"
    )
)
