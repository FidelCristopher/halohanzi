package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage6Part1Exercises = listOf(
    Exercise(
        id = "u99_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气多么好！",
        targetPinyin = "Jīntiān tiānqì duōme hǎo!",
        targetTranslation = "Betapa cerahnya cuaca hari ini!",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("天气:tiānqì", "好！:hǎo!", "今天:Jīntiān", "多么:duōme"),
        correctAnswer = "今天,天气,多么,好！",
        audioToSpeak = "今天天气多么好！"
    ),
    Exercise(
        id = "u99_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他更加努力了。",
        targetPinyin = "Tā gèngjiā nǔlì le.",
        targetTranslation = "Dia menjadi semakin giat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "努力:nǔlì", "了。:le.", "更加:gèngjiā"),
        correctAnswer = "他,更加,努力,了。",
        audioToSpeak = "他更加努力了。"
    ),
    Exercise(
        id = "u99_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气多么好！",
        targetPinyin = "Jīntiān tiānqì duōme hǎo!",
        targetTranslation = "Betapa cerahnya cuaca hari ini!",
        sentenceWithBlank = "____ 天气 多么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好！:hǎo!", "天气:tiānqì", "多么:duōme"),
        correctAnswer = "今天,好！",
        audioToSpeak = "今天天气多么好！"
    ),
    Exercise(
        id = "u99_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他更加努力了。",
        targetPinyin = "Tā gèngjiā nǔlì le.",
        targetTranslation = "Dia menjadi semakin giat.",
        sentenceWithBlank = "____ 更加 努力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "努力:nǔlì", "更加:gèngjiā"),
        correctAnswer = "他,了。",
        audioToSpeak = "他更加努力了。"
    ),
    Exercise(
        id = "u99_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更加",
        targetPinyin = "gèngjiā",
        targetTranslation = "Semakin / lebih",
        correctAnswer = "Semakin / lebih",
        audioToSpeak = "更加",
        pictureOptions = listOf(
            PictureOption("u99_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u99_s6_p1_opt1_1", "Semakin / lebih", "", R.drawable.art_calendar_clock, true),
            PictureOption("u99_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u99_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多么",
        targetPinyin = "duōme",
        targetTranslation = "Betapa / sungguh",
        correctAnswer = "Betapa / sungguh",
        audioToSpeak = "多么",
        pictureOptions = listOf(
            PictureOption("u99_s6_p1_opt2_1", "Betapa / sungguh", "", R.drawable.art_rel_care, true),
            PictureOption("u99_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u99_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u99_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各个",
        targetPinyin = "gègè",
        targetTranslation = "Setiap / berbagai",
        correctAnswer = "Setiap / berbagai",
        audioToSpeak = "各个",
        pictureOptions = listOf(
            PictureOption("u99_s6_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u99_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u99_s6_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s6_p1_q3_pc1_opt4", "Setiap / berbagai", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u99_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s6_p1_m3_1", "更加", "gèngjiā", "Semakin / lebih"),
            MatchPairItem("u99_s6_p1_m3_2", "多么", "duōme", "Betapa / sungguh"),
            MatchPairItem("u99_s6_p1_m3_3", "各个", "gègè", "Setiap / berbagai")
        )
    ),

    Exercise(
        id = "u99_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Semakin / lebih",
        sentenceWithBlank = "更加 (________)",
        targetHanzi = "更加",
        targetPinyin = "gèngjiā",
        correctAnswer = "gengjia",
        keyboardKeys = listOf("g", "e", "n", "j", "i", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "更加"
    ),

    Exercise(
        id = "u99_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Betapa / sungguh",
        sentenceWithBlank = "多么 (________)",
        targetHanzi = "多么",
        targetPinyin = "duōme",
        correctAnswer = "duome",
        keyboardKeys = listOf("d", "u", "o", "m", "e", "a", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "多么"
    ),

    Exercise(
        id = "u99_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 多么 好！",
        targetPinyin = "Jīntiān tiānqì duōme hǎo!",
        targetTranslation = "Betapa cerahnya cuaca hari ini!",
        correctAnswer = "Betapa cerahnya cuaca hari ini!",
        audioToSpeak = "今天天气多么好！",
        options = listOf(
            "Betapa cerahnya cuaca hari ini!",
            "Sekitar Imlek sangat ramai.",
            "Bulan apa yang paling kamu suka?",
            "Aku belum pernah makan masakan ini sebelumnya."
        )
    ),

    Exercise(
        id = "u99_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 更加 努力 了。",
        targetPinyin = "Tā gèngjiā nǔlì le.",
        targetTranslation = "Dia menjadi semakin giat.",
        correctAnswer = "Dia menjadi semakin giat.",
        illustrationRes = 0,
        audioToSpeak = "他更加努力了。",
        options = listOf(
            "Dia menjadi semakin giat.",
            "Betapa cerahnya cuaca hari ini!",
            "Di sini ada siswa dari berbagai negara.",
            "Dengan bantuanmu, pekerjaan jadi semakin lancar."
        )
    ),

    Exercise(
        id = "u99_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Betapa cerahnya cuaca hari ini!",
        targetHanzi = "今天 天气 多么 好！",
        targetPinyin = "Jīntiān tiānqì duōme hǎo!",
        wordChips = listOf("天气:tiānqì", "好！:hǎo!", "今天:Jīntiān", "多么:duōme"),
        correctAnswer = "今天,天气,多么,好！",
        illustrationRes = 0,
        audioToSpeak = "今天天气多么好！"
    ),

    Exercise(
        id = "u99_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menjadi semakin giat.",
        targetHanzi = "他 更加 努力 了。",
        targetPinyin = "Tā gèngjiā nǔlì le.",
        wordChips = listOf("他:Tā", "努力:nǔlì", "了。:le.", "更加:gèngjiā"),
        correctAnswer = "他,更加,努力,了。",
        audioToSpeak = "他更加努力了。"
    )
)

val bab99Stage6Part2Exercises = listOf(
    Exercise(
        id = "u99_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多么",
        targetPinyin = "duōme",
        targetTranslation = "Betapa / sungguh",
        correctAnswer = "Betapa / sungguh",
        audioToSpeak = "多么",
        pictureOptions = listOf(
            PictureOption("u99_s6_p2_opt1_1", "Betapa / sungguh", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u99_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u99_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u99_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各个",
        targetPinyin = "gègè",
        targetTranslation = "Setiap / berbagai",
        correctAnswer = "Setiap / berbagai",
        audioToSpeak = "各个",
        pictureOptions = listOf(
            PictureOption("u99_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u99_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s6_p2_opt2_1", "Setiap / berbagai", "", R.drawable.art_person_single, true),
            PictureOption("u99_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u99_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更加",
        targetPinyin = "gèngjiā",
        targetTranslation = "Semakin / lebih",
        correctAnswer = "Semakin / lebih",
        audioToSpeak = "更加",
        pictureOptions = listOf(
            PictureOption("u99_s6_p2_q3_pc1_opt4", "Semakin / lebih", "", R.drawable.art_calendar_clock, true),
            PictureOption("u99_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u99_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u99_s6_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u99_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s6_p2_m3_1", "更加", "gèngjiā", "Semakin / lebih"),
            MatchPairItem("u99_s6_p2_m3_2", "多么", "duōme", "Betapa / sungguh"),
            MatchPairItem("u99_s6_p2_m3_3", "各个", "gègè", "Setiap / berbagai")
        )
    ),

    Exercise(
        id = "u99_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Betapa / sungguh",
        sentenceWithBlank = "多么 (________)",
        targetHanzi = "多么",
        targetPinyin = "duōme",
        correctAnswer = "duome",
        keyboardKeys = listOf("d", "u", "o", "m", "e", "a", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "多么"
    ),

    Exercise(
        id = "u99_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Setiap / berbagai",
        sentenceWithBlank = "各个 (________)",
        targetHanzi = "各个",
        targetPinyin = "gègè",
        correctAnswer = "gege",
        keyboardKeys = listOf("g", "e", "a", "i", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "各个"
    ),

    Exercise(
        id = "u99_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 有 各个 国家 的 学生。",
        targetPinyin = "Zhèlǐ yǒu gègè guójiā de xuésheng.",
        targetTranslation = "Di sini ada siswa dari berbagai negara.",
        correctAnswer = "Di sini ada siswa dari berbagai negara.",
        audioToSpeak = "这里有各个国家的学生。",
        options = listOf(
            "Di sini ada siswa dari berbagai negara.",
            "Bulan apa yang paling kamu suka?",
            "Aku belum pernah makan masakan ini sebelumnya.",
            "Waktunya sudah tidak cukup."
        )
    ),

    Exercise(
        id = "u99_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 你 帮忙， 工作 更加 顺利了。",
        targetPinyin = "Yǒu nǐ bāngmáng, gōngzuò gèngjiā shùnlìle.",
        targetTranslation = "Dengan bantuanmu, pekerjaan jadi semakin lancar.",
        correctAnswer = "Dengan bantuanmu, pekerjaan jadi semakin lancar.",
        illustrationRes = 0,
        audioToSpeak = "有你帮忙，工作更加顺利了。",
        options = listOf(
            "Dengan bantuanmu, pekerjaan jadi semakin lancar.",
            "Dia menjadi semakin giat.",
            "Di sini ada siswa dari berbagai negara.",
            "Anggur ini sangat manis."
        )
    ),

    Exercise(
        id = "u99_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada siswa dari berbagai negara.",
        targetHanzi = "这里 有 各个 国家 的 学生。",
        targetPinyin = "Zhèlǐ yǒu gègè guójiā de xuésheng.",
        wordChips = listOf("有:yǒu", "国家:guójiā", "学生。:xuésheng.", "的:de", "各个:gègè", "这里:Zhèlǐ"),
        correctAnswer = "这里,有,各个,国家,的,学生。",
        illustrationRes = 0,
        audioToSpeak = "这里有各个国家的学生。"
    ),

    Exercise(
        id = "u99_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dengan bantuanmu, pekerjaan jadi semakin lancar.",
        targetHanzi = "有 你 帮忙， 工作 更加 顺利了。",
        targetPinyin = "Yǒu nǐ bāngmáng, gōngzuò gèngjiā shùnlìle.",
        wordChips = listOf("顺利了。:shùnlìle.", "你:nǐ", "有:Yǒu", "工作:gōngzuò", "更加:gèngjiā", "帮忙，:bāngmáng,"),
        correctAnswer = "有,你,帮忙，,工作,更加,顺利了。",
        audioToSpeak = "有你帮忙，工作更加顺利了。"
    )
)
