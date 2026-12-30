package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 4: Tiket & Tiket Masuk
 * Kosakata: 票 (piào), 门票 (ménpiào)
 */

val bab23Stage4Part1Exercises = listOf(
    Exercise(
        id = "u23_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请提前准备好票",
        targetPinyin = "Qǐng tíqián zhǔnbèi hǎo piào",
        targetTranslation = "Harap siapkan tiket terlebih dahulu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好:hǎo", "提前:tíqián", "票:piào", "请:Qǐng", "准备:zhǔnbèi"),
        correctAnswer = "请,提前,准备,好,票",
        audioToSpeak = "请提前准备好票。"
    ),
    Exercise(
        id = "u23_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "博物馆门票免费预约",
        targetPinyin = "Bówùguǎn ménpiào miǎnfèi yùyuē",
        targetTranslation = "Tiket masuk museum gratis dengan reservasi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("门票:ménpiào", "免费:miǎnfèi", "博物馆:Bówùguǎn", "预约:yùyuē"),
        correctAnswer = "博物馆,门票,免费,预约",
        audioToSpeak = "博物馆门票免费预约。"
    ),
    Exercise(
        id = "u23_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请提前准备好票",
        targetPinyin = "Qǐng tíqián zhǔnbèi hǎo piào",
        targetTranslation = "Harap siapkan tiket terlebih dahulu.",
        sentenceWithBlank = "____ 提前 准备 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "票:piào", "好:hǎo", "提前:tíqián"),
        correctAnswer = "请,票",
        audioToSpeak = "请提前准备好票。"
    ),
    Exercise(
        id = "u23_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "博物馆门票免费预约",
        targetPinyin = "Bówùguǎn ménpiào miǎnfèi yùyuē",
        targetTranslation = "Tiket masuk museum gratis dengan reservasi.",
        sentenceWithBlank = "____ 门票 免费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("博物馆:Bówùguǎn", "预约:yùyuē", "门票:ménpiào", "免费:miǎnfèi"),
        correctAnswer = "博物馆,预约",
        audioToSpeak = "博物馆门票免费预约。"
    ),
    Exercise(
        id = "u23_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "票",
        targetPinyin = "piào",
        targetTranslation = "tiket",
        correctAnswer = "tiket",
        audioToSpeak = "票",
        pictureOptions = listOf(
            PictureOption("u23_s4_p1_p1_1", "tiket", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u23_s4_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u23_s4_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u23_s4_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u23_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门票",
        targetPinyin = "ménpiào",
        targetTranslation = "tiket masuk",
        correctAnswer = "tiket masuk",
        audioToSpeak = "门票",
        pictureOptions = listOf(
            PictureOption("u23_s4_p1_p2_1", "tiket masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u23_s4_p1_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u23_s4_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u23_s4_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u23_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s4_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u23_s4_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u23_s4_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u23_s4_p1_q3_pc1_opt2", "berwisata", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u23_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s4_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u23_s4_p1_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u23_s4_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u23_s4_p1_q3_pc2_opt3", "luar negeri", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u23_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s4_p1_q3_1", "票", "piào", "tiket"),
            MatchPairItem("u23_s4_p1_q3_2", "门票", "ménpiào", "tiket masuk"),
            MatchPairItem("u23_s4_p1_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s4_p1_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket",
        sentenceWithBlank = "票 (________)",
        targetHanzi = "票",
        targetPinyin = "piào",
        correctAnswer = "piao",
        keyboardKeys = listOf("p", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "票"
    ),
    Exercise(
        id = "u23_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket masuk",
        sentenceWithBlank = "门票 (________)",
        targetHanzi = "门票",
        targetPinyin = "ménpiào",
        correctAnswer = "menpiao",
        keyboardKeys = listOf("m", "e", "n", "p", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "门票"
    ),
    Exercise(
        id = "u23_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 提前 准备 好 票",
        targetPinyin = "Qǐng tíqián zhǔnbèi hǎo piào",
        targetTranslation = "Harap siapkan tiket terlebih dahulu.",
        options = listOf(
            "Harap siapkan tiket terlebih dahulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap siapkan tiket terlebih dahulu.",
        audioToSpeak = "请提前准备好票。"
    ),
    Exercise(
        id = "u23_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 门票 免费 预约",
        targetPinyin = "Bówùguǎn ménpiào miǎnfèi yùyuē",
        targetTranslation = "Tiket masuk museum gratis dengan reservasi.",
        options = listOf(
            "Tiket masuk museum gratis dengan reservasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tiket masuk museum gratis dengan reservasi.",
        audioToSpeak = "博物馆门票免费预约。"
    ),
    Exercise(
        id = "u23_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 提前 准备 好 票",
        targetPinyin = "Qǐng tíqián zhǔnbèi hǎo piào",
        targetTranslation = "Harap siapkan tiket terlebih dahulu.",
        sentenceWithBlank = "Harap siapkan ________ terlebih dahulu.",
        options = listOf("berwisata", "tiket", "luar negeri", "pergi ke luar negeri"),
        correctAnswer = "tiket",
        audioToSpeak = "请提前准备好票。"
    ),
    Exercise(
        id = "u23_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap siapkan tiket terlebih dahulu.",
        targetHanzi = "请 提前 准备 好 票",
        targetPinyin = "Qǐng tíqián zhǔnbèi hǎo piào",
        wordChips = listOf("好:hǎo", "提前:tíqián", "票:piào", "请:Qǐng", "准备:zhǔnbèi"),
        correctAnswer = "请,提前,准备,好,票",
        illustrationRes = 0,
        audioToSpeak = "请提前准备好票。"
    ),
    Exercise(
        id = "u23_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tiket masuk museum gratis dengan reservasi.",
        targetHanzi = "博物馆 门票 免费 预约",
        targetPinyin = "Bówùguǎn ménpiào miǎnfèi yùyuē",
        wordChips = listOf("门票:ménpiào", "免费:miǎnfèi", "博物馆:Bówùguǎn", "预约:yùyuē"),
        correctAnswer = "博物馆,门票,免费,预约",
        audioToSpeak = "博物馆门票免费预约。"
    )
)

val bab23Stage4Part2Exercises = listOf(
    Exercise(
        id = "u23_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "票",
        targetPinyin = "piào",
        targetTranslation = "tiket",
        correctAnswer = "tiket",
        audioToSpeak = "票",
        pictureOptions = listOf(
            PictureOption("u23_s4_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u23_s4_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u23_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u23_s4_p2_p1_1", "tiket", "", R.drawable.art_tour_flight_ticket, true)
        )
    ),
    Exercise(
        id = "u23_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门票",
        targetPinyin = "ménpiào",
        targetTranslation = "tiket masuk",
        correctAnswer = "tiket masuk",
        audioToSpeak = "门票",
        pictureOptions = listOf(
            PictureOption("u23_s4_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u23_s4_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u23_s4_p2_p2_1", "tiket masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u23_s4_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u23_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s4_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u23_s4_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u23_s4_p2_q3_pc1_opt3", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s4_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u23_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s4_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u23_s4_p2_q3_pc2_opt2", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s4_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u23_s4_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u23_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s4_p2_q3_1", "票", "piào", "tiket"),
            MatchPairItem("u23_s4_p2_q3_2", "门票", "ménpiào", "tiket masuk"),
            MatchPairItem("u23_s4_p2_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s4_p2_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket",
        sentenceWithBlank = "票 (________)",
        targetHanzi = "票",
        targetPinyin = "piào",
        correctAnswer = "piao",
        keyboardKeys = listOf("p", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "票"
    ),
    Exercise(
        id = "u23_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiket masuk",
        sentenceWithBlank = "门票 (________)",
        targetHanzi = "门票",
        targetPinyin = "ménpiào",
        correctAnswer = "menpiao",
        keyboardKeys = listOf("m", "e", "n", "p", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "门票"
    ),
    Exercise(
        id = "u23_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末电影 票很 紧张 最好 网上 先买",
        targetPinyin = "Zhōumòdiànyǐng piàohěn jǐnzhāng zuìhǎo wǎngshàng xiānmǎi",
        targetTranslation = "Tiket bioskop akhir pekan cepat habis, sebaiknya beli online dulu.",
        options = listOf(
            "Tiket bioskop akhir pekan cepat habis, sebaiknya beli online dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tiket bioskop akhir pekan cepat habis, sebaiknya beli online dulu.",
        audioToSpeak = "周末电影票很紧张最好网上先买。"
    ),
    Exercise(
        id = "u23_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 这座 公园的 学生 门票 多少钱",
        targetPinyin = "Qǐngwèn zhèzuò gōngyuánde xuéshēng ménpiào duōshaoqián",
        targetTranslation = "Permisi, tiket masuk pelajar taman ini berapa harganya?",
        options = listOf(
            "Permisi, tiket masuk pelajar taman ini berapa harganya?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, tiket masuk pelajar taman ini berapa harganya?",
        audioToSpeak = "请问这座公园的学生门票多少钱。"
    ),
    Exercise(
        id = "u23_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末电影 票很 紧张 最好 网上 先买",
        targetPinyin = "Zhōumòdiànyǐng piàohěn jǐnzhāng zuìhǎo wǎngshàng xiānmǎi",
        targetTranslation = "Tiket bioskop akhir pekan cepat habis, sebaiknya beli online dulu.",
        sentenceWithBlank = "________ bioskop akhir pekan cepat habis, sebaiknya beli online dulu.",
        options = listOf("tiket", "pergi ke luar negeri", "luar negeri", "berwisata"),
        correctAnswer = "tiket",
        audioToSpeak = "周末电影票很紧张最好网上先买。"
    ),
    Exercise(
        id = "u23_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiket bioskop akhir pekan cepat habis, sebaiknya beli online dulu.",
        targetHanzi = "周末电影 票很 紧张 最好 网上 先买",
        targetPinyin = "Zhōumòdiànyǐng piàohěn jǐnzhāng zuìhǎo wǎngshàng xiānmǎi",
        wordChips = listOf("紧张:jǐnzhāng", "票很:piàohěn", "周末电影:Zhōumòdiànyǐng", "网上:wǎngshàng", "先买:xiānmǎi", "最好:zuìhǎo"),
        correctAnswer = "周末电影,票很,紧张,最好,网上,先买",
        illustrationRes = 0,
        audioToSpeak = "周末电影票很紧张最好网上先买。"
    ),
    Exercise(
        id = "u23_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permisi, tiket masuk pelajar taman ini berapa harganya?",
        targetHanzi = "请问 这座 公园的 学生 门票 多少钱",
        targetPinyin = "Qǐngwèn zhèzuò gōngyuánde xuéshēng ménpiào duōshaoqián",
        wordChips = listOf("多少钱:duōshaoqián", "请问:Qǐngwèn", "公园的:gōngyuánde", "学生:xuéshēng", "门票:ménpiào", "这座:zhèzuò"),
        correctAnswer = "请问,这座,公园的,学生,门票,多少钱",
        audioToSpeak = "请问这座公园的学生门票多少钱。"
    )
)
