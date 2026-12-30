package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage4Part1Exercises = listOf(
    Exercise(
        id = "u194_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "接到陌生电话要小心骗子",
        targetPinyin = "Jiēdào mòshēng diànhuà yào xiǎoxīn piànzi",
        targetTranslation = "Menerima telepon asing harus waspada penipu.",
        dialogueSpeakerText = "朋友之间不应该互相欺骗",
        dialogueSpeakerPinyin = "Péngyou zhījiān bù yīnggāi hùxiāng qīpiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "骗子:piànzi", "小心:xiǎoxīn", "陌生:mòshēng", "电话:diànhuà", "接到:Jiēdào"),
        correctAnswer = "接到,陌生,电话,要,小心,骗子",
        audioToSpeak = "接到陌生电话要小心骗子"
    ),
    Exercise(
        id = "u194_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "朋友之间不应该互相欺骗",
        targetPinyin = "Péngyou zhījiān bù yīnggāi hùxiāng qīpiàn",
        targetTranslation = "Antarteman tidak seharusnya saling menipu.",
        dialogueSpeakerText = "接到陌生电话要小心骗子",
        dialogueSpeakerPinyin = "Jiēdào mòshēng diànhuà yào xiǎoxīn piànzi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不:bù", "互相:hùxiāng", "朋友:Péngyou", "应该:yīnggāi", "欺骗:qīpiàn", "之间:zhījiān"),
        correctAnswer = "朋友,之间,不,应该,互相,欺骗",
        audioToSpeak = "朋友之间不应该互相欺骗"
    ),
    Exercise(
        id = "u194_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "接到陌生电话要小心骗子",
        targetPinyin = "Jiēdào mòshēng diànhuà yào xiǎoxīn piànzi",
        targetTranslation = "Menerima telepon asing harus waspada penipu.",
        sentenceWithBlank = "____ 陌生 电话 要 小心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("接到:Jiēdào", "骗子:piànzi", "要:yào", "小心:xiǎoxīn"),
        correctAnswer = "接到,骗子",
        audioToSpeak = "接到陌生电话要小心骗子"
    ),
    Exercise(
        id = "u194_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "朋友之间不应该互相欺骗",
        targetPinyin = "Péngyou zhījiān bù yīnggāi hùxiāng qīpiàn",
        targetTranslation = "Antarteman tidak seharusnya saling menipu.",
        sentenceWithBlank = "____ 之间 不 应该 互相 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("朋友:Péngyou", "欺骗:qīpiàn", "不:bù", "互相:hùxiāng"),
        correctAnswer = "朋友,欺骗",
        audioToSpeak = "朋友之间不应该互相欺骗"
    ),
    Exercise(
        id = "u194_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骗子",
        targetPinyin = "piànzi",
        targetTranslation = "penipu",
        correctAnswer = "penipu",
        audioToSpeak = "骗子",
        pictureOptions = listOf(
            PictureOption("u194_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u194_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u194_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u194_s4_p1_opt1_1", "penipu", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u194_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欺骗",
        targetPinyin = "qīpiàn",
        targetTranslation = "menipu / membohongi",
        correctAnswer = "menipu / membohongi",
        audioToSpeak = "欺骗",
        pictureOptions = listOf(
            PictureOption("u194_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u194_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u194_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u194_s4_p1_opt2_1", "menipu / membohongi", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u194_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依旧",
        targetPinyin = "yījiù",
        targetTranslation = "tetap seperti dulu",
        correctAnswer = "tetap seperti dulu",
        audioToSpeak = "依旧",
        pictureOptions = listOf(
            PictureOption("u194_s4_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u194_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u194_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u194_s4_p1_q3_pc1_opt4", "tetap seperti dulu", "", R.drawable.art_log_question, true)
        )
    ),
    Exercise(
        id = "u194_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s4_p1_m3_1", "骗子", "piànzi", "penipu"),
            MatchPairItem("u194_s4_p1_m3_2", "欺骗", "qīpiàn", "menipu / membohongi"),
            MatchPairItem("u194_s4_p1_m3_3", "依旧", "yījiù", "tetap seperti dulu")
        )
    ),

    Exercise(
        id = "u194_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penipu",
        sentenceWithBlank = "骗子 (________)",
        targetHanzi = "骗子",
        targetPinyin = "piànzi",
        correctAnswer = "pianzi",
        keyboardKeys = listOf("p", "i", "a", "n", "z", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "骗子"
    ),

    Exercise(
        id = "u194_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menipu / membohongi",
        sentenceWithBlank = "欺骗 (________)",
        targetHanzi = "欺骗",
        targetPinyin = "qīpiàn",
        correctAnswer = "qipian",
        keyboardKeys = listOf("q", "i", "p", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "欺骗"
    ),

    Exercise(
        id = "u194_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "接到 陌生 电话 要 小心 骗子",
        targetPinyin = "Jiēdào mòshēng diànhuà yào xiǎoxīn piànzi",
        targetTranslation = "Menerima telepon asing harus waspada penipu.",
        correctAnswer = "Menerima telepon asing harus waspada penipu.",
        audioToSpeak = "接到陌生电话要小心骗子",
        options = listOf(
            "Menerima telepon asing harus waspada penipu.",
            "Naik pesawat tidak diizinkan membawa barang berbahaya.",
            "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
            "Bepergian wisata ingat membawa kartu identitas."
        )
    ),

    Exercise(
        id = "u194_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 之间 不 应该 互相 欺骗",
        targetPinyin = "Péngyou zhījiān bù yīnggāi hùxiāng qīpiàn",
        targetTranslation = "Antarteman tidak seharusnya saling menipu.",
        correctAnswer = "Antarteman tidak seharusnya saling menipu.",
        illustrationRes = 0,
        audioToSpeak = "朋友之间不应该互相欺骗",
        options = listOf(
            "Antarteman tidak seharusnya saling menipu.",
            "Apa pun yang terjadi persahabatan kita tetap sama.",
            "Kakak sebelum pensiun adalah seorang prajurit unggul.",
            "Di stasiun MRT khusus dipasang jalur tunanetra."
        )
    ),

    Exercise(
        id = "u194_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menerima telepon asing harus waspada penipu.",
        targetHanzi = "接到 陌生 电话 要 小心 骗子",
        targetPinyin = "Jiēdào mòshēng diànhuà yào xiǎoxīn piànzi",
        wordChips = listOf("要:yào", "骗子:piànzi", "小心:xiǎoxīn", "陌生:mòshēng", "电话:diànhuà", "接到:Jiēdào"),
        correctAnswer = "接到,陌生,电话,要,小心,骗子",
        illustrationRes = 0,
        audioToSpeak = "接到陌生电话要小心骗子"
    ),

    Exercise(
        id = "u194_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Antarteman tidak seharusnya saling menipu.",
        targetHanzi = "朋友 之间 不 应该 互相 欺骗",
        targetPinyin = "Péngyou zhījiān bù yīnggāi hùxiāng qīpiàn",
        wordChips = listOf("不:bù", "互相:hùxiāng", "朋友:Péngyou", "应该:yīnggāi", "欺骗:qīpiàn", "之间:zhījiān"),
        correctAnswer = "朋友,之间,不,应该,互相,欺骗",
        audioToSpeak = "朋友之间不应该互相欺骗"
    )
)

val bab194Stage4Part2Exercises = listOf(
    Exercise(
        id = "u194_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欺骗",
        targetPinyin = "qīpiàn",
        targetTranslation = "menipu / membohongi",
        correctAnswer = "menipu / membohongi",
        audioToSpeak = "欺骗",
        pictureOptions = listOf(
            PictureOption("u194_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u194_s4_p2_opt1_1", "menipu / membohongi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u194_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u194_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u194_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "依旧",
        targetPinyin = "yījiù",
        targetTranslation = "tetap seperti dulu",
        correctAnswer = "tetap seperti dulu",
        audioToSpeak = "依旧",
        pictureOptions = listOf(
            PictureOption("u194_s4_p2_opt2_1", "tetap seperti dulu", "", R.drawable.art_log_question, true),
            PictureOption("u194_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u194_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u194_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u194_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "骗子",
        targetPinyin = "piànzi",
        targetTranslation = "penipu",
        correctAnswer = "penipu",
        audioToSpeak = "骗子",
        pictureOptions = listOf(
            PictureOption("u194_s4_p2_q3_pc1_opt3", "penipu", "", R.drawable.art_person_single, true),
            PictureOption("u194_s4_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u194_s4_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u194_s4_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u194_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s4_p2_m3_1", "骗子", "piànzi", "penipu"),
            MatchPairItem("u194_s4_p2_m3_2", "欺骗", "qīpiàn", "menipu / membohongi"),
            MatchPairItem("u194_s4_p2_m3_3", "依旧", "yījiù", "tetap seperti dulu")
        )
    ),

    Exercise(
        id = "u194_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menipu / membohongi",
        sentenceWithBlank = "欺骗 (________)",
        targetHanzi = "欺骗",
        targetPinyin = "qīpiàn",
        correctAnswer = "qipian",
        keyboardKeys = listOf("q", "i", "p", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "欺骗"
    ),

    Exercise(
        id = "u194_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetap seperti dulu",
        sentenceWithBlank = "依旧 (________)",
        targetHanzi = "依旧",
        targetPinyin = "yījiù",
        correctAnswer = "yijiu",
        keyboardKeys = listOf("y", "i", "j", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "依旧"
    ),

    Exercise(
        id = "u194_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "十 年 过去 了 这里 的 风景 依旧 美丽",
        targetPinyin = "Shí nián guòqù le zhèlǐ de fēngjǐng yījiù měilì",
        targetTranslation = "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
        correctAnswer = "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
        audioToSpeak = "十年过去了这里的风景依旧美丽",
        options = listOf(
            "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
            "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
            "Bepergian wisata ingat membawa kartu identitas.",
            "Menerima telepon asing harus waspada penipu."
        )
    ),

    Exercise(
        id = "u194_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "无论 发生 什么 我们 的 友谊 依旧",
        targetPinyin = "Wúlùn fāshēng shénme wǒmen de yǒuyì yījiù",
        targetTranslation = "Apa pun yang terjadi persahabatan kita tetap sama.",
        correctAnswer = "Apa pun yang terjadi persahabatan kita tetap sama.",
        illustrationRes = 0,
        audioToSpeak = "无论发生什么我们的友谊依旧",
        options = listOf(
            "Apa pun yang terjadi persahabatan kita tetap sama.",
            "Kakak sebelum pensiun adalah seorang prajurit unggul.",
            "Di stasiun MRT khusus dipasang jalur tunanetra.",
            "Akhir pekan wisatawan di tepi Danau Barat sangat banyak."
        )
    ),

    Exercise(
        id = "u194_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
        targetHanzi = "十 年 过去 了 这里 的 风景 依旧 美丽",
        targetPinyin = "Shí nián guòqù le zhèlǐ de fēngjǐng yījiù měilì",
        wordChips = listOf("美丽:měilì", "十:Shí", "风景:fēngjǐng", "这里:zhèlǐ", "年:nián", "过去:guòqù", "依旧:yījiù", "了:le", "的:de"),
        correctAnswer = "十,年,过去,了,这里,的,风景,依旧,美丽",
        illustrationRes = 0,
        audioToSpeak = "十年过去了这里的风景依旧美丽"
    ),

    Exercise(
        id = "u194_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apa pun yang terjadi persahabatan kita tetap sama.",
        targetHanzi = "无论 发生 什么 我们 的 友谊 依旧",
        targetPinyin = "Wúlùn fāshēng shénme wǒmen de yǒuyì yījiù",
        wordChips = listOf("发生:fāshēng", "我们:wǒmen", "依旧:yījiù", "无论:Wúlùn", "的:de", "友谊:yǒuyì", "什么:shénme"),
        correctAnswer = "无论,发生,什么,我们,的,友谊,依旧",
        audioToSpeak = "无论发生什么我们的友谊依旧"
    )
)
