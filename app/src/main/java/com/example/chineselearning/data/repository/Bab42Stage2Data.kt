package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab42Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (会议 -> rapat)
    Exercise(
        id = "u42_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        targetTranslation = "rapat",
        correctAnswer = "rapat",
        audioToSpeak = "会议",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_opt1", "rapat", "", R.drawable.ic_work_office_building, true),
            PictureOption("u42_s2_p1_opt2", "tugas", "", R.drawable.ic_work_clipboard_task, false),
            PictureOption("u42_s2_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s2_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Jam dua siang diadakan rapat darurat.)
    Exercise(
        id = "u42_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siang ini jam dua diadakan rapat penting.",
        targetHanzi = "今天 下午 两 点 召开 紧急 会议 。",
        targetPinyin = "Jīntiān xiàwǔ liǎng diǎn zhàokāi jǐnjí huìyì .",
        wordChips = listOf("今天:jīntiān", "下午:xiàwǔ", "两:liǎng", "点:diǎn", "召开:zhàokāi", "紧急:jǐnjí", "会议:huìyì", "。:."),
        correctAnswer = "今天,下午,两,点,召开,紧急,会议,。",
        audioToSpeak = "今天下午两点召开关于新项目的紧急会议。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rapat & Berapat)
    Exercise(
        id = "u42_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p1_m1", "会议", "huìyì", "rapat dinas"),
            MatchPairItem("u42_s2_p1_m2", "开会", "kāihuì", "mengadakan rapat"),
            MatchPairItem("u42_s2_p1_m3", "紧急", "jǐnjí", "darurat"),
            MatchPairItem("u42_s2_p1_m4", "讨论", "tǎolùn", "berdiskusi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (rapat -> huìyì)
    Exercise(
        id = "u42_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapat",
        sentenceWithBlank = "会议 (________)",
        targetHanzi = "会议",
        targetPinyin = "huìyì",
        correctAnswer = "huiyi",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "会议"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Para pimpinan sedang rapat diskusi di ruang rapat.",
        targetHanzi = "主管 们 正在 会议室 开会 讨论 。",
        targetPinyin = "Zhǔguǎn men zhèngzài huìyìshì kāihuì tǎolùn .",
        wordChips = listOf("主管:zhǔguǎn", "们:men", "正在:zhèngzài", "会议室:huìyìshì", "开会:kāihuì", "讨论:tǎolùn", "。:."),
        correctAnswer = "主管,们,正在,会议室,开会,讨论,。",
        illustrationRes = 0,
        audioToSpeak = "主管人员正在二楼的大会议室里开会讨论。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "全体 团队 成员 都 参加 了 会议 。",
        targetPinyin = "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .",
        targetTranslation = "Seluruh anggota tim menghadiri rapat.",
        correctAnswer = "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .\n全体 团队 成员 都 参加 了 会议 。",
        options = listOf(
            "Quántǐ tuánduì chéngyuán dōu cānjiā le huìyì .\n全体 团队 成员 都 参加 了 会议 。",
            "Quántǐ bùmén tóngshì dōu cānjiā le péixùn .\n全体 部门 同事 都 参加 了 培训 。",
            "Quántǐ yánfā yuángōng dōu cānjiā le kǎohé .\n全体 研发 员工 都 参加 了 考核 。"
        ),
        audioToSpeak = "全体团队成员都参加了会议。"
    ),

    // 7. Soal 7: Pilihan Gambar (开会 -> mengadakan rapat)
    Exercise(
        id = "u42_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开会",
        targetPinyin = "kāihuì",
        targetTranslation = "mengadakan rapat",
        correctAnswer = "mengadakan rapat",
        audioToSpeak = "开会",
        pictureOptions = listOf(
            PictureOption("u42_s2_p1_opt7_1", "mengadakan rapat", "", R.drawable.ic_work_office_building, true),
            PictureOption("u42_s2_p1_opt7_2", "manajer", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s2_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berapat -> kāihuì)
    Exercise(
        id = "u42_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadakan rapat",
        sentenceWithBlank = "开会 (________)",
        targetHanzi = "开会",
        targetPinyin = "kāihuì",
        correctAnswer = "kaihui",
        keyboardKeys = listOf("k", "a", "i", "h", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "开会"
    ),

    // 9. Soal 9: Susun Kalimat (Saat rapat tolong jangan melihat ponsel.)
    Exercise(
        id = "u42_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat rapat tolong jangan melihat ponsel.",
        targetHanzi = "开会 的 时候 请 不要 看 手机 。",
        targetPinyin = "Kāihuì de shíhou qǐng búyào kàn shǒujī .",
        wordChips = listOf("开会:kāihuì", "的:de", "时候:shíhou", "请:qǐng", "不要:búyào", "看:kàn", "手机:shǒujī", "。:."),
        correctAnswer = "开会,的,时候,请,不要,看,手机,。",
        audioToSpeak = "开会的时候请不要看手机。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rapat & Berapat)
    Exercise(
        id = "u42_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p1_m10_1", "会议", "huìyì", "rapat"),
            MatchPairItem("u42_s2_p1_m10_2", "开会", "kāihuì", "berapat"),
            MatchPairItem("u42_s2_p1_m3", "参加", "cānjiā", "menghadiri"),
            MatchPairItem("u42_s2_p1_m4", "手机", "shǒujī", "ponsel")
        )
    )
)

val bab42Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (同意 -> setuju)
    Exercise(
        id = "u42_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        targetTranslation = "setuju",
        correctAnswer = "setuju",
        audioToSpeak = "同意",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_opt1", "setuju", "", R.drawable.ic_handshake, true),
            PictureOption("u42_s2_p2_opt2", "manajer", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s2_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u42_s2_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Asalkan berusaha hal ini pasti akan sukses.)
    Exercise(
        id = "u42_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan berusaha, hal ini pasti akan berhasil.",
        targetHanzi = "只要 努力 ， 这 件 事 一定 会 成功 。",
        targetPinyin = "Zhǐyào nǔlì , zhè jiàn shì yídìng huì chénggōng .",
        wordChips = listOf("只要:zhǐyào", "努力:nǔlì", "，:,", "这:zhè", "件:jiàn", "事:shì", "一定:yídìng", "会:huì", "成功:chénggōng", "。:."),
        correctAnswer = "只要,努力,，,这,件,事,一定,会,成功,。",
        audioToSpeak = "只要大家共同努力，这件事情一定会圆满成功。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Akan/Bisa & Setuju)
    Exercise(
        id = "u42_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p2_m1", "会", "huì", "akan / bisa"),
            MatchPairItem("u42_s2_p2_m2", "同意", "tóngyì", "setuju"),
            MatchPairItem("u42_s2_p2_m3", "方案", "fāng'àn", "rancangan"),
            MatchPairItem("u42_s2_p2_m4", "成功", "chénggōng", "berhasil")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (akan/bisa -> huì)
    Exercise(
        id = "u42_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akan / bisa",
        sentenceWithBlank = "会 (________)",
        targetHanzi = "会",
        targetPinyin = "huì",
        correctAnswer = "hui",
        keyboardKeys = listOf("h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "会"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mayoritas orang setuju dengan rancangan baru ini.",
        targetHanzi = "大多数 人 都 同意 这个 创新 方案 。",
        targetPinyin = "Dàduōshù rén dōu tóngyì zhège chuàngxīn fāng'àn .",
        wordChips = listOf("大多数:dàduōshù", "人:rén", "都:dōu", "同意:tóngyì", "这个:zhège", "创新:chuàngxīn", "方案:fāng'àn", "。:."),
        correctAnswer = "大多数,人,都,同意,这个,创新,方案,。",
        illustrationRes = 0,
        audioToSpeak = "大多数与会人员都同意了这个创新的方案。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "领导 已经 同意 了 他 的 申请 。",
        targetPinyin = "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .",
        targetTranslation = "Pimpinan sudah menyetujui permohonannya.",
        correctAnswer = "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .\n领导 已经 同意 了 他 的 申请 。",
        options = listOf(
            "Lǐngdǎo yǐjīng tóngyì le tā de shēnqǐng .\n领导 已经 同意 了 他 的 申请 。",
            "Zhǔguǎn yǐjīng pīzhǔn le tā de jiàqī .\n主管 已经 批准 了 他 的 假期 。",
            "Jīnglǐ yǐjīng kěndìng le tā de yèjì .\n经理 已经 肯定 了 他 的 业绩 。"
        ),
        audioToSpeak = "领导已经同意了他的申请。"
    ),

    // 7. Soal 7: Pilihan Gambar (会 -> akan / bisa)
    Exercise(
        id = "u42_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "会",
        targetPinyin = "huì",
        targetTranslation = "akan / bisa",
        correctAnswer = "akan / bisa",
        audioToSpeak = "会",
        pictureOptions = listOf(
            PictureOption("u42_s2_p2_opt7_1", "akan / bisa", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s2_p2_opt7_2", "rekan", "", R.drawable.ic_two_friends, false),
            PictureOption("u42_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (setuju -> tóngyì)
    Exercise(
        id = "u42_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setuju / menyetujui",
        sentenceWithBlank = "同意 (________)",
        targetHanzi = "同意",
        targetPinyin = "tóngyì",
        correctAnswer = "tongyi",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "同意"
    ),

    // 9. Soal 9: Susun Kalimat (Semua orang setuju saran baik ini.)
    Exercise(
        id = "u42_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang menyatakan setuju saran baik ini.",
        targetHanzi = "大家 都 表示 同意 这个 好 建议 。",
        targetPinyin = "Dàjiā dōu biǎoshì tóngyì zhège hǎo jiànyì .",
        wordChips = listOf("大家:dàjiā", "都:dōu", "表示:biǎoshì", "同意:tóngyì", "这个:zhège", "好:hǎo", "建议:jiànyì", "。:."),
        correctAnswer = "大家,都,表示,同意,这个,好,建议,。",
        audioToSpeak = "大家都表示同意这个好建议。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Akan & Setuju)
    Exercise(
        id = "u42_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s2_p2_m10_1", "会", "huì", "bisa / akan"),
            MatchPairItem("u42_s2_p2_m10_2", "同意", "tóngyì", "setuju"),
            MatchPairItem("u42_s2_p2_m3", "领导", "lǐngdǎo", "pimpinan"),
            MatchPairItem("u42_s2_p2_m4", "建议", "jiànyì", "saran")
        )
    )
)
