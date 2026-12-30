package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage4Part1Exercises = listOf(
    Exercise(
        id = "u227_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款高端智能手表支持多种运动模式",
        targetPinyin = "Zhèkuǎn gāoduān zhìnéng shǒubiǎo zhīchí duōzhǒng yùndòng móshì",
        targetTranslation = "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
        dialogueSpeakerText = "从这栋高层建筑可以远眺整座城市",
        dialogueSpeakerPinyin = "Cóng zhè dòng gāocéng jiànzhù kěyǐ yuǎntiào zhěng zuò chéngshì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("智能:zhìnéng", "高端:gāoduān", "多种:duōzhǒng", "这款:Zhèkuǎn", "手表:shǒubiǎo", "支持:zhīchí", "运动:yùndòng", "模式:móshì"),
        correctAnswer = "这款,高端,智能,手表,支持,多种,运动,模式",
        audioToSpeak = "这款高端智能手表支持多种运动模式"
    ),
    Exercise(
        id = "u227_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "从这栋高层建筑可以远眺整座城市",
        targetPinyin = "Cóng zhè dòng gāocéng jiànzhù kěyǐ yuǎntiào zhěng zuò chéngshì",
        targetTranslation = "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
        dialogueSpeakerText = "这款高端智能手表支持多种运动模式",
        dialogueSpeakerPinyin = "Zhèkuǎn gāoduān zhìnéng shǒubiǎo zhīchí duōzhǒng yùndòng móshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("栋:dòng", "建筑:jiànzhù", "这:zhè", "座:zuò", "高层:gāocéng", "远眺:yuǎntiào", "城市:chéngshì", "可以:kěyǐ", "整:zhěng", "从:Cóng"),
        correctAnswer = "从,这,栋,高层,建筑,可以,远眺,整,座,城市",
        audioToSpeak = "从这栋高层建筑可以远眺整座城市"
    ),
    Exercise(
        id = "u227_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款高端智能手表支持多种运动模式",
        targetPinyin = "Zhèkuǎn gāoduān zhìnéng shǒubiǎo zhīchí duōzhǒng yùndòng móshì",
        targetTranslation = "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
        sentenceWithBlank = "____ 高端 智能 手表 支持 多种 运动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "模式:móshì", "智能:zhìnéng", "高端:gāoduān"),
        correctAnswer = "这款,模式",
        audioToSpeak = "这款高端智能手表支持多种运动模式"
    ),
    Exercise(
        id = "u227_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "从这栋高层建筑可以远眺整座城市",
        targetPinyin = "Cóng zhè dòng gāocéng jiànzhù kěyǐ yuǎntiào zhěng zuò chéngshì",
        targetTranslation = "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
        sentenceWithBlank = "____ 这 栋 高层 建筑 可以 远眺 整 座 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("从:Cóng", "城市:chéngshì", "栋:dòng", "建筑:jiànzhù"),
        correctAnswer = "从,城市",
        audioToSpeak = "从这栋高层建筑可以远眺整座城市"
    ),
    Exercise(
        id = "u227_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高端",
        targetPinyin = "gāoduān",
        targetTranslation = "kelas atas / high-end",
        correctAnswer = "kelas atas / high-end",
        audioToSpeak = "高端",
        pictureOptions = listOf(
            PictureOption("u227_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u227_s4_p1_opt1_1", "kelas atas / high-end", "", R.drawable.art_pos_up, true),
            PictureOption("u227_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u227_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u227_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高层",
        targetPinyin = "gāocéng",
        targetTranslation = "tingkat tinggi",
        correctAnswer = "tingkat tinggi",
        audioToSpeak = "高层",
        pictureOptions = listOf(
            PictureOption("u227_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u227_s4_p1_opt2_1", "tingkat tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u227_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u227_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u227_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科幻",
        targetPinyin = "kēhuàn",
        targetTranslation = "fiksi ilmiah (sci-fi)",
        correctAnswer = "fiksi ilmiah (sci-fi)",
        audioToSpeak = "科幻",
        pictureOptions = listOf(
            PictureOption("u227_s4_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u227_s4_p1_q3_pc1_opt1", "fiksi ilmiah (sci-fi)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u227_s4_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u227_s4_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u227_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s4_p1_m3_1", "高端", "gāoduān", "kelas atas / high-end"),
            MatchPairItem("u227_s4_p1_m3_2", "高层", "gāocéng", "tingkat tinggi"),
            MatchPairItem("u227_s4_p1_m3_3", "科幻", "kēhuàn", "fiksi ilmiah (sci-fi)")
        )
    ),

    Exercise(
        id = "u227_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelas atas / high-end",
        sentenceWithBlank = "高端 (________)",
        targetHanzi = "高端",
        targetPinyin = "gāoduān",
        correctAnswer = "gaoduan",
        keyboardKeys = listOf("g", "a", "o", "d", "u", "n", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "高端"
    ),

    Exercise(
        id = "u227_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat tinggi",
        sentenceWithBlank = "高层 (________)",
        targetHanzi = "高层",
        targetPinyin = "gāocéng",
        correctAnswer = "gaoceng",
        keyboardKeys = listOf("g", "a", "o", "c", "e", "n", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "高层"
    ),

    Exercise(
        id = "u227_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 高端 智能 手表 支持 多种 运动 模式",
        targetPinyin = "Zhèkuǎn gāoduān zhìnéng shǒubiǎo zhīchí duōzhǒng yùndòng móshì",
        targetTranslation = "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
        correctAnswer = "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
        audioToSpeak = "这款高端智能手表支持多种运动模式",
        options = listOf(
            "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
            "Ide iklanmu sangat segar dan langsung menarik perhatian.",
            "Semester baru dimulai, semua menyambut titik awal yang baru.",
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru."
        )
    ),

    Exercise(
        id = "u227_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从 这 栋 高层 建筑 可以 远眺 整 座 城市",
        targetPinyin = "Cóng zhè dòng gāocéng jiànzhù kěyǐ yuǎntiào zhěng zuò chéngshì",
        targetTranslation = "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
        correctAnswer = "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
        illustrationRes = 0,
        audioToSpeak = "从这栋高层建筑可以远眺整座城市",
        options = listOf(
            "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
            "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
            "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
            "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik."
        )
    ),

    Exercise(
        id = "u227_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jam pintar kelas atas ini mendukung berbagai mode olahraga.",
        targetHanzi = "这款 高端 智能 手表 支持 多种 运动 模式",
        targetPinyin = "Zhèkuǎn gāoduān zhìnéng shǒubiǎo zhīchí duōzhǒng yùndòng móshì",
        wordChips = listOf("智能:zhìnéng", "高端:gāoduān", "多种:duōzhǒng", "这款:Zhèkuǎn", "手表:shǒubiǎo", "支持:zhīchí", "运动:yùndòng", "模式:móshì"),
        correctAnswer = "这款,高端,智能,手表,支持,多种,运动,模式",
        illustrationRes = 0,
        audioToSpeak = "这款高端智能手表支持多种运动模式"
    ),

    Exercise(
        id = "u227_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari gedung bertingkat tinggi ini bisa memandang seluruh kota.",
        targetHanzi = "从 这 栋 高层 建筑 可以 远眺 整 座 城市",
        targetPinyin = "Cóng zhè dòng gāocéng jiànzhù kěyǐ yuǎntiào zhěng zuò chéngshì",
        wordChips = listOf("栋:dòng", "建筑:jiànzhù", "这:zhè", "座:zuò", "高层:gāocéng", "远眺:yuǎntiào", "城市:chéngshì", "可以:kěyǐ", "整:zhěng", "从:Cóng"),
        correctAnswer = "从,这,栋,高层,建筑,可以,远眺,整,座,城市",
        audioToSpeak = "从这栋高层建筑可以远眺整座城市"
    )
)

val bab227Stage4Part2Exercises = listOf(
    Exercise(
        id = "u227_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高层",
        targetPinyin = "gāocéng",
        targetTranslation = "tingkat tinggi",
        correctAnswer = "tingkat tinggi",
        audioToSpeak = "高层",
        pictureOptions = listOf(
            PictureOption("u227_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u227_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u227_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u227_s4_p2_opt1_1", "tingkat tinggi", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u227_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "科幻",
        targetPinyin = "kēhuàn",
        targetTranslation = "fiksi ilmiah (sci-fi)",
        correctAnswer = "fiksi ilmiah (sci-fi)",
        audioToSpeak = "科幻",
        pictureOptions = listOf(
            PictureOption("u227_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u227_s4_p2_opt2_1", "fiksi ilmiah (sci-fi)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u227_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u227_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u227_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高端",
        targetPinyin = "gāoduān",
        targetTranslation = "kelas atas / high-end",
        correctAnswer = "kelas atas / high-end",
        audioToSpeak = "高端",
        pictureOptions = listOf(
            PictureOption("u227_s4_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u227_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u227_s4_p2_q3_pc1_opt3", "kelas atas / high-end", "", R.drawable.art_pos_up, true),
            PictureOption("u227_s4_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u227_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s4_p2_m3_1", "高端", "gāoduān", "kelas atas / high-end"),
            MatchPairItem("u227_s4_p2_m3_2", "高层", "gāocéng", "tingkat tinggi"),
            MatchPairItem("u227_s4_p2_m3_3", "科幻", "kēhuàn", "fiksi ilmiah (sci-fi)")
        )
    ),

    Exercise(
        id = "u227_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat tinggi",
        sentenceWithBlank = "高层 (________)",
        targetHanzi = "高层",
        targetPinyin = "gāocéng",
        correctAnswer = "gaoceng",
        keyboardKeys = listOf("g", "a", "o", "c", "e", "n", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "高层"
    ),

    Exercise(
        id = "u227_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fiksi ilmiah (sci-fi)",
        sentenceWithBlank = "科幻 (________)",
        targetHanzi = "科幻",
        targetPinyin = "kēhuàn",
        correctAnswer = "kehuan",
        keyboardKeys = listOf("k", "e", "h", "u", "a", "n", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "科幻"
    ),

    Exercise(
        id = "u227_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 和 朋友 一起 去 看 了 一 部 科幻 大片",
        targetPinyin = "Zhōumò wǒ hé péngyou yìqǐ qù kàn le yí bù kēhuàn dàpiàn",
        targetTranslation = "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
        correctAnswer = "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
        audioToSpeak = "周末我和朋友一起去看了一部科幻大片",
        options = listOf(
            "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
            "Semester baru dimulai, semua menyambut titik awal yang baru.",
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
            "Jam pintar kelas atas ini mendukung berbagai mode olahraga."
        )
    ),

    Exercise(
        id = "u227_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从小 就 喜欢 阅读 经典 的 科幻 小说",
        targetPinyin = "Tā cóngxiǎo jiù xǐhuan yuèdú jīngdiǎn de kēhuàn xiǎoshuō",
        targetTranslation = "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
        correctAnswer = "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
        illustrationRes = 0,
        audioToSpeak = "他从小就喜欢阅读经典的科幻小说",
        options = listOf(
            "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
            "Permisi poli mata dan poli gigi di rumah sakit lantai berapa?",
            "Klinik spesialis gigi rumah sakit ini reputasinya sangat baik.",
            "Mie daging sapi kedai kecil ini rasanya sangat harum."
        )
    ),

    Exercise(
        id = "u227_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya dan teman menonton film fiksi ilmiah besar.",
        targetHanzi = "周末 我 和 朋友 一起 去 看 了 一 部 科幻 大片",
        targetPinyin = "Zhōumò wǒ hé péngyou yìqǐ qù kàn le yí bù kēhuàn dàpiàn",
        wordChips = listOf("一起:yìqǐ", "部:bù", "大片:dàpiàn", "了:le", "科幻:kēhuàn", "看:kàn", "周末:Zhōumò", "和:hé", "朋友:péngyou", "去:qù", "一:yí", "我:wǒ"),
        correctAnswer = "周末,我,和,朋友,一起,去,看,了,一,部,科幻,大片",
        illustrationRes = 0,
        audioToSpeak = "周末我和朋友一起去看了一部科幻大片"
    ),

    Exercise(
        id = "u227_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sejak kecil suka membaca novel fiksi ilmiah klasik.",
        targetHanzi = "他 从小 就 喜欢 阅读 经典 的 科幻 小说",
        targetPinyin = "Tā cóngxiǎo jiù xǐhuan yuèdú jīngdiǎn de kēhuàn xiǎoshuō",
        wordChips = listOf("经典:jīngdiǎn", "从小:cóngxiǎo", "就:jiù", "科幻:kēhuàn", "喜欢:xǐhuan", "的:de", "小说:xiǎoshuō", "他:Tā", "阅读:yuèdú"),
        correctAnswer = "他,从小,就,喜欢,阅读,经典,的,科幻,小说",
        audioToSpeak = "他从小就喜欢阅读经典的科幻小说"
    )
)
