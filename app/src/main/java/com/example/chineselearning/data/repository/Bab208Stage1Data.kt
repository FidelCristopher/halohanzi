package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage1Part1Exercises = listOf(
    Exercise(
        id = "u208_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "勤洗手可以有效减少病毒传播",
        targetPinyin = "Qín xǐshǒu kěyǐ yǒuxiào jiǎnshǎo bìngdú chuánbō",
        targetTranslation = "Rajin mencuci tangan efektif mengurangi penyebaran virus.",
        dialogueSpeakerText = "生肉和熟食要分开切防止细菌交叉",
        dialogueSpeakerPinyin = "Shēng ròu hé shúshí yào fēnkāi qiē fángzhǐ xìjūn jiāochā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("病毒:bìngdú", "传播:chuánbō", "有效:yǒuxiào", "勤:Qín", "洗手:xǐshǒu", "可以:kěyǐ", "减少:jiǎnshǎo"),
        correctAnswer = "勤,洗手,可以,有效,减少,病毒,传播",
        audioToSpeak = "勤洗手可以有效减少病毒传播"
    ),
    Exercise(
        id = "u208_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "生肉和熟食要分开切防止细菌交叉",
        targetPinyin = "Shēng ròu hé shúshí yào fēnkāi qiē fángzhǐ xìjūn jiāochā",
        targetTranslation = "Daging mentah dan makanan matang harus dipotong terpisah cegah bakteri.",
        dialogueSpeakerText = "勤洗手可以有效减少病毒传播",
        dialogueSpeakerPinyin = "Qín xǐshǒu kěyǐ yǒuxiào jiǎnshǎo bìngdú chuánbō",
        dialogueBlankIsFirst = false,
        wordChips = listOf("肉:ròu", "分开:fēnkāi", "交叉:jiāochā", "和:hé", "防止:fángzhǐ", "要:yào", "生:Shēng", "细菌:xìjūn", "切:qiē", "熟食:shúshí"),
        correctAnswer = "生,肉,和,熟食,要,分开,切,防止,细菌,交叉",
        audioToSpeak = "生肉和熟食要分开切防止细菌交叉"
    ),
    Exercise(
        id = "u208_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "勤洗手可以有效减少病毒传播",
        targetPinyin = "Qín xǐshǒu kěyǐ yǒuxiào jiǎnshǎo bìngdú chuánbō",
        targetTranslation = "Rajin mencuci tangan efektif mengurangi penyebaran virus.",
        sentenceWithBlank = "____ 洗手 可以 有效 减少 病毒 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("勤:Qín", "传播:chuánbō", "病毒:bìngdú", "有效:yǒuxiào"),
        correctAnswer = "勤,传播",
        audioToSpeak = "勤洗手可以有效减少病毒传播"
    ),
    Exercise(
        id = "u208_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "生肉和熟食要分开切防止细菌交叉",
        targetPinyin = "Shēng ròu hé shúshí yào fēnkāi qiē fángzhǐ xìjūn jiāochā",
        targetTranslation = "Daging mentah dan makanan matang harus dipotong terpisah cegah bakteri.",
        sentenceWithBlank = "____ 肉 和 熟食 要 分开 切 防止 细菌 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("生:Shēng", "交叉:jiāochā", "肉:ròu", "分开:fēnkāi"),
        correctAnswer = "生,交叉",
        audioToSpeak = "生肉和熟食要分开切防止细菌交叉"
    ),
    Exercise(
        id = "u208_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病毒",
        targetPinyin = "bìngdú",
        targetTranslation = "virus",
        correctAnswer = "virus",
        audioToSpeak = "病毒",
        pictureOptions = listOf(
            PictureOption("u208_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s1_p1_opt1_1", "virus", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u208_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细菌",
        targetPinyin = "xìjūn",
        targetTranslation = "bakteri",
        correctAnswer = "bakteri",
        audioToSpeak = "细菌",
        pictureOptions = listOf(
            PictureOption("u208_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u208_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u208_s1_p1_opt2_1", "bakteri", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u208_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感染",
        targetPinyin = "gǎnrǎn",
        targetTranslation = "terinfeksi / menulari",
        correctAnswer = "terinfeksi / menulari",
        audioToSpeak = "感染",
        pictureOptions = listOf(
            PictureOption("u208_s1_p1_q3_pc1_opt2", "terinfeksi / menulari", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s1_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u208_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u208_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u208_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s1_p1_m3_1", "病毒", "bìngdú", "virus"),
            MatchPairItem("u208_s1_p1_m3_2", "细菌", "xìjūn", "bakteri"),
            MatchPairItem("u208_s1_p1_m3_3", "感染", "gǎnrǎn", "terinfeksi / menulari")
        )
    ),

    Exercise(
        id = "u208_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "virus",
        sentenceWithBlank = "病毒 (________)",
        targetHanzi = "病毒",
        targetPinyin = "bìngdú",
        correctAnswer = "bingdu",
        keyboardKeys = listOf("b", "i", "n", "g", "d", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "病毒"
    ),

    Exercise(
        id = "u208_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakteri",
        sentenceWithBlank = "细菌 (________)",
        targetHanzi = "细菌",
        targetPinyin = "xìjūn",
        correctAnswer = "xijun",
        keyboardKeys = listOf("x", "i", "j", "u", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "细菌"
    ),

    Exercise(
        id = "u208_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "勤 洗手 可以 有效 减少 病毒 传播",
        targetPinyin = "Qín xǐshǒu kěyǐ yǒuxiào jiǎnshǎo bìngdú chuánbō",
        targetTranslation = "Rajin mencuci tangan efektif mengurangi penyebaran virus.",
        correctAnswer = "Rajin mencuci tangan efektif mengurangi penyebaran virus.",
        audioToSpeak = "勤洗手可以有效减少病毒传播",
        options = listOf(
            "Rajin mencuci tangan efektif mengurangi penyebaran virus.",
            "Memakai masker saat flu bisa mencegah menulari orang lain.",
            "Vaksinasi adalah cara efektif mencegah penyakit menular.",
            "Jika muncul gejala demam dan batuk harap segera ke dokter."
        )
    ),

    Exercise(
        id = "u208_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "生 肉 和 熟食 要 分开 切 防止 细菌 交叉",
        targetPinyin = "Shēng ròu hé shúshí yào fēnkāi qiē fángzhǐ xìjūn jiāochā",
        targetTranslation = "Daging mentah dan makanan matang harus dipotong terpisah cegah bakteri.",
        correctAnswer = "Daging mentah dan makanan matang harus dipotong terpisah cegah bakteri.",
        illustrationRes = 0,
        audioToSpeak = "生肉和熟食要分开切防止细菌交叉",
        options = listOf(
            "Daging mentah dan makanan matang harus dipotong terpisah cegah bakteri.",
            "Jika muncul gejala demam dan batuk harap segera ke dokter.",
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
            "Tenggorokan saya meradang sehingga agak sakit saat bicara."
        )
    ),

    Exercise(
        id = "u208_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rajin mencuci tangan efektif mengurangi penyebaran virus.",
        targetHanzi = "勤 洗手 可以 有效 减少 病毒 传播",
        targetPinyin = "Qín xǐshǒu kěyǐ yǒuxiào jiǎnshǎo bìngdú chuánbō",
        wordChips = listOf("病毒:bìngdú", "传播:chuánbō", "有效:yǒuxiào", "勤:Qín", "洗手:xǐshǒu", "可以:kěyǐ", "减少:jiǎnshǎo"),
        correctAnswer = "勤,洗手,可以,有效,减少,病毒,传播",
        illustrationRes = 0,
        audioToSpeak = "勤洗手可以有效减少病毒传播"
    ),

    Exercise(
        id = "u208_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daging mentah dan makanan matang harus dipotong terpisah cegah bakteri.",
        targetHanzi = "生 肉 和 熟食 要 分开 切 防止 细菌 交叉",
        targetPinyin = "Shēng ròu hé shúshí yào fēnkāi qiē fángzhǐ xìjūn jiāochā",
        wordChips = listOf("肉:ròu", "分开:fēnkāi", "交叉:jiāochā", "和:hé", "防止:fángzhǐ", "要:yào", "生:Shēng", "细菌:xìjūn", "切:qiē", "熟食:shúshí"),
        correctAnswer = "生,肉,和,熟食,要,分开,切,防止,细菌,交叉",
        audioToSpeak = "生肉和熟食要分开切防止细菌交叉"
    )
)

val bab208Stage1Part2Exercises = listOf(
    Exercise(
        id = "u208_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "细菌",
        targetPinyin = "xìjūn",
        targetTranslation = "bakteri",
        correctAnswer = "bakteri",
        audioToSpeak = "细菌",
        pictureOptions = listOf(
            PictureOption("u208_s1_p2_opt1_1", "bakteri", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u208_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u208_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u208_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感染",
        targetPinyin = "gǎnrǎn",
        targetTranslation = "terinfeksi / menulari",
        correctAnswer = "terinfeksi / menulari",
        audioToSpeak = "感染",
        pictureOptions = listOf(
            PictureOption("u208_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u208_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u208_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u208_s1_p2_opt2_1", "terinfeksi / menulari", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u208_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病毒",
        targetPinyin = "bìngdú",
        targetTranslation = "virus",
        correctAnswer = "virus",
        audioToSpeak = "病毒",
        pictureOptions = listOf(
            PictureOption("u208_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u208_s1_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u208_s1_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u208_s1_p2_q3_pc1_opt4", "virus", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u208_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s1_p2_m3_1", "病毒", "bìngdú", "virus"),
            MatchPairItem("u208_s1_p2_m3_2", "细菌", "xìjūn", "bakteri"),
            MatchPairItem("u208_s1_p2_m3_3", "感染", "gǎnrǎn", "terinfeksi / menulari")
        )
    ),

    Exercise(
        id = "u208_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakteri",
        sentenceWithBlank = "细菌 (________)",
        targetHanzi = "细菌",
        targetPinyin = "xìjūn",
        correctAnswer = "xijun",
        keyboardKeys = listOf("x", "i", "j", "u", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "细菌"
    ),

    Exercise(
        id = "u208_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terinfeksi / menulari",
        sentenceWithBlank = "感染 (________)",
        targetHanzi = "感染",
        targetPinyin = "gǎnrǎn",
        correctAnswer = "ganran",
        keyboardKeys = listOf("g", "a", "n", "r", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "感染"
    ),

    Exercise(
        id = "u208_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "伤口 要 及时 消毒 避免 细菌 感染",
        targetPinyin = "Shāngkǒu yào jíshí xiāodú bìmiǎn xìjūn gǎnrǎn",
        targetTranslation = "Luka harus segera didisinfeksi untuk mencegah infeksi bakteri.",
        correctAnswer = "Luka harus segera didisinfeksi untuk mencegah infeksi bakteri.",
        audioToSpeak = "伤口要及时消毒避免细菌感染",
        options = listOf(
            "Luka harus segera didisinfeksi untuk mencegah infeksi bakteri.",
            "Vaksinasi adalah cara efektif mencegah penyakit menular.",
            "Jika muncul gejala demam dan batuk harap segera ke dokter.",
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang."
        )
    ),

    Exercise(
        id = "u208_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 乐观 的 笑容 感染 了 身边 的 每 个 人",
        targetPinyin = "Tā lèguān de xiàoróng gǎnrǎn le shēnbiān de měi gè rén",
        targetTranslation = "Senyum optimisnya menularkan semangat ke semua orang di sekitarnya.",
        correctAnswer = "Senyum optimisnya menularkan semangat ke semua orang di sekitarnya.",
        illustrationRes = 0,
        audioToSpeak = "她乐观的笑容感染了身边的每个人",
        options = listOf(
            "Senyum optimisnya menularkan semangat ke semua orang di sekitarnya.",
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
            "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
            "Minum obat antiradang tepat waktu peradangan cepat mereda."
        )
    ),

    Exercise(
        id = "u208_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Luka harus segera didisinfeksi untuk mencegah infeksi bakteri.",
        targetHanzi = "伤口 要 及时 消毒 避免 细菌 感染",
        targetPinyin = "Shāngkǒu yào jíshí xiāodú bìmiǎn xìjūn gǎnrǎn",
        wordChips = listOf("避免:bìmiǎn", "及时:jíshí", "要:yào", "伤口:Shāngkǒu", "细菌:xìjūn", "消毒:xiāodú", "感染:gǎnrǎn"),
        correctAnswer = "伤口,要,及时,消毒,避免,细菌,感染",
        illustrationRes = 0,
        audioToSpeak = "伤口要及时消毒避免细菌感染"
    ),

    Exercise(
        id = "u208_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senyum optimisnya menularkan semangat ke semua orang di sekitarnya.",
        targetHanzi = "她 乐观 的 笑容 感染 了 身边 的 每 个 人",
        targetPinyin = "Tā lèguān de xiàoróng gǎnrǎn le shēnbiān de měi gè rén",
        wordChips = listOf("乐观:lèguān", "她:Tā", "身边:shēnbiān", "笑容:xiàoróng", "的:de", "每:měi", "的:de", "感染:gǎnrǎn", "人:rén", "个:gè", "了:le"),
        correctAnswer = "她,乐观,的,笑容,感染,了,身边,的,每,个,人",
        audioToSpeak = "她乐观的笑容感染了身边的每个人"
    )
)
