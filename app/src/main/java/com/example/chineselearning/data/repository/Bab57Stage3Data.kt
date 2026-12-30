package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage3Part1Exercises = listOf(
    Exercise(
        id = "u57_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我们去聚餐。",
        targetPinyin = "Míngtiān wǒmen qù jùcān.",
        targetTranslation = "Besok kita pergi makan bersama.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "明天:Míngtiān", "聚餐。:jùcān.", "我们:wǒmen"),
        correctAnswer = "明天,我们,去,聚餐。",
        audioToSpeak = "明天我们去聚餐。"
    ),
    Exercise(
        id = "u57_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家聚在一起。",
        targetPinyin = "Dàjiā jù zài yìqǐ.",
        targetTranslation = "Semua orang berkumpul bersama.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "一起。:yìqǐ.", "大家:Dàjiā", "聚:jù"),
        correctAnswer = "大家,聚,在,一起。",
        audioToSpeak = "大家聚在一起。"
    ),
    Exercise(
        id = "u57_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我们去聚餐。",
        targetPinyin = "Míngtiān wǒmen qù jùcān.",
        targetTranslation = "Besok kita pergi makan bersama.",
        sentenceWithBlank = "____ 我们 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "聚餐。:jùcān.", "去:qù", "我们:wǒmen"),
        correctAnswer = "明天,聚餐。",
        audioToSpeak = "明天我们去聚餐。"
    ),
    Exercise(
        id = "u57_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家聚在一起。",
        targetPinyin = "Dàjiā jù zài yìqǐ.",
        targetTranslation = "Semua orang berkumpul bersama.",
        sentenceWithBlank = "____ 聚 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "一起。:yìqǐ.", "在:zài", "聚:jù"),
        correctAnswer = "大家,一起。",
        audioToSpeak = "大家聚在一起。"
    ),
    Exercise(
        id = "u57_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚",
        targetPinyin = "jù",
        targetTranslation = "Berkumpul",
        correctAnswer = "Berkumpul",
        audioToSpeak = "聚",
        pictureOptions = listOf(
            PictureOption("u57_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u57_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u57_s3_p1_opt1_1", "Berkumpul", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u57_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚会",
        targetPinyin = "jùhuì",
        targetTranslation = "Acara kumpul / reuni",
        correctAnswer = "Acara kumpul / reuni",
        audioToSpeak = "聚会",
        pictureOptions = listOf(
            PictureOption("u57_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u57_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u57_s3_p1_opt2_1", "Acara kumpul / reuni", "", R.drawable.art_social_party, true),
            PictureOption("u57_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u57_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚餐",
        targetPinyin = "jùcān",
        targetTranslation = "Makan bersama",
        correctAnswer = "Makan bersama",
        audioToSpeak = "聚餐",
        pictureOptions = listOf(
            PictureOption("u57_s3_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s3_p1_q3_pc1_opt4", "Makan bersama", "", R.drawable.art_food_restaurant, true),
            PictureOption("u57_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u57_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s3_p1_m3_1", "聚", "jù", "Berkumpul"),
            MatchPairItem("u57_s3_p1_m3_2", "聚会", "jùhuì", "Acara kumpul / reuni"),
            MatchPairItem("u57_s3_p1_m3_3", "聚餐", "jùcān", "Makan bersama")
        )
    ),

    Exercise(
        id = "u57_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkumpul",
        sentenceWithBlank = "聚 (________)",
        targetHanzi = "聚",
        targetPinyin = "jù",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "聚"
    ),

    Exercise(
        id = "u57_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Acara kumpul / reuni",
        sentenceWithBlank = "聚会 (________)",
        targetHanzi = "聚会",
        targetPinyin = "jùhuì",
        correctAnswer = "juhui",
        keyboardKeys = listOf("j", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "聚会"
    ),

    Exercise(
        id = "u57_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我们 去 聚餐。",
        targetPinyin = "Míngtiān wǒmen qù jùcān.",
        targetTranslation = "Besok kita pergi makan bersama.",
        correctAnswer = "Besok kita pergi makan bersama.",
        audioToSpeak = "明天我们去聚餐。",
        options = listOf(
            "Besok kita pergi makan bersama.",
            "Semua adalah teman, jangan terlalu sungkan.",
            "Semua orang berkumpul bersama.",
            "Akhir pekan ini kami ada acara reuni teman sekolah."
        )
    ),

    Exercise(
        id = "u57_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 聚 在 一起。",
        targetPinyin = "Dàjiā jù zài yìqǐ.",
        targetTranslation = "Semua orang berkumpul bersama.",
        correctAnswer = "Semua orang berkumpul bersama.",
        illustrationRes = 0,
        audioToSpeak = "大家聚在一起。",
        options = listOf(
            "Semua orang berkumpul bersama.",
            "Mari kita bersulang bersama!",
            "Tolong hubungi saya besok.",
            "Dia mengundang saya pergi ke rumahnya."
        )
    ),

    Exercise(
        id = "u57_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok kita pergi makan bersama.",
        targetHanzi = "明天 我们 去 聚餐。",
        targetPinyin = "Míngtiān wǒmen qù jùcān.",
        wordChips = listOf("去:qù", "明天:Míngtiān", "聚餐。:jùcān.", "我们:wǒmen"),
        correctAnswer = "明天,我们,去,聚餐。",
        illustrationRes = 0,
        audioToSpeak = "明天我们去聚餐。"
    ),

    Exercise(
        id = "u57_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang berkumpul bersama.",
        targetHanzi = "大家 聚 在 一起。",
        targetPinyin = "Dàjiā jù zài yìqǐ.",
        wordChips = listOf("在:zài", "一起。:yìqǐ.", "大家:Dàjiā", "聚:jù"),
        correctAnswer = "大家,聚,在,一起。",
        audioToSpeak = "大家聚在一起。"
    )
)

val bab57Stage3Part2Exercises = listOf(
    Exercise(
        id = "u57_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚会",
        targetPinyin = "jùhuì",
        targetTranslation = "Acara kumpul / reuni",
        correctAnswer = "Acara kumpul / reuni",
        audioToSpeak = "聚会",
        pictureOptions = listOf(
            PictureOption("u57_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u57_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u57_s3_p2_opt1_1", "Acara kumpul / reuni", "", R.drawable.art_social_party, true),
            PictureOption("u57_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u57_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚餐",
        targetPinyin = "jùcān",
        targetTranslation = "Makan bersama",
        correctAnswer = "Makan bersama",
        audioToSpeak = "聚餐",
        pictureOptions = listOf(
            PictureOption("u57_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u57_s3_p2_opt2_1", "Makan bersama", "", R.drawable.art_food_restaurant, true),
            PictureOption("u57_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u57_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聚",
        targetPinyin = "jù",
        targetTranslation = "Berkumpul",
        correctAnswer = "Berkumpul",
        audioToSpeak = "聚",
        pictureOptions = listOf(
            PictureOption("u57_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u57_s3_p2_q3_pc1_opt1", "Berkumpul", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u57_s3_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u57_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s3_p2_m3_1", "聚", "jù", "Berkumpul"),
            MatchPairItem("u57_s3_p2_m3_2", "聚会", "jùhuì", "Acara kumpul / reuni"),
            MatchPairItem("u57_s3_p2_m3_3", "聚餐", "jùcān", "Makan bersama")
        )
    ),

    Exercise(
        id = "u57_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Acara kumpul / reuni",
        sentenceWithBlank = "聚会 (________)",
        targetHanzi = "聚会",
        targetPinyin = "jùhuì",
        correctAnswer = "juhui",
        keyboardKeys = listOf("j", "u", "h", "i", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "聚会"
    ),

    Exercise(
        id = "u57_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Makan bersama",
        sentenceWithBlank = "聚餐 (________)",
        targetHanzi = "聚餐",
        targetPinyin = "jùcān",
        correctAnswer = "jucan",
        keyboardKeys = listOf("j", "u", "c", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "聚餐"
    ),

    Exercise(
        id = "u57_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 周末 我们 有 同学 聚会。",
        targetPinyin = "Zhège zhōumò wǒmen yǒu tóngxué jùhuì.",
        targetTranslation = "Akhir pekan ini kami ada acara reuni teman sekolah.",
        correctAnswer = "Akhir pekan ini kami ada acara reuni teman sekolah.",
        audioToSpeak = "这个周末我们有同学聚会。",
        options = listOf(
            "Akhir pekan ini kami ada acara reuni teman sekolah.",
            "Besok kita pergi makan bersama.",
            "Semua orang berkumpul bersama.",
            "Teman lama sering makan bersama."
        )
    ),

    Exercise(
        id = "u57_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老 朋友 常常 一起 吃饭 聚餐。",
        targetPinyin = "Lǎo péngyou chángcháng yìqǐ chīfàn jùcān.",
        targetTranslation = "Teman lama sering makan bersama.",
        correctAnswer = "Teman lama sering makan bersama.",
        illustrationRes = 0,
        audioToSpeak = "老朋友常常一起吃饭聚餐。",
        options = listOf(
            "Teman lama sering makan bersama.",
            "Tolong hubungi saya besok.",
            "Dia mengundang saya pergi ke rumahnya.",
            "Saya sering menggunakan ponsel untuk menghubungi teman."
        )
    ),

    Exercise(
        id = "u57_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan ini kami ada acara reuni teman sekolah.",
        targetHanzi = "这个 周末 我们 有 同学 聚会。",
        targetPinyin = "Zhège zhōumò wǒmen yǒu tóngxué jùhuì.",
        wordChips = listOf("周末:zhōumò", "这个:Zhège", "聚会。:jùhuì.", "我们:wǒmen", "有:yǒu", "同学:tóngxué"),
        correctAnswer = "这个,周末,我们,有,同学,聚会。",
        illustrationRes = 0,
        audioToSpeak = "这个周末我们有同学聚会。"
    ),

    Exercise(
        id = "u57_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman lama sering makan bersama.",
        targetHanzi = "老 朋友 常常 一起 吃饭 聚餐。",
        targetPinyin = "Lǎo péngyou chángcháng yìqǐ chīfàn jùcān.",
        wordChips = listOf("吃饭:chīfàn", "常常:chángcháng", "一起:yìqǐ", "聚餐。:jùcān.", "老:Lǎo", "朋友:péngyou"),
        correctAnswer = "老,朋友,常常,一起,吃饭,聚餐。",
        audioToSpeak = "老朋友常常一起吃饭聚餐。"
    )
)
