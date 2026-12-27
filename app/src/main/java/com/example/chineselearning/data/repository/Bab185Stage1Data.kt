package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage1Part1Exercises = listOf(
    Exercise(
        id = "u185_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单一",
        targetPinyin = "dānyī",
        targetTranslation = "tunggal / monoton",
        correctAnswer = "tunggal / monoton",
        audioToSpeak = "单一",
        pictureOptions = listOf(
            PictureOption("u185_s1_p1_opt1_1", "tunggal / monoton", "", R.drawable.art_person_single, true),
            PictureOption("u185_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u185_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u185_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丰富多彩",
        targetPinyin = "fēngfùduōcǎi",
        targetTranslation = "kaya dan penuh warna",
        correctAnswer = "kaya dan penuh warna",
        audioToSpeak = "丰富多彩",
        pictureOptions = listOf(
            PictureOption("u185_s1_p1_opt2_1", "kaya dan penuh warna", "", R.drawable.art_hobby_painting, true),
            PictureOption("u185_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u185_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u185_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s1_p1_m3_1", "单一", "dānyī", "tunggal / monoton"),
            MatchPairItem("u185_s1_p1_m3_2", "丰富多彩", "fēngfùduōcǎi", "kaya dan penuh warna"),
            MatchPairItem("u185_s1_p1_m3_3", "富", "fù", "kaya / makmur"),
            MatchPairItem("u185_s1_p1_m3_4", "富有", "fùyǒu", "kaya akan / penuh dengan")
        )
    ),

    Exercise(
        id = "u185_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tunggal / monoton",
        sentenceWithBlank = "单一 (________)",
        targetHanzi = "单一",
        targetPinyin = "dānyī",
        correctAnswer = "danyi",
        keyboardKeys = listOf("d", "a", "n", "y", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "单一"
    ),

    Exercise(
        id = "u185_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaya dan penuh warna",
        sentenceWithBlank = "丰富多彩 (________)",
        targetHanzi = "丰富多彩",
        targetPinyin = "fēngfùduōcǎi",
        correctAnswer = "fengfuduocai",
        keyboardKeys = listOf("f", "e", "n", "g", "u", "d", "o", "c", "a", "i", "h", "s"),
        audioToSpeak = "丰富多彩"
    ),

    Exercise(
        id = "u185_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "饮食 不要 太 单一 ， 营养 均衡 才 健康 。",
        targetPinyin = "Yǐnshí búyào tài dānyī , yíngyǎng jūnhéng cái jiànkāng .",
        targetTranslation = "Pola makan jangan terlalu monoton, gizi seimbang baru sehat.",
        correctAnswer = "Pola makan jangan terlalu monoton, gizi seimbang baru sehat.",
        audioToSpeak = "饮食不要太单一，营养均衡才健康。",
        options = listOf(
            "Pola makan jangan terlalu monoton, gizi seimbang baru sehat.",
            "Kegiatan kampus mahasiswa sangat kaya dan penuh warna.",
            "Penduduk desa ini hidup makmur berkat pertanian modern.",
            "Pidatonya penuh dengan semangat dan inspirasi."
        )
    ),

    Exercise(
        id = "u185_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大学 里 的 社团 活动 非常 丰富多彩 。",
        targetPinyin = "Dàxué lǐ de shètuán huódòng fēicháng fēngfùduōcǎi .",
        targetTranslation = "Kegiatan klub di universitas sangat kaya dan penuh warna.",
        correctAnswer = "Kegiatan klub di universitas sangat kaya dan penuh warna.",
        illustrationRes = 0,
        audioToSpeak = "大学里的社团活动非常丰富多彩。",
        options = listOf(
            "Kegiatan klub di universitas sangat kaya dan penuh warna.",
            "Metode belajar yang monoton mudah membuat bosan.",
            "Ia selalu rendah hati meskipun keluarganya kaya.",
            "Kota ini kaya akan warisan seni dan arsitektur."
        )
    ),

    Exercise(
        id = "u185_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wahana permainan di taman ini agak monoton.",
        targetHanzi = "这个 公园 的 游乐 项目 比较 单一 。",
        targetPinyin = "Zhège gōngyuán de yóulè xiàngmù bǐjiào dānyī .",
        wordChips = listOf("这个:Zhège", "公园:gōngyuán", "的:de", "游乐:yóulè", "项目:xiàngmù", "比较:bǐjiào", "单一:dānyī", "。:."),
        correctAnswer = "这个,公园,的,游乐,项目,比较,单一,。",
        illustrationRes = 0,
        audioToSpeak = "这个公园的游乐项目比较单一。"
    ),

    Exercise(
        id = "u185_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga masa pensiunmu dijalani dengan kaya dan penuh warna.",
        targetHanzi = "希望 你 的 退休 生活 过 得 丰富多彩 。",
        targetPinyin = "Xīwàng nǐ de tuìxiū shēnghuó guò de fēngfùduōcǎi .",
        wordChips = listOf("希望:Xīwàng", "你:nǐ", "的:de", "退休:tuìxiū", "生活:shēnghuó", "过:guò", "得:de", "丰富多彩:fēngfùduōcǎi", "。:."),
        correctAnswer = "希望,你,的,退休,生活,过,得,丰富多彩,。",
        audioToSpeak = "希望你的退休生活过得丰富多彩。"
    ),

    Exercise(
        id = "u185_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita tidak boleh bergantung pada satu saluran tunggal untuk mendapat informasi.",
        targetHanzi = "我们 不能 依靠 单一 的 渠道 获取 信息 。",
        targetPinyin = "Wǒmen bùnéng yīkào dānyī de qúdào huòqǔ xìnxī .",
        wordChips = listOf("我们:Wǒmen", "不能:bùnéng", "依靠:yīkào", "单一:dānyī", "的:de", "渠道:qúdào", "获取:huòqǔ", "信息:xìnxī", "。:."),
        correctAnswer = "我们,不能,依靠,单一,的,渠道,获取,信息,。",
        audioToSpeak = "我们不能依靠单一的渠道获取信息。"
    )
)

val bab185Stage1Part2Exercises = listOf(
    Exercise(
        id = "u185_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "富",
        targetPinyin = "fù",
        targetTranslation = "kaya / makmur",
        correctAnswer = "kaya / makmur",
        audioToSpeak = "富",
        pictureOptions = listOf(
            PictureOption("u185_s1_p2_opt1_1", "kaya / makmur", "", R.drawable.art_etq_gift, true),
            PictureOption("u185_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u185_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "富有",
        targetPinyin = "fùyǒu",
        targetTranslation = "kaya akan / penuh dengan",
        correctAnswer = "kaya akan / penuh dengan",
        audioToSpeak = "富有",
        pictureOptions = listOf(
            PictureOption("u185_s1_p2_opt2_1", "kaya akan / penuh dengan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u185_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u185_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s1_p2_m3_1", "单一", "dānyī", "tunggal / monoton"),
            MatchPairItem("u185_s1_p2_m3_2", "丰富多彩", "fēngfùduōcǎi", "kaya dan penuh warna"),
            MatchPairItem("u185_s1_p2_m3_3", "富", "fù", "kaya / makmur"),
            MatchPairItem("u185_s1_p2_m3_4", "富有", "fùyǒu", "kaya akan / penuh dengan")
        )
    ),

    Exercise(
        id = "u185_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaya / makmur",
        sentenceWithBlank = "富 (________)",
        targetHanzi = "富",
        targetPinyin = "fù",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "富"
    ),

    Exercise(
        id = "u185_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaya akan / penuh dengan",
        sentenceWithBlank = "富有 (________)",
        targetHanzi = "富有",
        targetPinyin = "fùyǒu",
        correctAnswer = "fuyou",
        keyboardKeys = listOf("f", "u", "y", "o", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "富有"
    ),

    Exercise(
        id = "u185_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "勤劳 致 富 是 这 里 人们 一直 相信 的 道理 。",
        targetPinyin = "Qínláo zhì fù shì zhè lǐ rénmen yìzhí xiāngxìn de dàolǐ .",
        targetTranslation = "Kerja keras membawa kemakmuran adalah prinsip yang selalu diyakini warga di sini.",
        correctAnswer = "Kerja keras membawa kemakmuran adalah prinsip yang selalu diyakini warga di sini.",
        audioToSpeak = "勤劳致富是这里人们一直相信的道理。",
        options = listOf(
            "Kerja keras membawa kemakmuran adalah prinsip yang selalu diyakini warga di sini.",
            "Novel ini penuh dengan imajinasi yang memikat.",
            "Menu sarapan di hotel ini tidak monoton sama sekali.",
            "Kehidupan budaya di kota ini sangat berwarna."
        )
    ),

    Exercise(
        id = "u185_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 位 老师 讲课 非常 富有 感染力 。",
        targetPinyin = "Zhè wèi lǎoshī jiǎngkè fēicháng fùyǒu gǎnrǎnlì .",
        targetTranslation = "Guru ini mengajar dengan penuh daya tarik yang menginspirasi.",
        correctAnswer = "Guru ini mengajar dengan penuh daya tarik yang menginspirasi.",
        illustrationRes = 0,
        audioToSpeak = "这位老师讲课非常富有感染力。",
        options = listOf(
            "Guru ini mengajar dengan penuh daya tarik yang menginspirasi.",
            "Daerah pesisir ini terkenal makmur sejak dulu.",
            "Jangan memakai gaya bahasa yang terlalu monoton.",
            "Festival rakyat berlangsung sangat meriah dan penuh warna."
        )
    ),

    Exercise(
        id = "u185_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kaya secara batin lebih membuat orang bahagia daripada kaya materi.",
        targetHanzi = "精神 富有 比 物质 富有 更 让 人 快乐 。",
        targetPinyin = "Jīngshén fùyǒu bǐ wùzhì fùyǒu gèng ràng rén kuàilè .",
        wordChips = listOf("精神:Jīngshén", "富有:fùyǒu", "比:bǐ", "物质:wùzhì", "富有:fùyǒu", "更:gèng", "让:ràng", "人:rén", "快乐:kuàilè", "。:."),
        correctAnswer = "精神,富有,比,物质,富有,更,让,人,快乐,。",
        illustrationRes = 0,
        audioToSpeak = "精神富有比物质富有更让人快乐。"
    ),

    Exercise(
        id = "u185_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah seorang desainer yang sangat kaya akan kreativitas.",
        targetHanzi = "她 是 一 位 非常 富有 创造力 的 设计师 。",
        targetPinyin = "Tā shì yí wèi fēicháng fùyǒu chuàngzàolì de shèjìshī .",
        wordChips = listOf("她:Tā", "是:shì", "一:yí", "位:wèi", "非常:fēicháng", "富有:fùyǒu", "创造力:chuàngzàolì", "的:de", "设计师:shèjìshī", "。:."),
        correctAnswer = "她,是,一,位,非常,富有,创造力,的,设计师,。",
        audioToSpeak = "她是一位非常富有创造力的设计师。"
    ),

    Exercise(
        id = "u185_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua bekerja keras bersama, kehidupan makin lama makin makmur.",
        targetHanzi = "大家 一起 努力 ， 日子 越 过 越 富 了 。",
        targetPinyin = "Dàjiā yìqǐ nǔlì , rìzi yuè guò yuè fù le .",
        wordChips = listOf("大家:Dàjiā", "一起:yìqǐ", "努力:nǔlì", "，:,", "日子:rìzi", "越:yuè", "过:guò", "越:yuè", "富:fù", "了:le", "。:."),
        correctAnswer = "大家,一起,努力,，,日子,越,过,越,富,了,。",
        audioToSpeak = "大家一起努力，日子越过越富了。"
    )
)
