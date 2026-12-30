package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 5: Panggilan, Rupa & Awal Bulan
 * Kosakata: 称呼 (chēnghu), 模样 (múyàng), 上旬 (shàngxún)
 */

val bab273Stage5Part1Exercises = listOf(
    Exercise(
        id = "u273_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "您好请问我应该怎么称呼您呢",
        targetPinyin = "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne",
        targetTranslation = "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
        dialogueSpeakerText = "十年没见老家已经变了全新的模样",
        dialogueSpeakerPinyin = "Shínián méijiàn lǎojiā yǐjīng biànle quánxīnde múyàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("应该:yīnggāi", "您:nín", "称呼:chēnghu", "请问:qǐngwèn", "您好:Nínhǎo", "我:wǒ", "怎么:zěnme", "呢:ne"),
        correctAnswer = "您好,请问,我,应该,怎么,称呼,您,呢",
        audioToSpeak = "您好请问我应该怎么称呼您呢。"
    ),
    Exercise(
        id = "u273_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "十年没见老家已经变了全新的模样",
        targetPinyin = "Shínián méijiàn lǎojiā yǐjīng biànle quánxīnde múyàng",
        targetTranslation = "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru.",
        dialogueSpeakerText = "您好请问我应该怎么称呼您呢",
        dialogueSpeakerPinyin = "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老家:lǎojiā", "已经:yǐjīng", "变了:biànle", "十年:Shínián", "全新的:quánxīnde", "没见:méijiàn", "模样:múyàng"),
        correctAnswer = "十年,没见,老家,已经,变了,全新的,模样",
        audioToSpeak = "十年没见老家已经变了全新的模样。"
    ),
    Exercise(
        id = "u273_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "您好请问我应该怎么称呼您呢",
        targetPinyin = "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne",
        targetTranslation = "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
        sentenceWithBlank = "____ 请问 我 应该 怎么 称呼 您 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("您好:Nínhǎo", "呢:ne", "应该:yīnggāi", "您:nín"),
        correctAnswer = "您好,呢",
        audioToSpeak = "您好请问我应该怎么称呼您呢。"
    ),
    Exercise(
        id = "u273_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "十年没见老家已经变了全新的模样",
        targetPinyin = "Shínián méijiàn lǎojiā yǐjīng biànle quánxīnde múyàng",
        targetTranslation = "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru.",
        sentenceWithBlank = "____ 没见 老家 已经 变了 全新的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("十年:Shínián", "模样:múyàng", "老家:lǎojiā", "已经:yǐjīng"),
        correctAnswer = "十年,模样",
        audioToSpeak = "十年没见老家已经变了全新的模样。"
    ),
    Exercise(
        id = "u273_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称呼",
        targetPinyin = "chēnghu",
        targetTranslation = "sapaan / memanggil",
        correctAnswer = "sapaan / memanggil",
        audioToSpeak = "称呼",
        pictureOptions = listOf(
            PictureOption("u273_s5_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u273_s5_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u273_s5_p1_p1_1", "sapaan / memanggil", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u273_s5_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u273_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模样",
        targetPinyin = "múyàng",
        targetTranslation = "penampilan / rupa",
        correctAnswer = "penampilan / rupa",
        audioToSpeak = "模样",
        pictureOptions = listOf(
            PictureOption("u273_s5_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u273_s5_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u273_s5_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u273_s5_p1_p2_1", "penampilan / rupa", "", R.drawable.art_body_face, true)
        )
    ),
    Exercise(
        id = "u273_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s5_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u273_s5_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u273_s5_p1_q3_pc1_opt1", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u273_s5_p1_q3_pc1_opt3", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u273_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s5_p1_q3_pc2_opt3", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s5_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u273_s5_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u273_s5_p1_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u273_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s5_p1_q3_1", "称呼", "chēnghu", "sapaan / memanggil"),
            MatchPairItem("u273_s5_p1_q3_2", "模样", "múyàng", "penampilan / rupa"),
            MatchPairItem("u273_s5_p1_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s5_p1_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sapaan / memanggil",
        sentenceWithBlank = "称呼 (________)",
        targetHanzi = "称呼",
        targetPinyin = "chēnghu",
        correctAnswer = "chenghu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "u", "a", "i", "o", "b", "d", "j"),
        audioToSpeak = "称呼"
    ),
    Exercise(
        id = "u273_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penampilan / rupa",
        sentenceWithBlank = "模样 (________)",
        targetHanzi = "模样",
        targetPinyin = "múyàng",
        correctAnswer = "muyang",
        keyboardKeys = listOf("m", "u", "y", "a", "n", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "模样"
    ),
    Exercise(
        id = "u273_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "您好 请问 我 应该 怎么 称呼 您 呢",
        targetPinyin = "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne",
        targetTranslation = "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
        options = listOf(
            "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
        audioToSpeak = "您好请问我应该怎么称呼您呢。"
    ),
    Exercise(
        id = "u273_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "十年 没见 老家 已经 变了 全新的 模样",
        targetPinyin = "Shínián méijiàn lǎojiā yǐjīng biànle quánxīnde múyàng",
        targetTranslation = "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru.",
        options = listOf(
            "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru.",
        audioToSpeak = "十年没见老家已经变了全新的模样。"
    ),
    Exercise(
        id = "u273_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "您好 请问 我 应该 怎么 称呼 您 呢",
        targetPinyin = "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne",
        targetTranslation = "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
        sentenceWithBlank = "Arti dari 「称呼」 adalah ________.",
        options = listOf("lancar jaya tanpa hambatan", "sapaan", "idiom", "serba bisa"),
        correctAnswer = "sapaan",
        audioToSpeak = "您好请问我应该怎么称呼您呢。"
    ),
    Exercise(
        id = "u273_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Halo permisi, bagaimana saya sebaiknya menyapa Anda?",
        targetHanzi = "您好 请问 我 应该 怎么 称呼 您 呢",
        targetPinyin = "Nínhǎo qǐngwèn wǒ yīnggāi zěnme chēnghu nín ne",
        wordChips = listOf("应该:yīnggāi", "您:nín", "称呼:chēnghu", "请问:qǐngwèn", "您好:Nínhǎo", "我:wǒ", "怎么:zěnme", "呢:ne"),
        correctAnswer = "您好,请问,我,应该,怎么,称呼,您,呢",
        illustrationRes = 0,
        audioToSpeak = "您好请问我应该怎么称呼您呢。"
    ),
    Exercise(
        id = "u273_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sepuluh tahun tak berjumpa, kampung halaman sudah berubah wajah baru.",
        targetHanzi = "十年 没见 老家 已经 变了 全新的 模样",
        targetPinyin = "Shínián méijiàn lǎojiā yǐjīng biànle quánxīnde múyàng",
        wordChips = listOf("老家:lǎojiā", "已经:yǐjīng", "变了:biànle", "十年:Shínián", "全新的:quánxīnde", "没见:méijiàn", "模样:múyàng"),
        correctAnswer = "十年,没见,老家,已经,变了,全新的,模样",
        audioToSpeak = "十年没见老家已经变了全新的模样。"
    )
)

val bab273Stage5Part2Exercises = listOf(
    Exercise(
        id = "u273_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模样",
        targetPinyin = "múyàng",
        targetTranslation = "penampilan / rupa",
        correctAnswer = "penampilan / rupa",
        audioToSpeak = "模样",
        pictureOptions = listOf(
            PictureOption("u273_s5_p2_p1_1", "penampilan / rupa", "", R.drawable.art_body_face, true),
            PictureOption("u273_s5_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u273_s5_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u273_s5_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u273_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上旬",
        targetPinyin = "shàngxún",
        targetTranslation = "awal bulan (tgl 1-10)",
        correctAnswer = "awal bulan (tgl 1-10)",
        audioToSpeak = "上旬",
        pictureOptions = listOf(
            PictureOption("u273_s5_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u273_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u273_s5_p2_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u273_s5_p2_p2_1", "awal bulan (tgl 1-10)", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u273_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s5_p2_q3_pc1_opt2", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s5_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u273_s5_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u273_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u273_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s5_p2_q3_pc2_opt4", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s5_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u273_s5_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u273_s5_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u273_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s5_p2_q3_1", "模样", "múyàng", "penampilan / rupa"),
            MatchPairItem("u273_s5_p2_q3_2", "上旬", "shàngxún", "awal bulan (tgl 1-10)"),
            MatchPairItem("u273_s5_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s5_p2_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penampilan / rupa",
        sentenceWithBlank = "模样 (________)",
        targetHanzi = "模样",
        targetPinyin = "múyàng",
        correctAnswer = "muyang",
        keyboardKeys = listOf("m", "u", "y", "a", "n", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "模样"
    ),
    Exercise(
        id = "u273_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awal bulan (tgl 1-10)",
        sentenceWithBlank = "上旬 (________)",
        targetHanzi = "上旬",
        targetPinyin = "shàngxún",
        correctAnswer = "shangxun",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "x", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "上旬"
    ),
    Exercise(
        id = "u273_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 学期 预计 在 九月 上旬 正式 开学",
        targetPinyin = "Xīn xuéqī yùjì zài jiǔyuè shàngxún zhèngshì kāixué",
        targetTranslation = "Semester baru diperkirakan resmi dimulai pada awal bulan September.",
        options = listOf(
            "Semester baru diperkirakan resmi dimulai pada awal bulan September.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semester baru diperkirakan resmi dimulai pada awal bulan September.",
        audioToSpeak = "新学期预计在九月上旬正式开学。"
    ),
    Exercise(
        id = "u273_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小猫 睡着时 乖巧的 模样 真是 太 可爱 了",
        targetPinyin = "Xiǎomāo shuìzháoshí guāiqiǎode múyàng zhēnshì tài kě'ài le",
        targetTranslation = "Rupa anak kucing yang tenang saat tertidur sungguh sangat lucu.",
        options = listOf(
            "Rupa anak kucing yang tenang saat tertidur sungguh sangat lucu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rupa anak kucing yang tenang saat tertidur sungguh sangat lucu.",
        audioToSpeak = "小猫睡着时乖巧的模样真是太可爱了。"
    ),
    Exercise(
        id = "u273_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "新 学期 预计 在 九月 上旬 正式 开学",
        targetPinyin = "Xīn xuéqī yùjì zài jiǔyuè shàngxún zhèngshì kāixué",
        targetTranslation = "Semester baru diperkirakan resmi dimulai pada awal bulan September.",
        sentenceWithBlank = "Arti dari 「模样」 adalah ________.",
        options = listOf("lancar jaya tanpa hambatan", "serba bisa", "idiom", "penampilan"),
        correctAnswer = "penampilan",
        audioToSpeak = "新学期预计在九月上旬正式开学。"
    ),
    Exercise(
        id = "u273_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester baru diperkirakan resmi dimulai pada awal bulan September.",
        targetHanzi = "新 学期 预计 在 九月 上旬 正式 开学",
        targetPinyin = "Xīn xuéqī yùjì zài jiǔyuè shàngxún zhèngshì kāixué",
        wordChips = listOf("新:Xīn", "在:zài", "开学:kāixué", "正式:zhèngshì", "上旬:shàngxún", "学期:xuéqī", "九月:jiǔyuè", "预计:yùjì"),
        correctAnswer = "新,学期,预计,在,九月,上旬,正式,开学",
        illustrationRes = 0,
        audioToSpeak = "新学期预计在九月上旬正式开学。"
    ),
    Exercise(
        id = "u273_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Rupa anak kucing yang tenang saat tertidur sungguh sangat lucu.",
        targetHanzi = "小猫 睡着时 乖巧的 模样 真是 太 可爱 了",
        targetPinyin = "Xiǎomāo shuìzháoshí guāiqiǎode múyàng zhēnshì tài kě'ài le",
        wordChips = listOf("乖巧的:guāiqiǎode", "真是:zhēnshì", "了:le", "模样:múyàng", "太:tài", "小猫:Xiǎomāo", "可爱:kě'ài", "睡着时:shuìzháoshí"),
        correctAnswer = "小猫,睡着时,乖巧的,模样,真是,太,可爱,了",
        audioToSpeak = "小猫睡着时乖巧的模样真是太可爱了。"
    )
)
