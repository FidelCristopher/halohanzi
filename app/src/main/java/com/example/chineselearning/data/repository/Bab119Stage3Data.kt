package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage3Part1Exercises = listOf(
    Exercise(
        id = "u119_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "米饭是我们的主食。",
        targetPinyin = "Mǐfàn shì wǒmende zhǔshí.",
        targetTranslation = "Nasi adalah makanan pokok kami.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("主食。:zhǔshí.", "是:shì", "米饭:Mǐfàn", "我们的:wǒmende"),
        correctAnswer = "米饭,是,我们的,主食。",
        audioToSpeak = "米饭是我们的主食。"
    ),
    Exercise(
        id = "u119_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要节约粮食。",
        targetPinyin = "Wǒmen yào jiéyuē liángshi.",
        targetTranslation = "Kita harus menghemat bahan pangan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("节约:jiéyuē", "要:yào", "粮食。:liángshi.", "我们:Wǒmen"),
        correctAnswer = "我们,要,节约,粮食。",
        audioToSpeak = "我们要节约粮食。"
    ),
    Exercise(
        id = "u119_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "米饭是我们的主食。",
        targetPinyin = "Mǐfàn shì wǒmende zhǔshí.",
        targetTranslation = "Nasi adalah makanan pokok kami.",
        sentenceWithBlank = "____ 是 我们的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("米饭:Mǐfàn", "主食。:zhǔshí.", "是:shì", "我们的:wǒmende"),
        correctAnswer = "米饭,主食。",
        audioToSpeak = "米饭是我们的主食。"
    ),
    Exercise(
        id = "u119_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要节约粮食。",
        targetPinyin = "Wǒmen yào jiéyuē liángshi.",
        targetTranslation = "Kita harus menghemat bahan pangan.",
        sentenceWithBlank = "____ 要 节约 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "粮食。:liángshi.", "节约:jiéyuē", "要:yào"),
        correctAnswer = "我们,粮食。",
        audioToSpeak = "我们要节约粮食。"
    ),
    Exercise(
        id = "u119_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主食",
        targetPinyin = "zhǔshí",
        targetTranslation = "Makanan pokok",
        correctAnswer = "Makanan pokok",
        audioToSpeak = "主食",
        pictureOptions = listOf(
            PictureOption("u119_s3_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u119_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s3_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s3_p1_opt1_1", "Makanan pokok", "", R.drawable.art_action_eat, true)
        )
    ),

    Exercise(
        id = "u119_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粮食",
        targetPinyin = "liángshi",
        targetTranslation = "Bahan pangan / biji-bijian",
        correctAnswer = "Bahan pangan / biji-bijian",
        audioToSpeak = "粮食",
        pictureOptions = listOf(
            PictureOption("u119_s3_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u119_s3_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s3_p1_opt2_1", "Bahan pangan / biji-bijian", "", R.drawable.art_food_rice, true),
            PictureOption("u119_s3_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u119_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盒饭",
        targetPinyin = "héfàn",
        targetTranslation = "Nasi kotak",
        correctAnswer = "Nasi kotak",
        audioToSpeak = "盒饭",
        pictureOptions = listOf(
            PictureOption("u119_s3_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s3_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u119_s3_p1_q3_pc1_opt2", "Nasi kotak", "", R.drawable.art_food_rice, true),
            PictureOption("u119_s3_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u119_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s3_p1_m3_1", "主食", "zhǔshí", "Makanan pokok"),
            MatchPairItem("u119_s3_p1_m3_2", "粮食", "liángshi", "Bahan pangan / biji-bijian"),
            MatchPairItem("u119_s3_p1_m3_3", "盒饭", "héfàn", "Nasi kotak")
        )
    ),

    Exercise(
        id = "u119_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makanan pokok",
        sentenceWithBlank = "主食 (________)",
        targetHanzi = "主食",
        targetPinyin = "zhǔshí",
        correctAnswer = "zhushi",
        keyboardKeys = listOf("z", "h", "u", "s", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "主食"
    ),

    Exercise(
        id = "u119_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahan pangan / biji-bijian",
        sentenceWithBlank = "粮食 (________)",
        targetHanzi = "粮食",
        targetPinyin = "liángshi",
        correctAnswer = "liangshi",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "s", "h", "e", "o", "u", "t", "m"),
        audioToSpeak = "粮食"
    ),

    Exercise(
        id = "u119_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "米饭 是 我们的 主食。",
        targetPinyin = "Mǐfàn shì wǒmende zhǔshí.",
        targetTranslation = "Nasi adalah makanan pokok kami.",
        correctAnswer = "Nasi adalah makanan pokok kami.",
        audioToSpeak = "米饭是我们的主食。",
        options = listOf(
            "Nasi adalah makanan pokok kami.",
            "Ikan masakan nenek rasanya sangat harum.",
            "Kita harus menghemat bahan pangan.",
            "Siang ini saya makan nasi kotak di kantor."
        )
    ),

    Exercise(
        id = "u119_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 节约 粮食。",
        targetPinyin = "Wǒmen yào jiéyuē liángshi.",
        targetTranslation = "Kita harus menghemat bahan pangan.",
        correctAnswer = "Kita harus menghemat bahan pangan.",
        illustrationRes = 0,
        audioToSpeak = "我们要节约粮食。",
        options = listOf(
            "Kita harus menghemat bahan pangan.",
            "Masakan ini sangat lezat.",
            "Selera setiap orang berbeda.",
            "Pola makan yang sehat sangat penting bagi tubuh."
        )
    ),

    Exercise(
        id = "u119_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nasi adalah makanan pokok kami.",
        targetHanzi = "米饭 是 我们的 主食。",
        targetPinyin = "Mǐfàn shì wǒmende zhǔshí.",
        wordChips = listOf("主食。:zhǔshí.", "是:shì", "米饭:Mǐfàn", "我们的:wǒmende"),
        correctAnswer = "米饭,是,我们的,主食。",
        illustrationRes = 0,
        audioToSpeak = "米饭是我们的主食。"
    ),

    Exercise(
        id = "u119_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghemat bahan pangan.",
        targetHanzi = "我们 要 节约 粮食。",
        targetPinyin = "Wǒmen yào jiéyuē liángshi.",
        wordChips = listOf("节约:jiéyuē", "要:yào", "粮食。:liángshi.", "我们:Wǒmen"),
        correctAnswer = "我们,要,节约,粮食。",
        audioToSpeak = "我们要节约粮食。"
    )
)

val bab119Stage3Part2Exercises = listOf(
    Exercise(
        id = "u119_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粮食",
        targetPinyin = "liángshi",
        targetTranslation = "Bahan pangan / biji-bijian",
        correctAnswer = "Bahan pangan / biji-bijian",
        audioToSpeak = "粮食",
        pictureOptions = listOf(
            PictureOption("u119_s3_p2_opt1_1", "Bahan pangan / biji-bijian", "", R.drawable.art_food_rice, true),
            PictureOption("u119_s3_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u119_s3_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u119_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u119_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盒饭",
        targetPinyin = "héfàn",
        targetTranslation = "Nasi kotak",
        correctAnswer = "Nasi kotak",
        audioToSpeak = "盒饭",
        pictureOptions = listOf(
            PictureOption("u119_s3_p2_opt2_1", "Nasi kotak", "", R.drawable.art_food_rice, true),
            PictureOption("u119_s3_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u119_s3_p2_opt2_2", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s3_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u119_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主食",
        targetPinyin = "zhǔshí",
        targetTranslation = "Makanan pokok",
        correctAnswer = "Makanan pokok",
        audioToSpeak = "主食",
        pictureOptions = listOf(
            PictureOption("u119_s3_p2_q3_pc1_opt2", "Makanan pokok", "", R.drawable.art_action_eat, true),
            PictureOption("u119_s3_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u119_s3_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u119_s3_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u119_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s3_p2_m3_1", "主食", "zhǔshí", "Makanan pokok"),
            MatchPairItem("u119_s3_p2_m3_2", "粮食", "liángshi", "Bahan pangan / biji-bijian"),
            MatchPairItem("u119_s3_p2_m3_3", "盒饭", "héfàn", "Nasi kotak")
        )
    ),

    Exercise(
        id = "u119_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bahan pangan / biji-bijian",
        sentenceWithBlank = "粮食 (________)",
        targetHanzi = "粮食",
        targetPinyin = "liángshi",
        correctAnswer = "liangshi",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "s", "h", "e", "o", "u", "t", "m"),
        audioToSpeak = "粮食"
    ),

    Exercise(
        id = "u119_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nasi kotak",
        sentenceWithBlank = "盒饭 (________)",
        targetHanzi = "盒饭",
        targetPinyin = "héfàn",
        correctAnswer = "hefan",
        keyboardKeys = listOf("h", "e", "f", "a", "n", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "盒饭"
    ),

    Exercise(
        id = "u119_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 我 在 公司 吃了 盒饭。",
        targetPinyin = "Zhōngwǔ wǒ zài gōngsī chīle héfàn.",
        targetTranslation = "Siang ini saya makan nasi kotak di kantor.",
        correctAnswer = "Siang ini saya makan nasi kotak di kantor.",
        audioToSpeak = "中午我在公司吃了盒饭。",
        options = listOf(
            "Siang ini saya makan nasi kotak di kantor.",
            "Nasi adalah makanan pokok kami.",
            "Kita harus menghemat bahan pangan.",
            "Orang utara suka makan mi sebagai makanan pokok."
        )
    ),

    Exercise(
        id = "u119_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "北方人 喜欢 吃 面条 当 主食。",
        targetPinyin = "Běifāngrén xǐhuan chī miàntiáo dāng zhǔshí.",
        targetTranslation = "Orang utara suka makan mi sebagai makanan pokok.",
        correctAnswer = "Orang utara suka makan mi sebagai makanan pokok.",
        illustrationRes = 0,
        audioToSpeak = "北方人喜欢吃面条当主食。",
        options = listOf(
            "Orang utara suka makan mi sebagai makanan pokok.",
            "Selera setiap orang berbeda.",
            "Pola makan yang sehat sangat penting bagi tubuh.",
            "Cita rasa restoran ini sangat cocok dengan saya."
        )
    ),

    Exercise(
        id = "u119_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siang ini saya makan nasi kotak di kantor.",
        targetHanzi = "中午 我 在 公司 吃了 盒饭。",
        targetPinyin = "Zhōngwǔ wǒ zài gōngsī chīle héfàn.",
        wordChips = listOf("中午:Zhōngwǔ", "公司:gōngsī", "吃了:chīle", "在:zài", "盒饭。:héfàn.", "我:wǒ"),
        correctAnswer = "中午,我,在,公司,吃了,盒饭。",
        illustrationRes = 0,
        audioToSpeak = "中午我在公司吃了盒饭。"
    ),

    Exercise(
        id = "u119_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang utara suka makan mi sebagai makanan pokok.",
        targetHanzi = "北方人 喜欢 吃 面条 当 主食。",
        targetPinyin = "Běifāngrén xǐhuan chī miàntiáo dāng zhǔshí.",
        wordChips = listOf("面条:miàntiáo", "当:dāng", "吃:chī", "喜欢:xǐhuan", "北方人:Běifāngrén", "主食。:zhǔshí."),
        correctAnswer = "北方人,喜欢,吃,面条,当,主食。",
        audioToSpeak = "北方人喜欢吃面条当主食。"
    )
)
