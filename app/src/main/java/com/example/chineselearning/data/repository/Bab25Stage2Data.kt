package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 2: Joging & Menendang
 * Kosakata: 跑步 (pǎobù), 踢 (tī)
 */

val bab25Stage2Part1Exercises = listOf(
    Exercise(
        id = "u25_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上我去公园跑步",
        targetPinyin = "Zǎoshang wǒ qù gōngyuán pǎobù",
        targetTranslation = "Pagi hari saya pergi joging di taman.",
        dialogueSpeakerText = "弟弟喜欢踢足球",
        dialogueSpeakerPinyin = "Dìdi xǐhuan tī zúqiú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早上:Zǎoshang", "公园:gōngyuán", "去:qù", "我:wǒ", "跑步:pǎobù"),
        correctAnswer = "早上,我,去,公园,跑步",
        audioToSpeak = "早上我去公园跑步。"
    ),
    Exercise(
        id = "u25_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟喜欢踢足球",
        targetPinyin = "Dìdi xǐhuan tī zúqiú",
        targetTranslation = "Adik suka bermain sepak bola.",
        dialogueSpeakerText = "早上我去公园跑步",
        dialogueSpeakerPinyin = "Zǎoshang wǒ qù gōngyuán pǎobù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("踢:tī", "足球:zúqiú", "弟弟:Dìdi", "喜欢:xǐhuan"),
        correctAnswer = "弟弟,喜欢,踢,足球",
        audioToSpeak = "弟弟喜欢踢足球。"
    ),
    Exercise(
        id = "u25_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上我去公园跑步",
        targetPinyin = "Zǎoshang wǒ qù gōngyuán pǎobù",
        targetTranslation = "Pagi hari saya pergi joging di taman.",
        sentenceWithBlank = "____ 我 去 公园 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "跑步:pǎobù", "公园:gōngyuán", "去:qù"),
        correctAnswer = "早上,跑步",
        audioToSpeak = "早上我去公园跑步。"
    ),
    Exercise(
        id = "u25_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟喜欢踢足球",
        targetPinyin = "Dìdi xǐhuan tī zúqiú",
        targetTranslation = "Adik suka bermain sepak bola.",
        sentenceWithBlank = "____ 喜欢 踢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "足球:zúqiú", "踢:tī", "喜欢:xǐhuan"),
        correctAnswer = "弟弟,足球",
        audioToSpeak = "弟弟喜欢踢足球。"
    ),
    Exercise(
        id = "u25_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑步",
        targetPinyin = "pǎobù",
        targetTranslation = "lari pagi / joging",
        correctAnswer = "lari pagi / joging",
        audioToSpeak = "跑步",
        pictureOptions = listOf(
            PictureOption("u25_s2_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u25_s2_p1_p1_1", "lari pagi / joging", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s2_p1_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u25_s2_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u25_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踢",
        targetPinyin = "tī",
        targetTranslation = "menendang",
        correctAnswer = "menendang",
        audioToSpeak = "踢",
        pictureOptions = listOf(
            PictureOption("u25_s2_p1_p2_1", "menendang", "", R.drawable.art_two_friends, true),
            PictureOption("u25_s2_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u25_s2_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u25_s2_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u25_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s2_p1_q3_pc1_opt2", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s2_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u25_s2_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u25_s2_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u25_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s2_p1_q3_pc2_opt2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u25_s2_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u25_s2_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s2_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u25_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s2_p1_q3_1", "跑步", "pǎobù", "lari pagi / joging"),
            MatchPairItem("u25_s2_p1_q3_2", "踢", "tī", "menendang"),
            MatchPairItem("u25_s2_p1_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s2_p1_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lari pagi / joging",
        sentenceWithBlank = "跑步 (________)",
        targetHanzi = "跑步",
        targetPinyin = "pǎobù",
        correctAnswer = "paobu",
        keyboardKeys = listOf("p", "a", "o", "b", "u", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "跑步"
    ),
    Exercise(
        id = "u25_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menendang",
        sentenceWithBlank = "踢 (________)",
        targetHanzi = "踢",
        targetPinyin = "tī",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "踢"
    ),
    Exercise(
        id = "u25_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 我 去 公园 跑步",
        targetPinyin = "Zǎoshang wǒ qù gōngyuán pǎobù",
        targetTranslation = "Pagi hari saya pergi joging di taman.",
        options = listOf(
            "Pagi hari saya pergi joging di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari saya pergi joging di taman.",
        audioToSpeak = "早上我去公园跑步。"
    ),
    Exercise(
        id = "u25_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 喜欢 踢 足球",
        targetPinyin = "Dìdi xǐhuan tī zúqiú",
        targetTranslation = "Adik suka bermain sepak bola.",
        options = listOf(
            "Adik suka bermain sepak bola.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik suka bermain sepak bola.",
        audioToSpeak = "弟弟喜欢踢足球。"
    ),
    Exercise(
        id = "u25_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "早上 我 去 公园 跑步",
        targetPinyin = "Zǎoshang wǒ qù gōngyuán pǎobù",
        targetTranslation = "Pagi hari saya pergi joging di taman.",
        sentenceWithBlank = "Arti dari 「跑步」 adalah ________.",
        options = listOf("lari pagi", "olahraga", "menendang", "berlari"),
        correctAnswer = "lari pagi",
        audioToSpeak = "早上我去公园跑步。"
    ),
    Exercise(
        id = "u25_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari saya pergi joging di taman.",
        targetHanzi = "早上 我 去 公园 跑步",
        targetPinyin = "Zǎoshang wǒ qù gōngyuán pǎobù",
        wordChips = listOf("早上:Zǎoshang", "公园:gōngyuán", "去:qù", "我:wǒ", "跑步:pǎobù"),
        correctAnswer = "早上,我,去,公园,跑步",
        illustrationRes = 0,
        audioToSpeak = "早上我去公园跑步。"
    ),
    Exercise(
        id = "u25_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik suka bermain sepak bola.",
        targetHanzi = "弟弟 喜欢 踢 足球",
        targetPinyin = "Dìdi xǐhuan tī zúqiú",
        wordChips = listOf("踢:tī", "足球:zúqiú", "弟弟:Dìdi", "喜欢:xǐhuan"),
        correctAnswer = "弟弟,喜欢,踢,足球",
        audioToSpeak = "弟弟喜欢踢足球。"
    )
)

val bab25Stage2Part2Exercises = listOf(
    Exercise(
        id = "u25_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑步",
        targetPinyin = "pǎobù",
        targetTranslation = "lari pagi / joging",
        correctAnswer = "lari pagi / joging",
        audioToSpeak = "跑步",
        pictureOptions = listOf(
            PictureOption("u25_s2_p2_p1_1", "lari pagi / joging", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s2_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u25_s2_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u25_s2_p2_p1_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u25_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踢",
        targetPinyin = "tī",
        targetTranslation = "menendang",
        correctAnswer = "menendang",
        audioToSpeak = "踢",
        pictureOptions = listOf(
            PictureOption("u25_s2_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u25_s2_p2_p2_1", "menendang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u25_s2_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u25_s2_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u25_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s2_p2_q3_pc1_opt1", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s2_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u25_s2_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u25_s2_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u25_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s2_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s2_p2_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u25_s2_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u25_s2_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u25_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s2_p2_q3_1", "跑步", "pǎobù", "lari pagi / joging"),
            MatchPairItem("u25_s2_p2_q3_2", "踢", "tī", "menendang"),
            MatchPairItem("u25_s2_p2_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s2_p2_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lari pagi / joging",
        sentenceWithBlank = "跑步 (________)",
        targetHanzi = "跑步",
        targetPinyin = "pǎobù",
        correctAnswer = "paobu",
        keyboardKeys = listOf("p", "a", "o", "b", "u", "e", "i", "d", "g", "h", "j", "l"),
        audioToSpeak = "跑步"
    ),
    Exercise(
        id = "u25_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menendang",
        sentenceWithBlank = "踢 (________)",
        targetHanzi = "踢",
        targetPinyin = "tī",
        correctAnswer = "ti",
        keyboardKeys = listOf("t", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "踢"
    ),
    Exercise(
        id = "u25_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 早上和 朋友一起 沿湖 跑步很 舒服",
        targetPinyin = "Zhōumò zǎoshanghé péngyouyìqǐ yánhú pǎobùhěn shūfu",
        targetTranslation = "Pagi akhir pekan joging menyusuri danau bersama teman sangat segar.",
        options = listOf(
            "Pagi akhir pekan joging menyusuri danau bersama teman sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi akhir pekan joging menyusuri danau bersama teman sangat segar.",
        audioToSpeak = "周末早上和朋友一起沿湖跑步很舒服。"
    ),
    Exercise(
        id = "u25_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 操场 上有 很多 学生 在踢球",
        targetPinyin = "Xiàwǔ cāochǎng shàngyǒu hěnduō xuéshēng zàitīqiú",
        targetTranslation = "Sore hari di lapangan banyak siswa sedang bermain bola.",
        options = listOf(
            "Sore hari di lapangan banyak siswa sedang bermain bola.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sore hari di lapangan banyak siswa sedang bermain bola.",
        audioToSpeak = "下午操场上有很多学生在踢球。"
    ),
    Exercise(
        id = "u25_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 早上和 朋友一起 沿湖 跑步很 舒服",
        targetPinyin = "Zhōumò zǎoshanghé péngyouyìqǐ yánhú pǎobùhěn shūfu",
        targetTranslation = "Pagi akhir pekan joging menyusuri danau bersama teman sangat segar.",
        sentenceWithBlank = "Arti dari 「跑步」 adalah ________.",
        options = listOf("berlari", "olahraga", "lari pagi", "menendang"),
        correctAnswer = "lari pagi",
        audioToSpeak = "周末早上和朋友一起沿湖跑步很舒服。"
    ),
    Exercise(
        id = "u25_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi akhir pekan joging menyusuri danau bersama teman sangat segar.",
        targetHanzi = "周末 早上和 朋友一起 沿湖 跑步很 舒服",
        targetPinyin = "Zhōumò zǎoshanghé péngyouyìqǐ yánhú pǎobùhěn shūfu",
        wordChips = listOf("周末:Zhōumò", "舒服:shūfu", "跑步很:pǎobùhěn", "早上和:zǎoshanghé", "沿湖:yánhú", "朋友一起:péngyouyìqǐ"),
        correctAnswer = "周末,早上和,朋友一起,沿湖,跑步很,舒服",
        illustrationRes = 0,
        audioToSpeak = "周末早上和朋友一起沿湖跑步很舒服。"
    ),
    Exercise(
        id = "u25_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sore hari di lapangan banyak siswa sedang bermain bola.",
        targetHanzi = "下午 操场 上有 很多 学生 在踢球",
        targetPinyin = "Xiàwǔ cāochǎng shàngyǒu hěnduō xuéshēng zàitīqiú",
        wordChips = listOf("下午:Xiàwǔ", "学生:xuéshēng", "很多:hěnduō", "操场:cāochǎng", "在踢球:zàitīqiú", "上有:shàngyǒu"),
        correctAnswer = "下午,操场,上有,很多,学生,在踢球",
        audioToSpeak = "下午操场上有很多学生在踢球。"
    )
)
