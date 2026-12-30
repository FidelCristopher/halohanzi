package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage4Part1Exercises = listOf(
    Exercise(
        id = "u151_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请先登记信息。",
        targetPinyin = "Qǐng xiān dēngjì xìnxī.",
        targetTranslation = "Tolong daftarkan informasi dulu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("先:xiān", "请:Qǐng", "信息。:xìnxī.", "登记:dēngjì"),
        correctAnswer = "请,先,登记,信息。",
        audioToSpeak = "请先登记信息。"
    ),
    Exercise(
        id = "u151_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我注册了新账号。",
        targetPinyin = "Wǒ zhùcè le xīn zhànghào.",
        targetTranslation = "Saya sudah mendaftar akun baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "注册:zhùcè", "账号。:zhànghào.", "我:Wǒ", "了:le"),
        correctAnswer = "我,注册,了,新,账号。",
        audioToSpeak = "我注册了新账号。"
    ),
    Exercise(
        id = "u151_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请先登记信息。",
        targetPinyin = "Qǐng xiān dēngjì xìnxī.",
        targetTranslation = "Tolong daftarkan informasi dulu.",
        sentenceWithBlank = "____ 先 登记 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "信息。:xìnxī.", "先:xiān", "登记:dēngjì"),
        correctAnswer = "请,信息。",
        audioToSpeak = "请先登记信息。"
    ),
    Exercise(
        id = "u151_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我注册了新账号。",
        targetPinyin = "Wǒ zhùcè le xīn zhànghào.",
        targetTranslation = "Saya sudah mendaftar akun baru.",
        sentenceWithBlank = "____ 注册 了 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "账号。:zhànghào.", "新:xīn", "注册:zhùcè"),
        correctAnswer = "我,账号。",
        audioToSpeak = "我注册了新账号。"
    ),
    Exercise(
        id = "u151_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登记",
        targetPinyin = "dēngjì",
        targetTranslation = "Mendaftar / mencatat",
        correctAnswer = "Mendaftar / mencatat",
        audioToSpeak = "登记",
        pictureOptions = listOf(
            PictureOption("u151_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u151_s4_p1_opt1_1", "Mendaftar / mencatat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u151_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u151_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注册",
        targetPinyin = "zhùcè",
        targetTranslation = "Mendaftar akun / registrasi",
        correctAnswer = "Mendaftar akun / registrasi",
        audioToSpeak = "注册",
        pictureOptions = listOf(
            PictureOption("u151_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u151_s4_p1_opt2_1", "Mendaftar akun / registrasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u151_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u151_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u151_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记载",
        targetPinyin = "jìzǎi",
        targetTranslation = "Mencatat sejarah",
        correctAnswer = "Mencatat sejarah",
        audioToSpeak = "记载",
        pictureOptions = listOf(
            PictureOption("u151_s4_p1_q3_pc1_opt3", "Mencatat sejarah", "", R.drawable.art_edu_notebook, true),
            PictureOption("u151_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u151_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u151_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s4_p1_m3_1", "登记", "dēngjì", "Mendaftar / mencatat"),
            MatchPairItem("u151_s4_p1_m3_2", "注册", "zhùcè", "Mendaftar akun / registrasi"),
            MatchPairItem("u151_s4_p1_m3_3", "记载", "jìzǎi", "Mencatat sejarah")
        )
    ),

    Exercise(
        id = "u151_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaftar / mencatat",
        sentenceWithBlank = "登记 (________)",
        targetHanzi = "登记",
        targetPinyin = "dēngjì",
        correctAnswer = "dengji",
        keyboardKeys = listOf("d", "e", "n", "g", "j", "i", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "登记"
    ),

    Exercise(
        id = "u151_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaftar akun / registrasi",
        sentenceWithBlank = "注册 (________)",
        targetHanzi = "注册",
        targetPinyin = "zhùcè",
        correctAnswer = "zhuce",
        keyboardKeys = listOf("z", "h", "u", "c", "e", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "注册"
    ),

    Exercise(
        id = "u151_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 先 登记 信息。",
        targetPinyin = "Qǐng xiān dēngjì xìnxī.",
        targetTranslation = "Tolong daftarkan informasi dulu.",
        correctAnswer = "Tolong daftarkan informasi dulu.",
        audioToSpeak = "请先登记信息。",
        options = listOf(
            "Tolong daftarkan informasi dulu.",
            "Tolong konfirmasi waktunya sebentar.",
            "Saya hampir tidak mengenalinya.",
            "Kita harus sadar diri mematuhi aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u151_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 注册 了 新 账号。",
        targetPinyin = "Wǒ zhùcè le xīn zhànghào.",
        targetTranslation = "Saya sudah mendaftar akun baru.",
        correctAnswer = "Saya sudah mendaftar akun baru.",
        illustrationRes = 0,
        audioToSpeak = "我注册了新账号。",
        options = listOf(
            "Saya sudah mendaftar akun baru.",
            "Masuk gedung perlu mendaftar di resepsionis.",
            "Dia memimpin kami berkeliling.",
            "Tim kami sementara unggul."
        )
    ),

    Exercise(
        id = "u151_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong daftarkan informasi dulu.",
        targetHanzi = "请 先 登记 信息。",
        targetPinyin = "Qǐng xiān dēngjì xìnxī.",
        wordChips = listOf("先:xiān", "请:Qǐng", "信息。:xìnxī.", "登记:dēngjì"),
        correctAnswer = "请,先,登记,信息。",
        illustrationRes = 0,
        audioToSpeak = "请先登记信息。"
    ),

    Exercise(
        id = "u151_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah mendaftar akun baru.",
        targetHanzi = "我 注册 了 新 账号。",
        targetPinyin = "Wǒ zhùcè le xīn zhànghào.",
        wordChips = listOf("新:xīn", "注册:zhùcè", "账号。:zhànghào.", "我:Wǒ", "了:le"),
        correctAnswer = "我,注册,了,新,账号。",
        audioToSpeak = "我注册了新账号。"
    )
)

val bab151Stage4Part2Exercises = listOf(
    Exercise(
        id = "u151_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注册",
        targetPinyin = "zhùcè",
        targetTranslation = "Mendaftar akun / registrasi",
        correctAnswer = "Mendaftar akun / registrasi",
        audioToSpeak = "注册",
        pictureOptions = listOf(
            PictureOption("u151_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u151_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u151_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u151_s4_p2_opt1_1", "Mendaftar akun / registrasi", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u151_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记载",
        targetPinyin = "jìzǎi",
        targetTranslation = "Mencatat sejarah",
        correctAnswer = "Mencatat sejarah",
        audioToSpeak = "记载",
        pictureOptions = listOf(
            PictureOption("u151_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s4_p2_opt2_1", "Mencatat sejarah", "", R.drawable.art_edu_notebook, true),
            PictureOption("u151_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u151_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u151_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "登记",
        targetPinyin = "dēngjì",
        targetTranslation = "Mendaftar / mencatat",
        correctAnswer = "Mendaftar / mencatat",
        audioToSpeak = "登记",
        pictureOptions = listOf(
            PictureOption("u151_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u151_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u151_s4_p2_q3_pc1_opt4", "Mendaftar / mencatat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u151_s4_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u151_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s4_p2_m3_1", "登记", "dēngjì", "Mendaftar / mencatat"),
            MatchPairItem("u151_s4_p2_m3_2", "注册", "zhùcè", "Mendaftar akun / registrasi"),
            MatchPairItem("u151_s4_p2_m3_3", "记载", "jìzǎi", "Mencatat sejarah")
        )
    ),

    Exercise(
        id = "u151_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaftar akun / registrasi",
        sentenceWithBlank = "注册 (________)",
        targetHanzi = "注册",
        targetPinyin = "zhùcè",
        correctAnswer = "zhuce",
        keyboardKeys = listOf("z", "h", "u", "c", "e", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "注册"
    ),

    Exercise(
        id = "u151_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencatat sejarah",
        sentenceWithBlank = "记载 (________)",
        targetHanzi = "记载",
        targetPinyin = "jìzǎi",
        correctAnswer = "jizai",
        keyboardKeys = listOf("j", "i", "z", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "记载"
    ),

    Exercise(
        id = "u151_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "历史 书 上 记载 了 这件事。",
        targetPinyin = "Lìshǐ shū shàng jìzǎi le zhèjiànshì.",
        targetTranslation = "Buku sejarah mencatat peristiwa ini.",
        correctAnswer = "Buku sejarah mencatat peristiwa ini.",
        audioToSpeak = "历史书上记载了这件事。",
        options = listOf(
            "Buku sejarah mencatat peristiwa ini.",
            "Saya hampir tidak mengenalinya.",
            "Kita harus sadar diri mematuhi aturan lalu lintas.",
            "Tolong daftarkan informasi dulu."
        )
    ),

    Exercise(
        id = "u151_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "进 大楼 需要 在 前台 登记。",
        targetPinyin = "Jìn dàlóu xūyào zài qiántái dēngjì.",
        targetTranslation = "Masuk gedung perlu mendaftar di resepsionis.",
        correctAnswer = "Masuk gedung perlu mendaftar di resepsionis.",
        illustrationRes = 0,
        audioToSpeak = "进大楼需要在前台登记。",
        options = listOf(
            "Masuk gedung perlu mendaftar di resepsionis.",
            "Dia memimpin kami berkeliling.",
            "Tim kami sementara unggul.",
            "Silakan ambil paket Anda di lantai satu."
        )
    ),

    Exercise(
        id = "u151_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku sejarah mencatat peristiwa ini.",
        targetHanzi = "历史 书 上 记载 了 这件事。",
        targetPinyin = "Lìshǐ shū shàng jìzǎi le zhèjiànshì.",
        wordChips = listOf("书:shū", "这件事。:zhèjiànshì.", "历史:Lìshǐ", "记载:jìzǎi", "了:le", "上:shàng"),
        correctAnswer = "历史,书,上,记载,了,这件事。",
        illustrationRes = 0,
        audioToSpeak = "历史书上记载了这件事。"
    ),

    Exercise(
        id = "u151_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk gedung perlu mendaftar di resepsionis.",
        targetHanzi = "进 大楼 需要 在 前台 登记。",
        targetPinyin = "Jìn dàlóu xūyào zài qiántái dēngjì.",
        wordChips = listOf("登记。:dēngjì.", "进:Jìn", "需要:xūyào", "在:zài", "前台:qiántái", "大楼:dàlóu"),
        correctAnswer = "进,大楼,需要,在,前台,登记。",
        audioToSpeak = "进大楼需要在前台登记。"
    )
)
