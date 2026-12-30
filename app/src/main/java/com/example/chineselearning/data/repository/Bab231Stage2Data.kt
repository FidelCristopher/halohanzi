package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 2: Praktis, Lancar & Cepat
 * Kosakata: 便捷 (biànjié), 畅通 (chàngtōng), 快捷 (kuàijié)
 */

val bab231Stage2Part1Exercises = listOf(
    Exercise(
        id = "u231_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐高铁去机场非常便捷",
        targetPinyin = "Zuò gāotiě qù jīchǎng fēicháng biànjié",
        targetTranslation = "Naik kereta cepat ke bandara sangat praktis dan cepat.",
        dialogueSpeakerText = "今天早上高速公路一路畅通",
        dialogueSpeakerPinyin = "Jīntiān zǎoshang gāosù gōnglù yílù chàngtōng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("高铁:gāotiě", "便捷:biànjié", "去:qù", "机场:jīchǎng", "非常:fēicháng", "坐:Zuò"),
        correctAnswer = "坐,高铁,去,机场,非常,便捷",
        audioToSpeak = "坐高铁去机场非常便捷。"
    ),
    Exercise(
        id = "u231_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天早上高速公路一路畅通",
        targetPinyin = "Jīntiān zǎoshang gāosù gōnglù yílù chàngtōng",
        targetTranslation = "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan.",
        dialogueSpeakerText = "坐高铁去机场非常便捷",
        dialogueSpeakerPinyin = "Zuò gāotiě qù jīchǎng fēicháng biànjié",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:Jīntiān", "畅通:chàngtōng", "高速:gāosù", "早上:zǎoshang", "一路:yílù", "公路:gōnglù"),
        correctAnswer = "今天,早上,高速,公路,一路,畅通",
        audioToSpeak = "今天早上高速公路一路畅通。"
    ),
    Exercise(
        id = "u231_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐高铁去机场非常便捷",
        targetPinyin = "Zuò gāotiě qù jīchǎng fēicháng biànjié",
        targetTranslation = "Naik kereta cepat ke bandara sangat praktis dan cepat.",
        sentenceWithBlank = "____ 高铁 去 机场 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐:Zuò", "便捷:biànjié", "高铁:gāotiě", "去:qù"),
        correctAnswer = "坐,便捷",
        audioToSpeak = "坐高铁去机场非常便捷。"
    ),
    Exercise(
        id = "u231_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天早上高速公路一路畅通",
        targetPinyin = "Jīntiān zǎoshang gāosù gōnglù yílù chàngtōng",
        targetTranslation = "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan.",
        sentenceWithBlank = "____ 早上 高速 公路 一路 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "畅通:chàngtōng", "高速:gāosù", "早上:zǎoshang"),
        correctAnswer = "今天,畅通",
        audioToSpeak = "今天早上高速公路一路畅通。"
    ),
    Exercise(
        id = "u231_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "便捷",
        targetPinyin = "biànjié",
        targetTranslation = "praktis dan cepat",
        correctAnswer = "praktis dan cepat",
        audioToSpeak = "便捷",
        pictureOptions = listOf(
            PictureOption("u231_s2_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u231_s2_p1_p1_1", "praktis dan cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u231_s2_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u231_s2_p1_p1_2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u231_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅通",
        targetPinyin = "chàngtōng",
        targetTranslation = "lancar tanpa hambatan",
        correctAnswer = "lancar tanpa hambatan",
        audioToSpeak = "畅通",
        pictureOptions = listOf(
            PictureOption("u231_s2_p1_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u231_s2_p1_p2_1", "lancar tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u231_s2_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u231_s2_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u231_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u231_s2_p1_q3_pc1_opt1", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s2_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u231_s2_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u231_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s2_p1_q3_pc2_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u231_s2_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u231_s2_p1_q3_pc2_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u231_s2_p1_q3_pc2_opt4", "penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u231_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s2_p1_q3_1", "便捷", "biànjié", "praktis dan cepat"),
            MatchPairItem("u231_s2_p1_q3_2", "畅通", "chàngtōng", "lancar tanpa hambatan"),
            MatchPairItem("u231_s2_p1_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s2_p1_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "praktis dan cepat",
        sentenceWithBlank = "便捷 (________)",
        targetHanzi = "便捷",
        targetPinyin = "biànjié",
        correctAnswer = "bianjie",
        keyboardKeys = listOf("b", "i", "a", "n", "j", "e", "o", "u", "d", "g", "h", "l"),
        audioToSpeak = "便捷"
    ),
    Exercise(
        id = "u231_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lancar tanpa hambatan",
        sentenceWithBlank = "畅通 (________)",
        targetHanzi = "畅通",
        targetPinyin = "chàngtōng",
        correctAnswer = "changtong",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "t", "o", "e", "i", "u", "b", "d"),
        audioToSpeak = "畅通"
    ),
    Exercise(
        id = "u231_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐 高铁 去 机场 非常 便捷",
        targetPinyin = "Zuò gāotiě qù jīchǎng fēicháng biànjié",
        targetTranslation = "Naik kereta cepat ke bandara sangat praktis dan cepat.",
        options = listOf(
            "Naik kereta cepat ke bandara sangat praktis dan cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik kereta cepat ke bandara sangat praktis dan cepat.",
        audioToSpeak = "坐高铁去机场非常便捷。"
    ),
    Exercise(
        id = "u231_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 早上 高速 公路 一路 畅通",
        targetPinyin = "Jīntiān zǎoshang gāosù gōnglù yílù chàngtōng",
        targetTranslation = "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan.",
        options = listOf(
            "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan.",
        audioToSpeak = "今天早上高速公路一路畅通。"
    ),
    Exercise(
        id = "u231_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坐 高铁 去 机场 非常 便捷",
        targetPinyin = "Zuò gāotiě qù jīchǎng fēicháng biànjié",
        targetTranslation = "Naik kereta cepat ke bandara sangat praktis dan cepat.",
        sentenceWithBlank = "Naik kereta cepat ke bandara sangat ________.",
        options = listOf("truk barang", "pelabuhan", "penerbangan", "praktis dan cepat"),
        correctAnswer = "praktis dan cepat",
        audioToSpeak = "坐高铁去机场非常便捷。"
    ),
    Exercise(
        id = "u231_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Naik kereta cepat ke bandara sangat praktis dan cepat.",
        targetHanzi = "坐 高铁 去 机场 非常 便捷",
        targetPinyin = "Zuò gāotiě qù jīchǎng fēicháng biànjié",
        wordChips = listOf("高铁:gāotiě", "便捷:biànjié", "去:qù", "机场:jīchǎng", "非常:fēicháng", "坐:Zuò"),
        correctAnswer = "坐,高铁,去,机场,非常,便捷",
        illustrationRes = 0,
        audioToSpeak = "坐高铁去机场非常便捷。"
    ),
    Exercise(
        id = "u231_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi ini jalan tol lancar tanpa hambatan sepanjang jalan.",
        targetHanzi = "今天 早上 高速 公路 一路 畅通",
        targetPinyin = "Jīntiān zǎoshang gāosù gōnglù yílù chàngtōng",
        wordChips = listOf("今天:Jīntiān", "畅通:chàngtōng", "高速:gāosù", "早上:zǎoshang", "一路:yílù", "公路:gōnglù"),
        correctAnswer = "今天,早上,高速,公路,一路,畅通",
        audioToSpeak = "今天早上高速公路一路畅通。"
    )
)

val bab231Stage2Part2Exercises = listOf(
    Exercise(
        id = "u231_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅通",
        targetPinyin = "chàngtōng",
        targetTranslation = "lancar tanpa hambatan",
        correctAnswer = "lancar tanpa hambatan",
        audioToSpeak = "畅通",
        pictureOptions = listOf(
            PictureOption("u231_s2_p2_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u231_s2_p2_p1_1", "lancar tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u231_s2_p2_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u231_s2_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u231_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "快捷",
        targetPinyin = "kuàijié",
        targetTranslation = "cepat dan efisien",
        correctAnswer = "cepat dan efisien",
        audioToSpeak = "快捷",
        pictureOptions = listOf(
            PictureOption("u231_s2_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u231_s2_p2_p2_1", "cepat dan efisien", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u231_s2_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u231_s2_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u231_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s2_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u231_s2_p2_q3_pc1_opt2", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s2_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u231_s2_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u231_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s2_p2_q3_pc2_opt1", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s2_p2_q3_pc2_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u231_s2_p2_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s2_p2_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u231_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s2_p2_q3_1", "畅通", "chàngtōng", "lancar tanpa hambatan"),
            MatchPairItem("u231_s2_p2_q3_2", "快捷", "kuàijié", "cepat dan efisien"),
            MatchPairItem("u231_s2_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s2_p2_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lancar tanpa hambatan",
        sentenceWithBlank = "畅通 (________)",
        targetHanzi = "畅通",
        targetPinyin = "chàngtōng",
        correctAnswer = "changtong",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "t", "o", "e", "i", "u", "b", "d"),
        audioToSpeak = "畅通"
    ),
    Exercise(
        id = "u231_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cepat dan efisien",
        sentenceWithBlank = "快捷 (________)",
        targetHanzi = "快捷",
        targetPinyin = "kuàijié",
        correctAnswer = "kuaijie",
        keyboardKeys = listOf("k", "u", "a", "i", "j", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "快捷"
    ),
    Exercise(
        id = "u231_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网上 订 机票 既 省时 又 快捷",
        targetPinyin = "Wǎngshàng dìng jīpiào jì shěngshí yòu kuàijié",
        targetTranslation = "Memesan tiket pesawat secara daring hemat waktu dan cepat.",
        options = listOf(
            "Memesan tiket pesawat secara daring hemat waktu dan cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memesan tiket pesawat secara daring hemat waktu dan cepat.",
        audioToSpeak = "网上订机票既省时又快捷。"
    ),
    Exercise(
        id = "u231_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 地铁 开通 后 出行 更 便捷",
        targetPinyin = "Xīn dìtiě kāitōng hòu chūxíng gèng biànjié",
        targetTranslation = "Setelah kereta bawah tanah baru dibuka, bepergian jadi lebih praktis.",
        options = listOf(
            "Setelah kereta bawah tanah baru dibuka, bepergian jadi lebih praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah kereta bawah tanah baru dibuka, bepergian jadi lebih praktis.",
        audioToSpeak = "新地铁开通后出行更便捷。"
    ),
    Exercise(
        id = "u231_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "网上 订 机票 既 省时 又 快捷",
        targetPinyin = "Wǎngshàng dìng jīpiào jì shěngshí yòu kuàijié",
        targetTranslation = "Memesan tiket pesawat secara daring hemat waktu dan cepat.",
        sentenceWithBlank = "Arti dari 「畅通」 adalah ________.",
        options = listOf("truk barang", "lancar tanpa hambatan", "pelabuhan", "penerbangan"),
        correctAnswer = "lancar tanpa hambatan",
        audioToSpeak = "网上订机票既省时又快捷。"
    ),
    Exercise(
        id = "u231_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memesan tiket pesawat secara daring hemat waktu dan cepat.",
        targetHanzi = "网上 订 机票 既 省时 又 快捷",
        targetPinyin = "Wǎngshàng dìng jīpiào jì shěngshí yòu kuàijié",
        wordChips = listOf("省时:shěngshí", "订:dìng", "机票:jīpiào", "快捷:kuàijié", "网上:Wǎngshàng", "既:jì", "又:yòu"),
        correctAnswer = "网上,订,机票,既,省时,又,快捷",
        illustrationRes = 0,
        audioToSpeak = "网上订机票既省时又快捷。"
    ),
    Exercise(
        id = "u231_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah kereta bawah tanah baru dibuka, bepergian jadi lebih praktis.",
        targetHanzi = "新 地铁 开通 后 出行 更 便捷",
        targetPinyin = "Xīn dìtiě kāitōng hòu chūxíng gèng biànjié",
        wordChips = listOf("便捷:biànjié", "新:Xīn", "后:hòu", "更:gèng", "出行:chūxíng", "开通:kāitōng", "地铁:dìtiě"),
        correctAnswer = "新,地铁,开通,后,出行,更,便捷",
        audioToSpeak = "新地铁开通后出行更便捷。"
    )
)
