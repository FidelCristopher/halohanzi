package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 7: Sangat Banyak & Selain
 * Kosakata: 好多 (hǎoduō), 以外 (yǐwài)
 */

val bab51Stage7Part1Exercises = listOf(
    Exercise(
        id = "u51_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天公园里来了好多人",
        targetPinyin = "Jīntiān gōngyuán lǐláile hǎoduō rén",
        targetTranslation = "Hari ini banyak sekali orang datang ke taman.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好多:hǎoduō", "人:rén", "里来了:lǐláile", "今天:Jīntiān", "公园:gōngyuán"),
        correctAnswer = "今天,公园,里来了,好多,人",
        audioToSpeak = "今天公园里来了好多人。"
    ),
    Exercise(
        id = "u51_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工作以外我喜欢摄影",
        targetPinyin = "Gōngzuò yǐwài wǒ xǐhuan shèyǐng",
        targetTranslation = "Di luar pekerjaan saya suka fotografi.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("工作:Gōngzuò", "我:wǒ", "喜欢:xǐhuan", "以外:yǐwài", "摄影:shèyǐng"),
        correctAnswer = "工作,以外,我,喜欢,摄影",
        audioToSpeak = "工作以外我喜欢摄影。"
    ),
    Exercise(
        id = "u51_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天公园里来了好多人",
        targetPinyin = "Jīntiān gōngyuán lǐláile hǎoduō rén",
        targetTranslation = "Hari ini banyak sekali orang datang ke taman.",
        sentenceWithBlank = "____ 公园 里来了 好多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "人:rén", "好多:hǎoduō", "里来了:lǐláile"),
        correctAnswer = "今天,人",
        audioToSpeak = "今天公园里来了好多人。"
    ),
    Exercise(
        id = "u51_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工作以外我喜欢摄影",
        targetPinyin = "Gōngzuò yǐwài wǒ xǐhuan shèyǐng",
        targetTranslation = "Di luar pekerjaan saya suka fotografi.",
        sentenceWithBlank = "____ 以外 我 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工作:Gōngzuò", "摄影:shèyǐng", "我:wǒ", "喜欢:xǐhuan"),
        correctAnswer = "工作,摄影",
        audioToSpeak = "工作以外我喜欢摄影。"
    ),
    Exercise(
        id = "u51_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        targetTranslation = "sangat banyak",
        correctAnswer = "sangat banyak",
        audioToSpeak = "好多",
        pictureOptions = listOf(
            PictureOption("u51_s7_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u51_s7_p1_p1_1", "sangat banyak", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u51_s7_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u51_s7_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u51_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        targetTranslation = "selain / di luar",
        correctAnswer = "selain / di luar",
        audioToSpeak = "以外",
        pictureOptions = listOf(
            PictureOption("u51_s7_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u51_s7_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u51_s7_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s7_p1_p2_1", "selain / di luar", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u51_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s7_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u51_s7_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u51_s7_p1_q3_pc1_opt4", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s7_p1_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u51_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s7_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s7_p1_q3_pc2_opt3", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s7_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u51_s7_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u51_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s7_p1_q3_1", "好多", "hǎoduō", "sangat banyak"),
            MatchPairItem("u51_s7_p1_q3_2", "以外", "yǐwài", "selain / di luar"),
            MatchPairItem("u51_s7_p1_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s7_p1_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat banyak",
        sentenceWithBlank = "好多 (________)",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        correctAnswer = "haoduo",
        keyboardKeys = listOf("h", "a", "o", "d", "u", "e", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "好多"
    ),
    Exercise(
        id = "u51_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain / di luar",
        sentenceWithBlank = "以外 (________)",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        correctAnswer = "yiwai",
        keyboardKeys = listOf("y", "i", "w", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以外"
    ),
    Exercise(
        id = "u51_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 公园 里来了 好多 人",
        targetPinyin = "Jīntiān gōngyuán lǐláile hǎoduō rén",
        targetTranslation = "Hari ini banyak sekali orang datang ke taman.",
        options = listOf(
            "Hari ini banyak sekali orang datang ke taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini banyak sekali orang datang ke taman.",
        audioToSpeak = "今天公园里来了好多人。"
    ),
    Exercise(
        id = "u51_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工作 以外 我 喜欢 摄影",
        targetPinyin = "Gōngzuò yǐwài wǒ xǐhuan shèyǐng",
        targetTranslation = "Di luar pekerjaan saya suka fotografi.",
        options = listOf(
            "Di luar pekerjaan saya suka fotografi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di luar pekerjaan saya suka fotografi.",
        audioToSpeak = "工作以外我喜欢摄影。"
    ),
    Exercise(
        id = "u51_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 公园 里来了 好多 人",
        targetPinyin = "Jīntiān gōngyuán lǐláile hǎoduō rén",
        targetTranslation = "Hari ini banyak sekali orang datang ke taman.",
        sentenceWithBlank = "Arti dari 「好多」 adalah ________.",
        options = listOf("gembira", "marah", "sangat banyak", "sedih"),
        correctAnswer = "sangat banyak",
        audioToSpeak = "今天公园里来了好多人。"
    ),
    Exercise(
        id = "u51_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini banyak sekali orang datang ke taman.",
        targetHanzi = "今天 公园 里来了 好多 人",
        targetPinyin = "Jīntiān gōngyuán lǐláile hǎoduō rén",
        wordChips = listOf("好多:hǎoduō", "人:rén", "里来了:lǐláile", "今天:Jīntiān", "公园:gōngyuán"),
        correctAnswer = "今天,公园,里来了,好多,人",
        illustrationRes = 0,
        audioToSpeak = "今天公园里来了好多人。"
    ),
    Exercise(
        id = "u51_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di luar pekerjaan saya suka fotografi.",
        targetHanzi = "工作 以外 我 喜欢 摄影",
        targetPinyin = "Gōngzuò yǐwài wǒ xǐhuan shèyǐng",
        wordChips = listOf("工作:Gōngzuò", "我:wǒ", "喜欢:xǐhuan", "以外:yǐwài", "摄影:shèyǐng"),
        correctAnswer = "工作,以外,我,喜欢,摄影",
        audioToSpeak = "工作以外我喜欢摄影。"
    )
)

val bab51Stage7Part2Exercises = listOf(
    Exercise(
        id = "u51_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        targetTranslation = "sangat banyak",
        correctAnswer = "sangat banyak",
        audioToSpeak = "好多",
        pictureOptions = listOf(
            PictureOption("u51_s7_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u51_s7_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u51_s7_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s7_p2_p1_1", "sangat banyak", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u51_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        targetTranslation = "selain / di luar",
        correctAnswer = "selain / di luar",
        audioToSpeak = "以外",
        pictureOptions = listOf(
            PictureOption("u51_s7_p2_p2_1", "selain / di luar", "", R.drawable.art_pos_out, true),
            PictureOption("u51_s7_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u51_s7_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u51_s7_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u51_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s7_p2_q3_pc1_opt1", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s7_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u51_s7_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u51_s7_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u51_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s7_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u51_s7_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u51_s7_p2_q3_pc2_opt3", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s7_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u51_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s7_p2_q3_1", "好多", "hǎoduō", "sangat banyak"),
            MatchPairItem("u51_s7_p2_q3_2", "以外", "yǐwài", "selain / di luar"),
            MatchPairItem("u51_s7_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s7_p2_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat banyak",
        sentenceWithBlank = "好多 (________)",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        correctAnswer = "haoduo",
        keyboardKeys = listOf("h", "a", "o", "d", "u", "e", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "好多"
    ),
    Exercise(
        id = "u51_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain / di luar",
        sentenceWithBlank = "以外 (________)",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        correctAnswer = "yiwai",
        keyboardKeys = listOf("y", "i", "w", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以外"
    ),
    Exercise(
        id = "u51_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去云南 旅游那趟 我们拍了 好多 美丽的 风景照片",
        targetPinyin = "QùYúnnán lǚyóunàtàng wǒmenpāile hǎoduō měilìde fēngjǐngzhàopiàn",
        targetTranslation = "Perjalanan wisata ke Yunnan waktu itu kami memotret banyak sekali foto indah.",
        options = listOf(
            "Perjalanan wisata ke Yunnan waktu itu kami memotret banyak sekali foto indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perjalanan wisata ke Yunnan waktu itu kami memotret banyak sekali foto indah.",
        audioToSpeak = "去云南旅游那趟我们拍了好多美丽的风景照片。"
    ),
    Exercise(
        id = "u51_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "除了汉语和 英语以外 她还自学 了一点 日语日常 会话",
        targetPinyin = "ChúleHànyǔhé Yīngyǔyǐwài tāháizìxué leyìdiǎn Rìyǔrìcháng huìhuà",
        targetTranslation = "Selain Mandarin dan Inggris ia juga belajar mandiri sedikit percakapan Jepang.",
        options = listOf(
            "Selain Mandarin dan Inggris ia juga belajar mandiri sedikit percakapan Jepang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selain Mandarin dan Inggris ia juga belajar mandiri sedikit percakapan Jepang.",
        audioToSpeak = "除了汉语和英语以外她还自学了一点日语日常会话。"
    ),
    Exercise(
        id = "u51_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "去云南 旅游那趟 我们拍了 好多 美丽的 风景照片",
        targetPinyin = "QùYúnnán lǚyóunàtàng wǒmenpāile hǎoduō měilìde fēngjǐngzhàopiàn",
        targetTranslation = "Perjalanan wisata ke Yunnan waktu itu kami memotret banyak sekali foto indah.",
        sentenceWithBlank = "Arti dari 「好多」 adalah ________.",
        options = listOf("sedih", "marah", "sangat banyak", "gembira"),
        correctAnswer = "sangat banyak",
        audioToSpeak = "去云南旅游那趟我们拍了好多美丽的风景照片。"
    ),
    Exercise(
        id = "u51_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perjalanan wisata ke Yunnan waktu itu kami memotret banyak sekali foto indah.",
        targetHanzi = "去云南 旅游那趟 我们拍了 好多 美丽的 风景照片",
        targetPinyin = "QùYúnnán lǚyóunàtàng wǒmenpāile hǎoduō měilìde fēngjǐngzhàopiàn",
        wordChips = listOf("好多:hǎoduō", "美丽的:měilìde", "我们拍了:wǒmenpāile", "去云南:QùYúnnán", "风景照片:fēngjǐngzhàopiàn", "旅游那趟:lǚyóunàtàng"),
        correctAnswer = "去云南,旅游那趟,我们拍了,好多,美丽的,风景照片",
        illustrationRes = 0,
        audioToSpeak = "去云南旅游那趟我们拍了好多美丽的风景照片。"
    ),
    Exercise(
        id = "u51_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selain Mandarin dan Inggris ia juga belajar mandiri sedikit percakapan Jepang.",
        targetHanzi = "除了汉语和 英语以外 她还自学 了一点 日语日常 会话",
        targetPinyin = "ChúleHànyǔhé Yīngyǔyǐwài tāháizìxué leyìdiǎn Rìyǔrìcháng huìhuà",
        wordChips = listOf("了一点:leyìdiǎn", "她还自学:tāháizìxué", "会话:huìhuà", "除了汉语和:ChúleHànyǔhé", "英语以外:Yīngyǔyǐwài", "日语日常:Rìyǔrìcháng"),
        correctAnswer = "除了汉语和,英语以外,她还自学,了一点,日语日常,会话",
        audioToSpeak = "除了汉语和英语以外她还自学了一点日语日常会话。"
    )
)
