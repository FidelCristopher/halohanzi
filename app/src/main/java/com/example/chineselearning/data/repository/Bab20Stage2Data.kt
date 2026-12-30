package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 2: Kanan & Sebelah Kanan
 * Kosakata: 右 (yòu), 右边 (yòubian)
 */

val bab20Stage2Part1Exercises = listOf(
    Exercise(
        id = "u20_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下个路口往右拐",
        targetPinyin = "Xiàgè lùkǒu wǎng yòu guǎi",
        targetTranslation = "Persimpangan berikutnya belok kanan.",
        dialogueSpeakerText = "药店在超市右边",
        dialogueSpeakerPinyin = "Yàodiàn zài chāoshì yòubian",
        dialogueBlankIsFirst = true,
        wordChips = listOf("右:yòu", "拐:guǎi", "往:wǎng", "路口:lùkǒu", "下个:Xiàgè"),
        correctAnswer = "下个,路口,往,右,拐",
        audioToSpeak = "下个路口往右拐。"
    ),
    Exercise(
        id = "u20_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "药店在超市右边",
        targetPinyin = "Yàodiàn zài chāoshì yòubian",
        targetTranslation = "Apotek ada di sebelah kanan supermarket.",
        dialogueSpeakerText = "下个路口往右拐",
        dialogueSpeakerPinyin = "Xiàgè lùkǒu wǎng yòu guǎi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("药店:Yàodiàn", "右边:yòubian", "超市:chāoshì", "在:zài"),
        correctAnswer = "药店,在,超市,右边",
        audioToSpeak = "药店在超市右边。"
    ),
    Exercise(
        id = "u20_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下个路口往右拐",
        targetPinyin = "Xiàgè lùkǒu wǎng yòu guǎi",
        targetTranslation = "Persimpangan berikutnya belok kanan.",
        sentenceWithBlank = "____ 路口 往 右 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下个:Xiàgè", "拐:guǎi", "右:yòu", "往:wǎng"),
        correctAnswer = "下个,拐",
        audioToSpeak = "下个路口往右拐。"
    ),
    Exercise(
        id = "u20_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "药店在超市右边",
        targetPinyin = "Yàodiàn zài chāoshì yòubian",
        targetTranslation = "Apotek ada di sebelah kanan supermarket.",
        sentenceWithBlank = "____ 在 超市 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("药店:Yàodiàn", "右边:yòubian", "超市:chāoshì", "在:zài"),
        correctAnswer = "药店,右边",
        audioToSpeak = "药店在超市右边。"
    ),
    Exercise(
        id = "u20_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右",
        targetPinyin = "yòu",
        targetTranslation = "kanan",
        correctAnswer = "kanan",
        audioToSpeak = "右",
        pictureOptions = listOf(
            PictureOption("u20_s2_p1_p1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u20_s2_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u20_s2_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u20_s2_p1_p1_1", "kanan", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u20_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右边",
        targetPinyin = "yòubian",
        targetTranslation = "sebelah kanan",
        correctAnswer = "sebelah kanan",
        audioToSpeak = "右边",
        pictureOptions = listOf(
            PictureOption("u20_s2_p1_p2_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u20_s2_p1_p2_1", "sebelah kanan", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s2_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u20_s2_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u20_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s2_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u20_s2_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u20_s2_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u20_s2_p1_q3_pc1_opt4", "kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s2_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u20_s2_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u20_s2_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u20_s2_p1_q3_pc2_opt2", "sebelah kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s2_p1_q3_1", "右", "yòu", "kanan"),
            MatchPairItem("u20_s2_p1_q3_2", "右边", "yòubian", "sebelah kanan"),
            MatchPairItem("u20_s2_p1_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s2_p1_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kanan",
        sentenceWithBlank = "右 (________)",
        targetHanzi = "右",
        targetPinyin = "yòu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "右"
    ),
    Exercise(
        id = "u20_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelah kanan",
        sentenceWithBlank = "右边 (________)",
        targetHanzi = "右边",
        targetPinyin = "yòubian",
        correctAnswer = "youbian",
        keyboardKeys = listOf("y", "o", "u", "b", "i", "a", "n", "e", "d", "g", "h", "j"),
        audioToSpeak = "右边"
    ),
    Exercise(
        id = "u20_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下个 路口 往 右 拐",
        targetPinyin = "Xiàgè lùkǒu wǎng yòu guǎi",
        targetTranslation = "Persimpangan berikutnya belok kanan.",
        options = listOf(
            "Persimpangan berikutnya belok kanan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Persimpangan berikutnya belok kanan.",
        audioToSpeak = "下个路口往右拐。"
    ),
    Exercise(
        id = "u20_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "药店 在 超市 右边",
        targetPinyin = "Yàodiàn zài chāoshì yòubian",
        targetTranslation = "Apotek ada di sebelah kanan supermarket.",
        options = listOf(
            "Apotek ada di sebelah kanan supermarket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apotek ada di sebelah kanan supermarket.",
        audioToSpeak = "药店在超市右边。"
    ),
    Exercise(
        id = "u20_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下个 路口 往 右 拐",
        targetPinyin = "Xiàgè lùkǒu wǎng yòu guǎi",
        targetTranslation = "Persimpangan berikutnya belok kanan.",
        sentenceWithBlank = "Persimpangan berikutnya belok ________.",
        options = listOf("sebelah kiri", "kiri", "kanan", "sebelah kanan"),
        correctAnswer = "kanan",
        audioToSpeak = "下个路口往右拐。"
    ),
    Exercise(
        id = "u20_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Persimpangan berikutnya belok kanan.",
        targetHanzi = "下个 路口 往 右 拐",
        targetPinyin = "Xiàgè lùkǒu wǎng yòu guǎi",
        wordChips = listOf("右:yòu", "拐:guǎi", "往:wǎng", "路口:lùkǒu", "下个:Xiàgè"),
        correctAnswer = "下个,路口,往,右,拐",
        illustrationRes = 0,
        audioToSpeak = "下个路口往右拐。"
    ),
    Exercise(
        id = "u20_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apotek ada di sebelah kanan supermarket.",
        targetHanzi = "药店 在 超市 右边",
        targetPinyin = "Yàodiàn zài chāoshì yòubian",
        wordChips = listOf("药店:Yàodiàn", "右边:yòubian", "超市:chāoshì", "在:zài"),
        correctAnswer = "药店,在,超市,右边",
        audioToSpeak = "药店在超市右边。"
    )
)

val bab20Stage2Part2Exercises = listOf(
    Exercise(
        id = "u20_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右",
        targetPinyin = "yòu",
        targetTranslation = "kanan",
        correctAnswer = "kanan",
        audioToSpeak = "右",
        pictureOptions = listOf(
            PictureOption("u20_s2_p2_p1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u20_s2_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u20_s2_p2_p1_1", "kanan", "", R.drawable.art_pos_right, true),
            PictureOption("u20_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u20_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "右边",
        targetPinyin = "yòubian",
        targetTranslation = "sebelah kanan",
        correctAnswer = "sebelah kanan",
        audioToSpeak = "右边",
        pictureOptions = listOf(
            PictureOption("u20_s2_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u20_s2_p2_p2_1", "sebelah kanan", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s2_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u20_s2_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u20_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u20_s2_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u20_s2_p2_q3_pc1_opt2", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s2_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u20_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s2_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u20_s2_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u20_s2_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u20_s2_p2_q3_pc2_opt4", "sebelah kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s2_p2_q3_1", "右", "yòu", "kanan"),
            MatchPairItem("u20_s2_p2_q3_2", "右边", "yòubian", "sebelah kanan"),
            MatchPairItem("u20_s2_p2_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s2_p2_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kanan",
        sentenceWithBlank = "右 (________)",
        targetHanzi = "右",
        targetPinyin = "yòu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "右"
    ),
    Exercise(
        id = "u20_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelah kanan",
        sentenceWithBlank = "右边 (________)",
        targetHanzi = "右边",
        targetPinyin = "yòubian",
        correctAnswer = "youbian",
        keyboardKeys = listOf("y", "o", "u", "b", "i", "a", "n", "e", "d", "g", "h", "j"),
        audioToSpeak = "右边"
    ),
    Exercise(
        id = "u20_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 习惯 用右 手 写 汉字",
        targetPinyin = "Wǒ xíguàn yòngyòu shǒu xiě Hànzì",
        targetTranslation = "Saya terbiasa menulis aksara Hanzi dengan tangan kanan.",
        options = listOf(
            "Saya terbiasa menulis aksara Hanzi dengan tangan kanan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya terbiasa menulis aksara Hanzi dengan tangan kanan.",
        audioToSpeak = "我习惯用右手写汉字。"
    ),
    Exercise(
        id = "u20_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校门口 右边 新开 了一 家 咖啡馆",
        targetPinyin = "Xiàoménkǒu yòubian xīnkāi leyì jiā kāfēiguǎn",
        targetTranslation = "Di sebelah kanan gerbang sekolah baru buka sebuah kafe.",
        options = listOf(
            "Di sebelah kanan gerbang sekolah baru buka sebuah kafe.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sebelah kanan gerbang sekolah baru buka sebuah kafe.",
        audioToSpeak = "校门口右边新开了一家咖啡馆。"
    ),
    Exercise(
        id = "u20_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 习惯 用右 手 写 汉字",
        targetPinyin = "Wǒ xíguàn yòngyòu shǒu xiě Hànzì",
        targetTranslation = "Saya terbiasa menulis aksara Hanzi dengan tangan kanan.",
        sentenceWithBlank = "Saya terbiasa menulis aksara Hanzi dengan tangan ________.",
        options = listOf("sebelah kiri", "kanan", "kiri", "sebelah kanan"),
        correctAnswer = "kanan",
        audioToSpeak = "我习惯用右手写汉字。"
    ),
    Exercise(
        id = "u20_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya terbiasa menulis aksara Hanzi dengan tangan kanan.",
        targetHanzi = "我 习惯 用右 手 写 汉字",
        targetPinyin = "Wǒ xíguàn yòngyòu shǒu xiě Hànzì",
        wordChips = listOf("习惯:xíguàn", "汉字:Hànzì", "手:shǒu", "写:xiě", "用右:yòngyòu", "我:Wǒ"),
        correctAnswer = "我,习惯,用右,手,写,汉字",
        illustrationRes = 0,
        audioToSpeak = "我习惯用右手写汉字。"
    ),
    Exercise(
        id = "u20_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di sebelah kanan gerbang sekolah baru buka sebuah kafe.",
        targetHanzi = "校门口 右边 新开 了一 家 咖啡馆",
        targetPinyin = "Xiàoménkǒu yòubian xīnkāi leyì jiā kāfēiguǎn",
        wordChips = listOf("了一:leyì", "咖啡馆:kāfēiguǎn", "家:jiā", "右边:yòubian", "校门口:Xiàoménkǒu", "新开:xīnkāi"),
        correctAnswer = "校门口,右边,新开,了一,家,咖啡馆",
        audioToSpeak = "校门口右边新开了一家咖啡馆。"
    )
)
