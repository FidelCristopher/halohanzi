package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage5Part1Exercises = listOf(
    Exercise(
        id = "u86_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的心很善良。",
        targetPinyin = "Tā de xīn hěn shànliáng.",
        targetTranslation = "Hatinya sangat baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("善良。:shànliáng.", "的:de", "她:Tā", "很:hěn", "心:xīn"),
        correctAnswer = "她,的,心,很,善良。",
        audioToSpeak = "她的心很善良。"
    ),
    Exercise(
        id = "u86_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他内心很高兴。",
        targetPinyin = "Tā nèixīn hěn gāoxìng.",
        targetTranslation = "Di dalam hatinya dia sangat senang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("内心:nèixīn", "很:hěn", "他:Tā", "高兴。:gāoxìng."),
        correctAnswer = "他,内心,很,高兴。",
        audioToSpeak = "他内心很高兴。"
    ),
    Exercise(
        id = "u86_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的心很善良。",
        targetPinyin = "Tā de xīn hěn shànliáng.",
        targetTranslation = "Hatinya sangat baik.",
        sentenceWithBlank = "____ 的 心 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "善良。:shànliáng.", "的:de", "很:hěn"),
        correctAnswer = "她,善良。",
        audioToSpeak = "她的心很善良。"
    ),
    Exercise(
        id = "u86_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他内心很高兴。",
        targetPinyin = "Tā nèixīn hěn gāoxìng.",
        targetTranslation = "Di dalam hatinya dia sangat senang.",
        sentenceWithBlank = "____ 内心 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "高兴。:gāoxìng.", "内心:nèixīn", "很:hěn"),
        correctAnswer = "他,高兴。",
        audioToSpeak = "他内心很高兴。"
    ),
    Exercise(
        id = "u86_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心",
        targetPinyin = "xīn",
        targetTranslation = "Jantung / hati",
        correctAnswer = "Jantung / hati",
        audioToSpeak = "心",
        pictureOptions = listOf(
            PictureOption("u86_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u86_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u86_s5_p1_opt1_1", "Jantung / hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u86_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内心",
        targetPinyin = "nèixīn",
        targetTranslation = "Hati / batin",
        correctAnswer = "Hati / batin",
        audioToSpeak = "内心",
        pictureOptions = listOf(
            PictureOption("u86_s5_p1_opt2_1", "Hati / batin", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u86_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u86_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感",
        targetPinyin = "gǎn",
        targetTranslation = "Rasa / perasaan",
        correctAnswer = "Rasa / perasaan",
        audioToSpeak = "感",
        pictureOptions = listOf(
            PictureOption("u86_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u86_s5_p1_q3_pc1_opt4", "Rasa / perasaan", "", R.drawable.art_rel_care, true),
            PictureOption("u86_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u86_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u86_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s5_p1_m3_1", "心", "xīn", "Jantung / hati"),
            MatchPairItem("u86_s5_p1_m3_2", "内心", "nèixīn", "Hati / batin"),
            MatchPairItem("u86_s5_p1_m3_3", "感", "gǎn", "Rasa / perasaan")
        )
    ),

    Exercise(
        id = "u86_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jantung / hati",
        sentenceWithBlank = "心 (________)",
        targetHanzi = "心",
        targetPinyin = "xīn",
        correctAnswer = "xin",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "心"
    ),

    Exercise(
        id = "u86_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hati / batin",
        sentenceWithBlank = "内心 (________)",
        targetHanzi = "内心",
        targetPinyin = "nèixīn",
        correctAnswer = "neixin",
        keyboardKeys = listOf("n", "e", "i", "x", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "内心"
    ),

    Exercise(
        id = "u86_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 的 心 很 善良。",
        targetPinyin = "Tā de xīn hěn shànliáng.",
        targetTranslation = "Hatinya sangat baik.",
        correctAnswer = "Hatinya sangat baik.",
        audioToSpeak = "她的心很善良。",
        options = listOf(
            "Hatinya sangat baik.",
            "Kamu batuk, cepat minum air hangat.",
            "Kakinya terluka.",
            "Kepala saya sangat sakit."
        )
    ),

    Exercise(
        id = "u86_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 内心 很 高兴。",
        targetPinyin = "Tā nèixīn hěn gāoxìng.",
        targetTranslation = "Di dalam hatinya dia sangat senang.",
        correctAnswer = "Di dalam hatinya dia sangat senang.",
        illustrationRes = 0,
        audioToSpeak = "他内心很高兴。",
        options = listOf(
            "Di dalam hatinya dia sangat senang.",
            "Tempat ini memberi saya rasa aman.",
            "Setelah berlari, jantung saya berdetak sangat cepat.",
            "Besok saya pergi pemeriksaan medis."
        )
    ),

    Exercise(
        id = "u86_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hatinya sangat baik.",
        targetHanzi = "她 的 心 很 善良。",
        targetPinyin = "Tā de xīn hěn shànliáng.",
        wordChips = listOf("善良。:shànliáng.", "的:de", "她:Tā", "很:hěn", "心:xīn"),
        correctAnswer = "她,的,心,很,善良。",
        illustrationRes = 0,
        audioToSpeak = "她的心很善良。"
    ),

    Exercise(
        id = "u86_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam hatinya dia sangat senang.",
        targetHanzi = "他 内心 很 高兴。",
        targetPinyin = "Tā nèixīn hěn gāoxìng.",
        wordChips = listOf("内心:nèixīn", "很:hěn", "他:Tā", "高兴。:gāoxìng."),
        correctAnswer = "他,内心,很,高兴。",
        audioToSpeak = "他内心很高兴。"
    )
)

val bab86Stage5Part2Exercises = listOf(
    Exercise(
        id = "u86_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内心",
        targetPinyin = "nèixīn",
        targetTranslation = "Hati / batin",
        correctAnswer = "Hati / batin",
        audioToSpeak = "内心",
        pictureOptions = listOf(
            PictureOption("u86_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u86_s5_p2_opt1_1", "Hati / batin", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u86_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u86_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感",
        targetPinyin = "gǎn",
        targetTranslation = "Rasa / perasaan",
        correctAnswer = "Rasa / perasaan",
        audioToSpeak = "感",
        pictureOptions = listOf(
            PictureOption("u86_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u86_s5_p2_opt2_1", "Rasa / perasaan", "", R.drawable.art_rel_care, true),
            PictureOption("u86_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u86_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u86_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心",
        targetPinyin = "xīn",
        targetTranslation = "Jantung / hati",
        correctAnswer = "Jantung / hati",
        audioToSpeak = "心",
        pictureOptions = listOf(
            PictureOption("u86_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u86_s5_p2_q3_pc1_opt2", "Jantung / hati", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u86_s5_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u86_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s5_p2_m3_1", "心", "xīn", "Jantung / hati"),
            MatchPairItem("u86_s5_p2_m3_2", "内心", "nèixīn", "Hati / batin"),
            MatchPairItem("u86_s5_p2_m3_3", "感", "gǎn", "Rasa / perasaan")
        )
    ),

    Exercise(
        id = "u86_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hati / batin",
        sentenceWithBlank = "内心 (________)",
        targetHanzi = "内心",
        targetPinyin = "nèixīn",
        correctAnswer = "neixin",
        keyboardKeys = listOf("n", "e", "i", "x", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "内心"
    ),

    Exercise(
        id = "u86_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rasa / perasaan",
        sentenceWithBlank = "感 (________)",
        targetHanzi = "感",
        targetPinyin = "gǎn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "感"
    ),

    Exercise(
        id = "u86_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 地方 给 我 安全 感。",
        targetPinyin = "Zhège dìfang gěi wǒ ānquán gǎn.",
        targetTranslation = "Tempat ini memberi saya rasa aman.",
        correctAnswer = "Tempat ini memberi saya rasa aman.",
        audioToSpeak = "这个地方给我安全感。",
        options = listOf(
            "Tempat ini memberi saya rasa aman.",
            "Kakinya terluka.",
            "Kepala saya sangat sakit.",
            "Tanganmu berdarah!"
        )
    ),

    Exercise(
        id = "u86_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "跑步 后， 我 的 心跳 很快。",
        targetPinyin = "Pǎobù hòu, wǒ de xīntiào hěnkuài.",
        targetTranslation = "Setelah berlari, jantung saya berdetak sangat cepat.",
        correctAnswer = "Setelah berlari, jantung saya berdetak sangat cepat.",
        illustrationRes = 0,
        audioToSpeak = "跑步后，我的心跳很快。",
        options = listOf(
            "Setelah berlari, jantung saya berdetak sangat cepat.",
            "Tempat ini memberi saya rasa aman.",
            "Besok saya pergi pemeriksaan medis.",
            "Suhu tubuhmu normal."
        )
    ),

    Exercise(
        id = "u86_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tempat ini memberi saya rasa aman.",
        targetHanzi = "这个 地方 给 我 安全 感。",
        targetPinyin = "Zhège dìfang gěi wǒ ānquán gǎn.",
        wordChips = listOf("地方:dìfang", "感。:gǎn.", "安全:ānquán", "给:gěi", "我:wǒ", "这个:Zhège"),
        correctAnswer = "这个,地方,给,我,安全,感。",
        illustrationRes = 0,
        audioToSpeak = "这个地方给我安全感。"
    ),

    Exercise(
        id = "u86_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berlari, jantung saya berdetak sangat cepat.",
        targetHanzi = "跑步 后， 我 的 心跳 很快。",
        targetPinyin = "Pǎobù hòu, wǒ de xīntiào hěnkuài.",
        wordChips = listOf("跑步:Pǎobù", "我:wǒ", "心跳:xīntiào", "很快。:hěnkuài.", "后，:hòu,", "的:de"),
        correctAnswer = "跑步,后，,我,的,心跳,很快。",
        audioToSpeak = "跑步后，我的心跳很快。"
    )
)
