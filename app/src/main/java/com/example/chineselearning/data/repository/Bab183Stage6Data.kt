package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage6Part1Exercises = listOf(
    Exercise(
        id = "u183_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们相处得很好。",
        targetPinyin = "Wǒmen xiāngchǔ de hěn hǎo.",
        targetTranslation = "Kami bergaul dengan sangat baik.",
        dialogueSpeakerText = "课堂互动很有趣。",
        dialogueSpeakerPinyin = "Kètáng hùdòng hěn yǒuqù.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "相处:xiāngchǔ", "得:de", "我们:Wǒmen", "好。:hǎo."),
        correctAnswer = "我们,相处,得,很,好。",
        audioToSpeak = "我们相处得很好。"
    ),
    Exercise(
        id = "u183_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "课堂互动很有趣。",
        targetPinyin = "Kètáng hùdòng hěn yǒuqù.",
        targetTranslation = "Interaksi di kelas sangat menarik.",
        dialogueSpeakerText = "我们相处得很好。",
        dialogueSpeakerPinyin = "Wǒmen xiāngchǔ de hěn hǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有趣。:yǒuqù.", "互动:hùdòng", "很:hěn", "课堂:Kètáng"),
        correctAnswer = "课堂,互动,很,有趣。",
        audioToSpeak = "课堂互动很有趣。"
    ),
    Exercise(
        id = "u183_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们相处得很好。",
        targetPinyin = "Wǒmen xiāngchǔ de hěn hǎo.",
        targetTranslation = "Kami bergaul dengan sangat baik.",
        sentenceWithBlank = "____ 相处 得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "好。:hǎo.", "很:hěn", "相处:xiāngchǔ"),
        correctAnswer = "我们,好。",
        audioToSpeak = "我们相处得很好。"
    ),
    Exercise(
        id = "u183_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "课堂互动很有趣。",
        targetPinyin = "Kètáng hùdòng hěn yǒuqù.",
        targetTranslation = "Interaksi di kelas sangat menarik.",
        sentenceWithBlank = "____ 互动 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("课堂:Kètáng", "有趣。:yǒuqù.", "互动:hùdòng", "很:hěn"),
        correctAnswer = "课堂,有趣。",
        audioToSpeak = "课堂互动很有趣。"
    ),
    Exercise(
        id = "u183_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相处",
        targetPinyin = "xiāngchǔ",
        targetTranslation = "bergaul, hidup bersama",
        correctAnswer = "bergaul, hidup bersama",
        audioToSpeak = "相处",
        pictureOptions = listOf(
            PictureOption("u183_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s6_p1_opt1_1", "bergaul, hidup bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u183_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u183_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互动",
        targetPinyin = "hùdòng",
        targetTranslation = "berinteraksi, interaksi",
        correctAnswer = "berinteraksi, interaksi",
        audioToSpeak = "互动",
        pictureOptions = listOf(
            PictureOption("u183_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u183_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s6_p1_opt2_1", "berinteraksi, interaksi", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u183_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对待",
        targetPinyin = "duìdài",
        targetTranslation = "memperlakukan, menyikapi",
        correctAnswer = "memperlakukan, menyikapi",
        audioToSpeak = "对待",
        pictureOptions = listOf(
            PictureOption("u183_s6_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u183_s6_p1_q3_pc1_opt2", "memperlakukan, menyikapi", "", R.drawable.art_tour_hotel, true),
            PictureOption("u183_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u183_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s6_p1_m3_1", "相处", "xiāngchǔ", "bergaul, hidup bersama"),
            MatchPairItem("u183_s6_p1_m3_2", "互动", "hùdòng", "berinteraksi, interaksi"),
            MatchPairItem("u183_s6_p1_m3_3", "对待", "duìdài", "memperlakukan, menyikapi")
        )
    ),

    Exercise(
        id = "u183_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bergaul, hidup bersama",
        sentenceWithBlank = "相处 (________)",
        targetHanzi = "相处",
        targetPinyin = "xiāngchǔ",
        correctAnswer = "xiangchu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "h", "u", "e", "o", "s", "t"),
        audioToSpeak = "相处"
    ),

    Exercise(
        id = "u183_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berinteraksi, interaksi",
        sentenceWithBlank = "互动 (________)",
        targetHanzi = "互动",
        targetPinyin = "hùdòng",
        correctAnswer = "hudong",
        keyboardKeys = listOf("h", "u", "d", "o", "n", "g", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "互动"
    ),

    Exercise(
        id = "u183_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 相处 得 很 好。",
        targetPinyin = "Wǒmen xiāngchǔ de hěn hǎo.",
        targetTranslation = "Kami bergaul dengan sangat baik.",
        correctAnswer = "Kami bergaul dengan sangat baik.",
        audioToSpeak = "我们相处得很好。",
        options = listOf(
            "Kami bergaul dengan sangat baik.",
            "Rencana sedang berjalan maju dengan lancar.",
            "Semua orang bersama-sama mendorong proyek ini.",
            "Kita harus membagi waktu belajar secara wajar."
        )
    ),

    Exercise(
        id = "u183_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "课堂 互动 很 有趣。",
        targetPinyin = "Kètáng hùdòng hěn yǒuqù.",
        targetTranslation = "Interaksi di kelas sangat menarik.",
        correctAnswer = "Interaksi di kelas sangat menarik.",
        illustrationRes = 0,
        audioToSpeak = "课堂互动很有趣。",
        options = listOf(
            "Interaksi di kelas sangat menarik.",
            "Kami bergaul dengan sangat baik.",
            "Ia memperlakukan teman dengan sangat ramah.",
            "Guru suka banyak berinteraksi dengan siswa."
        )
    ),

    Exercise(
        id = "u183_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami bergaul dengan sangat baik.",
        targetHanzi = "我们 相处 得 很 好。",
        targetPinyin = "Wǒmen xiāngchǔ de hěn hǎo.",
        wordChips = listOf("很:hěn", "相处:xiāngchǔ", "得:de", "我们:Wǒmen", "好。:hǎo."),
        correctAnswer = "我们,相处,得,很,好。",
        illustrationRes = 0,
        audioToSpeak = "我们相处得很好。"
    ),

    Exercise(
        id = "u183_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Interaksi di kelas sangat menarik.",
        targetHanzi = "课堂 互动 很 有趣。",
        targetPinyin = "Kètáng hùdòng hěn yǒuqù.",
        wordChips = listOf("有趣。:yǒuqù.", "互动:hùdòng", "很:hěn", "课堂:Kètáng"),
        correctAnswer = "课堂,互动,很,有趣。",
        audioToSpeak = "课堂互动很有趣。"
    )
)

val bab183Stage6Part2Exercises = listOf(
    Exercise(
        id = "u183_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互动",
        targetPinyin = "hùdòng",
        targetTranslation = "berinteraksi, interaksi",
        correctAnswer = "berinteraksi, interaksi",
        audioToSpeak = "互动",
        pictureOptions = listOf(
            PictureOption("u183_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s6_p2_opt1_1", "berinteraksi, interaksi", "", R.drawable.art_nature_bird, true),
            PictureOption("u183_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u183_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u183_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对待",
        targetPinyin = "duìdài",
        targetTranslation = "memperlakukan, menyikapi",
        correctAnswer = "memperlakukan, menyikapi",
        audioToSpeak = "对待",
        pictureOptions = listOf(
            PictureOption("u183_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s6_p2_opt2_1", "memperlakukan, menyikapi", "", R.drawable.art_tour_hotel, true),
            PictureOption("u183_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u183_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相处",
        targetPinyin = "xiāngchǔ",
        targetTranslation = "bergaul, hidup bersama",
        correctAnswer = "bergaul, hidup bersama",
        audioToSpeak = "相处",
        pictureOptions = listOf(
            PictureOption("u183_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u183_s6_p2_q3_pc1_opt2", "bergaul, hidup bersama", "", R.drawable.art_two_friends, true),
            PictureOption("u183_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u183_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s6_p2_m3_1", "相处", "xiāngchǔ", "bergaul, hidup bersama"),
            MatchPairItem("u183_s6_p2_m3_2", "互动", "hùdòng", "berinteraksi, interaksi"),
            MatchPairItem("u183_s6_p2_m3_3", "对待", "duìdài", "memperlakukan, menyikapi")
        )
    ),

    Exercise(
        id = "u183_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berinteraksi, interaksi",
        sentenceWithBlank = "互动 (________)",
        targetHanzi = "互动",
        targetPinyin = "hùdòng",
        correctAnswer = "hudong",
        keyboardKeys = listOf("h", "u", "d", "o", "n", "g", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "互动"
    ),

    Exercise(
        id = "u183_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperlakukan, menyikapi",
        sentenceWithBlank = "对待 (________)",
        targetHanzi = "对待",
        targetPinyin = "duìdài",
        correctAnswer = "duidai",
        keyboardKeys = listOf("d", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "对待"
    ),

    Exercise(
        id = "u183_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对待 朋友 非常 热情。",
        targetPinyin = "Tā duìdài péngyou fēicháng rèqíng.",
        targetTranslation = "Ia memperlakukan teman dengan sangat ramah.",
        correctAnswer = "Ia memperlakukan teman dengan sangat ramah.",
        audioToSpeak = "他对待朋友非常热情。",
        options = listOf(
            "Ia memperlakukan teman dengan sangat ramah.",
            "Semua orang bersama-sama mendorong proyek ini.",
            "Kita harus membagi waktu belajar secara wajar.",
            "Silakan pasang sabuk pengaman dengan baik."
        )
    ),

    Exercise(
        id = "u183_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 喜欢 和 学生 多 互动。",
        targetPinyin = "Lǎoshī xǐhuan hé xuésheng duō hùdòng.",
        targetTranslation = "Guru suka banyak berinteraksi dengan siswa.",
        correctAnswer = "Guru suka banyak berinteraksi dengan siswa.",
        illustrationRes = 0,
        audioToSpeak = "老师喜欢和学生多互动。",
        options = listOf(
            "Guru suka banyak berinteraksi dengan siswa.",
            "Interaksi di kelas sangat menarik.",
            "Ia memperlakukan teman dengan sangat ramah.",
            "Cerita ini sangat lengkap."
        )
    ),

    Exercise(
        id = "u183_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia memperlakukan teman dengan sangat ramah.",
        targetHanzi = "他 对待 朋友 非常 热情。",
        targetPinyin = "Tā duìdài péngyou fēicháng rèqíng.",
        wordChips = listOf("对待:duìdài", "他:Tā", "热情。:rèqíng.", "朋友:péngyou", "非常:fēicháng"),
        correctAnswer = "他,对待,朋友,非常,热情。",
        illustrationRes = 0,
        audioToSpeak = "他对待朋友非常热情。"
    ),

    Exercise(
        id = "u183_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru suka banyak berinteraksi dengan siswa.",
        targetHanzi = "老师 喜欢 和 学生 多 互动。",
        targetPinyin = "Lǎoshī xǐhuan hé xuésheng duō hùdòng.",
        wordChips = listOf("多:duō", "学生:xuésheng", "互动。:hùdòng.", "老师:Lǎoshī", "和:hé", "喜欢:xǐhuan"),
        correctAnswer = "老师,喜欢,和,学生,多,互动。",
        audioToSpeak = "老师喜欢和学生多互动。"
    )
)
