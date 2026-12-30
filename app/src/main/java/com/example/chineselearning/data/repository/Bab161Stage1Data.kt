package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab161Stage1Part1Exercises = listOf(
    Exercise(
        id = "u161_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去银行存款。",
        targetPinyin = "Wǒ qù yínháng cúnkuǎn.",
        targetTranslation = "Saya pergi ke bank menabung.",
        dialogueSpeakerText = "请写你的账号。",
        dialogueSpeakerPinyin = "Qǐng xiě nǐ de zhànghào.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "去:qù", "存款。:cúnkuǎn.", "银行:yínháng"),
        correctAnswer = "我,去,银行,存款。",
        audioToSpeak = "我去银行存款。"
    ),
    Exercise(
        id = "u161_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请写你的账号。",
        targetPinyin = "Qǐng xiě nǐ de zhànghào.",
        targetTranslation = "Tolong tulis nomor rekeningmu.",
        dialogueSpeakerText = "我去银行存款。",
        dialogueSpeakerPinyin = "Wǒ qù yínháng cúnkuǎn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "的:de", "账号。:zhànghào.", "请:Qǐng", "写:xiě"),
        correctAnswer = "请,写,你,的,账号。",
        audioToSpeak = "请写你的账号。"
    ),
    Exercise(
        id = "u161_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去银行存款。",
        targetPinyin = "Wǒ qù yínháng cúnkuǎn.",
        targetTranslation = "Saya pergi ke bank menabung.",
        sentenceWithBlank = "____ 去 银行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "存款。:cúnkuǎn.", "去:qù", "银行:yínháng"),
        correctAnswer = "我,存款。",
        audioToSpeak = "我去银行存款。"
    ),
    Exercise(
        id = "u161_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请写你的账号。",
        targetPinyin = "Qǐng xiě nǐ de zhànghào.",
        targetTranslation = "Tolong tulis nomor rekeningmu.",
        sentenceWithBlank = "____ 写 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "账号。:zhànghào.", "你:nǐ", "的:de"),
        correctAnswer = "请,账号。",
        audioToSpeak = "请写你的账号。"
    ),
    Exercise(
        id = "u161_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账户",
        targetPinyin = "zhànghù",
        targetTranslation = "Rekening / akun",
        correctAnswer = "Rekening / akun",
        audioToSpeak = "账户",
        pictureOptions = listOf(
            PictureOption("u161_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u161_s1_p1_opt1_1", "Rekening / akun", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u161_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账号",
        targetPinyin = "zhànghào",
        targetTranslation = "Nomor rekening / akun",
        correctAnswer = "Nomor rekening / akun",
        audioToSpeak = "账号",
        pictureOptions = listOf(
            PictureOption("u161_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u161_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u161_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u161_s1_p1_opt2_1", "Nomor rekening / akun", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u161_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存款",
        targetPinyin = "cúnkuǎn",
        targetTranslation = "Deposito / tabungan",
        correctAnswer = "Deposito / tabungan",
        audioToSpeak = "存款",
        pictureOptions = listOf(
            PictureOption("u161_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u161_s1_p1_q3_pc1_opt2", "Deposito / tabungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u161_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u161_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u161_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s1_p1_m3_1", "账户", "zhànghù", "Rekening / akun"),
            MatchPairItem("u161_s1_p1_m3_2", "账号", "zhànghào", "Nomor rekening / akun"),
            MatchPairItem("u161_s1_p1_m3_3", "存款", "cúnkuǎn", "Deposito / tabungan")
        )
    ),

    Exercise(
        id = "u161_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rekening / akun",
        sentenceWithBlank = "账户 (________)",
        targetHanzi = "账户",
        targetPinyin = "zhànghù",
        correctAnswer = "zhanghu",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "u", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "账户"
    ),

    Exercise(
        id = "u161_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nomor rekening / akun",
        sentenceWithBlank = "账号 (________)",
        targetHanzi = "账号",
        targetPinyin = "zhànghào",
        correctAnswer = "zhanghao",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "o", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "账号"
    ),

    Exercise(
        id = "u161_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 银行 存款。",
        targetPinyin = "Wǒ qù yínháng cúnkuǎn.",
        targetTranslation = "Saya pergi ke bank menabung.",
        correctAnswer = "Saya pergi ke bank menabung.",
        audioToSpeak = "我去银行存款。",
        options = listOf(
            "Saya pergi ke bank menabung.",
            "Perusahaan membutuhkan banyak dana.",
            "Dia sangat fokus dalam bekerja.",
            "Saya mengirim CV ke perusahaan itu."
        )
    ),

    Exercise(
        id = "u161_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 写 你 的 账号。",
        targetPinyin = "Qǐng xiě nǐ de zhànghào.",
        targetTranslation = "Tolong tulis nomor rekeningmu.",
        correctAnswer = "Tolong tulis nomor rekeningmu.",
        illustrationRes = 0,
        audioToSpeak = "请写你的账号。",
        options = listOf(
            "Tolong tulis nomor rekeningmu.",
            "Saya mengirim CV ke perusahaan itu.",
            "Kami mencurahkan banyak waktu untuk belajar.",
            "Laba tahun ini sangat tinggi."
        )
    ),

    Exercise(
        id = "u161_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke bank menabung.",
        targetHanzi = "我 去 银行 存款。",
        targetPinyin = "Wǒ qù yínháng cúnkuǎn.",
        wordChips = listOf("我:Wǒ", "去:qù", "存款。:cúnkuǎn.", "银行:yínháng"),
        correctAnswer = "我,去,银行,存款。",
        illustrationRes = 0,
        audioToSpeak = "我去银行存款。"
    ),

    Exercise(
        id = "u161_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tulis nomor rekeningmu.",
        targetHanzi = "请 写 你 的 账号。",
        targetPinyin = "Qǐng xiě nǐ de zhànghào.",
        wordChips = listOf("你:nǐ", "的:de", "账号。:zhànghào.", "请:Qǐng", "写:xiě"),
        correctAnswer = "请,写,你,的,账号。",
        audioToSpeak = "请写你的账号。"
    )
)

val bab161Stage1Part2Exercises = listOf(
    Exercise(
        id = "u161_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账号",
        targetPinyin = "zhànghào",
        targetTranslation = "Nomor rekening / akun",
        correctAnswer = "Nomor rekening / akun",
        audioToSpeak = "账号",
        pictureOptions = listOf(
            PictureOption("u161_s1_p2_opt1_1", "Nomor rekening / akun", "", R.drawable.art_etq_gift, true),
            PictureOption("u161_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u161_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u161_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u161_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存款",
        targetPinyin = "cúnkuǎn",
        targetTranslation = "Deposito / tabungan",
        correctAnswer = "Deposito / tabungan",
        audioToSpeak = "存款",
        pictureOptions = listOf(
            PictureOption("u161_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u161_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u161_s1_p2_opt2_1", "Deposito / tabungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u161_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u161_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "账户",
        targetPinyin = "zhànghù",
        targetTranslation = "Rekening / akun",
        correctAnswer = "Rekening / akun",
        audioToSpeak = "账户",
        pictureOptions = listOf(
            PictureOption("u161_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u161_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u161_s1_p2_q3_pc1_opt4", "Rekening / akun", "", R.drawable.art_fam_home, true),
            PictureOption("u161_s1_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u161_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u161_s1_p2_m3_1", "账户", "zhànghù", "Rekening / akun"),
            MatchPairItem("u161_s1_p2_m3_2", "账号", "zhànghào", "Nomor rekening / akun"),
            MatchPairItem("u161_s1_p2_m3_3", "存款", "cúnkuǎn", "Deposito / tabungan")
        )
    ),

    Exercise(
        id = "u161_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nomor rekening / akun",
        sentenceWithBlank = "账号 (________)",
        targetHanzi = "账号",
        targetPinyin = "zhànghào",
        correctAnswer = "zhanghao",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "o", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "账号"
    ),

    Exercise(
        id = "u161_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Deposito / tabungan",
        sentenceWithBlank = "存款 (________)",
        targetHanzi = "存款",
        targetPinyin = "cúnkuǎn",
        correctAnswer = "cunkuan",
        keyboardKeys = listOf("c", "u", "n", "k", "a", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "存款"
    ),

    Exercise(
        id = "u161_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 银行 开了 新 账户。",
        targetPinyin = "Wǒ zài yínháng kāile xīn zhànghù.",
        targetTranslation = "Saya membuka rekening baru di bank.",
        correctAnswer = "Saya membuka rekening baru di bank.",
        audioToSpeak = "我在银行开了新账户。",
        options = listOf(
            "Saya membuka rekening baru di bank.",
            "Dia sangat fokus dalam bekerja.",
            "Saya mengirim CV ke perusahaan itu.",
            "Kami mencurahkan banyak waktu untuk belajar."
        )
    ),

    Exercise(
        id = "u161_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 忘记 了 自己的 登录 账号。",
        targetPinyin = "Wǒ wàngjì le zìjǐde dēnglù zhànghào.",
        targetTranslation = "Saya lupa nomor akun masuk saya sendiri.",
        correctAnswer = "Saya lupa nomor akun masuk saya sendiri.",
        illustrationRes = 0,
        audioToSpeak = "我忘记了自己的登录账号。",
        options = listOf(
            "Saya lupa nomor akun masuk saya sendiri.",
            "Kami mencurahkan banyak waktu untuk belajar.",
            "Laba tahun ini sangat tinggi.",
            "Toko ini merugi."
        )
    ),

    Exercise(
        id = "u161_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membuka rekening baru di bank.",
        targetHanzi = "我 在 银行 开了 新 账户。",
        targetPinyin = "Wǒ zài yínháng kāile xīn zhànghù.",
        wordChips = listOf("账户。:zhànghù.", "银行:yínháng", "开了:kāile", "新:xīn", "我:Wǒ", "在:zài"),
        correctAnswer = "我,在,银行,开了,新,账户。",
        illustrationRes = 0,
        audioToSpeak = "我在银行开了新账户。"
    ),

    Exercise(
        id = "u161_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya lupa nomor akun masuk saya sendiri.",
        targetHanzi = "我 忘记 了 自己的 登录 账号。",
        targetPinyin = "Wǒ wàngjì le zìjǐde dēnglù zhànghào.",
        wordChips = listOf("我:Wǒ", "账号。:zhànghào.", "登录:dēnglù", "了:le", "忘记:wàngjì", "自己的:zìjǐde"),
        correctAnswer = "我,忘记,了,自己的,登录,账号。",
        audioToSpeak = "我忘记了自己的登录账号。"
    )
)
