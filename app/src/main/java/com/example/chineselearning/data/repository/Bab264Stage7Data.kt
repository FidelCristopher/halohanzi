package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 264 - Stage 7: Alkohol Medis & Warna Cokelat
 * Kosakata: 酒精 (jiǔjīng), 棕色 (zōngsè)
 */

val bab264Stage7Part1Exercises = listOf(
    Exercise(
        id = "u264_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外出吃饭前用酒精湿巾擦擦手更卫生",
        targetPinyin = "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng",
        targetTranslation = "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
        dialogueSpeakerText = "我买了一双棕色的秋季短靴很百搭",
        dialogueSpeakerPinyin = "Wǒmǎile yìshuāng zōngsè de qiūjì duǎnxuē hěn bǎidā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("手更:shǒugèng", "卫生:wèishēng", "吃饭:chīfàn", "酒精:jiǔjīng", "湿巾:shījīn", "前用:qiányòng", "外出:Wàichū", "擦擦:cāca"),
        correctAnswer = "外出,吃饭,前用,酒精,湿巾,擦擦,手更,卫生",
        audioToSpeak = "外出吃饭前用酒精湿巾擦擦手更卫生。"
    ),
    Exercise(
        id = "u264_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了一双棕色的秋季短靴很百搭",
        targetPinyin = "Wǒmǎile yìshuāng zōngsè de qiūjì duǎnxuē hěn bǎidā",
        targetTranslation = "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan.",
        dialogueSpeakerText = "外出吃饭前用酒精湿巾擦擦手更卫生",
        dialogueSpeakerPinyin = "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("短靴:duǎnxuē", "百搭:bǎidā", "棕色:zōngsè", "很:hěn", "秋季:qiūjì", "一双:yìshuāng", "我买了:Wǒmǎile", "的:de"),
        correctAnswer = "我买了,一双,棕色,的,秋季,短靴,很,百搭",
        audioToSpeak = "我买了一双棕色的秋季短靴很百搭。"
    ),
    Exercise(
        id = "u264_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外出吃饭前用酒精湿巾擦擦手更卫生",
        targetPinyin = "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng",
        targetTranslation = "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
        sentenceWithBlank = "____ 吃饭 前用 酒精 湿巾 擦擦 手更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外出:Wàichū", "卫生:wèishēng", "手更:shǒugèng", "吃饭:chīfàn"),
        correctAnswer = "外出,卫生",
        audioToSpeak = "外出吃饭前用酒精湿巾擦擦手更卫生。"
    ),
    Exercise(
        id = "u264_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了一双棕色的秋季短靴很百搭",
        targetPinyin = "Wǒmǎile yìshuāng zōngsè de qiūjì duǎnxuē hěn bǎidā",
        targetTranslation = "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan.",
        sentenceWithBlank = "____ 一双 棕色 的 秋季 短靴 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我买了:Wǒmǎile", "百搭:bǎidā", "短靴:duǎnxuē", "棕色:zōngsè"),
        correctAnswer = "我买了,百搭",
        audioToSpeak = "我买了一双棕色的秋季短靴很百搭。"
    ),
    Exercise(
        id = "u264_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒精",
        targetPinyin = "jiǔjīng",
        targetTranslation = "alkohol / antiseptik",
        correctAnswer = "alkohol / antiseptik",
        audioToSpeak = "酒精",
        pictureOptions = listOf(
            PictureOption("u264_s7_p1_p1_1", "alkohol / antiseptik", "", R.drawable.art_food_straw, true),
            PictureOption("u264_s7_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u264_s7_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u264_s7_p1_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u264_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棕色",
        targetPinyin = "zōngsè",
        targetTranslation = "warna cokelat",
        correctAnswer = "warna cokelat",
        audioToSpeak = "棕色",
        pictureOptions = listOf(
            PictureOption("u264_s7_p1_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u264_s7_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u264_s7_p1_p2_1", "warna cokelat", "", R.drawable.art_food_cake, true),
            PictureOption("u264_s7_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u264_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s7_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u264_s7_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u264_s7_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u264_s7_p1_q3_pc1_opt2", "jiwa / batin", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u264_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s7_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u264_s7_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u264_s7_p1_q3_pc2_opt1", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s7_p1_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u264_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s7_p1_q3_1", "酒精", "jiǔjīng", "alkohol / antiseptik"),
            MatchPairItem("u264_s7_p1_q3_2", "棕色", "zōngsè", "warna cokelat"),
            MatchPairItem("u264_s7_p1_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s7_p1_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alkohol / antiseptik",
        sentenceWithBlank = "酒精 (________)",
        targetHanzi = "酒精",
        targetPinyin = "jiǔjīng",
        correctAnswer = "jiujing",
        keyboardKeys = listOf("j", "i", "u", "n", "g", "a", "e", "o", "b", "d", "h", "l"),
        audioToSpeak = "酒精"
    ),
    Exercise(
        id = "u264_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna cokelat",
        sentenceWithBlank = "棕色 (________)",
        targetHanzi = "棕色",
        targetPinyin = "zōngsè",
        correctAnswer = "zongse",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "e", "a", "i", "u", "b", "d", "h"),
        audioToSpeak = "棕色"
    ),
    Exercise(
        id = "u264_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外出 吃饭 前用 酒精 湿巾 擦擦 手更 卫生",
        targetPinyin = "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng",
        targetTranslation = "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
        options = listOf(
            "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
        audioToSpeak = "外出吃饭前用酒精湿巾擦擦手更卫生。"
    ),
    Exercise(
        id = "u264_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我买了 一双 棕色 的 秋季 短靴 很 百搭",
        targetPinyin = "Wǒmǎile yìshuāng zōngsè de qiūjì duǎnxuē hěn bǎidā",
        targetTranslation = "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan.",
        options = listOf(
            "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan.",
        audioToSpeak = "我买了一双棕色的秋季短靴很百搭。"
    ),
    Exercise(
        id = "u264_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外出 吃饭 前用 酒精 湿巾 擦擦 手更 卫生",
        targetPinyin = "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng",
        targetTranslation = "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
        sentenceWithBlank = "Sebelum makan di luar, lap tangan dengan tisu ________ agar lebih higienis.",
        options = listOf("ajaib", "keyakinan teguh", "alkohol", "jiwa"),
        correctAnswer = "alkohol",
        audioToSpeak = "外出吃饭前用酒精湿巾擦擦手更卫生。"
    ),
    Exercise(
        id = "u264_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum makan di luar, lap tangan dengan tisu alkohol agar lebih higienis.",
        targetHanzi = "外出 吃饭 前用 酒精 湿巾 擦擦 手更 卫生",
        targetPinyin = "Wàichū chīfàn qiányòng jiǔjīng shījīn cāca shǒugèng wèishēng",
        wordChips = listOf("手更:shǒugèng", "卫生:wèishēng", "吃饭:chīfàn", "酒精:jiǔjīng", "湿巾:shījīn", "前用:qiányòng", "外出:Wàichū", "擦擦:cāca"),
        correctAnswer = "外出,吃饭,前用,酒精,湿巾,擦擦,手更,卫生",
        illustrationRes = 0,
        audioToSpeak = "外出吃饭前用酒精湿巾擦擦手更卫生。"
    ),
    Exercise(
        id = "u264_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya membeli sepasang sepatu bot cokelat musim gugur yang mudah dipadukan.",
        targetHanzi = "我买了 一双 棕色 的 秋季 短靴 很 百搭",
        targetPinyin = "Wǒmǎile yìshuāng zōngsè de qiūjì duǎnxuē hěn bǎidā",
        wordChips = listOf("短靴:duǎnxuē", "百搭:bǎidā", "棕色:zōngsè", "很:hěn", "秋季:qiūjì", "一双:yìshuāng", "我买了:Wǒmǎile", "的:de"),
        correctAnswer = "我买了,一双,棕色,的,秋季,短靴,很,百搭",
        audioToSpeak = "我买了一双棕色的秋季短靴很百搭。"
    )
)

val bab264Stage7Part2Exercises = listOf(
    Exercise(
        id = "u264_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒精",
        targetPinyin = "jiǔjīng",
        targetTranslation = "alkohol / antiseptik",
        correctAnswer = "alkohol / antiseptik",
        audioToSpeak = "酒精",
        pictureOptions = listOf(
            PictureOption("u264_s7_p2_p1_1", "alkohol / antiseptik", "", R.drawable.art_food_straw, true),
            PictureOption("u264_s7_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u264_s7_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u264_s7_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u264_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棕色",
        targetPinyin = "zōngsè",
        targetTranslation = "warna cokelat",
        correctAnswer = "warna cokelat",
        audioToSpeak = "棕色",
        pictureOptions = listOf(
            PictureOption("u264_s7_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u264_s7_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u264_s7_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u264_s7_p2_p2_1", "warna cokelat", "", R.drawable.art_food_cake, true)
        )
    ),
    Exercise(
        id = "u264_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心灵",
        targetPinyin = "xīnlíng",
        targetTranslation = "jiwa / batin",
        correctAnswer = "jiwa / batin",
        audioToSpeak = "心灵",
        pictureOptions = listOf(
            PictureOption("u264_s7_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u264_s7_p2_q3_pc1_opt4", "jiwa / batin", "", R.drawable.art_two_friends, true),
            PictureOption("u264_s7_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u264_s7_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u264_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信念",
        targetPinyin = "xìnniàn",
        targetTranslation = "keyakinan teguh",
        correctAnswer = "keyakinan teguh",
        audioToSpeak = "信念",
        pictureOptions = listOf(
            PictureOption("u264_s7_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u264_s7_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u264_s7_p2_q3_pc2_opt3", "keyakinan teguh", "", R.drawable.art_action_think, true),
            PictureOption("u264_s7_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u264_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u264_s7_p2_q3_1", "酒精", "jiǔjīng", "alkohol / antiseptik"),
            MatchPairItem("u264_s7_p2_q3_2", "棕色", "zōngsè", "warna cokelat"),
            MatchPairItem("u264_s7_p2_q3_3", "心灵", "xīnlíng", "jiwa / batin"),
            MatchPairItem("u264_s7_p2_q3_4", "信念", "xìnniàn", "keyakinan teguh")
        )
    ),
    Exercise(
        id = "u264_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alkohol / antiseptik",
        sentenceWithBlank = "酒精 (________)",
        targetHanzi = "酒精",
        targetPinyin = "jiǔjīng",
        correctAnswer = "jiujing",
        keyboardKeys = listOf("j", "i", "u", "n", "g", "a", "e", "o", "b", "d", "h", "l"),
        audioToSpeak = "酒精"
    ),
    Exercise(
        id = "u264_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna cokelat",
        sentenceWithBlank = "棕色 (________)",
        targetHanzi = "棕色",
        targetPinyin = "zōngsè",
        correctAnswer = "zongse",
        keyboardKeys = listOf("z", "o", "n", "g", "s", "e", "a", "i", "u", "b", "d", "h"),
        audioToSpeak = "棕色"
    ),
    Exercise(
        id = "u264_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 这张 棕色 皮沙发 坐着 非常 柔软 舒适",
        targetPinyin = "Kètīng zhèzhāng zōngsè píshāfā zuòzhe fēicháng róuruǎn shūshì",
        targetTranslation = "Sofa kulit warna cokelat di ruang tamu ini sangat empuk dan nyaman.",
        options = listOf(
            "Sofa kulit warna cokelat di ruang tamu ini sangat empuk dan nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sofa kulit warna cokelat di ruang tamu ini sangat empuk dan nyaman.",
        audioToSpeak = "客厅这张棕色皮沙发坐着非常柔软舒适。"
    ),
    Exercise(
        id = "u264_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 药箱 常备 医用 酒精 和 创可贴",
        targetPinyin = "Jiālǐ yàoxiāng chángbèi yīyòng jiǔjīng hé chuāngkětiē",
        targetTranslation = "Kotak obat di rumah selalu sedia alkohol medis dan plester luka.",
        options = listOf(
            "Kotak obat di rumah selalu sedia alkohol medis dan plester luka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kotak obat di rumah selalu sedia alkohol medis dan plester luka.",
        audioToSpeak = "家里药箱常备医用酒精和创可贴。"
    ),
    Exercise(
        id = "u264_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "客厅 这张 棕色 皮沙发 坐着 非常 柔软 舒适",
        targetPinyin = "Kètīng zhèzhāng zōngsè píshāfā zuòzhe fēicháng róuruǎn shūshì",
        targetTranslation = "Sofa kulit warna cokelat di ruang tamu ini sangat empuk dan nyaman.",
        sentenceWithBlank = "Arti dari 「酒精」 adalah ________.",
        options = listOf("keyakinan teguh", "alkohol", "jiwa", "ajaib"),
        correctAnswer = "alkohol",
        audioToSpeak = "客厅这张棕色皮沙发坐着非常柔软舒适。"
    ),
    Exercise(
        id = "u264_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sofa kulit warna cokelat di ruang tamu ini sangat empuk dan nyaman.",
        targetHanzi = "客厅 这张 棕色 皮沙发 坐着 非常 柔软 舒适",
        targetPinyin = "Kètīng zhèzhāng zōngsè píshāfā zuòzhe fēicháng róuruǎn shūshì",
        wordChips = listOf("皮沙发:píshāfā", "客厅:Kètīng", "柔软:róuruǎn", "舒适:shūshì", "棕色:zōngsè", "这张:zhèzhāng", "非常:fēicháng", "坐着:zuòzhe"),
        correctAnswer = "客厅,这张,棕色,皮沙发,坐着,非常,柔软,舒适",
        illustrationRes = 0,
        audioToSpeak = "客厅这张棕色皮沙发坐着非常柔软舒适。"
    ),
    Exercise(
        id = "u264_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kotak obat di rumah selalu sedia alkohol medis dan plester luka.",
        targetHanzi = "家里 药箱 常备 医用 酒精 和 创可贴",
        targetPinyin = "Jiālǐ yàoxiāng chángbèi yīyòng jiǔjīng hé chuāngkětiē",
        wordChips = listOf("常备:chángbèi", "家里:Jiālǐ", "创可贴:chuāngkětiē", "药箱:yàoxiāng", "医用:yīyòng", "和:hé", "酒精:jiǔjīng"),
        correctAnswer = "家里,药箱,常备,医用,酒精,和,创可贴",
        audioToSpeak = "家里药箱常备医用酒精和创可贴。"
    )
)
