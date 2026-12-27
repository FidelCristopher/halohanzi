package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage2Part1Exercises = listOf(
    Exercise(
        id = "u171_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "技能",
        targetPinyin = "jìnéng",
        targetTranslation = "keterampilan",
        correctAnswer = "keterampilan",
        audioToSpeak = "技能",
        pictureOptions = listOf(
            PictureOption("u171_s2_p1_opt1_1", "keterampilan", "", R.drawable.art_edu_study, true),
            PictureOption("u171_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "键",
        targetPinyin = "jiàn",
        targetTranslation = "tombol / tuts",
        correctAnswer = "tombol / tuts",
        audioToSpeak = "键",
        pictureOptions = listOf(
            PictureOption("u171_s2_p1_opt2_1", "tombol / tuts", "", R.drawable.art_pos_down, true),
            PictureOption("u171_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u171_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u171_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s2_p1_m3_1", "技能", "jìnéng", "keterampilan"),
            MatchPairItem("u171_s2_p1_m3_2", "键", "jiàn", "tombol / tuts"),
            MatchPairItem("u171_s2_p1_m3_3", "渐渐", "jiànjiàn", "lambat laun"),
            MatchPairItem("u171_s2_p1_m3_4", "键盘", "jiànpán", "papan ketik")
        )
    ),

    Exercise(
        id = "u171_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keterampilan",
        sentenceWithBlank = "技能 (________)",
        targetHanzi = "技能",
        targetPinyin = "jìnéng",
        correctAnswer = "jineng",
        keyboardKeys = listOf("j", "i", "n", "e", "g", "a", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "技能"
    ),

    Exercise(
        id = "u171_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tombol / tuts",
        sentenceWithBlank = "键 (________)",
        targetHanzi = "键",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "键"
    ),

    Exercise(
        id = "u171_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "掌握 一 门 实用 的 电脑 技能 非常 重要 。",
        targetPinyin = "Zhǎngwò yì mén shíyòng de diànnǎo jìnéng fēicháng zhòngyào .",
        targetTranslation = "Menguasai satu keterampilan komputer yang praktis sangatlah penting.",
        correctAnswer = "Menguasai satu keterampilan komputer yang praktis sangatlah penting.",
        audioToSpeak = "掌握一门实用的电脑技能非常重要。",
        options = listOf(
            "Menguasai satu keterampilan komputer yang praktis sangatlah penting.",
            "Tekan tombol hijau ini untuk menyalakan mesin.",
            "Lambat laun ia mulai terbiasa bekerja dari rumah.",
            "Papan ketik nirkabel ini sangat nyaman dipakai mengetik."
        )
    ),

    Exercise(
        id = "u171_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 按 一下 键盘 上 的 回车 键 。",
        targetPinyin = "Qǐng àn yíxià jiànpán shàng de huíchē jiàn .",
        targetTranslation = "Tolong tekan tombol Enter di papan ketik.",
        correctAnswer = "Tolong tekan tombol Enter di papan ketik.",
        illustrationRes = 0,
        audioToSpeak = "请按一下键盘上的回车键。",
        options = listOf(
            "Tolong tekan tombol Enter di papan ketik.",
            "Pelatihan ini membantu karyawan meningkatkan keterampilan kerja.",
            "Cuaca sore ini lambat laun menjadi lebih sejuk.",
            "Ia membeli papan ketik baru untuk komputernya."
        )
    ),

    Exercise(
        id = "u171_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin ikut kursus belajar keterampilan mengedit video.",
        targetHanzi = "我 想 报 班 学习 视频 剪辑 技能 。",
        targetPinyin = "Wǒ xiǎng bào bān xuéxí shìpín jiǎnjí jìnéng .",
        wordChips = listOf("我:Wǒ", "想:xiǎng", "报:bào", "班:bān", "学习:xuéxí", "视频:shìpín", "剪辑:jiǎnjí", "技能:jìnéng", "。:."),
        correctAnswer = "我,想,报,班,学习,视频,剪辑,技能,。",
        illustrationRes = 0,
        audioToSpeak = "我想报班学习视频剪辑技能。"
    ),

    Exercise(
        id = "u171_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tombol daya ini agak kurang berfungsi.",
        targetHanzi = "这 个 开关 键 有点 失灵 了 。",
        targetPinyin = "Zhè ge kāiguān jiàn yǒudiǎn shīlíng le .",
        wordChips = listOf("这:Zhè", "个:ge", "开关:kāiguān", "键:jiàn", "有点:yǒudiǎn", "失灵:shīlíng", "了:le", "。:."),
        correctAnswer = "这,个,开关,键,有点,失灵,了,。",
        audioToSpeak = "这个开关键有点失灵了。"
    ),

    Exercise(
        id = "u171_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terus meningkatkan keterampilan profesional baru bisa lebih berdaya saing.",
        targetHanzi = "不断 提升 专业 技能 才 能 更有 竞争力 。",
        targetPinyin = "Búduàn tíshēng zhuānyè jìnéng cái néng gèngyǒu jìngzhēnglì .",
        wordChips = listOf("不断:Búduàn", "提升:tíshēng", "专业:zhuānyè", "技能:jìnéng", "才:cái", "能:néng", "更有:gèngyǒu", "竞争力:jìngzhēnglì", "。:."),
        correctAnswer = "不断,提升,专业,技能,才,能,更有,竞争力,。",
        audioToSpeak = "不断提升专业技能才能更有竞争力。"
    )
)

val bab171Stage2Part2Exercises = listOf(
    Exercise(
        id = "u171_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渐渐",
        targetPinyin = "jiànjiàn",
        targetTranslation = "lambat laun",
        correctAnswer = "lambat laun",
        audioToSpeak = "渐渐",
        pictureOptions = listOf(
            PictureOption("u171_s2_p2_opt1_1", "lambat laun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u171_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u171_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "键盘",
        targetPinyin = "jiànpán",
        targetTranslation = "papan ketik",
        correctAnswer = "papan ketik",
        audioToSpeak = "键盘",
        pictureOptions = listOf(
            PictureOption("u171_s2_p2_opt2_1", "papan ketik", "", R.drawable.art_edu_notebook, true),
            PictureOption("u171_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u171_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s2_p2_m3_1", "技能", "jìnéng", "keterampilan"),
            MatchPairItem("u171_s2_p2_m3_2", "键", "jiàn", "tombol / tuts"),
            MatchPairItem("u171_s2_p2_m3_3", "渐渐", "jiànjiàn", "lambat laun"),
            MatchPairItem("u171_s2_p2_m3_4", "键盘", "jiànpán", "papan ketik")
        )
    ),

    Exercise(
        id = "u171_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lambat laun",
        sentenceWithBlank = "渐渐 (________)",
        targetHanzi = "渐渐",
        targetPinyin = "jiànjiàn",
        correctAnswer = "jianjian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "渐渐"
    ),

    Exercise(
        id = "u171_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "papan ketik",
        sentenceWithBlank = "键盘 (________)",
        targetHanzi = "键盘",
        targetPinyin = "jiànpán",
        correctAnswer = "jianpan",
        keyboardKeys = listOf("j", "i", "a", "n", "p", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "键盘"
    ),

    Exercise(
        id = "u171_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 一 段 时间 练习 ， 他 渐渐 熟练 了 。",
        targetPinyin = "Jīngguò yí duàn shíjiān liànxí , tā jiànjiàn shúliàn le .",
        targetTranslation = "Setelah berlatih beberapa waktu, ia lambat laun menjadi mahir.",
        correctAnswer = "Setelah berlatih beberapa waktu, ia lambat laun menjadi mahir.",
        audioToSpeak = "经过一段时间练习，他渐渐熟练了。",
        options = listOf(
            "Setelah berlatih beberapa waktu, ia lambat laun menjadi mahir.",
            "Papan ketik laptop saya kotor dan perlu dibersihkan.",
            "Keterampilan komunikasi sangat dibutuhkan di kantor.",
            "Tekan tombol spasi untuk menjeda video."
        )
    ),

    Exercise(
        id = "u171_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 款 机械 键盘 打字 声音 很 清脆 。",
        targetPinyin = "Zhè kuǎn jīxiè jiànpán dǎzì shēngyīn hěn qīngcuì .",
        targetTranslation = "Suara ketikan papan ketik mekanis ini sangat renyah.",
        correctAnswer = "Suara ketikan papan ketik mekanis ini sangat renyah.",
        illustrationRes = 0,
        audioToSpeak = "这款机械键盘打字声音很清脆。",
        options = listOf(
            "Suara ketikan papan ketik mekanis ini sangat renyah.",
            "Langit di luar lambat laun mulai gelap.",
            "Setiap pekerja perlu mempelajari keterampilan digital.",
            "Jangan tekan tombol merah itu sembarangan."
        )
    ),

    Exercise(
        id = "u171_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit lambat laun mulai gelap, ayo kita pulang.",
        targetHanzi = "天色 渐渐 暗 了 下来 ， 我们 回家 吧 。",
        targetPinyin = "Tiānsè jiànjiàn àn le xiàlái , wǒmen huíjiā ba .",
        wordChips = listOf("天色:Tiānsè", "渐渐:jiànjiàn", "暗:àn", "了:le", "下来:xiàlái", "，:,", "我们:wǒmen", "回家:huíjiā", "吧:ba", "。:."),
        correctAnswer = "天色,渐渐,暗,了,下来,，,我们,回家,吧,。",
        illustrationRes = 0,
        audioToSpeak = "天色渐渐暗了下来，我们回家吧。"
    ),

    Exercise(
        id = "u171_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berencana mengganti dengan papan ketik yang senyap.",
        targetHanzi = "我 打算 换 一 个 静音 的 键盘 。",
        targetPinyin = "Wǒ dǎsuàn huàn yí ge jìngyīn de jiànpán .",
        wordChips = listOf("我:Wǒ", "打算:dǎsuàn", "换:huàn", "一:yí", "个:ge", "静音:jìngyīn", "的:de", "键盘:jiànpán", "。:."),
        correctAnswer = "我,打算,换,一,个,静音,的,键盘,。",
        audioToSpeak = "我打算换一个静音的键盘。"
    ),

    Exercise(
        id = "u171_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek sekarang juga lambat laun bisa membayar pakai ponsel.",
        targetHanzi = "爷爷 现在 也 渐渐 学会 用 手机 付款 了 。",
        targetPinyin = "Yéye xiànzài yě jiànjiàn xuéhuì yòng shǒujī fùkuǎn le .",
        wordChips = listOf("爷爷:Yéye", "现在:xiànzài", "也:yě", "渐渐:jiànjiàn", "学会:xuéhuì", "用:yòng", "手机:shǒujī", "付款:fùkuǎn", "了:le", "。:."),
        correctAnswer = "爷爷,现在,也,渐渐,学会,用,手机,付款,了,。",
        audioToSpeak = "爷爷现在也渐渐学会用手机付款了。"
    )
)
