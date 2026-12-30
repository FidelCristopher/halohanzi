package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 2: Megah, Merata & Siklus
 * Kosakata: 宏大 (hóngdà), 均匀 (jūnyún), 周期 (zhōuqī)
 */

val bab236Stage2Part1Exercises = listOf(
    Exercise(
        id = "u236_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座新体育场的规模十分宏大",
        targetPinyin = "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà",
        targetTranslation = "Skala stadion baru ini sangat megah.",
        dialogueSpeakerText = "烤蛋糕前要把奶油涂均匀",
        dialogueSpeakerPinyin = "Kǎo dàngāo qián yàobǎ nǎiyóu tú jūnyún",
        dialogueBlankIsFirst = true,
        wordChips = listOf("十分:shífēn", "宏大:hóngdà", "的:de", "新:xīn", "体育场:tǐyùchǎng", "规模:guīmó", "这座:Zhèzuò"),
        correctAnswer = "这座,新,体育场,的,规模,十分,宏大",
        audioToSpeak = "这座新体育场的规模十分宏大。"
    ),
    Exercise(
        id = "u236_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "烤蛋糕前要把奶油涂均匀",
        targetPinyin = "Kǎo dàngāo qián yàobǎ nǎiyóu tú jūnyún",
        targetTranslation = "Sebelum memanggang kue, krim harus dioleskan secara merata.",
        dialogueSpeakerText = "这座新体育场的规模十分宏大",
        dialogueSpeakerPinyin = "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("均匀:jūnyún", "烤:Kǎo", "奶油:nǎiyóu", "涂:tú", "要把:yàobǎ", "前:qián", "蛋糕:dàngāo"),
        correctAnswer = "烤,蛋糕,前,要把,奶油,涂,均匀",
        audioToSpeak = "烤蛋糕前要把奶油涂均匀。"
    ),
    Exercise(
        id = "u236_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座新体育场的规模十分宏大",
        targetPinyin = "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà",
        targetTranslation = "Skala stadion baru ini sangat megah.",
        sentenceWithBlank = "____ 新 体育场 的 规模 十分 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "宏大:hóngdà", "十分:shífēn", "的:de"),
        correctAnswer = "这座,宏大",
        audioToSpeak = "这座新体育场的规模十分宏大。"
    ),
    Exercise(
        id = "u236_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "烤蛋糕前要把奶油涂均匀",
        targetPinyin = "Kǎo dàngāo qián yàobǎ nǎiyóu tú jūnyún",
        targetTranslation = "Sebelum memanggang kue, krim harus dioleskan secara merata.",
        sentenceWithBlank = "____ 蛋糕 前 要把 奶油 涂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("烤:Kǎo", "均匀:jūnyún", "奶油:nǎiyóu", "涂:tú"),
        correctAnswer = "烤,均匀",
        audioToSpeak = "烤蛋糕前要把奶油涂均匀。"
    ),
    Exercise(
        id = "u236_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宏大",
        targetPinyin = "hóngdà",
        targetTranslation = "megah / berskala besar",
        correctAnswer = "megah / berskala besar",
        audioToSpeak = "宏大",
        pictureOptions = listOf(
            PictureOption("u236_s2_p1_p1_1", "megah / berskala besar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u236_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u236_s2_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u236_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u236_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "均匀",
        targetPinyin = "jūnyún",
        targetTranslation = "merata / seimbang",
        correctAnswer = "merata / seimbang",
        audioToSpeak = "均匀",
        pictureOptions = listOf(
            PictureOption("u236_s2_p1_p2_1", "merata / seimbang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u236_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u236_s2_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u236_s2_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u236_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s2_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u236_s2_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u236_s2_p1_q3_pc1_opt2", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s2_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u236_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s2_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u236_s2_p1_q3_pc2_opt4", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u236_s2_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u236_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s2_p1_q3_1", "宏大", "hóngdà", "megah / berskala besar"),
            MatchPairItem("u236_s2_p1_q3_2", "均匀", "jūnyún", "merata / seimbang"),
            MatchPairItem("u236_s2_p1_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s2_p1_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "megah / berskala besar",
        sentenceWithBlank = "宏大 (________)",
        targetHanzi = "宏大",
        targetPinyin = "hóngdà",
        correctAnswer = "hongda",
        keyboardKeys = listOf("h", "o", "n", "g", "d", "a", "e", "i", "u", "b", "j", "l"),
        audioToSpeak = "宏大"
    ),
    Exercise(
        id = "u236_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merata / seimbang",
        sentenceWithBlank = "均匀 (________)",
        targetHanzi = "均匀",
        targetPinyin = "jūnyún",
        correctAnswer = "junyun",
        keyboardKeys = listOf("j", "u", "n", "y", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "均匀"
    ),
    Exercise(
        id = "u236_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 新 体育场 的 规模 十分 宏大",
        targetPinyin = "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà",
        targetTranslation = "Skala stadion baru ini sangat megah.",
        options = listOf(
            "Skala stadion baru ini sangat megah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Skala stadion baru ini sangat megah.",
        audioToSpeak = "这座新体育场的规模十分宏大。"
    ),
    Exercise(
        id = "u236_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "烤 蛋糕 前 要把 奶油 涂 均匀",
        targetPinyin = "Kǎo dàngāo qián yàobǎ nǎiyóu tú jūnyún",
        targetTranslation = "Sebelum memanggang kue, krim harus dioleskan secara merata.",
        options = listOf(
            "Sebelum memanggang kue, krim harus dioleskan secara merata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum memanggang kue, krim harus dioleskan secara merata.",
        audioToSpeak = "烤蛋糕前要把奶油涂均匀。"
    ),
    Exercise(
        id = "u236_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这座 新 体育场 的 规模 十分 宏大",
        targetPinyin = "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà",
        targetTranslation = "Skala stadion baru ini sangat megah.",
        sentenceWithBlank = "Skala stadion baru ini sangat ________.",
        options = listOf("megah", "suasana", "jumlah sesi", "menikmati pemandangan"),
        correctAnswer = "megah",
        audioToSpeak = "这座新体育场的规模十分宏大。"
    ),
    Exercise(
        id = "u236_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Skala stadion baru ini sangat megah.",
        targetHanzi = "这座 新 体育场 的 规模 十分 宏大",
        targetPinyin = "Zhèzuò xīn tǐyùchǎng de guīmó shífēn hóngdà",
        wordChips = listOf("十分:shífēn", "宏大:hóngdà", "的:de", "新:xīn", "体育场:tǐyùchǎng", "规模:guīmó", "这座:Zhèzuò"),
        correctAnswer = "这座,新,体育场,的,规模,十分,宏大",
        illustrationRes = 0,
        audioToSpeak = "这座新体育场的规模十分宏大。"
    ),
    Exercise(
        id = "u236_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum memanggang kue, krim harus dioleskan secara merata.",
        targetHanzi = "烤 蛋糕 前 要把 奶油 涂 均匀",
        targetPinyin = "Kǎo dàngāo qián yàobǎ nǎiyóu tú jūnyún",
        wordChips = listOf("均匀:jūnyún", "烤:Kǎo", "奶油:nǎiyóu", "涂:tú", "要把:yàobǎ", "前:qián", "蛋糕:dàngāo"),
        correctAnswer = "烤,蛋糕,前,要把,奶油,涂,均匀",
        audioToSpeak = "烤蛋糕前要把奶油涂均匀。"
    )
)

val bab236Stage2Part2Exercises = listOf(
    Exercise(
        id = "u236_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "均匀",
        targetPinyin = "jūnyún",
        targetTranslation = "merata / seimbang",
        correctAnswer = "merata / seimbang",
        audioToSpeak = "均匀",
        pictureOptions = listOf(
            PictureOption("u236_s2_p2_p1_1", "merata / seimbang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u236_s2_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u236_s2_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u236_s2_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u236_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周期",
        targetPinyin = "zhōuqī",
        targetTranslation = "siklus / periode",
        correctAnswer = "siklus / periode",
        audioToSpeak = "周期",
        pictureOptions = listOf(
            PictureOption("u236_s2_p2_p2_1", "siklus / periode", "", R.drawable.art_time_clock, true),
            PictureOption("u236_s2_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u236_s2_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u236_s2_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u236_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场次",
        targetPinyin = "chǎngcì",
        targetTranslation = "jumlah sesi / jadwal",
        correctAnswer = "jumlah sesi / jadwal",
        audioToSpeak = "场次",
        pictureOptions = listOf(
            PictureOption("u236_s2_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u236_s2_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u236_s2_p2_q3_pc1_opt4", "jumlah sesi / jadwal", "", R.drawable.art_num_digits, true),
            PictureOption("u236_s2_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u236_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场面",
        targetPinyin = "chǎngmiàn",
        targetTranslation = "suasana / adegan",
        correctAnswer = "suasana / adegan",
        audioToSpeak = "场面",
        pictureOptions = listOf(
            PictureOption("u236_s2_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u236_s2_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u236_s2_p2_q3_pc2_opt2", "suasana / adegan", "", R.drawable.art_two_friends, true),
            PictureOption("u236_s2_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u236_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u236_s2_p2_q3_1", "均匀", "jūnyún", "merata / seimbang"),
            MatchPairItem("u236_s2_p2_q3_2", "周期", "zhōuqī", "siklus / periode"),
            MatchPairItem("u236_s2_p2_q3_3", "场次", "chǎngcì", "jumlah sesi / jadwal"),
            MatchPairItem("u236_s2_p2_q3_4", "场面", "chǎngmiàn", "suasana / adegan")
        )
    ),
    Exercise(
        id = "u236_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merata / seimbang",
        sentenceWithBlank = "均匀 (________)",
        targetHanzi = "均匀",
        targetPinyin = "jūnyún",
        correctAnswer = "junyun",
        keyboardKeys = listOf("j", "u", "n", "y", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "均匀"
    ),
    Exercise(
        id = "u236_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siklus / periode",
        sentenceWithBlank = "周期 (________)",
        targetHanzi = "周期",
        targetPinyin = "zhōuqī",
        correctAnswer = "zhouqi",
        keyboardKeys = listOf("z", "h", "o", "u", "q", "i", "a", "e", "b", "d", "g", "j"),
        audioToSpeak = "周期"
    ),
    Exercise(
        id = "u236_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 新 产品 的 研发 周期 很 短",
        targetPinyin = "Zhège xīn chǎnpǐn de yánfā zhōuqī hěn duǎn",
        targetTranslation = "Siklus riset dan pengembangan produk baru ini sangat singkat.",
        options = listOf(
            "Siklus riset dan pengembangan produk baru ini sangat singkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siklus riset dan pengembangan produk baru ini sangat singkat.",
        audioToSpeak = "这个新产品的研发周期很短。"
    ),
    Exercise(
        id = "u236_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 说话 语速 均匀 听起来 很 舒服",
        targetPinyin = "Tā shuōhuà yǔsù jūnyún tīngqǐlái hěn shūfu",
        targetTranslation = "Kecepatan bicaranya stabil merata sehingga nyaman didengar.",
        options = listOf(
            "Kecepatan bicaranya stabil merata sehingga nyaman didengar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kecepatan bicaranya stabil merata sehingga nyaman didengar.",
        audioToSpeak = "他说话语速均匀听起来很舒服。"
    ),
    Exercise(
        id = "u236_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 新 产品 的 研发 周期 很 短",
        targetPinyin = "Zhège xīn chǎnpǐn de yánfā zhōuqī hěn duǎn",
        targetTranslation = "Siklus riset dan pengembangan produk baru ini sangat singkat.",
        sentenceWithBlank = "Arti dari 「均匀」 adalah ________.",
        options = listOf("menikmati pemandangan", "merata", "jumlah sesi", "suasana"),
        correctAnswer = "merata",
        audioToSpeak = "这个新产品的研发周期很短。"
    ),
    Exercise(
        id = "u236_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siklus riset dan pengembangan produk baru ini sangat singkat.",
        targetHanzi = "这个 新 产品 的 研发 周期 很 短",
        targetPinyin = "Zhège xīn chǎnpǐn de yánfā zhōuqī hěn duǎn",
        wordChips = listOf("研发:yánfā", "短:duǎn", "这个:Zhège", "产品:chǎnpǐn", "的:de", "新:xīn", "周期:zhōuqī", "很:hěn"),
        correctAnswer = "这个,新,产品,的,研发,周期,很,短",
        illustrationRes = 0,
        audioToSpeak = "这个新产品的研发周期很短。"
    ),
    Exercise(
        id = "u236_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kecepatan bicaranya stabil merata sehingga nyaman didengar.",
        targetHanzi = "他 说话 语速 均匀 听起来 很 舒服",
        targetPinyin = "Tā shuōhuà yǔsù jūnyún tīngqǐlái hěn shūfu",
        wordChips = listOf("语速:yǔsù", "听起来:tīngqǐlái", "说话:shuōhuà", "他:Tā", "均匀:jūnyún", "舒服:shūfu", "很:hěn"),
        correctAnswer = "他,说话,语速,均匀,听起来,很,舒服",
        audioToSpeak = "他说话语速均匀听起来很舒服。"
    )
)
