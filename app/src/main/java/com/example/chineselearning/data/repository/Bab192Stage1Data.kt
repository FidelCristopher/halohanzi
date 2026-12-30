package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab192Stage1Part1Exercises = listOf(
    Exercise(
        id = "u192_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这位年轻音乐家非常有才华",
        targetPinyin = "Zhè wèi niánqīng yīnyuèjiā fēicháng yǒu cáihuá",
        targetTranslation = "Musisi muda ini sangat berbakat.",
        dialogueSpeakerText = "实践能让人发挥自己的才能",
        dialogueSpeakerPinyin = "Shíjiàn néng ràng rén fāhuī zìjǐ de cáinéng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("年轻:niánqīng", "有:yǒu", "才华:cáihuá", "位:wèi", "音乐家:yīnyuèjiā", "这:Zhè", "非常:fēicháng"),
        correctAnswer = "这,位,年轻,音乐家,非常,有,才华",
        audioToSpeak = "这位年轻音乐家非常有才华"
    ),
    Exercise(
        id = "u192_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "实践能让人发挥自己的才能",
        targetPinyin = "Shíjiàn néng ràng rén fāhuī zìjǐ de cáinéng",
        targetTranslation = "Praktik membuat orang bisa mengembangkan kemampuannya.",
        dialogueSpeakerText = "这位年轻音乐家非常有才华",
        dialogueSpeakerPinyin = "Zhè wèi niánqīng yīnyuèjiā fēicháng yǒu cáihuá",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "让:ràng", "自己:zìjǐ", "发挥:fāhuī", "才能:cáinéng", "人:rén", "能:néng", "实践:Shíjiàn"),
        correctAnswer = "实践,能,让,人,发挥,自己,的,才能",
        audioToSpeak = "实践能让人发挥自己的才能"
    ),
    Exercise(
        id = "u192_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这位年轻音乐家非常有才华",
        targetPinyin = "Zhè wèi niánqīng yīnyuèjiā fēicháng yǒu cáihuá",
        targetTranslation = "Musisi muda ini sangat berbakat.",
        sentenceWithBlank = "____ 位 年轻 音乐家 非常 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "才华:cáihuá", "年轻:niánqīng", "有:yǒu"),
        correctAnswer = "这,才华",
        audioToSpeak = "这位年轻音乐家非常有才华"
    ),
    Exercise(
        id = "u192_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "实践能让人发挥自己的才能",
        targetPinyin = "Shíjiàn néng ràng rén fāhuī zìjǐ de cáinéng",
        targetTranslation = "Praktik membuat orang bisa mengembangkan kemampuannya.",
        sentenceWithBlank = "____ 能 让 人 发挥 自己 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("实践:Shíjiàn", "才能:cáinéng", "的:de", "让:ràng"),
        correctAnswer = "实践,才能",
        audioToSpeak = "实践能让人发挥自己的才能"
    ),
    Exercise(
        id = "u192_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才华",
        targetPinyin = "cáihuá",
        targetTranslation = "bakat seni / talenta",
        correctAnswer = "bakat seni / talenta",
        audioToSpeak = "才华",
        pictureOptions = listOf(
            PictureOption("u192_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u192_s1_p1_opt1_1", "bakat seni / talenta", "", R.drawable.art_edu_study, true),
            PictureOption("u192_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u192_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u192_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才能",
        targetPinyin = "cáinéng",
        targetTranslation = "kemampuan / kecakapan",
        correctAnswer = "kemampuan / kecakapan",
        audioToSpeak = "才能",
        pictureOptions = listOf(
            PictureOption("u192_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u192_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u192_s1_p1_opt2_1", "kemampuan / kecakapan", "", R.drawable.art_edu_study, true),
            PictureOption("u192_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u192_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天才",
        targetPinyin = "tiāncái",
        targetTranslation = "jenius / berbakat luar biasa",
        correctAnswer = "jenius / berbakat luar biasa",
        audioToSpeak = "天才",
        pictureOptions = listOf(
            PictureOption("u192_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u192_s1_p1_q3_pc1_opt1", "jenius / berbakat luar biasa", "", R.drawable.art_edu_study, true),
            PictureOption("u192_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u192_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u192_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s1_p1_m3_1", "才华", "cáihuá", "bakat seni / talenta"),
            MatchPairItem("u192_s1_p1_m3_2", "才能", "cáinéng", "kemampuan / kecakapan"),
            MatchPairItem("u192_s1_p1_m3_3", "天才", "tiāncái", "jenius / berbakat luar biasa")
        )
    ),

    Exercise(
        id = "u192_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakat seni / talenta",
        sentenceWithBlank = "才华 (________)",
        targetHanzi = "才华",
        targetPinyin = "cáihuá",
        correctAnswer = "caihua",
        keyboardKeys = listOf("c", "a", "i", "h", "u", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "才华"
    ),

    Exercise(
        id = "u192_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemampuan / kecakapan",
        sentenceWithBlank = "才能 (________)",
        targetHanzi = "才能",
        targetPinyin = "cáinéng",
        correctAnswer = "caineng",
        keyboardKeys = listOf("c", "a", "i", "n", "e", "g", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "才能"
    ),

    Exercise(
        id = "u192_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 年轻 音乐家 非常 有 才华",
        targetPinyin = "Zhè wèi niánqīng yīnyuèjiā fēicháng yǒu cáihuá",
        targetTranslation = "Musisi muda ini sangat berbakat.",
        correctAnswer = "Musisi muda ini sangat berbakat.",
        audioToSpeak = "这位年轻音乐家非常有才华",
        options = listOf(
            "Musisi muda ini sangat berbakat.",
            "Menguasai teknik komunikasi sangat membantu pekerjaan.",
            "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
            "Konsep desain ini sangat cerdik."
        )
    ),

    Exercise(
        id = "u192_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "实践 能 让 人 发挥 自己 的 才能",
        targetPinyin = "Shíjiàn néng ràng rén fāhuī zìjǐ de cáinéng",
        targetTranslation = "Praktik membuat orang bisa mengembangkan kemampuannya.",
        correctAnswer = "Praktik membuat orang bisa mengembangkan kemampuannya.",
        illustrationRes = 0,
        audioToSpeak = "实践能让人发挥自己的才能",
        options = listOf(
            "Praktik membuat orang bisa mengembangkan kemampuannya.",
            "Konsep desain ini sangat cerdik.",
            "Banyak berlatih baru bisa meningkatkan teknik menulis.",
            "Setiap anak memiliki potensi tak terbatas."
        )
    ),

    Exercise(
        id = "u192_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musisi muda ini sangat berbakat.",
        targetHanzi = "这 位 年轻 音乐家 非常 有 才华",
        targetPinyin = "Zhè wèi niánqīng yīnyuèjiā fēicháng yǒu cáihuá",
        wordChips = listOf("年轻:niánqīng", "有:yǒu", "才华:cáihuá", "位:wèi", "音乐家:yīnyuèjiā", "这:Zhè", "非常:fēicháng"),
        correctAnswer = "这,位,年轻,音乐家,非常,有,才华",
        illustrationRes = 0,
        audioToSpeak = "这位年轻音乐家非常有才华"
    ),

    Exercise(
        id = "u192_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Praktik membuat orang bisa mengembangkan kemampuannya.",
        targetHanzi = "实践 能 让 人 发挥 自己 的 才能",
        targetPinyin = "Shíjiàn néng ràng rén fāhuī zìjǐ de cáinéng",
        wordChips = listOf("的:de", "让:ràng", "自己:zìjǐ", "发挥:fāhuī", "才能:cáinéng", "人:rén", "能:néng", "实践:Shíjiàn"),
        correctAnswer = "实践,能,让,人,发挥,自己,的,才能",
        audioToSpeak = "实践能让人发挥自己的才能"
    )
)

val bab192Stage1Part2Exercises = listOf(
    Exercise(
        id = "u192_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才能",
        targetPinyin = "cáinéng",
        targetTranslation = "kemampuan / kecakapan",
        correctAnswer = "kemampuan / kecakapan",
        audioToSpeak = "才能",
        pictureOptions = listOf(
            PictureOption("u192_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u192_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u192_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u192_s1_p2_opt1_1", "kemampuan / kecakapan", "", R.drawable.art_edu_study, true)
        )
    ),

    Exercise(
        id = "u192_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天才",
        targetPinyin = "tiāncái",
        targetTranslation = "jenius / berbakat luar biasa",
        correctAnswer = "jenius / berbakat luar biasa",
        audioToSpeak = "天才",
        pictureOptions = listOf(
            PictureOption("u192_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u192_s1_p2_opt2_1", "jenius / berbakat luar biasa", "", R.drawable.art_edu_study, true),
            PictureOption("u192_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u192_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u192_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "才华",
        targetPinyin = "cáihuá",
        targetTranslation = "bakat seni / talenta",
        correctAnswer = "bakat seni / talenta",
        audioToSpeak = "才华",
        pictureOptions = listOf(
            PictureOption("u192_s1_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u192_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u192_s1_p2_q3_pc1_opt3", "bakat seni / talenta", "", R.drawable.art_edu_study, true),
            PictureOption("u192_s1_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u192_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u192_s1_p2_m3_1", "才华", "cáihuá", "bakat seni / talenta"),
            MatchPairItem("u192_s1_p2_m3_2", "才能", "cáinéng", "kemampuan / kecakapan"),
            MatchPairItem("u192_s1_p2_m3_3", "天才", "tiāncái", "jenius / berbakat luar biasa")
        )
    ),

    Exercise(
        id = "u192_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemampuan / kecakapan",
        sentenceWithBlank = "才能 (________)",
        targetHanzi = "才能",
        targetPinyin = "cáinéng",
        correctAnswer = "caineng",
        keyboardKeys = listOf("c", "a", "i", "n", "e", "g", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "才能"
    ),

    Exercise(
        id = "u192_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jenius / berbakat luar biasa",
        sentenceWithBlank = "天才 (________)",
        targetHanzi = "天才",
        targetPinyin = "tiāncái",
        correctAnswer = "tiancai",
        keyboardKeys = listOf("t", "i", "a", "n", "c", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "天才"
    ),

    Exercise(
        id = "u192_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成功 不仅 靠 天才 更 靠 努力",
        targetPinyin = "Chénggōng bùjǐn kào tiāncái gèng kào nǔlì",
        targetTranslation = "Kesuksesan bukan hanya soal jenius tapi lebih pada usaha.",
        correctAnswer = "Kesuksesan bukan hanya soal jenius tapi lebih pada usaha.",
        audioToSpeak = "成功不仅靠天才更靠努力",
        options = listOf(
            "Kesuksesan bukan hanya soal jenius tapi lebih pada usaha.",
            "Pengrajin tua itu mewariskan keahlian ukir tradisional.",
            "Konsep desain ini sangat cerdik.",
            "Banyak berlatih baru bisa meningkatkan teknik menulis."
        )
    ),

    Exercise(
        id = "u192_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 在 绘画 方面 展现 了 过人 的 才华",
        targetPinyin = "Tā zài huìhuà fāngmiàn zhǎnxiàn le guòrén de cáihuá",
        targetTranslation = "Dia menunjukkan bakat luar biasa di bidang melukis.",
        correctAnswer = "Dia menunjukkan bakat luar biasa di bidang melukis.",
        illustrationRes = 0,
        audioToSpeak = "她在绘画方面展现了过人的才华",
        options = listOf(
            "Dia menunjukkan bakat luar biasa di bidang melukis.",
            "Banyak berlatih baru bisa meningkatkan teknik menulis.",
            "Setiap anak memiliki potensi tak terbatas.",
            "Menguasai sebuah bahasa butuh usaha tekun."
        )
    ),

    Exercise(
        id = "u192_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesuksesan bukan hanya soal jenius tapi lebih pada usaha.",
        targetHanzi = "成功 不仅 靠 天才 更 靠 努力",
        targetPinyin = "Chénggōng bùjǐn kào tiāncái gèng kào nǔlì",
        wordChips = listOf("更:gèng", "靠:kào", "努力:nǔlì", "成功:Chénggōng", "天才:tiāncái", "不仅:bùjǐn", "靠:kào"),
        correctAnswer = "成功,不仅,靠,天才,更,靠,努力",
        illustrationRes = 0,
        audioToSpeak = "成功不仅靠天才更靠努力"
    ),

    Exercise(
        id = "u192_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menunjukkan bakat luar biasa di bidang melukis.",
        targetHanzi = "她 在 绘画 方面 展现 了 过人 的 才华",
        targetPinyin = "Tā zài huìhuà fāngmiàn zhǎnxiàn le guòrén de cáihuá",
        wordChips = listOf("的:de", "方面:fāngmiàn", "绘画:huìhuà", "过人:guòrén", "在:zài", "才华:cáihuá", "展现:zhǎnxiàn", "她:Tā", "了:le"),
        correctAnswer = "她,在,绘画,方面,展现,了,过人,的,才华",
        audioToSpeak = "她在绘画方面展现了过人的才华"
    )
)
