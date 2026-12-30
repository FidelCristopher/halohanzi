package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 34 - Stage 4: Mangkuk, Sendok & Piring
 * Kosakata: 碗 (wǎn), 勺子 (sháozi), 盘子 (pánzi)
 */

val bab34Stage4Part1Exercises = listOf(
    Exercise(
        id = "u34_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请再来一碗汤",
        targetPinyin = "Qǐngzài lái yì wǎn tāng",
        targetTranslation = "Tolong tambah semangkuk sup lagi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("汤:tāng", "来:lái", "请再:Qǐngzài", "一:yì", "碗:wǎn"),
        correctAnswer = "请再,来,一,碗,汤",
        audioToSpeak = "请再来一碗汤。"
    ),
    Exercise(
        id = "u34_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喝汤用勺子更方便",
        targetPinyin = "Hētāng yòng sháozi gèng fāngbiàn",
        targetTranslation = "Minum sup memakai sendok lebih praktis.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喝汤:Hētāng", "勺子:sháozi", "方便:fāngbiàn", "更:gèng", "用:yòng"),
        correctAnswer = "喝汤,用,勺子,更,方便",
        audioToSpeak = "喝汤用勺子更方便。"
    ),
    Exercise(
        id = "u34_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请再来一碗汤",
        targetPinyin = "Qǐngzài lái yì wǎn tāng",
        targetTranslation = "Tolong tambah semangkuk sup lagi.",
        sentenceWithBlank = "____ 来 一 碗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请再:Qǐngzài", "汤:tāng", "来:lái", "一:yì"),
        correctAnswer = "请再,汤",
        audioToSpeak = "请再来一碗汤。"
    ),
    Exercise(
        id = "u34_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喝汤用勺子更方便",
        targetPinyin = "Hētāng yòng sháozi gèng fāngbiàn",
        targetTranslation = "Minum sup memakai sendok lebih praktis.",
        sentenceWithBlank = "____ 用 勺子 更 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喝汤:Hētāng", "方便:fāngbiàn", "勺子:sháozi", "更:gèng"),
        correctAnswer = "喝汤,方便",
        audioToSpeak = "喝汤用勺子更方便。"
    ),
    Exercise(
        id = "u34_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碗",
        targetPinyin = "wǎn",
        targetTranslation = "mangkuk",
        correctAnswer = "mangkuk",
        audioToSpeak = "碗",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_p1_1", "mangkuk", "", R.drawable.art_food_cup, true),
            PictureOption("u34_s4_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s4_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u34_s4_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u34_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        targetTranslation = "sendok",
        correctAnswer = "sendok",
        audioToSpeak = "勺子",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u34_s4_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u34_s4_p1_p2_1", "sendok", "", R.drawable.art_work_clipboard, true),
            PictureOption("u34_s4_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u34_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u34_s4_p1_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u34_s4_p1_q3_pc1_opt3", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u34_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u34_s4_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u34_s4_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u34_s4_p1_q3_pc2_opt2", "kenyang", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u34_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p1_q3_1", "碗", "wǎn", "mangkuk"),
            MatchPairItem("u34_s4_p1_q3_2", "勺子", "sháozi", "sendok"),
            MatchPairItem("u34_s4_p1_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s4_p1_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mangkuk",
        sentenceWithBlank = "碗 (________)",
        targetHanzi = "碗",
        targetPinyin = "wǎn",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "碗"
    ),
    Exercise(
        id = "u34_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendok",
        sentenceWithBlank = "勺子 (________)",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        correctAnswer = "shaozi",
        keyboardKeys = listOf("s", "h", "a", "o", "z", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "勺子"
    ),
    Exercise(
        id = "u34_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请再 来 一 碗 汤",
        targetPinyin = "Qǐngzài lái yì wǎn tāng",
        targetTranslation = "Tolong tambah semangkuk sup lagi.",
        options = listOf(
            "Tolong tambah semangkuk sup lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tambah semangkuk sup lagi.",
        audioToSpeak = "请再来一碗汤。"
    ),
    Exercise(
        id = "u34_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝汤 用 勺子 更 方便",
        targetPinyin = "Hētāng yòng sháozi gèng fāngbiàn",
        targetTranslation = "Minum sup memakai sendok lebih praktis.",
        options = listOf(
            "Minum sup memakai sendok lebih praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum sup memakai sendok lebih praktis.",
        audioToSpeak = "喝汤用勺子更方便。"
    ),
    Exercise(
        id = "u34_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请再 来 一 碗 汤",
        targetPinyin = "Qǐngzài lái yì wǎn tāng",
        targetTranslation = "Tolong tambah semangkuk sup lagi.",
        sentenceWithBlank = "Tolong tambah se________ sup lagi.",
        options = listOf("kenyang", "haus", "kue tart", "mangkuk"),
        correctAnswer = "mangkuk",
        audioToSpeak = "请再来一碗汤。"
    ),
    Exercise(
        id = "u34_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tambah semangkuk sup lagi.",
        targetHanzi = "请再 来 一 碗 汤",
        targetPinyin = "Qǐngzài lái yì wǎn tāng",
        wordChips = listOf("汤:tāng", "来:lái", "请再:Qǐngzài", "一:yì", "碗:wǎn"),
        correctAnswer = "请再,来,一,碗,汤",
        illustrationRes = 0,
        audioToSpeak = "请再来一碗汤。"
    ),
    Exercise(
        id = "u34_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minum sup memakai sendok lebih praktis.",
        targetHanzi = "喝汤 用 勺子 更 方便",
        targetPinyin = "Hētāng yòng sháozi gèng fāngbiàn",
        wordChips = listOf("喝汤:Hētāng", "勺子:sháozi", "方便:fāngbiàn", "更:gèng", "用:yòng"),
        correctAnswer = "喝汤,用,勺子,更,方便",
        audioToSpeak = "喝汤用勺子更方便。"
    )
)

val bab34Stage4Part2Exercises = listOf(
    Exercise(
        id = "u34_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        targetTranslation = "sendok",
        correctAnswer = "sendok",
        audioToSpeak = "勺子",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u34_s4_p2_p1_1", "sendok", "", R.drawable.art_edu_study, true),
            PictureOption("u34_s4_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u34_s4_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u34_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盘子",
        targetPinyin = "pánzi",
        targetTranslation = "piring",
        correctAnswer = "piring",
        audioToSpeak = "盘子",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u34_s4_p2_p2_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u34_s4_p2_p2_1", "piring", "", R.drawable.art_food_cup, true),
            PictureOption("u34_s4_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u34_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart / cake",
        correctAnswer = "kue tart / cake",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u34_s4_p2_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u34_s4_p2_q3_pc1_opt1", "kue tart / cake", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u34_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u34_s4_p2_q3_pc2_opt1", "kenyang", "", R.drawable.art_action_eat, true),
            PictureOption("u34_s4_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u34_s4_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u34_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p2_q3_1", "勺子", "sháozi", "sendok"),
            MatchPairItem("u34_s4_p2_q3_2", "盘子", "pánzi", "piring"),
            MatchPairItem("u34_s4_p2_q3_3", "蛋糕", "dàngāo", "kue tart / cake"),
            MatchPairItem("u34_s4_p2_q3_4", "饱", "bǎo", "kenyang")
        )
    ),
    Exercise(
        id = "u34_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sendok",
        sentenceWithBlank = "勺子 (________)",
        targetHanzi = "勺子",
        targetPinyin = "sháozi",
        correctAnswer = "shaozi",
        keyboardKeys = listOf("s", "h", "a", "o", "z", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "勺子"
    ),
    Exercise(
        id = "u34_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "piring",
        sentenceWithBlank = "盘子 (________)",
        targetHanzi = "盘子",
        targetPinyin = "pánzi",
        correctAnswer = "panzi",
        keyboardKeys = listOf("p", "a", "n", "z", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "盘子"
    ),
    Exercise(
        id = "u34_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我把刚 洗好的 盘子 和碗 放进 橱柜里",
        targetPinyin = "Wǒbǎgāng xǐhǎode pánzi héwǎn fàngjìn chúguìlǐ",
        targetTranslation = "Saya menaruh piring dan mangkuk yang baru dicuci ke lemari dapur.",
        options = listOf(
            "Saya menaruh piring dan mangkuk yang baru dicuci ke lemari dapur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menaruh piring dan mangkuk yang baru dicuci ke lemari dapur.",
        audioToSpeak = "我把刚洗好的盘子和碗放进橱柜里。"
    ),
    Exercise(
        id = "u34_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "服务员 请帮忙 多拿 一把 干净的 勺子",
        targetPinyin = "Fúwùyuán qǐngbāngmáng duōná yìbǎ gānjìngde sháozi",
        targetTranslation = "Pelayan, tolong ambilkan satu sendok bersih lagi.",
        options = listOf(
            "Pelayan, tolong ambilkan satu sendok bersih lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelayan, tolong ambilkan satu sendok bersih lagi.",
        audioToSpeak = "服务员请帮忙多拿一把干净的勺子。"
    ),
    Exercise(
        id = "u34_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我把刚 洗好的 盘子 和碗 放进 橱柜里",
        targetPinyin = "Wǒbǎgāng xǐhǎode pánzi héwǎn fàngjìn chúguìlǐ",
        targetTranslation = "Saya menaruh piring dan mangkuk yang baru dicuci ke lemari dapur.",
        sentenceWithBlank = "Arti dari 「勺子」 adalah ________.",
        options = listOf("kenyang", "haus", "kue tart", "sendok"),
        correctAnswer = "sendok",
        audioToSpeak = "我把刚洗好的盘子和碗放进橱柜里。"
    ),
    Exercise(
        id = "u34_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menaruh piring dan mangkuk yang baru dicuci ke lemari dapur.",
        targetHanzi = "我把刚 洗好的 盘子 和碗 放进 橱柜里",
        targetPinyin = "Wǒbǎgāng xǐhǎode pánzi héwǎn fàngjìn chúguìlǐ",
        wordChips = listOf("我把刚:Wǒbǎgāng", "和碗:héwǎn", "洗好的:xǐhǎode", "放进:fàngjìn", "橱柜里:chúguìlǐ", "盘子:pánzi"),
        correctAnswer = "我把刚,洗好的,盘子,和碗,放进,橱柜里",
        illustrationRes = 0,
        audioToSpeak = "我把刚洗好的盘子和碗放进橱柜里。"
    ),
    Exercise(
        id = "u34_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pelayan, tolong ambilkan satu sendok bersih lagi.",
        targetHanzi = "服务员 请帮忙 多拿 一把 干净的 勺子",
        targetPinyin = "Fúwùyuán qǐngbāngmáng duōná yìbǎ gānjìngde sháozi",
        wordChips = listOf("勺子:sháozi", "干净的:gānjìngde", "多拿:duōná", "请帮忙:qǐngbāngmáng", "一把:yìbǎ", "服务员:Fúwùyuán"),
        correctAnswer = "服务员,请帮忙,多拿,一把,干净的,勺子",
        audioToSpeak = "服务员请帮忙多拿一把干净的勺子。"
    )
)
