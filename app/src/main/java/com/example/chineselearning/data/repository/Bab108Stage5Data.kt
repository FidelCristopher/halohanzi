package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage5Part1Exercises = listOf(
    Exercise(
        id = "u108_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有一个愿望。",
        targetPinyin = "Wǒ yǒu yīgè yuànwàng.",
        targetTranslation = "Aku punya sebuah impian.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一个:yīgè", "愿望。:yuànwàng.", "有:yǒu", "我:Wǒ"),
        correctAnswer = "我,有,一个,愿望。",
        audioToSpeak = "我有一个愿望。"
    ),
    Exercise(
        id = "u108_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去看望奶奶。",
        targetPinyin = "Wǒmen qù kànwàng nǎinai.",
        targetTranslation = "Kami pergi menjenguk nenek.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "看望:kànwàng", "去:qù", "奶奶。:nǎinai."),
        correctAnswer = "我们,去,看望,奶奶。",
        audioToSpeak = "我们去看望奶奶。"
    ),
    Exercise(
        id = "u108_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有一个愿望。",
        targetPinyin = "Wǒ yǒu yīgè yuànwàng.",
        targetTranslation = "Aku punya sebuah impian.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "愿望。:yuànwàng.", "一个:yīgè", "有:yǒu"),
        correctAnswer = "我,愿望。",
        audioToSpeak = "我有一个愿望。"
    ),
    Exercise(
        id = "u108_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去看望奶奶。",
        targetPinyin = "Wǒmen qù kànwàng nǎinai.",
        targetTranslation = "Kami pergi menjenguk nenek.",
        sentenceWithBlank = "____ 去 看望 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "奶奶。:nǎinai.", "看望:kànwàng", "去:qù"),
        correctAnswer = "我们,奶奶。",
        audioToSpeak = "我们去看望奶奶。"
    ),
    Exercise(
        id = "u108_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿望",
        targetPinyin = "yuànwàng",
        targetTranslation = "Harapan / impian",
        correctAnswer = "Harapan / impian",
        audioToSpeak = "愿望",
        pictureOptions = listOf(
            PictureOption("u108_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u108_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s5_p1_opt1_1", "Harapan / impian", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u108_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看望",
        targetPinyin = "kànwàng",
        targetTranslation = "Menjenguk / mengunjungi",
        correctAnswer = "Menjenguk / mengunjungi",
        audioToSpeak = "看望",
        pictureOptions = listOf(
            PictureOption("u108_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u108_s5_p1_opt2_1", "Menjenguk / mengunjungi", "", R.drawable.art_gram_future, true),
            PictureOption("u108_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u108_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u108_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s5_p1_m3_1", "愿望", "yuànwàng", "Harapan / impian"),
            MatchPairItem("u108_s5_p1_m3_2", "看望", "kànwàng", "Menjenguk / mengunjungi")
        )
    ),

    Exercise(
        id = "u108_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Harapan / impian",
        sentenceWithBlank = "愿望 (________)",
        targetHanzi = "愿望",
        targetPinyin = "yuànwàng",
        correctAnswer = "yuanwang",
        keyboardKeys = listOf("y", "u", "a", "n", "w", "g", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "愿望"
    ),

    Exercise(
        id = "u108_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjenguk / mengunjungi",
        sentenceWithBlank = "看望 (________)",
        targetHanzi = "看望",
        targetPinyin = "kànwàng",
        correctAnswer = "kanwang",
        keyboardKeys = listOf("k", "a", "n", "w", "g", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "看望"
    ),

    Exercise(
        id = "u108_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 有 一个 愿望。",
        targetPinyin = "Wǒ yǒu yīgè yuànwàng.",
        targetTranslation = "Aku punya sebuah impian.",
        correctAnswer = "Aku punya sebuah impian.",
        audioToSpeak = "我有一个愿望。",
        options = listOf(
            "Aku punya sebuah impian.",
            "Jika kehilangan paspor, harus segera dicari.",
            "Ini adalah kesalahanku.",
            "Meskipun hujan, aku tetap pergi."
        )
    ),

    Exercise(
        id = "u108_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 看望 奶奶。",
        targetPinyin = "Wǒmen qù kànwàng nǎinai.",
        targetTranslation = "Kami pergi menjenguk nenek.",
        correctAnswer = "Kami pergi menjenguk nenek.",
        illustrationRes = 0,
        audioToSpeak = "我们去看望奶奶。",
        options = listOf(
            "Kami pergi menjenguk nenek.",
            "Akhir pekan aku berencana mengunjungi guru.",
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Tolong ambilkan aku gunting."
        )
    ),

    Exercise(
        id = "u108_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku punya sebuah impian.",
        targetHanzi = "我 有 一个 愿望。",
        targetPinyin = "Wǒ yǒu yīgè yuànwàng.",
        wordChips = listOf("一个:yīgè", "愿望。:yuànwàng.", "有:yǒu", "我:Wǒ"),
        correctAnswer = "我,有,一个,愿望。",
        illustrationRes = 0,
        audioToSpeak = "我有一个愿望。"
    ),

    Exercise(
        id = "u108_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami pergi menjenguk nenek.",
        targetHanzi = "我们 去 看望 奶奶。",
        targetPinyin = "Wǒmen qù kànwàng nǎinai.",
        wordChips = listOf("我们:Wǒmen", "看望:kànwàng", "去:qù", "奶奶。:nǎinai."),
        correctAnswer = "我们,去,看望,奶奶。",
        audioToSpeak = "我们去看望奶奶。"
    )
)

val bab108Stage5Part2Exercises = listOf(
    Exercise(
        id = "u108_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看望",
        targetPinyin = "kànwàng",
        targetTranslation = "Menjenguk / mengunjungi",
        correctAnswer = "Menjenguk / mengunjungi",
        audioToSpeak = "看望",
        pictureOptions = listOf(
            PictureOption("u108_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s5_p2_opt1_1", "Menjenguk / mengunjungi", "", R.drawable.art_gram_future, true),
            PictureOption("u108_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u108_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u108_s5_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿望",
        targetPinyin = "yuànwàng",
        targetTranslation = "Harapan / impian",
        correctAnswer = "Harapan / impian",
        audioToSpeak = "愿望",
        pictureOptions = listOf(
            PictureOption("u108_s5_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s5_p2_q2_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u108_s5_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s5_p2_q2_pc1_opt1", "Harapan / impian", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u108_s5_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s5_p2_m2_1", "愿望", "yuànwàng", "Harapan / impian"),
            MatchPairItem("u108_s5_p2_m2_2", "看望", "kànwàng", "Menjenguk / mengunjungi")
        )
    ),

    Exercise(
        id = "u108_s5_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjenguk / mengunjungi",
        sentenceWithBlank = "看望 (________)",
        targetHanzi = "看望",
        targetPinyin = "kànwàng",
        correctAnswer = "kanwang",
        keyboardKeys = listOf("k", "a", "n", "w", "g", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "看望"
    ),

    Exercise(
        id = "u108_s5_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 打算 去 看望 老师。",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù kànwàng lǎoshī.",
        targetTranslation = "Akhir pekan aku berencana mengunjungi guru.",
        correctAnswer = "Akhir pekan aku berencana mengunjungi guru.",
        audioToSpeak = "周末我打算去看望老师。",
        options = listOf(
            "Akhir pekan aku berencana mengunjungi guru.",
            "Ini adalah kesalahanku.",
            "Meskipun hujan, aku tetap pergi.",
            "Dalam bekerja harus berusaha menghindari kesalahan."
        )
    ),

    Exercise(
        id = "u108_s5_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "希望 你的 生日 愿望 早日 实现。",
        targetPinyin = "Xīwàng nǐde shēngrì yuànwàng zǎorì shíxiàn.",
        targetTranslation = "Semoga harapan ulang tahunmu segera terwujud.",
        correctAnswer = "Semoga harapan ulang tahunmu segera terwujud.",
        illustrationRes = 0,
        audioToSpeak = "希望你的生日愿望早日实现。",
        options = listOf(
            "Semoga harapan ulang tahunmu segera terwujud.",
            "Akhir pekan aku berencana mengunjungi guru.",
            "Tolong ambilkan aku gunting.",
            "Air tumpah di atas meja."
        )
    ),

    Exercise(
        id = "u108_s5_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan aku berencana mengunjungi guru.",
        targetHanzi = "周末 我 打算 去 看望 老师。",
        targetPinyin = "Zhōumò wǒ dǎsuàn qù kànwàng lǎoshī.",
        wordChips = listOf("周末:Zhōumò", "去:qù", "老师。:lǎoshī.", "看望:kànwàng", "我:wǒ", "打算:dǎsuàn"),
        correctAnswer = "周末,我,打算,去,看望,老师。",
        illustrationRes = 0,
        audioToSpeak = "周末我打算去看望老师。"
    ),

    Exercise(
        id = "u108_s5_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga harapan ulang tahunmu segera terwujud.",
        targetHanzi = "希望 你的 生日 愿望 早日 实现。",
        targetPinyin = "Xīwàng nǐde shēngrì yuànwàng zǎorì shíxiàn.",
        wordChips = listOf("实现。:shíxiàn.", "早日:zǎorì", "希望:Xīwàng", "愿望:yuànwàng", "你的:nǐde", "生日:shēngrì"),
        correctAnswer = "希望,你的,生日,愿望,早日,实现。",
        audioToSpeak = "希望你的生日愿望早日实现。"
    )
)
