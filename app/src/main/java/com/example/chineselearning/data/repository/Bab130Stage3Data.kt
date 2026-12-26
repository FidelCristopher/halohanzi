package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 130 (New HSK 5) — Stage 3: 强大, 身份, 生存, 收获
val bab130Stage3Part1Exercises = listOf(
    Exercise(
        id = "u130_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强大",
        targetPinyin = "qiángdà",
        targetTranslation = "kuat / perkasa",
        correctAnswer = "kuat / perkasa",
        audioToSpeak = "强大",
        pictureOptions = listOf(
            PictureOption("u130_s3_p1_q1_o_1", "kuat / perkasa", "", R.drawable.art_eval_trophy, true),
            PictureOption("u130_s3_p1_q1_o_2", "sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u130_s3_p1_q1_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u130_s3_p1_q1_o_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u130_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身份",
        targetPinyin = "shēnfèn",
        targetTranslation = "identitas / status",
        correctAnswer = "identitas / status",
        audioToSpeak = "身份",
        pictureOptions = listOf(
            PictureOption("u130_s3_p1_q2_o_1", "identitas / status", "", R.drawable.art_tour_passport, true),
            PictureOption("u130_s3_p1_q2_o_2", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u130_s3_p1_q2_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u130_s3_p1_q2_o_4", "kamera", "", R.drawable.art_digi_camera, false)
        )
    ),

    Exercise(
        id = "u130_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s3_p1_q3_1", "强大", "qiángdà", "kuat / perkasa"),
            MatchPairItem("u130_s3_p1_q3_2", "身份", "shēnfèn", "identitas / status"),
            MatchPairItem("u130_s3_p1_q3_3", "免疫力", "miǎnyìlì", "daya tahan imun"),
            MatchPairItem("u130_s3_p1_q3_4", "身份证", "shēnfènzhèng", "kartu identitas")
        )
    ),

    Exercise(
        id = "u130_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuat / perkasa",
        sentenceWithBlank = "强大 (________)",
        targetHanzi = "强大",
        targetPinyin = "qiángdà",
        correctAnswer = "qiangda",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "强大"
    ),

    Exercise(
        id = "u130_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "identitas / status",
        sentenceWithBlank = "身份 (________)",
        targetHanzi = "身份",
        targetPinyin = "shēnfèn",
        correctAnswer = "shenfen",
        keyboardKeys = listOf("s", "h", "e", "n", "f", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "身份"
    ),

    Exercise(
        id = "u130_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "均衡 营养 与 规律 作息 能 打造 强大 的 免疫 系统",
        targetPinyin = "Jūnhéng yíngyǎng yǔ guīlǜ zuòxī néng dǎzào qiángdà de miǎnyì xìtǒng",
        targetTranslation = "Nutrisi seimbang dan pola istirahat teratur membangun sistem imun yang kuat.",
        options = listOf(
            "Nutrisi seimbang dan pola istirahat teratur membangun sistem imun yang kuat.",
            "Kerja sama erat dan komunikasi terbuka memperlancar penyelesaian proyek tim.",
            "Pencahayaan alami dan ventilasi baik membuat ruang belajar sangat nyaman.",
            "Latihan rutin dan evaluasi berkala meningkatkan kemampuan berbicara asing."
        ),
        correctAnswer = "Nutrisi seimbang dan pola istirahat teratur membangun sistem imun yang kuat.",
        audioToSpeak = "均衡营养与规律作息能打造强大的免疫系统。"
    ),

    Exercise(
        id = "u130_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理 健身房 会员卡 时 需要 先 核实 本人 身份",
        targetPinyin = "Bànlǐ jiànshēnfáng huìyuánkǎ shí xūyào xiān héshí běnrén shēnfèn",
        targetTranslation = "Saat mengurus kartu anggota pusat kebugaran perlu memverifikasi identitas diri lebih dulu.",
        options = listOf(
            "Saat mengurus kartu anggota pusat kebugaran perlu memverifikasi identitas diri lebih dulu.",
            "Saat memasak sup sayur perlu mencuci seluruh bahan di bawah air mengalir.",
            "Saat berangkat wisata perlu memeriksa ramalan cuaca kota tujuan.",
            "Saat masuk ruang konser perlu menonaktifkan suara dering ponsel."
        ),
        correctAnswer = "Saat mengurus kartu anggota pusat kebugaran perlu memverifikasi identitas diri lebih dulu.",
        audioToSpeak = "办理健身房会员卡时需要先核实本人身份。"
    ),

    Exercise(
        id = "u130_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 支 团结 的 团队 拥有 非常 强大 的 执行力",
        targetPinyin = "Zhè zhī tuánjié de tuánduì yōngyǒu fēicháng qiángdà de zhíxínglì",
        targetTranslation = "Tim yang kompak ini memiliki daya eksekusi yang sangat kuat.",
        sentenceWithBlank = "Tim yang kompak ini memiliki daya eksekusi yang sangat ________.",
        options = listOf("kuat", "pekat", "padat", "hambar"),
        correctAnswer = "kuat",
        audioToSpeak = "这支团结的团队拥有非常强大的执行力。"
    ),

    Exercise(
        id = "u130_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat naik kereta cepat jangan lupa membawa kartu identitas asli.",
        targetHanzi = "坐 火车 请 随身 带好 身份证",
        targetPinyin = "Zuò huǒchē qǐng suíshēn dàihǎo shēnfènzhèng",
        wordChips = listOf("坐:Zuò", "火车:huǒchē", "请:qǐng", "随身:suíshēn", "带好:dàihǎo", "身份证:shēnfènzhèng"),
        correctAnswer = "坐,火车,请,随身,带好,身份证",
        illustrationRes = 0,
        audioToSpeak = "坐火车请随身带好身份证。"
    ),

    Exercise(
        id = "u130_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Olahraga teratur memberi kita tubuh yang sehat dan hati yang kuat.",
        targetHanzi = "坚持 锻炼 让 内心 更 强大",
        targetPinyin = "Jiānchí duànliàn ràng nèixīn gèng qiángdà",
        wordChips = listOf("坚持:Jiānchí", "锻炼:duànliàn", "让:ràng", "内心:nèixīn", "更:gèng", "强大:qiángdà"),
        correctAnswer = "坚持,锻炼,让,内心,更,强大",
        audioToSpeak = "坚持锻炼让内心更强大。"
    )
)

val bab130Stage3Part2Exercises = listOf(
    Exercise(
        id = "u130_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生存",
        targetPinyin = "shēngcún",
        targetTranslation = "bertahan hidup",
        correctAnswer = "bertahan hidup",
        audioToSpeak = "生存",
        pictureOptions = listOf(
            PictureOption("u130_s3_p2_q1_o_1", "bertahan hidup", "", R.drawable.art_nature_bird, true),
            PictureOption("u130_s3_p2_q1_o_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u130_s3_p2_q1_o_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u130_s3_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u130_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "收获",
        targetPinyin = "shōuhuò",
        targetTranslation = "panen / meraih hasil",
        correctAnswer = "panen / meraih hasil",
        audioToSpeak = "收获",
        pictureOptions = listOf(
            PictureOption("u130_s3_p2_q2_o_1", "panen / meraih hasil", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u130_s3_p2_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u130_s3_p2_q2_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u130_s3_p2_q2_o_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u130_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u130_s3_p2_q3_1", "生存", "shēngcún", "bertahan hidup"),
            MatchPairItem("u130_s3_p2_q3_2", "收获", "shōuhuò", "panen / meraih hasil"),
            MatchPairItem("u130_s3_p2_q3_3", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u130_s3_p2_q3_4", "健康", "jiànkāng", "kesehatan")
        )
    ),

    Exercise(
        id = "u130_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertahan hidup",
        sentenceWithBlank = "生存 (________)",
        targetHanzi = "生存",
        targetPinyin = "shēngcún",
        correctAnswer = "shengcun",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "c", "u", "a", "i", "o", "b", "d"),
        audioToSpeak = "生存"
    ),

    Exercise(
        id = "u130_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "panen / meraih hasil",
        sentenceWithBlank = "收获 (________)",
        targetHanzi = "收获",
        targetPinyin = "shōuhuò",
        correctAnswer = "shouhuo",
        keyboardKeys = listOf("s", "h", "o", "u", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "收获"
    ),

    Exercise(
        id = "u130_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清澈 的 水源 与 洁净 的 空气 是 人类 生存 的 基础",
        targetPinyin = "Qīngchè de shuǐyuán yǔ jiéjìng de kōngqì shì rénlèi shēngcún de jīchǔ",
        targetTranslation = "Sumber air jernih dan udara bersih adalah dasar bagi manusia untuk bertahan hidup.",
        options = listOf(
            "Sumber air jernih dan udara bersih adalah dasar bagi manusia untuk bertahan hidup.",
            "Perpustakaan modern dan ruang diskusi adalah fasilitas penting di kampus.",
            "Pelatihan rutin dan disiplin tinggi adalah modal utama atlet berprestasi.",
            "Komunikasi jujur dan saling percaya adalah landasan persahabatan sejati."
        ),
        correctAnswer = "Sumber air jernih dan udara bersih adalah dasar bagi manusia untuk bertahan hidup.",
        audioToSpeak = "清澈的水源与洁净的空气是人类生存的基础。"
    ),

    Exercise(
        id = "u130_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 科学 健身 半 年 后 我 收获 了 健康 和 自信",
        targetPinyin = "Jiānchí kēxué jiànshēn bàn nián hòu wǒ shōuhuò le jiànkāng hé zìxìn",
        targetTranslation = "Setelah tekun berolahraga secara ilmiah setengah tahun, saya meraih kesehatan dan rasa percaya diri.",
        options = listOf(
            "Setelah tekun berolahraga secara ilmiah setengah tahun, saya meraih kesehatan dan rasa percaya diri.",
            "Setelah menempuh perjalanan kereta delapan jam, kami tiba di kota pegunungan.",
            "Setelah membersihkan rumah bersama keluarga, seluruh ruangan tampak rapi dan terang.",
            "Setelah menyimak seminar gizi nasional, kami mulai mengurangi gula dalam minuman."
        ),
        correctAnswer = "Setelah tekun berolahraga secara ilmiah setengah tahun, saya meraih kesehatan dan rasa percaya diri.",
        audioToSpeak = "坚持科学健身半年后我收获了健康和自信。"
    ),

    Exercise(
        id = "u130_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "参加 这 次 户外 徒步 活动 让 大家 收获 颇丰",
        targetPinyin = "Cānjiā zhè cì hùwài túbù huódòng ràng dàjiā shōuhuò pōfēng",
        targetTranslation = "Mengikuti kegiatan lintas alam luar ruang ini membuat semua meraih banyak manfaat.",
        sentenceWithBlank = "Mengikuti kegiatan lintas alam luar ruang ini membuat semua ________ banyak manfaat.",
        options = listOf("meraih", "memeras", "mencerna", "mengelola"),
        correctAnswer = "meraih",
        audioToSpeak = "参加这次户外徒步活动让大家收获颇丰。"
    ),

    Exercise(
        id = "u130_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melindungi hutan berarti menjaga ruang hidup berbagai satwa liar.",
        targetHanzi = "保护 森林 就是 保护 生存 环境",
        targetPinyin = "Bǎohù sēnlín jiùshì bǎohù shēngcún huánjìng",
        wordChips = listOf("保护:Bǎohù", "森林:sēnlín", "就是:jiùshì", "保护:bǎohù", "生存:shēngcún", "环境:huánjìng"),
        correctAnswer = "保护,森林,就是,保护,生存,环境",
        illustrationRes = 0,
        audioToSpeak = "保护森林就是保护生存环境。"
    ),

    Exercise(
        id = "u130_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Usaha keras selama satu semester membuahkan hasil yang membanggakan.",
        targetHanzi = "辛勤 付出 带来 满满 收获",
        targetPinyin = "Xīnqín fùchū dàilái mǎnmǎn shōuhuò",
        wordChips = listOf("辛勤:Xīnqín", "付出:fùchū", "带来:dàilái", "满满:mǎnmǎn", "收获:shōuhuò"),
        correctAnswer = "辛勤,付出,带来,满满,收获",
        audioToSpeak = "辛勤付出带来满满收获。"
    )
)
