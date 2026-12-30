package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage1Part1Exercises = listOf(
    Exercise(
        id = "u187_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她坚定地选择了自己的梦想",
        targetPinyin = "Tā jiāndìng de xuǎnzé le zìjǐ de mèngxiǎng",
        targetTranslation = "Dia dengan teguh memilih mimpinya sendiri.",
        dialogueSpeakerText = "我们坚决反对浪费粮食",
        dialogueSpeakerPinyin = "Wǒmen jiānjué fǎnduì làngfèi liángshi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地:de", "梦想:mèngxiǎng", "她:Tā", "选择:xuǎnzé", "了:le", "自己:zìjǐ", "的:de", "坚定:jiāndìng"),
        correctAnswer = "她,坚定,地,选择,了,自己,的,梦想",
        audioToSpeak = "她坚定地选择了自己的梦想"
    ),
    Exercise(
        id = "u187_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们坚决反对浪费粮食",
        targetPinyin = "Wǒmen jiānjué fǎnduì làngfèi liángshi",
        targetTranslation = "Kami dengan tegas menentang pemborosan makanan.",
        dialogueSpeakerText = "她坚定地选择了自己的梦想",
        dialogueSpeakerPinyin = "Tā jiāndìng de xuǎnzé le zìjǐ de mèngxiǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坚决:jiānjué", "我们:Wǒmen", "浪费:làngfèi", "粮食:liángshi", "反对:fǎnduì"),
        correctAnswer = "我们,坚决,反对,浪费,粮食",
        audioToSpeak = "我们坚决反对浪费粮食"
    ),
    Exercise(
        id = "u187_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她坚定地选择了自己的梦想",
        targetPinyin = "Tā jiāndìng de xuǎnzé le zìjǐ de mèngxiǎng",
        targetTranslation = "Dia dengan teguh memilih mimpinya sendiri.",
        sentenceWithBlank = "____ 坚定 地 选择 了 自己 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "梦想:mèngxiǎng", "地:de", "选择:xuǎnzé"),
        correctAnswer = "她,梦想",
        audioToSpeak = "她坚定地选择了自己的梦想"
    ),
    Exercise(
        id = "u187_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们坚决反对浪费粮食",
        targetPinyin = "Wǒmen jiānjué fǎnduì làngfèi liángshi",
        targetTranslation = "Kami dengan tegas menentang pemborosan makanan.",
        sentenceWithBlank = "____ 坚决 反对 浪费 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "粮食:liángshi", "坚决:jiānjué", "浪费:làngfèi"),
        correctAnswer = "我们,粮食",
        audioToSpeak = "我们坚决反对浪费粮食"
    ),
    Exercise(
        id = "u187_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚定",
        targetPinyin = "jiāndìng",
        targetTranslation = "teguh / mantap",
        correctAnswer = "teguh / mantap",
        audioToSpeak = "坚定",
        pictureOptions = listOf(
            PictureOption("u187_s1_p1_opt1_1", "teguh / mantap", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u187_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u187_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚决",
        targetPinyin = "jiānjué",
        targetTranslation = "tegas / bulat tekad",
        correctAnswer = "tegas / bulat tekad",
        audioToSpeak = "坚决",
        pictureOptions = listOf(
            PictureOption("u187_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u187_s1_p1_opt2_1", "tegas / bulat tekad", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u187_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u187_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇于",
        targetPinyin = "yǒngyú",
        targetTranslation = "berani untuk",
        correctAnswer = "berani untuk",
        audioToSpeak = "勇于",
        pictureOptions = listOf(
            PictureOption("u187_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u187_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u187_s1_p1_q3_pc1_opt3", "berani untuk", "", R.drawable.art_sport_fitness, true),
            PictureOption("u187_s1_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u187_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s1_p1_m3_1", "坚定", "jiāndìng", "teguh / mantap"),
            MatchPairItem("u187_s1_p1_m3_2", "坚决", "jiānjué", "tegas / bulat tekad"),
            MatchPairItem("u187_s1_p1_m3_3", "勇于", "yǒngyú", "berani untuk")
        )
    ),

    Exercise(
        id = "u187_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teguh / mantap",
        sentenceWithBlank = "坚定 (________)",
        targetHanzi = "坚定",
        targetPinyin = "jiāndìng",
        correctAnswer = "jianding",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "坚定"
    ),

    Exercise(
        id = "u187_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tegas / bulat tekad",
        sentenceWithBlank = "坚决 (________)",
        targetHanzi = "坚决",
        targetPinyin = "jiānjué",
        correctAnswer = "jianjue",
        keyboardKeys = listOf("j", "i", "a", "n", "u", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "坚决"
    ),

    Exercise(
        id = "u187_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 坚定 地 选择 了 自己 的 梦想",
        targetPinyin = "Tā jiāndìng de xuǎnzé le zìjǐ de mèngxiǎng",
        targetTranslation = "Dia dengan teguh memilih mimpinya sendiri.",
        correctAnswer = "Dia dengan teguh memilih mimpinya sendiri.",
        audioToSpeak = "她坚定地选择了自己的梦想",
        options = listOf(
            "Dia dengan teguh memilih mimpinya sendiri.",
            "Atlet itu menunjukkan semangat juang yang gigih.",
            "Rutin berolahraga membuat tubuhnya sangat kuat.",
            "Kita harus melihat hakikat masalah dengan jelas."
        )
    ),

    Exercise(
        id = "u187_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 坚决 反对 浪费 粮食",
        targetPinyin = "Wǒmen jiānjué fǎnduì làngfèi liángshi",
        targetTranslation = "Kami dengan tegas menentang pemborosan makanan.",
        correctAnswer = "Kami dengan tegas menentang pemborosan makanan.",
        illustrationRes = 0,
        audioToSpeak = "我们坚决反对浪费粮食",
        options = listOf(
            "Kami dengan tegas menentang pemborosan makanan.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Daya hidup rumput kecil sangat gigih.",
            "Jangan paksa anak belajar pelajaran yang tidak disukai."
        )
    ),

    Exercise(
        id = "u187_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dengan teguh memilih mimpinya sendiri.",
        targetHanzi = "她 坚定 地 选择 了 自己 的 梦想",
        targetPinyin = "Tā jiāndìng de xuǎnzé le zìjǐ de mèngxiǎng",
        wordChips = listOf("地:de", "梦想:mèngxiǎng", "她:Tā", "选择:xuǎnzé", "了:le", "自己:zìjǐ", "的:de", "坚定:jiāndìng"),
        correctAnswer = "她,坚定,地,选择,了,自己,的,梦想",
        illustrationRes = 0,
        audioToSpeak = "她坚定地选择了自己的梦想"
    ),

    Exercise(
        id = "u187_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami dengan tegas menentang pemborosan makanan.",
        targetHanzi = "我们 坚决 反对 浪费 粮食",
        targetPinyin = "Wǒmen jiānjué fǎnduì làngfèi liángshi",
        wordChips = listOf("坚决:jiānjué", "我们:Wǒmen", "浪费:làngfèi", "粮食:liángshi", "反对:fǎnduì"),
        correctAnswer = "我们,坚决,反对,浪费,粮食",
        audioToSpeak = "我们坚决反对浪费粮食"
    )
)

val bab187Stage1Part2Exercises = listOf(
    Exercise(
        id = "u187_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚决",
        targetPinyin = "jiānjué",
        targetTranslation = "tegas / bulat tekad",
        correctAnswer = "tegas / bulat tekad",
        audioToSpeak = "坚决",
        pictureOptions = listOf(
            PictureOption("u187_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u187_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u187_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u187_s1_p2_opt1_1", "tegas / bulat tekad", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u187_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勇于",
        targetPinyin = "yǒngyú",
        targetTranslation = "berani untuk",
        correctAnswer = "berani untuk",
        audioToSpeak = "勇于",
        pictureOptions = listOf(
            PictureOption("u187_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u187_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u187_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u187_s1_p2_opt2_1", "berani untuk", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u187_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚定",
        targetPinyin = "jiāndìng",
        targetTranslation = "teguh / mantap",
        correctAnswer = "teguh / mantap",
        audioToSpeak = "坚定",
        pictureOptions = listOf(
            PictureOption("u187_s1_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u187_s1_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s1_p2_q3_pc1_opt3", "teguh / mantap", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u187_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s1_p2_m3_1", "坚定", "jiāndìng", "teguh / mantap"),
            MatchPairItem("u187_s1_p2_m3_2", "坚决", "jiānjué", "tegas / bulat tekad"),
            MatchPairItem("u187_s1_p2_m3_3", "勇于", "yǒngyú", "berani untuk")
        )
    ),

    Exercise(
        id = "u187_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tegas / bulat tekad",
        sentenceWithBlank = "坚决 (________)",
        targetHanzi = "坚决",
        targetPinyin = "jiānjué",
        correctAnswer = "jianjue",
        keyboardKeys = listOf("j", "i", "a", "n", "u", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "坚决"
    ),

    Exercise(
        id = "u187_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berani untuk",
        sentenceWithBlank = "勇于 (________)",
        targetHanzi = "勇于",
        targetPinyin = "yǒngyú",
        correctAnswer = "yongyu",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "勇于"
    ),

    Exercise(
        id = "u187_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "要 勇于 承认 自己 的 错误",
        targetPinyin = "Yào yǒngyú chéngrèn zìjǐ de cuòwù",
        targetTranslation = "Harus berani mengakui kesalahan sendiri.",
        correctAnswer = "Harus berani mengakui kesalahan sendiri.",
        audioToSpeak = "要勇于承认自己的错误",
        options = listOf(
            "Harus berani mengakui kesalahan sendiri.",
            "Rutin berolahraga membuat tubuhnya sangat kuat.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Daya hidup rumput kecil sangat gigih."
        )
    ),

    Exercise(
        id = "u187_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 眼神 非常 坚定",
        targetPinyin = "Tā de yǎnshén fēicháng jiāndìng",
        targetTranslation = "Tatapan matanya sangat teguh.",
        correctAnswer = "Tatapan matanya sangat teguh.",
        illustrationRes = 0,
        audioToSpeak = "他的眼神非常坚定",
        options = listOf(
            "Tatapan matanya sangat teguh.",
            "Daya hidup rumput kecil sangat gigih.",
            "Jangan paksa anak belajar pelajaran yang tidak disukai.",
            "Kalau terlalu lelah jangan memaksakan diri."
        )
    ),

    Exercise(
        id = "u187_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harus berani mengakui kesalahan sendiri.",
        targetHanzi = "要 勇于 承认 自己 的 错误",
        targetPinyin = "Yào yǒngyú chéngrèn zìjǐ de cuòwù",
        wordChips = listOf("勇于:yǒngyú", "的:de", "自己:zìjǐ", "要:Yào", "承认:chéngrèn", "错误:cuòwù"),
        correctAnswer = "要,勇于,承认,自己,的,错误",
        illustrationRes = 0,
        audioToSpeak = "要勇于承认自己的错误"
    ),

    Exercise(
        id = "u187_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tatapan matanya sangat teguh.",
        targetHanzi = "他 的 眼神 非常 坚定",
        targetPinyin = "Tā de yǎnshén fēicháng jiāndìng",
        wordChips = listOf("非常:fēicháng", "的:de", "他:Tā", "坚定:jiāndìng", "眼神:yǎnshén"),
        correctAnswer = "他,的,眼神,非常,坚定",
        audioToSpeak = "他的眼神非常坚定"
    )
)
