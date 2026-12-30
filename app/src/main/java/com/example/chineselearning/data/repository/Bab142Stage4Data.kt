package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab142Stage4Part1Exercises = listOf(
    Exercise(
        id = "u142_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新手机功能很多。",
        targetPinyin = "Xīn shǒujī gōngnéng hěn duō.",
        targetTranslation = "Ponsel baru fungsinya sangat banyak.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("新:Xīn", "多。:duō.", "很:hěn", "手机:shǒujī", "功能:gōngnéng"),
        correctAnswer = "新,手机,功能,很,多。",
        audioToSpeak = "新手机功能很多。"
    ),
    Exercise(
        id = "u142_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐非常能干。",
        targetPinyin = "Jiějie fēicháng nénggàn.",
        targetTranslation = "Kakak perempuan sangat terampil.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "能干。:nénggàn.", "姐姐:Jiějie"),
        correctAnswer = "姐姐,非常,能干。",
        audioToSpeak = "姐姐非常能干。"
    ),
    Exercise(
        id = "u142_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新手机功能很多。",
        targetPinyin = "Xīn shǒujī gōngnéng hěn duō.",
        targetTranslation = "Ponsel baru fungsinya sangat banyak.",
        sentenceWithBlank = "____ 手机 功能 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "多。:duō.", "很:hěn", "手机:shǒujī"),
        correctAnswer = "新,多。",
        audioToSpeak = "新手机功能很多。"
    ),
    Exercise(
        id = "u142_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐非常能干。",
        targetPinyin = "Jiějie fēicháng nénggàn.",
        targetTranslation = "Kakak perempuan sangat terampil.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "能干。:nénggàn.", "非常:fēicháng", "新:Xīn"),
        correctAnswer = "姐姐,能干。",
        audioToSpeak = "姐姐非常能干。"
    ),
    Exercise(
        id = "u142_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功能",
        targetPinyin = "gōngnéng",
        targetTranslation = "fungsi, kegunaan",
        correctAnswer = "fungsi, kegunaan",
        audioToSpeak = "功能",
        pictureOptions = listOf(
            PictureOption("u142_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u142_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u142_s4_p1_opt1_1", "fungsi, kegunaan", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u142_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环节",
        targetPinyin = "huánjié",
        targetTranslation = "tahap, bagian, mata rantai",
        correctAnswer = "tahap, bagian, mata rantai",
        audioToSpeak = "环节",
        pictureOptions = listOf(
            PictureOption("u142_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u142_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s4_p1_opt2_1", "tahap, bagian, mata rantai", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u142_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能干",
        targetPinyin = "nénggàn",
        targetTranslation = "cakap, terampil",
        correctAnswer = "cakap, terampil",
        audioToSpeak = "能干",
        pictureOptions = listOf(
            PictureOption("u142_s4_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s4_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s4_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u142_s4_p1_q3_pc1_opt1", "cakap, terampil", "", R.drawable.art_weather_hot, true)
        )
    ),
    Exercise(
        id = "u142_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s4_p1_m3_1", "功能", "gōngnéng", "fungsi, kegunaan"),
            MatchPairItem("u142_s4_p1_m3_2", "环节", "huánjié", "tahap, bagian, mata rantai"),
            MatchPairItem("u142_s4_p1_m3_3", "能干", "nénggàn", "cakap, terampil")
        )
    ),

    Exercise(
        id = "u142_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fungsi, kegunaan",
        sentenceWithBlank = "功能 (________)",
        targetHanzi = "功能",
        targetPinyin = "gōngnéng",
        correctAnswer = "gongneng",
        keyboardKeys = listOf("g", "o", "n", "e", "a", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "功能"
    ),

    Exercise(
        id = "u142_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap, bagian, mata rantai",
        sentenceWithBlank = "环节 (________)",
        targetHanzi = "环节",
        targetPinyin = "huánjié",
        correctAnswer = "huanjie",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "环节"
    ),

    Exercise(
        id = "u142_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 手机 功能 很 多。",
        targetPinyin = "Xīn shǒujī gōngnéng hěn duō.",
        targetTranslation = "Ponsel baru fungsinya sangat banyak.",
        correctAnswer = "Ponsel baru fungsinya sangat banyak.",
        audioToSpeak = "新手机功能很多。",
        options = listOf(
            "Ponsel baru fungsinya sangat banyak.",
            "Sifat kedua hal ini berbeda.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Kota ini memiliki keindahan yang unik."
        )
    ),

    Exercise(
        id = "u142_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 非常 能干。",
        targetPinyin = "Jiějie fēicháng nénggàn.",
        targetTranslation = "Kakak perempuan sangat terampil.",
        correctAnswer = "Kakak perempuan sangat terampil.",
        illustrationRes = 0,
        audioToSpeak = "姐姐非常能干。",
        options = listOf(
            "Kakak perempuan sangat terampil.",
            "Dia tidak hanya pintar tetapi juga sangat cakap.",
            "Burung kecil terbang dengan bebas.",
            "Padang rumput hijau segar."
        )
    ),

    Exercise(
        id = "u142_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponsel baru fungsinya sangat banyak.",
        targetHanzi = "新 手机 功能 很 多。",
        targetPinyin = "Xīn shǒujī gōngnéng hěn duō.",
        wordChips = listOf("新:Xīn", "多。:duō.", "很:hěn", "手机:shǒujī", "功能:gōngnéng"),
        correctAnswer = "新,手机,功能,很,多。",
        illustrationRes = 0,
        audioToSpeak = "新手机功能很多。"
    ),

    Exercise(
        id = "u142_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan sangat terampil.",
        targetHanzi = "姐姐 非常 能干。",
        targetPinyin = "Jiějie fēicháng nénggàn.",
        wordChips = listOf("非常:fēicháng", "能干。:nénggàn.", "姐姐:Jiějie"),
        correctAnswer = "姐姐,非常,能干。",
        audioToSpeak = "姐姐非常能干。"
    )
)

val bab142Stage4Part2Exercises = listOf(
    Exercise(
        id = "u142_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环节",
        targetPinyin = "huánjié",
        targetTranslation = "tahap, bagian, mata rantai",
        correctAnswer = "tahap, bagian, mata rantai",
        audioToSpeak = "环节",
        pictureOptions = listOf(
            PictureOption("u142_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u142_s4_p2_opt1_1", "tahap, bagian, mata rantai", "", R.drawable.art_calendar_clock, true),
            PictureOption("u142_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u142_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能干",
        targetPinyin = "nénggàn",
        targetTranslation = "cakap, terampil",
        correctAnswer = "cakap, terampil",
        audioToSpeak = "能干",
        pictureOptions = listOf(
            PictureOption("u142_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u142_s4_p2_opt2_1", "cakap, terampil", "", R.drawable.art_weather_hot, true),
            PictureOption("u142_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u142_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功能",
        targetPinyin = "gōngnéng",
        targetTranslation = "fungsi, kegunaan",
        correctAnswer = "fungsi, kegunaan",
        audioToSpeak = "功能",
        pictureOptions = listOf(
            PictureOption("u142_s4_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u142_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s4_p2_q3_pc1_opt3", "fungsi, kegunaan", "", R.drawable.art_digi_internet, true),
            PictureOption("u142_s4_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u142_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s4_p2_m3_1", "功能", "gōngnéng", "fungsi, kegunaan"),
            MatchPairItem("u142_s4_p2_m3_2", "环节", "huánjié", "tahap, bagian, mata rantai"),
            MatchPairItem("u142_s4_p2_m3_3", "能干", "nénggàn", "cakap, terampil")
        )
    ),

    Exercise(
        id = "u142_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap, bagian, mata rantai",
        sentenceWithBlank = "环节 (________)",
        targetHanzi = "环节",
        targetPinyin = "huánjié",
        correctAnswer = "huanjie",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "环节"
    ),

    Exercise(
        id = "u142_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cakap, terampil",
        sentenceWithBlank = "能干 (________)",
        targetHanzi = "能干",
        targetPinyin = "nénggàn",
        correctAnswer = "nenggan",
        keyboardKeys = listOf("n", "e", "g", "a", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "能干"
    ),

    Exercise(
        id = "u142_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 环节 都 需要 认真 检查。",
        targetPinyin = "Měigè huánjié dōu xūyào rènzhēn jiǎnchá.",
        targetTranslation = "Setiap tahap perlu diperiksa dengan teliti.",
        correctAnswer = "Setiap tahap perlu diperiksa dengan teliti.",
        audioToSpeak = "每个环节都需要认真检查。",
        options = listOf(
            "Setiap tahap perlu diperiksa dengan teliti.",
            "Kita harus melihat hakikat masalah dengan jelas.",
            "Kota ini memiliki keindahan yang unik.",
            "Ponsel baru fungsinya sangat banyak."
        )
    ),

    Exercise(
        id = "u142_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 不仅 聪明 而且 很 能干。",
        targetPinyin = "Tā bùjǐn cōngmíng érqiě hěn nénggàn.",
        targetTranslation = "Dia tidak hanya pintar tetapi juga sangat cakap.",
        correctAnswer = "Dia tidak hanya pintar tetapi juga sangat cakap.",
        illustrationRes = 0,
        audioToSpeak = "她不仅聪明而且很能干。",
        options = listOf(
            "Dia tidak hanya pintar tetapi juga sangat cakap.",
            "Burung kecil terbang dengan bebas.",
            "Padang rumput hijau segar.",
            "Lukisan ini berasal dari karya seorang guru."
        )
    ),

    Exercise(
        id = "u142_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap tahap perlu diperiksa dengan teliti.",
        targetHanzi = "每个 环节 都 需要 认真 检查。",
        targetPinyin = "Měigè huánjié dōu xūyào rènzhēn jiǎnchá.",
        wordChips = listOf("环节:huánjié", "每个:Měigè", "检查。:jiǎnchá.", "都:dōu", "认真:rènzhēn", "需要:xūyào"),
        correctAnswer = "每个,环节,都,需要,认真,检查。",
        illustrationRes = 0,
        audioToSpeak = "每个环节都需要认真检查。"
    ),

    Exercise(
        id = "u142_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak hanya pintar tetapi juga sangat cakap.",
        targetHanzi = "她 不仅 聪明 而且 很 能干。",
        targetPinyin = "Tā bùjǐn cōngmíng érqiě hěn nénggàn.",
        wordChips = listOf("不仅:bùjǐn", "她:Tā", "很:hěn", "而且:érqiě", "聪明:cōngmíng", "能干。:nénggàn."),
        correctAnswer = "她,不仅,聪明,而且,很,能干。",
        audioToSpeak = "她不仅聪明而且很能干。"
    )
)
