package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage6Part1Exercises = listOf(
    Exercise(
        id = "u147_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们刚到达北京。",
        targetPinyin = "Wǒmen gāng dàodá Běijīng.",
        targetTranslation = "Kami baru saja tiba di Beijing.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "北京。:Běijīng.", "到达:dàodá", "刚:gāng"),
        correctAnswer = "我们,刚,到达,北京。",
        audioToSpeak = "我们刚到达北京。"
    ),
    Exercise(
        id = "u147_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "迟到一会儿不要紧。",
        targetPinyin = "Chídào yíhuìr búyàojǐn.",
        targetTranslation = "Terlambat sebentar tidak masalah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要紧。:búyàojǐn.", "一会儿:yíhuìr", "迟到:Chídào"),
        correctAnswer = "迟到,一会儿,不要紧。",
        audioToSpeak = "迟到一会儿不要紧。"
    ),
    Exercise(
        id = "u147_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们刚到达北京。",
        targetPinyin = "Wǒmen gāng dàodá Běijīng.",
        targetTranslation = "Kami baru saja tiba di Beijing.",
        sentenceWithBlank = "____ 刚 到达 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "北京。:Běijīng.", "到达:dàodá", "刚:gāng"),
        correctAnswer = "我们,北京。",
        audioToSpeak = "我们刚到达北京。"
    ),
    Exercise(
        id = "u147_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "迟到一会儿不要紧。",
        targetPinyin = "Chídào yíhuìr búyàojǐn.",
        targetTranslation = "Terlambat sebentar tidak masalah.",
        sentenceWithBlank = "____ 一会儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("迟到:Chídào", "不要紧。:búyàojǐn.", "一会儿:yíhuìr", "我们:Wǒmen"),
        correctAnswer = "迟到,不要紧。",
        audioToSpeak = "迟到一会儿不要紧。"
    ),
    Exercise(
        id = "u147_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到达",
        targetPinyin = "dàodá",
        targetTranslation = "Tiba / mencapai",
        correctAnswer = "Tiba / mencapai",
        audioToSpeak = "到达",
        pictureOptions = listOf(
            PictureOption("u147_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s6_p1_opt1_1", "Tiba / mencapai", "", R.drawable.art_rel_care, true),
            PictureOption("u147_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到期",
        targetPinyin = "dàoqī",
        targetTranslation = "Jatuh tempo / kedaluwarsa",
        correctAnswer = "Jatuh tempo / kedaluwarsa",
        audioToSpeak = "到期",
        pictureOptions = listOf(
            PictureOption("u147_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s6_p1_opt2_1", "Jatuh tempo / kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u147_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不要紧",
        targetPinyin = "búyàojǐn",
        targetTranslation = "Tidak masalah",
        correctAnswer = "Tidak masalah",
        audioToSpeak = "不要紧",
        pictureOptions = listOf(
            PictureOption("u147_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u147_s6_p1_q3_pc1_opt1", "Tidak masalah", "", R.drawable.art_mod_wrong, true),
            PictureOption("u147_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u147_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u147_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s6_p1_m3_1", "到达", "dàodá", "Tiba / mencapai"),
            MatchPairItem("u147_s6_p1_m3_2", "到期", "dàoqī", "Jatuh tempo / kedaluwarsa"),
            MatchPairItem("u147_s6_p1_m3_3", "不要紧", "búyàojǐn", "Tidak masalah")
        )
    ),

    Exercise(
        id = "u147_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tiba / mencapai",
        sentenceWithBlank = "到达 (________)",
        targetHanzi = "到达",
        targetPinyin = "dàodá",
        correctAnswer = "daoda",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "到达"
    ),

    Exercise(
        id = "u147_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh tempo / kedaluwarsa",
        sentenceWithBlank = "到期 (________)",
        targetHanzi = "到期",
        targetPinyin = "dàoqī",
        correctAnswer = "daoqi",
        keyboardKeys = listOf("d", "a", "o", "q", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "到期"
    ),

    Exercise(
        id = "u147_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 刚 到达 北京。",
        targetPinyin = "Wǒmen gāng dàodá Běijīng.",
        targetTranslation = "Kami baru saja tiba di Beijing.",
        correctAnswer = "Kami baru saja tiba di Beijing.",
        audioToSpeak = "我们刚到达北京。",
        options = listOf(
            "Kami baru saja tiba di Beijing.",
            "Tolong buat catatan dengan baik.",
            "Beberapa bagian ini membentuk kesatuan.",
            "Saya memakai buku catatan untuk mencatat inspirasi."
        )
    ),

    Exercise(
        id = "u147_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "迟到 一会儿 不要紧。",
        targetPinyin = "Chídào yíhuìr búyàojǐn.",
        targetTranslation = "Terlambat sebentar tidak masalah.",
        correctAnswer = "Terlambat sebentar tidak masalah.",
        illustrationRes = 0,
        audioToSpeak = "迟到一会儿不要紧。",
        options = listOf(
            "Terlambat sebentar tidak masalah.",
            "Kami baru saja tiba di Beijing.",
            "Paspor saya sebentar lagi kedaluwarsa.",
            "Jangan panik, agak telat tidak apa-apa."
        )
    ),

    Exercise(
        id = "u147_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami baru saja tiba di Beijing.",
        targetHanzi = "我们 刚 到达 北京。",
        targetPinyin = "Wǒmen gāng dàodá Běijīng.",
        wordChips = listOf("我们:Wǒmen", "北京。:Běijīng.", "到达:dàodá", "刚:gāng"),
        correctAnswer = "我们,刚,到达,北京。",
        illustrationRes = 0,
        audioToSpeak = "我们刚到达北京。"
    ),

    Exercise(
        id = "u147_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terlambat sebentar tidak masalah.",
        targetHanzi = "迟到 一会儿 不要紧。",
        targetPinyin = "Chídào yíhuìr búyàojǐn.",
        wordChips = listOf("不要紧。:búyàojǐn.", "一会儿:yíhuìr", "迟到:Chídào"),
        correctAnswer = "迟到,一会儿,不要紧。",
        audioToSpeak = "迟到一会儿不要紧。"
    )
)

val bab147Stage6Part2Exercises = listOf(
    Exercise(
        id = "u147_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到期",
        targetPinyin = "dàoqī",
        targetTranslation = "Jatuh tempo / kedaluwarsa",
        correctAnswer = "Jatuh tempo / kedaluwarsa",
        audioToSpeak = "到期",
        pictureOptions = listOf(
            PictureOption("u147_s6_p2_opt1_1", "Jatuh tempo / kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u147_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u147_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u147_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u147_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不要紧",
        targetPinyin = "búyàojǐn",
        targetTranslation = "Tidak masalah",
        correctAnswer = "Tidak masalah",
        audioToSpeak = "不要紧",
        pictureOptions = listOf(
            PictureOption("u147_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u147_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u147_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u147_s6_p2_opt2_1", "Tidak masalah", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u147_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到达",
        targetPinyin = "dàodá",
        targetTranslation = "Tiba / mencapai",
        correctAnswer = "Tiba / mencapai",
        audioToSpeak = "到达",
        pictureOptions = listOf(
            PictureOption("u147_s6_p2_q3_pc1_opt3", "Tiba / mencapai", "", R.drawable.art_rel_care, true),
            PictureOption("u147_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u147_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u147_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s6_p2_m3_1", "到达", "dàodá", "Tiba / mencapai"),
            MatchPairItem("u147_s6_p2_m3_2", "到期", "dàoqī", "Jatuh tempo / kedaluwarsa"),
            MatchPairItem("u147_s6_p2_m3_3", "不要紧", "búyàojǐn", "Tidak masalah")
        )
    ),

    Exercise(
        id = "u147_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jatuh tempo / kedaluwarsa",
        sentenceWithBlank = "到期 (________)",
        targetHanzi = "到期",
        targetPinyin = "dàoqī",
        correctAnswer = "daoqi",
        keyboardKeys = listOf("d", "a", "o", "q", "i", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "到期"
    ),

    Exercise(
        id = "u147_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak masalah",
        sentenceWithBlank = "不要紧 (________)",
        targetHanzi = "不要紧",
        targetPinyin = "búyàojǐn",
        correctAnswer = "buyaojin",
        keyboardKeys = listOf("b", "u", "y", "a", "o", "j", "i", "n", "e", "g", "h", "s"),
        audioToSpeak = "不要紧"
    ),

    Exercise(
        id = "u147_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 护照 快 到期 了。",
        targetPinyin = "Wǒ de hùzhào kuài dàoqī le.",
        targetTranslation = "Paspor saya sebentar lagi kedaluwarsa.",
        correctAnswer = "Paspor saya sebentar lagi kedaluwarsa.",
        audioToSpeak = "我的护照快到期了。",
        options = listOf(
            "Paspor saya sebentar lagi kedaluwarsa.",
            "Beberapa bagian ini membentuk kesatuan.",
            "Saya memakai buku catatan untuk mencatat inspirasi.",
            "Ini sangat diperlukan."
        )
    ),

    Exercise(
        id = "u147_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 着急， 晚 点 不要紧。",
        targetPinyin = "Bié zháojí, wǎn diǎn búyàojǐn.",
        targetTranslation = "Jangan panik, agak telat tidak apa-apa.",
        correctAnswer = "Jangan panik, agak telat tidak apa-apa.",
        illustrationRes = 0,
        audioToSpeak = "别着急，晚点不要紧。",
        options = listOf(
            "Jangan panik, agak telat tidak apa-apa.",
            "Terlambat sebentar tidak masalah.",
            "Paspor saya sebentar lagi kedaluwarsa.",
            "Tolong jaga tas saya sebentar."
        )
    ),

    Exercise(
        id = "u147_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Paspor saya sebentar lagi kedaluwarsa.",
        targetHanzi = "我 的 护照 快 到期 了。",
        targetPinyin = "Wǒ de hùzhào kuài dàoqī le.",
        wordChips = listOf("快:kuài", "到期:dàoqī", "护照:hùzhào", "的:de", "了。:le.", "我:Wǒ"),
        correctAnswer = "我,的,护照,快,到期,了。",
        illustrationRes = 0,
        audioToSpeak = "我的护照快到期了。"
    ),

    Exercise(
        id = "u147_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan panik, agak telat tidak apa-apa.",
        targetHanzi = "别 着急， 晚 点 不要紧。",
        targetPinyin = "Bié zháojí, wǎn diǎn búyàojǐn.",
        wordChips = listOf("点:diǎn", "别:Bié", "着急，:zháojí,", "晚:wǎn", "不要紧。:búyàojǐn."),
        correctAnswer = "别,着急，,晚,点,不要紧。",
        audioToSpeak = "别着急，晚点不要紧。"
    )
)
