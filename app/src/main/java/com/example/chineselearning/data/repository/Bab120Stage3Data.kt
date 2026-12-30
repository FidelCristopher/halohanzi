package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage3Part1Exercises = listOf(
    Exercise(
        id = "u120_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别打断别人说话。",
        targetPinyin = "Bié dǎduàn biérén shuōhuà.",
        targetTranslation = "Jangan menyela pembicaraan orang lain.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:Bié", "打断:dǎduàn", "别人:biérén", "说话。:shuōhuà."),
        correctAnswer = "别,打断,别人,说话。",
        audioToSpeak = "别打断别人说话。"
    ),
    Exercise(
        id = "u120_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟打破了杯子。",
        targetPinyin = "Dìdi dǎpò le bēizi.",
        targetTranslation = "Adik laki-laki memecahkan gelas.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打破:dǎpò", "弟弟:Dìdi", "杯子。:bēizi.", "了:le"),
        correctAnswer = "弟弟,打破,了,杯子。",
        audioToSpeak = "弟弟打破了杯子。"
    ),
    Exercise(
        id = "u120_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别打断别人说话。",
        targetPinyin = "Bié dǎduàn biérén shuōhuà.",
        targetTranslation = "Jangan menyela pembicaraan orang lain.",
        sentenceWithBlank = "____ 打断 别人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "说话。:shuōhuà.", "打断:dǎduàn", "别人:biérén"),
        correctAnswer = "别,说话。",
        audioToSpeak = "别打断别人说话。"
    ),
    Exercise(
        id = "u120_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟打破了杯子。",
        targetPinyin = "Dìdi dǎpò le bēizi.",
        targetTranslation = "Adik laki-laki memecahkan gelas.",
        sentenceWithBlank = "____ 打破 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "杯子。:bēizi.", "打破:dǎpò", "了:le"),
        correctAnswer = "弟弟,杯子。",
        audioToSpeak = "弟弟打破了杯子。"
    ),
    Exercise(
        id = "u120_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打断",
        targetPinyin = "dǎduàn",
        targetTranslation = "Menyela / memutus",
        correctAnswer = "Menyela / memutus",
        audioToSpeak = "打断",
        pictureOptions = listOf(
            PictureOption("u120_s3_p1_opt1_1", "Menyela / memutus", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u120_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u120_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u120_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u120_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打破",
        targetPinyin = "dǎpò",
        targetTranslation = "Memecahkan / mematahkan",
        correctAnswer = "Memecahkan / mematahkan",
        audioToSpeak = "打破",
        pictureOptions = listOf(
            PictureOption("u120_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u120_s3_p1_opt2_1", "Memecahkan / mematahkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u120_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u120_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s3_p1_m3_1", "打断", "dǎduàn", "Menyela / memutus"),
            MatchPairItem("u120_s3_p1_m3_2", "打破", "dǎpò", "Memecahkan / mematahkan")
        )
    ),

    Exercise(
        id = "u120_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyela / memutus",
        sentenceWithBlank = "打断 (________)",
        targetHanzi = "打断",
        targetPinyin = "dǎduàn",
        correctAnswer = "daduan",
        keyboardKeys = listOf("d", "a", "u", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "打断"
    ),

    Exercise(
        id = "u120_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memecahkan / mematahkan",
        sentenceWithBlank = "打破 (________)",
        targetHanzi = "打破",
        targetPinyin = "dǎpò",
        correctAnswer = "dapo",
        keyboardKeys = listOf("d", "a", "p", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打破"
    ),

    Exercise(
        id = "u120_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 打断 别人 说话。",
        targetPinyin = "Bié dǎduàn biérén shuōhuà.",
        targetTranslation = "Jangan menyela pembicaraan orang lain.",
        correctAnswer = "Jangan menyela pembicaraan orang lain.",
        audioToSpeak = "别打断别人说话。",
        options = listOf(
            "Jangan menyela pembicaraan orang lain.",
            "Jika ada masalah bisa menelepon kapan saja.",
            "Adik laki-laki memecahkan gelas.",
            "Dia memecahkan rekor lari sekolah."
        )
    ),

    Exercise(
        id = "u120_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 打破 了 杯子。",
        targetPinyin = "Dìdi dǎpò le bēizi.",
        targetTranslation = "Adik laki-laki memecahkan gelas.",
        correctAnswer = "Adik laki-laki memecahkan gelas.",
        illustrationRes = 0,
        audioToSpeak = "弟弟打破了杯子。",
        options = listOf(
            "Adik laki-laki memecahkan gelas.",
            "Gambar filmnya sangat indah.",
            "Luas kamar ini sangat besar.",
            "Layar ponsel menampilkan bahwa hari ini akan hujan."
        )
    ),

    Exercise(
        id = "u120_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan menyela pembicaraan orang lain.",
        targetHanzi = "别 打断 别人 说话。",
        targetPinyin = "Bié dǎduàn biérén shuōhuà.",
        wordChips = listOf("别:Bié", "打断:dǎduàn", "别人:biérén", "说话。:shuōhuà."),
        correctAnswer = "别,打断,别人,说话。",
        illustrationRes = 0,
        audioToSpeak = "别打断别人说话。"
    ),

    Exercise(
        id = "u120_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki memecahkan gelas.",
        targetHanzi = "弟弟 打破 了 杯子。",
        targetPinyin = "Dìdi dǎpò le bēizi.",
        wordChips = listOf("打破:dǎpò", "弟弟:Dìdi", "杯子。:bēizi.", "了:le"),
        correctAnswer = "弟弟,打破,了,杯子。",
        audioToSpeak = "弟弟打破了杯子。"
    )
)

val bab120Stage3Part2Exercises = listOf(
    Exercise(
        id = "u120_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打破",
        targetPinyin = "dǎpò",
        targetTranslation = "Memecahkan / mematahkan",
        correctAnswer = "Memecahkan / mematahkan",
        audioToSpeak = "打破",
        pictureOptions = listOf(
            PictureOption("u120_s3_p2_opt1_1", "Memecahkan / mematahkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u120_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u120_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u120_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u120_s3_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打断",
        targetPinyin = "dǎduàn",
        targetTranslation = "Menyela / memutus",
        correctAnswer = "Menyela / memutus",
        audioToSpeak = "打断",
        pictureOptions = listOf(
            PictureOption("u120_s3_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u120_s3_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u120_s3_p2_q2_pc1_opt2", "Menyela / memutus", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u120_s3_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u120_s3_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s3_p2_m2_1", "打断", "dǎduàn", "Menyela / memutus"),
            MatchPairItem("u120_s3_p2_m2_2", "打破", "dǎpò", "Memecahkan / mematahkan")
        )
    ),

    Exercise(
        id = "u120_s3_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memecahkan / mematahkan",
        sentenceWithBlank = "打破 (________)",
        targetHanzi = "打破",
        targetPinyin = "dǎpò",
        correctAnswer = "dapo",
        keyboardKeys = listOf("d", "a", "p", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打破"
    ),

    Exercise(
        id = "u120_s3_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 打破 了 学校的 跑步 记录。",
        targetPinyin = "Tā dǎpò le xuéxiàode pǎobù jìlù.",
        targetTranslation = "Dia memecahkan rekor lari sekolah.",
        correctAnswer = "Dia memecahkan rekor lari sekolah.",
        audioToSpeak = "他打破了学校的跑步记录。",
        options = listOf(
            "Dia memecahkan rekor lari sekolah.",
            "Jangan menyela pembicaraan orang lain.",
            "Adik laki-laki memecahkan gelas.",
            "Suara dering telepon tiba-tiba menyela obrolan kami."
        )
    ),

    Exercise(
        id = "u120_s3_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "电话 铃声 突然 打断了 我们的 谈话。",
        targetPinyin = "Diànhuà língshēng tūrán dǎduànle wǒmende tánhuà.",
        targetTranslation = "Suara dering telepon tiba-tiba menyela obrolan kami.",
        correctAnswer = "Suara dering telepon tiba-tiba menyela obrolan kami.",
        illustrationRes = 0,
        audioToSpeak = "电话铃声突然打断了我们的谈话。",
        options = listOf(
            "Suara dering telepon tiba-tiba menyela obrolan kami.",
            "Luas kamar ini sangat besar.",
            "Layar ponsel menampilkan bahwa hari ini akan hujan.",
            "Seberapa besar luas taman ini?"
        )
    ),

    Exercise(
        id = "u120_s3_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memecahkan rekor lari sekolah.",
        targetHanzi = "他 打破 了 学校的 跑步 记录。",
        targetPinyin = "Tā dǎpò le xuéxiàode pǎobù jìlù.",
        wordChips = listOf("学校的:xuéxiàode", "记录。:jìlù.", "了:le", "他:Tā", "打破:dǎpò", "跑步:pǎobù"),
        correctAnswer = "他,打破,了,学校的,跑步,记录。",
        illustrationRes = 0,
        audioToSpeak = "他打破了学校的跑步记录。"
    ),

    Exercise(
        id = "u120_s3_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara dering telepon tiba-tiba menyela obrolan kami.",
        targetHanzi = "电话 铃声 突然 打断了 我们的 谈话。",
        targetPinyin = "Diànhuà língshēng tūrán dǎduànle wǒmende tánhuà.",
        wordChips = listOf("我们的:wǒmende", "电话:Diànhuà", "突然:tūrán", "打断了:dǎduànle", "谈话。:tánhuà.", "铃声:língshēng"),
        correctAnswer = "电话,铃声,突然,打断了,我们的,谈话。",
        audioToSpeak = "电话铃声突然打断了我们的谈话。"
    )
)
