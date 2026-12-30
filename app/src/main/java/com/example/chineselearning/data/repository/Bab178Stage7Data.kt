package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage7Part1Exercises = listOf(
    Exercise(
        id = "u178_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌曲很好听。",
        targetPinyin = "Zhè shǒu gēqǔ hěn hǎotīng.",
        targetTranslation = "Lagu ini sangat enak didengar.",
        dialogueSpeakerText = "哥哥很喜欢摄影。",
        dialogueSpeakerPinyin = "Gēge hěn xǐhuan shèyǐng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "这:Zhè", "歌曲:gēqǔ", "好听。:hǎotīng.", "首:shǒu"),
        correctAnswer = "这,首,歌曲,很,好听。",
        audioToSpeak = "这首歌曲很好听。"
    ),
    Exercise(
        id = "u178_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "哥哥很喜欢摄影。",
        targetPinyin = "Gēge hěn xǐhuan shèyǐng.",
        targetTranslation = "Kakak laki-laki sangat suka fotografi.",
        dialogueSpeakerText = "这首歌曲很好听。",
        dialogueSpeakerPinyin = "Zhè shǒu gēqǔ hěn hǎotīng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "摄影。:shèyǐng.", "哥哥:Gēge", "很:hěn"),
        correctAnswer = "哥哥,很,喜欢,摄影。",
        audioToSpeak = "哥哥很喜欢摄影。"
    ),
    Exercise(
        id = "u178_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌曲很好听。",
        targetPinyin = "Zhè shǒu gēqǔ hěn hǎotīng.",
        targetTranslation = "Lagu ini sangat enak didengar.",
        sentenceWithBlank = "____ 首 歌曲 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好听。:hǎotīng.", "很:hěn", "歌曲:gēqǔ"),
        correctAnswer = "这,好听。",
        audioToSpeak = "这首歌曲很好听。"
    ),
    Exercise(
        id = "u178_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "哥哥很喜欢摄影。",
        targetPinyin = "Gēge hěn xǐhuan shèyǐng.",
        targetTranslation = "Kakak laki-laki sangat suka fotografi.",
        sentenceWithBlank = "____ 很 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("哥哥:Gēge", "摄影。:shèyǐng.", "喜欢:xǐhuan", "很:hěn"),
        correctAnswer = "哥哥,摄影。",
        audioToSpeak = "哥哥很喜欢摄影。"
    ),
    Exercise(
        id = "u178_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌曲",
        targetPinyin = "gēqǔ",
        targetTranslation = "lagu",
        correctAnswer = "lagu",
        audioToSpeak = "歌曲",
        pictureOptions = listOf(
            PictureOption("u178_s7_p1_opt1_1", "lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u178_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄影",
        targetPinyin = "shèyǐng",
        targetTranslation = "fotografi, memotret",
        correctAnswer = "fotografi, memotret",
        audioToSpeak = "摄影",
        pictureOptions = listOf(
            PictureOption("u178_s7_p1_opt2_1", "fotografi, memotret", "", R.drawable.art_digi_camera, true),
            PictureOption("u178_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u178_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s7_p1_m3_1", "歌曲", "gēqǔ", "lagu"),
            MatchPairItem("u178_s7_p1_m3_2", "摄影", "shèyǐng", "fotografi, memotret")
        )
    ),

    Exercise(
        id = "u178_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu",
        sentenceWithBlank = "歌曲 (________)",
        targetHanzi = "歌曲",
        targetPinyin = "gēqǔ",
        correctAnswer = "gequ",
        keyboardKeys = listOf("g", "e", "q", "u", "a", "i", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "歌曲"
    ),

    Exercise(
        id = "u178_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fotografi, memotret",
        sentenceWithBlank = "摄影 (________)",
        targetHanzi = "摄影",
        targetPinyin = "shèyǐng",
        correctAnswer = "sheying",
        keyboardKeys = listOf("s", "h", "e", "y", "i", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "摄影"
    ),

    Exercise(
        id = "u178_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首 歌曲 很 好听。",
        targetPinyin = "Zhè shǒu gēqǔ hěn hǎotīng.",
        targetTranslation = "Lagu ini sangat enak didengar.",
        correctAnswer = "Lagu ini sangat enak didengar.",
        audioToSpeak = "这首歌曲很好听。",
        options = listOf(
            "Lagu ini sangat enak didengar.",
            "Di dalam taman dipasang banyak kursi.",
            "Soal ini sangat sulit.",
            "Ibu menasihati saya agar tidur lebih awal."
        )
    ),

    Exercise(
        id = "u178_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "哥哥 很 喜欢 摄影。",
        targetPinyin = "Gēge hěn xǐhuan shèyǐng.",
        targetTranslation = "Kakak laki-laki sangat suka fotografi.",
        correctAnswer = "Kakak laki-laki sangat suka fotografi.",
        illustrationRes = 0,
        audioToSpeak = "哥哥很喜欢摄影。",
        options = listOf(
            "Kakak laki-laki sangat suka fotografi.",
            "Ia berlari secepat angin.",
            "Lagu ini sangat enak didengar.",
            "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih."
        )
    ),

    Exercise(
        id = "u178_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lagu ini sangat enak didengar.",
        targetHanzi = "这 首 歌曲 很 好听。",
        targetPinyin = "Zhè shǒu gēqǔ hěn hǎotīng.",
        wordChips = listOf("很:hěn", "这:Zhè", "歌曲:gēqǔ", "好听。:hǎotīng.", "首:shǒu"),
        correctAnswer = "这,首,歌曲,很,好听。",
        illustrationRes = 0,
        audioToSpeak = "这首歌曲很好听。"
    ),

    Exercise(
        id = "u178_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki sangat suka fotografi.",
        targetHanzi = "哥哥 很 喜欢 摄影。",
        targetPinyin = "Gēge hěn xǐhuan shèyǐng.",
        wordChips = listOf("喜欢:xǐhuan", "摄影。:shèyǐng.", "哥哥:Gēge", "很:hěn"),
        correctAnswer = "哥哥,很,喜欢,摄影。",
        audioToSpeak = "哥哥很喜欢摄影。"
    )
)

val bab178Stage7Part2Exercises = listOf(
    Exercise(
        id = "u178_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摄影",
        targetPinyin = "shèyǐng",
        targetTranslation = "fotografi, memotret",
        correctAnswer = "fotografi, memotret",
        audioToSpeak = "摄影",
        pictureOptions = listOf(
            PictureOption("u178_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u178_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u178_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u178_s7_p2_opt1_1", "fotografi, memotret", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u178_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌曲",
        targetPinyin = "gēqǔ",
        targetTranslation = "lagu",
        correctAnswer = "lagu",
        audioToSpeak = "歌曲",
        pictureOptions = listOf(
            PictureOption("u178_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s7_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s7_p2_q2_pc1_opt4", "lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u178_s7_p2_q2_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u178_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s7_p2_m2_1", "歌曲", "gēqǔ", "lagu"),
            MatchPairItem("u178_s7_p2_m2_2", "摄影", "shèyǐng", "fotografi, memotret")
        )
    ),

    Exercise(
        id = "u178_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "fotografi, memotret",
        sentenceWithBlank = "摄影 (________)",
        targetHanzi = "摄影",
        targetPinyin = "shèyǐng",
        correctAnswer = "sheying",
        keyboardKeys = listOf("s", "h", "e", "y", "i", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "摄影"
    ),

    Exercise(
        id = "u178_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每天 听 中文 歌曲 练习。",
        targetPinyin = "Wǒ měitiān tīng Zhōngwén gēqǔ liànxí.",
        targetTranslation = "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih.",
        correctAnswer = "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih.",
        audioToSpeak = "我每天听中文歌曲练习。",
        options = listOf(
            "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih.",
            "Soal ini sangat sulit.",
            "Ibu menasihati saya agar tidur lebih awal.",
            "Peristiwa itu menarik perhatian semua orang."
        )
    ),

    Exercise(
        id = "u178_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我和 朋友 去 公园 摄影。",
        targetPinyin = "Zhōumò wǒhé péngyou qù gōngyuán shèyǐng.",
        targetTranslation = "Akhir pekan saya dan teman pergi ke taman untuk memotret.",
        correctAnswer = "Akhir pekan saya dan teman pergi ke taman untuk memotret.",
        illustrationRes = 0,
        audioToSpeak = "周末我和朋友去公园摄影。",
        options = listOf(
            "Akhir pekan saya dan teman pergi ke taman untuk memotret.",
            "Lagu ini sangat enak didengar.",
            "Kakak laki-laki sangat suka fotografi.",
            "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih."
        )
    ),

    Exercise(
        id = "u178_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mendengarkan lagu Mandarin setiap hari untuk berlatih.",
        targetHanzi = "我 每天 听 中文 歌曲 练习。",
        targetPinyin = "Wǒ měitiān tīng Zhōngwén gēqǔ liànxí.",
        wordChips = listOf("我:Wǒ", "中文:Zhōngwén", "每天:měitiān", "听:tīng", "歌曲:gēqǔ", "练习。:liànxí."),
        correctAnswer = "我,每天,听,中文,歌曲,练习。",
        illustrationRes = 0,
        audioToSpeak = "我每天听中文歌曲练习。"
    ),

    Exercise(
        id = "u178_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya dan teman pergi ke taman untuk memotret.",
        targetHanzi = "周末 我和 朋友 去 公园 摄影。",
        targetPinyin = "Zhōumò wǒhé péngyou qù gōngyuán shèyǐng.",
        wordChips = listOf("公园:gōngyuán", "周末:Zhōumò", "摄影。:shèyǐng.", "朋友:péngyou", "我和:wǒhé", "去:qù"),
        correctAnswer = "周末,我和,朋友,去,公园,摄影。",
        audioToSpeak = "周末我和朋友去公园摄影。"
    )
)
