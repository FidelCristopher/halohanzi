package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab116Stage7Part1Exercises = listOf(
    Exercise(
        id = "u116_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "邮局在学校前面。",
        targetPinyin = "Yóujú zài xuéxiào qiánmiàn.",
        targetTranslation = "Kantor pos ada di depan sekolah.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学校:xuéxiào", "在:zài", "前面。:qiánmiàn.", "邮局:Yóujú"),
        correctAnswer = "邮局,在,学校,前面。",
        audioToSpeak = "邮局在学校前面。"
    ),
    Exercise(
        id = "u116_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我也在内吗？",
        targetPinyin = "Wǒ yě zàinèi ma?",
        targetTranslation = "Apakah saya juga termasuk?",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("也:yě", "吗？:ma?", "在内:zàinèi", "我:Wǒ"),
        correctAnswer = "我,也,在内,吗？",
        audioToSpeak = "我也在内吗？"
    ),
    Exercise(
        id = "u116_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "邮局在学校前面。",
        targetPinyin = "Yóujú zài xuéxiào qiánmiàn.",
        targetTranslation = "Kantor pos ada di depan sekolah.",
        sentenceWithBlank = "____ 在 学校 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("邮局:Yóujú", "前面。:qiánmiàn.", "学校:xuéxiào", "在:zài"),
        correctAnswer = "邮局,前面。",
        audioToSpeak = "邮局在学校前面。"
    ),
    Exercise(
        id = "u116_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我也在内吗？",
        targetPinyin = "Wǒ yě zàinèi ma?",
        targetTranslation = "Apakah saya juga termasuk?",
        sentenceWithBlank = "____ 也 在内 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "吗？:ma?", "也:yě", "在内:zàinèi"),
        correctAnswer = "我,吗？",
        audioToSpeak = "我也在内吗？"
    ),
    Exercise(
        id = "u116_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮局",
        targetPinyin = "yóujú",
        targetTranslation = "Kantor pos",
        correctAnswer = "Kantor pos",
        audioToSpeak = "邮局",
        pictureOptions = listOf(
            PictureOption("u116_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u116_s7_p1_opt1_1", "Kantor pos", "", R.drawable.art_work_office, true),
            PictureOption("u116_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u116_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u116_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在内",
        targetPinyin = "zàinèi",
        targetTranslation = "Termasuk / di dalam",
        correctAnswer = "Termasuk / di dalam",
        audioToSpeak = "在内",
        pictureOptions = listOf(
            PictureOption("u116_s7_p1_opt2_1", "Termasuk / di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u116_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u116_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u116_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u116_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s7_p1_m3_1", "邮局", "yóujú", "Kantor pos"),
            MatchPairItem("u116_s7_p1_m3_2", "在内", "zàinèi", "Termasuk / di dalam")
        )
    ),

    Exercise(
        id = "u116_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kantor pos",
        sentenceWithBlank = "邮局 (________)",
        targetHanzi = "邮局",
        targetPinyin = "yóujú",
        correctAnswer = "youju",
        keyboardKeys = listOf("y", "o", "u", "j", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "邮局"
    ),

    Exercise(
        id = "u116_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Termasuk / di dalam",
        sentenceWithBlank = "在内 (________)",
        targetHanzi = "在内",
        targetPinyin = "zàinèi",
        correctAnswer = "zainei",
        keyboardKeys = listOf("z", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "在内"
    ),

    Exercise(
        id = "u116_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邮局 在 学校 前面。",
        targetPinyin = "Yóujú zài xuéxiào qiánmiàn.",
        targetTranslation = "Kantor pos ada di depan sekolah.",
        correctAnswer = "Kantor pos ada di depan sekolah.",
        audioToSpeak = "邮局在学校前面。",
        options = listOf(
            "Kantor pos ada di depan sekolah.",
            "Kucing kecil suka duduk di atas ambang jendela.",
            "Kami sedang merenovasi rumah.",
            "Dekorasi kamar sangat bagus."
        )
    ),

    Exercise(
        id = "u116_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 也 在内 吗？",
        targetPinyin = "Wǒ yě zàinèi ma?",
        targetTranslation = "Apakah saya juga termasuk?",
        correctAnswer = "Apakah saya juga termasuk?",
        illustrationRes = 0,
        audioToSpeak = "我也在内吗？",
        options = listOf(
            "Apakah saya juga termasuk?",
            "Gudang besar ini menyimpan banyak buku.",
            "Kantor pos ada di depan sekolah.",
            "Sarapan juga termasuk di dalam biaya kamar."
        )
    ),

    Exercise(
        id = "u116_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kantor pos ada di depan sekolah.",
        targetHanzi = "邮局 在 学校 前面。",
        targetPinyin = "Yóujú zài xuéxiào qiánmiàn.",
        wordChips = listOf("学校:xuéxiào", "在:zài", "前面。:qiánmiàn.", "邮局:Yóujú"),
        correctAnswer = "邮局,在,学校,前面。",
        illustrationRes = 0,
        audioToSpeak = "邮局在学校前面。"
    ),

    Exercise(
        id = "u116_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah saya juga termasuk?",
        targetHanzi = "我 也 在内 吗？",
        targetPinyin = "Wǒ yě zàinèi ma?",
        wordChips = listOf("也:yě", "吗？:ma?", "在内:zàinèi", "我:Wǒ"),
        correctAnswer = "我,也,在内,吗？",
        audioToSpeak = "我也在内吗？"
    )
)

val bab116Stage7Part2Exercises = listOf(
    Exercise(
        id = "u116_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在内",
        targetPinyin = "zàinèi",
        targetTranslation = "Termasuk / di dalam",
        correctAnswer = "Termasuk / di dalam",
        audioToSpeak = "在内",
        pictureOptions = listOf(
            PictureOption("u116_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u116_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u116_s7_p2_opt1_1", "Termasuk / di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u116_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u116_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮局",
        targetPinyin = "yóujú",
        targetTranslation = "Kantor pos",
        correctAnswer = "Kantor pos",
        audioToSpeak = "邮局",
        pictureOptions = listOf(
            PictureOption("u116_s7_p2_q2_pc1_opt2", "Kantor pos", "", R.drawable.art_work_office, true),
            PictureOption("u116_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u116_s7_p2_q2_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u116_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u116_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u116_s7_p2_m2_1", "邮局", "yóujú", "Kantor pos"),
            MatchPairItem("u116_s7_p2_m2_2", "在内", "zàinèi", "Termasuk / di dalam")
        )
    ),

    Exercise(
        id = "u116_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Termasuk / di dalam",
        sentenceWithBlank = "在内 (________)",
        targetHanzi = "在内",
        targetPinyin = "zàinèi",
        correctAnswer = "zainei",
        keyboardKeys = listOf("z", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "在内"
    ),

    Exercise(
        id = "u116_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早饭 也 包含 在 房费 在内。",
        targetPinyin = "Zǎofàn yě bāohán zài fángfèi zàinèi.",
        targetTranslation = "Sarapan juga termasuk di dalam biaya kamar.",
        correctAnswer = "Sarapan juga termasuk di dalam biaya kamar.",
        audioToSpeak = "早饭也包含在房费在内。",
        options = listOf(
            "Sarapan juga termasuk di dalam biaya kamar.",
            "Kami sedang merenovasi rumah.",
            "Dekorasi kamar sangat bagus.",
            "Dia menghias kamarnya dengan bunga segar."
        )
    ),

    Exercise(
        id = "u116_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我下午 去 邮局 寄 一封 信。",
        targetPinyin = "Wǒxiàwǔ qù yóujú jì yìfēng xìn.",
        targetTranslation = "Sore ini saya pergi ke kantor pos mengirim sepucuk surat.",
        correctAnswer = "Sore ini saya pergi ke kantor pos mengirim sepucuk surat.",
        illustrationRes = 0,
        audioToSpeak = "我下午去邮局寄一封信。",
        options = listOf(
            "Sore ini saya pergi ke kantor pos mengirim sepucuk surat.",
            "Kantor pos ada di depan sekolah.",
            "Apakah saya juga termasuk?",
            "Sarapan juga termasuk di dalam biaya kamar."
        )
    ),

    Exercise(
        id = "u116_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sarapan juga termasuk di dalam biaya kamar.",
        targetHanzi = "早饭 也 包含 在 房费 在内。",
        targetPinyin = "Zǎofàn yě bāohán zài fángfèi zàinèi.",
        wordChips = listOf("在内。:zàinèi.", "在:zài", "也:yě", "包含:bāohán", "早饭:Zǎofàn", "房费:fángfèi"),
        correctAnswer = "早饭,也,包含,在,房费,在内。",
        illustrationRes = 0,
        audioToSpeak = "早饭也包含在房费在内。"
    ),

    Exercise(
        id = "u116_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore ini saya pergi ke kantor pos mengirim sepucuk surat.",
        targetHanzi = "我下午 去 邮局 寄 一封 信。",
        targetPinyin = "Wǒxiàwǔ qù yóujú jì yìfēng xìn.",
        wordChips = listOf("我下午:Wǒxiàwǔ", "一封:yìfēng", "邮局:yóujú", "寄:jì", "信。:xìn.", "去:qù"),
        correctAnswer = "我下午,去,邮局,寄,一封,信。",
        audioToSpeak = "我下午去邮局寄一封信。"
    )
)
