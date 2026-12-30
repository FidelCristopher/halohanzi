package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage2Part1Exercises = listOf(
    Exercise(
        id = "u157_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家早上八点集合。",
        targetPinyin = "Dàjiā zǎoshang bādiǎn jíhé.",
        targetTranslation = "Semuanya berkumpul pukul delapan pagi.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大家:Dàjiā", "八点:bādiǎn", "早上:zǎoshang", "集合。:jíhé."),
        correctAnswer = "大家,早上,八点,集合。",
        audioToSpeak = "大家早上八点集合。"
    ),
    Exercise(
        id = "u157_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起合影吧！",
        targetPinyin = "Wǒmen yìqǐ héyǐng ba!",
        targetTranslation = "Ayo kita foto bersama!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("合影:héyǐng", "我们:Wǒmen", "吧！:ba!", "一起:yìqǐ"),
        correctAnswer = "我们,一起,合影,吧！",
        audioToSpeak = "我们一起合影吧！"
    ),
    Exercise(
        id = "u157_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家早上八点集合。",
        targetPinyin = "Dàjiā zǎoshang bādiǎn jíhé.",
        targetTranslation = "Semuanya berkumpul pukul delapan pagi.",
        sentenceWithBlank = "____ 早上 八点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "集合。:jíhé.", "八点:bādiǎn", "早上:zǎoshang"),
        correctAnswer = "大家,集合。",
        audioToSpeak = "大家早上八点集合。"
    ),
    Exercise(
        id = "u157_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起合影吧！",
        targetPinyin = "Wǒmen yìqǐ héyǐng ba!",
        targetTranslation = "Ayo kita foto bersama!",
        sentenceWithBlank = "____ 一起 合影 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "吧！:ba!", "合影:héyǐng", "一起:yìqǐ"),
        correctAnswer = "我们,吧！",
        audioToSpeak = "我们一起合影吧！"
    ),
    Exercise(
        id = "u157_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大会",
        targetPinyin = "dàhuì",
        targetTranslation = "Konferensi / rapat umum",
        correctAnswer = "Konferensi / rapat umum",
        audioToSpeak = "大会",
        pictureOptions = listOf(
            PictureOption("u157_s2_p1_opt1_1", "Konferensi / rapat umum", "", R.drawable.art_social_discussion, true),
            PictureOption("u157_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u157_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u157_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集合",
        targetPinyin = "jíhé",
        targetTranslation = "Berkumpul",
        correctAnswer = "Berkumpul",
        audioToSpeak = "集合",
        pictureOptions = listOf(
            PictureOption("u157_s2_p1_opt2_1", "Berkumpul", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u157_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u157_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u157_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u157_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合影",
        targetPinyin = "héyǐng",
        targetTranslation = "Foto bersama",
        correctAnswer = "Foto bersama",
        audioToSpeak = "合影",
        pictureOptions = listOf(
            PictureOption("u157_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u157_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u157_s2_p1_q3_pc1_opt1", "Foto bersama", "", R.drawable.art_digi_camera, true),
            PictureOption("u157_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u157_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s2_p1_m3_1", "大会", "dàhuì", "Konferensi / rapat umum"),
            MatchPairItem("u157_s2_p1_m3_2", "集合", "jíhé", "Berkumpul"),
            MatchPairItem("u157_s2_p1_m3_3", "合影", "héyǐng", "Foto bersama")
        )
    ),

    Exercise(
        id = "u157_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Konferensi / rapat umum",
        sentenceWithBlank = "大会 (________)",
        targetHanzi = "大会",
        targetPinyin = "dàhuì",
        correctAnswer = "dahui",
        keyboardKeys = listOf("d", "a", "h", "u", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "大会"
    ),

    Exercise(
        id = "u157_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkumpul",
        sentenceWithBlank = "集合 (________)",
        targetHanzi = "集合",
        targetPinyin = "jíhé",
        correctAnswer = "jihe",
        keyboardKeys = listOf("j", "i", "h", "e", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "集合"
    ),

    Exercise(
        id = "u157_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 早上 八点 集合。",
        targetPinyin = "Dàjiā zǎoshang bādiǎn jíhé.",
        targetTranslation = "Semuanya berkumpul pukul delapan pagi.",
        correctAnswer = "Semuanya berkumpul pukul delapan pagi.",
        audioToSpeak = "大家早上八点集合。",
        options = listOf(
            "Semuanya berkumpul pukul delapan pagi.",
            "Besok pagi ada rapat umum yang penting.",
            "Setelah rapat selesai semuanya berfoto bersama.",
            "Tim kami sangat unggul."
        )
    ),

    Exercise(
        id = "u157_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 一起 合影 吧！",
        targetPinyin = "Wǒmen yìqǐ héyǐng ba!",
        targetTranslation = "Ayo kita foto bersama!",
        correctAnswer = "Ayo kita foto bersama!",
        illustrationRes = 0,
        audioToSpeak = "我们一起合影吧！",
        options = listOf(
            "Ayo kita foto bersama!",
            "Mari kita bekerja sama.",
            "Terima kasih atas dukungan dan koordinasi semuanya.",
            "Tim ini bekerja sama dengan sangat baik."
        )
    ),

    Exercise(
        id = "u157_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semuanya berkumpul pukul delapan pagi.",
        targetHanzi = "大家 早上 八点 集合。",
        targetPinyin = "Dàjiā zǎoshang bādiǎn jíhé.",
        wordChips = listOf("大家:Dàjiā", "八点:bādiǎn", "早上:zǎoshang", "集合。:jíhé."),
        correctAnswer = "大家,早上,八点,集合。",
        illustrationRes = 0,
        audioToSpeak = "大家早上八点集合。"
    ),

    Exercise(
        id = "u157_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo kita foto bersama!",
        targetHanzi = "我们 一起 合影 吧！",
        targetPinyin = "Wǒmen yìqǐ héyǐng ba!",
        wordChips = listOf("合影:héyǐng", "我们:Wǒmen", "吧！:ba!", "一起:yìqǐ"),
        correctAnswer = "我们,一起,合影,吧！",
        audioToSpeak = "我们一起合影吧！"
    )
)

val bab157Stage2Part2Exercises = listOf(
    Exercise(
        id = "u157_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集合",
        targetPinyin = "jíhé",
        targetTranslation = "Berkumpul",
        correctAnswer = "Berkumpul",
        audioToSpeak = "集合",
        pictureOptions = listOf(
            PictureOption("u157_s2_p2_opt1_1", "Berkumpul", "", R.drawable.art_fam_home, true),
            PictureOption("u157_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u157_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u157_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u157_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合影",
        targetPinyin = "héyǐng",
        targetTranslation = "Foto bersama",
        correctAnswer = "Foto bersama",
        audioToSpeak = "合影",
        pictureOptions = listOf(
            PictureOption("u157_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u157_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u157_s2_p2_opt2_1", "Foto bersama", "", R.drawable.art_digi_camera, true),
            PictureOption("u157_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u157_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大会",
        targetPinyin = "dàhuì",
        targetTranslation = "Konferensi / rapat umum",
        correctAnswer = "Konferensi / rapat umum",
        audioToSpeak = "大会",
        pictureOptions = listOf(
            PictureOption("u157_s2_p2_q3_pc1_opt3", "Konferensi / rapat umum", "", R.drawable.art_social_discussion, true),
            PictureOption("u157_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u157_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u157_s2_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u157_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s2_p2_m3_1", "大会", "dàhuì", "Konferensi / rapat umum"),
            MatchPairItem("u157_s2_p2_m3_2", "集合", "jíhé", "Berkumpul"),
            MatchPairItem("u157_s2_p2_m3_3", "合影", "héyǐng", "Foto bersama")
        )
    ),

    Exercise(
        id = "u157_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berkumpul",
        sentenceWithBlank = "集合 (________)",
        targetHanzi = "集合",
        targetPinyin = "jíhé",
        correctAnswer = "jihe",
        keyboardKeys = listOf("j", "i", "h", "e", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "集合"
    ),

    Exercise(
        id = "u157_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Foto bersama",
        sentenceWithBlank = "合影 (________)",
        targetHanzi = "合影",
        targetPinyin = "héyǐng",
        correctAnswer = "heying",
        keyboardKeys = listOf("h", "e", "y", "i", "n", "g", "a", "o", "u", "s", "t", "l"),
        audioToSpeak = "合影"
    ),

    Exercise(
        id = "u157_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 上午 有 一个 重要 大会。",
        targetPinyin = "Míngtiān shàngwǔ yǒu yígè zhòngyào dàhuì.",
        targetTranslation = "Besok pagi ada rapat umum yang penting.",
        correctAnswer = "Besok pagi ada rapat umum yang penting.",
        audioToSpeak = "明天上午有一个重要大会。",
        options = listOf(
            "Besok pagi ada rapat umum yang penting.",
            "Setelah rapat selesai semuanya berfoto bersama.",
            "Tim kami sangat unggul.",
            "Mari kita bekerja sama."
        )
    ),

    Exercise(
        id = "u157_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大会 结束 后 大家 一起 合影。",
        targetPinyin = "Dàhuì jiéshù hòu dàjiā yìqǐ héyǐng.",
        targetTranslation = "Setelah rapat selesai semuanya berfoto bersama.",
        correctAnswer = "Setelah rapat selesai semuanya berfoto bersama.",
        illustrationRes = 0,
        audioToSpeak = "大会结束后大家一起合影。",
        options = listOf(
            "Setelah rapat selesai semuanya berfoto bersama.",
            "Terima kasih atas dukungan dan koordinasi semuanya.",
            "Tim ini bekerja sama dengan sangat baik.",
            "Tolong tutup bukunya."
        )
    ),

    Exercise(
        id = "u157_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi ada rapat umum yang penting.",
        targetHanzi = "明天 上午 有 一个 重要 大会。",
        targetPinyin = "Míngtiān shàngwǔ yǒu yígè zhòngyào dàhuì.",
        wordChips = listOf("一个:yígè", "有:yǒu", "明天:Míngtiān", "大会。:dàhuì.", "重要:zhòngyào", "上午:shàngwǔ"),
        correctAnswer = "明天,上午,有,一个,重要,大会。",
        illustrationRes = 0,
        audioToSpeak = "明天上午有一个重要大会。"
    ),

    Exercise(
        id = "u157_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah rapat selesai semuanya berfoto bersama.",
        targetHanzi = "大会 结束 后 大家 一起 合影。",
        targetPinyin = "Dàhuì jiéshù hòu dàjiā yìqǐ héyǐng.",
        wordChips = listOf("结束:jiéshù", "后:hòu", "合影。:héyǐng.", "大会:Dàhuì", "大家:dàjiā", "一起:yìqǐ"),
        correctAnswer = "大会,结束,后,大家,一起,合影。",
        audioToSpeak = "大会结束后大家一起合影。"
    )
)
