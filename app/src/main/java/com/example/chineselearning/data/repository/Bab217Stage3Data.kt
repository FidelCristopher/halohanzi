package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage3Part1Exercises = listOf(
    Exercise(
        id = "u217_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "修建水库可以有效缓解旱灾影响",
        targetPinyin = "Xiūjiàn shuǐkù kěyǐ yǒuxiào huǎnjiě hànzāi yǐngxiǎng",
        targetTranslation = "Membangun waduk efektif meredakan dampak bencana kekeringan.",
        dialogueSpeakerText = "绿色植物光合作用会释放大量氧气",
        dialogueSpeakerPinyin = "Lǜsè zhíwù guānghézuòyòng huì shìfàng dàliàng yǎngqì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("可以:kěyǐ", "修建:Xiūjiàn", "水库:shuǐkù", "有效:yǒuxiào", "缓解:huǎnjiě", "旱灾:hànzāi", "影响:yǐngxiǎng"),
        correctAnswer = "修建,水库,可以,有效,缓解,旱灾,影响",
        audioToSpeak = "修建水库可以有效缓解旱灾影响"
    ),
    Exercise(
        id = "u217_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "绿色植物光合作用会释放大量氧气",
        targetPinyin = "Lǜsè zhíwù guānghézuòyòng huì shìfàng dàliàng yǎngqì",
        targetTranslation = "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
        dialogueSpeakerText = "修建水库可以有效缓解旱灾影响",
        dialogueSpeakerPinyin = "Xiūjiàn shuǐkù kěyǐ yǒuxiào huǎnjiě hànzāi yǐngxiǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("光合作用:guānghézuòyòng", "大量:dàliàng", "植物:zhíwù", "绿色:Lǜsè", "释放:shìfàng", "会:huì", "氧气:yǎngqì"),
        correctAnswer = "绿色,植物,光合作用,会,释放,大量,氧气",
        audioToSpeak = "绿色植物光合作用会释放大量氧气"
    ),
    Exercise(
        id = "u217_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "修建水库可以有效缓解旱灾影响",
        targetPinyin = "Xiūjiàn shuǐkù kěyǐ yǒuxiào huǎnjiě hànzāi yǐngxiǎng",
        targetTranslation = "Membangun waduk efektif meredakan dampak bencana kekeringan.",
        sentenceWithBlank = "____ 水库 可以 有效 缓解 旱灾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("修建:Xiūjiàn", "影响:yǐngxiǎng", "可以:kěyǐ", "水库:shuǐkù"),
        correctAnswer = "修建,影响",
        audioToSpeak = "修建水库可以有效缓解旱灾影响"
    ),
    Exercise(
        id = "u217_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "绿色植物光合作用会释放大量氧气",
        targetPinyin = "Lǜsè zhíwù guānghézuòyòng huì shìfàng dàliàng yǎngqì",
        targetTranslation = "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
        sentenceWithBlank = "____ 植物 光合作用 会 释放 大量 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("绿色:Lǜsè", "氧气:yǎngqì", "光合作用:guānghézuòyòng", "大量:dàliàng"),
        correctAnswer = "绿色,氧气",
        audioToSpeak = "绿色植物光合作用会释放大量氧气"
    ),
    Exercise(
        id = "u217_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旱灾",
        targetPinyin = "hànzāi",
        targetTranslation = "bencana kekeringan",
        correctAnswer = "bencana kekeringan",
        audioToSpeak = "旱灾",
        pictureOptions = listOf(
            PictureOption("u217_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u217_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u217_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u217_s3_p1_opt1_1", "bencana kekeringan", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u217_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "氧气",
        targetPinyin = "yǎngqì",
        targetTranslation = "oksigen",
        correctAnswer = "oksigen",
        audioToSpeak = "氧气",
        pictureOptions = listOf(
            PictureOption("u217_s3_p1_opt2_1", "oksigen", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u217_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u217_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u217_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天然气",
        targetPinyin = "tiānránqì",
        targetTranslation = "gas alam",
        correctAnswer = "gas alam",
        audioToSpeak = "天然气",
        pictureOptions = listOf(
            PictureOption("u217_s3_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s3_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u217_s3_p1_q3_pc1_opt1", "gas alam", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s3_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u217_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s3_p1_m3_1", "旱灾", "hànzāi", "bencana kekeringan"),
            MatchPairItem("u217_s3_p1_m3_2", "氧气", "yǎngqì", "oksigen"),
            MatchPairItem("u217_s3_p1_m3_3", "天然气", "tiānránqì", "gas alam")
        )
    ),

    Exercise(
        id = "u217_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bencana kekeringan",
        sentenceWithBlank = "旱灾 (________)",
        targetHanzi = "旱灾",
        targetPinyin = "hànzāi",
        correctAnswer = "hanzai",
        keyboardKeys = listOf("h", "a", "n", "z", "i", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "旱灾"
    ),

    Exercise(
        id = "u217_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oksigen",
        sentenceWithBlank = "氧气 (________)",
        targetHanzi = "氧气",
        targetPinyin = "yǎngqì",
        correctAnswer = "yangqi",
        keyboardKeys = listOf("y", "a", "n", "g", "q", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "氧气"
    ),

    Exercise(
        id = "u217_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "修建 水库 可以 有效 缓解 旱灾 影响",
        targetPinyin = "Xiūjiàn shuǐkù kěyǐ yǒuxiào huǎnjiě hànzāi yǐngxiǎng",
        targetTranslation = "Membangun waduk efektif meredakan dampak bencana kekeringan.",
        correctAnswer = "Membangun waduk efektif meredakan dampak bencana kekeringan.",
        audioToSpeak = "修建水库可以有效缓解旱灾影响",
        options = listOf(
            "Membangun waduk efektif meredakan dampak bencana kekeringan.",
            "Setelah melewati badai bersama hubungan semua makin erat.",
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
            "Sekarang memasak di dapur umumnya memakai gas alam yang bersih."
        )
    ),

    Exercise(
        id = "u217_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "绿色 植物 光合作用 会 释放 大量 氧气",
        targetPinyin = "Lǜsè zhíwù guānghézuòyòng huì shìfàng dàliàng yǎngqì",
        targetTranslation = "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
        correctAnswer = "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
        illustrationRes = 0,
        audioToSpeak = "绿色植物光合作用会释放大量氧气",
        options = listOf(
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
            "Suasana membaca di kafe ini sangat tenang dan nyaman.",
            "Begitu musik berbunyi suasana pesta langsung meriah.",
            "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak."
        )
    ),

    Exercise(
        id = "u217_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membangun waduk efektif meredakan dampak bencana kekeringan.",
        targetHanzi = "修建 水库 可以 有效 缓解 旱灾 影响",
        targetPinyin = "Xiūjiàn shuǐkù kěyǐ yǒuxiào huǎnjiě hànzāi yǐngxiǎng",
        wordChips = listOf("可以:kěyǐ", "修建:Xiūjiàn", "水库:shuǐkù", "有效:yǒuxiào", "缓解:huǎnjiě", "旱灾:hànzāi", "影响:yǐngxiǎng"),
        correctAnswer = "修建,水库,可以,有效,缓解,旱灾,影响",
        illustrationRes = 0,
        audioToSpeak = "修建水库可以有效缓解旱灾影响"
    ),

    Exercise(
        id = "u217_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
        targetHanzi = "绿色 植物 光合作用 会 释放 大量 氧气",
        targetPinyin = "Lǜsè zhíwù guānghézuòyòng huì shìfàng dàliàng yǎngqì",
        wordChips = listOf("光合作用:guānghézuòyòng", "大量:dàliàng", "植物:zhíwù", "绿色:Lǜsè", "释放:shìfàng", "会:huì", "氧气:yǎngqì"),
        correctAnswer = "绿色,植物,光合作用,会,释放,大量,氧气",
        audioToSpeak = "绿色植物光合作用会释放大量氧气"
    )
)

val bab217Stage3Part2Exercises = listOf(
    Exercise(
        id = "u217_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "氧气",
        targetPinyin = "yǎngqì",
        targetTranslation = "oksigen",
        correctAnswer = "oksigen",
        audioToSpeak = "氧气",
        pictureOptions = listOf(
            PictureOption("u217_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u217_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u217_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u217_s3_p2_opt1_1", "oksigen", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u217_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天然气",
        targetPinyin = "tiānránqì",
        targetTranslation = "gas alam",
        correctAnswer = "gas alam",
        audioToSpeak = "天然气",
        pictureOptions = listOf(
            PictureOption("u217_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u217_s3_p2_opt2_1", "gas alam", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u217_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旱灾",
        targetPinyin = "hànzāi",
        targetTranslation = "bencana kekeringan",
        correctAnswer = "bencana kekeringan",
        audioToSpeak = "旱灾",
        pictureOptions = listOf(
            PictureOption("u217_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u217_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u217_s3_p2_q3_pc1_opt2", "bencana kekeringan", "", R.drawable.art_weather_hot, true),
            PictureOption("u217_s3_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u217_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s3_p2_m3_1", "旱灾", "hànzāi", "bencana kekeringan"),
            MatchPairItem("u217_s3_p2_m3_2", "氧气", "yǎngqì", "oksigen"),
            MatchPairItem("u217_s3_p2_m3_3", "天然气", "tiānránqì", "gas alam")
        )
    ),

    Exercise(
        id = "u217_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oksigen",
        sentenceWithBlank = "氧气 (________)",
        targetHanzi = "氧气",
        targetPinyin = "yǎngqì",
        correctAnswer = "yangqi",
        keyboardKeys = listOf("y", "a", "n", "g", "q", "i", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "氧气"
    ),

    Exercise(
        id = "u217_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gas alam",
        sentenceWithBlank = "天然气 (________)",
        targetHanzi = "天然气",
        targetPinyin = "tiānránqì",
        correctAnswer = "tianranqi",
        keyboardKeys = listOf("t", "i", "a", "n", "r", "q", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "天然气"
    ),

    Exercise(
        id = "u217_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 厨房 做饭 大多 使用 清洁 的 天然气",
        targetPinyin = "Xiànzài chúfáng zuòfàn dàduō shǐyòng qīngjié de tiānránqì",
        targetTranslation = "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
        correctAnswer = "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
        audioToSpeak = "现在厨房做饭大多使用清洁的天然气",
        options = listOf(
            "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
            "Membangun waduk efektif meredakan dampak bencana kekeringan.",
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
            "Udara puncak gunung tipis, kadar oksigen lebih rendah."
        )
    ),

    Exercise(
        id = "u217_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "高山 山顶 空气 稀薄 氧气 含量 较低",
        targetPinyin = "Gāoshān shāndǐng kōngqì xībó yǎngqì hánliàng jiàodī",
        targetTranslation = "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
        correctAnswer = "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
        illustrationRes = 0,
        audioToSpeak = "高山山顶空气稀薄氧气含量较低",
        options = listOf(
            "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
            "Begitu musik berbunyi suasana pesta langsung meriah.",
            "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
            "Suasana kerja tim perusahaan selain santai juga efisien."
        )
    ),

    Exercise(
        id = "u217_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
        targetHanzi = "现在 厨房 做饭 大多 使用 清洁 的 天然气",
        targetPinyin = "Xiànzài chúfáng zuòfàn dàduō shǐyòng qīngjié de tiānránqì",
        wordChips = listOf("厨房:chúfáng", "的:de", "使用:shǐyòng", "清洁:qīngjié", "天然气:tiānránqì", "现在:Xiànzài", "大多:dàduō", "做饭:zuòfàn"),
        correctAnswer = "现在,厨房,做饭,大多,使用,清洁,的,天然气",
        illustrationRes = 0,
        audioToSpeak = "现在厨房做饭大多使用清洁的天然气"
    ),

    Exercise(
        id = "u217_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
        targetHanzi = "高山 山顶 空气 稀薄 氧气 含量 较低",
        targetPinyin = "Gāoshān shāndǐng kōngqì xībó yǎngqì hánliàng jiàodī",
        wordChips = listOf("含量:hánliàng", "稀薄:xībó", "较低:jiàodī", "高山:Gāoshān", "空气:kōngqì", "山顶:shāndǐng", "氧气:yǎngqì"),
        correctAnswer = "高山,山顶,空气,稀薄,氧气,含量,较低",
        audioToSpeak = "高山山顶空气稀薄氧气含量较低"
    )
)
