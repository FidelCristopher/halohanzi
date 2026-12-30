package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 5 - Stage 7: Sedang Berlangsung & Sebentar
 * Kosakata: 正在 (zhèngzài), 在 (zài), 一下 (yíxià)
 */

val bab5Stage7Part1Exercises = listOf(
    Exercise(
        id = "u5_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他正在看书呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        targetTranslation = "Dia sedang membaca buku.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正在:zhèngzài", "书:shū", "他:Tā", "呢:ne", "看:kàn"),
        correctAnswer = "他,正在,看,书,呢",
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请稍微等一下",
        targetPinyin = "Qǐng shāowēi děng yíxià",
        targetTranslation = "Tolong tunggu sebentar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("稍微:shāowēi", "等:děng", "请:Qǐng", "一下:yíxià"),
        correctAnswer = "请,稍微,等,一下",
        audioToSpeak = "请稍微等一下。"
    ),
    Exercise(
        id = "u5_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他正在看书呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        targetTranslation = "Dia sedang membaca buku.",
        sentenceWithBlank = "____ 正在 看 书 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "呢:ne", "正在:zhèngzài", "书:shū"),
        correctAnswer = "他,呢",
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请稍微等一下",
        targetPinyin = "Qǐng shāowēi děng yíxià",
        targetTranslation = "Tolong tunggu sebentar.",
        sentenceWithBlank = "____ 稍微 等 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "一下:yíxià", "稍微:shāowēi", "等:děng"),
        correctAnswer = "请,一下",
        audioToSpeak = "请稍微等一下。"
    ),
    Exercise(
        id = "u5_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "正在",
        targetPinyin = "zhèngzài",
        targetTranslation = "sedang",
        correctAnswer = "sedang",
        audioToSpeak = "正在",
        pictureOptions = listOf(
            PictureOption("u5_s7_p1_p1_1", "sedang", "", R.drawable.art_tour_travel, true),
            PictureOption("u5_s7_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u5_s7_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u5_s7_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u5_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在",
        targetPinyin = "zài",
        targetTranslation = "sedang / di",
        correctAnswer = "sedang / di",
        audioToSpeak = "在",
        pictureOptions = listOf(
            PictureOption("u5_s7_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u5_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u5_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u5_s7_p1_p2_1", "sedang / di", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u5_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s7_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u5_s7_p1_q3_pc1_opt1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s7_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u5_s7_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u5_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s7_p1_q3_pc2_opt2", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s7_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u5_s7_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u5_s7_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u5_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s7_p1_q3_1", "正在", "zhèngzài", "sedang"),
            MatchPairItem("u5_s7_p1_q3_2", "在", "zài", "sedang / di"),
            MatchPairItem("u5_s7_p1_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s7_p1_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang",
        sentenceWithBlank = "正在 (________)",
        targetHanzi = "正在",
        targetPinyin = "zhèngzài",
        correctAnswer = "zhengzai",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "正在"
    ),
    Exercise(
        id = "u5_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang / di",
        sentenceWithBlank = "在 (________)",
        targetHanzi = "在",
        targetPinyin = "zài",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "在"
    ),
    Exercise(
        id = "u5_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 正在 看 书 呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        targetTranslation = "Dia sedang membaca buku.",
        options = listOf(
            "Dia sedang membaca buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sedang membaca buku.",
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍微 等 一下",
        targetPinyin = "Qǐng shāowēi děng yíxià",
        targetTranslation = "Tolong tunggu sebentar.",
        options = listOf(
            "Tolong tunggu sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tunggu sebentar.",
        audioToSpeak = "请稍微等一下。"
    ),
    Exercise(
        id = "u5_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 正在 看 书 呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        targetTranslation = "Dia sedang membaca buku.",
        sentenceWithBlank = "Dia ________ membaca buku.",
        options = listOf("sedang", "pagi", "pagi hari", "pagi menjelang siang"),
        correctAnswer = "sedang",
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sedang membaca buku.",
        targetHanzi = "他 正在 看 书 呢",
        targetPinyin = "Tā zhèngzài kàn shū ne",
        wordChips = listOf("正在:zhèngzài", "书:shū", "他:Tā", "呢:ne", "看:kàn"),
        correctAnswer = "他,正在,看,书,呢",
        illustrationRes = 0,
        audioToSpeak = "他正在看书呢。"
    ),
    Exercise(
        id = "u5_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong tunggu sebentar.",
        targetHanzi = "请 稍微 等 一下",
        targetPinyin = "Qǐng shāowēi děng yíxià",
        wordChips = listOf("稍微:shāowēi", "等:děng", "请:Qǐng", "一下:yíxià"),
        correctAnswer = "请,稍微,等,一下",
        audioToSpeak = "请稍微等一下。"
    )
)

val bab5Stage7Part2Exercises = listOf(
    Exercise(
        id = "u5_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在",
        targetPinyin = "zài",
        targetTranslation = "sedang / di",
        correctAnswer = "sedang / di",
        audioToSpeak = "在",
        pictureOptions = listOf(
            PictureOption("u5_s7_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u5_s7_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u5_s7_p2_p1_1", "sedang / di", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u5_s7_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u5_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一下",
        targetPinyin = "yíxià",
        targetTranslation = "sebentar / sekali",
        correctAnswer = "sebentar / sekali",
        audioToSpeak = "一下",
        pictureOptions = listOf(
            PictureOption("u5_s7_p2_p2_1", "sebentar / sekali", "", R.drawable.art_time_clock, true),
            PictureOption("u5_s7_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u5_s7_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u5_s7_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u5_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早上",
        targetPinyin = "zǎoshang",
        targetTranslation = "pagi hari",
        correctAnswer = "pagi hari",
        audioToSpeak = "早上",
        pictureOptions = listOf(
            PictureOption("u5_s7_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u5_s7_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u5_s7_p2_q3_pc1_opt1", "pagi hari", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s7_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u5_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "早",
        targetPinyin = "zǎo",
        targetTranslation = "pagi / awal",
        correctAnswer = "pagi / awal",
        audioToSpeak = "早",
        pictureOptions = listOf(
            PictureOption("u5_s7_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u5_s7_p2_q3_pc2_opt4", "pagi / awal", "", R.drawable.art_sun_morning, true),
            PictureOption("u5_s7_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u5_s7_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u5_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u5_s7_p2_q3_1", "在", "zài", "sedang / di"),
            MatchPairItem("u5_s7_p2_q3_2", "一下", "yíxià", "sebentar / sekali"),
            MatchPairItem("u5_s7_p2_q3_3", "早上", "zǎoshang", "pagi hari"),
            MatchPairItem("u5_s7_p2_q3_4", "早", "zǎo", "pagi / awal")
        )
    ),
    Exercise(
        id = "u5_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedang / di",
        sentenceWithBlank = "在 (________)",
        targetHanzi = "在",
        targetPinyin = "zài",
        correctAnswer = "zai",
        keyboardKeys = listOf("z", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "在"
    ),
    Exercise(
        id = "u5_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebentar / sekali",
        sentenceWithBlank = "一下 (________)",
        targetHanzi = "一下",
        targetPinyin = "yíxià",
        correctAnswer = "yixia",
        keyboardKeys = listOf("y", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "一下"
    ),
    Exercise(
        id = "u5_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 正在 厨房 里做 晚饭 呢",
        targetPinyin = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        targetTranslation = "Ibu sedang memasak makan malam di dapur.",
        options = listOf(
            "Ibu sedang memasak makan malam di dapur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ibu sedang memasak makan malam di dapur.",
        audioToSpeak = "妈妈正在厨房里做晚饭呢。"
    ),
    Exercise(
        id = "u5_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 听 音乐 你先 坐 一下",
        targetPinyin = "Wǒzài tīng yīnyuè nǐxiān zuò yíxià",
        targetTranslation = "Saya sedang dengar musik, silakan duduk sebentar.",
        options = listOf(
            "Saya sedang dengar musik, silakan duduk sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sedang dengar musik, silakan duduk sebentar.",
        audioToSpeak = "我在听音乐你先坐一下。"
    ),
    Exercise(
        id = "u5_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈 正在 厨房 里做 晚饭 呢",
        targetPinyin = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        targetTranslation = "Ibu sedang memasak makan malam di dapur.",
        sentenceWithBlank = "Ibu ________ memasak makan malam di dapur.",
        options = listOf("pagi menjelang siang", "pagi", "sedang", "pagi hari"),
        correctAnswer = "sedang",
        audioToSpeak = "妈妈正在厨房里做晚饭呢。"
    ),
    Exercise(
        id = "u5_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sedang memasak makan malam di dapur.",
        targetHanzi = "妈妈 正在 厨房 里做 晚饭 呢",
        targetPinyin = "Māma zhèngzài chúfáng lǐzuò wǎnfàn ne",
        wordChips = listOf("晚饭:wǎnfàn", "厨房:chúfáng", "正在:zhèngzài", "呢:ne", "里做:lǐzuò", "妈妈:Māma"),
        correctAnswer = "妈妈,正在,厨房,里做,晚饭,呢",
        illustrationRes = 0,
        audioToSpeak = "妈妈正在厨房里做晚饭呢。"
    ),
    Exercise(
        id = "u5_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sedang dengar musik, silakan duduk sebentar.",
        targetHanzi = "我在 听 音乐 你先 坐 一下",
        targetPinyin = "Wǒzài tīng yīnyuè nǐxiān zuò yíxià",
        wordChips = listOf("一下:yíxià", "坐:zuò", "音乐:yīnyuè", "我在:Wǒzài", "听:tīng", "你先:nǐxiān"),
        correctAnswer = "我在,听,音乐,你先,坐,一下",
        audioToSpeak = "我在听音乐你先坐一下。"
    )
)
