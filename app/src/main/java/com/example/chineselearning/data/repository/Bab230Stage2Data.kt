package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage2Part1Exercises = listOf(
    Exercise(
        id = "u230_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "进入施工工地必须戴好安全帽",
        targetPinyin = "Jìnrù shīgōng gōngdì bìxū dài hǎo ānquánmào",
        targetTranslation = "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
        dialogueSpeakerText = "工人们正在用水泥修补破损的路面",
        dialogueSpeakerPinyin = "Gōngrén men zhèngzài yòng shuǐní xiūbǔ pòsǔn de lùmiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("戴:dài", "必须:bìxū", "好:hǎo", "安全帽:ānquánmào", "施工:shīgōng", "进入:Jìnrù", "工地:gōngdì"),
        correctAnswer = "进入,施工,工地,必须,戴,好,安全帽",
        audioToSpeak = "进入施工工地必须戴好安全帽"
    ),
    Exercise(
        id = "u230_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工人们正在用水泥修补破损的路面",
        targetPinyin = "Gōngrén men zhèngzài yòng shuǐní xiūbǔ pòsǔn de lùmiàn",
        targetTranslation = "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
        dialogueSpeakerText = "进入施工工地必须戴好安全帽",
        dialogueSpeakerPinyin = "Jìnrù shīgōng gōngdì bìxū dài hǎo ānquánmào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("用:yòng", "正在:zhèngzài", "修补:xiūbǔ", "们:men", "路面:lùmiàn", "水泥:shuǐní", "工人:Gōngrén", "破损:pòsǔn", "的:de"),
        correctAnswer = "工人,们,正在,用,水泥,修补,破损,的,路面",
        audioToSpeak = "工人们正在用水泥修补破损的路面"
    ),
    Exercise(
        id = "u230_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "进入施工工地必须戴好安全帽",
        targetPinyin = "Jìnrù shīgōng gōngdì bìxū dài hǎo ānquánmào",
        targetTranslation = "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
        sentenceWithBlank = "____ 施工 工地 必须 戴 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("进入:Jìnrù", "安全帽:ānquánmào", "戴:dài", "必须:bìxū"),
        correctAnswer = "进入,安全帽",
        audioToSpeak = "进入施工工地必须戴好安全帽"
    ),
    Exercise(
        id = "u230_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工人们正在用水泥修补破损的路面",
        targetPinyin = "Gōngrén men zhèngzài yòng shuǐní xiūbǔ pòsǔn de lùmiàn",
        targetTranslation = "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
        sentenceWithBlank = "____ 们 正在 用 水泥 修补 破损 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工人:Gōngrén", "路面:lùmiàn", "用:yòng", "正在:zhèngzài"),
        correctAnswer = "工人,路面",
        audioToSpeak = "工人们正在用水泥修补破损的路面"
    ),
    Exercise(
        id = "u230_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工地",
        targetPinyin = "gōngdì",
        targetTranslation = "lokasi proyek / konstruksi",
        correctAnswer = "lokasi proyek / konstruksi",
        audioToSpeak = "工地",
        pictureOptions = listOf(
            PictureOption("u230_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u230_s2_p1_opt1_1", "lokasi proyek / konstruksi", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u230_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u230_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水泥",
        targetPinyin = "shuǐní",
        targetTranslation = "semen",
        correctAnswer = "semen",
        audioToSpeak = "水泥",
        pictureOptions = listOf(
            PictureOption("u230_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u230_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u230_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u230_s2_p1_opt2_1", "semen", "", R.drawable.art_food_water, true)
        )
    ),

    Exercise(
        id = "u230_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搭",
        targetPinyin = "dā",
        targetTranslation = "mendirikan (tenda)",
        correctAnswer = "mendirikan (tenda)",
        audioToSpeak = "搭",
        pictureOptions = listOf(
            PictureOption("u230_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u230_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u230_s2_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u230_s2_p1_q3_pc1_opt4", "mendirikan (tenda)", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u230_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s2_p1_m3_1", "工地", "gōngdì", "lokasi proyek / konstruksi"),
            MatchPairItem("u230_s2_p1_m3_2", "水泥", "shuǐní", "semen"),
            MatchPairItem("u230_s2_p1_m3_3", "搭", "dā", "mendirikan (tenda)")
        )
    ),

    Exercise(
        id = "u230_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokasi proyek / konstruksi",
        sentenceWithBlank = "工地 (________)",
        targetHanzi = "工地",
        targetPinyin = "gōngdì",
        correctAnswer = "gongdi",
        keyboardKeys = listOf("g", "o", "n", "d", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "工地"
    ),

    Exercise(
        id = "u230_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semen",
        sentenceWithBlank = "水泥 (________)",
        targetHanzi = "水泥",
        targetPinyin = "shuǐní",
        correctAnswer = "shuini",
        keyboardKeys = listOf("s", "h", "u", "i", "n", "a", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "水泥"
    ),

    Exercise(
        id = "u230_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入 施工 工地 必须 戴 好 安全帽",
        targetPinyin = "Jìnrù shīgōng gōngdì bìxū dài hǎo ānquánmào",
        targetTranslation = "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
        correctAnswer = "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
        audioToSpeak = "进入施工工地必须戴好安全帽",
        options = listOf(
            "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
            "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
            "Atasan putih ini dipadukan celana jins sangat segar.",
            "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu."
        )
    ),

    Exercise(
        id = "u230_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工人 们 正在 用 水泥 修补 破损 的 路面",
        targetPinyin = "Gōngrén men zhèngzài yòng shuǐní xiūbǔ pòsǔn de lùmiàn",
        targetTranslation = "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
        correctAnswer = "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
        illustrationRes = 0,
        audioToSpeak = "工人们正在用水泥修补破损的路面",
        options = listOf(
            "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
            "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
            "Rasa hotpot Sichuan di restoran ini sangat autentik.",
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli."
        )
    ),

    Exercise(
        id = "u230_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
        targetHanzi = "进入 施工 工地 必须 戴 好 安全帽",
        targetPinyin = "Jìnrù shīgōng gōngdì bìxū dài hǎo ānquánmào",
        wordChips = listOf("戴:dài", "必须:bìxū", "好:hǎo", "安全帽:ānquánmào", "施工:shīgōng", "进入:Jìnrù", "工地:gōngdì"),
        correctAnswer = "进入,施工,工地,必须,戴,好,安全帽",
        illustrationRes = 0,
        audioToSpeak = "进入施工工地必须戴好安全帽"
    ),

    Exercise(
        id = "u230_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
        targetHanzi = "工人 们 正在 用 水泥 修补 破损 的 路面",
        targetPinyin = "Gōngrén men zhèngzài yòng shuǐní xiūbǔ pòsǔn de lùmiàn",
        wordChips = listOf("用:yòng", "正在:zhèngzài", "修补:xiūbǔ", "们:men", "路面:lùmiàn", "水泥:shuǐní", "工人:Gōngrén", "破损:pòsǔn", "的:de"),
        correctAnswer = "工人,们,正在,用,水泥,修补,破损,的,路面",
        audioToSpeak = "工人们正在用水泥修补破损的路面"
    )
)

val bab230Stage2Part2Exercises = listOf(
    Exercise(
        id = "u230_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水泥",
        targetPinyin = "shuǐní",
        targetTranslation = "semen",
        correctAnswer = "semen",
        audioToSpeak = "水泥",
        pictureOptions = listOf(
            PictureOption("u230_s2_p2_opt1_3", "air", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u230_s2_p2_opt1_1", "semen", "", R.drawable.art_food_water, true),
            PictureOption("u230_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u230_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搭",
        targetPinyin = "dā",
        targetTranslation = "mendirikan (tenda)",
        correctAnswer = "mendirikan (tenda)",
        audioToSpeak = "搭",
        pictureOptions = listOf(
            PictureOption("u230_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u230_s2_p2_opt2_1", "mendirikan (tenda)", "", R.drawable.art_nature_bird, true),
            PictureOption("u230_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u230_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u230_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工地",
        targetPinyin = "gōngdì",
        targetTranslation = "lokasi proyek / konstruksi",
        correctAnswer = "lokasi proyek / konstruksi",
        audioToSpeak = "工地",
        pictureOptions = listOf(
            PictureOption("u230_s2_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u230_s2_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u230_s2_p2_q3_pc1_opt2", "lokasi proyek / konstruksi", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u230_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s2_p2_m3_1", "工地", "gōngdì", "lokasi proyek / konstruksi"),
            MatchPairItem("u230_s2_p2_m3_2", "水泥", "shuǐní", "semen"),
            MatchPairItem("u230_s2_p2_m3_3", "搭", "dā", "mendirikan (tenda)")
        )
    ),

    Exercise(
        id = "u230_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semen",
        sentenceWithBlank = "水泥 (________)",
        targetHanzi = "水泥",
        targetPinyin = "shuǐní",
        correctAnswer = "shuini",
        keyboardKeys = listOf("s", "h", "u", "i", "n", "a", "e", "o", "g", "t", "l", "m"),
        audioToSpeak = "水泥"
    ),

    Exercise(
        id = "u230_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan (tenda)",
        sentenceWithBlank = "搭 (________)",
        targetHanzi = "搭",
        targetPinyin = "dā",
        correctAnswer = "da",
        keyboardKeys = listOf("d", "a", "e", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "搭"
    ),

    Exercise(
        id = "u230_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "露营 时 我们 齐心协力 很快 搭 好 了 帐篷",
        targetPinyin = "Lùyíng shí wǒmen qíxīnxiélì hěnkuài dā hǎo le zhàngpeng",
        targetTranslation = "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
        correctAnswer = "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
        audioToSpeak = "露营时我们齐心协力很快搭好了帐篷",
        options = listOf(
            "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
            "Atasan putih ini dipadukan celana jins sangat segar.",
            "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
            "Di kedua sisi jalan komersial ini penuh toko kecil khas."
        )
    ),

    Exercise(
        id = "u230_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 白色 上衣 搭 牛仔裤 非常 清爽",
        targetPinyin = "Zhè jiàn báisè shàngyī dā niúzǎikù fēicháng qīngshuǎng",
        targetTranslation = "Atasan putih ini dipadukan celana jins sangat segar.",
        correctAnswer = "Atasan putih ini dipadukan celana jins sangat segar.",
        illustrationRes = 0,
        audioToSpeak = "这件白色上衣搭牛仔裤非常清爽",
        options = listOf(
            "Atasan putih ini dipadukan celana jins sangat segar.",
            "Rasa hotpot Sichuan di restoran ini sangat autentik.",
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
            "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia."
        )
    ),

    Exercise(
        id = "u230_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
        targetHanzi = "露营 时 我们 齐心协力 很快 搭 好 了 帐篷",
        targetPinyin = "Lùyíng shí wǒmen qíxīnxiélì hěnkuài dā hǎo le zhàngpeng",
        wordChips = listOf("很快:hěnkuài", "露营:Lùyíng", "我们:wǒmen", "好:hǎo", "齐心协力:qíxīnxiélì", "了:le", "搭:dā", "时:shí", "帐篷:zhàngpeng"),
        correctAnswer = "露营,时,我们,齐心协力,很快,搭,好,了,帐篷",
        illustrationRes = 0,
        audioToSpeak = "露营时我们齐心协力很快搭好了帐篷"
    ),

    Exercise(
        id = "u230_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Atasan putih ini dipadukan celana jins sangat segar.",
        targetHanzi = "这 件 白色 上衣 搭 牛仔裤 非常 清爽",
        targetPinyin = "Zhè jiàn báisè shàngyī dā niúzǎikù fēicháng qīngshuǎng",
        wordChips = listOf("清爽:qīngshuǎng", "件:jiàn", "上衣:shàngyī", "白色:báisè", "搭:dā", "非常:fēicháng", "牛仔裤:niúzǎikù", "这:Zhè"),
        correctAnswer = "这,件,白色,上衣,搭,牛仔裤,非常,清爽",
        audioToSpeak = "这件白色上衣搭牛仔裤非常清爽"
    )
)
