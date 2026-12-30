package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab143Stage7Part1Exercises = listOf(
    Exercise(
        id = "u143_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开车千万别超速。",
        targetPinyin = "Kāichē qiānwàn bié chāosù.",
        targetTranslation = "Mengemudi jangan pernah mengebut.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开车:Kāichē", "超速。:chāosù.", "别:bié", "千万:qiānwàn"),
        correctAnswer = "开车,千万,别,超速。",
        audioToSpeak = "开车千万别超速。"
    ),
    Exercise(
        id = "u143_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教育的地位很高。",
        targetPinyin = "Jiàoyù de dìwèi hěn gāo.",
        targetTranslation = "Kedudukan pendidikan sangat tinggi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("教育:Jiàoyù", "的:de", "很:hěn", "高。:gāo.", "地位:dìwèi"),
        correctAnswer = "教育,的,地位,很,高。",
        audioToSpeak = "教育的地位很高。"
    ),
    Exercise(
        id = "u143_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开车千万别超速。",
        targetPinyin = "Kāichē qiānwàn bié chāosù.",
        targetTranslation = "Mengemudi jangan pernah mengebut.",
        sentenceWithBlank = "____ 千万 别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开车:Kāichē", "超速。:chāosù.", "别:bié", "千万:qiānwàn"),
        correctAnswer = "开车,超速。",
        audioToSpeak = "开车千万别超速。"
    ),
    Exercise(
        id = "u143_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教育的地位很高。",
        targetPinyin = "Jiàoyù de dìwèi hěn gāo.",
        targetTranslation = "Kedudukan pendidikan sangat tinggi.",
        sentenceWithBlank = "____ 的 地位 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教育:Jiàoyù", "高。:gāo.", "的:de", "很:hěn"),
        correctAnswer = "教育,高。",
        audioToSpeak = "教育的地位很高。"
    ),
    Exercise(
        id = "u143_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地位",
        targetPinyin = "dìwèi",
        targetTranslation = "kedudukan, status",
        correctAnswer = "kedudukan, status",
        audioToSpeak = "地位",
        pictureOptions = listOf(
            PictureOption("u143_s7_p1_opt1_1", "kedudukan, status", "", R.drawable.art_fam_chair, true),
            PictureOption("u143_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u143_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u143_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超速",
        targetPinyin = "chāosù",
        targetTranslation = "mengebut",
        correctAnswer = "mengebut",
        audioToSpeak = "超速",
        pictureOptions = listOf(
            PictureOption("u143_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u143_s7_p1_opt2_1", "mengebut", "", R.drawable.art_sport_running, true),
            PictureOption("u143_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u143_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u143_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s7_p1_m3_1", "地位", "dìwèi", "kedudukan, status"),
            MatchPairItem("u143_s7_p1_m3_2", "超速", "chāosù", "mengebut")
        )
    ),

    Exercise(
        id = "u143_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedudukan, status",
        sentenceWithBlank = "地位 (________)",
        targetHanzi = "地位",
        targetPinyin = "dìwèi",
        correctAnswer = "diwei",
        keyboardKeys = listOf("d", "i", "w", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "地位"
    ),

    Exercise(
        id = "u143_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengebut",
        sentenceWithBlank = "超速 (________)",
        targetHanzi = "超速",
        targetPinyin = "chāosù",
        correctAnswer = "chaosu",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "u", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "超速"
    ),

    Exercise(
        id = "u143_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 千万 别 超速。",
        targetPinyin = "Kāichē qiānwàn bié chāosù.",
        targetTranslation = "Mengemudi jangan pernah mengebut.",
        correctAnswer = "Mengemudi jangan pernah mengebut.",
        audioToSpeak = "开车千万别超速。",
        options = listOf(
            "Mengemudi jangan pernah mengebut.",
            "Semua orang berjalan santai menyusuri tepi sungai.",
            "Sekolah berjarak sangat dekat dari sini.",
            "Dia naik bus jarak jauh."
        )
    ),

    Exercise(
        id = "u143_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教育 的 地位 很 高。",
        targetPinyin = "Jiàoyù de dìwèi hěn gāo.",
        targetTranslation = "Kedudukan pendidikan sangat tinggi.",
        correctAnswer = "Kedudukan pendidikan sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "教育的地位很高。",
        options = listOf(
            "Kedudukan pendidikan sangat tinggi.",
            "Hari ini kita harus membersihkan kelas secara menyeluruh.",
            "Mengemudi jangan pernah mengebut.",
            "Mengebut di jalan tol sangat berbahaya."
        )
    ),

    Exercise(
        id = "u143_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengemudi jangan pernah mengebut.",
        targetHanzi = "开车 千万 别 超速。",
        targetPinyin = "Kāichē qiānwàn bié chāosù.",
        wordChips = listOf("开车:Kāichē", "超速。:chāosù.", "别:bié", "千万:qiānwàn"),
        correctAnswer = "开车,千万,别,超速。",
        illustrationRes = 0,
        audioToSpeak = "开车千万别超速。"
    ),

    Exercise(
        id = "u143_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedudukan pendidikan sangat tinggi.",
        targetHanzi = "教育 的 地位 很 高。",
        targetPinyin = "Jiàoyù de dìwèi hěn gāo.",
        wordChips = listOf("教育:Jiàoyù", "的:de", "很:hěn", "高。:gāo.", "地位:dìwèi"),
        correctAnswer = "教育,的,地位,很,高。",
        audioToSpeak = "教育的地位很高。"
    )
)

val bab143Stage7Part2Exercises = listOf(
    Exercise(
        id = "u143_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "超速",
        targetPinyin = "chāosù",
        targetTranslation = "mengebut",
        correctAnswer = "mengebut",
        audioToSpeak = "超速",
        pictureOptions = listOf(
            PictureOption("u143_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u143_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u143_s7_p2_opt1_1", "mengebut", "", R.drawable.art_sport_running, true),
            PictureOption("u143_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u143_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地位",
        targetPinyin = "dìwèi",
        targetTranslation = "kedudukan, status",
        correctAnswer = "kedudukan, status",
        audioToSpeak = "地位",
        pictureOptions = listOf(
            PictureOption("u143_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u143_s7_p2_q2_pc1_opt2", "kedudukan, status", "", R.drawable.art_fam_chair, true),
            PictureOption("u143_s7_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u143_s7_p2_q2_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u143_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u143_s7_p2_m2_1", "地位", "dìwèi", "kedudukan, status"),
            MatchPairItem("u143_s7_p2_m2_2", "超速", "chāosù", "mengebut")
        )
    ),

    Exercise(
        id = "u143_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengebut",
        sentenceWithBlank = "超速 (________)",
        targetHanzi = "超速",
        targetPinyin = "chāosù",
        correctAnswer = "chaosu",
        keyboardKeys = listOf("c", "h", "a", "o", "s", "u", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "超速"
    ),

    Exercise(
        id = "u143_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 高速 路上 超速 非常 危险。",
        targetPinyin = "Zài gāosù lùshàng chāosù fēicháng wēixiǎn.",
        targetTranslation = "Mengebut di jalan tol sangat berbahaya.",
        correctAnswer = "Mengebut di jalan tol sangat berbahaya.",
        audioToSpeak = "在高速路上超速非常危险。",
        options = listOf(
            "Mengebut di jalan tol sangat berbahaya.",
            "Sekolah berjarak sangat dekat dari sini.",
            "Dia naik bus jarak jauh.",
            "Selisih nilai kedua orang itu tidak besar."
        )
    ),

    Exercise(
        id = "u143_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 在 音乐界 地位 很 高。",
        targetPinyin = "Tā zài yīnyuèjiè dìwèi hěn gāo.",
        targetTranslation = "Kedudukannya di dunia musik sangat tinggi.",
        correctAnswer = "Kedudukannya di dunia musik sangat tinggi.",
        illustrationRes = 0,
        audioToSpeak = "他在音乐界地位很高。",
        options = listOf(
            "Kedudukannya di dunia musik sangat tinggi.",
            "Mengemudi jangan pernah mengebut.",
            "Kedudukan pendidikan sangat tinggi.",
            "Mengebut di jalan tol sangat berbahaya."
        )
    ),

    Exercise(
        id = "u143_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengebut di jalan tol sangat berbahaya.",
        targetHanzi = "在 高速 路上 超速 非常 危险。",
        targetPinyin = "Zài gāosù lùshàng chāosù fēicháng wēixiǎn.",
        wordChips = listOf("在:Zài", "超速:chāosù", "危险。:wēixiǎn.", "非常:fēicháng", "高速:gāosù", "路上:lùshàng"),
        correctAnswer = "在,高速,路上,超速,非常,危险。",
        illustrationRes = 0,
        audioToSpeak = "在高速路上超速非常危险。"
    ),

    Exercise(
        id = "u143_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedudukannya di dunia musik sangat tinggi.",
        targetHanzi = "他 在 音乐界 地位 很 高。",
        targetPinyin = "Tā zài yīnyuèjiè dìwèi hěn gāo.",
        wordChips = listOf("在:zài", "地位:dìwèi", "高。:gāo.", "音乐界:yīnyuèjiè", "他:Tā", "很:hěn"),
        correctAnswer = "他,在,音乐界,地位,很,高。",
        audioToSpeak = "他在音乐界地位很高。"
    )
)
