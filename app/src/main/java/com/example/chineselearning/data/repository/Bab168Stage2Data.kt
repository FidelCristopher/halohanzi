package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage2Part1Exercises = listOf(
    Exercise(
        id = "u168_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "快打电话报警！",
        targetPinyin = "Kuài dǎ diànhuà bàojǐng!",
        targetTranslation = "Cepat telepon untuk melapor ke polisi!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电话:diànhuà", "快:Kuài", "报警！:bàojǐng!", "打:dǎ"),
        correctAnswer = "快,打,电话,报警！",
        audioToSpeak = "快打电话报警！"
    ),
    Exercise(
        id = "u168_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面有一个派出所。",
        targetPinyin = "Qiánmiàn yǒu yígè pàichūsuǒ.",
        targetTranslation = "Di depan ada sebuah kantor polisi.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "一个:yígè", "前面:Qiánmiàn", "派出所。:pàichūsuǒ."),
        correctAnswer = "前面,有,一个,派出所。",
        audioToSpeak = "前面有一个派出所。"
    ),
    Exercise(
        id = "u168_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "快打电话报警！",
        targetPinyin = "Kuài dǎ diànhuà bàojǐng!",
        targetTranslation = "Cepat telepon untuk melapor ke polisi!",
        sentenceWithBlank = "____ 打 电话 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("快:Kuài", "报警！:bàojǐng!", "电话:diànhuà", "打:dǎ"),
        correctAnswer = "快,报警！",
        audioToSpeak = "快打电话报警！"
    ),
    Exercise(
        id = "u168_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面有一个派出所。",
        targetPinyin = "Qiánmiàn yǒu yígè pàichūsuǒ.",
        targetTranslation = "Di depan ada sebuah kantor polisi.",
        sentenceWithBlank = "____ 有 一个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "派出所。:pàichūsuǒ.", "有:yǒu", "一个:yígè"),
        correctAnswer = "前面,派出所。",
        audioToSpeak = "前面有一个派出所。"
    ),
    Exercise(
        id = "u168_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法院",
        targetPinyin = "fǎyuàn",
        targetTranslation = "Pengadilan",
        correctAnswer = "Pengadilan",
        audioToSpeak = "法院",
        pictureOptions = listOf(
            PictureOption("u168_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u168_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u168_s2_p1_opt1_1", "Pengadilan", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u168_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "派出所",
        targetPinyin = "pàichūsuǒ",
        targetTranslation = "Kantor polisi setempat",
        correctAnswer = "Kantor polisi setempat",
        audioToSpeak = "派出所",
        pictureOptions = listOf(
            PictureOption("u168_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u168_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u168_s2_p1_opt2_1", "Kantor polisi setempat", "", R.drawable.art_work_office, true),
            PictureOption("u168_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u168_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报警",
        targetPinyin = "bàojǐng",
        targetTranslation = "Melapor ke polisi",
        correctAnswer = "Melapor ke polisi",
        audioToSpeak = "报警",
        pictureOptions = listOf(
            PictureOption("u168_s2_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u168_s2_p1_q3_pc1_opt1", "Melapor ke polisi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u168_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u168_s2_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u168_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s2_p1_m3_1", "法院", "fǎyuàn", "Pengadilan"),
            MatchPairItem("u168_s2_p1_m3_2", "派出所", "pàichūsuǒ", "Kantor polisi setempat"),
            MatchPairItem("u168_s2_p1_m3_3", "报警", "bàojǐng", "Melapor ke polisi")
        )
    ),

    Exercise(
        id = "u168_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengadilan",
        sentenceWithBlank = "法院 (________)",
        targetHanzi = "法院",
        targetPinyin = "fǎyuàn",
        correctAnswer = "fayuan",
        keyboardKeys = listOf("f", "a", "y", "u", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "法院"
    ),

    Exercise(
        id = "u168_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kantor polisi setempat",
        sentenceWithBlank = "派出所 (________)",
        targetHanzi = "派出所",
        targetPinyin = "pàichūsuǒ",
        correctAnswer = "paichusuo",
        keyboardKeys = listOf("p", "a", "i", "c", "h", "u", "s", "o", "e", "n", "g", "t"),
        audioToSpeak = "派出所"
    ),

    Exercise(
        id = "u168_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 打 电话 报警！",
        targetPinyin = "Kuài dǎ diànhuà bàojǐng!",
        targetTranslation = "Cepat telepon untuk melapor ke polisi!",
        correctAnswer = "Cepat telepon untuk melapor ke polisi!",
        audioToSpeak = "快打电话报警！",
        options = listOf(
            "Cepat telepon untuk melapor ke polisi!",
            "Ayah bekerja di pengadilan ini.",
            "Jika ponsel hilang bisa melapor ke polisi.",
            "Ini sangat adil."
        )
    ),

    Exercise(
        id = "u168_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 有 一个 派出所。",
        targetPinyin = "Qiánmiàn yǒu yígè pàichūsuǒ.",
        targetTranslation = "Di depan ada sebuah kantor polisi.",
        correctAnswer = "Di depan ada sebuah kantor polisi.",
        illustrationRes = 0,
        audioToSpeak = "前面有一个派出所。",
        options = listOf(
            "Di depan ada sebuah kantor polisi.",
            "Setiap orang memiliki hak.",
            "Saya tidak memiliki wewenang memutuskan hal ini.",
            "Guru sangat adil terhadap setiap siswa."
        )
    ),

    Exercise(
        id = "u168_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cepat telepon untuk melapor ke polisi!",
        targetHanzi = "快 打 电话 报警！",
        targetPinyin = "Kuài dǎ diànhuà bàojǐng!",
        wordChips = listOf("电话:diànhuà", "快:Kuài", "报警！:bàojǐng!", "打:dǎ"),
        correctAnswer = "快,打,电话,报警！",
        illustrationRes = 0,
        audioToSpeak = "快打电话报警！"
    ),

    Exercise(
        id = "u168_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan ada sebuah kantor polisi.",
        targetHanzi = "前面 有 一个 派出所。",
        targetPinyin = "Qiánmiàn yǒu yígè pàichūsuǒ.",
        wordChips = listOf("有:yǒu", "一个:yígè", "前面:Qiánmiàn", "派出所。:pàichūsuǒ."),
        correctAnswer = "前面,有,一个,派出所。",
        audioToSpeak = "前面有一个派出所。"
    )
)

val bab168Stage2Part2Exercises = listOf(
    Exercise(
        id = "u168_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "派出所",
        targetPinyin = "pàichūsuǒ",
        targetTranslation = "Kantor polisi setempat",
        correctAnswer = "Kantor polisi setempat",
        audioToSpeak = "派出所",
        pictureOptions = listOf(
            PictureOption("u168_s2_p2_opt1_1", "Kantor polisi setempat", "", R.drawable.art_work_office, true),
            PictureOption("u168_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u168_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u168_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报警",
        targetPinyin = "bàojǐng",
        targetTranslation = "Melapor ke polisi",
        correctAnswer = "Melapor ke polisi",
        audioToSpeak = "报警",
        pictureOptions = listOf(
            PictureOption("u168_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u168_s2_p2_opt2_1", "Melapor ke polisi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u168_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u168_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u168_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法院",
        targetPinyin = "fǎyuàn",
        targetTranslation = "Pengadilan",
        correctAnswer = "Pengadilan",
        audioToSpeak = "法院",
        pictureOptions = listOf(
            PictureOption("u168_s2_p2_q3_pc1_opt1", "Pengadilan", "", R.drawable.art_edu_school, true),
            PictureOption("u168_s2_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u168_s2_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s2_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u168_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s2_p2_m3_1", "法院", "fǎyuàn", "Pengadilan"),
            MatchPairItem("u168_s2_p2_m3_2", "派出所", "pàichūsuǒ", "Kantor polisi setempat"),
            MatchPairItem("u168_s2_p2_m3_3", "报警", "bàojǐng", "Melapor ke polisi")
        )
    ),

    Exercise(
        id = "u168_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kantor polisi setempat",
        sentenceWithBlank = "派出所 (________)",
        targetHanzi = "派出所",
        targetPinyin = "pàichūsuǒ",
        correctAnswer = "paichusuo",
        keyboardKeys = listOf("p", "a", "i", "c", "h", "u", "s", "o", "e", "n", "g", "t"),
        audioToSpeak = "派出所"
    ),

    Exercise(
        id = "u168_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melapor ke polisi",
        sentenceWithBlank = "报警 (________)",
        targetHanzi = "报警",
        targetPinyin = "bàojǐng",
        correctAnswer = "baojing",
        keyboardKeys = listOf("b", "a", "o", "j", "i", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "报警"
    ),

    Exercise(
        id = "u168_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 在 这家 法院 工作。",
        targetPinyin = "Bàba zài zhèjiā fǎyuàn gōngzuò.",
        targetTranslation = "Ayah bekerja di pengadilan ini.",
        correctAnswer = "Ayah bekerja di pengadilan ini.",
        audioToSpeak = "爸爸在这家法院工作。",
        options = listOf(
            "Ayah bekerja di pengadilan ini.",
            "Jika ponsel hilang bisa melapor ke polisi.",
            "Ini sangat adil.",
            "Setiap orang memiliki hak."
        )
    ),

    Exercise(
        id = "u168_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手机 丢 了 可以 去 报警。",
        targetPinyin = "Shǒujī diū le kěyǐ qù bàojǐng.",
        targetTranslation = "Jika ponsel hilang bisa melapor ke polisi.",
        correctAnswer = "Jika ponsel hilang bisa melapor ke polisi.",
        illustrationRes = 0,
        audioToSpeak = "手机丢了可以去报警。",
        options = listOf(
            "Jika ponsel hilang bisa melapor ke polisi.",
            "Saya tidak memiliki wewenang memutuskan hal ini.",
            "Guru sangat adil terhadap setiap siswa.",
            "Hidupnya sangat teratur."
        )
    ),

    Exercise(
        id = "u168_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah bekerja di pengadilan ini.",
        targetHanzi = "爸爸 在 这家 法院 工作。",
        targetPinyin = "Bàba zài zhèjiā fǎyuàn gōngzuò.",
        wordChips = listOf("在:zài", "爸爸:Bàba", "这家:zhèjiā", "法院:fǎyuàn", "工作。:gōngzuò."),
        correctAnswer = "爸爸,在,这家,法院,工作。",
        illustrationRes = 0,
        audioToSpeak = "爸爸在这家法院工作。"
    ),

    Exercise(
        id = "u168_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ponsel hilang bisa melapor ke polisi.",
        targetHanzi = "手机 丢 了 可以 去 报警。",
        targetPinyin = "Shǒujī diū le kěyǐ qù bàojǐng.",
        wordChips = listOf("了:le", "报警。:bàojǐng.", "手机:Shǒujī", "丢:diū", "去:qù", "可以:kěyǐ"),
        correctAnswer = "手机,丢,了,可以,去,报警。",
        audioToSpeak = "手机丢了可以去报警。"
    )
)
