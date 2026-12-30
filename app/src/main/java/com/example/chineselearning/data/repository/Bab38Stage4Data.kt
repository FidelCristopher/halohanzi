package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 4: Meninggalkan, Berangkat & Terlambat
 * Kosakata: 离开 (líkāi), 出发 (chūfā), 迟到 (chídào)
 */

val bab38Stage4Part1Exercises = listOf(
    Exercise(
        id = "u38_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们明早八点出发",
        targetPinyin = "Wǒmen míngzǎo bādiǎn chūfā",
        targetTranslation = "Kita berangkat besok pagi jam delapan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "明早:míngzǎo", "八点:bādiǎn", "出发:chūfā"),
        correctAnswer = "我们,明早,八点,出发",
        audioToSpeak = "我们明早八点出发。"
    ),
    Exercise(
        id = "u38_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开会千万别迟到",
        targetPinyin = "Kāihuì qiānwàn bié chídào",
        targetTranslation = "Saat rapat jangan sampai terlambat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("迟到:chídào", "千万:qiānwàn", "别:bié", "开会:Kāihuì"),
        correctAnswer = "开会,千万,别,迟到",
        audioToSpeak = "开会千万别迟到。"
    ),
    Exercise(
        id = "u38_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们明早八点出发",
        targetPinyin = "Wǒmen míngzǎo bādiǎn chūfā",
        targetTranslation = "Kita berangkat besok pagi jam delapan.",
        sentenceWithBlank = "____ 明早 八点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "出发:chūfā", "明早:míngzǎo", "八点:bādiǎn"),
        correctAnswer = "我们,出发",
        audioToSpeak = "我们明早八点出发。"
    ),
    Exercise(
        id = "u38_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开会千万别迟到",
        targetPinyin = "Kāihuì qiānwàn bié chídào",
        targetTranslation = "Saat rapat jangan sampai terlambat.",
        sentenceWithBlank = "____ 千万 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开会:Kāihuì", "迟到:chídào", "千万:qiānwàn", "别:bié"),
        correctAnswer = "开会,迟到",
        audioToSpeak = "开会千万别迟到。"
    ),
    Exercise(
        id = "u38_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离开",
        targetPinyin = "líkāi",
        targetTranslation = "meninggalkan",
        correctAnswer = "meninggalkan",
        audioToSpeak = "离开",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u38_s4_p1_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u38_s4_p1_p1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u38_s4_p1_p1_1", "meninggalkan", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u38_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        targetTranslation = "berangkat",
        correctAnswer = "berangkat",
        audioToSpeak = "出发",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s4_p1_p2_1", "berangkat", "", R.drawable.art_pos_out, true),
            PictureOption("u38_s4_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u38_s4_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u38_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u38_s4_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s4_p1_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s4_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u38_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s4_p1_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u38_s4_p1_q3_pc2_opt2", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s4_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u38_s4_p1_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u38_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p1_q3_1", "离开", "líkāi", "meninggalkan"),
            MatchPairItem("u38_s4_p1_q3_2", "出发", "chūfā", "berangkat"),
            MatchPairItem("u38_s4_p1_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s4_p1_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggalkan",
        sentenceWithBlank = "离开 (________)",
        targetHanzi = "离开",
        targetPinyin = "líkāi",
        correctAnswer = "likai",
        keyboardKeys = listOf("l", "i", "k", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "离开"
    ),
    Exercise(
        id = "u38_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangkat",
        sentenceWithBlank = "出发 (________)",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        correctAnswer = "chufa",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出发"
    ),
    Exercise(
        id = "u38_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 明早 八点 出发",
        targetPinyin = "Wǒmen míngzǎo bādiǎn chūfā",
        targetTranslation = "Kita berangkat besok pagi jam delapan.",
        options = listOf(
            "Kita berangkat besok pagi jam delapan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kita berangkat besok pagi jam delapan.",
        audioToSpeak = "我们明早八点出发。"
    ),
    Exercise(
        id = "u38_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开会 千万 别 迟到",
        targetPinyin = "Kāihuì qiānwàn bié chídào",
        targetTranslation = "Saat rapat jangan sampai terlambat.",
        options = listOf(
            "Saat rapat jangan sampai terlambat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat rapat jangan sampai terlambat.",
        audioToSpeak = "开会千万别迟到。"
    ),
    Exercise(
        id = "u38_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 明早 八点 出发",
        targetPinyin = "Wǒmen míngzǎo bādiǎn chūfā",
        targetTranslation = "Kita berangkat besok pagi jam delapan.",
        sentenceWithBlank = "Arti dari 「离开」 adalah ________.",
        options = listOf("kereta cepat", "meninggalkan", "sepeda", "mobil"),
        correctAnswer = "meninggalkan",
        audioToSpeak = "我们明早八点出发。"
    ),
    Exercise(
        id = "u38_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita berangkat besok pagi jam delapan.",
        targetHanzi = "我们 明早 八点 出发",
        targetPinyin = "Wǒmen míngzǎo bādiǎn chūfā",
        wordChips = listOf("我们:Wǒmen", "明早:míngzǎo", "八点:bādiǎn", "出发:chūfā"),
        correctAnswer = "我们,明早,八点,出发",
        illustrationRes = 0,
        audioToSpeak = "我们明早八点出发。"
    ),
    Exercise(
        id = "u38_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat rapat jangan sampai terlambat.",
        targetHanzi = "开会 千万 别 迟到",
        targetPinyin = "Kāihuì qiānwàn bié chídào",
        wordChips = listOf("迟到:chídào", "千万:qiānwàn", "别:bié", "开会:Kāihuì"),
        correctAnswer = "开会,千万,别,迟到",
        audioToSpeak = "开会千万别迟到。"
    )
)

val bab38Stage4Part2Exercises = listOf(
    Exercise(
        id = "u38_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        targetTranslation = "berangkat",
        correctAnswer = "berangkat",
        audioToSpeak = "出发",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u38_s4_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u38_s4_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u38_s4_p2_p1_1", "berangkat", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u38_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迟到",
        targetPinyin = "chídào",
        targetTranslation = "terlambat",
        correctAnswer = "terlambat",
        audioToSpeak = "迟到",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u38_s4_p2_p2_1", "terlambat", "", R.drawable.art_time_clock, true),
            PictureOption("u38_s4_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u38_s4_p2_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u38_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s4_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u38_s4_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u38_s4_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u38_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s4_p2_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u38_s4_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u38_s4_p2_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u38_s4_p2_q3_pc2_opt1", "sepeda", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u38_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s4_p2_q3_1", "出发", "chūfā", "berangkat"),
            MatchPairItem("u38_s4_p2_q3_2", "迟到", "chídào", "terlambat"),
            MatchPairItem("u38_s4_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s4_p2_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berangkat",
        sentenceWithBlank = "出发 (________)",
        targetHanzi = "出发",
        targetPinyin = "chūfā",
        correctAnswer = "chufa",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "出发"
    ),
    Exercise(
        id = "u38_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlambat",
        sentenceWithBlank = "迟到 (________)",
        targetHanzi = "迟到",
        targetPinyin = "chídào",
        correctAnswer = "chidao",
        keyboardKeys = listOf("c", "h", "i", "d", "a", "o", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "迟到"
    ),
    Exercise(
        id = "u38_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开房间 前请确认 空调和 电灯 都已 关闭",
        targetPinyin = "Líkāifángjiān qiánqǐngquèrèn kōngtiáohé diàndēng dōuyǐ guānbì",
        targetTranslation = "Sebelum meninggalkan ruangan harap pastikan AC dan lampu sudah dimatikan.",
        options = listOf(
            "Sebelum meninggalkan ruangan harap pastikan AC dan lampu sudah dimatikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum meninggalkan ruangan harap pastikan AC dan lampu sudah dimatikan.",
        audioToSpeak = "离开房间前请确认空调和电灯都已关闭。"
    ),
    Exercise(
        id = "u38_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早点出发 吧早高峰 路上 堵车 容易 迟到",
        targetPinyin = "Zǎodiǎnchūfā bazǎogāofēng lùshàng dǔchē róngyì chídào",
        targetTranslation = "Berangkat lebih awal yuk, jam sibuk pagi macet mudah terlambat.",
        options = listOf(
            "Berangkat lebih awal yuk, jam sibuk pagi macet mudah terlambat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berangkat lebih awal yuk, jam sibuk pagi macet mudah terlambat.",
        audioToSpeak = "早点出发吧早高峰路上堵车容易迟到。"
    ),
    Exercise(
        id = "u38_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "离开房间 前请确认 空调和 电灯 都已 关闭",
        targetPinyin = "Líkāifángjiān qiánqǐngquèrèn kōngtiáohé diàndēng dōuyǐ guānbì",
        targetTranslation = "Sebelum meninggalkan ruangan harap pastikan AC dan lampu sudah dimatikan.",
        sentenceWithBlank = "Arti dari 「出发」 adalah ________.",
        options = listOf("kereta cepat", "mobil", "sepeda", "berangkat"),
        correctAnswer = "berangkat",
        audioToSpeak = "离开房间前请确认空调和电灯都已关闭。"
    ),
    Exercise(
        id = "u38_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan ruangan harap pastikan AC dan lampu sudah dimatikan.",
        targetHanzi = "离开房间 前请确认 空调和 电灯 都已 关闭",
        targetPinyin = "Líkāifángjiān qiánqǐngquèrèn kōngtiáohé diàndēng dōuyǐ guānbì",
        wordChips = listOf("空调和:kōngtiáohé", "电灯:diàndēng", "前请确认:qiánqǐngquèrèn", "关闭:guānbì", "离开房间:Líkāifángjiān", "都已:dōuyǐ"),
        correctAnswer = "离开房间,前请确认,空调和,电灯,都已,关闭",
        illustrationRes = 0,
        audioToSpeak = "离开房间前请确认空调和电灯都已关闭。"
    ),
    Exercise(
        id = "u38_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berangkat lebih awal yuk, jam sibuk pagi macet mudah terlambat.",
        targetHanzi = "早点出发 吧早高峰 路上 堵车 容易 迟到",
        targetPinyin = "Zǎodiǎnchūfā bazǎogāofēng lùshàng dǔchē róngyì chídào",
        wordChips = listOf("吧早高峰:bazǎogāofēng", "迟到:chídào", "容易:róngyì", "路上:lùshàng", "早点出发:Zǎodiǎnchūfā", "堵车:dǔchē"),
        correctAnswer = "早点出发,吧早高峰,路上,堵车,容易,迟到",
        audioToSpeak = "早点出发吧早高峰路上堵车容易迟到。"
    )
)
