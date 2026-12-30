package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage2Part1Exercises = listOf(
    Exercise(
        id = "u68_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谁负责这件事？",
        targetPinyin = "Shéi fùzé zhè jiànshì?",
        targetTranslation = "Siapa yang bertanggung jawab atas hal ini?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("负责:fùzé", "这:zhè", "谁:Shéi", "件事？:jiànshì?"),
        correctAnswer = "谁,负责,这,件事？",
        audioToSpeak = "谁负责这件事？"
    ),
    Exercise(
        id = "u68_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是我的责任。",
        targetPinyin = "Zhèshì wǒde zérèn.",
        targetTranslation = "Ini adalah tanggung jawab saya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这是:Zhèshì", "我的:wǒde", "责任。:zérèn."),
        correctAnswer = "这是,我的,责任。",
        audioToSpeak = "这是我的责任。"
    ),
    Exercise(
        id = "u68_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谁负责这件事？",
        targetPinyin = "Shéi fùzé zhè jiànshì?",
        targetTranslation = "Siapa yang bertanggung jawab atas hal ini?",
        sentenceWithBlank = "____ 负责 这 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谁:Shéi", "件事？:jiànshì?", "负责:fùzé", "这:zhè"),
        correctAnswer = "谁,件事？",
        audioToSpeak = "谁负责这件事？"
    ),
    Exercise(
        id = "u68_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是我的责任。",
        targetPinyin = "Zhèshì wǒde zérèn.",
        targetTranslation = "Ini adalah tanggung jawab saya.",
        sentenceWithBlank = "____ 我的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "责任。:zérèn.", "我的:wǒde", "负责:fùzé"),
        correctAnswer = "这是,责任。",
        audioToSpeak = "这是我的责任。"
    ),
    Exercise(
        id = "u68_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负责",
        targetPinyin = "fùzé",
        targetTranslation = "Bertanggung jawab",
        correctAnswer = "Bertanggung jawab",
        audioToSpeak = "负责",
        pictureOptions = listOf(
            PictureOption("u68_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u68_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u68_s2_p1_opt1_1", "Bertanggung jawab", "", R.drawable.art_work_office, true),
            PictureOption("u68_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u68_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负责人",
        targetPinyin = "fùzérén",
        targetTranslation = "Penanggung jawab",
        correctAnswer = "Penanggung jawab",
        audioToSpeak = "负责人",
        pictureOptions = listOf(
            PictureOption("u68_s2_p1_opt2_1", "Penanggung jawab", "", R.drawable.art_work_office, true),
            PictureOption("u68_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u68_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u68_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u68_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "责任",
        targetPinyin = "zérèn",
        targetTranslation = "Tanggung jawab",
        correctAnswer = "Tanggung jawab",
        audioToSpeak = "责任",
        pictureOptions = listOf(
            PictureOption("u68_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u68_s2_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u68_s2_p1_q3_pc1_opt3", "Tanggung jawab", "", R.drawable.art_work_office, true),
            PictureOption("u68_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u68_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s2_p1_m3_1", "负责", "fùzé", "Bertanggung jawab"),
            MatchPairItem("u68_s2_p1_m3_2", "负责人", "fùzérén", "Penanggung jawab"),
            MatchPairItem("u68_s2_p1_m3_3", "责任", "zérèn", "Tanggung jawab")
        )
    ),

    Exercise(
        id = "u68_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bertanggung jawab",
        sentenceWithBlank = "负责 (________)",
        targetHanzi = "负责",
        targetPinyin = "fùzé",
        correctAnswer = "fuze",
        keyboardKeys = listOf("f", "u", "z", "e", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "负责"
    ),

    Exercise(
        id = "u68_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penanggung jawab",
        sentenceWithBlank = "负责人 (________)",
        targetHanzi = "负责人",
        targetPinyin = "fùzérén",
        correctAnswer = "fuzeren",
        keyboardKeys = listOf("f", "u", "z", "e", "r", "n", "a", "i", "o", "g", "h", "s"),
        audioToSpeak = "负责人"
    ),

    Exercise(
        id = "u68_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谁 负责 这 件事？",
        targetPinyin = "Shéi fùzé zhè jiànshì?",
        targetTranslation = "Siapa yang bertanggung jawab atas hal ini?",
        correctAnswer = "Siapa yang bertanggung jawab atas hal ini?",
        audioToSpeak = "谁负责这件事？",
        options = listOf(
            "Siapa yang bertanggung jawab atas hal ini?",
            "Dia adalah penanggung jawab proyek ini.",
            "Dia sangat bertanggung jawab pada kerja tim.",
            "Dia adalah ketua tim kami."
        )
    ),

    Exercise(
        id = "u68_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 我的 责任。",
        targetPinyin = "Zhèshì wǒde zérèn.",
        targetTranslation = "Ini adalah tanggung jawab saya.",
        correctAnswer = "Ini adalah tanggung jawab saya.",
        illustrationRes = 0,
        audioToSpeak = "这是我的责任。",
        options = listOf(
            "Ini adalah tanggung jawab saya.",
            "Harus mematuhi peraturan perusahaan.",
            "Dia sangat pandai mengelola tim besar.",
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja."
        )
    ),

    Exercise(
        id = "u68_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siapa yang bertanggung jawab atas hal ini?",
        targetHanzi = "谁 负责 这 件事？",
        targetPinyin = "Shéi fùzé zhè jiànshì?",
        wordChips = listOf("负责:fùzé", "这:zhè", "谁:Shéi", "件事？:jiànshì?"),
        correctAnswer = "谁,负责,这,件事？",
        illustrationRes = 0,
        audioToSpeak = "谁负责这件事？"
    ),

    Exercise(
        id = "u68_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah tanggung jawab saya.",
        targetHanzi = "这是 我的 责任。",
        targetPinyin = "Zhèshì wǒde zérèn.",
        wordChips = listOf("这是:Zhèshì", "我的:wǒde", "责任。:zérèn."),
        correctAnswer = "这是,我的,责任。",
        audioToSpeak = "这是我的责任。"
    )
)

val bab68Stage2Part2Exercises = listOf(
    Exercise(
        id = "u68_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负责人",
        targetPinyin = "fùzérén",
        targetTranslation = "Penanggung jawab",
        correctAnswer = "Penanggung jawab",
        audioToSpeak = "负责人",
        pictureOptions = listOf(
            PictureOption("u68_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u68_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u68_s2_p2_opt1_1", "Penanggung jawab", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u68_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "责任",
        targetPinyin = "zérèn",
        targetTranslation = "Tanggung jawab",
        correctAnswer = "Tanggung jawab",
        audioToSpeak = "责任",
        pictureOptions = listOf(
            PictureOption("u68_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u68_s2_p2_opt2_1", "Tanggung jawab", "", R.drawable.art_work_office, true),
            PictureOption("u68_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u68_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u68_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负责",
        targetPinyin = "fùzé",
        targetTranslation = "Bertanggung jawab",
        correctAnswer = "Bertanggung jawab",
        audioToSpeak = "负责",
        pictureOptions = listOf(
            PictureOption("u68_s2_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u68_s2_p2_q3_pc1_opt4", "Bertanggung jawab", "", R.drawable.art_work_office, true),
            PictureOption("u68_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u68_s2_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u68_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s2_p2_m3_1", "负责", "fùzé", "Bertanggung jawab"),
            MatchPairItem("u68_s2_p2_m3_2", "负责人", "fùzérén", "Penanggung jawab"),
            MatchPairItem("u68_s2_p2_m3_3", "责任", "zérèn", "Tanggung jawab")
        )
    ),

    Exercise(
        id = "u68_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Penanggung jawab",
        sentenceWithBlank = "负责人 (________)",
        targetHanzi = "负责人",
        targetPinyin = "fùzérén",
        correctAnswer = "fuzeren",
        keyboardKeys = listOf("f", "u", "z", "e", "r", "n", "a", "i", "o", "g", "h", "s"),
        audioToSpeak = "负责人"
    ),

    Exercise(
        id = "u68_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tanggung jawab",
        sentenceWithBlank = "责任 (________)",
        targetHanzi = "责任",
        targetPinyin = "zérèn",
        correctAnswer = "zeren",
        keyboardKeys = listOf("z", "e", "r", "n", "a", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "责任"
    ),

    Exercise(
        id = "u68_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 是 这个 项目 的 负责人。",
        targetPinyin = "Tā shì zhège xiàngmù de fùzérén.",
        targetTranslation = "Dia adalah penanggung jawab proyek ini.",
        correctAnswer = "Dia adalah penanggung jawab proyek ini.",
        audioToSpeak = "他是这个项目的负责人。",
        options = listOf(
            "Dia adalah penanggung jawab proyek ini.",
            "Dia sangat bertanggung jawab pada kerja tim.",
            "Dia adalah ketua tim kami.",
            "Harus mematuhi peraturan perusahaan."
        )
    ),

    Exercise(
        id = "u68_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 对 团队 工作 很 负责。",
        targetPinyin = "Tā duì tuánduì gōngzuò hěn fùzé.",
        targetTranslation = "Dia sangat bertanggung jawab pada kerja tim.",
        correctAnswer = "Dia sangat bertanggung jawab pada kerja tim.",
        illustrationRes = 0,
        audioToSpeak = "她对团队工作很负责。",
        options = listOf(
            "Dia sangat bertanggung jawab pada kerja tim.",
            "Dia sangat pandai mengelola tim besar.",
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
            "Silakan periksa email."
        )
    ),

    Exercise(
        id = "u68_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah penanggung jawab proyek ini.",
        targetHanzi = "他 是 这个 项目 的 负责人。",
        targetPinyin = "Tā shì zhège xiàngmù de fùzérén.",
        wordChips = listOf("是:shì", "项目:xiàngmù", "负责人。:fùzérén.", "这个:zhège", "的:de", "他:Tā"),
        correctAnswer = "他,是,这个,项目,的,负责人。",
        illustrationRes = 0,
        audioToSpeak = "他是这个项目的负责人。"
    ),

    Exercise(
        id = "u68_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat bertanggung jawab pada kerja tim.",
        targetHanzi = "她 对 团队 工作 很 负责。",
        targetPinyin = "Tā duì tuánduì gōngzuò hěn fùzé.",
        wordChips = listOf("她:Tā", "很:hěn", "对:duì", "负责。:fùzé.", "团队:tuánduì", "工作:gōngzuò"),
        correctAnswer = "她,对,团队,工作,很,负责。",
        audioToSpeak = "她对团队工作很负责。"
    )
)
