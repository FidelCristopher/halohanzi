package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage5Part1Exercises = listOf(
    Exercise(
        id = "u216_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们原本打算周六去爬山结果下雨了",
        targetPinyin = "Wǒmen yuánběn dǎsuàn zhōuliù qù páshān jiéguǒ xiàyǔ le",
        targetTranslation = "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
        dialogueSpeakerText = "原先这里只是一片空地现在成了公园",
        dialogueSpeakerPinyin = "Yuánxiān zhèlǐ zhǐ shì yí piàn kòngdì xiànzài chéngle gōngyuán",
        dialogueBlankIsFirst = true,
        wordChips = listOf("原本:yuánběn", "去:qù", "打算:dǎsuàn", "我们:Wǒmen", "爬山:páshān", "下雨:xiàyǔ", "周六:zhōuliù", "结果:jiéguǒ", "了:le"),
        correctAnswer = "我们,原本,打算,周六,去,爬山,结果,下雨,了",
        audioToSpeak = "我们原本打算周六去爬山结果下雨了"
    ),
    Exercise(
        id = "u216_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "原先这里只是一片空地现在成了公园",
        targetPinyin = "Yuánxiān zhèlǐ zhǐ shì yí piàn kòngdì xiànzài chéngle gōngyuán",
        targetTranslation = "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
        dialogueSpeakerText = "我们原本打算周六去爬山结果下雨了",
        dialogueSpeakerPinyin = "Wǒmen yuánběn dǎsuàn zhōuliù qù páshān jiéguǒ xiàyǔ le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("成了:chéngle", "是:shì", "只:zhǐ", "公园:gōngyuán", "这里:zhèlǐ", "原先:Yuánxiān", "空地:kòngdì", "现在:xiànzài", "片:piàn", "一:yí"),
        correctAnswer = "原先,这里,只,是,一,片,空地,现在,成了,公园",
        audioToSpeak = "原先这里只是一片空地现在成了公园"
    ),
    Exercise(
        id = "u216_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们原本打算周六去爬山结果下雨了",
        targetPinyin = "Wǒmen yuánběn dǎsuàn zhōuliù qù páshān jiéguǒ xiàyǔ le",
        targetTranslation = "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
        sentenceWithBlank = "____ 原本 打算 周六 去 爬山 结果 下雨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "了:le", "原本:yuánběn", "去:qù"),
        correctAnswer = "我们,了",
        audioToSpeak = "我们原本打算周六去爬山结果下雨了"
    ),
    Exercise(
        id = "u216_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "原先这里只是一片空地现在成了公园",
        targetPinyin = "Yuánxiān zhèlǐ zhǐ shì yí piàn kòngdì xiànzài chéngle gōngyuán",
        targetTranslation = "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
        sentenceWithBlank = "____ 这里 只 是 一 片 空地 现在 成了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("原先:Yuánxiān", "公园:gōngyuán", "成了:chéngle", "是:shì"),
        correctAnswer = "原先,公园",
        audioToSpeak = "原先这里只是一片空地现在成了公园"
    ),
    Exercise(
        id = "u216_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原本",
        targetPinyin = "yuánběn",
        targetTranslation = "semula / awalnya",
        correctAnswer = "semula / awalnya",
        audioToSpeak = "原本",
        pictureOptions = listOf(
            PictureOption("u216_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u216_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u216_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u216_s5_p1_opt1_1", "semula / awalnya", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u216_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原先",
        targetPinyin = "yuánxiān",
        targetTranslation = "sebelumnya / dulu",
        correctAnswer = "sebelumnya / dulu",
        audioToSpeak = "原先",
        pictureOptions = listOf(
            PictureOption("u216_s5_p1_opt2_1", "sebelumnya / dulu", "", R.drawable.art_pos_front, true),
            PictureOption("u216_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u216_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u216_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u216_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匆匆",
        targetPinyin = "cōngcōng",
        targetTranslation = "tergesa-gesa / buru-buru",
        correctAnswer = "tergesa-gesa / buru-buru",
        audioToSpeak = "匆匆",
        pictureOptions = listOf(
            PictureOption("u216_s5_p1_q3_pc1_opt2", "tergesa-gesa / buru-buru", "", R.drawable.art_trans_go, true),
            PictureOption("u216_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u216_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u216_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u216_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s5_p1_m3_1", "原本", "yuánběn", "semula / awalnya"),
            MatchPairItem("u216_s5_p1_m3_2", "原先", "yuánxiān", "sebelumnya / dulu"),
            MatchPairItem("u216_s5_p1_m3_3", "匆匆", "cōngcōng", "tergesa-gesa / buru-buru")
        )
    ),

    Exercise(
        id = "u216_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semula / awalnya",
        sentenceWithBlank = "原本 (________)",
        targetHanzi = "原本",
        targetPinyin = "yuánběn",
        correctAnswer = "yuanben",
        keyboardKeys = listOf("y", "u", "a", "n", "b", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "原本"
    ),

    Exercise(
        id = "u216_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya / dulu",
        sentenceWithBlank = "原先 (________)",
        targetHanzi = "原先",
        targetPinyin = "yuánxiān",
        correctAnswer = "yuanxian",
        keyboardKeys = listOf("y", "u", "a", "n", "x", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "原先"
    ),

    Exercise(
        id = "u216_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 原本 打算 周六 去 爬山 结果 下雨 了",
        targetPinyin = "Wǒmen yuánběn dǎsuàn zhōuliù qù páshān jiéguǒ xiàyǔ le",
        targetTranslation = "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
        correctAnswer = "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
        audioToSpeak = "我们原本打算周六去爬山结果下雨了",
        options = listOf(
            "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
            "Sebelum membangun rel kereta wajib mensurvei kondisi geologi.",
            "Museum alam memamerkan fosil dinosaurus yang berharga.",
            "Awan di langit bentuknya bermacam-macam sangat indah."
        )
    ),

    Exercise(
        id = "u216_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "原先 这里 只 是 一 片 空地 现在 成了 公园",
        targetPinyin = "Yuánxiān zhèlǐ zhǐ shì yí piàn kòngdì xiànzài chéngle gōngyuán",
        targetTranslation = "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
        correctAnswer = "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
        illustrationRes = 0,
        audioToSpeak = "原先这里只是一片空地现在成了公园",
        options = listOf(
            "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
            "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.",
            "Waktu berlalu begitu cepat, sekejap sudah setahun.",
            "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet."
        )
    ),

    Exercise(
        id = "u216_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
        targetHanzi = "我们 原本 打算 周六 去 爬山 结果 下雨 了",
        targetPinyin = "Wǒmen yuánběn dǎsuàn zhōuliù qù páshān jiéguǒ xiàyǔ le",
        wordChips = listOf("原本:yuánběn", "去:qù", "打算:dǎsuàn", "我们:Wǒmen", "爬山:páshān", "下雨:xiàyǔ", "周六:zhōuliù", "结果:jiéguǒ", "了:le"),
        correctAnswer = "我们,原本,打算,周六,去,爬山,结果,下雨,了",
        illustrationRes = 0,
        audioToSpeak = "我们原本打算周六去爬山结果下雨了"
    ),

    Exercise(
        id = "u216_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
        targetHanzi = "原先 这里 只 是 一 片 空地 现在 成了 公园",
        targetPinyin = "Yuánxiān zhèlǐ zhǐ shì yí piàn kòngdì xiànzài chéngle gōngyuán",
        wordChips = listOf("成了:chéngle", "是:shì", "只:zhǐ", "公园:gōngyuán", "这里:zhèlǐ", "原先:Yuánxiān", "空地:kòngdì", "现在:xiànzài", "片:piàn", "一:yí"),
        correctAnswer = "原先,这里,只,是,一,片,空地,现在,成了,公园",
        audioToSpeak = "原先这里只是一片空地现在成了公园"
    )
)

val bab216Stage5Part2Exercises = listOf(
    Exercise(
        id = "u216_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原先",
        targetPinyin = "yuánxiān",
        targetTranslation = "sebelumnya / dulu",
        correctAnswer = "sebelumnya / dulu",
        audioToSpeak = "原先",
        pictureOptions = listOf(
            PictureOption("u216_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u216_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u216_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s5_p2_opt1_1", "sebelumnya / dulu", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u216_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匆匆",
        targetPinyin = "cōngcōng",
        targetTranslation = "tergesa-gesa / buru-buru",
        correctAnswer = "tergesa-gesa / buru-buru",
        audioToSpeak = "匆匆",
        pictureOptions = listOf(
            PictureOption("u216_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u216_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u216_s5_p2_opt2_1", "tergesa-gesa / buru-buru", "", R.drawable.art_trans_go, true),
            PictureOption("u216_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u216_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原本",
        targetPinyin = "yuánběn",
        targetTranslation = "semula / awalnya",
        correctAnswer = "semula / awalnya",
        audioToSpeak = "原本",
        pictureOptions = listOf(
            PictureOption("u216_s5_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u216_s5_p2_q3_pc1_opt3", "semula / awalnya", "", R.drawable.art_pos_front, true),
            PictureOption("u216_s5_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u216_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u216_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s5_p2_m3_1", "原本", "yuánběn", "semula / awalnya"),
            MatchPairItem("u216_s5_p2_m3_2", "原先", "yuánxiān", "sebelumnya / dulu"),
            MatchPairItem("u216_s5_p2_m3_3", "匆匆", "cōngcōng", "tergesa-gesa / buru-buru")
        )
    ),

    Exercise(
        id = "u216_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya / dulu",
        sentenceWithBlank = "原先 (________)",
        targetHanzi = "原先",
        targetPinyin = "yuánxiān",
        correctAnswer = "yuanxian",
        keyboardKeys = listOf("y", "u", "a", "n", "x", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "原先"
    ),

    Exercise(
        id = "u216_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tergesa-gesa / buru-buru",
        sentenceWithBlank = "匆匆 (________)",
        targetHanzi = "匆匆",
        targetPinyin = "cōngcōng",
        correctAnswer = "congcong",
        keyboardKeys = listOf("c", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "匆匆"
    ),

    Exercise(
        id = "u216_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 匆匆 吃完 早饭 就 赶去 坐 地铁 了",
        targetPinyin = "Tā cōngcōng chīwán zǎofàn jiù gǎnqù zuò dìtiě le",
        targetTranslation = "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.",
        correctAnswer = "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.",
        audioToSpeak = "他匆匆吃完早饭就赶去坐地铁了",
        options = listOf(
            "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.",
            "Museum alam memamerkan fosil dinosaurus yang berharga.",
            "Awan di langit bentuknya bermacam-macam sangat indah.",
            "Rutin membaca membuatnya memiliki pembawaan yang anggun."
        )
    ),

    Exercise(
        id = "u216_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 过 得 真 快 转眼 就 匆匆 一 年 了",
        targetPinyin = "Shíjiān guò de zhēn kuài zhuǎnyǎn jiù cōngcōng yì nián le",
        targetTranslation = "Waktu berlalu begitu cepat, sekejap sudah setahun.",
        correctAnswer = "Waktu berlalu begitu cepat, sekejap sudah setahun.",
        illustrationRes = 0,
        audioToSpeak = "时间过得真快转眼就匆匆一年了",
        options = listOf(
            "Waktu berlalu begitu cepat, sekejap sudah setahun.",
            "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.",
            "Inisiatif ramah lingkungan baru ini memicu diskusi hangat warganet.",
            "Menghadapi keraguan orang lain dia membuktikan diri dengan fakta."
        )
    ),

    Exercise(
        id = "u216_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT.",
        targetHanzi = "他 匆匆 吃完 早饭 就 赶去 坐 地铁 了",
        targetPinyin = "Tā cōngcōng chīwán zǎofàn jiù gǎnqù zuò dìtiě le",
        wordChips = listOf("坐:zuò", "了:le", "匆匆:cōngcōng", "吃完:chīwán", "他:Tā", "早饭:zǎofàn", "赶去:gǎnqù", "地铁:dìtiě", "就:jiù"),
        correctAnswer = "他,匆匆,吃完,早饭,就,赶去,坐,地铁,了",
        illustrationRes = 0,
        audioToSpeak = "他匆匆吃完早饭就赶去坐地铁了"
    ),

    Exercise(
        id = "u216_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu berlalu begitu cepat, sekejap sudah setahun.",
        targetHanzi = "时间 过 得 真 快 转眼 就 匆匆 一 年 了",
        targetPinyin = "Shíjiān guò de zhēn kuài zhuǎnyǎn jiù cōngcōng yì nián le",
        wordChips = listOf("时间:Shíjiān", "转眼:zhuǎnyǎn", "了:le", "得:de", "过:guò", "快:kuài", "就:jiù", "一:yì", "年:nián", "匆匆:cōngcōng", "真:zhēn"),
        correctAnswer = "时间,过,得,真,快,转眼,就,匆匆,一,年,了",
        audioToSpeak = "时间过得真快转眼就匆匆一年了"
    )
)
