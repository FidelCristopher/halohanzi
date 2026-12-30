package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab227Stage2Part1Exercises = listOf(
    Exercise(
        id = "u227_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "做事情时保持专注效率会高很多",
        targetPinyin = "Zuò shìqing shí bǎochí zhuānzhù xiàolǜ huì gāo hěnduō",
        targetTranslation = "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
        dialogueSpeakerText = "教授带领我们一起研究这个环保课题",
        dialogueSpeakerPinyin = "Jiàoshòu dàilǐng wǒmen yìqǐ yánjiū zhège huánbǎo kètí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时:shí", "效率:xiàolǜ", "做:Zuò", "高:gāo", "事情:shìqing", "很多:hěnduō", "专注:zhuānzhù", "会:huì", "保持:bǎochí"),
        correctAnswer = "做,事情,时,保持,专注,效率,会,高,很多",
        audioToSpeak = "做事情时保持专注效率会高很多"
    ),
    Exercise(
        id = "u227_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教授带领我们一起研究这个环保课题",
        targetPinyin = "Jiàoshòu dàilǐng wǒmen yìqǐ yánjiū zhège huánbǎo kètí",
        targetTranslation = "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
        dialogueSpeakerText = "做事情时保持专注效率会高很多",
        dialogueSpeakerPinyin = "Zuò shìqing shí bǎochí zhuānzhù xiàolǜ huì gāo hěnduō",
        dialogueBlankIsFirst = false,
        wordChips = listOf("带领:dàilǐng", "我们:wǒmen", "课题:kètí", "研究:yánjiū", "一起:yìqǐ", "这个:zhège", "教授:Jiàoshòu", "环保:huánbǎo"),
        correctAnswer = "教授,带领,我们,一起,研究,这个,环保,课题",
        audioToSpeak = "教授带领我们一起研究这个环保课题"
    ),
    Exercise(
        id = "u227_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "做事情时保持专注效率会高很多",
        targetPinyin = "Zuò shìqing shí bǎochí zhuānzhù xiàolǜ huì gāo hěnduō",
        targetTranslation = "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
        sentenceWithBlank = "____ 事情 时 保持 专注 效率 会 高 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("做:Zuò", "很多:hěnduō", "时:shí", "效率:xiàolǜ"),
        correctAnswer = "做,很多",
        audioToSpeak = "做事情时保持专注效率会高很多"
    ),
    Exercise(
        id = "u227_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教授带领我们一起研究这个环保课题",
        targetPinyin = "Jiàoshòu dàilǐng wǒmen yìqǐ yánjiū zhège huánbǎo kètí",
        targetTranslation = "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
        sentenceWithBlank = "____ 带领 我们 一起 研究 这个 环保 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教授:Jiàoshòu", "课题:kètí", "带领:dàilǐng", "我们:wǒmen"),
        correctAnswer = "教授,课题",
        audioToSpeak = "教授带领我们一起研究这个环保课题"
    ),
    Exercise(
        id = "u227_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专注",
        targetPinyin = "zhuānzhù",
        targetTranslation = "fokus penuh / berkonsentrasi",
        correctAnswer = "fokus penuh / berkonsentrasi",
        audioToSpeak = "专注",
        pictureOptions = listOf(
            PictureOption("u227_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u227_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u227_s2_p1_opt1_1", "fokus penuh / berkonsentrasi", "", R.drawable.art_edu_study, true),
            PictureOption("u227_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u227_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课题",
        targetPinyin = "kètí",
        targetTranslation = "topik penelitian",
        correctAnswer = "topik penelitian",
        audioToSpeak = "课题",
        pictureOptions = listOf(
            PictureOption("u227_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u227_s2_p1_opt2_1", "topik penelitian", "", R.drawable.art_edu_study, true),
            PictureOption("u227_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u227_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u227_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专题",
        targetPinyin = "zhuāntí",
        targetTranslation = "topik khusus / tema spesifik",
        correctAnswer = "topik khusus / tema spesifik",
        audioToSpeak = "专题",
        pictureOptions = listOf(
            PictureOption("u227_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u227_s2_p1_q3_pc1_opt3", "topik khusus / tema spesifik", "", R.drawable.art_edu_study, true),
            PictureOption("u227_s2_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u227_s2_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u227_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s2_p1_m3_1", "专注", "zhuānzhù", "fokus penuh / berkonsentrasi"),
            MatchPairItem("u227_s2_p1_m3_2", "课题", "kètí", "topik penelitian"),
            MatchPairItem("u227_s2_p1_m3_3", "专题", "zhuāntí", "topik khusus / tema spesifik")
        )
    ),

    Exercise(
        id = "u227_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fokus penuh / berkonsentrasi",
        sentenceWithBlank = "专注 (________)",
        targetHanzi = "专注",
        targetPinyin = "zhuānzhù",
        correctAnswer = "zhuanzhu",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "专注"
    ),

    Exercise(
        id = "u227_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topik penelitian",
        sentenceWithBlank = "课题 (________)",
        targetHanzi = "课题",
        targetPinyin = "kètí",
        correctAnswer = "keti",
        keyboardKeys = listOf("k", "e", "t", "i", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "课题"
    ),

    Exercise(
        id = "u227_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 事情 时 保持 专注 效率 会 高 很多",
        targetPinyin = "Zuò shìqing shí bǎochí zhuānzhù xiàolǜ huì gāo hěnduō",
        targetTranslation = "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
        correctAnswer = "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
        audioToSpeak = "做事情时保持专注效率会高很多",
        options = listOf(
            "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
            "Stasiun TV malam ini menayangkan program khusus antariksa.",
            "Dia fokus bermain piano tenggelam dalam musik.",
            "Earphone model terbaru merek ini kualitas suaranya sangat mantap."
        )
    ),

    Exercise(
        id = "u227_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教授 带领 我们 一起 研究 这个 环保 课题",
        targetPinyin = "Jiàoshòu dàilǐng wǒmen yìqǐ yánjiū zhège huánbǎo kètí",
        targetTranslation = "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
        correctAnswer = "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
        illustrationRes = 0,
        audioToSpeak = "教授带领我们一起研究这个环保课题",
        options = listOf(
            "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
            "Ide iklanmu sangat segar dan langsung menarik perhatian.",
            "Semester baru dimulai, semua menyambut titik awal yang baru.",
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru."
        )
    ),

    Exercise(
        id = "u227_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjaga fokus saat bekerja membuat efisiensi jauh lebih tinggi.",
        targetHanzi = "做 事情 时 保持 专注 效率 会 高 很多",
        targetPinyin = "Zuò shìqing shí bǎochí zhuānzhù xiàolǜ huì gāo hěnduō",
        wordChips = listOf("时:shí", "效率:xiàolǜ", "做:Zuò", "高:gāo", "事情:shìqing", "很多:hěnduō", "专注:zhuānzhù", "会:huì", "保持:bǎochí"),
        correctAnswer = "做,事情,时,保持,专注,效率,会,高,很多",
        illustrationRes = 0,
        audioToSpeak = "做事情时保持专注效率会高很多"
    ),

    Exercise(
        id = "u227_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor memimpin kami meneliti topik lingkungan ini bersama.",
        targetHanzi = "教授 带领 我们 一起 研究 这个 环保 课题",
        targetPinyin = "Jiàoshòu dàilǐng wǒmen yìqǐ yánjiū zhège huánbǎo kètí",
        wordChips = listOf("带领:dàilǐng", "我们:wǒmen", "课题:kètí", "研究:yánjiū", "一起:yìqǐ", "这个:zhège", "教授:Jiàoshòu", "环保:huánbǎo"),
        correctAnswer = "教授,带领,我们,一起,研究,这个,环保,课题",
        audioToSpeak = "教授带领我们一起研究这个环保课题"
    )
)

val bab227Stage2Part2Exercises = listOf(
    Exercise(
        id = "u227_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课题",
        targetPinyin = "kètí",
        targetTranslation = "topik penelitian",
        correctAnswer = "topik penelitian",
        audioToSpeak = "课题",
        pictureOptions = listOf(
            PictureOption("u227_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u227_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u227_s2_p2_opt1_1", "topik penelitian", "", R.drawable.art_edu_study, true),
            PictureOption("u227_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u227_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专题",
        targetPinyin = "zhuāntí",
        targetTranslation = "topik khusus / tema spesifik",
        correctAnswer = "topik khusus / tema spesifik",
        audioToSpeak = "专题",
        pictureOptions = listOf(
            PictureOption("u227_s2_p2_opt2_1", "topik khusus / tema spesifik", "", R.drawable.art_edu_study, true),
            PictureOption("u227_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u227_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u227_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u227_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "专注",
        targetPinyin = "zhuānzhù",
        targetTranslation = "fokus penuh / berkonsentrasi",
        correctAnswer = "fokus penuh / berkonsentrasi",
        audioToSpeak = "专注",
        pictureOptions = listOf(
            PictureOption("u227_s2_p2_q3_pc1_opt3", "fokus penuh / berkonsentrasi", "", R.drawable.art_edu_study, true),
            PictureOption("u227_s2_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u227_s2_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u227_s2_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u227_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u227_s2_p2_m3_1", "专注", "zhuānzhù", "fokus penuh / berkonsentrasi"),
            MatchPairItem("u227_s2_p2_m3_2", "课题", "kètí", "topik penelitian"),
            MatchPairItem("u227_s2_p2_m3_3", "专题", "zhuāntí", "topik khusus / tema spesifik")
        )
    ),

    Exercise(
        id = "u227_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topik penelitian",
        sentenceWithBlank = "课题 (________)",
        targetHanzi = "课题",
        targetPinyin = "kètí",
        correctAnswer = "keti",
        keyboardKeys = listOf("k", "e", "t", "i", "a", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "课题"
    ),

    Exercise(
        id = "u227_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "topik khusus / tema spesifik",
        sentenceWithBlank = "专题 (________)",
        targetHanzi = "专题",
        targetPinyin = "zhuāntí",
        correctAnswer = "zhuanti",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "t", "i", "e", "o", "g", "s", "l"),
        audioToSpeak = "专题"
    ),

    Exercise(
        id = "u227_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电视台 今晚 会 播出 一 期 航天 专题 节目",
        targetPinyin = "Diànshìtái jīnwǎn huì bōchū yì qī hángtiān zhuāntí jiémù",
        targetTranslation = "Stasiun TV malam ini menayangkan program khusus antariksa.",
        correctAnswer = "Stasiun TV malam ini menayangkan program khusus antariksa.",
        audioToSpeak = "电视台今晚会播出一期航天专题节目",
        options = listOf(
            "Stasiun TV malam ini menayangkan program khusus antariksa.",
            "Dia fokus bermain piano tenggelam dalam musik.",
            "Earphone model terbaru merek ini kualitas suaranya sangat mantap.",
            "Ide iklanmu sangat segar dan langsung menarik perhatian."
        )
    ),

    Exercise(
        id = "u227_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 专注 地 弹 着 钢琴 沉浸 在 音乐 中",
        targetPinyin = "Tā zhuānzhù de tán zhe gāngqín chénjìn zài yīnyuè zhōng",
        targetTranslation = "Dia fokus bermain piano tenggelam dalam musik.",
        correctAnswer = "Dia fokus bermain piano tenggelam dalam musik.",
        illustrationRes = 0,
        audioToSpeak = "她专注地弹着钢琴沉浸在音乐中",
        options = listOf(
            "Dia fokus bermain piano tenggelam dalam musik.",
            "Semester baru dimulai, semua menyambut titik awal yang baru.",
            "Sepeda yang baru dibeli dilap hingga mengilap seperti baru.",
            "Jam pintar kelas atas ini mendukung berbagai mode olahraga."
        )
    ),

    Exercise(
        id = "u227_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Stasiun TV malam ini menayangkan program khusus antariksa.",
        targetHanzi = "电视台 今晚 会 播出 一 期 航天 专题 节目",
        targetPinyin = "Diànshìtái jīnwǎn huì bōchū yì qī hángtiān zhuāntí jiémù",
        wordChips = listOf("一:yì", "航天:hángtiān", "专题:zhuāntí", "会:huì", "节目:jiémù", "今晚:jīnwǎn", "播出:bōchū", "期:qī", "电视台:Diànshìtái"),
        correctAnswer = "电视台,今晚,会,播出,一,期,航天,专题,节目",
        illustrationRes = 0,
        audioToSpeak = "电视台今晚会播出一期航天专题节目"
    ),

    Exercise(
        id = "u227_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia fokus bermain piano tenggelam dalam musik.",
        targetHanzi = "她 专注 地 弹 着 钢琴 沉浸 在 音乐 中",
        targetPinyin = "Tā zhuānzhù de tán zhe gāngqín chénjìn zài yīnyuè zhōng",
        wordChips = listOf("专注:zhuānzhù", "音乐:yīnyuè", "弹:tán", "中:zhōng", "钢琴:gāngqín", "着:zhe", "沉浸:chénjìn", "地:de", "在:zài", "她:Tā"),
        correctAnswer = "她,专注,地,弹,着,钢琴,沉浸,在,音乐,中",
        audioToSpeak = "她专注地弹着钢琴沉浸在音乐中"
    )
)
