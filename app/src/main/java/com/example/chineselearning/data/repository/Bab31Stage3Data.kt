package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab31Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (男人 -> pria dewasa)
    Exercise(
        id = "u31_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男人",
        targetPinyin = "nánrén",
        targetTranslation = "pria dewasa",
        correctAnswer = "pria dewasa",
        audioToSpeak = "男人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_opt1", "pria dewasa", "", R.drawable.art_work_gentleman, true),
            PictureOption("u31_s3_p1_opt2", "wanita dewasa", "", R.drawable.ic_work_lady, false),
            PictureOption("u31_s3_p1_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u31_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pria bertubuh tinggi itu siapa?)
    Exercise(
        id = "u31_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pria bertubuh tinggi itu siapa?",
        targetHanzi = "那个 高 个子 的 男人 是 谁 ？",
        targetPinyin = "Nàge gāo gèzi de nánrén shì shéi ?",
        wordChips = listOf("那个:nàge", "高:gāo", "个子:gèzi", "的:de", "男人:nánrén", "是:shì", "谁？:shéi?", "女人:nǚrén"),
        correctAnswer = "那个,高,个子,的,男人,是,谁？",
        audioToSpeak = "那个高个子的男人是谁？"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pria & Wanita)
    Exercise(
        id = "u31_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p1_m1", "男人", "nánrén", "pria dewasa"),
            MatchPairItem("u31_s3_p1_m2", "女人", "nǚrén", "wanita dewasa"),
            MatchPairItem("u31_s3_p1_m3", "高个子", "gāo gèzi", "tubuh tinggi"),
            MatchPairItem("u31_s3_p1_m4", "是谁", "shì shéi", "siapakah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pria dewasa -> nánrén)
    Exercise(
        id = "u31_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pria dewasa",
        sentenceWithBlank = "男人 (________)",
        targetHanzi = "男人",
        targetPinyin = "nánrén",
        correctAnswer = "nanren",
        keyboardKeys = listOf("n", "a", "r", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "男人"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko ini khusus menjual pakaian wanita.",
        targetHanzi = "这 家 店 专门 卖 女人 的 衣服。",
        targetPinyin = "Zhè jiā diàn zhuānmén mài nǚrén de yīfu.",
        wordChips = listOf("这:zhè", "家:jiā", "店:diàn", "专门:zhuānmén", "卖:mài", "女人:nǚrén", "的:de", "衣服。:yīfu.", "男人:nánrén"),
        correctAnswer = "这,家,店,专门,卖,女人,的,衣服。",
        illustrationRes = 0,
        audioToSpeak = "这家店专门卖女人的衣服。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "男人 和 女人 都 应该 互相 尊重。",
        targetPinyin = "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.",
        targetTranslation = "Pria dan wanita sama-sama harus saling menghormati.",
        correctAnswer = "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.\n男人 和 女人 都 应该 互相 尊重。",
        options = listOf(
            "Nánrén hé nǚrén dōu yīnggāi hùxiāng zūnzhòng.\n男人 和 女人 都 应该 互相 尊重。",
            "Nánrén hé nǚrén dōu xǐhuan tī zúqiú.\n男人 和 女人 都 喜欢 踢 足球。",
            "Lǎorén hé xiǎohái dōu yīnggāi hùxiāng zhàogù.\n老人 和 小孩 都 应该 互相 照顾。"
        ),
        audioToSpeak = "男人和女人都应该互相尊重。"
    ),

    // 7. Soal 7: Pilihan Gambar (女人 -> wanita dewasa)
    Exercise(
        id = "u31_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女人",
        targetPinyin = "nǚrén",
        targetTranslation = "wanita dewasa",
        correctAnswer = "wanita dewasa",
        audioToSpeak = "女人",
        pictureOptions = listOf(
            PictureOption("u31_s3_p1_opt7_1", "wanita dewasa", "", R.drawable.ic_work_lady, true),
            PictureOption("u31_s3_p1_opt7_2", "pria dewasa", "", R.drawable.art_work_gentleman, false),
            PictureOption("u31_s3_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (wanita dewasa -> nǚrén)
    Exercise(
        id = "u31_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wanita dewasa",
        sentenceWithBlank = "女人 (________)",
        targetHanzi = "女人",
        targetPinyin = "nǚrén",
        correctAnswer = "nvren",
        keyboardKeys = listOf("n", "v", "r", "e", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "女人"
    ),

    // 9. Soal 9: Susun Kalimat (Wanita itu adalah guru bahasa Mandarin kami.)
    Exercise(
        id = "u31_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wanita itu adalah guru bahasa Mandarin kami.",
        targetHanzi = "那个 女人 是 我们 的 汉语 老师。",
        targetPinyin = "Nàge nǚrén shì wǒmen de Hànyǔ lǎoshī.",
        wordChips = listOf("那个:nàge", "女人:nǚrén", "是:shì", "我们:wǒmen", "的:de", "汉语:Hànyǔ", "老师。:lǎoshī.", "男人:nánrén"),
        correctAnswer = "那个,女人,是,我们,的,汉语,老师。",
        audioToSpeak = "那个女人是我们的汉语老师。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pria & Wanita)
    Exercise(
        id = "u31_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p1_m10_1", "男人", "nánrén", "pria dewasa"),
            MatchPairItem("u31_s3_p1_m10_2", "女人", "nǚrén", "wanita dewasa"),
            MatchPairItem("u31_s3_p1_m10_3", "专门", "zhuānmén", "khusus"),
            MatchPairItem("u31_s3_p1_m10_4", "衣服", "yīfu", "pakaian")
        )
    )
)

val bab31Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (男生 -> murid laki-laki)
    Exercise(
        id = "u31_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        targetTranslation = "murid laki-laki",
        correctAnswer = "murid laki-laki",
        audioToSpeak = "男生",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_opt1", "murid laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u31_s3_p2_opt2", "murid perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u31_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Semua murid laki-laki di kelas suka bermain sepak bola.)
    Exercise(
        id = "u31_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua murid laki-laki di kelas suka main sepak bola.",
        targetHanzi = "班 里 的 男生 都 喜欢 踢 足球。",
        targetPinyin = "Bān lǐ de nánshēng dōu xǐhuan tī zúqiú.",
        wordChips = listOf("班:bān", "里:lǐ", "的:de", "男生:nánshēng", "都:dōu", "喜欢:xǐhuan", "踢:tī", "足球。:zúqiú.", "女生:nǚshēng"),
        correctAnswer = "班,里,的,男生,都,喜欢,踢,足球。",
        audioToSpeak = "班里的男生都喜欢踢足球。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Murid Cowok & Cewek)
    Exercise(
        id = "u31_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p2_m1", "男生", "nánshēng", "murid laki-laki"),
            MatchPairItem("u31_s3_p2_m2", "女生", "nǚshēng", "murid perempuan"),
            MatchPairItem("u31_s3_p2_m3", "班里", "bān lǐ", "di kelas"),
            MatchPairItem("u31_s3_p2_m4", "足球", "zúqiú", "sepak bola")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (murid laki-laki -> nánshēng)
    Exercise(
        id = "u31_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murid laki-laki",
        sentenceWithBlank = "男生 (________)",
        targetHanzi = "男生",
        targetPinyin = "nánshēng",
        correctAnswer = "nansheng",
        keyboardKeys = listOf("n", "a", "s", "h", "e", "g", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "男生"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak murid perempuan membaca buku di perpustakaan.",
        targetHanzi = "图书馆 里 有 很 多 女生 在 看书。",
        targetPinyin = "Túshūguǎn lǐ yǒu hěn duō nǚshēng zài kànshū.",
        wordChips = listOf("图书馆:túshūguǎn", "里:lǐ", "有:yǒu", "很:hěn", "多:duō", "女生:nǚshēng", "在:zài", "看书。:kànshū.", "男生:nánshēng"),
        correctAnswer = "图书馆,里,有,很,多,女生,在,看书。",
        illustrationRes = 0,
        audioToSpeak = "图书馆里有很多女生在看书。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 有 二十 个 男生 和 二十 个 女生。",
        targetPinyin = "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.",
        targetTranslation = "Kelas kami memiliki 20 murid laki-laki dan 20 murid perempuan.",
        correctAnswer = "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.\n我们 班 有 二十 个 男生 和 二十 个 女生。",
        options = listOf(
            "Wǒmen bān yǒu èrshí gè nánshēng hé èrshí gè nǚshēng.\n我们 班 有 二十 个 男生 和 二十 个 女生。",
            "Wǒmen bān yǒu shí gè nánshēng hé èrshí gè nǚshēng.\n我们 班 有 十 个 男生 和 二十 个 女生。",
            "Xuéxiào lǐ yǒu hěnduō nánrén hé hěnduō nǚrén .\n学校 里 有 很多 男人 和 很多 女人 。"
        ),
        audioToSpeak = "我们班有二十个男生和二十个女生。"
    ),

    // 7. Soal 7: Pilihan Gambar (女生 -> murid perempuan)
    Exercise(
        id = "u31_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女生",
        targetPinyin = "nǚshēng",
        targetTranslation = "murid perempuan",
        correctAnswer = "murid perempuan",
        audioToSpeak = "女生",
        pictureOptions = listOf(
            PictureOption("u31_s3_p2_opt7_1", "murid perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u31_s3_p2_opt7_2", "murid laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u31_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (murid perempuan -> nǚshēng)
    Exercise(
        id = "u31_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "murid perempuan",
        sentenceWithBlank = "女生 (________)",
        targetHanzi = "女生",
        targetPinyin = "nǚshēng",
        correctAnswer = "nvsheng",
        keyboardKeys = listOf("n", "v", "s", "h", "e", "g", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "女生"
    ),

    // 9. Soal 9: Susun Kalimat (Murid perempuan itu bernyanyi sangat merdu.)
    Exercise(
        id = "u31_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid perempuan itu bernyanyi sangat merdu.",
        targetHanzi = "那个 女生 唱歌 唱 得 很 好听。",
        targetPinyin = "Nàge nǚshēng chànggē chàng de hěn hǎotīng.",
        wordChips = listOf("那个:nàge", "女生:nǚshēng", "唱歌:chànggē", "唱:chàng", "得:de", "很:hěn", "好听。:hǎotīng.", "男生:nánshēng"),
        correctAnswer = "那个,女生,唱歌,唱,得,很,好听。",
        audioToSpeak = "那个女生唱歌唱得很好听。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Murid Cowok & Cewek)
    Exercise(
        id = "u31_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s3_p2_m10_1", "男生", "nánshēng", "murid laki-laki"),
            MatchPairItem("u31_s3_p2_m10_2", "女生", "nǚshēng", "murid perempuan"),
            MatchPairItem("u31_s3_p2_m10_3", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u31_s3_p2_m10_4", "好听", "hǎotīng", "merdu didengar")
        )
    )
)
