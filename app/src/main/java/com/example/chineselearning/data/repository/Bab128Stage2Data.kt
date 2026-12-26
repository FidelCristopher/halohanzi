package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 128 (New HSK 5) — Stage 2: 不良, 不足, 从不, 淡
val bab128Stage2Part1Exercises = listOf(
    Exercise(
        id = "u128_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不良",
        targetPinyin = "bùliáng",
        targetTranslation = "buruk / tidak baik",
        correctAnswer = "buruk / tidak baik",
        audioToSpeak = "不良",
        pictureOptions = listOf(
            PictureOption("u128_s2_p1_q1_o_1", "buruk / tidak baik", "", R.drawable.art_mod_wrong, true),
            PictureOption("u128_s2_p1_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u128_s2_p1_q1_o_3", "olahraga", "", R.drawable.art_sport_fitness, false),
            PictureOption("u128_s2_p1_q1_o_4", "sarapan", "", R.drawable.art_action_eat, false)
        )
    ),

    Exercise(
        id = "u128_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不足",
        targetPinyin = "bùzú",
        targetTranslation = "kurang / kekurangan",
        correctAnswer = "kurang / kekurangan",
        audioToSpeak = "不足",
        pictureOptions = listOf(
            PictureOption("u128_s2_p1_q2_o_1", "kurang / kekurangan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u128_s2_p1_q2_o_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u128_s2_p1_q2_o_3", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u128_s2_p1_q2_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u128_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s2_p1_q3_1", "不良", "bùliáng", "buruk / tidak baik"),
            MatchPairItem("u128_s2_p1_q3_2", "不足", "bùzú", "kurang / kekurangan"),
            MatchPairItem("u128_s2_p1_q3_3", "习惯", "xíguàn", "kebiasaan"),
            MatchPairItem("u128_s2_p1_q3_4", "睡眠", "shuìmián", "tidur")
        )
    ),

    Exercise(
        id = "u128_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buruk / tidak baik",
        sentenceWithBlank = "不良 (________)",
        targetHanzi = "不良",
        targetPinyin = "bùliáng",
        correctAnswer = "buliang",
        keyboardKeys = listOf("b", "u", "l", "i", "a", "n", "g", "e", "o", "d", "h", "j"),
        audioToSpeak = "不良"
    ),

    Exercise(
        id = "u128_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurang / kekurangan",
        sentenceWithBlank = "不足 (________)",
        targetHanzi = "不足",
        targetPinyin = "bùzú",
        correctAnswer = "buzu",
        keyboardKeys = listOf("b", "u", "z", "a", "e", "i", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "不足"
    ),

    Exercise(
        id = "u128_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "熬夜 和 久坐 等 不良 习惯 会 慢慢 损害 健康",
        targetPinyin = "Áoyè hé jiǔzuò děng bùliáng xíguàn huì mànmàn sǔnhài jiànkāng",
        targetTranslation = "Kebiasaan buruk seperti begadang dan duduk terlalu lama perlahan merusak kesehatan.",
        options = listOf(
            "Kebiasaan buruk seperti begadang dan duduk terlalu lama perlahan merusak kesehatan.",
            "Kebiasaan baik seperti sarapan pagi dan berjalan kaki menjaga daya tahan tubuh.",
            "Kegiatan akhir pekan seperti berkebun dan melukis membuat pikiran lebih rileks.",
            "Olahraga beregu seperti sepak bola dan basket melatih kekompakan antar pemain."
        ),
        correctAnswer = "Kebiasaan buruk seperti begadang dan duduk terlalu lama perlahan merusak kesehatan.",
        audioToSpeak = "熬夜和久坐等不良习惯会慢慢损害健康。"
    ),

    Exercise(
        id = "u128_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长期 睡眠 不足 会 导致 白天 注意力 难以 集中",
        targetPinyin = "Chángqī shuìmián bùzú huì dǎozhì báitiān zhùyìlì nányǐ jízhōng",
        targetTranslation = "Kurang tidur dalam jangka panjang menyebabkan konsentrasi sulit fokus di siang hari.",
        options = listOf(
            "Kurang tidur dalam jangka panjang menyebabkan konsentrasi sulit fokus di siang hari.",
            "Minum air hangat di pagi hari membantu melancarkan metabolisme tubuh.",
            "Membaca buku di ruangan tenang mempercepat pemahaman materi pelajaran.",
            "Berlatih pernapasan dalam membantu meredakan ketegangan sebelum presentasi."
        ),
        correctAnswer = "Kurang tidur dalam jangka panjang menyebabkan konsentrasi sulit fokus di siang hari.",
        audioToSpeak = "长期睡眠不足会导致白天注意力难以集中。"
    ),

    Exercise(
        id = "u128_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "服用 新药 后 如 出现 不良 反应 请 立刻 咨询 医生",
        targetPinyin = "Fúyòng xīnyào hòu rú chūxiàn bùliáng fǎnyìng qǐng lìkè zīxún yīshēng",
        targetTranslation = "Setelah minum obat baru, jika muncul reaksi buruk harap segera konsultasi dokter.",
        sentenceWithBlank = "Setelah minum obat baru, jika muncul reaksi ________ harap segera konsultasi dokter.",
        options = listOf("buruk", "hambar", "kolektif", "secukupnya"),
        correctAnswer = "buruk",
        audioToSpeak = "服用新药后如出现不良反应请立刻咨询医生。"
    ),

    Exercise(
        id = "u128_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus jujur mengakui kekurangan diri agar terus berkembang.",
        targetHanzi = "勇于 面对 自己 的 不足 很 重要",
        targetPinyin = "Yǒngyú miànduì zìjǐ de bùzú hěn zhòngyào",
        wordChips = listOf("勇于:Yǒngyú", "面对:miànduì", "自己:zìjǐ", "的:de", "不足:bùzú", "很:hěn", "重要:zhòngyào"),
        correctAnswer = "勇于,面对,自己,的,不足,很,重要",
        illustrationRes = 0,
        audioToSpeak = "勇于面对自己的不足很重要。"
    ),

    Exercise(
        id = "u128_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Konsumsi air yang kurang membuat tubuh mudah merasa lelah.",
        targetHanzi = "喝水 不足 容易 感到 疲劳",
        targetPinyin = "Hēshuǐ bùzú róngyì gǎndào píláo",
        wordChips = listOf("喝水:Hēshuǐ", "不足:bùzú", "容易:róngyì", "感到:gǎndào", "疲劳:píláo"),
        correctAnswer = "喝水,不足,容易,感到,疲劳",
        audioToSpeak = "喝水不足容易感到疲劳。"
    )
)

val bab128Stage2Part2Exercises = listOf(
    Exercise(
        id = "u128_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从不",
        targetPinyin = "cóng bù",
        targetTranslation = "tidak pernah",
        correctAnswer = "tidak pernah",
        audioToSpeak = "从不",
        pictureOptions = listOf(
            PictureOption("u128_s2_p2_q1_o_1", "tidak pernah", "", R.drawable.art_time_clock, true),
            PictureOption("u128_s2_p2_q1_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u128_s2_p2_q1_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u128_s2_p2_q1_o_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u128_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淡",
        targetPinyin = "dàn",
        targetTranslation = "hambar / ringan",
        correctAnswer = "hambar / ringan",
        audioToSpeak = "淡",
        pictureOptions = listOf(
            PictureOption("u128_s2_p2_q2_o_1", "hambar / ringan", "", R.drawable.art_food_water, true),
            PictureOption("u128_s2_p2_q2_o_2", "kue manis", "", R.drawable.art_food_cake, false),
            PictureOption("u128_s2_p2_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u128_s2_p2_q2_o_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u128_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u128_s2_p2_q3_1", "从不", "cóng bù", "tidak pernah"),
            MatchPairItem("u128_s2_p2_q3_2", "淡", "dàn", "hambar / ringan"),
            MatchPairItem("u128_s2_p2_q3_3", "迟到", "chídào", "terlambat"),
            MatchPairItem("u128_s2_p2_q3_4", "清淡", "qīngdàn", "ringan / tidak asin")
        )
    ),

    Exercise(
        id = "u128_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak pernah",
        sentenceWithBlank = "从不 (________)",
        targetHanzi = "从不",
        targetPinyin = "cóng bù",
        correctAnswer = "congbu",
        keyboardKeys = listOf("c", "o", "n", "g", "b", "u", "a", "e", "i", "d", "h", "j"),
        audioToSpeak = "从不"
    ),

    Exercise(
        id = "u128_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hambar / ringan",
        sentenceWithBlank = "淡 (________)",
        targetHanzi = "淡",
        targetPinyin = "dàn",
        correctAnswer = "dan",
        keyboardKeys = listOf("d", "a", "n", "e", "i", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "淡"
    ),

    Exercise(
        id = "u128_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 非常 注重 养生 从不 抽烟 也 从不 熬夜",
        targetPinyin = "Yéye fēicháng zhùzhòng yǎngshēng cóngbù chōuyān yě cóngbù áoyè",
        targetTranslation = "Kakek sangat menjaga kesehatan, tidak pernah merokok dan tidak pernah begadang.",
        options = listOf(
            "Kakek sangat menjaga kesehatan, tidak pernah merokok dan tidak pernah begadang.",
            "Nenek sangat gemar berkebun, setiap pagi menyiram bunga mawar di halaman.",
            "Ayah sangat teliti bekerja, setiap malam menyiapkan agenda rapat esok hari.",
            "Ibu sangat pandai memasak, setiap akhir pekan mencoba resep sup sehat baru."
        ),
        correctAnswer = "Kakek sangat menjaga kesehatan, tidak pernah merokok dan tidak pernah begadang.",
        audioToSpeak = "爷爷非常注重养生从不抽烟也从不熬夜。"
    ),

    Exercise(
        id = "u128_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 建议 康复 期间 饮食 尽量 做 得 淡 一点",
        targetPinyin = "Yīshēng jiànyì kāngfù qījiān yǐnshí jǐnliàng zuò de dàn yìdiǎn",
        targetTranslation = "Dokter menyarankan selama masa pemulihan masakan usahakan dibuat sedikit lebih ringan.",
        options = listOf(
            "Dokter menyarankan selama masa pemulihan masakan usahakan dibuat sedikit lebih ringan.",
            "Pelatih menyarankan sebelum berlari jarak jauh pemanasan dilakukan lima belas menit.",
            "Guru menyarankan saat menulis karangan ide utama ditulis jelas di paragraf awal.",
            "Arsitek menyarankan ruang belajar menghadap timur agar mendapat cahaya pagi."
        ),
        correctAnswer = "Dokter menyarankan selama masa pemulihan masakan usahakan dibuat sedikit lebih ringan.",
        audioToSpeak = "医生建议康复期间饮食尽量做得淡一点。"
    ),

    Exercise(
        id = "u128_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 壶 绿茶 泡 得 刚刚 好 散发 着 淡 淡 的 清香",
        targetPinyin = "Zhè hú lǜchá pào de gānggāng hǎo sànfā zhe dàn dàn de qīngxiāng",
        targetTranslation = "Sepoci teh hijau ini diseduh pas sekali, mengeluarkan aroma harum yang ringan lembut.",
        sentenceWithBlank = "Sepoci teh hijau ini diseduh pas sekali, mengeluarkan aroma harum yang ________ lembut.",
        options = listOf("ringan", "parah", "malang", "kolektif"),
        correctAnswer = "ringan",
        audioToSpeak = "这壶绿茶泡得刚刚好散发着淡淡的清香。"
    ),

    Exercise(
        id = "u128_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia sangat disiplin dan tidak pernah melewatkan sarapan pagi.",
        targetHanzi = "她 非常 自律 从不 错过 早餐",
        targetPinyin = "Tā fēicháng zìlǜ cóngbù cuòguò zǎocān",
        wordChips = listOf("她:Tā", "非常:fēicháng", "自律:zìlǜ", "从不:cóngbù", "错过:cuòguò", "早餐:zǎocān"),
        correctAnswer = "她,非常,自律,从不,错过,早餐",
        illustrationRes = 0,
        audioToSpeak = "她非常自律从不错过早餐。"
    ),

    Exercise(
        id = "u128_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup sayur ini rasanya agak hambar, boleh tambah sedikit garam.",
        targetHanzi = "这 碗 汤 有点 淡 加 点 盐",
        targetPinyin = "Zhè wǎn tāng yǒudiǎn dàn jiā diǎn yán",
        wordChips = listOf("这:Zhè", "碗:wǎn", "汤:tāng", "有点:yǒudiǎn", "淡:dàn", "加:jiā", "点:diǎn", "盐:yán"),
        correctAnswer = "这,碗,汤,有点,淡,加,点,盐",
        audioToSpeak = "这碗汤有点淡加点盐。"
    )
)
