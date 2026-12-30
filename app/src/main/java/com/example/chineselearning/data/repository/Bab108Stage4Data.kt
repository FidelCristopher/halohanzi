package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage4Part1Exercises = listOf(
    Exercise(
        id = "u108_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的失误。",
        targetPinyin = "Zhè shì wǒde shīwù.",
        targetTranslation = "Ini adalah kesalahanku.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("失误。:shīwù.", "我的:wǒde", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,我的,失误。",
        audioToSpeak = "这是我的失误。"
    ),
    Exercise(
        id = "u108_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哪怕下雨，我也去。",
        targetPinyin = "Nǎpà xiàyǔ, wǒ yě qù.",
        targetTranslation = "Meskipun hujan, aku tetap pergi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下雨，:xiàyǔ,", "哪怕:Nǎpà", "也:yě", "我:wǒ", "去。:qù."),
        correctAnswer = "哪怕,下雨，,我,也,去。",
        audioToSpeak = "哪怕下雨，我也去。"
    ),
    Exercise(
        id = "u108_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的失误。",
        targetPinyin = "Zhè shì wǒde shīwù.",
        targetTranslation = "Ini adalah kesalahanku.",
        sentenceWithBlank = "____ 是 我的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "失误。:shīwù.", "我的:wǒde", "是:shì"),
        correctAnswer = "这,失误。",
        audioToSpeak = "这是我的失误。"
    ),
    Exercise(
        id = "u108_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哪怕下雨，我也去。",
        targetPinyin = "Nǎpà xiàyǔ, wǒ yě qù.",
        targetTranslation = "Meskipun hujan, aku tetap pergi.",
        sentenceWithBlank = "____ 下雨， 我 也 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哪怕:Nǎpà", "去。:qù.", "下雨，:xiàyǔ,", "也:yě"),
        correctAnswer = "哪怕,去。",
        audioToSpeak = "哪怕下雨，我也去。"
    ),
    Exercise(
        id = "u108_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失误",
        targetPinyin = "shīwù",
        targetTranslation = "Kesalahan / kelalaian",
        correctAnswer = "Kesalahan / kelalaian",
        audioToSpeak = "失误",
        pictureOptions = listOf(
            PictureOption("u108_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s4_p1_opt1_1", "Kesalahan / kelalaian", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u108_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪怕",
        targetPinyin = "nǎpà",
        targetTranslation = "Meskipun / sekalipun",
        correctAnswer = "Meskipun / sekalipun",
        audioToSpeak = "哪怕",
        pictureOptions = listOf(
            PictureOption("u108_s4_p1_opt2_1", "Meskipun / sekalipun", "", R.drawable.art_weather_snow, true),
            PictureOption("u108_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u108_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u108_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s4_p1_m3_1", "失误", "shīwù", "Kesalahan / kelalaian"),
            MatchPairItem("u108_s4_p1_m3_2", "哪怕", "nǎpà", "Meskipun / sekalipun")
        )
    ),

    Exercise(
        id = "u108_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kesalahan / kelalaian",
        sentenceWithBlank = "失误 (________)",
        targetHanzi = "失误",
        targetPinyin = "shīwù",
        correctAnswer = "shiwu",
        keyboardKeys = listOf("s", "h", "i", "w", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "失误"
    ),

    Exercise(
        id = "u108_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meskipun / sekalipun",
        sentenceWithBlank = "哪怕 (________)",
        targetHanzi = "哪怕",
        targetPinyin = "nǎpà",
        correctAnswer = "napa",
        keyboardKeys = listOf("n", "a", "p", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "哪怕"
    ),

    Exercise(
        id = "u108_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 我的 失误。",
        targetPinyin = "Zhè shì wǒde shīwù.",
        targetTranslation = "Ini adalah kesalahanku.",
        correctAnswer = "Ini adalah kesalahanku.",
        audioToSpeak = "这是我的失误。",
        options = listOf(
            "Ini adalah kesalahanku.",
            "Awan perlahan menghilang.",
            "Hujan deras kali ini menyebabkan banyak kerugian.",
            "Jika kehilangan paspor, harus segera dicari."
        )
    ),

    Exercise(
        id = "u108_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哪怕 下雨， 我 也 去。",
        targetPinyin = "Nǎpà xiàyǔ, wǒ yě qù.",
        targetTranslation = "Meskipun hujan, aku tetap pergi.",
        correctAnswer = "Meskipun hujan, aku tetap pergi.",
        illustrationRes = 0,
        audioToSpeak = "哪怕下雨，我也去。",
        options = listOf(
            "Meskipun hujan, aku tetap pergi.",
            "Sekalipun sangat sulit, kami tidak akan menyerah.",
            "Aku punya sebuah impian.",
            "Kami pergi menjenguk nenek."
        )
    ),

    Exercise(
        id = "u108_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah kesalahanku.",
        targetHanzi = "这 是 我的 失误。",
        targetPinyin = "Zhè shì wǒde shīwù.",
        wordChips = listOf("失误。:shīwù.", "我的:wǒde", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,我的,失误。",
        illustrationRes = 0,
        audioToSpeak = "这是我的失误。"
    ),

    Exercise(
        id = "u108_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun hujan, aku tetap pergi.",
        targetHanzi = "哪怕 下雨， 我 也 去。",
        targetPinyin = "Nǎpà xiàyǔ, wǒ yě qù.",
        wordChips = listOf("下雨，:xiàyǔ,", "哪怕:Nǎpà", "也:yě", "我:wǒ", "去。:qù."),
        correctAnswer = "哪怕,下雨，,我,也,去。",
        audioToSpeak = "哪怕下雨，我也去。"
    )
)

val bab108Stage4Part2Exercises = listOf(
    Exercise(
        id = "u108_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪怕",
        targetPinyin = "nǎpà",
        targetTranslation = "Meskipun / sekalipun",
        correctAnswer = "Meskipun / sekalipun",
        audioToSpeak = "哪怕",
        pictureOptions = listOf(
            PictureOption("u108_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s4_p2_opt1_1", "Meskipun / sekalipun", "", R.drawable.art_weather_snow, true),
            PictureOption("u108_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u108_s4_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失误",
        targetPinyin = "shīwù",
        targetTranslation = "Kesalahan / kelalaian",
        correctAnswer = "Kesalahan / kelalaian",
        audioToSpeak = "失误",
        pictureOptions = listOf(
            PictureOption("u108_s4_p2_q2_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u108_s4_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s4_p2_q2_pc1_opt4", "Kesalahan / kelalaian", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s4_p2_q2_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u108_s4_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s4_p2_m2_1", "失误", "shīwù", "Kesalahan / kelalaian"),
            MatchPairItem("u108_s4_p2_m2_2", "哪怕", "nǎpà", "Meskipun / sekalipun")
        )
    ),

    Exercise(
        id = "u108_s4_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meskipun / sekalipun",
        sentenceWithBlank = "哪怕 (________)",
        targetHanzi = "哪怕",
        targetPinyin = "nǎpà",
        correctAnswer = "napa",
        keyboardKeys = listOf("n", "a", "p", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "哪怕"
    ),

    Exercise(
        id = "u108_s4_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 中 要 尽量 避免 失误。",
        targetPinyin = "Gōngzuò zhōng yào jǐnliàng bìmiǎn shīwù.",
        targetTranslation = "Dalam bekerja harus berusaha menghindari kesalahan.",
        correctAnswer = "Dalam bekerja harus berusaha menghindari kesalahan.",
        audioToSpeak = "工作中要尽量避免失误。",
        options = listOf(
            "Dalam bekerja harus berusaha menghindari kesalahan.",
            "Hujan deras kali ini menyebabkan banyak kerugian.",
            "Jika kehilangan paspor, harus segera dicari.",
            "Ini adalah kesalahanku."
        )
    ),

    Exercise(
        id = "u108_s4_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哪怕 很难， 我们 也 不 放弃。",
        targetPinyin = "Nǎpà hěnnán, wǒmen yě bù fàngqì.",
        targetTranslation = "Sekalipun sangat sulit, kami tidak akan menyerah.",
        correctAnswer = "Sekalipun sangat sulit, kami tidak akan menyerah.",
        illustrationRes = 0,
        audioToSpeak = "哪怕很难，我们也不放弃。",
        options = listOf(
            "Sekalipun sangat sulit, kami tidak akan menyerah.",
            "Aku punya sebuah impian.",
            "Kami pergi menjenguk nenek.",
            "Akhir pekan aku berencana mengunjungi guru."
        )
    ),

    Exercise(
        id = "u108_s4_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam bekerja harus berusaha menghindari kesalahan.",
        targetHanzi = "工作 中 要 尽量 避免 失误。",
        targetPinyin = "Gōngzuò zhōng yào jǐnliàng bìmiǎn shīwù.",
        wordChips = listOf("中:zhōng", "工作:Gōngzuò", "失误。:shīwù.", "避免:bìmiǎn", "要:yào", "尽量:jǐnliàng"),
        correctAnswer = "工作,中,要,尽量,避免,失误。",
        illustrationRes = 0,
        audioToSpeak = "工作中要尽量避免失误。"
    ),

    Exercise(
        id = "u108_s4_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekalipun sangat sulit, kami tidak akan menyerah.",
        targetHanzi = "哪怕 很难， 我们 也 不 放弃。",
        targetPinyin = "Nǎpà hěnnán, wǒmen yě bù fàngqì.",
        wordChips = listOf("不:bù", "我们:wǒmen", "放弃。:fàngqì.", "很难，:hěnnán,", "哪怕:Nǎpà", "也:yě"),
        correctAnswer = "哪怕,很难，,我们,也,不,放弃。",
        audioToSpeak = "哪怕很难，我们也不放弃。"
    )
)
