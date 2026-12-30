package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage2Part1Exercises = listOf(
    Exercise(
        id = "u156_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他决定辞职了。",
        targetPinyin = "Tā juédìng cízhí le.",
        targetTranslation = "Dia memutuskan mengundurkan diri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "辞职:cízhí", "了。:le.", "决定:juédìng"),
        correctAnswer = "他,决定,辞职,了。",
        audioToSpeak = "他决定辞职了。"
    ),
    Exercise(
        id = "u156_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸明年退休。",
        targetPinyin = "Bàba míngnián tuìxiū.",
        targetTranslation = "Ayah pensiun tahun depan.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("退休。:tuìxiū.", "明年:míngnián", "爸爸:Bàba"),
        correctAnswer = "爸爸,明年,退休。",
        audioToSpeak = "爸爸明年退休。"
    ),
    Exercise(
        id = "u156_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他决定辞职了。",
        targetPinyin = "Tā juédìng cízhí le.",
        targetTranslation = "Dia memutuskan mengundurkan diri.",
        sentenceWithBlank = "____ 决定 辞职 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "辞职:cízhí", "决定:juédìng"),
        correctAnswer = "他,了。",
        audioToSpeak = "他决定辞职了。"
    ),
    Exercise(
        id = "u156_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸明年退休。",
        targetPinyin = "Bàba míngnián tuìxiū.",
        targetTranslation = "Ayah pensiun tahun depan.",
        sentenceWithBlank = "____ 明年 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "退休。:tuìxiū.", "明年:míngnián", "他:Tā"),
        correctAnswer = "爸爸,退休。",
        audioToSpeak = "爸爸明年退休。"
    ),
    Exercise(
        id = "u156_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辞职",
        targetPinyin = "cízhí",
        targetTranslation = "Mengundurkan diri",
        correctAnswer = "Mengundurkan diri",
        audioToSpeak = "辞职",
        pictureOptions = listOf(
            PictureOption("u156_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u156_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u156_s2_p1_opt1_1", "Mengundurkan diri", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u156_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离职",
        targetPinyin = "lízhí",
        targetTranslation = "Meninggalkan pekerjaan",
        correctAnswer = "Meninggalkan pekerjaan",
        audioToSpeak = "离职",
        pictureOptions = listOf(
            PictureOption("u156_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u156_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u156_s2_p1_opt2_1", "Meninggalkan pekerjaan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u156_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退休",
        targetPinyin = "tuìxiū",
        targetTranslation = "Pensiun",
        correctAnswer = "Pensiun",
        audioToSpeak = "退休",
        pictureOptions = listOf(
            PictureOption("u156_s2_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u156_s2_p1_q3_pc1_opt2", "Pensiun", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u156_s2_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u156_s2_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u156_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s2_p1_m3_1", "辞职", "cízhí", "Mengundurkan diri"),
            MatchPairItem("u156_s2_p1_m3_2", "离职", "lízhí", "Meninggalkan pekerjaan"),
            MatchPairItem("u156_s2_p1_m3_3", "退休", "tuìxiū", "Pensiun")
        )
    ),

    Exercise(
        id = "u156_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengundurkan diri",
        sentenceWithBlank = "辞职 (________)",
        targetHanzi = "辞职",
        targetPinyin = "cízhí",
        correctAnswer = "cizhi",
        keyboardKeys = listOf("c", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "辞职"
    ),

    Exercise(
        id = "u156_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meninggalkan pekerjaan",
        sentenceWithBlank = "离职 (________)",
        targetHanzi = "离职",
        targetPinyin = "lízhí",
        correctAnswer = "lizhi",
        keyboardKeys = listOf("l", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "离职"
    ),

    Exercise(
        id = "u156_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 决定 辞职 了。",
        targetPinyin = "Tā juédìng cízhí le.",
        targetTranslation = "Dia memutuskan mengundurkan diri.",
        correctAnswer = "Dia memutuskan mengundurkan diri.",
        audioToSpeak = "他决定辞职了。",
        options = listOf(
            "Dia memutuskan mengundurkan diri.",
            "Dia sudah keluar dari pekerjaannya bulan lalu.",
            "Kakek sangat senang setelah pensiun.",
            "Dia baru-baru ini kehilangan pekerjaan."
        )
    ),

    Exercise(
        id = "u156_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 明年 退休。",
        targetPinyin = "Bàba míngnián tuìxiū.",
        targetTranslation = "Ayah pensiun tahun depan.",
        correctAnswer = "Ayah pensiun tahun depan.",
        illustrationRes = 0,
        audioToSpeak = "爸爸明年退休。",
        options = listOf(
            "Ayah pensiun tahun depan.",
            "Waktunya sudah cukup.",
            "Kita menghadapi banyak masalah baru.",
            "Apakah kamu punya cukup uang?"
        )
    ),

    Exercise(
        id = "u156_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memutuskan mengundurkan diri.",
        targetHanzi = "他 决定 辞职 了。",
        targetPinyin = "Tā juédìng cízhí le.",
        wordChips = listOf("他:Tā", "辞职:cízhí", "了。:le.", "决定:juédìng"),
        correctAnswer = "他,决定,辞职,了。",
        illustrationRes = 0,
        audioToSpeak = "他决定辞职了。"
    ),

    Exercise(
        id = "u156_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah pensiun tahun depan.",
        targetHanzi = "爸爸 明年 退休。",
        targetPinyin = "Bàba míngnián tuìxiū.",
        wordChips = listOf("退休。:tuìxiū.", "明年:míngnián", "爸爸:Bàba"),
        correctAnswer = "爸爸,明年,退休。",
        audioToSpeak = "爸爸明年退休。"
    )
)

val bab156Stage2Part2Exercises = listOf(
    Exercise(
        id = "u156_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "离职",
        targetPinyin = "lízhí",
        targetTranslation = "Meninggalkan pekerjaan",
        correctAnswer = "Meninggalkan pekerjaan",
        audioToSpeak = "离职",
        pictureOptions = listOf(
            PictureOption("u156_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u156_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u156_s2_p2_opt1_1", "Meninggalkan pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u156_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u156_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "退休",
        targetPinyin = "tuìxiū",
        targetTranslation = "Pensiun",
        correctAnswer = "Pensiun",
        audioToSpeak = "退休",
        pictureOptions = listOf(
            PictureOption("u156_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u156_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u156_s2_p2_opt2_1", "Pensiun", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u156_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u156_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "辞职",
        targetPinyin = "cízhí",
        targetTranslation = "Mengundurkan diri",
        correctAnswer = "Mengundurkan diri",
        audioToSpeak = "辞职",
        pictureOptions = listOf(
            PictureOption("u156_s2_p2_q3_pc1_opt3", "Mengundurkan diri", "", R.drawable.art_work_office, true),
            PictureOption("u156_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u156_s2_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u156_s2_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u156_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s2_p2_m3_1", "辞职", "cízhí", "Mengundurkan diri"),
            MatchPairItem("u156_s2_p2_m3_2", "离职", "lízhí", "Meninggalkan pekerjaan"),
            MatchPairItem("u156_s2_p2_m3_3", "退休", "tuìxiū", "Pensiun")
        )
    ),

    Exercise(
        id = "u156_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meninggalkan pekerjaan",
        sentenceWithBlank = "离职 (________)",
        targetHanzi = "离职",
        targetPinyin = "lízhí",
        correctAnswer = "lizhi",
        keyboardKeys = listOf("l", "i", "z", "h", "a", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "离职"
    ),

    Exercise(
        id = "u156_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pensiun",
        sentenceWithBlank = "退休 (________)",
        targetHanzi = "退休",
        targetPinyin = "tuìxiū",
        correctAnswer = "tuixiu",
        keyboardKeys = listOf("t", "u", "i", "x", "a", "e", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "退休"
    ),

    Exercise(
        id = "u156_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 上个月 已经 离职 了。",
        targetPinyin = "Tā shànggèyuè yǐjīng lízhí le.",
        targetTranslation = "Dia sudah keluar dari pekerjaannya bulan lalu.",
        correctAnswer = "Dia sudah keluar dari pekerjaannya bulan lalu.",
        audioToSpeak = "她上个月已经离职了。",
        options = listOf(
            "Dia sudah keluar dari pekerjaannya bulan lalu.",
            "Kakek sangat senang setelah pensiun.",
            "Dia baru-baru ini kehilangan pekerjaan.",
            "Waktunya sudah cukup."
        )
    ),

    Exercise(
        id = "u156_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 退休 后 很 开心。",
        targetPinyin = "Yéye tuìxiū hòu hěn kāixīn.",
        targetTranslation = "Kakek sangat senang setelah pensiun.",
        correctAnswer = "Kakek sangat senang setelah pensiun.",
        illustrationRes = 0,
        audioToSpeak = "爷爷退休后很开心。",
        options = listOf(
            "Kakek sangat senang setelah pensiun.",
            "Kita menghadapi banyak masalah baru.",
            "Apakah kamu punya cukup uang?",
            "Suhu udara sedang naik."
        )
    ),

    Exercise(
        id = "u156_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sudah keluar dari pekerjaannya bulan lalu.",
        targetHanzi = "她 上个月 已经 离职 了。",
        targetPinyin = "Tā shànggèyuè yǐjīng lízhí le.",
        wordChips = listOf("了。:le.", "她:Tā", "上个月:shànggèyuè", "离职:lízhí", "已经:yǐjīng"),
        correctAnswer = "她,上个月,已经,离职,了。",
        illustrationRes = 0,
        audioToSpeak = "她上个月已经离职了。"
    ),

    Exercise(
        id = "u156_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek sangat senang setelah pensiun.",
        targetHanzi = "爷爷 退休 后 很 开心。",
        targetPinyin = "Yéye tuìxiū hòu hěn kāixīn.",
        wordChips = listOf("退休:tuìxiū", "后:hòu", "爷爷:Yéye", "很:hěn", "开心。:kāixīn."),
        correctAnswer = "爷爷,退休,后,很,开心。",
        audioToSpeak = "爷爷退休后很开心。"
    )
)
