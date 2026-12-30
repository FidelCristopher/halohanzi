package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 268 - Stage 6: Permulaan, Pikiran & Satu Jam
 * Kosakata: 开头 (kāitóu), 头脑 (tóunǎo), 钟头 (zhōngtóu)
 */

val bab268Stage6Part1Exercises = listOf(
    Exercise(
        id = "u268_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "万事开头难迈出第一步就成功一半",
        targetPinyin = "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn",
        targetTranslation = "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
        dialogueSpeakerText = "遇到紧急情况一定要保持清醒的头脑",
        dialogueSpeakerPinyin = "Yùdào jǐnjí qíngkuàng yídìngyào bǎochí qīngxǐng de tóunǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("迈出:màichū", "一半:yíbàn", "开头:kāitóu", "第一步:dìyībù", "就:jiù", "万事:Wànshì", "成功:chénggōng", "难:nán"),
        correctAnswer = "万事,开头,难,迈出,第一步,就,成功,一半",
        audioToSpeak = "万事开头难迈出第一步就成功一半。"
    ),
    Exercise(
        id = "u268_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到紧急情况一定要保持清醒的头脑",
        targetPinyin = "Yùdào jǐnjí qíngkuàng yídìngyào bǎochí qīngxǐng de tóunǎo",
        targetTranslation = "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih.",
        dialogueSpeakerText = "万事开头难迈出第一步就成功一半",
        dialogueSpeakerPinyin = "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "清醒:qīngxǐng", "头脑:tóunǎo", "一定要:yídìngyào", "情况:qíngkuàng", "遇到:Yùdào", "紧急:jǐnjí", "保持:bǎochí"),
        correctAnswer = "遇到,紧急,情况,一定要,保持,清醒,的,头脑",
        audioToSpeak = "遇到紧急情况一定要保持清醒的头脑。"
    ),
    Exercise(
        id = "u268_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "万事开头难迈出第一步就成功一半",
        targetPinyin = "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn",
        targetTranslation = "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
        sentenceWithBlank = "____ 开头 难 迈出 第一步 就 成功 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("万事:Wànshì", "一半:yíbàn", "迈出:màichū", "开头:kāitóu"),
        correctAnswer = "万事,一半",
        audioToSpeak = "万事开头难迈出第一步就成功一半。"
    ),
    Exercise(
        id = "u268_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到紧急情况一定要保持清醒的头脑",
        targetPinyin = "Yùdào jǐnjí qíngkuàng yídìngyào bǎochí qīngxǐng de tóunǎo",
        targetTranslation = "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih.",
        sentenceWithBlank = "____ 紧急 情况 一定要 保持 清醒 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "头脑:tóunǎo", "的:de", "清醒:qīngxǐng"),
        correctAnswer = "遇到,头脑",
        audioToSpeak = "遇到紧急情况一定要保持清醒的头脑。"
    ),
    Exercise(
        id = "u268_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开头",
        targetPinyin = "kāitóu",
        targetTranslation = "permulaan / awal",
        correctAnswer = "permulaan / awal",
        audioToSpeak = "开头",
        pictureOptions = listOf(
            PictureOption("u268_s6_p1_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s6_p1_p1_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u268_s6_p1_p1_1", "permulaan / awal", "", R.drawable.art_nature_flower, true),
            PictureOption("u268_s6_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u268_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头脑",
        targetPinyin = "tóunǎo",
        targetTranslation = "pikiran / otak",
        correctAnswer = "pikiran / otak",
        audioToSpeak = "头脑",
        pictureOptions = listOf(
            PictureOption("u268_s6_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u268_s6_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u268_s6_p1_p2_1", "pikiran / otak", "", R.drawable.art_action_think, true),
            PictureOption("u268_s6_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u268_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s6_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u268_s6_p1_q3_pc1_opt1", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s6_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u268_s6_p1_q3_pc1_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u268_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s6_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u268_s6_p1_q3_pc2_opt2", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s6_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s6_p1_q3_pc2_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u268_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s6_p1_q3_1", "开头", "kāitóu", "permulaan / awal"),
            MatchPairItem("u268_s6_p1_q3_2", "头脑", "tóunǎo", "pikiran / otak"),
            MatchPairItem("u268_s6_p1_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s6_p1_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permulaan / awal",
        sentenceWithBlank = "开头 (________)",
        targetHanzi = "开头",
        targetPinyin = "kāitóu",
        correctAnswer = "kaitou",
        keyboardKeys = listOf("k", "a", "i", "t", "o", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "开头"
    ),
    Exercise(
        id = "u268_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pikiran / otak",
        sentenceWithBlank = "头脑 (________)",
        targetHanzi = "头脑",
        targetPinyin = "tóunǎo",
        correctAnswer = "tounao",
        keyboardKeys = listOf("t", "o", "u", "n", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "头脑"
    ),
    Exercise(
        id = "u268_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "万事 开头 难 迈出 第一步 就 成功 一半",
        targetPinyin = "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn",
        targetTranslation = "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
        options = listOf(
            "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
        audioToSpeak = "万事开头难迈出第一步就成功一半。"
    ),
    Exercise(
        id = "u268_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 紧急 情况 一定要 保持 清醒 的 头脑",
        targetPinyin = "Yùdào jǐnjí qíngkuàng yídìngyào bǎochí qīngxǐng de tóunǎo",
        targetTranslation = "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih.",
        options = listOf(
            "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih.",
        audioToSpeak = "遇到紧急情况一定要保持清醒的头脑。"
    ),
    Exercise(
        id = "u268_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "万事 开头 难 迈出 第一步 就 成功 一半",
        targetPinyin = "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn",
        targetTranslation = "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
        sentenceWithBlank = "Segala sesuatu sulit di ________, melangkah pertama sudah setengah berhasil.",
        options = listOf("permulaan", "sangat amat", "hebat", "ekstrem"),
        correctAnswer = "permulaan",
        audioToSpeak = "万事开头难迈出第一步就成功一半。"
    ),
    Exercise(
        id = "u268_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Segala sesuatu sulit di permulaan, melangkah pertama sudah setengah berhasil.",
        targetHanzi = "万事 开头 难 迈出 第一步 就 成功 一半",
        targetPinyin = "Wànshì kāitóu nán màichū dìyībù jiù chénggōng yíbàn",
        wordChips = listOf("迈出:màichū", "一半:yíbàn", "开头:kāitóu", "第一步:dìyībù", "就:jiù", "万事:Wànshì", "成功:chénggōng", "难:nán"),
        correctAnswer = "万事,开头,难,迈出,第一步,就,成功,一半",
        illustrationRes = 0,
        audioToSpeak = "万事开头难迈出第一步就成功一半。"
    ),
    Exercise(
        id = "u268_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat menghadapi situasi darurat, harus menjaga pikiran tetap jernih.",
        targetHanzi = "遇到 紧急 情况 一定要 保持 清醒 的 头脑",
        targetPinyin = "Yùdào jǐnjí qíngkuàng yídìngyào bǎochí qīngxǐng de tóunǎo",
        wordChips = listOf("的:de", "清醒:qīngxǐng", "头脑:tóunǎo", "一定要:yídìngyào", "情况:qíngkuàng", "遇到:Yùdào", "紧急:jǐnjí", "保持:bǎochí"),
        correctAnswer = "遇到,紧急,情况,一定要,保持,清醒,的,头脑",
        audioToSpeak = "遇到紧急情况一定要保持清醒的头脑。"
    )
)

val bab268Stage6Part2Exercises = listOf(
    Exercise(
        id = "u268_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头脑",
        targetPinyin = "tóunǎo",
        targetTranslation = "pikiran / otak",
        correctAnswer = "pikiran / otak",
        audioToSpeak = "头脑",
        pictureOptions = listOf(
            PictureOption("u268_s6_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u268_s6_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u268_s6_p2_p1_1", "pikiran / otak", "", R.drawable.art_action_think, true),
            PictureOption("u268_s6_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u268_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "钟头",
        targetPinyin = "zhōngtóu",
        targetTranslation = "jam (durasi)",
        correctAnswer = "jam (durasi)",
        audioToSpeak = "钟头",
        pictureOptions = listOf(
            PictureOption("u268_s6_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u268_s6_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u268_s6_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u268_s6_p2_p2_1", "jam (durasi)", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u268_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极为",
        targetPinyin = "jíwéi",
        targetTranslation = "sangat amat",
        correctAnswer = "sangat amat",
        audioToSpeak = "极为",
        pictureOptions = listOf(
            PictureOption("u268_s6_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u268_s6_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u268_s6_p2_q3_pc1_opt3", "sangat amat", "", R.drawable.art_edu_study, true),
            PictureOption("u268_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u268_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "极端",
        targetPinyin = "jíduān",
        targetTranslation = "ekstrem",
        correctAnswer = "ekstrem",
        audioToSpeak = "极端",
        pictureOptions = listOf(
            PictureOption("u268_s6_p2_q3_pc2_opt1", "ekstrem", "", R.drawable.art_tour_travel, true),
            PictureOption("u268_s6_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u268_s6_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u268_s6_p2_q3_pc2_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u268_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u268_s6_p2_q3_1", "头脑", "tóunǎo", "pikiran / otak"),
            MatchPairItem("u268_s6_p2_q3_2", "钟头", "zhōngtóu", "jam (durasi)"),
            MatchPairItem("u268_s6_p2_q3_3", "极为", "jíwéi", "sangat amat"),
            MatchPairItem("u268_s6_p2_q3_4", "极端", "jíduān", "ekstrem")
        )
    ),
    Exercise(
        id = "u268_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pikiran / otak",
        sentenceWithBlank = "头脑 (________)",
        targetHanzi = "头脑",
        targetPinyin = "tóunǎo",
        correctAnswer = "tounao",
        keyboardKeys = listOf("t", "o", "u", "n", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "头脑"
    ),
    Exercise(
        id = "u268_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam (durasi)",
        sentenceWithBlank = "钟头 (________)",
        targetHanzi = "钟头",
        targetPinyin = "zhōngtóu",
        correctAnswer = "zhongtou",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "t", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "钟头"
    ),
    Exercise(
        id = "u268_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从家坐 地铁 到 机场 大约 需要 一个 钟头",
        targetPinyin = "Cóngjiāzuò dìtiě dào jīchǎng dàyuē xūyào yígè zhōngtóu",
        targetTranslation = "Dari rumah naik MRT ke bandara butuh sekitar satu jam.",
        options = listOf(
            "Dari rumah naik MRT ke bandara butuh sekitar satu jam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dari rumah naik MRT ke bandara butuh sekitar satu jam.",
        audioToSpeak = "从家坐地铁到机场大约需要一个钟头。"
    ),
    Exercise(
        id = "u268_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 悬疑 电影 的 开头 非常 吸引 观众",
        targetPinyin = "Zhèbù xuányí diànyǐng de kāitóu fēicháng xīyǐn guānzhòng",
        targetTranslation = "Bagian awal film misteri ini sangat memikat penonton.",
        options = listOf(
            "Bagian awal film misteri ini sangat memikat penonton.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bagian awal film misteri ini sangat memikat penonton.",
        audioToSpeak = "这部悬疑电影的开头非常吸引观众。"
    ),
    Exercise(
        id = "u268_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "从家坐 地铁 到 机场 大约 需要 一个 钟头",
        targetPinyin = "Cóngjiāzuò dìtiě dào jīchǎng dàyuē xūyào yígè zhōngtóu",
        targetTranslation = "Dari rumah naik MRT ke bandara butuh sekitar satu jam.",
        sentenceWithBlank = "Arti dari 「头脑」 adalah ________.",
        options = listOf("sangat amat", "ekstrem", "hebat", "pikiran"),
        correctAnswer = "pikiran",
        audioToSpeak = "从家坐地铁到机场大约需要一个钟头。"
    ),
    Exercise(
        id = "u268_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari rumah naik MRT ke bandara butuh sekitar satu jam.",
        targetHanzi = "从家坐 地铁 到 机场 大约 需要 一个 钟头",
        targetPinyin = "Cóngjiāzuò dìtiě dào jīchǎng dàyuē xūyào yígè zhōngtóu",
        wordChips = listOf("地铁:dìtiě", "需要:xūyào", "到:dào", "机场:jīchǎng", "一个:yígè", "从家坐:Cóngjiāzuò", "大约:dàyuē", "钟头:zhōngtóu"),
        correctAnswer = "从家坐,地铁,到,机场,大约,需要,一个,钟头",
        illustrationRes = 0,
        audioToSpeak = "从家坐地铁到机场大约需要一个钟头。"
    ),
    Exercise(
        id = "u268_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bagian awal film misteri ini sangat memikat penonton.",
        targetHanzi = "这部 悬疑 电影 的 开头 非常 吸引 观众",
        targetPinyin = "Zhèbù xuányí diànyǐng de kāitóu fēicháng xīyǐn guānzhòng",
        wordChips = listOf("这部:Zhèbù", "吸引:xīyǐn", "悬疑:xuányí", "非常:fēicháng", "观众:guānzhòng", "开头:kāitóu", "的:de", "电影:diànyǐng"),
        correctAnswer = "这部,悬疑,电影,的,开头,非常,吸引,观众",
        audioToSpeak = "这部悬疑电影的开头非常吸引观众。"
    )
)
