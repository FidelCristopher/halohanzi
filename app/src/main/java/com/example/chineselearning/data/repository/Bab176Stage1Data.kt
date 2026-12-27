package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage1Part1Exercises = listOf(
    Exercise(
        id = "u176_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把握",
        targetPinyin = "bǎwò",
        targetTranslation = "memanfaatkan / yakin",
        correctAnswer = "memanfaatkan / yakin",
        audioToSpeak = "把握",
        pictureOptions = listOf(
            PictureOption("u176_s1_p1_opt1_1", "memanfaatkan / yakin", "", R.drawable.art_eval_trophy, true),
            PictureOption("u176_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u176_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长期",
        targetPinyin = "chángqī",
        targetTranslation = "jangka panjang",
        correctAnswer = "jangka panjang",
        audioToSpeak = "长期",
        pictureOptions = listOf(
            PictureOption("u176_s1_p1_opt2_1", "jangka panjang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u176_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u176_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u176_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u176_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s1_p1_m3_1", "把握", "bǎwò", "memanfaatkan / yakin"),
            MatchPairItem("u176_s1_p1_m3_2", "长期", "chángqī", "jangka panjang"),
            MatchPairItem("u176_s1_p1_m3_3", "初", "chū", "awal"),
            MatchPairItem("u176_s1_p1_m3_4", "初期", "chūqī", "tahap awal")
        )
    ),

    Exercise(
        id = "u176_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanfaatkan / yakin",
        sentenceWithBlank = "把握 (________)",
        targetHanzi = "把握",
        targetPinyin = "bǎwò",
        correctAnswer = "bawo",
        keyboardKeys = listOf("b", "a", "w", "o", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "把握"
    ),

    Exercise(
        id = "u176_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jangka panjang",
        sentenceWithBlank = "长期 (________)",
        targetHanzi = "长期",
        targetPinyin = "chángqī",
        correctAnswer = "changqi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "q", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "长期"
    ),

    Exercise(
        id = "u176_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "机会 难得 ， 我们 一定 要 好好 把握 。",
        targetPinyin = "Jīhuì nándé , wǒmen yídìng yào hǎohāo bǎwò .",
        targetTranslation = "Kesempatan ini langka, kita pasti harus memanfaatkannya dengan baik.",
        correctAnswer = "Kesempatan ini langka, kita pasti harus memanfaatkannya dengan baik.",
        audioToSpeak = "机会难得，我们一定要好好把握。",
        options = listOf(
            "Kesempatan ini langka, kita pasti harus memanfaatkannya dengan baik.",
            "Belajar bahasa asing membutuhkan ketekunan jangka panjang.",
            "Awal bulan depan kami akan pindah ke kantor baru.",
            "Pada tahap awal usaha, semua orang bekerja sangat keras."
        )
    ),

    Exercise(
        id = "u176_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长期 熬夜 对 身体 健康 非常 不利 。",
        targetPinyin = "Chángqī áoyè duì shēntǐ jiànkāng fēicháng búlì .",
        targetTranslation = "Begadang dalam jangka panjang sangat buruk bagi kesehatan tubuh.",
        correctAnswer = "Begadang dalam jangka panjang sangat buruk bagi kesehatan tubuh.",
        illustrationRes = 0,
        audioToSpeak = "长期熬夜对身体健康非常不利。",
        options = listOf(
            "Begadang dalam jangka panjang sangat buruk bagi kesehatan tubuh.",
            "Saya cukup yakin bisa lulus ujian kali ini.",
            "Awal tahun ini cuaca terasa lebih dingin dari biasanya.",
            "Proyek ini masih berada pada tahap awal perencanaan."
        )
    ),

    Exercise(
        id = "u176_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Untuk wawancara kali ini, saya merasa sangat yakin.",
        targetHanzi = "对于 这 次 面试 ， 我 心里 很 有 把握 。",
        targetPinyin = "Duìyú zhè cì miànshì , wǒ xīnlǐ hěn yǒu bǎwò .",
        wordChips = listOf("对于:Duìyú", "这:zhè", "次:cì", "面试:miànshì", "，:,", "我:wǒ", "心里:xīnlǐ", "很:hěn", "有:yǒu", "把握:bǎwò", "。:."),
        correctAnswer = "对于,这,次,面试,，,我,心里,很,有,把握,。",
        illustrationRes = 0,
        audioToSpeak = "对于这次面试，我心里很有把握。"
    ),

    Exercise(
        id = "u176_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua perusahaan menjalin hubungan kerja sama jangka panjang.",
        targetHanzi = "两 家 公司 建立 了 长期 的 合作 关系 。",
        targetPinyin = "Liǎng jiā gōngsī jiànlì le chángqī de hézuò guānxi .",
        wordChips = listOf("两:Liǎng", "家:jiā", "公司:gōngsī", "建立:jiànlì", "了:le", "长期:chángqī", "的:de", "合作:hézuò", "关系:guānxi", "。:."),
        correctAnswer = "两,家,公司,建立,了,长期,的,合作,关系,。",
        audioToSpeak = "两家公司建立了长期的合作关系。"
    ),

    Exercise(
        id = "u176_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semuanya harus mengatur waktu pidato dengan baik.",
        targetHanzi = "大家 要 把握 好 演讲 的 时间 。",
        targetPinyin = "Dàjiā yào bǎwò hǎo yǎnjiǎng de shíjiān .",
        wordChips = listOf("大家:Dàjiā", "要:yào", "把握:bǎwò", "好:hǎo", "演讲:yǎnjiǎng", "的:de", "时间:shíjiān", "。:."),
        correctAnswer = "大家,要,把握,好,演讲,的,时间,。",
        audioToSpeak = "大家要把握好演讲的时间。"
    )
)

val bab176Stage1Part2Exercises = listOf(
    Exercise(
        id = "u176_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初",
        targetPinyin = "chū",
        targetTranslation = "awal",
        correctAnswer = "awal",
        audioToSpeak = "初",
        pictureOptions = listOf(
            PictureOption("u176_s1_p2_opt1_1", "awal", "", R.drawable.art_cal_today, true),
            PictureOption("u176_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u176_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u176_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "初期",
        targetPinyin = "chūqī",
        targetTranslation = "tahap awal",
        correctAnswer = "tahap awal",
        audioToSpeak = "初期",
        pictureOptions = listOf(
            PictureOption("u176_s1_p2_opt2_1", "tahap awal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u176_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u176_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u176_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s1_p2_m3_1", "把握", "bǎwò", "memanfaatkan / yakin"),
            MatchPairItem("u176_s1_p2_m3_2", "长期", "chángqī", "jangka panjang"),
            MatchPairItem("u176_s1_p2_m3_3", "初", "chū", "awal"),
            MatchPairItem("u176_s1_p2_m3_4", "初期", "chūqī", "tahap awal")
        )
    ),

    Exercise(
        id = "u176_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "awal",
        sentenceWithBlank = "初 (________)",
        targetHanzi = "初",
        targetPinyin = "chū",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "初"
    ),

    Exercise(
        id = "u176_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap awal",
        sentenceWithBlank = "初期 (________)",
        targetHanzi = "初期",
        targetPinyin = "chūqī",
        correctAnswer = "chuqi",
        keyboardKeys = listOf("c", "h", "u", "q", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "初期"
    ),

    Exercise(
        id = "u176_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 年 初 ， 我 开始 每天 早起 跑步 。",
        targetPinyin = "Jīnnián nián chū , wǒ kāishǐ měitiān zǎoqǐ pǎobù .",
        targetTranslation = "Awal tahun ini, saya mulai bangun pagi dan lari setiap hari.",
        correctAnswer = "Awal tahun ini, saya mulai bangun pagi dan lari setiap hari.",
        audioToSpeak = "今年年初，我开始每天早起跑步。",
        options = listOf(
            "Awal tahun ini, saya mulai bangun pagi dan lari setiap hari.",
            "Pada tahap awal pembangunan, jalan di sekitar sini sering macet.",
            "Ia sangat yakin dengan rencana perjalanannya.",
            "Kebiasaan membaca jangka panjang memperluas wawasan."
        )
    ),

    Exercise(
        id = "u176_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "在 项目 初期 ， 大家 遇到 了 不少 困难 。",
        targetPinyin = "Zài xiàngmù chūqī , dàjiā yùdào le bùshǎo kùnnan .",
        targetTranslation = "Pada tahap awal proyek, semua orang menghadapi cukup banyak kesulitan.",
        correctAnswer = "Pada tahap awal proyek, semua orang menghadapi cukup banyak kesulitan.",
        illustrationRes = 0,
        audioToSpeak = "在项目初期，大家遇到了不少困难。",
        options = listOf(
            "Pada tahap awal proyek, semua orang menghadapi cukup banyak kesulitan.",
            "Awal bulan depan libur panjang akan segera tiba.",
            "Manfaatkan waktu luangmu untuk beristirahat.",
            "Ia tinggal di kota ini dalam jangka panjang."
        )
    ),

    Exercise(
        id = "u176_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Awal bulan depan saya harus pergi dinas ke Beijing.",
        targetHanzi = "下 个 月 初 我 要 去 北京 出差 。",
        targetPinyin = "Xià ge yuè chū wǒ yào qù Běijīng chūchāi .",
        wordChips = listOf("下:Xià", "个:ge", "月:yuè", "初:chū", "我:wǒ", "要:yào", "去:qù", "北京:Běijīng", "出差:chūchāi", "。:."),
        correctAnswer = "下,个,月,初,我,要,去,北京,出差,。",
        illustrationRes = 0,
        audioToSpeak = "下个月初我要去北京出差。"
    ),

    Exercise(
        id = "u176_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahap awal merintis usaha memang melelahkan, tetapi hasilnya sangat besar.",
        targetHanzi = "创业 初期 虽然 辛苦 ， 但是 收获 很 大 。",
        targetPinyin = "Chuangyè chūqī suīrán xīnkǔ , dànshì shōuhuò hěn dà .",
        wordChips = listOf("创业:Chuangyè", "初期:chūqī", "虽然:suīrán", "辛苦:xīnkǔ", "，:,", "但是:dànshì", "收获:shōuhuò", "很:hěn", "大:dà", "。:."),
        correctAnswer = "创业,初期,虽然,辛苦,，,但是,收获,很,大,。",
        audioToSpeak = "创业初期虽然辛苦，但是收获很大。"
    ),

    Exercise(
        id = "u176_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Survei ini masih berada pada tahap awal.",
        targetHanzi = "这 项 调查 还 处于 初期 阶段 。",
        targetPinyin = "Zhè xiàng diàochá hái chǔyú chūqī jiēduàn .",
        wordChips = listOf("这:Zhè", "项:xiàng", "调查:diàochá", "还:hái", "处于:chǔyú", "初期:chūqī", "阶段:jiēduàn", "。:."),
        correctAnswer = "这,项,调查,还,处于,初期,阶段,。",
        audioToSpeak = "这项调查还处于初期阶段。"
    )
)
