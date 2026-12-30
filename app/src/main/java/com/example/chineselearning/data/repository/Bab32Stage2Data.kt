package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 32 - Stage 2: Tinggi Badan, Rambut & Wajah
 * Kosakata: 身高 (shēngāo), 头发 (tóufa), 脸 (liǎn)
 */

val bab32Stage2Part1Exercises = listOf(
    Exercise(
        id = "u32_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他身高一米八",
        targetPinyin = "Tā shēngāo yìmǐ bā",
        targetTranslation = "Tinggi badannya satu meter delapan puluh.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("八:bā", "一米:yìmǐ", "身高:shēngāo", "他:Tā"),
        correctAnswer = "他,身高,一米,八",
        audioToSpeak = "他身高一米八。"
    ),
    Exercise(
        id = "u32_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "洗完脸很清爽",
        targetPinyin = "Xǐ wán liǎn hěn qīngshuǎng",
        targetTranslation = "Setelah cuci muka terasa sangat segar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("清爽:qīngshuǎng", "脸:liǎn", "完:wán", "洗:Xǐ", "很:hěn"),
        correctAnswer = "洗,完,脸,很,清爽",
        audioToSpeak = "洗完脸很清爽。"
    ),
    Exercise(
        id = "u32_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他身高一米八",
        targetPinyin = "Tā shēngāo yìmǐ bā",
        targetTranslation = "Tinggi badannya satu meter delapan puluh.",
        sentenceWithBlank = "____ 身高 一米 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "八:bā", "一米:yìmǐ", "身高:shēngāo"),
        correctAnswer = "他,八",
        audioToSpeak = "他身高一米八。"
    ),
    Exercise(
        id = "u32_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "洗完脸很清爽",
        targetPinyin = "Xǐ wán liǎn hěn qīngshuǎng",
        targetTranslation = "Setelah cuci muka terasa sangat segar.",
        sentenceWithBlank = "____ 完 脸 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("洗:Xǐ", "清爽:qīngshuǎng", "脸:liǎn", "完:wán"),
        correctAnswer = "洗,清爽",
        audioToSpeak = "洗完脸很清爽。"
    ),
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
            PictureOption("u32_s2_p1_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u32_s2_p1_p1_1", "tinggi badan", "", R.drawable.art_body_height, true),
            PictureOption("u32_s2_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u32_s2_p1_p1_3", "meja", "", R.drawable.art_fam_table, false)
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
            PictureOption("u32_s2_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u32_s2_p1_p2_1", "rambut", "", R.drawable.art_body_hair, true),
            PictureOption("u32_s2_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u32_s2_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u32_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u32_s2_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u32_s2_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u32_s2_p1_q3_pc1_opt4", "pendek (tinggi)", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u32_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u32_s2_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u32_s2_p1_q3_pc2_opt4", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s2_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false)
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
        sentenceWithBlank = "________nya satu meter delapan puluh.",
        options = listOf("kurus", "tinggi badan", "pendek (tinggi)", "gemuk"),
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
        wordChips = listOf("八:bā", "一米:yìmǐ", "身高:shēngāo", "他:Tā"),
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
        wordChips = listOf("清爽:qīngshuǎng", "脸:liǎn", "完:wán", "洗:Xǐ", "很:hěn"),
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
            PictureOption("u32_s2_p2_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u32_s2_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u32_s2_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u32_s2_p2_p1_1", "rambut", "", R.drawable.art_body_hair, true)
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
            PictureOption("u32_s2_p2_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u32_s2_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u32_s2_p2_p2_1", "wajah", "", R.drawable.art_body_face, true),
            PictureOption("u32_s2_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u32_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek (tinggi)",
        correctAnswer = "pendek (tinggi)",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u32_s2_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u32_s2_p2_q3_pc1_opt2", "pendek (tinggi)", "", R.drawable.art_body_height, true),
            PictureOption("u32_s2_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u32_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u32_s2_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u32_s2_p2_q3_pc2_opt2", "gemuk", "", R.drawable.art_body_height, true),
            PictureOption("u32_s2_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false)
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
        sentenceWithBlank = "________ panjang kakak hitam berkilau dan sangat indah.",
        options = listOf("gemuk", "pendek (tinggi)", "kurus", "rambut"),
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
        wordChips = listOf("头发:tóufa", "姐姐的长:Jiějiedecháng", "漂亮:piàoliang", "又黑:yòuhēi", "非常:fēicháng", "又亮:yòuliàng"),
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
        wordChips = listOf("精神:jīngshen", "温水洗脸:wēnshuǐxǐliǎn", "早上:Zǎoshang", "就好了:jiùhǎole", "马上:mǎshàng", "起来用:qǐláiyòng"),
        correctAnswer = "早上,起来用,温水洗脸,精神,马上,就好了",
        audioToSpeak = "早上起来用温水洗脸精神马上就好了。"
    )
)
