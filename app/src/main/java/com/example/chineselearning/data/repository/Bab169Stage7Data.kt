package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage7Part1Exercises = listOf(
    Exercise(
        id = "u169_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爱吃番茄。",
        targetPinyin = "Wǒ ài chī fānqié.",
        targetTranslation = "Saya suka makan tomat.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爱:ài", "番茄。:fānqié.", "吃:chī", "我:Wǒ"),
        correctAnswer = "我,爱,吃,番茄。",
        audioToSpeak = "我爱吃番茄。"
    ),
    Exercise(
        id = "u169_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请盖好盖子。",
        targetPinyin = "Qǐng gài hǎo gàizi.",
        targetTranslation = "Silakan tutup rapat tutupnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "盖:gài", "盖子。:gàizi.", "好:hǎo"),
        correctAnswer = "请,盖,好,盖子。",
        audioToSpeak = "请盖好盖子。"
    ),
    Exercise(
        id = "u169_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爱吃番茄。",
        targetPinyin = "Wǒ ài chī fānqié.",
        targetTranslation = "Saya suka makan tomat.",
        sentenceWithBlank = "____ 爱 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "番茄。:fānqié.", "爱:ài", "吃:chī"),
        correctAnswer = "我,番茄。",
        audioToSpeak = "我爱吃番茄。"
    ),
    Exercise(
        id = "u169_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请盖好盖子。",
        targetPinyin = "Qǐng gài hǎo gàizi.",
        targetTranslation = "Silakan tutup rapat tutupnya.",
        sentenceWithBlank = "____ 盖 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "盖子。:gàizi.", "盖:gài", "好:hǎo"),
        correctAnswer = "请,盖子。",
        audioToSpeak = "请盖好盖子。"
    ),
    Exercise(
        id = "u169_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "番茄",
        targetPinyin = "fānqié",
        targetTranslation = "Tomat",
        correctAnswer = "Tomat",
        audioToSpeak = "番茄",
        pictureOptions = listOf(
            PictureOption("u169_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u169_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s7_p1_opt1_1", "Tomat", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u169_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "切",
        targetPinyin = "qiē",
        targetTranslation = "Memotong",
        correctAnswer = "Memotong",
        audioToSpeak = "切",
        pictureOptions = listOf(
            PictureOption("u169_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u169_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u169_s7_p1_opt2_1", "Memotong", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u169_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盖",
        targetPinyin = "gài",
        targetTranslation = "Tutup / menutup / membangun",
        correctAnswer = "Tutup / menutup / membangun",
        audioToSpeak = "盖",
        pictureOptions = listOf(
            PictureOption("u169_s7_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s7_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s7_p1_q3_pc1_opt3", "Tutup / menutup / membangun", "", R.drawable.art_log_question, true),
            PictureOption("u169_s7_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u169_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s7_p1_m3_1", "番茄", "fānqié", "Tomat"),
            MatchPairItem("u169_s7_p1_m3_2", "切", "qiē", "Memotong"),
            MatchPairItem("u169_s7_p1_m3_3", "盖", "gài", "Tutup / menutup / membangun")
        )
    ),

    Exercise(
        id = "u169_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tomat",
        sentenceWithBlank = "番茄 (________)",
        targetHanzi = "番茄",
        targetPinyin = "fānqié",
        correctAnswer = "fanqie",
        keyboardKeys = listOf("f", "a", "n", "q", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "番茄"
    ),

    Exercise(
        id = "u169_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memotong",
        sentenceWithBlank = "切 (________)",
        targetHanzi = "切",
        targetPinyin = "qiē",
        correctAnswer = "qie",
        keyboardKeys = listOf("q", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "切"
    ),

    Exercise(
        id = "u169_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爱 吃 番茄。",
        targetPinyin = "Wǒ ài chī fānqié.",
        targetTranslation = "Saya suka makan tomat.",
        correctAnswer = "Saya suka makan tomat.",
        audioToSpeak = "我爱吃番茄。",
        options = listOf(
            "Saya suka makan tomat.",
            "Artikel ini masih perlu direvisi lagi.",
            "Nilai akan diumumkan besok.",
            "Tahun baru akan segera tiba."
        )
    ),

    Exercise(
        id = "u169_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 盖 好 盖子。",
        targetPinyin = "Qǐng gài hǎo gàizi.",
        targetTranslation = "Silakan tutup rapat tutupnya.",
        correctAnswer = "Silakan tutup rapat tutupnya.",
        illustrationRes = 0,
        audioToSpeak = "请盖好盖子。",
        options = listOf(
            "Silakan tutup rapat tutupnya.",
            "Dia dan suaminya membeli apartemen baru.",
            "Saya suka makan tomat.",
            "Ibu sedang memotong tomat di dapur."
        )
    ),

    Exercise(
        id = "u169_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka makan tomat.",
        targetHanzi = "我 爱 吃 番茄。",
        targetPinyin = "Wǒ ài chī fānqié.",
        wordChips = listOf("爱:ài", "番茄。:fānqié.", "吃:chī", "我:Wǒ"),
        correctAnswer = "我,爱,吃,番茄。",
        illustrationRes = 0,
        audioToSpeak = "我爱吃番茄。"
    ),

    Exercise(
        id = "u169_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tutup rapat tutupnya.",
        targetHanzi = "请 盖 好 盖子。",
        targetPinyin = "Qǐng gài hǎo gàizi.",
        wordChips = listOf("请:Qǐng", "盖:gài", "盖子。:gàizi.", "好:hǎo"),
        correctAnswer = "请,盖,好,盖子。",
        audioToSpeak = "请盖好盖子。"
    )
)

val bab169Stage7Part2Exercises = listOf(
    Exercise(
        id = "u169_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "切",
        targetPinyin = "qiē",
        targetTranslation = "Memotong",
        correctAnswer = "Memotong",
        audioToSpeak = "切",
        pictureOptions = listOf(
            PictureOption("u169_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u169_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u169_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u169_s7_p2_opt1_1", "Memotong", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u169_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盖",
        targetPinyin = "gài",
        targetTranslation = "Tutup / menutup / membangun",
        correctAnswer = "Tutup / menutup / membangun",
        audioToSpeak = "盖",
        pictureOptions = listOf(
            PictureOption("u169_s7_p2_opt2_1", "Tutup / menutup / membangun", "", R.drawable.art_log_question, true),
            PictureOption("u169_s7_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u169_s7_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u169_s7_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u169_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "番茄",
        targetPinyin = "fānqié",
        targetTranslation = "Tomat",
        correctAnswer = "Tomat",
        audioToSpeak = "番茄",
        pictureOptions = listOf(
            PictureOption("u169_s7_p2_q3_pc1_opt4", "Tomat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u169_s7_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u169_s7_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u169_s7_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u169_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s7_p2_m3_1", "番茄", "fānqié", "Tomat"),
            MatchPairItem("u169_s7_p2_m3_2", "切", "qiē", "Memotong"),
            MatchPairItem("u169_s7_p2_m3_3", "盖", "gài", "Tutup / menutup / membangun")
        )
    ),

    Exercise(
        id = "u169_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memotong",
        sentenceWithBlank = "切 (________)",
        targetHanzi = "切",
        targetPinyin = "qiē",
        correctAnswer = "qie",
        keyboardKeys = listOf("q", "i", "e", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "切"
    ),

    Exercise(
        id = "u169_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tutup / menutup / membangun",
        sentenceWithBlank = "盖 (________)",
        targetHanzi = "盖",
        targetPinyin = "gài",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "盖"
    ),

    Exercise(
        id = "u169_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 正在 厨房 里 切 番茄。",
        targetPinyin = "Māma zhèngzài chúfáng lǐ qiē fānqié.",
        targetTranslation = "Ibu sedang memotong tomat di dapur.",
        correctAnswer = "Ibu sedang memotong tomat di dapur.",
        audioToSpeak = "妈妈正在厨房里切番茄。",
        options = listOf(
            "Ibu sedang memotong tomat di dapur.",
            "Nilai akan diumumkan besok.",
            "Tahun baru akan segera tiba.",
            "Kita bisa berbagi bersama materi belajar ini."
        )
    ),

    Exercise(
        id = "u169_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 很冷， 睡觉 要 盖 被子。",
        targetPinyin = "Wǎnshang hěnlěng, shuìjiào yào gài bèizi.",
        targetTranslation = "Malam sangat dingin, tidur harus pakai selimut.",
        correctAnswer = "Malam sangat dingin, tidur harus pakai selimut.",
        illustrationRes = 0,
        audioToSpeak = "晚上很冷，睡觉要盖被子。",
        options = listOf(
            "Malam sangat dingin, tidur harus pakai selimut.",
            "Saya suka makan tomat.",
            "Silakan tutup rapat tutupnya.",
            "Ibu sedang memotong tomat di dapur."
        )
    ),

    Exercise(
        id = "u169_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sedang memotong tomat di dapur.",
        targetHanzi = "妈妈 正在 厨房 里 切 番茄。",
        targetPinyin = "Māma zhèngzài chúfáng lǐ qiē fānqié.",
        wordChips = listOf("切:qiē", "番茄。:fānqié.", "厨房:chúfáng", "里:lǐ", "正在:zhèngzài", "妈妈:Māma"),
        correctAnswer = "妈妈,正在,厨房,里,切,番茄。",
        illustrationRes = 0,
        audioToSpeak = "妈妈正在厨房里切番茄。"
    ),

    Exercise(
        id = "u169_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam sangat dingin, tidur harus pakai selimut.",
        targetHanzi = "晚上 很冷， 睡觉 要 盖 被子。",
        targetPinyin = "Wǎnshang hěnlěng, shuìjiào yào gài bèizi.",
        wordChips = listOf("很冷，:hěnlěng,", "盖:gài", "晚上:Wǎnshang", "睡觉:shuìjiào", "要:yào", "被子。:bèizi."),
        correctAnswer = "晚上,很冷，,睡觉,要,盖,被子。",
        audioToSpeak = "晚上很冷，睡觉要盖被子。"
    )
)
