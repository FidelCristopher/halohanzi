package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab114Stage7Part1Exercises = listOf(
    Exercise(
        id = "u114_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "商店已经关闭了。",
        targetPinyin = "Shāngdiàn yǐjīng guānbì le.",
        targetTranslation = "Toko sudah tutup.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("商店:Shāngdiàn", "了。:le.", "关闭:guānbì", "已经:yǐjīng"),
        correctAnswer = "商店,已经,关闭,了。",
        audioToSpeak = "商店已经关闭了。"
    ),
    Exercise(
        id = "u114_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弄坏东西要赔。",
        targetPinyin = "Nònghuài dōngxi yào péi.",
        targetTranslation = "Merusak barang harus mengganti rugi.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("东西:dōngxi", "要:yào", "弄坏:Nònghuài", "赔。:péi."),
        correctAnswer = "弄坏,东西,要,赔。",
        audioToSpeak = "弄坏东西要赔。"
    ),
    Exercise(
        id = "u114_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "商店已经关闭了。",
        targetPinyin = "Shāngdiàn yǐjīng guānbì le.",
        targetTranslation = "Toko sudah tutup.",
        sentenceWithBlank = "____ 已经 关闭 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("商店:Shāngdiàn", "了。:le.", "关闭:guānbì", "已经:yǐjīng"),
        correctAnswer = "商店,了。",
        audioToSpeak = "商店已经关闭了。"
    ),
    Exercise(
        id = "u114_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弄坏东西要赔。",
        targetPinyin = "Nònghuài dōngxi yào péi.",
        targetTranslation = "Merusak barang harus mengganti rugi.",
        sentenceWithBlank = "____ 东西 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弄坏:Nònghuài", "赔。:péi.", "东西:dōngxi", "要:yào"),
        correctAnswer = "弄坏,赔。",
        audioToSpeak = "弄坏东西要赔。"
    ),
    Exercise(
        id = "u114_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赔",
        targetPinyin = "péi",
        targetTranslation = "Mengganti rugi",
        correctAnswer = "Mengganti rugi",
        audioToSpeak = "赔",
        pictureOptions = listOf(
            PictureOption("u114_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u114_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u114_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u114_s7_p1_opt1_1", "Mengganti rugi", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u114_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关闭",
        targetPinyin = "guānbì",
        targetTranslation = "Menutup",
        correctAnswer = "Menutup",
        audioToSpeak = "关闭",
        pictureOptions = listOf(
            PictureOption("u114_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u114_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u114_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u114_s7_p1_opt2_1", "Menutup", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u114_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s7_p1_m3_1", "赔", "péi", "Mengganti rugi"),
            MatchPairItem("u114_s7_p1_m3_2", "关闭", "guānbì", "Menutup")
        )
    ),

    Exercise(
        id = "u114_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengganti rugi",
        sentenceWithBlank = "赔 (________)",
        targetHanzi = "赔",
        targetPinyin = "péi",
        correctAnswer = "pei",
        keyboardKeys = listOf("p", "e", "i", "a", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "赔"
    ),

    Exercise(
        id = "u114_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menutup",
        sentenceWithBlank = "关闭 (________)",
        targetHanzi = "关闭",
        targetPinyin = "guānbì",
        correctAnswer = "guanbi",
        keyboardKeys = listOf("g", "u", "a", "n", "b", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "关闭"
    ),

    Exercise(
        id = "u114_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "商店 已经 关闭 了。",
        targetPinyin = "Shāngdiàn yǐjīng guānbì le.",
        targetTranslation = "Toko sudah tutup.",
        correctAnswer = "Toko sudah tutup.",
        audioToSpeak = "商店已经关闭了。",
        options = listOf(
            "Toko sudah tutup.",
            "Orang tua adalah sandaran kita selamanya.",
            "Apakah perkataan ini ada dasarnya?",
            "Kedua hal ini saling berkaitan."
        )
    ),

    Exercise(
        id = "u114_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弄坏 东西 要 赔。",
        targetPinyin = "Nònghuài dōngxi yào péi.",
        targetTranslation = "Merusak barang harus mengganti rugi.",
        correctAnswer = "Merusak barang harus mengganti rugi.",
        illustrationRes = 0,
        audioToSpeak = "弄坏东西要赔。",
        options = listOf(
            "Merusak barang harus mengganti rugi.",
            "Karena nilai bagus, ayah menghadiahi aku buku.",
            "Toko sudah tutup.",
            "Sebelum meninggalkan ruangan harap matikan komputer."
        )
    ),

    Exercise(
        id = "u114_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko sudah tutup.",
        targetHanzi = "商店 已经 关闭 了。",
        targetPinyin = "Shāngdiàn yǐjīng guānbì le.",
        wordChips = listOf("商店:Shāngdiàn", "了。:le.", "关闭:guānbì", "已经:yǐjīng"),
        correctAnswer = "商店,已经,关闭,了。",
        illustrationRes = 0,
        audioToSpeak = "商店已经关闭了。"
    ),

    Exercise(
        id = "u114_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Merusak barang harus mengganti rugi.",
        targetHanzi = "弄坏 东西 要 赔。",
        targetPinyin = "Nònghuài dōngxi yào péi.",
        wordChips = listOf("东西:dōngxi", "要:yào", "弄坏:Nònghuài", "赔。:péi."),
        correctAnswer = "弄坏,东西,要,赔。",
        audioToSpeak = "弄坏东西要赔。"
    )
)

val bab114Stage7Part2Exercises = listOf(
    Exercise(
        id = "u114_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关闭",
        targetPinyin = "guānbì",
        targetTranslation = "Menutup",
        correctAnswer = "Menutup",
        audioToSpeak = "关闭",
        pictureOptions = listOf(
            PictureOption("u114_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u114_s7_p2_opt1_1", "Menutup", "", R.drawable.art_edu_notebook, true),
            PictureOption("u114_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u114_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u114_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赔",
        targetPinyin = "péi",
        targetTranslation = "Mengganti rugi",
        correctAnswer = "Mengganti rugi",
        audioToSpeak = "赔",
        pictureOptions = listOf(
            PictureOption("u114_s7_p2_q2_pc1_opt3", "Mengganti rugi", "", R.drawable.art_yuan_currency, true),
            PictureOption("u114_s7_p2_q2_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u114_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u114_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u114_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s7_p2_m2_1", "赔", "péi", "Mengganti rugi"),
            MatchPairItem("u114_s7_p2_m2_2", "关闭", "guānbì", "Menutup")
        )
    ),

    Exercise(
        id = "u114_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menutup",
        sentenceWithBlank = "关闭 (________)",
        targetHanzi = "关闭",
        targetPinyin = "guānbì",
        correctAnswer = "guanbi",
        keyboardKeys = listOf("g", "u", "a", "n", "b", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "关闭"
    ),

    Exercise(
        id = "u114_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 房间 前 请 关闭 电脑。",
        targetPinyin = "Líkāi fángjiān qián qǐng guānbì diànnǎo.",
        targetTranslation = "Sebelum meninggalkan ruangan harap matikan komputer.",
        correctAnswer = "Sebelum meninggalkan ruangan harap matikan komputer.",
        audioToSpeak = "离开房间前请关闭电脑。",
        options = listOf(
            "Sebelum meninggalkan ruangan harap matikan komputer.",
            "Apakah perkataan ini ada dasarnya?",
            "Kedua hal ini saling berkaitan.",
            "Tolong siapkan semua dokumen yang berkaitan."
        )
    ),

    Exercise(
        id = "u114_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "对不起， 我 赔 你 新 杯子。",
        targetPinyin = "Duìbuqǐ, wǒ péi nǐ xīn bēizi.",
        targetTranslation = "Maaf, aku ganti kamu dengan gelas baru.",
        correctAnswer = "Maaf, aku ganti kamu dengan gelas baru.",
        illustrationRes = 0,
        audioToSpeak = "对不起，我赔你新杯子。",
        options = listOf(
            "Maaf, aku ganti kamu dengan gelas baru.",
            "Toko sudah tutup.",
            "Merusak barang harus mengganti rugi.",
            "Sebelum meninggalkan ruangan harap matikan komputer."
        )
    ),

    Exercise(
        id = "u114_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan ruangan harap matikan komputer.",
        targetHanzi = "离开 房间 前 请 关闭 电脑。",
        targetPinyin = "Líkāi fángjiān qián qǐng guānbì diànnǎo.",
        wordChips = listOf("房间:fángjiān", "请:qǐng", "前:qián", "关闭:guānbì", "离开:Líkāi", "电脑。:diànnǎo."),
        correctAnswer = "离开,房间,前,请,关闭,电脑。",
        illustrationRes = 0,
        audioToSpeak = "离开房间前请关闭电脑。"
    ),

    Exercise(
        id = "u114_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Maaf, aku ganti kamu dengan gelas baru.",
        targetHanzi = "对不起， 我 赔 你 新 杯子。",
        targetPinyin = "Duìbuqǐ, wǒ péi nǐ xīn bēizi.",
        wordChips = listOf("新:xīn", "你:nǐ", "对不起，:Duìbuqǐ,", "赔:péi", "我:wǒ", "杯子。:bēizi."),
        correctAnswer = "对不起，,我,赔,你,新,杯子。",
        audioToSpeak = "对不起，我赔你新杯子。"
    )
)
