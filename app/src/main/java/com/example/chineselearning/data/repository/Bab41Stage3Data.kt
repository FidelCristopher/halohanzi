package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab41Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (回答 -> menjawab)
    Exercise(
        id = "u41_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回答",
        targetPinyin = "huídá",
        targetTranslation = "menjawab",
        correctAnswer = "menjawab",
        audioToSpeak = "回答",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_opt1", "menjawab", "", R.drawable.art_person_murid, true),
            PictureOption("u41_s3_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u41_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia percaya diri menjawab soal guru.)
    Exercise(
        id = "u41_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia percaya diri menjawab pertanyaan guru.",
        targetHanzi = "他 自信 地 回答 了 老师 的 问题 。",
        targetPinyin = "Tā zìxìn de huídá le lǎoshī de wèntí .",
        wordChips = listOf("他:tā", "自信:zìxìn", "地:de", "回答:huídá", "了:le", "老师:lǎoshī", "的:de", "问题:wèntí", "。:."),
        correctAnswer = "他,自信,地,回答,了,老师,的,问题,。",
        audioToSpeak = "他充满自信地回答了老师提出来的问题。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menjawab & Mendengar Kabar)
    Exercise(
        id = "u41_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p1_m1", "回答", "huídá", "menjawab"),
            MatchPairItem("u41_s3_p1_m2", "听说", "tīngshuō", "kabarnya mendengar"),
            MatchPairItem("u41_s3_p1_m3", "自信", "zìxìn", "percaya diri"),
            MatchPairItem("u41_s3_p1_m4", "放假", "fàngjià", "libur")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menjawab -> huídá)
    Exercise(
        id = "u41_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjawab",
        sentenceWithBlank = "回答 (________)",
        targetHanzi = "回答",
        targetPinyin = "huídá",
        correctAnswer = "huida",
        keyboardKeys = listOf("h", "u", "i", "d", "a", "e", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "回答"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya dengar liburan nanti akan datang banyak siswa.",
        targetHanzi = "我 听说 暑假 会 来 很多 学生 。",
        targetPinyin = "Wǒ tīngshuō shǔjià huì lái hěnduō xuésheng .",
        wordChips = listOf("我:wǒ", "听说:tīngshuō", "暑假:shǔjià", "会:huì", "来:lái", "很多:hěnduō", "学生:xuésheng", "。:."),
        correctAnswer = "我,听说,暑假,会,来,很多,学生,。",
        illustrationRes = 0,
        audioToSpeak = "我听说今年暑假会有很多留学生来访。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 难 题 被 他 正确 回答 了 。",
        targetPinyin = "Zhège nán tí bèi tā zhèngquè huídá le .",
        targetTranslation = "Soal sulit ini dijawab dengan tepat olehnya.",
        correctAnswer = "Zhège nán tí bèi tā zhèngquè huídá le .\n这个 难 题 被 他 正确 回答 了 。",
        options = listOf(
            "Zhège nán tí bèi tā zhèngquè huídá le .\n这个 难 题 被 他 正确 回答 了 。",
            "Nàge wèn tí bèi tā zǐxì jiědá le .\n那个 问 题 被 他 仔细 解答 了 。",
            "Zhè gè yí wèn bèi tā qīngchu shuōmíng le .\n这 个 疑 问 被 他 清楚 说明 了 。"
        ),
        audioToSpeak = "这个难题被他正确回答了。"
    ),

    // 7. Soal 7: Pilihan Gambar (听说 -> mendengar kabar)
    Exercise(
        id = "u41_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "听说",
        targetPinyin = "tīngshuō",
        targetTranslation = "kabarnya",
        correctAnswer = "kabarnya",
        audioToSpeak = "听说",
        pictureOptions = listOf(
            PictureOption("u41_s3_p1_opt7_1", "kabarnya", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s3_p1_opt7_2", "bicara", "", R.drawable.ic_comm_speak, false),
            PictureOption("u41_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u41_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mendengar kabar -> tīngshuō)
    Exercise(
        id = "u41_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabarnya / konon",
        sentenceWithBlank = "听说 (________)",
        targetHanzi = "听说",
        targetPinyin = "tīngshuō",
        correctAnswer = "tingshuo",
        keyboardKeys = listOf("t", "i", "n", "g", "s", "h", "u", "o", "a", "e", "b", "d"),
        audioToSpeak = "听说"
    ),

    // 9. Soal 9: Susun Kalimat (Saya dengar dia bulan depan mau kuliah luar negeri.)
    Exercise(
        id = "u41_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mendengar kabar dia bulan depan berencana kuliah ke luar negeri.",
        targetHanzi = "我 听说 他 下个月 准备 去 留学 。",
        targetPinyin = "Wǒ tīngshuō tā xiàgeyùe zhǔnbèi qù liúxué .",
        wordChips = listOf("我:wǒ", "听说:tīngshuō", "他:tā", "下个月:xiàgeyùe", "准备:zhǔnbèi", "去:qù", "留学:liúxué", "。:."),
        correctAnswer = "我,听说,他,下个月,准备,去,留学,。",
        audioToSpeak = "我听说他下个月准备去留学。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menjawab & Kabar)
    Exercise(
        id = "u41_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p1_m10_1", "回答", "huídá", "menjawab"),
            MatchPairItem("u41_s3_p1_m10_2", "听说", "tīngshuō", "kabarnya mendengar"),
            MatchPairItem("u41_s3_p1_m3", "正确", "zhèngquè", "tepat benar"),
            MatchPairItem("u41_s3_p1_m4", "留学", "liúxué", "kuliah luar negeri")
        )
    )
)

val bab41Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (清楚 -> jelas)
    Exercise(
        id = "u41_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        targetTranslation = "jelas",
        correctAnswer = "jelas",
        audioToSpeak = "清楚",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_opt1", "jelas", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s3_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u41_s3_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u41_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Suara radio sangat jelas, semua paham.)
    Exercise(
        id = "u41_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara radio sangat jelas, semua orang paham.",
        targetHanzi = "广播 声音 很 清楚 ， 大家 都 听懂 了 。",
        targetPinyin = "Guǎngbō shēngyīn hěn qīngchu , dàjiā dōu tīngdǒng le .",
        wordChips = listOf("广播:guǎngbō", "声音:shēngyīn", "很:hěn", "清楚:qīngchu", "，:,", "大家:dàjiā", "都:dōu", "听懂:tīngdǒng", "了:le", "。:."),
        correctAnswer = "广播,声音,很,清楚,，,大家,都,听懂,了,。",
        audioToSpeak = "广播里的声音非常清楚，大家都听明白了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jelas & Memahami)
    Exercise(
        id = "u41_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p2_m1", "清楚", "qīngchu", "jelas / gamblang"),
            MatchPairItem("u41_s3_p2_m2", "懂得", "dǒngde", "memahami makna"),
            MatchPairItem("u41_s3_p2_m3", "可贵", "kěguì", "sangat berharga"),
            MatchPairItem("u41_s3_p2_m4", "广播", "guǎngbō", "siaran radio")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jelas -> qīngchu)
    Exercise(
        id = "u41_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas",
        sentenceWithBlank = "清楚 (________)",
        targetHanzi = "清楚",
        targetPinyin = "qīngchu",
        correctAnswer = "qingchu",
        keyboardKeys = listOf("q", "i", "n", "g", "c", "h", "u", "a", "e", "o", "b", "d"),
        audioToSpeak = "清楚"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u41_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lewat kesulitan kita baru memahami berharganya persahabatan.",
        targetHanzi = "经历 困难 后 ， 我们 懂得 友谊 可贵 。",
        targetPinyin = "Jīnglì kùnnan hòu , wǒmen dǒngde yǒuyì kěguì .",
        wordChips = listOf("经历:jīnglì", "困难:kùnnan", "后:hòu", "，:,", "我们:wǒmen", "懂得:dǒngde", "友谊:yǒuyì", "可贵:kěguì", "。:."),
        correctAnswer = "经历,困难,后,，,我们,懂得,友谊,可贵,。",
        illustrationRes = 0,
        audioToSpeak = "经历过困难之后，我们才懂得友谊的可贵。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u41_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "黑板 上 的 汉字 写 得 非常 清楚 。",
        targetPinyin = "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .",
        targetTranslation = "Tulisan hanzi di papan tulis sangat jelas.",
        correctAnswer = "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .\n黑板 上 的 汉字 写 得 非常 清楚 。",
        options = listOf(
            "Hēibǎn shang de Hànzì xiě de fēicháng qīngchu .\n黑板 上 的 汉字 写 得 非常 清楚 。",
            "Báizhǐ shang de pīnyīn jì de fēicháng wánzhěng .\n白纸 上 的 拼音 记 得 非常 完整 。",
            "Kèběn shang de cíhuì biāo de fēicháng xǐngmù .\n课本 上 的 词汇 标 得 非常 醒目 。"
        ),
        audioToSpeak = "黑板上的汉字写得非常清楚。"
    ),

    // 7. Soal 7: Pilihan Gambar (懂得 -> memahami makna)
    Exercise(
        id = "u41_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懂得",
        targetPinyin = "dǒngde",
        targetTranslation = "memahami makna",
        correctAnswer = "memahami makna",
        audioToSpeak = "懂得",
        pictureOptions = listOf(
            PictureOption("u41_s3_p2_opt7_1", "memahami makna", "", R.drawable.ic_comm_understand, true),
            PictureOption("u41_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u41_s3_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u41_s3_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memahami -> dǒngde)
    Exercise(
        id = "u41_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memahami makna",
        sentenceWithBlank = "懂得 (________)",
        targetHanzi = "懂得",
        targetPinyin = "dǒngde",
        correctAnswer = "dongde",
        keyboardKeys = listOf("d", "o", "n", "g", "e", "a", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "懂得"
    ),

    // 9. Soal 9: Susun Kalimat (Dia sangat paham cara menghormati orang lain.)
    Exercise(
        id = "u41_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat paham bagaimana menghormati orang lain.",
        targetHanzi = "他 很 懂得 怎样 去 尊重 别人 。",
        targetPinyin = "Tā hěn dǒngde zěnyàng qù zūnzhòng biérén .",
        wordChips = listOf("他:tā", "很:hěn", "懂得:dǒngde", "怎样:zěnyàng", "去:qù", "尊重:zūnzhòng", "别人:biérén", "。:."),
        correctAnswer = "他,很,懂得,怎样,去,尊重,别人,。",
        audioToSpeak = "他很懂得怎样去尊重别人。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jelas & Memahami)
    Exercise(
        id = "u41_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u41_s3_p2_m10_1", "清楚", "qīngchu", "jelas"),
            MatchPairItem("u41_s3_p2_m10_2", "懂得", "dǒngde", "memahami"),
            MatchPairItem("u41_s3_p2_m3", "黑板", "hēibǎn", "papan tulis"),
            MatchPairItem("u41_s3_p2_m4", "尊重", "zūnzhòng", "menghormati")
        )
    )
)
