package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 1: Bank, Kartu Bank & Kartu Kredit
 * Kosakata: 银行 (yínháng), 银行卡 (yínhángkǎ), 信用卡 (xìnyòngkǎ)
 */

val bab44Stage1Part1Exercises = listOf(
    Exercise(
        id = "u44_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面路口有家银行",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yínháng",
        targetTranslation = "Di persimpangan depan ada sebuah bank.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("路口:lùkǒu", "家:jiā", "前面:Qiánmiàn", "银行:yínháng", "有:yǒu"),
        correctAnswer = "前面,路口,有,家,银行",
        audioToSpeak = "前面路口有家银行。"
    ),
    Exercise(
        id = "u44_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里可以刷信用卡吗",
        targetPinyin = "Zhèlǐ kěyǐ shuā xìnyòngkǎ ma",
        targetTranslation = "Apakah di sini bisa gesek kartu kredit?",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可以:kěyǐ", "信用卡:xìnyòngkǎ", "吗:ma", "刷:shuā", "这里:Zhèlǐ"),
        correctAnswer = "这里,可以,刷,信用卡,吗",
        audioToSpeak = "这里可以刷信用卡吗。"
    ),
    Exercise(
        id = "u44_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面路口有家银行",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yínháng",
        targetTranslation = "Di persimpangan depan ada sebuah bank.",
        sentenceWithBlank = "____ 路口 有 家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "银行:yínháng", "路口:lùkǒu", "家:jiā"),
        correctAnswer = "前面,银行",
        audioToSpeak = "前面路口有家银行。"
    ),
    Exercise(
        id = "u44_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里可以刷信用卡吗",
        targetPinyin = "Zhèlǐ kěyǐ shuā xìnyòngkǎ ma",
        targetTranslation = "Apakah di sini bisa gesek kartu kredit?",
        sentenceWithBlank = "____ 可以 刷 信用卡 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "吗:ma", "可以:kěyǐ", "信用卡:xìnyòngkǎ"),
        correctAnswer = "这里,吗",
        audioToSpeak = "这里可以刷信用卡吗。"
    ),
    Exercise(
        id = "u44_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u44_s1_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u44_s1_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u44_s1_p1_p1_1", "bank", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u44_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u44_s1_p1_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u44_s1_p1_p2_1", "kartu bank / debit", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s1_p1_p2_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u44_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        targetTranslation = "kartu kredit",
        correctAnswer = "kartu kredit",
        audioToSpeak = "信用卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u44_s1_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u44_s1_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u44_s1_p1_q3_pc1_opt4", "kartu kredit", "", R.drawable.art_pay_cashier, true)
        )
    ),
    Exercise(
        id = "u44_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p1_q3_pc2_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u44_s1_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u44_s1_p1_q3_pc2_opt3", "kartu", "", R.drawable.art_tour_passport, true),
            PictureOption("u44_s1_p1_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u44_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p1_q3_1", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s1_p1_q3_2", "银行卡", "yínhángkǎ", "kartu bank / debit"),
            MatchPairItem("u44_s1_p1_q3_3", "信用卡", "xìnyòngkǎ", "kartu kredit"),
            MatchPairItem("u44_s1_p1_q3_4", "卡", "kǎ", "kartu")
        )
    ),
    Exercise(
        id = "u44_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bank",
        sentenceWithBlank = "银行 (________)",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        correctAnswer = "yinhang",
        keyboardKeys = listOf("y", "i", "n", "h", "a", "g", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "银行"
    ),
    Exercise(
        id = "u44_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu bank / debit",
        sentenceWithBlank = "银行卡 (________)",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        correctAnswer = "yinhangka",
        keyboardKeys = listOf("y", "i", "n", "h", "a", "g", "k", "e", "o", "u", "b", "d"),
        audioToSpeak = "银行卡"
    ),
    Exercise(
        id = "u44_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路口 有 家 银行",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yínháng",
        targetTranslation = "Di persimpangan depan ada sebuah bank.",
        options = listOf(
            "Di persimpangan depan ada sebuah bank.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di persimpangan depan ada sebuah bank.",
        audioToSpeak = "前面路口有家银行。"
    ),
    Exercise(
        id = "u44_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 可以 刷 信用卡 吗",
        targetPinyin = "Zhèlǐ kěyǐ shuā xìnyòngkǎ ma",
        targetTranslation = "Apakah di sini bisa gesek kartu kredit?",
        options = listOf(
            "Apakah di sini bisa gesek kartu kredit?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah di sini bisa gesek kartu kredit?",
        audioToSpeak = "这里可以刷信用卡吗。"
    ),
    Exercise(
        id = "u44_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前面 路口 有 家 银行",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yínháng",
        targetTranslation = "Di persimpangan depan ada sebuah bank.",
        sentenceWithBlank = "Di persimpangan depan ada sebuah ________.",
        options = listOf("kartu", "kartu bank", "bank", "kartu kredit"),
        correctAnswer = "bank",
        audioToSpeak = "前面路口有家银行。"
    ),
    Exercise(
        id = "u44_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di persimpangan depan ada sebuah bank.",
        targetHanzi = "前面 路口 有 家 银行",
        targetPinyin = "Qiánmiàn lùkǒu yǒu jiā yínháng",
        wordChips = listOf("路口:lùkǒu", "家:jiā", "前面:Qiánmiàn", "银行:yínháng", "有:yǒu"),
        correctAnswer = "前面,路口,有,家,银行",
        illustrationRes = 0,
        audioToSpeak = "前面路口有家银行。"
    ),
    Exercise(
        id = "u44_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Apakah di sini bisa gesek kartu kredit?",
        targetHanzi = "这里 可以 刷 信用卡 吗",
        targetPinyin = "Zhèlǐ kěyǐ shuā xìnyòngkǎ ma",
        wordChips = listOf("可以:kěyǐ", "信用卡:xìnyòngkǎ", "吗:ma", "刷:shuā", "这里:Zhèlǐ"),
        correctAnswer = "这里,可以,刷,信用卡,吗",
        audioToSpeak = "这里可以刷信用卡吗。"
    )
)

val bab44Stage1Part2Exercises = listOf(
    Exercise(
        id = "u44_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        targetTranslation = "kartu bank / debit",
        correctAnswer = "kartu bank / debit",
        audioToSpeak = "银行卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u44_s1_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u44_s1_p2_p1_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u44_s1_p2_p1_1", "kartu bank / debit", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u44_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        targetTranslation = "kartu kredit",
        correctAnswer = "kartu kredit",
        audioToSpeak = "信用卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_p2_1", "kartu kredit", "", R.drawable.art_pay_cashier, true),
            PictureOption("u44_s1_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u44_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u44_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银行",
        targetPinyin = "yínháng",
        targetTranslation = "bank",
        correctAnswer = "bank",
        audioToSpeak = "银行",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_q3_pc1_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u44_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u44_s1_p2_q3_pc1_opt4", "bank", "", R.drawable.art_yuan_currency, true),
            PictureOption("u44_s1_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u44_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡",
        targetPinyin = "kǎ",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡",
        pictureOptions = listOf(
            PictureOption("u44_s1_p2_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u44_s1_p2_q3_pc2_opt2", "kartu", "", R.drawable.art_tour_passport, true),
            PictureOption("u44_s1_p2_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u44_s1_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u44_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s1_p2_q3_1", "银行卡", "yínhángkǎ", "kartu bank / debit"),
            MatchPairItem("u44_s1_p2_q3_2", "信用卡", "xìnyòngkǎ", "kartu kredit"),
            MatchPairItem("u44_s1_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s1_p2_q3_4", "卡", "kǎ", "kartu")
        )
    ),
    Exercise(
        id = "u44_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu bank / debit",
        sentenceWithBlank = "银行卡 (________)",
        targetHanzi = "银行卡",
        targetPinyin = "yínhángkǎ",
        correctAnswer = "yinhangka",
        keyboardKeys = listOf("y", "i", "n", "h", "a", "g", "k", "e", "o", "u", "b", "d"),
        audioToSpeak = "银行卡"
    ),
    Exercise(
        id = "u44_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu kredit",
        sentenceWithBlank = "信用卡 (________)",
        targetHanzi = "信用卡",
        targetPinyin = "xìnyòngkǎ",
        correctAnswer = "xinyongka",
        keyboardKeys = listOf("x", "i", "n", "y", "o", "g", "k", "a", "e", "u", "b", "d"),
        audioToSpeak = "信用卡"
    ),
    Exercise(
        id = "u44_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请妥善 保管好 银行卡 和密码 不要随便 告诉别人",
        targetPinyin = "Qǐngtuǒshàn bǎoguǎnhǎo yínhángkǎ hémìmǎ búyàosuíbiàn gàosubiérén",
        targetTranslation = "Harap simpan kartu bank dan PIN dengan aman, jangan beri tahu sembarang orang.",
        options = listOf(
            "Harap simpan kartu bank dan PIN dengan aman, jangan beri tahu sembarang orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap simpan kartu bank dan PIN dengan aman, jangan beri tahu sembarang orang.",
        audioToSpeak = "请妥善保管好银行卡和密码不要随便告诉别人。"
    ),
    Exercise(
        id = "u44_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "使用信用卡 消费后 记得每月 按时还款 保持良好 信用",
        targetPinyin = "Shǐyòngxìnyòngkǎ xiāofèihòu jìdeměiyuè ànshíhuánkuǎn bǎochíliánghǎo xìnyòng",
        targetTranslation = "Setelah belanja memakai kartu kredit ingat bayar tepat waktu tiap bulan.",
        options = listOf(
            "Setelah belanja memakai kartu kredit ingat bayar tepat waktu tiap bulan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah belanja memakai kartu kredit ingat bayar tepat waktu tiap bulan.",
        audioToSpeak = "使用信用卡消费后记得每月按时还款保持良好信用。"
    ),
    Exercise(
        id = "u44_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请妥善 保管好 银行卡 和密码 不要随便 告诉别人",
        targetPinyin = "Qǐngtuǒshàn bǎoguǎnhǎo yínhángkǎ hémìmǎ búyàosuíbiàn gàosubiérén",
        targetTranslation = "Harap simpan kartu bank dan PIN dengan aman, jangan beri tahu sembarang orang.",
        sentenceWithBlank = "Harap simpan ________ dan PIN dengan aman, jangan beri tahu sembarang orang.",
        options = listOf("kartu kredit", "kartu", "kartu bank", "bank"),
        correctAnswer = "kartu bank",
        audioToSpeak = "请妥善保管好银行卡和密码不要随便告诉别人。"
    ),
    Exercise(
        id = "u44_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap simpan kartu bank dan PIN dengan aman, jangan beri tahu sembarang orang.",
        targetHanzi = "请妥善 保管好 银行卡 和密码 不要随便 告诉别人",
        targetPinyin = "Qǐngtuǒshàn bǎoguǎnhǎo yínhángkǎ hémìmǎ búyàosuíbiàn gàosubiérén",
        wordChips = listOf("保管好:bǎoguǎnhǎo", "不要随便:búyàosuíbiàn", "请妥善:Qǐngtuǒshàn", "和密码:hémìmǎ", "告诉别人:gàosubiérén", "银行卡:yínhángkǎ"),
        correctAnswer = "请妥善,保管好,银行卡,和密码,不要随便,告诉别人",
        illustrationRes = 0,
        audioToSpeak = "请妥善保管好银行卡和密码不要随便告诉别人。"
    ),
    Exercise(
        id = "u44_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah belanja memakai kartu kredit ingat bayar tepat waktu tiap bulan.",
        targetHanzi = "使用信用卡 消费后 记得每月 按时还款 保持良好 信用",
        targetPinyin = "Shǐyòngxìnyòngkǎ xiāofèihòu jìdeměiyuè ànshíhuánkuǎn bǎochíliánghǎo xìnyòng",
        wordChips = listOf("按时还款:ànshíhuánkuǎn", "保持良好:bǎochíliánghǎo", "消费后:xiāofèihòu", "使用信用卡:Shǐyòngxìnyòngkǎ", "信用:xìnyòng", "记得每月:jìdeměiyuè"),
        correctAnswer = "使用信用卡,消费后,记得每月,按时还款,保持良好,信用",
        audioToSpeak = "使用信用卡消费后记得每月按时还款保持良好信用。"
    )
)
