package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage6Part1Exercises = listOf(
    Exercise(
        id = "u134_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座城市历史悠久。",
        targetPinyin = "Zhèzuò chéngshì lìshǐ yōujiǔ.",
        targetTranslation = "Kota ini memiliki sejarah yang panjang.",
        dialogueSpeakerText = "妈妈非常擅长做饭。",
        dialogueSpeakerPinyin = "Māma fēicháng shàncháng zuòfàn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("历史:lìshǐ", "城市:chéngshì", "悠久。:yōujiǔ.", "这座:Zhèzuò"),
        correctAnswer = "这座,城市,历史,悠久。",
        audioToSpeak = "这座城市历史悠久。"
    ),
    Exercise(
        id = "u134_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈非常擅长做饭。",
        targetPinyin = "Māma fēicháng shàncháng zuòfàn.",
        targetTranslation = "Ibu sangat mahir memasak.",
        dialogueSpeakerText = "这座城市历史悠久。",
        dialogueSpeakerPinyin = "Zhèzuò chéngshì lìshǐ yōujiǔ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "妈妈:Māma", "做饭。:zuòfàn.", "擅长:shàncháng"),
        correctAnswer = "妈妈,非常,擅长,做饭。",
        audioToSpeak = "妈妈非常擅长做饭。"
    ),
    Exercise(
        id = "u134_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座城市历史悠久。",
        targetPinyin = "Zhèzuò chéngshì lìshǐ yōujiǔ.",
        targetTranslation = "Kota ini memiliki sejarah yang panjang.",
        sentenceWithBlank = "____ 城市 历史 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "悠久。:yōujiǔ.", "历史:lìshǐ", "城市:chéngshì"),
        correctAnswer = "这座,悠久。",
        audioToSpeak = "这座城市历史悠久。"
    ),
    Exercise(
        id = "u134_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈非常擅长做饭。",
        targetPinyin = "Māma fēicháng shàncháng zuòfàn.",
        targetTranslation = "Ibu sangat mahir memasak.",
        sentenceWithBlank = "____ 非常 擅长 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "做饭。:zuòfàn.", "非常:fēicháng", "擅长:shàncháng"),
        correctAnswer = "妈妈,做饭。",
        audioToSpeak = "妈妈非常擅长做饭。"
    ),
    Exercise(
        id = "u134_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近年来",
        targetPinyin = "jìnnián lái",
        targetTranslation = "dalam beberapa tahun terakh.",
        correctAnswer = "dalam beberapa tahun terakh.",
        audioToSpeak = "近年来",
        pictureOptions = listOf(
            PictureOption("u134_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u134_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u134_s6_p1_opt1_1", "dalam beberapa tahun terakh.", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u134_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悠久",
        targetPinyin = "yōujiǔ",
        targetTranslation = "bersejarah panjang, kuno",
        correctAnswer = "bersejarah panjang, kuno",
        audioToSpeak = "悠久",
        pictureOptions = listOf(
            PictureOption("u134_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u134_s6_p1_opt2_1", "bersejarah panjang, kuno", "", R.drawable.art_body_height, true),
            PictureOption("u134_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u134_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "擅长",
        targetPinyin = "shàncháng",
        targetTranslation = "mahir, ahli dalam",
        correctAnswer = "mahir, ahli dalam",
        audioToSpeak = "擅长",
        pictureOptions = listOf(
            PictureOption("u134_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s6_p1_q3_pc1_opt4", "mahir, ahli dalam", "", R.drawable.art_body_height, true),
            PictureOption("u134_s6_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u134_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u134_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s6_p1_m3_1", "近年来", "jìnnián lái", "dalam beberapa tahun terakh."),
            MatchPairItem("u134_s6_p1_m3_2", "悠久", "yōujiǔ", "bersejarah panjang, kuno"),
            MatchPairItem("u134_s6_p1_m3_3", "擅长", "shàncháng", "mahir, ahli dalam")
        )
    ),

    Exercise(
        id = "u134_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam beberapa tahun terakh.",
        sentenceWithBlank = "近年来 (________)",
        targetHanzi = "近年来",
        targetPinyin = "jìnnián lái",
        correctAnswer = "jinnianlai",
        keyboardKeys = listOf("j", "i", "n", "a", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近年来"
    ),

    Exercise(
        id = "u134_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersejarah panjang, kuno",
        sentenceWithBlank = "悠久 (________)",
        targetHanzi = "悠久",
        targetPinyin = "yōujiǔ",
        correctAnswer = "youjiu",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "悠久"
    ),

    Exercise(
        id = "u134_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 历史 悠久。",
        targetPinyin = "Zhèzuò chéngshì lìshǐ yōujiǔ.",
        targetTranslation = "Kota ini memiliki sejarah yang panjang.",
        correctAnswer = "Kota ini memiliki sejarah yang panjang.",
        audioToSpeak = "这座城市历史悠久。",
        options = listOf(
            "Kota ini memiliki sejarah yang panjang.",
            "Ini lagu era tahun delapan puluhan.",
            "Generasi muda sangat mahir menggunakan internet.",
            "Kakek sering bercerita tentang masa lalu di era itu."
        )
    ),

    Exercise(
        id = "u134_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 非常 擅长 做饭。",
        targetPinyin = "Māma fēicháng shàncháng zuòfàn.",
        targetTranslation = "Ibu sangat mahir memasak.",
        correctAnswer = "Ibu sangat mahir memasak.",
        illustrationRes = 0,
        audioToSpeak = "妈妈非常擅长做饭。",
        options = listOf(
            "Ibu sangat mahir memasak.",
            "Kota ini memiliki sejarah yang panjang.",
            "Beberapa tahun terakhir, perubahan di sini sangat besar.",
            "Kakak laki-laki mahir bermain gitar dan suka bernyanyi."
        )
    ),

    Exercise(
        id = "u134_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini memiliki sejarah yang panjang.",
        targetHanzi = "这座 城市 历史 悠久。",
        targetPinyin = "Zhèzuò chéngshì lìshǐ yōujiǔ.",
        wordChips = listOf("历史:lìshǐ", "城市:chéngshì", "悠久。:yōujiǔ.", "这座:Zhèzuò"),
        correctAnswer = "这座,城市,历史,悠久。",
        illustrationRes = 0,
        audioToSpeak = "这座城市历史悠久。"
    ),

    Exercise(
        id = "u134_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu sangat mahir memasak.",
        targetHanzi = "妈妈 非常 擅长 做饭。",
        targetPinyin = "Māma fēicháng shàncháng zuòfàn.",
        wordChips = listOf("非常:fēicháng", "妈妈:Māma", "做饭。:zuòfàn.", "擅长:shàncháng"),
        correctAnswer = "妈妈,非常,擅长,做饭。",
        audioToSpeak = "妈妈非常擅长做饭。"
    )
)

val bab134Stage6Part2Exercises = listOf(
    Exercise(
        id = "u134_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悠久",
        targetPinyin = "yōujiǔ",
        targetTranslation = "bersejarah panjang, kuno",
        correctAnswer = "bersejarah panjang, kuno",
        audioToSpeak = "悠久",
        pictureOptions = listOf(
            PictureOption("u134_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s6_p2_opt1_1", "bersejarah panjang, kuno", "", R.drawable.art_body_height, true),
            PictureOption("u134_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u134_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "擅长",
        targetPinyin = "shàncháng",
        targetTranslation = "mahir, ahli dalam",
        correctAnswer = "mahir, ahli dalam",
        audioToSpeak = "擅长",
        pictureOptions = listOf(
            PictureOption("u134_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u134_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u134_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s6_p2_opt2_1", "mahir, ahli dalam", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u134_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近年来",
        targetPinyin = "jìnnián lái",
        targetTranslation = "dalam beberapa tahun terakh.",
        correctAnswer = "dalam beberapa tahun terakh.",
        audioToSpeak = "近年来",
        pictureOptions = listOf(
            PictureOption("u134_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u134_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s6_p2_q3_pc1_opt3", "dalam beberapa tahun terakh.", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u134_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s6_p2_m3_1", "近年来", "jìnnián lái", "dalam beberapa tahun terakh."),
            MatchPairItem("u134_s6_p2_m3_2", "悠久", "yōujiǔ", "bersejarah panjang, kuno"),
            MatchPairItem("u134_s6_p2_m3_3", "擅长", "shàncháng", "mahir, ahli dalam")
        )
    ),

    Exercise(
        id = "u134_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersejarah panjang, kuno",
        sentenceWithBlank = "悠久 (________)",
        targetHanzi = "悠久",
        targetPinyin = "yōujiǔ",
        correctAnswer = "youjiu",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "悠久"
    ),

    Exercise(
        id = "u134_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mahir, ahli dalam",
        sentenceWithBlank = "擅长 (________)",
        targetHanzi = "擅长",
        targetPinyin = "shàncháng",
        correctAnswer = "shanchang",
        keyboardKeys = listOf("s", "h", "a", "n", "c", "g", "e", "i", "o", "u", "t", "l"),
        audioToSpeak = "擅长"
    ),

    Exercise(
        id = "u134_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近年来， 这里的 变化 真的 非常 大。",
        targetPinyin = "Jìnniánlái, zhèlǐde biànhuà zhēnde fēicháng dà.",
        targetTranslation = "Beberapa tahun terakhir, perubahan di sini sangat besar.",
        correctAnswer = "Beberapa tahun terakhir, perubahan di sini sangat besar.",
        audioToSpeak = "近年来，这里的变化真的非常大。",
        options = listOf(
            "Beberapa tahun terakhir, perubahan di sini sangat besar.",
            "Generasi muda sangat mahir menggunakan internet.",
            "Kakek sering bercerita tentang masa lalu di era itu.",
            "Kehidupan masyarakat biasa makin lama makin baik."
        )
    ),

    Exercise(
        id = "u134_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 擅长弹 吉他， 也 喜欢 唱歌。",
        targetPinyin = "Gēge shànchángtán jítā, yě xǐhuan chànggē.",
        targetTranslation = "Kakak laki-laki mahir bermain gitar dan suka bernyanyi.",
        correctAnswer = "Kakak laki-laki mahir bermain gitar dan suka bernyanyi.",
        illustrationRes = 0,
        audioToSpeak = "哥哥擅长弹吉他，也喜欢唱歌。",
        options = listOf(
            "Kakak laki-laki mahir bermain gitar dan suka bernyanyi.",
            "Ibu sangat mahir memasak.",
            "Beberapa tahun terakhir, perubahan di sini sangat besar.",
            "Nenek sedang menyiram bunga."
        )
    ),

    Exercise(
        id = "u134_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun terakhir, perubahan di sini sangat besar.",
        targetHanzi = "近年来， 这里的 变化 真的 非常 大。",
        targetPinyin = "Jìnniánlái, zhèlǐde biànhuà zhēnde fēicháng dà.",
        wordChips = listOf("真的:zhēnde", "这里的:zhèlǐde", "非常:fēicháng", "大。:dà.", "变化:biànhuà", "近年来，:Jìnniánlái,"),
        correctAnswer = "近年来，,这里的,变化,真的,非常,大。",
        illustrationRes = 0,
        audioToSpeak = "近年来，这里的变化真的非常大。"
    ),

    Exercise(
        id = "u134_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki mahir bermain gitar dan suka bernyanyi.",
        targetHanzi = "哥哥 擅长弹 吉他， 也 喜欢 唱歌。",
        targetPinyin = "Gēge shànchángtán jítā, yě xǐhuan chànggē.",
        wordChips = listOf("吉他，:jítā,", "唱歌。:chànggē.", "擅长弹:shànchángtán", "喜欢:xǐhuan", "也:yě", "哥哥:Gēge"),
        correctAnswer = "哥哥,擅长弹,吉他，,也,喜欢,唱歌。",
        audioToSpeak = "哥哥擅长弹吉他，也喜欢唱歌。"
    )
)
