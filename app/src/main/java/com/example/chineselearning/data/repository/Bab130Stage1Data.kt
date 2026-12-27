package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 130 (New HSK 5) — Stage 1: 保质期, 呼吸, 挤, 坚强
val bab130Stage1Part1Exercises = listOf(
    Exercise(
        id = "u130_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保质期",
        targetPinyin = "bǎozhìqī",
        targetTranslation = "masa kedaluwarsa",
        correctAnswer = "masa kedaluwarsa",
        audioToSpeak = "保质期",
        pictureOptions = listOf(
            PictureOption("u130_s1_p1_q1_o_1", "masa kedaluwarsa", "", R.drawable.art_cal_today, true),
            PictureOption("u130_s1_p1_q1_o_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u130_s1_p1_q1_o_3", "kalender pekan", "", R.drawable.art_cal_week_cycle, false),
            PictureOption("u130_s1_p1_q1_o_4", "jam dinding", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u130_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "呼吸",
        targetPinyin = "hūxī",
        targetTranslation = "bernapas",
        correctAnswer = "bernapas",
        audioToSpeak = "呼吸",
        pictureOptions = listOf(
            PictureOption("u130_s1_p1_q2_o_1", "bernapas", "", R.drawable.art_med_healthy, true),
            PictureOption("u130_s1_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u130_s1_p1_q2_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u130_s1_p1_q2_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u130_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s1_p1_q3_1", "保质期", "bǎozhìqī", "masa kedaluwarsa"),
            MatchPairItem("u130_s1_p1_q3_2", "呼吸", "hūxī", "bernapas"),
            MatchPairItem("u130_s1_p1_q3_3", "食品", "shípǐn", "makanan"),
            MatchPairItem("u130_s1_p1_q3_4", "新鲜", "xīnxiān", "segar")
        )
    ),

    Exercise(
        id = "u130_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa kedaluwarsa",
        sentenceWithBlank = "保质期 (________)",
        targetHanzi = "保质期",
        targetPinyin = "bǎozhìqī",
        correctAnswer = "baozhiqi",
        keyboardKeys = listOf("b", "a", "o", "z", "h", "i", "q", "e", "u", "d", "g", "j"),
        audioToSpeak = "保质期"
    ),

    Exercise(
        id = "u130_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernapas",
        sentenceWithBlank = "呼吸 (________)",
        targetHanzi = "呼吸",
        targetPinyin = "hūxī",
        correctAnswer = "huxi",
        keyboardKeys = listOf("h", "u", "x", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "呼吸"
    ),

    Exercise(
        id = "u130_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "购买 牛奶 和 酸奶 时 我 总是 先 看 包装 上 的 保质期",
        targetPinyin = "Gòumǎi niúnǎi hé suānnǎi shí wǒ zǒngshì xiān kàn bāozhuāng shang de bǎozhìqī",
        targetTranslation = "Saat membeli susu dan yogurt, saya selalu mengecek masa kedaluwarsa di kemasan dulu.",
        options = listOf(
            "Saat membeli susu dan yogurt, saya selalu mengecek masa kedaluwarsa di kemasan dulu.",
            "Saat memesan tiket kereta, saya selalu memilih tempat duduk di dekat jendela.",
            "Saat tiba di kantor pagi, saya selalu menyusun daftar prioritas pekerjaan harian.",
            "Saat membaca buku Mandarin, saya selalu menandai kosakata baru dengan pensil."
        ),
        correctAnswer = "Saat membeli susu dan yogurt, saya selalu mengecek masa kedaluwarsa di kemasan dulu.",
        audioToSpeak = "购买牛奶和酸奶时我总是先看包装上的保质期。"
    ),

    Exercise(
        id = "u130_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 去 森林 公园 散步 可以 呼吸 到 清新 的 空气",
        targetPinyin = "Qīngchén qù sēnlín gōngyuán sànbù kěyǐ hūxī dào qīngxīn de kōngqì",
        targetTranslation = "Pagi hari berjalan santai di taman hutan dapat menghirup udara yang sangat segar.",
        options = listOf(
            "Pagi hari berjalan santai di taman hutan dapat menghirup udara yang sangat segar.",
            "Siang hari makan di kantin kampus dapat menghemat banyak waktu istirahat.",
            "Sore hari belajar di perpustakaan dapat meningkatkan fokus membaca buku.",
            "Malam hari minum segelas susu hangat dapat membuat tidur lebih pulas."
        ),
        correctAnswer = "Pagi hari berjalan santai di taman hutan dapat menghirup udara yang sangat segar.",
        audioToSpeak = "清晨去森林公园散步可以呼吸到清新的空气。"
    ),

    Exercise(
        id = "u130_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "慢跑 时 保持 均匀 的 呼吸 节奏 会 跑 得 更 轻松",
        targetPinyin = "Mànpǎo shí bǎochí jūnyún de hūxī jiézòu huì pǎo de gèng qīngsōng",
        targetTranslation = "Saat joging, menjaga irama napas yang teratur membuat lari terasa lebih ringan.",
        sentenceWithBlank = "Saat joging, menjaga irama ________ yang teratur membuat lari terasa lebih ringan.",
        options = listOf("napas", "asrama", "sedotan", "lintasan"),
        correctAnswer = "napas",
        audioToSpeak = "慢跑时保持均匀的呼吸节奏会跑得更轻松。"
    ),

    Exercise(
        id = "u130_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan kaleng ini memiliki masa kedaluwarsa hingga dua belas bulan.",
        targetHanzi = "这 盒 食品 的 保质期 是 一 年",
        targetPinyin = "Zhè hé shípǐn de bǎozhìqī shì yì nián",
        wordChips = listOf("这:Zhè", "盒:hé", "食品:shípǐn", "的:de", "保质期:bǎozhìqī", "是:shì", "一:yì", "年:nián"),
        correctAnswer = "这,盒,食品,的,保质期,是,一,年",
        illustrationRes = 0,
        audioToSpeak = "这盒食品的保质期是一年。"
    ),

    Exercise(
        id = "u130_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tarik napas dalam-dalam agar tubuh dan pikiran kembali tenang.",
        targetHanzi = "请 做 深 呼吸 放松 身体",
        targetPinyin = "Qǐng zuò shēn hūxī fàngsōng shēntǐ",
        wordChips = listOf("请:Qǐng", "做:zuò", "深:shēn", "呼吸:hūxī", "放松:fàngsōng", "身体:shēntǐ"),
        correctAnswer = "请,做,深,呼吸,放松,身体",
        audioToSpeak = "请做深呼吸放松身体。"
    )
)

val bab130Stage1Part2Exercises = listOf(
    Exercise(
        id = "u130_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挤",
        targetPinyin = "jǐ",
        targetTranslation = "padat / memeras",
        correctAnswer = "padat / memeras",
        audioToSpeak = "挤",
        pictureOptions = listOf(
            PictureOption("u130_s1_p2_q1_o_1", "padat / memeras", "", R.drawable.art_trans_train_station, true),
            PictureOption("u130_s1_p2_q1_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u130_s1_p2_q1_o_3", "kamar tidur", "", R.drawable.art_fam_room, false),
            PictureOption("u130_s1_p2_q1_o_4", "sekolah", "", R.drawable.art_edu_school, false)
        )
    ),

    Exercise(
        id = "u130_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "坚强",
        targetPinyin = "jiānqiáng",
        targetTranslation = "tangguh / tabah",
        correctAnswer = "tangguh / tabah",
        audioToSpeak = "坚强",
        pictureOptions = listOf(
            PictureOption("u130_s1_p2_q2_o_1", "tangguh / tabah", "", R.drawable.art_sport_fitness, true),
            PictureOption("u130_s1_p2_q2_o_2", "sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u130_s1_p2_q2_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u130_s1_p2_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u130_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s1_p2_q3_1", "挤", "jǐ", "padat / memeras"),
            MatchPairItem("u130_s1_p2_q3_2", "坚强", "jiānqiáng", "tangguh / tabah"),
            MatchPairItem("u130_s1_p2_q3_3", "早高峰", "zǎogāofēng", "jam sibuk pagi"),
            MatchPairItem("u130_s1_p2_q3_4", "意志", "yìzhì", "tekad")
        )
    ),

    Exercise(
        id = "u130_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padat / memeras",
        sentenceWithBlank = "挤 (________)",
        targetHanzi = "挤",
        targetPinyin = "jǐ",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "挤"
    ),

    Exercise(
        id = "u130_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tangguh / tabah",
        sentenceWithBlank = "坚强 (________)",
        targetHanzi = "坚强",
        targetPinyin = "jiānqiáng",
        correctAnswer = "jianqiang",
        keyboardKeys = listOf("j", "i", "a", "n", "q", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "坚强"
    ),

    Exercise(
        id = "u130_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早高峰 的 地铁 很 挤 我 更 喜欢 骑 自行车 通勤",
        targetPinyin = "Zǎogāofēng de dìtiě hěn jǐ wǒ gèng xǐhuan qí zìxíngchē tōngqín",
        targetTranslation = "Kereta bawah tanah di jam sibuk pagi sangat padat, saya lebih suka bersepeda ke kantor.",
        options = listOf(
            "Kereta bawah tanah di jam sibuk pagi sangat padat, saya lebih suka bersepeda ke kantor.",
            "Ruang baca perpustakaan di pagi hari sangat tenang, saya suka belajar di sana.",
            "Menu sarapan di kedai sebelah sangat segar, saya sering mampir sebelum kerja.",
            "Taman kota di akhir pekan sangat asri, saya suka mengajak keluarga piknik."
        ),
        correctAnswer = "Kereta bawah tanah di jam sibuk pagi sangat padat, saya lebih suka bersepeda ke kantor.",
        audioToSpeak = "早高峰的地铁很挤我更喜欢骑自行车通勤。"
    ),

    Exercise(
        id = "u130_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 康复 训练 的 艰辛 他 始终 保持 着 坚强 意志",
        targetPinyin = "Miànduì kāngfù xùnliàn de jiānxīn tā shǐzhōng bǎochí zhe jiānqiáng yìzhì",
        targetTranslation = "Menghadapi beratnya latihan pemulihan, ia senantiasa menjaga tekad yang tangguh.",
        options = listOf(
            "Menghadapi beratnya latihan pemulihan, ia senantiasa menjaga tekad yang tangguh.",
            "Menyambut musim panen buah jeruk, seluruh petani bekerja riang di kebun.",
            "Mengunjungi pameran teknologi hijau, para pengunjung mencoba berbagai inovasi baru.",
            "Mengikuti seminar pola makan sehat, para peserta mencatat banyak tips praktis."
        ),
        correctAnswer = "Menghadapi beratnya latihan pemulihan, ia senantiasa menjaga tekad yang tangguh.",
        audioToSpeak = "面对康复训练的艰辛他始终保持着坚强意志。"
    ),

    Exercise(
        id = "u130_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 性格 非常 坚强 遇到 任何 挫折 都 从不 放弃",
        targetPinyin = "Tā xìnggé fēicháng jiānqiáng yùdào rènhé cuòzhé dōu cóngbù fàngqì",
        targetTranslation = "Karakternya sangat tangguh, menghadapi rintangan apa pun tidak pernah menyerah.",
        sentenceWithBlank = "Karakternya sangat ________, menghadapi rintangan apa pun tidak pernah menyerah.",
        options = listOf("tangguh", "pekat", "padat", "segar"),
        correctAnswer = "tangguh",
        audioToSpeak = "她性格非常坚强遇到任何挫折都从不放弃。"
    ),

    Exercise(
        id = "u130_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu memeras dua buah jeruk segar untuk sarapan pagi kami.",
        targetHanzi = "妈妈 挤 了 两 杯 新鲜 橙汁",
        targetPinyin = "Māma jǐ le liǎng bēi xīnxiān chéngzhī",
        wordChips = listOf("妈妈:Māma", "挤:jǐ", "了:le", "两:liǎng", "杯:bēi", "新鲜:xīnxiān", "橙汁:chéngzhī"),
        correctAnswer = "妈妈,挤,了,两,杯,新鲜,橙汁",
        illustrationRes = 0,
        audioToSpeak = "妈妈挤了两杯新鲜橙汁。"
    ),

    Exercise(
        id = "u130_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati yang tangguh membantu kita melewati setiap masa sulit.",
        targetHanzi = "坚强 的 内心 让 我们 更 勇敢",
        targetPinyin = "Jiānqiáng de nèixīn ràng wǒmen gèng yǒnggǎn",
        wordChips = listOf("坚强:Jiānqiáng", "的:de", "内心:nèixīn", "让:ràng", "我们:wǒmen", "更:gèng", "勇敢:yǒnggǎn"),
        correctAnswer = "坚强,的,内心,让,我们,更,勇敢",
        audioToSpeak = "坚强的内心让我们更勇敢。"
    )
)
