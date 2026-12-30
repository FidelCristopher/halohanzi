package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage3Part1Exercises = listOf(
    Exercise(
        id = "u180_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "一群孩子在玩。",
        targetPinyin = "Yī qún háizi zài wán.",
        targetTranslation = "Sekelompok anak sedang bermain.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("玩。:wán.", "一:Yī", "群:qún", "孩子:háizi", "在:zài"),
        correctAnswer = "一,群,孩子,在,玩。",
        audioToSpeak = "一群孩子在玩。"
    ),
    Exercise(
        id = "u180_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这批水果很新鲜。",
        targetPinyin = "Zhè pī shuǐguǒ hěn xīnxiān.",
        targetTranslation = "Kelompok buah ini sangat segar.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这:Zhè", "批:pī", "水果:shuǐguǒ", "新鲜。:xīnxiān.", "很:hěn"),
        correctAnswer = "这,批,水果,很,新鲜。",
        audioToSpeak = "这批水果很新鲜。"
    ),
    Exercise(
        id = "u180_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "一群孩子在玩。",
        targetPinyin = "Yī qún háizi zài wán.",
        targetTranslation = "Sekelompok anak sedang bermain.",
        sentenceWithBlank = "____ 群 孩子 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("一:Yī", "玩。:wán.", "群:qún", "孩子:háizi"),
        correctAnswer = "一,玩。",
        audioToSpeak = "一群孩子在玩。"
    ),
    Exercise(
        id = "u180_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这批水果很新鲜。",
        targetPinyin = "Zhè pī shuǐguǒ hěn xīnxiān.",
        targetTranslation = "Kelompok buah ini sangat segar.",
        sentenceWithBlank = "____ 批 水果 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "新鲜。:xīnxiān.", "批:pī", "水果:shuǐguǒ"),
        correctAnswer = "这,新鲜。",
        audioToSpeak = "这批水果很新鲜。"
    ),
    Exercise(
        id = "u180_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群",
        targetPinyin = "qún",
        targetTranslation = "kawanan",
        correctAnswer = "kawanan",
        audioToSpeak = "群",
        pictureOptions = listOf(
            PictureOption("u180_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s3_p1_opt1_1", "kawanan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u180_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u180_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u180_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伙",
        targetPinyin = "huǒ",
        targetTranslation = "kelompok, rombongan",
        correctAnswer = "kelompok, rombongan",
        audioToSpeak = "伙",
        pictureOptions = listOf(
            PictureOption("u180_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u180_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s3_p1_opt2_1", "kelompok, rombongan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u180_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u180_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批",
        targetPinyin = "pī",
        targetTranslation = "kata bantu bilangan untuk g.",
        correctAnswer = "kata bantu bilangan untuk g.",
        audioToSpeak = "批",
        pictureOptions = listOf(
            PictureOption("u180_s3_p1_q3_pc1_opt4", "kata bantu bilangan untuk g.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s3_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s3_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u180_s3_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u180_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s3_p1_m3_1", "群", "qún", "kawanan"),
            MatchPairItem("u180_s3_p1_m3_2", "伙", "huǒ", "kelompok, rombongan"),
            MatchPairItem("u180_s3_p1_m3_3", "批", "pī", "kata bantu bilangan untuk g.")
        )
    ),

    Exercise(
        id = "u180_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kawanan",
        sentenceWithBlank = "群 (________)",
        targetHanzi = "群",
        targetPinyin = "qún",
        correctAnswer = "qun",
        keyboardKeys = listOf("q", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "群"
    ),

    Exercise(
        id = "u180_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok, rombongan",
        sentenceWithBlank = "伙 (________)",
        targetHanzi = "伙",
        targetPinyin = "huǒ",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "伙"
    ),

    Exercise(
        id = "u180_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 群 孩子 在 玩。",
        targetPinyin = "Yī qún háizi zài wán.",
        targetTranslation = "Sekelompok anak sedang bermain.",
        correctAnswer = "Sekelompok anak sedang bermain.",
        audioToSpeak = "一群孩子在玩。",
        options = listOf(
            "Sekelompok anak sedang bermain.",
            "Arti kata ini sangat tunggal.",
            "Kelompok buah ini sangat segar.",
            "Rombongan anak muda itu sedang bermain basket."
        )
    ),

    Exercise(
        id = "u180_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 批 水果 很 新鲜。",
        targetPinyin = "Zhè pī shuǐguǒ hěn xīnxiān.",
        targetTranslation = "Kelompok buah ini sangat segar.",
        correctAnswer = "Kelompok buah ini sangat segar.",
        illustrationRes = 0,
        audioToSpeak = "这批水果很新鲜。",
        options = listOf(
            "Kelompok buah ini sangat segar.",
            "Saya membeli satu stel pakaian.",
            "Episode acara TV ini sangat seru.",
            "Satu set buku Mandarin ini seluruhnya ada tiga jilid."
        )
    ),

    Exercise(
        id = "u180_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekelompok anak sedang bermain.",
        targetHanzi = "一 群 孩子 在 玩。",
        targetPinyin = "Yī qún háizi zài wán.",
        wordChips = listOf("玩。:wán.", "一:Yī", "群:qún", "孩子:háizi", "在:zài"),
        correctAnswer = "一,群,孩子,在,玩。",
        illustrationRes = 0,
        audioToSpeak = "一群孩子在玩。"
    ),

    Exercise(
        id = "u180_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelompok buah ini sangat segar.",
        targetHanzi = "这 批 水果 很 新鲜。",
        targetPinyin = "Zhè pī shuǐguǒ hěn xīnxiān.",
        wordChips = listOf("这:Zhè", "批:pī", "水果:shuǐguǒ", "新鲜。:xīnxiān.", "很:hěn"),
        correctAnswer = "这,批,水果,很,新鲜。",
        audioToSpeak = "这批水果很新鲜。"
    )
)

val bab180Stage3Part2Exercises = listOf(
    Exercise(
        id = "u180_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伙",
        targetPinyin = "huǒ",
        targetTranslation = "kelompok, rombongan",
        correctAnswer = "kelompok, rombongan",
        audioToSpeak = "伙",
        pictureOptions = listOf(
            PictureOption("u180_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s3_p2_opt1_1", "kelompok, rombongan", "", R.drawable.art_log_question, true),
            PictureOption("u180_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u180_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u180_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "批",
        targetPinyin = "pī",
        targetTranslation = "kata bantu bilangan untuk g.",
        correctAnswer = "kata bantu bilangan untuk g.",
        audioToSpeak = "批",
        pictureOptions = listOf(
            PictureOption("u180_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s3_p2_opt2_1", "kata bantu bilangan untuk g.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u180_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "群",
        targetPinyin = "qún",
        targetTranslation = "kawanan",
        correctAnswer = "kawanan",
        audioToSpeak = "群",
        pictureOptions = listOf(
            PictureOption("u180_s3_p2_q3_pc1_opt1", "kawanan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u180_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s3_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u180_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s3_p2_m3_1", "群", "qún", "kawanan"),
            MatchPairItem("u180_s3_p2_m3_2", "伙", "huǒ", "kelompok, rombongan"),
            MatchPairItem("u180_s3_p2_m3_3", "批", "pī", "kata bantu bilangan untuk g.")
        )
    ),

    Exercise(
        id = "u180_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelompok, rombongan",
        sentenceWithBlank = "伙 (________)",
        targetHanzi = "伙",
        targetPinyin = "huǒ",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "伙"
    ),

    Exercise(
        id = "u180_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata bantu bilangan untuk g.",
        sentenceWithBlank = "批 (________)",
        targetHanzi = "批",
        targetPinyin = "pī",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "批"
    ),

    Exercise(
        id = "u180_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 伙 年轻人 正在 打 篮球。",
        targetPinyin = "Nà huǒ niánqīngrén zhèngzài dǎ lánqiú.",
        targetTranslation = "Rombongan anak muda itu sedang bermain basket.",
        correctAnswer = "Rombongan anak muda itu sedang bermain basket.",
        audioToSpeak = "那伙年轻人正在打篮球。",
        options = listOf(
            "Rombongan anak muda itu sedang bermain basket.",
            "Sekelompok anak sedang bermain.",
            "Kelompok buah ini sangat segar.",
            "Sekolah baru membeli sekumpulan komputer."
        )
    ),

    Exercise(
        id = "u180_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 新 买 了 一批 电脑。",
        targetPinyin = "Xuéxiào xīn mǎi le yīpī diànnǎo.",
        targetTranslation = "Sekolah baru membeli sekumpulan komputer.",
        correctAnswer = "Sekolah baru membeli sekumpulan komputer.",
        illustrationRes = 0,
        audioToSpeak = "学校新买了一批电脑。",
        options = listOf(
            "Sekolah baru membeli sekumpulan komputer.",
            "Episode acara TV ini sangat seru.",
            "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
            "Tadi malam saya menonton dua episode drama baru."
        )
    ),

    Exercise(
        id = "u180_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rombongan anak muda itu sedang bermain basket.",
        targetHanzi = "那 伙 年轻人 正在 打 篮球。",
        targetPinyin = "Nà huǒ niánqīngrén zhèngzài dǎ lánqiú.",
        wordChips = listOf("篮球。:lánqiú.", "年轻人:niánqīngrén", "伙:huǒ", "正在:zhèngzài", "打:dǎ", "那:Nà"),
        correctAnswer = "那,伙,年轻人,正在,打,篮球。",
        illustrationRes = 0,
        audioToSpeak = "那伙年轻人正在打篮球。"
    ),

    Exercise(
        id = "u180_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah baru membeli sekumpulan komputer.",
        targetHanzi = "学校 新 买 了 一批 电脑。",
        targetPinyin = "Xuéxiào xīn mǎi le yīpī diànnǎo.",
        wordChips = listOf("电脑。:diànnǎo.", "买:mǎi", "一批:yīpī", "了:le", "学校:Xuéxiào", "新:xīn"),
        correctAnswer = "学校,新,买,了,一批,电脑。",
        audioToSpeak = "学校新买了一批电脑。"
    )
)
