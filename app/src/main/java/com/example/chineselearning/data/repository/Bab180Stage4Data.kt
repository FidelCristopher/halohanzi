package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage4Part1Exercises = listOf(
    Exercise(
        id = "u180_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我买了一套衣服。",
        targetPinyin = "Wǒ mǎi le yītào yīfu.",
        targetTranslation = "Saya membeli satu stel pakaian.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "了:le", "一套:yītào", "衣服。:yīfu.", "买:mǎi"),
        correctAnswer = "我,买,了,一套,衣服。",
        audioToSpeak = "我买了一套衣服。"
    ),
    Exercise(
        id = "u180_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这集电视很好看。",
        targetPinyin = "Zhè jí diànshì hěn hǎokàn.",
        targetTranslation = "Episode acara TV ini sangat seru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好看。:hǎokàn.", "这:Zhè", "电视:diànshì", "很:hěn", "集:jí"),
        correctAnswer = "这,集,电视,很,好看。",
        audioToSpeak = "这集电视很好看。"
    ),
    Exercise(
        id = "u180_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我买了一套衣服。",
        targetPinyin = "Wǒ mǎi le yītào yīfu.",
        targetTranslation = "Saya membeli satu stel pakaian.",
        sentenceWithBlank = "____ 买 了 一套 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "衣服。:yīfu.", "了:le", "一套:yītào"),
        correctAnswer = "我,衣服。",
        audioToSpeak = "我买了一套衣服。"
    ),
    Exercise(
        id = "u180_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这集电视很好看。",
        targetPinyin = "Zhè jí diànshì hěn hǎokàn.",
        targetTranslation = "Episode acara TV ini sangat seru.",
        sentenceWithBlank = "____ 集 电视 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好看。:hǎokàn.", "电视:diànshì", "很:hěn"),
        correctAnswer = "这,好看。",
        audioToSpeak = "这集电视很好看。"
    ),
    Exercise(
        id = "u180_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "册",
        targetPinyin = "cè",
        targetTranslation = "kata bantu bilangan untuk b.",
        correctAnswer = "kata bantu bilangan untuk b.",
        audioToSpeak = "册",
        pictureOptions = listOf(
            PictureOption("u180_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u180_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u180_s4_p1_opt1_1", "kata bantu bilangan untuk b.", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u180_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集",
        targetPinyin = "jí",
        targetTranslation = "episode, jilid; kumpulan",
        correctAnswer = "episode, jilid; kumpulan",
        audioToSpeak = "集",
        pictureOptions = listOf(
            PictureOption("u180_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u180_s4_p1_opt2_1", "episode, jilid; kumpulan", "", R.drawable.art_rel_couple, true),
            PictureOption("u180_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u180_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u180_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "套",
        targetPinyin = "tào",
        targetTranslation = "set, stel, perangkat",
        correctAnswer = "set, stel, perangkat",
        audioToSpeak = "套",
        pictureOptions = listOf(
            PictureOption("u180_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s4_p1_q3_pc1_opt1", "set, stel, perangkat", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u180_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u180_s4_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u180_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s4_p1_m3_1", "册", "cè", "kata bantu bilangan untuk b."),
            MatchPairItem("u180_s4_p1_m3_2", "集", "jí", "episode, jilid; kumpulan"),
            MatchPairItem("u180_s4_p1_m3_3", "套", "tào", "set, stel, perangkat")
        )
    ),

    Exercise(
        id = "u180_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata bantu bilangan untuk b.",
        sentenceWithBlank = "册 (________)",
        targetHanzi = "册",
        targetPinyin = "cè",
        correctAnswer = "ce",
        keyboardKeys = listOf("c", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "册"
    ),

    Exercise(
        id = "u180_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "episode, jilid; kumpulan",
        sentenceWithBlank = "集 (________)",
        targetHanzi = "集",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "集"
    ),

    Exercise(
        id = "u180_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 买 了 一套 衣服。",
        targetPinyin = "Wǒ mǎi le yītào yīfu.",
        targetTranslation = "Saya membeli satu stel pakaian.",
        correctAnswer = "Saya membeli satu stel pakaian.",
        audioToSpeak = "我买了一套衣服。",
        options = listOf(
            "Saya membeli satu stel pakaian.",
            "Kelompok buah ini sangat segar.",
            "Rombongan anak muda itu sedang bermain basket.",
            "Sekolah baru membeli sekumpulan komputer."
        )
    ),

    Exercise(
        id = "u180_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 集 电视 很 好看。",
        targetPinyin = "Zhè jí diànshì hěn hǎokàn.",
        targetTranslation = "Episode acara TV ini sangat seru.",
        correctAnswer = "Episode acara TV ini sangat seru.",
        illustrationRes = 0,
        audioToSpeak = "这集电视很好看。",
        options = listOf(
            "Episode acara TV ini sangat seru.",
            "Tadi malam saya menonton dua episode drama baru.",
            "Saya punya sepasang kacamata.",
            "Di atas meja ada sebatang pena."
        )
    ),

    Exercise(
        id = "u180_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya membeli satu stel pakaian.",
        targetHanzi = "我 买 了 一套 衣服。",
        targetPinyin = "Wǒ mǎi le yītào yīfu.",
        wordChips = listOf("我:Wǒ", "了:le", "一套:yītào", "衣服。:yīfu.", "买:mǎi"),
        correctAnswer = "我,买,了,一套,衣服。",
        illustrationRes = 0,
        audioToSpeak = "我买了一套衣服。"
    ),

    Exercise(
        id = "u180_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Episode acara TV ini sangat seru.",
        targetHanzi = "这 集 电视 很 好看。",
        targetPinyin = "Zhè jí diànshì hěn hǎokàn.",
        wordChips = listOf("好看。:hǎokàn.", "这:Zhè", "电视:diànshì", "很:hěn", "集:jí"),
        correctAnswer = "这,集,电视,很,好看。",
        audioToSpeak = "这集电视很好看。"
    )
)

val bab180Stage4Part2Exercises = listOf(
    Exercise(
        id = "u180_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集",
        targetPinyin = "jí",
        targetTranslation = "episode, jilid; kumpulan",
        correctAnswer = "episode, jilid; kumpulan",
        audioToSpeak = "集",
        pictureOptions = listOf(
            PictureOption("u180_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s4_p2_opt1_1", "episode, jilid; kumpulan", "", R.drawable.art_med_healthy, true)
        )
    ),

    Exercise(
        id = "u180_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "套",
        targetPinyin = "tào",
        targetTranslation = "set, stel, perangkat",
        correctAnswer = "set, stel, perangkat",
        audioToSpeak = "套",
        pictureOptions = listOf(
            PictureOption("u180_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u180_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u180_s4_p2_opt2_1", "set, stel, perangkat", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u180_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u180_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "册",
        targetPinyin = "cè",
        targetTranslation = "kata bantu bilangan untuk b.",
        correctAnswer = "kata bantu bilangan untuk b.",
        audioToSpeak = "册",
        pictureOptions = listOf(
            PictureOption("u180_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s4_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u180_s4_p2_q3_pc1_opt4", "kata bantu bilangan untuk b.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u180_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s4_p2_m3_1", "册", "cè", "kata bantu bilangan untuk b."),
            MatchPairItem("u180_s4_p2_m3_2", "集", "jí", "episode, jilid; kumpulan"),
            MatchPairItem("u180_s4_p2_m3_3", "套", "tào", "set, stel, perangkat")
        )
    ),

    Exercise(
        id = "u180_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "episode, jilid; kumpulan",
        sentenceWithBlank = "集 (________)",
        targetHanzi = "集",
        targetPinyin = "jí",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "集"
    ),

    Exercise(
        id = "u180_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "set, stel, perangkat",
        sentenceWithBlank = "套 (________)",
        targetHanzi = "套",
        targetPinyin = "tào",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "套"
    ),

    Exercise(
        id = "u180_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这套 汉语 书 一共 有三 册。",
        targetPinyin = "Zhètào Hànyǔ shū yígòng yǒusān cè.",
        targetTranslation = "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
        correctAnswer = "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
        audioToSpeak = "这套汉语书一共有三册。",
        options = listOf(
            "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
            "Rombongan anak muda itu sedang bermain basket.",
            "Sekolah baru membeli sekumpulan komputer.",
            "Saya membeli satu stel pakaian."
        )
    ),

    Exercise(
        id = "u180_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我昨晚 看了 两 集 新 剧。",
        targetPinyin = "Wǒzuówǎn kànle liǎng jí xīn jù.",
        targetTranslation = "Tadi malam saya menonton dua episode drama baru.",
        correctAnswer = "Tadi malam saya menonton dua episode drama baru.",
        illustrationRes = 0,
        audioToSpeak = "我昨晚看了两集新剧。",
        options = listOf(
            "Tadi malam saya menonton dua episode drama baru.",
            "Saya punya sepasang kacamata.",
            "Di atas meja ada sebatang pena.",
            "Ibu membelikan saya sebuah pisang."
        )
    ),

    Exercise(
        id = "u180_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
        targetHanzi = "这套 汉语 书 一共 有三 册。",
        targetPinyin = "Zhètào Hànyǔ shū yígòng yǒusān cè.",
        wordChips = listOf("这套:Zhètào", "有三:yǒusān", "册。:cè.", "汉语:Hànyǔ", "一共:yígòng", "书:shū"),
        correctAnswer = "这套,汉语,书,一共,有三,册。",
        illustrationRes = 0,
        audioToSpeak = "这套汉语书一共有三册。"
    ),

    Exercise(
        id = "u180_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tadi malam saya menonton dua episode drama baru.",
        targetHanzi = "我昨晚 看了 两 集 新 剧。",
        targetPinyin = "Wǒzuówǎn kànle liǎng jí xīn jù.",
        wordChips = listOf("我昨晚:Wǒzuówǎn", "看了:kànle", "新:xīn", "两:liǎng", "剧。:jù.", "集:jí"),
        correctAnswer = "我昨晚,看了,两,集,新,剧。",
        audioToSpeak = "我昨晚看了两集新剧。"
    )
)
