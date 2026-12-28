package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 2: Tinggi Badan, Rambut & Wajah
 * Kosakata: 身高 (shēngāo), 头发 (tóufa), 脸 (liǎn)
 */

val bab32Stage2Part1Exercises = listOf(
    Exercise(
        id = "u32_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身高",
        targetPinyin = "shēngāo",
        targetTranslation = "tinggi badan",
        correctAnswer = "tinggi badan",
        audioToSpeak = "身高",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_p1_1", "tinggi badan", "", R.drawable.art_edu_study, true),
            PictureOption("u32_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        targetTranslation = "rambut",
        correctAnswer = "rambut",
        audioToSpeak = "头发",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_p2_1", "rambut", "", R.drawable.art_tour_travel, true),
            PictureOption("u32_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p1_q3_1", "身高", "shēngāo", "tinggi badan"),
            MatchPairItem("u32_s2_p1_q3_2", "头发", "tóufa", "rambut"),
            MatchPairItem("u32_s2_p1_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s2_p1_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi badan",
        sentenceWithBlank = "身高 (________)",
        targetHanzi = "身高",
        targetPinyin = "shēngāo",
        correctAnswer = "shengao",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "o", "i", "u", "b", "d", "j"),
        audioToSpeak = "身高"
    ),
    Exercise(
        id = "u32_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rambut",
        sentenceWithBlank = "头发 (________)",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        correctAnswer = "toufa",
        keyboardKeys = listOf("t", "o", "u", "f", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "头发"
    ),
    Exercise(
        id = "u32_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 身高 一米 八",
        targetPinyin = "Tā shēngāo yìmǐ bā",
        targetTranslation = "Tinggi badannya satu meter delapan puluh.",
        options = listOf(
            "Tinggi badannya satu meter delapan puluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tinggi badannya satu meter delapan puluh.",
        audioToSpeak = "他身高一米八。"
    ),
    Exercise(
        id = "u32_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "洗 完 脸 很 清爽",
        targetPinyin = "Xǐ wán liǎn hěn qīngshuǎng",
        targetTranslation = "Setelah cuci muka terasa sangat segar.",
        options = listOf(
            "Setelah cuci muka terasa sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah cuci muka terasa sangat segar.",
        audioToSpeak = "洗完脸很清爽。"
    ),
    Exercise(
        id = "u32_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 身高 一米 八",
        targetPinyin = "Tā shēngāo yìmǐ bā",
        targetTranslation = "Tinggi badannya satu meter delapan puluh.",
        sentenceWithBlank = "Tinggi badannya satu meter delapan puluh. (arti 身高 = ________)",
        options = listOf("tinggi badan", "pendek (tinggi)", "gemuk", "kurus"),
        correctAnswer = "tinggi badan",
        audioToSpeak = "他身高一米八。"
    ),
    Exercise(
        id = "u32_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tinggi badannya satu meter delapan puluh.",
        targetHanzi = "他 身高 一米 八",
        targetPinyin = "Tā shēngāo yìmǐ bā",
        wordChips = listOf("他:Tā", "身高:shēngāo", "一米:yìmǐ", "八:bā"),
        correctAnswer = "他,身高,一米,八",
        illustrationRes = 0,
        audioToSpeak = "他身高一米八。"
    ),
    Exercise(
        id = "u32_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah cuci muka terasa sangat segar.",
        targetHanzi = "洗 完 脸 很 清爽",
        targetPinyin = "Xǐ wán liǎn hěn qīngshuǎng",
        wordChips = listOf("洗:Xǐ", "完:wán", "脸:liǎn", "很:hěn", "清爽:qīngshuǎng"),
        correctAnswer = "洗,完,脸,很,清爽",
        audioToSpeak = "洗完脸很清爽。"
    )
)

val bab32Stage2Part2Exercises = listOf(
    Exercise(
        id = "u32_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        targetTranslation = "rambut",
        correctAnswer = "rambut",
        audioToSpeak = "头发",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_p1_1", "rambut", "", R.drawable.art_two_friends, true),
            PictureOption("u32_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脸",
        targetPinyin = "liǎn",
        targetTranslation = "wajah",
        correctAnswer = "wajah",
        audioToSpeak = "脸",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_p2_1", "wajah", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u32_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u32_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u32_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u32_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p2_q3_1", "头发", "tóufa", "rambut"),
            MatchPairItem("u32_s2_p2_q3_2", "脸", "liǎn", "wajah"),
            MatchPairItem("u32_s2_p2_q3_3", "矮", "ǎi", "pendek (tinggi)"),
            MatchPairItem("u32_s2_p2_q3_4", "胖", "pàng", "gemuk")
        )
    ),
    Exercise(
        id = "u32_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rambut",
        sentenceWithBlank = "头发 (________)",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        correctAnswer = "toufa",
        keyboardKeys = listOf("t", "o", "u", "f", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "头发"
    ),
    Exercise(
        id = "u32_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wajah",
        sentenceWithBlank = "脸 (________)",
        targetHanzi = "脸",
        targetPinyin = "liǎn",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "脸"
    ),
    Exercise(
        id = "u32_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐的长 头发 又黑 又亮 非常 漂亮",
        targetPinyin = "Jiějiedecháng tóufa yòuhēi yòuliàng fēicháng piàoliang",
        targetTranslation = "Rambut panjang kakak hitam berkilau dan sangat indah.",
        options = listOf(
            "Rambut panjang kakak hitam berkilau dan sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rambut panjang kakak hitam berkilau dan sangat indah.",
        audioToSpeak = "姐姐的长头发又黑又亮非常漂亮。"
    ),
    Exercise(
        id = "u32_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 起来用 温水洗脸 精神 马上 就好了",
        targetPinyin = "Zǎoshang qǐláiyòng wēnshuǐxǐliǎn jīngshen mǎshàng jiùhǎole",
        targetTranslation = "Bangun pagi cuci muka dengan air hangat langsung terasa segar.",
        options = listOf(
            "Bangun pagi cuci muka dengan air hangat langsung terasa segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bangun pagi cuci muka dengan air hangat langsung terasa segar.",
        audioToSpeak = "早上起来用温水洗脸精神马上就好了。"
    ),
    Exercise(
        id = "u32_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐的长 头发 又黑 又亮 非常 漂亮",
        targetPinyin = "Jiějiedecháng tóufa yòuhēi yòuliàng fēicháng piàoliang",
        targetTranslation = "Rambut panjang kakak hitam berkilau dan sangat indah.",
        sentenceWithBlank = "Rambut panjang kakak hitam berkilau dan sangat indah. (arti 头发 = ________)",
        options = listOf("rambut", "pendek (tinggi)", "gemuk", "kurus"),
        correctAnswer = "rambut",
        audioToSpeak = "姐姐的长头发又黑又亮非常漂亮。"
    ),
    Exercise(
        id = "u32_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rambut panjang kakak hitam berkilau dan sangat indah.",
        targetHanzi = "姐姐的长 头发 又黑 又亮 非常 漂亮",
        targetPinyin = "Jiějiedecháng tóufa yòuhēi yòuliàng fēicháng piàoliang",
        wordChips = listOf("姐姐的长:Jiějiedecháng", "头发:tóufa", "又黑:yòuhēi", "又亮:yòuliàng", "非常:fēicháng", "漂亮:piàoliang"),
        correctAnswer = "姐姐的长,头发,又黑,又亮,非常,漂亮",
        illustrationRes = 0,
        audioToSpeak = "姐姐的长头发又黑又亮非常漂亮。"
    ),
    Exercise(
        id = "u32_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bangun pagi cuci muka dengan air hangat langsung terasa segar.",
        targetHanzi = "早上 起来用 温水洗脸 精神 马上 就好了",
        targetPinyin = "Zǎoshang qǐláiyòng wēnshuǐxǐliǎn jīngshen mǎshàng jiùhǎole",
        wordChips = listOf("早上:Zǎoshang", "起来用:qǐláiyòng", "温水洗脸:wēnshuǐxǐliǎn", "精神:jīngshen", "马上:mǎshàng", "就好了:jiùhǎole"),
        correctAnswer = "早上,起来用,温水洗脸,精神,马上,就好了",
        audioToSpeak = "早上起来用温水洗脸精神马上就好了。"
    )
)
