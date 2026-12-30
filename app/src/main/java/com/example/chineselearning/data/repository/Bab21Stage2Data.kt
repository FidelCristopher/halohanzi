package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 2: Masuk ke Sana & Keluar
 * Kosakata: 进去 (jìnqù), 出 (chū)
 */

val bab21Stage2Part1Exercises = listOf(
    Exercise(
        id = "u21_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起进去看看",
        targetPinyin = "Wǒmen yìqǐ jìnqù kànkan",
        targetTranslation = "Yuk kita masuk ke sana melihat-lihat.",
        dialogueSpeakerText = "太阳从东边出来",
        dialogueSpeakerPinyin = "Tàiyáng cóng dōngbiān chū lái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看看:kànkan", "我们:Wǒmen", "进去:jìnqù", "一起:yìqǐ"),
        correctAnswer = "我们,一起,进去,看看",
        audioToSpeak = "我们一起进去看看。"
    ),
    Exercise(
        id = "u21_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太阳从东边出来",
        targetPinyin = "Tàiyáng cóng dōngbiān chū lái",
        targetTranslation = "Matahari terbit dari sebelah timur.",
        dialogueSpeakerText = "我们一起进去看看",
        dialogueSpeakerPinyin = "Wǒmen yìqǐ jìnqù kànkan",
        dialogueBlankIsFirst = false,
        wordChips = listOf("太阳:Tàiyáng", "东边:dōngbiān", "出:chū", "从:cóng", "来:lái"),
        correctAnswer = "太阳,从,东边,出,来",
        audioToSpeak = "太阳从东边出来。"
    ),
    Exercise(
        id = "u21_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起进去看看",
        targetPinyin = "Wǒmen yìqǐ jìnqù kànkan",
        targetTranslation = "Yuk kita masuk ke sana melihat-lihat.",
        sentenceWithBlank = "____ 一起 进去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "看看:kànkan", "进去:jìnqù", "一起:yìqǐ"),
        correctAnswer = "我们,看看",
        audioToSpeak = "我们一起进去看看。"
    ),
    Exercise(
        id = "u21_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太阳从东边出来",
        targetPinyin = "Tàiyáng cóng dōngbiān chū lái",
        targetTranslation = "Matahari terbit dari sebelah timur.",
        sentenceWithBlank = "____ 从 东边 出 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太阳:Tàiyáng", "来:lái", "东边:dōngbiān", "出:chū"),
        correctAnswer = "太阳,来",
        audioToSpeak = "太阳从东边出来。"
    ),
    Exercise(
        id = "u21_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进去",
        targetPinyin = "jìnqù",
        targetTranslation = "masuk ke sana",
        correctAnswer = "masuk ke sana",
        audioToSpeak = "进去",
        pictureOptions = listOf(
            PictureOption("u21_s2_p1_p1_1", "masuk ke sana", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s2_p1_p1_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u21_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u21_s2_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u21_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出",
        targetPinyin = "chū",
        targetTranslation = "keluar",
        correctAnswer = "keluar",
        audioToSpeak = "出",
        pictureOptions = listOf(
            PictureOption("u21_s2_p1_p2_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u21_s2_p1_p2_1", "keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u21_s2_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u21_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u21_s2_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u21_s2_p1_q3_pc1_opt3", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s2_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u21_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s2_p1_q3_pc2_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u21_s2_p1_q3_pc2_opt4", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s2_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u21_s2_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u21_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s2_p1_q3_1", "进去", "jìnqù", "masuk ke sana"),
            MatchPairItem("u21_s2_p1_q3_2", "出", "chū", "keluar"),
            MatchPairItem("u21_s2_p1_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s2_p1_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk ke sana",
        sentenceWithBlank = "进去 (________)",
        targetHanzi = "进去",
        targetPinyin = "jìnqù",
        correctAnswer = "jinqu",
        keyboardKeys = listOf("j", "i", "n", "q", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "进去"
    ),
    Exercise(
        id = "u21_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar",
        sentenceWithBlank = "出 (________)",
        targetHanzi = "出",
        targetPinyin = "chū",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "出"
    ),
    Exercise(
        id = "u21_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 进去 看看",
        targetPinyin = "Wǒmen yìqǐ jìnqù kànkan",
        targetTranslation = "Yuk kita masuk ke sana melihat-lihat.",
        options = listOf(
            "Yuk kita masuk ke sana melihat-lihat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Yuk kita masuk ke sana melihat-lihat.",
        audioToSpeak = "我们一起进去看看。"
    ),
    Exercise(
        id = "u21_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 从 东边 出 来",
        targetPinyin = "Tàiyáng cóng dōngbiān chū lái",
        targetTranslation = "Matahari terbit dari sebelah timur.",
        options = listOf(
            "Matahari terbit dari sebelah timur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Matahari terbit dari sebelah timur.",
        audioToSpeak = "太阳从东边出来。"
    ),
    Exercise(
        id = "u21_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 一起 进去 看看",
        targetPinyin = "Wǒmen yìqǐ jìnqù kànkan",
        targetTranslation = "Yuk kita masuk ke sana melihat-lihat.",
        sentenceWithBlank = "Yuk kita ________ melihat-lihat.",
        options = listOf("masuk ke sana", "masuk ke sini", "masuk", "keluar"),
        correctAnswer = "masuk ke sana",
        audioToSpeak = "我们一起进去看看。"
    ),
    Exercise(
        id = "u21_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Yuk kita masuk ke sana melihat-lihat.",
        targetHanzi = "我们 一起 进去 看看",
        targetPinyin = "Wǒmen yìqǐ jìnqù kànkan",
        wordChips = listOf("看看:kànkan", "我们:Wǒmen", "进去:jìnqù", "一起:yìqǐ"),
        correctAnswer = "我们,一起,进去,看看",
        illustrationRes = 0,
        audioToSpeak = "我们一起进去看看。"
    ),
    Exercise(
        id = "u21_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Matahari terbit dari sebelah timur.",
        targetHanzi = "太阳 从 东边 出 来",
        targetPinyin = "Tàiyáng cóng dōngbiān chū lái",
        wordChips = listOf("太阳:Tàiyáng", "东边:dōngbiān", "出:chū", "从:cóng", "来:lái"),
        correctAnswer = "太阳,从,东边,出,来",
        audioToSpeak = "太阳从东边出来。"
    )
)

val bab21Stage2Part2Exercises = listOf(
    Exercise(
        id = "u21_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进去",
        targetPinyin = "jìnqù",
        targetTranslation = "masuk ke sana",
        correctAnswer = "masuk ke sana",
        audioToSpeak = "进去",
        pictureOptions = listOf(
            PictureOption("u21_s2_p2_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u21_s2_p2_p1_1", "masuk ke sana", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s2_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u21_s2_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u21_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出",
        targetPinyin = "chū",
        targetTranslation = "keluar",
        correctAnswer = "keluar",
        audioToSpeak = "出",
        pictureOptions = listOf(
            PictureOption("u21_s2_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u21_s2_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u21_s2_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u21_s2_p2_p2_1", "keluar", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u21_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进",
        targetPinyin = "jìn",
        targetTranslation = "masuk",
        correctAnswer = "masuk",
        audioToSpeak = "进",
        pictureOptions = listOf(
            PictureOption("u21_s2_p2_q3_pc1_opt4", "masuk", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u21_s2_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u21_s2_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u21_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进来",
        targetPinyin = "jìnlái",
        targetTranslation = "masuk ke sini",
        correctAnswer = "masuk ke sini",
        audioToSpeak = "进来",
        pictureOptions = listOf(
            PictureOption("u21_s2_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u21_s2_p2_q3_pc2_opt1", "masuk ke sini", "", R.drawable.art_pos_in, true),
            PictureOption("u21_s2_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u21_s2_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u21_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u21_s2_p2_q3_1", "进去", "jìnqù", "masuk ke sana"),
            MatchPairItem("u21_s2_p2_q3_2", "出", "chū", "keluar"),
            MatchPairItem("u21_s2_p2_q3_3", "进", "jìn", "masuk"),
            MatchPairItem("u21_s2_p2_q3_4", "进来", "jìnlái", "masuk ke sini")
        )
    ),
    Exercise(
        id = "u21_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masuk ke sana",
        sentenceWithBlank = "进去 (________)",
        targetHanzi = "进去",
        targetPinyin = "jìnqù",
        correctAnswer = "jinqu",
        keyboardKeys = listOf("j", "i", "n", "q", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "进去"
    ),
    Exercise(
        id = "u21_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar",
        sentenceWithBlank = "出 (________)",
        targetHanzi = "出",
        targetPinyin = "chū",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "出"
    ),
    Exercise(
        id = "u21_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "里面 正在 开会 现在 不方便 进去",
        targetPinyin = "Lǐmiàn zhèngzài kāihuì xiànzài bùfāngbiàn jìnqù",
        targetTranslation = "Di dalam sedang rapat, sekarang kurang tepat masuk ke sana.",
        options = listOf(
            "Di dalam sedang rapat, sekarang kurang tepat masuk ke sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam sedang rapat, sekarang kurang tepat masuk ke sana.",
        audioToSpeak = "里面正在开会现在不方便进去。"
    ),
    Exercise(
        id = "u21_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出 地铁站 后往 右走 就到 了",
        targetPinyin = "Chū dìtiězhàn hòuwǎng yòuzǒu jiùdào le",
        targetTranslation = "Setelah keluar stasiun MRT belok kanan langsung sampai.",
        options = listOf(
            "Setelah keluar stasiun MRT belok kanan langsung sampai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah keluar stasiun MRT belok kanan langsung sampai.",
        audioToSpeak = "出地铁站后往右走就到了。"
    ),
    Exercise(
        id = "u21_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "里面 正在 开会 现在 不方便 进去",
        targetPinyin = "Lǐmiàn zhèngzài kāihuì xiànzài bùfāngbiàn jìnqù",
        targetTranslation = "Di dalam sedang rapat, sekarang kurang tepat masuk ke sana.",
        sentenceWithBlank = "Di dalam sedang rapat, sekarang kurang tepat ________.",
        options = listOf("masuk ke sana", "masuk ke sini", "keluar", "masuk"),
        correctAnswer = "masuk ke sana",
        audioToSpeak = "里面正在开会现在不方便进去。"
    ),
    Exercise(
        id = "u21_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam sedang rapat, sekarang kurang tepat masuk ke sana.",
        targetHanzi = "里面 正在 开会 现在 不方便 进去",
        targetPinyin = "Lǐmiàn zhèngzài kāihuì xiànzài bùfāngbiàn jìnqù",
        wordChips = listOf("里面:Lǐmiàn", "开会:kāihuì", "不方便:bùfāngbiàn", "进去:jìnqù", "正在:zhèngzài", "现在:xiànzài"),
        correctAnswer = "里面,正在,开会,现在,不方便,进去",
        illustrationRes = 0,
        audioToSpeak = "里面正在开会现在不方便进去。"
    ),
    Exercise(
        id = "u21_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah keluar stasiun MRT belok kanan langsung sampai.",
        targetHanzi = "出 地铁站 后往 右走 就到 了",
        targetPinyin = "Chū dìtiězhàn hòuwǎng yòuzǒu jiùdào le",
        wordChips = listOf("就到:jiùdào", "出:Chū", "地铁站:dìtiězhàn", "后往:hòuwǎng", "右走:yòuzǒu", "了:le"),
        correctAnswer = "出,地铁站,后往,右走,就到,了",
        audioToSpeak = "出地铁站后往右走就到了。"
    )
)
