package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage1Part1Exercises = listOf(
    Exercise(
        id = "u166_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个城区很大。",
        targetPinyin = "Zhège chéngqū hěn dà.",
        targetTranslation = "Wilayah perkotaan ini sangat besar.",
        dialogueSpeakerText = "我喜欢乡村生活。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan xiāngcūn shēnghuó.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大。:dà.", "城区:chéngqū", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,城区,很,大。",
        audioToSpeak = "这个城区很大。"
    ),
    Exercise(
        id = "u166_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢乡村生活。",
        targetPinyin = "Wǒ xǐhuan xiāngcūn shēnghuó.",
        targetTranslation = "Saya suka kehidupan pedesaan.",
        dialogueSpeakerText = "这个城区很大。",
        dialogueSpeakerPinyin = "Zhège chéngqū hěn dà.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "乡村:xiāngcūn", "生活。:shēnghuó."),
        correctAnswer = "我,喜欢,乡村,生活。",
        audioToSpeak = "我喜欢乡村生活。"
    ),
    Exercise(
        id = "u166_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个城区很大。",
        targetPinyin = "Zhège chéngqū hěn dà.",
        targetTranslation = "Wilayah perkotaan ini sangat besar.",
        sentenceWithBlank = "____ 城区 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "大。:dà.", "城区:chéngqū", "很:hěn"),
        correctAnswer = "这个,大。",
        audioToSpeak = "这个城区很大。"
    ),
    Exercise(
        id = "u166_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢乡村生活。",
        targetPinyin = "Wǒ xǐhuan xiāngcūn shēnghuó.",
        targetTranslation = "Saya suka kehidupan pedesaan.",
        sentenceWithBlank = "____ 喜欢 乡村 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "生活。:shēnghuó.", "喜欢:xǐhuan", "乡村:xiāngcūn"),
        correctAnswer = "我,生活。",
        audioToSpeak = "我喜欢乡村生活。"
    ),
    Exercise(
        id = "u166_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城区",
        targetPinyin = "chéngqū",
        targetTranslation = "Wilayah perkotaan",
        correctAnswer = "Wilayah perkotaan",
        audioToSpeak = "城区",
        pictureOptions = listOf(
            PictureOption("u166_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s1_p1_opt1_1", "Wilayah perkotaan", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u166_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乡村",
        targetPinyin = "xiāngcūn",
        targetTranslation = "Pedesaan",
        correctAnswer = "Pedesaan",
        audioToSpeak = "乡村",
        pictureOptions = listOf(
            PictureOption("u166_s1_p1_opt2_1", "Pedesaan", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u166_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u166_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u166_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乡",
        targetPinyin = "xiāng",
        targetTranslation = "Desa / kampung",
        correctAnswer = "Desa / kampung",
        audioToSpeak = "乡",
        pictureOptions = listOf(
            PictureOption("u166_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s1_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u166_s1_p1_q3_pc1_opt3", "Desa / kampung", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u166_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s1_p1_m3_1", "城区", "chéngqū", "Wilayah perkotaan"),
            MatchPairItem("u166_s1_p1_m3_2", "乡村", "xiāngcūn", "Pedesaan"),
            MatchPairItem("u166_s1_p1_m3_3", "乡", "xiāng", "Desa / kampung")
        )
    ),

    Exercise(
        id = "u166_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wilayah perkotaan",
        sentenceWithBlank = "城区 (________)",
        targetHanzi = "城区",
        targetPinyin = "chéngqū",
        correctAnswer = "chengqu",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "q", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "城区"
    ),

    Exercise(
        id = "u166_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pedesaan",
        sentenceWithBlank = "乡村 (________)",
        targetHanzi = "乡村",
        targetPinyin = "xiāngcūn",
        correctAnswer = "xiangcun",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "乡村"
    ),

    Exercise(
        id = "u166_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 城区 很 大。",
        targetPinyin = "Zhège chéngqū hěn dà.",
        targetTranslation = "Wilayah perkotaan ini sangat besar.",
        correctAnswer = "Wilayah perkotaan ini sangat besar.",
        audioToSpeak = "这个城区很大。",
        options = listOf(
            "Wilayah perkotaan ini sangat besar.",
            "Saya sangat merindukan kampung halaman.",
            "Lingkungan komunitas ini sangat tenang.",
            "Ini adalah zona kerja kami."
        )
    ),

    Exercise(
        id = "u166_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 喜欢 乡村 生活。",
        targetPinyin = "Wǒ xǐhuan xiāngcūn shēnghuó.",
        targetTranslation = "Saya suka kehidupan pedesaan.",
        correctAnswer = "Saya suka kehidupan pedesaan.",
        illustrationRes = 0,
        audioToSpeak = "我喜欢乡村生活。",
        options = listOf(
            "Saya suka kehidupan pedesaan.",
            "Ini adalah zona kerja kami.",
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
            "Di sini telah dibangun sekolah."
        )
    ),

    Exercise(
        id = "u166_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wilayah perkotaan ini sangat besar.",
        targetHanzi = "这个 城区 很 大。",
        targetPinyin = "Zhège chéngqū hěn dà.",
        wordChips = listOf("大。:dà.", "城区:chéngqū", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,城区,很,大。",
        illustrationRes = 0,
        audioToSpeak = "这个城区很大。"
    ),

    Exercise(
        id = "u166_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya suka kehidupan pedesaan.",
        targetHanzi = "我 喜欢 乡村 生活。",
        targetPinyin = "Wǒ xǐhuan xiāngcūn shēnghuó.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "乡村:xiāngcūn", "生活。:shēnghuó."),
        correctAnswer = "我,喜欢,乡村,生活。",
        audioToSpeak = "我喜欢乡村生活。"
    )
)

val bab166Stage1Part2Exercises = listOf(
    Exercise(
        id = "u166_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乡村",
        targetPinyin = "xiāngcūn",
        targetTranslation = "Pedesaan",
        correctAnswer = "Pedesaan",
        audioToSpeak = "乡村",
        pictureOptions = listOf(
            PictureOption("u166_s1_p2_opt1_1", "Pedesaan", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u166_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u166_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u166_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乡",
        targetPinyin = "xiāng",
        targetTranslation = "Desa / kampung",
        correctAnswer = "Desa / kampung",
        audioToSpeak = "乡",
        pictureOptions = listOf(
            PictureOption("u166_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u166_s1_p2_opt2_1", "Desa / kampung", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u166_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u166_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "城区",
        targetPinyin = "chéngqū",
        targetTranslation = "Wilayah perkotaan",
        correctAnswer = "Wilayah perkotaan",
        audioToSpeak = "城区",
        pictureOptions = listOf(
            PictureOption("u166_s1_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s1_p2_q3_pc1_opt2", "Wilayah perkotaan", "", R.drawable.art_tour_travel, true),
            PictureOption("u166_s1_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u166_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s1_p2_m3_1", "城区", "chéngqū", "Wilayah perkotaan"),
            MatchPairItem("u166_s1_p2_m3_2", "乡村", "xiāngcūn", "Pedesaan"),
            MatchPairItem("u166_s1_p2_m3_3", "乡", "xiāng", "Desa / kampung")
        )
    ),

    Exercise(
        id = "u166_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pedesaan",
        sentenceWithBlank = "乡村 (________)",
        targetHanzi = "乡村",
        targetPinyin = "xiāngcūn",
        correctAnswer = "xiangcun",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "c", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "乡村"
    ),

    Exercise(
        id = "u166_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Desa / kampung",
        sentenceWithBlank = "乡 (________)",
        targetHanzi = "乡",
        targetPinyin = "xiāng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "乡"
    ),

    Exercise(
        id = "u166_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 住在 城里 还是 乡 下？",
        targetPinyin = "Tā zhùzài chénglǐ háishi xiāng xià?",
        targetTranslation = "Apakah dia tinggal di kota atau di desa?",
        correctAnswer = "Apakah dia tinggal di kota atau di desa?",
        audioToSpeak = "他住在城里还是乡下？",
        options = listOf(
            "Apakah dia tinggal di kota atau di desa?",
            "Lingkungan komunitas ini sangat tenang.",
            "Ini adalah zona kerja kami.",
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman."
        )
    ),

    Exercise(
        id = "u166_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 城区 和 乡村 都 很美。",
        targetPinyin = "Xiànzài chéngqū hé xiāngcūn dōu hěnměi.",
        targetTranslation = "Sekarang wilayah perkotaan dan pedesaan sama-sama sangat indah.",
        correctAnswer = "Sekarang wilayah perkotaan dan pedesaan sama-sama sangat indah.",
        illustrationRes = 0,
        audioToSpeak = "现在城区和乡村都很美。",
        options = listOf(
            "Sekarang wilayah perkotaan dan pedesaan sama-sama sangat indah.",
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
            "Di sini telah dibangun sekolah.",
            "Mereka telah mendirikan perusahaan."
        )
    ),

    Exercise(
        id = "u166_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah dia tinggal di kota atau di desa?",
        targetHanzi = "他 住在 城里 还是 乡 下？",
        targetPinyin = "Tā zhùzài chénglǐ háishi xiāng xià?",
        wordChips = listOf("城里:chénglǐ", "还是:háishi", "住在:zhùzài", "乡:xiāng", "他:Tā", "下？:xià?"),
        correctAnswer = "他,住在,城里,还是,乡,下？",
        illustrationRes = 0,
        audioToSpeak = "他住在城里还是乡下？"
    ),

    Exercise(
        id = "u166_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang wilayah perkotaan dan pedesaan sama-sama sangat indah.",
        targetHanzi = "现在 城区 和 乡村 都 很美。",
        targetPinyin = "Xiànzài chéngqū hé xiāngcūn dōu hěnměi.",
        wordChips = listOf("都:dōu", "乡村:xiāngcūn", "城区:chéngqū", "很美。:hěnměi.", "和:hé", "现在:Xiànzài"),
        correctAnswer = "现在,城区,和,乡村,都,很美。",
        audioToSpeak = "现在城区和乡村都很美。"
    )
)
