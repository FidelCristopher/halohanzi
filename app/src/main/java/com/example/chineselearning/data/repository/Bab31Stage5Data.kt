package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 5: Tetangga, Orang Lain & Kita
 * Kosakata: 邻居 (línjū), 别人 (biérén), 咱们 (zánmen)
 */

val bab31Stage5Part1Exercises = listOf(
    Exercise(
        id = "u31_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        targetTranslation = "tetangga",
        correctAnswer = "tetangga",
        audioToSpeak = "邻居",
        pictureOptions = listOf(
            PictureOption("u31_s5_p1_p1_1", "tetangga", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u31_s5_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u31_s5_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u31_s5_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u31_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        targetTranslation = "orang lain",
        correctAnswer = "orang lain",
        audioToSpeak = "别人",
        pictureOptions = listOf(
            PictureOption("u31_s5_p1_p2_1", "orang lain", "", R.drawable.art_person_single, true),
            PictureOption("u31_s5_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u31_s5_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u31_s5_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u31_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p1_q3_1", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s5_p1_q3_2", "别人", "biérén", "orang lain"),
            MatchPairItem("u31_s5_p1_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s5_p1_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetangga",
        sentenceWithBlank = "邻居 (________)",
        targetHanzi = "邻居",
        targetPinyin = "línjū",
        correctAnswer = "linju",
        keyboardKeys = listOf("l", "i", "n", "j", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "邻居"
    ),
    Exercise(
        id = "u31_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lain",
        sentenceWithBlank = "别人 (________)",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        correctAnswer = "bieren",
        keyboardKeys = listOf("b", "i", "e", "r", "n", "a", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "别人"
    ),
    Exercise(
        id = "u31_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 邻居 非常 友好",
        targetPinyin = "Wǒmen línjū fēicháng yǒuhǎo",
        targetTranslation = "Tetangga kami sangat ramah.",
        options = listOf(
            "Tetangga kami sangat ramah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tetangga kami sangat ramah.",
        audioToSpeak = "我们邻居非常友好。"
    ),
    Exercise(
        id = "u31_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 咱们 一起 聚餐",
        targetPinyin = "Zhōumò zánmen yìqǐ jùcān",
        targetTranslation = "Akhir pekan kita makan bersama yuk.",
        options = listOf(
            "Akhir pekan kita makan bersama yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan kita makan bersama yuk.",
        audioToSpeak = "周末咱们一起聚餐。"
    ),
    Exercise(
        id = "u31_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 邻居 非常 友好",
        targetPinyin = "Wǒmen línjū fēicháng yǒuhǎo",
        targetTranslation = "Tetangga kami sangat ramah.",
        sentenceWithBlank = "Tetangga kami sangat ramah. (arti 邻居 = ________)",
        options = listOf("tetangga", "pasangan hidup", "suami istri", "menikah"),
        correctAnswer = "tetangga",
        audioToSpeak = "我们邻居非常友好。"
    ),
    Exercise(
        id = "u31_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tetangga kami sangat ramah.",
        targetHanzi = "我们 邻居 非常 友好",
        targetPinyin = "Wǒmen línjū fēicháng yǒuhǎo",
        wordChips = listOf("我们:Wǒmen", "邻居:línjū", "非常:fēicháng", "友好:yǒuhǎo"),
        correctAnswer = "我们,邻居,非常,友好",
        illustrationRes = 0,
        audioToSpeak = "我们邻居非常友好。"
    ),
    Exercise(
        id = "u31_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan kita makan bersama yuk.",
        targetHanzi = "周末 咱们 一起 聚餐",
        targetPinyin = "Zhōumò zánmen yìqǐ jùcān",
        wordChips = listOf("周末:Zhōumò", "咱们:zánmen", "一起:yìqǐ", "聚餐:jùcān"),
        correctAnswer = "周末,咱们,一起,聚餐",
        audioToSpeak = "周末咱们一起聚餐。"
    )
)

val bab31Stage5Part2Exercises = listOf(
    Exercise(
        id = "u31_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        targetTranslation = "orang lain",
        correctAnswer = "orang lain",
        audioToSpeak = "别人",
        pictureOptions = listOf(
            PictureOption("u31_s5_p2_p1_1", "orang lain", "", R.drawable.art_person_single, true),
            PictureOption("u31_s5_p2_p1_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u31_s5_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u31_s5_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u31_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咱们",
        targetPinyin = "zánmen",
        targetTranslation = "kita (akrab)",
        correctAnswer = "kita (akrab)",
        audioToSpeak = "咱们",
        pictureOptions = listOf(
            PictureOption("u31_s5_p2_p2_1", "kita (akrab)", "", R.drawable.art_two_friends, true),
            PictureOption("u31_s5_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u31_s5_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u31_s5_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u31_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p2_q3_1", "别人", "biérén", "orang lain"),
            MatchPairItem("u31_s5_p2_q3_2", "咱们", "zánmen", "kita (akrab)"),
            MatchPairItem("u31_s5_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s5_p2_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lain",
        sentenceWithBlank = "别人 (________)",
        targetHanzi = "别人",
        targetPinyin = "biérén",
        correctAnswer = "bieren",
        keyboardKeys = listOf("b", "i", "e", "r", "n", "a", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "别人"
    ),
    Exercise(
        id = "u31_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kita (akrab)",
        sentenceWithBlank = "咱们 (________)",
        targetHanzi = "咱们",
        targetPinyin = "zánmen",
        correctAnswer = "zanmen",
        keyboardKeys = listOf("z", "a", "n", "m", "e", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "咱们"
    ),
    Exercise(
        id = "u31_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到困难 时别怕 麻烦 别人 大家会 帮忙",
        targetPinyin = "Yùdàokùnnan shíbiépà máfan biérén dàjiāhuì bāngmáng",
        targetTranslation = "Saat ada kesulitan jangan takut merepotkan orang lain, semua siap bantu.",
        options = listOf(
            "Saat ada kesulitan jangan takut merepotkan orang lain, semua siap bantu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat ada kesulitan jangan takut merepotkan orang lain, semua siap bantu.",
        audioToSpeak = "遇到困难时别怕麻烦别人大家会帮忙。"
    ),
    Exercise(
        id = "u31_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好邻居 经常互相 分享 自己 做的 美食",
        targetPinyin = "Hǎolínjū jīngchánghùxiāng fēnxiǎng zìjǐ zuòde měishí",
        targetTranslation = "Tetangga yang baik sering saling berbagi masakan buatan sendiri.",
        options = listOf(
            "Tetangga yang baik sering saling berbagi masakan buatan sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tetangga yang baik sering saling berbagi masakan buatan sendiri.",
        audioToSpeak = "好邻居经常互相分享自己做的美食。"
    ),
    Exercise(
        id = "u31_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到困难 时别怕 麻烦 别人 大家会 帮忙",
        targetPinyin = "Yùdàokùnnan shíbiépà máfan biérén dàjiāhuì bāngmáng",
        targetTranslation = "Saat ada kesulitan jangan takut merepotkan orang lain, semua siap bantu.",
        sentenceWithBlank = "Saat ada kesulitan jangan takut merepotkan orang lain, semua siap bantu. (arti 别人 = ________)",
        options = listOf("orang lain", "pasangan hidup", "suami istri", "menikah"),
        correctAnswer = "orang lain",
        audioToSpeak = "遇到困难时别怕麻烦别人大家会帮忙。"
    ),
    Exercise(
        id = "u31_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat ada kesulitan jangan takut merepotkan orang lain, semua siap bantu.",
        targetHanzi = "遇到困难 时别怕 麻烦 别人 大家会 帮忙",
        targetPinyin = "Yùdàokùnnan shíbiépà máfan biérén dàjiāhuì bāngmáng",
        wordChips = listOf("遇到困难:Yùdàokùnnan", "时别怕:shíbiépà", "麻烦:máfan", "别人:biérén", "大家会:dàjiāhuì", "帮忙:bāngmáng"),
        correctAnswer = "遇到困难,时别怕,麻烦,别人,大家会,帮忙",
        illustrationRes = 0,
        audioToSpeak = "遇到困难时别怕麻烦别人大家会帮忙。"
    ),
    Exercise(
        id = "u31_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tetangga yang baik sering saling berbagi masakan buatan sendiri.",
        targetHanzi = "好邻居 经常互相 分享 自己 做的 美食",
        targetPinyin = "Hǎolínjū jīngchánghùxiāng fēnxiǎng zìjǐ zuòde měishí",
        wordChips = listOf("好邻居:Hǎolínjū", "经常互相:jīngchánghùxiāng", "分享:fēnxiǎng", "自己:zìjǐ", "做的:zuòde", "美食:měishí"),
        correctAnswer = "好邻居,经常互相,分享,自己,做的,美食",
        audioToSpeak = "好邻居经常互相分享自己做的美食。"
    )
)
