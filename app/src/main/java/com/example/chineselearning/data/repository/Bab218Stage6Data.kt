package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage6Part1Exercises = listOf(
    Exercise(
        id = "u218_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教书育人是老师最神圣的职责",
        targetPinyin = "Jiāoshū yùrén shì lǎoshī zuì shénshèng de zhízé",
        targetTranslation = "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
        dialogueSpeakerText = "做错事主动认错是勇敢的表现",
        dialogueSpeakerPinyin = "Zuò cuò shì zhǔdòng rèncuò shì yǒnggǎn de biǎoxiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("职责:zhízé", "神圣:shénshèng", "教书:Jiāoshū", "最:zuì", "的:de", "育人:yùrén", "老师:lǎoshī", "是:shì"),
        correctAnswer = "教书,育人,是,老师,最,神圣,的,职责",
        audioToSpeak = "教书育人是老师最神圣的职责"
    ),
    Exercise(
        id = "u218_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做错事主动认错是勇敢的表现",
        targetPinyin = "Zuò cuò shì zhǔdòng rèncuò shì yǒnggǎn de biǎoxiàn",
        targetTranslation = "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
        dialogueSpeakerText = "教书育人是老师最神圣的职责",
        dialogueSpeakerPinyin = "Jiāoshū yùrén shì lǎoshī zuì shénshèng de zhízé",
        dialogueBlankIsFirst = false,
        wordChips = listOf("错:cuò", "的:de", "做:Zuò", "事:shì", "是:shì", "表现:biǎoxiàn", "勇敢:yǒnggǎn", "认错:rèncuò", "主动:zhǔdòng"),
        correctAnswer = "做,错,事,主动,认错,是,勇敢,的,表现",
        audioToSpeak = "做错事主动认错是勇敢的表现"
    ),
    Exercise(
        id = "u218_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教书育人是老师最神圣的职责",
        targetPinyin = "Jiāoshū yùrén shì lǎoshī zuì shénshèng de zhízé",
        targetTranslation = "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
        sentenceWithBlank = "____ 育人 是 老师 最 神圣 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教书:Jiāoshū", "职责:zhízé", "神圣:shénshèng", "最:zuì"),
        correctAnswer = "教书,职责",
        audioToSpeak = "教书育人是老师最神圣的职责"
    ),
    Exercise(
        id = "u218_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做错事主动认错是勇敢的表现",
        targetPinyin = "Zuò cuò shì zhǔdòng rèncuò shì yǒnggǎn de biǎoxiàn",
        targetTranslation = "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
        sentenceWithBlank = "____ 错 事 主动 认错 是 勇敢 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做:Zuò", "表现:biǎoxiàn", "错:cuò", "的:de"),
        correctAnswer = "做,表现",
        audioToSpeak = "做错事主动认错是勇敢的表现"
    ),
    Exercise(
        id = "u218_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职责",
        targetPinyin = "zhízé",
        targetTranslation = "tugas dan tanggung jawab",
        correctAnswer = "tugas dan tanggung jawab",
        audioToSpeak = "职责",
        pictureOptions = listOf(
            PictureOption("u218_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u218_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u218_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u218_s6_p1_opt1_1", "tugas dan tanggung jawab", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u218_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认错",
        targetPinyin = "rèncuò",
        targetTranslation = "mengakui kesalahan",
        correctAnswer = "mengakui kesalahan",
        audioToSpeak = "认错",
        pictureOptions = listOf(
            PictureOption("u218_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u218_s6_p1_opt2_1", "mengakui kesalahan", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u218_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u218_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u218_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匆忙",
        targetPinyin = "cōngmáng",
        targetTranslation = "terburu-buru / tergesa-gesa",
        correctAnswer = "terburu-buru / tergesa-gesa",
        audioToSpeak = "匆忙",
        pictureOptions = listOf(
            PictureOption("u218_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u218_s6_p1_q3_pc1_opt4", "terburu-buru / tergesa-gesa", "", R.drawable.art_trans_go, true),
            PictureOption("u218_s6_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u218_s6_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u218_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s6_p1_m3_1", "职责", "zhízé", "tugas dan tanggung jawab"),
            MatchPairItem("u218_s6_p1_m3_2", "认错", "rèncuò", "mengakui kesalahan"),
            MatchPairItem("u218_s6_p1_m3_3", "匆忙", "cōngmáng", "terburu-buru / tergesa-gesa")
        )
    ),

    Exercise(
        id = "u218_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tugas dan tanggung jawab",
        sentenceWithBlank = "职责 (________)",
        targetHanzi = "职责",
        targetPinyin = "zhízé",
        correctAnswer = "zhize",
        keyboardKeys = listOf("z", "h", "i", "e", "a", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "职责"
    ),

    Exercise(
        id = "u218_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengakui kesalahan",
        sentenceWithBlank = "认错 (________)",
        targetHanzi = "认错",
        targetPinyin = "rèncuò",
        correctAnswer = "rencuo",
        keyboardKeys = listOf("r", "e", "n", "c", "u", "o", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "认错"
    ),

    Exercise(
        id = "u218_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教书 育人 是 老师 最 神圣 的 职责",
        targetPinyin = "Jiāoshū yùrén shì lǎoshī zuì shénshèng de zhízé",
        targetTranslation = "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
        correctAnswer = "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
        audioToSpeak = "教书育人是老师最神圣的职责",
        options = listOf(
            "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
            "Koperasi setiap musim gugur datang membeli apel segar langsung.",
            "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
            "Kakek suka mengoleksi berbagai perangko antik."
        )
    ),

    Exercise(
        id = "u218_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "做 错 事 主动 认错 是 勇敢 的 表现",
        targetPinyin = "Zuò cuò shì zhǔdòng rèncuò shì yǒnggǎn de biǎoxiàn",
        targetTranslation = "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
        correctAnswer = "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
        illustrationRes = 0,
        audioToSpeak = "做错事主动认错是勇敢的表现",
        options = listOf(
            "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
            "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
            "Pagi hari waktu terlalu mepet, saya lupa membawa payung.",
            "Setiap posisi memiliki tanggung jawab kerja yang jelas."
        )
    ),

    Exercise(
        id = "u218_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
        targetHanzi = "教书 育人 是 老师 最 神圣 的 职责",
        targetPinyin = "Jiāoshū yùrén shì lǎoshī zuì shénshèng de zhízé",
        wordChips = listOf("职责:zhízé", "神圣:shénshèng", "教书:Jiāoshū", "最:zuì", "的:de", "育人:yùrén", "老师:lǎoshī", "是:shì"),
        correctAnswer = "教书,育人,是,老师,最,神圣,的,职责",
        illustrationRes = 0,
        audioToSpeak = "教书育人是老师最神圣的职责"
    ),

    Exercise(
        id = "u218_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
        targetHanzi = "做 错 事 主动 认错 是 勇敢 的 表现",
        targetPinyin = "Zuò cuò shì zhǔdòng rèncuò shì yǒnggǎn de biǎoxiàn",
        wordChips = listOf("错:cuò", "的:de", "做:Zuò", "事:shì", "是:shì", "表现:biǎoxiàn", "勇敢:yǒnggǎn", "认错:rèncuò", "主动:zhǔdòng"),
        correctAnswer = "做,错,事,主动,认错,是,勇敢,的,表现",
        audioToSpeak = "做错事主动认错是勇敢的表现"
    )
)

val bab218Stage6Part2Exercises = listOf(
    Exercise(
        id = "u218_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认错",
        targetPinyin = "rèncuò",
        targetTranslation = "mengakui kesalahan",
        correctAnswer = "mengakui kesalahan",
        audioToSpeak = "认错",
        pictureOptions = listOf(
            PictureOption("u218_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u218_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u218_s6_p2_opt1_1", "mengakui kesalahan", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u218_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u218_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "匆忙",
        targetPinyin = "cōngmáng",
        targetTranslation = "terburu-buru / tergesa-gesa",
        correctAnswer = "terburu-buru / tergesa-gesa",
        audioToSpeak = "匆忙",
        pictureOptions = listOf(
            PictureOption("u218_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u218_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u218_s6_p2_opt2_1", "terburu-buru / tergesa-gesa", "", R.drawable.art_trans_go, true),
            PictureOption("u218_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u218_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "职责",
        targetPinyin = "zhízé",
        targetTranslation = "tugas dan tanggung jawab",
        correctAnswer = "tugas dan tanggung jawab",
        audioToSpeak = "职责",
        pictureOptions = listOf(
            PictureOption("u218_s6_p2_q3_pc1_opt3", "tugas dan tanggung jawab", "", R.drawable.art_work_office, true),
            PictureOption("u218_s6_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u218_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u218_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u218_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s6_p2_m3_1", "职责", "zhízé", "tugas dan tanggung jawab"),
            MatchPairItem("u218_s6_p2_m3_2", "认错", "rèncuò", "mengakui kesalahan"),
            MatchPairItem("u218_s6_p2_m3_3", "匆忙", "cōngmáng", "terburu-buru / tergesa-gesa")
        )
    ),

    Exercise(
        id = "u218_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengakui kesalahan",
        sentenceWithBlank = "认错 (________)",
        targetHanzi = "认错",
        targetPinyin = "rèncuò",
        correctAnswer = "rencuo",
        keyboardKeys = listOf("r", "e", "n", "c", "u", "o", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "认错"
    ),

    Exercise(
        id = "u218_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terburu-buru / tergesa-gesa",
        sentenceWithBlank = "匆忙 (________)",
        targetHanzi = "匆忙",
        targetPinyin = "cōngmáng",
        correctAnswer = "congmang",
        keyboardKeys = listOf("c", "o", "n", "g", "m", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "匆忙"
    ),

    Exercise(
        id = "u218_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 时间 太 匆忙 我 忘 带 伞 了",
        targetPinyin = "Zǎoshang shíjiān tài cōngmáng wǒ wàng dài sǎn le",
        targetTranslation = "Pagi hari waktu terlalu mepet, saya lupa membawa payung.",
        correctAnswer = "Pagi hari waktu terlalu mepet, saya lupa membawa payung.",
        audioToSpeak = "早上时间太匆忙我忘带伞了",
        options = listOf(
            "Pagi hari waktu terlalu mepet, saya lupa membawa payung.",
            "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu.",
            "Kakek suka mengoleksi berbagai perangko antik.",
            "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar."
        )
    ),

    Exercise(
        id = "u218_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 岗位 都 有 明确 的 工作 职责",
        targetPinyin = "Měige gǎngwèi dōu yǒu míngquè de gōngzuò zhízé",
        targetTranslation = "Setiap posisi memiliki tanggung jawab kerja yang jelas.",
        correctAnswer = "Setiap posisi memiliki tanggung jawab kerja yang jelas.",
        illustrationRes = 0,
        audioToSpeak = "每个岗位都有明确的工作职责",
        options = listOf(
            "Setiap posisi memiliki tanggung jawab kerja yang jelas.",
            "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian.",
            "Pagi hari waktu terlalu mepet, saya lupa membawa payung.",
            "Dia berjongkok dan mengelus kepala anak anjing dengan lembut."
        )
    ),

    Exercise(
        id = "u218_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari waktu terlalu mepet, saya lupa membawa payung.",
        targetHanzi = "早上 时间 太 匆忙 我 忘 带 伞 了",
        targetPinyin = "Zǎoshang shíjiān tài cōngmáng wǒ wàng dài sǎn le",
        wordChips = listOf("伞:sǎn", "早上:Zǎoshang", "太:tài", "我:wǒ", "时间:shíjiān", "匆忙:cōngmáng", "忘:wàng", "带:dài", "了:le"),
        correctAnswer = "早上,时间,太,匆忙,我,忘,带,伞,了",
        illustrationRes = 0,
        audioToSpeak = "早上时间太匆忙我忘带伞了"
    ),

    Exercise(
        id = "u218_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap posisi memiliki tanggung jawab kerja yang jelas.",
        targetHanzi = "每个 岗位 都 有 明确 的 工作 职责",
        targetPinyin = "Měige gǎngwèi dōu yǒu míngquè de gōngzuò zhízé",
        wordChips = listOf("都:dōu", "岗位:gǎngwèi", "有:yǒu", "职责:zhízé", "工作:gōngzuò", "的:de", "明确:míngquè", "每个:Měige"),
        correctAnswer = "每个,岗位,都,有,明确,的,工作,职责",
        audioToSpeak = "每个岗位都有明确的工作职责"
    )
)
