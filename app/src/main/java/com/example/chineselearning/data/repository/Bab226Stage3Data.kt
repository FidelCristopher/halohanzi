package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage3Part1Exercises = listOf(
    Exercise(
        id = "u226_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "随着春天的来临公园里百花盛开",
        targetPinyin = "Suízhe chūntiān de láilín gōngyuán lǐ bǎihuā shèngkāi",
        targetTranslation = "Seiring tibanya musim semi bunga-bunga mekar di taman.",
        dialogueSpeakerText = "近来工作比较忙我好久没去健身房了",
        dialogueSpeakerPinyin = "Jìnlái gōngzuò bǐjiào máng wǒ hǎojiǔ méi qù jiànshēnfáng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("随着:Suízhe", "公园:gōngyuán", "里:lǐ", "的:de", "来临:láilín", "盛开:shèngkāi", "春天:chūntiān", "百花:bǎihuā"),
        correctAnswer = "随着,春天,的,来临,公园,里,百花,盛开",
        audioToSpeak = "随着春天的来临公园里百花盛开"
    ),
    Exercise(
        id = "u226_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "近来工作比较忙我好久没去健身房了",
        targetPinyin = "Jìnlái gōngzuò bǐjiào máng wǒ hǎojiǔ méi qù jiànshēnfáng le",
        targetTranslation = "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
        dialogueSpeakerText = "随着春天的来临公园里百花盛开",
        dialogueSpeakerPinyin = "Suízhe chūntiān de láilín gōngyuán lǐ bǎihuā shèngkāi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("好久:hǎojiǔ", "忙:máng", "没:méi", "比较:bǐjiào", "健身房:jiànshēnfáng", "去:qù", "我:wǒ", "了:le", "工作:gōngzuò", "近来:Jìnlái"),
        correctAnswer = "近来,工作,比较,忙,我,好久,没,去,健身房,了",
        audioToSpeak = "近来工作比较忙我好久没去健身房了"
    ),
    Exercise(
        id = "u226_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "随着春天的来临公园里百花盛开",
        targetPinyin = "Suízhe chūntiān de láilín gōngyuán lǐ bǎihuā shèngkāi",
        targetTranslation = "Seiring tibanya musim semi bunga-bunga mekar di taman.",
        sentenceWithBlank = "____ 春天 的 来临 公园 里 百花 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("随着:Suízhe", "盛开:shèngkāi", "公园:gōngyuán", "里:lǐ"),
        correctAnswer = "随着,盛开",
        audioToSpeak = "随着春天的来临公园里百花盛开"
    ),
    Exercise(
        id = "u226_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "近来工作比较忙我好久没去健身房了",
        targetPinyin = "Jìnlái gōngzuò bǐjiào máng wǒ hǎojiǔ méi qù jiànshēnfáng le",
        targetTranslation = "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
        sentenceWithBlank = "____ 工作 比较 忙 我 好久 没 去 健身房 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("近来:Jìnlái", "了:le", "好久:hǎojiǔ", "忙:máng"),
        correctAnswer = "近来,了",
        audioToSpeak = "近来工作比较忙我好久没去健身房了"
    ),
    Exercise(
        id = "u226_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来临",
        targetPinyin = "láilín",
        targetTranslation = "tiba / datang (era/musim)",
        correctAnswer = "tiba / datang (era/musim)",
        audioToSpeak = "来临",
        pictureOptions = listOf(
            PictureOption("u226_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u226_s3_p1_opt1_1", "tiba / datang (era/musim)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u226_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u226_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u226_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近来",
        targetPinyin = "jìnlái",
        targetTranslation = "belakangan ini",
        correctAnswer = "belakangan ini",
        audioToSpeak = "近来",
        pictureOptions = listOf(
            PictureOption("u226_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u226_s3_p1_opt2_1", "belakangan ini", "", R.drawable.art_cal_today, true),
            PictureOption("u226_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u226_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u226_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来往",
        targetPinyin = "láiwǎng",
        targetTranslation = "hilir mudik / berhubungan",
        correctAnswer = "hilir mudik / berhubungan",
        audioToSpeak = "来往",
        pictureOptions = listOf(
            PictureOption("u226_s3_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s3_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s3_p1_q3_pc1_opt2", "hilir mudik / berhubungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u226_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u226_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s3_p1_m3_1", "来临", "láilín", "tiba / datang (era/musim)"),
            MatchPairItem("u226_s3_p1_m3_2", "近来", "jìnlái", "belakangan ini"),
            MatchPairItem("u226_s3_p1_m3_3", "来往", "láiwǎng", "hilir mudik / berhubungan")
        )
    ),

    Exercise(
        id = "u226_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba / datang (era/musim)",
        sentenceWithBlank = "来临 (________)",
        targetHanzi = "来临",
        targetPinyin = "láilín",
        correctAnswer = "lailin",
        keyboardKeys = listOf("l", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "m"),
        audioToSpeak = "来临"
    ),

    Exercise(
        id = "u226_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belakangan ini",
        sentenceWithBlank = "近来 (________)",
        targetHanzi = "近来",
        targetPinyin = "jìnlái",
        correctAnswer = "jinlai",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近来"
    ),

    Exercise(
        id = "u226_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "随着 春天 的 来临 公园 里 百花 盛开",
        targetPinyin = "Suízhe chūntiān de láilín gōngyuán lǐ bǎihuā shèngkāi",
        targetTranslation = "Seiring tibanya musim semi bunga-bunga mekar di taman.",
        correctAnswer = "Seiring tibanya musim semi bunga-bunga mekar di taman.",
        audioToSpeak = "随着春天的来临公园里百花盛开",
        options = listOf(
            "Seiring tibanya musim semi bunga-bunga mekar di taman.",
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
            "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang."
        )
    ),

    Exercise(
        id = "u226_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "近来 工作 比较 忙 我 好久 没 去 健身房 了",
        targetPinyin = "Jìnlái gōngzuò bǐjiào máng wǒ hǎojiǔ méi qù jiànshēnfáng le",
        targetTranslation = "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
        correctAnswer = "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
        illustrationRes = 0,
        audioToSpeak = "近来工作比较忙我好久没去健身房了",
        options = listOf(
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
            "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar.",
            "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
            "Saya belum pernah melihat pemandangan matahari terbit semegah ini."
        )
    ),

    Exercise(
        id = "u226_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seiring tibanya musim semi bunga-bunga mekar di taman.",
        targetHanzi = "随着 春天 的 来临 公园 里 百花 盛开",
        targetPinyin = "Suízhe chūntiān de láilín gōngyuán lǐ bǎihuā shèngkāi",
        wordChips = listOf("随着:Suízhe", "公园:gōngyuán", "里:lǐ", "的:de", "来临:láilín", "盛开:shèngkāi", "春天:chūntiān", "百花:bǎihuā"),
        correctAnswer = "随着,春天,的,来临,公园,里,百花,盛开",
        illustrationRes = 0,
        audioToSpeak = "随着春天的来临公园里百花盛开"
    ),

    Exercise(
        id = "u226_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
        targetHanzi = "近来 工作 比较 忙 我 好久 没 去 健身房 了",
        targetPinyin = "Jìnlái gōngzuò bǐjiào máng wǒ hǎojiǔ méi qù jiànshēnfáng le",
        wordChips = listOf("好久:hǎojiǔ", "忙:máng", "没:méi", "比较:bǐjiào", "健身房:jiànshēnfáng", "去:qù", "我:wǒ", "了:le", "工作:gōngzuò", "近来:Jìnlái"),
        correctAnswer = "近来,工作,比较,忙,我,好久,没,去,健身房,了",
        audioToSpeak = "近来工作比较忙我好久没去健身房了"
    )
)

val bab226Stage3Part2Exercises = listOf(
    Exercise(
        id = "u226_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近来",
        targetPinyin = "jìnlái",
        targetTranslation = "belakangan ini",
        correctAnswer = "belakangan ini",
        audioToSpeak = "近来",
        pictureOptions = listOf(
            PictureOption("u226_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u226_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u226_s3_p2_opt1_1", "belakangan ini", "", R.drawable.art_cal_today, true),
            PictureOption("u226_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u226_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来往",
        targetPinyin = "láiwǎng",
        targetTranslation = "hilir mudik / berhubungan",
        correctAnswer = "hilir mudik / berhubungan",
        audioToSpeak = "来往",
        pictureOptions = listOf(
            PictureOption("u226_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u226_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u226_s3_p2_opt2_1", "hilir mudik / berhubungan", "", R.drawable.art_nature_flower, true),
            PictureOption("u226_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u226_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "来临",
        targetPinyin = "láilín",
        targetTranslation = "tiba / datang (era/musim)",
        correctAnswer = "tiba / datang (era/musim)",
        audioToSpeak = "来临",
        pictureOptions = listOf(
            PictureOption("u226_s3_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u226_s3_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u226_s3_p2_q3_pc1_opt2", "tiba / datang (era/musim)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u226_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u226_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s3_p2_m3_1", "来临", "láilín", "tiba / datang (era/musim)"),
            MatchPairItem("u226_s3_p2_m3_2", "近来", "jìnlái", "belakangan ini"),
            MatchPairItem("u226_s3_p2_m3_3", "来往", "láiwǎng", "hilir mudik / berhubungan")
        )
    ),

    Exercise(
        id = "u226_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belakangan ini",
        sentenceWithBlank = "近来 (________)",
        targetHanzi = "近来",
        targetPinyin = "jìnlái",
        correctAnswer = "jinlai",
        keyboardKeys = listOf("j", "i", "n", "l", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "近来"
    ),

    Exercise(
        id = "u226_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilir mudik / berhubungan",
        sentenceWithBlank = "来往 (________)",
        targetHanzi = "来往",
        targetPinyin = "láiwǎng",
        correctAnswer = "laiwang",
        keyboardKeys = listOf("l", "a", "i", "w", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "来往"
    ),

    Exercise(
        id = "u226_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过 马路 时 一定 要 注意 来往 车辆",
        targetPinyin = "Guò mǎlù shí yídìng yào zhùyì láiwǎng chēliàng",
        targetTranslation = "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
        correctAnswer = "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
        audioToSpeak = "过马路时一定要注意来往车辆",
        options = listOf(
            "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
            "Seiring tibanya musim semi bunga-bunga mekar di taman.",
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik."
        )
    ),

    Exercise(
        id = "u226_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "两 家 邻居 平时 经常 来往 关系 很 好",
        targetPinyin = "Liǎng jiā línjū píngshí jīngcháng láiwǎng guānxi hěn hǎo",
        targetTranslation = "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
        correctAnswer = "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "两家邻居平时经常来往关系很好",
        options = listOf(
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
            "Karena cuaca jadwal keberangkatan pesawat belum diumumkan.",
            "Saya belum pernah melihat pemandangan matahari terbit semegah ini.",
            "Dia tidak pernah menyerah pada mimpinya menjadi penulis."
        )
    ),

    Exercise(
        id = "u226_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
        targetHanzi = "过 马路 时 一定 要 注意 来往 车辆",
        targetPinyin = "Guò mǎlù shí yídìng yào zhùyì láiwǎng chēliàng",
        wordChips = listOf("时:shí", "马路:mǎlù", "过:Guò", "来往:láiwǎng", "要:yào", "车辆:chēliàng", "注意:zhùyì", "一定:yídìng"),
        correctAnswer = "过,马路,时,一定,要,注意,来往,车辆",
        illustrationRes = 0,
        audioToSpeak = "过马路时一定要注意来往车辆"
    ),

    Exercise(
        id = "u226_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
        targetHanzi = "两 家 邻居 平时 经常 来往 关系 很 好",
        targetPinyin = "Liǎng jiā línjū píngshí jīngcháng láiwǎng guānxi hěn hǎo",
        wordChips = listOf("关系:guānxi", "邻居:línjū", "好:hǎo", "两:Liǎng", "经常:jīngcháng", "平时:píngshí", "很:hěn", "来往:láiwǎng", "家:jiā"),
        correctAnswer = "两,家,邻居,平时,经常,来往,关系,很,好",
        audioToSpeak = "两家邻居平时经常来往关系很好"
    )
)
