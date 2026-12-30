package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab96Stage7Part1Exercises = listOf(
    Exercise(
        id = "u96_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这把刀很快。",
        targetPinyin = "Zhè bǎ dāo hěn kuài.",
        targetTranslation = "Pisau ini sangat tajam.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "刀:dāo", "快。:kuài.", "这:Zhè", "把:bǎ"),
        correctAnswer = "这,把,刀,很,快。",
        audioToSpeak = "这把刀很快。"
    ),
    Exercise(
        id = "u96_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天热死了！",
        targetPinyin = "Jīntiān rè sǐ le!",
        targetTranslation = "Hari ini panas sekali!",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了！:le!", "今天:Jīntiān", "死:sǐ", "热:rè"),
        correctAnswer = "今天,热,死,了！",
        audioToSpeak = "今天热死了！"
    ),
    Exercise(
        id = "u96_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这把刀很快。",
        targetPinyin = "Zhè bǎ dāo hěn kuài.",
        targetTranslation = "Pisau ini sangat tajam.",
        sentenceWithBlank = "____ 把 刀 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "快。:kuài.", "很:hěn", "刀:dāo"),
        correctAnswer = "这,快。",
        audioToSpeak = "这把刀很快。"
    ),
    Exercise(
        id = "u96_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天热死了！",
        targetPinyin = "Jīntiān rè sǐ le!",
        targetTranslation = "Hari ini panas sekali!",
        sentenceWithBlank = "____ 热 死 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "了！:le!", "死:sǐ", "热:rè"),
        correctAnswer = "今天,了！",
        audioToSpeak = "今天热死了！"
    ),
    Exercise(
        id = "u96_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刀",
        targetPinyin = "dāo",
        targetTranslation = "Pisau / benda tajam",
        correctAnswer = "Pisau / benda tajam",
        audioToSpeak = "刀",
        pictureOptions = listOf(
            PictureOption("u96_s7_p1_opt1_1", "Pisau / benda tajam", "", R.drawable.art_time_clock, true),
            PictureOption("u96_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u96_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u96_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u96_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "死",
        targetPinyin = "sǐ",
        targetTranslation = "Mati / sangat (ekstrem)",
        correctAnswer = "Mati / sangat (ekstrem)",
        audioToSpeak = "死",
        pictureOptions = listOf(
            PictureOption("u96_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u96_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u96_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u96_s7_p1_opt2_1", "Mati / sangat (ekstrem)", "", R.drawable.art_trans_car, true)
        )
    ),

    Exercise(
        id = "u96_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s7_p1_m3_1", "刀", "dāo", "Pisau / benda tajam"),
            MatchPairItem("u96_s7_p1_m3_2", "死", "sǐ", "Mati / sangat (ekstrem)")
        )
    ),

    Exercise(
        id = "u96_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pisau / benda tajam",
        sentenceWithBlank = "刀 (________)",
        targetHanzi = "刀",
        targetPinyin = "dāo",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "刀"
    ),

    Exercise(
        id = "u96_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mati / sangat (ekstrem)",
        sentenceWithBlank = "死 (________)",
        targetHanzi = "死",
        targetPinyin = "sǐ",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i", "a", "e", "o", "u", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "死"
    ),

    Exercise(
        id = "u96_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 把 刀 很 快。",
        targetPinyin = "Zhè bǎ dāo hěn kuài.",
        targetTranslation = "Pisau ini sangat tajam.",
        correctAnswer = "Pisau ini sangat tajam.",
        audioToSpeak = "这把刀很快。",
        options = listOf(
            "Pisau ini sangat tajam.",
            "Kebetulan aku juga ingin pergi membeli buku.",
            "Ayah bekerja dari rumah.",
            "Aku sudah makan sarapan."
        )
    ),

    Exercise(
        id = "u96_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 热 死 了！",
        targetPinyin = "Jīntiān rè sǐ le!",
        targetTranslation = "Hari ini panas sekali!",
        correctAnswer = "Hari ini panas sekali!",
        illustrationRes = 0,
        audioToSpeak = "今天热死了！",
        options = listOf(
            "Hari ini panas sekali!",
            "Mereka berdua pergi membeli buku bersama.",
            "Pisau ini sangat tajam.",
            "Saat menggunakan pisau harus berhati-hati."
        )
    ),

    Exercise(
        id = "u96_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pisau ini sangat tajam.",
        targetHanzi = "这 把 刀 很 快。",
        targetPinyin = "Zhè bǎ dāo hěn kuài.",
        wordChips = listOf("很:hěn", "刀:dāo", "快。:kuài.", "这:Zhè", "把:bǎ"),
        correctAnswer = "这,把,刀,很,快。",
        illustrationRes = 0,
        audioToSpeak = "这把刀很快。"
    ),

    Exercise(
        id = "u96_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini panas sekali!",
        targetHanzi = "今天 热 死 了！",
        targetPinyin = "Jīntiān rè sǐ le!",
        wordChips = listOf("了！:le!", "今天:Jīntiān", "死:sǐ", "热:rè"),
        correctAnswer = "今天,热,死,了！",
        audioToSpeak = "今天热死了！"
    )
)

val bab96Stage7Part2Exercises = listOf(
    Exercise(
        id = "u96_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "死",
        targetPinyin = "sǐ",
        targetTranslation = "Mati / sangat (ekstrem)",
        correctAnswer = "Mati / sangat (ekstrem)",
        audioToSpeak = "死",
        pictureOptions = listOf(
            PictureOption("u96_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u96_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u96_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u96_s7_p2_opt1_1", "Mati / sangat (ekstrem)", "", R.drawable.art_trans_car, true)
        )
    ),

    Exercise(
        id = "u96_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刀",
        targetPinyin = "dāo",
        targetTranslation = "Pisau / benda tajam",
        correctAnswer = "Pisau / benda tajam",
        audioToSpeak = "刀",
        pictureOptions = listOf(
            PictureOption("u96_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u96_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u96_s7_p2_q2_pc1_opt3", "Pisau / benda tajam", "", R.drawable.art_time_clock, true),
            PictureOption("u96_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u96_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u96_s7_p2_m2_1", "刀", "dāo", "Pisau / benda tajam"),
            MatchPairItem("u96_s7_p2_m2_2", "死", "sǐ", "Mati / sangat (ekstrem)")
        )
    ),

    Exercise(
        id = "u96_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mati / sangat (ekstrem)",
        sentenceWithBlank = "死 (________)",
        targetHanzi = "死",
        targetPinyin = "sǐ",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i", "a", "e", "o", "u", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "死"
    ),

    Exercise(
        id = "u96_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "用 刀 的 时候 要 小心。",
        targetPinyin = "Yòng dāo de shíhou yào xiǎoxīn.",
        targetTranslation = "Saat menggunakan pisau harus berhati-hati.",
        correctAnswer = "Saat menggunakan pisau harus berhati-hati.",
        audioToSpeak = "用刀的时候要小心。",
        options = listOf(
            "Saat menggunakan pisau harus berhati-hati.",
            "Ayah bekerja dari rumah.",
            "Aku sudah makan sarapan.",
            "Di atas meja hanya tersisa satu buah apel."
        )
    ),

    Exercise(
        id = "u96_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那棵 小 花 已经 死 了。",
        targetPinyin = "Nàkē xiǎo huā yǐjīng sǐ le.",
        targetTranslation = "Bunga kecil itu sudah mati.",
        correctAnswer = "Bunga kecil itu sudah mati.",
        illustrationRes = 0,
        audioToSpeak = "那棵小花已经死了。",
        options = listOf(
            "Bunga kecil itu sudah mati.",
            "Pisau ini sangat tajam.",
            "Hari ini panas sekali!",
            "Saat menggunakan pisau harus berhati-hati."
        )
    ),

    Exercise(
        id = "u96_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menggunakan pisau harus berhati-hati.",
        targetHanzi = "用 刀 的 时候 要 小心。",
        targetPinyin = "Yòng dāo de shíhou yào xiǎoxīn.",
        wordChips = listOf("用:Yòng", "小心。:xiǎoxīn.", "刀:dāo", "的:de", "要:yào", "时候:shíhou"),
        correctAnswer = "用,刀,的,时候,要,小心。",
        illustrationRes = 0,
        audioToSpeak = "用刀的时候要小心。"
    ),

    Exercise(
        id = "u96_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bunga kecil itu sudah mati.",
        targetHanzi = "那棵 小 花 已经 死 了。",
        targetPinyin = "Nàkē xiǎo huā yǐjīng sǐ le.",
        wordChips = listOf("那棵:Nàkē", "已经:yǐjīng", "花:huā", "小:xiǎo", "了。:le.", "死:sǐ"),
        correctAnswer = "那棵,小,花,已经,死,了。",
        audioToSpeak = "那棵小花已经死了。"
    )
)
