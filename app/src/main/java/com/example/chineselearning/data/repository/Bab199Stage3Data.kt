package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage3Part1Exercises = listOf(
    Exercise(
        id = "u199_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大学期间要做好职业规划",
        targetPinyin = "Dàxué qījiān yào zuòhǎo zhíyè guīhuà",
        targetTranslation = "Selama kuliah harus membuat perencanaan karier yang baik.",
        dialogueSpeakerText = "我们把任务划分成了三个阶段",
        dialogueSpeakerPinyin = "Wǒmen bǎ rènwu huàfēn chéng le sān gè jiēduàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大学:Dàxué", "要:yào", "职业:zhíyè", "做好:zuòhǎo", "规划:guīhuà", "期间:qījiān"),
        correctAnswer = "大学,期间,要,做好,职业,规划",
        audioToSpeak = "大学期间要做好职业规划"
    ),
    Exercise(
        id = "u199_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们把任务划分成了三个阶段",
        targetPinyin = "Wǒmen bǎ rènwu huàfēn chéng le sān gè jiēduàn",
        targetTranslation = "Kami membagi tugas menjadi tiga tahap.",
        dialogueSpeakerText = "大学期间要做好职业规划",
        dialogueSpeakerPinyin = "Dàxué qījiān yào zuòhǎo zhíyè guīhuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("划分:huàfēn", "阶段:jiēduàn", "把:bǎ", "三:sān", "个:gè", "成:chéng", "我们:Wǒmen", "了:le", "任务:rènwu"),
        correctAnswer = "我们,把,任务,划分,成,了,三,个,阶段",
        audioToSpeak = "我们把任务划分成了三个阶段"
    ),
    Exercise(
        id = "u199_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大学期间要做好职业规划",
        targetPinyin = "Dàxué qījiān yào zuòhǎo zhíyè guīhuà",
        targetTranslation = "Selama kuliah harus membuat perencanaan karier yang baik.",
        sentenceWithBlank = "____ 期间 要 做好 职业 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大学:Dàxué", "规划:guīhuà", "要:yào", "职业:zhíyè"),
        correctAnswer = "大学,规划",
        audioToSpeak = "大学期间要做好职业规划"
    ),
    Exercise(
        id = "u199_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们把任务划分成了三个阶段",
        targetPinyin = "Wǒmen bǎ rènwu huàfēn chéng le sān gè jiēduàn",
        targetTranslation = "Kami membagi tugas menjadi tiga tahap.",
        sentenceWithBlank = "____ 把 任务 划分 成 了 三 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "阶段:jiēduàn", "划分:huàfēn", "把:bǎ"),
        correctAnswer = "我们,阶段",
        audioToSpeak = "我们把任务划分成了三个阶段"
    ),
    Exercise(
        id = "u199_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规划",
        targetPinyin = "guīhuà",
        targetTranslation = "perencanaan / merancang",
        correctAnswer = "perencanaan / merancang",
        audioToSpeak = "规划",
        pictureOptions = listOf(
            PictureOption("u199_s3_p1_opt1_1", "perencanaan / merancang", "", R.drawable.art_target_goal, true),
            PictureOption("u199_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u199_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u199_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u199_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "划分",
        targetPinyin = "huàfēn",
        targetTranslation = "membagi / mengelompokkan",
        correctAnswer = "membagi / mengelompokkan",
        audioToSpeak = "划分",
        pictureOptions = listOf(
            PictureOption("u199_s3_p1_opt2_1", "membagi / mengelompokkan", "", R.drawable.art_time_clock, true),
            PictureOption("u199_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u199_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u199_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u199_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分级",
        targetPinyin = "fēnjí",
        targetTranslation = "membagi tingkatan",
        correctAnswer = "membagi tingkatan",
        audioToSpeak = "分级",
        pictureOptions = listOf(
            PictureOption("u199_s3_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u199_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u199_s3_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u199_s3_p1_q3_pc1_opt2", "membagi tingkatan", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u199_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s3_p1_m3_1", "规划", "guīhuà", "perencanaan / merancang"),
            MatchPairItem("u199_s3_p1_m3_2", "划分", "huàfēn", "membagi / mengelompokkan"),
            MatchPairItem("u199_s3_p1_m3_3", "分级", "fēnjí", "membagi tingkatan")
        )
    ),

    Exercise(
        id = "u199_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perencanaan / merancang",
        sentenceWithBlank = "规划 (________)",
        targetHanzi = "规划",
        targetPinyin = "guīhuà",
        correctAnswer = "guihua",
        keyboardKeys = listOf("g", "u", "i", "h", "a", "e", "o", "n", "s", "t", "l", "m"),
        audioToSpeak = "规划"
    ),

    Exercise(
        id = "u199_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagi / mengelompokkan",
        sentenceWithBlank = "划分 (________)",
        targetHanzi = "划分",
        targetPinyin = "huàfēn",
        correctAnswer = "huafen",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "n", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "划分"
    ),

    Exercise(
        id = "u199_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 期间 要 做好 职业 规划",
        targetPinyin = "Dàxué qījiān yào zuòhǎo zhíyè guīhuà",
        targetTranslation = "Selama kuliah harus membuat perencanaan karier yang baik.",
        correctAnswer = "Selama kuliah harus membuat perencanaan karier yang baik.",
        audioToSpeak = "大学期间要做好职业规划",
        options = listOf(
            "Selama kuliah harus membuat perencanaan karier yang baik.",
            "Dia jujur dan sangat menaati aturan dalam bekerja.",
            "Kami membagi tugas menjadi tiga tahap.",
            "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan."
        )
    ),

    Exercise(
        id = "u199_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 把 任务 划分 成 了 三 个 阶段",
        targetPinyin = "Wǒmen bǎ rènwu huàfēn chéng le sān gè jiēduàn",
        targetTranslation = "Kami membagi tugas menjadi tiga tahap.",
        correctAnswer = "Kami membagi tugas menjadi tiga tahap.",
        illustrationRes = 0,
        audioToSpeak = "我们把任务划分成了三个阶段",
        options = listOf(
            "Kami membagi tugas menjadi tiga tahap.",
            "Kita harus menyikapi kegagalan secara rasional.",
            "Orang kuat sejati terus melampaui dirinya sendiri.",
            "Perusahaan merekrut seorang konsultan hukum profesional."
        )
    ),

    Exercise(
        id = "u199_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama kuliah harus membuat perencanaan karier yang baik.",
        targetHanzi = "大学 期间 要 做好 职业 规划",
        targetPinyin = "Dàxué qījiān yào zuòhǎo zhíyè guīhuà",
        wordChips = listOf("大学:Dàxué", "要:yào", "职业:zhíyè", "做好:zuòhǎo", "规划:guīhuà", "期间:qījiān"),
        correctAnswer = "大学,期间,要,做好,职业,规划",
        illustrationRes = 0,
        audioToSpeak = "大学期间要做好职业规划"
    ),

    Exercise(
        id = "u199_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami membagi tugas menjadi tiga tahap.",
        targetHanzi = "我们 把 任务 划分 成 了 三 个 阶段",
        targetPinyin = "Wǒmen bǎ rènwu huàfēn chéng le sān gè jiēduàn",
        wordChips = listOf("划分:huàfēn", "阶段:jiēduàn", "把:bǎ", "三:sān", "个:gè", "成:chéng", "我们:Wǒmen", "了:le", "任务:rènwu"),
        correctAnswer = "我们,把,任务,划分,成,了,三,个,阶段",
        audioToSpeak = "我们把任务划分成了三个阶段"
    )
)

val bab199Stage3Part2Exercises = listOf(
    Exercise(
        id = "u199_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "划分",
        targetPinyin = "huàfēn",
        targetTranslation = "membagi / mengelompokkan",
        correctAnswer = "membagi / mengelompokkan",
        audioToSpeak = "划分",
        pictureOptions = listOf(
            PictureOption("u199_s3_p2_opt1_1", "membagi / mengelompokkan", "", R.drawable.art_time_clock, true),
            PictureOption("u199_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u199_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u199_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u199_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分级",
        targetPinyin = "fēnjí",
        targetTranslation = "membagi tingkatan",
        correctAnswer = "membagi tingkatan",
        audioToSpeak = "分级",
        pictureOptions = listOf(
            PictureOption("u199_s3_p2_opt2_1", "membagi tingkatan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u199_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u199_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u199_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u199_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规划",
        targetPinyin = "guīhuà",
        targetTranslation = "perencanaan / merancang",
        correctAnswer = "perencanaan / merancang",
        audioToSpeak = "规划",
        pictureOptions = listOf(
            PictureOption("u199_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u199_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u199_s3_p2_q3_pc1_opt2", "perencanaan / merancang", "", R.drawable.art_target_goal, true),
            PictureOption("u199_s3_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u199_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s3_p2_m3_1", "规划", "guīhuà", "perencanaan / merancang"),
            MatchPairItem("u199_s3_p2_m3_2", "划分", "huàfēn", "membagi / mengelompokkan"),
            MatchPairItem("u199_s3_p2_m3_3", "分级", "fēnjí", "membagi tingkatan")
        )
    ),

    Exercise(
        id = "u199_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagi / mengelompokkan",
        sentenceWithBlank = "划分 (________)",
        targetHanzi = "划分",
        targetPinyin = "huàfēn",
        correctAnswer = "huafen",
        keyboardKeys = listOf("h", "u", "a", "f", "e", "n", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "划分"
    ),

    Exercise(
        id = "u199_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagi tingkatan",
        sentenceWithBlank = "分级 (________)",
        targetHanzi = "分级",
        targetPinyin = "fēnjí",
        correctAnswer = "fenji",
        keyboardKeys = listOf("f", "e", "n", "j", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "分级"
    ),

    Exercise(
        id = "u199_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 套 英文 读物 是 按 难度 分级 的",
        targetPinyin = "Zhè tào Yīngwén dúwù shì àn nándù fēnjí de",
        targetTranslation = "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
        correctAnswer = "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
        audioToSpeak = "这套英文读物是按难度分级的",
        options = listOf(
            "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
            "Selama kuliah harus membuat perencanaan karier yang baik.",
            "Kami membagi tugas menjadi tiga tahap.",
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan."
        )
    ),

    Exercise(
        id = "u199_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "城市 规划 要 兼顾 发展 与 环保",
        targetPinyin = "Chéngshì guīhuà yào jiāngù fāzhǎn yǔ huánbǎo",
        targetTranslation = "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
        correctAnswer = "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "城市规划要兼顾发展与环保",
        options = listOf(
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
            "Orang kuat sejati terus melampaui dirinya sendiri.",
            "Perusahaan merekrut seorang konsultan hukum profesional.",
            "Bagaimana pandanganmu tentang pola kerja jarak jauh?"
        )
    ),

    Exercise(
        id = "u199_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seri bacaan bahasa Inggris ini dibagi tingkatannya sesuai kesulitan.",
        targetHanzi = "这 套 英文 读物 是 按 难度 分级 的",
        targetPinyin = "Zhè tào Yīngwén dúwù shì àn nándù fēnjí de",
        wordChips = listOf("分级:fēnjí", "按:àn", "读物:dúwù", "套:tào", "难度:nándù", "英文:Yīngwén", "的:de", "这:Zhè", "是:shì"),
        correctAnswer = "这,套,英文,读物,是,按,难度,分级,的",
        illustrationRes = 0,
        audioToSpeak = "这套英文读物是按难度分级的"
    ),

    Exercise(
        id = "u199_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
        targetHanzi = "城市 规划 要 兼顾 发展 与 环保",
        targetPinyin = "Chéngshì guīhuà yào jiāngù fāzhǎn yǔ huánbǎo",
        wordChips = listOf("兼顾:jiāngù", "规划:guīhuà", "发展:fāzhǎn", "与:yǔ", "要:yào", "城市:Chéngshì", "环保:huánbǎo"),
        correctAnswer = "城市,规划,要,兼顾,发展,与,环保",
        audioToSpeak = "城市规划要兼顾发展与环保"
    )
)
