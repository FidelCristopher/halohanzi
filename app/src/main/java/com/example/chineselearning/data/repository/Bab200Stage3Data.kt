package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage3Part1Exercises = listOf(
    Exercise(
        id = "u200_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "南北方的饮食习惯存在很大差异",
        targetPinyin = "Nánběi fāng de yǐnshí xíguàn cúnzài hěn dà chāyì",
        targetTranslation = "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
        dialogueSpeakerText = "春天的公园呈现出一片生机勃勃",
        dialogueSpeakerPinyin = "Chūntiān de gōngyuán chéngxiàn chū yí piàn shēngjībóbó",
        dialogueBlankIsFirst = true,
        wordChips = listOf("饮食:yǐnshí", "大:dà", "差异:chāyì", "存在:cúnzài", "的:de", "方:fāng", "南北:Nánběi", "很:hěn", "习惯:xíguàn"),
        correctAnswer = "南北,方,的,饮食,习惯,存在,很,大,差异",
        audioToSpeak = "南北方的饮食习惯存在很大差异"
    ),
    Exercise(
        id = "u200_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天的公园呈现出一片生机勃勃",
        targetPinyin = "Chūntiān de gōngyuán chéngxiàn chū yí piàn shēngjībóbó",
        targetTranslation = "Taman di musim semi menampilkan suasana penuh kehidupan.",
        dialogueSpeakerText = "南北方的饮食习惯存在很大差异",
        dialogueSpeakerPinyin = "Nánběi fāng de yǐnshí xíguàn cúnzài hěn dà chāyì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("生机勃勃:shēngjībóbó", "出:chū", "公园:gōngyuán", "的:de", "呈现:chéngxiàn", "春天:Chūntiān", "一:yí", "片:piàn"),
        correctAnswer = "春天,的,公园,呈现,出,一,片,生机勃勃",
        audioToSpeak = "春天的公园呈现出一片生机勃勃"
    ),
    Exercise(
        id = "u200_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "南北方的饮食习惯存在很大差异",
        targetPinyin = "Nánběi fāng de yǐnshí xíguàn cúnzài hěn dà chāyì",
        targetTranslation = "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
        sentenceWithBlank = "____ 方 的 饮食 习惯 存在 很 大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("南北:Nánběi", "差异:chāyì", "饮食:yǐnshí", "大:dà"),
        correctAnswer = "南北,差异",
        audioToSpeak = "南北方的饮食习惯存在很大差异"
    ),
    Exercise(
        id = "u200_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天的公园呈现出一片生机勃勃",
        targetPinyin = "Chūntiān de gōngyuán chéngxiàn chū yí piàn shēngjībóbó",
        targetTranslation = "Taman di musim semi menampilkan suasana penuh kehidupan.",
        sentenceWithBlank = "____ 的 公园 呈现 出 一 片 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "生机勃勃:shēngjībóbó", "出:chū", "公园:gōngyuán"),
        correctAnswer = "春天,生机勃勃",
        audioToSpeak = "春天的公园呈现出一片生机勃勃"
    ),
    Exercise(
        id = "u200_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差异",
        targetPinyin = "chāyì",
        targetTranslation = "perbedaan / disparitas",
        correctAnswer = "perbedaan / disparitas",
        audioToSpeak = "差异",
        pictureOptions = listOf(
            PictureOption("u200_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u200_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u200_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u200_s3_p1_opt1_1", "perbedaan / disparitas", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u200_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呈现",
        targetPinyin = "chéngxiàn",
        targetTranslation = "menampilkan / memperlihatkan",
        correctAnswer = "menampilkan / memperlihatkan",
        audioToSpeak = "呈现",
        pictureOptions = listOf(
            PictureOption("u200_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u200_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s3_p1_opt2_1", "menampilkan / memperlihatkan", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u200_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽象",
        targetPinyin = "chōuxiàng",
        targetTranslation = "abstrak",
        correctAnswer = "abstrak",
        audioToSpeak = "抽象",
        pictureOptions = listOf(
            PictureOption("u200_s3_p1_q3_pc1_opt3", "abstrak", "", R.drawable.art_log_question, true),
            PictureOption("u200_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u200_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u200_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s3_p1_m3_1", "差异", "chāyì", "perbedaan / disparitas"),
            MatchPairItem("u200_s3_p1_m3_2", "呈现", "chéngxiàn", "menampilkan / memperlihatkan"),
            MatchPairItem("u200_s3_p1_m3_3", "抽象", "chōuxiàng", "abstrak")
        )
    ),

    Exercise(
        id = "u200_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan / disparitas",
        sentenceWithBlank = "差异 (________)",
        targetHanzi = "差异",
        targetPinyin = "chāyì",
        correctAnswer = "chayi",
        keyboardKeys = listOf("c", "h", "a", "y", "i", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "差异"
    ),

    Exercise(
        id = "u200_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / memperlihatkan",
        sentenceWithBlank = "呈现 (________)",
        targetHanzi = "呈现",
        targetPinyin = "chéngxiàn",
        correctAnswer = "chengxian",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "x", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "呈现"
    ),

    Exercise(
        id = "u200_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南北 方 的 饮食 习惯 存在 很 大 差异",
        targetPinyin = "Nánběi fāng de yǐnshí xíguàn cúnzài hěn dà chāyì",
        targetTranslation = "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
        correctAnswer = "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
        audioToSpeak = "南北方的饮食习惯存在很大差异",
        options = listOf(
            "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
            "Terus belajar agar tidak tersingkir karena ketinggalan zaman.",
            "Taman di musim semi menampilkan suasana penuh kehidupan.",
            "Konsep filsafat ini terdengar cukup abstrak."
        )
    ),

    Exercise(
        id = "u200_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "春天 的 公园 呈现 出 一 片 生机勃勃",
        targetPinyin = "Chūntiān de gōngyuán chéngxiàn chū yí piàn shēngjībóbó",
        targetTranslation = "Taman di musim semi menampilkan suasana penuh kehidupan.",
        correctAnswer = "Taman di musim semi menampilkan suasana penuh kehidupan.",
        illustrationRes = 0,
        audioToSpeak = "春天的公园呈现出一片生机勃勃",
        options = listOf(
            "Taman di musim semi menampilkan suasana penuh kehidupan.",
            "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
            "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
            "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam."
        )
    ),

    Exercise(
        id = "u200_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
        targetHanzi = "南北 方 的 饮食 习惯 存在 很 大 差异",
        targetPinyin = "Nánběi fāng de yǐnshí xíguàn cúnzài hěn dà chāyì",
        wordChips = listOf("饮食:yǐnshí", "大:dà", "差异:chāyì", "存在:cúnzài", "的:de", "方:fāng", "南北:Nánběi", "很:hěn", "习惯:xíguàn"),
        correctAnswer = "南北,方,的,饮食,习惯,存在,很,大,差异",
        illustrationRes = 0,
        audioToSpeak = "南北方的饮食习惯存在很大差异"
    ),

    Exercise(
        id = "u200_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman di musim semi menampilkan suasana penuh kehidupan.",
        targetHanzi = "春天 的 公园 呈现 出 一 片 生机勃勃",
        targetPinyin = "Chūntiān de gōngyuán chéngxiàn chū yí piàn shēngjībóbó",
        wordChips = listOf("生机勃勃:shēngjībóbó", "出:chū", "公园:gōngyuán", "的:de", "呈现:chéngxiàn", "春天:Chūntiān", "一:yí", "片:piàn"),
        correctAnswer = "春天,的,公园,呈现,出,一,片,生机勃勃",
        audioToSpeak = "春天的公园呈现出一片生机勃勃"
    )
)

val bab200Stage3Part2Exercises = listOf(
    Exercise(
        id = "u200_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呈现",
        targetPinyin = "chéngxiàn",
        targetTranslation = "menampilkan / memperlihatkan",
        correctAnswer = "menampilkan / memperlihatkan",
        audioToSpeak = "呈现",
        pictureOptions = listOf(
            PictureOption("u200_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u200_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u200_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u200_s3_p2_opt1_1", "menampilkan / memperlihatkan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u200_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽象",
        targetPinyin = "chōuxiàng",
        targetTranslation = "abstrak",
        correctAnswer = "abstrak",
        audioToSpeak = "抽象",
        pictureOptions = listOf(
            PictureOption("u200_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u200_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u200_s3_p2_opt2_1", "abstrak", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u200_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差异",
        targetPinyin = "chāyì",
        targetTranslation = "perbedaan / disparitas",
        correctAnswer = "perbedaan / disparitas",
        audioToSpeak = "差异",
        pictureOptions = listOf(
            PictureOption("u200_s3_p2_q3_pc1_opt3", "perbedaan / disparitas", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u200_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u200_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u200_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u200_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s3_p2_m3_1", "差异", "chāyì", "perbedaan / disparitas"),
            MatchPairItem("u200_s3_p2_m3_2", "呈现", "chéngxiàn", "menampilkan / memperlihatkan"),
            MatchPairItem("u200_s3_p2_m3_3", "抽象", "chōuxiàng", "abstrak")
        )
    ),

    Exercise(
        id = "u200_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / memperlihatkan",
        sentenceWithBlank = "呈现 (________)",
        targetHanzi = "呈现",
        targetPinyin = "chéngxiàn",
        correctAnswer = "chengxian",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "x", "i", "a", "o", "u", "s", "t"),
        audioToSpeak = "呈现"
    ),

    Exercise(
        id = "u200_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "abstrak",
        sentenceWithBlank = "抽象 (________)",
        targetHanzi = "抽象",
        targetPinyin = "chōuxiàng",
        correctAnswer = "chouxiang",
        keyboardKeys = listOf("c", "h", "o", "u", "x", "i", "a", "n", "g", "e", "s", "t"),
        audioToSpeak = "抽象"
    ),

    Exercise(
        id = "u200_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 哲学 概念 听 起来 比较 抽象",
        targetPinyin = "Zhège zhéxué gàiniàn tīng qǐlái bǐjiào chōuxiàng",
        targetTranslation = "Konsep filsafat ini terdengar cukup abstrak.",
        correctAnswer = "Konsep filsafat ini terdengar cukup abstrak.",
        audioToSpeak = "这个哲学概念听起来比较抽象",
        options = listOf(
            "Konsep filsafat ini terdengar cukup abstrak.",
            "Kebiasaan makan utara dan selatan memiliki perbedaan besar.",
            "Taman di musim semi menampilkan suasana penuh kehidupan.",
            "Kita harus menghormati perbedaan antarbudaya."
        )
    ),

    Exercise(
        id = "u200_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 尊重 不同 文化 之间 的 差异",
        targetPinyin = "Wǒmen yào zūnzhòng bùtóng wénhuà zhījiān de chāyì",
        targetTranslation = "Kita harus menghormati perbedaan antarbudaya.",
        correctAnswer = "Kita harus menghormati perbedaan antarbudaya.",
        illustrationRes = 0,
        audioToSpeak = "我们要尊重不同文化之间的差异",
        options = listOf(
            "Kita harus menghormati perbedaan antarbudaya.",
            "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
            "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
            "Dia sangat aktif berbicara di kelas."
        )
    ),

    Exercise(
        id = "u200_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konsep filsafat ini terdengar cukup abstrak.",
        targetHanzi = "这个 哲学 概念 听 起来 比较 抽象",
        targetPinyin = "Zhège zhéxué gàiniàn tīng qǐlái bǐjiào chōuxiàng",
        wordChips = listOf("起来:qǐlái", "这个:Zhège", "比较:bǐjiào", "哲学:zhéxué", "概念:gàiniàn", "听:tīng", "抽象:chōuxiàng"),
        correctAnswer = "这个,哲学,概念,听,起来,比较,抽象",
        illustrationRes = 0,
        audioToSpeak = "这个哲学概念听起来比较抽象"
    ),

    Exercise(
        id = "u200_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menghormati perbedaan antarbudaya.",
        targetHanzi = "我们 要 尊重 不同 文化 之间 的 差异",
        targetPinyin = "Wǒmen yào zūnzhòng bùtóng wénhuà zhījiān de chāyì",
        wordChips = listOf("之间:zhījiān", "尊重:zūnzhòng", "的:de", "文化:wénhuà", "不同:bùtóng", "差异:chāyì", "要:yào", "我们:Wǒmen"),
        correctAnswer = "我们,要,尊重,不同,文化,之间,的,差异",
        audioToSpeak = "我们要尊重不同文化之间的差异"
    )
)
