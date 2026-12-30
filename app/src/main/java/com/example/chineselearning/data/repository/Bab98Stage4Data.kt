package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab98Stage4Part1Exercises = listOf(
    Exercise(
        id = "u98_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我弄好了。",
        targetPinyin = "Wǒ nòng hǎo le.",
        targetTranslation = "Aku sudah membereskannya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "了。:le.", "好:hǎo", "弄:nòng"),
        correctAnswer = "我,弄,好,了。",
        audioToSpeak = "我弄好了。"
    ),
    Exercise(
        id = "u98_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "此次活动很成功。",
        targetPinyin = "Cǐcì huódòng hěn chénggōng.",
        targetTranslation = "Acara kali ini sangat sukses.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("此次:Cǐcì", "活动:huódòng", "成功。:chénggōng.", "很:hěn"),
        correctAnswer = "此次,活动,很,成功。",
        audioToSpeak = "此次活动很成功。"
    ),
    Exercise(
        id = "u98_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我弄好了。",
        targetPinyin = "Wǒ nòng hǎo le.",
        targetTranslation = "Aku sudah membereskannya.",
        sentenceWithBlank = "____ 弄 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "了。:le.", "好:hǎo", "弄:nòng"),
        correctAnswer = "我,了。",
        audioToSpeak = "我弄好了。"
    ),
    Exercise(
        id = "u98_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "此次活动很成功。",
        targetPinyin = "Cǐcì huódòng hěn chénggōng.",
        targetTranslation = "Acara kali ini sangat sukses.",
        sentenceWithBlank = "____ 活动 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("此次:Cǐcì", "成功。:chénggōng.", "活动:huódòng", "很:hěn"),
        correctAnswer = "此次,成功。",
        audioToSpeak = "此次活动很成功。"
    ),
    Exercise(
        id = "u98_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面对",
        targetPinyin = "miànduì",
        targetTranslation = "Menghadapi",
        correctAnswer = "Menghadapi",
        audioToSpeak = "面对",
        pictureOptions = listOf(
            PictureOption("u98_s4_p1_opt1_1", "Menghadapi", "", R.drawable.art_food_noodles, true),
            PictureOption("u98_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s4_p1_opt1_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u98_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弄",
        targetPinyin = "nòng",
        targetTranslation = "Menangani / membuat",
        correctAnswer = "Menangani / membuat",
        audioToSpeak = "弄",
        pictureOptions = listOf(
            PictureOption("u98_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u98_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u98_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u98_s4_p1_opt2_1", "Menangani / membuat", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u98_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此次",
        targetPinyin = "cǐcì",
        targetTranslation = "Kali ini",
        correctAnswer = "Kali ini",
        audioToSpeak = "此次",
        pictureOptions = listOf(
            PictureOption("u98_s4_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u98_s4_p1_q3_pc1_opt3", "Kali ini", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u98_s4_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u98_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u98_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s4_p1_m3_1", "面对", "miànduì", "Menghadapi"),
            MatchPairItem("u98_s4_p1_m3_2", "弄", "nòng", "Menangani / membuat"),
            MatchPairItem("u98_s4_p1_m3_3", "此次", "cǐcì", "Kali ini")
        )
    ),

    Exercise(
        id = "u98_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghadapi",
        sentenceWithBlank = "面对 (________)",
        targetHanzi = "面对",
        targetPinyin = "miànduì",
        correctAnswer = "miandui",
        keyboardKeys = listOf("m", "i", "a", "n", "d", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "面对"
    ),

    Exercise(
        id = "u98_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menangani / membuat",
        sentenceWithBlank = "弄 (________)",
        targetHanzi = "弄",
        targetPinyin = "nòng",
        correctAnswer = "nong",
        keyboardKeys = listOf("n", "o", "g", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "弄"
    ),

    Exercise(
        id = "u98_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 弄 好 了。",
        targetPinyin = "Wǒ nòng hǎo le.",
        targetTranslation = "Aku sudah membereskannya.",
        correctAnswer = "Aku sudah membereskannya.",
        audioToSpeak = "我弄好了。",
        options = listOf(
            "Aku sudah membereskannya.",
            "Sungguh disayangkan kamu tidak pergi.",
            "Sakitnya cukup parah, perlu istirahat.",
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan."
        )
    ),

    Exercise(
        id = "u98_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "此次 活动 很 成功。",
        targetPinyin = "Cǐcì huódòng hěn chénggōng.",
        targetTranslation = "Acara kali ini sangat sukses.",
        correctAnswer = "Acara kali ini sangat sukses.",
        illustrationRes = 0,
        audioToSpeak = "此次活动很成功。",
        options = listOf(
            "Acara kali ini sangat sukses.",
            "Tolong jangan membuat bajunya kotor.",
            "Kita seharusnya saling membantu.",
            "Di masa depan kamu ingin melakukan apa?"
        )
    ),

    Exercise(
        id = "u98_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sudah membereskannya.",
        targetHanzi = "我 弄 好 了。",
        targetPinyin = "Wǒ nòng hǎo le.",
        wordChips = listOf("我:Wǒ", "了。:le.", "好:hǎo", "弄:nòng"),
        correctAnswer = "我,弄,好,了。",
        illustrationRes = 0,
        audioToSpeak = "我弄好了。"
    ),

    Exercise(
        id = "u98_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara kali ini sangat sukses.",
        targetHanzi = "此次 活动 很 成功。",
        targetPinyin = "Cǐcì huódòng hěn chénggōng.",
        wordChips = listOf("此次:Cǐcì", "活动:huódòng", "成功。:chénggōng.", "很:hěn"),
        correctAnswer = "此次,活动,很,成功。",
        audioToSpeak = "此次活动很成功。"
    )
)

val bab98Stage4Part2Exercises = listOf(
    Exercise(
        id = "u98_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "弄",
        targetPinyin = "nòng",
        targetTranslation = "Menangani / membuat",
        correctAnswer = "Menangani / membuat",
        audioToSpeak = "弄",
        pictureOptions = listOf(
            PictureOption("u98_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u98_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u98_s4_p2_opt1_1", "Menangani / membuat", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u98_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "此次",
        targetPinyin = "cǐcì",
        targetTranslation = "Kali ini",
        correctAnswer = "Kali ini",
        audioToSpeak = "此次",
        pictureOptions = listOf(
            PictureOption("u98_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u98_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u98_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u98_s4_p2_opt2_1", "Kali ini", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u98_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面对",
        targetPinyin = "miànduì",
        targetTranslation = "Menghadapi",
        correctAnswer = "Menghadapi",
        audioToSpeak = "面对",
        pictureOptions = listOf(
            PictureOption("u98_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u98_s4_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u98_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u98_s4_p2_q3_pc1_opt2", "Menghadapi", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u98_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u98_s4_p2_m3_1", "面对", "miànduì", "Menghadapi"),
            MatchPairItem("u98_s4_p2_m3_2", "弄", "nòng", "Menangani / membuat"),
            MatchPairItem("u98_s4_p2_m3_3", "此次", "cǐcì", "Kali ini")
        )
    ),

    Exercise(
        id = "u98_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menangani / membuat",
        sentenceWithBlank = "弄 (________)",
        targetHanzi = "弄",
        targetPinyin = "nòng",
        correctAnswer = "nong",
        keyboardKeys = listOf("n", "o", "g", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "弄"
    ),

    Exercise(
        id = "u98_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kali ini",
        sentenceWithBlank = "此次 (________)",
        targetHanzi = "此次",
        targetPinyin = "cǐcì",
        correctAnswer = "cici",
        keyboardKeys = listOf("c", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "此次"
    ),

    Exercise(
        id = "u98_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 勇敢 面对 困难。",
        targetPinyin = "Wǒmen yào yǒnggǎn miànduì kùnnan.",
        targetTranslation = "Kita harus berani menghadapi kesulitan.",
        correctAnswer = "Kita harus berani menghadapi kesulitan.",
        audioToSpeak = "我们要勇敢面对困难。",
        options = listOf(
            "Kita harus berani menghadapi kesulitan.",
            "Sakitnya cukup parah, perlu istirahat.",
            "Menyetir saat hujan sangat berbahaya, harus pelan-pelan.",
            "Aku sudah membereskannya."
        )
    ),

    Exercise(
        id = "u98_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 别 把 衣服 弄 脏了。",
        targetPinyin = "Qǐng bié bǎ yīfu nòng zāngle.",
        targetTranslation = "Tolong jangan membuat bajunya kotor.",
        correctAnswer = "Tolong jangan membuat bajunya kotor.",
        illustrationRes = 0,
        audioToSpeak = "请别把衣服弄脏了。",
        options = listOf(
            "Tolong jangan membuat bajunya kotor.",
            "Kita seharusnya saling membantu.",
            "Di masa depan kamu ingin melakukan apa?",
            "Antara teman baik harus saling memahami."
        )
    ),

    Exercise(
        id = "u98_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus berani menghadapi kesulitan.",
        targetHanzi = "我们 要 勇敢 面对 困难。",
        targetPinyin = "Wǒmen yào yǒnggǎn miànduì kùnnan.",
        wordChips = listOf("勇敢:yǒnggǎn", "要:yào", "我们:Wǒmen", "困难。:kùnnan.", "面对:miànduì"),
        correctAnswer = "我们,要,勇敢,面对,困难。",
        illustrationRes = 0,
        audioToSpeak = "我们要勇敢面对困难。"
    ),

    Exercise(
        id = "u98_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong jangan membuat bajunya kotor.",
        targetHanzi = "请 别 把 衣服 弄 脏了。",
        targetPinyin = "Qǐng bié bǎ yīfu nòng zāngle.",
        wordChips = listOf("请:Qǐng", "弄:nòng", "衣服:yīfu", "脏了。:zāngle.", "把:bǎ", "别:bié"),
        correctAnswer = "请,别,把,衣服,弄,脏了。",
        audioToSpeak = "请别把衣服弄脏了。"
    )
)
