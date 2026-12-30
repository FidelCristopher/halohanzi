package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage3Part1Exercises = listOf(
    Exercise(
        id = "u80_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸在修自行车。",
        targetPinyin = "Bàba zài xiū zìxíngchē.",
        targetTranslation = "Ayah sedang memperbaiki sepeda.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爸爸:Bàba", "自行车。:zìxíngchē.", "修:xiū", "在:zài"),
        correctAnswer = "爸爸,在,修,自行车。",
        audioToSpeak = "爸爸在修自行车。"
    ),
    Exercise(
        id = "u80_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他会修理电脑。",
        targetPinyin = "Tā huì xiūlǐ diànnǎo.",
        targetTranslation = "Dia bisa memperbaiki komputer.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("修理:xiūlǐ", "他:Tā", "会:huì", "电脑。:diànnǎo."),
        correctAnswer = "他,会,修理,电脑。",
        audioToSpeak = "他会修理电脑。"
    ),
    Exercise(
        id = "u80_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸在修自行车。",
        targetPinyin = "Bàba zài xiū zìxíngchē.",
        targetTranslation = "Ayah sedang memperbaiki sepeda.",
        sentenceWithBlank = "____ 在 修 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "自行车。:zìxíngchē.", "修:xiū", "在:zài"),
        correctAnswer = "爸爸,自行车。",
        audioToSpeak = "爸爸在修自行车。"
    ),
    Exercise(
        id = "u80_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他会修理电脑。",
        targetPinyin = "Tā huì xiūlǐ diànnǎo.",
        targetTranslation = "Dia bisa memperbaiki komputer.",
        sentenceWithBlank = "____ 会 修理 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "电脑。:diànnǎo.", "修理:xiūlǐ", "会:huì"),
        correctAnswer = "他,电脑。",
        audioToSpeak = "他会修理电脑。"
    ),
    Exercise(
        id = "u80_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修",
        targetPinyin = "xiū",
        targetTranslation = "Memperbaiki / membangun",
        correctAnswer = "Memperbaiki / membangun",
        audioToSpeak = "修",
        pictureOptions = listOf(
            PictureOption("u80_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u80_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u80_s3_p1_opt1_1", "Memperbaiki / membangun", "", R.drawable.art_digi_internet, true),
            PictureOption("u80_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u80_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修理",
        targetPinyin = "xiūlǐ",
        targetTranslation = "Memperbaiki / servis",
        correctAnswer = "Memperbaiki / servis",
        audioToSpeak = "修理",
        pictureOptions = listOf(
            PictureOption("u80_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s3_p1_opt2_1", "Memperbaiki / servis", "", R.drawable.art_digi_internet, true),
            PictureOption("u80_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u80_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u80_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能否",
        targetPinyin = "néng fǒu",
        targetTranslation = "Apakah bisa / dapatkah",
        correctAnswer = "Apakah bisa / dapatkah",
        audioToSpeak = "能否",
        pictureOptions = listOf(
            PictureOption("u80_s3_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u80_s3_p1_q3_pc1_opt2", "Apakah bisa / dapatkah", "", R.drawable.art_digi_internet, true),
            PictureOption("u80_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s3_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u80_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s3_p1_m3_1", "修", "xiū", "Memperbaiki / membangun"),
            MatchPairItem("u80_s3_p1_m3_2", "修理", "xiūlǐ", "Memperbaiki / servis"),
            MatchPairItem("u80_s3_p1_m3_3", "能否", "néng fǒu", "Apakah bisa / dapatkah")
        )
    ),

    Exercise(
        id = "u80_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbaiki / membangun",
        sentenceWithBlank = "修 (________)",
        targetHanzi = "修",
        targetPinyin = "xiū",
        correctAnswer = "xiu",
        keyboardKeys = listOf("x", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "修"
    ),

    Exercise(
        id = "u80_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbaiki / servis",
        sentenceWithBlank = "修理 (________)",
        targetHanzi = "修理",
        targetPinyin = "xiūlǐ",
        correctAnswer = "xiuli",
        keyboardKeys = listOf("x", "i", "u", "l", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "修理"
    ),

    Exercise(
        id = "u80_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 在 修 自行车。",
        targetPinyin = "Bàba zài xiū zìxíngchē.",
        targetTranslation = "Ayah sedang memperbaiki sepeda.",
        correctAnswer = "Ayah sedang memperbaiki sepeda.",
        audioToSpeak = "爸爸在修自行车。",
        options = listOf(
            "Ayah sedang memperbaiki sepeda.",
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
            "Dia bisa memperbaiki komputer.",
            "Permisi, apakah besok mobil ini bisa selesai diperbaiki?"
        )
    ),

    Exercise(
        id = "u80_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 会 修理 电脑。",
        targetPinyin = "Tā huì xiūlǐ diànnǎo.",
        targetTranslation = "Dia bisa memperbaiki komputer.",
        correctAnswer = "Dia bisa memperbaiki komputer.",
        illustrationRes = 0,
        audioToSpeak = "他会修理电脑。",
        options = listOf(
            "Dia bisa memperbaiki komputer.",
            "Udara di atas gunung sangat segar.",
            "Polusi di sini sangat parah.",
            "Tolong jangan marah padanya."
        )
    ),

    Exercise(
        id = "u80_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah sedang memperbaiki sepeda.",
        targetHanzi = "爸爸 在 修 自行车。",
        targetPinyin = "Bàba zài xiū zìxíngchē.",
        wordChips = listOf("爸爸:Bàba", "自行车。:zìxíngchē.", "修:xiū", "在:zài"),
        correctAnswer = "爸爸,在,修,自行车。",
        illustrationRes = 0,
        audioToSpeak = "爸爸在修自行车。"
    ),

    Exercise(
        id = "u80_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bisa memperbaiki komputer.",
        targetHanzi = "他 会 修理 电脑。",
        targetPinyin = "Tā huì xiūlǐ diànnǎo.",
        wordChips = listOf("修理:xiūlǐ", "他:Tā", "会:huì", "电脑。:diànnǎo."),
        correctAnswer = "他,会,修理,电脑。",
        audioToSpeak = "他会修理电脑。"
    )
)

val bab80Stage3Part2Exercises = listOf(
    Exercise(
        id = "u80_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修理",
        targetPinyin = "xiūlǐ",
        targetTranslation = "Memperbaiki / servis",
        correctAnswer = "Memperbaiki / servis",
        audioToSpeak = "修理",
        pictureOptions = listOf(
            PictureOption("u80_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u80_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u80_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u80_s3_p2_opt1_1", "Memperbaiki / servis", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u80_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "能否",
        targetPinyin = "néng fǒu",
        targetTranslation = "Apakah bisa / dapatkah",
        correctAnswer = "Apakah bisa / dapatkah",
        audioToSpeak = "能否",
        pictureOptions = listOf(
            PictureOption("u80_s3_p2_opt2_1", "Apakah bisa / dapatkah", "", R.drawable.art_digi_internet, true),
            PictureOption("u80_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u80_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "修",
        targetPinyin = "xiū",
        targetTranslation = "Memperbaiki / membangun",
        correctAnswer = "Memperbaiki / membangun",
        audioToSpeak = "修",
        pictureOptions = listOf(
            PictureOption("u80_s3_p2_q3_pc1_opt3", "Memperbaiki / membangun", "", R.drawable.art_digi_internet, true),
            PictureOption("u80_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u80_s3_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u80_s3_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u80_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s3_p2_m3_1", "修", "xiū", "Memperbaiki / membangun"),
            MatchPairItem("u80_s3_p2_m3_2", "修理", "xiūlǐ", "Memperbaiki / servis"),
            MatchPairItem("u80_s3_p2_m3_3", "能否", "néng fǒu", "Apakah bisa / dapatkah")
        )
    ),

    Exercise(
        id = "u80_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memperbaiki / servis",
        sentenceWithBlank = "修理 (________)",
        targetHanzi = "修理",
        targetPinyin = "xiūlǐ",
        correctAnswer = "xiuli",
        keyboardKeys = listOf("x", "i", "u", "l", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "修理"
    ),

    Exercise(
        id = "u80_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Apakah bisa / dapatkah",
        sentenceWithBlank = "能否 (________)",
        targetHanzi = "能否",
        targetPinyin = "néng fǒu",
        correctAnswer = "nengfou",
        keyboardKeys = listOf("n", "e", "g", "f", "o", "u", "a", "i", "h", "s", "t", "l"),
        audioToSpeak = "能否"
    ),

    Exercise(
        id = "u80_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 明天 能否 修好 这辆 车？",
        targetPinyin = "Qǐngwèn míngtiān néngfǒu xiūhǎo zhèliàng chē?",
        targetTranslation = "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
        correctAnswer = "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
        audioToSpeak = "请问明天能否修好这辆车？",
        options = listOf(
            "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
            "Ayah sedang memperbaiki sepeda.",
            "Dia bisa memperbaiki komputer.",
            "Di depan sedang dibangun sebuah jalan baru."
        )
    ),

    Exercise(
        id = "u80_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 正在 修 一条 新 路。",
        targetPinyin = "Qiánmiàn zhèngzài xiū yìtiáo xīn lù.",
        targetTranslation = "Di depan sedang dibangun sebuah jalan baru.",
        correctAnswer = "Di depan sedang dibangun sebuah jalan baru.",
        illustrationRes = 0,
        audioToSpeak = "前面正在修一条新路。",
        options = listOf(
            "Di depan sedang dibangun sebuah jalan baru.",
            "Polusi di sini sangat parah.",
            "Tolong jangan marah padanya.",
            "Kita harus mengurangi polusi udara."
        )
    ),

    Exercise(
        id = "u80_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, apakah besok mobil ini bisa selesai diperbaiki?",
        targetHanzi = "请问 明天 能否 修好 这辆 车？",
        targetPinyin = "Qǐngwèn míngtiān néngfǒu xiūhǎo zhèliàng chē?",
        wordChips = listOf("能否:néngfǒu", "车？:chē?", "这辆:zhèliàng", "明天:míngtiān", "修好:xiūhǎo", "请问:Qǐngwèn"),
        correctAnswer = "请问,明天,能否,修好,这辆,车？",
        illustrationRes = 0,
        audioToSpeak = "请问明天能否修好这辆车？"
    ),

    Exercise(
        id = "u80_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan sedang dibangun sebuah jalan baru.",
        targetHanzi = "前面 正在 修 一条 新 路。",
        targetPinyin = "Qiánmiàn zhèngzài xiū yìtiáo xīn lù.",
        wordChips = listOf("一条:yìtiáo", "路。:lù.", "新:xīn", "修:xiū", "正在:zhèngzài", "前面:Qiánmiàn"),
        correctAnswer = "前面,正在,修,一条,新,路。",
        audioToSpeak = "前面正在修一条新路。"
    )
)
