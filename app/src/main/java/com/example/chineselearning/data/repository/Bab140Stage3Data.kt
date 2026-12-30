package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab140Stage3Part1Exercises = listOf(
    Exercise(
        id = "u140_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "门口有几级台阶。",
        targetPinyin = "Ménkǒu yǒu jǐjí táijiē.",
        targetTranslation = "Di depan pintu ada beberapa anak tangga.",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("几级:jǐjí", "台阶。:táijiē.", "有:yǒu", "门口:Ménkǒu"),
        correctAnswer = "门口,有,几级,台阶。",
        audioToSpeak = "门口有几级台阶。"
    ),
    Exercise(
        id = "u140_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "车在车库里。",
        targetPinyin = "Chē zài chēkù lǐ.",
        targetTranslation = "Mobil ada di dalam garasi.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("车库:chēkù", "在:zài", "里。:lǐ.", "车:Chē"),
        correctAnswer = "车,在,车库,里。",
        audioToSpeak = "车在车库里。"
    ),
    Exercise(
        id = "u140_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "门口有几级台阶。",
        targetPinyin = "Ménkǒu yǒu jǐjí táijiē.",
        targetTranslation = "Di depan pintu ada beberapa anak tangga.",
        sentenceWithBlank = "____ 有 几级 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("门口:Ménkǒu", "台阶。:táijiē.", "几级:jǐjí", "有:yǒu"),
        correctAnswer = "门口,台阶。",
        audioToSpeak = "门口有几级台阶。"
    ),
    Exercise(
        id = "u140_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "车在车库里。",
        targetPinyin = "Chē zài chēkù lǐ.",
        targetTranslation = "Mobil ada di dalam garasi.",
        sentenceWithBlank = "____ 在 车库 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("车:Chē", "里。:lǐ.", "车库:chēkù", "在:zài"),
        correctAnswer = "车,里。",
        audioToSpeak = "车在车库里。"
    ),
    Exercise(
        id = "u140_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台阶",
        targetPinyin = "táijiē",
        targetTranslation = "anak tangga",
        correctAnswer = "anak tangga",
        audioToSpeak = "台阶",
        pictureOptions = listOf(
            PictureOption("u140_s3_p1_opt1_1", "anak tangga", "", R.drawable.art_person_murid, true),
            PictureOption("u140_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u140_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u140_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u140_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站台",
        targetPinyin = "zhàntái",
        targetTranslation = "peron",
        correctAnswer = "peron",
        audioToSpeak = "站台",
        pictureOptions = listOf(
            PictureOption("u140_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u140_s3_p1_opt2_1", "peron", "", R.drawable.art_trans_train_station, true),
            PictureOption("u140_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u140_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u140_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车库",
        targetPinyin = "chēkù",
        targetTranslation = "garasi",
        correctAnswer = "garasi",
        audioToSpeak = "车库",
        pictureOptions = listOf(
            PictureOption("u140_s3_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u140_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s3_p1_q3_pc1_opt1", "garasi", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u140_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s3_p1_m3_1", "台阶", "táijiē", "anak tangga"),
            MatchPairItem("u140_s3_p1_m3_2", "站台", "zhàntái", "peron"),
            MatchPairItem("u140_s3_p1_m3_3", "车库", "chēkù", "garasi")
        )
    ),

    Exercise(
        id = "u140_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak tangga",
        sentenceWithBlank = "台阶 (________)",
        targetHanzi = "台阶",
        targetPinyin = "táijiē",
        correctAnswer = "taijie",
        keyboardKeys = listOf("t", "a", "i", "j", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "台阶"
    ),

    Exercise(
        id = "u140_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peron",
        sentenceWithBlank = "站台 (________)",
        targetHanzi = "站台",
        targetPinyin = "zhàntái",
        correctAnswer = "zhantai",
        keyboardKeys = listOf("z", "h", "a", "n", "t", "i", "e", "o", "u", "g", "s", "l"),
        audioToSpeak = "站台"
    ),

    Exercise(
        id = "u140_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门口 有 几级 台阶。",
        targetPinyin = "Ménkǒu yǒu jǐjí táijiē.",
        targetTranslation = "Di depan pintu ada beberapa anak tangga.",
        correctAnswer = "Di depan pintu ada beberapa anak tangga.",
        audioToSpeak = "门口有几级台阶。",
        options = listOf(
            "Di depan pintu ada beberapa anak tangga.",
            "Merokok akan sangat merusak kesehatan tubuh.",
            "Mobil ada di dalam garasi.",
            "Kami menunggu kereta di atas peron."
        )
    ),

    Exercise(
        id = "u140_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "车 在 车库 里。",
        targetPinyin = "Chē zài chēkù lǐ.",
        targetTranslation = "Mobil ada di dalam garasi.",
        correctAnswer = "Mobil ada di dalam garasi.",
        illustrationRes = 0,
        audioToSpeak = "车在车库里。",
        options = listOf(
            "Mobil ada di dalam garasi.",
            "Hari ini memang turun hujan.",
            "Ini hanyalah kebetulan.",
            "Dia ternyata melupakan nama saya."
        )
    ),

    Exercise(
        id = "u140_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan pintu ada beberapa anak tangga.",
        targetHanzi = "门口 有 几级 台阶。",
        targetPinyin = "Ménkǒu yǒu jǐjí táijiē.",
        wordChips = listOf("几级:jǐjí", "台阶。:táijiē.", "有:yǒu", "门口:Ménkǒu"),
        correctAnswer = "门口,有,几级,台阶。",
        illustrationRes = 0,
        audioToSpeak = "门口有几级台阶。"
    ),

    Exercise(
        id = "u140_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil ada di dalam garasi.",
        targetHanzi = "车 在 车库 里。",
        targetPinyin = "Chē zài chēkù lǐ.",
        wordChips = listOf("车库:chēkù", "在:zài", "里。:lǐ.", "车:Chē"),
        correctAnswer = "车,在,车库,里。",
        audioToSpeak = "车在车库里。"
    )
)

val bab140Stage3Part2Exercises = listOf(
    Exercise(
        id = "u140_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "站台",
        targetPinyin = "zhàntái",
        targetTranslation = "peron",
        correctAnswer = "peron",
        audioToSpeak = "站台",
        pictureOptions = listOf(
            PictureOption("u140_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u140_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u140_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s3_p2_opt1_1", "peron", "", R.drawable.art_trans_train_station, true)
        )
    ),

    Exercise(
        id = "u140_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "车库",
        targetPinyin = "chēkù",
        targetTranslation = "garasi",
        correctAnswer = "garasi",
        audioToSpeak = "车库",
        pictureOptions = listOf(
            PictureOption("u140_s3_p2_opt2_1", "garasi", "", R.drawable.art_trans_car, true),
            PictureOption("u140_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u140_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u140_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u140_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台阶",
        targetPinyin = "táijiē",
        targetTranslation = "anak tangga",
        correctAnswer = "anak tangga",
        audioToSpeak = "台阶",
        pictureOptions = listOf(
            PictureOption("u140_s3_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u140_s3_p2_q3_pc1_opt3", "anak tangga", "", R.drawable.art_person_murid, true),
            PictureOption("u140_s3_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u140_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s3_p2_m3_1", "台阶", "táijiē", "anak tangga"),
            MatchPairItem("u140_s3_p2_m3_2", "站台", "zhàntái", "peron"),
            MatchPairItem("u140_s3_p2_m3_3", "车库", "chēkù", "garasi")
        )
    ),

    Exercise(
        id = "u140_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peron",
        sentenceWithBlank = "站台 (________)",
        targetHanzi = "站台",
        targetPinyin = "zhàntái",
        correctAnswer = "zhantai",
        keyboardKeys = listOf("z", "h", "a", "n", "t", "i", "e", "o", "u", "g", "s", "l"),
        audioToSpeak = "站台"
    ),

    Exercise(
        id = "u140_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "garasi",
        sentenceWithBlank = "车库 (________)",
        targetHanzi = "车库",
        targetPinyin = "chēkù",
        correctAnswer = "cheku",
        keyboardKeys = listOf("c", "h", "e", "k", "u", "a", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "车库"
    ),

    Exercise(
        id = "u140_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 在 站台 上 等 火车。",
        targetPinyin = "Wǒmen zài zhàntái shàng děng huǒchē.",
        targetTranslation = "Kami menunggu kereta di atas peron.",
        correctAnswer = "Kami menunggu kereta di atas peron.",
        audioToSpeak = "我们在站台上等火车。",
        options = listOf(
            "Kami menunggu kereta di atas peron.",
            "Di depan pintu ada beberapa anak tangga.",
            "Mobil ada di dalam garasi.",
            "Ayah memarkir mobil ke dalam garasi."
        )
    ),

    Exercise(
        id = "u140_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 把 车 停进 了 车库。",
        targetPinyin = "Bàba bǎ chē tíngjìn le chēkù.",
        targetTranslation = "Ayah memarkir mobil ke dalam garasi.",
        correctAnswer = "Ayah memarkir mobil ke dalam garasi.",
        illustrationRes = 0,
        audioToSpeak = "爸爸把车停进了车库。",
        options = listOf(
            "Ayah memarkir mobil ke dalam garasi.",
            "Ini hanyalah kebetulan.",
            "Dia ternyata melupakan nama saya.",
            "Saya secara kebetulan bertemu dengannya di jalan."
        )
    ),

    Exercise(
        id = "u140_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami menunggu kereta di atas peron.",
        targetHanzi = "我们 在 站台 上 等 火车。",
        targetPinyin = "Wǒmen zài zhàntái shàng děng huǒchē.",
        wordChips = listOf("我们:Wǒmen", "火车。:huǒchē.", "在:zài", "站台:zhàntái", "等:děng", "上:shàng"),
        correctAnswer = "我们,在,站台,上,等,火车。",
        illustrationRes = 0,
        audioToSpeak = "我们在站台上等火车。"
    ),

    Exercise(
        id = "u140_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah memarkir mobil ke dalam garasi.",
        targetHanzi = "爸爸 把 车 停进 了 车库。",
        targetPinyin = "Bàba bǎ chē tíngjìn le chēkù.",
        wordChips = listOf("车库。:chēkù.", "停进:tíngjìn", "车:chē", "了:le", "爸爸:Bàba", "把:bǎ"),
        correctAnswer = "爸爸,把,车,停进,了,车库。",
        audioToSpeak = "爸爸把车停进了车库。"
    )
)
