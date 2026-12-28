package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 3: Definisi, Memastikan & Khusus
 * Kosakata: 定义 (dìngyì), 认定 (rèndìng), 特定 (tèdìng)
 */

val bab254Stage3Part1Exercises = listOf(
    Exercise(
        id = "u254_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定义",
        targetPinyin = "dìngyì",
        targetTranslation = "definisi",
        correctAnswer = "definisi",
        audioToSpeak = "定义",
        pictureOptions = listOf(
            PictureOption("u254_s3_p1_p1_1", "definisi", "", R.drawable.art_tour_travel, true),
            PictureOption("u254_s3_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s3_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s3_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u254_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认定",
        targetPinyin = "rèndìng",
        targetTranslation = "meyakini / menetapkan",
        correctAnswer = "meyakini / menetapkan",
        audioToSpeak = "认定",
        pictureOptions = listOf(
            PictureOption("u254_s3_p1_p2_1", "meyakini / menetapkan", "", R.drawable.art_two_friends, true),
            PictureOption("u254_s3_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s3_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s3_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u254_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s3_p1_q3_1", "定义", "dìngyì", "definisi"),
            MatchPairItem("u254_s3_p1_q3_2", "认定", "rèndìng", "meyakini / menetapkan"),
            MatchPairItem("u254_s3_p1_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s3_p1_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "definisi",
        sentenceWithBlank = "定义 (________)",
        targetHanzi = "定义",
        targetPinyin = "dìngyì",
        correctAnswer = "dingyi",
        keyboardKeys = listOf("d", "i", "n", "g", "y", "a", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "定义"
    ),
    Exercise(
        id = "u254_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meyakini / menetapkan",
        sentenceWithBlank = "认定 (________)",
        targetHanzi = "认定",
        targetPinyin = "rèndìng",
        correctAnswer = "rending",
        keyboardKeys = listOf("r", "e", "n", "d", "i", "g", "a", "o", "u", "b", "h", "j"),
        audioToSpeak = "认定"
    ),
    Exercise(
        id = "u254_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人对 幸福 的 定义 都 不太 一样",
        targetPinyin = "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng",
        targetTranslation = "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
        options = listOf(
            "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
        audioToSpeak = "每个人对幸福的定义都不太一样。"
    ),
    Exercise(
        id = "u254_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 认定 了 目标 就要 坚持 做 下去",
        targetPinyin = "Zhǐyào rèndìng le mùbiāo jiùyào jiānchí zuò xiàqù",
        targetTranslation = "Jika sudah menetapkan tujuan, harus tekun menjalankannya.",
        options = listOf(
            "Jika sudah menetapkan tujuan, harus tekun menjalankannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika sudah menetapkan tujuan, harus tekun menjalankannya.",
        audioToSpeak = "只要认定了目标就要坚持做下去。"
    ),
    Exercise(
        id = "u254_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每个 人对 幸福 的 定义 都 不太 一样",
        targetPinyin = "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng",
        targetTranslation = "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
        sentenceWithBlank = "Definisi kebahagiaan bagi setiap orang berbeda-beda. (arti 定义 = ________)",
        options = listOf("definisi", "krisis", "salah paham", "sukses sempurna"),
        correctAnswer = "definisi",
        audioToSpeak = "每个人对幸福的定义都不太一样。"
    ),
    Exercise(
        id = "u254_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
        targetHanzi = "每个 人对 幸福 的 定义 都 不太 一样",
        targetPinyin = "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng",
        wordChips = listOf("每个:Měigè", "人对:rénduì", "幸福:xìngfú", "的:de", "定义:dìngyì", "都:dōu", "不太:bútài", "一样:yíyàng"),
        correctAnswer = "每个,人对,幸福,的,定义,都,不太,一样",
        illustrationRes = 0,
        audioToSpeak = "每个人对幸福的定义都不太一样。"
    ),
    Exercise(
        id = "u254_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jika sudah menetapkan tujuan, harus tekun menjalankannya.",
        targetHanzi = "只要 认定 了 目标 就要 坚持 做 下去",
        targetPinyin = "Zhǐyào rèndìng le mùbiāo jiùyào jiānchí zuò xiàqù",
        wordChips = listOf("只要:Zhǐyào", "认定:rèndìng", "了:le", "目标:mùbiāo", "就要:jiùyào", "坚持:jiānchí", "做:zuò", "下去:xiàqù"),
        correctAnswer = "只要,认定,了,目标,就要,坚持,做,下去",
        audioToSpeak = "只要认定了目标就要坚持做下去。"
    )
)

val bab254Stage3Part2Exercises = listOf(
    Exercise(
        id = "u254_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认定",
        targetPinyin = "rèndìng",
        targetTranslation = "meyakini / menetapkan",
        correctAnswer = "meyakini / menetapkan",
        audioToSpeak = "认定",
        pictureOptions = listOf(
            PictureOption("u254_s3_p2_p1_1", "meyakini / menetapkan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u254_s3_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s3_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u254_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "特定",
        targetPinyin = "tèdìng",
        targetTranslation = "tertentu / khusus",
        correctAnswer = "tertentu / khusus",
        audioToSpeak = "特定",
        pictureOptions = listOf(
            PictureOption("u254_s3_p2_p2_1", "tertentu / khusus", "", R.drawable.art_work_clipboard, true),
            PictureOption("u254_s3_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u254_s3_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u254_s3_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u254_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s3_p2_q3_1", "认定", "rèndìng", "meyakini / menetapkan"),
            MatchPairItem("u254_s3_p2_q3_2", "特定", "tèdìng", "tertentu / khusus"),
            MatchPairItem("u254_s3_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s3_p2_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meyakini / menetapkan",
        sentenceWithBlank = "认定 (________)",
        targetHanzi = "认定",
        targetPinyin = "rèndìng",
        correctAnswer = "rending",
        keyboardKeys = listOf("r", "e", "n", "d", "i", "g", "a", "o", "u", "b", "h", "j"),
        audioToSpeak = "认定"
    ),
    Exercise(
        id = "u254_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertentu / khusus",
        sentenceWithBlank = "特定 (________)",
        targetHanzi = "特定",
        targetPinyin = "tèdìng",
        correctAnswer = "teding",
        keyboardKeys = listOf("t", "e", "d", "i", "n", "g", "a", "o", "u", "b", "h", "j"),
        audioToSpeak = "特定"
    ),
    Exercise(
        id = "u254_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这张 优惠券 只 在 特定 门店 才能 使用",
        targetPinyin = "Zhèzhāng yōuhuìquàn zhǐ zài tèdìng méndiàn cáinéng shǐyòng",
        targetTranslation = "Kupon diskon ini hanya bisa digunakan di gerai tertentu.",
        options = listOf(
            "Kupon diskon ini hanya bisa digunakan di gerai tertentu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kupon diskon ini hanya bisa digunakan di gerai tertentu.",
        audioToSpeak = "这张优惠券只在特定门店才能使用。"
    ),
    Exercise(
        id = "u254_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书上 用 简单的 例子 解释 了 这个 定义",
        targetPinyin = "Shūshàng yòng jiǎndānde lìzi jiěshì le zhège dìngyì",
        targetTranslation = "Di buku, definisi ini dijelaskan dengan contoh sederhana.",
        options = listOf(
            "Di buku, definisi ini dijelaskan dengan contoh sederhana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di buku, definisi ini dijelaskan dengan contoh sederhana.",
        audioToSpeak = "书上用简单的例子解释了这个定义。"
    ),
    Exercise(
        id = "u254_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这张 优惠券 只 在 特定 门店 才能 使用",
        targetPinyin = "Zhèzhāng yōuhuìquàn zhǐ zài tèdìng méndiàn cáinéng shǐyòng",
        targetTranslation = "Kupon diskon ini hanya bisa digunakan di gerai tertentu.",
        sentenceWithBlank = "Kupon diskon ini hanya bisa digunakan di gerai tertentu. (arti 认定 = ________)",
        options = listOf("meyakini", "krisis", "salah paham", "sukses sempurna"),
        correctAnswer = "meyakini",
        audioToSpeak = "这张优惠券只在特定门店才能使用。"
    ),
    Exercise(
        id = "u254_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kupon diskon ini hanya bisa digunakan di gerai tertentu.",
        targetHanzi = "这张 优惠券 只 在 特定 门店 才能 使用",
        targetPinyin = "Zhèzhāng yōuhuìquàn zhǐ zài tèdìng méndiàn cáinéng shǐyòng",
        wordChips = listOf("这张:Zhèzhāng", "优惠券:yōuhuìquàn", "只:zhǐ", "在:zài", "特定:tèdìng", "门店:méndiàn", "才能:cáinéng", "使用:shǐyòng"),
        correctAnswer = "这张,优惠券,只,在,特定,门店,才能,使用",
        illustrationRes = 0,
        audioToSpeak = "这张优惠券只在特定门店才能使用。"
    ),
    Exercise(
        id = "u254_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di buku, definisi ini dijelaskan dengan contoh sederhana.",
        targetHanzi = "书上 用 简单的 例子 解释 了 这个 定义",
        targetPinyin = "Shūshàng yòng jiǎndānde lìzi jiěshì le zhège dìngyì",
        wordChips = listOf("书上:Shūshàng", "用:yòng", "简单的:jiǎndānde", "例子:lìzi", "解释:jiěshì", "了:le", "这个:zhège", "定义:dìngyì"),
        correctAnswer = "书上,用,简单的,例子,解释,了,这个,定义",
        audioToSpeak = "书上用简单的例子解释了这个定义。"
    )
)
