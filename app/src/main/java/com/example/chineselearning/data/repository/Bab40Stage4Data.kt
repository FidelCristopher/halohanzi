package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab40Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (字典 -> kamus karakter)
    Exercise(
        id = "u40_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字典",
        targetPinyin = "zìdiǎn",
        targetTranslation = "kamus",
        correctAnswer = "kamus",
        audioToSpeak = "字典",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_opt1", "kamus", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s4_p1_opt2", "papan tulis", "", R.drawable.art_edu_classroom, false),
            PictureOption("u40_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u40_s4_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ketemu huruf baru periksa kamus.)
    Exercise(
        id = "u40_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika menemui huruf baru bisa memeriksa kamus bahasa Mandarin.",
        targetHanzi = "遇到 生字 可以 查 汉语 字典 。",
        targetPinyin = "Yùdào shēngzì kěyǐ chá Hànyǔ zìdiǎn .",
        wordChips = listOf("遇到:yùdào", "生字:shēngzì", "可以:kěyǐ", "查:chá", "汉语:Hànyǔ", "字典:zìdiǎn", "。:."),
        correctAnswer = "遇到,生字,可以,查,汉语,字典,。",
        audioToSpeak = "遇到不认识的生字时，最好的办法是查汉语字典。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kamus & Papan Tulis)
    Exercise(
        id = "u40_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p1_m1", "字典", "zìdiǎn", "kamus karakter"),
            MatchPairItem("u40_s4_p1_m2", "黑板", "hēibǎn", "papan tulis hitam"),
            MatchPairItem("u40_s4_p1_m3", "生字", "shēngzì", "huruf baru"),
            MatchPairItem("u40_s4_p1_m4", "重点", "zhòngdiǎn", "poin penting")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kamus -> zìdiǎn)
    Exercise(
        id = "u40_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamus",
        sentenceWithBlank = "字典 (________)",
        targetHanzi = "字典",
        targetPinyin = "zìdiǎn",
        correctAnswer = "zidian",
        keyboardKeys = listOf("z", "i", "d", "a", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "字典"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menuliskan poin penting di papan tulis.",
        targetHanzi = "老师 在 黑板 上 写 下 了 重点 。",
        targetPinyin = "Lǎoshī zài hēibǎn shang xiě xià le zhòngdiǎn .",
        wordChips = listOf("老师:lǎoshī", "在:zài", "黑板:hēibǎn", "上:shang", "写:xiě", "下:xià", "了:le", "重点:zhòngdiǎn", "。:."),
        correctAnswer = "老师,在,黑板,上,写,下,了,重点,。",
        illustrationRes = 0,
        audioToSpeak = "老师在黑板上端正地写下了今天这节课的重点。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 字典 对 学习 汉语 很 有用 。",
        targetPinyin = "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .",
        targetTranslation = "Kamus ini sangat berguna untuk belajar bahasa Mandarin.",
        correctAnswer = "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .\n这 本 字典 对 学习 汉语 很 有用 。",
        options = listOf(
            "Zhè běn zìdiǎn duì xuéxí Hànyǔ hěn yǒuyòng .\n这 本 字典 对 学习 汉语 很 有用 。",
            "Nà běn cídiǎn duì tígāo cíhuì hěn yǒuxiào .\n那 本 词典 对 提高 词汇 很 有效 。",
            "Zhè bù zīliào duì liǎojiě lìshǐ hěn yǒuyì .\n这 部 资料 对 了解 历史 很 有益 。"
        ),
        audioToSpeak = "这本字典对学习汉语很有用。"
    ),

    // 7. Soal 7: Pilihan Gambar (黑板 -> papan tulis)
    Exercise(
        id = "u40_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        targetTranslation = "papan tulis",
        correctAnswer = "papan tulis",
        audioToSpeak = "黑板",
        pictureOptions = listOf(
            PictureOption("u40_s4_p1_opt7_1", "papan tulis", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s4_p1_opt7_2", "buku", "", R.drawable.art_edu_notebook, false),
            PictureOption("u40_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u40_s4_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (papan tulis -> hēibǎn)
    Exercise(
        id = "u40_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "papan tulis hitam",
        sentenceWithBlank = "黑板 (________)",
        targetHanzi = "黑板",
        targetPinyin = "hēibǎn",
        correctAnswer = "heiban",
        keyboardKeys = listOf("h", "e", "i", "b", "a", "n", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "黑板"
    ),

    // 9. Soal 9: Susun Kalimat (Tolong hapus papan tulis hingga bersih.)
    Exercise(
        id = "u40_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong murid-murid hapus papan tulis hingga bersih.",
        targetHanzi = "请 同学 把 黑板 擦 得 干干净净 。",
        targetPinyin = "Qǐng tóngxué bǎ hēibǎn cā de gāngānjìngjìng .",
        wordChips = listOf("请:qǐng", "同学:tóngxué", "把:bǎ", "黑板:hēibǎn", "擦:cā", "得:de", "干干净净:gāngānjìngjìng", "。:."),
        correctAnswer = "请,同学,把,黑板,擦,得,干干净净,。",
        audioToSpeak = "请同学把黑板擦得干干净净。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kamus & Papan Tulis)
    Exercise(
        id = "u40_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p1_m10_1", "字典", "zìdiǎn", "kamus"),
            MatchPairItem("u40_s4_p1_m10_2", "黑板", "hēibǎn", "papan tulis"),
            MatchPairItem("u40_s4_p1_m3", "有用", "yǒuyòng", "berguna"),
            MatchPairItem("u40_s4_p1_m4", "擦干净", "cā gānjìng", "menghapus bersih")
        )
    )
)

val bab40Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (作业 -> tugas PR)
    Exercise(
        id = "u40_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "作业",
        targetPinyin = "zuòyè",
        targetTranslation = "tugas PR",
        correctAnswer = "tugas PR",
        audioToSpeak = "作业",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_opt1", "tugas PR", "", R.drawable.art_edu_notebook, true),
            PictureOption("u40_s4_p2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s4_p2_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u40_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pulang ke rumah selesaikan tugas hari itu.)
    Exercise(
        id = "u40_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pulang ke rumah harus menyelesaikan tugas PR hari itu.",
        targetHanzi = "回家 后 要 认真 完成 当天 作业 。",
        targetPinyin = "Huíjiā hòu yào rènzhēn wánchéng dāngtiān zuòyè .",
        wordChips = listOf("回家:huíjiā", "后:hòu", "要:yào", "认真:rènzhēn", "完成:wánchéng", "当天:dāngtiān", "作业:zuòyè", "。:."),
        correctAnswer = "回家,后,要,认真,完成,当天,作业,。",
        audioToSpeak = "放学回到家后的第一件事就是认真完成当天的作业。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tugas PR & Mengulang)
    Exercise(
        id = "u40_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p2_m1", "作业", "zuòyè", "tugas PR"),
            MatchPairItem("u40_s4_p2_m2", "复习", "fùxí", "mengulang materi"),
            MatchPairItem("u40_s4_p2_m3", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u40_s4_p2_m4", "考试", "kǎoshì", "ujian")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tugas PR -> zuòyè)
    Exercise(
        id = "u40_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tugas PR",
        sentenceWithBlank = "作业 (________)",
        targetHanzi = "作业",
        targetPinyin = "zuòyè",
        correctAnswer = "zuoye",
        keyboardKeys = listOf("z", "u", "o", "y", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "作业"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u40_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ujian mengulang membantu menguatkan ingatan.",
        targetHanzi = "考 前 复习 能 帮 我们 巩固 记忆 。",
        targetPinyin = "Kǎo qián fùxí néng bāng wǒmen gǒnggù jìyì .",
        wordChips = listOf("考:kǎo", "前:qián", "复习:fùxí", "能:néng", "帮:bāng", "我们:wǒmen", "巩固:gǒnggù", "记忆:jìyì", "。:."),
        correctAnswer = "考,前,复习,能,帮,我们,巩固,记忆,。",
        illustrationRes = 0,
        audioToSpeak = "考前认真复习旧知识能够帮助我们巩固记忆。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u40_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 写 完 了 今天的 作业 。",
        targetPinyin = "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .",
        targetTranslation = "Saya sudah selesai menulis tugas PR hari ini.",
        correctAnswer = "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .\n我 已经 写 完 了 今天的 作业 。",
        options = listOf(
            "Wǒ yǐjīng xiě wán le jīntiānde zuòyè .\n我 已经 写 完 了 今天的 作业 。",
            "Tā yǐjīng fùxí shú le míngtiānde kèwén .\n他 已经 复习 熟 了 明天的 课文 。",
            "Dàjiā yǐjīng zhěnglǐ hǎo le gāngcáide shìjuàn .\n大家 已经 整理 好 了 刚才的 试卷 。"
        ),
        audioToSpeak = "我已经写完了今天的作业。"
    ),

    // 7. Soal 7: Pilihan Gambar (复习 -> mengulang pelajaran)
    Exercise(
        id = "u40_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复习",
        targetPinyin = "fùxí",
        targetTranslation = "mengulang pelajaran",
        correctAnswer = "mengulang pelajaran",
        audioToSpeak = "复习",
        pictureOptions = listOf(
            PictureOption("u40_s4_p2_opt7_1", "mengulang", "", R.drawable.art_edu_classroom, true),
            PictureOption("u40_s4_p2_opt7_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u40_s4_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u40_s4_p2_opt7_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mengulang -> fùxí)
    Exercise(
        id = "u40_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengulang pelajaran",
        sentenceWithBlank = "复习 (________)",
        targetHanzi = "复习",
        targetPinyin = "fùxí",
        correctAnswer = "fuxi",
        keyboardKeys = listOf("f", "u", "x", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "复习"
    ),

    // 9. Soal 9: Susun Kalimat (Setiap malam dia rajin mengulang pelajaran.)
    Exercise(
        id = "u40_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap malam dia tekun mengulang pelajaran.",
        targetHanzi = "他 每天 晚上 认真 复习 功课 。",
        targetPinyin = "Tā měitiān wǎnshang rènzhēn fùxí gōngkè .",
        wordChips = listOf("他:tā", "每天:měitiān", "晚上:wǎnshang", "认真:rènzhēn", "复习:fùxí", "功课:gōngkè", "。:."),
        correctAnswer = "他,每天,晚上,认真,复习,功课,。",
        audioToSpeak = "他每天晚上认真复习功课。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tugas & Mengulang)
    Exercise(
        id = "u40_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u40_s4_p2_m10_1", "作业", "zuòyè", "tugas PR"),
            MatchPairItem("u40_s4_p2_m10_2", "复习", "fùxí", "mengulang pelajaran"),
            MatchPairItem("u40_s4_p2_m3", "认真", "rènzhēn", "sungguh-sungguh"),
            MatchPairItem("u40_s4_p2_m4", "功课", "gōngkè", "pelajaran")
        )
    )
)
