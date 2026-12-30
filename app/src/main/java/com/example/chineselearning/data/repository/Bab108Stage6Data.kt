package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab108Stage6Part1Exercises = listOf(
    Exercise(
        id = "u108_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我拿剪刀。",
        targetPinyin = "Qǐng bāng wǒ ná jiǎndāo.",
        targetTranslation = "Tolong ambilkan aku gunting.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("帮:bāng", "我:wǒ", "剪刀。:jiǎndāo.", "拿:ná", "请:Qǐng"),
        correctAnswer = "请,帮,我,拿,剪刀。",
        audioToSpeak = "请帮我拿剪刀。"
    ),
    Exercise(
        id = "u108_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水洒在桌上了。",
        targetPinyin = "Shuǐ sǎ zài zhuōshàng le.",
        targetTranslation = "Air tumpah di atas meja.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "了。:le.", "洒:sǎ", "水:Shuǐ", "桌上:zhuōshàng"),
        correctAnswer = "水,洒,在,桌上,了。",
        audioToSpeak = "水洒在桌上了。"
    ),
    Exercise(
        id = "u108_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我拿剪刀。",
        targetPinyin = "Qǐng bāng wǒ ná jiǎndāo.",
        targetTranslation = "Tolong ambilkan aku gunting.",
        sentenceWithBlank = "____ 帮 我 拿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "剪刀。:jiǎndāo.", "帮:bāng", "我:wǒ"),
        correctAnswer = "请,剪刀。",
        audioToSpeak = "请帮我拿剪刀。"
    ),
    Exercise(
        id = "u108_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水洒在桌上了。",
        targetPinyin = "Shuǐ sǎ zài zhuōshàng le.",
        targetTranslation = "Air tumpah di atas meja.",
        sentenceWithBlank = "____ 洒 在 桌上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "了。:le.", "在:zài", "洒:sǎ"),
        correctAnswer = "水,了。",
        audioToSpeak = "水洒在桌上了。"
    ),
    Exercise(
        id = "u108_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拆",
        targetPinyin = "chāi",
        targetTranslation = "Membongkar / membuka",
        correctAnswer = "Membongkar / membuka",
        audioToSpeak = "拆",
        pictureOptions = listOf(
            PictureOption("u108_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u108_s6_p1_opt1_1", "Membongkar / membuka", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u108_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u108_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u108_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剪刀",
        targetPinyin = "jiǎndāo",
        targetTranslation = "Gunting",
        correctAnswer = "Gunting",
        audioToSpeak = "剪刀",
        pictureOptions = listOf(
            PictureOption("u108_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u108_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u108_s6_p1_opt2_1", "Gunting", "", R.drawable.art_gram_future, true),
            PictureOption("u108_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u108_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洒",
        targetPinyin = "sǎ",
        targetTranslation = "Memercikkan / tumpah",
        correctAnswer = "Memercikkan / tumpah",
        audioToSpeak = "洒",
        pictureOptions = listOf(
            PictureOption("u108_s6_p1_q3_pc1_opt3", "Memercikkan / tumpah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u108_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u108_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s6_p1_m3_1", "拆", "chāi", "Membongkar / membuka"),
            MatchPairItem("u108_s6_p1_m3_2", "剪刀", "jiǎndāo", "Gunting"),
            MatchPairItem("u108_s6_p1_m3_3", "洒", "sǎ", "Memercikkan / tumpah")
        )
    ),

    Exercise(
        id = "u108_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membongkar / membuka",
        sentenceWithBlank = "拆 (________)",
        targetHanzi = "拆",
        targetPinyin = "chāi",
        correctAnswer = "chai",
        keyboardKeys = listOf("c", "h", "a", "i", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "拆"
    ),

    Exercise(
        id = "u108_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gunting",
        sentenceWithBlank = "剪刀 (________)",
        targetHanzi = "剪刀",
        targetPinyin = "jiǎndāo",
        correctAnswer = "jiandao",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "剪刀"
    ),

    Exercise(
        id = "u108_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 拿 剪刀。",
        targetPinyin = "Qǐng bāng wǒ ná jiǎndāo.",
        targetTranslation = "Tolong ambilkan aku gunting.",
        correctAnswer = "Tolong ambilkan aku gunting.",
        audioToSpeak = "请帮我拿剪刀。",
        options = listOf(
            "Tolong ambilkan aku gunting.",
            "Meskipun hujan, aku tetap pergi.",
            "Dalam bekerja harus berusaha menghindari kesalahan.",
            "Sekalipun sangat sulit, kami tidak akan menyerah."
        )
    ),

    Exercise(
        id = "u108_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "水 洒 在 桌上 了。",
        targetPinyin = "Shuǐ sǎ zài zhuōshàng le.",
        targetTranslation = "Air tumpah di atas meja.",
        correctAnswer = "Air tumpah di atas meja.",
        illustrationRes = 0,
        audioToSpeak = "水洒在桌上了。",
        options = listOf(
            "Air tumpah di atas meja.",
            "Tolong ambilkan aku gunting.",
            "Kakak membuka kotak menggunakan gunting.",
            "Hati-hati, jangan tumpahkan teh ke lantai."
        )
    ),

    Exercise(
        id = "u108_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong ambilkan aku gunting.",
        targetHanzi = "请 帮 我 拿 剪刀。",
        targetPinyin = "Qǐng bāng wǒ ná jiǎndāo.",
        wordChips = listOf("帮:bāng", "我:wǒ", "剪刀。:jiǎndāo.", "拿:ná", "请:Qǐng"),
        correctAnswer = "请,帮,我,拿,剪刀。",
        illustrationRes = 0,
        audioToSpeak = "请帮我拿剪刀。"
    ),

    Exercise(
        id = "u108_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air tumpah di atas meja.",
        targetHanzi = "水 洒 在 桌上 了。",
        targetPinyin = "Shuǐ sǎ zài zhuōshàng le.",
        wordChips = listOf("在:zài", "了。:le.", "洒:sǎ", "水:Shuǐ", "桌上:zhuōshàng"),
        correctAnswer = "水,洒,在,桌上,了。",
        audioToSpeak = "水洒在桌上了。"
    )
)

val bab108Stage6Part2Exercises = listOf(
    Exercise(
        id = "u108_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剪刀",
        targetPinyin = "jiǎndāo",
        targetTranslation = "Gunting",
        correctAnswer = "Gunting",
        audioToSpeak = "剪刀",
        pictureOptions = listOf(
            PictureOption("u108_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u108_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u108_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u108_s6_p2_opt1_1", "Gunting", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u108_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洒",
        targetPinyin = "sǎ",
        targetTranslation = "Memercikkan / tumpah",
        correctAnswer = "Memercikkan / tumpah",
        audioToSpeak = "洒",
        pictureOptions = listOf(
            PictureOption("u108_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u108_s6_p2_opt2_1", "Memercikkan / tumpah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u108_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u108_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u108_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拆",
        targetPinyin = "chāi",
        targetTranslation = "Membongkar / membuka",
        correctAnswer = "Membongkar / membuka",
        audioToSpeak = "拆",
        pictureOptions = listOf(
            PictureOption("u108_s6_p2_q3_pc1_opt1", "Membongkar / membuka", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u108_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u108_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u108_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u108_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s6_p2_m3_1", "拆", "chāi", "Membongkar / membuka"),
            MatchPairItem("u108_s6_p2_m3_2", "剪刀", "jiǎndāo", "Gunting"),
            MatchPairItem("u108_s6_p2_m3_3", "洒", "sǎ", "Memercikkan / tumpah")
        )
    ),

    Exercise(
        id = "u108_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gunting",
        sentenceWithBlank = "剪刀 (________)",
        targetHanzi = "剪刀",
        targetPinyin = "jiǎndāo",
        correctAnswer = "jiandao",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "o", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "剪刀"
    ),

    Exercise(
        id = "u108_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memercikkan / tumpah",
        sentenceWithBlank = "洒 (________)",
        targetHanzi = "洒",
        targetPinyin = "sǎ",
        correctAnswer = "sa",
        keyboardKeys = listOf("s", "a", "e", "i", "o", "u", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "洒"
    ),

    Exercise(
        id = "u108_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 用 剪刀 拆开 了 盒子。",
        targetPinyin = "Gēge yòng jiǎndāo chāikāi le hézi.",
        targetTranslation = "Kakak membuka kotak menggunakan gunting.",
        correctAnswer = "Kakak membuka kotak menggunakan gunting.",
        audioToSpeak = "哥哥用剪刀拆开了盒子。",
        options = listOf(
            "Kakak membuka kotak menggunakan gunting.",
            "Dalam bekerja harus berusaha menghindari kesalahan.",
            "Sekalipun sangat sulit, kami tidak akan menyerah.",
            "Aku punya sebuah impian."
        )
    ),

    Exercise(
        id = "u108_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小心， 别 把 茶 洒 地上。",
        targetPinyin = "Xiǎoxīn, bié bǎ chá sǎ dìshàng.",
        targetTranslation = "Hati-hati, jangan tumpahkan teh ke lantai.",
        correctAnswer = "Hati-hati, jangan tumpahkan teh ke lantai.",
        illustrationRes = 0,
        audioToSpeak = "小心，别把茶洒地上。",
        options = listOf(
            "Hati-hati, jangan tumpahkan teh ke lantai.",
            "Air tumpah di atas meja.",
            "Kakak membuka kotak menggunakan gunting.",
            "Di luar dingin sekali, aku kedinginan."
        )
    ),

    Exercise(
        id = "u108_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak membuka kotak menggunakan gunting.",
        targetHanzi = "哥哥 用 剪刀 拆开 了 盒子。",
        targetPinyin = "Gēge yòng jiǎndāo chāikāi le hézi.",
        wordChips = listOf("了:le", "剪刀:jiǎndāo", "用:yòng", "盒子。:hézi.", "哥哥:Gēge", "拆开:chāikāi"),
        correctAnswer = "哥哥,用,剪刀,拆开,了,盒子。",
        illustrationRes = 0,
        audioToSpeak = "哥哥用剪刀拆开了盒子。"
    ),

    Exercise(
        id = "u108_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati, jangan tumpahkan teh ke lantai.",
        targetHanzi = "小心， 别 把 茶 洒 地上。",
        targetPinyin = "Xiǎoxīn, bié bǎ chá sǎ dìshàng.",
        wordChips = listOf("把:bǎ", "小心，:Xiǎoxīn,", "洒:sǎ", "茶:chá", "地上。:dìshàng.", "别:bié"),
        correctAnswer = "小心，,别,把,茶,洒,地上。",
        audioToSpeak = "小心，别把茶洒地上。"
    )
)
