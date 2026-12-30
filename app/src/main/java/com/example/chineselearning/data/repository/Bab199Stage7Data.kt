package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage7Part1Exercises = listOf(
    Exercise(
        id = "u199_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这篇散文细腻地描写了故乡的秋天",
        targetPinyin = "Zhè piān sǎnwén xìnì de miáoxiě le gùxiāng de qiūtiān",
        targetTranslation = "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
        dialogueSpeakerText = "我在大学加入了摄影社",
        dialogueSpeakerPinyin = "Wǒ zài dàxué jiārù le shèyǐng shè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("描写:miáoxiě", "地:de", "故乡:gùxiāng", "篇:piān", "这:Zhè", "秋天:qiūtiān", "散文:sǎnwén", "细腻:xìnì", "的:de", "了:le"),
        correctAnswer = "这,篇,散文,细腻,地,描写,了,故乡,的,秋天",
        audioToSpeak = "这篇散文细腻地描写了故乡的秋天"
    ),
    Exercise(
        id = "u199_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在大学加入了摄影社",
        targetPinyin = "Wǒ zài dàxué jiārù le shèyǐng shè",
        targetTranslation = "Di universitas saya bergabung dengan klub fotografi.",
        dialogueSpeakerText = "这篇散文细腻地描写了故乡的秋天",
        dialogueSpeakerPinyin = "Zhè piān sǎnwén xìnì de miáoxiě le gùxiāng de qiūtiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大学:dàxué", "社:shè", "在:zài", "我:Wǒ", "了:le", "摄影:shèyǐng", "加入:jiārù"),
        correctAnswer = "我,在,大学,加入,了,摄影,社",
        audioToSpeak = "我在大学加入了摄影社"
    ),
    Exercise(
        id = "u199_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这篇散文细腻地描写了故乡的秋天",
        targetPinyin = "Zhè piān sǎnwén xìnì de miáoxiě le gùxiāng de qiūtiān",
        targetTranslation = "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
        sentenceWithBlank = "____ 篇 散文 细腻 地 描写 了 故乡 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "秋天:qiūtiān", "描写:miáoxiě", "地:de"),
        correctAnswer = "这,秋天",
        audioToSpeak = "这篇散文细腻地描写了故乡的秋天"
    ),
    Exercise(
        id = "u199_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在大学加入了摄影社",
        targetPinyin = "Wǒ zài dàxué jiārù le shèyǐng shè",
        targetTranslation = "Di universitas saya bergabung dengan klub fotografi.",
        sentenceWithBlank = "____ 在 大学 加入 了 摄影 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "社:shè", "大学:dàxué", "在:zài"),
        correctAnswer = "我,社",
        audioToSpeak = "我在大学加入了摄影社"
    ),
    Exercise(
        id = "u199_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "描写",
        targetPinyin = "miáoxiě",
        targetTranslation = "menggambarkan",
        correctAnswer = "menggambarkan",
        audioToSpeak = "描写",
        pictureOptions = listOf(
            PictureOption("u199_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u199_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u199_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u199_s7_p1_opt1_1", "menggambarkan", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u199_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "社",
        targetPinyin = "shè",
        targetTranslation = "lembaga / perkumpulan / klub",
        correctAnswer = "lembaga / perkumpulan / klub",
        audioToSpeak = "社",
        pictureOptions = listOf(
            PictureOption("u199_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s7_p1_opt2_1", "lembaga / perkumpulan / klub", "", R.drawable.art_fam_home, true),
            PictureOption("u199_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u199_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u199_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s7_p1_m3_1", "描写", "miáoxiě", "menggambarkan"),
            MatchPairItem("u199_s7_p1_m3_2", "社", "shè", "lembaga / perkumpulan / klub")
        )
    ),

    Exercise(
        id = "u199_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggambarkan",
        sentenceWithBlank = "描写 (________)",
        targetHanzi = "描写",
        targetPinyin = "miáoxiě",
        correctAnswer = "miaoxie",
        keyboardKeys = listOf("m", "i", "a", "o", "x", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "描写"
    ),

    Exercise(
        id = "u199_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembaga / perkumpulan / klub",
        sentenceWithBlank = "社 (________)",
        targetHanzi = "社",
        targetPinyin = "shè",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "社"
    ),

    Exercise(
        id = "u199_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 篇 散文 细腻 地 描写 了 故乡 的 秋天",
        targetPinyin = "Zhè piān sǎnwén xìnì de miáoxiě le gùxiāng de qiūtiān",
        targetTranslation = "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
        correctAnswer = "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
        audioToSpeak = "这篇散文细腻地描写了故乡的秋天",
        options = listOf(
            "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
            "Bagaimana pandanganmu tentang pola kerja jarak jauh?",
            "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
            "Mengurus paspor perlu menyiapkan foto ukuran dua cun."
        )
    ),

    Exercise(
        id = "u199_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 大学 加入 了 摄影 社",
        targetPinyin = "Wǒ zài dàxué jiārù le shèyǐng shè",
        targetTranslation = "Di universitas saya bergabung dengan klub fotografi.",
        correctAnswer = "Di universitas saya bergabung dengan klub fotografi.",
        illustrationRes = 0,
        audioToSpeak = "我在大学加入了摄影社",
        options = listOf(
            "Di universitas saya bergabung dengan klub fotografi.",
            "Dia memperlakukan orang dengan tulus dan sangat disukai.",
            "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
            "Penggambaran psikologi tokoh oleh penulis sangat memukau."
        )
    ),

    Exercise(
        id = "u199_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
        targetHanzi = "这 篇 散文 细腻 地 描写 了 故乡 的 秋天",
        targetPinyin = "Zhè piān sǎnwén xìnì de miáoxiě le gùxiāng de qiūtiān",
        wordChips = listOf("描写:miáoxiě", "地:de", "故乡:gùxiāng", "篇:piān", "这:Zhè", "秋天:qiūtiān", "散文:sǎnwén", "细腻:xìnì", "的:de", "了:le"),
        correctAnswer = "这,篇,散文,细腻,地,描写,了,故乡,的,秋天",
        illustrationRes = 0,
        audioToSpeak = "这篇散文细腻地描写了故乡的秋天"
    ),

    Exercise(
        id = "u199_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di universitas saya bergabung dengan klub fotografi.",
        targetHanzi = "我 在 大学 加入 了 摄影 社",
        targetPinyin = "Wǒ zài dàxué jiārù le shèyǐng shè",
        wordChips = listOf("大学:dàxué", "社:shè", "在:zài", "我:Wǒ", "了:le", "摄影:shèyǐng", "加入:jiārù"),
        correctAnswer = "我,在,大学,加入,了,摄影,社",
        audioToSpeak = "我在大学加入了摄影社"
    )
)

val bab199Stage7Part2Exercises = listOf(
    Exercise(
        id = "u199_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "社",
        targetPinyin = "shè",
        targetTranslation = "lembaga / perkumpulan / klub",
        correctAnswer = "lembaga / perkumpulan / klub",
        audioToSpeak = "社",
        pictureOptions = listOf(
            PictureOption("u199_s7_p2_opt1_1", "lembaga / perkumpulan / klub", "", R.drawable.art_fam_home, true),
            PictureOption("u199_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u199_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u199_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u199_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "描写",
        targetPinyin = "miáoxiě",
        targetTranslation = "menggambarkan",
        correctAnswer = "menggambarkan",
        audioToSpeak = "描写",
        pictureOptions = listOf(
            PictureOption("u199_s7_p2_q2_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u199_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u199_s7_p2_q2_pc1_opt2", "menggambarkan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u199_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u199_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s7_p2_m2_1", "描写", "miáoxiě", "menggambarkan"),
            MatchPairItem("u199_s7_p2_m2_2", "社", "shè", "lembaga / perkumpulan / klub")
        )
    ),

    Exercise(
        id = "u199_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lembaga / perkumpulan / klub",
        sentenceWithBlank = "社 (________)",
        targetHanzi = "社",
        targetPinyin = "shè",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "社"
    ),

    Exercise(
        id = "u199_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作者 对 人物 心理 的 描写 非常 精彩",
        targetPinyin = "Zuòzhě duì rénwù xīnlǐ de miáoxiě fēicháng jīngcǎi",
        targetTranslation = "Penggambaran psikologi tokoh oleh penulis sangat memukau.",
        correctAnswer = "Penggambaran psikologi tokoh oleh penulis sangat memukau.",
        audioToSpeak = "作者对人物心理的描写非常精彩",
        options = listOf(
            "Penggambaran psikologi tokoh oleh penulis sangat memukau.",
            "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
            "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
            "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu."
        )
    ),

    Exercise(
        id = "u199_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 旅行 社 的 服务 口碑 很 好",
        targetPinyin = "Zhè jiā lǚxíng shè de fúwù kǒubēi hěn hǎo",
        targetTranslation = "Reputasi layanan agen perjalanan ini sangat baik.",
        correctAnswer = "Reputasi layanan agen perjalanan ini sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "这家旅行社的服务口碑很好",
        options = listOf(
            "Reputasi layanan agen perjalanan ini sangat baik.",
            "Esai ini menggambarkan musim gugur kampung halaman dengan halus.",
            "Di universitas saya bergabung dengan klub fotografi.",
            "Penggambaran psikologi tokoh oleh penulis sangat memukau."
        )
    ),

    Exercise(
        id = "u199_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penggambaran psikologi tokoh oleh penulis sangat memukau.",
        targetHanzi = "作者 对 人物 心理 的 描写 非常 精彩",
        targetPinyin = "Zuòzhě duì rénwù xīnlǐ de miáoxiě fēicháng jīngcǎi",
        wordChips = listOf("描写:miáoxiě", "作者:Zuòzhě", "的:de", "非常:fēicháng", "对:duì", "人物:rénwù", "心理:xīnlǐ", "精彩:jīngcǎi"),
        correctAnswer = "作者,对,人物,心理,的,描写,非常,精彩",
        illustrationRes = 0,
        audioToSpeak = "作者对人物心理的描写非常精彩"
    ),

    Exercise(
        id = "u199_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Reputasi layanan agen perjalanan ini sangat baik.",
        targetHanzi = "这 家 旅行 社 的 服务 口碑 很 好",
        targetPinyin = "Zhè jiā lǚxíng shè de fúwù kǒubēi hěn hǎo",
        wordChips = listOf("很:hěn", "好:hǎo", "社:shè", "家:jiā", "旅行:lǚxíng", "口碑:kǒubēi", "这:Zhè", "服务:fúwù", "的:de"),
        correctAnswer = "这,家,旅行,社,的,服务,口碑,很,好",
        audioToSpeak = "这家旅行社的服务口碑很好"
    )
)
