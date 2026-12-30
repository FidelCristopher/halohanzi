package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage1Part1Exercises = listOf(
    Exercise(
        id = "u87_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥每天都健身。",
        targetPinyin = "Gēge měitiān dōu jiànshēn.",
        targetTranslation = "Kakak setiap hari berolahraga kebugaran.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "每天:měitiān", "健身。:jiànshēn.", "哥哥:Gēge"),
        correctAnswer = "哥哥,每天,都,健身。",
        audioToSpeak = "哥哥每天都健身。"
    ),
    Exercise(
        id = "u87_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我流了很多汗。",
        targetPinyin = "Wǒ liú le hěnduō hàn.",
        targetTranslation = "Saya berkeringat sangat banyak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "流:liú", "很多:hěnduō", "了:le", "汗。:hàn."),
        correctAnswer = "我,流,了,很多,汗。",
        audioToSpeak = "我流了很多汗。"
    ),
    Exercise(
        id = "u87_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥每天都健身。",
        targetPinyin = "Gēge měitiān dōu jiànshēn.",
        targetTranslation = "Kakak setiap hari berolahraga kebugaran.",
        sentenceWithBlank = "____ 每天 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "健身。:jiànshēn.", "都:dōu", "每天:měitiān"),
        correctAnswer = "哥哥,健身。",
        audioToSpeak = "哥哥每天都健身。"
    ),
    Exercise(
        id = "u87_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我流了很多汗。",
        targetPinyin = "Wǒ liú le hěnduō hàn.",
        targetTranslation = "Saya berkeringat sangat banyak.",
        sentenceWithBlank = "____ 流 了 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "汗。:hàn.", "流:liú", "很多:hěnduō"),
        correctAnswer = "我,汗。",
        audioToSpeak = "我流了很多汗。"
    ),
    Exercise(
        id = "u87_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健身",
        targetPinyin = "jiànshēn",
        targetTranslation = "Olahraga kebugaran",
        correctAnswer = "Olahraga kebugaran",
        audioToSpeak = "健身",
        pictureOptions = listOf(
            PictureOption("u87_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u87_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u87_s1_p1_opt1_1", "Olahraga kebugaran", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u87_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健身房",
        targetPinyin = "jiànshēnfáng",
        targetTranslation = "Pusat kebugaran / gym",
        correctAnswer = "Pusat kebugaran / gym",
        audioToSpeak = "健身房",
        pictureOptions = listOf(
            PictureOption("u87_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u87_s1_p1_opt2_1", "Pusat kebugaran / gym", "", R.drawable.art_med_healthy, true),
            PictureOption("u87_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u87_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u87_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汗",
        targetPinyin = "hàn",
        targetTranslation = "Keringat",
        correctAnswer = "Keringat",
        audioToSpeak = "汗",
        pictureOptions = listOf(
            PictureOption("u87_s1_p1_q3_pc1_opt1", "Keringat", "", R.drawable.art_weather_hot, true),
            PictureOption("u87_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u87_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u87_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u87_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s1_p1_m3_1", "健身", "jiànshēn", "Olahraga kebugaran"),
            MatchPairItem("u87_s1_p1_m3_2", "健身房", "jiànshēnfáng", "Pusat kebugaran / gym"),
            MatchPairItem("u87_s1_p1_m3_3", "汗", "hàn", "Keringat")
        )
    ),

    Exercise(
        id = "u87_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Olahraga kebugaran",
        sentenceWithBlank = "健身 (________)",
        targetHanzi = "健身",
        targetPinyin = "jiànshēn",
        correctAnswer = "jianshen",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "健身"
    ),

    Exercise(
        id = "u87_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pusat kebugaran / gym",
        sentenceWithBlank = "健身房 (________)",
        targetHanzi = "健身房",
        targetPinyin = "jiànshēnfáng",
        correctAnswer = "jianshenfang",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "f", "g", "o", "u", "t"),
        audioToSpeak = "健身房"
    ),

    Exercise(
        id = "u87_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 每天 都 健身。",
        targetPinyin = "Gēge měitiān dōu jiànshēn.",
        targetTranslation = "Kakak setiap hari berolahraga kebugaran.",
        correctAnswer = "Kakak setiap hari berolahraga kebugaran.",
        audioToSpeak = "哥哥每天都健身。",
        options = listOf(
            "Kakak setiap hari berolahraga kebugaran.",
            "Kakak perempuan suka bermain bola voli.",
            "Akhir pekan ada aktivitas apa?",
            "Sudah duduk lama harus bangun bergerak."
        )
    ),

    Exercise(
        id = "u87_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 流 了 很多 汗。",
        targetPinyin = "Wǒ liú le hěnduō hàn.",
        targetTranslation = "Saya berkeringat sangat banyak.",
        correctAnswer = "Saya berkeringat sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "我流了很多汗。",
        options = listOf(
            "Saya berkeringat sangat banyak.",
            "Sudah duduk lama harus bangun bergerak.",
            "Ikan kecil ini masih hidup.",
            "Tim kami sangat kompak."
        )
    ),

    Exercise(
        id = "u87_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak setiap hari berolahraga kebugaran.",
        targetHanzi = "哥哥 每天 都 健身。",
        targetPinyin = "Gēge měitiān dōu jiànshēn.",
        wordChips = listOf("都:dōu", "每天:měitiān", "健身。:jiànshēn.", "哥哥:Gēge"),
        correctAnswer = "哥哥,每天,都,健身。",
        illustrationRes = 0,
        audioToSpeak = "哥哥每天都健身。"
    ),

    Exercise(
        id = "u87_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berkeringat sangat banyak.",
        targetHanzi = "我 流 了 很多 汗。",
        targetPinyin = "Wǒ liú le hěnduō hàn.",
        wordChips = listOf("我:Wǒ", "流:liú", "很多:hěnduō", "了:le", "汗。:hàn."),
        correctAnswer = "我,流,了,很多,汗。",
        audioToSpeak = "我流了很多汗。"
    )
)

val bab87Stage1Part2Exercises = listOf(
    Exercise(
        id = "u87_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健身房",
        targetPinyin = "jiànshēnfáng",
        targetTranslation = "Pusat kebugaran / gym",
        correctAnswer = "Pusat kebugaran / gym",
        audioToSpeak = "健身房",
        pictureOptions = listOf(
            PictureOption("u87_s1_p2_opt1_1", "Pusat kebugaran / gym", "", R.drawable.art_med_healthy, true),
            PictureOption("u87_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u87_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u87_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汗",
        targetPinyin = "hàn",
        targetTranslation = "Keringat",
        correctAnswer = "Keringat",
        audioToSpeak = "汗",
        pictureOptions = listOf(
            PictureOption("u87_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u87_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u87_s1_p2_opt2_1", "Keringat", "", R.drawable.art_weather_hot, true),
            PictureOption("u87_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u87_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健身",
        targetPinyin = "jiànshēn",
        targetTranslation = "Olahraga kebugaran",
        correctAnswer = "Olahraga kebugaran",
        audioToSpeak = "健身",
        pictureOptions = listOf(
            PictureOption("u87_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u87_s1_p2_q3_pc1_opt1", "Olahraga kebugaran", "", R.drawable.art_med_healthy, true),
            PictureOption("u87_s1_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u87_s1_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u87_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s1_p2_m3_1", "健身", "jiànshēn", "Olahraga kebugaran"),
            MatchPairItem("u87_s1_p2_m3_2", "健身房", "jiànshēnfáng", "Pusat kebugaran / gym"),
            MatchPairItem("u87_s1_p2_m3_3", "汗", "hàn", "Keringat")
        )
    ),

    Exercise(
        id = "u87_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pusat kebugaran / gym",
        sentenceWithBlank = "健身房 (________)",
        targetHanzi = "健身房",
        targetPinyin = "jiànshēnfáng",
        correctAnswer = "jianshenfang",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "f", "g", "o", "u", "t"),
        audioToSpeak = "健身房"
    ),

    Exercise(
        id = "u87_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Keringat",
        sentenceWithBlank = "汗 (________)",
        targetHanzi = "汗",
        targetPinyin = "hàn",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "汗"
    ),

    Exercise(
        id = "u87_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 家 附近 有 个 健身房。",
        targetPinyin = "Wǒmen jiā fùjìn yǒu ge jiànshēnfáng.",
        targetTranslation = "Di dekat rumah kami ada sebuah gym.",
        correctAnswer = "Di dekat rumah kami ada sebuah gym.",
        audioToSpeak = "我们家附近有个健身房。",
        options = listOf(
            "Di dekat rumah kami ada sebuah gym.",
            "Akhir pekan ada aktivitas apa?",
            "Sudah duduk lama harus bangun bergerak.",
            "Ikan kecil ini masih hidup."
        )
    ),

    Exercise(
        id = "u87_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "下班 后 我 常 去 健身房。",
        targetPinyin = "Xiàbān hòu wǒ cháng qù jiànshēnfáng.",
        targetTranslation = "Sepulang kerja saya sering pergi ke gym.",
        correctAnswer = "Sepulang kerja saya sering pergi ke gym.",
        illustrationRes = 0,
        audioToSpeak = "下班后我常去健身房。",
        options = listOf(
            "Sepulang kerja saya sering pergi ke gym.",
            "Ikan kecil ini masih hidup.",
            "Tim kami sangat kompak.",
            "Dia adalah anggota tim sepak bola."
        )
    ),

    Exercise(
        id = "u87_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dekat rumah kami ada sebuah gym.",
        targetHanzi = "我们 家 附近 有 个 健身房。",
        targetPinyin = "Wǒmen jiā fùjìn yǒu ge jiànshēnfáng.",
        wordChips = listOf("附近:fùjìn", "有:yǒu", "健身房。:jiànshēnfáng.", "我们:Wǒmen", "家:jiā", "个:ge"),
        correctAnswer = "我们,家,附近,有,个,健身房。",
        illustrationRes = 0,
        audioToSpeak = "我们家附近有个健身房。"
    ),

    Exercise(
        id = "u87_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepulang kerja saya sering pergi ke gym.",
        targetHanzi = "下班 后 我 常 去 健身房。",
        targetPinyin = "Xiàbān hòu wǒ cháng qù jiànshēnfáng.",
        wordChips = listOf("去:qù", "健身房。:jiànshēnfáng.", "常:cháng", "我:wǒ", "后:hòu", "下班:Xiàbān"),
        correctAnswer = "下班,后,我,常,去,健身房。",
        audioToSpeak = "下班后我常去健身房。"
    )
)
