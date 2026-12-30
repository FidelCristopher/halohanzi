package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage1Part1Exercises = listOf(
    Exercise(
        id = "u225_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "秋天的香山满山红叶风光无限",
        targetPinyin = "Qiūtiān de Xiāngshān mǎnshān hóngyè fēngguāng wúxiàn",
        targetTranslation = "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara.",
        dialogueSpeakerText = "这座公园的瀑布景观吸引了众多游客",
        dialogueSpeakerPinyin = "Zhè zuò gōngyuán de pùbù jǐngguān xīyǐn le zhòngduō yóukè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("秋天:Qiūtiān", "的:de", "香山:Xiāngshān", "风光:fēngguāng", "无限:wúxiàn", "红叶:hóngyè", "满山:mǎnshān"),
        correctAnswer = "秋天,的,香山,满山,红叶,风光,无限",
        audioToSpeak = "秋天的香山满山红叶风光无限"
    ),
    Exercise(
        id = "u225_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座公园的瀑布景观吸引了众多游客",
        targetPinyin = "Zhè zuò gōngyuán de pùbù jǐngguān xīyǐn le zhòngduō yóukè",
        targetTranslation = "Lanskap air terjun taman ini menarik banyak wisatawan.",
        dialogueSpeakerText = "秋天的香山满山红叶风光无限",
        dialogueSpeakerPinyin = "Qiūtiān de Xiāngshān mǎnshān hóngyè fēngguāng wúxiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "吸引:xīyǐn", "公园:gōngyuán", "众多:zhòngduō", "座:zuò", "瀑布:pùbù", "这:Zhè", "游客:yóukè", "景观:jǐngguān", "的:de"),
        correctAnswer = "这,座,公园,的,瀑布,景观,吸引,了,众多,游客",
        audioToSpeak = "这座公园的瀑布景观吸引了众多游客"
    ),
    Exercise(
        id = "u225_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "秋天的香山满山红叶风光无限",
        targetPinyin = "Qiūtiān de Xiāngshān mǎnshān hóngyè fēngguāng wúxiàn",
        targetTranslation = "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara.",
        sentenceWithBlank = "____ 的 香山 满山 红叶 风光 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("秋天:Qiūtiān", "无限:wúxiàn", "的:de", "香山:Xiāngshān"),
        correctAnswer = "秋天,无限",
        audioToSpeak = "秋天的香山满山红叶风光无限"
    ),
    Exercise(
        id = "u225_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座公园的瀑布景观吸引了众多游客",
        targetPinyin = "Zhè zuò gōngyuán de pùbù jǐngguān xīyǐn le zhòngduō yóukè",
        targetTranslation = "Lanskap air terjun taman ini menarik banyak wisatawan.",
        sentenceWithBlank = "____ 座 公园 的 瀑布 景观 吸引 了 众多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "游客:yóukè", "了:le", "吸引:xīyǐn"),
        correctAnswer = "这,游客",
        audioToSpeak = "这座公园的瀑布景观吸引了众多游客"
    ),
    Exercise(
        id = "u225_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风光",
        targetPinyin = "fēngguāng",
        targetTranslation = "pemandangan alam / panorama",
        correctAnswer = "pemandangan alam / panorama",
        audioToSpeak = "风光",
        pictureOptions = listOf(
            PictureOption("u225_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u225_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s1_p1_opt1_1", "pemandangan alam / panorama", "", R.drawable.art_nature_flower, true),
            PictureOption("u225_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u225_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景观",
        targetPinyin = "jǐngguān",
        targetTranslation = "lanskap / pemandangan khas",
        correctAnswer = "lanskap / pemandangan khas",
        audioToSpeak = "景观",
        pictureOptions = listOf(
            PictureOption("u225_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u225_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u225_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u225_s1_p1_opt2_1", "lanskap / pemandangan khas", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u225_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景象",
        targetPinyin = "jǐngxiàng",
        targetTranslation = "pemandangan / suasana tampak",
        correctAnswer = "pemandangan / suasana tampak",
        audioToSpeak = "景象",
        pictureOptions = listOf(
            PictureOption("u225_s1_p1_q3_pc1_opt4", "pemandangan / suasana tampak", "", R.drawable.art_nature_flower, true),
            PictureOption("u225_s1_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u225_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u225_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u225_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s1_p1_m3_1", "风光", "fēngguāng", "pemandangan alam / panorama"),
            MatchPairItem("u225_s1_p1_m3_2", "景观", "jǐngguān", "lanskap / pemandangan khas"),
            MatchPairItem("u225_s1_p1_m3_3", "景象", "jǐngxiàng", "pemandangan / suasana tampak")
        )
    ),

    Exercise(
        id = "u225_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemandangan alam / panorama",
        sentenceWithBlank = "风光 (________)",
        targetHanzi = "风光",
        targetPinyin = "fēngguāng",
        correctAnswer = "fengguang",
        keyboardKeys = listOf("f", "e", "n", "g", "u", "a", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "风光"
    ),

    Exercise(
        id = "u225_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lanskap / pemandangan khas",
        sentenceWithBlank = "景观 (________)",
        targetHanzi = "景观",
        targetPinyin = "jǐngguān",
        correctAnswer = "jingguan",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "景观"
    ),

    Exercise(
        id = "u225_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 的 香山 满山 红叶 风光 无限",
        targetPinyin = "Qiūtiān de Xiāngshān mǎnshān hóngyè fēngguāng wúxiàn",
        targetTranslation = "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara.",
        correctAnswer = "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara.",
        audioToSpeak = "秋天的香山满山红叶风光无限",
        options = listOf(
            "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara.",
            "Pemandangan matahari terbenam di pantai sore hari sungguh mempesona.",
            "Kami naik bus wisata tingkat berkeliling pusat kota.",
            "Beijing memiliki banyak tempat wisata bersejarah."
        )
    ),

    Exercise(
        id = "u225_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 座 公园 的 瀑布 景观 吸引 了 众多 游客",
        targetPinyin = "Zhè zuò gōngyuán de pùbù jǐngguān xīyǐn le zhòngduō yóukè",
        targetTranslation = "Lanskap air terjun taman ini menarik banyak wisatawan.",
        correctAnswer = "Lanskap air terjun taman ini menarik banyak wisatawan.",
        illustrationRes = 0,
        audioToSpeak = "这座公园的瀑布景观吸引了众多游客",
        options = listOf(
            "Lanskap air terjun taman ini menarik banyak wisatawan.",
            "Beijing memiliki banyak tempat wisata bersejarah.",
            "Musim semi di halaman tercium aroma osmanthus yang memikat.",
            "Taman klasik Suzhou dirancang sangat halus dan elegan."
        )
    ),

    Exercise(
        id = "u225_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bukit Xiangshan di musim gugur penuh daun merah, panoramanya tiada tara.",
        targetHanzi = "秋天 的 香山 满山 红叶 风光 无限",
        targetPinyin = "Qiūtiān de Xiāngshān mǎnshān hóngyè fēngguāng wúxiàn",
        wordChips = listOf("秋天:Qiūtiān", "的:de", "香山:Xiāngshān", "风光:fēngguāng", "无限:wúxiàn", "红叶:hóngyè", "满山:mǎnshān"),
        correctAnswer = "秋天,的,香山,满山,红叶,风光,无限",
        illustrationRes = 0,
        audioToSpeak = "秋天的香山满山红叶风光无限"
    ),

    Exercise(
        id = "u225_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lanskap air terjun taman ini menarik banyak wisatawan.",
        targetHanzi = "这 座 公园 的 瀑布 景观 吸引 了 众多 游客",
        targetPinyin = "Zhè zuò gōngyuán de pùbù jǐngguān xīyǐn le zhòngduō yóukè",
        wordChips = listOf("了:le", "吸引:xīyǐn", "公园:gōngyuán", "众多:zhòngduō", "座:zuò", "瀑布:pùbù", "这:Zhè", "游客:yóukè", "景观:jǐngguān", "的:de"),
        correctAnswer = "这,座,公园,的,瀑布,景观,吸引,了,众多,游客",
        audioToSpeak = "这座公园的瀑布景观吸引了众多游客"
    )
)

val bab225Stage1Part2Exercises = listOf(
    Exercise(
        id = "u225_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景观",
        targetPinyin = "jǐngguān",
        targetTranslation = "lanskap / pemandangan khas",
        correctAnswer = "lanskap / pemandangan khas",
        audioToSpeak = "景观",
        pictureOptions = listOf(
            PictureOption("u225_s1_p2_opt1_1", "lanskap / pemandangan khas", "", R.drawable.art_nature_flower, true),
            PictureOption("u225_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u225_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u225_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "景象",
        targetPinyin = "jǐngxiàng",
        targetTranslation = "pemandangan / suasana tampak",
        correctAnswer = "pemandangan / suasana tampak",
        audioToSpeak = "景象",
        pictureOptions = listOf(
            PictureOption("u225_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u225_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u225_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u225_s1_p2_opt2_1", "pemandangan / suasana tampak", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u225_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风光",
        targetPinyin = "fēngguāng",
        targetTranslation = "pemandangan alam / panorama",
        correctAnswer = "pemandangan alam / panorama",
        audioToSpeak = "风光",
        pictureOptions = listOf(
            PictureOption("u225_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u225_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s1_p2_q3_pc1_opt2", "pemandangan alam / panorama", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u225_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s1_p2_m3_1", "风光", "fēngguāng", "pemandangan alam / panorama"),
            MatchPairItem("u225_s1_p2_m3_2", "景观", "jǐngguān", "lanskap / pemandangan khas"),
            MatchPairItem("u225_s1_p2_m3_3", "景象", "jǐngxiàng", "pemandangan / suasana tampak")
        )
    ),

    Exercise(
        id = "u225_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lanskap / pemandangan khas",
        sentenceWithBlank = "景观 (________)",
        targetHanzi = "景观",
        targetPinyin = "jǐngguān",
        correctAnswer = "jingguan",
        keyboardKeys = listOf("j", "i", "n", "g", "u", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "景观"
    ),

    Exercise(
        id = "u225_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemandangan / suasana tampak",
        sentenceWithBlank = "景象 (________)",
        targetHanzi = "景象",
        targetPinyin = "jǐngxiàng",
        correctAnswer = "jingxiang",
        keyboardKeys = listOf("j", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "景象"
    ),

    Exercise(
        id = "u225_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 的 菜市场 一片 热闹 繁忙 的 景象",
        targetPinyin = "Qīngchén de càishìchǎng yípiàn rènao fánmáng de jǐngxiàng",
        targetTranslation = "Pasar pagi tampak ramai dan penuh kesibukan.",
        correctAnswer = "Pasar pagi tampak ramai dan penuh kesibukan.",
        audioToSpeak = "清晨的菜市场一片热闹繁忙的景象",
        options = listOf(
            "Pasar pagi tampak ramai dan penuh kesibukan.",
            "Kami naik bus wisata tingkat berkeliling pusat kota.",
            "Beijing memiliki banyak tempat wisata bersejarah.",
            "Musim semi di halaman tercium aroma osmanthus yang memikat."
        )
    ),

    Exercise(
        id = "u225_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坐 火车 一路 上 可以 欣赏 美丽 的 田园 风光",
        targetPinyin = "Zuò huǒchē yílù shàng kěyǐ xīnshǎng měilì de tiányuán fēngguāng",
        targetTranslation = "Naik kereta sepanjang jalan bisa menikmati panorama pedesaan yang indah.",
        correctAnswer = "Naik kereta sepanjang jalan bisa menikmati panorama pedesaan yang indah.",
        illustrationRes = 0,
        audioToSpeak = "坐火车一路上可以欣赏美丽的田园风光",
        options = listOf(
            "Naik kereta sepanjang jalan bisa menikmati panorama pedesaan yang indah.",
            "Musim semi di halaman tercium aroma osmanthus yang memikat.",
            "Taman klasik Suzhou dirancang sangat halus dan elegan.",
            "Desa kecil di kaki gunung tepi air ini sangat tenang."
        )
    ),

    Exercise(
        id = "u225_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasar pagi tampak ramai dan penuh kesibukan.",
        targetHanzi = "清晨 的 菜市场 一片 热闹 繁忙 的 景象",
        targetPinyin = "Qīngchén de càishìchǎng yípiàn rènao fánmáng de jǐngxiàng",
        wordChips = listOf("的:de", "一片:yípiàn", "菜市场:càishìchǎng", "的:de", "繁忙:fánmáng", "热闹:rènao", "景象:jǐngxiàng", "清晨:Qīngchén"),
        correctAnswer = "清晨,的,菜市场,一片,热闹,繁忙,的,景象",
        illustrationRes = 0,
        audioToSpeak = "清晨的菜市场一片热闹繁忙的景象"
    ),

    Exercise(
        id = "u225_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik kereta sepanjang jalan bisa menikmati panorama pedesaan yang indah.",
        targetHanzi = "坐 火车 一路 上 可以 欣赏 美丽 的 田园 风光",
        targetPinyin = "Zuò huǒchē yílù shàng kěyǐ xīnshǎng měilì de tiányuán fēngguāng",
        wordChips = listOf("美丽:měilì", "的:de", "火车:huǒchē", "可以:kěyǐ", "上:shàng", "坐:Zuò", "欣赏:xīnshǎng", "风光:fēngguāng", "一路:yílù", "田园:tiányuán"),
        correctAnswer = "坐,火车,一路,上,可以,欣赏,美丽,的,田园,风光",
        audioToSpeak = "坐火车一路上可以欣赏美丽的田园风光"
    )
)
