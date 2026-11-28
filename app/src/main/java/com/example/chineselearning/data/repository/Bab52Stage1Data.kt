package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab52Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (把 -> partikel disposisi)
    Exercise(
        id = "u52_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel bǎ",
        correctAnswer = "partikel bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_opt1", "partikel bǎ", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s1_p1_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Tolong bersihkan meja sampai rapi.)
    Exercise(
        id = "u52_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong rapikan dan bersihkan meja hingga bersih.",
        targetHanzi = "请 把 桌子 整理 擦拭 干净 。",
        targetPinyin = "Qǐng bǎ zhuōzi zhěnglǐ cāshì gānjìng .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "桌子:zhuōzi", "整理:zhěnglǐ", "擦拭:cāshì", "干净:gānjìng", "。:."),
        correctAnswer = "请,把,桌子,整理,擦拭,干净,。",
        audioToSpeak = "请你先把桌子上的各类实验仪器整理擦拭干净。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Disposisi 把 & Pasif 被)
    Exercise(
        id = "u52_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p1_m1", "把", "bǎ", "partikel disposisi"),
            MatchPairItem("u52_s1_p1_m2", "被", "bèi", "oleh (pasif)"),
            MatchPairItem("u52_s1_p1_m3", "整理", "zhěnglǐ", "merapikan"),
            MatchPairItem("u52_s1_p1_m4", "树枝", "shùzhī", "ranting pohon")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (partikel bǎ -> bǎ)
    Exercise(
        id = "u52_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel penanganan bǎ",
        sentenceWithBlank = "把 (________)",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        correctAnswer = "ba",
        keyboardKeys = listOf("b", "a", "e", "i", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "把"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepeda tak sengaja tertimpa dahan pohon jatuh.",
        targetHanzi = "自行车 不小心 被 树枝 砸伤 了 。",
        targetPinyin = "Zìxíngchē bùxiǎoxīn bèi shùzhī záshāng le .",
        wordChips = listOf("自行车:Zìxíngchē", "不小心:bùxiǎoxīn", "被:bèi", "树枝:shùzhī", "砸伤:záshāng", "了:le", "。:."),
        correctAnswer = "自行车,不小心,被,树枝,砸伤,了,。",
        illustrationRes = 0,
        audioToSpeak = "停放在树下的那辆自行车不小心被掉落的树枝砸伤了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这 本 作业 交到 办公室 。",
        targetPinyin = "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .",
        targetTranslation = "Tolong bawa buku tugas ini ke kantor.",
        correctAnswer = "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .\n请 把 这 本 作业 交到 办公室 。",
        options = listOf(
            "Qǐng bǎ zhè běn zuòyè jiāodào bàngōngshì .\n请 把 这 本 作业 交到 办公室 。",
            "Qǐng jiāng nà fèn bàobiǎo sòngdá huìyìshì .\n请 将 那 份 报表 送达 会议室 。",
            "Wù bǎ gāi fèn shìjuàn dìchéng yuèjuànchù .\n务 把 该 份 试卷 递呈 阅卷处 。"
        ),
        audioToSpeak = "请把这本作业交到办公室。"
    ),

    // 7. Soal 7: Pilihan Gambar (被 -> oleh penanda pasif)
    Exercise(
        id = "u52_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (pasif)",
        correctAnswer = "oleh (pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_opt7_1", "oleh (pasif)", "", R.drawable.art_body_face, true),
            PictureOption("u52_s1_p1_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u52_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (oleh penanda pasif -> bèi)
    Exercise(
        id = "u52_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh (penanda pasif)",
        sentenceWithBlank = "被 (________)",
        targetHanzi = "被",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "被"
    ),

    // 9. Soal 9: Susun Kalimat (Apel di meja sudah dimakan adik.)
    Exercise(
        id = "u52_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apel merah di meja telah dimakan oleh adik.",
        targetHanzi = "桌上 的 红 苹果 被 弟弟 吃 了 。",
        targetPinyin = "Zhuōshang de hóng píngguǒ bèi dìdi chī le .",
        wordChips = listOf("桌上:Zhuōshang", "的:de", "红:hóng", "苹果:píngguǒ", "被:bèi", "弟弟:dìdi", "吃:chī", "了:le", "。:."),
        correctAnswer = "桌上,的,红,苹果,被,弟弟,吃,了,。",
        audioToSpeak = "桌上的红苹果被弟弟吃了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman 把 & 被)
    Exercise(
        id = "u52_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p1_m10_1", "把", "bǎ", "disposisi objek"),
            MatchPairItem("u52_s1_p1_m10_2", "被", "bèi", "penanda pasif"),
            MatchPairItem("u52_s1_p1_m3", "苹果", "píngguǒ", "buah apel"),
            MatchPairItem("u52_s1_p1_m4", "作业", "zuòyè", "tugas sekolah")
        )
    )
)

val bab52Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (变成 -> berubah menjadi)
    Exercise(
        id = "u52_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        targetTranslation = "berubah jadi",
        correctAnswer = "berubah jadi",
        audioToSpeak = "变成",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_opt1", "berubah jadi", "", R.drawable.ic_nature_flower_bloom, true),
            PictureOption("u52_s1_p2_opt2", "jam", "", R.drawable.ic_calendar_clock, false),
            PictureOption("u52_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Gurun pasir berubah menjadi oase hijau.)
    Exercise(
        id = "u52_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat pengelolaan terpadu, padang pasir berubah jadi oase.",
        targetHanzi = "经过 治理 ， 沙漠 变成 了 绿洲 。",
        targetPinyin = "Jīngguò zhìlǐ , shāmò biànchéng le lǜzhōu .",
        wordChips = listOf("经过:Jīngguò", "治理:zhìlǐ", "，:,", "沙漠:shāmò", "变成:biànchéng", "了:le", "绿洲:lǜzhōu", "。:."),
        correctAnswer = "经过,治理,，,沙漠,变成,了,绿洲,。",
        audioToSpeak = "经过科学的综合治理，原本荒芜的沙漠变成了绿油油的林田。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menjadi & Memisahkan)
    Exercise(
        id = "u52_s1_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p2_m1", "变成", "biànchéng", "berubah menjadi"),
            MatchPairItem("u52_s1_p2_m2", "分开", "fēnkāi", "memisahkan / pisah"),
            MatchPairItem("u52_s1_p2_m3_1", "沙漠", "shāmò", "padang pasir"),
            MatchPairItem("u52_s1_p2_m4", "垃圾", "lājī", "sampah daur ulang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (berubah menjadi -> biànchéng)
    Exercise(
        id = "u52_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah menjadi / menjelma",
        sentenceWithBlank = "变成 (________)",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        correctAnswer = "biancheng",
        keyboardKeys = listOf("b", "i", "a", "n", "c", "h", "e", "g", "o", "u", "d", "j"),
        audioToSpeak = "变成"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong pisahkan aneka sampah saat membuang.",
        targetHanzi = "请 把 各类 生活 垃圾 分开 投放 。",
        targetPinyin = "Qǐng bǎ gèlèi shēnghuó lājī fēnkāi tóufàng .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "各类:gèlèi", "生活:shēnghuó", "垃圾:lājī", "分开:fēnkāi", "投放:tóufàng", "。:."),
        correctAnswer = "请,把,各类,生活,垃圾,分开,投放,。",
        illustrationRes = 0,
        audioToSpeak = "请大家把可回收生活垃圾与干垃圾仔细分开投放。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。",
        targetPinyin = "Máomáochóng jiànjiàn biànchéng le měilì de húdié .",
        targetTranslation = "Ulat perlahan berubah menjadi kupu-kupu cantik.",
        correctAnswer = "Máomáochóng jiànjiàn biànchéng le měilì de húdié .\n毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。",
        options = listOf(
            "Máomáochóng jiànjiàn biànchéng le měilì de húdié .\n毛毛虫 渐渐 变成 了 美丽 的 蝴蝶 。",
            "Chǒuxiǎoyā mànmàn tuìbiàn wéi gāoyǎ de tiān’é .\n丑小鸭 慢慢 蜕变 为 高雅 的 天鹅 。",
            "Xiǎokēdǒu qiāoqiāo shēngzhǎng chéng huópo de qīngwā .\n小蝌蚪 悄悄 生长 成 活泼 的 青蛙 。"
        ),
        audioToSpeak = "毛毛虫渐渐变成了美丽的蝴蝶。"
    ),

    // 7. Soal 7: Pilihan Gambar (分开 -> memisahkan)
    Exercise(
        id = "u52_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        targetTranslation = "memisahkan",
        correctAnswer = "memisahkan",
        audioToSpeak = "分开",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_opt7_1", "memisahkan", "", R.drawable.ic_edu_study, true),
            PictureOption("u52_s1_p2_opt7_2", "bunga", "", R.drawable.ic_nature_flower_bloom, false),
            PictureOption("u52_s1_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memisahkan -> fēnkāi)
    Exercise(
        id = "u52_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memisahkan / terpisah",
        sentenceWithBlank = "分开 (________)",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        correctAnswer = "fenkai",
        keyboardKeys = listOf("f", "e", "n", "k", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "分开"
    ),

    // 9. Soal 9: Susun Kalimat (Kita harus memisahkan kerja dan istirahat.)
    Exercise(
        id = "u52_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita semestinya memisahkan pekerjaan dengan istirahat.",
        targetHanzi = "我们 应该 把 工作 和 休息 分开 。",
        targetPinyin = "Wǒmen yīnggāi bǎ gōngzuò hé xiūxi fēnkāi .",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "把:bǎ", "工作:gōngzuò", "和:hé", "休息:xiūxi", "分开:fēnkāi", "。:."),
        correctAnswer = "我们,应该,把,工作,和,休息,分开,。",
        audioToSpeak = "我们应该把工作和休息分开。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menjadi & Terpisah)
    Exercise(
        id = "u52_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p2_m10_1", "变成", "biànchéng", "berubah menjadi"),
            MatchPairItem("u52_s1_p2_m10_2", "分开", "fēnkāi", "memisahkan"),
            MatchPairItem("u52_s1_p2_m3", "蝴蝶", "húdié", "kupu-kupu"),
            MatchPairItem("u52_s1_p2_m4", "工作", "gōngzuò", "pekerjaan")
        )
    )
)
