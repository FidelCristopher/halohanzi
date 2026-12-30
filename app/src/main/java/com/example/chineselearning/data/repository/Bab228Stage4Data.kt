package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage4Part1Exercises = listOf(
    Exercise(
        id = "u228_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条步行街禁止任何机动车驶入",
        targetPinyin = "Zhètiáo bùxíngjiē jìnzhǐ rènhé jīdòngchē shǐrù",
        targetTranslation = "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
        dialogueSpeakerText = "这个大行李箱超过了尺寸需要办理托运",
        dialogueSpeakerPinyin = "Zhège dà xínglixiāng chāoguò le chǐcùn xūyào bànlǐ tuōyùn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这条:Zhètiáo", "驶入:shǐrù", "步行街:bùxíngjiē", "禁止:jìnzhǐ", "机动车:jīdòngchē", "任何:rènhé"),
        correctAnswer = "这条,步行街,禁止,任何,机动车,驶入",
        audioToSpeak = "这条步行街禁止任何机动车驶入"
    ),
    Exercise(
        id = "u228_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个大行李箱超过了尺寸需要办理托运",
        targetPinyin = "Zhège dà xínglixiāng chāoguò le chǐcùn xūyào bànlǐ tuōyùn",
        targetTranslation = "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
        dialogueSpeakerText = "这条步行街禁止任何机动车驶入",
        dialogueSpeakerPinyin = "Zhètiáo bùxíngjiē jìnzhǐ rènhé jīdòngchē shǐrù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "办理:bànlǐ", "大:dà", "行李箱:xínglixiāng", "需要:xūyào", "尺寸:chǐcùn", "托运:tuōyùn", "这个:Zhège", "超过:chāoguò"),
        correctAnswer = "这个,大,行李箱,超过,了,尺寸,需要,办理,托运",
        audioToSpeak = "这个大行李箱超过了尺寸需要办理托运"
    ),
    Exercise(
        id = "u228_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条步行街禁止任何机动车驶入",
        targetPinyin = "Zhètiáo bùxíngjiē jìnzhǐ rènhé jīdòngchē shǐrù",
        targetTranslation = "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
        sentenceWithBlank = "____ 步行街 禁止 任何 机动车 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "驶入:shǐrù", "步行街:bùxíngjiē", "禁止:jìnzhǐ"),
        correctAnswer = "这条,驶入",
        audioToSpeak = "这条步行街禁止任何机动车驶入"
    ),
    Exercise(
        id = "u228_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个大行李箱超过了尺寸需要办理托运",
        targetPinyin = "Zhège dà xínglixiāng chāoguò le chǐcùn xūyào bànlǐ tuōyùn",
        targetTranslation = "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
        sentenceWithBlank = "____ 大 行李箱 超过 了 尺寸 需要 办理 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "托运:tuōyùn", "了:le", "办理:bànlǐ"),
        correctAnswer = "这个,托运",
        audioToSpeak = "这个大行李箱超过了尺寸需要办理托运"
    ),
    Exercise(
        id = "u228_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机动车",
        targetPinyin = "jīdòngchē",
        targetTranslation = "kendaraan bermotor",
        correctAnswer = "kendaraan bermotor",
        audioToSpeak = "机动车",
        pictureOptions = listOf(
            PictureOption("u228_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u228_s4_p1_opt1_1", "kendaraan bermotor", "", R.drawable.art_trans_car, true),
            PictureOption("u228_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u228_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u228_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "托运",
        targetPinyin = "tuōyùn",
        targetTranslation = "memasukkan bagasi",
        correctAnswer = "memasukkan bagasi",
        audioToSpeak = "托运",
        pictureOptions = listOf(
            PictureOption("u228_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u228_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u228_s4_p1_opt2_1", "memasukkan bagasi", "", R.drawable.art_cloth_bag, true),
            PictureOption("u228_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u228_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚硬",
        targetPinyin = "jiānyìng",
        targetTranslation = "keras / padat kuat",
        correctAnswer = "keras / padat kuat",
        audioToSpeak = "坚硬",
        pictureOptions = listOf(
            PictureOption("u228_s4_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u228_s4_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u228_s4_p1_q3_pc1_opt2", "keras / padat kuat", "", R.drawable.art_sport_fitness, true),
            PictureOption("u228_s4_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u228_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s4_p1_m3_1", "机动车", "jīdòngchē", "kendaraan bermotor"),
            MatchPairItem("u228_s4_p1_m3_2", "托运", "tuōyùn", "memasukkan bagasi"),
            MatchPairItem("u228_s4_p1_m3_3", "坚硬", "jiānyìng", "keras / padat kuat")
        )
    ),

    Exercise(
        id = "u228_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kendaraan bermotor",
        sentenceWithBlank = "机动车 (________)",
        targetHanzi = "机动车",
        targetPinyin = "jīdòngchē",
        correctAnswer = "jidongche",
        keyboardKeys = listOf("j", "i", "d", "o", "n", "g", "c", "h", "e", "a", "u", "s"),
        audioToSpeak = "机动车"
    ),

    Exercise(
        id = "u228_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasukkan bagasi",
        sentenceWithBlank = "托运 (________)",
        targetHanzi = "托运",
        targetPinyin = "tuōyùn",
        correctAnswer = "tuoyun",
        keyboardKeys = listOf("t", "u", "o", "y", "n", "a", "e", "i", "g", "h", "s", "l"),
        audioToSpeak = "托运"
    ),

    Exercise(
        id = "u228_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 步行街 禁止 任何 机动车 驶入",
        targetPinyin = "Zhètiáo bùxíngjiē jìnzhǐ rènhé jīdòngchē shǐrù",
        targetTranslation = "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
        correctAnswer = "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
        audioToSpeak = "这条步行街禁止任何机动车驶入",
        options = listOf(
            "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
            "Jika halaman web tidak terbuka coba ganti peramban lain.",
            "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan."
        )
    ),

    Exercise(
        id = "u228_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 大 行李箱 超过 了 尺寸 需要 办理 托运",
        targetPinyin = "Zhège dà xínglixiāng chāoguò le chǐcùn xūyào bànlǐ tuōyùn",
        targetTranslation = "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
        correctAnswer = "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
        illustrationRes = 0,
        audioToSpeak = "这个大行李箱超过了尺寸需要办理托运",
        options = listOf(
            "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
            "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
            "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
            "Demi malam perayaan kampus semua rajin latihan setiap malam."
        )
    ),

    Exercise(
        id = "u228_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
        targetHanzi = "这条 步行街 禁止 任何 机动车 驶入",
        targetPinyin = "Zhètiáo bùxíngjiē jìnzhǐ rènhé jīdòngchē shǐrù",
        wordChips = listOf("这条:Zhètiáo", "驶入:shǐrù", "步行街:bùxíngjiē", "禁止:jìnzhǐ", "机动车:jīdòngchē", "任何:rènhé"),
        correctAnswer = "这条,步行街,禁止,任何,机动车,驶入",
        illustrationRes = 0,
        audioToSpeak = "这条步行街禁止任何机动车驶入"
    ),

    Exercise(
        id = "u228_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
        targetHanzi = "这个 大 行李箱 超过 了 尺寸 需要 办理 托运",
        targetPinyin = "Zhège dà xínglixiāng chāoguò le chǐcùn xūyào bànlǐ tuōyùn",
        wordChips = listOf("了:le", "办理:bànlǐ", "大:dà", "行李箱:xínglixiāng", "需要:xūyào", "尺寸:chǐcùn", "托运:tuōyùn", "这个:Zhège", "超过:chāoguò"),
        correctAnswer = "这个,大,行李箱,超过,了,尺寸,需要,办理,托运",
        audioToSpeak = "这个大行李箱超过了尺寸需要办理托运"
    )
)

val bab228Stage4Part2Exercises = listOf(
    Exercise(
        id = "u228_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "托运",
        targetPinyin = "tuōyùn",
        targetTranslation = "memasukkan bagasi",
        correctAnswer = "memasukkan bagasi",
        audioToSpeak = "托运",
        pictureOptions = listOf(
            PictureOption("u228_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s4_p2_opt1_1", "memasukkan bagasi", "", R.drawable.art_cloth_bag, true),
            PictureOption("u228_s4_p2_opt1_2", "tas", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u228_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚硬",
        targetPinyin = "jiānyìng",
        targetTranslation = "keras / padat kuat",
        correctAnswer = "keras / padat kuat",
        audioToSpeak = "坚硬",
        pictureOptions = listOf(
            PictureOption("u228_s4_p2_opt2_1", "keras / padat kuat", "", R.drawable.art_sport_fitness, true),
            PictureOption("u228_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u228_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u228_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u228_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机动车",
        targetPinyin = "jīdòngchē",
        targetTranslation = "kendaraan bermotor",
        correctAnswer = "kendaraan bermotor",
        audioToSpeak = "机动车",
        pictureOptions = listOf(
            PictureOption("u228_s4_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u228_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u228_s4_p2_q3_pc1_opt2", "kendaraan bermotor", "", R.drawable.art_trans_car, true),
            PictureOption("u228_s4_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u228_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s4_p2_m3_1", "机动车", "jīdòngchē", "kendaraan bermotor"),
            MatchPairItem("u228_s4_p2_m3_2", "托运", "tuōyùn", "memasukkan bagasi"),
            MatchPairItem("u228_s4_p2_m3_3", "坚硬", "jiānyìng", "keras / padat kuat")
        )
    ),

    Exercise(
        id = "u228_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasukkan bagasi",
        sentenceWithBlank = "托运 (________)",
        targetHanzi = "托运",
        targetPinyin = "tuōyùn",
        correctAnswer = "tuoyun",
        keyboardKeys = listOf("t", "u", "o", "y", "n", "a", "e", "i", "g", "h", "s", "l"),
        audioToSpeak = "托运"
    ),

    Exercise(
        id = "u228_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keras / padat kuat",
        sentenceWithBlank = "坚硬 (________)",
        targetHanzi = "坚硬",
        targetPinyin = "jiānyìng",
        correctAnswer = "jianying",
        keyboardKeys = listOf("j", "i", "a", "n", "y", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "坚硬"
    ),

    Exercise(
        id = "u228_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "核桃 的 外壳 非常 坚硬 需要 用 夹子 夹开",
        targetPinyin = "Hétao de wàiké fēicháng jiānyìng xūyào yòng jiāzi jiākāi",
        targetTranslation = "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
        correctAnswer = "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
        audioToSpeak = "核桃的外壳非常坚硬需要用夹子夹开",
        options = listOf(
            "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
            "Insinyur dengan cepat menyingkirkan gangguan koneksi jaringan.",
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
            "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk."
        )
    ),

    Exercise(
        id = "u228_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 在 办理 托运 前 把 充电宝 拿 出来 随身 带",
        targetPinyin = "Qǐng zài bànlǐ tuōyùn qián bǎ chōngdiànbǎo ná chūlái suíshēn dài",
        targetTranslation = "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
        correctAnswer = "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
        illustrationRes = 0,
        audioToSpeak = "请在办理托运前把充电宝拿出来随身带",
        options = listOf(
            "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
            "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
            "Demi malam perayaan kampus semua rajin latihan setiap malam.",
            "Ingin mahir kaligrafi wajib tekun berlatih setiap hari."
        )
    ),

    Exercise(
        id = "u228_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
        targetHanzi = "核桃 的 外壳 非常 坚硬 需要 用 夹子 夹开",
        targetPinyin = "Hétao de wàiké fēicháng jiānyìng xūyào yòng jiāzi jiākāi",
        wordChips = listOf("的:de", "夹子:jiāzi", "需要:xūyào", "外壳:wàiké", "核桃:Hétao", "坚硬:jiānyìng", "夹开:jiākāi", "用:yòng", "非常:fēicháng"),
        correctAnswer = "核桃,的,外壳,非常,坚硬,需要,用,夹子,夹开",
        illustrationRes = 0,
        audioToSpeak = "核桃的外壳非常坚硬需要用夹子夹开"
    ),

    Exercise(
        id = "u228_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
        targetHanzi = "请 在 办理 托运 前 把 充电宝 拿 出来 随身 带",
        targetPinyin = "Qǐng zài bànlǐ tuōyùn qián bǎ chōngdiànbǎo ná chūlái suíshēn dài",
        wordChips = listOf("把:bǎ", "前:qián", "拿:ná", "请:Qǐng", "托运:tuōyùn", "在:zài", "出来:chūlái", "随身:suíshēn", "办理:bànlǐ", "带:dài", "充电宝:chōngdiànbǎo"),
        correctAnswer = "请,在,办理,托运,前,把,充电宝,拿,出来,随身,带",
        audioToSpeak = "请在办理托运前把充电宝拿出来随身带"
    )
)
