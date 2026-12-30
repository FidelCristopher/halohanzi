package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 254 - Stage 7: Gelap & Menelan
 * Kosakata: 黑暗 (hēi'àn), 吞 (tūn)
 */

val bab254Stage7Part1Exercises = listOf(
    Exercise(
        id = "u254_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "停电时房间一片黑暗我们点了蜡烛",
        targetPinyin = "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú",
        targetTranslation = "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
        dialogueSpeakerText = "吃东西要慢慢嚼别一口吞下去",
        dialogueSpeakerPinyin = "Chī dōngxi yào mànmàn jiáobié yìkǒu tūn xiàqù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "我们:wǒmen", "点了:diǎnle", "停电:Tíngdiàn", "房间:fángjiān", "黑暗:hēi'àn", "一片:yípiàn", "蜡烛:làzhú"),
        correctAnswer = "停电,时,房间,一片,黑暗,我们,点了,蜡烛",
        audioToSpeak = "停电时房间一片黑暗我们点了蜡烛。"
    ),
    Exercise(
        id = "u254_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃东西要慢慢嚼别一口吞下去",
        targetPinyin = "Chī dōngxi yào mànmàn jiáobié yìkǒu tūn xiàqù",
        targetTranslation = "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus.",
        dialogueSpeakerText = "停电时房间一片黑暗我们点了蜡烛",
        dialogueSpeakerPinyin = "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:Chī", "要:yào", "东西:dōngxi", "下去:xiàqù", "一口:yìkǒu", "慢慢:mànmàn", "嚼别:jiáobié", "吞:tūn"),
        correctAnswer = "吃,东西,要,慢慢,嚼别,一口,吞,下去",
        audioToSpeak = "吃东西要慢慢嚼别一口吞下去。"
    ),
    Exercise(
        id = "u254_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "停电时房间一片黑暗我们点了蜡烛",
        targetPinyin = "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú",
        targetTranslation = "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
        sentenceWithBlank = "____ 时 房间 一片 黑暗 我们 点了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("停电:Tíngdiàn", "蜡烛:làzhú", "时:shí", "我们:wǒmen"),
        correctAnswer = "停电,蜡烛",
        audioToSpeak = "停电时房间一片黑暗我们点了蜡烛。"
    ),
    Exercise(
        id = "u254_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃东西要慢慢嚼别一口吞下去",
        targetPinyin = "Chī dōngxi yào mànmàn jiáobié yìkǒu tūn xiàqù",
        targetTranslation = "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus.",
        sentenceWithBlank = "____ 东西 要 慢慢 嚼别 一口 吞 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃:Chī", "下去:xiàqù", "要:yào", "东西:dōngxi"),
        correctAnswer = "吃,下去",
        audioToSpeak = "吃东西要慢慢嚼别一口吞下去。"
    ),
    Exercise(
        id = "u254_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑暗",
        targetPinyin = "hēi'àn",
        targetTranslation = "gelap gulita",
        correctAnswer = "gelap gulita",
        audioToSpeak = "黑暗",
        pictureOptions = listOf(
            PictureOption("u254_s7_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u254_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u254_s7_p1_p1_1", "gelap gulita", "", R.drawable.art_sun_morning, true),
            PictureOption("u254_s7_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u254_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吞",
        targetPinyin = "tūn",
        targetTranslation = "menelan",
        correctAnswer = "menelan",
        audioToSpeak = "吞",
        pictureOptions = listOf(
            PictureOption("u254_s7_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u254_s7_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u254_s7_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s7_p1_p2_1", "menelan", "", R.drawable.art_action_eat, true)
        )
    ),
    Exercise(
        id = "u254_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s7_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u254_s7_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u254_s7_p1_q3_pc1_opt3", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s7_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u254_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s7_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s7_p1_q3_pc2_opt4", "salah paham", "", R.drawable.art_edu_study, true),
            PictureOption("u254_s7_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u254_s7_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u254_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s7_p1_q3_1", "黑暗", "hēi'àn", "gelap gulita"),
            MatchPairItem("u254_s7_p1_q3_2", "吞", "tūn", "menelan"),
            MatchPairItem("u254_s7_p1_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s7_p1_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelap gulita",
        sentenceWithBlank = "黑暗 (________)",
        targetHanzi = "黑暗",
        targetPinyin = "hēi'àn",
        correctAnswer = "heian",
        keyboardKeys = listOf("h", "e", "i", "a", "n", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "黑暗"
    ),
    Exercise(
        id = "u254_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menelan",
        sentenceWithBlank = "吞 (________)",
        targetHanzi = "吞",
        targetPinyin = "tūn",
        correctAnswer = "tun",
        keyboardKeys = listOf("t", "u", "n", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "吞"
    ),
    Exercise(
        id = "u254_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "停电 时 房间 一片 黑暗 我们 点了 蜡烛",
        targetPinyin = "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú",
        targetTranslation = "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
        options = listOf(
            "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
        audioToSpeak = "停电时房间一片黑暗我们点了蜡烛。"
    ),
    Exercise(
        id = "u254_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 东西 要 慢慢 嚼别 一口 吞 下去",
        targetPinyin = "Chī dōngxi yào mànmàn jiáobié yìkǒu tūn xiàqù",
        targetTranslation = "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus.",
        options = listOf(
            "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus.",
        audioToSpeak = "吃东西要慢慢嚼别一口吞下去。"
    ),
    Exercise(
        id = "u254_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "停电 时 房间 一片 黑暗 我们 点了 蜡烛",
        targetPinyin = "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú",
        targetTranslation = "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
        sentenceWithBlank = "Saat mati lampu kamar ________, kami menyalakan lilin.",
        options = listOf("krisis", "sukses sempurna", "gelap gulita", "salah paham"),
        correctAnswer = "gelap gulita",
        audioToSpeak = "停电时房间一片黑暗我们点了蜡烛。"
    ),
    Exercise(
        id = "u254_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mati lampu kamar gelap gulita, kami menyalakan lilin.",
        targetHanzi = "停电 时 房间 一片 黑暗 我们 点了 蜡烛",
        targetPinyin = "Tíngdiàn shí fángjiān yípiàn hēi'àn wǒmen diǎnle làzhú",
        wordChips = listOf("时:shí", "我们:wǒmen", "点了:diǎnle", "停电:Tíngdiàn", "房间:fángjiān", "黑暗:hēi'àn", "一片:yípiàn", "蜡烛:làzhú"),
        correctAnswer = "停电,时,房间,一片,黑暗,我们,点了,蜡烛",
        illustrationRes = 0,
        audioToSpeak = "停电时房间一片黑暗我们点了蜡烛。"
    ),
    Exercise(
        id = "u254_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Makan harus dikunyah pelan, jangan langsung ditelan sekaligus.",
        targetHanzi = "吃 东西 要 慢慢 嚼别 一口 吞 下去",
        targetPinyin = "Chī dōngxi yào mànmàn jiáobié yìkǒu tūn xiàqù",
        wordChips = listOf("吃:Chī", "要:yào", "东西:dōngxi", "下去:xiàqù", "一口:yìkǒu", "慢慢:mànmàn", "嚼别:jiáobié", "吞:tūn"),
        correctAnswer = "吃,东西,要,慢慢,嚼别,一口,吞,下去",
        audioToSpeak = "吃东西要慢慢嚼别一口吞下去。"
    )
)

val bab254Stage7Part2Exercises = listOf(
    Exercise(
        id = "u254_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑暗",
        targetPinyin = "hēi'àn",
        targetTranslation = "gelap gulita",
        correctAnswer = "gelap gulita",
        audioToSpeak = "黑暗",
        pictureOptions = listOf(
            PictureOption("u254_s7_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u254_s7_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u254_s7_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s7_p2_p1_1", "gelap gulita", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u254_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吞",
        targetPinyin = "tūn",
        targetTranslation = "menelan",
        correctAnswer = "menelan",
        audioToSpeak = "吞",
        pictureOptions = listOf(
            PictureOption("u254_s7_p2_p2_1", "menelan", "", R.drawable.art_action_eat, true),
            PictureOption("u254_s7_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u254_s7_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u254_s7_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u254_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "危机",
        targetPinyin = "wēijī",
        targetTranslation = "krisis",
        correctAnswer = "krisis",
        audioToSpeak = "危机",
        pictureOptions = listOf(
            PictureOption("u254_s7_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u254_s7_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u254_s7_p2_q3_pc1_opt3", "krisis", "", R.drawable.art_med_emergency, true),
            PictureOption("u254_s7_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u254_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误解",
        targetPinyin = "wùjiě",
        targetTranslation = "salah paham",
        correctAnswer = "salah paham",
        audioToSpeak = "误解",
        pictureOptions = listOf(
            PictureOption("u254_s7_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u254_s7_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u254_s7_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u254_s7_p2_q3_pc2_opt1", "salah paham", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u254_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u254_s7_p2_q3_1", "黑暗", "hēi'àn", "gelap gulita"),
            MatchPairItem("u254_s7_p2_q3_2", "吞", "tūn", "menelan"),
            MatchPairItem("u254_s7_p2_q3_3", "危机", "wēijī", "krisis"),
            MatchPairItem("u254_s7_p2_q3_4", "误解", "wùjiě", "salah paham")
        )
    ),
    Exercise(
        id = "u254_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelap gulita",
        sentenceWithBlank = "黑暗 (________)",
        targetHanzi = "黑暗",
        targetPinyin = "hēi'àn",
        correctAnswer = "heian",
        keyboardKeys = listOf("h", "e", "i", "a", "n", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "黑暗"
    ),
    Exercise(
        id = "u254_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menelan",
        sentenceWithBlank = "吞 (________)",
        targetHanzi = "吞",
        targetPinyin = "tūn",
        correctAnswer = "tun",
        keyboardKeys = listOf("t", "u", "n", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "吞"
    ),
    Exercise(
        id = "u254_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 药片 时配 温水 会更 容易 吞 下",
        targetPinyin = "Chī yàopiàn shípèi wēnshuǐ huìgèng róngyì tūn xià",
        targetTranslation = "Minum tablet obat dengan air hangat membuatnya lebih mudah ditelan.",
        options = listOf(
            "Minum tablet obat dengan air hangat membuatnya lebih mudah ditelan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum tablet obat dengan air hangat membuatnya lebih mudah ditelan.",
        audioToSpeak = "吃药片时配温水会更容易吞下。"
    ),
    Exercise(
        id = "u254_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "隧道 里 虽然 黑暗 但 很快 就 走出去了",
        targetPinyin = "Suìdào lǐ suīrán hēi'àn dàn hěnkuài jiù zǒuchūqùle",
        targetTranslation = "Meski di dalam terowongan gelap, kita segera keluar dari sana.",
        options = listOf(
            "Meski di dalam terowongan gelap, kita segera keluar dari sana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski di dalam terowongan gelap, kita segera keluar dari sana.",
        audioToSpeak = "隧道里虽然黑暗但很快就走出去了。"
    ),
    Exercise(
        id = "u254_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "吃 药片 时配 温水 会更 容易 吞 下",
        targetPinyin = "Chī yàopiàn shípèi wēnshuǐ huìgèng róngyì tūn xià",
        targetTranslation = "Minum tablet obat dengan air hangat membuatnya lebih mudah ditelan.",
        sentenceWithBlank = "Arti dari 「黑暗」 adalah ________.",
        options = listOf("sukses sempurna", "salah paham", "krisis", "gelap gulita"),
        correctAnswer = "gelap gulita",
        audioToSpeak = "吃药片时配温水会更容易吞下。"
    ),
    Exercise(
        id = "u254_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum tablet obat dengan air hangat membuatnya lebih mudah ditelan.",
        targetHanzi = "吃 药片 时配 温水 会更 容易 吞 下",
        targetPinyin = "Chī yàopiàn shípèi wēnshuǐ huìgèng róngyì tūn xià",
        wordChips = listOf("时配:shípèi", "药片:yàopiàn", "吞:tūn", "温水:wēnshuǐ", "会更:huìgèng", "下:xià", "容易:róngyì", "吃:Chī"),
        correctAnswer = "吃,药片,时配,温水,会更,容易,吞,下",
        illustrationRes = 0,
        audioToSpeak = "吃药片时配温水会更容易吞下。"
    ),
    Exercise(
        id = "u254_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meski di dalam terowongan gelap, kita segera keluar dari sana.",
        targetHanzi = "隧道 里 虽然 黑暗 但 很快 就 走出去了",
        targetPinyin = "Suìdào lǐ suīrán hēi'àn dàn hěnkuài jiù zǒuchūqùle",
        wordChips = listOf("黑暗:hēi'àn", "里:lǐ", "虽然:suīrán", "就:jiù", "走出去了:zǒuchūqùle", "很快:hěnkuài", "隧道:Suìdào", "但:dàn"),
        correctAnswer = "隧道,里,虽然,黑暗,但,很快,就,走出去了",
        audioToSpeak = "隧道里虽然黑暗但很快就走出去了。"
    )
)
