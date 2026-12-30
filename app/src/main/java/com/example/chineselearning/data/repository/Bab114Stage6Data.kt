package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage6Part1Exercises = listOf(
    Exercise(
        id = "u114_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师奖励了我。",
        targetPinyin = "Lǎoshī jiǎnglì le wǒ.",
        targetTranslation = "Guru memberiku penghargaan.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "老师:Lǎoshī", "奖励:jiǎnglì", "我。:wǒ."),
        correctAnswer = "老师,奖励,了,我。",
        audioToSpeak = "老师奖励了我。"
    ),
    Exercise(
        id = "u114_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他正在打鼓。",
        targetPinyin = "Tā zhèngzài dǎ gǔ.",
        targetTranslation = "Dia sedang menabuh genderang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("鼓。:gǔ.", "他:Tā", "打:dǎ", "正在:zhèngzài"),
        correctAnswer = "他,正在,打,鼓。",
        audioToSpeak = "他正在打鼓。"
    ),
    Exercise(
        id = "u114_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师奖励了我。",
        targetPinyin = "Lǎoshī jiǎnglì le wǒ.",
        targetTranslation = "Guru memberiku penghargaan.",
        sentenceWithBlank = "____ 奖励 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "我。:wǒ.", "了:le", "奖励:jiǎnglì"),
        correctAnswer = "老师,我。",
        audioToSpeak = "老师奖励了我。"
    ),
    Exercise(
        id = "u114_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他正在打鼓。",
        targetPinyin = "Tā zhèngzài dǎ gǔ.",
        targetTranslation = "Dia sedang menabuh genderang.",
        sentenceWithBlank = "____ 正在 打 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "鼓。:gǔ.", "打:dǎ", "正在:zhèngzài"),
        correctAnswer = "他,鼓。",
        audioToSpeak = "他正在打鼓。"
    ),
    Exercise(
        id = "u114_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖励",
        targetPinyin = "jiǎnglì",
        targetTranslation = "Memberi penghargaan",
        correctAnswer = "Memberi penghargaan",
        audioToSpeak = "奖励",
        pictureOptions = listOf(
            PictureOption("u114_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u114_s6_p1_opt1_1", "Memberi penghargaan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u114_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u114_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主持",
        targetPinyin = "zhǔchí",
        targetTranslation = "Memandu acara / memimpin",
        correctAnswer = "Memandu acara / memimpin",
        audioToSpeak = "主持",
        pictureOptions = listOf(
            PictureOption("u114_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u114_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u114_s6_p1_opt2_1", "Memandu acara / memimpin", "", R.drawable.art_action_sleep, true),
            PictureOption("u114_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u114_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓",
        targetPinyin = "gǔ",
        targetTranslation = "Genderang / mendorong",
        correctAnswer = "Genderang / mendorong",
        audioToSpeak = "鼓",
        pictureOptions = listOf(
            PictureOption("u114_s6_p1_q3_pc1_opt3", "Genderang / mendorong", "", R.drawable.art_trans_go, true),
            PictureOption("u114_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u114_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u114_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s6_p1_m3_1", "奖励", "jiǎnglì", "Memberi penghargaan"),
            MatchPairItem("u114_s6_p1_m3_2", "主持", "zhǔchí", "Memandu acara / memimpin"),
            MatchPairItem("u114_s6_p1_m3_3", "鼓", "gǔ", "Genderang / mendorong")
        )
    ),

    Exercise(
        id = "u114_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberi penghargaan",
        sentenceWithBlank = "奖励 (________)",
        targetHanzi = "奖励",
        targetPinyin = "jiǎnglì",
        correctAnswer = "jiangli",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "奖励"
    ),

    Exercise(
        id = "u114_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memandu acara / memimpin",
        sentenceWithBlank = "主持 (________)",
        targetHanzi = "主持",
        targetPinyin = "zhǔchí",
        correctAnswer = "zhuchi",
        keyboardKeys = listOf("z", "h", "u", "c", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主持"
    ),

    Exercise(
        id = "u114_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 奖励 了 我。",
        targetPinyin = "Lǎoshī jiǎnglì le wǒ.",
        targetTranslation = "Guru memberiku penghargaan.",
        correctAnswer = "Guru memberiku penghargaan.",
        audioToSpeak = "老师奖励了我。",
        options = listOf(
            "Guru memberiku penghargaan.",
            "Kami saling bergantung satu sama lain.",
            "Dia masuk universitas dengan mengandalkan kerja keras.",
            "Orang tua adalah sandaran kita selamanya."
        )
    ),

    Exercise(
        id = "u114_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 正在 打 鼓。",
        targetPinyin = "Tā zhèngzài dǎ gǔ.",
        targetTranslation = "Dia sedang menabuh genderang.",
        correctAnswer = "Dia sedang menabuh genderang.",
        illustrationRes = 0,
        audioToSpeak = "他正在打鼓。",
        options = listOf(
            "Dia sedang menabuh genderang.",
            "Guru memberiku penghargaan.",
            "Acara malam hari ini dipandu oleh kakak perempuan.",
            "Karena nilai bagus, ayah menghadiahi aku buku."
        )
    ),

    Exercise(
        id = "u114_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberiku penghargaan.",
        targetHanzi = "老师 奖励 了 我。",
        targetPinyin = "Lǎoshī jiǎnglì le wǒ.",
        wordChips = listOf("了:le", "老师:Lǎoshī", "奖励:jiǎnglì", "我。:wǒ."),
        correctAnswer = "老师,奖励,了,我。",
        illustrationRes = 0,
        audioToSpeak = "老师奖励了我。"
    ),

    Exercise(
        id = "u114_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang menabuh genderang.",
        targetHanzi = "他 正在 打 鼓。",
        targetPinyin = "Tā zhèngzài dǎ gǔ.",
        wordChips = listOf("鼓。:gǔ.", "他:Tā", "打:dǎ", "正在:zhèngzài"),
        correctAnswer = "他,正在,打,鼓。",
        audioToSpeak = "他正在打鼓。"
    )
)

val bab114Stage6Part2Exercises = listOf(
    Exercise(
        id = "u114_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主持",
        targetPinyin = "zhǔchí",
        targetTranslation = "Memandu acara / memimpin",
        correctAnswer = "Memandu acara / memimpin",
        audioToSpeak = "主持",
        pictureOptions = listOf(
            PictureOption("u114_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u114_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u114_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u114_s6_p2_opt1_1", "Memandu acara / memimpin", "", R.drawable.art_action_sleep, true)
        )
    ),

    Exercise(
        id = "u114_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓",
        targetPinyin = "gǔ",
        targetTranslation = "Genderang / mendorong",
        correctAnswer = "Genderang / mendorong",
        audioToSpeak = "鼓",
        pictureOptions = listOf(
            PictureOption("u114_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u114_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u114_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u114_s6_p2_opt2_1", "Genderang / mendorong", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u114_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖励",
        targetPinyin = "jiǎnglì",
        targetTranslation = "Memberi penghargaan",
        correctAnswer = "Memberi penghargaan",
        audioToSpeak = "奖励",
        pictureOptions = listOf(
            PictureOption("u114_s6_p2_q3_pc1_opt2", "Memberi penghargaan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u114_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u114_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u114_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s6_p2_m3_1", "奖励", "jiǎnglì", "Memberi penghargaan"),
            MatchPairItem("u114_s6_p2_m3_2", "主持", "zhǔchí", "Memandu acara / memimpin"),
            MatchPairItem("u114_s6_p2_m3_3", "鼓", "gǔ", "Genderang / mendorong")
        )
    ),

    Exercise(
        id = "u114_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memandu acara / memimpin",
        sentenceWithBlank = "主持 (________)",
        targetHanzi = "主持",
        targetPinyin = "zhǔchí",
        correctAnswer = "zhuchi",
        keyboardKeys = listOf("z", "h", "u", "c", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "主持"
    ),

    Exercise(
        id = "u114_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Genderang / mendorong",
        sentenceWithBlank = "鼓 (________)",
        targetHanzi = "鼓",
        targetPinyin = "gǔ",
        correctAnswer = "gu",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "鼓"
    ),

    Exercise(
        id = "u114_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 晚会 由 姐姐 来 主持。",
        targetPinyin = "Jīntiān wǎnhuì yóu jiějie lái zhǔchí.",
        targetTranslation = "Acara malam hari ini dipandu oleh kakak perempuan.",
        correctAnswer = "Acara malam hari ini dipandu oleh kakak perempuan.",
        audioToSpeak = "今天晚会由姐姐来主持。",
        options = listOf(
            "Acara malam hari ini dipandu oleh kakak perempuan.",
            "Dia masuk universitas dengan mengandalkan kerja keras.",
            "Orang tua adalah sandaran kita selamanya.",
            "Apakah perkataan ini ada dasarnya?"
        )
    ),

    Exercise(
        id = "u114_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考得 好， 爸爸 奖励 我 书。",
        targetPinyin = "Kǎode hǎo, bàba jiǎnglì wǒ shū.",
        targetTranslation = "Karena nilai bagus, ayah menghadiahi aku buku.",
        correctAnswer = "Karena nilai bagus, ayah menghadiahi aku buku.",
        illustrationRes = 0,
        audioToSpeak = "考得好，爸爸奖励我书。",
        options = listOf(
            "Karena nilai bagus, ayah menghadiahi aku buku.",
            "Dia sedang menabuh genderang.",
            "Acara malam hari ini dipandu oleh kakak perempuan.",
            "Toko sudah tutup."
        )
    ),

    Exercise(
        id = "u114_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Acara malam hari ini dipandu oleh kakak perempuan.",
        targetHanzi = "今天 晚会 由 姐姐 来 主持。",
        targetPinyin = "Jīntiān wǎnhuì yóu jiějie lái zhǔchí.",
        wordChips = listOf("由:yóu", "主持。:zhǔchí.", "来:lái", "姐姐:jiějie", "晚会:wǎnhuì", "今天:Jīntiān"),
        correctAnswer = "今天,晚会,由,姐姐,来,主持。",
        illustrationRes = 0,
        audioToSpeak = "今天晚会由姐姐来主持。"
    ),

    Exercise(
        id = "u114_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena nilai bagus, ayah menghadiahi aku buku.",
        targetHanzi = "考得 好， 爸爸 奖励 我 书。",
        targetPinyin = "Kǎode hǎo, bàba jiǎnglì wǒ shū.",
        wordChips = listOf("爸爸:bàba", "书。:shū.", "奖励:jiǎnglì", "我:wǒ", "考得:Kǎode", "好，:hǎo,"),
        correctAnswer = "考得,好，,爸爸,奖励,我,书。",
        audioToSpeak = "考得好，爸爸奖励我书。"
    )
)
