package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab43Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (收到 -> menerima surat / paket)
    Exercise(
        id = "u43_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收到",
        targetPinyin = "shōudào",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "收到",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_opt1", "menerima", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u43_s4_p1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s4_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u43_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Saya sudah menerima dokumen yang kamu kirim.)
    Exercise(
        id = "u43_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya dengan lancar menerima dokumen yang kamu kirim.",
        targetHanzi = "我 顺利 收到 了 你 发 的 文件 。",
        targetPinyin = "Wǒ shùnlì shōudào le nǐ fā de wénjiàn .",
        wordChips = listOf("我:wǒ", "顺利:shùnlì", "收到:shōudào", "了:le", "你:nǐ", "发:fā", "的:de", "文件:wénjiàn", "。:."),
        correctAnswer = "我,顺利,收到,了,你,发,的,文件,。",
        audioToSpeak = "我已经顺利收到了你发过来的合同确认函。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menerima & Mendapat Perlakuan)
    Exercise(
        id = "u43_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p1_m1", "收到", "shōudào", "menerima paket"),
            MatchPairItem("u43_s4_p1_m2", "受到", "shòudào", "memperoleh sambutan"),
            MatchPairItem("u43_s4_p1_m3", "热烈", "rèliè", "hangat meriah"),
            MatchPairItem("u43_s4_p1_m4", "欢迎", "huānyíng", "sambutan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menerima -> shōudào)
    Exercise(
        id = "u43_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "收到 (________)",
        targetHanzi = "收到",
        targetPinyin = "shōudào",
        correctAnswer = "shoudao",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "收到"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru muda mendapatkan sambutan hangat dari semua murid.",
        targetHanzi = "年轻 教师 受到 全体 同学 的 欢迎 。",
        targetPinyin = "Niánqīng jiàoshī shòudào quántǐ tóngxué de huānyíng .",
        wordChips = listOf("年轻:niánqīng", "教师:jiàoshī", "受到:shòudào", "全体:quántǐ", "同学:tóngxué", "的:de", "欢迎:huānyíng", "。:."),
        correctAnswer = "年轻,教师,受到,全体,同学,的,欢迎,。",
        illustrationRes = 0,
        audioToSpeak = "年轻教师受到了全体学生的热烈欢迎。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 想法 受到 了 领导 的 支持 。",
        targetPinyin = "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .",
        targetTranslation = "Gagasan ini mendapatkan dukungan dari pimpinan.",
        correctAnswer = "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .\n这个 想法 受到 了 领导 的 支持 。",
        options = listOf(
            "Zhège xiǎngfǎ shòudào le lǐngdǎo de zhīchí .\n这个 想法 受到 了 领导 的 支持 。",
            "Zhèxiàng jiànyì dédào le tóngshì de zànshǎng .\n这项 建议 得到 了 同事 的 赞赏 。",
            "Nàge chéngguǒ yíngdé le hángyè de rènkě .\n那个 成果 赢得 了 行业 的 认可 。"
        ),
        audioToSpeak = "这个想法受到了领导的支持。"
    ),

    // 7. Soal 7: Pilihan Gambar (受到 -> memperoleh sambutan)
    Exercise(
        id = "u43_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        targetTranslation = "memperoleh sambutan",
        correctAnswer = "memperoleh sambutan",
        audioToSpeak = "受到",
        pictureOptions = listOf(
            PictureOption("u43_s4_p1_opt7_1", "memperoleh sambutan", "", R.drawable.ic_etq_welcome, true),
            PictureOption("u43_s4_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s4_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memperoleh perlakuan -> shòudào)
    Exercise(
        id = "u43_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh perlakuan",
        sentenceWithBlank = "受到 (________)",
        targetHanzi = "受到",
        targetPinyin = "shòudào",
        correctAnswer = "shoudao",
        keyboardKeys = listOf("s", "h", "o", "u", "d", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "受到"
    ),

    // 9. Soal 9: Susun Kalimat (Apakah kamu sudah menerima paket dari ibu?)
    Exercise(
        id = "u43_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu sudah menerima paket yang dikirim ibu?",
        targetHanzi = "你 收到 妈妈 寄来 的 包裹 了 吗 ？",
        targetPinyin = "Nǐ shōudào māma jìlái de bāoguǒ le ma ?",
        wordChips = listOf("你:nǐ", "收到:shōudào", "妈妈:māma", "寄来:jìlái", "的:de", "包裹:bāoguǒ", "了:le", "吗:ma", "？:?"),
        correctAnswer = "你,收到,妈妈,寄来,的,包裹,了,吗,？",
        audioToSpeak = "你收到妈妈寄来的包裹了吗？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menerima)
    Exercise(
        id = "u43_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p1_m10_1", "收到", "shōudào", "menerima surat"),
            MatchPairItem("u43_s4_p1_m10_2", "受到", "shòudào", "memperoleh"),
            MatchPairItem("u43_s4_p1_m3", "支持", "zhīchí", "dukungan"),
            MatchPairItem("u43_s4_p1_m4", "包裹", "bāoguǒ", "paket")
        )
    )
)

val bab43Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (关注 -> menaruh perhatian)
    Exercise(
        id = "u43_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关注",
        targetPinyin = "guānzhù",
        targetTranslation = "memperhatikan",
        correctAnswer = "memperhatikan",
        audioToSpeak = "关注",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_opt1", "memperhatikan", "", R.drawable.ic_comm_understand, true),
            PictureOption("u43_s4_p2_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u43_s4_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u43_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Dia dalam kerja tidak takut menanggung lelah.)
    Exercise(
        id = "u43_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia dalam pekerjaan tidak takut menanggung lelah.",
        targetHanzi = "他 在 工作 中 不 怕 受累 。",
        targetPinyin = "Tā zài gōngzuò zhōng bù pà shòulèi .",
        wordChips = listOf("他:tā", "在:zài", "工作:gōngzuò", "中:zhōng", "不:bù", "怕:pà", "受累:shòulèi", "。:."),
        correctAnswer = "他,在,工作,中,不,怕,受累,。",
        audioToSpeak = "他在工作中不怕吃苦受累。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menanggung & Menaruh Perhatian)
    Exercise(
        id = "u43_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p2_m1", "受", "shòu", "menderita / tahan"),
            MatchPairItem("u43_s4_p2_m2", "关注", "guānzhù", "memperhatikan"),
            MatchPairItem("u43_s4_p2_m3", "社会", "shèhuì", "masyarakat"),
            MatchPairItem("u43_s4_p2_m4", "发展", "fāzhǎn", "perkembangan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menanggung -> shòu)
    Exercise(
        id = "u43_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menderita / menanggung",
        sentenceWithBlank = "受 (________)",
        targetHanzi = "受",
        targetPinyin = "shòu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "受"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u43_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang menaruh perhatian pada perkembangan peristiwa ini.",
        targetHanzi = "大家 密切 关注 这 起 事件 的 发展 。",
        targetPinyin = "Dàjiā mìqiè guānzhù zhè qǐ shìjiàn de fāzhǎn .",
        wordChips = listOf("大家:dàjiā", "密切:mìqiè", "关注:guānzhù", "这:zhè", "起:qǐ", "事件:shìjiàn", "的:de", "发展:fāzhǎn", "。:."),
        correctAnswer = "大家,密切,关注,这,起,事件,的,发展,。",
        illustrationRes = 0,
        audioToSpeak = "社会各界都在密切关注着这起事件的发展。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u43_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 新 技术 受到 广泛 的 关注 。",
        targetPinyin = "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .",
        targetTranslation = "Teknologi baru ini mendapatkan perhatian yang luas.",
        correctAnswer = "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .\n这项 新 技术 受到 广泛 的 关注 。",
        options = listOf(
            "Zhèxiàng xīn jìshù shòudào guǎngfàn de guānzhù .\n这项 新 技术 受到 广泛 的 关注 。",
            "Nàxiàng xīn fāng'àn yǐnqǐ guǎngfàn de tàntǎo .\n那项 新 方案 引起 广泛 的 探讨 。",
            "Zhège xīn huàtí xīyǐn guǎngfàn de yìlùn .\n这个 新 话题 吸引 广泛 的 议论 。"
        ),
        audioToSpeak = "这项新技术受到广泛的关注。"
    ),

    // 7. Soal 7: Pilihan Gambar (受 -> menanggung beban)
    Exercise(
        id = "u43_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受",
        targetPinyin = "shòu",
        targetTranslation = "menanggung beban",
        correctAnswer = "menanggung beban",
        audioToSpeak = "受",
        pictureOptions = listOf(
            PictureOption("u43_s4_p2_opt7_1", "menanggung beban", "", R.drawable.ic_work_busy, true),
            PictureOption("u43_s4_p2_opt7_2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u43_s4_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u43_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memperhatikan -> guānzhù)
    Exercise(
        id = "u43_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperhatikan",
        sentenceWithBlank = "关注 (________)",
        targetHanzi = "关注",
        targetPinyin = "guānzhù",
        correctAnswer = "guanzhu",
        keyboardKeys = listOf("g", "u", "a", "n", "z", "h", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "关注"
    ),

    // 9. Soal 9: Susun Kalimat (Silakan ikuti akun resmi sekolah kami.)
    Exercise(
        id = "u43_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong semua orang mengikuti akun resmi sekolah kami.",
        targetHanzi = "请 大家 关注 我们 学校 的 官方 账号 。",
        targetPinyin = "Qǐng dàjiā guānzhù wǒmen xuéxiào de guānfāng zhànghào .",
        wordChips = listOf("请:qǐng", "大家:dàjiā", "关注:guānzhù", "我们:wǒmen", "学校:xuéxiào", "的:de", "官方:guānfāng", "账号:zhànghào", "。:."),
        correctAnswer = "请,大家,关注,我们,学校,的,官方,账号,。",
        audioToSpeak = "请大家关注我们学校的官方账号。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menanggung & Perhatian)
    Exercise(
        id = "u43_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s4_p2_m10_1", "受", "shòu", "menanggung"),
            MatchPairItem("u43_s4_p2_m10_2", "关注", "guānzhù", "memperhatikan"),
            MatchPairItem("u43_s4_p2_m3", "事件", "shìjiàn", "peristiwa"),
            MatchPairItem("u43_s4_p2_m4", "技术", "jìshù", "teknologi")
        )
    )
)
