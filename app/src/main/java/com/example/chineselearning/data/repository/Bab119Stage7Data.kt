package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab119Stage7Part1Exercises = listOf(
    Exercise(
        id = "u119_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这朵玫瑰很红。",
        targetPinyin = "Zhè duǒ méigui hěn hóng.",
        targetTranslation = "Sekuntum mawar ini sangat merah.",
        dialogueSpeakerText = "他今天显得很高兴。",
        dialogueSpeakerPinyin = "Tā jīntiān xiǎnde hěn gāoxìng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("朵:duǒ", "这:Zhè", "很:hěn", "红。:hóng.", "玫瑰:méigui"),
        correctAnswer = "这,朵,玫瑰,很,红。",
        audioToSpeak = "这朵玫瑰很红。"
    ),
    Exercise(
        id = "u119_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他今天显得很高兴。",
        targetPinyin = "Tā jīntiān xiǎnde hěn gāoxìng.",
        targetTranslation = "Dia hari ini tampak sangat senang.",
        dialogueSpeakerText = "这朵玫瑰很红。",
        dialogueSpeakerPinyin = "Zhè duǒ méigui hěn hóng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:jīntiān", "高兴。:gāoxìng.", "很:hěn", "显得:xiǎnde", "他:Tā"),
        correctAnswer = "他,今天,显得,很,高兴。",
        audioToSpeak = "他今天显得很高兴。"
    ),
    Exercise(
        id = "u119_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这朵玫瑰很红。",
        targetPinyin = "Zhè duǒ méigui hěn hóng.",
        targetTranslation = "Sekuntum mawar ini sangat merah.",
        sentenceWithBlank = "____ 朵 玫瑰 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "红。:hóng.", "朵:duǒ", "很:hěn"),
        correctAnswer = "这,红。",
        audioToSpeak = "这朵玫瑰很红。"
    ),
    Exercise(
        id = "u119_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他今天显得很高兴。",
        targetPinyin = "Tā jīntiān xiǎnde hěn gāoxìng.",
        targetTranslation = "Dia hari ini tampak sangat senang.",
        sentenceWithBlank = "____ 今天 显得 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "高兴。:gāoxìng.", "今天:jīntiān", "很:hěn"),
        correctAnswer = "他,高兴。",
        audioToSpeak = "他今天显得很高兴。"
    ),
    Exercise(
        id = "u119_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显得",
        targetPinyin = "xiǎnde",
        targetTranslation = "Tampak / terlihat",
        correctAnswer = "Tampak / terlihat",
        audioToSpeak = "显得",
        pictureOptions = listOf(
            PictureOption("u119_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u119_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u119_s7_p1_opt1_1", "Tampak / terlihat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u119_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u119_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玫瑰",
        targetPinyin = "méigui",
        targetTranslation = "Bunga mawar",
        correctAnswer = "Bunga mawar",
        audioToSpeak = "玫瑰",
        pictureOptions = listOf(
            PictureOption("u119_s7_p1_opt2_1", "Bunga mawar", "", R.drawable.art_nature_flower, true),
            PictureOption("u119_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u119_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u119_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u119_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s7_p1_m3_1", "显得", "xiǎnde", "Tampak / terlihat"),
            MatchPairItem("u119_s7_p1_m3_2", "玫瑰", "méigui", "Bunga mawar")
        )
    ),

    Exercise(
        id = "u119_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tampak / terlihat",
        sentenceWithBlank = "显得 (________)",
        targetHanzi = "显得",
        targetPinyin = "xiǎnde",
        correctAnswer = "xiande",
        keyboardKeys = listOf("x", "i", "a", "n", "d", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "显得"
    ),

    Exercise(
        id = "u119_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bunga mawar",
        sentenceWithBlank = "玫瑰 (________)",
        targetHanzi = "玫瑰",
        targetPinyin = "méigui",
        correctAnswer = "meigui",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "玫瑰"
    ),

    Exercise(
        id = "u119_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 朵 玫瑰 很 红。",
        targetPinyin = "Zhè duǒ méigui hěn hóng.",
        targetTranslation = "Sekuntum mawar ini sangat merah.",
        correctAnswer = "Sekuntum mawar ini sangat merah.",
        audioToSpeak = "这朵玫瑰很红。",
        options = listOf(
            "Sekuntum mawar ini sangat merah.",
            "Cita rasa restoran ini sangat cocok dengan saya.",
            "Adik perempuan sangat suka makan makanan manis.",
            "Di atas meja ada beberapa camilan."
        )
    ),

    Exercise(
        id = "u119_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 今天 显得 很 高兴。",
        targetPinyin = "Tā jīntiān xiǎnde hěn gāoxìng.",
        targetTranslation = "Dia hari ini tampak sangat senang.",
        correctAnswer = "Dia hari ini tampak sangat senang.",
        illustrationRes = 0,
        audioToSpeak = "他今天显得很高兴。",
        options = listOf(
            "Dia hari ini tampak sangat senang.",
            "Tolong beli minyak goreng yang aman dikonsumsi.",
            "Sekuntum mawar ini sangat merah.",
            "Memakai baju putih terlihat sangat bersih."
        )
    ),

    Exercise(
        id = "u119_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekuntum mawar ini sangat merah.",
        targetHanzi = "这 朵 玫瑰 很 红。",
        targetPinyin = "Zhè duǒ méigui hěn hóng.",
        wordChips = listOf("朵:duǒ", "这:Zhè", "很:hěn", "红。:hóng.", "玫瑰:méigui"),
        correctAnswer = "这,朵,玫瑰,很,红。",
        illustrationRes = 0,
        audioToSpeak = "这朵玫瑰很红。"
    ),

    Exercise(
        id = "u119_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia hari ini tampak sangat senang.",
        targetHanzi = "他 今天 显得 很 高兴。",
        targetPinyin = "Tā jīntiān xiǎnde hěn gāoxìng.",
        wordChips = listOf("今天:jīntiān", "高兴。:gāoxìng.", "很:hěn", "显得:xiǎnde", "他:Tā"),
        correctAnswer = "他,今天,显得,很,高兴。",
        audioToSpeak = "他今天显得很高兴。"
    )
)

val bab119Stage7Part2Exercises = listOf(
    Exercise(
        id = "u119_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "玫瑰",
        targetPinyin = "méigui",
        targetTranslation = "Bunga mawar",
        correctAnswer = "Bunga mawar",
        audioToSpeak = "玫瑰",
        pictureOptions = listOf(
            PictureOption("u119_s7_p2_opt1_4", "bunga", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u119_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s7_p2_opt1_1", "Bunga mawar", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u119_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显得",
        targetPinyin = "xiǎnde",
        targetTranslation = "Tampak / terlihat",
        correctAnswer = "Tampak / terlihat",
        audioToSpeak = "显得",
        pictureOptions = listOf(
            PictureOption("u119_s7_p2_q2_pc1_opt1", "Tampak / terlihat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u119_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u119_s7_p2_q2_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u119_s7_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u119_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s7_p2_m2_1", "显得", "xiǎnde", "Tampak / terlihat"),
            MatchPairItem("u119_s7_p2_m2_2", "玫瑰", "méigui", "Bunga mawar")
        )
    ),

    Exercise(
        id = "u119_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bunga mawar",
        sentenceWithBlank = "玫瑰 (________)",
        targetHanzi = "玫瑰",
        targetPinyin = "méigui",
        correctAnswer = "meigui",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "玫瑰"
    ),

    Exercise(
        id = "u119_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "穿 白色 衣服 显得 非常 干净。",
        targetPinyin = "Chuān báisè yīfu xiǎnde fēicháng gānjìng.",
        targetTranslation = "Memakai baju putih terlihat sangat bersih.",
        correctAnswer = "Memakai baju putih terlihat sangat bersih.",
        audioToSpeak = "穿白色衣服显得非常干净。",
        options = listOf(
            "Memakai baju putih terlihat sangat bersih.",
            "Adik perempuan sangat suka makan makanan manis.",
            "Di atas meja ada beberapa camilan.",
            "Akhir pekan ini mari kita makan makanan Barat bersama."
        )
    ),

    Exercise(
        id = "u119_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 给 妈妈 买了 一束 玫瑰。",
        targetPinyin = "Bàba gěi māma mǎile yíshù méigui.",
        targetTranslation = "Ayah membelikan ibu seikat bunga mawar.",
        correctAnswer = "Ayah membelikan ibu seikat bunga mawar.",
        illustrationRes = 0,
        audioToSpeak = "爸爸给妈妈买了一束玫瑰。",
        options = listOf(
            "Ayah membelikan ibu seikat bunga mawar.",
            "Sekuntum mawar ini sangat merah.",
            "Dia hari ini tampak sangat senang.",
            "Memakai baju putih terlihat sangat bersih."
        )
    ),

    Exercise(
        id = "u119_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memakai baju putih terlihat sangat bersih.",
        targetHanzi = "穿 白色 衣服 显得 非常 干净。",
        targetPinyin = "Chuān báisè yīfu xiǎnde fēicháng gānjìng.",
        wordChips = listOf("显得:xiǎnde", "干净。:gānjìng.", "穿:Chuān", "衣服:yīfu", "非常:fēicháng", "白色:báisè"),
        correctAnswer = "穿,白色,衣服,显得,非常,干净。",
        illustrationRes = 0,
        audioToSpeak = "穿白色衣服显得非常干净。"
    ),

    Exercise(
        id = "u119_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah membelikan ibu seikat bunga mawar.",
        targetHanzi = "爸爸 给 妈妈 买了 一束 玫瑰。",
        targetPinyin = "Bàba gěi māma mǎile yíshù méigui.",
        wordChips = listOf("给:gěi", "爸爸:Bàba", "买了:mǎile", "玫瑰。:méigui.", "妈妈:māma", "一束:yíshù"),
        correctAnswer = "爸爸,给,妈妈,买了,一束,玫瑰。",
        audioToSpeak = "爸爸给妈妈买了一束玫瑰。"
    )
)
