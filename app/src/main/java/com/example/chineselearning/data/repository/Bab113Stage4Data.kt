package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage4Part1Exercises = listOf(
    Exercise(
        id = "u113_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是一件大事。",
        targetPinyin = "Zhè shì yī jiàn dàshì.",
        targetTranslation = "Ini adalah urusan besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大事。:dàshì.", "一:yī", "件:jiàn", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,一,件,大事。",
        audioToSpeak = "这是一件大事。"
    ),
    Exercise(
        id = "u113_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你搞错了。",
        targetPinyin = "Nǐ gǎo cuò le.",
        targetTranslation = "Kamu salah mengerti.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("错:cuò", "搞:gǎo", "了。:le.", "你:Nǐ"),
        correctAnswer = "你,搞,错,了。",
        audioToSpeak = "你搞错了。"
    ),
    Exercise(
        id = "u113_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是一件大事。",
        targetPinyin = "Zhè shì yī jiàn dàshì.",
        targetTranslation = "Ini adalah urusan besar.",
        sentenceWithBlank = "____ 是 一 件 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "大事。:dàshì.", "一:yī", "件:jiàn"),
        correctAnswer = "这,大事。",
        audioToSpeak = "这是一件大事。"
    ),
    Exercise(
        id = "u113_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你搞错了。",
        targetPinyin = "Nǐ gǎo cuò le.",
        targetTranslation = "Kamu salah mengerti.",
        sentenceWithBlank = "____ 搞 错 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "了。:le.", "错:cuò", "搞:gǎo"),
        correctAnswer = "你,了。",
        audioToSpeak = "你搞错了。"
    ),
    Exercise(
        id = "u113_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大事",
        targetPinyin = "dàshì",
        targetTranslation = "Hal penting / urusan besar",
        correctAnswer = "Hal penting / urusan besar",
        audioToSpeak = "大事",
        pictureOptions = listOf(
            PictureOption("u113_s4_p1_opt1_1", "Hal penting / urusan besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u113_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u113_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u113_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u113_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争取",
        targetPinyin = "zhēngqǔ",
        targetTranslation = "Berusaha meraih",
        correctAnswer = "Berusaha meraih",
        audioToSpeak = "争取",
        pictureOptions = listOf(
            PictureOption("u113_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u113_s4_p1_opt2_1", "Berusaha meraih", "", R.drawable.art_expr_oh_my, true)
        )
    ),

    Exercise(
        id = "u113_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搞",
        targetPinyin = "gǎo",
        targetTranslation = "Mengurus / melakukan",
        correctAnswer = "Mengurus / melakukan",
        audioToSpeak = "搞",
        pictureOptions = listOf(
            PictureOption("u113_s4_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u113_s4_p1_q3_pc1_opt4", "Mengurus / melakukan", "", R.drawable.art_person_guru, true),
            PictureOption("u113_s4_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u113_s4_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u113_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s4_p1_m3_1", "大事", "dàshì", "Hal penting / urusan besar"),
            MatchPairItem("u113_s4_p1_m3_2", "争取", "zhēngqǔ", "Berusaha meraih"),
            MatchPairItem("u113_s4_p1_m3_3", "搞", "gǎo", "Mengurus / melakukan")
        )
    ),

    Exercise(
        id = "u113_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hal penting / urusan besar",
        sentenceWithBlank = "大事 (________)",
        targetHanzi = "大事",
        targetPinyin = "dàshì",
        correctAnswer = "dashi",
        keyboardKeys = listOf("d", "a", "s", "h", "i", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "大事"
    ),

    Exercise(
        id = "u113_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berusaha meraih",
        sentenceWithBlank = "争取 (________)",
        targetHanzi = "争取",
        targetPinyin = "zhēngqǔ",
        correctAnswer = "zhengqu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "争取"
    ),

    Exercise(
        id = "u113_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 一 件 大事。",
        targetPinyin = "Zhè shì yī jiàn dàshì.",
        targetTranslation = "Ini adalah urusan besar.",
        correctAnswer = "Ini adalah urusan besar.",
        audioToSpeak = "这是一件大事。",
        options = listOf(
            "Ini adalah urusan besar.",
            "Semua orang harus mematuhi aturan.",
            "Teman baik seharusnya saling memahami satu sama lain.",
            "Setiap orang harus mematuhi aturan lalu lintas."
        )
    ),

    Exercise(
        id = "u113_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 搞 错 了。",
        targetPinyin = "Nǐ gǎo cuò le.",
        targetTranslation = "Kamu salah mengerti.",
        correctAnswer = "Kamu salah mengerti.",
        illustrationRes = 0,
        audioToSpeak = "你搞错了。",
        options = listOf(
            "Kamu salah mengerti.",
            "Sekolah akan mengadakan acara malam akhir pekan ini.",
            "Aku belum pernah datang sebelum ini.",
            "Aku biasanya bangun pukul tujuh."
        )
    ),

    Exercise(
        id = "u113_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah urusan besar.",
        targetHanzi = "这 是 一 件 大事。",
        targetPinyin = "Zhè shì yī jiàn dàshì.",
        wordChips = listOf("大事。:dàshì.", "一:yī", "件:jiàn", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,一,件,大事。",
        illustrationRes = 0,
        audioToSpeak = "这是一件大事。"
    ),

    Exercise(
        id = "u113_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu salah mengerti.",
        targetHanzi = "你 搞 错 了。",
        targetPinyin = "Nǐ gǎo cuò le.",
        wordChips = listOf("错:cuò", "搞:gǎo", "了。:le.", "你:Nǐ"),
        correctAnswer = "你,搞,错,了。",
        audioToSpeak = "你搞错了。"
    )
)

val bab113Stage4Part2Exercises = listOf(
    Exercise(
        id = "u113_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "争取",
        targetPinyin = "zhēngqǔ",
        targetTranslation = "Berusaha meraih",
        correctAnswer = "Berusaha meraih",
        audioToSpeak = "争取",
        pictureOptions = listOf(
            PictureOption("u113_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u113_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u113_s4_p2_opt1_1", "Berusaha meraih", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u113_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u113_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搞",
        targetPinyin = "gǎo",
        targetTranslation = "Mengurus / melakukan",
        correctAnswer = "Mengurus / melakukan",
        audioToSpeak = "搞",
        pictureOptions = listOf(
            PictureOption("u113_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u113_s4_p2_opt2_1", "Mengurus / melakukan", "", R.drawable.art_person_guru, true),
            PictureOption("u113_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u113_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大事",
        targetPinyin = "dàshì",
        targetTranslation = "Hal penting / urusan besar",
        correctAnswer = "Hal penting / urusan besar",
        audioToSpeak = "大事",
        pictureOptions = listOf(
            PictureOption("u113_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u113_s4_p2_q3_pc1_opt2", "Hal penting / urusan besar", "", R.drawable.art_work_gentleman, true),
            PictureOption("u113_s4_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u113_s4_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u113_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s4_p2_m3_1", "大事", "dàshì", "Hal penting / urusan besar"),
            MatchPairItem("u113_s4_p2_m3_2", "争取", "zhēngqǔ", "Berusaha meraih"),
            MatchPairItem("u113_s4_p2_m3_3", "搞", "gǎo", "Mengurus / melakukan")
        )
    ),

    Exercise(
        id = "u113_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berusaha meraih",
        sentenceWithBlank = "争取 (________)",
        targetHanzi = "争取",
        targetPinyin = "zhēngqǔ",
        correctAnswer = "zhengqu",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "q", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "争取"
    ),

    Exercise(
        id = "u113_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurus / melakukan",
        sentenceWithBlank = "搞 (________)",
        targetHanzi = "搞",
        targetPinyin = "gǎo",
        correctAnswer = "gao",
        keyboardKeys = listOf("g", "a", "o", "e", "i", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "搞"
    ),

    Exercise(
        id = "u113_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 争取 下次 考 得 更好。",
        targetPinyin = "Wǒmen zhēngqǔ xiàcì kǎo de gènghǎo.",
        targetTranslation = "Kami berusaha meraih nilai lebih baik lain kali.",
        correctAnswer = "Kami berusaha meraih nilai lebih baik lain kali.",
        audioToSpeak = "我们争取下次考得更好。",
        options = listOf(
            "Kami berusaha meraih nilai lebih baik lain kali.",
            "Teman baik seharusnya saling memahami satu sama lain.",
            "Setiap orang harus mematuhi aturan lalu lintas.",
            "Ini adalah urusan besar."
        )
    ),

    Exercise(
        id = "u113_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 周末 要 搞 一个 晚会。",
        targetPinyin = "Xuéxiào zhōumò yào gǎo yīgè wǎnhuì.",
        targetTranslation = "Sekolah akan mengadakan acara malam akhir pekan ini.",
        correctAnswer = "Sekolah akan mengadakan acara malam akhir pekan ini.",
        illustrationRes = 0,
        audioToSpeak = "学校周末要搞一个晚会。",
        options = listOf(
            "Sekolah akan mengadakan acara malam akhir pekan ini.",
            "Aku belum pernah datang sebelum ini.",
            "Aku biasanya bangun pukul tujuh.",
            "Sebelum ini kami sudah mendiskusikan hal ini."
        )
    ),

    Exercise(
        id = "u113_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berusaha meraih nilai lebih baik lain kali.",
        targetHanzi = "我们 争取 下次 考 得 更好。",
        targetPinyin = "Wǒmen zhēngqǔ xiàcì kǎo de gènghǎo.",
        wordChips = listOf("争取:zhēngqǔ", "我们:Wǒmen", "下次:xiàcì", "考:kǎo", "得:de", "更好。:gènghǎo."),
        correctAnswer = "我们,争取,下次,考,得,更好。",
        illustrationRes = 0,
        audioToSpeak = "我们争取下次考得更好。"
    ),

    Exercise(
        id = "u113_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah akan mengadakan acara malam akhir pekan ini.",
        targetHanzi = "学校 周末 要 搞 一个 晚会。",
        targetPinyin = "Xuéxiào zhōumò yào gǎo yīgè wǎnhuì.",
        wordChips = listOf("学校:Xuéxiào", "搞:gǎo", "一个:yīgè", "要:yào", "晚会。:wǎnhuì.", "周末:zhōumò"),
        correctAnswer = "学校,周末,要,搞,一个,晚会。",
        audioToSpeak = "学校周末要搞一个晚会。"
    )
)
