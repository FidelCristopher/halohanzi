package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage1Part1Exercises = listOf(
    Exercise(
        id = "u180_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "全体同学都来了。",
        targetPinyin = "Quántǐ tóngxué dōu lái le.",
        targetTranslation = "Seluruh teman sekelas sudah datang.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("来:lái", "同学:tóngxué", "都:dōu", "全体:Quántǐ", "了。:le."),
        correctAnswer = "全体,同学,都,来,了。",
        audioToSpeak = "全体同学都来了。"
    ),
    Exercise(
        id = "u180_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "整体效果很好。",
        targetPinyin = "Zhěngtǐ xiàoguǒ hěn hǎo.",
        targetTranslation = "Hasil keseluruhannya sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("效果:xiàoguǒ", "整体:Zhěngtǐ", "很:hěn", "好。:hǎo."),
        correctAnswer = "整体,效果,很,好。",
        audioToSpeak = "整体效果很好。"
    ),
    Exercise(
        id = "u180_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "全体同学都来了。",
        targetPinyin = "Quántǐ tóngxué dōu lái le.",
        targetTranslation = "Seluruh teman sekelas sudah datang.",
        sentenceWithBlank = "____ 同学 都 来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("全体:Quántǐ", "了。:le.", "来:lái", "同学:tóngxué"),
        correctAnswer = "全体,了。",
        audioToSpeak = "全体同学都来了。"
    ),
    Exercise(
        id = "u180_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "整体效果很好。",
        targetPinyin = "Zhěngtǐ xiàoguǒ hěn hǎo.",
        targetTranslation = "Hasil keseluruhannya sangat bagus.",
        sentenceWithBlank = "____ 效果 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("整体:Zhěngtǐ", "好。:hǎo.", "效果:xiàoguǒ", "很:hěn"),
        correctAnswer = "整体,好。",
        audioToSpeak = "整体效果很好。"
    ),
    Exercise(
        id = "u180_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全体",
        targetPinyin = "quántǐ",
        targetTranslation = "seluruh, segenap",
        correctAnswer = "seluruh, segenap",
        audioToSpeak = "全体",
        pictureOptions = listOf(
            PictureOption("u180_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s1_p1_opt1_1", "seluruh, segenap", "", R.drawable.art_med_healthy, true),
            PictureOption("u180_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u180_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整体",
        targetPinyin = "zhěngtǐ",
        targetTranslation = "keseluruhan, utuh",
        correctAnswer = "keseluruhan, utuh",
        audioToSpeak = "整体",
        pictureOptions = listOf(
            PictureOption("u180_s1_p1_opt2_1", "keseluruhan, utuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u180_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u180_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u180_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总体",
        targetPinyin = "zǒngtǐ",
        targetTranslation = "secara keseluruhan, umum",
        correctAnswer = "secara keseluruhan, umum",
        audioToSpeak = "总体",
        pictureOptions = listOf(
            PictureOption("u180_s1_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u180_s1_p1_q3_pc1_opt4", "secara keseluruhan, umum", "", R.drawable.art_med_healthy, true),
            PictureOption("u180_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u180_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s1_p1_m3_1", "全体", "quántǐ", "seluruh, segenap"),
            MatchPairItem("u180_s1_p1_m3_2", "整体", "zhěngtǐ", "keseluruhan, utuh"),
            MatchPairItem("u180_s1_p1_m3_3", "总体", "zǒngtǐ", "secara keseluruhan, umum")
        )
    ),

    Exercise(
        id = "u180_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seluruh, segenap",
        sentenceWithBlank = "全体 (________)",
        targetHanzi = "全体",
        targetPinyin = "quántǐ",
        correctAnswer = "quanti",
        keyboardKeys = listOf("q", "u", "a", "n", "t", "i", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "全体"
    ),

    Exercise(
        id = "u180_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keseluruhan, utuh",
        sentenceWithBlank = "整体 (________)",
        targetHanzi = "整体",
        targetPinyin = "zhěngtǐ",
        correctAnswer = "zhengti",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "t", "i", "a", "o", "u", "s", "l"),
        audioToSpeak = "整体"
    ),

    Exercise(
        id = "u180_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全体 同学 都 来 了。",
        targetPinyin = "Quántǐ tóngxué dōu lái le.",
        targetTranslation = "Seluruh teman sekelas sudah datang.",
        correctAnswer = "Seluruh teman sekelas sudah datang.",
        audioToSpeak = "全体同学都来了。",
        options = listOf(
            "Seluruh teman sekelas sudah datang.",
            "Porsi masakan ini sangat banyak.",
            "Silakan lihat daftar ini.",
            "Jumlah total siswa di kelas kami adalah tiga puluh."
        )
    ),

    Exercise(
        id = "u180_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "整体 效果 很 好。",
        targetPinyin = "Zhěngtǐ xiàoguǒ hěn hǎo.",
        targetTranslation = "Hasil keseluruhannya sangat bagus.",
        correctAnswer = "Hasil keseluruhannya sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "整体效果很好。",
        options = listOf(
            "Hasil keseluruhannya sangat bagus.",
            "Jumlah total siswa di kelas kami adalah tiga puluh.",
            "Arti kata ini sangat tunggal.",
            "Sekelompok anak sedang bermain."
        )
    ),

    Exercise(
        id = "u180_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh teman sekelas sudah datang.",
        targetHanzi = "全体 同学 都 来 了。",
        targetPinyin = "Quántǐ tóngxué dōu lái le.",
        wordChips = listOf("来:lái", "同学:tóngxué", "都:dōu", "全体:Quántǐ", "了。:le."),
        correctAnswer = "全体,同学,都,来,了。",
        illustrationRes = 0,
        audioToSpeak = "全体同学都来了。"
    ),

    Exercise(
        id = "u180_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hasil keseluruhannya sangat bagus.",
        targetHanzi = "整体 效果 很 好。",
        targetPinyin = "Zhěngtǐ xiàoguǒ hěn hǎo.",
        wordChips = listOf("效果:xiàoguǒ", "整体:Zhěngtǐ", "很:hěn", "好。:hǎo."),
        correctAnswer = "整体,效果,很,好。",
        audioToSpeak = "整体效果很好。"
    )
)

val bab180Stage1Part2Exercises = listOf(
    Exercise(
        id = "u180_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整体",
        targetPinyin = "zhěngtǐ",
        targetTranslation = "keseluruhan, utuh",
        correctAnswer = "keseluruhan, utuh",
        audioToSpeak = "整体",
        pictureOptions = listOf(
            PictureOption("u180_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u180_s1_p2_opt1_1", "keseluruhan, utuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u180_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u180_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总体",
        targetPinyin = "zǒngtǐ",
        targetTranslation = "secara keseluruhan, umum",
        correctAnswer = "secara keseluruhan, umum",
        audioToSpeak = "总体",
        pictureOptions = listOf(
            PictureOption("u180_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u180_s1_p2_opt2_1", "secara keseluruhan, umum", "", R.drawable.art_med_healthy, true),
            PictureOption("u180_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u180_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全体",
        targetPinyin = "quántǐ",
        targetTranslation = "seluruh, segenap",
        correctAnswer = "seluruh, segenap",
        audioToSpeak = "全体",
        pictureOptions = listOf(
            PictureOption("u180_s1_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s1_p2_q3_pc1_opt1", "seluruh, segenap", "", R.drawable.art_med_healthy, true),
            PictureOption("u180_s1_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u180_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s1_p2_m3_1", "全体", "quántǐ", "seluruh, segenap"),
            MatchPairItem("u180_s1_p2_m3_2", "整体", "zhěngtǐ", "keseluruhan, utuh"),
            MatchPairItem("u180_s1_p2_m3_3", "总体", "zǒngtǐ", "secara keseluruhan, umum")
        )
    ),

    Exercise(
        id = "u180_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keseluruhan, utuh",
        sentenceWithBlank = "整体 (________)",
        targetHanzi = "整体",
        targetPinyin = "zhěngtǐ",
        correctAnswer = "zhengti",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "t", "i", "a", "o", "u", "s", "l"),
        audioToSpeak = "整体"
    ),

    Exercise(
        id = "u180_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara keseluruhan, umum",
        sentenceWithBlank = "总体 (________)",
        targetHanzi = "总体",
        targetPinyin = "zǒngtǐ",
        correctAnswer = "zongti",
        keyboardKeys = listOf("z", "o", "n", "g", "t", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "总体"
    ),

    Exercise(
        id = "u180_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总体 来 说 这里 很 方便。",
        targetPinyin = "Zǒngtǐ lái shuō zhèlǐ hěn fāngbiàn.",
        targetTranslation = "Secara keseluruhan, di sini sangat praktis.",
        correctAnswer = "Secara keseluruhan, di sini sangat praktis.",
        audioToSpeak = "总体来说这里很方便。",
        options = listOf(
            "Secara keseluruhan, di sini sangat praktis.",
            "Silakan lihat daftar ini.",
            "Jumlah total siswa di kelas kami adalah tiga puluh.",
            "Arti kata ini sangat tunggal."
        )
    ),

    Exercise(
        id = "u180_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "全体 老师 一起 拍 了 照片。",
        targetPinyin = "Quántǐ lǎoshī yìqǐ pāi le zhàopiàn.",
        targetTranslation = "Seluruh guru berfoto bersama.",
        correctAnswer = "Seluruh guru berfoto bersama.",
        illustrationRes = 0,
        audioToSpeak = "全体老师一起拍了照片。",
        options = listOf(
            "Seluruh guru berfoto bersama.",
            "Arti kata ini sangat tunggal.",
            "Sekelompok anak sedang bermain.",
            "Kelompok buah ini sangat segar."
        )
    ),

    Exercise(
        id = "u180_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Secara keseluruhan, di sini sangat praktis.",
        targetHanzi = "总体 来 说 这里 很 方便。",
        targetPinyin = "Zǒngtǐ lái shuō zhèlǐ hěn fāngbiàn.",
        wordChips = listOf("方便。:fāngbiàn.", "很:hěn", "来:lái", "这里:zhèlǐ", "总体:Zǒngtǐ", "说:shuō"),
        correctAnswer = "总体,来,说,这里,很,方便。",
        illustrationRes = 0,
        audioToSpeak = "总体来说这里很方便。"
    ),

    Exercise(
        id = "u180_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh guru berfoto bersama.",
        targetHanzi = "全体 老师 一起 拍 了 照片。",
        targetPinyin = "Quántǐ lǎoshī yìqǐ pāi le zhàopiàn.",
        wordChips = listOf("一起:yìqǐ", "老师:lǎoshī", "拍:pāi", "全体:Quántǐ", "照片。:zhàopiàn.", "了:le"),
        correctAnswer = "全体,老师,一起,拍,了,照片。",
        audioToSpeak = "全体老师一起拍了照片。"
    )
)
