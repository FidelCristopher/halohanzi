package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 3: Utara, Daerah Utara & Timur Laut
 * Kosakata: 北 (běi), 北方 (běifāng), 东北 (dōngběi)
 */

val bab37Stage3Part1Exercises = listOf(
    Exercise(
        id = "u37_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大门朝北开着",
        targetPinyin = "Dàmén cháo běi kāizhe",
        targetTranslation = "Pintu gerbang utama menghadap ke utara.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("北:běi", "大门:Dàmén", "朝:cháo", "开着:kāizhe"),
        correctAnswer = "大门,朝,北,开着",
        audioToSpeak = "大门朝北开着。"
    ),
    Exercise(
        id = "u37_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北方冬天经常下雪",
        targetPinyin = "Běifāng dōngtiān jīngcháng xiàxuě",
        targetTranslation = "Musim dingin di utara sering turun salju.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("经常:jīngcháng", "冬天:dōngtiān", "下雪:xiàxuě", "北方:Běifāng"),
        correctAnswer = "北方,冬天,经常,下雪",
        audioToSpeak = "北方冬天经常下雪。"
    ),
    Exercise(
        id = "u37_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大门朝北开着",
        targetPinyin = "Dàmén cháo běi kāizhe",
        targetTranslation = "Pintu gerbang utama menghadap ke utara.",
        sentenceWithBlank = "____ 朝 北 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大门:Dàmén", "开着:kāizhe", "北:běi", "朝:cháo"),
        correctAnswer = "大门,开着",
        audioToSpeak = "大门朝北开着。"
    ),
    Exercise(
        id = "u37_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北方冬天经常下雪",
        targetPinyin = "Běifāng dōngtiān jīngcháng xiàxuě",
        targetTranslation = "Musim dingin di utara sering turun salju.",
        sentenceWithBlank = "____ 冬天 经常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北方:Běifāng", "下雪:xiàxuě", "经常:jīngcháng", "冬天:dōngtiān"),
        correctAnswer = "北方,下雪",
        audioToSpeak = "北方冬天经常下雪。"
    ),
    Exercise(
        id = "u37_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北",
        targetPinyin = "běi",
        targetTranslation = "utara",
        correctAnswer = "utara",
        audioToSpeak = "北",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_p1_1", "utara", "", R.drawable.art_pos_up, true),
            PictureOption("u37_s3_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u37_s3_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u37_s3_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u37_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        targetTranslation = "daerah utara",
        correctAnswer = "daerah utara",
        audioToSpeak = "北方",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u37_s3_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u37_s3_p1_p2_1", "daerah utara", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s3_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u37_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u37_s3_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u37_s3_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u37_s3_p1_q3_pc1_opt3", "timur", "", R.drawable.art_pos_right, true)
        )
    ),
    Exercise(
        id = "u37_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u37_s3_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u37_s3_p1_q3_pc2_opt3", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s3_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u37_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p1_q3_1", "北", "běi", "utara"),
            MatchPairItem("u37_s3_p1_q3_2", "北方", "běifāng", "daerah utara"),
            MatchPairItem("u37_s3_p1_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s3_p1_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utara",
        sentenceWithBlank = "北 (________)",
        targetHanzi = "北",
        targetPinyin = "běi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "北"
    ),
    Exercise(
        id = "u37_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah utara",
        sentenceWithBlank = "北方 (________)",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        correctAnswer = "beifang",
        keyboardKeys = listOf("b", "e", "i", "f", "a", "n", "g", "o", "u", "d", "h", "j"),
        audioToSpeak = "北方"
    ),
    Exercise(
        id = "u37_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大门 朝 北 开着",
        targetPinyin = "Dàmén cháo běi kāizhe",
        targetTranslation = "Pintu gerbang utama menghadap ke utara.",
        options = listOf(
            "Pintu gerbang utama menghadap ke utara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pintu gerbang utama menghadap ke utara.",
        audioToSpeak = "大门朝北开着。"
    ),
    Exercise(
        id = "u37_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北方 冬天 经常 下雪",
        targetPinyin = "Běifāng dōngtiān jīngcháng xiàxuě",
        targetTranslation = "Musim dingin di utara sering turun salju.",
        options = listOf(
            "Musim dingin di utara sering turun salju.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin di utara sering turun salju.",
        audioToSpeak = "北方冬天经常下雪。"
    ),
    Exercise(
        id = "u37_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大门 朝 北 开着",
        targetPinyin = "Dàmén cháo běi kāizhe",
        targetTranslation = "Pintu gerbang utama menghadap ke utara.",
        sentenceWithBlank = "Pintu gerbang utama menghadap ke ________.",
        options = listOf("arah timur", "barat", "utara", "timur"),
        correctAnswer = "utara",
        audioToSpeak = "大门朝北开着。"
    ),
    Exercise(
        id = "u37_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pintu gerbang utama menghadap ke utara.",
        targetHanzi = "大门 朝 北 开着",
        targetPinyin = "Dàmén cháo běi kāizhe",
        wordChips = listOf("北:běi", "大门:Dàmén", "朝:cháo", "开着:kāizhe"),
        correctAnswer = "大门,朝,北,开着",
        illustrationRes = 0,
        audioToSpeak = "大门朝北开着。"
    ),
    Exercise(
        id = "u37_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin di utara sering turun salju.",
        targetHanzi = "北方 冬天 经常 下雪",
        targetPinyin = "Běifāng dōngtiān jīngcháng xiàxuě",
        wordChips = listOf("经常:jīngcháng", "冬天:dōngtiān", "下雪:xiàxuě", "北方:Běifāng"),
        correctAnswer = "北方,冬天,经常,下雪",
        audioToSpeak = "北方冬天经常下雪。"
    )
)

val bab37Stage3Part2Exercises = listOf(
    Exercise(
        id = "u37_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        targetTranslation = "daerah utara",
        correctAnswer = "daerah utara",
        audioToSpeak = "北方",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u37_s3_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u37_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u37_s3_p2_p1_1", "daerah utara", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u37_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东北",
        targetPinyin = "dōngběi",
        targetTranslation = "timur laut",
        correctAnswer = "timur laut",
        audioToSpeak = "东北",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u37_s3_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u37_s3_p2_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u37_s3_p2_p2_1", "timur laut", "", R.drawable.art_food_water, true)
        )
    ),
    Exercise(
        id = "u37_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u37_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u37_s3_p2_q3_pc1_opt4", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s3_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u37_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u37_s3_p2_q3_pc2_opt2", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s3_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u37_s3_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u37_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p2_q3_1", "北方", "běifāng", "daerah utara"),
            MatchPairItem("u37_s3_p2_q3_2", "东北", "dōngběi", "timur laut"),
            MatchPairItem("u37_s3_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s3_p2_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah utara",
        sentenceWithBlank = "北方 (________)",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        correctAnswer = "beifang",
        keyboardKeys = listOf("b", "e", "i", "f", "a", "n", "g", "o", "u", "d", "h", "j"),
        audioToSpeak = "北方"
    ),
    Exercise(
        id = "u37_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timur laut",
        sentenceWithBlank = "东北 (________)",
        targetHanzi = "东北",
        targetPinyin = "dōngběi",
        correctAnswer = "dongbei",
        keyboardKeys = listOf("d", "o", "n", "g", "b", "e", "i", "a", "u", "h", "j", "l"),
        audioToSpeak = "东北"
    ),
    Exercise(
        id = "u37_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说东北 冬天的 冰雪 世界 非常 壮观",
        targetPinyin = "Tīngshuōdōngběi dōngtiānde bīngxuě shìjiè fēicháng zhuàngguān",
        targetTranslation = "Kabarnya dunia es dan salju musim dingin di timur laut sangat megah.",
        options = listOf(
            "Kabarnya dunia es dan salju musim dingin di timur laut sangat megah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kabarnya dunia es dan salju musim dingin di timur laut sangat megah.",
        audioToSpeak = "听说东北冬天的冰雪世界非常壮观。"
    ),
    Exercise(
        id = "u37_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北方人 过年时 习惯 全家 一起包 饺子",
        targetPinyin = "Běifāngrén guòniánshí xíguàn quánjiā yìqǐbāo jiǎozi",
        targetTranslation = "Orang daerah utara saat Tahun Baru terbiasa membuat pangsit bersama keluarga.",
        options = listOf(
            "Orang daerah utara saat Tahun Baru terbiasa membuat pangsit bersama keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang daerah utara saat Tahun Baru terbiasa membuat pangsit bersama keluarga.",
        audioToSpeak = "北方人过年时习惯全家一起包饺子。"
    ),
    Exercise(
        id = "u37_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听说东北 冬天的 冰雪 世界 非常 壮观",
        targetPinyin = "Tīngshuōdōngběi dōngtiānde bīngxuě shìjiè fēicháng zhuàngguān",
        targetTranslation = "Kabarnya dunia es dan salju musim dingin di timur laut sangat megah.",
        sentenceWithBlank = "Arti dari 「北方」 adalah ________.",
        options = listOf("barat", "timur", "arah timur", "daerah utara"),
        correctAnswer = "daerah utara",
        audioToSpeak = "听说东北冬天的冰雪世界非常壮观。"
    ),
    Exercise(
        id = "u37_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabarnya dunia es dan salju musim dingin di timur laut sangat megah.",
        targetHanzi = "听说东北 冬天的 冰雪 世界 非常 壮观",
        targetPinyin = "Tīngshuōdōngběi dōngtiānde bīngxuě shìjiè fēicháng zhuàngguān",
        wordChips = listOf("冰雪:bīngxuě", "非常:fēicháng", "冬天的:dōngtiānde", "壮观:zhuàngguān", "听说东北:Tīngshuōdōngběi", "世界:shìjiè"),
        correctAnswer = "听说东北,冬天的,冰雪,世界,非常,壮观",
        illustrationRes = 0,
        audioToSpeak = "听说东北冬天的冰雪世界非常壮观。"
    ),
    Exercise(
        id = "u37_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Orang daerah utara saat Tahun Baru terbiasa membuat pangsit bersama keluarga.",
        targetHanzi = "北方人 过年时 习惯 全家 一起包 饺子",
        targetPinyin = "Běifāngrén guòniánshí xíguàn quánjiā yìqǐbāo jiǎozi",
        wordChips = listOf("全家:quánjiā", "饺子:jiǎozi", "过年时:guòniánshí", "北方人:Běifāngrén", "一起包:yìqǐbāo", "习惯:xíguàn"),
        correctAnswer = "北方人,过年时,习惯,全家,一起包,饺子",
        audioToSpeak = "北方人过年时习惯全家一起包饺子。"
    )
)
