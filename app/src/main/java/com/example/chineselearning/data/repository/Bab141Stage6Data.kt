package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab141Stage6Part1Exercises = listOf(
    Exercise(
        id = "u141_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请大家积极发言。",
        targetPinyin = "Qǐng dàjiā jījí fāyán.",
        targetTranslation = "Silakan semua orang aktif berbicara.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("积极:jījí", "大家:dàjiā", "发言。:fāyán.", "请:Qǐng"),
        correctAnswer = "请,大家,积极,发言。",
        audioToSpeak = "请大家积极发言。"
    ),
    Exercise(
        id = "u141_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议展开了讨论。",
        targetPinyin = "Huìyì zhǎnkāi le tǎolùn.",
        targetTranslation = "Rapat memulai diskusi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "讨论。:tǎolùn.", "会议:Huìyì", "展开:zhǎnkāi"),
        correctAnswer = "会议,展开,了,讨论。",
        audioToSpeak = "会议展开了讨论。"
    ),
    Exercise(
        id = "u141_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请大家积极发言。",
        targetPinyin = "Qǐng dàjiā jījí fāyán.",
        targetTranslation = "Silakan semua orang aktif berbicara.",
        sentenceWithBlank = "____ 大家 积极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "发言。:fāyán.", "积极:jījí", "大家:dàjiā"),
        correctAnswer = "请,发言。",
        audioToSpeak = "请大家积极发言。"
    ),
    Exercise(
        id = "u141_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议展开了讨论。",
        targetPinyin = "Huìyì zhǎnkāi le tǎolùn.",
        targetTranslation = "Rapat memulai diskusi.",
        sentenceWithBlank = "____ 展开 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "讨论。:tǎolùn.", "了:le", "展开:zhǎnkāi"),
        correctAnswer = "会议,讨论。",
        audioToSpeak = "会议展开了讨论。"
    ),
    Exercise(
        id = "u141_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发言",
        targetPinyin = "fāyán",
        targetTranslation = "berbicara, berpidato",
        correctAnswer = "berbicara, berpidato",
        audioToSpeak = "发言",
        pictureOptions = listOf(
            PictureOption("u141_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s6_p1_opt1_1", "berbicara, berpidato", "", R.drawable.art_body_mouth, true),
            PictureOption("u141_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u141_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展开",
        targetPinyin = "zhǎnkāi",
        targetTranslation = "memulai, membentangkan",
        correctAnswer = "memulai, membentangkan",
        audioToSpeak = "展开",
        pictureOptions = listOf(
            PictureOption("u141_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u141_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u141_s6_p1_opt2_1", "memulai, membentangkan", "", R.drawable.art_pos_out, true),
            PictureOption("u141_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u141_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以来",
        targetPinyin = "yǐlái",
        targetTranslation = "sejak",
        correctAnswer = "sejak",
        audioToSpeak = "以来",
        pictureOptions = listOf(
            PictureOption("u141_s6_p1_q3_pc1_opt2", "sejak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u141_s6_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s6_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u141_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u141_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s6_p1_m3_1", "发言", "fāyán", "berbicara, berpidato"),
            MatchPairItem("u141_s6_p1_m3_2", "展开", "zhǎnkāi", "memulai, membentangkan"),
            MatchPairItem("u141_s6_p1_m3_3", "以来", "yǐlái", "sejak")
        )
    ),

    Exercise(
        id = "u141_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbicara, berpidato",
        sentenceWithBlank = "发言 (________)",
        targetHanzi = "发言",
        targetPinyin = "fāyán",
        correctAnswer = "fayan",
        keyboardKeys = listOf("f", "a", "y", "n", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "发言"
    ),

    Exercise(
        id = "u141_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memulai, membentangkan",
        sentenceWithBlank = "展开 (________)",
        targetHanzi = "展开",
        targetPinyin = "zhǎnkāi",
        correctAnswer = "zhankai",
        keyboardKeys = listOf("z", "h", "a", "n", "k", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "展开"
    ),

    Exercise(
        id = "u141_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 积极 发言。",
        targetPinyin = "Qǐng dàjiā jījí fāyán.",
        targetTranslation = "Silakan semua orang aktif berbicara.",
        correctAnswer = "Silakan semua orang aktif berbicara.",
        audioToSpeak = "请大家积极发言。",
        options = listOf(
            "Silakan semua orang aktif berbicara.",
            "Menyewa rumah perlu membayar uang jaminan.",
            "Cincin emas ini sangat berharga.",
            "Air matang di dalam gelas masih sangat panas."
        )
    ),

    Exercise(
        id = "u141_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "会议 展开 了 讨论。",
        targetPinyin = "Huìyì zhǎnkāi le tǎolùn.",
        targetTranslation = "Rapat memulai diskusi.",
        correctAnswer = "Rapat memulai diskusi.",
        illustrationRes = 0,
        audioToSpeak = "会议展开了讨论。",
        options = listOf(
            "Rapat memulai diskusi.",
            "Silakan semua orang aktif berbicara.",
            "Sejak tahun lalu dia selalu rajin belajar.",
            "Guru menyampaikan pidato di dalam rapat."
        )
    ),

    Exercise(
        id = "u141_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan semua orang aktif berbicara.",
        targetHanzi = "请 大家 积极 发言。",
        targetPinyin = "Qǐng dàjiā jījí fāyán.",
        wordChips = listOf("积极:jījí", "大家:dàjiā", "发言。:fāyán.", "请:Qǐng"),
        correctAnswer = "请,大家,积极,发言。",
        illustrationRes = 0,
        audioToSpeak = "请大家积极发言。"
    ),

    Exercise(
        id = "u141_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat memulai diskusi.",
        targetHanzi = "会议 展开 了 讨论。",
        targetPinyin = "Huìyì zhǎnkāi le tǎolùn.",
        wordChips = listOf("了:le", "讨论。:tǎolùn.", "会议:Huìyì", "展开:zhǎnkāi"),
        correctAnswer = "会议,展开,了,讨论。",
        audioToSpeak = "会议展开了讨论。"
    )
)

val bab141Stage6Part2Exercises = listOf(
    Exercise(
        id = "u141_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展开",
        targetPinyin = "zhǎnkāi",
        targetTranslation = "memulai, membentangkan",
        correctAnswer = "memulai, membentangkan",
        audioToSpeak = "展开",
        pictureOptions = listOf(
            PictureOption("u141_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u141_s6_p2_opt1_1", "memulai, membentangkan", "", R.drawable.art_pos_out, true),
            PictureOption("u141_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u141_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以来",
        targetPinyin = "yǐlái",
        targetTranslation = "sejak",
        correctAnswer = "sejak",
        audioToSpeak = "以来",
        pictureOptions = listOf(
            PictureOption("u141_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u141_s6_p2_opt2_1", "sejak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u141_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u141_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u141_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发言",
        targetPinyin = "fāyán",
        targetTranslation = "berbicara, berpidato",
        correctAnswer = "berbicara, berpidato",
        audioToSpeak = "发言",
        pictureOptions = listOf(
            PictureOption("u141_s6_p2_q3_pc1_opt2", "berbicara, berpidato", "", R.drawable.art_body_mouth, true),
            PictureOption("u141_s6_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u141_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s6_p2_m3_1", "发言", "fāyán", "berbicara, berpidato"),
            MatchPairItem("u141_s6_p2_m3_2", "展开", "zhǎnkāi", "memulai, membentangkan"),
            MatchPairItem("u141_s6_p2_m3_3", "以来", "yǐlái", "sejak")
        )
    ),

    Exercise(
        id = "u141_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memulai, membentangkan",
        sentenceWithBlank = "展开 (________)",
        targetHanzi = "展开",
        targetPinyin = "zhǎnkāi",
        correctAnswer = "zhankai",
        keyboardKeys = listOf("z", "h", "a", "n", "k", "i", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "展开"
    ),

    Exercise(
        id = "u141_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak",
        sentenceWithBlank = "以来 (________)",
        targetHanzi = "以来",
        targetPinyin = "yǐlái",
        correctAnswer = "yilai",
        keyboardKeys = listOf("y", "i", "l", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "以来"
    ),

    Exercise(
        id = "u141_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去年 以来 他 一直 努力 学习。",
        targetPinyin = "Qùnián yǐlái tā yīzhí nǔlì xuéxí.",
        targetTranslation = "Sejak tahun lalu dia selalu rajin belajar.",
        correctAnswer = "Sejak tahun lalu dia selalu rajin belajar.",
        audioToSpeak = "去年以来他一直努力学习。",
        options = listOf(
            "Sejak tahun lalu dia selalu rajin belajar.",
            "Cincin emas ini sangat berharga.",
            "Air matang di dalam gelas masih sangat panas.",
            "Pertandingan dibuka besok."
        )
    ),

    Exercise(
        id = "u141_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 在 会上 做 了 发言。",
        targetPinyin = "Lǎoshī zài huìshàng zuò le fāyán.",
        targetTranslation = "Guru menyampaikan pidato di dalam rapat.",
        correctAnswer = "Guru menyampaikan pidato di dalam rapat.",
        illustrationRes = 0,
        audioToSpeak = "老师在会上做了发言。",
        options = listOf(
            "Guru menyampaikan pidato di dalam rapat.",
            "Rapat memulai diskusi.",
            "Sejak tahun lalu dia selalu rajin belajar.",
            "Di sini ada banyak pengguna."
        )
    ),

    Exercise(
        id = "u141_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak tahun lalu dia selalu rajin belajar.",
        targetHanzi = "去年 以来 他 一直 努力 学习。",
        targetPinyin = "Qùnián yǐlái tā yīzhí nǔlì xuéxí.",
        wordChips = listOf("学习。:xuéxí.", "去年:Qùnián", "他:tā", "以来:yǐlái", "努力:nǔlì", "一直:yīzhí"),
        correctAnswer = "去年,以来,他,一直,努力,学习。",
        illustrationRes = 0,
        audioToSpeak = "去年以来他一直努力学习。"
    ),

    Exercise(
        id = "u141_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru menyampaikan pidato di dalam rapat.",
        targetHanzi = "老师 在 会上 做 了 发言。",
        targetPinyin = "Lǎoshī zài huìshàng zuò le fāyán.",
        wordChips = listOf("会上:huìshàng", "在:zài", "做:zuò", "发言。:fāyán.", "了:le", "老师:Lǎoshī"),
        correctAnswer = "老师,在,会上,做,了,发言。",
        audioToSpeak = "老师在会上做了发言。"
    )
)
