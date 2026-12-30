package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab216Stage7Part1Exercises = listOf(
    Exercise(
        id = "u216_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "客厅白色的墙壁上挂着一幅风景画",
        targetPinyin = "Kètīng báisè de qiángbì shàng guàzhe yì fú fēngjǐnghuà",
        targetTranslation = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        dialogueSpeakerText = "古时候人们常常坐小船渡过这条河",
        dialogueSpeakerPinyin = "Gǔshíhou rénmen chángcháng zuò xiǎochuán dù guò zhè tiáo hé",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yì", "挂着:guàzhe", "客厅:Kètīng", "幅:fú", "上:shàng", "白色:báisè", "墙壁:qiángbì", "风景画:fēngjǐnghuà", "的:de"),
        correctAnswer = "客厅,白色,的,墙壁,上,挂着,一,幅,风景画",
        audioToSpeak = "客厅白色的墙壁上挂着一幅风景画"
    ),
    Exercise(
        id = "u216_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "古时候人们常常坐小船渡过这条河",
        targetPinyin = "Gǔshíhou rénmen chángcháng zuò xiǎochuán dù guò zhè tiáo hé",
        targetTranslation = "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
        dialogueSpeakerText = "客厅白色的墙壁上挂着一幅风景画",
        dialogueSpeakerPinyin = "Kètīng báisè de qiángbì shàng guàzhe yì fú fēngjǐnghuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小船:xiǎochuán", "坐:zuò", "渡:dù", "河:hé", "条:tiáo", "常常:chángcháng", "过:guò", "人们:rénmen", "这:zhè", "古时候:Gǔshíhou"),
        correctAnswer = "古时候,人们,常常,坐,小船,渡,过,这,条,河",
        audioToSpeak = "古时候人们常常坐小船渡过这条河"
    ),
    Exercise(
        id = "u216_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "客厅白色的墙壁上挂着一幅风景画",
        targetPinyin = "Kètīng báisè de qiángbì shàng guàzhe yì fú fēngjǐnghuà",
        targetTranslation = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        sentenceWithBlank = "____ 白色 的 墙壁 上 挂着 一 幅 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("客厅:Kètīng", "风景画:fēngjǐnghuà", "一:yì", "挂着:guàzhe"),
        correctAnswer = "客厅,风景画",
        audioToSpeak = "客厅白色的墙壁上挂着一幅风景画"
    ),
    Exercise(
        id = "u216_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "古时候人们常常坐小船渡过这条河",
        targetPinyin = "Gǔshíhou rénmen chángcháng zuò xiǎochuán dù guò zhè tiáo hé",
        targetTranslation = "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
        sentenceWithBlank = "____ 人们 常常 坐 小船 渡 过 这 条 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("古时候:Gǔshíhou", "河:hé", "小船:xiǎochuán", "坐:zuò"),
        correctAnswer = "古时候,河",
        audioToSpeak = "古时候人们常常坐小船渡过这条河"
    ),
    Exercise(
        id = "u216_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "墙壁",
        targetPinyin = "qiángbì",
        targetTranslation = "dinding / tembok",
        correctAnswer = "dinding / tembok",
        audioToSpeak = "墙壁",
        pictureOptions = listOf(
            PictureOption("u216_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u216_s7_p1_opt1_1", "dinding / tembok", "", R.drawable.art_fam_home, true),
            PictureOption("u216_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u216_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u216_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渡",
        targetPinyin = "dù",
        targetTranslation = "menyeberangi (sungai)",
        correctAnswer = "menyeberangi (sungai)",
        audioToSpeak = "渡",
        pictureOptions = listOf(
            PictureOption("u216_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u216_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u216_s7_p1_opt2_1", "menyeberangi (sungai)", "", R.drawable.art_trans_train, true),
            PictureOption("u216_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u216_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s7_p1_m3_1", "墙壁", "qiángbì", "dinding / tembok"),
            MatchPairItem("u216_s7_p1_m3_2", "渡", "dù", "menyeberangi (sungai)")
        )
    ),

    Exercise(
        id = "u216_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dinding / tembok",
        sentenceWithBlank = "墙壁 (________)",
        targetHanzi = "墙壁",
        targetPinyin = "qiángbì",
        correctAnswer = "qiangbi",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "b", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "墙壁"
    ),

    Exercise(
        id = "u216_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeberangi (sungai)",
        sentenceWithBlank = "渡 (________)",
        targetHanzi = "渡",
        targetPinyin = "dù",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "渡"
    ),

    Exercise(
        id = "u216_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 白色 的 墙壁 上 挂着 一 幅 风景画",
        targetPinyin = "Kètīng báisè de qiángbì shàng guàzhe yì fú fēngjǐnghuà",
        targetTranslation = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        correctAnswer = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        audioToSpeak = "客厅白色的墙壁上挂着一幅风景画",
        options = listOf(
            "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
            "Ilmuwan mempelajari fosil untuk memahami makhluk purba.",
            "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
            "Dulunya tempat ini hanya tanah kosong sekarang jadi taman."
        )
    ),

    Exercise(
        id = "u216_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "古时候 人们 常常 坐 小船 渡 过 这 条 河",
        targetPinyin = "Gǔshíhou rénmen chángcháng zuò xiǎochuán dù guò zhè tiáo hé",
        targetTranslation = "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
        correctAnswer = "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
        illustrationRes = 0,
        audioToSpeak = "古时候人们常常坐小船渡过这条河",
        options = listOf(
            "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
            "Kemajuan sains sering bermula dari keberanian mempertanyakan.",
            "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
            "Saling membantu pasti kita bisa melewati masa sulit."
        )
    ),

    Exercise(
        id = "u216_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
        targetHanzi = "客厅 白色 的 墙壁 上 挂着 一 幅 风景画",
        targetPinyin = "Kètīng báisè de qiángbì shàng guàzhe yì fú fēngjǐnghuà",
        wordChips = listOf("一:yì", "挂着:guàzhe", "客厅:Kètīng", "幅:fú", "上:shàng", "白色:báisè", "墙壁:qiángbì", "风景画:fēngjǐnghuà", "的:de"),
        correctAnswer = "客厅,白色,的,墙壁,上,挂着,一,幅,风景画",
        illustrationRes = 0,
        audioToSpeak = "客厅白色的墙壁上挂着一幅风景画"
    ),

    Exercise(
        id = "u216_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
        targetHanzi = "古时候 人们 常常 坐 小船 渡 过 这 条 河",
        targetPinyin = "Gǔshíhou rénmen chángcháng zuò xiǎochuán dù guò zhè tiáo hé",
        wordChips = listOf("小船:xiǎochuán", "坐:zuò", "渡:dù", "河:hé", "条:tiáo", "常常:chángcháng", "过:guò", "人们:rénmen", "这:zhè", "古时候:Gǔshíhou"),
        correctAnswer = "古时候,人们,常常,坐,小船,渡,过,这,条,河",
        audioToSpeak = "古时候人们常常坐小船渡过这条河"
    )
)

val bab216Stage7Part2Exercises = listOf(
    Exercise(
        id = "u216_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渡",
        targetPinyin = "dù",
        targetTranslation = "menyeberangi (sungai)",
        correctAnswer = "menyeberangi (sungai)",
        audioToSpeak = "渡",
        pictureOptions = listOf(
            PictureOption("u216_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u216_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u216_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u216_s7_p2_opt1_1", "menyeberangi (sungai)", "", R.drawable.art_trans_train, true)
        )
    ),

    Exercise(
        id = "u216_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "墙壁",
        targetPinyin = "qiángbì",
        targetTranslation = "dinding / tembok",
        correctAnswer = "dinding / tembok",
        audioToSpeak = "墙壁",
        pictureOptions = listOf(
            PictureOption("u216_s7_p2_q2_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u216_s7_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u216_s7_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u216_s7_p2_q2_pc1_opt2", "dinding / tembok", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u216_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u216_s7_p2_m2_1", "墙壁", "qiángbì", "dinding / tembok"),
            MatchPairItem("u216_s7_p2_m2_2", "渡", "dù", "menyeberangi (sungai)")
        )
    ),

    Exercise(
        id = "u216_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeberangi (sungai)",
        sentenceWithBlank = "渡 (________)",
        targetHanzi = "渡",
        targetPinyin = "dù",
        correctAnswer = "du",
        keyboardKeys = listOf("d", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "渡"
    ),

    Exercise(
        id = "u216_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 互相 帮助 一定 能 渡 过 难关",
        targetPinyin = "Dàjiā hùxiāng bāngzhù yídìng néng dù guò nánguān",
        targetTranslation = "Saling membantu pasti kita bisa melewati masa sulit.",
        correctAnswer = "Saling membantu pasti kita bisa melewati masa sulit.",
        audioToSpeak = "大家互相帮助一定能渡过难关",
        options = listOf(
            "Saling membantu pasti kita bisa melewati masa sulit.",
            "Kami semula berencana mendaki hari Sabtu ternyata hujan.",
            "Dulunya tempat ini hanya tanah kosong sekarang jadi taman.",
            "Dia buru-buru menghabiskan sarapan lalu bergegas naik MRT."
        )
    ),

    Exercise(
        id = "u216_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "重新 粉刷 墙壁 后 房间 亮堂 多 了",
        targetPinyin = "Chóngxīn fěnshuā qiángbì hòu fángjiān liàngtang duō le",
        targetTranslation = "Setelah mengecat ulang dinding kamar jauh lebih cerah.",
        correctAnswer = "Setelah mengecat ulang dinding kamar jauh lebih cerah.",
        illustrationRes = 0,
        audioToSpeak = "重新粉刷墙壁后房间亮堂多了",
        options = listOf(
            "Setelah mengecat ulang dinding kamar jauh lebih cerah.",
            "Di dinding putih ruang tamu tergantung sebuah lukisan pemandangan.",
            "Zaman dahulu orang sering naik perahu menyeberangi sungai ini.",
            "Saling membantu pasti kita bisa melewati masa sulit."
        )
    ),

    Exercise(
        id = "u216_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saling membantu pasti kita bisa melewati masa sulit.",
        targetHanzi = "大家 互相 帮助 一定 能 渡 过 难关",
        targetPinyin = "Dàjiā hùxiāng bāngzhù yídìng néng dù guò nánguān",
        wordChips = listOf("过:guò", "帮助:bāngzhù", "渡:dù", "能:néng", "大家:Dàjiā", "互相:hùxiāng", "一定:yídìng", "难关:nánguān"),
        correctAnswer = "大家,互相,帮助,一定,能,渡,过,难关",
        illustrationRes = 0,
        audioToSpeak = "大家互相帮助一定能渡过难关"
    ),

    Exercise(
        id = "u216_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah mengecat ulang dinding kamar jauh lebih cerah.",
        targetHanzi = "重新 粉刷 墙壁 后 房间 亮堂 多 了",
        targetPinyin = "Chóngxīn fěnshuā qiángbì hòu fángjiān liàngtang duō le",
        wordChips = listOf("房间:fángjiān", "粉刷:fěnshuā", "墙壁:qiángbì", "重新:Chóngxīn", "亮堂:liàngtang", "了:le", "后:hòu", "多:duō"),
        correctAnswer = "重新,粉刷,墙壁,后,房间,亮堂,多,了",
        audioToSpeak = "重新粉刷墙壁后房间亮堂多了"
    )
)
