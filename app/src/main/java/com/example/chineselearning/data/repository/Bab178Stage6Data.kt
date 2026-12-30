package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage6Part1Exercises = listOf(
    Exercise(
        id = "u178_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这张照片很模糊。",
        targetPinyin = "Zhè zhāng zhàopiàn hěn móhu.",
        targetTranslation = "Foto ini sangat buram.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("张:zhāng", "这:Zhè", "很:hěn", "照片:zhàopiàn", "模糊。:móhu."),
        correctAnswer = "这,张,照片,很,模糊。",
        audioToSpeak = "这张照片很模糊。"
    ),
    Exercise(
        id = "u178_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他像孩子似的。",
        targetPinyin = "Tā xiàng háizi shìde.",
        targetTranslation = "Ia seperti anak kecil.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("孩子:háizi", "他:Tā", "像:xiàng", "似的。:shìde."),
        correctAnswer = "他,像,孩子,似的。",
        audioToSpeak = "他像孩子似的。"
    ),
    Exercise(
        id = "u178_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这张照片很模糊。",
        targetPinyin = "Zhè zhāng zhàopiàn hěn móhu.",
        targetTranslation = "Foto ini sangat buram.",
        sentenceWithBlank = "____ 张 照片 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "模糊。:móhu.", "张:zhāng", "很:hěn"),
        correctAnswer = "这,模糊。",
        audioToSpeak = "这张照片很模糊。"
    ),
    Exercise(
        id = "u178_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他像孩子似的。",
        targetPinyin = "Tā xiàng háizi shìde.",
        targetTranslation = "Ia seperti anak kecil.",
        sentenceWithBlank = "____ 像 孩子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "似的。:shìde.", "孩子:háizi", "像:xiàng"),
        correctAnswer = "他,似的。",
        audioToSpeak = "他像孩子似的。"
    ),
    Exercise(
        id = "u178_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目光",
        targetPinyin = "mùguāng",
        targetTranslation = "tatapan, pandangan mata",
        correctAnswer = "tatapan, pandangan mata",
        audioToSpeak = "目光",
        pictureOptions = listOf(
            PictureOption("u178_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u178_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u178_s6_p1_opt1_1", "tatapan, pandangan mata", "", R.drawable.art_sun_morning, true),
            PictureOption("u178_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u178_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模糊",
        targetPinyin = "móhu",
        targetTranslation = "kabur, buram, tidak jelas",
        correctAnswer = "kabur, buram, tidak jelas",
        audioToSpeak = "模糊",
        pictureOptions = listOf(
            PictureOption("u178_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s6_p1_opt2_1", "kabur, buram, tidak jelas", "", R.drawable.art_trans_go, true),
            PictureOption("u178_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "似的",
        targetPinyin = "shìde",
        targetTranslation = "seperti, bagaikan",
        correctAnswer = "seperti, bagaikan",
        audioToSpeak = "似的",
        pictureOptions = listOf(
            PictureOption("u178_s6_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s6_p1_q3_pc1_opt2", "seperti, bagaikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u178_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u178_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s6_p1_m3_1", "目光", "mùguāng", "tatapan, pandangan mata"),
            MatchPairItem("u178_s6_p1_m3_2", "模糊", "móhu", "kabur, buram, tidak jelas"),
            MatchPairItem("u178_s6_p1_m3_3", "似的", "shìde", "seperti, bagaikan")
        )
    ),

    Exercise(
        id = "u178_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tatapan, pandangan mata",
        sentenceWithBlank = "目光 (________)",
        targetHanzi = "目光",
        targetPinyin = "mùguāng",
        correctAnswer = "muguang",
        keyboardKeys = listOf("m", "u", "g", "a", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "目光"
    ),

    Exercise(
        id = "u178_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabur, buram, tidak jelas",
        sentenceWithBlank = "模糊 (________)",
        targetHanzi = "模糊",
        targetPinyin = "móhu",
        correctAnswer = "mohu",
        keyboardKeys = listOf("m", "o", "h", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "模糊"
    ),

    Exercise(
        id = "u178_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 照片 很 模糊。",
        targetPinyin = "Zhè zhāng zhàopiàn hěn móhu.",
        targetTranslation = "Foto ini sangat buram.",
        correctAnswer = "Foto ini sangat buram.",
        audioToSpeak = "这张照片很模糊。",
        options = listOf(
            "Foto ini sangat buram.",
            "Kegunaan ponsel ini sangat banyak.",
            "Silakan atur kata sandi barumu terlebih dahulu.",
            "Di dalam taman dipasang banyak kursi."
        )
    ),

    Exercise(
        id = "u178_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 像 孩子 似的。",
        targetPinyin = "Tā xiàng háizi shìde.",
        targetTranslation = "Ia seperti anak kecil.",
        correctAnswer = "Ia seperti anak kecil.",
        illustrationRes = 0,
        audioToSpeak = "他像孩子似的。",
        options = listOf(
            "Ia seperti anak kecil.",
            "Foto ini sangat buram.",
            "Tatapan semua orang mengarah padanya.",
            "Ia berlari secepat angin."
        )
    ),

    Exercise(
        id = "u178_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Foto ini sangat buram.",
        targetHanzi = "这 张 照片 很 模糊。",
        targetPinyin = "Zhè zhāng zhàopiàn hěn móhu.",
        wordChips = listOf("张:zhāng", "这:Zhè", "很:hěn", "照片:zhàopiàn", "模糊。:móhu."),
        correctAnswer = "这,张,照片,很,模糊。",
        illustrationRes = 0,
        audioToSpeak = "这张照片很模糊。"
    ),

    Exercise(
        id = "u178_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia seperti anak kecil.",
        targetHanzi = "他 像 孩子 似的。",
        targetPinyin = "Tā xiàng háizi shìde.",
        wordChips = listOf("孩子:háizi", "他:Tā", "像:xiàng", "似的。:shìde."),
        correctAnswer = "他,像,孩子,似的。",
        audioToSpeak = "他像孩子似的。"
    )
)

val bab178Stage6Part2Exercises = listOf(
    Exercise(
        id = "u178_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "模糊",
        targetPinyin = "móhu",
        targetTranslation = "kabur, buram, tidak jelas",
        correctAnswer = "kabur, buram, tidak jelas",
        audioToSpeak = "模糊",
        pictureOptions = listOf(
            PictureOption("u178_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u178_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u178_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s6_p2_opt1_1", "kabur, buram, tidak jelas", "", R.drawable.art_trans_go, true)
        )
    ),

    Exercise(
        id = "u178_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "似的",
        targetPinyin = "shìde",
        targetTranslation = "seperti, bagaikan",
        correctAnswer = "seperti, bagaikan",
        audioToSpeak = "似的",
        pictureOptions = listOf(
            PictureOption("u178_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s6_p2_opt2_1", "seperti, bagaikan", "", R.drawable.art_nature_bird, true),
            PictureOption("u178_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u178_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目光",
        targetPinyin = "mùguāng",
        targetTranslation = "tatapan, pandangan mata",
        correctAnswer = "tatapan, pandangan mata",
        audioToSpeak = "目光",
        pictureOptions = listOf(
            PictureOption("u178_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u178_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u178_s6_p2_q3_pc1_opt4", "tatapan, pandangan mata", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u178_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s6_p2_m3_1", "目光", "mùguāng", "tatapan, pandangan mata"),
            MatchPairItem("u178_s6_p2_m3_2", "模糊", "móhu", "kabur, buram, tidak jelas"),
            MatchPairItem("u178_s6_p2_m3_3", "似的", "shìde", "seperti, bagaikan")
        )
    ),

    Exercise(
        id = "u178_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabur, buram, tidak jelas",
        sentenceWithBlank = "模糊 (________)",
        targetHanzi = "模糊",
        targetPinyin = "móhu",
        correctAnswer = "mohu",
        keyboardKeys = listOf("m", "o", "h", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "模糊"
    ),

    Exercise(
        id = "u178_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seperti, bagaikan",
        sentenceWithBlank = "似的 (________)",
        targetHanzi = "似的",
        targetPinyin = "shìde",
        correctAnswer = "shide",
        keyboardKeys = listOf("s", "h", "i", "d", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "似的"
    ),

    Exercise(
        id = "u178_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家的 目光 都 看 向 她。",
        targetPinyin = "Dàjiāde mùguāng dōu kàn xiàng tā.",
        targetTranslation = "Tatapan semua orang mengarah padanya.",
        correctAnswer = "Tatapan semua orang mengarah padanya.",
        audioToSpeak = "大家的目光都看向她。",
        options = listOf(
            "Tatapan semua orang mengarah padanya.",
            "Silakan atur kata sandi barumu terlebih dahulu.",
            "Di dalam taman dipasang banyak kursi.",
            "Soal ini sangat sulit."
        )
    ),

    Exercise(
        id = "u178_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 跑得 像 风 似的 快。",
        targetPinyin = "Tā pǎode xiàng fēng shìde kuài.",
        targetTranslation = "Ia berlari secepat angin.",
        correctAnswer = "Ia berlari secepat angin.",
        illustrationRes = 0,
        audioToSpeak = "他跑得像风似的快。",
        options = listOf(
            "Ia berlari secepat angin.",
            "Ia seperti anak kecil.",
            "Tatapan semua orang mengarah padanya.",
            "Lagu ini sangat enak didengar."
        )
    ),

    Exercise(
        id = "u178_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tatapan semua orang mengarah padanya.",
        targetHanzi = "大家的 目光 都 看 向 她。",
        targetPinyin = "Dàjiāde mùguāng dōu kàn xiàng tā.",
        wordChips = listOf("看:kàn", "大家的:Dàjiāde", "目光:mùguāng", "向:xiàng", "都:dōu", "她。:tā."),
        correctAnswer = "大家的,目光,都,看,向,她。",
        illustrationRes = 0,
        audioToSpeak = "大家的目光都看向她。"
    ),

    Exercise(
        id = "u178_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia berlari secepat angin.",
        targetHanzi = "他 跑得 像 风 似的 快。",
        targetPinyin = "Tā pǎode xiàng fēng shìde kuài.",
        wordChips = listOf("跑得:pǎode", "快。:kuài.", "似的:shìde", "风:fēng", "他:Tā", "像:xiàng"),
        correctAnswer = "他,跑得,像,风,似的,快。",
        audioToSpeak = "他跑得像风似的快。"
    )
)
