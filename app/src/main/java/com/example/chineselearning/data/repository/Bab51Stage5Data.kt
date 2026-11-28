package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab51Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (愿意 -> bersedia / rela)
    Exercise(
        id = "u51_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        targetTranslation = "bersedia",
        correctAnswer = "bersedia",
        audioToSpeak = "愿意",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_opt1", "bersedia", "", R.drawable.art_rel_care, true),
            PictureOption("u51_s5_p1_opt2", "sedih", "", R.drawable.art_body_face, false),
            PictureOption("u51_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Orang lain susah kami bersedia bantu.)
    Exercise(
        id = "u51_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat orang lain susah, kami semua bersedia membantu.",
        targetHanzi = "遇到 别人 困难 ， 我们 都 愿意 帮助 。",
        targetPinyin = "Yùdào biérén kùnnan , wǒmen dōu yuànyì bāngzhù .",
        wordChips = listOf("遇到:Yùdào", "别人:biérén", "困难:kùnnan", "，:,", "我们:wǒmen", "都:dōu", "愿意:yuànyì", "帮助:bāngzhù", "。:."),
        correctAnswer = "遇到,别人,困难,，,我们,都,愿意,帮助,。",
        audioToSpeak = "遇到身处逆境需要帮助的人，大家都十分愿意伸出援手。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bersedia & Sulit)
    Exercise(
        id = "u51_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p1_m1", "愿意", "yuànyì", "bersedia / rela"),
            MatchPairItem("u51_s5_p1_m2", "难", "nán", "sulit / sukar"),
            MatchPairItem("u51_s5_p1_m3", "克服", "kèfú", "menaklukkan"),
            MatchPairItem("u51_s5_p1_m4", "难关", "nánguān", "rintangan berat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bersedia -> yuànyì)
    Exercise(
        id = "u51_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersedia / rela",
        sentenceWithBlank = "愿意 (________)",
        targetHanzi = "愿意",
        targetPinyin = "yuànyì",
        correctAnswer = "yuanyi",
        keyboardKeys = listOf("y", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "愿意"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dunia tak ada rintangan yang tak bisa ditaklukkan.",
        targetHanzi = "世上 没 克服 不 了 的 难关 。",
        targetPinyin = "Shìshàng méi kèfú bù liǎo de nánguān .",
        wordChips = listOf("世上:Shìshàng", "没:méi", "克服:kèfú", "不:bù", "了:liǎo", "的:de", "难关:nánguān", "。:."),
        correctAnswer = "世上,没,克服,不,了,的,难关,。",
        illustrationRes = 0,
        audioToSpeak = "世界上没有任何克服不了的难关，只怕有心人。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 愿意 和 我们 一起 去 参加 考察 吗 ？",
        targetPinyin = "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?",
        targetTranslation = "Apakah kamu mau ikut kami survei lapangan?",
        correctAnswer = "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?\n你 愿意 和 我们 一起 去 参加 考察 吗 ？",
        options = listOf(
            "Nǐ yuànyì hé wǒmen yìqǐ qù cānjiā kǎochá ma ?\n你 愿意 和 我们 一起 去 参加 考察 吗 ？",
            "Tā lèyì tóng tuánduì yídào wǎng kāizhǎn diàoyán me ?\n他 乐意 同 团队 一道 往 开展 调研 么 ？",
            "Nín xīnrán yǔ shīyǒu gòngtóng fù tuījìn yántǎo ne ?\n您 欣然 与 师友 共同 赴 推进 研讨 呢 ？"
        ),
        audioToSpeak = "你愿意和我们一起去参加考察吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (难 -> sulit sukar)
    Exercise(
        id = "u51_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难",
        targetPinyin = "nán",
        targetTranslation = "sulit",
        correctAnswer = "sulit",
        audioToSpeak = "难",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_opt7_1", "sulit", "", R.drawable.ic_edu_study, true),
            PictureOption("u51_s5_p1_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u51_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sulit -> nán)
    Exercise(
        id = "u51_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sulit / sukar",
        sentenceWithBlank = "难 (________)",
        targetHanzi = "难",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "难"
    ),

    // 9. Soal 9: Susun Kalimat (Soal matematika ini cukup sulit tapi seru.)
    Exercise(
        id = "u51_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Soal matematika ini lumayan sulit tapi amat menarik.",
        targetHanzi = "这 道 数学 题目 挺 难 却 很有趣 。",
        targetPinyin = "Zhè dào shùxué tímù tǐng nán què hěnyǒuqù .",
        wordChips = listOf("这:Zhè", "道:dào", "数学:shùxué", "题目:tímù", "挺:tǐng", "难:nán", "却:què", "很有趣:hěnyǒuqù", "。:."),
        correctAnswer = "这,道,数学,题目,挺,难,却,很有趣,。",
        audioToSpeak = "这道数学题目挺难却很有趣。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rela & Sulit)
    Exercise(
        id = "u51_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p1_m10_1", "愿意", "yuànyì", "rela mau"),
            MatchPairItem("u51_s5_p1_m10_2", "难", "nán", "sulit sukar"),
            MatchPairItem("u51_s5_p1_m3", "题目", "tímù", "soal materi"),
            MatchPairItem("u51_s5_p1_m4", "帮助", "bāngzhù", "membantu")
        )
    )
)

val bab51Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (好多 -> sangat banyak)
    Exercise(
        id = "u51_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        targetTranslation = "banyak",
        correctAnswer = "banyak",
        audioToSpeak = "好多",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_opt1", "banyak", "", R.drawable.ic_story_book_open, true),
            PictureOption("u51_s5_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u51_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di toko buku kumpul sangat banyak pembeli.)
    Exercise(
        id = "u51_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam toko buku berkumpul banyak pembaca beli buku.",
        targetHanzi = "书店 里 聚集 了 前来 买书 的 好多 读者 。",
        targetPinyin = "Shūdiàn lǐ jùjí le qiánlái mǎishū de hǎoduō dúzhě .",
        wordChips = listOf("书店:Shūdiàn", "里:lǐ", "聚集:jùjí", "了:le", "前来:qiánlái", "买书:mǎishū", "的:de", "好多:hǎoduō", "读者:dúzhě", "。:."),
        correctAnswer = "书店,里,聚集,了,前来,买书,的,好多,读者,。",
        audioToSpeak = "图书节期间，新华书店里聚满了前来买书的好多读者。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Banyak & Selain)
    Exercise(
        id = "u51_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p2_m1", "好多", "hǎoduō", "sangat banyak"),
            MatchPairItem("u51_s5_p2_m2", "以外", "yǐwài", "selain / di luar"),
            MatchPairItem("u51_s5_p2_m3_1", "闭馆", "bìguǎn", "tutup galeri"),
            MatchPairItem("u51_s5_p2_m4", "读者", "dúzhě", "pembaca buku")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (banyak -> hǎoduō)
    Exercise(
        id = "u51_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat banyak / berlimpah",
        sentenceWithBlank = "好多 (________)",
        targetHanzi = "好多",
        targetPinyin = "hǎoduō",
        correctAnswer = "haoduo",
        keyboardKeys = listOf("h", "a", "o", "d", "u", "e", "i", "b", "g", "j", "l", "m"),
        audioToSpeak = "好多"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain hari Minggu tutup, gedung pameran buka tiap hari.",
        targetHanzi = "除了 周日 闭馆 以外 ， 展馆 每天 开放 。",
        targetPinyin = "Chúle zhōurì bìguǎn yǐwài , zhǎnguǎn měitiān kāifàng .",
        wordChips = listOf("除了:Chúle", "周日:zhōurì", "闭馆:bìguǎn", "以外:yǐwài", "，:,", "展馆:zhǎnguǎn", "每天:měitiān", "开放:kāifàng", "。:."),
        correctAnswer = "除了,周日,闭馆,以外,，,展馆,每天,开放,。",
        illustrationRes = 0,
        audioToSpeak = "除了星期日闭馆休息以外，市博物馆每天正常对外开放。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 公园 里 迎来 了 好多 踏青 游人 。",
        targetPinyin = "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .",
        targetTranslation = "Musim semi taman menyambut banyak pelancong.",
        correctAnswer = "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .\n春天 公园 里 迎来 了 好多 踏青 游人 。",
        options = listOf(
            "Chūntiān gōngyuán lǐ yínglái le hǎoduō tàqīng yóurén .\n春天 公园 里 迎来 了 好多 踏青 游人 。",
            "Qiūjì jiāoyě chù huìjí le zhòngduō shǎngjǐng yóukè .\n秋季 郊野 处 汇集 了 众多 赏景 游客 。",
            "Shèngxià húpàn biān xīyǐn le hǎiliàng bìshǔ láibīn .\n盛夏 湖畔 边 吸引 了 海量 避暑 来宾 。"
        ),
        audioToSpeak = "春天公园里迎来了好多踏青游人。"
    ),

    // 7. Soal 7: Pilihan Gambar (以外 -> selain / batas luar)
    Exercise(
        id = "u51_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        targetTranslation = "selain",
        correctAnswer = "selain",
        audioToSpeak = "以外",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_opt7_1", "selain", "", R.drawable.ic_work_office_building, true),
            PictureOption("u51_s5_p2_opt7_2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u51_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (selain -> yǐwài)
    Exercise(
        id = "u51_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selain / di luar batas",
        sentenceWithBlank = "以外 (________)",
        targetHanzi = "以外",
        targetPinyin = "yǐwài",
        correctAnswer = "yiwai",
        keyboardKeys = listOf("y", "i", "w", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以外"
    ),

    // 9. Soal 9: Susun Kalimat (Selain belajar dia juga punya banyak hobi.)
    Exercise(
        id = "u51_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selain belajar, dia masih punya amat banyak hobi.",
        targetHanzi = "除了 学习 以外 ， 他 还 有 很多 爱好 。",
        targetPinyin = "Chúle xuéxí yǐwài , tā hái yǒu hěnduō àihào .",
        wordChips = listOf("除了:Chúle", "学习:xuéxí", "以外:yǐwài", "，:,", "他:tā", "还:hái", "有:yǒu", "很多:hěnduō", "爱好:àihào", "。:."),
        correctAnswer = "除了,学习,以外,，,他,还,有,很多,爱好,。",
        audioToSpeak = "除了学习以外，他还有很多爱好。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Emosi Batin Bab 51)
    Exercise(
        id = "u51_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p2_m10_1", "开心", "kāixīn", "bahagia"),
            MatchPairItem("u51_s5_p2_m10_2", "害怕", "hàipà", "waswas takut"),
            MatchPairItem("u51_s5_p2_m3", "好多", "hǎoduō", "banyak melimpah"),
            MatchPairItem("u51_s5_p2_m4", "以外", "yǐwài", "selain itu")
        )
    )
)
