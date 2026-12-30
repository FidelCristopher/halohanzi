package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 22 - Stage 6: Jauh & Dekat
 * Kosakata: 远 (yuǎn), 近 (jìn)
 */

val bab22Stage6Part1Exercises = listOf(
    Exercise(
        id = "u22_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "机场离市中心有点儿远",
        targetPinyin = "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn",
        targetTranslation = "Bandara agak jauh dari pusat kota.",
        dialogueSpeakerText = "超市就在附近很近",
        dialogueSpeakerPinyin = "Chāoshì jiùzài fùjìn hěn jìn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有点儿:yǒudiǎnr", "远:yuǎn", "机场:Jīchǎng", "市中心:shìzhōngxīn", "离:lí"),
        correctAnswer = "机场,离,市中心,有点儿,远",
        audioToSpeak = "机场离市中心有点儿远。"
    ),
    Exercise(
        id = "u22_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "超市就在附近很近",
        targetPinyin = "Chāoshì jiùzài fùjìn hěn jìn",
        targetTranslation = "Supermarket tepat di sekitar sini, sangat dekat.",
        dialogueSpeakerText = "机场离市中心有点儿远",
        dialogueSpeakerPinyin = "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "超市:Chāoshì", "近:jìn", "就在:jiùzài", "附近:fùjìn"),
        correctAnswer = "超市,就在,附近,很,近",
        audioToSpeak = "超市就在附近很近。"
    ),
    Exercise(
        id = "u22_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "机场离市中心有点儿远",
        targetPinyin = "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn",
        targetTranslation = "Bandara agak jauh dari pusat kota.",
        sentenceWithBlank = "____ 离 市中心 有点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("机场:Jīchǎng", "远:yuǎn", "有点儿:yǒudiǎnr", "市中心:shìzhōngxīn"),
        correctAnswer = "机场,远",
        audioToSpeak = "机场离市中心有点儿远。"
    ),
    Exercise(
        id = "u22_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "超市就在附近很近",
        targetPinyin = "Chāoshì jiùzài fùjìn hěn jìn",
        targetTranslation = "Supermarket tepat di sekitar sini, sangat dekat.",
        sentenceWithBlank = "____ 就在 附近 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("超市:Chāoshì", "近:jìn", "很:hěn", "就在:jiùzài"),
        correctAnswer = "超市,近",
        audioToSpeak = "超市就在附近很近。"
    ),
    Exercise(
        id = "u22_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远",
        targetPinyin = "yuǎn",
        targetTranslation = "jauh",
        correctAnswer = "jauh",
        audioToSpeak = "远",
        pictureOptions = listOf(
            PictureOption("u22_s6_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u22_s6_p1_p1_1", "jauh", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u22_s6_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u22_s6_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u22_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近",
        targetPinyin = "jìn",
        targetTranslation = "dekat",
        correctAnswer = "dekat",
        audioToSpeak = "近",
        pictureOptions = listOf(
            PictureOption("u22_s6_p1_p2_1", "dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u22_s6_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u22_s6_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u22_s6_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u22_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s6_p1_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s6_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u22_s6_p1_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u22_s6_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u22_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s6_p1_q3_pc2_opt4", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s6_p1_q3_pc2_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u22_s6_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u22_s6_p1_q3_pc2_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u22_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s6_p1_q3_1", "远", "yuǎn", "jauh"),
            MatchPairItem("u22_s6_p1_q3_2", "近", "jìn", "dekat"),
            MatchPairItem("u22_s6_p1_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s6_p1_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jauh",
        sentenceWithBlank = "远 (________)",
        targetHanzi = "远",
        targetPinyin = "yuǎn",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "远"
    ),
    Exercise(
        id = "u22_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dekat",
        sentenceWithBlank = "近 (________)",
        targetHanzi = "近",
        targetPinyin = "jìn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "近"
    ),
    Exercise(
        id = "u22_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "机场 离 市中心 有点儿 远",
        targetPinyin = "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn",
        targetTranslation = "Bandara agak jauh dari pusat kota.",
        options = listOf(
            "Bandara agak jauh dari pusat kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bandara agak jauh dari pusat kota.",
        audioToSpeak = "机场离市中心有点儿远。"
    ),
    Exercise(
        id = "u22_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "超市 就在 附近 很 近",
        targetPinyin = "Chāoshì jiùzài fùjìn hěn jìn",
        targetTranslation = "Supermarket tepat di sekitar sini, sangat dekat.",
        options = listOf(
            "Supermarket tepat di sekitar sini, sangat dekat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Supermarket tepat di sekitar sini, sangat dekat.",
        audioToSpeak = "超市就在附近很近。"
    ),
    Exercise(
        id = "u22_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "机场 离 市中心 有点儿 远",
        targetPinyin = "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn",
        targetTranslation = "Bandara agak jauh dari pusat kota.",
        sentenceWithBlank = "Bandara agak ________ dari pusat kota.",
        options = listOf("jauh", "kereta bawah tanah", "bus kota", "halte"),
        correctAnswer = "jauh",
        audioToSpeak = "机场离市中心有点儿远。"
    ),
    Exercise(
        id = "u22_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bandara agak jauh dari pusat kota.",
        targetHanzi = "机场 离 市中心 有点儿 远",
        targetPinyin = "Jīchǎng lí shìzhōngxīn yǒudiǎnr yuǎn",
        wordChips = listOf("有点儿:yǒudiǎnr", "远:yuǎn", "机场:Jīchǎng", "市中心:shìzhōngxīn", "离:lí"),
        correctAnswer = "机场,离,市中心,有点儿,远",
        illustrationRes = 0,
        audioToSpeak = "机场离市中心有点儿远。"
    ),
    Exercise(
        id = "u22_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Supermarket tepat di sekitar sini, sangat dekat.",
        targetHanzi = "超市 就在 附近 很 近",
        targetPinyin = "Chāoshì jiùzài fùjìn hěn jìn",
        wordChips = listOf("很:hěn", "超市:Chāoshì", "近:jìn", "就在:jiùzài", "附近:fùjìn"),
        correctAnswer = "超市,就在,附近,很,近",
        audioToSpeak = "超市就在附近很近。"
    )
)

val bab22Stage6Part2Exercises = listOf(
    Exercise(
        id = "u22_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远",
        targetPinyin = "yuǎn",
        targetTranslation = "jauh",
        correctAnswer = "jauh",
        audioToSpeak = "远",
        pictureOptions = listOf(
            PictureOption("u22_s6_p2_p1_1", "jauh", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u22_s6_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u22_s6_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u22_s6_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u22_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近",
        targetPinyin = "jìn",
        targetTranslation = "dekat",
        correctAnswer = "dekat",
        audioToSpeak = "近",
        pictureOptions = listOf(
            PictureOption("u22_s6_p2_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u22_s6_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u22_s6_p2_p2_1", "dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u22_s6_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u22_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公交车",
        targetPinyin = "gōngjiāochē",
        targetTranslation = "bus kota",
        correctAnswer = "bus kota",
        audioToSpeak = "公交车",
        pictureOptions = listOf(
            PictureOption("u22_s6_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u22_s6_p2_q3_pc1_opt1", "bus kota", "", R.drawable.art_city_plaza, true),
            PictureOption("u22_s6_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u22_s6_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u22_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地铁",
        targetPinyin = "dìtiě",
        targetTranslation = "kereta bawah tanah / MRT",
        correctAnswer = "kereta bawah tanah / MRT",
        audioToSpeak = "地铁",
        pictureOptions = listOf(
            PictureOption("u22_s6_p2_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u22_s6_p2_q3_pc2_opt3", "kereta bawah tanah / MRT", "", R.drawable.art_city_village, true),
            PictureOption("u22_s6_p2_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u22_s6_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u22_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u22_s6_p2_q3_1", "远", "yuǎn", "jauh"),
            MatchPairItem("u22_s6_p2_q3_2", "近", "jìn", "dekat"),
            MatchPairItem("u22_s6_p2_q3_3", "公交车", "gōngjiāochē", "bus kota"),
            MatchPairItem("u22_s6_p2_q3_4", "地铁", "dìtiě", "kereta bawah tanah / MRT")
        )
    ),
    Exercise(
        id = "u22_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jauh",
        sentenceWithBlank = "远 (________)",
        targetHanzi = "远",
        targetPinyin = "yuǎn",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "远"
    ),
    Exercise(
        id = "u22_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dekat",
        sentenceWithBlank = "近 (________)",
        targetHanzi = "近",
        targetPinyin = "jìn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "近"
    ),
    Exercise(
        id = "u22_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 新家 有点儿 远但是 交通很 方便",
        targetPinyin = "Suīrán xīnjiā yǒudiǎnr yuǎndànshì jiāotōnghěn fāngbiàn",
        targetTranslation = "Meski rumah baru agak jauh, transportasinya sangat praktis.",
        options = listOf(
            "Meski rumah baru agak jauh, transportasinya sangat praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski rumah baru agak jauh, transportasinya sangat praktis.",
        audioToSpeak = "虽然新家有点儿远但是交通很方便。"
    ),
    Exercise(
        id = "u22_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐地铁 比坐 公交车 感觉 近多 了",
        targetPinyin = "Zuòdìtiě bǐzuò gōngjiāochē gǎnjué jìnduō le",
        targetTranslation = "Naik MRT terasa jauh lebih dekat daripada naik bus.",
        options = listOf(
            "Naik MRT terasa jauh lebih dekat daripada naik bus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Naik MRT terasa jauh lebih dekat daripada naik bus.",
        audioToSpeak = "坐地铁比坐公交车感觉近多了。"
    ),
    Exercise(
        id = "u22_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "虽然 新家 有点儿 远但是 交通很 方便",
        targetPinyin = "Suīrán xīnjiā yǒudiǎnr yuǎndànshì jiāotōnghěn fāngbiàn",
        targetTranslation = "Meski rumah baru agak jauh, transportasinya sangat praktis.",
        sentenceWithBlank = "Meski rumah baru agak ________, transportasinya sangat praktis.",
        options = listOf("bus kota", "halte", "jauh", "kereta bawah tanah"),
        correctAnswer = "jauh",
        audioToSpeak = "虽然新家有点儿远但是交通很方便。"
    ),
    Exercise(
        id = "u22_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meski rumah baru agak jauh, transportasinya sangat praktis.",
        targetHanzi = "虽然 新家 有点儿 远但是 交通很 方便",
        targetPinyin = "Suīrán xīnjiā yǒudiǎnr yuǎndànshì jiāotōnghěn fāngbiàn",
        wordChips = listOf("交通很:jiāotōnghěn", "有点儿:yǒudiǎnr", "虽然:Suīrán", "方便:fāngbiàn", "远但是:yuǎndànshì", "新家:xīnjiā"),
        correctAnswer = "虽然,新家,有点儿,远但是,交通很,方便",
        illustrationRes = 0,
        audioToSpeak = "虽然新家有点儿远但是交通很方便。"
    ),
    Exercise(
        id = "u22_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Naik MRT terasa jauh lebih dekat daripada naik bus.",
        targetHanzi = "坐地铁 比坐 公交车 感觉 近多 了",
        targetPinyin = "Zuòdìtiě bǐzuò gōngjiāochē gǎnjué jìnduō le",
        wordChips = listOf("比坐:bǐzuò", "近多:jìnduō", "公交车:gōngjiāochē", "坐地铁:Zuòdìtiě", "感觉:gǎnjué", "了:le"),
        correctAnswer = "坐地铁,比坐,公交车,感觉,近多,了",
        audioToSpeak = "坐地铁比坐公交车感觉近多了。"
    )
)
