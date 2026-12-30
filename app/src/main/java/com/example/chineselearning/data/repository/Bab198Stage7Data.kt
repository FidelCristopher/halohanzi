package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage7Part1Exercises = listOf(
    Exercise(
        id = "u198_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别人帮了你记得要谢谢人家",
        targetPinyin = "Biérén bāng le nǐ jìde yào xièxie rénjia",
        targetTranslation = "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
        dialogueSpeakerText = "露营时我们带了一盒防水火柴",
        dialogueSpeakerPinyin = "Lùyíng shí wǒmen dài le yì hé fángshuǐ huǒchái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮:bāng", "了:le", "谢谢:xièxie", "记得:jìde", "人家:rénjia", "你:nǐ", "要:yào", "别人:Biérén"),
        correctAnswer = "别人,帮,了,你,记得,要,谢谢,人家",
        audioToSpeak = "别人帮了你记得要谢谢人家"
    ),
    Exercise(
        id = "u198_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "露营时我们带了一盒防水火柴",
        targetPinyin = "Lùyíng shí wǒmen dài le yì hé fángshuǐ huǒchái",
        targetTranslation = "Saat berkemah kami membawa sekotak korek api tahan air.",
        dialogueSpeakerText = "别人帮了你记得要谢谢人家",
        dialogueSpeakerPinyin = "Biérén bāng le nǐ jìde yào xièxie rénjia",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时:shí", "盒:hé", "露营:Lùyíng", "防水:fángshuǐ", "火柴:huǒchái", "了:le", "一:yì", "带:dài", "我们:wǒmen"),
        correctAnswer = "露营,时,我们,带,了,一,盒,防水,火柴",
        audioToSpeak = "露营时我们带了一盒防水火柴"
    ),
    Exercise(
        id = "u198_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别人帮了你记得要谢谢人家",
        targetPinyin = "Biérén bāng le nǐ jìde yào xièxie rénjia",
        targetTranslation = "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
        sentenceWithBlank = "____ 帮 了 你 记得 要 谢谢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别人:Biérén", "人家:rénjia", "帮:bāng", "了:le"),
        correctAnswer = "别人,人家",
        audioToSpeak = "别人帮了你记得要谢谢人家"
    ),
    Exercise(
        id = "u198_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "露营时我们带了一盒防水火柴",
        targetPinyin = "Lùyíng shí wǒmen dài le yì hé fángshuǐ huǒchái",
        targetTranslation = "Saat berkemah kami membawa sekotak korek api tahan air.",
        sentenceWithBlank = "____ 时 我们 带 了 一 盒 防水 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("露营:Lùyíng", "火柴:huǒchái", "时:shí", "盒:hé"),
        correctAnswer = "露营,火柴",
        audioToSpeak = "露营时我们带了一盒防水火柴"
    ),
    Exercise(
        id = "u198_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人家",
        targetPinyin = "rénjia",
        targetTranslation = "orang lain / keluarga",
        correctAnswer = "orang lain / keluarga",
        audioToSpeak = "人家",
        pictureOptions = listOf(
            PictureOption("u198_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u198_s7_p1_opt1_1", "orang lain / keluarga", "", R.drawable.art_rel_neighbor, true)
        )
    ),

    Exercise(
        id = "u198_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火柴",
        targetPinyin = "huǒchái",
        targetTranslation = "korek api",
        correctAnswer = "korek api",
        audioToSpeak = "火柴",
        pictureOptions = listOf(
            PictureOption("u198_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u198_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u198_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u198_s7_p1_opt2_1", "korek api", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u198_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s7_p1_m3_1", "人家", "rénjia", "orang lain / keluarga"),
            MatchPairItem("u198_s7_p1_m3_2", "火柴", "huǒchái", "korek api")
        )
    ),

    Exercise(
        id = "u198_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lain / keluarga",
        sentenceWithBlank = "人家 (________)",
        targetHanzi = "人家",
        targetPinyin = "rénjia",
        correctAnswer = "renjia",
        keyboardKeys = listOf("r", "e", "n", "j", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "人家"
    ),

    Exercise(
        id = "u198_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "korek api",
        sentenceWithBlank = "火柴 (________)",
        targetHanzi = "火柴",
        targetPinyin = "huǒchái",
        correctAnswer = "huochai",
        keyboardKeys = listOf("h", "u", "o", "c", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "火柴"
    ),

    Exercise(
        id = "u198_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别人 帮 了 你 记得 要 谢谢 人家",
        targetPinyin = "Biérén bāng le nǐ jìde yào xièxie rénjia",
        targetTranslation = "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
        correctAnswer = "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
        audioToSpeak = "别人帮了你记得要谢谢人家",
        options = listOf(
            "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
            "Cuaca kering ingatlah banyak minum air.",
            "Ketinggian gunung salju ini melebihi lima ribu meter.",
            "Matahari terbenam menyinari permukaan laut yang tenang sangat indah."
        )
    ),

    Exercise(
        id = "u198_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "露营 时 我们 带 了 一 盒 防水 火柴",
        targetPinyin = "Lùyíng shí wǒmen dài le yì hé fángshuǐ huǒchái",
        targetTranslation = "Saat berkemah kami membawa sekotak korek api tahan air.",
        correctAnswer = "Saat berkemah kami membawa sekotak korek api tahan air.",
        illustrationRes = 0,
        audioToSpeak = "露营时我们带了一盒防水火柴",
        options = listOf(
            "Saat berkemah kami membawa sekotak korek api tahan air.",
            "Di atas salju tertinggal sederetan jejak kaki.",
            "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
            "Jangan sembarangan mengambil barang orang lain."
        )
    ),

    Exercise(
        id = "u198_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
        targetHanzi = "别人 帮 了 你 记得 要 谢谢 人家",
        targetPinyin = "Biérén bāng le nǐ jìde yào xièxie rénjia",
        wordChips = listOf("帮:bāng", "了:le", "谢谢:xièxie", "记得:jìde", "人家:rénjia", "你:nǐ", "要:yào", "别人:Biérén"),
        correctAnswer = "别人,帮,了,你,记得,要,谢谢,人家",
        illustrationRes = 0,
        audioToSpeak = "别人帮了你记得要谢谢人家"
    ),

    Exercise(
        id = "u198_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berkemah kami membawa sekotak korek api tahan air.",
        targetHanzi = "露营 时 我们 带 了 一 盒 防水 火柴",
        targetPinyin = "Lùyíng shí wǒmen dài le yì hé fángshuǐ huǒchái",
        wordChips = listOf("时:shí", "盒:hé", "露营:Lùyíng", "防水:fángshuǐ", "火柴:huǒchái", "了:le", "一:yì", "带:dài", "我们:wǒmen"),
        correctAnswer = "露营,时,我们,带,了,一,盒,防水,火柴",
        audioToSpeak = "露营时我们带了一盒防水火柴"
    )
)

val bab198Stage7Part2Exercises = listOf(
    Exercise(
        id = "u198_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火柴",
        targetPinyin = "huǒchái",
        targetTranslation = "korek api",
        correctAnswer = "korek api",
        audioToSpeak = "火柴",
        pictureOptions = listOf(
            PictureOption("u198_s7_p2_opt1_1", "korek api", "", R.drawable.art_weather_hot, true),
            PictureOption("u198_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u198_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u198_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人家",
        targetPinyin = "rénjia",
        targetTranslation = "orang lain / keluarga",
        correctAnswer = "orang lain / keluarga",
        audioToSpeak = "人家",
        pictureOptions = listOf(
            PictureOption("u198_s7_p2_q2_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u198_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u198_s7_p2_q2_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s7_p2_q2_pc1_opt4", "orang lain / keluarga", "", R.drawable.art_rel_neighbor, true)
        )
    ),
    Exercise(
        id = "u198_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s7_p2_m2_1", "人家", "rénjia", "orang lain / keluarga"),
            MatchPairItem("u198_s7_p2_m2_2", "火柴", "huǒchái", "korek api")
        )
    ),

    Exercise(
        id = "u198_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "korek api",
        sentenceWithBlank = "火柴 (________)",
        targetHanzi = "火柴",
        targetPinyin = "huǒchái",
        correctAnswer = "huochai",
        keyboardKeys = listOf("h", "u", "o", "c", "a", "i", "e", "n", "g", "s", "t", "l"),
        audioToSpeak = "火柴"
    ),

    Exercise(
        id = "u198_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 随便 拿 人家 的 东西",
        targetPinyin = "Búyào suíbiàn ná rénjia de dōngxi",
        targetTranslation = "Jangan sembarangan mengambil barang orang lain.",
        correctAnswer = "Jangan sembarangan mengambil barang orang lain.",
        audioToSpeak = "不要随便拿人家的东西",
        options = listOf(
            "Jangan sembarangan mengambil barang orang lain.",
            "Ketinggian gunung salju ini melebihi lima ribu meter.",
            "Matahari terbenam menyinari permukaan laut yang tenang sangat indah.",
            "Kami mendaki dua jam akhirnya sampai di puncak gunung."
        )
    ),

    Exercise(
        id = "u198_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 划 着 一 根 火柴 点亮 了 蜡烛",
        targetPinyin = "Tā huá zháo yì gēn huǒchái diǎnliàng le làzhú",
        targetTranslation = "Dia menyalakan sebatang korek api untuk menyalakan lilin.",
        correctAnswer = "Dia menyalakan sebatang korek api untuk menyalakan lilin.",
        illustrationRes = 0,
        audioToSpeak = "他划着一根火柴点亮了蜡烛",
        options = listOf(
            "Dia menyalakan sebatang korek api untuk menyalakan lilin.",
            "Orang lain sudah membantumu ingatlah berterima kasih padanya.",
            "Saat berkemah kami membawa sekotak korek api tahan air.",
            "Jangan sembarangan mengambil barang orang lain."
        )
    ),

    Exercise(
        id = "u198_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sembarangan mengambil barang orang lain.",
        targetHanzi = "不要 随便 拿 人家 的 东西",
        targetPinyin = "Búyào suíbiàn ná rénjia de dōngxi",
        wordChips = listOf("东西:dōngxi", "随便:suíbiàn", "拿:ná", "不要:Búyào", "的:de", "人家:rénjia"),
        correctAnswer = "不要,随便,拿,人家,的,东西",
        illustrationRes = 0,
        audioToSpeak = "不要随便拿人家的东西"
    ),

    Exercise(
        id = "u198_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyalakan sebatang korek api untuk menyalakan lilin.",
        targetHanzi = "他 划 着 一 根 火柴 点亮 了 蜡烛",
        targetPinyin = "Tā huá zháo yì gēn huǒchái diǎnliàng le làzhú",
        wordChips = listOf("火柴:huǒchái", "他:Tā", "着:zháo", "一:yì", "划:huá", "点亮:diǎnliàng", "蜡烛:làzhú", "了:le", "根:gēn"),
        correctAnswer = "他,划,着,一,根,火柴,点亮,了,蜡烛",
        audioToSpeak = "他划着一根火柴点亮了蜡烛"
    )
)
