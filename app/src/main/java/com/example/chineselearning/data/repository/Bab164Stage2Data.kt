package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage2Part1Exercises = listOf(
    Exercise(
        id = "u164_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新计划开始实施。",
        targetPinyin = "Xīn jìhuà kāishǐ shíshī.",
        targetTranslation = "Rencana baru mulai dilaksanakan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开始:kāishǐ", "新:Xīn", "实施。:shíshī.", "计划:jìhuà"),
        correctAnswer = "新,计划,开始,实施。",
        audioToSpeak = "新计划开始实施。"
    ),
    Exercise(
        id = "u164_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们认真执行任务。",
        targetPinyin = "Wǒmen rènzhēn zhíxíng rènwu.",
        targetTranslation = "Kami menjalankan tugas dengan sungguh-sungguh.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "执行:zhíxíng", "任务。:rènwu.", "认真:rènzhēn"),
        correctAnswer = "我们,认真,执行,任务。",
        audioToSpeak = "我们认真执行任务。"
    ),
    Exercise(
        id = "u164_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新计划开始实施。",
        targetPinyin = "Xīn jìhuà kāishǐ shíshī.",
        targetTranslation = "Rencana baru mulai dilaksanakan.",
        sentenceWithBlank = "____ 计划 开始 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "实施。:shíshī.", "开始:kāishǐ", "计划:jìhuà"),
        correctAnswer = "新,实施。",
        audioToSpeak = "新计划开始实施。"
    ),
    Exercise(
        id = "u164_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们认真执行任务。",
        targetPinyin = "Wǒmen rènzhēn zhíxíng rènwu.",
        targetTranslation = "Kami menjalankan tugas dengan sungguh-sungguh.",
        sentenceWithBlank = "____ 认真 执行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "任务。:rènwu.", "执行:zhíxíng", "认真:rènzhēn"),
        correctAnswer = "我们,任务。",
        audioToSpeak = "我们认真执行任务。"
    ),
    Exercise(
        id = "u164_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实施",
        targetPinyin = "shíshī",
        targetTranslation = "Melaksanakan / menerapkan",
        correctAnswer = "Melaksanakan / menerapkan",
        audioToSpeak = "实施",
        pictureOptions = listOf(
            PictureOption("u164_s2_p1_opt1_1", "Melaksanakan / menerapkan", "", R.drawable.art_person_murid, true),
            PictureOption("u164_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u164_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u164_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u164_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实行",
        targetPinyin = "shíxíng",
        targetTranslation = "Memberlakukan",
        correctAnswer = "Memberlakukan",
        audioToSpeak = "实行",
        pictureOptions = listOf(
            PictureOption("u164_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u164_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u164_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u164_s2_p1_opt2_1", "Memberlakukan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u164_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "执行",
        targetPinyin = "zhíxíng",
        targetTranslation = "Mengeksekusi / menjalankan",
        correctAnswer = "Mengeksekusi / menjalankan",
        audioToSpeak = "执行",
        pictureOptions = listOf(
            PictureOption("u164_s2_p1_q3_pc1_opt1", "Mengeksekusi / menjalankan", "", R.drawable.art_trans_go, true),
            PictureOption("u164_s2_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u164_s2_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u164_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s2_p1_m3_1", "实施", "shíshī", "Melaksanakan / menerapkan"),
            MatchPairItem("u164_s2_p1_m3_2", "实行", "shíxíng", "Memberlakukan"),
            MatchPairItem("u164_s2_p1_m3_3", "执行", "zhíxíng", "Mengeksekusi / menjalankan")
        )
    ),

    Exercise(
        id = "u164_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Melaksanakan / menerapkan",
        sentenceWithBlank = "实施 (________)",
        targetHanzi = "实施",
        targetPinyin = "shíshī",
        correctAnswer = "shishi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "实施"
    ),

    Exercise(
        id = "u164_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberlakukan",
        sentenceWithBlank = "实行 (________)",
        targetHanzi = "实行",
        targetPinyin = "shíxíng",
        correctAnswer = "shixing",
        keyboardKeys = listOf("s", "h", "i", "x", "n", "g", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "实行"
    ),

    Exercise(
        id = "u164_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 计划 开始 实施。",
        targetPinyin = "Xīn jìhuà kāishǐ shíshī.",
        targetTranslation = "Rencana baru mulai dilaksanakan.",
        correctAnswer = "Rencana baru mulai dilaksanakan.",
        audioToSpeak = "新计划开始实施。",
        options = listOf(
            "Rencana baru mulai dilaksanakan.",
            "Sekolah mulai memberlakukan aturan baru bulan depan.",
            "Semua orang harus melaksanakan sesuai rencana.",
            "Saya sudah mewujudkan impian."
        )
    ),

    Exercise(
        id = "u164_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 认真 执行 任务。",
        targetPinyin = "Wǒmen rènzhēn zhíxíng rènwu.",
        targetTranslation = "Kami menjalankan tugas dengan sungguh-sungguh.",
        correctAnswer = "Kami menjalankan tugas dengan sungguh-sungguh.",
        illustrationRes = 0,
        audioToSpeak = "我们认真执行任务。",
        options = listOf(
            "Kami menjalankan tugas dengan sungguh-sungguh.",
            "Kami telah mencapai kesepakatan.",
            "Pemikiran ini sangat realistis.",
            "Asal berusaha pasti bisa mewujudkan target."
        )
    ),

    Exercise(
        id = "u164_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rencana baru mulai dilaksanakan.",
        targetHanzi = "新 计划 开始 实施。",
        targetPinyin = "Xīn jìhuà kāishǐ shíshī.",
        wordChips = listOf("开始:kāishǐ", "新:Xīn", "实施。:shíshī.", "计划:jìhuà"),
        correctAnswer = "新,计划,开始,实施。",
        illustrationRes = 0,
        audioToSpeak = "新计划开始实施。"
    ),

    Exercise(
        id = "u164_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menjalankan tugas dengan sungguh-sungguh.",
        targetHanzi = "我们 认真 执行 任务。",
        targetPinyin = "Wǒmen rènzhēn zhíxíng rènwu.",
        wordChips = listOf("我们:Wǒmen", "执行:zhíxíng", "任务。:rènwu.", "认真:rènzhēn"),
        correctAnswer = "我们,认真,执行,任务。",
        audioToSpeak = "我们认真执行任务。"
    )
)

val bab164Stage2Part2Exercises = listOf(
    Exercise(
        id = "u164_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实行",
        targetPinyin = "shíxíng",
        targetTranslation = "Memberlakukan",
        correctAnswer = "Memberlakukan",
        audioToSpeak = "实行",
        pictureOptions = listOf(
            PictureOption("u164_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u164_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u164_s2_p2_opt1_1", "Memberlakukan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u164_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u164_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "执行",
        targetPinyin = "zhíxíng",
        targetTranslation = "Mengeksekusi / menjalankan",
        correctAnswer = "Mengeksekusi / menjalankan",
        audioToSpeak = "执行",
        pictureOptions = listOf(
            PictureOption("u164_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u164_s2_p2_opt2_1", "Mengeksekusi / menjalankan", "", R.drawable.art_trans_go, true),
            PictureOption("u164_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u164_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u164_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实施",
        targetPinyin = "shíshī",
        targetTranslation = "Melaksanakan / menerapkan",
        correctAnswer = "Melaksanakan / menerapkan",
        audioToSpeak = "实施",
        pictureOptions = listOf(
            PictureOption("u164_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u164_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u164_s2_p2_q3_pc1_opt2", "Melaksanakan / menerapkan", "", R.drawable.art_person_murid, true),
            PictureOption("u164_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u164_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s2_p2_m3_1", "实施", "shíshī", "Melaksanakan / menerapkan"),
            MatchPairItem("u164_s2_p2_m3_2", "实行", "shíxíng", "Memberlakukan"),
            MatchPairItem("u164_s2_p2_m3_3", "执行", "zhíxíng", "Mengeksekusi / menjalankan")
        )
    ),

    Exercise(
        id = "u164_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memberlakukan",
        sentenceWithBlank = "实行 (________)",
        targetHanzi = "实行",
        targetPinyin = "shíxíng",
        correctAnswer = "shixing",
        keyboardKeys = listOf("s", "h", "i", "x", "n", "g", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "实行"
    ),

    Exercise(
        id = "u164_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengeksekusi / menjalankan",
        sentenceWithBlank = "执行 (________)",
        targetHanzi = "执行",
        targetPinyin = "zhíxíng",
        correctAnswer = "zhixing",
        keyboardKeys = listOf("z", "h", "i", "x", "n", "g", "a", "e", "o", "u", "s", "t"),
        audioToSpeak = "执行"
    ),

    Exercise(
        id = "u164_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 下个月 开始 实行 新 规定。",
        targetPinyin = "Xuéxiào xiàgèyuè kāishǐ shíxíng xīn guīdìng.",
        targetTranslation = "Sekolah mulai memberlakukan aturan baru bulan depan.",
        correctAnswer = "Sekolah mulai memberlakukan aturan baru bulan depan.",
        audioToSpeak = "学校下个月开始实行新规定。",
        options = listOf(
            "Sekolah mulai memberlakukan aturan baru bulan depan.",
            "Semua orang harus melaksanakan sesuai rencana.",
            "Saya sudah mewujudkan impian.",
            "Kami telah mencapai kesepakatan."
        )
    ),

    Exercise(
        id = "u164_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 必须 按 计划 执行。",
        targetPinyin = "Dàjiā bìxū àn jìhuà zhíxíng.",
        targetTranslation = "Semua orang harus melaksanakan sesuai rencana.",
        correctAnswer = "Semua orang harus melaksanakan sesuai rencana.",
        illustrationRes = 0,
        audioToSpeak = "大家必须按计划执行。",
        options = listOf(
            "Semua orang harus melaksanakan sesuai rencana.",
            "Pemikiran ini sangat realistis.",
            "Asal berusaha pasti bisa mewujudkan target.",
            "Kemajuanmu sangat besar."
        )
    ),

    Exercise(
        id = "u164_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah mulai memberlakukan aturan baru bulan depan.",
        targetHanzi = "学校 下个月 开始 实行 新 规定。",
        targetPinyin = "Xuéxiào xiàgèyuè kāishǐ shíxíng xīn guīdìng.",
        wordChips = listOf("实行:shíxíng", "开始:kāishǐ", "下个月:xiàgèyuè", "规定。:guīdìng.", "新:xīn", "学校:Xuéxiào"),
        correctAnswer = "学校,下个月,开始,实行,新,规定。",
        illustrationRes = 0,
        audioToSpeak = "学校下个月开始实行新规定。"
    ),

    Exercise(
        id = "u164_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang harus melaksanakan sesuai rencana.",
        targetHanzi = "大家 必须 按 计划 执行。",
        targetPinyin = "Dàjiā bìxū àn jìhuà zhíxíng.",
        wordChips = listOf("大家:Dàjiā", "必须:bìxū", "执行。:zhíxíng.", "按:àn", "计划:jìhuà"),
        correctAnswer = "大家,必须,按,计划,执行。",
        audioToSpeak = "大家必须按计划执行。"
    )
)
