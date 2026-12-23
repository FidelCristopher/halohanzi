package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 111 (NEW HSK 5) - STAGE 5: Percintaan, Pernikahan & Dinamika Keluarga
// =========================================================================

val bab111Stage5Part1Exercises = listOf(
    Exercise(
        id = "u111_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失恋",
        targetPinyin = "shīliàn",
        targetTranslation = "patah hati / sedih",
        correctAnswer = "patah hati / sedih",
        audioToSpeak = "失恋",
        pictureOptions = listOf(
            PictureOption("u111_s5_p1_o1_1", "patah hati / sedih", "", R.drawable.art_med_headache, true),
            PictureOption("u111_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u111_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u111_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u111_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat sahabat sedang patah hati, kita harus sabar menghiburnya.",
        targetHanzi = "朋友 失恋 的 时候 我们 要 耐心 安慰",
        targetPinyin = "Péngyou shīliàn de shíhou wǒmen yào nàixīn ānwèi",
        wordChips = listOf("朋友:Péngyou", "失恋:shīliàn", "的:de", "时候:shíhou", "我们:wǒmen", "要:yào", "耐心:nàixīn", "安慰:ānwèi"),
        correctAnswer = "朋友,失恋,的,时候,我们,要,耐心,安慰",
        audioToSpeak = "朋友失恋的时候，我们要耐心安慰。"
    ),

    Exercise(
        id = "u111_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s5_p1_m1_1", "失恋", "shīliàn", "patah hati"),
            MatchPairItem("u111_s5_p1_m1_2", "邮票", "yóupiào", "perangko"),
            MatchPairItem("u111_s5_p1_m1_3", "收藏", "shōucáng", "mengoleksi"),
            MatchPairItem("u111_s5_p1_m1_4", "安慰", "ānwèi", "menghibur")
        )
    ),

    Exercise(
        id = "u111_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "patah hati",
        sentenceWithBlank = "失恋 (________)",
        targetHanzi = "失恋",
        targetPinyin = "shīliàn",
        correctAnswer = "shilian",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "n", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "失恋"
    ),

    Exercise(
        id = "u111_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka mengoleksi perangko peringatan dari berbagai negara.",
        targetHanzi = "爷爷 喜欢 收藏 世界 各国 的 纪念 邮票",
        targetPinyin = "Yéye xǐhuan shōucáng shìjiè gèguó de jìniàn yóupiào",
        wordChips = listOf("爷爷:Yéye", "喜欢:xǐhuan", "收藏:shōucáng", "世界:shìjiè", "各国:gèguó", "的:de", "纪念:jìniàn", "邮票:yóupiào"),
        correctAnswer = "爷爷,喜欢,收藏,世界,各国,的,纪念,邮票",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢收藏世界各国的纪念邮票。"
    ),

    Exercise(
        id = "u111_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "寄 明信片 之前 别 忘了 贴 上 邮票",
        targetPinyin = "Jì míngxìnpiàn zhīqián bié wàngle tiē shang yóupiào",
        targetTranslation = "Jangan lupa menempelkan perangko sebelum mengirim kartu pos ini.",
        correctAnswer = "Jì míngxìnpiàn zhīqián bié wàngle tiē shang yóupiào\n寄 明信片 之前 别 忘了 贴 上 邮票",
        options = listOf(
            "Jì míngxìnpiàn zhīqián bié wàngle tiē shang yóupiào\n寄 明信片 之前 别 忘了 贴 上 邮票",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "寄明信片之前，别忘了贴上邮票。"
    ),

    Exercise(
        id = "u111_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮票",
        targetPinyin = "yóupiào",
        targetTranslation = "perangko / surat pos",
        correctAnswer = "perangko / surat pos",
        audioToSpeak = "邮票",
        pictureOptions = listOf(
            PictureOption("u111_s5_p1_o7_1", "perangko / surat pos", "", R.drawable.art_tour_passport, true),
            PictureOption("u111_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u111_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u111_s5_p1_o7_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u111_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perangko",
        sentenceWithBlank = "邮票 (________)",
        targetHanzi = "邮票",
        targetPinyin = "yóupiào",
        correctAnswer = "youpiao",
        keyboardKeys = listOf("y", "o", "u", "p", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "邮票"
    ),

    Exercise(
        id = "u111_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu akan perlahan menyembuhkan kesedihan akibat patah hati.",
        targetHanzi = "时间 会 慢慢 治愈 失恋 带来 的 难过",
        targetPinyin = "Shíjiān huì mànmàn zhìyù shīliàn dàilái de nánguò",
        wordChips = listOf("时间:Shíjiān", "会:huì", "慢慢:mànmàn", "治愈:zhìyù", "失恋:shīliàn", "带来:dàilái", "的:de", "难过:nánguò"),
        correctAnswer = "时间,会,慢慢,治愈,失恋,带来,的,难过",
        audioToSpeak = "时间会慢慢治愈失恋带来的难过。"
    ),

    Exercise(
        id = "u111_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s5_p1_m2_1", "失恋", "shīliàn", "putus cinta"),
            MatchPairItem("u111_s5_p1_m2_2", "邮票", "yóupiào", "perangko"),
            MatchPairItem("u111_s5_p1_m2_3", "明信片", "míngxìnpiàn", "kartu pos"),
            MatchPairItem("u111_s5_p1_m2_4", "治愈", "zhìyù", "menyembuhkan")
        )
    )
)

val bab111Stage5Part2Exercises = listOf(
    Exercise(
        id = "u111_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "子女",
        targetPinyin = "zǐnǚ",
        targetTranslation = "putra-putri / anak",
        correctAnswer = "putra-putri / anak",
        audioToSpeak = "子女",
        pictureOptions = listOf(
            PictureOption("u111_s5_p2_o1_1", "putra-putri / anak", "", R.drawable.art_child_boy, true),
            PictureOption("u111_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u111_s5_p2_o1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u111_s5_p2_o1_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u111_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pendidikan yang baik sangat penting bagi pertumbuhan putra-putri kita.",
        targetHanzi = "家庭 教育 对 子女 的 成长 非常 重要",
        targetPinyin = "Jiātíng jiàoyù duì zǐnǚ de chéngzhǎng fēicháng zhòngyào",
        wordChips = listOf("家庭:Jiātíng", "教育:jiàoyù", "对:duì", "子女:zǐnǚ", "的:de", "成长:chéngzhǎng", "非常:fēicháng", "重要:zhòngyào"),
        correctAnswer = "家庭,教育,对,子女,的,成长,非常,重要",
        audioToSpeak = "家庭教育对子女的成长非常重要。"
    ),

    Exercise(
        id = "u111_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s5_p2_m1_1", "子女", "zǐnǚ", "putra-putri"),
            MatchPairItem("u111_s5_p2_m1_2", "字母", "zìmǔ", "huruf alfabet"),
            MatchPairItem("u111_s5_p2_m1_3", "成长", "chéngzhǎng", "tumbuh berkembang"),
            MatchPairItem("u111_s5_p2_m1_4", "拼音", "pīnyīn", "pinyin")
        )
    ),

    Exercise(
        id = "u111_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "putra-putri",
        sentenceWithBlank = "子女 (________)",
        targetHanzi = "子女",
        targetPinyin = "zǐnǚ",
        correctAnswer = "zinu",
        keyboardKeys = listOf("z", "i", "n", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "子女"
    ),

    Exercise(
        id = "u111_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pinyin bahasa Mandarin ditulis menggunakan huruf alfabet Latin.",
        targetHanzi = "汉语 拼音 是 用 拉丁 字母 拼写 的",
        targetPinyin = "Hànyǔ pīnyīn shì yòng Lādīng zìmǔ pīnxiě de",
        wordChips = listOf("汉语:Hànyǔ", "拼音:pīnyīn", "是:shì", "用:yòng", "拉丁:Lādīng", "字母:zìmǔ", "拼写:pīnxiě", "的:de"),
        correctAnswer = "汉语,拼音,是,用,拉丁,字母,拼写,的",
        illustrationRes = 0,
        audioToSpeak = "汉语拼音是用拉丁字母拼写的。"
    ),

    Exercise(
        id = "u111_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 按照 字母 顺序 排列 这 份 名单",
        targetPinyin = "Qǐng ànzhào zìmǔ shùnxù páiliè zhè fèn míngdān",
        targetTranslation = "Tolong susun daftar nama ini berdasarkan urutan huruf alfabet.",
        correctAnswer = "Qǐng ànzhào zìmǔ shùnxù páiliè zhè fèn míngdān\n请 按照 字母 顺序 排列 这 份 名单",
        options = listOf(
            "Qǐng ànzhào zìmǔ shùnxù páiliè zhè fèn míngdān\n请 按照 字母 顺序 排列 这 份 名单",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "请按照字母顺序排列这份名单。"
    ),

    Exercise(
        id = "u111_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字母",
        targetPinyin = "zìmǔ",
        targetTranslation = "huruf alfabet",
        correctAnswer = "huruf alfabet",
        audioToSpeak = "字母",
        pictureOptions = listOf(
            PictureOption("u111_s5_p2_o7_1", "huruf alfabet", "", R.drawable.art_edu_notebook, true),
            PictureOption("u111_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u111_s5_p2_o7_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u111_s5_p2_o7_4", "menghormat", "", R.drawable.art_etq_bow, false)
        )
    ),

    Exercise(
        id = "u111_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "huruf alfabet",
        sentenceWithBlank = "字母 (________)",
        targetHanzi = "字母",
        targetPinyin = "zìmǔ",
        correctAnswer = "zimu",
        keyboardKeys = listOf("z", "i", "m", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "字母"
    ),

    Exercise(
        id = "u111_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap akhir pekan, putra-putrinya pulang mengunjungi rumah orang tua.",
        targetHanzi = "每逢 周末 子女 们 都会 回家 陪伴 老人",
        targetPinyin = "Měiféng zhōumò zǐnǚ men dōuhuì huíjiā péibàn lǎorén",
        wordChips = listOf("每逢:Měiféng", "周末:zhōumò", "子女:zǐnǚ", "们:men", "都会:dōuhuì", "回家:huíjiā", "陪伴:péibàn", "老人:lǎorén"),
        correctAnswer = "每逢,周末,子女,们,都会,回家,陪伴,老人",
        audioToSpeak = "每逢周末，子女们都会回家陪伴老人。"
    ),

    Exercise(
        id = "u111_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u111_s5_p2_m2_1", "失恋", "shīliàn", "patah hati"),
            MatchPairItem("u111_s5_p2_m2_2", "邮票", "yóupiào", "perangko"),
            MatchPairItem("u111_s5_p2_m2_3", "子女", "zǐnǚ", "putra-putri"),
            MatchPairItem("u111_s5_p2_m2_4", "字母", "zìmǔ", "huruf alfabet")
        )
    )
)
