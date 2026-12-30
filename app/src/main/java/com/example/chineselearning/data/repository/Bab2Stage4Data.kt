package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 2 - Stage 4: Bos & Ini
 * Kosakata: 老板 (lǎobǎn), 这 (zhè)
 */

val bab2Stage4Part1Exercises = listOf(
    Exercise(
        id = "u2_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老板买单谢谢您",
        targetPinyin = "Lǎobǎn mǎidān xièxie nín",
        targetTranslation = "Bos, minta bonnya, terima kasih.",
        dialogueSpeakerText = "不客气！",
        dialogueSpeakerPinyin = "Bú kèqì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("谢谢:xièxie", "老板:Lǎobǎn", "您:nín", "买单:mǎidān"),
        correctAnswer = "老板,买单,谢谢,您",
        audioToSpeak = "老板买单谢谢您。"
    ),
    Exercise(
        id = "u2_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我手机",
        targetPinyin = "Zhè shì wǒ shǒujī",
        targetTranslation = "Ini adalah ponsel saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "手机:shǒujī", "我:wǒ", "是:shì"),
        correctAnswer = "这,是,我,手机",
        audioToSpeak = "这是我手机。"
    ),
    Exercise(
        id = "u2_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老板买单谢谢您",
        targetPinyin = "Lǎobǎn mǎidān xièxie nín",
        targetTranslation = "Bos, minta bonnya, terima kasih.",
        sentenceWithBlank = "____ 买单 谢谢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老板:Lǎobǎn", "您:nín", "谢谢:xièxie", "买单:mǎidān"),
        correctAnswer = "老板,您",
        audioToSpeak = "老板买单谢谢您。"
    ),
    Exercise(
        id = "u2_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我手机",
        targetPinyin = "Zhè shì wǒ shǒujī",
        targetTranslation = "Ini adalah ponsel saya.",
        sentenceWithBlank = "____ 是 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "手机:shǒujī", "我:wǒ", "是:shì"),
        correctAnswer = "这,手机",
        audioToSpeak = "这是我手机。"
    ),
    Exercise(
        id = "u2_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        targetTranslation = "bos / pemilik usaha",
        correctAnswer = "bos / pemilik usaha",
        audioToSpeak = "老板",
        pictureOptions = listOf(
            PictureOption("u2_s4_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u2_s4_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u2_s4_p1_p1_1", "bos / pemilik usaha", "", R.drawable.art_work_gentleman, true),
            PictureOption("u2_s4_p1_p1_2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u2_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这",
        targetPinyin = "zhè",
        targetTranslation = "ini",
        correctAnswer = "ini",
        audioToSpeak = "这",
        pictureOptions = listOf(
            PictureOption("u2_s4_p1_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u2_s4_p1_p2_1", "ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u2_s4_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u2_s4_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u2_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u2_s4_p1_q3_pc1_opt1", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s4_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u2_s4_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u2_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s4_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u2_s4_p1_q3_pc2_opt2", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s4_p1_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u2_s4_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u2_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s4_p1_q3_1", "老板", "lǎobǎn", "bos / pemilik usaha"),
            MatchPairItem("u2_s4_p1_q3_2", "这", "zhè", "ini"),
            MatchPairItem("u2_s4_p1_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s4_p1_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bos / pemilik usaha",
        sentenceWithBlank = "老板 (________)",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        correctAnswer = "laoban",
        keyboardKeys = listOf("l", "a", "o", "b", "n", "e", "i", "u", "d", "g", "h", "j"),
        audioToSpeak = "老板"
    ),
    Exercise(
        id = "u2_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ini",
        sentenceWithBlank = "这 (________)",
        targetHanzi = "这",
        targetPinyin = "zhè",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "这"
    ),
    Exercise(
        id = "u2_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老板 买单 谢谢 您",
        targetPinyin = "Lǎobǎn mǎidān xièxie nín",
        targetTranslation = "Bos, minta bonnya, terima kasih.",
        options = listOf(
            "Bos, minta bonnya, terima kasih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bos, minta bonnya, terima kasih.",
        audioToSpeak = "老板买单谢谢您。"
    ),
    Exercise(
        id = "u2_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 我 手机",
        targetPinyin = "Zhè shì wǒ shǒujī",
        targetTranslation = "Ini adalah ponsel saya.",
        options = listOf(
            "Ini adalah ponsel saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ini adalah ponsel saya.",
        audioToSpeak = "这是我手机。"
    ),
    Exercise(
        id = "u2_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "老板 买单 谢谢 您",
        targetPinyin = "Lǎobǎn mǎidān xièxie nín",
        targetTranslation = "Bos, minta bonnya, terima kasih.",
        sentenceWithBlank = "________, minta bonnya, terima kasih.",
        options = listOf("teman sekelas", "teman", "bos", "akhiran jamak"),
        correctAnswer = "bos",
        audioToSpeak = "老板买单谢谢您。"
    ),
    Exercise(
        id = "u2_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bos, minta bonnya, terima kasih.",
        targetHanzi = "老板 买单 谢谢 您",
        targetPinyin = "Lǎobǎn mǎidān xièxie nín",
        wordChips = listOf("谢谢:xièxie", "老板:Lǎobǎn", "您:nín", "买单:mǎidān"),
        correctAnswer = "老板,买单,谢谢,您",
        illustrationRes = 0,
        audioToSpeak = "老板买单谢谢您。"
    ),
    Exercise(
        id = "u2_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ini adalah ponsel saya.",
        targetHanzi = "这 是 我 手机",
        targetPinyin = "Zhè shì wǒ shǒujī",
        wordChips = listOf("这:Zhè", "手机:shǒujī", "我:wǒ", "是:shì"),
        correctAnswer = "这,是,我,手机",
        audioToSpeak = "这是我手机。"
    )
)

val bab2Stage4Part2Exercises = listOf(
    Exercise(
        id = "u2_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        targetTranslation = "bos / pemilik usaha",
        correctAnswer = "bos / pemilik usaha",
        audioToSpeak = "老板",
        pictureOptions = listOf(
            PictureOption("u2_s4_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u2_s4_p2_p1_1", "bos / pemilik usaha", "", R.drawable.art_work_gentleman, true),
            PictureOption("u2_s4_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u2_s4_p2_p1_3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u2_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这",
        targetPinyin = "zhè",
        targetTranslation = "ini",
        correctAnswer = "ini",
        audioToSpeak = "这",
        pictureOptions = listOf(
            PictureOption("u2_s4_p2_p2_1", "ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u2_s4_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u2_s4_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u2_s4_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u2_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同学",
        targetPinyin = "tóngxué",
        targetTranslation = "teman sekelas",
        correctAnswer = "teman sekelas",
        audioToSpeak = "同学",
        pictureOptions = listOf(
            PictureOption("u2_s4_p2_q3_pc1_opt4", "teman sekelas", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s4_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u2_s4_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u2_s4_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u2_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朋友",
        targetPinyin = "péngyou",
        targetTranslation = "teman",
        correctAnswer = "teman",
        audioToSpeak = "朋友",
        pictureOptions = listOf(
            PictureOption("u2_s4_p2_q3_pc2_opt2", "teman", "", R.drawable.art_two_friends, true),
            PictureOption("u2_s4_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u2_s4_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u2_s4_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u2_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u2_s4_p2_q3_1", "老板", "lǎobǎn", "bos / pemilik usaha"),
            MatchPairItem("u2_s4_p2_q3_2", "这", "zhè", "ini"),
            MatchPairItem("u2_s4_p2_q3_3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u2_s4_p2_q3_4", "朋友", "péngyou", "teman")
        )
    ),
    Exercise(
        id = "u2_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bos / pemilik usaha",
        sentenceWithBlank = "老板 (________)",
        targetHanzi = "老板",
        targetPinyin = "lǎobǎn",
        correctAnswer = "laoban",
        keyboardKeys = listOf("l", "a", "o", "b", "n", "e", "i", "u", "d", "g", "h", "j"),
        audioToSpeak = "老板"
    ),
    Exercise(
        id = "u2_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ini",
        sentenceWithBlank = "这 (________)",
        targetHanzi = "这",
        targetPinyin = "zhè",
        correctAnswer = "zhe",
        keyboardKeys = listOf("z", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "这"
    ),
    Exercise(
        id = "u2_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 是 我们 公司 的 老板",
        targetPinyin = "Zhèwèi shì wǒmen gōngsī de lǎobǎn",
        targetTranslation = "Beliau ini adalah bos perusahaan kami.",
        options = listOf(
            "Beliau ini adalah bos perusahaan kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beliau ini adalah bos perusahaan kami.",
        audioToSpeak = "这位是我们公司的老板。"
    ),
    Exercise(
        id = "u2_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老板 这碗 面条儿 味道 真 好",
        targetPinyin = "Lǎobǎn zhèwǎn miàntiáor wèidào zhēn hǎo",
        targetTranslation = "Bos, semangkuk mi ini rasanya enak sekali.",
        options = listOf(
            "Bos, semangkuk mi ini rasanya enak sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bos, semangkuk mi ini rasanya enak sekali.",
        audioToSpeak = "老板这碗面条儿味道真好。"
    ),
    Exercise(
        id = "u2_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位 是 我们 公司 的 老板",
        targetPinyin = "Zhèwèi shì wǒmen gōngsī de lǎobǎn",
        targetTranslation = "Beliau ini adalah bos perusahaan kami.",
        sentenceWithBlank = "Beliau ini adalah ________ perusahaan kami.",
        options = listOf("teman sekelas", "akhiran jamak", "bos", "teman"),
        correctAnswer = "bos",
        audioToSpeak = "这位是我们公司的老板。"
    ),
    Exercise(
        id = "u2_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beliau ini adalah bos perusahaan kami.",
        targetHanzi = "这位 是 我们 公司 的 老板",
        targetPinyin = "Zhèwèi shì wǒmen gōngsī de lǎobǎn",
        wordChips = listOf("这位:Zhèwèi", "老板:lǎobǎn", "公司:gōngsī", "的:de", "我们:wǒmen", "是:shì"),
        correctAnswer = "这位,是,我们,公司,的,老板",
        illustrationRes = 0,
        audioToSpeak = "这位是我们公司的老板。"
    ),
    Exercise(
        id = "u2_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bos, semangkuk mi ini rasanya enak sekali.",
        targetHanzi = "老板 这碗 面条儿 味道 真 好",
        targetPinyin = "Lǎobǎn zhèwǎn miàntiáor wèidào zhēn hǎo",
        wordChips = listOf("面条儿:miàntiáor", "好:hǎo", "这碗:zhèwǎn", "老板:Lǎobǎn", "味道:wèidào", "真:zhēn"),
        correctAnswer = "老板,这碗,面条儿,味道,真,好",
        audioToSpeak = "老板这碗面条儿味道真好。"
    )
)
