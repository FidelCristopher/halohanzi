package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab151Stage5Part1Exercises = listOf(
    Exercise(
        id = "u151_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领",
        targetPinyin = "lǐng",
        targetTranslation = "Memimpin / kerah",
        correctAnswer = "Memimpin / kerah",
        audioToSpeak = "领",
        pictureOptions = listOf(
            PictureOption("u151_s5_p1_opt1_1", "Memimpin / kerah", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u151_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u151_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u151_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u151_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领取",
        targetPinyin = "lǐngqǔ",
        targetTranslation = "Mengambil / menerima",
        correctAnswer = "Mengambil / menerima",
        audioToSpeak = "领取",
        pictureOptions = listOf(
            PictureOption("u151_s5_p1_opt2_1", "Mengambil / menerima", "", R.drawable.art_gram_future, true),
            PictureOption("u151_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u151_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u151_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u151_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s5_p1_m3_1", "领", "lǐng", "Memimpin / kerah"),
            MatchPairItem("u151_s5_p1_m3_2", "领取", "lǐngqǔ", "Mengambil / menerima"),
            MatchPairItem("u151_s5_p1_m3_3", "领先", "lǐngxiān", "Unggul / memimpin")
        )
    ),

    Exercise(
        id = "u151_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memimpin / kerah",
        sentenceWithBlank = "领 (________)",
        targetHanzi = "领",
        targetPinyin = "lǐng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "m"),
        audioToSpeak = "领"
    ),

    Exercise(
        id = "u151_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengambil / menerima",
        sentenceWithBlank = "领取 (________)",
        targetHanzi = "领取",
        targetPinyin = "lǐngqǔ",
        correctAnswer = "lingqu",
        keyboardKeys = listOf("l", "i", "n", "g", "q", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "领取"
    ),

    Exercise(
        id = "u151_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 领 我们 参观。",
        targetPinyin = "Tā lǐng wǒmen cānguān.",
        targetTranslation = "Dia memimpin kami berkeliling.",
        correctAnswer = "Dia memimpin kami berkeliling.",
        audioToSpeak = "他领我们参观。",
        options = listOf(
            "Dia memimpin kami berkeliling.",
            "Kita harus sadar diri mematuhi aturan lalu lintas.",
            "Tolong daftarkan informasi dulu.",
            "Saya sudah mendaftar akun baru."
        )
    ),

    Exercise(
        id = "u151_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 队 暂时 领先。",
        targetPinyin = "Wǒmen duì zànshí lǐngxiān.",
        targetTranslation = "Tim kami sementara unggul.",
        correctAnswer = "Tim kami sementara unggul.",
        illustrationRes = 0,
        audioToSpeak = "我们队暂时领先。",
        options = listOf(
            "Tim kami sementara unggul.",
            "Silakan ambil paket Anda di lantai satu.",
            "Teknologi ini berada di posisi unggul secara global.",
            "Dia adalah pakar ternama."
        )
    ),

    Exercise(
        id = "u151_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memimpin kami berkeliling.",
        targetHanzi = "他 领 我们 参观。",
        targetPinyin = "Tā lǐng wǒmen cānguān.",
        wordChips = listOf("他:Tā", "领:lǐng", "我们:wǒmen", "参观。:cānguān."),
        correctAnswer = "他,领,我们,参观。",
        illustrationRes = 0,
        audioToSpeak = "他领我们参观。"
    ),

    Exercise(
        id = "u151_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami sementara unggul.",
        targetHanzi = "我们 队 暂时 领先。",
        targetPinyin = "Wǒmen duì zànshí lǐngxiān.",
        wordChips = listOf("我们:Wǒmen", "队:duì", "暂时:zànshí", "领先。:lǐngxiān."),
        correctAnswer = "我们,队,暂时,领先。",
        audioToSpeak = "我们队暂时领先。"
    )
)

val bab151Stage5Part2Exercises = listOf(
    Exercise(
        id = "u151_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领取",
        targetPinyin = "lǐngqǔ",
        targetTranslation = "Mengambil / menerima",
        correctAnswer = "Mengambil / menerima",
        audioToSpeak = "领取",
        pictureOptions = listOf(
            PictureOption("u151_s5_p2_opt1_1", "Mengambil / menerima", "", R.drawable.art_hobby_painting, true),
            PictureOption("u151_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u151_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u151_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u151_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "领先",
        targetPinyin = "lǐngxiān",
        targetTranslation = "Unggul / memimpin",
        correctAnswer = "Unggul / memimpin",
        audioToSpeak = "领先",
        pictureOptions = listOf(
            PictureOption("u151_s5_p2_opt2_1", "Unggul / memimpin", "", R.drawable.art_log_question, true),
            PictureOption("u151_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u151_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u151_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u151_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u151_s5_p2_m3_1", "领", "lǐng", "Memimpin / kerah"),
            MatchPairItem("u151_s5_p2_m3_2", "领取", "lǐngqǔ", "Mengambil / menerima"),
            MatchPairItem("u151_s5_p2_m3_3", "领先", "lǐngxiān", "Unggul / memimpin")
        )
    ),

    Exercise(
        id = "u151_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengambil / menerima",
        sentenceWithBlank = "领取 (________)",
        targetHanzi = "领取",
        targetPinyin = "lǐngqǔ",
        correctAnswer = "lingqu",
        keyboardKeys = listOf("l", "i", "n", "g", "q", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "领取"
    ),

    Exercise(
        id = "u151_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Unggul / memimpin",
        sentenceWithBlank = "领先 (________)",
        targetHanzi = "领先",
        targetPinyin = "lǐngxiān",
        correctAnswer = "lingxian",
        keyboardKeys = listOf("l", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "领先"
    ),

    Exercise(
        id = "u151_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 到 一楼 领取 您 包裹。",
        targetPinyin = "Qǐng dào yīlóu lǐngqǔ nín bāoguǒ.",
        targetTranslation = "Silakan ambil paket Anda di lantai satu.",
        correctAnswer = "Silakan ambil paket Anda di lantai satu.",
        audioToSpeak = "请到一楼领取您包裹。",
        options = listOf(
            "Silakan ambil paket Anda di lantai satu.",
            "Tolong daftarkan informasi dulu.",
            "Saya sudah mendaftar akun baru.",
            "Buku sejarah mencatat peristiwa ini."
        )
    ),

    Exercise(
        id = "u151_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这项 技术 在 全球 处于 领先。",
        targetPinyin = "Zhèxiàng jìshù zài quánqiú chǔyú lǐngxiān.",
        targetTranslation = "Teknologi ini berada di posisi unggul secara global.",
        correctAnswer = "Teknologi ini berada di posisi unggul secara global.",
        illustrationRes = 0,
        audioToSpeak = "这项技术在全球处于领先。",
        options = listOf(
            "Teknologi ini berada di posisi unggul secara global.",
            "Silakan ambil paket Anda di lantai satu.",
            "Dia adalah pakar ternama.",
            "Hari ini adalah hari jadi pernikahan."
        )
    ),

    Exercise(
        id = "u151_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan ambil paket Anda di lantai satu.",
        targetHanzi = "请 到 一楼 领取 您 包裹。",
        targetPinyin = "Qǐng dào yīlóu lǐngqǔ nín bāoguǒ.",
        wordChips = listOf("请:Qǐng", "到:dào", "一楼:yīlóu", "领取:lǐngqǔ", "您:nín", "包裹。:bāoguǒ."),
        correctAnswer = "请,到,一楼,领取,您,包裹。",
        illustrationRes = 0,
        audioToSpeak = "请到一楼领取您包裹。"
    ),

    Exercise(
        id = "u151_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi ini berada di posisi unggul secara global.",
        targetHanzi = "这项 技术 在 全球 处于 领先。",
        targetPinyin = "Zhèxiàng jìshù zài quánqiú chǔyú lǐngxiān.",
        wordChips = listOf("这项:Zhèxiàng", "技术:jìshù", "在:zài", "全球:quánqiú", "处于:chǔyú", "领先。:lǐngxiān."),
        correctAnswer = "这项,技术,在,全球,处于,领先。",
        audioToSpeak = "这项技术在全球处于领先。"
    )
)
