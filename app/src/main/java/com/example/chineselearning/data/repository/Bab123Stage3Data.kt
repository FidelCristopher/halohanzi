package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage3Part1Exercises = listOf(
    Exercise(
        id = "u123_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢欣赏音乐。",
        targetPinyin = "Wǒ xǐhuan xīnshǎng yīnyuè.",
        targetTranslation = "Saya suka menikmati musik.",
        dialogueSpeakerText = "今天天气好可以晒被子。",
        dialogueSpeakerPinyin = "Jīntiān tiānqìhǎo kěyǐ shài bèizi.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "音乐。:yīnyuè.", "欣赏:xīnshǎng"),
        correctAnswer = "我,喜欢,欣赏,音乐。",
        audioToSpeak = "我喜欢欣赏音乐。"
    ),
    Exercise(
        id = "u123_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气好可以晒被子。",
        targetPinyin = "Jīntiān tiānqìhǎo kěyǐ shài bèizi.",
        targetTranslation = "Hari ini cuaca bagus bisa menjemur selimut.",
        dialogueSpeakerText = "我喜欢欣赏音乐。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan xīnshǎng yīnyuè.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("晒:shài", "可以:kěyǐ", "被子。:bèizi.", "今天:Jīntiān", "天气好:tiānqìhǎo"),
        correctAnswer = "今天,天气好,可以,晒,被子。",
        audioToSpeak = "今天天气好可以晒被子。"
    ),
    Exercise(
        id = "u123_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢欣赏音乐。",
        targetPinyin = "Wǒ xǐhuan xīnshǎng yīnyuè.",
        targetTranslation = "Saya suka menikmati musik.",
        sentenceWithBlank = "____ 喜欢 欣赏 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "音乐。:yīnyuè.", "喜欢:xǐhuan", "欣赏:xīnshǎng"),
        correctAnswer = "我,音乐。",
        audioToSpeak = "我喜欢欣赏音乐。"
    ),
    Exercise(
        id = "u123_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气好可以晒被子。",
        targetPinyin = "Jīntiān tiānqìhǎo kěyǐ shài bèizi.",
        targetTranslation = "Hari ini cuaca bagus bisa menjemur selimut.",
        sentenceWithBlank = "____ 天气好 可以 晒 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "被子。:bèizi.", "晒:shài", "可以:kěyǐ"),
        correctAnswer = "今天,被子。",
        audioToSpeak = "今天天气好可以晒被子。"
    ),
    Exercise(
        id = "u123_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欣赏",
        targetPinyin = "xīnshǎng",
        targetTranslation = "Menikmati / mengapresiasi",
        correctAnswer = "Menikmati / mengapresiasi",
        audioToSpeak = "欣赏",
        pictureOptions = listOf(
            PictureOption("u123_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u123_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u123_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s3_p1_opt1_1", "Menikmati / mengapresiasi", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u123_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赏",
        targetPinyin = "shǎng",
        targetTranslation = "Menikmati / memberi hadiah",
        correctAnswer = "Menikmati / memberi hadiah",
        audioToSpeak = "赏",
        pictureOptions = listOf(
            PictureOption("u123_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u123_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u123_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u123_s3_p1_opt2_1", "Menikmati / memberi hadiah", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u123_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晒",
        targetPinyin = "shài",
        targetTranslation = "Menjemur / berjemur",
        correctAnswer = "Menjemur / berjemur",
        audioToSpeak = "晒",
        pictureOptions = listOf(
            PictureOption("u123_s3_p1_q3_pc1_opt4", "Menjemur / berjemur", "", R.drawable.art_clean_bath, true),
            PictureOption("u123_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s3_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u123_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u123_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s3_p1_m3_1", "欣赏", "xīnshǎng", "Menikmati / mengapresiasi"),
            MatchPairItem("u123_s3_p1_m3_2", "赏", "shǎng", "Menikmati / memberi hadiah"),
            MatchPairItem("u123_s3_p1_m3_3", "晒", "shài", "Menjemur / berjemur")
        )
    ),

    Exercise(
        id = "u123_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menikmati / mengapresiasi",
        sentenceWithBlank = "欣赏 (________)",
        targetHanzi = "欣赏",
        targetPinyin = "xīnshǎng",
        correctAnswer = "xinshang",
        keyboardKeys = listOf("x", "i", "n", "s", "h", "a", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "欣赏"
    ),

    Exercise(
        id = "u123_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menikmati / memberi hadiah",
        sentenceWithBlank = "赏 (________)",
        targetHanzi = "赏",
        targetPinyin = "shǎng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "赏"
    ),

    Exercise(
        id = "u123_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 欣赏 音乐。",
        targetPinyin = "Wǒ xǐhuan xīnshǎng yīnyuè.",
        targetTranslation = "Saya suka menikmati musik.",
        correctAnswer = "Saya suka menikmati musik.",
        audioToSpeak = "我喜欢欣赏音乐。",
        options = listOf(
            "Saya suka menikmati musik.",
            "Ibu membelikan mainan baru untuk adik perempuan.",
            "Hari ini cuaca bagus bisa menjemur selimut.",
            "Musim semi kita pergi ke taman menikmati bunga bersama."
        )
    ),

    Exercise(
        id = "u123_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 天气好 可以 晒 被子。",
        targetPinyin = "Jīntiān tiānqìhǎo kěyǐ shài bèizi.",
        targetTranslation = "Hari ini cuaca bagus bisa menjemur selimut.",
        correctAnswer = "Hari ini cuaca bagus bisa menjemur selimut.",
        illustrationRes = 0,
        audioToSpeak = "今天天气好可以晒被子。",
        options = listOf(
            "Hari ini cuaca bagus bisa menjemur selimut.",
            "Penduduk di sini sangat ramah.",
            "Dia adalah pakar kedokteran.",
            "Warga sekitar sering datang berolahraga di sini."
        )
    ),

    Exercise(
        id = "u123_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka menikmati musik.",
        targetHanzi = "我 喜欢 欣赏 音乐。",
        targetPinyin = "Wǒ xǐhuan xīnshǎng yīnyuè.",
        wordChips = listOf("喜欢:xǐhuan", "我:Wǒ", "音乐。:yīnyuè.", "欣赏:xīnshǎng"),
        correctAnswer = "我,喜欢,欣赏,音乐。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢欣赏音乐。"
    ),

    Exercise(
        id = "u123_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini cuaca bagus bisa menjemur selimut.",
        targetHanzi = "今天 天气好 可以 晒 被子。",
        targetPinyin = "Jīntiān tiānqìhǎo kěyǐ shài bèizi.",
        wordChips = listOf("晒:shài", "可以:kěyǐ", "被子。:bèizi.", "今天:Jīntiān", "天气好:tiānqìhǎo"),
        correctAnswer = "今天,天气好,可以,晒,被子。",
        audioToSpeak = "今天天气好可以晒被子。"
    )
)

val bab123Stage3Part2Exercises = listOf(
    Exercise(
        id = "u123_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赏",
        targetPinyin = "shǎng",
        targetTranslation = "Menikmati / memberi hadiah",
        correctAnswer = "Menikmati / memberi hadiah",
        audioToSpeak = "赏",
        pictureOptions = listOf(
            PictureOption("u123_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u123_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u123_s3_p2_opt1_1", "Menikmati / memberi hadiah", "", R.drawable.art_etq_gift, true),
            PictureOption("u123_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u123_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晒",
        targetPinyin = "shài",
        targetTranslation = "Menjemur / berjemur",
        correctAnswer = "Menjemur / berjemur",
        audioToSpeak = "晒",
        pictureOptions = listOf(
            PictureOption("u123_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u123_s3_p2_opt2_1", "Menjemur / berjemur", "", R.drawable.art_clean_bath, true),
            PictureOption("u123_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u123_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欣赏",
        targetPinyin = "xīnshǎng",
        targetTranslation = "Menikmati / mengapresiasi",
        correctAnswer = "Menikmati / mengapresiasi",
        audioToSpeak = "欣赏",
        pictureOptions = listOf(
            PictureOption("u123_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u123_s3_p2_q3_pc1_opt1", "Menikmati / mengapresiasi", "", R.drawable.art_weather_snow, true),
            PictureOption("u123_s3_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s3_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u123_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s3_p2_m3_1", "欣赏", "xīnshǎng", "Menikmati / mengapresiasi"),
            MatchPairItem("u123_s3_p2_m3_2", "赏", "shǎng", "Menikmati / memberi hadiah"),
            MatchPairItem("u123_s3_p2_m3_3", "晒", "shài", "Menjemur / berjemur")
        )
    ),

    Exercise(
        id = "u123_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menikmati / memberi hadiah",
        sentenceWithBlank = "赏 (________)",
        targetHanzi = "赏",
        targetPinyin = "shǎng",
        correctAnswer = "shang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "e", "i", "o", "u", "t", "l", "m"),
        audioToSpeak = "赏"
    ),

    Exercise(
        id = "u123_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjemur / berjemur",
        sentenceWithBlank = "晒 (________)",
        targetHanzi = "晒",
        targetPinyin = "shài",
        correctAnswer = "shai",
        keyboardKeys = listOf("s", "h", "a", "i", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "晒"
    ),

    Exercise(
        id = "u123_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 我们 一起去 公园 赏 花。",
        targetPinyin = "Chūntiān wǒmen yìqǐqù gōngyuán shǎng huā.",
        targetTranslation = "Musim semi kita pergi ke taman menikmati bunga bersama.",
        correctAnswer = "Musim semi kita pergi ke taman menikmati bunga bersama.",
        audioToSpeak = "春天我们一起去公园赏花。",
        options = listOf(
            "Musim semi kita pergi ke taman menikmati bunga bersama.",
            "Saya suka menikmati musik.",
            "Hari ini cuaca bagus bisa menjemur selimut.",
            "Semua duduk di balkon menikmati bulan yang indah."
        )
    ),

    Exercise(
        id = "u123_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 坐在 阳台上 欣赏 美丽的 月亮。",
        targetPinyin = "Dàjiā zuòzài yángtáishàng xīnshǎng měilìde yuèliang.",
        targetTranslation = "Semua duduk di balkon menikmati bulan yang indah.",
        correctAnswer = "Semua duduk di balkon menikmati bulan yang indah.",
        illustrationRes = 0,
        audioToSpeak = "大家坐在阳台上欣赏美丽的月亮。",
        options = listOf(
            "Semua duduk di balkon menikmati bulan yang indah.",
            "Dia adalah pakar kedokteran.",
            "Warga sekitar sering datang berolahraga di sini.",
            "Kami mengundang seorang pakar untuk memberi kuliah."
        )
    ),

    Exercise(
        id = "u123_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi kita pergi ke taman menikmati bunga bersama.",
        targetHanzi = "春天 我们 一起去 公园 赏 花。",
        targetPinyin = "Chūntiān wǒmen yìqǐqù gōngyuán shǎng huā.",
        wordChips = listOf("一起去:yìqǐqù", "我们:wǒmen", "赏:shǎng", "花。:huā.", "春天:Chūntiān", "公园:gōngyuán"),
        correctAnswer = "春天,我们,一起去,公园,赏,花。",
        illustrationRes = 0,
        audioToSpeak = "春天我们一起去公园赏花。"
    ),

    Exercise(
        id = "u123_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua duduk di balkon menikmati bulan yang indah.",
        targetHanzi = "大家 坐在 阳台上 欣赏 美丽的 月亮。",
        targetPinyin = "Dàjiā zuòzài yángtáishàng xīnshǎng měilìde yuèliang.",
        wordChips = listOf("美丽的:měilìde", "大家:Dàjiā", "月亮。:yuèliang.", "坐在:zuòzài", "欣赏:xīnshǎng", "阳台上:yángtáishàng"),
        correctAnswer = "大家,坐在,阳台上,欣赏,美丽的,月亮。",
        audioToSpeak = "大家坐在阳台上欣赏美丽的月亮。"
    )
)
