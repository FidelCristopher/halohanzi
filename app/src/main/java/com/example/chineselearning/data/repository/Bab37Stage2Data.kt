package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 2: Barat, Selatan & Daerah Selatan
 * Kosakata: 西方 (xīfāng), 南 (nán), 南方 (nánfāng)
 */

val bab37Stage2Part1Exercises = listOf(
    Exercise(
        id = "u37_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太阳从西方落下",
        targetPinyin = "Tàiyáng cóng xīfāng luòxià",
        targetTranslation = "Matahari terbenam di arah barat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("西方:xīfāng", "从:cóng", "太阳:Tàiyáng", "落下:luòxià"),
        correctAnswer = "太阳,从,西方,落下",
        audioToSpeak = "太阳从西方落下。"
    ),
    Exercise(
        id = "u37_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "南方冬天比较暖和",
        targetPinyin = "Nánfāng dōngtiān bǐjiào nuǎnhuo",
        targetTranslation = "Musim dingin di daerah selatan cukup hangat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("暖和:nuǎnhuo", "冬天:dōngtiān", "南方:Nánfāng", "比较:bǐjiào"),
        correctAnswer = "南方,冬天,比较,暖和",
        audioToSpeak = "南方冬天比较暖和。"
    ),
    Exercise(
        id = "u37_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太阳从西方落下",
        targetPinyin = "Tàiyáng cóng xīfāng luòxià",
        targetTranslation = "Matahari terbenam di arah barat.",
        sentenceWithBlank = "____ 从 西方 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太阳:Tàiyáng", "落下:luòxià", "西方:xīfāng", "从:cóng"),
        correctAnswer = "太阳,落下",
        audioToSpeak = "太阳从西方落下。"
    ),
    Exercise(
        id = "u37_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "南方冬天比较暖和",
        targetPinyin = "Nánfāng dōngtiān bǐjiào nuǎnhuo",
        targetTranslation = "Musim dingin di daerah selatan cukup hangat.",
        sentenceWithBlank = "____ 冬天 比较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("南方:Nánfāng", "暖和:nuǎnhuo", "冬天:dōngtiān", "比较:bǐjiào"),
        correctAnswer = "南方,暖和",
        audioToSpeak = "南方冬天比较暖和。"
    ),
    Exercise(
        id = "u37_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        targetTranslation = "arah barat / dunia barat",
        correctAnswer = "arah barat / dunia barat",
        audioToSpeak = "西方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u37_s2_p1_p1_1", "arah barat / dunia barat", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s2_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u37_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u37_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南",
        targetPinyin = "nán",
        targetTranslation = "selatan",
        correctAnswer = "selatan",
        audioToSpeak = "南",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u37_s2_p1_p2_1", "selatan", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s2_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u37_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u37_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_q3_pc1_opt4", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s2_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u37_s2_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u37_s2_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u37_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u37_s2_p1_q3_pc2_opt2", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s2_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u37_s2_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u37_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p1_q3_1", "西方", "xīfāng", "arah barat / dunia barat"),
            MatchPairItem("u37_s2_p1_q3_2", "南", "nán", "selatan"),
            MatchPairItem("u37_s2_p1_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s2_p1_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah barat / dunia barat",
        sentenceWithBlank = "西方 (________)",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        correctAnswer = "xifang",
        keyboardKeys = listOf("x", "i", "f", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "西方"
    ),
    Exercise(
        id = "u37_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selatan",
        sentenceWithBlank = "南 (________)",
        targetHanzi = "南",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "南"
    ),
    Exercise(
        id = "u37_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "太阳 从 西方 落下",
        targetPinyin = "Tàiyáng cóng xīfāng luòxià",
        targetTranslation = "Matahari terbenam di arah barat.",
        options = listOf(
            "Matahari terbenam di arah barat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Matahari terbenam di arah barat.",
        audioToSpeak = "太阳从西方落下。"
    ),
    Exercise(
        id = "u37_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南方 冬天 比较 暖和",
        targetPinyin = "Nánfāng dōngtiān bǐjiào nuǎnhuo",
        targetTranslation = "Musim dingin di daerah selatan cukup hangat.",
        options = listOf(
            "Musim dingin di daerah selatan cukup hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin di daerah selatan cukup hangat.",
        audioToSpeak = "南方冬天比较暖和。"
    ),
    Exercise(
        id = "u37_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "太阳 从 西方 落下",
        targetPinyin = "Tàiyáng cóng xīfāng luòxià",
        targetTranslation = "Matahari terbenam di arah barat.",
        sentenceWithBlank = "Matahari terbenam di ________.",
        options = listOf("timur", "arah barat", "arah timur", "barat"),
        correctAnswer = "arah barat",
        audioToSpeak = "太阳从西方落下。"
    ),
    Exercise(
        id = "u37_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Matahari terbenam di arah barat.",
        targetHanzi = "太阳 从 西方 落下",
        targetPinyin = "Tàiyáng cóng xīfāng luòxià",
        wordChips = listOf("西方:xīfāng", "从:cóng", "太阳:Tàiyáng", "落下:luòxià"),
        correctAnswer = "太阳,从,西方,落下",
        illustrationRes = 0,
        audioToSpeak = "太阳从西方落下。"
    ),
    Exercise(
        id = "u37_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin di daerah selatan cukup hangat.",
        targetHanzi = "南方 冬天 比较 暖和",
        targetPinyin = "Nánfāng dōngtiān bǐjiào nuǎnhuo",
        wordChips = listOf("暖和:nuǎnhuo", "冬天:dōngtiān", "南方:Nánfāng", "比较:bǐjiào"),
        correctAnswer = "南方,冬天,比较,暖和",
        audioToSpeak = "南方冬天比较暖和。"
    )
)

val bab37Stage2Part2Exercises = listOf(
    Exercise(
        id = "u37_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南",
        targetPinyin = "nán",
        targetTranslation = "selatan",
        correctAnswer = "selatan",
        audioToSpeak = "南",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u37_s2_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u37_s2_p2_p1_1", "selatan", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s2_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u37_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南方",
        targetPinyin = "nánfāng",
        targetTranslation = "daerah selatan",
        correctAnswer = "daerah selatan",
        audioToSpeak = "南方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u37_s2_p2_p2_1", "daerah selatan", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s2_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u37_s2_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u37_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_q3_pc1_opt2", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s2_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u37_s2_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u37_s2_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u37_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u37_s2_p2_q3_pc2_opt4", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s2_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u37_s2_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u37_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p2_q3_1", "南", "nán", "selatan"),
            MatchPairItem("u37_s2_p2_q3_2", "南方", "nánfāng", "daerah selatan"),
            MatchPairItem("u37_s2_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s2_p2_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selatan",
        sentenceWithBlank = "南 (________)",
        targetHanzi = "南",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "南"
    ),
    Exercise(
        id = "u37_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah selatan",
        sentenceWithBlank = "南方 (________)",
        targetHanzi = "南方",
        targetPinyin = "nánfāng",
        correctAnswer = "nanfang",
        keyboardKeys = listOf("n", "a", "f", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "南方"
    ),
    Exercise(
        id = "u37_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多候鸟 秋天会 飞往 温暖的 南方 过冬",
        targetPinyin = "Hěnduōhòuniǎo qiūtiānhuì fēiwǎng wēnnuǎnde nánfāng guòdōng",
        targetTranslation = "Banyak burung migran terbang ke selatan yang hangat saat musim gugur.",
        options = listOf(
            "Banyak burung migran terbang ke selatan yang hangat saat musim gugur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak burung migran terbang ke selatan yang hangat saat musim gugur.",
        audioToSpeak = "很多候鸟秋天会飞往温暖的南方过冬。"
    ),
    Exercise(
        id = "u37_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家餐厅 结合了 东方与 西方的 烹饪 特色",
        targetPinyin = "Zhèjiācāntīng jiéhéle dōngfāngyǔ xīfāngde pēngrèn tèsè",
        targetTranslation = "Restoran ini memadukan keunikan kuliner timur dan barat.",
        options = listOf(
            "Restoran ini memadukan keunikan kuliner timur dan barat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Restoran ini memadukan keunikan kuliner timur dan barat.",
        audioToSpeak = "这家餐厅结合了东方与西方的烹饪特色。"
    ),
    Exercise(
        id = "u37_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "很多候鸟 秋天会 飞往 温暖的 南方 过冬",
        targetPinyin = "Hěnduōhòuniǎo qiūtiānhuì fēiwǎng wēnnuǎnde nánfāng guòdōng",
        targetTranslation = "Banyak burung migran terbang ke selatan yang hangat saat musim gugur.",
        sentenceWithBlank = "Banyak burung migran terbang ke ________ yang hangat saat musim gugur.",
        options = listOf("arah timur", "timur", "selatan", "barat"),
        correctAnswer = "selatan",
        audioToSpeak = "很多候鸟秋天会飞往温暖的南方过冬。"
    ),
    Exercise(
        id = "u37_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak burung migran terbang ke selatan yang hangat saat musim gugur.",
        targetHanzi = "很多候鸟 秋天会 飞往 温暖的 南方 过冬",
        targetPinyin = "Hěnduōhòuniǎo qiūtiānhuì fēiwǎng wēnnuǎnde nánfāng guòdōng",
        wordChips = listOf("过冬:guòdōng", "飞往:fēiwǎng", "很多候鸟:Hěnduōhòuniǎo", "秋天会:qiūtiānhuì", "南方:nánfāng", "温暖的:wēnnuǎnde"),
        correctAnswer = "很多候鸟,秋天会,飞往,温暖的,南方,过冬",
        illustrationRes = 0,
        audioToSpeak = "很多候鸟秋天会飞往温暖的南方过冬。"
    ),
    Exercise(
        id = "u37_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Restoran ini memadukan keunikan kuliner timur dan barat.",
        targetHanzi = "这家餐厅 结合了 东方与 西方的 烹饪 特色",
        targetPinyin = "Zhèjiācāntīng jiéhéle dōngfāngyǔ xīfāngde pēngrèn tèsè",
        wordChips = listOf("这家餐厅:Zhèjiācāntīng", "烹饪:pēngrèn", "西方的:xīfāngde", "特色:tèsè", "东方与:dōngfāngyǔ", "结合了:jiéhéle"),
        correctAnswer = "这家餐厅,结合了,东方与,西方的,烹饪,特色",
        audioToSpeak = "这家餐厅结合了东方与西方的烹饪特色。"
    )
)
