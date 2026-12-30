package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 3: Sepak Bola & Basket
 * Kosakata: 足球 (zúqiú), 篮球 (lánqiú)
 */

val bab25Stage3Part1Exercises = listOf(
    Exercise(
        id = "u25_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "昨晚的足球赛真精彩",
        targetPinyin = "Zuówǎn de zúqiúsài zhēn jīngcǎi",
        targetTranslation = "Pertandingan sepak bola semalam sungguh seru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("精彩:jīngcǎi", "昨晚:Zuówǎn", "足球赛:zúqiúsài", "真:zhēn", "的:de"),
        correctAnswer = "昨晚,的,足球赛,真,精彩",
        audioToSpeak = "昨晚的足球赛真精彩。"
    ),
    Exercise(
        id = "u25_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥很会打篮球",
        targetPinyin = "Gēge hěn huì dǎ lánqiú",
        targetTranslation = "Kakak sangat pandai main basket.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("哥哥:Gēge", "很:hěn", "篮球:lánqiú", "打:dǎ", "会:huì"),
        correctAnswer = "哥哥,很,会,打,篮球",
        audioToSpeak = "哥哥很会打篮球。"
    ),
    Exercise(
        id = "u25_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "昨晚的足球赛真精彩",
        targetPinyin = "Zuówǎn de zúqiúsài zhēn jīngcǎi",
        targetTranslation = "Pertandingan sepak bola semalam sungguh seru.",
        sentenceWithBlank = "____ 的 足球赛 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("昨晚:Zuówǎn", "精彩:jīngcǎi", "足球赛:zúqiúsài", "真:zhēn"),
        correctAnswer = "昨晚,精彩",
        audioToSpeak = "昨晚的足球赛真精彩。"
    ),
    Exercise(
        id = "u25_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥很会打篮球",
        targetPinyin = "Gēge hěn huì dǎ lánqiú",
        targetTranslation = "Kakak sangat pandai main basket.",
        sentenceWithBlank = "____ 很 会 打 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "篮球:lánqiú", "很:hěn", "打:dǎ"),
        correctAnswer = "哥哥,篮球",
        audioToSpeak = "哥哥很会打篮球。"
    ),
    Exercise(
        id = "u25_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足球",
        targetPinyin = "zúqiú",
        targetTranslation = "sepak bola",
        correctAnswer = "sepak bola",
        audioToSpeak = "足球",
        pictureOptions = listOf(
            PictureOption("u25_s3_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u25_s3_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u25_s3_p1_p1_1", "sepak bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u25_s3_p1_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u25_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "篮球",
        targetPinyin = "lánqiú",
        targetTranslation = "bola basket",
        correctAnswer = "bola basket",
        audioToSpeak = "篮球",
        pictureOptions = listOf(
            PictureOption("u25_s3_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u25_s3_p1_p2_1", "bola basket", "", R.drawable.art_sport_soccer, true),
            PictureOption("u25_s3_p1_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u25_s3_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u25_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s3_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u25_s3_p1_q3_pc1_opt3", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s3_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u25_s3_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u25_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s3_p1_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u25_s3_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s3_p1_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u25_s3_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u25_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s3_p1_q3_1", "足球", "zúqiú", "sepak bola"),
            MatchPairItem("u25_s3_p1_q3_2", "篮球", "lánqiú", "bola basket"),
            MatchPairItem("u25_s3_p1_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s3_p1_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepak bola",
        sentenceWithBlank = "足球 (________)",
        targetHanzi = "足球",
        targetPinyin = "zúqiú",
        correctAnswer = "zuqiu",
        keyboardKeys = listOf("z", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "足球"
    ),
    Exercise(
        id = "u25_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bola basket",
        sentenceWithBlank = "篮球 (________)",
        targetHanzi = "篮球",
        targetPinyin = "lánqiú",
        correctAnswer = "lanqiu",
        keyboardKeys = listOf("l", "a", "n", "q", "i", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "篮球"
    ),
    Exercise(
        id = "u25_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨晚 的 足球赛 真 精彩",
        targetPinyin = "Zuówǎn de zúqiúsài zhēn jīngcǎi",
        targetTranslation = "Pertandingan sepak bola semalam sungguh seru.",
        options = listOf(
            "Pertandingan sepak bola semalam sungguh seru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertandingan sepak bola semalam sungguh seru.",
        audioToSpeak = "昨晚的足球赛真精彩。"
    ),
    Exercise(
        id = "u25_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 很 会 打 篮球",
        targetPinyin = "Gēge hěn huì dǎ lánqiú",
        targetTranslation = "Kakak sangat pandai main basket.",
        options = listOf(
            "Kakak sangat pandai main basket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak sangat pandai main basket.",
        audioToSpeak = "哥哥很会打篮球。"
    ),
    Exercise(
        id = "u25_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨晚 的 足球赛 真 精彩",
        targetPinyin = "Zuówǎn de zúqiúsài zhēn jīngcǎi",
        targetTranslation = "Pertandingan sepak bola semalam sungguh seru.",
        sentenceWithBlank = "Pertandingan ________ semalam sungguh seru.",
        options = listOf("olahraga", "sepak bola", "berlari", "lari pagi"),
        correctAnswer = "sepak bola",
        audioToSpeak = "昨晚的足球赛真精彩。"
    ),
    Exercise(
        id = "u25_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingan sepak bola semalam sungguh seru.",
        targetHanzi = "昨晚 的 足球赛 真 精彩",
        targetPinyin = "Zuówǎn de zúqiúsài zhēn jīngcǎi",
        wordChips = listOf("精彩:jīngcǎi", "昨晚:Zuówǎn", "足球赛:zúqiúsài", "真:zhēn", "的:de"),
        correctAnswer = "昨晚,的,足球赛,真,精彩",
        illustrationRes = 0,
        audioToSpeak = "昨晚的足球赛真精彩。"
    ),
    Exercise(
        id = "u25_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakak sangat pandai main basket.",
        targetHanzi = "哥哥 很 会 打 篮球",
        targetPinyin = "Gēge hěn huì dǎ lánqiú",
        wordChips = listOf("哥哥:Gēge", "很:hěn", "篮球:lánqiú", "打:dǎ", "会:huì"),
        correctAnswer = "哥哥,很,会,打,篮球",
        audioToSpeak = "哥哥很会打篮球。"
    )
)

val bab25Stage3Part2Exercises = listOf(
    Exercise(
        id = "u25_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "足球",
        targetPinyin = "zúqiú",
        targetTranslation = "sepak bola",
        correctAnswer = "sepak bola",
        audioToSpeak = "足球",
        pictureOptions = listOf(
            PictureOption("u25_s3_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u25_s3_p2_p1_1", "sepak bola", "", R.drawable.art_sport_soccer, true),
            PictureOption("u25_s3_p2_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u25_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u25_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "篮球",
        targetPinyin = "lánqiú",
        targetTranslation = "bola basket",
        correctAnswer = "bola basket",
        audioToSpeak = "篮球",
        pictureOptions = listOf(
            PictureOption("u25_s3_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u25_s3_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u25_s3_p2_p2_1", "bola basket", "", R.drawable.art_sport_soccer, true),
            PictureOption("u25_s3_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s3_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u25_s3_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u25_s3_p2_q3_pc1_opt1", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s3_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u25_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s3_p2_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u25_s3_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u25_s3_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u25_s3_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u25_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s3_p2_q3_1", "足球", "zúqiú", "sepak bola"),
            MatchPairItem("u25_s3_p2_q3_2", "篮球", "lánqiú", "bola basket"),
            MatchPairItem("u25_s3_p2_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s3_p2_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepak bola",
        sentenceWithBlank = "足球 (________)",
        targetHanzi = "足球",
        targetPinyin = "zúqiú",
        correctAnswer = "zuqiu",
        keyboardKeys = listOf("z", "u", "q", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "足球"
    ),
    Exercise(
        id = "u25_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bola basket",
        sentenceWithBlank = "篮球 (________)",
        targetHanzi = "篮球",
        targetPinyin = "lánqiú",
        correctAnswer = "lanqiu",
        keyboardKeys = listOf("l", "a", "n", "q", "i", "u", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "篮球"
    ),
    Exercise(
        id = "u25_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "足球是 全世界 最受 欢迎的 运动 之一",
        targetPinyin = "Zúqiúshì quánshìjiè zuìshòu huānyíngde yùndòng zhīyī",
        targetTranslation = "Sepak bola adalah salah satu olahraga paling populer di dunia.",
        options = listOf(
            "Sepak bola adalah salah satu olahraga paling populer di dunia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepak bola adalah salah satu olahraga paling populer di dunia.",
        audioToSpeak = "足球是全世界最受欢迎的运动之一。"
    ),
    Exercise(
        id = "u25_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "放学后 我们 经常去 球场 打 篮球",
        targetPinyin = "Fàngxuéhòu wǒmen jīngchángqù qiúchǎng dǎ lánqiú",
        targetTranslation = "Sepulang sekolah kami sering ke lapangan main basket.",
        options = listOf(
            "Sepulang sekolah kami sering ke lapangan main basket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang sekolah kami sering ke lapangan main basket.",
        audioToSpeak = "放学后我们经常去球场打篮球。"
    ),
    Exercise(
        id = "u25_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "足球是 全世界 最受 欢迎的 运动 之一",
        targetPinyin = "Zúqiúshì quánshìjiè zuìshòu huānyíngde yùndòng zhīyī",
        targetTranslation = "Sepak bola adalah salah satu olahraga paling populer di dunia.",
        sentenceWithBlank = "________ adalah salah satu olahraga paling populer di dunia.",
        options = listOf("lari pagi", "sepak bola", "olahraga", "berlari"),
        correctAnswer = "sepak bola",
        audioToSpeak = "足球是全世界最受欢迎的运动之一。"
    ),
    Exercise(
        id = "u25_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepak bola adalah salah satu olahraga paling populer di dunia.",
        targetHanzi = "足球是 全世界 最受 欢迎的 运动 之一",
        targetPinyin = "Zúqiúshì quánshìjiè zuìshòu huānyíngde yùndòng zhīyī",
        wordChips = listOf("最受:zuìshòu", "运动:yùndòng", "之一:zhīyī", "欢迎的:huānyíngde", "全世界:quánshìjiè", "足球是:Zúqiúshì"),
        correctAnswer = "足球是,全世界,最受,欢迎的,运动,之一",
        illustrationRes = 0,
        audioToSpeak = "足球是全世界最受欢迎的运动之一。"
    ),
    Exercise(
        id = "u25_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepulang sekolah kami sering ke lapangan main basket.",
        targetHanzi = "放学后 我们 经常去 球场 打 篮球",
        targetPinyin = "Fàngxuéhòu wǒmen jīngchángqù qiúchǎng dǎ lánqiú",
        wordChips = listOf("打:dǎ", "我们:wǒmen", "放学后:Fàngxuéhòu", "经常去:jīngchángqù", "球场:qiúchǎng", "篮球:lánqiú"),
        correctAnswer = "放学后,我们,经常去,球场,打,篮球",
        audioToSpeak = "放学后我们经常去球场打篮球。"
    )
)
