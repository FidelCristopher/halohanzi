package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab208Stage2Part1Exercises = listOf(
    Exercise(
        id = "u208_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "感冒期间戴口罩可以避免传染给别人",
        targetPinyin = "Gǎnmào qījiān dài kǒuzhào kěyǐ bìmiǎn chuánrǎn gěi biérén",
        targetTranslation = "Memakai masker saat flu bisa mencegah menulari orang lain.",
        dialogueSpeakerText = "接种疫苗是预防传染病的有效手段",
        dialogueSpeakerPinyin = "Jiēzhòng yìmiáo shì yùfáng chuánrǎnbìng de yǒuxiào shǒuduàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("戴:dài", "给:gěi", "感冒:Gǎnmào", "别人:biérén", "传染:chuánrǎn", "避免:bìmiǎn", "期间:qījiān", "可以:kěyǐ", "口罩:kǒuzhào"),
        correctAnswer = "感冒,期间,戴,口罩,可以,避免,传染,给,别人",
        audioToSpeak = "感冒期间戴口罩可以避免传染给别人"
    ),
    Exercise(
        id = "u208_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "接种疫苗是预防传染病的有效手段",
        targetPinyin = "Jiēzhòng yìmiáo shì yùfáng chuánrǎnbìng de yǒuxiào shǒuduàn",
        targetTranslation = "Vaksinasi adalah cara efektif mencegah penyakit menular.",
        dialogueSpeakerText = "感冒期间戴口罩可以避免传染给别人",
        dialogueSpeakerPinyin = "Gǎnmào qījiān dài kǒuzhào kěyǐ bìmiǎn chuánrǎn gěi biérén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("接种:Jiēzhòng", "有效:yǒuxiào", "手段:shǒuduàn", "是:shì", "传染病:chuánrǎnbìng", "的:de", "预防:yùfáng", "疫苗:yìmiáo"),
        correctAnswer = "接种,疫苗,是,预防,传染病,的,有效,手段",
        audioToSpeak = "接种疫苗是预防传染病的有效手段"
    ),
    Exercise(
        id = "u208_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "感冒期间戴口罩可以避免传染给别人",
        targetPinyin = "Gǎnmào qījiān dài kǒuzhào kěyǐ bìmiǎn chuánrǎn gěi biérén",
        targetTranslation = "Memakai masker saat flu bisa mencegah menulari orang lain.",
        sentenceWithBlank = "____ 期间 戴 口罩 可以 避免 传染 给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("感冒:Gǎnmào", "别人:biérén", "戴:dài", "给:gěi"),
        correctAnswer = "感冒,别人",
        audioToSpeak = "感冒期间戴口罩可以避免传染给别人"
    ),
    Exercise(
        id = "u208_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "接种疫苗是预防传染病的有效手段",
        targetPinyin = "Jiēzhòng yìmiáo shì yùfáng chuánrǎnbìng de yǒuxiào shǒuduàn",
        targetTranslation = "Vaksinasi adalah cara efektif mencegah penyakit menular.",
        sentenceWithBlank = "____ 疫苗 是 预防 传染病 的 有效 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("接种:Jiēzhòng", "手段:shǒuduàn", "有效:yǒuxiào", "是:shì"),
        correctAnswer = "接种,手段",
        audioToSpeak = "接种疫苗是预防传染病的有效手段"
    ),
    Exercise(
        id = "u208_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传染",
        targetPinyin = "chuánrǎn",
        targetTranslation = "menular / menularkan",
        correctAnswer = "menular / menularkan",
        audioToSpeak = "传染",
        pictureOptions = listOf(
            PictureOption("u208_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u208_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u208_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u208_s2_p1_opt1_1", "menular / menularkan", "", R.drawable.art_med_headache, true)
        )
    ),

    Exercise(
        id = "u208_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传染病",
        targetPinyin = "chuánrǎnbìng",
        targetTranslation = "penyakit menular",
        correctAnswer = "penyakit menular",
        audioToSpeak = "传染病",
        pictureOptions = listOf(
            PictureOption("u208_s2_p1_opt2_1", "penyakit menular", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u208_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u208_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u208_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "症状",
        targetPinyin = "zhèngzhuàng",
        targetTranslation = "gejala penyakit",
        correctAnswer = "gejala penyakit",
        audioToSpeak = "症状",
        pictureOptions = listOf(
            PictureOption("u208_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u208_s2_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u208_s2_p1_q3_pc1_opt2", "gejala penyakit", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s2_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u208_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s2_p1_m3_1", "传染", "chuánrǎn", "menular / menularkan"),
            MatchPairItem("u208_s2_p1_m3_2", "传染病", "chuánrǎnbìng", "penyakit menular"),
            MatchPairItem("u208_s2_p1_m3_3", "症状", "zhèngzhuàng", "gejala penyakit")
        )
    ),

    Exercise(
        id = "u208_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menular / menularkan",
        sentenceWithBlank = "传染 (________)",
        targetHanzi = "传染",
        targetPinyin = "chuánrǎn",
        correctAnswer = "chuanran",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "r", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "传染"
    ),

    Exercise(
        id = "u208_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit menular",
        sentenceWithBlank = "传染病 (________)",
        targetHanzi = "传染病",
        targetPinyin = "chuánrǎnbìng",
        correctAnswer = "chuanranbing",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "r", "b", "i", "g", "e", "o", "s"),
        audioToSpeak = "传染病"
    ),

    Exercise(
        id = "u208_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "感冒 期间 戴 口罩 可以 避免 传染 给 别人",
        targetPinyin = "Gǎnmào qījiān dài kǒuzhào kěyǐ bìmiǎn chuánrǎn gěi biérén",
        targetTranslation = "Memakai masker saat flu bisa mencegah menulari orang lain.",
        correctAnswer = "Memakai masker saat flu bisa mencegah menulari orang lain.",
        audioToSpeak = "感冒期间戴口罩可以避免传染给别人",
        options = listOf(
            "Memakai masker saat flu bisa mencegah menulari orang lain.",
            "Jika muncul gejala demam dan batuk harap segera ke dokter.",
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
            "Tenggorokan saya meradang sehingga agak sakit saat bicara."
        )
    ),

    Exercise(
        id = "u208_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "接种 疫苗 是 预防 传染病 的 有效 手段",
        targetPinyin = "Jiēzhòng yìmiáo shì yùfáng chuánrǎnbìng de yǒuxiào shǒuduàn",
        targetTranslation = "Vaksinasi adalah cara efektif mencegah penyakit menular.",
        correctAnswer = "Vaksinasi adalah cara efektif mencegah penyakit menular.",
        illustrationRes = 0,
        audioToSpeak = "接种疫苗是预防传染病的有效手段",
        options = listOf(
            "Vaksinasi adalah cara efektif mencegah penyakit menular.",
            "Minum obat antiradang tepat waktu peradangan cepat mereda.",
            "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
            "Saat gusi meradang kurangi makan makanan pedas."
        )
    ),

    Exercise(
        id = "u208_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Memakai masker saat flu bisa mencegah menulari orang lain.",
        targetHanzi = "感冒 期间 戴 口罩 可以 避免 传染 给 别人",
        targetPinyin = "Gǎnmào qījiān dài kǒuzhào kěyǐ bìmiǎn chuánrǎn gěi biérén",
        wordChips = listOf("戴:dài", "给:gěi", "感冒:Gǎnmào", "别人:biérén", "传染:chuánrǎn", "避免:bìmiǎn", "期间:qījiān", "可以:kěyǐ", "口罩:kǒuzhào"),
        correctAnswer = "感冒,期间,戴,口罩,可以,避免,传染,给,别人",
        illustrationRes = 0,
        audioToSpeak = "感冒期间戴口罩可以避免传染给别人"
    ),

    Exercise(
        id = "u208_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Vaksinasi adalah cara efektif mencegah penyakit menular.",
        targetHanzi = "接种 疫苗 是 预防 传染病 的 有效 手段",
        targetPinyin = "Jiēzhòng yìmiáo shì yùfáng chuánrǎnbìng de yǒuxiào shǒuduàn",
        wordChips = listOf("接种:Jiēzhòng", "有效:yǒuxiào", "手段:shǒuduàn", "是:shì", "传染病:chuánrǎnbìng", "的:de", "预防:yùfáng", "疫苗:yìmiáo"),
        correctAnswer = "接种,疫苗,是,预防,传染病,的,有效,手段",
        audioToSpeak = "接种疫苗是预防传染病的有效手段"
    )
)

val bab208Stage2Part2Exercises = listOf(
    Exercise(
        id = "u208_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传染病",
        targetPinyin = "chuánrǎnbìng",
        targetTranslation = "penyakit menular",
        correctAnswer = "penyakit menular",
        audioToSpeak = "传染病",
        pictureOptions = listOf(
            PictureOption("u208_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u208_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u208_s2_p2_opt1_1", "penyakit menular", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u208_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "症状",
        targetPinyin = "zhèngzhuàng",
        targetTranslation = "gejala penyakit",
        correctAnswer = "gejala penyakit",
        audioToSpeak = "症状",
        pictureOptions = listOf(
            PictureOption("u208_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u208_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u208_s2_p2_opt2_1", "gejala penyakit", "", R.drawable.art_med_headache, true),
            PictureOption("u208_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u208_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传染",
        targetPinyin = "chuánrǎn",
        targetTranslation = "menular / menularkan",
        correctAnswer = "menular / menularkan",
        audioToSpeak = "传染",
        pictureOptions = listOf(
            PictureOption("u208_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u208_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u208_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u208_s2_p2_q3_pc1_opt1", "menular / menularkan", "", R.drawable.art_med_headache, true)
        )
    ),
    Exercise(
        id = "u208_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u208_s2_p2_m3_1", "传染", "chuánrǎn", "menular / menularkan"),
            MatchPairItem("u208_s2_p2_m3_2", "传染病", "chuánrǎnbìng", "penyakit menular"),
            MatchPairItem("u208_s2_p2_m3_3", "症状", "zhèngzhuàng", "gejala penyakit")
        )
    ),

    Exercise(
        id = "u208_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyakit menular",
        sentenceWithBlank = "传染病 (________)",
        targetHanzi = "传染病",
        targetPinyin = "chuánrǎnbìng",
        correctAnswer = "chuanranbing",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "r", "b", "i", "g", "e", "o", "s"),
        audioToSpeak = "传染病"
    ),

    Exercise(
        id = "u208_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gejala penyakit",
        sentenceWithBlank = "症状 (________)",
        targetHanzi = "症状",
        targetPinyin = "zhèngzhuàng",
        correctAnswer = "zhengzhuang",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "u", "a", "i", "o", "s", "t", "l"),
        audioToSpeak = "症状"
    ),

    Exercise(
        id = "u208_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 出现 发烧 咳嗽 等 症状 请 及时 就医",
        targetPinyin = "Rúguǒ chūxiàn fāshāo késou děng zhèngzhuàng qǐng jíshí jiùyī",
        targetTranslation = "Jika muncul gejala demam dan batuk harap segera ke dokter.",
        correctAnswer = "Jika muncul gejala demam dan batuk harap segera ke dokter.",
        audioToSpeak = "如果出现发烧咳嗽等症状请及时就医",
        options = listOf(
            "Jika muncul gejala demam dan batuk harap segera ke dokter.",
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
            "Tenggorokan saya meradang sehingga agak sakit saat bicara.",
            "Minum obat antiradang tepat waktu peradangan cepat mereda."
        )
    ),

    Exercise(
        id = "u208_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃 完 药 休息 了 一 晚 症状 减轻 了 很多",
        targetPinyin = "Chī wán yào xiūxi le yì wǎn zhèngzhuàng jiǎnqīng le hěnduō",
        targetTranslation = "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
        correctAnswer = "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
        illustrationRes = 0,
        audioToSpeak = "吃完药休息了一晚症状减轻了很多",
        options = listOf(
            "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
            "Lansia yang flunya berlarut harus waspada menjadi pneumonia.",
            "Saat gusi meradang kurangi makan makanan pedas.",
            "Jangan makan jamur yang tidak jelas asalnya agar tidak keracunan."
        )
    ),

    Exercise(
        id = "u208_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika muncul gejala demam dan batuk harap segera ke dokter.",
        targetHanzi = "如果 出现 发烧 咳嗽 等 症状 请 及时 就医",
        targetPinyin = "Rúguǒ chūxiàn fāshāo késou děng zhèngzhuàng qǐng jíshí jiùyī",
        wordChips = listOf("就医:jiùyī", "及时:jíshí", "咳嗽:késou", "等:děng", "发烧:fāshāo", "请:qǐng", "症状:zhèngzhuàng", "如果:Rúguǒ", "出现:chūxiàn"),
        correctAnswer = "如果,出现,发烧,咳嗽,等,症状,请,及时,就医",
        illustrationRes = 0,
        audioToSpeak = "如果出现发烧咳嗽等症状请及时就医"
    ),

    Exercise(
        id = "u208_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah minum obat dan istirahat semalam gejala jauh berkurang.",
        targetHanzi = "吃 完 药 休息 了 一 晚 症状 减轻 了 很多",
        targetPinyin = "Chī wán yào xiūxi le yì wǎn zhèngzhuàng jiǎnqīng le hěnduō",
        wordChips = listOf("完:wán", "减轻:jiǎnqīng", "症状:zhèngzhuàng", "晚:wǎn", "休息:xiūxi", "了:le", "很多:hěnduō", "了:le", "一:yì", "药:yào", "吃:Chī"),
        correctAnswer = "吃,完,药,休息,了,一,晚,症状,减轻,了,很多",
        audioToSpeak = "吃完药休息了一晚症状减轻了很多"
    )
)
