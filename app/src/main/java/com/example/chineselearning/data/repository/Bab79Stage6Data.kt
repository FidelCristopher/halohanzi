package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage6Part1Exercises = listOf(
    Exercise(
        id = "u79_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天阳光很好。",
        targetPinyin = "Jīntiān yángguāng hěn hǎo.",
        targetTranslation = "Hari ini sinar mataharinya sangat bagus.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "阳光:yángguāng", "很:hěn", "好。:hǎo."),
        correctAnswer = "今天,阳光,很,好。",
        audioToSpeak = "今天阳光很好。"
    ),
    Exercise(
        id = "u79_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "墙上挂着一幅画。",
        targetPinyin = "Qiángshang guà zhe yìfú huà.",
        targetTranslation = "Di dinding tergantung sebuah lukisan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("着:zhe", "一幅:yìfú", "墙上:Qiángshang", "挂:guà", "画。:huà."),
        correctAnswer = "墙上,挂,着,一幅,画。",
        audioToSpeak = "墙上挂着一幅画。"
    ),
    Exercise(
        id = "u79_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天阳光很好。",
        targetPinyin = "Jīntiān yángguāng hěn hǎo.",
        targetTranslation = "Hari ini sinar mataharinya sangat bagus.",
        sentenceWithBlank = "____ 阳光 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好。:hǎo.", "阳光:yángguāng", "很:hěn"),
        correctAnswer = "今天,好。",
        audioToSpeak = "今天阳光很好。"
    ),
    Exercise(
        id = "u79_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "墙上挂着一幅画。",
        targetPinyin = "Qiángshang guà zhe yìfú huà.",
        targetTranslation = "Di dinding tergantung sebuah lukisan.",
        sentenceWithBlank = "____ 挂 着 一幅 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("墙上:Qiángshang", "画。:huà.", "着:zhe", "一幅:yìfú"),
        correctAnswer = "墙上,画。",
        audioToSpeak = "墙上挂着一幅画。"
    ),
    Exercise(
        id = "u79_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地球",
        targetPinyin = "dìqiú",
        targetTranslation = "Bumi",
        correctAnswer = "Bumi",
        audioToSpeak = "地球",
        pictureOptions = listOf(
            PictureOption("u79_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u79_s6_p1_opt1_1", "Bumi", "", R.drawable.art_tour_travel, true),
            PictureOption("u79_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u79_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u79_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阳光",
        targetPinyin = "yángguāng",
        targetTranslation = "Sinar matahari",
        correctAnswer = "Sinar matahari",
        audioToSpeak = "阳光",
        pictureOptions = listOf(
            PictureOption("u79_s6_p1_opt2_1", "Sinar matahari", "", R.drawable.art_sun_morning, true),
            PictureOption("u79_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u79_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u79_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挂",
        targetPinyin = "guà",
        targetTranslation = "Menggantung",
        correctAnswer = "Menggantung",
        audioToSpeak = "挂",
        pictureOptions = listOf(
            PictureOption("u79_s6_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u79_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u79_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s6_p1_q3_pc1_opt4", "Menggantung", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u79_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s6_p1_m3_1", "地球", "dìqiú", "Bumi"),
            MatchPairItem("u79_s6_p1_m3_2", "阳光", "yángguāng", "Sinar matahari"),
            MatchPairItem("u79_s6_p1_m3_3", "挂", "guà", "Menggantung")
        )
    ),

    Exercise(
        id = "u79_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bumi",
        sentenceWithBlank = "地球 (________)",
        targetHanzi = "地球",
        targetPinyin = "dìqiú",
        correctAnswer = "diqiu",
        keyboardKeys = listOf("d", "i", "q", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "地球"
    ),

    Exercise(
        id = "u79_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sinar matahari",
        sentenceWithBlank = "阳光 (________)",
        targetHanzi = "阳光",
        targetPinyin = "yángguāng",
        correctAnswer = "yangguang",
        keyboardKeys = listOf("y", "a", "n", "g", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "阳光"
    ),

    Exercise(
        id = "u79_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 阳光 很 好。",
        targetPinyin = "Jīntiān yángguāng hěn hǎo.",
        targetTranslation = "Hari ini sinar mataharinya sangat bagus.",
        correctAnswer = "Hari ini sinar mataharinya sangat bagus.",
        audioToSpeak = "今天阳光很好。",
        options = listOf(
            "Hari ini sinar mataharinya sangat bagus.",
            "Saya menentang rencana ini.",
            "Semua orang punya pendapat berbeda tentang hal ini.",
            "Tolong kamu jelaskan lagi secara rinci."
        )
    ),

    Exercise(
        id = "u79_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "墙上 挂 着 一幅 画。",
        targetPinyin = "Qiángshang guà zhe yìfú huà.",
        targetTranslation = "Di dinding tergantung sebuah lukisan.",
        correctAnswer = "Di dinding tergantung sebuah lukisan.",
        illustrationRes = 0,
        audioToSpeak = "墙上挂着一幅画。",
        options = listOf(
            "Di dinding tergantung sebuah lukisan.",
            "Hari ini sinar mataharinya sangat bagus.",
            "Kita semua hidup di atas bumi.",
            "Tolong gantung baju di luar untuk dijemur di bawah sinar matahari."
        )
    ),

    Exercise(
        id = "u79_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini sinar mataharinya sangat bagus.",
        targetHanzi = "今天 阳光 很 好。",
        targetPinyin = "Jīntiān yángguāng hěn hǎo.",
        wordChips = listOf("今天:Jīntiān", "阳光:yángguāng", "很:hěn", "好。:hǎo."),
        correctAnswer = "今天,阳光,很,好。",
        illustrationRes = 0,
        audioToSpeak = "今天阳光很好。"
    ),

    Exercise(
        id = "u79_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dinding tergantung sebuah lukisan.",
        targetHanzi = "墙上 挂 着 一幅 画。",
        targetPinyin = "Qiángshang guà zhe yìfú huà.",
        wordChips = listOf("着:zhe", "一幅:yìfú", "墙上:Qiángshang", "挂:guà", "画。:huà."),
        correctAnswer = "墙上,挂,着,一幅,画。",
        audioToSpeak = "墙上挂着一幅画。"
    )
)

val bab79Stage6Part2Exercises = listOf(
    Exercise(
        id = "u79_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阳光",
        targetPinyin = "yángguāng",
        targetTranslation = "Sinar matahari",
        correctAnswer = "Sinar matahari",
        audioToSpeak = "阳光",
        pictureOptions = listOf(
            PictureOption("u79_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u79_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u79_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s6_p2_opt1_1", "Sinar matahari", "", R.drawable.art_sun_morning, true)
        )
    ),

    Exercise(
        id = "u79_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挂",
        targetPinyin = "guà",
        targetTranslation = "Menggantung",
        correctAnswer = "Menggantung",
        audioToSpeak = "挂",
        pictureOptions = listOf(
            PictureOption("u79_s6_p2_opt2_1", "Menggantung", "", R.drawable.art_edu_study, true),
            PictureOption("u79_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u79_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u79_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地球",
        targetPinyin = "dìqiú",
        targetTranslation = "Bumi",
        correctAnswer = "Bumi",
        audioToSpeak = "地球",
        pictureOptions = listOf(
            PictureOption("u79_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u79_s6_p2_q3_pc1_opt4", "Bumi", "", R.drawable.art_tour_travel, true),
            PictureOption("u79_s6_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u79_s6_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u79_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s6_p2_m3_1", "地球", "dìqiú", "Bumi"),
            MatchPairItem("u79_s6_p2_m3_2", "阳光", "yángguāng", "Sinar matahari"),
            MatchPairItem("u79_s6_p2_m3_3", "挂", "guà", "Menggantung")
        )
    ),

    Exercise(
        id = "u79_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sinar matahari",
        sentenceWithBlank = "阳光 (________)",
        targetHanzi = "阳光",
        targetPinyin = "yángguāng",
        correctAnswer = "yangguang",
        keyboardKeys = listOf("y", "a", "n", "g", "u", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "阳光"
    ),

    Exercise(
        id = "u79_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggantung",
        sentenceWithBlank = "挂 (________)",
        targetHanzi = "挂",
        targetPinyin = "guà",
        correctAnswer = "gua",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "挂"
    ),

    Exercise(
        id = "u79_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 都 生活 在 地球 上。",
        targetPinyin = "Wǒmen dōu shēnghuó zài dìqiú shàng.",
        targetTranslation = "Kita semua hidup di atas bumi.",
        correctAnswer = "Kita semua hidup di atas bumi.",
        audioToSpeak = "我们都生活在地球上。",
        options = listOf(
            "Kita semua hidup di atas bumi.",
            "Semua orang punya pendapat berbeda tentang hal ini.",
            "Tolong kamu jelaskan lagi secara rinci.",
            "Kamu melakukannya dengan sangat hebat!"
        )
    ),

    Exercise(
        id = "u79_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 衣服 挂 外面 晒阳光。",
        targetPinyin = "Qǐng bǎ yīfu guà wàimiàn shàiyángguāng.",
        targetTranslation = "Tolong gantung baju di luar untuk dijemur di bawah sinar matahari.",
        correctAnswer = "Tolong gantung baju di luar untuk dijemur di bawah sinar matahari.",
        illustrationRes = 0,
        audioToSpeak = "请把衣服挂外面晒阳光。",
        options = listOf(
            "Tolong gantung baju di luar untuk dijemur di bawah sinar matahari.",
            "Di dinding tergantung sebuah lukisan.",
            "Kita semua hidup di atas bumi.",
            "Film ini sangat membosankan."
        )
    ),

    Exercise(
        id = "u79_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita semua hidup di atas bumi.",
        targetHanzi = "我们 都 生活 在 地球 上。",
        targetPinyin = "Wǒmen dōu shēnghuó zài dìqiú shàng.",
        wordChips = listOf("我们:Wǒmen", "上。:shàng.", "地球:dìqiú", "在:zài", "都:dōu", "生活:shēnghuó"),
        correctAnswer = "我们,都,生活,在,地球,上。",
        illustrationRes = 0,
        audioToSpeak = "我们都生活在地球上。"
    ),

    Exercise(
        id = "u79_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong gantung baju di luar untuk dijemur di bawah sinar matahari.",
        targetHanzi = "请 把 衣服 挂 外面 晒阳光。",
        targetPinyin = "Qǐng bǎ yīfu guà wàimiàn shàiyángguāng.",
        wordChips = listOf("外面:wàimiàn", "把:bǎ", "请:Qǐng", "晒阳光。:shàiyángguāng.", "挂:guà", "衣服:yīfu"),
        correctAnswer = "请,把,衣服,挂,外面,晒阳光。",
        audioToSpeak = "请把衣服挂外面晒阳光。"
    )
)
