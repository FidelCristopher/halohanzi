package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage6Part1Exercises = listOf(
    Exercise(
        id = "u146_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去博物馆。",
        targetPinyin = "Wǒmen qù bówùguǎn.",
        targetTranslation = "Kami pergi ke museum.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "博物馆。:bówùguǎn.", "去:qù"),
        correctAnswer = "我们,去,博物馆。",
        audioToSpeak = "我们去博物馆。"
    ),
    Exercise(
        id = "u146_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子上幼儿园了。",
        targetPinyin = "Háizi shàng yòu’éryuán le.",
        targetTranslation = "Anak itu sudah masuk taman kanak-kanak.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "幼儿园:yòu’éryuán", "孩子:Háizi", "上:shàng"),
        correctAnswer = "孩子,上,幼儿园,了。",
        audioToSpeak = "孩子上幼儿园了。"
    ),
    Exercise(
        id = "u146_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去博物馆。",
        targetPinyin = "Wǒmen qù bówùguǎn.",
        targetTranslation = "Kami pergi ke museum.",
        sentenceWithBlank = "____ 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "博物馆。:bówùguǎn.", "去:qù", "了。:le."),
        correctAnswer = "我们,博物馆。",
        audioToSpeak = "我们去博物馆。"
    ),
    Exercise(
        id = "u146_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子上幼儿园了。",
        targetPinyin = "Háizi shàng yòu’éryuán le.",
        targetTranslation = "Anak itu sudah masuk taman kanak-kanak.",
        sentenceWithBlank = "____ 上 幼儿园 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "了。:le.", "幼儿园:yòu’éryuán", "上:shàng"),
        correctAnswer = "孩子,了。",
        audioToSpeak = "孩子上幼儿园了。"
    ),
    Exercise(
        id = "u146_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博物馆",
        targetPinyin = "bówùguǎn",
        targetTranslation = "Museum",
        correctAnswer = "Museum",
        audioToSpeak = "博物馆",
        pictureOptions = listOf(
            PictureOption("u146_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u146_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u146_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u146_s6_p1_opt1_1", "Museum", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u146_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幼儿园",
        targetPinyin = "yòu’éryuán",
        targetTranslation = "Taman kanak-kanak",
        correctAnswer = "Taman kanak-kanak",
        audioToSpeak = "幼儿园",
        pictureOptions = listOf(
            PictureOption("u146_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s6_p1_opt2_1", "Taman kanak-kanak", "", R.drawable.art_nature_flower, true),
            PictureOption("u146_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s6_p1_opt2_4", "bunga", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u146_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲究",
        targetPinyin = "jiǎngjiu",
        targetTranslation = "Mengutamakan detail / halus",
        correctAnswer = "Mengutamakan detail / halus",
        audioToSpeak = "讲究",
        pictureOptions = listOf(
            PictureOption("u146_s6_p1_q3_pc1_opt1", "Mengutamakan detail / halus", "", R.drawable.art_action_eat, true),
            PictureOption("u146_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u146_s6_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u146_s6_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u146_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s6_p1_m3_1", "博物馆", "bówùguǎn", "Museum"),
            MatchPairItem("u146_s6_p1_m3_2", "幼儿园", "yòu’éryuán", "Taman kanak-kanak"),
            MatchPairItem("u146_s6_p1_m3_3", "讲究", "jiǎngjiu", "Mengutamakan detail / halus")
        )
    ),

    Exercise(
        id = "u146_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Museum",
        sentenceWithBlank = "博物馆 (________)",
        targetHanzi = "博物馆",
        targetPinyin = "bówùguǎn",
        correctAnswer = "bowuguan",
        keyboardKeys = listOf("b", "o", "w", "u", "g", "a", "n", "e", "i", "h", "s", "t"),
        audioToSpeak = "博物馆"
    ),

    Exercise(
        id = "u146_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Taman kanak-kanak",
        sentenceWithBlank = "幼儿园 (________)",
        targetHanzi = "幼儿园",
        targetPinyin = "yòu’éryuán",
        correctAnswer = "youeryuan",
        keyboardKeys = listOf("y", "o", "u", "e", "r", "a", "n", "i", "g", "h", "s", "t"),
        audioToSpeak = "幼儿园"
    ),

    Exercise(
        id = "u146_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 博物馆。",
        targetPinyin = "Wǒmen qù bówùguǎn.",
        targetTranslation = "Kami pergi ke museum.",
        correctAnswer = "Kami pergi ke museum.",
        audioToSpeak = "我们去博物馆。",
        options = listOf(
            "Kami pergi ke museum.",
            "Saya suka belajar filsafat.",
            "Konferensi akademik kali ini sangat sukses.",
            "Banyak sarjana ikut dalam diskusi."
        )
    ),

    Exercise(
        id = "u146_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 上 幼儿园 了。",
        targetPinyin = "Háizi shàng yòu’éryuán le.",
        targetTranslation = "Anak itu sudah masuk taman kanak-kanak.",
        correctAnswer = "Anak itu sudah masuk taman kanak-kanak.",
        illustrationRes = 0,
        audioToSpeak = "孩子上幼儿园了。",
        options = listOf(
            "Anak itu sudah masuk taman kanak-kanak.",
            "Kami pergi ke museum.",
            "Dia sangat memperhatikan detail saat berpakaian.",
            "Akhir pekan saya ajak anak ke museum."
        )
    ),

    Exercise(
        id = "u146_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami pergi ke museum.",
        targetHanzi = "我们 去 博物馆。",
        targetPinyin = "Wǒmen qù bówùguǎn.",
        wordChips = listOf("我们:Wǒmen", "博物馆。:bówùguǎn.", "去:qù"),
        correctAnswer = "我们,去,博物馆。",
        illustrationRes = 0,
        audioToSpeak = "我们去博物馆。"
    ),

    Exercise(
        id = "u146_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak itu sudah masuk taman kanak-kanak.",
        targetHanzi = "孩子 上 幼儿园 了。",
        targetPinyin = "Háizi shàng yòu’éryuán le.",
        wordChips = listOf("了。:le.", "幼儿园:yòu’éryuán", "孩子:Háizi", "上:shàng"),
        correctAnswer = "孩子,上,幼儿园,了。",
        audioToSpeak = "孩子上幼儿园了。"
    )
)

val bab146Stage6Part2Exercises = listOf(
    Exercise(
        id = "u146_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幼儿园",
        targetPinyin = "yòu’éryuán",
        targetTranslation = "Taman kanak-kanak",
        correctAnswer = "Taman kanak-kanak",
        audioToSpeak = "幼儿园",
        pictureOptions = listOf(
            PictureOption("u146_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u146_s6_p2_opt1_1", "Taman kanak-kanak", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u146_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲究",
        targetPinyin = "jiǎngjiu",
        targetTranslation = "Mengutamakan detail / halus",
        correctAnswer = "Mengutamakan detail / halus",
        audioToSpeak = "讲究",
        pictureOptions = listOf(
            PictureOption("u146_s6_p2_opt2_1", "Mengutamakan detail / halus", "", R.drawable.art_action_eat, true),
            PictureOption("u146_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u146_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u146_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u146_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博物馆",
        targetPinyin = "bówùguǎn",
        targetTranslation = "Museum",
        correctAnswer = "Museum",
        audioToSpeak = "博物馆",
        pictureOptions = listOf(
            PictureOption("u146_s6_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u146_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u146_s6_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u146_s6_p2_q3_pc1_opt2", "Museum", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u146_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s6_p2_m3_1", "博物馆", "bówùguǎn", "Museum"),
            MatchPairItem("u146_s6_p2_m3_2", "幼儿园", "yòu’éryuán", "Taman kanak-kanak"),
            MatchPairItem("u146_s6_p2_m3_3", "讲究", "jiǎngjiu", "Mengutamakan detail / halus")
        )
    ),

    Exercise(
        id = "u146_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Taman kanak-kanak",
        sentenceWithBlank = "幼儿园 (________)",
        targetHanzi = "幼儿园",
        targetPinyin = "yòu’éryuán",
        correctAnswer = "youeryuan",
        keyboardKeys = listOf("y", "o", "u", "e", "r", "a", "n", "i", "g", "h", "s", "t"),
        audioToSpeak = "幼儿园"
    ),

    Exercise(
        id = "u146_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengutamakan detail / halus",
        sentenceWithBlank = "讲究 (________)",
        targetHanzi = "讲究",
        targetPinyin = "jiǎngjiu",
        correctAnswer = "jiangjiu",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "u", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "讲究"
    ),

    Exercise(
        id = "u146_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 穿 衣服 很 讲究。",
        targetPinyin = "Tā chuān yīfu hěn jiǎngjiu.",
        targetTranslation = "Dia sangat memperhatikan detail saat berpakaian.",
        correctAnswer = "Dia sangat memperhatikan detail saat berpakaian.",
        audioToSpeak = "她穿衣服很讲究。",
        options = listOf(
            "Dia sangat memperhatikan detail saat berpakaian.",
            "Konferensi akademik kali ini sangat sukses.",
            "Banyak sarjana ikut dalam diskusi.",
            "Kakak laki-laki seorang insinyur."
        )
    ),

    Exercise(
        id = "u146_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 带 孩子 去 博物馆。",
        targetPinyin = "Zhōumò wǒ dài háizi qù bówùguǎn.",
        targetTranslation = "Akhir pekan saya ajak anak ke museum.",
        correctAnswer = "Akhir pekan saya ajak anak ke museum.",
        illustrationRes = 0,
        audioToSpeak = "周末我带孩子去博物馆。",
        options = listOf(
            "Akhir pekan saya ajak anak ke museum.",
            "Anak itu sudah masuk taman kanak-kanak.",
            "Dia sangat memperhatikan detail saat berpakaian.",
            "Jangan halangi jalan saya."
        )
    ),

    Exercise(
        id = "u146_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat memperhatikan detail saat berpakaian.",
        targetHanzi = "她 穿 衣服 很 讲究。",
        targetPinyin = "Tā chuān yīfu hěn jiǎngjiu.",
        wordChips = listOf("她:Tā", "很:hěn", "讲究。:jiǎngjiu.", "衣服:yīfu", "穿:chuān"),
        correctAnswer = "她,穿,衣服,很,讲究。",
        illustrationRes = 0,
        audioToSpeak = "她穿衣服很讲究。"
    ),

    Exercise(
        id = "u146_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya ajak anak ke museum.",
        targetHanzi = "周末 我 带 孩子 去 博物馆。",
        targetPinyin = "Zhōumò wǒ dài háizi qù bówùguǎn.",
        wordChips = listOf("孩子:háizi", "带:dài", "周末:Zhōumò", "博物馆。:bówùguǎn.", "我:wǒ", "去:qù"),
        correctAnswer = "周末,我,带,孩子,去,博物馆。",
        audioToSpeak = "周末我带孩子去博物馆。"
    )
)
