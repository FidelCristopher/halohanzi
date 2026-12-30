package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage3Part1Exercises = listOf(
    Exercise(
        id = "u63_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这篇文章很短。",
        targetPinyin = "Zhè piān wénzhāng hěn duǎn.",
        targetTranslation = "Artikel ini sangat pendek.",
        dialogueSpeakerText = "我正在写作文。",
        dialogueSpeakerPinyin = "Wǒ zhèngzài xiě zuòwén.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("短。:duǎn.", "很:hěn", "这:Zhè", "篇:piān", "文章:wénzhāng"),
        correctAnswer = "这,篇,文章,很,短。",
        audioToSpeak = "这篇文章很短。"
    ),
    Exercise(
        id = "u63_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我正在写作文。",
        targetPinyin = "Wǒ zhèngzài xiě zuòwén.",
        targetTranslation = "Saya sedang menulis karangan.",
        dialogueSpeakerText = "这篇文章很短。",
        dialogueSpeakerPinyin = "Zhè piān wénzhāng hěn duǎn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("作文。:zuòwén.", "我:Wǒ", "正在:zhèngzài", "写:xiě"),
        correctAnswer = "我,正在,写,作文。",
        audioToSpeak = "我正在写作文。"
    ),
    Exercise(
        id = "u63_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这篇文章很短。",
        targetPinyin = "Zhè piān wénzhāng hěn duǎn.",
        targetTranslation = "Artikel ini sangat pendek.",
        sentenceWithBlank = "____ 篇 文章 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "短。:duǎn.", "很:hěn", "篇:piān"),
        correctAnswer = "这,短。",
        audioToSpeak = "这篇文章很短。"
    ),
    Exercise(
        id = "u63_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我正在写作文。",
        targetPinyin = "Wǒ zhèngzài xiě zuòwén.",
        targetTranslation = "Saya sedang menulis karangan.",
        sentenceWithBlank = "____ 正在 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "作文。:zuòwén.", "正在:zhèngzài", "写:xiě"),
        correctAnswer = "我,作文。",
        audioToSpeak = "我正在写作文。"
    ),
    Exercise(
        id = "u63_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文章",
        targetPinyin = "wénzhāng",
        targetTranslation = "Artikel / esai",
        correctAnswer = "Artikel / esai",
        audioToSpeak = "文章",
        pictureOptions = listOf(
            PictureOption("u63_s3_p1_opt1_1", "Artikel / esai", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u63_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u63_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u63_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内容",
        targetPinyin = "nèiróng",
        targetTranslation = "Isi / substansi",
        correctAnswer = "Isi / substansi",
        audioToSpeak = "内容",
        pictureOptions = listOf(
            PictureOption("u63_s3_p1_opt2_1", "Isi / substansi", "", R.drawable.art_pos_in, true),
            PictureOption("u63_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u63_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u63_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u63_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作文",
        targetPinyin = "zuòwén",
        targetTranslation = "Karangan / esai",
        correctAnswer = "Karangan / esai",
        audioToSpeak = "作文",
        pictureOptions = listOf(
            PictureOption("u63_s3_p1_q3_pc1_opt1", "Karangan / esai", "", R.drawable.art_edu_author, true),
            PictureOption("u63_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u63_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u63_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s3_p1_m3_1", "文章", "wénzhāng", "Artikel / esai"),
            MatchPairItem("u63_s3_p1_m3_2", "内容", "nèiróng", "Isi / substansi"),
            MatchPairItem("u63_s3_p1_m3_3", "作文", "zuòwén", "Karangan / esai")
        )
    ),

    Exercise(
        id = "u63_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Artikel / esai",
        sentenceWithBlank = "文章 (________)",
        targetHanzi = "文章",
        targetPinyin = "wénzhāng",
        correctAnswer = "wenzhang",
        keyboardKeys = listOf("w", "e", "n", "z", "h", "a", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "文章"
    ),

    Exercise(
        id = "u63_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Isi / substansi",
        sentenceWithBlank = "内容 (________)",
        targetHanzi = "内容",
        targetPinyin = "nèiróng",
        correctAnswer = "neirong",
        keyboardKeys = listOf("n", "e", "i", "r", "o", "g", "a", "u", "h", "s", "t", "l"),
        audioToSpeak = "内容"
    ),

    Exercise(
        id = "u63_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 篇 文章 很 短。",
        targetPinyin = "Zhè piān wénzhāng hěn duǎn.",
        targetTranslation = "Artikel ini sangat pendek.",
        correctAnswer = "Artikel ini sangat pendek.",
        audioToSpeak = "这篇文章很短。",
        options = listOf(
            "Artikel ini sangat pendek.",
            "Berlatih bahasa lisan setiap hari maju pesat.",
            "Saya sedang menulis karangan.",
            "Isi buku ini sangat menarik."
        )
    ),

    Exercise(
        id = "u63_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 正在 写 作文。",
        targetPinyin = "Wǒ zhèngzài xiě zuòwén.",
        targetTranslation = "Saya sedang menulis karangan.",
        correctAnswer = "Saya sedang menulis karangan.",
        illustrationRes = 0,
        audioToSpeak = "我正在写作文。",
        options = listOf(
            "Saya sedang menulis karangan.",
            "Dia adalah penulis terkenal.",
            "Saya adalah pembaca.",
            "Siapa pengarang artikel ini?"
        )
    ),

    Exercise(
        id = "u63_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Artikel ini sangat pendek.",
        targetHanzi = "这 篇 文章 很 短。",
        targetPinyin = "Zhè piān wénzhāng hěn duǎn.",
        wordChips = listOf("短。:duǎn.", "很:hěn", "这:Zhè", "篇:piān", "文章:wénzhāng"),
        correctAnswer = "这,篇,文章,很,短。",
        illustrationRes = 0,
        audioToSpeak = "这篇文章很短。"
    ),

    Exercise(
        id = "u63_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sedang menulis karangan.",
        targetHanzi = "我 正在 写 作文。",
        targetPinyin = "Wǒ zhèngzài xiě zuòwén.",
        wordChips = listOf("作文。:zuòwén.", "我:Wǒ", "正在:zhèngzài", "写:xiě"),
        correctAnswer = "我,正在,写,作文。",
        audioToSpeak = "我正在写作文。"
    )
)

val bab63Stage3Part2Exercises = listOf(
    Exercise(
        id = "u63_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内容",
        targetPinyin = "nèiróng",
        targetTranslation = "Isi / substansi",
        correctAnswer = "Isi / substansi",
        audioToSpeak = "内容",
        pictureOptions = listOf(
            PictureOption("u63_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u63_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u63_s3_p2_opt1_1", "Isi / substansi", "", R.drawable.art_pos_in, true),
            PictureOption("u63_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u63_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作文",
        targetPinyin = "zuòwén",
        targetTranslation = "Karangan / esai",
        correctAnswer = "Karangan / esai",
        audioToSpeak = "作文",
        pictureOptions = listOf(
            PictureOption("u63_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u63_s3_p2_opt2_1", "Karangan / esai", "", R.drawable.art_edu_author, true),
            PictureOption("u63_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u63_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文章",
        targetPinyin = "wénzhāng",
        targetTranslation = "Artikel / esai",
        correctAnswer = "Artikel / esai",
        audioToSpeak = "文章",
        pictureOptions = listOf(
            PictureOption("u63_s3_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u63_s3_p2_q3_pc1_opt1", "Artikel / esai", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u63_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u63_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s3_p2_m3_1", "文章", "wénzhāng", "Artikel / esai"),
            MatchPairItem("u63_s3_p2_m3_2", "内容", "nèiróng", "Isi / substansi"),
            MatchPairItem("u63_s3_p2_m3_3", "作文", "zuòwén", "Karangan / esai")
        )
    ),

    Exercise(
        id = "u63_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Isi / substansi",
        sentenceWithBlank = "内容 (________)",
        targetHanzi = "内容",
        targetPinyin = "nèiróng",
        correctAnswer = "neirong",
        keyboardKeys = listOf("n", "e", "i", "r", "o", "g", "a", "u", "h", "s", "t", "l"),
        audioToSpeak = "内容"
    ),

    Exercise(
        id = "u63_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Karangan / esai",
        sentenceWithBlank = "作文 (________)",
        targetHanzi = "作文",
        targetPinyin = "zuòwén",
        correctAnswer = "zuowen",
        keyboardKeys = listOf("z", "u", "o", "w", "e", "n", "a", "i", "g", "h", "s", "t"),
        audioToSpeak = "作文"
    ),

    Exercise(
        id = "u63_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这本 书 的 内容 非常 有趣。",
        targetPinyin = "Zhèběn shū de nèiróng fēicháng yǒuqù.",
        targetTranslation = "Isi buku ini sangat menarik.",
        correctAnswer = "Isi buku ini sangat menarik.",
        audioToSpeak = "这本书的内容非常有趣。",
        options = listOf(
            "Isi buku ini sangat menarik.",
            "Artikel ini sangat pendek.",
            "Saya sedang menulis karangan.",
            "Guru berkata karangan saya ditulis dengan baik."
        )
    ),

    Exercise(
        id = "u63_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 说 我 作文 写得 好。",
        targetPinyin = "Lǎoshī shuō wǒ zuòwén xiěde hǎo.",
        targetTranslation = "Guru berkata karangan saya ditulis dengan baik.",
        correctAnswer = "Guru berkata karangan saya ditulis dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "老师说我作文写得好。",
        options = listOf(
            "Guru berkata karangan saya ditulis dengan baik.",
            "Saya adalah pembaca.",
            "Siapa pengarang artikel ini?",
            "Sejak kecil saya ingin menjadi penulis."
        )
    ),

    Exercise(
        id = "u63_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Isi buku ini sangat menarik.",
        targetHanzi = "这本 书 的 内容 非常 有趣。",
        targetPinyin = "Zhèběn shū de nèiróng fēicháng yǒuqù.",
        wordChips = listOf("书:shū", "有趣。:yǒuqù.", "的:de", "这本:Zhèběn", "内容:nèiróng", "非常:fēicháng"),
        correctAnswer = "这本,书,的,内容,非常,有趣。",
        illustrationRes = 0,
        audioToSpeak = "这本书的内容非常有趣。"
    ),

    Exercise(
        id = "u63_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru berkata karangan saya ditulis dengan baik.",
        targetHanzi = "老师 说 我 作文 写得 好。",
        targetPinyin = "Lǎoshī shuō wǒ zuòwén xiěde hǎo.",
        wordChips = listOf("说:shuō", "好。:hǎo.", "写得:xiěde", "作文:zuòwén", "我:wǒ", "老师:Lǎoshī"),
        correctAnswer = "老师,说,我,作文,写得,好。",
        audioToSpeak = "老师说我作文写得好。"
    )
)
