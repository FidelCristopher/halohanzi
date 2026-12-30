package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 244 - Stage 4: Meniru, Model Peraga & Miniatur
 * Kosakata: 模仿 (mófǎng), 模特儿 (mótèr), 模型 (móxíng)
 */

val bab244Stage4Part1Exercises = listOf(
    Exercise(
        id = "u244_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学外语时多模仿母语者的发音",
        targetPinyin = "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn",
        targetTranslation = "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
        dialogueSpeakerText = "时装周舞台上的模特儿走得很有自信",
        dialogueSpeakerPinyin = "Shízhuāngzhōu wǔtái shàng de mótèr zǒude hěnyǒu zìxìn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "模仿:mófǎng", "母语者:mǔyǔzhě", "外语:wàiyǔ", "发音:fāyīn", "的:de", "学:Xué", "多:duō"),
        correctAnswer = "学,外语,时,多,模仿,母语者,的,发音",
        audioToSpeak = "学外语时多模仿母语者的发音。"
    ),
    Exercise(
        id = "u244_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时装周舞台上的模特儿走得很有自信",
        targetPinyin = "Shízhuāngzhōu wǔtái shàng de mótèr zǒude hěnyǒu zìxìn",
        targetTranslation = "Model di panggung pekan mode berjalan dengan sangat percaya diri.",
        dialogueSpeakerText = "学外语时多模仿母语者的发音",
        dialogueSpeakerPinyin = "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上:shàng", "时装周:Shízhuāngzhōu", "舞台:wǔtái", "的:de", "模特儿:mótèr", "走得:zǒude", "很有:hěnyǒu", "自信:zìxìn"),
        correctAnswer = "时装周,舞台,上,的,模特儿,走得,很有,自信",
        audioToSpeak = "时装周舞台上的模特儿走得很有自信。"
    ),
    Exercise(
        id = "u244_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学外语时多模仿母语者的发音",
        targetPinyin = "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn",
        targetTranslation = "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
        sentenceWithBlank = "____ 外语 时 多 模仿 母语者 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学:Xué", "发音:fāyīn", "时:shí", "模仿:mófǎng"),
        correctAnswer = "学,发音",
        audioToSpeak = "学外语时多模仿母语者的发音。"
    ),
    Exercise(
        id = "u244_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时装周舞台上的模特儿走得很有自信",
        targetPinyin = "Shízhuāngzhōu wǔtái shàng de mótèr zǒude hěnyǒu zìxìn",
        targetTranslation = "Model di panggung pekan mode berjalan dengan sangat percaya diri.",
        sentenceWithBlank = "____ 舞台 上 的 模特儿 走得 很有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时装周:Shízhuāngzhōu", "自信:zìxìn", "上:shàng", "舞台:wǔtái"),
        correctAnswer = "时装周,自信",
        audioToSpeak = "时装周舞台上的模特儿走得很有自信。"
    ),
    Exercise(
        id = "u244_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模仿",
        targetPinyin = "mófǎng",
        targetTranslation = "meniru",
        correctAnswer = "meniru",
        audioToSpeak = "模仿",
        pictureOptions = listOf(
            PictureOption("u244_s4_p1_p1_1", "meniru", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u244_s4_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u244_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u244_s4_p1_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u244_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模特儿",
        targetPinyin = "mótèr",
        targetTranslation = "model peraga",
        correctAnswer = "model peraga",
        audioToSpeak = "模特儿",
        pictureOptions = listOf(
            PictureOption("u244_s4_p1_p2_1", "model peraga", "", R.drawable.art_work_clipboard, true),
            PictureOption("u244_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u244_s4_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u244_s4_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u244_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s4_p1_q3_pc1_opt4", "pabrikan / produsen", "", R.drawable.art_city_construction, true),
            PictureOption("u244_s4_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u244_s4_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u244_s4_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u244_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s4_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u244_s4_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u244_s4_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u244_s4_p1_q3_pc2_opt2", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u244_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s4_p1_q3_1", "模仿", "mófǎng", "meniru"),
            MatchPairItem("u244_s4_p1_q3_2", "模特儿", "mótèr", "model peraga"),
            MatchPairItem("u244_s4_p1_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s4_p1_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meniru",
        sentenceWithBlank = "模仿 (________)",
        targetHanzi = "模仿",
        targetPinyin = "mófǎng",
        correctAnswer = "mofang",
        keyboardKeys = listOf("m", "o", "f", "a", "n", "g", "e", "i", "u", "b", "d", "h"),
        audioToSpeak = "模仿"
    ),
    Exercise(
        id = "u244_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model peraga",
        sentenceWithBlank = "模特儿 (________)",
        targetHanzi = "模特儿",
        targetPinyin = "mótèr",
        correctAnswer = "moter",
        keyboardKeys = listOf("m", "o", "t", "e", "r", "a", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "模特儿"
    ),
    Exercise(
        id = "u244_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学 外语 时 多 模仿 母语者 的 发音",
        targetPinyin = "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn",
        targetTranslation = "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
        options = listOf(
            "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
        audioToSpeak = "学外语时多模仿母语者的发音。"
    ),
    Exercise(
        id = "u244_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时装周 舞台 上 的 模特儿 走得 很有 自信",
        targetPinyin = "Shízhuāngzhōu wǔtái shàng de mótèr zǒude hěnyǒu zìxìn",
        targetTranslation = "Model di panggung pekan mode berjalan dengan sangat percaya diri.",
        options = listOf(
            "Model di panggung pekan mode berjalan dengan sangat percaya diri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Model di panggung pekan mode berjalan dengan sangat percaya diri.",
        audioToSpeak = "时装周舞台上的模特儿走得很有自信。"
    ),
    Exercise(
        id = "u244_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学 外语 时 多 模仿 母语者 的 发音",
        targetPinyin = "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn",
        targetTranslation = "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
        sentenceWithBlank = "Saat belajar bahasa asing, perbanyak ________ pelafalan penutur asli.",
        options = listOf("meniru", "memperluas", "pabrikan", "mendirikan usaha"),
        correctAnswer = "meniru",
        audioToSpeak = "学外语时多模仿母语者的发音。"
    ),
    Exercise(
        id = "u244_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat belajar bahasa asing, perbanyak meniru pelafalan penutur asli.",
        targetHanzi = "学 外语 时 多 模仿 母语者 的 发音",
        targetPinyin = "Xué wàiyǔ shí duō mófǎng mǔyǔzhě de fāyīn",
        wordChips = listOf("时:shí", "模仿:mófǎng", "母语者:mǔyǔzhě", "外语:wàiyǔ", "发音:fāyīn", "的:de", "学:Xué", "多:duō"),
        correctAnswer = "学,外语,时,多,模仿,母语者,的,发音",
        illustrationRes = 0,
        audioToSpeak = "学外语时多模仿母语者的发音。"
    ),
    Exercise(
        id = "u244_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Model di panggung pekan mode berjalan dengan sangat percaya diri.",
        targetHanzi = "时装周 舞台 上 的 模特儿 走得 很有 自信",
        targetPinyin = "Shízhuāngzhōu wǔtái shàng de mótèr zǒude hěnyǒu zìxìn",
        wordChips = listOf("上:shàng", "时装周:Shízhuāngzhōu", "舞台:wǔtái", "的:de", "模特儿:mótèr", "走得:zǒude", "很有:hěnyǒu", "自信:zìxìn"),
        correctAnswer = "时装周,舞台,上,的,模特儿,走得,很有,自信",
        audioToSpeak = "时装周舞台上的模特儿走得很有自信。"
    )
)

val bab244Stage4Part2Exercises = listOf(
    Exercise(
        id = "u244_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模特儿",
        targetPinyin = "mótèr",
        targetTranslation = "model peraga",
        correctAnswer = "model peraga",
        audioToSpeak = "模特儿",
        pictureOptions = listOf(
            PictureOption("u244_s4_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u244_s4_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u244_s4_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u244_s4_p2_p1_1", "model peraga", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u244_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模型",
        targetPinyin = "móxíng",
        targetTranslation = "model / miniatur",
        correctAnswer = "model / miniatur",
        audioToSpeak = "模型",
        pictureOptions = listOf(
            PictureOption("u244_s4_p2_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u244_s4_p2_p2_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u244_s4_p2_p2_1", "model / miniatur", "", R.drawable.art_food_noodles, true),
            PictureOption("u244_s4_p2_p2_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u244_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂商",
        targetPinyin = "chǎngshāng",
        targetTranslation = "pabrikan / produsen",
        correctAnswer = "pabrikan / produsen",
        audioToSpeak = "厂商",
        pictureOptions = listOf(
            PictureOption("u244_s4_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u244_s4_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u244_s4_p2_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u244_s4_p2_q3_pc1_opt2", "pabrikan / produsen", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u244_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创办",
        targetPinyin = "chuàngbàn",
        targetTranslation = "mendirikan usaha",
        correctAnswer = "mendirikan usaha",
        audioToSpeak = "创办",
        pictureOptions = listOf(
            PictureOption("u244_s4_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u244_s4_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u244_s4_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u244_s4_p2_q3_pc2_opt2", "mendirikan usaha", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u244_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u244_s4_p2_q3_1", "模特儿", "mótèr", "model peraga"),
            MatchPairItem("u244_s4_p2_q3_2", "模型", "móxíng", "model / miniatur"),
            MatchPairItem("u244_s4_p2_q3_3", "厂商", "chǎngshāng", "pabrikan / produsen"),
            MatchPairItem("u244_s4_p2_q3_4", "创办", "chuàngbàn", "mendirikan usaha")
        )
    ),
    Exercise(
        id = "u244_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model peraga",
        sentenceWithBlank = "模特儿 (________)",
        targetHanzi = "模特儿",
        targetPinyin = "mótèr",
        correctAnswer = "moter",
        keyboardKeys = listOf("m", "o", "t", "e", "r", "a", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "模特儿"
    ),
    Exercise(
        id = "u244_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "model / miniatur",
        sentenceWithBlank = "模型 (________)",
        targetHanzi = "模型",
        targetPinyin = "móxíng",
        correctAnswer = "moxing",
        keyboardKeys = listOf("m", "o", "x", "i", "n", "g", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "模型"
    ),
    Exercise(
        id = "u244_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 书架 上 摆满了 各种 飞机 模型",
        targetPinyin = "Dìdi shūjià shàng bǎimǎnle gèzhǒng fēijī móxíng",
        targetTranslation = "Di rak buku adik penuh dengan berbagai miniatur pesawat terbang.",
        options = listOf(
            "Di rak buku adik penuh dengan berbagai miniatur pesawat terbang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di rak buku adik penuh dengan berbagai miniatur pesawat terbang.",
        audioToSpeak = "弟弟书架上摆满了各种飞机模型。"
    ),
    Exercise(
        id = "u244_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小孩子 非常 喜欢 模仿 大人 说话",
        targetPinyin = "Xiǎoháizi fēicháng xǐhuan mófǎng dàrén shuōhuà",
        targetTranslation = "Anak kecil sangat suka meniru cara bicara orang dewasa.",
        options = listOf(
            "Anak kecil sangat suka meniru cara bicara orang dewasa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak kecil sangat suka meniru cara bicara orang dewasa.",
        audioToSpeak = "小孩子非常喜欢模仿大人说话。"
    ),
    Exercise(
        id = "u244_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "弟弟 书架 上 摆满了 各种 飞机 模型",
        targetPinyin = "Dìdi shūjià shàng bǎimǎnle gèzhǒng fēijī móxíng",
        targetTranslation = "Di rak buku adik penuh dengan berbagai miniatur pesawat terbang.",
        sentenceWithBlank = "Arti dari 「模特儿」 adalah ________.",
        options = listOf("mendirikan usaha", "memperluas", "model peraga", "pabrikan"),
        correctAnswer = "model peraga",
        audioToSpeak = "弟弟书架上摆满了各种飞机模型。"
    ),
    Exercise(
        id = "u244_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di rak buku adik penuh dengan berbagai miniatur pesawat terbang.",
        targetHanzi = "弟弟 书架 上 摆满了 各种 飞机 模型",
        targetPinyin = "Dìdi shūjià shàng bǎimǎnle gèzhǒng fēijī móxíng",
        wordChips = listOf("各种:gèzhǒng", "上:shàng", "弟弟:Dìdi", "书架:shūjià", "摆满了:bǎimǎnle", "飞机:fēijī", "模型:móxíng"),
        correctAnswer = "弟弟,书架,上,摆满了,各种,飞机,模型",
        illustrationRes = 0,
        audioToSpeak = "弟弟书架上摆满了各种飞机模型。"
    ),
    Exercise(
        id = "u244_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak kecil sangat suka meniru cara bicara orang dewasa.",
        targetHanzi = "小孩子 非常 喜欢 模仿 大人 说话",
        targetPinyin = "Xiǎoháizi fēicháng xǐhuan mófǎng dàrén shuōhuà",
        wordChips = listOf("小孩子:Xiǎoháizi", "喜欢:xǐhuan", "非常:fēicháng", "模仿:mófǎng", "说话:shuōhuà", "大人:dàrén"),
        correctAnswer = "小孩子,非常,喜欢,模仿,大人,说话",
        audioToSpeak = "小孩子非常喜欢模仿大人说话。"
    )
)
