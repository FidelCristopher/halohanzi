package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage8Part1Exercises = listOf(
    Exercise(
        id = "u112_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请重复一遍。",
        targetPinyin = "Qǐng chóngfù yī biàn.",
        targetTranslation = "Tolong ulangi satu kali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "一:yī", "重复:chóngfù", "遍。:biàn."),
        correctAnswer = "请,重复,一,遍。",
        audioToSpeak = "请重复一遍。"
    ),
    Exercise(
        id = "u112_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想退这张票。",
        targetPinyin = "Wǒ xiǎng tuì zhèzhāng piào.",
        targetTranslation = "Aku ingin mengembalikan tiket ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "想:xiǎng", "这张:zhèzhāng", "退:tuì", "票。:piào."),
        correctAnswer = "我,想,退,这张,票。",
        audioToSpeak = "我想退这张票。"
    ),
    Exercise(
        id = "u112_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请重复一遍。",
        targetPinyin = "Qǐng chóngfù yī biàn.",
        targetTranslation = "Tolong ulangi satu kali.",
        sentenceWithBlank = "____ 重复 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "遍。:biàn.", "一:yī", "重复:chóngfù"),
        correctAnswer = "请,遍。",
        audioToSpeak = "请重复一遍。"
    ),
    Exercise(
        id = "u112_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想退这张票。",
        targetPinyin = "Wǒ xiǎng tuì zhèzhāng piào.",
        targetTranslation = "Aku ingin mengembalikan tiket ini.",
        sentenceWithBlank = "____ 想 退 这张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "票。:piào.", "想:xiǎng", "这张:zhèzhāng"),
        correctAnswer = "我,票。",
        audioToSpeak = "我想退这张票。"
    ),
    Exercise(
        id = "u112_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重复",
        targetPinyin = "chóngfù",
        targetTranslation = "Mengulang",
        correctAnswer = "Mengulang",
        audioToSpeak = "重复",
        pictureOptions = listOf(
            PictureOption("u112_s8_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s8_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u112_s8_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u112_s8_p1_opt1_1", "Mengulang", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u112_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退",
        targetPinyin = "tuì",
        targetTranslation = "Mundur / mengembalikan",
        correctAnswer = "Mundur / mengembalikan",
        audioToSpeak = "退",
        pictureOptions = listOf(
            PictureOption("u112_s8_p1_opt2_1", "Mundur / mengembalikan", "", R.drawable.art_trans_go, true),
            PictureOption("u112_s8_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u112_s8_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u112_s8_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u112_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s8_p1_m3_1", "重复", "chóngfù", "Mengulang"),
            MatchPairItem("u112_s8_p1_m3_2", "退", "tuì", "Mundur / mengembalikan")
        )
    ),

    Exercise(
        id = "u112_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengulang",
        sentenceWithBlank = "重复 (________)",
        targetHanzi = "重复",
        targetPinyin = "chóngfù",
        correctAnswer = "chongfu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "f", "u", "a", "e", "i", "s", "t"),
        audioToSpeak = "重复"
    ),

    Exercise(
        id = "u112_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mundur / mengembalikan",
        sentenceWithBlank = "退 (________)",
        targetHanzi = "退",
        targetPinyin = "tuì",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "退"
    ),

    Exercise(
        id = "u112_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 重复 一 遍。",
        targetPinyin = "Qǐng chóngfù yī biàn.",
        targetTranslation = "Tolong ulangi satu kali.",
        correctAnswer = "Tolong ulangi satu kali.",
        audioToSpeak = "请重复一遍。",
        options = listOf(
            "Tolong ulangi satu kali.",
            "Aku sangat menantikan liburan.",
            "Semua orang menunggu kereta masuk di pintu.",
            "Kami sangat menantikan pertandingan besok."
        )
    ),

    Exercise(
        id = "u112_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 想 退 这张 票。",
        targetPinyin = "Wǒ xiǎng tuì zhèzhāng piào.",
        targetTranslation = "Aku ingin mengembalikan tiket ini.",
        correctAnswer = "Aku ingin mengembalikan tiket ini.",
        illustrationRes = 0,
        audioToSpeak = "我想退这张票。",
        options = listOf(
            "Aku ingin mengembalikan tiket ini.",
            "Jangan sembarangan menanyakan masalah pribadi orang lain.",
            "Penyair ini menulis banyak puisi yang bagus.",
            "Tolong ulangi satu kali."
        )
    ),

    Exercise(
        id = "u112_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong ulangi satu kali.",
        targetHanzi = "请 重复 一 遍。",
        targetPinyin = "Qǐng chóngfù yī biàn.",
        wordChips = listOf("请:Qǐng", "一:yī", "重复:chóngfù", "遍。:biàn."),
        correctAnswer = "请,重复,一,遍。",
        illustrationRes = 0,
        audioToSpeak = "请重复一遍。"
    ),

    Exercise(
        id = "u112_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku ingin mengembalikan tiket ini.",
        targetHanzi = "我 想 退 这张 票。",
        targetPinyin = "Wǒ xiǎng tuì zhèzhāng piào.",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "这张:zhèzhāng", "退:tuì", "票。:piào."),
        correctAnswer = "我,想,退,这张,票。",
        audioToSpeak = "我想退这张票。"
    )
)

val bab112Stage8Part2Exercises = listOf(
    Exercise(
        id = "u112_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退",
        targetPinyin = "tuì",
        targetTranslation = "Mundur / mengembalikan",
        correctAnswer = "Mundur / mengembalikan",
        audioToSpeak = "退",
        pictureOptions = listOf(
            PictureOption("u112_s8_p2_opt1_1", "Mundur / mengembalikan", "", R.drawable.art_trans_go, true),
            PictureOption("u112_s8_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u112_s8_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u112_s8_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u112_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重复",
        targetPinyin = "chóngfù",
        targetTranslation = "Mengulang",
        correctAnswer = "Mengulang",
        audioToSpeak = "重复",
        pictureOptions = listOf(
            PictureOption("u112_s8_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u112_s8_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u112_s8_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s8_p2_q2_pc1_opt2", "Mengulang", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u112_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s8_p2_m2_1", "重复", "chóngfù", "Mengulang"),
            MatchPairItem("u112_s8_p2_m2_2", "退", "tuì", "Mundur / mengembalikan")
        )
    ),

    Exercise(
        id = "u112_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mundur / mengembalikan",
        sentenceWithBlank = "退 (________)",
        targetHanzi = "退",
        targetPinyin = "tuì",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "退"
    ),

    Exercise(
        id = "u112_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这句话 你 已经 重复 三次 了。",
        targetPinyin = "Zhèjùhuà nǐ yǐjīng chóngfù sāncì le.",
        targetTranslation = "Kalimat ini sudah kamu ulang tiga kali.",
        correctAnswer = "Kalimat ini sudah kamu ulang tiga kali.",
        audioToSpeak = "这句话你已经重复三次了。",
        options = listOf(
            "Kalimat ini sudah kamu ulang tiga kali.",
            "Semua orang menunggu kereta masuk di pintu.",
            "Kami sangat menantikan pertandingan besok.",
            "Dia sangat mementingkan kesehatan."
        )
    ),

    Exercise(
        id = "u112_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 危险， 请 往后 退 一步。",
        targetPinyin = "Qiánmiàn wēixiǎn, qǐng wǎnghòu tuì yībù.",
        targetTranslation = "Di depan berbahaya, silakan mundur selangkah.",
        correctAnswer = "Di depan berbahaya, silakan mundur selangkah.",
        illustrationRes = 0,
        audioToSpeak = "前面危险，请往后退一步。",
        options = listOf(
            "Di depan berbahaya, silakan mundur selangkah.",
            "Penyair ini menulis banyak puisi yang bagus.",
            "Tolong ulangi satu kali.",
            "Aku ingin mengembalikan tiket ini."
        )
    ),

    Exercise(
        id = "u112_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalimat ini sudah kamu ulang tiga kali.",
        targetHanzi = "这句话 你 已经 重复 三次 了。",
        targetPinyin = "Zhèjùhuà nǐ yǐjīng chóngfù sāncì le.",
        wordChips = listOf("你:nǐ", "这句话:Zhèjùhuà", "三次:sāncì", "了。:le.", "重复:chóngfù", "已经:yǐjīng"),
        correctAnswer = "这句话,你,已经,重复,三次,了。",
        illustrationRes = 0,
        audioToSpeak = "这句话你已经重复三次了。"
    ),

    Exercise(
        id = "u112_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan berbahaya, silakan mundur selangkah.",
        targetHanzi = "前面 危险， 请 往后 退 一步。",
        targetPinyin = "Qiánmiàn wēixiǎn, qǐng wǎnghòu tuì yībù.",
        wordChips = listOf("一步。:yībù.", "退:tuì", "危险，:wēixiǎn,", "请:qǐng", "前面:Qiánmiàn", "往后:wǎnghòu"),
        correctAnswer = "前面,危险，,请,往后,退,一步。",
        audioToSpeak = "前面危险，请往后退一步。"
    )
)
