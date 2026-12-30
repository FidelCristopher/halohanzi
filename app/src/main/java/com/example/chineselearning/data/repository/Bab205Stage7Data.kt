package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage7Part1Exercises = listOf(
    Exercise(
        id = "u205_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷晚上最喜欢听传统相声",
        targetPinyin = "Yéye wǎnshang zuì xǐhuan tīng chuántǒng xiàngsheng",
        targetTranslation = "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
        dialogueSpeakerText = "勤劳的蜜蜂正在花丛中采蜜",
        dialogueSpeakerPinyin = "Qínláo de mìfēng zhèngzài huācóng zhōng cǎimì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("相声:xiàngsheng", "传统:chuántǒng", "听:tīng", "喜欢:xǐhuan", "最:zuì", "爷爷:Yéye", "晚上:wǎnshang"),
        correctAnswer = "爷爷,晚上,最,喜欢,听,传统,相声",
        audioToSpeak = "爷爷晚上最喜欢听传统相声"
    ),
    Exercise(
        id = "u205_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "勤劳的蜜蜂正在花丛中采蜜",
        targetPinyin = "Qínláo de mìfēng zhèngzài huācóng zhōng cǎimì",
        targetTranslation = "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
        dialogueSpeakerText = "爷爷晚上最喜欢听传统相声",
        dialogueSpeakerPinyin = "Yéye wǎnshang zuì xǐhuan tīng chuántǒng xiàngsheng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "勤劳:Qínláo", "的:de", "采蜜:cǎimì", "花丛:huācóng", "中:zhōng", "蜜蜂:mìfēng"),
        correctAnswer = "勤劳,的,蜜蜂,正在,花丛,中,采蜜",
        audioToSpeak = "勤劳的蜜蜂正在花丛中采蜜"
    ),
    Exercise(
        id = "u205_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷晚上最喜欢听传统相声",
        targetPinyin = "Yéye wǎnshang zuì xǐhuan tīng chuántǒng xiàngsheng",
        targetTranslation = "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
        sentenceWithBlank = "____ 晚上 最 喜欢 听 传统 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "相声:xiàngsheng", "传统:chuántǒng", "听:tīng"),
        correctAnswer = "爷爷,相声",
        audioToSpeak = "爷爷晚上最喜欢听传统相声"
    ),
    Exercise(
        id = "u205_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "勤劳的蜜蜂正在花丛中采蜜",
        targetPinyin = "Qínláo de mìfēng zhèngzài huācóng zhōng cǎimì",
        targetTranslation = "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
        sentenceWithBlank = "____ 的 蜜蜂 正在 花丛 中 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("勤劳:Qínláo", "采蜜:cǎimì", "正在:zhèngzài", "的:de"),
        correctAnswer = "勤劳,采蜜",
        audioToSpeak = "勤劳的蜜蜂正在花丛中采蜜"
    ),
    Exercise(
        id = "u205_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相声",
        targetPinyin = "xiàngsheng",
        targetTranslation = "xiangsheng (komedi dialog t.",
        correctAnswer = "xiangsheng (komedi dialog t.",
        audioToSpeak = "相声",
        pictureOptions = listOf(
            PictureOption("u205_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u205_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u205_s7_p1_opt1_1", "xiangsheng (komedi dialog t.", "", R.drawable.art_art_actor, true)
        )
    ),

    Exercise(
        id = "u205_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蜜蜂",
        targetPinyin = "mìfēng",
        targetTranslation = "lebah madu",
        correctAnswer = "lebah madu",
        audioToSpeak = "蜜蜂",
        pictureOptions = listOf(
            PictureOption("u205_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u205_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u205_s7_p1_opt2_1", "lebah madu", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u205_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s7_p1_m3_1", "相声", "xiàngsheng", "xiangsheng (komedi dialog t."),
            MatchPairItem("u205_s7_p1_m3_2", "蜜蜂", "mìfēng", "lebah madu")
        )
    ),

    Exercise(
        id = "u205_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "xiangsheng (komedi dialog t.",
        sentenceWithBlank = "相声 (________)",
        targetHanzi = "相声",
        targetPinyin = "xiàngsheng",
        correctAnswer = "xiangsheng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "s", "h", "e", "o", "u", "t", "l"),
        audioToSpeak = "相声"
    ),

    Exercise(
        id = "u205_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebah madu",
        sentenceWithBlank = "蜜蜂 (________)",
        targetHanzi = "蜜蜂",
        targetPinyin = "mìfēng",
        correctAnswer = "mifeng",
        keyboardKeys = listOf("m", "i", "f", "e", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "蜜蜂"
    ),

    Exercise(
        id = "u205_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 晚上 最 喜欢 听 传统 相声",
        targetPinyin = "Yéye wǎnshang zuì xǐhuan tīng chuántǒng xiàngsheng",
        targetTranslation = "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
        correctAnswer = "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
        audioToSpeak = "爷爷晚上最喜欢听传统相声",
        options = listOf(
            "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
            "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
            "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
            "Tolong beri tahu dokter bagian mana tepatnya yang sakit."
        )
    ),

    Exercise(
        id = "u205_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "勤劳 的 蜜蜂 正在 花丛 中 采蜜",
        targetPinyin = "Qínláo de mìfēng zhèngzài huācóng zhōng cǎimì",
        targetTranslation = "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
        correctAnswer = "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
        illustrationRes = 0,
        audioToSpeak = "勤劳的蜜蜂正在花丛中采蜜",
        options = listOf(
            "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
            "Sup asam pedas ini sangat menggugah selera makan.",
            "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
            "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa."
        )
    ),

    Exercise(
        id = "u205_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
        targetHanzi = "爷爷 晚上 最 喜欢 听 传统 相声",
        targetPinyin = "Yéye wǎnshang zuì xǐhuan tīng chuántǒng xiàngsheng",
        wordChips = listOf("相声:xiàngsheng", "传统:chuántǒng", "听:tīng", "喜欢:xǐhuan", "最:zuì", "爷爷:Yéye", "晚上:wǎnshang"),
        correctAnswer = "爷爷,晚上,最,喜欢,听,传统,相声",
        illustrationRes = 0,
        audioToSpeak = "爷爷晚上最喜欢听传统相声"
    ),

    Exercise(
        id = "u205_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
        targetHanzi = "勤劳 的 蜜蜂 正在 花丛 中 采蜜",
        targetPinyin = "Qínláo de mìfēng zhèngzài huācóng zhōng cǎimì",
        wordChips = listOf("正在:zhèngzài", "勤劳:Qínláo", "的:de", "采蜜:cǎimì", "花丛:huācóng", "中:zhōng", "蜜蜂:mìfēng"),
        correctAnswer = "勤劳,的,蜜蜂,正在,花丛,中,采蜜",
        audioToSpeak = "勤劳的蜜蜂正在花丛中采蜜"
    )
)

val bab205Stage7Part2Exercises = listOf(
    Exercise(
        id = "u205_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蜜蜂",
        targetPinyin = "mìfēng",
        targetTranslation = "lebah madu",
        correctAnswer = "lebah madu",
        audioToSpeak = "蜜蜂",
        pictureOptions = listOf(
            PictureOption("u205_s7_p2_opt1_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u205_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u205_s7_p2_opt1_1", "lebah madu", "", R.drawable.art_nature_bird, true),
            PictureOption("u205_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u205_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相声",
        targetPinyin = "xiàngsheng",
        targetTranslation = "xiangsheng (komedi dialog t.",
        correctAnswer = "xiangsheng (komedi dialog t.",
        audioToSpeak = "相声",
        pictureOptions = listOf(
            PictureOption("u205_s7_p2_q2_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s7_p2_q2_pc1_opt3", "xiangsheng (komedi dialog t.", "", R.drawable.art_art_actor, true),
            PictureOption("u205_s7_p2_q2_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u205_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u205_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s7_p2_m2_1", "相声", "xiàngsheng", "xiangsheng (komedi dialog t."),
            MatchPairItem("u205_s7_p2_m2_2", "蜜蜂", "mìfēng", "lebah madu")
        )
    ),

    Exercise(
        id = "u205_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebah madu",
        sentenceWithBlank = "蜜蜂 (________)",
        targetHanzi = "蜜蜂",
        targetPinyin = "mìfēng",
        correctAnswer = "mifeng",
        keyboardKeys = listOf("m", "i", "f", "e", "n", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "蜜蜂"
    ),

    Exercise(
        id = "u205_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 段 相声 幽默 风趣 逗 得 全场 大笑",
        targetPinyin = "Zhè duàn xiàngsheng yōumò fēngqù dòu de quánchǎng dàxiào",
        targetTranslation = "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa.",
        correctAnswer = "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa.",
        audioToSpeak = "这段相声幽默风趣逗得全场大笑",
        options = listOf(
            "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa.",
            "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
            "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
            "Pertemuan sudut pandang berbeda sering melahirkan ide bagus."
        )
    ),

    Exercise(
        id = "u205_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 到 了 蜜蜂 和 蝴蝶 都 飞 出来 了",
        targetPinyin = "Chūntiān dào le mìfēng hé húdié dōu fēi chūlái le",
        targetTranslation = "Musim semi tiba lebah madu dan kupu-kupu beterbangan keluar.",
        correctAnswer = "Musim semi tiba lebah madu dan kupu-kupu beterbangan keluar.",
        illustrationRes = 0,
        audioToSpeak = "春天到了蜜蜂和蝴蝶都飞出来了",
        options = listOf(
            "Musim semi tiba lebah madu dan kupu-kupu beterbangan keluar.",
            "Kakek malam hari paling suka mendengar komedi dialog tradisional.",
            "Lebah madu yang rajin sedang mengumpulkan nektar di taman bunga.",
            "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa."
        )
    ),

    Exercise(
        id = "u205_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fragmen xiangsheng ini jenaka membuat seluruh hadirin tertawa.",
        targetHanzi = "这 段 相声 幽默 风趣 逗 得 全场 大笑",
        targetPinyin = "Zhè duàn xiàngsheng yōumò fēngqù dòu de quánchǎng dàxiào",
        wordChips = listOf("得:de", "逗:dòu", "这:Zhè", "全场:quánchǎng", "段:duàn", "风趣:fēngqù", "相声:xiàngsheng", "幽默:yōumò", "大笑:dàxiào"),
        correctAnswer = "这,段,相声,幽默,风趣,逗,得,全场,大笑",
        illustrationRes = 0,
        audioToSpeak = "这段相声幽默风趣逗得全场大笑"
    ),

    Exercise(
        id = "u205_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim semi tiba lebah madu dan kupu-kupu beterbangan keluar.",
        targetHanzi = "春天 到 了 蜜蜂 和 蝴蝶 都 飞 出来 了",
        targetPinyin = "Chūntiān dào le mìfēng hé húdié dōu fēi chūlái le",
        wordChips = listOf("飞:fēi", "都:dōu", "和:hé", "出来:chūlái", "了:le", "蜜蜂:mìfēng", "蝴蝶:húdié", "了:le", "到:dào", "春天:Chūntiān"),
        correctAnswer = "春天,到,了,蜜蜂,和,蝴蝶,都,飞,出来,了",
        audioToSpeak = "春天到了蜜蜂和蝴蝶都飞出来了"
    )
)
