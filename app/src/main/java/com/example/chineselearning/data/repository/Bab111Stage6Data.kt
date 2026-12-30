package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab111Stage6Part1Exercises = listOf(
    Exercise(
        id = "u111_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天是妇女节。",
        targetPinyin = "Jīntiān shì fùnǚ jié.",
        targetTranslation = "Hari ini adalah Hari Perempuan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今天:Jīntiān", "节。:jié.", "妇女:fùnǚ", "是:shì"),
        correctAnswer = "今天,是,妇女,节。",
        audioToSpeak = "今天是妇女节。"
    ),
    Exercise(
        id = "u111_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是女子游泳队员。",
        targetPinyin = "Tā shì nǚzǐ yóuyǒng duìyuán.",
        targetTranslation = "Dia adalah anggota tim renang putri.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("女子:nǚzǐ", "队员。:duìyuán.", "是:shì", "游泳:yóuyǒng", "她:Tā"),
        correctAnswer = "她,是,女子,游泳,队员。",
        audioToSpeak = "她是女子游泳队员。"
    ),
    Exercise(
        id = "u111_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天是妇女节。",
        targetPinyin = "Jīntiān shì fùnǚ jié.",
        targetTranslation = "Hari ini adalah Hari Perempuan.",
        sentenceWithBlank = "____ 是 妇女 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "节。:jié.", "妇女:fùnǚ", "是:shì"),
        correctAnswer = "今天,节。",
        audioToSpeak = "今天是妇女节。"
    ),
    Exercise(
        id = "u111_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是女子游泳队员。",
        targetPinyin = "Tā shì nǚzǐ yóuyǒng duìyuán.",
        targetTranslation = "Dia adalah anggota tim renang putri.",
        sentenceWithBlank = "____ 是 女子 游泳 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "队员。:duìyuán.", "女子:nǚzǐ", "是:shì"),
        correctAnswer = "她,队员。",
        audioToSpeak = "她是女子游泳队员。"
    ),
    Exercise(
        id = "u111_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妇女",
        targetPinyin = "fùnǚ",
        targetTranslation = "Kaum wanita",
        correctAnswer = "Kaum wanita",
        audioToSpeak = "妇女",
        pictureOptions = listOf(
            PictureOption("u111_s6_p1_opt1_1", "Kaum wanita", "", R.drawable.art_child_girl, true),
            PictureOption("u111_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u111_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u111_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u111_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女子",
        targetPinyin = "nǚzǐ",
        targetTranslation = "Wanita / putri",
        correctAnswer = "Wanita / putri",
        audioToSpeak = "女子",
        pictureOptions = listOf(
            PictureOption("u111_s6_p1_opt2_1", "Wanita / putri", "", R.drawable.art_child_boy, true),
            PictureOption("u111_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u111_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u111_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u111_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s6_p1_m3_1", "妇女", "fùnǚ", "Kaum wanita"),
            MatchPairItem("u111_s6_p1_m3_2", "女子", "nǚzǐ", "Wanita / putri")
        )
    ),

    Exercise(
        id = "u111_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kaum wanita",
        sentenceWithBlank = "妇女 (________)",
        targetHanzi = "妇女",
        targetPinyin = "fùnǚ",
        correctAnswer = "funu",
        keyboardKeys = listOf("f", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "妇女"
    ),

    Exercise(
        id = "u111_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wanita / putri",
        sentenceWithBlank = "女子 (________)",
        targetHanzi = "女子",
        targetPinyin = "nǚzǐ",
        correctAnswer = "nuzi",
        keyboardKeys = listOf("n", "u", "z", "i", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "女子"
    ),

    Exercise(
        id = "u111_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 是 妇女 节。",
        targetPinyin = "Jīntiān shì fùnǚ jié.",
        targetTranslation = "Hari ini adalah Hari Perempuan.",
        correctAnswer = "Hari ini adalah Hari Perempuan.",
        audioToSpeak = "今天是妇女节。",
        options = listOf(
            "Hari ini adalah Hari Perempuan.",
            "Anak-anak harus merawat orang tua.",
            "Putra-putri nenek bekerja di kota besar.",
            "Setiap orang tua berharap anak-anaknya bahagia."
        )
    ),

    Exercise(
        id = "u111_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 是 女子 游泳 队员。",
        targetPinyin = "Tā shì nǚzǐ yóuyǒng duìyuán.",
        targetTranslation = "Dia adalah anggota tim renang putri.",
        correctAnswer = "Dia adalah anggota tim renang putri.",
        illustrationRes = 0,
        audioToSpeak = "她是女子游泳队员。",
        options = listOf(
            "Dia adalah anggota tim renang putri.",
            "Hari ini adalah Hari Perempuan.",
            "Wanita ini berbicara bahasa Mandarin dengan sangat baik.",
            "Masyarakat semakin menghormati kaum wanita."
        )
    ),

    Exercise(
        id = "u111_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini adalah Hari Perempuan.",
        targetHanzi = "今天 是 妇女 节。",
        targetPinyin = "Jīntiān shì fùnǚ jié.",
        wordChips = listOf("今天:Jīntiān", "节。:jié.", "妇女:fùnǚ", "是:shì"),
        correctAnswer = "今天,是,妇女,节。",
        illustrationRes = 0,
        audioToSpeak = "今天是妇女节。"
    ),

    Exercise(
        id = "u111_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia adalah anggota tim renang putri.",
        targetHanzi = "她 是 女子 游泳 队员。",
        targetPinyin = "Tā shì nǚzǐ yóuyǒng duìyuán.",
        wordChips = listOf("女子:nǚzǐ", "队员。:duìyuán.", "是:shì", "游泳:yóuyǒng", "她:Tā"),
        correctAnswer = "她,是,女子,游泳,队员。",
        audioToSpeak = "她是女子游泳队员。"
    )
)

val bab111Stage6Part2Exercises = listOf(
    Exercise(
        id = "u111_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女子",
        targetPinyin = "nǚzǐ",
        targetTranslation = "Wanita / putri",
        correctAnswer = "Wanita / putri",
        audioToSpeak = "女子",
        pictureOptions = listOf(
            PictureOption("u111_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u111_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u111_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u111_s6_p2_opt1_1", "Wanita / putri", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u111_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妇女",
        targetPinyin = "fùnǚ",
        targetTranslation = "Kaum wanita",
        correctAnswer = "Kaum wanita",
        audioToSpeak = "妇女",
        pictureOptions = listOf(
            PictureOption("u111_s6_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u111_s6_p2_q2_pc1_opt4", "Kaum wanita", "", R.drawable.art_child_girl, true),
            PictureOption("u111_s6_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u111_s6_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u111_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s6_p2_m2_1", "妇女", "fùnǚ", "Kaum wanita"),
            MatchPairItem("u111_s6_p2_m2_2", "女子", "nǚzǐ", "Wanita / putri")
        )
    ),

    Exercise(
        id = "u111_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Wanita / putri",
        sentenceWithBlank = "女子 (________)",
        targetHanzi = "女子",
        targetPinyin = "nǚzǐ",
        correctAnswer = "nuzi",
        keyboardKeys = listOf("n", "u", "z", "i", "a", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "女子"
    ),

    Exercise(
        id = "u111_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 女子 汉语 说 得 很好。",
        targetPinyin = "Zhèwèi nǚzǐ Hànyǔ shuō de hěnhǎo.",
        targetTranslation = "Wanita ini berbicara bahasa Mandarin dengan sangat baik.",
        correctAnswer = "Wanita ini berbicara bahasa Mandarin dengan sangat baik.",
        audioToSpeak = "这位女子汉语说得很好。",
        options = listOf(
            "Wanita ini berbicara bahasa Mandarin dengan sangat baik.",
            "Putra-putri nenek bekerja di kota besar.",
            "Setiap orang tua berharap anak-anaknya bahagia.",
            "Halo, Bibi!"
        )
    ),

    Exercise(
        id = "u111_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "社会 越来越 尊重 广大 妇女。",
        targetPinyin = "Shèhuì yuèláiyuè zūnzhòng guǎngdà fùnǚ.",
        targetTranslation = "Masyarakat semakin menghormati kaum wanita.",
        correctAnswer = "Masyarakat semakin menghormati kaum wanita.",
        illustrationRes = 0,
        audioToSpeak = "社会越来越尊重广大妇女。",
        options = listOf(
            "Masyarakat semakin menghormati kaum wanita.",
            "Dia adalah anggota tim renang putri.",
            "Wanita ini berbicara bahasa Mandarin dengan sangat baik.",
            "Warna ini sangat cocok denganmu."
        )
    ),

    Exercise(
        id = "u111_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wanita ini berbicara bahasa Mandarin dengan sangat baik.",
        targetHanzi = "这位 女子 汉语 说 得 很好。",
        targetPinyin = "Zhèwèi nǚzǐ Hànyǔ shuō de hěnhǎo.",
        wordChips = listOf("女子:nǚzǐ", "汉语:Hànyǔ", "这位:Zhèwèi", "说:shuō", "得:de", "很好。:hěnhǎo."),
        correctAnswer = "这位,女子,汉语,说,得,很好。",
        illustrationRes = 0,
        audioToSpeak = "这位女子汉语说得很好。"
    ),

    Exercise(
        id = "u111_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat semakin menghormati kaum wanita.",
        targetHanzi = "社会 越来越 尊重 广大 妇女。",
        targetPinyin = "Shèhuì yuèláiyuè zūnzhòng guǎngdà fùnǚ.",
        wordChips = listOf("妇女。:fùnǚ.", "广大:guǎngdà", "尊重:zūnzhòng", "越来越:yuèláiyuè", "社会:Shèhuì"),
        correctAnswer = "社会,越来越,尊重,广大,妇女。",
        audioToSpeak = "社会越来越尊重广大妇女。"
    )
)
