package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage3Part1Exercises = listOf(
    Exercise(
        id = "u230_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我们去参观了成都大熊猫繁育基地",
        targetPinyin = "Zhōumò wǒmen qù cānguān le Chéngdū dàxióngmāo fányù jīdì",
        targetTranslation = "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
        dialogueSpeakerText = "这条商业街两旁开满了特色小店铺",
        dialogueSpeakerPinyin = "Zhètiáo shāngyèjiē liǎngpáng kāi mǎn le tèsè xiǎo diànpù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大熊猫:dàxióngmāo", "我们:wǒmen", "繁育:fányù", "去:qù", "周末:Zhōumò", "基地:jīdì", "参观:cānguān", "成都:Chéngdū", "了:le"),
        correctAnswer = "周末,我们,去,参观,了,成都,大熊猫,繁育,基地",
        audioToSpeak = "周末我们去参观了成都大熊猫繁育基地"
    ),
    Exercise(
        id = "u230_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条商业街两旁开满了特色小店铺",
        targetPinyin = "Zhètiáo shāngyèjiē liǎngpáng kāi mǎn le tèsè xiǎo diànpù",
        targetTranslation = "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
        dialogueSpeakerText = "周末我们去参观了成都大熊猫繁育基地",
        dialogueSpeakerPinyin = "Zhōumò wǒmen qù cānguān le Chéngdū dàxióngmāo fányù jīdì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这条:Zhètiáo", "开:kāi", "满:mǎn", "了:le", "特色:tèsè", "小:xiǎo", "两旁:liǎngpáng", "商业街:shāngyèjiē", "店铺:diànpù"),
        correctAnswer = "这条,商业街,两旁,开,满,了,特色,小,店铺",
        audioToSpeak = "这条商业街两旁开满了特色小店铺"
    ),
    Exercise(
        id = "u230_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我们去参观了成都大熊猫繁育基地",
        targetPinyin = "Zhōumò wǒmen qù cānguān le Chéngdū dàxióngmāo fányù jīdì",
        targetTranslation = "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
        sentenceWithBlank = "____ 我们 去 参观 了 成都 大熊猫 繁育 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "基地:jīdì", "大熊猫:dàxióngmāo", "我们:wǒmen"),
        correctAnswer = "周末,基地",
        audioToSpeak = "周末我们去参观了成都大熊猫繁育基地"
    ),
    Exercise(
        id = "u230_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条商业街两旁开满了特色小店铺",
        targetPinyin = "Zhètiáo shāngyèjiē liǎngpáng kāi mǎn le tèsè xiǎo diànpù",
        targetTranslation = "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
        sentenceWithBlank = "____ 商业街 两旁 开 满 了 特色 小 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "店铺:diànpù", "开:kāi", "满:mǎn"),
        correctAnswer = "这条,店铺",
        audioToSpeak = "这条商业街两旁开满了特色小店铺"
    ),
    Exercise(
        id = "u230_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基地",
        targetPinyin = "jīdì",
        targetTranslation = "pangkalan / pusat basis",
        correctAnswer = "pangkalan / pusat basis",
        audioToSpeak = "基地",
        pictureOptions = listOf(
            PictureOption("u230_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u230_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u230_s3_p1_opt1_1", "pangkalan / pusat basis", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u230_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "店铺",
        targetPinyin = "diànpù",
        targetTranslation = "toko / gerai",
        correctAnswer = "toko / gerai",
        audioToSpeak = "店铺",
        pictureOptions = listOf(
            PictureOption("u230_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u230_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u230_s3_p1_opt2_1", "toko / gerai", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u230_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地道",
        targetPinyin = "dìdao",
        targetTranslation = "autentik / asli khas",
        correctAnswer = "autentik / asli khas",
        audioToSpeak = "地道",
        pictureOptions = listOf(
            PictureOption("u230_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s3_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u230_s3_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s3_p1_q3_pc1_opt1", "autentik / asli khas", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u230_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s3_p1_m3_1", "基地", "jīdì", "pangkalan / pusat basis"),
            MatchPairItem("u230_s3_p1_m3_2", "店铺", "diànpù", "toko / gerai"),
            MatchPairItem("u230_s3_p1_m3_3", "地道", "dìdao", "autentik / asli khas")
        )
    ),

    Exercise(
        id = "u230_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pangkalan / pusat basis",
        sentenceWithBlank = "基地 (________)",
        targetHanzi = "基地",
        targetPinyin = "jīdì",
        correctAnswer = "jidi",
        keyboardKeys = listOf("j", "i", "d", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "基地"
    ),

    Exercise(
        id = "u230_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toko / gerai",
        sentenceWithBlank = "店铺 (________)",
        targetHanzi = "店铺",
        targetPinyin = "diànpù",
        correctAnswer = "dianpu",
        keyboardKeys = listOf("d", "i", "a", "n", "p", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "店铺"
    ),

    Exercise(
        id = "u230_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 去 参观 了 成都 大熊猫 繁育 基地",
        targetPinyin = "Zhōumò wǒmen qù cānguān le Chéngdū dàxióngmāo fányù jīdì",
        targetTranslation = "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
        correctAnswer = "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
        audioToSpeak = "周末我们去参观了成都大熊猫繁育基地",
        options = listOf(
            "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
            "Atasan putih ini dipadukan celana jins sangat segar.",
            "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
            "Rasa hotpot Sichuan di restoran ini sangat autentik."
        )
    ),

    Exercise(
        id = "u230_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这条 商业街 两旁 开 满 了 特色 小 店铺",
        targetPinyin = "Zhètiáo shāngyèjiē liǎngpáng kāi mǎn le tèsè xiǎo diànpù",
        targetTranslation = "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
        correctAnswer = "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
        illustrationRes = 0,
        audioToSpeak = "这条商业街两旁开满了特色小店铺",
        options = listOf(
            "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
            "Teknologi padi hibrida berkontribusi bagi ketahanan pangan dunia.",
            "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
            "Air limbah kota wajib melalui proses pemurnian sebelum dibuang."
        )
    ),

    Exercise(
        id = "u230_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
        targetHanzi = "周末 我们 去 参观 了 成都 大熊猫 繁育 基地",
        targetPinyin = "Zhōumò wǒmen qù cānguān le Chéngdū dàxióngmāo fányù jīdì",
        wordChips = listOf("大熊猫:dàxióngmāo", "我们:wǒmen", "繁育:fányù", "去:qù", "周末:Zhōumò", "基地:jīdì", "参观:cānguān", "成都:Chéngdū", "了:le"),
        correctAnswer = "周末,我们,去,参观,了,成都,大熊猫,繁育,基地",
        illustrationRes = 0,
        audioToSpeak = "周末我们去参观了成都大熊猫繁育基地"
    ),

    Exercise(
        id = "u230_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
        targetHanzi = "这条 商业街 两旁 开 满 了 特色 小 店铺",
        targetPinyin = "Zhètiáo shāngyèjiē liǎngpáng kāi mǎn le tèsè xiǎo diànpù",
        wordChips = listOf("这条:Zhètiáo", "开:kāi", "满:mǎn", "了:le", "特色:tèsè", "小:xiǎo", "两旁:liǎngpáng", "商业街:shāngyèjiē", "店铺:diànpù"),
        correctAnswer = "这条,商业街,两旁,开,满,了,特色,小,店铺",
        audioToSpeak = "这条商业街两旁开满了特色小店铺"
    )
)

val bab230Stage3Part2Exercises = listOf(
    Exercise(
        id = "u230_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "店铺",
        targetPinyin = "diànpù",
        targetTranslation = "toko / gerai",
        correctAnswer = "toko / gerai",
        audioToSpeak = "店铺",
        pictureOptions = listOf(
            PictureOption("u230_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u230_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u230_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u230_s3_p2_opt1_1", "toko / gerai", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u230_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地道",
        targetPinyin = "dìdao",
        targetTranslation = "autentik / asli khas",
        correctAnswer = "autentik / asli khas",
        audioToSpeak = "地道",
        pictureOptions = listOf(
            PictureOption("u230_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s3_p2_opt2_1", "autentik / asli khas", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u230_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "基地",
        targetPinyin = "jīdì",
        targetTranslation = "pangkalan / pusat basis",
        correctAnswer = "pangkalan / pusat basis",
        audioToSpeak = "基地",
        pictureOptions = listOf(
            PictureOption("u230_s3_p2_q3_pc1_opt1", "pangkalan / pusat basis", "", R.drawable.art_tour_travel, true),
            PictureOption("u230_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u230_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u230_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u230_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s3_p2_m3_1", "基地", "jīdì", "pangkalan / pusat basis"),
            MatchPairItem("u230_s3_p2_m3_2", "店铺", "diànpù", "toko / gerai"),
            MatchPairItem("u230_s3_p2_m3_3", "地道", "dìdao", "autentik / asli khas")
        )
    ),

    Exercise(
        id = "u230_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "toko / gerai",
        sentenceWithBlank = "店铺 (________)",
        targetHanzi = "店铺",
        targetPinyin = "diànpù",
        correctAnswer = "dianpu",
        keyboardKeys = listOf("d", "i", "a", "n", "p", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "店铺"
    ),

    Exercise(
        id = "u230_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "autentik / asli khas",
        sentenceWithBlank = "地道 (________)",
        targetHanzi = "地道",
        targetPinyin = "dìdao",
        correctAnswer = "didao",
        keyboardKeys = listOf("d", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "地道"
    ),

    Exercise(
        id = "u230_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 馆子 的 四川 火锅 味道 非常 地道",
        targetPinyin = "Zhèjiā guǎnzi de Sìchuān huǒguō wèidào fēicháng dìdao",
        targetTranslation = "Rasa hotpot Sichuan di restoran ini sangat autentik.",
        correctAnswer = "Rasa hotpot Sichuan di restoran ini sangat autentik.",
        audioToSpeak = "这家馆子的四川火锅味道非常地道",
        options = listOf(
            "Rasa hotpot Sichuan di restoran ini sangat autentik.",
            "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
            "Di kedua sisi jalan komersial ini penuh toko kecil khas.",
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli."
        )
    ),

    Exercise(
        id = "u230_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 中文 说 得 非常 地道 像 本地人 一样",
        targetPinyin = "Tā de Zhōngwén shuō de fēicháng dìdao xiàng běndìrén yíyàng",
        targetTranslation = "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
        correctAnswer = "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
        illustrationRes = 0,
        audioToSpeak = "他的中文说得非常地道像本地人一样",
        options = listOf(
            "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
            "Angin sepoi bertiup, permukaan air tenang beriak-riak.",
            "Air limbah kota wajib melalui proses pemurnian sebelum dibuang.",
            "Musim gugur padi yang bernas menyambut musim panen."
        )
    ),

    Exercise(
        id = "u230_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rasa hotpot Sichuan di restoran ini sangat autentik.",
        targetHanzi = "这家 馆子 的 四川 火锅 味道 非常 地道",
        targetPinyin = "Zhèjiā guǎnzi de Sìchuān huǒguō wèidào fēicháng dìdao",
        wordChips = listOf("四川:Sìchuān", "的:de", "火锅:huǒguō", "非常:fēicháng", "馆子:guǎnzi", "这家:Zhèjiā", "地道:dìdao", "味道:wèidào"),
        correctAnswer = "这家,馆子,的,四川,火锅,味道,非常,地道",
        illustrationRes = 0,
        audioToSpeak = "这家馆子的四川火锅味道非常地道"
    ),

    Exercise(
        id = "u230_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa Mandarinnya sangat fasih autentik seperti penutur asli.",
        targetHanzi = "他 的 中文 说 得 非常 地道 像 本地人 一样",
        targetPinyin = "Tā de Zhōngwén shuō de fēicháng dìdao xiàng běndìrén yíyàng",
        wordChips = listOf("本地人:běndìrén", "的:de", "得:de", "像:xiàng", "地道:dìdao", "说:shuō", "他:Tā", "中文:Zhōngwén", "一样:yíyàng", "非常:fēicháng"),
        correctAnswer = "他,的,中文,说,得,非常,地道,像,本地人,一样",
        audioToSpeak = "他的中文说得非常地道像本地人一样"
    )
)
