package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage2Part1Exercises = listOf(
    Exercise(
        id = "u191_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子们渴望早点见到爸爸",
        targetPinyin = "Háizi men kěwàng zǎodiǎn jiàndào bàba",
        targetTranslation = "Anak-anak sangat mendambakan segera bertemu ayah.",
        dialogueSpeakerText = "大家都盼望着假期快点到来",
        dialogueSpeakerPinyin = "Dàjiā dōu pànwàng zhe jiàqī kuàidiǎn dàolái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("孩子:Háizi", "早点:zǎodiǎn", "见到:jiàndào", "们:men", "渴望:kěwàng", "爸爸:bàba"),
        correctAnswer = "孩子,们,渴望,早点,见到,爸爸",
        audioToSpeak = "孩子们渴望早点见到爸爸"
    ),
    Exercise(
        id = "u191_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都盼望着假期快点到来",
        targetPinyin = "Dàjiā dōu pànwàng zhe jiàqī kuàidiǎn dàolái",
        targetTranslation = "Semua orang menanti-nantikan liburan segera tiba.",
        dialogueSpeakerText = "孩子们渴望早点见到爸爸",
        dialogueSpeakerPinyin = "Háizi men kěwàng zǎodiǎn jiàndào bàba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("假期:jiàqī", "大家:Dàjiā", "都:dōu", "着:zhe", "盼望:pànwàng", "快点:kuàidiǎn", "到来:dàolái"),
        correctAnswer = "大家,都,盼望,着,假期,快点,到来",
        audioToSpeak = "大家都盼望着假期快点到来"
    ),
    Exercise(
        id = "u191_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子们渴望早点见到爸爸",
        targetPinyin = "Háizi men kěwàng zǎodiǎn jiàndào bàba",
        targetTranslation = "Anak-anak sangat mendambakan segera bertemu ayah.",
        sentenceWithBlank = "____ 们 渴望 早点 见到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子:Háizi", "爸爸:bàba", "早点:zǎodiǎn", "见到:jiàndào"),
        correctAnswer = "孩子,爸爸",
        audioToSpeak = "孩子们渴望早点见到爸爸"
    ),
    Exercise(
        id = "u191_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都盼望着假期快点到来",
        targetPinyin = "Dàjiā dōu pànwàng zhe jiàqī kuàidiǎn dàolái",
        targetTranslation = "Semua orang menanti-nantikan liburan segera tiba.",
        sentenceWithBlank = "____ 都 盼望 着 假期 快点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "到来:dàolái", "假期:jiàqī", "都:dōu"),
        correctAnswer = "大家,到来",
        audioToSpeak = "大家都盼望着假期快点到来"
    ),
    Exercise(
        id = "u191_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渴望",
        targetPinyin = "kěwàng",
        targetTranslation = "sangat mendambakan",
        correctAnswer = "sangat mendambakan",
        audioToSpeak = "渴望",
        pictureOptions = listOf(
            PictureOption("u191_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u191_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u191_s2_p1_opt1_1", "sangat mendambakan", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u191_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盼望",
        targetPinyin = "pànwàng",
        targetTranslation = "menanti-nantikan",
        correctAnswer = "menanti-nantikan",
        audioToSpeak = "盼望",
        pictureOptions = listOf(
            PictureOption("u191_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u191_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u191_s2_p1_opt2_1", "menanti-nantikan", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u191_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向往",
        targetPinyin = "xiàngwǎng",
        targetTranslation = "merindukan / mengidamkan",
        correctAnswer = "merindukan / mengidamkan",
        audioToSpeak = "向往",
        pictureOptions = listOf(
            PictureOption("u191_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u191_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u191_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u191_s2_p1_q3_pc1_opt3", "merindukan / mengidamkan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u191_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s2_p1_m3_1", "渴望", "kěwàng", "sangat mendambakan"),
            MatchPairItem("u191_s2_p1_m3_2", "盼望", "pànwàng", "menanti-nantikan"),
            MatchPairItem("u191_s2_p1_m3_3", "向往", "xiàngwǎng", "merindukan / mengidamkan")
        )
    ),

    Exercise(
        id = "u191_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat mendambakan",
        sentenceWithBlank = "渴望 (________)",
        targetHanzi = "渴望",
        targetPinyin = "kěwàng",
        correctAnswer = "kewang",
        keyboardKeys = listOf("k", "e", "w", "a", "n", "g", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "渴望"
    ),

    Exercise(
        id = "u191_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanti-nantikan",
        sentenceWithBlank = "盼望 (________)",
        targetHanzi = "盼望",
        targetPinyin = "pànwàng",
        correctAnswer = "panwang",
        keyboardKeys = listOf("p", "a", "n", "w", "g", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "盼望"
    ),

    Exercise(
        id = "u191_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 渴望 早点 见到 爸爸",
        targetPinyin = "Háizi men kěwàng zǎodiǎn jiàndào bàba",
        targetTranslation = "Anak-anak sangat mendambakan segera bertemu ayah.",
        correctAnswer = "Anak-anak sangat mendambakan segera bertemu ayah.",
        audioToSpeak = "孩子们渴望早点见到爸爸",
        options = listOf(
            "Anak-anak sangat mendambakan segera bertemu ayah.",
            "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
            "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
            "Harus belajar mengendalikan hasrat belanja sendiri."
        )
    ),

    Exercise(
        id = "u191_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 盼望 着 假期 快点 到来",
        targetPinyin = "Dàjiā dōu pànwàng zhe jiàqī kuàidiǎn dàolái",
        targetTranslation = "Semua orang menanti-nantikan liburan segera tiba.",
        correctAnswer = "Semua orang menanti-nantikan liburan segera tiba.",
        illustrationRes = 0,
        audioToSpeak = "大家都盼望着假期快点到来",
        options = listOf(
            "Semua orang menanti-nantikan liburan segera tiba.",
            "Dia tidak sabar ingin tahu hasil wawancara.",
            "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
            "Saat melamar kerja CV harus ditulis ringkas dan jelas."
        )
    ),

    Exercise(
        id = "u191_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak-anak sangat mendambakan segera bertemu ayah.",
        targetHanzi = "孩子 们 渴望 早点 见到 爸爸",
        targetPinyin = "Háizi men kěwàng zǎodiǎn jiàndào bàba",
        wordChips = listOf("孩子:Háizi", "早点:zǎodiǎn", "见到:jiàndào", "们:men", "渴望:kěwàng", "爸爸:bàba"),
        correctAnswer = "孩子,们,渴望,早点,见到,爸爸",
        illustrationRes = 0,
        audioToSpeak = "孩子们渴望早点见到爸爸"
    ),

    Exercise(
        id = "u191_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menanti-nantikan liburan segera tiba.",
        targetHanzi = "大家 都 盼望 着 假期 快点 到来",
        targetPinyin = "Dàjiā dōu pànwàng zhe jiàqī kuàidiǎn dàolái",
        wordChips = listOf("假期:jiàqī", "大家:Dàjiā", "都:dōu", "着:zhe", "盼望:pànwàng", "快点:kuàidiǎn", "到来:dàolái"),
        correctAnswer = "大家,都,盼望,着,假期,快点,到来",
        audioToSpeak = "大家都盼望着假期快点到来"
    )
)

val bab191Stage2Part2Exercises = listOf(
    Exercise(
        id = "u191_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盼望",
        targetPinyin = "pànwàng",
        targetTranslation = "menanti-nantikan",
        correctAnswer = "menanti-nantikan",
        audioToSpeak = "盼望",
        pictureOptions = listOf(
            PictureOption("u191_s2_p2_opt1_1", "menanti-nantikan", "", R.drawable.art_gram_future, true),
            PictureOption("u191_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u191_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u191_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u191_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向往",
        targetPinyin = "xiàngwǎng",
        targetTranslation = "merindukan / mengidamkan",
        correctAnswer = "merindukan / mengidamkan",
        audioToSpeak = "向往",
        pictureOptions = listOf(
            PictureOption("u191_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u191_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u191_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u191_s2_p2_opt2_1", "merindukan / mengidamkan", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u191_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渴望",
        targetPinyin = "kěwàng",
        targetTranslation = "sangat mendambakan",
        correctAnswer = "sangat mendambakan",
        audioToSpeak = "渴望",
        pictureOptions = listOf(
            PictureOption("u191_s2_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u191_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u191_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u191_s2_p2_q3_pc1_opt1", "sangat mendambakan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u191_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s2_p2_m3_1", "渴望", "kěwàng", "sangat mendambakan"),
            MatchPairItem("u191_s2_p2_m3_2", "盼望", "pànwàng", "menanti-nantikan"),
            MatchPairItem("u191_s2_p2_m3_3", "向往", "xiàngwǎng", "merindukan / mengidamkan")
        )
    ),

    Exercise(
        id = "u191_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanti-nantikan",
        sentenceWithBlank = "盼望 (________)",
        targetHanzi = "盼望",
        targetPinyin = "pànwàng",
        correctAnswer = "panwang",
        keyboardKeys = listOf("p", "a", "n", "w", "g", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "盼望"
    ),

    Exercise(
        id = "u191_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merindukan / mengidamkan",
        sentenceWithBlank = "向往 (________)",
        targetHanzi = "向往",
        targetPinyin = "xiàngwǎng",
        correctAnswer = "xiangwang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "w", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "向往"
    ),

    Exercise(
        id = "u191_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 一直 向往 安静 的 海边 生活",
        targetPinyin = "Wǒ yìzhí xiàngwǎng ānjìng de hǎibiān shēnghuó",
        targetTranslation = "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
        correctAnswer = "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
        audioToSpeak = "我一直向往安静的海边生活",
        options = listOf(
            "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
            "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
            "Harus belajar mengendalikan hasrat belanja sendiri.",
            "Dia tidak sabar ingin tahu hasil wawancara."
        )
    ),

    Exercise(
        id = "u191_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 渴望 拥有 一 次 出国 留学 的 机会",
        targetPinyin = "Tā kěwàng yōngyǒu yí cì chūguó liúxué de jīhuì",
        targetTranslation = "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
        correctAnswer = "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
        illustrationRes = 0,
        audioToSpeak = "她渴望拥有一次出国留学的机会",
        options = listOf(
            "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
            "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
            "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
            "Melihat daun merah saya langsung teringat musim gugur."
        )
    ),

    Exercise(
        id = "u191_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya selalu mengidamkan kehidupan tepi pantai yang tenang.",
        targetHanzi = "我 一直 向往 安静 的 海边 生活",
        targetPinyin = "Wǒ yìzhí xiàngwǎng ānjìng de hǎibiān shēnghuó",
        wordChips = listOf("一直:yìzhí", "安静:ānjìng", "我:Wǒ", "海边:hǎibiān", "生活:shēnghuó", "的:de", "向往:xiàngwǎng"),
        correctAnswer = "我,一直,向往,安静,的,海边,生活",
        illustrationRes = 0,
        audioToSpeak = "我一直向往安静的海边生活"
    ),

    Exercise(
        id = "u191_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat mendambakan kesempatan kuliah di luar negeri.",
        targetHanzi = "她 渴望 拥有 一 次 出国 留学 的 机会",
        targetPinyin = "Tā kěwàng yōngyǒu yí cì chūguó liúxué de jīhuì",
        wordChips = listOf("的:de", "留学:liúxué", "出国:chūguó", "拥有:yōngyǒu", "次:cì", "一:yí", "她:Tā", "渴望:kěwàng", "机会:jīhuì"),
        correctAnswer = "她,渴望,拥有,一,次,出国,留学,的,机会",
        audioToSpeak = "她渴望拥有一次出国留学的机会"
    )
)
