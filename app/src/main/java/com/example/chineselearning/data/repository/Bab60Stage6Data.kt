package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab60Stage6Part1Exercises = listOf(
    Exercise(
        id = "u60_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师表扬了我。",
        targetPinyin = "Lǎoshī biǎoyáng le wǒ.",
        targetTranslation = "Guru memuji saya.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("表扬:biǎoyáng", "我。:wǒ.", "老师:Lǎoshī", "了:le"),
        correctAnswer = "老师,表扬,了,我。",
        audioToSpeak = "老师表扬了我。"
    ),
    Exercise(
        id = "u60_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他已经答应了。",
        targetPinyin = "Tā yǐjīng dāying le.",
        targetTranslation = "Dia sudah menyetujuinya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("答应:dāying", "他:Tā", "了。:le.", "已经:yǐjīng"),
        correctAnswer = "他,已经,答应,了。",
        audioToSpeak = "他已经答应了。"
    ),
    Exercise(
        id = "u60_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师表扬了我。",
        targetPinyin = "Lǎoshī biǎoyáng le wǒ.",
        targetTranslation = "Guru memuji saya.",
        sentenceWithBlank = "____ 表扬 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "我。:wǒ.", "表扬:biǎoyáng", "了:le"),
        correctAnswer = "老师,我。",
        audioToSpeak = "老师表扬了我。"
    ),
    Exercise(
        id = "u60_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他已经答应了。",
        targetPinyin = "Tā yǐjīng dāying le.",
        targetTranslation = "Dia sudah menyetujuinya.",
        sentenceWithBlank = "____ 已经 答应 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "答应:dāying", "已经:yǐjīng"),
        correctAnswer = "他,了。",
        audioToSpeak = "他已经答应了。"
    ),
    Exercise(
        id = "u60_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答应",
        targetPinyin = "dāying",
        targetTranslation = "Menyetujui / berjanji",
        correctAnswer = "Menyetujui / berjanji",
        audioToSpeak = "答应",
        pictureOptions = listOf(
            PictureOption("u60_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u60_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u60_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u60_s6_p1_opt1_1", "Menyetujui / berjanji", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u60_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表扬",
        targetPinyin = "biǎoyáng",
        targetTranslation = "Memuji",
        correctAnswer = "Memuji",
        audioToSpeak = "表扬",
        pictureOptions = listOf(
            PictureOption("u60_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u60_s6_p1_opt2_1", "Memuji", "", R.drawable.art_time_clock, true),
            PictureOption("u60_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u60_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u60_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批评",
        targetPinyin = "pīpíng",
        targetTranslation = "Mengkritik",
        correctAnswer = "Mengkritik",
        audioToSpeak = "批评",
        pictureOptions = listOf(
            PictureOption("u60_s6_p1_q3_pc1_opt1", "Mengkritik", "", R.drawable.art_etq_bow, true),
            PictureOption("u60_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u60_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s6_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u60_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s6_p1_m3_1", "答应", "dāying", "Menyetujui / berjanji"),
            MatchPairItem("u60_s6_p1_m3_2", "表扬", "biǎoyáng", "Memuji"),
            MatchPairItem("u60_s6_p1_m3_3", "批评", "pīpíng", "Mengkritik")
        )
    ),

    Exercise(
        id = "u60_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyetujui / berjanji",
        sentenceWithBlank = "答应 (________)",
        targetHanzi = "答应",
        targetPinyin = "dāying",
        correctAnswer = "daying",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "答应"
    ),

    Exercise(
        id = "u60_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memuji",
        sentenceWithBlank = "表扬 (________)",
        targetHanzi = "表扬",
        targetPinyin = "biǎoyáng",
        correctAnswer = "biaoyang",
        keyboardKeys = listOf("b", "i", "a", "o", "y", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "表扬"
    ),

    Exercise(
        id = "u60_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 表扬 了 我。",
        targetPinyin = "Lǎoshī biǎoyáng le wǒ.",
        targetTranslation = "Guru memuji saya.",
        correctAnswer = "Guru memuji saya.",
        audioToSpeak = "老师表扬了我。",
        options = listOf(
            "Guru memuji saya.",
            "Tolong segera balas saya.",
            "Apa jawaban dari pertanyaan ini?",
            "Saya belum menerima balasannya."
        )
    ),

    Exercise(
        id = "u60_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 已经 答应 了。",
        targetPinyin = "Tā yǐjīng dāying le.",
        targetTranslation = "Dia sudah menyetujuinya.",
        correctAnswer = "Dia sudah menyetujuinya.",
        illustrationRes = 0,
        audioToSpeak = "他已经答应了。",
        options = listOf(
            "Dia sudah menyetujuinya.",
            "Guru memuji saya.",
            "Dia terlambat, guru mengkritiknya.",
            "Ayah berjanji mengajak saya bermain di akhir pekan."
        )
    ),

    Exercise(
        id = "u60_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memuji saya.",
        targetHanzi = "老师 表扬 了 我。",
        targetPinyin = "Lǎoshī biǎoyáng le wǒ.",
        wordChips = listOf("表扬:biǎoyáng", "我。:wǒ.", "老师:Lǎoshī", "了:le"),
        correctAnswer = "老师,表扬,了,我。",
        illustrationRes = 0,
        audioToSpeak = "老师表扬了我。"
    ),

    Exercise(
        id = "u60_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah menyetujuinya.",
        targetHanzi = "他 已经 答应 了。",
        targetPinyin = "Tā yǐjīng dāying le.",
        wordChips = listOf("答应:dāying", "他:Tā", "了。:le.", "已经:yǐjīng"),
        correctAnswer = "他,已经,答应,了。",
        audioToSpeak = "他已经答应了。"
    )
)

val bab60Stage6Part2Exercises = listOf(
    Exercise(
        id = "u60_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表扬",
        targetPinyin = "biǎoyáng",
        targetTranslation = "Memuji",
        correctAnswer = "Memuji",
        audioToSpeak = "表扬",
        pictureOptions = listOf(
            PictureOption("u60_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u60_s6_p2_opt1_1", "Memuji", "", R.drawable.art_time_clock, true),
            PictureOption("u60_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u60_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u60_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批评",
        targetPinyin = "pīpíng",
        targetTranslation = "Mengkritik",
        correctAnswer = "Mengkritik",
        audioToSpeak = "批评",
        pictureOptions = listOf(
            PictureOption("u60_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u60_s6_p2_opt2_1", "Mengkritik", "", R.drawable.art_etq_bow, true),
            PictureOption("u60_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u60_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u60_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "答应",
        targetPinyin = "dāying",
        targetTranslation = "Menyetujui / berjanji",
        correctAnswer = "Menyetujui / berjanji",
        audioToSpeak = "答应",
        pictureOptions = listOf(
            PictureOption("u60_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u60_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u60_s6_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u60_s6_p2_q3_pc1_opt1", "Menyetujui / berjanji", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u60_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u60_s6_p2_m3_1", "答应", "dāying", "Menyetujui / berjanji"),
            MatchPairItem("u60_s6_p2_m3_2", "表扬", "biǎoyáng", "Memuji"),
            MatchPairItem("u60_s6_p2_m3_3", "批评", "pīpíng", "Mengkritik")
        )
    ),

    Exercise(
        id = "u60_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memuji",
        sentenceWithBlank = "表扬 (________)",
        targetHanzi = "表扬",
        targetPinyin = "biǎoyáng",
        correctAnswer = "biaoyang",
        keyboardKeys = listOf("b", "i", "a", "o", "y", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "表扬"
    ),

    Exercise(
        id = "u60_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengkritik",
        sentenceWithBlank = "批评 (________)",
        targetHanzi = "批评",
        targetPinyin = "pīpíng",
        correctAnswer = "piping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "批评"
    ),

    Exercise(
        id = "u60_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 迟到， 老师 批评 了 他。",
        targetPinyin = "Tā chídào, lǎoshī pīpíng le tā.",
        targetTranslation = "Dia terlambat, guru mengkritiknya.",
        correctAnswer = "Dia terlambat, guru mengkritiknya.",
        audioToSpeak = "他迟到，老师批评了他。",
        options = listOf(
            "Dia terlambat, guru mengkritiknya.",
            "Apa jawaban dari pertanyaan ini?",
            "Saya belum menerima balasannya.",
            "Saya menerima saranmu."
        )
    ),

    Exercise(
        id = "u60_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 答应 周末 带 我 玩。",
        targetPinyin = "Bàba dāying zhōumò dài wǒ wán.",
        targetTranslation = "Ayah berjanji mengajak saya bermain di akhir pekan.",
        correctAnswer = "Ayah berjanji mengajak saya bermain di akhir pekan.",
        illustrationRes = 0,
        audioToSpeak = "爸爸答应周末带我玩。",
        options = listOf(
            "Ayah berjanji mengajak saya bermain di akhir pekan.",
            "Dia sudah menyetujuinya.",
            "Dia terlambat, guru mengkritiknya.",
            "Lelucon ini sangat lucu."
        )
    ),

    Exercise(
        id = "u60_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia terlambat, guru mengkritiknya.",
        targetHanzi = "他 迟到， 老师 批评 了 他。",
        targetPinyin = "Tā chídào, lǎoshī pīpíng le tā.",
        wordChips = listOf("他:Tā", "批评:pīpíng", "他。:tā.", "了:le", "老师:lǎoshī", "迟到，:chídào,"),
        correctAnswer = "他,迟到，,老师,批评,了,他。",
        illustrationRes = 0,
        audioToSpeak = "他迟到，老师批评了他。"
    ),

    Exercise(
        id = "u60_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah berjanji mengajak saya bermain di akhir pekan.",
        targetHanzi = "爸爸 答应 周末 带 我 玩。",
        targetPinyin = "Bàba dāying zhōumò dài wǒ wán.",
        wordChips = listOf("玩。:wán.", "答应:dāying", "带:dài", "我:wǒ", "周末:zhōumò", "爸爸:Bàba"),
        correctAnswer = "爸爸,答应,周末,带,我,玩。",
        audioToSpeak = "爸爸答应周末带我玩。"
    )
)
