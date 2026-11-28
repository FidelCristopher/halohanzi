package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab46Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (体育馆 -> gedung olahraga)
    Exercise(
        id = "u46_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体育馆",
        targetPinyin = "tǐyùguǎn",
        targetTranslation = "gedung olahraga",
        correctAnswer = "gedung olahraga",
        audioToSpeak = "体育馆",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_opt1", "gedung olahraga", "", R.drawable.ic_work_office_building, true),
            PictureOption("u46_s3_p1_opt2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Malam ini di stadion digelar pertandingan.)
    Exercise(
        id = "u46_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini gedung olahraga menggelar lomba tenis meja.",
        targetHanzi = "今晚 体育馆 将 举行 乒乓球 比赛 。",
        targetPinyin = "Jīnwǎn tǐyùguǎn jiāng jǔxíng pīngpāngqiú bǐsài .",
        wordChips = listOf("今晚:Jīnwǎn", "体育馆:tǐyùguǎn", "将:jiāng", "举行:jǔxíng", "乒乓球:pīngpāngqiú", "比赛:bǐsài", "。:."),
        correctAnswer = "今晚,体育馆,将,举行,乒乓球,比赛,。",
        audioToSpeak = "今晚七点市立体育馆将举行一场国际乒乓球邀请赛。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (GOR & Lompat)
    Exercise(
        id = "u46_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p1_m1", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s3_p1_m2", "跳", "tiào", "melompat"),
            MatchPairItem("u46_s3_p1_m3", "举行", "jǔxíng", "menyelenggarakan"),
            MatchPairItem("u46_s3_p1_m4", "节拍", "jiépāi", "ketukan irama")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (gedung olahraga -> tǐyùguǎn)
    Exercise(
        id = "u46_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gedung olahraga",
        sentenceWithBlank = "体育馆 (________)",
        targetHanzi = "体育馆",
        targetPinyin = "tǐyùguǎn",
        correctAnswer = "tiyuguan",
        keyboardKeys = listOf("t", "i", "y", "u", "g", "a", "n", "e", "o", "b", "d", "h"),
        audioToSpeak = "体育馆"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak perempuan melompat gembira mengikuti irama.",
        targetHanzi = "小 女孩 伴随 节拍 快乐 地 跳 。",
        targetPinyin = "Xiǎo nǚhái bànsuí jiépāi kuàilè de tiào .",
        wordChips = listOf("小:Xiǎo", "女孩:nǚhái", "伴随:bànsuí", "节拍:jiépāi", "快乐:kuàilè", "地:de", "跳:tiào", "。:."),
        correctAnswer = "小,女孩,伴随,节拍,快乐,地,跳,。",
        illustrationRes = 0,
        audioToSpeak = "小女孩伴随节拍快乐地跳。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 的 体育馆 设施 非常 现代 齐全 。",
        targetPinyin = "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .",
        targetTranslation = "Fasilitas GOR sekolah kami modern dan lengkap.",
        correctAnswer = "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .\n学校 的 体育馆 设施 非常 现代 齐全 。",
        options = listOf(
            "Xuéxiào de tǐyùguǎn shèshī fēicháng xiàndài qíquán .\n学校 的 体育馆 设施 非常 现代 齐全 。",
            "Chéngshì de bówùguǎn cángpǐn fēicháng fēngfù zhēnguì .\n城市 的 博物馆 藏品 非常 丰富 珍贵 。",
            "Shèqū de yuèlǎnshì cángshū fēicháng qíbèi shìyòng .\n社区 的 阅览室 藏书 非常 齐备 适用 。"
        ),
        audioToSpeak = "学校的体育馆设施非常现代齐全。"
    ),

    // 7. Soal 7: Pilihan Gambar (跳 -> melompat)
    Exercise(
        id = "u46_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跳",
        targetPinyin = "tiào",
        targetTranslation = "melompat",
        correctAnswer = "melompat",
        audioToSpeak = "跳",
        pictureOptions = listOf(
            PictureOption("u46_s3_p1_opt7_1", "melompat", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s3_p1_opt7_2", "lari", "", R.drawable.ic_sport_running, false),
            PictureOption("u46_s3_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (melompat -> tiào)
    Exercise(
        id = "u46_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melompat",
        sentenceWithBlank = "跳 (________)",
        targetHanzi = "跳",
        targetPinyin = "tiào",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "跳"
    ),

    // 9. Soal 9: Susun Kalimat (Kucing melompat lincah ke atas meja.)
    Exercise(
        id = "u46_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing kecil dengan lincah melompat ke atas meja.",
        targetHanzi = "小 猫 动作 敏捷 地 跳 上 桌子 。",
        targetPinyin = "Xiǎo māo dòngzuò mǐnjié de tiào shàng zhuōzi .",
        wordChips = listOf("小:Xiǎo", "猫:māo", "动作:dòngzuò", "敏捷:mǐnjié", "地:de", "跳:tiào", "上:shàng", "桌子:zhuōzi", "。:."),
        correctAnswer = "小,猫,动作,敏捷,地,跳,上,桌子,。",
        audioToSpeak = "小猫动作敏捷地跳上桌子。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman GOR & Melompat)
    Exercise(
        id = "u46_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p1_m10_1", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s3_p1_m10_2", "跳", "tiào", "melompat"),
            MatchPairItem("u46_s3_p1_m3", "设施", "shèshī", "fasilitas"),
            MatchPairItem("u46_s3_p1_m4", "敏捷", "mǐnjié", "lincah cepat")
        )
    )
)

val bab46Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (爬 -> mendaki)
    Exercise(
        id = "u46_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爬",
        targetPinyin = "pá",
        targetTranslation = "mendaki",
        correctAnswer = "mendaki",
        audioToSpeak = "爬",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_opt1", "mendaki", "", R.drawable.ic_sport_fitness, true),
            PictureOption("u46_s3_p2_opt2", "piala", "", R.drawable.ic_trophy_celebration, false),
            PictureOption("u46_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Akhir pekan banyak teman pergi naik gunung.)
    Exercise(
        id = "u46_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan banyak teman bersama pergi naik gunung.",
        targetHanzi = "周末 很多 朋友 一起 去 爬 山 。",
        targetPinyin = "Zhōumò hěnduō péngyou yìqǐ qù pá shān .",
        wordChips = listOf("周末:Zhōumò", "很多:hěnduō", "朋友:péngyou", "一起:yìqǐ", "去:qù", "爬:pá", "山:shān", "。:."),
        correctAnswer = "周末,很多,朋友,一起,去,爬,山,。",
        audioToSpeak = "周末很多朋友一起去爬山。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mendaki & Skor Poin)
    Exercise(
        id = "u46_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p2_m1", "爬", "pá", "mendaki"),
            MatchPairItem("u46_s3_p2_m2", "得分", "défēn", "meraih skor"),
            MatchPairItem("u46_s3_p2_m3_1", "远投", "yuǎntóu", "tembakan jauh"),
            MatchPairItem("u46_s3_p2_m4", "登上", "dēngshang", "menaiki puncak")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mendaki -> pá)
    Exercise(
        id = "u46_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendaki",
        sentenceWithBlank = "爬 (________)",
        targetHanzi = "爬",
        targetPinyin = "pá",
        correctAnswer = "pa",
        keyboardKeys = listOf("p", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "爬"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemain depan tembak tiga angka berhasil meraih skor.",
        targetHanzi = "前锋 远投 三分 球 顺利 得分 了 。",
        targetPinyin = "Qiánfēng yuǎntóu sānfēn qiú shùnlì défēn le .",
        wordChips = listOf("前锋:Qiánfēng", "远投:yuǎntóu", "三分:sānfēn", "球:qiú", "顺利:shùnlì", "得分:défēn", "了:le", "。:."),
        correctAnswer = "前锋,远投,三分,球,顺利,得分,了,。",
        illustrationRes = 0,
        audioToSpeak = "前锋队员在比赛最后三秒远投三分球顺利得分！"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 队 在 上 半场 成功 得分 。",
        targetPinyin = "Wǒmen duì zài shàng bànchǎng chénggōng défēn .",
        targetTranslation = "Tim kami sukses meraih skor di babak pertama.",
        correctAnswer = "Wǒmen duì zài shàng bànchǎng chénggōng défēn .\n我们 队 在 上 半场 成功 得分 。",
        options = listOf(
            "Wǒmen duì zài shàng bànchǎng chénggōng défēn .\n我们 队 在 上 半场 成功 得分 。",
            "Tāmen duì zài xià bànchǎng liánlián shīwù .\n他们 队 在 下 半场 连连 失误 。",
            "Duìfāng duì zài jiāshísài wánqiáng fángshǒu .\n对方 队 在 加时赛 顽强 防守 。"
        ),
        audioToSpeak = "我们队在上半场成功得分。"
    ),

    // 7. Soal 7: Pilihan Gambar (得分 -> meraih skor)
    Exercise(
        id = "u46_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得分",
        targetPinyin = "défēn",
        targetTranslation = "meraih skor",
        correctAnswer = "meraih skor",
        audioToSpeak = "得分",
        pictureOptions = listOf(
            PictureOption("u46_s3_p2_opt7_1", "meraih skor", "", R.drawable.ic_trophy_celebration, true),
            PictureOption("u46_s3_p2_opt7_2", "bola", "", R.drawable.ic_sport_soccer, false),
            PictureOption("u46_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u46_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (meraih skor -> défēn)
    Exercise(
        id = "u46_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih skor",
        sentenceWithBlank = "得分 (________)",
        targetHanzi = "得分",
        targetPinyin = "défēn",
        correctAnswer = "defen",
        keyboardKeys = listOf("d", "e", "f", "n", "a", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "得分"
    ),

    // 9. Soal 9: Susun Kalimat (Mendaki dua jam akhirnya sampai puncak.)
    Exercise(
        id = "u46_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendaki dua jam akhirnya sampai di puncak gunung.",
        targetHanzi = "爬 了 两 小时 终于 登上 山顶 。",
        targetPinyin = "Pá le liǎng xiǎoshí zhōngyú dēngshang shāndǐng .",
        wordChips = listOf("爬:Pá", "了:le", "两:liǎng", "小时:xiǎoshí", "终于:zhōngyú", "登上:dēngshang", "山顶:shāndǐng", "。:."),
        correctAnswer = "爬,了,两,小时,终于,登上,山顶,。",
        audioToSpeak = "爬了两个小时终于登上山顶。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mendaki & Skor)
    Exercise(
        id = "u46_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s3_p2_m10_1", "爬", "pá", "mendaki"),
            MatchPairItem("u46_s3_p2_m10_2", "得分", "défēn", "meraih poin"),
            MatchPairItem("u46_s3_p2_m3", "山顶", "shāndǐng", "puncak gunung"),
            MatchPairItem("u46_s3_p2_m4", "半场", "bànchǎng", "babak laga")
        )
    )
)
