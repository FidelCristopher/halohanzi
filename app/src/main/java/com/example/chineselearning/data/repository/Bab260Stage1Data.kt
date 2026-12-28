package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 1: Peradaban, Artefak & Situs Bersejarah
 * Kosakata: 文明 (wénmíng), 文物 (wénwù), 古迹 (gǔjì)
 */

val bab260Stage1Part1Exercises = listOf(
    Exercise(
        id = "u260_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s1_p1_p1_1", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s1_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u260_s1_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u260_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u260_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s1_p1_p2_1", "benda cagar budaya / artefak", "", R.drawable.art_edu_study, true),
            PictureOption("u260_s1_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u260_s1_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u260_s1_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u260_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s1_p1_q3_1", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s1_p1_q3_2", "文物", "wénwù", "benda cagar budaya / artefak"),
            MatchPairItem("u260_s1_p1_q3_3", "古迹", "gǔjì", "situs bersejarah"),
            MatchPairItem("u260_s1_p1_q3_4", "朝代", "cháodài", "dinasti")
        )
    ),
    Exercise(
        id = "u260_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peradaban / beradab",
        sentenceWithBlank = "文明 (________)",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        correctAnswer = "wenming",
        keyboardKeys = listOf("w", "e", "n", "m", "i", "g", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "文明"
    ),
    Exercise(
        id = "u260_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda cagar budaya / artefak",
        sentenceWithBlank = "文物 (________)",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        correctAnswer = "wenwu",
        keyboardKeys = listOf("w", "e", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "文物"
    ),
    Exercise(
        id = "u260_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外出 旅游 时 我们 要 做到 文明 游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        options = listOf(
            "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 里 珍藏 着 许多 精美的 古代 文物",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        targetTranslation = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        options = listOf(
            "Di museum tersimpan banyak artefak kuno yang sangat indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        audioToSpeak = "博物馆里珍藏着许多精美的古代文物。"
    ),
    Exercise(
        id = "u260_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "外出 旅游 时 我们 要 做到 文明 游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        sentenceWithBlank = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab. (arti 文明 = ________)",
        options = listOf("peradaban", "benda cagar budaya", "situs bersejarah", "dinasti"),
        correctAnswer = "peradaban",
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berwisata, kita harus menjaga sikap berwisata yang beradab.",
        targetHanzi = "外出 旅游 时 我们 要 做到 文明 游览",
        targetPinyin = "Wàichū lǚyóu shí wǒmen yào zuòdào wénmíng yóulǎn",
        wordChips = listOf("外出:Wàichū", "旅游:lǚyóu", "时:shí", "我们:wǒmen", "要:yào", "做到:zuòdào", "文明:wénmíng", "游览:yóulǎn"),
        correctAnswer = "外出,旅游,时,我们,要,做到,文明,游览",
        illustrationRes = 0,
        audioToSpeak = "外出旅游时我们要做到文明游览。"
    ),
    Exercise(
        id = "u260_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di museum tersimpan banyak artefak kuno yang sangat indah.",
        targetHanzi = "博物馆 里 珍藏 着 许多 精美的 古代 文物",
        targetPinyin = "Bówùguǎn lǐ zhēncáng zhe xǔduō jīngměide gǔdài wénwù",
        wordChips = listOf("博物馆:Bówùguǎn", "里:lǐ", "珍藏:zhēncáng", "着:zhe", "许多:xǔduō", "精美的:jīngměide", "古代:gǔdài", "文物:wénwù"),
        correctAnswer = "博物馆,里,珍藏,着,许多,精美的,古代,文物",
        audioToSpeak = "博物馆里珍藏着许多精美的古代文物。"
    )
)

val bab260Stage1Part2Exercises = listOf(
    Exercise(
        id = "u260_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s1_p2_p1_1", "benda cagar budaya / artefak", "", R.drawable.art_tour_travel, true),
            PictureOption("u260_s1_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u260_s1_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u260_s1_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u260_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古迹",
        targetPinyin = "gǔjì",
        targetTranslation = "situs bersejarah",
        correctAnswer = "situs bersejarah",
        audioToSpeak = "古迹",
        pictureOptions = listOf(
            PictureOption("u260_s1_p2_p2_1", "situs bersejarah", "", R.drawable.art_two_friends, true),
            PictureOption("u260_s1_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u260_s1_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u260_s1_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u260_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s1_p2_q3_1", "文物", "wénwù", "benda cagar budaya / artefak"),
            MatchPairItem("u260_s1_p2_q3_2", "古迹", "gǔjì", "situs bersejarah"),
            MatchPairItem("u260_s1_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s1_p2_q3_4", "朝代", "cháodài", "dinasti")
        )
    ),
    Exercise(
        id = "u260_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benda cagar budaya / artefak",
        sentenceWithBlank = "文物 (________)",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        correctAnswer = "wenwu",
        keyboardKeys = listOf("w", "e", "n", "u", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "文物"
    ),
    Exercise(
        id = "u260_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situs bersejarah",
        sentenceWithBlank = "古迹 (________)",
        targetHanzi = "古迹",
        targetPinyin = "gǔjì",
        correctAnswer = "guji",
        keyboardKeys = listOf("g", "u", "j", "i", "a", "e", "o", "b", "d", "h", "l", "m"),
        audioToSpeak = "古迹"
    ),
    Exercise(
        id = "u260_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹",
        targetPinyin = "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì",
        targetTranslation = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        options = listOf(
            "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        audioToSpeak = "西安拥有兵马俑等众多著名的名胜古迹。"
    ),
    Exercise(
        id = "u260_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参观 展览 时 请 勿 触摸 珍贵 文物",
        targetPinyin = "Cānguān zhǎnlǎn shí qǐng wù chùmō zhēnguì wénwù",
        targetTranslation = "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
        options = listOf(
            "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
        audioToSpeak = "参观展览时请勿触摸珍贵文物。"
    ),
    Exercise(
        id = "u260_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹",
        targetPinyin = "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì",
        targetTranslation = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        sentenceWithBlank = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota. (arti 文物 = ________)",
        options = listOf("benda cagar budaya", "peradaban", "situs bersejarah", "dinasti"),
        correctAnswer = "benda cagar budaya",
        audioToSpeak = "西安拥有兵马俑等众多著名的名胜古迹。"
    ),
    Exercise(
        id = "u260_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Xi'an memiliki banyak situs bersejarah terkenal seperti Prajurit Terakota.",
        targetHanzi = "西安 拥有 兵马俑 等 众多 著名的 名胜 古迹",
        targetPinyin = "Xī'ān yōngyǒu Bīngmǎyǒng děng zhòngduō zhùmíngde míngshèng gǔjì",
        wordChips = listOf("西安:Xī'ān", "拥有:yōngyǒu", "兵马俑:Bīngmǎyǒng", "等:děng", "众多:zhòngduō", "著名的:zhùmíngde", "名胜:míngshèng", "古迹:gǔjì"),
        correctAnswer = "西安,拥有,兵马俑,等,众多,著名的,名胜,古迹",
        illustrationRes = 0,
        audioToSpeak = "西安拥有兵马俑等众多著名的名胜古迹。"
    ),
    Exercise(
        id = "u260_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat mengunjungi pameran, mohon jangan menyentuh artefak berharga.",
        targetHanzi = "参观 展览 时 请 勿 触摸 珍贵 文物",
        targetPinyin = "Cānguān zhǎnlǎn shí qǐng wù chùmō zhēnguì wénwù",
        wordChips = listOf("参观:Cānguān", "展览:zhǎnlǎn", "时:shí", "请:qǐng", "勿:wù", "触摸:chùmō", "珍贵:zhēnguì", "文物:wénwù"),
        correctAnswer = "参观,展览,时,请,勿,触摸,珍贵,文物",
        audioToSpeak = "参观展览时请勿触摸珍贵文物。"
    )
)
