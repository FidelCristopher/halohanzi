package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 3: Definisi, Memastikan & Khusus
 * Kosakata: 定义 (dìngyì), 认定 (rèndìng), 特定 (tèdìng)
 */

val bab254Stage3Part1Exercises = listOf(
    Exercise(
        id = "u254_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个人对幸福的定义都不太一样",
        targetPinyin = "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng",
        targetTranslation = "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
        dialogueSpeakerText = "只要认定了目标就要坚持做下去",
        dialogueSpeakerPinyin = "Zhǐyào rèndìng le mùbiāo jiùyào jiānchí zuò xiàqù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("定义:dìngyì", "人对:rénduì", "都:dōu", "幸福:xìngfú", "每个:Měigè", "一样:yíyàng", "的:de", "不太:bútài"),
        correctAnswer = "每个,人对,幸福,的,定义,都,不太,一样",
        audioToSpeak = "每个人对幸福的定义都不太一样。"
    ),
    Exercise(
        id = "u254_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "只要认定了目标就要坚持做下去",
        targetPinyin = "Zhǐyào rèndìng le mùbiāo jiùyào jiānchí zuò xiàqù",
        targetTranslation = "Jika sudah menetapkan tujuan, harus tekun menjalankannya.",
        dialogueSpeakerText = "每个人对幸福的定义都不太一样",
        dialogueSpeakerPinyin = "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坚持:jiānchí", "只要:Zhǐyào", "目标:mùbiāo", "了:le", "做:zuò", "就要:jiùyào", "下去:xiàqù", "认定:rèndìng"),
        correctAnswer = "只要,认定,了,目标,就要,坚持,做,下去",
        audioToSpeak = "只要认定了目标就要坚持做下去。"
    ),
    Exercise(
        id = "u254_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个人对幸福的定义都不太一样",
        targetPinyin = "Měigè rénduì xìngfú de dìngyì dōu bútài yíyàng",
        targetTranslation = "Definisi kebahagiaan bagi setiap orang berbeda-beda.",
        sentenceWithBlank = "____ 人对 幸福 的 定义 都 不太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个:Měigè", "一样:yíyàng", "定义:dìngyì", "人对:rénduì"),
        correctAnswer = "每个,一样",
        audioToSpeak = "每个人对幸福的定义都不太一样。"
    ),
    Exercise(
        id = "u254_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "只要认定了目标就要坚持做下去",
        targetPinyin = "Zhǐyào rèndìng le mùbiāo jiùyào jiānchí zuò xiàqù",
        targetTranslation = "Jika sudah menetapkan tujuan, harus tekun menjalankannya.",
        sentenceWithBlank = "____ 认定 了 目标 就要 坚持 做 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("只要:Zhǐyào", "下去:xiàqù", "坚持:jiānchí", "目标:mùbiāo"),
        correctAnswer = "只要,下去",
        audioToSpeak = "只要认定了目标就要坚持做下去。"
    ),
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
            PictureOption("u254_s3_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u254_s3_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u254_s3_p1_p1_1", "definisi", "", R.drawable.art_tour_travel, true),
            PictureOption("u254_s3_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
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
            PictureOption("u254_s3_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u254_s3_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u254_s3_p1_p2_1", "meyakini / menetapkan", "", R.drawable.art_fam_home, true),
            PictureOption("u254_s3_p1_p2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u254_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s3_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u254_s3_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u254_s3_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u254_s3_p1_q3_pc1_opt1", "krisis", "", R.drawable.art_med_emergency, true)
        )
    ),
    Exercise(
        id = "u254_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s3_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u254_s3_p1_q3_pc2_opt1", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s3_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u254_s3_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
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
        sentenceWithBlank = "________ kebahagiaan bagi setiap orang berbeda-beda.",
        options = listOf("salah paham", "definisi", "krisis", "sukses sempurna"),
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
        wordChips = listOf("定义:dìngyì", "人对:rénduì", "都:dōu", "幸福:xìngfú", "每个:Měigè", "一样:yíyàng", "的:de", "不太:bútài"),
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
        wordChips = listOf("坚持:jiānchí", "只要:Zhǐyào", "目标:mùbiāo", "了:le", "做:zuò", "就要:jiùyào", "下去:xiàqù", "认定:rèndìng"),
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
            PictureOption("u254_s3_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u254_s3_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u254_s3_p2_p1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u254_s3_p2_p1_1", "meyakini / menetapkan", "", R.drawable.art_fam_home, true)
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
            PictureOption("u254_s3_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u254_s3_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u254_s3_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u254_s3_p2_p2_1", "tertentu / khusus", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u254_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s3_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u254_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u254_s3_p2_q3_pc1_opt4", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s3_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u254_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s3_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u254_s3_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u254_s3_p2_q3_pc2_opt1", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s3_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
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
        sentenceWithBlank = "Arti dari 「认定」 adalah ________.",
        options = listOf("krisis", "sukses sempurna", "meyakini", "salah paham"),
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
        wordChips = listOf("优惠券:yōuhuìquàn", "使用:shǐyòng", "在:zài", "才能:cáinéng", "特定:tèdìng", "这张:Zhèzhāng", "只:zhǐ", "门店:méndiàn"),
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
        wordChips = listOf("简单的:jiǎndānde", "了:le", "这个:zhège", "定义:dìngyì", "书上:Shūshàng", "例子:lìzi", "用:yòng", "解释:jiěshì"),
        correctAnswer = "书上,用,简单的,例子,解释,了,这个,定义",
        audioToSpeak = "书上用简单的例子解释了这个定义。"
    )
)
