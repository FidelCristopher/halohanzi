package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 2: Berwisata, Perjalanan & Di Jalan
 * Kosakata: 出游 (chūyóu), 旅程 (lǚchéng), 旅途 (lǚtú)
 */

val bab263Stage2Part1Exercises = listOf(
    Exercise(
        id = "u263_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天暖和了全家人打算周末开车出游",
        targetPinyin = "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu",
        targetTranslation = "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
        dialogueSpeakerText = "祝你这次云南之行旅途平安愉快",
        dialogueSpeakerPinyin = "Zhù nǐ zhècì Yúnnán zhīxíng lǚtú píng'ān yúkuài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("暖和了:nuǎnhuole", "开车:kāichē", "周末:zhōumò", "出游:chūyóu", "春天:Chūntiān", "全家人:quánjiārén", "打算:dǎsuàn"),
        correctAnswer = "春天,暖和了,全家人,打算,周末,开车,出游",
        audioToSpeak = "春天暖和了全家人打算周末开车出游。"
    ),
    Exercise(
        id = "u263_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你这次云南之行旅途平安愉快",
        targetPinyin = "Zhù nǐ zhècì Yúnnán zhīxíng lǚtú píng'ān yúkuài",
        targetTranslation = "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan.",
        dialogueSpeakerText = "春天暖和了全家人打算周末开车出游",
        dialogueSpeakerPinyin = "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("旅途:lǚtú", "云南:Yúnnán", "平安:píng'ān", "祝:Zhù", "这次:zhècì", "愉快:yúkuài", "你:nǐ", "之行:zhīxíng"),
        correctAnswer = "祝,你,这次,云南,之行,旅途,平安,愉快",
        audioToSpeak = "祝你这次云南之行旅途平安愉快。"
    ),
    Exercise(
        id = "u263_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天暖和了全家人打算周末开车出游",
        targetPinyin = "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu",
        targetTranslation = "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
        sentenceWithBlank = "____ 暖和了 全家人 打算 周末 开车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "出游:chūyóu", "暖和了:nuǎnhuole", "开车:kāichē"),
        correctAnswer = "春天,出游",
        audioToSpeak = "春天暖和了全家人打算周末开车出游。"
    ),
    Exercise(
        id = "u263_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你这次云南之行旅途平安愉快",
        targetPinyin = "Zhù nǐ zhècì Yúnnán zhīxíng lǚtú píng'ān yúkuài",
        targetTranslation = "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan.",
        sentenceWithBlank = "____ 你 这次 云南 之行 旅途 平安 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "愉快:yúkuài", "旅途:lǚtú", "云南:Yúnnán"),
        correctAnswer = "祝,愉快",
        audioToSpeak = "祝你这次云南之行旅途平安愉快。"
    ),
    Exercise(
        id = "u263_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出游",
        targetPinyin = "chūyóu",
        targetTranslation = "bepergian wisata",
        correctAnswer = "bepergian wisata",
        audioToSpeak = "出游",
        pictureOptions = listOf(
            PictureOption("u263_s2_p1_p1_1", "bepergian wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u263_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u263_s2_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u263_s2_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u263_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅程",
        targetPinyin = "lǚchéng",
        targetTranslation = "perjalanan wisata",
        correctAnswer = "perjalanan wisata",
        audioToSpeak = "旅程",
        pictureOptions = listOf(
            PictureOption("u263_s2_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u263_s2_p1_p2_1", "perjalanan wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u263_s2_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u263_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u263_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u263_s2_p1_q3_pc1_opt3", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s2_p1_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u263_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u263_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s2_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u263_s2_p1_q3_pc2_opt2", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s2_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u263_s2_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u263_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s2_p1_q3_1", "出游", "chūyóu", "bepergian wisata"),
            MatchPairItem("u263_s2_p1_q3_2", "旅程", "lǚchéng", "perjalanan wisata"),
            MatchPairItem("u263_s2_p1_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s2_p1_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bepergian wisata",
        sentenceWithBlank = "出游 (________)",
        targetHanzi = "出游",
        targetPinyin = "chūyóu",
        correctAnswer = "chuyou",
        keyboardKeys = listOf("c", "h", "u", "y", "o", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "出游"
    ),
    Exercise(
        id = "u263_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perjalanan wisata",
        sentenceWithBlank = "旅程 (________)",
        targetHanzi = "旅程",
        targetPinyin = "lǚchéng",
        correctAnswer = "lvcheng",
        keyboardKeys = listOf("l", "v", "c", "h", "e", "n", "g", "a", "i", "o", "u", "b"),
        audioToSpeak = "旅程"
    ),
    Exercise(
        id = "u263_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 暖和了 全家人 打算 周末 开车 出游",
        targetPinyin = "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu",
        targetTranslation = "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
        options = listOf(
            "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
        audioToSpeak = "春天暖和了全家人打算周末开车出游。"
    ),
    Exercise(
        id = "u263_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 这次 云南 之行 旅途 平安 愉快",
        targetPinyin = "Zhù nǐ zhècì Yúnnán zhīxíng lǚtú píng'ān yúkuài",
        targetTranslation = "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan.",
        options = listOf(
            "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan.",
        audioToSpeak = "祝你这次云南之行旅途平安愉快。"
    ),
    Exercise(
        id = "u263_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春天 暖和了 全家人 打算 周末 开车 出游",
        targetPinyin = "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu",
        targetTranslation = "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
        sentenceWithBlank = "Arti dari 「出游」 adalah ________.",
        options = listOf("warisan budaya", "bepergian wisata", "klasik", "istana"),
        correctAnswer = "bepergian wisata",
        audioToSpeak = "春天暖和了全家人打算周末开车出游。"
    ),
    Exercise(
        id = "u263_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi sudah hangat, sekeluarga berencana jalan-jalan akhir pekan.",
        targetHanzi = "春天 暖和了 全家人 打算 周末 开车 出游",
        targetPinyin = "Chūntiān nuǎnhuole quánjiārén dǎsuàn zhōumò kāichē chūyóu",
        wordChips = listOf("暖和了:nuǎnhuole", "开车:kāichē", "周末:zhōumò", "出游:chūyóu", "春天:Chūntiān", "全家人:quánjiārén", "打算:dǎsuàn"),
        correctAnswer = "春天,暖和了,全家人,打算,周末,开车,出游",
        illustrationRes = 0,
        audioToSpeak = "春天暖和了全家人打算周末开车出游。"
    ),
    Exercise(
        id = "u263_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semoga perjalananmu ke Yunnan kali ini aman dan menyenangkan.",
        targetHanzi = "祝 你 这次 云南 之行 旅途 平安 愉快",
        targetPinyin = "Zhù nǐ zhècì Yúnnán zhīxíng lǚtú píng'ān yúkuài",
        wordChips = listOf("旅途:lǚtú", "云南:Yúnnán", "平安:píng'ān", "祝:Zhù", "这次:zhècì", "愉快:yúkuài", "你:nǐ", "之行:zhīxíng"),
        correctAnswer = "祝,你,这次,云南,之行,旅途,平安,愉快",
        audioToSpeak = "祝你这次云南之行旅途平安愉快。"
    )
)

val bab263Stage2Part2Exercises = listOf(
    Exercise(
        id = "u263_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅程",
        targetPinyin = "lǚchéng",
        targetTranslation = "perjalanan wisata",
        correctAnswer = "perjalanan wisata",
        audioToSpeak = "旅程",
        pictureOptions = listOf(
            PictureOption("u263_s2_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u263_s2_p2_p1_1", "perjalanan wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u263_s2_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u263_s2_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u263_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅途",
        targetPinyin = "lǚtú",
        targetTranslation = "dalam perjalanan",
        correctAnswer = "dalam perjalanan",
        audioToSpeak = "旅途",
        pictureOptions = listOf(
            PictureOption("u263_s2_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u263_s2_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u263_s2_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u263_s2_p2_p2_1", "dalam perjalanan", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u263_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s2_p2_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u263_s2_p2_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u263_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u263_s2_p2_q3_pc1_opt3", "klasik", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u263_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s2_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u263_s2_p2_q3_pc2_opt3", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s2_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u263_s2_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u263_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s2_p2_q3_1", "旅程", "lǚchéng", "perjalanan wisata"),
            MatchPairItem("u263_s2_p2_q3_2", "旅途", "lǚtú", "dalam perjalanan"),
            MatchPairItem("u263_s2_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s2_p2_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perjalanan wisata",
        sentenceWithBlank = "旅程 (________)",
        targetHanzi = "旅程",
        targetPinyin = "lǚchéng",
        correctAnswer = "lvcheng",
        keyboardKeys = listOf("l", "v", "c", "h", "e", "n", "g", "a", "i", "o", "u", "b"),
        audioToSpeak = "旅程"
    ),
    Exercise(
        id = "u263_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam perjalanan",
        sentenceWithBlank = "旅途 (________)",
        targetHanzi = "旅途",
        targetPinyin = "lǚtú",
        correctAnswer = "lvtu",
        keyboardKeys = listOf("l", "v", "t", "u", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "旅途"
    ),
    Exercise(
        id = "u263_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这趟 为期 一周 的 丝绸之路 旅程 令人 难忘",
        targetPinyin = "Zhètàng wéiqī yìzhōu de Sīchóuzhīlù lǚchéng lìngrén nánwàng",
        targetTranslation = "Perjalanan seminggu menyusuri Jalur Sutra ini sangat tak terlupakan.",
        options = listOf(
            "Perjalanan seminggu menyusuri Jalur Sutra ini sangat tak terlupakan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perjalanan seminggu menyusuri Jalur Sutra ini sangat tak terlupakan.",
        audioToSpeak = "这趟为期一周的丝绸之路旅程令人难忘。"
    ),
    Exercise(
        id = "u263_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "旅途中 结识 的新 朋友 让 旅程 更 精彩",
        targetPinyin = "Lǚtúzhōng jiéshí dexīn péngyou ràng lǚchéng gèng jīngcǎi",
        targetTranslation = "Teman baru yang dikenal di perjalanan membuat wisata makin berkesan.",
        options = listOf(
            "Teman baru yang dikenal di perjalanan membuat wisata makin berkesan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman baru yang dikenal di perjalanan membuat wisata makin berkesan.",
        audioToSpeak = "旅途中结识的新朋友让旅程更精彩。"
    ),
    Exercise(
        id = "u263_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这趟 为期 一周 的 丝绸之路 旅程 令人 难忘",
        targetPinyin = "Zhètàng wéiqī yìzhōu de Sīchóuzhīlù lǚchéng lìngrén nánwàng",
        targetTranslation = "Perjalanan seminggu menyusuri Jalur Sutra ini sangat tak terlupakan.",
        sentenceWithBlank = "Arti dari 「旅程」 adalah ________.",
        options = listOf("istana", "perjalanan wisata", "klasik", "warisan budaya"),
        correctAnswer = "perjalanan wisata",
        audioToSpeak = "这趟为期一周的丝绸之路旅程令人难忘。"
    ),
    Exercise(
        id = "u263_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perjalanan seminggu menyusuri Jalur Sutra ini sangat tak terlupakan.",
        targetHanzi = "这趟 为期 一周 的 丝绸之路 旅程 令人 难忘",
        targetPinyin = "Zhètàng wéiqī yìzhōu de Sīchóuzhīlù lǚchéng lìngrén nánwàng",
        wordChips = listOf("丝绸之路:Sīchóuzhīlù", "旅程:lǚchéng", "这趟:Zhètàng", "难忘:nánwàng", "一周:yìzhōu", "为期:wéiqī", "令人:lìngrén", "的:de"),
        correctAnswer = "这趟,为期,一周,的,丝绸之路,旅程,令人,难忘",
        illustrationRes = 0,
        audioToSpeak = "这趟为期一周的丝绸之路旅程令人难忘。"
    ),
    Exercise(
        id = "u263_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman baru yang dikenal di perjalanan membuat wisata makin berkesan.",
        targetHanzi = "旅途中 结识 的新 朋友 让 旅程 更 精彩",
        targetPinyin = "Lǚtúzhōng jiéshí dexīn péngyou ràng lǚchéng gèng jīngcǎi",
        wordChips = listOf("更:gèng", "旅途中:Lǚtúzhōng", "结识:jiéshí", "的新:dexīn", "让:ràng", "朋友:péngyou", "旅程:lǚchéng", "精彩:jīngcǎi"),
        correctAnswer = "旅途中,结识,的新,朋友,让,旅程,更,精彩",
        audioToSpeak = "旅途中结识的新朋友让旅程更精彩。"
    )
)
