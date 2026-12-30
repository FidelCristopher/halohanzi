package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage4Part1Exercises = listOf(
    Exercise(
        id = "u89_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你房间太乱了。",
        targetPinyin = "Nǐ fángjiān tài luàn le.",
        targetTranslation = "Kamarmu terlalu berantakan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("房间:fángjiān", "乱:luàn", "你:Nǐ", "了。:le.", "太:tài"),
        correctAnswer = "你,房间,太,乱,了。",
        audioToSpeak = "你房间太乱了。"
    ),
    Exercise(
        id = "u89_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在收拾行李。",
        targetPinyin = "Wǒ zài shōushi xíngli.",
        targetTranslation = "Saya sedang mengemas koper.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "我:Wǒ", "收拾:shōushi", "行李。:xíngli."),
        correctAnswer = "我,在,收拾,行李。",
        audioToSpeak = "我在收拾行李。"
    ),
    Exercise(
        id = "u89_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你房间太乱了。",
        targetPinyin = "Nǐ fángjiān tài luàn le.",
        targetTranslation = "Kamarmu terlalu berantakan.",
        sentenceWithBlank = "____ 房间 太 乱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了。:le.", "房间:fángjiān", "乱:luàn"),
        correctAnswer = "你,了。",
        audioToSpeak = "你房间太乱了。"
    ),
    Exercise(
        id = "u89_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在收拾行李。",
        targetPinyin = "Wǒ zài shōushi xíngli.",
        targetTranslation = "Saya sedang mengemas koper.",
        sentenceWithBlank = "____ 在 收拾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "行李。:xíngli.", "在:zài", "收拾:shōushi"),
        correctAnswer = "我,行李。",
        audioToSpeak = "我在收拾行李。"
    ),
    Exercise(
        id = "u89_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乱",
        targetPinyin = "luàn",
        targetTranslation = "Berantakan",
        correctAnswer = "Berantakan",
        audioToSpeak = "乱",
        pictureOptions = listOf(
            PictureOption("u89_s4_p1_opt1_1", "Berantakan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u89_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u89_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u89_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u89_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收拾",
        targetPinyin = "shōushi",
        targetTranslation = "Merapikan / mengemas",
        correctAnswer = "Merapikan / mengemas",
        audioToSpeak = "收拾",
        pictureOptions = listOf(
            PictureOption("u89_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u89_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u89_s4_p1_opt2_1", "Merapikan / mengemas", "", R.drawable.art_yuan_currency, true),
            PictureOption("u89_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u89_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整理",
        targetPinyin = "zhěnglǐ",
        targetTranslation = "Menata / merapikan",
        correctAnswer = "Menata / merapikan",
        audioToSpeak = "整理",
        pictureOptions = listOf(
            PictureOption("u89_s4_p1_q3_pc1_opt2", "Menata / merapikan", "", R.drawable.art_edu_study, true),
            PictureOption("u89_s4_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u89_s4_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u89_s4_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u89_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s4_p1_m3_1", "乱", "luàn", "Berantakan"),
            MatchPairItem("u89_s4_p1_m3_2", "收拾", "shōushi", "Merapikan / mengemas"),
            MatchPairItem("u89_s4_p1_m3_3", "整理", "zhěnglǐ", "Menata / merapikan")
        )
    ),

    Exercise(
        id = "u89_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berantakan",
        sentenceWithBlank = "乱 (________)",
        targetHanzi = "乱",
        targetPinyin = "luàn",
        correctAnswer = "luan",
        keyboardKeys = listOf("l", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "m"),
        audioToSpeak = "乱"
    ),

    Exercise(
        id = "u89_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merapikan / mengemas",
        sentenceWithBlank = "收拾 (________)",
        targetHanzi = "收拾",
        targetPinyin = "shōushi",
        correctAnswer = "shoushi",
        keyboardKeys = listOf("s", "h", "o", "u", "i", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "收拾"
    ),

    Exercise(
        id = "u89_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 房间 太 乱 了。",
        targetPinyin = "Nǐ fángjiān tài luàn le.",
        targetTranslation = "Kamarmu terlalu berantakan.",
        correctAnswer = "Kamarmu terlalu berantakan.",
        audioToSpeak = "你房间太乱了。",
        options = listOf(
            "Kamarmu terlalu berantakan.",
            "Di dalam kotak ada apa?",
            "Tolong beri saya sebuah kantong.",
            "Saya menaruh kunci di atas meja."
        )
    ),

    Exercise(
        id = "u89_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 收拾 行李。",
        targetPinyin = "Wǒ zài shōushi xíngli.",
        targetTranslation = "Saya sedang mengemas koper.",
        correctAnswer = "Saya sedang mengemas koper.",
        illustrationRes = 0,
        audioToSpeak = "我在收拾行李。",
        options = listOf(
            "Saya sedang mengemas koper.",
            "Setelah makan mari kita merapikan meja bersama.",
            "Tolong lap mejanya sampai bersih.",
            "Jangan buang sampah sembarangan."
        )
    ),

    Exercise(
        id = "u89_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamarmu terlalu berantakan.",
        targetHanzi = "你 房间 太 乱 了。",
        targetPinyin = "Nǐ fángjiān tài luàn le.",
        wordChips = listOf("房间:fángjiān", "乱:luàn", "你:Nǐ", "了。:le.", "太:tài"),
        correctAnswer = "你,房间,太,乱,了。",
        illustrationRes = 0,
        audioToSpeak = "你房间太乱了。"
    ),

    Exercise(
        id = "u89_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sedang mengemas koper.",
        targetHanzi = "我 在 收拾 行李。",
        targetPinyin = "Wǒ zài shōushi xíngli.",
        wordChips = listOf("在:zài", "我:Wǒ", "收拾:shōushi", "行李。:xíngli."),
        correctAnswer = "我,在,收拾,行李。",
        audioToSpeak = "我在收拾行李。"
    )
)

val bab89Stage4Part2Exercises = listOf(
    Exercise(
        id = "u89_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收拾",
        targetPinyin = "shōushi",
        targetTranslation = "Merapikan / mengemas",
        correctAnswer = "Merapikan / mengemas",
        audioToSpeak = "收拾",
        pictureOptions = listOf(
            PictureOption("u89_s4_p2_opt1_1", "Merapikan / mengemas", "", R.drawable.art_yuan_currency, true),
            PictureOption("u89_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u89_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "整理",
        targetPinyin = "zhěnglǐ",
        targetTranslation = "Menata / merapikan",
        correctAnswer = "Menata / merapikan",
        audioToSpeak = "整理",
        pictureOptions = listOf(
            PictureOption("u89_s4_p2_opt2_1", "Menata / merapikan", "", R.drawable.art_edu_study, true),
            PictureOption("u89_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u89_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u89_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u89_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乱",
        targetPinyin = "luàn",
        targetTranslation = "Berantakan",
        correctAnswer = "Berantakan",
        audioToSpeak = "乱",
        pictureOptions = listOf(
            PictureOption("u89_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u89_s4_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u89_s4_p2_q3_pc1_opt2", "Berantakan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u89_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u89_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s4_p2_m3_1", "乱", "luàn", "Berantakan"),
            MatchPairItem("u89_s4_p2_m3_2", "收拾", "shōushi", "Merapikan / mengemas"),
            MatchPairItem("u89_s4_p2_m3_3", "整理", "zhěnglǐ", "Menata / merapikan")
        )
    ),

    Exercise(
        id = "u89_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merapikan / mengemas",
        sentenceWithBlank = "收拾 (________)",
        targetHanzi = "收拾",
        targetPinyin = "shōushi",
        correctAnswer = "shoushi",
        keyboardKeys = listOf("s", "h", "o", "u", "i", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "收拾"
    ),

    Exercise(
        id = "u89_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menata / merapikan",
        sentenceWithBlank = "整理 (________)",
        targetHanzi = "整理",
        targetPinyin = "zhěnglǐ",
        correctAnswer = "zhengli",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "l", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "整理"
    ),

    Exercise(
        id = "u89_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 整理 这些 书。",
        targetPinyin = "Qǐng bāng wǒ zhěnglǐ zhèxiē shū.",
        targetTranslation = "Tolong bantu saya menata buku-buku ini.",
        correctAnswer = "Tolong bantu saya menata buku-buku ini.",
        audioToSpeak = "请帮我整理这些书。",
        options = listOf(
            "Tolong bantu saya menata buku-buku ini.",
            "Tolong beri saya sebuah kantong.",
            "Saya menaruh kunci di atas meja.",
            "Kamarmu terlalu berantakan."
        )
    ),

    Exercise(
        id = "u89_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃完 饭 我们 一起 收拾 桌子。",
        targetPinyin = "Chīwán fàn wǒmen yìqǐ shōushi zhuōzi.",
        targetTranslation = "Setelah makan mari kita merapikan meja bersama.",
        correctAnswer = "Setelah makan mari kita merapikan meja bersama.",
        illustrationRes = 0,
        audioToSpeak = "吃完饭我们一起收拾桌子。",
        options = listOf(
            "Setelah makan mari kita merapikan meja bersama.",
            "Tolong lap mejanya sampai bersih.",
            "Jangan buang sampah sembarangan.",
            "Tolong masukkan sampah ke dalam tong."
        )
    ),

    Exercise(
        id = "u89_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya menata buku-buku ini.",
        targetHanzi = "请 帮 我 整理 这些 书。",
        targetPinyin = "Qǐng bāng wǒ zhěnglǐ zhèxiē shū.",
        wordChips = listOf("这些:zhèxiē", "整理:zhěnglǐ", "我:wǒ", "帮:bāng", "请:Qǐng", "书。:shū."),
        correctAnswer = "请,帮,我,整理,这些,书。",
        illustrationRes = 0,
        audioToSpeak = "请帮我整理这些书。"
    ),

    Exercise(
        id = "u89_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah makan mari kita merapikan meja bersama.",
        targetHanzi = "吃完 饭 我们 一起 收拾 桌子。",
        targetPinyin = "Chīwán fàn wǒmen yìqǐ shōushi zhuōzi.",
        wordChips = listOf("收拾:shōushi", "我们:wǒmen", "吃完:Chīwán", "桌子。:zhuōzi.", "饭:fàn", "一起:yìqǐ"),
        correctAnswer = "吃完,饭,我们,一起,收拾,桌子。",
        audioToSpeak = "吃完饭我们一起收拾桌子。"
    )
)
