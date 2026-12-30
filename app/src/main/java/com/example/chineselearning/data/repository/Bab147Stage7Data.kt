package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage7Part1Exercises = listOf(
    Exercise(
        id = "u147_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "帮我看下包。",
        targetPinyin = "Bāng wǒ kān xià bāo.",
        targetTranslation = "Tolong jaga tas saya sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "帮:Bāng", "看:kān", "下:xià", "包。:bāo."),
        correctAnswer = "帮,我,看,下,包。",
        audioToSpeak = "帮我看下包。"
    ),
    Exercise(
        id = "u147_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别摘公园的花。",
        targetPinyin = "Bié zhāi gōngyuán de huā.",
        targetTranslation = "Jangan petik bunga di taman.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别:Bié", "的:de", "公园:gōngyuán", "摘:zhāi", "花。:huā."),
        correctAnswer = "别,摘,公园,的,花。",
        audioToSpeak = "别摘公园的花。"
    ),
    Exercise(
        id = "u147_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "帮我看下包。",
        targetPinyin = "Bāng wǒ kān xià bāo.",
        targetTranslation = "Tolong jaga tas saya sebentar.",
        sentenceWithBlank = "____ 我 看 下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("帮:Bāng", "包。:bāo.", "我:wǒ", "看:kān"),
        correctAnswer = "帮,包。",
        audioToSpeak = "帮我看下包。"
    ),
    Exercise(
        id = "u147_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别摘公园的花。",
        targetPinyin = "Bié zhāi gōngyuán de huā.",
        targetTranslation = "Jangan petik bunga di taman.",
        sentenceWithBlank = "____ 摘 公园 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "花。:huā.", "的:de", "公园:gōngyuán"),
        correctAnswer = "别,花。",
        audioToSpeak = "别摘公园的花。"
    ),
    Exercise(
        id = "u147_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看",
        targetPinyin = "kān",
        targetTranslation = "Menjaga / mengawasi",
        correctAnswer = "Menjaga / mengawasi",
        audioToSpeak = "看",
        pictureOptions = listOf(
            PictureOption("u147_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s7_p1_opt1_1", "Menjaga / mengawasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u147_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摘",
        targetPinyin = "zhāi",
        targetTranslation = "Memetik / mengutip",
        correctAnswer = "Memetik / mengutip",
        audioToSpeak = "摘",
        pictureOptions = listOf(
            PictureOption("u147_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s7_p1_opt2_1", "Memetik / mengutip", "", R.drawable.art_digi_camera, true),
            PictureOption("u147_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u147_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u147_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s7_p1_m3_1", "看", "kān", "Menjaga / mengawasi"),
            MatchPairItem("u147_s7_p1_m3_2", "摘", "zhāi", "Memetik / mengutip")
        )
    ),

    Exercise(
        id = "u147_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjaga / mengawasi",
        sentenceWithBlank = "看 (________)",
        targetHanzi = "看",
        targetPinyin = "kān",
        correctAnswer = "kan",
        keyboardKeys = listOf("k", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "看"
    ),

    Exercise(
        id = "u147_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memetik / mengutip",
        sentenceWithBlank = "摘 (________)",
        targetHanzi = "摘",
        targetPinyin = "zhāi",
        correctAnswer = "zhai",
        keyboardKeys = listOf("z", "h", "a", "i", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "摘"
    ),

    Exercise(
        id = "u147_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "帮 我 看 下 包。",
        targetPinyin = "Bāng wǒ kān xià bāo.",
        targetTranslation = "Tolong jaga tas saya sebentar.",
        correctAnswer = "Tolong jaga tas saya sebentar.",
        audioToSpeak = "帮我看下包。",
        options = listOf(
            "Tolong jaga tas saya sebentar.",
            "Saya memakai buku catatan untuk mencatat inspirasi.",
            "Ini sangat diperlukan.",
            "Hari ini adalah hari istimewa."
        )
    ),

    Exercise(
        id = "u147_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 摘 公园 的 花。",
        targetPinyin = "Bié zhāi gōngyuán de huā.",
        targetTranslation = "Jangan petik bunga di taman.",
        correctAnswer = "Jangan petik bunga di taman.",
        illustrationRes = 0,
        audioToSpeak = "别摘公园的花。",
        options = listOf(
            "Jangan petik bunga di taman.",
            "Jangan panik, agak telat tidak apa-apa.",
            "Tolong jaga tas saya sebentar.",
            "Nenek sedang menjaga anak di rumah."
        )
    ),

    Exercise(
        id = "u147_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong jaga tas saya sebentar.",
        targetHanzi = "帮 我 看 下 包。",
        targetPinyin = "Bāng wǒ kān xià bāo.",
        wordChips = listOf("我:wǒ", "帮:Bāng", "看:kān", "下:xià", "包。:bāo."),
        correctAnswer = "帮,我,看,下,包。",
        illustrationRes = 0,
        audioToSpeak = "帮我看下包。"
    ),

    Exercise(
        id = "u147_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan petik bunga di taman.",
        targetHanzi = "别 摘 公园 的 花。",
        targetPinyin = "Bié zhāi gōngyuán de huā.",
        wordChips = listOf("别:Bié", "的:de", "公园:gōngyuán", "摘:zhāi", "花。:huā."),
        correctAnswer = "别,摘,公园,的,花。",
        audioToSpeak = "别摘公园的花。"
    )
)

val bab147Stage7Part2Exercises = listOf(
    Exercise(
        id = "u147_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摘",
        targetPinyin = "zhāi",
        targetTranslation = "Memetik / mengutip",
        correctAnswer = "Memetik / mengutip",
        audioToSpeak = "摘",
        pictureOptions = listOf(
            PictureOption("u147_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u147_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u147_s7_p2_opt1_1", "Memetik / mengutip", "", R.drawable.art_eval_trophy, true),
            PictureOption("u147_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u147_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看",
        targetPinyin = "kān",
        targetTranslation = "Menjaga / mengawasi",
        correctAnswer = "Menjaga / mengawasi",
        audioToSpeak = "看",
        pictureOptions = listOf(
            PictureOption("u147_s7_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u147_s7_p2_q2_pc1_opt2", "Menjaga / mengawasi", "", R.drawable.art_digi_internet, true),
            PictureOption("u147_s7_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s7_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u147_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s7_p2_m2_1", "看", "kān", "Menjaga / mengawasi"),
            MatchPairItem("u147_s7_p2_m2_2", "摘", "zhāi", "Memetik / mengutip")
        )
    ),

    Exercise(
        id = "u147_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memetik / mengutip",
        sentenceWithBlank = "摘 (________)",
        targetHanzi = "摘",
        targetPinyin = "zhāi",
        correctAnswer = "zhai",
        keyboardKeys = listOf("z", "h", "a", "i", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "摘"
    ),

    Exercise(
        id = "u147_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 在 家 看 孩子 呢。",
        targetPinyin = "Nǎinai zài jiā kān háizi ne.",
        targetTranslation = "Nenek sedang menjaga anak di rumah.",
        correctAnswer = "Nenek sedang menjaga anak di rumah.",
        audioToSpeak = "奶奶在家看孩子呢。",
        options = listOf(
            "Nenek sedang menjaga anak di rumah.",
            "Ini sangat diperlukan.",
            "Hari ini adalah hari istimewa.",
            "Banyak membaca sangat bermanfaat bagi kita."
        )
    ),

    Exercise(
        id = "u147_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 去 果园 摘 苹果 了。",
        targetPinyin = "Wǒmen qù guǒyuán zhāi píngguǒ le.",
        targetTranslation = "Kami pergi ke kebun buah memetik apel.",
        correctAnswer = "Kami pergi ke kebun buah memetik apel.",
        illustrationRes = 0,
        audioToSpeak = "我们去果园摘苹果了。",
        options = listOf(
            "Kami pergi ke kebun buah memetik apel.",
            "Tolong jaga tas saya sebentar.",
            "Jangan petik bunga di taman.",
            "Nenek sedang menjaga anak di rumah."
        )
    ),

    Exercise(
        id = "u147_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sedang menjaga anak di rumah.",
        targetHanzi = "奶奶 在 家 看 孩子 呢。",
        targetPinyin = "Nǎinai zài jiā kān háizi ne.",
        wordChips = listOf("孩子:háizi", "奶奶:Nǎinai", "家:jiā", "看:kān", "呢。:ne.", "在:zài"),
        correctAnswer = "奶奶,在,家,看,孩子,呢。",
        illustrationRes = 0,
        audioToSpeak = "奶奶在家看孩子呢。"
    ),

    Exercise(
        id = "u147_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami pergi ke kebun buah memetik apel.",
        targetHanzi = "我们 去 果园 摘 苹果 了。",
        targetPinyin = "Wǒmen qù guǒyuán zhāi píngguǒ le.",
        wordChips = listOf("了。:le.", "我们:Wǒmen", "摘:zhāi", "苹果:píngguǒ", "果园:guǒyuán", "去:qù"),
        correctAnswer = "我们,去,果园,摘,苹果,了。",
        audioToSpeak = "我们去果园摘苹果了。"
    )
)
