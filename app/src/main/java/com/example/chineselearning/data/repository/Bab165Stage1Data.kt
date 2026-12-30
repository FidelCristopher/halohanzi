package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage1Part1Exercises = listOf(
    Exercise(
        id = "u165_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她担任我们班长。",
        targetPinyin = "Tā dānrèn wǒmen bānzhǎng.",
        targetTranslation = "Dia menjabat sebagai ketua kelas kami.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("担任:dānrèn", "班长。:bānzhǎng.", "她:Tā", "我们:wǒmen"),
        correctAnswer = "她,担任,我们,班长。",
        audioToSpeak = "她担任我们班长。"
    ),
    Exercise(
        id = "u165_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎大家积极参与。",
        targetPinyin = "Huānyíng dàjiā jījí cānyù.",
        targetTranslation = "Selamat datang semuanya untuk berpartisipasi aktif.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("积极:jījí", "参与。:cānyù.", "欢迎:Huānyíng", "大家:dàjiā"),
        correctAnswer = "欢迎,大家,积极,参与。",
        audioToSpeak = "欢迎大家积极参与。"
    ),
    Exercise(
        id = "u165_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她担任我们班长。",
        targetPinyin = "Tā dānrèn wǒmen bānzhǎng.",
        targetTranslation = "Dia menjabat sebagai ketua kelas kami.",
        sentenceWithBlank = "____ 担任 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "班长。:bānzhǎng.", "担任:dānrèn", "我们:wǒmen"),
        correctAnswer = "她,班长。",
        audioToSpeak = "她担任我们班长。"
    ),
    Exercise(
        id = "u165_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎大家积极参与。",
        targetPinyin = "Huānyíng dàjiā jījí cānyù.",
        targetTranslation = "Selamat datang semuanya untuk berpartisipasi aktif.",
        sentenceWithBlank = "____ 大家 积极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "参与。:cānyù.", "积极:jījí", "大家:dàjiā"),
        correctAnswer = "欢迎,参与。",
        audioToSpeak = "欢迎大家积极参与。"
    ),
    Exercise(
        id = "u165_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担任",
        targetPinyin = "dānrèn",
        targetTranslation = "Menjabat / bertugas",
        correctAnswer = "Menjabat / bertugas",
        audioToSpeak = "担任",
        pictureOptions = listOf(
            PictureOption("u165_s1_p1_opt1_1", "Menjabat / bertugas", "", R.drawable.art_edu_school, true),
            PictureOption("u165_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u165_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u165_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参与",
        targetPinyin = "cānyù",
        targetTranslation = "Berpartisipasi",
        correctAnswer = "Berpartisipasi",
        audioToSpeak = "参与",
        pictureOptions = listOf(
            PictureOption("u165_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u165_s1_p1_opt2_1", "Berpartisipasi", "", R.drawable.art_pos_in, true),
            PictureOption("u165_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u165_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u165_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业务",
        targetPinyin = "yèwù",
        targetTranslation = "Urusan bisnis / tugas",
        correctAnswer = "Urusan bisnis / tugas",
        audioToSpeak = "业务",
        pictureOptions = listOf(
            PictureOption("u165_s1_p1_q3_pc1_opt4", "Urusan bisnis / tugas", "", R.drawable.art_work_office, true),
            PictureOption("u165_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u165_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u165_s1_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u165_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s1_p1_m3_1", "担任", "dānrèn", "Menjabat / bertugas"),
            MatchPairItem("u165_s1_p1_m3_2", "参与", "cānyù", "Berpartisipasi"),
            MatchPairItem("u165_s1_p1_m3_3", "业务", "yèwù", "Urusan bisnis / tugas")
        )
    ),

    Exercise(
        id = "u165_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjabat / bertugas",
        sentenceWithBlank = "担任 (________)",
        targetHanzi = "担任",
        targetPinyin = "dānrèn",
        correctAnswer = "danren",
        keyboardKeys = listOf("d", "a", "n", "r", "e", "i", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "担任"
    ),

    Exercise(
        id = "u165_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpartisipasi",
        sentenceWithBlank = "参与 (________)",
        targetHanzi = "参与",
        targetPinyin = "cānyù",
        correctAnswer = "canyu",
        keyboardKeys = listOf("c", "a", "n", "y", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "参与"
    ),

    Exercise(
        id = "u165_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 担任 我们 班长。",
        targetPinyin = "Tā dānrèn wǒmen bānzhǎng.",
        targetTranslation = "Dia menjabat sebagai ketua kelas kami.",
        correctAnswer = "Dia menjabat sebagai ketua kelas kami.",
        audioToSpeak = "她担任我们班长。",
        options = listOf(
            "Dia menjabat sebagai ketua kelas kami.",
            "Saya akan memikul tanggung jawab.",
            "Ini adalah kewajiban saya.",
            "Sekarang beban belajar siswa sangat berat."
        )
    ),

    Exercise(
        id = "u165_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "欢迎 大家 积极 参与。",
        targetPinyin = "Huānyíng dàjiā jījí cānyù.",
        targetTranslation = "Selamat datang semuanya untuk berpartisipasi aktif.",
        correctAnswer = "Selamat datang semuanya untuk berpartisipasi aktif.",
        illustrationRes = 0,
        audioToSpeak = "欢迎大家积极参与。",
        options = listOf(
            "Selamat datang semuanya untuk berpartisipasi aktif.",
            "Sekarang beban belajar siswa sangat berat.",
            "Melindungi lingkungan adalah kewajiban setiap orang.",
            "Dia belajar dengan sangat tekun."
        )
    ),

    Exercise(
        id = "u165_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menjabat sebagai ketua kelas kami.",
        targetHanzi = "她 担任 我们 班长。",
        targetPinyin = "Tā dānrèn wǒmen bānzhǎng.",
        wordChips = listOf("担任:dānrèn", "班长。:bānzhǎng.", "她:Tā", "我们:wǒmen"),
        correctAnswer = "她,担任,我们,班长。",
        illustrationRes = 0,
        audioToSpeak = "她担任我们班长。"
    ),

    Exercise(
        id = "u165_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat datang semuanya untuk berpartisipasi aktif.",
        targetHanzi = "欢迎 大家 积极 参与。",
        targetPinyin = "Huānyíng dàjiā jījí cānyù.",
        wordChips = listOf("积极:jījí", "参与。:cānyù.", "欢迎:Huānyíng", "大家:dàjiā"),
        correctAnswer = "欢迎,大家,积极,参与。",
        audioToSpeak = "欢迎大家积极参与。"
    )
)

val bab165Stage1Part2Exercises = listOf(
    Exercise(
        id = "u165_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参与",
        targetPinyin = "cānyù",
        targetTranslation = "Berpartisipasi",
        correctAnswer = "Berpartisipasi",
        audioToSpeak = "参与",
        pictureOptions = listOf(
            PictureOption("u165_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u165_s1_p2_opt1_1", "Berpartisipasi", "", R.drawable.art_pos_in, true),
            PictureOption("u165_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u165_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u165_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业务",
        targetPinyin = "yèwù",
        targetTranslation = "Urusan bisnis / tugas",
        correctAnswer = "Urusan bisnis / tugas",
        audioToSpeak = "业务",
        pictureOptions = listOf(
            PictureOption("u165_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u165_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u165_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u165_s1_p2_opt2_1", "Urusan bisnis / tugas", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u165_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担任",
        targetPinyin = "dānrèn",
        targetTranslation = "Menjabat / bertugas",
        correctAnswer = "Menjabat / bertugas",
        audioToSpeak = "担任",
        pictureOptions = listOf(
            PictureOption("u165_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u165_s1_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u165_s1_p2_q3_pc1_opt4", "Menjabat / bertugas", "", R.drawable.art_edu_school, true),
            PictureOption("u165_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u165_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s1_p2_m3_1", "担任", "dānrèn", "Menjabat / bertugas"),
            MatchPairItem("u165_s1_p2_m3_2", "参与", "cānyù", "Berpartisipasi"),
            MatchPairItem("u165_s1_p2_m3_3", "业务", "yèwù", "Urusan bisnis / tugas")
        )
    ),

    Exercise(
        id = "u165_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpartisipasi",
        sentenceWithBlank = "参与 (________)",
        targetHanzi = "参与",
        targetPinyin = "cānyù",
        correctAnswer = "canyu",
        keyboardKeys = listOf("c", "a", "n", "y", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "参与"
    ),

    Exercise(
        id = "u165_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Urusan bisnis / tugas",
        sentenceWithBlank = "业务 (________)",
        targetHanzi = "业务",
        targetPinyin = "yèwù",
        correctAnswer = "yewu",
        keyboardKeys = listOf("y", "e", "w", "u", "a", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "业务"
    ),

    Exercise(
        id = "u165_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对 公司的 业务 很 熟悉。",
        targetPinyin = "Tā duì gōngsīde yèwù hěn shúxī.",
        targetTranslation = "Dia sangat paham dengan urusan bisnis perusahaan.",
        correctAnswer = "Dia sangat paham dengan urusan bisnis perusahaan.",
        audioToSpeak = "他对公司的业务很熟悉。",
        options = listOf(
            "Dia sangat paham dengan urusan bisnis perusahaan.",
            "Ini adalah kewajiban saya.",
            "Sekarang beban belajar siswa sangat berat.",
            "Melindungi lingkungan adalah kewajiban setiap orang."
        )
    ),

    Exercise(
        id = "u165_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "很 多 学生 参与了 这次 活动。",
        targetPinyin = "Hěn duō xuéshēng cānyùle zhècì huódòng.",
        targetTranslation = "Banyak siswa berpartisipasi dalam acara kali ini.",
        correctAnswer = "Banyak siswa berpartisipasi dalam acara kali ini.",
        illustrationRes = 0,
        audioToSpeak = "很多学生参与了这次活动。",
        options = listOf(
            "Banyak siswa berpartisipasi dalam acara kali ini.",
            "Melindungi lingkungan adalah kewajiban setiap orang.",
            "Dia belajar dengan sangat tekun.",
            "Saya sudah berusaha sebaik mungkin."
        )
    ),

    Exercise(
        id = "u165_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sangat paham dengan urusan bisnis perusahaan.",
        targetHanzi = "他 对 公司的 业务 很 熟悉。",
        targetPinyin = "Tā duì gōngsīde yèwù hěn shúxī.",
        wordChips = listOf("他:Tā", "业务:yèwù", "公司的:gōngsīde", "熟悉。:shúxī.", "对:duì", "很:hěn"),
        correctAnswer = "他,对,公司的,业务,很,熟悉。",
        illustrationRes = 0,
        audioToSpeak = "他对公司的业务很熟悉。"
    ),

    Exercise(
        id = "u165_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak siswa berpartisipasi dalam acara kali ini.",
        targetHanzi = "很 多 学生 参与了 这次 活动。",
        targetPinyin = "Hěn duō xuéshēng cānyùle zhècì huódòng.",
        wordChips = listOf("很:Hěn", "这次:zhècì", "多:duō", "学生:xuéshēng", "活动。:huódòng.", "参与了:cānyùle"),
        correctAnswer = "很,多,学生,参与了,这次,活动。",
        audioToSpeak = "很多学生参与了这次活动。"
    )
)
