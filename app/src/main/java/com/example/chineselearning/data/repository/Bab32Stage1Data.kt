package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab32Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (矮 -> pendek)
    Exercise(
        id = "u32_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        targetTranslation = "pendek",
        correctAnswer = "pendek",
        audioToSpeak = "矮",
        pictureOptions = listOf(
            PictureOption("u32_s1_p1_opt1", "pendek", "", R.drawable.art_body_height, true),
            PictureOption("u32_s1_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakak laki-laki lebih pendek sedikit dari adik.)
    Exercise(
        id = "u32_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak laki-laki lebih pendek sedikit daripada adik.",
        targetHanzi = "哥哥 比 弟弟 矮 了 一点儿 。",
        targetPinyin = "Gēge bǐ dìdi ǎi le yìdiǎnr .",
        wordChips = listOf("哥哥:gēge", "比:bǐ", "弟弟:dìdi", "矮:ǎi", "了:le", "一点儿:yìdiǎnr", "。:.", "胖:pàng"),
        correctAnswer = "哥哥,比,弟弟,矮,了,一点儿,。",
        audioToSpeak = "哥哥比弟弟矮了一点儿。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pendek & Gemuk)
    Exercise(
        id = "u32_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p1_m1", "矮", "ǎi", "pendek / rendah"),
            MatchPairItem("u32_s1_p1_m2", "胖", "pàng", "gemuk"),
            MatchPairItem("u32_s1_p1_m3", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u32_s1_p1_m4", "弟弟", "dìdi", "adik laki-laki")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pendek -> ǎi)
    Exercise(
        id = "u32_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendek",
        sentenceWithBlank = "矮 (________)",
        targetHanzi = "矮",
        targetPinyin = "ǎi",
        correctAnswer = "ai",
        keyboardKeys = listOf("a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "矮"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir-akhir ini makan terlalu banyak, merasa diri sendiri bertambah gemuk.",
        targetHanzi = "最近 吃 得 太 多 ， 感觉 自己 变 胖 了 。",
        targetPinyin = "Zuìjìn chī de tài duō , gǎnjué zìjǐ biàn pàng le .",
        wordChips = listOf("最近:zuìjìn", "吃:chī", "得:de", "太:tài", "多:duō", "，:,", "感觉:gǎnjué", "自己:zìjǐ", "变:biàn", "胖:pàng", "了:le", "。:."),
        correctAnswer = "最近,吃,得,太,多,，,感觉,自己,变,胖,了,。",
        illustrationRes = 0,
        audioToSpeak = "最近吃得太多，感觉自己变胖了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 猫 吃 得 太 胖 了 。",
        targetPinyin = "Xiǎo māo chī de tài pàng le .",
        targetTranslation = "Kucing kecil itu makan terlalu gemuk.",
        correctAnswer = "Xiǎo māo chī de tài pàng le .\n小 猫 吃 得 太 胖 了 。",
        options = listOf(
            "Xiǎo māo chī de tài pàng le .\n小 猫 吃 得 太 胖 了 。",
            "Xiǎo gǒu pǎo de tài màn le .\n小 狗 跑 得 太 慢 了 。",
            "Xiǎo niǎo fēi de tài gāo le .\n小 鸟 飞 得 太 高 了 。"
        ),
        audioToSpeak = "小猫吃得太胖了。"
    ),

    // 7. Soal 7: Pilihan Gambar (胖 -> gemuk)
    Exercise(
        id = "u32_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        targetTranslation = "gemuk",
        correctAnswer = "gemuk",
        audioToSpeak = "胖",
        pictureOptions = listOf(
            PictureOption("u32_s1_p1_opt7_1", "gemuk", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u32_s1_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (gemuk -> pàng)
    Exercise(
        id = "u32_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gemuk",
        sentenceWithBlank = "胖 (________)",
        targetHanzi = "胖",
        targetPinyin = "pàng",
        correctAnswer = "pang",
        keyboardKeys = listOf("p", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "胖"
    ),

    // 9. Soal 9: Susun Kalimat (Pria itu bertubuh agak pendek dan gemuk.)
    Exercise(
        id = "u32_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pria itu bertubuh agak pendek dan gemuk.",
        targetHanzi = "那个 男人 长 得 又 矮 又 胖 。",
        targetPinyin = "Nàge nánrén zhǎng de yòu ǎi yòu pàng .",
        wordChips = listOf("那个:nàge", "男人:nánrén", "长:zhǎng", "得:de", "又:yòu", "矮:ǎi", "又:yòu", "胖:pàng", "。:.", "瘦:shòu"),
        correctAnswer = "那个,男人,长,得,又,矮,又,胖,。",
        audioToSpeak = "那个男人长得又矮又胖。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pendek & Gemuk)
    Exercise(
        id = "u32_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p1_m10_1", "矮", "ǎi", "pendek"),
            MatchPairItem("u32_s1_p1_m10_2", "胖", "pàng", "gemuk"),
            MatchPairItem("u32_s1_p1_m10_3", "变胖", "biàn pàng", "menjadi gemuk"),
            MatchPairItem("u32_s1_p1_m10_4", "感觉", "gǎnjué", "merasa")
        )
    )
)

val bab32Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (瘦 -> kurus)
    Exercise(
        id = "u32_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瘦",
        targetPinyin = "shòu",
        targetTranslation = "kurus",
        correctAnswer = "kurus",
        audioToSpeak = "瘦",
        pictureOptions = listOf(
            PictureOption("u32_s1_p2_opt1", "kurus", "", R.drawable.art_person_guru, true),
            PictureOption("u32_s1_p2_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s1_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia setelah sakit menjadi kurus banyak.)
    Exercise(
        id = "u32_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia setelah sakit badannya menjadi kurus banyak.",
        targetHanzi = "他 生病 之后 整 个 人 瘦 了 不少 。",
        targetPinyin = "Tā shēngbìng zhīhòu zhěng gè rén shòu le bùshǎo .",
        wordChips = listOf("他:tā", "生病:shēngbìng", "之后:zhīhòu", "整:zhěng", "个:gè", "人:rén", "瘦:shòu", "了:le", "不少:bùshǎo", "。:.", "胖:pàng"),
        correctAnswer = "他,生病,之后,整,个,人,瘦,了,不少,。",
        audioToSpeak = "他生病之后整个人瘦了不少。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kurus & Tinggi Badan)
    Exercise(
        id = "u32_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p2_m1", "瘦", "shòu", "kurus"),
            MatchPairItem("u32_s1_p2_m2", "身高", "shēngāo", "tinggi badan"),
            MatchPairItem("u32_s1_p2_m3", "生病", "shēngbìng", "jatuh sakit"),
            MatchPairItem("u32_s1_p2_m4", "不少", "bùshǎo", "tidak sedikit / banyak")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kurus -> shòu)
    Exercise(
        id = "u32_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurus",
        sentenceWithBlank = "瘦 (________)",
        targetHanzi = "瘦",
        targetPinyin = "shòu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "瘦"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tinggi badannya ada satu meter delapan puluh dua.",
        targetHanzi = "他 的 身高 有 一 米 八 二 。",
        targetPinyin = "Tā de shēngāo yǒu yì mǐ bā èr .",
        wordChips = listOf("他:tā", "的:de", "身高:shēngāo", "有:yǒu", "一:yì", "米:mǐ", "八:bā", "二:èr", "。:.", "瘦:shòu"),
        correctAnswer = "他,的,身高,有,一,米,八,二,。",
        illustrationRes = 0,
        audioToSpeak = "他的身高有一米八二。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 弟弟 的 身高 是 多少 ？",
        targetPinyin = "Nǐ dìdi de shēngāo shì duōshao ?",
        targetTranslation = "Berapa tinggi badan adik laki-lakimu?",
        correctAnswer = "Nǐ dìdi de shēngāo shì duōshao ?\n你 弟弟 的 身高 是 多少 ？",
        options = listOf(
            "Nǐ dìdi de shēngāo shì duōshao ?\n你 弟弟 的 身高 是 多少 ？",
            "Nǐ gēge de tǐzhòng shì duōshao ?\n你 哥哥 的 体重 是 多少 ？",
            "Nǐ péngyou de chéngjì shì duōshao ?\n你 朋友 的 成绩 是 多少 ？"
        ),
        audioToSpeak = "你弟弟的身高是多少？"
    ),

    // 7. Soal 7: Pilihan Gambar (身高 -> tinggi badan)
    Exercise(
        id = "u32_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身高",
        targetPinyin = "shēngāo",
        targetTranslation = "tinggi badan",
        correctAnswer = "tinggi badan",
        audioToSpeak = "身高",
        pictureOptions = listOf(
            PictureOption("u32_s1_p2_opt7_1", "tinggi badan", "", R.drawable.art_body_height, true),
            PictureOption("u32_s1_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s1_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tinggi badan -> shēngāo)
    Exercise(
        id = "u32_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggi badan",
        sentenceWithBlank = "身高 (________)",
        targetHanzi = "身高",
        targetPinyin = "shēngāo",
        correctAnswer = "shengao",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "o", "i", "u", "b", "d", "j"),
        audioToSpeak = "身高"
    ),

    // 9. Soal 9: Susun Kalimat (Dia akhir-akhir ini sibuk kerja, kurus banyak.)
    Exercise(
        id = "u32_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia akhir-akhir ini sibuk kerja, kurus cukup banyak.",
        targetHanzi = "他 最近 工作 很 忙 ， 瘦 了 很多 。",
        targetPinyin = "Tā zuìjìn gōngzuò hěn máng , shòu le hěnduō .",
        wordChips = listOf("他:tā", "最近:zuìjìn", "工作:gōngzuò", "很:hěn", "忙:máng", "，:,", "瘦:shòu", "了:le", "很多:hěnduō", "。:.", "胖:pàng"),
        correctAnswer = "他,最近,工作,很,忙,，,瘦,了,很多,。",
        audioToSpeak = "他最近工作很忙，瘦了很多。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kurus & Tinggi Badan)
    Exercise(
        id = "u32_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s1_p2_m10_1", "瘦", "shòu", "kurus"),
            MatchPairItem("u32_s1_p2_m10_2", "身高", "shēngāo", "tinggi badan"),
            MatchPairItem("u32_s1_p2_m10_3", "工作", "gōngzuò", "bekerja"),
            MatchPairItem("u32_s1_p2_m10_4", "很多", "hěnduō", "banyak")
        )
    )
)
