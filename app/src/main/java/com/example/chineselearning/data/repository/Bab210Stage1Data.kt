package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab210Stage1Part1Exercises = listOf(
    Exercise(
        id = "u210_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "规律作息和均衡饮食能提高免疫力",
        targetPinyin = "Guīlǜ zuòxī hé jūnhéng yǐnshí néng tígāo miǎnyì lì",
        targetTranslation = "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas.",
        dialogueSpeakerText = "坚持锻炼可以增强身体抵抗疾病的能力",
        dialogueSpeakerPinyin = "Jiānchí duànliàn kěyǐ zēngqiáng shēntǐ dǐkàng jíbìng de nénglì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("饮食:yǐnshí", "免疫:miǎnyì", "提高:tígāo", "规律:Guīlǜ", "均衡:jūnhéng", "和:hé", "能:néng", "力:lì", "作息:zuòxī"),
        correctAnswer = "规律,作息,和,均衡,饮食,能,提高,免疫,力",
        audioToSpeak = "规律作息和均衡饮食能提高免疫力"
    ),
    Exercise(
        id = "u210_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坚持锻炼可以增强身体抵抗疾病的能力",
        targetPinyin = "Jiānchí duànliàn kěyǐ zēngqiáng shēntǐ dǐkàng jíbìng de nénglì",
        targetTranslation = "Rutin berolahraga memperkuat daya tahan tubuh melawan penyakit.",
        dialogueSpeakerText = "规律作息和均衡饮食能提高免疫力",
        dialogueSpeakerPinyin = "Guīlǜ zuòxī hé jūnhéng yǐnshí néng tígāo miǎnyì lì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("疾病:jíbìng", "抵抗:dǐkàng", "身体:shēntǐ", "锻炼:duànliàn", "的:de", "可以:kěyǐ", "能力:nénglì", "坚持:Jiānchí", "增强:zēngqiáng"),
        correctAnswer = "坚持,锻炼,可以,增强,身体,抵抗,疾病,的,能力",
        audioToSpeak = "坚持锻炼可以增强身体抵抗疾病的能力"
    ),
    Exercise(
        id = "u210_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "规律作息和均衡饮食能提高免疫力",
        targetPinyin = "Guīlǜ zuòxī hé jūnhéng yǐnshí néng tígāo miǎnyì lì",
        targetTranslation = "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas.",
        sentenceWithBlank = "____ 作息 和 均衡 饮食 能 提高 免疫 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("规律:Guīlǜ", "力:lì", "饮食:yǐnshí", "免疫:miǎnyì"),
        correctAnswer = "规律,力",
        audioToSpeak = "规律作息和均衡饮食能提高免疫力"
    ),
    Exercise(
        id = "u210_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坚持锻炼可以增强身体抵抗疾病的能力",
        targetPinyin = "Jiānchí duànliàn kěyǐ zēngqiáng shēntǐ dǐkàng jíbìng de nénglì",
        targetTranslation = "Rutin berolahraga memperkuat daya tahan tubuh melawan penyakit.",
        sentenceWithBlank = "____ 锻炼 可以 增强 身体 抵抗 疾病 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坚持:Jiānchí", "能力:nénglì", "疾病:jíbìng", "抵抗:dǐkàng"),
        correctAnswer = "坚持,能力",
        audioToSpeak = "坚持锻炼可以增强身体抵抗疾病的能力"
    ),
    Exercise(
        id = "u210_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免疫",
        targetPinyin = "miǎnyì",
        targetTranslation = "imun / kekebalan tubuh",
        correctAnswer = "imun / kekebalan tubuh",
        audioToSpeak = "免疫",
        pictureOptions = listOf(
            PictureOption("u210_s1_p1_opt1_1", "imun / kekebalan tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u210_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u210_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抵抗",
        targetPinyin = "dǐkàng",
        targetTranslation = "melawan / daya tahan",
        correctAnswer = "melawan / daya tahan",
        audioToSpeak = "抵抗",
        pictureOptions = listOf(
            PictureOption("u210_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u210_s1_p1_opt2_1", "melawan / daya tahan", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u210_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u210_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保健",
        targetPinyin = "bǎojiàn",
        targetTranslation = "perawatan kesehatan",
        correctAnswer = "perawatan kesehatan",
        audioToSpeak = "保健",
        pictureOptions = listOf(
            PictureOption("u210_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u210_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u210_s1_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u210_s1_p1_q3_pc1_opt2", "perawatan kesehatan", "", R.drawable.art_med_healthy, true)
        )
    ),
    Exercise(
        id = "u210_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s1_p1_m3_1", "免疫", "miǎnyì", "imun / kekebalan tubuh"),
            MatchPairItem("u210_s1_p1_m3_2", "抵抗", "dǐkàng", "melawan / daya tahan"),
            MatchPairItem("u210_s1_p1_m3_3", "保健", "bǎojiàn", "perawatan kesehatan")
        )
    ),

    Exercise(
        id = "u210_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "imun / kekebalan tubuh",
        sentenceWithBlank = "免疫 (________)",
        targetHanzi = "免疫",
        targetPinyin = "miǎnyì",
        correctAnswer = "mianyi",
        keyboardKeys = listOf("m", "i", "a", "n", "y", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "免疫"
    ),

    Exercise(
        id = "u210_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melawan / daya tahan",
        sentenceWithBlank = "抵抗 (________)",
        targetHanzi = "抵抗",
        targetPinyin = "dǐkàng",
        correctAnswer = "dikang",
        keyboardKeys = listOf("d", "i", "k", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "抵抗"
    ),

    Exercise(
        id = "u210_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "规律 作息 和 均衡 饮食 能 提高 免疫 力",
        targetPinyin = "Guīlǜ zuòxī hé jūnhéng yǐnshí néng tígāo miǎnyì lì",
        targetTranslation = "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas.",
        correctAnswer = "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas.",
        audioToSpeak = "规律作息和均衡饮食能提高免疫力",
        options = listOf(
            "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas.",
            "Alat medis rumah sakit harus disterilkan sebelum setiap pemakaian.",
            "Jamur liar berwarna mencolok sering kali beracun.",
            "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi."
        )
    ),

    Exercise(
        id = "u210_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坚持 锻炼 可以 增强 身体 抵抗 疾病 的 能力",
        targetPinyin = "Jiānchí duànliàn kěyǐ zēngqiáng shēntǐ dǐkàng jíbìng de nénglì",
        targetTranslation = "Rutin berolahraga memperkuat daya tahan tubuh melawan penyakit.",
        correctAnswer = "Rutin berolahraga memperkuat daya tahan tubuh melawan penyakit.",
        illustrationRes = 0,
        audioToSpeak = "坚持锻炼可以增强身体抵抗疾病的能力",
        options = listOf(
            "Rutin berolahraga memperkuat daya tahan tubuh melawan penyakit.",
            "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
            "Komunikasi terbuka bisa menghilangkan kesalahpahaman."
        )
    ),

    Exercise(
        id = "u210_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jadwal teratur dan makan seimbang bisa meningkatkan imunitas.",
        targetHanzi = "规律 作息 和 均衡 饮食 能 提高 免疫 力",
        targetPinyin = "Guīlǜ zuòxī hé jūnhéng yǐnshí néng tígāo miǎnyì lì",
        wordChips = listOf("饮食:yǐnshí", "免疫:miǎnyì", "提高:tígāo", "规律:Guīlǜ", "均衡:jūnhéng", "和:hé", "能:néng", "力:lì", "作息:zuòxī"),
        correctAnswer = "规律,作息,和,均衡,饮食,能,提高,免疫,力",
        illustrationRes = 0,
        audioToSpeak = "规律作息和均衡饮食能提高免疫力"
    ),

    Exercise(
        id = "u210_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rutin berolahraga memperkuat daya tahan tubuh melawan penyakit.",
        targetHanzi = "坚持 锻炼 可以 增强 身体 抵抗 疾病 的 能力",
        targetPinyin = "Jiānchí duànliàn kěyǐ zēngqiáng shēntǐ dǐkàng jíbìng de nénglì",
        wordChips = listOf("疾病:jíbìng", "抵抗:dǐkàng", "身体:shēntǐ", "锻炼:duànliàn", "的:de", "可以:kěyǐ", "能力:nénglì", "坚持:Jiānchí", "增强:zēngqiáng"),
        correctAnswer = "坚持,锻炼,可以,增强,身体,抵抗,疾病,的,能力",
        audioToSpeak = "坚持锻炼可以增强身体抵抗疾病的能力"
    )
)

val bab210Stage1Part2Exercises = listOf(
    Exercise(
        id = "u210_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抵抗",
        targetPinyin = "dǐkàng",
        targetTranslation = "melawan / daya tahan",
        correctAnswer = "melawan / daya tahan",
        audioToSpeak = "抵抗",
        pictureOptions = listOf(
            PictureOption("u210_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u210_s1_p2_opt1_1", "melawan / daya tahan", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u210_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u210_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保健",
        targetPinyin = "bǎojiàn",
        targetTranslation = "perawatan kesehatan",
        correctAnswer = "perawatan kesehatan",
        audioToSpeak = "保健",
        pictureOptions = listOf(
            PictureOption("u210_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u210_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u210_s1_p2_opt2_1", "perawatan kesehatan", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u210_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "免疫",
        targetPinyin = "miǎnyì",
        targetTranslation = "imun / kekebalan tubuh",
        correctAnswer = "imun / kekebalan tubuh",
        audioToSpeak = "免疫",
        pictureOptions = listOf(
            PictureOption("u210_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u210_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u210_s1_p2_q3_pc1_opt4", "imun / kekebalan tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u210_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u210_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u210_s1_p2_m3_1", "免疫", "miǎnyì", "imun / kekebalan tubuh"),
            MatchPairItem("u210_s1_p2_m3_2", "抵抗", "dǐkàng", "melawan / daya tahan"),
            MatchPairItem("u210_s1_p2_m3_3", "保健", "bǎojiàn", "perawatan kesehatan")
        )
    ),

    Exercise(
        id = "u210_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melawan / daya tahan",
        sentenceWithBlank = "抵抗 (________)",
        targetHanzi = "抵抗",
        targetPinyin = "dǐkàng",
        correctAnswer = "dikang",
        keyboardKeys = listOf("d", "i", "k", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "抵抗"
    ),

    Exercise(
        id = "u210_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perawatan kesehatan",
        sentenceWithBlank = "保健 (________)",
        targetHanzi = "保健",
        targetPinyin = "bǎojiàn",
        correctAnswer = "baojian",
        keyboardKeys = listOf("b", "a", "o", "j", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "保健"
    ),

    Exercise(
        id = "u210_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 每天 早上 都 会 做 一 套 养生 保健 操",
        targetPinyin = "Nǎinai měitiān zǎoshang dōu huì zuò yí tào yǎngshēng bǎojiàn cāo",
        targetTranslation = "Nenek setiap pagi selalu melakukan senam kesehatan.",
        correctAnswer = "Nenek setiap pagi selalu melakukan senam kesehatan.",
        audioToSpeak = "奶奶每天早上都会做一套养生保健操",
        options = listOf(
            "Nenek setiap pagi selalu melakukan senam kesehatan.",
            "Jamur liar berwarna mencolok sering kali beracun.",
            "Pergantian musim adalah masa tinggi kambuhnya rinitis alergi.",
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai."
        )
    ),

    Exercise(
        id = "u210_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "孩子 的 免疫 系统 还 在 发育 阶段",
        targetPinyin = "Háizi de miǎnyì xìtǒng hái zài fāyù jiēduàn",
        targetTranslation = "Sistem kekebalan tubuh anak masih dalam tahap perkembangan.",
        correctAnswer = "Sistem kekebalan tubuh anak masih dalam tahap perkembangan.",
        illustrationRes = 0,
        audioToSpeak = "孩子的免疫系统还在发育阶段",
        options = listOf(
            "Sistem kekebalan tubuh anak masih dalam tahap perkembangan.",
            "Alat makan yang rutin disterilkan suhu tinggi lebih tenang dipakai.",
            "Komunikasi terbuka bisa menghilangkan kesalahpahaman.",
            "Berenang setengah jam bisa membakar banyak kalori."
        )
    ),

    Exercise(
        id = "u210_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek setiap pagi selalu melakukan senam kesehatan.",
        targetHanzi = "奶奶 每天 早上 都 会 做 一 套 养生 保健 操",
        targetPinyin = "Nǎinai měitiān zǎoshang dōu huì zuò yí tào yǎngshēng bǎojiàn cāo",
        wordChips = listOf("奶奶:Nǎinai", "保健:bǎojiàn", "养生:yǎngshēng", "会:huì", "都:dōu", "做:zuò", "早上:zǎoshang", "操:cāo", "套:tào", "每天:měitiān", "一:yí"),
        correctAnswer = "奶奶,每天,早上,都,会,做,一,套,养生,保健,操",
        illustrationRes = 0,
        audioToSpeak = "奶奶每天早上都会做一套养生保健操"
    ),

    Exercise(
        id = "u210_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sistem kekebalan tubuh anak masih dalam tahap perkembangan.",
        targetHanzi = "孩子 的 免疫 系统 还 在 发育 阶段",
        targetPinyin = "Háizi de miǎnyì xìtǒng hái zài fāyù jiēduàn",
        wordChips = listOf("阶段:jiēduàn", "免疫:miǎnyì", "系统:xìtǒng", "发育:fāyù", "的:de", "还:hái", "在:zài", "孩子:Háizi"),
        correctAnswer = "孩子,的,免疫,系统,还,在,发育,阶段",
        audioToSpeak = "孩子的免疫系统还在发育阶段"
    )
)
