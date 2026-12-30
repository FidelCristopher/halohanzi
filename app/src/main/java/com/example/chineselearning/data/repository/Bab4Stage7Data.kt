package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 7: Waktu, Saat & Menit
 * Kosakata: 时间 (shíjiān), 时候 (shíhou), 分钟 (fēnzhōng)
 */

val bab4Stage7Part1Exercises = listOf(
    Exercise(
        id = "u4_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你周末有时间吗",
        targetPinyin = "Nǐ zhōumò yǒu shíjiān ma",
        targetTranslation = "Apakah kamu ada waktu akhir pekan ini?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时间:shíjiān", "你:Nǐ", "有:yǒu", "吗:ma", "周末:zhōumò"),
        correctAnswer = "你,周末,有,时间,吗",
        audioToSpeak = "你周末有时间吗。"
    ),
    Exercise(
        id = "u4_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请等我五分钟",
        targetPinyin = "Qǐng děng wǒ wǔ fēnzhōng",
        targetTranslation = "Tolong tunggu saya lima menit.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "分钟:fēnzhōng", "我:wǒ", "五:wǔ", "等:děng"),
        correctAnswer = "请,等,我,五,分钟",
        audioToSpeak = "请等我五分钟。"
    ),
    Exercise(
        id = "u4_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你周末有时间吗",
        targetPinyin = "Nǐ zhōumò yǒu shíjiān ma",
        targetTranslation = "Apakah kamu ada waktu akhir pekan ini?",
        sentenceWithBlank = "____ 周末 有 时间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗:ma", "时间:shíjiān", "有:yǒu"),
        correctAnswer = "你,吗",
        audioToSpeak = "你周末有时间吗。"
    ),
    Exercise(
        id = "u4_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请等我五分钟",
        targetPinyin = "Qǐng děng wǒ wǔ fēnzhōng",
        targetTranslation = "Tolong tunggu saya lima menit.",
        sentenceWithBlank = "____ 等 我 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "分钟:fēnzhōng", "我:wǒ", "五:wǔ"),
        correctAnswer = "请,分钟",
        audioToSpeak = "请等我五分钟。"
    ),
    Exercise(
        id = "u4_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时间",
        targetPinyin = "shíjiān",
        targetTranslation = "waktu",
        correctAnswer = "waktu",
        audioToSpeak = "时间",
        pictureOptions = listOf(
            PictureOption("u4_s7_p1_p1_1", "waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s7_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u4_s7_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u4_s7_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u4_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时候",
        targetPinyin = "shíhou",
        targetTranslation = "ketika / saat",
        correctAnswer = "ketika / saat",
        audioToSpeak = "时候",
        pictureOptions = listOf(
            PictureOption("u4_s7_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u4_s7_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u4_s7_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s7_p1_p2_1", "ketika / saat", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u4_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s7_p1_q3_pc1_opt3", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s7_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u4_s7_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u4_s7_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u4_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s7_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s7_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u4_s7_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u4_s7_p1_q3_pc2_opt1", "besok", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s7_p1_q3_1", "时间", "shíjiān", "waktu"),
            MatchPairItem("u4_s7_p1_q3_2", "时候", "shíhou", "ketika / saat"),
            MatchPairItem("u4_s7_p1_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s7_p1_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waktu",
        sentenceWithBlank = "时间 (________)",
        targetHanzi = "时间",
        targetPinyin = "shíjiān",
        correctAnswer = "shijian",
        keyboardKeys = listOf("s", "h", "i", "j", "a", "n", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "时间"
    ),
    Exercise(
        id = "u4_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketika / saat",
        sentenceWithBlank = "时候 (________)",
        targetHanzi = "时候",
        targetPinyin = "shíhou",
        correctAnswer = "shihou",
        keyboardKeys = listOf("s", "h", "i", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "时候"
    ),
    Exercise(
        id = "u4_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 周末 有 时间 吗",
        targetPinyin = "Nǐ zhōumò yǒu shíjiān ma",
        targetTranslation = "Apakah kamu ada waktu akhir pekan ini?",
        options = listOf(
            "Apakah kamu ada waktu akhir pekan ini?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu ada waktu akhir pekan ini?",
        audioToSpeak = "你周末有时间吗。"
    ),
    Exercise(
        id = "u4_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 等 我 五 分钟",
        targetPinyin = "Qǐng děng wǒ wǔ fēnzhōng",
        targetTranslation = "Tolong tunggu saya lima menit.",
        options = listOf(
            "Tolong tunggu saya lima menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tunggu saya lima menit.",
        audioToSpeak = "请等我五分钟。"
    ),
    Exercise(
        id = "u4_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 周末 有 时间 吗",
        targetPinyin = "Nǐ zhōumò yǒu shíjiān ma",
        targetTranslation = "Apakah kamu ada waktu akhir pekan ini?",
        sentenceWithBlank = "Apakah kamu ada ________ akhir pekan ini?",
        options = listOf("kemarin", "waktu", "besok", "hari ini"),
        correctAnswer = "waktu",
        audioToSpeak = "你周末有时间吗。"
    ),
    Exercise(
        id = "u4_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu ada waktu akhir pekan ini?",
        targetHanzi = "你 周末 有 时间 吗",
        targetPinyin = "Nǐ zhōumò yǒu shíjiān ma",
        wordChips = listOf("时间:shíjiān", "你:Nǐ", "有:yǒu", "吗:ma", "周末:zhōumò"),
        correctAnswer = "你,周末,有,时间,吗",
        illustrationRes = 0,
        audioToSpeak = "你周末有时间吗。"
    ),
    Exercise(
        id = "u4_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong tunggu saya lima menit.",
        targetHanzi = "请 等 我 五 分钟",
        targetPinyin = "Qǐng děng wǒ wǔ fēnzhōng",
        wordChips = listOf("请:Qǐng", "分钟:fēnzhōng", "我:wǒ", "五:wǔ", "等:děng"),
        correctAnswer = "请,等,我,五,分钟",
        audioToSpeak = "请等我五分钟。"
    )
)

val bab4Stage7Part2Exercises = listOf(
    Exercise(
        id = "u4_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时候",
        targetPinyin = "shíhou",
        targetTranslation = "ketika / saat",
        correctAnswer = "ketika / saat",
        audioToSpeak = "时候",
        pictureOptions = listOf(
            PictureOption("u4_s7_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u4_s7_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u4_s7_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s7_p2_p1_1", "ketika / saat", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u4_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分钟",
        targetPinyin = "fēnzhōng",
        targetTranslation = "menit (durasi)",
        correctAnswer = "menit (durasi)",
        audioToSpeak = "分钟",
        pictureOptions = listOf(
            PictureOption("u4_s7_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u4_s7_p2_p2_1", "menit (durasi)", "", R.drawable.art_time_clock, true),
            PictureOption("u4_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u4_s7_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u4_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s7_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s7_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u4_s7_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u4_s7_p2_q3_pc1_opt1", "hari ini", "", R.drawable.art_gram_pointer_near, true)
        )
    ),
    Exercise(
        id = "u4_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s7_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s7_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u4_s7_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u4_s7_p2_q3_pc2_opt2", "besok", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s7_p2_q3_1", "时候", "shíhou", "ketika / saat"),
            MatchPairItem("u4_s7_p2_q3_2", "分钟", "fēnzhōng", "menit (durasi)"),
            MatchPairItem("u4_s7_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s7_p2_q3_4", "明天", "míngtiān", "besok")
        )
    ),
    Exercise(
        id = "u4_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketika / saat",
        sentenceWithBlank = "时候 (________)",
        targetHanzi = "时候",
        targetPinyin = "shíhou",
        correctAnswer = "shihou",
        keyboardKeys = listOf("s", "h", "i", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "时候"
    ),
    Exercise(
        id = "u4_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menit (durasi)",
        sentenceWithBlank = "分钟 (________)",
        targetHanzi = "分钟",
        targetPinyin = "fēnzhōng",
        correctAnswer = "fenzhong",
        keyboardKeys = listOf("f", "e", "n", "z", "h", "o", "g", "a", "i", "u", "b", "d"),
        audioToSpeak = "分钟"
    ),
    Exercise(
        id = "u4_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 什么 时候 有空 一起 吃饭",
        targetPinyin = "Nǐ shénme shíhou yǒukòng yìqǐ chīfàn",
        targetTranslation = "Kapan kamu ada waktu luang makan bersama?",
        options = listOf(
            "Kapan kamu ada waktu luang makan bersama?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kapan kamu ada waktu luang makan bersama?",
        audioToSpeak = "你什么时候有空一起吃饭。"
    ),
    Exercise(
        id = "u4_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走路 去 地铁站 只要 十 分钟",
        targetPinyin = "Zǒulù qù dìtiězhàn zhǐyào shí fēnzhōng",
        targetTranslation = "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit.",
        options = listOf(
            "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit.",
        audioToSpeak = "走路去地铁站只要十分钟。"
    ),
    Exercise(
        id = "u4_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 什么 时候 有空 一起 吃饭",
        targetPinyin = "Nǐ shénme shíhou yǒukòng yìqǐ chīfàn",
        targetTranslation = "Kapan kamu ada waktu luang makan bersama?",
        sentenceWithBlank = "Arti dari 「时候」 adalah ________.",
        options = listOf("kemarin", "hari ini", "ketika", "besok"),
        correctAnswer = "ketika",
        audioToSpeak = "你什么时候有空一起吃饭。"
    ),
    Exercise(
        id = "u4_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kapan kamu ada waktu luang makan bersama?",
        targetHanzi = "你 什么 时候 有空 一起 吃饭",
        targetPinyin = "Nǐ shénme shíhou yǒukòng yìqǐ chīfàn",
        wordChips = listOf("有空:yǒukòng", "吃饭:chīfàn", "一起:yìqǐ", "什么:shénme", "你:Nǐ", "时候:shíhou"),
        correctAnswer = "你,什么,时候,有空,一起,吃饭",
        illustrationRes = 0,
        audioToSpeak = "你什么时候有空一起吃饭。"
    ),
    Exercise(
        id = "u4_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jalan kaki ke stasiun MRT hanya butuh sepuluh menit.",
        targetHanzi = "走路 去 地铁站 只要 十 分钟",
        targetPinyin = "Zǒulù qù dìtiězhàn zhǐyào shí fēnzhōng",
        wordChips = listOf("地铁站:dìtiězhàn", "只要:zhǐyào", "走路:Zǒulù", "去:qù", "十:shí", "分钟:fēnzhōng"),
        correctAnswer = "走路,去,地铁站,只要,十,分钟",
        audioToSpeak = "走路去地铁站只要十分钟。"
    )
)
