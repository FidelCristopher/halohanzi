package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab56Stage3Part1Exercises = listOf(
    Exercise(
        id = "u56_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "母亲很忙。",
        targetPinyin = "Mǔqīn hěn máng.",
        targetTranslation = "Ibu sangat sibuk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "母亲:Mǔqīn", "忙。:máng."),
        correctAnswer = "母亲,很,忙。",
        audioToSpeak = "母亲很忙。"
    ),
    Exercise(
        id = "u56_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她们是母女。",
        targetPinyin = "Tāmen shì mǔnǚ.",
        targetTranslation = "Mereka adalah ibu dan putri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("母女。:mǔnǚ.", "她们:Tāmen", "是:shì"),
        correctAnswer = "她们,是,母女。",
        audioToSpeak = "她们是母女。"
    ),
    Exercise(
        id = "u56_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "母亲很忙。",
        targetPinyin = "Mǔqīn hěn máng.",
        targetTranslation = "Ibu sangat sibuk.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("母亲:Mǔqīn", "忙。:máng.", "很:hěn", "母女。:mǔnǚ."),
        correctAnswer = "母亲,忙。",
        audioToSpeak = "母亲很忙。"
    ),
    Exercise(
        id = "u56_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她们是母女。",
        targetPinyin = "Tāmen shì mǔnǚ.",
        targetTranslation = "Mereka adalah ibu dan putri.",
        sentenceWithBlank = "____ 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她们:Tāmen", "母女。:mǔnǚ.", "是:shì", "很:hěn"),
        correctAnswer = "她们,母女。",
        audioToSpeak = "她们是母女。"
    ),
    Exercise(
        id = "u56_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母亲",
        targetPinyin = "mǔqīn",
        targetTranslation = "Ibu",
        correctAnswer = "Ibu",
        audioToSpeak = "母亲",
        pictureOptions = listOf(
            PictureOption("u56_s3_p1_opt1_1", "Ibu", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u56_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u56_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u56_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母子",
        targetPinyin = "mǔzǐ",
        targetTranslation = "Ibu dan putra",
        correctAnswer = "Ibu dan putra",
        audioToSpeak = "母子",
        pictureOptions = listOf(
            PictureOption("u56_s3_p1_opt2_1", "Ibu dan putra", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u56_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u56_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u56_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母女",
        targetPinyin = "mǔnǚ",
        targetTranslation = "Ibu dan putri",
        correctAnswer = "Ibu dan putri",
        audioToSpeak = "母女",
        pictureOptions = listOf(
            PictureOption("u56_s3_p1_q3_pc1_opt1", "Ibu dan putri", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u56_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u56_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u56_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s3_p1_m3_1", "母亲", "mǔqīn", "Ibu"),
            MatchPairItem("u56_s3_p1_m3_2", "母子", "mǔzǐ", "Ibu dan putra"),
            MatchPairItem("u56_s3_p1_m3_3", "母女", "mǔnǚ", "Ibu dan putri")
        )
    ),

    Exercise(
        id = "u56_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu",
        sentenceWithBlank = "母亲 (________)",
        targetHanzi = "母亲",
        targetPinyin = "mǔqīn",
        correctAnswer = "muqin",
        keyboardKeys = listOf("m", "u", "q", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "母亲"
    ),

    Exercise(
        id = "u56_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu dan putra",
        sentenceWithBlank = "母子 (________)",
        targetHanzi = "母子",
        targetPinyin = "mǔzǐ",
        correctAnswer = "muzi",
        keyboardKeys = listOf("m", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "母子"
    ),

    Exercise(
        id = "u56_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "母亲 很 忙。",
        targetPinyin = "Mǔqīn hěn máng.",
        targetTranslation = "Ibu sangat sibuk.",
        correctAnswer = "Ibu sangat sibuk.",
        audioToSpeak = "母亲很忙。",
        options = listOf(
            "Ibu sangat sibuk.",
            "Ayah setiap hari menemani putranya mengobrol.",
            "Mereka adalah ibu dan putri.",
            "Ibu dan putra itu pulang bersama."
        )
    ),

    Exercise(
        id = "u56_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她们 是 母女。",
        targetPinyin = "Tāmen shì mǔnǚ.",
        targetTranslation = "Mereka adalah ibu dan putri.",
        correctAnswer = "Mereka adalah ibu dan putri.",
        illustrationRes = 0,
        audioToSpeak = "她们是母女。",
        options = listOf(
            "Mereka adalah ibu dan putri.",
            "Gadis itu sangat baik.",
            "Saya pergi mengunjungi kerabat.",
            "Guru ingin bertemu orang tua murid."
        )
    ),

    Exercise(
        id = "u56_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu sangat sibuk.",
        targetHanzi = "母亲 很 忙。",
        targetPinyin = "Mǔqīn hěn máng.",
        wordChips = listOf("很:hěn", "母亲:Mǔqīn", "忙。:máng."),
        correctAnswer = "母亲,很,忙。",
        illustrationRes = 0,
        audioToSpeak = "母亲很忙。"
    ),

    Exercise(
        id = "u56_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka adalah ibu dan putri.",
        targetHanzi = "她们 是 母女。",
        targetPinyin = "Tāmen shì mǔnǚ.",
        wordChips = listOf("母女。:mǔnǚ.", "她们:Tāmen", "是:shì"),
        correctAnswer = "她们,是,母女。",
        audioToSpeak = "她们是母女。"
    )
)

val bab56Stage3Part2Exercises = listOf(
    Exercise(
        id = "u56_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母子",
        targetPinyin = "mǔzǐ",
        targetTranslation = "Ibu dan putra",
        correctAnswer = "Ibu dan putra",
        audioToSpeak = "母子",
        pictureOptions = listOf(
            PictureOption("u56_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u56_s3_p2_opt1_1", "Ibu dan putra", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u56_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u56_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母女",
        targetPinyin = "mǔnǚ",
        targetTranslation = "Ibu dan putri",
        correctAnswer = "Ibu dan putri",
        audioToSpeak = "母女",
        pictureOptions = listOf(
            PictureOption("u56_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u56_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u56_s3_p2_opt2_1", "Ibu dan putri", "", R.drawable.art_rel_aunt, true),
            PictureOption("u56_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u56_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母亲",
        targetPinyin = "mǔqīn",
        targetTranslation = "Ibu",
        correctAnswer = "Ibu",
        audioToSpeak = "母亲",
        pictureOptions = listOf(
            PictureOption("u56_s3_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u56_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u56_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u56_s3_p2_q3_pc1_opt1", "Ibu", "", R.drawable.art_rel_aunt, true)
        )
    ),
    Exercise(
        id = "u56_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u56_s3_p2_m3_1", "母亲", "mǔqīn", "Ibu"),
            MatchPairItem("u56_s3_p2_m3_2", "母子", "mǔzǐ", "Ibu dan putra"),
            MatchPairItem("u56_s3_p2_m3_3", "母女", "mǔnǚ", "Ibu dan putri")
        )
    ),

    Exercise(
        id = "u56_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu dan putra",
        sentenceWithBlank = "母子 (________)",
        targetHanzi = "母子",
        targetPinyin = "mǔzǐ",
        correctAnswer = "muzi",
        keyboardKeys = listOf("m", "u", "z", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "母子"
    ),

    Exercise(
        id = "u56_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ibu dan putri",
        sentenceWithBlank = "母女 (________)",
        targetHanzi = "母女",
        targetPinyin = "mǔnǚ",
        correctAnswer = "munu",
        keyboardKeys = listOf("m", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "母女"
    ),

    Exercise(
        id = "u56_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 母子 一起 回家。",
        targetPinyin = "Tāmen mǔzǐ yìqǐ huíjiā.",
        targetTranslation = "Ibu dan putra itu pulang bersama.",
        correctAnswer = "Ibu dan putra itu pulang bersama.",
        audioToSpeak = "他们母子一起回家。",
        options = listOf(
            "Ibu dan putra itu pulang bersama.",
            "Ibu sangat sibuk.",
            "Mereka adalah ibu dan putri.",
            "Saya sangat menyayangi ibu saya."
        )
    ),

    Exercise(
        id = "u56_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 非常 爱 我 的 母亲。",
        targetPinyin = "Wǒ fēicháng ài wǒ de mǔqīn.",
        targetTranslation = "Saya sangat menyayangi ibu saya.",
        correctAnswer = "Saya sangat menyayangi ibu saya.",
        illustrationRes = 0,
        audioToSpeak = "我非常爱我的母亲。",
        options = listOf(
            "Saya sangat menyayangi ibu saya.",
            "Saya pergi mengunjungi kerabat.",
            "Guru ingin bertemu orang tua murid.",
            "Hari ini banyak kerabat datang ke rumah kami."
        )
    ),

    Exercise(
        id = "u56_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu dan putra itu pulang bersama.",
        targetHanzi = "他们 母子 一起 回家。",
        targetPinyin = "Tāmen mǔzǐ yìqǐ huíjiā.",
        wordChips = listOf("母子:mǔzǐ", "回家。:huíjiā.", "一起:yìqǐ", "他们:Tāmen"),
        correctAnswer = "他们,母子,一起,回家。",
        illustrationRes = 0,
        audioToSpeak = "他们母子一起回家。"
    ),

    Exercise(
        id = "u56_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat menyayangi ibu saya.",
        targetHanzi = "我 非常 爱 我 的 母亲。",
        targetPinyin = "Wǒ fēicháng ài wǒ de mǔqīn.",
        wordChips = listOf("爱:ài", "母亲。:mǔqīn.", "我:wǒ", "我:Wǒ", "的:de", "非常:fēicháng"),
        correctAnswer = "我,非常,爱,我,的,母亲。",
        audioToSpeak = "我非常爱我的母亲。"
    )
)
