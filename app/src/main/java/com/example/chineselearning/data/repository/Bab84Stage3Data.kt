package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab84Stage3Part1Exercises = listOf(
    Exercise(
        id = "u84_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请打开窗户吧。",
        targetPinyin = "Qǐng dǎkāi chuānghu ba.",
        targetTranslation = "Tolong buka jendelanya ya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("窗户:chuānghu", "请:Qǐng", "打开:dǎkāi", "吧。:ba."),
        correctAnswer = "请,打开,窗户,吧。",
        audioToSpeak = "请打开窗户吧。"
    ),
    Exercise(
        id = "u84_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "地铁出口在前面。",
        targetPinyin = "Dìtiě chūkǒu zài qiánmiàn.",
        targetTranslation = "Pintu keluar kereta bawah tanah ada di depan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "地铁:Dìtiě", "前面。:qiánmiàn.", "出口:chūkǒu"),
        correctAnswer = "地铁,出口,在,前面。",
        audioToSpeak = "地铁出口在前面。"
    ),
    Exercise(
        id = "u84_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请打开窗户吧。",
        targetPinyin = "Qǐng dǎkāi chuānghu ba.",
        targetTranslation = "Tolong buka jendelanya ya.",
        sentenceWithBlank = "____ 打开 窗户 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "吧。:ba.", "窗户:chuānghu", "打开:dǎkāi"),
        correctAnswer = "请,吧。",
        audioToSpeak = "请打开窗户吧。"
    ),
    Exercise(
        id = "u84_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "地铁出口在前面。",
        targetPinyin = "Dìtiě chūkǒu zài qiánmiàn.",
        targetTranslation = "Pintu keluar kereta bawah tanah ada di depan.",
        sentenceWithBlank = "____ 出口 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("地铁:Dìtiě", "前面。:qiánmiàn.", "在:zài", "出口:chūkǒu"),
        correctAnswer = "地铁,前面。",
        audioToSpeak = "地铁出口在前面。"
    ),
    Exercise(
        id = "u84_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗",
        targetPinyin = "chuāng",
        targetTranslation = "Jendela",
        correctAnswer = "Jendela",
        audioToSpeak = "窗",
        pictureOptions = listOf(
            PictureOption("u84_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u84_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u84_s3_p1_opt1_1", "Jendela", "", R.drawable.art_fam_room, true)
        )
    ),

    Exercise(
        id = "u84_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗户",
        targetPinyin = "chuānghu",
        targetTranslation = "Jendela rumah",
        correctAnswer = "Jendela rumah",
        audioToSpeak = "窗户",
        pictureOptions = listOf(
            PictureOption("u84_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u84_s3_p1_opt2_1", "Jendela rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u84_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u84_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出口",
        targetPinyin = "chūkǒu",
        targetTranslation = "Pintu keluar",
        correctAnswer = "Pintu keluar",
        audioToSpeak = "出口",
        pictureOptions = listOf(
            PictureOption("u84_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s3_p1_q3_pc1_opt4", "Pintu keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u84_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u84_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s3_p1_m3_1", "窗", "chuāng", "Jendela"),
            MatchPairItem("u84_s3_p1_m3_2", "窗户", "chuānghu", "Jendela rumah"),
            MatchPairItem("u84_s3_p1_m3_3", "出口", "chūkǒu", "Pintu keluar")
        )
    ),

    Exercise(
        id = "u84_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jendela",
        sentenceWithBlank = "窗 (________)",
        targetHanzi = "窗",
        targetPinyin = "chuāng",
        correctAnswer = "chuang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "窗"
    ),

    Exercise(
        id = "u84_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jendela rumah",
        sentenceWithBlank = "窗户 (________)",
        targetHanzi = "窗户",
        targetPinyin = "chuānghu",
        correctAnswer = "chuanghu",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "窗户"
    ),

    Exercise(
        id = "u84_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 打开 窗户 吧。",
        targetPinyin = "Qǐng dǎkāi chuānghu ba.",
        targetTranslation = "Tolong buka jendelanya ya.",
        correctAnswer = "Tolong buka jendelanya ya.",
        audioToSpeak = "请打开窗户吧。",
        options = listOf(
            "Tolong buka jendelanya ya.",
            "Anjing kecil sedang berlari gembira di halaman rumah.",
            "Pintu keluar kereta bawah tanah ada di depan.",
            "Di luar hujan, cepat tutup jendela ya."
        )
    ),

    Exercise(
        id = "u84_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "地铁 出口 在 前面。",
        targetPinyin = "Dìtiě chūkǒu zài qiánmiàn.",
        targetTranslation = "Pintu keluar kereta bawah tanah ada di depan.",
        correctAnswer = "Pintu keluar kereta bawah tanah ada di depan.",
        illustrationRes = 0,
        audioToSpeak = "地铁出口在前面。",
        options = listOf(
            "Pintu keluar kereta bawah tanah ada di depan.",
            "Pintu masuk taman ada di sana.",
            "Silakan masuk ke dalam dari sini.",
            "Toko ini bisa datang ke rumah untuk memperbaiki komputer."
        )
    ),

    Exercise(
        id = "u84_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong buka jendelanya ya.",
        targetHanzi = "请 打开 窗户 吧。",
        targetPinyin = "Qǐng dǎkāi chuānghu ba.",
        wordChips = listOf("窗户:chuānghu", "请:Qǐng", "打开:dǎkāi", "吧。:ba."),
        correctAnswer = "请,打开,窗户,吧。",
        illustrationRes = 0,
        audioToSpeak = "请打开窗户吧。"
    ),

    Exercise(
        id = "u84_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pintu keluar kereta bawah tanah ada di depan.",
        targetHanzi = "地铁 出口 在 前面。",
        targetPinyin = "Dìtiě chūkǒu zài qiánmiàn.",
        wordChips = listOf("在:zài", "地铁:Dìtiě", "前面。:qiánmiàn.", "出口:chūkǒu"),
        correctAnswer = "地铁,出口,在,前面。",
        audioToSpeak = "地铁出口在前面。"
    )
)

val bab84Stage3Part2Exercises = listOf(
    Exercise(
        id = "u84_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗户",
        targetPinyin = "chuānghu",
        targetTranslation = "Jendela rumah",
        correctAnswer = "Jendela rumah",
        audioToSpeak = "窗户",
        pictureOptions = listOf(
            PictureOption("u84_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u84_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u84_s3_p2_opt1_1", "Jendela rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u84_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u84_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出口",
        targetPinyin = "chūkǒu",
        targetTranslation = "Pintu keluar",
        correctAnswer = "Pintu keluar",
        audioToSpeak = "出口",
        pictureOptions = listOf(
            PictureOption("u84_s3_p2_opt2_1", "Pintu keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u84_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u84_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u84_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u84_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窗",
        targetPinyin = "chuāng",
        targetTranslation = "Jendela",
        correctAnswer = "Jendela",
        audioToSpeak = "窗",
        pictureOptions = listOf(
            PictureOption("u84_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u84_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u84_s3_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u84_s3_p2_q3_pc1_opt4", "Jendela", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u84_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u84_s3_p2_m3_1", "窗", "chuāng", "Jendela"),
            MatchPairItem("u84_s3_p2_m3_2", "窗户", "chuānghu", "Jendela rumah"),
            MatchPairItem("u84_s3_p2_m3_3", "出口", "chūkǒu", "Pintu keluar")
        )
    ),

    Exercise(
        id = "u84_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jendela rumah",
        sentenceWithBlank = "窗户 (________)",
        targetHanzi = "窗户",
        targetPinyin = "chuānghu",
        correctAnswer = "chuanghu",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "窗户"
    ),

    Exercise(
        id = "u84_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pintu keluar",
        sentenceWithBlank = "出口 (________)",
        targetHanzi = "出口",
        targetPinyin = "chūkǒu",
        correctAnswer = "chukou",
        keyboardKeys = listOf("c", "h", "u", "k", "o", "a", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "出口"
    ),

    Exercise(
        id = "u84_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外边 下雨了， 快 关 窗 吧。",
        targetPinyin = "Wàibian xiàyǔle, kuài guān chuāng ba.",
        targetTranslation = "Di luar hujan, cepat tutup jendela ya.",
        correctAnswer = "Di luar hujan, cepat tutup jendela ya.",
        audioToSpeak = "外边下雨了，快关窗吧。",
        options = listOf(
            "Di luar hujan, cepat tutup jendela ya.",
            "Tolong buka jendelanya ya.",
            "Pintu keluar kereta bawah tanah ada di depan.",
            "Silakan berjalan keluar dari pintu keluar sebelah kiri."
        )
    ),

    Exercise(
        id = "u84_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 从 左边 出口 走 出去。",
        targetPinyin = "Qǐng cóng zuǒbian chūkǒu zǒu chūqù.",
        targetTranslation = "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
        correctAnswer = "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
        illustrationRes = 0,
        audioToSpeak = "请从左边出口走出去。",
        options = listOf(
            "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
            "Silakan masuk ke dalam dari sini.",
            "Toko ini bisa datang ke rumah untuk memperbaiki komputer.",
            "Kita bertemu di bagian pintu masuk bioskop."
        )
    ),

    Exercise(
        id = "u84_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar hujan, cepat tutup jendela ya.",
        targetHanzi = "外边 下雨了， 快 关 窗 吧。",
        targetPinyin = "Wàibian xiàyǔle, kuài guān chuāng ba.",
        wordChips = listOf("下雨了，:xiàyǔle,", "关:guān", "外边:Wàibian", "吧。:ba.", "快:kuài", "窗:chuāng"),
        correctAnswer = "外边,下雨了，,快,关,窗,吧。",
        illustrationRes = 0,
        audioToSpeak = "外边下雨了，快关窗吧。"
    ),

    Exercise(
        id = "u84_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan berjalan keluar dari pintu keluar sebelah kiri.",
        targetHanzi = "请 从 左边 出口 走 出去。",
        targetPinyin = "Qǐng cóng zuǒbian chūkǒu zǒu chūqù.",
        wordChips = listOf("出口:chūkǒu", "走:zǒu", "请:Qǐng", "出去。:chūqù.", "从:cóng", "左边:zuǒbian"),
        correctAnswer = "请,从,左边,出口,走,出去。",
        audioToSpeak = "请从左边出口走出去。"
    )
)
