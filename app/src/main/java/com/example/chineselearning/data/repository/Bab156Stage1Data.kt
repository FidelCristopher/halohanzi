package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage1Part1Exercises = listOf(
    Exercise(
        id = "u156_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我写了简历。",
        targetPinyin = "Wǒ xiěle jiǎnlì.",
        targetTranslation = "Saya sudah menulis CV.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("简历。:jiǎnlì.", "我:Wǒ", "写了:xiěle"),
        correctAnswer = "我,写了,简历。",
        audioToSpeak = "我写了简历。"
    ),
    Exercise(
        id = "u156_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司聘请新老师。",
        targetPinyin = "Gōngsī pìnqǐng xīn lǎoshī.",
        targetTranslation = "Perusahaan merekrut guru baru.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("老师。:lǎoshī.", "聘请:pìnqǐng", "公司:Gōngsī", "新:xīn"),
        correctAnswer = "公司,聘请,新,老师。",
        audioToSpeak = "公司聘请新老师。"
    ),
    Exercise(
        id = "u156_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我写了简历。",
        targetPinyin = "Wǒ xiěle jiǎnlì.",
        targetTranslation = "Saya sudah menulis CV.",
        sentenceWithBlank = "____ 写了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "简历。:jiǎnlì.", "写了:xiěle", "老师。:lǎoshī."),
        correctAnswer = "我,简历。",
        audioToSpeak = "我写了简历。"
    ),
    Exercise(
        id = "u156_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司聘请新老师。",
        targetPinyin = "Gōngsī pìnqǐng xīn lǎoshī.",
        targetTranslation = "Perusahaan merekrut guru baru.",
        sentenceWithBlank = "____ 聘请 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "老师。:lǎoshī.", "聘请:pìnqǐng", "新:xīn"),
        correctAnswer = "公司,老师。",
        audioToSpeak = "公司聘请新老师。"
    ),
    Exercise(
        id = "u156_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简历",
        targetPinyin = "jiǎnlì",
        targetTranslation = "Daftar riwayat hidup / CV",
        correctAnswer = "Daftar riwayat hidup / CV",
        audioToSpeak = "简历",
        pictureOptions = listOf(
            PictureOption("u156_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s1_p1_opt1_1", "Daftar riwayat hidup / CV", "", R.drawable.art_calendar_clock, true),
            PictureOption("u156_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u156_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u156_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聘请",
        targetPinyin = "pìnqǐng",
        targetTranslation = "Merekrut / mempekerjakan",
        correctAnswer = "Merekrut / mempekerjakan",
        audioToSpeak = "聘请",
        pictureOptions = listOf(
            PictureOption("u156_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u156_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u156_s1_p1_opt2_1", "Merekrut / mempekerjakan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u156_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就业",
        targetPinyin = "jiùyè",
        targetTranslation = "Mendapat pekerjaan",
        correctAnswer = "Mendapat pekerjaan",
        audioToSpeak = "就业",
        pictureOptions = listOf(
            PictureOption("u156_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u156_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u156_s1_p1_q3_pc1_opt3", "Mendapat pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u156_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u156_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s1_p1_m3_1", "简历", "jiǎnlì", "Daftar riwayat hidup / CV"),
            MatchPairItem("u156_s1_p1_m3_2", "聘请", "pìnqǐng", "Merekrut / mempekerjakan"),
            MatchPairItem("u156_s1_p1_m3_3", "就业", "jiùyè", "Mendapat pekerjaan")
        )
    ),

    Exercise(
        id = "u156_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Daftar riwayat hidup / CV",
        sentenceWithBlank = "简历 (________)",
        targetHanzi = "简历",
        targetPinyin = "jiǎnlì",
        correctAnswer = "jianli",
        keyboardKeys = listOf("j", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "简历"
    ),

    Exercise(
        id = "u156_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merekrut / mempekerjakan",
        sentenceWithBlank = "聘请 (________)",
        targetHanzi = "聘请",
        targetPinyin = "pìnqǐng",
        correctAnswer = "pinqing",
        keyboardKeys = listOf("p", "i", "n", "q", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "聘请"
    ),

    Exercise(
        id = "u156_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 写了 简历。",
        targetPinyin = "Wǒ xiěle jiǎnlì.",
        targetTranslation = "Saya sudah menulis CV.",
        correctAnswer = "Saya sudah menulis CV.",
        audioToSpeak = "我写了简历。",
        options = listOf(
            "Saya sudah menulis CV.",
            "Dia memutuskan mengundurkan diri.",
            "Ayah pensiun tahun depan.",
            "Dia sudah keluar dari pekerjaannya bulan lalu."
        )
    ),

    Exercise(
        id = "u156_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 聘请 新 老师。",
        targetPinyin = "Gōngsī pìnqǐng xīn lǎoshī.",
        targetTranslation = "Perusahaan merekrut guru baru.",
        correctAnswer = "Perusahaan merekrut guru baru.",
        illustrationRes = 0,
        audioToSpeak = "公司聘请新老师。",
        options = listOf(
            "Perusahaan merekrut guru baru.",
            "Dia sudah keluar dari pekerjaannya bulan lalu.",
            "Kakek sangat senang setelah pensiun.",
            "Dia baru-baru ini kehilangan pekerjaan."
        )
    ),

    Exercise(
        id = "u156_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sudah menulis CV.",
        targetHanzi = "我 写了 简历。",
        targetPinyin = "Wǒ xiěle jiǎnlì.",
        wordChips = listOf("简历。:jiǎnlì.", "我:Wǒ", "写了:xiěle"),
        correctAnswer = "我,写了,简历。",
        illustrationRes = 0,
        audioToSpeak = "我写了简历。"
    ),

    Exercise(
        id = "u156_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan merekrut guru baru.",
        targetHanzi = "公司 聘请 新 老师。",
        targetPinyin = "Gōngsī pìnqǐng xīn lǎoshī.",
        wordChips = listOf("老师。:lǎoshī.", "聘请:pìnqǐng", "公司:Gōngsī", "新:xīn"),
        correctAnswer = "公司,聘请,新,老师。",
        audioToSpeak = "公司聘请新老师。"
    )
)

val bab156Stage1Part2Exercises = listOf(
    Exercise(
        id = "u156_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聘请",
        targetPinyin = "pìnqǐng",
        targetTranslation = "Merekrut / mempekerjakan",
        correctAnswer = "Merekrut / mempekerjakan",
        audioToSpeak = "聘请",
        pictureOptions = listOf(
            PictureOption("u156_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u156_s1_p2_opt1_1", "Merekrut / mempekerjakan", "", R.drawable.art_work_office, true),
            PictureOption("u156_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u156_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u156_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就业",
        targetPinyin = "jiùyè",
        targetTranslation = "Mendapat pekerjaan",
        correctAnswer = "Mendapat pekerjaan",
        audioToSpeak = "就业",
        pictureOptions = listOf(
            PictureOption("u156_s1_p2_opt2_1", "Mendapat pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u156_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u156_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u156_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u156_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "简历",
        targetPinyin = "jiǎnlì",
        targetTranslation = "Daftar riwayat hidup / CV",
        correctAnswer = "Daftar riwayat hidup / CV",
        audioToSpeak = "简历",
        pictureOptions = listOf(
            PictureOption("u156_s1_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u156_s1_p2_q3_pc1_opt1", "Daftar riwayat hidup / CV", "", R.drawable.art_calendar_clock, true),
            PictureOption("u156_s1_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u156_s1_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u156_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s1_p2_m3_1", "简历", "jiǎnlì", "Daftar riwayat hidup / CV"),
            MatchPairItem("u156_s1_p2_m3_2", "聘请", "pìnqǐng", "Merekrut / mempekerjakan"),
            MatchPairItem("u156_s1_p2_m3_3", "就业", "jiùyè", "Mendapat pekerjaan")
        )
    ),

    Exercise(
        id = "u156_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merekrut / mempekerjakan",
        sentenceWithBlank = "聘请 (________)",
        targetHanzi = "聘请",
        targetPinyin = "pìnqǐng",
        correctAnswer = "pinqing",
        keyboardKeys = listOf("p", "i", "n", "q", "g", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "聘请"
    ),

    Exercise(
        id = "u156_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendapat pekerjaan",
        sentenceWithBlank = "就业 (________)",
        targetHanzi = "就业",
        targetPinyin = "jiùyè",
        correctAnswer = "jiuye",
        keyboardKeys = listOf("j", "i", "u", "y", "e", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "就业"
    ),

    Exercise(
        id = "u156_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 快 就 就业 了。",
        targetPinyin = "Tā hěn kuài jiù jiùyè le.",
        targetTranslation = "Dia sangat cepat mendapat pekerjaan.",
        correctAnswer = "Dia sangat cepat mendapat pekerjaan.",
        audioToSpeak = "他很快就就业了。",
        options = listOf(
            "Dia sangat cepat mendapat pekerjaan.",
            "Ayah pensiun tahun depan.",
            "Dia sudah keluar dari pekerjaannya bulan lalu.",
            "Kakek sangat senang setelah pensiun."
        )
    ),

    Exercise(
        id = "u156_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 简历 给 我 看。",
        targetPinyin = "Qǐng bǎ jiǎnlì gěi wǒ kàn.",
        targetTranslation = "Tolong berikan CV-nya untuk saya lihat.",
        correctAnswer = "Tolong berikan CV-nya untuk saya lihat.",
        illustrationRes = 0,
        audioToSpeak = "请把简历给我看。",
        options = listOf(
            "Tolong berikan CV-nya untuk saya lihat.",
            "Kakek sangat senang setelah pensiun.",
            "Dia baru-baru ini kehilangan pekerjaan.",
            "Waktunya sudah cukup."
        )
    ),

    Exercise(
        id = "u156_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat cepat mendapat pekerjaan.",
        targetHanzi = "他 很 快 就 就业 了。",
        targetPinyin = "Tā hěn kuài jiù jiùyè le.",
        wordChips = listOf("他:Tā", "快:kuài", "就业:jiùyè", "就:jiù", "了。:le.", "很:hěn"),
        correctAnswer = "他,很,快,就,就业,了。",
        illustrationRes = 0,
        audioToSpeak = "他很快就就业了。"
    ),

    Exercise(
        id = "u156_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong berikan CV-nya untuk saya lihat.",
        targetHanzi = "请 把 简历 给 我 看。",
        targetPinyin = "Qǐng bǎ jiǎnlì gěi wǒ kàn.",
        wordChips = listOf("看。:kàn.", "给:gěi", "请:Qǐng", "简历:jiǎnlì", "我:wǒ", "把:bǎ"),
        correctAnswer = "请,把,简历,给,我,看。",
        audioToSpeak = "请把简历给我看。"
    )
)
