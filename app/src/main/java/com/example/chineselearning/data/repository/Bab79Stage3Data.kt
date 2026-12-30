package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab79Stage3Part1Exercises = listOf(
    Exercise(
        id = "u79_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请三天以内回来。",
        targetPinyin = "Qǐng sāntiān yǐnèi huílái.",
        targetTranslation = "Tolong kembali dalam tiga hari.",
        dialogueSpeakerText = "这些书的数量很多。",
        dialogueSpeakerPinyin = "Zhèxiē shū de shùliàng hěnduō.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("回来。:huílái.", "以内:yǐnèi", "三天:sāntiān", "请:Qǐng"),
        correctAnswer = "请,三天,以内,回来。",
        audioToSpeak = "请三天以内回来。"
    ),
    Exercise(
        id = "u79_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这些书的数量很多。",
        targetPinyin = "Zhèxiē shū de shùliàng hěnduō.",
        targetTranslation = "Jumlah buku-buku ini sangat banyak.",
        dialogueSpeakerText = "请三天以内回来。",
        dialogueSpeakerPinyin = "Qǐng sāntiān yǐnèi huílái.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("书:shū", "这些:Zhèxiē", "的:de", "数量:shùliàng", "很多。:hěnduō."),
        correctAnswer = "这些,书,的,数量,很多。",
        audioToSpeak = "这些书的数量很多。"
    ),
    Exercise(
        id = "u79_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请三天以内回来。",
        targetPinyin = "Qǐng sāntiān yǐnèi huílái.",
        targetTranslation = "Tolong kembali dalam tiga hari.",
        sentenceWithBlank = "____ 三天 以内 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "回来。:huílái.", "以内:yǐnèi", "三天:sāntiān"),
        correctAnswer = "请,回来。",
        audioToSpeak = "请三天以内回来。"
    ),
    Exercise(
        id = "u79_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这些书的数量很多。",
        targetPinyin = "Zhèxiē shū de shùliàng hěnduō.",
        targetTranslation = "Jumlah buku-buku ini sangat banyak.",
        sentenceWithBlank = "____ 书 的 数量 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这些:Zhèxiē", "很多。:hěnduō.", "书:shū", "的:de"),
        correctAnswer = "这些,很多。",
        audioToSpeak = "这些书的数量很多。"
    ),
    Exercise(
        id = "u79_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数量",
        targetPinyin = "shùliàng",
        targetTranslation = "Jumlah / kuantitas",
        correctAnswer = "Jumlah / kuantitas",
        audioToSpeak = "数量",
        pictureOptions = listOf(
            PictureOption("u79_s3_p1_opt1_1", "Jumlah / kuantitas", "", R.drawable.art_body_height, true),
            PictureOption("u79_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u79_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u79_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以内",
        targetPinyin = "yǐnèi",
        targetTranslation = "Dalam batas / di dalam",
        correctAnswer = "Dalam batas / di dalam",
        audioToSpeak = "以内",
        pictureOptions = listOf(
            PictureOption("u79_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u79_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u79_s3_p1_opt2_1", "Dalam batas / di dalam", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u79_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现有",
        targetPinyin = "xiànyǒu",
        targetTranslation = "Yang ada saat ini",
        correctAnswer = "Yang ada saat ini",
        audioToSpeak = "现有",
        pictureOptions = listOf(
            PictureOption("u79_s3_p1_q3_pc1_opt2", "Yang ada saat ini", "", R.drawable.art_digi_internet, true),
            PictureOption("u79_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u79_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s3_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u79_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s3_p1_m3_1", "数量", "shùliàng", "Jumlah / kuantitas"),
            MatchPairItem("u79_s3_p1_m3_2", "以内", "yǐnèi", "Dalam batas / di dalam"),
            MatchPairItem("u79_s3_p1_m3_3", "现有", "xiànyǒu", "Yang ada saat ini")
        )
    ),

    Exercise(
        id = "u79_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jumlah / kuantitas",
        sentenceWithBlank = "数量 (________)",
        targetHanzi = "数量",
        targetPinyin = "shùliàng",
        correctAnswer = "shuliang",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "a", "n", "g", "e", "o", "t", "m"),
        audioToSpeak = "数量"
    ),

    Exercise(
        id = "u79_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dalam batas / di dalam",
        sentenceWithBlank = "以内 (________)",
        targetHanzi = "以内",
        targetPinyin = "yǐnèi",
        correctAnswer = "yinei",
        keyboardKeys = listOf("y", "i", "n", "e", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "以内"
    ),

    Exercise(
        id = "u79_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 三天 以内 回来。",
        targetPinyin = "Qǐng sāntiān yǐnèi huílái.",
        targetTranslation = "Tolong kembali dalam tiga hari.",
        correctAnswer = "Tolong kembali dalam tiga hari.",
        audioToSpeak = "请三天以内回来。",
        options = listOf(
            "Tolong kembali dalam tiga hari.",
            "Dia pada dasarnya pergi lari setiap hari.",
            "Jumlah buku-buku ini sangat banyak.",
            "Kita pakai dulu komputer yang ada saat ini ya."
        )
    ),

    Exercise(
        id = "u79_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这些 书 的 数量 很多。",
        targetPinyin = "Zhèxiē shū de shùliàng hěnduō.",
        targetTranslation = "Jumlah buku-buku ini sangat banyak.",
        correctAnswer = "Jumlah buku-buku ini sangat banyak.",
        illustrationRes = 0,
        audioToSpeak = "这些书的数量很多。",
        options = listOf(
            "Jumlah buku-buku ini sangat banyak.",
            "Dia menulis dengan sangat rinci.",
            "Saya menentang rencana ini.",
            "Semua orang punya pendapat berbeda tentang hal ini."
        )
    ),

    Exercise(
        id = "u79_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kembali dalam tiga hari.",
        targetHanzi = "请 三天 以内 回来。",
        targetPinyin = "Qǐng sāntiān yǐnèi huílái.",
        wordChips = listOf("回来。:huílái.", "以内:yǐnèi", "三天:sāntiān", "请:Qǐng"),
        correctAnswer = "请,三天,以内,回来。",
        illustrationRes = 0,
        audioToSpeak = "请三天以内回来。"
    ),

    Exercise(
        id = "u79_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jumlah buku-buku ini sangat banyak.",
        targetHanzi = "这些 书 的 数量 很多。",
        targetPinyin = "Zhèxiē shū de shùliàng hěnduō.",
        wordChips = listOf("书:shū", "这些:Zhèxiē", "的:de", "数量:shùliàng", "很多。:hěnduō."),
        correctAnswer = "这些,书,的,数量,很多。",
        audioToSpeak = "这些书的数量很多。"
    )
)

val bab79Stage3Part2Exercises = listOf(
    Exercise(
        id = "u79_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以内",
        targetPinyin = "yǐnèi",
        targetTranslation = "Dalam batas / di dalam",
        correctAnswer = "Dalam batas / di dalam",
        audioToSpeak = "以内",
        pictureOptions = listOf(
            PictureOption("u79_s3_p2_opt1_1", "Dalam batas / di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u79_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u79_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u79_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u79_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现有",
        targetPinyin = "xiànyǒu",
        targetTranslation = "Yang ada saat ini",
        correctAnswer = "Yang ada saat ini",
        audioToSpeak = "现有",
        pictureOptions = listOf(
            PictureOption("u79_s3_p2_opt2_1", "Yang ada saat ini", "", R.drawable.art_digi_internet, true),
            PictureOption("u79_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u79_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u79_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u79_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数量",
        targetPinyin = "shùliàng",
        targetTranslation = "Jumlah / kuantitas",
        correctAnswer = "Jumlah / kuantitas",
        audioToSpeak = "数量",
        pictureOptions = listOf(
            PictureOption("u79_s3_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u79_s3_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u79_s3_p2_q3_pc1_opt1", "Jumlah / kuantitas", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u79_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s3_p2_m3_1", "数量", "shùliàng", "Jumlah / kuantitas"),
            MatchPairItem("u79_s3_p2_m3_2", "以内", "yǐnèi", "Dalam batas / di dalam"),
            MatchPairItem("u79_s3_p2_m3_3", "现有", "xiànyǒu", "Yang ada saat ini")
        )
    ),

    Exercise(
        id = "u79_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dalam batas / di dalam",
        sentenceWithBlank = "以内 (________)",
        targetHanzi = "以内",
        targetPinyin = "yǐnèi",
        correctAnswer = "yinei",
        keyboardKeys = listOf("y", "i", "n", "e", "a", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "以内"
    ),

    Exercise(
        id = "u79_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Yang ada saat ini",
        sentenceWithBlank = "现有 (________)",
        targetHanzi = "现有",
        targetPinyin = "xiànyǒu",
        correctAnswer = "xianyou",
        keyboardKeys = listOf("x", "i", "a", "n", "y", "o", "u", "e", "g", "h", "s", "t"),
        audioToSpeak = "现有"
    ),

    Exercise(
        id = "u79_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 先用 现有 的 电脑 吧。",
        targetPinyin = "Wǒmen xiānyòng xiànyǒu de diànnǎo ba.",
        targetTranslation = "Kita pakai dulu komputer yang ada saat ini ya.",
        correctAnswer = "Kita pakai dulu komputer yang ada saat ini ya.",
        audioToSpeak = "我们先用现有的电脑吧。",
        options = listOf(
            "Kita pakai dulu komputer yang ada saat ini ya.",
            "Tolong kembali dalam tiga hari.",
            "Jumlah buku-buku ini sangat banyak.",
            "Dalam sepuluh menit saya sudah sampai di rumah."
        )
    ),

    Exercise(
        id = "u79_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "十分钟 以内 我 就 到 家。",
        targetPinyin = "Shífēnzhōng yǐnèi wǒ jiù dào jiā.",
        targetTranslation = "Dalam sepuluh menit saya sudah sampai di rumah.",
        correctAnswer = "Dalam sepuluh menit saya sudah sampai di rumah.",
        illustrationRes = 0,
        audioToSpeak = "十分钟以内我就到家。",
        options = listOf(
            "Dalam sepuluh menit saya sudah sampai di rumah.",
            "Saya menentang rencana ini.",
            "Semua orang punya pendapat berbeda tentang hal ini.",
            "Tolong kamu jelaskan lagi secara rinci."
        )
    ),

    Exercise(
        id = "u79_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita pakai dulu komputer yang ada saat ini ya.",
        targetHanzi = "我们 先用 现有 的 电脑 吧。",
        targetPinyin = "Wǒmen xiānyòng xiànyǒu de diànnǎo ba.",
        wordChips = listOf("我们:Wǒmen", "的:de", "吧。:ba.", "现有:xiànyǒu", "先用:xiānyòng", "电脑:diànnǎo"),
        correctAnswer = "我们,先用,现有,的,电脑,吧。",
        illustrationRes = 0,
        audioToSpeak = "我们先用现有的电脑吧。"
    ),

    Exercise(
        id = "u79_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam sepuluh menit saya sudah sampai di rumah.",
        targetHanzi = "十分钟 以内 我 就 到 家。",
        targetPinyin = "Shífēnzhōng yǐnèi wǒ jiù dào jiā.",
        wordChips = listOf("以内:yǐnèi", "到:dào", "十分钟:Shífēnzhōng", "就:jiù", "我:wǒ", "家。:jiā."),
        correctAnswer = "十分钟,以内,我,就,到,家。",
        audioToSpeak = "十分钟以内我就到家。"
    )
)
