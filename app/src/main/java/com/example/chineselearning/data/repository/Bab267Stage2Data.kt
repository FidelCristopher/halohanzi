package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 267 - Stage 2: Kecuali, Selain Itu & Pengecualian
 * Kosakata: 除非 (chúfēi), 除 (chú), 例外 (lìwài)
 */

val bab267Stage2Part1Exercises = listOf(
    Exercise(
        id = "u267_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "除非提前预约否则周末很难排到位子",
        targetPinyin = "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi",
        targetTranslation = "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
        dialogueSpeakerText = "这项规定适用于所有成员无一例外",
        dialogueSpeakerPinyin = "Zhèxiàng guīdìng shìyòngyú suǒyǒu chéngyuán wú yī lìwài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("预约:yùyuē", "提前:tíqián", "位子:wèizi", "周末:zhōumò", "除非:Chúfēi", "很难:hěnnán", "排到:páidào", "否则:fǒuzé"),
        correctAnswer = "除非,提前,预约,否则,周末,很难,排到,位子",
        audioToSpeak = "除非提前预约否则周末很难排到位子。"
    ),
    Exercise(
        id = "u267_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这项规定适用于所有成员无一例外",
        targetPinyin = "Zhèxiàng guīdìng shìyòngyú suǒyǒu chéngyuán wú yī lìwài",
        targetTranslation = "Aturan ini berlaku bagi semua anggota tanpa terkecuali.",
        dialogueSpeakerText = "除非提前预约否则周末很难排到位子",
        dialogueSpeakerPinyin = "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这项:Zhèxiàng", "一:yī", "适用于:shìyòngyú", "成员:chéngyuán", "例外:lìwài", "所有:suǒyǒu", "规定:guīdìng", "无:wú"),
        correctAnswer = "这项,规定,适用于,所有,成员,无,一,例外",
        audioToSpeak = "这项规定适用于所有成员无一例外。"
    ),
    Exercise(
        id = "u267_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "除非提前预约否则周末很难排到位子",
        targetPinyin = "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi",
        targetTranslation = "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
        sentenceWithBlank = "____ 提前 预约 否则 周末 很难 排到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("除非:Chúfēi", "位子:wèizi", "预约:yùyuē", "提前:tíqián"),
        correctAnswer = "除非,位子",
        audioToSpeak = "除非提前预约否则周末很难排到位子。"
    ),
    Exercise(
        id = "u267_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这项规定适用于所有成员无一例外",
        targetPinyin = "Zhèxiàng guīdìng shìyòngyú suǒyǒu chéngyuán wú yī lìwài",
        targetTranslation = "Aturan ini berlaku bagi semua anggota tanpa terkecuali.",
        sentenceWithBlank = "____ 规定 适用于 所有 成员 无 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这项:Zhèxiàng", "例外:lìwài", "一:yī", "适用于:shìyòngyú"),
        correctAnswer = "这项,例外",
        audioToSpeak = "这项规定适用于所有成员无一例外。"
    ),
    Exercise(
        id = "u267_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除非",
        targetPinyin = "chúfēi",
        targetTranslation = "kecuali jika",
        correctAnswer = "kecuali jika",
        audioToSpeak = "除非",
        pictureOptions = listOf(
            PictureOption("u267_s2_p1_p1_1", "kecuali jika", "", R.drawable.art_edu_study, true),
            PictureOption("u267_s2_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u267_s2_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u267_s2_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u267_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除",
        targetPinyin = "chú",
        targetTranslation = "kecuali / selain",
        correctAnswer = "kecuali / selain",
        audioToSpeak = "除",
        pictureOptions = listOf(
            PictureOption("u267_s2_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u267_s2_p1_p2_1", "kecuali / selain", "", R.drawable.art_tour_travel, true),
            PictureOption("u267_s2_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u267_s2_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u267_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s2_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u267_s2_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u267_s2_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u267_s2_p1_q3_pc1_opt4", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u267_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s2_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u267_s2_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u267_s2_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u267_s2_p1_q3_pc2_opt4", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u267_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s2_p1_q3_1", "除非", "chúfēi", "kecuali jika"),
            MatchPairItem("u267_s2_p1_q3_2", "除", "chú", "kecuali / selain"),
            MatchPairItem("u267_s2_p1_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s2_p1_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecuali jika",
        sentenceWithBlank = "除非 (________)",
        targetHanzi = "除非",
        targetPinyin = "chúfēi",
        correctAnswer = "chufei",
        keyboardKeys = listOf("c", "h", "u", "f", "e", "i", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "除非"
    ),
    Exercise(
        id = "u267_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecuali / selain",
        sentenceWithBlank = "除 (________)",
        targetHanzi = "除",
        targetPinyin = "chú",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "除"
    ),
    Exercise(
        id = "u267_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除非 提前 预约 否则 周末 很难 排到 位子",
        targetPinyin = "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi",
        targetTranslation = "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
        options = listOf(
            "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
        audioToSpeak = "除非提前预约否则周末很难排到位子。"
    ),
    Exercise(
        id = "u267_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 规定 适用于 所有 成员 无 一 例外",
        targetPinyin = "Zhèxiàng guīdìng shìyòngyú suǒyǒu chéngyuán wú yī lìwài",
        targetTranslation = "Aturan ini berlaku bagi semua anggota tanpa terkecuali.",
        options = listOf(
            "Aturan ini berlaku bagi semua anggota tanpa terkecuali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aturan ini berlaku bagi semua anggota tanpa terkecuali.",
        audioToSpeak = "这项规定适用于所有成员无一例外。"
    ),
    Exercise(
        id = "u267_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "除非 提前 预约 否则 周末 很难 排到 位子",
        targetPinyin = "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi",
        targetTranslation = "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
        sentenceWithBlank = "Arti dari 「除非」 adalah ________.",
        options = listOf("meskipun", "kalaupun", "kecuali jika", "walaupun"),
        correctAnswer = "kecuali jika",
        audioToSpeak = "除非提前预约否则周末很难排到位子。"
    ),
    Exercise(
        id = "u267_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kecuali pesan tempat lebih awal, akhir pekan sulit dapat meja.",
        targetHanzi = "除非 提前 预约 否则 周末 很难 排到 位子",
        targetPinyin = "Chúfēi tíqián yùyuē fǒuzé zhōumò hěnnán páidào wèizi",
        wordChips = listOf("预约:yùyuē", "提前:tíqián", "位子:wèizi", "周末:zhōumò", "除非:Chúfēi", "很难:hěnnán", "排到:páidào", "否则:fǒuzé"),
        correctAnswer = "除非,提前,预约,否则,周末,很难,排到,位子",
        illustrationRes = 0,
        audioToSpeak = "除非提前预约否则周末很难排到位子。"
    ),
    Exercise(
        id = "u267_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aturan ini berlaku bagi semua anggota tanpa terkecuali.",
        targetHanzi = "这项 规定 适用于 所有 成员 无 一 例外",
        targetPinyin = "Zhèxiàng guīdìng shìyòngyú suǒyǒu chéngyuán wú yī lìwài",
        wordChips = listOf("这项:Zhèxiàng", "一:yī", "适用于:shìyòngyú", "成员:chéngyuán", "例外:lìwài", "所有:suǒyǒu", "规定:guīdìng", "无:wú"),
        correctAnswer = "这项,规定,适用于,所有,成员,无,一,例外",
        audioToSpeak = "这项规定适用于所有成员无一例外。"
    )
)

val bab267Stage2Part2Exercises = listOf(
    Exercise(
        id = "u267_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "除",
        targetPinyin = "chú",
        targetTranslation = "kecuali / selain",
        correctAnswer = "kecuali / selain",
        audioToSpeak = "除",
        pictureOptions = listOf(
            PictureOption("u267_s2_p2_p1_1", "kecuali / selain", "", R.drawable.art_two_friends, true),
            PictureOption("u267_s2_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u267_s2_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u267_s2_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u267_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "例外",
        targetPinyin = "lìwài",
        targetTranslation = "pengecualian",
        correctAnswer = "pengecualian",
        audioToSpeak = "例外",
        pictureOptions = listOf(
            PictureOption("u267_s2_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u267_s2_p2_p2_1", "pengecualian", "", R.drawable.art_pos_out, true),
            PictureOption("u267_s2_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u267_s2_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u267_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即便",
        targetPinyin = "jíbiàn",
        targetTranslation = "meskipun / sekalipun",
        correctAnswer = "meskipun / sekalipun",
        audioToSpeak = "即便",
        pictureOptions = listOf(
            PictureOption("u267_s2_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u267_s2_p2_q3_pc1_opt2", "meskipun / sekalipun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u267_s2_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u267_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u267_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就算",
        targetPinyin = "jiùsuàn",
        targetTranslation = "kalaupun / meskipun",
        correctAnswer = "kalaupun / meskipun",
        audioToSpeak = "就算",
        pictureOptions = listOf(
            PictureOption("u267_s2_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u267_s2_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u267_s2_p2_q3_pc2_opt3", "kalaupun / meskipun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u267_s2_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u267_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u267_s2_p2_q3_1", "除", "chú", "kecuali / selain"),
            MatchPairItem("u267_s2_p2_q3_2", "例外", "lìwài", "pengecualian"),
            MatchPairItem("u267_s2_p2_q3_3", "即便", "jíbiàn", "meskipun / sekalipun"),
            MatchPairItem("u267_s2_p2_q3_4", "就算", "jiùsuàn", "kalaupun / meskipun")
        )
    ),
    Exercise(
        id = "u267_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecuali / selain",
        sentenceWithBlank = "除 (________)",
        targetHanzi = "除",
        targetPinyin = "chú",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "除"
    ),
    Exercise(
        id = "u267_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengecualian",
        sentenceWithBlank = "例外 (________)",
        targetHanzi = "例外",
        targetPinyin = "lìwài",
        correctAnswer = "liwai",
        keyboardKeys = listOf("l", "i", "w", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "例外"
    ),
    Exercise(
        id = "u267_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除 星期一 闭馆 外 博物馆 每天 都 开放",
        targetPinyin = "Chú xīngqīyī bìguǎn wài bówùguǎn měitiān dōu kāifàng",
        targetTranslation = "Selain hari Senin tutup, museum buka setiap hari.",
        options = listOf(
            "Selain hari Senin tutup, museum buka setiap hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selain hari Senin tutup, museum buka setiap hari.",
        audioToSpeak = "除星期一闭馆外博物馆每天都开放。"
    ),
    Exercise(
        id = "u267_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 平时 很少 迟到 今天 只是 个 例外",
        targetPinyin = "Tā píngshí hěnshǎo chídào jīntiān zhǐshì gè lìwài",
        targetTranslation = "Dia biasanya jarang terlambat, hari ini hanya pengecualian.",
        options = listOf(
            "Dia biasanya jarang terlambat, hari ini hanya pengecualian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia biasanya jarang terlambat, hari ini hanya pengecualian.",
        audioToSpeak = "他平时很少迟到今天只是个例外。"
    ),
    Exercise(
        id = "u267_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "除 星期一 闭馆 外 博物馆 每天 都 开放",
        targetPinyin = "Chú xīngqīyī bìguǎn wài bówùguǎn měitiān dōu kāifàng",
        targetTranslation = "Selain hari Senin tutup, museum buka setiap hari.",
        sentenceWithBlank = "Arti dari 「除」 adalah ________.",
        options = listOf("meskipun", "kalaupun", "kecuali", "walaupun"),
        correctAnswer = "kecuali",
        audioToSpeak = "除星期一闭馆外博物馆每天都开放。"
    ),
    Exercise(
        id = "u267_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain hari Senin tutup, museum buka setiap hari.",
        targetHanzi = "除 星期一 闭馆 外 博物馆 每天 都 开放",
        targetPinyin = "Chú xīngqīyī bìguǎn wài bówùguǎn měitiān dōu kāifàng",
        wordChips = listOf("每天:měitiān", "除:Chú", "外:wài", "开放:kāifàng", "闭馆:bìguǎn", "星期一:xīngqīyī", "都:dōu", "博物馆:bówùguǎn"),
        correctAnswer = "除,星期一,闭馆,外,博物馆,每天,都,开放",
        illustrationRes = 0,
        audioToSpeak = "除星期一闭馆外博物馆每天都开放。"
    ),
    Exercise(
        id = "u267_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia biasanya jarang terlambat, hari ini hanya pengecualian.",
        targetHanzi = "他 平时 很少 迟到 今天 只是 个 例外",
        targetPinyin = "Tā píngshí hěnshǎo chídào jīntiān zhǐshì gè lìwài",
        wordChips = listOf("迟到:chídào", "今天:jīntiān", "个:gè", "例外:lìwài", "平时:píngshí", "很少:hěnshǎo", "只是:zhǐshì", "他:Tā"),
        correctAnswer = "他,平时,很少,迟到,今天,只是,个,例外",
        audioToSpeak = "他平时很少迟到今天只是个例外。"
    )
)
