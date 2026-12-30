package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab145Stage2Part1Exercises = listOf(
    Exercise(
        id = "u145_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "屋里有点暗。",
        targetPinyin = "Wūlǐ yǒudiǎn àn.",
        targetTranslation = "Di dalam ruangan agak gelap.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有点:yǒudiǎn", "屋里:Wūlǐ", "暗。:àn."),
        correctAnswer = "屋里,有点,暗。",
        audioToSpeak = "屋里有点暗。"
    ),
    Exercise(
        id = "u145_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天已经黑了。",
        targetPinyin = "Tiān yǐjīng hēi le.",
        targetTranslation = "Langit sudah gelap.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "天:Tiān", "已经:yǐjīng", "黑:hēi"),
        correctAnswer = "天,已经,黑,了。",
        audioToSpeak = "天已经黑了。"
    ),
    Exercise(
        id = "u145_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "屋里有点暗。",
        targetPinyin = "Wūlǐ yǒudiǎn àn.",
        targetTranslation = "Di dalam ruangan agak gelap.",
        sentenceWithBlank = "____ 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("屋里:Wūlǐ", "暗。:àn.", "有点:yǒudiǎn", "了。:le."),
        correctAnswer = "屋里,暗。",
        audioToSpeak = "屋里有点暗。"
    ),
    Exercise(
        id = "u145_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天已经黑了。",
        targetPinyin = "Tiān yǐjīng hēi le.",
        targetTranslation = "Langit sudah gelap.",
        sentenceWithBlank = "____ 已经 黑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天:Tiān", "了。:le.", "已经:yǐjīng", "黑:hēi"),
        correctAnswer = "天,了。",
        audioToSpeak = "天已经黑了。"
    ),
    Exercise(
        id = "u145_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暗",
        targetPinyin = "àn",
        targetTranslation = "gelap, redup",
        correctAnswer = "gelap, redup",
        audioToSpeak = "暗",
        pictureOptions = listOf(
            PictureOption("u145_s2_p1_opt1_1", "gelap, redup", "", R.drawable.art_gram_future, true),
            PictureOption("u145_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u145_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑",
        targetPinyin = "hēi",
        targetTranslation = "hitam, gelap",
        correctAnswer = "hitam, gelap",
        audioToSpeak = "黑",
        pictureOptions = listOf(
            PictureOption("u145_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u145_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u145_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u145_s2_p1_opt2_1", "hitam, gelap", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u145_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白",
        targetPinyin = "bái",
        targetTranslation = "putih; sia-sia",
        correctAnswer = "putih; sia-sia",
        audioToSpeak = "白",
        pictureOptions = listOf(
            PictureOption("u145_s2_p1_q3_pc1_opt1", "putih; sia-sia", "", R.drawable.art_cal_today, true),
            PictureOption("u145_s2_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u145_s2_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s2_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u145_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s2_p1_m3_1", "暗", "àn", "gelap, redup"),
            MatchPairItem("u145_s2_p1_m3_2", "黑", "hēi", "hitam, gelap"),
            MatchPairItem("u145_s2_p1_m3_3", "白", "bái", "putih; sia-sia")
        )
    ),

    Exercise(
        id = "u145_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelap, redup",
        sentenceWithBlank = "暗 (________)",
        targetHanzi = "暗",
        targetPinyin = "àn",
        correctAnswer = "an",
        keyboardKeys = listOf("a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "暗"
    ),

    Exercise(
        id = "u145_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hitam, gelap",
        sentenceWithBlank = "黑 (________)",
        targetHanzi = "黑",
        targetPinyin = "hēi",
        correctAnswer = "hei",
        keyboardKeys = listOf("h", "e", "i", "a", "o", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "黑"
    ),

    Exercise(
        id = "u145_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "屋里 有点 暗。",
        targetPinyin = "Wūlǐ yǒudiǎn àn.",
        targetTranslation = "Di dalam ruangan agak gelap.",
        correctAnswer = "Di dalam ruangan agak gelap.",
        audioToSpeak = "屋里有点暗。",
        options = listOf(
            "Di dalam ruangan agak gelap.",
            "Dia memakai sehelai kemeja putih.",
            "Hari sudah gelap, tolong nyalakan lampu.",
            "Apel merah sangat manis."
        )
    ),

    Exercise(
        id = "u145_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天 已经 黑 了。",
        targetPinyin = "Tiān yǐjīng hēi le.",
        targetTranslation = "Langit sudah gelap.",
        correctAnswer = "Langit sudah gelap.",
        illustrationRes = 0,
        audioToSpeak = "天已经黑了。",
        options = listOf(
            "Langit sudah gelap.",
            "Ibu membeli timun.",
            "Di kebun mekar banyak bunga ungu.",
            "Makan timun dingin di musim panas sangat segar."
        )
    ),

    Exercise(
        id = "u145_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam ruangan agak gelap.",
        targetHanzi = "屋里 有点 暗。",
        targetPinyin = "Wūlǐ yǒudiǎn àn.",
        wordChips = listOf("有点:yǒudiǎn", "屋里:Wūlǐ", "暗。:àn."),
        correctAnswer = "屋里,有点,暗。",
        illustrationRes = 0,
        audioToSpeak = "屋里有点暗。"
    ),

    Exercise(
        id = "u145_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Langit sudah gelap.",
        targetHanzi = "天 已经 黑 了。",
        targetPinyin = "Tiān yǐjīng hēi le.",
        wordChips = listOf("了。:le.", "天:Tiān", "已经:yǐjīng", "黑:hēi"),
        correctAnswer = "天,已经,黑,了。",
        audioToSpeak = "天已经黑了。"
    )
)

val bab145Stage2Part2Exercises = listOf(
    Exercise(
        id = "u145_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑",
        targetPinyin = "hēi",
        targetTranslation = "hitam, gelap",
        correctAnswer = "hitam, gelap",
        audioToSpeak = "黑",
        pictureOptions = listOf(
            PictureOption("u145_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u145_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u145_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u145_s2_p2_opt1_1", "hitam, gelap", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u145_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白",
        targetPinyin = "bái",
        targetTranslation = "putih; sia-sia",
        correctAnswer = "putih; sia-sia",
        audioToSpeak = "白",
        pictureOptions = listOf(
            PictureOption("u145_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u145_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u145_s2_p2_opt2_1", "putih; sia-sia", "", R.drawable.art_cal_today, true),
            PictureOption("u145_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u145_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暗",
        targetPinyin = "àn",
        targetTranslation = "gelap, redup",
        correctAnswer = "gelap, redup",
        audioToSpeak = "暗",
        pictureOptions = listOf(
            PictureOption("u145_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u145_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u145_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u145_s2_p2_q3_pc1_opt2", "gelap, redup", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u145_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u145_s2_p2_m3_1", "暗", "àn", "gelap, redup"),
            MatchPairItem("u145_s2_p2_m3_2", "黑", "hēi", "hitam, gelap"),
            MatchPairItem("u145_s2_p2_m3_3", "白", "bái", "putih; sia-sia")
        )
    ),

    Exercise(
        id = "u145_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hitam, gelap",
        sentenceWithBlank = "黑 (________)",
        targetHanzi = "黑",
        targetPinyin = "hēi",
        correctAnswer = "hei",
        keyboardKeys = listOf("h", "e", "i", "a", "o", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "黑"
    ),

    Exercise(
        id = "u145_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putih; sia-sia",
        sentenceWithBlank = "白 (________)",
        targetHanzi = "白",
        targetPinyin = "bái",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "白"
    ),

    Exercise(
        id = "u145_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 穿 着 一件 白 衬衫。",
        targetPinyin = "Tā chuān zhe yījiàn bái chènshān.",
        targetTranslation = "Dia memakai sehelai kemeja putih.",
        correctAnswer = "Dia memakai sehelai kemeja putih.",
        audioToSpeak = "她穿着一件白衬衫。",
        options = listOf(
            "Dia memakai sehelai kemeja putih.",
            "Hari sudah gelap, tolong nyalakan lampu.",
            "Apel merah sangat manis.",
            "Ibu membeli timun."
        )
    ),

    Exercise(
        id = "u145_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天 黑 了 请 打开 灯光。",
        targetPinyin = "Tiān hēi le qǐng dǎkāi dēngguāng.",
        targetTranslation = "Hari sudah gelap, tolong nyalakan lampu.",
        correctAnswer = "Hari sudah gelap, tolong nyalakan lampu.",
        illustrationRes = 0,
        audioToSpeak = "天黑了请打开灯光。",
        options = listOf(
            "Hari sudah gelap, tolong nyalakan lampu.",
            "Di kebun mekar banyak bunga ungu.",
            "Makan timun dingin di musim panas sangat segar.",
            "Di atas meja ada debu."
        )
    ),

    Exercise(
        id = "u145_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memakai sehelai kemeja putih.",
        targetHanzi = "她 穿 着 一件 白 衬衫。",
        targetPinyin = "Tā chuān zhe yījiàn bái chènshān.",
        wordChips = listOf("一件:yījiàn", "衬衫。:chènshān.", "她:Tā", "白:bái", "着:zhe", "穿:chuān"),
        correctAnswer = "她,穿,着,一件,白,衬衫。",
        illustrationRes = 0,
        audioToSpeak = "她穿着一件白衬衫。"
    ),

    Exercise(
        id = "u145_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari sudah gelap, tolong nyalakan lampu.",
        targetHanzi = "天 黑 了 请 打开 灯光。",
        targetPinyin = "Tiān hēi le qǐng dǎkāi dēngguāng.",
        wordChips = listOf("黑:hēi", "天:Tiān", "了:le", "打开:dǎkāi", "灯光。:dēngguāng.", "请:qǐng"),
        correctAnswer = "天,黑,了,请,打开,灯光。",
        audioToSpeak = "天黑了请打开灯光。"
    )
)
