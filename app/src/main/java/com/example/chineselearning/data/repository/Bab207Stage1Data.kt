package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage1Part1Exercises = listOf(
    Exercise(
        id = "u207_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "交警用规范的手势指挥着交通",
        targetPinyin = "Jiāojǐng yòng guīfàn de shǒushì zhǐhuī zhe jiāotōng",
        targetTranslation = "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar.",
        dialogueSpeakerText = "他虽然言语不多但为人很热心",
        dialogueSpeakerPinyin = "Tā suīrán yányǔ bù duō dàn wéirén hěn rèxīn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("规范:guīfàn", "用:yòng", "指挥:zhǐhuī", "着:zhe", "交通:jiāotōng", "的:de", "交警:Jiāojǐng", "手势:shǒushì"),
        correctAnswer = "交警,用,规范,的,手势,指挥,着,交通",
        audioToSpeak = "交警用规范的手势指挥着交通"
    ),
    Exercise(
        id = "u207_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他虽然言语不多但为人很热心",
        targetPinyin = "Tā suīrán yányǔ bù duō dàn wéirén hěn rèxīn",
        targetTranslation = "Dia meski tidak banyak bicara tetapi sangat ramah.",
        dialogueSpeakerText = "交警用规范的手势指挥着交通",
        dialogueSpeakerPinyin = "Jiāojǐng yòng guīfàn de shǒushì zhǐhuī zhe jiāotōng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("言语:yányǔ", "多:duō", "虽然:suīrán", "很:hěn", "热心:rèxīn", "但:dàn", "他:Tā", "为人:wéirén", "不:bù"),
        correctAnswer = "他,虽然,言语,不,多,但,为人,很,热心",
        audioToSpeak = "他虽然言语不多但为人很热心"
    ),
    Exercise(
        id = "u207_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "交警用规范的手势指挥着交通",
        targetPinyin = "Jiāojǐng yòng guīfàn de shǒushì zhǐhuī zhe jiāotōng",
        targetTranslation = "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar.",
        sentenceWithBlank = "____ 用 规范 的 手势 指挥 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("交警:Jiāojǐng", "交通:jiāotōng", "规范:guīfàn", "用:yòng"),
        correctAnswer = "交警,交通",
        audioToSpeak = "交警用规范的手势指挥着交通"
    ),
    Exercise(
        id = "u207_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他虽然言语不多但为人很热心",
        targetPinyin = "Tā suīrán yányǔ bù duō dàn wéirén hěn rèxīn",
        targetTranslation = "Dia meski tidak banyak bicara tetapi sangat ramah.",
        sentenceWithBlank = "____ 虽然 言语 不 多 但 为人 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "热心:rèxīn", "言语:yányǔ", "多:duō"),
        correctAnswer = "他,热心",
        audioToSpeak = "他虽然言语不多但为人很热心"
    ),
    Exercise(
        id = "u207_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手势",
        targetPinyin = "shǒushì",
        targetTranslation = "gestur / isyarat tangan",
        correctAnswer = "gestur / isyarat tangan",
        audioToSpeak = "手势",
        pictureOptions = listOf(
            PictureOption("u207_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s1_p1_opt1_1", "gestur / isyarat tangan", "", R.drawable.art_weather_snow, true),
            PictureOption("u207_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u207_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "言语",
        targetPinyin = "yányǔ",
        targetTranslation = "perkataan / ucapan",
        correctAnswer = "perkataan / ucapan",
        audioToSpeak = "言语",
        pictureOptions = listOf(
            PictureOption("u207_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u207_s1_p1_opt2_1", "perkataan / ucapan", "", R.drawable.art_body_mouth, true),
            PictureOption("u207_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u207_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u207_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称作",
        targetPinyin = "chēngzuò",
        targetTranslation = "disebut sebagai / dinamakan",
        correctAnswer = "disebut sebagai / dinamakan",
        audioToSpeak = "称作",
        pictureOptions = listOf(
            PictureOption("u207_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u207_s1_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u207_s1_p1_q3_pc1_opt2", "disebut sebagai / dinamakan", "", R.drawable.art_action_eat, true),
            PictureOption("u207_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u207_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s1_p1_m3_1", "手势", "shǒushì", "gestur / isyarat tangan"),
            MatchPairItem("u207_s1_p1_m3_2", "言语", "yányǔ", "perkataan / ucapan"),
            MatchPairItem("u207_s1_p1_m3_3", "称作", "chēngzuò", "disebut sebagai / dinamakan")
        )
    ),

    Exercise(
        id = "u207_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gestur / isyarat tangan",
        sentenceWithBlank = "手势 (________)",
        targetHanzi = "手势",
        targetPinyin = "shǒushì",
        correctAnswer = "shoushi",
        keyboardKeys = listOf("s", "h", "o", "u", "i", "a", "e", "n", "g", "t", "l", "m"),
        audioToSpeak = "手势"
    ),

    Exercise(
        id = "u207_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perkataan / ucapan",
        sentenceWithBlank = "言语 (________)",
        targetHanzi = "言语",
        targetPinyin = "yányǔ",
        correctAnswer = "yanyu",
        keyboardKeys = listOf("y", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "言语"
    ),

    Exercise(
        id = "u207_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "交警 用 规范 的 手势 指挥 着 交通",
        targetPinyin = "Jiāojǐng yòng guīfàn de shǒushì zhǐhuī zhe jiāotōng",
        targetTranslation = "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar.",
        correctAnswer = "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar.",
        audioToSpeak = "交警用规范的手势指挥着交通",
        options = listOf(
            "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar.",
            "Dia menggulung lengan baju mulai membantu ibu mencuci sayur.",
            "Malam hari angin dingin, sampirkan jaket saat keluar.",
            "Dia berlutut satu lutut melamar gadis tercintanya."
        )
    ),

    Exercise(
        id = "u207_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 虽然 言语 不 多 但 为人 很 热心",
        targetPinyin = "Tā suīrán yányǔ bù duō dàn wéirén hěn rèxīn",
        targetTranslation = "Dia meski tidak banyak bicara tetapi sangat ramah.",
        correctAnswer = "Dia meski tidak banyak bicara tetapi sangat ramah.",
        illustrationRes = 0,
        audioToSpeak = "他虽然言语不多但为人很热心",
        options = listOf(
            "Dia meski tidak banyak bicara tetapi sangat ramah.",
            "Dia berlutut satu lutut melamar gadis tercintanya.",
            "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
            "Tali sepatumu lepas, cepat jongkok dan ikat."
        )
    ),

    Exercise(
        id = "u207_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Polisi lalu lintas mengatur jalan dengan isyarat tangan standar.",
        targetHanzi = "交警 用 规范 的 手势 指挥 着 交通",
        targetPinyin = "Jiāojǐng yòng guīfàn de shǒushì zhǐhuī zhe jiāotōng",
        wordChips = listOf("规范:guīfàn", "用:yòng", "指挥:zhǐhuī", "着:zhe", "交通:jiāotōng", "的:de", "交警:Jiāojǐng", "手势:shǒushì"),
        correctAnswer = "交警,用,规范,的,手势,指挥,着,交通",
        illustrationRes = 0,
        audioToSpeak = "交警用规范的手势指挥着交通"
    ),

    Exercise(
        id = "u207_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meski tidak banyak bicara tetapi sangat ramah.",
        targetHanzi = "他 虽然 言语 不 多 但 为人 很 热心",
        targetPinyin = "Tā suīrán yányǔ bù duō dàn wéirén hěn rèxīn",
        wordChips = listOf("言语:yányǔ", "多:duō", "虽然:suīrán", "很:hěn", "热心:rèxīn", "但:dàn", "他:Tā", "为人:wéirén", "不:bù"),
        correctAnswer = "他,虽然,言语,不,多,但,为人,很,热心",
        audioToSpeak = "他虽然言语不多但为人很热心"
    )
)

val bab207Stage1Part2Exercises = listOf(
    Exercise(
        id = "u207_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "言语",
        targetPinyin = "yányǔ",
        targetTranslation = "perkataan / ucapan",
        correctAnswer = "perkataan / ucapan",
        audioToSpeak = "言语",
        pictureOptions = listOf(
            PictureOption("u207_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u207_s1_p2_opt1_1", "perkataan / ucapan", "", R.drawable.art_body_mouth, true),
            PictureOption("u207_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u207_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称作",
        targetPinyin = "chēngzuò",
        targetTranslation = "disebut sebagai / dinamakan",
        correctAnswer = "disebut sebagai / dinamakan",
        audioToSpeak = "称作",
        pictureOptions = listOf(
            PictureOption("u207_s1_p2_opt2_1", "disebut sebagai / dinamakan", "", R.drawable.art_action_eat, true),
            PictureOption("u207_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u207_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u207_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u207_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手势",
        targetPinyin = "shǒushì",
        targetTranslation = "gestur / isyarat tangan",
        correctAnswer = "gestur / isyarat tangan",
        audioToSpeak = "手势",
        pictureOptions = listOf(
            PictureOption("u207_s1_p2_q3_pc1_opt4", "gestur / isyarat tangan", "", R.drawable.art_weather_snow, true),
            PictureOption("u207_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u207_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s1_p2_m3_1", "手势", "shǒushì", "gestur / isyarat tangan"),
            MatchPairItem("u207_s1_p2_m3_2", "言语", "yányǔ", "perkataan / ucapan"),
            MatchPairItem("u207_s1_p2_m3_3", "称作", "chēngzuò", "disebut sebagai / dinamakan")
        )
    ),

    Exercise(
        id = "u207_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perkataan / ucapan",
        sentenceWithBlank = "言语 (________)",
        targetHanzi = "言语",
        targetPinyin = "yányǔ",
        correctAnswer = "yanyu",
        keyboardKeys = listOf("y", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "言语"
    ),

    Exercise(
        id = "u207_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disebut sebagai / dinamakan",
        sentenceWithBlank = "称作 (________)",
        targetHanzi = "称作",
        targetPinyin = "chēngzuò",
        correctAnswer = "chengzuo",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "z", "u", "o", "a", "i", "s", "t"),
        audioToSpeak = "称作"
    ),

    Exercise(
        id = "u207_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 风景 美 得 被 称作 人间 天堂",
        targetPinyin = "Zhèlǐ de fēngjǐng měi de bèi chēngzuò rénjiān tiāntáng",
        targetTranslation = "Pemandangan di sini begitu indah hingga disebut surga dunia.",
        correctAnswer = "Pemandangan di sini begitu indah hingga disebut surga dunia.",
        audioToSpeak = "这里的风景美得被称作人间天堂",
        options = listOf(
            "Pemandangan di sini begitu indah hingga disebut surga dunia.",
            "Malam hari angin dingin, sampirkan jaket saat keluar.",
            "Dia berlutut satu lutut melamar gadis tercintanya.",
            "Gulung poster ini perlahan lalu masukkan ke dalam tas."
        )
    ),

    Exercise(
        id = "u207_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "演讲 时 配合 适当 手势 会 更 有 感染力",
        targetPinyin = "Yǎnjiǎng shí pèihé shìdàng shǒushì huì gèng yǒu gǎnrǎnlì",
        targetTranslation = "Saat berpidato memadukan gestur yang pas akan lebih berdaya tarik.",
        correctAnswer = "Saat berpidato memadukan gestur yang pas akan lebih berdaya tarik.",
        illustrationRes = 0,
        audioToSpeak = "演讲时配合适当手势会更有感染力",
        options = listOf(
            "Saat berpidato memadukan gestur yang pas akan lebih berdaya tarik.",
            "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
            "Tali sepatumu lepas, cepat jongkok dan ikat.",
            "Setelah rapat bubar ayo kita makan bersama."
        )
    ),

    Exercise(
        id = "u207_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandangan di sini begitu indah hingga disebut surga dunia.",
        targetHanzi = "这里 的 风景 美 得 被 称作 人间 天堂",
        targetPinyin = "Zhèlǐ de fēngjǐng měi de bèi chēngzuò rénjiān tiāntáng",
        wordChips = listOf("得:de", "称作:chēngzuò", "风景:fēngjǐng", "美:měi", "的:de", "这里:Zhèlǐ", "人间:rénjiān", "天堂:tiāntáng", "被:bèi"),
        correctAnswer = "这里,的,风景,美,得,被,称作,人间,天堂",
        illustrationRes = 0,
        audioToSpeak = "这里的风景美得被称作人间天堂"
    ),

    Exercise(
        id = "u207_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berpidato memadukan gestur yang pas akan lebih berdaya tarik.",
        targetHanzi = "演讲 时 配合 适当 手势 会 更 有 感染力",
        targetPinyin = "Yǎnjiǎng shí pèihé shìdàng shǒushì huì gèng yǒu gǎnrǎnlì",
        wordChips = listOf("有:yǒu", "演讲:Yǎnjiǎng", "感染力:gǎnrǎnlì", "配合:pèihé", "会:huì", "适当:shìdàng", "时:shí", "手势:shǒushì", "更:gèng"),
        correctAnswer = "演讲,时,配合,适当,手势,会,更,有,感染力",
        audioToSpeak = "演讲时配合适当手势会更有感染力"
    )
)
