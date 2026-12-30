package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab226Stage2Part1Exercises = listOf(
    Exercise(
        id = "u226_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下围棋是一项非常锻炼智力的运动",
        targetPinyin = "Xià wéiqí shì yí xiàng fēicháng duànliàn zhìlì de yùndòng",
        targetTranslation = "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
        dialogueSpeakerText = "请仔细核对账单上的金额数目",
        dialogueSpeakerPinyin = "Qǐng zǐxì héduì zhàngdān shàng de jīn’é shùmù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("下:Xià", "锻炼:duànliàn", "的:de", "项:xiàng", "非常:fēicháng", "运动:yùndòng", "围棋:wéiqí", "智力:zhìlì", "是:shì", "一:yí"),
        correctAnswer = "下,围棋,是,一,项,非常,锻炼,智力,的,运动",
        audioToSpeak = "下围棋是一项非常锻炼智力的运动"
    ),
    Exercise(
        id = "u226_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请仔细核对账单上的金额数目",
        targetPinyin = "Qǐng zǐxì héduì zhàngdān shàng de jīn’é shùmù",
        targetTranslation = "Harap periksa teliti jumlah nominal di tagihan.",
        dialogueSpeakerText = "下围棋是一项非常锻炼智力的运动",
        dialogueSpeakerPinyin = "Xià wéiqí shì yí xiàng fēicháng duànliàn zhìlì de yùndòng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上:shàng", "账单:zhàngdān", "核对:héduì", "金额:jīn’é", "请:Qǐng", "数目:shùmù", "的:de", "仔细:zǐxì"),
        correctAnswer = "请,仔细,核对,账单,上,的,金额,数目",
        audioToSpeak = "请仔细核对账单上的金额数目"
    ),
    Exercise(
        id = "u226_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下围棋是一项非常锻炼智力的运动",
        targetPinyin = "Xià wéiqí shì yí xiàng fēicháng duànliàn zhìlì de yùndòng",
        targetTranslation = "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
        sentenceWithBlank = "____ 围棋 是 一 项 非常 锻炼 智力 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下:Xià", "运动:yùndòng", "锻炼:duànliàn", "的:de"),
        correctAnswer = "下,运动",
        audioToSpeak = "下围棋是一项非常锻炼智力的运动"
    ),
    Exercise(
        id = "u226_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请仔细核对账单上的金额数目",
        targetPinyin = "Qǐng zǐxì héduì zhàngdān shàng de jīn’é shùmù",
        targetTranslation = "Harap periksa teliti jumlah nominal di tagihan.",
        sentenceWithBlank = "____ 仔细 核对 账单 上 的 金额 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "数目:shùmù", "上:shàng", "账单:zhàngdān"),
        correctAnswer = "请,数目",
        audioToSpeak = "请仔细核对账单上的金额数目"
    ),
    Exercise(
        id = "u226_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智力",
        targetPinyin = "zhìlì",
        targetTranslation = "kecerdasan / intelektualitas",
        correctAnswer = "kecerdasan / intelektualitas",
        audioToSpeak = "智力",
        pictureOptions = listOf(
            PictureOption("u226_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u226_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u226_s2_p1_opt1_1", "kecerdasan / intelektualitas", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u226_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数目",
        targetPinyin = "shùmù",
        targetTranslation = "jumlah / angka",
        correctAnswer = "jumlah / angka",
        audioToSpeak = "数目",
        pictureOptions = listOf(
            PictureOption("u226_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u226_s2_p1_opt2_1", "jumlah / angka", "", R.drawable.art_digi_internet, true),
            PictureOption("u226_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u226_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u226_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "次数",
        targetPinyin = "cìshù",
        targetTranslation = "jumlah kali / frekuensi",
        correctAnswer = "jumlah kali / frekuensi",
        audioToSpeak = "次数",
        pictureOptions = listOf(
            PictureOption("u226_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u226_s2_p1_q3_pc1_opt3", "jumlah kali / frekuensi", "", R.drawable.art_digi_internet, true),
            PictureOption("u226_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u226_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u226_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s2_p1_m3_1", "智力", "zhìlì", "kecerdasan / intelektualitas"),
            MatchPairItem("u226_s2_p1_m3_2", "数目", "shùmù", "jumlah / angka"),
            MatchPairItem("u226_s2_p1_m3_3", "次数", "cìshù", "jumlah kali / frekuensi")
        )
    ),

    Exercise(
        id = "u226_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kecerdasan / intelektualitas",
        sentenceWithBlank = "智力 (________)",
        targetHanzi = "智力",
        targetPinyin = "zhìlì",
        correctAnswer = "zhili",
        keyboardKeys = listOf("z", "h", "i", "l", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "智力"
    ),

    Exercise(
        id = "u226_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah / angka",
        sentenceWithBlank = "数目 (________)",
        targetHanzi = "数目",
        targetPinyin = "shùmù",
        correctAnswer = "shumu",
        keyboardKeys = listOf("s", "h", "u", "m", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "数目"
    ),

    Exercise(
        id = "u226_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下 围棋 是 一 项 非常 锻炼 智力 的 运动",
        targetPinyin = "Xià wéiqí shì yí xiàng fēicháng duànliàn zhìlì de yùndòng",
        targetTranslation = "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
        correctAnswer = "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
        audioToSpeak = "下围棋是一项非常锻炼智力的运动",
        options = listOf(
            "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
            "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
            "Seiring tibanya musim semi bunga-bunga mekar di taman."
        )
    ),

    Exercise(
        id = "u226_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 仔细 核对 账单 上 的 金额 数目",
        targetPinyin = "Qǐng zǐxì héduì zhàngdān shàng de jīn’é shùmù",
        targetTranslation = "Harap periksa teliti jumlah nominal di tagihan.",
        correctAnswer = "Harap periksa teliti jumlah nominal di tagihan.",
        illustrationRes = 0,
        audioToSpeak = "请仔细核对账单上的金额数目",
        options = listOf(
            "Harap periksa teliti jumlah nominal di tagihan.",
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym.",
            "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik."
        )
    ),

    Exercise(
        id = "u226_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bermain Go adalah kegiatan yang sangat melatih kecerdasan.",
        targetHanzi = "下 围棋 是 一 项 非常 锻炼 智力 的 运动",
        targetPinyin = "Xià wéiqí shì yí xiàng fēicháng duànliàn zhìlì de yùndòng",
        wordChips = listOf("下:Xià", "锻炼:duànliàn", "的:de", "项:xiàng", "非常:fēicháng", "运动:yùndòng", "围棋:wéiqí", "智力:zhìlì", "是:shì", "一:yí"),
        correctAnswer = "下,围棋,是,一,项,非常,锻炼,智力,的,运动",
        illustrationRes = 0,
        audioToSpeak = "下围棋是一项非常锻炼智力的运动"
    ),

    Exercise(
        id = "u226_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap periksa teliti jumlah nominal di tagihan.",
        targetHanzi = "请 仔细 核对 账单 上 的 金额 数目",
        targetPinyin = "Qǐng zǐxì héduì zhàngdān shàng de jīn’é shùmù",
        wordChips = listOf("上:shàng", "账单:zhàngdān", "核对:héduì", "金额:jīn’é", "请:Qǐng", "数目:shùmù", "的:de", "仔细:zǐxì"),
        correctAnswer = "请,仔细,核对,账单,上,的,金额,数目",
        audioToSpeak = "请仔细核对账单上的金额数目"
    )
)

val bab226Stage2Part2Exercises = listOf(
    Exercise(
        id = "u226_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数目",
        targetPinyin = "shùmù",
        targetTranslation = "jumlah / angka",
        correctAnswer = "jumlah / angka",
        audioToSpeak = "数目",
        pictureOptions = listOf(
            PictureOption("u226_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u226_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u226_s2_p2_opt1_1", "jumlah / angka", "", R.drawable.art_digi_internet, true),
            PictureOption("u226_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u226_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "次数",
        targetPinyin = "cìshù",
        targetTranslation = "jumlah kali / frekuensi",
        correctAnswer = "jumlah kali / frekuensi",
        audioToSpeak = "次数",
        pictureOptions = listOf(
            PictureOption("u226_s2_p2_opt2_1", "jumlah kali / frekuensi", "", R.drawable.art_digi_internet, true),
            PictureOption("u226_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u226_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u226_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u226_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "智力",
        targetPinyin = "zhìlì",
        targetTranslation = "kecerdasan / intelektualitas",
        correctAnswer = "kecerdasan / intelektualitas",
        audioToSpeak = "智力",
        pictureOptions = listOf(
            PictureOption("u226_s2_p2_q3_pc1_opt3", "kecerdasan / intelektualitas", "", R.drawable.art_edu_study, true),
            PictureOption("u226_s2_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u226_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u226_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u226_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u226_s2_p2_m3_1", "智力", "zhìlì", "kecerdasan / intelektualitas"),
            MatchPairItem("u226_s2_p2_m3_2", "数目", "shùmù", "jumlah / angka"),
            MatchPairItem("u226_s2_p2_m3_3", "次数", "cìshù", "jumlah kali / frekuensi")
        )
    ),

    Exercise(
        id = "u226_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah / angka",
        sentenceWithBlank = "数目 (________)",
        targetHanzi = "数目",
        targetPinyin = "shùmù",
        correctAnswer = "shumu",
        keyboardKeys = listOf("s", "h", "u", "m", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "数目"
    ),

    Exercise(
        id = "u226_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jumlah kali / frekuensi",
        sentenceWithBlank = "次数 (________)",
        targetHanzi = "次数",
        targetPinyin = "cìshù",
        correctAnswer = "cishu",
        keyboardKeys = listOf("c", "i", "s", "h", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "次数"
    ),

    Exercise(
        id = "u226_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最 近 半年 我 去 图书馆 的 次数 明显 增加 了",
        targetPinyin = "Zuì jìn bànnián wǒ qù túshūguǎn de cìshù míngxiǎn zēngjiā le",
        targetTranslation = "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
        correctAnswer = "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
        audioToSpeak = "最近半年我去图书馆的次数明显增加了",
        options = listOf(
            "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
            "Seiring tibanya musim semi bunga-bunga mekar di taman.",
            "Belakangan kerja cukup sibuk, saya lama tidak ke gym."
        )
    ),

    Exercise(
        id = "u226_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 玩 益智 游戏 有助于 开发 孩子 的 智力",
        targetPinyin = "Duō wán yìzhì yóuxì yǒuzhùyú kāifā háizi de zhìlì",
        targetTranslation = "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
        correctAnswer = "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
        illustrationRes = 0,
        audioToSpeak = "多玩益智游戏有助于开发孩子的智力",
        options = listOf(
            "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
            "Saat menyeberang jalan wajib perhatikan kendaraan lalu-lalang.",
            "Kedua keluarga tetangga sering saling berkunjung, hubungannya sangat baik.",
            "Hubungan bisnis kedua perusahaan selalu berjalan sangat lancar."
        )
    ),

    Exercise(
        id = "u226_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setengah tahun terakhir frekuensi saya ke perpustakaan meningkat jelas.",
        targetHanzi = "最 近 半年 我 去 图书馆 的 次数 明显 增加 了",
        targetPinyin = "Zuì jìn bànnián wǒ qù túshūguǎn de cìshù míngxiǎn zēngjiā le",
        wordChips = listOf("去:qù", "图书馆:túshūguǎn", "我:wǒ", "明显:míngxiǎn", "近:jìn", "半年:bànnián", "最:Zuì", "了:le", "的:de", "增加:zēngjiā", "次数:cìshù"),
        correctAnswer = "最,近,半年,我,去,图书馆,的,次数,明显,增加,了",
        illustrationRes = 0,
        audioToSpeak = "最近半年我去图书馆的次数明显增加了"
    ),

    Exercise(
        id = "u226_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sering bermain gim edukatif membantu mengembangkan kecerdasan anak.",
        targetHanzi = "多 玩 益智 游戏 有助于 开发 孩子 的 智力",
        targetPinyin = "Duō wán yìzhì yóuxì yǒuzhùyú kāifā háizi de zhìlì",
        wordChips = listOf("开发:kāifā", "孩子:háizi", "多:Duō", "玩:wán", "益智:yìzhì", "智力:zhìlì", "游戏:yóuxì", "的:de", "有助于:yǒuzhùyú"),
        correctAnswer = "多,玩,益智,游戏,有助于,开发,孩子,的,智力",
        audioToSpeak = "多玩益智游戏有助于开发孩子的智力"
    )
)
