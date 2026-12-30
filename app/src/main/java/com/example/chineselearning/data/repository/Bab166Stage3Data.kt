package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage3Part1Exercises = listOf(
    Exercise(
        id = "u166_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里建了学校。",
        targetPinyin = "Zhèlǐ jiàn le xuéxiào.",
        targetTranslation = "Di sini telah dibangun sekolah.",
        dialogueSpeakerText = "他们建立了公司。",
        dialogueSpeakerPinyin = "Tāmen jiànlì le gōngsī.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "学校。:xuéxiào.", "建:jiàn", "这里:Zhèlǐ"),
        correctAnswer = "这里,建,了,学校。",
        audioToSpeak = "这里建了学校。"
    ),
    Exercise(
        id = "u166_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们建立了公司。",
        targetPinyin = "Tāmen jiànlì le gōngsī.",
        targetTranslation = "Mereka telah mendirikan perusahaan.",
        dialogueSpeakerText = "这里建了学校。",
        dialogueSpeakerPinyin = "Zhèlǐ jiàn le xuéxiào.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "建立:jiànlì", "他们:Tāmen", "公司。:gōngsī."),
        correctAnswer = "他们,建立,了,公司。",
        audioToSpeak = "他们建立了公司。"
    ),
    Exercise(
        id = "u166_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里建了学校。",
        targetPinyin = "Zhèlǐ jiàn le xuéxiào.",
        targetTranslation = "Di sini telah dibangun sekolah.",
        sentenceWithBlank = "____ 建 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "学校。:xuéxiào.", "了:le", "建:jiàn"),
        correctAnswer = "这里,学校。",
        audioToSpeak = "这里建了学校。"
    ),
    Exercise(
        id = "u166_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们建立了公司。",
        targetPinyin = "Tāmen jiànlì le gōngsī.",
        targetTranslation = "Mereka telah mendirikan perusahaan.",
        sentenceWithBlank = "____ 建立 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "公司。:gōngsī.", "了:le", "建立:jiànlì"),
        correctAnswer = "他们,公司。",
        audioToSpeak = "他们建立了公司。"
    ),
    Exercise(
        id = "u166_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建",
        targetPinyin = "jiàn",
        targetTranslation = "Membangun",
        correctAnswer = "Membangun",
        audioToSpeak = "建",
        pictureOptions = listOf(
            PictureOption("u166_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u166_s3_p1_opt1_1", "Membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u166_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建立",
        targetPinyin = "jiànlì",
        targetTranslation = "Mendirikan / membangun",
        correctAnswer = "Mendirikan / membangun",
        audioToSpeak = "建立",
        pictureOptions = listOf(
            PictureOption("u166_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u166_s3_p1_opt2_1", "Mendirikan / membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u166_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u166_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建设",
        targetPinyin = "jiànshè",
        targetTranslation = "Membangun / pembangunan",
        correctAnswer = "Membangun / pembangunan",
        audioToSpeak = "建设",
        pictureOptions = listOf(
            PictureOption("u166_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s3_p1_q3_pc1_opt3", "Membangun / pembangunan", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u166_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s3_p1_m3_1", "建", "jiàn", "Membangun"),
            MatchPairItem("u166_s3_p1_m3_2", "建立", "jiànlì", "Mendirikan / membangun"),
            MatchPairItem("u166_s3_p1_m3_3", "建设", "jiànshè", "Membangun / pembangunan")
        )
    ),

    Exercise(
        id = "u166_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membangun",
        sentenceWithBlank = "建 (________)",
        targetHanzi = "建",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "建"
    ),

    Exercise(
        id = "u166_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendirikan / membangun",
        sentenceWithBlank = "建立 (________)",
        targetHanzi = "建立",
        targetPinyin = "jiànlì",
        correctAnswer = "jianli",
        keyboardKeys = listOf("j", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "建立"
    ),

    Exercise(
        id = "u166_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 建 了 学校。",
        targetPinyin = "Zhèlǐ jiàn le xuéxiào.",
        targetTranslation = "Di sini telah dibangun sekolah.",
        correctAnswer = "Di sini telah dibangun sekolah.",
        audioToSpeak = "这里建了学校。",
        options = listOf(
            "Di sini telah dibangun sekolah.",
            "Setiap tahun saat Imlek saya selalu pulang ke kampung halaman.",
            "Mereka telah mendirikan perusahaan.",
            "Semua orang bersama-sama membangun rumah yang indah."
        )
    ),

    Exercise(
        id = "u166_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 建立 了 公司。",
        targetPinyin = "Tāmen jiànlì le gōngsī.",
        targetTranslation = "Mereka telah mendirikan perusahaan.",
        correctAnswer = "Mereka telah mendirikan perusahaan.",
        illustrationRes = 0,
        audioToSpeak = "他们建立了公司。",
        options = listOf(
            "Mereka telah mendirikan perusahaan.",
            "Gedung bertingkat ini sangat tinggi.",
            "Kita pergi jalan-jalan ke alun-alun.",
            "Saya sangat menyukai bangunan di sini."
        )
    ),

    Exercise(
        id = "u166_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini telah dibangun sekolah.",
        targetHanzi = "这里 建 了 学校。",
        targetPinyin = "Zhèlǐ jiàn le xuéxiào.",
        wordChips = listOf("了:le", "学校。:xuéxiào.", "建:jiàn", "这里:Zhèlǐ"),
        correctAnswer = "这里,建,了,学校。",
        illustrationRes = 0,
        audioToSpeak = "这里建了学校。"
    ),

    Exercise(
        id = "u166_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka telah mendirikan perusahaan.",
        targetHanzi = "他们 建立 了 公司。",
        targetPinyin = "Tāmen jiànlì le gōngsī.",
        wordChips = listOf("了:le", "建立:jiànlì", "他们:Tāmen", "公司。:gōngsī."),
        correctAnswer = "他们,建立,了,公司。",
        audioToSpeak = "他们建立了公司。"
    )
)

val bab166Stage3Part2Exercises = listOf(
    Exercise(
        id = "u166_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建立",
        targetPinyin = "jiànlì",
        targetTranslation = "Mendirikan / membangun",
        correctAnswer = "Mendirikan / membangun",
        audioToSpeak = "建立",
        pictureOptions = listOf(
            PictureOption("u166_s3_p2_opt1_1", "Mendirikan / membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u166_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u166_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u166_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建设",
        targetPinyin = "jiànshè",
        targetTranslation = "Membangun / pembangunan",
        correctAnswer = "Membangun / pembangunan",
        audioToSpeak = "建设",
        pictureOptions = listOf(
            PictureOption("u166_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u166_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u166_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u166_s3_p2_opt2_1", "Membangun / pembangunan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u166_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建",
        targetPinyin = "jiàn",
        targetTranslation = "Membangun",
        correctAnswer = "Membangun",
        audioToSpeak = "建",
        pictureOptions = listOf(
            PictureOption("u166_s3_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u166_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u166_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u166_s3_p2_q3_pc1_opt4", "Membangun", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u166_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s3_p2_m3_1", "建", "jiàn", "Membangun"),
            MatchPairItem("u166_s3_p2_m3_2", "建立", "jiànlì", "Mendirikan / membangun"),
            MatchPairItem("u166_s3_p2_m3_3", "建设", "jiànshè", "Membangun / pembangunan")
        )
    ),

    Exercise(
        id = "u166_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendirikan / membangun",
        sentenceWithBlank = "建立 (________)",
        targetHanzi = "建立",
        targetPinyin = "jiànlì",
        correctAnswer = "jianli",
        keyboardKeys = listOf("j", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "建立"
    ),

    Exercise(
        id = "u166_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membangun / pembangunan",
        sentenceWithBlank = "建设 (________)",
        targetHanzi = "建设",
        targetPinyin = "jiànshè",
        correctAnswer = "jianshe",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "建设"
    ),

    Exercise(
        id = "u166_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一起 建设 美好 的 家。",
        targetPinyin = "Dàjiā yìqǐ jiànshè měihǎo de jiā.",
        targetTranslation = "Semua orang bersama-sama membangun rumah yang indah.",
        correctAnswer = "Semua orang bersama-sama membangun rumah yang indah.",
        audioToSpeak = "大家一起建设美好的家。",
        options = listOf(
            "Semua orang bersama-sama membangun rumah yang indah.",
            "Di sini telah dibangun sekolah.",
            "Mereka telah mendirikan perusahaan.",
            "Di sini tahun depan akan dibangun taman baru."
        )
    ),

    Exercise(
        id = "u166_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 明年 要 建 新 公园。",
        targetPinyin = "Zhèlǐ míngnián yào jiàn xīn gōngyuán.",
        targetTranslation = "Di sini tahun depan akan dibangun taman baru.",
        correctAnswer = "Di sini tahun depan akan dibangun taman baru.",
        illustrationRes = 0,
        audioToSpeak = "这里明年要建新公园。",
        options = listOf(
            "Di sini tahun depan akan dibangun taman baru.",
            "Kita pergi jalan-jalan ke alun-alun.",
            "Saya sangat menyukai bangunan di sini.",
            "Malam hari ada banyak orang di alun-alun."
        )
    ),

    Exercise(
        id = "u166_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang bersama-sama membangun rumah yang indah.",
        targetHanzi = "大家 一起 建设 美好 的 家。",
        targetPinyin = "Dàjiā yìqǐ jiànshè měihǎo de jiā.",
        wordChips = listOf("美好:měihǎo", "大家:Dàjiā", "建设:jiànshè", "家。:jiā.", "的:de", "一起:yìqǐ"),
        correctAnswer = "大家,一起,建设,美好,的,家。",
        illustrationRes = 0,
        audioToSpeak = "大家一起建设美好的家。"
    ),

    Exercise(
        id = "u166_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini tahun depan akan dibangun taman baru.",
        targetHanzi = "这里 明年 要 建 新 公园。",
        targetPinyin = "Zhèlǐ míngnián yào jiàn xīn gōngyuán.",
        wordChips = listOf("新:xīn", "公园。:gōngyuán.", "要:yào", "建:jiàn", "这里:Zhèlǐ", "明年:míngnián"),
        correctAnswer = "这里,明年,要,建,新,公园。",
        audioToSpeak = "这里明年要建新公园。"
    )
)
