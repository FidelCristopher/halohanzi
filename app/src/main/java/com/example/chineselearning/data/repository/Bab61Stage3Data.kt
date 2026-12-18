package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage3Part1Exercises = listOf(
    Exercise(
        id = "u61_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教育",
        targetPinyin = "jiàoyù",
        targetTranslation = "pendidikan",
        correctAnswer = "pendidikan",
        audioToSpeak = "教育",
        pictureOptions = listOf(
            PictureOption("u61_s3_p1_opt1_1", "pendidikan", "", R.drawable.art_edu_school, true),
            PictureOption("u61_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u61_s3_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s3_p1_opt1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u61_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pendidikan yang baik sangat menentukan masa depan anak-anak.",
        targetHanzi = "良好 的 教育 对 孩子 的 未来 很 重要",
        targetPinyin = "Liánghǎo de jiàoyù duì háizi de wèilái hěn zhòngyào",
        wordChips = listOf("良好:Liánghǎo", "的:de", "教育:jiàoyù", "对:duì", "孩子:háizi", "的:de", "未来:wèilái", "很:hěn", "重要:zhòngyào"),
        correctAnswer = "良好,的,教育,对,孩子,的,未来,很,重要",
        audioToSpeak = "良好的教育对孩子的未来很重要。"
    ),

    Exercise(
        id = "u61_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s3_p1_m3_1", "教育", "jiàoyù", "pendidikan / mendidik"),
            MatchPairItem("u61_s3_p1_m3_2", "课堂", "kètáng", "ruang kelas"),
            MatchPairItem("u61_s3_p1_m3_3", "气氛", "qìfēn", "suasana"),
            MatchPairItem("u61_s3_p1_m3_4", "活跃", "huóyuè", "aktif semarak")
        )
    ),

    Exercise(
        id = "u61_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendidikan",
        sentenceWithBlank = "教育 (________)",
        targetHanzi = "教育",
        targetPinyin = "jiàoyù",
        correctAnswer = "jiaoyu",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "u", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "教育"
    ),

    Exercise(
        id = "u61_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana diskusi di ruang kelas hari ini terasa sangat aktif.",
        targetHanzi = "今天 课堂 上 的 讨论 气氛 很 活跃",
        targetPinyin = "Jīntiān kètáng shang de tǎolùn qìfēn hěn huóyuè",
        wordChips = listOf("今天:Jīntiān", "课堂:kètáng", "上:shang", "的:de", "讨论:tǎolùn", "气氛:qìfēn", "很:hěn", "活跃:huóyuè"),
        correctAnswer = "今天,课堂,上,的,讨论,气氛,很,活跃",
        illustrationRes = 0,
        audioToSpeak = "今天课堂上的讨论气氛很活跃。"
    ),

    Exercise(
        id = "u61_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 课堂 上 我们 要 专心 听 老师 讲课",
        targetPinyin = "Zài kètáng shang wǒmen yào zhuānxīn tīng lǎoshī jiǎngkè",
        targetTranslation = "Di dalam ruang kelas kita harus menyimak penjelasan guru dengan fokus.",
        correctAnswer = "Zài kètáng shang wǒmen yào zhuānxīn tīng lǎoshī jiǎngkè\n在 课堂 上 我们 要 专心 听 老师 讲课",
        options = listOf(
            "Zài kètáng shang wǒmen yào zhuānxīn tīng lǎoshī jiǎngkè\n在 课堂 上 我们 要 专心 听 老师 讲课",
            "Zài gōngyuán lǐ yéye měitiān zǎochen liànxí tàijí\n在 公园 里 爷爷 每天 早晨 练习 太极",
            "Zài chāoshì lǐ māma mǎile xīnxiān shūcài shuǐguǒ\n在 超市 里 妈妈 买了 新鲜 蔬菜 水果"
        ),
        audioToSpeak = "在课堂上我们要专心听老师讲课。"
    ),

    Exercise(
        id = "u61_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课堂",
        targetPinyin = "kètáng",
        targetTranslation = "ruang kelas",
        correctAnswer = "ruang kelas",
        audioToSpeak = "课堂",
        pictureOptions = listOf(
            PictureOption("u61_s3_p1_opt7_1", "ruang kelas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u61_s3_p1_opt7_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u61_s3_p1_opt7_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s3_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u61_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ruang kelas",
        sentenceWithBlank = "课堂 (________)",
        targetHanzi = "课堂",
        targetPinyin = "kètáng",
        correctAnswer = "ketang",
        keyboardKeys = listOf("k", "e", "t", "a", "n", "g", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "课堂"
    ),

    Exercise(
        id = "u61_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua selalu mendidik kami agar bersikap jujur dan sopan.",
        targetHanzi = "父母 从小 教育 我们 要 诚实 有 礼貌",
        targetPinyin = "Fùmǔ cóngxiǎo jiàoyù wǒmen yào chéngshí yǒu lǐmào",
        wordChips = listOf("父母:Fùmǔ", "从小:cóngxiǎo", "教育:jiàoyù", "我们:wǒmen", "要:yào", "诚实:chéngshí", "有:yǒu", "礼貌:lǐmào"),
        correctAnswer = "父母,从小,教育,我们,要,诚实,有,礼貌",
        audioToSpeak = "父母从小教育我们要诚实有礼貌。"
    ),

    Exercise(
        id = "u61_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s3_p1_m10_1", "教育", "jiàoyù", "pendidikan"),
            MatchPairItem("u61_s3_p1_m10_2", "课堂", "kètáng", "ruang kelas"),
            MatchPairItem("u61_s3_p1_m10_3", "专心", "zhuānxīn", "fokus tekun"),
            MatchPairItem("u61_s3_p1_m10_4", "未来", "wèilái", "masa depan")
        )
    )
)

val bab61Stage3Part2Exercises = listOf(
    Exercise(
        id = "u61_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期",
        targetPinyin = "qī",
        targetTranslation = "periode edisi",
        correctAnswer = "periode edisi",
        audioToSpeak = "期",
        pictureOptions = listOf(
            PictureOption("u61_s3_p2_opt1_1", "periode edisi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u61_s3_p2_opt1_2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u61_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s3_p2_opt1_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u61_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Majalah kampus edisi terbaru ini memuat banyak artikel bermutu.",
        targetHanzi = "这 一期 校园 杂志 的 文章 很 精彩",
        targetPinyin = "Zhè yìqī xiàoyuán zázhì de wénzhāng hěn jīngcǎi",
        wordChips = listOf("这:Zhè", "一期:yìqī", "校园:xiàoyuán", "杂志:zázhì", "的:de", "文章:wénzhāng", "很:hěn", "精彩:jīngcǎi"),
        correctAnswer = "这,一期,校园,杂志,的,文章,很,精彩",
        audioToSpeak = "这一期校园杂志的文章很精彩。"
    ),

    Exercise(
        id = "u61_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s3_p2_m3_1", "期", "qī", "periode / edisi"),
            MatchPairItem("u61_s3_p2_m3_2", "期末", "qīmò", "akhir semester"),
            MatchPairItem("u61_s3_p2_m3_3", "杂志", "zázhì", "majalah"),
            MatchPairItem("u61_s3_p2_m3_4", "复习", "fùxí", "mengulas pelajaran")
        )
    ),

    Exercise(
        id = "u61_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "periode / edisi",
        sentenceWithBlank = "期 (________)",
        targetHanzi = "期",
        targetPinyin = "qī",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "期"
    ),

    Exercise(
        id = "u61_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ujian akhir semester segera tiba, semua siswa giat mengulas pelajaran.",
        targetHanzi = "期末 考试 快 到 了 大家 忙着 复习",
        targetPinyin = "Qīmò kǎoshì kuài dào le dàjiā mángzhe fùxí",
        wordChips = listOf("期末:Qīmò", "考试:kǎoshì", "快:kuài", "到:dào", "了:le", "大家:dàjiā", "忙着:mángzhe", "复习:fùxí"),
        correctAnswer = "期末,考试,快,到,了,大家,忙着,复习",
        illustrationRes = 0,
        audioToSpeak = "期末考试快到了，大家忙着复习。"
    ),

    Exercise(
        id = "u61_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "本 学期 期末 我们 需要 提交 论文",
        targetPinyin = "Běn xuéqī qīmò wǒmen xūyào tíjiāo lùnwén",
        targetTranslation = "Di akhir semester kami harus menyerahkan sebuah makalah penelitian.",
        correctAnswer = "Běn xuéqī qīmò wǒmen xūyào tíjiāo lùnwén\n本 学期 期末 我们 需要 提交 论文",
        options = listOf(
            "Běn xuéqī qīmò wǒmen xūyào tíjiāo lùnwén\n本 学期 期末 我们 需要 提交 论文",
            "Shàng gè zhōumò tāmen yìqǐ cānjiā dēngshān\n上 个 周末 他们 一起 参加 登山",
            "Míng tiān zǎochen hángbān yùjì zhǔnshí qǐfēi\n明 天 早晨 航班 预计 准时 起飞"
        ),
        audioToSpeak = "本学期期末我们需要提交论文。"
    ),

    Exercise(
        id = "u61_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期末",
        targetPinyin = "qīmò",
        targetTranslation = "akhir semester",
        correctAnswer = "akhir semester",
        audioToSpeak = "期末",
        pictureOptions = listOf(
            PictureOption("u61_s3_p2_opt7_1", "akhir semester", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u61_s3_p2_opt7_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u61_s3_p2_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s3_p2_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u61_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir semester",
        sentenceWithBlank = "期末 (________)",
        targetHanzi = "期末",
        targetPinyin = "qīmò",
        correctAnswer = "qimo",
        keyboardKeys = listOf("q", "i", "m", "o", "a", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "期末"
    ),

    Exercise(
        id = "u61_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelas pelatihan bahasa Mandarin periode ketiga akan dibuka bulan depan.",
        targetHanzi = "第三 期 汉语 培训班 下个月 开课",
        targetPinyin = "Dìsān qī Hànyǔ péixùnbān xiàgèyuè kāikè",
        wordChips = listOf("第三:Dìsān", "期:qī", "汉语:Hànyǔ", "培训班:péixùnbān", "下个月:xiàgèyuè", "开课:kāikè"),
        correctAnswer = "第三,期,汉语,培训班,下个月,开课",
        audioToSpeak = "第三期汉语培训班下个月开课。"
    ),

    Exercise(
        id = "u61_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s3_p2_m10_1", "教育", "jiàoyù", "pendidikan"),
            MatchPairItem("u61_s3_p2_m10_2", "课堂", "kètáng", "ruang kelas"),
            MatchPairItem("u61_s3_p2_m10_3", "期", "qī", "periode edisi"),
            MatchPairItem("u61_s3_p2_m10_4", "期末", "qīmò", "akhir semester")
        )
    )
)
