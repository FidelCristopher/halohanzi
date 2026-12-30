package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage2Part1Exercises = listOf(
    Exercise(
        id = "u188_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "独居的老人常常感到孤独",
        targetPinyin = "Dújū de lǎorén chángcháng gǎndào gūdú",
        targetTranslation = "Lansia yang tinggal sendiri sering merasa kesepian.",
        dialogueSpeakerText = "有书陪伴我一点也不寂寞",
        dialogueSpeakerPinyin = "Yǒu shū péibàn wǒ yìdiǎn yě bù jìmò",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "老人:lǎorén", "感到:gǎndào", "孤独:gūdú", "独居:Dújū", "常常:chángcháng"),
        correctAnswer = "独居,的,老人,常常,感到,孤独",
        audioToSpeak = "独居的老人常常感到孤独"
    ),
    Exercise(
        id = "u188_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有书陪伴我一点也不寂寞",
        targetPinyin = "Yǒu shū péibàn wǒ yìdiǎn yě bù jìmò",
        targetTranslation = "Ditemani buku saya sama sekali tidak merasa sepi.",
        dialogueSpeakerText = "独居的老人常常感到孤独",
        dialogueSpeakerPinyin = "Dújū de lǎorén chángcháng gǎndào gūdú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:Yǒu", "寂寞:jìmò", "我:wǒ", "一点:yìdiǎn", "陪伴:péibàn", "不:bù", "书:shū", "也:yě"),
        correctAnswer = "有,书,陪伴,我,一点,也,不,寂寞",
        audioToSpeak = "有书陪伴我一点也不寂寞"
    ),
    Exercise(
        id = "u188_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "独居的老人常常感到孤独",
        targetPinyin = "Dújū de lǎorén chángcháng gǎndào gūdú",
        targetTranslation = "Lansia yang tinggal sendiri sering merasa kesepian.",
        sentenceWithBlank = "____ 的 老人 常常 感到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("独居:Dújū", "孤独:gūdú", "的:de", "老人:lǎorén"),
        correctAnswer = "独居,孤独",
        audioToSpeak = "独居的老人常常感到孤独"
    ),
    Exercise(
        id = "u188_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有书陪伴我一点也不寂寞",
        targetPinyin = "Yǒu shū péibàn wǒ yìdiǎn yě bù jìmò",
        targetTranslation = "Ditemani buku saya sama sekali tidak merasa sepi.",
        sentenceWithBlank = "____ 书 陪伴 我 一点 也 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "寂寞:jìmò", "我:wǒ", "一点:yìdiǎn"),
        correctAnswer = "有,寂寞",
        audioToSpeak = "有书陪伴我一点也不寂寞"
    ),
    Exercise(
        id = "u188_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孤独",
        targetPinyin = "gūdú",
        targetTranslation = "kesepian / sendiri",
        correctAnswer = "kesepian / sendiri",
        audioToSpeak = "孤独",
        pictureOptions = listOf(
            PictureOption("u188_s2_p1_opt1_1", "kesepian / sendiri", "", R.drawable.art_person_single, true),
            PictureOption("u188_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u188_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u188_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u188_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寂寞",
        targetPinyin = "jìmò",
        targetTranslation = "sepi / sunyi",
        correctAnswer = "sepi / sunyi",
        audioToSpeak = "寂寞",
        pictureOptions = listOf(
            PictureOption("u188_s2_p1_opt2_1", "sepi / sunyi", "", R.drawable.art_person_single, true),
            PictureOption("u188_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u188_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u188_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u188_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愁",
        targetPinyin = "chóu",
        targetTranslation = "sedih / risau",
        correctAnswer = "sedih / risau",
        audioToSpeak = "愁",
        pictureOptions = listOf(
            PictureOption("u188_s2_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u188_s2_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u188_s2_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u188_s2_p1_q3_pc1_opt4", "sedih / risau", "", R.drawable.art_emotion_worry, true)
        )
    ),
    Exercise(
        id = "u188_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s2_p1_m3_1", "孤独", "gūdú", "kesepian / sendiri"),
            MatchPairItem("u188_s2_p1_m3_2", "寂寞", "jìmò", "sepi / sunyi"),
            MatchPairItem("u188_s2_p1_m3_3", "愁", "chóu", "sedih / risau")
        )
    ),

    Exercise(
        id = "u188_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesepian / sendiri",
        sentenceWithBlank = "孤独 (________)",
        targetHanzi = "孤独",
        targetPinyin = "gūdú",
        correctAnswer = "gudu",
        keyboardKeys = listOf("g", "u", "d", "a", "e", "i", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "孤独"
    ),

    Exercise(
        id = "u188_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepi / sunyi",
        sentenceWithBlank = "寂寞 (________)",
        targetHanzi = "寂寞",
        targetPinyin = "jìmò",
        correctAnswer = "jimo",
        keyboardKeys = listOf("j", "i", "m", "o", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "寂寞"
    ),

    Exercise(
        id = "u188_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "独居 的 老人 常常 感到 孤独",
        targetPinyin = "Dújū de lǎorén chángcháng gǎndào gūdú",
        targetTranslation = "Lansia yang tinggal sendiri sering merasa kesepian.",
        correctAnswer = "Lansia yang tinggal sendiri sering merasa kesepian.",
        audioToSpeak = "独居的老人常常感到孤独",
        options = listOf(
            "Lansia yang tinggal sendiri sering merasa kesepian.",
            "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
            "Baru tiba di kota asing pasti terasa kesepian.",
            "Gagal sekali jangan sampai patah semangat."
        )
    ),

    Exercise(
        id = "u188_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 书 陪伴 我 一点 也 不 寂寞",
        targetPinyin = "Yǒu shū péibàn wǒ yìdiǎn yě bù jìmò",
        targetTranslation = "Ditemani buku saya sama sekali tidak merasa sepi.",
        correctAnswer = "Ditemani buku saya sama sekali tidak merasa sepi.",
        illustrationRes = 0,
        audioToSpeak = "有书陪伴我一点也不寂寞",
        options = listOf(
            "Ditemani buku saya sama sekali tidak merasa sepi.",
            "Meskipun menghadapi kesulitan jangan pernah putus asa.",
            "Dia berusaha mengatasi ketakutannya pada gelap.",
            "Jangan berkecil hati, lain kali pasti lebih baik."
        )
    ),

    Exercise(
        id = "u188_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lansia yang tinggal sendiri sering merasa kesepian.",
        targetHanzi = "独居 的 老人 常常 感到 孤独",
        targetPinyin = "Dújū de lǎorén chángcháng gǎndào gūdú",
        wordChips = listOf("的:de", "老人:lǎorén", "感到:gǎndào", "孤独:gūdú", "独居:Dújū", "常常:chángcháng"),
        correctAnswer = "独居,的,老人,常常,感到,孤独",
        illustrationRes = 0,
        audioToSpeak = "独居的老人常常感到孤独"
    ),

    Exercise(
        id = "u188_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ditemani buku saya sama sekali tidak merasa sepi.",
        targetHanzi = "有 书 陪伴 我 一点 也 不 寂寞",
        targetPinyin = "Yǒu shū péibàn wǒ yìdiǎn yě bù jìmò",
        wordChips = listOf("有:Yǒu", "寂寞:jìmò", "我:wǒ", "一点:yìdiǎn", "陪伴:péibàn", "不:bù", "书:shū", "也:yě"),
        correctAnswer = "有,书,陪伴,我,一点,也,不,寂寞",
        audioToSpeak = "有书陪伴我一点也不寂寞"
    )
)

val bab188Stage2Part2Exercises = listOf(
    Exercise(
        id = "u188_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寂寞",
        targetPinyin = "jìmò",
        targetTranslation = "sepi / sunyi",
        correctAnswer = "sepi / sunyi",
        audioToSpeak = "寂寞",
        pictureOptions = listOf(
            PictureOption("u188_s2_p2_opt1_1", "sepi / sunyi", "", R.drawable.art_person_single, true),
            PictureOption("u188_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u188_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u188_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u188_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愁",
        targetPinyin = "chóu",
        targetTranslation = "sedih / risau",
        correctAnswer = "sedih / risau",
        audioToSpeak = "愁",
        pictureOptions = listOf(
            PictureOption("u188_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u188_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u188_s2_p2_opt2_1", "sedih / risau", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u188_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孤独",
        targetPinyin = "gūdú",
        targetTranslation = "kesepian / sendiri",
        correctAnswer = "kesepian / sendiri",
        audioToSpeak = "孤独",
        pictureOptions = listOf(
            PictureOption("u188_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u188_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u188_s2_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u188_s2_p2_q3_pc1_opt2", "kesepian / sendiri", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u188_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s2_p2_m3_1", "孤独", "gūdú", "kesepian / sendiri"),
            MatchPairItem("u188_s2_p2_m3_2", "寂寞", "jìmò", "sepi / sunyi"),
            MatchPairItem("u188_s2_p2_m3_3", "愁", "chóu", "sedih / risau")
        )
    ),

    Exercise(
        id = "u188_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepi / sunyi",
        sentenceWithBlank = "寂寞 (________)",
        targetHanzi = "寂寞",
        targetPinyin = "jìmò",
        correctAnswer = "jimo",
        keyboardKeys = listOf("j", "i", "m", "o", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "寂寞"
    ),

    Exercise(
        id = "u188_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedih / risau",
        sentenceWithBlank = "愁 (________)",
        targetHanzi = "愁",
        targetPinyin = "chóu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "愁"
    ),

    Exercise(
        id = "u188_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 愁 了 办法 总 比 困难 多",
        targetPinyin = "Bié chóu le bànfǎ zǒng bǐ kùnnan duō",
        targetTranslation = "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
        correctAnswer = "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
        audioToSpeak = "别愁了办法总比困难多",
        options = listOf(
            "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
            "Baru tiba di kota asing pasti terasa kesepian.",
            "Gagal sekali jangan sampai patah semangat.",
            "Meskipun menghadapi kesulitan jangan pernah putus asa."
        )
    ),

    Exercise(
        id = "u188_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚 到 陌生 城市 难免 会 孤独",
        targetPinyin = "Gāng dào mòshēng chéngshì nánmiǎn huì gūdú",
        targetTranslation = "Baru tiba di kota asing pasti terasa kesepian.",
        correctAnswer = "Baru tiba di kota asing pasti terasa kesepian.",
        illustrationRes = 0,
        audioToSpeak = "刚到陌生城市难免会孤独",
        options = listOf(
            "Baru tiba di kota asing pasti terasa kesepian.",
            "Dia berusaha mengatasi ketakutannya pada gelap.",
            "Jangan berkecil hati, lain kali pasti lebih baik.",
            "Masalah insomnia sudah lama mengganggunya."
        )
    ),

    Exercise(
        id = "u188_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
        targetHanzi = "别 愁 了 办法 总 比 困难 多",
        targetPinyin = "Bié chóu le bànfǎ zǒng bǐ kùnnan duō",
        wordChips = listOf("比:bǐ", "办法:bànfǎ", "困难:kùnnan", "愁:chóu", "总:zǒng", "别:Bié", "多:duō", "了:le"),
        correctAnswer = "别,愁,了,办法,总,比,困难,多",
        illustrationRes = 0,
        audioToSpeak = "别愁了办法总比困难多"
    ),

    Exercise(
        id = "u188_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baru tiba di kota asing pasti terasa kesepian.",
        targetHanzi = "刚 到 陌生 城市 难免 会 孤独",
        targetPinyin = "Gāng dào mòshēng chéngshì nánmiǎn huì gūdú",
        wordChips = listOf("孤独:gūdú", "城市:chéngshì", "会:huì", "到:dào", "难免:nánmiǎn", "刚:Gāng", "陌生:mòshēng"),
        correctAnswer = "刚,到,陌生,城市,难免,会,孤独",
        audioToSpeak = "刚到陌生城市难免会孤独"
    )
)
