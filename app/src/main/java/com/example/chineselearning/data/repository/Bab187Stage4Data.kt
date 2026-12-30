package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage4Part1Exercises = listOf(
    Exercise(
        id = "u187_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不用太在意别人的看法",
        targetPinyin = "Búyòng tài zàiyì biérén de kànfǎ",
        targetTranslation = "Tidak perlu terlalu memikirkan pandangan orang lain.",
        dialogueSpeakerText = "困难无法阻碍我们前进",
        dialogueSpeakerPinyin = "Kùnnan wúfǎ zǔ’ài wǒmen qiánjìn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在意:zàiyì", "看法:kànfǎ", "太:tài", "别人:biérén", "的:de", "不用:Búyòng"),
        correctAnswer = "不用,太,在意,别人,的,看法",
        audioToSpeak = "不用太在意别人的看法"
    ),
    Exercise(
        id = "u187_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "困难无法阻碍我们前进",
        targetPinyin = "Kùnnan wúfǎ zǔ’ài wǒmen qiánjìn",
        targetTranslation = "Kesulitan tidak bisa menghambat kita maju.",
        dialogueSpeakerText = "不用太在意别人的看法",
        dialogueSpeakerPinyin = "Búyòng tài zàiyì biérén de kànfǎ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("无法:wúfǎ", "阻碍:zǔ’ài", "我们:wǒmen", "困难:Kùnnan", "前进:qiánjìn"),
        correctAnswer = "困难,无法,阻碍,我们,前进",
        audioToSpeak = "困难无法阻碍我们前进"
    ),
    Exercise(
        id = "u187_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不用太在意别人的看法",
        targetPinyin = "Búyòng tài zàiyì biérén de kànfǎ",
        targetTranslation = "Tidak perlu terlalu memikirkan pandangan orang lain.",
        sentenceWithBlank = "____ 太 在意 别人 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不用:Búyòng", "看法:kànfǎ", "在意:zàiyì", "太:tài"),
        correctAnswer = "不用,看法",
        audioToSpeak = "不用太在意别人的看法"
    ),
    Exercise(
        id = "u187_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "困难无法阻碍我们前进",
        targetPinyin = "Kùnnan wúfǎ zǔ’ài wǒmen qiánjìn",
        targetTranslation = "Kesulitan tidak bisa menghambat kita maju.",
        sentenceWithBlank = "____ 无法 阻碍 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("困难:Kùnnan", "前进:qiánjìn", "无法:wúfǎ", "阻碍:zǔ’ài"),
        correctAnswer = "困难,前进",
        audioToSpeak = "困难无法阻碍我们前进"
    ),
    Exercise(
        id = "u187_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在意",
        targetPinyin = "zàiyì",
        targetTranslation = "peduli / memikirkan",
        correctAnswer = "peduli / memikirkan",
        audioToSpeak = "在意",
        pictureOptions = listOf(
            PictureOption("u187_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u187_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u187_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u187_s4_p1_opt1_1", "peduli / memikirkan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u187_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻碍",
        targetPinyin = "zǔ’ài",
        targetTranslation = "menghambat / rintangan",
        correctAnswer = "menghambat / rintangan",
        audioToSpeak = "阻碍",
        pictureOptions = listOf(
            PictureOption("u187_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u187_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u187_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u187_s4_p1_opt2_1", "menghambat / rintangan", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u187_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不顾",
        targetPinyin = "búgù",
        targetTranslation = "tidak memedulikan",
        correctAnswer = "tidak memedulikan",
        audioToSpeak = "不顾",
        pictureOptions = listOf(
            PictureOption("u187_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u187_s4_p1_q3_pc1_opt3", "tidak memedulikan", "", R.drawable.art_person_guru, true),
            PictureOption("u187_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u187_s4_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u187_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s4_p1_m3_1", "在意", "zàiyì", "peduli / memikirkan"),
            MatchPairItem("u187_s4_p1_m3_2", "阻碍", "zǔ’ài", "menghambat / rintangan"),
            MatchPairItem("u187_s4_p1_m3_3", "不顾", "búgù", "tidak memedulikan")
        )
    ),

    Exercise(
        id = "u187_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peduli / memikirkan",
        sentenceWithBlank = "在意 (________)",
        targetHanzi = "在意",
        targetPinyin = "zàiyì",
        correctAnswer = "zaiyi",
        keyboardKeys = listOf("z", "a", "i", "y", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "在意"
    ),

    Exercise(
        id = "u187_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghambat / rintangan",
        sentenceWithBlank = "阻碍 (________)",
        targetHanzi = "阻碍",
        targetPinyin = "zǔ’ài",
        correctAnswer = "zuai",
        keyboardKeys = listOf("z", "u", "a", "i", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "阻碍"
    ),

    Exercise(
        id = "u187_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不用 太 在意 别人 的 看法",
        targetPinyin = "Búyòng tài zàiyì biérén de kànfǎ",
        targetTranslation = "Tidak perlu terlalu memikirkan pandangan orang lain.",
        correctAnswer = "Tidak perlu terlalu memikirkan pandangan orang lain.",
        audioToSpeak = "不用太在意别人的看法",
        options = listOf(
            "Tidak perlu terlalu memikirkan pandangan orang lain.",
            "Kalau terlalu lelah jangan memaksakan diri.",
            "Kalau merasa terzalimi kamu boleh cerita padaku.",
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat."
        )
    ),

    Exercise(
        id = "u187_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "困难 无法 阻碍 我们 前进",
        targetPinyin = "Kùnnan wúfǎ zǔ’ài wǒmen qiánjìn",
        targetTranslation = "Kesulitan tidak bisa menghambat kita maju.",
        correctAnswer = "Kesulitan tidak bisa menghambat kita maju.",
        illustrationRes = 0,
        audioToSpeak = "困难无法阻碍我们前进",
        options = listOf(
            "Kesulitan tidak bisa menghambat kita maju.",
            "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
            "Di dalam perpustakaan dilarang berbicara keras.",
            "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari."
        )
    ),

    Exercise(
        id = "u187_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tidak perlu terlalu memikirkan pandangan orang lain.",
        targetHanzi = "不用 太 在意 别人 的 看法",
        targetPinyin = "Búyòng tài zàiyì biérén de kànfǎ",
        wordChips = listOf("在意:zàiyì", "看法:kànfǎ", "太:tài", "别人:biérén", "的:de", "不用:Búyòng"),
        correctAnswer = "不用,太,在意,别人,的,看法",
        illustrationRes = 0,
        audioToSpeak = "不用太在意别人的看法"
    ),

    Exercise(
        id = "u187_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesulitan tidak bisa menghambat kita maju.",
        targetHanzi = "困难 无法 阻碍 我们 前进",
        targetPinyin = "Kùnnan wúfǎ zǔ’ài wǒmen qiánjìn",
        wordChips = listOf("无法:wúfǎ", "阻碍:zǔ’ài", "我们:wǒmen", "困难:Kùnnan", "前进:qiánjìn"),
        correctAnswer = "困难,无法,阻碍,我们,前进",
        audioToSpeak = "困难无法阻碍我们前进"
    )
)

val bab187Stage4Part2Exercises = listOf(
    Exercise(
        id = "u187_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻碍",
        targetPinyin = "zǔ’ài",
        targetTranslation = "menghambat / rintangan",
        correctAnswer = "menghambat / rintangan",
        audioToSpeak = "阻碍",
        pictureOptions = listOf(
            PictureOption("u187_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u187_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u187_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u187_s4_p2_opt1_1", "menghambat / rintangan", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u187_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不顾",
        targetPinyin = "búgù",
        targetTranslation = "tidak memedulikan",
        correctAnswer = "tidak memedulikan",
        audioToSpeak = "不顾",
        pictureOptions = listOf(
            PictureOption("u187_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u187_s4_p2_opt2_1", "tidak memedulikan", "", R.drawable.art_person_guru, true),
            PictureOption("u187_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u187_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u187_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在意",
        targetPinyin = "zàiyì",
        targetTranslation = "peduli / memikirkan",
        correctAnswer = "peduli / memikirkan",
        audioToSpeak = "在意",
        pictureOptions = listOf(
            PictureOption("u187_s4_p2_q3_pc1_opt3", "peduli / memikirkan", "", R.drawable.art_rel_care, true),
            PictureOption("u187_s4_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u187_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u187_s4_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u187_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s4_p2_m3_1", "在意", "zàiyì", "peduli / memikirkan"),
            MatchPairItem("u187_s4_p2_m3_2", "阻碍", "zǔ’ài", "menghambat / rintangan"),
            MatchPairItem("u187_s4_p2_m3_3", "不顾", "búgù", "tidak memedulikan")
        )
    ),

    Exercise(
        id = "u187_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghambat / rintangan",
        sentenceWithBlank = "阻碍 (________)",
        targetHanzi = "阻碍",
        targetPinyin = "zǔ’ài",
        correctAnswer = "zuai",
        keyboardKeys = listOf("z", "u", "a", "i", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "阻碍"
    ),

    Exercise(
        id = "u187_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak memedulikan",
        sentenceWithBlank = "不顾 (________)",
        targetHanzi = "不顾",
        targetPinyin = "búgù",
        correctAnswer = "bugu",
        keyboardKeys = listOf("b", "u", "g", "a", "e", "i", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "不顾"
    ),

    Exercise(
        id = "u187_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "消防员 不顾 危险 冲 进 了 火场",
        targetPinyin = "Xiāofángyuán búgù wēixiǎn chōng jìn le huǒchǎng",
        targetTranslation = "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
        correctAnswer = "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
        audioToSpeak = "消防员不顾危险冲进了火场",
        options = listOf(
            "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
            "Kalau merasa terzalimi kamu boleh cerita padaku.",
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
            "Tidak perlu terlalu memikirkan pandangan orang lain."
        )
    ),

    Exercise(
        id = "u187_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 根本 不 在意 这些 小事",
        targetPinyin = "Wǒ gēnběn bú zàiyì zhèxiē xiǎoshì",
        targetTranslation = "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
        correctAnswer = "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
        illustrationRes = 0,
        audioToSpeak = "我根本不在意这些小事",
        options = listOf(
            "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
            "Di dalam perpustakaan dilarang berbicara keras.",
            "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
            "Setelah makan sebaiknya tidak langsung berolahraga berat."
        )
    ),

    Exercise(
        id = "u187_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemadam kebakaran menerjang bahaya masuk ke lokasi api.",
        targetHanzi = "消防员 不顾 危险 冲 进 了 火场",
        targetPinyin = "Xiāofángyuán búgù wēixiǎn chōng jìn le huǒchǎng",
        wordChips = listOf("消防员:Xiāofángyuán", "冲:chōng", "危险:wēixiǎn", "进:jìn", "了:le", "不顾:búgù", "火场:huǒchǎng"),
        correctAnswer = "消防员,不顾,危险,冲,进,了,火场",
        illustrationRes = 0,
        audioToSpeak = "消防员不顾危险冲进了火场"
    ),

    Exercise(
        id = "u187_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sama sekali tidak memedulikan hal-hal kecil ini.",
        targetHanzi = "我 根本 不 在意 这些 小事",
        targetPinyin = "Wǒ gēnběn bú zàiyì zhèxiē xiǎoshì",
        wordChips = listOf("我:Wǒ", "根本:gēnběn", "小事:xiǎoshì", "在意:zàiyì", "不:bú", "这些:zhèxiē"),
        correctAnswer = "我,根本,不,在意,这些,小事",
        audioToSpeak = "我根本不在意这些小事"
    )
)
