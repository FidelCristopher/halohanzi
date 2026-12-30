package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 271 - Stage 2: Mendengarkan, Menyerap & Memungut Biaya
 * Kosakata: 听取 (tīngqǔ), 吸取 (xīqǔ), 收取 (shōuqǔ)
 */

val bab271Stage2Part1Exercises = listOf(
    Exercise(
        id = "u271_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做决定前我们要虚心听取大家建议",
        targetPinyin = "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì",
        targetTranslation = "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
        dialogueSpeakerText = "这家公园免费开放不收取任何门票费",
        dialogueSpeakerPinyin = "Zhèjiā gōngyuán miǎnfèi kāifàng bù shōuqǔ rènhé ménpiàofèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前:qián", "要:yào", "建议:jiànyì", "大家:dàjiā", "虚心:xūxīn", "我们:wǒmen", "做决定:Zuòjuédìng", "听取:tīngqǔ"),
        correctAnswer = "做决定,前,我们,要,虚心,听取,大家,建议",
        audioToSpeak = "做决定前我们要虚心听取大家建议。"
    ),
    Exercise(
        id = "u271_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家公园免费开放不收取任何门票费",
        targetPinyin = "Zhèjiā gōngyuán miǎnfèi kāifàng bù shōuqǔ rènhé ménpiàofèi",
        targetTranslation = "Taman ini dibuka gratis tanpa memungut biaya tiket masuk.",
        dialogueSpeakerText = "做决定前我们要虚心听取大家建议",
        dialogueSpeakerPinyin = "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开放:kāifàng", "这家:Zhèjiā", "免费:miǎnfèi", "公园:gōngyuán", "任何:rènhé", "不:bù", "门票费:ménpiàofèi", "收取:shōuqǔ"),
        correctAnswer = "这家,公园,免费,开放,不,收取,任何,门票费",
        audioToSpeak = "这家公园免费开放不收取任何门票费。"
    ),
    Exercise(
        id = "u271_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做决定前我们要虚心听取大家建议",
        targetPinyin = "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì",
        targetTranslation = "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
        sentenceWithBlank = "____ 前 我们 要 虚心 听取 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做决定:Zuòjuédìng", "建议:jiànyì", "前:qián", "要:yào"),
        correctAnswer = "做决定,建议",
        audioToSpeak = "做决定前我们要虚心听取大家建议。"
    ),
    Exercise(
        id = "u271_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家公园免费开放不收取任何门票费",
        targetPinyin = "Zhèjiā gōngyuán miǎnfèi kāifàng bù shōuqǔ rènhé ménpiàofèi",
        targetTranslation = "Taman ini dibuka gratis tanpa memungut biaya tiket masuk.",
        sentenceWithBlank = "____ 公园 免费 开放 不 收取 任何 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "门票费:ménpiàofèi", "开放:kāifàng", "免费:miǎnfèi"),
        correctAnswer = "这家,门票费",
        audioToSpeak = "这家公园免费开放不收取任何门票费。"
    ),
    Exercise(
        id = "u271_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听取",
        targetPinyin = "tīngqǔ",
        targetTranslation = "mendengarkan masukan",
        correctAnswer = "mendengarkan masukan",
        audioToSpeak = "听取",
        pictureOptions = listOf(
            PictureOption("u271_s2_p1_p1_1", "mendengarkan masukan", "", R.drawable.art_action_listen, true),
            PictureOption("u271_s2_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u271_s2_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u271_s2_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u271_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸取",
        targetPinyin = "xīqǔ",
        targetTranslation = "menyerap pelajaran",
        correctAnswer = "menyerap pelajaran",
        audioToSpeak = "吸取",
        pictureOptions = listOf(
            PictureOption("u271_s2_p1_p2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u271_s2_p1_p2_1", "menyerap pelajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u271_s2_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u271_s2_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u271_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s2_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u271_s2_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u271_s2_p1_q3_pc1_opt4", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s2_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u271_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s2_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u271_s2_p1_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u271_s2_p1_q3_pc2_opt4", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s2_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u271_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s2_p1_q3_1", "听取", "tīngqǔ", "mendengarkan masukan"),
            MatchPairItem("u271_s2_p1_q3_2", "吸取", "xīqǔ", "menyerap pelajaran"),
            MatchPairItem("u271_s2_p1_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s2_p1_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendengarkan masukan",
        sentenceWithBlank = "听取 (________)",
        targetHanzi = "听取",
        targetPinyin = "tīngqǔ",
        correctAnswer = "tingqu",
        keyboardKeys = listOf("t", "i", "n", "g", "q", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "听取"
    ),
    Exercise(
        id = "u271_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerap pelajaran",
        sentenceWithBlank = "吸取 (________)",
        targetHanzi = "吸取",
        targetPinyin = "xīqǔ",
        correctAnswer = "xiqu",
        keyboardKeys = listOf("x", "i", "q", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "吸取"
    ),
    Exercise(
        id = "u271_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做决定 前 我们 要 虚心 听取 大家 建议",
        targetPinyin = "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì",
        targetTranslation = "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
        options = listOf(
            "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
        audioToSpeak = "做决定前我们要虚心听取大家建议。"
    ),
    Exercise(
        id = "u271_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 公园 免费 开放 不 收取 任何 门票费",
        targetPinyin = "Zhèjiā gōngyuán miǎnfèi kāifàng bù shōuqǔ rènhé ménpiàofèi",
        targetTranslation = "Taman ini dibuka gratis tanpa memungut biaya tiket masuk.",
        options = listOf(
            "Taman ini dibuka gratis tanpa memungut biaya tiket masuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Taman ini dibuka gratis tanpa memungut biaya tiket masuk.",
        audioToSpeak = "这家公园免费开放不收取任何门票费。"
    ),
    Exercise(
        id = "u271_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "做决定 前 我们 要 虚心 听取 大家 建议",
        targetPinyin = "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì",
        targetTranslation = "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
        sentenceWithBlank = "Arti dari 「听取」 adalah ________.",
        options = listOf("mendengarkan masukan", "menimbang", "unsur penting", "poin utama"),
        correctAnswer = "mendengarkan masukan",
        audioToSpeak = "做决定前我们要虚心听取大家建议。"
    ),
    Exercise(
        id = "u271_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum memutuskan, kita harus rendah hati mendengar saran semua orang.",
        targetHanzi = "做决定 前 我们 要 虚心 听取 大家 建议",
        targetPinyin = "Zuòjuédìng qián wǒmen yào xūxīn tīngqǔ dàjiā jiànyì",
        wordChips = listOf("前:qián", "要:yào", "建议:jiànyì", "大家:dàjiā", "虚心:xūxīn", "我们:wǒmen", "做决定:Zuòjuédìng", "听取:tīngqǔ"),
        correctAnswer = "做决定,前,我们,要,虚心,听取,大家,建议",
        illustrationRes = 0,
        audioToSpeak = "做决定前我们要虚心听取大家建议。"
    ),
    Exercise(
        id = "u271_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Taman ini dibuka gratis tanpa memungut biaya tiket masuk.",
        targetHanzi = "这家 公园 免费 开放 不 收取 任何 门票费",
        targetPinyin = "Zhèjiā gōngyuán miǎnfèi kāifàng bù shōuqǔ rènhé ménpiàofèi",
        wordChips = listOf("开放:kāifàng", "这家:Zhèjiā", "免费:miǎnfèi", "公园:gōngyuán", "任何:rènhé", "不:bù", "门票费:ménpiàofèi", "收取:shōuqǔ"),
        correctAnswer = "这家,公园,免费,开放,不,收取,任何,门票费",
        audioToSpeak = "这家公园免费开放不收取任何门票费。"
    )
)

val bab271Stage2Part2Exercises = listOf(
    Exercise(
        id = "u271_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吸取",
        targetPinyin = "xīqǔ",
        targetTranslation = "menyerap pelajaran",
        correctAnswer = "menyerap pelajaran",
        audioToSpeak = "吸取",
        pictureOptions = listOf(
            PictureOption("u271_s2_p2_p1_1", "menyerap pelajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u271_s2_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u271_s2_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u271_s2_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u271_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收取",
        targetPinyin = "shōuqǔ",
        targetTranslation = "memungut / mengenakan biaya",
        correctAnswer = "memungut / mengenakan biaya",
        audioToSpeak = "收取",
        pictureOptions = listOf(
            PictureOption("u271_s2_p2_p2_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u271_s2_p2_p2_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u271_s2_p2_p2_1", "memungut / mengenakan biaya", "", R.drawable.art_cloth_coat, true),
            PictureOption("u271_s2_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u271_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要点",
        targetPinyin = "yàodiǎn",
        targetTranslation = "poin utama",
        correctAnswer = "poin utama",
        audioToSpeak = "要点",
        pictureOptions = listOf(
            PictureOption("u271_s2_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u271_s2_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u271_s2_p2_q3_pc1_opt3", "poin utama", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s2_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u271_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要素",
        targetPinyin = "yàosù",
        targetTranslation = "unsur penting / faktor",
        correctAnswer = "unsur penting / faktor",
        audioToSpeak = "要素",
        pictureOptions = listOf(
            PictureOption("u271_s2_p2_q3_pc2_opt1", "unsur penting / faktor", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u271_s2_p2_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u271_s2_p2_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u271_s2_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u271_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u271_s2_p2_q3_1", "吸取", "xīqǔ", "menyerap pelajaran"),
            MatchPairItem("u271_s2_p2_q3_2", "收取", "shōuqǔ", "memungut / mengenakan biaya"),
            MatchPairItem("u271_s2_p2_q3_3", "要点", "yàodiǎn", "poin utama"),
            MatchPairItem("u271_s2_p2_q3_4", "要素", "yàosù", "unsur penting / faktor")
        )
    ),
    Exercise(
        id = "u271_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyerap pelajaran",
        sentenceWithBlank = "吸取 (________)",
        targetHanzi = "吸取",
        targetPinyin = "xīqǔ",
        correctAnswer = "xiqu",
        keyboardKeys = listOf("x", "i", "q", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "吸取"
    ),
    Exercise(
        id = "u271_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memungut / mengenakan biaya",
        sentenceWithBlank = "收取 (________)",
        targetHanzi = "收取",
        targetPinyin = "shōuqǔ",
        correctAnswer = "shouqu",
        keyboardKeys = listOf("s", "h", "o", "u", "q", "a", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "收取"
    ),
    Exercise(
        id = "u271_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从失败 中 吸取 经验 下次 一定 做得 更好",
        targetPinyin = "Cóngshībài zhōng xīqǔ jīngyàn xiàcì yídìng zuòde gènghǎo",
        targetTranslation = "Serap pengalaman dari kegagalan agar lain kali lebih baik.",
        options = listOf(
            "Serap pengalaman dari kegagalan agar lain kali lebih baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Serap pengalaman dari kegagalan agar lain kali lebih baik.",
        audioToSpeak = "从失败中吸取经验下次一定做得更好。"
    ),
    Exercise(
        id = "u271_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快递 柜 超过 二十四 小时 会 收取 存放费",
        targetPinyin = "Kuàidì guì chāoguò èrshísì xiǎoshí huì shōuqǔ cúnfàngfèi",
        targetTranslation = "Loker paket mengenakan biaya simpan jika lewat dua puluh empat jam.",
        options = listOf(
            "Loker paket mengenakan biaya simpan jika lewat dua puluh empat jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Loker paket mengenakan biaya simpan jika lewat dua puluh empat jam.",
        audioToSpeak = "快递柜超过二十四小时会收取存放费。"
    ),
    Exercise(
        id = "u271_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "从失败 中 吸取 经验 下次 一定 做得 更好",
        targetPinyin = "Cóngshībài zhōng xīqǔ jīngyàn xiàcì yídìng zuòde gènghǎo",
        targetTranslation = "Serap pengalaman dari kegagalan agar lain kali lebih baik.",
        sentenceWithBlank = "Arti dari 「吸取」 adalah ________.",
        options = listOf("menimbang", "unsur penting", "menyerap pelajaran", "poin utama"),
        correctAnswer = "menyerap pelajaran",
        audioToSpeak = "从失败中吸取经验下次一定做得更好。"
    ),
    Exercise(
        id = "u271_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Serap pengalaman dari kegagalan agar lain kali lebih baik.",
        targetHanzi = "从失败 中 吸取 经验 下次 一定 做得 更好",
        targetPinyin = "Cóngshībài zhōng xīqǔ jīngyàn xiàcì yídìng zuòde gènghǎo",
        wordChips = listOf("下次:xiàcì", "经验:jīngyàn", "做得:zuòde", "更好:gènghǎo", "中:zhōng", "一定:yídìng", "吸取:xīqǔ", "从失败:Cóngshībài"),
        correctAnswer = "从失败,中,吸取,经验,下次,一定,做得,更好",
        illustrationRes = 0,
        audioToSpeak = "从失败中吸取经验下次一定做得更好。"
    ),
    Exercise(
        id = "u271_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Loker paket mengenakan biaya simpan jika lewat dua puluh empat jam.",
        targetHanzi = "快递 柜 超过 二十四 小时 会 收取 存放费",
        targetPinyin = "Kuàidì guì chāoguò èrshísì xiǎoshí huì shōuqǔ cúnfàngfèi",
        wordChips = listOf("柜:guì", "快递:Kuàidì", "小时:xiǎoshí", "收取:shōuqǔ", "超过:chāoguò", "会:huì", "二十四:èrshísì", "存放费:cúnfàngfèi"),
        correctAnswer = "快递,柜,超过,二十四,小时,会,收取,存放费",
        audioToSpeak = "快递柜超过二十四小时会收取存放费。"
    )
)
