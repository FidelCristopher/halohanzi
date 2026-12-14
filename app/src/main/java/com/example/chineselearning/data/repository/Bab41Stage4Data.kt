package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab41Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (明白 -> paham / mengerti)
    Exercise(
        id = "u41_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明白",
        targetPinyin = "míngbai",
        targetTranslation = "paham",
        correctAnswer = "paham",
        audioToSpeak = "明白",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_opt1", "paham", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s4_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mendengar penjelasan semua akhirnya paham.)
    Exercise(
        id = "u41_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar penjelasan, semua orang akhirnya paham tuntas.",
        targetHanzi = "听 完 讲解 ， 大家 终于 彻底 明白 了 。",
        targetPinyin = "Tīng wán jiǎngjiě , dàjiā zhōngyú chèdǐ míngbai le .",
        wordChips = listOf("听:tīng", "完:wán", "讲解:jiǎngjiě", "，:,", "大家:dàjiā", "终于:zhōngyú", "彻底:chèdǐ", "明白:míngbai", "了:le", "。:."),
        correctAnswer = "听,完,讲解,，,大家,终于,彻底,明白,了,。",
        audioToSpeak = "听完老师的细致讲解，大家终于彻底明白了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Paham & Mengenal Baik)
    Exercise(
        id = "u41_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p1_m1", "明白", "míngbai", "paham / mengerti"),
            MatchPairItem("u41_s4_p1_m2", "了解", "liǎojiě", "mengenal baik"),
            MatchPairItem("u41_s4_p1_m3", "传统", "chuántǒng", "tradisional"),
            MatchPairItem("u41_s4_p1_m4", "讲解", "jiǎngjiě", "penjelasan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (paham -> míngbai)
    Exercise(
        id = "u41_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paham / mengerti",
        sentenceWithBlank = "明白 (________)",
        targetHanzi = "明白",
        targetPinyin = "míngbai",
        correctAnswer = "mingbai",
        keyboardKeys = listOf("m", "i", "n", "g", "b", "a", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "明白"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin mengenal lebih dalam sejarah dan budaya Tiongkok.",
        targetHanzi = "我 想 深入 了解 中国 的 历史 文化 。",
        targetPinyin = "Wǒ xiǎng shēnrù liǎojiě Zhōngguó de lìshǐ wénhuà .",
        wordChips = listOf("我:wǒ", "想:xiǎng", "深入:shēnrù", "了解:liǎojiě", "中国:Zhōngguó", "的:de", "历史:lìshǐ", "文化:wénhuà", "。:."),
        correctAnswer = "我,想,深入,了解,中国,的,历史,文化,。",
        illustrationRes = 0,
        audioToSpeak = "我想更多地深入了解中国传统历史与文化。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 明白 这 句 话 的 意思 吗 ？",
        targetPinyin = "Nǐ míngbai zhè jù huà de yìsi ma ?",
        targetTranslation = "Apakah kamu paham arti kalimat ini?",
        correctAnswer = "Nǐ míngbai zhè jù huà de yìsi ma ?\n你 明白 这 句 话 的 意思 吗 ？",
        options = listOf(
            "Nǐ míngbai zhè jù huà de yìsi ma ?\n你 明白 这 句 话 的 意思 吗 ？",
            "Nǐ dǒngde zhè shǒu gē de hányì ma ?\n你 懂得 这 首 歌 的 含义 吗 ？",
            "Nǐ qīngchu zhè piān wén de zhǔzhǐ ma ?\n你 清楚 这 篇 文 的 主旨 吗 ？"
        ),
        audioToSpeak = "你明白这句话的意思吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (了解 -> mengenal baik)
    Exercise(
        id = "u41_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        targetTranslation = "mengenal baik",
        correctAnswer = "mengenal baik",
        audioToSpeak = "了解",
        pictureOptions = listOf(
            PictureOption("u41_s4_p1_opt7_1", "mengenal baik", "", R.drawable.art_person_guru, true),
            PictureOption("u41_s4_p1_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mengenal baik -> liǎojiě)
    Exercise(
        id = "u41_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenal baik",
        sentenceWithBlank = "了解 (________)",
        targetHanzi = "了解",
        targetPinyin = "liǎojiě",
        correctAnswer = "liaojie",
        keyboardKeys = listOf("l", "i", "a", "o", "j", "e", "u", "b", "d", "g", "h", "m"),
        audioToSpeak = "了解"
    ),

    // 9. Soal 9: Susun Kalimat (Lewat membaca kita bisa mengenal dunia.)
    Exercise(
        id = "u41_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat membaca kita dapat mengenal dunia luas.",
        targetHanzi = "通过 阅读 我们 能 了解 大千 世界 。",
        targetPinyin = "Tōngguò yuèdú wǒmen néng liǎojiě dàqiān shìjiè .",
        wordChips = listOf("通过:tōngguò", "阅读:yuèdú", "我们:wǒmen", "能:néng", "了解:liǎojiě", "大千:dàqiān", "世界:shìjiè", "。:."),
        correctAnswer = "通过,阅读,我们,能,了解,大千,世界,。",
        audioToSpeak = "通过阅读我们能了解大千世界。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Paham & Mengenal)
    Exercise(
        id = "u41_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p1_m10_1", "明白", "míngbai", "paham"),
            MatchPairItem("u41_s4_p1_m10_2", "了解", "liǎojiě", "mengenal baik"),
            MatchPairItem("u41_s4_p1_m3", "阅读", "yuèdú", "membaca"),
            MatchPairItem("u41_s4_p1_m4", "历史", "lìshǐ", "sejarah")
        )
    )
)

val bab41Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (提高 -> meningkatkan)
    Exercise(
        id = "u41_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提高",
        targetPinyin = "tígāo",
        targetTranslation = "meningkatkan",
        correctAnswer = "meningkatkan",
        audioToSpeak = "提高",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_opt1", "meningkatkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u41_s4_p2_opt2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s4_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s4_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tiap hari membaca lantang menaikkan pendengaran.)
    Exercise(
        id = "u41_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membaca lantang tiap hari bisa meningkatkan kemahiran mendengar.",
        targetHanzi = "每天 朗读 能 显著 提高 听力 水平 。",
        targetPinyin = "Měitiān lǎngdú néng xiǎnzhù tígāo tīnglì shuǐpíng .",
        wordChips = listOf("每天:měitiān", "朗读:lǎngdú", "能:néng", "显著:xiǎnzhù", "提高:tígāo", "听力:tīnglì", "水平:shuǐpíng", "。:."),
        correctAnswer = "每天,朗读,能,显著,提高,听力,水平,。",
        audioToSpeak = "每天坚持大声朗读能够显著提高听力水平。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Meningkatkan & Kemahiran)
    Exercise(
        id = "u41_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p2_m1", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s4_p2_m2", "水平", "shuǐpíng", "tingkat kemahiran"),
            MatchPairItem("u41_s4_p2_m3", "刻苦", "kèkǔ", "tekun ulet"),
            MatchPairItem("u41_s4_p2_m4", "训练", "xùnliàn", "latihan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (meningkatkan -> tígāo)
    Exercise(
        id = "u41_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meningkatkan",
        sentenceWithBlank = "提高 (________)",
        targetHanzi = "提高",
        targetPinyin = "tígāo",
        correctAnswer = "tigao",
        keyboardKeys = listOf("t", "i", "g", "a", "o", "e", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "提高"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lewat kerja keras, kemahiran bahasa Mandarinnya meningkat.",
        targetHanzi = "经过 努力 ， 她 的 汉语 水平 提高 了 。",
        targetPinyin = "Jīngguò nǔlì , tā de Hànyǔ shuǐpíng tígāo le .",
        wordChips = listOf("经过:jīngguò", "努力:nǔlì", "，:,", "她:tā", "的:de", "汉语:Hànyǔ", "水平:shuǐpíng", "提高:tígāo", "了:le", "。:."),
        correctAnswer = "经过,努力,，,她,的,汉语,水平,提高,了,。",
        illustrationRes = 0,
        audioToSpeak = "经过半年的刻苦训练，她的汉语水平大有长进。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 口语 表达 水平 提高 得 很 快 。",
        targetPinyin = "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .",
        targetTranslation = "Kemampuan berbicara dia meningkat dengan cepat.",
        correctAnswer = "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .\n他 的 口语 表达 水平 提高 得 很 快 。",
        options = listOf(
            "Tā de kǒuyǔ biǎodá shuǐpíng tígāo de hěn kuài .\n他 的 口语 表达 水平 提高 得 很 快 。",
            "Tā de tīnglì lǐjiě nénglì jìnbù de hěn kuài .\n她 的 听力 理解 能力 进步 得 很 快 。",
            "Tā de xiězuò luóji sīwéi fāzhǎn de hěn kuài .\n他 的 写作 逻辑 思维 发展 得 很 快 。"
        ),
        audioToSpeak = "他的口语表达水平提高得很快。"
    ),

    // 7. Soal 7: Pilihan Gambar (水平 -> tingkat kemahiran)
    Exercise(
        id = "u41_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水平",
        targetPinyin = "shuǐpíng",
        targetTranslation = "tingkat kemahiran",
        correctAnswer = "tingkat kemahiran",
        audioToSpeak = "水平",
        pictureOptions = listOf(
            PictureOption("u41_s4_p2_opt7_1", "tingkat kemahiran", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u41_s4_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s4_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tingkat kemahiran -> shuǐpíng)
    Exercise(
        id = "u41_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tingkat kemahiran",
        sentenceWithBlank = "水平 (________)",
        targetHanzi = "水平",
        targetPinyin = "shuǐpíng",
        correctAnswer = "shuiping",
        keyboardKeys = listOf("s", "h", "u", "i", "p", "n", "g", "a", "e", "o", "b", "d"),
        audioToSpeak = "水平"
    ),

    // 9. Soal 9: Susun Kalimat (Kita harus belajar giat menaikkan nilai ujian.)
    Exercise(
        id = "u41_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus belajar giat untuk menaikkan nilai ujian.",
        targetHanzi = "我们 要 努力 学习 提高 考试 成绩 。",
        targetPinyin = "Wǒmen yào nǔlì xuéxí tígāo kǎoshì chéngjì .",
        wordChips = listOf("我们:wǒmen", "要:yào", "努力:nǔlì", "学习:xuéxí", "提高:tígāo", "考试:kǎoshì", "成绩:chéngjì", "。:."),
        correctAnswer = "我们,要,努力,学习,提高,考试,成绩,。",
        audioToSpeak = "我们要努力学习提高考试成绩。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Naik & Kemahiran)
    Exercise(
        id = "u41_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s4_p2_m10_1", "提高", "tígāo", "meningkatkan"),
            MatchPairItem("u41_s4_p2_m10_2", "水平", "shuǐpíng", "kemahiran"),
            MatchPairItem("u41_s4_p2_m3", "表达", "biǎodá", "ekspresi tutur"),
            MatchPairItem("u41_s4_p2_m4", "成绩", "chéngjì", "nilai prestasi")
        )
    )
)
