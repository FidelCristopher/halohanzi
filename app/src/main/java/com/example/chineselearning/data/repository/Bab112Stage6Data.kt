package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage6Part1Exercises = listOf(
    Exercise(
        id = "u112_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她很注重健康。",
        targetPinyin = "Tā hěn zhùzhòng jiànkāng.",
        targetTranslation = "Dia sangat mementingkan kesehatan.",
        dialogueSpeakerText = "这家公司待遇好。",
        dialogueSpeakerPinyin = "Zhè jiā gōngsī dàiyù hǎo.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("她:Tā", "健康。:jiànkāng.", "注重:zhùzhòng", "很:hěn"),
        correctAnswer = "她,很,注重,健康。",
        audioToSpeak = "她很注重健康。"
    ),
    Exercise(
        id = "u112_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家公司待遇好。",
        targetPinyin = "Zhè jiā gōngsī dàiyù hǎo.",
        targetTranslation = "Gaji di perusahaan ini bagus.",
        dialogueSpeakerText = "她很注重健康。",
        dialogueSpeakerPinyin = "Tā hěn zhùzhòng jiànkāng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("公司:gōngsī", "这:Zhè", "家:jiā", "待遇:dàiyù", "好。:hǎo."),
        correctAnswer = "这,家,公司,待遇,好。",
        audioToSpeak = "这家公司待遇好。"
    ),
    Exercise(
        id = "u112_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她很注重健康。",
        targetPinyin = "Tā hěn zhùzhòng jiànkāng.",
        targetTranslation = "Dia sangat mementingkan kesehatan.",
        sentenceWithBlank = "____ 很 注重 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "健康。:jiànkāng.", "注重:zhùzhòng", "很:hěn"),
        correctAnswer = "她,健康。",
        audioToSpeak = "她很注重健康。"
    ),
    Exercise(
        id = "u112_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家公司待遇好。",
        targetPinyin = "Zhè jiā gōngsī dàiyù hǎo.",
        targetTranslation = "Gaji di perusahaan ini bagus.",
        sentenceWithBlank = "____ 家 公司 待遇 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好。:hǎo.", "公司:gōngsī", "家:jiā"),
        correctAnswer = "这,好。",
        audioToSpeak = "这家公司待遇好。"
    ),
    Exercise(
        id = "u112_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注重",
        targetPinyin = "zhùzhòng",
        targetTranslation = "Mementingkan / memperhatikan",
        correctAnswer = "Mementingkan / memperhatikan",
        audioToSpeak = "注重",
        pictureOptions = listOf(
            PictureOption("u112_s6_p1_opt1_1", "Mementingkan / memperhatikan", "", R.drawable.art_body_height, true),
            PictureOption("u112_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u112_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u112_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u112_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重大",
        targetPinyin = "zhòngdà",
        targetTranslation = "Besar / sangat penting",
        correctAnswer = "Besar / sangat penting",
        audioToSpeak = "重大",
        pictureOptions = listOf(
            PictureOption("u112_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u112_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u112_s6_p1_opt2_1", "Besar / sangat penting", "", R.drawable.art_body_height, true),
            PictureOption("u112_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u112_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待遇",
        targetPinyin = "dàiyù",
        targetTranslation = "Perlakuan / gaji",
        correctAnswer = "Perlakuan / gaji",
        audioToSpeak = "待遇",
        pictureOptions = listOf(
            PictureOption("u112_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u112_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u112_s6_p1_q3_pc1_opt2", "Perlakuan / gaji", "", R.drawable.art_tour_hotel, true)
        )
    ),
    Exercise(
        id = "u112_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s6_p1_m3_1", "注重", "zhùzhòng", "Mementingkan / memperhatikan"),
            MatchPairItem("u112_s6_p1_m3_2", "重大", "zhòngdà", "Besar / sangat penting"),
            MatchPairItem("u112_s6_p1_m3_3", "待遇", "dàiyù", "Perlakuan / gaji")
        )
    ),

    Exercise(
        id = "u112_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mementingkan / memperhatikan",
        sentenceWithBlank = "注重 (________)",
        targetHanzi = "注重",
        targetPinyin = "zhùzhòng",
        correctAnswer = "zhuzhong",
        keyboardKeys = listOf("z", "h", "u", "o", "n", "g", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "注重"
    ),

    Exercise(
        id = "u112_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Besar / sangat penting",
        sentenceWithBlank = "重大 (________)",
        targetHanzi = "重大",
        targetPinyin = "zhòngdà",
        correctAnswer = "zhongda",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "重大"
    ),

    Exercise(
        id = "u112_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 很 注重 健康。",
        targetPinyin = "Tā hěn zhùzhòng jiànkāng.",
        targetTranslation = "Dia sangat mementingkan kesehatan.",
        correctAnswer = "Dia sangat mementingkan kesehatan.",
        audioToSpeak = "她很注重健康。",
        options = listOf(
            "Dia sangat mementingkan kesehatan.",
            "Hubungan antarpribadi sangat penting.",
            "Guru memuji lukisan adik perempuan.",
            "Hubungan antarpribadi yang baik membuat orang senang."
        )
    ),

    Exercise(
        id = "u112_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 公司 待遇 好。",
        targetPinyin = "Zhè jiā gōngsī dàiyù hǎo.",
        targetTranslation = "Gaji di perusahaan ini bagus.",
        correctAnswer = "Gaji di perusahaan ini bagus.",
        illustrationRes = 0,
        audioToSpeak = "这家公司待遇好。",
        options = listOf(
            "Gaji di perusahaan ini bagus.",
            "Dia sangat mementingkan kesehatan.",
            "Ini adalah hal yang sangat penting.",
            "Sekarang orang-orang semakin memperhatikan kelestarian lingkungan."
        )
    ),

    Exercise(
        id = "u112_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat mementingkan kesehatan.",
        targetHanzi = "她 很 注重 健康。",
        targetPinyin = "Tā hěn zhùzhòng jiànkāng.",
        wordChips = listOf("她:Tā", "健康。:jiànkāng.", "注重:zhùzhòng", "很:hěn"),
        correctAnswer = "她,很,注重,健康。",
        illustrationRes = 0,
        audioToSpeak = "她很注重健康。"
    ),

    Exercise(
        id = "u112_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaji di perusahaan ini bagus.",
        targetHanzi = "这 家 公司 待遇 好。",
        targetPinyin = "Zhè jiā gōngsī dàiyù hǎo.",
        wordChips = listOf("公司:gōngsī", "这:Zhè", "家:jiā", "待遇:dàiyù", "好。:hǎo."),
        correctAnswer = "这,家,公司,待遇,好。",
        audioToSpeak = "这家公司待遇好。"
    )
)

val bab112Stage6Part2Exercises = listOf(
    Exercise(
        id = "u112_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重大",
        targetPinyin = "zhòngdà",
        targetTranslation = "Besar / sangat penting",
        correctAnswer = "Besar / sangat penting",
        audioToSpeak = "重大",
        pictureOptions = listOf(
            PictureOption("u112_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u112_s6_p2_opt1_1", "Besar / sangat penting", "", R.drawable.art_body_height, true),
            PictureOption("u112_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u112_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u112_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "待遇",
        targetPinyin = "dàiyù",
        targetTranslation = "Perlakuan / gaji",
        correctAnswer = "Perlakuan / gaji",
        audioToSpeak = "待遇",
        pictureOptions = listOf(
            PictureOption("u112_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u112_s6_p2_opt2_1", "Perlakuan / gaji", "", R.drawable.art_tour_hotel, true),
            PictureOption("u112_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u112_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u112_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注重",
        targetPinyin = "zhùzhòng",
        targetTranslation = "Mementingkan / memperhatikan",
        correctAnswer = "Mementingkan / memperhatikan",
        audioToSpeak = "注重",
        pictureOptions = listOf(
            PictureOption("u112_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u112_s6_p2_q3_pc1_opt1", "Mementingkan / memperhatikan", "", R.drawable.art_body_height, true),
            PictureOption("u112_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u112_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u112_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s6_p2_m3_1", "注重", "zhùzhòng", "Mementingkan / memperhatikan"),
            MatchPairItem("u112_s6_p2_m3_2", "重大", "zhòngdà", "Besar / sangat penting"),
            MatchPairItem("u112_s6_p2_m3_3", "待遇", "dàiyù", "Perlakuan / gaji")
        )
    ),

    Exercise(
        id = "u112_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Besar / sangat penting",
        sentenceWithBlank = "重大 (________)",
        targetHanzi = "重大",
        targetPinyin = "zhòngdà",
        correctAnswer = "zhongda",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "重大"
    ),

    Exercise(
        id = "u112_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perlakuan / gaji",
        sentenceWithBlank = "待遇 (________)",
        targetHanzi = "待遇",
        targetPinyin = "dàiyù",
        correctAnswer = "daiyu",
        keyboardKeys = listOf("d", "a", "i", "y", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "待遇"
    ),

    Exercise(
        id = "u112_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这是 一件 重大 的 事情。",
        targetPinyin = "Zhèshì yījiàn zhòngdà de shìqing.",
        targetTranslation = "Ini adalah hal yang sangat penting.",
        correctAnswer = "Ini adalah hal yang sangat penting.",
        audioToSpeak = "这是一件重大的事情。",
        options = listOf(
            "Ini adalah hal yang sangat penting.",
            "Guru memuji lukisan adik perempuan.",
            "Hubungan antarpribadi yang baik membuat orang senang.",
            "Harap menunggu dengan sabar."
        )
    ),

    Exercise(
        id = "u112_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 人们 越来越 注重 环保。",
        targetPinyin = "Xiànzài rénmen yuèláiyuè zhùzhòng huánbǎo.",
        targetTranslation = "Sekarang orang-orang semakin memperhatikan kelestarian lingkungan.",
        correctAnswer = "Sekarang orang-orang semakin memperhatikan kelestarian lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "现在人们越来越注重环保。",
        options = listOf(
            "Sekarang orang-orang semakin memperhatikan kelestarian lingkungan.",
            "Gaji di perusahaan ini bagus.",
            "Ini adalah hal yang sangat penting.",
            "Ini adalah urusan pribadi."
        )
    ),

    Exercise(
        id = "u112_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah hal yang sangat penting.",
        targetHanzi = "这是 一件 重大 的 事情。",
        targetPinyin = "Zhèshì yījiàn zhòngdà de shìqing.",
        wordChips = listOf("一件:yījiàn", "重大:zhòngdà", "的:de", "这是:Zhèshì", "事情。:shìqing."),
        correctAnswer = "这是,一件,重大,的,事情。",
        illustrationRes = 0,
        audioToSpeak = "这是一件重大的事情。"
    ),

    Exercise(
        id = "u112_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang orang-orang semakin memperhatikan kelestarian lingkungan.",
        targetHanzi = "现在 人们 越来越 注重 环保。",
        targetPinyin = "Xiànzài rénmen yuèláiyuè zhùzhòng huánbǎo.",
        wordChips = listOf("越来越:yuèláiyuè", "环保。:huánbǎo.", "现在:Xiànzài", "人们:rénmen", "注重:zhùzhòng"),
        correctAnswer = "现在,人们,越来越,注重,环保。",
        audioToSpeak = "现在人们越来越注重环保。"
    )
)
