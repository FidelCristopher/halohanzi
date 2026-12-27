package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 21 - Stage 2: Masuk ke Sana & Keluar
 * Kosakata: 进去 (jìnqù), 出 (chū)
 */

val bab21Stage2Part1Exercises = listOf(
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
            PictureOption("u21_s2_p1_p1_1", "masuk ke sana", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u21_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u21_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u21_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u21_s2_p1_p2_1", "keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u21_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u21_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Yuk kita masuk ke sana melihat-lihat. (arti 进去 = ________)",
        options = listOf("masuk ke sana", "masuk", "masuk ke sini", "keluar"),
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
        wordChips = listOf("我们:Wǒmen", "一起:yìqǐ", "进去:jìnqù", "看看:kànkan"),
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
        wordChips = listOf("太阳:Tàiyáng", "从:cóng", "东边:dōngbiān", "出:chū", "来:lái"),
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
            PictureOption("u21_s2_p2_p1_1", "masuk ke sana", "", R.drawable.art_edu_study, true),
            PictureOption("u21_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u21_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u21_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u21_s2_p2_p2_1", "keluar", "", R.drawable.art_pos_out, true),
            PictureOption("u21_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u21_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u21_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Di dalam sedang rapat, sekarang kurang tepat masuk ke sana. (arti 进去 = ________)",
        options = listOf("masuk ke sana", "masuk", "masuk ke sini", "keluar"),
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
        wordChips = listOf("里面:Lǐmiàn", "正在:zhèngzài", "开会:kāihuì", "现在:xiànzài", "不方便:bùfāngbiàn", "进去:jìnqù"),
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
        wordChips = listOf("出:Chū", "地铁站:dìtiězhàn", "后往:hòuwǎng", "右走:yòuzǒu", "就到:jiùdào", "了:le"),
        correctAnswer = "出,地铁站,后往,右走,就到,了",
        audioToSpeak = "出地铁站后往右走就到了。"
    )
)
