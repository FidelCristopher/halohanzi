package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage1Part1Exercises = listOf(
    Exercise(
        id = "u106_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哎，你看！",
        targetPinyin = "Āi, nǐ kàn!",
        targetTranslation = "Hei, coba lihat!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看！:kàn!", "你:nǐ", "哎，:Āi,"),
        correctAnswer = "哎，,你,看！",
        audioToSpeak = "哎，你看！"
    ),
    Exercise(
        id = "u106_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哎呀，下雨了！",
        targetPinyin = "Āiyā, xià yǔ le!",
        targetTranslation = "Ya ampun, hujan turun!",
        dialogueSpeakerText = "今天天气怎么样？",
        dialogueSpeakerPinyin = "Jīntiān tiānqì zěnmeyàng?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了！:le!", "下:xià", "哎呀，:Āiyā,", "雨:yǔ"),
        correctAnswer = "哎呀，,下,雨,了！",
        audioToSpeak = "哎呀，下雨了！"
    ),
    Exercise(
        id = "u106_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哎，你看！",
        targetPinyin = "Āi, nǐ kàn!",
        targetTranslation = "Hei, coba lihat!",
        sentenceWithBlank = "____ 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哎，:Āi,", "看！:kàn!", "你:nǐ", "了！:le!"),
        correctAnswer = "哎，,看！",
        audioToSpeak = "哎，你看！"
    ),
    Exercise(
        id = "u106_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哎呀，下雨了！",
        targetPinyin = "Āiyā, xià yǔ le!",
        targetTranslation = "Ya ampun, hujan turun!",
        sentenceWithBlank = "____ 下 雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哎呀，:Āiyā,", "了！:le!", "下:xià", "雨:yǔ"),
        correctAnswer = "哎呀，,了！",
        audioToSpeak = "哎呀，下雨了！"
    ),
    Exercise(
        id = "u106_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哎",
        targetPinyin = "āi",
        targetTranslation = "Hei / oh",
        correctAnswer = "Hei / oh",
        audioToSpeak = "哎",
        pictureOptions = listOf(
            PictureOption("u106_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u106_s1_p1_opt1_1", "Hei / oh", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u106_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u106_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哎呀",
        targetPinyin = "āiyā",
        targetTranslation = "Ya ampun / ah",
        correctAnswer = "Ya ampun / ah",
        audioToSpeak = "哎呀",
        pictureOptions = listOf(
            PictureOption("u106_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u106_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u106_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u106_s1_p1_opt2_1", "Ya ampun / ah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u106_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唉",
        targetPinyin = "ài",
        targetTranslation = "Aduh / sayangnya",
        correctAnswer = "Aduh / sayangnya",
        audioToSpeak = "唉",
        pictureOptions = listOf(
            PictureOption("u106_s1_p1_q3_pc1_opt2", "Aduh / sayangnya", "", R.drawable.art_expr_sigh, true),
            PictureOption("u106_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u106_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s1_p1_m3_1", "哎", "āi", "Hei / oh"),
            MatchPairItem("u106_s1_p1_m3_2", "哎呀", "āiyā", "Ya ampun / ah"),
            MatchPairItem("u106_s1_p1_m3_3", "唉", "ài", "Aduh / sayangnya")
        )
    ),

    Exercise(
        id = "u106_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hei / oh",
        sentenceWithBlank = "哎 (________)",
        targetHanzi = "哎",
        targetPinyin = "āi",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "哎"
    ),

    Exercise(
        id = "u106_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ya ampun / ah",
        sentenceWithBlank = "哎呀 (________)",
        targetHanzi = "哎呀",
        targetPinyin = "āiyā",
        correctAnswer = "aiya",
        keyboardKeys = listOf("a", "i", "y", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "哎呀"
    ),

    Exercise(
        id = "u106_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哎， 你 看！",
        targetPinyin = "Āi, nǐ kàn!",
        targetTranslation = "Hei, coba lihat!",
        correctAnswer = "Hei, coba lihat!",
        audioToSpeak = "哎，你看！",
        options = listOf(
            "Hei, coba lihat!",
            "Oh, aku mengerti.",
            "Wah, kucing ini lucu sekali!",
            "Ha, yang kamu katakan sungguh lucu!"
        )
    ),

    Exercise(
        id = "u106_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哎呀， 下 雨 了！",
        targetPinyin = "Āiyā, xià yǔ le!",
        targetTranslation = "Ya ampun, hujan turun!",
        correctAnswer = "Ya ampun, hujan turun!",
        illustrationRes = 0,
        audioToSpeak = "哎呀，下雨了！",
        options = listOf(
            "Ya ampun, hujan turun!",
            "Ha, yang kamu katakan sungguh lucu!",
            "Oh, ternyata dia kakak laki-lakimu.",
            "Kami sedang berbincang."
        )
    ),

    Exercise(
        id = "u106_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hei, coba lihat!",
        targetHanzi = "哎， 你 看！",
        targetPinyin = "Āi, nǐ kàn!",
        wordChips = listOf("看！:kàn!", "你:nǐ", "哎，:Āi,"),
        correctAnswer = "哎，,你,看！",
        illustrationRes = 0,
        audioToSpeak = "哎，你看！"
    ),

    Exercise(
        id = "u106_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ya ampun, hujan turun!",
        targetHanzi = "哎呀， 下 雨 了！",
        targetPinyin = "Āiyā, xià yǔ le!",
        wordChips = listOf("了！:le!", "下:xià", "哎呀，:Āiyā,", "雨:yǔ"),
        correctAnswer = "哎呀，,下,雨,了！",
        audioToSpeak = "哎呀，下雨了！"
    )
)

val bab106Stage1Part2Exercises = listOf(
    Exercise(
        id = "u106_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哎呀",
        targetPinyin = "āiyā",
        targetTranslation = "Ya ampun / ah",
        correctAnswer = "Ya ampun / ah",
        audioToSpeak = "哎呀",
        pictureOptions = listOf(
            PictureOption("u106_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u106_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u106_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u106_s1_p2_opt1_1", "Ya ampun / ah", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u106_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "唉",
        targetPinyin = "ài",
        targetTranslation = "Aduh / sayangnya",
        correctAnswer = "Aduh / sayangnya",
        audioToSpeak = "唉",
        pictureOptions = listOf(
            PictureOption("u106_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u106_s1_p2_opt2_1", "Aduh / sayangnya", "", R.drawable.art_expr_sigh, true),
            PictureOption("u106_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u106_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u106_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哎",
        targetPinyin = "āi",
        targetTranslation = "Hei / oh",
        correctAnswer = "Hei / oh",
        audioToSpeak = "哎",
        pictureOptions = listOf(
            PictureOption("u106_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u106_s1_p2_q3_pc1_opt4", "Hei / oh", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u106_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s1_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u106_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s1_p2_m3_1", "哎", "āi", "Hei / oh"),
            MatchPairItem("u106_s1_p2_m3_2", "哎呀", "āiyā", "Ya ampun / ah"),
            MatchPairItem("u106_s1_p2_m3_3", "唉", "ài", "Aduh / sayangnya")
        )
    ),

    Exercise(
        id = "u106_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ya ampun / ah",
        sentenceWithBlank = "哎呀 (________)",
        targetHanzi = "哎呀",
        targetPinyin = "āiyā",
        correctAnswer = "aiya",
        keyboardKeys = listOf("a", "i", "y", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "哎呀"
    ),

    Exercise(
        id = "u106_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aduh / sayangnya",
        sentenceWithBlank = "唉 (________)",
        targetHanzi = "唉",
        targetPinyin = "ài",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "唉"
    ),

    Exercise(
        id = "u106_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "唉， 今天 真 累 啊！",
        targetPinyin = "Ài, jīntiān zhēn lèi a!",
        targetTranslation = "Aduh, hari ini benar-benar lelah!",
        correctAnswer = "Aduh, hari ini benar-benar lelah!",
        audioToSpeak = "唉，今天真累啊！",
        options = listOf(
            "Aduh, hari ini benar-benar lelah!",
            "Wah, kucing ini lucu sekali!",
            "Ha, yang kamu katakan sungguh lucu!",
            "Oh, ternyata dia kakak laki-lakimu."
        )
    ),

    Exercise(
        id = "u106_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哎呀， 我 忘 带 书 了！",
        targetPinyin = "Āiyā, wǒ wàng dài shū le!",
        targetTranslation = "Ya ampun, aku lupa membawa buku!",
        correctAnswer = "Ya ampun, aku lupa membawa buku!",
        illustrationRes = 0,
        audioToSpeak = "哎呀，我忘带书了！",
        options = listOf(
            "Ya ampun, aku lupa membawa buku!",
            "Oh, ternyata dia kakak laki-lakimu.",
            "Kami sedang berbincang.",
            "Nada bicaranya sangat baik."
        )
    ),

    Exercise(
        id = "u106_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aduh, hari ini benar-benar lelah!",
        targetHanzi = "唉， 今天 真 累 啊！",
        targetPinyin = "Ài, jīntiān zhēn lèi a!",
        wordChips = listOf("啊！:a!", "今天:jīntiān", "累:lèi", "真:zhēn", "唉，:Ài,"),
        correctAnswer = "唉，,今天,真,累,啊！",
        illustrationRes = 0,
        audioToSpeak = "唉，今天真累啊！"
    ),

    Exercise(
        id = "u106_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ya ampun, aku lupa membawa buku!",
        targetHanzi = "哎呀， 我 忘 带 书 了！",
        targetPinyin = "Āiyā, wǒ wàng dài shū le!",
        wordChips = listOf("书:shū", "带:dài", "忘:wàng", "我:wǒ", "了！:le!", "哎呀，:Āiyā,"),
        correctAnswer = "哎呀，,我,忘,带,书,了！",
        audioToSpeak = "哎呀，我忘带书了！"
    )
)
