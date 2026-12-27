package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage3Part1Exercises = listOf(
    Exercise(
        id = "u176_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期间",
        targetPinyin = "qījiān",
        targetTranslation = "selama / periode",
        correctAnswer = "selama / periode",
        audioToSpeak = "期间",
        pictureOptions = listOf(
            PictureOption("u176_s3_p1_opt1_1", "selama / periode", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u176_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时差",
        targetPinyin = "shíchā",
        targetTranslation = "perbedaan waktu / jet lag",
        correctAnswer = "perbedaan waktu / jet lag",
        audioToSpeak = "时差",
        pictureOptions = listOf(
            PictureOption("u176_s3_p1_opt2_1", "perbedaan waktu / jet lag", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u176_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u176_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s3_p1_m3_1", "期间", "qījiān", "selama / periode"),
            MatchPairItem("u176_s3_p1_m3_2", "时差", "shíchā", "perbedaan waktu / jet lag"),
            MatchPairItem("u176_s3_p1_m3_3", "时代", "shídài", "era / zaman"),
            MatchPairItem("u176_s3_p1_m3_4", "时期", "shíqī", "masa / periode")
        )
    ),

    Exercise(
        id = "u176_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selama / periode",
        sentenceWithBlank = "期间 (________)",
        targetHanzi = "期间",
        targetPinyin = "qījiān",
        correctAnswer = "qijian",
        keyboardKeys = listOf("q", "i", "j", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "期间"
    ),

    Exercise(
        id = "u176_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan waktu / jet lag",
        sentenceWithBlank = "时差 (________)",
        targetHanzi = "时差",
        targetPinyin = "shíchā",
        correctAnswer = "shicha",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时差"
    ),

    Exercise(
        id = "u176_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 期间 ， 火车站 和 机场 都 特别 热闹 。",
        targetPinyin = "Chūnjié qījiān , huǒchēzhàn hé jīchǎng dōu tèbié rènao .",
        targetTranslation = "Selama liburan Imlek, stasiun kereta dan bandara sangat ramai.",
        correctAnswer = "Selama liburan Imlek, stasiun kereta dan bandara sangat ramai.",
        audioToSpeak = "春节期间，火车站和机场都特别热闹。",
        options = listOf(
            "Selama liburan Imlek, stasiun kereta dan bandara sangat ramai.",
            "Baru tiba di Eropa, saya masih menyesuaikan perbedaan waktu.",
            "Sekarang adalah era informasi yang serba cepat.",
            "Masa kuliah adalah kenangan terindah dalam hidup saya."
        )
    ),

    Exercise(
        id = "u176_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "刚 飞 到 伦敦 时 ， 我 花 了 两 天 倒 时差 。",
        targetPinyin = "Gāng fēi dào Lúndūn shí , wǒ huā le liǎng tiān dǎo shíchā .",
        targetTranslation = "Saat baru terbang ke London, saya butuh dua hari menyesuaikan jet lag.",
        correctAnswer = "Saat baru terbang ke London, saya butuh dua hari menyesuaikan jet lag.",
        illustrationRes = 0,
        audioToSpeak = "刚飞到伦敦时，我花了两天倒时差。",
        options = listOf(
            "Saat baru terbang ke London, saya butuh dua hari menyesuaikan jet lag.",
            "Selama ujian berlangsung, harap matikan ponsel Anda.",
            "Teknologi digital mengubah cara hidup di era modern.",
            "Perekonomian sedang berada pada masa pertumbuhan pesat."
        )
    ),

    Exercise(
        id = "u176_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama masa kuliah di luar negeri, ia belajar memasak sendiri.",
        targetHanzi = "在 留学 期间 ， 她 学会 了 自己 做饭 。",
        targetPinyin = "Zài liúxué qījiān , tā xuéhuì le zìjǐ zuòfàn .",
        wordChips = listOf("在:Zài", "留学:liúxué", "期间:qījiān", "，:,", "她:tā", "学会:xuéhuì", "了:le", "自己:zìjǐ", "做饭:zuòfàn", "。:."),
        correctAnswer = "在,留学,期间,，,她,学会,了,自己,做饭,。",
        illustrationRes = 0,
        audioToSpeak = "在留学期间，她学会了自己做饭。"
    ),

    Exercise(
        id = "u176_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Antara Beijing dan Jakarta ada perbedaan waktu satu jam.",
        targetHanzi = "北京 和 雅加达 之间 有 一 个 小时 的 时差 。",
        targetPinyin = "Běijīng hé Yǎjiādá zhījiān yǒu yí ge xiǎoshí de shíchā .",
        wordChips = listOf("北京:Běijīng", "和:hé", "雅加达:Yǎjiādá", "之间:zhījiān", "有:yǒu", "一:yí", "个:ge", "小时:xiǎoshí", "的:de", "时差:shíchā", "。:."),
        correctAnswer = "北京,和,雅加达,之间,有,一,个,小时,的,时差,。",
        audioToSpeak = "北京和雅加达之间有一个小时的时差。"
    ),

    Exercise(
        id = "u176_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap jaga ponsel tetap senyap selama rapat berlangsung.",
        targetHanzi = "请 在 会议 期间 保持 手机 静音 。",
        targetPinyin = "Qǐng zài huìyì qījiān bǎochí shǒujī jìngyīn .",
        wordChips = listOf("请:Qǐng", "在:zài", "会议:huìyì", "期间:qījiān", "保持:bǎochí", "手机:shǒujī", "静音:jìngyīn", "。:."),
        correctAnswer = "请,在,会议,期间,保持,手机,静音,。",
        audioToSpeak = "请在会议期间保持手机静音。"
    )
)

val bab176Stage3Part2Exercises = listOf(
    Exercise(
        id = "u176_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时代",
        targetPinyin = "shídài",
        targetTranslation = "era / zaman",
        correctAnswer = "era / zaman",
        audioToSpeak = "时代",
        pictureOptions = listOf(
            PictureOption("u176_s3_p2_opt1_1", "era / zaman", "", R.drawable.art_digi_internet, true),
            PictureOption("u176_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u176_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时期",
        targetPinyin = "shíqī",
        targetTranslation = "masa / periode",
        correctAnswer = "masa / periode",
        audioToSpeak = "时期",
        pictureOptions = listOf(
            PictureOption("u176_s3_p2_opt2_1", "masa / periode", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u176_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u176_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u176_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u176_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s3_p2_m3_1", "期间", "qījiān", "selama / periode"),
            MatchPairItem("u176_s3_p2_m3_2", "时差", "shíchā", "perbedaan waktu / jet lag"),
            MatchPairItem("u176_s3_p2_m3_3", "时代", "shídài", "era / zaman"),
            MatchPairItem("u176_s3_p2_m3_4", "时期", "shíqī", "masa / periode")
        )
    ),

    Exercise(
        id = "u176_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "era / zaman",
        sentenceWithBlank = "时代 (________)",
        targetHanzi = "时代",
        targetPinyin = "shídài",
        correctAnswer = "shidai",
        keyboardKeys = listOf("s", "h", "i", "d", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时代"
    ),

    Exercise(
        id = "u176_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa / periode",
        sentenceWithBlank = "时期 (________)",
        targetHanzi = "时期",
        targetPinyin = "shíqī",
        correctAnswer = "shiqi",
        keyboardKeys = listOf("s", "h", "i", "q", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "时期"
    ),

    Exercise(
        id = "u176_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "互联网 时代 让 获取 知识 变得 前所未有 地 容易 。",
        targetPinyin = "Hùliánwǎng shídài ràng huòqǔ zhīshi biànde qiánsuǒwèiyǒu de róngyì .",
        targetTranslation = "Era internet membuat akses pengetahuan menjadi jauh lebih mudah dari sebelumnya.",
        correctAnswer = "Era internet membuat akses pengetahuan menjadi jauh lebih mudah dari sebelumnya.",
        audioToSpeak = "互联网时代让获取知识变得前所未有地容易。",
        options = listOf(
            "Era internet membuat akses pengetahuan menjadi jauh lebih mudah dari sebelumnya.",
            "Anak-anak pada masa pertumbuhan membutuhkan gizi seimbang.",
            "Selama musim panas, taman air ini buka sampai malam.",
            "Perbedaan waktu membuat kami harus mencari jam rapat yang pas."
        )
    ),

    Exercise(
        id = "u176_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 瓷器 是 宋代 时期 的 珍贵 文物 。",
        targetPinyin = "Zhè jiàn cíqì shì Sòngdài shíqī de zhēnguì wénwù .",
        targetTranslation = "Porselen ini adalah benda bersejarah berharga dari masa Dinasti Song.",
        correctAnswer = "Porselen ini adalah benda bersejarah berharga dari masa Dinasti Song.",
        illustrationRes = 0,
        audioToSpeak = "这件瓷器是宋代时期的珍贵文物。",
        options = listOf(
            "Porselen ini adalah benda bersejarah berharga dari masa Dinasti Song.",
            "Kita harus terus belajar agar tidak tertinggal oleh era baru.",
            "Selama masa magang, ia belajar banyak hal praktis.",
            "Ia belum terbiasa dengan perbedaan waktu di kota baru."
        )
    ),

    Exercise(
        id = "u176_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita sedang hidup di era perkembangan teknologi yang sangat pesat.",
        targetHanzi = "我们 正 生活 在 一 个 科技 飞速 发展 的 时代 。",
        targetPinyin = "Wǒmen zhèng shēnghuó zài yí ge kējì fēisù fāzhǎn de shídài .",
        wordChips = listOf("我们:Wǒmen", "正:zhèng", "生活:shēnghuó", "在:zài", "一:yí", "个:ge", "科技:kējì", "飞速:fēisù", "发展:fāzhǎn", "的:de", "时代:shídài", "。:."),
        correctAnswer = "我们,正,生活,在,一,个,科技,飞速,发展,的,时代,。",
        illustrationRes = 0,
        audioToSpeak = "我们正生活在一个科技飞速发展的时代。"
    ),

    Exercise(
        id = "u176_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada masa kuliah saya berkenalan dengan banyak teman yang sepemikiran.",
        targetHanzi = "大学 时期 我 结识 了 很多 志同道合 的 朋友 。",
        targetPinyin = "Dàxué shíqī wǒ jiéshí le hěnduō zhìtóngdàohé de péngyou .",
        wordChips = listOf("大学:Dàxué", "时期:shíqī", "我:wǒ", "结识:jiéshí", "了:le", "很多:hěnduō", "志同道合:zhìtóngdàohé", "的:de", "朋友:péngyou", "。:."),
        correctAnswer = "大学,时期,我,结识,了,很多,志同道合,的,朋友,。",
        audioToSpeak = "大学时期我结识了很多志同道合的朋友。"
    ),

    Exercise(
        id = "u176_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bangunan dari masa yang berbeda memiliki gaya khas masing-masing.",
        targetHanzi = "不同 时期 的 建筑 有 各自 鲜明 的 风格 。",
        targetPinyin = "Bùtóng shíqī de jiànzhù yǒu gèzì xiānmíng de fēnggé .",
        wordChips = listOf("不同:Bùtóng", "时期:shíqī", "的:de", "建筑:jiànzhù", "有:yǒu", "各自:gèzì", "鲜明:xiānmíng", "的:de", "风格:fēnggé", "。:."),
        correctAnswer = "不同,时期,的,建筑,有,各自,鲜明,的,风格,。",
        audioToSpeak = "不同时期的建筑有各自鲜明的风格。"
    )
)
