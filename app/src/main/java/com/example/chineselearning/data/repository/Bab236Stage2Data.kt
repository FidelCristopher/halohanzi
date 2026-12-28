package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 236 - Stage 2: Megah, Merata & Siklus
 * Kosakata: 宏大 (hóngdà), 均匀 (jūnyún), 周期 (zhōuqī)
 */

val bab236Stage2Part1Exercises = listOf(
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
            PictureOption("u236_s2_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u236_s2_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u236_s2_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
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
            PictureOption("u236_s2_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u236_s2_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u236_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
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
        sentenceWithBlank = "Skala stadion baru ini sangat megah. (arti 宏大 = ________)",
        options = listOf("megah", "jumlah sesi", "suasana", "menikmati pemandangan"),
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
        wordChips = listOf("这座:Zhèzuò", "新:xīn", "体育场:tǐyùchǎng", "的:de", "规模:guīmó", "十分:shífēn", "宏大:hóngdà"),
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
        wordChips = listOf("烤:Kǎo", "蛋糕:dàngāo", "前:qián", "要把:yàobǎ", "奶油:nǎiyóu", "涂:tú", "均匀:jūnyún"),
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
            PictureOption("u236_s2_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u236_s2_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u236_s2_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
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
        sentenceWithBlank = "Siklus riset dan pengembangan produk baru ini sangat singkat. (arti 均匀 = ________)",
        options = listOf("merata", "jumlah sesi", "suasana", "menikmati pemandangan"),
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
        wordChips = listOf("这个:Zhège", "新:xīn", "产品:chǎnpǐn", "的:de", "研发:yánfā", "周期:zhōuqī", "很:hěn", "短:duǎn"),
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
        wordChips = listOf("他:Tā", "说话:shuōhuà", "语速:yǔsù", "均匀:jūnyún", "听起来:tīngqǐlái", "很:hěn", "舒服:shūfu"),
        correctAnswer = "他,说话,语速,均匀,听起来,很,舒服",
        audioToSpeak = "他说话语速均匀听起来很舒服。"
    )
)
