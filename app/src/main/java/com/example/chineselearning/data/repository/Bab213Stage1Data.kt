package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage1Part1Exercises = listOf(
    Exercise(
        id = "u213_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她在游泳决赛中夺得了金牌",
        targetPinyin = "Tā zài yóuyǒng juésài zhōng duódé le jīnpái",
        targetTranslation = "Dia meraih medali emas di final renang.",
        dialogueSpeakerText = "虽然只拿到银牌但他已经发挥得很好了",
        dialogueSpeakerPinyin = "Suīrán zhǐ ná dào yínpái dàn tā yǐjīng fāhuī de hěn hǎo le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("夺得:duódé", "决赛:juésài", "游泳:yóuyǒng", "在:zài", "金牌:jīnpái", "了:le", "中:zhōng", "她:Tā"),
        correctAnswer = "她,在,游泳,决赛,中,夺得,了,金牌",
        audioToSpeak = "她在游泳决赛中夺得了金牌"
    ),
    Exercise(
        id = "u213_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然只拿到银牌但他已经发挥得很好了",
        targetPinyin = "Suīrán zhǐ ná dào yínpái dàn tā yǐjīng fāhuī de hěn hǎo le",
        targetTranslation = "Meski hanya meraih perak dia sudah tampil sangat baik.",
        dialogueSpeakerText = "她在游泳决赛中夺得了金牌",
        dialogueSpeakerPinyin = "Tā zài yóuyǒng juésài zhōng duódé le jīnpái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("得:de", "到:dào", "发挥:fāhuī", "好:hǎo", "只:zhǐ", "了:le", "虽然:Suīrán", "已经:yǐjīng", "银牌:yínpái", "拿:ná", "但:dàn", "他:tā", "很:hěn"),
        correctAnswer = "虽然,只,拿,到,银牌,但,他,已经,发挥,得,很,好,了",
        audioToSpeak = "虽然只拿到银牌但他已经发挥得很好了"
    ),
    Exercise(
        id = "u213_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她在游泳决赛中夺得了金牌",
        targetPinyin = "Tā zài yóuyǒng juésài zhōng duódé le jīnpái",
        targetTranslation = "Dia meraih medali emas di final renang.",
        sentenceWithBlank = "____ 在 游泳 决赛 中 夺得 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "金牌:jīnpái", "夺得:duódé", "决赛:juésài"),
        correctAnswer = "她,金牌",
        audioToSpeak = "她在游泳决赛中夺得了金牌"
    ),
    Exercise(
        id = "u213_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然只拿到银牌但他已经发挥得很好了",
        targetPinyin = "Suīrán zhǐ ná dào yínpái dàn tā yǐjīng fāhuī de hěn hǎo le",
        targetTranslation = "Meski hanya meraih perak dia sudah tampil sangat baik.",
        sentenceWithBlank = "____ 只 拿 到 银牌 但 他 已经 发挥 得 很 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "了:le", "得:de", "到:dào"),
        correctAnswer = "虽然,了",
        audioToSpeak = "虽然只拿到银牌但他已经发挥得很好了"
    ),
    Exercise(
        id = "u213_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金牌",
        targetPinyin = "jīnpái",
        targetTranslation = "medali emas",
        correctAnswer = "medali emas",
        audioToSpeak = "金牌",
        pictureOptions = listOf(
            PictureOption("u213_s1_p1_opt1_1", "medali emas", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u213_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u213_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u213_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银牌",
        targetPinyin = "yínpái",
        targetTranslation = "medali perak",
        correctAnswer = "medali perak",
        audioToSpeak = "银牌",
        pictureOptions = listOf(
            PictureOption("u213_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u213_s1_p1_opt2_1", "medali perak", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u213_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铜牌",
        targetPinyin = "tóngpái",
        targetTranslation = "medali perunggu",
        correctAnswer = "medali perunggu",
        audioToSpeak = "铜牌",
        pictureOptions = listOf(
            PictureOption("u213_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s1_p1_q3_pc1_opt4", "medali perunggu", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u213_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u213_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s1_p1_m3_1", "金牌", "jīnpái", "medali emas"),
            MatchPairItem("u213_s1_p1_m3_2", "银牌", "yínpái", "medali perak"),
            MatchPairItem("u213_s1_p1_m3_3", "铜牌", "tóngpái", "medali perunggu")
        )
    ),

    Exercise(
        id = "u213_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "medali emas",
        sentenceWithBlank = "金牌 (________)",
        targetHanzi = "金牌",
        targetPinyin = "jīnpái",
        correctAnswer = "jinpai",
        keyboardKeys = listOf("j", "i", "n", "p", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "金牌"
    ),

    Exercise(
        id = "u213_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "medali perak",
        sentenceWithBlank = "银牌 (________)",
        targetHanzi = "银牌",
        targetPinyin = "yínpái",
        correctAnswer = "yinpai",
        keyboardKeys = listOf("y", "i", "n", "p", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "银牌"
    ),

    Exercise(
        id = "u213_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 在 游泳 决赛 中 夺得 了 金牌",
        targetPinyin = "Tā zài yóuyǒng juésài zhōng duódé le jīnpái",
        targetTranslation = "Dia meraih medali emas di final renang.",
        correctAnswer = "Dia meraih medali emas di final renang.",
        audioToSpeak = "她在游泳决赛中夺得了金牌",
        options = listOf(
            "Dia meraih medali emas di final renang.",
            "Di podium atlet dengan bangga mengangkat medali.",
            "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
            "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun."
        )
    ),

    Exercise(
        id = "u213_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "虽然 只 拿 到 银牌 但 他 已经 发挥 得 很 好 了",
        targetPinyin = "Suīrán zhǐ ná dào yínpái dàn tā yǐjīng fāhuī de hěn hǎo le",
        targetTranslation = "Meski hanya meraih perak dia sudah tampil sangat baik.",
        correctAnswer = "Meski hanya meraih perak dia sudah tampil sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "虽然只拿到银牌但他已经发挥得很好了",
        options = listOf(
            "Meski hanya meraih perak dia sudah tampil sangat baik.",
            "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
            "Musim panas ini ada banyak turnamen olahraga internasional seru."
        )
    ),

    Exercise(
        id = "u213_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia meraih medali emas di final renang.",
        targetHanzi = "她 在 游泳 决赛 中 夺得 了 金牌",
        targetPinyin = "Tā zài yóuyǒng juésài zhōng duódé le jīnpái",
        wordChips = listOf("夺得:duódé", "决赛:juésài", "游泳:yóuyǒng", "在:zài", "金牌:jīnpái", "了:le", "中:zhōng", "她:Tā"),
        correctAnswer = "她,在,游泳,决赛,中,夺得,了,金牌",
        illustrationRes = 0,
        audioToSpeak = "她在游泳决赛中夺得了金牌"
    ),

    Exercise(
        id = "u213_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski hanya meraih perak dia sudah tampil sangat baik.",
        targetHanzi = "虽然 只 拿 到 银牌 但 他 已经 发挥 得 很 好 了",
        targetPinyin = "Suīrán zhǐ ná dào yínpái dàn tā yǐjīng fāhuī de hěn hǎo le",
        wordChips = listOf("得:de", "到:dào", "发挥:fāhuī", "好:hǎo", "只:zhǐ", "了:le", "虽然:Suīrán", "已经:yǐjīng", "银牌:yínpái", "拿:ná", "但:dàn", "他:tā", "很:hěn"),
        correctAnswer = "虽然,只,拿,到,银牌,但,他,已经,发挥,得,很,好,了",
        audioToSpeak = "虽然只拿到银牌但他已经发挥得很好了"
    )
)

val bab213Stage1Part2Exercises = listOf(
    Exercise(
        id = "u213_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "银牌",
        targetPinyin = "yínpái",
        targetTranslation = "medali perak",
        correctAnswer = "medali perak",
        audioToSpeak = "银牌",
        pictureOptions = listOf(
            PictureOption("u213_s1_p2_opt1_1", "medali perak", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u213_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u213_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铜牌",
        targetPinyin = "tóngpái",
        targetTranslation = "medali perunggu",
        correctAnswer = "medali perunggu",
        audioToSpeak = "铜牌",
        pictureOptions = listOf(
            PictureOption("u213_s1_p2_opt2_1", "medali perunggu", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u213_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u213_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金牌",
        targetPinyin = "jīnpái",
        targetTranslation = "medali emas",
        correctAnswer = "medali emas",
        audioToSpeak = "金牌",
        pictureOptions = listOf(
            PictureOption("u213_s1_p2_q3_pc1_opt1", "medali emas", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u213_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u213_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u213_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s1_p2_m3_1", "金牌", "jīnpái", "medali emas"),
            MatchPairItem("u213_s1_p2_m3_2", "银牌", "yínpái", "medali perak"),
            MatchPairItem("u213_s1_p2_m3_3", "铜牌", "tóngpái", "medali perunggu")
        )
    ),

    Exercise(
        id = "u213_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "medali perak",
        sentenceWithBlank = "银牌 (________)",
        targetHanzi = "银牌",
        targetPinyin = "yínpái",
        correctAnswer = "yinpai",
        keyboardKeys = listOf("y", "i", "n", "p", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "银牌"
    ),

    Exercise(
        id = "u213_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "medali perunggu",
        sentenceWithBlank = "铜牌 (________)",
        targetHanzi = "铜牌",
        targetPinyin = "tóngpái",
        correctAnswer = "tongpai",
        keyboardKeys = listOf("t", "o", "n", "g", "p", "a", "i", "e", "u", "h", "s", "l"),
        audioToSpeak = "铜牌"
    ),

    Exercise(
        id = "u213_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队 在 接力赛 中 赢得 了 一 枚 铜牌",
        targetPinyin = "Wǒmen duì zài jiēlìsài zhōng yíngdé le yì méi tóngpái",
        targetTranslation = "Tim kami memenangkan sebutir medali perunggu di lomba estafet.",
        correctAnswer = "Tim kami memenangkan sebutir medali perunggu di lomba estafet.",
        audioToSpeak = "我们队在接力赛中赢得了一枚铜牌",
        options = listOf(
            "Tim kami memenangkan sebutir medali perunggu di lomba estafet.",
            "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
            "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan."
        )
    ),

    Exercise(
        id = "u213_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每 一 枚 金牌 背后 都 是 多年 的 汗水",
        targetPinyin = "Měi yì méi jīnpái bèihòu dōu shì duōnián de hànshuǐ",
        targetTranslation = "Di balik setiap medali emas ada keringat bertahun-tahun.",
        correctAnswer = "Di balik setiap medali emas ada keringat bertahun-tahun.",
        illustrationRes = 0,
        audioToSpeak = "每一枚金牌背后都是多年的汗水",
        options = listOf(
            "Di balik setiap medali emas ada keringat bertahun-tahun.",
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
            "Musim panas ini ada banyak turnamen olahraga internasional seru.",
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional."
        )
    ),

    Exercise(
        id = "u213_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim kami memenangkan sebutir medali perunggu di lomba estafet.",
        targetHanzi = "我们 队 在 接力赛 中 赢得 了 一 枚 铜牌",
        targetPinyin = "Wǒmen duì zài jiēlìsài zhōng yíngdé le yì méi tóngpái",
        wordChips = listOf("接力赛:jiēlìsài", "中:zhōng", "在:zài", "队:duì", "铜牌:tóngpái", "枚:méi", "我们:Wǒmen", "一:yì", "了:le", "赢得:yíngdé"),
        correctAnswer = "我们,队,在,接力赛,中,赢得,了,一,枚,铜牌",
        illustrationRes = 0,
        audioToSpeak = "我们队在接力赛中赢得了一枚铜牌"
    ),

    Exercise(
        id = "u213_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di balik setiap medali emas ada keringat bertahun-tahun.",
        targetHanzi = "每 一 枚 金牌 背后 都 是 多年 的 汗水",
        targetPinyin = "Měi yì méi jīnpái bèihòu dōu shì duōnián de hànshuǐ",
        wordChips = listOf("一:yì", "是:shì", "背后:bèihòu", "都:dōu", "金牌:jīnpái", "多年:duōnián", "枚:méi", "汗水:hànshuǐ", "的:de", "每:Měi"),
        correctAnswer = "每,一,枚,金牌,背后,都,是,多年,的,汗水",
        audioToSpeak = "每一枚金牌背后都是多年的汗水"
    )
)
