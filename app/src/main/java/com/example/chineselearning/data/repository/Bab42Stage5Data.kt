package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab42Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (名单 -> daftar nama)
    Exercise(
        id = "u42_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名单",
        targetPinyin = "míngdān",
        targetTranslation = "daftar nama",
        correctAnswer = "daftar nama",
        audioToSpeak = "名单",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_opt1", "daftar nama", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s5_p1_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s5_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u42_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kumpulkan semua PR sebelum kelas.)
    Exercise(
        id = "u42_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum kelas tolong kumpulkan semua PR.",
        targetHanzi = "上课 前 请 把 所有 作业 收齐 。",
        targetPinyin = "Shàngkè qián qǐng bǎ suǒyǒu zuòyè shōuqí .",
        wordChips = listOf("上课:shàngkè", "前:qián", "请:qǐng", "把:bǎ", "所有:suǒyǒu", "作业:zuòyè", "收齐:shōuqí", "。:."),
        correctAnswer = "上课,前,请,把,所有,作业,收齐,。",
        audioToSpeak = "请课代表在明天上课前把所有作业收齐。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menerima & Daftar Nama)
    Exercise(
        id = "u42_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p1_m1", "收", "shōu", "menerima / kumpul"),
            MatchPairItem("u42_s5_p1_m2", "名单", "míngdān", "daftar nama"),
            MatchPairItem("u42_s5_p1_m3", "正式", "zhèngshì", "resmi"),
            MatchPairItem("u42_s5_p1_m4", "公布", "gōngbù", "mengumumkan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menerima/kumpul -> shōu)
    Exercise(
        id = "u42_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima / kumpul",
        sentenceWithBlank = "收 (________)",
        targetHanzi = "收",
        targetPinyin = "shōu",
        correctAnswer = "shou",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "收"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daftar nama pemenang sudah resmi diumumkan.",
        targetHanzi = "获奖 人员 名单 已经 正式 公布 了 。",
        targetPinyin = "Huòjiǎng rényuán míngdān yǐjīng zhèngshì gōngbù le .",
        wordChips = listOf("获奖:huòjiǎng", "人员:rényuán", "名单:míngdān", "已经:yǐjīng", "正式:zhèngshì", "公布:gōngbù", "了:le", "。:."),
        correctAnswer = "获奖,人员,名单,已经,正式,公布,了,。",
        illustrationRes = 0,
        audioToSpeak = "获奖人员名单已经正式公布在公司官网上。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 已经 收到 了 你 发 的 文件 。",
        targetPinyin = "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .",
        targetTranslation = "Saya sudah menerima berkas yang kamu kirim.",
        correctAnswer = "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .\n我 已经 收到 了 你 发 的 文件 。",
        options = listOf(
            "Wǒ yǐjīng shōudào le nǐ fā de wénjiàn .\n我 已经 收到 了 你 发 的 文件 。",
            "Tā yǐjīng jiēdào le bùmén gěi de rènwu .\n他 已经 接到 了 部门 给 的 任务 。",
            "Dàjiā yǐjīng kàndào le gōngsī chū de tōngzhī .\n大家 已经 看到 了 公司 出 的 通知 。"
        ),
        audioToSpeak = "我已经收到了你发的文件。"
    ),

    // 7. Soal 7: Pilihan Gambar (收 -> menerima)
    Exercise(
        id = "u42_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收",
        targetPinyin = "shōu",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "收",
        pictureOptions = listOf(
            PictureOption("u42_s5_p1_opt7_1", "menerima", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s5_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (daftar nama -> míngdān)
    Exercise(
        id = "u42_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daftar nama",
        sentenceWithBlank = "名单 (________)",
        targetHanzi = "名单",
        targetPinyin = "míngdān",
        correctAnswer = "mingdan",
        keyboardKeys = listOf("m", "i", "n", "g", "d", "a", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "名单"
    ),

    // 9. Soal 9: Susun Kalimat (Konfirmasi apakah namamu ada di daftar nama.)
    Exercise(
        id = "u42_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong konfirmasi apakah namamu ada di daftar nama.",
        targetHanzi = "请 确认 名单 上 是否 有 你 。",
        targetPinyin = "Qǐng quèrèn míngdān shang shìfǒu yǒu nǐ .",
        wordChips = listOf("请:qǐng", "确认:quèrèn", "名单:míngdān", "上:shang", "是否:shìfǒu", "有:yǒu", "你:nǐ", "。:."),
        correctAnswer = "请,确认,名单,上,是否,有,你,。",
        audioToSpeak = "请确认名单上是否有你。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menerima & Daftar)
    Exercise(
        id = "u42_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p1_m10_1", "收", "shōu", "mengumpulkan"),
            MatchPairItem("u42_s5_p1_m10_2", "名单", "míngdān", "daftar nama"),
            MatchPairItem("u42_s5_p1_m3", "确认", "quèrèn", "memastikan"),
            MatchPairItem("u42_s5_p1_m4", "文件", "wénjiàn", "dokumen")
        )
    )
)

val bab42Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (员 -> staf / pegawai)
    Exercise(
        id = "u42_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员",
        targetPinyin = "yuán",
        targetTranslation = "pegawai",
        correctAnswer = "pegawai",
        audioToSpeak = "员",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_opt1", "pegawai", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u42_s5_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s5_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s5_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pelayan gedung tersenyum menyambut semua.)
    Exercise(
        id = "u42_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelayan gedung tersenyum menyambut semua orang.",
        targetHanzi = "大楼 的 服务员 微笑 着 迎接 大家 。",
        targetPinyin = "Dàlóu de fúwùyuán wēixiào zhe yíngjiē dàjiā .",
        wordChips = listOf("大楼:dàlóu", "的:de", "服务员:fúwùyuán", "微笑:wēixiào", "着:zhe", "迎接:yíngjiē", "大家:dàjiā", "。:."),
        correctAnswer = "大楼,的,服务员,微笑,着,迎接,大家,。",
        audioToSpeak = "这栋大楼里的服务员每天都微笑着迎接大家。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Staf & Menyelesaikan Masalah)
    Exercise(
        id = "u42_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p2_m1", "员", "yuán", "pegawai / staf"),
            MatchPairItem("u42_s5_p2_m2", "解决", "jiějué", "menyelesaikan"),
            MatchPairItem("u42_s5_p2_m3", "难题", "nántí", "soal sulit"),
            MatchPairItem("u42_s5_p2_m4", "齐心", "qíxīn", "kompak sehati")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (staf -> yuán)
    Exercise(
        id = "u42_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pegawai / staf",
        sentenceWithBlank = "员 (________)",
        targetHanzi = "员",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "员"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua kompak, segala kesulitan bisa diatasi.",
        targetHanzi = "大家 齐心 ， 一切 难题 都 能 解决 。",
        targetPinyin = "Dàjiā qíxīn , yíqiè nántí dōu néng jiějué .",
        wordChips = listOf("大家:dàjiā", "齐心:qíxīn", "，:,", "一切:yíqiè", "难题:nántí", "都:dōu", "能:néng", "解决:jiějué", "。:."),
        correctAnswer = "大家,齐心,，,一切,难题,都,能,解决,。",
        illustrationRes = 0,
        audioToSpeak = "只要大家齐心协力，一切技术难题都能解决。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 带领 团队 解决 了 这个 难题 。",
        targetPinyin = "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .",
        targetTranslation = "Manajer memimpin tim menyelesaikan kesulitan ini.",
        correctAnswer = "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .\n经理 带领 团队 解决 了 这个 难题 。",
        options = listOf(
            "Jīnglǐ dàilǐng tuánduì jiějué le zhège nántí .\n经理 带领 团队 解决 了 这个 难题 。",
            "Lǎoshī dàilǐng tóngxué gōngkè le zhè dào shìtí .\n老师 带领 同学 攻克 了 这 道 试题 。",
            "Duìzhǎng dàilǐng duìyuán yíngdé le zhè chǎng bǐsài .\n队长 带领 队员 赢得 了 这 场 比赛 。"
        ),
        audioToSpeak = "经理带领团队解决了这个难题。"
    ),

    // 7. Soal 7: Pilihan Gambar (解决 -> menyelesaikan)
    Exercise(
        id = "u42_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        targetTranslation = "menyelesaikan",
        correctAnswer = "menyelesaikan",
        audioToSpeak = "解决",
        pictureOptions = listOf(
            PictureOption("u42_s5_p2_opt7_1", "menyelesaikan", "", R.drawable.ic_work_no_problem, true),
            PictureOption("u42_s5_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s5_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u42_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menyelesaikan -> jiějué)
    Exercise(
        id = "u42_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan",
        sentenceWithBlank = "解决 (________)",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        correctAnswer = "jiejue",
        keyboardKeys = listOf("j", "i", "e", "u", "a", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "解决"
    ),

    // 9. Soal 9: Susun Kalimat (Cari cara yang cocok untuk menyelesaikan masalah.)
    Exercise(
        id = "u42_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harus mencari cara yang cocok untuk menyelesaikan.",
        targetHanzi = "要 找到 合适 的 方法 去 解决 。",
        targetPinyin = "Yào zhǎodào héshì de fāngfǎ qù jiějué .",
        wordChips = listOf("要:yào", "找到:zhǎodào", "合适:héshì", "的:de", "方法:fāngfǎ", "去:qù", "解决:jiějué", "。:."),
        correctAnswer = "要,找到,合适,的,方法,去,解决,。",
        audioToSpeak = "要找到合适的方法去解决。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kantor & Solusi Bab 42)
    Exercise(
        id = "u42_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s5_p2_m10_1", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u42_s5_p2_m10_2", "会议", "huìyì", "rapat"),
            MatchPairItem("u42_s5_p2_m3", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s5_p2_m4", "解决", "jiějué", "menyelesaikan")
        )
    )
)
