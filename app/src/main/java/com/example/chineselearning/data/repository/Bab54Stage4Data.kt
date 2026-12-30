package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 4: Terakhir, Membutuhkan & Tidak Perlu
 * Kosakata: 最后 (zuìhòu), 需要 (xūyào), 不用 (búyòng)
 */

val bab54Stage4Part1Exercises = listOf(
    Exercise(
        id = "u54_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "最后祝大家旅途愉快",
        targetPinyin = "Zuìhòu zhù dàjiā lǚtú yúkuài",
        targetTranslation = "Terakhir, semoga perjalanan semuanya menyenangkan.",
        dialogueSpeakerText = "不用客气咱们都是老朋友",
        dialogueSpeakerPinyin = "Búyòng kèqi zánmen dōushì lǎopéngyou",
        dialogueBlankIsFirst = true,
        wordChips = listOf("祝:zhù", "愉快:yúkuài", "最后:Zuìhòu", "大家:dàjiā", "旅途:lǚtú"),
        correctAnswer = "最后,祝,大家,旅途,愉快",
        audioToSpeak = "最后祝大家旅途愉快。"
    ),
    Exercise(
        id = "u54_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不用客气咱们都是老朋友",
        targetPinyin = "Búyòng kèqi zánmen dōushì lǎopéngyou",
        targetTranslation = "Tidak perlu sungkan, kita semua teman lama.",
        dialogueSpeakerText = "最后祝大家旅途愉快",
        dialogueSpeakerPinyin = "Zuìhòu zhù dàjiā lǚtú yúkuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都是:dōushì", "老朋友:lǎopéngyou", "咱们:zánmen", "客气:kèqi", "不用:Búyòng"),
        correctAnswer = "不用,客气,咱们,都是,老朋友",
        audioToSpeak = "不用客气咱们都是老朋友。"
    ),
    Exercise(
        id = "u54_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "最后祝大家旅途愉快",
        targetPinyin = "Zuìhòu zhù dàjiā lǚtú yúkuài",
        targetTranslation = "Terakhir, semoga perjalanan semuanya menyenangkan.",
        sentenceWithBlank = "____ 祝 大家 旅途 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("最后:Zuìhòu", "愉快:yúkuài", "祝:zhù", "大家:dàjiā"),
        correctAnswer = "最后,愉快",
        audioToSpeak = "最后祝大家旅途愉快。"
    ),
    Exercise(
        id = "u54_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不用客气咱们都是老朋友",
        targetPinyin = "Búyòng kèqi zánmen dōushì lǎopéngyou",
        targetTranslation = "Tidak perlu sungkan, kita semua teman lama.",
        sentenceWithBlank = "____ 客气 咱们 都是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不用:Búyòng", "老朋友:lǎopéngyou", "都是:dōushì", "咱们:zánmen"),
        correctAnswer = "不用,老朋友",
        audioToSpeak = "不用客气咱们都是老朋友。"
    ),
    Exercise(
        id = "u54_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最后",
        targetPinyin = "zuìhòu",
        targetTranslation = "terakhir",
        correctAnswer = "terakhir",
        audioToSpeak = "最后",
        pictureOptions = listOf(
            PictureOption("u54_s4_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u54_s4_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u54_s4_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u54_s4_p1_p1_1", "terakhir", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u54_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需要",
        targetPinyin = "xūyào",
        targetTranslation = "membutuhkan",
        correctAnswer = "membutuhkan",
        audioToSpeak = "需要",
        pictureOptions = listOf(
            PictureOption("u54_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u54_s4_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u54_s4_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u54_s4_p1_p2_1", "membutuhkan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u54_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s4_p1_q3_pc1_opt4", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s4_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u54_s4_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u54_s4_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u54_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s4_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u54_s4_p1_q3_pc2_opt1", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s4_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u54_s4_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u54_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s4_p1_q3_1", "最后", "zuìhòu", "terakhir"),
            MatchPairItem("u54_s4_p1_q3_2", "需要", "xūyào", "membutuhkan"),
            MatchPairItem("u54_s4_p1_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s4_p1_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terakhir",
        sentenceWithBlank = "最后 (________)",
        targetHanzi = "最后",
        targetPinyin = "zuìhòu",
        correctAnswer = "zuihou",
        keyboardKeys = listOf("z", "u", "i", "h", "o", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "最后"
    ),
    Exercise(
        id = "u54_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membutuhkan",
        sentenceWithBlank = "需要 (________)",
        targetHanzi = "需要",
        targetPinyin = "xūyào",
        correctAnswer = "xuyao",
        keyboardKeys = listOf("x", "u", "y", "a", "o", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "需要"
    ),
    Exercise(
        id = "u54_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最后 祝 大家 旅途 愉快",
        targetPinyin = "Zuìhòu zhù dàjiā lǚtú yúkuài",
        targetTranslation = "Terakhir, semoga perjalanan semuanya menyenangkan.",
        options = listOf(
            "Terakhir, semoga perjalanan semuanya menyenangkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terakhir, semoga perjalanan semuanya menyenangkan.",
        audioToSpeak = "最后祝大家旅途愉快。"
    ),
    Exercise(
        id = "u54_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不用 客气 咱们 都是 老朋友",
        targetPinyin = "Búyòng kèqi zánmen dōushì lǎopéngyou",
        targetTranslation = "Tidak perlu sungkan, kita semua teman lama.",
        options = listOf(
            "Tidak perlu sungkan, kita semua teman lama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak perlu sungkan, kita semua teman lama.",
        audioToSpeak = "不用客气咱们都是老朋友。"
    ),
    Exercise(
        id = "u54_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "最后 祝 大家 旅途 愉快",
        targetPinyin = "Zuìhòu zhù dàjiā lǚtú yúkuài",
        targetTranslation = "Terakhir, semoga perjalanan semuanya menyenangkan.",
        sentenceWithBlank = "________, semoga perjalanan semuanya menyenangkan.",
        options = listOf("harus", "sepatutnya", "seharusnya", "terakhir"),
        correctAnswer = "terakhir",
        audioToSpeak = "最后祝大家旅途愉快。"
    ),
    Exercise(
        id = "u54_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terakhir, semoga perjalanan semuanya menyenangkan.",
        targetHanzi = "最后 祝 大家 旅途 愉快",
        targetPinyin = "Zuìhòu zhù dàjiā lǚtú yúkuài",
        wordChips = listOf("祝:zhù", "愉快:yúkuài", "最后:Zuìhòu", "大家:dàjiā", "旅途:lǚtú"),
        correctAnswer = "最后,祝,大家,旅途,愉快",
        illustrationRes = 0,
        audioToSpeak = "最后祝大家旅途愉快。"
    ),
    Exercise(
        id = "u54_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak perlu sungkan, kita semua teman lama.",
        targetHanzi = "不用 客气 咱们 都是 老朋友",
        targetPinyin = "Búyòng kèqi zánmen dōushì lǎopéngyou",
        wordChips = listOf("都是:dōushì", "老朋友:lǎopéngyou", "咱们:zánmen", "客气:kèqi", "不用:Búyòng"),
        correctAnswer = "不用,客气,咱们,都是,老朋友",
        audioToSpeak = "不用客气咱们都是老朋友。"
    )
)

val bab54Stage4Part2Exercises = listOf(
    Exercise(
        id = "u54_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需要",
        targetPinyin = "xūyào",
        targetTranslation = "membutuhkan",
        correctAnswer = "membutuhkan",
        audioToSpeak = "需要",
        pictureOptions = listOf(
            PictureOption("u54_s4_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u54_s4_p2_p1_1", "membutuhkan", "", R.drawable.art_edu_study, true),
            PictureOption("u54_s4_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u54_s4_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u54_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不用",
        targetPinyin = "búyòng",
        targetTranslation = "tidak perlu",
        correctAnswer = "tidak perlu",
        audioToSpeak = "不用",
        pictureOptions = listOf(
            PictureOption("u54_s4_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u54_s4_p2_p2_1", "tidak perlu", "", R.drawable.art_mod_wrong, true),
            PictureOption("u54_s4_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u54_s4_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u54_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s4_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u54_s4_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u54_s4_p2_q3_pc1_opt1", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s4_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u54_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s4_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u54_s4_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u54_s4_p2_q3_pc2_opt4", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s4_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u54_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s4_p2_q3_1", "需要", "xūyào", "membutuhkan"),
            MatchPairItem("u54_s4_p2_q3_2", "不用", "búyòng", "tidak perlu"),
            MatchPairItem("u54_s4_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s4_p2_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membutuhkan",
        sentenceWithBlank = "需要 (________)",
        targetHanzi = "需要",
        targetPinyin = "xūyào",
        correctAnswer = "xuyao",
        keyboardKeys = listOf("x", "u", "y", "a", "o", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "需要"
    ),
    Exercise(
        id = "u54_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak perlu",
        sentenceWithBlank = "不用 (________)",
        targetHanzi = "不用",
        targetPinyin = "búyòng",
        correctAnswer = "buyong",
        keyboardKeys = listOf("b", "u", "y", "o", "n", "g", "a", "e", "i", "d", "h", "j"),
        audioToSpeak = "不用"
    ),
    Exercise(
        id = "u54_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果住宿 期间需要 任何帮助请 随时拨打 前台服务 电话",
        targetPinyin = "Rúguǒzhùsù qījiānxūyào rènhébāngzhùqǐng suíshíbōdǎ qiántáifúwù diànhuà",
        targetTranslation = "Jika selama menginap membutuhkan bantuan apa pun, hubungi resepsionis kapan saja.",
        options = listOf(
            "Jika selama menginap membutuhkan bantuan apa pun, hubungi resepsionis kapan saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika selama menginap membutuhkan bantuan apa pun, hubungi resepsionis kapan saja.",
        audioToSpeak = "如果住宿期间需要任何帮助请随时拨打前台服务电话。"
    ),
    Exercise(
        id = "u54_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份电子 表格已经 自动保存 了你不用 担心数据 丢失",
        targetPinyin = "Zhèfèndiànzǐ biǎogéyǐjīng zìdòngbǎocún lenǐbúyòng dānxīnshùjù diūshī",
        targetTranslation = "File spreadsheet ini sudah tersimpan otomatis, kamu tidak perlu khawatir data hilang.",
        options = listOf(
            "File spreadsheet ini sudah tersimpan otomatis, kamu tidak perlu khawatir data hilang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "File spreadsheet ini sudah tersimpan otomatis, kamu tidak perlu khawatir data hilang.",
        audioToSpeak = "这份电子表格已经自动保存了你不用担心数据丢失。"
    ),
    Exercise(
        id = "u54_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "如果住宿 期间需要 任何帮助请 随时拨打 前台服务 电话",
        targetPinyin = "Rúguǒzhùsù qījiānxūyào rènhébāngzhùqǐng suíshíbōdǎ qiántáifúwù diànhuà",
        targetTranslation = "Jika selama menginap membutuhkan bantuan apa pun, hubungi resepsionis kapan saja.",
        sentenceWithBlank = "Jika selama menginap ________ bantuan apa pun, hubungi resepsionis kapan saja.",
        options = listOf("seharusnya", "sepatutnya", "membutuhkan", "harus"),
        correctAnswer = "membutuhkan",
        audioToSpeak = "如果住宿期间需要任何帮助请随时拨打前台服务电话。"
    ),
    Exercise(
        id = "u54_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika selama menginap membutuhkan bantuan apa pun, hubungi resepsionis kapan saja.",
        targetHanzi = "如果住宿 期间需要 任何帮助请 随时拨打 前台服务 电话",
        targetPinyin = "Rúguǒzhùsù qījiānxūyào rènhébāngzhùqǐng suíshíbōdǎ qiántáifúwù diànhuà",
        wordChips = listOf("电话:diànhuà", "如果住宿:Rúguǒzhùsù", "随时拨打:suíshíbōdǎ", "前台服务:qiántáifúwù", "任何帮助请:rènhébāngzhùqǐng", "期间需要:qījiānxūyào"),
        correctAnswer = "如果住宿,期间需要,任何帮助请,随时拨打,前台服务,电话",
        illustrationRes = 0,
        audioToSpeak = "如果住宿期间需要任何帮助请随时拨打前台服务电话。"
    ),
    Exercise(
        id = "u54_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "File spreadsheet ini sudah tersimpan otomatis, kamu tidak perlu khawatir data hilang.",
        targetHanzi = "这份电子 表格已经 自动保存 了你不用 担心数据 丢失",
        targetPinyin = "Zhèfèndiànzǐ biǎogéyǐjīng zìdòngbǎocún lenǐbúyòng dānxīnshùjù diūshī",
        wordChips = listOf("丢失:diūshī", "这份电子:Zhèfèndiànzǐ", "了你不用:lenǐbúyòng", "自动保存:zìdòngbǎocún", "担心数据:dānxīnshùjù", "表格已经:biǎogéyǐjīng"),
        correctAnswer = "这份电子,表格已经,自动保存,了你不用,担心数据,丢失",
        audioToSpeak = "这份电子表格已经自动保存了你不用担心数据丢失。"
    )
)
