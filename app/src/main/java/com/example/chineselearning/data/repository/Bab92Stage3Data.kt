package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage3Part1Exercises = listOf(
    Exercise(
        id = "u92_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她会弹钢琴。",
        targetPinyin = "Tā huì tán gāngqín.",
        targetTranslation = "Dia bisa bermain piano.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("会:huì", "钢琴。:gāngqín.", "弹:tán", "她:Tā"),
        correctAnswer = "她,会,弹,钢琴。",
        audioToSpeak = "她会弹钢琴。"
    ),
    Exercise(
        id = "u92_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥拉着我。",
        targetPinyin = "Gēge lā zhe wǒ.",
        targetTranslation = "Kakak laki-laki menggandeng saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("着:zhe", "拉:lā", "我。:wǒ.", "哥哥:Gēge"),
        correctAnswer = "哥哥,拉,着,我。",
        audioToSpeak = "哥哥拉着我。"
    ),
    Exercise(
        id = "u92_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她会弹钢琴。",
        targetPinyin = "Tā huì tán gāngqín.",
        targetTranslation = "Dia bisa bermain piano.",
        sentenceWithBlank = "____ 会 弹 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "钢琴。:gāngqín.", "会:huì", "弹:tán"),
        correctAnswer = "她,钢琴。",
        audioToSpeak = "她会弹钢琴。"
    ),
    Exercise(
        id = "u92_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥拉着我。",
        targetPinyin = "Gēge lā zhe wǒ.",
        targetTranslation = "Kakak laki-laki menggandeng saya.",
        sentenceWithBlank = "____ 拉 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "我。:wǒ.", "着:zhe", "拉:lā"),
        correctAnswer = "哥哥,我。",
        audioToSpeak = "哥哥拉着我。"
    ),
    Exercise(
        id = "u92_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弹",
        targetPinyin = "tán",
        targetTranslation = "Memetik / bermain piano",
        correctAnswer = "Memetik / bermain piano",
        audioToSpeak = "弹",
        pictureOptions = listOf(
            PictureOption("u92_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u92_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u92_s3_p1_opt1_1", "Memetik / bermain piano", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u92_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u92_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拉",
        targetPinyin = "lā",
        targetTranslation = "Menarik / menggesek",
        correctAnswer = "Menarik / menggesek",
        audioToSpeak = "拉",
        pictureOptions = listOf(
            PictureOption("u92_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u92_s3_p1_opt2_1", "Menarik / menggesek", "", R.drawable.art_trans_go, true),
            PictureOption("u92_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u92_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u92_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抬",
        targetPinyin = "tái",
        targetTranslation = "Mengangkat bersama",
        correctAnswer = "Mengangkat bersama",
        audioToSpeak = "抬",
        pictureOptions = listOf(
            PictureOption("u92_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u92_s3_p1_q3_pc1_opt4", "Mengangkat bersama", "", R.drawable.art_pos_up, true),
            PictureOption("u92_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u92_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u92_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s3_p1_m3_1", "弹", "tán", "Memetik / bermain piano"),
            MatchPairItem("u92_s3_p1_m3_2", "拉", "lā", "Menarik / menggesek"),
            MatchPairItem("u92_s3_p1_m3_3", "抬", "tái", "Mengangkat bersama")
        )
    ),

    Exercise(
        id = "u92_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memetik / bermain piano",
        sentenceWithBlank = "弹 (________)",
        targetHanzi = "弹",
        targetPinyin = "tán",
        correctAnswer = "tan",
        keyboardKeys = listOf("t", "a", "n", "e", "i", "o", "u", "g", "h", "s", "l", "m"),
        audioToSpeak = "弹"
    ),

    Exercise(
        id = "u92_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menarik / menggesek",
        sentenceWithBlank = "拉 (________)",
        targetHanzi = "拉",
        targetPinyin = "lā",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "拉"
    ),

    Exercise(
        id = "u92_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 会 弹 钢琴。",
        targetPinyin = "Tā huì tán gāngqín.",
        targetTranslation = "Dia bisa bermain piano.",
        correctAnswer = "Dia bisa bermain piano.",
        audioToSpeak = "她会弹钢琴。",
        options = listOf(
            "Dia bisa bermain piano.",
            "Apa pendapatmu tentang novel itu?",
            "Kakak laki-laki menggandeng saya.",
            "Mari kita bersama-sama mengangkat meja ini."
        )
    ),

    Exercise(
        id = "u92_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 拉 着 我。",
        targetPinyin = "Gēge lā zhe wǒ.",
        targetTranslation = "Kakak laki-laki menggandeng saya.",
        correctAnswer = "Kakak laki-laki menggandeng saya.",
        illustrationRes = 0,
        audioToSpeak = "哥哥拉着我。",
        options = listOf(
            "Kakak laki-laki menggandeng saya.",
            "Kakak laki-laki pergi bekerja paruh waktu di akhir pekan.",
            "Ayah setiap hari bekerja sangat keras.",
            "Semua orang sedang bekerja dengan sungguh-sungguh."
        )
    ),

    Exercise(
        id = "u92_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bisa bermain piano.",
        targetHanzi = "她 会 弹 钢琴。",
        targetPinyin = "Tā huì tán gāngqín.",
        wordChips = listOf("会:huì", "钢琴。:gāngqín.", "弹:tán", "她:Tā"),
        correctAnswer = "她,会,弹,钢琴。",
        illustrationRes = 0,
        audioToSpeak = "她会弹钢琴。"
    ),

    Exercise(
        id = "u92_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki menggandeng saya.",
        targetHanzi = "哥哥 拉 着 我。",
        targetPinyin = "Gēge lā zhe wǒ.",
        wordChips = listOf("着:zhe", "拉:lā", "我。:wǒ.", "哥哥:Gēge"),
        correctAnswer = "哥哥,拉,着,我。",
        audioToSpeak = "哥哥拉着我。"
    )
)

val bab92Stage3Part2Exercises = listOf(
    Exercise(
        id = "u92_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拉",
        targetPinyin = "lā",
        targetTranslation = "Menarik / menggesek",
        correctAnswer = "Menarik / menggesek",
        audioToSpeak = "拉",
        pictureOptions = listOf(
            PictureOption("u92_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u92_s3_p2_opt1_1", "Menarik / menggesek", "", R.drawable.art_trans_go, true),
            PictureOption("u92_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u92_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u92_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抬",
        targetPinyin = "tái",
        targetTranslation = "Mengangkat bersama",
        correctAnswer = "Mengangkat bersama",
        audioToSpeak = "抬",
        pictureOptions = listOf(
            PictureOption("u92_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u92_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u92_s3_p2_opt2_1", "Mengangkat bersama", "", R.drawable.art_pos_up, true),
            PictureOption("u92_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u92_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弹",
        targetPinyin = "tán",
        targetTranslation = "Memetik / bermain piano",
        correctAnswer = "Memetik / bermain piano",
        audioToSpeak = "弹",
        pictureOptions = listOf(
            PictureOption("u92_s3_p2_q3_pc1_opt4", "Memetik / bermain piano", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u92_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u92_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u92_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u92_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s3_p2_m3_1", "弹", "tán", "Memetik / bermain piano"),
            MatchPairItem("u92_s3_p2_m3_2", "拉", "lā", "Menarik / menggesek"),
            MatchPairItem("u92_s3_p2_m3_3", "抬", "tái", "Mengangkat bersama")
        )
    ),

    Exercise(
        id = "u92_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menarik / menggesek",
        sentenceWithBlank = "拉 (________)",
        targetHanzi = "拉",
        targetPinyin = "lā",
        correctAnswer = "la",
        keyboardKeys = listOf("l", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "拉"
    ),

    Exercise(
        id = "u92_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkat bersama",
        sentenceWithBlank = "抬 (________)",
        targetHanzi = "抬",
        targetPinyin = "tái",
        correctAnswer = "tai",
        keyboardKeys = listOf("t", "a", "i", "e", "o", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "抬"
    ),

    Exercise(
        id = "u92_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 一起 抬 这 张 桌子。",
        targetPinyin = "Wǒmen yìqǐ tái zhè zhāng zhuōzi.",
        targetTranslation = "Mari kita bersama-sama mengangkat meja ini.",
        correctAnswer = "Mari kita bersama-sama mengangkat meja ini.",
        audioToSpeak = "我们一起抬这张桌子。",
        options = listOf(
            "Mari kita bersama-sama mengangkat meja ini.",
            "Dia bisa bermain piano.",
            "Kakak laki-laki menggandeng saya.",
            "Tolong bantu saya menarik pintu hingga terbuka."
        )
    ),

    Exercise(
        id = "u92_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 帮 我 拉 开 门。",
        targetPinyin = "Qǐng bāng wǒ lā kāi mén.",
        targetTranslation = "Tolong bantu saya menarik pintu hingga terbuka.",
        correctAnswer = "Tolong bantu saya menarik pintu hingga terbuka.",
        illustrationRes = 0,
        audioToSpeak = "请帮我拉开门。",
        options = listOf(
            "Tolong bantu saya menarik pintu hingga terbuka.",
            "Ayah setiap hari bekerja sangat keras.",
            "Semua orang sedang bekerja dengan sungguh-sungguh.",
            "Kamu hari ini bekerja sungguh melelahkan!"
        )
    ),

    Exercise(
        id = "u92_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita bersama-sama mengangkat meja ini.",
        targetHanzi = "我们 一起 抬 这 张 桌子。",
        targetPinyin = "Wǒmen yìqǐ tái zhè zhāng zhuōzi.",
        wordChips = listOf("这:zhè", "一起:yìqǐ", "桌子。:zhuōzi.", "张:zhāng", "我们:Wǒmen", "抬:tái"),
        correctAnswer = "我们,一起,抬,这,张,桌子。",
        illustrationRes = 0,
        audioToSpeak = "我们一起抬这张桌子。"
    ),

    Exercise(
        id = "u92_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong bantu saya menarik pintu hingga terbuka.",
        targetHanzi = "请 帮 我 拉 开 门。",
        targetPinyin = "Qǐng bāng wǒ lā kāi mén.",
        wordChips = listOf("拉:lā", "我:wǒ", "门。:mén.", "请:Qǐng", "帮:bāng", "开:kāi"),
        correctAnswer = "请,帮,我,拉,开,门。",
        audioToSpeak = "请帮我拉开门。"
    )
)
