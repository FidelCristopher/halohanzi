package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage4Part1Exercises = listOf(
    Exercise(
        id = "u189_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年冬天的这场大雪非常罕见",
        targetPinyin = "Jīnnián dōngtiān de zhè chǎng dàxuě fēicháng hǎnjiàn",
        targetTranslation = "Salju lebat musim dingin tahun ini sangat langka.",
        dialogueSpeakerText = "校长明天将会见来访的客人",
        dialogueSpeakerPinyin = "Xiàozhǎng míngtiān jiāng huìjiàn láifǎng de kèrén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大雪:dàxuě", "场:chǎng", "的:de", "非常:fēicháng", "冬天:dōngtiān", "这:zhè", "罕见:hǎnjiàn", "今年:Jīnnián"),
        correctAnswer = "今年,冬天,的,这,场,大雪,非常,罕见",
        audioToSpeak = "今年冬天的这场大雪非常罕见"
    ),
    Exercise(
        id = "u189_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "校长明天将会见来访的客人",
        targetPinyin = "Xiàozhǎng míngtiān jiāng huìjiàn láifǎng de kèrén",
        targetTranslation = "Kepala sekolah besok akan menemui tamu yang berkunjung.",
        dialogueSpeakerText = "今年冬天的这场大雪非常罕见",
        dialogueSpeakerPinyin = "Jīnnián dōngtiān de zhè chǎng dàxuě fēicháng hǎnjiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("将:jiāng", "校长:Xiàozhǎng", "会见:huìjiàn", "客人:kèrén", "来访:láifǎng", "明天:míngtiān", "的:de"),
        correctAnswer = "校长,明天,将,会见,来访,的,客人",
        audioToSpeak = "校长明天将会见来访的客人"
    ),
    Exercise(
        id = "u189_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年冬天的这场大雪非常罕见",
        targetPinyin = "Jīnnián dōngtiān de zhè chǎng dàxuě fēicháng hǎnjiàn",
        targetTranslation = "Salju lebat musim dingin tahun ini sangat langka.",
        sentenceWithBlank = "____ 冬天 的 这 场 大雪 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "罕见:hǎnjiàn", "大雪:dàxuě", "场:chǎng"),
        correctAnswer = "今年,罕见",
        audioToSpeak = "今年冬天的这场大雪非常罕见"
    ),
    Exercise(
        id = "u189_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "校长明天将会见来访的客人",
        targetPinyin = "Xiàozhǎng míngtiān jiāng huìjiàn láifǎng de kèrén",
        targetTranslation = "Kepala sekolah besok akan menemui tamu yang berkunjung.",
        sentenceWithBlank = "____ 明天 将 会见 来访 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("校长:Xiàozhǎng", "客人:kèrén", "将:jiāng", "会见:huìjiàn"),
        correctAnswer = "校长,客人",
        audioToSpeak = "校长明天将会见来访的客人"
    ),
    Exercise(
        id = "u189_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罕见",
        targetPinyin = "hǎnjiàn",
        targetTranslation = "langka / jarang terjadi",
        correctAnswer = "langka / jarang terjadi",
        audioToSpeak = "罕见",
        pictureOptions = listOf(
            PictureOption("u189_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u189_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u189_s4_p1_opt1_1", "langka / jarang terjadi", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u189_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会见",
        targetPinyin = "huìjiàn",
        targetTranslation = "bertemu resmi / menemui",
        correctAnswer = "bertemu resmi / menemui",
        audioToSpeak = "会见",
        pictureOptions = listOf(
            PictureOption("u189_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u189_s4_p1_opt2_1", "bertemu resmi / menemui", "", R.drawable.art_work_clipboard, true),
            PictureOption("u189_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u189_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u189_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占有",
        targetPinyin = "zhànyǒu",
        targetTranslation = "memiliki / menguasai",
        correctAnswer = "memiliki / menguasai",
        audioToSpeak = "占有",
        pictureOptions = listOf(
            PictureOption("u189_s4_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u189_s4_p1_q3_pc1_opt4", "memiliki / menguasai", "", R.drawable.art_food_noodles, true),
            PictureOption("u189_s4_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u189_s4_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u189_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s4_p1_m3_1", "罕见", "hǎnjiàn", "langka / jarang terjadi"),
            MatchPairItem("u189_s4_p1_m3_2", "会见", "huìjiàn", "bertemu resmi / menemui"),
            MatchPairItem("u189_s4_p1_m3_3", "占有", "zhànyǒu", "memiliki / menguasai")
        )
    ),

    Exercise(
        id = "u189_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "langka / jarang terjadi",
        sentenceWithBlank = "罕见 (________)",
        targetHanzi = "罕见",
        targetPinyin = "hǎnjiàn",
        correctAnswer = "hanjian",
        keyboardKeys = listOf("h", "a", "n", "j", "i", "e", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "罕见"
    ),

    Exercise(
        id = "u189_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu resmi / menemui",
        sentenceWithBlank = "会见 (________)",
        targetHanzi = "会见",
        targetPinyin = "huìjiàn",
        correctAnswer = "huijian",
        keyboardKeys = listOf("h", "u", "i", "j", "a", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "会见"
    ),

    Exercise(
        id = "u189_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 冬天 的 这 场 大雪 非常 罕见",
        targetPinyin = "Jīnnián dōngtiān de zhè chǎng dàxuě fēicháng hǎnjiàn",
        targetTranslation = "Salju lebat musim dingin tahun ini sangat langka.",
        correctAnswer = "Salju lebat musim dingin tahun ini sangat langka.",
        audioToSpeak = "今年冬天的这场大雪非常罕见",
        options = listOf(
            "Salju lebat musim dingin tahun ini sangat langka.",
            "Dia memaparkan jalannya peristiwa dengan jelas.",
            "Soal ini tampaknya mudah padahal sangat sulit.",
            "Selera estetika desainer ini sangat unik."
        )
    ),

    Exercise(
        id = "u189_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "校长 明天 将 会见 来访 的 客人",
        targetPinyin = "Xiàozhǎng míngtiān jiāng huìjiàn láifǎng de kèrén",
        targetTranslation = "Kepala sekolah besok akan menemui tamu yang berkunjung.",
        correctAnswer = "Kepala sekolah besok akan menemui tamu yang berkunjung.",
        illustrationRes = 0,
        audioToSpeak = "校长明天将会见来访的客人",
        options = listOf(
            "Kepala sekolah besok akan menemui tamu yang berkunjung.",
            "Tumbuhan ini sangat langka di alam liar.",
            "Jangan menekan dirimu sendiri terlalu keras.",
            "Tugas hari ini jangan sampai ditunda ke besok."
        )
    ),

    Exercise(
        id = "u189_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Salju lebat musim dingin tahun ini sangat langka.",
        targetHanzi = "今年 冬天 的 这 场 大雪 非常 罕见",
        targetPinyin = "Jīnnián dōngtiān de zhè chǎng dàxuě fēicháng hǎnjiàn",
        wordChips = listOf("大雪:dàxuě", "场:chǎng", "的:de", "非常:fēicháng", "冬天:dōngtiān", "这:zhè", "罕见:hǎnjiàn", "今年:Jīnnián"),
        correctAnswer = "今年,冬天,的,这,场,大雪,非常,罕见",
        illustrationRes = 0,
        audioToSpeak = "今年冬天的这场大雪非常罕见"
    ),

    Exercise(
        id = "u189_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kepala sekolah besok akan menemui tamu yang berkunjung.",
        targetHanzi = "校长 明天 将 会见 来访 的 客人",
        targetPinyin = "Xiàozhǎng míngtiān jiāng huìjiàn láifǎng de kèrén",
        wordChips = listOf("将:jiāng", "校长:Xiàozhǎng", "会见:huìjiàn", "客人:kèrén", "来访:láifǎng", "明天:míngtiān", "的:de"),
        correctAnswer = "校长,明天,将,会见,来访,的,客人",
        audioToSpeak = "校长明天将会见来访的客人"
    )
)

val bab189Stage4Part2Exercises = listOf(
    Exercise(
        id = "u189_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会见",
        targetPinyin = "huìjiàn",
        targetTranslation = "bertemu resmi / menemui",
        correctAnswer = "bertemu resmi / menemui",
        audioToSpeak = "会见",
        pictureOptions = listOf(
            PictureOption("u189_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u189_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u189_s4_p2_opt1_1", "bertemu resmi / menemui", "", R.drawable.art_work_clipboard, true),
            PictureOption("u189_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u189_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占有",
        targetPinyin = "zhànyǒu",
        targetTranslation = "memiliki / menguasai",
        correctAnswer = "memiliki / menguasai",
        audioToSpeak = "占有",
        pictureOptions = listOf(
            PictureOption("u189_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u189_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u189_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u189_s4_p2_opt2_1", "memiliki / menguasai", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u189_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罕见",
        targetPinyin = "hǎnjiàn",
        targetTranslation = "langka / jarang terjadi",
        correctAnswer = "langka / jarang terjadi",
        audioToSpeak = "罕见",
        pictureOptions = listOf(
            PictureOption("u189_s4_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u189_s4_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u189_s4_p2_q3_pc1_opt1", "langka / jarang terjadi", "", R.drawable.art_gram_future, true),
            PictureOption("u189_s4_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u189_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s4_p2_m3_1", "罕见", "hǎnjiàn", "langka / jarang terjadi"),
            MatchPairItem("u189_s4_p2_m3_2", "会见", "huìjiàn", "bertemu resmi / menemui"),
            MatchPairItem("u189_s4_p2_m3_3", "占有", "zhànyǒu", "memiliki / menguasai")
        )
    ),

    Exercise(
        id = "u189_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu resmi / menemui",
        sentenceWithBlank = "会见 (________)",
        targetHanzi = "会见",
        targetPinyin = "huìjiàn",
        correctAnswer = "huijian",
        keyboardKeys = listOf("h", "u", "i", "j", "a", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "会见"
    ),

    Exercise(
        id = "u189_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memiliki / menguasai",
        sentenceWithBlank = "占有 (________)",
        targetHanzi = "占有",
        targetPinyin = "zhànyǒu",
        correctAnswer = "zhanyou",
        keyboardKeys = listOf("z", "h", "a", "n", "y", "o", "u", "e", "i", "g", "s", "t"),
        audioToSpeak = "占有"
    ),

    Exercise(
        id = "u189_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 公司 占有 很 大 的 市场 份额",
        targetPinyin = "Zhè jiā gōngsī zhànyǒu hěn dà de shìchǎng fèn’é",
        targetTranslation = "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
        correctAnswer = "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
        audioToSpeak = "这家公司占有很大的市场份额",
        options = listOf(
            "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
            "Soal ini tampaknya mudah padahal sangat sulit.",
            "Selera estetika desainer ini sangat unik.",
            "Salju lebat musim dingin tahun ini sangat langka."
        )
    ),

    Exercise(
        id = "u189_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 种 植物 在 野外 十分 罕见",
        targetPinyin = "Zhè zhǒng zhíwù zài yěwài shífēn hǎnjiàn",
        targetTranslation = "Tumbuhan ini sangat langka di alam liar.",
        correctAnswer = "Tumbuhan ini sangat langka di alam liar.",
        illustrationRes = 0,
        audioToSpeak = "这种植物在野外十分罕见",
        options = listOf(
            "Tumbuhan ini sangat langka di alam liar.",
            "Jangan menekan dirimu sendiri terlalu keras.",
            "Tugas hari ini jangan sampai ditunda ke besok.",
            "Tali sepatu longgar, cepat ikat dengan baik."
        )
    ),

    Exercise(
        id = "u189_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan ini menguasai pangsa pasar yang sangat besar.",
        targetHanzi = "这 家 公司 占有 很 大 的 市场 份额",
        targetPinyin = "Zhè jiā gōngsī zhànyǒu hěn dà de shìchǎng fèn’é",
        wordChips = listOf("很:hěn", "的:de", "公司:gōngsī", "这:Zhè", "大:dà", "占有:zhànyǒu", "市场:shìchǎng", "份额:fèn’é", "家:jiā"),
        correctAnswer = "这,家,公司,占有,很,大,的,市场,份额",
        illustrationRes = 0,
        audioToSpeak = "这家公司占有很大的市场份额"
    ),

    Exercise(
        id = "u189_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tumbuhan ini sangat langka di alam liar.",
        targetHanzi = "这 种 植物 在 野外 十分 罕见",
        targetPinyin = "Zhè zhǒng zhíwù zài yěwài shífēn hǎnjiàn",
        wordChips = listOf("十分:shífēn", "种:zhǒng", "这:Zhè", "野外:yěwài", "在:zài", "罕见:hǎnjiàn", "植物:zhíwù"),
        correctAnswer = "这,种,植物,在,野外,十分,罕见",
        audioToSpeak = "这种植物在野外十分罕见"
    )
)
