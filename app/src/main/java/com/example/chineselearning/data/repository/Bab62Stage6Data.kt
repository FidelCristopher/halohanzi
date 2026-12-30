package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage6Part1Exercises = listOf(
    Exercise(
        id = "u62_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他背着书包。",
        targetPinyin = "Tā bēi zhe shūbāo.",
        targetTranslation = "Dia menggendong tas sekolah.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("着:zhe", "书包。:shūbāo.", "他:Tā", "背:bēi"),
        correctAnswer = "他,背,着,书包。",
        audioToSpeak = "他背着书包。"
    ),
    Exercise(
        id = "u62_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "无论多忙都吃饭。",
        targetPinyin = "Wúlùn duō máng dōu chīfàn.",
        targetTranslation = "Sesibuk apapun tetap makan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃饭。:chīfàn.", "多:duō", "忙:máng", "无论:Wúlùn", "都:dōu"),
        correctAnswer = "无论,多,忙,都,吃饭。",
        audioToSpeak = "无论多忙都吃饭。"
    ),
    Exercise(
        id = "u62_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他背着书包。",
        targetPinyin = "Tā bēi zhe shūbāo.",
        targetTranslation = "Dia menggendong tas sekolah.",
        sentenceWithBlank = "____ 背 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "书包。:shūbāo.", "着:zhe", "背:bēi"),
        correctAnswer = "他,书包。",
        audioToSpeak = "他背着书包。"
    ),
    Exercise(
        id = "u62_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "无论多忙都吃饭。",
        targetPinyin = "Wúlùn duō máng dōu chīfàn.",
        targetTranslation = "Sesibuk apapun tetap makan.",
        sentenceWithBlank = "____ 多 忙 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("无论:Wúlùn", "吃饭。:chīfàn.", "多:duō", "忙:máng"),
        correctAnswer = "无论,吃饭。",
        audioToSpeak = "无论多忙都吃饭。"
    ),
    Exercise(
        id = "u62_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无论",
        targetPinyin = "wúlùn",
        targetTranslation = "Apapun / bagaimanapun",
        correctAnswer = "Apapun / bagaimanapun",
        audioToSpeak = "无论",
        pictureOptions = listOf(
            PictureOption("u62_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u62_s6_p1_opt1_1", "Apapun / bagaimanapun", "", R.drawable.art_digi_internet, true),
            PictureOption("u62_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u62_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不论",
        targetPinyin = "búlùn",
        targetTranslation = "Tidak peduli / apapun",
        correctAnswer = "Tidak peduli / apapun",
        audioToSpeak = "不论",
        pictureOptions = listOf(
            PictureOption("u62_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s6_p1_opt2_1", "Tidak peduli / apapun", "", R.drawable.art_rel_care, true),
            PictureOption("u62_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u62_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背",
        targetPinyin = "bēi",
        targetTranslation = "Menggendong / memikul",
        correctAnswer = "Menggendong / memikul",
        audioToSpeak = "背",
        pictureOptions = listOf(
            PictureOption("u62_s6_p1_q3_pc1_opt4", "Menggendong / memikul", "", R.drawable.art_med_healthy, true),
            PictureOption("u62_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s6_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u62_s6_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u62_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s6_p1_m3_1", "无论", "wúlùn", "Apapun / bagaimanapun"),
            MatchPairItem("u62_s6_p1_m3_2", "不论", "búlùn", "Tidak peduli / apapun"),
            MatchPairItem("u62_s6_p1_m3_3", "背", "bēi", "Menggendong / memikul")
        )
    ),

    Exercise(
        id = "u62_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Apapun / bagaimanapun",
        sentenceWithBlank = "无论 (________)",
        targetHanzi = "无论",
        targetPinyin = "wúlùn",
        correctAnswer = "wulun",
        keyboardKeys = listOf("w", "u", "l", "n", "a", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "无论"
    ),

    Exercise(
        id = "u62_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak peduli / apapun",
        sentenceWithBlank = "不论 (________)",
        targetHanzi = "不论",
        targetPinyin = "búlùn",
        correctAnswer = "bulun",
        keyboardKeys = listOf("b", "u", "l", "n", "a", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不论"
    ),

    Exercise(
        id = "u62_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 背 着 书包。",
        targetPinyin = "Tā bēi zhe shūbāo.",
        targetTranslation = "Dia menggendong tas sekolah.",
        correctAnswer = "Dia menggendong tas sekolah.",
        audioToSpeak = "他背着书包。",
        options = listOf(
            "Dia menggendong tas sekolah.",
            "Fakta membuktikan dia benar.",
            "Dia akhirnya mencapai targetnya sendiri.",
            "Saya perlu membuat surat keterangan belajar."
        )
    ),

    Exercise(
        id = "u62_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "无论 多 忙 都 吃饭。",
        targetPinyin = "Wúlùn duō máng dōu chīfàn.",
        targetTranslation = "Sesibuk apapun tetap makan.",
        correctAnswer = "Sesibuk apapun tetap makan.",
        illustrationRes = 0,
        audioToSpeak = "无论多忙都吃饭。",
        options = listOf(
            "Sesibuk apapun tetap makan.",
            "Dia menggendong tas sekolah.",
            "Bagaimanapun cuacanya, saya tetap pergi.",
            "Kakak berjalan sambil menggendong adik perempuan."
        )
    ),

    Exercise(
        id = "u62_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menggendong tas sekolah.",
        targetHanzi = "他 背 着 书包。",
        targetPinyin = "Tā bēi zhe shūbāo.",
        wordChips = listOf("着:zhe", "书包。:shūbāo.", "他:Tā", "背:bēi"),
        correctAnswer = "他,背,着,书包。",
        illustrationRes = 0,
        audioToSpeak = "他背着书包。"
    ),

    Exercise(
        id = "u62_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sesibuk apapun tetap makan.",
        targetHanzi = "无论 多 忙 都 吃饭。",
        targetPinyin = "Wúlùn duō máng dōu chīfàn.",
        wordChips = listOf("吃饭。:chīfàn.", "多:duō", "忙:máng", "无论:Wúlùn", "都:dōu"),
        correctAnswer = "无论,多,忙,都,吃饭。",
        audioToSpeak = "无论多忙都吃饭。"
    )
)

val bab62Stage6Part2Exercises = listOf(
    Exercise(
        id = "u62_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不论",
        targetPinyin = "búlùn",
        targetTranslation = "Tidak peduli / apapun",
        correctAnswer = "Tidak peduli / apapun",
        audioToSpeak = "不论",
        pictureOptions = listOf(
            PictureOption("u62_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u62_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u62_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u62_s6_p2_opt1_1", "Tidak peduli / apapun", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u62_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背",
        targetPinyin = "bēi",
        targetTranslation = "Menggendong / memikul",
        correctAnswer = "Menggendong / memikul",
        audioToSpeak = "背",
        pictureOptions = listOf(
            PictureOption("u62_s6_p2_opt2_1", "Menggendong / memikul", "", R.drawable.art_food_noodles, true),
            PictureOption("u62_s6_p2_opt2_4", "mie", "", R.drawable.art_food_cake, false),
            PictureOption("u62_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u62_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u62_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无论",
        targetPinyin = "wúlùn",
        targetTranslation = "Apapun / bagaimanapun",
        correctAnswer = "Apapun / bagaimanapun",
        audioToSpeak = "无论",
        pictureOptions = listOf(
            PictureOption("u62_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u62_s6_p2_q3_pc1_opt1", "Apapun / bagaimanapun", "", R.drawable.art_digi_internet, true),
            PictureOption("u62_s6_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u62_s6_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u62_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s6_p2_m3_1", "无论", "wúlùn", "Apapun / bagaimanapun"),
            MatchPairItem("u62_s6_p2_m3_2", "不论", "búlùn", "Tidak peduli / apapun"),
            MatchPairItem("u62_s6_p2_m3_3", "背", "bēi", "Menggendong / memikul")
        )
    ),

    Exercise(
        id = "u62_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak peduli / apapun",
        sentenceWithBlank = "不论 (________)",
        targetHanzi = "不论",
        targetPinyin = "búlùn",
        correctAnswer = "bulun",
        keyboardKeys = listOf("b", "u", "l", "n", "a", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不论"
    ),

    Exercise(
        id = "u62_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menggendong / memikul",
        sentenceWithBlank = "背 (________)",
        targetHanzi = "背",
        targetPinyin = "bēi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "背"
    ),

    Exercise(
        id = "u62_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不论 天气 怎么样， 我 都 去。",
        targetPinyin = "Búlùn tiānqì zěnmeyàng, wǒ dōu qù.",
        targetTranslation = "Bagaimanapun cuacanya, saya tetap pergi.",
        correctAnswer = "Bagaimanapun cuacanya, saya tetap pergi.",
        audioToSpeak = "不论天气怎么样，我都去。",
        options = listOf(
            "Bagaimanapun cuacanya, saya tetap pergi.",
            "Dia akhirnya mencapai targetnya sendiri.",
            "Saya perlu membuat surat keterangan belajar.",
            "Mari kita teliti bersama sebentar."
        )
    ),

    Exercise(
        id = "u62_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 背 着 小 妹妹 走路。",
        targetPinyin = "Gēge bēi zhe xiǎo mèimei zǒulù.",
        targetTranslation = "Kakak berjalan sambil menggendong adik perempuan.",
        correctAnswer = "Kakak berjalan sambil menggendong adik perempuan.",
        illustrationRes = 0,
        audioToSpeak = "哥哥背着小妹妹走路。",
        options = listOf(
            "Kakak berjalan sambil menggendong adik perempuan.",
            "Sesibuk apapun tetap makan.",
            "Bagaimanapun cuacanya, saya tetap pergi.",
            "Saya melewati tempat ini setiap hari."
        )
    ),

    Exercise(
        id = "u62_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagaimanapun cuacanya, saya tetap pergi.",
        targetHanzi = "不论 天气 怎么样， 我 都 去。",
        targetPinyin = "Búlùn tiānqì zěnmeyàng, wǒ dōu qù.",
        wordChips = listOf("怎么样，:zěnmeyàng,", "都:dōu", "不论:Búlùn", "我:wǒ", "天气:tiānqì", "去。:qù."),
        correctAnswer = "不论,天气,怎么样，,我,都,去。",
        illustrationRes = 0,
        audioToSpeak = "不论天气怎么样，我都去。"
    ),

    Exercise(
        id = "u62_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak berjalan sambil menggendong adik perempuan.",
        targetHanzi = "哥哥 背 着 小 妹妹 走路。",
        targetPinyin = "Gēge bēi zhe xiǎo mèimei zǒulù.",
        wordChips = listOf("背:bēi", "着:zhe", "哥哥:Gēge", "走路。:zǒulù.", "小:xiǎo", "妹妹:mèimei"),
        correctAnswer = "哥哥,背,着,小,妹妹,走路。",
        audioToSpeak = "哥哥背着小妹妹走路。"
    )
)
