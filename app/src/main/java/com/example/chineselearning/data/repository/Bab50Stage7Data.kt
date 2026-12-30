package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 7: Akhirnya & Lama Durasi
 * Kosakata: 终于 (zhōngyú), 久 (jiǔ)
 */

val bab50Stage7Part1Exercises = listOf(
    Exercise(
        id = "u50_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "盼望已久的假期终于到了",
        targetPinyin = "Pànwàng yǐjiǔde jiàqī zhōngyú dàole",
        targetTranslation = "Liburan yang lama dinantikan akhirnya tiba.",
        dialogueSpeakerText = "这件事不用花太久",
        dialogueSpeakerPinyin = "Zhèjiàn shì búyòng huātài jiǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("到了:dàole", "已久的:yǐjiǔde", "假期:jiàqī", "终于:zhōngyú", "盼望:Pànwàng"),
        correctAnswer = "盼望,已久的,假期,终于,到了",
        audioToSpeak = "盼望已久的假期终于到了。"
    ),
    Exercise(
        id = "u50_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件事不用花太久",
        targetPinyin = "Zhèjiàn shì búyòng huātài jiǔ",
        targetTranslation = "Urusan ini tidak perlu makan waktu terlalu lama.",
        dialogueSpeakerText = "盼望已久的假期终于到了",
        dialogueSpeakerPinyin = "Pànwàng yǐjiǔde jiàqī zhōngyú dàole",
        dialogueBlankIsFirst = false,
        wordChips = listOf("久:jiǔ", "事:shì", "花太:huātài", "这件:Zhèjiàn", "不用:búyòng"),
        correctAnswer = "这件,事,不用,花太,久",
        audioToSpeak = "这件事不用花太久。"
    ),
    Exercise(
        id = "u50_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "盼望已久的假期终于到了",
        targetPinyin = "Pànwàng yǐjiǔde jiàqī zhōngyú dàole",
        targetTranslation = "Liburan yang lama dinantikan akhirnya tiba.",
        sentenceWithBlank = "____ 已久的 假期 终于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("盼望:Pànwàng", "到了:dàole", "已久的:yǐjiǔde", "假期:jiàqī"),
        correctAnswer = "盼望,到了",
        audioToSpeak = "盼望已久的假期终于到了。"
    ),
    Exercise(
        id = "u50_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件事不用花太久",
        targetPinyin = "Zhèjiàn shì búyòng huātài jiǔ",
        targetTranslation = "Urusan ini tidak perlu makan waktu terlalu lama.",
        sentenceWithBlank = "____ 事 不用 花太 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件:Zhèjiàn", "久:jiǔ", "事:shì", "花太:huātài"),
        correctAnswer = "这件,久",
        audioToSpeak = "这件事不用花太久。"
    ),
    Exercise(
        id = "u50_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        targetTranslation = "akhirnya",
        correctAnswer = "akhirnya",
        audioToSpeak = "终于",
        pictureOptions = listOf(
            PictureOption("u50_s7_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u50_s7_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u50_s7_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u50_s7_p1_p1_1", "akhirnya", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u50_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        targetTranslation = "lama (durasi)",
        correctAnswer = "lama (durasi)",
        audioToSpeak = "久",
        pictureOptions = listOf(
            PictureOption("u50_s7_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u50_s7_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u50_s7_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u50_s7_p1_p2_1", "lama (durasi)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u50_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s7_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u50_s7_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u50_s7_p1_q3_pc1_opt1", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s7_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u50_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s7_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u50_s7_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u50_s7_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u50_s7_p1_q3_pc2_opt2", "setelah / kelak", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u50_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s7_p1_q3_1", "终于", "zhōngyú", "akhirnya"),
            MatchPairItem("u50_s7_p1_q3_2", "久", "jiǔ", "lama (durasi)"),
            MatchPairItem("u50_s7_p1_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s7_p1_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhirnya",
        sentenceWithBlank = "终于 (________)",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        correctAnswer = "zhongyu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "终于"
    ),
    Exercise(
        id = "u50_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama (durasi)",
        sentenceWithBlank = "久 (________)",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "久"
    ),
    Exercise(
        id = "u50_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "盼望 已久的 假期 终于 到了",
        targetPinyin = "Pànwàng yǐjiǔde jiàqī zhōngyú dàole",
        targetTranslation = "Liburan yang lama dinantikan akhirnya tiba.",
        options = listOf(
            "Liburan yang lama dinantikan akhirnya tiba.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan yang lama dinantikan akhirnya tiba.",
        audioToSpeak = "盼望已久的假期终于到了。"
    ),
    Exercise(
        id = "u50_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 事 不用 花太 久",
        targetPinyin = "Zhèjiàn shì búyòng huātài jiǔ",
        targetTranslation = "Urusan ini tidak perlu makan waktu terlalu lama.",
        options = listOf(
            "Urusan ini tidak perlu makan waktu terlalu lama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Urusan ini tidak perlu makan waktu terlalu lama.",
        audioToSpeak = "这件事不用花太久。"
    ),
    Exercise(
        id = "u50_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "盼望 已久的 假期 终于 到了",
        targetPinyin = "Pànwàng yǐjiǔde jiàqī zhōngyú dàole",
        targetTranslation = "Liburan yang lama dinantikan akhirnya tiba.",
        sentenceWithBlank = "Liburan yang lama dinantikan ________ tiba.",
        options = listOf("setelah", "akhirnya", "kemudian", "dahulu"),
        correctAnswer = "akhirnya",
        audioToSpeak = "盼望已久的假期终于到了。"
    ),
    Exercise(
        id = "u50_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan yang lama dinantikan akhirnya tiba.",
        targetHanzi = "盼望 已久的 假期 终于 到了",
        targetPinyin = "Pànwàng yǐjiǔde jiàqī zhōngyú dàole",
        wordChips = listOf("到了:dàole", "已久的:yǐjiǔde", "假期:jiàqī", "终于:zhōngyú", "盼望:Pànwàng"),
        correctAnswer = "盼望,已久的,假期,终于,到了",
        illustrationRes = 0,
        audioToSpeak = "盼望已久的假期终于到了。"
    ),
    Exercise(
        id = "u50_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Urusan ini tidak perlu makan waktu terlalu lama.",
        targetHanzi = "这件 事 不用 花太 久",
        targetPinyin = "Zhèjiàn shì búyòng huātài jiǔ",
        wordChips = listOf("久:jiǔ", "事:shì", "花太:huātài", "这件:Zhèjiàn", "不用:búyòng"),
        correctAnswer = "这件,事,不用,花太,久",
        audioToSpeak = "这件事不用花太久。"
    )
)

val bab50Stage7Part2Exercises = listOf(
    Exercise(
        id = "u50_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        targetTranslation = "akhirnya",
        correctAnswer = "akhirnya",
        audioToSpeak = "终于",
        pictureOptions = listOf(
            PictureOption("u50_s7_p2_p1_1", "akhirnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u50_s7_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u50_s7_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u50_s7_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u50_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        targetTranslation = "lama (durasi)",
        correctAnswer = "lama (durasi)",
        audioToSpeak = "久",
        pictureOptions = listOf(
            PictureOption("u50_s7_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u50_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u50_s7_p2_p2_1", "lama (durasi)", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s7_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u50_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s7_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u50_s7_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u50_s7_p2_q3_pc1_opt3", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s7_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u50_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s7_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u50_s7_p2_q3_pc2_opt2", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s7_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u50_s7_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u50_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s7_p2_q3_1", "终于", "zhōngyú", "akhirnya"),
            MatchPairItem("u50_s7_p2_q3_2", "久", "jiǔ", "lama (durasi)"),
            MatchPairItem("u50_s7_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s7_p2_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhirnya",
        sentenceWithBlank = "终于 (________)",
        targetHanzi = "终于",
        targetPinyin = "zhōngyú",
        correctAnswer = "zhongyu",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "y", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "终于"
    ),
    Exercise(
        id = "u50_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lama (durasi)",
        sentenceWithBlank = "久 (________)",
        targetHanzi = "久",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "久"
    ),
    Exercise(
        id = "u50_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过三个 月的努力 练习他 终于顺利 通过了 驾驶考试",
        targetPinyin = "Jīngguòsāngè yuèdenǔlì liànxítā zhōngyúshùnlì tōngguòle jiàshǐkǎoshì",
        targetTranslation = "Setelah tiga bulan tekun berlatih, ia akhirnya lulus ujian mengemudi.",
        options = listOf(
            "Setelah tiga bulan tekun berlatih, ia akhirnya lulus ujian mengemudi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah tiga bulan tekun berlatih, ia akhirnya lulus ujian mengemudi.",
        audioToSpeak = "经过三个月的努力练习他终于顺利通过了驾驶考试。"
    ),
    Exercise(
        id = "u50_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们已经 认识十多 年了友情 经得起 长久的 考验",
        targetPinyin = "Wǒmenyǐjīng rènshishíduō niánleyǒuqíng jīngdeqǐ chángjiǔde kǎoyàn",
        targetTranslation = "Kami sudah saling kenal lebih dari sepuluh tahun, persahabatan kami tahan uji waktu.",
        options = listOf(
            "Kami sudah saling kenal lebih dari sepuluh tahun, persahabatan kami tahan uji waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami sudah saling kenal lebih dari sepuluh tahun, persahabatan kami tahan uji waktu.",
        audioToSpeak = "我们已经认识十多年了友情经得起长久的考验。"
    ),
    Exercise(
        id = "u50_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过三个 月的努力 练习他 终于顺利 通过了 驾驶考试",
        targetPinyin = "Jīngguòsāngè yuèdenǔlì liànxítā zhōngyúshùnlì tōngguòle jiàshǐkǎoshì",
        targetTranslation = "Setelah tiga bulan tekun berlatih, ia akhirnya lulus ujian mengemudi.",
        sentenceWithBlank = "Setelah tiga bulan tekun berlatih, ia ________ lulus ujian mengemudi.",
        options = listOf("dahulu", "kemudian", "akhirnya", "setelah"),
        correctAnswer = "akhirnya",
        audioToSpeak = "经过三个月的努力练习他终于顺利通过了驾驶考试。"
    ),
    Exercise(
        id = "u50_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah tiga bulan tekun berlatih, ia akhirnya lulus ujian mengemudi.",
        targetHanzi = "经过三个 月的努力 练习他 终于顺利 通过了 驾驶考试",
        targetPinyin = "Jīngguòsāngè yuèdenǔlì liànxítā zhōngyúshùnlì tōngguòle jiàshǐkǎoshì",
        wordChips = listOf("驾驶考试:jiàshǐkǎoshì", "月的努力:yuèdenǔlì", "练习他:liànxítā", "终于顺利:zhōngyúshùnlì", "通过了:tōngguòle", "经过三个:Jīngguòsāngè"),
        correctAnswer = "经过三个,月的努力,练习他,终于顺利,通过了,驾驶考试",
        illustrationRes = 0,
        audioToSpeak = "经过三个月的努力练习他终于顺利通过了驾驶考试。"
    ),
    Exercise(
        id = "u50_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami sudah saling kenal lebih dari sepuluh tahun, persahabatan kami tahan uji waktu.",
        targetHanzi = "我们已经 认识十多 年了友情 经得起 长久的 考验",
        targetPinyin = "Wǒmenyǐjīng rènshishíduō niánleyǒuqíng jīngdeqǐ chángjiǔde kǎoyàn",
        wordChips = listOf("我们已经:Wǒmenyǐjīng", "经得起:jīngdeqǐ", "认识十多:rènshishíduō", "考验:kǎoyàn", "长久的:chángjiǔde", "年了友情:niánleyǒuqíng"),
        correctAnswer = "我们已经,认识十多,年了友情,经得起,长久的,考验",
        audioToSpeak = "我们已经认识十多年了友情经得起长久的考验。"
    )
)
