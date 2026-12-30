package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage4Part1Exercises = listOf(
    Exercise(
        id = "u168_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他生活很规律。",
        targetPinyin = "Tā shēnghuó hěn guīlǜ.",
        targetTranslation = "Hidupnya sangat teratur.",
        dialogueSpeakerText = "这家公司规模很大。",
        dialogueSpeakerPinyin = "Zhèjiā gōngsī guīmó hěndà.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("规律。:guīlǜ.", "很:hěn", "生活:shēnghuó", "他:Tā"),
        correctAnswer = "他,生活,很,规律。",
        audioToSpeak = "他生活很规律。"
    ),
    Exercise(
        id = "u168_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家公司规模很大。",
        targetPinyin = "Zhèjiā gōngsī guīmó hěndà.",
        targetTranslation = "Skala perusahaan ini sangat besar.",
        dialogueSpeakerText = "他生活很规律。",
        dialogueSpeakerPinyin = "Tā shēnghuó hěn guīlǜ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很大。:hěndà.", "这家:Zhèjiā", "公司:gōngsī", "规模:guīmó"),
        correctAnswer = "这家,公司,规模,很大。",
        audioToSpeak = "这家公司规模很大。"
    ),
    Exercise(
        id = "u168_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他生活很规律。",
        targetPinyin = "Tā shēnghuó hěn guīlǜ.",
        targetTranslation = "Hidupnya sangat teratur.",
        sentenceWithBlank = "____ 生活 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "规律。:guīlǜ.", "很:hěn", "生活:shēnghuó"),
        correctAnswer = "他,规律。",
        audioToSpeak = "他生活很规律。"
    ),
    Exercise(
        id = "u168_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家公司规模很大。",
        targetPinyin = "Zhèjiā gōngsī guīmó hěndà.",
        targetTranslation = "Skala perusahaan ini sangat besar.",
        sentenceWithBlank = "____ 公司 规模 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "很大。:hěndà.", "公司:gōngsī", "规模:guīmó"),
        correctAnswer = "这家,很大。",
        audioToSpeak = "这家公司规模很大。"
    ),
    Exercise(
        id = "u168_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规则",
        targetPinyin = "guīzé",
        targetTranslation = "Aturan / peraturan",
        correctAnswer = "Aturan / peraturan",
        audioToSpeak = "规则",
        pictureOptions = listOf(
            PictureOption("u168_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u168_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u168_s4_p1_opt1_1", "Aturan / peraturan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u168_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规律",
        targetPinyin = "guīlǜ",
        targetTranslation = "Pola teratur / hukum alam",
        correctAnswer = "Pola teratur / hukum alam",
        audioToSpeak = "规律",
        pictureOptions = listOf(
            PictureOption("u168_s4_p1_opt2_1", "Pola teratur / hukum alam", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u168_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u168_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规模",
        targetPinyin = "guīmó",
        targetTranslation = "Skala / ukuran",
        correctAnswer = "Skala / ukuran",
        audioToSpeak = "规模",
        pictureOptions = listOf(
            PictureOption("u168_s4_p1_q3_pc1_opt4", "Skala / ukuran", "", R.drawable.art_body_height, true),
            PictureOption("u168_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u168_s4_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u168_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s4_p1_m3_1", "规则", "guīzé", "Aturan / peraturan"),
            MatchPairItem("u168_s4_p1_m3_2", "规律", "guīlǜ", "Pola teratur / hukum alam"),
            MatchPairItem("u168_s4_p1_m3_3", "规模", "guīmó", "Skala / ukuran")
        )
    ),

    Exercise(
        id = "u168_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Aturan / peraturan",
        sentenceWithBlank = "规则 (________)",
        targetHanzi = "规则",
        targetPinyin = "guīzé",
        correctAnswer = "guize",
        keyboardKeys = listOf("g", "u", "i", "z", "e", "a", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "规则"
    ),

    Exercise(
        id = "u168_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola teratur / hukum alam",
        sentenceWithBlank = "规律 (________)",
        targetHanzi = "规律",
        targetPinyin = "guīlǜ",
        correctAnswer = "guilu",
        keyboardKeys = listOf("g", "u", "i", "l", "a", "e", "o", "n", "h", "s", "t", "m"),
        audioToSpeak = "规律"
    ),

    Exercise(
        id = "u168_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 生活 很 规律。",
        targetPinyin = "Tā shēnghuó hěn guīlǜ.",
        targetTranslation = "Hidupnya sangat teratur.",
        correctAnswer = "Hidupnya sangat teratur.",
        audioToSpeak = "他生活很规律。",
        options = listOf(
            "Hidupnya sangat teratur.",
            "Setiap orang memiliki hak.",
            "Saya tidak memiliki wewenang memutuskan hal ini.",
            "Guru sangat adil terhadap setiap siswa."
        )
    ),

    Exercise(
        id = "u168_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 公司 规模 很大。",
        targetPinyin = "Zhèjiā gōngsī guīmó hěndà.",
        targetTranslation = "Skala perusahaan ini sangat besar.",
        correctAnswer = "Skala perusahaan ini sangat besar.",
        illustrationRes = 0,
        audioToSpeak = "这家公司规模很大。",
        options = listOf(
            "Skala perusahaan ini sangat besar.",
            "Skala kegiatan ini sungguh tidak kecil.",
            "Saya kebetulan bertemu teman lama.",
            "Kru perjalanan itu sangat ramah."
        )
    ),

    Exercise(
        id = "u168_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hidupnya sangat teratur.",
        targetHanzi = "他 生活 很 规律。",
        targetPinyin = "Tā shēnghuó hěn guīlǜ.",
        wordChips = listOf("规律。:guīlǜ.", "很:hěn", "生活:shēnghuó", "他:Tā"),
        correctAnswer = "他,生活,很,规律。",
        illustrationRes = 0,
        audioToSpeak = "他生活很规律。"
    ),

    Exercise(
        id = "u168_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Skala perusahaan ini sangat besar.",
        targetHanzi = "这家 公司 规模 很大。",
        targetPinyin = "Zhèjiā gōngsī guīmó hěndà.",
        wordChips = listOf("很大。:hěndà.", "这家:Zhèjiā", "公司:gōngsī", "规模:guīmó"),
        correctAnswer = "这家,公司,规模,很大。",
        audioToSpeak = "这家公司规模很大。"
    )
)

val bab168Stage4Part2Exercises = listOf(
    Exercise(
        id = "u168_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规律",
        targetPinyin = "guīlǜ",
        targetTranslation = "Pola teratur / hukum alam",
        correctAnswer = "Pola teratur / hukum alam",
        audioToSpeak = "规律",
        pictureOptions = listOf(
            PictureOption("u168_s4_p2_opt1_1", "Pola teratur / hukum alam", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u168_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u168_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规模",
        targetPinyin = "guīmó",
        targetTranslation = "Skala / ukuran",
        correctAnswer = "Skala / ukuran",
        audioToSpeak = "规模",
        pictureOptions = listOf(
            PictureOption("u168_s4_p2_opt2_1", "Skala / ukuran", "", R.drawable.art_body_height, true),
            PictureOption("u168_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u168_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u168_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u168_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规则",
        targetPinyin = "guīzé",
        targetTranslation = "Aturan / peraturan",
        correctAnswer = "Aturan / peraturan",
        audioToSpeak = "规则",
        pictureOptions = listOf(
            PictureOption("u168_s4_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u168_s4_p2_q3_pc1_opt4", "Aturan / peraturan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s4_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u168_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s4_p2_m3_1", "规则", "guīzé", "Aturan / peraturan"),
            MatchPairItem("u168_s4_p2_m3_2", "规律", "guīlǜ", "Pola teratur / hukum alam"),
            MatchPairItem("u168_s4_p2_m3_3", "规模", "guīmó", "Skala / ukuran")
        )
    ),

    Exercise(
        id = "u168_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pola teratur / hukum alam",
        sentenceWithBlank = "规律 (________)",
        targetHanzi = "规律",
        targetPinyin = "guīlǜ",
        correctAnswer = "guilu",
        keyboardKeys = listOf("g", "u", "i", "l", "a", "e", "o", "n", "h", "s", "t", "m"),
        audioToSpeak = "规律"
    ),

    Exercise(
        id = "u168_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Skala / ukuran",
        sentenceWithBlank = "规模 (________)",
        targetHanzi = "规模",
        targetPinyin = "guīmó",
        correctAnswer = "guimo",
        keyboardKeys = listOf("g", "u", "i", "m", "o", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "规模"
    ),

    Exercise(
        id = "u168_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "玩 游戏 要 听 游戏 规则。",
        targetPinyin = "Wán yóuxì yào tīng yóuxì guīzé.",
        targetTranslation = "Bermain gim harus mengikuti aturan permainan.",
        correctAnswer = "Bermain gim harus mengikuti aturan permainan.",
        audioToSpeak = "玩游戏要听游戏规则。",
        options = listOf(
            "Bermain gim harus mengikuti aturan permainan.",
            "Saya tidak memiliki wewenang memutuskan hal ini.",
            "Guru sangat adil terhadap setiap siswa.",
            "Hidupnya sangat teratur."
        )
    ),

    Exercise(
        id = "u168_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 活动 的 规模 真 不小。",
        targetPinyin = "Zhège huódòng de guīmó zhēn bùxiǎo.",
        targetTranslation = "Skala kegiatan ini sungguh tidak kecil.",
        correctAnswer = "Skala kegiatan ini sungguh tidak kecil.",
        illustrationRes = 0,
        audioToSpeak = "这个活动的规模真不小。",
        options = listOf(
            "Skala kegiatan ini sungguh tidak kecil.",
            "Saya kebetulan bertemu teman lama.",
            "Kru perjalanan itu sangat ramah.",
            "Hari ini di jalan saya kebetulan bertemu guru."
        )
    ),

    Exercise(
        id = "u168_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bermain gim harus mengikuti aturan permainan.",
        targetHanzi = "玩 游戏 要 听 游戏 规则。",
        targetPinyin = "Wán yóuxì yào tīng yóuxì guīzé.",
        wordChips = listOf("规则。:guīzé.", "游戏:yóuxì", "玩:Wán", "要:yào", "听:tīng", "游戏:yóuxì"),
        correctAnswer = "玩,游戏,要,听,游戏,规则。",
        illustrationRes = 0,
        audioToSpeak = "玩游戏要听游戏规则。"
    ),

    Exercise(
        id = "u168_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Skala kegiatan ini sungguh tidak kecil.",
        targetHanzi = "这个 活动 的 规模 真 不小。",
        targetPinyin = "Zhège huódòng de guīmó zhēn bùxiǎo.",
        wordChips = listOf("真:zhēn", "规模:guīmó", "活动:huódòng", "不小。:bùxiǎo.", "的:de", "这个:Zhège"),
        correctAnswer = "这个,活动,的,规模,真,不小。",
        audioToSpeak = "这个活动的规模真不小。"
    )
)
