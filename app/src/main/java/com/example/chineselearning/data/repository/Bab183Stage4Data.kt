package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage4Part1Exercises = listOf(
    Exercise(
        id = "u183_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师分配了任务。",
        targetPinyin = "Lǎoshī fēnpèi le rènwu.",
        targetTranslation = "Guru membagi tugas.",
        dialogueSpeakerText = "计划正在顺利推进。",
        dialogueSpeakerPinyin = "Jìhuà zhèngzài shùnlì tuījìn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "分配:fēnpèi", "老师:Lǎoshī", "任务。:rènwu."),
        correctAnswer = "老师,分配,了,任务。",
        audioToSpeak = "老师分配了任务。"
    ),
    Exercise(
        id = "u183_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "计划正在顺利推进。",
        targetPinyin = "Jìhuà zhèngzài shùnlì tuījìn.",
        targetTranslation = "Rencana sedang berjalan maju dengan lancar.",
        dialogueSpeakerText = "老师分配了任务。",
        dialogueSpeakerPinyin = "Lǎoshī fēnpèi le rènwu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "推进。:tuījìn.", "计划:Jìhuà", "顺利:shùnlì"),
        correctAnswer = "计划,正在,顺利,推进。",
        audioToSpeak = "计划正在顺利推进。"
    ),
    Exercise(
        id = "u183_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师分配了任务。",
        targetPinyin = "Lǎoshī fēnpèi le rènwu.",
        targetTranslation = "Guru membagi tugas.",
        sentenceWithBlank = "____ 分配 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "任务。:rènwu.", "了:le", "分配:fēnpèi"),
        correctAnswer = "老师,任务。",
        audioToSpeak = "老师分配了任务。"
    ),
    Exercise(
        id = "u183_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "计划正在顺利推进。",
        targetPinyin = "Jìhuà zhèngzài shùnlì tuījìn.",
        targetTranslation = "Rencana sedang berjalan maju dengan lancar.",
        sentenceWithBlank = "____ 正在 顺利 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("计划:Jìhuà", "推进。:tuījìn.", "正在:zhèngzài", "顺利:shùnlì"),
        correctAnswer = "计划,推进。",
        audioToSpeak = "计划正在顺利推进。"
    ),
    Exercise(
        id = "u183_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推动",
        targetPinyin = "tuīdòng",
        targetTranslation = "mendorong, memajukan",
        correctAnswer = "mendorong, memajukan",
        audioToSpeak = "推动",
        pictureOptions = listOf(
            PictureOption("u183_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u183_s4_p1_opt1_1", "mendorong, memajukan", "", R.drawable.art_trans_go, true),
            PictureOption("u183_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u183_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推进",
        targetPinyin = "tuījìn",
        targetTranslation = "memajukan, mendorong maju",
        correctAnswer = "memajukan, mendorong maju",
        audioToSpeak = "推进",
        pictureOptions = listOf(
            PictureOption("u183_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u183_s4_p1_opt2_1", "memajukan, mendorong maju", "", R.drawable.art_trans_go, true),
            PictureOption("u183_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u183_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u183_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分配",
        targetPinyin = "fēnpèi",
        targetTranslation = "membagi, mendistribusikan",
        correctAnswer = "membagi, mendistribusikan",
        audioToSpeak = "分配",
        pictureOptions = listOf(
            PictureOption("u183_s4_p1_q3_pc1_opt1", "membagi, mendistribusikan", "", R.drawable.art_time_clock, true),
            PictureOption("u183_s4_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s4_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u183_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s4_p1_m3_1", "推动", "tuīdòng", "mendorong, memajukan"),
            MatchPairItem("u183_s4_p1_m3_2", "推进", "tuījìn", "memajukan, mendorong maju"),
            MatchPairItem("u183_s4_p1_m3_3", "分配", "fēnpèi", "membagi, mendistribusikan")
        )
    ),

    Exercise(
        id = "u183_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong, memajukan",
        sentenceWithBlank = "推动 (________)",
        targetHanzi = "推动",
        targetPinyin = "tuīdòng",
        correctAnswer = "tuidong",
        keyboardKeys = listOf("t", "u", "i", "d", "o", "n", "g", "a", "e", "h", "s", "l"),
        audioToSpeak = "推动"
    ),

    Exercise(
        id = "u183_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memajukan, mendorong maju",
        sentenceWithBlank = "推进 (________)",
        targetHanzi = "推进",
        targetPinyin = "tuījìn",
        correctAnswer = "tuijin",
        keyboardKeys = listOf("t", "u", "i", "j", "n", "a", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "推进"
    ),

    Exercise(
        id = "u183_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 分配 了 任务。",
        targetPinyin = "Lǎoshī fēnpèi le rènwu.",
        targetTranslation = "Guru membagi tugas.",
        correctAnswer = "Guru membagi tugas.",
        audioToSpeak = "老师分配了任务。",
        options = listOf(
            "Guru membagi tugas.",
            "Semua orang bersama-sama mulai memasak.",
            "Ia bekerja terus-menerus selama lima jam.",
            "Beberapa hari ini hujan berturut-turut sangat dingin."
        )
    ),

    Exercise(
        id = "u183_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "计划 正在 顺利 推进。",
        targetPinyin = "Jìhuà zhèngzài shùnlì tuījìn.",
        targetTranslation = "Rencana sedang berjalan maju dengan lancar.",
        correctAnswer = "Rencana sedang berjalan maju dengan lancar.",
        illustrationRes = 0,
        audioToSpeak = "计划正在顺利推进。",
        options = listOf(
            "Rencana sedang berjalan maju dengan lancar.",
            "Kita harus membagi waktu belajar secara wajar.",
            "Silakan pasang sabuk pengaman dengan baik.",
            "Waktunya perlu disesuaikan sebentar."
        )
    ),

    Exercise(
        id = "u183_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru membagi tugas.",
        targetHanzi = "老师 分配 了 任务。",
        targetPinyin = "Lǎoshī fēnpèi le rènwu.",
        wordChips = listOf("了:le", "分配:fēnpèi", "老师:Lǎoshī", "任务。:rènwu."),
        correctAnswer = "老师,分配,了,任务。",
        illustrationRes = 0,
        audioToSpeak = "老师分配了任务。"
    ),

    Exercise(
        id = "u183_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana sedang berjalan maju dengan lancar.",
        targetHanzi = "计划 正在 顺利 推进。",
        targetPinyin = "Jìhuà zhèngzài shùnlì tuījìn.",
        wordChips = listOf("正在:zhèngzài", "推进。:tuījìn.", "计划:Jìhuà", "顺利:shùnlì"),
        correctAnswer = "计划,正在,顺利,推进。",
        audioToSpeak = "计划正在顺利推进。"
    )
)

val bab183Stage4Part2Exercises = listOf(
    Exercise(
        id = "u183_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推进",
        targetPinyin = "tuījìn",
        targetTranslation = "memajukan, mendorong maju",
        correctAnswer = "memajukan, mendorong maju",
        audioToSpeak = "推进",
        pictureOptions = listOf(
            PictureOption("u183_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s4_p2_opt1_1", "memajukan, mendorong maju", "", R.drawable.art_trans_go, true),
            PictureOption("u183_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u183_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分配",
        targetPinyin = "fēnpèi",
        targetTranslation = "membagi, mendistribusikan",
        correctAnswer = "membagi, mendistribusikan",
        audioToSpeak = "分配",
        pictureOptions = listOf(
            PictureOption("u183_s4_p2_opt2_1", "membagi, mendistribusikan", "", R.drawable.art_time_clock, true),
            PictureOption("u183_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u183_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u183_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推动",
        targetPinyin = "tuīdòng",
        targetTranslation = "mendorong, memajukan",
        correctAnswer = "mendorong, memajukan",
        audioToSpeak = "推动",
        pictureOptions = listOf(
            PictureOption("u183_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u183_s4_p2_q3_pc1_opt1", "mendorong, memajukan", "", R.drawable.art_trans_go, true),
            PictureOption("u183_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s4_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u183_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s4_p2_m3_1", "推动", "tuīdòng", "mendorong, memajukan"),
            MatchPairItem("u183_s4_p2_m3_2", "推进", "tuījìn", "memajukan, mendorong maju"),
            MatchPairItem("u183_s4_p2_m3_3", "分配", "fēnpèi", "membagi, mendistribusikan")
        )
    ),

    Exercise(
        id = "u183_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memajukan, mendorong maju",
        sentenceWithBlank = "推进 (________)",
        targetHanzi = "推进",
        targetPinyin = "tuījìn",
        correctAnswer = "tuijin",
        keyboardKeys = listOf("t", "u", "i", "j", "n", "a", "e", "o", "g", "h", "s", "l"),
        audioToSpeak = "推进"
    ),

    Exercise(
        id = "u183_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagi, mendistribusikan",
        sentenceWithBlank = "分配 (________)",
        targetHanzi = "分配",
        targetPinyin = "fēnpèi",
        correctAnswer = "fenpei",
        keyboardKeys = listOf("f", "e", "n", "p", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分配"
    ),

    Exercise(
        id = "u183_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 共同 推动 这 个 项目。",
        targetPinyin = "Dàjiā gòngtóng tuīdòng zhè gè xiàngmù.",
        targetTranslation = "Semua orang bersama-sama mendorong proyek ini.",
        correctAnswer = "Semua orang bersama-sama mendorong proyek ini.",
        audioToSpeak = "大家共同推动这个项目。",
        options = listOf(
            "Semua orang bersama-sama mendorong proyek ini.",
            "Ia bekerja terus-menerus selama lima jam.",
            "Beberapa hari ini hujan berturut-turut sangat dingin.",
            "Guru membagi tugas."
        )
    ),

    Exercise(
        id = "u183_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 要 合理 分配 学习 时间。",
        targetPinyin = "Wǒmen yào hélǐ fēnpèi xuéxí shíjiān.",
        targetTranslation = "Kita harus membagi waktu belajar secara wajar.",
        correctAnswer = "Kita harus membagi waktu belajar secara wajar.",
        illustrationRes = 0,
        audioToSpeak = "我们要合理分配学习时间。",
        options = listOf(
            "Kita harus membagi waktu belajar secara wajar.",
            "Silakan pasang sabuk pengaman dengan baik.",
            "Waktunya perlu disesuaikan sebentar.",
            "Tolong kecilkan suaranya sedikit."
        )
    ),

    Exercise(
        id = "u183_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang bersama-sama mendorong proyek ini.",
        targetHanzi = "大家 共同 推动 这 个 项目。",
        targetPinyin = "Dàjiā gòngtóng tuīdòng zhè gè xiàngmù.",
        wordChips = listOf("推动:tuīdòng", "共同:gòngtóng", "大家:Dàjiā", "项目。:xiàngmù.", "个:gè", "这:zhè"),
        correctAnswer = "大家,共同,推动,这,个,项目。",
        illustrationRes = 0,
        audioToSpeak = "大家共同推动这个项目。"
    ),

    Exercise(
        id = "u183_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus membagi waktu belajar secara wajar.",
        targetHanzi = "我们 要 合理 分配 学习 时间。",
        targetPinyin = "Wǒmen yào hélǐ fēnpèi xuéxí shíjiān.",
        wordChips = listOf("合理:hélǐ", "时间。:shíjiān.", "分配:fēnpèi", "我们:Wǒmen", "学习:xuéxí", "要:yào"),
        correctAnswer = "我们,要,合理,分配,学习,时间。",
        audioToSpeak = "我们要合理分配学习时间。"
    )
)
