package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab109Stage3Part1Exercises = listOf(
    Exercise(
        id = "u109_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很虚心学习。",
        targetPinyin = "Tā hěn xūxīn xuéxí.",
        targetTranslation = "Dia belajar dengan sangat rendah hati.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "学习。:xuéxí.", "他:Tā", "虚心:xūxīn"),
        correctAnswer = "他,很,虚心,学习。",
        audioToSpeak = "他很虚心学习。"
    ),
    Exercise(
        id = "u109_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸做事很谨慎。",
        targetPinyin = "Bàba zuòshì hěn jǐnshèn.",
        targetTranslation = "Ayah sangat berhati-hati dalam bekerja.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "谨慎。:jǐnshèn.", "做事:zuòshì", "爸爸:Bàba"),
        correctAnswer = "爸爸,做事,很,谨慎。",
        audioToSpeak = "爸爸做事很谨慎。"
    ),
    Exercise(
        id = "u109_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很虚心学习。",
        targetPinyin = "Tā hěn xūxīn xuéxí.",
        targetTranslation = "Dia belajar dengan sangat rendah hati.",
        sentenceWithBlank = "____ 很 虚心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "学习。:xuéxí.", "很:hěn", "虚心:xūxīn"),
        correctAnswer = "他,学习。",
        audioToSpeak = "他很虚心学习。"
    ),
    Exercise(
        id = "u109_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸做事很谨慎。",
        targetPinyin = "Bàba zuòshì hěn jǐnshèn.",
        targetTranslation = "Ayah sangat berhati-hati dalam bekerja.",
        sentenceWithBlank = "____ 做事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "谨慎。:jǐnshèn.", "很:hěn", "做事:zuòshì"),
        correctAnswer = "爸爸,谨慎。",
        audioToSpeak = "爸爸做事很谨慎。"
    ),
    Exercise(
        id = "u109_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虚心",
        targetPinyin = "xūxīn",
        targetTranslation = "Rendah hati",
        correctAnswer = "Rendah hati",
        audioToSpeak = "虚心",
        pictureOptions = listOf(
            PictureOption("u109_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s3_p1_opt1_1", "Rendah hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u109_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u109_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u109_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谨慎",
        targetPinyin = "jǐnshèn",
        targetTranslation = "Hati-hati / bijaksana",
        correctAnswer = "Hati-hati / bijaksana",
        audioToSpeak = "谨慎",
        pictureOptions = listOf(
            PictureOption("u109_s3_p1_opt2_1", "Hati-hati / bijaksana", "", R.drawable.art_med_healthy, true),
            PictureOption("u109_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u109_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u109_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u109_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s3_p1_m3_1", "虚心", "xūxīn", "Rendah hati"),
            MatchPairItem("u109_s3_p1_m3_2", "谨慎", "jǐnshèn", "Hati-hati / bijaksana")
        )
    ),

    Exercise(
        id = "u109_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rendah hati",
        sentenceWithBlank = "虚心 (________)",
        targetHanzi = "虚心",
        targetPinyin = "xūxīn",
        correctAnswer = "xuxin",
        keyboardKeys = listOf("x", "u", "i", "n", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "虚心"
    ),

    Exercise(
        id = "u109_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hati-hati / bijaksana",
        sentenceWithBlank = "谨慎 (________)",
        targetHanzi = "谨慎",
        targetPinyin = "jǐnshèn",
        correctAnswer = "jinshen",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "e", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "谨慎"
    ),

    Exercise(
        id = "u109_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 虚心 学习。",
        targetPinyin = "Tā hěn xūxīn xuéxí.",
        targetTranslation = "Dia belajar dengan sangat rendah hati.",
        correctAnswer = "Dia belajar dengan sangat rendah hati.",
        audioToSpeak = "他很虚心学习。",
        options = listOf(
            "Dia belajar dengan sangat rendah hati.",
            "Senyuman bibi membuat orang merasa hangat.",
            "Ayah sangat berhati-hati dalam bekerja.",
            "Kita harus mendengarkan pendapat orang lain dengan rendah hati."
        )
    ),

    Exercise(
        id = "u109_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 做事 很 谨慎。",
        targetPinyin = "Bàba zuòshì hěn jǐnshèn.",
        targetTranslation = "Ayah sangat berhati-hati dalam bekerja.",
        correctAnswer = "Ayah sangat berhati-hati dalam bekerja.",
        illustrationRes = 0,
        audioToSpeak = "爸爸做事很谨慎。",
        options = listOf(
            "Ayah sangat berhati-hati dalam bekerja.",
            "Dia sangat berkepribadian.",
            "Dia adalah tokoh sejarah.",
            "Setiap orang memiliki kepribadiannya masing-masing."
        )
    ),

    Exercise(
        id = "u109_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia belajar dengan sangat rendah hati.",
        targetHanzi = "他 很 虚心 学习。",
        targetPinyin = "Tā hěn xūxīn xuéxí.",
        wordChips = listOf("很:hěn", "学习。:xuéxí.", "他:Tā", "虚心:xūxīn"),
        correctAnswer = "他,很,虚心,学习。",
        illustrationRes = 0,
        audioToSpeak = "他很虚心学习。"
    ),

    Exercise(
        id = "u109_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah sangat berhati-hati dalam bekerja.",
        targetHanzi = "爸爸 做事 很 谨慎。",
        targetPinyin = "Bàba zuòshì hěn jǐnshèn.",
        wordChips = listOf("很:hěn", "谨慎。:jǐnshèn.", "做事:zuòshì", "爸爸:Bàba"),
        correctAnswer = "爸爸,做事,很,谨慎。",
        audioToSpeak = "爸爸做事很谨慎。"
    )
)

val bab109Stage3Part2Exercises = listOf(
    Exercise(
        id = "u109_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谨慎",
        targetPinyin = "jǐnshèn",
        targetTranslation = "Hati-hati / bijaksana",
        correctAnswer = "Hati-hati / bijaksana",
        audioToSpeak = "谨慎",
        pictureOptions = listOf(
            PictureOption("u109_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u109_s3_p2_opt1_1", "Hati-hati / bijaksana", "", R.drawable.art_med_healthy, true),
            PictureOption("u109_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u109_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u109_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虚心",
        targetPinyin = "xūxīn",
        targetTranslation = "Rendah hati",
        correctAnswer = "Rendah hati",
        audioToSpeak = "虚心",
        pictureOptions = listOf(
            PictureOption("u109_s3_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u109_s3_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s3_p2_q2_pc1_opt2", "Rendah hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u109_s3_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u109_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s3_p2_m2_1", "虚心", "xūxīn", "Rendah hati"),
            MatchPairItem("u109_s3_p2_m2_2", "谨慎", "jǐnshèn", "Hati-hati / bijaksana")
        )
    ),

    Exercise(
        id = "u109_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hati-hati / bijaksana",
        sentenceWithBlank = "谨慎 (________)",
        targetHanzi = "谨慎",
        targetPinyin = "jǐnshèn",
        correctAnswer = "jinshen",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "e", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "谨慎"
    ),

    Exercise(
        id = "u109_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 应该 虚心 听 别人 意见。",
        targetPinyin = "Wǒmen yīnggāi xūxīn tīng biérén yìjiàn.",
        targetTranslation = "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
        correctAnswer = "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
        audioToSpeak = "我们应该虚心听别人意见。",
        options = listOf(
            "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
            "Dia belajar dengan sangat rendah hati.",
            "Ayah sangat berhati-hati dalam bekerja.",
            "Saat membuat keputusan penting harus berhati-hati."
        )
    ),

    Exercise(
        id = "u109_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做 重要 决定 时 要 谨慎。",
        targetPinyin = "Zuò zhòngyào juédìng shí yào jǐnshèn.",
        targetTranslation = "Saat membuat keputusan penting harus berhati-hati.",
        correctAnswer = "Saat membuat keputusan penting harus berhati-hati.",
        illustrationRes = 0,
        audioToSpeak = "做重要决定时要谨慎。",
        options = listOf(
            "Saat membuat keputusan penting harus berhati-hati.",
            "Dia adalah tokoh sejarah.",
            "Setiap orang memiliki kepribadiannya masing-masing.",
            "Tokoh-tokoh dalam buku ini sangat menarik."
        )
    ),

    Exercise(
        id = "u109_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus mendengarkan pendapat orang lain dengan rendah hati.",
        targetHanzi = "我们 应该 虚心 听 别人 意见。",
        targetPinyin = "Wǒmen yīnggāi xūxīn tīng biérén yìjiàn.",
        wordChips = listOf("我们:Wǒmen", "虚心:xūxīn", "应该:yīnggāi", "意见。:yìjiàn.", "别人:biérén", "听:tīng"),
        correctAnswer = "我们,应该,虚心,听,别人,意见。",
        illustrationRes = 0,
        audioToSpeak = "我们应该虚心听别人意见。"
    ),

    Exercise(
        id = "u109_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat membuat keputusan penting harus berhati-hati.",
        targetHanzi = "做 重要 决定 时 要 谨慎。",
        targetPinyin = "Zuò zhòngyào juédìng shí yào jǐnshèn.",
        wordChips = listOf("做:Zuò", "时:shí", "谨慎。:jǐnshèn.", "要:yào", "重要:zhòngyào", "决定:juédìng"),
        correctAnswer = "做,重要,决定,时,要,谨慎。",
        audioToSpeak = "做重要决定时要谨慎。"
    )
)
