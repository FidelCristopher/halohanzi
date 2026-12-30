package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab110Stage6Part1Exercises = listOf(
    Exercise(
        id = "u110_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们在同一学校。",
        targetPinyin = "Wǒmen zài tóngyī xuéxiào.",
        targetTranslation = "Kami berada di sekolah yang sama.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我们:Wǒmen", "学校。:xuéxiào.", "同一:tóngyī", "在:zài"),
        correctAnswer = "我们,在,同一,学校。",
        audioToSpeak = "我们在同一学校。"
    ),
    Exercise(
        id = "u110_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们如同亲兄弟。",
        targetPinyin = "Tāmen rútóng qīn xiōngdì.",
        targetTranslation = "Mereka bagaikan saudara kandung.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("亲:qīn", "他们:Tāmen", "如同:rútóng", "兄弟。:xiōngdì."),
        correctAnswer = "他们,如同,亲,兄弟。",
        audioToSpeak = "他们如同亲兄弟。"
    ),
    Exercise(
        id = "u110_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们在同一学校。",
        targetPinyin = "Wǒmen zài tóngyī xuéxiào.",
        targetTranslation = "Kami berada di sekolah yang sama.",
        sentenceWithBlank = "____ 在 同一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "学校。:xuéxiào.", "同一:tóngyī", "在:zài"),
        correctAnswer = "我们,学校。",
        audioToSpeak = "我们在同一学校。"
    ),
    Exercise(
        id = "u110_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们如同亲兄弟。",
        targetPinyin = "Tāmen rútóng qīn xiōngdì.",
        targetTranslation = "Mereka bagaikan saudara kandung.",
        sentenceWithBlank = "____ 如同 亲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "兄弟。:xiōngdì.", "亲:qīn", "如同:rútóng"),
        correctAnswer = "他们,兄弟。",
        audioToSpeak = "他们如同亲兄弟。"
    ),
    Exercise(
        id = "u110_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如同",
        targetPinyin = "rútóng",
        targetTranslation = "Bagaikan / seperti",
        correctAnswer = "Bagaikan / seperti",
        audioToSpeak = "如同",
        pictureOptions = listOf(
            PictureOption("u110_s6_p1_opt1_1", "Bagaikan / seperti", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u110_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u110_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同一",
        targetPinyin = "tóngyī",
        targetTranslation = "Sama / tunggal",
        correctAnswer = "Sama / tunggal",
        audioToSpeak = "同一",
        pictureOptions = listOf(
            PictureOption("u110_s6_p1_opt2_1", "Sama / tunggal", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u110_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u110_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u110_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s6_p1_m3_1", "如同", "rútóng", "Bagaikan / seperti"),
            MatchPairItem("u110_s6_p1_m3_2", "同一", "tóngyī", "Sama / tunggal")
        )
    ),

    Exercise(
        id = "u110_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagaikan / seperti",
        sentenceWithBlank = "如同 (________)",
        targetHanzi = "如同",
        targetPinyin = "rútóng",
        correctAnswer = "rutong",
        keyboardKeys = listOf("r", "u", "t", "o", "n", "g", "a", "e", "i", "h", "s", "l"),
        audioToSpeak = "如同"
    ),

    Exercise(
        id = "u110_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sama / tunggal",
        sentenceWithBlank = "同一 (________)",
        targetHanzi = "同一",
        targetPinyin = "tóngyī",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "同一"
    ),

    Exercise(
        id = "u110_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 同一 学校。",
        targetPinyin = "Wǒmen zài tóngyī xuéxiào.",
        targetTranslation = "Kami berada di sekolah yang sama.",
        correctAnswer = "Kami berada di sekolah yang sama.",
        audioToSpeak = "我们在同一学校。",
        options = listOf(
            "Kami berada di sekolah yang sama.",
            "Anak-anak duduk melingkar bersama.",
            "Banyak teman datang memberi selamat ulang tahun kepadanya.",
            "Semua orang duduk mengelilingi meja makan malam."
        )
    ),

    Exercise(
        id = "u110_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 如同 亲 兄弟。",
        targetPinyin = "Tāmen rútóng qīn xiōngdì.",
        targetTranslation = "Mereka bagaikan saudara kandung.",
        correctAnswer = "Mereka bagaikan saudara kandung.",
        illustrationRes = 0,
        audioToSpeak = "他们如同亲兄弟。",
        options = listOf(
            "Mereka bagaikan saudara kandung.",
            "Kami berada di sekolah yang sama.",
            "Kedua kata ini memiliki arti yang sama.",
            "Waktu berlalu sangat cepat bagaikan air mengalir."
        )
    ),

    Exercise(
        id = "u110_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berada di sekolah yang sama.",
        targetHanzi = "我们 在 同一 学校。",
        targetPinyin = "Wǒmen zài tóngyī xuéxiào.",
        wordChips = listOf("我们:Wǒmen", "学校。:xuéxiào.", "同一:tóngyī", "在:zài"),
        correctAnswer = "我们,在,同一,学校。",
        illustrationRes = 0,
        audioToSpeak = "我们在同一学校。"
    ),

    Exercise(
        id = "u110_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka bagaikan saudara kandung.",
        targetHanzi = "他们 如同 亲 兄弟。",
        targetPinyin = "Tāmen rútóng qīn xiōngdì.",
        wordChips = listOf("亲:qīn", "他们:Tāmen", "如同:rútóng", "兄弟。:xiōngdì."),
        correctAnswer = "他们,如同,亲,兄弟。",
        audioToSpeak = "他们如同亲兄弟。"
    )
)

val bab110Stage6Part2Exercises = listOf(
    Exercise(
        id = "u110_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同一",
        targetPinyin = "tóngyī",
        targetTranslation = "Sama / tunggal",
        correctAnswer = "Sama / tunggal",
        audioToSpeak = "同一",
        pictureOptions = listOf(
            PictureOption("u110_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u110_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u110_s6_p2_opt1_1", "Sama / tunggal", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u110_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "如同",
        targetPinyin = "rútóng",
        targetTranslation = "Bagaikan / seperti",
        correctAnswer = "Bagaikan / seperti",
        audioToSpeak = "如同",
        pictureOptions = listOf(
            PictureOption("u110_s6_p2_q2_pc1_opt4", "Bagaikan / seperti", "", R.drawable.art_two_friends, true),
            PictureOption("u110_s6_p2_q2_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u110_s6_p2_q2_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u110_s6_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u110_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s6_p2_m2_1", "如同", "rútóng", "Bagaikan / seperti"),
            MatchPairItem("u110_s6_p2_m2_2", "同一", "tóngyī", "Sama / tunggal")
        )
    ),

    Exercise(
        id = "u110_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sama / tunggal",
        sentenceWithBlank = "同一 (________)",
        targetHanzi = "同一",
        targetPinyin = "tóngyī",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "h", "s", "l"),
        audioToSpeak = "同一"
    ),

    Exercise(
        id = "u110_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这两个 词 有 同一 意思。",
        targetPinyin = "Zhèliǎngge cí yǒu tóngyī yìsi.",
        targetTranslation = "Kedua kata ini memiliki arti yang sama.",
        correctAnswer = "Kedua kata ini memiliki arti yang sama.",
        audioToSpeak = "这两个词有同一意思。",
        options = listOf(
            "Kedua kata ini memiliki arti yang sama.",
            "Banyak teman datang memberi selamat ulang tahun kepadanya.",
            "Semua orang duduk mengelilingi meja makan malam.",
            "Semoga kamu beruntung!"
        )
    ),

    Exercise(
        id = "u110_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "时间 如同 流水 过 得 很快。",
        targetPinyin = "Shíjiān rútóng liúshuǐ guò de hěnkuài.",
        targetTranslation = "Waktu berlalu sangat cepat bagaikan air mengalir.",
        correctAnswer = "Waktu berlalu sangat cepat bagaikan air mengalir.",
        illustrationRes = 0,
        audioToSpeak = "时间如同流水过得很快。",
        options = listOf(
            "Waktu berlalu sangat cepat bagaikan air mengalir.",
            "Mereka bagaikan saudara kandung.",
            "Kedua kata ini memiliki arti yang sama.",
            "Baju ini ukurannya pas sekali."
        )
    ),

    Exercise(
        id = "u110_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua kata ini memiliki arti yang sama.",
        targetHanzi = "这两个 词 有 同一 意思。",
        targetPinyin = "Zhèliǎngge cí yǒu tóngyī yìsi.",
        wordChips = listOf("有:yǒu", "同一:tóngyī", "意思。:yìsi.", "这两个:Zhèliǎngge", "词:cí"),
        correctAnswer = "这两个,词,有,同一,意思。",
        illustrationRes = 0,
        audioToSpeak = "这两个词有同一意思。"
    ),

    Exercise(
        id = "u110_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu berlalu sangat cepat bagaikan air mengalir.",
        targetHanzi = "时间 如同 流水 过 得 很快。",
        targetPinyin = "Shíjiān rútóng liúshuǐ guò de hěnkuài.",
        wordChips = listOf("时间:Shíjiān", "很快。:hěnkuài.", "过:guò", "如同:rútóng", "得:de", "流水:liúshuǐ"),
        correctAnswer = "时间,如同,流水,过,得,很快。",
        audioToSpeak = "时间如同流水过得很快。"
    )
)
