package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage3Part1Exercises = listOf(
    Exercise(
        id = "u202_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采集",
        targetPinyin = "cǎijí",
        targetTranslation = "mengumpulkan (sampel/data)",
        correctAnswer = "mengumpulkan (sampel/data)",
        audioToSpeak = "采集",
        pictureOptions = listOf(
            PictureOption("u202_s3_p1_opt1_1", "mengumpulkan (sampel/data)", "", R.drawable.art_calendar_clock, true),
            PictureOption("u202_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u202_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u202_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u202_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜集",
        targetPinyin = "sōují",
        targetTranslation = "mengumpulkan",
        correctAnswer = "mengumpulkan",
        audioToSpeak = "搜集",
        pictureOptions = listOf(
            PictureOption("u202_s3_p1_opt2_1", "mengumpulkan", "", R.drawable.art_rel_care, true),
            PictureOption("u202_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u202_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u202_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u202_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s3_p1_m3_1", "采集", "cǎijí", "mengumpulkan (sampel/data)"),
            MatchPairItem("u202_s3_p1_m3_2", "搜集", "sōují", "mengumpulkan"),
            MatchPairItem("u202_s3_p1_m3_3", "区分", "qūfēn", "membedakan")
        )
    ),

    Exercise(
        id = "u202_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumpulkan (sampel/data)",
        sentenceWithBlank = "采集 (________)",
        targetHanzi = "采集",
        targetPinyin = "cǎijí",
        correctAnswer = "caiji",
        keyboardKeys = listOf("c", "a", "i", "j", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "采集"
    ),

    Exercise(
        id = "u202_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumpulkan",
        sentenceWithBlank = "搜集 (________)",
        targetHanzi = "搜集",
        targetPinyin = "sōují",
        correctAnswer = "souji",
        keyboardKeys = listOf("s", "o", "u", "j", "i", "a", "e", "n", "g", "h", "t", "l"),
        audioToSpeak = "搜集"
    ),

    Exercise(
        id = "u202_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科研 人员 在 山里 采集 了 植物 样本",
        targetPinyin = "Kēyán rényuán zài shānlǐ cǎijí le zhíwù yàngběn",
        targetTranslation = "Peneliti mengumpulkan sampel tumbuhan di gunung.",
        correctAnswer = "Peneliti mengumpulkan sampel tumbuhan di gunung.",
        audioToSpeak = "科研人员在山里采集了植物样本",
        options = listOf(
            "Peneliti mengumpulkan sampel tumbuhan di gunung.",
            "Jadwal rapat hari ini tersusun sangat padat.",
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
            "Penggunaan kedua kata ini sangat mudah dibedakan."
        )
    ),

    Exercise(
        id = "u202_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "写 论文 前 需要 搜集 大量 资料",
        targetPinyin = "Xiě lùnwén qián xūyào sōují dàliàng zīliào",
        targetTranslation = "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
        correctAnswer = "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
        illustrationRes = 0,
        audioToSpeak = "写论文前需要搜集大量资料",
        options = listOf(
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
            "Kami mendekorasi ruang kelas dengan sangat hangat.",
            "Ibu membeli sepotong kain katun yang lembut.",
            "Jembatan batu ini meski tua tetapi masih sangat kokoh."
        )
    ),

    Exercise(
        id = "u202_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peneliti mengumpulkan sampel tumbuhan di gunung.",
        targetHanzi = "科研 人员 在 山里 采集 了 植物 样本",
        targetPinyin = "Kēyán rényuán zài shānlǐ cǎijí le zhíwù yàngběn",
        wordChips = listOf("科研:Kēyán", "人员:rényuán", "在:zài", "山里:shānlǐ", "采集:cǎijí", "了:le", "植物:zhíwù", "样本:yàngběn"),
        correctAnswer = "科研,人员,在,山里,采集,了,植物,样本",
        illustrationRes = 0,
        audioToSpeak = "科研人员在山里采集了植物样本"
    ),

    Exercise(
        id = "u202_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
        targetHanzi = "写 论文 前 需要 搜集 大量 资料",
        targetPinyin = "Xiě lùnwén qián xūyào sōují dàliàng zīliào",
        wordChips = listOf("写:Xiě", "论文:lùnwén", "前:qián", "需要:xūyào", "搜集:sōují", "大量:dàliàng", "资料:zīliào"),
        correctAnswer = "写,论文,前,需要,搜集,大量,资料",
        audioToSpeak = "写论文前需要搜集大量资料"
    )
)

val bab202Stage3Part2Exercises = listOf(
    Exercise(
        id = "u202_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜集",
        targetPinyin = "sōují",
        targetTranslation = "mengumpulkan",
        correctAnswer = "mengumpulkan",
        audioToSpeak = "搜集",
        pictureOptions = listOf(
            PictureOption("u202_s3_p2_opt1_1", "mengumpulkan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u202_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u202_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u202_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u202_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "区分",
        targetPinyin = "qūfēn",
        targetTranslation = "membedakan",
        correctAnswer = "membedakan",
        audioToSpeak = "区分",
        pictureOptions = listOf(
            PictureOption("u202_s3_p2_opt2_1", "membedakan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u202_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u202_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u202_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u202_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s3_p2_m3_1", "采集", "cǎijí", "mengumpulkan (sampel/data)"),
            MatchPairItem("u202_s3_p2_m3_2", "搜集", "sōují", "mengumpulkan"),
            MatchPairItem("u202_s3_p2_m3_3", "区分", "qūfēn", "membedakan")
        )
    ),

    Exercise(
        id = "u202_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengumpulkan",
        sentenceWithBlank = "搜集 (________)",
        targetHanzi = "搜集",
        targetPinyin = "sōují",
        correctAnswer = "souji",
        keyboardKeys = listOf("s", "o", "u", "j", "i", "a", "e", "n", "g", "h", "t", "l"),
        audioToSpeak = "搜集"
    ),

    Exercise(
        id = "u202_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membedakan",
        sentenceWithBlank = "区分 (________)",
        targetHanzi = "区分",
        targetPinyin = "qūfēn",
        correctAnswer = "qufen",
        keyboardKeys = listOf("q", "u", "f", "e", "n", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "区分"
    ),

    Exercise(
        id = "u202_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 个 词 的 用法 很 容易 区分",
        targetPinyin = "Zhè liǎng gè cí de yòngfǎ hěn róngyì qūfēn",
        targetTranslation = "Penggunaan kedua kata ini sangat mudah dibedakan.",
        correctAnswer = "Penggunaan kedua kata ini sangat mudah dibedakan.",
        audioToSpeak = "这两个词的用法很容易区分",
        options = listOf(
            "Penggunaan kedua kata ini sangat mudah dibedakan.",
            "Peneliti mengumpulkan sampel tumbuhan di gunung.",
            "Sebelum menulis tesis perlu mengumpulkan banyak referensi.",
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah."
        )
    ),

    Exercise(
        id = "u202_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 平时 喜欢 搜集 各地 的 明信片",
        targetPinyin = "Tā píngshí xǐhuan sōují gèdì de míngxìnpiàn",
        targetTranslation = "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
        correctAnswer = "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
        illustrationRes = 0,
        audioToSpeak = "他平时喜欢搜集各地的明信片",
        options = listOf(
            "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
            "Ibu membeli sepotong kain katun yang lembut.",
            "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
            "Tugas yang diberikan guru sudah saya selesaikan."
        )
    ),

    Exercise(
        id = "u202_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penggunaan kedua kata ini sangat mudah dibedakan.",
        targetHanzi = "这 两 个 词 的 用法 很 容易 区分",
        targetPinyin = "Zhè liǎng gè cí de yòngfǎ hěn róngyì qūfēn",
        wordChips = listOf("这:Zhè", "两:liǎng", "个:gè", "词:cí", "的:de", "用法:yòngfǎ", "很:hěn", "容易:róngyì", "区分:qūfēn"),
        correctAnswer = "这,两,个,词,的,用法,很,容易,区分",
        illustrationRes = 0,
        audioToSpeak = "这两个词的用法很容易区分"
    ),

    Exercise(
        id = "u202_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sehari-hari suka mengumpulkan kartu pos dari berbagai daerah.",
        targetHanzi = "他 平时 喜欢 搜集 各地 的 明信片",
        targetPinyin = "Tā píngshí xǐhuan sōují gèdì de míngxìnpiàn",
        wordChips = listOf("他:Tā", "平时:píngshí", "喜欢:xǐhuan", "搜集:sōují", "各地:gèdì", "的:de", "明信片:míngxìnpiàn"),
        correctAnswer = "他,平时,喜欢,搜集,各地,的,明信片",
        audioToSpeak = "他平时喜欢搜集各地的明信片"
    )
)
