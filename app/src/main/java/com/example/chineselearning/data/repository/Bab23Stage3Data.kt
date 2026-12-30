package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 3: Tiket Pesawat & Terbang
 * Kosakata: 机票 (jīpiào), 飞 (fēi)
 */

val bab23Stage3Part1Exercises = listOf(
    Exercise(
        id = "u23_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买好往返机票了",
        targetPinyin = "Wǒ mǎihǎo wǎngfǎn jīpiào le",
        targetTranslation = "Saya sudah membeli tiket pesawat pulang-pergi.",
        dialogueSpeakerText = "飞机准时起飞了",
        dialogueSpeakerPinyin = "Fēijī zhǔnshí qǐ fēi le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "了:le", "买好:mǎihǎo", "往返:wǎngfǎn", "机票:jīpiào"),
        correctAnswer = "我,买好,往返,机票,了",
        audioToSpeak = "我买好往返机票了。"
    ),
    Exercise(
        id = "u23_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "飞机准时起飞了",
        targetPinyin = "Fēijī zhǔnshí qǐ fēi le",
        targetTranslation = "Pesawat lepas landas tepat waktu.",
        dialogueSpeakerText = "我买好往返机票了",
        dialogueSpeakerPinyin = "Wǒ mǎihǎo wǎngfǎn jīpiào le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("准时:zhǔnshí", "飞:fēi", "起:qǐ", "飞机:Fēijī", "了:le"),
        correctAnswer = "飞机,准时,起,飞,了",
        audioToSpeak = "飞机准时起飞了。"
    ),
    Exercise(
        id = "u23_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买好往返机票了",
        targetPinyin = "Wǒ mǎihǎo wǎngfǎn jīpiào le",
        targetTranslation = "Saya sudah membeli tiket pesawat pulang-pergi.",
        sentenceWithBlank = "____ 买好 往返 机票 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了:le", "买好:mǎihǎo", "往返:wǎngfǎn"),
        correctAnswer = "我,了",
        audioToSpeak = "我买好往返机票了。"
    ),
    Exercise(
        id = "u23_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "飞机准时起飞了",
        targetPinyin = "Fēijī zhǔnshí qǐ fēi le",
        targetTranslation = "Pesawat lepas landas tepat waktu.",
        sentenceWithBlank = "____ 准时 起 飞 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("飞机:Fēijī", "了:le", "准时:zhǔnshí", "飞:fēi"),
        correctAnswer = "飞机,了",
        audioToSpeak = "飞机准时起飞了。"
    ),
    Exercise(
        id = "u23_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机票",
        targetPinyin = "jīpiào",
        targetTranslation = "tiket pesawat",
        correctAnswer = "tiket pesawat",
        audioToSpeak = "机票",
        pictureOptions = listOf(
            PictureOption("u23_s3_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u23_s3_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u23_s3_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u23_s3_p1_p1_1", "tiket pesawat", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u23_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞",
        targetPinyin = "fēi",
        targetTranslation = "terbang",
        correctAnswer = "terbang",
        audioToSpeak = "飞",
        pictureOptions = listOf(
            PictureOption("u23_s3_p1_p2_1", "terbang", "", R.drawable.art_nature_bird, true),
            PictureOption("u23_s3_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u23_s3_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u23_s3_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u23_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s3_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u23_s3_p1_q3_pc1_opt1", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s3_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u23_s3_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u23_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s3_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u23_s3_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u23_s3_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u23_s3_p1_q3_pc2_opt3", "luar negeri", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u23_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s3_p1_q3_1", "机票", "jīpiào", "tiket pesawat"),
            MatchPairItem("u23_s3_p1_q3_2", "飞", "fēi", "terbang"),
            MatchPairItem("u23_s3_p1_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s3_p1_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket pesawat",
        sentenceWithBlank = "机票 (________)",
        targetHanzi = "机票",
        targetPinyin = "jīpiào",
        correctAnswer = "jipiao",
        keyboardKeys = listOf("j", "i", "p", "a", "o", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "机票"
    ),
    Exercise(
        id = "u23_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbang",
        sentenceWithBlank = "飞 (________)",
        targetHanzi = "飞",
        targetPinyin = "fēi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "飞"
    ),
    Exercise(
        id = "u23_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买好 往返 机票 了",
        targetPinyin = "Wǒ mǎihǎo wǎngfǎn jīpiào le",
        targetTranslation = "Saya sudah membeli tiket pesawat pulang-pergi.",
        options = listOf(
            "Saya sudah membeli tiket pesawat pulang-pergi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah membeli tiket pesawat pulang-pergi.",
        audioToSpeak = "我买好往返机票了。"
    ),
    Exercise(
        id = "u23_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 准时 起 飞 了",
        targetPinyin = "Fēijī zhǔnshí qǐ fēi le",
        targetTranslation = "Pesawat lepas landas tepat waktu.",
        options = listOf(
            "Pesawat lepas landas tepat waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesawat lepas landas tepat waktu.",
        audioToSpeak = "飞机准时起飞了。"
    ),
    Exercise(
        id = "u23_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 买好 往返 机票 了",
        targetPinyin = "Wǒ mǎihǎo wǎngfǎn jīpiào le",
        targetTranslation = "Saya sudah membeli tiket pesawat pulang-pergi.",
        sentenceWithBlank = "Saya sudah membeli ________ pulang-pergi.",
        options = listOf("berwisata", "luar negeri", "tiket pesawat", "pergi ke luar negeri"),
        correctAnswer = "tiket pesawat",
        audioToSpeak = "我买好往返机票了。"
    ),
    Exercise(
        id = "u23_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah membeli tiket pesawat pulang-pergi.",
        targetHanzi = "我 买好 往返 机票 了",
        targetPinyin = "Wǒ mǎihǎo wǎngfǎn jīpiào le",
        wordChips = listOf("我:Wǒ", "了:le", "买好:mǎihǎo", "往返:wǎngfǎn", "机票:jīpiào"),
        correctAnswer = "我,买好,往返,机票,了",
        illustrationRes = 0,
        audioToSpeak = "我买好往返机票了。"
    ),
    Exercise(
        id = "u23_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pesawat lepas landas tepat waktu.",
        targetHanzi = "飞机 准时 起 飞 了",
        targetPinyin = "Fēijī zhǔnshí qǐ fēi le",
        wordChips = listOf("准时:zhǔnshí", "飞:fēi", "起:qǐ", "飞机:Fēijī", "了:le"),
        correctAnswer = "飞机,准时,起,飞,了",
        audioToSpeak = "飞机准时起飞了。"
    )
)

val bab23Stage3Part2Exercises = listOf(
    Exercise(
        id = "u23_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机票",
        targetPinyin = "jīpiào",
        targetTranslation = "tiket pesawat",
        correctAnswer = "tiket pesawat",
        audioToSpeak = "机票",
        pictureOptions = listOf(
            PictureOption("u23_s3_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u23_s3_p2_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u23_s3_p2_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u23_s3_p2_p1_1", "tiket pesawat", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u23_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞",
        targetPinyin = "fēi",
        targetTranslation = "terbang",
        correctAnswer = "terbang",
        audioToSpeak = "飞",
        pictureOptions = listOf(
            PictureOption("u23_s3_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u23_s3_p2_p2_1", "terbang", "", R.drawable.art_nature_bird, true),
            PictureOption("u23_s3_p2_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u23_s3_p2_p2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u23_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s3_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u23_s3_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u23_s3_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u23_s3_p2_q3_pc1_opt1", "berwisata", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u23_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s3_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u23_s3_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u23_s3_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u23_s3_p2_q3_pc2_opt1", "luar negeri", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u23_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s3_p2_q3_1", "机票", "jīpiào", "tiket pesawat"),
            MatchPairItem("u23_s3_p2_q3_2", "飞", "fēi", "terbang"),
            MatchPairItem("u23_s3_p2_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s3_p2_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket pesawat",
        sentenceWithBlank = "机票 (________)",
        targetHanzi = "机票",
        targetPinyin = "jīpiào",
        correctAnswer = "jipiao",
        keyboardKeys = listOf("j", "i", "p", "a", "o", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "机票"
    ),
    Exercise(
        id = "u23_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbang",
        sentenceWithBlank = "飞 (________)",
        targetHanzi = "飞",
        targetPinyin = "fēi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "飞"
    ),
    Exercise(
        id = "u23_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "提前 一个 月订 机票会 便宜 不少",
        targetPinyin = "Tíqián yígè yuèdìng jīpiàohuì piányi bùshǎo",
        targetTranslation = "Pesan tiket pesawat sebulan sebelumnya jauh lebih murah.",
        options = listOf(
            "Pesan tiket pesawat sebulan sebelumnya jauh lebih murah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pesan tiket pesawat sebulan sebelumnya jauh lebih murah.",
        audioToSpeak = "提前一个月订机票会便宜不少。"
    ),
    Exercise(
        id = "u23_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 雅加达 飞北京 大约 需要七 小时",
        targetPinyin = "Cóng Yǎjiādá fēiBěijīng dàyuē xūyàoqī xiǎoshí",
        targetTranslation = "Terbang dari Jakarta ke Beijing butuh sekitar tujuh jam.",
        options = listOf(
            "Terbang dari Jakarta ke Beijing butuh sekitar tujuh jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terbang dari Jakarta ke Beijing butuh sekitar tujuh jam.",
        audioToSpeak = "从雅加达飞北京大约需要七小时。"
    ),
    Exercise(
        id = "u23_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "提前 一个 月订 机票会 便宜 不少",
        targetPinyin = "Tíqián yígè yuèdìng jīpiàohuì piányi bùshǎo",
        targetTranslation = "Pesan tiket pesawat sebulan sebelumnya jauh lebih murah.",
        sentenceWithBlank = "Pesan ________ sebulan sebelumnya jauh lebih murah.",
        options = listOf("tiket pesawat", "pergi ke luar negeri", "luar negeri", "berwisata"),
        correctAnswer = "tiket pesawat",
        audioToSpeak = "提前一个月订机票会便宜不少。"
    ),
    Exercise(
        id = "u23_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pesan tiket pesawat sebulan sebelumnya jauh lebih murah.",
        targetHanzi = "提前 一个 月订 机票会 便宜 不少",
        targetPinyin = "Tíqián yígè yuèdìng jīpiàohuì piányi bùshǎo",
        wordChips = listOf("一个:yígè", "月订:yuèdìng", "提前:Tíqián", "不少:bùshǎo", "便宜:piányi", "机票会:jīpiàohuì"),
        correctAnswer = "提前,一个,月订,机票会,便宜,不少",
        illustrationRes = 0,
        audioToSpeak = "提前一个月订机票会便宜不少。"
    ),
    Exercise(
        id = "u23_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terbang dari Jakarta ke Beijing butuh sekitar tujuh jam.",
        targetHanzi = "从 雅加达 飞北京 大约 需要七 小时",
        targetPinyin = "Cóng Yǎjiādá fēiBěijīng dàyuē xūyàoqī xiǎoshí",
        wordChips = listOf("从:Cóng", "需要七:xūyàoqī", "小时:xiǎoshí", "雅加达:Yǎjiādá", "大约:dàyuē", "飞北京:fēiBěijīng"),
        correctAnswer = "从,雅加达,飞北京,大约,需要七,小时",
        audioToSpeak = "从雅加达飞北京大约需要七小时。"
    )
)
