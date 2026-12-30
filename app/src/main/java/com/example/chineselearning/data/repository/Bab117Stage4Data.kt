package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab117Stage4Part1Exercises = listOf(
    Exercise(
        id = "u117_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "衣服都在柜子里。",
        targetPinyin = "Yīfu dōu zài guìzi lǐ.",
        targetTranslation = "Baju semuanya ada di dalam lemari.",
        dialogueSpeakerText = "手机在我的口袋里。",
        dialogueSpeakerPinyin = "Shǒujī zài wǒde kǒudai lǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "里。:lǐ.", "衣服:Yīfu", "柜子:guìzi", "在:zài"),
        correctAnswer = "衣服,都,在,柜子,里。",
        audioToSpeak = "衣服都在柜子里。"
    ),
    Exercise(
        id = "u117_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机在我的口袋里。",
        targetPinyin = "Shǒujī zài wǒde kǒudai lǐ.",
        targetTranslation = "Ponsel ada di dalam saku saya.",
        dialogueSpeakerText = "衣服都在柜子里。",
        dialogueSpeakerPinyin = "Yīfu dōu zài guìzi lǐ.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里。:lǐ.", "在:zài", "口袋:kǒudai", "我的:wǒde", "手机:Shǒujī"),
        correctAnswer = "手机,在,我的,口袋,里。",
        audioToSpeak = "手机在我的口袋里。"
    ),
    Exercise(
        id = "u117_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "衣服都在柜子里。",
        targetPinyin = "Yīfu dōu zài guìzi lǐ.",
        targetTranslation = "Baju semuanya ada di dalam lemari.",
        sentenceWithBlank = "____ 都 在 柜子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("衣服:Yīfu", "里。:lǐ.", "都:dōu", "柜子:guìzi"),
        correctAnswer = "衣服,里。",
        audioToSpeak = "衣服都在柜子里。"
    ),
    Exercise(
        id = "u117_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机在我的口袋里。",
        targetPinyin = "Shǒujī zài wǒde kǒudai lǐ.",
        targetTranslation = "Ponsel ada di dalam saku saya.",
        sentenceWithBlank = "____ 在 我的 口袋 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "里。:lǐ.", "在:zài", "口袋:kǒudai"),
        correctAnswer = "手机,里。",
        audioToSpeak = "手机在我的口袋里。"
    ),
    Exercise(
        id = "u117_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "柜子",
        targetPinyin = "guìzi",
        targetTranslation = "Lemari",
        correctAnswer = "Lemari",
        audioToSpeak = "柜子",
        pictureOptions = listOf(
            PictureOption("u117_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s4_p1_opt1_1", "Lemari", "", R.drawable.art_child_boy, true),
            PictureOption("u117_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u117_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u117_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口袋",
        targetPinyin = "kǒudai",
        targetTranslation = "Saku / kantong",
        correctAnswer = "Saku / kantong",
        audioToSpeak = "口袋",
        pictureOptions = listOf(
            PictureOption("u117_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u117_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u117_s4_p1_opt2_1", "Saku / kantong", "", R.drawable.art_body_mouth, true),
            PictureOption("u117_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u117_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日用品",
        targetPinyin = "rìyòngpǐn",
        targetTranslation = "Kebutuhan sehari-hari",
        correctAnswer = "Kebutuhan sehari-hari",
        audioToSpeak = "日用品",
        pictureOptions = listOf(
            PictureOption("u117_s4_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s4_p1_q3_pc1_opt4", "Kebutuhan sehari-hari", "", R.drawable.art_cal_today, true),
            PictureOption("u117_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u117_s4_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u117_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s4_p1_m3_1", "柜子", "guìzi", "Lemari"),
            MatchPairItem("u117_s4_p1_m3_2", "口袋", "kǒudai", "Saku / kantong"),
            MatchPairItem("u117_s4_p1_m3_3", "日用品", "rìyòngpǐn", "Kebutuhan sehari-hari")
        )
    ),

    Exercise(
        id = "u117_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lemari",
        sentenceWithBlank = "柜子 (________)",
        targetHanzi = "柜子",
        targetPinyin = "guìzi",
        correctAnswer = "guizi",
        keyboardKeys = listOf("g", "u", "i", "z", "a", "e", "o", "n", "h", "s", "t", "l"),
        audioToSpeak = "柜子"
    ),

    Exercise(
        id = "u117_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saku / kantong",
        sentenceWithBlank = "口袋 (________)",
        targetHanzi = "口袋",
        targetPinyin = "kǒudai",
        correctAnswer = "koudai",
        keyboardKeys = listOf("k", "o", "u", "d", "a", "i", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "口袋"
    ),

    Exercise(
        id = "u117_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "衣服 都 在 柜子 里。",
        targetPinyin = "Yīfu dōu zài guìzi lǐ.",
        targetTranslation = "Baju semuanya ada di dalam lemari.",
        correctAnswer = "Baju semuanya ada di dalam lemari.",
        audioToSpeak = "衣服都在柜子里。",
        options = listOf(
            "Baju semuanya ada di dalam lemari.",
            "Nenek sedang menonton berita di TV.",
            "Toko ini menjual berbagai merek peralatan rumah tangga.",
            "Selamat menyaksikan acara ini nanti malam."
        )
    ),

    Exercise(
        id = "u117_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手机 在 我的 口袋 里。",
        targetPinyin = "Shǒujī zài wǒde kǒudai lǐ.",
        targetTranslation = "Ponsel ada di dalam saku saya.",
        correctAnswer = "Ponsel ada di dalam saku saya.",
        illustrationRes = 0,
        audioToSpeak = "手机在我的口袋里。",
        options = listOf(
            "Ponsel ada di dalam saku saya.",
            "Tolong masukkan buku-buku ini ke dalam lemari.",
            "Kamarnya sangat rapi.",
            "Semuanya sudah datang lengkap."
        )
    ),

    Exercise(
        id = "u117_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baju semuanya ada di dalam lemari.",
        targetHanzi = "衣服 都 在 柜子 里。",
        targetPinyin = "Yīfu dōu zài guìzi lǐ.",
        wordChips = listOf("都:dōu", "里。:lǐ.", "衣服:Yīfu", "柜子:guìzi", "在:zài"),
        correctAnswer = "衣服,都,在,柜子,里。",
        illustrationRes = 0,
        audioToSpeak = "衣服都在柜子里。"
    ),

    Exercise(
        id = "u117_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel ada di dalam saku saya.",
        targetHanzi = "手机 在 我的 口袋 里。",
        targetPinyin = "Shǒujī zài wǒde kǒudai lǐ.",
        wordChips = listOf("里。:lǐ.", "在:zài", "口袋:kǒudai", "我的:wǒde", "手机:Shǒujī"),
        correctAnswer = "手机,在,我的,口袋,里。",
        audioToSpeak = "手机在我的口袋里。"
    )
)

val bab117Stage4Part2Exercises = listOf(
    Exercise(
        id = "u117_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口袋",
        targetPinyin = "kǒudai",
        targetTranslation = "Saku / kantong",
        correctAnswer = "Saku / kantong",
        audioToSpeak = "口袋",
        pictureOptions = listOf(
            PictureOption("u117_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u117_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u117_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u117_s4_p2_opt1_1", "Saku / kantong", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u117_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日用品",
        targetPinyin = "rìyòngpǐn",
        targetTranslation = "Kebutuhan sehari-hari",
        correctAnswer = "Kebutuhan sehari-hari",
        audioToSpeak = "日用品",
        pictureOptions = listOf(
            PictureOption("u117_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u117_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u117_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u117_s4_p2_opt2_1", "Kebutuhan sehari-hari", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u117_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "柜子",
        targetPinyin = "guìzi",
        targetTranslation = "Lemari",
        correctAnswer = "Lemari",
        audioToSpeak = "柜子",
        pictureOptions = listOf(
            PictureOption("u117_s4_p2_q3_pc1_opt2", "Lemari", "", R.drawable.art_child_boy, true),
            PictureOption("u117_s4_p2_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u117_s4_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u117_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u117_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s4_p2_m3_1", "柜子", "guìzi", "Lemari"),
            MatchPairItem("u117_s4_p2_m3_2", "口袋", "kǒudai", "Saku / kantong"),
            MatchPairItem("u117_s4_p2_m3_3", "日用品", "rìyòngpǐn", "Kebutuhan sehari-hari")
        )
    ),

    Exercise(
        id = "u117_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saku / kantong",
        sentenceWithBlank = "口袋 (________)",
        targetHanzi = "口袋",
        targetPinyin = "kǒudai",
        correctAnswer = "koudai",
        keyboardKeys = listOf("k", "o", "u", "d", "a", "i", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "口袋"
    ),

    Exercise(
        id = "u117_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kebutuhan sehari-hari",
        sentenceWithBlank = "日用品 (________)",
        targetHanzi = "日用品",
        targetPinyin = "rìyòngpǐn",
        correctAnswer = "riyongpin",
        keyboardKeys = listOf("r", "i", "y", "o", "n", "g", "p", "a", "e", "u", "h", "s"),
        audioToSpeak = "日用品"
    ),

    Exercise(
        id = "u117_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 超市 买了 一些 日用品。",
        targetPinyin = "Wǒ qù chāoshì mǎile yìxiē rìyòngpǐn.",
        targetTranslation = "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
        correctAnswer = "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
        audioToSpeak = "我去超市买了一些日用品。",
        options = listOf(
            "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
            "Toko ini menjual berbagai merek peralatan rumah tangga.",
            "Selamat menyaksikan acara ini nanti malam.",
            "Baju semuanya ada di dalam lemari."
        )
    ),

    Exercise(
        id = "u117_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 这些 书 放进 柜子里。",
        targetPinyin = "Qǐng bǎ zhèxiē shū fàngjìn guìzilǐ.",
        targetTranslation = "Tolong masukkan buku-buku ini ke dalam lemari.",
        correctAnswer = "Tolong masukkan buku-buku ini ke dalam lemari.",
        illustrationRes = 0,
        audioToSpeak = "请把这些书放进柜子里。",
        options = listOf(
            "Tolong masukkan buku-buku ini ke dalam lemari.",
            "Kamarnya sangat rapi.",
            "Semuanya sudah datang lengkap.",
            "Saya menunggunya satu jam penuh."
        )
    ),

    Exercise(
        id = "u117_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi ke supermarket membeli beberapa kebutuhan sehari-hari.",
        targetHanzi = "我 去 超市 买了 一些 日用品。",
        targetPinyin = "Wǒ qù chāoshì mǎile yìxiē rìyòngpǐn.",
        wordChips = listOf("去:qù", "日用品。:rìyòngpǐn.", "超市:chāoshì", "我:Wǒ", "买了:mǎile", "一些:yìxiē"),
        correctAnswer = "我,去,超市,买了,一些,日用品。",
        illustrationRes = 0,
        audioToSpeak = "我去超市买了一些日用品。"
    ),

    Exercise(
        id = "u117_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong masukkan buku-buku ini ke dalam lemari.",
        targetHanzi = "请 把 这些 书 放进 柜子里。",
        targetPinyin = "Qǐng bǎ zhèxiē shū fàngjìn guìzilǐ.",
        wordChips = listOf("放进:fàngjìn", "书:shū", "请:Qǐng", "这些:zhèxiē", "把:bǎ", "柜子里。:guìzilǐ."),
        correctAnswer = "请,把,这些,书,放进,柜子里。",
        audioToSpeak = "请把这些书放进柜子里。"
    )
)
