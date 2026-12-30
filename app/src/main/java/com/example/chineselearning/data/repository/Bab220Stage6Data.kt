package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage6Part1Exercises = listOf(
    Exercise(
        id = "u220_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个个体都有自己独特的闪光点",
        targetPinyin = "Měige gètǐ dōu yǒu zìjǐ dútè de shǎnguāngdiǎn",
        targetTranslation = "Setiap individu memiliki keistimewaan uniknya sendiri.",
        dialogueSpeakerText = "年轻的士兵们在烈日下刻苦训练",
        dialogueSpeakerPinyin = "Niánqīng de shìbīng men zài lièrì xià kèkǔ xùnliàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "个体:gètǐ", "自己:zìjǐ", "每个:Měige", "有:yǒu", "闪光点:shǎnguāngdiǎn", "都:dōu", "独特:dútè"),
        correctAnswer = "每个,个体,都,有,自己,独特,的,闪光点",
        audioToSpeak = "每个个体都有自己独特的闪光点"
    ),
    Exercise(
        id = "u220_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "年轻的士兵们在烈日下刻苦训练",
        targetPinyin = "Niánqīng de shìbīng men zài lièrì xià kèkǔ xùnliàn",
        targetTranslation = "Para prajurit muda berlatih keras di bawah terik matahari.",
        dialogueSpeakerText = "每个个体都有自己独特的闪光点",
        dialogueSpeakerPinyin = "Měige gètǐ dōu yǒu zìjǐ dútè de shǎnguāngdiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("刻苦:kèkǔ", "下:xià", "烈日:lièrì", "在:zài", "年轻:Niánqīng", "们:men", "训练:xùnliàn", "的:de", "士兵:shìbīng"),
        correctAnswer = "年轻,的,士兵,们,在,烈日,下,刻苦,训练",
        audioToSpeak = "年轻的士兵们在烈日下刻苦训练"
    ),
    Exercise(
        id = "u220_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个个体都有自己独特的闪光点",
        targetPinyin = "Měige gètǐ dōu yǒu zìjǐ dútè de shǎnguāngdiǎn",
        targetTranslation = "Setiap individu memiliki keistimewaan uniknya sendiri.",
        sentenceWithBlank = "____ 个体 都 有 自己 独特 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个:Měige", "闪光点:shǎnguāngdiǎn", "的:de", "个体:gètǐ"),
        correctAnswer = "每个,闪光点",
        audioToSpeak = "每个个体都有自己独特的闪光点"
    ),
    Exercise(
        id = "u220_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "年轻的士兵们在烈日下刻苦训练",
        targetPinyin = "Niánqīng de shìbīng men zài lièrì xià kèkǔ xùnliàn",
        targetTranslation = "Para prajurit muda berlatih keras di bawah terik matahari.",
        sentenceWithBlank = "____ 的 士兵 们 在 烈日 下 刻苦 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("年轻:Niánqīng", "训练:xùnliàn", "刻苦:kèkǔ", "下:xià"),
        correctAnswer = "年轻,训练",
        audioToSpeak = "年轻的士兵们在烈日下刻苦训练"
    ),
    Exercise(
        id = "u220_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个体",
        targetPinyin = "gètǐ",
        targetTranslation = "individu / perorangan",
        correctAnswer = "individu / perorangan",
        audioToSpeak = "个体",
        pictureOptions = listOf(
            PictureOption("u220_s6_p1_opt1_1", "individu / perorangan", "", R.drawable.art_person_single, true),
            PictureOption("u220_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u220_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u220_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u220_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "士兵",
        targetPinyin = "shìbīng",
        targetTranslation = "prajurit / serdadu",
        correctAnswer = "prajurit / serdadu",
        audioToSpeak = "士兵",
        pictureOptions = listOf(
            PictureOption("u220_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u220_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u220_s6_p1_opt2_1", "prajurit / serdadu", "", R.drawable.art_person_single, true),
            PictureOption("u220_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u220_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酷",
        targetPinyin = "kù",
        targetTranslation = "keren",
        correctAnswer = "keren",
        audioToSpeak = "酷",
        pictureOptions = listOf(
            PictureOption("u220_s6_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u220_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u220_s6_p1_q3_pc1_opt3", "keren", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u220_s6_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u220_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s6_p1_m3_1", "个体", "gètǐ", "individu / perorangan"),
            MatchPairItem("u220_s6_p1_m3_2", "士兵", "shìbīng", "prajurit / serdadu"),
            MatchPairItem("u220_s6_p1_m3_3", "酷", "kù", "keren")
        )
    ),

    Exercise(
        id = "u220_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "individu / perorangan",
        sentenceWithBlank = "个体 (________)",
        targetHanzi = "个体",
        targetPinyin = "gètǐ",
        correctAnswer = "geti",
        keyboardKeys = listOf("g", "e", "t", "i", "a", "o", "u", "n", "h", "s", "l", "m"),
        audioToSpeak = "个体"
    ),

    Exercise(
        id = "u220_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prajurit / serdadu",
        sentenceWithBlank = "士兵 (________)",
        targetHanzi = "士兵",
        targetPinyin = "shìbīng",
        correctAnswer = "shibing",
        keyboardKeys = listOf("s", "h", "i", "b", "n", "g", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "士兵"
    ),

    Exercise(
        id = "u220_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 个体 都 有 自己 独特 的 闪光点",
        targetPinyin = "Měige gètǐ dōu yǒu zìjǐ dútè de shǎnguāngdiǎn",
        targetTranslation = "Setiap individu memiliki keistimewaan uniknya sendiri.",
        correctAnswer = "Setiap individu memiliki keistimewaan uniknya sendiri.",
        audioToSpeak = "每个个体都有自己独特的闪光点",
        options = listOf(
            "Setiap individu memiliki keistimewaan uniknya sendiri.",
            "Detektif menemukan petunjuk kunci kasus dari lokasi.",
            "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
            "Petunjuk ini sangat membantu memecahkan teka-teki."
        )
    ),

    Exercise(
        id = "u220_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "年轻 的 士兵 们 在 烈日 下 刻苦 训练",
        targetPinyin = "Niánqīng de shìbīng men zài lièrì xià kèkǔ xùnliàn",
        targetTranslation = "Para prajurit muda berlatih keras di bawah terik matahari.",
        correctAnswer = "Para prajurit muda berlatih keras di bawah terik matahari.",
        illustrationRes = 0,
        audioToSpeak = "年轻的士兵们在烈日下刻苦训练",
        options = listOf(
            "Para prajurit muda berlatih keras di bawah terik matahari.",
            "Setiap individu memiliki keistimewaan uniknya sendiri.",
            "Skuter listrik baru milik kakak sungguh keren.",
            "Toko-toko kecil perorangan di jalanan menambah semarak kota."
        )
    ),

    Exercise(
        id = "u220_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap individu memiliki keistimewaan uniknya sendiri.",
        targetHanzi = "每个 个体 都 有 自己 独特 的 闪光点",
        targetPinyin = "Měige gètǐ dōu yǒu zìjǐ dútè de shǎnguāngdiǎn",
        wordChips = listOf("的:de", "个体:gètǐ", "自己:zìjǐ", "每个:Měige", "有:yǒu", "闪光点:shǎnguāngdiǎn", "都:dōu", "独特:dútè"),
        correctAnswer = "每个,个体,都,有,自己,独特,的,闪光点",
        illustrationRes = 0,
        audioToSpeak = "每个个体都有自己独特的闪光点"
    ),

    Exercise(
        id = "u220_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Para prajurit muda berlatih keras di bawah terik matahari.",
        targetHanzi = "年轻 的 士兵 们 在 烈日 下 刻苦 训练",
        targetPinyin = "Niánqīng de shìbīng men zài lièrì xià kèkǔ xùnliàn",
        wordChips = listOf("刻苦:kèkǔ", "下:xià", "烈日:lièrì", "在:zài", "年轻:Niánqīng", "们:men", "训练:xùnliàn", "的:de", "士兵:shìbīng"),
        correctAnswer = "年轻,的,士兵,们,在,烈日,下,刻苦,训练",
        audioToSpeak = "年轻的士兵们在烈日下刻苦训练"
    )
)

val bab220Stage6Part2Exercises = listOf(
    Exercise(
        id = "u220_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "士兵",
        targetPinyin = "shìbīng",
        targetTranslation = "prajurit / serdadu",
        correctAnswer = "prajurit / serdadu",
        audioToSpeak = "士兵",
        pictureOptions = listOf(
            PictureOption("u220_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u220_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u220_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u220_s6_p2_opt1_1", "prajurit / serdadu", "", R.drawable.art_person_single, true)
        )
    ),

    Exercise(
        id = "u220_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酷",
        targetPinyin = "kù",
        targetTranslation = "keren",
        correctAnswer = "keren",
        audioToSpeak = "酷",
        pictureOptions = listOf(
            PictureOption("u220_s6_p2_opt2_1", "keren", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u220_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u220_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u220_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u220_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "个体",
        targetPinyin = "gètǐ",
        targetTranslation = "individu / perorangan",
        correctAnswer = "individu / perorangan",
        audioToSpeak = "个体",
        pictureOptions = listOf(
            PictureOption("u220_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u220_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u220_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u220_s6_p2_q3_pc1_opt3", "individu / perorangan", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u220_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s6_p2_m3_1", "个体", "gètǐ", "individu / perorangan"),
            MatchPairItem("u220_s6_p2_m3_2", "士兵", "shìbīng", "prajurit / serdadu"),
            MatchPairItem("u220_s6_p2_m3_3", "酷", "kù", "keren")
        )
    ),

    Exercise(
        id = "u220_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prajurit / serdadu",
        sentenceWithBlank = "士兵 (________)",
        targetHanzi = "士兵",
        targetPinyin = "shìbīng",
        correctAnswer = "shibing",
        keyboardKeys = listOf("s", "h", "i", "b", "n", "g", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "士兵"
    ),

    Exercise(
        id = "u220_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keren",
        sentenceWithBlank = "酷 (________)",
        targetHanzi = "酷",
        targetPinyin = "kù",
        correctAnswer = "ku",
        keyboardKeys = listOf("k", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "酷"
    ),

    Exercise(
        id = "u220_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 新 买 的 这 辆 电动 滑板车 真 酷",
        targetPinyin = "Gēge xīn mǎi de zhè liàng diàndòng huábǎnchē zhēn kù",
        targetTranslation = "Skuter listrik baru milik kakak sungguh keren.",
        correctAnswer = "Skuter listrik baru milik kakak sungguh keren.",
        audioToSpeak = "哥哥新买的这辆电动滑板车真酷",
        options = listOf(
            "Skuter listrik baru milik kakak sungguh keren.",
            "Sepulang kerja ayo kita bersama-sama jalan ke toko buku dekat sini.",
            "Petunjuk ini sangat membantu memecahkan teka-teki.",
            "Lahan kosong di belakang kompleks diubah jadi lapangan basket."
        )
    ),

    Exercise(
        id = "u220_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "街头 那些 个体 小店 为 城市 增添 了 活力",
        targetPinyin = "Jiētóu nàxiē gètǐ xiǎodiàn wèi chéngshì zēngtiān le huólì",
        targetTranslation = "Toko-toko kecil perorangan di jalanan menambah semarak kota.",
        correctAnswer = "Toko-toko kecil perorangan di jalanan menambah semarak kota.",
        illustrationRes = 0,
        audioToSpeak = "街头那些个体小店为城市增添了活力",
        options = listOf(
            "Toko-toko kecil perorangan di jalanan menambah semarak kota.",
            "Para prajurit muda berlatih keras di bawah terik matahari.",
            "Skuter listrik baru milik kakak sungguh keren.",
            "Timun segar yang baru dipetik rasanya manis dan renyah."
        )
    ),

    Exercise(
        id = "u220_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Skuter listrik baru milik kakak sungguh keren.",
        targetHanzi = "哥哥 新 买 的 这 辆 电动 滑板车 真 酷",
        targetPinyin = "Gēge xīn mǎi de zhè liàng diàndòng huábǎnchē zhēn kù",
        wordChips = listOf("这:zhè", "辆:liàng", "买:mǎi", "真:zhēn", "电动:diàndòng", "新:xīn", "的:de", "滑板车:huábǎnchē", "酷:kù", "哥哥:Gēge"),
        correctAnswer = "哥哥,新,买,的,这,辆,电动,滑板车,真,酷",
        illustrationRes = 0,
        audioToSpeak = "哥哥新买的这辆电动滑板车真酷"
    ),

    Exercise(
        id = "u220_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko-toko kecil perorangan di jalanan menambah semarak kota.",
        targetHanzi = "街头 那些 个体 小店 为 城市 增添 了 活力",
        targetPinyin = "Jiētóu nàxiē gètǐ xiǎodiàn wèi chéngshì zēngtiān le huólì",
        wordChips = listOf("为:wèi", "个体:gètǐ", "城市:chéngshì", "街头:Jiētóu", "活力:huólì", "小店:xiǎodiàn", "增添:zēngtiān", "那些:nàxiē", "了:le"),
        correctAnswer = "街头,那些,个体,小店,为,城市,增添,了,活力",
        audioToSpeak = "街头那些个体小店为城市增添了活力"
    )
)
