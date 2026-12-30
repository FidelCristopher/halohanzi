package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 41 - Stage 1: Bahasa, Kamus Bahasa & Satuan Kalimat
 * Kosakata: 语言 (yǔyán), 词典 (cídiǎn), 句 (jù)
 */

val bab41Stage1Part1Exercises = listOf(
    Exercise(
        id = "u41_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "语言是沟通的桥梁",
        targetPinyin = "Yǔyán shì gōutōng de qiáoliáng",
        targetTranslation = "Bahasa adalah jembatan komunikasi.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "沟通:gōutōng", "是:shì", "语言:Yǔyán", "桥梁:qiáoliáng"),
        correctAnswer = "语言,是,沟通,的,桥梁",
        audioToSpeak = "语言是沟通的桥梁。"
    ),
    Exercise(
        id = "u41_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这句话说得真好",
        targetPinyin = "Zhèjù huàshuō de zhēn hǎo",
        targetTranslation = "Kalimat ini diucapkan dengan sangat tepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好:hǎo", "话说:huàshuō", "真:zhēn", "得:de", "这句:Zhèjù"),
        correctAnswer = "这句,话说,得,真,好",
        audioToSpeak = "这句话说得真好。"
    ),
    Exercise(
        id = "u41_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "语言是沟通的桥梁",
        targetPinyin = "Yǔyán shì gōutōng de qiáoliáng",
        targetTranslation = "Bahasa adalah jembatan komunikasi.",
        sentenceWithBlank = "____ 是 沟通 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("语言:Yǔyán", "桥梁:qiáoliáng", "的:de", "沟通:gōutōng"),
        correctAnswer = "语言,桥梁",
        audioToSpeak = "语言是沟通的桥梁。"
    ),
    Exercise(
        id = "u41_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这句话说得真好",
        targetPinyin = "Zhèjù huàshuō de zhēn hǎo",
        targetTranslation = "Kalimat ini diucapkan dengan sangat tepat.",
        sentenceWithBlank = "____ 话说 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这句:Zhèjù", "好:hǎo", "话说:huàshuō", "真:zhēn"),
        correctAnswer = "这句,好",
        audioToSpeak = "这句话说得真好。"
    ),
    Exercise(
        id = "u41_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s1_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u41_s1_p1_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u41_s1_p1_p1_1", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s1_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u41_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s1_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u41_s1_p1_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u41_s1_p1_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u41_s1_p1_p2_1", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句",
        targetPinyin = "jù",
        targetTranslation = "kalimat (satuan)",
        correctAnswer = "kalimat (satuan)",
        audioToSpeak = "句",
        pictureOptions = listOf(
            PictureOption("u41_s1_p1_q3_pc1_opt3", "kalimat (satuan)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u41_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u41_s1_p1_q3_pc1_opt4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),
    Exercise(
        id = "u41_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        targetTranslation = "kalimat",
        correctAnswer = "kalimat",
        audioToSpeak = "句子",
        pictureOptions = listOf(
            PictureOption("u41_s1_p1_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u41_s1_p1_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u41_s1_p1_q3_pc2_opt3", "kalimat", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s1_p1_q3_pc2_opt2", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u41_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s1_p1_q3_1", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s1_p1_q3_2", "词典", "cídiǎn", "kamus bahasa"),
            MatchPairItem("u41_s1_p1_q3_3", "句", "jù", "kalimat (satuan)"),
            MatchPairItem("u41_s1_p1_q3_4", "句子", "jùzi", "kalimat")
        )
    ),
    Exercise(
        id = "u41_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahasa",
        sentenceWithBlank = "语言 (________)",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        correctAnswer = "yuyan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "语言"
    ),
    Exercise(
        id = "u41_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus bahasa",
        sentenceWithBlank = "词典 (________)",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        correctAnswer = "cidian",
        keyboardKeys = listOf("c", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "词典"
    ),
    Exercise(
        id = "u41_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "语言 是 沟通 的 桥梁",
        targetPinyin = "Yǔyán shì gōutōng de qiáoliáng",
        targetTranslation = "Bahasa adalah jembatan komunikasi.",
        options = listOf(
            "Bahasa adalah jembatan komunikasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahasa adalah jembatan komunikasi.",
        audioToSpeak = "语言是沟通的桥梁。"
    ),
    Exercise(
        id = "u41_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这句 话说 得 真 好",
        targetPinyin = "Zhèjù huàshuō de zhēn hǎo",
        targetTranslation = "Kalimat ini diucapkan dengan sangat tepat.",
        options = listOf(
            "Kalimat ini diucapkan dengan sangat tepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kalimat ini diucapkan dengan sangat tepat.",
        audioToSpeak = "这句话说得真好。"
    ),
    Exercise(
        id = "u41_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "语言 是 沟通 的 桥梁",
        targetPinyin = "Yǔyán shì gōutōng de qiáoliáng",
        targetTranslation = "Bahasa adalah jembatan komunikasi.",
        sentenceWithBlank = "________ adalah jembatan komunikasi.",
        options = listOf("bahasa", "kalimat", "kamus bahasa", "kalimat (satuan)"),
        correctAnswer = "bahasa",
        audioToSpeak = "语言是沟通的桥梁。"
    ),
    Exercise(
        id = "u41_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa adalah jembatan komunikasi.",
        targetHanzi = "语言 是 沟通 的 桥梁",
        targetPinyin = "Yǔyán shì gōutōng de qiáoliáng",
        wordChips = listOf("的:de", "沟通:gōutōng", "是:shì", "语言:Yǔyán", "桥梁:qiáoliáng"),
        correctAnswer = "语言,是,沟通,的,桥梁",
        illustrationRes = 0,
        audioToSpeak = "语言是沟通的桥梁。"
    ),
    Exercise(
        id = "u41_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kalimat ini diucapkan dengan sangat tepat.",
        targetHanzi = "这句 话说 得 真 好",
        targetPinyin = "Zhèjù huàshuō de zhēn hǎo",
        wordChips = listOf("好:hǎo", "话说:huàshuō", "真:zhēn", "得:de", "这句:Zhèjù"),
        correctAnswer = "这句,话说,得,真,好",
        audioToSpeak = "这句话说得真好。"
    )
)

val bab41Stage1Part2Exercises = listOf(
    Exercise(
        id = "u41_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        targetTranslation = "kamus bahasa",
        correctAnswer = "kamus bahasa",
        audioToSpeak = "词典",
        pictureOptions = listOf(
            PictureOption("u41_s1_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u41_s1_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u41_s1_p2_p1_1", "kamus bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s1_p2_p1_3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u41_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句",
        targetPinyin = "jù",
        targetTranslation = "kalimat (satuan)",
        correctAnswer = "kalimat (satuan)",
        audioToSpeak = "句",
        pictureOptions = listOf(
            PictureOption("u41_s1_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u41_s1_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u41_s1_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u41_s1_p2_p2_1", "kalimat (satuan)", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u41_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "语言",
        targetPinyin = "yǔyán",
        targetTranslation = "bahasa",
        correctAnswer = "bahasa",
        audioToSpeak = "语言",
        pictureOptions = listOf(
            PictureOption("u41_s1_p2_q3_pc1_opt3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u41_s1_p2_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u41_s1_p2_q3_pc1_opt4", "bahasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s1_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u41_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "句子",
        targetPinyin = "jùzi",
        targetTranslation = "kalimat",
        correctAnswer = "kalimat",
        audioToSpeak = "句子",
        pictureOptions = listOf(
            PictureOption("u41_s1_p2_q3_pc2_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u41_s1_p2_q3_pc2_opt3", "kalimat", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u41_s1_p2_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u41_s1_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u41_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s1_p2_q3_1", "词典", "cídiǎn", "kamus bahasa"),
            MatchPairItem("u41_s1_p2_q3_2", "句", "jù", "kalimat (satuan)"),
            MatchPairItem("u41_s1_p2_q3_3", "语言", "yǔyán", "bahasa"),
            MatchPairItem("u41_s1_p2_q3_4", "句子", "jùzi", "kalimat")
        )
    ),
    Exercise(
        id = "u41_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus bahasa",
        sentenceWithBlank = "词典 (________)",
        targetHanzi = "词典",
        targetPinyin = "cídiǎn",
        correctAnswer = "cidian",
        keyboardKeys = listOf("c", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "词典"
    ),
    Exercise(
        id = "u41_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalimat (satuan)",
        sentenceWithBlank = "句 (________)",
        targetHanzi = "句",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "句"
    ),
    Exercise(
        id = "u41_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机里装 一本电子 词典查 生词 方便 多了",
        targetPinyin = "Shǒujīlǐzhuāng yìběndiànzǐ cídiǎnchá shēngcí fāngbiàn duōle",
        targetTranslation = "Memasang kamus digital di ponsel membuat cari kosakata jauh lebih praktis.",
        options = listOf(
            "Memasang kamus digital di ponsel membuat cari kosakata jauh lebih praktis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Memasang kamus digital di ponsel membuat cari kosakata jauh lebih praktis.",
        audioToSpeak = "手机里装一本电子词典查生词方便多了。"
    ),
    Exercise(
        id = "u41_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多学一门 语言能让 我们 看见更 广阔的 世界",
        targetPinyin = "Duōxuéyìmén yǔyánnéngràng wǒmen kànjiàngèng guǎngkuòde shìjiè",
        targetTranslation = "Mempelajari satu bahasa tambahan membuat kita melihat dunia lebih luas.",
        options = listOf(
            "Mempelajari satu bahasa tambahan membuat kita melihat dunia lebih luas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mempelajari satu bahasa tambahan membuat kita melihat dunia lebih luas.",
        audioToSpeak = "多学一门语言能让我们看见更广阔的世界。"
    ),
    Exercise(
        id = "u41_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "手机里装 一本电子 词典查 生词 方便 多了",
        targetPinyin = "Shǒujīlǐzhuāng yìběndiànzǐ cídiǎnchá shēngcí fāngbiàn duōle",
        targetTranslation = "Memasang kamus digital di ponsel membuat cari kosakata jauh lebih praktis.",
        sentenceWithBlank = "Arti dari 「词典」 adalah ________.",
        options = listOf("kalimat (satuan)", "bahasa", "kamus bahasa", "kalimat"),
        correctAnswer = "kamus bahasa",
        audioToSpeak = "手机里装一本电子词典查生词方便多了。"
    ),
    Exercise(
        id = "u41_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memasang kamus digital di ponsel membuat cari kosakata jauh lebih praktis.",
        targetHanzi = "手机里装 一本电子 词典查 生词 方便 多了",
        targetPinyin = "Shǒujīlǐzhuāng yìběndiànzǐ cídiǎnchá shēngcí fāngbiàn duōle",
        wordChips = listOf("手机里装:Shǒujīlǐzhuāng", "多了:duōle", "词典查:cídiǎnchá", "生词:shēngcí", "一本电子:yìběndiànzǐ", "方便:fāngbiàn"),
        correctAnswer = "手机里装,一本电子,词典查,生词,方便,多了",
        illustrationRes = 0,
        audioToSpeak = "手机里装一本电子词典查生词方便多了。"
    ),
    Exercise(
        id = "u41_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mempelajari satu bahasa tambahan membuat kita melihat dunia lebih luas.",
        targetHanzi = "多学一门 语言能让 我们 看见更 广阔的 世界",
        targetPinyin = "Duōxuéyìmén yǔyánnéngràng wǒmen kànjiàngèng guǎngkuòde shìjiè",
        wordChips = listOf("我们:wǒmen", "世界:shìjiè", "多学一门:Duōxuéyìmén", "看见更:kànjiàngèng", "广阔的:guǎngkuòde", "语言能让:yǔyánnéngràng"),
        correctAnswer = "多学一门,语言能让,我们,看见更,广阔的,世界",
        audioToSpeak = "多学一门语言能让我们看见更广阔的世界。"
    )
)
