package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage1Part1Exercises = listOf(
    Exercise(
        id = "u186_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我非常感激你的帮忙",
        targetPinyin = "Wǒ fēicháng gǎnjī nǐ de bāngmáng",
        targetTranslation = "Saya sangat berterima kasih atas bantuanmu.",
        dialogueSpeakerText = "看完电影你有什么感想",
        dialogueSpeakerPinyin = "Kàn wán diànyǐng nǐ yǒu shénme gǎnxiǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("感激:gǎnjī", "非常:fēicháng", "我:Wǒ", "帮忙:bāngmáng", "的:de", "你:nǐ"),
        correctAnswer = "我,非常,感激,你,的,帮忙",
        audioToSpeak = "我非常感激你的帮忙"
    ),
    Exercise(
        id = "u186_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看完电影你有什么感想",
        targetPinyin = "Kàn wán diànyǐng nǐ yǒu shénme gǎnxiǎng",
        targetTranslation = "Setelah menonton film apa kesanmu?",
        dialogueSpeakerText = "我非常感激你的帮忙",
        dialogueSpeakerPinyin = "Wǒ fēicháng gǎnjī nǐ de bāngmáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("电影:diànyǐng", "你:nǐ", "有:yǒu", "感想:gǎnxiǎng", "完:wán", "什么:shénme", "看:Kàn"),
        correctAnswer = "看,完,电影,你,有,什么,感想",
        audioToSpeak = "看完电影你有什么感想"
    ),
    Exercise(
        id = "u186_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我非常感激你的帮忙",
        targetPinyin = "Wǒ fēicháng gǎnjī nǐ de bāngmáng",
        targetTranslation = "Saya sangat berterima kasih atas bantuanmu.",
        sentenceWithBlank = "____ 非常 感激 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "帮忙:bāngmáng", "感激:gǎnjī", "非常:fēicháng"),
        correctAnswer = "我,帮忙",
        audioToSpeak = "我非常感激你的帮忙"
    ),
    Exercise(
        id = "u186_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看完电影你有什么感想",
        targetPinyin = "Kàn wán diànyǐng nǐ yǒu shénme gǎnxiǎng",
        targetTranslation = "Setelah menonton film apa kesanmu?",
        sentenceWithBlank = "____ 完 电影 你 有 什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看:Kàn", "感想:gǎnxiǎng", "电影:diànyǐng", "你:nǐ"),
        correctAnswer = "看,感想",
        audioToSpeak = "看完电影你有什么感想"
    ),
    Exercise(
        id = "u186_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感激",
        targetPinyin = "gǎnjī",
        targetTranslation = "berterima kasih / terharu",
        correctAnswer = "berterima kasih / terharu",
        audioToSpeak = "感激",
        pictureOptions = listOf(
            PictureOption("u186_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u186_s1_p1_opt1_1", "berterima kasih / terharu", "", R.drawable.art_rel_care, true),
            PictureOption("u186_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u186_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感想",
        targetPinyin = "gǎnxiǎng",
        targetTranslation = "kesan / pemikiran",
        correctAnswer = "kesan / pemikiran",
        audioToSpeak = "感想",
        pictureOptions = listOf(
            PictureOption("u186_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u186_s1_p1_opt2_1", "kesan / pemikiran", "", R.drawable.art_rel_care, true),
            PictureOption("u186_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u186_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u186_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好感",
        targetPinyin = "hǎogǎn",
        targetTranslation = "kesan baik / simpati",
        correctAnswer = "kesan baik / simpati",
        audioToSpeak = "好感",
        pictureOptions = listOf(
            PictureOption("u186_s1_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u186_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u186_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u186_s1_p1_q3_pc1_opt2", "kesan baik / simpati", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u186_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s1_p1_m3_1", "感激", "gǎnjī", "berterima kasih / terharu"),
            MatchPairItem("u186_s1_p1_m3_2", "感想", "gǎnxiǎng", "kesan / pemikiran"),
            MatchPairItem("u186_s1_p1_m3_3", "好感", "hǎogǎn", "kesan baik / simpati")
        )
    ),

    Exercise(
        id = "u186_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berterima kasih / terharu",
        sentenceWithBlank = "感激 (________)",
        targetHanzi = "感激",
        targetPinyin = "gǎnjī",
        correctAnswer = "ganji",
        keyboardKeys = listOf("g", "a", "n", "j", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感激"
    ),

    Exercise(
        id = "u186_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesan / pemikiran",
        sentenceWithBlank = "感想 (________)",
        targetHanzi = "感想",
        targetPinyin = "gǎnxiǎng",
        correctAnswer = "ganxiang",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感想"
    ),

    Exercise(
        id = "u186_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 非常 感激 你 的 帮忙",
        targetPinyin = "Wǒ fēicháng gǎnjī nǐ de bāngmáng",
        targetTranslation = "Saya sangat berterima kasih atas bantuanmu.",
        correctAnswer = "Saya sangat berterima kasih atas bantuanmu.",
        audioToSpeak = "我非常感激你的帮忙",
        options = listOf(
            "Saya sangat berterima kasih atas bantuanmu.",
            "Dia penuh gairah terhadap pekerjaan ini.",
            "Inti dari masalah ini sangat jelas.",
            "Makna budaya buku ini sangat kaya."
        )
    ),

    Exercise(
        id = "u186_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 完 电影 你 有 什么 感想",
        targetPinyin = "Kàn wán diànyǐng nǐ yǒu shénme gǎnxiǎng",
        targetTranslation = "Setelah menonton film apa kesanmu?",
        correctAnswer = "Setelah menonton film apa kesanmu?",
        illustrationRes = 0,
        audioToSpeak = "看完电影你有什么感想",
        options = listOf(
            "Setelah menonton film apa kesanmu?",
            "Makna budaya buku ini sangat kaya.",
            "Anak muda harus punya semangat dalam bekerja.",
            "Saya sungguh mengagumi kesabaran dan keberaniannya."
        )
    ),

    Exercise(
        id = "u186_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat berterima kasih atas bantuanmu.",
        targetHanzi = "我 非常 感激 你 的 帮忙",
        targetPinyin = "Wǒ fēicháng gǎnjī nǐ de bāngmáng",
        wordChips = listOf("感激:gǎnjī", "非常:fēicháng", "我:Wǒ", "帮忙:bāngmáng", "的:de", "你:nǐ"),
        correctAnswer = "我,非常,感激,你,的,帮忙",
        illustrationRes = 0,
        audioToSpeak = "我非常感激你的帮忙"
    ),

    Exercise(
        id = "u186_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menonton film apa kesanmu?",
        targetHanzi = "看 完 电影 你 有 什么 感想",
        targetPinyin = "Kàn wán diànyǐng nǐ yǒu shénme gǎnxiǎng",
        wordChips = listOf("电影:diànyǐng", "你:nǐ", "有:yǒu", "感想:gǎnxiǎng", "完:wán", "什么:shénme", "看:Kàn"),
        correctAnswer = "看,完,电影,你,有,什么,感想",
        audioToSpeak = "看完电影你有什么感想"
    )
)

val bab186Stage1Part2Exercises = listOf(
    Exercise(
        id = "u186_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感想",
        targetPinyin = "gǎnxiǎng",
        targetTranslation = "kesan / pemikiran",
        correctAnswer = "kesan / pemikiran",
        audioToSpeak = "感想",
        pictureOptions = listOf(
            PictureOption("u186_s1_p2_opt1_1", "kesan / pemikiran", "", R.drawable.art_rel_care, true),
            PictureOption("u186_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u186_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u186_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u186_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好感",
        targetPinyin = "hǎogǎn",
        targetTranslation = "kesan baik / simpati",
        correctAnswer = "kesan baik / simpati",
        audioToSpeak = "好感",
        pictureOptions = listOf(
            PictureOption("u186_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u186_s1_p2_opt2_1", "kesan baik / simpati", "", R.drawable.art_rel_care, true),
            PictureOption("u186_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u186_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u186_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感激",
        targetPinyin = "gǎnjī",
        targetTranslation = "berterima kasih / terharu",
        correctAnswer = "berterima kasih / terharu",
        audioToSpeak = "感激",
        pictureOptions = listOf(
            PictureOption("u186_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u186_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u186_s1_p2_q3_pc1_opt3", "berterima kasih / terharu", "", R.drawable.art_rel_care, true),
            PictureOption("u186_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u186_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s1_p2_m3_1", "感激", "gǎnjī", "berterima kasih / terharu"),
            MatchPairItem("u186_s1_p2_m3_2", "感想", "gǎnxiǎng", "kesan / pemikiran"),
            MatchPairItem("u186_s1_p2_m3_3", "好感", "hǎogǎn", "kesan baik / simpati")
        )
    ),

    Exercise(
        id = "u186_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesan / pemikiran",
        sentenceWithBlank = "感想 (________)",
        targetHanzi = "感想",
        targetPinyin = "gǎnxiǎng",
        correctAnswer = "ganxiang",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感想"
    ),

    Exercise(
        id = "u186_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesan baik / simpati",
        sentenceWithBlank = "好感 (________)",
        targetHanzi = "好感",
        targetPinyin = "hǎogǎn",
        correctAnswer = "haogan",
        keyboardKeys = listOf("h", "a", "o", "g", "n", "e", "i", "u", "s", "t", "l", "m"),
        audioToSpeak = "好感"
    ),

    Exercise(
        id = "u186_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 对 这 位 新 同事 都 有 好感",
        targetPinyin = "Dàjiā duì zhè wèi xīn tóngshì dōu yǒu hǎogǎn",
        targetTranslation = "Semua orang punya kesan baik pada rekan baru ini.",
        correctAnswer = "Semua orang punya kesan baik pada rekan baru ini.",
        audioToSpeak = "大家对这位新同事都有好感",
        options = listOf(
            "Semua orang punya kesan baik pada rekan baru ini.",
            "Inti dari masalah ini sangat jelas.",
            "Makna budaya buku ini sangat kaya.",
            "Anak muda harus punya semangat dalam bekerja."
        )
    ),

    Exercise(
        id = "u186_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 感激 地 握 住 了 老师 的 手",
        targetPinyin = "Tā gǎnjī de wò zhù le lǎoshī de shǒu",
        targetTranslation = "Dia menggenggam tangan guru dengan penuh syukur.",
        correctAnswer = "Dia menggenggam tangan guru dengan penuh syukur.",
        illustrationRes = 0,
        audioToSpeak = "她感激地握住了老师的手",
        options = listOf(
            "Dia menggenggam tangan guru dengan penuh syukur.",
            "Anak muda harus punya semangat dalam bekerja.",
            "Saya sungguh mengagumi kesabaran dan keberaniannya.",
            "Tindakannya ini membuat semua orang terharu."
        )
    ),

    Exercise(
        id = "u186_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang punya kesan baik pada rekan baru ini.",
        targetHanzi = "大家 对 这 位 新 同事 都 有 好感",
        targetPinyin = "Dàjiā duì zhè wèi xīn tóngshì dōu yǒu hǎogǎn",
        wordChips = listOf("都:dōu", "这:zhè", "有:yǒu", "新:xīn", "大家:Dàjiā", "位:wèi", "同事:tóngshì", "对:duì", "好感:hǎogǎn"),
        correctAnswer = "大家,对,这,位,新,同事,都,有,好感",
        illustrationRes = 0,
        audioToSpeak = "大家对这位新同事都有好感"
    ),

    Exercise(
        id = "u186_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menggenggam tangan guru dengan penuh syukur.",
        targetHanzi = "她 感激 地 握 住 了 老师 的 手",
        targetPinyin = "Tā gǎnjī de wò zhù le lǎoshī de shǒu",
        wordChips = listOf("手:shǒu", "的:de", "她:Tā", "感激:gǎnjī", "握:wò", "住:zhù", "了:le", "地:de", "老师:lǎoshī"),
        correctAnswer = "她,感激,地,握,住,了,老师,的,手",
        audioToSpeak = "她感激地握住了老师的手"
    )
)
