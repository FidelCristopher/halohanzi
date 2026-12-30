package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage3Part1Exercises = listOf(
    Exercise(
        id = "u102_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天有一场比赛。",
        targetPinyin = "Míngtiān yǒu yì chǎng bǐsài.",
        targetTranslation = "Besok ada satu pertandingan.",
        dialogueSpeakerText = "我去了一趟银行。",
        dialogueSpeakerPinyin = "Wǒ qùle yí tàng yínháng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yì", "场:chǎng", "比赛。:bǐsài.", "明天:Míngtiān", "有:yǒu"),
        correctAnswer = "明天,有,一,场,比赛。",
        audioToSpeak = "明天有一场比赛。"
    ),
    Exercise(
        id = "u102_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去了一趟银行。",
        targetPinyin = "Wǒ qùle yí tàng yínháng.",
        targetTranslation = "Aku pergi ke bank sekali.",
        dialogueSpeakerText = "明天有一场比赛。",
        dialogueSpeakerPinyin = "Míngtiān yǒu yì chǎng bǐsài.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "去了:qùle", "一:yí", "银行。:yínháng.", "趟:tàng"),
        correctAnswer = "我,去了,一,趟,银行。",
        audioToSpeak = "我去了一趟银行。"
    ),
    Exercise(
        id = "u102_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天有一场比赛。",
        targetPinyin = "Míngtiān yǒu yì chǎng bǐsài.",
        targetTranslation = "Besok ada satu pertandingan.",
        sentenceWithBlank = "____ 有 一 场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "比赛。:bǐsài.", "一:yì", "场:chǎng"),
        correctAnswer = "明天,比赛。",
        audioToSpeak = "明天有一场比赛。"
    ),
    Exercise(
        id = "u102_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去了一趟银行。",
        targetPinyin = "Wǒ qùle yí tàng yínháng.",
        targetTranslation = "Aku pergi ke bank sekali.",
        sentenceWithBlank = "____ 去了 一 趟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "银行。:yínháng.", "去了:qùle", "一:yí"),
        correctAnswer = "我,银行。",
        audioToSpeak = "我去了一趟银行。"
    ),
    Exercise(
        id = "u102_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场",
        targetPinyin = "chǎng",
        targetTranslation = "Satuan acara / pertandingan",
        correctAnswer = "Satuan acara / pertandingan",
        audioToSpeak = "场",
        pictureOptions = listOf(
            PictureOption("u102_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u102_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s3_p1_opt1_1", "Satuan acara / pertandingan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u102_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u102_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趟",
        targetPinyin = "tàng",
        targetTranslation = "Satuan perjalanan",
        correctAnswer = "Satuan perjalanan",
        audioToSpeak = "趟",
        pictureOptions = listOf(
            PictureOption("u102_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s3_p1_opt2_1", "Satuan perjalanan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u102_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u102_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顿",
        targetPinyin = "dùn",
        targetTranslation = "Satuan makan",
        correctAnswer = "Satuan makan",
        audioToSpeak = "顿",
        pictureOptions = listOf(
            PictureOption("u102_s3_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s3_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u102_s3_p1_q3_pc1_opt1", "Satuan makan", "", R.drawable.art_action_eat, true),
            PictureOption("u102_s3_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u102_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s3_p1_m3_1", "场", "chǎng", "Satuan acara / pertandingan"),
            MatchPairItem("u102_s3_p1_m3_2", "趟", "tàng", "Satuan perjalanan"),
            MatchPairItem("u102_s3_p1_m3_3", "顿", "dùn", "Satuan makan")
        )
    ),

    Exercise(
        id = "u102_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan acara / pertandingan",
        sentenceWithBlank = "场 (________)",
        targetHanzi = "场",
        targetPinyin = "chǎng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "场"
    ),

    Exercise(
        id = "u102_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan perjalanan",
        sentenceWithBlank = "趟 (________)",
        targetHanzi = "趟",
        targetPinyin = "tàng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "趟"
    ),

    Exercise(
        id = "u102_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 有 一 场 比赛。",
        targetPinyin = "Míngtiān yǒu yì chǎng bǐsài.",
        targetTranslation = "Besok ada satu pertandingan.",
        correctAnswer = "Besok ada satu pertandingan.",
        audioToSpeak = "明天有一场比赛。",
        options = listOf(
            "Besok ada satu pertandingan.",
            "Kakak perempuan bisa menyanyikan dua lagu Mandarin.",
            "Aku pergi ke bank sekali.",
            "Ayo kita makan malam bersama."
        )
    ),

    Exercise(
        id = "u102_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 去了 一 趟 银行。",
        targetPinyin = "Wǒ qùle yí tàng yínháng.",
        targetTranslation = "Aku pergi ke bank sekali.",
        correctAnswer = "Aku pergi ke bank sekali.",
        illustrationRes = 0,
        audioToSpeak = "我去了一趟银行。",
        options = listOf(
            "Aku pergi ke bank sekali.",
            "Tolong pesan dua porsi mi.",
            "Aku makan dua iris roti.",
            "Di depan ada sebuah gunung yang tinggi."
        )
    ),

    Exercise(
        id = "u102_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ada satu pertandingan.",
        targetHanzi = "明天 有 一 场 比赛。",
        targetPinyin = "Míngtiān yǒu yì chǎng bǐsài.",
        wordChips = listOf("一:yì", "场:chǎng", "比赛。:bǐsài.", "明天:Míngtiān", "有:yǒu"),
        correctAnswer = "明天,有,一,场,比赛。",
        illustrationRes = 0,
        audioToSpeak = "明天有一场比赛。"
    ),

    Exercise(
        id = "u102_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku pergi ke bank sekali.",
        targetHanzi = "我 去了 一 趟 银行。",
        targetPinyin = "Wǒ qùle yí tàng yínháng.",
        wordChips = listOf("我:Wǒ", "去了:qùle", "一:yí", "银行。:yínháng.", "趟:tàng"),
        correctAnswer = "我,去了,一,趟,银行。",
        audioToSpeak = "我去了一趟银行。"
    )
)

val bab102Stage3Part2Exercises = listOf(
    Exercise(
        id = "u102_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趟",
        targetPinyin = "tàng",
        targetTranslation = "Satuan perjalanan",
        correctAnswer = "Satuan perjalanan",
        audioToSpeak = "趟",
        pictureOptions = listOf(
            PictureOption("u102_s3_p2_opt1_1", "Satuan perjalanan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u102_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u102_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u102_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u102_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顿",
        targetPinyin = "dùn",
        targetTranslation = "Satuan makan",
        correctAnswer = "Satuan makan",
        audioToSpeak = "顿",
        pictureOptions = listOf(
            PictureOption("u102_s3_p2_opt2_1", "Satuan makan", "", R.drawable.art_action_eat, true),
            PictureOption("u102_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u102_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u102_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场",
        targetPinyin = "chǎng",
        targetTranslation = "Satuan acara / pertandingan",
        correctAnswer = "Satuan acara / pertandingan",
        audioToSpeak = "场",
        pictureOptions = listOf(
            PictureOption("u102_s3_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u102_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u102_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s3_p2_q3_pc1_opt4", "Satuan acara / pertandingan", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u102_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s3_p2_m3_1", "场", "chǎng", "Satuan acara / pertandingan"),
            MatchPairItem("u102_s3_p2_m3_2", "趟", "tàng", "Satuan perjalanan"),
            MatchPairItem("u102_s3_p2_m3_3", "顿", "dùn", "Satuan makan")
        )
    ),

    Exercise(
        id = "u102_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan perjalanan",
        sentenceWithBlank = "趟 (________)",
        targetHanzi = "趟",
        targetPinyin = "tàng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "趟"
    ),

    Exercise(
        id = "u102_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan makan",
        sentenceWithBlank = "顿 (________)",
        targetHanzi = "顿",
        targetPinyin = "dùn",
        correctAnswer = "dun",
        keyboardKeys = listOf("d", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "顿"
    ),

    Exercise(
        id = "u102_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 吃 顿 晚饭 吧。",
        targetPinyin = "Wǒmen yìqǐ chī dùn wǎnfàn ba.",
        targetTranslation = "Ayo kita makan malam bersama.",
        correctAnswer = "Ayo kita makan malam bersama.",
        audioToSpeak = "我们一起吃顿晚饭吧。",
        options = listOf(
            "Ayo kita makan malam bersama.",
            "Besok ada satu pertandingan.",
            "Aku pergi ke bank sekali.",
            "Malam ini aku mampir ke supermarket sebentar."
        )
    ),

    Exercise(
        id = "u102_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 我 去 超市 一 趟。",
        targetPinyin = "Wǎnshang wǒ qù chāoshì yí tàng.",
        targetTranslation = "Malam ini aku mampir ke supermarket sebentar.",
        correctAnswer = "Malam ini aku mampir ke supermarket sebentar.",
        illustrationRes = 0,
        audioToSpeak = "晚上我去超市一趟。",
        options = listOf(
            "Malam ini aku mampir ke supermarket sebentar.",
            "Aku makan dua iris roti.",
            "Di depan ada sebuah gunung yang tinggi.",
            "Ayah setiap hari membaca selembar koran."
        )
    ),

    Exercise(
        id = "u102_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayo kita makan malam bersama.",
        targetHanzi = "我们 一起 吃 顿 晚饭 吧。",
        targetPinyin = "Wǒmen yìqǐ chī dùn wǎnfàn ba.",
        wordChips = listOf("顿:dùn", "一起:yìqǐ", "吃:chī", "晚饭:wǎnfàn", "我们:Wǒmen", "吧。:ba."),
        correctAnswer = "我们,一起,吃,顿,晚饭,吧。",
        illustrationRes = 0,
        audioToSpeak = "我们一起吃顿晚饭吧。"
    ),

    Exercise(
        id = "u102_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini aku mampir ke supermarket sebentar.",
        targetHanzi = "晚上 我 去 超市 一 趟。",
        targetPinyin = "Wǎnshang wǒ qù chāoshì yí tàng.",
        wordChips = listOf("趟。:tàng.", "去:qù", "晚上:Wǎnshang", "一:yí", "我:wǒ", "超市:chāoshì"),
        correctAnswer = "晚上,我,去,超市,一,趟。",
        audioToSpeak = "晚上我去超市一趟。"
    )
)
