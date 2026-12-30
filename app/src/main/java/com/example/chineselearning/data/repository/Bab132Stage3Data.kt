package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage3Part1Exercises = listOf(
    Exercise(
        id = "u132_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们队险胜。",
        targetPinyin = "Wǒmen duì xiǎn shèng.",
        targetTranslation = "Tim kami menang tipis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("队:duì", "险:xiǎn", "胜。:shèng.", "我们:Wǒmen"),
        correctAnswer = "我们,队,险,胜。",
        audioToSpeak = "我们队险胜。"
    ),
    Exercise(
        id = "u132_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她开车非常熟练。",
        targetPinyin = "Tā kāichē fēicháng shúliàn.",
        targetTranslation = "Dia mengemudi dengan sangat mahir.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "她:Tā", "熟练。:shúliàn.", "开车:kāichē"),
        correctAnswer = "她,开车,非常,熟练。",
        audioToSpeak = "她开车非常熟练。"
    ),
    Exercise(
        id = "u132_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们队险胜。",
        targetPinyin = "Wǒmen duì xiǎn shèng.",
        targetTranslation = "Tim kami menang tipis.",
        sentenceWithBlank = "____ 队 险 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "胜。:shèng.", "队:duì", "险:xiǎn"),
        correctAnswer = "我们,胜。",
        audioToSpeak = "我们队险胜。"
    ),
    Exercise(
        id = "u132_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她开车非常熟练。",
        targetPinyin = "Tā kāichē fēicháng shúliàn.",
        targetTranslation = "Dia mengemudi dengan sangat mahir.",
        sentenceWithBlank = "____ 开车 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "熟练。:shúliàn.", "非常:fēicháng", "开车:kāichē"),
        correctAnswer = "她,熟练。",
        audioToSpeak = "她开车非常熟练。"
    ),
    Exercise(
        id = "u132_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胜",
        targetPinyin = "shèng",
        targetTranslation = "menang",
        correctAnswer = "menang",
        audioToSpeak = "胜",
        pictureOptions = listOf(
            PictureOption("u132_s3_p1_opt1_1", "menang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u132_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "训练",
        targetPinyin = "xùnliàn",
        targetTranslation = "berlatih, melatih",
        correctAnswer = "berlatih, melatih",
        audioToSpeak = "训练",
        pictureOptions = listOf(
            PictureOption("u132_s3_p1_opt2_1", "berlatih, melatih", "", R.drawable.art_sport_fitness, true),
            PictureOption("u132_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u132_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u132_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟练",
        targetPinyin = "shúliàn",
        targetTranslation = "mahir, terampil",
        correctAnswer = "mahir, terampil",
        audioToSpeak = "熟练",
        pictureOptions = listOf(
            PictureOption("u132_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s3_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s3_p1_q3_pc1_opt4", "mahir, terampil", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u132_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s3_p1_m3_1", "胜", "shèng", "menang"),
            MatchPairItem("u132_s3_p1_m3_2", "训练", "xùnliàn", "berlatih, melatih"),
            MatchPairItem("u132_s3_p1_m3_3", "熟练", "shúliàn", "mahir, terampil")
        )
    ),

    Exercise(
        id = "u132_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menang",
        sentenceWithBlank = "胜 (________)",
        targetHanzi = "胜",
        targetPinyin = "shèng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "胜"
    ),

    Exercise(
        id = "u132_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlatih, melatih",
        sentenceWithBlank = "训练 (________)",
        targetHanzi = "训练",
        targetPinyin = "xùnliàn",
        correctAnswer = "xunlian",
        keyboardKeys = listOf("x", "u", "n", "l", "i", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "训练"
    ),

    Exercise(
        id = "u132_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队 险 胜。",
        targetPinyin = "Wǒmen duì xiǎn shèng.",
        targetTranslation = "Tim kami menang tipis.",
        correctAnswer = "Tim kami menang tipis.",
        audioToSpeak = "我们队险胜。",
        options = listOf(
            "Tim kami menang tipis.",
            "Setelah berusaha keras, mereka akhirnya meraih juara.",
            "Dia mengemudi dengan sangat mahir.",
            "Para atlet setiap hari tekun berlatih keras."
        )
    ),

    Exercise(
        id = "u132_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 开车 非常 熟练。",
        targetPinyin = "Tā kāichē fēicháng shúliàn.",
        targetTranslation = "Dia mengemudi dengan sangat mahir.",
        correctAnswer = "Dia mengemudi dengan sangat mahir.",
        illustrationRes = 0,
        audioToSpeak = "她开车非常熟练。",
        options = listOf(
            "Dia mengemudi dengan sangat mahir.",
            "Jalan ini sangat lurus.",
            "Dia bekerja sangat keras.",
            "Menyelesaikan tugas ini membutuhkan usaha bersama."
        )
    ),

    Exercise(
        id = "u132_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami menang tipis.",
        targetHanzi = "我们 队 险 胜。",
        targetPinyin = "Wǒmen duì xiǎn shèng.",
        wordChips = listOf("队:duì", "险:xiǎn", "胜。:shèng.", "我们:Wǒmen"),
        correctAnswer = "我们,队,险,胜。",
        illustrationRes = 0,
        audioToSpeak = "我们队险胜。"
    ),

    Exercise(
        id = "u132_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengemudi dengan sangat mahir.",
        targetHanzi = "她 开车 非常 熟练。",
        targetPinyin = "Tā kāichē fēicháng shúliàn.",
        wordChips = listOf("非常:fēicháng", "她:Tā", "熟练。:shúliàn.", "开车:kāichē"),
        correctAnswer = "她,开车,非常,熟练。",
        audioToSpeak = "她开车非常熟练。"
    )
)

val bab132Stage3Part2Exercises = listOf(
    Exercise(
        id = "u132_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "训练",
        targetPinyin = "xùnliàn",
        targetTranslation = "berlatih, melatih",
        correctAnswer = "berlatih, melatih",
        audioToSpeak = "训练",
        pictureOptions = listOf(
            PictureOption("u132_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u132_s3_p2_opt1_1", "berlatih, melatih", "", R.drawable.art_sport_fitness, true),
            PictureOption("u132_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u132_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟练",
        targetPinyin = "shúliàn",
        targetTranslation = "mahir, terampil",
        correctAnswer = "mahir, terampil",
        audioToSpeak = "熟练",
        pictureOptions = listOf(
            PictureOption("u132_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s3_p2_opt2_1", "mahir, terampil", "", R.drawable.art_sport_fitness, true)
        )
    ),

    Exercise(
        id = "u132_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胜",
        targetPinyin = "shèng",
        targetTranslation = "menang",
        correctAnswer = "menang",
        audioToSpeak = "胜",
        pictureOptions = listOf(
            PictureOption("u132_s3_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s3_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u132_s3_p2_q3_pc1_opt2", "menang", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s3_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u132_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s3_p2_m3_1", "胜", "shèng", "menang"),
            MatchPairItem("u132_s3_p2_m3_2", "训练", "xùnliàn", "berlatih, melatih"),
            MatchPairItem("u132_s3_p2_m3_3", "熟练", "shúliàn", "mahir, terampil")
        )
    ),

    Exercise(
        id = "u132_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlatih, melatih",
        sentenceWithBlank = "训练 (________)",
        targetHanzi = "训练",
        targetPinyin = "xùnliàn",
        correctAnswer = "xunlian",
        keyboardKeys = listOf("x", "u", "n", "l", "i", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "训练"
    ),

    Exercise(
        id = "u132_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahir, terampil",
        sentenceWithBlank = "熟练 (________)",
        targetHanzi = "熟练",
        targetPinyin = "shúliàn",
        correctAnswer = "shulian",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "a", "n", "e", "o", "g", "t", "m"),
        audioToSpeak = "熟练"
    ),

    Exercise(
        id = "u132_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动员 每天 都 坚持 刻苦 训练。",
        targetPinyin = "Yùndòngyuán měitiān dōu jiānchí kèkǔ xùnliàn.",
        targetTranslation = "Para atlet setiap hari tekun berlatih keras.",
        correctAnswer = "Para atlet setiap hari tekun berlatih keras.",
        audioToSpeak = "运动员每天都坚持刻苦训练。",
        options = listOf(
            "Para atlet setiap hari tekun berlatih keras.",
            "Tim kami menang tipis.",
            "Dia mengemudi dengan sangat mahir.",
            "Banyak berlatih baru bisa mahir menguasai keahlian ini."
        )
    ),

    Exercise(
        id = "u132_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多练习 才能 熟练 掌握 这项 技能。",
        targetPinyin = "Duōliànxí cáinéng shúliàn zhǎngwò zhèxiàng jìnéng.",
        targetTranslation = "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
        correctAnswer = "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
        illustrationRes = 0,
        audioToSpeak = "多练习才能熟练掌握这项技能。",
        options = listOf(
            "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
            "Dia bekerja sangat keras.",
            "Menyelesaikan tugas ini membutuhkan usaha bersama.",
            "Kamu ikuti saja jalan ini lurus ke depan."
        )
    ),

    Exercise(
        id = "u132_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para atlet setiap hari tekun berlatih keras.",
        targetHanzi = "运动员 每天 都 坚持 刻苦 训练。",
        targetPinyin = "Yùndòngyuán měitiān dōu jiānchí kèkǔ xùnliàn.",
        wordChips = listOf("运动员:Yùndòngyuán", "训练。:xùnliàn.", "每天:měitiān", "坚持:jiānchí", "刻苦:kèkǔ", "都:dōu"),
        correctAnswer = "运动员,每天,都,坚持,刻苦,训练。",
        illustrationRes = 0,
        audioToSpeak = "运动员每天都坚持刻苦训练。"
    ),

    Exercise(
        id = "u132_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
        targetHanzi = "多练习 才能 熟练 掌握 这项 技能。",
        targetPinyin = "Duōliànxí cáinéng shúliàn zhǎngwò zhèxiàng jìnéng.",
        wordChips = listOf("多练习:Duōliànxí", "熟练:shúliàn", "这项:zhèxiàng", "才能:cáinéng", "技能。:jìnéng.", "掌握:zhǎngwò"),
        correctAnswer = "多练习,才能,熟练,掌握,这项,技能。",
        audioToSpeak = "多练习才能熟练掌握这项技能。"
    )
)
