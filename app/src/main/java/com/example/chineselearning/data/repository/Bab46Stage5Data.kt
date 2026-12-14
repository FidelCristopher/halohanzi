package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab46Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (得到 -> meraih piala)
    Exercise(
        id = "u46_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        targetTranslation = "meraih",
        correctAnswer = "meraih",
        audioToSpeak = "得到",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_opt1", "meraih", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u46_s5_p1_opt2", "lari", "", R.drawable.art_sport_running, false),
            PictureOption("u46_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Lewat kerja keras dia mendapatkan piala juara.)
    Exercise(
        id = "u46_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lewat usaha keras, dia akhirnya mendapatkan piala juara.",
        targetHanzi = "通过 努力 ， 他 终于 得到 冠军 奖杯 。",
        targetPinyin = "Tōngguò nǔlì , tā zhōngyú dédào guànjūn jiǎngbēi .",
        wordChips = listOf("通过:Tōngguò", "努力:nǔlì", "，:,", "他:tā", "终于:zhōngyú", "得到:dédào", "冠军:guànjūn", "奖杯:jiǎngbēi", "。:."),
        correctAnswer = "通过,努力,，,他,终于,得到,冠军,奖杯,。",
        audioToSpeak = "经过不懈的奋斗，他终于得到了梦寐以求的冠军奖杯。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Meraih & Memperoleh)
    Exercise(
        id = "u46_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p1_m1", "得到", "dédào", "meraih / mendapatkan"),
            MatchPairItem("u46_s5_p1_m2", "得", "dé", "memperoleh (skor)"),
            MatchPairItem("u46_s5_p1_m3", "冠军", "guànjūn", "juara satu"),
            MatchPairItem("u46_s5_p1_m4", "一等奖", "yīděngjiǎng", "juara pertama")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mendapatkan -> dédào)
    Exercise(
        id = "u46_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih / mendapatkan",
        sentenceWithBlank = "得到 (________)",
        targetHanzi = "得到",
        targetPinyin = "dédào",
        correctAnswer = "dedao",
        keyboardKeys = listOf("d", "e", "a", "o", "i", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得到"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dalam pertandingan meraih juara pertama.",
        targetHanzi = "他 在 比赛 中 得 了 一等奖 。",
        targetPinyin = "Tā zài bǐsài zhōng dé le yīděngjiǎng .",
        wordChips = listOf("他:Tā", "在:zài", "比赛:bǐsài", "中:zhōng", "得:dé", "了:le", "一等奖:yīděngjiǎng", "。:."),
        correctAnswer = "他,在,比赛,中,得,了,一等奖,。",
        illustrationRes = 0,
        audioToSpeak = "他在全省中学生物理竞赛中荣得一等奖。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 努力 得到 了 大家 的 称赞 。",
        targetPinyin = "Tā de nǔlì dédào le dàjiā de chēngzàn .",
        targetTranslation = "Usaha kerasnya mendapatkan pujian dari semua orang.",
        correctAnswer = "Tā de nǔlì dédào le dàjiā de chēngzàn .\n他 的 努力 得到 了 大家 的 称赞 。",
        options = listOf(
            "Tā de nǔlì dédào le dàjiā de chēngzàn .\n他 的 努力 得到 了 大家 的 称赞 。",
            "Tā de biǎoxiàn yíngdé le píngwěi de kěndìng .\n她 的 表现 赢得 了 评委 的 肯定 。",
            "Tuánduì de pīnbó huànlái le guānzhòng de zhǎngshēng .\n团队 的 拼搏 换来 了 观众 的 掌声 。"
        ),
        audioToSpeak = "他的努力得到了大家的称赞。"
    ),

    // 7. Soal 7: Pilihan Gambar (得 -> memperoleh)
    Exercise(
        id = "u46_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "dé",
        targetTranslation = "memperoleh",
        correctAnswer = "memperoleh",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u46_s5_p1_opt7_1", "memperoleh", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u46_s5_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s5_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u46_s5_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (memperoleh -> dé)
    Exercise(
        id = "u46_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperoleh (skor)",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "dé",
        correctAnswer = "de",
        keyboardKeys = listOf("d", "e", "a", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得"
    ),

    // 9. Soal 9: Susun Kalimat (Tim kami di lomba memperoleh nilai sempurna.)
    Exercise(
        id = "u46_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tim kami dalam pertandingan memperoleh nilai sempurna.",
        targetHanzi = "我们 队 在 比赛 中 得 了 满分 。",
        targetPinyin = "Wǒmen duì zài bǐsài zhōng dé le mǎnfēn .",
        wordChips = listOf("我们:Wǒmen", "队:duì", "在:zài", "比赛:bǐsài", "中:zhōng", "得:dé", "了:le", "满分:mǎnfēn", "。:."),
        correctAnswer = "我们,队,在,比赛,中,得,了,满分,。",
        audioToSpeak = "我们队在比赛中得了满分。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Prestasi & Skor)
    Exercise(
        id = "u46_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p1_m10_1", "得到", "dédào", "mendapatkan"),
            MatchPairItem("u46_s5_p1_m10_2", "得", "dé", "memperoleh"),
            MatchPairItem("u46_s5_p1_m3", "满分", "mǎnfēn", "nilai sempurna"),
            MatchPairItem("u46_s5_p1_m4", "奖杯", "jiǎngbēi", "piala")
        )
    )
)

val bab46Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (有名 -> terkenal)
    Exercise(
        id = "u46_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        targetTranslation = "terkenal",
        correctAnswer = "terkenal",
        audioToSpeak = "有名",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_opt1", "terkenal", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u46_s5_p2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u46_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Atlet ini sangat terkenal di internasional.)
    Exercise(
        id = "u46_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Atlet ini di kancah internasional sangat terkenal.",
        targetHanzi = "这 位 运动员 在 国际 上 非常 有名 。",
        targetPinyin = "Zhè wèi yùndòngyuán zài guójì shang fēicháng yǒumíng .",
        wordChips = listOf("这:Zhè", "位:wèi", "运动员:yùndòngyuán", "在:zài", "国际:guójì", "上:shang", "非常:fēicháng", "有名:yǒumíng", "。:."),
        correctAnswer = "这,位,运动员,在,国际,上,非常,有名,。",
        audioToSpeak = "这位体操运动员在国际体坛上享有极高的知名度，非常有名。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Terkenal & Kuda)
    Exercise(
        id = "u46_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p2_m1", "有名", "yǒumíng", "terkenal / masyhur"),
            MatchPairItem("u46_s5_p2_m2", "马", "mǎ", "kuda"),
            MatchPairItem("u46_s5_p2_m3_1", "国际", "guójì", "internasional"),
            MatchPairItem("u46_s5_p2_m4", "草原", "cǎoyuán", "padang rumput")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (terkenal -> yǒumíng)
    Exercise(
        id = "u46_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / masyhur",
        sentenceWithBlank = "有名 (________)",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        correctAnswer = "youming",
        keyboardKeys = listOf("y", "o", "u", "m", "i", "n", "g", "a", "e", "b", "d", "h"),
        audioToSpeak = "有名"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u46_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penunggang kuda menunggang kuda berlari di padang rumput.",
        targetHanzi = "骑手 骑 着 骏 马 在 草原 奔跑 。",
        targetPinyin = "Qíshǒu qí zhe jùn mǎ zài cǎoyuán bēnpǎo .",
        wordChips = listOf("骑手:Qíshǒu", "骑:qí", "着:zhe", "骏:jùn", "马:mǎ", "在:zài", "草原:cǎoyuán", "奔跑:bēnpǎo", "。:."),
        correctAnswer = "骑手,骑,着,骏,马,在,草原,奔跑,。",
        illustrationRes = 0,
        audioToSpeak = "骑手骑着骏马在草原奔跑。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u46_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 所 体育 学校 在 全国 很 有名 。",
        targetPinyin = "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .",
        targetTranslation = "Sekolah olahraga ini sangat terkenal di seluruh negeri.",
        correctAnswer = "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .\n这 所 体育 学校 在 全国 很 有名 。",
        options = listOf(
            "Zhè suǒ tǐyù xuéxiào zài quánguó hěn yǒumíng .\n这 所 体育 学校 在 全国 很 有名 。",
            "Nà zuò zúqiú chǎngguǎn zài quánshì hěn zhīmíng .\n那 座 足球 场馆 在 全市 很 知名 。",
            "Zhèwèi tiàoshuǐ míngjiàng zài tǐtán hěn zhùmíng .\n这位 跳水 名将 在 体坛 很 著名 。"
        ),
        audioToSpeak = "这所体育学校在全国很有名。"
    ),

    // 7. Soal 7: Pilihan Gambar (马 -> kuda)
    Exercise(
        id = "u46_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        targetTranslation = "kuda",
        correctAnswer = "kuda",
        audioToSpeak = "马",
        pictureOptions = listOf(
            PictureOption("u46_s5_p2_opt7_1", "kuda", "", R.drawable.art_child_boy, true),
            PictureOption("u46_s5_p2_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u46_s5_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u46_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kuda -> mǎ)
    Exercise(
        id = "u46_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuda",
        sentenceWithBlank = "马 (________)",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "马"
    ),

    // 9. Soal 9: Susun Kalimat (Lari secepat kuda adalah target kami.)
    Exercise(
        id = "u46_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berlari secepat kuda adalah targetnya.",
        targetHanzi = "跑 得 像 马 一样 快 是 目标 。",
        targetPinyin = "Pǎo de xiàng mǎ yíyàng kuài shì mùbiāo .",
        wordChips = listOf("跑:Pǎo", "得:de", "像:xiàng", "马:mǎ", "一样:yíyàng", "快:kuài", "是:shì", "目标:mùbiāo", "。:."),
        correctAnswer = "跑,得,像,马,一样,快,是,目标,。",
        audioToSpeak = "跑得像马一样快是目标。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Olahraga & Kompetisi Bab 46)
    Exercise(
        id = "u46_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s5_p2_m10_1", "比赛", "bǐsài", "perlombaan"),
            MatchPairItem("u46_s5_p2_m10_2", "体育馆", "tǐyùguǎn", "gedung olahraga"),
            MatchPairItem("u46_s5_p2_m3", "有名", "yǒumíng", "terkenal"),
            MatchPairItem("u46_s5_p2_m4", "马", "mǎ", "kuda")
        )
    )
)
