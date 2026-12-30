package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab225Stage6Part1Exercises = listOf(
    Exercise(
        id = "u225_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学习时把手机调成静音减少外界干扰",
        targetPinyin = "Xuéxí shí bǎ shǒujī tiáo chéng jìngyīn jiǎnshǎo wàijiè gānrǎo",
        targetTranslation = "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
        dialogueSpeakerText = "请把声音调小一点免得妨碍别人休息",
        dialogueSpeakerPinyin = "Qǐng bǎ shēngyīn tiáoxiǎo yìdiǎn miǎnde fáng’ài biérén xiūxi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("减少:jiǎnshǎo", "把:bǎ", "调:tiáo", "外界:wàijiè", "干扰:gānrǎo", "时:shí", "学习:Xuéxí", "成:chéng", "手机:shǒujī", "静音:jìngyīn"),
        correctAnswer = "学习,时,把,手机,调,成,静音,减少,外界,干扰",
        audioToSpeak = "学习时把手机调成静音减少外界干扰"
    ),
    Exercise(
        id = "u225_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把声音调小一点免得妨碍别人休息",
        targetPinyin = "Qǐng bǎ shēngyīn tiáoxiǎo yìdiǎn miǎnde fáng’ài biérén xiūxi",
        targetTranslation = "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
        dialogueSpeakerText = "学习时把手机调成静音减少外界干扰",
        dialogueSpeakerPinyin = "Xuéxí shí bǎ shǒujī tiáo chéng jìngyīn jiǎnshǎo wàijiè gānrǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("把:bǎ", "免得:miǎnde", "一点:yìdiǎn", "调小:tiáoxiǎo", "休息:xiūxi", "请:Qǐng", "别人:biérén", "声音:shēngyīn", "妨碍:fáng’ài"),
        correctAnswer = "请,把,声音,调小,一点,免得,妨碍,别人,休息",
        audioToSpeak = "请把声音调小一点免得妨碍别人休息"
    ),
    Exercise(
        id = "u225_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学习时把手机调成静音减少外界干扰",
        targetPinyin = "Xuéxí shí bǎ shǒujī tiáo chéng jìngyīn jiǎnshǎo wàijiè gānrǎo",
        targetTranslation = "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
        sentenceWithBlank = "____ 时 把 手机 调 成 静音 减少 外界 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学习:Xuéxí", "干扰:gānrǎo", "减少:jiǎnshǎo", "把:bǎ"),
        correctAnswer = "学习,干扰",
        audioToSpeak = "学习时把手机调成静音减少外界干扰"
    ),
    Exercise(
        id = "u225_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把声音调小一点免得妨碍别人休息",
        targetPinyin = "Qǐng bǎ shēngyīn tiáoxiǎo yìdiǎn miǎnde fáng’ài biérén xiūxi",
        targetTranslation = "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
        sentenceWithBlank = "____ 把 声音 调小 一点 免得 妨碍 别人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "休息:xiūxi", "把:bǎ", "免得:miǎnde"),
        correctAnswer = "请,休息",
        audioToSpeak = "请把声音调小一点免得妨碍别人休息"
    ),
    Exercise(
        id = "u225_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干扰",
        targetPinyin = "gānrǎo",
        targetTranslation = "mengganggu / interferensi",
        correctAnswer = "mengganggu / interferensi",
        audioToSpeak = "干扰",
        pictureOptions = listOf(
            PictureOption("u225_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u225_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u225_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u225_s6_p1_opt1_1", "mengganggu / interferensi", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u225_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妨碍",
        targetPinyin = "fáng’ài",
        targetTranslation = "menghalangi / mengganggu",
        correctAnswer = "menghalangi / mengganggu",
        audioToSpeak = "妨碍",
        pictureOptions = listOf(
            PictureOption("u225_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u225_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u225_s6_p1_opt2_1", "menghalangi / mengganggu", "", R.drawable.art_mod_wrong, true),
            PictureOption("u225_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u225_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撒",
        targetPinyin = "sǎ",
        targetTranslation = "menaburkan / menyebarkan",
        correctAnswer = "menaburkan / menyebarkan",
        audioToSpeak = "撒",
        pictureOptions = listOf(
            PictureOption("u225_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u225_s6_p1_q3_pc1_opt4", "menaburkan / menyebarkan", "", R.drawable.art_pos_out, true),
            PictureOption("u225_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u225_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s6_p1_m3_1", "干扰", "gānrǎo", "mengganggu / interferensi"),
            MatchPairItem("u225_s6_p1_m3_2", "妨碍", "fáng’ài", "menghalangi / mengganggu"),
            MatchPairItem("u225_s6_p1_m3_3", "撒", "sǎ", "menaburkan / menyebarkan")
        )
    ),

    Exercise(
        id = "u225_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganggu / interferensi",
        sentenceWithBlank = "干扰 (________)",
        targetHanzi = "干扰",
        targetPinyin = "gānrǎo",
        correctAnswer = "ganrao",
        keyboardKeys = listOf("g", "a", "n", "r", "o", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "干扰"
    ),

    Exercise(
        id = "u225_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghalangi / mengganggu",
        sentenceWithBlank = "妨碍 (________)",
        targetHanzi = "妨碍",
        targetPinyin = "fáng’ài",
        correctAnswer = "fangai",
        keyboardKeys = listOf("f", "a", "n", "g", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "妨碍"
    ),

    Exercise(
        id = "u225_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 时 把 手机 调 成 静音 减少 外界 干扰",
        targetPinyin = "Xuéxí shí bǎ shǒujī tiáo chéng jìngyīn jiǎnshǎo wàijiè gānrǎo",
        targetTranslation = "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
        correctAnswer = "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
        audioToSpeak = "学习时把手机调成静音减少外界干扰",
        options = listOf(
            "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
            "Malam musim panas kunang-kunang di rerumputan berkelip bercahaya.",
            "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
            "Hargailah setiap masa indah berkumpul bersama keluarga."
        )
    ),

    Exercise(
        id = "u225_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 声音 调小 一点 免得 妨碍 别人 休息",
        targetPinyin = "Qǐng bǎ shēngyīn tiáoxiǎo yìdiǎn miǎnde fáng’ài biérén xiūxi",
        targetTranslation = "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
        correctAnswer = "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
        illustrationRes = 0,
        audioToSpeak = "请把声音调小一点免得妨碍别人休息",
        options = listOf(
            "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
            "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
            "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.",
            "Dia fokus membaca sama sekali tidak terganggu suara sekitar."
        )
    ),

    Exercise(
        id = "u225_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat belajar setel ponsel ke senyap untuk mengurangi gangguan luar.",
        targetHanzi = "学习 时 把 手机 调 成 静音 减少 外界 干扰",
        targetPinyin = "Xuéxí shí bǎ shǒujī tiáo chéng jìngyīn jiǎnshǎo wàijiè gānrǎo",
        wordChips = listOf("减少:jiǎnshǎo", "把:bǎ", "调:tiáo", "外界:wàijiè", "干扰:gānrǎo", "时:shí", "学习:Xuéxí", "成:chéng", "手机:shǒujī", "静音:jìngyīn"),
        correctAnswer = "学习,时,把,手机,调,成,静音,减少,外界,干扰",
        illustrationRes = 0,
        audioToSpeak = "学习时把手机调成静音减少外界干扰"
    ),

    Exercise(
        id = "u225_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
        targetHanzi = "请 把 声音 调小 一点 免得 妨碍 别人 休息",
        targetPinyin = "Qǐng bǎ shēngyīn tiáoxiǎo yìdiǎn miǎnde fáng’ài biérén xiūxi",
        wordChips = listOf("把:bǎ", "免得:miǎnde", "一点:yìdiǎn", "调小:tiáoxiǎo", "休息:xiūxi", "请:Qǐng", "别人:biérén", "声音:shēngyīn", "妨碍:fáng’ài"),
        correctAnswer = "请,把,声音,调小,一点,免得,妨碍,别人,休息",
        audioToSpeak = "请把声音调小一点免得妨碍别人休息"
    )
)

val bab225Stage6Part2Exercises = listOf(
    Exercise(
        id = "u225_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妨碍",
        targetPinyin = "fáng’ài",
        targetTranslation = "menghalangi / mengganggu",
        correctAnswer = "menghalangi / mengganggu",
        audioToSpeak = "妨碍",
        pictureOptions = listOf(
            PictureOption("u225_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u225_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u225_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u225_s6_p2_opt1_1", "menghalangi / mengganggu", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u225_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撒",
        targetPinyin = "sǎ",
        targetTranslation = "menaburkan / menyebarkan",
        correctAnswer = "menaburkan / menyebarkan",
        audioToSpeak = "撒",
        pictureOptions = listOf(
            PictureOption("u225_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u225_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u225_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u225_s6_p2_opt2_1", "menaburkan / menyebarkan", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u225_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干扰",
        targetPinyin = "gānrǎo",
        targetTranslation = "mengganggu / interferensi",
        correctAnswer = "mengganggu / interferensi",
        audioToSpeak = "干扰",
        pictureOptions = listOf(
            PictureOption("u225_s6_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u225_s6_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u225_s6_p2_q3_pc1_opt2", "mengganggu / interferensi", "", R.drawable.art_mod_wrong, true),
            PictureOption("u225_s6_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u225_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u225_s6_p2_m3_1", "干扰", "gānrǎo", "mengganggu / interferensi"),
            MatchPairItem("u225_s6_p2_m3_2", "妨碍", "fáng’ài", "menghalangi / mengganggu"),
            MatchPairItem("u225_s6_p2_m3_3", "撒", "sǎ", "menaburkan / menyebarkan")
        )
    ),

    Exercise(
        id = "u225_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghalangi / mengganggu",
        sentenceWithBlank = "妨碍 (________)",
        targetHanzi = "妨碍",
        targetPinyin = "fáng’ài",
        correctAnswer = "fangai",
        keyboardKeys = listOf("f", "a", "n", "g", "i", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "妨碍"
    ),

    Exercise(
        id = "u225_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menaburkan / menyebarkan",
        sentenceWithBlank = "撒 (________)",
        targetHanzi = "撒",
        targetPinyin = "sǎ",
        correctAnswer = "sa",
        keyboardKeys = listOf("s", "a", "e", "i", "o", "u", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "撒"
    ),

    Exercise(
        id = "u225_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面条 出锅 后 撒 一 把 葱花 香味 扑鼻",
        targetPinyin = "Miàntiáo chūguō hòu sǎ yì bǎ cōnghuā xiāngwèi pūbí",
        targetTranslation = "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.",
        correctAnswer = "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.",
        audioToSpeak = "面条出锅后撒一把葱花香味扑鼻",
        options = listOf(
            "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.",
            "Waktu minum teh dan mengobrol dengan teman lama selalu berlalu cepat.",
            "Hargailah setiap masa indah berkumpul bersama keluarga.",
            "Seleramu memilih hadiah sangat bagus, semua orang menyukainya."
        )
    ),

    Exercise(
        id = "u225_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 专心 读书 完全 不 受 周围 声音 的 干扰",
        targetPinyin = "Tā zhuānxīn dúshū wánquán bú shòu zhōuwéi shēngyīn de gānrǎo",
        targetTranslation = "Dia fokus membaca sama sekali tidak terganggu suara sekitar.",
        correctAnswer = "Dia fokus membaca sama sekali tidak terganggu suara sekitar.",
        illustrationRes = 0,
        audioToSpeak = "他专心读书完全不受周围声音的干扰",
        options = listOf(
            "Dia fokus membaca sama sekali tidak terganggu suara sekitar.",
            "Tolong kecilkan suara agar tidak mengganggu orang lain istirahat.",
            "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.",
            "Musim semi pak tani sibuk menanam bibit padi di sawah."
        )
    ),

    Exercise(
        id = "u225_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mie matang taburkan segenggam daun bawang, aromanya harum sekali.",
        targetHanzi = "面条 出锅 后 撒 一 把 葱花 香味 扑鼻",
        targetPinyin = "Miàntiáo chūguō hòu sǎ yì bǎ cōnghuā xiāngwèi pūbí",
        wordChips = listOf("扑鼻:pūbí", "后:hòu", "香味:xiāngwèi", "撒:sǎ", "出锅:chūguō", "把:bǎ", "葱花:cōnghuā", "面条:Miàntiáo", "一:yì"),
        correctAnswer = "面条,出锅,后,撒,一,把,葱花,香味,扑鼻",
        illustrationRes = 0,
        audioToSpeak = "面条出锅后撒一把葱花香味扑鼻"
    ),

    Exercise(
        id = "u225_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia fokus membaca sama sekali tidak terganggu suara sekitar.",
        targetHanzi = "他 专心 读书 完全 不 受 周围 声音 的 干扰",
        targetPinyin = "Tā zhuānxīn dúshū wánquán bú shòu zhōuwéi shēngyīn de gānrǎo",
        wordChips = listOf("周围:zhōuwéi", "声音:shēngyīn", "受:shòu", "的:de", "完全:wánquán", "干扰:gānrǎo", "读书:dúshū", "专心:zhuānxīn", "不:bú", "他:Tā"),
        correctAnswer = "他,专心,读书,完全,不,受,周围,声音,的,干扰",
        audioToSpeak = "他专心读书完全不受周围声音的干扰"
    )
)
