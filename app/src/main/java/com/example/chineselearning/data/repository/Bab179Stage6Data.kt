package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage6Part1Exercises = listOf(
    Exercise(
        id = "u179_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气较热。",
        targetPinyin = "Jīntiān tiānqì jiào rè.",
        targetTranslation = "Cuaca hari ini cukup panas.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("较:jiào", "热。:rè.", "今天:Jīntiān", "天气:tiānqì"),
        correctAnswer = "今天,天气,较,热。",
        audioToSpeak = "今天天气较热。"
    ),
    Exercise(
        id = "u179_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "其余的人都来了。",
        targetPinyin = "Qíyú de rén dōu láile.",
        targetTranslation = "Orang-orang lainnya semuanya sudah datang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人:rén", "都:dōu", "来了。:láile.", "其余:Qíyú", "的:de"),
        correctAnswer = "其余,的,人,都,来了。",
        audioToSpeak = "其余的人都来了。"
    ),
    Exercise(
        id = "u179_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气较热。",
        targetPinyin = "Jīntiān tiānqì jiào rè.",
        targetTranslation = "Cuaca hari ini cukup panas.",
        sentenceWithBlank = "____ 天气 较 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "热。:rè.", "较:jiào", "天气:tiānqì"),
        correctAnswer = "今天,热。",
        audioToSpeak = "今天天气较热。"
    ),
    Exercise(
        id = "u179_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "其余的人都来了。",
        targetPinyin = "Qíyú de rén dōu láile.",
        targetTranslation = "Orang-orang lainnya semuanya sudah datang.",
        sentenceWithBlank = "____ 的 人 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("其余:Qíyú", "来了。:láile.", "人:rén", "都:dōu"),
        correctAnswer = "其余,来了。",
        audioToSpeak = "其余的人都来了。"
    ),
    Exercise(
        id = "u179_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "较",
        targetPinyin = "jiào",
        targetTranslation = "cukup, relatif, agak",
        correctAnswer = "cukup, relatif, agak",
        audioToSpeak = "较",
        pictureOptions = listOf(
            PictureOption("u179_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u179_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u179_s6_p1_opt1_1", "cukup, relatif, agak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u179_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其",
        targetPinyin = "qí",
        targetTranslation = "-nya, itu, tersebut",
        correctAnswer = "-nya, itu, tersebut",
        audioToSpeak = "其",
        pictureOptions = listOf(
            PictureOption("u179_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u179_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s6_p1_opt2_1", "-nya, itu, tersebut", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u179_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其余",
        targetPinyin = "qíyú",
        targetTranslation = "sisanya, yang lainnya",
        correctAnswer = "sisanya, yang lainnya",
        audioToSpeak = "其余",
        pictureOptions = listOf(
            PictureOption("u179_s6_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u179_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s6_p1_q3_pc1_opt3", "sisanya, yang lainnya", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u179_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s6_p1_m3_1", "较", "jiào", "cukup, relatif, agak"),
            MatchPairItem("u179_s6_p1_m3_2", "其", "qí", "-nya, itu, tersebut"),
            MatchPairItem("u179_s6_p1_m3_3", "其余", "qíyú", "sisanya, yang lainnya")
        )
    ),

    Exercise(
        id = "u179_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup, relatif, agak",
        sentenceWithBlank = "较 (________)",
        targetHanzi = "较",
        targetPinyin = "jiào",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "较"
    ),

    Exercise(
        id = "u179_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "-nya, itu, tersebut",
        sentenceWithBlank = "其 (________)",
        targetHanzi = "其",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "其"
    ),

    Exercise(
        id = "u179_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 较 热。",
        targetPinyin = "Jīntiān tiānqì jiào rè.",
        targetTranslation = "Cuaca hari ini cukup panas.",
        correctAnswer = "Cuaca hari ini cukup panas.",
        audioToSpeak = "今天天气较热。",
        options = listOf(
            "Cuaca hari ini cukup panas.",
            "Olahraga dapat memperkuat daya tahan tubuh.",
            "Intensitas olahraga hari ini sangat besar.",
            "Banyak berlatih dapat memperkuat rasa percaya diri kita."
        )
    ),

    Exercise(
        id = "u179_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "其余 的 人 都 来了。",
        targetPinyin = "Qíyú de rén dōu láile.",
        targetTranslation = "Orang-orang lainnya semuanya sudah datang.",
        correctAnswer = "Orang-orang lainnya semuanya sudah datang.",
        illustrationRes = 0,
        audioToSpeak = "其余的人都来了。",
        options = listOf(
            "Orang-orang lainnya semuanya sudah datang.",
            "Cuaca hari ini cukup panas.",
            "Toko ini cukup dekat dari stasiun kereta bawah tanah.",
            "Di antaranya dua buah apel berwarna merah."
        )
    ),

    Exercise(
        id = "u179_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini cukup panas.",
        targetHanzi = "今天 天气 较 热。",
        targetPinyin = "Jīntiān tiānqì jiào rè.",
        wordChips = listOf("较:jiào", "热。:rè.", "今天:Jīntiān", "天气:tiānqì"),
        correctAnswer = "今天,天气,较,热。",
        illustrationRes = 0,
        audioToSpeak = "今天天气较热。"
    ),

    Exercise(
        id = "u179_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang-orang lainnya semuanya sudah datang.",
        targetHanzi = "其余 的 人 都 来了。",
        targetPinyin = "Qíyú de rén dōu láile.",
        wordChips = listOf("人:rén", "都:dōu", "来了。:láile.", "其余:Qíyú", "的:de"),
        correctAnswer = "其余,的,人,都,来了。",
        audioToSpeak = "其余的人都来了。"
    )
)

val bab179Stage6Part2Exercises = listOf(
    Exercise(
        id = "u179_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其",
        targetPinyin = "qí",
        targetTranslation = "-nya, itu, tersebut",
        correctAnswer = "-nya, itu, tersebut",
        audioToSpeak = "其",
        pictureOptions = listOf(
            PictureOption("u179_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u179_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u179_s6_p2_opt1_1", "-nya, itu, tersebut", "", R.drawable.art_digi_internet, true),
            PictureOption("u179_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u179_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其余",
        targetPinyin = "qíyú",
        targetTranslation = "sisanya, yang lainnya",
        correctAnswer = "sisanya, yang lainnya",
        audioToSpeak = "其余",
        pictureOptions = listOf(
            PictureOption("u179_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s6_p2_opt2_1", "sisanya, yang lainnya", "", R.drawable.art_digi_internet, true),
            PictureOption("u179_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u179_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "较",
        targetPinyin = "jiào",
        targetTranslation = "cukup, relatif, agak",
        correctAnswer = "cukup, relatif, agak",
        audioToSpeak = "较",
        pictureOptions = listOf(
            PictureOption("u179_s6_p2_q3_pc1_opt2", "cukup, relatif, agak", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u179_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u179_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u179_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s6_p2_m3_1", "较", "jiào", "cukup, relatif, agak"),
            MatchPairItem("u179_s6_p2_m3_2", "其", "qí", "-nya, itu, tersebut"),
            MatchPairItem("u179_s6_p2_m3_3", "其余", "qíyú", "sisanya, yang lainnya")
        )
    ),

    Exercise(
        id = "u179_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "-nya, itu, tersebut",
        sentenceWithBlank = "其 (________)",
        targetHanzi = "其",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "其"
    ),

    Exercise(
        id = "u179_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sisanya, yang lainnya",
        sentenceWithBlank = "其余 (________)",
        targetHanzi = "其余",
        targetPinyin = "qíyú",
        correctAnswer = "qiyu",
        keyboardKeys = listOf("q", "i", "y", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "其余"
    ),

    Exercise(
        id = "u179_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店 离 地铁站 较 近。",
        targetPinyin = "Zhèjiā diàn lí dìtiězhàn jiào jìn.",
        targetTranslation = "Toko ini cukup dekat dari stasiun kereta bawah tanah.",
        correctAnswer = "Toko ini cukup dekat dari stasiun kereta bawah tanah.",
        audioToSpeak = "这家店离地铁站较近。",
        options = listOf(
            "Toko ini cukup dekat dari stasiun kereta bawah tanah.",
            "Intensitas olahraga hari ini sangat besar.",
            "Banyak berlatih dapat memperkuat rasa percaya diri kita.",
            "Pemandangan di sana amat sangat indah."
        )
    ),

    Exercise(
        id = "u179_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "其中 两个 苹果 是 红 的。",
        targetPinyin = "Qízhōng liǎnggè píngguǒ shì hóng de.",
        targetTranslation = "Di antaranya dua buah apel berwarna merah.",
        correctAnswer = "Di antaranya dua buah apel berwarna merah.",
        illustrationRes = 0,
        audioToSpeak = "其中两个苹果是红的。",
        options = listOf(
            "Di antaranya dua buah apel berwarna merah.",
            "Orang-orang lainnya semuanya sudah datang.",
            "Toko ini cukup dekat dari stasiun kereta bawah tanah.",
            "Kakak laki-laki sudah punya SIM."
        )
    ),

    Exercise(
        id = "u179_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini cukup dekat dari stasiun kereta bawah tanah.",
        targetHanzi = "这家 店 离 地铁站 较 近。",
        targetPinyin = "Zhèjiā diàn lí dìtiězhàn jiào jìn.",
        wordChips = listOf("地铁站:dìtiězhàn", "这家:Zhèjiā", "较:jiào", "近。:jìn.", "店:diàn", "离:lí"),
        correctAnswer = "这家,店,离,地铁站,较,近。",
        illustrationRes = 0,
        audioToSpeak = "这家店离地铁站较近。"
    ),

    Exercise(
        id = "u179_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di antaranya dua buah apel berwarna merah.",
        targetHanzi = "其中 两个 苹果 是 红 的。",
        targetPinyin = "Qízhōng liǎnggè píngguǒ shì hóng de.",
        wordChips = listOf("其中:Qízhōng", "两个:liǎnggè", "红:hóng", "苹果:píngguǒ", "的。:de.", "是:shì"),
        correctAnswer = "其中,两个,苹果,是,红,的。",
        audioToSpeak = "其中两个苹果是红的。"
    )
)
