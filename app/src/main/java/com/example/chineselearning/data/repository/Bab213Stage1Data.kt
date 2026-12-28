package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage1Part1Exercises = listOf(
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
            PictureOption("u213_s1_p1_opt1_1", "medali emas", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u213_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u213_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u213_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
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
            PictureOption("u213_s1_p1_opt2_1", "medali perak", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u213_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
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
        wordChips = listOf("她:Tā", "在:zài", "游泳:yóuyǒng", "决赛:juésài", "中:zhōng", "夺得:duódé", "了:le", "金牌:jīnpái"),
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
        wordChips = listOf("虽然:Suīrán", "只:zhǐ", "拿:ná", "到:dào", "银牌:yínpái", "但:dàn", "他:tā", "已经:yǐjīng", "发挥:fāhuī", "得:de", "很:hěn", "好:hǎo", "了:le"),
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
            PictureOption("u213_s1_p2_opt1_1", "medali perak", "", R.drawable.art_etq_gift, true),
            PictureOption("u213_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u213_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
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
            PictureOption("u213_s1_p2_opt2_1", "medali perunggu", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u213_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u213_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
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
        wordChips = listOf("我们:Wǒmen", "队:duì", "在:zài", "接力赛:jiēlìsài", "中:zhōng", "赢得:yíngdé", "了:le", "一:yì", "枚:méi", "铜牌:tóngpái"),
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
        wordChips = listOf("每:Měi", "一:yì", "枚:méi", "金牌:jīnpái", "背后:bèihòu", "都:dōu", "是:shì", "多年:duōnián", "的:de", "汗水:hànshuǐ"),
        correctAnswer = "每,一,枚,金牌,背后,都,是,多年,的,汗水",
        audioToSpeak = "每一枚金牌背后都是多年的汗水"
    )
)
