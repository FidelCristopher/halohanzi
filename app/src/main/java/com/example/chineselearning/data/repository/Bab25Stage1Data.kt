package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 1: Olahraga & Berlari
 * Kosakata: 运动 (yùndòng), 跑 (pǎo)
 */

val bab25Stage1Part1Exercises = listOf(
    Exercise(
        id = "u25_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你喜欢什么运动",
        targetPinyin = "Nǐ xǐhuan shénme yùndòng",
        targetTranslation = "Kamu suka olahraga apa?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "运动:yùndòng", "你:Nǐ", "什么:shénme"),
        correctAnswer = "你,喜欢,什么,运动",
        audioToSpeak = "你喜欢什么运动。"
    ),
    Exercise(
        id = "u25_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他跑得非常快",
        targetPinyin = "Tā pǎode fēicháng kuài",
        targetTranslation = "Dia berlari sangat cepat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "快:kuài", "跑得:pǎode", "他:Tā"),
        correctAnswer = "他,跑得,非常,快",
        audioToSpeak = "他跑得非常快。"
    ),
    Exercise(
        id = "u25_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你喜欢什么运动",
        targetPinyin = "Nǐ xǐhuan shénme yùndòng",
        targetTranslation = "Kamu suka olahraga apa?",
        sentenceWithBlank = "____ 喜欢 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "运动:yùndòng", "喜欢:xǐhuan", "什么:shénme"),
        correctAnswer = "你,运动",
        audioToSpeak = "你喜欢什么运动。"
    ),
    Exercise(
        id = "u25_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他跑得非常快",
        targetPinyin = "Tā pǎode fēicháng kuài",
        targetTranslation = "Dia berlari sangat cepat.",
        sentenceWithBlank = "____ 跑得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "快:kuài", "非常:fēicháng", "跑得:pǎode"),
        correctAnswer = "他,快",
        audioToSpeak = "他跑得非常快。"
    ),
    Exercise(
        id = "u25_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s1_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u25_s1_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u25_s1_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u25_s1_p1_p1_1", "olahraga", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u25_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s1_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u25_s1_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u25_s1_p1_p2_1", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s1_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u25_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑步",
        targetPinyin = "pǎobù",
        targetTranslation = "lari pagi / joging",
        correctAnswer = "lari pagi / joging",
        audioToSpeak = "跑步",
        pictureOptions = listOf(
            PictureOption("u25_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u25_s1_p1_q3_pc1_opt2", "lari pagi / joging", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u25_s1_p1_q3_pc1_opt3", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u25_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踢",
        targetPinyin = "tī",
        targetTranslation = "menendang",
        correctAnswer = "menendang",
        audioToSpeak = "踢",
        pictureOptions = listOf(
            PictureOption("u25_s1_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u25_s1_p1_q3_pc2_opt3", "menendang", "", R.drawable.art_two_friends, true),
            PictureOption("u25_s1_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u25_s1_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u25_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s1_p1_q3_1", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s1_p1_q3_2", "跑", "pǎo", "berlari"),
            MatchPairItem("u25_s1_p1_q3_3", "跑步", "pǎobù", "lari pagi / joging"),
            MatchPairItem("u25_s1_p1_q3_4", "踢", "tī", "menendang")
        )
    ),
    Exercise(
        id = "u25_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga",
        sentenceWithBlank = "运动 (________)",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        correctAnswer = "yundong",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "运动"
    ),
    Exercise(
        id = "u25_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlari",
        sentenceWithBlank = "跑 (________)",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        correctAnswer = "pao",
        keyboardKeys = listOf("p", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "跑"
    ),
    Exercise(
        id = "u25_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 喜欢 什么 运动",
        targetPinyin = "Nǐ xǐhuan shénme yùndòng",
        targetTranslation = "Kamu suka olahraga apa?",
        options = listOf(
            "Kamu suka olahraga apa?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu suka olahraga apa?",
        audioToSpeak = "你喜欢什么运动。"
    ),
    Exercise(
        id = "u25_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 跑得 非常 快",
        targetPinyin = "Tā pǎode fēicháng kuài",
        targetTranslation = "Dia berlari sangat cepat.",
        options = listOf(
            "Dia berlari sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia berlari sangat cepat.",
        audioToSpeak = "他跑得非常快。"
    ),
    Exercise(
        id = "u25_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 喜欢 什么 运动",
        targetPinyin = "Nǐ xǐhuan shénme yùndòng",
        targetTranslation = "Kamu suka olahraga apa?",
        sentenceWithBlank = "Kamu suka ________ apa?",
        options = listOf("menendang", "lari pagi", "berlari", "olahraga"),
        correctAnswer = "olahraga",
        audioToSpeak = "你喜欢什么运动。"
    ),
    Exercise(
        id = "u25_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu suka olahraga apa?",
        targetHanzi = "你 喜欢 什么 运动",
        targetPinyin = "Nǐ xǐhuan shénme yùndòng",
        wordChips = listOf("喜欢:xǐhuan", "运动:yùndòng", "你:Nǐ", "什么:shénme"),
        correctAnswer = "你,喜欢,什么,运动",
        illustrationRes = 0,
        audioToSpeak = "你喜欢什么运动。"
    ),
    Exercise(
        id = "u25_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia berlari sangat cepat.",
        targetHanzi = "他 跑得 非常 快",
        targetPinyin = "Tā pǎode fēicháng kuài",
        wordChips = listOf("非常:fēicháng", "快:kuài", "跑得:pǎode", "他:Tā"),
        correctAnswer = "他,跑得,非常,快",
        audioToSpeak = "他跑得非常快。"
    )
)

val bab25Stage1Part2Exercises = listOf(
    Exercise(
        id = "u25_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s1_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u25_s1_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u25_s1_p2_p1_1", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s1_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u25_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s1_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u25_s1_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u25_s1_p2_p2_1", "berlari", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s1_p2_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u25_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑步",
        targetPinyin = "pǎobù",
        targetTranslation = "lari pagi / joging",
        correctAnswer = "lari pagi / joging",
        audioToSpeak = "跑步",
        pictureOptions = listOf(
            PictureOption("u25_s1_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u25_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u25_s1_p2_q3_pc1_opt4", "lari pagi / joging", "", R.drawable.art_sport_running, true),
            PictureOption("u25_s1_p2_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),
    Exercise(
        id = "u25_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "踢",
        targetPinyin = "tī",
        targetTranslation = "menendang",
        correctAnswer = "menendang",
        audioToSpeak = "踢",
        pictureOptions = listOf(
            PictureOption("u25_s1_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u25_s1_p2_q3_pc2_opt2", "menendang", "", R.drawable.art_two_friends, true),
            PictureOption("u25_s1_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u25_s1_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u25_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s1_p2_q3_1", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s1_p2_q3_2", "跑", "pǎo", "berlari"),
            MatchPairItem("u25_s1_p2_q3_3", "跑步", "pǎobù", "lari pagi / joging"),
            MatchPairItem("u25_s1_p2_q3_4", "踢", "tī", "menendang")
        )
    ),
    Exercise(
        id = "u25_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga",
        sentenceWithBlank = "运动 (________)",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        correctAnswer = "yundong",
        keyboardKeys = listOf("y", "u", "n", "d", "o", "g", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "运动"
    ),
    Exercise(
        id = "u25_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlari",
        sentenceWithBlank = "跑 (________)",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        correctAnswer = "pao",
        keyboardKeys = listOf("p", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "跑"
    ),
    Exercise(
        id = "u25_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 运动半 小时 身体更 健康",
        targetPinyin = "Měitiān jiānchí yùndòngbàn xiǎoshí shēntǐgèng jiànkāng",
        targetTranslation = "Rutin olahraga setengah jam setiap hari membuat tubuh lebih sehat.",
        options = listOf(
            "Rutin olahraga setengah jam setiap hari membuat tubuh lebih sehat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin olahraga setengah jam setiap hari membuat tubuh lebih sehat.",
        audioToSpeak = "每天坚持运动半小时身体更健康。"
    ),
    Exercise(
        id = "u25_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快下雨 了大家 赶紧 往 屋里 跑",
        targetPinyin = "Kuàixiàyǔ ledàjiā gǎnjǐn wǎng wūlǐ pǎo",
        targetTranslation = "Sebentar lagi hujan, semua cepat berlari masuk ke dalam.",
        options = listOf(
            "Sebentar lagi hujan, semua cepat berlari masuk ke dalam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebentar lagi hujan, semua cepat berlari masuk ke dalam.",
        audioToSpeak = "快下雨了大家赶紧往屋里跑。"
    ),
    Exercise(
        id = "u25_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 坚持 运动半 小时 身体更 健康",
        targetPinyin = "Měitiān jiānchí yùndòngbàn xiǎoshí shēntǐgèng jiànkāng",
        targetTranslation = "Rutin olahraga setengah jam setiap hari membuat tubuh lebih sehat.",
        sentenceWithBlank = "Rutin ________ setengah jam setiap hari membuat tubuh lebih sehat.",
        options = listOf("menendang", "olahraga", "lari pagi", "berlari"),
        correctAnswer = "olahraga",
        audioToSpeak = "每天坚持运动半小时身体更健康。"
    ),
    Exercise(
        id = "u25_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rutin olahraga setengah jam setiap hari membuat tubuh lebih sehat.",
        targetHanzi = "每天 坚持 运动半 小时 身体更 健康",
        targetPinyin = "Měitiān jiānchí yùndòngbàn xiǎoshí shēntǐgèng jiànkāng",
        wordChips = listOf("运动半:yùndòngbàn", "健康:jiànkāng", "身体更:shēntǐgèng", "小时:xiǎoshí", "每天:Měitiān", "坚持:jiānchí"),
        correctAnswer = "每天,坚持,运动半,小时,身体更,健康",
        illustrationRes = 0,
        audioToSpeak = "每天坚持运动半小时身体更健康。"
    ),
    Exercise(
        id = "u25_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebentar lagi hujan, semua cepat berlari masuk ke dalam.",
        targetHanzi = "快下雨 了大家 赶紧 往 屋里 跑",
        targetPinyin = "Kuàixiàyǔ ledàjiā gǎnjǐn wǎng wūlǐ pǎo",
        wordChips = listOf("屋里:wūlǐ", "快下雨:Kuàixiàyǔ", "往:wǎng", "了大家:ledàjiā", "赶紧:gǎnjǐn", "跑:pǎo"),
        correctAnswer = "快下雨,了大家,赶紧,往,屋里,跑",
        audioToSpeak = "快下雨了大家赶紧往屋里跑。"
    )
)
