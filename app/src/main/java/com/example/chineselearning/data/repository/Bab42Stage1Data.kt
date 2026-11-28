package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab42Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (办公室 -> ruang kantor)
    Exercise(
        id = "u42_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_opt1", "ruang kantor", "", R.drawable.ic_work_office_building, true),
            PictureOption("u42_s1_p1_opt2", "rekan kerja", "", R.drawable.ic_two_friends, false),
            PictureOption("u42_s1_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Manajer di kantor membaca berkas.)
    Exercise(
        id = "u42_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer memeriksa berkas di kantor yang tenang.",
        targetHanzi = "经理 在 安静 的 办公室 看 文件 。",
        targetPinyin = "Jīnglǐ zài ānjìng de bàngōngshì kàn wénjiàn .",
        wordChips = listOf("经理:jīnglǐ", "在:zài", "安静:ānjìng", "的:de", "办公室:bàngōngshì", "看:kàn", "文件:wénjiàn", "。:."),
        correctAnswer = "经理,在,安静,的,办公室,看,文件,。",
        audioToSpeak = "经理正在安静的办公室里认真批阅文件。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kantor & Rekan Kerja)
    Exercise(
        id = "u42_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p1_m1", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s1_p1_m2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u42_s1_p1_m3", "安静", "ānjìng", "tenang"),
            MatchPairItem("u42_s1_p1_m4", "默契", "mòqì", "kompak serasi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kantor -> bàngōngshì)
    Exercise(
        id = "u42_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang kantor",
        sentenceWithBlank = "办公室 (________)",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        correctAnswer = "bangongshi",
        keyboardKeys = listOf("b", "a", "n", "g", "o", "s", "h", "i", "e", "u", "d", "j"),
        audioToSpeak = "办公室"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya dan rekan kerja sangat kompak bekerja sama.",
        targetHanzi = "我 和 部门 同事 配合 很 默契 。",
        targetPinyin = "Wǒ hé bùmén tóngshì pèihé hěn mòqì .",
        wordChips = listOf("我:wǒ", "和:hé", "部门:bùmén", "同事:tóngshì", "配合:pèihé", "很:hěn", "默契:mòqì", "。:."),
        correctAnswer = "我,和,部门,同事,配合,很,默契,。",
        illustrationRes = 0,
        audioToSpeak = "我和部门同事们平时配合得非常默契。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办公室 的 同事 们 都 很 热情 。",
        targetPinyin = "Bàngōngshì de tóngshì men dōu hěn rèqíng .",
        targetTranslation = "Rekan-rekan kantor semuanya sangat ramah.",
        correctAnswer = "Bàngōngshì de tóngshì men dōu hěn rèqíng .\n办公室 的 同事 们 都 很 热情 。",
        options = listOf(
            "Bàngōngshì de tóngshì men dōu hěn rèqíng .\n办公室 的 同事 们 都 很 热情 。",
            "Xuéxiào lǐ de lǎoshī men dōu hěn hé'ǎi .\n学校 里 的 老师 们 都 很 和蔼 。",
            "Yīyuàn lǐ de yīshēng men dōu hěn xìxīn .\n医院 里 的 医生 们 都 很 细心 。"
        ),
        audioToSpeak = "办公室的同事们都很热情。"
    ),

    // 7. Soal 7: Pilihan Gambar (同事 -> rekan kerja)
    Exercise(
        id = "u42_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s1_p1_opt7_1", "rekan kerja", "", R.drawable.ic_two_friends, true),
            PictureOption("u42_s1_p1_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (rekan kerja -> tóngshì)
    Exercise(
        id = "u42_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekan kerja",
        sentenceWithBlank = "同事 (________)",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "同事"
    ),

    // 9. Soal 9: Susun Kalimat (Dia berdiskusi proyek baru dengan rekan kerja.)
    Exercise(
        id = "u42_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang berdiskusi proyek baru dengan rekan kerja.",
        targetHanzi = "他 正 和 同事 讨论 新 项目 。",
        targetPinyin = "Tā zhèng hé tóngshì tǎolùn xīn xiàngmù .",
        wordChips = listOf("他:tā", "正:zhèng", "和:hé", "同事:tóngshì", "讨论:tǎolùn", "新:xīn", "项目:xiàngmù", "。:."),
        correctAnswer = "他,正,和,同事,讨论,新,项目,。",
        audioToSpeak = "他正和同事讨论新项目。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kantor & Rekan Kerja)
    Exercise(
        id = "u42_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p1_m10_1", "办公室", "bàngōngshì", "kantor"),
            MatchPairItem("u42_s1_p1_m10_2", "同事", "tóngshì", "rekan kerja"),
            MatchPairItem("u42_s1_p1_m3", "讨论", "tǎolùn", "berdiskusi"),
            MatchPairItem("u42_s1_p1_m4", "项目", "xiàngmù", "proyek")
        )
    )
)

val bab42Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (经理 -> manajer)
    Exercise(
        id = "u42_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        targetTranslation = "manajer",
        correctAnswer = "manajer",
        audioToSpeak = "经理",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_opt1", "manajer", "", R.drawable.ic_work_gentleman, true),
            PictureOption("u42_s1_p2_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Manajer memuji kinerja semua orang.)
    Exercise(
        id = "u42_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer bagian memuji performa kerja semua orang.",
        targetHanzi = "部门 经理 表扬 了 大家 的 表现 。",
        targetPinyin = "Bùmén jīnglǐ biǎoyáng le dàjiā de biǎoxiàn .",
        wordChips = listOf("部门:bùmén", "经理:jīnglǐ", "表扬:biǎoyáng", "了:le", "大家:dàjiā", "的:de", "表现:biǎoxiàn", "。:."),
        correctAnswer = "部门,经理,表扬,了,大家,的,表现,。",
        audioToSpeak = "部门经理在周会上表扬了大家的工作表现。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Manajer & Hari Kerja)
    Exercise(
        id = "u42_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p2_m1", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s1_p2_m2", "工作日", "gōngzuòrì", "hari kerja"),
            MatchPairItem("u42_s1_p2_m3", "表扬", "biǎoyáng", "memuji"),
            MatchPairItem("u42_s1_p2_m4", "正常", "zhèngcháng", "normal")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (manajer -> jīnglǐ)
    Exercise(
        id = "u42_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manajer",
        sentenceWithBlank = "经理 (________)",
        targetHanzi = "经理",
        targetPinyin = "jīnglǐ",
        correctAnswer = "jingli",
        keyboardKeys = listOf("j", "i", "n", "g", "l", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "经理"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bank beroperasi normal pada hari kerja resmi.",
        targetHanzi = "银行 在 法定 工作日 正常 营业 。",
        targetPinyin = "Yínháng zài fǎdìng gōngzuòrì zhèngcháng yíngyè .",
        wordChips = listOf("银行:yínháng", "在:zài", "法定:fǎdìng", "工作日:gōngzuòrì", "正常:zhèngcháng", "营业:yíngyè", "。:."),
        correctAnswer = "银行,在,法定,工作日,正常,营业,。",
        illustrationRes = 0,
        audioToSpeak = "银行在法定工作日正常办理各类柜台业务。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总 经理 签 了 这 份 合同 。",
        targetPinyin = "Zǒng jīnglǐ qiān le zhè fèn hétong .",
        targetTranslation = "Manajer umum telah menandatangani kontrak ini.",
        correctAnswer = "Zǒng jīnglǐ qiān le zhè fèn hétong .\n总 经理 签 了 这 份 合同 。",
        options = listOf(
            "Zǒng jīnglǐ qiān le zhè fèn hétong .\n总 经理 签 了 这 份 合同 。",
            "Fù jīnglǐ qiān le nà zhāng dānjù .\n副 经理 签 了 那 张 单据 。",
            "Lǎo lǐngdǎo zhǔn le zhè fèn jiàqī .\n老 领导 准 了 这 份 假期 。"
        ),
        audioToSpeak = "总经理签了这份合同。"
    ),

    // 7. Soal 7: Pilihan Gambar (工作日 -> hari kerja)
    Exercise(
        id = "u42_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        targetTranslation = "hari kerja",
        correctAnswer = "hari kerja",
        audioToSpeak = "工作日",
        pictureOptions = listOf(
            PictureOption("u42_s1_p2_opt7_1", "hari kerja", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s1_p2_opt7_2", "manajer", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s1_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u42_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hari kerja -> gōngzuòrì)
    Exercise(
        id = "u42_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari kerja",
        sentenceWithBlank = "工作日 (________)",
        targetHanzi = "工作日",
        targetPinyin = "gōngzuòrì",
        correctAnswer = "gongzuori",
        keyboardKeys = listOf("g", "o", "n", "z", "u", "r", "i", "a", "e", "b", "d", "h"),
        audioToSpeak = "工作日"
    ),

    // 9. Soal 9: Susun Kalimat (Senin sampai Jumat adalah hari kerja kami.)
    Exercise(
        id = "u42_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senin sampai Jumat adalah hari kerja kami.",
        targetHanzi = "周一 到 周五 是 我们 的 工作日 。",
        targetPinyin = "Zhōuyī dào zhōuwǔ shì wǒmen de gōngzuòrì .",
        wordChips = listOf("周一:zhōuyī", "到:dào", "周五:zhōuwǔ", "是:shì", "我们:wǒmen", "的:de", "工作日:gōngzuòrì", "。:."),
        correctAnswer = "周一,到,周五,是,我们,的,工作日,。",
        audioToSpeak = "周一到周五是我们的工作日。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Manajer & Hari Kerja)
    Exercise(
        id = "u42_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s1_p2_m10_1", "经理", "jīnglǐ", "manajer"),
            MatchPairItem("u42_s1_p2_m10_2", "工作日", "gōngzuòrì", "hari kerja"),
            MatchPairItem("u42_s1_p2_m3", "合同", "hétong", "kontrak"),
            MatchPairItem("u42_s1_p2_m4", "周一", "zhōuyī", "Senin")
        )
    )
)
