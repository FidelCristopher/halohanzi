package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab80Stage1Part1Exercises = listOf(
    Exercise(
        id = "u80_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸在工厂上班。",
        targetPinyin = "Bàba zài gōngchǎng shàngbān.",
        targetTranslation = "Ayah bekerja di pabrik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "工厂:gōngchǎng", "爸爸:Bàba", "上班。:shàngbān."),
        correctAnswer = "爸爸,在,工厂,上班。",
        audioToSpeak = "爸爸在工厂上班。"
    ),
    Exercise(
        id = "u80_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那座桥很长。",
        targetPinyin = "Nà zuò qiáo hěn cháng.",
        targetTranslation = "Jembatan itu sangat panjang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("那:Nà", "长。:cháng.", "桥:qiáo", "座:zuò", "很:hěn"),
        correctAnswer = "那,座,桥,很,长。",
        audioToSpeak = "那座桥很长。"
    ),
    Exercise(
        id = "u80_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸在工厂上班。",
        targetPinyin = "Bàba zài gōngchǎng shàngbān.",
        targetTranslation = "Ayah bekerja di pabrik.",
        sentenceWithBlank = "____ 在 工厂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "上班。:shàngbān.", "在:zài", "工厂:gōngchǎng"),
        correctAnswer = "爸爸,上班。",
        audioToSpeak = "爸爸在工厂上班。"
    ),
    Exercise(
        id = "u80_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那座桥很长。",
        targetPinyin = "Nà zuò qiáo hěn cháng.",
        targetTranslation = "Jembatan itu sangat panjang.",
        sentenceWithBlank = "____ 座 桥 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "长。:cháng.", "桥:qiáo", "座:zuò"),
        correctAnswer = "那,长。",
        audioToSpeak = "那座桥很长。"
    ),
    Exercise(
        id = "u80_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂",
        targetPinyin = "chǎng",
        targetTranslation = "Pabrik / instalasi",
        correctAnswer = "Pabrik / instalasi",
        audioToSpeak = "厂",
        pictureOptions = listOf(
            PictureOption("u80_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u80_s1_p1_opt1_1", "Pabrik / instalasi", "", R.drawable.art_work_office, true),
            PictureOption("u80_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u80_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u80_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工厂",
        targetPinyin = "gōngchǎng",
        targetTranslation = "Pabrik",
        correctAnswer = "Pabrik",
        audioToSpeak = "工厂",
        pictureOptions = listOf(
            PictureOption("u80_s1_p1_opt2_1", "Pabrik", "", R.drawable.art_work_office, true),
            PictureOption("u80_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u80_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u80_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u80_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桥",
        targetPinyin = "qiáo",
        targetTranslation = "Jembatan",
        correctAnswer = "Jembatan",
        audioToSpeak = "桥",
        pictureOptions = listOf(
            PictureOption("u80_s1_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u80_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u80_s1_p1_q3_pc1_opt3", "Jembatan", "", R.drawable.art_fam_home, true),
            PictureOption("u80_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u80_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s1_p1_m3_1", "厂", "chǎng", "Pabrik / instalasi"),
            MatchPairItem("u80_s1_p1_m3_2", "工厂", "gōngchǎng", "Pabrik"),
            MatchPairItem("u80_s1_p1_m3_3", "桥", "qiáo", "Jembatan")
        )
    ),

    Exercise(
        id = "u80_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pabrik / instalasi",
        sentenceWithBlank = "厂 (________)",
        targetHanzi = "厂",
        targetPinyin = "chǎng",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "厂"
    ),

    Exercise(
        id = "u80_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pabrik",
        sentenceWithBlank = "工厂 (________)",
        targetHanzi = "工厂",
        targetPinyin = "gōngchǎng",
        correctAnswer = "gongchang",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "工厂"
    ),

    Exercise(
        id = "u80_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 在 工厂 上班。",
        targetPinyin = "Bàba zài gōngchǎng shàngbān.",
        targetTranslation = "Ayah bekerja di pabrik.",
        correctAnswer = "Ayah bekerja di pabrik.",
        audioToSpeak = "爸爸在工厂上班。",
        options = listOf(
            "Ayah bekerja di pabrik.",
            "Kamu pasti bisa, semangat!",
            "Di depan ada sebuah pom bensin.",
            "Saya lelah sampai tidak punya tenaga untuk berjalan."
        )
    ),

    Exercise(
        id = "u80_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那 座 桥 很 长。",
        targetPinyin = "Nà zuò qiáo hěn cháng.",
        targetTranslation = "Jembatan itu sangat panjang.",
        correctAnswer = "Jembatan itu sangat panjang.",
        illustrationRes = 0,
        audioToSpeak = "那座桥很长。",
        options = listOf(
            "Jembatan itu sangat panjang.",
            "Saya lelah sampai tidak punya tenaga untuk berjalan.",
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
            "Ayah sedang memperbaiki sepeda."
        )
    ),

    Exercise(
        id = "u80_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah bekerja di pabrik.",
        targetHanzi = "爸爸 在 工厂 上班。",
        targetPinyin = "Bàba zài gōngchǎng shàngbān.",
        wordChips = listOf("在:zài", "工厂:gōngchǎng", "爸爸:Bàba", "上班。:shàngbān."),
        correctAnswer = "爸爸,在,工厂,上班。",
        illustrationRes = 0,
        audioToSpeak = "爸爸在工厂上班。"
    ),

    Exercise(
        id = "u80_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jembatan itu sangat panjang.",
        targetHanzi = "那 座 桥 很 长。",
        targetPinyin = "Nà zuò qiáo hěn cháng.",
        wordChips = listOf("那:Nà", "长。:cháng.", "桥:qiáo", "座:zuò", "很:hěn"),
        correctAnswer = "那,座,桥,很,长。",
        audioToSpeak = "那座桥很长。"
    )
)

val bab80Stage1Part2Exercises = listOf(
    Exercise(
        id = "u80_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工厂",
        targetPinyin = "gōngchǎng",
        targetTranslation = "Pabrik",
        correctAnswer = "Pabrik",
        audioToSpeak = "工厂",
        pictureOptions = listOf(
            PictureOption("u80_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u80_s1_p2_opt1_1", "Pabrik", "", R.drawable.art_work_office, true),
            PictureOption("u80_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u80_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u80_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桥",
        targetPinyin = "qiáo",
        targetTranslation = "Jembatan",
        correctAnswer = "Jembatan",
        audioToSpeak = "桥",
        pictureOptions = listOf(
            PictureOption("u80_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u80_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u80_s1_p2_opt2_1", "Jembatan", "", R.drawable.art_fam_home, true),
            PictureOption("u80_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u80_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厂",
        targetPinyin = "chǎng",
        targetTranslation = "Pabrik / instalasi",
        correctAnswer = "Pabrik / instalasi",
        audioToSpeak = "厂",
        pictureOptions = listOf(
            PictureOption("u80_s1_p2_q3_pc1_opt1", "Pabrik / instalasi", "", R.drawable.art_work_office, true),
            PictureOption("u80_s1_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u80_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u80_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u80_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u80_s1_p2_m3_1", "厂", "chǎng", "Pabrik / instalasi"),
            MatchPairItem("u80_s1_p2_m3_2", "工厂", "gōngchǎng", "Pabrik"),
            MatchPairItem("u80_s1_p2_m3_3", "桥", "qiáo", "Jembatan")
        )
    ),

    Exercise(
        id = "u80_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pabrik",
        sentenceWithBlank = "工厂 (________)",
        targetHanzi = "工厂",
        targetPinyin = "gōngchǎng",
        correctAnswer = "gongchang",
        keyboardKeys = listOf("g", "o", "n", "c", "h", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "工厂"
    ),

    Exercise(
        id = "u80_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jembatan",
        sentenceWithBlank = "桥 (________)",
        targetHanzi = "桥",
        targetPinyin = "qiáo",
        correctAnswer = "qiao",
        keyboardKeys = listOf("q", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "桥"
    ),

    Exercise(
        id = "u80_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "河边 新修了 一座 大 桥。",
        targetPinyin = "Hébiān xīnxiūle yízuò dà qiáo.",
        targetTranslation = "Di tepi sungai baru dibangun sebuah jembatan besar.",
        correctAnswer = "Di tepi sungai baru dibangun sebuah jembatan besar.",
        audioToSpeak = "河边新修了一座大桥。",
        options = listOf(
            "Di tepi sungai baru dibangun sebuah jembatan besar.",
            "Di depan ada sebuah pom bensin.",
            "Saya lelah sampai tidak punya tenaga untuk berjalan.",
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM."
        )
    ),

    Exercise(
        id = "u80_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 厂 每天 生产 很多 衣服。",
        targetPinyin = "Zhège chǎng měitiān shēngchǎn hěnduō yīfu.",
        targetTranslation = "Pabrik ini setiap hari memproduksi banyak pakaian.",
        correctAnswer = "Pabrik ini setiap hari memproduksi banyak pakaian.",
        illustrationRes = 0,
        audioToSpeak = "这个厂每天生产很多衣服。",
        options = listOf(
            "Pabrik ini setiap hari memproduksi banyak pakaian.",
            "Mobil kehabisan bensin, ayo ke pom bensin isi BBM.",
            "Ayah sedang memperbaiki sepeda.",
            "Dia bisa memperbaiki komputer."
        )
    ),

    Exercise(
        id = "u80_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tepi sungai baru dibangun sebuah jembatan besar.",
        targetHanzi = "河边 新修了 一座 大 桥。",
        targetPinyin = "Hébiān xīnxiūle yízuò dà qiáo.",
        wordChips = listOf("新修了:xīnxiūle", "大:dà", "一座:yízuò", "河边:Hébiān", "桥。:qiáo."),
        correctAnswer = "河边,新修了,一座,大,桥。",
        illustrationRes = 0,
        audioToSpeak = "河边新修了一座大桥。"
    ),

    Exercise(
        id = "u80_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pabrik ini setiap hari memproduksi banyak pakaian.",
        targetHanzi = "这个 厂 每天 生产 很多 衣服。",
        targetPinyin = "Zhège chǎng měitiān shēngchǎn hěnduō yīfu.",
        wordChips = listOf("厂:chǎng", "很多:hěnduō", "每天:měitiān", "这个:Zhège", "衣服。:yīfu.", "生产:shēngchǎn"),
        correctAnswer = "这个,厂,每天,生产,很多,衣服。",
        audioToSpeak = "这个厂每天生产很多衣服。"
    )
)
