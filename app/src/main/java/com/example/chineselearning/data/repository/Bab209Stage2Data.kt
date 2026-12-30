package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage2Part1Exercises = listOf(
    Exercise(
        id = "u209_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "昨天打完网球今天手臂有点酸痛",
        targetPinyin = "Zuótiān dǎ wán wǎngqiú jīntiān shǒubì yǒudiǎn suāntòng",
        targetTranslation = "Kemarin selesai main tenis hari ini lengan agak pegal.",
        dialogueSpeakerText = "小狗歪着脑袋好奇地看着我",
        dialogueSpeakerPinyin = "Xiǎogǒu wāi zhe nǎodai hàoqí de kàn zhe wǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("手臂:shǒubì", "打:dǎ", "有点:yǒudiǎn", "网球:wǎngqiú", "今天:jīntiān", "完:wán", "酸痛:suāntòng", "昨天:Zuótiān"),
        correctAnswer = "昨天,打,完,网球,今天,手臂,有点,酸痛",
        audioToSpeak = "昨天打完网球今天手臂有点酸痛"
    ),
    Exercise(
        id = "u209_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗歪着脑袋好奇地看着我",
        targetPinyin = "Xiǎogǒu wāi zhe nǎodai hàoqí de kàn zhe wǒ",
        targetTranslation = "Anak anjing memiringkan kepala menatapku penasaran.",
        dialogueSpeakerText = "昨天打完网球今天手臂有点酸痛",
        dialogueSpeakerPinyin = "Zuótiān dǎ wán wǎngqiú jīntiān shǒubì yǒudiǎn suāntòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("歪:wāi", "我:wǒ", "着:zhe", "地:de", "看:kàn", "好奇:hàoqí", "小狗:Xiǎogǒu", "着:zhe", "脑袋:nǎodai"),
        correctAnswer = "小狗,歪,着,脑袋,好奇,地,看,着,我",
        audioToSpeak = "小狗歪着脑袋好奇地看着我"
    ),
    Exercise(
        id = "u209_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "昨天打完网球今天手臂有点酸痛",
        targetPinyin = "Zuótiān dǎ wán wǎngqiú jīntiān shǒubì yǒudiǎn suāntòng",
        targetTranslation = "Kemarin selesai main tenis hari ini lengan agak pegal.",
        sentenceWithBlank = "____ 打 完 网球 今天 手臂 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("昨天:Zuótiān", "酸痛:suāntòng", "手臂:shǒubì", "打:dǎ"),
        correctAnswer = "昨天,酸痛",
        audioToSpeak = "昨天打完网球今天手臂有点酸痛"
    ),
    Exercise(
        id = "u209_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗歪着脑袋好奇地看着我",
        targetPinyin = "Xiǎogǒu wāi zhe nǎodai hàoqí de kàn zhe wǒ",
        targetTranslation = "Anak anjing memiringkan kepala menatapku penasaran.",
        sentenceWithBlank = "____ 歪 着 脑袋 好奇 地 看 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "我:wǒ", "歪:wāi", "着:zhe"),
        correctAnswer = "小狗,我",
        audioToSpeak = "小狗歪着脑袋好奇地看着我"
    ),
    Exercise(
        id = "u209_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手臂",
        targetPinyin = "shǒubì",
        targetTranslation = "lengan",
        correctAnswer = "lengan",
        audioToSpeak = "手臂",
        pictureOptions = listOf(
            PictureOption("u209_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u209_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u209_s2_p1_opt1_1", "lengan", "", R.drawable.art_rel_couple, true),
            PictureOption("u209_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u209_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脑袋",
        targetPinyin = "nǎodai",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "脑袋",
        pictureOptions = listOf(
            PictureOption("u209_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u209_s2_p1_opt2_1", "kepala", "", R.drawable.art_edu_study, true),
            PictureOption("u209_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u209_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u209_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手法",
        targetPinyin = "shǒufǎ",
        targetTranslation = "teknik / gaya penyajian",
        correctAnswer = "teknik / gaya penyajian",
        audioToSpeak = "手法",
        pictureOptions = listOf(
            PictureOption("u209_s2_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u209_s2_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u209_s2_p1_q3_pc1_opt3", "teknik / gaya penyajian", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u209_s2_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u209_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s2_p1_m3_1", "手臂", "shǒubì", "lengan"),
            MatchPairItem("u209_s2_p1_m3_2", "脑袋", "nǎodai", "kepala"),
            MatchPairItem("u209_s2_p1_m3_3", "手法", "shǒufǎ", "teknik / gaya penyajian")
        )
    ),

    Exercise(
        id = "u209_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lengan",
        sentenceWithBlank = "手臂 (________)",
        targetHanzi = "手臂",
        targetPinyin = "shǒubì",
        correctAnswer = "shoubi",
        keyboardKeys = listOf("s", "h", "o", "u", "b", "i", "a", "e", "n", "g", "t", "l"),
        audioToSpeak = "手臂"
    ),

    Exercise(
        id = "u209_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala",
        sentenceWithBlank = "脑袋 (________)",
        targetHanzi = "脑袋",
        targetPinyin = "nǎodai",
        correctAnswer = "naodai",
        keyboardKeys = listOf("n", "a", "o", "d", "i", "e", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "脑袋"
    ),

    Exercise(
        id = "u209_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨天 打 完 网球 今天 手臂 有点 酸痛",
        targetPinyin = "Zuótiān dǎ wán wǎngqiú jīntiān shǒubì yǒudiǎn suāntòng",
        targetTranslation = "Kemarin selesai main tenis hari ini lengan agak pegal.",
        correctAnswer = "Kemarin selesai main tenis hari ini lengan agak pegal.",
        audioToSpeak = "昨天打完网球今天手臂有点酸痛",
        options = listOf(
            "Kemarin selesai main tenis hari ini lengan agak pegal.",
            "Teknik terapis pijat ini sangat profesional.",
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
            "Memori ponsel penuh, perlu membersihkan cache dulu."
        )
    ),

    Exercise(
        id = "u209_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 歪 着 脑袋 好奇 地 看 着 我",
        targetPinyin = "Xiǎogǒu wāi zhe nǎodai hàoqí de kàn zhe wǒ",
        targetTranslation = "Anak anjing memiringkan kepala menatapku penasaran.",
        correctAnswer = "Anak anjing memiringkan kepala menatapku penasaran.",
        illustrationRes = 0,
        audioToSpeak = "小狗歪着脑袋好奇地看着我",
        options = listOf(
            "Anak anjing memiringkan kepala menatapku penasaran.",
            "Dia merogoh seikat kunci dari dalam saku.",
            "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas."
        )
    ),

    Exercise(
        id = "u209_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin selesai main tenis hari ini lengan agak pegal.",
        targetHanzi = "昨天 打 完 网球 今天 手臂 有点 酸痛",
        targetPinyin = "Zuótiān dǎ wán wǎngqiú jīntiān shǒubì yǒudiǎn suāntòng",
        wordChips = listOf("手臂:shǒubì", "打:dǎ", "有点:yǒudiǎn", "网球:wǎngqiú", "今天:jīntiān", "完:wán", "酸痛:suāntòng", "昨天:Zuótiān"),
        correctAnswer = "昨天,打,完,网球,今天,手臂,有点,酸痛",
        illustrationRes = 0,
        audioToSpeak = "昨天打完网球今天手臂有点酸痛"
    ),

    Exercise(
        id = "u209_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak anjing memiringkan kepala menatapku penasaran.",
        targetHanzi = "小狗 歪 着 脑袋 好奇 地 看 着 我",
        targetPinyin = "Xiǎogǒu wāi zhe nǎodai hàoqí de kàn zhe wǒ",
        wordChips = listOf("歪:wāi", "我:wǒ", "着:zhe", "地:de", "看:kàn", "好奇:hàoqí", "小狗:Xiǎogǒu", "着:zhe", "脑袋:nǎodai"),
        correctAnswer = "小狗,歪,着,脑袋,好奇,地,看,着,我",
        audioToSpeak = "小狗歪着脑袋好奇地看着我"
    )
)

val bab209Stage2Part2Exercises = listOf(
    Exercise(
        id = "u209_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脑袋",
        targetPinyin = "nǎodai",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "脑袋",
        pictureOptions = listOf(
            PictureOption("u209_s2_p2_opt1_1", "kepala", "", R.drawable.art_edu_study, true),
            PictureOption("u209_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u209_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u209_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u209_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手法",
        targetPinyin = "shǒufǎ",
        targetTranslation = "teknik / gaya penyajian",
        correctAnswer = "teknik / gaya penyajian",
        audioToSpeak = "手法",
        pictureOptions = listOf(
            PictureOption("u209_s2_p2_opt2_1", "teknik / gaya penyajian", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u209_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u209_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u209_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u209_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手臂",
        targetPinyin = "shǒubì",
        targetTranslation = "lengan",
        correctAnswer = "lengan",
        audioToSpeak = "手臂",
        pictureOptions = listOf(
            PictureOption("u209_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u209_s2_p2_q3_pc1_opt2", "lengan", "", R.drawable.art_rel_couple, true),
            PictureOption("u209_s2_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u209_s2_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u209_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s2_p2_m3_1", "手臂", "shǒubì", "lengan"),
            MatchPairItem("u209_s2_p2_m3_2", "脑袋", "nǎodai", "kepala"),
            MatchPairItem("u209_s2_p2_m3_3", "手法", "shǒufǎ", "teknik / gaya penyajian")
        )
    ),

    Exercise(
        id = "u209_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kepala",
        sentenceWithBlank = "脑袋 (________)",
        targetHanzi = "脑袋",
        targetPinyin = "nǎodai",
        correctAnswer = "naodai",
        keyboardKeys = listOf("n", "a", "o", "d", "i", "e", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "脑袋"
    ),

    Exercise(
        id = "u209_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teknik / gaya penyajian",
        sentenceWithBlank = "手法 (________)",
        targetHanzi = "手法",
        targetPinyin = "shǒufǎ",
        correctAnswer = "shoufa",
        keyboardKeys = listOf("s", "h", "o", "u", "f", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "手法"
    ),

    Exercise(
        id = "u209_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 按摩师 的 手法 非常 专业",
        targetPinyin = "Zhè wèi ànmóshī de shǒufǎ fēicháng zhuānyè",
        targetTranslation = "Teknik terapis pijat ini sangat profesional.",
        correctAnswer = "Teknik terapis pijat ini sangat profesional.",
        audioToSpeak = "这位按摩师的手法非常专业",
        options = listOf(
            "Teknik terapis pijat ini sangat profesional.",
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
            "Memori ponsel penuh, perlu membersihkan cache dulu.",
            "Dia merogoh seikat kunci dari dalam saku."
        )
    ),

    Exercise(
        id = "u209_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 拍 了 拍 脑袋 突然 想起 钥匙 忘 带 了",
        targetPinyin = "Tā pāi le pāi nǎodai tūrán xiǎngqǐ yàoshi wàng dài le",
        targetTranslation = "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
        correctAnswer = "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
        illustrationRes = 0,
        audioToSpeak = "他拍了拍脑袋突然想起钥匙忘带了",
        options = listOf(
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
            "Melihat teman berjalan mendekat saya langsung melambaikan tangan sambil tersenyum.",
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
            "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari."
        )
    ),

    Exercise(
        id = "u209_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknik terapis pijat ini sangat profesional.",
        targetHanzi = "这 位 按摩师 的 手法 非常 专业",
        targetPinyin = "Zhè wèi ànmóshī de shǒufǎ fēicháng zhuānyè",
        wordChips = listOf("非常:fēicháng", "专业:zhuānyè", "手法:shǒufǎ", "的:de", "这:Zhè", "按摩师:ànmóshī", "位:wèi"),
        correctAnswer = "这,位,按摩师,的,手法,非常,专业",
        illustrationRes = 0,
        audioToSpeak = "这位按摩师的手法非常专业"
    ),

    Exercise(
        id = "u209_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
        targetHanzi = "他 拍 了 拍 脑袋 突然 想起 钥匙 忘 带 了",
        targetPinyin = "Tā pāi le pāi nǎodai tūrán xiǎngqǐ yàoshi wàng dài le",
        wordChips = listOf("突然:tūrán", "钥匙:yàoshi", "想起:xiǎngqǐ", "了:le", "他:Tā", "拍:pāi", "了:le", "脑袋:nǎodai", "带:dài", "拍:pāi", "忘:wàng"),
        correctAnswer = "他,拍,了,拍,脑袋,突然,想起,钥匙,忘,带,了",
        audioToSpeak = "他拍了拍脑袋突然想起钥匙忘带了"
    )
)
