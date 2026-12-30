package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage4Part1Exercises = listOf(
    Exercise(
        id = "u195_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我们一同去机场接他吧",
        targetPinyin = "Míngtiān wǒmen yìtóng qù jīchǎng jiē tā ba",
        targetTranslation = "Besok ayo kita bersama-sama menjemputnya di bandara.",
        dialogueSpeakerText = "那是一个遥远而美丽的小镇",
        dialogueSpeakerPinyin = "Nà shì yí gè yáoyuǎn ér měilì de xiǎozhèn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:tā", "明天:Míngtiān", "机场:jīchǎng", "吧:ba", "我们:wǒmen", "一同:yìtóng", "接:jiē", "去:qù"),
        correctAnswer = "明天,我们,一同,去,机场,接,他,吧",
        audioToSpeak = "明天我们一同去机场接他吧"
    ),
    Exercise(
        id = "u195_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那是一个遥远而美丽的小镇",
        targetPinyin = "Nà shì yí gè yáoyuǎn ér měilì de xiǎozhèn",
        targetTranslation = "Itu adalah kota kecil yang jauh namun indah.",
        dialogueSpeakerText = "明天我们一同去机场接他吧",
        dialogueSpeakerPinyin = "Míngtiān wǒmen yìtóng qù jīchǎng jiē tā ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小镇:xiǎozhèn", "美丽:měilì", "一:yí", "那:Nà", "的:de", "遥远:yáoyuǎn", "是:shì", "而:ér", "个:gè"),
        correctAnswer = "那,是,一,个,遥远,而,美丽,的,小镇",
        audioToSpeak = "那是一个遥远而美丽的小镇"
    ),
    Exercise(
        id = "u195_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我们一同去机场接他吧",
        targetPinyin = "Míngtiān wǒmen yìtóng qù jīchǎng jiē tā ba",
        targetTranslation = "Besok ayo kita bersama-sama menjemputnya di bandara.",
        sentenceWithBlank = "____ 我们 一同 去 机场 接 他 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "吧:ba", "他:tā", "机场:jīchǎng"),
        correctAnswer = "明天,吧",
        audioToSpeak = "明天我们一同去机场接他吧"
    ),
    Exercise(
        id = "u195_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那是一个遥远而美丽的小镇",
        targetPinyin = "Nà shì yí gè yáoyuǎn ér měilì de xiǎozhèn",
        targetTranslation = "Itu adalah kota kecil yang jauh namun indah.",
        sentenceWithBlank = "____ 是 一 个 遥远 而 美丽 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "小镇:xiǎozhèn", "美丽:měilì", "一:yí"),
        correctAnswer = "那,小镇",
        audioToSpeak = "那是一个遥远而美丽的小镇"
    ),
    Exercise(
        id = "u195_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一同",
        targetPinyin = "yìtóng",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一同",
        pictureOptions = listOf(
            PictureOption("u195_s4_p1_opt1_1", "bersama-sama", "", R.drawable.art_two_friends, true),
            PictureOption("u195_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u195_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u195_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遥远",
        targetPinyin = "yáoyuǎn",
        targetTranslation = "jauh sekali",
        correctAnswer = "jauh sekali",
        audioToSpeak = "遥远",
        pictureOptions = listOf(
            PictureOption("u195_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u195_s4_p1_opt2_1", "jauh sekali", "", R.drawable.art_tour_travel, true),
            PictureOption("u195_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u195_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u195_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞速",
        targetPinyin = "fēisù",
        targetTranslation = "melaju sangat cepat",
        correctAnswer = "melaju sangat cepat",
        audioToSpeak = "飞速",
        pictureOptions = listOf(
            PictureOption("u195_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u195_s4_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u195_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u195_s4_p1_q3_pc1_opt1", "melaju sangat cepat", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u195_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s4_p1_m3_1", "一同", "yìtóng", "bersama-sama"),
            MatchPairItem("u195_s4_p1_m3_2", "遥远", "yáoyuǎn", "jauh sekali"),
            MatchPairItem("u195_s4_p1_m3_3", "飞速", "fēisù", "melaju sangat cepat")
        )
    ),

    Exercise(
        id = "u195_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama-sama",
        sentenceWithBlank = "一同 (________)",
        targetHanzi = "一同",
        targetPinyin = "yìtóng",
        correctAnswer = "yitong",
        keyboardKeys = listOf("y", "i", "t", "o", "n", "g", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "一同"
    ),

    Exercise(
        id = "u195_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jauh sekali",
        sentenceWithBlank = "遥远 (________)",
        targetHanzi = "遥远",
        targetPinyin = "yáoyuǎn",
        correctAnswer = "yaoyuan",
        keyboardKeys = listOf("y", "a", "o", "u", "n", "e", "i", "g", "h", "s", "t", "l"),
        audioToSpeak = "遥远"
    ),

    Exercise(
        id = "u195_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我们 一同 去 机场 接 他 吧",
        targetPinyin = "Míngtiān wǒmen yìtóng qù jīchǎng jiē tā ba",
        targetTranslation = "Besok ayo kita bersama-sama menjemputnya di bandara.",
        correctAnswer = "Besok ayo kita bersama-sama menjemputnya di bandara.",
        audioToSpeak = "明天我们一同去机场接他吧",
        options = listOf(
            "Besok ayo kita bersama-sama menjemputnya di bandara.",
            "Layanan pelanggan dengan sabar menjawab pertanyaan pembeli.",
            "Tolong kembalikan rubik ke bentuk semula.",
            "Minum sup kacang hijau sangat meredakan panas."
        )
    ),

    Exercise(
        id = "u195_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那 是 一 个 遥远 而 美丽 的 小镇",
        targetPinyin = "Nà shì yí gè yáoyuǎn ér měilì de xiǎozhèn",
        targetTranslation = "Itu adalah kota kecil yang jauh namun indah.",
        correctAnswer = "Itu adalah kota kecil yang jauh namun indah.",
        illustrationRes = 0,
        audioToSpeak = "那是一个遥远而美丽的小镇",
        options = listOf(
            "Itu adalah kota kecil yang jauh namun indah.",
            "Meski jaraknya jauh tapi hati kita bersama.",
            "Dengan susah payah akhirnya saya dapat tiket konser.",
            "Laporan ini menyangkut isi dari berbagai bidang."
        )
    ),

    Exercise(
        id = "u195_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ayo kita bersama-sama menjemputnya di bandara.",
        targetHanzi = "明天 我们 一同 去 机场 接 他 吧",
        targetPinyin = "Míngtiān wǒmen yìtóng qù jīchǎng jiē tā ba",
        wordChips = listOf("他:tā", "明天:Míngtiān", "机场:jīchǎng", "吧:ba", "我们:wǒmen", "一同:yìtóng", "接:jiē", "去:qù"),
        correctAnswer = "明天,我们,一同,去,机场,接,他,吧",
        illustrationRes = 0,
        audioToSpeak = "明天我们一同去机场接他吧"
    ),

    Exercise(
        id = "u195_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Itu adalah kota kecil yang jauh namun indah.",
        targetHanzi = "那 是 一 个 遥远 而 美丽 的 小镇",
        targetPinyin = "Nà shì yí gè yáoyuǎn ér měilì de xiǎozhèn",
        wordChips = listOf("小镇:xiǎozhèn", "美丽:měilì", "一:yí", "那:Nà", "的:de", "遥远:yáoyuǎn", "是:shì", "而:ér", "个:gè"),
        correctAnswer = "那,是,一,个,遥远,而,美丽,的,小镇",
        audioToSpeak = "那是一个遥远而美丽的小镇"
    )
)

val bab195Stage4Part2Exercises = listOf(
    Exercise(
        id = "u195_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遥远",
        targetPinyin = "yáoyuǎn",
        targetTranslation = "jauh sekali",
        correctAnswer = "jauh sekali",
        audioToSpeak = "遥远",
        pictureOptions = listOf(
            PictureOption("u195_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u195_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u195_s4_p2_opt1_1", "jauh sekali", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u195_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "飞速",
        targetPinyin = "fēisù",
        targetTranslation = "melaju sangat cepat",
        correctAnswer = "melaju sangat cepat",
        audioToSpeak = "飞速",
        pictureOptions = listOf(
            PictureOption("u195_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u195_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u195_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u195_s4_p2_opt2_1", "melaju sangat cepat", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u195_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一同",
        targetPinyin = "yìtóng",
        targetTranslation = "bersama-sama",
        correctAnswer = "bersama-sama",
        audioToSpeak = "一同",
        pictureOptions = listOf(
            PictureOption("u195_s4_p2_q3_pc1_opt1", "bersama-sama", "", R.drawable.art_two_friends, true),
            PictureOption("u195_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u195_s4_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u195_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s4_p2_m3_1", "一同", "yìtóng", "bersama-sama"),
            MatchPairItem("u195_s4_p2_m3_2", "遥远", "yáoyuǎn", "jauh sekali"),
            MatchPairItem("u195_s4_p2_m3_3", "飞速", "fēisù", "melaju sangat cepat")
        )
    ),

    Exercise(
        id = "u195_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jauh sekali",
        sentenceWithBlank = "遥远 (________)",
        targetHanzi = "遥远",
        targetPinyin = "yáoyuǎn",
        correctAnswer = "yaoyuan",
        keyboardKeys = listOf("y", "a", "o", "u", "n", "e", "i", "g", "h", "s", "t", "l"),
        audioToSpeak = "遥远"
    ),

    Exercise(
        id = "u195_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melaju sangat cepat",
        sentenceWithBlank = "飞速 (________)",
        targetHanzi = "飞速",
        targetPinyin = "fēisù",
        correctAnswer = "feisu",
        keyboardKeys = listOf("f", "e", "i", "s", "u", "a", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "飞速"
    ),

    Exercise(
        id = "u195_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近 年 来 科技 发展 非常 飞速",
        targetPinyin = "Jìn nián lái kējì fāzhǎn fēicháng fēisù",
        targetTranslation = "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
        correctAnswer = "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
        audioToSpeak = "近年来科技发展非常飞速",
        options = listOf(
            "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
            "Tolong kembalikan rubik ke bentuk semula.",
            "Minum sup kacang hijau sangat meredakan panas.",
            "Besok ayo kita bersama-sama menjemputnya di bandara."
        )
    ),

    Exercise(
        id = "u195_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 距离 遥远 但 我们 心 在 一起",
        targetPinyin = "Suīrán jùlí yáoyuǎn dàn wǒmen xīn zài yìqǐ",
        targetTranslation = "Meski jaraknya jauh tapi hati kita bersama.",
        correctAnswer = "Meski jaraknya jauh tapi hati kita bersama.",
        illustrationRes = 0,
        audioToSpeak = "虽然距离遥远但我们心在一起",
        options = listOf(
            "Meski jaraknya jauh tapi hati kita bersama.",
            "Dengan susah payah akhirnya saya dapat tiket konser.",
            "Laporan ini menyangkut isi dari berbagai bidang.",
            "Untungnya gempa kali ini tidak menimbulkan korban jiwa."
        )
    ),

    Exercise(
        id = "u195_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
        targetHanzi = "近 年 来 科技 发展 非常 飞速",
        targetPinyin = "Jìn nián lái kējì fāzhǎn fēicháng fēisù",
        wordChips = listOf("非常:fēicháng", "发展:fāzhǎn", "科技:kējì", "年:nián", "来:lái", "近:Jìn", "飞速:fēisù"),
        correctAnswer = "近,年,来,科技,发展,非常,飞速",
        illustrationRes = 0,
        audioToSpeak = "近年来科技发展非常飞速"
    ),

    Exercise(
        id = "u195_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski jaraknya jauh tapi hati kita bersama.",
        targetHanzi = "虽然 距离 遥远 但 我们 心 在 一起",
        targetPinyin = "Suīrán jùlí yáoyuǎn dàn wǒmen xīn zài yìqǐ",
        wordChips = listOf("我们:wǒmen", "心:xīn", "在:zài", "虽然:Suīrán", "但:dàn", "一起:yìqǐ", "遥远:yáoyuǎn", "距离:jùlí"),
        correctAnswer = "虽然,距离,遥远,但,我们,心,在,一起",
        audioToSpeak = "虽然距离遥远但我们心在一起"
    )
)
