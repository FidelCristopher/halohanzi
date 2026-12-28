package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 4: Tiket & Tiket Masuk
 * Kosakata: 票 (piào), 门票 (ménpiào)
 */

val bab23Stage4Part1Exercises = listOf(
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
            PictureOption("u23_s4_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u23_s4_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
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
            PictureOption("u23_s4_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u23_s4_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u23_s4_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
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
        sentenceWithBlank = "Harap siapkan tiket terlebih dahulu. (arti 票 = ________)",
        options = listOf("tiket", "berwisata", "luar negeri", "pergi ke luar negeri"),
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
        wordChips = listOf("请:Qǐng", "提前:tíqián", "准备:zhǔnbèi", "好:hǎo", "票:piào"),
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
        wordChips = listOf("博物馆:Bówùguǎn", "门票:ménpiào", "免费:miǎnfèi", "预约:yùyuē"),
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
            PictureOption("u23_s4_p2_p1_1", "tiket", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u23_s4_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u23_s4_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u23_s4_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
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
            PictureOption("u23_s4_p2_p2_1", "tiket masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u23_s4_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u23_s4_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u23_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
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
        sentenceWithBlank = "Tiket bioskop akhir pekan cepat habis, sebaiknya beli online dulu. (arti 票 = ________)",
        options = listOf("tiket", "berwisata", "luar negeri", "pergi ke luar negeri"),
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
        wordChips = listOf("周末电影:Zhōumòdiànyǐng", "票很:piàohěn", "紧张:jǐnzhāng", "最好:zuìhǎo", "网上:wǎngshàng", "先买:xiānmǎi"),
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
        wordChips = listOf("请问:Qǐngwèn", "这座:zhèzuò", "公园的:gōngyuánde", "学生:xuéshēng", "门票:ménpiào", "多少钱:duōshaoqián"),
        correctAnswer = "请问,这座,公园的,学生,门票,多少钱",
        audioToSpeak = "请问这座公园的学生门票多少钱。"
    )
)
