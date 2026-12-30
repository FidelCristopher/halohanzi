package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage8Part1Exercises = listOf(
    Exercise(
        id = "u118_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本教材很实用。",
        targetPinyin = "Zhè běn jiàocái hěn shíyòng.",
        targetTranslation = "Bahan ajar ini sangat praktis.",
        dialogueSpeakerText = "汽车需要加汽油。",
        dialogueSpeakerPinyin = "Qìchē xūyào jiā qìyóu.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("本:běn", "很:hěn", "教材:jiàocái", "这:Zhè", "实用。:shíyòng."),
        correctAnswer = "这,本,教材,很,实用。",
        audioToSpeak = "这本教材很实用。"
    ),
    Exercise(
        id = "u118_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "汽车需要加汽油。",
        targetPinyin = "Qìchē xūyào jiā qìyóu.",
        targetTranslation = "Mobil perlu diisi bensin.",
        dialogueSpeakerText = "这本教材很实用。",
        dialogueSpeakerPinyin = "Zhè běn jiàocái hěn shíyòng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("汽油。:qìyóu.", "需要:xūyào", "加:jiā", "汽车:Qìchē"),
        correctAnswer = "汽车,需要,加,汽油。",
        audioToSpeak = "汽车需要加汽油。"
    ),
    Exercise(
        id = "u118_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本教材很实用。",
        targetPinyin = "Zhè běn jiàocái hěn shíyòng.",
        targetTranslation = "Bahan ajar ini sangat praktis.",
        sentenceWithBlank = "____ 本 教材 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "实用。:shíyòng.", "本:běn", "很:hěn"),
        correctAnswer = "这,实用。",
        audioToSpeak = "这本教材很实用。"
    ),
    Exercise(
        id = "u118_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "汽车需要加汽油。",
        targetPinyin = "Qìchē xūyào jiā qìyóu.",
        targetTranslation = "Mobil perlu diisi bensin.",
        sentenceWithBlank = "____ 需要 加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("汽车:Qìchē", "汽油。:qìyóu.", "需要:xūyào", "加:jiā"),
        correctAnswer = "汽车,汽油。",
        audioToSpeak = "汽车需要加汽油。"
    ),
    Exercise(
        id = "u118_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教材",
        targetPinyin = "jiàocái",
        targetTranslation = "Bahan ajar",
        correctAnswer = "Bahan ajar",
        audioToSpeak = "教材",
        pictureOptions = listOf(
            PictureOption("u118_s8_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u118_s8_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s8_p1_opt1_1", "Bahan ajar", "", R.drawable.art_edu_classroom, true),
            PictureOption("u118_s8_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u118_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽油",
        targetPinyin = "qìyóu",
        targetTranslation = "Bensin",
        correctAnswer = "Bensin",
        audioToSpeak = "汽油",
        pictureOptions = listOf(
            PictureOption("u118_s8_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u118_s8_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u118_s8_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u118_s8_p1_opt2_1", "Bensin", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u118_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s8_p1_m3_1", "教材", "jiàocái", "Bahan ajar"),
            MatchPairItem("u118_s8_p1_m3_2", "汽油", "qìyóu", "Bensin")
        )
    ),

    Exercise(
        id = "u118_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahan ajar",
        sentenceWithBlank = "教材 (________)",
        targetHanzi = "教材",
        targetPinyin = "jiàocái",
        correctAnswer = "jiaocai",
        keyboardKeys = listOf("j", "i", "a", "o", "c", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "教材"
    ),

    Exercise(
        id = "u118_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bensin",
        sentenceWithBlank = "汽油 (________)",
        targetHanzi = "汽油",
        targetPinyin = "qìyóu",
        correctAnswer = "qiyou",
        keyboardKeys = listOf("q", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "汽油"
    ),

    Exercise(
        id = "u118_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 教材 很 实用。",
        targetPinyin = "Zhè běn jiàocái hěn shíyòng.",
        targetTranslation = "Bahan ajar ini sangat praktis.",
        correctAnswer = "Bahan ajar ini sangat praktis.",
        audioToSpeak = "这本教材很实用。",
        options = listOf(
            "Bahan ajar ini sangat praktis.",
            "Kereta berhenti sepuluh menit.",
            "Kami singgah di kota ini selama tiga hari.",
            "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan."
        )
    ),

    Exercise(
        id = "u118_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "汽车 需要 加 汽油。",
        targetPinyin = "Qìchē xūyào jiā qìyóu.",
        targetTranslation = "Mobil perlu diisi bensin.",
        correctAnswer = "Mobil perlu diisi bensin.",
        illustrationRes = 0,
        audioToSpeak = "汽车需要加汽油。",
        options = listOf(
            "Mobil perlu diisi bensin.",
            "Ibu selalu rela mengeluarkan uang untuk anak.",
            "Setiap orang bisa berkontribusi untuk masyarakat.",
            "Bahan ajar ini sangat praktis."
        )
    ),

    Exercise(
        id = "u118_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahan ajar ini sangat praktis.",
        targetHanzi = "这 本 教材 很 实用。",
        targetPinyin = "Zhè běn jiàocái hěn shíyòng.",
        wordChips = listOf("本:běn", "很:hěn", "教材:jiàocái", "这:Zhè", "实用。:shíyòng."),
        correctAnswer = "这,本,教材,很,实用。",
        illustrationRes = 0,
        audioToSpeak = "这本教材很实用。"
    ),

    Exercise(
        id = "u118_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil perlu diisi bensin.",
        targetHanzi = "汽车 需要 加 汽油。",
        targetPinyin = "Qìchē xūyào jiā qìyóu.",
        wordChips = listOf("汽油。:qìyóu.", "需要:xūyào", "加:jiā", "汽车:Qìchē"),
        correctAnswer = "汽车,需要,加,汽油。",
        audioToSpeak = "汽车需要加汽油。"
    )
)

val bab118Stage8Part2Exercises = listOf(
    Exercise(
        id = "u118_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽油",
        targetPinyin = "qìyóu",
        targetTranslation = "Bensin",
        correctAnswer = "Bensin",
        audioToSpeak = "汽油",
        pictureOptions = listOf(
            PictureOption("u118_s8_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u118_s8_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u118_s8_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s8_p2_opt1_1", "Bensin", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u118_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教材",
        targetPinyin = "jiàocái",
        targetTranslation = "Bahan ajar",
        correctAnswer = "Bahan ajar",
        audioToSpeak = "教材",
        pictureOptions = listOf(
            PictureOption("u118_s8_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s8_p2_q2_pc1_opt3", "Bahan ajar", "", R.drawable.art_edu_classroom, true),
            PictureOption("u118_s8_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s8_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u118_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s8_p2_m2_1", "教材", "jiàocái", "Bahan ajar"),
            MatchPairItem("u118_s8_p2_m2_2", "汽油", "qìyóu", "Bensin")
        )
    ),

    Exercise(
        id = "u118_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bensin",
        sentenceWithBlank = "汽油 (________)",
        targetHanzi = "汽油",
        targetPinyin = "qìyóu",
        correctAnswer = "qiyou",
        keyboardKeys = listOf("q", "i", "y", "o", "u", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "汽油"
    ),

    Exercise(
        id = "u118_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 学校 用的 是 最新 教材。",
        targetPinyin = "Wǒmen xuéxiào yòngde shì zuìxīn jiàocái.",
        targetTranslation = "Sekolah kami menggunakan bahan ajar terbaru.",
        correctAnswer = "Sekolah kami menggunakan bahan ajar terbaru.",
        audioToSpeak = "我们学校用的是最新教材。",
        options = listOf(
            "Sekolah kami menggunakan bahan ajar terbaru.",
            "Kami singgah di kota ini selama tiga hari.",
            "Meskipun pekerjaan sangat sibuk tetapi sangat menyenangkan.",
            "Guru menekankan keselamatan."
        )
    ),

    Exercise(
        id = "u118_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "最近 汽油 的 价格 又 涨了。",
        targetPinyin = "Zuìjìn qìyóu de jiàgé yòu zhǎngle.",
        targetTranslation = "Akhir-akhir ini harga bensin naik lagi.",
        correctAnswer = "Akhir-akhir ini harga bensin naik lagi.",
        illustrationRes = 0,
        audioToSpeak = "最近汽油的价格又涨了。",
        options = listOf(
            "Akhir-akhir ini harga bensin naik lagi.",
            "Setiap orang bisa berkontribusi untuk masyarakat.",
            "Bahan ajar ini sangat praktis.",
            "Mobil perlu diisi bensin."
        )
    ),

    Exercise(
        id = "u118_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah kami menggunakan bahan ajar terbaru.",
        targetHanzi = "我们 学校 用的 是 最新 教材。",
        targetPinyin = "Wǒmen xuéxiào yòngde shì zuìxīn jiàocái.",
        wordChips = listOf("教材。:jiàocái.", "我们:Wǒmen", "学校:xuéxiào", "用的:yòngde", "最新:zuìxīn", "是:shì"),
        correctAnswer = "我们,学校,用的,是,最新,教材。",
        illustrationRes = 0,
        audioToSpeak = "我们学校用的是最新教材。"
    ),

    Exercise(
        id = "u118_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir-akhir ini harga bensin naik lagi.",
        targetHanzi = "最近 汽油 的 价格 又 涨了。",
        targetPinyin = "Zuìjìn qìyóu de jiàgé yòu zhǎngle.",
        wordChips = listOf("汽油:qìyóu", "最近:Zuìjìn", "涨了。:zhǎngle.", "的:de", "价格:jiàgé", "又:yòu"),
        correctAnswer = "最近,汽油,的,价格,又,涨了。",
        audioToSpeak = "最近汽油的价格又涨了。"
    )
)
