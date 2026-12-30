package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab89Stage6Part1Exercises = listOf(
    Exercise(
        id = "u89_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥很会打乒乓球。",
        targetPinyin = "Gēge hěn huì dǎ pīngpāngqiú.",
        targetTranslation = "Kakak sangat pandai bermain pingpong.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("乒乓球。:pīngpāngqiú.", "打:dǎ", "会:huì", "哥哥:Gēge", "很:hěn"),
        correctAnswer = "哥哥,很,会,打,乒乓球。",
        audioToSpeak = "哥哥很会打乒乓球。"
    ),
    Exercise(
        id = "u89_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请转发这条消息。",
        targetPinyin = "Qǐng zhuǎnfā zhè tiáo xiāoxi.",
        targetTranslation = "Tolong teruskan pesan ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("消息。:xiāoxi.", "条:tiáo", "转发:zhuǎnfā", "请:Qǐng", "这:zhè"),
        correctAnswer = "请,转发,这,条,消息。",
        audioToSpeak = "请转发这条消息。"
    ),
    Exercise(
        id = "u89_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥很会打乒乓球。",
        targetPinyin = "Gēge hěn huì dǎ pīngpāngqiú.",
        targetTranslation = "Kakak sangat pandai bermain pingpong.",
        sentenceWithBlank = "____ 很 会 打 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "乒乓球。:pīngpāngqiú.", "打:dǎ", "会:huì"),
        correctAnswer = "哥哥,乒乓球。",
        audioToSpeak = "哥哥很会打乒乓球。"
    ),
    Exercise(
        id = "u89_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请转发这条消息。",
        targetPinyin = "Qǐng zhuǎnfā zhè tiáo xiāoxi.",
        targetTranslation = "Tolong teruskan pesan ini.",
        sentenceWithBlank = "____ 转发 这 条 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "消息。:xiāoxi.", "条:tiáo", "转发:zhuǎnfā"),
        correctAnswer = "请,消息。",
        audioToSpeak = "请转发这条消息。"
    ),
    Exercise(
        id = "u89_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举办",
        targetPinyin = "jǔbàn",
        targetTranslation = "Menyelenggarakan",
        correctAnswer = "Menyelenggarakan",
        audioToSpeak = "举办",
        pictureOptions = listOf(
            PictureOption("u89_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u89_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u89_s6_p1_opt1_1", "Menyelenggarakan", "", R.drawable.art_work_office, true),
            PictureOption("u89_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u89_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乒乓球",
        targetPinyin = "pīngpāngqiú",
        targetTranslation = "Tenis meja / pingpong",
        correctAnswer = "Tenis meja / pingpong",
        audioToSpeak = "乒乓球",
        pictureOptions = listOf(
            PictureOption("u89_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u89_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u89_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u89_s6_p1_opt2_1", "Tenis meja / pingpong", "", R.drawable.art_sport_soccer, true)
        )
    ),

    Exercise(
        id = "u89_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转发",
        targetPinyin = "zhuǎnfā",
        targetTranslation = "Meneruskan pesan",
        correctAnswer = "Meneruskan pesan",
        audioToSpeak = "转发",
        pictureOptions = listOf(
            PictureOption("u89_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u89_s6_p1_q3_pc1_opt1", "Meneruskan pesan", "", R.drawable.art_body_hair, true),
            PictureOption("u89_s6_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u89_s6_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u89_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s6_p1_m3_1", "举办", "jǔbàn", "Menyelenggarakan"),
            MatchPairItem("u89_s6_p1_m3_2", "乒乓球", "pīngpāngqiú", "Tenis meja / pingpong"),
            MatchPairItem("u89_s6_p1_m3_3", "转发", "zhuǎnfā", "Meneruskan pesan")
        )
    ),

    Exercise(
        id = "u89_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyelenggarakan",
        sentenceWithBlank = "举办 (________)",
        targetHanzi = "举办",
        targetPinyin = "jǔbàn",
        correctAnswer = "juban",
        keyboardKeys = listOf("j", "u", "b", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "举办"
    ),

    Exercise(
        id = "u89_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tenis meja / pingpong",
        sentenceWithBlank = "乒乓球 (________)",
        targetHanzi = "乒乓球",
        targetPinyin = "pīngpāngqiú",
        correctAnswer = "pingpangqiu",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "q", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "乒乓球"
    ),

    Exercise(
        id = "u89_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 很 会 打 乒乓球。",
        targetPinyin = "Gēge hěn huì dǎ pīngpāngqiú.",
        targetTranslation = "Kakak sangat pandai bermain pingpong.",
        correctAnswer = "Kakak sangat pandai bermain pingpong.",
        audioToSpeak = "哥哥很会打乒乓球。",
        options = listOf(
            "Kakak sangat pandai bermain pingpong.",
            "Saya sedang mengemas koper.",
            "Tolong bantu saya menata buku-buku ini.",
            "Setelah makan mari kita merapikan meja bersama."
        )
    ),

    Exercise(
        id = "u89_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 转发 这 条 消息。",
        targetPinyin = "Qǐng zhuǎnfā zhè tiáo xiāoxi.",
        targetTranslation = "Tolong teruskan pesan ini.",
        correctAnswer = "Tolong teruskan pesan ini.",
        illustrationRes = 0,
        audioToSpeak = "请转发这条消息。",
        options = listOf(
            "Tolong teruskan pesan ini.",
            "Kakak sangat pandai bermain pingpong.",
            "Sekolah minggu depan menyelenggarakan lomba pingpong.",
            "Saya meneruskan pengumuman kepada semua orang."
        )
    ),

    Exercise(
        id = "u89_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak sangat pandai bermain pingpong.",
        targetHanzi = "哥哥 很 会 打 乒乓球。",
        targetPinyin = "Gēge hěn huì dǎ pīngpāngqiú.",
        wordChips = listOf("乒乓球。:pīngpāngqiú.", "打:dǎ", "会:huì", "哥哥:Gēge", "很:hěn"),
        correctAnswer = "哥哥,很,会,打,乒乓球。",
        illustrationRes = 0,
        audioToSpeak = "哥哥很会打乒乓球。"
    ),

    Exercise(
        id = "u89_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong teruskan pesan ini.",
        targetHanzi = "请 转发 这 条 消息。",
        targetPinyin = "Qǐng zhuǎnfā zhè tiáo xiāoxi.",
        wordChips = listOf("消息。:xiāoxi.", "条:tiáo", "转发:zhuǎnfā", "请:Qǐng", "这:zhè"),
        correctAnswer = "请,转发,这,条,消息。",
        audioToSpeak = "请转发这条消息。"
    )
)

val bab89Stage6Part2Exercises = listOf(
    Exercise(
        id = "u89_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乒乓球",
        targetPinyin = "pīngpāngqiú",
        targetTranslation = "Tenis meja / pingpong",
        correctAnswer = "Tenis meja / pingpong",
        audioToSpeak = "乒乓球",
        pictureOptions = listOf(
            PictureOption("u89_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u89_s6_p2_opt1_1", "Tenis meja / pingpong", "", R.drawable.art_sport_soccer, true),
            PictureOption("u89_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u89_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u89_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转发",
        targetPinyin = "zhuǎnfā",
        targetTranslation = "Meneruskan pesan",
        correctAnswer = "Meneruskan pesan",
        audioToSpeak = "转发",
        pictureOptions = listOf(
            PictureOption("u89_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u89_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u89_s6_p2_opt2_1", "Meneruskan pesan", "", R.drawable.art_body_hair, true),
            PictureOption("u89_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u89_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举办",
        targetPinyin = "jǔbàn",
        targetTranslation = "Menyelenggarakan",
        correctAnswer = "Menyelenggarakan",
        audioToSpeak = "举办",
        pictureOptions = listOf(
            PictureOption("u89_s6_p2_q3_pc1_opt4", "Menyelenggarakan", "", R.drawable.art_work_office, true),
            PictureOption("u89_s6_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u89_s6_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u89_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u89_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u89_s6_p2_m3_1", "举办", "jǔbàn", "Menyelenggarakan"),
            MatchPairItem("u89_s6_p2_m3_2", "乒乓球", "pīngpāngqiú", "Tenis meja / pingpong"),
            MatchPairItem("u89_s6_p2_m3_3", "转发", "zhuǎnfā", "Meneruskan pesan")
        )
    ),

    Exercise(
        id = "u89_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tenis meja / pingpong",
        sentenceWithBlank = "乒乓球 (________)",
        targetHanzi = "乒乓球",
        targetPinyin = "pīngpāngqiú",
        correctAnswer = "pingpangqiu",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "q", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "乒乓球"
    ),

    Exercise(
        id = "u89_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meneruskan pesan",
        sentenceWithBlank = "转发 (________)",
        targetHanzi = "转发",
        targetPinyin = "zhuǎnfā",
        correctAnswer = "zhuanfa",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "f", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "转发"
    ),

    Exercise(
        id = "u89_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 下周 举办 乒乓球 比赛。",
        targetPinyin = "Xuéxiào xiàzhōu jǔbàn pīngpāngqiú bǐsài.",
        targetTranslation = "Sekolah minggu depan menyelenggarakan lomba pingpong.",
        correctAnswer = "Sekolah minggu depan menyelenggarakan lomba pingpong.",
        audioToSpeak = "学校下周举办乒乓球比赛。",
        options = listOf(
            "Sekolah minggu depan menyelenggarakan lomba pingpong.",
            "Tolong bantu saya menata buku-buku ini.",
            "Setelah makan mari kita merapikan meja bersama.",
            "Tolong lap mejanya sampai bersih."
        )
    ),

    Exercise(
        id = "u89_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 通知 转发 给 大家。",
        targetPinyin = "Wǒ bǎ tōngzhī zhuǎnfā gěi dàjiā.",
        targetTranslation = "Saya meneruskan pengumuman kepada semua orang.",
        correctAnswer = "Saya meneruskan pengumuman kepada semua orang.",
        illustrationRes = 0,
        audioToSpeak = "我把通知转发给大家。",
        options = listOf(
            "Saya meneruskan pengumuman kepada semua orang.",
            "Tolong teruskan pesan ini.",
            "Sekolah minggu depan menyelenggarakan lomba pingpong.",
            "Tolong tunggu sebentar saja."
        )
    ),

    Exercise(
        id = "u89_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah minggu depan menyelenggarakan lomba pingpong.",
        targetHanzi = "学校 下周 举办 乒乓球 比赛。",
        targetPinyin = "Xuéxiào xiàzhōu jǔbàn pīngpāngqiú bǐsài.",
        wordChips = listOf("下周:xiàzhōu", "举办:jǔbàn", "学校:Xuéxiào", "比赛。:bǐsài.", "乒乓球:pīngpāngqiú"),
        correctAnswer = "学校,下周,举办,乒乓球,比赛。",
        illustrationRes = 0,
        audioToSpeak = "学校下周举办乒乓球比赛。"
    ),

    Exercise(
        id = "u89_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya meneruskan pengumuman kepada semua orang.",
        targetHanzi = "我 把 通知 转发 给 大家。",
        targetPinyin = "Wǒ bǎ tōngzhī zhuǎnfā gěi dàjiā.",
        wordChips = listOf("把:bǎ", "给:gěi", "我:Wǒ", "转发:zhuǎnfā", "大家。:dàjiā.", "通知:tōngzhī"),
        correctAnswer = "我,把,通知,转发,给,大家。",
        audioToSpeak = "我把通知转发给大家。"
    )
)
