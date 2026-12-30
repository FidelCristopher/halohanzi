package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage4Part1Exercises = listOf(
    Exercise(
        id = "u172_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "闭幕式非常精彩。",
        targetPinyin = "Bìmùshì fēicháng jīngcǎi.",
        targetTranslation = "Upacara penutupannya sangat meriah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("精彩。:jīngcǎi.", "闭幕式:Bìmùshì", "非常:fēicháng"),
        correctAnswer = "闭幕式,非常,精彩。",
        audioToSpeak = "闭幕式非常精彩。"
    ),
    Exercise(
        id = "u172_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家称他老师。",
        targetPinyin = "Dàjiā chēng tā lǎoshī.",
        targetTranslation = "Semua orang memanggilnya guru.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("称:chēng", "他:tā", "老师。:lǎoshī.", "大家:Dàjiā"),
        correctAnswer = "大家,称,他,老师。",
        audioToSpeak = "大家称他老师。"
    ),
    Exercise(
        id = "u172_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "闭幕式非常精彩。",
        targetPinyin = "Bìmùshì fēicháng jīngcǎi.",
        targetTranslation = "Upacara penutupannya sangat meriah.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("闭幕式:Bìmùshì", "精彩。:jīngcǎi.", "非常:fēicháng", "称:chēng"),
        correctAnswer = "闭幕式,精彩。",
        audioToSpeak = "闭幕式非常精彩。"
    ),
    Exercise(
        id = "u172_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家称他老师。",
        targetPinyin = "Dàjiā chēng tā lǎoshī.",
        targetTranslation = "Semua orang memanggilnya guru.",
        sentenceWithBlank = "____ 称 他 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "老师。:lǎoshī.", "称:chēng", "他:tā"),
        correctAnswer = "大家,老师。",
        audioToSpeak = "大家称他老师。"
    ),
    Exercise(
        id = "u172_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲话",
        targetPinyin = "jiǎnghuà",
        targetTranslation = "Pidato / berbicara",
        correctAnswer = "Pidato / berbicara",
        audioToSpeak = "讲话",
        pictureOptions = listOf(
            PictureOption("u172_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u172_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s4_p1_opt1_1", "Pidato / berbicara", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u172_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闭幕式",
        targetPinyin = "bìmùshì",
        targetTranslation = "Upacara penutupan",
        correctAnswer = "Upacara penutupan",
        audioToSpeak = "闭幕式",
        pictureOptions = listOf(
            PictureOption("u172_s4_p1_opt2_1", "Upacara penutupan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u172_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u172_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u172_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u172_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称",
        targetPinyin = "chēng",
        targetTranslation = "Menyebut / memanggil",
        correctAnswer = "Menyebut / memanggil",
        audioToSpeak = "称",
        pictureOptions = listOf(
            PictureOption("u172_s4_p1_q3_pc1_opt3", "Menyebut / memanggil", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u172_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u172_s4_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u172_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s4_p1_m3_1", "讲话", "jiǎnghuà", "Pidato / berbicara"),
            MatchPairItem("u172_s4_p1_m3_2", "闭幕式", "bìmùshì", "Upacara penutupan"),
            MatchPairItem("u172_s4_p1_m3_3", "称", "chēng", "Menyebut / memanggil")
        )
    ),

    Exercise(
        id = "u172_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pidato / berbicara",
        sentenceWithBlank = "讲话 (________)",
        targetHanzi = "讲话",
        targetPinyin = "jiǎnghuà",
        correctAnswer = "jianghua",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "h", "u", "e", "o", "s", "t", "l"),
        audioToSpeak = "讲话"
    ),

    Exercise(
        id = "u172_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Upacara penutupan",
        sentenceWithBlank = "闭幕式 (________)",
        targetHanzi = "闭幕式",
        targetPinyin = "bìmùshì",
        correctAnswer = "bimushi",
        keyboardKeys = listOf("b", "i", "m", "u", "s", "h", "a", "e", "o", "n", "g", "t"),
        audioToSpeak = "闭幕式"
    ),

    Exercise(
        id = "u172_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "闭幕式 非常 精彩。",
        targetPinyin = "Bìmùshì fēicháng jīngcǎi.",
        targetTranslation = "Upacara penutupannya sangat meriah.",
        correctAnswer = "Upacara penutupannya sangat meriah.",
        audioToSpeak = "闭幕式非常精彩。",
        options = listOf(
            "Upacara penutupannya sangat meriah.",
            "Saya menggantikan dia pergi.",
            "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
            "Tolong serahkan buku itu kepada guru."
        )
    ),

    Exercise(
        id = "u172_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 称 他 老师。",
        targetPinyin = "Dàjiā chēng tā lǎoshī.",
        targetTranslation = "Semua orang memanggilnya guru.",
        correctAnswer = "Semua orang memanggilnya guru.",
        illustrationRes = 0,
        audioToSpeak = "大家称他老师。",
        options = listOf(
            "Semua orang memanggilnya guru.",
            "Pidatonya sederhana sekaligus jelas.",
            "Saya suka musik modern.",
            "Kota ini sangat modern."
        )
    ),

    Exercise(
        id = "u172_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Upacara penutupannya sangat meriah.",
        targetHanzi = "闭幕式 非常 精彩。",
        targetPinyin = "Bìmùshì fēicháng jīngcǎi.",
        wordChips = listOf("精彩。:jīngcǎi.", "闭幕式:Bìmùshì", "非常:fēicháng"),
        correctAnswer = "闭幕式,非常,精彩。",
        illustrationRes = 0,
        audioToSpeak = "闭幕式非常精彩。"
    ),

    Exercise(
        id = "u172_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang memanggilnya guru.",
        targetHanzi = "大家 称 他 老师。",
        targetPinyin = "Dàjiā chēng tā lǎoshī.",
        wordChips = listOf("称:chēng", "他:tā", "老师。:lǎoshī.", "大家:Dàjiā"),
        correctAnswer = "大家,称,他,老师。",
        audioToSpeak = "大家称他老师。"
    )
)

val bab172Stage4Part2Exercises = listOf(
    Exercise(
        id = "u172_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闭幕式",
        targetPinyin = "bìmùshì",
        targetTranslation = "Upacara penutupan",
        correctAnswer = "Upacara penutupan",
        audioToSpeak = "闭幕式",
        pictureOptions = listOf(
            PictureOption("u172_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u172_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s4_p2_opt1_1", "Upacara penutupan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u172_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u172_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称",
        targetPinyin = "chēng",
        targetTranslation = "Menyebut / memanggil",
        correctAnswer = "Menyebut / memanggil",
        audioToSpeak = "称",
        pictureOptions = listOf(
            PictureOption("u172_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u172_s4_p2_opt2_1", "Menyebut / memanggil", "", R.drawable.art_etq_bow, true),
            PictureOption("u172_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u172_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲话",
        targetPinyin = "jiǎnghuà",
        targetTranslation = "Pidato / berbicara",
        correctAnswer = "Pidato / berbicara",
        audioToSpeak = "讲话",
        pictureOptions = listOf(
            PictureOption("u172_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u172_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u172_s4_p2_q3_pc1_opt3", "Pidato / berbicara", "", R.drawable.art_body_mouth, true),
            PictureOption("u172_s4_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u172_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s4_p2_m3_1", "讲话", "jiǎnghuà", "Pidato / berbicara"),
            MatchPairItem("u172_s4_p2_m3_2", "闭幕式", "bìmùshì", "Upacara penutupan"),
            MatchPairItem("u172_s4_p2_m3_3", "称", "chēng", "Menyebut / memanggil")
        )
    ),

    Exercise(
        id = "u172_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Upacara penutupan",
        sentenceWithBlank = "闭幕式 (________)",
        targetHanzi = "闭幕式",
        targetPinyin = "bìmùshì",
        correctAnswer = "bimushi",
        keyboardKeys = listOf("b", "i", "m", "u", "s", "h", "a", "e", "o", "n", "g", "t"),
        audioToSpeak = "闭幕式"
    ),

    Exercise(
        id = "u172_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyebut / memanggil",
        sentenceWithBlank = "称 (________)",
        targetHanzi = "称",
        targetPinyin = "chēng",
        correctAnswer = "cheng",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "称"
    ),

    Exercise(
        id = "u172_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校长 在 闭幕式 上 发表 讲话。",
        targetPinyin = "Xiàozhǎng zài bìmùshì shàng fābiǎo jiǎnghuà.",
        targetTranslation = "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
        correctAnswer = "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
        audioToSpeak = "校长在闭幕式上发表讲话。",
        options = listOf(
            "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
            "Senyuman dapat menyampaikan kebahagiaan dan keramahan.",
            "Tolong serahkan buku itu kepada guru.",
            "Upacara penutupannya sangat meriah."
        )
    ),

    Exercise(
        id = "u172_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 的 讲话 简单 又 清楚。",
        targetPinyin = "Tā de jiǎnghuà jiǎndān yòu qīngchu.",
        targetTranslation = "Pidatonya sederhana sekaligus jelas.",
        correctAnswer = "Pidatonya sederhana sekaligus jelas.",
        illustrationRes = 0,
        audioToSpeak = "他的讲话简单又清楚。",
        options = listOf(
            "Pidatonya sederhana sekaligus jelas.",
            "Saya suka musik modern.",
            "Kota ini sangat modern.",
            "Saya sedang belajar sejarah modern awal Tiongkok."
        )
    ),

    Exercise(
        id = "u172_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kepala sekolah menyampaikan pidato pada upacara penutupan.",
        targetHanzi = "校长 在 闭幕式 上 发表 讲话。",
        targetPinyin = "Xiàozhǎng zài bìmùshì shàng fābiǎo jiǎnghuà.",
        wordChips = listOf("校长:Xiàozhǎng", "上:shàng", "在:zài", "讲话。:jiǎnghuà.", "发表:fābiǎo", "闭幕式:bìmùshì"),
        correctAnswer = "校长,在,闭幕式,上,发表,讲话。",
        illustrationRes = 0,
        audioToSpeak = "校长在闭幕式上发表讲话。"
    ),

    Exercise(
        id = "u172_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pidatonya sederhana sekaligus jelas.",
        targetHanzi = "他 的 讲话 简单 又 清楚。",
        targetPinyin = "Tā de jiǎnghuà jiǎndān yòu qīngchu.",
        wordChips = listOf("又:yòu", "他:Tā", "清楚。:qīngchu.", "讲话:jiǎnghuà", "的:de", "简单:jiǎndān"),
        correctAnswer = "他,的,讲话,简单,又,清楚。",
        audioToSpeak = "他的讲话简单又清楚。"
    )
)
