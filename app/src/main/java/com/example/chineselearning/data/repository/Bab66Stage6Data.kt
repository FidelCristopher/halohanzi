package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab66Stage6Part1Exercises = listOf(
    Exercise(
        id = "u66_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝贺你成功！",
        targetPinyin = "Zhùhè nǐ chénggōng!",
        targetTranslation = "Selamat atas keberhasilanmu!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "成功！:chénggōng!", "祝贺:Zhùhè"),
        correctAnswer = "祝贺,你,成功！",
        audioToSpeak = "祝贺你成功！"
    ),
    Exercise(
        id = "u66_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里价格很低。",
        targetPinyin = "Zhèlǐ jiàgé hěn dī.",
        targetTranslation = "Harga di sini sangat rendah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("价格:jiàgé", "低。:dī.", "这里:Zhèlǐ", "很:hěn"),
        correctAnswer = "这里,价格,很,低。",
        audioToSpeak = "这里价格很低。"
    ),
    Exercise(
        id = "u66_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝贺你成功！",
        targetPinyin = "Zhùhè nǐ chénggōng!",
        targetTranslation = "Selamat atas keberhasilanmu!",
        sentenceWithBlank = "____ 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝贺:Zhùhè", "成功！:chénggōng!", "你:nǐ", "价格:jiàgé"),
        correctAnswer = "祝贺,成功！",
        audioToSpeak = "祝贺你成功！"
    ),
    Exercise(
        id = "u66_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里价格很低。",
        targetPinyin = "Zhèlǐ jiàgé hěn dī.",
        targetTranslation = "Harga di sini sangat rendah.",
        sentenceWithBlank = "____ 价格 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "低。:dī.", "价格:jiàgé", "很:hěn"),
        correctAnswer = "这里,低。",
        audioToSpeak = "这里价格很低。"
    ),
    Exercise(
        id = "u66_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大大",
        targetPinyin = "dàdà",
        targetTranslation = "Secara signifikan",
        correctAnswer = "Secara signifikan",
        audioToSpeak = "大大",
        pictureOptions = listOf(
            PictureOption("u66_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u66_s6_p1_opt1_1", "Secara signifikan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u66_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u66_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低",
        targetPinyin = "dī",
        targetTranslation = "Rendah",
        correctAnswer = "Rendah",
        audioToSpeak = "低",
        pictureOptions = listOf(
            PictureOption("u66_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u66_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u66_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u66_s6_p1_opt2_1", "Rendah", "", R.drawable.art_pos_down, true)
        )
    ),

    Exercise(
        id = "u66_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝贺",
        targetPinyin = "zhùhè",
        targetTranslation = "Mengucapkan selamat",
        correctAnswer = "Mengucapkan selamat",
        audioToSpeak = "祝贺",
        pictureOptions = listOf(
            PictureOption("u66_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u66_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u66_s6_p1_q3_pc1_opt1", "Mengucapkan selamat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u66_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u66_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s6_p1_m3_1", "大大", "dàdà", "Secara signifikan"),
            MatchPairItem("u66_s6_p1_m3_2", "低", "dī", "Rendah"),
            MatchPairItem("u66_s6_p1_m3_3", "祝贺", "zhùhè", "Mengucapkan selamat")
        )
    ),

    Exercise(
        id = "u66_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Secara signifikan",
        sentenceWithBlank = "大大 (________)",
        targetHanzi = "大大",
        targetPinyin = "dàdà",
        correctAnswer = "dada",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "大大"
    ),

    Exercise(
        id = "u66_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rendah",
        sentenceWithBlank = "低 (________)",
        targetHanzi = "低",
        targetPinyin = "dī",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "低"
    ),

    Exercise(
        id = "u66_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝贺 你 成功！",
        targetPinyin = "Zhùhè nǐ chénggōng!",
        targetTranslation = "Selamat atas keberhasilanmu!",
        correctAnswer = "Selamat atas keberhasilanmu!",
        audioToSpeak = "祝贺你成功！",
        options = listOf(
            "Selamat atas keberhasilanmu!",
            "Ini sangat praktis.",
            "Uang ini digunakan untuk membeli peralatan baru.",
            "Kita harus mempertimbangkan kondisi nyata."
        )
    ),

    Exercise(
        id = "u66_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 价格 很 低。",
        targetPinyin = "Zhèlǐ jiàgé hěn dī.",
        targetTranslation = "Harga di sini sangat rendah.",
        correctAnswer = "Harga di sini sangat rendah.",
        illustrationRes = 0,
        audioToSpeak = "这里价格很低。",
        options = listOf(
            "Harga di sini sangat rendah.",
            "Selamat atas keberhasilanmu!",
            "Efisiensi kita meningkat secara signifikan.",
            "Semua orang mengucapkan selamat karena dia mendapat kerja."
        )
    ),

    Exercise(
        id = "u66_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat atas keberhasilanmu!",
        targetHanzi = "祝贺 你 成功！",
        targetPinyin = "Zhùhè nǐ chénggōng!",
        wordChips = listOf("你:nǐ", "成功！:chénggōng!", "祝贺:Zhùhè"),
        correctAnswer = "祝贺,你,成功！",
        illustrationRes = 0,
        audioToSpeak = "祝贺你成功！"
    ),

    Exercise(
        id = "u66_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harga di sini sangat rendah.",
        targetHanzi = "这里 价格 很 低。",
        targetPinyin = "Zhèlǐ jiàgé hěn dī.",
        wordChips = listOf("价格:jiàgé", "低。:dī.", "这里:Zhèlǐ", "很:hěn"),
        correctAnswer = "这里,价格,很,低。",
        audioToSpeak = "这里价格很低。"
    )
)

val bab66Stage6Part2Exercises = listOf(
    Exercise(
        id = "u66_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "低",
        targetPinyin = "dī",
        targetTranslation = "Rendah",
        correctAnswer = "Rendah",
        audioToSpeak = "低",
        pictureOptions = listOf(
            PictureOption("u66_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u66_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u66_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u66_s6_p2_opt1_1", "Rendah", "", R.drawable.art_pos_down, true)
        )
    ),

    Exercise(
        id = "u66_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝贺",
        targetPinyin = "zhùhè",
        targetTranslation = "Mengucapkan selamat",
        correctAnswer = "Mengucapkan selamat",
        audioToSpeak = "祝贺",
        pictureOptions = listOf(
            PictureOption("u66_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u66_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u66_s6_p2_opt2_1", "Mengucapkan selamat", "", R.drawable.art_calendar_clock, true),
            PictureOption("u66_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u66_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大大",
        targetPinyin = "dàdà",
        targetTranslation = "Secara signifikan",
        correctAnswer = "Secara signifikan",
        audioToSpeak = "大大",
        pictureOptions = listOf(
            PictureOption("u66_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u66_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u66_s6_p2_q3_pc1_opt3", "Secara signifikan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u66_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u66_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s6_p2_m3_1", "大大", "dàdà", "Secara signifikan"),
            MatchPairItem("u66_s6_p2_m3_2", "低", "dī", "Rendah"),
            MatchPairItem("u66_s6_p2_m3_3", "祝贺", "zhùhè", "Mengucapkan selamat")
        )
    ),

    Exercise(
        id = "u66_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rendah",
        sentenceWithBlank = "低 (________)",
        targetHanzi = "低",
        targetPinyin = "dī",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "低"
    ),

    Exercise(
        id = "u66_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengucapkan selamat",
        sentenceWithBlank = "祝贺 (________)",
        targetHanzi = "祝贺",
        targetPinyin = "zhùhè",
        correctAnswer = "zhuhe",
        keyboardKeys = listOf("z", "h", "u", "e", "a", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "祝贺"
    ),

    Exercise(
        id = "u66_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们的 效率 大大 提高 了。",
        targetPinyin = "Wǒmende xiàolǜ dàdà tígāo le.",
        targetTranslation = "Efisiensi kita meningkat secara signifikan.",
        correctAnswer = "Efisiensi kita meningkat secara signifikan.",
        audioToSpeak = "我们的效率大大提高了。",
        options = listOf(
            "Efisiensi kita meningkat secara signifikan.",
            "Uang ini digunakan untuk membeli peralatan baru.",
            "Kita harus mempertimbangkan kondisi nyata.",
            "Saya pergi mengirim surat."
        )
    ),

    Exercise(
        id = "u66_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 祝贺 他 找到 工作。",
        targetPinyin = "Dàjiā dōu zhùhè tā zhǎodào gōngzuò.",
        targetTranslation = "Semua orang mengucapkan selamat karena dia mendapat kerja.",
        correctAnswer = "Semua orang mengucapkan selamat karena dia mendapat kerja.",
        illustrationRes = 0,
        audioToSpeak = "大家都祝贺他找到工作。",
        options = listOf(
            "Semua orang mengucapkan selamat karena dia mendapat kerja.",
            "Harga di sini sangat rendah.",
            "Efisiensi kita meningkat secara signifikan.",
            "Jangan berteriak keras."
        )
    ),

    Exercise(
        id = "u66_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Efisiensi kita meningkat secara signifikan.",
        targetHanzi = "我们的 效率 大大 提高 了。",
        targetPinyin = "Wǒmende xiàolǜ dàdà tígāo le.",
        wordChips = listOf("了。:le.", "我们的:Wǒmende", "效率:xiàolǜ", "提高:tígāo", "大大:dàdà"),
        correctAnswer = "我们的,效率,大大,提高,了。",
        illustrationRes = 0,
        audioToSpeak = "我们的效率大大提高了。"
    ),

    Exercise(
        id = "u66_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang mengucapkan selamat karena dia mendapat kerja.",
        targetHanzi = "大家 都 祝贺 他 找到 工作。",
        targetPinyin = "Dàjiā dōu zhùhè tā zhǎodào gōngzuò.",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "找到:zhǎodào", "工作。:gōngzuò.", "他:tā", "祝贺:zhùhè"),
        correctAnswer = "大家,都,祝贺,他,找到,工作。",
        audioToSpeak = "大家都祝贺他找到工作。"
    )
)
