package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab187Stage5Part1Exercises = listOf(
    Exercise(
        id = "u187_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "图书馆内不得大声喧哗",
        targetPinyin = "Túshūguǎn nèi bùdé dàshēng xuānhuá",
        targetTranslation = "Di dalam perpustakaan dilarang berbicara keras.",
        dialogueSpeakerText = "妈妈不许我晚上吃太多甜食",
        dialogueSpeakerPinyin = "Māma bùxǔ wǒ wǎnshang chī tài duō tiánshí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不得:bùdé", "大声:dàshēng", "喧哗:xuānhuá", "图书馆:Túshūguǎn", "内:nèi"),
        correctAnswer = "图书馆,内,不得,大声,喧哗",
        audioToSpeak = "图书馆内不得大声喧哗"
    ),
    Exercise(
        id = "u187_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈不许我晚上吃太多甜食",
        targetPinyin = "Māma bùxǔ wǒ wǎnshang chī tài duō tiánshí",
        targetTranslation = "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
        dialogueSpeakerText = "图书馆内不得大声喧哗",
        dialogueSpeakerPinyin = "Túshūguǎn nèi bùdé dàshēng xuānhuá",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不许:bùxǔ", "吃:chī", "晚上:wǎnshang", "太:tài", "甜食:tiánshí", "我:wǒ", "多:duō", "妈妈:Māma"),
        correctAnswer = "妈妈,不许,我,晚上,吃,太,多,甜食",
        audioToSpeak = "妈妈不许我晚上吃太多甜食"
    ),
    Exercise(
        id = "u187_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "图书馆内不得大声喧哗",
        targetPinyin = "Túshūguǎn nèi bùdé dàshēng xuānhuá",
        targetTranslation = "Di dalam perpustakaan dilarang berbicara keras.",
        sentenceWithBlank = "____ 内 不得 大声 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("图书馆:Túshūguǎn", "喧哗:xuānhuá", "不得:bùdé", "大声:dàshēng"),
        correctAnswer = "图书馆,喧哗",
        audioToSpeak = "图书馆内不得大声喧哗"
    ),
    Exercise(
        id = "u187_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈不许我晚上吃太多甜食",
        targetPinyin = "Māma bùxǔ wǒ wǎnshang chī tài duō tiánshí",
        targetTranslation = "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
        sentenceWithBlank = "____ 不许 我 晚上 吃 太 多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "甜食:tiánshí", "不许:bùxǔ", "吃:chī"),
        correctAnswer = "妈妈,甜食",
        audioToSpeak = "妈妈不许我晚上吃太多甜食"
    ),
    Exercise(
        id = "u187_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得",
        targetPinyin = "bùdé",
        targetTranslation = "tidak boleh / dilarang",
        correctAnswer = "tidak boleh / dilarang",
        audioToSpeak = "不得",
        pictureOptions = listOf(
            PictureOption("u187_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u187_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u187_s5_p1_opt1_1", "tidak boleh / dilarang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u187_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u187_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不许",
        targetPinyin = "bùxǔ",
        targetTranslation = "tidak diizinkan / dilarang",
        correctAnswer = "tidak diizinkan / dilarang",
        audioToSpeak = "不许",
        pictureOptions = listOf(
            PictureOption("u187_s5_p1_opt2_1", "tidak diizinkan / dilarang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u187_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u187_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u187_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u187_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不宜",
        targetPinyin = "bùyí",
        targetTranslation = "tidak cocok",
        correctAnswer = "tidak cocok",
        audioToSpeak = "不宜",
        pictureOptions = listOf(
            PictureOption("u187_s5_p1_q3_pc1_opt1", "tidak cocok", "", R.drawable.art_mod_wrong, true),
            PictureOption("u187_s5_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u187_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u187_s5_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u187_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s5_p1_m3_1", "不得", "bùdé", "tidak boleh / dilarang"),
            MatchPairItem("u187_s5_p1_m3_2", "不许", "bùxǔ", "tidak diizinkan / dilarang"),
            MatchPairItem("u187_s5_p1_m3_3", "不宜", "bùyí", "tidak cocok")
        )
    ),

    Exercise(
        id = "u187_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak boleh / dilarang",
        sentenceWithBlank = "不得 (________)",
        targetHanzi = "不得",
        targetPinyin = "bùdé",
        correctAnswer = "bude",
        keyboardKeys = listOf("b", "u", "d", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不得"
    ),

    Exercise(
        id = "u187_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak diizinkan / dilarang",
        sentenceWithBlank = "不许 (________)",
        targetHanzi = "不许",
        targetPinyin = "bùxǔ",
        correctAnswer = "buxu",
        keyboardKeys = listOf("b", "u", "x", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不许"
    ),

    Exercise(
        id = "u187_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 内 不得 大声 喧哗",
        targetPinyin = "Túshūguǎn nèi bùdé dàshēng xuānhuá",
        targetTranslation = "Di dalam perpustakaan dilarang berbicara keras.",
        correctAnswer = "Di dalam perpustakaan dilarang berbicara keras.",
        audioToSpeak = "图书馆内不得大声喧哗",
        options = listOf(
            "Di dalam perpustakaan dilarang berbicara keras.",
            "Uang segini pas-pasan cukup untuk membeli tiket pesawat.",
            "Tidak perlu terlalu memikirkan pandangan orang lain.",
            "Kesulitan tidak bisa menghambat kita maju."
        )
    ),

    Exercise(
        id = "u187_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 不许 我 晚上 吃 太 多 甜食",
        targetPinyin = "Māma bùxǔ wǒ wǎnshang chī tài duō tiánshí",
        targetTranslation = "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
        correctAnswer = "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
        illustrationRes = 0,
        audioToSpeak = "妈妈不许我晚上吃太多甜食",
        options = listOf(
            "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
            "Setelah makan sebaiknya tidak langsung berolahraga berat.",
            "Di dalam ruang ujian tidak boleh membawa ponsel.",
            "Saya tidak pernah melupakan janji waktu itu."
        )
    ),

    Exercise(
        id = "u187_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam perpustakaan dilarang berbicara keras.",
        targetHanzi = "图书馆 内 不得 大声 喧哗",
        targetPinyin = "Túshūguǎn nèi bùdé dàshēng xuānhuá",
        wordChips = listOf("不得:bùdé", "大声:dàshēng", "喧哗:xuānhuá", "图书馆:Túshūguǎn", "内:nèi"),
        correctAnswer = "图书馆,内,不得,大声,喧哗",
        illustrationRes = 0,
        audioToSpeak = "图书馆内不得大声喧哗"
    ),

    Exercise(
        id = "u187_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu tidak mengizinkanku makan terlalu banyak makanan manis malam hari.",
        targetHanzi = "妈妈 不许 我 晚上 吃 太 多 甜食",
        targetPinyin = "Māma bùxǔ wǒ wǎnshang chī tài duō tiánshí",
        wordChips = listOf("不许:bùxǔ", "吃:chī", "晚上:wǎnshang", "太:tài", "甜食:tiánshí", "我:wǒ", "多:duō", "妈妈:Māma"),
        correctAnswer = "妈妈,不许,我,晚上,吃,太,多,甜食",
        audioToSpeak = "妈妈不许我晚上吃太多甜食"
    )
)

val bab187Stage5Part2Exercises = listOf(
    Exercise(
        id = "u187_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不许",
        targetPinyin = "bùxǔ",
        targetTranslation = "tidak diizinkan / dilarang",
        correctAnswer = "tidak diizinkan / dilarang",
        audioToSpeak = "不许",
        pictureOptions = listOf(
            PictureOption("u187_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u187_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u187_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u187_s5_p2_opt1_1", "tidak diizinkan / dilarang", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u187_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不宜",
        targetPinyin = "bùyí",
        targetTranslation = "tidak cocok",
        correctAnswer = "tidak cocok",
        audioToSpeak = "不宜",
        pictureOptions = listOf(
            PictureOption("u187_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u187_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u187_s5_p2_opt2_1", "tidak cocok", "", R.drawable.art_mod_wrong, true),
            PictureOption("u187_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u187_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不得",
        targetPinyin = "bùdé",
        targetTranslation = "tidak boleh / dilarang",
        correctAnswer = "tidak boleh / dilarang",
        audioToSpeak = "不得",
        pictureOptions = listOf(
            PictureOption("u187_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u187_s5_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u187_s5_p2_q3_pc1_opt4", "tidak boleh / dilarang", "", R.drawable.art_mod_wrong, true),
            PictureOption("u187_s5_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u187_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u187_s5_p2_m3_1", "不得", "bùdé", "tidak boleh / dilarang"),
            MatchPairItem("u187_s5_p2_m3_2", "不许", "bùxǔ", "tidak diizinkan / dilarang"),
            MatchPairItem("u187_s5_p2_m3_3", "不宜", "bùyí", "tidak cocok")
        )
    ),

    Exercise(
        id = "u187_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak diizinkan / dilarang",
        sentenceWithBlank = "不许 (________)",
        targetHanzi = "不许",
        targetPinyin = "bùxǔ",
        correctAnswer = "buxu",
        keyboardKeys = listOf("b", "u", "x", "a", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不许"
    ),

    Exercise(
        id = "u187_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak cocok",
        sentenceWithBlank = "不宜 (________)",
        targetHanzi = "不宜",
        targetPinyin = "bùyí",
        correctAnswer = "buyi",
        keyboardKeys = listOf("b", "u", "y", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "不宜"
    ),

    Exercise(
        id = "u187_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饭 后 不宜 马上 剧烈 运动",
        targetPinyin = "Fàn hòu bùyí mǎshàng jùliè yùndòng",
        targetTranslation = "Setelah makan sebaiknya tidak langsung berolahraga berat.",
        correctAnswer = "Setelah makan sebaiknya tidak langsung berolahraga berat.",
        audioToSpeak = "饭后不宜马上剧烈运动",
        options = listOf(
            "Setelah makan sebaiknya tidak langsung berolahraga berat.",
            "Tidak perlu terlalu memikirkan pandangan orang lain.",
            "Kesulitan tidak bisa menghambat kita maju.",
            "Pemadam kebakaran menerjang bahaya masuk ke lokasi api."
        )
    ),

    Exercise(
        id = "u187_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考场 里 不许 带 手机",
        targetPinyin = "Kǎochǎng lǐ bùxǔ dài shǒujī",
        targetTranslation = "Di dalam ruang ujian tidak boleh membawa ponsel.",
        correctAnswer = "Di dalam ruang ujian tidak boleh membawa ponsel.",
        illustrationRes = 0,
        audioToSpeak = "考场里不许带手机",
        options = listOf(
            "Di dalam ruang ujian tidak boleh membawa ponsel.",
            "Setelah makan sebaiknya tidak langsung berolahraga berat.",
            "Saya tidak pernah melupakan janji waktu itu.",
            "Mendengar kabar baik semua orang amat bersemangat."
        )
    ),

    Exercise(
        id = "u187_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan sebaiknya tidak langsung berolahraga berat.",
        targetHanzi = "饭 后 不宜 马上 剧烈 运动",
        targetPinyin = "Fàn hòu bùyí mǎshàng jùliè yùndòng",
        wordChips = listOf("饭:Fàn", "马上:mǎshàng", "不宜:bùyí", "剧烈:jùliè", "运动:yùndòng", "后:hòu"),
        correctAnswer = "饭,后,不宜,马上,剧烈,运动",
        illustrationRes = 0,
        audioToSpeak = "饭后不宜马上剧烈运动"
    ),

    Exercise(
        id = "u187_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam ruang ujian tidak boleh membawa ponsel.",
        targetHanzi = "考场 里 不许 带 手机",
        targetPinyin = "Kǎochǎng lǐ bùxǔ dài shǒujī",
        wordChips = listOf("不许:bùxǔ", "带:dài", "考场:Kǎochǎng", "手机:shǒujī", "里:lǐ"),
        correctAnswer = "考场,里,不许,带,手机",
        audioToSpeak = "考场里不许带手机"
    )
)
