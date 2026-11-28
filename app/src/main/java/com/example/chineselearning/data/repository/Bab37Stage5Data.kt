package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab37Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (街 -> jalan raya kota)
    Exercise(
        id = "u37_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街",
        targetPinyin = "jiē",
        targetTranslation = "jalan kota",
        correctAnswer = "jalan kota",
        audioToSpeak = "街",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_opt1", "jalan kota", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s5_p1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s5_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di jalan komersial ada kedai jajanan.)
    Exercise(
        id = "u37_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di jalan komersial ada banyak kedai jajanan tradisional.",
        targetHanzi = "商业 街 上 开 满 了 传统 小吃 店 。",
        targetPinyin = "Shāngyè jiē shang kāi mǎn le chuántǒng xiǎochī diàn .",
        wordChips = listOf("商业:shāngyè", "街:jiē", "上:shang", "开:kāi", "满:mǎn", "了:le", "传统:chuántǒng", "小吃:xiǎochī", "店:diàn", "。:."),
        correctAnswer = "商业,街,上,开,满,了,传统,小吃,店,。",
        audioToSpeak = "这条古老的商业街上开满了特色传统小吃店。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jalan Kota & Jalan Raya)
    Exercise(
        id = "u37_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p1_m1", "街", "jiē", "jalan kota"),
            MatchPairItem("u37_s5_p1_m2", "马路", "mǎlù", "jalan raya besar"),
            MatchPairItem("u37_s5_p1_m3", "斑马线", "bānmǎxiàn", "zebra cross"),
            MatchPairItem("u37_s5_p1_m4", "热闹", "rènao", "ramai meriah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jalan kota -> jiē)
    Exercise(
        id = "u37_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan kota",
        sentenceWithBlank = "街 (________)",
        targetHanzi = "街",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "街"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Murid menyeberang jalan harus lewat zebra cross.",
        targetHanzi = "学生 过 马路 一定 要 走 斑马线 。",
        targetPinyin = "Xuésheng guò mǎlù yídìng yào zǒu bānmǎxiàn .",
        wordChips = listOf("学生:xuésheng", "过:guò", "马路:mǎlù", "一定:yídìng", "要:yào", "走:zǒu", "斑马线:bānmǎxiàn", "。:."),
        correctAnswer = "学生,过,马路,一定,要,走,斑马线,。",
        illustrationRes = 0,
        audioToSpeak = "小学生过马路时一定要走人行横道线。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 门前 的 街道 非常 热闹 。",
        targetPinyin = "Xuéxiào ménqián de jiēdào fēicháng rènao .",
        targetTranslation = "Jalan di depan sekolah sangat ramai meriah.",
        correctAnswer = "Xuéxiào ménqián de jiēdào fēicháng rènao .\n学校 门前 的 街道 非常 热闹 。",
        options = listOf(
            "Xuéxiào ménqián de jiēdào fēicháng rènao .\n学校 门前 的 街道 非常 热闹 。",
            "Yīyuàn ménqián de jiēdào fēicháng ānjìng .\n医院 门前 的 街道 非常 安静 。",
            "Chēzhàn ménqián de jiēdào fēicháng kuānkuò .\n车站 门前 的 街道 非常 宽阔 。"
        ),
        audioToSpeak = "学校门前的街道非常热闹。"
    ),

    // 7. Soal 7: Pilihan Gambar (马路 -> jalan raya)
    Exercise(
        id = "u37_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马路",
        targetPinyin = "mǎlù",
        targetTranslation = "jalan raya",
        correctAnswer = "jalan raya",
        audioToSpeak = "马路",
        pictureOptions = listOf(
            PictureOption("u37_s5_p1_opt7_1", "jalan raya", "", R.drawable.ic_work_office_building, true),
            PictureOption("u37_s5_p1_opt7_2", "sekolah", "", R.drawable.ic_edu_school, false),
            PictureOption("u37_s5_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s5_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (jalan raya -> mǎlù)
    Exercise(
        id = "u37_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan raya",
        sentenceWithBlank = "马路 (________)",
        targetHanzi = "马路",
        targetPinyin = "mǎlù",
        correctAnswer = "malu",
        keyboardKeys = listOf("m", "a", "l", "u", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "马路"
    ),

    // 9. Soal 9: Susun Kalimat (Mobil di jalan raya berjalan sangat tertib.)
    Exercise(
        id = "u37_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil di jalan raya melaju sangat tertib.",
        targetHanzi = "马路 上 的 汽车 跑 得 很 有序 。",
        targetPinyin = "Mǎlù shang de qìchē pǎo de hěn yǒuxù .",
        wordChips = listOf("马路:mǎlù", "上:shang", "的:de", "汽车:qìchē", "跑:pǎo", "得:de", "很:hěn", "有序:yǒuxù", "。:."),
        correctAnswer = "马路,上,的,汽车,跑,得,很,有序,。",
        audioToSpeak = "马路上的汽车跑得很有序。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jalan Kota & Jalan Raya)
    Exercise(
        id = "u37_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p1_m10_1", "街", "jiē", "jalan kota"),
            MatchPairItem("u37_s5_p1_m10_2", "马路", "mǎlù", "jalan raya"),
            MatchPairItem("u37_s5_p1_m3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u37_s5_p1_m4", "小吃", "xiǎochī", "jajanan")
        )
    )
)

val bab37Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (路口 -> persimpangan jalan)
    Exercise(
        id = "u37_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        targetTranslation = "persimpangan jalan",
        correctAnswer = "persimpangan jalan",
        audioToSpeak = "路口",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_opt1", "persimpangan jalan", "", R.drawable.ic_pos_arrive, true),
            PictureOption("u37_s2_p2_opt2", "gedung", "", R.drawable.ic_work_office_building, false),
            PictureOption("u37_s5_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s5_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mobil rusak, supir menepikan di tepi jalan.)
    Exercise(
        id = "u37_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil rusak, pengemudi memarkir mobil di tepi jalan.",
        targetHanzi = "车 坏 了 ， 司机 把 车 停 在 路边 。",
        targetPinyin = "Chē huài le , sījī bǎ chē tíng zài lùbiān .",
        wordChips = listOf("车:chē", "坏:huài", "了:le", "，:,", "司机:sījī", "把:bǎ", "车:chē", "停:tíng", "在:zài", "路边:lùbiān", "。:."),
        correctAnswer = "车,坏,了,，,司机,把,车,停,在,路边,。",
        audioToSpeak = "车坏了，司机先把汽车平稳停在路边。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tepi Jalan & Persimpangan)
    Exercise(
        id = "u37_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p2_m1", "路边", "lùbiān", "pinggir / tepi jalan"),
            MatchPairItem("u37_s5_p2_m2", "路口", "lùkǒu", "persimpangan jalan"),
            MatchPairItem("u37_s5_p2_m3", "司机", "sījī", "supir / pengemudi"),
            MatchPairItem("u37_s5_p2_m4", "右转", "yòuzhuǎn", "belok kanan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tepi jalan -> lùbiān)
    Exercise(
        id = "u37_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggir / tepi jalan",
        sentenceWithBlank = "路边 (________)",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        correctAnswer = "lubian",
        keyboardKeys = listOf("l", "u", "b", "i", "a", "n", "e", "o", "d", "g", "h", "j"),
        audioToSpeak = "路边"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di persimpangan depan belok kanan bisa sampai.",
        targetHanzi = "在 前面 十字 路口 向 右 转 就 能 到 。",
        targetPinyin = "Zài qiánmiàn shízì lùkǒu xiàng yòu zhuǎn jiù néng dào .",
        wordChips = listOf("在:zài", "前面:qiánmiàn", "十字:shízì", "路口:lùkǒu", "向:xiàng", "右:yòu", "转:zhuǎn", "就:jiù", "能:néng", "到:dào", "。:."),
        correctAnswer = "在,前面,十字,路口,向,右,转,就,能,到,。",
        illustrationRes = 0,
        audioToSpeak = "在前面的十字路口向右转就能看到医院。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 红绿灯 路口 必须 遵守 规则 。",
        targetPinyin = "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .",
        targetTranslation = "Di persimpangan lampu lalu lintas harus taat aturan.",
        correctAnswer = "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .\n在 红绿灯 路口 必须 遵守 规则 。",
        options = listOf(
            "Zài hónglǜdēng lùkǒu bìxū zūnshǒu guīzé .\n在 红绿灯 路口 必须 遵守 规则 。",
            "Zài rénxínghéngdào xiànshang bìxū zhùyì ānquán .\n在 人行横道 线上 必须 注意 安全 。",
            "Zài gōnggòngqìchē zhàntái bìxū páiduì shàngchē .\n在 公共汽车 站台 必须 排队 上车 。"
        ),
        audioToSpeak = "在红绿灯路口必须遵守规则。"
    ),

    // 7. Soal 7: Pilihan Gambar (路边 -> pinggir jalan)
    Exercise(
        id = "u37_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路边",
        targetPinyin = "lùbiān",
        targetTranslation = "pinggir jalan",
        correctAnswer = "pinggir jalan",
        audioToSpeak = "路边",
        pictureOptions = listOf(
            PictureOption("u37_s5_p2_opt7_1", "pinggir jalan", "", R.drawable.art_fam_home, true),
            PictureOption("u37_s5_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s5_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s5_p2_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (persimpangan -> lùkǒu)
    Exercise(
        id = "u37_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "persimpangan jalan",
        sentenceWithBlank = "路口 (________)",
        targetHanzi = "路口",
        targetPinyin = "lùkǒu",
        correctAnswer = "lukou",
        keyboardKeys = listOf("l", "u", "k", "o", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "路口"
    ),

    // 9. Soal 9: Susun Kalimat (Di tepi jalan ditanami pohon hijau.)
    Exercise(
        id = "u37_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di pinggir jalan ditanami pohon-pohon yang hijau.",
        targetHanzi = "马路 边 上 种 满 了 绿 树 。",
        targetPinyin = "Mǎlù biān shang zhòng mǎn le lǜ shù .",
        wordChips = listOf("马路:mǎlù", "边:biān", "上:shang", "种:zhòng", "满:mǎn", "了:le", "绿:lǜ", "树:shù", "。:."),
        correctAnswer = "马路,边,上,种,满,了,绿,树,。",
        audioToSpeak = "马路边上种满了绿树。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Wilayah & Arah Bab 37)
    Exercise(
        id = "u37_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s5_p2_m10_1", "东方", "dōngfāng", "timur"),
            MatchPairItem("u37_s5_p2_m10_2", "南方", "nánfāng", "selatan"),
            MatchPairItem("u37_s5_p2_m3", "城市", "chéngshì", "kota"),
            MatchPairItem("u37_s5_p2_m4", "路口", "lùkǒu", "persimpangan jalan")
        )
    )
)
