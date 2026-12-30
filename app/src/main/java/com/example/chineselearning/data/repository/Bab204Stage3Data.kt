package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage3Part1Exercises = listOf(
    Exercise(
        id = "u204_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "写作文要正确使用标点符号",
        targetPinyin = "Xiě zuòwén yào zhèngquè shǐyòng biāodiǎn fúhào",
        targetTranslation = "Menulis karangan harus menggunakan tanda baca dengan benar.",
        dialogueSpeakerText = "她获得了优秀教师的光荣称号",
        dialogueSpeakerPinyin = "Tā huòdé le yōuxiù jiàoshī de guāngróng chēnghào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正确:zhèngquè", "作文:zuòwén", "符号:fúhào", "标点:biāodiǎn", "写:Xiě", "要:yào", "使用:shǐyòng"),
        correctAnswer = "写,作文,要,正确,使用,标点,符号",
        audioToSpeak = "写作文要正确使用标点符号"
    ),
    Exercise(
        id = "u204_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她获得了优秀教师的光荣称号",
        targetPinyin = "Tā huòdé le yōuxiù jiàoshī de guāngróng chēnghào",
        targetTranslation = "Dia meraih gelar kehormatan guru teladan.",
        dialogueSpeakerText = "写作文要正确使用标点符号",
        dialogueSpeakerPinyin = "Xiě zuòwén yào zhèngquè shǐyòng biāodiǎn fúhào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("称号:chēnghào", "优秀:yōuxiù", "教师:jiàoshī", "她:Tā", "获得:huòdé", "的:de", "光荣:guāngróng", "了:le"),
        correctAnswer = "她,获得,了,优秀,教师,的,光荣,称号",
        audioToSpeak = "她获得了优秀教师的光荣称号"
    ),
    Exercise(
        id = "u204_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "写作文要正确使用标点符号",
        targetPinyin = "Xiě zuòwén yào zhèngquè shǐyòng biāodiǎn fúhào",
        targetTranslation = "Menulis karangan harus menggunakan tanda baca dengan benar.",
        sentenceWithBlank = "____ 作文 要 正确 使用 标点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("写:Xiě", "符号:fúhào", "正确:zhèngquè", "作文:zuòwén"),
        correctAnswer = "写,符号",
        audioToSpeak = "写作文要正确使用标点符号"
    ),
    Exercise(
        id = "u204_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她获得了优秀教师的光荣称号",
        targetPinyin = "Tā huòdé le yōuxiù jiàoshī de guāngróng chēnghào",
        targetTranslation = "Dia meraih gelar kehormatan guru teladan.",
        sentenceWithBlank = "____ 获得 了 优秀 教师 的 光荣 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "称号:chēnghào", "优秀:yōuxiù", "教师:jiàoshī"),
        correctAnswer = "她,称号",
        audioToSpeak = "她获得了优秀教师的光荣称号"
    ),
    Exercise(
        id = "u204_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "符号",
        targetPinyin = "fúhào",
        targetTranslation = "simbol / tanda",
        correctAnswer = "simbol / tanda",
        audioToSpeak = "符号",
        pictureOptions = listOf(
            PictureOption("u204_s3_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u204_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u204_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u204_s3_p1_opt1_1", "simbol / tanda", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u204_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称号",
        targetPinyin = "chēnghào",
        targetTranslation = "gelar / julukan",
        correctAnswer = "gelar / julukan",
        audioToSpeak = "称号",
        pictureOptions = listOf(
            PictureOption("u204_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u204_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u204_s3_p1_opt2_1", "gelar / julukan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u204_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u204_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口号",
        targetPinyin = "kǒuhào",
        targetTranslation = "slogan / yel-yel",
        correctAnswer = "slogan / yel-yel",
        audioToSpeak = "口号",
        pictureOptions = listOf(
            PictureOption("u204_s3_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u204_s3_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u204_s3_p1_q3_pc1_opt2", "slogan / yel-yel", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u204_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s3_p1_m3_1", "符号", "fúhào", "simbol / tanda"),
            MatchPairItem("u204_s3_p1_m3_2", "称号", "chēnghào", "gelar / julukan"),
            MatchPairItem("u204_s3_p1_m3_3", "口号", "kǒuhào", "slogan / yel-yel")
        )
    ),

    Exercise(
        id = "u204_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "simbol / tanda",
        sentenceWithBlank = "符号 (________)",
        targetHanzi = "符号",
        targetPinyin = "fúhào",
        correctAnswer = "fuhao",
        keyboardKeys = listOf("f", "u", "h", "a", "o", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "符号"
    ),

    Exercise(
        id = "u204_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelar / julukan",
        sentenceWithBlank = "称号 (________)",
        targetHanzi = "称号",
        targetPinyin = "chēnghào",
        correctAnswer = "chenghao",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "o", "i", "u", "s", "t", "l"),
        audioToSpeak = "称号"
    ),

    Exercise(
        id = "u204_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 作文 要 正确 使用 标点 符号",
        targetPinyin = "Xiě zuòwén yào zhèngquè shǐyòng biāodiǎn fúhào",
        targetTranslation = "Menulis karangan harus menggunakan tanda baca dengan benar.",
        correctAnswer = "Menulis karangan harus menggunakan tanda baca dengan benar.",
        audioToSpeak = "写作文要正确使用标点符号",
        options = listOf(
            "Menulis karangan harus menggunakan tanda baca dengan benar.",
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
            "Dia meraih gelar kehormatan guru teladan.",
            "Di pekan olahraga semua orang meneriakkan slogan lantang."
        )
    ),

    Exercise(
        id = "u204_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 获得 了 优秀 教师 的 光荣 称号",
        targetPinyin = "Tā huòdé le yōuxiù jiàoshī de guāngróng chēnghào",
        targetTranslation = "Dia meraih gelar kehormatan guru teladan.",
        correctAnswer = "Dia meraih gelar kehormatan guru teladan.",
        illustrationRes = 0,
        audioToSpeak = "她获得了优秀教师的光荣称号",
        options = listOf(
            "Dia meraih gelar kehormatan guru teladan.",
            "Irama lagu ini sangat ceria dan ringan.",
            "Alur cerita film misteri ini sangat menegangkan.",
            "Dalam Mandarin setiap aksara Han biasanya satu suku kata."
        )
    ),

    Exercise(
        id = "u204_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menulis karangan harus menggunakan tanda baca dengan benar.",
        targetHanzi = "写 作文 要 正确 使用 标点 符号",
        targetPinyin = "Xiě zuòwén yào zhèngquè shǐyòng biāodiǎn fúhào",
        wordChips = listOf("正确:zhèngquè", "作文:zuòwén", "符号:fúhào", "标点:biāodiǎn", "写:Xiě", "要:yào", "使用:shǐyòng"),
        correctAnswer = "写,作文,要,正确,使用,标点,符号",
        illustrationRes = 0,
        audioToSpeak = "写作文要正确使用标点符号"
    ),

    Exercise(
        id = "u204_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meraih gelar kehormatan guru teladan.",
        targetHanzi = "她 获得 了 优秀 教师 的 光荣 称号",
        targetPinyin = "Tā huòdé le yōuxiù jiàoshī de guāngróng chēnghào",
        wordChips = listOf("称号:chēnghào", "优秀:yōuxiù", "教师:jiàoshī", "她:Tā", "获得:huòdé", "的:de", "光荣:guāngróng", "了:le"),
        correctAnswer = "她,获得,了,优秀,教师,的,光荣,称号",
        audioToSpeak = "她获得了优秀教师的光荣称号"
    )
)

val bab204Stage3Part2Exercises = listOf(
    Exercise(
        id = "u204_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "称号",
        targetPinyin = "chēnghào",
        targetTranslation = "gelar / julukan",
        correctAnswer = "gelar / julukan",
        audioToSpeak = "称号",
        pictureOptions = listOf(
            PictureOption("u204_s3_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u204_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u204_s3_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u204_s3_p2_opt1_1", "gelar / julukan", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u204_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口号",
        targetPinyin = "kǒuhào",
        targetTranslation = "slogan / yel-yel",
        correctAnswer = "slogan / yel-yel",
        audioToSpeak = "口号",
        pictureOptions = listOf(
            PictureOption("u204_s3_p2_opt2_1", "slogan / yel-yel", "", R.drawable.art_body_mouth, true),
            PictureOption("u204_s3_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s3_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u204_s3_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u204_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "符号",
        targetPinyin = "fúhào",
        targetTranslation = "simbol / tanda",
        correctAnswer = "simbol / tanda",
        audioToSpeak = "符号",
        pictureOptions = listOf(
            PictureOption("u204_s3_p2_q3_pc1_opt1", "simbol / tanda", "", R.drawable.art_edu_classroom, true),
            PictureOption("u204_s3_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u204_s3_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u204_s3_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u204_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s3_p2_m3_1", "符号", "fúhào", "simbol / tanda"),
            MatchPairItem("u204_s3_p2_m3_2", "称号", "chēnghào", "gelar / julukan"),
            MatchPairItem("u204_s3_p2_m3_3", "口号", "kǒuhào", "slogan / yel-yel")
        )
    ),

    Exercise(
        id = "u204_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelar / julukan",
        sentenceWithBlank = "称号 (________)",
        targetHanzi = "称号",
        targetPinyin = "chēnghào",
        correctAnswer = "chenghao",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "a", "o", "i", "u", "s", "t", "l"),
        audioToSpeak = "称号"
    ),

    Exercise(
        id = "u204_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "slogan / yel-yel",
        sentenceWithBlank = "口号 (________)",
        targetHanzi = "口号",
        targetPinyin = "kǒuhào",
        correctAnswer = "kouhao",
        keyboardKeys = listOf("k", "o", "u", "h", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "口号"
    ),

    Exercise(
        id = "u204_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动会 上 大家 喊 着 响亮 的 口号",
        targetPinyin = "Yùndònghuì shàng dàjiā hǎn zhe xiǎngliàng de kǒuhào",
        targetTranslation = "Di pekan olahraga semua orang meneriakkan slogan lantang.",
        correctAnswer = "Di pekan olahraga semua orang meneriakkan slogan lantang.",
        audioToSpeak = "运动会上大家喊着响亮的口号",
        options = listOf(
            "Di pekan olahraga semua orang meneriakkan slogan lantang.",
            "Menulis karangan harus menggunakan tanda baca dengan benar.",
            "Dia meraih gelar kehormatan guru teladan.",
            "Panda sudah menjadi simbol budaya pertukaran persahabatan."
        )
    ),

    Exercise(
        id = "u204_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "熊猫 已经 成为 友好 交流 的 文化 符号",
        targetPinyin = "Xióngmāo yǐjīng chéngwéi yǒuhǎo jiāoliú de wénhuà fúhào",
        targetTranslation = "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
        correctAnswer = "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
        illustrationRes = 0,
        audioToSpeak = "熊猫已经成为友好交流的文化符号",
        options = listOf(
            "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
            "Alur cerita film misteri ini sangat menegangkan.",
            "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
            "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri."
        )
    ),

    Exercise(
        id = "u204_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pekan olahraga semua orang meneriakkan slogan lantang.",
        targetHanzi = "运动会 上 大家 喊 着 响亮 的 口号",
        targetPinyin = "Yùndònghuì shàng dàjiā hǎn zhe xiǎngliàng de kǒuhào",
        wordChips = listOf("着:zhe", "喊:hǎn", "响亮:xiǎngliàng", "的:de", "大家:dàjiā", "口号:kǒuhào", "运动会:Yùndònghuì", "上:shàng"),
        correctAnswer = "运动会,上,大家,喊,着,响亮,的,口号",
        illustrationRes = 0,
        audioToSpeak = "运动会上大家喊着响亮的口号"
    ),

    Exercise(
        id = "u204_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
        targetHanzi = "熊猫 已经 成为 友好 交流 的 文化 符号",
        targetPinyin = "Xióngmāo yǐjīng chéngwéi yǒuhǎo jiāoliú de wénhuà fúhào",
        wordChips = listOf("的:de", "成为:chéngwéi", "熊猫:Xióngmāo", "已经:yǐjīng", "符号:fúhào", "文化:wénhuà", "交流:jiāoliú", "友好:yǒuhǎo"),
        correctAnswer = "熊猫,已经,成为,友好,交流,的,文化,符号",
        audioToSpeak = "熊猫已经成为友好交流的文化符号"
    )
)
