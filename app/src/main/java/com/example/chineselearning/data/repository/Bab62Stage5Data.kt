package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab62Stage5Part1Exercises = listOf(
    Exercise(
        id = "u62_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证",
        targetPinyin = "zhèng",
        targetTranslation = "kartu bukti",
        correctAnswer = "kartu bukti",
        audioToSpeak = "证",
        pictureOptions = listOf(
            PictureOption("u62_s5_p1_opt1_1", "kartu bukti", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u62_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u62_s5_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u62_s5_p1_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u62_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masuk ruang perpustakaan harap tunjukkan kartu mahasiswa Anda.",
        targetHanzi = "进入 图书馆 请 出示 学生 证",
        targetPinyin = "Jìnrù túshūguǎn qǐng chūshì xuésheng zhèng",
        wordChips = listOf("进入:Jìnrù", "图书馆:túshūguǎn", "请:qǐng", "出示:chūshì", "学生:xuésheng", "证:zhèng"),
        correctAnswer = "进入,图书馆,请,出示,学生,证",
        audioToSpeak = "进入图书馆请出示学生证。"
    ),

    Exercise(
        id = "u62_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s5_p1_m3_1", "证", "zhèng", "kartu / sertifikat"),
            MatchPairItem("u62_s5_p1_m3_2", "证明", "zhèngmíng", "membuktikan / bukti"),
            MatchPairItem("u62_s5_p1_m3_3", "事实", "shìshí", "fakta kenyataan"),
            MatchPairItem("u62_s5_p1_m3_4", "出示", "chūshì", "menunjukkan")
        )
    ),

    Exercise(
        id = "u62_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sertifikat / kartu bukti",
        sentenceWithBlank = "证 (________)",
        targetHanzi = "证",
        targetPinyin = "zhèng",
        correctAnswer = "zheng",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "证"
    ),

    Exercise(
        id = "u62_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Fakta telah membuktikan bahwa pilihannya waktu itu sepenuhnya tepat.",
        targetHanzi = "事实 证明 她 当初 的 选择 是 正确 的",
        targetPinyin = "Shìshí zhèngmíng tā dāngchū de xuǎnzé shì zhèngquè de",
        wordChips = listOf("事实:Shìshí", "证明:zhèngmíng", "她:tā", "当初:dāngchū", "的:de", "选择:xuǎnzé", "是:shì", "正确:zhèngquè", "的:de"),
        correctAnswer = "事实,证明,她,当初,的,选择,是,正确,的",
        illustrationRes = 0,
        audioToSpeak = "事实证明她当初的选择是正确的。"
    ),

    Exercise(
        id = "u62_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "实验 结果 证明 这个 理论 是 可靠 的",
        targetPinyin = "Shíyàn jiéguǒ zhèngmíng zhège lǐlùn shì kěkào de",
        targetTranslation = "Hasil eksperimen ini membuktikan bahwa teori tersebut dapat diandalkan.",
        correctAnswer = "Shíyàn jiéguǒ zhèngmíng zhège lǐlùn shì kěkào de\n实验 结果 证明 这个 理论 是 可靠 的",
        options = listOf(
            "Shíyàn jiéguǒ zhèngmíng zhège lǐlùn shì kěkào de\n实验 结果 证明 这个 理论 是 可靠 的",
            "Tiānqì yùbào tíxǐng míngtiān zǎochen shì qínglǎng de\n天气 预报 提醒 明天 早晨 是 晴朗 的",
            "Lǎoshī gāngcái biǎoyáng zhècì zuòyè shì yōuxiù de\n老师 刚才 表扬 这次 作业 是 优秀 的"
        ),
        audioToSpeak = "实验结果证明这个理论是可靠的。"
    ),

    Exercise(
        id = "u62_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "证明",
        targetPinyin = "zhèngmíng",
        targetTranslation = "membuktikan",
        correctAnswer = "membuktikan",
        audioToSpeak = "证明",
        pictureOptions = listOf(
            PictureOption("u62_s5_p1_opt7_1", "membuktikan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u62_s5_p1_opt7_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u62_s5_p1_opt7_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u62_s5_p1_opt7_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u62_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membuktikan / bukti",
        sentenceWithBlank = "证明 (________)",
        targetHanzi = "证明",
        targetPinyin = "zhèngmíng",
        correctAnswer = "zhengming",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "m", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "证明"
    ),

    Exercise(
        id = "u62_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membutuhkan surat keterangan belajar dari pihak kampus.",
        targetHanzi = "我 需要 学校 开具 一份 在读 证明",
        targetPinyin = "Wǒ xūyào xuéxiào kāijù yífèn zàidú zhèngmíng",
        wordChips = listOf("我:Wǒ", "需要:xūyào", "学校:xuéxiào", "开具:kāijù", "一份:yífèn", "在读:zàidú", "证明:zhèngmíng"),
        correctAnswer = "我,需要,学校,开具,一份,在读,证明",
        audioToSpeak = "我需要学校开具一份在读证明。"
    ),

    Exercise(
        id = "u62_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s5_p1_m10_1", "证", "zhèng", "kartu bukti"),
            MatchPairItem("u62_s5_p1_m10_2", "证明", "zhèngmíng", "membuktikan"),
            MatchPairItem("u62_s5_p1_m10_3", "理论", "lǐlùn", "teori ilmiah"),
            MatchPairItem("u62_s5_p1_m10_4", "可靠", "kěkào", "dapat diandalkan")
        )
    )
)

val bab62Stage5Part2Exercises = listOf(
    Exercise(
        id = "u62_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自习",
        targetPinyin = "zìxí",
        targetTranslation = "belajar mandiri",
        correctAnswer = "belajar mandiri",
        audioToSpeak = "自习",
        pictureOptions = listOf(
            PictureOption("u62_s5_p2_opt1_1", "belajar mandiri", "", R.drawable.art_edu_study, true),
            PictureOption("u62_s5_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u62_s5_p2_opt1_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u62_s5_p2_opt1_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u62_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap malam banyak mahasiswa belajar mandiri di ruang baca.",
        targetHanzi = "每天 晚上 很多 学生 在 教室 自习",
        targetPinyin = "Měitiān wǎnshang hěnduō xuésheng zài jiàoshì zìxí",
        wordChips = listOf("每天:Měitiān", "晚上:wǎnshang", "很多:hěnduō", "学生:xuésheng", "在:zài", "教室:jiàoshì", "自习:zìxí"),
        correctAnswer = "每天,晚上,很多,学生,在,教室,自习",
        audioToSpeak = "每天晚上很多学生在教室自习。"
    ),

    Exercise(
        id = "u62_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s5_p2_m3_1", "自习", "zìxí", "belajar mandiri"),
            MatchPairItem("u62_s5_p2_m3_2", "做法", "zuòfǎ", "cara / pendekatan"),
            MatchPairItem("u62_s5_p2_m3_3", "合理", "hélǐ", "masuk akal"),
            MatchPairItem("u62_s5_p2_m3_4", "教室", "jiàoshì", "ruang kelas")
        )
    ),

    Exercise(
        id = "u62_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "belajar mandiri",
        sentenceWithBlank = "自习 (________)",
        targetHanzi = "自习",
        targetPinyin = "zìxí",
        correctAnswer = "zixi",
        keyboardKeys = listOf("z", "i", "x", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "自习"
    ),

    Exercise(
        id = "u62_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cara dia memecahkan masalah tersebut sangat bijak dan masuk akal.",
        targetHanzi = "她 处理 问题 的 做法 非常 合理",
        targetPinyin = "Tā chǔlǐ wèntí de zuòfǎ fēicháng hélǐ",
        wordChips = listOf("她:Tā", "处理:chǔlǐ", "问题:wèntí", "的:de", "做法:zuòfǎ", "非常:fēicháng", "合理:hélǐ"),
        correctAnswer = "她,处理,问题,的,做法,非常,合理",
        illustrationRes = 0,
        audioToSpeak = "她处理问题的做法非常合理。"
    ),

    Exercise(
        id = "u62_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "边 读 边 记 笔记 的 做法 很 有效",
        targetPinyin = "Biān dú biān jì bǐjì de zuòfǎ hěn yǒuxiào",
        targetTranslation = "Cara belajar dengan mencatat sambil membaca ini sangat efektif.",
        correctAnswer = "Biān dú biān jì bǐjì de zuòfǎ hěn yǒuxiào\n边 读 边 记 笔记 的 做法 很 有效",
        options = listOf(
            "Biān dú biān jì bǐjì de zuòfǎ hěn yǒuxiào\n边 读 边 记 笔记 的 做法 很 有效",
            "Zǎo shuì zǎo qǐ duànliàn de xíguàn hěn jiànkāng\n早 睡 早 起 锻炼 的 习惯 很 健康",
            "Zhè jiā cāntīng tèsè kǎoyā de wèidào hěn xiānměi\n这 家 餐厅 特色 烤鸭 的 味道 很 鲜美"
        ),
        audioToSpeak = "边读边记笔记的做法很有效。"
    ),

    Exercise(
        id = "u62_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做法",
        targetPinyin = "zuòfǎ",
        targetTranslation = "cara tindakan",
        correctAnswer = "cara tindakan",
        audioToSpeak = "做法",
        pictureOptions = listOf(
            PictureOption("u62_s5_p2_opt7_1", "cara tindakan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u62_s5_p2_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u62_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u62_s5_p2_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u62_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cara melakukan / pendekatan",
        sentenceWithBlank = "做法 (________)",
        targetHanzi = "做法",
        targetPinyin = "zuòfǎ",
        correctAnswer = "zuofa",
        keyboardKeys = listOf("z", "u", "o", "f", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "做法"
    ),

    Exercise(
        id = "u62_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana ruang belajar mandiri di perpustakaan sangat tenang.",
        targetHanzi = "图书馆 自习室 的 环境 非常 安静",
        targetPinyin = "Túshūguǎn zìxíshì de huánjìng fēicháng ānjìng",
        wordChips = listOf("图书馆:Túshūguǎn", "自习室:zìxíshì", "的:de", "环境:huánjìng", "非常:fēicháng", "安静:ānjìng"),
        correctAnswer = "图书馆,自习室,的,环境,非常,安静",
        audioToSpeak = "图书馆自习室的环境非常安静。"
    ),

    Exercise(
        id = "u62_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u62_s5_p2_m10_1", "调查", "diàochá", "survei riset"),
            MatchPairItem("u62_s5_p2_m10_2", "研究", "yánjiū", "meneliti"),
            MatchPairItem("u62_s5_p2_m10_3", "自习", "zìxí", "belajar mandiri"),
            MatchPairItem("u62_s5_p2_m10_4", "做法", "zuòfǎ", "cara tindakan")
        )
    )
)
