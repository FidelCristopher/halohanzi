package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage6Part1Exercises = listOf(
    Exercise(
        id = "u131_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛非常激烈。",
        targetPinyin = "Bǐsài fēicháng jīliè.",
        targetTranslation = "Pertandingannya sangat sengit.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("激烈。:jīliè.", "非常:fēicháng", "比赛:Bǐsài"),
        correctAnswer = "比赛,非常,激烈。",
        audioToSpeak = "比赛非常激烈。"
    ),
    Exercise(
        id = "u131_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请抓紧时间出发。",
        targetPinyin = "Qǐng zhuājǐn shíjiān chūfā.",
        targetTranslation = "Ayo cepat manfaatkan waktu untuk berangkat.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "抓紧:zhuājǐn", "出发。:chūfā.", "时间:shíjiān"),
        correctAnswer = "请,抓紧,时间,出发。",
        audioToSpeak = "请抓紧时间出发。"
    ),
    Exercise(
        id = "u131_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛非常激烈。",
        targetPinyin = "Bǐsài fēicháng jīliè.",
        targetTranslation = "Pertandingannya sangat sengit.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:Bǐsài", "激烈。:jīliè.", "非常:fēicháng", "请:Qǐng"),
        correctAnswer = "比赛,激烈。",
        audioToSpeak = "比赛非常激烈。"
    ),
    Exercise(
        id = "u131_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请抓紧时间出发。",
        targetPinyin = "Qǐng zhuājǐn shíjiān chūfā.",
        targetTranslation = "Ayo cepat manfaatkan waktu untuk berangkat.",
        sentenceWithBlank = "____ 抓紧 时间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "出发。:chūfā.", "抓紧:zhuājǐn", "时间:shíjiān"),
        correctAnswer = "请,出发。",
        audioToSpeak = "请抓紧时间出发。"
    ),
    Exercise(
        id = "u131_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激烈",
        targetPinyin = "jīliè",
        targetTranslation = "sengit, intens",
        correctAnswer = "sengit, intens",
        audioToSpeak = "激烈",
        pictureOptions = listOf(
            PictureOption("u131_s6_p1_opt1_1", "sengit, intens", "", R.drawable.art_gram_future, true),
            PictureOption("u131_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u131_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u131_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u131_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抓紧",
        targetPinyin = "zhuājǐn",
        targetTranslation = "memanfaatkan cepat",
        correctAnswer = "memanfaatkan cepat",
        audioToSpeak = "抓紧",
        pictureOptions = listOf(
            PictureOption("u131_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u131_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u131_s6_p1_opt2_1", "memanfaatkan cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u131_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u131_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开放",
        targetPinyin = "kāifàng",
        targetTranslation = "terbuka, membuka",
        correctAnswer = "terbuka, membuka",
        audioToSpeak = "开放",
        pictureOptions = listOf(
            PictureOption("u131_s6_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s6_p1_q3_pc1_opt2", "terbuka, membuka", "", R.drawable.art_pos_out, true),
            PictureOption("u131_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s6_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u131_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s6_p1_m3_1", "激烈", "jīliè", "sengit, intens"),
            MatchPairItem("u131_s6_p1_m3_2", "抓紧", "zhuājǐn", "memanfaatkan cepat"),
            MatchPairItem("u131_s6_p1_m3_3", "开放", "kāifàng", "terbuka, membuka")
        )
    ),

    Exercise(
        id = "u131_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sengit, intens",
        sentenceWithBlank = "激烈 (________)",
        targetHanzi = "激烈",
        targetPinyin = "jīliè",
        correctAnswer = "jilie",
        keyboardKeys = listOf("j", "i", "l", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "激烈"
    ),

    Exercise(
        id = "u131_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan cepat",
        sentenceWithBlank = "抓紧 (________)",
        targetHanzi = "抓紧",
        targetPinyin = "zhuājǐn",
        correctAnswer = "zhuajin",
        keyboardKeys = listOf("z", "h", "u", "a", "j", "i", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "抓紧"
    ),

    Exercise(
        id = "u131_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 非常 激烈。",
        targetPinyin = "Bǐsài fēicháng jīliè.",
        targetTranslation = "Pertandingannya sangat sengit.",
        correctAnswer = "Pertandingannya sangat sengit.",
        audioToSpeak = "比赛非常激烈。",
        options = listOf(
            "Pertandingannya sangat sengit.",
            "Jangan terlalu memedulikan omongan orang.",
            "Kondisi tubuh nenek belakangan sangat stabil.",
            "Dia sangat peduli pada perasaan keluarganya."
        )
    ),

    Exercise(
        id = "u131_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 抓紧 时间 出发。",
        targetPinyin = "Qǐng zhuājǐn shíjiān chūfā.",
        targetTranslation = "Ayo cepat manfaatkan waktu untuk berangkat.",
        correctAnswer = "Ayo cepat manfaatkan waktu untuk berangkat.",
        illustrationRes = 0,
        audioToSpeak = "请抓紧时间出发。",
        options = listOf(
            "Ayo cepat manfaatkan waktu untuk berangkat.",
            "Pertandingannya sangat sengit.",
            "Taman dibuka untuk umum setiap pagi jam enam.",
            "Semua orang berdiskusi sengit mengenai masalah ini."
        )
    ),

    Exercise(
        id = "u131_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertandingannya sangat sengit.",
        targetHanzi = "比赛 非常 激烈。",
        targetPinyin = "Bǐsài fēicháng jīliè.",
        wordChips = listOf("激烈。:jīliè.", "非常:fēicháng", "比赛:Bǐsài"),
        correctAnswer = "比赛,非常,激烈。",
        illustrationRes = 0,
        audioToSpeak = "比赛非常激烈。"
    ),

    Exercise(
        id = "u131_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo cepat manfaatkan waktu untuk berangkat.",
        targetHanzi = "请 抓紧 时间 出发。",
        targetPinyin = "Qǐng zhuājǐn shíjiān chūfā.",
        wordChips = listOf("请:Qǐng", "抓紧:zhuājǐn", "出发。:chūfā.", "时间:shíjiān"),
        correctAnswer = "请,抓紧,时间,出发。",
        audioToSpeak = "请抓紧时间出发。"
    )
)

val bab131Stage6Part2Exercises = listOf(
    Exercise(
        id = "u131_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抓紧",
        targetPinyin = "zhuājǐn",
        targetTranslation = "memanfaatkan cepat",
        correctAnswer = "memanfaatkan cepat",
        audioToSpeak = "抓紧",
        pictureOptions = listOf(
            PictureOption("u131_s6_p2_opt1_1", "memanfaatkan cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u131_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u131_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u131_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u131_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开放",
        targetPinyin = "kāifàng",
        targetTranslation = "terbuka, membuka",
        correctAnswer = "terbuka, membuka",
        audioToSpeak = "开放",
        pictureOptions = listOf(
            PictureOption("u131_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s6_p2_opt2_1", "terbuka, membuka", "", R.drawable.art_pos_out, true),
            PictureOption("u131_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u131_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "激烈",
        targetPinyin = "jīliè",
        targetTranslation = "sengit, intens",
        correctAnswer = "sengit, intens",
        audioToSpeak = "激烈",
        pictureOptions = listOf(
            PictureOption("u131_s6_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u131_s6_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u131_s6_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u131_s6_p2_q3_pc1_opt1", "sengit, intens", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u131_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s6_p2_m3_1", "激烈", "jīliè", "sengit, intens"),
            MatchPairItem("u131_s6_p2_m3_2", "抓紧", "zhuājǐn", "memanfaatkan cepat"),
            MatchPairItem("u131_s6_p2_m3_3", "开放", "kāifàng", "terbuka, membuka")
        )
    ),

    Exercise(
        id = "u131_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan cepat",
        sentenceWithBlank = "抓紧 (________)",
        targetHanzi = "抓紧",
        targetPinyin = "zhuājǐn",
        correctAnswer = "zhuajin",
        keyboardKeys = listOf("z", "h", "u", "a", "j", "i", "n", "e", "o", "g", "s", "t"),
        audioToSpeak = "抓紧"
    ),

    Exercise(
        id = "u131_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terbuka, membuka",
        sentenceWithBlank = "开放 (________)",
        targetHanzi = "开放",
        targetPinyin = "kāifàng",
        correctAnswer = "kaifang",
        keyboardKeys = listOf("k", "a", "i", "f", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "开放"
    ),

    Exercise(
        id = "u131_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 每天 早上 六点 对外 开放。",
        targetPinyin = "Gōngyuán měitiān zǎoshang liùdiǎn duìwài kāifàng.",
        targetTranslation = "Taman dibuka untuk umum setiap pagi jam enam.",
        correctAnswer = "Taman dibuka untuk umum setiap pagi jam enam.",
        audioToSpeak = "公园每天早上六点对外开放。",
        options = listOf(
            "Taman dibuka untuk umum setiap pagi jam enam.",
            "Kondisi tubuh nenek belakangan sangat stabil.",
            "Dia sangat peduli pada perasaan keluarganya.",
            "Sepatu ini agak sempit."
        )
    ),

    Exercise(
        id = "u131_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家围绕 这个 问题 展开 激烈 讨论。",
        targetPinyin = "Dàjiāwéirào zhègè wèntí zhǎnkāi jīliè tǎolùn.",
        targetTranslation = "Semua orang berdiskusi sengit mengenai masalah ini.",
        correctAnswer = "Semua orang berdiskusi sengit mengenai masalah ini.",
        illustrationRes = 0,
        audioToSpeak = "大家围绕这个问题展开激烈讨论。",
        options = listOf(
            "Semua orang berdiskusi sengit mengenai masalah ini.",
            "Ayo cepat manfaatkan waktu untuk berangkat.",
            "Taman dibuka untuk umum setiap pagi jam enam.",
            "Bagasi bisa dititipkan di sini."
        )
    ),

    Exercise(
        id = "u131_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Taman dibuka untuk umum setiap pagi jam enam.",
        targetHanzi = "公园 每天 早上 六点 对外 开放。",
        targetPinyin = "Gōngyuán měitiān zǎoshang liùdiǎn duìwài kāifàng.",
        wordChips = listOf("公园:Gōngyuán", "对外:duìwài", "每天:měitiān", "六点:liùdiǎn", "开放。:kāifàng.", "早上:zǎoshang"),
        correctAnswer = "公园,每天,早上,六点,对外,开放。",
        illustrationRes = 0,
        audioToSpeak = "公园每天早上六点对外开放。"
    ),

    Exercise(
        id = "u131_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang berdiskusi sengit mengenai masalah ini.",
        targetHanzi = "大家围绕 这个 问题 展开 激烈 讨论。",
        targetPinyin = "Dàjiāwéirào zhègè wèntí zhǎnkāi jīliè tǎolùn.",
        wordChips = listOf("展开:zhǎnkāi", "激烈:jīliè", "讨论。:tǎolùn.", "问题:wèntí", "这个:zhègè", "大家围绕:Dàjiāwéirào"),
        correctAnswer = "大家围绕,这个,问题,展开,激烈,讨论。",
        audioToSpeak = "大家围绕这个问题展开激烈讨论。"
    )
)
