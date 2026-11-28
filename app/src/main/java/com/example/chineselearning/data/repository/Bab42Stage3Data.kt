package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab42Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (决定 -> memutuskan)
    Exercise(
        id = "u42_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "决定",
        targetPinyin = "juédìng",
        targetTranslation = "memutuskan",
        correctAnswer = "memutuskan",
        audioToSpeak = "决定",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_opt1", "memutuskan", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s3_p1_opt2", "pimpinan", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u42_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Perusahaan memutuskan menerima sarannya.)
    Exercise(
        id = "u42_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan memutuskan menerima sarannya.",
        targetHanzi = "公司 最终 决定 采纳 他 的 建议 。",
        targetPinyin = "Gōngsī zuìzhōng juédìng cǎinà tā de jiànyì .",
        wordChips = listOf("公司:gōngsī", "最终:zuìzhōng", "决定:juédìng", "采纳:cǎinà", "他:tā", "的:de", "建议:jiànyì", "。:."),
        correctAnswer = "公司,最终,决定,采纳,他,的,建议,。",
        audioToSpeak = "经过慎重考虑，公司最终决定采纳他的建议。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memutuskan & Menyelesaikan)
    Exercise(
        id = "u42_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p1_m1", "决定", "juédìng", "memutuskan"),
            MatchPairItem("u42_s3_p1_m2", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u42_s3_p1_m3", "任务", "rènwu", "tugas dinas"),
            MatchPairItem("u42_s3_p1_m4", "提前", "tíqián", "lebih awal")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memutuskan -> juédìng)
    Exercise(
        id = "u42_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memutuskan",
        sentenceWithBlank = "决定 (________)",
        targetHanzi = "决定",
        targetPinyin = "juédìng",
        correctAnswer = "jueding",
        keyboardKeys = listOf("j", "u", "e", "d", "i", "n", "g", "a", "o", "b", "h", "l"),
        audioToSpeak = "决定"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim menyelesaikan tugas ini lebih awal.",
        targetHanzi = "团队 提前 完成 了 这 项 任务 。",
        targetPinyin = "Tuánduì tíqián wánchéng le zhè xiàng rènwu .",
        wordChips = listOf("团队:tuánduì", "提前:tíqián", "完成:wánchéng", "了:le", "这:zhè", "项:xiàng", "任务:rènwu", "。:."),
        correctAnswer = "团队,提前,完成,了,这,项,任务,。",
        illustrationRes = 0,
        audioToSpeak = "项目团队提前两天高质量完成了这项重要任务。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 决定 从 今天 开始 学习 汉语 。",
        targetPinyin = "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .",
        targetTranslation = "Saya memutuskan mulai hari ini belajar bahasa Mandarin.",
        correctAnswer = "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .\n我 决定 从 今天 开始 学习 汉语 。",
        options = listOf(
            "Wǒ juédìng cóng jīntiān kāishǐ xuéxí Hànyǔ .\n我 决定 从 今天 开始 学习 汉语 。",
            "Tā juédìng cóng míngtiān kāishǐ duànliàn shēntǐ .\n他 决定 从 明天 开始 锻炼 身体 。",
            "Dàjiā juédìng cóng xiàzhōu kāishǐ zhěnglǐ dàng'àn .\n大家 决定 从 下周 开始 整理 档案 。"
        ),
        audioToSpeak = "我决定从今天开始学习汉语。"
    ),

    // 7. Soal 7: Pilihan Gambar (完成 -> menyelesaikan)
    Exercise(
        id = "u42_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完成",
        targetPinyin = "wánchéng",
        targetTranslation = "menyelesaikan",
        correctAnswer = "menyelesaikan",
        audioToSpeak = "完成",
        pictureOptions = listOf(
            PictureOption("u42_s3_p1_opt7_1", "menyelesaikan", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s3_p1_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s3_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menyelesaikan -> wánchéng)
    Exercise(
        id = "u42_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan",
        sentenceWithBlank = "完成 (________)",
        targetHanzi = "完成",
        targetPinyin = "wánchéng",
        correctAnswer = "wancheng",
        keyboardKeys = listOf("w", "a", "n", "c", "h", "e", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "完成"
    ),

    // 9. Soal 9: Susun Kalimat (Dia tepat waktu menyelesaikan pekerjaan hari ini.)
    Exercise(
        id = "u42_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyelesaikan pekerjaan departemen hari ini tepat waktu.",
        targetHanzi = "他 按时 完成 了 今天的 部门 工作 。",
        targetPinyin = "Tā ànshí wánchéng le jīntiānde bùmén gōngzuò .",
        wordChips = listOf("他:tā", "按时:ànshí", "完成:wánchéng", "了:le", "今天的:jīntiānde", "部门:bùmén", "工作:gōngzuò", "。:."),
        correctAnswer = "他,按时,完成,了,今天的,部门,工作,。",
        audioToSpeak = "他按时完成了今天的部门工作。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Putus & Selesai)
    Exercise(
        id = "u42_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p1_m10_1", "决定", "juédìng", "keputusan"),
            MatchPairItem("u42_s3_p1_m10_2", "完成", "wánchéng", "menyelesaikan"),
            MatchPairItem("u42_s3_p1_m3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u42_s3_p1_m4", "团队", "tuánduì", "tim kerja")
        )
    )
)

val bab42Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (努力 -> berusaha keras)
    Exercise(
        id = "u42_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "努力",
        targetPinyin = "nǔlì",
        targetTranslation = "berusaha keras",
        correctAnswer = "berusaha keras",
        audioToSpeak = "努力",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_opt1", "berusaha keras", "", R.drawable.ic_work_busy, true),
            PictureOption("u42_s3_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s3_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u42_s3_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pekerjaan ini syarat bahasanya tinggi.)
    Exercise(
        id = "u42_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan ini menuntut kemampuan bahasa yang tinggi.",
        targetHanzi = "这 份 工作 对 语言 有 高 要求 。",
        targetPinyin = "Zhè fèn gōngzuò duì yǔyán yǒu gāo yāoqiú .",
        wordChips = listOf("这:zhè", "份:fèn", "工作:gōngzuò", "对:duì", "语言:yǔyán", "有:yǒu", "高:gāo", "要求:yāoqiú", "。:."),
        correctAnswer = "这,份,工作,对,语言,有,高,要求,。",
        audioToSpeak = "这份工作对应聘者的英语交流能力有很高要求。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Syarat & Berusaha)
    Exercise(
        id = "u42_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p2_m1", "要求", "yāoqiú", "syarat / tuntutan"),
            MatchPairItem("u42_s3_p2_m2", "努力", "nǔlì", "berusaha keras"),
            MatchPairItem("u42_s3_p2_m3", "岗位", "gǎngwèi", "posisi kerja"),
            MatchPairItem("u42_s3_p2_m4", "奋斗", "fèndòu", "berjuang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (syarat -> yāoqiú)
    Exercise(
        id = "u42_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syarat / tuntutan",
        sentenceWithBlank = "要求 (________)",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        correctAnswer = "yaoqiu",
        keyboardKeys = listOf("y", "a", "o", "q", "i", "u", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "要求"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kaum muda harus berusaha keras di posisinya.",
        targetHanzi = "年轻 人 应该 在 岗位 努力 工作 。",
        targetPinyin = "Niánqīng rén yīnggāi zài gǎngwèi nǔlì gōngzuò .",
        wordChips = listOf("年轻:niánqīng", "人:rén", "应该:yīnggāi", "在:zài", "岗位:gǎngwèi", "努力:nǔlì", "工作:gōngzuò", "。:."),
        correctAnswer = "年轻,人,应该,在,岗位,努力,工作,。",
        illustrationRes = 0,
        audioToSpeak = "年轻人应该立足本职岗位，努力奋斗拼搏。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 要求 同学 们 按时 到 教室 。",
        targetPinyin = "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .",
        targetTranslation = "Guru menuntut agar semua murid datang tepat waktu ke kelas.",
        correctAnswer = "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .\n老师 要求 同学 们 按时 到 教室 。",
        options = listOf(
            "Lǎoshī yāoqiú tóngxué men ànshí dào jiàoshì .\n老师 要求 同学 们 按时 到 教室 。",
            "Lǐngdǎo yāoqiú yuángōng men ànshí dào huìyìshì .\n领导 要求 员工 们 按时 到 会议室 。",
            "Jiàoliàn yāoqiú duìyuán men zhǔnshí dào tǐyùguǎn .\n教练 要求 队员 们 准时 到 体育馆 。"
        ),
        audioToSpeak = "老师要求同学们按时到教室。"
    ),

    // 7. Soal 7: Pilihan Gambar (要求 -> syarat / tuntutan)
    Exercise(
        id = "u42_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "要求",
        targetPinyin = "yāoqiú",
        targetTranslation = "syarat",
        correctAnswer = "syarat",
        audioToSpeak = "要求",
        pictureOptions = listOf(
            PictureOption("u42_s3_p2_opt7_1", "syarat", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s3_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s3_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berusaha keras -> nǔlì)
    Exercise(
        id = "u42_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha keras",
        sentenceWithBlank = "努力 (________)",
        targetHanzi = "努力",
        targetPinyin = "nǔlì",
        correctAnswer = "nuli",
        keyboardKeys = listOf("n", "u", "l", "i", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "努力"
    ),

    // 9. Soal 9: Susun Kalimat (Asalkan kita berusaha impian bisa terwujud.)
    Exercise(
        id = "u42_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Asalkan kita berusaha, cita-cita bisa terwujud.",
        targetHanzi = "只要 我们 努力 ， 梦想 就能 实现 。",
        targetPinyin = "Zhǐyào wǒmen nǔlì , mèngxiǎng jiùnéng shíxiàn .",
        wordChips = listOf("只要:zhǐyào", "我们:wǒmen", "努力:nǔlì", "，:,", "梦想:mèngxiǎng", "就能:jiùnéng", "实现:shíxiàn", "。:."),
        correctAnswer = "只要,我们,努力,，,梦想,就能,实现,。",
        audioToSpeak = "只要我们努力，梦想就能实现。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Syarat & Usaha)
    Exercise(
        id = "u42_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s3_p2_m10_1", "要求", "yāoqiú", "persyaratan"),
            MatchPairItem("u42_s3_p2_m10_2", "努力", "nǔlì", "rajin berusaha"),
            MatchPairItem("u42_s3_p2_m3", "梦想", "mèngxiǎng", "cita-cita"),
            MatchPairItem("u42_s3_p2_m4", "实现", "shíxiàn", "terwujud")
        )
    )
)
