package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage6Part1Exercises = listOf(
    Exercise(
        id = "u201_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝愿大家新的一年身体健康",
        targetPinyin = "Zhùyuàn dàjiā xīn de yì nián shēntǐ jiànkāng",
        targetTranslation = "Semoga semua orang sehat di tahun yang baru.",
        dialogueSpeakerText = "比赛的评分标准完全公开透明",
        dialogueSpeakerPinyin = "Bǐsài de píngfēn biāozhǔn wánquán gōngkāi tòumíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("祝愿:Zhùyuàn", "的:de", "健康:jiànkāng", "身体:shēntǐ", "新:xīn", "大家:dàjiā", "一:yì", "年:nián"),
        correctAnswer = "祝愿,大家,新,的,一,年,身体,健康",
        audioToSpeak = "祝愿大家新的一年身体健康"
    ),
    Exercise(
        id = "u201_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛的评分标准完全公开透明",
        targetPinyin = "Bǐsài de píngfēn biāozhǔn wánquán gōngkāi tòumíng",
        targetTranslation = "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
        dialogueSpeakerText = "祝愿大家新的一年身体健康",
        dialogueSpeakerPinyin = "Zhùyuàn dàjiā xīn de yì nián shēntǐ jiànkāng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("透明:tòumíng", "的:de", "比赛:Bǐsài", "评分:píngfēn", "完全:wánquán", "标准:biāozhǔn", "公开:gōngkāi"),
        correctAnswer = "比赛,的,评分,标准,完全,公开,透明",
        audioToSpeak = "比赛的评分标准完全公开透明"
    ),
    Exercise(
        id = "u201_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝愿大家新的一年身体健康",
        targetPinyin = "Zhùyuàn dàjiā xīn de yì nián shēntǐ jiànkāng",
        targetTranslation = "Semoga semua orang sehat di tahun yang baru.",
        sentenceWithBlank = "____ 大家 新 的 一 年 身体 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝愿:Zhùyuàn", "健康:jiànkāng", "的:de", "身体:shēntǐ"),
        correctAnswer = "祝愿,健康",
        audioToSpeak = "祝愿大家新的一年身体健康"
    ),
    Exercise(
        id = "u201_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛的评分标准完全公开透明",
        targetPinyin = "Bǐsài de píngfēn biāozhǔn wánquán gōngkāi tòumíng",
        targetTranslation = "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
        sentenceWithBlank = "____ 的 评分 标准 完全 公开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "透明:tòumíng", "的:de", "评分:píngfēn"),
        correctAnswer = "比赛,透明",
        audioToSpeak = "比赛的评分标准完全公开透明"
    ),
    Exercise(
        id = "u201_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝愿",
        targetPinyin = "zhùyuàn",
        targetTranslation = "mendoakan / berharap",
        correctAnswer = "mendoakan / berharap",
        audioToSpeak = "祝愿",
        pictureOptions = listOf(
            PictureOption("u201_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u201_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u201_s6_p1_opt1_1", "mendoakan / berharap", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u201_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公开",
        targetPinyin = "gōngkāi",
        targetTranslation = "terbuka / publik",
        correctAnswer = "terbuka / publik",
        audioToSpeak = "公开",
        pictureOptions = listOf(
            PictureOption("u201_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u201_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u201_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u201_s6_p1_opt2_1", "terbuka / publik", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u201_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上述",
        targetPinyin = "shàngshù",
        targetTranslation = "tersebut di atas",
        correctAnswer = "tersebut di atas",
        audioToSpeak = "上述",
        pictureOptions = listOf(
            PictureOption("u201_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u201_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s6_p1_q3_pc1_opt4", "tersebut di atas", "", R.drawable.art_pos_up, true),
            PictureOption("u201_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u201_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s6_p1_m3_1", "祝愿", "zhùyuàn", "mendoakan / berharap"),
            MatchPairItem("u201_s6_p1_m3_2", "公开", "gōngkāi", "terbuka / publik"),
            MatchPairItem("u201_s6_p1_m3_3", "上述", "shàngshù", "tersebut di atas")
        )
    ),

    Exercise(
        id = "u201_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendoakan / berharap",
        sentenceWithBlank = "祝愿 (________)",
        targetHanzi = "祝愿",
        targetPinyin = "zhùyuàn",
        correctAnswer = "zhuyuan",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "n", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "祝愿"
    ),

    Exercise(
        id = "u201_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbuka / publik",
        sentenceWithBlank = "公开 (________)",
        targetHanzi = "公开",
        targetPinyin = "gōngkāi",
        correctAnswer = "gongkai",
        keyboardKeys = listOf("g", "o", "n", "k", "a", "i", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "公开"
    ),

    Exercise(
        id = "u201_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝愿 大家 新 的 一 年 身体 健康",
        targetPinyin = "Zhùyuàn dàjiā xīn de yì nián shēntǐ jiànkāng",
        targetTranslation = "Semoga semua orang sehat di tahun yang baru.",
        correctAnswer = "Semoga semua orang sehat di tahun yang baru.",
        audioToSpeak = "祝愿大家新的一年身体健康",
        options = listOf(
            "Semoga semua orang sehat di tahun yang baru.",
            "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
            "Pengenalan suara adalah alat bantu belajar yang bagus.",
            "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri."
        )
    ),

    Exercise(
        id = "u201_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "比赛 的 评分 标准 完全 公开 透明",
        targetPinyin = "Bǐsài de píngfēn biāozhǔn wánquán gōngkāi tòumíng",
        targetTranslation = "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
        correctAnswer = "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
        illustrationRes = 0,
        audioToSpeak = "比赛的评分标准完全公开透明",
        options = listOf(
            "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
            "Semoga semua orang sehat di tahun yang baru.",
            "Demikianlah solusi untuk masalah tersebut di atas.",
            "Profesor Sabtu ini akan mengadakan kuliah umum terbuka."
        )
    ),

    Exercise(
        id = "u201_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga semua orang sehat di tahun yang baru.",
        targetHanzi = "祝愿 大家 新 的 一 年 身体 健康",
        targetPinyin = "Zhùyuàn dàjiā xīn de yì nián shēntǐ jiànkāng",
        wordChips = listOf("祝愿:Zhùyuàn", "的:de", "健康:jiànkāng", "身体:shēntǐ", "新:xīn", "大家:dàjiā", "一:yì", "年:nián"),
        correctAnswer = "祝愿,大家,新,的,一,年,身体,健康",
        illustrationRes = 0,
        audioToSpeak = "祝愿大家新的一年身体健康"
    ),

    Exercise(
        id = "u201_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
        targetHanzi = "比赛 的 评分 标准 完全 公开 透明",
        targetPinyin = "Bǐsài de píngfēn biāozhǔn wánquán gōngkāi tòumíng",
        wordChips = listOf("透明:tòumíng", "的:de", "比赛:Bǐsài", "评分:píngfēn", "完全:wánquán", "标准:biāozhǔn", "公开:gōngkāi"),
        correctAnswer = "比赛,的,评分,标准,完全,公开,透明",
        audioToSpeak = "比赛的评分标准完全公开透明"
    )
)

val bab201Stage6Part2Exercises = listOf(
    Exercise(
        id = "u201_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公开",
        targetPinyin = "gōngkāi",
        targetTranslation = "terbuka / publik",
        correctAnswer = "terbuka / publik",
        audioToSpeak = "公开",
        pictureOptions = listOf(
            PictureOption("u201_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u201_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u201_s6_p2_opt1_1", "terbuka / publik", "", R.drawable.art_pos_out, true),
            PictureOption("u201_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u201_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上述",
        targetPinyin = "shàngshù",
        targetTranslation = "tersebut di atas",
        correctAnswer = "tersebut di atas",
        audioToSpeak = "上述",
        pictureOptions = listOf(
            PictureOption("u201_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u201_s6_p2_opt2_1", "tersebut di atas", "", R.drawable.art_pos_up, true),
            PictureOption("u201_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u201_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u201_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝愿",
        targetPinyin = "zhùyuàn",
        targetTranslation = "mendoakan / berharap",
        correctAnswer = "mendoakan / berharap",
        audioToSpeak = "祝愿",
        pictureOptions = listOf(
            PictureOption("u201_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u201_s6_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u201_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u201_s6_p2_q3_pc1_opt2", "mendoakan / berharap", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u201_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s6_p2_m3_1", "祝愿", "zhùyuàn", "mendoakan / berharap"),
            MatchPairItem("u201_s6_p2_m3_2", "公开", "gōngkāi", "terbuka / publik"),
            MatchPairItem("u201_s6_p2_m3_3", "上述", "shàngshù", "tersebut di atas")
        )
    ),

    Exercise(
        id = "u201_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbuka / publik",
        sentenceWithBlank = "公开 (________)",
        targetHanzi = "公开",
        targetPinyin = "gōngkāi",
        correctAnswer = "gongkai",
        keyboardKeys = listOf("g", "o", "n", "k", "a", "i", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "公开"
    ),

    Exercise(
        id = "u201_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebut di atas",
        sentenceWithBlank = "上述 (________)",
        targetHanzi = "上述",
        targetPinyin = "shàngshù",
        correctAnswer = "shangshu",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "u", "e", "i", "o", "t", "l", "m"),
        audioToSpeak = "上述"
    ),

    Exercise(
        id = "u201_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "以上 就是 上述 问题 的 解决 方案",
        targetPinyin = "Yǐshàng jiùshì shàngshù wèntí de jiějué fāng’àn",
        targetTranslation = "Demikianlah solusi untuk masalah tersebut di atas.",
        correctAnswer = "Demikianlah solusi untuk masalah tersebut di atas.",
        audioToSpeak = "以上就是上述问题的解决方案",
        options = listOf(
            "Demikianlah solusi untuk masalah tersebut di atas.",
            "Pengenalan suara adalah alat bantu belajar yang bagus.",
            "Dia memanfaatkan internet menjual buah kampungnya ke seluruh negeri.",
            "Dia sekarang menjabat asisten administrasi direktur utama."
        )
    ),

    Exercise(
        id = "u201_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教授 本 周六 将 举办 一 场 公开 讲座",
        targetPinyin = "Jiàoshòu běn zhōuliù jiāng jǔbàn yì chǎng gōngkāi jiǎngzuò",
        targetTranslation = "Profesor Sabtu ini akan mengadakan kuliah umum terbuka.",
        correctAnswer = "Profesor Sabtu ini akan mengadakan kuliah umum terbuka.",
        illustrationRes = 0,
        audioToSpeak = "教授本周六将举办一场公开讲座",
        options = listOf(
            "Profesor Sabtu ini akan mengadakan kuliah umum terbuka.",
            "Standar penilaian lomba sepenuhnya terbuka dan transparan.",
            "Demikianlah solusi untuk masalah tersebut di atas.",
            "Saat membuat pembukuan jangan sampai ceroboh."
        )
    ),

    Exercise(
        id = "u201_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demikianlah solusi untuk masalah tersebut di atas.",
        targetHanzi = "以上 就是 上述 问题 的 解决 方案",
        targetPinyin = "Yǐshàng jiùshì shàngshù wèntí de jiějué fāng’àn",
        wordChips = listOf("上述:shàngshù", "以上:Yǐshàng", "解决:jiějué", "的:de", "就是:jiùshì", "问题:wèntí", "方案:fāng’àn"),
        correctAnswer = "以上,就是,上述,问题,的,解决,方案",
        illustrationRes = 0,
        audioToSpeak = "以上就是上述问题的解决方案"
    ),

    Exercise(
        id = "u201_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor Sabtu ini akan mengadakan kuliah umum terbuka.",
        targetHanzi = "教授 本 周六 将 举办 一 场 公开 讲座",
        targetPinyin = "Jiàoshòu běn zhōuliù jiāng jǔbàn yì chǎng gōngkāi jiǎngzuò",
        wordChips = listOf("场:chǎng", "讲座:jiǎngzuò", "周六:zhōuliù", "将:jiāng", "举办:jǔbàn", "一:yì", "本:běn", "公开:gōngkāi", "教授:Jiàoshòu"),
        correctAnswer = "教授,本,周六,将,举办,一,场,公开,讲座",
        audioToSpeak = "教授本周六将举办一场公开讲座"
    )
)
