package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 48 - Stage 4: Sungai, Laut & Tanah
 * Kosakata: 河 (hé), 海 (hǎi), 地 (dì)
 */

val bab48Stage4Part1Exercises = listOf(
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
            PictureOption("u48_s4_p1_p1_1", "sungai", "", R.drawable.art_tour_travel, true),
            PictureOption("u48_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u48_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u48_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u48_s4_p1_p2_1", "laut / samudra", "", R.drawable.art_two_friends, true),
            PictureOption("u48_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u48_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u48_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Sungai kecil yang jernih mengalir melewati desa. (arti 河 = ________)",
        options = listOf("sungai", "hewan", "kebun binatang", "panda raksasa"),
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
        wordChips = listOf("清澈:Qīngchè", "的小:dexiǎo", "河:hé", "流过:liúguò", "村庄:cūnzhuāng"),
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
        wordChips = listOf("夏夜:Xiàyè", "在海边:zàihǎibiān", "散步:sànbù", "很:hěn", "凉快:liángkuai"),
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
            PictureOption("u48_s4_p2_p1_1", "laut / samudra", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u48_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u48_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u48_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u48_s4_p2_p2_1", "tanah / daratan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u48_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u48_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u48_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Menjaga kebersihan sungai dan laut tanpa buang sampah plastik adalah kewajiban semua orang. (arti 海 = ________)",
        options = listOf("laut", "hewan", "kebun binatang", "panda raksasa"),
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
        wordChips = listOf("保护河流:Bǎohùhéliú", "和海洋:héhǎiyáng", "清洁不:qīngjiébú", "乱扔塑料:luànrēngsùliào", "垃圾是每:lājīshìměi", "个人的义务:gèréndeyìwù"),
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
        wordChips = listOf("一场春雨:Yìchǎngchūnyǔ", "过后湿润的:guòhòushīrùnde", "土地里:tǔdìlǐ", "冒出了:màochūle", "嫩绿:nènlǜ", "的小芽:dexiǎoyá"),
        correctAnswer = "一场春雨,过后湿润的,土地里,冒出了,嫩绿,的小芽",
        audioToSpeak = "一场春雨过后湿润的土地里冒出了嫩绿的小芽。"
    )
)
