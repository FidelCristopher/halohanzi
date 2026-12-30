package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 4: Menyalakan, Mematikan & Nomor
 * Kosakata: 开机 (kāijī), 关机 (guānjī), 号码 (hàomǎ)
 */

val bab43Stage4Part1Exercises = listOf(
    Exercise(
        id = "u43_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "飞机起飞前请关机",
        targetPinyin = "Fēijī qǐfēi qián qǐng guānjī",
        targetTranslation = "Sebelum pesawat lepas landas harap matikan ponsel.",
        dialogueSpeakerText = "请留一下你的手机号码",
        dialogueSpeakerPinyin = "Qǐngliú yíxià nǐde shǒujī hàomǎ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("飞机:Fēijī", "请:qǐng", "起飞:qǐfēi", "关机:guānjī", "前:qián"),
        correctAnswer = "飞机,起飞,前,请,关机",
        audioToSpeak = "飞机起飞前请关机。"
    ),
    Exercise(
        id = "u43_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请留一下你的手机号码",
        targetPinyin = "Qǐngliú yíxià nǐde shǒujī hàomǎ",
        targetTranslation = "Tolong tinggalkan nomor ponsel kamu ya.",
        dialogueSpeakerText = "飞机起飞前请关机",
        dialogueSpeakerPinyin = "Fēijī qǐfēi qián qǐng guānjī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("号码:hàomǎ", "你的:nǐde", "手机:shǒujī", "请留:Qǐngliú", "一下:yíxià"),
        correctAnswer = "请留,一下,你的,手机,号码",
        audioToSpeak = "请留一下你的手机号码。"
    ),
    Exercise(
        id = "u43_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "飞机起飞前请关机",
        targetPinyin = "Fēijī qǐfēi qián qǐng guānjī",
        targetTranslation = "Sebelum pesawat lepas landas harap matikan ponsel.",
        sentenceWithBlank = "____ 起飞 前 请 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("飞机:Fēijī", "关机:guānjī", "请:qǐng", "起飞:qǐfēi"),
        correctAnswer = "飞机,关机",
        audioToSpeak = "飞机起飞前请关机。"
    ),
    Exercise(
        id = "u43_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请留一下你的手机号码",
        targetPinyin = "Qǐngliú yíxià nǐde shǒujī hàomǎ",
        targetTranslation = "Tolong tinggalkan nomor ponsel kamu ya.",
        sentenceWithBlank = "____ 一下 你的 手机 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请留:Qǐngliú", "号码:hàomǎ", "你的:nǐde", "手机:shǒujī"),
        correctAnswer = "请留,号码",
        audioToSpeak = "请留一下你的手机号码。"
    ),
    Exercise(
        id = "u43_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开机",
        targetPinyin = "kāijī",
        targetTranslation = "menyalakan gawai",
        correctAnswer = "menyalakan gawai",
        audioToSpeak = "开机",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_p1_1", "menyalakan gawai", "", R.drawable.art_nature_flower, true),
            PictureOption("u43_s4_p1_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s4_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u43_s4_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u43_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        targetTranslation = "mematikan gawai",
        correctAnswer = "mematikan gawai",
        audioToSpeak = "关机",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u43_s4_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u43_s4_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u43_s4_p1_p2_1", "mematikan gawai", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u43_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u43_s4_p1_q3_pc1_opt2", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s4_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s4_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u43_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_q3_pc2_opt1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s4_p1_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u43_s4_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u43_s4_p1_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u43_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p1_q3_1", "开机", "kāijī", "menyalakan gawai"),
            MatchPairItem("u43_s4_p1_q3_2", "关机", "guānjī", "mematikan gawai"),
            MatchPairItem("u43_s4_p1_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s4_p1_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalakan gawai",
        sentenceWithBlank = "开机 (________)",
        targetHanzi = "开机",
        targetPinyin = "kāijī",
        correctAnswer = "kaiji",
        keyboardKeys = listOf("k", "a", "i", "j", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "开机"
    ),
    Exercise(
        id = "u43_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematikan gawai",
        sentenceWithBlank = "关机 (________)",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        correctAnswer = "guanji",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "i", "e", "o", "b", "d", "h", "l"),
        audioToSpeak = "关机"
    ),
    Exercise(
        id = "u43_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 起飞 前 请 关机",
        targetPinyin = "Fēijī qǐfēi qián qǐng guānjī",
        targetTranslation = "Sebelum pesawat lepas landas harap matikan ponsel.",
        options = listOf(
            "Sebelum pesawat lepas landas harap matikan ponsel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum pesawat lepas landas harap matikan ponsel.",
        audioToSpeak = "飞机起飞前请关机。"
    ),
    Exercise(
        id = "u43_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请留 一下 你的 手机 号码",
        targetPinyin = "Qǐngliú yíxià nǐde shǒujī hàomǎ",
        targetTranslation = "Tolong tinggalkan nomor ponsel kamu ya.",
        options = listOf(
            "Tolong tinggalkan nomor ponsel kamu ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tinggalkan nomor ponsel kamu ya.",
        audioToSpeak = "请留一下你的手机号码。"
    ),
    Exercise(
        id = "u43_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "飞机 起飞 前 请 关机",
        targetPinyin = "Fēijī qǐfēi qián qǐng guānjī",
        targetTranslation = "Sebelum pesawat lepas landas harap matikan ponsel.",
        sentenceWithBlank = "Arti dari 「开机」 adalah ________.",
        options = listOf("headphone", "buku elektronik", "situs web", "menyalakan gawai"),
        correctAnswer = "menyalakan gawai",
        audioToSpeak = "飞机起飞前请关机。"
    ),
    Exercise(
        id = "u43_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum pesawat lepas landas harap matikan ponsel.",
        targetHanzi = "飞机 起飞 前 请 关机",
        targetPinyin = "Fēijī qǐfēi qián qǐng guānjī",
        wordChips = listOf("飞机:Fēijī", "请:qǐng", "起飞:qǐfēi", "关机:guānjī", "前:qián"),
        correctAnswer = "飞机,起飞,前,请,关机",
        illustrationRes = 0,
        audioToSpeak = "飞机起飞前请关机。"
    ),
    Exercise(
        id = "u43_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong tinggalkan nomor ponsel kamu ya.",
        targetHanzi = "请留 一下 你的 手机 号码",
        targetPinyin = "Qǐngliú yíxià nǐde shǒujī hàomǎ",
        wordChips = listOf("号码:hàomǎ", "你的:nǐde", "手机:shǒujī", "请留:Qǐngliú", "一下:yíxià"),
        correctAnswer = "请留,一下,你的,手机,号码",
        audioToSpeak = "请留一下你的手机号码。"
    )
)

val bab43Stage4Part2Exercises = listOf(
    Exercise(
        id = "u43_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        targetTranslation = "mematikan gawai",
        correctAnswer = "mematikan gawai",
        audioToSpeak = "关机",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u43_s4_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u43_s4_p2_p1_1", "mematikan gawai", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u43_s4_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u43_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "号码",
        targetPinyin = "hàomǎ",
        targetTranslation = "nomor telepon",
        correctAnswer = "nomor telepon",
        audioToSpeak = "号码",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u43_s4_p2_p2_1", "nomor telepon", "", R.drawable.art_num_digits, true),
            PictureOption("u43_s4_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u43_s4_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u43_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u43_s4_p2_q3_pc1_opt1", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s4_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u43_s4_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u43_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_q3_pc2_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u43_s4_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u43_s4_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u43_s4_p2_q3_pc2_opt1", "buku elektronik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u43_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p2_q3_1", "关机", "guānjī", "mematikan gawai"),
            MatchPairItem("u43_s4_p2_q3_2", "号码", "hàomǎ", "nomor telepon"),
            MatchPairItem("u43_s4_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s4_p2_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mematikan gawai",
        sentenceWithBlank = "关机 (________)",
        targetHanzi = "关机",
        targetPinyin = "guānjī",
        correctAnswer = "guanji",
        keyboardKeys = listOf("g", "u", "a", "n", "j", "i", "e", "o", "b", "d", "h", "l"),
        audioToSpeak = "关机"
    ),
    Exercise(
        id = "u43_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nomor telepon",
        sentenceWithBlank = "号码 (________)",
        targetHanzi = "号码",
        targetPinyin = "hàomǎ",
        correctAnswer = "haoma",
        keyboardKeys = listOf("h", "a", "o", "m", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "号码"
    ),
    Exercise(
        id = "u43_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电脑 开机后 稍微等 一会儿 等系统 加载完成",
        targetPinyin = "Diànnǎo kāijīhòu shāowēiděng yíhuìr děngxìtǒng jiāzàiwánchéng",
        targetTranslation = "Setelah komputer menyala tunggu sebentar sampai sistem selesai memuat.",
        options = listOf(
            "Setelah komputer menyala tunggu sebentar sampai sistem selesai memuat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah komputer menyala tunggu sebentar sampai sistem selesai memuat.",
        audioToSpeak = "电脑开机后稍微等一会儿等系统加载完成。"
    ),
    Exercise(
        id = "u43_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看电影 时请把 手机调成 静音或者 直接 关机",
        targetPinyin = "Kàndiànyǐng shíqǐngbǎ shǒujītiáochéng jìngyīnhuòzhě zhíjiē guānjī",
        targetTranslation = "Saat menonton film harap ubah ponsel ke mode senyap atau matikan langsung.",
        options = listOf(
            "Saat menonton film harap ubah ponsel ke mode senyap atau matikan langsung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menonton film harap ubah ponsel ke mode senyap atau matikan langsung.",
        audioToSpeak = "看电影时请把手机调成静音或者直接关机。"
    ),
    Exercise(
        id = "u43_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "电脑 开机后 稍微等 一会儿 等系统 加载完成",
        targetPinyin = "Diànnǎo kāijīhòu shāowēiděng yíhuìr děngxìtǒng jiāzàiwánchéng",
        targetTranslation = "Setelah komputer menyala tunggu sebentar sampai sistem selesai memuat.",
        sentenceWithBlank = "Arti dari 「关机」 adalah ________.",
        options = listOf("mematikan gawai", "headphone", "situs web", "buku elektronik"),
        correctAnswer = "mematikan gawai",
        audioToSpeak = "电脑开机后稍微等一会儿等系统加载完成。"
    ),
    Exercise(
        id = "u43_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah komputer menyala tunggu sebentar sampai sistem selesai memuat.",
        targetHanzi = "电脑 开机后 稍微等 一会儿 等系统 加载完成",
        targetPinyin = "Diànnǎo kāijīhòu shāowēiděng yíhuìr děngxìtǒng jiāzàiwánchéng",
        wordChips = listOf("一会儿:yíhuìr", "稍微等:shāowēiděng", "开机后:kāijīhòu", "等系统:děngxìtǒng", "电脑:Diànnǎo", "加载完成:jiāzàiwánchéng"),
        correctAnswer = "电脑,开机后,稍微等,一会儿,等系统,加载完成",
        illustrationRes = 0,
        audioToSpeak = "电脑开机后稍微等一会儿等系统加载完成。"
    ),
    Exercise(
        id = "u43_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat menonton film harap ubah ponsel ke mode senyap atau matikan langsung.",
        targetHanzi = "看电影 时请把 手机调成 静音或者 直接 关机",
        targetPinyin = "Kàndiànyǐng shíqǐngbǎ shǒujītiáochéng jìngyīnhuòzhě zhíjiē guānjī",
        wordChips = listOf("看电影:Kàndiànyǐng", "手机调成:shǒujītiáochéng", "静音或者:jìngyīnhuòzhě", "直接:zhíjiē", "关机:guānjī", "时请把:shíqǐngbǎ"),
        correctAnswer = "看电影,时请把,手机调成,静音或者,直接,关机",
        audioToSpeak = "看电影时请把手机调成静音或者直接关机。"
    )
)
