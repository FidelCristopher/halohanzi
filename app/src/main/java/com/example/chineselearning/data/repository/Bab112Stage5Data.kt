package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 112 (NEW HSK 5) - STAGE 5: Etika Pergaulan, Sopan Santun & Penghormatan
// =========================================================================

val bab112Stage5Part1Exercises = listOf(
    Exercise(
        id = "u112_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "重大",
        targetPinyin = "zhòngdà",
        targetTranslation = "penting / besar",
        correctAnswer = "penting / besar",
        audioToSpeak = "重大",
        pictureOptions = listOf(
            PictureOption("u112_s5_p1_o1_1", "penting / besar", "", R.drawable.art_eval_trophy, true),
            PictureOption("u112_s5_p1_o1_2", "olahraga gym", "", R.drawable.art_sport_fitness, false),
            PictureOption("u112_s5_p1_o1_3", "cuaca hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u112_s5_p1_o1_4", "buku Mandarin", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u112_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penemuan ilmiah ini memiliki makna yang sangat besar bagi masyarakat.",
        targetHanzi = "这项 科学 发现 具有 重大 的 意义",
        targetPinyin = "Zhèxiàng kēxué fāxiàn jùyǒu zhòngdà de yìyì",
        wordChips = listOf("这项:Zhèxiàng", "科学:kēxué", "发现:fāxiàn", "具有:jùyǒu", "重大:zhòngdà", "的:de", "意义:yìyì"),
        correctAnswer = "这项,科学,发现,具有,重大,的,意义",
        audioToSpeak = "这项科学发现具有重大的意义。"
    ),

    Exercise(
        id = "u112_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s5_p1_m1_1", "重大", "zhòngdà", "besar / krusial"),
            MatchPairItem("u112_s5_p1_m1_2", "主人", "zhǔrén", "tuan rumah / pemilik"),
            MatchPairItem("u112_s5_p1_m1_3", "意义", "yìyì", "makna / arti"),
            MatchPairItem("u112_s5_p1_m1_4", "礼貌", "lǐmào", "sopan santun")
        )
    ),

    Exercise(
        id = "u112_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penting / besar",
        sentenceWithBlank = "重大 (________)",
        targetHanzi = "重大",
        targetPinyin = "zhòngdà",
        correctAnswer = "zhongda",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "a", "e", "i", "u", "b", "j"),
        audioToSpeak = "重大"
    ),

    Exercise(
        id = "u112_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tuan rumah menyeduh teh hijau hangat untuk seluruh tamu.",
        targetHanzi = "热情 的 主人 为 客人们 泡 了 热茶",
        targetPinyin = "Rèqíng de zhǔrén wèi kèrénmen pào le rèchá",
        wordChips = listOf("热情:Rèqíng", "的:de", "主人:zhǔrén", "为:wèi", "客人们:kèrénmen", "泡:pào", "了:le", "热茶:rèchá"),
        correctAnswer = "热情,的,主人,为,客人们,泡,了,热茶",
        illustrationRes = 0,
        audioToSpeak = "热情的主人为客人们泡了热茶。"
    ),

    Exercise(
        id = "u112_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 别人 家 做客 要 尊重 主人 习惯",
        targetPinyin = "Qù biérén jiā zuòkè yào zūnzhòng zhǔrén xíguàn",
        targetTranslation = "Ketika bertamu, kita sebaiknya menghormati kebiasaan tuan rumah.",
        correctAnswer = "Qù biérén jiā zuòkè yào zūnzhòng zhǔrén xíguàn\n去 别人 家 做客 要 尊重 主人 习惯",
        options = listOf(
            "Qù biérén jiā zuòkè yào zūnzhòng zhǔrén xíguàn\n去 别人 家 做客 要 尊重 主人 习惯",
            "Zuótiān wǎnshang wǒmen zài cāntīng chīle niúròumiàn\n昨天 晚上 我们 在 餐厅 吃了 牛肉面",
            "Míngtiān zǎoshang qǐng tíqián shífēnzhōng dàodá chēzhàn\n明天 早上 请 提前 十分钟 到达 车站"
        ),
        audioToSpeak = "去别人家做客，要尊重主人的习惯。"
    ),

    Exercise(
        id = "u112_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主人",
        targetPinyin = "zhǔrén",
        targetTranslation = "tuan rumah",
        correctAnswer = "tuan rumah",
        audioToSpeak = "主人",
        pictureOptions = listOf(
            PictureOption("u112_s5_p1_o7_1", "tuan rumah", "", R.drawable.art_fam_home, true),
            PictureOption("u112_s5_p1_o7_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u112_s5_p1_o7_3", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u112_s5_p1_o7_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u112_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tuan rumah",
        sentenceWithBlank = "主人 (________)",
        targetHanzi = "主人",
        targetPinyin = "zhǔrén",
        correctAnswer = "zhuren",
        keyboardKeys = listOf("z", "h", "u", "r", "e", "n", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "主人"
    ),

    Exercise(
        id = "u112_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Proyek penelitian tahun ini meraih terobosan besar yang membanggakan.",
        targetHanzi = "今年 的 科研 项目 取得 了 重大 突破",
        targetPinyin = "Jīnnián de kēyán xiàngmù qǔdé le zhòngdà tūpò",
        wordChips = listOf("今年:Jīnnián", "的:de", "科研:kēyán", "项目:xiàngmù", "取得:qǔdé", "了:le", "重大:zhòngdà", "突破:tūpò"),
        correctAnswer = "今年,的,科研,项目,取得,了,重大,突破",
        audioToSpeak = "今年的科研项目取得了重大突破。"
    ),

    Exercise(
        id = "u112_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s5_p1_m2_1", "重大", "zhòngdà", "sangat penting"),
            MatchPairItem("u112_s5_p1_m2_2", "主人", "zhǔrén", "tuan rumah"),
            MatchPairItem("u112_s5_p1_m2_3", "突破", "tūpò", "terobosan"),
            MatchPairItem("u112_s5_p1_m2_4", "热茶", "rèchá", "teh hangat")
        )
    )
)

val bab112Stage5Part2Exercises = listOf(
    Exercise(
        id = "u112_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "注重",
        targetPinyin = "zhùzhòng",
        targetTranslation = "mementingkan mutu",
        correctAnswer = "mementingkan mutu",
        audioToSpeak = "注重",
        pictureOptions = listOf(
            PictureOption("u112_s5_p2_o1_1", "mementingkan mutu", "", R.drawable.art_work_clipboard, true),
            PictureOption("u112_s5_p2_o1_2", "kereta cepat", "", R.drawable.art_trans_train, false),
            PictureOption("u112_s5_p2_o1_3", "cuaca cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u112_s5_p2_o1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u112_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masyarakat modern semakin memperhatikan kesehatan dan keseimbangan gizi.",
        targetHanzi = "现代人 越来越 注重 饮食 营养 与 健康",
        targetPinyin = "Xiàndàirén yuèláiyuè zhùzhòng yǐnshí yíngyǎng yǔ jiànkāng",
        wordChips = listOf("现代人:Xiàndàirén", "越来越:yuèláiyuè", "注重:zhùzhòng", "饮食:yǐnshí", "营养:yíngyǎng", "与:yǔ", "健康:jiànkāng"),
        correctAnswer = "现代人,越来越,注重,饮食,营养,与,健康",
        audioToSpeak = "现代人越来越注重饮食营养与健康。"
    ),

    Exercise(
        id = "u112_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s5_p2_m1_1", "注重", "zhùzhòng", "mementingkan"),
            MatchPairItem("u112_s5_p2_m1_2", "尊敬", "zūnjìng", "menghormati"),
            MatchPairItem("u112_s5_p2_m1_3", "长辈", "zhǎngbèi", "orang lebih tua"),
            MatchPairItem("u112_s5_p2_m1_4", "品质", "pǐnzhì", "kualitas")
        )
    ),

    Exercise(
        id = "u112_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mementingkan",
        sentenceWithBlank = "注重 (________)",
        targetHanzi = "注重",
        targetPinyin = "zhùzhòng",
        correctAnswer = "zhuzhong",
        keyboardKeys = listOf("z", "h", "u", "o", "n", "g", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "注重"
    ),

    Exercise(
        id = "u112_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghormati guru dan orang tua adalah tradisi luhur yang indah.",
        targetHanzi = "尊敬 师长 孝敬 父母 是 优良 传统",
        targetPinyin = "Zūnjìng shīzhǎng xiàojìng fùmǔ shì yōuliáng chuántǒng",
        wordChips = listOf("尊敬:Zūnjìng", "师长:shīzhǎng", "孝敬:xiàojìng", "父母:fùmǔ", "是:shì", "优良:yōuliáng", "传统:chuántǒng"),
        correctAnswer = "尊敬,师长,孝敬,父母,是,优良,传统",
        illustrationRes = 0,
        audioToSpeak = "尊敬师长、孝敬父母是优良传统。"
    ),

    Exercise(
        id = "u112_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位 教授 学识 渊博 深 受 学生 尊敬",
        targetPinyin = "Zhèwèi jiàoshòu xuéshí yuānbó shēn shòu xuésheng zūnjìng",
        targetTranslation = "Profesor itu berilmu luas dan sangat dihormati seluruh mahasiswa.",
        correctAnswer = "Zhèwèi jiàoshòu xuéshí yuānbó shēn shòu xuésheng zūnjìng\n这位 教授 学识 渊博 深 受 学生 尊敬",
        options = listOf(
            "Zhèwèi jiàoshòu xuéshí yuānbó shēn shòu xuésheng zūnjìng\n这位 教授 学识 渊博 深 受 学生 尊敬",
            "Gōngyuán lǐmiàn de xiǎoniǎo zài shùzhī shang chànggē\n公园 里面 的 小鸟 在 树枝 上 唱歌",
            "Míngtiān zǎoshang wǒmen yìqǐ qù túshūguǎn fùxí\n明天 早上 我们 一起 去 图书馆 复习"
        ),
        audioToSpeak = "这位教授学识渊博，深受学生尊敬。"
    ),

    Exercise(
        id = "u112_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尊敬",
        targetPinyin = "zūnjìng",
        targetTranslation = "menghormati guru",
        correctAnswer = "menghormati guru",
        audioToSpeak = "尊敬",
        pictureOptions = listOf(
            PictureOption("u112_s5_p2_o7_1", "menghormati guru", "", R.drawable.art_person_guru, true),
            PictureOption("u112_s5_p2_o7_2", "perjalanan wisata", "", R.drawable.art_tour_travel, false),
            PictureOption("u112_s5_p2_o7_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u112_s5_p2_o7_4", "belanja mal", "", R.drawable.art_shop_mall, false)
        )
    ),

    Exercise(
        id = "u112_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghormati",
        sentenceWithBlank = "尊敬 (________)",
        targetHanzi = "尊敬",
        targetPinyin = "zūnjìng",
        correctAnswer = "zunjing",
        keyboardKeys = listOf("z", "u", "n", "j", "i", "g", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "尊敬"
    ),

    Exercise(
        id = "u112_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah ini sangat memperhatikan praktik berbicara dan tata krama.",
        targetHanzi = "这 所 学校 十分 注重 礼仪 与 实践",
        targetPinyin = "Zhè suǒ xuéxiào shífēn zhùzhòng lǐyí yǔ shíjiàn",
        wordChips = listOf("这:Zhè", "所:suǒ", "学校:xuéxiào", "十分:shífēn", "注重:zhùzhòng", "礼仪:lǐyí", "与:yǔ", "实践:shíjiàn"),
        correctAnswer = "这,所,学校,十分,注重,礼仪,与,实践",
        audioToSpeak = "这所学校十分注重礼仪与实践。"
    ),

    Exercise(
        id = "u112_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s5_p2_m2_1", "重大", "zhòngdà", "besar / penting"),
            MatchPairItem("u112_s5_p2_m2_2", "主人", "zhǔrén", "tuan rumah"),
            MatchPairItem("u112_s5_p2_m2_3", "注重", "zhùzhòng", "memperhatikan"),
            MatchPairItem("u112_s5_p2_m2_4", "尊敬", "zūnjìng", "menghormati")
        )
    )
)
