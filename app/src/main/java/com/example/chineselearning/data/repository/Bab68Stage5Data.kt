package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage5Part1Exercises = listOf(
    Exercise(
        id = "u68_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "书分为三部分。",
        targetPinyin = "Shū fēnwéi sān bùfen.",
        targetTranslation = "Buku ini dibagi menjadi tiga bagian.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("部分。:bùfen.", "书:Shū", "分为:fēnwéi", "三:sān"),
        correctAnswer = "书,分为,三,部分。",
        audioToSpeak = "书分为三部分。"
    ),
    Exercise(
        id = "u68_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间定好了。",
        targetPinyin = "Shíjiān dìng hǎo le.",
        targetTranslation = "Waktunya sudah ditetapkan.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好:hǎo", "了。:le.", "定:dìng", "时间:Shíjiān"),
        correctAnswer = "时间,定,好,了。",
        audioToSpeak = "时间定好了。"
    ),
    Exercise(
        id = "u68_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "书分为三部分。",
        targetPinyin = "Shū fēnwéi sān bùfen.",
        targetTranslation = "Buku ini dibagi menjadi tiga bagian.",
        sentenceWithBlank = "____ 分为 三 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("书:Shū", "部分。:bùfen.", "分为:fēnwéi", "三:sān"),
        correctAnswer = "书,部分。",
        audioToSpeak = "书分为三部分。"
    ),
    Exercise(
        id = "u68_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间定好了。",
        targetPinyin = "Shíjiān dìng hǎo le.",
        targetTranslation = "Waktunya sudah ditetapkan.",
        sentenceWithBlank = "____ 定 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了。:le.", "好:hǎo", "定:dìng"),
        correctAnswer = "时间,了。",
        audioToSpeak = "时间定好了。"
    ),
    Exercise(
        id = "u68_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部分",
        targetPinyin = "bùfen",
        targetTranslation = "Bagian / porsi",
        correctAnswer = "Bagian / porsi",
        audioToSpeak = "部分",
        pictureOptions = listOf(
            PictureOption("u68_s5_p1_opt1_1", "Bagian / porsi", "", R.drawable.art_time_clock, true),
            PictureOption("u68_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u68_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u68_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分为",
        targetPinyin = "fēnwéi",
        targetTranslation = "Dibagi menjadi",
        correctAnswer = "Dibagi menjadi",
        audioToSpeak = "分为",
        pictureOptions = listOf(
            PictureOption("u68_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u68_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u68_s5_p1_opt2_1", "Dibagi menjadi", "", R.drawable.art_time_clock, true),
            PictureOption("u68_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u68_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定",
        targetPinyin = "dìng",
        targetTranslation = "Menetapkan / memesan",
        correctAnswer = "Menetapkan / memesan",
        audioToSpeak = "定",
        pictureOptions = listOf(
            PictureOption("u68_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u68_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u68_s5_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u68_s5_p1_q3_pc1_opt4", "Menetapkan / memesan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u68_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s5_p1_m3_1", "部分", "bùfen", "Bagian / porsi"),
            MatchPairItem("u68_s5_p1_m3_2", "分为", "fēnwéi", "Dibagi menjadi"),
            MatchPairItem("u68_s5_p1_m3_3", "定", "dìng", "Menetapkan / memesan")
        )
    ),

    Exercise(
        id = "u68_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian / porsi",
        sentenceWithBlank = "部分 (________)",
        targetHanzi = "部分",
        targetPinyin = "bùfen",
        correctAnswer = "bufen",
        keyboardKeys = listOf("b", "u", "f", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "部分"
    ),

    Exercise(
        id = "u68_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dibagi menjadi",
        sentenceWithBlank = "分为 (________)",
        targetHanzi = "分为",
        targetPinyin = "fēnwéi",
        correctAnswer = "fenwei",
        keyboardKeys = listOf("f", "e", "n", "w", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分为"
    ),

    Exercise(
        id = "u68_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书 分为 三 部分。",
        targetPinyin = "Shū fēnwéi sān bùfen.",
        targetTranslation = "Buku ini dibagi menjadi tiga bagian.",
        correctAnswer = "Buku ini dibagi menjadi tiga bagian.",
        audioToSpeak = "书分为三部分。",
        options = listOf(
            "Buku ini dibagi menjadi tiga bagian.",
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
            "Silakan periksa email.",
            "Baca buku petunjuknya dulu ya."
        )
    ),

    Exercise(
        id = "u68_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 定 好 了。",
        targetPinyin = "Shíjiān dìng hǎo le.",
        targetTranslation = "Waktunya sudah ditetapkan.",
        correctAnswer = "Waktunya sudah ditetapkan.",
        illustrationRes = 0,
        audioToSpeak = "时间定好了。",
        options = listOf(
            "Waktunya sudah ditetapkan.",
            "Kami sudah memesan tiket pesawat untuk besok.",
            "Sebagian besar karyawan setuju dengan rencana ini.",
            "Katakan saja langsung."
        )
    ),

    Exercise(
        id = "u68_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku ini dibagi menjadi tiga bagian.",
        targetHanzi = "书 分为 三 部分。",
        targetPinyin = "Shū fēnwéi sān bùfen.",
        wordChips = listOf("部分。:bùfen.", "书:Shū", "分为:fēnwéi", "三:sān"),
        correctAnswer = "书,分为,三,部分。",
        illustrationRes = 0,
        audioToSpeak = "书分为三部分。"
    ),

    Exercise(
        id = "u68_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya sudah ditetapkan.",
        targetHanzi = "时间 定 好 了。",
        targetPinyin = "Shíjiān dìng hǎo le.",
        wordChips = listOf("好:hǎo", "了。:le.", "定:dìng", "时间:Shíjiān"),
        correctAnswer = "时间,定,好,了。",
        audioToSpeak = "时间定好了。"
    )
)

val bab68Stage5Part2Exercises = listOf(
    Exercise(
        id = "u68_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分为",
        targetPinyin = "fēnwéi",
        targetTranslation = "Dibagi menjadi",
        correctAnswer = "Dibagi menjadi",
        audioToSpeak = "分为",
        pictureOptions = listOf(
            PictureOption("u68_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u68_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u68_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u68_s5_p2_opt1_1", "Dibagi menjadi", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u68_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定",
        targetPinyin = "dìng",
        targetTranslation = "Menetapkan / memesan",
        correctAnswer = "Menetapkan / memesan",
        audioToSpeak = "定",
        pictureOptions = listOf(
            PictureOption("u68_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u68_s5_p2_opt2_1", "Menetapkan / memesan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u68_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u68_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u68_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部分",
        targetPinyin = "bùfen",
        targetTranslation = "Bagian / porsi",
        correctAnswer = "Bagian / porsi",
        audioToSpeak = "部分",
        pictureOptions = listOf(
            PictureOption("u68_s5_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u68_s5_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s5_p2_q3_pc1_opt2", "Bagian / porsi", "", R.drawable.art_time_clock, true),
            PictureOption("u68_s5_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u68_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s5_p2_m3_1", "部分", "bùfen", "Bagian / porsi"),
            MatchPairItem("u68_s5_p2_m3_2", "分为", "fēnwéi", "Dibagi menjadi"),
            MatchPairItem("u68_s5_p2_m3_3", "定", "dìng", "Menetapkan / memesan")
        )
    ),

    Exercise(
        id = "u68_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dibagi menjadi",
        sentenceWithBlank = "分为 (________)",
        targetHanzi = "分为",
        targetPinyin = "fēnwéi",
        correctAnswer = "fenwei",
        keyboardKeys = listOf("f", "e", "n", "w", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分为"
    ),

    Exercise(
        id = "u68_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menetapkan / memesan",
        sentenceWithBlank = "定 (________)",
        targetHanzi = "定",
        targetPinyin = "dìng",
        correctAnswer = "ding",
        keyboardKeys = listOf("d", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "定"
    ),

    Exercise(
        id = "u68_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 已经 定 了 明天 机票。",
        targetPinyin = "Wǒmen yǐjīng dìng le míngtiān jīpiào.",
        targetTranslation = "Kami sudah memesan tiket pesawat untuk besok.",
        correctAnswer = "Kami sudah memesan tiket pesawat untuk besok.",
        audioToSpeak = "我们已经定了明天机票。",
        options = listOf(
            "Kami sudah memesan tiket pesawat untuk besok.",
            "Silakan periksa email.",
            "Baca buku petunjuknya dulu ya.",
            "Saya sedang mencari data di komputer."
        )
    ),

    Exercise(
        id = "u68_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大部分 员工 都 同意 这个 方案。",
        targetPinyin = "Dàbùfen yuángōng dōu tóngyì zhège fāng'àn.",
        targetTranslation = "Sebagian besar karyawan setuju dengan rencana ini.",
        correctAnswer = "Sebagian besar karyawan setuju dengan rencana ini.",
        illustrationRes = 0,
        audioToSpeak = "大部分员工都同意这个方案。",
        options = listOf(
            "Sebagian besar karyawan setuju dengan rencana ini.",
            "Kami sudah memesan tiket pesawat untuk besok.",
            "Katakan saja langsung.",
            "Saya tidak punya masalah apapun."
        )
    ),

    Exercise(
        id = "u68_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sudah memesan tiket pesawat untuk besok.",
        targetHanzi = "我们 已经 定 了 明天 机票。",
        targetPinyin = "Wǒmen yǐjīng dìng le míngtiān jīpiào.",
        wordChips = listOf("机票。:jīpiào.", "我们:Wǒmen", "已经:yǐjīng", "定:dìng", "了:le", "明天:míngtiān"),
        correctAnswer = "我们,已经,定,了,明天,机票。",
        illustrationRes = 0,
        audioToSpeak = "我们已经定了明天机票。"
    ),

    Exercise(
        id = "u68_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebagian besar karyawan setuju dengan rencana ini.",
        targetHanzi = "大部分 员工 都 同意 这个 方案。",
        targetPinyin = "Dàbùfen yuángōng dōu tóngyì zhège fāng'àn.",
        wordChips = listOf("方案。:fāng'àn.", "大部分:Dàbùfen", "都:dōu", "员工:yuángōng", "这个:zhège", "同意:tóngyì"),
        correctAnswer = "大部分,员工,都,同意,这个,方案。",
        audioToSpeak = "大部分员工都同意这个方案。"
    )
)
