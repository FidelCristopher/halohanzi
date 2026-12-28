package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 4: Memohon, Meminta Bantuan & Masukan
 * Kosakata: 求 (qiú), 求助 (qiúzhù), 征求 (zhēngqiú)
 */

val bab236Stage4Part1Exercises = listOf(
    Exercise(
        id = "u236_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求",
        targetPinyin = "qiú",
        targetTranslation = "meminta / mencari",
        correctAnswer = "meminta / mencari",
        audioToSpeak = "求",
        pictureOptions = listOf(
            PictureOption("u236_s4_p1_p1_1", "meminta / mencari", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u236_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求助",
        targetPinyin = "qiúzhù",
        targetTranslation = "meminta bantuan",
        correctAnswer = "meminta bantuan",
        audioToSpeak = "求助",
        pictureOptions = listOf(
            PictureOption("u236_s4_p1_p2_1", "meminta bantuan", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u236_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s4_p1_q3_1", "求", "qiú", "meminta / mencari"),
            MatchPairItem("u236_s4_p1_q3_2", "求助", "qiúzhù", "meminta bantuan"),
            MatchPairItem("u236_s4_p1_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s4_p1_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta / mencari",
        sentenceWithBlank = "求 (________)",
        targetHanzi = "求",
        targetPinyin = "qiú",
        correctAnswer = "qiu",
        keyboardKeys = listOf("q", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "求"
    ),
    Exercise(
        id = "u236_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta bantuan",
        sentenceWithBlank = "求助 (________)",
        targetHanzi = "求助",
        targetPinyin = "qiúzhù",
        correctAnswer = "qiuzhu",
        keyboardKeys = listOf("q", "i", "u", "z", "h", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "求助"
    ),
    Exercise(
        id = "u236_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 困难 时 别 害怕 向 朋友 求助",
        targetPinyin = "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù",
        targetTranslation = "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.",
        options = listOf(
            "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.",
        audioToSpeak = "遇到困难时别害怕向朋友求助。"
    ),
    Exercise(
        id = "u236_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "搬家 前 我 想 征求 一下 家人的 意见",
        targetPinyin = "Bānjiā qián wǒ xiǎng zhēngqiú yíxià jiārénde yìjiàn",
        targetTranslation = "Sebelum pindah rumah, saya ingin meminta pendapat keluarga dulu.",
        options = listOf(
            "Sebelum pindah rumah, saya ingin meminta pendapat keluarga dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum pindah rumah, saya ingin meminta pendapat keluarga dulu.",
        audioToSpeak = "搬家前我想征求一下家人的意见。"
    ),
    Exercise(
        id = "u236_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到 困难 时 别 害怕 向 朋友 求助",
        targetPinyin = "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù",
        targetTranslation = "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.",
        sentenceWithBlank = "Saat menghadapi kesulitan, jangan takut meminta bantuan teman. (arti 求 = ________)",
        options = listOf("meminta", "jumlah sesi", "suasana", "menikmati pemandangan"),
        correctAnswer = "meminta",
        audioToSpeak = "遇到困难时别害怕向朋友求助。"
    ),
    Exercise(
        id = "u236_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menghadapi kesulitan, jangan takut meminta bantuan teman.",
        targetHanzi = "遇到 困难 时 别 害怕 向 朋友 求助",
        targetPinyin = "Yùdào kùnnan shí bié hàipà xiàng péngyou qiúzhù",
        wordChips = listOf("遇到:Yùdào", "困难:kùnnan", "时:shí", "别:bié", "害怕:hàipà", "向:xiàng", "朋友:péngyou", "求助:qiúzhù"),
        correctAnswer = "遇到,困难,时,别,害怕,向,朋友,求助",
        illustrationRes = 0,
        audioToSpeak = "遇到困难时别害怕向朋友求助。"
    ),
    Exercise(
        id = "u236_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum pindah rumah, saya ingin meminta pendapat keluarga dulu.",
        targetHanzi = "搬家 前 我 想 征求 一下 家人的 意见",
        targetPinyin = "Bānjiā qián wǒ xiǎng zhēngqiú yíxià jiārénde yìjiàn",
        wordChips = listOf("搬家:Bānjiā", "前:qián", "我:wǒ", "想:xiǎng", "征求:zhēngqiú", "一下:yíxià", "家人的:jiārénde", "意见:yìjiàn"),
        correctAnswer = "搬家,前,我,想,征求,一下,家人的,意见",
        audioToSpeak = "搬家前我想征求一下家人的意见。"
    )
)

val bab236Stage4Part2Exercises = listOf(
    Exercise(
        id = "u236_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "求助",
        targetPinyin = "qiúzhù",
        targetTranslation = "meminta bantuan",
        correctAnswer = "meminta bantuan",
        audioToSpeak = "求助",
        pictureOptions = listOf(
            PictureOption("u236_s4_p2_p1_1", "meminta bantuan", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u236_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "征求",
        targetPinyin = "zhēngqiú",
        targetTranslation = "meminta pendapat",
        correctAnswer = "meminta pendapat",
        audioToSpeak = "征求",
        pictureOptions = listOf(
            PictureOption("u236_s4_p2_p2_1", "meminta pendapat", "", R.drawable.art_food_noodles, true),
            PictureOption("u236_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u236_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u236_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u236_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s4_p2_q3_1", "求助", "qiúzhù", "meminta bantuan"),
            MatchPairItem("u236_s4_p2_q3_2", "征求", "zhēngqiú", "meminta pendapat"),
            MatchPairItem("u236_s4_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s4_p2_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta bantuan",
        sentenceWithBlank = "求助 (________)",
        targetHanzi = "求助",
        targetPinyin = "qiúzhù",
        correctAnswer = "qiuzhu",
        keyboardKeys = listOf("q", "i", "u", "z", "h", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "求助"
    ),
    Exercise(
        id = "u236_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta pendapat",
        sentenceWithBlank = "征求 (________)",
        targetHanzi = "征求",
        targetPinyin = "zhēngqiú",
        correctAnswer = "zhengqiu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "i", "u", "a", "o", "b", "d"),
        audioToSpeak = "征求"
    ),
    Exercise(
        id = "u236_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做事 不要 只求 快 不求 好",
        targetPinyin = "Zuòshì búyào zhǐqiú kuài bùqiú hǎo",
        targetTranslation = "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas.",
        options = listOf(
            "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas.",
        audioToSpeak = "做事不要只求快不求好。"
    ),
    Exercise(
        id = "u236_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "迷路 的 游客 正在 向 警察 求助",
        targetPinyin = "Mílù de yóukè zhèngzài xiàng jǐngchá qiúzhù",
        targetTranslation = "Wisatawan yang tersesat sedang meminta bantuan kepada polisi.",
        options = listOf(
            "Wisatawan yang tersesat sedang meminta bantuan kepada polisi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Wisatawan yang tersesat sedang meminta bantuan kepada polisi.",
        audioToSpeak = "迷路的游客正在向警察求助。"
    ),
    Exercise(
        id = "u236_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "做事 不要 只求 快 不求 好",
        targetPinyin = "Zuòshì búyào zhǐqiú kuài bùqiú hǎo",
        targetTranslation = "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas.",
        sentenceWithBlank = "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas. (arti 求助 = ________)",
        options = listOf("meminta bantuan", "jumlah sesi", "suasana", "menikmati pemandangan"),
        correctAnswer = "meminta bantuan",
        audioToSpeak = "做事不要只求快不求好。"
    ),
    Exercise(
        id = "u236_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengerjakan sesuatu jangan hanya mengejar cepat tanpa kualitas.",
        targetHanzi = "做事 不要 只求 快 不求 好",
        targetPinyin = "Zuòshì búyào zhǐqiú kuài bùqiú hǎo",
        wordChips = listOf("做事:Zuòshì", "不要:búyào", "只求:zhǐqiú", "快:kuài", "不求:bùqiú", "好:hǎo"),
        correctAnswer = "做事,不要,只求,快,不求,好",
        illustrationRes = 0,
        audioToSpeak = "做事不要只求快不求好。"
    ),
    Exercise(
        id = "u236_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Wisatawan yang tersesat sedang meminta bantuan kepada polisi.",
        targetHanzi = "迷路 的 游客 正在 向 警察 求助",
        targetPinyin = "Mílù de yóukè zhèngzài xiàng jǐngchá qiúzhù",
        wordChips = listOf("迷路:Mílù", "的:de", "游客:yóukè", "正在:zhèngzài", "向:xiàng", "警察:jǐngchá", "求助:qiúzhù"),
        correctAnswer = "迷路,的,游客,正在,向,警察,求助",
        audioToSpeak = "迷路的游客正在向警察求助。"
    )
)
