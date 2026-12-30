package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage5Part1Exercises = listOf(
    Exercise(
        id = "u155_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "要提高自身能力。",
        targetPinyin = "Yào tígāo zìshēn nénglì.",
        targetTranslation = "Harus meningkatkan kemampuan diri sendiri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("自身:zìshēn", "提高:tígāo", "能力。:nénglì.", "要:Yào"),
        correctAnswer = "要,提高,自身,能力。",
        audioToSpeak = "要提高自身能力。"
    ),
    Exercise(
        id = "u155_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他紧紧握住我。",
        targetPinyin = "Tā jǐnjǐn wò zhù wǒ.",
        targetTranslation = "Dia menggenggam saya dengan erat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("紧紧:jǐnjǐn", "我。:wǒ.", "他:Tā", "握:wò", "住:zhù"),
        correctAnswer = "他,紧紧,握,住,我。",
        audioToSpeak = "他紧紧握住我。"
    ),
    Exercise(
        id = "u155_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "要提高自身能力。",
        targetPinyin = "Yào tígāo zìshēn nénglì.",
        targetTranslation = "Harus meningkatkan kemampuan diri sendiri.",
        sentenceWithBlank = "____ 提高 自身 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("要:Yào", "能力。:nénglì.", "自身:zìshēn", "提高:tígāo"),
        correctAnswer = "要,能力。",
        audioToSpeak = "要提高自身能力。"
    ),
    Exercise(
        id = "u155_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他紧紧握住我。",
        targetPinyin = "Tā jǐnjǐn wò zhù wǒ.",
        targetTranslation = "Dia menggenggam saya dengan erat.",
        sentenceWithBlank = "____ 紧紧 握 住 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "我。:wǒ.", "紧紧:jǐnjǐn", "握:wò"),
        correctAnswer = "他,我。",
        audioToSpeak = "他紧紧握住我。"
    ),
    Exercise(
        id = "u155_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自身",
        targetPinyin = "zìshēn",
        targetTranslation = "Diri sendiri",
        correctAnswer = "Diri sendiri",
        audioToSpeak = "自身",
        pictureOptions = listOf(
            PictureOption("u155_s5_p1_opt1_1", "Diri sendiri", "", R.drawable.art_person_single, true),
            PictureOption("u155_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u155_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u155_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u155_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反映",
        targetPinyin = "fǎnyìng",
        targetTranslation = "Mencerminkan / melaporkan",
        correctAnswer = "Mencerminkan / melaporkan",
        audioToSpeak = "反映",
        pictureOptions = listOf(
            PictureOption("u155_s5_p1_opt2_1", "Mencerminkan / melaporkan", "", R.drawable.art_food_noodles, true),
            PictureOption("u155_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u155_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u155_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u155_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "握",
        targetPinyin = "wò",
        targetTranslation = "Menggenggam / memegang",
        correctAnswer = "Menggenggam / memegang",
        audioToSpeak = "握",
        pictureOptions = listOf(
            PictureOption("u155_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u155_s5_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u155_s5_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u155_s5_p1_q3_pc1_opt2", "Menggenggam / memegang", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u155_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s5_p1_m3_1", "自身", "zìshēn", "Diri sendiri"),
            MatchPairItem("u155_s5_p1_m3_2", "反映", "fǎnyìng", "Mencerminkan / melaporkan"),
            MatchPairItem("u155_s5_p1_m3_3", "握", "wò", "Menggenggam / memegang")
        )
    ),

    Exercise(
        id = "u155_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Diri sendiri",
        sentenceWithBlank = "自身 (________)",
        targetHanzi = "自身",
        targetPinyin = "zìshēn",
        correctAnswer = "zishen",
        keyboardKeys = listOf("z", "i", "s", "h", "e", "n", "a", "o", "u", "g", "t", "l"),
        audioToSpeak = "自身"
    ),

    Exercise(
        id = "u155_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencerminkan / melaporkan",
        sentenceWithBlank = "反映 (________)",
        targetHanzi = "反映",
        targetPinyin = "fǎnyìng",
        correctAnswer = "fanying",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "反映"
    ),

    Exercise(
        id = "u155_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "要 提高 自身 能力。",
        targetPinyin = "Yào tígāo zìshēn nénglì.",
        targetTranslation = "Harus meningkatkan kemampuan diri sendiri.",
        correctAnswer = "Harus meningkatkan kemampuan diri sendiri.",
        audioToSpeak = "要提高自身能力。",
        options = listOf(
            "Harus meningkatkan kemampuan diri sendiri.",
            "Sesulit apa pun, dia tidak pernah menyerah.",
            "Semua orang bertepuk tangan meriah.",
            "Hari ini adalah waktu terbaik."
        )
    ),

    Exercise(
        id = "u155_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 紧紧 握 住 我。",
        targetPinyin = "Tā jǐnjǐn wò zhù wǒ.",
        targetTranslation = "Dia menggenggam saya dengan erat.",
        correctAnswer = "Dia menggenggam saya dengan erat.",
        illustrationRes = 0,
        audioToSpeak = "他紧紧握住我。",
        options = listOf(
            "Dia menggenggam saya dengan erat.",
            "Karya ini mencerminkan realitas sosial.",
            "Kita cari penyebab dari diri sendiri dulu.",
            "Kantor pusat perusahaan ada di Beijing."
        )
    ),

    Exercise(
        id = "u155_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harus meningkatkan kemampuan diri sendiri.",
        targetHanzi = "要 提高 自身 能力。",
        targetPinyin = "Yào tígāo zìshēn nénglì.",
        wordChips = listOf("自身:zìshēn", "提高:tígāo", "能力。:nénglì.", "要:Yào"),
        correctAnswer = "要,提高,自身,能力。",
        illustrationRes = 0,
        audioToSpeak = "要提高自身能力。"
    ),

    Exercise(
        id = "u155_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menggenggam saya dengan erat.",
        targetHanzi = "他 紧紧 握 住 我。",
        targetPinyin = "Tā jǐnjǐn wò zhù wǒ.",
        wordChips = listOf("紧紧:jǐnjǐn", "我。:wǒ.", "他:Tā", "握:wò", "住:zhù"),
        correctAnswer = "他,紧紧,握,住,我。",
        audioToSpeak = "他紧紧握住我。"
    )
)

val bab155Stage5Part2Exercises = listOf(
    Exercise(
        id = "u155_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反映",
        targetPinyin = "fǎnyìng",
        targetTranslation = "Mencerminkan / melaporkan",
        correctAnswer = "Mencerminkan / melaporkan",
        audioToSpeak = "反映",
        pictureOptions = listOf(
            PictureOption("u155_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u155_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u155_s5_p2_opt1_1", "Mencerminkan / melaporkan", "", R.drawable.art_food_noodles, true),
            PictureOption("u155_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u155_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "握",
        targetPinyin = "wò",
        targetTranslation = "Menggenggam / memegang",
        correctAnswer = "Menggenggam / memegang",
        audioToSpeak = "握",
        pictureOptions = listOf(
            PictureOption("u155_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u155_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u155_s5_p2_opt2_1", "Menggenggam / memegang", "", R.drawable.art_tour_passport, true),
            PictureOption("u155_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u155_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自身",
        targetPinyin = "zìshēn",
        targetTranslation = "Diri sendiri",
        correctAnswer = "Diri sendiri",
        audioToSpeak = "自身",
        pictureOptions = listOf(
            PictureOption("u155_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u155_s5_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u155_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u155_s5_p2_q3_pc1_opt1", "Diri sendiri", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u155_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s5_p2_m3_1", "自身", "zìshēn", "Diri sendiri"),
            MatchPairItem("u155_s5_p2_m3_2", "反映", "fǎnyìng", "Mencerminkan / melaporkan"),
            MatchPairItem("u155_s5_p2_m3_3", "握", "wò", "Menggenggam / memegang")
        )
    ),

    Exercise(
        id = "u155_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencerminkan / melaporkan",
        sentenceWithBlank = "反映 (________)",
        targetHanzi = "反映",
        targetPinyin = "fǎnyìng",
        correctAnswer = "fanying",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "反映"
    ),

    Exercise(
        id = "u155_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggenggam / memegang",
        sentenceWithBlank = "握 (________)",
        targetHanzi = "握",
        targetPinyin = "wò",
        correctAnswer = "wo",
        keyboardKeys = listOf("w", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "握"
    ),

    Exercise(
        id = "u155_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 作品 反映 了 社会 现实。",
        targetPinyin = "Zhèbù zuòpǐn fǎnyìng le shèhuì xiànshí.",
        targetTranslation = "Karya ini mencerminkan realitas sosial.",
        correctAnswer = "Karya ini mencerminkan realitas sosial.",
        audioToSpeak = "这部作品反映了社会现实。",
        options = listOf(
            "Karya ini mencerminkan realitas sosial.",
            "Semua orang bertepuk tangan meriah.",
            "Hari ini adalah waktu terbaik.",
            "Saat pertunjukan selesai terdengar tepuk tangan."
        )
    ),

    Exercise(
        id = "u155_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 先 找 自身 的 原因。",
        targetPinyin = "Wǒmen xiān zhǎo zìshēn de yuányīn.",
        targetTranslation = "Kita cari penyebab dari diri sendiri dulu.",
        correctAnswer = "Kita cari penyebab dari diri sendiri dulu.",
        illustrationRes = 0,
        audioToSpeak = "我们先找自身的原因。",
        options = listOf(
            "Kita cari penyebab dari diri sendiri dulu.",
            "Karya ini mencerminkan realitas sosial.",
            "Kantor pusat perusahaan ada di Beijing.",
            "Di sini totalnya lima puluh yuan."
        )
    ),

    Exercise(
        id = "u155_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karya ini mencerminkan realitas sosial.",
        targetHanzi = "这部 作品 反映 了 社会 现实。",
        targetPinyin = "Zhèbù zuòpǐn fǎnyìng le shèhuì xiànshí.",
        wordChips = listOf("现实。:xiànshí.", "这部:Zhèbù", "社会:shèhuì", "反映:fǎnyìng", "了:le", "作品:zuòpǐn"),
        correctAnswer = "这部,作品,反映,了,社会,现实。",
        illustrationRes = 0,
        audioToSpeak = "这部作品反映了社会现实。"
    ),

    Exercise(
        id = "u155_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita cari penyebab dari diri sendiri dulu.",
        targetHanzi = "我们 先 找 自身 的 原因。",
        targetPinyin = "Wǒmen xiān zhǎo zìshēn de yuányīn.",
        wordChips = listOf("我们:Wǒmen", "原因。:yuányīn.", "找:zhǎo", "的:de", "先:xiān", "自身:zìshēn"),
        correctAnswer = "我们,先,找,自身,的,原因。",
        audioToSpeak = "我们先找自身的原因。"
    )
)
