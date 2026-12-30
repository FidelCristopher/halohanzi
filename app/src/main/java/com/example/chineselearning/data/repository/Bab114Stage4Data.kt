package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage4Part1Exercises = listOf(
    Exercise(
        id = "u114_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请凭票入场。",
        targetPinyin = "Qǐng píng piào rùchǎng.",
        targetTranslation = "Silakan masuk dengan menunjukkan tiket.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("凭:píng", "入场。:rùchǎng.", "票:piào", "请:Qǐng"),
        correctAnswer = "请,凭,票,入场。",
        audioToSpeak = "请凭票入场。"
    ),
    Exercise(
        id = "u114_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们彼此互相依靠。",
        targetPinyin = "Wǒmen bǐcǐ hùxiāng yīkào.",
        targetTranslation = "Kami saling bergantung satu sama lain.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "依靠。:yīkào.", "彼此:bǐcǐ", "互相:hùxiāng"),
        correctAnswer = "我们,彼此,互相,依靠。",
        audioToSpeak = "我们彼此互相依靠。"
    ),
    Exercise(
        id = "u114_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请凭票入场。",
        targetPinyin = "Qǐng píng piào rùchǎng.",
        targetTranslation = "Silakan masuk dengan menunjukkan tiket.",
        sentenceWithBlank = "____ 凭 票 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "入场。:rùchǎng.", "凭:píng", "票:piào"),
        correctAnswer = "请,入场。",
        audioToSpeak = "请凭票入场。"
    ),
    Exercise(
        id = "u114_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们彼此互相依靠。",
        targetPinyin = "Wǒmen bǐcǐ hùxiāng yīkào.",
        targetTranslation = "Kami saling bergantung satu sama lain.",
        sentenceWithBlank = "____ 彼此 互相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "依靠。:yīkào.", "彼此:bǐcǐ", "互相:hùxiāng"),
        correctAnswer = "我们,依靠。",
        audioToSpeak = "我们彼此互相依靠。"
    ),
    Exercise(
        id = "u114_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依靠",
        targetPinyin = "yīkào",
        targetTranslation = "Bergantung / sandaran",
        correctAnswer = "Bergantung / sandaran",
        audioToSpeak = "依靠",
        pictureOptions = listOf(
            PictureOption("u114_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u114_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u114_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s4_p1_opt1_1", "Bergantung / sandaran", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u114_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凭",
        targetPinyin = "píng",
        targetTranslation = "Berdasarkan / mengandalkan",
        correctAnswer = "Berdasarkan / mengandalkan",
        audioToSpeak = "凭",
        pictureOptions = listOf(
            PictureOption("u114_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u114_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u114_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u114_s4_p1_opt2_1", "Berdasarkan / mengandalkan", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u114_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凭借",
        targetPinyin = "píngjiè",
        targetTranslation = "Mengandalkan",
        correctAnswer = "Mengandalkan",
        audioToSpeak = "凭借",
        pictureOptions = listOf(
            PictureOption("u114_s4_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s4_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s4_p1_q3_pc1_opt1", "Mengandalkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u114_s4_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u114_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s4_p1_m3_1", "依靠", "yīkào", "Bergantung / sandaran"),
            MatchPairItem("u114_s4_p1_m3_2", "凭", "píng", "Berdasarkan / mengandalkan"),
            MatchPairItem("u114_s4_p1_m3_3", "凭借", "píngjiè", "Mengandalkan")
        )
    ),

    Exercise(
        id = "u114_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bergantung / sandaran",
        sentenceWithBlank = "依靠 (________)",
        targetHanzi = "依靠",
        targetPinyin = "yīkào",
        correctAnswer = "yikao",
        keyboardKeys = listOf("y", "i", "k", "a", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "依靠"
    ),

    Exercise(
        id = "u114_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdasarkan / mengandalkan",
        sentenceWithBlank = "凭 (________)",
        targetHanzi = "凭",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "凭"
    ),

    Exercise(
        id = "u114_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 凭 票 入场。",
        targetPinyin = "Qǐng píng piào rùchǎng.",
        targetTranslation = "Silakan masuk dengan menunjukkan tiket.",
        correctAnswer = "Silakan masuk dengan menunjukkan tiket.",
        audioToSpeak = "请凭票入场。",
        options = listOf(
            "Silakan masuk dengan menunjukkan tiket.",
            "Menjadi orang harus menjaga kepercayaan.",
            "Terima kasih atas kepercayaan semuanya kepadaku.",
            "Kredibilitas toko ini selalu sangat baik."
        )
    ),

    Exercise(
        id = "u114_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 彼此 互相 依靠。",
        targetPinyin = "Wǒmen bǐcǐ hùxiāng yīkào.",
        targetTranslation = "Kami saling bergantung satu sama lain.",
        correctAnswer = "Kami saling bergantung satu sama lain.",
        illustrationRes = 0,
        audioToSpeak = "我们彼此互相依靠。",
        options = listOf(
            "Kami saling bergantung satu sama lain.",
            "Orang tua adalah sandaran kita selamanya.",
            "Apakah perkataan ini ada dasarnya?",
            "Kedua hal ini saling berkaitan."
        )
    ),

    Exercise(
        id = "u114_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan masuk dengan menunjukkan tiket.",
        targetHanzi = "请 凭 票 入场。",
        targetPinyin = "Qǐng píng piào rùchǎng.",
        wordChips = listOf("凭:píng", "入场。:rùchǎng.", "票:piào", "请:Qǐng"),
        correctAnswer = "请,凭,票,入场。",
        illustrationRes = 0,
        audioToSpeak = "请凭票入场。"
    ),

    Exercise(
        id = "u114_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami saling bergantung satu sama lain.",
        targetHanzi = "我们 彼此 互相 依靠。",
        targetPinyin = "Wǒmen bǐcǐ hùxiāng yīkào.",
        wordChips = listOf("我们:Wǒmen", "依靠。:yīkào.", "彼此:bǐcǐ", "互相:hùxiāng"),
        correctAnswer = "我们,彼此,互相,依靠。",
        audioToSpeak = "我们彼此互相依靠。"
    )
)

val bab114Stage4Part2Exercises = listOf(
    Exercise(
        id = "u114_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凭",
        targetPinyin = "píng",
        targetTranslation = "Berdasarkan / mengandalkan",
        correctAnswer = "Berdasarkan / mengandalkan",
        audioToSpeak = "凭",
        pictureOptions = listOf(
            PictureOption("u114_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u114_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u114_s4_p2_opt1_1", "Berdasarkan / mengandalkan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u114_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u114_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "凭借",
        targetPinyin = "píngjiè",
        targetTranslation = "Mengandalkan",
        correctAnswer = "Mengandalkan",
        audioToSpeak = "凭借",
        pictureOptions = listOf(
            PictureOption("u114_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u114_s4_p2_opt2_1", "Mengandalkan", "", R.drawable.art_digi_internet, true),
            PictureOption("u114_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u114_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依靠",
        targetPinyin = "yīkào",
        targetTranslation = "Bergantung / sandaran",
        correctAnswer = "Bergantung / sandaran",
        audioToSpeak = "依靠",
        pictureOptions = listOf(
            PictureOption("u114_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u114_s4_p2_q3_pc1_opt4", "Bergantung / sandaran", "", R.drawable.art_edu_school, true),
            PictureOption("u114_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u114_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s4_p2_m3_1", "依靠", "yīkào", "Bergantung / sandaran"),
            MatchPairItem("u114_s4_p2_m3_2", "凭", "píng", "Berdasarkan / mengandalkan"),
            MatchPairItem("u114_s4_p2_m3_3", "凭借", "píngjiè", "Mengandalkan")
        )
    ),

    Exercise(
        id = "u114_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berdasarkan / mengandalkan",
        sentenceWithBlank = "凭 (________)",
        targetHanzi = "凭",
        targetPinyin = "píng",
        correctAnswer = "ping",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "凭"
    ),

    Exercise(
        id = "u114_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengandalkan",
        sentenceWithBlank = "凭借 (________)",
        targetHanzi = "凭借",
        targetPinyin = "píngjiè",
        correctAnswer = "pingjie",
        keyboardKeys = listOf("p", "i", "n", "g", "j", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "凭借"
    ),

    Exercise(
        id = "u114_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 凭借 努力 考上 了 大学。",
        targetPinyin = "Tā píngjiè nǔlì kǎoshàng le dàxué.",
        targetTranslation = "Dia masuk universitas dengan mengandalkan kerja keras.",
        correctAnswer = "Dia masuk universitas dengan mengandalkan kerja keras.",
        audioToSpeak = "她凭借努力考上了大学。",
        options = listOf(
            "Dia masuk universitas dengan mengandalkan kerja keras.",
            "Terima kasih atas kepercayaan semuanya kepadaku.",
            "Kredibilitas toko ini selalu sangat baik.",
            "Silakan masuk dengan menunjukkan tiket."
        )
    ),

    Exercise(
        id = "u114_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "父母 是 我们 永远 的 依靠。",
        targetPinyin = "Fùmǔ shì wǒmen yǒngyuǎn de yīkào.",
        targetTranslation = "Orang tua adalah sandaran kita selamanya.",
        correctAnswer = "Orang tua adalah sandaran kita selamanya.",
        illustrationRes = 0,
        audioToSpeak = "父母是我们永远的依靠。",
        options = listOf(
            "Orang tua adalah sandaran kita selamanya.",
            "Apakah perkataan ini ada dasarnya?",
            "Kedua hal ini saling berkaitan.",
            "Tolong siapkan semua dokumen yang berkaitan."
        )
    ),

    Exercise(
        id = "u114_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia masuk universitas dengan mengandalkan kerja keras.",
        targetHanzi = "她 凭借 努力 考上 了 大学。",
        targetPinyin = "Tā píngjiè nǔlì kǎoshàng le dàxué.",
        wordChips = listOf("她:Tā", "努力:nǔlì", "考上:kǎoshàng", "大学。:dàxué.", "了:le", "凭借:píngjiè"),
        correctAnswer = "她,凭借,努力,考上,了,大学。",
        illustrationRes = 0,
        audioToSpeak = "她凭借努力考上了大学。"
    ),

    Exercise(
        id = "u114_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua adalah sandaran kita selamanya.",
        targetHanzi = "父母 是 我们 永远 的 依靠。",
        targetPinyin = "Fùmǔ shì wǒmen yǒngyuǎn de yīkào.",
        wordChips = listOf("永远:yǒngyuǎn", "依靠。:yīkào.", "的:de", "父母:Fùmǔ", "我们:wǒmen", "是:shì"),
        correctAnswer = "父母,是,我们,永远,的,依靠。",
        audioToSpeak = "父母是我们永远的依靠。"
    )
)
