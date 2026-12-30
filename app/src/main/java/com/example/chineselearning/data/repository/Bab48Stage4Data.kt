package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 4: Sungai, Laut & Tanah
 * Kosakata: 河 (hé), 海 (hǎi), 地 (dì)
 */

val bab48Stage4Part1Exercises = listOf(
    Exercise(
        id = "u48_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清澈的小河流过村庄",
        targetPinyin = "Qīngchè dexiǎo hé liúguò cūnzhuāng",
        targetTranslation = "Sungai kecil yang jernih mengalir melewati desa.",
        dialogueSpeakerText = "夏夜在海边散步很凉快",
        dialogueSpeakerPinyin = "Xiàyè zàihǎibiān sànbù hěn liángkuai",
        dialogueBlankIsFirst = true,
        wordChips = listOf("流过:liúguò", "的小:dexiǎo", "村庄:cūnzhuāng", "河:hé", "清澈:Qīngchè"),
        correctAnswer = "清澈,的小,河,流过,村庄",
        audioToSpeak = "清澈的小河流过村庄。"
    ),
    Exercise(
        id = "u48_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏夜在海边散步很凉快",
        targetPinyin = "Xiàyè zàihǎibiān sànbù hěn liángkuai",
        targetTranslation = "Malam musim panas jalan santai di tepi laut sangat sejuk.",
        dialogueSpeakerText = "清澈的小河流过村庄",
        dialogueSpeakerPinyin = "Qīngchè dexiǎo hé liúguò cūnzhuāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在海边:zàihǎibiān", "凉快:liángkuai", "散步:sànbù", "夏夜:Xiàyè", "很:hěn"),
        correctAnswer = "夏夜,在海边,散步,很,凉快",
        audioToSpeak = "夏夜在海边散步很凉快。"
    ),
    Exercise(
        id = "u48_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清澈的小河流过村庄",
        targetPinyin = "Qīngchè dexiǎo hé liúguò cūnzhuāng",
        targetTranslation = "Sungai kecil yang jernih mengalir melewati desa.",
        sentenceWithBlank = "____ 的小 河 流过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清澈:Qīngchè", "村庄:cūnzhuāng", "流过:liúguò", "的小:dexiǎo"),
        correctAnswer = "清澈,村庄",
        audioToSpeak = "清澈的小河流过村庄。"
    ),
    Exercise(
        id = "u48_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏夜在海边散步很凉快",
        targetPinyin = "Xiàyè zàihǎibiān sànbù hěn liángkuai",
        targetTranslation = "Malam musim panas jalan santai di tepi laut sangat sejuk.",
        sentenceWithBlank = "____ 在海边 散步 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏夜:Xiàyè", "凉快:liángkuai", "在海边:zàihǎibiān", "散步:sànbù"),
        correctAnswer = "夏夜,凉快",
        audioToSpeak = "夏夜在海边散步很凉快。"
    ),
    Exercise(
        id = "u48_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "河",
        targetPinyin = "hé",
        targetTranslation = "sungai",
        correctAnswer = "sungai",
        audioToSpeak = "河",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u48_s4_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u48_s4_p1_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u48_s4_p1_p1_1", "sungai", "", R.drawable.art_food_water, true)
        )
    ),
    Exercise(
        id = "u48_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        targetTranslation = "laut / samudra",
        correctAnswer = "laut / samudra",
        audioToSpeak = "海",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u48_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u48_s4_p1_p2_1", "laut / samudra", "", R.drawable.art_food_water, true),
            PictureOption("u48_s4_p1_p2_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u48_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u48_s4_p1_q3_pc1_opt3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u48_s4_p1_q3_pc1_opt4", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s4_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u48_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s4_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u48_s4_p1_q3_pc2_opt3", "kebun binatang", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s4_p1_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u48_s4_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u48_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p1_q3_1", "河", "hé", "sungai"),
            MatchPairItem("u48_s4_p1_q3_2", "海", "hǎi", "laut / samudra"),
            MatchPairItem("u48_s4_p1_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s4_p1_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungai",
        sentenceWithBlank = "河 (________)",
        targetHanzi = "河",
        targetPinyin = "hé",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "河"
    ),
    Exercise(
        id = "u48_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laut / samudra",
        sentenceWithBlank = "海 (________)",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        correctAnswer = "hai",
        keyboardKeys = listOf("h", "a", "i", "e", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "海"
    ),
    Exercise(
        id = "u48_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清澈 的小 河 流过 村庄",
        targetPinyin = "Qīngchè dexiǎo hé liúguò cūnzhuāng",
        targetTranslation = "Sungai kecil yang jernih mengalir melewati desa.",
        options = listOf(
            "Sungai kecil yang jernih mengalir melewati desa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sungai kecil yang jernih mengalir melewati desa.",
        audioToSpeak = "清澈的小河流过村庄。"
    ),
    Exercise(
        id = "u48_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏夜 在海边 散步 很 凉快",
        targetPinyin = "Xiàyè zàihǎibiān sànbù hěn liángkuai",
        targetTranslation = "Malam musim panas jalan santai di tepi laut sangat sejuk.",
        options = listOf(
            "Malam musim panas jalan santai di tepi laut sangat sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam musim panas jalan santai di tepi laut sangat sejuk.",
        audioToSpeak = "夏夜在海边散步很凉快。"
    ),
    Exercise(
        id = "u48_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清澈 的小 河 流过 村庄",
        targetPinyin = "Qīngchè dexiǎo hé liúguò cūnzhuāng",
        targetTranslation = "Sungai kecil yang jernih mengalir melewati desa.",
        sentenceWithBlank = "________ kecil yang jernih mengalir melewati desa.",
        options = listOf("sungai", "panda raksasa", "kebun binatang", "hewan"),
        correctAnswer = "sungai",
        audioToSpeak = "清澈的小河流过村庄。"
    ),
    Exercise(
        id = "u48_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungai kecil yang jernih mengalir melewati desa.",
        targetHanzi = "清澈 的小 河 流过 村庄",
        targetPinyin = "Qīngchè dexiǎo hé liúguò cūnzhuāng",
        wordChips = listOf("流过:liúguò", "的小:dexiǎo", "村庄:cūnzhuāng", "河:hé", "清澈:Qīngchè"),
        correctAnswer = "清澈,的小,河,流过,村庄",
        illustrationRes = 0,
        audioToSpeak = "清澈的小河流过村庄。"
    ),
    Exercise(
        id = "u48_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam musim panas jalan santai di tepi laut sangat sejuk.",
        targetHanzi = "夏夜 在海边 散步 很 凉快",
        targetPinyin = "Xiàyè zàihǎibiān sànbù hěn liángkuai",
        wordChips = listOf("在海边:zàihǎibiān", "凉快:liángkuai", "散步:sànbù", "夏夜:Xiàyè", "很:hěn"),
        correctAnswer = "夏夜,在海边,散步,很,凉快",
        audioToSpeak = "夏夜在海边散步很凉快。"
    )
)

val bab48Stage4Part2Exercises = listOf(
    Exercise(
        id = "u48_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        targetTranslation = "laut / samudra",
        correctAnswer = "laut / samudra",
        audioToSpeak = "海",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u48_s4_p2_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u48_s4_p2_p1_1", "laut / samudra", "", R.drawable.art_food_water, true),
            PictureOption("u48_s4_p2_p1_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u48_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "dì",
        targetTranslation = "tanah / daratan",
        correctAnswer = "tanah / daratan",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s4_p2_p2_1", "tanah / daratan", "", R.drawable.art_city_village, true),
            PictureOption("u48_s4_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u48_s4_p2_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u48_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物",
        targetPinyin = "dòngwù",
        targetTranslation = "hewan / satwa",
        correctAnswer = "hewan / satwa",
        audioToSpeak = "动物",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_q3_pc1_opt1", "hewan / satwa", "", R.drawable.art_nature_bird, true),
            PictureOption("u48_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u48_s4_p2_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u48_s4_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u48_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动物园",
        targetPinyin = "dòngwùyuán",
        targetTranslation = "kebun binatang",
        correctAnswer = "kebun binatang",
        audioToSpeak = "动物园",
        pictureOptions = listOf(
            PictureOption("u48_s4_p2_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u48_s4_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u48_s4_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u48_s4_p2_q3_pc2_opt3", "kebun binatang", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u48_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u48_s4_p2_q3_1", "海", "hǎi", "laut / samudra"),
            MatchPairItem("u48_s4_p2_q3_2", "地", "dì", "tanah / daratan"),
            MatchPairItem("u48_s4_p2_q3_3", "动物", "dòngwù", "hewan / satwa"),
            MatchPairItem("u48_s4_p2_q3_4", "动物园", "dòngwùyuán", "kebun binatang")
        )
    ),
    Exercise(
        id = "u48_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "laut / samudra",
        sentenceWithBlank = "海 (________)",
        targetHanzi = "海",
        targetPinyin = "hǎi",
        correctAnswer = "hai",
        keyboardKeys = listOf("h", "a", "i", "e", "o", "u", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "海"
    ),
    Exercise(
        id = "u48_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah / daratan",
        sentenceWithBlank = "地 (________)",
        targetHanzi = "地",
        targetPinyin = "dì",
        correctAnswer = "di",
        keyboardKeys = listOf("d", "i", "a", "e", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "地"
    ),
    Exercise(
        id = "u48_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护河流 和海洋 清洁不 乱扔塑料 垃圾是每 个人的义务",
        targetPinyin = "Bǎohùhéliú héhǎiyáng qīngjiébú luànrēngsùliào lājīshìměi gèréndeyìwù",
        targetTranslation = "Menjaga kebersihan sungai dan laut tanpa buang sampah plastik adalah kewajiban semua orang.",
        options = listOf(
            "Menjaga kebersihan sungai dan laut tanpa buang sampah plastik adalah kewajiban semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjaga kebersihan sungai dan laut tanpa buang sampah plastik adalah kewajiban semua orang.",
        audioToSpeak = "保护河流和海洋清洁不乱扔塑料垃圾是每个人的义务。"
    ),
    Exercise(
        id = "u48_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一场春雨 过后湿润的 土地里 冒出了 嫩绿 的小芽",
        targetPinyin = "Yìchǎngchūnyǔ guòhòushīrùnde tǔdìlǐ màochūle nènlǜ dexiǎoyá",
        targetTranslation = "Setelah hujan musim semi, tunas hijau muda bermunculan dari tanah yang lembap.",
        options = listOf(
            "Setelah hujan musim semi, tunas hijau muda bermunculan dari tanah yang lembap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan musim semi, tunas hijau muda bermunculan dari tanah yang lembap.",
        audioToSpeak = "一场春雨过后湿润的土地里冒出了嫩绿的小芽。"
    ),
    Exercise(
        id = "u48_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "保护河流 和海洋 清洁不 乱扔塑料 垃圾是每 个人的义务",
        targetPinyin = "Bǎohùhéliú héhǎiyáng qīngjiébú luànrēngsùliào lājīshìměi gèréndeyìwù",
        targetTranslation = "Menjaga kebersihan sungai dan laut tanpa buang sampah plastik adalah kewajiban semua orang.",
        sentenceWithBlank = "Menjaga kebersihan sungai dan ________ tanpa buang sampah plastik adalah kewajiban semua orang.",
        options = listOf("panda raksasa", "hewan", "laut", "kebun binatang"),
        correctAnswer = "laut",
        audioToSpeak = "保护河流和海洋清洁不乱扔塑料垃圾是每个人的义务。"
    ),
    Exercise(
        id = "u48_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga kebersihan sungai dan laut tanpa buang sampah plastik adalah kewajiban semua orang.",
        targetHanzi = "保护河流 和海洋 清洁不 乱扔塑料 垃圾是每 个人的义务",
        targetPinyin = "Bǎohùhéliú héhǎiyáng qīngjiébú luànrēngsùliào lājīshìměi gèréndeyìwù",
        wordChips = listOf("和海洋:héhǎiyáng", "清洁不:qīngjiébú", "个人的义务:gèréndeyìwù", "保护河流:Bǎohùhéliú", "乱扔塑料:luànrēngsùliào", "垃圾是每:lājīshìměi"),
        correctAnswer = "保护河流,和海洋,清洁不,乱扔塑料,垃圾是每,个人的义务",
        illustrationRes = 0,
        audioToSpeak = "保护河流和海洋清洁不乱扔塑料垃圾是每个人的义务。"
    ),
    Exercise(
        id = "u48_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah hujan musim semi, tunas hijau muda bermunculan dari tanah yang lembap.",
        targetHanzi = "一场春雨 过后湿润的 土地里 冒出了 嫩绿 的小芽",
        targetPinyin = "Yìchǎngchūnyǔ guòhòushīrùnde tǔdìlǐ màochūle nènlǜ dexiǎoyá",
        wordChips = listOf("过后湿润的:guòhòushīrùnde", "土地里:tǔdìlǐ", "的小芽:dexiǎoyá", "嫩绿:nènlǜ", "一场春雨:Yìchǎngchūnyǔ", "冒出了:màochūle"),
        correctAnswer = "一场春雨,过后湿润的,土地里,冒出了,嫩绿,的小芽",
        audioToSpeak = "一场春雨过后湿润的土地里冒出了嫩绿的小芽。"
    )
)
