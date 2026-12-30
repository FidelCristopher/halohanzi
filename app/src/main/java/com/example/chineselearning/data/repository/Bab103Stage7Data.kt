package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab103Stage7Part1Exercises = listOf(
    Exercise(
        id = "u103_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请按一下门铃。",
        targetPinyin = "Qǐng àn yíxià ménlíng.",
        targetTranslation = "Tolong tekan bel pintu sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一下:yíxià", "按:àn", "请:Qǐng", "门铃。:ménlíng."),
        correctAnswer = "请,按,一下,门铃。",
        audioToSpeak = "请按一下门铃。"
    ),
    Exercise(
        id = "u103_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这事别管了。",
        targetPinyin = "Zhè shì bié guǎn le.",
        targetTranslation = "Urusan ini tidak usah diurus lagi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("别:bié", "管:guǎn", "事:shì", "了。:le.", "这:Zhè"),
        correctAnswer = "这,事,别,管,了。",
        audioToSpeak = "这事别管了。"
    ),
    Exercise(
        id = "u103_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请按一下门铃。",
        targetPinyin = "Qǐng àn yíxià ménlíng.",
        targetTranslation = "Tolong tekan bel pintu sebentar.",
        sentenceWithBlank = "____ 按 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "门铃。:ménlíng.", "一下:yíxià", "按:àn"),
        correctAnswer = "请,门铃。",
        audioToSpeak = "请按一下门铃。"
    ),
    Exercise(
        id = "u103_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这事别管了。",
        targetPinyin = "Zhè shì bié guǎn le.",
        targetTranslation = "Urusan ini tidak usah diurus lagi.",
        sentenceWithBlank = "____ 事 别 管 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "了。:le.", "别:bié", "管:guǎn"),
        correctAnswer = "这,了。",
        audioToSpeak = "这事别管了。"
    ),
    Exercise(
        id = "u103_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按",
        targetPinyin = "àn",
        targetTranslation = "Menurut / sesuai / menekan",
        correctAnswer = "Menurut / sesuai / menekan",
        audioToSpeak = "按",
        pictureOptions = listOf(
            PictureOption("u103_s7_p1_opt1_1", "Menurut / sesuai / menekan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u103_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u103_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管",
        targetPinyin = "guǎn",
        targetTranslation = "Mengelola / mengurus",
        correctAnswer = "Mengelola / mengurus",
        audioToSpeak = "管",
        pictureOptions = listOf(
            PictureOption("u103_s7_p1_opt2_1", "Mengelola / mengurus", "", R.drawable.art_person_guru, true),
            PictureOption("u103_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u103_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u103_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u103_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s7_p1_m3_1", "按", "àn", "Menurut / sesuai / menekan"),
            MatchPairItem("u103_s7_p1_m3_2", "管", "guǎn", "Mengelola / mengurus")
        )
    ),

    Exercise(
        id = "u103_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menurut / sesuai / menekan",
        sentenceWithBlank = "按 (________)",
        targetHanzi = "按",
        targetPinyin = "àn",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "按"
    ),

    Exercise(
        id = "u103_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelola / mengurus",
        sentenceWithBlank = "管 (________)",
        targetHanzi = "管",
        targetPinyin = "guǎn",
        correctAnswer = "guan",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "管"
    ),

    Exercise(
        id = "u103_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按 一下 门铃。",
        targetPinyin = "Qǐng àn yíxià ménlíng.",
        targetTranslation = "Tolong tekan bel pintu sebentar.",
        correctAnswer = "Tolong tekan bel pintu sebentar.",
        audioToSpeak = "请按一下门铃。",
        options = listOf(
            "Tolong tekan bel pintu sebentar.",
            "Jika ada waktu luang, datanglah menemuiku.",
            "Kalau ada pertanyaan jangan ragu tanya aku.",
            "Dia sangat tinggi, sedangkan aku pendek."
        )
    ),

    Exercise(
        id = "u103_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 事 别 管 了。",
        targetPinyin = "Zhè shì bié guǎn le.",
        targetTranslation = "Urusan ini tidak usah diurus lagi.",
        correctAnswer = "Urusan ini tidak usah diurus lagi.",
        illustrationRes = 0,
        audioToSpeak = "这事别管了。",
        options = listOf(
            "Urusan ini tidak usah diurus lagi.",
            "Baju ini bagus sekaligus hangat.",
            "Tolong tekan bel pintu sebentar.",
            "Silakan semua antre sesuai urutan untuk naik."
        )
    ),

    Exercise(
        id = "u103_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tekan bel pintu sebentar.",
        targetHanzi = "请 按 一下 门铃。",
        targetPinyin = "Qǐng àn yíxià ménlíng.",
        wordChips = listOf("一下:yíxià", "按:àn", "请:Qǐng", "门铃。:ménlíng."),
        correctAnswer = "请,按,一下,门铃。",
        illustrationRes = 0,
        audioToSpeak = "请按一下门铃。"
    ),

    Exercise(
        id = "u103_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Urusan ini tidak usah diurus lagi.",
        targetHanzi = "这 事 别 管 了。",
        targetPinyin = "Zhè shì bié guǎn le.",
        wordChips = listOf("别:bié", "管:guǎn", "事:shì", "了。:le.", "这:Zhè"),
        correctAnswer = "这,事,别,管,了。",
        audioToSpeak = "这事别管了。"
    )
)

val bab103Stage7Part2Exercises = listOf(
    Exercise(
        id = "u103_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管",
        targetPinyin = "guǎn",
        targetTranslation = "Mengelola / mengurus",
        correctAnswer = "Mengelola / mengurus",
        audioToSpeak = "管",
        pictureOptions = listOf(
            PictureOption("u103_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u103_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u103_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u103_s7_p2_opt1_1", "Mengelola / mengurus", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u103_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "按",
        targetPinyin = "àn",
        targetTranslation = "Menurut / sesuai / menekan",
        correctAnswer = "Menurut / sesuai / menekan",
        audioToSpeak = "按",
        pictureOptions = listOf(
            PictureOption("u103_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u103_s7_p2_q2_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u103_s7_p2_q2_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u103_s7_p2_q2_pc1_opt2", "Menurut / sesuai / menekan", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u103_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u103_s7_p2_m2_1", "按", "àn", "Menurut / sesuai / menekan"),
            MatchPairItem("u103_s7_p2_m2_2", "管", "guǎn", "Mengelola / mengurus")
        )
    ),

    Exercise(
        id = "u103_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengelola / mengurus",
        sentenceWithBlank = "管 (________)",
        targetHanzi = "管",
        targetPinyin = "guǎn",
        correctAnswer = "guan",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "管"
    ),

    Exercise(
        id = "u103_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 按 顺序 排队 上车。",
        targetPinyin = "Qǐng dàjiā àn shùnxù páiduì shàngchē.",
        targetTranslation = "Silakan semua antre sesuai urutan untuk naik.",
        correctAnswer = "Silakan semua antre sesuai urutan untuk naik.",
        audioToSpeak = "请大家按顺序排队上车。",
        options = listOf(
            "Silakan semua antre sesuai urutan untuk naik.",
            "Kalau ada pertanyaan jangan ragu tanya aku.",
            "Dia sangat tinggi, sedangkan aku pendek.",
            "Meskipun hujan, kami tetap harus bekerja."
        )
    ),

    Exercise(
        id = "u103_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "家里的 钱 都 是 妈妈 管。",
        targetPinyin = "Jiālǐde qián dōu shì māma guǎn.",
        targetTranslation = "Uang di rumah semuanya ibu yang mengelola.",
        correctAnswer = "Uang di rumah semuanya ibu yang mengelola.",
        illustrationRes = 0,
        audioToSpeak = "家里的钱都是妈妈管。",
        options = listOf(
            "Uang di rumah semuanya ibu yang mengelola.",
            "Tolong tekan bel pintu sebentar.",
            "Urusan ini tidak usah diurus lagi.",
            "Silakan semua antre sesuai urutan untuk naik."
        )
    ),

    Exercise(
        id = "u103_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan semua antre sesuai urutan untuk naik.",
        targetHanzi = "请 大家 按 顺序 排队 上车。",
        targetPinyin = "Qǐng dàjiā àn shùnxù páiduì shàngchē.",
        wordChips = listOf("按:àn", "顺序:shùnxù", "请:Qǐng", "上车。:shàngchē.", "大家:dàjiā", "排队:páiduì"),
        correctAnswer = "请,大家,按,顺序,排队,上车。",
        illustrationRes = 0,
        audioToSpeak = "请大家按顺序排队上车。"
    ),

    Exercise(
        id = "u103_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Uang di rumah semuanya ibu yang mengelola.",
        targetHanzi = "家里的 钱 都 是 妈妈 管。",
        targetPinyin = "Jiālǐde qián dōu shì māma guǎn.",
        wordChips = listOf("管。:guǎn.", "都:dōu", "家里的:Jiālǐde", "钱:qián", "是:shì", "妈妈:māma"),
        correctAnswer = "家里的,钱,都,是,妈妈,管。",
        audioToSpeak = "家里的钱都是妈妈管。"
    )
)
