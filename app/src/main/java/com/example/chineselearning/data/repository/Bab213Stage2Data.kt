package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage2Part1Exercises = listOf(
    Exercise(
        id = "u213_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "领奖台上运动员自豪地举起奖牌",
        targetPinyin = "Lǐngjiǎngtái shàng yùndòngyuán zìháo de jǔ qǐ jiǎngpái",
        targetTranslation = "Di podium atlet dengan bangga mengangkat medali.",
        dialogueSpeakerText = "这次辩论赛我们班获得了季军",
        dialogueSpeakerPinyin = "Zhè cì biànlùnsài wǒmen bān huòdé le jìjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("举:jǔ", "地:de", "运动员:yùndòngyuán", "自豪:zìháo", "上:shàng", "起:qǐ", "奖牌:jiǎngpái", "领奖台:Lǐngjiǎngtái"),
        correctAnswer = "领奖台,上,运动员,自豪,地,举,起,奖牌",
        audioToSpeak = "领奖台上运动员自豪地举起奖牌"
    ),
    Exercise(
        id = "u213_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次辩论赛我们班获得了季军",
        targetPinyin = "Zhè cì biànlùnsài wǒmen bān huòdé le jìjūn",
        targetTranslation = "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
        dialogueSpeakerText = "领奖台上运动员自豪地举起奖牌",
        dialogueSpeakerPinyin = "Lǐngjiǎngtái shàng yùndòngyuán zìháo de jǔ qǐ jiǎngpái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("获得:huòdé", "次:cì", "辩论赛:biànlùnsài", "我们:wǒmen", "这:Zhè", "季军:jìjūn", "班:bān", "了:le"),
        correctAnswer = "这,次,辩论赛,我们,班,获得,了,季军",
        audioToSpeak = "这次辩论赛我们班获得了季军"
    ),
    Exercise(
        id = "u213_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "领奖台上运动员自豪地举起奖牌",
        targetPinyin = "Lǐngjiǎngtái shàng yùndòngyuán zìháo de jǔ qǐ jiǎngpái",
        targetTranslation = "Di podium atlet dengan bangga mengangkat medali.",
        sentenceWithBlank = "____ 上 运动员 自豪 地 举 起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("领奖台:Lǐngjiǎngtái", "奖牌:jiǎngpái", "举:jǔ", "地:de"),
        correctAnswer = "领奖台,奖牌",
        audioToSpeak = "领奖台上运动员自豪地举起奖牌"
    ),
    Exercise(
        id = "u213_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次辩论赛我们班获得了季军",
        targetPinyin = "Zhè cì biànlùnsài wǒmen bān huòdé le jìjūn",
        targetTranslation = "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
        sentenceWithBlank = "____ 次 辩论赛 我们 班 获得 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "季军:jìjūn", "获得:huòdé", "次:cì"),
        correctAnswer = "这,季军",
        audioToSpeak = "这次辩论赛我们班获得了季军"
    ),
    Exercise(
        id = "u213_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖牌",
        targetPinyin = "jiǎngpái",
        targetTranslation = "medali",
        correctAnswer = "medali",
        audioToSpeak = "奖牌",
        pictureOptions = listOf(
            PictureOption("u213_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s2_p1_opt1_1", "medali", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u213_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u213_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季军",
        targetPinyin = "jìjūn",
        targetTranslation = "juara ketiga",
        correctAnswer = "juara ketiga",
        audioToSpeak = "季军",
        pictureOptions = listOf(
            PictureOption("u213_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u213_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u213_s2_p1_opt2_1", "juara ketiga", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u213_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体操",
        targetPinyin = "tǐcāo",
        targetTranslation = "senam (olahraga)",
        correctAnswer = "senam (olahraga)",
        audioToSpeak = "体操",
        pictureOptions = listOf(
            PictureOption("u213_s2_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u213_s2_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u213_s2_p1_q3_pc1_opt1", "senam (olahraga)", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s2_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u213_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s2_p1_m3_1", "奖牌", "jiǎngpái", "medali"),
            MatchPairItem("u213_s2_p1_m3_2", "季军", "jìjūn", "juara ketiga"),
            MatchPairItem("u213_s2_p1_m3_3", "体操", "tǐcāo", "senam (olahraga)")
        )
    ),

    Exercise(
        id = "u213_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "medali",
        sentenceWithBlank = "奖牌 (________)",
        targetHanzi = "奖牌",
        targetPinyin = "jiǎngpái",
        correctAnswer = "jiangpai",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "p", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "奖牌"
    ),

    Exercise(
        id = "u213_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara ketiga",
        sentenceWithBlank = "季军 (________)",
        targetHanzi = "季军",
        targetPinyin = "jìjūn",
        correctAnswer = "jijun",
        keyboardKeys = listOf("j", "i", "u", "n", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "季军"
    ),

    Exercise(
        id = "u213_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "领奖台 上 运动员 自豪 地 举 起 奖牌",
        targetPinyin = "Lǐngjiǎngtái shàng yùndòngyuán zìháo de jǔ qǐ jiǎngpái",
        targetTranslation = "Di podium atlet dengan bangga mengangkat medali.",
        correctAnswer = "Di podium atlet dengan bangga mengangkat medali.",
        audioToSpeak = "领奖台上运动员自豪地举起奖牌",
        options = listOf(
            "Di podium atlet dengan bangga mengangkat medali.",
            "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
            "Musim panas ini ada banyak turnamen olahraga internasional seru."
        )
    ),

    Exercise(
        id = "u213_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 次 辩论赛 我们 班 获得 了 季军",
        targetPinyin = "Zhè cì biànlùnsài wǒmen bān huòdé le jìjūn",
        targetTranslation = "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
        correctAnswer = "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
        illustrationRes = 0,
        audioToSpeak = "这次辩论赛我们班获得了季军",
        options = listOf(
            "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
            "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga."
        )
    ),

    Exercise(
        id = "u213_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di podium atlet dengan bangga mengangkat medali.",
        targetHanzi = "领奖台 上 运动员 自豪 地 举 起 奖牌",
        targetPinyin = "Lǐngjiǎngtái shàng yùndòngyuán zìháo de jǔ qǐ jiǎngpái",
        wordChips = listOf("举:jǔ", "地:de", "运动员:yùndòngyuán", "自豪:zìháo", "上:shàng", "起:qǐ", "奖牌:jiǎngpái", "领奖台:Lǐngjiǎngtái"),
        correctAnswer = "领奖台,上,运动员,自豪,地,举,起,奖牌",
        illustrationRes = 0,
        audioToSpeak = "领奖台上运动员自豪地举起奖牌"
    ),

    Exercise(
        id = "u213_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada lomba debat kali ini kelas kami meraih juara ketiga.",
        targetHanzi = "这 次 辩论赛 我们 班 获得 了 季军",
        targetPinyin = "Zhè cì biànlùnsài wǒmen bān huòdé le jìjūn",
        wordChips = listOf("获得:huòdé", "次:cì", "辩论赛:biànlùnsài", "我们:wǒmen", "这:Zhè", "季军:jìjūn", "班:bān", "了:le"),
        correctAnswer = "这,次,辩论赛,我们,班,获得,了,季军",
        audioToSpeak = "这次辩论赛我们班获得了季军"
    )
)

val bab213Stage2Part2Exercises = listOf(
    Exercise(
        id = "u213_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "季军",
        targetPinyin = "jìjūn",
        targetTranslation = "juara ketiga",
        correctAnswer = "juara ketiga",
        audioToSpeak = "季军",
        pictureOptions = listOf(
            PictureOption("u213_s2_p2_opt1_1", "juara ketiga", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u213_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u213_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体操",
        targetPinyin = "tǐcāo",
        targetTranslation = "senam (olahraga)",
        correctAnswer = "senam (olahraga)",
        audioToSpeak = "体操",
        pictureOptions = listOf(
            PictureOption("u213_s2_p2_opt2_1", "senam (olahraga)", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u213_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u213_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u213_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖牌",
        targetPinyin = "jiǎngpái",
        targetTranslation = "medali",
        correctAnswer = "medali",
        audioToSpeak = "奖牌",
        pictureOptions = listOf(
            PictureOption("u213_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s2_p2_q3_pc1_opt1", "medali", "", R.drawable.art_eval_trophy, true),
            PictureOption("u213_s2_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u213_s2_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u213_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s2_p2_m3_1", "奖牌", "jiǎngpái", "medali"),
            MatchPairItem("u213_s2_p2_m3_2", "季军", "jìjūn", "juara ketiga"),
            MatchPairItem("u213_s2_p2_m3_3", "体操", "tǐcāo", "senam (olahraga)")
        )
    ),

    Exercise(
        id = "u213_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara ketiga",
        sentenceWithBlank = "季军 (________)",
        targetHanzi = "季军",
        targetPinyin = "jìjūn",
        correctAnswer = "jijun",
        keyboardKeys = listOf("j", "i", "u", "n", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "季军"
    ),

    Exercise(
        id = "u213_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "senam (olahraga)",
        sentenceWithBlank = "体操 (________)",
        targetHanzi = "体操",
        targetPinyin = "tǐcāo",
        correctAnswer = "ticao",
        keyboardKeys = listOf("t", "i", "c", "a", "o", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "体操"
    ),

    Exercise(
        id = "u213_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹 从 五 岁 开始 就 练习 艺术 体操",
        targetPinyin = "Mèimei cóng wǔ suì kāishǐ jiù liànxí yìshù tǐcāo",
        targetTranslation = "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
        correctAnswer = "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
        audioToSpeak = "妹妹从五岁开始就练习艺术体操",
        options = listOf(
            "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
            "Musim panas ini ada banyak turnamen olahraga internasional seru.",
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional."
        )
    ),

    Exercise(
        id = "u213_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "跑 完 马拉松 冲过 终点 就 能 领到 纪念 奖牌",
        targetPinyin = "Pǎo wán mǎlāsōng chōngguò zhōngdiǎn jiù néng lǐngdào jìniàn jiǎngpái",
        targetTranslation = "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
        correctAnswer = "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
        illustrationRes = 0,
        audioToSpeak = "跑完马拉松冲过终点就能领到纪念奖牌",
        options = listOf(
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
            "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
            "Pelatih menyesuaikan strategi pertandingan saat jeda babak."
        )
    ),

    Exercise(
        id = "u213_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik perempuan mulai berlatih senam ritmik sejak usia lima tahun.",
        targetHanzi = "妹妹 从 五 岁 开始 就 练习 艺术 体操",
        targetPinyin = "Mèimei cóng wǔ suì kāishǐ jiù liànxí yìshù tǐcāo",
        wordChips = listOf("开始:kāishǐ", "练习:liànxí", "从:cóng", "岁:suì", "就:jiù", "五:wǔ", "体操:tǐcāo", "艺术:yìshù", "妹妹:Mèimei"),
        correctAnswer = "妹妹,从,五,岁,开始,就,练习,艺术,体操",
        illustrationRes = 0,
        audioToSpeak = "妹妹从五岁开始就练习艺术体操"
    ),

    Exercise(
        id = "u213_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
        targetHanzi = "跑 完 马拉松 冲过 终点 就 能 领到 纪念 奖牌",
        targetPinyin = "Pǎo wán mǎlāsōng chōngguò zhōngdiǎn jiù néng lǐngdào jìniàn jiǎngpái",
        wordChips = listOf("完:wán", "冲过:chōngguò", "跑:Pǎo", "终点:zhōngdiǎn", "能:néng", "马拉松:mǎlāsōng", "奖牌:jiǎngpái", "就:jiù", "领到:lǐngdào", "纪念:jìniàn"),
        correctAnswer = "跑,完,马拉松,冲过,终点,就,能,领到,纪念,奖牌",
        audioToSpeak = "跑完马拉松冲过终点就能领到纪念奖牌"
    )
)
