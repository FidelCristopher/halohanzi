package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage6Part1Exercises = listOf(
    Exercise(
        id = "u190_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "累了就闭上眼睛休息一会儿",
        targetPinyin = "Lèi le jiù bì shàng yǎnjing xiūxi yíhuìr",
        targetTranslation = "Kalau lelah tutuplah mata dan istirahat sebentar.",
        dialogueSpeakerText = "他的脚踝扭伤后肿了起来",
        dialogueSpeakerPinyin = "Tā de jiǎohuái niǔshāng hòu zhǒng le qǐlái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("休息:xiūxi", "闭:bì", "上:shàng", "眼睛:yǎnjing", "就:jiù", "了:le", "累:Lèi", "一会儿:yíhuìr"),
        correctAnswer = "累,了,就,闭,上,眼睛,休息,一会儿",
        audioToSpeak = "累了就闭上眼睛休息一会儿"
    ),
    Exercise(
        id = "u190_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的脚踝扭伤后肿了起来",
        targetPinyin = "Tā de jiǎohuái niǔshāng hòu zhǒng le qǐlái",
        targetTranslation = "Pergelangan kakinya bengkak setelah terkilir.",
        dialogueSpeakerText = "累了就闭上眼睛休息一会儿",
        dialogueSpeakerPinyin = "Lèi le jiù bì shàng yǎnjing xiūxi yíhuìr",
        dialogueBlankIsFirst = false,
        wordChips = listOf("脚踝:jiǎohuái", "起来:qǐlái", "的:de", "他:Tā", "后:hòu", "扭伤:niǔshāng", "肿:zhǒng", "了:le"),
        correctAnswer = "他,的,脚踝,扭伤,后,肿,了,起来",
        audioToSpeak = "他的脚踝扭伤后肿了起来"
    ),
    Exercise(
        id = "u190_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "累了就闭上眼睛休息一会儿",
        targetPinyin = "Lèi le jiù bì shàng yǎnjing xiūxi yíhuìr",
        targetTranslation = "Kalau lelah tutuplah mata dan istirahat sebentar.",
        sentenceWithBlank = "____ 了 就 闭 上 眼睛 休息 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("累:Lèi", "一会儿:yíhuìr", "休息:xiūxi", "闭:bì"),
        correctAnswer = "累,一会儿",
        audioToSpeak = "累了就闭上眼睛休息一会儿"
    ),
    Exercise(
        id = "u190_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的脚踝扭伤后肿了起来",
        targetPinyin = "Tā de jiǎohuái niǔshāng hòu zhǒng le qǐlái",
        targetTranslation = "Pergelangan kakinya bengkak setelah terkilir.",
        sentenceWithBlank = "____ 的 脚踝 扭伤 后 肿 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "起来:qǐlái", "脚踝:jiǎohuái", "的:de"),
        correctAnswer = "他,起来",
        audioToSpeak = "他的脚踝扭伤后肿了起来"
    ),
    Exercise(
        id = "u190_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闭",
        targetPinyin = "bì",
        targetTranslation = "menutup (mata/mulut)",
        correctAnswer = "menutup (mata/mulut)",
        audioToSpeak = "闭",
        pictureOptions = listOf(
            PictureOption("u190_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u190_s6_p1_opt1_1", "menutup (mata/mulut)", "", R.drawable.art_body_mouth, true),
            PictureOption("u190_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u190_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u190_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肿",
        targetPinyin = "zhǒng",
        targetTranslation = "bengkak",
        correctAnswer = "bengkak",
        audioToSpeak = "肿",
        pictureOptions = listOf(
            PictureOption("u190_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u190_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u190_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u190_s6_p1_opt2_1", "bengkak", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u190_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中",
        targetPinyin = "zhòng",
        targetTranslation = "tepat sasaran",
        correctAnswer = "tepat sasaran",
        audioToSpeak = "中",
        pictureOptions = listOf(
            PictureOption("u190_s6_p1_q3_pc1_opt3", "tepat sasaran", "", R.drawable.art_pos_right, true),
            PictureOption("u190_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u190_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u190_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u190_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s6_p1_m3_1", "闭", "bì", "menutup (mata/mulut)"),
            MatchPairItem("u190_s6_p1_m3_2", "肿", "zhǒng", "bengkak"),
            MatchPairItem("u190_s6_p1_m3_3", "中", "zhòng", "tepat sasaran")
        )
    ),

    Exercise(
        id = "u190_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menutup (mata/mulut)",
        sentenceWithBlank = "闭 (________)",
        targetHanzi = "闭",
        targetPinyin = "bì",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "闭"
    ),

    Exercise(
        id = "u190_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bengkak",
        sentenceWithBlank = "肿 (________)",
        targetHanzi = "肿",
        targetPinyin = "zhǒng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "肿"
    ),

    Exercise(
        id = "u190_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "累 了 就 闭 上 眼睛 休息 一会儿",
        targetPinyin = "Lèi le jiù bì shàng yǎnjing xiūxi yíhuìr",
        targetTranslation = "Kalau lelah tutuplah mata dan istirahat sebentar.",
        correctAnswer = "Kalau lelah tutuplah mata dan istirahat sebentar.",
        audioToSpeak = "累了就闭上眼睛休息一会儿",
        options = listOf(
            "Kalau lelah tutuplah mata dan istirahat sebentar.",
            "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
            "Sebentar lagi mau hujan, ayo cepat pulang.",
            "Dia meminjamkan buku kesayangannya kepadaku."
        )
    ),

    Exercise(
        id = "u190_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 脚踝 扭伤 后 肿 了 起来",
        targetPinyin = "Tā de jiǎohuái niǔshāng hòu zhǒng le qǐlái",
        targetTranslation = "Pergelangan kakinya bengkak setelah terkilir.",
        correctAnswer = "Pergelangan kakinya bengkak setelah terkilir.",
        illustrationRes = 0,
        audioToSpeak = "他的脚踝扭伤后肿了起来",
        options = listOf(
            "Pergelangan kakinya bengkak setelah terkilir.",
            "Kalau lelah tutuplah mata dan istirahat sebentar.",
            "Tidak disangka saya ternyata menang hadiah.",
            "Tarik napas dalam lalu tutup mata perlahan."
        )
    ),

    Exercise(
        id = "u190_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kalau lelah tutuplah mata dan istirahat sebentar.",
        targetHanzi = "累 了 就 闭 上 眼睛 休息 一会儿",
        targetPinyin = "Lèi le jiù bì shàng yǎnjing xiūxi yíhuìr",
        wordChips = listOf("休息:xiūxi", "闭:bì", "上:shàng", "眼睛:yǎnjing", "就:jiù", "了:le", "累:Lèi", "一会儿:yíhuìr"),
        correctAnswer = "累,了,就,闭,上,眼睛,休息,一会儿",
        illustrationRes = 0,
        audioToSpeak = "累了就闭上眼睛休息一会儿"
    ),

    Exercise(
        id = "u190_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pergelangan kakinya bengkak setelah terkilir.",
        targetHanzi = "他 的 脚踝 扭伤 后 肿 了 起来",
        targetPinyin = "Tā de jiǎohuái niǔshāng hòu zhǒng le qǐlái",
        wordChips = listOf("脚踝:jiǎohuái", "起来:qǐlái", "的:de", "他:Tā", "后:hòu", "扭伤:niǔshāng", "肿:zhǒng", "了:le"),
        correctAnswer = "他,的,脚踝,扭伤,后,肿,了,起来",
        audioToSpeak = "他的脚踝扭伤后肿了起来"
    )
)

val bab190Stage6Part2Exercises = listOf(
    Exercise(
        id = "u190_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肿",
        targetPinyin = "zhǒng",
        targetTranslation = "bengkak",
        correctAnswer = "bengkak",
        audioToSpeak = "肿",
        pictureOptions = listOf(
            PictureOption("u190_s6_p2_opt1_1", "bengkak", "", R.drawable.art_med_headache, true),
            PictureOption("u190_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u190_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u190_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u190_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中",
        targetPinyin = "zhòng",
        targetTranslation = "tepat sasaran",
        correctAnswer = "tepat sasaran",
        audioToSpeak = "中",
        pictureOptions = listOf(
            PictureOption("u190_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u190_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u190_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u190_s6_p2_opt2_1", "tepat sasaran", "", R.drawable.art_pos_right, true)
        )
    ),

    Exercise(
        id = "u190_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闭",
        targetPinyin = "bì",
        targetTranslation = "menutup (mata/mulut)",
        correctAnswer = "menutup (mata/mulut)",
        audioToSpeak = "闭",
        pictureOptions = listOf(
            PictureOption("u190_s6_p2_q3_pc1_opt1", "menutup (mata/mulut)", "", R.drawable.art_body_mouth, true),
            PictureOption("u190_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u190_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u190_s6_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u190_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s6_p2_m3_1", "闭", "bì", "menutup (mata/mulut)"),
            MatchPairItem("u190_s6_p2_m3_2", "肿", "zhǒng", "bengkak"),
            MatchPairItem("u190_s6_p2_m3_3", "中", "zhòng", "tepat sasaran")
        )
    ),

    Exercise(
        id = "u190_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bengkak",
        sentenceWithBlank = "肿 (________)",
        targetHanzi = "肿",
        targetPinyin = "zhǒng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "肿"
    ),

    Exercise(
        id = "u190_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepat sasaran",
        sentenceWithBlank = "中 (________)",
        targetHanzi = "中",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "中"
    ),

    Exercise(
        id = "u190_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没想到 我 竟然 中 了 奖",
        targetPinyin = "Méixiǎngdào wǒ jìngrán zhòng le jiǎng",
        targetTranslation = "Tidak disangka saya ternyata menang hadiah.",
        correctAnswer = "Tidak disangka saya ternyata menang hadiah.",
        audioToSpeak = "没想到我竟然中了奖",
        options = listOf(
            "Tidak disangka saya ternyata menang hadiah.",
            "Sebentar lagi mau hujan, ayo cepat pulang.",
            "Dia meminjamkan buku kesayangannya kepadaku.",
            "Ini tidak diragukan lagi adalah keputusan yang tepat."
        )
    ),

    Exercise(
        id = "u190_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "深呼吸 然后 轻轻 闭 上 眼睛",
        targetPinyin = "Shēnhūxī ránhòu qīngqīng bì shàng yǎnjing",
        targetTranslation = "Tarik napas dalam lalu tutup mata perlahan.",
        correctAnswer = "Tarik napas dalam lalu tutup mata perlahan.",
        illustrationRes = 0,
        audioToSpeak = "深呼吸然后轻轻闭上眼睛",
        options = listOf(
            "Tarik napas dalam lalu tutup mata perlahan.",
            "Pergelangan kakinya bengkak setelah terkilir.",
            "Tidak disangka saya ternyata menang hadiah.",
            "Tolong kirimkan kontrak ini lewat faks ke klien."
        )
    ),

    Exercise(
        id = "u190_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak disangka saya ternyata menang hadiah.",
        targetHanzi = "没想到 我 竟然 中 了 奖",
        targetPinyin = "Méixiǎngdào wǒ jìngrán zhòng le jiǎng",
        wordChips = listOf("奖:jiǎng", "中:zhòng", "了:le", "竟然:jìngrán", "没想到:Méixiǎngdào", "我:wǒ"),
        correctAnswer = "没想到,我,竟然,中,了,奖",
        illustrationRes = 0,
        audioToSpeak = "没想到我竟然中了奖"
    ),

    Exercise(
        id = "u190_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tarik napas dalam lalu tutup mata perlahan.",
        targetHanzi = "深呼吸 然后 轻轻 闭 上 眼睛",
        targetPinyin = "Shēnhūxī ránhòu qīngqīng bì shàng yǎnjing",
        wordChips = listOf("然后:ránhòu", "轻轻:qīngqīng", "眼睛:yǎnjing", "上:shàng", "闭:bì", "深呼吸:Shēnhūxī"),
        correctAnswer = "深呼吸,然后,轻轻,闭,上,眼睛",
        audioToSpeak = "深呼吸然后轻轻闭上眼睛"
    )
)
