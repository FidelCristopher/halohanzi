package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab31Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (见面 -> bertemu muka)
    Exercise(
        id = "u31_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        targetTranslation = "bertemu / jumpa muka",
        correctAnswer = "bertemu / jumpa muka",
        audioToSpeak = "见面",
        pictureOptions = listOf(
            PictureOption("u31_s5_p1_opt1", "bertemu / jumpa muka", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s5_p1_opt2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s5_p1_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u31_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kita sudah bertahun-tahun tidak saling bertemu.)
    Exercise(
        id = "u31_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita sudah bertahun-tahun tidak saling bertemu.",
        targetHanzi = "我们 已经 好几 年 没有 见面 了。",
        targetPinyin = "Wǒmen yǐjīng hǎojǐ nián méiyǒu jiànmiàn le.",
        wordChips = listOf("我们:wǒmen", "已经:yǐjīng", "好几:hǎojǐ", "年:nián", "没有:méiyǒu", "见面:jiànmiàn", "了。:le.", "照顾:zhàogù"),
        correctAnswer = "我们,已经,好几,年,没有,见面,了。",
        audioToSpeak = "我们已经好几年没有见面了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bertemu & Merawat)
    Exercise(
        id = "u31_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p1_m1", "见面", "jiànmiàn", "bertemu"),
            MatchPairItem("u31_s5_p1_m2", "照顾", "zhàogù", "merawat"),
            MatchPairItem("u31_s5_p1_m3", "已经", "yǐjīng", "sudah"),
            MatchPairItem("u31_s5_p1_m4", "好几年", "hǎojǐ nián", "bertahun-tahun")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bertemu -> jiànmiàn)
    Exercise(
        id = "u31_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertemu / tatap muka",
        sentenceWithBlank = "见面 (________)",
        targetHanzi = "见面",
        targetPinyin = "jiànmiàn",
        correctAnswer = "jianmian",
        keyboardKeys = listOf("j", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "见面"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu di rumah merawat bayi kecil dengan telaten.",
        targetHanzi = "母亲 在 家里 细心 照顾 小 宝宝。",
        targetPinyin = "Mǔqīn zài jiālǐ xìxīn zhàogù xiǎo bǎobao.",
        wordChips = listOf("母亲:mǔqīn", "在:zài", "家里:jiālǐ", "细心:xìxīn", "照顾:zhàogù", "小:xiǎo", "宝宝。:bǎobao.", "见面:jiànmiàn"),
        correctAnswer = "母亲,在,家里,细心,照顾,小,宝宝。",
        illustrationRes = 0,
        audioToSpeak = "母亲在家里细心照顾小宝宝。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 能 跟 你 见面 太 高兴 了 ！",
        targetPinyin = "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !",
        targetTranslation = "Senang sekali bisa bertemu denganmu hari ini!",
        correctAnswer = "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !\n今天 能 跟 你 见面 太 高兴 了 ！",
        options = listOf(
            "Jīntiān néng gēn nǐ jiànmiàn tài gāoxìng le !\n今天 能 跟 你 见面 太 高兴 了 ！",
            "Míngtiān néng gēn tā jiànmiàn tài kāixīn le !\n明天 能 跟 他 见面 太 开心 了 ！",
            "Wǒmen yǐjīng hǎojiǔ méi qù xuéxiào le !\n我们 已经 好久 没 去 学校 了 ！"
        ),
        audioToSpeak = "今天能跟你见面太高兴了！"
    ),

    // 7. Soal 7: Pilihan Gambar (照顾 -> merawat)
    Exercise(
        id = "u31_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照顾",
        targetPinyin = "zhàogù",
        targetTranslation = "merawat / menjaga",
        correctAnswer = "merawat / menjaga",
        audioToSpeak = "照顾",
        pictureOptions = listOf(
            PictureOption("u31_s5_p1_opt7_1", "merawat / menjaga", "", R.drawable.ic_fam_mother, true),
            PictureOption("u31_s5_p1_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s5_p1_opt7_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u31_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (merawat -> zhàogù)
    Exercise(
        id = "u31_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merawat / menjaga",
        sentenceWithBlank = "照顾 (________)",
        targetHanzi = "照顾",
        targetPinyin = "zhàogù",
        correctAnswer = "zhaogu",
        keyboardKeys = listOf("z", "h", "a", "o", "g", "u", "e", "i", "b", "d", "j", "l"),
        audioToSpeak = "照顾"
    ),

    // 9. Soal 9: Susun Kalimat (Kita harus merawat diri sendiri dengan baik.)
    Exercise(
        id = "u31_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menjaga diri sendiri dengan baik.",
        targetHanzi = "我们 一定 要 照顾 好 自己。",
        targetPinyin = "Wǒmen yídìng yào zhàogù hǎo zìjǐ.",
        wordChips = listOf("我们:wǒmen", "一定:yídìng", "要:yào", "照顾:zhàogù", "好:hǎo", "自己。:zìjǐ.", "别人:biérén"),
        correctAnswer = "我们,一定,要,照顾,好,自己。",
        audioToSpeak = "我们一定要照顾好自己。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bertemu & Merawat)
    Exercise(
        id = "u31_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p1_m10_1", "见面", "jiànmiàn", "bertemu"),
            MatchPairItem("u31_s5_p1_m10_2", "照顾", "zhàogù", "merawat"),
            MatchPairItem("u31_s5_p1_m10_3", "细心", "xìxīn", "teliti / telaten"),
            MatchPairItem("u31_s5_p1_m10_4", "自己", "zìjǐ", "diri sendiri")
        )
    )
)

val bab31Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (关心 -> peduli / perhatian)
    Exercise(
        id = "u31_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        targetTranslation = "peduli / perhatian",
        correctAnswer = "peduli / perhatian",
        audioToSpeak = "关心",
        pictureOptions = listOf(
            PictureOption("u31_s5_p2_opt1", "peduli / perhatian", "", R.drawable.ic_fam_family_group, true),
            PictureOption("u31_s5_p2_opt2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u31_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u31_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Guru sangat peduli pada kehidupan kita.)
    Exercise(
        id = "u31_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sangat peduli pada kehidupan kita.",
        targetHanzi = "老师 平时 非常 关心 大家 的 生活。",
        targetPinyin = "Lǎoshī píngshí fēicháng guānxīn dàjiā de shēnghuó.",
        wordChips = listOf("老师:lǎoshī", "平时:píngshí", "非常:fēicháng", "关心:guānxīn", "大家:dàjiā", "的:de", "生活。:shēnghuó.", "关系:guānxì"),
        correctAnswer = "老师,平时,非常,关心,大家,的,生活。",
        audioToSpeak = "老师平时非常关心大家的生活。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Perhatian & Relasi)
    Exercise(
        id = "u31_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p2_m1", "关心", "guānxīn", "perhatian / peduli"),
            MatchPairItem("u31_s5_p2_m2", "关系", "guānxì", "hubungan / relasi"),
            MatchPairItem("u31_s5_p2_m3", "平时", "píngshí", "hari-hari biasa"),
            MatchPairItem("u31_s5_p2_m4", "生活", "shēnghuó", "kehidupan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (perhatian -> guānxīn)
    Exercise(
        id = "u31_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perhatian / peduli",
        sentenceWithBlank = "关心 (________)",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        correctAnswer = "guanxin",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关心"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u31_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan dia dengan rekan kerjanya sangat baik.",
        targetHanzi = "他 和 同事 的 关系 非常 好。",
        targetPinyin = "Tā hé tóngshì de guānxì fēicháng hǎo.",
        wordChips = listOf("他:tā", "和:hé", "同事:tóngshì", "的:de", "关系:guānxì", "非常:fēicháng", "好。:hǎo.", "关心:guānxīn"),
        correctAnswer = "他,和,同事,的,关系,非常,好。",
        illustrationRes = 0,
        audioToSpeak = "他和同事的关系非常好。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u31_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 一 家 人 互相 关心 关爱。",
        targetPinyin = "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.",
        targetTranslation = "Satu keluarga mereka saling peduli dan saling menyayangi.",
        correctAnswer = "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.\n他们 一 家 人 互相 关心 关爱。",
        options = listOf(
            "Tāmen yì jiā rén hùxiāng guānxīn guān'ài.\n他们 一 家 人 互相 关心 关爱。",
            "Tāmen yì jiā rén hùxiāng zhàogù zhàogù.\n他们 一 家 人 互相 照顾 照顾。",
            "Tāmen liǎ de guānxì fēicháng búcuò .\n他们 俩 的 关系 非常 不错 。"
        ),
        audioToSpeak = "他们一家人互相关心关爱。"
    ),

    // 7. Soal 7: Pilihan Gambar (关系 -> hubungan / relasi)
    Exercise(
        id = "u31_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        targetTranslation = "hubungan / relasi",
        correctAnswer = "hubungan / relasi",
        audioToSpeak = "关系",
        pictureOptions = listOf(
            PictureOption("u31_s5_p2_opt7_1", "hubungan / relasi", "", R.drawable.ic_two_friends, true),
            PictureOption("u31_s5_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u31_s5_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u31_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hubungan -> guānxì)
    Exercise(
        id = "u31_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hubungan / relasi",
        sentenceWithBlank = "关系 (________)",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        correctAnswer = "guanxi",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关系"
    ),

    // 9. Soal 9: Susun Kalimat (Sangat berterima kasih atas perhatian Anda kepada saya.)
    Exercise(
        id = "u31_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sangat terima kasih atas perhatian Anda kepada saya.",
        targetHanzi = "非常 感谢 您 对 我 的 关心。",
        targetPinyin = "Fēicháng gǎnxiè nín duì wǒ de guānxīn.",
        wordChips = listOf("非常:fēicháng", "感谢:gǎnxiè", "您:nín", "对:duì", "我:wǒ", "的:de", "关心。:guānxīn.", "关系:guānxì"),
        correctAnswer = "非常,感谢,您,对,我,的,关心。",
        audioToSpeak = "非常感谢您对我的关心。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Relasi Bab 31)
    Exercise(
        id = "u31_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s5_p2_m10_1", "爱人", "àiren", "pasangan"),
            MatchPairItem("u31_s5_p2_m10_2", "结婚", "jiéhūn", "menikah"),
            MatchPairItem("u31_s5_p2_m10_3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u31_s5_p2_m10_4", "关系", "guānxì", "hubungan")
        )
    )
)
