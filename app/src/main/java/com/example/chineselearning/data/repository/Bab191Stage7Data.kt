package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage7Part1Exercises = listOf(
    Exercise(
        id = "u191_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "许多业内人士参加了这次论坛",
        targetPinyin = "Xǔduō yènèi rénshì cānjiā le zhè cì lùntán",
        targetTranslation = "Banyak tokoh industri menghadiri forum kali ini.",
        dialogueSpeakerText = "王先生和夫人一起来参加晚宴",
        dialogueSpeakerPinyin = "Wáng xiānsheng hé fūrén yìqǐ lái cānjiā wǎnyàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("论坛:lùntán", "参加:cānjiā", "次:cì", "许多:Xǔduō", "了:le", "人士:rénshì", "这:zhè", "业内:yènèi"),
        correctAnswer = "许多,业内,人士,参加,了,这,次,论坛",
        audioToSpeak = "许多业内人士参加了这次论坛"
    ),
    Exercise(
        id = "u191_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "王先生和夫人一起来参加晚宴",
        targetPinyin = "Wáng xiānsheng hé fūrén yìqǐ lái cānjiā wǎnyàn",
        targetTranslation = "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
        dialogueSpeakerText = "许多业内人士参加了这次论坛",
        dialogueSpeakerPinyin = "Xǔduō yènèi rénshì cānjiā le zhè cì lùntán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("参加:cānjiā", "先生:xiānsheng", "来:lái", "一起:yìqǐ", "夫人:fūrén", "和:hé", "王:Wáng", "晚宴:wǎnyàn"),
        correctAnswer = "王,先生,和,夫人,一起,来,参加,晚宴",
        audioToSpeak = "王先生和夫人一起来参加晚宴"
    ),
    Exercise(
        id = "u191_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "许多业内人士参加了这次论坛",
        targetPinyin = "Xǔduō yènèi rénshì cānjiā le zhè cì lùntán",
        targetTranslation = "Banyak tokoh industri menghadiri forum kali ini.",
        sentenceWithBlank = "____ 业内 人士 参加 了 这 次 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("许多:Xǔduō", "论坛:lùntán", "参加:cānjiā", "次:cì"),
        correctAnswer = "许多,论坛",
        audioToSpeak = "许多业内人士参加了这次论坛"
    ),
    Exercise(
        id = "u191_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "王先生和夫人一起来参加晚宴",
        targetPinyin = "Wáng xiānsheng hé fūrén yìqǐ lái cānjiā wǎnyàn",
        targetTranslation = "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
        sentenceWithBlank = "____ 先生 和 夫人 一起 来 参加 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("王:Wáng", "晚宴:wǎnyàn", "参加:cānjiā", "先生:xiānsheng"),
        correctAnswer = "王,晚宴",
        audioToSpeak = "王先生和夫人一起来参加晚宴"
    ),
    Exercise(
        id = "u191_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人士",
        targetPinyin = "rénshì",
        targetTranslation = "tokoh / kalangan",
        correctAnswer = "tokoh / kalangan",
        audioToSpeak = "人士",
        pictureOptions = listOf(
            PictureOption("u191_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s7_p1_opt1_1", "tokoh / kalangan", "", R.drawable.art_rel_uncle, true),
            PictureOption("u191_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u191_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫人",
        targetPinyin = "fūrén",
        targetTranslation = "nyonya / istri (hormat)",
        correctAnswer = "nyonya / istri (hormat)",
        audioToSpeak = "夫人",
        pictureOptions = listOf(
            PictureOption("u191_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u191_s7_p1_opt2_1", "nyonya / istri (hormat)", "", R.drawable.art_rel_aunt, true),
            PictureOption("u191_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u191_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u191_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s7_p1_m3_1", "人士", "rénshì", "tokoh / kalangan"),
            MatchPairItem("u191_s7_p1_m3_2", "夫人", "fūrén", "nyonya / istri (hormat)")
        )
    ),

    Exercise(
        id = "u191_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tokoh / kalangan",
        sentenceWithBlank = "人士 (________)",
        targetHanzi = "人士",
        targetPinyin = "rénshì",
        correctAnswer = "renshi",
        keyboardKeys = listOf("r", "e", "n", "s", "h", "i", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "人士"
    ),

    Exercise(
        id = "u191_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyonya / istri (hormat)",
        sentenceWithBlank = "夫人 (________)",
        targetHanzi = "夫人",
        targetPinyin = "fūrén",
        correctAnswer = "furen",
        keyboardKeys = listOf("f", "u", "r", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "夫人"
    ),

    Exercise(
        id = "u191_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 业内 人士 参加 了 这 次 论坛",
        targetPinyin = "Xǔduō yènèi rénshì cānjiā le zhè cì lùntán",
        targetTranslation = "Banyak tokoh industri menghadiri forum kali ini.",
        correctAnswer = "Banyak tokoh industri menghadiri forum kali ini.",
        audioToSpeak = "许多业内人士参加了这次论坛",
        options = listOf(
            "Banyak tokoh industri menghadiri forum kali ini.",
            "Begadang berlebihan membawa banyak dampak negatif.",
            "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
            "Kita harus melindungi satwa liar."
        )
    ),

    Exercise(
        id = "u191_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "王 先生 和 夫人 一起 来 参加 晚宴",
        targetPinyin = "Wáng xiānsheng hé fūrén yìqǐ lái cānjiā wǎnyàn",
        targetTranslation = "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
        correctAnswer = "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
        illustrationRes = 0,
        audioToSpeak = "王先生和夫人一起来参加晚宴",
        options = listOf(
            "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
            "Banyak minum air bisa mencegah sengatan panas.",
            "Banyak tokoh industri menghadiri forum kali ini.",
            "Aktivis lingkungan menyerukan pengurangan kantong plastik."
        )
    ),

    Exercise(
        id = "u191_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak tokoh industri menghadiri forum kali ini.",
        targetHanzi = "许多 业内 人士 参加 了 这 次 论坛",
        targetPinyin = "Xǔduō yènèi rénshì cānjiā le zhè cì lùntán",
        wordChips = listOf("论坛:lùntán", "参加:cānjiā", "次:cì", "许多:Xǔduō", "了:le", "人士:rénshì", "这:zhè", "业内:yènèi"),
        correctAnswer = "许多,业内,人士,参加,了,这,次,论坛",
        illustrationRes = 0,
        audioToSpeak = "许多业内人士参加了这次论坛"
    ),

    Exercise(
        id = "u191_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
        targetHanzi = "王 先生 和 夫人 一起 来 参加 晚宴",
        targetPinyin = "Wáng xiānsheng hé fūrén yìqǐ lái cānjiā wǎnyàn",
        wordChips = listOf("参加:cānjiā", "先生:xiānsheng", "来:lái", "一起:yìqǐ", "夫人:fūrén", "和:hé", "王:Wáng", "晚宴:wǎnyàn"),
        correctAnswer = "王,先生,和,夫人,一起,来,参加,晚宴",
        audioToSpeak = "王先生和夫人一起来参加晚宴"
    )
)

val bab191Stage7Part2Exercises = listOf(
    Exercise(
        id = "u191_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫人",
        targetPinyin = "fūrén",
        targetTranslation = "nyonya / istri (hormat)",
        correctAnswer = "nyonya / istri (hormat)",
        audioToSpeak = "夫人",
        pictureOptions = listOf(
            PictureOption("u191_s7_p2_opt1_1", "nyonya / istri (hormat)", "", R.drawable.art_rel_aunt, true),
            PictureOption("u191_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u191_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u191_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u191_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人士",
        targetPinyin = "rénshì",
        targetTranslation = "tokoh / kalangan",
        correctAnswer = "tokoh / kalangan",
        audioToSpeak = "人士",
        pictureOptions = listOf(
            PictureOption("u191_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s7_p2_q2_pc1_opt1", "tokoh / kalangan", "", R.drawable.art_rel_uncle, true),
            PictureOption("u191_s7_p2_q2_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u191_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u191_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s7_p2_m2_1", "人士", "rénshì", "tokoh / kalangan"),
            MatchPairItem("u191_s7_p2_m2_2", "夫人", "fūrén", "nyonya / istri (hormat)")
        )
    ),

    Exercise(
        id = "u191_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyonya / istri (hormat)",
        sentenceWithBlank = "夫人 (________)",
        targetHanzi = "夫人",
        targetPinyin = "fūrén",
        correctAnswer = "furen",
        keyboardKeys = listOf("f", "u", "r", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "夫人"
    ),

    Exercise(
        id = "u191_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "环保 人士 呼吁 减少 使用 塑料袋",
        targetPinyin = "Huánbǎo rénshì hūyù jiǎnshǎo shǐyòng sùliàodài",
        targetTranslation = "Aktivis lingkungan menyerukan pengurangan kantong plastik.",
        correctAnswer = "Aktivis lingkungan menyerukan pengurangan kantong plastik.",
        audioToSpeak = "环保人士呼吁减少使用塑料袋",
        options = listOf(
            "Aktivis lingkungan menyerukan pengurangan kantong plastik.",
            "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
            "Kita harus melindungi satwa liar.",
            "Anggrek di balkon itu mekar sangat harum."
        )
    ),

    Exercise(
        id = "u191_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 代 我 向 您 夫人 问好",
        targetPinyin = "Qǐng dài wǒ xiàng nín fūrén wènhǎo",
        targetTranslation = "Tolong sampaikan salam saya kepada Nyonya Anda.",
        correctAnswer = "Tolong sampaikan salam saya kepada Nyonya Anda.",
        illustrationRes = 0,
        audioToSpeak = "请代我向您夫人问好",
        options = listOf(
            "Tolong sampaikan salam saya kepada Nyonya Anda.",
            "Banyak tokoh industri menghadiri forum kali ini.",
            "Tuan Wang dan Nyonya datang bersama menghadiri jamuan malam.",
            "Aktivis lingkungan menyerukan pengurangan kantong plastik."
        )
    ),

    Exercise(
        id = "u191_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aktivis lingkungan menyerukan pengurangan kantong plastik.",
        targetHanzi = "环保 人士 呼吁 减少 使用 塑料袋",
        targetPinyin = "Huánbǎo rénshì hūyù jiǎnshǎo shǐyòng sùliàodài",
        wordChips = listOf("人士:rénshì", "塑料袋:sùliàodài", "环保:Huánbǎo", "减少:jiǎnshǎo", "呼吁:hūyù", "使用:shǐyòng"),
        correctAnswer = "环保,人士,呼吁,减少,使用,塑料袋",
        illustrationRes = 0,
        audioToSpeak = "环保人士呼吁减少使用塑料袋"
    ),

    Exercise(
        id = "u191_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong sampaikan salam saya kepada Nyonya Anda.",
        targetHanzi = "请 代 我 向 您 夫人 问好",
        targetPinyin = "Qǐng dài wǒ xiàng nín fūrén wènhǎo",
        wordChips = listOf("我:wǒ", "问好:wènhǎo", "请:Qǐng", "夫人:fūrén", "代:dài", "您:nín", "向:xiàng"),
        correctAnswer = "请,代,我,向,您,夫人,问好",
        audioToSpeak = "请代我向您夫人问好"
    )
)
