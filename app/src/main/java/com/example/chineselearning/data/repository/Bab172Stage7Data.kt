package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab172Stage7Part1Exercises = listOf(
    Exercise(
        id = "u172_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去医院挂号。",
        targetPinyin = "Wǒ qù yīyuàn guàhào.",
        targetTranslation = "Saya pergi ke rumah sakit untuk mendaftar.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("挂号。:guàhào.", "我:Wǒ", "医院:yīyuàn", "去:qù"),
        correctAnswer = "我,去,医院,挂号。",
        audioToSpeak = "我去医院挂号。"
    ),
    Exercise(
        id = "u172_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里有将近百人。",
        targetPinyin = "Zhèlǐ yǒu jiāngjìn bǎirén.",
        targetTranslation = "Di sini ada hampir seratus orang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:Zhèlǐ", "百人。:bǎirén.", "将近:jiāngjìn", "有:yǒu"),
        correctAnswer = "这里,有,将近,百人。",
        audioToSpeak = "这里有将近百人。"
    ),
    Exercise(
        id = "u172_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去医院挂号。",
        targetPinyin = "Wǒ qù yīyuàn guàhào.",
        targetTranslation = "Saya pergi ke rumah sakit untuk mendaftar.",
        sentenceWithBlank = "____ 去 医院 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "挂号。:guàhào.", "医院:yīyuàn", "去:qù"),
        correctAnswer = "我,挂号。",
        audioToSpeak = "我去医院挂号。"
    ),
    Exercise(
        id = "u172_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里有将近百人。",
        targetPinyin = "Zhèlǐ yǒu jiāngjìn bǎirén.",
        targetTranslation = "Di sini ada hampir seratus orang.",
        sentenceWithBlank = "____ 有 将近 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "百人。:bǎirén.", "将近:jiāngjìn", "有:yǒu"),
        correctAnswer = "这里,百人。",
        audioToSpeak = "这里有将近百人。"
    ),
    Exercise(
        id = "u172_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挂号",
        targetPinyin = "guàhào",
        targetTranslation = "Mendaftar antrean dokter",
        correctAnswer = "Mendaftar antrean dokter",
        audioToSpeak = "挂号",
        pictureOptions = listOf(
            PictureOption("u172_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u172_s7_p1_opt1_1", "Mendaftar antrean dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u172_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u172_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将近",
        targetPinyin = "jiāngjìn",
        targetTranslation = "Hampir / mendekati",
        correctAnswer = "Hampir / mendekati",
        audioToSpeak = "将近",
        pictureOptions = listOf(
            PictureOption("u172_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u172_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u172_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u172_s7_p1_opt2_1", "Hampir / mendekati", "", R.drawable.art_gram_future, true)
        )
    ),

    Exercise(
        id = "u172_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s7_p1_m3_1", "挂号", "guàhào", "Mendaftar antrean dokter"),
            MatchPairItem("u172_s7_p1_m3_2", "将近", "jiāngjìn", "Hampir / mendekati")
        )
    ),

    Exercise(
        id = "u172_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendaftar antrean dokter",
        sentenceWithBlank = "挂号 (________)",
        targetHanzi = "挂号",
        targetPinyin = "guàhào",
        correctAnswer = "guahao",
        keyboardKeys = listOf("g", "u", "a", "h", "o", "e", "i", "n", "s", "t", "l", "m"),
        audioToSpeak = "挂号"
    ),

    Exercise(
        id = "u172_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hampir / mendekati",
        sentenceWithBlank = "将近 (________)",
        targetHanzi = "将近",
        targetPinyin = "jiāngjìn",
        correctAnswer = "jiangjin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "将近"
    ),

    Exercise(
        id = "u172_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 医院 挂号。",
        targetPinyin = "Wǒ qù yīyuàn guàhào.",
        targetTranslation = "Saya pergi ke rumah sakit untuk mendaftar.",
        correctAnswer = "Saya pergi ke rumah sakit untuk mendaftar.",
        audioToSpeak = "我去医院挂号。",
        options = listOf(
            "Saya pergi ke rumah sakit untuk mendaftar.",
            "Pidatonya sederhana sekaligus jelas.",
            "Saya suka musik modern.",
            "Kota ini sangat modern."
        )
    ),

    Exercise(
        id = "u172_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 有 将近 百人。",
        targetPinyin = "Zhèlǐ yǒu jiāngjìn bǎirén.",
        targetTranslation = "Di sini ada hampir seratus orang.",
        correctAnswer = "Di sini ada hampir seratus orang.",
        illustrationRes = 0,
        audioToSpeak = "这里有将近百人。",
        options = listOf(
            "Di sini ada hampir seratus orang.",
            "Kereta baru mempersingkat waktu di perjalanan.",
            "Saya pergi ke rumah sakit untuk mendaftar.",
            "Sekarang bisa mendaftar antrean dokter lewat ponsel."
        )
    ),

    Exercise(
        id = "u172_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke rumah sakit untuk mendaftar.",
        targetHanzi = "我 去 医院 挂号。",
        targetPinyin = "Wǒ qù yīyuàn guàhào.",
        wordChips = listOf("挂号。:guàhào.", "我:Wǒ", "医院:yīyuàn", "去:qù"),
        correctAnswer = "我,去,医院,挂号。",
        illustrationRes = 0,
        audioToSpeak = "我去医院挂号。"
    ),

    Exercise(
        id = "u172_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini ada hampir seratus orang.",
        targetHanzi = "这里 有 将近 百人。",
        targetPinyin = "Zhèlǐ yǒu jiāngjìn bǎirén.",
        wordChips = listOf("这里:Zhèlǐ", "百人。:bǎirén.", "将近:jiāngjìn", "有:yǒu"),
        correctAnswer = "这里,有,将近,百人。",
        audioToSpeak = "这里有将近百人。"
    )
)

val bab172Stage7Part2Exercises = listOf(
    Exercise(
        id = "u172_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将近",
        targetPinyin = "jiāngjìn",
        targetTranslation = "Hampir / mendekati",
        correctAnswer = "Hampir / mendekati",
        audioToSpeak = "将近",
        pictureOptions = listOf(
            PictureOption("u172_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u172_s7_p2_opt1_1", "Hampir / mendekati", "", R.drawable.art_gram_future, true),
            PictureOption("u172_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u172_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u172_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挂号",
        targetPinyin = "guàhào",
        targetTranslation = "Mendaftar antrean dokter",
        correctAnswer = "Mendaftar antrean dokter",
        audioToSpeak = "挂号",
        pictureOptions = listOf(
            PictureOption("u172_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u172_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u172_s7_p2_q2_pc1_opt4", "Mendaftar antrean dokter", "", R.drawable.art_person_dokter, true),
            PictureOption("u172_s7_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u172_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u172_s7_p2_m2_1", "挂号", "guàhào", "Mendaftar antrean dokter"),
            MatchPairItem("u172_s7_p2_m2_2", "将近", "jiāngjìn", "Hampir / mendekati")
        )
    ),

    Exercise(
        id = "u172_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Hampir / mendekati",
        sentenceWithBlank = "将近 (________)",
        targetHanzi = "将近",
        targetPinyin = "jiāngjìn",
        correctAnswer = "jiangjin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "将近"
    ),

    Exercise(
        id = "u172_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现在 可以 用 手机 在线 挂号。",
        targetPinyin = "Xiànzài kěyǐ yòng shǒujī zàixiàn guàhào.",
        targetTranslation = "Sekarang bisa mendaftar antrean dokter lewat ponsel.",
        correctAnswer = "Sekarang bisa mendaftar antrean dokter lewat ponsel.",
        audioToSpeak = "现在可以用手机在线挂号。",
        options = listOf(
            "Sekarang bisa mendaftar antrean dokter lewat ponsel.",
            "Saya suka musik modern.",
            "Kota ini sangat modern.",
            "Saya sedang belajar sejarah modern awal Tiongkok."
        )
    ),

    Exercise(
        id = "u172_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 学 汉语 已经 将近 三年。",
        targetPinyin = "Wǒ xué Hànyǔ yǐjīng jiāngjìn sānnián.",
        targetTranslation = "Saya belajar bahasa Mandarin sudah hampir tiga tahun.",
        correctAnswer = "Saya belajar bahasa Mandarin sudah hampir tiga tahun.",
        illustrationRes = 0,
        audioToSpeak = "我学汉语已经将近三年。",
        options = listOf(
            "Saya belajar bahasa Mandarin sudah hampir tiga tahun.",
            "Saya pergi ke rumah sakit untuk mendaftar.",
            "Di sini ada hampir seratus orang.",
            "Sekarang bisa mendaftar antrean dokter lewat ponsel."
        )
    ),

    Exercise(
        id = "u172_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang bisa mendaftar antrean dokter lewat ponsel.",
        targetHanzi = "现在 可以 用 手机 在线 挂号。",
        targetPinyin = "Xiànzài kěyǐ yòng shǒujī zàixiàn guàhào.",
        wordChips = listOf("可以:kěyǐ", "现在:Xiànzài", "在线:zàixiàn", "手机:shǒujī", "用:yòng", "挂号。:guàhào."),
        correctAnswer = "现在,可以,用,手机,在线,挂号。",
        illustrationRes = 0,
        audioToSpeak = "现在可以用手机在线挂号。"
    ),

    Exercise(
        id = "u172_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya belajar bahasa Mandarin sudah hampir tiga tahun.",
        targetHanzi = "我 学 汉语 已经 将近 三年。",
        targetPinyin = "Wǒ xué Hànyǔ yǐjīng jiāngjìn sānnián.",
        wordChips = listOf("三年。:sānnián.", "已经:yǐjīng", "汉语:Hànyǔ", "将近:jiāngjìn", "我:Wǒ", "学:xué"),
        correctAnswer = "我,学,汉语,已经,将近,三年。",
        audioToSpeak = "我学汉语已经将近三年。"
    )
)
