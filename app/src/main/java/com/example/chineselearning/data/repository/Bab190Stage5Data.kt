package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab190Stage5Part1Exercises = listOf(
    Exercise(
        id = "u190_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这无疑是一个正确的决定",
        targetPinyin = "Zhè wúyí shì yí gè zhèngquè de juédìng",
        targetTranslation = "Ini tidak diragukan lagi adalah keputusan yang tepat.",
        dialogueSpeakerText = "我对这件事毫无印象",
        dialogueSpeakerPinyin = "Wǒ duì zhè jiàn shì háowú yìnxiàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "无疑:wúyí", "是:shì", "个:gè", "决定:juédìng", "一:yí", "的:de", "正确:zhèngquè"),
        correctAnswer = "这,无疑,是,一,个,正确,的,决定",
        audioToSpeak = "这无疑是一个正确的决定"
    ),
    Exercise(
        id = "u190_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我对这件事毫无印象",
        targetPinyin = "Wǒ duì zhè jiàn shì háowú yìnxiàng",
        targetTranslation = "Saya sama sekali tidak punya ingatan tentang hal ini.",
        dialogueSpeakerText = "这无疑是一个正确的决定",
        dialogueSpeakerPinyin = "Zhè wúyí shì yí gè zhèngquè de juédìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("对:duì", "毫无:háowú", "件:jiàn", "这:zhè", "事:shì", "印象:yìnxiàng", "我:Wǒ"),
        correctAnswer = "我,对,这,件,事,毫无,印象",
        audioToSpeak = "我对这件事毫无印象"
    ),
    Exercise(
        id = "u190_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这无疑是一个正确的决定",
        targetPinyin = "Zhè wúyí shì yí gè zhèngquè de juédìng",
        targetTranslation = "Ini tidak diragukan lagi adalah keputusan yang tepat.",
        sentenceWithBlank = "____ 无疑 是 一 个 正确 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "决定:juédìng", "无疑:wúyí", "是:shì"),
        correctAnswer = "这,决定",
        audioToSpeak = "这无疑是一个正确的决定"
    ),
    Exercise(
        id = "u190_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我对这件事毫无印象",
        targetPinyin = "Wǒ duì zhè jiàn shì háowú yìnxiàng",
        targetTranslation = "Saya sama sekali tidak punya ingatan tentang hal ini.",
        sentenceWithBlank = "____ 对 这 件 事 毫无 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "印象:yìnxiàng", "对:duì", "毫无:háowú"),
        correctAnswer = "我,印象",
        audioToSpeak = "我对这件事毫无印象"
    ),
    Exercise(
        id = "u190_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无疑",
        targetPinyin = "wúyí",
        targetTranslation = "tidak diragukan lagi",
        correctAnswer = "tidak diragukan lagi",
        audioToSpeak = "无疑",
        pictureOptions = listOf(
            PictureOption("u190_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u190_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u190_s5_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u190_s5_p1_opt1_1", "tidak diragukan lagi", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u190_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫无",
        targetPinyin = "háowú",
        targetTranslation = "sama sekali tidak ada",
        correctAnswer = "sama sekali tidak ada",
        audioToSpeak = "毫无",
        pictureOptions = listOf(
            PictureOption("u190_s5_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u190_s5_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u190_s5_p1_opt2_1", "sama sekali tidak ada", "", R.drawable.art_edu_notebook, true),
            PictureOption("u190_s5_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u190_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无所谓",
        targetPinyin = "wúsuǒwèi",
        targetTranslation = "tidak masalah / masa bodoh",
        correctAnswer = "tidak masalah / masa bodoh",
        audioToSpeak = "无所谓",
        pictureOptions = listOf(
            PictureOption("u190_s5_p1_q3_pc1_opt2", "tidak masalah / masa bodoh", "", R.drawable.art_mod_wrong, true),
            PictureOption("u190_s5_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u190_s5_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u190_s5_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u190_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s5_p1_m3_1", "无疑", "wúyí", "tidak diragukan lagi"),
            MatchPairItem("u190_s5_p1_m3_2", "毫无", "háowú", "sama sekali tidak ada"),
            MatchPairItem("u190_s5_p1_m3_3", "无所谓", "wúsuǒwèi", "tidak masalah / masa bodoh")
        )
    ),

    Exercise(
        id = "u190_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak diragukan lagi",
        sentenceWithBlank = "无疑 (________)",
        targetHanzi = "无疑",
        targetPinyin = "wúyí",
        correctAnswer = "wuyi",
        keyboardKeys = listOf("w", "u", "y", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "无疑"
    ),

    Exercise(
        id = "u190_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama sekali tidak ada",
        sentenceWithBlank = "毫无 (________)",
        targetHanzi = "毫无",
        targetPinyin = "háowú",
        correctAnswer = "haowu",
        keyboardKeys = listOf("h", "a", "o", "w", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "毫无"
    ),

    Exercise(
        id = "u190_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 无疑 是 一 个 正确 的 决定",
        targetPinyin = "Zhè wúyí shì yí gè zhèngquè de juédìng",
        targetTranslation = "Ini tidak diragukan lagi adalah keputusan yang tepat.",
        correctAnswer = "Ini tidak diragukan lagi adalah keputusan yang tepat.",
        audioToSpeak = "这无疑是一个正确的决定",
        options = listOf(
            "Ini tidak diragukan lagi adalah keputusan yang tepat.",
            "Cara bicara dan sikapnya sangat luwes.",
            "Dia dengan hati-hati mengelap gitar kesayangannya.",
            "Saya langsung terpikat pada jaket ini dalam sekali lihat."
        )
    ),

    Exercise(
        id = "u190_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 对 这 件 事 毫无 印象",
        targetPinyin = "Wǒ duì zhè jiàn shì háowú yìnxiàng",
        targetTranslation = "Saya sama sekali tidak punya ingatan tentang hal ini.",
        correctAnswer = "Saya sama sekali tidak punya ingatan tentang hal ini.",
        illustrationRes = 0,
        audioToSpeak = "我对这件事毫无印象",
        options = listOf(
            "Saya sama sekali tidak punya ingatan tentang hal ini.",
            "Makan mie atau nasi buatku tidak masalah.",
            "Dia membagikan pengalamannya tanpa menahan sedikit pun.",
            "Kalau lelah tutuplah mata dan istirahat sebentar."
        )
    ),

    Exercise(
        id = "u190_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini tidak diragukan lagi adalah keputusan yang tepat.",
        targetHanzi = "这 无疑 是 一 个 正确 的 决定",
        targetPinyin = "Zhè wúyí shì yí gè zhèngquè de juédìng",
        wordChips = listOf("这:Zhè", "无疑:wúyí", "是:shì", "个:gè", "决定:juédìng", "一:yí", "的:de", "正确:zhèngquè"),
        correctAnswer = "这,无疑,是,一,个,正确,的,决定",
        illustrationRes = 0,
        audioToSpeak = "这无疑是一个正确的决定"
    ),

    Exercise(
        id = "u190_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sama sekali tidak punya ingatan tentang hal ini.",
        targetHanzi = "我 对 这 件 事 毫无 印象",
        targetPinyin = "Wǒ duì zhè jiàn shì háowú yìnxiàng",
        wordChips = listOf("对:duì", "毫无:háowú", "件:jiàn", "这:zhè", "事:shì", "印象:yìnxiàng", "我:Wǒ"),
        correctAnswer = "我,对,这,件,事,毫无,印象",
        audioToSpeak = "我对这件事毫无印象"
    )
)

val bab190Stage5Part2Exercises = listOf(
    Exercise(
        id = "u190_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "毫无",
        targetPinyin = "háowú",
        targetTranslation = "sama sekali tidak ada",
        correctAnswer = "sama sekali tidak ada",
        audioToSpeak = "毫无",
        pictureOptions = listOf(
            PictureOption("u190_s5_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u190_s5_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u190_s5_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u190_s5_p2_opt1_1", "sama sekali tidak ada", "", R.drawable.art_edu_school, true)
        )
    ),

    Exercise(
        id = "u190_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无所谓",
        targetPinyin = "wúsuǒwèi",
        targetTranslation = "tidak masalah / masa bodoh",
        correctAnswer = "tidak masalah / masa bodoh",
        audioToSpeak = "无所谓",
        pictureOptions = listOf(
            PictureOption("u190_s5_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u190_s5_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u190_s5_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u190_s5_p2_opt2_1", "tidak masalah / masa bodoh", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u190_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无疑",
        targetPinyin = "wúyí",
        targetTranslation = "tidak diragukan lagi",
        correctAnswer = "tidak diragukan lagi",
        audioToSpeak = "无疑",
        pictureOptions = listOf(
            PictureOption("u190_s5_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u190_s5_p2_q3_pc1_opt2", "tidak diragukan lagi", "", R.drawable.art_log_question, true),
            PictureOption("u190_s5_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u190_s5_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u190_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u190_s5_p2_m3_1", "无疑", "wúyí", "tidak diragukan lagi"),
            MatchPairItem("u190_s5_p2_m3_2", "毫无", "háowú", "sama sekali tidak ada"),
            MatchPairItem("u190_s5_p2_m3_3", "无所谓", "wúsuǒwèi", "tidak masalah / masa bodoh")
        )
    ),

    Exercise(
        id = "u190_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama sekali tidak ada",
        sentenceWithBlank = "毫无 (________)",
        targetHanzi = "毫无",
        targetPinyin = "háowú",
        correctAnswer = "haowu",
        keyboardKeys = listOf("h", "a", "o", "w", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "毫无"
    ),

    Exercise(
        id = "u190_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak masalah / masa bodoh",
        sentenceWithBlank = "无所谓 (________)",
        targetHanzi = "无所谓",
        targetPinyin = "wúsuǒwèi",
        correctAnswer = "wusuowei",
        keyboardKeys = listOf("w", "u", "s", "o", "e", "i", "a", "n", "g", "h", "t", "l"),
        audioToSpeak = "无所谓"
    ),

    Exercise(
        id = "u190_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 面条 还是 米饭 我 都 无所谓",
        targetPinyin = "Chī miàntiáo háishi mǐfàn wǒ dōu wúsuǒwèi",
        targetTranslation = "Makan mie atau nasi buatku tidak masalah.",
        correctAnswer = "Makan mie atau nasi buatku tidak masalah.",
        audioToSpeak = "吃面条还是米饭我都无所谓",
        options = listOf(
            "Makan mie atau nasi buatku tidak masalah.",
            "Dia dengan hati-hati mengelap gitar kesayangannya.",
            "Saya langsung terpikat pada jaket ini dalam sekali lihat.",
            "Sebentar lagi mau hujan, ayo cepat pulang."
        )
    ),

    Exercise(
        id = "u190_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 毫无 保留 地 分享 了 经验",
        targetPinyin = "Tā háowú bǎoliú de fēnxiǎng le jīngyàn",
        targetTranslation = "Dia membagikan pengalamannya tanpa menahan sedikit pun.",
        correctAnswer = "Dia membagikan pengalamannya tanpa menahan sedikit pun.",
        illustrationRes = 0,
        audioToSpeak = "他毫无保留地分享了经验",
        options = listOf(
            "Dia membagikan pengalamannya tanpa menahan sedikit pun.",
            "Makan mie atau nasi buatku tidak masalah.",
            "Kalau lelah tutuplah mata dan istirahat sebentar.",
            "Pergelangan kakinya bengkak setelah terkilir."
        )
    ),

    Exercise(
        id = "u190_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan mie atau nasi buatku tidak masalah.",
        targetHanzi = "吃 面条 还是 米饭 我 都 无所谓",
        targetPinyin = "Chī miàntiáo háishi mǐfàn wǒ dōu wúsuǒwèi",
        wordChips = listOf("面条:miàntiáo", "无所谓:wúsuǒwèi", "还是:háishi", "我:wǒ", "米饭:mǐfàn", "吃:Chī", "都:dōu"),
        correctAnswer = "吃,面条,还是,米饭,我,都,无所谓",
        illustrationRes = 0,
        audioToSpeak = "吃面条还是米饭我都无所谓"
    ),

    Exercise(
        id = "u190_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membagikan pengalamannya tanpa menahan sedikit pun.",
        targetHanzi = "他 毫无 保留 地 分享 了 经验",
        targetPinyin = "Tā háowú bǎoliú de fēnxiǎng le jīngyàn",
        wordChips = listOf("分享:fēnxiǎng", "保留:bǎoliú", "地:de", "毫无:háowú", "经验:jīngyàn", "他:Tā", "了:le"),
        correctAnswer = "他,毫无,保留,地,分享,了,经验",
        audioToSpeak = "他毫无保留地分享了经验"
    )
)
