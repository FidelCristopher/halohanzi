package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage7Part1Exercises = listOf(
    Exercise(
        id = "u180_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面路堵了。",
        targetPinyin = "Qiánmiàn lù dǔ le.",
        targetTranslation = "Jalan di depan macet.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前面:Qiánmiàn", "堵:dǔ", "了。:le.", "路:lù"),
        correctAnswer = "前面,路,堵,了。",
        audioToSpeak = "前面路堵了。"
    ),
    Exercise(
        id = "u180_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有一堆书。",
        targetPinyin = "Zhuōzishàng yǒu yī duī shū.",
        targetTranslation = "Di atas meja ada setumpuk buku.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("堆:duī", "书。:shū.", "桌子上:Zhuōzishàng", "一:yī", "有:yǒu"),
        correctAnswer = "桌子上,有,一,堆,书。",
        audioToSpeak = "桌子上有一堆书。"
    ),
    Exercise(
        id = "u180_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面路堵了。",
        targetPinyin = "Qiánmiàn lù dǔ le.",
        targetTranslation = "Jalan di depan macet.",
        sentenceWithBlank = "____ 路 堵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "了。:le.", "堵:dǔ", "路:lù"),
        correctAnswer = "前面,了。",
        audioToSpeak = "前面路堵了。"
    ),
    Exercise(
        id = "u180_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有一堆书。",
        targetPinyin = "Zhuōzishàng yǒu yī duī shū.",
        targetTranslation = "Di atas meja ada setumpuk buku.",
        sentenceWithBlank = "____ 有 一 堆 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子上:Zhuōzishàng", "书。:shū.", "堆:duī", "一:yī"),
        correctAnswer = "桌子上,书。",
        audioToSpeak = "桌子上有一堆书。"
    ),
    Exercise(
        id = "u180_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堆",
        targetPinyin = "duī",
        targetTranslation = "tumpukan; menumpuk",
        correctAnswer = "tumpukan; menumpuk",
        audioToSpeak = "堆",
        pictureOptions = listOf(
            PictureOption("u180_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s7_p1_opt1_1", "tumpukan; menumpuk", "", R.drawable.art_hobby_painting, true),
            PictureOption("u180_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u180_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堵",
        targetPinyin = "dǔ",
        targetTranslation = "macet",
        correctAnswer = "macet",
        audioToSpeak = "堵",
        pictureOptions = listOf(
            PictureOption("u180_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s7_p1_opt2_1", "macet", "", R.drawable.art_log_question, true),
            PictureOption("u180_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u180_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s7_p1_m3_1", "堆", "duī", "tumpukan; menumpuk"),
            MatchPairItem("u180_s7_p1_m3_2", "堵", "dǔ", "macet")
        )
    ),

    Exercise(
        id = "u180_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumpukan; menumpuk",
        sentenceWithBlank = "堆 (________)",
        targetHanzi = "堆",
        targetPinyin = "duī",
        correctAnswer = "dui",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "堆"
    ),

    Exercise(
        id = "u180_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macet",
        sentenceWithBlank = "堵 (________)",
        targetHanzi = "堵",
        targetPinyin = "dǔ",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "堵"
    ),

    Exercise(
        id = "u180_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 路 堵 了。",
        targetPinyin = "Qiánmiàn lù dǔ le.",
        targetTranslation = "Jalan di depan macet.",
        correctAnswer = "Jalan di depan macet.",
        audioToSpeak = "前面路堵了。",
        options = listOf(
            "Jalan di depan macet.",
            "Tadi malam saya menonton dua episode drama baru.",
            "Saya punya sepasang kacamata.",
            "Di atas meja ada sebatang pena."
        )
    ),

    Exercise(
        id = "u180_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子上 有 一 堆 书。",
        targetPinyin = "Zhuōzishàng yǒu yī duī shū.",
        targetTranslation = "Di atas meja ada setumpuk buku.",
        correctAnswer = "Di atas meja ada setumpuk buku.",
        illustrationRes = 0,
        audioToSpeak = "桌子上有一堆书。",
        options = listOf(
            "Di atas meja ada setumpuk buku.",
            "Di langit biru melayang beberapa gumpal awan putih.",
            "Jalan di depan macet.",
            "Pagi hari jalan menuju kantor sangat macet."
        )
    ),

    Exercise(
        id = "u180_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan di depan macet.",
        targetHanzi = "前面 路 堵 了。",
        targetPinyin = "Qiánmiàn lù dǔ le.",
        wordChips = listOf("前面:Qiánmiàn", "堵:dǔ", "了。:le.", "路:lù"),
        correctAnswer = "前面,路,堵,了。",
        illustrationRes = 0,
        audioToSpeak = "前面路堵了。"
    ),

    Exercise(
        id = "u180_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada setumpuk buku.",
        targetHanzi = "桌子上 有 一 堆 书。",
        targetPinyin = "Zhuōzishàng yǒu yī duī shū.",
        wordChips = listOf("堆:duī", "书。:shū.", "桌子上:Zhuōzishàng", "一:yī", "有:yǒu"),
        correctAnswer = "桌子上,有,一,堆,书。",
        audioToSpeak = "桌子上有一堆书。"
    )
)

val bab180Stage7Part2Exercises = listOf(
    Exercise(
        id = "u180_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堵",
        targetPinyin = "dǔ",
        targetTranslation = "macet",
        correctAnswer = "macet",
        audioToSpeak = "堵",
        pictureOptions = listOf(
            PictureOption("u180_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u180_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s7_p2_opt1_1", "macet", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u180_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u180_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "堆",
        targetPinyin = "duī",
        targetTranslation = "tumpukan; menumpuk",
        correctAnswer = "tumpukan; menumpuk",
        audioToSpeak = "堆",
        pictureOptions = listOf(
            PictureOption("u180_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s7_p2_q2_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s7_p2_q2_pc1_opt2", "tumpukan; menumpuk", "", R.drawable.art_hobby_painting, true),
            PictureOption("u180_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u180_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s7_p2_m2_1", "堆", "duī", "tumpukan; menumpuk"),
            MatchPairItem("u180_s7_p2_m2_2", "堵", "dǔ", "macet")
        )
    ),

    Exercise(
        id = "u180_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "macet",
        sentenceWithBlank = "堵 (________)",
        targetHanzi = "堵",
        targetPinyin = "dǔ",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "堵"
    ),

    Exercise(
        id = "u180_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 上班 路 上 很 堵。",
        targetPinyin = "Zǎoshang shàngbān lù shàng hěn dǔ.",
        targetTranslation = "Pagi hari jalan menuju kantor sangat macet.",
        correctAnswer = "Pagi hari jalan menuju kantor sangat macet.",
        audioToSpeak = "早上上班路上很堵。",
        options = listOf(
            "Pagi hari jalan menuju kantor sangat macet.",
            "Saya punya sepasang kacamata.",
            "Di atas meja ada sebatang pena.",
            "Ibu membelikan saya sebuah pisang."
        )
    ),

    Exercise(
        id = "u180_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "房子 旁边 有一 堵 白 墙。",
        targetPinyin = "Fángzi pángbiān yǒuyī dǔ bái qiáng.",
        targetTranslation = "Di samping rumah ada sebuah dinding putih.",
        correctAnswer = "Di samping rumah ada sebuah dinding putih.",
        illustrationRes = 0,
        audioToSpeak = "房子旁边有一堵白墙。",
        options = listOf(
            "Di samping rumah ada sebuah dinding putih.",
            "Jalan di depan macet.",
            "Di atas meja ada setumpuk buku.",
            "Pagi hari jalan menuju kantor sangat macet."
        )
    ),

    Exercise(
        id = "u180_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari jalan menuju kantor sangat macet.",
        targetHanzi = "早上 上班 路 上 很 堵。",
        targetPinyin = "Zǎoshang shàngbān lù shàng hěn dǔ.",
        wordChips = listOf("堵。:dǔ.", "路:lù", "上班:shàngbān", "上:shàng", "早上:Zǎoshang", "很:hěn"),
        correctAnswer = "早上,上班,路,上,很,堵。",
        illustrationRes = 0,
        audioToSpeak = "早上上班路上很堵。"
    ),

    Exercise(
        id = "u180_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di samping rumah ada sebuah dinding putih.",
        targetHanzi = "房子 旁边 有一 堵 白 墙。",
        targetPinyin = "Fángzi pángbiān yǒuyī dǔ bái qiáng.",
        wordChips = listOf("有一:yǒuyī", "墙。:qiáng.", "堵:dǔ", "房子:Fángzi", "旁边:pángbiān", "白:bái"),
        correctAnswer = "房子,旁边,有一,堵,白,墙。",
        audioToSpeak = "房子旁边有一堵白墙。"
    )
)
