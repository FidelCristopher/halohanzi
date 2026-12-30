package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab64Stage4Part1Exercises = listOf(
    Exercise(
        id = "u64_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们终于成功了！",
        targetPinyin = "Wǒmen zhōngyú chénggōng le!",
        targetTranslation = "Kami akhirnya berhasil!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("终于:zhōngyú", "我们:Wǒmen", "了！:le!", "成功:chénggōng"),
        correctAnswer = "我们,终于,成功,了！",
        audioToSpeak = "我们终于成功了！"
    ),
    Exercise(
        id = "u64_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要害怕失败。",
        targetPinyin = "Búyào hàipà shībài.",
        targetTranslation = "Jangan takut gagal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要:Búyào", "失败。:shībài.", "害怕:hàipà"),
        correctAnswer = "不要,害怕,失败。",
        audioToSpeak = "不要害怕失败。"
    ),
    Exercise(
        id = "u64_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们终于成功了！",
        targetPinyin = "Wǒmen zhōngyú chénggōng le!",
        targetTranslation = "Kami akhirnya berhasil!",
        sentenceWithBlank = "____ 终于 成功 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "了！:le!", "终于:zhōngyú", "成功:chénggōng"),
        correctAnswer = "我们,了！",
        audioToSpeak = "我们终于成功了！"
    ),
    Exercise(
        id = "u64_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要害怕失败。",
        targetPinyin = "Búyào hàipà shībài.",
        targetTranslation = "Jangan takut gagal.",
        sentenceWithBlank = "____ 害怕 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "失败。:shībài.", "害怕:hàipà", "终于:zhōngyú"),
        correctAnswer = "不要,失败。",
        audioToSpeak = "不要害怕失败。"
    ),
    Exercise(
        id = "u64_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成功",
        targetPinyin = "chénggōng",
        targetTranslation = "Berhasil / sukses",
        correctAnswer = "Berhasil / sukses",
        audioToSpeak = "成功",
        pictureOptions = listOf(
            PictureOption("u64_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u64_s4_p1_opt1_1", "Berhasil / sukses", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u64_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失败",
        targetPinyin = "shībài",
        targetTranslation = "Gagal / kegagalan",
        correctAnswer = "Gagal / kegagalan",
        audioToSpeak = "失败",
        pictureOptions = listOf(
            PictureOption("u64_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u64_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u64_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u64_s4_p1_opt2_1", "Gagal / kegagalan", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u64_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养成",
        targetPinyin = "yǎngchéng",
        targetTranslation = "Membentuk kebiasaan",
        correctAnswer = "Membentuk kebiasaan",
        audioToSpeak = "养成",
        pictureOptions = listOf(
            PictureOption("u64_s4_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u64_s4_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u64_s4_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s4_p1_q3_pc1_opt1", "Membentuk kebiasaan", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u64_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s4_p1_m3_1", "成功", "chénggōng", "Berhasil / sukses"),
            MatchPairItem("u64_s4_p1_m3_2", "失败", "shībài", "Gagal / kegagalan"),
            MatchPairItem("u64_s4_p1_m3_3", "养成", "yǎngchéng", "Membentuk kebiasaan")
        )
    ),

    Exercise(
        id = "u64_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berhasil / sukses",
        sentenceWithBlank = "成功 (________)",
        targetHanzi = "成功",
        targetPinyin = "chénggōng",
        correctAnswer = "chenggong",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "o", "a", "i", "u", "s", "t", "l"),
        audioToSpeak = "成功"
    ),

    Exercise(
        id = "u64_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gagal / kegagalan",
        sentenceWithBlank = "失败 (________)",
        targetHanzi = "失败",
        targetPinyin = "shībài",
        correctAnswer = "shibai",
        keyboardKeys = listOf("s", "h", "i", "b", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "失败"
    ),

    Exercise(
        id = "u64_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 终于 成功 了！",
        targetPinyin = "Wǒmen zhōngyú chénggōng le!",
        targetTranslation = "Kami akhirnya berhasil!",
        correctAnswer = "Kami akhirnya berhasil!",
        audioToSpeak = "我们终于成功了！",
        options = listOf(
            "Kami akhirnya berhasil!",
            "Saya tidak dapat menjawabmu.",
            "Saya yakin kamu mampu melakukannya dengan baik.",
            "Di luar hujan deras, kami tidak dapat keluar rumah."
        )
    ),

    Exercise(
        id = "u64_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 害怕 失败。",
        targetPinyin = "Búyào hàipà shībài.",
        targetTranslation = "Jangan takut gagal.",
        correctAnswer = "Jangan takut gagal.",
        illustrationRes = 0,
        audioToSpeak = "不要害怕失败。",
        options = listOf(
            "Jangan takut gagal.",
            "Setelah gagal jangan menyerah, teruslah berusaha.",
            "Dia bisa kungfu Tiongkok.",
            "Kebetulan sekali, bertemu kamu lagi!"
        )
    ),

    Exercise(
        id = "u64_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami akhirnya berhasil!",
        targetHanzi = "我们 终于 成功 了！",
        targetPinyin = "Wǒmen zhōngyú chénggōng le!",
        wordChips = listOf("终于:zhōngyú", "我们:Wǒmen", "了！:le!", "成功:chénggōng"),
        correctAnswer = "我们,终于,成功,了！",
        illustrationRes = 0,
        audioToSpeak = "我们终于成功了！"
    ),

    Exercise(
        id = "u64_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan takut gagal.",
        targetHanzi = "不要 害怕 失败。",
        targetPinyin = "Búyào hàipà shībài.",
        wordChips = listOf("不要:Búyào", "失败。:shībài.", "害怕:hàipà"),
        correctAnswer = "不要,害怕,失败。",
        audioToSpeak = "不要害怕失败。"
    )
)

val bab64Stage4Part2Exercises = listOf(
    Exercise(
        id = "u64_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失败",
        targetPinyin = "shībài",
        targetTranslation = "Gagal / kegagalan",
        correctAnswer = "Gagal / kegagalan",
        audioToSpeak = "失败",
        pictureOptions = listOf(
            PictureOption("u64_s4_p2_opt1_1", "Gagal / kegagalan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u64_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u64_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u64_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u64_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "养成",
        targetPinyin = "yǎngchéng",
        targetTranslation = "Membentuk kebiasaan",
        correctAnswer = "Membentuk kebiasaan",
        audioToSpeak = "养成",
        pictureOptions = listOf(
            PictureOption("u64_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u64_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u64_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u64_s4_p2_opt2_1", "Membentuk kebiasaan", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u64_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成功",
        targetPinyin = "chénggōng",
        targetTranslation = "Berhasil / sukses",
        correctAnswer = "Berhasil / sukses",
        audioToSpeak = "成功",
        pictureOptions = listOf(
            PictureOption("u64_s4_p2_q3_pc1_opt1", "Berhasil / sukses", "", R.drawable.art_eval_trophy, true),
            PictureOption("u64_s4_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s4_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u64_s4_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u64_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s4_p2_m3_1", "成功", "chénggōng", "Berhasil / sukses"),
            MatchPairItem("u64_s4_p2_m3_2", "失败", "shībài", "Gagal / kegagalan"),
            MatchPairItem("u64_s4_p2_m3_3", "养成", "yǎngchéng", "Membentuk kebiasaan")
        )
    ),

    Exercise(
        id = "u64_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gagal / kegagalan",
        sentenceWithBlank = "失败 (________)",
        targetHanzi = "失败",
        targetPinyin = "shībài",
        correctAnswer = "shibai",
        keyboardKeys = listOf("s", "h", "i", "b", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "失败"
    ),

    Exercise(
        id = "u64_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membentuk kebiasaan",
        sentenceWithBlank = "养成 (________)",
        targetHanzi = "养成",
        targetPinyin = "yǎngchéng",
        correctAnswer = "yangcheng",
        keyboardKeys = listOf("y", "a", "n", "g", "c", "h", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "养成"
    ),

    Exercise(
        id = "u64_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 养成 早起 的 习惯。",
        targetPinyin = "Wǒmen yào yǎngchéng zǎoqǐ de xíguàn.",
        targetTranslation = "Kita harus membentuk kebiasaan bangun pagi.",
        correctAnswer = "Kita harus membentuk kebiasaan bangun pagi.",
        audioToSpeak = "我们要养成早起的习惯。",
        options = listOf(
            "Kita harus membentuk kebiasaan bangun pagi.",
            "Saya yakin kamu mampu melakukannya dengan baik.",
            "Di luar hujan deras, kami tidak dapat keluar rumah.",
            "Kami akhirnya berhasil!"
        )
    ),

    Exercise(
        id = "u64_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "失败 以后 不要 放弃， 继续 努力。",
        targetPinyin = "Shībài yǐhòu búyào fàngqì, jìxù nǔlì.",
        targetTranslation = "Setelah gagal jangan menyerah, teruslah berusaha.",
        correctAnswer = "Setelah gagal jangan menyerah, teruslah berusaha.",
        illustrationRes = 0,
        audioToSpeak = "失败以后不要放弃，继续努力。",
        options = listOf(
            "Setelah gagal jangan menyerah, teruslah berusaha.",
            "Dia bisa kungfu Tiongkok.",
            "Kebetulan sekali, bertemu kamu lagi!",
            "Pak, permisi bagaimana jalan ke bandara?"
        )
    ),

    Exercise(
        id = "u64_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus membentuk kebiasaan bangun pagi.",
        targetHanzi = "我们 要 养成 早起 的 习惯。",
        targetPinyin = "Wǒmen yào yǎngchéng zǎoqǐ de xíguàn.",
        wordChips = listOf("养成:yǎngchéng", "习惯。:xíguàn.", "的:de", "要:yào", "我们:Wǒmen", "早起:zǎoqǐ"),
        correctAnswer = "我们,要,养成,早起,的,习惯。",
        illustrationRes = 0,
        audioToSpeak = "我们要养成早起的习惯。"
    ),

    Exercise(
        id = "u64_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah gagal jangan menyerah, teruslah berusaha.",
        targetHanzi = "失败 以后 不要 放弃， 继续 努力。",
        targetPinyin = "Shībài yǐhòu búyào fàngqì, jìxù nǔlì.",
        wordChips = listOf("努力。:nǔlì.", "以后:yǐhòu", "继续:jìxù", "不要:búyào", "失败:Shībài", "放弃，:fàngqì,"),
        correctAnswer = "失败,以后,不要,放弃，,继续,努力。",
        audioToSpeak = "失败以后不要放弃，继续努力。"
    )
)
