package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab186Stage6Part1Exercises = listOf(
    Exercise(
        id = "u186_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店的蛋糕口感很细腻",
        targetPinyin = "Zhè jiā diàn de dàngāo kǒugǎn hěn xìnì",
        targetTranslation = "Tekstur kue toko ini sangat lembut.",
        dialogueSpeakerText = "弟弟从小就喜欢看动漫",
        dialogueSpeakerPinyin = "Dìdi cóngxiǎo jiù xǐhuan kàn dòngmàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "蛋糕:dàngāo", "家:jiā", "店:diàn", "细腻:xìnì", "口感:kǒugǎn", "很:hěn", "这:Zhè"),
        correctAnswer = "这,家,店,的,蛋糕,口感,很,细腻",
        audioToSpeak = "这家店的蛋糕口感很细腻"
    ),
    Exercise(
        id = "u186_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟从小就喜欢看动漫",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan kàn dòngmàn",
        targetTranslation = "Adik laki-laki sejak kecil suka menonton anime.",
        dialogueSpeakerText = "这家店的蛋糕口感很细腻",
        dialogueSpeakerPinyin = "Zhè jiā diàn de dàngāo kǒugǎn hěn xìnì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("动漫:dòngmàn", "从小:cóngxiǎo", "看:kàn", "喜欢:xǐhuan", "弟弟:Dìdi", "就:jiù"),
        correctAnswer = "弟弟,从小,就,喜欢,看,动漫",
        audioToSpeak = "弟弟从小就喜欢看动漫"
    ),
    Exercise(
        id = "u186_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店的蛋糕口感很细腻",
        targetPinyin = "Zhè jiā diàn de dàngāo kǒugǎn hěn xìnì",
        targetTranslation = "Tekstur kue toko ini sangat lembut.",
        sentenceWithBlank = "____ 家 店 的 蛋糕 口感 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "细腻:xìnì", "的:de", "蛋糕:dàngāo"),
        correctAnswer = "这,细腻",
        audioToSpeak = "这家店的蛋糕口感很细腻"
    ),
    Exercise(
        id = "u186_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟从小就喜欢看动漫",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan kàn dòngmàn",
        targetTranslation = "Adik laki-laki sejak kecil suka menonton anime.",
        sentenceWithBlank = "____ 从小 就 喜欢 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "动漫:dòngmàn", "从小:cóngxiǎo", "看:kàn"),
        correctAnswer = "弟弟,动漫",
        audioToSpeak = "弟弟从小就喜欢看动漫"
    ),
    Exercise(
        id = "u186_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口感",
        targetPinyin = "kǒugǎn",
        targetTranslation = "tekstur rasa di mulut",
        correctAnswer = "tekstur rasa di mulut",
        audioToSpeak = "口感",
        pictureOptions = listOf(
            PictureOption("u186_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u186_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u186_s6_p1_opt1_1", "tekstur rasa di mulut", "", R.drawable.art_food_restaurant, true),
            PictureOption("u186_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u186_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动漫",
        targetPinyin = "dòngmàn",
        targetTranslation = "anime / komik animasi",
        correctAnswer = "anime / komik animasi",
        audioToSpeak = "动漫",
        pictureOptions = listOf(
            PictureOption("u186_s6_p1_opt2_1", "anime / komik animasi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u186_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u186_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u186_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u186_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡片",
        targetPinyin = "kǎpiàn",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡片",
        pictureOptions = listOf(
            PictureOption("u186_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u186_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u186_s6_p1_q3_pc1_opt1", "kartu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u186_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u186_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s6_p1_m3_1", "口感", "kǒugǎn", "tekstur rasa di mulut"),
            MatchPairItem("u186_s6_p1_m3_2", "动漫", "dòngmàn", "anime / komik animasi"),
            MatchPairItem("u186_s6_p1_m3_3", "卡片", "kǎpiàn", "kartu")
        )
    ),

    Exercise(
        id = "u186_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tekstur rasa di mulut",
        sentenceWithBlank = "口感 (________)",
        targetHanzi = "口感",
        targetPinyin = "kǒugǎn",
        correctAnswer = "kougan",
        keyboardKeys = listOf("k", "o", "u", "g", "a", "n", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "口感"
    ),

    Exercise(
        id = "u186_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anime / komik animasi",
        sentenceWithBlank = "动漫 (________)",
        targetHanzi = "动漫",
        targetPinyin = "dòngmàn",
        correctAnswer = "dongman",
        keyboardKeys = listOf("d", "o", "n", "g", "m", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "动漫"
    ),

    Exercise(
        id = "u186_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 店 的 蛋糕 口感 很 细腻",
        targetPinyin = "Zhè jiā diàn de dàngāo kǒugǎn hěn xìnì",
        targetTranslation = "Tekstur kue toko ini sangat lembut.",
        correctAnswer = "Tekstur kue toko ini sangat lembut.",
        audioToSpeak = "这家店的蛋糕口感很细腻",
        options = listOf(
            "Tekstur kue toko ini sangat lembut.",
            "Melihat anak selelah ini saya sungguh merasa iba.",
            "Dorongan keluargalah yang menopang saya.",
            "Dia menghibur temannya yang sedih dengan lembut."
        )
    ),

    Exercise(
        id = "u186_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 从小 就 喜欢 看 动漫",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan kàn dòngmàn",
        targetTranslation = "Adik laki-laki sejak kecil suka menonton anime.",
        correctAnswer = "Adik laki-laki sejak kecil suka menonton anime.",
        illustrationRes = 0,
        audioToSpeak = "弟弟从小就喜欢看动漫",
        options = listOf(
            "Adik laki-laki sejak kecil suka menonton anime.",
            "Tekstur kue toko ini sangat lembut.",
            "Saya menulis kata-kata ucapan selamat di kartu.",
            "Buah ini teksturnya renyah dan sangat enak."
        )
    ),

    Exercise(
        id = "u186_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tekstur kue toko ini sangat lembut.",
        targetHanzi = "这 家 店 的 蛋糕 口感 很 细腻",
        targetPinyin = "Zhè jiā diàn de dàngāo kǒugǎn hěn xìnì",
        wordChips = listOf("的:de", "蛋糕:dàngāo", "家:jiā", "店:diàn", "细腻:xìnì", "口感:kǒugǎn", "很:hěn", "这:Zhè"),
        correctAnswer = "这,家,店,的,蛋糕,口感,很,细腻",
        illustrationRes = 0,
        audioToSpeak = "这家店的蛋糕口感很细腻"
    ),

    Exercise(
        id = "u186_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki sejak kecil suka menonton anime.",
        targetHanzi = "弟弟 从小 就 喜欢 看 动漫",
        targetPinyin = "Dìdi cóngxiǎo jiù xǐhuan kàn dòngmàn",
        wordChips = listOf("动漫:dòngmàn", "从小:cóngxiǎo", "看:kàn", "喜欢:xǐhuan", "弟弟:Dìdi", "就:jiù"),
        correctAnswer = "弟弟,从小,就,喜欢,看,动漫",
        audioToSpeak = "弟弟从小就喜欢看动漫"
    )
)

val bab186Stage6Part2Exercises = listOf(
    Exercise(
        id = "u186_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动漫",
        targetPinyin = "dòngmàn",
        targetTranslation = "anime / komik animasi",
        correctAnswer = "anime / komik animasi",
        audioToSpeak = "动漫",
        pictureOptions = listOf(
            PictureOption("u186_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u186_s6_p2_opt1_1", "anime / komik animasi", "", R.drawable.art_hobby_painting, true),
            PictureOption("u186_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u186_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u186_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卡片",
        targetPinyin = "kǎpiàn",
        targetTranslation = "kartu",
        correctAnswer = "kartu",
        audioToSpeak = "卡片",
        pictureOptions = listOf(
            PictureOption("u186_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u186_s6_p2_opt2_1", "kartu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u186_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u186_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u186_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口感",
        targetPinyin = "kǒugǎn",
        targetTranslation = "tekstur rasa di mulut",
        correctAnswer = "tekstur rasa di mulut",
        audioToSpeak = "口感",
        pictureOptions = listOf(
            PictureOption("u186_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u186_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u186_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u186_s6_p2_q3_pc1_opt2", "tekstur rasa di mulut", "", R.drawable.art_food_restaurant, true)
        )
    ),
    Exercise(
        id = "u186_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u186_s6_p2_m3_1", "口感", "kǒugǎn", "tekstur rasa di mulut"),
            MatchPairItem("u186_s6_p2_m3_2", "动漫", "dòngmàn", "anime / komik animasi"),
            MatchPairItem("u186_s6_p2_m3_3", "卡片", "kǎpiàn", "kartu")
        )
    ),

    Exercise(
        id = "u186_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anime / komik animasi",
        sentenceWithBlank = "动漫 (________)",
        targetHanzi = "动漫",
        targetPinyin = "dòngmàn",
        correctAnswer = "dongman",
        keyboardKeys = listOf("d", "o", "n", "g", "m", "a", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "动漫"
    ),

    Exercise(
        id = "u186_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kartu",
        sentenceWithBlank = "卡片 (________)",
        targetHanzi = "卡片",
        targetPinyin = "kǎpiàn",
        correctAnswer = "kapian",
        keyboardKeys = listOf("k", "a", "p", "i", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "卡片"
    ),

    Exercise(
        id = "u186_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 在 卡片 上 写 了 祝福 的 话",
        targetPinyin = "Wǒ zài kǎpiàn shàng xiě le zhùfú de huà",
        targetTranslation = "Saya menulis kata-kata ucapan selamat di kartu.",
        correctAnswer = "Saya menulis kata-kata ucapan selamat di kartu.",
        audioToSpeak = "我在卡片上写了祝福的话",
        options = listOf(
            "Saya menulis kata-kata ucapan selamat di kartu.",
            "Dorongan keluargalah yang menopang saya.",
            "Dia menghibur temannya yang sedih dengan lembut.",
            "Hari ini mengobrol dengan teman lama sungguh puas."
        )
    ),

    Exercise(
        id = "u186_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 种 水果 口感 清脆 特别 好吃",
        targetPinyin = "Zhè zhǒng shuǐguǒ kǒugǎn qīngcuì tèbié hǎochī",
        targetTranslation = "Buah ini teksturnya renyah dan sangat enak.",
        correctAnswer = "Buah ini teksturnya renyah dan sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "这种水果口感清脆特别好吃",
        options = listOf(
            "Buah ini teksturnya renyah dan sangat enak.",
            "Adik laki-laki sejak kecil suka menonton anime.",
            "Saya menulis kata-kata ucapan selamat di kartu.",
            "Hei kenapa hari ini kamu datang sepagi ini?"
        )
    ),

    Exercise(
        id = "u186_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menulis kata-kata ucapan selamat di kartu.",
        targetHanzi = "我 在 卡片 上 写 了 祝福 的 话",
        targetPinyin = "Wǒ zài kǎpiàn shàng xiě le zhùfú de huà",
        wordChips = listOf("在:zài", "了:le", "我:Wǒ", "卡片:kǎpiàn", "祝福:zhùfú", "的:de", "上:shàng", "话:huà", "写:xiě"),
        correctAnswer = "我,在,卡片,上,写,了,祝福,的,话",
        illustrationRes = 0,
        audioToSpeak = "我在卡片上写了祝福的话"
    ),

    Exercise(
        id = "u186_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buah ini teksturnya renyah dan sangat enak.",
        targetHanzi = "这 种 水果 口感 清脆 特别 好吃",
        targetPinyin = "Zhè zhǒng shuǐguǒ kǒugǎn qīngcuì tèbié hǎochī",
        wordChips = listOf("口感:kǒugǎn", "清脆:qīngcuì", "水果:shuǐguǒ", "这:Zhè", "种:zhǒng", "好吃:hǎochī", "特别:tèbié"),
        correctAnswer = "这,种,水果,口感,清脆,特别,好吃",
        audioToSpeak = "这种水果口感清脆特别好吃"
    )
)
